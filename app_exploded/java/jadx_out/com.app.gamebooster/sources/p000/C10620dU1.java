package p000;

import androidx.media3.common.SimpleBasePlayer;

/* renamed from: dU1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class C10620dU1 implements InterfaceC11861l32 {

    /* renamed from: a */
    public final /* synthetic */ int f43394a;

    /* renamed from: b */
    public final /* synthetic */ SimpleBasePlayer.State f43395b;

    /* renamed from: c */
    public final /* synthetic */ boolean f43396c;

    public /* synthetic */ C10620dU1(SimpleBasePlayer.State state, boolean z, int i) {
        this.f43394a = i;
        this.f43395b = state;
        this.f43396c = z;
    }

    @Override // p000.InterfaceC11861l32
    public final Object get() {
        SimpleBasePlayer.State lambda$setPlayWhenReady$1;
        SimpleBasePlayer.State lambda$setShuffleModeEnabled$9;
        SimpleBasePlayer.State lambda$setDeviceMuted$28;
        SimpleBasePlayer.State lambda$setDeviceMuted$29;
        switch (this.f43394a) {
            case 0:
                lambda$setPlayWhenReady$1 = SimpleBasePlayer.lambda$setPlayWhenReady$1(this.f43395b, this.f43396c);
                return lambda$setPlayWhenReady$1;
            case 1:
                lambda$setShuffleModeEnabled$9 = SimpleBasePlayer.lambda$setShuffleModeEnabled$9(this.f43395b, this.f43396c);
                return lambda$setShuffleModeEnabled$9;
            case 2:
                lambda$setDeviceMuted$28 = SimpleBasePlayer.lambda$setDeviceMuted$28(this.f43395b, this.f43396c);
                return lambda$setDeviceMuted$28;
            default:
                lambda$setDeviceMuted$29 = SimpleBasePlayer.lambda$setDeviceMuted$29(this.f43395b, this.f43396c);
                return lambda$setDeviceMuted$29;
        }
    }
}
