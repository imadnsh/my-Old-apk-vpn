package com.facebook.imagepipeline.platform;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.facebook.imagepipeline.nativecode.DalvikPurgeableDecoder;
import p000.C0025AN;
import p000.C11607jZ0;
import p000.InterfaceC7679mV;
import p000.V80;

@InterfaceC7679mV
@TargetApi(19)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class KitKatPurgeableDecoder extends DalvikPurgeableDecoder {
    @InterfaceC7679mV
    public KitKatPurgeableDecoder(V80 v80) {
    }

    @Override // com.facebook.imagepipeline.nativecode.DalvikPurgeableDecoder
    /* renamed from: b */
    public final Bitmap mo16114b(C0025AN c0025an, BitmapFactory.Options options) {
        ((C11607jZ0) c0025an.m169p()).m31624p();
        throw null;
    }

    @Override // com.facebook.imagepipeline.nativecode.DalvikPurgeableDecoder
    /* renamed from: c */
    public final Bitmap mo16115c(C0025AN c0025an, int i, BitmapFactory.Options options) {
        DalvikPurgeableDecoder.m16113d(i, c0025an);
        if (i <= ((C11607jZ0) c0025an.m169p()).m31624p()) {
            throw null;
        }
        throw new IllegalArgumentException();
    }
}
