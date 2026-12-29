package io.sentry.android.core;

import io.sentry.AbstractC7429z2;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: io.sentry.android.core.D0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6897D0 extends AbstractC7429z2 {
    @Override // io.sentry.AbstractC7429z2
    /* renamed from: b */
    public final void mo30657b(boolean z) {
        super.mo30657b(z);
        if (z) {
            mo30656a("android.webkit.WebView");
            mo30656a("android.widget.VideoView");
            mo30656a("androidx.camera.view.PreviewView");
            mo30656a("androidx.media3.ui.PlayerView");
            mo30656a("com.google.android.exoplayer2.ui.PlayerView");
            mo30656a("com.google.android.exoplayer2.ui.StyledPlayerView");
            return;
        }
        CopyOnWriteArraySet copyOnWriteArraySet = this.f49534a;
        copyOnWriteArraySet.remove("android.webkit.WebView");
        copyOnWriteArraySet.remove("android.widget.VideoView");
        copyOnWriteArraySet.remove("androidx.camera.view.PreviewView");
        copyOnWriteArraySet.remove("androidx.media3.ui.PlayerView");
        copyOnWriteArraySet.remove("com.google.android.exoplayer2.ui.PlayerView");
        copyOnWriteArraySet.remove("com.google.android.exoplayer2.ui.StyledPlayerView");
    }

    @Override // io.sentry.AbstractC7429z2
    /* renamed from: d */
    public final void mo30659d() {
    }
}
