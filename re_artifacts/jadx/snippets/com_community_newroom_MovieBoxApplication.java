// class: Lcom/community/newroom/MovieBoxApplication;
// dex: classes.dex
// decompiled with androguard 4.1.4 DecompilerDAD

package com.community.newroom;
public final class MovieBoxApplication extends android.app.Application implements AB.It0, AB.XO0 {
    public static final synthetic int L;
    public AB.Z5 A;
    public final AB.CG B;
    public final AB.CG C;
    public final AB.B41 D;
    public volatile AB.L7 E;
    public final AB.km2 F;
    public final AB.qf G;
    public final AB.ef0 H;
    public final AB.G42 I;
    public volatile java.util.Set J;
    public final AB.G42 K;
    public final AB.G42 a;
    public final AB.t11 b;
    public AB.vi c;
    public AB.Lv2 d;
    public AB.Z5 e;
    public AB.W20 f;
    public final AB.G42 g;
    public final AB.G42 h;
    public final AB.G42 i;
    public final AB.G42 j;
    public final AB.G42 k;
    public final AB.G42 l;
    public final AB.G42 m;
    public final AB.G42 n;
    public final AB.G42 o;
    public final AB.G42 p;
    public AB.z01 q;
    public final AB.G42 r;
    public final AB.G42 s;
    public volatile boolean t;
    public AB.wk u;
    public AB.Ak v;
    public volatile AB.KY0 w;
    public AB.oA1 x;
    public AB.Py y;
    public AB.Yt z;

    public MovieBoxApplication()
    {
        this.a = AB.wv0.Y(new AB.tY0(this, 0));
        this.b = new AB.t11();
        this.g = AB.wv0.Y(new AB.tY0(this, 2));
        this.h = AB.wv0.Y(new AB.tY0(this, 3));
        this.i = AB.wv0.Y(new AB.tY0(this, 4));
        this.j = AB.wv0.Y(new AB.tY0(this, 5));
        this.k = AB.wv0.Y(new AB.d5(9));
        AB.wv0.Y(new AB.tY0(this, 6));
        this.l = AB.wv0.Y(new AB.tY0(this, 7));
        this.m = AB.wv0.Y(new AB.tY0(this, 8));
        this.n = AB.wv0.Y(new AB.tY0(this, 9));
        this.o = AB.wv0.Y(new AB.tY0(this, 10));
        this.p = AB.wv0.Y(new AB.tY0(this, 12));
        this.r = AB.wv0.Y(new AB.tY0(this, 21));
        this.s = AB.wv0.Y(new AB.tY0(this, 24));
        int v3_39 = AB.JQ.c;
        this.B = AB.rf2.b(AB.KJ0.S(AB.wv0.j(), v3_39));
        this.C = AB.rf2.b(AB.KJ0.S(AB.wv0.j(), v3_39));
        this.D = AB.xA.J();
        AB.Qv0.b(new AB.uY0(1));
        this.F = new AB.km2(new AB.vY0(this, 5));
        int v3_5 = new AB.vY0(this, 6);
        android.os.Looper v1_1 = new AB.r8;
        v1_1(0, this, com.community.newroom.MovieBoxApplication, "prepareImageDiskCache", "prepareImageDiskCache()V", 0, 6);
        this.G = new AB.qf(v3_5, v1_1);
        this.H = new AB.ef0(new AB.tY0(this, 27));
        this.I = AB.wv0.Y(new AB.tY0(this, 28));
        this.J = AB.W90.a;
        this.K = AB.wv0.Y(new AB.tY0(this, 1));
        new android.os.Handler(android.os.Looper.getMainLooper());
        return;
    }

