// class: Lcom/mymoviebox/natives/MyMovieBox;
// dex: classes.dex
// decompiled with androguard 4.1.4 DecompilerDAD

package com.mymoviebox.natives;
public final class MyMovieBox {
    public static final int $stable;
    public static final AB.K41 Companion;

    static MyMovieBox()
    {
        com.mymoviebox.natives.MyMovieBox.Companion = new AB.K41();
        System.loadLibrary("mymoviebox");
        return;
    }

    public MyMovieBox()
    {
        return;
    }

    public final native void getHeadersV1(long p0, java.util.HashMap p1);

    public final native void getHeadersV2(long p0, java.util.HashMap p1, String p2, String p3);

    public final native String nativeSign(String p0, String p1, String p2, String p3, String p4);

    public final native void onAttached();

    public final native void onCreate(android.app.Activity p0, android.os.Bundle p1);

    public final native void onCreateVM(Object p0);

    public final native void onNav(Object p0);

    public final native void onPause(android.app.Activity p0);

    public final native void onResume(android.app.Activity p0);

    public final native void onStart(android.app.Activity p0);
}
