// class: LAB/aM;
// dex: classes2.dex
// decompiled with androguard 4.1.4 DecompilerDAD

package AB;
public final class aM extends AB.p42 implements AB.wk0 {
    public final synthetic int e;
    public int f;
    public final synthetic Object g;
    public Object h;
    public Object i;
    public final synthetic Object j;

    public aM(AB.DT p2, AB.me p3, AB.DG p4)
    {
        this.e = 10;
        this.g = p2;
        this.j = p3;
        super(1, p4);
        return;
    }

    public aM(AB.iM p2, AB.pH p3, AB.zk0 p4, AB.DG p5)
    {
        this.e = 1;
        this.g = p2;
        this.i = p3;
        this.j = p4;
        super(1, p5);
        return;
    }

    public synthetic aM(Object p1, Object p2, java.io.Serializable p3, AB.DG p4, int p5)
    {
        this.e = p5;
        this.i = p1;
        this.g = p2;
        this.j = p3;
        super(1, p4);
        return;
    }

    public synthetic aM(Object p1, Object p2, Object p3, Object p4, AB.DG p5, int p6)
    {
        this.e = p6;
        this.h = p1;
        this.i = p2;
        this.g = p3;
        this.j = p4;
        super(1, p5);
        return;
    }

    public final Object a(Object p9)
    {
        switch (this.e) {
            case 0:
                Object v9_15 = new AB.aM;
                v9_15(((AB.Pz1) this.i), ((AB.iM) this.g), ((AB.Nz1) this.j), ((AB.DG) p9), 0);
                return v9_15.s(AB.Bg2.a);
            case 1:
                return new AB.aM(((AB.iM) this.g), ((AB.pH) this.i), ((AB.zk0) this.j), ((AB.DG) p9)).s(AB.Bg2.a);
            case 2:
                Object v9_9 = new AB.aM;
                v9_9(((AB.uP) this.h), ((String) this.i), ((AB.j90) this.g), ((String) this.j), ((AB.DG) p9), 2);
                return v9_9.s(AB.Bg2.a);
            case 3:
                Object v9_7 = new AB.aM;
                v9_7(((AB.r60) this.h), ((String) this.i), ((String) this.g), ((AB.V30) this.j), ((AB.DG) p9), 3);
                return v9_7.s(AB.Bg2.a);
            case 4:
                Object v9_5 = new AB.aM;
                v9_5(((AB.r60) this.h), ((String) this.i), ((AB.kb1) this.g), ((AB.V30) this.j), ((AB.DG) p9), 4);
                return v9_5.s(AB.Bg2.a);
            case 5:
                Object v9_3 = new AB.aM;
                v9_3(((com.community.newroom.MainActivity) this.h), ((AB.m40) this.i), ((AB.V30) this.g), ((AB.sb1) this.j), ((AB.DG) p9), 5);
                return v9_3.s(AB.Bg2.a);
            case 6:
                Object v9_1 = new AB.aM;
                v9_1(((AB.HM0) this.h), ((AB.m40) this.i), ((String) this.g), ((AB.sb1) this.j), ((AB.DG) p9), 6);
                return v9_1.s(AB.Bg2.a);
            case 7:
                Object v9_27 = new AB.aM;
                v9_27(((AB.HM0) this.i), ((String) this.g), ((AB.vM0) this.j), ((AB.DG) p9), 7);
                return v9_27.s(AB.Bg2.a);
            case 8:
                Object v9_25 = new AB.aM;
                v9_25(((AB.tU0) this.h), ((String) this.i), ((AB.ZS0) this.g), ((String) this.j), ((AB.DG) p9), 8);
                return v9_25.s(AB.Bg2.a);
            case 9:
                Object v9_22 = new AB.aM;
                v9_22(((AB.tU0) this.h), ((AB.XT0) this.i), ((AB.XR0) this.g), ((String) this.j), ((AB.DG) p9), 9);
                return v9_22.s(AB.Bg2.a);
            case 10:
                return new AB.aM(((AB.DT) this.g), ((AB.me) this.j), ((AB.DG) p9)).s(AB.Bg2.a);
            case 11:
                Object v9_23 = new AB.aM;
                v9_23(((AB.v00) this.h), ((AB.AD1) this.i), ((String) this.g), ((Exception) this.j), ((AB.DG) p9), 11);
                return v9_23.s(AB.Bg2.a);
            default:
                Object v9_18 = new AB.aM;
                v9_18(((com.community.newroom.data.resolver.ResolverJavascriptBridge) this.h), ((String) this.i), ((AB.NA) this.g), ((AB.zH) this.j), ((AB.DG) p9), 12);
                return v9_18.s(AB.Bg2.a);
        }
    }

