// class: LAB/am2;
// dex: classes.dex
// decompiled with androguard 4.1.4 DecompilerDAD

package AB;
public final class am2 implements AB.vF1 {
    public final AB.Um a;
    public final AB.XC1 b;
    public final AB.XC1 c;
    public final AB.hS1 d;
    public final AB.PD1 e;
    public final AB.wk0 f;
    public final AB.lx0 g;
    public final AB.XC1 h;
    public final AB.Mm2 i;
    public final AB.wk0 j;
    public final AB.vk0 k;
    public final AB.D11 l;
    public final android.content.Context m;
    public final AB.EF1 n;
    public final AB.G42 o;

    public am2(com.community.newroom.MovieBoxApplication p3, AB.Um p4, AB.XC1 p5, AB.XC1 p6, AB.uN p7, AB.nl0 p8, AB.aM p9, AB.zC1 p10, AB.Mm2 p11, AB.BI0 p12, AB.tY0 p13, AB.me p14)
    {
        AB.Rx0 v0_2 = AB.Qv0.a(AB.lx0.d, new AB.zl2(5));
        this.a = p4;
        this.b = p5;
        this.c = p6;
        this.d = p7;
        this.e = p8;
        this.f = p9;
        this.g = v0_2;
        this.h = p10;
        this.i = p11;
        this.j = p12;
        this.k = p13;
        this.l = p14;
        AB.G42 v3_1 = p3.getApplicationContext();
        this.m = v3_1;
        AB.uw0.H(v3_1, "applicationContext");
        AB.G42 v3_3 = v3_1.getApplicationContext().getSharedPreferences("resolver_persistent_values", 0);
        this.n = new AB.EF1(new AB.oY0(v3_3, 1), new AB.ta(4, v3_3));
        this.o = AB.wv0.Y(new AB.HR1(6, this));
        return;
    }

