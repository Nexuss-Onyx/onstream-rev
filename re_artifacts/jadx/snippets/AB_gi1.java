// class: LAB/gi1;
// dex: classes.dex
// decompiled with androguard 4.1.4 DecompilerDAD

package AB;
public abstract class gi1 {
    public static final float a;

    static gi1()
    {
        AB.gi1.a = ((float) 24);
        return;
    }

    public static final void a(int p6, int p7, AB.DD p8, AB.FX0 p9, String p10)
    {
        AB.FX0 v0_1;
        p8.e0(-771521201);
        if ((p7 & 6) != 0) {
            v0_1 = p7;
        } else {
            AB.FX0 v0_11;
            if (!p8.f(p9)) {
                v0_11 = 2;
            } else {
                v0_11 = 4;
            }
            v0_1 = (v0_11 | p7);
        }
        if ((p7 & 48) == 0) {
            AB.FX0 v1_2;
            if (!p8.d(p6)) {
                v1_2 = 16;
            } else {
                v1_2 = 32;
            }
            v0_1 |= v1_2;
        }
        if ((p7 & 384) == 0) {
            AB.FX0 v1_5;
            if (!p8.f(p10)) {
                v1_5 = 128;
            } else {
                v1_5 = 256;
            }
            v0_1 |= v1_5;
        }
        if (((v0_1 & 147) == 146) && (p8.E())) {
            p8.W();
        } else {
            AB.FX0 v0_4;
            AB.FX0 v1_11 = androidx.compose.foundation.a.b(AB.rO.P(p9, AB.gJ1.b(((float) p6))), AB.u11.u, AB.Dr2.i);
            p8.c0(-1315197342);
            if ((v0_1 & 896) != 256) {
                v0_4 = 0;
            } else {
                v0_4 = 1;
            }
            AB.wk0 v2_1 = p8.Q();
            if ((v0_4 != null) || (v2_1 == AB.uD.a)) {
                v2_1 = new AB.o3(p10, 12);
                p8.n0(v2_1);
            }
            AB.wk0 v2_3 = ((AB.wk0) v2_1);
            p8.p(0);
            AB.ls.a(AB.YQ1.b(v1_11, 0, v2_3), p8, 0);
        }
        AB.Ty1 v8_1 = p8.t();
        if (v8_1 != null) {
            v8_1.d = new AB.oW0(p9, p6, p10, p7);
        }
        return;
    }

