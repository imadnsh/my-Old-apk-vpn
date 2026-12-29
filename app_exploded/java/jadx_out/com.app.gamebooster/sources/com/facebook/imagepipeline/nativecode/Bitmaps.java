package com.facebook.imagepipeline.nativecode;

import android.graphics.Bitmap;
import java.util.List;
import p000.AbstractC10075a61;
import p000.AbstractC8742Br0;
import p000.AbstractC8978Ga2;
import p000.InterfaceC7679mV;

@InterfaceC7679mV
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class Bitmaps {

    /* renamed from: a */
    public static final /* synthetic */ int f26736a = 0;

    static {
        List list = AbstractC8742Br0.f1326a;
        AbstractC10075a61.m9192o0("imagepipeline");
    }

    @InterfaceC7679mV
    public static void copyBitmap(Bitmap bitmap, Bitmap bitmap2) {
        AbstractC8978Ga2.m2702k(Boolean.valueOf(bitmap2.getConfig() == bitmap.getConfig()));
        AbstractC8978Ga2.m2702k(Boolean.valueOf(bitmap.isMutable()));
        AbstractC8978Ga2.m2702k(Boolean.valueOf(bitmap.getWidth() == bitmap2.getWidth()));
        AbstractC8978Ga2.m2702k(Boolean.valueOf(bitmap.getHeight() == bitmap2.getHeight()));
        nativeCopyBitmap(bitmap, bitmap.getRowBytes(), bitmap2, bitmap2.getRowBytes(), bitmap.getHeight());
    }

    @InterfaceC7679mV
    private static native void nativeCopyBitmap(Bitmap bitmap, int i, Bitmap bitmap2, int i2, int i3);
}
