// class: Lcom/community/newroom/data/resolver/ResolverJavascriptBridge;
// dex: classes2.dex
// decompiled with androguard 4.1.4 DecompilerDAD

package com.community.newroom.data.resolver;
public final class ResolverJavascriptBridge {
    public static final int $stable = 8;
    private static final AB.qE1 Companion = None;
    public static final String LOG_TAG = "ResolverExecution";
    public static final int MAXIMUM_CDN_ASSESSMENT_HOST_COUNT = 32;
    public static final String RESULT_SIZE_ERROR_ENVELOPE = "{"ok":false,"error":"Resolver result exceeds bridge size limit"}";
    private static final AB.gA1 SERVER_IDENTIFIER_PATTERN;
    private boolean active;
    private final AB.XC1 browserCapabilityRemoteDataSource;
    private final AB.VC1 browserSessionController;
    private final AB.zk0 browserSessionValidator;
    private final AB.OF1 bundle;
    private final AB.XC1 capabilityRemoteDataSource;
    private final AB.MA completion;
    private final java.util.concurrent.ConcurrentHashMap$KeySetView completionJobs;
    private final AB.XC1 cronetCapabilityRemoteDataSource;
    private final AB.wk0 deliverJavascript;
    private final AB.lx0 json;
    private final Object lifecycleMonitor;
    private final AB.j11 movieBoxMembership;
    private final AB.wk0 onPartialResultJson;
    private final java.util.concurrent.ConcurrentHashMap$KeySetView pendingRequests;
    private final AB.EF1 persistentValueStore;
    private final AB.HF1 progressSession;
    private final AB.jF1 purpose;
    private final AB.PD1 resolverDownloadQualityRepository;
    private final AB.zH scope;
    private final AB.hS1 serverQualityRepository;
    private final AB.qG1 sessionLocks;
    private final java.util.concurrent.ConcurrentHashMap sessionReleases;
    private final java.util.concurrent.ConcurrentHashMap streamAcknowledgments;
    private final java.util.concurrent.ConcurrentHashMap streamJobs;
    private final AB.Mm2 websiteSessionStore;

    static ResolverJavascriptBridge()
    {
        com.community.newroom.data.resolver.ResolverJavascriptBridge.Companion = new AB.qE1();
        com.community.newroom.data.resolver.ResolverJavascriptBridge.SERVER_IDENTIFIER_PATTERN = new AB.gA1("^[a-z0-9][a-z0-9_-]{0,63}$");
        return;
    }

    public ResolverJavascriptBridge(AB.OF1 p16, AB.XC1 p17, AB.XC1 p18, AB.XC1 p19, AB.EF1 p20, AB.hS1 p21, AB.PD1 p22, AB.jF1 p23, AB.lx0 p24, AB.MA p25, AB.HF1 p26, AB.wk0 p27, AB.wk0 p28, AB.qG1 p29, AB.Mm2 p30, AB.VC1 p31, AB.zk0 p32, AB.j11 p33)
    {
        AB.uw0.I(p16, "bundle");
        AB.uw0.I(p17, "capabilityRemoteDataSource");
        AB.uw0.I(p20, "persistentValueStore");
        AB.uw0.I(p21, "serverQualityRepository");
        AB.uw0.I(p22, "resolverDownloadQualityRepository");
        AB.uw0.I(p23, "purpose");
        AB.uw0.I(p24, "json");
        AB.uw0.I(p25, "completion");
        AB.uw0.I(p26, "progressSession");
        AB.uw0.I(p27, "onPartialResultJson");
        AB.uw0.I(p28, "deliverJavascript");
        AB.uw0.I(p29, "sessionLocks");
        AB.uw0.I(p32, "browserSessionValidator");
        this.bundle = p16;
        this.capabilityRemoteDataSource = p17;
        this.cronetCapabilityRemoteDataSource = p18;
        this.browserCapabilityRemoteDataSource = p19;
        this.persistentValueStore = p20;
        this.serverQualityRepository = p21;
        this.resolverDownloadQualityRepository = p22;
        this.purpose = p23;
        this.json = p24;
        this.completion = p25;
        this.progressSession = p26;
        this.onPartialResultJson = p27;
        this.deliverJavascript = p28;
        this.sessionLocks = p29;
        this.websiteSessionStore = p30;
        this.browserSessionController = p31;
        this.browserSessionValidator = p32;
        this.movieBoxMembership = p33;
        this.scope = AB.rf2.b(AB.KJ0.S(AB.wv0.j(), AB.JQ.c));
        this.lifecycleMonitor = new Object();
        this.active = 1;
        this.sessionReleases = new java.util.concurrent.ConcurrentHashMap();
        this.pendingRequests = java.util.concurrent.ConcurrentHashMap.newKeySet();
        this.streamJobs = new java.util.concurrent.ConcurrentHashMap();
        this.streamAcknowledgments = new java.util.concurrent.ConcurrentHashMap();
        this.completionJobs = java.util.concurrent.ConcurrentHashMap.newKeySet();
        return;
    }

