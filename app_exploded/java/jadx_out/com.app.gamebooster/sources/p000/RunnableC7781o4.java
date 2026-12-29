package p000;

import com.adjust.sdk.ActivityHandler;

/* renamed from: o4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class RunnableC7781o4 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f53718a;

    /* renamed from: b */
    public final /* synthetic */ ActivityHandler f53719b;

    /* renamed from: c */
    public final /* synthetic */ String f53720c;

    /* renamed from: d */
    public final /* synthetic */ String f53721d;

    public /* synthetic */ RunnableC7781o4(ActivityHandler activityHandler, String str, String str2, int i) {
        this.f53718a = i;
        this.f53719b = activityHandler;
        this.f53720c = str;
        this.f53721d = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f53718a) {
            case 0:
                this.f53719b.lambda$addGlobalPartnerParameter$23(this.f53720c, this.f53721d);
                break;
            default:
                this.f53719b.lambda$addGlobalCallbackParameter$21(this.f53720c, this.f53721d);
                break;
        }
    }
}
