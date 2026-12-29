package p000;

import android.os.Bundle;

/* renamed from: AI */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class RunnableC0020AI implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f138a;

    /* renamed from: b */
    public final /* synthetic */ Bundle f139b;

    /* renamed from: c */
    public final /* synthetic */ BinderC0347FI f140c;

    public /* synthetic */ RunnableC0020AI(BinderC0347FI binderC0347FI, Bundle bundle, int i) {
        this.f138a = i;
        this.f140c = binderC0347FI;
        this.f139b = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f138a) {
            case 0:
                this.f140c.f4134b.onUnminimized(this.f139b);
                break;
            case 1:
                this.f140c.f4134b.onMessageChannelReady(this.f139b);
                break;
            case 2:
                this.f140c.f4134b.onWarmupCompleted(this.f139b);
                break;
            default:
                this.f140c.f4134b.onMinimized(this.f139b);
                break;
        }
    }
}
