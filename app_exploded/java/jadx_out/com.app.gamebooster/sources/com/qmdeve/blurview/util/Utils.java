package com.qmdeve.blurview.util;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Trace;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.unity3d.services.UnityAdsConstants;
import io.sentry.android.core.AbstractC6925S;
import java.util.WeakHashMap;
import p000.AbstractC12794qn2;
import p000.AbstractC13263th0;
import p000.AbstractC13935xn2;
import p000.Qt2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class Utils {
    public static final String TAG = "BaseBlurView";
    public static boolean sIsGlobalCapturing;

    public static void disableHardwareBitmapsInView(View view) {
        Bitmap bitmap;
        if (view != null) {
            try {
                if (view instanceof ImageView) {
                    ImageView imageView = (ImageView) view;
                    Drawable drawable = imageView.getDrawable();
                    if ((drawable instanceof BitmapDrawable) && (bitmap = ((BitmapDrawable) drawable).getBitmap()) != null && bitmap.getConfig() == Bitmap.Config.HARDWARE) {
                        Log.d(TAG, "Converting hardware bitmap in ImageView to software");
                        Bitmap copy = bitmap.copy(Bitmap.Config.ARGB_8888, false);
                        if (copy != null) {
                            imageView.setImageBitmap(copy);
                        }
                    }
                }
                if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    int childCount = viewGroup.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        disableHardwareBitmapsInView(viewGroup.getChildAt(i));
                    }
                }
            } catch (Exception e) {
                AbstractC6925S.m30751h(TAG, "Error disabling hardware bitmaps: " + e.getMessage());
            }
        }
    }

    public static float dp2px(Resources resources, float f) {
        return TypedValue.applyDimension(1, f, resources.getDisplayMetrics());
    }

    public static Bitmap ensureSoftwareBitmap(Bitmap bitmap) {
        AbstractC13263th0.m34717h("Utils.ensureSoftwareBitmap");
        if (bitmap == null) {
            Trace.endSection();
            return null;
        }
        try {
            if (bitmap.getConfig() != Bitmap.Config.HARDWARE) {
                return bitmap;
            }
            Log.d(TAG, "Converting hardware bitmap to software bitmap for blur processing");
            return bitmap.copy(Bitmap.Config.ARGB_8888, false);
        } catch (Exception e) {
            AbstractC6925S.m30751h(TAG, "Failed to convert hardware bitmap: " + e.getMessage());
            return bitmap;
        } finally {
            Trace.endSection();
        }
    }

    public static int getNavigationBarHeight(View view) {
        WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
        Qt2 m33688a = AbstractC12794qn2.m33688a(view);
        if (m33688a != null) {
            return m33688a.f12764a.mo2445g(2).f14255d;
        }
        return 0;
    }

    public static void roundedRectPath(RectF rectF, float f, Path path) {
        roundedRectPath(rectF, f, f, f, f, path);
    }

    public static float sp2px(Resources resources, float f) {
        return TypedValue.applyDimension(2, f, resources.getDisplayMetrics());
    }

    public static void roundedRectPath(RectF rectF, float f, float f2, float f3, float f4, Path path) {
        path.reset();
        if (f <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && f2 <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && f3 <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && f4 <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            path.addRect(rectF, Path.Direction.CW);
            return;
        }
        float min = Math.min(rectF.width(), rectF.height()) / 2.0f;
        float max = Math.max(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, Math.min(f, min));
        float max2 = Math.max(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, Math.min(f2, min));
        float max3 = Math.max(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, Math.min(f3, min));
        float max4 = Math.max(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, Math.min(f4, min));
        float f5 = max * 0.5522848f;
        float f6 = max2 * 0.5522848f;
        float f7 = max4 * 0.5522848f;
        float f8 = max3 * 0.5522848f;
        path.moveTo(rectF.left + max, rectF.top);
        path.lineTo(rectF.right - max2, rectF.top);
        float f9 = rectF.right;
        float f10 = (f9 - max2) + f6;
        float f11 = rectF.top;
        path.cubicTo(f10, f11, f9, (f11 + max2) - f6, f9, max2 + f11);
        path.lineTo(rectF.right, rectF.bottom - max4);
        float f12 = rectF.right;
        float f13 = rectF.bottom;
        path.cubicTo(f12, (f13 - max4) + f7, (f12 - max4) + f7, f13, f12 - max4, f13);
        path.lineTo(rectF.left + max3, rectF.bottom);
        float f14 = rectF.left;
        float f15 = rectF.bottom;
        path.cubicTo((f14 + max3) - f8, f15, f14, (f15 - max3) + f8, f14, f15 - max3);
        path.lineTo(rectF.left, rectF.top + max);
        float f16 = rectF.left;
        float f17 = rectF.top;
        path.cubicTo(f16, (f17 + max) - f5, (f16 + max) - f5, f17, f16 + max, f17);
        path.close();
    }
}
