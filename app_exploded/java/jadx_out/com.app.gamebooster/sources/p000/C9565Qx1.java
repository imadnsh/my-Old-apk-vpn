package p000;

import android.media.MediaPlayer;
import com.vungle.ads.internal.p022ui.view.TextureViewSurfaceTextureListenerC6324d;

/* renamed from: Qx1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class C9565Qx1 implements MediaPlayer.OnPreparedListener {

    /* renamed from: a */
    public final /* synthetic */ int f12808a;

    /* renamed from: b */
    public final /* synthetic */ Object f12809b;

    public /* synthetic */ C9565Qx1(Object obj, int i) {
        this.f12808a = i;
        this.f12809b = obj;
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public final void onPrepared(MediaPlayer mediaPlayer) {
        switch (this.f12808a) {
            case 0:
                C9673Sx1 c9673Sx1 = (C9673Sx1) this.f12809b;
                c9673Sx1.f14265f = mediaPlayer.getDuration();
                c9673Sx1.f14272m = true;
                mediaPlayer.setLooping(c9673Sx1.f14271l);
                if (c9673Sx1.f14273n) {
                    mediaPlayer.start();
                    c9673Sx1.f14270k = true;
                    c9673Sx1.f14273n = false;
                    break;
                }
                break;
            default:
                TextureViewSurfaceTextureListenerC6324d.m28424a((TextureViewSurfaceTextureListenerC6324d) this.f12809b, mediaPlayer);
                break;
        }
    }
}
