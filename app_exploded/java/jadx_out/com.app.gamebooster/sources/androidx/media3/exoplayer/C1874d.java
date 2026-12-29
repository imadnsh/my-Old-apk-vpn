package androidx.media3.exoplayer;

import androidx.media3.common.Player;
import androidx.media3.common.util.ListenerSet;

/* renamed from: androidx.media3.exoplayer.d */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class C1874d implements ListenerSet.Event {

    /* renamed from: a */
    public final /* synthetic */ int f21209a;

    /* renamed from: b */
    public final /* synthetic */ boolean f21210b;

    public /* synthetic */ C1874d(boolean z, int i) {
        this.f21209a = i;
        this.f21210b = z;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        switch (this.f21209a) {
            case 0:
                ((Player.Listener) obj).onSkipSilenceEnabledChanged(this.f21210b);
                break;
            case 1:
                ((Player.Listener) obj).onShuffleModeEnabledChanged(this.f21210b);
                break;
            default:
                ((Player.Listener) obj).onSkipSilenceEnabledChanged(this.f21210b);
                break;
        }
    }
}
