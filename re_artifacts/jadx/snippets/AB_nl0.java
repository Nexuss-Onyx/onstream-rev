// class: LAB/nl0;
// dex: classes.dex
// decompiled with androguard 4.1.4 DecompilerDAD

package AB;
public class nl0 implements AB.nV0, AB.r7, AB.Bs, AB.za1, AB.EG, AB.q7, AB.PD1, AB.zi {
    public static volatile AB.nl0 c;
    public static final AB.Rk0 d;
    public static final AB.TY1 e;
    public final synthetic int a;
    public Object b;

    static synthetic nl0()
    {
        AB.nl0.d = new AB.Rk0(1);
        AB.nl0.e = new AB.TY1();
        return;
    }

    public nl0(int p5)
    {
        this.a = p5;
        switch (p5) {
            case 1:
                try {
                    AB.Rk0 v1_5 = ((AB.xV0) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", 0).invoke(0, 0));
                } catch (Exception) {
                    v1_5 = AB.nl0.d;
                }
                AB.xV0[] v2_2 = new AB.xV0[2];
                v2_2[0] = AB.Rk0.b;
                v2_2[1] = v1_5;
                AB.A1 v5_16 = new AB.OJ0();
                v5_16.a = v2_2;
                this.b = v5_16;
                return;
            case 3:
                if (android.os.Build$VERSION.SDK_INT < 26) {
                    this.b = new AB.A1(this);
                } else {
                    this.b = new AB.B1(this);
                }
                return;
            case 5:
                this.b = AB.wv0.Y(new AB.d5(0));
                return;
            case 12:
                this.b = new java.util.concurrent.atomic.AtomicInteger(0);
                return;
            case 16:
                AB.A1 v5_2 = java.util.concurrent.TimeUnit.MINUTES;
                AB.uw0.I(v5_2, "timeUnit");
                java.nio.charset.Charset v0_3 = new AB.ty1(AB.I52.h, v5_2);
                this.b = v0_3;
                return;
            case 21:
                this.b = AB.S8.K(AB.mg2.b);
                return;
            case 26:
                this.b = new AB.eZ1();
                return;
            default:
                this.b = new java.util.HashSet();
                return;
        }
    }

    public synthetic nl0(int p1, Object p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public synthetic nl0(int p1, boolean p2)
    {
        this.a = p1;
        return;
    }

    public nl0(AB.Ce0 p3)
    {
        this.a = 14;
        this.b = new java.io.File(((java.io.File) p3.b), "com.crashlytics.settings.json");
        return;
    }

    public nl0(AB.Hk2 p2, AB.Ek2 p3, AB.NI p4)
    {
        this.a = 2;
        AB.uw0.I(p2, "store");
        AB.uw0.I(p3, "factory");
        AB.uw0.I(p4, "defaultCreationExtras");
        AB.rv v0_5 = new AB.rv(p2, p3, p4);
        this.b = v0_5;
        return;
    }

    public nl0(AB.Qe p2)
    {
        this.a = 8;
        this.b = new AB.y60(p2);
        return;
    }

    public nl0(AB.XK p5)
    {
        this.a = 22;
        AB.Rx0 v2_2 = AB.Qv0.a(AB.lx0.d, new AB.Ic(10));
        this.b = new AB.uN(p5, AB.RM.i, AB.SM.i, v2_2);
        return;
    }

    public nl0(android.app.Activity p2)
    {
        this.a = 6;
        AB.uw0.I(p2, "activity");
        this.b = p2;
        return;
    }

    public nl0(android.content.Context p2, AB.r8 p3)
    {
        this.a = 27;
        AB.uw0.I(p2, "context");
        this.b = p3;
        return;
    }

    public nl0(android.content.Context p1, AB.r8 p2, byte p3)
    {
        this.a = 28;
        this.b = p2;
        return;
    }

    public nl0(String p2)
    {
        this.a = 29;
        IllegalArgumentException v2_2 = AB.bp.a(AB.bp.c, p2);
        this.b = v2_2;
        if (v2_2.length == 0) {
            throw new IllegalArgumentException("MovieBox Gateway secret must not be empty");
        } else {
            return;
        }
    }

    public nl0(int[] p28, float[] p29, float[][] p30)
    {
        this.a = 10;
        int v2_2 = (p29.length - 1);
        AB.Ai[][] v4 = new AB.Ai[][v2_2];
        int v7 = 1;
        int v8 = 1;
        int v6 = 0;
        while (v6 < v2_2) {
            float[] v9_0 = p28[v6];
            int v11_0 = 3;
            if (v9_0 == null) {
                v8 = v11_0;
            } else {
                if (v9_0 == 1) {
                    v7 = 1;
                } else {
                    if (v9_0 != 2) {
                        if (v9_0 == 3) {
                            if (v7 != 1) {
                            }
                        } else {
                            v11_0 = 4;
                            if (v9_0 == 4) {
                            } else {
                                v11_0 = 5;
                                if (v9_0 == 5) {
                                } else {
                                    float[] v9_1 = p30[v6];
                                    int v19 = (v6 + 1);
                                    float[] v20 = p30[v19];
                                    int v10_1 = ((v9_1.length % 2) + (v9_1.length / 2));
                                    AB.Ai[] v15_0 = new AB.Ai[v10_1];
                                    int v14_0 = 0;
                                    while (v14_0 < v10_1) {
                                        int v11_3 = (v14_0 * 2);
                                        AB.Ai v23 = new AB.Ai;
                                        int v12_2 = (v11_3 + 1);
                                        int v25 = v14_0;
                                        AB.Ai[] v26_1 = v15_0;
                                        v23(v8, p29[v6], p29[v19], v9_1[v11_3], v9_1[v12_2], v20[v11_3], v20[v12_2]);
                                        v26_1[v25] = v23;
                                        v14_0 = (v25 + 1);
                                        v15_0 = v26_1;
                                    }
                                    v4[v6] = v15_0;
                                    v6 = v19;
                                }
                            }
                        }
                    }
                    v7 = 2;
                }
                v8 = v7;
            }
        }
        this.b = v4;
        return;
    }

    public static String G(android.os.Bundle p5, String p6)
    {
        org.json.JSONObject v0_1 = new org.json.JSONObject();
        org.json.JSONObject v1_1 = new org.json.JSONObject();
        java.util.Iterator v2_1 = p5.keySet().iterator();
        while (v2_1.hasNext()) {
            String v3_1 = ((String) v2_1.next());
            v1_1.put(v3_1, p5.get(v3_1));
        }
        v0_1.put("name", p6);
        v0_1.put("parameters", v1_1);
        return v0_1.toString();
    }

    public Object A(AB.OD1 p33, AB.GG p34)
    {
        int v15_0 = new AB.Jk1;
        AB.Jk1 v31 = v15_0;
        v15_0(p33.b(), "", "", "", 0, 0, "", AB.Q90.a, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, p33.b(), 0, 0, 0, 1, 0, 0, 0, 1002438400);
        AB.Bg2 v2_0 = AB.Bg2.a;
        AB.AH v3_1 = AB.AH.a;
        AB.uN v5_2 = ((AB.uN) this.b);
        if (!p33.c()) {
            Object v0_1 = v5_2.c(v31, p33.a(), p34);
            if (v0_1 != v3_1) {
                return v2_0;
            } else {
                return v0_1;
            }
        } else {
            Object v0_2 = v5_2.b(v31, p33.a(), p34);
            if (v0_2 != v3_1) {
                return v2_0;
            } else {
                return v0_2;
            }
        }
    }

    public void B(AB.wf p6)
    {
        AB.Gs2 v0_1 = ((AB.Gs2) this.b);
        v0_1.getClass();
        int v2_1 = 0;
        while (v2_1 < v0_1.e.size()) {
            if (!p6.equals(((android.util.Pair) v0_1.e.get(v2_1)).first)) {
                v2_1++;
            } else {
            }
            return;
        }
        int v2_0 = new AB.Es2(p6);
        v0_1.e.add(new android.util.Pair(p6, v2_0));
        try {
            if (v0_1.h == null) {
                v0_1.e(new AB.Ws2(v0_1, v2_0));
            } else {
                v0_1.h.registerOnMeasurementEventListener(v2_0);
            }
        } catch (UnsupportedOperationException) {
        }
        return;
    }

    public boolean C(AB.Gz0 p2)
    {
        if (!p2.I()) {
            AB.Xu0.b("DepthSortedSet.remove called on an unattached node");
        }
        return ((AB.eZ1) this.b).remove(p2);
    }

    public void D(AB.lO0 p5)
    {
        try {
            String v5_2 = AB.ms2.S(p5, ((Number) ((AB.r8) this.b).g()).longValue());
            java.util.Map v1_1 = v5_2.b;
            String v5_1 = v5_2.a;
        } catch (RuntimeException) {
            return;
        }
        String v2_1 = new StringBuilder();
        v2_1.append(v5_1);
        v2_1.append(" ");
        v2_1.append(v1_1);
        AB.uw0.I(v2_1.toString(), "message");
        AB.rB1.b(v5_1, v1_1, AB.pB1.c);
        return;
    }

    public void E(long p6, float p8)
    {
        AB.nw v0_2 = ((AB.qf) this.b).x();
        int v1_2 = ((int) (p6 >> 32));
        float v6_2 = ((int) (p6 & 4294967295));
        v0_2.m(Float.intBitsToFloat(v1_2), Float.intBitsToFloat(v6_2));
        v0_2.b(p8);
        v0_2.m((- Float.intBitsToFloat(v1_2)), (- Float.intBitsToFloat(v6_2)));
        return;
    }

    public void F(float p6, float p7, long p8)
    {
        AB.nw v0_2 = ((AB.qf) this.b).x();
        int v1_2 = ((int) (p8 >> 32));
        int v8_2 = ((int) (p8 & 4294967295));
        v0_2.m(Float.intBitsToFloat(v1_2), Float.intBitsToFloat(v8_2));
        v0_2.a(p6, p7);
        v0_2.m((- Float.intBitsToFloat(v1_2)), (- Float.intBitsToFloat(v8_2)));
        return;
    }

    public Object H(AB.GG p9)
    {
        Boolean v0_2;
        if (!(p9 instanceof AB.k5)) {
            v0_2 = new AB.k5(this, p9);
        } else {
            v0_2 = ((AB.k5) p9);
            AB.AH v1_2 = ((AB.k5) p9).h;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((AB.k5) p9).h = (v1_2 - -2147483648);
            }
        }
        Boolean v0_4;
        AB.G6 v2_1;
        Boolean v9_1 = v0_2.f;
        AB.AH v1_1 = AB.AH.a;
        AB.G6 v2_0 = v0_2.h;
        int v3_0 = AB.AP0.a;
        int v6 = 1;
        if (v2_0 == null) {
            AB.Nu0.d0(v9_1);
            Boolean v9_3 = ((android.app.Activity) this.b);
            AB.uw0.I(v9_3, "activity");
            if (!AB.Rv2.u(v9_3).b(v3_0)) {
                v0_2.d = this;
                v0_2.h = 1;
                v9_1 = this.m(v0_2);
                if (v9_1 != v1_1) {
                    v2_1 = this;
                    Boolean v9_8 = ((Number) v9_1).intValue();
                    AB.G6 v2_3 = ((android.app.Activity) v2_1.b);
                    AB.uw0.I(v2_3, "activity");
                    if (!AB.Rv2.u(v2_3).b(v3_0)) {
                        v0_2.d = 0;
                        v0_2.e = v9_8;
                        v0_2.h = 2;
                        Boolean v0_3 = AB.G6.a.a(v0_2);
                        if (v0_3 != v1_1) {
                            v0_4 = v9_8;
                            v9_1 = v0_3;
                            if (((Boolean) v9_1).booleanValue()) {
                                if (v0_4 <= null) {
                                    v6 = 0;
                                }
                                return Boolean.valueOf(v6);
                            }
                        } else {
                            return v1_1;
                        }
                    }
                } else {
                    return v1_1;
                }
            } else {
                return Boolean.FALSE;
            }
        } else {
            if (v2_0 == 1) {
                v2_1 = v0_2.d;
                AB.Nu0.d0(v9_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v0_4 = v0_2.e;
                    AB.Nu0.d0(v9_1);
                }
            }
        }
        return Boolean.FALSE;
    }

    public Object I(AB.GG p9)
    {
        Boolean v0_2;
        if (!(p9 instanceof AB.l5)) {
            v0_2 = new AB.l5(this, p9);
        } else {
            v0_2 = ((AB.l5) p9);
            AB.I5 v1_2 = ((AB.l5) p9).h;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((AB.l5) p9).h = (v1_2 - -2147483648);
            }
        }
        AB.I5 v1_3;
        Boolean v0_4;
        Boolean v9_1 = v0_2.f;
        AB.I5 v1_1 = AB.AH.a;
        AB.I5 v2_0 = v0_2.h;
        boolean v3_0 = 1;
        if (v2_0 == null) {
            AB.Nu0.d0(v9_1);
            Boolean v9_3 = ((android.app.Activity) this.b);
            AB.uw0.I(v9_3, "activity");
            if (!AB.Rv2.u(v9_3).b(AB.AP0.a)) {
                Boolean v9_6 = AB.H5.a();
                AB.I5 v2_4 = v9_6.a(AB.L5.c);
                AB.n5 v4_1 = new AB.n5(this, v9_6, v2_4, 0);
                v0_2.d = v9_6;
                v0_2.e = v2_4;
                v0_2.h = 1;
                Boolean v0_3 = AB.nv0.P(120000, v4_1, v0_2);
                if (v0_3 != v1_1) {
                    v1_3 = v2_4;
                    v0_4 = v9_6;
                    v9_1 = v0_3;
                } else {
                    return v1_1;
                }
            } else {
                return Boolean.TRUE;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v1_3 = v0_2.e;
                v0_4 = v0_2.d;
                AB.Nu0.d0(v9_1);
            }
        }
        Boolean v9_10 = ((Boolean) v9_1);
        if (v9_10 == null) {
            v0_4.f(v1_3, 1);
        }
        if (v9_10 != null) {
            v3_0 = v9_10.booleanValue();
        }
        return Boolean.valueOf(v3_0);
    }

