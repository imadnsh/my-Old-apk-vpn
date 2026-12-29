package p000;

import androidx.media3.exoplayer.ExoPlayer;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class X30 implements InterfaceC11861l32 {

    /* renamed from: a */
    public final /* synthetic */ int f17376a;

    /* renamed from: b */
    public final /* synthetic */ InterfaceC12749qY0 f17377b;

    public /* synthetic */ X30(InterfaceC12749qY0 interfaceC12749qY0, int i) {
        this.f17376a = i;
        this.f17377b = interfaceC12749qY0;
    }

    @Override // p000.InterfaceC11861l32
    public final Object get() {
        InterfaceC12749qY0 lambda$new$7;
        InterfaceC12749qY0 lambda$new$9;
        InterfaceC12749qY0 lambda$new$5;
        InterfaceC12749qY0 lambda$setMediaSourceFactory$17;
        switch (this.f17376a) {
            case 0:
                lambda$new$7 = ExoPlayer.Builder.lambda$new$7(this.f17377b);
                return lambda$new$7;
            case 1:
                lambda$new$9 = ExoPlayer.Builder.lambda$new$9(this.f17377b);
                return lambda$new$9;
            case 2:
                lambda$new$5 = ExoPlayer.Builder.lambda$new$5(this.f17377b);
                return lambda$new$5;
            default:
                lambda$setMediaSourceFactory$17 = ExoPlayer.Builder.lambda$setMediaSourceFactory$17(this.f17377b);
                return lambda$setMediaSourceFactory$17;
        }
    }
}
