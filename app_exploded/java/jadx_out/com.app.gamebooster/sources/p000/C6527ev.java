package p000;

import android.graphics.Bitmap;
import android.graphics.Paint;
import android.util.Log;
import java.security.MessageDigest;

/* renamed from: ev */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6527ev extends AbstractC0792Lo {

    /* renamed from: b */
    public static final byte[] f44469b = "com.bumptech.glide.load.resource.bitmap.CenterInside".getBytes(KF0.f7801a);

    @Override // p000.KF0
    public final boolean equals(Object obj) {
        return obj instanceof C6527ev;
    }

    @Override // p000.KF0
    public final int hashCode() {
        return -670243078;
    }

    @Override // p000.AbstractC0792Lo
    public final Bitmap transform(InterfaceC0655Jo interfaceC0655Jo, Bitmap bitmap, int i, int i2) {
        Paint paint = Kd2.f8085a;
        if (bitmap.getWidth() > i || bitmap.getHeight() > i2) {
            if (Log.isLoggable("TransformationUtils", 2)) {
                Log.v("TransformationUtils", "requested target size too big for input, fit centering instead");
            }
            return Kd2.m4156b(interfaceC0655Jo, bitmap, i, i2);
        }
        if (Log.isLoggable("TransformationUtils", 2)) {
            Log.v("TransformationUtils", "requested target size larger or equal to input, returning input");
        }
        return bitmap;
    }

    @Override // p000.KF0
    public final void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(f44469b);
    }
}
