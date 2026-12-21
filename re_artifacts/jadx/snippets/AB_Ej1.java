// class: LAB/Ej1;
// dex: classes.dex
// decompiled with androguard 4.1.4 DecompilerDAD

package AB;
public final class Ej1 extends AB.db0 {
    public final AB.vk0 b;
    public final AB.wk0 c;
    public AB.dh1 d;

    public Ej1()
    {
        this.b = AB.Dj1.i;
        this.c = 0;
        return;
    }

    public static void D(AB.Ej1 p1, String p2)
    {
        AB.dh1 v1_1 = p1.d;
        if (v1_1 != null) {
            v1_1.a(p2, "network");
        }
        return;
    }

    public final void B(AB.qy1 p1, AB.Sm0 p2)
    {
        AB.uw0.I(p1, "call");
        AB.Ej1.D(this, "http_tls_end");
        return;
    }

    public final void C(AB.qy1 p2)
    {
        AB.uw0.I(p2, "call");
        AB.Ej1.D(this, "http_tls_start");
        return;
    }

    public final void d(AB.qy1 p1)
    {
        AB.Ej1.D(this, "http_call_end");
        return;
    }

    public final void e(AB.qy1 p2, java.io.IOException p3)
    {
        p2 = this.d;
        if (p2 != null) {
            p2.a("http_call_failed", "network_error");
        }
        return;
    }

    public final void f(AB.qy1 p4)
    {
        String v4_1 = p4.b;
        if (v4_1.a.b().equals("/wefeed-mobile-bff/subject-api/play-info")) {
            String v4_2 = v4_1.a.h("subjectId");
            if (v4_2 == null) {
                v4_2 = "";
            }
            String v4_3 = "play_info_http:".concat(v4_2);
            AB.uY0 v1_1 = this.c;
            if (v1_1 == null) {
                v1_1 = new AB.uY0(13);
            }
            this.d = new AB.dh1(v4_3, this.b, v1_1);
            AB.Ej1.D(this, "http_call_start");
            return;
        } else {
            return;
        }
    }

    public final void h(AB.qy1 p1, java.net.InetSocketAddress p2, java.net.Proxy p3, AB.lw1 p4)
    {
        AB.uw0.I(p1, "call");
        AB.uw0.I(p2, "inetSocketAddress");
        AB.Ej1.D(this, "http_connect_end");
        return;
    }

    public final void j(AB.qy1 p1, java.net.InetSocketAddress p2, java.net.Proxy p3)
    {
        AB.uw0.I(p1, "call");
        AB.uw0.I(p2, "inetSocketAddress");
        AB.Ej1.D(this, "http_connect_start");
        return;
    }

    public final void m(AB.qy1 p1, String p2, java.util.List p3)
    {
        AB.uw0.I(p1, "call");
        AB.Ej1.D(this, "http_dns_end");
        return;
    }

    public final void n(AB.qy1 p1, String p2)
    {
        AB.uw0.I(p1, "call");
        AB.Ej1.D(this, "http_dns_start");
        return;
    }

    public final void t(AB.qy1 p2, AB.wB1 p3)
    {
        AB.uw0.I(p2, "call");
        AB.uw0.I(p3, "request");
        AB.Ej1.D(this, "http_request_headers_end");
        return;
    }

    public final void u(AB.qy1 p2)
    {
        AB.uw0.I(p2, "call");
        AB.Ej1.D(this, "http_request_headers_start");
        return;
    }

    public final void v(AB.qy1 p1, long p2)
    {
        AB.uw0.I(p1, "call");
        AB.Ej1.D(this, "http_response_body_end");
        return;
    }

    public final void w(AB.qy1 p2)
    {
        AB.uw0.I(p2, "call");
        AB.Ej1.D(this, "http_response_body_start");
        return;
    }

    public final void y(AB.qy1 p1, AB.yH1 p2)
    {
        AB.uw0.I(p1, "call");
        AB.Ej1.D(this, "http_response_headers_end");
        return;
    }

    public final void z(AB.qy1 p2)
    {
        AB.uw0.I(p2, "call");
        AB.Ej1.D(this, "http_response_headers_start");
        return;
    }
}
