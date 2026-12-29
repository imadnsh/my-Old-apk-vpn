package p000;

import com.adjust.sdk.ActivityHandler;
import com.adjust.sdk.AdjustAdRevenue;

/* renamed from: d4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final /* synthetic */ class RunnableC6407d4 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f43050a;

    /* renamed from: b */
    public final /* synthetic */ ActivityHandler f43051b;

    /* renamed from: c */
    public final /* synthetic */ AdjustAdRevenue f43052c;

    public /* synthetic */ RunnableC6407d4(ActivityHandler activityHandler, AdjustAdRevenue adjustAdRevenue, int i) {
        this.f43050a = i;
        this.f43051b = activityHandler;
        this.f43052c = adjustAdRevenue;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f43050a) {
            case 0:
                this.f43051b.lambda$trackAdRevenue$41(this.f43052c);
                break;
            default:
                this.f43051b.lambda$trackAdRevenue$40(this.f43052c);
                break;
        }
    }
}
