package p000;

import androidx.media3.exoplayer.ExoPlayer;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class Z30 implements InterfaceC11861l32 {

    /* renamed from: a */
    public final /* synthetic */ int f18968a;

    /* renamed from: b */
    public final /* synthetic */ AbstractC10968fd2 f18969b;

    public /* synthetic */ Z30(AbstractC10968fd2 abstractC10968fd2, int i) {
        this.f18968a = i;
        this.f18969b = abstractC10968fd2;
    }

    @Override // p000.InterfaceC11861l32
    public final Object get() {
        AbstractC10968fd2 lambda$new$10;
        AbstractC10968fd2 lambda$setTrackSelector$18;
        switch (this.f18968a) {
            case 0:
                lambda$new$10 = ExoPlayer.Builder.lambda$new$10(this.f18969b);
                return lambda$new$10;
            default:
                lambda$setTrackSelector$18 = ExoPlayer.Builder.lambda$setTrackSelector$18(this.f18969b);
                return lambda$setTrackSelector$18;
        }
    }
}
