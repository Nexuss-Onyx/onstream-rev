// class: LAB/gu;
// dex: classes2.dex
// decompiled with androguard 4.1.4 DecompilerDAD

package AB;
public final class gu {
    public final synthetic int a;
    public boolean b;
    public boolean c;
    public Object d;
    public Object e;

    public gu()
    {
        this.a = 1;
        return;
    }

    public gu(android.content.Context p1, android.os.Looper p2, AB.K42 p3, int p4)
    {
        this.a = p4;
        switch (p4) {
            case 3:
                this.d = new AB.Hh2(p1.getApplicationContext());
                this.e = p3.a(p2, 0);
                return;
            default:
                this.d = new AB.Hh2(p1.getApplicationContext());
                this.e = p3.a(p2, 0);
                return;
        }
    }

    public gu(String p5, boolean p6, boolean p7)
    {
        this.a = 0;
        this.b = p6;
        this.c = p7;
        boolean v6_3 = AB.Eu.s("https://test-api.filmdoos.com");
        if (!v6_3) {
            throw new IllegalArgumentException("Required value was null.");
        } else {
            this.d = v6_3;
            boolean v1_1 = AB.Eu.s("https://api.filmdoos.com");
            if (!v1_1) {
                throw new IllegalArgumentException("Required value was null.");
            } else {
                int v5_5 = AB.Eu.s(p5);
                if ((v5_5 == 0) || ((!v5_5.j) || ((!v5_5.b().equals("/")) || ((v5_5.g() != null) || ((v5_5.h != null) || ((v5_5.b.length() != 0) || ((v5_5.c.length() != 0) || ((!AB.gu.c(v5_5, v1_1)) && ((!p7) || (!AB.gu.c(v5_5, v6_3))))))))))) {
                    v5_5 = 0;
                }
                this.e = v5_5;
                return;
            }
        }
    }

    public static boolean c(AB.Js0 p2, AB.Js0 p3)
    {
        if ((!AB.uw0.A(p2.a, p3.a)) || ((!AB.uw0.A(p2.d, p3.d)) || ((p2.e != p3.e) || ((p3.b.length() != 0) || (p3.c.length() != 0))))) {
            int v2_6 = 0;
        } else {
            v2_6 = 1;
        }
        return v2_6;
    }

    public boolean a(AB.Js0 p6, String p7)
    {
        AB.uw0.I(p7, "method");
        int v1 = 0;
        if (this.b) {
            boolean v0_6 = ((AB.Js0) this.e);
            if ((v0_6) && (AB.gu.c(v0_6, p6) == 1)) {
                int v6_3;
                boolean v0_1 = p6.b();
                switch (v0_1.hashCode()) {
                    case -1869415441:
                        if (v0_1.equals("/wefeed-mobile-bff/subject-api/bottom-tab")) {
                            v6_3 = p7.equals("GET");
                        } else {
                            v6_3 = 0;
                        }
                        break;
                    case -341786333:
                        if (v0_1.equals("/wefeed-mobile-bff/tab-operating")) {
                        }
                        break;
                    case 1627096956:
                        if (v0_1.equals("/wefeed-mobile-bff/feedback/submit")) {
                            if ((!p7.equals("POST")) || ((!this.c) || (!AB.gu.c(((AB.Js0) this.d), p6)))) {
                            } else {
                                v6_3 = 1;
                            }
                        }
                        break;
                    case 1680037221:
                        if (v0_1.equals("/wefeed-mobile-bff/feedback/upload")) {
                        }
                        break;
                    case 1850294314:
                        if (v0_1.equals("/wefeed-mobile-bff/subject-api/trending/v2")) {
                            v6_3 = p7.equals("POST");
                        }
                        break;
                    default:
                }
                if (v6_3 != 0) {
                    v1 = 1;
                }
            }
        }
        return v1;
    }

    public void b()
    {
        this.d = 0;
        this.c = 0;
        this.e = 0;
        this.b = 0;
        return;
    }

    public void d(boolean p4)
    {
        switch (this.a) {
            case 2:
                if (this.b != p4) {
                    this.b = p4;
                    ((AB.N42) this.e).d(new AB.nl2(0, this, p4, this.c));
                }
                return;
            default:
                if (this.b != p4) {
                    this.b = p4;
                    ((AB.N42) this.e).d(new AB.nl2(1, this, p4, this.c));
                }
                return;
        }
    }

    public void e(boolean p3)
    {
        switch (this.a) {
            case 2:
                if (this.c != p3) {
                    this.c = p3;
                    if (this.b) {
                        ((AB.N42) this.e).d(new AB.el(1, this, p3));
                    }
                }
                return;
            default:
                if (this.c != p3) {
                    this.c = p3;
                    if (this.b) {
                        ((AB.N42) this.e).d(new AB.el(2, this, p3));
                    }
                }
                return;
        }
    }
}
