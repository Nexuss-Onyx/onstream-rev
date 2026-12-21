// class: LAB/Ql2;
// dex: classes2.dex
// decompiled with androguard 4.1.4 DecompilerDAD

package AB;
public final class Ql2 extends AB.p42 implements AB.zk0 {
    public final synthetic AB.am2 e;
    public final synthetic java.util.concurrent.atomic.AtomicReference f;
    public final synthetic AB.OF1 g;
    public final synthetic com.community.newroom.data.resolver.ResolverJavascriptBridge h;
    public final synthetic String i;

    public Ql2(AB.am2 p1, java.util.concurrent.atomic.AtomicReference p2, AB.OF1 p3, com.community.newroom.data.resolver.ResolverJavascriptBridge p4, String p5, AB.DG p6)
    {
        this.e = p1;
        this.f = p2;
        this.g = p3;
        this.h = p4;
        this.i = p5;
        super(2, p6);
        return;
    }

    public final Object p(Object p1, Object p2)
    {
        return ((AB.Ql2) this.q(((AB.DG) p2), ((AB.zH) p1))).s(AB.Bg2.a);
    }

    public final AB.DG q(AB.DG p8, Object p9)
    {
        p9 = new AB.Ql2;
        p9(this.e, this.f, this.g, this.h, this.i, p8);
        return p9;
    }

    public final Object s(Object p10)
    {
        AB.Nu0.d0(p10);
        android.webkit.WebView v10_2 = new android.webkit.WebView(this.e.m);
        String v0_3 = this.f;
        v0_3.set(v10_2);
        v10_2.getSettings().setJavaScriptEnabled(1);
        String v3_0 = 0;
        v10_2.getSettings().setAllowFileAccess(0);
        v10_2.getSettings().setAllowContentAccess(0);
        v10_2.getSettings().setDomStorageEnabled(1);
        boolean v1_3 = v10_2.getSettings();
        String v4_0 = this.g;
        AB.uw0.I(v4_0, "bundle");
        int v5_1 = v4_0.f;
        String v4_1 = v4_0.a;
        if (AB.Qv0.F(v5_1) != null) {
            v3_0 = 1;
        } else {
            AB.uw0.I(v4_1, "provider");
            if (AB.uw0.A(v4_1, "flixer")) {
            }
        }
        v1_3.setBlockNetworkLoads((1 ^ v3_0));
        v10_2.setWebChromeClient(new AB.Ol2());
        v10_2.setWebViewClient(new AB.Pl2(v0_3, this.i));
        v10_2.addJavascriptInterface(this.h, "AndroidResolverBridge");
        String v0_4 = AB.Qv0.F(v5_1);
        if (v0_4 == null) {
            AB.uw0.I(v4_1, "provider");
            if (!AB.uw0.A(v4_1, "flixer")) {
                v0_4 = "https://resolver.local/";
            } else {
                v0_4 = "https://flixer.gd/";
            }
        }
        v10_2.loadDataWithBaseURL(v0_4, "<html><head><meta charset=\"utf-8\"></head><body></body></html>", "text/html", "UTF-8", 0);
        return v10_2;
    }
}