    public ResolverJavascriptBridge(AB.OF1 p22, AB.XC1 p23, AB.XC1 p24, AB.XC1 p25, AB.EF1 p26, AB.hS1 p27, AB.PD1 p28, AB.jF1 p29, AB.lx0 p30, AB.MA p31, AB.HF1 p32, AB.wk0 p33, AB.wk0 p34, AB.qG1 p35, AB.Mm2 p36, AB.VC1 p37, AB.zk0 p38, AB.j11 p39, int p40, AB.QP p41)
    {
        AB.qG1 v16;
        if ((p40 & 8192) == 0) {
            v16 = p35;
        } else {
            v16 = AB.qG1.b;
        }
        AB.Mm2 v17;
        if ((p40 & 16384) == 0) {
            v17 = p36;
        } else {
            v17 = 0;
        }
        AB.VC1 v18;
        if ((32768 & p40) == 0) {
            v18 = p37;
        } else {
            v18 = 0;
        }
        AB.zk0 v19;
        if ((65536 & p40) == 0) {
            v19 = p38;
        } else {
            v19 = AB.KC.w;
        }
        AB.j11 v20;
        if ((p40 & 131072) == 0) {
            v20 = p39;
        } else {
            v20 = 0;
        }
        this(p22, p23, p24, p25, p26, p27, p28, p29, p30, p31, p32, p33, p34, v16, v17, v18, v19, v20);
        return;
    }

    public static synthetic AB.Bg2 a(com.community.newroom.data.resolver.ResolverJavascriptBridge p0, String p1, AB.I02 p2, Throwable p3)
    {
        return com.community.newroom.data.resolver.ResolverJavascriptBridge.executeStreamAsync$lambda$5$lambda$4(p0, p1, p2, p3);
    }

    public static final synthetic AB.iD1 access$capabilityResponse(com.community.newroom.data.resolver.ResolverJavascriptBridge p0, AB.fD1 p1)
    {
        return p0.capabilityResponse(p1);
    }

    public static final synthetic Object access$decodeAndExecute(com.community.newroom.data.resolver.ResolverJavascriptBridge p0, String p1, AB.XC1 p2, AB.zk0 p3, AB.DG p4)
    {
        return p0.decodeAndExecute(p1, p2, p3, p4);
    }

    public static final synthetic void access$deliverResponse(com.community.newroom.data.resolver.ResolverJavascriptBridge p0, String p1, AB.iD1 p2)
    {
        p0.deliverResponse(p1, p2);
        return;
    }

    public static final synthetic AB.VC1 access$getBrowserSessionController$p(com.community.newroom.data.resolver.ResolverJavascriptBridge p0)
    {
        return p0.browserSessionController;
    }

    public static final synthetic AB.OF1 access$getBundle$p(com.community.newroom.data.resolver.ResolverJavascriptBridge p0)
    {
        return p0.bundle;
    }

    public static final synthetic AB.qE1 access$getCompanion$p()
    {
        return com.community.newroom.data.resolver.ResolverJavascriptBridge.Companion;
    }

    public static final synthetic AB.MA access$getCompletion$p(com.community.newroom.data.resolver.ResolverJavascriptBridge p0)
    {
        return p0.completion;
    }

    public static final synthetic AB.wk0 access$getDeliverJavascript$p(com.community.newroom.data.resolver.ResolverJavascriptBridge p0)
    {
        return p0.deliverJavascript;
    }

    public static final synthetic AB.lx0 access$getJson$p(com.community.newroom.data.resolver.ResolverJavascriptBridge p0)
    {
        return p0.json;
    }

    public static final synthetic java.util.concurrent.ConcurrentHashMap$KeySetView access$getPendingRequests$p(com.community.newroom.data.resolver.ResolverJavascriptBridge p0)
    {
        return p0.pendingRequests;
    }

    public static final synthetic AB.HF1 access$getProgressSession$p(com.community.newroom.data.resolver.ResolverJavascriptBridge p0)
    {
        return p0.progressSession;
    }

    public static final synthetic AB.jF1 access$getPurpose$p(com.community.newroom.data.resolver.ResolverJavascriptBridge p0)
    {
        return p0.purpose;
    }

    public static final synthetic AB.PD1 access$getResolverDownloadQualityRepository$p(com.community.newroom.data.resolver.ResolverJavascriptBridge p0)
    {
        return p0.resolverDownloadQualityRepository;
    }

    public static final synthetic AB.gA1 access$getSERVER_IDENTIFIER_PATTERN$cp()
    {
        return com.community.newroom.data.resolver.ResolverJavascriptBridge.SERVER_IDENTIFIER_PATTERN;
    }

