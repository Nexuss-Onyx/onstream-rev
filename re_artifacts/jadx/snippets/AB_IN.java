// class: LAB/IN;
// dex: classes2.dex
// decompiled with androguard 4.1.4 DecompilerDAD

package AB;
public final class IN extends AB.p42 implements AB.wk0 {
    public final synthetic int e;
    public int f;
    public final synthetic String g;
    public final synthetic int h;
    public final synthetic Object i;

    public synthetic IN(Object p1, String p2, int p3, AB.DG p4, int p5)
    {
        this.e = p5;
        this.i = p1;
        this.g = p2;
        this.h = p3;
        super(1, p4);
        return;
    }

    public final Object a(Object p8)
    {
        switch (this.e) {
            case 0:
                Object v8_4 = new AB.IN;
                v8_4(((AB.JN) this.i), this.g, this.h, ((AB.DG) p8), 0);
                return v8_4.s(AB.Bg2.a);
            default:
                Object v8_2 = new AB.IN;
                v8_2(((AB.t01) this.i), this.g, this.h, ((AB.DG) p8), 1);
                return v8_2.s(AB.Bg2.a);
        }
    }

    public final Object s(Object p22)
    {
        switch (this.e) {
            case 0:
                AB.SA v1_5 = AB.AH.a;
                AB.Fe v2_8 = this.f;
                if (v2_8 == null) {
                    AB.Nu0.d0(p22);
                    AB.Fe v2_12 = ((AB.JN) this.i);
                    AB.XK v4_0 = v2_12.a;
                    AB.HN v5_1 = new AB.HN(v2_12, this.g, this.h, 0);
                    this.f = 1;
                    if (AB.qo1.n(v4_0, v5_1, this) != v1_5) {
                        v1_5 = AB.Bg2.a;
                    }
                } else {
                    if (v2_8 != 1) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        AB.Nu0.d0(p22);
                    }
                }
                return v1_5;
            default:
                AB.Fe v2_9;
                AB.SA v1_2 = AB.AH.a;
                AB.Fe v2_4 = this.f;
                if (v2_4 == null) {
                    AB.Nu0.d0(p22);
                    AB.Fe v2_6 = ((AB.t01) this.i);
                    this.f = 1;
                    AB.Fe v2_7 = v2_6.a;
                    v2_7.getClass();
                    boolean v3_1 = new AB.hd;
                    int v6_2 = AB.Bz.c0(new AB.Rf1("host", "moviebox.ph"));
                    AB.XK v4_4 = new AB.QU(this.g, this.h);
                    AB.HN v5_4 = v2_7.f;
                    v5_4.getClass();
                    AB.hd v22_1 = v3_1;
                    v3_1("POST", "/wefeed-mobile-bff/subject-api/detail-rec", v6_2, v5_4.c(AB.QU.Companion.serializer(), v4_4), AB.gd.c, 0, 0, AB.Q90.a, 0, 0, 0, 0, 0, 0, 0, 0, 130784);
                    v2_9 = v2_7.s(v22_1, AB.gN1.Companion.serializer(), this);
                    if (v2_9 != v1_2) {
                        AB.Fe v2_1 = ((AB.Ge) v2_9);
                        if (!(v2_1 instanceof AB.Fe)) {
                            if (!(v2_1 instanceof AB.Ee)) {
                                throw new AB.SA();
                            }
                        } else {
                            v2_1 = new AB.Fe(AB.d11.a.m(((AB.gN1) ((AB.Fe) v2_1).a)));
                        }
                        v1_2 = v2_1;
                    }
                } else {
                    if (v2_4 != 1) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        AB.Nu0.d0(p22);
                        v2_9 = p22;
                    }
                }
                return v1_2;
        }
    }
}
