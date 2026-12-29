package p000;

import android.os.Bundle;

/* renamed from: BI */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class RunnableC0086BI implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f940a;

    /* renamed from: b */
    public final /* synthetic */ String f941b;

    /* renamed from: c */
    public final /* synthetic */ Bundle f942c;

    /* renamed from: d */
    public final /* synthetic */ BinderC0347FI f943d;

    public /* synthetic */ RunnableC0086BI(BinderC0347FI binderC0347FI, String str, Bundle bundle, int i) {
        this.f940a = i;
        this.f943d = binderC0347FI;
        this.f941b = str;
        this.f942c = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f940a) {
            case 0:
                this.f943d.f4134b.extraCallback(this.f941b, this.f942c);
                break;
            default:
                this.f943d.f4134b.onPostMessage(this.f941b, this.f942c);
                break;
        }
    }
}