    public static final synthetic AB.hS1 access$getServerQualityRepository$p(com.community.newroom.data.resolver.ResolverJavascriptBridge p0)
    {
        return p0.serverQualityRepository;
    }

    public static final synthetic AB.qG1 access$getSessionLocks$p(com.community.newroom.data.resolver.ResolverJavascriptBridge p0)
    {
        return p0.sessionLocks;
    }

    public static final synthetic java.util.concurrent.ConcurrentHashMap access$getSessionReleases$p(com.community.newroom.data.resolver.ResolverJavascriptBridge p0)
    {
        return p0.sessionReleases;
    }

    public static final synthetic java.util.concurrent.ConcurrentHashMap access$getStreamAcknowledgments$p(com.community.newroom.data.resolver.ResolverJavascriptBridge p0)
    {
        return p0.streamAcknowledgments;
    }

    public static final synthetic AB.jF1 access$resolverPurpose(com.community.newroom.data.resolver.ResolverJavascriptBridge p0, String p1)
    {
        return p0.resolverPurpose(p1);
    }

    public static synthetic AB.Bg2 b(com.community.newroom.data.resolver.ResolverJavascriptBridge p0, AB.I02 p1, Throwable p2)
    {
        return com.community.newroom.data.resolver.ResolverJavascriptBridge.trackCompletionJob$lambda$16(p0, p1, p2);
    }

    private final AB.iD1 capabilityResponse(AB.fD1 p12)
    {
        AB.iD1 v0_0;
        AB.iD1 v10 = new AB.iD1;
        boolean v1 = p12.a;
        AB.iD1 v0_7 = p12.g.ordinal();
        if (v0_7 == null) {
            v0_0 = "text";
        } else {
            if (v0_7 != 1) {
                throw new AB.SA();
            } else {
                v0_0 = "base64";
            }
        }
        String v7 = v0_0;
        AB.iD1 v0_5;
        if (!p12.a) {
            AB.iD1 v0_3 = new StringBuilder("HTTP ");
            v0_3.append(p12.b);
            v0_5 = v0_3.toString();
        } else {
            v0_5 = "";
        }
        v10(v1, p12.b, p12.c, p12.d, p12.e, p12.f, v7, v0_5, 512);
        return v10;
    }

