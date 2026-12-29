package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class Kv2 implements InterfaceC10280bO0, InterfaceC9472Pe0 {

    /* renamed from: a */
    public final /* synthetic */ AbstractC0340FC f8280a;

    public Kv2(AbstractC0340FC abstractC0340FC) {
        this.f8280a = abstractC0340FC;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof InterfaceC10280bO0) && (obj instanceof InterfaceC9472Pe0)) {
            return getFunctionDelegate().equals(((InterfaceC9472Pe0) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // p000.InterfaceC9472Pe0
    public final InterfaceC8986Ge0 getFunctionDelegate() {
        return new C10319bf0(1, 0, AbstractC0340FC.class, this.f8280a, "scheduleFrameEndCallback", "scheduleFrameEndCallback(Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/CancellationHandle;");
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }
}
