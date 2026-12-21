// class: LAB/ez0;
// dex: classes2.dex
// decompiled with androguard 4.1.4 DecompilerDAD

package AB;
public final class ez0 implements AB.vO0 {
    public final AB.iK1 a;
    public final AB.qi b;
    public final AB.Ni1 c;
    public final AB.iK1 d;
    public final AB.yj1 e;
    public final AB.eR f;
    public final androidx.media3.exoplayer.hls.HlsMediaSource$Factory g;
    public final androidx.media3.exoplayer.hls.HlsMediaSource$Factory h;
    public final boolean i;

    public ez0(AB.QK p1, AB.iK1 p2, boolean p3, AB.qi p4, AB.Ni1 p5, AB.iK1 p6, AB.yj1 p7)
    {
        this.a = p2;
        this.b = p4;
        this.c = p5;
        this.d = p6;
        this.e = p7;
        this.f = new AB.eR(p1, new AB.tv1());
        int v2_2 = new androidx.media3.exoplayer.hls.HlsMediaSource$Factory(p1);
        v2_2.e = new AB.lQ(14, 0);
        this.g = v2_2;
        this.h = new androidx.media3.exoplayer.hls.HlsMediaSource$Factory(p1);
        this.i = p3;
        this.d(new AB.vj1(1, 0));
        return;
    }

    public final AB.op c(AB.xN0 p27)
    {
        AB.uw0.I(p27, "mediaItem");
        androidx.media3.exoplayer.hls.HlsMediaSource$Factory v3_0 = "";
        int v4_0 = 0;
        int v5_1 = p27.b;
        AB.Ni1 v6 = this.c;
        if (v6 != null) {
            AB.We0 v7_3;
            if (v5_1 == 0) {
                v7_3 = 0;
            } else {
                AB.We0 v7_0 = v5_1.a;
                if (v7_0 == null) {
                } else {
                    v7_3 = v7_0.toString();
                }
            }
            if (v7_3 == null) {
                v7_3 = "";
            }
            int v8_0;
            if (v5_1 == 0) {
                v8_0 = 0;
            } else {
                v8_0 = v5_1.f;
            }
            if (v8_0 == 0) {
                v8_0 = 0;
            }
            int v8_1;
            if (v8_0 == 0) {
                v8_1 = 1;
            } else {
                v8_1 = v8_0.a;
            }
            v6.a(v7_3, v8_1);
        }
        AB.We0 v7_2;
        this.d.g();
        AB.We0 v7_5 = this.e;
        if (v7_5 == null) {
            v7_2 = 0;
        } else {
            int v8_3;
            if (v5_1 == 0) {
                v8_3 = 0;
            } else {
                int v8_2 = v5_1.a;
                if (v8_2 == 0) {
                } else {
                    v8_3 = v8_2.toString();
                }
            }
            if (v8_3 == 0) {
                v8_3 = "";
            }
            v7_2 = v7_5.a(v8_3);
        }
        int v8_4;
        if (v5_1 == 0) {
            v8_4 = 0;
        } else {
            v8_4 = v5_1.f;
        }
        if (v8_4 == 0) {
            v8_4 = 0;
        }
        int v8_6;
        if (v8_4 == 0) {
            v8_6 = 0;
        } else {
            int v8_5 = v8_4.b;
            if (v8_5 == 0) {
            } else {
                int v22;
                AB.tN0 v9_1 = new AB.Ff0();
                new AB.lQ(17);
                java.util.List v16 = java.util.Collections.emptyList();
                AB.sN0 v10_2 = new AB.sN0();
                android.net.Uri v13 = android.net.Uri.parse(v8_5);
                if (v13 == null) {
                    v22 = 0;
                } else {
                    int v8_7 = new AB.uN0;
                    v8_7(v13, "audio/mp4", 0, v16, 0, AB.qA1.e, 0, -9223372036854775807);
                    v22 = v8_7;
                }
                v8_6 = new AB.xN0;
                v8_6("", new AB.rN0(v9_1), v22, new AB.tN0(v10_2), AB.BN0.B, AB.vN0.a);
            }
        }
        AB.tN0 v9_4 = this.f;
        if (v8_6 == 0) {
            if ((!this.i) || ((v5_1 == 0) || (AB.Rh2.J(v5_1.a, v5_1.b) != 2))) {
                if (v5_1 != 0) {
                    androidx.media3.exoplayer.hls.HlsMediaSource$Factory v2_9 = v5_1.a;
                    if (v2_9 != null) {
                        v4_0 = v2_9.toString();
                    }
                }
                if (v4_0 != 0) {
                    v3_0 = v4_0;
                }
                if (!AB.wu2.a0(v3_0)) {
                    AB.op v1_1 = v9_4.c(p27);
                    AB.uw0.F(v1_1);
                } else {
                    v1_1 = this.g.g(p27);
                }
            } else {
                if (v7_2 == null) {
                    v7_2 = new AB.We0(17);
                }
                androidx.media3.exoplayer.hls.HlsMediaSource$Factory v3_2 = this.a;
                int v4_1 = this.b;
                androidx.media3.exoplayer.hls.HlsMediaSource$Factory v2_3 = new AB.Zm();
                v2_3.a = v3_2;
                v2_3.b = v6;
                v2_3.c = v4_1;
                v2_3.d = v7_2;
                v2_3.e = new AB.lQ(14, 0);
                androidx.media3.exoplayer.hls.HlsMediaSource$Factory v3_5 = this.h;
                v3_5.e = v2_3;
                v1_1 = v3_5.g(p27);
            }
            return v1_1;
        } else {
            return new AB.vV0(1, 1, new AB.op[] {v9_4.c(p27), v9_4.c(v8_6)}));
        }
    }

    public final AB.vO0 d(AB.vj1 p2)
    {
        AB.uw0.I(p2, "policy");
        this.f.i(p2);
        androidx.media3.exoplayer.hls.HlsMediaSource$Factory v0_2 = this.g;
        v0_2.getClass();
        v0_2.i = p2;
        androidx.media3.exoplayer.hls.HlsMediaSource$Factory v0_3 = this.h;
        v0_3.getClass();
        v0_3.i = p2;
        return this;
    }

    public final AB.vO0 f(AB.mH p2)
    {
        AB.uw0.I(p2, "provider");
        this.f.h(p2);
        androidx.media3.exoplayer.hls.HlsMediaSource$Factory v0_2 = this.g;
        v0_2.getClass();
        v0_2.h = p2;
        androidx.media3.exoplayer.hls.HlsMediaSource$Factory v0_3 = this.h;
        v0_3.getClass();
        v0_3.h = p2;
        return this;
    }
}