    public static final void b(AB.FX0 p26, int p27, String p28, String p29, Integer p30, AB.au1 p31, boolean p32, AB.DD p33, int p34, int p35)
    {
        int v1_1;
        p33.e0(196043225);
        if ((p34 & 6) != 0) {
            v1_1 = p34;
        } else {
            int v1_0;
            if (!p33.f(p26)) {
                v1_0 = 2;
            } else {
                v1_0 = 4;
            }
            v1_1 = (v1_0 | p34);
        }
        int v2_2 = (p35 & 2);
        if (v2_2 == 0) {
            if ((p34 & 48) == 0) {
                AB.Pf1 v5_24;
                if (!p33.d(p27)) {
                    v5_24 = 16;
                } else {
                    v5_24 = 32;
                }
                v1_1 |= v5_24;
            }
        } else {
            v1_1 |= 48;
        }
        int v6_1;
        AB.Pf1 v5_29 = (p35 & 4);
        if (v5_29 == null) {
            if ((p34 & 384) != 0) {
                v6_1 = p28;
            } else {
                String v7_4;
                v6_1 = p28;
                if (!p33.f(p28)) {
                    v7_4 = 128;
                } else {
                    v7_4 = 256;
                }
                v1_1 |= v7_4;
            }
        } else {
            v1_1 |= 384;
        }
        AB.Eu v8_4;
        String v7_5 = (p35 & 8);
        if (v7_5 == null) {
            if ((p34 & 3072) != 0) {
                v8_4 = p29;
            } else {
                AB.DD v9_34;
                v8_4 = p29;
                if (!p33.f(p29)) {
                    v9_34 = 1024;
                } else {
                    v9_34 = 2048;
                }
                v1_1 |= v9_34;
            }
        } else {
            v1_1 |= 3072;
        }
        int v11_15;
        AB.DD v9_35 = (p35 & 16);
        if (v9_35 == null) {
            if ((p34 & 24576) != 0) {
                v11_15 = p30;
            } else {
                String v14_7;
                v11_15 = p30;
                if (!p33.f(p30)) {
                    v14_7 = 8192;
                } else {
                    v14_7 = 16384;
                }
                v1_1 |= v14_7;
            }
        } else {
            v1_1 |= 24576;
        }
        AB.au1 v15_0;
        String v14_10 = (p35 & 32);
        if (v14_10 == null) {
            if ((196608 & p34) != 0) {
                v15_0 = p31;
            } else {
                int v16_2;
                v15_0 = p31;
                if (!p33.f(p31)) {
                    v16_2 = 65536;
                } else {
                    v16_2 = 131072;
                }
                v1_1 |= v16_2;
            }
        } else {
            v1_1 |= 196608;
        }
        int v10_41;
        int v16_3 = (p35 & 64);
        if (v16_3 == 0) {
            v10_41 = p32;
            if ((p34 & 1572864) == 0) {
                boolean v19_2;
                if (!p33.g(p32)) {
                    v19_2 = 524288;
                } else {
                    v19_2 = 1048576;
                }
                v1_1 |= v19_2;
            }
        } else {
            v1_1 |= 1572864;
            v10_41 = p32;
        }
        if (((v1_1 & 599187) == 599186) && (p33.E())) {
            p33.W();
            StringBuilder v3_0 = p27;
            AB.Pf1 v4_0 = v6_1;
            AB.Pf1 v5_0 = v8_4;
            AB.Eu v8_0 = v10_41;
            int v6_0 = v11_15;
            String v7_0 = v15_0;
        } else {
            AB.Pf1 v4_1;
            if (v2_2 == 0) {
                v4_1 = p27;
            } else {
                v4_1 = 8;
            }
            if (v5_29 != null) {
                v6_1 = 0;
            }
            boolean v19_0;
            if (v7_5 == null) {
                v19_0 = v8_4;
            } else {
                v19_0 = 0;
            }
            int v21;
            if (v9_35 == null) {
                v21 = v11_15;
            } else {
                v21 = 0;
            }
            if (v14_10 != null) {
                v15_0 = AB.au1.a;
            }
            int v16_0;
            if (v16_3 == 0) {
                v16_0 = v10_41;
            } else {
                v16_0 = 0;
            }
            if ((v16_0 != 0) && (v21 == 0)) {
                throw new IllegalArgumentException("Cropped artwork requires a maximum request width");
            } else {
                if ((!v19_0) || (AB.r22.s0(v19_0))) {
                    StringBuilder v3_3 = 0;
                } else {
                    v3_3 = v19_0;
                }
                AB.Pf1 v5_7;
                p33.c0(-1962859587);
                p33.c0(-1962859578);
                if ((v3_3 != null) && (((Boolean) p33.j(AB.dF0.a())).booleanValue())) {
                    v5_7 = 0;
                } else {
                    v5_7 = 1;
                }
                p33.p(0);
                if (v5_7 == null) {
                    p33.p(0);
                    p33.c0(-1962853055);
                    AB.Pf1 v5_9 = p33.f(v3_3);
                    String v7_1 = p33.Q();
                    if ((v5_9 != null) || (v7_1 == AB.uD.a)) {
                        v7_1 = AB.m7.h(0);
                        p33.n0(v7_1);
                    }
                    String v7_2 = ((AB.cg1) v7_1);
                    p33.p(0);
                    p33.c0(-1962850527);
                    AB.Pf1 v5_12 = p33.f(v3_3);
                    AB.Eu v8_1 = p33.Q();
                    if ((v5_12 != null) || (v8_1 == AB.uD.a)) {
                        v8_1 = AB.m7.h(0);
                        p33.n0(v8_1);
                    }
                    AB.Eu v8_2 = ((AB.cg1) v8_1);
                    p33.p(0);
                    p33.c0(-1962847927);
                    AB.Pf1 v5_15 = p33.f(v3_3);
                    AB.DD v9_0 = p33.Q();
                    if ((v5_15 != null) || (v9_0 == AB.uD.a)) {
                        v9_0 = AB.km1.j(0, AB.if1.r);
                        p33.n0(v9_0);
                    }
                    AB.DD v9_1 = ((AB.i41) v9_0);
                    p33.p(0);
                    p33.c0(-1962839413);
                    AB.Pf1 v5_20 = p33.f(v3_3);
                    int v10_0 = p33.Q();
                    if ((v5_20 != null) || (v10_0 == AB.uD.a)) {
                        v10_0 = AB.km1.j(0, AB.if1.r);
                        p33.n0(v10_0);
                    }
                    int v31_1;
                    int v30_1;
                    int v2_6;
                    int v10_1 = ((AB.i41) v10_0);
                    p33.p(0);
                    if (v16_0 == 0) {
                        v30_1 = v9_1;
                        v31_1 = v10_1;
                        v2_6 = 0;
                    } else {
                        AB.Pf1 v5_23 = v7_2.h();
                        int v2_3 = v8_2.h();
                        if (v21 == 0) {
                            throw new IllegalArgumentException("Cropped artwork requires a maximum request width");
                        } else {
                            String v14_1 = v21.intValue();
                            if (v14_1 <= null) {
                                throw new IllegalArgumentException("Maximum image request width must be positive");
                            } else {
                                if ((v5_23 > null) && (v2_3 > 0)) {
                                    String v14_2 = Math.min(v5_23, v14_1);
                                    v30_1 = v9_1;
                                    v31_1 = v10_1;
                                    int v2_4 = AB.Bz.r0(((((double) v2_3) * ((double) v14_2)) / ((double) v5_23)));
                                    if (v2_4 < 1) {
                                        v2_4 = 1;
                                    }
                                    v2_6 = new AB.Uv0(((((long) v14_2) << 32) | (((long) v2_4) & 4294967295)));
                                }
                            }
                        }
                    }
                    AB.DD v9_11;
                    AB.Pf1 v5_27 = v7_2.h();
                    p33.c0(-1962826479);
                    AB.DD v9_8 = p33.f(v3_3);
                    AB.Pf1 v5_28 = p33.d(v5_27);
                    if ((57344 & v1_1) != 16384) {
                        v9_11 = 0;
                    } else {
                        v9_11 = 1;
                    }
                    AB.DD v9_14;
                    if ((3670016 & v1_1) != 1048576) {
                        v9_14 = 0;
                    } else {
                        v9_14 = 1;
                    }
                    AB.Pf1 v5_33 = ((((v5_28 | v9_8) | v9_11) | v9_14) | p33.f(v2_6));
                    AB.DD v9_16 = p33.Q();
                    if ((v5_33 != null) || (v9_16 == AB.uD.a)) {
                        if (v16_0 == 0) {
                            AB.Pf1 v5_35 = v7_2.h();
                            AB.DD v9_17 = AB.g11.a;
                            AB.uw0.I(v9_17, "imageUrlTransformer");
                            if ((v21 != 0) && (v21.intValue() <= 0)) {
                                throw new IllegalArgumentException("Maximum image request pixel width must be positive");
                            } else {
                                if ((v3_3 == null) || (AB.r22.s0(v3_3))) {
                                    v3_3 = 0;
                                }
                                if (v3_3 != null) {
                                    if (v21 != 0) {
                                        v5_35 = Math.min(v5_35, v21.intValue());
                                    }
                                    if (v5_35 <= null) {
                                        if ((v21 != 0) && (v21.intValue() <= 0)) {
                                            throw new IllegalArgumentException("Maximum image request pixel width must be positive");
                                        } else {
                                            if (AB.Ax0.h(v3_3)) {
                                                AB.DD v9_20 = ((Integer) ((AB.h11) v9_17.a).a.get(v3_3));
                                                if (v9_20 == null) {
                                                    v3_3 = 0;
                                                } else {
                                                    AB.Pf1 v5_40 = v9_20.intValue();
                                                    if (v21 != 0) {
                                                        v5_40 = Math.min(v5_40, v21.intValue());
                                                    }
                                                    AB.DD v9_23 = new StringBuilder("resize,w_");
                                                    v9_23.append(v5_40);
                                                    v9_23.append("/format,webp/quality,Q_40");
                                                    v3_3 = AB.Ax0.a(v3_3, v9_23.toString());
                                                }
                                            }
                                        }
                                    } else {
                                        if ((v21 != 0) && (v21.intValue() <= 0)) {
                                            throw new IllegalArgumentException("Maximum image request pixel width must be positive");
                                        } else {
                                            if ((v5_35 > null) && (AB.Ax0.h(v3_3))) {
                                                if (v21 != 0) {
                                                    v5_35 = Math.min(v5_35, v21.intValue());
                                                }
                                                int v10_12 = AB.g11.b;
                                                java.util.LinkedHashMap v13_1 = 0;
                                                while (v13_1 < v10_12.length) {
                                                    String v14_3 = v10_12[v13_1];
                                                    if (v5_35 > v14_3) {
                                                        v13_1++;
                                                    } else {
                                                        AB.Pf1 v5_43 = Integer.valueOf(v14_3);
                                                    }
                                                    AB.Pf1 v5_47;
                                                    if (v5_43 == null) {
                                                        if (v10_12.length == 0) {
                                                            throw new java.util.NoSuchElementException("Array is empty.");
                                                        } else {
                                                            v5_47 = v10_12[(v10_12.length - 1)];
                                                        }
                                                    } else {
                                                        v5_47 = v5_43.intValue();
                                                    }
                                                    AB.DD v9_25 = ((AB.h11) v9_17.a);
                                                    int v10_16;
                                                    int v10_15 = ((Integer) v9_25.a.get(v3_3));
                                                    if (v10_15 == 0) {
                                                        v10_16 = 0;
                                                    } else {
                                                        v10_16 = v10_15.intValue();
                                                    }
                                                    AB.Pf1 v5_48 = Math.max(v10_16, v5_47);
                                                    v9_25.a.put(v3_3, Integer.valueOf(v5_48));
                                                    if (v9_25.a.size() > v9_25.b) {
                                                        int v10_21 = v9_25.a.keySet();
                                                        AB.uw0.H(v10_21, "<get-keys>(...)");
                                                        int v10_24 = ((String) AB.Az.Z0(((Iterable) v10_21)));
                                                        if (v10_24 != 0) {
                                                            v9_25.a.remove(v10_24);
                                                        }
                                                    }
                                                    if (v21 != 0) {
                                                        v5_48 = Math.min(v5_48, v21.intValue());
                                                    }
                                                    AB.DD v9_28 = new StringBuilder("resize,w_");
                                                    v9_28.append(v5_48);
                                                    v9_28.append("/format,webp/quality,Q_40");
                                                    v3_3 = AB.Ax0.a(v3_3, v9_28.toString());
                                                }
                                                v5_43 = 0;
                                            }
                                        }
                                    }
                                } else {
                                    v3_3 = 0;
                                }
                                v9_16 = v3_3;
                            }
                        } else {
                            if (v2_6 == 0) {
                                v9_16 = 0;
                            } else {
                                AB.DD v9_29 = v2_6.a;
                                int v11_8 = ((int) (v9_29 >> 32));
                                AB.DD v9_32 = ((int) (v9_29 & 4294967295));
                                AB.g11.a.getClass();
                                v9_16 = AB.Ax0.j(v11_8, v9_32, v3_3);
                            }
                        }
                        p33.n0(v9_16);
                    }
                    AB.DD v9_33 = ((String) v9_16);
                    p33.p(0);
                    p33.c0(-1962806332);
                    StringBuilder v3_8 = (p33.f(v7_2) | p33.f(v8_2));
                    AB.Pf1 v5_53 = p33.Q();
                    if ((v3_8 != null) || (v5_53 == AB.uD.a)) {
                        v5_53 = new AB.kH0(v7_2, 22, v8_2);
                        p33.n0(v5_53);
                    }
                    AB.Pf1 v5_55 = ((AB.wk0) v5_53);
                    p33.p(0);
                    StringBuilder v3_14 = androidx.compose.foundation.a.b(AB.rO.P(androidx.compose.ui.layout.a.e(p26, v5_55), AB.gJ1.b(((float) v4_1))), AB.u11.u, AB.Dr2.i);
                    AB.Pf1 v5_60 = AB.ls.d(AB.m6.c, 0);
                    int v10_28 = Long.hashCode(p33.T);
                    java.util.LinkedHashMap v13_9 = p33.l();
                    StringBuilder v3_15 = AB.Bz.j0(p33, v3_14);
                    AB.rD.r2.getClass();
                    p33.g0();
                    if (!p33.S) {
                        p33.q0();
                    } else {
                        p33.k(AB.qD.b);
                    }
                    AB.Nu0.U(p33, AB.qD.f, v5_60);
                    AB.Nu0.U(p33, AB.qD.e, v13_9);
                    if ((p33.S) || (!AB.uw0.A(p33.Q(), Integer.valueOf(v10_28)))) {
                        AB.Qz.w(v10_28, p33, v10_28, AB.qD.g);
                    }
                    int v1_29;
                    AB.Pf1 v24;
                    int v25;
                    int v0_12;
                    AB.Nu0.U(p33, AB.qD.d, v3_15);
                    p33.c0(228204388);
                    if (v9_33 != null) {
                        StringBuilder v3_19 = ((android.content.Context) p33.j(androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.b));
                        p33.c0(-191129336);
                        AB.Pf1 v5_67 = ((p33.f(v3_19) | p33.f(v9_33)) | p33.f(v2_6));
                        int v10_31 = p33.Q();
                        if ((v5_67 != null) || (v10_31 == AB.uD.a)) {
                            AB.Pf1 v5_70 = new AB.Nt0(v3_19);
                            v5_70.c = v9_33;
                            if (v2_6 != 0) {
                                int v2_7 = v2_6.a;
                                int v10_34 = ((int) (v2_7 >> 32));
                                int v2_9 = ((int) (v2_7 & 4294967295));
                                v5_70.o = new AB.Fy1(new AB.jX1(new AB.BY(v10_34), new AB.BY(v2_9)));
                                StringBuilder v3_22 = 0;
                                v5_70.q = 0;
                                v5_70.r = 0;
                                v5_70.s = 0;
                                v5_70.p = AB.XK1.b;
                                v5_70.f = AB.cu1.b;
                                int v11_23 = new StringBuilder();
                                v11_23.append(v9_33);
                                v11_23.append("#display-crop:");
                                v11_23.append(v10_34);
                                v11_23.append("x");
                                v11_23.append(v2_9);
                                int v2_10 = v11_23.toString();
                                if (v2_10 != 0) {
                                    v3_22 = new AB.OU0(v2_10);
                                }
                                v5_70.e = v3_22;
                            }
                            v5_70.h = new AB.sJ();
                            v10_31 = v5_70.a();
                            p33.n0(v10_31);
                        }
                        java.util.LinkedHashMap v13_14 = ((AB.Ot0) v10_31);
                        int v10_35 = v31_1;
                        AB.DD v9_38 = v30_1;
                        int v2_16 = (AB.mH.v(p33, 0, -191097738, v10_35) | p33.f(v9_38));
                        StringBuilder v3_26 = p33.Q();
                        if ((v2_16 != 0) || (v3_26 == AB.uD.a)) {
                            v3_26 = new AB.Jg(v10_35, v9_38, 5);
                            p33.n0(v3_26);
                        }
                        int v2_21;
                        String v14_9 = ((AB.wk0) v3_26);
                        p33.p(0);
                        if (v8_2.h() <= 0) {
                            v2_21 = 0;
                        } else {
                            v2_21 = (((float) v7_2.h()) / ((float) v8_2.h()));
                        }
                        if (v15_0 == AB.au1.b) {
                            AB.Pf1 v5_75 = ((Float) v9_38.getValue());
                            if ((v5_75 != null) && ((v5_75.floatValue() > 0) && ((v2_21 > 0) && ((v5_75.floatValue() < (1062333317 * v2_21)) || (v5_75.floatValue() > (1066863166 * v2_21)))))) {
                                StringBuilder v3_33;
                                p33.c0(-1628108369);
                                AB.DD v9_39 = androidx.compose.foundation.layout.c.c;
                                int v2_31 = AB.gi1.a;
                                if ((Float.compare(v2_31, ((float) 0)) > 0) && (Float.compare(v2_31, ((float) 0)) > 0)) {
                                    v3_33 = androidx.compose.ui.graphics.a.a(v9_39, new AB.tq(3, 0));
                                } else {
                                    v3_33 = v9_39;
                                }
                                String v23_0 = v1_1;
                                v24 = v4_1;
                                v25 = v6_1;
                                StringBuilder v17_2 = v9_39;
                                String v20_1 = v10_35;
                                v0_12 = 1;
                                AB.xu0.a(v13_14, 0, v3_33, ((AB.Pf1) v10_35.getValue()), ((AB.Pf1) v10_35.getValue()), 0, 0, AB.EF.a, p33, 48, 64480);
                                AB.xu0.a(v13_14, v25, v17_2, ((AB.Pf1) v20_1.getValue()), ((AB.Pf1) v20_1.getValue()), 0, v14_9, AB.EF.b, p33, (((v23_0 >> 3) & 112) | 384), 64352);
                                p33.p(0);
                                v1_29 = 0;
                                p33.p(v1_29);
                                p33.p(v0_12);
                                v7_0 = v15_0;
                                v8_0 = v16_0;
                                v5_0 = v19_0;
                                v6_0 = v21;
                                v3_0 = v24;
                                v4_0 = v25;
                                int v0_13 = p33.t();
                                if (v0_13 != 0) {
                                    AB.DD v12_2 = new AB.fi1;
                                    v12_2(p26, v3_0, v4_0, v5_0, v6_0, v7_0, v8_0, p34, p35, 1);
                                    v0_13.d = v12_2;
                                }
                                return;
                            }
                        }
                        String v23_1 = v1_1;
                        v24 = v4_1;
                        v25 = v6_1;
                        String v20_2 = v10_35;
                        v0_12 = 1;
                        p33.c0(-1627037350);
                        AB.xu0.a(v13_14, v25, androidx.compose.foundation.layout.c.c, ((AB.Pf1) v20_2.getValue()), ((AB.Pf1) v20_2.getValue()), 0, v14_9, AB.EF.a, p33, (((v23_1 >> 3) & 112) | 384), 64352);
                        v1_29 = 0;
                        p33.p(0);
                    } else {
                        v24 = v4_1;
                        v25 = v6_1;
                        v0_12 = 1;
                    }
                } else {
                    AB.gi1.a(v4_1, (v1_1 & 1022), p33, p26, v6_1);
                    p33.p(0);
                    AB.DD v12_3 = p33.t();
                    if (v12_3 != null) {
                        String v14_11 = new AB.fi1;
                        v14_11(p26, v4_1, v6_1, v19_0, v21, v15_0, v16_0, p34, p35, 0);
                        v12_3.d = v14_11;
                    }
                    return;
                }
            }
        }
    }
}
