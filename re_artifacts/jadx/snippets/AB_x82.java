// class: LAB/x82;
// dex: classes2.dex
// decompiled with androguard 4.1.4 DecompilerDAD

package AB;
public final class x82 {
    public final java.util.List a;
    public final java.util.ArrayList b;

    public x82(java.util.ArrayList p1, java.util.List p2)
    {
        this.a = p2;
        this.b = p1;
        return;
    }

    public final boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof AB.x82)) {
                if (this.a.equals(((AB.x82) p5).a)) {
                    if (this.b.equals(((AB.x82) p5).b)) {
                        return 1;
                    } else {
                        return 0;
                    }
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final int hashCode()
    {
        return (this.b.hashCode() + (this.a.hashCode() * 31));
    }

    public final String toString()
    {
        String v0_2 = new StringBuilder("ThirdPartyPortraitStreamDetailRecommendations(posters=");
        v0_2.append(this.a);
        v0_2.append(", rows=");
        return AB.ax0.g(")", v0_2, this.b);
    }
}
