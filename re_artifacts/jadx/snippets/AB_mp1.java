// class: LAB/mp1;
// dex: classes2.dex
// decompiled with androguard 4.1.4 DecompilerDAD

package AB;
public abstract class mp1 {
    public static AB.Ut0 a;

    public static boolean A(int p3)
    {
        int v0 = 0;
        if ((1 <= p3) && (p3 < 536870912)) {
            v0 = 1;
        }
        return v0;
    }

    public static void B(String p5, String p6)
    {
        if ((p5.length() > 0) && (p5.length() <= 256)) {
            int v0_1 = 0;
            int v2_3 = 0;
            while (v2_3 < p5.length()) {
                boolean v3_1 = p5.charAt(v2_3);
                if (((97 <= v3_1) && (v3_1 < 123)) || (((65 <= v3_1) && (v3_1 < 91)) || (((48 <= v3_1) && (v3_1 < 58)) || (AB.r22.h0("!#$%&\'*+-.^_`|~", v3_1))))) {
                    v2_3++;
                }
            }
            if (p6.length() <= 16384) {
                while (v0_1 < p6.length()) {
                    char v5_3 = p6.charAt(v0_1);
                    if ((v5_3 != 13) && ((v5_3 != 10) && (v5_3 != 0))) {
                        v0_1++;
                    }
                }
                return;
            }
            throw new IllegalArgumentException("Failed requirement.");
        }
        throw new IllegalArgumentException("Failed requirement.");
    }

