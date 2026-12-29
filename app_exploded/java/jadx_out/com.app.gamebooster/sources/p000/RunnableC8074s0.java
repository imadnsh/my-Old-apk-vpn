package p000;

/* renamed from: s0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class RunnableC8074s0 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ boolean f56615a;

    /* renamed from: b */
    public final /* synthetic */ InterfaceC0487HK f56616b;

    /* renamed from: c */
    public final /* synthetic */ boolean f56617c;

    /* renamed from: d */
    public final /* synthetic */ AbstractC8140t0 f56618d;

    public RunnableC8074s0(AbstractC8140t0 abstractC8140t0, boolean z, InterfaceC0487HK interfaceC0487HK, boolean z2) {
        this.f56618d = abstractC8140t0;
        this.f56615a = z;
        this.f56616b = interfaceC0487HK;
        this.f56617c = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z = this.f56615a;
        AbstractC8140t0 abstractC8140t0 = this.f56618d;
        InterfaceC0487HK interfaceC0487HK = this.f56616b;
        if (z) {
            interfaceC0487HK.mo3051b(abstractC8140t0);
        } else if (this.f56617c) {
            interfaceC0487HK.getClass();
        } else {
            interfaceC0487HK.mo3052c(abstractC8140t0);
        }
    }
}