    private final Object decodeAndExecute(String p30, AB.XC1 p31, AB.zk0 p32, AB.DG p33)
    {
        int v5_1;
        Long v4_26 = "";
        if (!(p33 instanceof AB.vE1)) {
            v5_1 = new AB.vE1(this, p33);
        } else {
            v5_1 = ((AB.vE1) p33);
            String v6_4 = ((AB.vE1) p33).h;
            if ((v6_4 & -2147483648) == 0) {
            } else {
                ((AB.vE1) p33).h = (v6_4 - -2147483648);
            }
        }
        AB.zl2 v0_2;
        Object v3_6;
        com.community.newroom.data.resolver.ResolverJavascriptBridge v2_1;
        Object v3_0 = v5_1.f;
        String v6_1 = AB.AH.a;
        String v7_6 = v5_1.h;
        if (v7_6 == null) {
            AB.Nu0.d0(v3_0);
            try {
                try {
                    Object v3_12 = ((AB.dD1) this.json.b(AB.dD1.Companion.serializer(), p30));
                    v4_26 = v3_12.j;
                } catch (AB.zl2 v0_17) {
                    com.community.newroom.data.resolver.ResolverJavascriptBridge v2_6 = 2;
                    AB.zl2 v0_36 = v0_17.getMessage();
                    if (v0_36 != null) {
                        v4_26 = v0_36;
                    }
                    return com.community.newroom.data.resolver.ResolverJavascriptBridge.networkError$default(this, v4_26, 0, v2_6, 0);
                }
                if ((v4_26 == null) || ((p31 == this.browserCapabilityRemoteDataSource) && (((Boolean) this.browserSessionValidator.p(new AB.IF1(this.bundle.a), v4_26)).booleanValue()))) {
                    java.util.Map v13_5 = v3_12.h;
                    if ((v3_12.k == null) || ((p31 == this.browserCapabilityRemoteDataSource) && ((p32 == null) && ((v4_26 == null) && ((AB.uw0.A(v13_5, "api")) && ((AB.uw0.A(v3_12.a, "POST")) && (v3_12.d.length() <= 0))))))) {
                        String v7_20 = v3_12.g;
                        if ((p32 == null) || ((AB.y22.T(v13_5, "api")) && (AB.y22.T(v7_20, "text")))) {
                            AB.zl2 v15_0;
                            if (!AB.y22.T(v13_5, "runtime")) {
                                v15_0 = 0;
                            } else {
                                long v12_1 = this.bundle.e;
                                java.util.Map v13_0 = v3_12.b;
                                AB.uw0.I(v13_0, "requestUrl");
                                long v12_2 = v12_1.iterator();
                                AB.zl2 v15_1 = 0;
                                String v14_1 = 0;
                                while (v12_2.hasNext()) {
                                    AB.aD1 v16_1 = v12_2.next();
                                    if (AB.uw0.A(((AB.NF1) v16_1).b, v13_0)) {
                                        if (v14_1 == null) {
                                            v14_1 = 1;
                                            v15_1 = v16_1;
                                        } else {
                                            v15_1 = 0;
                                        }
                                    }
                                    v15_0 = ((AB.NF1) v15_1);
                                    if (v15_0 == null) {
                                        return com.community.newroom.data.resolver.ResolverJavascriptBridge.networkError$default(this, "Resolver runtime resource is not trusted", 0, 2, 0);
                                    }
                                }
                                if (v14_1 == null) {
                                }
                            }
                            Long v4_2;
                            int v21;
                            AB.wE1 v8_5 = v3_12.e;
                            AB.uw0.I(v8_5, "identifier");
                            if (!v8_5.equalsIgnoreCase("text")) {
                                if (!v8_5.equalsIgnoreCase("base64")) {
                                    v21 = 0;
                                } else {
                                    v4_2 = AB.YC1.b;
                                    v21 = v4_2;
                                }
                            } else {
                                v4_2 = AB.YC1.a;
                            }
                            if (v21 != 0) {
                                Long v4_4;
                                if (!AB.y22.T(v7_20, "base64")) {
                                    v4_4 = AB.ZC1.a;
                                } else {
                                    v4_4 = AB.ZC1.b;
                                }
                                Long v24;
                                Long v4_5 = v3_12.i;
                                if (v4_5 == null) {
                                    v24 = 0;
                                } else {
                                    if (v4_5.longValue() <= 0) {
                                        v4_5 = 0;
                                    }
                                    if (v4_5 == null) {
                                    } else {
                                        v24 = new Long(AB.cv0.w(v4_5.longValue(), 40000));
                                    }
                                }
                                Long v4_8 = new AB.aD1;
                                v4_8(v3_12.a, v3_12.b, v3_12.c, v3_12.d, v21, v3_12.f, v4_4, v24, v3_12.j, 0, v3_12.k, 6656);
                                if (p32 != null) {
                                    AB.zl2 v0_1;
                                    if (!(p31 instanceof AB.PG1)) {
                                        v0_1 = 0;
                                    } else {
                                        v0_1 = ((AB.PG1) p31);
                                    }
                                    if (v0_1 != null) {
                                        String v7_8 = this.bundle.a;
                                        AB.wE1 v8_8 = new AB.wE1(p32, this, 0);
                                        v5_1.d = this;
                                        v5_1.e = v15_0;
                                        v5_1.h = 2;
                                        v3_0 = v0_1.a(v7_8, v4_8, v8_8, v5_1);
                                        if (v3_0 != v6_1) {
                                            v2_1 = this;
                                            v0_2 = v15_0;
                                            v3_6 = ((AB.Ge) v3_0);
                                        } else {
                                            return v6_1;
                                        }
                                    } else {
                                        return com.community.newroom.data.resolver.ResolverJavascriptBridge.networkError$default(this, "Streaming resolver capability is unavailable", 0, 2, 0);
                                    }
                                } else {
                                    com.community.newroom.data.resolver.ResolverJavascriptBridge v2_3 = this.bundle.a;
                                    v5_1.d = this;
                                    v5_1.e = v15_0;
                                    v5_1.h = 1;
                                    v3_0 = p31.b(v2_3, v4_8, v5_1);
                                    if (v3_0 != v6_1) {
                                        v2_1 = this;
                                        v0_2 = v15_0;
                                        v3_6 = ((AB.Ge) v3_0);
                                    } else {
                                        return v6_1;
                                    }
                                }
                            } else {
                                return com.community.newroom.data.resolver.ResolverJavascriptBridge.networkError$default(this, "Resolver request body encoding is not supported", 0, 2, 0);
                            }
                        } else {
                            return com.community.newroom.data.resolver.ResolverJavascriptBridge.networkError$default(this, "Streaming supports API text responses only", 0, 2, 0);
                        }
                    } else {
                        return com.community.newroom.data.resolver.ResolverJavascriptBridge.networkError$default(this, "Authenticated binary envelopes require a browser POST request", 0, 2, 0);
                    }
                } else {
                    return this.networkError("Browser session is unavailable", "session_unavailable");
                }
            } catch (AB.zl2 v0_17) {
                v2_6 = 2;
            } catch (AB.zl2 v0_33) {
                AB.zl2 v0_34 = v0_33.getMessage();
                if (v0_34 != null) {
                    v4_26 = v0_34;
                }
                return com.community.newroom.data.resolver.ResolverJavascriptBridge.networkError$default(this, v4_26, 0, 2, 0);
            }
        } else {
            if (v7_6 == 1) {
                v0_2 = v5_1.e;
                v2_1 = v5_1.d;
                AB.Nu0.d0(v3_0);
            } else {
                if (v7_6 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v0_2 = v5_1.e;
                    v2_1 = v5_1.d;
                    AB.Nu0.d0(v3_0);
                }
            }
        }
        AB.zl2 v0_25;
        if (!(v3_6 instanceof AB.Fe)) {
            if (!(v3_6 instanceof AB.Ee)) {
                throw new AB.SA();
            } else {
                Object v3_7 = ((AB.Ee) v3_6);
                AB.zl2 v0_21 = v3_7.a;
                Long v4_11 = new StringBuilder("Resolver capability failed: ");
                v4_11.append(v0_21);
                AB.uw0.I(v4_11.toString(), "message");
                v0_25 = com.community.newroom.data.resolver.ResolverJavascriptBridge.networkError$default(v2_1, v3_7.a.toString(), 0, 2, 0);
            }
        } else {
            if (v0_2 != null) {
                Long v4_16 = ((AB.fD1) ((AB.Fe) v3_6).a);
                if (v4_16.a) {
                    int v5_4 = v4_16.c;
                    Long v4_17 = v4_16.g;
                    AB.uw0.I(v5_4, "body");
                    AB.uw0.I(v4_17, "bodyEncoding");
                    try {
                        Long v4_20;
                        Long v4_18 = v4_17.ordinal();
                    } catch (IllegalArgumentException) {
                        AB.wE1 v8_9 = 0;
                        if (v8_9 == null) {
                            return com.community.newroom.data.resolver.ResolverJavascriptBridge.networkError$default(v2_1, "Resolver runtime resource integrity check failed", 0, 2, 0);
                        }
                    }
                    if (v4_18 == null) {
                        v4_20 = v5_4.getBytes(AB.Zx.a);
                        AB.uw0.H(v4_20, "getBytes(...)");
                    } else {
                        if (v4_18 != 1) {
                            throw new AB.SA();
                        } else {
                            v4_20 = AB.bp.a(AB.bp.c, v5_4);
                        }
                    }
                    if (((long) v4_20.length) == v0_2.d) {
                        long v12_9 = java.security.MessageDigest.getInstance("SHA-256").digest(v4_20);
                        AB.uw0.H(v12_9, "digest(...)");
                        v8_9 = AB.Xi.S0(v12_9, "", 0, 0, new AB.zl2(7), 30).equals(v0_2.c);
                    }
                }
            }
            v0_25 = v2_1.capabilityResponse(((AB.fD1) ((AB.Fe) v3_6).a));
        }
        return v0_25;
    }

