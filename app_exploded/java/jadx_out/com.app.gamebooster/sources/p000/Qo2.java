package p000;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.PixelCopy;
import android.view.SurfaceView;
import android.view.View;
import com.unity3d.services.UnityAdsConstants;
import java.util.concurrent.CountDownLatch;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class Qo2 implements PixelCopy.OnPixelCopyFinishedListener {

    /* renamed from: a */
    public final /* synthetic */ Canvas f12692a;

    /* renamed from: b */
    public final /* synthetic */ View f12693b;

    /* renamed from: c */
    public final /* synthetic */ View f12694c;

    /* renamed from: d */
    public final /* synthetic */ Bitmap f12695d;

    /* renamed from: e */
    public final /* synthetic */ Paint f12696e;

    /* renamed from: f */
    public final /* synthetic */ CountDownLatch f12697f;

    public Qo2(Uo2 uo2, Canvas canvas, View view, SurfaceView surfaceView, Bitmap bitmap, Paint paint, CountDownLatch countDownLatch) {
        this.f12692a = canvas;
        this.f12693b = view;
        this.f12694c = surfaceView;
        this.f12695d = bitmap;
        this.f12696e = paint;
        this.f12697f = countDownLatch;
    }

    @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
    public final void onPixelCopyFinished(int i) {
        Canvas canvas = this.f12692a;
        int save = canvas.save();
        Uo2.m7414f(canvas, this.f12693b, this.f12694c);
        Paint paint = this.f12696e;
        Bitmap bitmap = this.f12695d;
        canvas.drawBitmap(bitmap, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, paint);
        canvas.restoreToCount(save);
        Uo2.m7419m(bitmap);
        this.f12697f.countDown();
    }
}
