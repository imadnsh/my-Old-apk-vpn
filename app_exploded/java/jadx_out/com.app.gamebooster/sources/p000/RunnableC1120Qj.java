package p000;

import androidx.media3.common.util.Util;

/* renamed from: Qj */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class RunnableC1120Qj implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f12627a;

    /* renamed from: b */
    public final /* synthetic */ C10251bA2 f12628b;

    /* renamed from: c */
    public final /* synthetic */ C1507Wj f12629c;

    public /* synthetic */ RunnableC1120Qj(C10251bA2 c10251bA2, C1507Wj c1507Wj, int i) {
        this.f12627a = i;
        this.f12628b = c10251bA2;
        this.f12629c = c1507Wj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f12627a) {
            case 0:
                ((InterfaceC1440Vj) Util.castNonNull((InterfaceC1440Vj) this.f12628b.f21692b)).onAudioTrackInitialized(this.f12629c);
                break;
            default:
                ((InterfaceC1440Vj) Util.castNonNull((InterfaceC1440Vj) this.f12628b.f21692b)).onAudioTrackReleased(this.f12629c);
                break;
        }
    }
}
