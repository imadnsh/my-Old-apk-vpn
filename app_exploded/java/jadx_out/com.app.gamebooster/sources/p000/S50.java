package p000;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import com.horcrux.svg.CustomFilter;
import com.unity3d.services.UnityAdsConstants;
import java.util.HashMap;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class S50 extends K70 {

    /* renamed from: c */
    public String f13634c;

    /* renamed from: d */
    public String f13635d;

    /* renamed from: e */
    public M70 f13636e;

    @Override // p000.K70
    /* renamed from: i */
    public final Bitmap mo3976i(HashMap hashMap, Bitmap bitmap) {
        Bitmap m3975k = K70.m3975k(hashMap, bitmap, this.f13634c);
        Bitmap m3975k2 = K70.m3975k(hashMap, bitmap, this.f13635d);
        if (this.f13636e == M70.MULTIPLY) {
            return CustomFilter.apply(m3975k, m3975k2, new C0496HT(12));
        }
        Bitmap createBitmap = Bitmap.createBitmap(m3975k.getWidth(), m3975k.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint(1);
        canvas.drawBitmap(m3975k, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, paint);
        int ordinal = this.f13636e.ordinal();
        if (ordinal == 0 || ordinal == 1) {
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        } else if (ordinal == 3) {
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SCREEN));
        } else if (ordinal == 4) {
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DARKEN));
        } else if (ordinal == 5) {
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.LIGHTEN));
        }
        canvas.drawBitmap(m3975k2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, paint);
        return createBitmap;
    }
}
