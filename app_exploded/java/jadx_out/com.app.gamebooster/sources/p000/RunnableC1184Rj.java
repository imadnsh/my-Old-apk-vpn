package p000;

import androidx.media3.common.util.Util;

/* renamed from: Rj */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class RunnableC1184Rj implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f13302a;

    /* renamed from: b */
    public final /* synthetic */ C10251bA2 f13303b;

    /* renamed from: c */
    public final /* synthetic */ Exception f13304c;

    public /* synthetic */ RunnableC1184Rj(C10251bA2 c10251bA2, Exception exc, int i) {
        this.f13302a = i;
        this.f13303b = c10251bA2;
        this.f13304c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f13302a) {
            case 0:
                ((InterfaceC1440Vj) Util.castNonNull((InterfaceC1440Vj) this.f13303b.f21692b)).onAudioCodecError(this.f13304c);
                break;
            default:
                ((InterfaceC1440Vj) Util.castNonNull((InterfaceC1440Vj) this.f13303b.f21692b)).onAudioSinkError(this.f13304c);
                break;
        }
    }
}