    public static synthetic Object decodeAndExecute$default(com.community.newroom.data.resolver.ResolverJavascriptBridge p0, String p1, AB.XC1 p2, AB.zk0 p3, AB.DG p4, int p5, Object p6)
    {
        if ((p5 & 4) != 0) {
            p3 = 0;
        }
        return p0.decodeAndExecute(p1, p2, p3, p4);
    }

    private final void deliverResponse(String p5, AB.iD1 p6)
    {
        AB.wk0 v0 = this.deliverJavascript;
        String v1_0 = this.json;
        v1_0.getClass();
        String v2_1 = AB.p22.a;
        String v5_2 = v1_0.c(v2_1, p5);
        String v1_2 = this.json;
        v1_2.getClass();
        String v6_1 = v1_2.c(AB.iD1.Companion.serializer(), p6);
        v1_2.getClass();
        v0.a(AB.Qz.n("globalThis.__resolverReceiveResponse(", v5_2, ",", v1_2.c(v2_1, v6_1), ");"));
        return;
    }

    private final void executeRequestAsync(String p9, String p10, AB.XC1 p11)
    {
        if (this.pendingRequests.add(p9)) {
            AB.zH v0_2 = this.scope;
            AB.xE1 v7 = new AB.xE1;
            v7(0, p11, this, p10, p9);
            AB.rf2.P(v0_2, 0, 0, v7, 3);
            return;
        } else {
            return;
        }
    }

    private final void executeStreamAsync(String p12, String p13, AB.XC1 p14)
    {
        try {
            if (this.active) {
                if (this.streamJobs.size() < 4) {
                    if (this.pendingRequests.add(p12)) {
                        int v1_2 = this.scope;
                        AB.AE1 v10 = new AB.AE1;
                        v10(0, p14, this, p12, p13);
                        AB.I02 v13_2 = AB.rf2.P(v1_2, 0, AB.CH.b, v10, 1);
                        this.streamJobs.put(p12, v13_2);
                        v13_2.m(new AB.tg(this, p12, v13_2, 26));
                        v13_2.start();
                        return;
                    } else {
                        return;
                    }
                } else {
                    this.deliverResponse(p12, com.community.newroom.data.resolver.ResolverJavascriptBridge.networkError$default(this, "Too many concurrent resolver streams", 0, 2, 0));
                    return;
                }
            } else {
                return;
            }
        } catch (Throwable v12_1) {
            throw v12_1;
        }
    }

