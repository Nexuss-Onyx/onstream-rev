// class: Lcom/community/newroom/bridge/PlaybackHandoffService;
// dex: classes2.dex
// decompiled with androguard 4.1.4 DecompilerDAD

package com.community.newroom.bridge;
public final class PlaybackHandoffService extends android.app.Service {
    public static final synthetic int j;
    public final AB.CG a;
    public final AB.G42 b;
    public final AB.G42 c;
    public final java.util.concurrent.ConcurrentHashMap d;
    public final java.util.concurrent.ConcurrentHashMap e;
    public final java.util.concurrent.ConcurrentHashMap f;
    public final java.util.concurrent.ConcurrentHashMap g;
    public final AB.hj1 h;
    public final java.util.concurrent.ConcurrentHashMap i;

    public PlaybackHandoffService()
    {
        this.a = AB.rf2.b(AB.KJ0.S(AB.wv0.j(), AB.JQ.c));
        this.b = AB.wv0.Y(new AB.bj1(this, 0));
        this.c = AB.wv0.Y(new AB.bj1(this, 1));
        this.d = new java.util.concurrent.ConcurrentHashMap();
        this.e = new java.util.concurrent.ConcurrentHashMap();
        this.f = new java.util.concurrent.ConcurrentHashMap();
        this.g = new java.util.concurrent.ConcurrentHashMap();
        this.h = new AB.hj1(this);
        this.i = new java.util.concurrent.ConcurrentHashMap();
        return;
    }

