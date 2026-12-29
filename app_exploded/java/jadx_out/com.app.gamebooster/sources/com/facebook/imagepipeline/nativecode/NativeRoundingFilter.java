package com.facebook.imagepipeline.nativecode;

import android.graphics.Bitmap;
import p000.AbstractC10075a61;
import p000.InterfaceC7679mV;

@InterfaceC7679mV
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class NativeRoundingFilter {
    static {
        AbstractC10075a61.m9192o0("native-filters");
    }

    @InterfaceC7679mV
    private static native void nativeAddRoundedCornersFilter(Bitmap bitmap, int i, int i2, int i3, int i4);

    @InterfaceC7679mV
    private static native void nativeToCircleFastFilter(Bitmap bitmap, boolean z);

    @InterfaceC7679mV
    private static native void nativeToCircleFilter(Bitmap bitmap, boolean z);

    @InterfaceC7679mV
    private static native void nativeToCircleWithBorderFilter(Bitmap bitmap, int i, int i2, boolean z);

    @InterfaceC7679mV
    public static void toCircle(Bitmap bitmap, boolean z) {
        bitmap.getClass();
        if (bitmap.getWidth() < 3 || bitmap.getHeight() < 3) {
            return;
        }
        nativeToCircleFilter(bitmap, z);
    }

    @InterfaceC7679mV
    public static void toCircleFast(Bitmap bitmap, boolean z) {
        bitmap.getClass();
        if (bitmap.getWidth() < 3 || bitmap.getHeight() < 3) {
            return;
        }
        nativeToCircleFastFilter(bitmap, z);
    }
}
