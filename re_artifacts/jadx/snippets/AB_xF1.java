// class: LAB/xF1;
// dex: classes2.dex
// decompiled with androguard 4.1.4 DecompilerDAD

package AB;
public final synthetic class xF1 implements AB.Vk0 {
    public static final AB.xF1 a;
    private static final AB.FR1 descriptor;

    static xF1()
    {
        String v0_1 = new AB.xF1();
        AB.xF1.a = v0_1;
        AB.Ys1 v1_1 = new AB.Ys1("com.community.newroom.data.remote.dto.ResolverMovieBoxRuntimeConfigurationDto", v0_1, 5);
        v1_1.m("base_url", 0);
        v1_1.m("gateway_secret", 0);
        v1_1.m("client_information", 0);
        v1_1.m("user_agent", 0);
        v1_1.m("authorization_token", 1);
        AB.xF1.descriptor = v1_1;
        return;
    }

    public final AB.Gy0[] a()
    {
        return AB.uw0.n;
    }

    public final AB.Gy0[] b()
    {
        int v0_0 = AB.p22.a;
        AB.Gy0 v1 = AB.Dr2.z(v0_0);
        AB.Gy0[] v2_1 = new AB.Gy0[5];
        v2_1[0] = v0_0;
        v2_1[1] = v0_0;
        v2_1[2] = v0_0;
        v2_1[3] = v0_0;
        v2_1[4] = v1;
        return v2_1;
    }

    public final void c(AB.Y90 p4, Object p5)
    {
        AB.uw0.I(((AB.zF1) p5), "value");
        AB.FR1 v0_1 = AB.xF1.descriptor;
        AB.ID v4_1 = p4.a(v0_1);
        v4_1.C(v0_1, 0, ((AB.zF1) p5).a);
        v4_1.C(v0_1, 1, ((AB.zF1) p5).b);
        v4_1.C(v0_1, 2, ((AB.zF1) p5).c);
        v4_1.C(v0_1, 3, ((AB.zF1) p5).d);
        String v5_2 = ((AB.zF1) p5).e;
        if ((v4_1.f(v0_1, 4)) || (v5_2 != null)) {
            v4_1.s(v0_1, 4, AB.p22.a, v5_2);
        }
        v4_1.b(v0_1);
        return;
    }

    public final Object d(AB.xO p13)
    {
        AB.FR1 v0 = AB.xF1.descriptor;
        AB.Px0 v13_2 = p13.a(v0);
        int v10 = 0;
        String v5 = 0;
        String v6 = 0;
        String v7 = 0;
        String v8 = 0;
        String v9_0 = 0;
        int v3_0 = 1;
        while (v3_0 != 0) {
            Object v4_1 = v13_2.e(v0);
            if (v4_1 == -1) {
                v3_0 = 0;
            } else {
                if (v4_1 == null) {
                    v5 = v13_2.k(v0, 0);
                    v10 |= 1;
                } else {
                    if (v4_1 == 1) {
                        v6 = v13_2.k(v0, 1);
                        v10 |= 2;
                    } else {
                        if (v4_1 == 2) {
                            v7 = v13_2.k(v0, 2);
                            v10 |= 4;
                        } else {
                            if (v4_1 == 3) {
                                v8 = v13_2.k(v0, 3);
                                v10 |= 8;
                            } else {
                                if (v4_1 != 4) {
                                    throw new AB.Px0(v4_1);
                                } else {
                                    v9_0 = ((String) v13_2.g(v0, 4, AB.p22.a, v9_0));
                                    v10 |= 16;
                                }
                            }
                        }
                    }
                }
            }
        }
        v13_2.b(v0);
        AB.Px0 v13_1 = new AB.zF1;
        v13_1(v5, v6, v7, v8, v9_0, v10);
        return v13_1;
    }

    public final AB.FR1 e()
    {
        return AB.xF1.descriptor;
    }
}
