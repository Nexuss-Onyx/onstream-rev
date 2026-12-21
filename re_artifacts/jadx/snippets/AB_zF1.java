// class: LAB/zF1;
// dex: classes2.dex
// decompiled with androguard 4.1.4 DecompilerDAD

package AB;
public final class zF1 {
    public static final AB.yF1 Companion;
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;

    static zF1()
    {
        AB.zF1.Companion = new AB.yF1();
        return;
    }

    public zF1(String p2, String p3, String p4, String p5)
    {
        AB.uw0.I(p2, "baseUrl");
        AB.uw0.I(p3, "gatewaySecret");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = "okhttp/4.12.0";
        this.e = p5;
        return;
    }

    public synthetic zF1(String p4, String p5, String p6, String p7, String p8, int p9)
    {
        if (15 != (p9 & 15)) {
            AB.Zm1.n(p9, 15, AB.xF1.a.e());
            throw 0;
        } else {
            this.a = p4;
            this.b = p5;
            this.c = p6;
            this.d = p7;
            if ((p9 & 16) != 0) {
                this.e = p8;
            } else {
                this.e = 0;
            }
            return;
        }
    }

    public final boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof AB.zF1)) {
                if (AB.uw0.A(this.a, ((AB.zF1) p5).a)) {
                    if (AB.uw0.A(this.b, ((AB.zF1) p5).b)) {
                        if (AB.uw0.A(this.c, ((AB.zF1) p5).c)) {
                            if (AB.uw0.A(this.d, ((AB.zF1) p5).d)) {
                                if (AB.uw0.A(this.e, ((AB.zF1) p5).e)) {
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
            return 1;
        }
    }

    public final int hashCode()
    {
        int v1_1;
        int v0_2 = AB.Xy0.e(AB.Xy0.e(AB.Xy0.e((this.a.hashCode() * 31), 31, this.b), 31, this.c), 31, this.d);
        int v1_0 = this.e;
        if (v1_0 != 0) {
            v1_1 = v1_0.hashCode();
        } else {
            v1_1 = 0;
        }
        return (v0_2 + v1_1);
    }

    public final String toString()
    {
        String v0_1 = new StringBuilder("ResolverMovieBoxRuntimeConfigurationDto(baseUrl=");
        v0_1.append(this.a);
        v0_1.append(", gatewaySecret=");
        v0_1.append(this.b);
        v0_1.append(", clientInformation=");
        v0_1.append(this.c);
        v0_1.append(", userAgent=");
        v0_1.append(this.d);
        v0_1.append(", authorizationToken=");
        return AB.Qz.r(v0_1, this.e, ")");
    }
}
