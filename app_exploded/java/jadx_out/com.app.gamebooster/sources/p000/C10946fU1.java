package p000;

import androidx.media3.common.SimpleBasePlayer;

/* renamed from: fU1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class C10946fU1 implements InterfaceC11861l32 {

    /* renamed from: a */
    public final /* synthetic */ int f44995a;

    /* renamed from: b */
    public final /* synthetic */ SimpleBasePlayer.State f44996b;

    /* renamed from: c */
    public final /* synthetic */ int f44997c;

    public /* synthetic */ C10946fU1(SimpleBasePlayer.State state, int i, int i2) {
        this.f44995a = i2;
        this.f44996b = state;
        this.f44997c = i;
    }

    @Override // p000.InterfaceC11861l32
    public final Object get() {
        SimpleBasePlayer.State lambda$setDeviceVolume$22;
        SimpleBasePlayer.State lambda$setDeviceVolume$23;
        SimpleBasePlayer.State lambda$setRepeatMode$8;
        switch (this.f44995a) {
            case 0:
                lambda$setDeviceVolume$22 = SimpleBasePlayer.lambda$setDeviceVolume$22(this.f44996b, this.f44997c);
                return lambda$setDeviceVolume$22;
            case 1:
                lambda$setDeviceVolume$23 = SimpleBasePlayer.lambda$setDeviceVolume$23(this.f44996b, this.f44997c);
                return lambda$setDeviceVolume$23;
            default:
                lambda$setRepeatMode$8 = SimpleBasePlayer.lambda$setRepeatMode$8(this.f44996b, this.f44997c);
                return lambda$setRepeatMode$8;
        }
    }
}
