// class: LAB/QH1;
// dex: classes2.dex
// decompiled with androguard 4.1.4 DecompilerDAD

package AB;
public final class QH1 {
    public final androidx.media3.exoplayer.ExoPlayer a;
    public final boolean b;
    public final int c;
    public final java.util.List d;
    public final int e;

    public QH1(androidx.media3.exoplayer.ExoPlayer p2, boolean p3, int p4, java.util.List p5, int p6)
    {
        AB.uw0.I(p5, "externalSubtitleCues");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p6;
        return;
    }

    public final boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof AB.QH1)) {
                if (AB.uw0.A(this.a, ((AB.QH1) p5).a)) {
                    if (this.b == ((AB.QH1) p5).b) {
                        if (this.c == ((AB.QH1) p5).c) {
                            if (AB.uw0.A(this.d, ((AB.QH1) p5).d)) {
                                if (this.e == ((AB.QH1) p5).e) {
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
        return (Integer.hashCode(this.e) + AB.Xy0.f(AB.Xy0.d(this.c, AB.Xy0.g((this.a.hashCode() * 31), 31, this.b), 31), 31, this.d));
    }

    public final String toString()
    {
        String v0_1 = new StringBuilder("RetainedDetailPlayerSurfaceState(player=");
        v0_1.append(this.a);
        v0_1.append(", isLandscape=");
        v0_1.append(this.b);
        v0_1.append(", resizeMode=");
        v0_1.append(this.c);
        v0_1.append(", externalSubtitleCues=");
        v0_1.append(this.d);
        v0_1.append(", subtitleSizeStep=");
        return AB.Qz.q(v0_1, this.e, ")");
    }
}