    public static final Object d(AB.am2 p28, AB.OF1 p29, AB.kF1 p30, AB.Ll2 p31, AB.tF1 p32, AB.j11 p33, AB.GG p34)
    {
        Object v6_1;
        boolean v0_0 = p28;
        String v1_0 = p29;
        p28.getClass();
        if (!(p34 instanceof AB.Ml2)) {
            v6_1 = new AB.Ml2(p28, p34);
        } else {
            v6_1 = ((AB.Ml2) p34);
            String v7_0 = ((AB.Ml2) p34).l;
            if ((v7_0 & -2147483648) == 0) {
            } else {
                ((AB.Ml2) p34).l = (v7_0 - -2147483648);
            }
        }
        String v2_2;
        int v27_0;
        Object v6_2;
        AB.gE1 v4_15;
        boolean v5_17;
        String v3_2;
        String v3_0 = v6_1.j;
        String v7_2 = AB.AH.a;
        String v8_1 = v6_1.l;
        if (v8_1 == null) {
            AB.Nu0.d0(v3_0);
            String v3_1 = p28.g;
            if (p32 == null) {
                if (p30 == null) {
                    v27_0 = 0;
                    v2_2 = "{}";
                } else {
                    String v12_1;
                    String v11_0 = p30.l();
                    String v2_4 = p30.g();
                    if ((v2_4 == null) || (!p29.i)) {
                        v12_1 = 0;
                    } else {
                        v12_1 = v2_4;
                    }
                    String v15_3;
                    StringBuilder v13_5 = p30.a();
                    String v14_1 = p30.m();
                    String v2_7 = p30.p();
                    if ((v2_7 == null) || (v2_7.intValue() <= 0)) {
                        v15_3 = 0;
                    } else {
                        v15_3 = v2_7;
                    }
                    int v17;
                    String v16_1 = p30.r();
                    String v8_19 = new Integer(p30.n());
                    if (v8_19.intValue() <= 0) {
                        v17 = 0;
                    } else {
                        v17 = v8_19;
                    }
                    int v18;
                    String v8_21 = new Integer(p30.b());
                    if (v8_21.intValue() <= 0) {
                        v18 = 0;
                    } else {
                        v18 = v8_21;
                    }
                    Integer v21;
                    String v19 = p30.q();
                    String v2_14 = p30.k().name().toLowerCase(java.util.Locale.ROOT);
                    AB.uw0.H(v2_14, "toLowerCase(...)");
                    AB.gE1 v10_15 = p30.i();
                    if ((v10_15 == null) || (v10_15.intValue() <= 0)) {
                        v21 = 0;
                    } else {
                        v21 = v10_15;
                    }
                    Integer v22 = p30.f();
                    AB.gE1 v10_17 = ((Iterable) p30.d());
                    long v9_12 = new java.util.ArrayList(AB.Cz.E0(v10_17, 10));
                    boolean v5_20 = v10_17.iterator();
                    while (v5_20.hasNext()) {
                        v9_12.add(AB.r22.U0(((String) v5_20.next())).toString());
                    }
                    boolean v5_1 = new java.util.ArrayList();
                    long v9_0 = v9_12.iterator();
                    while (v9_0.hasNext()) {
                        AB.gE1 v10_8 = v9_0.next();
                        if (!AB.r22.s0(((String) v10_8))) {
                            v5_1.add(v10_8);
                        }
                    }
                    java.util.List v23 = AB.Az.u1(((Iterable) AB.Az.T0(v5_1)));
                    boolean v5_5 = ((Iterable) p30.c());
                    long v9_3 = new java.util.ArrayList(AB.Cz.E0(v5_5, 10));
                    AB.gE1 v4_1 = v5_5.iterator();
                    while (v4_1.hasNext()) {
                        boolean v5_15 = AB.r22.U0(((String) v4_1.next())).toString();
                        java.util.Iterator v32_1 = v4_1;
                        AB.gE1 v4_12 = new char[1];
                        v4_12[0] = 46;
                        AB.gE1 v4_14 = AB.r22.W0(v5_15, v4_12).toLowerCase(java.util.Locale.ROOT);
                        AB.uw0.H(v4_14, "toLowerCase(...)");
                        v9_3.add(v4_14);
                        v4_1 = v32_1;
                    }
                    v27_0 = 0;
                    AB.gE1 v4_3 = new java.util.ArrayList();
                    boolean v5_7 = v9_3.iterator();
                    while (v5_7.hasNext()) {
                        long v9_6 = v5_7.next();
                        if (!AB.r22.s0(((String) v9_6))) {
                            v4_3.add(v9_6);
                        }
                    }
                    Long v25_1;
                    java.util.List v24 = AB.Az.u1(((Iterable) AB.Az.T0(v4_3)));
                    AB.gE1 v4_6 = p30.e();
                    if ((v4_6 == null) || (v4_6.longValue() <= 0)) {
                        v25_1 = 0;
                    } else {
                        v25_1 = v4_6;
                    }
                    AB.gE1 v26;
                    AB.gE1 v4_7 = p30.o();
                    if (v4_7 == null) {
                        v26 = 0;
                    } else {
                        AB.gE1 v4_9 = AB.r22.U0(v4_7).toString();
                        if (v4_9 == null) {
                        } else {
                            AB.gE1 v4_10 = v4_9.toLowerCase(java.util.Locale.ROOT);
                            AB.uw0.H(v4_10, "toLowerCase(...)");
                            if (!AB.em2.a().e(v4_10)) {
                            } else {
                                v26 = v4_10;
                            }
                        }
                    }
                    AB.gE1 v4_11 = new AB.gE1;
                    v4_11(v11_0, v12_1, v13_5, v14_1, v15_3, v16_1, v17, v18, v19, v2_14, v21, v22, v23, v24, v25_1, v26);
                    v3_1.getClass();
                    v2_2 = v3_1.c(AB.gE1.Companion.serializer(), v4_11);
                }
            } else {
                v3_1.getClass();
                v2_2 = v3_1.c(AB.tF1.Companion.serializer(), p32);
                v27_0 = 0;
            }
            v3_2 = p31.d();
            v6_1.d = p28;
            v6_1.e = p29;
            v4_15 = p33;
            v6_1.f = p33;
            v6_1.g = v2_2;
            v6_1.h = v3_2;
            v5_17 = "function() {}";
            v6_1.i = "function() {}";
            v6_1.l = 1;
            v6_2 = p28.f.a(v6_1);
            if (v6_2 != v7_2) {
                AB.gE1 v4_16;
                Object v6_6 = AB.em2.k(new AB.HR1(5, ((AB.zF1) v6_2)), v0_0.g);
                if (v4_15 == null) {
                    v4_16 = 0;
                } else {
                    AB.gE1 v4_17 = v4_15.b();
                    String v7_6 = v0_0.g;
                    v7_6.getClass();
                    AB.gE1 v4_18 = v7_6.c(new AB.WC0(AB.Aq.a), v4_17);
                    String v7_8 = new StringBuilder("\n            movieBoxMembership: Object.freeze(");
                    v7_8.append(v4_18);
                    v7_8.append("),\n            requestMovieBoxReplacement: function(operation, resolution = 0, page = 1) {\n              return new Promise(function(resolve, reject) {\n                const identifier = String(Date.now()) + \'-moviebox-\' + String(++requestSequence);\n                pendingRequests.set(identifier, {resolve: resolve, reject: reject});\n                AndroidResolverBridge.movieBoxReplacementAsync(identifier, operation, resolution, page);\n              });\n            },\n            ");
                    v4_16 = AB.s22.O(v7_8.toString());
                }
                String v7_9 = "";
                if (v4_16 == null) {
                    v4_16 = "";
                }
                String v8_13;
                if (!AB.uw0.A(v1_0.a, "flixer")) {
                    v8_13 = "";
                } else {
                    v8_13 = AB.em2.e(v1_0.e);
                }
                long v9_10;
                AB.gE1 v10_13 = v1_0.a;
                if (!AB.uw0.A(v10_13, "flixer")) {
                    v9_10 = "";
                } else {
                    v9_10 = "...globalThis.__resolverFlixerCapabilities(requestCapability),";
                }
                String v11_1 = AB.em2.i(v10_13);
                String v12_0 = AB.em2.j();
                StringBuilder v13_0 = v0_0.h;
                if (v13_0 != null) {
                    v27_0 = 1;
                }
                boolean v0_6;
                String v14_0 = AB.em2.h(v27_0);
                if (!(v0_0.b instanceof AB.PG1)) {
                    v0_6 = "";
                } else {
                    v0_6 = "requestStream: requestStreamCapability,";
                }
                StringBuilder v13_1;
                if (!(v13_0 instanceof AB.zC1)) {
                    v13_1 = 0;
                } else {
                    v13_1 = ((AB.zC1) v13_0);
                }
                if ((v13_1 != null) && (v13_1.g() == 1)) {
                    v7_9 = "browserRequestStream: function(request, onChunk) { return requestStreamCapability(request, onChunk, true); },";
                }
                StringBuilder v13_4 = new StringBuilder("\n            ");
                String v16_0 = v10_13;
                v13_4.append(v1_0.d);
                v13_4.append("\n            ");
                v13_4.append(v11_1);
                v13_4.append("\n            ");
                v13_4.append(v12_0);
                v13_4.append("\n            ");
                v13_4.append(v8_13);
                v13_4.append("\n            ;(async function() {\n              const pendingRequests = new Map();\n              const pendingRankings = new Map();\n              const pendingCdnAssessments = new Map();\n              let requestSequence = 0;\n              const streamCallbacks = new Map();\nconst requestStreamCapability = function(request, onChunk, browserSession = false) {\n  if (typeof onChunk !== \'function\') throw new TypeError(\'A stream callback is required\');\n  const requestIdentifier = String(Date.now()) + \'-stream-\' + String(++requestSequence);\n  let rejectOperation;\n  const operation = new Promise(function(resolve, reject) {\n    rejectOperation = reject;\n    streamCallbacks.set(requestIdentifier, onChunk);\n    pendingRequests.set(requestIdentifier, {\n      resolve: function(response) { streamCallbacks.delete(requestIdentifier); resolve(response); },\n      reject: function(error) { streamCallbacks.delete(requestIdentifier); reject(error); }\n    });\n    try {\n      if (browserSession) AndroidResolverBridge.browserRequestStreamAsync(requestIdentifier, JSON.stringify(request));\n      else AndroidResolverBridge.requestStreamAsync(requestIdentifier, JSON.stringify(request));\n    } catch (error) {\n      streamCallbacks.delete(requestIdentifier);\n      pendingRequests.delete(requestIdentifier);\n      reject(error);\n    }\n  });\n  operation.cancel = function() {\n    if (!pendingRequests.delete(requestIdentifier)) return;\n    streamCallbacks.delete(requestIdentifier);\n    AndroidResolverBridge.cancelStream(requestIdentifier);\n    const error = new Error(\'Resolver stream canceled\');\n    error.name = \'AbortError\';\n    rejectOperation(error);\n  };\n  return operation;\n};\nglobalThis.__resolverReceiveStreamChunk = async function(requestIdentifier, sequence, responseJson) {\n  const callback = streamCallbacks.get(requestIdentifier);\n  if (!callback) return;\n  try {\n    const response = JSON.parse(responseJson);\n    const decision = await callback(response.body, response);\n    if (streamCallbacks.has(requestIdentifier)) {\n      AndroidResolverBridge.acknowledgeStreamChunk(requestIdentifier, sequence, decision !== false);\n    }\n  } catch (error) {\n    const pending = pendingRequests.get(requestIdentifier);\n    pendingRequests.delete(requestIdentifier);\n    streamCallbacks.delete(requestIdentifier);\n    AndroidResolverBridge.cancelStream(requestIdentifier);\n    if (pending) pending.reject(error);\n  }\n};\n              let sessionOperationActive = false;\n              const resolverInput = ");
                v13_4.append(v2_2);
                v13_4.append(";\n              globalThis.__resolverReceiveResponse = function(requestIdentifier, responseJson) {\n                const pendingRequest = pendingRequests.get(requestIdentifier);\n                if (!pendingRequest) return;\n                pendingRequests.delete(requestIdentifier);\n                try {\n                  const response = JSON.parse(responseJson);\n                  if (response.networkError) {\n                    const failure = new Error(response.error || \'Resolver request failed\');\n                    if (response.error_code) failure.code = response.error_code;\n                    pendingRequest.reject(failure);\n                  } else pendingRequest.resolve(response);\n                } catch (error) {\n                  pendingRequest.reject(error);\n                }\n              };\n              globalThis.__resolverReceiveRanking = function(requestIdentifier, responseJson) {\n                const pendingRanking = pendingRankings.get(requestIdentifier);\n                if (!pendingRanking) return;\n                pendingRankings.delete(requestIdentifier);\n                try {\n                  pendingRanking.resolve(JSON.parse(responseJson));\n                } catch (error) {\n                  pendingRanking.reject(error);\n                }\n              };\n              globalThis.__resolverReceiveCdnAssessment = function(requestIdentifier, responseJson) {\n                const pendingAssessment = pendingCdnAssessments.get(requestIdentifier);\n                if (!pendingAssessment) return;\n                pendingCdnAssessments.delete(requestIdentifier);\n                try {\n                  pendingAssessment.resolve(JSON.parse(responseJson));\n                } catch (error) {\n                  pendingAssessment.reject(error);\n                }\n              };\n              try {\n                if (!globalThis.resolverPlugin || typeof globalThis.resolverPlugin.resolve !== \'function\') {\n                  throw new Error(\'Resolver plugin export is missing\');\n                }\n                const bridgeRequestCapability = function(request) {\n                    return new Promise(function(resolve, reject) {\n                      const requestIdentifier = String(Date.now()) + \'-\' + String(++requestSequence);\n                      pendingRequests.set(requestIdentifier, {resolve: resolve, reject: reject});\n                      AndroidResolverBridge.requestAsync(requestIdentifier, JSON.stringify(request));\n                    });\n                  };\n                const requestCapability = globalThis.__resolverDirectRequestCapability(\n                  bridgeRequestCapability\n                );\n                const rankServersCapability = function(provider, servers) {\n                  return new Promise(function(resolve, reject) {\n                    const requestIdentifier = String(Date.now()) + \'-rank-\' + String(++requestSequence);\n                    pendingRankings.set(requestIdentifier, {resolve: resolve, reject: reject});\n                    AndroidResolverBridge.rankServersAsync(\n                      requestIdentifier,\n                      String(provider),\n                      JSON.stringify(servers),\n                      String(resolverInput.purpose || \'playback\'),\n                      String(resolverInput.ref || \'\').split(\'/\')[0] || \'unknown\'\n                    );\n                  });\n                };\n                const recordServerResultCapability = async function(result) {\n                  AndroidResolverBridge.recordServerResult(JSON.stringify(result));\n                };\n                const assessCdnHostsCapability = function(mediaHosts) {\n                  return new Promise(function(resolve, reject) {\n                    const requestIdentifier = String(Date.now()) + \'-cdn-\' + String(++requestSequence);\n                    pendingCdnAssessments.set(requestIdentifier, {resolve: resolve, reject: reject});\n                    AndroidResolverBridge.assessCdnHostsAsync(\n                      requestIdentifier,\n                      JSON.stringify(mediaHosts)\n                    );\n                  });\n                };\n                const deliverCompletedResult = function(resultEnvelope) {\n                  const serializedResult = JSON.stringify(resultEnvelope);\n                  if (serializedResult.length > 262144) {\n                    throw new Error(\'Resolver result exceeds bridge size limit\');\n                  }\n                  AndroidResolverBridge.complete(serializedResult);\n                };\n                const resolverCapabilities = {\n                  bridgeApiVersion: 14,\n                  supportsSeparateAudio: true,\n                  ");
                v13_4.append(v14_0);
                v13_4.append("\n                  ");
                v13_4.append(v6_6);
                v13_4.append("\n                  ");
                v13_4.append(v4_16);
                v13_4.append("\n                  request: requestCapability,\n                  ");
                v13_4.append(v0_6);
                v13_4.append("\n                  ");
                v13_4.append(v7_9);
                v13_4.append("\n                  emitResult: function(result) {\n                    const serializedResult = JSON.stringify({ok: true, result: result});\n                    if (serializedResult.length <= 262144) {\n                      AndroidResolverBridge.emitResult(serializedResult);\n                    }\n                  },\n                  log: ");
                v13_4.append(v5_17);
                v13_4.append(",\n                  ...globalThis.__resolverMediaCapabilities(\n                    requestCapability,\n                    rankServersCapability,\n                    recordServerResultCapability,\n                    assessCdnHostsCapability\n                  ),\n                  ");
                v13_4.append(v9_10);
                v13_4.append("\n                };\n                const resolverOperation = \'");
                v13_4.append(v3_2);
                v13_4.append("\';\n                const executeOperation = async function() { return resolverOperation === \'prepare_session\'\n                  ? await (function() {\n                      if (typeof globalThis.resolverPlugin.prepareSession !== \'function\') {\n                        throw new Error(\'Resolver session preparation capability is unavailable\');\n                      }\n                      return globalThis.resolverPlugin.prepareSession(resolverInput, resolverCapabilities);\n                    })()\n                  : resolverOperation === \'media_response\'\n                  ? await (typeof globalThis.resolverPlugin.handleMediaResponse === \'function\'\n                      ? globalThis.resolverPlugin.handleMediaResponse(resolverInput, resolverCapabilities)\n                      : {provider: \'");
                v13_4.append(v16_0);
                v13_4.append("\', retry: false})\n                  : resolverOperation === \'server_catalog\'\n                  ? await (function() {\n                      if (typeof globalThis.resolverPlugin.listServers !== \'function\') {\n                        throw new Error(\'Resolver server catalog capability is unavailable\');\n                      }\n                      return globalThis.resolverPlugin.listServers(\n                        resolverInput,\n                        resolverCapabilities\n                      );\n                    })()\n                  : await globalThis.resolverPlugin.resolve(\n                      resolverInput,\n                      resolverCapabilities\n                    ); };\n                // Preserve older declared scripts until they adopt the narrow session capability.\n                const result = ");
                v7_2 = AB.Xy0.t(v13_4, v1_0.l, " && globalThis.resolverPlugin.sessionCoordination !== true\n                  ? await resolverCapabilities.withSessionLock(executeOperation)\n                  : await executeOperation();\n                deliverCompletedResult({ok: true, result: result});\n              } catch (error) {\n                AndroidResolverBridge.complete(JSON.stringify({\n                  ok: false,\n                  error: error && error.message ? error.message : String(error),\n                  website_session: error && typeof error.website_session === \"string\" ? error.website_session : null\n                }));\n              }\n            })();\n        ");
            }
        } else {
            if (v8_1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                boolean v0_3 = v6_1.i;
                String v1_2 = v6_1.h;
                v2_2 = v6_1.g;
                String v7_3 = v6_1.f;
                String v8_6 = v6_1.e;
                Object v6_3 = v6_1.d;
                AB.Nu0.d0(v3_0);
                v5_17 = v0_3;
                v0_0 = v6_3;
                v4_15 = v7_3;
                v27_0 = 0;
                v6_2 = v3_0;
                v3_2 = v1_2;
                v1_0 = v8_6;
            }
        }
        return v7_2;
    }

