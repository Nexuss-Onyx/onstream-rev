// class: LAB/QU;
// dex: classes2.dex
// decompiled with androguard 4.1.4 DecompilerDAD

package AB;
public final class QU {
    public static final AB.PU Companion;
    public final String a;
    public final int b;
    public final int c;

    static QU()
    {
        AB.QU.Companion = new AB.PU();
        return;
    }

    public QU(String p2, int p3)
    {
        AB.uw0.I(p2, "subjectId");
        this.a = p2;
        this.b = p3;
        this.c = 9;
        return;
    }

    public synthetic QU(String p3, int p4, int p5, int p6)
    {
        if (7 != (p4 & 7)) {
            AB.Zm1.n(p4, 7, AB.OU.a.e());
            throw 0;
        } else {
            this.a = p3;
            this.b = p5;
            this.c = p6;
            return;
        }
    }

    public final boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof AB.QU)) {
                if (AB.uw0.A(this.a, ((AB.QU) p5).a)) {
                    if (this.b == ((AB.QU) p5).b) {
                        if (this.c == ((AB.QU) p5).c) {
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
        return (Integer.hashCode(this.c) + AB.Xy0.d(this.b, (this.a.hashCode() * 31), 31));
    }

    public final String toString()
    {
        String v0_2 = new StringBuilder("DetailRecommendationRequestDto(subjectId=");
        v0_2.append(this.a);
        v0_2.append(", page=");
        v0_2.append(this.b);
        v0_2.append(", perPage=");
        return AB.Qz.q(v0_2, this.c, ")");
    }
}
