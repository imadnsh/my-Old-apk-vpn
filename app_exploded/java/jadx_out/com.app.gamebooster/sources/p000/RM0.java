package p000;

import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class RM0 extends AbstractC13206tI0 {

    /* renamed from: b */
    public final V02 f13057b;

    /* renamed from: c */
    public final InterfaceC13254te0 f13058c;

    /* renamed from: d */
    public final C13550vR0 f13059d;

    public RM0(V02 v02, InterfaceC13254te0 interfaceC13254te0) {
        AbstractC10379bz0.m10865q(v02, "storageManager");
        this.f13057b = v02;
        this.f13058c = interfaceC13254te0;
        this.f13059d = new C13550vR0((C14038yR0) v02, interfaceC13254te0);
    }

    @Override // p000.AbstractC13206tI0
    /* renamed from: l0 */
    public final List mo360l0() {
        return m6345w0().mo360l0();
    }

    @Override // p000.AbstractC13206tI0
    /* renamed from: o0 */
    public final C10651dg2 mo361o0() {
        return m6345w0().mo361o0();
    }

    @Override // p000.AbstractC13206tI0
    /* renamed from: r0 */
    public final InterfaceC11466ig2 mo362r0() {
        return m6345w0().mo362r0();
    }

    @Override // p000.AbstractC13206tI0
    /* renamed from: t0 */
    public final boolean mo363t0() {
        return m6345w0().mo363t0();
    }

    public final String toString() {
        C13550vR0 c13550vR0 = this.f13059d;
        return (c13550vR0.f58442c == EnumC13876xR0.f60372a || c13550vR0.f58442c == EnumC13876xR0.f60373b) ? "<Not computed yet>" : m6345w0().toString();
    }

    @Override // p000.AbstractC13206tI0
    /* renamed from: u0 */
    public final AbstractC13206tI0 mo366x0(C14182zI0 c14182zI0) {
        AbstractC10379bz0.m10865q(c14182zI0, "kotlinTypeRefiner");
        return new RM0(this.f13057b, new C7713n2(15, c14182zI0, this));
    }

    @Override // p000.AbstractC13206tI0
    /* renamed from: v0 */
    public final AbstractC11967lk2 mo6344v0() {
        AbstractC13206tI0 m6345w0 = m6345w0();
        while (m6345w0 instanceof RM0) {
            m6345w0 = ((RM0) m6345w0).m6345w0();
        }
        AbstractC10379bz0.m10863o(m6345w0, "null cannot be cast to non-null type org.jetbrains.kotlin.types.UnwrappedType");
        return (AbstractC11967lk2) m6345w0;
    }

    /* renamed from: w0 */
    public final AbstractC13206tI0 m6345w0() {
        return (AbstractC13206tI0) this.f13059d.invoke();
    }

    @Override // p000.AbstractC13206tI0
    /* renamed from: y */
    public final InterfaceC10139aZ0 mo367y() {
        return m6345w0().mo367y();
    }
}