    public void J(float p2, float p3)
    {
        ((AB.qf) this.b).x().m(p2, p3);
        return;
    }

    public void K(AB.c12 p6)
    {
        AB.uw0.I(p6, "newState");
        do {
            boolean v3_1;
            int v0_4 = ((AB.g12) this.b);
            Object v1 = v0_4.getValue();
            AB.c12 v2_0 = ((AB.c12) v1);
            if (!(v2_0 instanceof AB.fy1)) {
                v3_1 = AB.uw0.A(v2_0, AB.mg2.b);
            } else {
                v3_1 = 1;
            }
            if (!v3_1) {
                if (!(v2_0 instanceof AB.EK)) {
                    if (!(v2_0 instanceof AB.Se0)) {
                        throw new AB.SA(0);
                    }
                } else {
                    if (p6.a > v2_0.a) {
                        v2_0 = p6;
                    }
                }
            }
        } while(!v0_4.h(v1, v2_0));
        return;
    }

    public Object a(AB.gS1 p2, AB.L7 p3)
    {
        AB.Bg2 v2_1 = ((AB.uN) this.b).d(p2, p3);
        if (v2_1 != AB.AH.a) {
            return AB.Bg2.a;
        } else {
            return v2_1;
        }
    }

    public void b(AB.SU0 p3, boolean p4)
    {
        if ((p3 instanceof AB.I22)) {
            p3.j().c(0);
        }
        AB.nV0 v0_4 = ((AB.t4) this.b).e;
        if (v0_4 != null) {
            v0_4.b(p3, p4);
        }
        return;
    }

