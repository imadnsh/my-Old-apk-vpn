package p000;

import androidx.media3.exoplayer.ExoPlayer;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class T30 implements InterfaceC11861l32 {

    /* renamed from: a */
    public final /* synthetic */ int f14359a;

    /* renamed from: b */
    public final /* synthetic */ WP0 f14360b;

    public /* synthetic */ T30(WP0 wp0, int i) {
        this.f14359a = i;
        this.f14360b = wp0;
    }

    @Override // p000.InterfaceC11861l32
    public final Object get() {
        WP0 lambda$setLoadControl$19;
        WP0 lambda$new$11;
        switch (this.f14359a) {
            case 0:
                lambda$setLoadControl$19 = ExoPlayer.Builder.lambda$setLoadControl$19(this.f14360b);
                return lambda$setLoadControl$19;
            default:
                lambda$new$11 = ExoPlayer.Builder.lambda$new$11(this.f14360b);
                return lambda$new$11;
        }
    }
}
