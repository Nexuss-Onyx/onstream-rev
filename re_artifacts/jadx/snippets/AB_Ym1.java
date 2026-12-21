// class: LAB/Ym1;
// dex: classes2.dex
// decompiled with androguard 4.1.4 DecompilerDAD

package AB;
public final class Ym1 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final int e;
    public final String f;
    public final java.util.Map g;

    public Ym1(String p2, String p3, String p4, String p5, int p6, String p7, java.util.Map p8)
    {
        AB.uw0.I(p2, "identifier");
        AB.uw0.I(p3, "languageCode");
        AB.uw0.I(p4, "languageName");
        AB.uw0.I(p5, "url");
        AB.uw0.I(p7, "timingKey");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p6;
        this.f = p7;
        this.g = p8;
        return;
    }

    public static AB.Ym1 a(AB.Ym1 p9, String p10)
    {
        String v2 = p9.a;
        AB.uw0.I(v2, "identifier");
        String v3 = p9.b;
        AB.uw0.I(v3, "languageCode");
        String v4 = p9.c;
        AB.uw0.I(v4, "languageName");
        AB.uw0.I(p10, "url");
        String v7 = p9.f;
        AB.uw0.I(v7, "timingKey");
        AB.Ym1 v0_2 = new AB.Ym1;
        v0_2(v2, v3, v4, p10, p9.e, v7, p9.g);
        return v0_2;
    }

    public final boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof AB.Ym1)) {
                if (AB.uw0.A(this.a, ((AB.Ym1) p5).a)) {
                    if (AB.uw0.A(this.b, ((AB.Ym1) p5).b)) {
                        if (AB.uw0.A(this.c, ((AB.Ym1) p5).c)) {
                            if (AB.uw0.A(this.d, ((AB.Ym1) p5).d)) {
                                if (this.e == ((AB.Ym1) p5).e) {
                                    if (AB.uw0.A(this.f, ((AB.Ym1) p5).f)) {
                                        if (AB.uw0.A(this.g, ((AB.Ym1) p5).g)) {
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
        int v1_1;
        int v0_4 = AB.Xy0.e(AB.Xy0.d(this.e, AB.Xy0.e(AB.Xy0.e(AB.Xy0.e((this.a.hashCode() * 31), 31, this.b), 31, this.c), 31, this.d), 31), 31, this.f);
        int v1_0 = this.g;
        if (v1_0 != 0) {
            v1_1 = v1_0.hashCode();
        } else {
            v1_1 = 0;
        }
        return (v0_4 + v1_1);
    }

    public final String toString()
    {
        String v0_1 = new StringBuilder("PlayerExternalSubtitleTrack(identifier=");
        v0_1.append(this.a);
        v0_1.append(", languageCode=");
        v0_1.append(this.b);
        v0_1.append(", languageName=");
        v0_1.append(this.c);
        v0_1.append(", url=");
        v0_1.append(this.d);
        v0_1.append(", delayMilliseconds=");
        v0_1.append(this.e);
        v0_1.append(", timingKey=");
        v0_1.append(this.f);
        v0_1.append(", requestHeaders=");
        v0_1.append(this.g);
        v0_1.append(")");
        return v0_1.toString();
    }
}
