// class: LAB/vm1;
// dex: classes2.dex
// decompiled with androguard 4.1.4 DecompilerDAD

package AB;
public abstract class vm1 {
    public static AB.Ut0 a;

    public static final String A(String p15)
    {
        try {
            Object v3_7 = new AB.Is0();
            v3_7.g(0, p15);
            String v15_4 = v3_7.c();
        } catch (IllegalArgumentException) {
            v15_4 = 0;
        }
        if (v15_4 != null) {
            if (AB.uw0.A(v15_4.a, "https")) {
                Object v3_3 = v15_4.d;
                if ((AB.y22.S(v3_3, ".googlevideo.com", 0)) && ((v15_4.h == null) && ((v15_4.b.length() <= 0) && (v15_4.c.length() <= 0)))) {
                    String v5 = "/videoplayback/";
                    if (!AB.y22.a0(v15_4.b(), "/videoplayback/", 0)) {
                        if (!v3_3.equals("manifest.googlevideo.com")) {
                            return 0;
                        } else {
                            v5 = "/api/manifest/hls_playlist/";
                            if (!AB.y22.a0(v15_4.b(), "/api/manifest/hls_playlist/", 0)) {
                                return 0;
                            }
                        }
                    }
                    Object v3_11 = AB.r22.B0(v15_4.b(), v5);
                    boolean v4_21 = new char[1];
                    v4_21[0] = 47;
                    Object v3_12 = AB.r22.G0(v3_11, v4_21, 0, 6);
                    if ((v3_12.size() % 2) == 0) {
                        Object v3_14 = AB.Az.R0(((Iterable) v3_12), 2);
                        boolean v4_25 = new java.util.ArrayList(AB.Cz.E0(v3_14, 10));
                        boolean v7_4 = v3_14.iterator();
                        while (v7_4.hasNext()) {
                            v4_25.add(((String) ((java.util.List) v7_4.next()).get(0)));
                        }
                        if (AB.Az.T0(v4_25).size() == v3_14.size()) {
                            if (!v3_14.isEmpty()) {
                                boolean v4_29 = v3_14.iterator();
                                while (v4_29.hasNext()) {
                                    boolean v7_8 = ((java.util.List) v4_29.next());
                                    if ((AB.r22.s0(((CharSequence) v7_8.get(0)))) || (AB.r22.s0(((CharSequence) v7_8.get(1))))) {
                                        return 0;
                                    }
                                }
                            }
                            String v0_2 = new java.util.ArrayList(AB.Cz.E0(v3_14, 10));
                            boolean v4_1 = v3_14.iterator();
                            while (v4_1.hasNext()) {
                                v0_2.add(((String) ((java.util.List) v4_1.next()).get(0)));
                            }
                            if (v0_2.containsAll(((java.util.Collection) AB.Bz.d0(new String[] {"id", "itag", "sig", "lsig"}))))) {
                                String v0_5 = new java.util.ArrayList();
                                java.util.Iterator v2_0 = v3_14.iterator();
                                while (v2_0.hasNext()) {
                                    Object v3_4 = v2_0.next();
                                    boolean v4_8 = ((java.util.List) v3_4);
                                    if ((!AB.uw0.A(v4_8.get(0), "sig")) && (!AB.uw0.A(v4_8.get(0), "lsig"))) {
                                        v0_5.add(v3_4);
                                    }
                                }
                                java.util.ArrayList v9 = AB.Cz.F0(v0_5);
                                String v15_1 = v15_4.f();
                                v15_1.e(v5.concat(AB.Az.g1(v9, "/", 0, 0, 0, 62)));
                                return v15_1.c().i;
                            }
                        }
                    } else {
                        return 0;
                    }
                }
            }
            return 0;
        } else {
            return 0;
        }
    }

    public static String B(AB.wv2 p5)
    {
        StringBuilder v0_1 = new StringBuilder(p5.h());
        int v1_1 = 0;
        while (v1_1 < p5.h()) {
            char v2_0 = p5.b(v1_1);
            if (v2_0 == 34) {
                v0_1.append("\\\"");
            } else {
                if (v2_0 == 39) {
                    v0_1.append("\\\'");
                } else {
                    if (v2_0 == 92) {
                        v0_1.append("\\\\");
                    } else {
                        switch (v2_0) {
                            case 7:
                                v0_1.append("\\a");
                                break;
                            case 8:
                                v0_1.append("\\b");
                                break;
                            case 9:
                                v0_1.append("\\t");
                                break;
                            case 10:
                                v0_1.append("\\n");
                                break;
                            case 11:
                                v0_1.append("\\v");
                                break;
                            case 12:
                                v0_1.append("\\f");
                                break;
                            case 13:
                                v0_1.append("\\r");
                                break;
                            default:
                                if (v2_0 < 32) {
                                    v0_1.append(92);
                                    v0_1.append(((char) (((v2_0 >> 6) & 3) + 48)));
                                    v0_1.append(((char) (((v2_0 >> 3) & 7) + 48)));
                                    v0_1.append(((char) ((v2_0 & 7) + 48)));
                                } else {
                                    if (v2_0 > 126) {
                                    } else {
                                        v0_1.append(((char) v2_0));
                                    }
                                }
                        }
                    }
                }
            }
            v1_1++;
        }
        return v0_1.toString();
    }

    public static final void a(AB.pm1 p9, AB.xB p10, AB.DD p11, int p12)
    {
        Integer v0_2;
        AB.uw0.I(p9, "state");
        p11.e0(-1183827050);
        if ((p12 & 6) != 0) {
            v0_2 = p12;
        } else {
            Integer v0_1;
            if (!p11.f(p9)) {
                v0_1 = 2;
            } else {
                v0_1 = 4;
            }
            v0_2 = (v0_1 | p12);
        }
        if ((p12 & 48) == 0) {
            int v2_2;
            if (!p11.h(p10)) {
                v2_2 = 16;
            } else {
                v2_2 = 32;
            }
            v0_2 |= v2_2;
        }
        if (((v0_2 & 19) == 18) && (p11.E())) {
            p11.W();
        } else {
            int v2_5 = p9.a;
            AB.om1 v3_2 = ((AB.om1) v2_5.getValue());
            if (v3_2 != null) {
                int v2_12;
                AB.zk0 v5_0 = 1;
                if ((((AB.om1) v2_5.getValue()) != AB.om1.a) || (!((Boolean) p9.b.getValue()).booleanValue())) {
                    v2_12 = 0;
                } else {
                    v2_12 = 1;
                }
                Boolean v4_1 = Boolean.valueOf(v2_12);
                p11.c0(-20140730);
                int v7_1 = p11.f(v3_2);
                int v8_0 = p11.g(v2_12);
                if ((v0_2 & 14) != 4) {
                    v5_0 = 0;
                }
                Boolean v1_1 = ((v7_1 | v8_0) | v5_0);
                AB.zk0 v5_1 = p11.Q();
                if ((v1_1 != null) || (v5_1 == AB.uD.a)) {
                    v5_1 = new AB.sm1(v3_2, v2_12, p9, 0);
                    p11.n0(v5_1);
                }
                AB.zk0 v5_3 = ((AB.zk0) v5_1);
                p11.p(0);
                AB.rO.o(v3_2, v4_1, v5_3, p11);
                p10.m(v3_2, Boolean.valueOf(v2_12), p11, Integer.valueOf(((v0_2 << 3) & 896)));
            } else {
                AB.Ty1 v11_2 = p11.t();
                if (v11_2 != null) {
                    v11_2.d = new AB.rm1(p9, p10, p12, 0);
                }
                return;
            }
        }
        AB.Ty1 v11_1 = p11.t();
        if (v11_1 != null) {
            v11_1.d = new AB.rm1(p9, p10, p12, 1);
        }
        return;
    }

    public static final void b(float p23, long p24, AB.vk0 p26, AB.FX0 p27, AB.uT1 p28, AB.vk0 p29, AB.xB p30, AB.DD p31, int p32, int p33)
    {
        AB.CX0 v2_1;
        AB.uw0.I(p26, "onDismissRequest");
        p31.e0(-36440586);
        if ((p32 & 6) != 0) {
            v2_1 = p32;
        } else {
            AB.CX0 v2_4;
            if (!p31.c(p23)) {
                v2_4 = 2;
            } else {
                v2_4 = 4;
            }
            v2_1 = (v2_4 | p32);
        }
        if ((p32 & 48) == 0) {
            AB.fJ1 v3_5;
            if (!p31.e(p24)) {
                v3_5 = 16;
            } else {
                v3_5 = 32;
            }
            v2_1 |= v3_5;
        }
        if ((p32 & 384) == 0) {
            AB.fJ1 v3_8;
            if (!p31.h(p26)) {
                v3_8 = 128;
            } else {
                v3_8 = 256;
            }
            v2_1 |= v3_8;
        }
        AB.fJ1 v3_2;
        AB.CX0 v2_0 = (v2_1 | 3072);
        if ((p32 & 24576) != 0) {
            v3_2 = p28;
        } else {
            long v9_8;
            if ((p33 & 16) != 0) {
                v3_2 = p28;
                v9_8 = 8192;
            } else {
                v3_2 = p28;
                if (!p31.f(p28)) {
                } else {
                    v9_8 = 16384;
                }
            }
            v2_0 |= v9_8;
        }
        int v10_10;
        long v9_9 = (p33 & 32);
        if (v9_9 == 0) {
            if ((196608 & p32) != 0) {
                v10_10 = p29;
            } else {
                AB.vk0 v11_8;
                v10_10 = p29;
                if (!p31.h(p29)) {
                    v11_8 = 65536;
                } else {
                    v11_8 = 131072;
                }
                v2_0 |= v11_8;
            }
        } else {
            v2_0 |= 196608;
        }
        if ((1572864 & p32) == 0) {
            AB.vk0 v11_12;
            if (!p31.h(p30)) {
                v11_12 = 524288;
            } else {
                v11_12 = 1048576;
            }
            v2_0 |= v11_12;
        }
        if (((599187 & v2_0) == 599186) && (p31.E())) {
            p31.W();
            AB.CX0 v5_7 = p27;
            AB.fJ1 v6_11 = v3_2;
            AB.vk0 v7_14 = v10_10;
        } else {
            long v9_0;
            long v15_1;
            AB.CX0 v2_2;
            p31.Y();
            AB.CX0 v12_3 = AB.uD.a;
            AB.FX0 v13_1 = AB.CX0.a;
            if (((p32 & 1) != 0) && (!p31.B())) {
                p31.W();
                if ((p33 & 16) != 0) {
                    v2_0 &= -57345;
                }
                v9_0 = v2_0;
                v15_1 = v10_10;
                v2_2 = p27;
            } else {
                if ((p33 & 16) != 0) {
                    v3_2 = AB.gJ1.c(((float) 8), ((float) 8), 0, 0, 12);
                    v2_0 &= -57345;
                }
                if (v9_9 == 0) {
                    v9_0 = v2_0;
                    v15_1 = v10_10;
                } else {
                    p31.c0(331660281);
                    long v9_2 = p31.Q();
                    if (v9_2 == v12_3) {
                        v9_2 = new AB.MT0(21);
                        p31.n0(v9_2);
                    }
                    long v9_4 = ((AB.vk0) v9_2);
                    p31.p(0);
                    v15_1 = v9_4;
                    v9_0 = v2_0;
                }
                v2_2 = v13_1;
            }
            p31.q();
            p31.c0(331663962);
            int v10_3 = p31.Q();
            if (v10_3 == v12_3) {
                v10_3 = AB.KJ0.a(1065353216);
                p31.n0(v10_3);
            }
            int v10_5 = ((AB.Jb) v10_3);
            p31.p(0);
            AB.vk0 v11_2 = p31.Q();
            if (v11_2 == v12_3) {
                v11_2 = AB.rO.W(p31);
                p31.n0(v11_2);
            }
            AB.vk0 v11_3 = ((AB.zH) v11_2);
            AB.fJ1 v14_3 = ((AB.kU) p31.j(AB.eE.h)).o0(p23);
            AB.CX0 v5_0 = AB.Lv0.o0(p26, p31);
            AB.fJ1 v6_0 = AB.Lv0.o0(v15_1, p31);
            p31.c0(331675314);
            long v4_2 = p31.Q();
            if (v4_2 == v12_3) {
                v4_2 = AB.km1.j(Boolean.FALSE, AB.if1.r);
                p31.n0(v4_2);
            }
            int v19_1 = ((AB.i41) v4_2);
            p31.p(0);
            p31.c0(331677796);
            long v4_6 = p31.h(v10_5);
            AB.vk0 v7_1 = p31.Q();
            if ((v4_6 != 0) || (v7_1 == v12_3)) {
                v7_1 = new AB.tm1(v10_5, 0);
                p31.n0(v7_1);
            }
            AB.vk0 v7_3 = ((AB.zk0) v7_1);
            p31.p(0);
            AB.rO.n(p31, v7_3, v10_5);
            p31.c0(331684275);
            long v4_13 = (((p31.f(v6_0) | p31.h(v11_3)) | p31.h(v10_5)) | p31.f(v5_0));
            AB.vk0 v7_7 = p31.Q();
            if ((v4_13 != 0) || (v7_7 == v12_3)) {
                v7_7 = new AB.NK0;
                v7_7(v11_3, v19_1, v6_0, v10_5, v5_0);
                p31.n0(v7_7);
            }
            AB.vk0 v11_5 = ((AB.vk0) v7_7);
            p31.p(0);
            long v4_15 = androidx.compose.foundation.layout.c.f(v13_1, p23);
            p31.c0(331704128);
            AB.CX0 v5_4 = (p31.d(v14_3) | p31.h(v10_5));
            AB.fJ1 v6_2 = p31.Q();
            if ((v5_4 != null) || (v6_2 == v12_3)) {
                v6_2 = new AB.di(v14_3, v10_5, 1);
                p31.n0(v6_2);
            }
            AB.fJ1 v6_4 = ((AB.wk0) v6_2);
            p31.p(0);
            AB.fJ1 v6_7 = (v9_0 >> 3);
            AB.fJ1 v6_10 = v15_1;
            AB.hI.g(p24, v11_5, v2_2, androidx.compose.ui.graphics.a.a(v4_15, v6_4), v3_2, AB.Iz.f, AB.rO.q0(-1051551723, new AB.D30(p30, v11_5, 1), p31), p31, (((v6_7 & 896) | ((v6_7 & 14) | 1769472)) | (57344 & v9_0)), 0);
            v5_7 = v2_2;
            v7_14 = v6_10;
            v6_11 = v3_2;
        }
        AB.vk0 v11_6 = p31.t();
        if (v11_6 != null) {
            AB.CX0 v12_1 = new AB.qm1;
            v12_1(p23, p24, p26, v5_7, v6_11, v7_14, p30, p32, p33);
            v11_6.d = v12_1;
        }
        return;
    }

    public static final void c(AB.vp1 p44, String p45, AB.vk0 p46, AB.wk0 p47, AB.vk0 p48, AB.DD p49, int p50)
    {
        int v2_1;
        AB.uw0.I(p44, "uiModel");
        AB.uw0.I(p45, "playerOwnerIdentifier");
        p49.e0(-1341990629);
        AB.FX0 v3_1 = 2;
        if ((p50 & 6) != 0) {
            v2_1 = p50;
        } else {
            int v2_3;
            if (!p49.f(p44)) {
                v2_3 = 2;
            } else {
                v2_3 = 4;
            }
            v2_1 = (v2_3 | p50);
        }
        if ((p50 & 48) == 0) {
            int v4_4;
            if (!p49.f(p45)) {
                v4_4 = 16;
            } else {
                v4_4 = 32;
            }
            v2_1 |= v4_4;
        }
        if ((p50 & 384) == 0) {
            int v5_8;
            if (!p49.h(p46)) {
                v5_8 = 128;
            } else {
                v5_8 = 256;
            }
            v2_1 |= v5_8;
        }
        if ((p50 & 3072) == 0) {
            int v5_11;
            if (!p49.h(p47)) {
                v5_11 = 1024;
            } else {
                v5_11 = 2048;
            }
            v2_1 |= v5_11;
        }
        if ((p50 & 24576) == 0) {
            int v5_14;
            if (!p49.h(p48)) {
                v5_14 = 8192;
            } else {
                v5_14 = 16384;
            }
            v2_1 |= v5_14;
        }
        if (((v2_1 & 9363) == 9362) && (p49.E())) {
            p49.W();
        } else {
            int v6_22 = p44.e;
            int v5_19 = ((AB.up1) AB.Az.b1(p44.f, v6_22));
            int v6_23 = ((Iterable) v6_22);
            int v7_7 = new java.util.ArrayList(AB.Cz.E0(v6_23, 10));
            int v6_24 = v6_23.iterator();
            int v8_16 = 0;
            while(true) {
                long v16_0 = 0;
                if (!v6_24.hasNext()) {
                    break;
                }
                int v9_7 = v6_24.next();
                int v17_3 = (v8_16 + 1);
                if (v8_16 < 0) {
                    AB.Bz.y0();
                    throw 0;
                } else {
                    int v24_3;
                    int v9_8 = ((AB.up1) v9_7);
                    String vtmp21 = AB.Qz.B("EP", AB.r22.y0(v3_1, String.valueOf(v17_3)));
                    int v8_14 = v9_8.e;
                    if (AB.r22.s0(v8_14)) {
                        v24_3 = 0;
                    } else {
                        v24_3 = v8_14;
                    }
                    int v8_15 = new AB.NV1;
                    v8_15(vtmp21, v9_8.b, v9_8.c, v9_8.d, v24_3, 131040);
                    v7_7.add(v8_15);
                    v8_16 = v17_3;
                    v3_1 = 2;
                }
            }
            long v15_4 = AB.CX0.a;
            AB.FX0 v3_31 = AB.ls.d(AB.m6.c, 0);
            int v6_25 = Long.hashCode(p49.T);
            int v8_20 = p49.l();
            int v9_11 = AB.Bz.j0(p49, v15_4);
            AB.rD.r2.getClass();
            AB.CX0 v27_3 = v15_4;
            long v15_5 = AB.qD.b;
            p49.g0();
            if (!p49.S) {
                p49.q0();
            } else {
                p49.k(v15_5);
            }
            int v31_0;
            int v10_0 = AB.qD.f;
            AB.Nu0.U(p49, v10_0, v3_31);
            AB.FX0 v3_0 = AB.qD.e;
            AB.Nu0.U(p49, v3_0, v8_20);
            int v8_0 = AB.qD.g;
            if (p49.S) {
                v31_0 = v3_0;
                AB.Qz.w(v6_25, p49, v6_25, v8_0);
            } else {
                v31_0 = v3_0;
                if (!AB.uw0.A(p49.Q(), Integer.valueOf(v6_25))) {
                }
            }
            AB.FX0 v3_3;
            AB.DD v0_4 = AB.qD.d;
            AB.Nu0.U(p49, v0_4, v9_11);
            AB.SV1 v36 = new AB.SV1;
            if (v5_19 == 0) {
                v3_3 = 0;
            } else {
                v3_3 = v5_19.b;
            }
            int v19_0;
            if (v3_3 != null) {
                v19_0 = v3_3;
            } else {
                v19_0 = "";
            }
            AB.FX0 v3_4;
            if (v5_19 == 0) {
                v3_4 = 0;
            } else {
                v3_4 = v5_19.c;
            }
            int v20_0;
            if (v3_4 != null) {
                v20_0 = v3_4;
            } else {
                v20_0 = "";
            }
            int v21_0;
            if (v5_19 == 0) {
                v21_0 = 0;
            } else {
                v21_0 = v5_19.d;
            }
            AB.FX0 v3_7 = ((AB.NV1) AB.Az.i1(v7_7));
            if (v3_7 != null) {
                v16_0 = v3_7.a;
            }
            AB.DD v23_0;
            if (v16_0 != 0) {
                v23_0 = v16_0;
            } else {
                v23_0 = "";
            }
            int v2_13;
            AB.DD v0_7;
            v36(p44.a, p44.c, v19_0, v20_0, v21_0, p44.f, v23_0, v7_7, 15531132);
            int v37 = ((v2_1 >> 12) & 14);
            AB.qD v38 = v8_0;
            AB.Vb v40 = v10_0;
            String v42 = v15_5;
            AB.CX0 v41 = v27_3;
            Integer v43 = v31_0;
            AB.on1.d(p46, 0, v36, 0, 0, 0, 0, 0, 0, p47, p48, 0, 0, 0, p48, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, p45, p49, (((v2_1 >> 6) & 14) | ((v2_1 << 18) & 1879048192)), (v37 | (57344 & v2_1)), (((v2_1 << 21) & 234881024) | 14376960), 16759290);
            p49.c0(866586135);
            int v2_9 = p44.d;
            if (v2_9 != 0) {
                long v15_1 = v41;
                AB.FX0 v3_22 = androidx.compose.foundation.layout.a.l(androidx.compose.foundation.a.b(androidx.compose.foundation.layout.a.l(androidx.compose.foundation.layout.b.a.b(v15_1, AB.m6.j), ((float) 24)), AB.Iz.b(AB.Iz.b, 1061662228), AB.gJ1.b(((float) 12))), ((float) 16));
                int v6_12 = AB.Zz.a(AB.Ii.c, AB.m6.p, p49, 48);
                int v7_3 = Long.hashCode(p49.T);
                int v8_7 = p49.l();
                AB.FX0 v3_23 = AB.Bz.j0(p49, v3_22);
                p49.g0();
                if (!p49.S) {
                    p49.q0();
                } else {
                    p49.k(v42);
                }
                AB.Nu0.U(p49, v40, v6_12);
                AB.Nu0.U(p49, v43, v8_7);
                if ((p49.S) || (!AB.uw0.A(p49.Q(), Integer.valueOf(v7_3)))) {
                    AB.Qz.w(v7_3, p49, v7_3, v38);
                }
                AB.Nu0.U(p49, v0_4, v3_23);
                AB.DD v0_5 = v15_1;
                AB.rf2.e(v2_9, 0, AB.Iz.c, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, p49, 384, 0, 131066);
                AB.up2.a(p48, androidx.compose.foundation.layout.a.p(v0_5, 0, ((float) 8), 0, 0, 13), 0, 0, 0, 0, 0, 0, 0, AB.HC.a, p49, (v37 | 805306416), 508);
                v0_7 = p49;
                v2_13 = 1;
                p49.p(1);
            } else {
                v0_7 = p49;
                v2_13 = 1;
            }
            v0_7.p(0);
            v0_7.p(v2_13);
        }
        int v7_5 = p49.t();
        if (v7_5 != 0) {
            int v8_11 = new AB.sr;
            v8_11(p44, p45, p46, p47, p48, p50);
            v7_5.d = v8_11;
        }
        return;
    }

    public static final void d(AB.Y62 p37, AB.wk0 p38, AB.vk0 p39, AB.FX0 p40, AB.DD p41, int p42)
    {
        AB.Bg2 v0_7;
        AB.uw0.I(p37, "value");
        AB.uw0.I(p38, "onValueChange");
        AB.uw0.I(p39, "onDone");
        p41.e0(-1392189708);
        if ((p42 & 6) != 0) {
            v0_7 = p42;
        } else {
            AB.Bg2 v0_13;
            if (!p41.f(p37)) {
                v0_13 = 2;
            } else {
                v0_13 = 4;
            }
            v0_7 = (v0_13 | p42);
        }
        if ((p42 & 48) == 0) {
            AB.WY1 v3_5;
            if (!p41.h(p38)) {
                v3_5 = 16;
            } else {
                v3_5 = 32;
            }
            v0_7 |= v3_5;
        }
        if ((p42 & 384) == 0) {
            AB.WY1 v3_8;
            if (!p41.h(p39)) {
                v3_8 = 128;
            } else {
                v3_8 = 256;
            }
            v0_7 |= v3_8;
        }
        if ((p42 & 3072) == 0) {
            AB.WY1 v3_11;
            if (!p41.f(p40)) {
                v3_11 = 1024;
            } else {
                v3_11 = 2048;
            }
            v0_7 |= v3_11;
        }
        if (((v0_7 & 1171) == 1170) && (p41.E())) {
            p41.W();
        } else {
            p41.c0(-2062371199);
            AB.WY1 v3_15 = p41.Q();
            int v11_1 = AB.uD.a;
            if (v3_15 == v11_1) {
                v3_15 = new AB.Jh0();
                p41.n0(v3_15);
            }
            AB.zk0 v4_0;
            int v10_2 = ((AB.Jh0) v3_15);
            p41.p(0);
            int v8_4 = ((AB.WY1) p41.j(AB.eE.p));
            AB.M72 v33 = new AB.M72;
            v33(AB.Iz.c, AB.Uu0.A(18), AB.Ai0.f, 0, "tnum", 0, 0, 3, 0, 0, 0, 0, 16744376);
            AB.WY1 v3_21 = new AB.aZ1(AB.u11.o);
            AB.DD v16_2 = v8_4;
            int v13_0 = new AB.Uy0(0, 9, 7, 115);
            p41.c0(-2062350000);
            if ((v0_7 & 896) != 256) {
                v4_0 = 0;
            } else {
                v4_0 = 1;
            }
            int v9_2 = p41.Q();
            if ((v4_0 != null) || (v9_2 == v11_1)) {
                v9_2 = new AB.NU(p39, 8);
                p41.n0(v9_2);
            }
            int v9_4 = ((AB.wk0) v9_2);
            p41.p(0);
            AB.zk0 v4_4 = new AB.Sy0(v9_4, 0, 0, 62);
            int v9_6 = androidx.compose.ui.platform.a.a(androidx.compose.ui.focus.a.a(p40, v10_2), "subtitle_timing_input");
            p41.c0(-2062339207);
            int v12_3 = p41.Q();
            if (v12_3 == v11_1) {
                v12_3 = new AB.is1(4);
                p41.n0(v12_3);
            }
            int v12_5 = ((AB.wk0) v12_3);
            p41.p(0);
            AB.WY1 v34 = v16_2;
            AB.Jh0 v35 = v10_2;
            AB.Eu v36 = v11_1;
            AB.Ap.a(p37, p38, AB.YQ1.b(v9_6, 0, v12_5), 0, 0, v33, v13_0, v4_4, 1, 0, 0, 0, 0, 0, v3_21, AB.PC.a, p41, (((v0_7 & 14) | 102236160) | (v0_7 & 112)), 221184);
            p41.c0(-2062336428);
            AB.WY1 v3_1 = v34;
            int v1_2 = p41.f(v3_1);
            AB.zk0 v4_6 = p41.Q();
            if ((v1_2 != 0) || (v4_6 == v36)) {
                v4_6 = new AB.us1(v35, v3_1, 0);
                p41.n0(v4_6);
            }
            AB.zk0 v4_8 = ((AB.zk0) v4_6);
            p41.p(0);
            AB.rO.n(p41, v4_8, AB.Bg2.a);
        }
        AB.Sy0 v7_2 = p41.t();
        if (v7_2 != null) {
            int v8_1 = new AB.x00;
            v8_1(p37, p38, p39, p40, p42, 13);
            v7_2.d = v8_1;
        }
        return;
    }

    public static final void e(int p29, AB.DD p30)
    {
        p30.e0(-140910951);
        if ((p29 == 0) && (p30.E())) {
            p30.W();
        } else {
            AB.rf2.e("Playback Sources", 0, AB.u11.l, AB.SG1.a, 0, AB.Ai0.h, 0, 0, 0, 0, AB.Uu0.A(19), 0, 0, 0, 0, 0, 0, p30, 200070, 6, 130002);
        }
        AB.Ty1 v1_2 = p30.t();
        if (v1_2 != null) {
            v1_2.d = new AB.X72(p29, 0);
        }
        return;
    }

    public static final void f(AB.mG0 p16, AB.wk0 p17, AB.wk0 p18, AB.FX0 p19, AB.DD p20, int p21)
    {
        int v0_9;
        AB.uw0.I(p16, "scanner");
        AB.uw0.I(p17, "onCodeScanned");
        AB.uw0.I(p18, "onCameraFailure");
        p20.e0(1975693009);
        if ((p21 & 6) != 0) {
            v0_9 = p21;
        } else {
            int v0_17;
            if ((p21 & 8) != 0) {
                v0_17 = p20.h(p16);
            } else {
                v0_17 = p20.f(p16);
            }
            int v0_20;
            if (v0_17 == 0) {
                v0_20 = 2;
            } else {
                v0_20 = 4;
            }
            v0_9 = (v0_20 | p21);
        }
        if ((p21 & 48) == 0) {
            int v2_13;
            if (!p20.h(p17)) {
                v2_13 = 16;
            } else {
                v2_13 = 32;
            }
            v0_9 |= v2_13;
        }
        if ((p21 & 384) == 0) {
            int v2_16;
            if (!p20.h(p18)) {
                v2_16 = 128;
            } else {
                v2_16 = 256;
            }
            v0_9 |= v2_16;
        }
        if ((p21 & 3072) == 0) {
            int v2_19;
            if (!p20.f(p19)) {
                v2_19 = 1024;
            } else {
                v2_19 = 2048;
            }
            v0_9 |= v2_19;
        }
        if (((v0_9 & 1171) == 1170) && (p20.E())) {
            p20.W();
        } else {
            int v2_24 = ((android.content.Context) p20.j(androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.b));
            p20.c0(1424442607);
            int v5_8 = p20.Q();
            AB.Eu v13 = AB.uD.a;
            if (v5_8 == v13) {
                v5_8 = AB.km1.j(Float.valueOf(1058013184), AB.if1.r);
                p20.n0(v5_8);
            }
            AB.i41 v14_1 = ((AB.i41) v5_8);
            p20.p(0);
            p20.c0(1424445152);
            int v5_12 = p20.f(v2_24);
            AB.i41 v6_3 = p20.Q();
            if ((v5_12 != 0) || (v6_3 == v13)) {
                v6_3 = new android.view.TextureView(v2_24);
                p20.n0(v6_3);
            }
            AB.FX0 v1_2;
            AB.i41 v6_5 = ((android.view.TextureView) v6_3);
            p20.p(0);
            p20.c0(1424448333);
            int v5_14 = p20.h(v2_24);
            if (((v0_9 & 14) != 4) && (((v0_9 & 8) == 0) || (!p20.h(p16)))) {
                v1_2 = 0;
            } else {
                v1_2 = 1;
            }
            AB.DD v3_0;
            if ((v0_9 & 112) != 32) {
                v3_0 = 0;
            } else {
                v3_0 = 1;
            }
            int v0_2;
            if ((v0_9 & 896) != 256) {
                v0_2 = 0;
            } else {
                v0_2 = 1;
            }
            AB.i41 v8_1;
            int v0_4 = ((v0_2 | ((v1_2 | v5_14) | v3_0)) | p20.h(v6_5));
            AB.FX0 v1_6 = p20.Q();
            if ((v0_4 == 0) && (v1_6 != v13)) {
                v8_1 = v6_5;
            } else {
                AB.F30 v15_0 = new AB.F30;
                v8_1 = v6_5;
                v15_0(v2_24, p16, p17, p18, v6_5, v14_1);
                p20.n0(v15_0);
                v1_6 = v15_0;
            }
            AB.FX0 v1_9 = ((AB.wk0) v1_6);
            p20.p(0);
            AB.rO.j(v8_1, p16, v1_9, p20);
            AB.FX0 v1_10 = AB.rO.Q(p19);
            int v2_2 = AB.ls.d(AB.m6.g, 0);
            int v0_8 = Long.hashCode(p20.T);
            AB.DD v3_4 = p20.l();
            AB.FX0 v1_11 = AB.Bz.j0(p20, v1_10);
            AB.rD.r2.getClass();
            p20.g0();
            if (!p20.S) {
                p20.q0();
            } else {
                p20.k(AB.qD.b);
            }
            AB.Nu0.U(p20, AB.qD.f, v2_2);
            AB.Nu0.U(p20, AB.qD.e, v3_4);
            if ((p20.S) || (!AB.uw0.A(p20.Q(), Integer.valueOf(v0_8)))) {
                AB.Qz.w(v0_8, p20, v0_8, AB.qD.g);
            }
            AB.Nu0.U(p20, AB.qD.d, v1_11);
            p20.c0(-1290120124);
            int v0_13 = p20.h(v8_1);
            AB.FX0 v1_12 = p20.Q();
            if ((v0_13 != 0) || (v1_12 == v13)) {
                v1_12 = new AB.pb1(20, v8_1);
                p20.n0(v1_12);
            }
            int v0_16 = ((AB.wk0) v1_12);
            p20.p(0);
            androidx.compose.ui.viewinterop.a.a(v0_16, androidx.compose.foundation.layout.a.d(androidx.compose.foundation.layout.c.d(AB.CX0.a, 1065353216), ((Number) v14_1.getValue()).floatValue()), 0, p20, 0, 4);
            p20.p(1);
        }
        AB.i41 v8_2 = p20.t();
        if (v8_2 != null) {
            AB.x00 v10_0 = new AB.x00;
            v10_0(p16, p17, p18, p19, p21, 19);
            v8_2.d = v10_0;
        }
        return;
    }

    public static final String g(String p3)
    {
        String v3_4 = AB.r22.U0(p3).toString();
        java.util.Locale v0_2 = new char[1];
        v0_2[0] = 46;
        return AB.Qz.s(java.util.Locale.US, "US", AB.r22.W0(v3_4, v0_2), java.util.Locale.US, "toLowerCase(...)");
    }

    public static java.util.List h(AB.Bc1 p8, int[] p9, int p10, int p11, java.util.List p12)
    {
        int v6 = AB.Xi.Y0(p9);
        float v3_0 = p9[2];
        java.util.ArrayList v11_2 = ((int) (((float) ((p11 - p9[4]) - p9[3])) - (((float) v3_0) / 1073741824)));
        float v10_1 = AB.vm1.j(p8, v11_2, p10, v3_0, v6, 1);
        if (v10_1 != 0) {
            float v10_2 = v10_1.floatValue();
            AB.kx1 v8_1 = AB.vm1.j(p8, ((int) v10_2), v11_2, p9[2], v6, 0);
            if (v8_1 != null) {
                AB.kx1 v8_2 = v8_1.floatValue();
                float v9_2 = (((float) v6) / 1088421888);
                java.util.ArrayList v11_5 = AB.Az.D1(((java.util.Collection) p12));
                AB.kx1 v12_2 = v11_5.iterator();
                int v0_6 = 0;
                while (v12_2.hasNext()) {
                    float v1_5 = ((AB.kx1) v12_2.next());
                    float v3_2 = v1_5.c;
                    if ((Math.abs((v1_5.a - v8_2)) > v3_2) || ((Math.abs((v1_5.b - v10_2)) > v3_2) || (Math.abs((v3_2 - v9_2)) > Math.max(1065353216, v3_2)))) {
                        v0_6++;
                    }
                    if (v0_6 < 0) {
                        v11_5.add(new AB.kx1(v8_2, v10_2, v9_2, 1));
                    } else {
                        v11_5.set(v0_6, ((AB.kx1) v11_5.get(v0_6)).a(v8_2, v10_2, v9_2));
                    }
                    return v11_5;
                }
                v0_6 = -1;
            }
        }
        return p12;
    }

    public static boolean i(java.util.ArrayList p0, AB.nO0 p1)
    {
        if ((p1 == null) || (!p0.contains(p1))) {
            int v0_2 = 0;
        } else {
            v0_2 = 1;
        }
        return v0_2;
    }

    public static Float j(AB.Bc1 p9, int p10, int p11, int p12, int p13, boolean p14)
    {
        int v2;
        int v0_0 = p9.a;
        Float v1_0 = p9.b;
        if (!p14) {
            v2 = v0_0;
        } else {
            v2 = v1_0;
        }
        if (!p14) {
            v0_0 = v1_0;
        }
        Float v1_1 = 0;
        if ((p10 >= 0) && ((p10 < v0_0) && ((p11 >= 0) && (p11 < v2)))) {
            int[] v3 = new int[5];
            int v4_0 = p11;
            while ((v4_0 >= 0) && (AB.vm1.k(p14, p9, p10, v4_0))) {
                v3[2] = (v3[2] + 1);
                v4_0--;
            }
            if (v4_0 < 0) {
                return 0;
            }
            while ((v4_0 >= 0) && (!AB.vm1.k(p14, p9, p10, v4_0))) {
                int v7_5 = v3[1];
                if (v7_5 > p12) {
                    break;
                }
                v3[1] = (v7_5 + 1);
                v4_0--;
            }
            if ((v4_0 < 0) || (v3[1] > p12)) {
                return v1_1;
            }
            while ((v4_0 >= 0) && (AB.vm1.k(p14, p9, p10, v4_0))) {
                int v8_2 = v3[0];
                if (v8_2 > p12) {
                    break;
                }
                v3[0] = (v8_2 + 1);
                v4_0--;
            }
            if (v3[0] <= p12) {
                int v11_1 = (p11 + 1);
                while ((v11_1 < v2) && (AB.vm1.k(p14, p9, p10, v11_1))) {
                    v3[2] = (v3[2] + 1);
                    v11_1++;
                }
                if (v11_1 >= v2) {
                    return 0;
                }
                while ((v11_1 < v2) && (!AB.vm1.k(p14, p9, p10, v11_1))) {
                    int v6_2 = v3[3];
                    if (v6_2 >= p12) {
                        break;
                    }
                    v3[3] = (v6_2 + 1);
                    v11_1++;
                }
                if ((v11_1 >= v2) || (v3[3] >= p12)) {
                    return v1_1;
                }
                while ((v11_1 < v2) && (AB.vm1.k(p14, p9, p10, v11_1))) {
                    int v7_9 = v3[4];
                    if (v7_9 >= p12) {
                        break;
                    }
                    v3[4] = (v7_9 + 1);
                    v11_1++;
                }
                if (v3[4] < p12) {
                    if ((Math.abs((AB.Xi.Y0(v3) - p13)) * 5) < (p13 * 2)) {
                        if (AB.vm1.p(v3)) {
                            v1_1 = Float.valueOf((((float) ((v11_1 - v3[4]) - v3[3])) - (((float) v3[2]) / 1073741824)));
                        }
                    } else {
                        return 0;
                    }
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        }
        return v1_1;
    }

    public static final boolean k(boolean p0, AB.Bc1 p1, int p2, int p3)
    {
        boolean v0_1;
        if (!p0) {
            v0_1 = p1.b(p3, p2);
        } else {
            v0_1 = p1.b(p2, p3);
        }
        return v0_1;
    }

    public static AB.Tk l(android.content.res.TypedArray p3, org.xmlpull.v1.XmlPullParser p4, android.content.res.Resources$Theme p5, String p6, int p7)
    {
        if (AB.vm1.o(p4, p6)) {
            AB.Tk v4_6 = new android.util.TypedValue();
            p3.getValue(p7, v4_6);
            int v1 = v4_6.type;
            if ((v1 < 28) || (v1 > 31)) {
                try {
                    int v3_2 = AB.Tk.d(p3.getResources(), p3.getResourceId(p7, 0), p5);
                } catch (Exception) {
                    v3_2 = 0;
                }
                if (v3_2 != 0) {
                    return v3_2;
                }
            } else {
                return new AB.Tk(0, 0, v4_6.data);
            }
        }
        return new AB.Tk(0, 0, 0);
    }

    public static float m(android.content.res.TypedArray p0, org.xmlpull.v1.XmlPullParser p1, String p2, int p3, float p4)
    {
        if (AB.vm1.o(p1, p2)) {
            return p0.getFloat(p3, p4);
        } else {
            return p4;
        }
    }

    public static int n(android.content.res.TypedArray p0, org.xmlpull.v1.XmlPullParser p1, String p2, int p3, int p4)
    {
        if (AB.vm1.o(p1, p2)) {
            return p0.getInt(p3, p4);
        } else {
            return p4;
        }
    }

    public static boolean o(org.xmlpull.v1.XmlPullParser p1, String p2)
    {
        int v1_2;
        if (p1.getAttributeValue("http://schemas.android.com/apk/res/android", p2) == null) {
            v1_2 = 0;
        } else {
            v1_2 = 1;
        }
        return v1_2;
    }

    public static boolean p(int[] p7)
    {
        int v1 = 0;
        float v2_2 = 0;
        int v3_6 = 0;
        while (v2_2 < p7.length) {
            int v4_15 = p7[v2_2];
            if (v4_15 != 0) {
                v3_6 += v4_15;
                v2_2++;
            } else {
                return 0;
            }
        }
        if (v3_6 >= 7) {
            float v0_4 = (((float) v3_6) / 1088421888);
            float v2_1 = (v0_4 / 1073741824);
            if ((Math.abs((v0_4 - ((float) p7[0]))) < v2_1) && ((Math.abs((v0_4 - ((float) p7[1]))) < v2_1) && ((Math.abs(((v0_4 * 1077936128) - ((float) p7[2]))) < (1077936128 * v2_1)) && ((Math.abs((v0_4 - ((float) p7[3]))) < v2_1) && (Math.abs((v0_4 - ((float) p7[4]))) < v2_1))))) {
                v1 = 1;
            }
            return v1;
        } else {
            return 0;
        }
    }

    public static boolean q(AB.i32 p2)
    {
        int v1;
        if (p2 == null) {
            v1 = 0;
        } else {
            v1 = 1;
            if (p2.s != 1) {
            } else {
                java.util.Iterator v2_3 = ((Iterable) p2.r);
                if ((!(v2_3 instanceof java.util.Collection)) || (!((java.util.Collection) v2_3).isEmpty())) {
                    java.util.Iterator v2_1 = v2_3.iterator();
                    while (v2_1.hasNext()) {
                        if (!AB.r22.s0(((AB.c32) v2_1.next()).b)) {
                        }
                    }
                }
            }
        }
        return v1;
    }

    public static int r(int p1)
    {
        int v0 = 0;
        while (p1 > 0) {
            v0++;
            p1 >>= 1;
        }
        return v0;
    }

    public static android.content.res.TypedArray s(android.content.res.Resources p0, android.content.res.Resources$Theme p1, android.util.AttributeSet p2, int[] p3)
    {
        if (p1 != null) {
            return p1.obtainStyledAttributes(p2, p3, 0, 0);
        } else {
            return p0.obtainAttributes(p2, p3);
        }
    }

    public static AB.KV0 t(java.util.List p8)
    {
        java.util.ArrayList v1_1 = new java.util.ArrayList();
        int v3 = 0;
        while (v3 < p8.size()) {
            RuntimeException v4_1 = ((String) p8.get(v3));
            String v5_1 = v4_1.split("=", 2);
            if (v5_1.length == 2) {
                if (!v5_1[0].equals("METADATA_BLOCK_PICTURE")) {
                    v1_1.add(new AB.hl2(v5_1[0], v5_1[1]));
                } else {
                    try {
                        v1_1.add(AB.Uh1.d(new AB.jg1(android.util.Base64.decode(v5_1[1], 0))));
                    } catch (RuntimeException v4_9) {
                        AB.ms2.e0("Failed to parse vorbis picture", v4_9);
                    }
                }
            } else {
                AB.ms2.d0("Failed to parse Vorbis comment: ".concat(v4_1));
            }
            v3++;
        }
        AB.KV0 v8_2;
        if (!v1_1.isEmpty()) {
            v8_2 = new AB.KV0(v1_1);
        } else {
            v8_2 = 0;
        }
        return v8_2;
    }

    public static AB.C71 u(AB.jg1 p5, boolean p6, boolean p7)
    {
        int v0 = 0;
        if (p6 != 0) {
            AB.vm1.y(3, p5, 0);
        }
        p5.v(((int) p5.o()), java.nio.charset.StandardCharsets.UTF_8);
        long v1_0 = p5.o();
        int v6_2 = new String[((int) v1_0)];
        while (((long) v0) < v1_0) {
            v6_2[v0] = p5.v(((int) p5.o()), java.nio.charset.StandardCharsets.UTF_8);
            v0++;
        }
        if ((p7 != 0) && ((p5.x() & 1) == 0)) {
            throw AB.lg1.a(0, "framing bit expected to be set");
        } else {
            return new AB.C71(24, v6_2);
        }
    }

    public static final AB.pm1 v(AB.DD p2)
    {
        p2.c0(1821973655);
        p2.c0(-1623409326);
        AB.pm1 v0_3 = p2.Q();
        if (v0_3 == AB.uD.a) {
            v0_3 = new AB.pm1();
            p2.n0(v0_3);
        }
        AB.pm1 v0_1 = ((AB.pm1) v0_3);
        p2.p(0);
        p2.p(0);
        return v0_1;
    }

    public static AB.i32 w(AB.i32 p4, AB.i32 p5, AB.Z22 p6)
    {
        AB.uw0.I(p6, "entryOrigin");
        boolean v0_1 = AB.vm1.q(p4);
        boolean v1 = AB.vm1.q(p5);
        if ((!v0_1) || ((p6 != AB.Z22.a) && ((!AB.ym1.d(p4)) || (AB.ym1.d(p5))))) {
            if ((!v1) && (v0_1)) {
                if (p4 == null) {
                    throw new IllegalArgumentException("Required value was null.");
                } else {
                    p5 = AB.vm1.z(p5, p4);
                }
            }
        } else {
            if (p4 == null) {
                throw new IllegalArgumentException("Required value was null.");
            } else {
                p5 = AB.vm1.z(p5, p4);
            }
        }
        return p5;
    }

    public static final String x(String p9)
    {
        AB.uw0.I(p9, "title");
        String v9_4 = p9.toLowerCase(java.util.Locale.ROOT);
        AB.uw0.H(v9_4, "toLowerCase(...)");
        java.util.ArrayList v2_0 = new java.util.ArrayList(v9_4.length());
        int v3_0 = 0;
        while(true) {
            int v8 = 45;
            if (v3_0 >= v9_4.length()) {
                break;
            }
            Character v4_2 = v9_4.charAt(v3_0);
            if (Character.isLetterOrDigit(v4_2)) {
                v8 = v4_2;
            }
            v2_0.add(Character.valueOf(v8));
            v3_0++;
        }
        String v9_1 = AB.Az.g1(v2_0, "", 0, 0, 0, 62);
        String v0_1 = new char[1];
        v0_1[0] = 45;
        String v9_2 = AB.r22.V0(v9_1, v0_1);
        if (AB.r22.s0(v9_2)) {
            v9_2 = "poster";
        }
        return AB.Qz.C("https://picsum.photos/seed/", v9_2, "/300/450");
    }

    public static boolean y(int p4, AB.jg1 p5, boolean p6)
    {
        if (p5.a() >= 7) {
            if (p5.x() == p4) {
                if ((p5.x() == 118) && ((p5.x() == 111) && ((p5.x() == 114) && ((p5.x() == 98) && ((p5.x() == 105) && (p5.x() == 115)))))) {
                    return 1;
                } else {
                    if (p6 == null) {
                        throw AB.lg1.a(0, "expected characters \'vorbis\'");
                    } else {
                        return 0;
                    }
                }
            } else {
                if (p6 == null) {
                    int v5_3 = new StringBuilder("expected header type ");
                    v5_3.append(Integer.toHexString(p4));
                    throw AB.lg1.a(0, v5_3.toString());
                } else {
                    return 0;
                }
            }
        } else {
            if (p6 == null) {
                int v4_14 = new StringBuilder("too short header: ");
                v4_14.append(p5.a());
                throw AB.lg1.a(0, v4_14.toString());
            } else {
                return 0;
            }
        }
    }

    public static AB.i32 z(AB.i32 p12, AB.i32 p13)
    {
        return AB.i32.a(p12, 0, 0, p13.r, p13.s, 0, 0, 0, 0, 0, 0, 33161215);
    }
}