    public static void e(java.util.concurrent.atomic.AtomicReference p4)
    {
        AB.em2.d(p4, new AB.zl2(6), new AB.zl2(2), new AB.zl2(3));
        return;
    }

    public final Object a(AB.kF1 p12, AB.zk0 p13, AB.GG p14)
    {
        AB.jF1 v0_6;
        if (!(p14 instanceof AB.Zl2)) {
            v0_6 = new AB.Zl2(this, p14);
        } else {
            v0_6 = ((AB.Zl2) p14);
            String v1_5 = ((AB.Zl2) p14).i;
            if ((v1_5 & -2147483648) == 0) {
            } else {
                ((AB.Zl2) p14).i = (v1_5 - -2147483648);
            }
        }
        AB.Ge v13_5;
        AB.tj1 v14_12;
        AB.jF1 v0_7;
        AB.Zl2 v7 = v0_6;
        AB.tj1 v14_4 = v7.g;
        AB.jF1 v0_4 = AB.AH.a;
        String v1_3 = v7.i;
        AB.am2 v8 = "";
        AB.Fe v9_1 = 0;
        try {
            if (v1_3 == null) {
                AB.Nu0.d0(v14_4);
                AB.tj1 v14_11 = this.i;
                if (v14_11 == null) {
                    v14_12 = 0;
                } else {
                    v14_12 = new Long(v14_11.d());
                }
                int v3_2 = this.a.f(p12.j());
                if (v3_2 != 0) {
                    v7.d = this;
                    v7.e = p12;
                    v7.f = v14_12;
                    v7.i = 1;
                    v13_5 = this.f(v3_2, p12, AB.Ll2.b, 0, p13, v7);
                    if (v13_5 != v0_4) {
                        v0_7 = this;
                        AB.Ge v13_12 = ((AB.dE1) v0_7.g.b(AB.dE1.Companion.serializer(), ((String) v13_5)));
                        String v1_9 = AB.em2.m(v13_12.a(), v13_12.b());
                        if (v1_9 == null) {
                            String v1_13;
                            AB.Ge v13_2 = AB.GF1.b(v13_12, p12, new AB.Sh0(v0_7.g(), 19));
                            if (!(v13_2 instanceof AB.Ee)) {
                                v1_13 = 0;
                            } else {
                                v1_13 = ((AB.Ee) v13_2);
                            }
                            String v1_15;
                            if (v1_13 == null) {
                                v1_15 = 0;
                            } else {
                                v1_15 = v1_13.a;
                            }
                            String v1_1;
                            if (!(v1_15 instanceof AB.ye)) {
                                v1_1 = 0;
                            } else {
                                v1_1 = ((AB.ye) v1_15);
                            }
                            if (v1_1 != null) {
                                String v1_2 = v1_1.c();
                                if ((v1_2 != null) && (v14_12 != null)) {
                                    AB.jF1 v0_1 = v0_7.i;
                                    if (v0_1 != null) {
                                        v0_1.h(v14_12.longValue(), v1_2);
                                    }
                                }
                            }
                            if ((v13_2 instanceof AB.Fe)) {
                                v9_1 = ((AB.Fe) v13_2);
                            }
                            if (v9_1 != null) {
                                AB.gn1.P(((AB.tj1) v9_1.a), AB.gn1.H(p12.k(), p12.h()));
                            }
                        } else {
                            return new AB.Ee(v1_9);
                        }
                    } else {
                        return v0_4;
                    }
                } else {
                    return new AB.Ee(new AB.qe("Resolver script is unavailable"));
                }
            } else {
                if (v1_3 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    AB.HF1 v12_16 = v7.f;
                    AB.Ge v13_9 = v7.e;
                    v0_7 = v7.d;
                    AB.Nu0.d0(v14_4);
                    v14_12 = v12_16;
                    p12 = v13_9;
                    v13_5 = v14_4;
                }
            }
        } catch (AB.HF1 v12_11) {
            throw v12_11;
        } catch (AB.HF1 v12_9) {
            AB.HF1 v12_10 = v12_9.getMessage();
            if (v12_10 != null) {
                v8 = v12_10;
            }
            v13_2 = new AB.Ee(new AB.re(v8));
        } catch (AB.HF1 v12_7) {
            AB.HF1 v12_8 = v12_7.getMessage();
            if (v12_8 != null) {
                v8 = v12_8;
            }
            v13_2 = new AB.Ee(new AB.re(v8));
        } catch (AB.HF1 v12_5) {
            AB.jF1 v0_3 = v12_5.getMessage();
            if (v0_3 != null) {
                v8 = v0_3;
            }
            v13_2 = new AB.Ee(new AB.we(v8, v12_5.a));
        }
        return v13_2;
    }

