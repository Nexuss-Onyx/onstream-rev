// class: LAB/Rd;
// dex: classes.dex
// decompiled with androguard 4.1.4 DecompilerDAD

package AB;
public final class Rd extends AB.p42 implements AB.zk0 {
    public int e;
    public final synthetic AB.me f;
    public final synthetic String g;
    public final synthetic String h;

    public Rd(AB.me p1, String p2, String p3, AB.DG p4)
    {
        this.f = p1;
        this.g = p2;
        this.h = p3;
        super(2, p4);
        return;
    }

    public final Object p(Object p1, Object p2)
    {
        return ((AB.Rd) this.q(((AB.DG) p2), ((AB.zH) p1))).s(AB.Bg2.a);
    }

    public final AB.DG q(AB.DG p4, Object p5)
    {
        return new AB.Rd(this.f, this.g, this.h, p4);
    }

    public final Object s(Object p16)
    {
        AB.SA v0_1;
        AB.AH v13 = AB.AH.a;
        AB.SA v0_0 = this.e;
        if (v0_0 == null) {
            AB.Nu0.d0(p16);
            AB.SA v0_12 = this.f;
            AB.Wy v5 = v0_12.o();
            v0_12.getClass();
            AB.v61 v2_0 = this.g;
            String v3_0 = AB.me.l(v2_0);
            int v6_1 = AB.me.k("/v2/resolvers/manifest");
            AB.Qd v9_1 = new AB.Qd(v0_12, v2_0, this.h, 0);
            this.e = 1;
            v0_1 = AB.me.d0(v0_12, v3_0, AB.v61.b, v6_1, "GET", v5, 0, 0, 0, v9_1, this, 224);
            if (v0_1 == v13) {
                return v13;
            }
        } else {
            if (v0_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                AB.Nu0.d0(p16);
                v0_1 = p16;
            }
        }
        AB.SA v0_9;
        AB.SA v0_4 = ((AB.Ge) v0_1);
        if (!(v0_4 instanceof AB.Fe)) {
            if (!(v0_4 instanceof AB.Ee)) {
                throw new AB.SA(0);
            } else {
                v0_9 = new AB.ZE1(((AB.Ee) v0_4).a);
            }
        } else {
            v0_9 = ((AB.cF1) ((AB.Fe) v0_4).a);
        }
        return v0_9;
    }
}
