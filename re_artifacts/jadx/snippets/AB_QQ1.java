// class: LAB/QQ1;
// dex: classes.dex
// decompiled with androguard 4.1.4 DecompilerDAD

package AB;
public final class QQ1 implements AB.aw0 {
    public static final java.util.List g;
    public final AB.Jk0 a;
    public final AB.Jk0 b;
    public final AB.KQ1 c;
    public final AB.vk0 d;
    public final AB.Ek0 e;
    public final AB.vk0 f;

    static QQ1()
    {
        String v2 = "/wefeed-mobile-bff/";
        AB.QQ1.g = AB.Bz.d0(new String[] {"/api/v1/account/", "/scripts/"}));
        return;
    }

    public QQ1(AB.wk0 p5, AB.vk0 p6, AB.KQ1 p7)
    {
        AB.Fp1 v1_1 = new AB.Fp1(1);
        AB.ls1 v2_2 = new AB.ls1(7);
        this.a = ((AB.Jk0) p5);
        this.b = ((AB.Jk0) p6);
        this.c = p7;
        this.d = AB.PQ1.i;
        this.e = v1_1;
        this.f = v2_2;
        return;
    }

    public final AB.yH1 a(AB.xA0 p22)
    {
        AB.wB1 v10_1 = ((AB.wB1) p22.i);
        if (((Boolean) this.a.a(v10_1.a.d)).booleanValue()) {
            AB.QQ1 v1_10 = ((Iterable) AB.QQ1.g);
            AB.wB1 v2_12 = v10_1.a.b();
            if ((!(v1_10 instanceof java.util.Collection)) || (!((java.util.Collection) v1_10).isEmpty())) {
                AB.QQ1 v1_14 = v1_10.iterator();
                while (v1_14.hasNext()) {
                    if (AB.y22.a0(v2_12, ((String) v1_14.next()), 0)) {
                        AB.QQ1 v1_22;
                        String v11 = v10_1.b;
                        String v12 = v10_1.a.b();
                        AB.QQ1 v1_18 = v10_1.a.d();
                        if ((v1_18 != null) && (v1_18.length() != 0)) {
                            AB.wB1 v2_17 = new char[1];
                            v2_17[0] = 38;
                            v1_22 = AB.Az.g1(((Iterable) AB.Az.u1(((Iterable) AB.r22.G0(v1_18, v2_17, 0, 6)))), "&", 0, 0, 0, 62);
                        } else {
                            v1_22 = "";
                        }
                        String v15_0;
                        String v13_2 = v1_22;
                        AB.QQ1 v1_24 = v10_1.d;
                        AB.wB1 v14_0 = 0;
                        if (v1_24 != null) {
                            String v3_15;
                            String v3_14 = v1_24.g0();
                            if (v3_14 == null) {
                                v3_15 = 0;
                            } else {
                                v3_15 = v3_14.b;
                            }
                            if (!AB.uw0.A(v3_15, "multipart")) {
                                String v3_18 = new AB.Ft();
                                v1_24.M0(v3_18);
                                AB.QQ1 v1_26 = v3_18.C(v3_18.b);
                                if (v1_26.length != 0) {
                                    String v15_2 = java.security.MessageDigest.getInstance("SHA-256").digest(v1_26);
                                    AB.uw0.H(v15_2, "digest(...)");
                                    v15_0 = AB.Xi.S0(v15_2, "", 0, 0, new AB.TK1(10), 30);
                                } else {
                                    v15_0 = "e3b0c44298fc1c149afbf4c8996fb92427ae41e4649b934ca495991b7852b855";
                                }
                            }
                        }
                        AB.yH1 v9_0;
                        AB.yH1 v6_2;
                        AB.QQ1 v1_4 = this.b(v10_1, v11, v12, v13_2, v15_0);
                        AB.yH1 v6_1 = p22.f(v1_4);
                        AB.wB1 v2_1 = v6_1.d;
                        if (v2_1 != 401) {
                            v9_0 = v6_1;
                            if ((v2_1 != 429) || ((AB.y22.a0(v12, "/api/v1/account/", 0)) || ((AB.y22.a0(v12, "/api/v1/membership/", 0)) || (AB.dT1.D0(new String[] {"/wefeed-mobile-bff/feedback/submit", "/wefeed-mobile-bff/feedback/upload"})).contains(v12))))) {
                                v6_2 = v9_0;
                            } else {
                                this.f.g();
                                v9_0.close();
                                v6_2 = p22.f(v1_4);
                            }
                        } else {
                            try {
                                Throwable v0_14;
                                Throwable v0_12 = ((AB.Hx0) AB.Jx0.h(AB.lx0.d.d(v6_1.m(4096).p())).get("error"));
                            } catch (Throwable v0_13) {
                                v0_14 = AB.Nu0.r(v0_13);
                                if ((v0_14 instanceof AB.DH1)) {
                                    v0_14 = 0;
                                }
                                if (!AB.uw0.A(((String) v0_14), "signature_expired")) {
                                    v9_0 = v6_1;
                                } else {
                                    Throwable v0_19 = AB.yH1.j(v6_1, "X-Server-Time");
                                    if (v0_19 == null) {
                                        v9_0 = v6_1;
                                    } else {
                                        Throwable v0_20 = AB.y22.f0(v0_19);
                                        if (v0_20 == null) {
                                        } else {
                                            String v4_2 = this.c;
                                            Throwable v0_22 = (v0_20.longValue() - (((Number) this.d.g()).longValue() / 1000));
                                            try {
                                                v4_2.d.set(v0_22);
                                                v4_2.c = 1;
                                                v4_2.b.a(Long.valueOf(v0_22));
                                                v9_0 = v6_1;
                                                v14_0 = this.b(v10_1, v11, v12, v13_2, v15_0);
                                            } catch (Throwable v0_24) {
                                                throw v0_24;
                                            }
                                        }
                                    }
                                    if (v14_0 == null) {
                                    } else {
                                        v9_0.close();
                                        v6_2 = p22.f(v14_0);
                                    }
                                }
                            }
                            if (v0_12 == null) {
                                v0_14 = 0;
                            } else {
                                v0_14 = AB.Jx0.i(v0_12).b();
                            }
                        }
                        return v6_2;
                    }
                }
            }
        }
        return p22.f(v10_1);
    }

    public final AB.wB1 b(AB.wB1 p11, String p12, String p13, String p14, String p15)
    {
        String v0_1 = String.valueOf((this.c.a() + (((Number) this.d.g()).longValue() / 1000)));
        String v12_2 = ((String) this.e.b(p12, p13, p14, p15, v0_1));
        AB.wB1 v11_1 = p11.b();
        v11_1.u("X-Timestamp", v0_1);
        v11_1.u("X-Signature", v12_2);
        v11_1.u("X-Install-Id", ((String) this.b.g()));
        return v11_1.i();
    }
}
