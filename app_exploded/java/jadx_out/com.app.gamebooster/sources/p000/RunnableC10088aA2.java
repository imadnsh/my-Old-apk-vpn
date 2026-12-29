package p000;

import com.applovin.impl.C2613j0;

/* renamed from: aA2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final /* synthetic */ class RunnableC10088aA2 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f19872a;

    /* renamed from: b */
    public final /* synthetic */ C2613j0 f19873b;

    public /* synthetic */ RunnableC10088aA2(C2613j0 c2613j0, int i) {
        this.f19872a = i;
        this.f19873b = c2613j0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f19872a) {
            case 0:
                this.f19873b.m12694e();
                break;
            case 1:
                this.f19873b.m12696f();
                break;
            case 2:
                this.f19873b.m12684a();
                break;
            default:
                this.f19873b.m12691d();
                break;
        }
    }
}
