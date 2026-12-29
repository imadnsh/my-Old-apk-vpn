package p000;

import com.facebook.react.bridge.CatalystInstanceImpl;

/* renamed from: Pu */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class RunnableC1062Pu implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f11999a;

    /* renamed from: b */
    public final /* synthetic */ CatalystInstanceImpl f12000b;

    public /* synthetic */ RunnableC1062Pu(CatalystInstanceImpl catalystInstanceImpl, int i) {
        this.f11999a = i;
        this.f12000b = catalystInstanceImpl;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f11999a) {
            case 0:
                this.f12000b.lambda$destroy$2();
                break;
            case 1:
                this.f12000b.lambda$destroy$1();
                break;
            case 2:
                this.f12000b.lambda$onNativeException$6();
                break;
            case 3:
                this.f12000b.lambda$destroy$0();
                break;
            case 4:
                this.f12000b.lambda$incrementPendingJSCalls$4();
                break;
            case 5:
                this.f12000b.lambda$initialize$3();
                break;
            default:
                this.f12000b.lambda$decrementPendingJSCalls$5();
                break;
        }
    }
}
