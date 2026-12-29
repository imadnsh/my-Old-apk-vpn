package com.vungle.ads.internal.p022ui.view;

import android.media.MediaPlayer;
import java.lang.ref.WeakReference;
import p000.AbstractC10379bz0;

/* renamed from: com.vungle.ads.internal.ui.view.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class RunnableC6321a implements Runnable {

    /* renamed from: a */
    public final WeakReference f42665a;

    public RunnableC6321a(TextureViewSurfaceTextureListenerC6324d textureViewSurfaceTextureListenerC6324d) {
        AbstractC10379bz0.m10865q(textureViewSurfaceTextureListenerC6324d, "adVideoView");
        this.f42665a = new WeakReference(textureViewSurfaceTextureListenerC6324d);
    }

    @Override // java.lang.Runnable
    public final void run() {
        MediaPlayer mediaPlayer;
        TextureViewSurfaceTextureListenerC6324d textureViewSurfaceTextureListenerC6324d = (TextureViewSurfaceTextureListenerC6324d) this.f42665a.get();
        if (textureViewSurfaceTextureListenerC6324d == null) {
            return;
        }
        textureViewSurfaceTextureListenerC6324d.m28430b();
        if (!textureViewSurfaceTextureListenerC6324d.f42675i.get() || (mediaPlayer = textureViewSurfaceTextureListenerC6324d.f42673g) == null || !mediaPlayer.isPlaying() || textureViewSurfaceTextureListenerC6324d.f42683q) {
            return;
        }
        textureViewSurfaceTextureListenerC6324d.f42689w.postDelayed(this, 1000L);
    }
}
