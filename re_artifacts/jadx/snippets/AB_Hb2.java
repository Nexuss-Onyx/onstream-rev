// class: LAB/Hb2;
// dex: classes2.dex
// decompiled with androguard 4.1.4 DecompilerDAD

package AB;
public final class Hb2 implements AB.eK1, AB.aP1 {
    public int a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;

    public Hb2(AB.eK1 p3)
    {
        AB.uw0.I(p3, "source");
        this.b = p3;
        this.c = new java.util.ArrayList();
        this.d = new AB.Lv2(16, 0);
        return;
    }

    public Hb2(AB.kO p2, AB.m7 p3, String p4, String p5)
    {
        this.a = 1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        return;
    }

    public Hb2(String p20, String p21)
    {
        int[] v3_3;
        int v1_2 = android.opengl.GLES20.glCreateProgram();
        this.a = v1_2;
        AB.Ju2.y();
        AB.Hb2.d(v1_2, 35633, p20);
        AB.Hb2.d(v1_2, 35632, p21);
        android.opengl.GLES20.glLinkProgram(v1_2);
        int v2_0 = 0;
        int[] v3_1 = new int[] {0});
        android.opengl.GLES20.glGetProgramiv(v1_2, 35714, v3_1, 0);
        int v4_4 = 1;
        if (v3_1[0] != 1) {
            v3_3 = 0;
        } else {
            v3_3 = 1;
        }
        AB.PP v5_5 = new StringBuilder("Unable to link shader program: \n");
        v5_5.append(android.opengl.GLES20.glGetProgramInfoLog(v1_2));
        AB.Ju2.z(v5_5.toString(), v3_3);
        android.opengl.GLES20.glUseProgram(v1_2);
        this.d = new java.util.HashMap();
        int[] v3_6 = new int[1];
        android.opengl.GLES20.glGetProgramiv(v1_2, 35721, v3_6, 0);
        int v1_4 = new AB.lQ[v3_6[0]];
        this.b = v1_4;
        int v1_1 = 0;
        while (v1_1 < v3_6[0]) {
            int v15_0 = this.a;
            AB.PP v5_0 = new int[v4_4];
            android.opengl.GLES20.glGetProgramiv(v15_0, 35722, v5_0, 0);
            int v14_0 = v5_0[0];
            int v13_0 = new byte[v14_0];
            int v8_0 = new int[v4_4];
            int v10_0 = new int[v4_4];
            int v12_0 = new int[v4_4];
            int v20_1 = v13_0;
            int v4_0 = v14_0;
            int v18 = v15_0;
            android.opengl.GLES20.glGetActiveAttrib(v15_0, v1_1, v14_0, v8_0, 0, v10_0, 0, v12_0, 0, v20_1, 0);
            int v14_2 = 0;
            while (v14_2 < v4_0) {
                java.util.HashMap v6_6 = v20_1;
                if (v6_6[v14_2] != null) {
                    v14_2++;
                    v20_1 = v6_6;
                }
                AB.PP v5_3 = new String(v6_6, 0, v14_2);
                android.opengl.GLES20.glGetAttribLocation(v18, v5_3);
                int v4_3 = new AB.lQ(12, 0);
                ((AB.lQ[]) this.b)[v1_1] = v4_3;
                ((java.util.HashMap) this.d).put(v5_3, v4_3);
                v1_1++;
                v4_4 = 1;
            }
            v6_6 = v20_1;
            v14_2 = v4_0;
        }
        this.e = new java.util.HashMap();
        int[] v3_7 = new int[1];
        android.opengl.GLES20.glGetProgramiv(this.a, 35718, v3_7, 0);
        int v1_10 = new AB.PP[v3_7[0]];
        this.c = v1_10;
        int v1_0 = 0;
        while (v1_0 < v3_7[v2_0]) {
            int v15_2 = this.a;
            int v4_8 = new int[1];
            android.opengl.GLES20.glGetProgramiv(v15_2, 35719, v4_8, v2_0);
            int[] v11_1 = new int[1];
            int v13_2 = v4_8[v2_0];
            int v12_1 = new byte[v13_2];
            int v7_3 = new int[1];
            int[] v9_1 = new int[1];
            int v20_2 = v12_1;
            int v2_2 = v13_2;
            android.opengl.GLES20.glGetActiveUniform(v15_2, v1_0, v13_2, v7_3, 0, v9_1, 0, v11_1, 0, v20_2, 0);
            int v13_4 = 0;
            while (v13_4 < v2_2) {
                AB.PP v5_11 = v20_2;
                if (v5_11[v13_4] != null) {
                    v13_4++;
                    v20_2 = v5_11;
                }
                v2_0 = 0;
                int v4_11 = new String(v5_11, 0, v13_4);
                android.opengl.GLES20.glGetUniformLocation(v15_2, v4_11);
                AB.PP v5_13 = new AB.PP();
                ((AB.PP[]) this.c)[v1_0] = v5_13;
                ((java.util.HashMap) this.e).put(v4_11, v5_13);
                v1_0++;
            }
            v5_11 = v20_2;
            v13_4 = v2_2;
        }
        AB.Ju2.y();
        return;
    }

    public Hb2(AB.dB1[] p3, AB.pc0[] p4, AB.Jb2 p5, AB.kK0 p6)
    {
        int v0_1;
        if (p3.length != p4.length) {
            v0_1 = 0;
        } else {
            v0_1 = 1;
        }
        AB.rO.F(v0_1);
        this.b = p3;
        this.c = ((AB.pc0[]) p4.clone());
        this.d = p5;
        this.e = p6;
        this.a = p3.length;
        return;
    }

    public static void d(int p3, int p4, String p5)
    {
        int v4_1 = android.opengl.GLES20.glCreateShader(p4);
        android.opengl.GLES20.glShaderSource(v4_1, p5);
        android.opengl.GLES20.glCompileShader(v4_1);
        int v0 = 0;
        StringBuilder v1_2 = new int[] {0});
        android.opengl.GLES20.glGetShaderiv(v4_1, 35713, v1_2, 0);
        if (v1_2[0] == 1) {
            v0 = 1;
        }
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append(android.opengl.GLES20.glGetShaderInfoLog(v4_1));
        v1_1.append(", source: \n");
        v1_1.append(p5);
        AB.Ju2.z(v1_1.toString(), v0);
        android.opengl.GLES20.glAttachShader(p3, v4_1);
        android.opengl.GLES20.glDeleteShader(v4_1);
        AB.Ju2.y();
        return;
    }

    public static void f(String p7)
    {
        try {
            if (!p7.equalsIgnoreCase(":memory:")) {
                int v0_2 = (p7.length() - 1);
                int v3 = 0;
                int v4 = 0;
                while (v3 <= v0_2) {
                    int v5_0;
                    if (v4 != 0) {
                        v5_0 = v0_2;
                    } else {
                        v5_0 = v3;
                    }
                    int v5_3;
                    if (AB.uw0.L(p7.charAt(v5_0), 32) > 0) {
                        v5_3 = 0;
                    } else {
                        v5_3 = 1;
                    }
                    if (v4 != 0) {
                        if (v5_3 == 0) {
                            break;
                        }
                        v0_2--;
                    } else {
                        if (v5_3 != 0) {
                            v3++;
                        } else {
                            v4 = 1;
                        }
                    }
                }
                if (p7.subSequence(v3, (v0_2 + 1)).toString().length() != 0) {
                    android.database.sqlite.SQLiteDatabase.deleteDatabase(new java.io.File(p7));
                }
            }
        } catch (Exception) {
        }
        return;
    }

    public void a(AB.jg1 p36)
    {
        if (p36.x() == 2) {
            String v4_12;
            AB.we2 v2_2 = ((AB.we2) this.e);
            String v4_27 = v2_2.a;
            int v6_0 = 0;
            int v7_0 = v2_2.c;
            if ((v4_27 != 1) && ((v4_27 != 2) && (v2_2.n != 1))) {
                v4_12 = new AB.xa2(((AB.xa2) v7_0.get(0)).d());
                v7_0.add(v4_12);
            } else {
                v4_12 = ((AB.xa2) v7_0.get(0));
            }
            if ((p36.x() & 128) != 0) {
                p36.K(1);
                int v7_6 = p36.D();
                int v8_8 = 3;
                p36.K(3);
                java.util.ArrayList v9_10 = ((AB.mx) this.b);
                p36.i(((byte[]) v9_10.b), 0, 2);
                v9_10.s(0);
                v9_10.v(3);
                v2_2.t = v9_10.i(13);
                p36.i(((byte[]) v9_10.b), 0, 2);
                v9_10.s(0);
                v9_10.v(4);
                p36.K(v9_10.i(12));
                AB.Tk v13_1 = v2_2.f;
                int v14 = v2_2.a;
                if ((v14 == 2) && (v2_2.r == null)) {
                    int v3_15 = new AB.Dz2;
                    v3_15(21, 0, 0, 0, AB.Rh2.c);
                    int v3_16 = v13_1.e(21, v3_15);
                    v2_2.r = v3_16;
                    if (v3_16 != 0) {
                        v3_16.b(v4_12, v2_2.m, new AB.ye2(v7_6, 21, 8192));
                    }
                }
                int v3_5 = ((android.util.SparseArray) this.c);
                v3_5.clear();
                AB.ye2 v11_7 = ((android.util.SparseIntArray) this.d);
                v11_7.clear();
                int v12_1 = p36.a();
                while(true) {
                    android.util.SparseBooleanArray v15_1 = v2_2.i;
                    if (v12_1 <= 0) {
                        break;
                    }
                    p36.i(((byte[]) v9_10.b), v6_0, 5);
                    v9_10.s(v6_0);
                    int v5_5 = v9_10.i(8);
                    v9_10.v(v8_8);
                    int v8_1 = v9_10.i(13);
                    v9_10.v(4);
                    int v16_0 = v9_10.i(12);
                    int v6_8 = p36.b;
                    int v10_2 = (v6_8 + v16_0);
                    int v23 = -1;
                    String v26 = 0;
                    java.util.ArrayList v28 = 0;
                    int v27 = 0;
                    AB.mx v22_1 = v9_10;
                    while (p36.b < v10_2) {
                        java.util.ArrayList v9_3 = p36.x();
                        AB.ze2 v0_8 = (p36.b + p36.x());
                        if (v0_8 > v10_2) {
                            break;
                        }
                        int v17_0;
                        int v31_1;
                        int v32_0;
                        int v30_1 = v4_12;
                        if (v9_3 != 5) {
                            if (v9_3 != 106) {
                                if (v9_3 != 122) {
                                    if (v9_3 != 127) {
                                        if (v9_3 != 123) {
                                            if (v9_3 != 10) {
                                                if (v9_3 != 89) {
                                                    v17_0 = v3_5;
                                                    v31_1 = v7_6;
                                                    v32_0 = v8_1;
                                                    if (v9_3 == 111) {
                                                        v23 = 257;
                                                    }
                                                } else {
                                                    java.util.ArrayList v9_5 = new java.util.ArrayList();
                                                    while (p36.b < v0_8) {
                                                        int v31_2 = v7_6;
                                                        String v4_15 = p36.v(3, java.nio.charset.StandardCharsets.UTF_8).trim();
                                                        p36.x();
                                                        int v17_1 = v3_5;
                                                        int v3_4 = new byte[4];
                                                        int v32_1 = v8_1;
                                                        p36.i(v3_4, 0, 4);
                                                        v9_5.add(new AB.xe2(v4_15, v3_4));
                                                        v3_5 = v17_1;
                                                        v7_6 = v31_2;
                                                        v8_1 = v32_1;
                                                    }
                                                    v17_0 = v3_5;
                                                    v31_1 = v7_6;
                                                    v32_0 = v8_1;
                                                    v28 = v9_5;
                                                    v23 = 89;
                                                }
                                            } else {
                                                String v4_18 = p36.v(3, java.nio.charset.StandardCharsets.UTF_8).trim();
                                                v27 = p36.x();
                                                v17_0 = v3_5;
                                                v26 = v4_18;
                                                v31_1 = v7_6;
                                                v32_0 = v8_1;
                                            }
                                        } else {
                                            v17_0 = v3_5;
                                            v23 = 138;
                                        }
                                    } else {
                                        String v4_21 = p36.x();
                                        if (v4_21 != 21) {
                                            if (v4_21 != 14) {
                                                if (v4_21 != 33) {
                                                    v17_0 = v3_5;
                                                } else {
                                                    v23 = 139;
                                                }
                                            } else {
                                                v23 = 136;
                                            }
                                        } else {
                                            v23 = 172;
                                        }
                                    }
                                } else {
                                    v17_0 = v3_5;
                                    v31_1 = v7_6;
                                    v32_0 = v8_1;
                                    v23 = 135;
                                }
                            } else {
                                v17_0 = v3_5;
                                v31_1 = v7_6;
                                v32_0 = v8_1;
                                v23 = 129;
                            }
                        } else {
                            int v31_3 = p36.z();
                            if (v31_3 != 1094921523) {
                                if (v31_3 != 1161904947) {
                                    if (v31_3 != 1094921524) {
                                        if (v31_3 != 1212503619) {
                                        } else {
                                            v23 = 36;
                                        }
                                    }
                                } else {
                                    v23 = 135;
                                }
                            } else {
                                v23 = 129;
                            }
                        }
                        p36.K((v0_8 - p36.b));
                        v3_5 = v17_0;
                        v4_12 = v30_1;
                        v7_6 = v31_1;
                        v8_1 = v32_0;
                    }
                    int v17_2 = v3_5;
                    int v30_2 = v4_12;
                    int v31_4 = v7_6;
                    int v32_2 = v8_1;
                    p36.J(v10_2);
                    AB.ze2 v0_10 = new AB.Dz2;
                    v0_10(v23, v26, v27, v28, java.util.Arrays.copyOfRange(p36.a, v6_8, v10_2));
                    if ((v5_5 == 6) || (v5_5 == 5)) {
                        v5_5 = v23;
                    }
                    String v4_26;
                    v12_1 -= (v16_0 + 5);
                    if (v14 != 2) {
                        v4_26 = v32_2;
                    } else {
                        v4_26 = v5_5;
                    }
                    int v6_10;
                    if (!v15_1.get(v4_26)) {
                        AB.ze2 v0_11;
                        v6_10 = 21;
                        if ((v14 != 2) || (v5_5 != 21)) {
                            v0_11 = v13_1.e(v5_5, v0_10);
                        } else {
                            v0_11 = v2_2.r;
                        }
                        int v3_11;
                        if (v14 != 2) {
                            v3_11 = v32_2;
                        } else {
                            v3_11 = v32_2;
                            if (v3_11 >= v11_7.get(v4_26, 8192)) {
                                v3_5 = v17_2;
                                int v5 = v6_10;
                                v9_10 = v22_1;
                                v4_12 = v30_2;
                                v7_6 = v31_4;
                                v6_0 = 0;
                                v8_8 = 3;
                            }
                        }
                        v11_7.put(v4_26, v3_11);
                        v3_5 = v17_2;
                        v3_5.put(v4_26, v0_11);
                    } else {
                        v3_5 = v17_2;
                        v6_10 = 21;
                    }
                }
                int v30_0 = v4_12;
                int v31_0 = v7_6;
                AB.ze2 v0_12 = v11_7.size();
                int v8_0 = 0;
                while(true) {
                    android.util.SparseArray v1_1 = v2_2.h;
                    if (v8_0 >= v0_12) {
                        break;
                    }
                    String v4_1;
                    int v10_0;
                    String v4_0 = v11_7.keyAt(v8_0);
                    int v5_1 = v11_7.valueAt(v8_0);
                    v15_1.put(v4_0, 1);
                    v2_2.j.put(v5_1, 1);
                    int v6_4 = ((AB.ze2) v3_5.valueAt(v8_0));
                    if (v6_4 == 0) {
                        v4_1 = v30_0;
                        v10_0 = v31_0;
                    } else {
                        if (v6_4 == v2_2.r) {
                            v4_1 = v30_0;
                            v10_0 = v31_0;
                        } else {
                            v10_0 = v31_0;
                            v4_1 = v30_0;
                            v6_4.b(v4_1, v2_2.m, new AB.ye2(v10_0, v4_0, 8192));
                        }
                        v1_1.put(v5_1, v6_4);
                    }
                    v8_0++;
                    v30_0 = v4_1;
                    v31_0 = v10_0;
                }
                if (v14 != 2) {
                    int v6_1;
                    v1_1.remove(this.a);
                    if (v14 != 1) {
                        v6_1 = (v2_2.n - 1);
                    } else {
                        v6_1 = 0;
                    }
                    v2_2.n = v6_1;
                    if (v6_1 == 0) {
                        v2_2.m.endTracks();
                        v2_2.o = 1;
                    }
                } else {
                    if (!v2_2.o) {
                        v2_2.m.endTracks();
                        v2_2.n = 0;
                        v2_2.o = 1;
                    }
                }
                return;
            } else {
                return;
            }
        } else {
            return;
        }
    }

    public void b(AB.xa2 p1, AB.zc0 p2, AB.ye2 p3)
    {
        return;
    }

    public int c(AB.Lv2 p17, AB.DO p18, int p19)
    {
        AB.uw0.I(p17, "holder");
        AB.uw0.I(p18, "buffer");
        boolean v4_5 = ((java.util.ArrayList) this.c);
        int v8_1 = 0;
        if (this.a >= v4_5.size()) {
            AB.rj0 v3_3 = new AB.Lv2(16, 0);
            int[] v5_7 = new AB.Yr1(((AB.Lv2) this.d));
            int[] v9_7 = ((AB.eK1) this.b).c(v3_3, v5_7, 0);
            if (v9_7 == -5) {
                this.d = v3_3;
                this.e = v3_3;
                p17.c = ((AB.rj0) v3_3.c);
                p17.b = ((AB.y60) v3_3.b);
                return v9_7;
            } else {
                if (v9_7 == -4) {
                    v4_5.add(v5_7);
                } else {
                    return v9_7;
                }
            }
        }
        AB.rj0 v3_7 = ((AB.Yr1) v4_5.get(this.a));
        boolean v4_0 = v3_7.i;
        if ((((AB.rj0) v4_0.c) == null) || ((((AB.Lv2) this.e) == v4_0) && (((p19 & 2) == 0) || (v3_7.isEndOfStream())))) {
            IllegalStateException v1_13;
            if ((p19 & 4) == 0) {
                v1_13 = 0;
            } else {
                v1_13 = 1;
            }
            p18.clear();
            int[] v5_4 = 0;
            while (v8_1 < 32) {
                AB.vJ v7_2 = (1 << v8_1);
                if (v3_7.getFlag(v7_2)) {
                    v5_4 |= v7_2;
                }
                v8_1++;
            }
            p18.setFlags(v5_4);
            p18.e = v3_7.e;
            p18.d = v3_7.d;
            if (v1_13 == null) {
                IllegalStateException v1_14 = v3_7.c;
                if (v1_14 != null) {
                    IllegalStateException v1_15 = v1_14.duplicate();
                    if (v1_15 != null) {
                        v1_15.flip();
                        p18.b(v1_15.remaining());
                        int[] v5_14 = p18.c;
                        if (v5_14 != null) {
                            v5_14.put(v1_15);
                        }
                    }
                }
                IllegalStateException v1_16 = v3_7.f;
                if (v1_16 != null) {
                    IllegalStateException v1_17 = v1_16.duplicate();
                    if (v1_17 != null) {
                        v1_17.flip();
                        int[] v5_15 = v1_17.remaining();
                        AB.vJ v7_5 = p18.f;
                        if ((v7_5 != null) && (v7_5.capacity() >= v5_15)) {
                            p18.f.clear();
                        } else {
                            p18.f = java.nio.ByteBuffer.allocate(v5_15);
                        }
                        int[] v5_0 = p18.f;
                        if (v5_0 != null) {
                            v5_0.put(v1_17);
                        }
                    }
                }
                if (v3_7.getFlag(1073741824)) {
                    IllegalStateException v1_3 = v3_7.b;
                    int v8_0 = v1_3.f;
                    int[] v5_2 = v1_3.d;
                    if (v5_2 == null) {
                        v5_2 = new int[v8_0];
                    }
                    int[] v5_3 = v1_3.e;
                    if (v5_3 == null) {
                        v5_3 = new int[v8_0];
                    }
                    byte[] v11 = v1_3.b;
                    if (v11 == null) {
                        throw new IllegalStateException("Encrypted subtitles require a key");
                    } else {
                        byte[] v12 = v1_3.a;
                        if (v12 == null) {
                            throw new IllegalStateException("Encrypted subtitles require an initialization vector");
                        } else {
                            p18.b.a(v8_0, v5_2, v5_3, v11, v12, v1_3.c, v1_3.g, v1_3.h);
                        }
                    }
                }
            }
            if (((p19 & 1) == 0) && (!v3_7.isEndOfStream())) {
                this.a = (this.a + 1);
            }
            return -4;
        } else {
            String v2_2 = v3_7.i;
            this.e = v2_2;
            p17.c = ((AB.rj0) v2_2.c);
            p17.b = ((AB.y60) v2_2.b);
            return -5;
        }
    }

    public AB.vn e()
    {
        AB.vn v6 = new AB.vn;
        v6(((String) this.b), ((String) this.c), ((String) this.d), ((AB.Tn) this.e), this.a);
        return v6;
    }

    public int g(String p2)
    {
        int v2_1 = android.opengl.GLES20.glGetAttribLocation(this.a, p2);
        android.opengl.GLES20.glEnableVertexAttribArray(v2_1);
        AB.Ju2.y();
        return v2_1;
    }

    public boolean h()
    {
        int v0_2;
        java.util.ArrayList v1_1 = ((java.util.ArrayList) this.c);
        if ((this.a >= v1_1.size()) || (((AB.Yr1) v1_1.get(this.a)).isEndOfStream())) {
            v0_2 = 0;
        } else {
            v0_2 = 1;
        }
        return v0_2;
    }

    public boolean i(AB.Hb2 p4, int p5)
    {
        int v0 = 0;
        if (p4) {
            if ((java.util.Objects.equals(((AB.dB1[]) this.b)[p5], ((AB.dB1[]) p4.b)[p5])) && (java.util.Objects.equals(((AB.pc0[]) this.c)[p5], ((AB.pc0[]) p4.c)[p5]))) {
                v0 = 1;
            }
            return v0;
        } else {
            return 0;
        }
    }

    public boolean isReady()
    {
        if ((!this.h()) && (!((AB.eK1) this.b).isReady())) {
            int v0_4 = 0;
        } else {
            v0_4 = 1;
        }
        return v0_4;
    }

    public boolean j(int p2)
    {
        int v2_2;
        if (((AB.dB1[]) this.b)[p2] == null) {
            v2_2 = 0;
        } else {
            v2_2 = 1;
        }
        return v2_2;
    }

    public void k(AB.lk0 p1)
    {
        return;
    }

    public void l(AB.lk0 p5)
    {
        boolean v0_4 = ((java.io.Closeable) p5.t("SELECT count(*) FROM sqlite_master WHERE name != \'android_metadata\'"));
        try {
            String v1_6 = ((android.database.Cursor) v0_4);
            int v3 = 0;
        } catch (ClassCastException v5_1) {
            try {
                throw v5_1;
            } catch (String v1_0) {
                AB.uw0.K(v0_4, v5_1);
                throw v1_0;
            }
        }
        if ((v1_6.moveToFirst()) && (v1_6.getInt(0) == 0)) {
            v3 = 1;
        }
        AB.uw0.K(v0_4, 0);
        boolean v0_3 = ((AB.m7) this.c);
        v0_3.g(p5);
        if (v3 == 0) {
            String v1_3 = v0_3.n(p5);
            if (!v1_3.b) {
                boolean v0_6 = new StringBuilder("Pre-packaged database has an invalid schema: ");
                v0_6.append(v1_3.a);
                throw new IllegalStateException(v0_6.toString());
            }
        }
        this.t(p5);
        switch (v0_3.a) {
            case 0:
                ClassCastException v5_7 = ((com.community.newroom.analytics.sdk.queue.AnalyticsDatabase_Impl) v0_3.b).f;
                if (v5_7 == null) {
                } else {
                    ClassCastException v5_8 = v5_7.iterator();
                    if (v5_8.hasNext()) {
                        v5_8.next().getClass();
                        throw new ClassCastException();
                    } else {
                    }
                }
                break;
            default:
                ClassCastException v5_14 = ((com.community.newroom.data.local.DownloadMetadataDatabase_Impl) v0_3.b).f;
                if (v5_14 == null) {
                } else {
                    ClassCastException v5_15 = v5_14.iterator();
                    if (v5_15.hasNext()) {
                        v5_15.next().getClass();
                        throw new ClassCastException();
                    } else {
                    }
                }
        }
        return;
    }

    public void m(AB.lk0 p7)
    {
        String v0_5 = ((java.io.Closeable) p7.t("SELECT 1 FROM sqlite_master WHERE type = \'table\' AND name=\'room_master_table\'"));
        try {
            com.community.newroom.analytics.sdk.queue.AnalyticsDatabase_Impl v1_6;
            com.community.newroom.analytics.sdk.queue.AnalyticsDatabase_Impl v1_14 = ((android.database.Cursor) v0_5);
        } catch (ClassCastException v7_1) {
            try {
                throw v7_1;
            } catch (com.community.newroom.analytics.sdk.queue.AnalyticsDatabase_Impl v1_4) {
                AB.uw0.K(v0_5, v7_1);
                throw v1_4;
            }
        }
        if ((!v1_14.moveToFirst()) || (v1_14.getInt(0) == 0)) {
            v1_6 = 0;
        } else {
            v1_6 = 1;
        }
        AB.uw0.K(v0_5, 0);
        String v0_4 = ((AB.m7) this.c);
        if (v1_6 == null) {
            com.community.newroom.analytics.sdk.queue.AnalyticsDatabase_Impl v1_7 = v0_4.n(p7);
            if (!v1_7.b) {
                String v0_7 = new StringBuilder("Pre-packaged database has an invalid schema: ");
                v0_7.append(v1_7.a);
                throw new IllegalStateException(v0_7.toString());
            } else {
                this.t(p7);
            }
        } else {
            com.community.newroom.analytics.sdk.queue.AnalyticsDatabase_Impl v1_13 = ((java.io.Closeable) p7.r(new AB.P2("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1", 10)));
            try {
                String v3_1;
                boolean v4_2 = ((android.database.Cursor) v1_13);
            } catch (ClassCastException v7_11) {
                try {
                    throw v7_11;
                } catch (String v0_9) {
                    AB.uw0.K(v1_13, v7_11);
                    throw v0_9;
                }
            }
            if (!v4_2.moveToFirst()) {
                v3_1 = 0;
            } else {
                v3_1 = v4_2.getString(0);
            }
            AB.uw0.K(v1_13, 0);
            com.community.newroom.analytics.sdk.queue.AnalyticsDatabase_Impl v1_16 = ((String) this.d);
            if ((!v1_16.equals(v3_1)) && (!((String) this.e).equals(v3_1))) {
                throw new IllegalStateException(AB.Xy0.r("Room cannot verify the data integrity. Looks like you\'ve changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: ", v1_16, ", found: ", v3_1));
            }
        }
        switch (v0_4.a) {
            case 0:
                ((com.community.newroom.analytics.sdk.queue.AnalyticsDatabase_Impl) v0_4.b).a = p7;
                ((com.community.newroom.analytics.sdk.queue.AnalyticsDatabase_Impl) v0_4.b).m(p7);
                ClassCastException v7_16 = ((com.community.newroom.analytics.sdk.queue.AnalyticsDatabase_Impl) v0_4.b).f;
                if (v7_16 == null) {
                } else {
                    ClassCastException v7_17 = v7_16.iterator();
                    if (v7_17.hasNext()) {
                        v7_17.next().getClass();
                        throw new ClassCastException();
                    } else {
                    }
                }
                break;
            default:
                ((com.community.newroom.data.local.DownloadMetadataDatabase_Impl) v0_4.b).a = p7;
                ((com.community.newroom.data.local.DownloadMetadataDatabase_Impl) v0_4.b).m(p7);
                ClassCastException v7_4 = ((com.community.newroom.data.local.DownloadMetadataDatabase_Impl) v0_4.b).f;
                if (v7_4 == null) {
                } else {
                    ClassCastException v7_5 = v7_4.iterator();
                    if (v7_5.hasNext()) {
                        v7_5.next().getClass();
                        throw new ClassCastException();
                    } else {
                    }
                }
        }
        this.b = 0;
        return;
    }

    public void maybeThrowError()
    {
        ((AB.eK1) this.b).maybeThrowError();
        return;
    }

    public void n(AB.lk0 p17, int p18, int p19)
    {
        int v4_4 = ((AB.kO) this.b);
        String v5_1 = ((AB.m7) this.c);
        if (v4_4 == 0) {
            int v4_6 = ((AB.kO) this.b);
            if (v4_6 != 0) {
                int v6_4 = 0;
                if (((p18 <= p19) || (!v4_6.i)) && (v4_6.h)) {
                    int v4_7 = v4_6.j;
                    if ((v4_7 == 0) || (!v4_7.contains(Integer.valueOf(p18)))) {
                        v6_4 = 1;
                    }
                }
                if (v6_4 == 0) {
                    switch (v5_1.a) {
                        case 0:
                            p17.o("DROP TABLE IF EXISTS `analytics_outbox`");
                            String v2_4 = ((com.community.newroom.analytics.sdk.queue.AnalyticsDatabase_Impl) v5_1.b).f;
                            if (v2_4 == null) {
                            } else {
                                String v2_5 = v2_4.iterator();
                                if (v2_5.hasNext()) {
                                    v2_5.next().getClass();
                                    throw new ClassCastException();
                                } else {
                                }
                            }
                            break;
                        default:
                            p17.o("DROP TABLE IF EXISTS `download_metadata`");
                            p17.o("DROP TABLE IF EXISTS `download_metadata_migration`");
                            String v2_10 = ((com.community.newroom.data.local.DownloadMetadataDatabase_Impl) v5_1.b).f;
                            if (v2_10 == null) {
                            } else {
                                String v2_11 = v2_10.iterator();
                                if (v2_11.hasNext()) {
                                    v2_11.next().getClass();
                                    throw new ClassCastException();
                                } else {
                                }
                            }
                    }
                    v5_1.g(p17);
                    return;
                }
            }
            int v4_11 = new StringBuilder("A migration from ");
            v4_11.append(p18);
            v4_11.append(" to ");
            v4_11.append(p19);
            v4_11.append(" was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(Migration ...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* methods.");
            throw new IllegalStateException(v4_11.toString());
        } else {
            int v4_2;
            int v4_10 = v4_4.c;
            v4_10.getClass();
            if (p18 != p19) {
                int v8;
                if (p19 <= p18) {
                    v8 = 0;
                } else {
                    v8 = 1;
                }
                java.util.ArrayList v9_1 = new java.util.ArrayList();
                int v10 = p18;
                do {
                    if (v8 == 0) {
                        if (v10 > p19) {
                            java.util.TreeMap v11_2 = ((java.util.TreeMap) v4_10.a.get(Integer.valueOf(v10)));
                            if (v11_2 == null) {
                                break;
                            }
                            java.util.Iterator v13_0;
                            if (v8 == 0) {
                                v13_0 = v11_2.keySet();
                            } else {
                                v13_0 = v11_2.descendingKeySet();
                            }
                            java.util.Iterator v13_1 = v13_0.iterator();
                            while (v13_1.hasNext()) {
                                Integer v14_2 = ((Integer) v13_1.next());
                                if (v8 == 0) {
                                    AB.uw0.H(v14_2, "targetVersion");
                                    int v6_1 = v14_2.intValue();
                                    if ((p19 <= v6_1) && (v6_1 < v10)) {
                                    }
                                } else {
                                    int v6_2 = (v10 + 1);
                                    AB.uw0.H(v14_2, "targetVersion");
                                    int v15_1 = v14_2.intValue();
                                    if ((v6_2 <= v15_1) && (v15_1 <= p19)) {
                                    }
                                }
                                int v6_3 = v11_2.get(v14_2);
                                AB.uw0.F(v6_3);
                                v9_1.add(v6_3);
                                v10 = v14_2.intValue();
                                int v6_0 = 1;
                            }
                            v6_0 = 0;
                        }
                    } else {
                        if (v10 < p19) {
                        }
                    }
                    v4_2 = v9_1;
                } while(v6_0 != 0);
                v4_2 = 0;
            } else {
                v4_2 = AB.Q90.a;
            }
            if (v4_2 == 0) {
            } else {
                switch (v5_1.a) {
                    case 0:
                        AB.tw0.w(p17);
                    default:
                        AB.tw0.w(p17);
                }
                String v2_13 = ((Iterable) v4_2).iterator();
                if (v2_13.hasNext()) {
                    v2_13.next().getClass();
                    throw new ClassCastException();
                } else {
                    String v2_14 = v5_1.n(p17);
                    if (!v2_14.b) {
                        StringBuilder v3_5 = new StringBuilder("Migration didn\'t properly handle: ");
                        v3_5.append(v2_14.a);
                        throw new IllegalStateException(v3_5.toString());
                    } else {
                        this.t(p17);
                    }
                }
            }
        }
        return;
    }

    public void o(AB.Tn p1)
    {
        this.e = p1;
        return;
    }

    public void p(String p1)
    {
        this.c = p1;
        return;
    }

    public void q(String p1)
    {
        this.d = p1;
        return;
    }

    public void r(int p1)
    {
        this.a = p1;
        return;
    }

    public void s(String p1)
    {
        this.b = p1;
        return;
    }

    public int skipData(long p6)
    {
        int v0_0 = this.a;
        while(true) {
            int v2_2 = ((java.util.ArrayList) this.c);
            if ((!this.h()) || (((AB.Yr1) v2_2.get(this.a)).e >= p6)) {
                break;
            }
            this.a = (this.a + 1);
        }
        int v6_1;
        AB.eK1 v1_1 = this.a;
        int v0_1 = (v1_1 - v0_0);
        if (v1_1 < v2_2.size()) {
            v6_1 = 0;
        } else {
            v6_1 = ((AB.eK1) this.b).skipData(p6);
        }
        return (v0_1 + v6_1);
    }

    public void t(AB.lk0 p4)
    {
        p4.o("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        String v0_3 = ((String) this.d);
        StringBuilder v1_1 = new StringBuilder("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, \'");
        v1_1.append(v0_3);
        v1_1.append("\')");
        p4.o(v1_1.toString());
        return;
    }
}
