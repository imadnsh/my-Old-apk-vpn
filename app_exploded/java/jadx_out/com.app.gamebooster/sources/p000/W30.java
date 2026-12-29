package p000;

import androidx.media3.exoplayer.ExoPlayer;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* synthetic */ class W30 implements InterfaceC11861l32 {

    /* renamed from: a */
    public final /* synthetic */ int f16683a;

    /* renamed from: b */
    public final /* synthetic */ WG1 f16684b;

    public /* synthetic */ W30(WG1 wg1, int i) {
        this.f16683a = i;
        this.f16684b = wg1;
    }

    @Override // p000.InterfaceC11861l32
    public final Object get() {
        WG1 lambda$setRenderersFactory$16;
        WG1 lambda$new$6;
        WG1 lambda$new$2;
        WG1 lambda$new$8;
        switch (this.f16683a) {
            case 0:
                lambda$setRenderersFactory$16 = ExoPlayer.Builder.lambda$setRenderersFactory$16(this.f16684b);
                return lambda$setRenderersFactory$16;
            case 1:
                lambda$new$6 = ExoPlayer.Builder.lambda$new$6(this.f16684b);
                return lambda$new$6;
            case 2:
                lambda$new$2 = ExoPlayer.Builder.lambda$new$2(this.f16684b);
                return lambda$new$2;
            default:
                lambda$new$8 = ExoPlayer.Builder.lambda$new$8(this.f16684b);
                return lambda$new$8;
        }
    }
}
