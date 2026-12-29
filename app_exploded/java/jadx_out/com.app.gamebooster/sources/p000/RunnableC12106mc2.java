package p000;

import androidx.appcompat.widget.Toolbar;

/* renamed from: mc2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final /* synthetic */ class RunnableC12106mc2 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f52607a;

    /* renamed from: b */
    public final /* synthetic */ Toolbar f52608b;

    public /* synthetic */ RunnableC12106mc2(Toolbar toolbar, int i) {
        this.f52607a = i;
        this.f52608b = toolbar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f52607a) {
            case 0:
                C12434oc2 c12434oc2 = this.f52608b.f20516M;
                C13566vZ0 c13566vZ0 = c12434oc2 == null ? null : c12434oc2.f54102b;
                if (c13566vZ0 != null) {
                    c13566vZ0.collapseActionView();
                    break;
                }
                break;
            default:
                this.f52608b.m9411m();
                break;
        }
    }
}
