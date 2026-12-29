package p000;

import android.util.Log;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import com.shopify.reactnative.skia.SkiaPictureView;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class FV1 extends SurfaceView implements SurfaceHolder.Callback {

    /* renamed from: a */
    public CV1 f4285a;

    @Override // android.view.SurfaceView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f4285a.surfaceDestroyed();
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        CV1 cv1 = this.f4285a;
        Surface surface = surfaceHolder.getSurface();
        int width = getWidth();
        int height = getHeight();
        SkiaPictureView skiaPictureView = (SkiaPictureView) cv1;
        skiaPictureView.getClass();
        Log.i("SkiaView", "onSurfaceTextureSizeChanged " + width + "/" + height);
        skiaPictureView.surfaceSizeChanged(surface, width, height, true, skiaPictureView.f1951b);
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        SkiaPictureView skiaPictureView = (SkiaPictureView) this.f4285a;
        skiaPictureView.surfaceAvailable(surfaceHolder.getSurface(), getWidth(), getHeight(), true, skiaPictureView.f1951b);
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        this.f4285a.surfaceDestroyed();
    }
}
