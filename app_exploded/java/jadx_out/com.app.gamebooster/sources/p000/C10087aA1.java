package p000;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Shader;
import com.unity3d.services.UnityAdsConstants;

/* renamed from: aA1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C10087aA1 extends AbstractC0183Cm {

    /* renamed from: c */
    public final /* synthetic */ C10577dA1 f19871c;

    public C10087aA1(C10577dA1 c10577dA1) {
        this.f19871c = c10577dA1;
    }

    @Override // p000.AbstractC0183Cm, p000.InterfaceC8849Dq1
    /* renamed from: a */
    public final C0025AN mo1387a(Bitmap bitmap, AbstractC12141mo1 abstractC12141mo1) {
        AbstractC10379bz0.m10865q(bitmap, "source");
        AbstractC10379bz0.m10865q(abstractC12141mo1, "bitmapFactory");
        C10577dA1 c10577dA1 = this.f19871c;
        Rect rect = new Rect(0, 0, c10577dA1.getWidth(), c10577dA1.getHeight());
        WL1 wl1 = c10577dA1.f43194p;
        Matrix matrix = C10577dA1.f43184B;
        ((Uv2) wl1).m7537K(matrix, rect, bitmap.getWidth(), bitmap.getHeight(), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        Shader.TileMode tileMode = c10577dA1.f43195q;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        bitmapShader.setLocalMatrix(matrix);
        paint.setShader(bitmapShader);
        C0025AN mo32539a = abstractC12141mo1.mo32539a(c10577dA1.getWidth(), c10577dA1.getHeight(), Bitmap.Config.ARGB_8888);
        try {
            new Canvas((Bitmap) mo32539a.m169p()).drawRect(rect, paint);
            return mo32539a.clone();
        } finally {
            mo32539a.close();
        }
    }
}
