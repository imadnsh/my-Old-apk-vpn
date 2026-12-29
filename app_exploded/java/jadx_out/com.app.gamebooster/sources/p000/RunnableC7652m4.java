package p000;

import com.adjust.sdk.ActivityHandler;
import com.adjust.sdk.AdjustDeeplink;

/* renamed from: m4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class RunnableC7652m4 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f52065a;

    /* renamed from: b */
    public final /* synthetic */ ActivityHandler f52066b;

    /* renamed from: c */
    public final /* synthetic */ AdjustDeeplink f52067c;

    /* renamed from: d */
    public final /* synthetic */ long f52068d;

    public /* synthetic */ RunnableC7652m4(ActivityHandler activityHandler, AdjustDeeplink adjustDeeplink, long j, int i) {
        this.f52065a = i;
        this.f52066b = activityHandler;
        this.f52067c = adjustDeeplink;
        this.f52068d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f52065a) {
            case 0:
                this.f52066b.lambda$processDeeplink$13(this.f52067c, this.f52068d);
                break;
            case 1:
                this.f52066b.lambda$processDeeplink$12(this.f52067c, this.f52068d);
                break;
            case 2:
                this.f52066b.lambda$processAndResolveDeeplink$14(this.f52067c, this.f52068d);
                break;
            default:
                this.f52066b.lambda$processAndResolveDeeplink$15(this.f52067c, this.f52068d);
                break;
        }
    }
}
