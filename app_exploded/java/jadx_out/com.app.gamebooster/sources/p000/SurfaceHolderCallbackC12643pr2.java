package p000;

import android.view.SurfaceHolder;
import android.view.SurfaceView;
import com.shopify.reactnative.skia.WebGPUView;

/* renamed from: pr2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class SurfaceHolderCallbackC12643pr2 extends SurfaceView implements SurfaceHolder.Callback {

    /* renamed from: a */
    public WebGPUView f55147a;

    @Override // android.view.SurfaceView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f55147a.m27036l();
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        this.f55147a.m27034i(surfaceHolder.getSurface());
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        this.f55147a.m27035k(surfaceHolder.getSurface());
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        this.f55147a.m27036l();
    }
}
