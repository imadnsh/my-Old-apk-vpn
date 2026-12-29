package com.facebook.imagepipeline.nativecode;

import android.graphics.Bitmap;
import p000.AbstractC10075a61;
import p000.InterfaceC7679mV;

@InterfaceC7679mV
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class NativeBlurFilter {
    static {
        AbstractC10075a61.m9192o0("native-filters");
    }

    /* renamed from: a */
    public static void m16117a(int i, int i2, Bitmap bitmap) {
        if (!(i > 0)) {
            throw new IllegalArgumentException();
        }
        if (!(i2 > 0)) {
            throw new IllegalArgumentException();
        }
        nativeIterativeBoxBlur(bitmap, i, i2);
    }

    @InterfaceC7679mV
    private static native void nativeIterativeBoxBlur(Bitmap bitmap, int i, int i2);
}