    public final boolean b(AB.Jk1 p5)
    {
        AB.uw0.I(p5, "stream");
        int v0_1 = 0;
        int v1_1 = p5.u;
        if ((v1_1 != 0) && (new AB.FF1(this.n).D(v1_1, p5.b) == 1)) {
            v0_1 = 1;
        }
        return v0_1;
    }

    public final Object c(AB.kF1 p12, AB.GG p13)
    {
        AB.Fe v0_23;
        if (!(p13 instanceof AB.Vl2)) {
            v0_23 = new AB.Vl2(this, p13);
        } else {
            v0_23 = ((AB.Vl2) p13);
            AB.WF1 v1_11 = ((AB.Vl2) p13).i;
            if ((v1_11 & -2147483648) == 0) {
            } else {
                ((AB.Vl2) p13).i = (v1_11 - -2147483648);
            }
        }
        AB.WF1 v1_13;
        String v13_15;
        AB.Fe v0_24;
        AB.Vl2 v7 = v0_23;
        String v13_3 = v7.g;
        AB.Fe v0_10 = AB.AH.a;
        AB.WF1 v1_4 = v7.i;
        AB.fG1 v8 = "";
        try {
            if (v1_4 == null) {
                AB.Nu0.d0(v13_3);
                v13_15 = this.a.f(p12.j());
                if (v13_15 != null) {
                    AB.WF1 v1_10 = AB.vv1.w(v13_15, p12.l());
                    if (v1_10 != null) {
                        if (!AB.uw0.A(v1_10.a(), p12.j())) {
                            v1_10 = 0;
                        }
                        if (v1_10 != null) {
                            return new AB.Fe(v1_10);
                        }
                    }
                    AB.Wl2 v6_1 = new AB.Wl2();
                    v7.d = this;
                    v7.e = p12;
                    v7.f = v13_15;
                    v7.i = 1;
                    v1_13 = this.f(v13_15, p12, AB.Ll2.e, 0, v6_1, v7);
                    if (v1_13 != v0_10) {
                        v0_24 = this;
                        AB.Fe v0_30 = ((AB.cG1) v0_24.g.b(AB.cG1.Companion.serializer(), ((String) v1_13)));
                        AB.WF1 v1_17 = AB.em2.m(v0_30.a(), v0_30.c());
                        if (v1_17 == null) {
                            AB.Fe v12_6;
                            AB.WF1 v1_18 = v0_30.b();
                            if (v0_30.c()) {
                                if (v1_18 != null) {
                                    AB.Fe v0_4 = AB.xu0.w(AB.r22.U0(v1_18.a()).toString());
                                    if (v0_4 != null) {
                                        Object v2_1 = new AB.IF1(v0_4);
                                        if (!v0_4.equals(p12.j())) {
                                            v2_1 = 0;
                                        } else {
                                        }
                                        AB.Fe v12_3;
                                        if (v2_1 == null) {
                                            v12_3 = 0;
                                        } else {
                                            v12_3 = v2_1.a;
                                        }
                                        if (v12_3 != null) {
                                            AB.Fe v0_7 = ((Iterable) v1_18.b());
                                            AB.WF1 v1_2 = new java.util.ArrayList();
                                            AB.Fe v0_8 = v0_7.iterator();
                                            while (v0_8.hasNext()) {
                                                Object v2_7 = ((AB.ZF1) v0_8.next());
                                                Object v3_5 = AB.r22.U0(v2_7.b()).toString().toLowerCase(java.util.Locale.ROOT);
                                                AB.uw0.H(v3_5, "toLowerCase(...)");
                                                if (!AB.em2.a().e(v3_5)) {
                                                    v3_5 = 0;
                                                } else {
                                                }
                                                AB.VF1 v4_10;
                                                if (v3_5 != null) {
                                                    Object v2_10 = AB.r22.U0(v2_7.a()).toString();
                                                    if (AB.r22.s0(v2_10)) {
                                                        v2_10 = v3_5;
                                                    }
                                                    v4_10 = new AB.VF1(v3_5, v2_10);
                                                } else {
                                                    v4_10 = 0;
                                                }
                                                if (v4_10 != null) {
                                                    v1_2.add(v4_10);
                                                }
                                            }
                                            AB.Fe v0_11 = new java.util.HashSet();
                                            Object v2_4 = new java.util.ArrayList();
                                            AB.WF1 v1_3 = v1_2.iterator();
                                            while (v1_3.hasNext()) {
                                                Object v3_1 = v1_3.next();
                                                if (v0_11.add(((AB.VF1) v3_1).a())) {
                                                    v2_4.add(v3_1);
                                                }
                                            }
                                            if (!v2_4.isEmpty()) {
                                                v12_6 = new AB.Fe(new AB.WF1(v12_3, v13_15.k, v2_4));
                                            } else {
                                                v12_6 = new AB.Ee(new AB.re("Resolver server catalog is empty"));
                                            }
                                        }
                                    }
                                    return new AB.Ee(new AB.re("Resolver server catalog provider is invalid"));
                                } else {
                                }
                            }
                            AB.Fe v12_8 = v0_30.a();
                            if (AB.r22.s0(v12_8)) {
                                v12_8 = "Resolver server catalog failed";
                            }
                            v12_6 = new AB.Ee(new AB.re(v12_8));
                        } else {
                            return new AB.Ee(v1_17);
                        }
                    } else {
                        return v0_10;
                    }
                } else {
                    return new AB.Ee(new AB.qe("Resolver script is unavailable"));
                }
            } else {
                if (v1_4 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    AB.Fe v12_25 = v7.f;
                    AB.Fe v0_26 = v7.e;
                    AB.WF1 v1_14 = v7.d;
                    AB.Nu0.d0(v13_3);
                    v13_15 = v12_25;
                    p12 = v0_26;
                    v0_24 = v1_14;
                    v1_13 = v13_3;
                }
            }
        } catch (AB.Fe v12_18) {
            throw v12_18;
        } catch (AB.Fe v12_16) {
            AB.Fe v12_17 = v12_16.getMessage();
            if (v12_17 != null) {
                v8 = v12_17;
            }
            String v13_12 = new AB.Ee(new AB.re(v8));
            v12_6 = v13_12;
        } catch (AB.Fe v12_14) {
            AB.Fe v12_15 = v12_14.getMessage();
            if (v12_15 != null) {
                v8 = v12_15;
            }
            v13_12 = new AB.Ee(new AB.re(v8));
        } catch (AB.Fe v12_12) {
            AB.WF1 v1_7 = v12_12.getMessage();
            if (v1_7 != null) {
                v8 = v1_7;
            }
            v13_12 = new AB.Ee(new AB.we(v8, v12_12.a));
        }
        return v12_6;
    }