    public static final Object a(com.community.newroom.MovieBoxApplication p16, AB.me p17, AB.Py p18, boolean p19, AB.GG p20)
    {
        boolean v7_1;
        p16.getClass();
        if (!(p20 instanceof AB.dZ0)) {
            v7_1 = new AB.dZ0(p16, p20);
        } else {
            v7_1 = ((AB.dZ0) p20);
            AB.Bg2 v8_0 = ((AB.dZ0) p20).k;
            if ((v8_0 & -2147483648) == 0) {
            } else {
                ((AB.dZ0) p20).k = (v8_0 - -2147483648);
            }
        }
        AB.SA v0_18;
        boolean v14_1;
        AB.Bg2 v8_5;
        String v11_2;
        AB.me v13_1;
        boolean v7_3;
        AB.B41 v9_3;
        AB.B41 v9_4;
        StringBuilder v1_12 = v7_1.i;
        AB.Bg2 v8_3 = AB.AH.a;
        AB.B41 v9_1 = v7_1.k;
        try {
            if (v9_1 == null) {
                AB.Nu0.d0(v1_12);
                v7_1.d = p16;
                v7_1.e = p17;
                v7_1.f = p18;
                AB.me v13_0 = p16.D;
                v7_1.g = v13_0;
                v7_1.h = p19;
                v7_1.k = 1;
                if (v13_0.h(v7_1, 0) != v8_3) {
                    v11_2 = p18;
                    v9_3 = v13_0;
                    v13_1 = p17;
                    v14_1 = p16;
                    v0_18 = p19;
                    try {
                        v7_1.d = v14_1;
                        v7_1.e = v11_2;
                        v7_1.f = v9_3;
                        v7_1.g = 0;
                        v7_1.h = v0_18;
                        v7_1.k = 2;
                        v13_1.getClass();
                        v1_12 = AB.rf2.n0(AB.JQ.c, new AB.Gd(v13_1, v0_18, 0), v7_1);
                    } catch (AB.SA v0_17) {
                        v8_5 = v9_3;
                        ((AB.B41) v8_5).j(0);
                        throw v0_17;
                    }
                    if (v1_12 != v8_3) {
                        v8_5 = v9_3;
                        v9_4 = v11_2;
                        v7_3 = v14_1;
                        StringBuilder v1_16 = ((AB.Ge) v1_12);
                        if (!(v1_16 instanceof AB.Ee)) {
                            if (!(v1_16 instanceof AB.Fe)) {
                                throw new AB.SA(0);
                            } else {
                                StringBuilder v1_1 = v9_4.a(((AB.Oy) ((AB.Fe) v1_16).a));
                                if (!(v1_1 instanceof AB.Sy)) {
                                    if (!(v1_1 instanceof AB.Uy)) {
                                        if (!(v1_1 instanceof AB.Ty)) {
                                            throw new AB.SA(0);
                                        } else {
                                            AB.SA v0_5 = ((AB.Ty) v1_1).a();
                                            StringBuilder v1_4 = new StringBuilder("Client routing configuration was not persisted: ");
                                            v1_4.append(v0_5);
                                            AB.uw0.I(v1_4.toString(), "message");
                                        }
                                    } else {
                                        AB.SA v0_7 = ((AB.Uy) v1_1).a();
                                        StringBuilder v1_7 = new StringBuilder("Client routing configuration was rejected: ");
                                        v1_7.append(v0_7);
                                        AB.uw0.I(v1_7.toString(), "message");
                                    }
                                } else {
                                    if (v0_18 != null) {
                                        v7_3.getSharedPreferences("client_config_cache_guard", 0).edit().putInt("last_seen_version_code", 50050003).apply();
                                    }
                                    AB.SA v0_13 = ((AB.Sy) v1_1).a();
                                    StringBuilder v2_2 = new StringBuilder("Client routing configuration updated to ");
                                    v2_2.append(v0_13);
                                    AB.uw0.I(v2_2.toString(), "message");
                                }
                            }
                        } else {
                            AB.SA v0_15 = ((AB.Ee) v1_16).a;
                            StringBuilder v1_11 = new StringBuilder("Client routing configuration refresh failed: ");
                            v1_11.append(v0_15);
                            AB.uw0.I(v1_11.toString(), "message");
                        }
                        ((AB.B41) v8_5).j(0);
                        v8_3 = AB.Bg2.a;
                    }
                }
            } else {
                if (v9_1 == 1) {
                    v0_18 = v7_1.h;
                    v9_3 = v7_1.g;
                    v11_2 = ((AB.Py) v7_1.f);
                    v13_1 = ((AB.me) v7_1.e);
                    v14_1 = v7_1.d;
                    AB.Nu0.d0(v1_12);
                } else {
                    if (v9_1 != 2) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v0_18 = v7_1.h;
                        v8_5 = ((AB.z41) v7_1.f);
                        v9_4 = ((AB.Py) v7_1.e);
                        v7_3 = v7_1.d;
                        AB.Nu0.d0(v1_12);
                    }
                }
            }
        } catch (AB.SA v0_17) {
        }
        return v8_3;
    }

    public final void attachBaseContext(android.content.Context p5)
    {
        AB.uw0.I(p5, "base");
        String v0_4 = p5.getSharedPreferences("application_language_preferences", 0);
        AB.uw0.H(v0_4, "getSharedPreferences(...)");
        String v0_2 = AB.Uh.a(v0_4.getString("selected_language_tag", 0));
        java.util.Locale v1_0 = android.content.res.Resources.getSystem().getConfiguration().getLocales().get(0);
        AB.uw0.H(v1_0, "get(...)");
        java.util.Locale.setDefault(AB.Uh.b(v0_2, v1_0));
        super.attachBaseContext(AB.Uh.c(p5, v0_2));
        return;
    }

    public final void b(String p7)
    {
        if (p7 == null) {
            try {
                Throwable v7_2 = AB.PA1.c().b("backup_url_list_release");
            } catch (Throwable v7_10) {
                v7_2 = AB.Nu0.r(v7_10);
            }
            if ((v7_2 instanceof AB.DH1)) {
                v7_2 = "";
            }
            p7 = ((String) v7_2);
        }
        boolean v2_9;
        if (!AB.r22.s0(p7)) {
            v2_9 = p7;
        } else {
            v2_9 = "";
            AB.OQ1 v0_4 = this.e().a.getString("cached_rc_raw", "");
            if (v0_4 != null) {
                v2_9 = v0_4;
            }
        }
        if (!AB.r22.s0(p7)) {
            AB.OQ1 v0_6 = this.e();
            v0_6.getClass();
            v0_6.a.edit().putString("cached_rc_raw", p7).apply();
        }
        p7 = AB.He.a;
        try {
            boolean v2_11 = ((java.util.List) AB.RQ1.a.b(new AB.Mi(AB.p22.a), v2_9));
        } catch (boolean v2_12) {
            v2_11 = AB.Nu0.r(v2_12);
        }
        if ((v2_11 instanceof AB.DH1)) {
            v2_11 = AB.Q90.a;
        }
        Throwable v7_9 = AB.Az.o1(((java.util.Collection) AB.Bz.d0(new String[] {AB.JQ1.b, "https://api.filmdoos.com", "https://api.mbx1232026.com"}))), ((Iterable) ((java.util.List) v2_11)));
        AB.OQ1 v0_12 = new java.util.ArrayList(AB.Cz.E0(v7_9, 10));
        Throwable v7_11 = v7_9.iterator();
        while (v7_11.hasNext()) {
            java.util.Iterator v1_5 = AB.r22.U0(((String) v7_11.next())).toString();
            boolean v2_8 = new char[1];
            v2_8[0] = 47;
            v0_12.add(AB.r22.W0(v1_5, v2_8));
        }
        Throwable v7_13 = new java.util.ArrayList();
        AB.OQ1 v0_13 = v0_12.iterator();
        while (v0_13.hasNext()) {
            java.util.Iterator v1_1 = v0_13.next();
            boolean v2_3 = ((String) v1_1);
            AB.uw0.I(v2_3, "<this>");
            String v3_1 = 0;
            try {
                java.util.LinkedHashSet v4_8 = new AB.Is0();
                v4_8.g(0, v2_3);
                boolean v2_4 = v4_8.c();
            } catch (IllegalArgumentException) {
                v2_4 = 0;
            }
            if (v2_4) {
                v3_1 = v2_4.a;
            }
            if (AB.uw0.A(v3_1, "https")) {
                v7_13.add(v1_1);
            }
        }
        Throwable v7_14 = AB.Az.T0(v7_13);
        AB.OQ1 v0_16 = ((AB.OQ1) this.K.getValue());
        v0_16.getClass();
        java.util.Iterator v1_16 = ((Iterable) v7_14).iterator();
        while (v1_16.hasNext()) {
            boolean v2_1 = ((String) v1_16.next());
            try {
                if (!v0_16.h) {
                    if (!v0_16.f.contains(v2_1)) {
                        if (!(v0_16.g.w(v2_1) instanceof AB.Kx)) {
                            v0_16.f.add(v2_1);
                        }
                    } else {
                    }
                }
            } catch (Throwable v7_1) {
                throw v7_1;
            }
        }
        v7_14.toString();
        return;
    }

    public final AB.z01 c()
    {
        int v0_0 = this.q;
        if (v0_0 == 0) {
            AB.uw0.o0("container");
            throw 0;
        } else {
            return v0_0;
        }
    }

    public final AB.E01 d()
    {
        return ((AB.E01) this.s.getValue());
    }

    public final AB.UQ1 e()
    {
        return ((AB.UQ1) this.I.getValue());
    }

    public final AB.Ay1 f()
    {
        AB.fv v3_0;
        AB.KS v1_0 = this.d();
        android.graphics.drawable.Drawable v2_0 = this.getApplicationContext();
        AB.fv v3_2 = v2_0.getSystemService("activity");
        if (!(v3_2 instanceof android.app.ActivityManager)) {
            v3_0 = 0;
        } else {
            v3_0 = ((android.app.ActivityManager) v3_2);
        }
        android.graphics.drawable.Drawable v4_1 = new android.app.ActivityManager$MemoryInfo();
        if (v3_0 != null) {
            v3_0.getMemoryInfo(v4_1);
        }
        AB.fv v5_1 = new AB.nf(v2_0);
        AB.KS v6_2 = new java.util.ArrayList();
        AB.sH v7_1 = new java.util.ArrayList();
        AB.sH v8_1 = new java.util.ArrayList();
        AB.sH v9_1 = new java.util.ArrayList();
        AB.sH v10_1 = new java.util.ArrayList();
        if (android.os.Build$VERSION.SDK_INT < 28) {
            v10_1.add(new AB.kl0());
        } else {
            v10_1.add(new AB.ut0());
        }
        AB.wd2 v11_5 = new AB.rB;
        v11_5(AB.uw0.q0(v6_2), AB.uw0.q0(v7_1), AB.uw0.q0(v8_1), AB.uw0.q0(v9_1), AB.uw0.q0(v10_1));
        v5_1.g = v11_5;
        v5_1.d = AB.wv0.Y(new AB.wt(v2_0, 4));
        v5_1.c = AB.wv0.Y(new AB.wt(v2_0, 5));
        v5_1.f = AB.bb0.b;
        if (v1_0 != null) {
            v5_1.e = AB.wv0.Y(new AB.C01(v1_0, 4));
        }
        AB.nf v0_1;
        if (v3_0 == null) {
            v0_1 = v5_1;
        } else {
            AB.nf v0_6 = v4_1.totalMem;
            if ((v0_6 <= 0) || (v0_6 >= 4294967296)) {
            } else {
                AB.nf v0_9 = ((AB.KS) v5_1.b);
                AB.KS v1_1 = new AB.KS;
                AB.nf v22 = v5_1;
                v1_1(v0_9.a, v0_9.b, v0_9.c, v0_9.d, v0_9.e, v0_9.f, android.graphics.Bitmap$Config.RGB_565, v0_9.h, v0_9.i, v0_9.j, v0_9.k, v0_9.l, v0_9.m, v0_9.n, v0_9.o);
                v0_1 = v22;
                v0_1.b = v1_1;
            }
        }
        return v0_1.a();
    }

    public final void g(String p3)
    {
        if (p3 == null) {
            try {
                String v3_1 = AB.PA1.c().b("moviebox_original_playback_block_rules_release");
            } catch (String v3_7) {
                v3_1 = AB.Nu0.r(v3_7);
            }
            if ((v3_1 instanceof AB.DH1)) {
                v3_1 = "";
            }
            p3 = ((String) v3_1);
        }
        String v0_1 = this.b;
        if (v0_1.b(p3)) {
            String v3_4 = v0_1.a().size();
            String v0_3 = new StringBuilder("Activated MovieBox original playback media address block rules=");
            v0_3.append(v3_4);
            AB.uw0.I(v0_3.toString(), "message");
            return;
        } else {
            return;
        }
    }

    public final void h(String p6)
    {
        boolean v0_0 = "";
        if (p6 == null) {
            try {
                java.util.Set v6_1 = AB.PA1.c().b("self_host_rejected_status_codes");
            } catch (java.util.Set v6_12) {
                v6_1 = AB.Nu0.r(v6_12);
            }
            if ((v6_1 instanceof AB.DH1)) {
                v6_1 = "";
            }
            p6 = ((String) v6_1);
        }
        if (!AB.r22.s0(p6)) {
            v0_0 = p6;
        } else {
            java.util.Set v1_4 = this.e().a.getString("cached_rejected_status_codes_raw", "");
            if (v1_4 != null) {
                v0_0 = v1_4;
            }
        }
        if (!AB.r22.s0(p6)) {
            java.util.Set v1_6 = this.e();
            v1_6.getClass();
            v1_6.a.edit().putString("cached_rejected_status_codes_raw", p6).apply();
        }
        java.util.Set v1_9 = AB.W90.a;
        if (!AB.r22.s0(v0_0)) {
            java.util.Set v6_7 = ((Iterable) AB.LQ1.a.b(new AB.Mi(AB.Sv0.a), v0_0));
            boolean v0_2 = new java.util.ArrayList();
            java.util.Set v6_8 = v6_7.iterator();
            while (v6_8.hasNext()) {
                Object v2_3 = v6_8.next();
                int v3_4 = ((Number) v2_3).intValue();
                if ((100 <= v3_4) && (v3_4 < 600)) {
                    v0_2.add(v2_3);
                }
            }
            java.util.Set v6_9 = AB.Az.G1(v0_2);
            if (!(v6_9 instanceof AB.DH1)) {
                v1_9 = v6_9;
            }
            v1_9 = ((java.util.Set) v1_9);
        }
        this.J = v1_9;
        java.util.Objects.toString(this.J);
        return;
    }

    public final void onCreate()
    {
        AB.fN v14_0 = this;
        void v62_1 = super.onCreate();
        this.registerActivityLifecycleCallbacks(new AB.oj0(new AB.d5(10), new AB.tY0(this, 11)));
        v62_1.d().h();
        AB.Gj1.a(v62_1);
        android.os.SystemClock.elapsedRealtime();
        AB.IQ1.a.b(this, new AB.Ts2(17), new AB.bq2(v14_0, 7));
        AB.rB1.a(v62_1);
        AB.rf2.P(this.B, 0, 0, new AB.QY0(this, 0), 3);
        AB.rf2.P(this.B, 0, 0, new AB.SY0(this, 0), 3);
        this.F.b();
        AB.WC1.b(v62_1);
        AB.m6.S = new AB.bb0(10);
        AB.Do.T(new AB.bb0(10));
        AB.RY0 v1_47 = new AB.Lv2(new AB.qH(6));
        this.d = v1_47;
        int v2_42 = new AB.vi(this, v1_47, v62_1.d());
        this.c = v2_42;
        AB.rf2.P(v2_42.f, 0, 0, new AB.si(v2_42, 0), 3);
        this.f = new AB.W20(this);
        ((AB.J6) this.G.d).c();
        AB.RY0 v1_66 = v62_1.getApplicationContext();
        int v2_54 = v1_66.getSharedPreferences("movie_box_advertising_identifier", 0);
        int v4_39 = new AB.rY0(new AB.nY0(v2_54, 0), new AB.oY0(v2_54, 0), new AB.nY0(v2_54, 1), new AB.pY0(v1_66, 0, 0));
        AB.rf2.P(this.B, 0, 0, new AB.TY0(v4_39, 0), 3);
        AB.rf2.P(this.B, 0, 0, new AB.UY0(this, 0), 3);
        AB.rf2.P(this.B, 0, 0, new AB.BY0(2, 0), 3);
        AB.z01 v7_1 = AB.x01.a(AB.y01.Companion, this, 0, v4_39.a(), 2);
        int v5_8 = AB.rf2.l(this.B, 0, 0, new AB.cZ0(this, v4_39, 0), 3);
        AB.RY0 v1_4 = v7_1.g;
        int v2_3 = AB.lx0.d;
        AB.uw0.I(v1_4, "deviceId");
        AB.uw0.I(v2_3, "json");
        this.x = new AB.oA1(new AB.Ff(this, 7, v1_4), v2_3, v1_4);
        String v6_7 = v62_1.getApplicationContext().getSharedPreferences("client_routing_configuration_preferences", 0);
        AB.uw0.H(v6_7, "getSharedPreferences(...)");
        AB.RY0 v1_19 = new AB.Py(AB.He.c, new AB.jt1(v6_7, "last_known_good_document:".concat(AB.Az.g1(((Iterable) AB.Bz.d0(new String[] {"prod", "com.community.newroom", "OnStream", "50050003"}))), "|", 0, 0, 0, 62))));
        this.y = v1_19;
        AB.RY0 v1_23 = ((AB.Ly) v1_19.e.get()).a;
        AB.oM v3_16 = new StringBuilder("Using client routing configuration ");
        v3_16.append(v1_23);
        AB.uw0.I(v3_16.toString(), "message");
        v14_0.z = new AB.Yt(v14_0);
        AB.xS v11_3 = new AB.r8;
        AB.P2 v22_0 = v4_39;
        AB.uN v23_1 = v5_8;
        AB.yN v15_21 = v7_1;
        AB.B01 v9_11 = 0;
        v11_3(0, v62_1, com.community.newroom.MovieBoxApplication, "initializeFirebaseApplication", "initializeFirebaseApplication$app_OnStreamRelease()V", 0, 7);
        AB.RY0 v1_29 = new AB.tY0(this, 20);
        int v2_10 = new AB.tY0(this, 22);
        AB.oM v3_20 = new AB.tY0(this, 23);
        int v4_8 = new AB.qH(7);
        AB.rv v10_14 = new AB.Z5();
        v10_14.c = v4_8;
        v10_14.a = new AB.J6(v11_3);
        v10_14.b = new AB.J6(v1_29);
        v10_14.d = new AB.J6(v2_10);
        v10_14.e = new AB.J6(v3_20);
        this.A = v10_14;
        AB.rf2.P(this.B, 0, 0, new AB.DY0(this, 0), 3);
        AB.rf2.P(this.B, v9_11, v9_11, new AB.GY0(this, v9_11), 3);
        String v0_48 = v62_1.getCacheDir();
        AB.uw0.H(v0_48, "getCacheDir(...)");
        AB.RY0 v1_35 = new AB.Pu(AB.Le0.f0(v0_48, "http_cache"));
        String v0_51 = new AB.Ds0(this, v1_35, new AB.vY0(this, 1));
        int v2_16 = v0_51.c;
        if (v2_16 != 0) {
            try {
                v2_16.registerDefaultNetworkCallback(v0_51.e);
                String v0_53 = AB.Bg2.a;
            } catch (String v0_54) {
                v0_53 = AB.Nu0.r(v0_54);
            }
            AB.EH1.a(v0_53);
        }
        int v2_20 = v62_1.e().a.getString("last_winner", 0);
        if (v2_20 == 0) {
            v2_20 = "https://api.filmdoos.com";
        }
        AB.JQ1.b = v2_20;
        AB.JQ1.a(v2_20);
        AB.xS v11_4 = AB.fs.v();
        this.g(0);
        this.h(0);
        this.b(0);
        int v2_21 = AB.y01.a(v15_21, "com.community.newroom", "os.3.0.15.5000.03", 50050003, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 16777208);
        AB.oM v3_25 = AB.lx0.d;
        AB.uw0.I(v3_25, "json");
        int v2_23 = AB.ms2.o(v2_21.c(v3_25));
        AB.oM v3_27 = new AB.xv0(this);
        AB.rf2.P(this.B, 0, 0, new AB.IY0(v3_27, 0), 3);
        int v4_14 = new AB.Ts2(19);
        int v5_17 = new AB.ok(this);
        String v6_17 = new AB.KY0(v3_27, 4);
        AB.z01 v7_14 = new AB.d5(11);
        AB.oM v8_24 = new AB.Gc1();
        v8_24.d(v62_1.d());
        v8_24.a(new AB.gP1(new AB.uY0(0), new AB.BI0(14)));
        v8_24.a(new AB.zY0(this));
        v8_24.a(new AB.AY0(this, v2_23));
        AB.oM v8_27 = new AB.wk;
        v8_27(v4_14, v5_17, v6_17, new AB.us0(v7_14, new AB.Hc1(v8_24), new AB.vY0(this, 0)), new AB.qH(5));
        this.u = v8_27;
        AB.eb1.a(this, v8_27);
        int v2_31 = new AB.Ak(this.B, v8_27, new AB.d5(12), new AB.JY0(1, 0));
        this.registerActivityLifecycleCallbacks(new AB.oj0(new AB.HI0(v2_31)));
        this.v = v2_31;
        int v2_33 = new AB.KQ1(this);
        int v5_22 = new AB.xH0;
        v5_22(1, AB.JQ1.a, AB.JQ1, "isKnownHost", "isKnownHost(Ljava/lang/String;)Z", 0, 4);
        String v0_61 = AB.S8.Y(v1_35, new AB.QQ1(v5_22, new AB.KY0(v3_27, 5), v2_33), new AB.KE(2), new AB.Dk(new AB.BI0(17), v8_27, new AB.KY0(v2_33), new AB.d5(13)), new AB.gP1(new AB.BI0(18), new AB.BI0(19), new AB.BI0(20)), new AB.zY0(), v62_1.d(), v62_1.d().b());
        AB.B01 v9_26 = new AB.xt(this);
        AB.fO v13_19 = new AB.qt(v9_26);
        AB.RY0 v1_36 = v0_61.b();
        int v4_20 = v1_36.c;
        v4_20.add(0, new AB.Dn0());
        v4_20.add(0, new AB.rj1());
        v4_20.add(0, new AB.uO0());
        v1_36.k = 0;
        v1_36.h = 0;
        v1_36.i = 0;
        v1_36.a(new AB.lg0());
        v1_36.a(new AB.NN0(v9_26, v13_19));
        int v4_26 = java.util.concurrent.TimeUnit.SECONDS;
        v1_36.c(40, v4_26);
        AB.qt v45_1 = v13_19;
        v1_36.f(20, v4_26);
        v1_36.b(40, v4_26);
        int v4_28 = new AB.Hc1(v1_36);
        int v5_35 = new AB.Ic1(new AB.qj1(v4_28, v9_26));
        try {
            AB.m6.Q = new AB.TA(5, v5_35);
            AB.z01 v7_17 = new AB.YT1(this, 0);
            AB.oM v8_32 = new AB.xH0;
            v8_32(1, AB.ZT1.a, AB.ZT1, "reportSelection", "reportSelection(Lcom/community/newroom/data/remote/ShortTelevisionPlaybackDataSourceSelection;)V", 0, 6);
            try {
                AB.m6.R = new AB.TA(6, new AB.ET(v5_35, v7_17, v8_32));
                int v4_29 = v4_28.b();
                v4_29.b(0, java.util.concurrent.TimeUnit.SECONDS);
                try {
                    AB.m6.c0 = new AB.Ic1(new AB.Hc1(v4_29));
                    int v4_30 = v62_1.getApplicationContext();
                    AB.uw0.H(v4_30, "getApplicationContext(...)");
                    this.registerActivityLifecycleCallbacks(new AB.Jb1(v4_30, this.B));
                    AB.RY0 v1_46 = AB.rf2.l(this.B, 0, 0, new AB.XY0(this, 0), 3);
                    int v4_34 = AB.rf2.l(this.B, 0, 0, new AB.YY0(v1_46, 0), 3);
                    AB.rv v10_23 = AB.rf2.l(this.B, 0, AB.CH.b, new AB.ZY0(v1_46, this, 0), 1);
                    AB.fO v13_21 = new java.util.concurrent.atomic.AtomicReference();
                    AB.RY0 v1_49 = new AB.xH0;
                    v1_49(1, v23_1, AB.CT, "await", "await(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, 1);
                    AB.fO v35_2 = new AB.r8;
                    v35_2(0, v22_0, AB.rY0, "cachedAdvertisingIdentifier", "cachedAdvertisingIdentifier()Ljava/lang/String;", 0, 8);
                    int v37_2 = new AB.r8;
                    int v5_41 = this.x;
                } catch (String v0_64) {
                }
                if (v5_41 == 0) {
                    AB.uw0.o0("regionContextProvider");
                    throw 0;
                } else {
                    v37_2(0, v5_41, AB.oA1, "currentHeaderValue", "currentHeaderValue()Ljava/lang/String;", 0, 9);
                    int v5_42 = new AB.xH0;
                    v5_42(1, v4_34, AB.CT, "await", "await(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, 2);
                    AB.nl0 v38_2 = new AB.r8;
                    int v4_35 = this.y;
                    if (v4_35 == 0) {
                        AB.uw0.o0("clientRoutingConfigurationManager");
                        throw 0;
                    } else {
                        v38_2(0, v4_35, AB.Py, "currentRoutingSnapshot", "currentRoutingSnapshot()Lcom/community/newroom/domain/model/ClientRoutingSnapshot;", 0, 10);
                        int v4_36 = this.z;
                        if (v4_36 == 0) {
                            AB.uw0.o0("networkRequestAnalyticsReporter");
                            throw 0;
                        } else {
                            AB.r8 v42_1 = new AB.r8;
                            v42_1(0, v13_21, java.util.concurrent.atomic.AtomicReference, "get", "get()Ljava/lang/Object;", 0, 11);
                            String v6_37 = new AB.QQ1(new AB.BI0(13), new AB.KY0(v3_27, 3), v2_33);
                            int v2_43 = v62_1.d();
                            AB.uw0.I(v2_43, "dns");
                            AB.oM v3_37 = new AB.Gc1();
                            v3_37.h = 0;
                            v3_37.i = 0;
                            v3_37.f = 0;
                            AB.z01 v7_26 = java.util.concurrent.TimeUnit.SECONDS;
                            AB.P2 v22_1 = v11_4;
                            v3_37.c(15, v7_26);
                            v3_37.f(15, v7_26);
                            v3_37.g(15, v7_26);
                            v3_37.b(20, v7_26);
                            v3_37.e(java.net.Proxy.NO_PROXY);
                            v3_37.d(v2_43);
                            v3_37.a(v6_37);
                            AB.t01 v12_14 = new AB.me;
                            v12_14(v15_21, v1_49, v0_61, v5_42, v4_36, new AB.tY0(this, 13), new AB.tY0(this, 14), v35_2, new AB.tY0(this, 15), v37_2, v38_2, new AB.NL0(2), AB.He.a, new AB.Hc1(v3_37), v42_1);
                            this.w = new AB.KY0(v12_14);
                            String v0_70 = v62_1.getFilesDir();
                            AB.uw0.H(v0_70, "getFilesDir(...)");
                            AB.z01 v7_31 = AB.Le0.f0(v0_70, "resolver_scripts");
                            try {
                                String v0_73;
                                String v0_72 = v62_1.getAssets().open("resolvers/manifest.json");
                                AB.uw0.H(v0_72, "open(...)");
                                AB.RY0 v1_65 = new java.io.BufferedReader(new java.io.InputStreamReader(v0_72, AB.Zx.a), 8192);
                                try {
                                    v0_73 = AB.xu0.K(v1_65);
                                } catch (String v0_74) {
                                    int v2_49 = v0_74;
                                    try {
                                        throw v2_49;
                                    } catch (String v0_75) {
                                        AB.oM v3_40 = v0_75;
                                        AB.uw0.K(v1_65, v2_49);
                                        throw v3_40;
                                    }
                                }
                                AB.uw0.K(v1_65, 0);
                                if (v0_73 == null) {
                                    v0_73 = "";
                                }
                                int v5_43 = new AB.xH0;
                                AB.xH0 v58 = v5_43;
                                java.io.File v59 = v7_31;
                                int v19_2 = v13_21;
                                v5_43(1, v62_1, com.community.newroom.MovieBoxApplication, "readBundledResolverScript", "readBundledResolverScript-OOv60gE(Ljava/lang/String;)[B", 0, 3);
                                AB.fO v13_23 = new AB.Ce0(v59, v0_73, v58);
                                String v0_77 = new AB.bZ0(1, 0);
                                AB.xS v11_10 = new AB.Um();
                                v11_10.a = v12_14;
                                v11_10.b = v13_23;
                                v11_10.c = v0_77;
                                v11_10.d = AB.xA.J();
                                v11_10.e = new AB.iF1(AB.LS.i);
                                try {
                                    String v0_84;
                                    int v2_55;
                                    String v0_83 = AB.Le0.f0(((java.io.File) v13_23.a), "last_seen_killswitch_version");
                                } catch (String v0_104) {
                                }
                                if (!v0_83.isFile()) {
                                    v0_84 = "";
                                    String v0_89;
                                    AB.z01 v7_33;
                                    if (!AB.r22.s0(v0_84)) {
                                        String v0_91 = AB.y22.f0(v0_84);
                                        if (v0_91 == null) {
                                            v2_55 = 0;
                                            v0_89 = new AB.JE1(0, AB.EE1.c);
                                            AB.oM v8_43;
                                            String v0_109;
                                            if (!v0_89.equals(AB.KE1.a)) {
                                                AB.oM v3_46;
                                                if (!(v0_89 instanceof AB.JE1)) {
                                                    v3_46 = 1;
                                                    if (!(v0_89 instanceof AB.LE1)) {
                                                        if (!(v0_89 instanceof AB.IE1)) {
                                                            throw new AB.SA(0);
                                                        } else {
                                                            String v0_107 = ((AB.IE1) v0_89);
                                                            if (!((AB.iF1) v11_10.e).b(v0_107.a(), v0_107.b())) {
                                                                v8_43 = 1;
                                                                v0_109 = new AB.MS(0, "Resolver kill switch storage is invalid", 1);
                                                                String v0_115;
                                                                v11_10.f = new java.util.concurrent.atomic.AtomicReference(v0_109.a);
                                                                v11_10.g = new java.util.concurrent.atomic.AtomicReference(v0_109.b);
                                                                if (v0_109.b == null) {
                                                                    v0_115 = 0;
                                                                } else {
                                                                    v0_115 = v8_43;
                                                                }
                                                                int v5_2;
                                                                v11_10.h = new java.util.concurrent.atomic.AtomicBoolean(v0_115);
                                                                v11_10.i = new java.util.concurrent.atomic.AtomicReference(((AB.Ce0) v11_10.b).B());
                                                                String v0_118 = v62_1.getApplicationContext();
                                                                AB.uw0.H(v0_118, "getApplicationContext(...)");
                                                                AB.z01 v7_37 = new AB.uN(AB.vN.b.a(v0_118, AB.vN.a[0]), AB.iN.i, AB.jN.i, AB.Qv0.a(AB.lx0.d, new AB.Ic(13)));
                                                                String v0_120 = v62_1.getApplicationContext();
                                                                AB.uw0.H(v0_120, "getApplicationContext(...)");
                                                                String v6_44 = new AB.nl0(AB.TM.b.a(v0_120, AB.TM.a[0]));
                                                                ((AB.Mm2) this.p.getValue()).l(v12_14);
                                                                String v0_125 = AB.m7.f(v62_1);
                                                                AB.oM v3_51 = new AB.am2;
                                                                int v2_0 = v62_1;
                                                                AB.Fy0[] v18_0 = v15_21;
                                                                AB.yN v15_1 = v3_51;
                                                                AB.nl0 v21_0 = v6_44;
                                                                AB.uN v23_0 = v7_37;
                                                                AB.rv v10 = 19;
                                                                int v60_0 = v11_10;
                                                                String v17_0 = v12_14;
                                                                java.util.concurrent.atomic.AtomicReference v61 = v19_2;
                                                                AB.fN v14_1 = v45_1;
                                                                v3_51(v2_0, v11_10, AB.Tu2.j0(v12_14, v0_125, new AB.MT0(3)), AB.Tu2.j0(new AB.hJ(new AB.BI0(v10_23)), v0_125, new AB.MT0(3)), v7_37, v21_0, new AB.aM(v23_1, v12_14, 0), AB.km1.h(this, v12_14, ((AB.Mm2) this.p.getValue()), v9_26), ((AB.Mm2) this.p.getValue()), new AB.BI0(15, this.F), new AB.tY0(this, 16), v17_0);
                                                                v14_1.a(new AB.Sh0(v15_1));
                                                                AB.oM v3_1 = v60_0;
                                                                AB.RY0 v1_3 = new AB.DG1(v2_0.B, v3_1, v15_1);
                                                                new AB.LG1(v2_0, v1_3).a();
                                                                if (!v22_1.g()) {
                                                                    v5_2 = "_production";
                                                                } else {
                                                                    v5_2 = "_dogpay_production";
                                                                }
                                                                AB.z01 v7_4;
                                                                String v6_3 = v17_0;
                                                                int v4_1 = new AB.uP(v6_3, new AB.ga0(v2_0, "email_account_session".concat(v5_2), 0), v2_0.C);
                                                                v61.set(v4_1);
                                                                int v5_7 = AB.Ju2.v(new AB.Ze0(v2_0), v2_0.C);
                                                                if (!v22_1.g()) {
                                                                    v7_4 = "_production";
                                                                } else {
                                                                    v7_4 = "_dogpay_production";
                                                                }
                                                                AB.B01 v9_2 = v18_0;
                                                                AB.xS v11_1 = new AB.xS;
                                                                v11_1(v6_3, v4_1, v4_1, new AB.ga0(v2_0, "membership_state_v1".concat(v7_4), 1), AB.Qz.r(new StringBuilder(), v22_1.b, "/dogpay-production"), AB.hI.H(), v2_0.C, new AB.tY0(v2_0, 17), v5_7, v9_2.g);
                                                                String v0_11 = new AB.Z5;
                                                                AB.z01 v7_9 = v62_1.getContentResolver();
                                                                AB.uw0.H(v7_9, "getContentResolver(...)");
                                                                v0_11(v6_3, v7_9, v9_2, v4_1, v11_1);
                                                                v2_0.e = v0_11;
                                                                AB.z01 v7_10 = new AB.z01;
                                                                AB.B01 v9_4 = new AB.B01(v6_3);
                                                                String v0_12 = v62_1.getFilesDir();
                                                                AB.uw0.H(v0_12, "getFilesDir(...)");
                                                                AB.t01 v12_5 = AB.Le0.f0(v0_12, "movie_catalog_cache");
                                                                try {
                                                                    String v0_16;
                                                                    String v0_14 = v62_1.getAssets().open("appTab.json");
                                                                    AB.uw0.H(v0_14, "open(...)");
                                                                    AB.fN v14_6 = new java.io.BufferedReader(new java.io.InputStreamReader(v0_14, AB.Zx.a), 8192);
                                                                    try {
                                                                        v0_16 = AB.xu0.K(v14_6);
                                                                        AB.oM v8_4 = 0;
                                                                    } catch (String v0_17) {
                                                                        v8_4 = 0;
                                                                        AB.yN v15_4 = v0_17;
                                                                        try {
                                                                            throw v15_4;
                                                                        } catch (String v0_18) {
                                                                            AB.B01 v16_0 = v0_18;
                                                                            AB.uw0.K(v14_6, v15_4);
                                                                            throw v16_0;
                                                                        }
                                                                    } catch (String v0_15) {
                                                                        v0_16 = AB.Nu0.r(v0_15);
                                                                        AB.EH1.a(v0_16);
                                                                        if ((v0_16 instanceof AB.DH1)) {
                                                                            v0_16 = v8_4;
                                                                        }
                                                                        String v0_19 = ((String) v0_16);
                                                                        AB.fO v13_3 = AB.Qv0.a(AB.lx0.d, new AB.Ic(17));
                                                                        AB.rv v10_5 = new AB.Z5();
                                                                        v10_5.c = v12_5;
                                                                        v10_5.a = v13_3;
                                                                        v10_5.b = v0_19;
                                                                        v10_5.d = AB.xA.J();
                                                                        v10_5.e = AB.wv0.Y(new AB.ee0(0, v10_5));
                                                                        AB.t01 v12_7 = v2_0.y;
                                                                        if (v12_7 == null) {
                                                                            AB.oM v3_6 = v8_4;
                                                                            AB.uw0.o0("clientRoutingConfigurationManager");
                                                                            throw v3_6;
                                                                        } else {
                                                                            String v0_26 = new AB.KY0(1, v12_7);
                                                                            if (v12_7 == null) {
                                                                                AB.oM v3_7 = v8_4;
                                                                                AB.uw0.o0("clientRoutingConfigurationManager");
                                                                                throw v3_7;
                                                                            } else {
                                                                                AB.t01 v12_8 = new AB.t01;
                                                                                AB.B01 v16_1 = v9_4;
                                                                                v12_8(v6_3, v10_5, v1_3, v0_26, new AB.KY0(2, v12_7), new AB.tY0(v2_0, 18), new AB.LY0(v2_0, v8_4), new AB.ZK(8, v3_1));
                                                                                String v0_29 = new AB.DL(AB.EL.b.a(v2_0, AB.EL.a[0]));
                                                                                AB.oM v8_11 = new AB.oM(AB.pM.b.a(v2_0, AB.pM.a[0]));
                                                                                AB.B01 v9_10 = new AB.B01(v6_3);
                                                                                AB.fO v13_8 = new java.io.File(v62_1.getFilesDir(), "novelhub_library");
                                                                                AB.fN v14_16 = AB.Qv0.a(AB.lx0.d, new AB.Ic(18));
                                                                                AB.yN v15_11 = new AB.je0;
                                                                                v15_11(2, AB.rv.f, AB.ke0, "replaceFileUsingOperatingSystem", "replaceFileUsingOperatingSystem(Ljava/io/File;Ljava/io/File;)V", 0, 0);
                                                                                AB.rv v10_10 = new AB.rv();
                                                                                v10_10.a = v13_8;
                                                                                v10_10.b = v14_16;
                                                                                v10_10.c = v15_11;
                                                                                v10_10.d = AB.xA.J();
                                                                                AB.fO v13_11 = new AB.fO(AB.gO.b.a(v2_0, AB.gO.a[0]));
                                                                                String v17_2 = v1_3;
                                                                                AB.fN v14_21 = new AB.fN(AB.gN.b.a(v2_0, AB.gN.a[0]));
                                                                                AB.RY0 v1_8 = v2_0.C;
                                                                                AB.uw0.I(v1_8, "coroutineScope");
                                                                                AB.me v20_1 = v6_3;
                                                                                int v60_1 = v3_1;
                                                                                v7_10(v4_1, v5_7, v11_1, v16_1, v12_8, v0_29, v8_11, v9_10, v10_10, v13_11, v14_21, v60_1, v21_0, v23_0, new AB.yN(AB.zN.b.a(v2_0, AB.zN.a[0]), v1_8));
                                                                                v2_0.q = v7_10;
                                                                                AB.rf2.P(v2_0.C, 0, 0, new AB.MY0(v2_0, 0), 3);
                                                                                v2_0.registerActivityLifecycleCallbacks(new AB.oj0(new AB.tY0(v2_0, 19)));
                                                                                String v6_9 = v20_1;
                                                                                AB.rf2.P(v2_0.B, 0, 0, new AB.OY0(v6_9, 0), 3);
                                                                                v2_0.E = new AB.L7(v2_0, v6_9, 0, 19);
                                                                                AB.rf2.P(v2_0.B, 0, 0, new AB.PY0(v2_0, v6_9, 0), 3);
                                                                                AB.rf2.P(v2_0.B, 0, 0, new AB.RY0(v17_2, v60_1, 0), 3);
                                                                                return;
                                                                            }
                                                                        }
                                                                    }
                                                                    AB.uw0.K(v14_6, 0);
                                                                } catch (String v0_15) {
                                                                    v8_4 = 0;
                                                                }
                                                            } else {
                                                                v0_109 = new AB.MS(v0_107.a(), 0, 2);
                                                                v8_43 = 1;
                                                            }
                                                        }
                                                    } else {
                                                        v0_109 = new AB.MS(v2_55, "Resolver kill switch storage is unavailable", 1);
                                                    }
                                                } else {
                                                    v3_46 = 1;
                                                    v0_109 = new AB.MS(v2_55, "Resolver kill switch storage is corrupt", 1);
                                                }
                                                v8_43 = v3_46;
                                            } else {
                                                v0_109 = new AB.MS(v2_55, v2_55, 3);
                                                v8_43 = 1;
                                            }
                                        } else {
                                            v7_33 = v0_91.longValue();
                                        }
                                    } else {
                                        v7_33 = 0;
                                    }
                                    String v0_95 = AB.Le0.f0(((java.io.File) v13_23.a), "killswitch.json");
                                    if (v0_95.isFile()) {
                                        String v0_97 = ((String) ((AB.wk0) v13_23.e).a(v0_95));
                                        AB.RY0 v1_88 = ((AB.HE1) ((AB.lx0) v13_23.c).b(AB.HE1.Companion.serializer(), v0_97));
                                        v0_89 = new AB.IE1(v0_97, v1_88, Math.max(v7_33, v1_88.b));
                                        v2_55 = 0;
                                    } else {
                                        if (v7_33 <= 0) {
                                            v0_89 = AB.KE1.a;
                                        } else {
                                            v0_89 = new AB.JE1(Long.valueOf(v7_33), AB.EE1.a);
                                        }
                                    }
                                } else {
                                    v0_84 = AB.r22.U0(((String) ((AB.wk0) v13_23.e).a(v0_83))).toString();
                                }
                            } catch (Exception) {
                                v0_73 = 0;
                            }
                        }
                    }
                }
            } catch (String v0_63) {
            }
        } catch (String v0_62) {
        }
    }
}
