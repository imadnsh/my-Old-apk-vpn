package p000;

import androidx.media3.common.SimpleBasePlayer;

/* renamed from: iU1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class C11435iU1 implements InterfaceC11861l32 {

    /* renamed from: a */
    public final /* synthetic */ int f47141a;

    /* renamed from: b */
    public final /* synthetic */ SimpleBasePlayer.State f47142b;

    public /* synthetic */ C11435iU1(SimpleBasePlayer.State state, int i) {
        this.f47141a = i;
        this.f47142b = state;
    }

    @Override // p000.InterfaceC11861l32
    public final Object get() {
        switch (this.f47141a) {
            case 0:
                return SimpleBasePlayer.lambda$setVideoSurface$17(this.f47142b);
            case 1:
                return SimpleBasePlayer.lambda$increaseDeviceVolume$25(this.f47142b);
            case 2:
                return SimpleBasePlayer.lambda$decreaseDeviceVolume$26(this.f47142b);
            case 3:
                return SimpleBasePlayer.lambda$release$13(this.f47142b);
            case 4:
                return SimpleBasePlayer.lambda$clearVideoOutput$21(this.f47142b);
            case 5:
                return SimpleBasePlayer.lambda$increaseDeviceVolume$24(this.f47142b);
            case 6:
                return SimpleBasePlayer.lambda$stop$12(this.f47142b);
            case 7:
                return SimpleBasePlayer.lambda$prepare$7(this.f47142b);
            default:
                return SimpleBasePlayer.lambda$decreaseDeviceVolume$27(this.f47142b);
        }
    }
}