    public static final AB.Wi1 a(com.community.newroom.bridge.PlaybackHandoffService p15, AB.nj1 p16, String p17, AB.tj1 p18, boolean p19, java.util.List p20)
    {
        p15.getClass();
        AB.Wi1 v4_1 = new AB.Wi1();
        boolean v5_4 = p16.a;
        v4_1.a = v5_4;
        v4_1.b = p17;
        Object v0_0 = p18.a;
        if (AB.r22.s0(v0_0)) {
            v0_0 = p16.c;
        }
        java.util.ArrayList v8_11;
        v4_1.c = v0_0;
        int v6_1 = p18.b;
        v4_1.d = v6_1;
        int v7 = p18.c;
        v4_1.e = v7;
        v4_1.f = p16.g;
        Object v0_12 = p18.d;
        v4_1.g = com.community.newroom.bridge.PlaybackHandoffService.l(v0_12);
        if (p16.l) {
            v8_11 = 1;
        } else {
            java.util.ArrayList v8_9 = ((Iterable) v0_12);
            if ((!(v8_9 instanceof java.util.Collection)) || (!((java.util.Collection) v8_9).isEmpty())) {
                java.util.ArrayList v8_10 = v8_9.iterator();
                while (v8_10.hasNext()) {
                    if (((AB.Jk1) v8_10.next()).l) {
                    }
                }
            }
            v8_11 = 0;
        }
        v4_1.k = v8_11;
        java.util.ArrayList v8_13 = ((java.util.Collection) p16.m);
        AB.Sa0 v11 = 0;
        if (v8_13.isEmpty()) {
            java.util.ArrayList v8_15 = ((Iterable) v0_12);
            java.util.Iterator v10_11 = new java.util.ArrayList();
            java.util.ArrayList v8_16 = v8_15.iterator();
            while (v8_16.hasNext()) {
                android.net.Uri v12_7 = com.community.newroom.bridge.PlaybackHandoffService.k(((AB.Jk1) v8_16.next()));
                Object v13_10 = Integer.valueOf(v12_7);
                if (v12_7 <= null) {
                    v13_10 = 0;
                }
                if (v13_10 != null) {
                    v10_11.add(v13_10);
                }
            }
            v8_13 = AB.Az.T0(v10_11);
        }
        v4_1.l = AB.Az.B1(((java.util.Collection) v8_13));
        v4_1.m = p16.n;
        java.util.ArrayList v8_20 = AB.zv0.g0();
        if (v8_20 != null) {
            java.util.Iterator v10_12 = ((Iterable) v0_12).iterator();
            while (v10_12.hasNext()) {
                try {
                    Object v0_19 = android.net.Uri.parse(((AB.Jk1) v10_12.next()).b);
                } catch (Object v0_20) {
                    v0_19 = AB.Nu0.r(v0_20);
                }
                if ((v0_19 instanceof AB.DH1)) {
                    v0_19 = 0;
                }
                android.net.Uri v12_11 = ((android.net.Uri) v0_19);
                if ((v12_11 != null) && (AB.uw0.A(v12_11.getScheme(), "content"))) {
                    try {
                        p15.grantUriPermission(v8_20, v12_11, 1);
                    } catch (Object v0_2) {
                        AB.Nu0.r(v0_2);
                    }
                    Object v0_3 = p15.i;
                    Object v13_2 = v0_3.get(v5_4);
                    if (v13_2 == null) {
                        v13_2 = java.util.Collections.synchronizedSet(new java.util.HashSet());
                        Object v0_4 = v0_3.putIfAbsent(v5_4, v13_2);
                        if (v0_4 != null) {
                            v13_2 = v0_4;
                        }
                    }
                    ((java.util.Set) v13_2).add(v12_11);
                }
            }
        }
        Object v0_7 = ((java.util.List) AB.rf2.W(AB.JQ.c, new AB.ij1(p15, p16, p18, 0)));
        p15.g.put(AB.zv0.k0(v6_1, v7, v5_4), v0_7);
        AB.Q32 v3_2 = new java.util.HashSet();
        java.util.ArrayList v8_4 = new java.util.ArrayList();
        Object v0_8 = ((Iterable) v0_7);
        java.util.Iterator v10_0 = v0_8.iterator();
        while (v10_0.hasNext()) {
            android.net.Uri v12_2 = ((AB.Q32) v10_0.next());
            if (v3_2.add(v12_2.a)) {
                Object v13_9 = new AB.A32();
                v13_9.a = v12_2.a;
                v13_9.b = v12_2.b;
                v13_9.c = v12_2.c;
                v13_9.d = v12_2.e;
                v13_9.e = AB.y22.a0(v12_2.d, "file:", 1);
                v8_4.add(v13_9);
            }
        }
        v4_1.h = v8_4;
        String v1_3 = ((String) p15.f.get(AB.zv0.k0(v6_1, v7, v5_4)));
        if (v1_3 == null) {
            String v1_4 = p16.k;
            if (v1_4 != null) {
                Object v0_9 = v0_8.iterator();
                while (v0_9.hasNext()) {
                    AB.Q32 v3_5 = v0_9.next();
                    if (AB.y22.T(((AB.Q32) v3_5).b, v1_4)) {
                    }
                    AB.Q32 v3_6 = ((AB.Q32) v3_5);
                    if (v3_6 != null) {
                        v1_3 = v3_6.a;
                        v4_1.i = v1_3;
                        if ((p19) && (p16.f)) {
                            v11 = com.community.newroom.bridge.PlaybackHandoffService.h(p16, p20);
                        }
                        v4_1.j = v11;
                        return v4_1;
                    }
                }
                v3_5 = 0;
            }
            v1_3 = 0;
        }
    }

