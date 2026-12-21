// class: LAB/Kd;
// dex: classes2.dex
// decompiled with androguard 4.1.4 DecompilerDAD

package AB;
public final class Kd extends AB.p42 implements AB.zk0 {
    public int e;
    public int f;
    public AB.ux g;
    public AB.Pz1 h;
    public AB.me i;
    public AB.Nz1 j;
    public AB.Pz1 k;
    public int l;
    public final synthetic java.util.ArrayList m;
    public final synthetic AB.St n;
    public final synthetic AB.Pz1 o;
    public final synthetic AB.me p;
    public final synthetic AB.Nz1 q;
    public final synthetic AB.Pz1 r;

    public Kd(java.util.ArrayList p1, AB.St p2, AB.Pz1 p3, AB.me p4, AB.Nz1 p5, AB.Pz1 p6, AB.DG p7)
    {
        this.m = p1;
        this.n = p2;
        this.o = p3;
        this.p = p4;
        this.q = p5;
        this.r = p6;
        super(2, p7);
        return;
    }

    public final Object p(Object p1, Object p2)
    {
        return ((AB.Kd) this.q(((AB.DG) p2), ((AB.zH) p1))).s(AB.Bg2.a);
    }

    public final AB.DG q(AB.DG p9, Object p10)
    {
        p10 = new AB.Kd;
        p10(this.m, this.n, this.o, this.p, this.q, this.r, p9);
        return p10;
    }

    public final Object s(Object p19)
    {
        AB.ux v11;
        AB.Pz1 v10_1;
        int v12_1;
        AB.Pz1 v7_1;
        AB.Nz1 v8_1;
        int v6_1;
        int v2_0;
        AB.me v9_1;
        AB.Fe v1_0 = AB.AH.a;
        int v2_2 = this.l;
        String v4_5 = 0;
        String v5_2 = 1;
        if (v2_2 == 0) {
            AB.Nu0.d0(p19);
            v11 = this.n;
            v6_1 = this.m.size();
            v2_0 = 0;
            v10_1 = this.o;
            v7_1 = this.r;
            v9_1 = this.p;
            v8_1 = this.q;
        } else {
            if (v2_2 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v2_0 = this.f;
                v6_1 = this.e;
                v7_1 = this.k;
                v8_1 = this.j;
                v9_1 = this.i;
                v10_1 = this.h;
                v11 = this.g;
                AB.Nu0.d0(p19);
                v12_1 = p19;
                boolean v13_3;
                int v12_4 = ((AB.Ge) ((AB.Rf1) v12_1).b);
                if (!(v12_4 instanceof AB.Fe)) {
                    v13_3 = v4_5;
                } else {
                    v13_3 = ((AB.Fe) v12_4);
                }
                boolean v13_5;
                if (!v13_3) {
                    v13_5 = v4_5;
                } else {
                    v13_5 = ((AB.Li1) v13_3.a);
                }
                int v3_3;
                if (v13_5) {
                    Class vtmp3 = v9_1.getClass();
                    int v12_7 = ((Iterable) v13_5.d).iterator();
                    int v14 = 0;
                    while (v12_7.hasNext()) {
                        int v15_3 = ((AB.Nk1) v12_7.next());
                        String v5_3 = v15_3.c;
                        AB.uw0.I(v5_3, "<this>");
                        try {
                            int v3_8 = new AB.Is0();
                            v3_8.g(v4_5, v5_3);
                            int v3_9 = v3_8.c();
                        } catch (IllegalArgumentException) {
                            v3_9 = v4_5;
                        }
                        if ((AB.y22.T(v15_3.a, "DASH")) && (!AB.r22.s0(v15_3.g))) {
                            String v4_10;
                            if (v3_9 == 0) {
                                v4_10 = 0;
                            } else {
                                v4_10 = v3_9.a;
                            }
                            if ((AB.uw0.A(v4_10, "https")) && ((!AB.uw0.A(v3_9.d, "macdn.aoneroom.com")) && (AB.y22.S(v3_9.b(), ".mpd", 0)))) {
                                int v3_2;
                                if (!AB.uw0.A(v3_9.d, "sacdn.hakunaymatata.com")) {
                                    v3_2 = 1;
                                } else {
                                    v3_2 = 2;
                                }
                                v14 = Math.max(v14, v3_2);
                            }
                        }
                        v4_5 = 0;
                    }
                    if ((v14 > v8_1.a) || (v7_1.a == null)) {
                        v7_1.a = v13_5;
                        v8_1.a = v14;
                    }
                    v3_3 = 1;
                    if (v14 >= 1) {
                        return new AB.Fe(v13_5);
                    }
                } else {
                    if (v10_1.a == null) {
                        int v12_0;
                        if (!(v12_4 instanceof AB.Ee)) {
                            v12_0 = v4_5;
                        } else {
                            v12_0 = ((AB.Ee) v12_4);
                        }
                        v10_1.a = v12_0;
                    }
                    v3_3 = v5_2;
                }
                v2_0 += v3_3;
                v5_2 = v3_3;
                v4_5 = 0;
            }
        }
        if (v2_0 >= v6_1) {
            return v4_5;
        } else {
            this.g = v11;
            this.h = v10_1;
            this.i = v9_1;
            this.j = v8_1;
            this.k = v7_1;
            this.e = v6_1;
            this.f = v2_0;
            this.l = v5_2;
            v12_1 = v11.u(this);
            if (v12_1 != v1_0) {
            } else {
                return v1_0;
            }
        }
    }
}
