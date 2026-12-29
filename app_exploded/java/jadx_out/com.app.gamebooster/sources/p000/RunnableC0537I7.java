package p000;

import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.executor.C5940j;

/* renamed from: I7 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class RunnableC0537I7 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f6197a;

    /* renamed from: b */
    public final /* synthetic */ C5940j f6198b;

    public /* synthetic */ RunnableC0537I7(C5940j c5940j, int i) {
        this.f6197a = i;
        this.f6198b = c5940j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6197a) {
            case 0:
                AnalyticsClient.m27567a(this.f6198b);
                break;
            case 1:
                C5940j.m27783c(this.f6198b);
                break;
            case 2:
                C5940j.m27781a(this.f6198b);
                break;
            default:
                C5940j.m27782b(this.f6198b);
                break;
        }
    }
}
