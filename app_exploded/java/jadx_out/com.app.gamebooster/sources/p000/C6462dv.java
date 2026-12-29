package p000;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Paint;
import com.unity3d.services.UnityAdsConstants;
import java.security.MessageDigest;

/* renamed from: dv */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6462dv extends AbstractC0792Lo {

    /* renamed from: b */
    public static final byte[] f43704b = "com.bumptech.glide.load.resource.bitmap.CenterCrop".getBytes(KF0.f7801a);

    @Override // p000.KF0
    public final boolean equals(Object obj) {
        return obj instanceof C6462dv;
    }

    @Override // p000.KF0
    public final int hashCode() {
        return -599754482;
    }

    @Override // p000.AbstractC0792Lo
    public final Bitmap transform(InterfaceC0655Jo interfaceC0655Jo, Bitmap bitmap, int i, int i2) {
        float width;
        float height;
        Paint paint = Kd2.f8085a;
        if (bitmap.getWidth() == i && bitmap.getHeight() == i2) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        int width2 = bitmap.getWidth() * i2;
        int height2 = bitmap.getHeight() * i;
        float f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        if (width2 > height2) {
            width = i2 / bitmap.getHeight();
            f = (i - (bitmap.getWidth() * width)) * 0.5f;
            height = 0.0f;
        } else {
            width = i / bitmap.getWidth();
            height = (i2 - (bitmap.getHeight() * width)) * 0.5f;
        }
        matrix.setScale(width, width);
        matrix.postTranslate((int) (f + 0.5f), (int) (height + 0.5f));
        Bitmap mo3908i = interfaceC0655Jo.mo3908i(i, i2, bitmap.getConfig() != null ? bitmap.getConfig() : Bitmap.Config.ARGB_8888);
        mo3908i.setHasAlpha(bitmap.hasAlpha());
        Kd2.m4155a(bitmap, mo3908i, matrix);
        return mo3908i;
    }

    @Override // p000.KF0
    public final void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(f43704b);
    }
}
