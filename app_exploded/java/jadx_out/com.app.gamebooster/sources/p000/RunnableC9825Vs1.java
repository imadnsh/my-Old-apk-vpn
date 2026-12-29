package p000;

import androidx.media3.common.util.Assertions;

/* renamed from: Vs1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class RunnableC9825Vs1 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f16545a;

    /* renamed from: b */
    public final /* synthetic */ C10362bt1 f16546b;

    public /* synthetic */ RunnableC9825Vs1(C10362bt1 c10362bt1, int i) {
        this.f16545a = i;
        this.f16546b = c10362bt1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f16545a) {
            case 0:
                this.f16546b.f22096H = true;
                break;
            case 1:
                this.f16546b.m10754y();
                break;
            default:
                C10362bt1 c10362bt1 = this.f16546b;
                if (!c10362bt1.f22102N) {
                    ((InterfaceC11931lY0) Assertions.checkNotNull(c10362bt1.f22120r)).onContinueLoadingRequested(c10362bt1);
                    break;
                }
                break;
        }
    }
}
