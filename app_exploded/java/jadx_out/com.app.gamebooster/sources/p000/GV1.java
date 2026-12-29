package p000;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.util.Log;
import android.view.TextureView;
import com.shopify.reactnative.skia.SkiaPictureView;
import io.sentry.android.core.AbstractC6925S;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class GV1 extends TextureView implements TextureView.SurfaceTextureListener {

    /* renamed from: a */
    public final String f5042a;

    /* renamed from: b */
    public final CV1 f5043b;

    public GV1(Context context, CV1 cv1) {
        super(context);
        this.f5042a = "SkiaTextureView";
        this.f5043b = cv1;
        setOpaque(false);
        setSurfaceTextureListener(this);
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        Log.i(this.f5042a, "onSurfaceTextureAvailable:  " + i + "x" + i2);
        SkiaPictureView skiaPictureView = (SkiaPictureView) this.f5043b;
        boolean z = skiaPictureView.f1951b;
        if (z) {
            AbstractC6925S.m30769z("SkiaView", "highBitDepth requires the opaque prop on Android, falling back to the 8-bit format");
            z = false;
        }
        skiaPictureView.surfaceAvailable(surfaceTexture, i, i2, false, z);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        this.f5043b.surfaceDestroyed();
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        Log.i(this.f5042a, "onSurfaceTextureSizeChanged:  " + i + "x" + i2);
        SkiaPictureView skiaPictureView = (SkiaPictureView) this.f5043b;
        skiaPictureView.getClass();
        Log.i("SkiaView", "onSurfaceTextureSizeChanged " + i + "/" + i2);
        boolean z = skiaPictureView.f1951b;
        if (z) {
            AbstractC6925S.m30769z("SkiaView", "highBitDepth requires the opaque prop on Android, falling back to the 8-bit format");
            z = false;
        }
        skiaPictureView.surfaceSizeChanged(surfaceTexture, i, i2, false, z);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
