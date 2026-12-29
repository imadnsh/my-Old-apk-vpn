package p000;

import com.adjust.sdk.ActivityHandler;
import com.adjust.sdk.OnIsEnabledListener;

/* renamed from: i4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final /* synthetic */ class RunnableC6735i4 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f46858a;

    /* renamed from: b */
    public final /* synthetic */ ActivityHandler f46859b;

    /* renamed from: c */
    public final /* synthetic */ OnIsEnabledListener f46860c;

    public /* synthetic */ RunnableC6735i4(ActivityHandler activityHandler, OnIsEnabledListener onIsEnabledListener, int i) {
        this.f46858a = i;
        this.f46859b = activityHandler;
        this.f46860c = onIsEnabledListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f46858a) {
            case 0:
                this.f46859b.lambda$isEnabled$9(this.f46860c);
                break;
            case 1:
                this.f46859b.lambda$isEnabled$11(this.f46860c);
                break;
            default:
                this.f46859b.lambda$isEnabled$10(this.f46860c);
                break;
        }
    }
}
