package p000;

import com.adjust.sdk.ActivityHandler;

/* renamed from: a4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class RunnableC1727a4 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f19797a;

    /* renamed from: b */
    public final /* synthetic */ ActivityHandler f19798b;

    public /* synthetic */ RunnableC1727a4(ActivityHandler activityHandler, int i) {
        this.f19797a = i;
        this.f19798b = activityHandler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f19797a) {
            case 0:
                this.f19798b.lambda$sendPreinstallReferrer$19();
                break;
            case 1:
                this.f19798b.lambda$removeGlobalPartnerParameters$31();
                break;
            case 2:
                this.f19798b.lambda$endFirstSessionDelay$48();
                break;
            case 3:
                this.f19798b.lambda$sendPreinstallReferrer$18();
                break;
            case 4:
                this.f19798b.lambda$sendReftagReferrer$17();
                break;
            case 5:
                this.f19798b.lambda$removeGlobalCallbackParameters$29();
                break;
            case 6:
                this.f19798b.lambda$gdprForgetMe$34();
                break;
            case 7:
                this.f19798b.lambda$gdprForgetMe$35();
                break;
            default:
                this.f19798b.lambda$sendReftagReferrer$16();
                break;
        }
    }
}
