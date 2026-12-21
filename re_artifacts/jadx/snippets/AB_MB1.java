// class: LAB/MB1;
// dex: classes2.dex
// decompiled with androguard 4.1.4 DecompilerDAD

package AB;
public final class MB1 {
    public final AB.tb2 a;
    public final int b;
    public final AB.vs1 c;

    public MB1(AB.tb2 p2, int p3, AB.vs1 p4)
    {
        AB.uw0.I(p2, "trackGroup");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        return;
    }

    public final boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof AB.MB1)) {
                if (AB.uw0.A(this.a, ((AB.MB1) p5).a)) {
                    if (this.b == ((AB.MB1) p5).b) {
                        if (AB.uw0.A(this.c, ((AB.MB1) p5).c)) {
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
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final int hashCode()
    {
        return (this.c.hashCode() + AB.Xy0.d(this.b, (this.a.hashCode() * 31), 31));
    }

    public final String toString()
    {
        String v0_2 = new StringBuilder("ResolvedPlayerSubtitleTrack(trackGroup=");
        v0_2.append(this.a);
        v0_2.append(", trackIndexInGroup=");
        v0_2.append(this.b);
        v0_2.append(", state=");
        v0_2.append(this.c);
        v0_2.append(")");
        return v0_2.toString();
    }
}
