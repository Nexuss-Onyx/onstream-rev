// class: LAB/L32;
// dex: classes2.dex
// decompiled with androguard 4.1.4 DecompilerDAD

package AB;
public final class L32 {
    public static final java.util.Set j;
    public final String a;
    public final int b;
    public final int c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;

    static L32()
    {
        String v2 = "expire";
        String v4 = "sig";
        AB.L32.j = AB.dT1.D0(new String[] {"token", "key-pair-id"}));
        return;
    }

    public L32(int p2, int p3, String p4, String p5, String p6, String p7, String p8, String p9, String p10)
    {
        AB.uw0.I(p4, "subjectIdentifier");
        AB.uw0.I(p5, "audioTrackIdentifier");
        AB.uw0.I(p7, "serverIdentifier");
        AB.uw0.I(p8, "languageCode");
        AB.uw0.I(p9, "subtitleIdentifier");
        AB.uw0.I(p10, "subtitleUrl");
        this.a = p4;
        this.b = p2;
        this.c = p3;
        this.d = p5;
        this.e = p6;
        this.f = p7;
        this.g = p8;
        this.h = p9;
        this.i = p10;
        return;
    }

    public static String a(String p11)
    {
        if ((AB.y22.a0(p11, "https://", 0)) || (AB.y22.a0(p11, "http://", 0))) {
            String v11_1 = AB.r22.O0(35, p11, p11);
            String v2 = "";
            Iterable v3_0 = AB.r22.L0(63, v11_1, "");
            String v4_1 = new char[1];
            v4_1[0] = 38;
            Iterable v3_2 = ((Iterable) AB.r22.G0(v3_0, v4_1, 0, 6));
            String v4_3 = new java.util.ArrayList();
            Iterable v3_3 = v3_2.iterator();
            while (v3_3.hasNext()) {
                int v5_4 = v3_3.next();
                boolean v6_2 = ((String) v5_4);
                int v7_3 = AB.Qz.s(java.util.Locale.ROOT, "ROOT", AB.r22.O0(61, v6_2, v6_2), java.util.Locale.ROOT, "toLowerCase(...)");
                if ((!AB.r22.s0(v6_2)) && ((!AB.L32.j.contains(v7_3)) && ((!AB.y22.a0(v7_3, "x-amz-", 0)) && (!AB.y22.a0(v7_3, "x-goog-", 0))))) {
                    v4_3.add(v5_4);
                }
            }
            String v0_1 = AB.Az.u1(v4_3);
            String v11_2 = AB.r22.O0(63, v11_1, v11_1);
            if (!v0_1.isEmpty()) {
                v2 = "?".concat(AB.Az.g1(((Iterable) v0_1), "&", 0, 0, 0, 62));
            }
            return AB.Qz.l(v11_2, v2);
        } else {
            return p11;
        }
    }

    public final String b()
    {
        String.valueOf(this.b);
        String.valueOf(this.c);
        AB.Qz.s(java.util.Locale.ROOT, "ROOT", AB.y22.X(AB.r22.U0(this.g).toString(), 95, 45), java.util.Locale.ROOT, "toLowerCase(...)");
        AB.L32.a(this.h);
        String v6 = this.f;
        String v0_9 = AB.Az.g1(((Iterable) AB.Bz.d0(new String[] {this.a, AB.L32.a(this.i)}))), "", 0, 0, new AB.UR1(6), 30);
        String v1_6 = java.security.MessageDigest.getInstance("SHA-256");
        String v0_10 = v0_9.getBytes(AB.Zx.a);
        AB.uw0.H(v0_10, "getBytes(...)");
        String v0_11 = v1_6.digest(v0_10);
        StringBuilder v2_4 = new StringBuilder((v0_11.length * 2));
        String v1_9 = v0_11.length;
        int v3_1 = 0;
        while (v3_1 < v1_9) {
            char v4_3 = v0_11[v3_1];
            v2_4.append("0123456789abcdef".charAt(((v4_3 & 255) >> 4)));
            v2_4.append("0123456789abcdef".charAt((v4_3 & 15)));
            v3_1++;
        }
        String v0_13 = v2_4.toString();
        AB.uw0.H(v0_13, "toString(...)");
        return v0_13;
    }

    public final boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof AB.L32)) {
                if (AB.uw0.A(this.a, ((AB.L32) p5).a)) {
                    if (this.b == ((AB.L32) p5).b) {
                        if (this.c == ((AB.L32) p5).c) {
                            if (AB.uw0.A(this.d, ((AB.L32) p5).d)) {
                                if (AB.uw0.A(this.e, ((AB.L32) p5).e)) {
                                    if (AB.uw0.A(this.f, ((AB.L32) p5).f)) {
                                        if (AB.uw0.A(this.g, ((AB.L32) p5).g)) {
                                            if (AB.uw0.A(this.h, ((AB.L32) p5).h)) {
                                                if (AB.uw0.A(this.i, ((AB.L32) p5).i)) {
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
        return (this.i.hashCode() + AB.Xy0.e(AB.Xy0.e(AB.Xy0.e(AB.Xy0.e(AB.Xy0.e(AB.Xy0.d(this.c, AB.Xy0.d(this.b, (this.a.hashCode() * 31), 31), 31), 31, this.d), 31, this.e), 31, this.f), 31, this.g), 31, this.h));
    }

    public final String toString()
    {
        String v0_1 = new StringBuilder("SubtitleTimingIdentity(subjectIdentifier=");
        v0_1.append(this.a);
        v0_1.append(", season=");
        v0_1.append(this.b);
        v0_1.append(", episode=");
        v0_1.append(this.c);
        v0_1.append(", audioTrackIdentifier=");
        v0_1.append(this.d);
        v0_1.append(", providerIdentifier=");
        v0_1.append(this.e);
        v0_1.append(", serverIdentifier=");
        v0_1.append(this.f);
        v0_1.append(", languageCode=");
        v0_1.append(this.g);
        v0_1.append(", subtitleIdentifier=");
        v0_1.append(this.h);
        v0_1.append(", subtitleUrl=");
        return AB.Qz.r(v0_1, this.i, ")");
    }
}
