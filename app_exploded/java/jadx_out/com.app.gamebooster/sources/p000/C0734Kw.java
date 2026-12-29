package p000;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import com.unity3d.services.UnityAdsConstants;
import java.security.MessageDigest;
import java.util.concurrent.locks.Lock;

/* renamed from: Kw */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0734Kw extends AbstractC0792Lo {

    /* renamed from: b */
    public static final byte[] f8281b = "com.bumptech.glide.load.resource.bitmap.CircleCrop.1".getBytes(KF0.f7801a);

    @Override // p000.KF0
    public final boolean equals(Object obj) {
        return obj instanceof C0734Kw;
    }

    @Override // p000.KF0
    public final int hashCode() {
        return 1101716364;
    }

    @Override // p000.AbstractC0792Lo
    public final Bitmap transform(InterfaceC0655Jo interfaceC0655Jo, Bitmap bitmap, int i, int i2) {
        Bitmap mo3908i;
        Lock lock = Kd2.f8088d;
        int min = Math.min(i, i2);
        float f = min;
        float f2 = f / 2.0f;
        float width = bitmap.getWidth();
        float height = bitmap.getHeight();
        float max = Math.max(f / width, f / height);
        float f3 = width * max;
        float f4 = max * height;
        float f5 = (f - f3) / 2.0f;
        float f6 = (f - f4) / 2.0f;
        RectF rectF = new RectF(f5, f6, f3 + f5, f4 + f6);
        Bitmap.Config config = Bitmap.Config.RGBA_F16;
        Bitmap.Config config2 = config.equals(bitmap.getConfig()) ? config : Bitmap.Config.ARGB_8888;
        if (config2.equals(bitmap.getConfig())) {
            mo3908i = bitmap;
        } else {
            mo3908i = interfaceC0655Jo.mo3908i(bitmap.getWidth(), bitmap.getHeight(), config2);
            new Canvas(mo3908i).drawBitmap(bitmap, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, (Paint) null);
        }
        if (!config.equals(bitmap.getConfig())) {
            config = Bitmap.Config.ARGB_8888;
        }
        Bitmap mo3908i2 = interfaceC0655Jo.mo3908i(min, min, config);
        mo3908i2.setHasAlpha(true);
        lock.lock();
        try {
            Canvas canvas = new Canvas(mo3908i2);
            canvas.drawCircle(f2, f2, f2, Kd2.f8086b);
            canvas.drawBitmap(mo3908i, (Rect) null, rectF, Kd2.f8087c);
            canvas.setBitmap(null);
            lock.unlock();
            if (!mo3908i.equals(bitmap)) {
                interfaceC0655Jo.mo3905b(mo3908i);
            }
            return mo3908i2;
        } catch (Throwable th) {
            lock.unlock();
            throw th;
        }
    }

    @Override // p000.KF0
    public final void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(f8281b);
    }
}
