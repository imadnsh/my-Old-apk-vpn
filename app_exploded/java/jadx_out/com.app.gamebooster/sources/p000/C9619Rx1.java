package p000;

import android.media.MediaPlayer;
import com.vungle.ads.internal.p022ui.view.TextureViewSurfaceTextureListenerC6324d;

/* renamed from: Rx1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final /* synthetic */ class C9619Rx1 implements MediaPlayer.OnCompletionListener {

    /* renamed from: a */
    public final /* synthetic */ int f13541a;

    /* renamed from: b */
    public final /* synthetic */ Object f13542b;

    public /* synthetic */ C9619Rx1(Object obj, int i) {
        this.f13541a = i;
        this.f13542b = obj;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public final void onCompletion(MediaPlayer mediaPlayer) {
        switch (this.f13541a) {
            case 0:
                ((C9673Sx1) this.f13542b).f14270k = false;
                break;
            default:
                TextureViewSurfaceTextureListenerC6324d.m28427b((TextureViewSurfaceTextureListenerC6324d) this.f13542b, mediaPlayer);
                break;
        }
    }
}