    public static final java.util.List b(com.community.newroom.bridge.PlaybackHandoffService p21, AB.nj1 p22)
    {
        p21.getClass();
        java.util.List v1_2 = p22.i;
        if (((java.util.Collection) v1_2).isEmpty()) {
            if (p22.f) {
                java.util.concurrent.ConcurrentHashMap v3_0 = 0;
                v1_2 = ((java.util.List) AB.rf2.W(AB.JQ.c, new AB.jj1(p21, p22, 0)));
                if (!((java.util.Collection) v1_2).isEmpty()) {
                    if ((32511 & 1) != 0) {
                        v3_0 = p22.a;
                    }
                    java.util.List v14;
                    String v5 = v3_0;
                    if ((32511 & 256) == 0) {
                        v14 = v1_2;
                    } else {
                        v14 = p22.i;
                    }
                    AB.uw0.I(v5, "requestId");
                    java.util.concurrent.ConcurrentHashMap v3_1 = p22.b;
                    String v6 = v3_1;
                    AB.uw0.I(v3_1, "subjectId");
                    java.util.concurrent.ConcurrentHashMap v3_2 = p22.c;
                    String v7 = v3_2;
                    AB.uw0.I(v3_2, "title");
                    java.util.concurrent.ConcurrentHashMap v3_3 = p22.h;
                    String v13 = v3_3;
                    AB.uw0.I(v3_3, "provider");
                    AB.uw0.I(v14, "episodes");
                    java.util.concurrent.ConcurrentHashMap v3_4 = p22.m;
                    java.util.List v18 = v3_4;
                    AB.uw0.I(v3_4, "qualityHeights");
                    AB.nj1 v2_16 = new AB.nj1;
                    v2_16(v5, v6, v7, p22.d, p22.e, p22.f, p22.g, v13, v14, p22.j, p22.k, p22.l, v18, p22.n, p22.o);
                    String v0_2 = v2_16.a;
                    if (!AB.r22.s0(v0_2)) {
                        AB.oj1.a.put(v0_2, v2_16);
                    }
                }
            } else {
                v1_2 = AB.Q90.a;
            }
        }
        return v1_2;
    }