    public void c(AB.XH p2)
    {
        this.b = p2;
        android.util.Log.isLoggable("FirebaseCrashlytics", 3);
        return;
    }

    public Object d(AB.aM1 p7, Float p8, Float p9, AB.fY1 p10, AB.iY1 p11)
    {
        AB.tc v7_1 = AB.nY1.a(p7, p8.floatValue(), AB.Dr2.a(28, 0, p9.floatValue()), ((AB.tO) this.b), p10, p11);
        if (v7_1 != AB.AH.a) {
            v7_1 = ((AB.tc) v7_1);
        }
        return v7_1;
    }

    public Object e(java.util.List p2, AB.tE1 p3)
    {
        return ((AB.uN) this.b).e(p2, p3);
    }

    public boolean f(AB.SU0 p4)
    {
        AB.nV0 v0_1 = ((AB.t4) this.b);
        boolean v2 = 0;
        if (p4 != v0_1.c) {
            ((AB.I22) p4).getItem().getClass();
            v0_1.getClass();
            AB.nV0 v0_2 = v0_1.e;
            if (v0_2 != null) {
                v2 = v0_2.f(p4);
            }
            return v2;
        } else {
            return 0;
        }
    }

    public Object g(String p1, String p2, java.util.List p3, AB.CE1 p4)
    {
        return ((AB.uN) this.b).a(p1, p3, p4);
    }

