package p000;

import com.ironsource.InterfaceC3657Ub;

/* renamed from: Wl */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class RunnableC1509Wl implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f17164a;

    /* renamed from: b */
    public final /* synthetic */ InterfaceC3657Ub f17165b;

    public /* synthetic */ RunnableC1509Wl(InterfaceC3657Ub interfaceC3657Ub, int i) {
        this.f17164a = i;
        this.f17165b = interfaceC3657Ub;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f17164a) {
            case 0:
                this.f17165b.start();
                break;
            case 1:
                this.f17165b.start();
                break;
            default:
                this.f17165b.start();
                break;
        }
    }
}
