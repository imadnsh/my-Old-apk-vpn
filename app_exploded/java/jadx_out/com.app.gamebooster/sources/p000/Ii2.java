package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class Ii2 extends AbstractC0685KG {

    /* renamed from: b */
    public static final Ii2 f6548b = new Ii2();

    @Override // p000.AbstractC0685KG
    /* renamed from: g0 */
    public final void mo3536g0(InterfaceC0481HG interfaceC0481HG, Runnable runnable) {
        Xv2 xv2 = (Xv2) interfaceC0481HG.get(Xv2.f18113b);
        if (xv2 == null) {
            throw new UnsupportedOperationException("Dispatchers.Unconfined.dispatch function can only be used by the yield function. If you wrap Unconfined dispatcher in your code, make sure you properly delegate isDispatchNeeded and dispatch calls.");
        }
        xv2.f18114a = true;
    }

    @Override // p000.AbstractC0685KG
    public final String toString() {
        return "Dispatchers.Unconfined";
    }
}
