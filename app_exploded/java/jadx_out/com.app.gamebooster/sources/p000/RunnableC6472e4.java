package p000;

import com.adjust.sdk.ActivityHandler;
import com.adjust.sdk.AdjustEvent;

/* renamed from: e4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final /* synthetic */ class RunnableC6472e4 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f43784a;

    /* renamed from: b */
    public final /* synthetic */ ActivityHandler f43785b;

    /* renamed from: c */
    public final /* synthetic */ AdjustEvent f43786c;

    public /* synthetic */ RunnableC6472e4(ActivityHandler activityHandler, AdjustEvent adjustEvent, int i) {
        this.f43784a = i;
        this.f43785b = activityHandler;
        this.f43786c = adjustEvent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f43784a) {
            case 0:
                this.f43785b.lambda$trackEvent$3(this.f43786c);
                break;
            default:
                this.f43785b.lambda$trackEvent$4(this.f43786c);
                break;
        }
    }
}
