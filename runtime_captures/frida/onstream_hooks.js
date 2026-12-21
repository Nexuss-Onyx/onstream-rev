/*
 * OnStream (com.community.newroom) — runtime instrumentation hooks.
 * Status in this repo: NOT yet executed (runtime blocked, see reports/RUNTIME_CAPTURE_GUIDE.md).
 * Ready-to-run with:  frida -U -f com.community.newroom -l runtime_captures/frida/onstream_hooks.js
 * or against a patched/debug APK via: frida -U -n OnStream -l ...
 *
 * Policy: NEVER log secret values. Keys/IVs/secrets are logged as <len=..> only.
 * Stream/media URLs and subtitle URLs are ephemeral; redact query strings before committing
 * captures (helper `redact()` below strips token-like query params, mirroring AB/L32;).
 */
'use strict';

function redact(url) {
  try {
    return String(url).replace(/([?&])(token|key-pair-id|sig|signature|expires?|policy|key-pair-id|x-amz-[a-z-]+|x-goog-[a-z-]+|authorization)=([^&]*)/gi,
      (m, sep, k) => sep + k + '=' + '<redacted>');
  } catch (e) { return String(url); }
}

function hexPreview(buf, max) {
  max = max || 16;
  try {
    var b = buf instanceof ArrayBuffer ? new Uint8Array(buf) : buf;
    var s = '';
    for (var i = 0; i < Math.min(b.length, max); i++) s += ('0' + b[i].toString(16)).slice(-2);
    return s + (b.length > max ? '…' : '');
  } catch (e) { return '?'; }
}

function log(tag, msg) { console.log('[OnStreamRE][' + tag + '] ' + msg); }

