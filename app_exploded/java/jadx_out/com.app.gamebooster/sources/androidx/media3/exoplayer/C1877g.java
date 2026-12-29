package androidx.media3.exoplayer;

import androidx.media3.common.Player;
import androidx.media3.common.util.ListenerSet;

/* renamed from: androidx.media3.exoplayer.g */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class C1877g implements ListenerSet.Event {

    /* renamed from: a */
    public final /* synthetic */ int f21215a;

    /* renamed from: b */
    public final /* synthetic */ int f21216b;

    public /* synthetic */ C1877g(int i, int i2) {
        this.f21215a = i2;
        this.f21216b = i;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        switch (this.f21215a) {
            case 0:
                ((Player.Listener) obj).onAudioSessionIdChanged(this.f21216b);
                break;
            default:
                ((Player.Listener) obj).onRepeatModeChanged(this.f21216b);
                break;
        }
    }
}
