package p000;

import androidx.media3.common.VideoSize;

/* renamed from: BC */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class RunnableC0080BC implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f903a = 1;

    /* renamed from: b */
    public final /* synthetic */ InterfaceC10998fn2 f904b;

    public /* synthetic */ RunnableC0080BC(C0145CC c0145cc, InterfaceC10998fn2 interfaceC10998fn2) {
        this.f904b = interfaceC10998fn2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f903a) {
            case 0:
                this.f904b.getClass();
                break;
            default:
                this.f904b.mo5894b();
                break;
        }
    }

    public /* synthetic */ RunnableC0080BC(C0145CC c0145cc, InterfaceC10998fn2 interfaceC10998fn2, VideoSize videoSize) {
        this.f904b = interfaceC10998fn2;
    }
}
