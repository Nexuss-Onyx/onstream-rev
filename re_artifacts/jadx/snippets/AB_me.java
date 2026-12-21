// class: LAB/me;
// dex: classes.dex
// decompiled with androguard 4.1.4 DecompilerDAD

package AB;
public final class me implements AB.D11, AB.PG1 {
    public static final AB.gA1 P;
    public static final AB.gA1 Q;
    public static final java.util.Set R;
    public static final java.util.Set S;
    public static final java.util.Set T;
    public static final java.util.Set U;
    public final String A;
    public final String B;
    public final AB.gu C;
    public final AB.G42 D;
    public final AB.G42 E;
    public final AB.Rx0 F;
    public final AB.nl0 G;
    public final AB.B41 H;
    public final Object I;
    public AB.y01 J;
    public final String K;
    public final AB.B41 L;
    public final java.util.concurrent.ConcurrentHashMap M;
    public final AB.Hc1 N;
    public final AB.Rx0 O;
    public final AB.y01 a;
    public final AB.wk0 b;
    public final String c;
    public final String d;
    public final int e;
    public final AB.lx0 f;
    public final AB.Hc1 g;
    public final AB.wk0 h;
    public final AB.hv0 i;
    public final AB.vk0 j;
    public final AB.vk0 k;
    public final AB.Yt l;
    public final AB.vk0 m;
    public final AB.vk0 n;
    public final AB.vk0 o;
    public final AB.vk0 p;
    public final AB.vk0 q;
    public final AB.vk0 r;
    public final AB.wk0 s;
    public final String t;
    public final String u;
    public final java.util.List v;
    public final String w;
    public final AB.Hc1 x;
    public final AB.vk0 y;
    public final boolean z;