    private static final AB.Bg2 executeStreamAsync$lambda$5$lambda$4(com.community.newroom.data.resolver.ResolverJavascriptBridge p0, String p1, AB.Vw0 p2, Throwable p3)
    {
        if (p0.streamJobs.remove(p1, p2)) {
            p0.pendingRequests.remove(p1);
            p0.streamAcknowledgments.remove(p1);
        }
        return AB.Bg2.a;
    }

    private final AB.iD1 networkError(String p12, String p13)
    {
        if (AB.r22.s0(p12)) {
            p12 = "Resolver request failed";
        }
        AB.iD1 v12_1 = new AB.iD1;
        v12_1(0, 0, "", "", "", AB.R90.a, "text", 1, p12, p13);
        return v12_1;
    }

    public static synthetic AB.iD1 networkError$default(com.community.newroom.data.resolver.ResolverJavascriptBridge p0, String p1, String p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = "";
        }
        return p0.networkError(p1, p2);
    }

    private final AB.jF1 resolverPurpose(String p2)
    {
        AB.jF1 v2_2;
        if (!AB.y22.T(p2, "download")) {
            v2_2 = AB.jF1.a;
        } else {
            v2_2 = AB.jF1.b;
        }
        return v2_2;
    }

    private final void trackCompletionJob(AB.wk0 p5)
    {
        AB.I02 v5_2 = AB.rf2.P(this.scope, 0, AB.CH.b, new AB.DE1(p5, 0), 1);
        this.completionJobs.add(v5_2);
        v5_2.m(new AB.Uy1(this, 2, v5_2));
        v5_2.start();
        return;
    }

    private static final AB.Bg2 trackCompletionJob$lambda$16(com.community.newroom.data.resolver.ResolverJavascriptBridge p0, AB.Vw0 p1, Throwable p2)
    {
        p0.completionJobs.remove(p1);
        return AB.Bg2.a;
    }

    public final void acknowledgeStreamChunk(String p2, int p3, boolean p4)
    {
        AB.uw0.I(p2, "requestIdentifier");
        AB.NA v2_1 = ((AB.Rf1) this.streamAcknowledgments.get(p2));
        if (v2_1 != null) {
            if (((Number) v2_1.a).intValue() != p3) {
                v2_1 = 0;
            }
            if (v2_1 != null) {
                AB.NA v2_3 = ((AB.MA) v2_1.b);
                if (v2_3 != null) {
                    ((AB.NA) v2_3).b0(Boolean.valueOf(p4));
                }
            }
        }
        return;
    }

    public final void acquireSessionLockAsync(String p5)
    {
        AB.uw0.I(p5, "requestIdentifier");
        AB.NA v0_1 = AB.rO.c();
        try {
            if ((this.active) && (this.sessionReleases.putIfAbsent(p5, v0_1) == null)) {
                AB.rf2.P(this.scope, 0, 0, new AB.sE1(this, p5, v0_1, 0), 3);
                return;
            } else {
                return;
            }
        } catch (int v5_2) {
            throw v5_2;
        }
    }

    public final void assessCdnHostsAsync(String p4, String p5)
    {
        AB.uw0.I(p4, "requestIdentifier");
        AB.uw0.I(p5, "mediaHostsJson");
        if (this.pendingRequests.add(p4)) {
            AB.rf2.P(this.scope, 0, 0, new AB.tE1(0, this, p5, p4), 3);
            return;
        } else {
            return;
        }
    }

    public final Object awaitTrackedJobs(AB.DG p3)
    {
        AB.AH v0_0 = this.completionJobs;
        AB.uw0.H(v0_0, "completionJobs");
        AB.Bg2 v3_2 = AB.Ju2.M(((java.util.Collection) AB.Az.C1(v0_0)), p3);
        if (v3_2 != AB.AH.a) {
            return AB.Bg2.a;
        } else {
            return v3_2;
        }
    }

    public final void browserRequestAsync(String p3, String p4)
    {
        AB.uw0.I(p3, "requestIdentifier");
        AB.uw0.I(p4, "requestJson");
        int v0_2 = this.browserCapabilityRemoteDataSource;
        if (v0_2 != 0) {
            this.executeRequestAsync(p3, p4, v0_2);
            return;
        } else {
            this.deliverResponse(p3, com.community.newroom.data.resolver.ResolverJavascriptBridge.networkError$default(this, "Browser request capability is unavailable", 0, 2, 0));
            return;
        }
    }

    public final void browserRequestStreamAsync(String p3, String p4)
    {
        AB.uw0.I(p3, "requestIdentifier");
        AB.uw0.I(p4, "requestJson");
        int v0_2 = this.browserCapabilityRemoteDataSource;
        if (v0_2 != 0) {
            this.executeStreamAsync(p3, p4, v0_2);
            return;
        } else {
            this.deliverResponse(p3, com.community.newroom.data.resolver.ResolverJavascriptBridge.networkError$default(this, "Browser streaming is unavailable", 0, 2, 0));
            return;
        }
    }

    public final void browserSessionCommandAsync(String p4, String p5)
    {
        AB.uw0.I(p4, "requestIdentifier");
        AB.uw0.I(p5, "commandJson");
        try {
            if ((this.active) && (this.pendingRequests.add(p4))) {
                AB.rf2.P(this.scope, 0, 0, new AB.uE1(0, this, p5, p4), 3);
                return;
            } else {
                return;
            }
        } catch (int v4_2) {
            throw v4_2;
        }
    }

    public final void cancel()
    {
        try {
            this.active = 0;
            this.pendingRequests.clear();
            AB.rf2.q(this.scope, 0);
            AB.VC1 v0_2 = this.browserSessionController;
        } catch (android.os.Handler v1_1) {
            throw v1_1;
        }
        if (v0_2 != null) {
            v0_2.g.post(new AB.CC1(v0_2, 0));
        }
        return;
    }

    public final void cancelStream(String p2)
    {
        AB.uw0.I(p2, "requestIdentifier");
        AB.Vw0 v2_2 = ((AB.Vw0) this.streamJobs.get(p2));
        if (v2_2 != null) {
            v2_2.a(0);
        }
        return;
    }

    public final boolean compareAndSetPersistentValue(String p3, String p4, String p5)
    {
        AB.uw0.I(p3, "key");
        AB.uw0.I(p5, "value");
        try {
            if ((!this.active) || (!this.persistentValueStore.a(p3, p4, p5))) {
                int v3_2 = 0;
            } else {
                v3_2 = 1;
            }
        } catch (int v3_3) {
            throw v3_3;
        }
        return v3_2;
    }

    public final void complete(String p4)
    {
        AB.uw0.I(p4, "resultJson");
        if (this.active) {
            String v1_0;
            if (p4.length() > 262144) {
                v1_0 = 0;
            } else {
                v1_0 = 1;
            }
            if (v1_0 == null) {
                ((AB.NA) this.completion).b0("{\"ok\":false,\"error\":\"Resolver result exceeds bridge size limit\"}");
            } else {
                ((AB.NA) this.completion).b0(p4);
            }
            return;
        } else {
            return;
        }
    }

    public final void cronetRequestAsync(String p3, String p4)
    {
        AB.uw0.I(p3, "requestIdentifier");
        AB.uw0.I(p4, "requestJson");
        int v0_2 = this.cronetCapabilityRemoteDataSource;
        if (v0_2 != 0) {
            this.executeRequestAsync(p3, p4, v0_2);
            return;
        } else {
            this.deliverResponse(p3, com.community.newroom.data.resolver.ResolverJavascriptBridge.networkError$default(this, "Cronet resolver capability is unavailable", 0, 2, 0));
            return;
        }
    }

    public final void emitResult(String p4)
    {
        AB.uw0.I(p4, "resultJson");
        try {
            if (this.active) {
                AB.wk0 v1_0;
                if (p4.length() > 262144) {
                    v1_0 = 0;
                } else {
                    v1_0 = 1;
                }
                if (v1_0 != null) {
                    this.onPartialResultJson.a(p4);
                }
                return;
            } else {
                return;
            }
        } catch (Throwable v4_1) {
            throw v4_1;
        }
    }

    public final boolean hasWebsiteSession(String p4)
    {
        AB.uw0.I(p4, "url");
        try {
            int v1_0;
            if (!this.active) {
                v1_0 = 0;
            } else {
                int v1_2 = this.websiteSessionStore;
                if (v1_2 == 0) {
                } else {
                    v1_0 = 1;
                    if (v1_2.g(this.bundle.a, p4) != 1) {
                    }
                }
            }
        } catch (boolean v4_2) {
            throw v4_2;
        }
        return v1_0;
    }

    public final void log(String p2)
    {
        AB.uw0.I(p2, "message");
        return;
    }

    public final void movieBoxReplacementAsync(String p11, String p12, int p13, int p14)
    {
        AB.uw0.I(p11, "requestIdentifier");
        AB.uw0.I(p12, "operation");
        AB.j11 v2 = this.movieBoxMembership;
        if (v2 != null) {
            try {
                if ((this.active) && (this.pendingRequests.add(p11))) {
                    AB.zH v0_1 = this.scope;
                    AB.BE1 v9 = new AB.BE1;
                    v9(v2, p12, p13, p14, this, p11, 0);
                    AB.rf2.P(v0_1, 0, 0, v9, 3);
                    return;
                } else {
                    return;
                }
            } catch (int v11_2) {
                throw v11_2;
            }
        } else {
            return;
        }
    }

    public final String playbackCacheRevision(String p5)
    {
        AB.uw0.I(p5, "address");
        String v5_3;
        if (!this.active) {
            v5_3 = "";
        } else {
            java.util.Map v1_3 = new AB.FF1(this.persistentValueStore);
            String v2_0 = this.bundle.a;
            AB.uw0.I(v2_0, "provider");
            try {
                v5_3 = ((String) v1_3.s(v2_0).get(AB.FF1.t(p5)));
            } catch (String v5_4) {
                throw v5_4;
            }
            if (v5_3 == null) {
                v5_3 = "";
            }
        }
        return v5_3;
    }

    public final void rankServersAsync(String p11, String p12, String p13, String p14, String p15)
    {
        AB.uw0.I(p11, "requestIdentifier");
        AB.uw0.I(p12, "providerIdentifier");
        AB.uw0.I(p13, "serversJson");
        AB.uw0.I(p14, "purposeIdentifier");
        AB.uw0.I(p15, "mediaType");
        if (this.pendingRequests.add(p11)) {
            AB.zH v0_3 = this.scope;
            AB.CE1 v9 = new AB.CE1;
            v9(p12, this, p14, p13, p15, p11, 0);
            AB.rf2.P(v0_3, 0, 0, v9, 3);
            return;
        } else {
            return;
        }
    }

    public final String readPersistentValue(String p3)
    {
        AB.uw0.I(p3, "key");
        try {
            int v3_1;
            if (!this.active) {
                v3_1 = 0;
            } else {
                v3_1 = this.persistentValueStore.b(p3);
            }
        } catch (int v3_2) {
            throw v3_2;
        }
        return v3_1;
    }

    public final void recordServerResult(String p4)
    {
        AB.uw0.I(p4, "resultJson");
        this.trackCompletionJob(new AB.L7(this, p4, 0, 21));
        return;
    }

    public final String registerWebsiteSession(String p4)
    {
        AB.uw0.I(p4, "definitionJson");
        int v4_1;
        if (!this.active) {
            v4_1 = "";
        } else {
            AB.Mm2 v1_1 = this.websiteSessionStore;
            if (v1_1 == null) {
                v4_1 = 0;
            } else {
                v4_1 = v1_1.j(this.bundle.a, p4);
            }
            if (v4_1 == 0) {
            }
        }
        return v4_1;
    }

    public final void releaseSessionLock(String p2)
    {
        AB.uw0.I(p2, "requestIdentifier");
        AB.NA v2_2 = ((AB.MA) this.sessionReleases.get(p2));
        if (v2_2 != null) {
            ((AB.NA) v2_2).b0(AB.Bg2.a);
        }
        return;
    }

    public final void requestAsync(String p2, String p3)
    {
        AB.uw0.I(p2, "requestIdentifier");
        AB.uw0.I(p3, "requestJson");
        this.executeRequestAsync(p2, p3, this.capabilityRemoteDataSource);
        return;
    }

    public final void requestStreamAsync(String p2, String p3)
    {
        AB.uw0.I(p2, "requestIdentifier");
        AB.uw0.I(p3, "requestJson");
        this.executeStreamAsync(p2, p3, this.capabilityRemoteDataSource);
        return;
    }

    public final String secureRandomBytes(int p2)
    {
        if ((1 > p2) || (p2 >= 257)) {
            String v2_1 = "";
        } else {
            String v2_2 = new byte[p2];
            AB.em2.b.nextBytes(v2_2);
            v2_1 = AB.bp.b(AB.bp.c, v2_2);
        }
        return v2_1;
    }

    public final String websiteSessionCacheScope()
    {
        try {
            Throwable v2_0;
            if (!this.active) {
                v2_0 = "";
            } else {
                AB.Mm2 v1_2 = this.websiteSessionStore;
                if (v1_2 == null) {
                    v2_0 = 0;
                } else {
                    v2_0 = v1_2.f;
                }
                if (v2_0 == null) {
                }
            }
        } catch (AB.Mm2 v1_1) {
            throw v1_1;
        }
        return v2_0;
    }

    public final void writePersistentValue(String p4, String p5)
    {
        AB.uw0.I(p4, "key");
        AB.uw0.I(p5, "value");
        try {
            if (this.active) {
                AB.ta v1_2 = this.persistentValueStore;
                v1_2.getClass();
                v1_2.b.p(p4, p5);
            }
        } catch (Throwable v4_2) {
            throw v4_2;
        }
        return;
    }
}