    public final Object f(AB.OF1 p48, AB.kF1 p49, AB.Ll2 p50, AB.tF1 p51, AB.zk0 p52, AB.GG p53)
    {
        String v5_1;
        if (!(p53 instanceof AB.Nl2)) {
            v5_1 = new AB.Nl2(this, p53);
        } else {
            v5_1 = ((AB.Nl2) p53);
            AB.me1 v6_12 = ((AB.Nl2) p53).l;
            if ((v6_12 & -2147483648) == 0) {
            } else {
                ((AB.Nl2) p53).l = (v6_12 - -2147483648);
            }
        }
        AB.me1 v3_6;
        AB.Ql2 v14_11;
        boolean v41;
        AB.j11 v2_9;
        AB.j11 v18_1;
        AB.Ll2 v44;
        AB.me1 v6_0;
        AB.wV1 v12_0;
        AB.wV1 v12_5;
        AB.zl2 v11_6;
        String v9_16;
        String v4_4;
        String v5_3;
        String v4_0;
        String v8_1;
        AB.me1 v6_10;
        int v20_2;
        AB.zl2 v11_2;
        AB.Nl2 v13 = v5_1;
        Exception v0_1 = v13.j;
        String v5_2 = AB.AH.a;
        AB.me1 v6_4 = v13.l;
        AB.Ql2 v7_1 = AB.xe.g;
        int v10_1 = 0;
        try {
            if (v6_4 == null) {
                AB.Nu0.d0(v0_1);
                v13.d = this;
                v13.e = p48;
                v13.f = p49;
                v13.g = p50;
                v13.h = p51;
                v13.i = p52;
                v13.l = 1;
                AB.Ql2 v14_10 = this.j.a(v13);
                if (v14_10 != v5_2) {
                    v20_2 = p51;
                    v11_6 = p50;
                    v8_1 = this;
                    v14_11 = p48;
                    v0_1 = v14_10;
                    v12_5 = p49;
                    v6_10 = p52;
                    Exception v0_24 = ((AB.Ge) v0_1);
                    if (!(v0_24 instanceof AB.Ee)) {
                        String v4_7;
                        if (v11_6 != AB.Ll2.b) {
                            v4_7 = 0;
                        } else {
                            Exception v0_26;
                            if (v12_5 == null) {
                                v0_26 = 0;
                            } else {
                                v0_26 = v12_5.j();
                            }
                            Exception v0_27;
                            if (v0_26 != null) {
                                v0_27 = v0_26.equals("moviebox");
                            } else {
                                v0_27 = 0;
                            }
                            if ((v0_27 == null) || (!AB.uw0.A(v14_11.a, v12_5.j()))) {
                            } else {
                                Exception v0_32 = ((AB.wS0) v8_1.k.g());
                                AB.zl2 v15_13 = v8_1.l;
                                if ((v15_13 == null) || (v0_32 == null)) {
                                } else {
                                    v4_7 = new AB.j11(v12_5, v0_32, v15_13);
                                }
                            }
                        }
                        AB.zl2 v15_1 = new AB.Rl2(v8_1, v14_11, v12_5, v11_6, v20_2, v4_7, 0);
                        v13.d = v8_1;
                        v13.e = v14_11;
                        v13.f = v12_5;
                        v13.g = v11_6;
                        v13.h = v6_10;
                        v13.i = v4_7;
                        v13.l = 2;
                        v0_1 = AB.rf2.n0(AB.eZ.a, v15_1, v13);
                        if (v0_1 != v5_2) {
                            v41 = v4_7;
                            v18_1 = v6_10;
                            v4_0 = v12_5;
                            v6_0 = v14_11;
                            v12_0 = v11_6;
                            AB.Ql2 v14_2;
                            v11_2 = v8_1;
                            Exception v0_5 = ((String) v0_1);
                            String v8_2 = AB.rO.c();
                            AB.zl2 v15_5 = new java.util.concurrent.atomic.AtomicReference(0);
                            int v20_0 = AB.jF1.a;
                            if (v4_0 == null) {
                                v14_2 = v20_0;
                            } else {
                                v14_2 = v4_0.k();
                                if (v14_2 == null) {
                                }
                            }
                            AB.me1 v3_4;
                            if (v4_0 == null) {
                                v3_4 = 0;
                            } else {
                                v3_4 = v4_0.h();
                            }
                            AB.xt v39;
                            AB.HF1 v34 = AB.gn1.H(v14_2, v3_4);
                            AB.Ql2 v14_3 = v13.b;
                            AB.uw0.F(v14_3);
                            AB.Ql2 v14_4 = AB.rf2.b(v14_3);
                            String v9_1 = new AB.zl2(1);
                            AB.j11 v2_4 = new AB.Sl2;
                            int v10_2 = v14_4;
                            String v1_1 = v15_5;
                            v2_4(v4_0, v11_2, v34, v18_1, 0);
                            v3_6 = new AB.me1(v10_2, v9_1, v2_4);
                            AB.j11 v2_6 = v11_2.i;
                            if (v11_2.h == null) {
                                v44 = v7_1;
                                v39 = 0;
                            } else {
                                AB.Ql2 v7_3;
                                int v10_3 = v11_2.m;
                                AB.uw0.H(v10_3, "applicationContext");
                                AB.Ql2 v14_7 = v6_0.a;
                                AB.zl2 v15_7 = v11_2.g();
                                v44 = v7_1;
                                if (v12_0 == AB.Ll2.c) {
                                    v7_3 = 0;
                                } else {
                                    v7_3 = 1;
                                }
                                v39 = new AB.VC1(v10_3, v14_7, v15_7, v7_3);
                            }
                            AB.jF1 v31;
                            AB.Ql2 v7_5 = new AB.Sh0(v11_2.g(), 16);
                            if (v4_0 == null) {
                                v31 = v20_0;
                            } else {
                                String v4_2 = v4_0.k();
                                if (v4_2 != null) {
                                    v31 = v4_2;
                                }
                            }
                            String v4_3 = new com.community.newroom.data.resolver.ResolverJavascriptBridge;
                            com.community.newroom.data.resolver.ResolverJavascriptBridge v23 = v4_3;
                            String v9_7 = new AB.pb1;
                            AB.pb1 v35 = v9_7;
                            v9_7(24, v3_6);
                            String v9_8 = new AB.pb1;
                            AB.pb1 v36 = v9_8;
                            v9_8(25, v1_1);
                            v23(v6_0, v11_2.b, v11_2.c, v11_2.h, v11_2.n, v11_2.d, v11_2.e, v31, v11_2.g, v8_2, v34, v35, v36, 0, v2_6, v39, v7_5, v41, 8192, 0);
                            try {
                                AB.Ql2 v7_6 = new AB.Ql2;
                                v7_6(v11_2, v1_1, v6_0, v4_3, v0_5, 0);
                                v13.d = v11_2;
                                v13.e = v8_2;
                                v13.f = v1_1;
                                v13.g = v3_6;
                                v13.h = v4_3;
                                v13.i = 0;
                                v13.l = 3;
                            } catch (Exception v0_10) {
                                String v8_3 = v1_1;
                                AB.me1 v6_6 = v3_6;
                                v2_9 = v4_3;
                                v6_6.b();
                                v2_9.cancel();
                                v11_2.getClass();
                                AB.am2.e(v8_3);
                                throw v0_10;
                            } catch (Exception v0_9) {
                                v8_3 = v1_1;
                                v6_6 = v3_6;
                                v2_9 = v4_3;
                                v6_6.b();
                                v2_9.cancel();
                                v11_2.getClass();
                                AB.am2.e(v8_3);
                                Exception v0_11 = v0_9.getMessage();
                                if (v0_11 == null) {
                                    v0_11 = "";
                                }
                                throw new AB.Kl2("Resolver WebView could not be created: ".concat(v0_11), v44);
                            }
                            if (AB.rf2.n0(AB.LJ0.a.f, v7_6, v13) != v5_2) {
                                v2_9 = v4_3;
                                v9_16 = v8_2;
                                v4_4 = v1_1;
                                String v1_2 = v11_2;
                                try {
                                    try {
                                        String v8_7 = new AB.PL(v9_16, 0, 8);
                                        String v9_19 = new AB.PL(v3_6, 0, 9);
                                        int v10_8 = new AB.PL(v2_9, 0, 10);
                                        AB.zl2 v11_5 = new AB.zl2(4);
                                        AB.wV1 v12_4 = new AB.wV1(2);
                                        v13.d = v1_2;
                                        v13.e = v4_4;
                                        v13.f = v3_6;
                                        v13.g = v2_9;
                                        v13.h = 0;
                                        v13.l = 4;
                                        v0_1 = AB.em2.c(1000, v8_7, v9_19, v10_8, v11_5, v12_4, v13);
                                    } catch (Exception v0_20) {
                                        v5_3 = v1_2;
                                    }
                                    if (v0_1 != v5_2) {
                                        v5_3 = v1_2;
                                        Exception v0_23 = ((String) v0_1);
                                        v3_6.b();
                                        v2_9.cancel();
                                        v5_3.getClass();
                                        AB.am2.e(v4_4);
                                        return v0_23;
                                    } else {
                                        return v5_2;
                                    }
                                } catch (Exception v0_10) {
                                    v11_2 = v1_2;
                                    v6_6 = v3_6;
                                    v8_3 = v4_4;
                                } catch (Exception v0_9) {
                                    v11_2 = v1_2;
                                    v6_6 = v3_6;
                                    v8_3 = v4_4;
                                }
                            } else {
                                return v5_2;
                            }
                        } else {
                            return v5_2;
                        }
                    } else {
                        AB.j11 v2_1;
                        Exception v0_2 = ((AB.Ee) v0_24);
                        AB.j11 v2_0 = v0_2.a;
                        if (!(v2_0 instanceof AB.qe)) {
                            if (!(v2_0 instanceof AB.we)) {
                                v2_1 = "WebView initialization failed";
                            } else {
                                v2_1 = ((AB.we) v2_0).c();
                            }
                        } else {
                            v2_1 = ((AB.qe) v2_0).b();
                        }
                        Exception v0_3 = v0_2.a;
                        if ((v0_3 instanceof AB.we)) {
                            v10_1 = ((AB.we) v0_3);
                        }
                        if (v10_1 != 0) {
                            Exception v0_4 = v10_1.b();
                            if (v0_4 != null) {
                                v7_1 = v0_4;
                            }
                        }
                        throw new AB.Kl2(v2_1, v7_1);
                    }
                } else {
                    return v5_2;
                }
            } else {
                if (v6_4 == 1) {
                    v6_10 = ((AB.zk0) v13.i);
                    String v8_9 = ((AB.tF1) v13.h);
                    v11_6 = ((AB.Ll2) v13.g);
                    v12_5 = ((AB.kF1) v13.f);
                    v14_11 = ((AB.OF1) v13.e);
                    AB.zl2 v15_9 = v13.d;
                    AB.Nu0.d0(v0_1);
                    v20_2 = v8_9;
                    v8_1 = v15_9;
                } else {
                    if (v6_4 == 2) {
                        AB.me1 v6_3 = ((AB.j11) v13.i);
                        AB.zl2 v11_1 = ((AB.zk0) v13.h);
                        v12_0 = ((AB.Ll2) v13.g);
                        AB.Ql2 v14_1 = ((AB.kF1) v13.f);
                        AB.zl2 v15_3 = ((AB.OF1) v13.e);
                        v8_1 = v13.d;
                        AB.Nu0.d0(v0_1);
                        v41 = v6_3;
                        v18_1 = v11_1;
                        v4_0 = v14_1;
                        v6_0 = v15_3;
                    } else {
                        if (v6_4 == 3) {
                            v2_9 = ((com.community.newroom.data.resolver.ResolverJavascriptBridge) v13.h);
                            v6_6 = ((AB.me1) v13.g);
                            v8_3 = ((java.util.concurrent.atomic.AtomicReference) v13.f);
                            v9_16 = ((AB.MA) v13.e);
                            v11_2 = v13.d;
                            try {
                                AB.Nu0.d0(v0_1);
                                v3_6 = v6_6;
                                v44 = v7_1;
                                v4_4 = v8_3;
                            } catch (Exception v0_10) {
                            } catch (Exception v0_9) {
                                v44 = v7_1;
                            }
                        } else {
                            if (v6_4 != 4) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                v2_9 = ((com.community.newroom.data.resolver.ResolverJavascriptBridge) v13.g);
                                v3_6 = ((AB.me1) v13.f);
                                v4_4 = ((java.util.concurrent.atomic.AtomicReference) v13.e);
                                v5_3 = v13.d;
                                AB.Nu0.d0(v0_1);
                                v0_23 = ((String) v0_1);
                                v3_6.b();
                                v2_9.cancel();
                                v5_3.getClass();
                                AB.am2.e(v4_4);
                                return v0_23;
                            }
                        }
                    }
                }
            }
        } catch (Exception v0_20) {
        }
        v3_6.b();
        v2_9.cancel();
        v5_3.getClass();
        AB.am2.e(v4_4);
        throw v0_20;
    }

    public final AB.xt g()
    {
        return ((AB.xt) this.o.getValue());
    }

    public final Object h(AB.rt p19, AB.DG p20)
    {
        AB.rt v1_1;
        if (!(p20 instanceof AB.Tl2)) {
            v1_1 = new AB.Tl2(this, p20);
        } else {
            v1_1 = ((AB.Tl2) p20);
            AB.am2 v2_2 = ((AB.Tl2) p20).h;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((AB.Tl2) p20).h = (v2_2 - -2147483648);
            }
        }
        AB.am2 v2_4;
        AB.rt v1_8;
        AB.Tl2 v7 = v1_1;
        AB.qF1 v0_1 = v7.f;
        AB.AH v9 = AB.AH.a;
        AB.rt v1_2 = v7.h;
        AB.jt v10 = AB.ht.a;
        try {
            if (v1_2 == null) {
                AB.Nu0.d0(v0_1);
                if (this.g().d(p19.d(), p19.e())) {
                    AB.qF1 v0_5 = this.a.f(p19.d());
                    if (v0_5 != null) {
                        AB.tF1 v5 = new AB.tF1;
                        v5(p19.f(), p19.g(), p19.c(), p19.a(), p19.e(), p19.b());
                        AB.Ul2 v6_1 = new AB.Ul2();
                        v7.d = this;
                        v7.e = p19;
                        v7.h = 1;
                        v0_1 = this.f(v0_5, 0, AB.Ll2.d, v5, v6_1, v7);
                        if (v0_1 != v9) {
                            v2_4 = this;
                            v1_8 = p19;
                        } else {
                            return v9;
                        }
                    } else {
                        return v10;
                    }
                } else {
                    return v10;
                }
            } else {
                if (v1_2 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v1_8 = v7.e;
                    v2_4 = v7.d;
                    AB.Nu0.d0(v0_1);
                }
            }
        } catch (AB.qF1 v0_11) {
            throw v0_11;
        } catch (java.util.concurrent.CancellationException) {
            return v10;
        }
        v10 = AB.Zm1.l(((AB.qF1) v2_4.g.b(AB.qF1.Companion.serializer(), ((String) v0_1))), v1_8.d(), new AB.Sh0(v2_4.g(), 18));
        return v10;
    }

    public final Object i(String p10, AB.GG p11)
    {
        AB.am2 v0_3;
        if (!(p11 instanceof AB.Xl2)) {
            v0_3 = new AB.Xl2(this, p11);
        } else {
            v0_3 = ((AB.Xl2) p11);
            AB.am2 v1_3 = ((AB.Xl2) p11).h;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((AB.Xl2) p11).h = (v1_3 - -2147483648);
            }
        }
        AB.am2 v0_5;
        AB.Xl2 v7 = v0_3;
        Object v11_1 = v7.f;
        AB.am2 v0_1 = AB.AH.a;
        AB.am2 v1_1 = v7.h;
        try {
            if (v1_1 == null) {
                AB.Nu0.d0(v11_1);
                Object v11_3 = this.a.f(p10);
                if (v11_3 != null) {
                    if (!v11_3.l) {
                        v11_3 = 0;
                    }
                    if (v11_3 != null) {
                        AB.Yl2 v6_1 = new AB.Yl2();
                        v7.d = this;
                        v7.e = p10;
                        v7.h = 1;
                        v11_1 = this.f(v11_3, 0, AB.Ll2.c, 0, v6_1, v7);
                        if (v11_1 != v0_1) {
                            v0_5 = this;
                            AB.Ee v10_7 = AB.on1.O(((AB.JG1) v0_5.g.b(AB.JG1.Companion.serializer(), ((String) v11_1))), p10, System.currentTimeMillis());
                        } else {
                            return v0_1;
                        }
                    }
                }
                return new AB.Ee(new AB.qe("Resolver session preparation is unavailable"));
            } else {
                if (v1_1 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    p10 = v7.e;
                    v0_5 = v7.d;
                    AB.Nu0.d0(v11_1);
                }
            }
        } catch (AB.Ee v10_10) {
            throw v10_10;
        } catch (java.util.concurrent.CancellationException) {
            v10_7 = new AB.Ee(new AB.re("Invalid resolver preparation response"));
        } catch (java.util.concurrent.CancellationException) {
            v10_7 = new AB.Ee(new AB.re("Invalid resolver preparation response"));
        } catch (AB.Ee v10_5) {
            v10_7 = new AB.Ee(new AB.we("Resolver preparation failed", v10_5.a));
        }
        return v10_7;
    }
}