    static me()
    {
        AB.me.P = new AB.gA1("^7\\d{9}$");
        AB.me.Q = new AB.gA1("\"(?:subjectId|id)\"\\s*:\\s*\"7\\d{9}\"");
        String v9 = "subject-api/resource";
        String v4 = "subject-api/get";
        String v6 = "subject-api/season-info";
        String v10 = "subject-api/play-info";
        AB.me.R = AB.dT1.D0(new String[] {"tab-operating", "share/shorturl"}));
        AB.me.S = AB.dT1.D0(new String[] {"connection", "content-length", "host", "proxy-authorization"}));
        String v5 = "DELETE";
        String v3 = "PUT";
        AB.me.T = AB.dT1.D0(new String[] {"GET", "OPTIONS"}));
        AB.me.U = AB.dT1.D0(new String[] {"POST", "PUT", "PATCH", "DELETE"}));
        return;
    }

    public me(AB.y01 p15, AB.xH0 p16, AB.Hc1 p17, AB.xH0 p18, AB.Yt p19, AB.tY0 p20, AB.tY0 p21, AB.r8 p22, AB.tY0 p23, AB.r8 p24, AB.r8 p25, AB.NL0 p26, java.util.List p27, AB.Hc1 p28, AB.r8 p29)
    {
        AB.kx0 v6_1 = AB.lx0.d;
        AB.Rx0 v5_0 = AB.Qv0.a(v6_1, new AB.V1(4));
        String v7_1 = new AB.hv0(24);
        String v10 = AB.He.b;
        String v11_1 = java.util.UUID.randomUUID().toString();
        AB.uw0.I(p19, "networkRequestAnalyticsReporter");
        AB.uw0.I(v10, "selfHostedBearerToken");
        AB.uw0.I(v11_1, "trendingSessionIdentifier");
        AB.uw0.I(p27, "originalPlaybackFallbackBaseUrls");
        this.a = p15;
        this.b = p16;
        this.c = "com.community.newroom";
        this.d = "os.3.0.15.5000.03";
        this.e = 50050003;
        this.f = v5_0;
        this.g = p17;
        this.h = p18;
        this.i = v7_1;
        this.j = AB.ed.i;
        this.k = AB.fd.i;
        this.l = p19;
        this.m = p20;
        this.n = p21;
        this.o = p22;
        this.p = p23;
        this.q = p24;
        this.r = p25;
        this.s = p26;
        this.t = v10;
        this.u = v11_1;
        this.v = p27;
        AB.Rx0 v1_2 = 0;
        this.w = 0;
        this.x = p28;
        this.y = p29;
        this.z = 0;
        String v7_2 = new char[1];
        v7_2[0] = 47;
        this.A = AB.r22.W0("https://api6.aoneroom.com", v7_2);
        String v7_4 = new char[1];
        v7_4[0] = 47;
        this.B = AB.r22.W0("https://applet-api.aoneroom.com", v7_4);
        this.C = new AB.gu("https://api.filmdoos.com", 1, 0);
        this.D = AB.wv0.Y(new AB.cd(this, 0));
        this.E = AB.wv0.Y(new AB.cd(this, 1));
        this.F = AB.Qv0.a(v5_0, new AB.V1(7));
        int v2_3 = "<REDACTED-GATEWAY-SECRET>";
        if (AB.r22.s0("<REDACTED-GATEWAY-SECRET>")) {
            v2_3 = 0;
        }
        if (v2_3 != 0) {
            v1_2 = new AB.nl0(v2_3);
        }
        this.G = v1_2;
        this.H = AB.xA.J();
        this.I = new Object();
        this.K = AB.Qz.j("toString(...)");
        this.L = AB.xA.J();
        this.M = new java.util.concurrent.ConcurrentHashMap();
        AB.Rx0 v1_11 = p17.b();
        v1_11.h = 0;
        v1_11.i = 0;
        this.N = new AB.Hc1(v1_11);
        this.O = AB.Qv0.a(v6_1, new AB.V1(8));
        return;
    }

    public static Object K(AB.me p11, java.util.List p12, String p13, AB.Gy0 p14, String p15, java.util.Map p16, AB.DG p17, int p18)
    {
        String v7;
        if ((p18 & 8) == 0) {
            v7 = p15;
        } else {
            v7 = 0;
        }
        java.util.Map v6;
        if ((p18 & 16) == 0) {
            v6 = p16;
        } else {
            v6 = AB.R90.a;
        }
        p11.getClass();
        AB.Yd v10 = new AB.Yd;
        v10(p11, p13, p12, 0, v6, v7, p14, 0);
        return AB.rf2.n0(AB.JQ.c, v10, p17);
    }

    public static AB.we L(java.io.IOException p5, boolean p6)
    {
        boolean v0_1 = ((Iterable) AB.BR1.v0(AB.BR1.u0(AB.BR1.q0(new AB.V1(6), p5), 16)));
        AB.xe v1_6 = new java.util.ArrayList();
        boolean v2_4 = v0_1.iterator();
        while (v2_4.hasNext()) {
            boolean v3_1 = v2_4.next();
            if ((v3_1 instanceof AB.H61)) {
                v1_6.add(v3_1);
            }
        }
        AB.xe v1_8 = ((AB.H61) AB.Az.a1(v1_6));
        String v5_1 = p5.getMessage();
        if (v5_1 == null) {
            v5_1 = "";
        }
        AB.xe v1_5;
        if (v1_8 == null) {
            AB.xe v1_10 = new java.util.ArrayList();
            boolean v2_5 = v0_1.iterator();
            while (v2_5.hasNext()) {
                boolean v3_0 = v2_5.next();
                if ((v3_0 instanceof java.io.IOException)) {
                    v1_10.add(v3_0);
                }
            }
            if (!v1_10.isEmpty()) {
                AB.xe v1_11 = v1_10.iterator();
                while (v1_11.hasNext()) {
                    boolean v2_9 = ((java.io.IOException) v1_11.next());
                    if (!(v2_9 instanceof java.net.SocketTimeoutException)) {
                        if ((v2_9 instanceof java.io.InterruptedIOException)) {
                            boolean v2_10 = v2_9.getMessage();
                            if ((v2_10) && (AB.r22.g0(v2_10, "timeout", 1) == 1)) {
                            }
                        }
                    }
                    v1_5 = AB.xe.b;
                    return new AB.we(v5_1, v1_5);
                }
            }
            if (p6 == null) {
                java.util.Iterator v6_7 = (v0_1 instanceof java.util.Collection);
                if ((v6_7 == null) || (!((java.util.Collection) v0_1).isEmpty())) {
                    AB.xe v1_16 = v0_1.iterator();
                    while (v1_16.hasNext()) {
                        if ((((Throwable) v1_16.next()) instanceof java.net.UnknownHostException)) {
                            v1_5 = AB.xe.a;
                            return new AB.we(v5_1, v1_5);
                        }
                    }
                }
                if ((v6_7 == null) || (!((java.util.Collection) v0_1).isEmpty())) {
                    AB.xe v1_20 = v0_1.iterator();
                    while (v1_20.hasNext()) {
                        boolean v2_18 = ((Throwable) v1_20.next());
                        if (((v2_18 instanceof java.net.ConnectException)) || ((v2_18 instanceof java.net.NoRouteToHostException))) {
                            v1_5 = AB.xe.c;
                        }
                        return new AB.we(v5_1, v1_5);
                    }
                }
                if ((v6_7 == null) || (!((java.util.Collection) v0_1).isEmpty())) {
                    AB.xe v1_3 = v0_1.iterator();
                    while (v1_3.hasNext()) {
                        if ((((Throwable) v1_3.next()) instanceof javax.net.ssl.SSLException)) {
                            v1_5 = AB.xe.d;
                        }
                        return new AB.we(v5_1, v1_5);
                    }
                }
                if ((v6_7 == null) || (!((java.util.Collection) v0_1).isEmpty())) {
                    java.util.Iterator v6_4 = v0_1.iterator();
                    while (v6_4.hasNext()) {
                        if ((((Throwable) v6_4.next()) instanceof java.net.ProtocolException)) {
                            v1_5 = AB.xe.e;
                        }
                        return new AB.we(v5_1, v1_5);
                    }
                }
                v1_5 = AB.xe.g;
            } else {
                v1_5 = AB.xe.f;
            }
        } else {
            v1_5 = v1_8.d();
            if (v1_5 == null) {
            }
        }
        return new AB.we(v5_1, v1_5);
    }

    public static AB.s61 M(AB.jS1 p1)
    {
        AB.SA v1_4;
        AB.SA v1_1 = p1.ordinal();
        if (v1_1 == null) {
            v1_4 = AB.s61.e;
        } else {
            if (v1_1 == 1) {
                v1_4 = AB.s61.b;
            } else {
                if (v1_1 == 2) {
                    v1_4 = AB.s61.c;
                } else {
                    if (v1_1 != 3) {
                        throw new AB.SA(0);
                    } else {
                        v1_4 = AB.s61.d;
                    }
                }
            }
        }
        return v1_4;
    }

    public static byte[] P(java.io.InputStream p8, long p9)
    {
        java.io.ByteArrayOutputStream v0_1 = new java.io.ByteArrayOutputStream();
        try {
            byte[] v1_1 = new byte[8192];
            long v2 = 0;
        } catch (Throwable v9_1) {
            try {
                throw v9_1;
            } catch (Throwable v10) {
                AB.uw0.K(p8, v9_1);
                throw v10;
            }
        }
        while(true) {
            int v4 = p8.read(v1_1);
            if (v4 < 0) {
                AB.uw0.K(p8, 0);
                return v0_1.toByteArray();
            } else {
                v2 += ((long) v4);
                if (v2 > p9) {
                    break;
                }
                v0_1.write(v1_1, 0, v4);
            }
        }
        AB.uw0.K(p8, 0);
        return 0;
    }

    public static String Q(AB.me p4, AB.zH1 p5)
    {
        String v4_2;
        p4.getClass();
        if (p5 != null) {
            if (p5.l() <= 4194304) {
                String v4_1 = AB.me.P(p5.h(), 4194304);
                if (v4_1 != null) {
                    v4_2 = new String(v4_1, AB.Zx.a);
                    return v4_2;
                }
            }
            v4_2 = 0;
        } else {
            v4_2 = "";
        }
        return v4_2;
    }

    public static AB.Js0 X(String p3, String p4)
    {
        AB.Js0 v0_1 = new char[1];
        v0_1[0] = 47;
        int v3_2 = AB.r22.W0(p3, v0_1);
        AB.uw0.I(v3_2, "<this>");
        AB.Js0 v0_2 = 0;
        try {
            boolean v1_1 = new AB.Is0();
            v1_1.g(0, v3_2);
            int v3_1 = v1_1.c();
        } catch (IllegalArgumentException) {
            v3_1 = 0;
        }
        if (v3_1 != 0) {
            if (!v3_1.j) {
                v3_1 = 0;
            }
            if (v3_1 != 0) {
                v0_2 = v3_1.k(p4);
            }
        }
        return v0_2;
    }

    public static void Y(AB.Z5 p2, AB.hd p3)
    {
        String v3_2 = ((Iterable) p3.j);
        if ((!(v3_2 instanceof java.util.Collection)) || (!((java.util.Collection) v3_2).isEmpty())) {
            String v3_3 = v3_2.iterator();
            while (v3_3.hasNext()) {
                if (AB.y22.T(((String) ((AB.Rf1) v3_3.next()).a), "X-Request-Id")) {
                }
            }
            String v3_5 = java.util.UUID.randomUUID().toString();
            AB.uw0.H(v3_5, "toString(...)");
            p2.u("X-Request-Id", v3_5);
        }
        return;
    }

    public static AB.gd a0(AB.sY0 p1)
    {
        AB.SA v1_2;
        AB.SA v1_1 = p1.ordinal();
        if (v1_1 == null) {
            v1_2 = AB.gd.a;
        } else {
            if (v1_1 != 1) {
                throw new AB.SA(0);
            } else {
                v1_2 = AB.gd.b;
            }
        }
        return v1_2;
    }

    public static AB.y61 b0(AB.Ge p24, String p25, AB.v61 p26, String p27, String p28, long p29, long p31, Integer p33, boolean p34, long p35, String p37, String p38, AB.jS1 p39)
    {
        AB.SA v0_7;
        boolean v2_2 = 0;
        if (!(p24 instanceof AB.Ee)) {
            v0_7 = 0;
        } else {
            v0_7 = ((AB.Ee) p24);
        }
        AB.SA v0_8;
        if (v0_7 == null) {
            v0_8 = 0;
        } else {
            v0_8 = v0_7.a;
        }
        AB.v61 v5_8;
        int v1_4 = new AB.y61;
        int v3_0 = AB.ve.a;
        String v4_0 = AB.ue.a;
        if (v0_8 != null) {
            if (!(v0_8 instanceof AB.te)) {
                if (!(v0_8 instanceof AB.ye)) {
                    if (!(v0_8 instanceof AB.we)) {
                        if (!(v0_8 instanceof AB.re)) {
                            if (!v0_8.equals(v4_0)) {
                                if (!v0_8.equals(v3_0)) {
                                    if (!(v0_8 instanceof AB.qe)) {
                                        throw new AB.SA(0);
                                    } else {
                                        v5_8 = AB.x61.h;
                                    }
                                } else {
                                    v5_8 = AB.x61.g;
                                }
                            } else {
                                v5_8 = AB.x61.f;
                            }
                        } else {
                            v5_8 = AB.x61.e;
                        }
                    } else {
                        if (((AB.we) v0_8).b() != AB.xe.f) {
                            v5_8 = AB.x61.d;
                        } else {
                            v5_8 = AB.x61.i;
                        }
                    }
                } else {
                    v5_8 = AB.x61.c;
                }
            } else {
                v5_8 = AB.x61.b;
            }
        } else {
            v5_8 = AB.x61.a;
        }
        AB.v61 v5_13;
        if (!(v0_8 instanceof AB.ye)) {
            v5_13 = 0;
        } else {
            v5_13 = ((AB.ye) v0_8);
        }
        int v14;
        if (v5_13 == null) {
            v14 = 0;
        } else {
            v14 = Integer.valueOf(v5_13.b());
        }
        if (v0_8 != null) {
            AB.SA v0_2;
            if (!(v0_8 instanceof AB.te)) {
                if (!(v0_8 instanceof AB.ye)) {
                    if (!(v0_8 instanceof AB.we)) {
                        if (!(v0_8 instanceof AB.re)) {
                            if (!v0_8.equals(v4_0)) {
                                if (!v0_8.equals(v3_0)) {
                                    if (!(v0_8 instanceof AB.qe)) {
                                        throw new AB.SA(0);
                                    } else {
                                        v0_2 = AB.w61.o;
                                    }
                                } else {
                                    v0_2 = AB.w61.n;
                                }
                            } else {
                                v0_2 = AB.w61.m;
                            }
                        } else {
                            v0_2 = AB.w61.l;
                        }
                    } else {
                        switch (((AB.we) v0_8).b().ordinal()) {
                            case 0:
                                v0_2 = AB.w61.e;
                                break;
                            case 1:
                                v0_2 = AB.w61.f;
                                break;
                            case 2:
                                v0_2 = AB.w61.g;
                                break;
                            case 3:
                                v0_2 = AB.w61.h;
                                break;
                            case 4:
                                v0_2 = AB.w61.i;
                                break;
                            case 5:
                                v0_2 = AB.w61.j;
                                break;
                            case 6:
                                v0_2 = AB.w61.k;
                                break;
                            default:
                                throw new AB.SA(0);
                        }
                    }
                } else {
                    v0_2 = AB.w61.d;
                }
            } else {
                AB.SA v0_4 = ((AB.te) v0_8).a;
                if ((400 > v0_4) || (v0_4 >= 500)) {
                    if ((500 > v0_4) || (v0_4 >= 600)) {
                        v0_2 = AB.w61.c;
                    } else {
                        v0_2 = AB.w61.b;
                    }
                } else {
                    v0_2 = AB.w61.a;
                }
            }
            v2_2 = v0_2;
        }
        v1_4(p25, p26, p27, p28, v5_8, p29, p31, p33, v14, v2_2, p34, p35, p37, p38, p39, 0, 0);
        return v1_4;
    }

    public static final AB.Q2 c(AB.me p11, AB.yH1 p12, String p13)
    {
        int v11_1 = p11.f;
        int v1_0 = p12.d;
        int v2_1 = 0;
        try {
            if (AB.dT1.D0(new Integer[] {Integer.valueOf(401), Integer.valueOf(403)})).contains(Integer.valueOf(v1_0))) {
                String v0_4 = AB.yH1.j(p12, "WWW-Authenticate");
                if (v0_4 == null) {
                    v0_4 = "";
                }
                if (!AB.r22.g0(v0_4, "Basic", 1)) {
                    AB.f3 v13_2 = ((AB.O2) v11_1.b(AB.O2.Companion.serializer(), p13));
                    if (AB.dT1.D0(new Integer[] {Integer.valueOf(410003), Integer.valueOf(410004), Integer.valueOf(410006), Integer.valueOf(410016)})).contains(Integer.valueOf(v13_2.a()))) {
                        int v11_5;
                        int v11_4 = AB.vv1.v(v1_0, v13_2.a(), ((AB.e3) v11_1.a(AB.e3.Companion.serializer(), v13_2.b())), AB.yH1.j(p12, "Retry-After"));
                        if (!(v11_4 instanceof AB.Q2)) {
                            v11_5 = 0;
                        } else {
                            v11_5 = ((AB.Q2) v11_4);
                        }
                        if (v11_5 != 0) {
                            AB.f3 v5 = AB.f3.l;
                            AB.f3 v7 = AB.f3.n;
                            AB.f3 v9 = AB.f3.Q;
                            if (AB.dT1.D0(new AB.f3[] {AB.f3.j, AB.f3.x})).contains(v11_5.b())) {
                                v2_1 = v11_5;
                            }
                        }
                    } else {
                    }
                }
            }
        } catch (IllegalArgumentException) {
        }
        return v2_1;
    }

    public static final Object d(AB.me p10, String p11, String p12, long p13, AB.GG p15)
    {
        java.io.InputStream v0_1;
        p10.getClass();
        if (!(p15 instanceof AB.md)) {
            v0_1 = new AB.md(p10, p15);
        } else {
            v0_1 = ((AB.md) p15);
            AB.id v1_2 = ((AB.md) p15).i;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((AB.md) p15).i = (v1_2 - -2147483648);
            }
        }
        String v11_2;
        Object v15_1 = v0_1.g;
        AB.id v1_1 = AB.AH.a;
        String v2_1 = v0_1.i;
        try {
            if (v2_1 == null) {
                AB.Nu0.d0(v15_1);
                if ((1 > p13) || (p13 >= 1048577)) {
                    v1_1 = AB.me.g0(p10, new AB.Ee(new AB.qe("Resolver script size limit is invalid")));
                } else {
                    String v11_7 = AB.me.X(p11, p12);
                    if (v11_7 != null) {
                        String v11_9 = p10.W(v11_7.i, "application/javascript");
                        AB.id v12_18 = p10.g;
                        v11_9.p();
                        v11_2 = v12_18.a(v11_9.i());
                        v0_1.d = p10;
                        v0_1.e = v11_2;
                        v0_1.f = p13;
                        v0_1.i = 1;
                        v15_1 = AB.xA.n0(v11_2, v0_1);
                        if (v15_1 != v1_1) {
                            Object v15_4 = ((java.io.Closeable) v15_1);
                            try {
                                AB.id v12_3;
                                AB.id v12_22 = ((AB.yH1) v15_4);
                            } catch (AB.id v12_11) {
                                try {
                                    throw v12_11;
                                } catch (AB.Ee v13_8) {
                                    AB.uw0.K(v15_4, v12_11);
                                    throw v13_8;
                                }
                            }
                            if (v12_22.k()) {
                                java.io.InputStream v0_5 = v12_22.g;
                                if (v0_5 != null) {
                                    String v2_4 = new java.io.ByteArrayOutputStream();
                                    java.io.InputStream v0_6 = v0_5.h();
                                    try {
                                        byte[] v3_3 = new byte[8192];
                                        long v4_0 = 0;
                                    } catch (AB.id v12_6) {
                                        try {
                                            throw v12_6;
                                        } catch (AB.Ee v13_3) {
                                            AB.uw0.K(v0_6, v12_6);
                                            throw v13_3;
                                        }
                                    }
                                    while(true) {
                                        int v6 = v0_6.read(v3_3);
                                        if (v6 < 0) {
                                            AB.uw0.K(v0_6, 0);
                                            AB.Ee v13_16 = new AB.Fe(v2_4.toByteArray());
                                            Integer v14_1 = new Integer(v12_22.d);
                                            p10.getClass();
                                            v12_3 = new AB.id(v13_16, v14_1);
                                            AB.uw0.K(v15_4, 0);
                                        } else {
                                            v4_0 += ((long) v6);
                                            if (v4_0 > p13) {
                                                break;
                                            }
                                            v2_4.write(v3_3, 0, v6);
                                        }
                                    }
                                    AB.Ee v13_2 = new AB.Ee(new AB.re("Resolver script exceeds declared size"));
                                    Integer v14_5 = new Integer(v12_22.d);
                                    p10.getClass();
                                    v12_3 = new AB.id(v13_2, v14_5);
                                    AB.uw0.K(v0_6, 0);
                                    AB.uw0.K(v15_4, 0);
                                } else {
                                    AB.Ee v13_5 = new AB.Ee(AB.ue.a);
                                    Integer v14_8 = new Integer(v12_22.d);
                                    p10.getClass();
                                    v12_3 = new AB.id(v13_5, v14_8);
                                    AB.uw0.K(v15_4, 0);
                                }
                            } else {
                                AB.Ee v13_7 = new AB.Ee(new AB.te(v12_22.d));
                                Integer v14_12 = new Integer(v12_22.d);
                                p10.getClass();
                                v12_3 = new AB.id(v13_7, v14_12);
                                AB.uw0.K(v15_4, 0);
                            }
                            v1_1 = v12_3;
                        } else {
                        }
                    } else {
                        v1_1 = AB.me.g0(p10, new AB.Ee(new AB.qe("Resolver script URL is invalid")));
                    }
                }
            } else {
                if (v2_1 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    p13 = v0_1.f;
                    AB.id v10_6 = v0_1.e;
                    String v11_14 = v0_1.d;
                    try {
                        AB.Nu0.d0(v15_1);
                        v11_2 = v10_6;
                        p10 = v11_14;
                    } catch (AB.id v12_14) {
                        IllegalArgumentException v9_2 = v11_2;
                        v11_2 = p10;
                        p10 = v9_2;
                        String v11_3 = v11_2.n;
                        p10.getClass();
                        AB.id v10_3 = AB.me.g0(p10, new AB.Ee(AB.me.L(v12_14, v11_3)));
                        v1_1 = v10_3;
                    } catch (AB.id v10_1) {
                        AB.id v10_2 = v10_1.getMessage();
                        if (v10_2 == null) {
                            v10_2 = "";
                        }
                        v10_3 = AB.me.g0(v11_2, new AB.Ee(new AB.qe(v10_2)));
                    }
                }
            }
        } catch (AB.id v12_14) {
        } catch (String v11_1) {
            v11_2 = p10;
            v10_1 = v11_1;
        }
        return v1_1;
    }

    public static synthetic Object d0(AB.me p14, String p15, AB.v61 p16, String p17, String p18, AB.Wy p19, String p20, AB.jS1 p21, AB.bd p22, AB.wk0 p23, AB.GG p24, int p25)
    {
        String v9;
        if ((p25 & 32) == 0) {
            v9 = p20;
        } else {
            v9 = 0;
        }
        AB.jS1 v10;
        if ((p25 & 64) == 0) {
            v10 = p21;
        } else {
            v10 = 0;
        }
        AB.bd v11;
        if ((p25 & 128) == 0) {
            v11 = p22;
        } else {
            v11 = 0;
        }
        return p14.c0(p15, p16, p17, p18, p19, v9, v10, v11, p23, p24);
    }

    public static final Object e(AB.me p32, AB.hd p33, AB.Gy0 p34, AB.GG p35)
    {
        boolean v3_1;
        int v0_0 = p32;
        AB.bd v1_0 = p33;
        p32.getClass();
        if (!(p35 instanceof AB.vd)) {
            v3_1 = new AB.vd(p32, p35);
        } else {
            v3_1 = ((AB.vd) p35);
            String v4_12 = ((AB.vd) p35).l;
            if ((v4_12 & -2147483648) == 0) {
            } else {
                ((AB.vd) p35).l = (v4_12 - -2147483648);
            }
        }
        String v4_1;
        AB.Gy0 v19;
        int v11_2;
        Object v2_0;
        String v4_0;
        int v0_1;
        int v9_0;
        int v10_2;
        String v20;
        AB.bd v1_1;
        int v9_1;
        AB.vd v14 = v3_1;
        Object v2_1 = v14.j;
        boolean v3_2 = AB.AH.a;
        String v4_5 = v14.l;
        if (v4_5 == null) {
            AB.Nu0.d0(v2_1);
            if (AB.y22.a0(p33.b, "/wefeed-mobile-bff/", 0)) {
                Object v2_6 = AB.r22.B0(p33.b, "/wefeed-mobile-bff/");
                if (AB.me.R.contains(v2_6)) {
                    String v4_10 = ((Iterable) p33.c);
                    if ((!(v4_10 instanceof java.util.Collection)) || (!((java.util.Collection) v4_10).isEmpty())) {
                        String v4_11 = v4_10.iterator();
                        while (v4_11.hasNext()) {
                            int v9_10 = ((AB.Rf1) v4_11.next());
                            int v10_6 = ((String) v9_10.a);
                            int v9_11 = v9_10.b;
                            AB.uw0.H(v9_11, "component2(...)");
                            int v9_12 = ((String) v9_11);
                            if (((AB.uw0.A(v10_6, "tabId")) && (v9_12.equals("9001"))) || (((AB.uw0.A(v10_6, "subjectId")) || (AB.uw0.A(v10_6, "id"))) && (AB.me.P.e(v9_12)))) {
                            }
                        }
                        String v4_13 = p33.d;
                        if ((v4_13 == null) || (AB.me.Q.a(v4_13) != 1)) {
                            String v4_17 = p32.o();
                            int v10_9 = v1_0.e;
                            if ((v10_9 != AB.gd.b) && ((v10_9 != AB.gd.c) || (v4_17.a))) {
                                v2_0 = 0;
                            } else {
                                v2_0 = 1;
                            }
                            if (v2_0 == null) {
                                v9_0 = AB.v61.a;
                            } else {
                                v9_0 = AB.v61.b;
                            }
                            int v11_0;
                            int v10_0;
                            if (v2_0 == null) {
                                v11_0 = p34;
                                v10_0 = v1_0.f;
                                if (v10_0 == 0) {
                                    v10_0 = p32.A;
                                }
                            } else {
                                v10_0 = v1_0.h;
                                if (v10_0 != 0) {
                                    v11_0 = p34;
                                } else {
                                    v14.d = p32;
                                    v14.e = p34;
                                    v14.f = v1_0;
                                    v14.g = v4_17;
                                    v14.h = v9_0;
                                    v14.i = v2_0;
                                    v14.l = 1;
                                    int v10_1 = p32.V(v14);
                                    if (v10_1 != v3_2) {
                                        v11_2 = v1_0;
                                        v1_1 = v9_0;
                                        v9_1 = v4_17;
                                        v4_1 = v10_1;
                                        v10_2 = p34;
                                        v20 = ((String) v4_1);
                                        v19 = v10_2;
                                        v4_0 = v0_0;
                                        v0_1 = v9_1;
                                        v9_0 = v1_1;
                                        v1_0 = v11_2;
                                        v4_0.getClass();
                                        int v10_3 = AB.me.l(v20);
                                        int v11_4 = v14.b;
                                        AB.uw0.F(v11_4);
                                        int v11_6 = ((AB.CO0) v11_4.I(AB.CO0.h));
                                        if ((v11_6 == 0) || (!v11_6.M())) {
                                            v11_6 = 0;
                                        } else {
                                            if (!AB.uw0.A(v1_0.b, "/wefeed-mobile-bff/subject-api/play-info")) {
                                                AB.wd v13_1 = v1_0.b;
                                                if ((!AB.uw0.A(v13_1, "/wefeed-mobile-bff/subject-api/play-info/v2")) && (!AB.uw0.A(v13_1, "/wefeed-mobile-bff/subject-api/resource"))) {
                                                }
                                            }
                                        }
                                        AB.wd v13_2;
                                        if (v11_6 == 0) {
                                            v13_2 = 0;
                                        } else {
                                            AB.bd v12_8;
                                            if (v2_0 == null) {
                                                v12_8 = v1_0.c;
                                            } else {
                                                v12_8 = v1_0.i;
                                            }
                                            int v25;
                                            AB.bd v12_10 = AB.nK0.K0(((Iterable) v12_8));
                                            v13_2 = new AB.SO0;
                                            int v22_0 = AB.Qz.j("toString(...)");
                                            String v24 = AB.me.k(v1_0.b);
                                            String v15_4 = ((String) v12_10.get("resolution"));
                                            if (v15_4 == null) {
                                                v25 = 0;
                                            } else {
                                                v25 = AB.y22.d0(v15_4);
                                            }
                                            int v26;
                                            String v15_8 = ((String) v12_10.get("se"));
                                            if (v15_8 == null) {
                                                v26 = 0;
                                            } else {
                                                v26 = AB.y22.d0(v15_8);
                                            }
                                            String v15_12 = ((String) v12_10.get("epFrom"));
                                            if (v15_12 == null) {
                                                v15_12 = ((String) v12_10.get("ep"));
                                            }
                                            AB.Gy0 v27;
                                            if (v15_12 == null) {
                                                v27 = 0;
                                            } else {
                                                v27 = AB.y22.d0(v15_12);
                                            }
                                            String v15_17 = ((String) v12_10.get("epTo"));
                                            if (v15_17 == null) {
                                                v15_17 = ((String) v12_10.get("ep"));
                                            }
                                            AB.Gy0 v28;
                                            if (v15_17 == null) {
                                                v28 = 0;
                                            } else {
                                                v28 = AB.y22.d0(v15_17);
                                            }
                                            AB.Gy0 v29;
                                            Integer v6_7 = ((String) v12_10.get("page"));
                                            if (v6_7 == null) {
                                                v29 = 0;
                                            } else {
                                                v29 = AB.y22.d0(v6_7);
                                            }
                                            AB.Gy0 v30;
                                            Integer v6_11 = ((String) v12_10.get("pagerMode"));
                                            if (v6_11 == null) {
                                                v30 = 0;
                                            } else {
                                                v30 = AB.y22.d0(v6_11);
                                            }
                                            v13_2(v22_0, v10_3, v24, v25, v26, v27, v28, v29, v30);
                                        }
                                        int v22_1;
                                        AB.bd v12_11 = AB.me.k(v1_0.b);
                                        if (v13_2 == null) {
                                            v22_1 = 0;
                                        } else {
                                            v22_1 = v13_2.b();
                                        }
                                        int v16;
                                        Integer v6_16 = new AB.bd(v11_6, v13_2);
                                        AB.wd v13_3 = new AB.wd;
                                        if (v2_0 == null) {
                                            v16 = 0;
                                        } else {
                                            v16 = 1;
                                        }
                                        v13_3(v16, v4_0, v1_0, v19, v20, 0);
                                        v14.d = 0;
                                        v14.e = 0;
                                        v14.f = 0;
                                        v14.g = 0;
                                        v14.h = 0;
                                        v14.l = 2;
                                        v2_1 = AB.me.d0(v4_0, v10_3, v9_0, v12_11, v1_0.a, v0_1, v22_1, 0, v6_16, v13_3, v14, 64);
                                        if (v2_1 != v3_2) {
                                            v3_2 = v2_1;
                                        }
                                        return v3_2;
                                    }
                                }
                            }
                            v20 = v10_0;
                            v19 = v11_0;
                            v4_0 = p32;
                            v0_1 = v4_17;
                        }
                    }
                    v1_0 = AB.hd.a(p33, "/wefeed-mobile-bff/bollywood/".concat(v2_6), 0, 131069);
                }
            }
        } else {
            if (v4_5 == 1) {
                int v0_2 = v14.i;
                v1_1 = v14.h;
                String v4_3 = v14.g;
                int v9_2 = v14.f;
                v10_2 = v14.e;
                int v11_3 = v14.d;
                AB.Nu0.d0(v2_1);
                v2_0 = v0_2;
                v0_0 = v11_3;
                v11_2 = v9_2;
                v9_1 = v4_3;
                v4_1 = v2_1;
            } else {
                if (v4_5 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    AB.Nu0.d0(v2_1);
                }
            }
        }
        return v3_2;
    }

    public static AB.L3 e0(AB.L3 p1, boolean p2)
    {
        if (!(p1 instanceof AB.J3)) {
            if (!(p1 instanceof AB.K3)) {
                throw new AB.SA(0);
            } else {
                try {
                    IllegalArgumentException v2_5;
                    AB.vv1.S(((AB.Q1) ((AB.K3) p1).a()).c());
                } catch (IllegalArgumentException) {
                    p1 = new AB.J3(AB.V2.a);
                }
                if (p2 == null) {
                    v2_5 = ((AB.Q1) ((AB.K3) p1).a()).a();
                } else {
                    v2_5 = ((AB.Q1) ((AB.K3) p1).a()).b();
                }
                if (!AB.uw0.A(v2_5, Boolean.TRUE)) {
                    throw new IllegalArgumentException("Failed requirement.");
                } else {
                }
            }
        }
        return p1;
    }

    public static final Object f(AB.me p4, AB.hd p5, AB.Gy0 p6, String p7, AB.GG p8)
    {
        boolean v0_2;
        if (!(p8 instanceof AB.yd)) {
            v0_2 = new AB.yd(p4, p8);
        } else {
            v0_2 = ((AB.yd) p8);
            AB.id v1_2 = ((AB.yd) p8).i;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((AB.yd) p8).i = (v1_2 - -2147483648);
            }
        }
        Integer v8_1 = v0_2.g;
        AB.id v1_1 = AB.AH.a;
        int v2_0 = v0_2.i;
        if (v2_0 == 0) {
            AB.Nu0.d0(v8_1);
            v0_2.d = p4;
            v0_2.e = p5;
            v0_2.f = p6;
            v0_2.i = 1;
            v8_1 = p4.O(p5, p7, v0_2);
            if (v8_1 != v1_1) {
                Integer v8_2 = ((AB.id) v8_1);
                String v7_1 = v8_2.a;
                Integer v8_3 = v8_2.b;
                if (!(v7_1 instanceof AB.Fe)) {
                    if (!(v7_1 instanceof AB.Ee)) {
                        throw new AB.SA(0);
                    } else {
                        v1_1 = new AB.id(v7_1, v8_3);
                    }
                } else {
                    v1_1 = new AB.id(p4.q(p5, ((AB.jd) ((AB.Fe) v7_1).a).a, p6), v8_3);
                }
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                p6 = v0_2.f;
                p5 = v0_2.e;
                p4 = v0_2.d;
                AB.Nu0.d0(v8_1);
            }
        }
        return v1_1;
    }

    public static AB.bH1 f0(AB.bH1 p8, AB.bH1 p9)
    {
        String v1 = p9.g();
        AB.bH1 v0_2 = p9.i();
        if (AB.r22.s0(v0_2)) {
            v0_2 = p8.i();
        }
        String v3 = v0_2;
        long v4_0 = p9.b();
        AB.bH1 v0_0 = Long.valueOf(v4_0);
        if (v4_0 <= 0) {
            v0_0 = 0;
        }
        long v4_1;
        if (v0_0 == null) {
            v4_1 = p8.b();
        } else {
            v4_1 = v0_0.longValue();
        }
        String v9_1 = p9.d();
        if (AB.r22.s0(v9_1)) {
            v9_1 = p8.d();
        }
        return AB.bH1.a(p8, v1, v9_1, v3, v4_1, 7883);
    }

    public static final Object g(AB.me p23, boolean p24, AB.GG p25)
    {
        AB.id v2_3;
        AB.wB1 v0_0 = p23;
        if (!(p25 instanceof AB.Hd)) {
            v2_3 = new AB.Hd(p23, p25);
        } else {
            v2_3 = ((AB.Hd) p25);
            IllegalArgumentException v3_5 = ((AB.Hd) p25).j;
            if ((v3_5 & -2147483648) == 0) {
            } else {
                ((AB.Hd) p25).j = (v3_5 - -2147483648);
            }
        }
        AB.qy1 v4_4;
        IllegalArgumentException v1_7;
        Integer v6_15;
        AB.qy1 v4_1;
        IllegalArgumentException v3_0;
        AB.id v2_1;
        IllegalArgumentException v1_1 = v2_3.h;
        IllegalArgumentException v3_1 = AB.AH.a;
        AB.qy1 v4_2 = v2_3.j;
        AB.wB1 v5_0 = "";
        try {
            if (v4_2 == null) {
                AB.Nu0.d0(v1_1);
                v2_3.d = p23;
                v2_3.e = p23;
                v1_7 = p24;
                v2_3.g = p24;
                v2_3.j = 1;
                v4_4 = p23.V(v2_3);
                if (v4_4 != v3_1) {
                    v6_15 = p23;
                    AB.qy1 v4_7 = ((String) v4_4);
                    v0_0.getClass();
                    AB.wB1 v0_37 = AB.me.X(v4_7, "/v2/client-config");
                    if (v0_37 != null) {
                        AB.wB1 v0_39 = v6_15.W(v0_37.i, "application/json");
                        if (v1_7 == null) {
                            v0_39.F("Cache-Control");
                        } else {
                            IllegalArgumentException v1_14;
                            IllegalArgumentException v1_12 = java.util.concurrent.TimeUnit.SECONDS;
                            AB.uw0.I(v1_12, "timeUnit");
                            AB.Ee v8_22 = v1_12.toSeconds(((long) 0));
                            if (v8_22 <= 2147483647) {
                                v1_14 = ((int) v8_22);
                            } else {
                                v1_14 = 2147483647;
                            }
                            IllegalArgumentException v1_15 = new AB.Ru;
                            v1_15(0, 0, v1_14, -1, 0, 0, 0, -1, -1, 0, 0, 0, 0);
                            v0_39.j(v1_15);
                        }
                        IllegalArgumentException v1_16 = v6_15.g;
                        v0_39.p();
                        v4_1 = v1_16.a(v0_39.i());
                        IllegalArgumentException v1_18 = new AB.Pz1();
                        try {
                            v2_3.d = v6_15;
                            v2_3.e = v4_1;
                            v2_3.f = v1_18;
                            v2_3.j = 2;
                            AB.wB1 v0_41 = AB.xA.n0(v4_1, v2_3);
                        } catch (AB.wB1 v0_1) {
                            v3_0 = v1_18;
                            v2_1 = v6_15;
                            AB.qy1 v4_3 = v4_1.n;
                            v2_1.getClass();
                            v3_1 = new AB.id(new AB.Ee(AB.me.L(v0_1, v4_3)), ((Integer) v3_0.a));
                        } catch (AB.wB1 v0_30) {
                            v2_1 = v6_15;
                            AB.wB1 v0_31 = v0_30.getMessage();
                            if (v0_31 != null) {
                                v5_0 = v0_31;
                            }
                            AB.wB1 v0_19 = AB.me.g0(v2_1, new AB.Ee(new AB.qe(v5_0)));
                            v3_1 = v0_19;
                        }
                        if (v0_41 != v3_1) {
                            v3_0 = v1_18;
                            v2_1 = v6_15;
                            v1_1 = v0_41;
                            IllegalArgumentException v1_5 = ((java.io.Closeable) v1_1);
                            try {
                                Integer v6_7;
                                Integer v6_1 = ((AB.yH1) v1_5);
                                v3_0.a = new Integer(v6_1.d);
                            } catch (AB.wB1 v0_28) {
                                Integer v6_14 = v0_28;
                                try {
                                    throw v6_14;
                                } catch (AB.wB1 v0_29) {
                                    Throwable v7_4 = v0_29;
                                    AB.uw0.K(v1_5, v6_14);
                                    throw v7_4;
                                }
                            }
                            if (v6_1.k()) {
                                AB.wB1 v0_9 = v6_1.g;
                                if (v0_9 != null) {
                                    if (v0_9.l() <= 65536) {
                                        AB.wB1 v0_10 = v0_9.h();
                                        v2_1.getClass();
                                        AB.wB1 v0_11 = AB.me.P(v0_10, 65536);
                                        if (v0_11 != null) {
                                            try {
                                                AB.Ee v8_3 = new AB.Fe(v2_1.f.b(AB.Oy.Companion.serializer(), new String(v0_11, AB.Zx.a)));
                                            } catch (AB.wB1 v0_15) {
                                                AB.wB1 v0_16 = v0_15.getMessage();
                                                if (v0_16 == null) {
                                                    v0_16 = "";
                                                }
                                                v8_3 = new AB.Ee(new AB.re(v0_16));
                                            } catch (AB.wB1 v0_13) {
                                                AB.wB1 v0_14 = v0_13.getMessage();
                                                if (v0_14 == null) {
                                                    v0_14 = "";
                                                }
                                                v8_3 = new AB.Ee(new AB.re(v0_14));
                                            }
                                            v0_19 = new AB.id(v8_3, new Integer(v6_1.d));
                                            AB.uw0.K(v1_5, 0);
                                        } else {
                                            v6_7 = new AB.id(new AB.Ee(new AB.re("Client routing configuration is too large")), new Integer(v6_1.d));
                                            AB.uw0.K(v1_5, 0);
                                        }
                                    } else {
                                        AB.wB1 v0_23 = new AB.Ee(new AB.re("Client routing configuration is too large"));
                                        AB.Ee v8_13 = new Integer(v6_1.d);
                                        v2_1.getClass();
                                        v6_7 = new AB.id(v0_23, v8_13);
                                        AB.uw0.K(v1_5, 0);
                                    }
                                } else {
                                    AB.wB1 v0_25 = new AB.Ee(AB.ue.a);
                                    AB.Ee v8_16 = new Integer(v6_1.d);
                                    v2_1.getClass();
                                    v6_7 = new AB.id(v0_25, v8_16);
                                    AB.uw0.K(v1_5, 0);
                                }
                            } else {
                                AB.wB1 v0_27 = new AB.Ee(new AB.te(v6_1.d));
                                AB.Ee v8_20 = new Integer(v6_1.d);
                                v2_1.getClass();
                                v6_7 = new AB.id(v0_27, v8_20);
                                AB.uw0.K(v1_5, 0);
                            }
                            v3_1 = v6_7;
                        }
                    } else {
                        v3_1 = AB.me.g0(v6_15, new AB.Ee(new AB.qe("Client routing configuration URL is invalid")));
                    }
                }
            } else {
                if (v4_2 == 1) {
                    AB.wB1 v0_35 = v2_3.g;
                    AB.qy1 v4_6 = ((AB.me) v2_3.e);
                    v6_15 = v2_3.d;
                    AB.Nu0.d0(v1_1);
                    v1_7 = v0_35;
                    v0_0 = v4_6;
                    v4_4 = v1_1;
                } else {
                    if (v4_2 != 2) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v3_0 = v2_3.f;
                        v4_1 = ((AB.qy1) v2_3.e);
                        v2_1 = v2_3.d;
                        AB.Nu0.d0(v1_1);
                    }
                }
            }
        } catch (AB.wB1 v0_1) {
        } catch (AB.wB1 v0_30) {
        }
        return v3_1;
    }

    public static AB.id g0(AB.me p3, AB.Ee p4)
    {
        Integer v0_0 = 0;
        int v1_0 = p4.a;
        if (v1_0 != 0) {
            int v1_1;
            if (!(v1_0 instanceof AB.te)) {
                v1_1 = 0;
            } else {
                v1_1 = ((AB.te) v1_0);
            }
            if (v1_1 != 0) {
                v0_0 = Integer.valueOf(v1_1.a);
            }
        }
        p3.getClass();
        return new AB.id(p4, v0_0);
    }

    public static final Object h(AB.me p9, String p10, AB.GG p11)
    {
        AB.id v0_1;
        p9.getClass();
        if (!(p11 instanceof AB.Pd)) {
            v0_1 = new AB.Pd(p9, p11);
        } else {
            v0_1 = ((AB.Pd) p11);
            String v1_9 = ((AB.Pd) p11).h;
            if ((v1_9 & -2147483648) == 0) {
            } else {
                ((AB.Pd) p11).h = (v1_9 - -2147483648);
            }
        }
        AB.we v10_2;
        AB.Ee v11_1 = v0_1.f;
        String v1_8 = AB.AH.a;
        int v2_0 = v0_1.h;
        String v3_0 = "";
        try {
            if (v2_0 == 0) {
                AB.Nu0.d0(v11_1);
                AB.we v10_5 = AB.me.X(p10, "/v2/resolvers/killswitch");
                if (v10_5 != null) {
                    AB.we v10_7 = p9.W(v10_5.i, "application/json");
                    AB.Ee v11_7 = p9.g;
                    v10_7.p();
                    v10_2 = v11_7.a(v10_7.i());
                    v0_1.d = p9;
                    v0_1.e = v10_2;
                    v0_1.h = 1;
                    v11_1 = AB.xA.n0(v10_2, v0_1);
                    if (v11_1 != v1_8) {
                        AB.Ee v11_10 = ((java.io.Closeable) v11_1);
                        try {
                            AB.id v0_4;
                            AB.id v0_17 = ((AB.yH1) v11_10);
                        } catch (AB.id v0_9) {
                            try {
                                throw v0_9;
                            } catch (String v1_7) {
                                AB.uw0.K(v11_10, v0_9);
                                throw v1_7;
                            }
                        }
                        if (v0_17.k()) {
                            String v1_12 = AB.me.Q(p9, v0_17.g);
                            if (v1_12 != null) {
                                try {
                                    AB.Ee v4_0 = new AB.Fe(new AB.MF1(p9.f.b(AB.HE1.Companion.serializer(), v1_12), v1_12));
                                } catch (String v1_15) {
                                    String v1_16 = v1_15.getMessage();
                                    if (v1_16 == null) {
                                        v1_16 = "";
                                    }
                                    v4_0 = new AB.Ee(new AB.re(v1_16));
                                } catch (String v1_13) {
                                    String v1_14 = v1_13.getMessage();
                                    if (v1_14 == null) {
                                        v1_14 = "";
                                    }
                                    v4_0 = new AB.Ee(new AB.re(v1_14));
                                }
                                v0_4 = new AB.id(v4_0, new Integer(v0_17.d));
                                AB.uw0.K(v11_10, 0);
                            } else {
                                v0_4 = new AB.id(new AB.Ee(new AB.re("Resolver kill-switch response is too large")), new Integer(v0_17.d));
                                AB.uw0.K(v11_10, 0);
                            }
                        } else {
                            String v1_6 = new AB.Ee(new AB.te(v0_17.d));
                            AB.Ee v4_8 = new Integer(v0_17.d);
                            p9.getClass();
                            v0_4 = new AB.id(v1_6, v4_8);
                            AB.uw0.K(v11_10, 0);
                        }
                        v1_8 = v0_4;
                    } else {
                    }
                } else {
                    v1_8 = AB.me.g0(p9, new AB.Ee(new AB.qe("Resolver kill-switch URL is invalid")));
                }
            } else {
                if (v2_0 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    AB.id v9_6 = v0_1.e;
                    AB.we v10_12 = v0_1.d;
                    try {
                        AB.Nu0.d0(v11_1);
                        v10_2 = v9_6;
                        p9 = v10_12;
                    } catch (AB.Ee v11_4) {
                        IllegalArgumentException v8_2 = v10_2;
                        v10_2 = p9;
                        p9 = v8_2;
                        AB.we v10_3 = v10_2.n;
                        p9.getClass();
                        AB.id v9_3 = AB.me.g0(p9, new AB.Ee(AB.me.L(v11_4, v10_3)));
                        v1_8 = v9_3;
                    } catch (AB.id v9_1) {
                        AB.id v9_2 = v9_1.getMessage();
                        if (v9_2 != null) {
                            v3_0 = v9_2;
                        }
                        v9_3 = AB.me.g0(v10_2, new AB.Ee(new AB.qe(v3_0)));
                    }
                }
            }
        } catch (AB.Ee v11_4) {
        } catch (AB.we v10_1) {
            v10_2 = p9;
            v9_1 = v10_1;
        }
        return v1_8;
    }

    public static final Object i(AB.me p8, String p9, String p10, AB.GG p11)
    {
        Integer v0_1;
        p8.getClass();
        if (!(p11 instanceof AB.Sd)) {
            v0_1 = new AB.Sd(p8, p11);
        } else {
            v0_1 = ((AB.Sd) p11);
            AB.Ee v1_17 = ((AB.Sd) p11).h;
            if ((v1_17 & -2147483648) == 0) {
            } else {
                ((AB.Sd) p11).h = (v1_17 - -2147483648);
            }
        }
        String v9_2;
        String v11_1 = v0_1.f;
        AB.Ee v1_5 = AB.AH.a;
        AB.re v2_7 = v0_1.h;
        IllegalArgumentException v3_0 = "";
        try {
            if (v2_7 == null) {
                AB.Nu0.d0(v11_1);
                String v9_5 = AB.me.X(p9, "/v2/resolvers/manifest");
                if (v9_5 == null) {
                    v1_5 = AB.me.g0(p8, new AB.Ee(new AB.qe("Resolver manifest URL is invalid")));
                } else {
                    String v9_8 = v9_5.f();
                    v9_8.b("channel", "stable");
                    String v9_11 = p8.W(v9_8.c().i, "application/json");
                    if (p10 != null) {
                        if (AB.r22.s0(p10)) {
                            p10 = 0;
                        }
                        if (p10 != null) {
                            v9_11.u("If-None-Match", p10);
                        }
                    }
                    AB.id v10_20 = p8.g;
                    v9_11.p();
                    v9_2 = v10_20.a(v9_11.i());
                    v0_1.d = p8;
                    v0_1.e = v9_2;
                    v0_1.h = 1;
                    v11_1 = AB.xA.n0(v9_2, v0_1);
                    if (v11_1 != v1_5) {
                        String v11_12 = ((java.io.Closeable) v11_1);
                        try {
                            AB.id v10_22 = ((AB.yH1) v11_12);
                            Integer v0_19 = v10_22.d;
                        } catch (AB.id v10_14) {
                            try {
                                throw v10_14;
                            } catch (Integer v0_17) {
                                AB.uw0.K(v11_12, v10_14);
                                throw v0_17;
                            }
                        }
                        if (v0_19 != 304) {
                            AB.id v10_3;
                            if (v10_22.k()) {
                                Integer v0_23 = AB.me.Q(p8, v10_22.g);
                                if (v0_23 != null) {
                                    try {
                                    } catch (Integer v0_5) {
                                        Integer v0_6 = v0_5.getMessage();
                                        if (v0_6 == null) {
                                            v0_6 = "";
                                        }
                                        v10_3 = new AB.id(new AB.Ee(new AB.re(v0_6)), new Integer(v10_22.d));
                                        AB.uw0.K(v11_12, 0);
                                    } catch (Integer v0_24) {
                                        Integer v0_2 = v0_24.getMessage();
                                        if (v0_2 == null) {
                                            v0_2 = "";
                                        }
                                        v10_3 = new AB.id(new AB.Ee(new AB.re(v0_2)), new Integer(v10_22.d));
                                        AB.uw0.K(v11_12, 0);
                                    }
                                    v10_3 = new AB.id(new AB.Fe(new AB.aF1(((AB.YE1) p8.f.b(AB.YE1.Companion.serializer(), v0_23)), v0_23, AB.yH1.j(v10_22, "ETag"))), new Integer(v10_22.d));
                                    AB.uw0.K(v11_12, 0);
                                } else {
                                    v10_3 = new AB.id(new AB.Ee(new AB.re("Resolver manifest response is too large")), new Integer(v10_22.d));
                                    AB.uw0.K(v11_12, 0);
                                }
                            } else {
                                Integer v0_14 = new AB.Ee(new AB.te(v10_22.d));
                                AB.Ee v1_13 = new Integer(v10_22.d);
                                p8.getClass();
                                v10_3 = new AB.id(v0_14, v1_13);
                                AB.uw0.K(v11_12, 0);
                            }
                            v1_5 = v10_3;
                        } else {
                            AB.id v10_13 = new AB.Fe(AB.bF1.a);
                            AB.Ee v1_16 = new Integer(v0_19);
                            p8.getClass();
                            Integer v0_16 = new AB.id(v10_13, v1_16);
                            AB.uw0.K(v11_12, 0);
                            v1_5 = v0_16;
                        }
                    } else {
                    }
                }
            } else {
                if (v2_7 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    AB.id v8_6 = v0_1.e;
                    String v9_14 = v0_1.d;
                    try {
                        AB.Nu0.d0(v11_1);
                        v9_2 = v8_6;
                        p8 = v9_14;
                    } catch (AB.id v10_17) {
                        IllegalArgumentException v7_2 = v9_2;
                        v9_2 = p8;
                        p8 = v7_2;
                        String v9_3 = v9_2.n;
                        p8.getClass();
                        AB.id v8_3 = AB.me.g0(p8, new AB.Ee(AB.me.L(v10_17, v9_3)));
                        v1_5 = v8_3;
                    } catch (AB.id v8_1) {
                        AB.id v8_2 = v8_1.getMessage();
                        if (v8_2 != null) {
                            v3_0 = v8_2;
                        }
                        v8_3 = AB.me.g0(v9_2, new AB.Ee(new AB.qe(v3_0)));
                    }
                }
            }
        } catch (AB.id v10_17) {
        } catch (String v9_1) {
            v9_2 = p8;
            v8_1 = v9_1;
        }
        return v1_5;
    }

    public static final Object j(AB.me p48, AB.hd p49, String p50, AB.GG p51)
    {
        AB.ce v8_1;
        if (!(p51 instanceof AB.ce)) {
            v8_1 = new AB.ce(p48, p51);
        } else {
            v8_1 = ((AB.ce) p51);
            AB.Js0 v9_6 = ((AB.ce) p51).m;
            if ((v9_6 & -2147483648) == 0) {
            } else {
                ((AB.ce) p51).m = (v9_6 - -2147483648);
            }
        }
        Object v14_0;
        Object v2_5;
        int v11_5;
        AB.Z5 v1_1;
        AB.Z5 v1_4;
        AB.Rf1 v15_0;
        Object v14_1;
        AB.Js0 v0_3;
        Object v2_4;
        AB.qe v12_0;
        int v10_0;
        AB.Js0 v0_1;
        AB.Rf1 v15_2;
        int v10_1;
        Object v2_0 = v8_1.k;
        AB.Js0 v9_0 = AB.AH.a;
        int v10_2 = v8_1.m;
        try {
            if (v10_2 == 0) {
                AB.Nu0.d0(v2_0);
                v10_0 = p48.G;
                if (v10_0 != 0) {
                    Object v2_10 = p49.f;
                    if (v2_10 == null) {
                        v2_10 = p48.A;
                    }
                    AB.uw0.I(v2_10, "<this>");
                    try {
                        int v11_10 = new AB.Is0();
                        v11_10.g(0, v2_10);
                        Object v2_18 = v11_10.c();
                    } catch (IllegalArgumentException) {
                        v2_18 = 0;
                    }
                    if (v2_18 == null) {
                        v9_0 = AB.me.g0(p48, new AB.Ee(new AB.qe("MovieBox base URL is invalid")));
                    } else {
                        Object v14_4;
                        Object v2_25 = v2_18.f();
                        v2_25.a(AB.r22.B0(p49.b, "/"));
                        if (!p49.g) {
                            int v11_16 = ((Iterable) p49.c);
                            v14_4 = new java.util.ArrayList();
                            int v11_17 = v11_16.iterator();
                            while (v11_17.hasNext()) {
                                AB.Rf1 v15_5 = v11_17.next();
                                if (!AB.uw0.A(((String) ((AB.Rf1) v15_5).a), "host")) {
                                    v14_4.add(v15_5);
                                }
                            }
                        } else {
                            v14_4 = p49.c;
                        }
                        String v3_41 = ((Iterable) v14_4).iterator();
                        while (v3_41.hasNext()) {
                            int v11_2 = ((AB.Rf1) v3_41.next());
                            java.util.List v13_3 = ((String) v11_2.a);
                            int v11_3 = v11_2.b;
                            AB.uw0.H(v11_3, "component2(...)");
                            v2_25.b(v13_3, ((String) v11_3));
                        }
                        if (!p49.q) {
                            v11_5 = p50;
                            v15_0 = p48;
                            v0_3 = 0;
                            v14_0 = p49;
                            v1_4 = v14_4;
                            v10_1 = v2_25;
                            v2_4 = v10_0;
                            if (!v14_0.n) {
                                v12_0 = v2_4;
                                v2_5 = v15_0.a;
                                int v20_0;
                                int v16_0;
                                AB.y01 v26_0;
                                AB.Rf1 v15_3;
                                String v6_0 = ((Number) v15_0.j.g()).longValue();
                                String v3_9 = v14_0.a;
                                java.util.List v13_6 = v14_0.b;
                                String v4_0 = v14_0.d;
                                byte[] v5_0 = v14_0.k;
                                AB.Js0 v24 = v9_0;
                                AB.Js0 v9_2 = v14_0.l;
                                String v49_1 = v0_3;
                                AB.Js0 v0_7 = v14_0.m;
                                v12_0.getClass();
                                AB.ce v25 = v8_1;
                                String v50_1 = v11_5;
                                int v19_0 = v10_1;
                                AB.uw0.I(v3_9, "method");
                                AB.uw0.I(v13_6, "requestPath");
                                AB.uw0.I(v1_4, "queryParameters");
                                if (v0_7 == null) {
                                    v20_0 = v2_5;
                                    v26_0 = v15_0;
                                    v15_3 = 0;
                                    v16_0 = 1;
                                } else {
                                    AB.Js0 v0_9 = new java.util.LinkedHashMap();
                                    AB.Z5 v1_10 = AB.Az.g1(((Iterable) v1_4), "&", 0, 0, new AB.We0(5), 30);
                                    v20_0 = v2_5;
                                    Object v2_9 = new char[1];
                                    v26_0 = v15_0;
                                    v15_3 = 0;
                                    v2_9[0] = 38;
                                    int v10_9 = 6;
                                    AB.Z5 v1_13 = ((Iterable) AB.r22.G0(v1_10, v2_9, 0, 6)).iterator();
                                    while (v1_13.hasNext()) {
                                        Object v2_45 = ((String) v1_13.next());
                                        int v48_1 = v1_13;
                                        AB.Z5 v1_51 = AB.r22.p0(v2_45, 61, 0, 0, v10_9);
                                        try {
                                            if (v1_51 >= null) {
                                                int v10_13 = v2_45.substring(0, v1_51);
                                                AB.uw0.H(v10_13, "substring(...)");
                                                int v10_14 = java.net.URLDecoder.decode(v10_13, "UTF-8");
                                                AB.Z5 v1_53 = v2_45.substring((v1_51 + 1));
                                                AB.uw0.H(v1_53, "substring(...)");
                                                AB.Z5 v1_54 = java.net.URLDecoder.decode(v1_53, "UTF-8");
                                                AB.uw0.F(v10_14);
                                                if (v10_14.length() > 0) {
                                                    v0_9.put(v10_14, v1_54);
                                                }
                                            }
                                            v1_13 = v48_1;
                                            v10_9 = 6;
                                        } catch (IllegalArgumentException) {
                                        }
                                    }
                                    v16_0 = 1;
                                    Object v2_12 = AB.Q90.a;
                                    if (v0_9.size() != 0) {
                                        AB.ce v8_3 = v0_9.entrySet().iterator();
                                        if (v8_3.hasNext()) {
                                            AB.Z5 v1_18 = ((java.util.Map$Entry) v8_3.next());
                                            if (v8_3.hasNext()) {
                                                v2_12 = new java.util.ArrayList(v0_9.size());
                                                v2_12.add(new AB.Rf1(v1_18.getKey(), v1_18.getValue()));
                                                do {
                                                    AB.Js0 v0_14 = ((java.util.Map$Entry) v8_3.next());
                                                    v2_12.add(new AB.Rf1(v0_14.getKey(), v0_14.getValue()));
                                                } while(v8_3.hasNext());
                                            } else {
                                                v1_4 = AB.Bz.c0(new AB.Rf1(v1_18.getKey(), v1_18.getValue()));
                                                AB.Js0 v0_25 = AB.Az.g1(((Iterable) AB.Az.v1(((Iterable) v1_4), new AB.nd1(5))), "&", 0, 0, new AB.We0(6), 30);
                                                if (v0_25.length() != 0) {
                                                    v13_6 = AB.Qz.m(v13_6, "?", v0_25);
                                                }
                                                AB.Z5 v1_27;
                                                if (v4_0 == null) {
                                                    v1_27 = 0;
                                                } else {
                                                    v1_27 = v4_0.getBytes(AB.Zx.a);
                                                    AB.uw0.H(v1_27, "getBytes(...)");
                                                }
                                                // Both branches of the condition point to the same code.
                                                // if ((v9_2 == null) && (v1_27 != null)) {
                                                    String v4_1;
                                                    if (v1_27 == null) {
                                                        v4_1 = 0;
                                                    } else {
                                                        v4_1 = Integer.valueOf(v1_27.length).toString();
                                                    }
                                                    // Both branches of the condition point to the same code.
                                                    // if (v4_1 != null) {
                                                        AB.Z5 v1_29;
                                                        if (v1_27 == null) {
                                                            v1_29 = 0;
                                                        } else {
                                                            AB.Z5 v1_30 = java.security.MessageDigest.getInstance("MD5").digest(v1_27);
                                                            AB.uw0.H(v1_30, "digest(...)");
                                                            v1_29 = AB.Xi.S0(v1_30, "", 0, 0, new AB.Ic(25), 30);
                                                        }
                                                        // Both branches of the condition point to the same code.
                                                        // if (v1_29 != null) {
                                                            AB.Z5 v1_33 = v3_9.toUpperCase(java.util.Locale.ROOT);
                                                            AB.uw0.H(v1_33, "toUpperCase(...)");
                                                            // Both branches of the condition point to the same code.
                                                            // if (v5_0 != null) {
                                                                int v11_11;
                                                                Object v2_24;
                                                                String.valueOf(v6_0);
                                                                AB.Z5 v1_36 = AB.Az.g1(((Iterable) AB.Bz.d0(new String[] {v1_33, v13_6}))), "\n", 0, 0, 0, 62);
                                                                String v3_12 = javax.crypto.Mac.getInstance("HmacMD5");
                                                                v3_12.init(new javax.crypto.spec.SecretKeySpec(((byte[]) v12_0.b), "HmacMD5"));
                                                                String v4_11 = AB.Zx.a;
                                                                AB.Z5 v1_38 = v1_36.getBytes(v4_11);
                                                                AB.uw0.H(v1_38, "getBytes(...)");
                                                                AB.Js0 v0_27 = v3_12.doFinal(v1_38);
                                                                AB.uw0.H(v0_27, "doFinal(...)");
                                                                AB.Js0 v0_28 = AB.bp.b(AB.bp.c, v0_27);
                                                                AB.uw0.I(v13_6, "signedPath");
                                                                if (!v14_0.o) {
                                                                    v11_11 = v26_0;
                                                                    if ((!v14_0.p) && ((!AB.uw0.A(v14_0.b, "/wefeed-mobile-bff/subject-api/resource")) || (!v14_0.n))) {
                                                                        if (!v14_0.n) {
                                                                            v2_24 = v11_11.a;
                                                                        } else {
                                                                            v2_24 = v20_0;
                                                                        }
                                                                    } else {
                                                                        v2_24 = AB.y01.a(v20_0.b(), 0, 0, 0, 0, 0, 0, v11_11.K, 0, 0, 0, 0, AB.Nu0.t(), 0, 0, 0, 0, 0, 0, 16645887);
                                                                    }
                                                                } else {
                                                                    v11_11 = v26_0;
                                                                    try {
                                                                        Object v2_26 = v11_11.J;
                                                                    } catch (AB.Js0 v0_29) {
                                                                        throw v0_29;
                                                                    }
                                                                    if (v2_26 == null) {
                                                                        v2_26 = v20_0.b();
                                                                        v11_11.J = v2_26;
                                                                    }
                                                                    v2_24 = AB.y01.a(v2_26, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, AB.Nu0.t(), 0, 0, 0, 0, 0, 0, 16646143);
                                                                }
                                                                AB.Z5 v1_49 = new AB.Z5();
                                                                v1_49.c = v19_0.c();
                                                                v1_49.u("User-Agent", "okhttp/4.12.0");
                                                                byte[] v5_4 = v2_24.x;
                                                                if (v5_4 == null) {
                                                                    v5_4 = "2";
                                                                }
                                                                v1_49.u("X-Play-Mode", v5_4);
                                                                byte[] v5_5 = v2_24.t;
                                                                if (v5_5 == null) {
                                                                    v5_5 = "0";
                                                                }
                                                                v1_49.u("X-Family-Mode", v5_5);
                                                                byte[] v5_6 = v2_24.u;
                                                                if (v5_6 == null) {
                                                                    v5_6 = "1";
                                                                }
                                                                AB.Rf1 v22;
                                                                v1_49.u("X-Idle-Data", v5_6);
                                                                if ((!v14_0.o) && ((!v14_0.p) && ((!AB.uw0.A(v14_0.b, "/wefeed-mobile-bff/subject-api/resource")) || (!v14_0.n)))) {
                                                                    v22 = v15_3;
                                                                } else {
                                                                    v22 = v16_0;
                                                                }
                                                                v1_49.u("X-Client-Info", AB.me.m(v11_11, v2_24, 0, 0, 0, v14_0.n, v22, 14));
                                                                v1_49.u("X-Client-Status", "0");
                                                                byte[] v5_11 = new StringBuilder();
                                                                v5_11.append(v6_0);
                                                                v5_11.append("|2|");
                                                                v5_11.append(v0_28);
                                                                v1_49.u("x-tr-signature", v5_11.toString());
                                                                if (v14_0.n) {
                                                                    AB.Js0 v0_32 = v2_24.r;
                                                                    if (v0_32 != null) {
                                                                        v1_49.u("X-Client-Build", v0_32);
                                                                    }
                                                                    AB.Js0 v0_33 = v2_24.s;
                                                                    if (v0_33 != null) {
                                                                        v1_49.u("X-Content-Mode", v0_33);
                                                                    }
                                                                    AB.Js0 v0_34 = v2_24.q;
                                                                    if (v0_34 != null) {
                                                                        v1_49.u("X-Child-UID", v0_34);
                                                                    }
                                                                    AB.Js0 v0_35 = v2_24.w;
                                                                    if (v0_35 != null) {
                                                                        v1_49.u("X-PM-Level", v0_35);
                                                                    }
                                                                    AB.Js0 v0_36 = v2_24.v;
                                                                    if (v0_36 != null) {
                                                                        v1_49.u("X-PM-Active", v0_36);
                                                                    }
                                                                }
                                                                AB.Js0 v0_37 = v14_0.k;
                                                                if (v0_37 != null) {
                                                                    v1_49.u("Accept", v0_37);
                                                                }
                                                                AB.Js0 v0_38 = v14_0.l;
                                                                if (v0_38 != null) {
                                                                    v1_49.u("Content-Type", v0_38);
                                                                }
                                                                if (v50_1 != null) {
                                                                    v1_49.u("Authorization", "Bearer ".concat(v50_1));
                                                                } else {
                                                                    Object v2_36 = String.valueOf(((Number) v11_11.j.g()).longValue());
                                                                    AB.uw0.I(v2_36, "<this>");
                                                                    String v3_29 = new StringBuilder(v2_36).reverse();
                                                                    AB.uw0.H(v3_29, "reverse(...)");
                                                                    String v3_31 = v3_29.toString().getBytes(v4_11);
                                                                    AB.uw0.H(v3_31, "getBytes(...)");
                                                                    byte[] v5_13 = java.security.MessageDigest.getInstance("MD5").digest(v3_31);
                                                                    AB.uw0.H(v5_13, "digest(...)");
                                                                    String v3_34 = AB.Xi.S0(v5_13, "", 0, 0, new AB.Ic(25), 30);
                                                                    String v4_16 = new StringBuilder();
                                                                    v4_16.append(v2_36);
                                                                    v4_16.append(",");
                                                                    v4_16.append(v3_34);
                                                                    v1_49.u("X-Client-Token", v4_16.toString());
                                                                }
                                                                AB.Js0 v0_43 = ((Iterable) v14_0.j).iterator();
                                                                while (v0_43.hasNext()) {
                                                                    Object v2_41 = ((AB.Rf1) v0_43.next());
                                                                    String v3_36 = ((String) v2_41.a);
                                                                    Object v2_42 = v2_41.b;
                                                                    AB.uw0.H(v2_42, "component2(...)");
                                                                    v1_49.u(v3_36, ((String) v2_42));
                                                                }
                                                                AB.me.Y(v1_49, v14_0);
                                                                AB.ce v8_13 = v25;
                                                                v8_13.d = 0;
                                                                v8_13.e = 0;
                                                                v8_13.f = 0;
                                                                v8_13.g = 0;
                                                                v8_13.h = 0;
                                                                v8_13.i = 0;
                                                                v8_13.j = 0;
                                                                v8_13.m = 3;
                                                                v2_0 = v11_11.u(v1_49, v14_0, v49_1, v8_13);
                                                                AB.Js0 v0_47 = v24;
                                                                if (v2_0 != v0_47) {
                                                                    v9_0 = v2_0;
                                                                } else {
                                                                    v9_0 = v0_47;
                                                                }
                                                            // }
                                                        // }
                                                    // }
                                                // }
                                            }
                                        }
                                    }
                                    v1_4 = v2_12;
                                }
                            } else {
                                try {
                                    String v3_4 = v15_0.b;
                                    v8_1.d = v15_0;
                                    v8_1.e = v14_0;
                                    v8_1.f = v11_5;
                                    v8_1.g = v2_4;
                                    v8_1.h = v10_1;
                                    v8_1.i = ((java.util.List) v1_4);
                                    v8_1.j = v0_3;
                                    v8_1.m = 2;
                                    String v3_5 = v3_4.a(v8_1);
                                } catch (AB.Js0 v0_4) {
                                    v11_5 = v15_0;
                                    AB.Js0 v0_5 = v0_4.getMessage();
                                    if (v0_5 == null) {
                                        v0_5 = "";
                                    }
                                    v9_0 = AB.me.g0(v11_5, new AB.Ee(new AB.qe(v0_5)));
                                }
                                if (v3_5 != v9_0) {
                                    v12_0 = v2_4;
                                    v2_0 = v3_5;
                                    v14_1 = v11_5;
                                    v11_5 = v15_0;
                                    v15_2 = v14_0;
                                    v2_5 = ((AB.y01) v2_0);
                                    v15_0 = v11_5;
                                    v11_5 = v14_1;
                                    v14_0 = v15_2;
                                }
                            }
                        } else {
                            String v3_43 = p48.h;
                            v8_1.d = p48;
                            v8_1.e = p49;
                            v11_5 = p50;
                            v8_1.f = p50;
                            v8_1.g = v10_0;
                            v8_1.h = v2_25;
                            v8_1.i = ((java.util.List) v14_4);
                            v8_1.m = 1;
                            String v3_0 = v3_43.a(v8_1);
                            if (v3_0 != v9_0) {
                                v15_0 = p48;
                                v0_1 = v14_4;
                                v14_0 = p49;
                                v1_1 = v2_25;
                                v2_0 = v3_0;
                                v1_4 = v0_1;
                                v0_3 = ((AB.y11) v2_0);
                                v2_4 = v10_0;
                                v10_1 = v1_1;
                            }
                        }
                    }
                } else {
                    v9_0 = AB.me.g0(p48, new AB.Ee(new AB.qe("MovieBox Gateway secret is missing")));
                }
            } else {
                if (v10_2 == 1) {
                    v0_1 = ((java.util.List) v8_1.i);
                    v1_1 = v8_1.h;
                    v10_0 = v8_1.g;
                    v11_5 = v8_1.f;
                    v14_0 = v8_1.e;
                    v15_0 = v8_1.d;
                    AB.Nu0.d0(v2_0);
                } else {
                    if (v10_2 == 2) {
                        v0_3 = v8_1.j;
                        v1_4 = ((java.util.List) v8_1.i);
                        v10_1 = v8_1.h;
                        v12_0 = v8_1.g;
                        v14_1 = v8_1.f;
                        v15_2 = v8_1.e;
                        v11_5 = v8_1.d;
                        AB.Nu0.d0(v2_0);
                    } else {
                        if (v10_2 != 3) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            AB.Nu0.d0(v2_0);
                        }
                    }
                }
            }
        } catch (AB.Js0 v0_6) {
            throw v0_6;
        } catch (AB.Js0 v0_4) {
        }
        return v9_0;
    }

    public static String k(String p8)
    {
        boolean v0_1 = new StringBuilder();
        int v2_0 = new char[1];
        v2_0[0] = 47;
        String v8_3 = AB.r22.V0(p8, v2_0);
        int v2_1 = 0;
        int v3_0 = 0;
        while (v2_1 < v8_3.length()) {
            int v5_1 = v8_3.charAt(v2_1);
            if (!Character.isLetterOrDigit(v5_1)) {
                if ((v3_0 == 0) && (v0_1.length() > 0)) {
                    v0_1.append(95);
                    v3_0 = 1;
                }
            } else {
                v0_1.append(Character.toLowerCase(v5_1));
                v3_0 = 0;
            }
            v2_1++;
        }
        String v8_1 = v0_1.toString();
        AB.uw0.H(v8_1, "toString(...)");
        boolean v0_3 = new char[1];
        v0_3[0] = 95;
        String v8_2 = AB.r22.W0(v8_1, v0_3);
        if (AB.r22.s0(v8_2)) {
            v8_2 = "root";
        }
        return v8_2;
    }

    public static String l(String p2)
    {
        AB.uw0.I(p2, "<this>");
        try {
            AB.Is0 v1_1 = new AB.Is0();
            v1_1.g(0, p2);
            AB.Js0 v0_2 = v1_1.c();
        } catch (IllegalArgumentException) {
        }
        if (v0_2 == null) {
            String v2_1 = "invalid";
        } else {
            v2_1 = v0_2.d;
            if (v2_1 == null) {
            }
        }
        return v2_1;
    }

    public static String m(AB.me p24, AB.y01 p25, String p26, String p27, int p28, boolean p29, boolean p30, int p31)
    {
        int v2_1;
        if ((p31 & 1) == 0) {
            v2_1 = p25;
        } else {
            v2_1 = p24.a;
        }
        StringBuilder v3_0;
        if ((p31 & 2) == 0) {
            v3_0 = p26;
        } else {
            v3_0 = v2_1.a;
        }
        String v4_4;
        if ((p31 & 4) == 0) {
            v4_4 = p27;
        } else {
            v4_4 = v2_1.b;
        }
        int v5_2;
        if ((p31 & 8) == 0) {
            v5_2 = p28;
        } else {
            v5_2 = v2_1.c;
        }
        int v1_6;
        if ((p31 & 16) == 0) {
            v1_6 = p29;
        } else {
            v1_6 = 0;
        }
        int v6_4;
        if ((p31 & 32) == 0) {
            v6_4 = p30;
        } else {
            v6_4 = 0;
        }
        String v7_4 = AB.r22.U0(((String) p24.p.g())).toString();
        if (AB.r22.s0(v7_4)) {
            v7_4 = v2_1.l;
        }
        int v6_9;
        String v23 = v7_4;
        if (v6_4 == 0) {
            int v6_7 = ((String) p24.o.g());
            if (v6_7 != 0) {
                v6_9 = AB.r22.U0(v6_7).toString();
                if (v6_9 != 0) {
                    if (AB.r22.s0(v6_9)) {
                        v6_9 = 0;
                    }
                    if (v6_9 != 0) {
                        String v7_6;
                        String v9 = v6_9;
                        int v6_10 = "ps";
                        if (v1_6 == 0) {
                            v7_6 = "ps";
                        } else {
                            v7_6 = v2_1.f;
                        }
                        if (v1_6 != 0) {
                            v6_10 = v2_1.h;
                        }
                        int v1_10;
                        String v8_1 = v6_10;
                        if (v1_6 == 0) {
                            v1_10 = java.util.UUID.randomUUID().toString();
                            AB.uw0.F(v1_10);
                        } else {
                            v1_10 = v2_1.g;
                        }
                        String v0_3 = AB.y01.a(v2_1, v3_0, v4_4, v5_2, v7_6, v1_10, v8_1, v9, 0, v23, 0, 0, 0, 0, 0, 0, 0, 0, 0, 16774680).c(p24.f);
                        StringBuilder v3_1 = new StringBuilder(v0_3.length());
                        int v2_0 = 0;
                        while (v2_0 < v0_3.length()) {
                            String v4_1 = v0_3.charAt(v2_0);
                            if ((32 > v4_1) || (v4_1 >= 127)) {
                                v3_1.append("\\u");
                                AB.xA.Z(16);
                                String v4_2 = Integer.toString(v4_1, 16);
                                AB.uw0.H(v4_2, "toString(...)");
                                v3_1.append(AB.r22.y0(4, v4_2));
                            } else {
                                v3_1.append(v4_1);
                            }
                            v2_0++;
                        }
                        String v0_1 = v3_1.toString();
                        AB.uw0.H(v0_1, "toString(...)");
                        return v0_1;
                    }
                }
            }
            v6_9 = v2_1.i;
        } else {
            v6_9 = v2_1.i;
        }
    }

    public static Object t(AB.me p11, java.util.List p12, AB.I3 p13, AB.Gy0 p14, int p15, String p16, String p17, AB.DG p18, int p19)
    {
        int v7;
        if ((p19 & 8) == 0) {
            v7 = p15;
        } else {
            v7 = 200;
        }
        String v3;
        if ((p19 & 16) == 0) {
            v3 = p16;
        } else {
            v3 = 0;
        }
        String v5;
        if ((p19 & 32) == 0) {
            v5 = p17;
        } else {
            v5 = 0;
        }
        p11.getClass();
        AB.sd v10 = new AB.sd;
        v10(p11, v3, p12, v5, p13, v7, p14, 0);
        return AB.rf2.n0(AB.JQ.c, v10, p18);
    }

    public static String y(AB.x11 p4)
    {
        Object v4_7 = ((Iterable) p4.b.entrySet()).iterator();
        do {
            java.util.Map$Entry v0_0;
            String v1_1 = 0;
            if (!v4_7.hasNext()) {
                v0_0 = 0;
                break;
            } else {
                v0_0 = v4_7.next();
            }
        } while(!AB.y22.T(((String) ((java.util.Map$Entry) v0_0).getKey()), "X-Request-Id"));
        java.util.Map$Entry v0_1 = ((java.util.Map$Entry) v0_0);
        if (v0_1 != null) {
            Object v4_4 = ((java.util.List) v0_1.getValue());
            if (v4_4 != null) {
                v1_1 = ((String) AB.Az.a1(v4_4));
            }
        }
        return v1_1;
    }

    public static boolean z(String p3)
    {
        AB.uw0.I(p3, "<this>");
        int v1_2 = new AB.Is0();
        v1_2.g(0, p3);
        boolean v0_4 = v1_2.c();
        int v1_0 = 0;
        if (v0_4) {
            if (AB.uw0.A(v0_4.a, "https")) {
                if (!AB.s11.a(p3)) {
                    v1_0 = 1;
                }
            }
        }
        return v1_0;
    }

    public final Object A(int p30, int p31, AB.GG p32, String p33)
    {
        AB.Fe v2_4;
        if (!(p32 instanceof AB.Id)) {
            v2_4 = new AB.Id(this, p32);
        } else {
            v2_4 = ((AB.Id) p32);
            java.util.Iterator v3_7 = ((AB.Id) p32).j;
            if ((v3_7 & -2147483648) == 0) {
            } else {
                ((AB.Id) p32).j = (v3_7 - -2147483648);
            }
        }
        AB.me v9_0;
        String v6_7;
        boolean v8_5;
        java.util.ArrayList v4_3;
        AB.Fe v2_2;
        AB.Fe v1_9;
        AB.Fe v1_8 = v2_4.h;
        java.util.Iterator v3_6 = AB.AH.a;
        java.util.ArrayList v4_2 = v2_4.j;
        if (v4_2 == null) {
            AB.Nu0.d0(v1_8);
            v2_4.d = this;
            v1_9 = p33;
            v2_4.e = p33;
            v4_3 = p30;
            v2_4.f = p30;
            v8_5 = p31;
            v2_4.g = p31;
            v2_4.j = 1;
            v6_7 = this.V(v2_4);
            if (v6_7 != v3_6) {
                v9_0 = this;
                String v6_9 = ((String) v6_7);
                AB.hd v10 = new AB.hd;
                AB.Fe v1_13 = v10;
                v10("GET", "/wefeed-mobile-bff/caption-api/get-local-captions", AB.Bz.d0(new AB.Rf1[] {new AB.Rf1("subjectId", v1_9), new AB.Rf1("se", String.valueOf(v4_3)), new AB.Rf1("ep", String.valueOf(v8_5))})), 0, AB.gd.b, 0, v6_9, 0, 0, 0, 0, 0, 0, 0, 0, 0, 130920);
                java.util.ArrayList v4_9 = AB.jF0.Companion.serializer();
                v2_4.d = v6_9;
                v2_4.e = 0;
                v2_4.j = 2;
                v1_8 = v9_0.s(v1_13, v4_9, v2_4);
                if (v1_8 != v3_6) {
                    v2_2 = v6_9;
                } else {
                    return v3_6;
                }
            } else {
                return v3_6;
            }
        } else {
            if (v4_2 == 1) {
                java.util.ArrayList v4_4 = v2_4.g;
                String v6_8 = v2_4.f;
                boolean v8_6 = v2_4.e;
                v9_0 = ((AB.me) v2_4.d);
                AB.Nu0.d0(v1_8);
                v6_7 = v1_8;
                v1_9 = v8_6;
                v8_5 = v4_4;
                v4_3 = v6_8;
            } else {
                if (v4_2 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v2_2 = ((String) v2_4.d);
                    AB.Nu0.d0(v1_8);
                }
            }
        }
        AB.Fe v1_1 = ((AB.Ge) v1_8);
        if (!(v1_1 instanceof AB.Ee)) {
            if (!(v1_1 instanceof AB.Fe)) {
                throw new AB.SA(0);
            } else {
                AB.Fe v1_6 = ((AB.jF0) ((AB.Fe) v1_1).a);
                java.util.Iterator v3_3 = ((Iterable) v1_6.b());
                java.util.ArrayList v4_1 = new java.util.ArrayList();
                java.util.Iterator v3_5 = v3_3.iterator();
                while (v3_5.hasNext()) {
                    AB.hF0 v5_2 = ((AB.hF0) v3_5.next());
                    AB.uw0.I(v2_2, "<this>");
                    try {
                        String v6_2 = new AB.Is0();
                        v6_2.g(0, v2_2);
                        String v6_3 = v6_2.c();
                    } catch (IllegalArgumentException) {
                        v6_3 = 0;
                    }
                    String v6_4;
                    if (v6_3 == null) {
                        v6_4 = 0;
                    } else {
                        v6_4 = v6_3.k(AB.r22.U0(v5_2.e()).toString());
                    }
                    if ((!AB.r22.s0(v5_2.e())) && (v6_4 != null)) {
                        AB.hF0 v5_3 = AB.hF0.a(v5_2, v6_4.i);
                    } else {
                        v5_3 = 0;
                    }
                    if (v5_3 != null) {
                        v4_1.add(v5_3);
                    }
                }
                v1_6.getClass();
                v1_1 = new AB.Fe(AB.jF0.a(v4_1));
            }
        }
        return v1_1;
    }

    public final Object B(int p28, int p29, AB.b21 p30, AB.GG p31)
    {
        String v2_1;
        if (!(p31 instanceof AB.Jd)) {
            v2_1 = new AB.Jd(this, p31);
        } else {
            v2_1 = ((AB.Jd) p31);
            AB.AH v3_2 = ((AB.Jd) p31).i;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((AB.Jd) p31).i = (v3_2 - -2147483648);
            }
        }
        AB.Gy0 v4_1;
        Object v1_2;
        int v6_2;
        AB.me v7;
        Object v1_1 = v2_1.g;
        AB.AH v3_1 = AB.AH.a;
        AB.Gy0 v4_0 = v2_1.i;
        if (v4_0 == null) {
            AB.Nu0.d0(v1_1);
            v2_1.d = this;
            v1_2 = p30;
            v2_1.e = p30;
            v4_1 = p29;
            v2_1.f = p29;
            v2_1.i = 1;
            v6_2 = this.S(p28, v2_1);
            if (v6_2 != v3_1) {
                v7 = this;
                AB.hd v8 = new AB.hd;
                Object v1_3 = v8;
                v8("POST", "/wefeed-mobile-bff/subject-api/list", AB.Bz.c0(new AB.Rf1("host", "moviebox.ph")), AB.Zr.t(v4_1, ((String) v6_2), v1_2), AB.gd.c, 0, 0, AB.Q90.a, 0, 0, 0, 0, 0, 0, 0, 0, 130784);
                AB.Gy0 v4_4 = AB.gN1.Companion.serializer();
                v2_1.d = 0;
                v2_1.e = 0;
                v2_1.i = 2;
                v1_1 = v7.s(v1_3, v4_4, v2_1);
                if (v1_1 == v3_1) {
                    return v3_1;
                }
            } else {
                return v3_1;
            }
        } else {
            if (v4_0 == 1) {
                v4_1 = v2_1.f;
                int v6_3 = v2_1.e;
                v7 = v2_1.d;
                AB.Nu0.d0(v1_1);
                v6_2 = v1_1;
                v1_2 = v6_3;
            } else {
                if (v4_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    AB.Nu0.d0(v1_1);
                }
            }
        }
        return v1_1;
    }

    public final Object C(String p30, int p31, int p32, AB.sY0 p33, AB.jS1 p34, AB.GG p35)
    {
        String v5_1;
        if (!(p35 instanceof AB.Nd)) {
            v5_1 = new AB.Nd(this, p35);
        } else {
            v5_1 = ((AB.Nd) p35);
            int v6_4 = ((AB.Nd) p35).k;
            if ((v6_4 & -2147483648) == 0) {
            } else {
                ((AB.Nd) p35).k = (v6_4 - -2147483648);
            }
        }
        AB.hd v7_2;
        AB.me v12_1;
        Object v2_0;
        AB.Gy0 v11_2;
        AB.V1 v3_0;
        String v5_2;
        AB.Gy0 v1_11;
        String v9_0;
        Object v2_2;
        Object v10_1;
        Object v2_3 = v5_1.i;
        int v6_2 = AB.AH.a;
        AB.hd v7_5 = v5_1.k;
        if (v7_5 == null) {
            Object v2_11;
            AB.Nu0.d0(v2_3);
            if (p33 != AB.sY0.a) {
                v2_11 = 0;
            } else {
                v2_11 = 1;
            }
            AB.Gy0 v11_3;
            java.util.ArrayList v14_0 = new AB.hd;
            if (v2_11 == null) {
                v11_3 = "/wefeed-mobile-bff/subject-api/play-info";
            } else {
                v11_3 = "/wefeed-mobile-bff/subject-api/play-info/v2";
            }
            Object v10_6;
            String v13 = v11_3;
            String v9_7 = ((java.util.Collection) AB.Bz.d0(new AB.Rf1[] {new AB.Rf1("subjectId", p30), new AB.Rf1("se", String.valueOf(p31)), new AB.Rf1("ep", String.valueOf(p32))})));
            if (v2_11 == null) {
                v10_6 = AB.Q90.a;
            } else {
                v10_6 = AB.Bz.c0(new AB.Rf1("isVip", "true"));
            }
            AB.pH v21;
            String v9_8 = AB.Az.o1(v9_7, ((Iterable) v10_6));
            AB.gd v16 = AB.me.a0(p33);
            if (v2_11 == null) {
                v21 = 0;
            } else {
                v21 = "application/json";
            }
            AB.pH v22;
            if (v2_11 == null) {
                v22 = 0;
            } else {
                v22 = "application/json";
            }
            v7_2 = v14_0;
            v14_0("GET", v13, v9_8, 0, v16, 0, 0, 0, 0, v21, v22, v2_11, 1, 1, 0, v2_11, 33768);
            if (v2_11 == null) {
                AB.Gy0 v1_26 = AB.Li1.Companion.serializer();
                v5_1.k = 3;
                v2_3 = this.s(v7_2, v1_26, v5_1);
                if (v2_3 != v6_2) {
                    v2_2 = ((AB.Ge) v2_3);
                } else {
                    return v6_2;
                }
            } else {
                v5_1.d = this;
                v5_1.e = p30;
                v5_1.f = v7_2;
                v2_0 = p31;
                v5_1.g = p31;
                v9_0 = p32;
                v5_1.h = p32;
                v5_1.k = 1;
                v10_1 = AB.rf2.n0(AB.JQ.c, new AB.od(this, 0, p34, 0), v5_1);
                if (v10_1 != v6_2) {
                    v12_1 = this;
                    v11_2 = p30;
                    Object v10_2 = ((AB.Ge) v10_1);
                    if (!(v10_2 instanceof AB.Fe)) {
                        if (!(v10_2 instanceof AB.Ee)) {
                            throw new AB.SA(0);
                        } else {
                            v2_2 = new AB.Ee(((AB.Ee) v10_2).a);
                        }
                    } else {
                        v5_1.d = v11_2;
                        v5_1.e = 0;
                        v5_1.f = 0;
                        v5_1.g = v2_0;
                        v5_1.h = v9_0;
                        v5_1.k = 2;
                        v12_1.getClass();
                        AB.Gy0 v1_10 = AB.Qv0.M(new AB.yg0(v5_1.d(), v5_1, 1), new AB.yg0(v5_1.d(), v5_1, 1), new AB.Md(v12_1, v7_2, 0));
                        if (v1_10 != v6_2) {
                            v3_0 = v2_0;
                            v5_2 = v11_2;
                            v2_3 = v1_10;
                            v1_11 = v9_0;
                            v2_2 = ((AB.Ge) v2_3);
                            if (!(v2_2 instanceof AB.Fe)) {
                                if (!(v2_2 instanceof AB.Ee)) {
                                    throw new AB.SA(0);
                                }
                            } else {
                                v2_2 = new AB.Fe(AB.s11.b(((AB.Li1) ((AB.Fe) v2_2).a), v5_2, v3_0, v1_11));
                            }
                        } else {
                            return v6_2;
                        }
                    }
                } else {
                    return v6_2;
                }
            }
        } else {
            if (v7_5 == 1) {
                AB.Gy0 v1_1 = v5_1.h;
                AB.hd v7_1 = v5_1.g;
                String v9_1 = v5_1.f;
                v11_2 = v5_1.e;
                v12_1 = ((AB.me) v5_1.d);
                AB.Nu0.d0(v2_3);
                v10_1 = v2_3;
                v2_0 = v7_1;
                v7_2 = v9_1;
                v9_0 = v1_1;
            } else {
                if (v7_5 == 2) {
                    v1_11 = v5_1.h;
                    v3_0 = v5_1.g;
                    v5_2 = ((String) v5_1.d);
                    AB.Nu0.d0(v2_3);
                } else {
                    if (v7_5 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        AB.Nu0.d0(v2_3);
                    }
                }
            }
        }
        if ((v2_2 instanceof AB.Fe)) {
            AB.Gy0 v1_20 = ((AB.Fe) v2_2);
            AB.V1 v3_4 = ((Iterable) ((AB.Li1) v1_20.a).d);
            if ((!(v3_4 instanceof java.util.Collection)) || (!((java.util.Collection) v3_4).isEmpty())) {
                AB.V1 v3_5 = v3_4.iterator();
                while (v3_5.hasNext()) {
                    String v4_6 = ((AB.Nk1) v3_5.next());
                    if ((!AB.r22.s0(v4_6.d())) && (!AB.r22.s0(v4_6.i()))) {
                        AB.Az.g1(((Iterable) ((AB.Li1) v1_20.a).d), 0, "streams=[", "]", new AB.V1(5), 25);
                        break;
                    }
                }
            }
        }
        return v2_2;
    }

    public final Object D(String p28, String p29, String p30, String p31, int p32, AB.GG p33)
    {
        boolean v3_2;
        if (!(p33 instanceof AB.Td)) {
            v3_2 = new AB.Td(this, p33);
        } else {
            v3_2 = ((AB.Td) p33);
            AB.AH v4_2 = ((AB.Td) p33).h;
            if ((v4_2 & -2147483648) == 0) {
            } else {
                ((AB.Td) p33).h = (v4_2 - -2147483648);
            }
        }
        AB.me v8_1;
        AB.hd v5_4;
        AB.rH1 v1_1 = v3_2.f;
        AB.AH v4_1 = AB.AH.a;
        AB.hd v5_0 = v3_2.h;
        if (v5_0 == null) {
            AB.Nu0.d0(v1_1);
            v5_4 = new AB.hd;
            v5_4("GET", "/wefeed-mobile-bff/subject-api/resource-position/v2", AB.Az.p1(((java.util.Collection) AB.Bz.d0(new AB.Rf1[] {new AB.Rf1("subjectId", p28), new AB.Rf1("resourceId", p29), new AB.Rf1("failUrl", p30), new AB.Rf1("failCode", p31), new AB.Rf1("resourceNum", String.valueOf(p32))}))), new AB.Rf1("isVip", "true")), 0, 0, 0, 0, 0, 0, 0, "application/json", 1, 1, 0, 1, 1, 18424);
            v3_2.d = this;
            v3_2.e = v5_4;
            v3_2.h = 1;
            v1_1 = AB.rf2.n0(AB.JQ.c, new AB.od(this, 1, AB.jS1.c, 0), v3_2);
            if (v1_1 != v4_1) {
                v8_1 = this;
                AB.rH1 v1_20 = ((AB.Ge) v1_1);
                if ((v1_20 instanceof AB.Fe)) {
                    AB.rH1 v1_22 = AB.rH1.Companion.serializer();
                    v3_2.d = 0;
                    v3_2.e = 0;
                    v3_2.h = 2;
                    v1_1 = v8_1.s(v5_4, v1_22, v3_2);
                    if (v1_1 == v4_1) {
                        return v4_1;
                    }
                } else {
                    if (!(v1_20 instanceof AB.Ee)) {
                        throw new AB.SA(0);
                    } else {
                        return new AB.Ee(((AB.Ee) v1_20).a);
                    }
                }
            } else {
                return v4_1;
            }
        } else {
            if (v5_0 == 1) {
                v5_4 = v3_2.e;
                v8_1 = v3_2.d;
                AB.Nu0.d0(v1_1);
            } else {
                if (v5_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    AB.Nu0.d0(v1_1);
                }
            }
        }
        AB.rH1 v1_8 = ((AB.Ge) v1_1);
        if (!(v1_8 instanceof AB.Fe)) {
            if (!(v1_8 instanceof AB.Ee)) {
                throw new AB.SA(0);
            }
        } else {
            AB.rH1 v1_13 = ((AB.rH1) ((AB.Fe) v1_8).a);
            if ((v1_13.g().isEmpty()) && (v1_13.f() != null)) {
                v1_13 = AB.rH1.a(v1_13, AB.Bz.c0(v1_13.f()));
            }
            v1_8 = new AB.Fe(v1_13);
        }
        return v1_8;
    }

    public final Object E(String p44, int p45, int p46, int p47, int p48, AB.sY0 p49, Integer p50, AB.jS1 p51, AB.GG p52)
    {
        AB.Ud v5_1;
        AB.me v2_0 = p49;
        if (!(p52 instanceof AB.Ud)) {
            v5_1 = new AB.Ud(this, p52);
        } else {
            v5_1 = ((AB.Ud) p52);
            AB.AH v6_8 = ((AB.Ud) p52).j;
            if ((v6_8 & -2147483648) == 0) {
            } else {
                ((AB.Ud) p52).j = (v6_8 - -2147483648);
            }
        }
        AB.me v3_5;
        AB.me v4_3;
        AB.me v3_9;
        AB.hd v1_4;
        AB.me v12_0;
        int v7_0;
        AB.me v2_1;
        AB.hd v1_1;
        AB.me v3_6 = v5_1.h;
        AB.AH v6_2 = AB.AH.a;
        int v7_3 = v5_1.j;
        AB.sY0 v8_1 = AB.sY0.a;
        if (v7_3 == 0) {
            AB.Nu0.d0(v3_6);
            AB.me v3_13 = p45;
            int v7_4 = p46;
            if (p45 < 1) {
                v3_13 = 1;
            }
            if (p46 < 1) {
                v7_4 = 1;
            }
            AB.me v4_9;
            AB.Rf1 v13_1 = new AB.Rf1("subjectId", p44);
            AB.Rf1 v15_1 = new AB.Rf1("page", String.valueOf(p48));
            new AB.Rf1("perPage", "10");
            AB.Rf1 v11_3 = new AB.Rf1("all", "0");
            new AB.Rf1("startPosition", "1");
            AB.jS1 v9_5 = new AB.Rf1("endPosition", "1");
            if (p50 != null) {
                v4_9 = "2";
            } else {
                v4_9 = "0";
            }
            AB.me v12_4 = new AB.Rf1("pagerMode", v4_9);
            AB.AH v24 = v6_2;
            new AB.Rf1("resolution", String.valueOf(p47));
            new AB.Rf1("se", String.valueOf(v3_13));
            AB.AH v6_7 = new AB.Rf1("epFrom", String.valueOf(v7_4));
            if (p50 != null) {
                AB.me v3_17 = p50.intValue();
                if (v3_17 >= v7_4) {
                    v7_4 = v3_17;
                }
            }
            int v31;
            AB.Rf1 v14 = v15_1;
            AB.Rf1 v16 = v11_3;
            int v18 = v9_5;
            AB.Rf1 v19 = v12_4;
            AB.Rf1 v22 = v6_7;
            java.util.List v33 = AB.Bz.d0(new AB.Rf1[] {v13_1, new AB.Rf1("epTo", String.valueOf(v7_4))}));
            java.util.ArrayList v28 = AB.Az.o1(((java.util.Collection) AB.Bz.c0(new AB.Rf1("host", "moviebox.ph"))), ((Iterable) v33));
            if (p49 != v8_1) {
                v31 = 0;
            } else {
                v31 = 1;
            }
            int v38;
            AB.gd v30 = AB.me.a0(p49);
            if (p49 != v8_1) {
                v38 = 0;
            } else {
                v38 = 1;
            }
            int v41;
            if (p49 != v8_1) {
                v41 = 0;
            } else {
                v41 = 1;
            }
            v3_5 = new AB.hd;
            v3_5("GET", "/wefeed-mobile-bff/subject-api/resource", v28, 0, v30, v31, 0, v33, 0, 0, 0, 0, v38, 0, 0, v41, 57000);
            if (p49 != v8_1) {
                v6_2 = v24;
                v4_3 = this;
                v7_0 = p44;
                AB.hd v1_3 = AB.rH1.Companion.serializer();
                v5_1.d = v4_3;
                v5_1.e = v7_0;
                v5_1.f = v2_0;
                v5_1.g = 0;
                v5_1.j = 2;
                v3_6 = v4_3.s(v3_5, v1_3, v5_1);
                if (v3_6 != v6_2) {
                    v1_4 = v2_0;
                    v2_1 = v7_0;
                    v3_9 = ((AB.Ge) v3_6);
                    if ((v1_4 == v8_1) && ((v3_9 instanceof AB.Fe))) {
                        AB.hd v1_12 = ((AB.rH1) ((AB.Fe) v3_9).a);
                        v5_1.d = 0;
                        v5_1.e = 0;
                        v5_1.f = 0;
                        v5_1.j = 3;
                        v3_6 = v4_3.U(v2_1, v1_12, v5_1);
                        if (v3_6 != v6_2) {
                            v3_9 = new AB.Fe(v3_6);
                        } else {
                            return v6_2;
                        }
                    }
                } else {
                    return v6_2;
                }
            } else {
                v5_1.d = this;
                v5_1.e = p44;
                v5_1.f = p49;
                v5_1.g = v3_5;
                v5_1.j = 1;
                AB.me v4_5 = AB.rf2.n0(AB.JQ.c, new AB.od(this, 1, p51, 0), v5_1);
                v6_2 = v24;
                if (v4_5 != v6_2) {
                    v12_0 = this;
                    v7_0 = p44;
                    v1_1 = v3_5;
                    v3_6 = v4_5;
                    AB.me v3_7 = ((AB.Ge) v3_6);
                    if ((v3_7 instanceof AB.Fe)) {
                        v3_5 = v1_1;
                        v4_3 = v12_0;
                    } else {
                        if (!(v3_7 instanceof AB.Ee)) {
                            throw new AB.SA(0);
                        } else {
                            return new AB.Ee(((AB.Ee) v3_7).a);
                        }
                    }
                } else {
                    return v6_2;
                }
            }
        } else {
            if (v7_3 == 1) {
                v1_1 = v5_1.g;
                v2_0 = v5_1.f;
                v7_0 = v5_1.e;
                v12_0 = v5_1.d;
                AB.Nu0.d0(v3_6);
            } else {
                if (v7_3 == 2) {
                    v1_4 = v5_1.f;
                    v2_1 = v5_1.e;
                    v4_3 = v5_1.d;
                    AB.Nu0.d0(v3_6);
                } else {
                    if (v7_3 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        AB.Nu0.d0(v3_6);
                    }
                }
            }
        }
        return v3_9;
    }

    public final Object F(AB.I3 p11, AB.GG p12)
    {
        AB.AH v0_3;
        if (!(p12 instanceof AB.Vd)) {
            v0_3 = new AB.Vd(this, p12);
        } else {
            v0_3 = ((AB.Vd) p12);
            AB.me v1_4 = ((AB.Vd) p12).g;
            if ((v1_4 & -2147483648) == 0) {
            } else {
                ((AB.Vd) p12).g = (v1_4 - -2147483648);
            }
        }
        AB.L3 v11_1;
        AB.Vd v8 = v0_3;
        AB.L3 v12_1 = v8.e;
        AB.AH v0_1 = AB.AH.a;
        AB.me v1_1 = v8.g;
        if (v1_1 == null) {
            AB.Nu0.d0(v12_1);
            AB.L3 v12_3 = AB.Bz.c0("logout");
            AB.Gy0 v4 = AB.Q1.Companion.serializer();
            v8.d = this;
            v8.g = 1;
            v12_1 = AB.me.t(this, v12_3, p11, v4, 0, 0, 0, v8, 56);
            if (v12_1 != v0_1) {
                v11_1 = this;
            } else {
                return v0_1;
            }
        } else {
            if (v1_1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v11_1 = v8.d;
                AB.Nu0.d0(v12_1);
            }
        }
        AB.L3 v12_5 = ((AB.L3) v12_1);
        v11_1.getClass();
        return AB.me.e0(v12_5, 0);
    }

    public final AB.Ge G(AB.x11 p9)
    {
        String v0_0 = 0;
        String v1_0 = p9.a;
        AB.hv0 v4 = this.i;
        if (v1_0 != 401) {
            if (v1_0 == 200) {
                AB.jd v2_1 = ((Iterable) p9.b.entrySet()).iterator();
                while (v2_1.hasNext()) {
                    Object v5_1 = v2_1.next();
                    if (AB.y22.T(((String) ((java.util.Map$Entry) v5_1).getKey()), "X-User")) {
                        v0_0 = v5_1;
                        break;
                    }
                }
                String v0_1 = ((java.util.Map$Entry) v0_0);
                if (v0_1 != null) {
                    String v0_3 = ((java.util.List) v0_1.getValue());
                    if (v0_3 != null) {
                        String v0_5 = ((String) AB.Az.a1(v0_3));
                        if (v0_5 != null) {
                            v4.M(v0_5);
                        }
                    }
                }
            }
        } else {
            ((java.util.concurrent.atomic.AtomicReference) v4.c).set(0);
        }
        if ((200 > v1_0) || (v1_0 >= 300)) {
            return new AB.Ee(new AB.te(v1_0));
        } else {
            AB.Ee v9_3 = p9.c;
            if (v9_3 != null) {
                return new AB.Fe(new AB.jd(v9_3, v1_0));
            } else {
                return new AB.Ee(new AB.re("API response is too large"));
            }
        }
    }

    public final AB.Ge H(AB.yH1 p4)
    {
        AB.re v0_0 = p4.d;
        AB.jd v2_2 = this.i;
        if (v0_0 != 401) {
            if (v0_0 == 200) {
                String v1_11 = AB.yH1.j(p4, "X-User");
                if (v1_11 != null) {
                    v2_2.M(v1_11);
                }
            }
        } else {
            ((java.util.concurrent.atomic.AtomicReference) v2_2.c).set(0);
        }
        if (p4.k()) {
            AB.Ee v4_2 = AB.me.Q(this, p4.g);
            if (v4_2 != null) {
                return new AB.Fe(new AB.jd(v4_2, v0_0));
            } else {
                return new AB.Ee(new AB.re("API response is too large"));
            }
        } else {
            return new AB.Ee(new AB.te(v0_0));
        }
    }

    public final Object I(String p9, String p10, AB.p42 p11)
    {
        return AB.me.K(this, AB.Bz.d0(new String[] {"checkouts", p10})), p9, AB.xP0.Companion.serializer(), 0, 0, p11, 56);
    }

    public final Object J(String p10, AB.GG p11)
    {
        return AB.me.K(this, AB.Bz.c0("plans"), p10, AB.pP0.Companion.serializer(), 0, AB.nK0.C0(new AB.Rf1[] {new AB.Rf1("billing_env", "production"), new AB.Rf1("checkout_mode", "HOSTED")})), p11, 40);
    }

    public final Object N(AB.hd p11, AB.Js0 p12, AB.xA p13, AB.GG p14)
    {
        int v0_2;
        if (!(p14 instanceof AB.Zd)) {
            v0_2 = new AB.Zd(this, p14);
        } else {
            v0_2 = ((AB.Zd) p14);
            int v1_2 = ((AB.Zd) p14).g;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((AB.Zd) p14).g = (v1_2 - -2147483648);
            }
        }
        AB.SA v11_26;
        String v14_1 = v0_2.e;
        int v1_1 = AB.AH.a;
        AB.f3 v2_0 = v0_2.g;
        if (v2_0 == null) {
            AB.Nu0.d0(v14_1);
            String v14_7 = ((AB.uP) this.y.g());
            if (v14_7 != null) {
                AB.f3 v2_1 = new AB.ae;
                v2_1(this, p12, p11, p13, 0);
                v0_2.d = this;
                v0_2.g = 1;
                v14_1 = v14_7.x(v2_1, v0_2);
                if (v14_1 != v1_1) {
                    v11_26 = this;
                } else {
                    return v1_1;
                }
            } else {
                return AB.me.g0(this, new AB.Ee(new AB.qe("Account session provider is unavailable")));
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v11_26 = v0_2.d;
                AB.Nu0.d0(v14_1);
            }
        }
        AB.SA v11_24;
        String v14_8 = ((AB.L3) v14_1);
        if (!(v14_8 instanceof AB.K3)) {
            if (!(v14_8 instanceof AB.J3)) {
                throw new AB.SA(0);
            } else {
                AB.f3 v13_1;
                int v12_19 = ((AB.J3) v14_8).a();
                v11_26.getClass();
                AB.SA v11_34 = (v12_19 instanceof AB.Q2);
                if (v11_34 == null) {
                    if (!(v12_19 instanceof AB.S2)) {
                        v13_1 = 0;
                    } else {
                        v13_1 = Integer.valueOf(((AB.S2) v12_19).a());
                    }
                } else {
                    AB.f3 v13_8 = ((AB.Q2) v12_19);
                    int v0_4 = 401;
                    switch (v13_8.a()) {
                        case 410002:
                        case 410003:
                        case 410004:
                        case 410002:
                        case 410003:
                        case 410004:
                            break;
                        case 410002:
                        case 410003:
                        case 410004:
                            break;
                        case 410005:
                        case 410009:
                        default:
                            v0_4 = 400;
                            break;
                        case 410006:
                            v0_4 = 403;
                            break;
                        case 410007:
                            v0_4 = 429;
                            break;
                        case 410008:
                            v0_4 = 503;
                            break;
                        case 410010:
                        case 410011:
                        case 410012:
                        case 410013:
                        case 410015:
                            v0_4 = 409;
                            break;
                        case 410014:
                            v0_4 = 500;
                            break;
                        case 410016:
                            if (v13_8.b() != AB.f3.R) {
                                if (v13_8.b() != AB.f3.N) {
                                }
                            } else {
                                v0_4 = 404;
                            }
                            break;
                    }
                    v13_1 = Integer.valueOf(v0_4);
                }
                AB.SA v11_17;
                if (v11_34 == null) {
                    if (!(v12_19 instanceof AB.S2)) {
                        if (!AB.uw0.A(v12_19, AB.U2.a)) {
                            if (!AB.uw0.A(v12_19, AB.V2.a)) {
                                if (!AB.uw0.A(v12_19, AB.X2.a)) {
                                    if ((!AB.uw0.A(v12_19, AB.W2.a)) && ((!AB.uw0.A(v12_19, AB.T2.a)) && (!AB.uw0.A(v12_19, AB.R2.a)))) {
                                        throw new AB.SA(0);
                                    } else {
                                        v11_17 = new AB.qe("Account session is unavailable");
                                    }
                                } else {
                                    v11_17 = new AB.we("Account session changed", AB.xe.f);
                                }
                            } else {
                                v11_17 = new AB.re("Invalid account authentication response");
                            }
                        } else {
                            v11_17 = new AB.we("Account authentication is temporarily unavailable");
                        }
                    } else {
                        v11_17 = new AB.te(((AB.S2) v12_19).a());
                    }
                } else {
                    int v12_8 = ((AB.Q2) v12_19);
                    v11_17 = new AB.ye(v12_8.a(), v12_8.b().name());
                }
                v11_24 = new AB.id(new AB.Ee(v11_17), v13_1);
            }
        } else {
            v11_24 = ((AB.id) ((AB.K3) v14_8).a());
        }
        return v11_24;
    }

    public final Object O(AB.hd p11, String p12, AB.GG p13)
    {
        AB.be v0_2;
        if (!(p13 instanceof AB.be)) {
            v0_2 = new AB.be(this, p13);
        } else {
            v0_2 = ((AB.be) p13);
            AB.AH v1_2 = ((AB.be) p13).i;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((AB.be) p13).i = (v1_2 - -2147483648);
            }
        }
        AB.me v2_0;
        String v12_2;
        AB.xB1 v13_1;
        AB.xB1 v13_2 = v0_2.g;
        AB.AH v1_1 = AB.AH.a;
        AB.me v2_1 = v0_2.i;
        AB.xB1 v7 = 0;
        if (v2_1 == null) {
            AB.Nu0.d0(v13_2);
            AB.uw0.I(p12, "<this>");
            try {
                AB.xB1 v13_5 = new AB.Is0();
                v13_5.g(0, p12);
                String v12_7 = v13_5.c();
            } catch (IllegalArgumentException) {
                v12_7 = 0;
            }
            if (v12_7 == null) {
                return AB.me.g0(this, new AB.Ee(new AB.qe("Replacement API base URL is invalid")));
            } else {
                v12_2 = v12_7.f();
                v12_2.a(AB.r22.B0(p11.b, "/"));
                AB.xB1 v13_11 = ((Iterable) p11.i).iterator();
                while (v13_11.hasNext()) {
                    AB.me v2_10 = ((AB.Rf1) v13_11.next());
                    String v8_4 = ((String) v2_10.a);
                    AB.me v2_11 = v2_10.b;
                    AB.uw0.H(v2_11, "component2(...)");
                    v12_2.b(v8_4, ((String) v2_11));
                }
                AB.xB1 v13_12 = v12_2.c();
                if (!this.C.a(v13_12, p11.a)) {
                    if (!p11.q) {
                        v2_0 = this;
                        v13_1 = 0;
                        String v12_5 = v2_0.W(v12_2.c().i, "application/json");
                        java.util.Iterator v5_3 = ((Iterable) p11.j).iterator();
                        while (v5_3.hasNext()) {
                            String v6_2 = ((AB.Rf1) v5_3.next());
                            String v8_1 = ((String) v6_2.a);
                            String v6_3 = v6_2.b;
                            AB.uw0.H(v6_3, "component2(...)");
                            v12_5.u(v8_1, ((String) v6_3));
                        }
                        AB.me.Y(v12_5, p11);
                        v0_2.d = 0;
                        v0_2.e = 0;
                        v0_2.f = 0;
                        v0_2.i = 3;
                        v13_2 = v2_0.u(v12_5, p11, v13_1, v0_2);
                        if (v13_2 == v1_1) {
                            return v1_1;
                        }
                    } else {
                        v0_2.d = this;
                        v0_2.e = p11;
                        v0_2.f = v12_2;
                        v0_2.i = 2;
                        v13_2 = this.h.a(v0_2);
                        if (v13_2 != v1_1) {
                            v2_0 = this;
                            v13_1 = ((AB.y11) v13_2);
                        } else {
                            return v1_1;
                        }
                    }
                } else {
                    v0_2.i = 1;
                    String v12_10 = p11.d;
                    if (v12_10 != null) {
                        v7 = AB.mG0.l(v12_10, AB.cv0.J("application/json; charset=utf-8"));
                    }
                    v13_2 = this.N(p11, v13_12, v7, v0_2);
                    if (v13_2 != v1_1) {
                        return v13_2;
                    } else {
                        return v1_1;
                    }
                }
            }
        } else {
            if (v2_1 == 1) {
                AB.Nu0.d0(v13_2);
                return v13_2;
            } else {
                if (v2_1 == 2) {
                    AB.id v11_1 = v0_2.f;
                    String v12_1 = v0_2.e;
                    v2_0 = v0_2.d;
                    AB.Nu0.d0(v13_2);
                    v12_2 = v11_1;
                    p11 = v12_1;
                } else {
                    if (v2_1 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        AB.Nu0.d0(v13_2);
                    }
                }
            }
        }
        return v13_2;
    }

    public final Object R(AB.I3 p12, AB.GG p13)
    {
        AB.AH v0_3;
        if (!(p13 instanceof AB.de)) {
            v0_3 = new AB.de(this, p13);
        } else {
            v0_3 = ((AB.de) p13);
            AB.me v1_4 = ((AB.de) p13).g;
            if ((v1_4 & -2147483648) == 0) {
            } else {
                ((AB.de) p13).g = (v1_4 - -2147483648);
            }
        }
        AB.L3 v12_1;
        AB.de v8 = v0_3;
        AB.L3 v13_1 = v8.e;
        AB.AH v0_1 = AB.AH.a;
        AB.me v1_1 = v8.g;
        if (v1_1 == null) {
            AB.Nu0.d0(v13_1);
            java.util.List v2_1 = AB.Bz.d0(new String[] {"password", "reset", "confirm"}));
            AB.Gy0 v4 = AB.Q1.Companion.serializer();
            v8.d = this;
            v8.g = 1;
            v13_1 = AB.me.t(this, v2_1, p12, v4, 0, 0, 0, v8, 56);
            if (v13_1 != v0_1) {
                v12_1 = this;
            } else {
                return v0_1;
            }
        } else {
            if (v1_1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v12_1 = v8.d;
                AB.Nu0.d0(v13_1);
            }
        }
        AB.L3 v13_6 = ((AB.L3) v13_1);
        v12_1.getClass();
        return AB.me.e0(v13_6, 1);
    }

    public final Object S(int p31, AB.GG p32)
    {
        AB.ee v6_1;
        java.util.concurrent.ConcurrentHashMap v0_0 = p31;
        if (!(p32 instanceof AB.ee)) {
            v6_1 = new AB.ee(this, p32);
        } else {
            v6_1 = ((AB.ee) p32);
            AB.AH v7_0 = ((AB.ee) p32).i;
            if ((v7_0 & -2147483648) == 0) {
            } else {
                ((AB.ee) p32).i = (v7_0 - -2147483648);
            }
        }
        String v2_9;
        String v2_13;
        int v3_3;
        AB.B41 v4_0;
        AB.me v10_1;
        String v2_0 = v6_1.g;
        AB.AH v7_2 = AB.AH.a;
        AB.hd v8_1 = v6_1.i;
        try {
            if (v8_1 == null) {
                AB.Nu0.d0(v2_0);
                v2_9 = ((String) this.M.get(new Integer(p31)));
                if (v2_9 == null) {
                    v6_1.d = this;
                    v2_13 = this.L;
                    v6_1.e = v2_13;
                    v6_1.f = p31;
                    v6_1.i = 1;
                    if (v2_13.h(v6_1, 0) != v7_2) {
                        v10_1 = this;
                        try {
                            AB.hd v8_9 = ((String) v10_1.M.get(new Integer(v0_0)));
                        } catch (java.util.concurrent.ConcurrentHashMap v0_4) {
                            v4_0 = v2_13;
                            ((AB.B41) v4_0).j(0);
                            throw v0_4;
                        }
                        if (v8_9 != null) {
                            v4_0 = v2_13;
                            v2_9 = v8_9;
                            ((AB.B41) v4_0).j(0);
                        } else {
                            AB.hd v8_10 = new AB.hd;
                            v8_10("GET", "/wefeed-mobile-bff/subject-api/filter-items", AB.Bz.d0(new AB.Rf1[] {new AB.Rf1("host", "moviebox.ph"), new AB.Rf1("tabId", String.valueOf(v0_0)), new AB.Rf1("filterItemVer", "v3")})), 0, AB.gd.c, 0, 0, AB.Bz.d0(new AB.Rf1[] {new AB.Rf1("tabId", String.valueOf(v0_0)), new AB.Rf1("filterItemVer", "v3")})), 0, 0, 0, 0, 0, 0, 0, 0, 130792);
                            int v3_1 = AB.W11.Companion.serializer();
                            v6_1.d = v2_13;
                            v6_1.e = v10_1;
                            v6_1.f = v0_0;
                            v6_1.i = 2;
                            int v3_2 = v10_1.s(v8_10, v3_1, v6_1);
                            if (v3_2 != v7_2) {
                                v4_0 = v2_13;
                                v2_0 = v3_2;
                                v3_3 = v10_1;
                                String v2_3;
                                String v2_2 = ((AB.Ge) v2_0);
                                if (!(v2_2 instanceof AB.Fe)) {
                                    v2_3 = 0;
                                } else {
                                    v2_3 = ((AB.Fe) v2_2);
                                }
                                String v2_4;
                                if (v2_3 == null) {
                                    v2_4 = 0;
                                } else {
                                    v2_4 = ((AB.W11) v2_3.a);
                                }
                                String v5_1 = AB.Do.S(v0_0, v2_4);
                                if (v2_4 != null) {
                                    v3_3.M.put(new Integer(v0_0), v5_1);
                                }
                                v2_9 = v5_1;
                            } else {
                                return v7_2;
                            }
                        }
                    } else {
                        return v7_2;
                    }
                }
            } else {
                if (v8_1 == 1) {
                    v0_0 = v6_1.f;
                    AB.hd v8_6 = ((AB.z41) v6_1.e);
                    v10_1 = ((AB.me) v6_1.d);
                    AB.Nu0.d0(v2_0);
                    v2_13 = v8_6;
                } else {
                    if (v8_1 != 2) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v0_0 = v6_1.f;
                        v3_3 = ((AB.me) v6_1.e);
                        v4_0 = ((AB.z41) v6_1.d);
                        AB.Nu0.d0(v2_0);
                    }
                }
            }
        } catch (java.util.concurrent.ConcurrentHashMap v0_4) {
        }
        return v2_9;
    }

    public final Object T(String p26, AB.bH1 p27, AB.GG p28)
    {
        AB.me v2_1;
        if (!(p28 instanceof AB.fe)) {
            v2_1 = new AB.fe(this, p28);
        } else {
            v2_1 = ((AB.fe) p28);
            AB.bH1 v3_2 = ((AB.fe) p28).h;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((AB.fe) p28).h = (v3_2 - -2147483648);
            }
        }
        AB.me v2_4;
        AB.bH1 v3_3;
        AB.bH1 v1_6 = v2_1.f;
        AB.bH1 v3_1 = AB.AH.a;
        int v4_3 = v2_1.h;
        if (v4_3 == 0) {
            AB.Nu0.d0(v1_6);
            AB.bH1 v1_9 = p27.j();
            AB.uw0.I(v1_9, "<this>");
            try {
                int v4_6 = new AB.Is0();
                v4_6.g(0, v1_9);
                AB.bH1 v1_10 = v4_6.c();
            } catch (IllegalArgumentException) {
                v1_10 = 0;
            }
            if (v1_10 != null) {
                if ((AB.uw0.A(v1_10.a, "https")) && ((v1_10.b.length() <= 0) && ((v1_10.c.length() <= 0) && (v1_10.h == null)))) {
                    AB.bH1 v1_16 = new AB.hd;
                    v1_16("GET", "/wefeed-mobile-bff/sniff/config", AB.Bz.d0(new AB.Rf1[] {new AB.Rf1("linkUrl", p27.j()), new AB.Rf1("subjectId", p26)})), 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 0, 1, 1, 20472);
                    int v4_17 = AB.rH1.Companion.serializer();
                    v2_1.d = this;
                    v2_1.e = p27;
                    v2_1.h = 1;
                    v1_6 = this.s(v1_16, v4_17, v2_1);
                    if (v1_6 != v3_1) {
                        v2_4 = this;
                        v3_3 = p27;
                        AB.bH1 v1_2;
                        AB.bH1 v1_1 = ((AB.Ge) v1_6);
                        if (!(v1_1 instanceof AB.Fe)) {
                            v1_2 = 0;
                        } else {
                            v1_2 = ((AB.Fe) v1_1);
                        }
                        if (v1_2 != null) {
                            AB.bH1 v1_4 = ((AB.rH1) v1_2.a);
                            if (v1_4 != null) {
                                int v8_0;
                                AB.bH1 v7_0 = v1_4.f();
                                if (v7_0 == null) {
                                    AB.bH1 v1_5 = v1_4.c();
                                    v2_4.getClass();
                                    if (!AB.me.z(v1_5)) {
                                        v1_5 = 0;
                                    }
                                    if (v1_5 != null) {
                                        v8_0 = v1_5;
                                    } else {
                                        return 0;
                                    }
                                } else {
                                    int v4_1 = v7_0.g();
                                    if (v4_1 == 0) {
                                    } else {
                                        v2_4.getClass();
                                        if (!AB.me.z(v4_1)) {
                                            v4_1 = 0;
                                        }
                                        if (v4_1 == 0) {
                                        } else {
                                            v8_0 = v4_1;
                                        }
                                    }
                                }
                                AB.bH1 v1_7;
                                if (v7_0 == null) {
                                    v1_7 = AB.bH1.a(v3_3, v8_0, 0, 0, 0, 8187);
                                } else {
                                    v1_7 = AB.bH1.a(v7_0, v8_0, 0, 0, 0, 8187);
                                }
                                v2_4.getClass();
                                return AB.me.f0(v3_3, v1_7);
                            }
                        }
                    } else {
                        return v3_1;
                    }
                }
            } else {
                return 0;
            }
        } else {
            if (v4_3 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v3_3 = v2_1.e;
                v2_4 = v2_1.d;
                AB.Nu0.d0(v1_6);
            }
        }
        return 0;
    }

    public final Object U(String p20, AB.rH1 p21, AB.GG p22)
    {
        AB.rH1 v1_1;
        AB.me v2_0;
        if (!(p22 instanceof AB.ge)) {
            v2_0 = this;
            v1_1 = new AB.ge(this, p22);
        } else {
            v1_1 = ((AB.ge) p22);
            AB.me v2_2 = ((AB.ge) p22).l;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((AB.ge) p22).l = (v2_2 - -2147483648);
                v2_0 = this;
            }
        }
        long v4_0;
        AB.me v11_1;
        AB.rH1 v9_1;
        Object v16_0;
        Object v0_11;
        Object v8_9;
        AB.rH1 v10_1;
        long v4_2;
        boolean v14_3;
        boolean v13_1;
        Object v8_10;
        AB.rH1 v1_2;
        String v15_1;
        Object v0_1 = v1_1.j;
        java.util.Iterator v3_0 = AB.AH.a;
        long v4_1 = v1_1.l;
        if (v4_1 == 0) {
            AB.Nu0.d0(v0_1);
            v15_1 = v1_1;
            v14_3 = v2_0;
            v16_0 = new java.util.ArrayList();
            v1_2 = p21;
            v4_2 = ((Iterable) p21.g()).iterator();
            v0_11 = p20;
            if (!v4_2.hasNext()) {
                AB.me v17_2 = v14_3;
                Object v16_2 = ((Iterable) ((java.util.List) v16_0));
                Object v0_18 = new java.util.ArrayList();
                java.util.Iterator v3_2 = v16_2.iterator();
                while (v3_2.hasNext()) {
                    long v4_7 = v3_2.next();
                    long v5_4 = ((AB.bH1) v4_7);
                    long v6_1 = v5_4.g();
                    v17_2.getClass();
                    if ((AB.me.z(v6_1)) && ((v5_4.b() <= 0) || (v5_4.b() > 30))) {
                        v0_18.add(v4_7);
                    }
                }
                return AB.rH1.a(v1_2, v0_18);
            } else {
                v13_1 = ((AB.bH1) v4_2.next());
                if (AB.s11.a(v13_1.g())) {
                    if (!AB.r22.s0(v13_1.f())) {
                        AB.rH1 v10_0 = v13_1.f();
                        AB.me v11_0 = v13_1.g();
                        v15_1.d = v14_3;
                        v15_1.e = v0_11;
                        v15_1.f = v1_2;
                        v15_1.g = ((java.util.Collection) v16_0);
                        v15_1.h = v4_2;
                        v15_1.i = v13_1;
                        v15_1.l = 1;
                        int v18 = v13_1;
                        AB.me v17_1 = v14_3;
                        Object v8_8 = v14_3.D(v0_11, v10_0, v11_0, "404", 0, v15_1);
                        if (v8_8 != v3_0) {
                            v10_1 = v0_11;
                            v9_1 = v1_2;
                            v0_1 = v8_8;
                            v1_1 = v15_1;
                            v11_1 = v17_1;
                            v8_9 = v4_2;
                            v4_0 = v18;
                            Object v0_3;
                            Object v0_2 = ((AB.Ge) v0_1);
                            if (!(v0_2 instanceof AB.Fe)) {
                                v0_3 = 0;
                            } else {
                                v0_3 = ((AB.Fe) v0_2);
                            }
                            AB.bH1 v12_2;
                            if (v0_3 == null) {
                                v12_2 = 0;
                            } else {
                                Object v0_5 = ((AB.rH1) v0_3.a);
                                if (v0_5 == null) {
                                } else {
                                    Object v0_6 = v0_5.g();
                                    if (v0_6 == null) {
                                    } else {
                                        Object v0_8 = ((Iterable) v0_6).iterator();
                                        while (v0_8.hasNext()) {
                                            AB.bH1 v12_4 = v0_8.next();
                                            boolean v13_4 = ((AB.bH1) v12_4);
                                            if (AB.uw0.A(v13_4.f(), v4_0.f())) {
                                                boolean v13_5 = v13_4.g();
                                                v11_1.getClass();
                                                if (AB.me.z(v13_5)) {
                                                }
                                            }
                                            v12_2 = ((AB.bH1) v12_4);
                                        }
                                        v12_4 = 0;
                                    }
                                }
                            }
                            if (v12_2 == null) {
                                v1_1.d = v11_1;
                                v1_1.e = v10_1;
                                v1_1.f = v9_1;
                                v1_1.g = ((java.util.Collection) v16_0);
                                v1_1.h = v8_9;
                                v1_1.i = 0;
                                v1_1.l = 2;
                                v0_1 = v11_1.T(v10_1, v4_0, v1_1);
                                if (v0_1 != v3_0) {
                                    v4_2 = v8_9;
                                    v8_10 = v16_0;
                                    v13_1 = ((AB.bH1) v0_1);
                                    v15_1 = v1_1;
                                    v1_2 = v9_1;
                                    v0_11 = v10_1;
                                    v14_3 = v11_1;
                                    if (v13_1) {
                                        v8_10.add(v13_1);
                                    }
                                    v16_0 = v8_10;
                                } else {
                                    return v3_0;
                                }
                            } else {
                                v11_1.getClass();
                                v13_1 = AB.me.f0(v4_0, v12_2);
                                v15_1 = v1_1;
                                v4_2 = v8_9;
                                v1_2 = v9_1;
                                v0_11 = v10_1;
                                v14_3 = v11_1;
                            }
                        } else {
                            return v3_0;
                        }
                    } else {
                        v13_1 = 0;
                    }
                }
            }
        } else {
            if (v4_1 == 1) {
                v4_0 = v1_1.i;
                v8_9 = v1_1.h;
                AB.rH1 v9_3 = ((java.util.Collection) v1_1.g);
                AB.rH1 v10_2 = v1_1.f;
                AB.me v11_2 = v1_1.e;
                AB.bH1 v12_5 = v1_1.d;
                AB.Nu0.d0(v0_1);
                v16_0 = v9_3;
                v9_1 = v10_2;
                v10_1 = v11_2;
                v11_1 = v12_5;
            } else {
                if (v4_1 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v4_2 = v1_1.h;
                    v8_10 = ((java.util.Collection) v1_1.g);
                    v9_1 = v1_1.f;
                    v10_1 = v1_1.e;
                    v11_1 = v1_1.d;
                    AB.Nu0.d0(v0_1);
                }
            }
        }
        v8_10 = v16_0;
    }

    public final Object V(AB.GG p6)
    {
        int v1_1;
        if (!(p6 instanceof AB.he)) {
            v1_1 = new AB.he(this, p6);
        } else {
            v1_1 = ((AB.he) p6);
            int v2_3 = ((AB.he) p6).f;
            if ((v2_3 & -2147483648) == 0) {
            } else {
                ((AB.he) p6).f = (v2_3 - -2147483648);
            }
        }
        String v6_1 = v1_1.d;
        int v2_1 = AB.AH.a;
        int v3_0 = v1_1.f;
        if (v3_0 == 0) {
            AB.Nu0.d0(v6_1);
            v1_1.f = 1;
            v6_1 = this.s.a(v1_1);
            if (v6_1 == v2_1) {
                return v2_1;
            }
        } else {
            if (v3_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                AB.Nu0.d0(v6_1);
            }
        }
        String v6_5 = ((String) v6_1);
        char[] v0_2 = new char[1];
        v0_2[0] = 47;
        return AB.r22.W0(v6_5, v0_2);
    }

    public final AB.Z5 W(String p4, String p5)
    {
        AB.Z5 v0_1 = new AB.Z5();
        v0_1.K(p4);
        v0_1.u("Accept", p5);
        String v5_2 = this.t;
        if (!AB.r22.s0(v5_2)) {
            try {
                int v1_1 = new AB.Is0();
                v1_1.g(0, p4);
                String v4_1 = v1_1.c();
            } catch (IllegalArgumentException) {
                v4_1 = 0;
            }
            String v4_2;
            if (v4_1 == null) {
                v4_2 = 0;
            } else {
                String v4_3 = v4_1.f();
                v4_3.e("/");
                v4_3.i = 0;
                v4_3.h = 0;
                v4_2 = v4_3.c();
            }
            if (!AB.fs.x(v4_2, 0)) {
                v0_1.u("Authorization", "Bearer ".concat(v5_2));
            }
        }
        this.h0(v0_1, 0);
        return v0_1;
    }

    public final Object Z(AB.yd0 p28, AB.GG p29)
    {
        String v2_1;
        if (!(p29 instanceof AB.ie)) {
            v2_1 = new AB.ie(this, p29);
        } else {
            v2_1 = ((AB.ie) p29);
            AB.AH v3_2 = ((AB.ie) p29).h;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((AB.ie) p29).h = (v3_2 - -2147483648);
            }
        }
        AB.yd0 v1_5;
        int v4_1;
        AB.me v7;
        AB.yd0 v1_2 = v2_1.f;
        AB.AH v3_1 = AB.AH.a;
        int v4_0 = v2_1.h;
        if (v4_0 == 0) {
            AB.Nu0.d0(v1_2);
            v2_1.d = this;
            v1_5 = p28;
            v2_1.e = p28;
            v2_1.h = 1;
            v4_1 = this.x(v2_1);
            if (v4_1 != v3_1) {
                v7 = this;
                String v15_1 = ((String) v4_1);
                AB.uw0.I(v15_1, "<this>");
                try {
                    AB.hd v8_1 = new AB.Is0();
                    v8_1.g(0, v15_1);
                    AB.hd v8_2 = v8_1.c();
                } catch (IllegalArgumentException) {
                    v8_2 = 0;
                }
                AB.hd v8_3;
                if (v8_2 == null) {
                    v8_3 = 0;
                } else {
                    v8_3 = v8_2.k("/wefeed-mobile-bff/feedback/submit");
                }
                if ((v8_3 == null) || (v7.C.a(v8_3, "POST") != 1)) {
                    AB.hd v6_5;
                    if (!AB.dT1.D0(new String[] {"membership", "payment"})).contains(v1_5.b())) {
                        v6_5 = v1_5.b();
                    } else {
                        v6_5 = "other";
                    }
                    v1_5 = AB.yd0.a(v1_5, v6_5);
                }
                AB.hd v6_6 = new AB.hd;
                AB.Q90 v16 = AB.Q90.a;
                v6_6("POST", "/wefeed-mobile-bff/feedback/submit", v16, v7.F.c(AB.yd0.Companion.serializer(), v1_5), AB.gd.b, 0, v15_1, v16, 0, 0, 0, 0, 0, 0, 0, 0, 130656);
                AB.yd0 v1_1 = AB.vd0.Companion.serializer();
                v2_1.d = 0;
                v2_1.e = 0;
                v2_1.h = 2;
                v1_2 = v7.s(v6_6, v1_1, v2_1);
                if (v1_2 == v3_1) {
                    return v3_1;
                }
            } else {
                return v3_1;
            }
        } else {
            if (v4_0 == 1) {
                int v4_2 = v2_1.e;
                v7 = v2_1.d;
                AB.Nu0.d0(v1_2);
                v4_1 = v1_2;
                v1_5 = v4_2;
            } else {
                if (v4_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    AB.Nu0.d0(v1_2);
                }
            }
        }
        return v1_2;
    }

    public final Object a(String p14, AB.aD1 p15, AB.zk0 p16, AB.GG p17)
    {
        AB.we v1_1;
        if (!(p17 instanceof AB.zd)) {
            v1_1 = new AB.zd(this, p17);
        } else {
            v1_1 = ((AB.zd) p17);
            long v2_5 = ((AB.zd) p17).f;
            if ((v2_5 & -2147483648) == 0) {
            } else {
                ((AB.zd) p17).f = (v2_5 - -2147483648);
            }
        }
        int v0_1 = v1_1.d;
        AB.AH v9 = AB.AH.a;
        long v2_1 = v1_1.f;
        try {
            if (v2_1 == 0) {
                AB.Nu0.d0(v0_1);
                if (p15.e() == AB.ZC1.a) {
                    int v0_3 = p15.f();
                    long v2_3 = 40000;
                    if (v0_3 != 0) {
                        if (v0_3.longValue() <= 0) {
                            v0_3 = 0;
                        } else {
                        }
                        if (v0_3 != 0) {
                            v2_3 = AB.cv0.w(v0_3.longValue(), 40000);
                        }
                    }
                    String v11 = v2_3;
                    int v0_4 = new AB.Ad;
                    v0_4(this, 0, p16, p15, p14);
                    v1_1.f = 1;
                    v0_1 = AB.nv0.O(v11, v0_4, v1_1);
                    if (v0_1 != v9) {
                        int v0_11 = ((AB.Ge) v0_1);
                    } else {
                        return v9;
                    }
                } else {
                    return new AB.Ee(new AB.qe("Streaming supports text responses only"));
                }
            } else {
                if (v2_1 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    AB.Nu0.d0(v0_1);
                }
            }
        } catch (AB.ua2) {
            int v0_9 = v1_1.b;
            AB.uw0.F(v0_9);
            AB.Lv0.O(v0_9);
            v0_11 = new AB.Ee(new AB.we("Resolver stream timed out"));
        }
        return v0_11;
    }

    public final Object b(String p9, AB.aD1 p10, AB.GG p11)
    {
        AB.Dd v7 = new AB.Dd;
        v7(this, 0, 0, p10, p9);
        return AB.rf2.n0(AB.JQ.c, v7, p11);
    }

    public final Object c0(String p52, AB.v61 p53, String p54, String p55, AB.Wy p56, String p57, AB.jS1 p58, AB.zk0 p59, AB.wk0 p60, AB.GG p61)
    {
        AB.Yt v3_1;
        AB.y61 v2_0 = p56;
        if (!(p61 instanceof AB.je)) {
            v3_1 = new AB.je(this, p61);
        } else {
            v3_1 = ((AB.je) p61);
            long v4_7 = ((AB.je) p61).u;
            if ((v4_7 & -2147483648) == 0) {
            } else {
                ((AB.je) p61).u = (v4_7 - -2147483648);
            }
        }
        AB.zk0 v12_0;
        AB.y61 v2_1;
        AB.zk0 v10_0;
        int v13;
        int v18_0;
        AB.B61 v61_1;
        int v14;
        Integer v30_0;
        AB.v61 v21_1;
        long v4_3;
        AB.x61 v8_0;
        AB.jS1 v11_0;
        AB.Yt v3_3;
        AB.Wy v20_0;
        AB.F61 v9;
        AB.zk0 v31;
        int v19_0;
        Throwable v0_2 = v3_1.s;
        long v4_2 = AB.AH.a;
        AB.zk0 v5_1 = v3_1.u;
        int v6_1 = AB.r61.d;
        AB.r61 v7_0 = AB.x61.i;
        if (v5_1 == null) {
            AB.zk0 v5_2;
            AB.Nu0.d0(v0_2);
            v9 = this.n();
            v8_0 = v9.a();
            if (p57 != null) {
                v5_2 = p57;
            } else {
                v5_2 = AB.Qz.j("toString(...)");
            }
            Throwable v0_9 = v3_1.b;
            AB.uw0.F(v0_9);
            AB.zk0 v10_3 = ((AB.t61) v0_9.I(AB.t61.e));
            if (v10_3 != null) {
                v14 = v10_3;
            } else {
                AB.zk0 v10_6 = ((AB.CO0) v0_9.I(AB.CO0.h));
                if (v10_6 == null) {
                    v14 = 0;
                } else {
                    v10_3 = v10_6.N();
                }
            }
            Throwable v0_11 = ((AB.D61) v0_9.I(AB.D61.c));
            if (v0_11 == null) {
                v0_11 = new AB.D61();
            }
            AB.zk0 v10_8 = v0_11;
            try {
                Throwable v0_13 = this.l;
                AB.jS1 v11_1 = new AB.E61;
                v11_1(p52, p54, p55, this.p(), p56.b, v8_0, v5_2, p58, p53, Boolean.valueOf(p56.a));
                Throwable v0_14 = v0_13.e(v11_1);
            } catch (RuntimeException) {
                v0_14 = 0;
            }
            AB.jS1 v11_2 = v0_14;
            AB.zk0 v12_2 = ((Number) this.k.g()).longValue();
            try {
                v61_1 = v6_1;
                try {
                    Throwable v0_19 = new AB.ke(p60, 0);
                    try {
                        v3_1.d = this;
                        int v15_0 = p52;
                        try {
                            v3_1.e = p52;
                            int v6_0 = p53;
                            try {
                                v3_1.f = p53;
                                v3_1.g = p54;
                                v3_1.h = p55;
                                v3_1.i = p56;
                                v3_1.j = p58;
                                v3_1.k = p59;
                                v3_1.l = v9;
                                v3_1.m = v8_0;
                                v3_1.n = v5_2;
                                v3_1.o = v14;
                                v3_1.p = v10_8;
                                v3_1.q = v11_2;
                                v3_1.r = v12_2;
                                v3_1.u = 1;
                                v0_2 = AB.rf2.n0(v10_8, v0_19, v3_1);
                            } catch (Throwable v0_1) {
                                long v4_1 = this;
                                v20_0 = p54;
                                v21_1 = p55;
                                v31 = v5_2;
                                AB.zk0 v5_0 = v10_8;
                                AB.Yt v3_2 = v11_2;
                                int v52_1 = 0;
                                v11_0 = p58;
                                v10_0 = p59;
                                try {
                                    int v53_2 = v2_0;
                                    try {
                                        int v17_0 = v0_1.getMessage();
                                    } catch (Throwable v0_0) {
                                        AB.Wy v54_2 = v3_2;
                                        AB.v61 v55_2 = v6_0;
                                        int v1_6 = v52_1;
                                        v2_0 = v53_2;
                                        int v34 = v55_2;
                                        AB.s61 v45 = v8_0;
                                        AB.F61 v33 = v15_0;
                                        AB.Wy v35 = v20_0;
                                        AB.v61 v36 = v21_1;
                                        AB.D61 v46 = v31;
                                        AB.v61 v21_0 = v9;
                                    }
                                    if (v17_0 == 0) {
                                        try {
                                            v17_0 = "";
                                        } catch (Throwable v0_0) {
                                            v1_6 = v52_1;
                                            v2_0 = v53_2;
                                            v34 = v6_0;
                                        }
                                    }
                                    v54_2 = v3_2;
                                    v55_2 = v6_0;
                                    if (!(v0_1 instanceof AB.ua2)) {
                                        int v6_3 = AB.xe.f;
                                    } else {
                                        v6_3 = AB.xe.b;
                                    }
                                    int v1_9 = new AB.Ee(new AB.we(v17_0, v6_3));
                                    AB.y61 v2_11 = v5_0.R().e();
                                    v4_1.getClass();
                                    AB.Yt v3_7 = new AB.id(v1_9, v2_11);
                                    try {
                                        throw v0_1;
                                    } catch (Throwable v0_0) {
                                        v2_0 = v53_2;
                                        v34 = v55_2;
                                        v1_6 = v3_7;
                                        v45 = v8_0;
                                        v33 = v15_0;
                                        v35 = v20_0;
                                        v36 = v21_1;
                                        v46 = v31;
                                        v3_2 = v54_2;
                                    }
                                } catch (Throwable v0_0) {
                                    v53_2 = v2_0;
                                    v54_2 = v3_2;
                                    v55_2 = v6_0;
                                    v1_6 = v52_1;
                                }
                            } catch (Throwable v0_0) {
                                v4_1 = this;
                                v35 = p54;
                                v36 = p55;
                                v46 = v5_2;
                                v34 = v6_0;
                                v45 = v8_0;
                                v21_0 = v9;
                                v5_0 = v10_8;
                                v3_2 = v11_2;
                                v33 = v15_0;
                                v1_6 = 0;
                                v11_0 = p58;
                                v10_0 = p59;
                            }
                            if (v0_2 != v4_2) {
                                v3_3 = this;
                                v20_0 = p54;
                                v21_1 = p55;
                                v31 = v5_2;
                                v19_0 = p53;
                                v30_0 = v8_0;
                                v4_3 = v12_2;
                                v18_0 = p52;
                                v13 = p56;
                                v12_0 = v10_8;
                                v2_1 = v11_2;
                                v11_0 = p58;
                                v10_0 = p59;
                                try {
                                    v1_6 = ((AB.id) v0_2);
                                    try {
                                        AB.y61 v2_15;
                                        Throwable v0_6 = v1_6.a;
                                    } catch (Throwable v0_1) {
                                        v52_1 = v1_6;
                                        v15_0 = v18_0;
                                        v6_0 = v19_0;
                                        v8_0 = v30_0;
                                        AB.Wy v48_1 = v3_3;
                                        v3_2 = v2_1;
                                        v2_0 = v13;
                                        v4_1 = v48_1;
                                        v5_0 = v12_0;
                                        v12_2 = v4_3;
                                    } catch (Throwable v0_0) {
                                        int v52_3 = v9;
                                        v33 = v18_0;
                                        v34 = v19_0;
                                        v35 = v20_0;
                                        v36 = v21_1;
                                        v45 = v30_0;
                                        v46 = v31;
                                        v21_0 = v52_3;
                                        AB.Wy v48_0 = v3_3;
                                        v3_2 = v2_1;
                                        v2_0 = v13;
                                        v4_1 = v48_0;
                                        v5_0 = v12_0;
                                        v12_2 = v4_3;
                                    }
                                    if (v2_1 == null) {
                                        v2_15 = 0;
                                    } else {
                                        v2_15 = v1_6;
                                    }
                                    try {
                                        if (v2_15 != null) {
                                            int v52_5 = v9;
                                            AB.F61 v22_3 = AB.cv0.t(((((Number) v3_3.k.g()).longValue() - v4_3) / 1000000), 0);
                                            int v24_1 = v3_3.p();
                                            long v4_6 = v12_0.R();
                                            AB.zk0 v5_4 = v2_15.b;
                                            if (v5_4 == null) {
                                                v5_4 = v4_6.e();
                                            }
                                            AB.B61 v25_1;
                                            AB.y61 v2_17 = AB.me.b0(v2_15.a, v18_0, v19_0, v20_0, v21_1, v22_3, v24_1, v5_4, v13.a, v13.b, v30_0, v31, v11_0);
                                            AB.zk0 v5_6 = v4_6.i();
                                            int v6_13 = new AB.B61;
                                            AB.Wy v20_2 = v4_6.h();
                                            AB.v61 v21_2 = v4_6.f();
                                            AB.F61 v22_4 = v4_6.g();
                                            int v24_2 = v3_3.n();
                                            if (v14 == 0) {
                                                v25_1 = 0;
                                            } else {
                                                v25_1 = v14.M();
                                            }
                                            AB.p61 v26_2;
                                            AB.x61 v8_11;
                                            if (v14 == 0) {
                                                if (v11_0 == null) {
                                                    v26_2 = 0;
                                                } else {
                                                    v8_11 = AB.me.M(v11_0);
                                                    v26_2 = v8_11;
                                                }
                                            } else {
                                                v8_11 = v14.N();
                                                if (v8_11 != null) {
                                                }
                                            }
                                            Integer v27_2;
                                            if (v2_17.e != v7_0) {
                                                v27_2 = 0;
                                            } else {
                                                if (v14 == 0) {
                                                    v27_2 = v61_1;
                                                } else {
                                                    v27_2 = v14.L();
                                                }
                                            }
                                            v6_13(v20_2, v21_2, v22_4, v52_5, v24_2, v25_1, v26_2, v27_2, v4_6.d(), v4_6.b(), v4_6.c());
                                            v3_3.l.d(AB.y61.a(v2_17, v6_13, v5_6));
                                        }
                                    } catch (RuntimeException) {
                                        if (v10_0 != null) {
                                            v10_0.p(v1_6.a, v1_6.b);
                                        }
                                        return v0_6;
                                    }
                                    try {
                                    } catch (RuntimeException) {
                                    }
                                    return v0_6;
                                } catch (Throwable v0_1) {
                                    v15_0 = v18_0;
                                    v6_0 = v19_0;
                                    v8_0 = v30_0;
                                    v52_1 = 0;
                                } catch (Throwable v0_0) {
                                    v52_3 = v9;
                                    v33 = v18_0;
                                    v34 = v19_0;
                                    v35 = v20_0;
                                    v36 = v21_1;
                                    v45 = v30_0;
                                    v46 = v31;
                                    v1_6 = 0;
                                }
                            } else {
                                return v4_2;
                            }
                        } catch (Throwable v0_1) {
                            v6_0 = p53;
                        } catch (Throwable v0_0) {
                            v6_0 = p53;
                        }
                    } catch (Throwable v0_1) {
                        v15_0 = p52;
                    } catch (Throwable v0_0) {
                        v15_0 = p52;
                    }
                } catch (Throwable v0_1) {
                    v15_0 = p52;
                } catch (Throwable v0_0) {
                    v15_0 = p52;
                }
            } catch (Throwable v0_1) {
                v15_0 = p52;
                v61_1 = 0;
            } catch (Throwable v0_0) {
                v15_0 = p52;
                v61_1 = 0;
            }
        } else {
            if (v5_1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v4_3 = v3_1.r;
                v12_0 = v3_1.p;
                v14 = v3_1.o;
                int v15_1 = v3_1.n;
                v8_0 = v3_1.m;
                v9 = v3_1.l;
                v10_0 = v3_1.k;
                v11_0 = v3_1.j;
                v13 = v3_1.i;
                int v52_2 = v3_1.q;
                int v53_1 = v3_1.h;
                AB.Wy v54_1 = v3_1.g;
                AB.v61 v55_1 = v3_1.f;
                AB.y61 v2_7 = v3_1.e;
                v3_3 = v3_1.d;
                try {
                    AB.Nu0.d0(v0_2);
                    v21_1 = v53_1;
                    v20_0 = v54_1;
                    v19_0 = v55_1;
                    v18_0 = v2_7;
                    v61_1 = v6_1;
                    v30_0 = v8_0;
                    v31 = v15_1;
                    v2_1 = v52_2;
                } catch (Throwable v0_1) {
                    v21_1 = v53_1;
                    v20_0 = v54_1;
                    v61_1 = v6_1;
                    v31 = v15_1;
                    v6_0 = v55_1;
                    v15_0 = v2_1;
                    v2_0 = v13;
                    v48_1 = v3_3;
                    v3_2 = v52_2;
                    v52_1 = 0;
                } catch (Throwable v0_0) {
                    v36 = v53_1;
                    v35 = v54_1;
                    v34 = v55_1;
                    v33 = v2_1;
                    v61_1 = v6_1;
                    v45 = v8_0;
                    v21_0 = v9;
                    v2_0 = v13;
                    v46 = v15_1;
                    v1_6 = 0;
                    v48_0 = v3_3;
                    v3_2 = v52_2;
                }
            }
        }
        try {
            if (v1_6 != 0) {
                if (v3_2 == null) {
                    AB.Yt v3_8 = 0;
                } else {
                    v3_8 = v1_6;
                }
                if (v3_8 != null) {
                    long v37 = AB.cv0.t(((((Number) v4_1.k.g()).longValue() - v12_2) / 1000000), 0);
                    long v39 = v4_1.p();
                    AB.zk0 v5_3 = v5_0.R();
                    int v6_7 = v3_8.b;
                    if (v6_7 == 0) {
                        v6_7 = v5_3.e();
                    }
                    AB.y61 v2_12 = AB.me.b0(v3_8.a, v33, v34, v35, v36, v37, v39, v6_7, v2_0.a, v2_0.b, v45, v46, v11_0);
                    AB.Yt v3_10 = v5_3.i();
                    int v6_9 = new AB.B61;
                    int v18_1 = v5_3.h();
                    int v19_1 = v5_3.f();
                    AB.Wy v20_1 = v5_3.g();
                    AB.F61 v22_0 = v4_1.n();
                    if (v14 == 0) {
                        int v23_0 = 0;
                    } else {
                        v23_0 = v14.M();
                    }
                    if (v14 == 0) {
                        if (v11_0 == null) {
                            int v24_0 = 0;
                        } else {
                            AB.x61 v8_6 = AB.me.M(v11_0);
                            v24_0 = v8_6;
                        }
                    } else {
                        v8_6 = v14.N();
                        if (v8_6 != null) {
                        }
                    }
                    if (v2_12.e != v7_0) {
                        AB.B61 v25_0 = 0;
                    } else {
                        if (v14 == 0) {
                            v25_0 = v61_1;
                        } else {
                            v25_0 = v14.L();
                        }
                    }
                    v6_9(v18_1, v19_1, v20_1, v21_0, v22_0, v23_0, v24_0, v25_0, v5_3.d(), v5_3.b(), v5_3.c());
                    v4_1.l.d(AB.y61.a(v2_12, v6_9, v3_10));
                }
            }
        } catch (RuntimeException) {
            if (v1_6 != 0) {
                if (v10_0 != null) {
                    v10_0.p(v1_6.a, v1_6.b);
                }
            }
            throw v0_0;
        }
        try {
        } catch (RuntimeException) {
        }
    }

    public final void h0(AB.Z5 p11, String p12)
    {
        p11.u("User-Agent", "okhttp/4.12.0");
        p11.u("X-Region-Context", ((String) this.q.g()));
        p11.u("X-Client-Info", AB.me.m(this, 0, this.c, this.d, this.e, 0, 0, 49));
        String v0_3 = "OnStream".toLowerCase(java.util.Locale.ROOT);
        AB.uw0.H(v0_3, "toLowerCase(...)");
        p11.u("my_channel", v0_3);
        if (p12 != null) {
            p11.u("Authorization", "Bearer ".concat(p12));
        }
        return;
    }

    public final AB.F61 n()
    {
        try {
            AB.F61 v1_2;
            AB.F61 v1_0 = this.n;
        } catch (RuntimeException) {
            v1_2 = new AB.F61(63, 0, 0);
            return v1_2;
        }
        if (v1_0 != null) {
            v1_2 = ((AB.F61) v1_0.g());
            if (v1_2 != null) {
                return v1_2;
            }
        }
        String v2_1 = ((String) this.m.g());
        v1_2 = new AB.F61(62, 0, v2_1);
        return v1_2;
    }

    public final AB.Wy o()
    {
        try {
            AB.Wy v0_2 = ((AB.Wy) this.r.g());
        } catch (RuntimeException) {
            v0_2 = new AB.Wy(0, 0);
        }
        return v0_2;
    }

    public final long p()
    {
        try {
        } catch (RuntimeException) {
        }
        return AB.cv0.t(((Number) this.j.g()).longValue(), 0);
    }

    public final AB.Ge q(AB.hd p5, String p6, AB.Gy0 p7)
    {
        if ((AB.uw0.A(p5.b, "/wefeed-mobile-bff/subject-api/play-info")) || (AB.uw0.A(p5.b, "/wefeed-mobile-bff/subject-api/play-info/v2"))) {
            AB.SA v5_3 = ((Iterable) p5.c).iterator();
            do {
                AB.dh1 v0_2;
                String v1_1 = 0;
                if (!v5_3.hasNext()) {
                    v0_2 = 0;
                    break;
                } else {
                    v0_2 = v5_3.next();
                }
            } while(!AB.uw0.A(((String) ((AB.Rf1) v0_2).a), "subjectId"));
            AB.dh1 v0_3 = ((AB.Rf1) v0_2);
            if (v0_3 != null) {
                v1_1 = ((String) v0_3.b);
            }
            if (v1_1 == null) {
                v1_1 = "";
            }
            int v6_4;
            AB.SA v5_6 = "play_info_decode:".concat(v1_1);
            AB.uw0.I(v5_6, "scenario");
            AB.dh1 v0_7 = new AB.dh1(v5_6, new AB.d5(18), new AB.uY0(12));
            v0_7.a("json_decode_start", "response_body");
            AB.SA v5_8 = this.r(p7, p6);
            if (!(v5_8 instanceof AB.Fe)) {
                if (!(v5_8 instanceof AB.Ee)) {
                    throw new AB.SA(0);
                } else {
                    v6_4 = "decoding_error";
                }
            } else {
                v6_4 = "success";
            }
            v0_7.a("json_decode_end", v6_4);
            return v5_8;
        } else {
            return this.r(p7, p6);
        }
    }

    public final AB.Ge r(AB.Gy0 p4, String p5)
    {
        AB.ue v0 = "";
        AB.Fe v1_2;
        AB.ue v4_10 = ((AB.pe) this.f.b(AB.pe.Companion.serializer(p4), p5));
        AB.re v5_5 = v4_10.a;
        if (v5_5 == null) {
            AB.ue v4_1 = v4_10.c;
            if (v4_1 != null) {
                v1_2 = new AB.Fe(v4_1);
                return v1_2;
            } else {
                v1_2 = new AB.Ee(AB.ue.a);
                return v1_2;
            }
        } else {
            v1_2 = new AB.Ee(new AB.ye(v5_5, v4_10.b));
            return v1_2;
        }
    }

    public final Object s(AB.hd p4, AB.Gy0 p5, AB.DG p6)
    {
        return AB.rf2.n0(AB.JQ.c, new AB.pd(this, p4, p5, 0), p6);
    }

    public final Object u(AB.Z5 p8, AB.hd p9, AB.y11 p10, AB.GG p11)
    {
        Throwable v0_4;
        if (!(p11 instanceof AB.td)) {
            v0_4 = new AB.td(this, p11);
        } else {
            v0_4 = ((AB.td) p11);
            Throwable v1_5 = ((AB.td) p11).i;
            if ((v1_5 & -2147483648) == 0) {
            } else {
                ((AB.td) p11).i = (v1_5 - -2147483648);
            }
        }
        Integer v8_7;
        String v9_5;
        AB.me v10_1;
        Integer v11_2 = v0_4.g;
        Throwable v1_4 = AB.AH.a;
        Integer v2_0 = v0_4.i;
        try {
            if (v2_0 == null) {
                AB.Nu0.d0(v11_2);
                Integer v11_3 = p9.d;
                if (v11_3 != null) {
                    p8.z(p9.a, AB.mG0.l(v11_3, AB.cv0.J("application/json; charset=utf-8")));
                } else {
                    p8.z(p9.a, 0);
                }
                Integer v8_5 = p8.i();
                if ((!p9.q) || (p10 == null)) {
                    v9_5 = this.g.a(v8_5);
                    v8_7 = new AB.Pz1();
                    try {
                        v0_4.d = this;
                        v0_4.e = v9_5;
                        v0_4.f = v8_7;
                        v0_4.i = 2;
                        v11_2 = AB.xA.n0(v9_5, v0_4);
                    } catch (Integer v11_1) {
                        v10_1 = this;
                        String v9_1 = v9_5.n;
                        v10_1.getClass();
                        Throwable v1_2 = new AB.id(new AB.Ee(AB.me.L(v11_1, v9_1)), ((Integer) v8_7.a));
                    } catch (String v9_6) {
                        v10_1 = this;
                        String v9_8 = v9_6.getMessage();
                        if (v9_8 == null) {
                            v9_8 = "";
                        }
                        Integer v11_10 = new AB.Ee(new AB.qe(v9_8));
                        Integer v8_2 = ((Integer) v8_7.a);
                        v10_1.getClass();
                        v1_2 = new AB.id(v11_10, v8_2);
                    }
                    if (v11_2 != v1_4) {
                        v10_1 = this;
                        Integer v11_6 = ((java.io.Closeable) v11_2);
                        try {
                            Throwable v0_6 = ((AB.yH1) v11_6);
                            v8_7.a = new Integer(v0_6.d);
                            Throwable v0_8 = v10_1.H(v0_6);
                        } catch (Throwable v0_9) {
                            try {
                                throw v0_9;
                            } catch (Throwable v1_7) {
                                AB.uw0.K(v11_6, v0_9);
                                throw v1_7;
                            }
                        }
                        AB.uw0.K(v11_6, 0);
                        v1_2 = new AB.id(v0_8, ((Integer) v8_7.a));
                    } else {
                        return v1_4;
                    }
                } else {
                    v0_4.i = 1;
                    v11_2 = this.w(p10, v8_5, v0_4);
                    if (v11_2 != v1_4) {
                        return v11_2;
                    } else {
                        return v1_4;
                    }
                }
            } else {
                if (v2_0 == 1) {
                    AB.Nu0.d0(v11_2);
                    return v11_2;
                } else {
                    if (v2_0 != 2) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v8_7 = v0_4.f;
                        v9_5 = v0_4.e;
                        v10_1 = v0_4.d;
                        AB.Nu0.d0(v11_2);
                    }
                }
            }
        } catch (Integer v11_1) {
        } catch (String v9_6) {
        }
        return v1_2;
    }

    public final Object v(String p9, java.util.List p10, AB.Gy0 p11, AB.GG p12)
    {
        AB.ud v7 = new AB.ud;
        v7(this, p9, p10, p11, 0);
        return AB.rf2.n0(AB.JQ.c, v7, p12);
    }

    public final Object w(AB.y11 p7, AB.wB1 p8, AB.GG p9)
    {
        AB.me v0_2;
        if (!(p9 instanceof AB.xd)) {
            v0_2 = new AB.xd(this, p9);
        } else {
            v0_2 = ((AB.xd) p9);
            AB.id v1_5 = ((AB.xd) p9).i;
            if ((v1_5 & -2147483648) == 0) {
            } else {
                ((AB.xd) p9).i = (v1_5 - -2147483648);
            }
        }
        AB.we v8_3;
        AB.Ee v7_8;
        AB.me v0_3;
        AB.Ge v9_1 = v0_2.g;
        AB.id v1_4 = AB.AH.a;
        AB.Ee v2_1 = v0_2.i;
        AB.H61 v4_1 = 0;
        try {
            if (v2_1 == null) {
                AB.Nu0.d0(v9_1);
                AB.Ge v9_3 = v0_2.b;
                AB.uw0.F(v9_3);
                AB.Ge v9_5 = ((AB.D61) v9_3.I(AB.D61.c));
                AB.Ee v2_4 = p8.c.b("X-Request-Id");
                try {
                    ((AB.VI) p7).getClass();
                    v0_2.d = this;
                    v0_2.e = v9_5;
                    v0_2.f = v2_4;
                    v0_2.i = 1;
                    AB.Ee v7_6 = ((AB.VI) p7).b(p8, v0_2);
                } catch (AB.Ee v7_9) {
                    v0_3 = this;
                    v8_3 = v9_5;
                    AB.Ge v9_7 = v7_9;
                    v7_8 = v2_4;
                    AB.Ee v2_0 = 0;
                    if (v8_3 != null) {
                        AB.D61.O(v8_3, v9_7);
                    }
                    if (v8_3 != null) {
                        v8_3.P(v7_8);
                    }
                    if ((v9_7 instanceof AB.H61)) {
                        v4_1 = ((AB.H61) v9_7);
                    }
                    if (v4_1 != null) {
                        AB.Ee v7_2 = v4_1.g();
                        if (v7_2 != null) {
                            v2_0 = v7_2;
                        }
                    }
                    v0_3.getClass();
                    AB.id v1_1 = new AB.id(new AB.Ee(AB.me.L(v9_7, 0)), v2_0);
                } catch (AB.Ee v7_7) {
                    v0_3 = this;
                    v8_3 = v9_5;
                    AB.Ge v9_6 = v7_7;
                    v7_8 = v2_4;
                    if (v8_3 != null) {
                        v8_3.P(v7_8);
                    }
                    AB.Ge v9_9 = v9_6.getMessage();
                    if (v9_9 == null) {
                        v9_9 = "";
                    }
                    AB.Ee v7_13 = new AB.Ee(new AB.qe(v9_9));
                    v0_3.getClass();
                    v1_1 = new AB.id(v7_13, v4_1);
                }
                if (v7_6 != v1_4) {
                    v0_3 = this;
                    v8_3 = v9_5;
                    v9_1 = v7_6;
                    v7_8 = v2_4;
                    AB.Ge v9_8 = ((AB.x11) v9_1);
                    v2_0 = new Integer(v9_8.a);
                    if (v8_3 != null) {
                        v8_3.Q(v9_8.a);
                    }
                    if (v8_3 != null) {
                        v0_3.getClass();
                        AB.id v1_8 = AB.me.y(v9_8);
                        if (v1_8 == null) {
                            v1_8 = v7_8;
                        }
                        v8_3.P(v1_8);
                    }
                    if ((v9_8.c != null) && (v8_3 != null)) {
                        v8_3.L();
                    }
                    v1_1 = new AB.id(v0_3.G(v9_8), v2_0);
                } else {
                    return v1_4;
                }
            } else {
                if (v2_1 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v7_8 = v0_2.f;
                    v8_3 = v0_2.e;
                    v0_3 = v0_2.d;
                    AB.Nu0.d0(v9_1);
                }
            }
        } catch (AB.Ge v9_7) {
        } catch (AB.Ge v9_6) {
        }
        return v1_1;
    }

    public final Object x(AB.GG p5)
    {
        boolean v0_0 = 0;
        String v1 = this.w;
        if (v1 != null) {
            try {
                AB.gu v2_2 = new AB.Is0();
                v2_2.g(0, v1);
                AB.gu v2_3 = v2_2.c();
            } catch (IllegalArgumentException) {
                v2_3 = 0;
            }
            if (v2_3 != null) {
                v0_0 = v2_3.k("/wefeed-mobile-bff/feedback/submit");
            }
        }
        if ((v1 == null) || ((!v0_0) || (!this.C.a(v0_0, "POST")))) {
            return this.V(p5);
        } else {
            return v1;
        }
    }
}
