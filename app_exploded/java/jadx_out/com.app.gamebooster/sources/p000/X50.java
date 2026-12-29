package p000;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import com.unity3d.services.UnityAdsConstants;
import java.util.HashMap;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class X50 extends K70 {

    /* renamed from: c */
    public String f17396c;

    /* renamed from: d */
    public CK1 f17397d;

    /* renamed from: e */
    public CK1 f17398e;

    @Override // p000.K70
    /* renamed from: i */
    public final Bitmap mo3976i(HashMap hashMap, Bitmap bitmap) {
        Bitmap m3975k = K70.m3975k(hashMap, bitmap, this.f17396c);
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        CK1 ck1 = this.f17397d;
        float relativeOnWidth = ck1 != null ? (float) relativeOnWidth(ck1) : 0.0f;
        CK1 ck12 = this.f17398e;
        RectF rectF = new RectF(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, relativeOnWidth, ck12 != null ? (float) relativeOnHeight(ck12) : 0.0f);
        getSvgView().getCtm().mapRect(rectF);
        float f = rectF.left;
        if (f >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            f = rectF.width();
        }
        float f2 = rectF.top;
        if (f2 >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            f2 = rectF.height();
        }
        canvas.drawBitmap(m3975k, f, f2, (Paint) null);
        return createBitmap;
    }
}