    public static void C(AB.rC1 p8)
    {
        AB.mp1.D(new int[] {p8.b, p8.d}));
        AB.mp1.D(new int[] {p8.e, p8.f}));
        AB.mp1.D(new int[] {p8.l, p8.g, p8.h, p8.i}));
        AB.mp1.D(new int[] {p8.j, p8.k}));
        if ((p8.c < 0) || (p8.m < 0)) {
            throw new IllegalArgumentException("Failed requirement.");
        } else {
            int v8_3 = p8.a;
            int v8_6 = AB.Az.o1(((java.util.Collection) AB.Bz.d0(new Long[] {Long.valueOf(v8_3.a), Long.valueOf(v8_3.b)}))), ((Iterable) v8_3.c));
            if (v8_6.size() <= 18) {
                if (!v8_6.isEmpty()) {
                    int v0_16 = v8_6.iterator();
                    while (v0_16.hasNext()) {
                        long v4_8 = ((Number) v0_16.next()).longValue();
                        if ((0 > v4_8) || (v4_8 >= 4294967296)) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                    }
                }
                if (AB.Az.G1(v8_6).size() == v8_6.size()) {
                    return;
                }
            }
        }
    }

    public static final varargs void D(int[] p4)
    {
        int v1 = 0;
        int v2_3 = 0;
        while (v2_3 < p4.length) {
            if (AB.mp1.A(p4[v2_3])) {
                v2_3++;
            }
            throw new IllegalArgumentException("Failed requirement.");
        }
        int v0_2;
        int v0_6 = p4.length;
        if (v0_6 == 0) {
            v0_2 = AB.W90.a;
        } else {
            if (v0_6 == 1) {
                v0_2 = AB.Lv0.t0(Integer.valueOf(p4[0]));
            } else {
                v0_2 = new java.util.LinkedHashSet(AB.nK0.A0(p4.length));
                int v2_2 = p4.length;
                while (v1 < v2_2) {
                    v0_2.add(Integer.valueOf(p4[v1]));
                    v1++;
                }
            }
        }
        if (v0_2.size() == p4.length) {
            return;
        }
    }

    public static void E(java.io.ByteArrayOutputStream p4, long p5)
    {
        while (Long.compare((-9223372036854775808 ^ p5), -9223372036854775680) >= 0) {
            p4.write(((int) ((127 & p5) | 128)));
            p5 >>= 7;
        }
        p4.write(((int) p5));
        return;
    }

    public static long F(long p4)
    {
        return ((- (p4 & 1)) ^ (p4 >> 1));
    }

    public static int G(int p1)
    {
        return ((- (p1 & 1)) ^ (p1 >> 1));
    }

    public static final void a(AB.vk0 p23, AB.FX0 p24, String p25, String p26, String p27, AB.DD p28, int p29)
    {
        int v0_0;
        AB.uw0.I(p23, "onRetry");
        p28.e0(1423041920);
        if ((p29 & 6) != 0) {
            v0_0 = p29;
        } else {
            int v0_3;
            if (!p28.h(p23)) {
                v0_3 = 2;
            } else {
                v0_3 = 4;
            }
            v0_0 = (v0_3 | p29);
        }
        int v0_4 = (v0_0 | 48);
        if ((p29 & 384) == 0) {
            int v1_3;
            if (!p28.f(p25)) {
                v1_3 = 128;
            } else {
                v1_3 = 256;
            }
            v0_4 |= v1_3;
        }
        if ((p29 & 3072) == 0) {
            int v1_6;
            if (!p28.f(p26)) {
                v1_6 = 1024;
            } else {
                v1_6 = 2048;
            }
            v0_4 |= v1_6;
        }
        if ((p29 & 24576) == 0) {
            int v1_9;
            if (!p28.f(p27)) {
                v1_9 = 8192;
            } else {
                v1_9 = 16384;
            }
            v0_4 |= v1_9;
        }
        if (((v0_4 & 9363) == 9362) && (p28.E())) {
            p28.W();
            AB.CX0 v2_0 = p24;
        } else {
            if ((p25 != null) && (!AB.r22.s0(p25))) {
                int v1_12 = 0;
            } else {
                v1_12 = 1;
            }
            int v0_10;
            AB.CX0 v2_1 = (v1_12 ^ 1);
            if (p25 == null) {
                v0_10 = 0;
            } else {
                v0_10 = AB.r22.O0(124, p25, p25);
            }
            int v1_14 = AB.uw0.A(v0_10, "youtube");
            int v16_0 = AB.Dr2.e(4279309078);
            int v10_1 = new AB.lp1;
            v10_1(v1_14, v2_1, p27, p25, p26, p23);
            AB.l42.a(androidx.compose.foundation.layout.c.c, 0, v16_0, 0, 0, 0, 0, AB.rO.q0(907609819, v10_1, p28), p28, 12583296, 122);
            v2_0 = AB.CX0.a;
        }
        androidx.compose.foundation.layout.FillElement v9_1 = p28.t();
        if (v9_1 != null) {
            int v10_0 = new AB.sr;
            v10_0(p23, v2_0, p25, p26, p27, p29);
            v9_1.d = v10_0;
        }
        return;
    }

    public static final void b(long p8, AB.M72 p10, AB.zk0 p11, AB.DD p12, int p13)
    {
        AB.ow1 v0_1;
        p12.e0(-716124955);
        if ((p13 & 6) != 0) {
            v0_1 = p13;
        } else {
            AB.ow1 v0_8;
            if (!p12.e(p8)) {
                v0_8 = 2;
            } else {
                v0_8 = 4;
            }
            v0_1 = (v0_8 | p13);
        }
        if ((p13 & 48) == 0) {
            long v1_2;
            if (!p12.f(p10)) {
                v1_2 = 16;
            } else {
                v1_2 = 32;
            }
            v0_1 |= v1_2;
        }
        if ((p13 & 384) == 0) {
            long v1_5;
            if (!p12.h(p11)) {
                v1_5 = 128;
            } else {
                v1_5 = 256;
            }
            v0_1 |= v1_5;
        }
        if (((v0_1 & 147) == 146) && (p12.E())) {
            p12.W();
        } else {
            long v1_8 = AB.n72.a;
            AB.S8.F(new AB.pw1[] {AB.sF.a.a(new AB.Iz(p8)), v1_8.a(((AB.M72) p12.j(v1_8)).d(p10))}), p11, p12, (((v0_1 >> 3) & 112) | 8));
        }
        AB.Ty1 v12_1 = p12.t();
        if (v12_1 != null) {
            AB.ow1 v7 = new AB.ow1;
            v7(p8, p10, p11, p13, 0);
            v12_1.d = v7;
        }
        return;
    }

    public static final void c(androidx.media3.exoplayer.ExoPlayer p8, AB.Vr1 p9, AB.DD p10, int p11)
    {
        int v0_4;
        AB.uw0.I(p8, "player");
        p10.e0(1631512415);
        if ((p11 & 6) != 0) {
            v0_4 = p11;
        } else {
            int v0_1;
            if (!p10.h(p8)) {
                v0_1 = 2;
            } else {
                v0_1 = 4;
            }
            v0_4 = (v0_1 | p11);
        }
        if ((p11 & 48) == 0) {
            AB.zk0 v1_3;
            if ((p11 & 64) != 0) {
                v1_3 = p10.h(p9);
            } else {
                v1_3 = p10.f(p9);
            }
            AB.zk0 v1_4;
            if (v1_3 == null) {
                v1_4 = 16;
            } else {
                v1_4 = 32;
            }
            v0_4 |= v1_4;
        }
        if (((v0_4 & 19) == 18) && (p10.E())) {
            p10.W();
        } else {
            AB.zk0 v1_7 = AB.Lv0.o0(p9, p10);
            p10.c0(1888430317);
            int v3_2 = p10.f(p8);
            AB.i41 v4_0 = p10.Q();
            AB.Eu v5 = AB.uD.a;
            if ((v3_2 != 0) || (v4_0 == v5)) {
                v4_0 = AB.km1.j(p9, AB.if1.r);
                p10.n0(v4_0);
            }
            AB.i41 v4_1 = ((AB.i41) v4_0);
            p10.p(0);
            p10.c0(1888433949);
            int v6_2 = (p10.h(p8) | p10.f(v1_7));
            AB.wk0 v7_1 = p10.Q();
            if ((v6_2 != 0) || (v7_1 == v5)) {
                v7_1 = new AB.Gm1(p8, v1_7, 2);
                p10.n0(v7_1);
            }
            int v0_10;
            AB.wk0 v7_3 = ((AB.wk0) v7_1);
            p10.p(0);
            AB.rO.i(p8, v7_3, p10);
            p10.c0(1888472698);
            AB.zk0 v1_10 = (p10.h(p8) | p10.f(v4_1));
            if (((v0_4 & 112) != 32) && (((v0_4 & 64) == 0) || (!p10.h(p9)))) {
                v0_10 = 0;
            } else {
                v0_10 = 1;
            }
            int v0_11 = (v0_10 | v1_10);
            AB.zk0 v1_11 = p10.Q();
            if ((v0_11 != 0) || (v1_11 == v5)) {
                v1_11 = new AB.Xr1(p8, p9, v4_1, 0);
                p10.n0(v1_11);
            }
            AB.zk0 v1_13 = ((AB.zk0) v1_11);
            p10.p(0);
            AB.rO.o(p8, p9, v1_13, p10);
        }
        AB.Ty1 v10_1 = p10.t();
        if (v10_1 != null) {
            v10_1.d = new AB.Rf(p11, 24, p8, p9);
        }
        return;
    }

    public static final void d(androidx.media3.exoplayer.ExoPlayer p10, AB.Jb2 p11, AB.Vr1 p12)
    {
        AB.Db2 v11_1 = AB.mp1.y(p11);
        AB.tb2 v0_5 = new java.util.ArrayList(AB.Cz.E0(v11_1, 10));
        String v2_4 = v11_1.iterator();
        while (v2_4.hasNext()) {
            v0_5.add(((AB.MB1) v2_4.next()).c);
        }
        AB.Ab2 v12_10;
        int v3_4 = 3;
        String v2_2 = ((AB.gc0) p10).R().w.contains(Integer.valueOf(3));
        AB.uw0.I(p12, "preference");
        AB.as1 v5 = AB.as1.a;
        AB.bs1 v6 = AB.bs1.a;
        AB.Zr1 v7 = AB.Zr1.a;
        Object v8_0 = 0;
        if (!v0_5.isEmpty()) {
            java.util.ArrayList v4_4 = new java.util.ArrayList(AB.Cz.E0(v0_5, 10));
            int v1_3 = v0_5.iterator();
            while (v1_3.hasNext()) {
                v4_4.add(((AB.vs1) v1_3.next()).b);
            }
            AB.Ab2 v12_6;
            AB.Ab2 v12_5 = AB.m7.p(v4_4, p12);
            if (v12_5 == null) {
                v12_6 = 0;
            } else {
                v12_6 = ((AB.vs1) AB.Az.b1(v12_5.intValue(), v0_5));
            }
            if (v12_6 != null) {
                if ((!v12_6.c) || (v2_2 != null)) {
                    v12_10 = new AB.cs1(v12_6.a);
                    if ((!v12_10.equals(v7)) && (!v12_10.equals(v6))) {
                        if (!v12_10.equals(v5)) {
                            if (!(v12_10 instanceof AB.cs1)) {
                                throw new AB.SA();
                            } else {
                                AB.Db2 v11_12 = v11_1.iterator();
                                while (v11_12.hasNext()) {
                                    AB.tb2 v0_11 = v11_12.next();
                                    if (((AB.MB1) v0_11).c.a.equals(((AB.cs1) v12_10).a)) {
                                        v8_0 = v0_11;
                                        break;
                                    }
                                }
                                Object v8_1 = ((AB.MB1) v8_0);
                                if (v8_1 != null) {
                                    ((AB.gc0) p10).i0(((AB.gc0) p10).R().a().p(3, 0).i(new AB.Ab2(v8_1.a, v8_1.b)).a());
                                } else {
                                    return;
                                }
                            }
                        } else {
                            ((AB.gc0) p10).i0(((AB.gc0) p10).R().a().b(v3_4).p(v3_4, 1).a());
                        }
                    }
                    return;
                }
            } else {
                if (v2_2 == null) {
                    v12_10 = v5;
                }
            }
            v12_10 = v6;
        } else {
            v12_10 = v7;
        }
    }

    public static byte[] e(byte[] p3, byte[] p4, byte[] p5)
    {
        String v0_0 = p5.length;
        if ((16 > v0_0) || (v0_0 >= 65)) {
            throw new IllegalArgumentException("Failed requirement.");
        } else {
            javax.crypto.Mac v1_1 = javax.crypto.Mac.getInstance("HmacSHA256");
            v1_1.init(new javax.crypto.spec.SecretKeySpec(p5, "HmacSHA256"));
            v1_1.update(p3);
            byte[] v3_1 = v1_1.doFinal(p4);
            AB.uw0.H(v3_1, "doFinal(...)");
            return v3_1;
        }
    }

    public static void f(String p0)
    {
        android.os.Trace.beginSection(p0);
        return;
    }

    public static final AB.dg1 g(long p1)
    {
        return new AB.dg1(p1);
    }

    public static byte[] h(String p4)
    {
        if (((long) p4.length()) > 5592409) {
            throw new IllegalArgumentException("Failed requirement.");
        } else {
            IllegalArgumentException v4_1 = AB.Eu.k(p4);
            if (v4_1 == null) {
                throw new IllegalArgumentException("Required value was null.");
            } else {
                return v4_1.w();
            }
        }
    }

    public static java.util.ArrayList i(byte[] p15)
    {
        String v0_1 = new AB.Yw1(p15, 2, 0);
        IllegalArgumentException v15_8 = new java.util.ArrayList();
        while (v0_1.b < v0_1.a.length) {
            if (v15_8.size() >= 1024) {
                throw new IllegalArgumentException("Failed requirement.");
            } else {
                AB.aC1 v1_2 = v0_1.f();
                int v4_1 = (v1_2 >> 3);
                if (Long.compare((v4_1 ^ -9223372036854775808), -9223372036317904897) > 0) {
                    throw new IllegalArgumentException("Failed requirement.");
                } else {
                    int v10_1 = ((int) v4_1);
                    if (!AB.mp1.A(v10_1)) {
                        throw new IllegalArgumentException("Failed requirement.");
                    } else {
                        AB.aC1 v1_5;
                        AB.aC1 v1_4 = ((int) (v1_2 & 7));
                        if (v1_4 == null) {
                            v1_5 = new AB.aC1;
                            v1_5(v10_1, 0, new AB.Wf2(v0_1.f()), 0, 8);
                        } else {
                            if (v1_4 == 1) {
                                v1_5 = new AB.aC1;
                                v1_5(v10_1, 1, 0, v0_1.b(8), 4);
                            } else {
                                if (v1_4 == 2) {
                                    AB.aC1 v1_7 = v0_1.f();
                                    if (Long.compare((v1_7 ^ -9223372036854775808), -9223372036850581504) > 0) {
                                        throw new IllegalArgumentException("Failed requirement.");
                                    } else {
                                        AB.aC1 v3_1 = new AB.aC1;
                                        v3_1(v10_1, 2, 0, v0_1.b(((int) v1_7)), 4);
                                        v1_5 = v3_1;
                                    }
                                } else {
                                    if (v1_4 != 5) {
                                        throw new IllegalArgumentException("Unsupported binary field");
                                    } else {
                                        v1_5 = new AB.aC1;
                                        v1_5(v10_1, 5, 0, v0_1.b(4), 4);
                                    }
                                }
                            }
                        }
                        v15_8.add(v1_5);
                    }
                }
            }
        }
        return v15_8;
    }

    public static byte[] j(java.util.List p7, java.util.Map p8, java.util.Map p9)
    {
        AB.Nz1 v0_1 = new AB.Nz1();
        AB.Nz1 v6_1 = new AB.Nz1();
        IllegalArgumentException v7_1 = AB.mp1.k(v0_1, p9, v6_1, p8, p7, 0);
        if ((!p8.isEmpty()) && (v6_1.a != 1)) {
            throw new IllegalArgumentException("Failed requirement.");
        } else {
            return v7_1;
        }
    }

    public static final byte[] k(AB.Nz1 p20, java.util.Map p21, AB.Nz1 p22, java.util.Map p23, java.util.List p24, int p25)
    {
        String v6_0 = p20;
        int v9_6 = 1;
        if (p25 > 12) {
            throw new IllegalArgumentException("Failed requirement.");
        } else {
            java.io.ByteArrayOutputStream v11_1 = new java.io.ByteArrayOutputStream();
            java.util.Iterator v13 = ((Iterable) p24).iterator();
            while (v13.hasNext()) {
                byte[] v0_32 = ((AB.iC1) v13.next());
                java.util.Map v1_22 = (v6_0.a + v9_6);
                v6_0.a = v1_22;
                if ((v1_22 > 1024) || (!AB.mp1.A(v0_32.a))) {
                    throw new IllegalArgumentException("Failed requirement.");
                } else {
                    java.util.Map v15_5;
                    java.util.Map v1_36 = v0_32.b;
                    AB.Nz1 v2_22 = v0_32.c;
                    int v4_2 = v0_32.d;
                    java.util.Map v3_10 = v0_32.e;
                    int v5_3 = v0_32.f;
                    int v14_2 = ((Iterable) AB.Bz.d0(new Object[] {v1_36, v2_22, v4_2, v3_10, v5_3})));
                    int v17 = 0;
                    if ((!(v14_2 instanceof java.util.Collection)) || (!((java.util.Collection) v14_2).isEmpty())) {
                        int v14_3 = v14_2.iterator();
                        v15_5 = 0;
                        while (v14_3.hasNext()) {
                            if (v14_3.next() != null) {
                                v15_5 += v9_6;
                                if (v15_5 < null) {
                                    AB.Bz.x0();
                                    throw 0;
                                }
                            }
                        }
                    } else {
                        v15_5 = 0;
                    }
                    int v14_4;
                    if (v15_5 != v9_6) {
                        v14_4 = 0;
                    } else {
                        v14_4 = v9_6;
                    }
                    if (v14_4 == 0) {
                        throw new IllegalArgumentException("Failed requirement.");
                    } else {
                        int v16_0;
                        int v14_5 = v0_32.a;
                        if (v1_36 == null) {
                            if (v2_22 == null) {
                                if (v4_2 == 0) {
                                    if (v5_3 == 0) {
                                        if (v3_10 == null) {
                                            v16_0 = v9_6;
                                        } else {
                                            if (!p21.isEmpty()) {
                                                throw new IllegalArgumentException("Failed requirement.");
                                            } else {
                                                byte[] v0_3;
                                                byte[] v0_55 = (p22.a + v9_6);
                                                p22.a = v0_55;
                                                if (v0_55 != v9_6) {
                                                    v0_3 = 0;
                                                } else {
                                                    if ((!(((Iterable) p24) instanceof java.util.Collection)) || (!((java.util.Collection) ((Iterable) p24)).isEmpty())) {
                                                        byte[] v0_2 = ((Iterable) p24).iterator();
                                                        java.util.Map v1_0 = 0;
                                                        while (v0_2.hasNext()) {
                                                            AB.Nz1 v2_4;
                                                            if (((AB.iC1) v0_2.next()).a != v14_5) {
                                                                v2_4 = 0;
                                                            } else {
                                                                v2_4 = v9_6;
                                                            }
                                                            if (v2_4 != null) {
                                                                v1_0 += v9_6;
                                                                if (v1_0 < null) {
                                                                    AB.Bz.x0();
                                                                    throw 0;
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        v1_0 = 0;
                                                    }
                                                    if (v1_0 != v9_6) {
                                                    } else {
                                                        v0_3 = v9_6;
                                                    }
                                                }
                                                if (v0_3 == null) {
                                                    throw new IllegalArgumentException("Failed requirement.");
                                                } else {
                                                    byte[] v0_8;
                                                    int v5_0 = v3_10.b;
                                                    int v4_0 = v3_10.c;
                                                    if ((!AB.mp1.A(v5_0)) || ((!AB.mp1.A(v4_0)) || (v5_0 == v4_0))) {
                                                        v0_8 = 0;
                                                    } else {
                                                        v0_8 = v9_6;
                                                    }
                                                    if (v0_8 == null) {
                                                        throw new IllegalArgumentException("Failed requirement.");
                                                    } else {
                                                        byte[] v0_12 = AB.nK0.N0(v3_10.a);
                                                        java.util.Map v1_2 = ((Iterable) v0_12.keySet());
                                                        AB.Nz1 v2_6 = new java.util.ArrayList(AB.Cz.E0(v1_2, 10));
                                                        java.util.Map v1_3 = v1_2.iterator();
                                                        while (v1_3.hasNext()) {
                                                            Object v24_3 = v1_3;
                                                            v2_6.add(AB.Qz.s(java.util.Locale.US, "US", ((String) v1_3.next()), java.util.Locale.US, "toLowerCase(...)"));
                                                            v1_3 = v24_3;
                                                        }
                                                        java.util.Map v1_6;
                                                        if (AB.Az.G1(v2_6).size() != v0_12.size()) {
                                                            v1_6 = 0;
                                                        } else {
                                                            v1_6 = 1;
                                                        }
                                                        if (v1_6 == null) {
                                                            throw new IllegalArgumentException("Failed requirement.");
                                                        } else {
                                                            java.util.Map v1_8 = p23.entrySet().iterator();
                                                            while (v1_8.hasNext()) {
                                                                AB.Nz1 v2_14 = ((java.util.Map$Entry) v1_8.next());
                                                                java.util.Map v3_6 = ((String) v2_14.getKey());
                                                                AB.Nz1 v2_16 = ((String) v2_14.getValue());
                                                                String v6_3 = ((Iterable) v0_12.keySet());
                                                                int v9_4 = new java.util.ArrayList();
                                                                String v6_4 = v6_3.iterator();
                                                                while (v6_4.hasNext()) {
                                                                    Object v24_2 = v1_8;
                                                                    java.util.Map v1_23 = v6_4.next();
                                                                    int v18_2 = v6_4;
                                                                    if (AB.y22.T(((String) v1_23), v3_6)) {
                                                                        v9_4.add(v1_23);
                                                                    }
                                                                    v1_8 = v24_2;
                                                                    v6_4 = v18_2;
                                                                }
                                                                Object v24_1 = v1_8;
                                                                java.util.Map v1_21 = v9_4.iterator();
                                                                while (v1_21.hasNext()) {
                                                                    v0_12.remove(((String) v1_21.next()));
                                                                }
                                                                v0_12.put(v3_6, v2_16);
                                                                v1_8 = v24_1;
                                                            }
                                                            java.util.Map v1_10;
                                                            if (v0_12.size() > 128) {
                                                                v1_10 = 0;
                                                            } else {
                                                                v1_10 = 1;
                                                            }
                                                            if (v1_10 == null) {
                                                                throw new IllegalArgumentException("Failed requirement.");
                                                            } else {
                                                                String v6_1 = v0_12.entrySet().iterator();
                                                                while (v6_1.hasNext()) {
                                                                    byte[] v0_22 = ((java.util.Map$Entry) v6_1.next());
                                                                    java.util.Map v1_12 = ((String) v0_22.getKey());
                                                                    byte[] v0_24 = ((String) v0_22.getValue());
                                                                    AB.mp1.B(v1_12, v0_24);
                                                                    java.util.Map v3_3 = AB.Zx.a;
                                                                    java.util.Map v1_14 = v1_12.getBytes(v3_3);
                                                                    AB.uw0.H(v1_14, "getBytes(...)");
                                                                    AB.Nz1 v2_11 = new AB.iC1(v5_0, AB.Eu.r(v1_14).d());
                                                                    byte[] v0_25 = v0_24.getBytes(v3_3);
                                                                    AB.uw0.H(v0_25, "getBytes(...)");
                                                                    int v19 = v4_0;
                                                                    int v9_2 = v5_0;
                                                                    AB.mp1.l(v11_1, v14_5, AB.mp1.k(p20, p21, p22, p23, AB.Bz.d0(new AB.iC1[] {v2_11, new AB.iC1(v4_0, AB.Eu.r(v0_25).d())})), (p25 + 1)));
                                                                    v5_0 = v9_2;
                                                                    v4_0 = v19;
                                                                }
                                                                v16_0 = 1;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        java.util.Map v1_26 = p21.get(v5_3);
                                        if (v1_26 == null) {
                                            throw new IllegalArgumentException("Required value was null.");
                                        } else {
                                            AB.mp1.l(v11_1, v14_5, ((byte[]) v1_26));
                                        }
                                    }
                                } else {
                                    AB.mp1.l(v11_1, v14_5, AB.mp1.k(p20, p21, p22, p23, v4_2, (p25 + 1)));
                                }
                            } else {
                                java.util.Map v1_32 = AB.Nm1.w(v2_22);
                                if (v1_32 == null) {
                                    throw new IllegalArgumentException("Required value was null.");
                                } else {
                                    AB.mp1.E(v11_1, (((long) v14_5) << 3));
                                    AB.mp1.E(v11_1, v1_32.a);
                                }
                            }
                        } else {
                            AB.mp1.l(v11_1, v14_5, AB.mp1.h(v1_36));
                        }
                        if (((long) v11_1.size()) <= 2097152) {
                            v17 = v16_0;
                        }
                        if (v17 == 0) {
                            throw new IllegalArgumentException("Failed requirement.");
                        } else {
                            v6_0 = p20;
                            v9_6 = v16_0;
                        }
                    }
                }
            }
            byte[] v0_20 = v11_1.toByteArray();
            AB.uw0.H(v0_20, "toByteArray(...)");
            return v0_20;
        }
    }

    public static final void l(java.io.ByteArrayOutputStream p4, int p5, byte[] p6)
    {
        AB.mp1.E(p4, ((((long) p5) << 3) | 2));
        AB.mp1.E(p4, ((long) p6.length));
        if ((((long) p4.size()) + ((long) p6.length)) > 2097152) {
            throw new IllegalArgumentException("Failed requirement.");
        } else {
            p4.write(p6);
            return;
        }
    }

    public static void m()
    {
        android.os.Trace.endSection();
        return;
    }

    public static int n(java.util.Locale p0)
    {
        return android.text.TextUtils.getLayoutDirectionFromLocale(p0);
    }

    public static final android.view.ViewParent o(android.view.View p1)
    {
        boolean v0_0 = p1.getParent();
        if (!v0_0) {
            int v1_2;
            int v1_1 = p1.getTag(2131362363);
            if (!(v1_1 instanceof android.view.ViewParent)) {
                v1_2 = 0;
            } else {
                v1_2 = ((android.view.ViewParent) v1_1);
            }
            return v1_2;
        } else {
            return v0_0;
        }
    }

    public static final AB.Ut0 p()
    {
        AB.Tt0 v13_0 = AB.mp1.a;
        if (v13_0 == null) {
            AB.Tt0 v13_1 = new AB.Tt0;
            v13_1("Filled.Settings", 1103101952, 1103101952, 1103101952, 1103101952, 0, 0, 0, 96);
            java.util.ArrayList v15_3 = new AB.aZ1(AB.Iz.b);
            AB.Ut0 v0_3 = AB.mH.e(1100553912, 1095699005);
            int v17_2 = v0_3;
            v17_2.h(1025758986, -1097229926, 1031127695, -1088673546, 1031127695, -1083137065);
            v17_2.h(0, -1096558838, -1130113270, -1088170230, -1114678231, -1083137065);
            v0_3.m(1073867653, -1077265039);
            v17_2.h(1043878380, -1106289623, 1047233823, -1093538939, 1039516303, -1088673546);
            v0_3.m(-1074412913, -1068205343);
            v17_2.h(-1107967345, -1100920914, -1094881116, -1097565471, -1089009091, -1100920914);
            v0_3.m(-1072106045, 1064682127);
            v17_2.h(-1090519040, -1094545572, -1081878774, -1087163597, -1076929495, -1083137065);
            v0_3.l(1097229926, 1077139210);
            v17_2.h(-1121724662, -1099578737, -1099578737, -1093538939, -1091190129, -1093538939);
            v0_3.k(-1066024305);
            v17_2.h(-1099578737, 0, -1092867850, 1043207291, -1091525673, 1053944709);
            v0_3.l(1091829760, 1084961587);
            v17_2.g(1091211100, 1085464904, 1090644869, 1086156964, 1089743094, 1086932910);
            v0_3.l(1084730900, 1084919644);
            v17_2.h(-1100920914, -1113336054, -1091525673, 0, -1089009091, 1046562734);
            v0_3.l(1076845609, 1091431301);
            v17_2.g(1076342292, 1091651502, 1076510065, 1091924132, 1077348925, 1092070932);
            v0_3.m(1073867653, 1070218609);
            v17_2.g(1083892040, 1094042255, 1083808154, 1094388285, 1083808154, 1094713344);
            v0_3.p(1017370378, 1059313418, 1032805417, 1064346583);
            v0_3.m(-1073615995, 1070218609);
            v17_2.h(-1103605268, 1041194025, -1100249825, 1053944709, -1107967345, 1058810102);
            v0_3.m(1073070735, 1079278305);
            v17_2.h(1039516303, 1046562734, 1052602532, 1049918177, 1058474557, 1046562734);
            v0_3.m(1075377603, -1082801521);
            v17_2.h(1056964608, 1052938076, 1065604874, 1060320051, 1070554153, 1064346583);
            v0_3.m(1052266988, 1076006748);
            v17_2.h(1028443341, 1047904911, 1047904911, 1053944709, 1056293519, 1053944709);
            v0_3.k(1081459343);
            v17_2.h(1047904911, 0, 1054951342, -1104276357, 1055957975, -1093538939);
            v0_3.m(1052266988, -1071476900);
            v17_2.h(1058474557, -1099578737, 1066443735, -1089512407, 1070554153, -1083137065);
            v0_3.m(1075377603, 1064682127);
            v17_2.h(1046562734, 1034147594, 1055957975, 0, 1058474557, -1100920914);
            v0_3.m(1073070735, -1068205343);
            v17_2.h(1039516303, -1100920914, 1032805417, -1091525673, -1107967345, -1088673546);
            v0_3.l(1100553912, 1095699005);
            v0_3.f();
            v0_3.n(1094713344, 1098488218);
            v17_2.h(-1073909596, 0, -1067030938, -1076929495, -1067030938, -1067030938);
            v0_3.p(1070554153, -1067030938, 1080452710, -1067030938);
            v0_3.p(1080452710, 1070554153, 1080452710, 1080452710);
            v0_3.o(1096789524, 1098488218, 1094713344, 1098488218);
            v0_3.f();
            AB.Tt0.a(v13_1, v0_3.a, v15_3, 1065353216, 2, 1065353216);
            AB.Ut0 v0_1 = v13_1.b();
            AB.mp1.a = v0_1;
            return v0_1;
        } else {
            return v13_0;
        }
    }

    public static final boolean q(AB.i32 p0)
    {
        return (p0.j ^ 1);
    }

    public static byte[] r(int p3, java.util.ArrayList p4)
    {
        int v0_1 = new java.util.ArrayList();
        String v4_3 = p4.iterator();
        while (v4_3.hasNext()) {
            String v1_1 = v4_3.next();
            if (((AB.aC1) v1_1).a == p3) {
                v0_1.add(v1_1);
            }
        }
        if (v0_1.size() > 1) {
            throw new IllegalArgumentException("Failed requirement.");
        } else {
            IllegalArgumentException v3_5;
            IllegalArgumentException v3_4 = ((AB.aC1) AB.Az.a1(v0_1));
            if (v3_4 == null) {
                v3_5 = 0;
            } else {
                if (v3_4.b != 2) {
                    throw new IllegalArgumentException("Failed requirement.");
                } else {
                    v3_5 = v3_4.d;
                    if (v3_5 == null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                }
            }
            return v3_5;
        }
    }

    public static AB.Ee2 s(AB.Ee2 p3, String[] p4, java.util.Map p5)
    {
        int v0 = 0;
        if (p3 != null) {
            if ((p4 == null) || (p4.length != 1)) {
                if ((p4 != null) && (p4.length > 1)) {
                    int v1_2 = p4.length;
                    while (v0 < v1_2) {
                        p3.a(((AB.Ee2) p5.get(p4[v0])));
                        v0++;
                    }
                }
            } else {
                p3.a(((AB.Ee2) p5.get(p4[0])));
                return p3;
            }
        } else {
            if (p4 != null) {
                if (p4.length != 1) {
                    if (p4.length > 1) {
                        AB.Ee2 v3_2 = new AB.Ee2();
                        int v1_1 = p4.length;
                        while (v0 < v1_1) {
                            v3_2.a(((AB.Ee2) p5.get(p4[v0])));
                            v0++;
                        }
                        return v3_2;
                    }
                } else {
                    return ((AB.Ee2) p5.get(p4[0]));
                }
            } else {
                return 0;
            }
        }
        return p3;
    }

    public static final AB.FX0 t(AB.FX0 p9, float p10)
    {
        if (p10 != 0) {
            p9 = androidx.compose.ui.graphics.a.c(p9, 0, 0, 0, p10, 0, 0, 524031);
        }
        return p9;
    }

    public static void u(android.view.Window p1, boolean p2)
    {
        int v2_1;
        android.view.View v1_1 = p1.getDecorView();
        int v0 = v1_1.getSystemUiVisibility();
        if (p2 == 0) {
            v2_1 = (v0 | 1792);
        } else {
            v2_1 = (v0 & -1793);
        }
        v1_1.setSystemUiVisibility(v2_1);
        return;
    }

    public static byte[] v(int p5, java.util.ArrayList p6)
    {
        IllegalArgumentException v6_1 = p6.iterator();
        AB.aC1 v0_0 = 0;
        int v1_0 = 0;
        Object v2 = 0;
        while (v6_1.hasNext()) {
            Object v3_0 = v6_1.next();
            if (((AB.aC1) v3_0).a == p5) {
                if (v1_0 == 0) {
                    v1_0 = 1;
                    v2 = v3_0;
                }
            }
            if (v0_0 == null) {
                throw new IllegalArgumentException("Required value was null.");
            } else {
                AB.aC1 v0_1 = ((AB.aC1) v0_0);
                if (v0_1.b != 2) {
                    throw new IllegalArgumentException("Failed requirement.");
                } else {
                    IllegalArgumentException v6_6 = v0_1.d;
                    if (v6_6 == null) {
                        throw new IllegalArgumentException("Required value was null.");
                    } else {
                        return v6_6;
                    }
                }
            }
        }
        if (v1_0 != 0) {
            v0_0 = v2;
        }
    }

    public static long w(int p5, java.util.ArrayList p6)
    {
        String v6_1 = p6.iterator();
        AB.Wf2 v0 = 0;
        int v1 = 0;
        Object v2_0 = 0;
        while (v6_1.hasNext()) {
            Object v3_0 = v6_1.next();
            if (((AB.aC1) v3_0).a == p5) {
                if (v1 == 0) {
                    v1 = 1;
                    v2_0 = v3_0;
                } else {
                    v2_0 = 0;
                }
            }
            Object v2_1 = ((AB.aC1) v2_0);
            if (v2_1 != null) {
                v0 = v2_1.c;
            }
            if (v0 == null) {
                throw new IllegalArgumentException("Required value was null.");
            } else {
                return v0.a;
            }
        }
        if (v1 == 0) {
        }
    }

    public static String x(byte[] p2)
    {
        java.nio.charset.CodingErrorAction v1 = java.nio.charset.CodingErrorAction.REPORT;
        String v2_2 = AB.Zx.a.newDecoder().onMalformedInput(v1).onUnmappableCharacter(v1).decode(java.nio.ByteBuffer.wrap(p2)).toString();
        AB.uw0.H(v2_2, "toString(...)");
        return v2_2;
    }

    public static final java.util.ArrayList y(AB.Jb2 p20)
    {
        java.util.Iterator v0_1 = p20.a;
        AB.uw0.H(v0_1, "getGroups(...)");
        java.util.ArrayList v1_2 = new java.util.ArrayList();
        java.util.Iterator v0_2 = v0_1.iterator();
        int v2_4 = 0;
        java.util.ArrayList v3_2 = 0;
        while (v0_2.hasNext()) {
            AB.Ib2 v4_1 = v0_2.next();
            int v5 = (v3_2 + 1);
            if (v3_2 < null) {
                AB.Bz.y0();
                throw 0;
            } else {
                java.util.ArrayList v3_0;
                AB.Ib2 v4_2 = ((AB.Ib2) v4_1);
                if (v4_2.b.c == 3) {
                    AB.Nv0 v7_3 = AB.cv0.l0(v2_4, v4_2.a);
                    java.util.ArrayList v8_2 = new java.util.ArrayList();
                    AB.Nv0 v7_4 = v7_3.d();
                    while (v7_4.c) {
                        AB.MB1 v11_2;
                        int v9_1 = v7_4.a();
                        if (v4_2.e(v9_1)) {
                            String v10_1 = v4_2.a(v9_1);
                            AB.uw0.H(v10_1, "getTrackFormat(...)");
                            AB.tb2 v12 = v4_2.b;
                            AB.uw0.H(v12, "getMediaTrackGroup(...)");
                            boolean v14_0 = String.valueOf(v3_2);
                            String v15_0 = String.valueOf(v9_1);
                            int v2_0 = v10_1.a;
                            if (v2_0 == 0) {
                                v2_0 = "";
                            }
                            v11_2 = new AB.MB1(v12, v9_1, new AB.vs1(AB.Az.g1(((Iterable) AB.Bz.d0(new String[] {v14_0, v15_0, v2_0}))), ":", 0, 0, 0, 62), v10_1.d, v4_2.e[v9_1]));
                        } else {
                            v11_2 = 0;
                        }
                        if (v11_2 != null) {
                            v8_2.add(v11_2);
                        }
                    }
                    v3_0 = v8_2;
                } else {
                    v3_0 = AB.Q90.a;
                }
                AB.Gz.I0(v1_2, ((Iterable) v3_0));
                v3_2 = v5;
                v2_4 = 0;
            }
        }
        return v1_2;
    }

    public static byte[] z(byte[] p4, byte[] p5, byte[] p6, int p7)
    {
        if ((!AB.dT1.D0(new Integer[] {Integer.valueOf(16), Integer.valueOf(24), Integer.valueOf(32)})).contains(Integer.valueOf(p5.length))) || (p6.length != 16)) {
            throw new IllegalArgumentException("Failed requirement.");
        } else {
            javax.crypto.Cipher v0_2 = javax.crypto.Cipher.getInstance("AES/CTR/NoPadding");
            v0_2.init(p7, new javax.crypto.spec.SecretKeySpec(p5, "AES"), new javax.crypto.spec.IvParameterSpec(p6));
            byte[] v4_3 = v0_2.doFinal(p4);
            AB.uw0.H(v4_3, "doFinal(...)");
            return v4_3;
        }
    }
}
