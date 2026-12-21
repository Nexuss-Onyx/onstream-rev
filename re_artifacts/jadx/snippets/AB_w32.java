// class: LAB/w32;
// dex: classes2.dex
// decompiled with androguard 4.1.4 DecompilerDAD

package AB;
public final class w32 {
    public static final AB.v32 Companion;
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final int f;

    static w32()
    {
        AB.w32.Companion = new AB.v32();
        return;
    }

    public synthetic w32(String p3, String p4, String p5, String p6, int p7, int p8, String p9)
    {
        if ((p7 & 1) != 0) {
            this.a = p3;
        } else {
            this.a = "";
        }
        if ((p7 & 2) != 0) {
            this.b = p4;
        } else {
            this.b = "";
        }
        if ((p7 & 4) != 0) {
            this.c = p5;
        } else {
            this.c = "";
        }
        if ((p7 & 8) != 0) {
            this.d = p6;
        } else {
            this.d = "";
        }
        if ((p7 & 16) != 0) {
            this.e = p9;
        } else {
            this.e = "";
        }
        if ((p7 & 32) != 0) {
            this.f = p8;
        } else {
            this.f = 0;
        }
        return;
    }

    public final int a()
    {
        return this.f;
    }

    public final String b()
    {
        return this.a;
    }

    public final String c()
    {
        return this.b;
    }

    public final String d()
    {
        return this.c;
    }

    public final String e()
    {
        return this.d;
    }

    public final boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof AB.w32)) {
                if (AB.uw0.A(this.a, ((AB.w32) p5).a)) {
                    if (AB.uw0.A(this.b, ((AB.w32) p5).b)) {
                        if (AB.uw0.A(this.c, ((AB.w32) p5).c)) {
                            if (AB.uw0.A(this.d, ((AB.w32) p5).d)) {
                                if (AB.uw0.A(this.e, ((AB.w32) p5).e)) {
                                    if (this.f == ((AB.w32) p5).f) {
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
            return 1;
        }
    }

    public final int hashCode()
    {
        return (Integer.hashCode(this.f) + AB.Xy0.e(AB.Xy0.e(AB.Xy0.e(AB.Xy0.e((this.a.hashCode() * 31), 31, this.b), 31, this.c), 31, this.d), 31, this.e));
    }

    public final String toString()
    {
        String v0_1 = new StringBuilder("SubtitleDto(id=");
        v0_1.append(this.a);
        v0_1.append(", languageCode=");
        v0_1.append(this.b);
        v0_1.append(", languageName=");
        v0_1.append(this.c);
        v0_1.append(", url=");
        v0_1.append(this.d);
        v0_1.append(", size=");
        v0_1.append(this.e);
        v0_1.append(", delayMilliseconds=");
        return AB.Qz.q(v0_1, this.f, ")");
    }
}
