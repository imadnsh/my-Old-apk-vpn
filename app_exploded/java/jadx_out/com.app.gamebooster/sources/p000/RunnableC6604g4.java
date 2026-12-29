package p000;

import com.adjust.sdk.ActivityHandler;

/* renamed from: g4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final /* synthetic */ class RunnableC6604g4 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f45363a;

    /* renamed from: b */
    public final /* synthetic */ ActivityHandler f45364b;

    /* renamed from: c */
    public final /* synthetic */ String f45365c;

    public /* synthetic */ RunnableC6604g4(ActivityHandler activityHandler, String str, int i) {
        this.f45363a = i;
        this.f45364b = activityHandler;
        this.f45365c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f45363a) {
            case 0:
                this.f45364b.lambda$setExternalDeviceIdInDelay$51(this.f45365c);
                break;
            case 1:
                this.f45364b.lambda$removeGlobalPartnerParameter$27(this.f45365c);
                break;
            default:
                this.f45364b.lambda$removeGlobalCallbackParameter$25(this.f45365c);
                break;
        }
    }
}