    public final Object s(Object p42)
    {
        AB.m40 v0_0 = "";
        int v7_3 = AB.Bg2.a;
        int v3_5 = 0;
        int v4_14 = this.j;
        AB.m40 v11_1 = AB.AH.a;
        AB.XT0 v8_0 = this.g;
        switch (this.e) {
            case 0:
                AB.m40 v2_24;
                AB.m40 v0_76;
                AB.m40 v0_70;
                AB.XT0 v5_17;
                AB.m40 v0_68 = this.f;
                int v4_13 = ((AB.Nz1) v4_14);
                int v3_14 = ((AB.Pz1) this.i);
                AB.XT0 v8_12 = ((AB.iM) v8_0);
                try {
                    if (v0_68 == null) {
                        AB.Nu0.d0(p42);
                        this.h = v3_14;
                        this.f = 1;
                        v0_70 = v8_12.g(this);
                        if (v0_70 != v11_1) {
                            v5_17 = v3_14;
                            v5_17.a = v0_70;
                            AB.m40 v0_75 = v8_12.e();
                            this.h = v4_13;
                            this.f = 2;
                            v0_76 = v0_75.a();
                            if (v0_76 != v11_1) {
                                v2_24 = v4_13;
                                v2_24.a = ((Number) v0_76).intValue();
                            } else {
                                v7_3 = v11_1;
                            }
                        }
                    } else {
                        if (v0_68 == 1) {
                            AB.m40 v0_73 = ((AB.Pz1) ((java.io.Serializable) this.h));
                            AB.Nu0.d0(p42);
                            v5_17 = v0_73;
                            v0_70 = p42;
                        } else {
                            if (v0_68 == 2) {
                                AB.m40 v0_79 = ((AB.Nz1) ((java.io.Serializable) this.h));
                                AB.Nu0.d0(p42);
                                v2_24 = v0_79;
                                v0_76 = p42;
                            } else {
                                if (v0_68 != 3) {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                } else {
                                    v4_13 = ((AB.Nz1) ((java.io.Serializable) this.h));
                                    AB.Nu0.d0(p42);
                                    AB.m40 v0_81 = p42;
                                    v4_13.a = ((Number) v0_81).intValue();
                                }
                            }
                        }
                    }
                } catch (AB.JH) {
                    AB.m40 v0_80 = v3_14.a;
                    this.h = v4_13;
                    this.f = 3;
                    v0_81 = v8_12.h(v0_80, 1, this);
                    if (v0_81 != v11_1) {
                    }
                }
                return v7_3;
            case 1:
                AB.m40 v2_23;
                AB.m40 v0_65;
                AB.m40 v0_58;
                AB.m40 v0_57;
                AB.m40 v0_56 = this.f;
                AB.XT0 v8_11 = ((AB.iM) v8_0);
                if (v0_56 == null) {
                    AB.Nu0.d0(p42);
                    this.f = 1;
                    v0_57 = AB.iM.d(v8_11, 1, this);
                    if (v0_57 != v11_1) {
                        v0_58 = ((AB.EK) v0_57);
                        AB.XT0 v5_16 = new AB.cM(((AB.zk0) v4_14), v0_58, 0);
                        this.h = v0_58;
                        this.f = 2;
                        v2_23 = AB.rf2.n0(((AB.pH) this.i), v5_16, this);
                        if (v2_23 != v11_1) {
                            int v3_12;
                            int v3_11 = v0_58.b;
                            if (v3_11 == 0) {
                                v3_12 = 0;
                            } else {
                                v3_12 = v3_11.hashCode();
                            }
                            if (v3_12 != v0_58.c) {
                                throw new IllegalStateException("Data in DataStore was mutated but DataStore is only compatible with Immutable types.");
                            } else {
                                if (AB.uw0.A(v0_58.b, v2_23)) {
                                    v11_1 = v2_23;
                                } else {
                                    this.h = v2_23;
                                    this.f = 3;
                                    if (v8_11.h(v2_23, 1, this) != v11_1) {
                                        v0_65 = v2_23;
                                        v11_1 = v0_65;
                                    }
                                }
                            }
                        }
                    }
                } else {
                    if (v0_56 == 1) {
                        AB.Nu0.d0(p42);
                        v0_57 = p42;
                    } else {
                        if (v0_56 == 2) {
                            v0_58 = ((AB.EK) this.h);
                            AB.Nu0.d0(p42);
                            v2_23 = p42;
                        } else {
                            if (v0_56 != 3) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                v0_65 = this.h;
                                AB.Nu0.d0(p42);
                            }
                        }
                    }
                }
                return v11_1;
            case 2:
                AB.m40 v0_52;
                AB.m40 v0_45 = this.f;
                if (v0_45 == null) {
                    AB.Nu0.d0(p42);
                    boolean v1_28 = ((AB.uP) this.h).a;
                    int v3_10 = new AB.I3;
                    AB.XT0 v8_9 = ((AB.j90) v8_0);
                    v3_10(((String) this.i), 0, 0, v8_9.a, new Integer(v8_9.c), ((String) v4_14), 0, 0, 0, 0, 0, 0, 0, 8134);
                    this.f = 1;
                    v1_28.getClass();
                    v0_52 = AB.me.t(v1_28, AB.Bz.d0(new String[] {"email", "verify"})), v3_10, AB.A3.Companion.serializer(), 0, 0, 0, this, 56);
                    if (v0_52 != v11_1) {
                        v11_1 = v0_52;
                    }
                } else {
                    if (v0_45 != 1) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        AB.Nu0.d0(p42);
                        v0_52 = p42;
                    }
                }
                return v11_1;
            case 3:
                AB.m40 v0_42;
                AB.m40 v0_39 = this.f;
                if (v0_39 == null) {
                    AB.Nu0.d0(p42);
                    this.f = 1;
                    v0_42 = AB.r60.u(((AB.r60) this.h), ((String) this.i), ((String) v8_0), ((AB.V30) v4_14), 0, this, 24);
                    if (v0_42 != v11_1) {
                        v11_1 = v0_42;
                    }
                } else {
                    if (v0_39 != 1) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        AB.Nu0.d0(p42);
                        v0_42 = p42;
                    }
                }
                return v11_1;
            case 4:
                AB.m40 v0_36;
                AB.m40 v0_33 = this.f;
                if (v0_33 == null) {
                    AB.Nu0.d0(p42);
                    AB.XT0 v8_8 = ((AB.kb1) v8_0);
                    this.f = 1;
                    v0_36 = AB.r60.u(((AB.r60) this.h), ((String) this.i), v8_8.b, ((AB.V30) v4_14), 0, this, 24);
                    if (v0_36 != v11_1) {
                        v11_1 = v0_36;
                    }
                } else {
                    if (v0_33 != 1) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        AB.Nu0.d0(p42);
                        v0_36 = p42;
                    }
                }
                return v11_1;
            case 5:
                AB.m40 v0_30;
                boolean v1_16 = this.f;
                if (!v1_16) {
                    AB.Nu0.d0(p42);
                    boolean v1_21 = ((AB.tD1) ((com.community.newroom.MainActivity) this.h).Z.getValue());
                    AB.XT0 v8_7 = ((AB.V30) v8_0);
                    if (v8_7 != null) {
                        v3_5 = v8_7.a;
                    }
                    if (v3_5 != 0) {
                        v0_0 = v3_5;
                    }
                    this.f = 1;
                    v0_30 = v1_21.a(((AB.m40) this.i), v0_0, ((AB.sb1) v4_14), this);
                    if (v0_30 != v11_1) {
                        v11_1 = v0_30;
                    }
                } else {
                    if (v1_16 != 1) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        AB.Nu0.d0(p42);
                        v0_30 = p42;
                    }
                }
                return v11_1;
            case 6:
                AB.m40 v0_27;
                AB.m40 v0_24 = this.f;
                if (v0_24 == null) {
                    AB.Nu0.d0(p42);
                    int v14_3 = ((AB.HM0) this.h);
                    AB.m40 v0_26 = v14_3.d;
                    this.f = 1;
                    AB.m40 v2_8 = new AB.PL0;
                    v2_8(((AB.m40) this.i), v14_3, ((AB.sb1) v4_14), ((String) v8_0), v0_26, 0, 0);
                    v0_27 = AB.rf2.n0(AB.JQ.c, v2_8, this);
                    if (v0_27 != v11_1) {
                        v11_1 = v0_27;
                    }
                } else {
                    if (v0_24 != 1) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        AB.Nu0.d0(p42);
                        v0_27 = p42;
                    }
                }
                return v11_1;
            case 7:
                AB.m40 v0_15;
                AB.m40 v0_21;
                AB.m40 v0_14;
                AB.m40 v2_3;
                AB.m40 v0_13 = this.f;
                int v7_6 = ((AB.HM0) this.i);
                AB.XT0 v8_5 = ((String) v8_0);
                if (v0_13 == null) {
                    AB.Nu0.d0(p42);
                    this.f = 1;
                    v0_14 = AB.HM0.b(v7_6, v8_5, this);
                    if (v0_14 != v11_1) {
                        AB.XT0 v5_9;
                        v0_15 = ((AB.TD1) v0_14);
                        if (v0_15 == null) {
                            v5_9 = 0;
                        } else {
                            v5_9 = v0_15.m;
                        }
                        this.h = v0_15;
                        this.f = 2;
                        v2_3 = ((AB.vM0) v4_14).p(v5_9, this);
                        if (v2_3 != v11_1) {
                            AB.m40 v2_4 = ((AB.Ge) v2_3);
                            if (!(v2_4 instanceof AB.Fe)) {
                                if (!(v2_4 instanceof AB.Ee)) {
                                    throw new AB.SA();
                                } else {
                                    v11_1 = v2_4;
                                }
                            } else {
                                AB.m40 v2_7 = ((AB.m40) ((AB.Fe) v2_4).a);
                                this.h = 0;
                                this.f = 3;
                                v0_21 = AB.HM0.f(v7_6, v8_5, v2_7, v0_15, this);
                                if (v0_21 != v11_1) {
                                    v11_1 = new AB.Fe(v0_21);
                                }
                            }
                        }
                    }
                } else {
                    if (v0_13 == 1) {
                        AB.Nu0.d0(p42);
                        v0_14 = p42;
                    } else {
                        if (v0_13 == 2) {
                            v0_15 = ((AB.TD1) this.h);
                            AB.Nu0.d0(p42);
                            v2_3 = p42;
                        } else {
                            if (v0_13 != 3) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                AB.Nu0.d0(p42);
                                v0_21 = p42;
                            }
                        }
                    }
                }
                return v11_1;
            case 8:
                AB.m40 v0_9;
                AB.m40 v0_8;
                AB.m40 v0_10;
                AB.m40 v0_6 = this.f;
                boolean v1_8 = ((String) this.i);
                int v3_3 = ((AB.tU0) this.h);
                if (v0_6 == null) {
                    AB.Nu0.d0(p42);
                    v3_3.m();
                    this.f = 1;
                    v0_8 = v3_3.c.s(v1_8, ((AB.ZS0) v8_0), this);
                    if (v0_8 != v11_1) {
                        v0_9 = ((AB.zS0) v0_8);
                        AB.XT0 v5_7 = (v0_9 instanceof AB.yS0);
                        int v4_2 = ((String) v4_14);
                        if ((v5_7 != null) && (AB.uw0.A(v3_3.l, v4_2))) {
                            do {
                                AB.WT0 v6_15 = v3_3.j;
                                int v7_4 = v6_15.getValue();
                            } while(!v6_15.h(v7_4, AB.XT0.a(((AB.XT0) v7_4), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 268433407)));
                            AB.tU0.f(v3_3, v1_8);
                        }
                        if ((v5_7 == null) || (!AB.uw0.A(v3_3.l, v4_2))) {
                            v11_1 = v0_9;
                        } else {
                            this.f = 2;
                            v0_10 = v3_3.u(v1_8, this);
                            if (v0_10 != v11_1) {
                                v0_9 = ((AB.zS0) v0_10);
                            }
                        }
                    }
                } else {
                    if (v0_6 == 1) {
                        AB.Nu0.d0(p42);
                        v0_8 = p42;
                    } else {
                        if (v0_6 != 2) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            AB.Nu0.d0(p42);
                            v0_10 = p42;
                        }
                    }
                }
                return v11_1;
            case 9:
                boolean v1_2;
                boolean v1_0 = this.f;
                AB.m40 v2_1 = ((AB.tU0) this.h);
                if (!v1_0) {
                    AB.Nu0.d0(p42);
                    boolean v1_1 = v2_1.c;
                    AB.XT0 v5_1 = ((AB.XT0) this.i);
                    int v7_0 = ((AB.XR0) v8_0).a;
                    this.f = 1;
                    v1_2 = v1_1.d(v5_1.d, v5_1.e, v7_0, this);
                    if (v1_2 != v11_1) {
                        v11_1 = ((AB.zS0) v1_2);
                        if (AB.uw0.A(v2_1.l, ((String) v4_14))) {
                            v2_1.n(1);
                            do {
                                String v16_0;
                                boolean v1_5 = v2_1.j;
                                int v4_1 = v1_5.getValue();
                                AB.XT0 v12_1 = ((AB.XT0) v4_1);
                                AB.XT0 v5_3 = (v11_1 instanceof AB.yS0);
                                if (v5_3 == null) {
                                    v16_0 = v12_1.d;
                                } else {
                                    v16_0 = "";
                                }
                                AB.WT0 v6_5 = ((AB.VS0) v2_1.c.getState().getValue()).w;
                                if (v6_5 == null) {
                                    v6_5 = v12_1.k;
                                }
                                AB.WT0 v6_7;
                                if (!(v11_1 instanceof AB.xS0)) {
                                    v6_7 = 0;
                                } else {
                                    v6_7 = ((AB.xS0) v11_1);
                                }
                                AB.WT0 v6_9;
                                if (v6_7 == null) {
                                    v6_9 = 0;
                                } else {
                                    v6_9 = v6_7.a;
                                }
                                if ((!(v6_9 instanceof AB.HP0)) || (((AB.HP0) v6_9).a != 430004)) {
                                    AB.WT0 v6_12 = v12_1.A;
                                } else {
                                    v6_12 = AB.WT0.e;
                                }
                            } while(!v1_5.h(v4_1, AB.XT0.a(v12_1, 0, 0, 0, v16_0, 0, 0, 0, 0, 0, 0, v6_5, 0, v5_3, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v6_12, 0, 201321463)));
                        }
                    }
                } else {
                    if (v1_0 != 1) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        AB.Nu0.d0(p42);
                        v1_2 = p42;
                    }
                }
                return v11_1;
            case 10:
                AB.m40 v2_27;
                AB.m40 v0_97;
                boolean v1_32;
                AB.m40 v0_89 = this.f;
                if (v0_89 == null) {
                    AB.Nu0.d0(p42);
                    v1_32 = "https://api6.aoneroom.com";
                    this.h = "https://api6.aoneroom.com";
                    v0_97 = "<REDACTED-GATEWAY-SECRET>";
                    this.i = "<REDACTED-GATEWAY-SECRET>";
                    this.f = 1;
                    v2_27 = ((AB.DT) v8_0).z(this);
                    if (v2_27 != v11_1) {
                        AB.m40 v2_28 = ((AB.y01) v2_27);
                        int v3_15 = AB.lx0.d;
                        v2_28.getClass();
                        AB.uw0.I(v3_15, "json");
                        v11_1 = new AB.zF1(v1_32, v0_97, AB.ms2.o(v2_28.c(v3_15)), ((String) ((java.util.concurrent.atomic.AtomicReference) ((AB.me) v4_14).i.c).get()));
                    }
                } else {
                    if (v0_89 != 1) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v0_97 = ((String) this.i);
                        v1_32 = ((String) this.h);
                        AB.Nu0.d0(p42);
                        v2_27 = p42;
                    }
                }
                return v11_1;
            case 11:
                AB.m40 v0_3 = this.f;
                if (v0_3 == null) {
                    AB.Nu0.d0(p42);
                    AB.m40 v0_5 = ((AB.v00) this.h);
                    if (v0_5.b != 3) {
                        this.f = 2;
                        if (((AB.AD1) this.i).b(v0_5.d, this, ((String) this), ((Exception) this)) != v11_1) {
                            return v7_3;
                        }
                    } else {
                        AB.m40 v0_55;
                        this.f = 1;
                        int v13_3 = ((AB.AD1) this.i);
                        v13_3.getClass();
                        AB.XT0 v8_6 = ((String) v8_0);
                        if (AB.nm1.H(v8_6) != null) {
                            AB.nD1.a(v8_6);
                            AB.m40 v2_14 = new AB.vD1;
                            v2_14(v13_3, v8_6, v0_5.d, 0);
                            v0_55 = AB.JD1.a.b(v8_6, v2_14, this);
                            if (v0_55 != v11_1) {
                                v0_55 = v7_3;
                            }
                        }
                        if (v0_55 != v11_1) {
                            return v7_3;
                        }
                    }
                    v7_3 = v11_1;
                } else {
                    if ((v0_3 != 1) && (v0_3 != 2)) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        AB.Nu0.d0(p42);
                    }
                }
                return v7_3;
            default:
                AB.m40 v0_91 = this.f;
                try {
                    if (v0_91 == null) {
                        AB.Nu0.d0(p42);
                        AB.m40 v0_92 = new AB.iD1;
                        v0_92(1, 200, "", "", "", AB.R90.a, 0, "", 576);
                        com.community.newroom.data.resolver.ResolverJavascriptBridge.access$deliverResponse(((com.community.newroom.data.resolver.ResolverJavascriptBridge) this.h), ((String) this.i), v0_92);
                        AB.XT0 v8_13 = ((AB.NA) v8_0);
                        this.f = 1;
                        if (v8_13.z(this) == v11_1) {
                            v7_3 = v11_1;
                        }
                    } else {
                        if (v0_91 != 1) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            AB.Nu0.d0(p42);
                        }
                    }
                } catch (AB.m40 v0_96) {
                    AB.rf2.q(((AB.zH) v4_14), 0);
                    throw v0_96;
                }
                return v7_3;
        }
    }
}
