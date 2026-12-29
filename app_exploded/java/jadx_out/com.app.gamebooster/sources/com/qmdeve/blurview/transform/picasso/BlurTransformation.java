package com.qmdeve.blurview.transform.picasso;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import com.qmdeve.blurview.BlurNative;
import com.unity3d.services.UnityAdsConstants;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class BlurTransformation {
    private static final BlurNative BLUR_NATIVE = new BlurNative();
    private final float blurRadius;
    private final float roundedCorners;

    public BlurTransformation() {
        this(25.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
    }

    private Bitmap applyCornerRadius(Bitmap bitmap, float f) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint(1);
        canvas.drawRoundRect(new RectF(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, width, height), f, f, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, paint);
        return createBitmap;
    }

    private Bitmap createBlurredBitmap(Bitmap bitmap) {
        if (bitmap.isRecycled()) {
            return bitmap;
        }
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        try {
            BlurNative blurNative = BLUR_NATIVE;
            if (!blurNative.prepare(createBitmap, this.blurRadius)) {
                createBitmap.recycle();
                return bitmap;
            }
            blurNative.blur(bitmap, createBitmap);
            float f = this.roundedCorners;
            if (f <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                return createBitmap;
            }
            Bitmap applyCornerRadius = applyCornerRadius(createBitmap, f);
            if (applyCornerRadius != createBitmap) {
                createBitmap.recycle();
            }
            return applyCornerRadius;
        } catch (Exception unused) {
            createBitmap.recycle();
            return bitmap;
        }
    }

    public String key() {
        return "blur_" + this.blurRadius + "_corner_" + this.roundedCorners;
    }

    public Bitmap transform(Bitmap bitmap) {
        Bitmap createBlurredBitmap = createBlurredBitmap(bitmap);
        if (createBlurredBitmap != bitmap) {
            bitmap.recycle();
        }
        return createBlurredBitmap;
    }

    public BlurTransformation(float f) {
        this(f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
    }

    public BlurTransformation(float f, float f2) {
        this.blurRadius = f;
        this.roundedCorners = f2;
    }
}
