// class: LAB/Fp1;
// dex: classes2.dex
// decompiled with androguard 4.1.4 DecompilerDAD

package AB;
public final synthetic class Fp1 implements AB.Ek0 {
    public final synthetic int a;

    public synthetic Fp1(int p1)
    {
        this.a = p1;
        return;
    }

    public final Object b(Object p8, Object p9, Object p10, Object p11, java.io.Serializable p12)
    {
        switch (this.a) {
            case 0:
                p10 = ((Integer) p10);
                p12 = ((Boolean) p12);
                AB.uw0.I(((AB.To1) p8), "<unused var>");
                return AB.Bg2.a;
            default:
                AB.uw0.I(((String) p8), "method");
                AB.uw0.I(((String) p10), "query");
                AB.uw0.I(((String) p11), "bodySha256");
                AB.uw0.I(((String) p12), "timestamp");
                return new com.mymoviebox.natives.MyMovieBox().nativeSign(((String) p8), ((String) p9), ((String) p10), ((String) p11), ((String) p12));
        }
    }
}