setTimeout(function () {
  /* ---------------- 1. MovieBox Gateway signing (Java HmacMD5, x-tr-signature) -------------- */
  try {
    Java.use('javax.crypto.Mac').getInstance.overload('java.lang.String').implementation = function (algo) {
      var r = this.getInstance(algo);
      if (String(algo).toUpperCase().indexOf('HMAC') >= 0) {
        log('MAC', 'Mac.getInstance(' + algo + ')');
        var origInit = r.init;
        // log key LENGTH only
        r.init.overload('java.security.Key').implementation = function (key) {
          log('MAC', 'init key=<len=' + (key ? key.getEncoded().length : 0) + '> algo=' + algo);
          return origInit.call(this, key);
        };
      }
      return r;
    };
    log('HOOK', 'javax.crypto.Mac (HmacMD5/HmacSHA256 key lengths + algo)');
  } catch (e) { log('ERR', 'Mac hook: ' + e); }

  /* ------------- 2. nativeSign / getHeaders (libmymoviebox.so JNI entry points) -------------- */
  try {
    var MB = Java.use('com.mymoviebox.natives.MyMovieBox');
    MB.nativeSign.implementation = function (method, path, query, bodySha, ts) {
      log('NATIVE_SIGN', 'nativeSign method=' + method + ' path=' + path +
        ' query=' + (query ? redact(query) : 'null') + ' bodySha256=' + bodySha + ' ts=' + ts);
      var out = this.nativeSign(method, path, query, bodySha, ts);
      log('NATIVE_SIGN', '  -> sig=<len=' + (out ? out.length : 0) + '>');
      return out;
    };
    MB.getHeadersV1.implementation = function (handle, map) {
      log('NATIVE_HDR', 'getHeadersV1(handle=' + handle + ') mapKeys=' + (map ? map.keySet() : 'null'));
      return this.getHeadersV1(handle, map);
    };
    MB.getHeadersV2.implementation = function (handle, map, a, b) {
      log('NATIVE_HDR', 'getHeadersV2(handle=' + handle + ', a=' + a + ', b=' + b + ')');
      return this.getHeadersV2(handle, map, a, b);
    };
    log('HOOK', 'com.mymoviebox.natives.MyMovieBox');
  } catch (e) { log('ERR', 'MyMovieBox hook: ' + e); }

  /* --------------------------- 3. Signed API request lines ---------------------------------- */
  try {
    // LAB/me; is obfuscated; hook the URL builder output via java.net.URI/URL openConnection is noisy.
    // Instead hook OkHttp-style header set on the custom client by intercepting URL strings
    // passed to java.net.URL.<init> containing known API paths.
    var URL = Java.use('java.net.URL');
    URL.$init.overload('java.lang.String').implementation = function (spec) {
      var s = String(spec);
      if (s.indexOf('wefeed') >= 0 || s.indexOf('/v2/resolvers') >= 0 || s.indexOf('aoneroom') >= 0 ||
          s.indexOf('filmdoos') >= 0 || s.indexOf('mbx1232026') >= 0) {
        log('API_URL', redact(s));
      }
      return this.$init(spec);
    };
    log('HOOK', 'java.net.URL (API endpoints, query-redacted)');
  } catch (e) { log('ERR', 'URL hook: ' + e); }

  /* --------------- 4. Resolver bridge: JS -> Java calls and results ------------------------- */
  try {
    var Bridge = Java.use('com.community.newroom.data.resolver.ResolverJavascriptBridge');
    ['requestAsync', 'requestStreamAsync', 'browserRequestAsync', 'browserRequestStreamAsync',
     'cronetRequestAsync', 'movieBoxReplacementAsync', 'rankServersAsync', 'assessCdnHostsAsync'
    ].forEach(function (m) {
      try {
        Bridge[m].overloads.forEach(function (ov) {
          ov.implementation = function () {
            var args = [];
            for (var i = 0; i < arguments.length; i++) args.push(String(arguments[i]).substring(0, 2000));
            log('RESOLVER_REQ', m + ' ' + args.join(' | '));
            return ov.apply(this, arguments);
          };
        });
      } catch (e) {}
    });
    ['complete', 'emitResult'].forEach(function (m) {
      try {
        Bridge[m].overload('java.lang.String').implementation = function (json) {
          log('RESOLVER_RES', m + ' ' + String(json).substring(0, 4000));
          return this[m](json);
        };
      } catch (e) {}
    });
    Bridge.writePersistentValue.implementation = function (k, v) {
      log('RESOLVER_KV', 'write ' + k + ' len=' + String(v).length);
      return this.writePersistentValue(k, v);
    };
    log('HOOK', 'ResolverJavascriptBridge');
  } catch (e) { log('ERR', 'Bridge hook: ' + e); }

  /* --------------- 5. Headless resolver WebView setup --------------------------------------- */
  try {
    var WV = Java.use('android.webkit.WebView');
    WV.loadDataWithBaseURL.overload('java.lang.String', 'java.lang.String', 'java.lang.String',
      'java.lang.String', 'java.lang.String').implementation = function (baseUrl, data, mime, enc, history) {
      log('WEBVIEW', 'loadDataWithBaseURL base=' + baseUrl + ' htmlLen=' + String(data).length);
      return this.loadDataWithBaseURL(baseUrl, data, mime, enc, history);
    };
    var WVS = Java.use('android.webkit.WebSettings');
    // evaluateJavascript on the resolver WebView shows dispatched operations
    log('HOOK', 'WebView.loadDataWithBaseURL');
  } catch (e) { log('ERR', 'WebView hook: ' + e); }

  /* --------------- 6. Final media playback URIs (Media3) ------------------------------------ */
  try {
    var MIB = Java.use('androidx.media3.common.MediaItem$Builder');
    MIB.setUri.overload('java.lang.String').implementation = function (uri) {
      log('MEDIA3', 'MediaItem.setUri ' + redact(uri));
      return this.setUri(uri);
    };
    MIB.setUri.overload('android.net.Uri').implementation = function (uri) {
      log('MEDIA3', 'MediaItem.setUri ' + redact(uri.toString()));
      return this.setUri(uri);
    };
    log('HOOK', 'Media3 MediaItem$Builder.setUri (final stream/subtitle URLs)');
  } catch (e) { log('ERR', 'Media3 hook: ' + e); }

  try {
    var DHDS = Java.use('androidx.media3.datasource.DefaultHttpDataSource');
    log('INFO', 'DefaultHttpDataSource present: ' + (DHDS !== undefined));
  } catch (e) {}

  /* --------------- 7. Subtitle tracks ---------------------------------------------------------------- */
  try {
    var Ym1 = null;
    // PlayerExternalSubtitleTrack is obfuscated (LAB/Ym1;); hook via its toString callers instead:
    // catch construction through java.util.ArrayList additions is too noisy — hook SubtitleDto-like
    // classes by scanning loaded classes for the marker string.
    Java.enumerateLoadedClasses({
      onMatch: function (name) {
        if (name.indexOf('newroom') === 0 || name.indexOf('AB/') === 0) { /* candidate */ }
      },
      onComplete: function () {}
    });
    log('INFO', 'subtitle model classes are obfuscated; use MEDIA3 + API_URL hooks to observe subtitleUrl fetches');
  } catch (e) { log('ERR', 'subtitle hook: ' + e); }

  /* --------------- 8. Attestation / token endpoints ------------------------------------------ */
  try {
    var URL2 = Java.use('java.net.URL');
    log('HOOK', 'see API_URL for analytics.filmdoos.com / tokens/issue (query-redacted)');
  } catch (e) {}

  log('READY', 'all hooks installed for com.community.newroom');
}, 0);
