// class: LAB/wd;
// dex: classes2.dex
// decompiled with androguard 4.1.4 DecompilerDAD

package AB;
public final class wd extends AB.p42 implements AB.wk0 {
    public int e;
    public final synthetic boolean f;
    public final synthetic AB.me g;
    public final synthetic AB.hd h;
    public final synthetic AB.Gy0 i;
    public final synthetic String j;

    public wd(boolean p1, AB.me p2, AB.hd p3, AB.Gy0 p4, String p5, AB.DG p6)
    {
        this.f = p1;
        this.g = p2;
        this.h = p3;
        this.i = p4;
        this.j = p5;
        super(1, p6);
        return;
    }

    public final Object a(Object p8)
    {
        Object v8_2 = new AB.wd;
        v8_2(this.f, this.g, this.h, this.i, this.j, ((AB.DG) p8));
        return v8_2.s(AB.Bg2.a);
    }

    public final Object s(Object p8)
    {
        AB.SA v8_9;
        AB.Ge v0_0 = AB.AH.a;
        AB.id v1_0 = this.e;
        AB.hd v2 = this.h;
        AB.me v3 = this.g;
        AB.Gy0 v4 = this.i;
        if (v1_0 == null) {
            AB.Nu0.d0(p8);
            if (!this.f) {
                if (v3.G != null) {
                    AB.SA v8_6 = ((String) ((java.util.concurrent.atomic.AtomicReference) v3.i.c).get());
                    this.e = 2;
                    p8 = AB.me.j(v3, v2, v8_6, this);
                    if (p8 != v0_0) {
                        AB.id v1_5;
                        AB.Ge v0_4 = ((AB.id) p8).a;
                        AB.SA v8_14 = ((AB.id) p8).b;
                        if (!(v0_4 instanceof AB.Fe)) {
                            if (!(v0_4 instanceof AB.Ee)) {
                                throw new AB.SA();
                            } else {
                                v1_5 = new AB.id(v0_4, v8_14);
                            }
                        } else {
                            v1_5 = new AB.id(v3.q(v2, ((AB.jd) ((AB.Fe) v0_4).a).a, v4), v8_14);
                        }
                        v8_9 = v1_5;
                    } else {
                        return v0_0;
                    }
                } else {
                    v8_9 = AB.me.g0(v3, new AB.Ee(new AB.qe("MovieBox Gateway secret is missing")));
                }
            } else {
                this.e = 1;
                p8 = AB.me.f(v3, v2, v4, this.j, this);
                if (p8 != v0_0) {
                    v8_9 = ((AB.id) p8);
                } else {
                    return v0_0;
                }
            }
        } else {
            if (v1_0 == 1) {
                AB.Nu0.d0(p8);
            } else {
                if (v1_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    AB.Nu0.d0(p8);
                }
            }
        }
        return v8_9;
    }
}
