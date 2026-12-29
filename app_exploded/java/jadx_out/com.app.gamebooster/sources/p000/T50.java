package p000;

import android.graphics.Bitmap;
import android.graphics.ColorMatrix;
import com.facebook.react.bridge.ReadableArray;
import com.horcrux.svg.FilterUtils;
import com.unity3d.services.UnityAdsConstants;
import java.util.HashMap;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class T50 extends K70 {

    /* renamed from: c */
    public String f14392c;

    /* renamed from: d */
    public N70 f14393d;

    /* renamed from: e */
    public ReadableArray f14394e;

    @Override // p000.K70
    /* renamed from: i */
    public final Bitmap mo3976i(HashMap hashMap, Bitmap bitmap) {
        Bitmap m3975k = K70.m3975k(hashMap, bitmap, this.f14392c);
        ColorMatrix colorMatrix = new ColorMatrix();
        int ordinal = this.f14393d.ordinal();
        if (ordinal == 0) {
            if (this.f14394e.size() >= 20) {
                float[] fArr = new float[this.f14394e.size()];
                for (int i = 0; i < this.f14394e.size(); i++) {
                    fArr[i] = ((float) this.f14394e.getDouble(i)) * (i % 5 == 4 ? 255 : 1);
                }
                colorMatrix.set(fArr);
                return FilterUtils.getBitmapWithColorMatrix(colorMatrix, m3975k);
            }
            return m3975k;
        }
        if (ordinal == 1) {
            if (this.f14394e.size() == 1) {
                colorMatrix.setSaturation((float) this.f14394e.getDouble(0));
                return FilterUtils.getBitmapWithColorMatrix(colorMatrix, m3975k);
            }
            return m3975k;
        }
        if (ordinal == 2) {
            if (this.f14394e.size() == 1) {
                double d = (((float) this.f14394e.getDouble(0)) * 3.141592653589793d) / 180.0d;
                float cos = (float) Math.cos(d);
                float sin = (float) Math.sin(d);
                float f = 0.715f - (cos * 0.715f);
                float f2 = sin * 0.715f;
                float f3 = 0.072f - (cos * 0.072f);
                float f4 = 0.213f - (cos * 0.213f);
                colorMatrix.set(new float[]{((cos * 0.787f) + 0.213f) - (sin * 0.213f), f - f2, (sin * 0.928f) + f3, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, (0.143f * sin) + f4, (0.14f * sin) + (0.285f * cos) + 0.715f, f3 - (0.283f * sin), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f4 - (0.787f * sin), f + f2, (sin * 0.072f) + (cos * 0.928f) + 0.072f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT});
            }
            return m3975k;
        }
        if (ordinal == 3) {
            colorMatrix.set(new float[]{UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.2125f, 0.7154f, 0.0721f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT});
        }
        return FilterUtils.getBitmapWithColorMatrix(colorMatrix, m3975k);
    }
}
