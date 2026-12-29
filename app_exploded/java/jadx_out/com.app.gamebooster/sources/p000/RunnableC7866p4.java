package p000;

import com.adjust.sdk.ActivityHandler;

/* renamed from: p4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class RunnableC7866p4 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f54545a;

    /* renamed from: b */
    public final /* synthetic */ ActivityHandler f54546b;

    /* renamed from: c */
    public final /* synthetic */ boolean f54547c;

    /* renamed from: d */
    public final /* synthetic */ String f54548d;

    public /* synthetic */ RunnableC7866p4(ActivityHandler activityHandler, boolean z, String str, int i) {
        this.f54545a = i;
        this.f54546b = activityHandler;
        this.f54547c = z;
        this.f54548d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f54545a) {
            case 0:
                this.f54546b.lambda$setPushToken$33(this.f54547c, this.f54548d);
                break;
            default:
                this.f54546b.lambda$setPushToken$32(this.f54547c, this.f54548d);
                break;
        }
    }
}
