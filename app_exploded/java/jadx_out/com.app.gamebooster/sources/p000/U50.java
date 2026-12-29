package p000;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import com.unity3d.services.UnityAdsConstants;
import java.util.HashMap;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class U50 extends K70 {

    /* renamed from: c */
    public String f15172c;

    /* renamed from: d */
    public String f15173d;

    /* renamed from: e */
    public float f15174e;

    /* renamed from: f */
    public float f15175f;

    /* renamed from: g */
    public float f15176g;

    /* renamed from: h */
    public float f15177h;

    /* renamed from: i */
    public O70 f15178i;

    @Override // p000.K70
    /* renamed from: i */
    public final Bitmap mo3976i(HashMap hashMap, Bitmap bitmap) {
        Bitmap m3975k = K70.m3975k(hashMap, bitmap, this.f15172c);
        Bitmap m3975k2 = K70.m3975k(hashMap, bitmap, this.f15173d);
        Bitmap createBitmap = Bitmap.createBitmap(m3975k.getWidth(), m3975k.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint(1);
        canvas.drawBitmap(m3975k, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, paint);
        int ordinal = this.f15178i.ordinal();
        if (ordinal == 0) {
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        } else if (ordinal == 1) {
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        } else if (ordinal == 2) {
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        } else if (ordinal == 3) {
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_ATOP));
        } else if (ordinal == 4) {
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.XOR));
        } else if (ordinal == 5) {
            int height = createBitmap.getHeight() * createBitmap.getWidth();
            int[] iArr = new int[height];
            createBitmap.getPixels(iArr, 0, createBitmap.getWidth(), 0, 0, createBitmap.getWidth(), createBitmap.getHeight());
            int width = createBitmap.getWidth();
            int width2 = createBitmap.getWidth();
            int height2 = createBitmap.getHeight();
            int[] iArr2 = new int[height];
            m3975k2.getPixels(iArr2, 0, width, 0, 0, width2, height2);
            int i = 0;
            while (i < height) {
                int i2 = iArr[i];
                int i3 = iArr2[i];
                int i4 = height;
                int[] iArr3 = iArr2;
                float f = this.f15174e;
                float f2 = (i2 >> 16) & 255;
                float f3 = (i3 >> 16) & 255;
                float f4 = f * f2 * f3;
                float f5 = this.f15175f;
                float f6 = (f2 * f5) + f4;
                float f7 = this.f15176g;
                float f8 = (f3 * f7) + f6;
                float f9 = this.f15177h;
                int i5 = (int) (f8 + f9);
                float f10 = (i2 >> 8) & 255;
                float f11 = (i3 >> 8) & 255;
                int i6 = (int) ((f11 * f7) + (f10 * f5) + (f * f10 * f11) + f9);
                float f12 = i2 & 255;
                float f13 = i3 & 255;
                int i7 = (int) ((f13 * f7) + (f12 * f5) + (f * f12 * f13) + f9);
                float f14 = i2 >>> 24;
                float f15 = i3 >>> 24;
                int i8 = (int) ((f7 * f15) + (f14 * f5) + (f * f14 * f15) + f9);
                iArr[i] = (Math.min(255, Math.max(0, i5)) << 16) | (Math.min(255, Math.max(0, i8)) << 24) | (Math.min(255, Math.max(0, i6)) << 8) | Math.min(255, Math.max(0, i7));
                i++;
                height = i4;
                iArr2 = iArr3;
            }
            int width3 = createBitmap.getWidth();
            int width4 = createBitmap.getWidth();
            createBitmap = createBitmap;
            createBitmap.setPixels(iArr, 0, width3, 0, 0, width4, createBitmap.getHeight());
        }
        if (this.f15178i != O70.ARITHMETIC) {
            canvas.drawBitmap(m3975k2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, paint);
        }
        return createBitmap;
    }
}
