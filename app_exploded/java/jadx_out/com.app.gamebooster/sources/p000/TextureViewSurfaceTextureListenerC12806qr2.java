package p000;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import com.shopify.reactnative.skia.WebGPUView;

/* renamed from: qr2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class TextureViewSurfaceTextureListenerC12806qr2 extends TextureView implements TextureView.SurfaceTextureListener {

    /* renamed from: a */
    public WebGPUView f55821a;

    /* renamed from: b */
    public Surface f55822b;

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        Surface surface = new Surface(surfaceTexture);
        this.f55822b = surface;
        this.f55821a.m27035k(surface);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        this.f55821a.m27036l();
        Surface surface = this.f55822b;
        if (surface == null) {
            return true;
        }
        surface.release();
        this.f55822b = null;
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        this.f55821a.m27034i(this.f55822b);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
