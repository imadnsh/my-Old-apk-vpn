package p000;

import com.adjust.sdk.ActivityHandler;
import com.adjust.sdk.AdjustPlayStoreSubscription;

/* renamed from: h4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final /* synthetic */ class RunnableC6670h4 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f46024a;

    /* renamed from: b */
    public final /* synthetic */ ActivityHandler f46025b;

    /* renamed from: c */
    public final /* synthetic */ AdjustPlayStoreSubscription f46026c;

    public /* synthetic */ RunnableC6670h4(ActivityHandler activityHandler, AdjustPlayStoreSubscription adjustPlayStoreSubscription, int i) {
        this.f46024a = i;
        this.f46025b = activityHandler;
        this.f46026c = adjustPlayStoreSubscription;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f46024a) {
            case 0:
                this.f46025b.lambda$trackPlayStoreSubscription$42(this.f46026c);
                break;
            default:
                this.f46025b.lambda$trackPlayStoreSubscription$43(this.f46026c);
                break;
        }
    }
}
