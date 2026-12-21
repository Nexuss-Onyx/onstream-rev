// class: LAB/Qd;
// dex: classes.dex
// decompiled with androguard 4.1.4 DecompilerDAD

package AB;
public final class Qd extends AB.p42 implements AB.wk0 {
    public int e;
    public final synthetic AB.me f;
    public final synthetic String g;
    public final synthetic String h;

    public Qd(AB.me p1, String p2, String p3, AB.DG p4)
    {
        this.f = p1;
        this.g = p2;
        this.h = p3;
        super(1, p4);
        return;
    }

    public final Object a(Object p5)
    {
        return new AB.Qd(this.f, this.g, this.h, ((AB.DG) p5)).s(AB.Bg2.a);
    }

    public final Object s(Object p4)
    {
        String v0_0 = AB.AH.a;
        String v1_0 = this.e;
        if (v1_0 == null) {
            AB.Nu0.d0(p4);
            this.e = 1;
            p4 = AB.me.i(this.f, this.g, this.h, this);
            if (p4 == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                AB.Nu0.d0(p4);
            }
        }
        return p4;
    }
}
