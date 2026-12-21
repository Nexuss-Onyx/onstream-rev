// class: LAB/t01;
// dex: classes.dex
// decompiled with androguard 4.1.4 DecompilerDAD

package AB;
public final class t01 implements AB.G11 {
    public static final AB.gA1 t;
    public final AB.me a;
    public final AB.Z5 b;
    public final AB.Fw c;
    public final AB.Fw d;
    public final AB.Fw e;
    public final AB.Fw f;
    public final AB.Fw g;
    public final AB.Fw h;
    public final AB.vF1 i;
    public final AB.vk0 j;
    public final AB.vk0 k;
    public final AB.vk0 l;
    public final AB.vk0 m;
    public final AB.sH n;
    public final AB.zk0 o;
    public final boolean p;
    public final AB.zH q;
    public final AB.wk0 r;
    public final java.util.LinkedHashMap s;

    static t01()
    {
        AB.t01.t = new AB.gA1("^[a-z0-9][a-z0-9_-]{0,63}$");
        return;
    }

    public t01(AB.me p13, AB.Z5 p14, AB.DG1 p15, AB.KY0 p16, AB.KY0 p17, AB.tY0 p18, AB.LY0 p19, AB.ZK p20)
    {
        java.util.LinkedHashMap v1_1 = new AB.Fw(24, 900000);
        AB.Fw v5_1 = new AB.Fw(24, 900000);
        AB.Fw v6_1 = new AB.Fw(24, 900000);
        AB.Fw v7_0 = new AB.Fw(256, 900000);
        AB.Fw v9_1 = new AB.Fw(256, 900000);
        AB.Fw v3_1 = new AB.Fw(24, 300000);
        AB.MT0 v2_1 = new AB.MT0(4);
        AB.SS v4_1 = AB.eZ.a;
        AB.CG v8_3 = AB.rf2.b(AB.KJ0.S(AB.wv0.j(), AB.JQ.c));
        AB.uw0.I(v4_1, "processingDispatcher");
        this.a = p13;
        this.b = p14;
        this.c = v1_1;
        this.d = v5_1;
        this.e = v6_1;
        this.f = v7_0;
        this.g = v9_1;
        this.h = v3_1;
        this.i = p15;
        this.j = v2_1;
        this.k = p16;
        this.l = p17;
        this.m = p18;
        this.n = v4_1;
        this.o = p19;
        this.p = 0;
        this.q = v8_3;
        this.r = p20;
        this.s = new java.util.LinkedHashMap();
        return;
    }

    public static AB.m40 P(AB.l40 p9, String p10, int p11, int p12, int p13)
    {
        boolean v0_1 = AB.y22.a0(p10, "replacement-api:", 0);
        int v2_3 = AB.r22.B0(AB.r22.B0(p10, "replacement-api:"), "resolver-script:");
        java.util.Iterator v4_2 = ((Iterable) p9.e()).iterator();
        do {
            AB.m40 v5_1;
            AB.m40 v6 = 0;
            if (!v4_2.hasNext()) {
                v5_1 = 0;
                break;
            } else {
                v5_1 = v4_2.next();
                boolean v7_1 = ((AB.m40) v5_1);
            }
        } while((!AB.uw0.A(v7_1.m(), p10)) && (!AB.r22.B0(AB.r22.B0(v7_1.m(), "replacement-api:"), "resolver-script:").equals(v2_3)));
        AB.m40 v5_2 = ((AB.m40) v5_1);
        if ((v5_2 == null) && ((!v0_1) && (AB.nm1.H(p10) != null))) {
            AB.m40 v10_4 = ((Iterable) p9.e()).iterator();
            while (v10_4.hasNext()) {
                boolean v0_3 = v10_4.next();
                int v1_2 = ((AB.m40) v0_3);
                if (((p12 <= 0) || (v1_2.h() == p12)) && (((p11 <= 0) || (v1_2.q() == p11)) && ((p13 <= 0) || (AB.t01.i(v1_2) == p13)))) {
                }
                boolean v0_4 = ((AB.m40) v0_3);
                if (!v0_4) {
                    java.util.Iterator v9_3 = ((Iterable) p9.e()).iterator();
                    while (v9_3.hasNext()) {
                        AB.m40 v10_6 = v9_3.next();
                        boolean v0_6 = ((AB.m40) v10_6);
                        if (((p12 <= 0) || (v0_6.h() == p12)) && (((p11 <= 0) || (v0_6.q() == p11)) && (AB.t01.l(v0_6)))) {
                        }
                        AB.m40 v10_7 = ((AB.m40) v10_6);
                        if (v10_7 != null) {
                            v6 = AB.t01.g0(v10_7, p13);
                        }
                        return v6;
                    }
                    v10_6 = 0;
                } else {
                    return v0_4;
                }
            }
            v0_3 = 0;
        } else {
            return v5_2;
        }
    }

    public static final Object a(AB.t01 p42, AB.y92 p43, String p44, AB.tj1 p45, AB.GG p46)
    {
        int v7_1;
        java.util.Iterator v2_3;
        p42.getClass();
        if (!(p46 instanceof AB.q01)) {
            v7_1 = p42;
            v2_3 = new AB.q01(p42, p46);
        } else {
            v2_3 = ((AB.q01) p46);
            String v3_16 = ((AB.q01) p46).o;
            if ((v3_16 & -2147483648) == 0) {
            } else {
                ((AB.q01) p46).o = (v3_16 - -2147483648);
                v7_1 = p42;
            }
        }
        java.util.List v1_4;
        String v3_1;
        int v14_1;
        java.util.List v0_3;
        String v6_1;
        AB.m40 v4_0;
        int v11_0;
        int v7_2;
        String v5_0;
        int v14_0;
        java.util.List v0_4;
        java.util.List v1_3;
        java.util.Iterator v2_2;
        int v8_0 = v2_3;
        java.util.List v1_10 = v8_0.m;
        AB.Fe v9_1 = AB.AH.a;
        java.util.Iterator v2_7 = v8_0.o;
        String v10_1 = AB.ue.a;
        if (v2_7 == null) {
            AB.Nu0.d0(v1_10);
            java.util.List v1_12 = p45.b;
            if ((v1_12 <= null) || (v1_12 == p43.k())) {
                java.util.List v1_13 = p45.c;
                if ((v1_13 <= null) || (v1_13 == p43.e())) {
                    java.util.List v0_9 = ((Iterable) AB.t01.a0(p45, p43.h(), p43.j(), p43.d(), p43.k(), p43.e(), p43.g()).e());
                    java.util.List v1_16 = new java.util.ArrayList();
                    java.util.List v0_10 = v0_9.iterator();
                    while (v0_10.hasNext()) {
                        String v3_0;
                        java.util.Iterator v2_16 = v0_10.next();
                        String v3_18 = ((AB.m40) v2_16);
                        if (!AB.y22.T(v3_18.u(), p44)) {
                            v3_0 = 0;
                        } else {
                            AB.m40 v4_11;
                            AB.m40 v4_10 = v3_18.p();
                            String v6_6 = p43.h();
                            if (v4_10 != null) {
                                v4_11 = v4_10.equals(v6_6);
                            } else {
                                v4_11 = 0;
                            }
                            if ((v4_11 == null) || ((v3_18.q() != p43.k()) || (v3_18.h() != p43.e()))) {
                            } else {
                                v3_0 = 1;
                            }
                        }
                        if (v3_0 != null) {
                            v1_16.add(v2_16);
                        }
                    }
                    v5_0 = v1_16.iterator();
                    v6_1 = new java.util.ArrayList();
                    v2_2 = new java.util.LinkedHashMap();
                    v0_4 = p43;
                    if (!v5_0.hasNext()) {
                        String v6_2 = ((java.util.List) v6_1);
                        if (!v6_2.isEmpty()) {
                            String v6_3 = ((Iterable) v6_2);
                            java.util.List v1_9 = new java.util.ArrayList(AB.Cz.E0(v6_3, 10));
                            java.util.Iterator v2_6 = v6_3.iterator();
                            while (v2_6.hasNext()) {
                                v1_9.add(AB.m40.a(((AB.m40) v2_6.next()), v0_4.b(), v0_4.m(), 0, 0, 0, v0_4.c(), v0_4.k(), v0_4.e(), v0_4.f(), 0, 0, 0, 0, 0, "tv", 0, 0, 0, 0, 0, 0, 0, 0, 527957052));
                            }
                            v9_1 = new AB.Fe(AB.Az.T0(v1_9));
                        } else {
                            v9_1 = new AB.Ee(v10_1);
                        }
                    } else {
                        v4_0 = ((AB.m40) v5_0.next());
                        v7_1.getClass();
                        v1_3 = AB.t01.l(v4_0);
                        if (v1_3 == null) {
                            String v3_13;
                            String v3_10 = AB.Xj1.a(v4_0.n());
                            if (v3_10 == null) {
                                v3_13 = 0;
                            } else {
                                String v3_12;
                                if (v3_10.intValue() <= 0) {
                                    v3_12 = 0;
                                } else {
                                    v3_12 = 1;
                                }
                                if (v3_12 != 1) {
                                } else {
                                    v3_13 = 1;
                                }
                            }
                            if (v3_13 != null) {
                                v1_4 = AB.Bz.c0(v4_0);
                                AB.Gz.I0(v6_1, ((Iterable) v1_4));
                            }
                        }
                        v3_1 = AB.ZI1.b0(AB.m40.a(v4_0, 0, 0, "", 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 536870903));
                        v14_1 = v2_2.get(v3_1);
                        if (v14_1 == 0) {
                            int v14_6 = new AB.r01(v7_1, v4_0, v1_3, 0);
                            v8_0.d = v7_1;
                            v8_0.e = v0_4;
                            int v15_5 = ((java.util.Map) v2_2);
                            v8_0.f = v15_5;
                            v8_0.g = ((java.util.Collection) v6_1);
                            v8_0.h = v5_0;
                            v8_0.i = v4_0;
                            v8_0.j = v3_1;
                            v8_0.k = v15_5;
                            v8_0.l = v1_3;
                            v8_0.o = 1;
                            int v11_5 = AB.nv0.P(20000, v14_6, v8_0);
                            if (v11_5 != v9_1) {
                                v14_0 = v0_4;
                                v0_3 = v1_3;
                                v1_10 = v11_5;
                                v11_0 = v7_1;
                                v7_2 = v2_2;
                                java.util.List v1_2 = ((java.util.Map) v1_10);
                                if (v1_2 == null) {
                                    v1_2 = AB.R90.a;
                                }
                                v2_2.put(v3_1, v1_2);
                                v2_2 = v7_2;
                                v7_1 = v11_0;
                                v1_3 = v0_3;
                                v0_4 = v14_0;
                                v14_1 = v1_2;
                                String v3_3 = ((Iterable) AB.ZI1.S(v4_0, ((java.util.Map) v14_1)));
                                AB.m40 v4_2 = new java.util.ArrayList(AB.Cz.E0(v3_3, 10));
                                String v3_5 = v3_3.iterator();
                                while (v3_5.hasNext()) {
                                    int v16_3 = ((AB.m40) v3_5.next());
                                    if (v1_3 == null) {
                                        v16_3 = AB.m40.a(v16_3, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 536866815);
                                    }
                                    v4_2.add(v16_3);
                                }
                                v1_4 = v4_2;
                            }
                        }
                    }
                    return v9_1;
                }
            }
            v9_1 = new AB.Ee(v10_1);
        } else {
            if (v2_7 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v0_3 = v8_0.l;
                v2_2 = ((java.util.Map) v8_0.k);
                v3_1 = v8_0.j;
                v4_0 = v8_0.i;
                v5_0 = v8_0.h;
                v6_1 = ((java.util.Collection) v8_0.g);
                v7_2 = ((java.util.Map) v8_0.f);
                v14_0 = v8_0.e;
                int v15_0 = v8_0.d;
                AB.Nu0.d0(v1_10);
                v11_0 = v15_0;
            }
        }
        return v9_1;
    }

    public static AB.l40 a0(AB.tj1 p36, String p37, String p38, String p39, int p40, int p41, Long p42)
    {
        java.util.Iterator v3_4 = ((Iterable) p36.d);
        java.util.ArrayList v4_3 = new java.util.ArrayList();
        java.util.Iterator v3_5 = v3_4.iterator();
        while (v3_5.hasNext()) {
            java.util.List v5_2 = v3_5.next();
            AB.m40 v6_3 = ((AB.Jk1) v5_2);
            if ((v6_3.q) && (!AB.r22.s0(v6_3.b))) {
                v4_3.add(v5_2);
            }
        }
        java.util.Iterator v3_1 = ((Iterable) AB.Az.T0(v4_3));
        java.util.ArrayList v4_1 = new java.util.ArrayList(AB.Cz.E0(v3_1, 10));
        java.util.Iterator v3_2 = v3_1.iterator();
        while(true) {
            AB.m40 v6_1 = 0;
            Long v7_7 = 0;
            if (!v3_2.hasNext()) {
                break;
            }
            int v18;
            java.util.List v5_7 = ((AB.Jk1) v3_2.next());
            String v11 = AB.nm1.o(p37, p38, p39, v5_7.a);
            int v8_1 = v5_7.B;
            if (v8_1 == 0) {
                v18 = p40;
            } else {
                v18 = v8_1.intValue();
            }
            int v19;
            int v8_3 = v5_7.C;
            if (v8_3 == 0) {
                v19 = p41;
            } else {
                v19 = v8_3.intValue();
            }
            AB.l40 v21;
            if (!p37.equals("moviebox")) {
                v21 = p37;
            } else {
                v21 = "MovieBox";
            }
            int v8_9 = new StringBuilder();
            AB.m40 v10_1 = v5_7.d;
            String v12_1 = v10_1.length();
            while (v6_1 < v12_1) {
                String v13_1 = v10_1.charAt(v6_1);
                if (Character.isDigit(v13_1)) {
                    v8_9.append(v13_1);
                }
                v6_1++;
            }
            String v23;
            AB.m40 v6_6 = v8_9.toString();
            AB.uw0.H(v6_6, "toString(...)");
            AB.m40 v6_7 = AB.y22.d0(v6_6);
            if (v6_7 == null) {
                v23 = 0;
            } else {
                int v8_11 = v6_7.intValue();
                if ((!v5_7.k) || (v8_11 <= 0)) {
                } else {
                    v23 = v6_7;
                }
            }
            String v26;
            AB.m40 v6_8 = v5_7.u;
            if (v6_8 != null) {
                v26 = v6_8;
            } else {
                v26 = p37;
            }
            Long v33;
            String v30 = AB.r22.O0(47, p38, p38);
            if ((p42 == null) || (p42.longValue() <= 0)) {
                v33 = 0;
            } else {
                v33 = p42;
            }
            AB.m40 v6_0 = new AB.m40;
            v6_0(v11, p36.a, v5_7.b, v5_7.d, v5_7.e, v5_7.f, 0, v18, v19, 0, v21, v5_7.p, v23, 0, v5_7.c, v26, v5_7.v, v5_7.w, v5_7.x, v30, v5_7.h, 0, v33, 0, 530588224);
            v4_1.add(v6_0);
        }
        int v0_1 = p36.f;
        if (v0_1 != 0) {
            v6_1 = v0_1.b();
        }
        if (v0_1 != 0) {
            v7_7 = v0_1.a();
        }
        if (v7_7 == null) {
            v7_7 = AB.Q90.a;
        }
        return new AB.l40(v4_1, v6_1, v7_7, 8);
    }