    public void h(AB.Gz0 p2)
    {
        if (!p2.I()) {
            AB.Xu0.b("DepthSortedSet.add called on an unattached node");
        }
        ((AB.eZ1) this.b).add(p2);
        return;
    }

    public void i(android.os.Bundle p5, String p6)
    {
        AB.XH v1_1 = ((AB.XH) this.b);
        try {
            if (v1_1 != null) {
                AB.TH v2_4 = new StringBuilder("$A$:");
                v2_4.append(AB.nl0.G(p5, p6));
                AB.rv v5_1 = v2_4.toString();
                AB.WH v6_1 = v1_1.a;
                long v0_2 = (System.currentTimeMillis() - v6_1.d);
                AB.WH v6_2 = v6_1.g;
                v6_2.getClass();
                v6_2.e.P(new AB.TH(v6_2, v0_2, v5_1));
            }
        } catch (org.json.JSONException) {
        }
        return;
    }

    public void j(int p1, AB.z1 p2, String p3, android.os.Bundle p4)
    {
        return;
    }

    public Object k()
    {
        String v2_2 = ((reflect.Constructor) this.b);
        try {
            IllegalAccessException v0_2 = v2_2.newInstance(0);
            return v0_2;
        } catch (reflect.InvocationTargetException v3_1) {
            StringBuilder v5_3 = new StringBuilder("Failed to invoke constructor \'");
            v5_3.append(AB.Xz1.b(v2_2));
            v5_3.append(v0_2);
            throw new RuntimeException(v5_3.toString(), v3_1);
        } catch (reflect.InvocationTargetException v3_0) {
            StringBuilder v5_1 = new StringBuilder("Failed to invoke constructor \'");
            v5_1.append(AB.Xz1.b(v2_2));
            v5_1.append(v0_2);
            throw new RuntimeException(v5_1.toString(), v3_0.getCause());
        } catch (IllegalAccessException v0_3) {
            throw new RuntimeException("Unexpected IllegalAccessException occurred (Gson 2.11.0). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", v0_3);
        }
    }

