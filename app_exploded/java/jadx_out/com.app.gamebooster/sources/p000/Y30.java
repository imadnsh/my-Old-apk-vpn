package p000;

import androidx.media3.exoplayer.ExoPlayer;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class Y30 implements InterfaceC11861l32 {

    /* renamed from: a */
    public final /* synthetic */ int f18222a;

    /* renamed from: b */
    public final /* synthetic */ InterfaceC1376Ul f18223b;

    public /* synthetic */ Y30(InterfaceC1376Ul interfaceC1376Ul, int i) {
        this.f18222a = i;
        this.f18223b = interfaceC1376Ul;
    }

    @Override // p000.InterfaceC11861l32
    public final Object get() {
        InterfaceC1376Ul lambda$setBandwidthMeter$20;
        InterfaceC1376Ul lambda$new$12;
        switch (this.f18222a) {
            case 0:
                lambda$setBandwidthMeter$20 = ExoPlayer.Builder.lambda$setBandwidthMeter$20(this.f18223b);
                return lambda$setBandwidthMeter$20;
            default:
                lambda$new$12 = ExoPlayer.Builder.lambda$new$12(this.f18223b);
                return lambda$new$12;
        }
    }
}
