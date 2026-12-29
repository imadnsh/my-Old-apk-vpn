package p000;

import com.adjust.sdk.ActivityHandler;
import com.adjust.sdk.AdjustAttribution;
import com.adjust.sdk.OnAttributionReadListener;

/* renamed from: t4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class RunnableC8144t4 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f57531a;

    /* renamed from: b */
    public final /* synthetic */ OnAttributionReadListener f57532b;

    /* renamed from: c */
    public final /* synthetic */ ActivityHandler f57533c;

    public /* synthetic */ RunnableC8144t4(ActivityHandler activityHandler, OnAttributionReadListener onAttributionReadListener, int i) {
        this.f57531a = i;
        this.f57533c = activityHandler;
        this.f57532b = onAttributionReadListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AdjustAttribution adjustAttribution;
        AdjustAttribution adjustAttribution2;
        switch (this.f57531a) {
            case 0:
                adjustAttribution = this.f57533c.attribution;
                this.f57532b.onAttributionRead(adjustAttribution);
                break;
            default:
                adjustAttribution2 = this.f57533c.attribution;
                this.f57532b.onAttributionRead(adjustAttribution2);
                break;
        }
    }
}