    public static final Comparable c(com.community.newroom.bridge.PlaybackHandoffService p11, AB.nj1 p12, AB.Q32 p13, AB.dj1 p14, AB.GG p15)
    {
        String v0_1;
        p11.getClass();
        if (!(p15 instanceof AB.kj1)) {
            v0_1 = new AB.kj1(p11, p15);
        } else {
            v0_1 = ((AB.kj1) p15);
            android.net.Uri v1_2 = ((AB.kj1) p15).i;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((AB.kj1) p15).i = (v1_2 - -2147483648);
            }
        }
        java.util.concurrent.ConcurrentHashMap v15_3 = v0_1.g;
        android.net.Uri v1_1 = AB.AH.a;
        StringBuilder v2_0 = v0_1.i;
        if (v2_0 == null) {
            AB.Nu0.d0(v15_3);
            java.util.concurrent.ConcurrentHashMap v15_4 = p13.g;
            if (v15_4 == null) {
                v15_4 = AB.R90.a;
            }
            AB.R90 v9 = v15_4;
            AB.tc1 v8_1 = ((AB.tc1) p11.c.getValue());
            String v5 = p12.b;
            v0_1.d = p11;
            v0_1.e = p12;
            v0_1.f = p14;
            v0_1.i = 1;
            v8_1.getClass();
            StringBuilder v2_1 = new AB.sc1;
            v2_1(v5, p13, 0, v8_1, v9, 0);
            v15_3 = AB.rf2.n0(AB.JQ.c, v2_1, v0_1);
            if (v15_3 != v1_1) {
                java.util.concurrent.ConcurrentHashMap v15_9;
                java.util.concurrent.ConcurrentHashMap v15_8 = ((AB.pc1) v15_3);
                v1_1 = 0;
                if (!(v15_8 instanceof AB.oc1)) {
                    v15_9 = 0;
                } else {
                    v15_9 = ((AB.oc1) v15_8);
                }
                if (v15_9 != null) {
                    android.net.Uri v13_6 = v15_9.a.d;
                    AB.uw0.I(v13_6, "url");
                    android.net.Uri v13_7;
                    java.util.concurrent.ConcurrentHashMap v15_12 = new java.net.URI(v13_6);
                    if (!AB.y22.T(v15_12.getScheme(), "file")) {
                        if (v15_12.getScheme() != null) {
                            v13_7 = 0;
                            if ((v13_7 instanceof AB.DH1)) {
                                v13_7 = 0;
                            }
                            android.net.Uri v13_10 = ((java.io.File) v13_7);
                            if (v13_10 != null) {
                                try {
                                    java.util.concurrent.ConcurrentHashMap v15_17 = p11.getApplicationContext();
                                    String v0_7 = p11.getPackageName();
                                    StringBuilder v2_5 = new StringBuilder();
                                    v2_5.append(v0_7);
                                    v2_5.append(".subtitlefileprovider");
                                    android.net.Uri v13_1 = androidx.core.content.FileProvider.getUriForFile(v15_17, v2_5.toString(), v13_10);
                                } catch (android.net.Uri v13_2) {
                                    v13_1 = AB.Nu0.r(v13_2);
                                }
                                if ((v13_1 instanceof AB.DH1)) {
                                    v13_1 = 0;
                                }
                                android.net.Uri v13_3 = ((android.net.Uri) v13_1);
                                if (v13_3 != null) {
                                    if (((AB.nj1) AB.oj1.a.get(p12.a)) != null) {
                                        p11.getClass();
                                        v1_1 = AB.zv0.g0();
                                    }
                                    if (v1_1 != null) {
                                        p11.grantUriPermission(v1_1, v13_3, 1);
                                    }
                                    p14.d.add(v13_3);
                                    v1_1 = v13_3;
                                }
                            }
                        } else {
                            v13_7 = new java.io.File(v13_6);
                        }
                    } else {
                        v13_7 = new java.io.File(v15_12);
                    }
                }
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                p14 = v0_1.f;
                p12 = v0_1.e;
                p11 = v0_1.d;
                AB.Nu0.d0(v15_3);
            }
        }
        return v1_1;
    }

    public static final void d(com.community.newroom.bridge.PlaybackHandoffService p1, AB.dj1 p2, String p3, String p4, String p5, android.net.Uri p6)
    {
        p1.getClass();
        AB.Bg2 v1_1 = p2.b;
        int v2_2 = p6.toString();
        android.os.Parcel v6_1 = android.os.Parcel.obtain();
        v6_1.writeInterfaceToken("com.moviebox.bridge.IPlaybackClient");
        v6_1.writeString(p3);
        v6_1.writeString(p4);
        v6_1.writeString(p5);
        v6_1.writeString(v2_2);
        v1_1.a.transact(2, v6_1, 0, 1);
        v6_1.recycle();
        AB.Bg2 v1_4 = AB.Bg2.a;
        AB.EH1.a(v1_4);
        return;
    }

    public static final AB.nj1 e(com.community.newroom.bridge.PlaybackHandoffService p1, String p2)
    {
        android.os.RemoteException v1_2;
        p1.getClass();
        if (p2 == null) {
            v1_2 = 0;
        } else {
            v1_2 = ((AB.nj1) AB.oj1.a.get(p2));
        }
        if (v1_2 == null) {
            throw new android.os.RemoteException(AB.Qz.B("No active handoff session for requestId=", p2));
        } else {
            return v1_2;
        }
    }

    public static final AB.tj1 f(com.community.newroom.bridge.PlaybackHandoffService p9, AB.nj1 p10, int p11, int p12)
    {
        AB.tj1 v9_2;
        p9.getClass();
        StringBuilder v0_0 = p10.j;
        if ((v0_0 == null) || ((p11 != p10.d) || (p12 != p10.e))) {
            int v7_1 = new AB.lj1;
            v7_1(p9, p10, p11, p12, 0);
            v9_2 = ((AB.tj1) AB.rf2.W(AB.JQ.c, v7_1));
            if ((v9_2 == null) || (v9_2.d.isEmpty())) {
                StringBuilder v0_4 = new StringBuilder("Transient resolve failure for ");
                v0_4.append(p10.b);
                v0_4.append(" s");
                v0_4.append(p11);
                v0_4.append(" e");
                v0_4.append(p12);
                throw new android.os.RemoteException(v0_4.toString());
            }
        } else {
            v9_2 = new AB.tj1;
            v9_2(p10.c, p11, p12, AB.Bz.c0(v0_0), 0, 48);
        }
        return v9_2;
    }

    public static final Object g(com.community.newroom.bridge.PlaybackHandoffService p5, AB.nj1 p6, AB.tj1 p7, AB.GG p8)
    {
        AB.mj1 v0_1;
        p5.getClass();
        if (!(p8 instanceof AB.mj1)) {
            v0_1 = new AB.mj1(p5, p8);
        } else {
            v0_1 = ((AB.mj1) p8);
            AB.t01 v1_2 = ((AB.mj1) p8).f;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((AB.mj1) p8).f = (v1_2 - -2147483648);
            }
        }
        AB.Ee v8_1 = v0_1.d;
        AB.t01 v1_1 = AB.AH.a;
        java.util.ArrayList v2_0 = v0_1.f;
        if (v2_0 == null) {
            AB.Nu0.d0(v8_1);
            AB.Ee v8_3 = ((Iterable) p7.d);
            java.util.ArrayList v2_2 = new java.util.ArrayList();
            AB.Ee v8_4 = v8_3.iterator();
            while (v8_4.hasNext()) {
                AB.Gz.I0(v2_2, ((Iterable) ((AB.Jk1) v8_4.next()).h));
            }
            if (v2_2.isEmpty()) {
                AB.SA v5_1 = p5.j();
                String v6_1 = p6.b;
                v0_1.f = 1;
                v8_1 = ((AB.t01) v5_1).K(p7.b, p7.c, v0_1, v6_1);
                if (v8_1 != v1_1) {
                    AB.SA v5_11;
                    AB.Ee v8_7 = ((AB.Ge) v8_1);
                    if (!(v8_7 instanceof AB.Fe)) {
                        if (!(v8_7 instanceof AB.Ee)) {
                            throw new AB.SA();
                        } else {
                            AB.SA v5_9 = ((AB.Ee) v8_7).a;
                            String v6_4 = new StringBuilder("loadSubjectPlaybackCaptions failed: ");
                            v6_4.append(v5_9);
                            AB.uw0.I(v6_4.toString(), "message");
                            v5_11 = AB.Q90.a;
                        }
                    } else {
                        v5_11 = ((java.util.List) ((AB.Fe) v8_7).a);
                    }
                    v1_1 = v5_11;
                }
            } else {
                v1_1 = v2_2;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                AB.Nu0.d0(v8_1);
            }
        }
        return v1_1;
    }

    public static AB.Sa0 h(AB.nj1 p9, java.util.List p10)
    {
        AB.Sa0 v0_1 = new AB.Sa0();
        v0_1.a = p9.b;
        int v2_0 = new java.util.ArrayList(AB.Cz.E0(((Iterable) p10), 10));
        int v1_0 = ((Iterable) p10).iterator();
        while (v1_0.hasNext()) {
            int v5_5;
            int v3_6 = ((AB.Pa0) v1_0.next());
            int v4_3 = new AB.Ta0();
            int v6 = v3_6.b;
            v4_3.a = AB.zv0.H(v3_6.a, v6);
            v4_3.b = v3_6.a;
            v4_3.c = v6;
            v4_3.d = v3_6.c;
            int v3_7 = v3_6.e;
            if (v3_7 == 0) {
                v5_5 = 0;
            } else {
                v5_5 = v3_7.longValue();
            }
            v4_3.e = (v5_5 * 1000);
            v2_0.add(v4_3);
        }
        v0_1.c = AB.Az.D1(v2_0);
        java.util.Iterator v10_1 = p10.iterator();
        int v1_3 = 0;
        int v2_1 = 0;
        while (v10_1.hasNext()) {
            int v3_3 = ((AB.Pa0) v10_1.next());
            if ((v3_3.a != p9.d) || (v3_3.b != p9.e)) {
                v2_1++;
            }
            if (v2_1 >= 0) {
                v1_3 = v2_1;
            }
            v0_1.b = v1_3;
            return v0_1;
        }
        v2_1 = -1;
    }

    public static int k(AB.Jk1 p6)
    {
        Integer v6_1 = p6.d;
        String v0_2 = new StringBuilder();
        int v1 = v6_1.length();
        int v2 = 0;
        int v3 = 0;
        while (v3 < v1) {
            char v4 = v6_1.charAt(v3);
            if (Character.isDigit(v4)) {
                v0_2.append(v4);
            }
            v3++;
        }
        Integer v6_3 = v0_2.toString();
        AB.uw0.H(v6_3, "toString(...)");
        Integer v6_2 = AB.y22.d0(v6_3);
        if (v6_2 != null) {
            v2 = v6_2.intValue();
        }
        return v2;
    }

    public static java.util.ArrayList l(java.util.List p6)
    {
        if (!p6.isEmpty()) {
            java.util.ArrayList v0_2 = new java.util.ArrayList();
            int v2_8 = ((Iterable) p6).iterator();
            while (v2_8.hasNext()) {
                AB.g22 v3_1 = v2_8.next();
                if (((AB.Jk1) v3_1).k) {
                }
                AB.g22 v3_2 = ((AB.Jk1) v3_1);
                if (v3_2 == null) {
                    v3_2 = ((AB.Jk1) AB.Az.Y0(p6));
                }
                java.util.Iterator v6_3 = new AB.g22();
                v6_3.a = v3_2.b;
                v6_3.b = new java.util.HashMap(v3_2.p);
                v6_3.c = 0;
                v6_3.d = v3_2.g;
                v0_2.add(v6_3);
                java.util.Iterator v6_5 = new java.util.ArrayList();
                String v1_0 = ((Iterable) p6).iterator();
                while (v1_0.hasNext()) {
                    int v2_7 = v1_0.next();
                    if (((AB.Jk1) v2_7) != v3_2) {
                        v6_5.add(v2_7);
                    }
                }
                java.util.Iterator v6_6 = v6_5.iterator();
                while (v6_6.hasNext()) {
                    String v1_4 = ((AB.Jk1) v6_6.next());
                    int v2_6 = com.community.newroom.bridge.PlaybackHandoffService.k(v1_4);
                    AB.g22 v3_5 = new AB.g22();
                    v3_5.a = v1_4.b;
                    v3_5.b = new java.util.HashMap(v1_4.p);
                    v3_5.c = v2_6;
                    v3_5.d = v1_4.g;
                    v0_2.add(v3_5);
                }
                return v0_2;
            }
            v3_1 = 0;
        } else {
            return new java.util.ArrayList();
        }
    }

    public final void i(String p8)
    {
        if (p8 != null) {
            java.util.concurrent.ConcurrentHashMap v0_4 = ((AB.dj1) this.d.remove(p8));
            if (v0_4 != null) {
                try {
                    v0_4.b.asBinder().unlinkToDeath(v0_4.c, 0);
                } catch (java.util.Iterator v2_0) {
                    AB.Nu0.r(v2_0);
                }
                java.util.Iterator v2_4 = v0_4.d;
                java.util.ArrayList v3_1 = v2_4.iterator();
                while (v3_1.hasNext()) {
                    try {
                        this.revokeUriPermission(((android.net.Uri) v3_1.next()), 1);
                    } catch (Object v4_6) {
                        AB.Nu0.r(v4_6);
                    }
                }
                v2_4.clear();
                java.util.Iterator v8_2 = ((java.util.Set) this.i.remove(p8));
                if (v8_2 != null) {
                    java.util.Iterator v8_4 = ((Iterable) v8_2).iterator();
                    while (v8_4.hasNext()) {
                        try {
                            this.revokeUriPermission(((android.net.Uri) v8_4.next()), 1);
                        } catch (java.util.Iterator v2_3) {
                            AB.Nu0.r(v2_3);
                        }
                    }
                }
                java.util.Iterator v8_6 = v0_4.a.concat("\n");
                java.util.concurrent.ConcurrentHashMap v0_3 = this.e;
                java.util.Iterator v2_7 = v0_3.keySet();
                AB.uw0.H(v2_7, "<get-keys>(...)");
                java.util.Iterator v2_8 = ((Iterable) v2_7);
                Object v4_9 = new java.util.ArrayList();
                java.util.Iterator v2_9 = v2_8.iterator();
                while (v2_9.hasNext()) {
                    boolean v5_1 = v2_9.next();
                    boolean v6_4 = ((String) v5_1);
                    AB.uw0.F(v6_4);
                    if (AB.y22.a0(v6_4, v8_6, 0)) {
                        v4_9.add(v5_1);
                    }
                }
                java.util.Iterator v2_10 = v4_9.iterator();
                while (v2_10.hasNext()) {
                    v0_3.remove(((String) v2_10.next()));
                }
                java.util.concurrent.ConcurrentHashMap v0_5 = this.f;
                java.util.Iterator v2_11 = v0_5.keySet();
                AB.uw0.H(v2_11, "<get-keys>(...)");
                java.util.Iterator v2_12 = ((Iterable) v2_11);
                Object v4_12 = new java.util.ArrayList();
                java.util.Iterator v2_13 = v2_12.iterator();
                while (v2_13.hasNext()) {
                    boolean v5_0 = v2_13.next();
                    boolean v6_1 = ((String) v5_0);
                    AB.uw0.F(v6_1);
                    if (AB.y22.a0(v6_1, v8_6, 0)) {
                        v4_12.add(v5_0);
                    }
                }
                java.util.Iterator v2_14 = v4_12.iterator();
                while (v2_14.hasNext()) {
                    v0_5.remove(((String) v2_14.next()));
                }
                java.util.concurrent.ConcurrentHashMap v0_6 = this.g;
                java.util.Iterator v2_16 = v0_6.keySet();
                AB.uw0.H(v2_16, "<get-keys>(...)");
                java.util.Iterator v2_17 = ((Iterable) v2_16);
                java.util.ArrayList v3_4 = new java.util.ArrayList();
                java.util.Iterator v2_18 = v2_17.iterator();
                while (v2_18.hasNext()) {
                    Object v4_15 = v2_18.next();
                    boolean v5_6 = ((String) v4_15);
                    AB.uw0.F(v5_6);
                    if (AB.y22.a0(v5_6, v8_6, 0)) {
                        v3_4.add(v4_15);
                    }
                }
                java.util.Iterator v8_7 = v3_4.iterator();
                while (v8_7.hasNext()) {
                    v0_6.remove(((String) v8_7.next()));
                }
            }
        }
        return;
    }

    public final AB.G11 j()
    {
        AB.t01 v0_0 = this.getApplicationContext();
        AB.uw0.G(v0_0, "null cannot be cast to non-null type com.community.newroom.MovieBoxApplication");
        return ((com.community.newroom.MovieBoxApplication) v0_0).c().e;
    }

    public final android.os.IBinder onBind(android.content.Intent p1)
    {
        return this.h;
    }

    public final void onDestroy()
    {
        int v0_3 = this.d.keySet();
        AB.uw0.H(v0_3, "<get-keys>(...)");
        int v0_1 = ((Iterable) AB.Az.C1(((Iterable) v0_3))).iterator();
        while (v0_1.hasNext()) {
            this.i(((String) v0_1.next()));
        }
        AB.rf2.q(this.a, 0);
        super.onDestroy();
        return;
    }
}