    public void l(android.os.Bundle p4)
    {
        ((AB.l7) ((AB.k7) this.b)).a("clx", "_ae", p4);
        return;
    }

    public Object m(AB.GG p11)
    {
        Integer v0_3;
        if (!(p11 instanceof AB.f5)) {
            v0_3 = new AB.f5(this, p11);
        } else {
            v0_3 = ((AB.f5) p11);
            AB.AH v1_2 = ((AB.f5) p11).g;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((AB.f5) p11).g = (v1_2 - -2147483648);
            }
        }
        long v4;
        Object v11_2;
        Object v11_1 = v0_3.e;
        AB.AH v1_1 = AB.AH.a;
        long v2_0 = v0_3.g;
        if (v2_0 == 0) {
            AB.Nu0.d0(v11_1);
            v4 = android.os.SystemClock.elapsedRealtime();
            v11_2 = AB.G6.f();
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v4 = v0_3.d;
                AB.Nu0.d0(v11_1);
                v11_2 = AB.G6.f();
            }
        }
        if ((v11_2 > null) || ((android.os.SystemClock.elapsedRealtime() - v4) >= 4000)) {
            return new Integer(v11_2);
        } else {
            v0_3.d = v4;
            v0_3.g = 1;
            if (AB.rO.Y(50, v0_3) != v1_1) {
            } else {
                return v1_1;
            }
        }
    }

    public Object n(AB.GG p9)
    {
        String v0_2;
        if (!(p9 instanceof AB.g5)) {
            v0_2 = new AB.g5(this, p9);
        } else {
            v0_2 = ((AB.g5) p9);
            AB.AH v1_2 = ((AB.g5) p9).f;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((AB.g5) p9).f = (v1_2 - -2147483648);
            }
        }
        Boolean v9_1 = v0_2.d;
        AB.AH v1_1 = AB.AH.a;
        int v2_0 = v0_2.f;
        if (v2_0 == 0) {
            AB.Nu0.d0(v9_1);
            Boolean v9_3 = ((android.app.Activity) this.b);
            AB.uw0.I(v9_3, "activity");
            if (!AB.Rv2.u(v9_3).b(AB.AP0.a)) {
                Boolean v9_8 = new AB.i5(this, 0);
                v0_2.f = 1;
                v9_1 = AB.nv0.P((((long) AB.G6.f()) * 1000), v9_8, v0_2);
                if (v9_1 == v1_1) {
                    return v1_1;
                }
            } else {
                return Boolean.FALSE;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                AB.Nu0.d0(v9_1);
            }
        }
        Boolean v9_13;
        Boolean v9_12 = ((Boolean) v9_1);
        if (v9_12 == null) {
            v9_13 = 0;
        } else {
            v9_13 = v9_12.booleanValue();
        }
        return Boolean.valueOf(v9_13);
    }

    public void o(float p8, float p9, float p10, float p11, int p12)
    {
        ((AB.qf) this.b).x().l(p8, p9, p10, p11, p12);
        return;
    }

    public AB.z1 p(int p1)
    {
        return 0;
    }

    public AB.z1 q(int p1)
    {
        return 0;
    }

    public com.mod.ad.config.AdConfig r(AB.Ps0 p11)
    {
        AB.uw0.I(p11, "placement");
        int v0_1 = AB.PA1.c().b(p11.b);
        if (AB.r22.s0(v0_1)) {
            v0_1 = 0;
        }
        if (v0_1 != 0) {
            try {
                int v0_3 = ((com.mod.ad.config.RemoteAdPlacementConfig) ((AB.qm0) ((AB.G42) this.b).getValue()).a(com.mod.ad.config.RemoteAdPlacementConfig, v0_1));
            } catch (Exception) {
                v0_3 = 0;
            }
            if (v0_3 != 0) {
                if ((!AB.r22.s0(v0_3.getAdId())) || (!AB.r22.s0(v0_3.getAd_url()))) {
                    com.mod.ad.config.AdConfig v1_8 = new com.mod.ad.config.AdConfig;
                    v1_8(p11.a, v0_3.getShowTimesDaily(), v0_3.getIntervalInMin(), (v0_3.getMaxWaitTimeMs() / 1000), new com.mod.ad.config.IDInfo("mv", AB.y22.Y(v0_3.getAdId(), "/", "@")), v0_3.getAd_url());
                    return v1_8;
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

    public AB.c12 s()
    {
        return ((AB.c12) ((AB.g12) this.b).getValue());
    }

    public AB.d12 t()
    {
        AB.fg1 v0_1;
        AB.fg1 v0_0 = AB.q90.a();
        if (v0_0.c() != 1) {
            AB.fg1 v1_2 = AB.km1.j(Boolean.FALSE, AB.if1.r);
            v0_0.h(new AB.HQ(v1_2, this));
            v0_1 = v1_2;
        } else {
            v0_1 = new AB.au0(1);
        }
        return v0_1;
    }

    public String toString()
    {
        switch (this.a) {
            case 26:
                return ((AB.eZ1) this.b).toString();
            default:
                return super.toString();
        }
    }

    public void u(float p10, float p11, float p12, float p13)
    {
        AB.qf v0_1 = ((AB.qf) this.b);
        AB.nw v1 = v0_1.x();
        long v12_8 = ((((long) Float.floatToRawIntBits((Float.intBitsToFloat(((int) (v0_1.I() & 4294967295))) - (p13 + p11)))) & 4294967295) | (((long) Float.floatToRawIntBits((Float.intBitsToFloat(((int) (v0_1.I() >> 32))) - (p12 + p10)))) << 32));
        if ((Float.intBitsToFloat(((int) (v12_8 >> 32))) < 0) || (Float.intBitsToFloat(((int) (v12_8 & 4294967295))) < 0)) {
            AB.Wu0.a("Width and height must be greater than or equal to zero");
        }
        v0_1.Z(v12_8);
        v1.m(p10, p11);
        return;
    }

    public void v(AB.Um p11, Thread p12, Throwable p13)
    {
        AB.WH v0_1 = ((AB.WH) this.b);
        java.util.Objects.toString(p13);
        p12.getName();
        android.util.Log.isLoggable("FirebaseCrashlytics", 3);
        AB.rv v8 = v0_1.e;
        AB.RH v9 = new AB.RH;
        v9(v0_1, System.currentTimeMillis(), p13, p12, p11);
        try {
            AB.Uh2.a(v8.Q(v9));
        } catch (Exception) {
        }
        return;
    }

    public Object w(AB.Hz2 p1)
    {
        return ((java.util.concurrent.Callable) this.b).call();
    }

    public boolean x(int p1, int p2, android.os.Bundle p3)
    {
        return 0;
    }

    public Object y(AB.GG p10)
    {
        String v0_2;
        if (!(p10 instanceof AB.j5)) {
            v0_2 = new AB.j5(this, p10);
        } else {
            v0_2 = ((AB.j5) p10);
            AB.AH v1_2 = ((AB.j5) p10).g;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((AB.j5) p10).g = (v1_2 - -2147483648);
            }
        }
        AB.nl0 v2_1;
        Object v10_1 = v0_2.e;
        AB.AH v1_1 = AB.AH.a;
        AB.nl0 v2_0 = v0_2.g;
        AB.Bg2 v3_0 = AB.Bg2.a;
        if (v2_0 == null) {
            AB.Nu0.d0(v10_1);
            v0_2.d = this;
            v0_2.g = 1;
            v10_1 = this.I(v0_2);
            if (v10_1 != v1_1) {
                v2_1 = this;
                if (!((Boolean) v10_1).booleanValue()) {
                    android.app.Activity v6_2 = ((android.app.Activity) v2_1.b);
                    AB.f0 v7_1 = new AB.f0(1, v2_1);
                    v0_2.d = v2_1;
                    v0_2.g = 2;
                    v10_1 = AB.C5.a.b(v6_2, v7_1, v0_2);
                    if (v10_1 != v1_1) {
                        if (((Boolean) v10_1).booleanValue()) {
                            v0_2.d = 0;
                            v0_2.g = 3;
                            if (v2_1.I(v0_2) == v1_1) {
                                return v1_1;
                            }
                        }
                    } else {
                        return v1_1;
                    }
                } else {
                    return v3_0;
                }
            } else {
                return v1_1;
            }
        } else {
            if (v2_0 == 1) {
                v2_1 = v0_2.d;
                AB.Nu0.d0(v10_1);
            } else {
                if (v2_0 == 2) {
                    v2_1 = v0_2.d;
                    AB.Nu0.d0(v10_1);
                } else {
                    if (v2_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        AB.Nu0.d0(v10_1);
                    }
                }
            }
        }
        return v3_0;
    }

    public org.json.JSONObject z()
    {
        android.util.Log.isLoggable("FirebaseCrashlytics", 3);
        java.io.FileInputStream v0_2 = 0;
        try {
            java.io.FileInputStream v3_0;
            String v2_2 = ((java.io.File) this.b);
        } catch (Exception) {
            java.io.FileInputStream v1_2 = 0;
            AB.xA.c0(v1_2);
            return v0_2;
        } catch (java.io.FileInputStream v1_3) {
            v1_2 = 0;
            java.io.FileInputStream v0_1 = v1_3;
            AB.xA.c0(v1_2);
            throw v0_1;
        } catch (Exception) {
        }
        if (!v2_2.exists()) {
            android.util.Log.isLoggable("FirebaseCrashlytics", 2);
            v3_0 = 0;
        } else {
            v1_2 = new java.io.FileInputStream(v2_2);
            try {
                v3_0 = new org.json.JSONObject(AB.xA.K0(v1_2));
                v0_2 = v1_2;
            } catch (java.io.FileInputStream v0_1) {
            }
        }
        AB.xA.c0(v0_2);
        v0_2 = v3_0;
        return v0_2;
    }
}
