// class: LAB/rZ0;
// dex: classes2.dex
// decompiled with androguard 4.1.4 DecompilerDAD

package AB;
public final class rZ0 extends AB.p42 implements AB.wk0 {
    public final synthetic int e;
    public int f;
    public final synthetic AB.t01 g;
    public final synthetic String h;

    public synthetic rZ0(AB.t01 p1, String p2, AB.DG p3, int p4)
    {
        this.e = p4;
        this.g = p1;
        this.h = p2;
        super(1, p3);
        return;
    }

    public final Object a(Object p5)
    {
        switch (this.e) {
            case 0:
                return new AB.rZ0(this.g, this.h, ((AB.DG) p5), 0).s(AB.Bg2.a);
            default:
                return new AB.rZ0(this.g, this.h, ((AB.DG) p5), 1).s(AB.Bg2.a);
        }
    }

    public final Object s(Object p37)
    {
        int v2_0 = 6;
        int v3_0 = 44;
        AB.U22 v4_1 = 0;
        int v5_11 = this.h;
        String v9_21 = this.g;
        String v11_0 = AB.AH.a;
        int v13 = 0;
        switch (this.e) {
            case 0:
                int v1_24;
                int v1_4 = this.f;
                if (v1_4 == 0) {
                    AB.Nu0.d0(p37);
                    int v1_7 = v9_21.a;
                    this.f = 1;
                    v1_7.getClass();
                    String v9_13 = new AB.hd;
                    v9_13("GET", "/wefeed-mobile-bff/subject-api/season-info", AB.Bz.d0(new AB.Rf1[] {new AB.Rf1("subjectId", v5_11), new AB.Rf1("host", "moviebox.ph")})), 0, AB.gd.c, 0, 0, AB.Bz.c0(new AB.Rf1("subjectId", v5_11)), 0, 0, 0, 0, 0, 0, 0, 0, 130792);
                    v1_24 = v1_7.s(v9_13, AB.YO1.Companion.serializer(), this);
                    if (v1_24 != v11_0) {
                        int v1_6 = ((AB.Ge) v1_24);
                        if (!(v1_6 instanceof AB.Fe)) {
                            if (!(v1_6 instanceof AB.Ee)) {
                                throw new AB.SA();
                            }
                        } else {
                            int v1_33 = ((AB.YO1) ((AB.Fe) v1_6).a);
                            AB.uw0.I(v1_33, "response");
                            int v5_33 = v1_33.c;
                            boolean v6_24 = ((Iterable) v5_33);
                            String v7_24 = new java.util.ArrayList();
                            boolean v6_25 = v6_24.iterator();
                            while (v6_25.hasNext()) {
                                AB.u02 v8_6 = ((AB.PO1) v6_25.next());
                                String v9_2 = ((Iterable) v8_6.e);
                                String v10_2 = new java.util.ArrayList();
                                String v9_3 = v9_2.iterator();
                                while (v9_3.hasNext()) {
                                    String v11_6 = v9_3.next();
                                    int v14_24 = ((AB.SO1) v11_6);
                                    if (v14_24.a > 0) {
                                        long v17_1;
                                        int v14_25 = v14_24.b;
                                        if (v14_25 == 0) {
                                            v17_1 = 0;
                                        } else {
                                            v17_1 = v14_25.longValue();
                                        }
                                        if (v17_1 > 0) {
                                            v10_2.add(v11_6);
                                        }
                                    }
                                }
                                String v9_5 = AB.nK0.A0(AB.Cz.E0(v10_2, 10));
                                if (v9_5 < 16) {
                                    v9_5 = 16;
                                }
                                String v11_5 = new java.util.LinkedHashMap(v9_5);
                                String v9_6 = v10_2.iterator();
                                while (v9_6.hasNext()) {
                                    String v10_20 = ((AB.SO1) v9_6.next());
                                    v11_5.put(Integer.valueOf(v10_20.a), v10_20.b);
                                }
                                String v9_7 = new char[1];
                                v9_7[0] = v3_0;
                                String v9_9 = ((Iterable) AB.r22.G0(v8_6.c, v9_7, 0, v2_0));
                                String v10_6 = new java.util.ArrayList();
                                String v9_10 = v9_9.iterator();
                                while (v9_10.hasNext()) {
                                    int v14_20 = AB.y22.d0(AB.r22.U0(((String) v9_10.next())).toString());
                                    if (v14_20 != 0) {
                                        v10_6.add(v14_20);
                                    }
                                }
                                String v10_7;
                                int v14_2 = v8_6.b;
                                if (v10_6.isEmpty()) {
                                    if (v14_2 <= 0) {
                                        v10_7 = AB.Q90.a;
                                    } else {
                                        int v2_3 = new AB.Ov0(1, v14_2, 1);
                                        v10_7 = new java.util.ArrayList(AB.Cz.E0(v2_3, 10));
                                        int v2_4 = v2_3.d();
                                        while (v2_4.c) {
                                            int v20_0 = v2_4.a();
                                            String v9_15 = new AB.Pa0;
                                            v9_15(v8_6.a, v20_0, AB.r22.y0(2, String.valueOf(v20_0)), 1, ((Long) v11_5.get(Integer.valueOf(v20_0))));
                                            v10_7.add(v9_15);
                                        }
                                    }
                                } else {
                                    String v9_16 = AB.Az.G1(v10_6);
                                    String v10_13 = AB.Az.j1(((Iterable) v9_16));
                                    if (v10_13 == null) {
                                        throw new IllegalArgumentException("explicitEpisodes is not empty");
                                    } else {
                                        int v14_9 = new AB.Ov0(1, Math.max(v14_2, ((Number) v10_13).intValue()), 1);
                                        v10_7 = new java.util.ArrayList(AB.Cz.E0(v14_9, 10));
                                        int v2_7 = v14_9.d();
                                        while (v2_7.c) {
                                            int v20_1 = v2_7.a();
                                            int v3_4 = new AB.Pa0;
                                            v3_4(v8_6.a, v20_1, AB.r22.y0(2, String.valueOf(v20_1)), v9_16.contains(Integer.valueOf(v20_1)), ((Long) v11_5.get(Integer.valueOf(v20_1))));
                                            v10_7.add(v3_4);
                                        }
                                    }
                                }
                                AB.Gz.I0(v7_24, ((Iterable) v10_7));
                                v2_0 = 6;
                                v3_0 = 44;
                            }
                            int v3_22 = (((java.util.Collection) v5_33).isEmpty() ^ 1);
                            boolean v6_4 = ((AB.PO1) AB.Az.a1(v5_33));
                            if (v6_4) {
                                String v9_22 = v6_4.b;
                                if ((v5_33.size() != 1) || ((v6_4.a != 0) || (v9_22 != null))) {
                                    if (v1_33.b != 1) {
                                        int v1_1 = ((Iterable) v5_33).iterator();
                                        while (v1_1.hasNext()) {
                                            int v5_2 = v1_1.next();
                                            boolean v6_1 = ((AB.PO1) v5_2);
                                            if ((v6_1.a > 0) && (v6_1.b > 0)) {
                                            }
                                            v6_4 = ((AB.PO1) v5_2);
                                        }
                                        v5_2 = 0;
                                    } else {
                                        if (v9_22 <= null) {
                                            v6_4 = 0;
                                        }
                                    }
                                    if (v6_4) {
                                        int v1_2 = v7_24.iterator();
                                        while (v1_2.hasNext()) {
                                            int v5_4 = v1_2.next();
                                            AB.u02 v8_3 = ((AB.Pa0) v5_4);
                                            if ((v8_3.a == v6_4.a) && (v8_3.d)) {
                                            }
                                            int v5_5 = ((AB.Pa0) v5_4);
                                            if (v5_5 != 0) {
                                                v4_1 = new AB.Ui1(v5_5.a, v5_5.b);
                                            }
                                        }
                                        v5_4 = 0;
                                    }
                                } else {
                                    v4_1 = new AB.Ui1(0, 0);
                                }
                            }
                            v1_6 = new AB.Fe(new AB.Qa0(v7_24, v3_22, v4_1));
                        }
                        v11_0 = v1_6;
                    }
                } else {
                    if (v1_4 != 1) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        AB.Nu0.d0(p37);
                        v1_24 = p37;
                    }
                }
                return v11_0;
            default:
                int v1_14;
                int v14_27 = this.f;
                if (v14_27 == 0) {
                    AB.Nu0.d0(p37);
                    this.f = 1;
                    String v9_17 = v9_21.a;
                    v9_17.getClass();
                    String v10_22 = new AB.hd;
                    v10_22("GET", "/wefeed-mobile-bff/subject-api/get", AB.Bz.d0(new AB.Rf1[] {new AB.Rf1("host", "moviebox.ph"), new AB.Rf1("subjectId", v5_11), new AB.Rf1("se", String.valueOf(0))})), 0, AB.gd.c, 0, 0, AB.Bz.d0(new AB.Rf1[] {new AB.Rf1("subjectId", v5_11), new AB.Rf1("se", String.valueOf(0))})), 0, 0, 0, 0, 0, 0, 0, 0, 130792);
                    v1_14 = v9_17.s(v10_22, AB.Y22.Companion.serializer(), this);
                    if (v1_14 != v11_0) {
                        int v1_17 = ((AB.Ge) v1_14);
                        if (!(v1_17 instanceof AB.Fe)) {
                            if (!(v1_17 instanceof AB.Ee)) {
                                throw new AB.SA();
                            }
                        } else {
                            int v1_22 = ((AB.Y22) ((AB.Fe) v1_17).a);
                            AB.uw0.I(v1_22, "subject");
                            int v15_7 = AB.d11.p(AB.d11.a, v1_22, 0, 30);
                            if (v15_7 != 0) {
                                int v5_15 = new AB.Qe0(new AB.Re0(AB.BR1.t0(new Integer[] {v1_22.k, v1_22.j, v1_22.l})), 0, AB.Xe1.v));
                                while (v5_15.hasNext()) {
                                    boolean v6_12 = v5_15.next();
                                    if (((Number) v6_12).intValue() > 0) {
                                    }
                                    long v17_4 = ((Integer) v6_12);
                                    int v5_16 = new char[1];
                                    v5_16[0] = 44;
                                    int v2_10 = ((Iterable) AB.r22.G0(v1_22.v, v5_16, 0, 6));
                                    int v3_7 = new java.util.ArrayList(AB.Cz.E0(v2_10, 10));
                                    int v2_11 = v2_10.iterator();
                                    while (v2_11.hasNext()) {
                                        v3_7.add(AB.r22.U0(((String) v2_11.next())).toString());
                                    }
                                    int v2_13 = new java.util.ArrayList();
                                    int v3_8 = v3_7.iterator();
                                    while (v3_8.hasNext()) {
                                        int v5_26 = v3_8.next();
                                        if (((String) v5_26).length() > 0) {
                                            v2_13.add(v5_26);
                                        }
                                        v11_0 = v1_17;
                                        return v11_0;
                                    }
                                    int v3_9 = v1_22.w;
                                    if (v3_9 != 0) {
                                        v13 = v3_9.intValue();
                                    }
                                    Long v23_6 = v13;
                                    int v25_2 = Math.max(v1_22.z, v1_22.A);
                                    int v3_12 = ((Iterable) v1_22.D);
                                    int v5_23 = new java.util.ArrayList();
                                    int v3_13 = v3_12.iterator();
                                    while (v3_13.hasNext()) {
                                        AB.u02 v8_16;
                                        boolean v6_18 = ((AB.wl) v3_13.next());
                                        if (AB.r22.s0(v6_18.a)) {
                                            v8_16 = 0;
                                        } else {
                                            String v7_21 = v6_18.b;
                                            if (!AB.r22.s0(v7_21)) {
                                                v8_16 = new AB.tl(v6_18.a, v7_21, v6_18.c, v6_18.d);
                                            }
                                        }
                                        if (v8_16 != null) {
                                            v5_23.add(v8_16);
                                        }
                                    }
                                    int v3_15 = ((Iterable) v1_22.E);
                                    boolean v6_15 = new java.util.ArrayList();
                                    int v3_16 = v3_15.iterator();
                                    while (v3_16.hasNext()) {
                                        AB.u02 v8_13;
                                        String v7_17 = ((AB.o02) v3_16.next());
                                        if ((!AB.r22.s0(v7_17.a)) && (!AB.r22.s0(v7_17.b))) {
                                            v8_13 = new AB.u02;
                                            v8_13(v7_17.a, v7_17.b, v7_17.c, v7_17.d, "", 0, AB.Q90.a, 0, "");
                                        } else {
                                            v8_13 = 0;
                                        }
                                        if (v8_13 != null) {
                                            v6_15.add(v8_13);
                                        }
                                    }
                                    v4_1 = new AB.U22;
                                    v4_1(v15_7, v1_22.i, v17_4, v1_22.n, v1_22.o, v1_22.u, v1_22.t, v2_13, v23_6, v1_22.x, v25_2, v5_23, v6_15);
                                }
                                v6_12 = 0;
                            }
                            if (v4_1 == null) {
                                v1_17 = new AB.Ee(new AB.re("MovieBox subject is missing required fields"));
                            } else {
                                v1_17 = new AB.Fe(v4_1);
                            }
                        }
                    }
                } else {
                    if (v14_27 != 1) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        AB.Nu0.d0(p37);
                        v1_14 = p37;
                    }
                }
                return v11_0;
        }
    }
}
