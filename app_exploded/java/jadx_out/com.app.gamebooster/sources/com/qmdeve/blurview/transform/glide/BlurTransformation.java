package com.qmdeve.blurview.transform.glide;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import com.qmdeve.blurview.BlurNative;
import com.unity3d.services.UnityAdsConstants;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import p000.AbstractC0792Lo;
import p000.InterfaceC0655Jo;
import p000.KF0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class BlurTransformation extends AbstractC0792Lo {
    private final float blurRadius;
    private final float roundedCorners;

    /* renamed from: ID */
    private static final String f38526ID = "com.qmdeve.blurview.transform.glide.BlurTransformation";
    private static final byte[] ID_BYTES = f38526ID.getBytes(KF0.f7801a);
    private static final BlurNative BLUR_NATIVE = new BlurNative();

    public BlurTransformation() {
        this(25.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
    }

    private Bitmap applyCornerRadius(InterfaceC0655Jo interfaceC0655Jo, Bitmap bitmap, float f) {
        if (bitmap.isRecycled()) {
            return bitmap;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Bitmap mo3908i = interfaceC0655Jo.mo3908i(width, height, getSafeConfig(bitmap));
        Canvas canvas = new Canvas(mo3908i);
        Paint paint = new Paint(1);
        canvas.drawRoundRect(new RectF(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, width, height), f, f, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, paint);
        return mo3908i;
    }

    private Bitmap.Config getSafeConfig(Bitmap bitmap) {
        Bitmap.Config config = bitmap.getConfig();
        return config == null ? Bitmap.Config.ARGB_8888 : config;
    }

    @Override // p000.KF0
    public boolean equals(Object obj) {
        if (obj instanceof BlurTransformation) {
            BlurTransformation blurTransformation = (BlurTransformation) obj;
            if (Math.abs(this.blurRadius - blurTransformation.blurRadius) < 0.01f && Math.abs(this.roundedCorners - blurTransformation.roundedCorners) < 0.01f) {
                return true;
            }
        }
        return false;
    }

    @Override // p000.KF0
    public int hashCode() {
        return Float.valueOf(this.roundedCorners).hashCode() + (Float.valueOf(this.blurRadius).hashCode() - 1789503512);
    }

    @Override // p000.AbstractC0792Lo
    public Bitmap transform(InterfaceC0655Jo interfaceC0655Jo, Bitmap bitmap, int i, int i2) {
        if (!bitmap.isRecycled()) {
            Bitmap mo3908i = interfaceC0655Jo.mo3908i(bitmap.getWidth(), bitmap.getHeight(), getSafeConfig(bitmap));
            BlurNative blurNative = BLUR_NATIVE;
            if (blurNative.prepare(mo3908i, this.blurRadius)) {
                blurNative.blur(bitmap, mo3908i);
                float f = this.roundedCorners;
                if (f <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    return mo3908i;
                }
                Bitmap applyCornerRadius = applyCornerRadius(interfaceC0655Jo, mo3908i, f);
                if (applyCornerRadius != mo3908i) {
                    interfaceC0655Jo.mo3905b(mo3908i);
                }
                return applyCornerRadius;
            }
            if (mo3908i != bitmap) {
                interfaceC0655Jo.mo3905b(mo3908i);
            }
        }
        return bitmap;
    }

    @Override // p000.KF0
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(ID_BYTES);
        String f = Float.toString(this.blurRadius);
        Charset charset = KF0.f7801a;
        messageDigest.update(f.getBytes(charset));
        messageDigest.update(Float.toString(this.roundedCorners).getBytes(charset));
    }

    public BlurTransformation(float f) {
        this(f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
    }

    public BlurTransformation(float f, float f2) {
        this.blurRadius = f;
        this.roundedCorners = f2;
    }
}
