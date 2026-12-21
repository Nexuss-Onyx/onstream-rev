// class: LAB/iF1;
// dex: classes.dex
// decompiled with androguard 4.1.4 DecompilerDAD

package AB;
public final class iF1 {
    public static final AB.gA1 c;
    public static final AB.gA1 d;
    public static final java.util.Set e;
    public final int a;
    public final AB.vk0 b;

    static iF1()
    {
        AB.iF1.c = new AB.gA1("^[a-f0-9]{64}$");
        AB.iF1.d = new AB.gA1("^[a-z0-9_]{1,64}$");
        AB.iF1.e = AB.dT1.D0(new String[] {"flixer_javascript", "flixer_wasm"}));
        return;
    }

    public iF1(AB.vk0 p2)
    {
        this.a = 14;
        this.b = p2;
        return;
    }

    public static Long a(String p4)
    {
        Long v0_0 = 0;
        try {
            AB.DH1 v4_3;
            boolean v1_3 = new java.text.SimpleDateFormat("yyyy-MM-dd\'T\'HH:mm:ss.SSS\'Z\'", java.util.Locale.US);
            v1_3.setLenient(0);
            v1_3.setTimeZone(java.util.TimeZone.getTimeZone("UTC"));
            AB.DH1 v4_1 = v1_3.parse(p4);
        } catch (AB.DH1 v4_2) {
            v4_3 = AB.Nu0.r(v4_2);
            if (!(v4_3 instanceof AB.DH1)) {
                v0_0 = v4_3;
            }
            return ((Long) v0_0);
        }
        if (v4_1 == null) {
            v4_3 = 0;
        } else {
            v4_3 = Long.valueOf(v4_1.getTime());
        }
    }

    public final boolean b(AB.HE1 p8, long p9)
    {
        AB.uw0.I(p8, "killSwitch");
        int v0_2 = AB.iF1.a(p8.d);
        int v1 = 0;
        if (v0_2 != 0) {
            long v2 = v0_2.longValue();
            if ((p8.a == 1) && ((p8.b >= p9) && (((Number) this.b.g()).longValue() < v2))) {
                v1 = 1;
            }
        }
        return v1;
    }

    public final AB.hF1 c(AB.YE1 p32, long p33, String p35)
    {
        int v0_0 = this;
        AB.uw0.I(p35, "installationIdentifier");
        java.util.Iterator v4_22 = 1;
        if (p32.a == 1) {
            if (AB.uw0.A(p32.c, "stable")) {
                if (p32.b > p33) {
                    java.util.Iterator v3_12 = AB.iF1.a(p32.e);
                    if (v3_12 == null) {
                        return new AB.gF1("Resolver manifest expiry is invalid");
                    } else {
                        if (((Number) this.b.g()).longValue() < v3_12.longValue()) {
                            int v1_36 = p32.f;
                            String v5_11 = "script";
                            if (!((java.util.Collection) v1_36).isEmpty()) {
                                java.util.Iterator v3_38 = ((Iterable) v1_36);
                                if ((!(v3_38 instanceof java.util.Collection)) || (!((java.util.Collection) v3_38).isEmpty())) {
                                    java.util.Iterator v3_40 = v3_38.iterator();
                                    while (v3_40.hasNext()) {
                                        if (AB.uw0.A(((AB.RE1) v3_40.next()).d, "script")) {
                                        }
                                        int v1_39 = ((Iterable) v1_36);
                                        java.util.Iterator v3_14 = new java.util.ArrayList();
                                        int v1_28 = v1_39.iterator();
                                        while (v1_28.hasNext()) {
                                            AB.fF1 v33_1;
                                            String v34;
                                            int v18_1;
                                            java.util.Iterator v22;
                                            AB.dF1 v8_6;
                                            boolean v6_11 = ((AB.RE1) v1_28.next());
                                            if ((AB.uw0.A(v6_11.d, v5_11)) && (v6_11.k)) {
                                                String v7_4 = v6_11.a;
                                                String v10 = AB.xu0.w(v7_4);
                                                if (v10 != null) {
                                                    String v12 = v6_11.f;
                                                    if (v12 != null) {
                                                        String v13 = v6_11.g;
                                                        if (v13 != null) {
                                                            AB.dF1 v9_6 = v6_11.h;
                                                            if (v9_6 == null) {
                                                                v33_1 = v1_28;
                                                                v22 = v3_14;
                                                                v18_1 = v4_22;
                                                                v34 = v5_11;
                                                                v8_6 = 0;
                                                            } else {
                                                                long v14_8 = v9_6.longValue();
                                                                String v11_11 = v0_0.a;
                                                                if ((v6_11.i > v11_11) || ((v11_11 > v6_11.j) || ((v6_11.r < 0) || ((1 > v14_8) || (v14_8 >= 1048577))))) {
                                                                } else {
                                                                    AB.dF1 v9_3 = AB.iF1.c;
                                                                    if (v9_3.e(v13)) {
                                                                        String v11_2 = new java.util.LinkedHashSet();
                                                                        AB.dF1 v8_1 = new java.util.LinkedHashSet();
                                                                        java.util.Iterator v4_1 = ((Iterable) v6_11.m);
                                                                        v33_1 = v1_28;
                                                                        v34 = v5_11;
                                                                        int v0_2 = new java.util.ArrayList(AB.Cz.E0(v4_1, 10));
                                                                        java.util.Iterator v4_2 = v4_1.iterator();
                                                                        while (v4_2.hasNext()) {
                                                                            String v5_4 = ((AB.XE1) v4_2.next());
                                                                            try {
                                                                                int v1_3;
                                                                                java.util.Iterator v21 = v4_2;
                                                                                try {
                                                                                    v1_3 = new java.net.URI(v5_4.b);
                                                                                    v22 = v3_14;
                                                                                } catch (IllegalArgumentException) {
                                                                                    v22 = v3_14;
                                                                                    v1_3 = 0;
                                                                                    if ((v1_3 != 0) && ((AB.iF1.d.e(v5_4.a)) && ((v11_2.add(v5_4.a)) && ((v8_1.add(v5_4.b)) && (v9_3.e(v5_4.c)))))) {
                                                                                        java.util.Iterator v3_13 = v5_4.d;
                                                                                        if ((1 <= v3_13) && (v3_13 < 1048577)) {
                                                                                            int v1_14 = new AB.NF1;
                                                                                            AB.dF1 v29 = v8_1;
                                                                                            AB.dF1 v30 = v9_3;
                                                                                            v1_14(v3_13, v5_4.a, v5_4.b, v5_4.c);
                                                                                            v0_2.add(v1_14);
                                                                                            v4_2 = v21;
                                                                                            v3_14 = v22;
                                                                                            v8_1 = v29;
                                                                                            v9_3 = v30;
                                                                                        }
                                                                                    }
                                                                                    v0_2 = 0;
                                                                                    if (v0_2 != 0) {
                                                                                        int v1_16 = v6_11.n;
                                                                                        String v17 = AB.Qv0.F(v1_16);
                                                                                        if ((v1_16 == 0) || (v17 != null)) {
                                                                                            if (v10.equals("flixer")) {
                                                                                                int v1_20 = new java.util.ArrayList(AB.Cz.E0(v0_2, 10));
                                                                                                java.util.Iterator v3_17 = v0_2.iterator();
                                                                                                while (v3_17.hasNext()) {
                                                                                                    v1_20.add(((AB.NF1) v3_17.next()).a);
                                                                                                }
                                                                                                if (!AB.Az.G1(v1_20).equals(AB.iF1.e)) {
                                                                                                    v8_6 = 0;
                                                                                                    v18_1 = 1;
                                                                                                    int v0_5 = v22;
                                                                                                    if (v8_6 != null) {
                                                                                                        v0_5.add(v8_6);
                                                                                                    }
                                                                                                    v1_28 = v33_1;
                                                                                                    v5_11 = v34;
                                                                                                    v3_14 = v0_5;
                                                                                                    v4_22 = v18_1;
                                                                                                    v0_0 = this;
                                                                                                }
                                                                                            }
                                                                                            int v1_23 = v6_11.l;
                                                                                            java.util.Iterator v3_19 = v1_23.b;
                                                                                            if ((v3_19 < null) || (v3_19 >= 100001)) {
                                                                                                v18_1 = 1;
                                                                                            } else {
                                                                                                java.util.Iterator v3_20 = v1_23.a;
                                                                                                AB.uw0.I(v3_20, "salt");
                                                                                                java.util.Iterator v4_10 = java.security.MessageDigest.getInstance("SHA-256");
                                                                                                java.util.Iterator v3_22 = AB.Qz.m(v3_20, ":", p35).getBytes(AB.Zx.a);
                                                                                                AB.uw0.H(v3_22, "getBytes(...)");
                                                                                                java.util.Iterator v3_23 = v4_10.digest(v3_22);
                                                                                                v18_1 = 1;
                                                                                                if ((((int) ((((((((long) v3_23[0]) & 255) << 24) | ((((long) v3_23[1]) & 255) << 16)) | ((((long) v3_23[2]) & 255) << 8)) | (255 & ((long) v3_23[3]))) % ((long) 100000))) < v1_23.b) && (v12.equals(AB.Qz.n("/scripts/", v7_4, "/sha256-", v13, ".js")))) {
                                                                                                    v8_6 = new AB.dF1;
                                                                                                    v8_6(v10, v6_11.c, v12, v13, v14_8, v0_2, v17);
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                                if ((!AB.y22.T(v1_3.getScheme(), "https")) && (!AB.y22.T(v1_3.getScheme(), "http"))) {
                                                                                } else {
                                                                                    java.util.Iterator v3_6 = v1_3.getHost();
                                                                                    if (v3_6 == null) {
                                                                                    } else {
                                                                                        if (!AB.r22.s0(v3_6)) {
                                                                                            if ((v1_3.getUserInfo() != null) || (v1_3.getFragment() != null)) {
                                                                                            }
                                                                                        } else {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            } catch (IllegalArgumentException) {
                                                                                v22 = v3_14;
                                                                                v21 = v4_2;
                                                                            } catch (IllegalArgumentException) {
                                                                            }
                                                                        }
                                                                        v22 = v3_14;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        return new AB.eF1(v3_14);
                                    }
                                }
                                return AB.fF1.a;
                            }
                        } else {
                            return new AB.gF1("Resolver manifest is expired");
                        }
                    }
                } else {
                    return new AB.gF1("Resolver manifest version is not newer");
                }
            } else {
                return new AB.gF1("Unexpected resolver manifest channel");
            }
        } else {
            return new AB.gF1("Unsupported resolver manifest schema");
        }
    }
}
