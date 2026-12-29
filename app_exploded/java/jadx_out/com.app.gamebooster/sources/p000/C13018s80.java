package p000;

import android.graphics.Bitmap;
import java.security.MessageDigest;

/* renamed from: s80, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C13018s80 extends AbstractC0792Lo {

    /* renamed from: b */
    public static final byte[] f56718b = "com.bumptech.glide.load.resource.bitmap.FitCenter".getBytes(KF0.f7801a);

    @Override // p000.KF0
    public final boolean equals(Object obj) {
        return obj instanceof C13018s80;
    }

    @Override // p000.KF0
    public final int hashCode() {
        return 1572326941;
    }

    @Override // p000.AbstractC0792Lo
    public final Bitmap transform(InterfaceC0655Jo interfaceC0655Jo, Bitmap bitmap, int i, int i2) {
        return Kd2.m4156b(interfaceC0655Jo, bitmap, i, i2);
    }

    @Override // p000.KF0
    public final void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(f56718b);
    }
}
