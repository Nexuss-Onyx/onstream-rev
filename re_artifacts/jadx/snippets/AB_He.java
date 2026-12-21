// class: LAB/He;
// dex: classes.dex
// decompiled with androguard 4.1.4 DecompilerDAD

package AB;
public abstract class He {
    public static final java.util.List a;
    public static final String b;
    public static final AB.Ly c;

    static He()
    {
        AB.He.a = AB.Bz.d0(new String[] {"https://api4sg.aoneroom.com", "https://api5.aoneroom.com", "https://api4.aoneroom.com", "https://api3.aoneroom.com"}));
        AB.He.b = "";
        AB.Bz.c0("https://api.filmdoos.com");
        AB.Ly v0_4 = AB.sO0.b;
        AB.Ly v2_5 = AB.sO0.c;
        AB.sw1 v1_9 = new AB.sw1("moviebox", AB.Bz.d0(new AB.sO0[] {v0_4, v2_5})), AB.Bz.d0(new AB.sO0[] {v0_4, v2_5})), AB.Bz.d0(new AB.sO0[] {v0_4, v2_5})));
        AB.sw1 v4_2 = AB.sO0.a;
        new AB.sw1("moviebox_shorttv", AB.Bz.d0(new AB.sO0[] {v4_2, v0_4, v2_5})), AB.Bz.d0(new AB.sO0[] {v4_2, v0_4, v2_5})), AB.Bz.d0(new AB.sO0[] {v4_2, v0_4, v2_5})));
        AB.sw1 v4_6 = new AB.sw1("flixer", AB.Bz.c0(v0_4), AB.Bz.c0(v0_4), AB.Bz.c0(v0_4));
        new AB.sw1("bingr", AB.Bz.c0(v0_4), AB.Bz.c0(v0_4), AB.Bz.c0(v0_4));
        java.util.LinkedHashMap v6_6 = new AB.sw1("67movies", AB.Bz.c0(v0_4), AB.Bz.c0(v0_4), AB.Bz.c0(v0_4));
        new AB.sw1("animepahe", AB.Bz.c0(v0_4), AB.Bz.c0(v0_4), AB.Bz.c0(v0_4));
        int v8_5 = new AB.sw1("reelshort", AB.Bz.c0(v0_4), AB.Bz.c0(v0_4), AB.Bz.c0(v0_4));
        new AB.sw1("youtube", AB.Bz.c0(v0_4), AB.Bz.c0(v0_4), AB.Bz.c0(v0_4));
        AB.sw1 v10_4 = new AB.sw1("dramika", AB.Bz.c0(v0_4), AB.Bz.c0(v0_4), AB.Bz.c0(v0_4));
        new AB.sw1("netmirror", AB.Bz.c0(v0_4), AB.Bz.c0(v0_4), AB.Bz.c0(v0_4));
        AB.sw1 v12_0 = new AB.sw1("bollywood", AB.Bz.d0(new AB.sO0[] {v0_4, v2_5})), AB.Bz.c0(v0_4), AB.Bz.d0(new AB.sO0[] {v0_4, v2_5})));
        new AB.sw1("9anime", AB.Bz.c0(v0_4), AB.Bz.c0(v0_4), AB.Bz.c0(v0_4));
        AB.sw1 v17 = new AB.sw1("cinecat", AB.Bz.c0(v0_4), AB.Bz.c0(v0_4), AB.Bz.c0(v0_4));
        new AB.sw1("cinejoy", AB.Bz.c0(v0_4), AB.Bz.c0(v0_4), AB.Bz.c0(v0_4));
        long v3 = v4_6;
        int v5 = v6_6;
        String v7 = v8_5;
        AB.sw1 v9 = v10_4;
        AB.sw1 v11 = v12_0;
        AB.sw1 v13 = v17;
        AB.Ly v0_7 = ((Iterable) AB.Bz.d0(new AB.sw1[] {v1_9, new AB.sw1("movy", AB.Bz.c0(v0_4), AB.Bz.c0(v0_4), AB.Bz.c0(v0_4))})));
        AB.sw1 v1_4 = AB.nK0.A0(AB.Cz.E0(v0_7, 10));
        if (v1_4 < 16) {
            v1_4 = 16;
        }
        java.util.LinkedHashMap v6_1 = new java.util.LinkedHashMap(v1_4);
        AB.Ly v0_8 = v0_7.iterator();
        while (v0_8.hasNext()) {
            AB.sw1 v1_7 = ((AB.sw1) v0_8.next());
            v6_1.put(new AB.IF1(v1_7.a), v1_7.c());
        }
        AB.Ly v0_9 = new AB.Ly;
        v0_9(0, 0, v6_1, "", 0);
        AB.He.c = v0_9;
        return;
    }
}