    public static final Object b(AB.t01 p4, String p5, AB.wk0 p6, AB.GG p7)
    {
        AB.s01 v0_2;
        if (!(p7 instanceof AB.s01)) {
            v0_2 = new AB.s01(p4, p7);
        } else {
            v0_2 = ((AB.s01) p7);
            int v1_2 = ((AB.s01) p7).g;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((AB.s01) p7).g = (v1_2 - -2147483648);
            }
        }
        String v4_1 = v0_2.e;
        AB.Bg2 v7_1 = AB.AH.a;
        int v1_1 = v0_2.g;
        try {
            if (v1_1 == 0) {
                AB.Nu0.d0(v4_1);
                v0_2.d = p5;
                v0_2.g = 1;
                if (p6.a(v0_2) != v7_1) {
                    v7_1 = AB.Bg2.a;
                }
            } else {
                if (v1_1 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    p5 = v0_2.d;
                    AB.Nu0.d0(v4_1);
                }
            }
        } catch (String v4_8) {
            throw v4_8;
        } catch (java.util.concurrent.CancellationException) {
            String v4_6 = new StringBuilder("Caching ");
            v4_6.append(p5);
            v4_6.append(" failed");
            AB.uw0.I(v4_6.toString(), "message");
        }
        return v7_1;
    }

    public static AB.Ee c()
    {
        return new AB.Ee(new AB.qe("MovieBox media providers are disabled"));
    }

    public static AB.sY0 c0(AB.sO0 p1, String p2)
    {
        AB.sY0 v0_1 = 0;
        if (AB.ax0.y(p2, AB.IF1.b)) {
            AB.SA v1_3 = p1.ordinal();
            if (v1_3 == null) {
                v0_1 = AB.sY0.a;
            } else {
                if (v1_3 != 1) {
                    if (v1_3 != 2) {
                        throw new AB.SA(0);
                    } else {
                        v0_1 = AB.sY0.b;
                    }
                }
            }
            return v0_1;
        } else {
            return 0;
        }
    }

    public static varargs String g(String p4, int[] p5)
    {
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append(p4.length());
        v0_1.append(58);
        v0_1.append(p4);
        String v4_2 = p5.length;
        int v2 = 0;
        while (v2 < v4_2) {
            int v3 = p5[v2];
            v0_1.append(58);
            v0_1.append(v3);
            v2++;
        }
        String v4_1 = v0_1.toString();
        AB.uw0.H(v4_1, "toString(...)");
        return v4_1;
    }

    public static AB.m40 g0(AB.m40 p26, int p27)
    {
        AB.m40 v0_1;
        if (!AB.t01.l(p26)) {
            v0_1 = p26;
        } else {
            v0_1 = AB.m40.a(p26, 0, 0, 0, 0, 0, 0, 0, 0, 0, Integer.valueOf(p27), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 536866815);
        }
        return v0_1;
    }

    public static java.util.ArrayList h(java.util.List p17, java.util.Map p18)
    {
        java.util.ArrayList v2_1 = new java.util.ArrayList();
        AB.SA v1_4 = ((Iterable) p17).iterator();
        while (v1_4.hasNext()) {
            java.util.List v3_0;
            java.util.List v3_3 = ((AB.i32) v1_4.next());
            AB.i32 v4_2 = ((AB.Hp0) p18.get(v3_3.a));
            if (v4_2 != null) {
                if (!(v4_2 instanceof AB.Fp0)) {
                    if ((!(v4_2 instanceof AB.Cp0)) && ((!(v4_2 instanceof AB.Dp0)) && ((!(v4_2 instanceof AB.Ep0)) && (!v4_2.equals(AB.Gp0.a))))) {
                        throw new AB.SA(0);
                    } else {
                        v3_0 = AB.Q90.a;
                    }
                } else {
                    AB.i32 v4_6 = AB.r22.U0(((AB.Fp0) v4_2).a).toString();
                    if (v4_6.length() <= 0) {
                        v4_6 = 0;
                    }
                    if (v4_6 != null) {
                        int v5_4;
                        if (v4_6.equals(v3_3.a)) {
                            v5_4 = 0;
                        } else {
                            v5_4 = v4_6;
                        }
                        if (v5_4 != 0) {
                            AB.i32 v4_8 = ((Iterable) v3_3.r);
                            java.util.ArrayList v7_1 = new java.util.ArrayList(AB.Cz.E0(v4_8, 10));
                            AB.i32 v4_9 = v4_8.iterator();
                            while (v4_9.hasNext()) {
                                AB.c32 v6_6 = ((AB.c32) v4_9.next());
                                if ((AB.uw0.A(v6_6.a, "moviebox")) && (v6_6.f)) {
                                    v6_6 = AB.c32.a(v6_6, v5_4, 0, 125);
                                }
                                v7_1.add(v6_6);
                            }
                            v3_0 = AB.Bz.d0(new AB.i32[] {v3_3, AB.i32.a(v3_3, v5_4, 0, v7_1, 0, 0, 0, 0, 0, 0, 0, 33423358)}));
                            AB.Gz.I0(v2_1, ((Iterable) v3_0));
                        }
                    }
                    v3_0 = AB.Bz.c0(v3_3);
                }
            } else {
                v3_0 = AB.Bz.c0(v3_3);
            }
        }
        return v2_1;
    }

    public static int i(AB.m40 p6)
    {
        int v6_3;
        String v0_0 = p6.s();
        if (v0_0 == null) {
            int v6_4 = p6.n();
            String v0_3 = new StringBuilder();
            int v1 = v6_4.length();
            int v3 = 0;
            while (v3 < v1) {
                char v4 = v6_4.charAt(v3);
                if (Character.isDigit(v4)) {
                    v0_3.append(v4);
                }
                v3++;
            }
            int v6_1 = v0_3.toString();
            AB.uw0.H(v6_1, "toString(...)");
            int v6_2 = AB.y22.d0(v6_1);
            if (v6_2 == 0) {
                v6_3 = 0;
            } else {
                v6_3 = v6_2.intValue();
            }
        } else {
            v6_3 = v0_0.intValue();
        }
        return v6_3;
    }

    public static java.util.ArrayList j(AB.Ip0 p5)
    {
        java.util.Iterator v5_2 = ((Iterable) p5.c);
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        java.util.Iterator v5_3 = v5_2.iterator();
        while (v5_3.hasNext()) {
            java.util.ArrayList v1_1 = ((AB.Aq0) v5_3.next());
            java.util.ArrayList v2_1 = AB.t01.h(v1_1.f, v1_1.p);
            java.util.ArrayList v1_3 = ((Iterable) v1_1.i);
            java.util.ArrayList v3_2 = new java.util.ArrayList();
            java.util.ArrayList v1_4 = v1_3.iterator();
            while (v1_4.hasNext()) {
                AB.Gz.I0(v3_2, ((AB.Pp0) v1_4.next()).b);
            }
            AB.Gz.I0(v0_1, AB.Az.o1(v2_1, v3_2));
        }
        return v0_1;
    }

    public static boolean l(AB.m40 p5)
    {
        int v1_3;
        int v1_4 = java.util.Locale.US;
        String v0_1 = AB.Qz.s(v1_4, "US", AB.r22.U0(p5.k()).toString(), v1_4, "toLowerCase(...)");
        boolean v5_2 = p5.e().toLowerCase(v1_4);
        AB.uw0.H(v5_2, "toLowerCase(...)");
        if (AB.dT1.D0(new String[] {"hls", "m3u8", "dash", "mpd"})).contains(v0_1)) {
            v1_3 = 1;
        } else {
            v1_3 = 0;
            if ((AB.r22.g0(v5_2, ".m3u8", 0)) || (AB.r22.g0(v5_2, ".mpd", 0))) {
            }
        }
        return v1_3;
    }

    public final Object A(int p12, AB.GG p13, String p14)
    {
        AB.JZ0 v0_2;
        if (!(p13 instanceof AB.JZ0)) {
            v0_2 = new AB.JZ0(this, p13);
        } else {
            v0_2 = ((AB.JZ0) p13);
            AB.AH v1_2 = ((AB.JZ0) p13).g;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((AB.JZ0) p13).g = (v1_2 - -2147483648);
            }
        }
        AB.Ge v13_3;
        AB.t01 v12_1;
        AB.Ge v13_1 = v0_2.e;
        AB.AH v1_1 = AB.AH.a;
        int v2_0 = v0_2.g;
        if (v2_0 == 0) {
            AB.Nu0.d0(v13_1);
            AB.Ge v13_2 = new AB.IN;
            v13_2(this, p14, p12, 0, 1);
            if (p12 != 1) {
                v0_2.d = this;
                v0_2.g = 2;
                v13_1 = v13_2.a(v0_2);
                if (v13_1 != v1_1) {
                    v12_1 = this;
                    v13_3 = ((AB.Ge) v13_1);
                } else {
                    return v1_1;
                }
            } else {
                AB.t01 v12_3 = AB.t01.g(p14, new int[] {p12}));
                v0_2.d = this;
                v0_2.g = 1;
                v13_1 = this.O(this.e, v12_3, v13_2, v0_2);
                if (v13_1 != v1_1) {
                    v12_1 = this;
                    v13_3 = ((AB.Ge) v13_1);
                } else {
                    return v1_1;
                }
            }
        } else {
            if (v2_0 == 1) {
                v12_1 = v0_2.d;
                AB.Nu0.d0(v13_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v12_1 = v0_2.d;
                    AB.Nu0.d0(v13_1);
                }
            }
        }
        v12_1.d(v13_3, AB.KZ0.h);
        return v13_3;
    }

    public final Object B(String p25, String p26, AB.Hx0 p27, String p28, String p29, Integer p30, int p31, int p32, AB.GG p33)
    {
        if (!this.m(p25)) {
            Object v1_3 = this.i;
            if (v1_3 != null) {
                AB.kF1 v2_2 = new AB.kF1;
                v2_2(p25, p26, p27, p28, p29, p30, 0, p31, p32, ((String) this.j.g()), AB.jF1.a, 0, 0, 0, 0, 0, 0, 0, 260160);
                return v1_3.c(v2_2, p33);
            } else {
                return new AB.Ee(new AB.qe("Resolver media source is unavailable"));
            }
        } else {
            return AB.t01.c();
        }
    }

    public final Object C(AB.GG p25)
    {
        int v2_1;
        if (!(p25 instanceof AB.LZ0)) {
            v2_1 = new AB.LZ0(this, p25);
        } else {
            v2_1 = ((AB.LZ0) p25);
            AB.Fe v3_11 = ((AB.LZ0) p25).g;
            if ((v3_11 & -2147483648) == 0) {
            } else {
                ((AB.LZ0) p25).g = (v3_11 - -2147483648);
            }
        }
        int v2_4;
        AB.Fe v1_5 = v2_1.e;
        AB.Fe v3_10 = AB.AH.a;
        java.util.ArrayList v4_3 = v2_1.g;
        if (v4_3 == null) {
            AB.Nu0.d0(v1_5);
            v2_1.d = this;
            v2_1.g = 1;
            AB.Fe v1_6 = this.a;
            v1_6.getClass();
            java.util.ArrayList v4_4 = new AB.hd;
            v4_4("GET", "/wefeed-mobile-bff/subject-api/search-rank/v2", AB.Bz.d0(new AB.Rf1[] {new AB.Rf1("everyoneSearch", "1"), new AB.Rf1("room", "1")})), 0, AB.gd.c, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 131048);
            v1_5 = v1_6.s(v4_4, AB.cN1.Companion.serializer(), v2_1);
            if (v1_5 != v3_10) {
                v2_4 = this;
            } else {
                return v3_10;
            }
        } else {
            if (v4_3 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v2_4 = v2_1.d;
                AB.Nu0.d0(v1_5);
            }
        }
        AB.Fe v1_4 = ((AB.Ge) v1_5);
        if (!(v1_4 instanceof AB.Fe)) {
            if (!(v1_4 instanceof AB.Ee)) {
                throw new AB.SA(0);
            }
        } else {
            AB.Fe v1_13 = ((AB.cN1) ((AB.Fe) v1_4).a);
            AB.uw0.I(v1_13, "response");
            AB.Fe v3_16 = ((Iterable) v1_13.a());
            java.util.ArrayList v4_7 = new java.util.ArrayList();
            AB.Fe v3_17 = v3_16.iterator();
            while(true) {
                AB.ke2 v7_1 = 0;
                if (!v3_17.hasNext()) {
                    break;
                }
                AB.TM1 v6_14 = AB.r22.U0(((AB.ZM1) v3_17.next()).a()).toString();
                if (v6_14.length() <= 0) {
                    v6_14 = 0;
                }
                if (v6_14 != null) {
                    v7_1 = new AB.ke2(v6_14);
                }
                if (v7_1 != null) {
                    v4_7.add(v7_1);
                }
            }
            AB.Fe v1_15 = ((Iterable) v1_13.b());
            AB.Fe v3_19 = new java.util.ArrayList();
            AB.Fe v1_1 = v1_15.iterator();
            while (v1_1.hasNext()) {
                AB.TM1 v6_9;
                AB.TM1 v6_2 = ((AB.WM1) v1_1.next());
                if ((!AB.y22.T(v6_2.a(), "Group")) && (!AB.r22.g0(v6_2.c(), "Community", 1))) {
                    String v8_6 = AB.r22.U0(v6_2.c()).toString();
                    if (v8_6.length() == 0) {
                        v8_6 = AB.r22.U0(v6_2.a()).toString();
                    }
                    AB.TM1 v6_4 = ((Iterable) v6_2.b());
                    java.util.ArrayList v9_4 = new java.util.ArrayList();
                    AB.TM1 v6_5 = v6_4.iterator();
                    while (v6_5.hasNext()) {
                        AB.i32 v10_3 = AB.d11.p(AB.d11.a, ((AB.Y22) v6_5.next()), 0, 30);
                        if (v10_3 != null) {
                            v9_4.add(v10_3);
                        }
                    }
                    if ((v8_6.length() != 0) && (!v9_4.isEmpty())) {
                        v6_9 = new AB.TM1(v8_6, v9_4);
                    } else {
                        v6_9 = 0;
                    }
                }
                if (v6_9 != null) {
                    v3_19.add(v6_9);
                }
            }
            v1_4 = new AB.Fe(new AB.JM1(v4_7, v3_19));
        }
        v2_4.getClass();
        if ((v1_4 instanceof AB.Fe)) {
            AB.Fe v3_6 = ((AB.JM1) ((AB.Fe) v1_4).a);
            AB.uw0.I(v3_6, "content");
            AB.Fe v3_7 = v3_6.b;
            java.util.ArrayList v4_2 = new java.util.ArrayList();
            AB.Fe v3_9 = v3_7.iterator();
            while (v3_9.hasNext()) {
                AB.Gz.I0(v4_2, ((AB.TM1) v3_9.next()).a());
            }
            v2_4.e(v4_2);
        }
        return v1_4;
    }

    public final Object D(AB.sO0 p25, String p26, int p27, int p28, String p29, AB.GG p30)
    {
        String v3_1;
        if (!(p30 instanceof AB.MZ0)) {
            v3_1 = new AB.MZ0(this, p30);
        } else {
            v3_1 = ((AB.MZ0) p30);
            AB.AH v4_2 = ((AB.MZ0) p30).f;
            if ((v4_2 & -2147483648) == 0) {
            } else {
                ((AB.MZ0) p30).f = (v4_2 - -2147483648);
            }
        }
        int v2_4 = v3_1.d;
        AB.AH v4_1 = AB.AH.a;
        AB.hd v5_0 = v3_1.f;
        if (v5_0 == null) {
            AB.Nu0.d0(v2_4);
            if (!this.m(p29)) {
                AB.SA v1_8 = AB.t01.c0(p25, p29);
                if (v1_8 != null) {
                    v3_1.f = 1;
                    int v2_8 = this.a;
                    v2_8.getClass();
                    java.util.List v14 = AB.Bz.d0(new AB.Rf1[] {new AB.Rf1("subjectId", p26), new AB.Rf1("startPosition", String.valueOf(p27)), new AB.Rf1("endPosition", String.valueOf(p28)), new AB.Rf1("pagerMode", "1")}));
                    AB.hd v5_4 = new AB.hd;
                    v5_4("GET", "/wefeed-mobile-bff/shorts/mini-list", AB.Az.p1(((java.util.Collection) v14), new AB.Rf1("host", "moviebox.ph")), 0, AB.me.a0(v1_8), 0, 0, v14, 0, 0, 0, 0, 0, 0, 0, 0, 130792);
                    v2_4 = v2_8.s(v5_4, AB.rU1.Companion.serializer(), v3_1);
                    if (v2_4 == v4_1) {
                        return v4_1;
                    }
                } else {
                    return new AB.Ee(new AB.qe("ShortTV route is not available"));
                }
            } else {
                return AB.t01.c();
            }
        } else {
            if (v5_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                AB.Nu0.d0(v2_4);
            }
        }
        int v2_0 = ((AB.Ge) v2_4);
        if (!(v2_0 instanceof AB.Fe)) {
            if (!(v2_0 instanceof AB.Ee)) {
                throw new AB.SA(0);
            }
        } else {
            v2_0 = new AB.Fe(AB.gn1.M(((AB.rU1) ((AB.Fe) v2_0).a)));
        }
        return v2_0;
    }

    public final Object E(AB.sO0 p25, String p26, String p27, AB.GG p28)
    {
        AB.NZ0 v4_1;
        if (!(p28 instanceof AB.NZ0)) {
            v4_1 = new AB.NZ0(this, p28);
        } else {
            v4_1 = ((AB.NZ0) p28);
            AB.AH v5_2 = ((AB.NZ0) p28).f;
            if ((v5_2 & -2147483648) == 0) {
            } else {
                ((AB.NZ0) p28).f = (v5_2 - -2147483648);
            }
        }
        AB.Ee v3_3 = v4_1.d;
        AB.AH v5_1 = AB.AH.a;
        AB.hd v6_0 = v4_1.f;
        if (v6_0 == null) {
            AB.Nu0.d0(v3_3);
            if (!this.m(p27)) {
                int v2_2 = AB.t01.c0(p25, p27);
                if (v2_2 != 0) {
                    v4_1.f = 1;
                    AB.Ee v3_7 = this.a;
                    v3_7.getClass();
                    AB.gd v11_0 = new AB.hd;
                    AB.SA v1_6 = v11_0;
                    v11_0("GET", "/wefeed-mobile-bff/shorts/get-info", AB.Bz.d0(new AB.Rf1[] {new AB.Rf1("subjectId", p26), new AB.Rf1("host", "moviebox.ph")})), 0, AB.me.a0(v2_2), 0, 0, AB.Bz.c0(new AB.Rf1("subjectId", p26)), 0, 0, 0, 0, 0, 0, 0, 0, 130792);
                    v3_3 = v3_7.s(v1_6, AB.tV1.Companion.serializer(), v4_1);
                    if (v3_3 == v5_1) {
                        return v5_1;
                    }
                } else {
                    return new AB.Ee(new AB.qe("ShortTV route is not available"));
                }
            } else {
                return AB.t01.c();
            }
        } else {
            if (v6_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                AB.Nu0.d0(v3_3);
            }
        }
        AB.Ee v3_1 = ((AB.Ge) v3_3);
        if (!(v3_1 instanceof AB.Fe)) {
            if (!(v3_1 instanceof AB.Ee)) {
                throw new AB.SA(0);
            }
        } else {
            AB.SA v1_3 = AB.gn1.N(((AB.tV1) ((AB.Fe) v3_1).a));
            if (v1_3 == null) {
                v3_1 = new AB.Ee(new AB.re("ShortTV series is missing its first playable episode"));
            } else {
                v3_1 = new AB.Fe(v1_3);
            }
        }
        return v3_1;
    }

    public final Object F(String p25, AB.GG p26)
    {
        int v2_1;
        if (!(p26 instanceof AB.OZ0)) {
            v2_1 = new AB.OZ0(this, p26);
        } else {
            v2_1 = ((AB.OZ0) p26);
            AB.Fe v3_11 = ((AB.OZ0) p26).g;
            if ((v3_11 & -2147483648) == 0) {
            } else {
                ((AB.OZ0) p26).g = (v3_11 - -2147483648);
            }
        }
        int v2_4;
        AB.Fe v1_8 = v2_1.e;
        AB.Fe v3_10 = AB.AH.a;
        String v4_1 = v2_1.g;
        int v5_0 = 1;
        if (v4_1 == null) {
            AB.Nu0.d0(v1_8);
            v2_1.d = this;
            v2_1.g = 1;
            AB.Fe v1_9 = this.a;
            v1_9.getClass();
            String v4_2 = new AB.hd;
            String v9_10 = AB.Bz.c0(new AB.Rf1("host", "moviebox.ph"));
            int v6_3 = new AB.DV1(p25, v1_9.u);
            AB.d11 v7_2 = v1_9.f;
            v7_2.getClass();
            v4_2("POST", "/wefeed-mobile-bff/shorts/most-trending", v9_10, v7_2.c(AB.DV1.Companion.serializer(), v6_3), AB.gd.c, 0, 0, AB.Q90.a, 0, 0, 0, 0, 0, 0, 0, 0, 130784);
            v1_8 = v1_9.s(v4_2, AB.GV1.Companion.serializer(), v2_1);
            if (v1_8 != v3_10) {
                v2_4 = this;
            } else {
                return v3_10;
            }
        } else {
            if (v4_1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v2_4 = v2_1.d;
                AB.Nu0.d0(v1_8);
            }
        }
        AB.Fe v1_7 = ((AB.Ge) v1_8);
        AB.Fe v3_12 = (v1_7 instanceof AB.Fe);
        String v4_0 = 0;
        if (v3_12 != null) {
            AB.d11 v7_9 = ((Iterable) ((AB.GV1) ((AB.Fe) v1_7).a).a());
            v2_4.getClass();
            AB.d11 v7_10 = v7_9.iterator();
            while (v7_10.hasNext()) {
                int v8_4 = AB.gn1.O(((AB.Y22) v7_10.next()));
                if (v8_4 != 0) {
                    String v9_6 = ((Iterable) v8_4.c().c());
                    if ((!(v9_6 instanceof java.util.Collection)) || (!((java.util.Collection) v9_6).isEmpty())) {
                        String v9_7 = v9_6.iterator();
                        while (v9_7.hasNext()) {
                            if (!AB.r22.s0(((AB.Jk1) v9_7.next()).b)) {
                            }
                        }
                        v8_4 = 0;
                    }
                    if (v8_4 != 0) {
                        AB.Fw v10_10 = new int[0];
                        v2_4.g.b(v8_4, AB.t01.g(v8_4.d(), v10_10));
                    }
                }
            }
        }
        if (v3_12 == null) {
            if (!(v1_7 instanceof AB.Ee)) {
                throw new AB.SA(0);
            }
        } else {
            AB.Fe v1_3 = ((AB.GV1) ((AB.Fe) v1_7).a);
            AB.uw0.I(v1_3, "response");
            AB.Fe v3_2 = ((Iterable) v1_3.a());
            int v8_1 = new java.util.ArrayList();
            AB.Fe v3_3 = v3_2.iterator();
            while (v3_3.hasNext()) {
                String v9_3 = AB.d11.p(AB.d11.a, ((AB.Y22) v3_3.next()), 0, 30);
                if (v9_3 != null) {
                    v8_1.add(v9_3);
                }
            }
            AB.Fe v3_4 = v1_3.b();
            if ((v3_4 == null) || (v3_4.a() != 1)) {
                v5_0 = 0;
            }
            AB.Fe v1_4 = v1_3.b();
            if (v1_4 != null) {
                v4_0 = v1_4.b();
            }
            if (v4_0 == null) {
                v4_0 = "";
            }
            v1_7 = new AB.Fe(new AB.ae2(v4_0, v8_1, v5_0));
        }
        v2_4.d(v1_7, AB.PZ0.h);
        return v1_7;
    }

    public final Object G(int p25, int p26, AB.GG p27, String p28)
    {
        int v2_2;
        if (!(p27 instanceof AB.QZ0)) {
            v2_2 = new AB.QZ0(this, p27);
        } else {
            v2_2 = ((AB.QZ0) p27);
            AB.Fe v3_8 = ((AB.QZ0) p27).g;
            if ((v3_8 & -2147483648) == 0) {
            } else {
                ((AB.QZ0) p27).g = (v3_8 - -2147483648);
            }
        }
        int v2_5;
        AB.Fe v1_10 = v2_2.e;
        AB.Fe v3_7 = AB.AH.a;
        int v4_5 = v2_2.g;
        int v5_0 = 1;
        if (v4_5 == 0) {
            AB.Nu0.d0(v1_10);
            v2_2.d = this;
            v2_2.g = 1;
            AB.Fe v1_12 = this.a;
            v1_12.getClass();
            int v4_8 = (((p25 - 1) * p26) + 1);
            if (v4_8 < 1) {
                v4_8 = 1;
            }
            java.util.List v14 = AB.Bz.d0(new AB.Rf1[] {new AB.Rf1("staffId", p28), new AB.Rf1("start", String.valueOf(v4_8)), new AB.Rf1("end", String.valueOf(((v4_8 + p26) - 1))), new AB.Rf1("pagerMode", "1")}));
            int v4_14 = new AB.hd;
            v4_14("GET", "/wefeed-mobile-bff/subject-api/staff-subject-list", AB.Az.p1(((java.util.Collection) v14), new AB.Rf1("host", "moviebox.ph")), 0, AB.gd.c, 0, 0, v14, 0, 0, 0, 0, 0, 0, 0, 0, 130792);
            v1_10 = v1_12.s(v4_14, AB.A02.Companion.serializer(), v2_2);
            if (v1_10 != v3_7) {
                v2_5 = this;
            } else {
                return v3_7;
            }
        } else {
            if (v4_5 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v2_5 = v2_2.d;
                AB.Nu0.d0(v1_10);
            }
        }
        AB.Fe v1_11 = ((AB.Ge) v1_10);
        if (!(v1_11 instanceof AB.Fe)) {
            if (!(v1_11 instanceof AB.Ee)) {
                throw new AB.SA(0);
            }
        } else {
            AB.Fe v1_5 = ((AB.A02) ((AB.Fe) v1_11).a);
            AB.uw0.I(v1_5, "response");
            int v4_2 = ((Iterable) v1_5.a());
            java.util.ArrayList v6_1 = new java.util.ArrayList();
            int v4_3 = v4_2.iterator();
            while (v4_3.hasNext()) {
                AB.i32 v7_3 = AB.d11.p(AB.d11.a, ((AB.Y22) v4_3.next()), 0, 30);
                if (v7_3 != null) {
                    v6_1.add(v7_3);
                }
            }
            AB.Fe v3_3;
            AB.Fe v3_1 = v1_5.b();
            if (v3_1 == null) {
                v3_3 = v1_5.a().size();
            } else {
                v3_3 = v3_1.c();
            }
            AB.Fe v1_6 = v1_5.b();
            if ((v1_6 == null) || (v1_6.a() != 1)) {
                v5_0 = 0;
            }
            v1_11 = new AB.Fe(new AB.p02(v3_3, v6_1, v5_0));
        }
        v2_5.d(v1_11, AB.RZ0.h);
        return v1_11;
    }

    public final Object H(String p26, AB.GG p27)
    {
        String v4_1;
        int v3 = 0;
        if (!(p27 instanceof AB.SZ0)) {
            v4_1 = new AB.SZ0(this, p27);
        } else {
            v4_1 = ((AB.SZ0) p27);
            AB.w02 v5_11 = ((AB.SZ0) p27).f;
            if ((v5_11 & -2147483648) == 0) {
            } else {
                ((AB.SZ0) p27).f = (v5_11 - -2147483648);
            }
        }
        AB.Fe v2_5 = v4_1.d;
        AB.w02 v5_8 = AB.AH.a;
        int v6_6 = v4_1.f;
        if (v6_6 == 0) {
            AB.Nu0.d0(v2_5);
            v4_1.f = 1;
            AB.Fe v2_9 = this.a;
            v2_9.getClass();
            String v11_2 = new AB.hd;
            AB.w02 v1_4 = v11_2;
            v11_2("GET", "/wefeed-mobile-bff/subject-api/staff-info", AB.Bz.d0(new AB.Rf1[] {new AB.Rf1("staffId", p26), new AB.Rf1("host", "moviebox.ph")})), 0, AB.gd.c, 0, 0, AB.Bz.c0(new AB.Rf1("staffId", p26)), 0, 0, 0, 0, 0, 0, 0, 0, 130792);
            v2_5 = v2_9.s(v1_4, AB.t02.Companion.serializer(), v4_1);
            if (v2_5 == v5_8) {
                return v5_8;
            }
        } else {
            if (v6_6 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                AB.Nu0.d0(v2_5);
            }
        }
        AB.Fe v2_7 = ((AB.Ge) v2_5);
        if (!(v2_7 instanceof AB.Fe)) {
            if (!(v2_7 instanceof AB.Ee)) {
                throw new AB.SA(0);
            }
        } else {
            String v7_4;
            AB.w02 v1_12 = ((AB.t02) ((AB.Fe) v2_7).a);
            AB.uw0.I(v1_12, "staff");
            AB.Fe v2_13 = v1_12.f();
            if (v2_13 != null) {
                v7_4 = v2_13;
            } else {
                v7_4 = "";
            }
            String v8_3;
            AB.Fe v2_14 = v1_12.d();
            if (v2_14 != null) {
                v8_3 = v2_14;
            } else {
                v8_3 = "";
            }
            String v9_0;
            AB.Fe v2_15 = v1_12.c();
            if (v2_15 != null) {
                v9_0 = v2_15;
            } else {
                v9_0 = "";
            }
            String v10_0;
            AB.Fe v2_0 = v1_12.a();
            if (v2_0 != null) {
                v10_0 = v2_0;
            } else {
                v10_0 = "";
            }
            AB.Fe v2_1 = v1_12.b();
            if (v2_1 == null) {
                v2_1 = "";
            }
            int v6_0 = AB.Q90.a;
            String v11_0 = 0;
            if (AB.r22.s0(v2_1)) {
                AB.Fe v2_2 = v1_12.h();
                if (v2_2 == null) {
                    v2_2 = v6_0;
                }
                AB.Fe v2_4 = ((Iterable) v2_2).iterator();
                while (v2_4.hasNext()) {
                    AB.w02 v5_2 = v2_4.next();
                    String v12_2 = ((AB.D02) v5_2).b();
                    if (v12_2 == null) {
                        v12_2 = "";
                    }
                    if (!AB.r22.s0(v12_2)) {
                    }
                    AB.w02 v5_3 = ((AB.D02) v5_2);
                    if (v5_3 == null) {
                        v2_1 = 0;
                    } else {
                        v2_1 = v5_3.b();
                    }
                    if (v2_1 == null) {
                        v2_1 = "";
                    }
                }
                v5_2 = 0;
            }
            AB.w02 v5_5 = v1_12.i();
            if (v5_5 != null) {
                if (v5_5.intValue() < 0) {
                    v5_5 = 0;
                }
                if (v5_5 != null) {
                    v3 = v5_5.intValue();
                }
            }
            AB.w02 v1_1 = v1_12.h();
            if (v1_1 != null) {
                v6_0 = v1_1;
            }
            AB.w02 v1_2 = ((Iterable) v6_0).iterator();
            while (v1_2.hasNext()) {
                AB.w02 v5_7 = v1_2.next();
                int v6_4 = ((AB.D02) v5_7).b();
                if (v6_4 == 0) {
                    v6_4 = "";
                }
                if (!AB.r22.s0(v6_4)) {
                }
                AB.w02 v5_9 = ((AB.D02) v5_7);
                if (v5_9 != null) {
                    v11_0 = v5_9.b();
                }
                String v12_5;
                if (v11_0 != null) {
                    v12_5 = v11_0;
                } else {
                    v12_5 = "";
                }
                AB.w02 v1_3 = new AB.w02;
                v1_3(v3, v7_4, v8_3, v9_0, v10_0, v2_1, v12_5);
                v2_7 = new AB.Fe(v1_3);
            }
            v5_7 = 0;
        }
        return v2_7;
    }

    public final Object I(String p26, String p27, AB.GG p28)
    {
        AB.TZ0 v4_1;
        if (!(p28 instanceof AB.TZ0)) {
            v4_1 = new AB.TZ0(this, p28);
        } else {
            v4_1 = ((AB.TZ0) p28);
            AB.AH v5_2 = ((AB.TZ0) p28).f;
            if ((v5_2 & -2147483648) == 0) {
            } else {
                ((AB.TZ0) p28).f = (v5_2 - -2147483648);
            }
        }
        AB.Fe v3_1 = v4_1.d;
        AB.AH v5_1 = AB.AH.a;
        AB.hd v6_0 = v4_1.f;
        if (v6_0 == null) {
            AB.Nu0.d0(v3_1);
            v4_1.f = 1;
            AB.Fe v3_2 = this.a;
            v3_2.getClass();
            AB.gd v11_0 = new AB.hd;
            AB.SA v1_4 = v11_0;
            v11_0("GET", "/wefeed-mobile-bff/subject-api/get-stream-captions", AB.Bz.d0(new AB.Rf1[] {new AB.Rf1("host", "moviebox.ph"), new AB.Rf1("subjectId", p26), new AB.Rf1("streamId", p27)})), 0, AB.gd.c, 0, 0, AB.Bz.d0(new AB.Rf1[] {new AB.Rf1("subjectId", p26), new AB.Rf1("streamId", p27)})), 0, 0, 0, 0, 0, 0, 0, 0, 130792);
            v3_1 = v3_2.s(v1_4, AB.uw.Companion.serializer(), v4_1);
            if (v3_1 == v5_1) {
                return v5_1;
            }
        } else {
            if (v6_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                AB.Nu0.d0(v3_1);
            }
        }
        AB.Fe v3_0 = ((AB.Ge) v3_1);
        if (!(v3_0 instanceof AB.Fe)) {
            if (!(v3_0 instanceof AB.Ee)) {
                throw new AB.SA(0);
            }
        } else {
            AB.SA v1_12 = ((AB.uw) ((AB.Fe) v3_0).a);
            AB.uw0.I(v1_12, "response");
            v3_0 = new AB.Fe(AB.d11.h(v1_12.a()));
        }
        return v3_0;
    }

    public final Object J(String p5, AB.GG p6)
    {
        return this.O(this.c, AB.t01.g(p5, new int[] {0})), new AB.rZ0(this, p5, 0, 1), p6);
    }

    public final Object K(int p18, int p19, AB.GG p20, String p21)
    {
        AB.Q90 v2_1;
        if (!(p20 instanceof AB.UZ0)) {
            v2_1 = new AB.UZ0(this, p20);
        } else {
            v2_1 = ((AB.UZ0) p20);
            AB.AH v3_2 = ((AB.UZ0) p20).l;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((AB.UZ0) p20).l = (v3_2 - -2147483648);
            }
        }
        AB.Pz1 v14;
        AB.Fe v1_12;
        String v4_4;
        AB.Ee v6_3;
        AB.Q90 v2_4;
        java.util.Iterator v13;
        AB.t01 v15;
        int v12;
        AB.Fe v1_1 = v2_1.j;
        AB.AH v3_1 = AB.AH.a;
        String v4_0 = v2_1.l;
        if (v4_0 == null) {
            AB.Nu0.d0(v1_1);
            if (!this.p) {
                AB.Fe v1_7;
                String v4_1 = AB.sY0.b;
                AB.Ee v6_4 = AB.sY0.a;
                if (!((Boolean) this.l.g()).booleanValue()) {
                    v1_7 = v4_1;
                } else {
                    v1_7 = v6_4;
                }
                if (v1_7 != v6_4) {
                    v4_1 = v6_4;
                }
                v15 = this;
                v13 = ((Iterable) AB.Bz.d0(new AB.sY0[] {v1_7, v4_1}))).iterator();
                v12 = v2_1;
                v14 = new AB.Pz1();
                v1_12 = p18;
                v2_4 = p19;
                v4_4 = p21;
            } else {
                return AB.t01.c();
            }
        } else {
            if (v4_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                String v4_5 = v2_1.i;
                v6_3 = v2_1.h;
                String v7_1 = v2_1.g;
                int v8_1 = v2_1.f;
                int v9_1 = v2_1.e;
                AB.sY0 v10_2 = v2_1.d;
                AB.Nu0.d0(v1_1);
                v12 = v2_1;
                v2_4 = v4_5;
                v13 = v7_1;
                v14 = v8_1;
                v4_4 = v9_1;
                v15 = v10_2;
                AB.Fe v1_16 = ((AB.Ge) v1_1);
                if (!(v1_16 instanceof AB.Fe)) {
                    if (!(v1_16 instanceof AB.Ee)) {
                        throw new AB.SA(0);
                    } else {
                        v14.a = v1_16;
                    }
                } else {
                    if (!((java.util.Collection) ((AB.Fe) v1_16).a).isEmpty()) {
                        return v1_16;
                    }
                }
                v1_12 = v6_3;
            }
        }
        if (!v13.hasNext()) {
            AB.Fe v1_20 = ((AB.Ee) v14.a);
            if (v1_20 == null) {
                v1_20 = new AB.Fe(AB.Q90.a);
            }
            return v1_20;
        } else {
            AB.sY0 v10_1 = ((AB.sY0) v13.next());
            v12.d = v15;
            v12.e = v4_4;
            v12.f = v14;
            v12.g = v13;
            v12.h = v1_12;
            v12.i = v2_4;
            v12.l = 1;
            AB.Ee v6_2 = v15.L(v4_4, v1_12, v2_4, v10_1, v12);
            if (v6_2 != v3_1) {
                v6_3 = v1_12;
                v1_1 = v6_2;
            } else {
                return v3_1;
            }
        }
    }

    public final Object L(String p17, int p18, int p19, AB.sY0 p20, AB.GG p21)
    {
        AB.VZ0 v3_1;
        if (!(p21 instanceof AB.VZ0)) {
            v3_1 = new AB.VZ0(this, p21);
        } else {
            v3_1 = ((AB.VZ0) p21);
            String v4_9 = ((AB.VZ0) p21).i;
            if ((v4_9 & -2147483648) == 0) {
            } else {
                ((AB.VZ0) p21).i = (v4_9 - -2147483648);
            }
        }
        AB.SA v1_10;
        String v4_4;
        int v15;
        AB.t01 v6_1;
        AB.SA v1_1 = v3_1.g;
        AB.AH v11 = AB.AH.a;
        String v4_2 = v3_1.i;
        if (v4_2 == null) {
            AB.Nu0.d0(v1_1);
            v3_1.d = this;
            v1_10 = p17;
            v3_1.e = p17;
            v15 = p19;
            v3_1.f = p19;
            v3_1.i = 1;
            v4_4 = this.a.C(p17, p18, p19, p20, AB.jS1.d, v3_1);
            if (v4_4 != v11) {
                v6_1 = this;
                String v4_6 = ((AB.Ge) v4_4);
                if (!(v4_6 instanceof AB.Ee)) {
                    if (!(v4_6 instanceof AB.Fe)) {
                        throw new AB.SA(0);
                    } else {
                        String v4_13 = ((Iterable) AB.d11.k(((AB.Li1) ((AB.Fe) v4_6).a)).d);
                        int v5_5 = new java.util.ArrayList();
                        boolean v7_1 = v4_13.iterator();
                        while (v7_1.hasNext()) {
                            AB.Gz.I0(v5_5, ((Iterable) ((AB.Jk1) v7_1.next()).h));
                        }
                        boolean v7_3 = new java.util.HashSet();
                        java.util.ArrayList v8_7 = new java.util.ArrayList();
                        int v5_7 = v5_5.iterator();
                        while (v5_7.hasNext()) {
                            Object v9_0 = v5_7.next();
                            String v10_1 = ((AB.Q32) v9_0);
                            if (v7_3.add(new AB.se2(v10_1.c(), v10_1.d(), v10_1.h()))) {
                                v8_7.add(v9_0);
                            }
                            int v13 = 2;
                        }
                        if (v8_7.isEmpty()) {
                            int v2_11 = v4_13.iterator();
                            while (v2_11.hasNext()) {
                                String v4_15 = v2_11.next();
                                if (!AB.r22.s0(((AB.Jk1) v4_15).i)) {
                                }
                                String v4_16 = ((AB.Jk1) v4_15);
                                if (v4_16 != null) {
                                    int v2_1 = v4_16.j.ordinal();
                                    String v4_0 = v4_16.i;
                                    if (v2_1 == 0) {
                                        v3_1.d = 0;
                                        v3_1.e = 0;
                                        v3_1.i = 2;
                                        v1_1 = v6_1.I(v1_10, v4_0, v3_1);
                                        if (v1_1 != v11) {
                                            return v1_1;
                                        } else {
                                            return v11;
                                        }
                                    } else {
                                        if (v2_1 != 1) {
                                            throw new AB.SA(0);
                                        } else {
                                            v3_1.d = 0;
                                            v3_1.e = 0;
                                            v3_1.i = 3;
                                            v1_1 = v6_1.q(v15, v3_1, v1_10, v4_0);
                                            if (v1_1 == v11) {
                                                return v11;
                                            }
                                        }
                                    }
                                } else {
                                    return new AB.Fe(AB.Q90.a);
                                }
                            }
                            v4_15 = 0;
                        } else {
                            return new AB.Fe(v8_7);
                        }
                    }
                } else {
                    return v4_6;
                }
            } else {
                return v11;
            }
        } else {
            if (v4_2 == 1) {
                String v4_5 = v3_1.f;
                int v5_1 = v3_1.e;
                v6_1 = v3_1.d;
                AB.Nu0.d0(v1_1);
                v15 = v4_5;
                v4_4 = v1_1;
                v1_10 = v5_1;
            } else {
                if (v4_2 == 2) {
                    AB.Nu0.d0(v1_1);
                    return v1_1;
                } else {
                    if (v4_2 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        AB.Nu0.d0(v1_1);
                    }
                }
            }
        }
        return v1_1;
    }

    public final Object M(AB.GG p25)
    {
        String v2_1;
        if (!(p25 instanceof AB.WZ0)) {
            v2_1 = new AB.WZ0(this, p25);
        } else {
            v2_1 = ((AB.WZ0) p25);
            AB.AH v3_2 = ((AB.WZ0) p25).g;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((AB.WZ0) p25).g = (v3_2 - -2147483648);
            }
        }
        AB.t01 v4_2;
        Object v1_1 = v2_1.e;
        AB.AH v3_1 = AB.AH.a;
        AB.t01 v4_0 = v2_1.g;
        if (v4_0 == null) {
            AB.Nu0.d0(v1_1);
            v2_1.d = this;
            v2_1.g = 1;
            Object v1_2 = this.a;
            v1_2.getClass();
            AB.t01 v4_1 = new AB.hd;
            v4_1("GET", "/wefeed-mobile-bff/subject-api/bottom-tab", AB.Bz.c0(new AB.Rf1("host", "moviebox.ph")), 0, AB.gd.c, 0, 0, AB.Q90.a, AB.Bz.c0(new AB.Rf1("X-Ugc-Enabled", "false")), 0, 0, 0, 0, 0, 0, 0, 130280);
            v1_1 = v1_2.s(v4_1, AB.R42.Companion.serializer(), v2_1);
            if (v1_1 != v3_1) {
                v4_2 = this;
                AB.sH v6_8 = v4_2.n;
                AB.XZ0 v7_4 = new AB.XZ0(((AB.Ge) v1_1), 0, v4_2);
                v2_1.d = 0;
                v2_1.g = 2;
                v1_1 = AB.rf2.n0(v6_8, v7_4, v2_1);
                if (v1_1 == v3_1) {
                    return v3_1;
                }
            } else {
                return v3_1;
            }
        } else {
            if (v4_0 == 1) {
                v4_2 = v2_1.d;
                AB.Nu0.d0(v1_1);
            } else {
                if (v4_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    AB.Nu0.d0(v1_1);
                }
            }
        }
        return v1_1;
    }

    public final Object N(int p25, AB.GG p26, String p27)
    {
        String v2_1;
        if (!(p26 instanceof AB.YZ0)) {
            v2_1 = new AB.YZ0(this, p26);
        } else {
            v2_1 = ((AB.YZ0) p26);
            AB.AH v3_2 = ((AB.YZ0) p26).g;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((AB.YZ0) p26).g = (v3_2 - -2147483648);
            }
        }
        AB.t01 v4_2;
        Object v1_1 = v2_1.e;
        AB.AH v3_1 = AB.AH.a;
        AB.t01 v4_0 = v2_1.g;
        if (v4_0 == null) {
            AB.Nu0.d0(v1_1);
            v2_1.d = this;
            v2_1.g = 1;
            Object v1_2 = this.a;
            v1_2.getClass();
            AB.t01 v4_1 = new AB.hd;
            java.util.List v9 = AB.Bz.c0(new AB.Rf1("host", "moviebox.ph"));
            AB.sH v6_4 = new AB.ge2(p27, String.valueOf(p25), v1_2.u);
            AB.ZZ0 v7_2 = v1_2.f;
            v7_2.getClass();
            v4_1("POST", "/wefeed-mobile-bff/subject-api/trending/v2", v9, v7_2.c(AB.ge2.Companion.serializer(), v6_4), AB.gd.c, 0, 0, AB.Q90.a, 0, 0, 0, 0, 0, 0, 0, 0, 130784);
            v1_1 = v1_2.s(v4_1, AB.je2.Companion.serializer(), v2_1);
            if (v1_1 != v3_1) {
                v4_2 = this;
                AB.sH v6_8 = v4_2.n;
                AB.ZZ0 v7_5 = new AB.ZZ0(((AB.Ge) v1_1), 0, v4_2);
                v2_1.d = 0;
                v2_1.g = 2;
                v1_1 = AB.rf2.n0(v6_8, v7_5, v2_1);
                if (v1_1 == v3_1) {
                    return v3_1;
                }
            } else {
                return v3_1;
            }
        } else {
            if (v4_0 == 1) {
                v4_2 = v2_1.d;
                AB.Nu0.d0(v1_1);
            } else {
                if (v4_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    AB.Nu0.d0(v1_1);
                }
            }
        }
        return v1_1;
    }

    public final Object O(AB.Fw p5, String p6, AB.wk0 p7, AB.GG p8)
    {
        boolean v0_2;
        if (!(p8 instanceof AB.a01)) {
            v0_2 = new AB.a01(this, p8);
        } else {
            v0_2 = ((AB.a01) p8);
            AB.AH v1_2 = ((AB.a01) p8).h;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((AB.a01) p8).h = (v1_2 - -2147483648);
            }
        }
        Object v8_1 = v0_2.f;
        AB.AH v1_1 = AB.AH.a;
        int v2_0 = v0_2.h;
        if (v2_0 == 0) {
            AB.Nu0.d0(v8_1);
            Object v8_2 = p5.a(p6);
            if (v8_2 == null) {
                v0_2.d = p5;
                v0_2.e = p6;
                v0_2.h = 1;
                v8_1 = p7.a(v0_2);
                if (v8_1 == v1_1) {
                    return v1_1;
                }
            } else {
                return new AB.Fe(v8_2);
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                p6 = v0_2.e;
                p5 = v0_2.d;
                AB.Nu0.d0(v8_1);
            }
        }
        Object v7_2 = ((AB.Ge) v8_1);
        if ((v7_2 instanceof AB.Fe)) {
            p5.b(((AB.Fe) v7_2).a, p6);
        }
        return v8_1;
    }

    public final AB.sw1 Q(String p7)
    {
        AB.uw0.I(p7, "provider");
        java.util.ArrayList v1_3 = AB.Q90.a;
        if (!this.m(p7)) {
            AB.sw1 v0_2 = ((AB.sw1) ((java.util.Map) this.k.g()).get(new AB.IF1(p7)));
            if (v0_2 == null) {
                return new AB.sw1(p7, v1_3, v1_3, v1_3);
            } else {
                AB.sw1 v0_5 = v0_2.c();
                if (p7.equals("moviebox")) {
                    AB.sw1 v7_3 = ((Iterable) v0_5.b);
                    java.util.ArrayList v1_2 = new java.util.ArrayList();
                    AB.sw1 v7_4 = v7_3.iterator();
                    while (v7_4.hasNext()) {
                        java.util.ArrayList v2_5 = v7_4.next();
                        if (((AB.sO0) v2_5) != AB.sO0.a) {
                            v1_2.add(v2_5);
                        }
                    }
                    AB.sw1 v7_6 = ((Iterable) v0_5.c);
                    java.util.ArrayList v2_4 = new java.util.ArrayList();
                    AB.sw1 v7_7 = v7_6.iterator();
                    while (v7_7.hasNext()) {
                        int v3_2 = v7_7.next();
                        if (((AB.sO0) v3_2) != AB.sO0.a) {
                            v2_4.add(v3_2);
                        }
                    }
                    return AB.sw1.a(v0_5, v1_2, v2_4, 0, 9);
                } else {
                    return v0_5;
                }
            }
        } else {
            return new AB.sw1(p7, v1_3, v1_3, v1_3);
        }
    }

    public final java.util.ArrayList R(AB.i32 p14, boolean p15)
    {
        AB.uw0.I(p14, "subject");
        if (this.p) {
            int v0_6 = ((Iterable) p14.r);
            java.util.ArrayList v4_1 = new java.util.ArrayList();
            int v0_7 = v0_6.iterator();
            while (v0_7.hasNext()) {
                java.util.ArrayList v1_2 = v0_7.next();
                if (!AB.ax0.y(((AB.c32) v1_2).a, AB.IF1.b)) {
                    v4_1.add(v1_2);
                }
            }
            if ((!p14.s) && (v4_1.isEmpty())) {
                int v0_3 = 0;
            } else {
                v0_3 = 1;
            }
            p14 = AB.i32.a(p14, 0, 0, v4_1, v0_3, 0, 0, 0, 0, 0, 0, 33161215);
        }
        return AB.ii.M(this, p14, p15);
    }

    public final Object S(int p7, AB.GG p8)
    {
        AB.b01 v1_1;
        if (!(p8 instanceof AB.b01)) {
            v1_1 = new AB.b01(this, p8);
        } else {
            v1_1 = ((AB.b01) p8);
            AB.AH v2_2 = ((AB.b01) p8).g;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((AB.b01) p8).g = (v2_2 - -2147483648);
            }
        }
        IllegalStateException v7_3;
        Object v8_1 = v1_1.e;
        AB.AH v2_1 = AB.AH.a;
        AB.sH v3_0 = v1_1.g;
        if (v3_0 == null) {
            AB.Nu0.d0(v8_1);
            v1_1.d = this;
            v1_1.g = 1;
            Object v8_2 = this.b;
            v8_2.getClass();
            v8_1 = AB.rf2.n0(AB.JQ.c, new AB.fe0(v8_2, AB.Le0.f0(((java.io.File) v8_2.c), AB.Xy0.o(p7, "home_", ".json")), 0), v1_1);
            if (v8_1 != v2_1) {
                v7_3 = this;
                Object v8_3 = ((AB.Vp0) v8_1);
                if (v8_3 != null) {
                    AB.sH v3_5 = v7_3.n;
                    AB.c01 v5_5 = new AB.c01(v8_3, v7_3, 0);
                    v1_1.d = 0;
                    v1_1.g = 2;
                    v8_1 = AB.rf2.n0(v3_5, v5_5, v1_1);
                    if (v8_1 == v2_1) {
                        return v2_1;
                    }
                } else {
                    return 0;
                }
            } else {
                return v2_1;
            }
        } else {
            if (v3_0 == 1) {
                v7_3 = v1_1.d;
                AB.Nu0.d0(v8_1);
            } else {
                if (v3_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    AB.Nu0.d0(v8_1);
                }
            }
        }
        return v8_1;
    }

    public final Object T(AB.GG p7)
    {
        String v0_2;
        if (!(p7 instanceof AB.d01)) {
            v0_2 = new AB.d01(this, p7);
        } else {
            v0_2 = ((AB.d01) p7);
            AB.AH v1_2 = ((AB.d01) p7).g;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((AB.d01) p7).g = (v1_2 - -2147483648);
            }
        }
        AB.sH v2_1;
        Object v7_1 = v0_2.e;
        AB.AH v1_1 = AB.AH.a;
        AB.sH v2_0 = v0_2.g;
        if (v2_0 == null) {
            AB.Nu0.d0(v7_1);
            v0_2.d = this;
            v0_2.g = 1;
            v7_1 = this.b.D(v0_2);
            if (v7_1 != v1_1) {
                v2_1 = this;
                Object v7_3 = ((AB.R42) v7_1);
                if (v7_3 != null) {
                    AB.sH v2_2 = v2_1.n;
                    AB.e01 v5_1 = new AB.e01(v7_3, 0);
                    v0_2.d = 0;
                    v0_2.g = 2;
                    v7_1 = AB.rf2.n0(v2_2, v5_1, v0_2);
                    if (v7_1 == v1_1) {
                        return v1_1;
                    }
                } else {
                    return 0;
                }
            } else {
                return v1_1;
            }
        } else {
            if (v2_0 == 1) {
                v2_1 = v0_2.d;
                AB.Nu0.d0(v7_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    AB.Nu0.d0(v7_1);
                }
            }
        }
        return v7_1;
    }

    public final Object U(String p9, String p10, String p11, String p12, int p13, AB.GG p14)
    {
        AB.AH v0_3;
        if (!(p14 instanceof AB.f01)) {
            v0_3 = new AB.f01(this, p14);
        } else {
            v0_3 = ((AB.f01) p14);
            AB.me v1_3 = ((AB.f01) p14).f;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((AB.f01) p14).f = (v1_3 - -2147483648);
            }
        }
        AB.SA v9_1;
        AB.f01 v7 = v0_3;
        AB.Fe v14_1 = v7.d;
        AB.AH v0_1 = AB.AH.a;
        AB.me v1_1 = v7.f;
        if (v1_1 == null) {
            AB.Nu0.d0(v14_1);
            if (!this.p) {
                v7.f = 1;
                v14_1 = this.a.D(p9, p10, p11, p12, p13, v7);
                if (v14_1 != v0_1) {
                    AB.Fe v14_3 = ((AB.Ge) v14_1);
                    if (!(v14_3 instanceof AB.Fe)) {
                        if (!(v14_3 instanceof AB.Ee)) {
                            throw new AB.SA(0);
                        } else {
                            v9_1 = v14_3;
                        }
                    } else {
                        v9_1 = new AB.Fe(AB.d11.i(((AB.rH1) ((AB.Fe) v14_3).a)));
                    }
                } else {
                    return v0_1;
                }
            } else {
                v9_1 = AB.t01.c();
            }
        } else {
            if (v1_1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                AB.Nu0.d0(v14_1);
            }
        }
        return v9_1;
    }

    public final Object V(String p23, boolean p24, AB.GG p25)
    {
        int v2_1;
        if (!(p25 instanceof AB.g01)) {
            v2_1 = new AB.g01(this, p25);
        } else {
            v2_1 = ((AB.g01) p25);
            boolean v3_2 = ((AB.g01) p25).f;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((AB.g01) p25).f = (v3_2 - -2147483648);
            }
        }
        AB.Fe v1_1 = v2_1.d;
        boolean v3_1 = AB.AH.a;
        Integer v4_0 = v2_1.f;
        if (v4_0 == null) {
            AB.Nu0.d0(v1_1);
            v2_1.f = 1;
            AB.Fe v1_2 = this.a;
            v1_2.getClass();
            Integer v4_1 = new AB.hd;
            java.util.List v7_1 = AB.Bz.c0(new AB.Rf1("host", "moviebox.ph"));
            AB.hd v5_4 = new AB.kH1(p23, p24);
            String v6_2 = v1_2.f;
            v6_2.getClass();
            AB.hd v23_1 = v4_1;
            v4_1("POST", "/wefeed-mobile-bff/search-anaylze/seek", v7_1, v6_2.c(AB.kH1.Companion.serializer(), v5_4), AB.gd.c, 0, 0, AB.Q90.a, 0, 0, 0, 0, 0, 0, 0, 0, 130784);
            v1_1 = v1_2.s(v23_1, AB.nH1.Companion.serializer(), v2_1);
            if (v1_1 == v3_1) {
                return v3_1;
            }
        } else {
            if (v4_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                AB.Nu0.d0(v1_1);
            }
        }
        AB.Fe v1_5 = ((AB.Ge) v1_1);
        if (!(v1_5 instanceof AB.Fe)) {
            if (!(v1_5 instanceof AB.Ee)) {
                throw new AB.SA(0);
            }
        } else {
            Integer v4_5;
            AB.Fe v1_10 = ((AB.nH1) ((AB.Fe) v1_5).a);
            boolean v3_3 = v1_10.b();
            AB.Fe v1_11 = v1_10.a();
            if (v1_11 == null) {
                v4_5 = 0;
            } else {
                AB.Fe v1_12 = v1_11.intValue();
                if (v1_12 < null) {
                    v1_12 = 0;
                }
                v4_5 = new Integer(v1_12);
            }
            v1_5 = new AB.Fe(new AB.oH1(v4_5, v3_3));
        }
        return v1_5;
    }

    public final Object W(String p43, int p44, int p45, int p46, java.util.Set p47, java.util.Set p48, Long p49, AB.GG p50)
    {
        int v6_2;
        int v1_0 = p46;
        if (!(p50 instanceof AB.h01)) {
            v6_2 = new AB.h01(this, p50);
        } else {
            v6_2 = ((AB.h01) p50);
            int v7_9 = ((AB.h01) p50).o;
            if ((v7_9 & -2147483648) == 0) {
            } else {
                ((AB.h01) p50).o = (v7_9 - -2147483648);
            }
        }
        String v15_4;
        int v6_1;
        boolean v13_0;
        int v2_0;
        int v7_0;
        java.util.Iterator v14_1;
        AB.tj1 v18_0;
        java.util.Set v8_3;
        Object v3_0 = v6_2.m;
        int v7_2 = AB.AH.a;
        java.util.Set v8_1 = v6_2.o;
        AB.ue v9_1 = AB.ue.a;
        if (v8_1 == null) {
            AB.Nu0.d0(v3_0);
            v13_0 = AB.nm1.H(p43);
            if (v13_0) {
                if (!this.m(v13_0.b())) {
                    Object v3_10 = this.i;
                    if (v3_10 != null) {
                        java.util.Iterator v14_13 = new java.util.ArrayList(AB.Cz.E0(((Iterable) p47), 10));
                        java.util.Set v8_6 = ((Iterable) p47).iterator();
                        while (v8_6.hasNext()) {
                            v14_13.add(AB.Qz.s(java.util.Locale.US, "US", AB.r22.U0(((String) v8_6.next())).toString(), java.util.Locale.US, "toLowerCase(...)"));
                        }
                        int v4_24 = new java.util.ArrayList();
                        java.util.Set v8_7 = v14_13.iterator();
                        while (v8_7.hasNext()) {
                            int v12_1 = v8_7.next();
                            if (!AB.r22.s0(((String) v12_1))) {
                                v4_24.add(v12_1);
                            }
                        }
                        v8_3 = AB.Az.G1(v4_24);
                        int v12_17 = new java.util.ArrayList(AB.Cz.E0(((Iterable) p48), 10));
                        int v4_27 = ((Iterable) p48).iterator();
                        while (v4_27.hasNext()) {
                            java.util.Iterator v14_6 = AB.r22.U0(((String) v4_27.next())).toString();
                            String v15_8 = new char[1];
                            v15_8[0] = 46;
                            v12_17.add(AB.Qz.s(java.util.Locale.US, "US", AB.r22.W0(v14_6, v15_8), java.util.Locale.US, "toLowerCase(...)"));
                        }
                        int v4_29 = new java.util.ArrayList();
                        int v12_18 = v12_17.iterator();
                        while (v12_18.hasNext()) {
                            java.util.Iterator v14_2 = v12_18.next();
                            if (!AB.r22.s0(((String) v14_2))) {
                                v4_29.add(v14_2);
                            }
                        }
                        int v29_1;
                        int v4_30 = AB.Az.G1(v4_29);
                        AB.tj1 v18_1 = v13_0.b();
                        String v19_1 = v13_0.c();
                        String v21_1 = v13_0.a();
                        String v27_2 = ((String) this.j.g());
                        int v12_22 = new Integer(p46);
                        if (v12_22.intValue() <= 0) {
                            v29_1 = 0;
                        } else {
                            v29_1 = v12_22;
                        }
                        if ((p49 == null) || (p49.longValue() <= 0)) {
                            java.util.Iterator v34_0 = 0;
                        } else {
                            v34_0 = p49;
                        }
                        int v12_0 = new AB.kF1;
                        v12_0(v18_1, v19_1, 0, v21_1, 0, 0, 0, p44, p45, v27_2, AB.jF1.b, v29_1, 0, 0, v8_3, v4_30, v34_0, 0, 143476);
                        v6_2.d = this;
                        v6_2.e = p43;
                        v6_2.f = p49;
                        v6_2.g = v13_0;
                        v6_2.h = ((java.util.Set) v8_3);
                        v6_2.i = ((java.util.Set) v4_30);
                        v15_4 = p44;
                        v6_2.j = p44;
                        v6_2.k = p45;
                        v6_2.l = p46;
                        v6_2.o = 1;
                        v3_0 = AB.fn1.y(v3_10, v12_0, v6_2);
                        if (v3_0 != v7_2) {
                            v6_1 = this;
                            v7_0 = v4_30;
                            v18_0 = p43;
                            v14_1 = p49;
                            v2_0 = p45;
                        } else {
                            return v7_2;
                        }
                    } else {
                        return new AB.Ee(new AB.qe("Resolver media source is unavailable"));
                    }
                } else {
                    return AB.t01.c();
                }
            } else {
                return new AB.Ee(v9_1);
            }
        } else {
            if (v8_1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v1_0 = v6_2.l;
                v2_0 = v6_2.k;
                boolean v5_1 = v6_2.j;
                v7_0 = ((java.util.Set) v6_2.i);
                v8_3 = ((java.util.Set) v6_2.h);
                v13_0 = v6_2.g;
                v14_1 = v6_2.f;
                String v15_10 = v6_2.e;
                v6_1 = v6_2.d;
                AB.Nu0.d0(v3_0);
                v18_0 = v15_10;
                v15_4 = v5_1;
            }
        }
        Object v3_2 = ((AB.Ge) v3_0);
        if (!(v3_2 instanceof AB.Ee)) {
            if (!(v3_2 instanceof AB.Fe)) {
                throw new AB.SA(0);
            } else {
                Object v0_7 = ((AB.tj1) ((AB.Fe) v3_2).a);
                Object v3_4 = v13_0.b();
                int v4_2 = v13_0.c();
                boolean v5_2 = v13_0.a();
                v6_1.getClass();
                Object v0_10 = ((Iterable) AB.t01.a0(v0_7, v3_4, v4_2, v5_2, v15_4, v2_0, v14_1).e());
                Object v3_6 = new java.util.ArrayList();
                Object v0_11 = v0_10.iterator();
                while (v0_11.hasNext()) {
                    int v12_14;
                    int v4_23 = v0_11.next();
                    boolean v5_31 = ((AB.m40) v4_23);
                    int v6_21 = AB.Qz.s(java.util.Locale.US, "US", AB.r22.U0(v5_31.u()).toString(), java.util.Locale.US, "toLowerCase(...)");
                    int v12_13 = AB.BD1.d(v5_31);
                    if (AB.r22.s0(v12_13)) {
                        v12_14 = v8_3.contains(v6_21);
                    } else {
                        v12_14 = v7_0.contains(v12_13);
                    }
                    if (((!AB.r22.s0(v6_21)) && ((v12_14 == 0) && ((v2_0 <= 0) || (v5_31.h() == v2_0)))) && ((v15_4 <= null) || (v5_31.q() == v15_4))) {
                        v3_6.add(v4_23);
                    }
                }
                AB.kF1 v17_2;
                if (!v3_6.isEmpty()) {
                    int v12_9;
                    if (v1_0 > 0) {
                        Object v0_14 = new java.util.ArrayList();
                        int v2_5 = v3_6.iterator();
                        while (v2_5.hasNext()) {
                            int v4_21 = ((AB.m40) v2_5.next());
                            boolean v5_27 = AB.t01.i(v4_21);
                            int v6_15 = Integer.valueOf(v5_27);
                            if (v5_27) {
                                v6_15 = 0;
                            }
                            int v6_16;
                            if (v6_15 == 0) {
                                v6_16 = 0;
                            } else {
                                v6_16 = new AB.Rf1(v4_21, Integer.valueOf(v6_15.intValue()));
                            }
                            if (v6_16 != 0) {
                                v0_14.add(v6_16);
                            }
                        }
                        int v2_6 = v0_14.iterator();
                        while (v2_6.hasNext()) {
                            int v4_6 = v2_6.next();
                            if (((Number) ((AB.Rf1) v4_6).b).intValue() == v1_0) {
                            }
                            int v2_8;
                            int v4_7 = ((AB.Rf1) v4_6);
                            if (v4_7 == 0) {
                                int v2_9 = v3_6.iterator();
                                while (v2_9.hasNext()) {
                                    int v4_9 = v2_9.next();
                                    if (AB.t01.l(((AB.m40) v4_9))) {
                                    }
                                    v2_8 = ((AB.m40) v4_9);
                                    if (v2_8 == 0) {
                                        int v2_12 = new java.util.ArrayList();
                                        int v4_10 = v0_14.iterator();
                                        while (v4_10.hasNext()) {
                                            boolean v5_26 = v4_10.next();
                                            if (((Number) ((AB.Rf1) v5_26).b).intValue() < v1_0) {
                                                v2_12.add(v5_26);
                                            }
                                            v17_2 = v12_9;
                                            if (v17_2 != null) {
                                                v3_2 = new AB.Fe(AB.m40.a(v17_2, v18_0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 536870910));
                                            } else {
                                                return new AB.Ee(v9_1);
                                            }
                                            return v3_2;
                                        }
                                        int v2_14;
                                        int v4_11 = v2_12.iterator();
                                        if (v4_11.hasNext()) {
                                            v2_14 = v4_11.next();
                                            if (v4_11.hasNext()) {
                                                boolean v5_17 = ((Number) ((AB.Rf1) v2_14).b).intValue();
                                                do {
                                                    int v6_3 = v4_11.next();
                                                    int v7_8 = ((Number) ((AB.Rf1) v6_3).b).intValue();
                                                    if (v5_17 < v7_8) {
                                                        v2_14 = v6_3;
                                                        v5_17 = v7_8;
                                                    }
                                                } while(v4_11.hasNext());
                                            }
                                        } else {
                                            v2_14 = 0;
                                        }
                                        int v2_15 = ((AB.Rf1) v2_14);
                                        if (v2_15 == 0) {
                                            v2_8 = 0;
                                        } else {
                                            v2_8 = ((AB.m40) v2_15.a);
                                        }
                                        if (v2_8 == 0) {
                                            int v2_18 = new java.util.ArrayList();
                                            Object v0_15 = v0_14.iterator();
                                            while (v0_15.hasNext()) {
                                                int v4_19 = v0_15.next();
                                                if (((Number) ((AB.Rf1) v4_19).b).intValue() > v1_0) {
                                                    v2_18.add(v4_19);
                                                }
                                            }
                                            int v2_20;
                                            Object v0_16 = v2_18.iterator();
                                            if (v0_16.hasNext()) {
                                                v2_20 = v0_16.next();
                                                if (v0_16.hasNext()) {
                                                    int v4_18 = ((Number) ((AB.Rf1) v2_20).b).intValue();
                                                    do {
                                                        boolean v5_18 = v0_16.next();
                                                        int v6_9 = ((Number) ((AB.Rf1) v5_18).b).intValue();
                                                        if (v4_18 > v6_9) {
                                                            v2_20 = v5_18;
                                                            v4_18 = v6_9;
                                                        }
                                                    } while(v0_16.hasNext());
                                                }
                                            } else {
                                                v2_20 = 0;
                                            }
                                            int v12_6;
                                            int v2_21 = ((AB.Rf1) v2_20);
                                            if (v2_21 == 0) {
                                                v12_6 = 0;
                                            } else {
                                                v12_6 = ((AB.m40) v2_21.a);
                                            }
                                            if (v12_6 != 0) {
                                                v2_8 = v12_6;
                                            } else {
                                                v2_8 = ((AB.m40) AB.Az.Y0(v3_6));
                                            }
                                        }
                                    }
                                }
                                v4_9 = 0;
                            } else {
                                v2_8 = ((AB.m40) v4_7.a);
                                if (v2_8 == 0) {
                                }
                            }
                            v12_9 = AB.t01.g0(v2_8, v1_0);
                        }
                        v4_6 = 0;
                    } else {
                        v12_9 = ((AB.m40) AB.Az.Y0(v3_6));
                    }
                } else {
                    v17_2 = 0;
                }
            }
        }
        return v3_2;
    }

    public final Object X(String p15, String p16, String p17, int p18, int p19, Long p20, AB.GG p21)
    {
        AB.Pa0 v4_4;
        Long v1_0 = p18;
        long v2_2 = p19;
        if (!(p21 instanceof AB.i01)) {
            v4_4 = new AB.i01(this, p21);
        } else {
            v4_4 = ((AB.i01) p21);
            int v5_5 = ((AB.i01) p21).h;
            if ((v5_5 & -2147483648) == 0) {
            } else {
                ((AB.i01) p21).h = (v5_5 - -2147483648);
            }
        }
        Object v3_2 = v4_4.f;
        int v5_4 = AB.AH.a;
        int v6_1 = v4_4.h;
        Long v10 = 0;
        if (v6_1 == 0) {
            AB.Nu0.d0(v3_2);
            if (p20 != null) {
                Object v3_4;
                if (p20.longValue() <= 0) {
                    v3_4 = 0;
                } else {
                    v3_4 = p20;
                }
                if (v3_4 != null) {
                    return new Long(v3_4.longValue());
                }
            }
            if ((AB.Bz.d0(new AB.IF1[] {new AB.IF1("bingr"), new AB.IF1("flixer"), new AB.IF1("67movies")})).contains(new AB.IF1(p15))) && ((AB.y22.a0(p16, "tv/", 0)) && ((!AB.r22.s0(p17)) && ((p18 > 0) && (p19 > 0))))) {
                v4_4.d = p18;
                v4_4.e = p19;
                v4_4.h = 1;
                v3_2 = this.p(p17, v4_4);
                if (v3_2 == v5_4) {
                    return v5_4;
                }
            } else {
                return 0;
            }
        } else {
            if (v6_1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                Long v1_5 = v4_4.e;
                long v2_4 = v4_4.d;
                AB.Nu0.d0(v3_2);
                v2_2 = v1_5;
                v1_0 = v2_4;
            }
        }
        Object v3_17 = ((AB.Ge) v3_2);
        if (!(v3_17 instanceof AB.Fe)) {
            if (!(v3_17 instanceof AB.Ee)) {
                throw new AB.SA(0);
            } else {
                return 0;
            }
        } else {
            Object v3_1 = ((AB.Qa0) ((AB.Fe) v3_17).a).a().iterator();
            while (v3_1.hasNext()) {
                AB.Pa0 v4_1 = v3_1.next();
                int v5_1 = ((AB.Pa0) v4_1);
                if ((v5_1.e() == v1_0) && (v5_1.b() == v2_2)) {
                }
                AB.Pa0 v4_2 = ((AB.Pa0) v4_1);
                if (v4_2 != null) {
                    Long v1_1 = v4_2.a();
                    if ((v1_1 != null) && (v1_1.longValue() > 0)) {
                        v10 = v1_1;
                    }
                }
                return v10;
            }
            v4_1 = 0;
        }
    }

    public final Object Y(String p45, String p46, String p47, String p48, int p49, int p50, int p51, Long p52, AB.GG p53)
    {
        int v1_2;
        Long v7_0 = p46;
        if (!(p53 instanceof AB.j01)) {
            v1_2 = new AB.j01(this, p53);
        } else {
            v1_2 = ((AB.j01) p53);
            int v2_11 = ((AB.j01) p53).t;
            if ((v2_11 & -2147483648) == 0) {
            } else {
                ((AB.j01) p53).t = (v2_11 - -2147483648);
            }
        }
        Object v18_1;
        Long v12_0;
        Long v7_2;
        Long v12_1;
        Object v0_8;
        Integer v8_0;
        int v5_0;
        int v4_0;
        Integer v8_1;
        int v3_0;
        Long v15_4;
        int v2_0;
        int v13_2;
        int v4_3;
        Long v15_8;
        int v3_1;
        int v13_5;
        int v5_1;
        int v2_2;
        Object v0_4;
        int v14_0;
        int v1_3;
        int v14_3;
        String v11_1;
        String v11_2;
        Long v6_1;
        int v1_0;
        AB.j01 v9 = v1_2;
        Object v0_9 = v9.r;
        AB.AH v10 = AB.AH.a;
        int v1_5 = v9.t;
        if (v1_5 == 0) {
            Object v0_24;
            AB.Nu0.d0(v0_9);
            Integer v8_2 = AB.nm1.H(p46);
            if (v8_2 == null) {
                v0_24 = "moviebox";
            } else {
                v0_24 = v8_2.b();
            }
            if (!this.m(v0_24)) {
                Object v0_33;
                if (!AB.y22.a0(p46, "replacement-api:", 0)) {
                    if (!AB.y22.a0(p46, "resolver-script:", 0)) {
                        v0_33 = AB.sO0.a;
                    } else {
                        v0_33 = AB.sO0.b;
                    }
                } else {
                    v0_33 = AB.sO0.c;
                }
                String v11_3 = v0_33;
                Long v12_3 = new AB.Ee(AB.ue.a);
                if ((v11_3 != AB.sO0.a) || (AB.r22.s0(p47))) {
                    v3_0 = p49;
                    v2_0 = p50;
                    v1_0 = p51;
                    v5_0 = v11_3;
                    v0_4 = v12_3;
                    v12_0 = p45;
                    v14_0 = this;
                    v11_1 = v8_2;
                    v8_0 = p52;
                    int v4_2;
                    if (v11_1 == null) {
                        v4_2 = "moviebox";
                    } else {
                        v4_2 = v11_1.b();
                    }
                    Long v15_3 = new Integer(v2_0);
                    if ((!AB.uw0.A(v4_2, "moviebox")) || ((v3_0 <= 0) || (v2_0 <= 0))) {
                        v15_3 = 0;
                    }
                    int v13_1;
                    if (v15_3 != null) {
                        v13_1 = 1;
                    } else {
                        v13_1 = 10;
                    }
                    v6_1 = v8_0;
                    v8_1 = v7_0;
                    v7_2 = v15_3;
                    v15_4 = v0_4;
                    v0_8 = v11_1;
                    v11_2 = v5_0;
                    v5_1 = v3_0;
                    v3_1 = v1_0;
                    v1_3 = 1;
                    v4_3 = v2_0;
                    v2_2 = v13_1;
                    v13_2 = v4_2;
                    if (v1_3 <= v2_2) {
                        String v26_1;
                        if (v0_8 == null) {
                            v26_1 = v12_0;
                        } else {
                            Object v18_2 = v0_8.c();
                            if (v18_2 != null) {
                                v26_1 = v18_2;
                            }
                        }
                        Object v18_3;
                        if (v0_8 == null) {
                            v18_3 = 0;
                        } else {
                            v18_3 = v0_8.a();
                        }
                        if (v18_3 == null) {
                            v18_3 = "";
                        }
                        String v28_1 = v18_3;
                        v9.d = v14_0;
                        v9.e = v12_0;
                        v9.f = v8_1;
                        v9.g = v6_1;
                        v9.h = v0_8;
                        v9.i = v11_2;
                        v9.j = v15_4;
                        v9.k = v13_2;
                        v9.l = v7_2;
                        v9.m = v5_1;
                        v9.n = v4_3;
                        v9.o = v3_1;
                        v9.p = v2_2;
                        v9.q = v1_3;
                        Long v45_3 = v0_8;
                        v9.t = 2;
                        v0_9 = AB.ii.F(v14_0, v11_2, v12_0, v5_1, v4_3, v3_1, v1_3, v13_2, v26_1, 0, v28_1, v6_1, 0, v7_2, 0, v9, 10496);
                        if (v0_9 != v10) {
                            v18_1 = v15_4;
                            v15_8 = v14_0;
                            v14_3 = v13_2;
                            v13_5 = v12_0;
                            v12_1 = v45_3;
                            Object v0_15 = ((AB.Ge) v0_9);
                            Long v45_2 = v2_2;
                            if (!(v0_15 instanceof AB.Fe)) {
                                if (!(v0_15 instanceof AB.Ee)) {
                                    throw new AB.SA(0);
                                } else {
                                    v15_4 = ((AB.Ee) v0_15);
                                }
                            } else {
                                Object v0_18 = ((AB.Fe) v0_15);
                                int v2_7 = ((AB.l40) v0_18.a);
                                v15_8.getClass();
                                int v2_8 = AB.t01.P(v2_7, v8_1, v5_1, v4_3, v3_1);
                                if (v2_8 == 0) {
                                    int v16 = 0;
                                    Object v0_19 = v0_18.a;
                                    if ((((AB.l40) v0_19).c()) && (!((AB.l40) v0_19).e().isEmpty())) {
                                        v1_3++;
                                        v2_2 = v45_2;
                                        v0_8 = v12_1;
                                        v12_0 = v13_5;
                                        v13_2 = v14_3;
                                        v14_0 = v15_8;
                                        v15_4 = v18_1;
                                    } else {
                                        v15_4 = v18_1;
                                    }
                                } else {
                                    return new AB.Fe(new AB.l40(AB.Bz.c0(AB.m40.a(v2_8, v8_1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 536870910)), 0, 0, 14));
                                }
                            }
                        } else {
                            return v10;
                        }
                    }
                } else {
                    v9.d = this;
                    v9.e = p45;
                    v9.f = p46;
                    v9.g = p52;
                    v9.h = v8_2;
                    v9.i = v11_3;
                    v9.j = v12_3;
                    v9.m = p49;
                    v9.n = p50;
                    v9.o = p51;
                    v9.t = 1;
                    v0_9 = AB.ii.S(this, p45, p46, p47, p48, v9);
                    if (v0_9 != v10) {
                        v3_0 = p49;
                        v2_0 = p50;
                        v1_0 = p51;
                        v5_0 = v11_3;
                        v4_0 = v12_3;
                        v12_0 = p45;
                        v14_0 = this;
                        v11_1 = v8_2;
                        v8_0 = p52;
                        Object v0_1 = ((AB.Ge) v0_9);
                        if (!(v0_1 instanceof AB.Fe)) {
                            if (!(v0_1 instanceof AB.Ee)) {
                                throw new AB.SA(0);
                            } else {
                                v0_4 = ((AB.Ee) v0_1);
                            }
                        } else {
                            Object v0_7 = ((AB.l40) ((AB.Fe) v0_1).a);
                            v14_0.getClass();
                            Object v18_0 = AB.t01.P(v0_7, v7_0, v3_0, v2_0, v1_0);
                            if (v18_0 == null) {
                                v0_4 = v4_0;
                            } else {
                                return new AB.Fe(new AB.l40(AB.Bz.c0(AB.m40.a(v18_0, v7_0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 536870910)), 0, 0, 14));
                            }
                        }
                    } else {
                        return v10;
                    }
                }
            } else {
                return AB.t01.c();
            }
        } else {
            if (v1_5 == 1) {
                v1_0 = v9.o;
                v2_0 = v9.n;
                v3_0 = v9.m;
                v4_0 = v9.j;
                v5_0 = v9.i;
                Long v7_1 = v9.h;
                v8_0 = v9.g;
                String v11_0 = v9.f;
                v12_0 = v9.e;
                v14_0 = v9.d;
                AB.Nu0.d0(v0_9);
                v11_1 = v7_1;
                v7_0 = v11_0;
            } else {
                if (v1_5 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v2_2 = v9.p;
                    v3_1 = v9.o;
                    v4_3 = v9.n;
                    v5_1 = v9.m;
                    v7_2 = v9.l;
                    int v13_4 = v9.k;
                    int v14_2 = v9.j;
                    v11_2 = v9.i;
                    v12_1 = v9.h;
                    Long v15_7 = v9.g;
                    v8_1 = v9.f;
                    Long v45_1 = v9.q;
                    String v46_1 = v9.e;
                    int v1_10 = v9.d;
                    AB.Nu0.d0(v0_9);
                    v18_1 = v14_2;
                    v6_1 = v15_7;
                    v15_8 = v1_10;
                    v14_3 = v13_4;
                    v1_3 = v45_1;
                    v13_5 = v46_1;
                }
            }
        }
        return v15_4;
    }

    public final Object Z(AB.y92 p34, String p35, AB.GG p36)
    {
        Object v1_3;
        if (!(p36 instanceof AB.k01)) {
            v1_3 = new AB.k01(this, p36);
        } else {
            v1_3 = ((AB.k01) p36);
            AB.t01 v2_6 = ((AB.k01) p36).h;
            if ((v2_6 & -2147483648) == 0) {
            } else {
                ((AB.k01) p36).h = (v2_6 - -2147483648);
            }
        }
        Object v1_1;
        AB.t01 v2_8;
        Object v1_27;
        AB.y92 v0_1;
        AB.m40 v7_0 = v1_3;
        AB.y92 v0_2 = v7_0.f;
        int v8_0 = AB.AH.a;
        Object v1_13 = v7_0.h;
        if (v1_13 == null) {
            AB.Nu0.d0(v0_2);
            long v4_3 = AB.Qz.s(java.util.Locale.US, "US", AB.r22.U0(p35).toString(), java.util.Locale.US, "toLowerCase(...)");
            AB.y92 v0_12 = AB.x92.b(p34.i());
            if ((!AB.ax0.y(p34.h(), AB.IF1.b)) && ((!AB.r22.s0(p34.l())) && ((!AB.r22.s0(p34.j())) && ((p34.k() > 0) && ((p34.e() > 0) && ((v0_12 != null) && (AB.t01.t.e(v4_3)))))))) {
                AB.vF1 v3_13 = this.i;
                if (v3_13 != null) {
                    AB.m01 v11_1 = new AB.m01;
                    v11_1(p34, this, v3_13, v4_3, 0);
                    v7_0.d = this;
                    v0_1 = p34;
                    v7_0.e = p34;
                    v7_0.h = 1;
                    v1_27 = AB.nv0.P(90000, v11_1, v7_0);
                    if (v1_27 != v8_0) {
                        v2_8 = this;
                        v1_1 = ((AB.Ge) v1_27);
                        if (v1_1 == null) {
                            v1_1 = new AB.Ee(new AB.we("Episode download resolution timed out", AB.xe.b));
                        }
                        if (!(v1_1 instanceof AB.Ee)) {
                            AB.vF1 v3_4 = new AB.l01(v2_8, v0_1, 0);
                            v7_0.d = v1_1;
                            v7_0.e = 0;
                            v7_0.h = 2;
                            v0_2 = AB.nv0.P(10000, v3_4, v7_0);
                            if (v0_2 == v8_0) {
                                return v8_0;
                            }
                        } else {
                            return v1_1;
                        }
                    } else {
                        return v8_0;
                    }
                } else {
                    return new AB.Ee(new AB.qe("Resolver media source is unavailable"));
                }
            } else {
                return new AB.Ee(new AB.qe("Invalid third-party episode request"));
            }
        } else {
            if (v1_13 == 1) {
                Object v1_32 = v7_0.e;
                v2_8 = ((AB.t01) v7_0.d);
                AB.Nu0.d0(v0_2);
                v1_27 = v0_2;
                v0_1 = v1_32;
            } else {
                if (v1_13 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v1_1 = ((AB.Ge) v7_0.d);
                    AB.Nu0.d0(v0_2);
                }
            }
        }
        AB.y92 v0_5 = ((java.util.List) v0_2);
        if (v0_5 == null) {
            v0_5 = AB.Q90.a;
        }
        if (!(v1_1 instanceof AB.Fe)) {
            if (!(v1_1 instanceof AB.Ee)) {
                throw new AB.SA(0);
            }
        } else {
            Object v1_10 = ((Iterable) ((java.util.List) ((AB.Fe) v1_1).a));
            AB.t01 v2_3 = new java.util.ArrayList(AB.Cz.E0(v1_10, 10));
            Object v1_11 = v1_10.iterator();
            while (v1_11.hasNext()) {
                AB.vF1 v3_9 = ((AB.m40) v1_11.next());
                v2_3.add(AB.m40.a(v3_9, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, AB.io1.l(v3_9.w(), v0_5), 0, 0, 0, 0, 0, 0, 0, 535822335));
            }
            v1_1 = new AB.Fe(v2_3);
        }
        return v1_1;
    }

    public final Object b0(String p26, int p27, String p28, AB.SN1 p29, AB.dZ1 p30, AB.AM1 p31, AB.GG p32)
    {
        AB.Fe v3_1;
        if (!(p32 instanceof AB.n01)) {
            v3_1 = new AB.n01(this, p32);
        } else {
            v3_1 = ((AB.n01) p32);
            Object v4_12 = ((AB.n01) p32).g;
            if ((v4_12 & -2147483648) == 0) {
            } else {
                ((AB.n01) p32).g = (v4_12 - -2147483648);
            }
        }
        java.util.ArrayList v1_6;
        AB.SA v2_2;
        AB.Fe v3_2;
        AB.SA v2_0 = v3_1.e;
        Object v4_1 = AB.AH.a;
        boolean v5_2 = v3_1.g;
        AB.Q90 v24 = AB.Q90.a;
        if (!v5_2) {
            AB.Nu0.d0(v2_0);
            v3_1.d = this;
            v3_1.g = 1;
            AB.SA v2_5 = this.a;
            v2_5.getClass();
            boolean v5_18 = new AB.f00(2);
            AB.Ju2.U(v5_18, "page", new Integer(p27));
            AB.Ju2.U(v5_18, "perPage", new Integer(10));
            AB.Ju2.V(v5_18, "keyword", p26);
            if (p28 != null) {
                String v7_25;
                if (AB.r22.s0(p28)) {
                    v7_25 = 0;
                } else {
                    v7_25 = p28;
                }
                if (v7_25 != null) {
                    AB.Ju2.V(v5_18, "tabId", v7_25);
                }
            }
            if (p29 != AB.SN1.b) {
                AB.Ju2.V(v5_18, "sortBy", p29.d());
                AB.Ju2.V(v5_18, "order", p30.d());
            }
            String v7_30 = new AB.f00(2);
            String v8_41 = p31.e();
            if (v8_41 != null) {
                AB.Ju2.U(v7_30, "yearMin", Integer.valueOf(v8_41.intValue()));
            }
            String v8_44 = p31.d();
            if (v8_44 != null) {
                AB.Ju2.U(v7_30, "yearMax", Integer.valueOf(v8_44.intValue()));
            }
            if (!((java.util.Collection) p31.b()).isEmpty()) {
                AB.Ju2.X(v7_30, "genre", new AB.dd(p31, 0));
            }
            if (!((java.util.Collection) p31.a()).isEmpty()) {
                AB.Ju2.X(v7_30, "country", new AB.dd(p31, 1));
            }
            if (p31.c()) {
                AB.Ju2.T(v7_30, "hasResourceOnly", Boolean.TRUE);
            }
            java.util.ArrayList v1_3 = v7_30.a();
            if (!v1_3.isEmpty()) {
                v5_18.d(v1_3, "filters");
            }
            java.util.ArrayList v1_4 = v5_18.a();
            boolean v5_0 = v2_5.f;
            v5_0.getClass();
            boolean v5_1 = new AB.hd;
            v1_6 = 0;
            v5_1("POST", "/wefeed-mobile-bff/subject-api/search/v2", AB.Bz.c0(new AB.Rf1("host", "moviebox.ph")), v5_0.c(AB.Zx0.Companion.serializer(), v1_4), AB.gd.c, 0, 0, v24, 0, 0, 0, 0, 0, 0, 0, 0, 130784);
            AB.SA v2_1 = v2_5.s(v5_1, AB.pN1.Companion.serializer(), v3_1);
            if (v2_1 != v4_1) {
                v3_2 = v2_1;
                v2_2 = this;
            } else {
                return v4_1;
            }
        } else {
            if (v5_2 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                java.util.ArrayList v1_9 = v3_1.d;
                AB.Nu0.d0(v2_0);
                v3_2 = v2_0;
                v2_2 = v1_9;
                v1_6 = 0;
            }
        }
        AB.Fe v3_3 = ((AB.Ge) v3_2);
        if (!(v3_3 instanceof AB.Fe)) {
            if (!(v3_3 instanceof AB.Ee)) {
                throw new AB.SA(0);
            }
        } else {
            AB.Fe v3_6 = ((AB.pN1) ((AB.Fe) v3_3).a);
            AB.uw0.I(v3_6, "response");
            boolean v5_6 = ((Iterable) v3_6.b());
            AB.jN1 v6_4 = new java.util.ArrayList();
            boolean v5_7 = v5_6.iterator();
            while (v5_7.hasNext()) {
                AB.Gz.I0(v6_4, ((Iterable) ((AB.sN1) v5_7.next()).b()));
            }
            boolean v5_9 = new java.util.ArrayList();
            AB.jN1 v6_5 = v6_4.iterator();
            while (v6_5.hasNext()) {
                String v7_19 = AB.d11.p(AB.d11.a, ((AB.Y22) v6_5.next()), v1_6, 30);
                if (v7_19 != null) {
                    v5_9.add(v7_19);
                }
            }
            Object v4_4 = new java.util.HashSet();
            String v7_10 = new java.util.ArrayList();
            boolean v5_10 = v5_9.iterator();
            while (v5_10.hasNext()) {
                AB.jN1 v6_18 = v5_10.next();
                if (v4_4.add(((AB.i32) v6_18).a)) {
                    v7_10.add(v6_18);
                }
            }
            Object v4_6 = ((Iterable) v3_6.b());
            boolean v5_12 = new java.util.ArrayList();
            Object v4_7 = v4_6.iterator();
            while (v4_7.hasNext()) {
                AB.Gz.I0(v5_12, ((Iterable) ((AB.sN1) v4_7.next()).a()));
            }
            Object v4_9 = new java.util.ArrayList();
            boolean v5_13 = v5_12.iterator();
            while (v5_13.hasNext()) {
                AB.jN1 v6_13 = ((AB.t02) v5_13.next());
                String v8_7 = v6_13.f();
                String v9_5 = "";
                if (v8_7 == null) {
                    v8_7 = "";
                }
                int v11_2 = AB.r22.U0(v8_7).toString();
                String v8_9 = v6_13.d();
                if (v8_9 == null) {
                    v8_9 = "";
                }
                AB.u02 v14_4;
                java.util.ArrayList v12_3 = AB.r22.U0(v8_9).toString();
                if ((v11_2.length() != 0) && (v12_3.length() != 0)) {
                    String v8_14 = v6_13.b();
                    if (v8_14 == null) {
                        v8_14 = "";
                    }
                    String v13_2 = AB.r22.U0(v8_14).toString();
                    String v8_16 = v6_13.a();
                    if (v8_16 == null) {
                        v8_16 = "";
                    }
                    AB.u02 v14_3 = AB.r22.U0(v8_16).toString();
                    String v8_19 = v6_13.c();
                    if (v8_19 == null) {
                        v8_19 = "";
                    }
                    String v15_1 = AB.r22.U0(v8_19).toString();
                    Integer v16_1 = v6_13.g();
                    String v8_21 = v6_13.h();
                    if (v8_21 == null) {
                        v8_21 = v24;
                    }
                    String v8_22 = ((Iterable) v8_21);
                    AB.u02 v10_4 = new java.util.ArrayList(AB.Cz.E0(v8_22, 10));
                    AB.u02 v0_18 = v8_22.iterator();
                    while (v0_18.hasNext()) {
                        String v8_26 = ((AB.D02) v0_18.next());
                        java.util.Iterator v26_1 = v0_18;
                        AB.u02 v0_22 = v8_26.a();
                        String v8_27 = v8_26.b();
                        if (v8_27 == null) {
                            v8_27 = "";
                        }
                        v10_4.add(new AB.x02(v0_22, AB.r22.U0(v8_27).toString()));
                        v0_18 = v26_1;
                    }
                    java.util.Iterator v18_1;
                    AB.u02 v0_19 = v6_13.i();
                    if ((v0_19 == null) || (v0_19.intValue() < 0)) {
                        v18_1 = 0;
                    } else {
                        v18_1 = v0_19;
                    }
                    AB.u02 v0_20 = v6_13.e();
                    if (v0_20 != null) {
                        v9_5 = v0_20;
                    }
                    AB.u02 v0_21 = new AB.u02;
                    v0_21(v11_2, v12_3, v13_2, v14_3, v15_1, v16_1, v10_4, v18_1, AB.d11.x(v9_5));
                    v14_4 = v0_21;
                } else {
                    v14_4 = v1_6;
                }
                if (v14_4 != null) {
                    v4_9.add(v14_4);
                }
                v1_6 = 0;
            }
            AB.u02 v0_5 = new java.util.HashSet();
            String v8_6 = new java.util.ArrayList();
            java.util.ArrayList v1_11 = v4_9.iterator();
            while (v1_11.hasNext()) {
                Object v4_11 = v1_11.next();
                if (v0_5.add(((AB.u02) v4_11).d())) {
                    v8_6.add(v4_11);
                }
            }
            String v9_4;
            AB.u02 v0_6 = v3_6.a();
            if ((v0_6 == null) || (v0_6.a() != 1)) {
                v9_4 = 0;
            } else {
                v9_4 = 1;
            }
            AB.u02 v10_2;
            AB.u02 v0_8 = v3_6.a();
            if (v0_8 == null) {
                v10_2 = 0;
            } else {
                AB.u02 v0_9 = v0_8.b();
                AB.u02 v14_2 = Integer.valueOf(v0_9);
                if (v0_9 <= null) {
                } else {
                    v10_2 = v14_2;
                }
            }
            int v11_1;
            AB.u02 v0_10 = v3_6.a();
            if (v0_10 == null) {
                v11_1 = 0;
            } else {
                v11_1 = v0_10.c();
            }
            AB.u02 v0_13 = ((Iterable) v3_6.d());
            java.util.ArrayList v12_2 = new java.util.ArrayList();
            AB.u02 v0_14 = v0_13.iterator();
            while (v0_14.hasNext()) {
                java.util.ArrayList v1_16 = AB.d11.n(((AB.wN1) v0_14.next()));
                if (v1_16 != null) {
                    v12_2.add(v1_16);
                }
            }
            AB.u02 v0_15 = new AB.jN1;
            v0_15(v7_10, v8_6, v9_4, v10_2, v11_1, v12_2, v3_6.c());
            v3_3 = new AB.Fe(v0_15);
        }
        v2_2.d(v3_3, AB.o01.h);
        return v3_3;
    }

    public final void d(AB.Ge p2, AB.wk0 p3)
    {
        if ((p2 instanceof AB.Fe)) {
            this.e(((Iterable) p3.a(((AB.Fe) p2).a)));
        }
        return;
    }

    public final Object d0(int p25, AB.GG p26, String p27)
    {
        AB.fO1 v3_4;
        if (!(p26 instanceof AB.p01)) {
            v3_4 = new AB.p01(this, p26);
        } else {
            v3_4 = ((AB.p01) p26);
            String v4_5 = ((AB.p01) p26).f;
            if ((v4_5 & -2147483648) == 0) {
            } else {
                ((AB.p01) p26).f = (v4_5 - -2147483648);
            }
        }
        AB.Fe v1_5 = v3_4.d;
        String v4_4 = AB.AH.a;
        AB.fO1 v5_3 = v3_4.f;
        if (v5_3 == null) {
            AB.Nu0.d0(v1_5);
            v3_4.f = 1;
            AB.Fe v1_6 = this.a;
            v1_6.getClass();
            AB.gd v10_0 = new AB.hd;
            int v2_5 = v10_0;
            v10_0("GET", "/wefeed-mobile-bff/subject-api/search/suggest", AB.Bz.d0(new AB.Rf1[] {new AB.Rf1("host", "moviebox.ph"), new AB.Rf1("keyword", p27), new AB.Rf1("limit", String.valueOf(p25))})), 0, AB.gd.c, 0, 0, AB.Bz.d0(new AB.Rf1[] {new AB.Rf1("keyword", p27), new AB.Rf1("limit", String.valueOf(p25))})), 0, 0, 0, 0, 0, 0, 0, 0, 130792);
            v1_5 = v1_6.s(v2_5, AB.mO1.Companion.serializer(), v3_4);
            if (v1_5 == v4_4) {
                return v4_4;
            }
        } else {
            if (v5_3 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                AB.Nu0.d0(v1_5);
            }
        }
        AB.Fe v1_4 = ((AB.Ge) v1_5);
        if (!(v1_4 instanceof AB.Fe)) {
            if (!(v1_4 instanceof AB.Ee)) {
                throw new AB.SA(0);
            }
        } else {
            AB.Fe v1_13 = ((AB.mO1) ((AB.Fe) v1_4).a);
            AB.uw0.I(v1_13, "response");
            AB.Fe v1_1 = ((Iterable) v1_13.a());
            int v2_1 = new java.util.ArrayList();
            AB.Fe v1_2 = v1_1.iterator();
            while (v1_2.hasNext()) {
                AB.fO1 v3_6;
                AB.fO1 v3_3 = ((AB.iO1) v1_2.next());
                String v4_2 = AB.r22.U0(v3_3.c()).toString();
                if (v4_2.length() != 0) {
                    v3_6 = new AB.fO1(v3_3.b(), v4_2, v3_3.d(), v3_3.a());
                } else {
                    v3_6 = 0;
                }
                if (v3_6 != null) {
                    v2_1.add(v3_6);
                }
            }
            v1_4 = new AB.Fe(v2_1);
        }
        return v1_4;
    }

    public final void e(Iterable p20)
    {
        java.util.Iterator v0 = p20.iterator();
        while (v0.hasNext()) {
            AB.i32 v1_4 = ((AB.i32) v0.next());
            if (!AB.r22.s0(v1_4.a)) {
                String v2_3 = new int[0];
                String v2_4 = AB.t01.g(v1_4.a, v2_3);
                AB.Fw v4 = this.f;
                boolean v5_1 = ((AB.i32) v4.a(v2_4));
                if (v5_1) {
                    if ((!v1_4.s) && (v5_1.s)) {
                        AB.i32 v7 = v5_1;
                    } else {
                        v7 = v1_4;
                    }
                    String v6_2 = 0;
                    int v8_0 = v1_4.w;
                    if (v8_0 == 0) {
                        v8_0 = v5_1.w;
                        if ((v8_0 == 0) || (v8_0.intValue() <= 0)) {
                            v8_0 = 0;
                        }
                    } else {
                        if (v8_0.intValue() <= 0) {
                            v8_0 = 0;
                        }
                        if (v8_0 == 0) {
                        }
                    }
                    AB.i32 v1_1 = v1_4.v;
                    if (AB.r22.s0(v1_1)) {
                        v1_1 = 0;
                    }
                    String v14;
                    if (v1_1 != null) {
                        v14 = v1_1;
                    } else {
                        AB.i32 v1_2 = v5_1.v;
                        if (!AB.r22.s0(v1_2)) {
                            v6_2 = v1_2;
                        }
                        if (v6_2 != null) {
                            v14 = v6_2;
                        } else {
                            v1_1 = v7.v;
                        }
                    }
                    int v15;
                    if (v8_0 != 0) {
                        v15 = v8_0;
                    } else {
                        v15 = v7.w;
                    }
                    v1_4 = AB.i32.a(v7, 0, 0, 0, 0, 0, 0, v14, v15, 0, 0, 27262975);
                }
                v4.b(v1_4, v2_4);
            }
        }
        return;
    }

    public final boolean e0(AB.i32 p14)
    {
        if (this.p) {
            if (p14 == null) {
                p14 = 0;
            } else {
                java.util.Iterator v0_2 = ((Iterable) p14.r);
                java.util.ArrayList v4_1 = new java.util.ArrayList();
                java.util.Iterator v0_3 = v0_2.iterator();
                while (v0_3.hasNext()) {
                    int v1_2 = v0_3.next();
                    if (!this.m(((AB.c32) v1_2).a)) {
                        v4_1.add(v1_2);
                    }
                }
                p14 = AB.i32.a(p14, 0, 0, v4_1, 0, 0, 0, 0, 0, 0, 0, 33423359);
            }
        }
        return AB.ym1.d(p14);
    }

    public final AB.i32 f(String p3)
    {
        AB.uw0.I(p3, "subjectId");
        AB.i32 v1_1 = 0;
        if (AB.r22.s0(p3)) {
            p3 = 0;
        }
        if (p3 != null) {
            AB.Fw v0_4 = new int[0];
            v1_1 = ((AB.i32) this.f.a(AB.t01.g(p3, v0_4)));
        }
        return v1_1;
    }

    public final AB.Ge f0(AB.sO0 p2, String p3, AB.tj1 p4)
    {
        AB.Ee v2_6;
        AB.uw0.I(p2, "route");
        AB.uw0.I(p3, "provider");
        AB.uw0.I(p4, "playbackInfo");
        if ((p2 != AB.sO0.a) || (!AB.ax0.y(p3, AB.IF1.b))) {
            v2_6 = new AB.Fe(p4);
        } else {
            AB.Ee v2_4 = ((java.util.List) this.m.g());
            AB.re v3_2 = ((Iterable) p4.d);
            if ((!(v3_2 instanceof java.util.Collection)) || (!((java.util.Collection) v3_2).isEmpty())) {
                AB.re v3_3 = v3_2.iterator();
                while (v3_3.hasNext()) {
                    if (AB.zv0.b0(((AB.Jk1) v3_3.next()).b, v2_4)) {
                        v2_6 = new AB.Ee(new AB.re("MovieBox original playback response uses a blocked media address", AB.se.b));
                    }
                }
            }
        }
        return v2_6;
    }

    public final boolean k(AB.Jk1 p3)
    {
        AB.uw0.I(p3, "stream");
        int v0_1 = 0;
        int v1_0 = this.i;
        if ((v1_0 != 0) && (v1_0.b(p3) == 1)) {
            v0_1 = 1;
        }
        return v0_1;
    }

    public final boolean m(String p2)
    {
        if ((!this.p) || (!AB.ax0.y(p2, AB.IF1.b))) {
            int v2_2 = 0;
        } else {
            v2_2 = 1;
        }
        return v2_2;
    }

    public final Object n(int p25, int p26, AB.GG p27)
    {
        int v2_1;
        if (!(p27 instanceof AB.mZ0)) {
            v2_1 = new AB.mZ0(this, p27);
        } else {
            v2_1 = ((AB.mZ0) p27);
            AB.Fe v3_6 = ((AB.mZ0) p27).g;
            if ((v3_6 & -2147483648) == 0) {
            } else {
                ((AB.mZ0) p27).g = (v3_6 - -2147483648);
            }
        }
        int v2_4;
        AB.Fe v1_5 = v2_1.e;
        AB.Fe v3_5 = AB.AH.a;
        int v4_0 = v2_1.g;
        int v5_0 = 1;
        if (v4_0 == 0) {
            AB.Nu0.d0(v1_5);
            v2_1.d = this;
            v2_1.g = 1;
            AB.Fe v1_6 = this.a;
            v1_6.getClass();
            int v4_1 = new AB.hd;
            java.util.ArrayList v6_0 = v4_1;
            AB.Q90 v14 = AB.Q90.a;
            int v9_1 = v14;
            AB.i32 v7_4 = new AB.kK(p25, p26);
            String v8_2 = v1_6.f;
            v8_2.getClass();
            v6_0("POST", "/wefeed-mobile-bff/subject-api/daily-movie-rec", v9_1, v8_2.c(AB.kK.Companion.serializer(), v7_4), AB.gd.c, 0, 0, v14, 0, 0, 0, 0, 0, 0, 0, 0, 130784);
            v1_5 = v1_6.s(v4_1, AB.nK.Companion.serializer(), v2_1);
            if (v1_5 != v3_5) {
                v2_4 = this;
            } else {
                return v3_5;
            }
        } else {
            if (v4_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v2_4 = v2_1.d;
                AB.Nu0.d0(v1_5);
            }
        }
        AB.Fe v1_4 = ((AB.Ge) v1_5);
        if (!(v1_4 instanceof AB.Fe)) {
            if (!(v1_4 instanceof AB.Ee)) {
                throw new AB.SA(0);
            }
        } else {
            AB.Fe v1_13 = ((AB.nK) ((AB.Fe) v1_4).a);
            AB.uw0.I(v1_13, "response");
            int v4_6 = ((Iterable) v1_13.a());
            java.util.ArrayList v6_4 = new java.util.ArrayList();
            int v4_7 = v4_6.iterator();
            do {
                String v8_0 = 0;
                if (!v4_7.hasNext()) {
                    AB.Fe v3_9 = v1_13.b();
                    if ((v3_9 == null) || (v3_9.a() != 1)) {
                        v5_0 = 0;
                    }
                    AB.Fe v1_1 = v1_13.b();
                    if (v1_1 != null) {
                        v8_0 = v1_1.b();
                    }
                    if (v8_0 == null) {
                        v8_0 = "";
                    }
                    v1_4 = new AB.Fe(new AB.ae2(v8_0, v6_4, v5_0));
                } else {
                    AB.i32 v7_2 = AB.d11.p(AB.d11.a, ((AB.Y22) v4_7.next()), 0, 30);
                }
            } while(v7_2 == null);
            v6_4.add(v7_2);
        }
        v2_4.d(v1_4, AB.nZ0.h);
        return v1_4;
    }

    public final Object o(AB.sO0 p46, String p47, int p48, int p49, int p50, int p51, String p52, String p53, AB.Hx0 p54, String p55, Long p56, AB.zk0 p57, Integer p58, AB.jS1 p59, AB.GG p60)
    {
        AB.re v1_6;
        if (!(p60 instanceof AB.oZ0)) {
            v1_6 = new AB.oZ0(this, p60);
        } else {
            v1_6 = ((AB.oZ0) p60);
            AB.se v2_31 = ((AB.oZ0) p60).q;
            if ((v2_31 & -2147483648) == 0) {
            } else {
                ((AB.oZ0) p60).q = (v2_31 - -2147483648);
            }
        }
        String v3_5;
        AB.re v1_29;
        String v5_6;
        String v8_5;
        String v3_6;
        String v4_2;
        String v4_3;
        AB.m40 v6_3;
        String v4_4;
        AB.jS1 v9_2;
        AB.m40 v6_5;
        AB.se v2_27;
        AB.m40 v18_0;
        AB.re v1_2;
        String v12_2;
        AB.se v2_28;
        String v7_12;
        String v7_13;
        AB.re v1_23;
        AB.Ee v0_1;
        AB.re v1_9;
        int v20_2;
        String v3_2;
        String v5_4;
        AB.Ee v0_3;
        AB.D61 v15_0;
        AB.oZ0 v14 = v1_6;
        AB.Ee v0_8 = v14.o;
        AB.D61 v15_1 = AB.AH.a;
        AB.re v1_19 = v14.q;
        if (v1_19 == null) {
            AB.Nu0.d0(v0_8);
            if (!this.m(p52)) {
                AB.Ee v0_16 = p46.ordinal();
                if (v0_16 != null) {
                    if (v0_16 == 1) {
                        AB.jS1 v9_3 = this.i;
                        if (v9_3 != null) {
                            v14.d = this;
                            v14.e = p52;
                            v14.f = p53;
                            v14.g = p54;
                            v14.h = p55;
                            v14.i = p57;
                            v14.j = p58;
                            v14.k = v9_3;
                            v14.l = p48;
                            v14.m = p49;
                            v14.n = p50;
                            v14.q = 2;
                            v0_8 = this.X(p52, p53, p47, p48, p49, p56, v14);
                            if (v0_8 != v15_1) {
                                v3_5 = p48;
                                v2_27 = p49;
                                v1_23 = p50;
                                v6_3 = p57;
                                v5_4 = p58;
                                v7_12 = p52;
                                v4_3 = v9_3;
                                v9_2 = this;
                                v20_2 = p54;
                                v12_2 = p53;
                                v8_5 = p55;
                                int v29_2;
                                AB.Ee v0_17 = ((Long) v0_8);
                                int v27_3 = ((String) v9_2.j.g());
                                int v13_5 = new Integer(v1_23);
                                AB.re v1_24 = v13_5.intValue();
                                int v10_4 = AB.IF1.b;
                                if ((!AB.ax0.y(v7_12, v10_4)) || (v1_24 <= null)) {
                                    v29_2 = 0;
                                } else {
                                    v29_2 = v13_5;
                                }
                                int v30_2;
                                if (!AB.ax0.y(v7_12, v10_4)) {
                                    v30_2 = 0;
                                } else {
                                    v30_2 = v5_4;
                                }
                                if ((v0_17 == null) || (v0_17.longValue() <= 0)) {
                                    int v34_2 = 0;
                                } else {
                                    v34_2 = v0_17;
                                }
                                AB.re v1_27 = new AB.kF1;
                                v1_27(v7_12, v12_2, v20_2, v8_5, 0, 0, 0, v3_5, v2_27, v27_3, AB.jF1.b, v29_2, v30_2, 0, 0, 0, v34_2, 0, 188528);
                                String v5_5 = new AB.qZ0;
                                v5_5(v6_3, v9_2, v7_12, v12_2, v8_5, v3_5, v2_27, v0_17, 0);
                                v14.d = v9_2;
                                v14.e = v7_12;
                                v14.f = v12_2;
                                v14.g = v8_5;
                                v14.h = v0_17;
                                v14.i = 0;
                                v14.j = 0;
                                v14.k = 0;
                                v14.l = v3_5;
                                v14.m = v2_27;
                                v14.q = 3;
                                AB.re v1_28 = v4_3.a(v1_27, v5_5, v14);
                                if (v1_28 != v15_1) {
                                    v6_5 = v7_12;
                                    v4_4 = v8_5;
                                    v7_13 = v9_2;
                                    v5_6 = v12_2;
                                    v3_6 = v0_17;
                                    v0_8 = v1_28;
                                    v1_29 = v2_27;
                                    v2_28 = v3_5;
                                    v0_3 = ((AB.Ge) v0_8);
                                    if (!(v0_3 instanceof AB.Fe)) {
                                        if (!(v0_3 instanceof AB.Ee)) {
                                            throw new AB.SA(0);
                                        }
                                    } else {
                                        AB.Ee v0_24 = ((AB.tj1) ((AB.Fe) v0_3).a);
                                        v7_13.getClass();
                                        v1_9 = new AB.Fe(AB.t01.a0(v0_24, v6_5, v5_6, v4_4, v2_28, v1_29, v3_6));
                                        v0_3 = v1_9;
                                    }
                                } else {
                                    return v15_1;
                                }
                                return v0_3;
                            } else {
                                return v15_1;
                            }
                        } else {
                            v0_3 = new AB.Ee(new AB.qe("Resolver media source is unavailable"));
                            return v0_3;
                        }
                    } else {
                        if (v0_16 != 2) {
                            throw new AB.SA(0);
                        }
                    }
                }
                if (AB.ax0.y(p52, AB.IF1.b)) {
                    AB.Ee v0_33;
                    if (p46 != AB.sO0.a) {
                        v0_33 = AB.sY0.b;
                    } else {
                        v0_33 = AB.sY0.a;
                    }
                    String v8_0 = new AB.pZ0;
                    AB.D61 v60_1 = v15_1;
                    v15_0 = new AB.D61();
                    v18_0 = 0;
                    AB.kF1 v17_0 = v8_0;
                    v8_0(this, p47, p48, p49, p50, p51, v0_33, p58, p59, 0);
                    v14.d = this;
                    v14.e = p46;
                    v0_1 = p59;
                    v14.f = p59;
                    v14.g = v15_0;
                    v14.q = 1;
                    v1_2 = AB.rf2.n0(v15_0, v17_0, v14);
                    AB.se v2_1 = v60_1;
                    if (v1_2 != v2_1) {
                        v4_2 = this;
                        v3_2 = p46;
                        v1_9 = ((AB.Ge) v1_2);
                        if (!(v1_9 instanceof AB.Fe)) {
                            if (!(v1_9 instanceof AB.Ee)) {
                                throw new AB.SA(0);
                            }
                        } else {
                            v1_9 = new AB.Fe(AB.d11.i(((AB.rH1) ((AB.Fe) v1_9).a)));
                        }
                        if (!(v1_9 instanceof AB.Fe)) {
                            if (!(v1_9 instanceof AB.Ee)) {
                                throw new AB.SA(0);
                            }
                        } else {
                            AB.re v1_18 = ((AB.l40) ((AB.Fe) v1_9).a);
                            AB.se v2_14 = v15_0.R().i();
                            String v5_2 = ((Iterable) v1_18.e());
                            AB.m40 v6_2 = new java.util.ArrayList(AB.Cz.E0(v5_2, 10));
                            String v5_3 = v5_2.iterator();
                            while (v5_3.hasNext()) {
                                AB.m40 v19_1 = ((AB.m40) v5_3.next());
                                if (v3_2 == AB.sO0.c) {
                                    v19_1 = AB.m40.a(v19_1, AB.Qz.B("replacement-api:", v19_1.j()), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 536870910);
                                }
                                if (v2_14 != null) {
                                    v19_1 = AB.m40.a(v19_1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v2_14, 268435455);
                                }
                                v6_2.add(v19_1);
                            }
                            v1_9 = new AB.Fe(AB.l40.a(v1_18, v6_2));
                        }
                        String v7_3;
                        if (!(v1_9 instanceof AB.Fe)) {
                            v7_3 = v18_0;
                        } else {
                            v7_3 = ((AB.Fe) v1_9);
                        }
                        String v7_5;
                        if (v7_3 == null) {
                            v7_5 = v18_0;
                        } else {
                            AB.se v2_19 = ((AB.l40) v7_3.a);
                            if (v2_19 == null) {
                            } else {
                                AB.se v2_20 = v2_19.e();
                                if (v2_20 == null) {
                                } else {
                                    AB.se v2_23 = ((AB.m40) AB.Az.a1(v2_20));
                                    if (v2_23 == null) {
                                    } else {
                                        v7_5 = v2_23.e();
                                    }
                                }
                            }
                        }
                        if ((v3_2 != AB.sO0.a) || ((v0_1 != AB.jS1.c) || ((v7_5 == null) || (!AB.zv0.b0(v7_5, ((java.util.List) v4_2.m.g())))))) {
                        } else {
                            v0_3 = new AB.Ee(new AB.re("MovieBox original download response uses a blocked media address", AB.se.b));
                        }
                    } else {
                        return v2_1;
                    }
                } else {
                    v0_3 = new AB.Ee(new AB.qe(AB.Qz.l(p52, " does not support API routes")));
                }
            } else {
                v0_3 = AB.t01.c();
            }
        } else {
            if (v1_19 == 1) {
                AB.re v1_8 = ((AB.D61) v14.g);
                AB.se v2_5 = ((AB.jS1) v14.f);
                v3_2 = ((AB.sO0) v14.e);
                v4_2 = v14.d;
                AB.Nu0.d0(v0_8);
                v15_0 = v1_8;
                v18_0 = 0;
                v1_2 = v0_8;
                v0_1 = v2_5;
            } else {
                if (v1_19 == 2) {
                    v1_23 = v14.n;
                    v2_27 = v14.m;
                    v3_5 = v14.l;
                    v4_3 = v14.k;
                    v5_4 = v14.j;
                    v6_3 = v14.i;
                    v8_5 = ((String) v14.h);
                    int v10_3 = ((AB.Hx0) v14.g);
                    v12_2 = ((String) v14.f);
                    v7_12 = ((String) v14.e);
                    v9_2 = v14.d;
                    AB.Nu0.d0(v0_8);
                    v20_2 = v10_3;
                } else {
                    if (v1_19 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v1_29 = v14.m;
                        v2_28 = v14.l;
                        v3_6 = ((Long) v14.h);
                        v4_4 = ((String) v14.g);
                        v5_6 = ((String) v14.f);
                        v6_5 = ((String) v14.e);
                        v7_13 = v14.d;
                        AB.Nu0.d0(v0_8);
                    }
                }
            }
        }
        return v0_3;
    }

    public final Object p(String p7, AB.GG p8)
    {
        String v0_1 = new int[0];
        String v0_2 = AB.t01.g(p7, v0_1);
        try {
            AB.DT v2_6 = ((AB.Qa0) this.d.a(v0_2));
        } catch (Object v7_5) {
            throw v7_5;
        }
        if (v2_6 == null) {
            AB.DT v2_2 = ((AB.CT) this.s.get(v0_2));
            if (v2_2 == null) {
                v2_2 = AB.rf2.l(this.q, 0, AB.CH.d, new AB.sZ0(this, v0_2, p7, 0), 1);
                this.s.put(v0_2, v2_2);
                v2_2.m(new AB.tg(this, v0_2, v2_2, 15));
            }
            return v2_2.r(p8);
        } else {
            return new AB.Fe(v2_6);
        }
    }

    public final Object q(int p26, AB.GG p27, String p28, String p29)
    {
        AB.tZ0 v4_1;
        if (!(p27 instanceof AB.tZ0)) {
            v4_1 = new AB.tZ0(this, p27);
        } else {
            v4_1 = ((AB.tZ0) p27);
            AB.AH v5_2 = ((AB.tZ0) p27).f;
            if ((v5_2 & -2147483648) == 0) {
            } else {
                ((AB.tZ0) p27).f = (v5_2 - -2147483648);
            }
        }
        AB.SA v1_6 = v4_1.d;
        AB.AH v5_1 = AB.AH.a;
        AB.hd v6_0 = v4_1.f;
        if (v6_0 == null) {
            AB.Nu0.d0(v1_6);
            v4_1.f = 1;
            AB.SA v1_7 = this.a;
            v1_7.getClass();
            AB.gd v11_0 = new AB.hd;
            int v2_7 = v11_0;
            v11_0("GET", "/wefeed-mobile-bff/subject-api/get-ext-captions", AB.Bz.d0(new AB.Rf1[] {new AB.Rf1("host", "moviebox.ph"), new AB.Rf1("subjectId", p28), new AB.Rf1("resourceId", p29), new AB.Rf1("episode", String.valueOf(p26))})), 0, AB.gd.c, 0, 0, AB.Bz.d0(new AB.Rf1[] {new AB.Rf1("subjectId", p28), new AB.Rf1("resourceId", p29), new AB.Rf1("episode", String.valueOf(p26))})), 0, 0, 0, 0, 0, 0, 0, 0, 130792);
            v1_6 = v1_7.s(v2_7, AB.uw.Companion.serializer(), v4_1);
            if (v1_6 == v5_1) {
                return v5_1;
            }
        } else {
            if (v6_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                AB.Nu0.d0(v1_6);
            }
        }
        AB.SA v1_5 = ((AB.Ge) v1_6);
        if (!(v1_5 instanceof AB.Fe)) {
            if (!(v1_5 instanceof AB.Ee)) {
                throw new AB.SA(0);
            }
        } else {
            AB.SA v1_2 = ((AB.uw) ((AB.Fe) v1_5).a);
            AB.uw0.I(v1_2, "response");
            v1_5 = new AB.Fe(AB.d11.h(v1_2.a()));
        }
        return v1_5;
    }

    public final Object r(int p26, int p27, AB.GG p28, String p29)
    {
        boolean v4_3;
        if (!(p28 instanceof AB.uZ0)) {
            v4_3 = new AB.uZ0(this, p28);
        } else {
            v4_3 = ((AB.uZ0) p28);
            String v5_12 = ((AB.uZ0) p28).f;
            if ((v5_12 & -2147483648) == 0) {
            } else {
                ((AB.uZ0) p28).f = (v5_12 - -2147483648);
            }
        }
        AB.Fe v1_4 = v4_3.d;
        String v5_8 = AB.AH.a;
        String v6_0 = v4_3.f;
        if (v6_0 == null) {
            AB.Nu0.d0(v1_4);
            v4_3.f = 1;
            AB.Fe v1_5 = this.a;
            v1_5.getClass();
            String v6_1 = new AB.hd;
            AB.Ei0 v9_3 = AB.Bz.c0(new AB.Rf1("host", "moviebox.ph"));
            java.util.ArrayList v7_4 = new AB.Pi0(p29, p26, p27);
            String v8_6 = v1_5.f;
            v8_6.getClass();
            AB.hd v26_1 = v6_1;
            v6_1("POST", "/wefeed-mobile-bff/subject-api/genre-top", v9_3, v8_6.c(AB.Pi0.Companion.serializer(), v7_4), AB.gd.c, 0, 0, AB.Q90.a, 0, 0, 0, 0, 0, 0, 0, 0, 130784);
            v1_4 = v1_5.s(v26_1, AB.Si0.Companion.serializer(), v4_3);
            if (v1_4 == v5_8) {
                return v5_8;
            }
        } else {
            if (v6_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                AB.Nu0.d0(v1_4);
            }
        }
        AB.Fe v1_3 = ((AB.Ge) v1_4);
        if (!(v1_3 instanceof AB.Fe)) {
            if (!(v1_3 instanceof AB.Ee)) {
                throw new AB.SA(0);
            }
        } else {
            AB.Fe v1_12 = ((AB.Si0) ((AB.Fe) v1_3).a);
            AB.uw0.I(v1_12, "response");
            String v6_4 = v1_12.a();
            boolean v4_9 = ((Iterable) v1_12.b());
            java.util.ArrayList v7_8 = new java.util.ArrayList();
            boolean v4_10 = v4_9.iterator();
            String v5_11 = 0;
            while(true) {
                AB.Ei0 v9_0 = 0;
                if (!v4_10.hasNext()) {
                    break;
                }
                String v8_1 = v4_10.next();
                String v10_1 = (v5_11 + 1);
                if (v5_11 < null) {
                    AB.Bz.y0();
                    throw 0;
                } else {
                    String v8_2 = ((AB.Ii0) v8_1);
                    String v5_1 = v8_2.c();
                    if (v5_1 != null) {
                        AB.i32 v13_0 = AB.d11.p(AB.d11.a, v5_1, 0, 30);
                        if (v13_0 != null) {
                            if ((AB.r22.s0(v13_0.u)) && (!AB.r22.s0(v1_12.c()))) {
                                v13_0 = AB.i32.a(v13_0, 0, 0, 0, 0, 0, AB.d11.x(v1_12.c()), 0, 0, 0, 0, 32505855);
                            }
                            String v5_9 = v8_2.a();
                            Integer v11_1 = Integer.valueOf(v5_9);
                            if (v5_9 > null) {
                                v9_0 = v11_1;
                            }
                            String v5_10;
                            if (v9_0 == null) {
                                v5_10 = v10_1;
                            } else {
                                v5_10 = v9_0.intValue();
                            }
                            v9_0 = new AB.Ei0(v5_10, v8_2.b(), v13_0);
                        }
                    }
                    if (v9_0 != null) {
                        v7_8.add(v9_0);
                    }
                    v5_11 = v10_1;
                }
            }
            String v8_0;
            boolean v4_0 = v1_12.d();
            if ((!v4_0) || (v4_0.a() != 1)) {
                v8_0 = 0;
            } else {
                v8_0 = 1;
            }
            AB.Fe v2_0 = v1_12.d();
            if (v2_0 != null) {
                v9_0 = v2_0.b();
            }
            if (v9_0 == null) {
                v9_0 = "";
            }
            AB.Fe v1_2 = new AB.Li0;
            v1_2(v6_4, v7_8, v8_0, v9_0, AB.d11.x(v1_12.c()));
            v1_3 = new AB.Fe(v1_2);
        }
        return v1_3;
    }

    public final Object s(int p32, int p33, AB.GG p34, String p35)
    {
        AB.vZ0 v4_1;
        if (!(p34 instanceof AB.vZ0)) {
            v4_1 = new AB.vZ0(this, p34);
        } else {
            v4_1 = ((AB.vZ0) p34);
            AB.AH v5_2 = ((AB.vZ0) p34).i;
            if ((v5_2 & -2147483648) == 0) {
            } else {
                ((AB.vZ0) p34).i = (v5_2 - -2147483648);
            }
        }
        AB.t01 v11_0;
        AB.sH v12_2;
        Object v9_2;
        Object v2_1 = v4_1.g;
        AB.AH v5_1 = AB.AH.a;
        AB.t01 v6_0 = v4_1.i;
        if (v6_0 == null) {
            AB.Nu0.d0(v2_1);
            v4_1.d = this;
            v4_1.e = p32;
            v4_1.f = p33;
            v4_1.i = 1;
            AB.t01 v6_1 = this.a;
            v6_1.getClass();
            Object v9_0 = AB.Bz.L();
            if (p32 != 1) {
                v9_0.add(new AB.Rf1("page", String.valueOf(p33)));
            }
            v9_0.add(new AB.Rf1("tabId", String.valueOf(p32)));
            v9_0.add(new AB.Rf1("version", p35));
            AB.iD0 v16 = AB.Bz.E(v9_0);
            Object v9_1 = AB.Bz.L();
            v9_1.add(new AB.Rf1("tabId", String.valueOf(p32)));
            if (p32 == 1) {
                v9_1.add(new AB.Rf1("version", p35));
            }
            Object v3_2 = new AB.hd;
            v3_2("GET", "/wefeed-mobile-bff/tab-operating", v16, 0, AB.gd.c, 0, 0, AB.Bz.E(v9_1), 0, 0, 0, 0, 0, 0, 0, 0, 130792);
            Object v3_3 = v6_1.s(v3_2, AB.Vp0.Companion.serializer(), v4_1);
            if (v3_3 != v5_1) {
                v11_0 = this;
                v12_2 = p32;
                v9_2 = p33;
                v2_1 = v3_3;
                AB.sH v1_1 = v11_0.n;
                Object v2_0 = new AB.xZ0;
                v2_0(v9_2, ((AB.Ge) v2_1), v11_0, v12_2, 0);
                v4_1.d = 0;
                v4_1.i = 2;
                v2_1 = AB.rf2.n0(v1_1, v2_0, v4_1);
                if (v2_1 == v5_1) {
                    return v5_1;
                }
            } else {
                return v5_1;
            }
        } else {
            if (v6_0 == 1) {
                AB.sH v1_4 = v4_1.f;
                Object v3_4 = v4_1.e;
                AB.t01 v6_3 = v4_1.d;
                AB.Nu0.d0(v2_1);
                v9_2 = v1_4;
                v12_2 = v3_4;
                v11_0 = v6_3;
            } else {
                if (v6_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    AB.Nu0.d0(v2_1);
                }
            }
        }
        return v2_1;
    }

    public final Object t(int p9, int p10, AB.GG p11, String p12)
    {
        AB.Q32 v0_2;
        if (!(p11 instanceof AB.yZ0)) {
            v0_2 = new AB.yZ0(this, p11);
        } else {
            v0_2 = ((AB.yZ0) p11);
            String v1_2 = ((AB.yZ0) p11).f;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((AB.yZ0) p11).f = (v1_2 - -2147483648);
            }
        }
        AB.Q32 v11_1 = v0_2.d;
        String v1_1 = AB.AH.a;
        String v2_0 = v0_2.f;
        if (v2_0 == null) {
            AB.Nu0.d0(v11_1);
            v0_2.f = 1;
            v11_1 = this.a.A(p9, p10, v0_2, p12);
            if (v11_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                AB.Nu0.d0(v11_1);
            }
        }
        AB.Q32 v11_3 = ((AB.Ge) v11_1);
        if (!(v11_3 instanceof AB.Fe)) {
            if (!(v11_3 instanceof AB.Ee)) {
                throw new AB.SA(0);
            }
        } else {
            java.util.ArrayList v9_10 = ((Iterable) ((AB.jF0) ((AB.Fe) v11_3).a).b());
            java.util.Iterator v10_4 = new java.util.ArrayList();
            java.util.ArrayList v9_11 = v9_10.iterator();
            while (v9_11.hasNext()) {
                AB.Q32 v11_13 = v9_11.next();
                if (!AB.r22.s0(((AB.hF0) v11_13).e())) {
                    v10_4.add(v11_13);
                }
            }
            java.util.ArrayList v9_13 = new java.util.ArrayList(AB.Cz.E0(v10_4, 10));
            java.util.Iterator v10_5 = v10_4.iterator();
            while (v10_5.hasNext()) {
                AB.Q32 v11_11 = ((AB.hF0) v10_5.next());
                String v1_3 = v11_11.b();
                String v2_2 = AB.r22.U0(v11_11.c()).toString();
                String v12_8 = AB.r22.U0(v11_11.d()).toString();
                if (AB.r22.s0(v12_8)) {
                    v12_8 = v11_11.c();
                }
                AB.Q32 v11_12 = new AB.Q32;
                v11_12(v1_3, v2_2, v12_8, v11_11.e(), 0, AB.R90.a, 32);
                v9_13.add(v11_12);
            }
            v11_3 = new AB.Fe(v9_13);
        }
        return v11_3;
    }

    public final Object u(int p5, int p6, AB.b21 p7, AB.GG p8)
    {
        AB.zZ0 v0_2;
        if (!(p8 instanceof AB.zZ0)) {
            v0_2 = new AB.zZ0(this, p8);
        } else {
            v0_2 = ((AB.zZ0) p8);
            AB.AH v1_2 = ((AB.zZ0) p8).g;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((AB.zZ0) p8).g = (v1_2 - -2147483648);
            }
        }
        AB.SA v5_1;
        AB.Fe v8_1 = v0_2.e;
        AB.AH v1_1 = AB.AH.a;
        int v2_0 = v0_2.g;
        if (v2_0 == 0) {
            AB.Nu0.d0(v8_1);
            v0_2.d = this;
            v0_2.g = 1;
            v8_1 = this.a.B(p5, p6, p7, v0_2);
            if (v8_1 != v1_1) {
                v5_1 = this;
            } else {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v5_1 = v0_2.d;
                AB.Nu0.d0(v8_1);
            }
        }
        AB.Fe v8_3 = ((AB.Ge) v8_1);
        if (!(v8_3 instanceof AB.Fe)) {
            if (!(v8_3 instanceof AB.Ee)) {
                throw new AB.SA(0);
            }
        } else {
            v8_3 = new AB.Fe(AB.d11.a.m(((AB.gN1) ((AB.Fe) v8_3).a)));
        }
        v5_1.d(v8_3, AB.AZ0.h);
        return v8_3;
    }

    public final Object v(AB.sO0 p43, String p44, int p45, int p46, String p47, String p48, AB.Hx0 p49, String p50, Integer p51, boolean p52, Integer p53, Long p54, java.util.Set p55, Long p56, String p57, AB.zk0 p58, AB.GG p59)
    {
        AB.Fe v2_0;
        AB.dh1 v10_0 = p44;
        if (!(p59 instanceof AB.BZ0)) {
            v2_0 = new AB.BZ0(this, p59);
        } else {
            v2_0 = ((AB.BZ0) p59);
            AB.Fw v3_1 = ((AB.BZ0) p59).w;
            if ((v3_1 & -2147483648) == 0) {
            } else {
                ((AB.BZ0) p59).w = (v3_1 - -2147483648);
            }
        }
        AB.Hx0 v24;
        AB.Fw v3_8;
        AB.Fe v2_10;
        int v32;
        AB.uY0 v30;
        boolean v31;
        Integer v27;
        String v23;
        int v22;
        AB.dh1 v26;
        AB.tj1 v0_14;
        Integer v5_8;
        String v29;
        Object v1_4;
        AB.Fw v3_0;
        AB.t01 v6_0;
        boolean v28;
        java.util.Set v36;
        AB.Fe v35;
        int v15_0;
        AB.t01 v33;
        AB.Fe v2_6;
        String v25;
        int v14_0 = v2_0;
        AB.tj1 v0_15 = v14_0.u;
        int v15_1 = AB.AH.a;
        AB.Fe v2_9 = v14_0.w;
        if (v2_9 == null) {
            AB.Nu0.d0(v0_15);
            if (!this.m(p47)) {
                if (p43 != AB.sO0.b) {
                    AB.tj1 v0_33 = v15_1;
                    v5_8 = 0;
                    if ((AB.uw0.A(p47, "moviebox")) || (AB.uw0.A(p47, "bollywood"))) {
                        AB.Fe v2_13;
                        AB.Fe v2_12 = p43.ordinal();
                        if (v2_12 == null) {
                            v2_13 = AB.sY0.a;
                        } else {
                            if (v2_12 == 1) {
                                throw new IllegalStateException("Handled above");
                            } else {
                                if (v2_12 != 2) {
                                    throw new AB.SA(0);
                                } else {
                                    v2_13 = AB.sY0.b;
                                }
                            }
                        }
                        AB.Fw v3_25 = v2_13.name();
                        AB.t01 v7_10 = new StringBuilder();
                        v7_10.append(v3_25);
                        v7_10.append(":");
                        v7_10.append(p44);
                        v7_10.append(":");
                        v7_10.append(p45);
                        v7_10.append(":");
                        v7_10.append(p46);
                        AB.Fw v3_27 = v7_10.toString();
                        AB.Jk1 v8_17 = ((AB.tj1) this.h.a(v3_27));
                        if (v8_17 == null) {
                            v14_0.d = this;
                            v14_0.e = p44;
                            v14_0.f = p47;
                            v14_0.g = v3_27;
                            v14_0.w = 3;
                            AB.Fe v2_16 = AB.Rv2.C(this.a, p44, p45, p46, v2_13, v14_0);
                            if (v2_16 != v0_33) {
                                v0_15 = v2_16;
                                v2_10 = v3_27;
                                v6_0 = this;
                                v3_0 = p47;
                            } else {
                                return v0_33;
                            }
                        } else {
                            return new AB.Fe(v8_17);
                        }
                    } else {
                        return new AB.Ee(new AB.qe(AB.Qz.l(p47, " does not support API routes")));
                    }
                } else {
                    AB.Jk1 v8_0 = this.i;
                    if (v8_0 != null) {
                        if ((p53 == 0) || (p53.intValue() <= 0)) {
                            String v4_1 = 0;
                        } else {
                            v4_1 = p53;
                        }
                        AB.Fw v3_2 = new AB.CZ0;
                        int v18_0 = v3_2;
                        int v19_0 = v4_1;
                        String v9_1 = ((String) this.j.g());
                        int v16_0 = v15_1;
                        v15_0 = v8_0;
                        v3_2(this, p47, p48, p44, p45, p46, p56, 0);
                        v14_0.d = p57;
                        v14_0.e = p58;
                        v14_0.f = v15_0;
                        v14_0.g = p47;
                        v14_0.h = p48;
                        v14_0.i = p49;
                        v14_0.j = p50;
                        v14_0.k = p44;
                        v14_0.l = p51;
                        v14_0.m = v9_1;
                        AB.t01 v6_2 = AB.jF1.a;
                        v14_0.n = v6_2;
                        AB.t01 v7_3 = v19_0;
                        v14_0.o = v7_3;
                        v14_0.p = p54;
                        v14_0.q = ((java.util.Set) p55);
                        v14_0.r = p52;
                        v14_0.s = p45;
                        v14_0.t = p46;
                        v14_0.w = 1;
                        AB.tj1 v0_13 = AB.nv0.P(1500, v18_0, v14_0);
                        v1_4 = v16_0;
                        if (v0_13 != v1_4) {
                            v24 = p49;
                            v28 = p52;
                            v36 = p55;
                            v3_8 = v0_13;
                            v23 = p48;
                            v25 = p50;
                            v27 = p51;
                            v32 = v6_2;
                            v33 = v7_3;
                            v35 = p54;
                            v31 = v9_1;
                            v26 = p44;
                            v29 = p45;
                            v30 = p46;
                            v22 = p47;
                            v0_14 = p57;
                            v2_6 = p58;
                            boolean v39;
                            Long v38_1 = ((Long) v3_8);
                            if (v0_14 == null) {
                                v39 = 0;
                            } else {
                                AB.Jk1 v8_4 = AB.r22.U0(v0_14).toString();
                                if ((v8_4 == null) || (v8_4.length() <= 0)) {
                                } else {
                                    v39 = v8_4;
                                }
                            }
                            AB.tj1 v0_21 = new AB.kF1;
                            v0_21(v22, v23, v24, v25, v26, v27, v28, v29, v30, v31, v32, v33, 0, v35, v36, 0, v38_1, v39, 36864);
                            v14_0.d = 0;
                            v14_0.e = 0;
                            v14_0.f = 0;
                            v14_0.g = 0;
                            v14_0.h = 0;
                            v14_0.i = 0;
                            v14_0.j = 0;
                            v14_0.k = 0;
                            v14_0.l = 0;
                            v14_0.m = 0;
                            v14_0.n = 0;
                            v14_0.o = 0;
                            v14_0.p = 0;
                            v14_0.q = 0;
                            v14_0.w = 2;
                            v0_15 = v15_0.a(v0_21, v2_6, v14_0);
                            if (v0_15 != v1_4) {
                                return v0_15;
                            } else {
                                return v1_4;
                            }
                        } else {
                            return v1_4;
                        }
                    } else {
                        return new AB.Ee(new AB.qe("Resolver media source is unavailable"));
                    }
                }
            } else {
                return AB.t01.c();
            }
        } else {
            if (v2_9 == 1) {
                AB.Fe v2_8 = v14_0.s;
                AB.Fw v3_9 = v14_0.r;
                String v4_5 = ((java.util.Set) v14_0.q);
                Integer v5_4 = v14_0.p;
                AB.t01 v6_3 = v14_0.o;
                AB.dh1 v10_1 = v14_0.n;
                String v11_1 = v14_0.m;
                int v12_0 = v14_0.l;
                int v13_0 = v14_0.k;
                AB.t01 v7_4 = v14_0.j;
                AB.Jk1 v8_3 = v14_0.i;
                AB.Jk1 v43_1 = v14_0.t;
                int v44_1 = v14_0.h;
                int v45_1 = v14_0.g;
                int v46_1 = ((AB.vF1) v14_0.f);
                int v47_1 = ((AB.zk0) v14_0.e);
                Object v1_15 = ((String) v14_0.d);
                AB.Nu0.d0(v0_15);
                v30 = v43_1;
                v23 = v44_1;
                v22 = v45_1;
                v29 = v2_8;
                v28 = v3_9;
                v36 = v4_5;
                v35 = v5_4;
                v33 = v6_3;
                v25 = v7_4;
                v24 = v8_3;
                v32 = v10_1;
                v31 = v11_1;
                v27 = v12_0;
                v26 = v13_0;
                v2_6 = v47_1;
                v3_8 = v0_15;
                v0_14 = v1_15;
                v1_4 = v15_1;
                v15_0 = v46_1;
            } else {
                if (v2_9 == 2) {
                    AB.Nu0.d0(v0_15);
                    return v0_15;
                } else {
                    if (v2_9 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v2_10 = v14_0.g;
                        v3_0 = ((String) v14_0.f);
                        Integer v5_7 = ((String) v14_0.e);
                        v6_0 = ((AB.t01) v14_0.d);
                        AB.Nu0.d0(v0_15);
                        v10_0 = v5_7;
                        v5_8 = 0;
                    }
                }
            }
        }
        AB.tj1 v0_25 = ((AB.Ge) v0_15);
        AB.Jk1 v8_5 = (v0_25 instanceof AB.Ee);
        if (v8_5 == null) {
            String v9_3 = new StringBuilder("play_info_mapping:");
            v9_3.append(v10_0);
            String v9_4 = v9_3.toString();
            AB.uw0.I(v9_4, "scenario");
            AB.dh1 v10_4 = new AB.dh1(v9_4, new AB.d5(18), new AB.uY0(12));
            v10_4.a("domain_mapping_start", "dto");
            if (!(v0_25 instanceof AB.Fe)) {
                if (v8_5 == null) {
                    throw new AB.SA(0);
                }
            } else {
                v0_25 = new AB.Fe(AB.d11.k(((AB.Li1) ((AB.Fe) v0_25).a)));
            }
            if (!(v0_25 instanceof AB.Fe)) {
                if (!(v0_25 instanceof AB.Ee)) {
                    throw new AB.SA(0);
                }
            } else {
                AB.tj1 v0_38 = ((AB.tj1) ((AB.Fe) v0_25).a);
                if (AB.uw0.A(v3_0, "bollywood")) {
                    Object v1_19 = ((Iterable) v0_38.d);
                    AB.Fw v3_15 = new java.util.ArrayList(AB.Cz.E0(v1_19, 10));
                    Object v1_20 = v1_19.iterator();
                    while (v1_20.hasNext()) {
                        AB.Jk1 v8_13 = ((AB.Jk1) v1_20.next());
                        String v9_7 = v8_13.u;
                        if (v9_7 == null) {
                            v9_7 = "bollywood";
                        }
                        String v11_6 = v8_13.v;
                        if (AB.r22.s0(v11_6)) {
                            v11_6 = "bollywood";
                        }
                        v3_15.add(AB.Jk1.a(v8_13, 0, 0, 0, 0, 0, 0, v9_7, v11_6, 0, 1070596095));
                    }
                    v0_38 = AB.tj1.a(v0_38, v3_15, v5_8, 55);
                }
                v0_25 = new AB.Fe(v0_38);
            }
            v10_4.a("domain_mapping_end", "success");
            if ((v0_25 instanceof AB.Fe)) {
                Object v1_27 = ((AB.Fe) v0_25);
                if (!((java.util.Collection) ((AB.tj1) v1_27.a).d).isEmpty()) {
                    v6_0.h.b(v1_27.a, v2_10);
                }
            }
            return v0_25;
        } else {
            return v0_25;
        }
    }

    public final Object w(int p38, String p39, String p40, String p41, String p42, int p43, AB.GG p44)
    {
        String v7_1;
        Boolean v2_2 = p40;
        int v3_1 = p41;
        if (!(p44 instanceof AB.DZ0)) {
            v7_1 = new AB.DZ0(this, p44);
        } else {
            v7_1 = ((AB.DZ0) p44);
            AB.u02 v8_0 = ((AB.DZ0) p44).j;
            if ((v8_0 & -2147483648) == 0) {
            } else {
                ((AB.DZ0) p44).j = (v8_0 - -2147483648);
            }
        }
        int v4_4;
        int v1_4;
        AB.Fe v5_1 = v7_1.h;
        int v9_4 = v7_1.j;
        if (v9_4 == 0) {
            AB.Nu0.d0(v5_1);
            v7_1.d = p39;
            v7_1.e = p40;
            v7_1.f = p41;
            v7_1.g = this;
            v7_1.j = 1;
            AB.Fe v5_6 = this.a;
            v5_6.getClass();
            int v9_5 = AB.Bz.L();
            v9_5.add(new AB.Rf1("host", "moviebox.ph"));
            v9_5.add(new AB.Rf1("page", String.valueOf(p38)));
            v9_5.add(new AB.Rf1("perPage", "8"));
            v9_5.add(new AB.Rf1("label", p39));
            v9_5.add(new AB.Rf1("category", p40));
            v9_5.add(new AB.Rf1("recType", p41));
            if (!AB.r22.s0(p42)) {
                v9_5.add(new AB.Rf1("topIds", p42));
            }
            int v17_2 = v5_6;
            v9_5.add(new AB.Rf1("tabId", String.valueOf(p43)));
            boolean v21_3 = AB.Bz.E(v9_5);
            int v27_2 = AB.Bz.c0(new AB.Rf1("Cache-Control", "no-cache"));
            AB.u02 v8_21 = AB.Bz.L();
            v8_21.add(new AB.Rf1("page", String.valueOf(p38)));
            v8_21.add(new AB.Rf1("perPage", "8"));
            v8_21.add(new AB.Rf1("label", p39));
            v8_21.add(new AB.Rf1("category", p40));
            v8_21.add(new AB.Rf1("recType", p41));
            if (!AB.r22.s0(p42)) {
                v8_21.add(new AB.Rf1("topIds", p42));
            }
            v8_21.add(new AB.Rf1("tabId", String.valueOf(p43)));
            int v1_2 = new AB.hd;
            v1_2("GET", "/wefeed-mobile-bff/playlist/content", v21_3, 0, AB.gd.c, 0, 0, AB.Bz.E(v8_21), v27_2, 0, 0, 0, 0, 0, 0, 0, 130280);
            v5_1 = v17_2.s(v1_2, AB.Us1.Companion.serializer(), v7_1);
            int v1_3 = AB.AH.a;
            if (v5_1 != v1_3) {
                v1_4 = this;
                v4_4 = p39;
            } else {
                return v1_3;
            }
        } else {
            if (v9_4 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                AB.Os1 v0_3 = v7_1.g;
                Boolean v2_1 = v7_1.f;
                int v3_0 = v7_1.e;
                v4_4 = v7_1.d;
                AB.Nu0.d0(v5_1);
                v1_4 = v0_3;
                v3_1 = v2_1;
                v2_2 = v3_0;
            }
        }
        AB.Fe v5_2 = ((AB.Ge) v5_1);
        if (!(v5_2 instanceof AB.Fe)) {
            if (!(v5_2 instanceof AB.Ee)) {
                throw new AB.SA(0);
            }
        } else {
            AB.Fe v5_5 = ((AB.Us1) ((AB.Fe) v5_2).a);
            AB.uw0.I(v5_5, "response");
            AB.uw0.I(v2_2, "category");
            AB.uw0.I(v3_1, "recommendationType");
            AB.uw0.I(v4_4, "label");
            Boolean v2_4 = AB.y22.T(AB.r22.U0(v2_2).toString(), "CAST");
            AB.Os1 v0_13 = v5_5.a();
            if (v0_13 == null) {
                v0_13 = "";
            }
            AB.Os1 v0_18;
            AB.Os1 v0_17;
            if (!AB.r22.s0(v0_13)) {
                AB.Os1 v0_14 = AB.d11.x(v0_13);
                if (v0_14.length() != 0) {
                    try {
                        AB.Os1 v0_15 = AB.d11.c.d(v0_14);
                    } catch (AB.Os1 v0_16) {
                        v0_15 = AB.Nu0.r(v0_16);
                    }
                    if ((v0_15 instanceof AB.DH1)) {
                        v0_15 = 0;
                    }
                    if (!(v0_15 instanceof AB.Zx0)) {
                        v0_17 = 0;
                    } else {
                        v0_17 = ((AB.Zx0) v0_15);
                    }
                    if (v0_17 != null) {
                        AB.u02 v8_10 = new AB.f00(2);
                        AB.Os1 v0_21 = v0_17.entrySet().iterator();
                        while (v0_21.hasNext()) {
                            java.util.Iterator v10_12 = ((java.util.Map$Entry) v0_21.next());
                            v8_10.d(((AB.Hx0) v10_12.getValue()), ((String) v10_12.getKey()));
                        }
                        AB.Os1 v0_23 = AB.r22.U0(v3_1).toString();
                        if (v0_23.length() <= 0) {
                            v0_23 = 0;
                        }
                        if (v0_23 != null) {
                            AB.Ju2.V(v8_10, "rec_type", v0_23);
                        }
                        AB.Os1 v0_25 = AB.r22.U0(v4_4).toString();
                        if (v0_25.length() <= 0) {
                            v0_25 = 0;
                        }
                        if (v0_25 != null) {
                            AB.Ju2.V(v8_10, "label", v0_25);
                        }
                        v0_18 = AB.d11.x(v8_10.a().toString());
                        int v3_5 = v5_5.f();
                        if (v3_5 == 0) {
                            v3_5 = "";
                        }
                        int v18_1;
                        int v4_5 = AB.Q90.a;
                        AB.u02 v8_11 = 10;
                        if (v2_4 == null) {
                            java.util.Iterator v10_4 = v5_5.e();
                            if (v10_4 == null) {
                                v10_4 = v4_5;
                            }
                            java.util.Iterator v10_5 = ((Iterable) v10_4);
                            boolean v11_2 = new java.util.ArrayList();
                            java.util.Iterator v10_6 = v10_5.iterator();
                            while (v10_6.hasNext()) {
                                int v12_7 = AB.d11.p(AB.d11.a, ((AB.Y22) v10_6.next()), 0, 30);
                                if (v12_7 != 0) {
                                    v11_2.add(v12_7);
                                }
                            }
                            java.util.ArrayList v6_5 = new java.util.ArrayList(AB.Cz.E0(v11_2, 10));
                            java.util.Iterator v10_8 = v11_2.iterator();
                            while (v10_8.hasNext()) {
                                boolean v11_5 = ((AB.i32) v10_8.next());
                                if ((AB.r22.s0(v11_5.u)) && (!AB.r22.s0(v0_18))) {
                                    v11_5 = AB.i32.a(v11_5, 0, 0, 0, 0, 0, v0_18, 0, 0, 0, 0, 32505855);
                                }
                                v6_5.add(v11_5);
                            }
                            v18_1 = v6_5;
                        } else {
                            v18_1 = v4_5;
                        }
                        AB.u02 v19_2;
                        if (v2_4 == null) {
                            v19_2 = v4_5;
                        } else {
                            java.util.ArrayList v6_6 = v5_5.d();
                            if (v6_6 == null) {
                                v6_6 = v4_5;
                            }
                            java.util.ArrayList v6_7 = ((Iterable) v6_6);
                            java.util.Iterator v10_10 = new java.util.ArrayList();
                            java.util.ArrayList v6_8 = v6_7.iterator();
                            while (v6_8.hasNext()) {
                                boolean v11_8 = ((AB.t02) v6_8.next());
                                int v12_8 = v11_8.f();
                                if (v12_8 == 0) {
                                    v12_8 = "";
                                }
                                int v20_3 = AB.r22.U0(v12_8).toString();
                                int v12_10 = v11_8.d();
                                if (v12_10 == 0) {
                                    v12_10 = "";
                                }
                                AB.u02 v8_15;
                                boolean v21_2 = AB.r22.U0(v12_10).toString();
                                if ((v20_3.length() != 0) && (v21_2.length() != 0)) {
                                    int v12_14 = v11_8.b();
                                    if (v12_14 == 0) {
                                        v12_14 = "";
                                    }
                                    String v22_3 = AB.r22.U0(v12_14).toString();
                                    int v12_16 = v11_8.a();
                                    if (v12_16 == 0) {
                                        v12_16 = "";
                                    }
                                    String v23_1 = AB.r22.U0(v12_16).toString();
                                    int v12_18 = v11_8.c();
                                    if (v12_18 == 0) {
                                        v12_18 = "";
                                    }
                                    String v24_2 = AB.r22.U0(v12_18).toString();
                                    Integer v25_2 = v11_8.g();
                                    int v12_20 = v11_8.h();
                                    if (v12_20 == 0) {
                                        v12_20 = v4_5;
                                    }
                                    int v12_21 = ((Iterable) v12_20);
                                    java.util.ArrayList v13_5 = new java.util.ArrayList(AB.Cz.E0(v12_21, v8_11));
                                    int v12_22 = v12_21.iterator();
                                    while (v12_22.hasNext()) {
                                        String v14_6 = ((AB.D02) v12_22.next());
                                        AB.u02 v8_16 = v14_6.a();
                                        String v14_8 = v14_6.b();
                                        if (v14_8 == null) {
                                            v14_8 = "";
                                        }
                                        v13_5.add(new AB.x02(v8_16, AB.r22.U0(v14_8).toString()));
                                    }
                                    int v27_1;
                                    AB.u02 v8_12 = v11_8.i();
                                    if ((v8_12 == null) || (v8_12.intValue() < 0)) {
                                        v27_1 = 0;
                                    } else {
                                        v27_1 = v8_12;
                                    }
                                    AB.u02 v8_13 = v11_8.e();
                                    if (v8_13 == null) {
                                        v8_13 = "";
                                    }
                                    String v28_1;
                                    AB.u02 v8_14 = AB.d11.x(v8_13);
                                    if (!AB.r22.s0(v8_14)) {
                                        v28_1 = v8_14;
                                    } else {
                                        v28_1 = v0_18;
                                    }
                                    v8_15 = new AB.u02;
                                    v8_15(v20_3, v21_2, v22_3, v23_1, v24_2, v25_2, v13_5, v27_1, v28_1);
                                } else {
                                    v8_15 = 0;
                                }
                                if (v8_15 != null) {
                                    v10_10.add(v8_15);
                                }
                                v8_11 = 10;
                            }
                            v19_2 = v10_10;
                        }
                        int v20_2;
                        AB.Os1 v0_28 = v5_5.b();
                        if (v0_28 == null) {
                            v20_2 = 0;
                        } else {
                            v20_2 = AB.uw0.A(v0_28.a(), Boolean.TRUE);
                        }
                        boolean v21_1;
                        AB.Os1 v0_31 = v5_5.b();
                        if (v0_31 == null) {
                            v21_1 = 0;
                        } else {
                            AB.Os1 v0_32 = v0_31.b();
                            if (v0_32 == null) {
                            } else {
                                AB.Os1 v0_33 = AB.y22.d0(v0_32);
                                if ((v0_33 == null) || (v0_33.intValue() <= 0)) {
                                } else {
                                    v21_1 = v0_33;
                                }
                            }
                        }
                        if ((v2_4 != null) || (!AB.uw0.A(v5_5.c(), Boolean.TRUE))) {
                            String v22_2 = 0;
                        } else {
                            v22_2 = 1;
                        }
                        AB.Os1 v0_36 = new AB.Os1;
                        v0_36(v3_5, v18_1, v19_2, v20_2, v21_1, v22_2);
                        v5_2 = new AB.Fe(v0_36);
                        v1_4.d(v5_2, AB.EZ0.h);
                        return v5_2;
                    }
                }
                v0_18 = "";
            } else {
                v0_17 = new AB.Zx0(AB.R90.a);
            }
        }
        v1_4.d(v5_2, AB.EZ0.h);
        return v5_2;
    }

    public final Object x(String p23, AB.GG p24)
    {
        int v2_1;
        if (!(p24 instanceof AB.FZ0)) {
            v2_1 = new AB.FZ0(this, p24);
        } else {
            v2_1 = ((AB.FZ0) p24);
            String v3_2 = ((AB.FZ0) p24).f;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((AB.FZ0) p24).f = (v3_2 - -2147483648);
            }
        }
        AB.SA v1_1 = v2_1.d;
        String v3_1 = AB.AH.a;
        AB.Gy0 v4_0 = v2_1.f;
        if (v4_0 == null) {
            AB.Nu0.d0(v1_1);
            v2_1.f = 1;
            AB.SA v1_2 = this.a;
            v1_2.getClass();
            AB.Gy0 v4_1 = new AB.hd;
            AB.hd v23_1 = v4_1;
            v4_1("GET", "/wefeed-mobile-bff/post/get", AB.Bz.d0(new AB.Rf1[] {new AB.Rf1("host", "moviebox.ph"), new AB.Rf1("postId", p23)})), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 131064);
            v1_1 = v1_2.s(v23_1, AB.Et1.Companion.serializer(), v2_1);
            if (v1_1 == v3_1) {
                return v3_1;
            }
        } else {
            if (v4_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                AB.Nu0.d0(v1_1);
            }
        }
        AB.SA v1_5 = ((AB.Ge) v1_1);
        if (!(v1_5 instanceof AB.Fe)) {
            if (!(v1_5 instanceof AB.Ee)) {
                throw new AB.SA(0);
            }
        } else {
            AB.SA v1_11 = AB.d11.l(((AB.Et1) ((AB.Fe) v1_5).a));
            if (v1_11 == null) {
                v1_5 = new AB.Ee(new AB.re("MovieBox post is missing a playable video"));
            } else {
                v1_5 = new AB.Fe(v1_11);
            }
        }
        return v1_5;
    }

    public final Object y(String p27, String p28, int p29, String p30, AB.GG p31)
    {
        AB.Jt1 v4_6;
        AB.re v1_0 = p28;
        String v3_0 = 0;
        if (!(p31 instanceof AB.GZ0)) {
            v4_6 = new AB.GZ0(this, p31);
        } else {
            v4_6 = ((AB.GZ0) p31);
            java.util.ArrayList v5_4 = ((AB.GZ0) p31).g;
            if ((v5_4 & -2147483648) == 0) {
            } else {
                ((AB.GZ0) p31).g = (v5_4 - -2147483648);
            }
        }
        AB.Ee v2_6 = v4_6.e;
        java.util.ArrayList v5_3 = AB.AH.a;
        AB.Bt1 v6_4 = v4_6.g;
        if (v6_4 == null) {
            AB.Nu0.d0(v2_6);
            v4_6.d = p28;
            v4_6.g = 1;
            AB.Ee v2_8 = this.a;
            v2_8.getClass();
            AB.Bt1 v6_5 = new AB.hd;
            v6_5("GET", "/wefeed-mobile-bff/post/list/immersive/v2", AB.Bz.d0(new AB.Rf1[] {new AB.Rf1("host", "moviebox.ph"), new AB.Rf1("postId", p27), new AB.Rf1("page", p28), new AB.Rf1("perPage", String.valueOf(p29)), new AB.Rf1("pageFrom", p30)})), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 131064);
            v2_6 = v2_8.s(v6_5, AB.Mt1.Companion.serializer(), v4_6);
            if (v2_6 == v5_3) {
                return v5_3;
            }
        } else {
            if (v6_4 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v1_0 = v4_6.d;
                AB.Nu0.d0(v2_6);
            }
        }
        AB.Ee v2_4 = ((AB.Ge) v2_6);
        if (!(v2_4 instanceof AB.Fe)) {
            if (!(v2_4 instanceof AB.Ee)) {
                throw new AB.SA(0);
            }
        } else {
            AB.Ee v2_12 = ((AB.Mt1) ((AB.Fe) v2_4).a);
            AB.uw0.I(v2_12, "response");
            AB.Jt1 v4_12 = ((Iterable) v2_12.a());
            java.util.ArrayList v5_1 = new java.util.ArrayList();
            AB.Jt1 v4_0 = v4_12.iterator();
            while (v4_0.hasNext()) {
                AB.Bt1 v6_3 = AB.d11.l(((AB.Et1) v4_0.next()));
                if (v6_3 != null) {
                    v5_1.add(v6_3);
                }
            }
            AB.Jt1 v4_1 = v2_12.b();
            if ((v4_1 != null) && (v4_1.a() == 1)) {
                v3_0 = 1;
            }
            AB.Ee v2_1;
            AB.Ee v2_0 = v2_12.b();
            if (v2_0 == null) {
                v2_1 = 0;
            } else {
                v2_1 = v2_0.b();
            }
            if (v2_1 == null) {
                v2_1 = "";
            }
            AB.Jt1 v4_5 = new AB.Jt1(v2_1, v5_1, v3_0);
            if ((!AB.uw0.A(v1_0, "1")) || (!((java.util.ArrayList) v4_5.a()).isEmpty())) {
                v2_4 = new AB.Fe(v4_5);
            } else {
                v2_4 = new AB.Ee(new AB.re("MovieBox post page is missing playable videos"));
            }
        }
        return v2_4;
    }

    public final Object z(int p34, String p35, int p36, String p37, AB.GG p38)
    {
        int v4_1;
        if (!(p38 instanceof AB.HZ0)) {
            v4_1 = new AB.HZ0(this, p38);
        } else {
            v4_1 = ((AB.HZ0) p38);
            String v5_10 = ((AB.HZ0) p38).g;
            if ((v5_10 & -2147483648) == 0) {
            } else {
                ((AB.HZ0) p38).g = (v5_10 - -2147483648);
            }
        }
        AB.t01 v1_2;
        AB.Fe v3_0 = v4_1.e;
        String v5_2 = AB.AH.a;
        String v6_1 = v4_1.g;
        if (v6_1 == null) {
            AB.Nu0.d0(v3_0);
            v4_1.d = this;
            v4_1.g = 1;
            AB.Fe v3_6 = this.a;
            v3_6.getClass();
            String v6_3 = AB.Bz.L();
            v6_3.add(new AB.Rf1("host", "moviebox.ph"));
            v6_3.add(new AB.Rf1("tabId", String.valueOf(p34)));
            if (!AB.r22.s0(p35)) {
                v6_3.add(new AB.Rf1("categoryType", p35));
            }
            v6_3.add(new AB.Rf1("page", String.valueOf(p36)));
            v6_3.add(new AB.Rf1("perPage", "10"));
            if (!AB.r22.s0(p37)) {
                v6_3.add(new AB.Rf1("rankingListId", p37));
            }
            AB.iD0 v18 = AB.Bz.E(v6_3);
            java.util.List v24 = AB.Bz.c0(new AB.Rf1("Cache-Control", "no-cache"));
            String v6_6 = AB.Bz.L();
            v6_6.add(new AB.Rf1("tabId", String.valueOf(p34)));
            if (!AB.r22.s0(p35)) {
                v6_6.add(new AB.Rf1("categoryType", p35));
            }
            v6_6.add(new AB.Rf1("page", String.valueOf(p36)));
            v6_6.add(new AB.Rf1("perPage", "10"));
            if (!AB.r22.s0(p37)) {
                v6_6.add(new AB.Rf1("rankingListId", p37));
            }
            AB.t01 v1_1 = new AB.hd;
            v1_1("GET", "/wefeed-mobile-bff/tab/ranking-list", v18, 0, AB.gd.c, 0, 0, AB.Bz.E(v6_6), v24, 0, 0, 0, 0, 0, 0, 0, 130280);
            v3_0 = v3_6.s(v1_1, AB.by1.Companion.serializer(), v4_1);
            if (v3_0 != v5_2) {
                v1_2 = this;
            } else {
                return v5_2;
            }
        } else {
            if (v6_1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v1_2 = v4_1.d;
                AB.Nu0.d0(v3_0);
            }
        }
        AB.Fe v3_1 = ((AB.Ge) v3_0);
        if (!(v3_1 instanceof AB.Fe)) {
            if (!(v3_1 instanceof AB.Ee)) {
                throw new AB.SA(0);
            }
        } else {
            AB.Fe v3_4 = ((AB.by1) ((AB.Fe) v3_1).a);
            AB.uw0.I(v3_4, "response");
            int v4_5 = ((Iterable) v3_4.a());
            java.util.ArrayList v12_1 = new java.util.ArrayList();
            int v4_6 = v4_5.iterator();
            while(true) {
                String v6_0 = 0;
                if (!v4_6.hasNext()) {
                    break;
                }
                String v5_8 = ((AB.Ox1) v4_6.next());
                AB.Vx1 v8_2 = v5_8.b();
                if (AB.r22.s0(v8_2)) {
                    v8_2 = 0;
                }
                if (v8_2 != null) {
                    v6_0 = new AB.Gx1(v5_8.a(), v8_2);
                }
                if (v6_0 != null) {
                    v12_1.add(v6_0);
                }
            }
            String v9_0 = v3_4.b();
            String v10_0 = v3_4.e();
            int v4_8 = ((Iterable) v3_4.d());
            java.util.ArrayList v13_1 = new java.util.ArrayList();
            int v4_9 = v4_8.iterator();
            while (v4_9.hasNext()) {
                String v5_6 = AB.d11.p(AB.d11.a, ((AB.Y22) v4_9.next()), 0, 30);
                if (v5_6 != null) {
                    v13_1.add(v5_6);
                }
            }
            int v14_0;
            AB.Vx1 v2_6 = v3_4.c();
            if ((v2_6 == null) || (v2_6.a() != 1)) {
                v14_0 = 0;
            } else {
                v14_0 = 1;
            }
            AB.Vx1 v2_8 = v3_4.c();
            if (v2_8 != null) {
                v6_0 = v2_8.b();
            }
            String v11_0;
            if (v6_0 != null) {
                v11_0 = v6_0;
            } else {
                v11_0 = "";
            }
            AB.Vx1 v2_10 = new AB.Vx1;
            v2_10(v9_0, v10_0, v11_0, v12_1, v13_1, v14_0);
            v3_1 = new AB.Fe(v2_10);
        }
        v1_2.d(v3_1, AB.IZ0.h);
        return v3_1;
    }
}
