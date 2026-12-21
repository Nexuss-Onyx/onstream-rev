// class: LAB/Ce0;
// dex: classes.dex
// decompiled with androguard 4.1.4 DecompilerDAD

package AB;
public final class Ce0 implements AB.mB {
    public static final AB.ze0 g;
    public final Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    static Ce0()
    {
        AB.Ce0.g = new AB.ze0();
        return;
    }

    public Ce0()
    {
        this.a = new int[] {2131230800, 2131230798, 2131230724});
        int v1_4 = new int[7];
        v1_4 = {2131230748, 2131230783, 2131230755, 2131230750, 2131230751, 2131230754, 2131230753};
        this.b = v1_4;
        int[] v0_1 = new int[7];
        v0_1 = {2131230797, 2131230799, 2131230741, 2131230793, 2131230794, 2131230795, 2131230796};
        this.c = v0_1;
        this.d = new int[] {2131230773, 2131230739, 2131230772});
        this.e = new int[] {2131230791, 2131230801});
        this.f = new int[] {2131230727, 2131230733, 2131230728, 2131230734});
        return;
    }

    public Ce0(AB.CI p1, AB.GI p2, AB.jO p3, AB.hv0 p4, AB.uB p5, AB.ot0 p6)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        this.f = p6;
        return;
    }

    public Ce0(AB.I52 p2)
    {
        AB.uw0.I(p2, "taskRunner");
        this.a = p2;
        this.f = AB.Yr0.a;
        return;
    }

    public Ce0(AB.VA p12, AB.mB p13)
    {
        java.util.HashSet v0_1 = new java.util.HashSet();
        java.util.HashSet v1_1 = new java.util.HashSet();
        java.util.HashSet v2_1 = new java.util.HashSet();
        java.util.HashSet v3_1 = new java.util.HashSet();
        java.util.HashSet v4_0 = new java.util.HashSet();
        java.util.Iterator v5_1 = p12.c.iterator();
        while (v5_1.hasNext()) {
            int v8;
            AB.Rw1 v6_2 = ((AB.nU) v5_1.next());
            int v7 = v6_2.c;
            if (v7 != 0) {
                v8 = 0;
            } else {
                v8 = 1;
            }
            int v10 = v6_2.b;
            AB.Rw1 v6_3 = v6_2.a;
            if (v8 == 0) {
                if (v7 != 2) {
                    if (v10 != 2) {
                        v1_1.add(v6_3);
                    } else {
                        v4_0.add(v6_3);
                    }
                } else {
                    v2_1.add(v6_3);
                }
            } else {
                if (v10 != 2) {
                    v0_1.add(v6_3);
                } else {
                    v3_1.add(v6_3);
                }
            }
        }
        if (!p12.g.isEmpty()) {
            v0_1.add(AB.Rw1.a(AB.xw1));
        }
        this.a = java.util.Collections.unmodifiableSet(v0_1);
        this.b = java.util.Collections.unmodifiableSet(v1_1);
        this.c = java.util.Collections.unmodifiableSet(v2_1);
        this.d = java.util.Collections.unmodifiableSet(v3_1);
        this.e = java.util.Collections.unmodifiableSet(v4_0);
        this.f = p13;
        return;
    }

    public Ce0(AB.mO p4, java.io.File p5)
    {
        this.a = new java.util.HashMap();
        this.b = new android.util.SparseArray();
        this.c = new android.util.SparseBooleanArray();
        this.d = new android.util.SparseBooleanArray();
        AB.rv v0_4 = new AB.rv();
        v0_4.a = p4;
        v0_4.b = new android.util.SparseArray();
        java.io.File v1_1 = new java.io.File(p5, "cached_content_index.exi");
        AB.Ou v4_4 = new AB.Ou();
        v4_4.b = 0;
        v4_4.c = 0;
        v4_4.d = new AB.hv0(v1_1);
        this.e = v0_4;
        this.f = v4_4;
        return;
    }

    public Ce0(android.content.Context p5)
    {
        String v0_1;
        java.io.File v5_1 = p5.getFilesDir();
        this.a = v5_1;
        if (android.os.Build$VERSION.SDK_INT < 28) {
            v0_1 = ".com.google.firebase.crashlytics.files.v1";
        } else {
            String v0_0 = new StringBuilder(".com.google.firebase.crashlytics.files.v2");
            v0_0.append(java.io.File.pathSeparator);
            v0_0.append(AB.li.o().replaceAll("[^a-zA-Z0-9.]", "_"));
            v0_1 = v0_0.toString();
        }
        java.io.File v1_4 = new java.io.File(v5_1, v0_1);
        AB.Ce0.H(v1_4);
        this.b = v1_4;
        java.io.File v5_3 = new java.io.File(v1_4, "open-sessions");
        AB.Ce0.H(v5_3);
        this.c = v5_3;
        java.io.File v5_5 = new java.io.File(v1_4, "reports");
        AB.Ce0.H(v5_5);
        this.d = v5_5;
        java.io.File v5_7 = new java.io.File(v1_4, "priority-reports");
        AB.Ce0.H(v5_7);
        this.e = v5_7;
        java.io.File v5_9 = new java.io.File(v1_4, "native-reports");
        AB.Ce0.H(v5_9);
        this.f = v5_9;
        return;
    }

    public Ce0(java.io.File p11, String p12, AB.xH0 p13)
    {
        java.util.Iterator v0_4 = AB.Qv0.a(AB.lx0.d, new AB.Ic(19));
        AB.je0 v9 = new AB.je0;
        v9(2, AB.Ce0.g, AB.ze0, "replaceFileUsingRename", "replaceFileUsingRename(Ljava/io/File;Ljava/io/File;)V", 0, 1);
        Object v1_4 = new AB.Ic(20);
        this.a = p11;
        this.b = p13;
        this.c = v0_4;
        this.d = v9;
        this.e = v1_4;
        this.f = this.q(p12);
        java.util.Iterator v11_5 = ((Iterable) AB.Bz.d0(new java.io.File[] {AB.Le0.f0(p11, "install_identifier"), AB.Le0.f0(p11, "last_seen_manifest_version"), AB.Le0.f0(p11, "manifest_entity_tag"), AB.Le0.f0(p11, "killswitch.json"), AB.Le0.f0(p11, "last_seen_killswitch_version")}))).iterator();
        while (v11_5.hasNext()) {
            java.util.Iterator v12_7 = ((java.io.File) v11_5.next());
            java.io.File v13_10 = AB.Qz.C(".", v12_7.getName(), ".");
            java.util.Iterator v0_8 = ((java.io.File) this.a).listFiles();
            if (v0_8 == null) {
                v0_8 = new java.io.File[0];
            }
            boolean v2_7 = new java.util.ArrayList();
            int v3_1 = v0_8.length;
            int v4_0 = 0;
            while (v4_0 < v3_1) {
                java.io.File v5_0 = v0_8[v4_0];
                if (v5_0.isFile()) {
                    boolean v6_2 = v5_0.getName();
                    AB.uw0.H(v6_2, "getName(...)");
                    if (AB.y22.a0(v6_2, v13_10, 0)) {
                        boolean v6_4 = v5_0.getName();
                        AB.uw0.H(v6_4, "getName(...)");
                        if (AB.y22.S(v6_4, ".backup", 0)) {
                            v2_7.add(v5_0);
                        }
                    }
                }
                v4_0++;
            }
            if (!v12_7.exists()) {
                java.io.File v13_15 = ((java.io.File) AB.Az.k1(v2_7, new AB.nN(11, new AB.Qh0(27))));
                if ((v13_15 != null) && (v13_15.renameTo(v12_7))) {
                    java.util.Iterator v12_10 = new java.util.ArrayList();
                    java.util.Iterator v0_12 = v2_7.iterator();
                    while (v0_12.hasNext()) {
                        Object v1_1 = v0_12.next();
                        if (!AB.uw0.A(((java.io.File) v1_1), v13_15)) {
                            v12_10.add(v1_1);
                        }
                    }
                    java.util.Iterator v12_11 = v12_10.iterator();
                    while (v12_11.hasNext()) {
                        ((java.io.File) v12_11.next()).delete();
                    }
                }
            } else {
                java.util.Iterator v12_1 = v2_7.iterator();
                while (v12_1.hasNext()) {
                    ((java.io.File) v12_1.next()).delete();
                }
            }
        }
        return;
    }

    public static AB.Be0 E(AB.YE1 p23, String p24, byte[] p25, boolean p26)
    {
        AB.Be0 v2_3 = 0;
        if (p25 != null) {
            long v3_19 = ((Iterable) p23.f).iterator();
            while (v3_19.hasNext()) {
                String v4_1 = v3_19.next();
                if (AB.uw0.A(((AB.RE1) v4_1).a, p24)) {
                }
                String v4_2 = ((AB.RE1) v4_1);
                if (v4_2 != null) {
                    long v3_3 = v4_2.h;
                    if (v3_3 != 0) {
                        String v5_5 = v3_3.longValue();
                        String v9 = v4_2.g;
                        if (v9 != null) {
                            if (v4_2.r >= 0) {
                                long v3_5 = v4_2.n;
                                String v12 = AB.Qv0.F(v3_5);
                                if ((v3_5 == 0) || (v12 != null)) {
                                    if (((long) p25.length) == v5_5) {
                                        boolean v13_4 = java.security.MessageDigest.getInstance("SHA-256").digest(p25);
                                        AB.uw0.H(v13_4, "digest(...)");
                                        if (AB.Xi.S0(v13_4, "", 0, 0, new AB.Ic(21), 30).equals(v9)) {
                                            long v3_17 = AB.Zx.a;
                                            String v10_2 = new String(p25, v3_17);
                                            long v3_18 = v10_2.getBytes(v3_17);
                                            AB.uw0.H(v3_18, "getBytes(...)");
                                            if (java.util.Arrays.equals(v3_18, p25)) {
                                                AB.OF1 v1_8 = AB.r22.U0(v4_2.a).toString().toLowerCase(java.util.Locale.ROOT);
                                                AB.uw0.H(v1_8, "toLowerCase(...)");
                                                long v3_21 = new AB.XJ0();
                                                String v5_10 = p23.g.entrySet().iterator();
                                                while (v5_10.hasNext()) {
                                                    Integer v6_3 = ((java.util.Map$Entry) v5_10.next());
                                                    java.util.Locale v11_1 = ((String) v6_3.getKey());
                                                    Integer v6_6 = ((Iterable) ((java.util.List) v6_3.getValue()));
                                                    boolean v13_3 = new java.util.ArrayList(AB.Cz.E0(v6_6, 10));
                                                    Integer v6_7 = v6_6.iterator();
                                                    while (v6_7.hasNext()) {
                                                        String v8_10 = AB.r22.U0(((String) v6_7.next())).toString().toLowerCase(java.util.Locale.ROOT);
                                                        AB.uw0.H(v8_10, "toLowerCase(...)");
                                                        v13_3.add(v8_10);
                                                    }
                                                    Integer v6_8 = v13_3.indexOf(v1_8);
                                                    if (v6_8 >= null) {
                                                        String v8_5 = AB.r22.U0(v11_1).toString().toLowerCase(java.util.Locale.ROOT);
                                                        AB.uw0.H(v8_5, "toLowerCase(...)");
                                                        v3_21.put(v8_5, Integer.valueOf(v6_8));
                                                    }
                                                }
                                                AB.XJ0 v16_1 = v3_21.d();
                                                AB.OF1 v1_10 = ((Iterable) v4_2.m);
                                                java.util.Locale v11_4 = new java.util.ArrayList(AB.Cz.E0(v1_10, 10));
                                                AB.OF1 v1_1 = v1_10.iterator();
                                                while (v1_1.hasNext()) {
                                                    AB.Be0 v2_5 = ((AB.XE1) v1_1.next());
                                                    long v3_2 = new AB.NF1;
                                                    v3_2(v2_5.d, v2_5.a, v2_5.b, v2_5.c);
                                                    v11_4.add(v3_2);
                                                }
                                                AB.OF1 v1_3 = new AB.OF1;
                                                v1_3(p24, v4_2.e, v9, v10_2, v11_4, v12, v4_2.o, v4_2.p, (v16_1.isEmpty() ^ 1), v16_1, v4_2.c, v4_2.q, v4_2.r);
                                                v2_3 = new AB.Be0(p23.b, p26, v1_3);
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
                    }
                    return v2_3;
                } else {
                    return 0;
                }
            }
            v4_1 = 0;
        } else {
            return 0;
        }
    }

    public static void G(java.io.File p1)
    {
        if ((!p1.exists()) && (!p1.mkdirs())) {
            throw new java.io.IOException("Resolver directory could not be created");
        } else {
            return;
        }
    }

    public static declared_synchronized void H(java.io.File p3)
    {
        if (p3.exists()) {
            if (!p3.isDirectory()) {
                p3.toString();
                android.util.Log.isLoggable("FirebaseCrashlytics", 3);
                p3.delete();
            } else {
                return;
            }
        }
        if (!p3.mkdirs()) {
            p3.toString();
        }
        return;
    }

    public static boolean J(java.io.File p4)
    {
        java.io.File[] v0 = p4.listFiles();
        if (v0 != null) {
            int v1 = v0.length;
            int v2 = 0;
            while (v2 < v1) {
                AB.Ce0.J(v0[v2]);
                v2++;
            }
        }
        return p4.delete();
    }

    public static void K(java.io.File p5)
    {
        java.util.Iterator v5_1 = p5.listFiles();
        java.io.File v0_3 = 0;
        if (v5_1 == null) {
            v5_1 = new java.io.File[0];
        }
        int v1_5 = new java.util.ArrayList();
        Long v2_4 = v5_1.length;
        while (v0_3 < v2_4) {
            int v3_3 = v5_1[v0_3];
            if (v3_3.isDirectory()) {
                v1_5.add(v3_3);
            }
            v0_3++;
        }
        java.util.Iterator v5_2 = new java.util.ArrayList();
        java.io.File v0_0 = v1_5.iterator();
        while (v0_0.hasNext()) {
            int v3_1;
            int v1_3 = ((java.io.File) v0_0.next());
            Long v2_0 = v1_3.getName();
            AB.uw0.H(v2_0, "getName(...)");
            Long v2_1 = AB.y22.f0(v2_0);
            if (v2_1 == null) {
                v3_1 = 0;
            } else {
                v3_1 = new AB.Rf1(Long.valueOf(v2_1.longValue()), v1_3);
            }
            if (v3_1 != 0) {
                v5_2.add(v3_1);
            }
        }
        java.util.Iterator v5_7 = ((Iterable) AB.Az.U0(((Iterable) AB.Az.v1(v5_2, new AB.Qh0(28))), 2)).iterator();
        while (v5_7.hasNext()) {
            java.io.File v0_9 = ((java.io.File) ((AB.Rf1) v5_7.next()).b);
            AB.uw0.F(v0_9);
            AB.Le0.Z(v0_9);
        }
        return;
    }

    public static java.util.List L(Object[] p0)
    {
        java.util.List v0_1;
        if (p0 != null) {
            v0_1 = java.util.Arrays.asList(p0);
        } else {
            v0_1 = java.util.Collections.emptyList();
        }
        return v0_1;
    }

    public static String M(String p1)
    {
        return AB.Qz.l(p1, ".js");
    }

    public static void O(android.graphics.drawable.Drawable p2, int p3)
    {
        p2.mutate().setColorFilter(AB.dH1.e(p3, AB.Se.b));
        return;
    }

    public static AB.RP h(java.io.DataInputStream p11)
    {
        String v0_0 = p11.readInt();
        java.util.HashMap v1_1 = new java.util.HashMap();
        int v3 = 0;
        while (v3 < v0_0) {
            String v4 = p11.readUTF();
            int v5 = p11.readInt();
            if (v5 < 0) {
                throw new java.io.IOException(AB.Qz.k("Invalid value size: ", v5));
            } else {
                int v7_0 = Math.min(v5, 10485760);
                byte[] v8 = AB.Rh2.c;
                int v9 = 0;
                while (v9 != v5) {
                    int v10 = (v9 + v7_0);
                    v8 = java.util.Arrays.copyOf(v8, v10);
                    p11.readFully(v8, v9, v7_0);
                    v7_0 = Math.min((v5 - v10), 10485760);
                    v9 = v10;
                }
                v1_1.put(v4, v8);
                v3++;
            }
        }
        return new AB.RP(v1_1);
    }

    public static void i(AB.RP p2, java.io.DataOutputStream p3)
    {
        java.util.Iterator v2_2 = p2.b.entrySet();
        p3.writeInt(v2_2.size());
        java.util.Iterator v2_3 = v2_2.iterator();
        while (v2_3.hasNext()) {
            byte[] v0_1 = ((java.util.Map$Entry) v2_3.next());
            p3.writeUTF(((String) v0_1.getKey()));
            byte[] v0_3 = ((byte[]) v0_1.getValue());
            p3.writeInt(v0_3.length);
            p3.write(v0_3);
        }
        return;
    }

    public static AB.Xm k(AB.Xm p3, AB.hv0 p4, AB.uB p5)
    {
        AB.Wm v0 = p3.h();
        java.util.List v4_11 = ((AB.ce0) p4.c).c();
        if (v4_11 == null) {
            android.util.Log.isLoggable("FirebaseCrashlytics", 2);
        } else {
            boolean v1_0 = AB.tI.a();
            v1_0.m(v4_11);
            v0.E(v1_0.d());
        }
        java.util.List v4_9 = AB.Ce0.w(java.util.Collections.unmodifiableMap(new java.util.HashMap(((AB.cz0) ((java.util.concurrent.atomic.AtomicMarkableReference) ((AB.PY) p5.d).c).getReference()).a)));
        java.util.List v5_7 = AB.Ce0.w(java.util.Collections.unmodifiableMap(new java.util.HashMap(((AB.cz0) ((java.util.concurrent.atomic.AtomicMarkableReference) ((AB.PY) p5.e).c).getReference()).a)));
        if ((!v4_9.isEmpty()) || (!v5_7.isEmpty())) {
            AB.Xm v3_4 = p3.b().i();
            v3_4.J(v4_9);
            v3_4.N(v5_7);
            v0.v(v3_4.f());
        }
        return v0.c();
    }

    public static AB.xI l(AB.Xm p3, AB.uB p4)
    {
        AB.mn v4_6 = ((AB.EI1) p4.f).a();
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        int v1 = 0;
        while (v1 < v4_6.size()) {
            v0_1.add(((AB.DI1) v4_6.get(v1)).c());
            v1++;
        }
        if (!v0_1.isEmpty()) {
            AB.Xm v3_1 = p3.h();
            AB.mn v4_4 = AB.wI.a();
            v4_4.b(v0_1);
            v3_1.I(v4_4.a());
            return v3_1.c();
        } else {
            return p3;
        }
    }

    public static boolean m(int p4, int[] p5)
    {
        int v2 = 0;
        while (v2 < p5.length) {
            if (p5[v2] != p4) {
                v2++;
            } else {
                return 1;
            }
        }
        return 0;
    }

    public static void n(java.io.File p1)
    {
        if ((p1.exists()) && (AB.Ce0.J(p1))) {
            p1.getPath();
            android.util.Log.isLoggable("FirebaseCrashlytics", 3);
        }
        return;
    }

    public static AB.Ce0 o(android.content.Context p8, AB.ot0 p9, AB.Ce0 p10, AB.nf p11, AB.hv0 p12, AB.uB p13, AB.hv0 p14, AB.Um p15, AB.hv0 p16, AB.QH p17)
    {
        AB.ot0 v6_0 = new AB.CI;
        v6_0(p8, p9, p11, p14, p15);
        AB.CI v1 = p15;
        AB.GI v2_0 = new AB.GI(p10, p15, p17);
        AB.Nd2.b(p8);
        AB.Ce0 v7 = new AB.Ce0;
        v7(v6_0, v2_0, new AB.jO(new AB.oB1(AB.Nd2.a().c(new AB.Iu(AB.jO.c, AB.jO.d)).a("FIREBASE_CRASHLYTICS_REPORT", new AB.ba0("json"), AB.jO.e), p15.e(), p16)), p12, p13, p9);
        return v7;
    }

    public static android.content.res.ColorStateList p(android.content.Context p6, int p7)
    {
        int v0_2 = AB.T72.c(p6, 2130968709);
        return new android.content.res.ColorStateList(new int[][] {AB.T72.b, AB.T72.d, AB.T72.c, AB.T72.f}), new int[] {AB.T72.b(p6, 2130968707), AB.Yz.b(v0_2, p7), AB.Yz.b(v0_2, p7), p7}));
    }

    public static android.graphics.drawable.LayerDrawable u(AB.dH1 p6, android.content.Context p7, int p8)
    {
        android.graphics.drawable.BitmapDrawable v7_6;
        android.graphics.drawable.BitmapDrawable v2_1;
        android.graphics.drawable.LayerDrawable v8_1 = p7.getResources().getDimensionPixelSize(p8);
        android.graphics.drawable.BitmapDrawable v2_4 = p6.c(p7, 2131230787);
        android.graphics.drawable.BitmapDrawable v6_1 = p6.c(p7, 2131230788);
        if ((!(v2_4 instanceof android.graphics.drawable.BitmapDrawable)) || ((v2_4.getIntrinsicWidth() != v8_1) || (v2_4.getIntrinsicHeight() != v8_1))) {
            android.graphics.drawable.BitmapDrawable v7_5 = android.graphics.Bitmap.createBitmap(v8_1, v8_1, android.graphics.Bitmap$Config.ARGB_8888);
            android.graphics.drawable.Drawable[] v4_1 = new android.graphics.Canvas(v7_5);
            v2_4.setBounds(0, 0, v8_1, v8_1);
            v2_4.draw(v4_1);
            v2_1 = new android.graphics.drawable.BitmapDrawable(v7_5);
            v7_6 = new android.graphics.drawable.BitmapDrawable(v7_5);
        } else {
            v2_1 = ((android.graphics.drawable.BitmapDrawable) v2_4);
            v7_6 = new android.graphics.drawable.BitmapDrawable(v2_1.getBitmap());
        }
        android.graphics.drawable.BitmapDrawable v6_3;
        v7_6.setTileModeX(android.graphics.Shader$TileMode.REPEAT);
        if ((!(v6_1 instanceof android.graphics.drawable.BitmapDrawable)) || ((v6_1.getIntrinsicWidth() != v8_1) || (v6_1.getIntrinsicHeight() != v8_1))) {
            android.graphics.drawable.Drawable[] v4_10 = android.graphics.Bitmap.createBitmap(v8_1, v8_1, android.graphics.Bitmap$Config.ARGB_8888);
            android.graphics.Canvas v5_1 = new android.graphics.Canvas(v4_10);
            v6_1.setBounds(0, 0, v8_1, v8_1);
            v6_1.draw(v5_1);
            v6_3 = new android.graphics.drawable.BitmapDrawable(v4_10);
        } else {
            v6_3 = ((android.graphics.drawable.BitmapDrawable) v6_1);
        }
        android.graphics.drawable.Drawable[] v4_12 = new android.graphics.drawable.Drawable[3];
        v4_12[0] = v2_1;
        v4_12[1] = v6_3;
        v4_12[2] = v7_6;
        android.graphics.drawable.LayerDrawable v8_3 = new android.graphics.drawable.LayerDrawable(v4_12);
        v8_3.setId(0, 16908288);
        v8_3.setId(1, 16908303);
        v8_3.setId(2, 16908301);
        return v8_3;
    }

    public static java.util.List w(java.util.Map p4)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        v0_1.ensureCapacity(p4.size());
        java.util.List v4_5 = p4.entrySet().iterator();
        while (v4_5.hasNext()) {
            int v1_3 = ((java.util.Map$Entry) v4_5.next());
            AB.Mm v2 = AB.eI.a();
            v2.b(((String) v1_3.getKey()));
            v2.c(((String) v1_3.getValue()));
            v0_1.add(v2.a());
        }
        java.util.Collections.sort(v0_1, new AB.sp(18));
        return java.util.Collections.unmodifiableList(v0_1);
    }

    public declared_synchronized long A()
    {
        long v0_8 = AB.Le0.f0(((java.io.File) this.a), "last_seen_manifest_version");
        if (!v0_8.isFile()) {
            v0_8 = 0;
        } else {
        }
        long v0_7;
        if (v0_8 == 0) {
            v0_7 = 0;
        } else {
            long v0_2 = this.I(v0_8);
            if (v0_2 == 0) {
            } else {
                long v0_4 = AB.r22.U0(v0_2).toString();
                if (v0_4 == 0) {
                } else {
                    long v0_5 = AB.y22.f0(v0_4);
                    if (v0_5 == 0) {
                    } else {
                        v0_7 = v0_5.longValue();
                    }
                }
            }
        }
        return v0_7;
    }

    public declared_synchronized java.util.Map B()
    {
        java.util.Map v0_0 = this.D();
        AB.ZI v2_1 = new AB.ZI(new java.util.LinkedHashMap(), 1, this);
        java.util.Iterator v1_4 = ((Iterable) this.j(v0_0, v2_1));
        java.util.ArrayList v3_1 = new java.util.ArrayList();
        java.util.Iterator v1_0 = v1_4.iterator();
        while (v1_0.hasNext()) {
            int v4_4;
            int v4_3 = ((AB.IF1) v1_0.next()).a;
            AB.OF1 v5 = this.C(v4_3, v0_0, v2_1);
            if (v5 == null) {
                v4_4 = 0;
            } else {
                v4_4 = new AB.Rf1(new AB.IF1(v4_3), v5);
            }
            if (v4_4 != 0) {
                v3_1.add(v4_4);
            }
        }
        return AB.nK0.K0(v3_1);
    }

    public AB.OF1 C(String p6, java.util.List p7, AB.ZI p8)
    {
        int v0_1 = new java.util.ArrayList();
        AB.OF1 v7_3 = ((Iterable) p7).iterator();
        do {
            AB.OF1 v2 = 0;
            if (!v7_3.hasNext()) {
                AB.Be0 v6_1;
                AB.OF1 v7_2 = ((AB.YE1) this.f);
                if (v7_2 == null) {
                    v6_1 = 0;
                } else {
                    int v1_1 = ((Iterable) v7_2.f);
                    if ((!(v1_1 instanceof java.util.Collection)) || (!((java.util.Collection) v1_1).isEmpty())) {
                        int v1_2 = v1_1.iterator();
                        while (v1_2.hasNext()) {
                            if (AB.uw0.A(((AB.RE1) v1_2.next()).a, p6)) {
                            }
                        }
                        v7_2 = 0;
                    }
                    if (v7_2 == null) {
                    } else {
                        v6_1 = AB.Ce0.E(v7_2, p6, ((byte[]) p8.a(new AB.IF1(p6))), 1);
                    }
                }
                AB.Be0 v6_6 = ((AB.Be0) AB.Az.k1(AB.Az.o1(v0_1, ((Iterable) AB.Bz.f0(v6_1))), new AB.nN(10, new AB.Qh0(26))));
                if (v6_6 != null) {
                    v2 = v6_6.c;
                }
                return v2;
            } else {
                int v1_8 = ((AB.Ae0) v7_3.next());
                boolean v3_9 = v1_8.b;
                int v1_10 = AB.Le0.f0(v1_8.a, AB.Ce0.M(p6));
                if (!v1_10.isFile()) {
                    v1_10 = 0;
                }
                if (v1_10 != 0) {
                    v2 = AB.Le0.c0(v1_10);
                }
                int v1_12 = AB.Ce0.E(v3_9, p6, v2, 0);
            }
        } while(v1_12 == 0);
        v0_1.add(v1_12);
    }

    public java.util.List D()
    {
        java.util.List v0_6 = AB.Le0.f0(((java.io.File) this.a), "packages").listFiles();
        AB.nd1 v1_4 = 0;
        if (v0_6 == null) {
            v0_6 = new java.io.File[0];
        }
        int v2_1 = new java.util.ArrayList();
        AB.YE1 v3_0 = v0_6.length;
        while (v1_4 < v3_0) {
            AB.Ae0 v4_3 = v0_6[v1_4];
            if (v4_3.isDirectory()) {
                v2_1.add(v4_3);
            }
            v1_4++;
        }
        java.util.List v0_3 = new java.util.ArrayList();
        AB.nd1 v1_0 = v2_1.iterator();
        while (v1_0.hasNext()) {
            int v2_5 = ((java.io.File) v1_0.next());
            AB.YE1 v3_1 = v2_5.getName();
            AB.uw0.H(v3_1, "getName(...)");
            AB.YE1 v3_2 = AB.y22.f0(v3_1);
            AB.Ae0 v4_1 = 0;
            if (v3_2 != null) {
                long v5_0 = v3_2.longValue();
                AB.YE1 v3_4 = AB.Le0.f0(v2_5, "manifest.json");
                if (!v3_4.isFile()) {
                    v3_4 = 0;
                }
                if (v3_4 != null) {
                    AB.YE1 v3_5 = this.I(v3_4);
                    if (v3_5 != null) {
                        AB.YE1 v3_6 = this.q(v3_5);
                        if ((v3_6 != null) && (v3_6.b == v5_0)) {
                            v4_1 = new AB.Ae0(v2_5, v3_6);
                        }
                    }
                }
            }
            if (v4_1 != null) {
                v0_3.add(v4_1);
            }
        }
        return AB.Az.v1(v0_3, new AB.nd1(4));
    }

    public void F(String p5)
    {
        int v0_1 = ((java.util.HashMap) this.a);
        int v1_4 = ((AB.qv) v0_1.get(p5));
        if ((v1_4 != 0) && ((v1_4.c.isEmpty()) && (v1_4.d.isEmpty()))) {
            v0_1.remove(p5);
            android.util.SparseBooleanArray v5_2 = ((android.util.SparseBooleanArray) this.d);
            int v0_2 = v1_4.a;
            boolean v2_2 = v5_2.get(v0_2);
            ((AB.sv) this.e).c(v1_4, v2_2);
            int v1_1 = ((android.util.SparseArray) this.b);
            if (!v2_2) {
                v1_1.put(v0_2, 0);
                ((android.util.SparseBooleanArray) this.c).put(v0_2, 1);
            } else {
                v1_1.remove(v0_2);
                v5_2.delete(v0_2);
            }
        }
        return;
    }

    public String I(java.io.File p3)
    {
        try {
        } catch (SecurityException) {
        }
        return ((String) ((AB.wk0) this.e).a(p3));
    }

    public AB.Hz2 N(java.util.concurrent.ExecutorService p11, String p12)
    {
        java.util.ArrayList v0_4 = ((AB.GI) this.b).b();
        java.util.Iterator v1_2 = new java.util.ArrayList();
        java.util.ArrayList v0_5 = v0_4.iterator();
        while (v0_5.hasNext()) {
            AB.Hz2 v2_3 = ((java.io.File) v0_5.next());
            try {
                String v4_1 = AB.GI.e(v2_3);
                AB.GI.g.getClass();
                v1_2.add(AB.Hm.a(AB.EI.i(v4_1), v2_3.getName(), v2_3));
            } catch (java.io.IOException) {
                java.util.Objects.toString(v2_3);
                v2_3.delete();
            }
        }
        java.util.ArrayList v0_3 = new java.util.ArrayList();
        java.util.Iterator v1_0 = v1_2.iterator();
        while (v1_0.hasNext()) {
            AB.Hz2 v2_6 = ((AB.Hm) v1_0.next());
            if ((p12 == null) || (p12.equals(v2_6.d()))) {
                java.util.concurrent.atomic.AtomicInteger v3_9 = ((AB.jO) this.c);
                if (((AB.Gm) v2_6.b()).f == null) {
                    try {
                        String v4_12 = ((String) AB.Uh2.a(((AB.rf0) ((AB.ot0) this.f).d).c()));
                    } catch (Exception) {
                        v4_12 = 0;
                    }
                    int v5_1 = v2_6.b().a();
                    v5_1.e = v4_12;
                    v2_6 = AB.Hm.a(v5_1.a(), v2_6.d(), v2_6.c());
                }
                AB.nB1 v6_1;
                String v4_14 = 0;
                if (p12 == null) {
                    v6_1 = 0;
                } else {
                    v6_1 = 1;
                }
                java.util.concurrent.atomic.AtomicInteger v3_10 = v3_9.a;
                AB.E52 v8_1 = new AB.E52();
                if (v6_1 == null) {
                    v3_10.b(v2_6, v8_1);
                } else {
                    ((java.util.concurrent.atomic.AtomicInteger) v3_10.i.b).getAndIncrement();
                    if (v3_10.f.size() < v3_10.e) {
                        v4_14 = 1;
                    }
                    if (v4_14 == null) {
                        v3_10.a();
                        android.util.Log.isLoggable("FirebaseCrashlytics", 3);
                        ((java.util.concurrent.atomic.AtomicInteger) v3_10.i.c).getAndIncrement();
                        v8_1.c(v2_6);
                    } else {
                        android.util.Log.isLoggable("FirebaseCrashlytics", 3);
                        v3_10.f.size();
                        android.util.Log.isLoggable("FirebaseCrashlytics", 3);
                        v3_10.g.execute(new AB.nB1(v3_10, v2_6, v8_1, 0));
                        android.util.Log.isLoggable("FirebaseCrashlytics", 3);
                        v8_1.c(v2_6);
                    }
                }
                v0_3.add(v8_1.a.f(p11, new AB.FJ1(2, this)));
            }
        }
        return AB.Nu0.f0(v0_3);
    }

    public void P()
    {
        ((AB.sv) this.e).g(((java.util.HashMap) this.a));
        android.util.SparseBooleanArray v0_5 = ((android.util.SparseBooleanArray) this.c);
        int v1_2 = v0_5.size();
        int v2 = 0;
        while (v2 < v1_2) {
            ((android.util.SparseArray) this.b).remove(v0_5.keyAt(v2));
            v2++;
        }
        v0_5.clear();
        ((android.util.SparseBooleanArray) this.d).clear();
        return;
    }

    public declared_synchronized void Q(long p3, String p5)
    {
        AB.uw0.I(p5, "body");
        AB.Ce0.G(((java.io.File) this.a));
        this.R(AB.Le0.f0(((java.io.File) this.a), "killswitch.json"), p5);
        this.R(AB.Le0.f0(((java.io.File) this.a), "last_seen_killswitch_version"), String.valueOf(p3));
        return;
    }

    public void R(java.io.File p8, String p9)
    {
        String v2_3 = p8.getParentFile();
        if (v2_3 != null) {
            AB.Ce0.G(v2_3);
        }
        java.io.FileOutputStream v1_4;
        String v2_9 = p8.getName();
        java.io.File v3_3 = java.util.UUID.randomUUID();
        String v4_1 = new StringBuilder(".");
        v4_1.append(v2_9);
        v4_1.append(".");
        v4_1.append(v3_3);
        v4_1.append(".temporary");
        String v2_1 = v4_1.toString();
        AB.uw0.I(v2_1, "relative");
        java.io.File v3_2 = new java.io.File(v2_1);
        String v2_2 = p8.getPath();
        AB.uw0.F(v2_2);
        String v4_2 = AB.KJ0.M(v2_2);
        String v5_1 = v2_2.substring(0, v4_2);
        AB.uw0.H(v5_1, "substring(...)");
        String v2_4 = v2_2.substring(v4_2);
        AB.uw0.H(v2_4, "substring(...)");
        if (v2_4.length() != 0) {
            String v4_4 = new char[1];
            v4_4[0] = java.io.File.separatorChar;
            java.io.FileOutputStream v1_2 = ((Iterable) AB.r22.G0(v2_4, v4_4, 0, 6));
            String v2_6 = new java.util.ArrayList(AB.Cz.E0(v1_2, 10));
            java.io.FileOutputStream v1_3 = v1_2.iterator();
            while (v1_3.hasNext()) {
                v2_6.add(new java.io.File(((String) v1_3.next())));
            }
            v1_4 = v2_6;
        } else {
            v1_4 = AB.Q90.a;
        }
        java.io.File v0_1;
        String v2_8 = new AB.we0(new java.io.File(v5_1), v1_4);
        if (v2_8.b() != 0) {
            v0_1 = v2_8.c((v2_8.b() - 1));
        } else {
            v0_1 = new java.io.File("..");
        }
        java.io.File v0_4 = AB.Le0.e0(AB.Le0.e0(v2_8.a(), v0_1), v3_2);
        try {
            java.io.FileOutputStream v1_11 = new java.io.FileOutputStream(v0_4);
            try {
                Throwable v9_3 = p9.getBytes(AB.Zx.a);
                AB.uw0.H(v9_3, "getBytes(...)");
                v1_11.write(v9_3);
                v1_11.getFD().sync();
            } catch (Throwable v8_2) {
                try {
                    throw v8_2;
                } catch (Throwable v9_6) {
                    AB.uw0.K(v1_11, v8_2);
                    throw v9_6;
                }
            }
            AB.uw0.K(v1_11, 0);
            ((AB.zk0) this.d).p(v0_4, p8);
            v0_4.delete();
            return;
        } catch (Throwable v8_1) {
            v0_4.delete();
            throw v8_1;
        }
    }

    public declared_synchronized void S(AB.YE1 p8, String p9, java.util.Map p10, String p11)
    {
        try {
            AB.uw0.I(p8, "manifest");
            AB.uw0.I(p9, "manifestJson");
        } catch (Throwable v8_4) {
            throw v8_4;
        }
        if (p8.b < this.A()) {
            throw new java.io.IOException("Resolver manifest version cannot move backwards");
        } else {
            AB.Ce0.G(((java.io.File) this.a));
            java.io.File v1_5 = AB.Le0.f0(((java.io.File) this.a), "packages");
            AB.Ce0.G(v1_5);
            long v2_3 = AB.Le0.f0(v1_5, String.valueOf(p8.b));
            if (!v2_3.exists()) {
                java.io.File v3_2 = p8.b;
                java.util.UUID v5 = java.util.UUID.randomUUID();
                StringBuilder v6_1 = new StringBuilder(".");
                v6_1.append(v3_2);
                v6_1.append("-");
                v6_1.append(v5);
                v6_1.append(".temporary");
                java.io.File v0_4 = AB.Le0.f0(v1_5, v6_1.toString());
                AB.Ce0.G(v0_4);
                AB.Le0.g0(AB.Le0.f0(v0_4, "manifest.json"), p9);
                Throwable v9_5 = p10.entrySet().iterator();
                while (v9_5.hasNext()) {
                    int v10_5 = ((java.util.Map$Entry) v9_5.next());
                    int v10_7 = ((byte[]) v10_5.getValue());
                    java.io.File v3_0 = AB.Le0.f0(v0_4, AB.Ce0.M(((AB.IF1) v10_5.getKey()).a));
                    AB.uw0.I(v10_7, "array");
                    java.io.FileOutputStream v4_2 = new java.io.FileOutputStream(v3_0);
                    try {
                        v4_2.write(v10_7);
                    } catch (Throwable v8_2) {
                        try {
                            throw v8_2;
                        } catch (Throwable v9_1) {
                            AB.uw0.K(v4_2, v8_2);
                            throw v9_1;
                        }
                    }
                    AB.uw0.K(v4_2, 0);
                }
                if (!v0_4.renameTo(v2_3)) {
                    throw new java.io.IOException("Resolver package could not be activated");
                } else {
                    if (v0_4.exists()) {
                        AB.Le0.Z(v0_4);
                    }
                }
            }
            this.R(AB.Le0.f0(((java.io.File) this.a), "last_seen_manifest_version"), String.valueOf(p8.b));
            if (p11 != null) {
                this.R(AB.Le0.f0(((java.io.File) this.a), "manifest_entity_tag"), p11);
            }
            AB.Ce0.K(v1_5);
            return;
        }
    }

    public Object a(Class p4)
    {
        if (!((java.util.Set) this.a).contains(AB.Rw1.a(p4))) {
            StringBuilder v1_0 = new StringBuilder("Attempting to request an undeclared dependency ");
            v1_0.append(p4);
            v1_0.append(".");
            throw new AB.SA(v1_0.toString());
        } else {
            AB.xw1 v0_4 = ((AB.mB) this.f).a(p4);
            if (p4.equals(AB.xw1)) {
                return new AB.AH1();
            } else {
                return v0_4;
            }
        }
    }

    public AB.he1 b(AB.Rw1 p4)
    {
        if (!((java.util.Set) this.c).contains(p4)) {
            StringBuilder v1_1 = new StringBuilder("Attempting to request an undeclared dependency Deferred<");
            v1_1.append(p4);
            v1_1.append(">.");
            throw new AB.SA(v1_1.toString());
        } else {
            return ((AB.mB) this.f).b(p4);
        }
    }

    public AB.rw1 c(AB.Rw1 p4)
    {
        if (!((java.util.Set) this.e).contains(p4)) {
            StringBuilder v1_1 = new StringBuilder("Attempting to request an undeclared dependency Provider<Set<");
            v1_1.append(p4);
            v1_1.append(">>.");
            throw new AB.SA(v1_1.toString());
        } else {
            return ((AB.mB) this.f).c(p4);
        }
    }

    public AB.rw1 d(Class p1)
    {
        return this.e(AB.Rw1.a(p1));
    }

    public AB.rw1 e(AB.Rw1 p4)
    {
        if (!((java.util.Set) this.b).contains(p4)) {
            StringBuilder v1_1 = new StringBuilder("Attempting to request an undeclared dependency Provider<");
            v1_1.append(p4);
            v1_1.append(">.");
            throw new AB.SA(v1_1.toString());
        } else {
            return ((AB.mB) this.f).e(p4);
        }
    }

    public java.util.Set f(AB.Rw1 p4)
    {
        if (!((java.util.Set) this.d).contains(p4)) {
            StringBuilder v1_1 = new StringBuilder("Attempting to request an undeclared dependency Set<");
            v1_1.append(p4);
            v1_1.append(">.");
            throw new AB.SA(v1_1.toString());
        } else {
            return ((AB.mB) this.f).f(p4);
        }
    }

    public Object g(AB.Rw1 p4)
    {
        if (!((java.util.Set) this.a).contains(p4)) {
            StringBuilder v1_1 = new StringBuilder("Attempting to request an undeclared dependency ");
            v1_1.append(p4);
            v1_1.append(".");
            throw new AB.SA(v1_1.toString());
        } else {
            return ((AB.mB) this.f).g(p4);
        }
    }

    public java.util.Set j(java.util.List p8, AB.ZI p9)
    {
        java.util.Set v8_2 = ((AB.Ae0) AB.Az.a1(p8));
        java.util.ArrayList v1_0 = ((AB.YE1) this.f);
        if ((v1_0 == null) || ((v8_2 != null) && (v1_0.b < v8_2.b.b))) {
            v1_0 = 0;
        }
        if (v1_0 == null) {
            if (v8_2 != null) {
                java.util.Iterator v9_3 = ((Iterable) v8_2.b.f);
                java.util.ArrayList v1_2 = new java.util.ArrayList();
                java.util.Iterator v9_4 = v9_3.iterator();
                while (v9_4.hasNext()) {
                    String v2_9;
                    String v2_5 = AB.xu0.w(((AB.RE1) v9_4.next()).a);
                    if (v2_5 == null) {
                        v2_9 = 0;
                    } else {
                        int v3_1 = new AB.IF1(v2_5);
                        if (!AB.Le0.f0(v8_2.a, AB.Ce0.M(v2_5)).isFile()) {
                            v3_1 = 0;
                        }
                        if (v3_1 == 0) {
                        } else {
                            v2_9 = v3_1.a;
                        }
                    }
                    int v3_2;
                    if (v2_9 == null) {
                        v3_2 = 0;
                    } else {
                        v3_2 = new AB.IF1(v2_9);
                    }
                    if (v3_2 != 0) {
                        v1_2.add(v3_2);
                    }
                }
                return AB.Az.G1(v1_2);
            } else {
                return AB.W90.a;
            }
        } else {
            java.util.Set v8_6 = ((Iterable) v1_0.f);
            java.util.ArrayList v1_5 = new java.util.ArrayList();
            java.util.Set v8_7 = v8_6.iterator();
            while (v8_7.hasNext()) {
                String v2_17;
                String v2_14 = AB.xu0.w(((AB.RE1) v8_7.next()).a);
                if (v2_14 == null) {
                    v2_17 = 0;
                } else {
                    int v3_5 = new AB.IF1(v2_14);
                    if (p9.a(new AB.IF1(v2_14)) == null) {
                        v3_5 = 0;
                    }
                    if (v3_5 == 0) {
                    } else {
                        v2_17 = v3_5.a;
                    }
                }
                int v3_7;
                if (v2_17 == null) {
                    v3_7 = 0;
                } else {
                    v3_7 = new AB.IF1(v2_17);
                }
                if (v3_7 != 0) {
                    v1_5.add(v3_7);
                }
            }
            return AB.Az.G1(v1_5);
        }
    }

    public AB.YE1 q(String p4)
    {
        try {
        } catch (IllegalArgumentException) {
        }
        return ((AB.YE1) ((AB.lx0) this.c).b(AB.YE1.Companion.serializer(), p4));
    }

    public AB.qv r(String p2)
    {
        return ((AB.qv) ((java.util.HashMap) this.a).get(p2));
    }

    public AB.he1 s(Class p1)
    {
        return this.b(AB.Rw1.a(p1));
    }

    public AB.qv t(String p7)
    {
        java.util.HashMap v0_1 = ((java.util.HashMap) this.a);
        AB.qv v1_1 = ((AB.qv) v0_1.get(p7));
        if (v1_1 == null) {
            AB.RP v5_2;
            AB.qv v1_3 = ((android.util.SparseArray) this.b);
            AB.qv v2_2 = v1_3.size();
            int v4_0 = 0;
            if (v2_2 != null) {
                v5_2 = (v1_3.keyAt((v2_2 - 1)) + 1);
            } else {
                v5_2 = 0;
            }
            if (v5_2 < null) {
                while ((v4_0 < v2_2) && (v4_0 == v1_3.keyAt(v4_0))) {
                    v4_0++;
                }
                v5_2 = v4_0;
            }
            AB.qv v2_1 = new AB.qv(v5_2, p7, AB.RP.c);
            v0_1.put(p7, v2_1);
            v1_3.put(v5_2, p7);
            ((android.util.SparseBooleanArray) this.d).put(v5_2, 1);
            ((AB.sv) this.e).m(v2_1);
            v1_1 = v2_1;
        }
        return v1_1;
    }

    public java.io.File v(String p4, String p5)
    {
        java.io.File v1_1 = new java.io.File(((java.io.File) this.c), p4);
        v1_1.mkdirs();
        return new java.io.File(v1_1, p5);
    }

    public android.content.res.ColorStateList x(android.content.Context p9, int p10)
    {
        if (p10 != 2131230744) {
            if (p10 != 2131230790) {
                if (p10 != 2131230789) {
                    if (p10 != 2131230732) {
                        if (p10 != 2131230726) {
                            if (p10 != 2131230731) {
                                if ((p10 != 2131230785) && (p10 != 2131230786)) {
                                    if (!AB.Ce0.m(p10, ((int[]) this.b))) {
                                        if (!AB.Ce0.m(p10, ((int[]) this.e))) {
                                            if (!AB.Ce0.m(p10, ((int[]) this.f))) {
                                                if (p10 != 2131230782) {
                                                    return 0;
                                                } else {
                                                    return AB.rO.b0(p9, 2131099670);
                                                }
                                            } else {
                                                return AB.rO.b0(p9, 2131099667);
                                            }
                                        } else {
                                            return AB.rO.b0(p9, 2131099668);
                                        }
                                    } else {
                                        return AB.T72.d(p9, 2130968710);
                                    }
                                } else {
                                    return AB.rO.b0(p9, 2131099671);
                                }
                            } else {
                                return AB.Ce0.p(p9, AB.T72.c(p9, 2130968705));
                            }
                        } else {
                            return AB.Ce0.p(p9, 0);
                        }
                    } else {
                        return AB.Ce0.p(p9, AB.T72.c(p9, 2130968707));
                    }
                } else {
                    int v0_17 = new int[][3];
                    int v10_13 = new int[3];
                    int v3_0 = AB.T72.d(p9, 2130968715);
                    if ((v3_0 == 0) || (!v3_0.isStateful())) {
                        v0_17[0] = AB.T72.b;
                        v10_13[0] = AB.T72.b(p9, 2130968715);
                        v0_17[1] = AB.T72.e;
                        v10_13[1] = AB.T72.c(p9, 2130968708);
                        v0_17[2] = AB.T72.f;
                        v10_13[2] = AB.T72.c(p9, 2130968715);
                    } else {
                        int v2_2 = AB.T72.b;
                        v0_17[0] = v2_2;
                        v10_13[0] = v3_0.getColorForState(v2_2, 0);
                        v0_17[1] = AB.T72.e;
                        v10_13[1] = AB.T72.c(p9, 2130968708);
                        v0_17[2] = AB.T72.f;
                        v10_13[2] = v3_0.getDefaultColor();
                    }
                    return new android.content.res.ColorStateList(v0_17, v10_13);
                }
            } else {
                return AB.rO.b0(p9, 2131099672);
            }
        } else {
            return AB.rO.b0(p9, 2131099669);
        }
    }

    public void y(long p3)
    {
        AB.sv v0_1 = ((AB.sv) this.e);
        v0_1.h(p3);
        java.util.HashMap v1_3 = ((AB.sv) this.f);
        if (v1_3 != null) {
            v1_3.h(p3);
        }
        android.util.SparseArray v4_0 = ((android.util.SparseArray) this.b);
        java.util.HashMap v1_1 = ((java.util.HashMap) this.a);
        if (v0_1.f()) {
            v0_1.j(v1_1, v4_0);
        } else {
            int v3_2 = ((AB.sv) this.f);
            if ((v3_2 == 0) || (!v3_2.f())) {
            } else {
                ((AB.sv) this.f).j(v1_1, v4_0);
                v0_1.e(v1_1);
            }
        }
        int v3_7 = ((AB.sv) this.f);
        if (v3_7 != 0) {
            v3_7.o();
            this.f = 0;
        }
        return;
    }

    public declared_synchronized String z()
    {
        String v0_8 = AB.Le0.f0(((java.io.File) this.a), "install_identifier");
        String v2_0 = 0;
        if (!v0_8.isFile()) {
            v0_8 = 0;
        } else {
        }
        if (v0_8 != null) {
            String v0_2 = this.I(v0_8);
            if (v0_2 != null) {
                String v0_4 = AB.r22.U0(v0_2).toString();
                if ((v0_4 != null) && (!AB.r22.s0(v0_4))) {
                    v2_0 = v0_4;
                }
            }
        }
        if (v2_0 == null) {
            String v0_6 = java.util.UUID.randomUUID().toString();
            AB.uw0.H(v0_6, "toString(...)");
            this.R(AB.Le0.f0(((java.io.File) this.a), "install_identifier"), v0_6);
            return v0_6;
        } else {
            return v2_0;
        }
    }
}
