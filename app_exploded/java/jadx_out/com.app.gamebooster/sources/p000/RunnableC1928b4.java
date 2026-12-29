package p000;

import com.adjust.sdk.ActivityHandler;

/* renamed from: b4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final /* synthetic */ class RunnableC1928b4 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f21643a;

    /* renamed from: b */
    public final /* synthetic */ ActivityHandler f21644b;

    /* renamed from: c */
    public final /* synthetic */ boolean f21645c;

    public /* synthetic */ RunnableC1928b4(ActivityHandler activityHandler, boolean z, int i) {
        this.f21643a = i;
        this.f21644b = activityHandler;
        this.f21645c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f21643a) {
            case 0:
                this.f21644b.lambda$onActivityLifecycle$0(this.f21645c);
                break;
            case 1:
                this.f21644b.lambda$trackMeasurementConsent$39(this.f21645c);
                break;
            case 2:
                this.f21644b.lambda$setCoppaComplianceInDelay$49(this.f21645c);
                break;
            case 3:
                this.f21644b.lambda$setOfflineMode$7(this.f21645c);
                break;
            case 4:
                this.f21644b.lambda$setOfflineMode$8(this.f21645c);
                break;
            case 5:
                this.f21644b.lambda$setEnabled$6(this.f21645c);
                break;
            case 6:
                this.f21644b.lambda$setPlayStoreKidsComplianceInDelay$50(this.f21645c);
                break;
            case 7:
                this.f21644b.lambda$setEnabled$5(this.f21645c);
                break;
            default:
                this.f21644b.lambda$onActivityLifecycle$1(this.f21645c);
                break;
        }
    }
}
