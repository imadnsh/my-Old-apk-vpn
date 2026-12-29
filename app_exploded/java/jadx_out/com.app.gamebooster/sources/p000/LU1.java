package p000;

import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class LU1 extends KU1 {

    /* renamed from: b */
    public final InterfaceC11466ig2 f8709b;

    /* renamed from: c */
    public final List f8710c;

    /* renamed from: d */
    public final boolean f8711d;

    /* renamed from: e */
    public final InterfaceC10139aZ0 f8712e;

    /* renamed from: f */
    public final Function1 f8713f;

    public LU1(InterfaceC11466ig2 interfaceC11466ig2, List list, boolean z, InterfaceC10139aZ0 interfaceC10139aZ0, Function1 function1) {
        AbstractC10379bz0.m10865q(interfaceC11466ig2, "constructor");
        AbstractC10379bz0.m10865q(list, "arguments");
        AbstractC10379bz0.m10865q(interfaceC10139aZ0, "memberScope");
        this.f8709b = interfaceC11466ig2;
        this.f8710c = list;
        this.f8711d = z;
        this.f8712e = interfaceC10139aZ0;
        this.f8713f = function1;
        if (!(interfaceC10139aZ0 instanceof Q10) || (interfaceC10139aZ0 instanceof C13244ta2)) {
            return;
        }
        throw new IllegalStateException("SimpleTypeImpl should not be created for error type: " + interfaceC10139aZ0 + '\n' + interfaceC11466ig2);
    }

    @Override // p000.KU1
    /* renamed from: A0 */
    public final KU1 mo1476y0(C10651dg2 c10651dg2) {
        AbstractC10379bz0.m10865q(c10651dg2, "newAttributes");
        return c10651dg2.isEmpty() ? this : new NU1(this, c10651dg2);
    }

    @Override // p000.AbstractC13206tI0
    /* renamed from: l0 */
    public final List mo360l0() {
        return this.f8710c;
    }

    @Override // p000.AbstractC13206tI0
    /* renamed from: o0 */
    public final C10651dg2 mo361o0() {
        C10651dg2.f43522b.getClass();
        return C10651dg2.f43523c;
    }

    @Override // p000.AbstractC13206tI0
    /* renamed from: r0 */
    public final InterfaceC11466ig2 mo362r0() {
        return this.f8709b;
    }

    @Override // p000.AbstractC13206tI0
    /* renamed from: t0 */
    public final boolean mo363t0() {
        return this.f8711d;
    }

    @Override // p000.AbstractC13206tI0
    /* renamed from: u0 */
    public final AbstractC13206tI0 mo366x0(C14182zI0 c14182zI0) {
        AbstractC10379bz0.m10865q(c14182zI0, "kotlinTypeRefiner");
        KU1 ku1 = (KU1) this.f8713f.invoke(c14182zI0);
        return ku1 == null ? this : ku1;
    }

    @Override // p000.AbstractC11967lk2
    /* renamed from: x0 */
    public final AbstractC11967lk2 mo366x0(C14182zI0 c14182zI0) {
        AbstractC10379bz0.m10865q(c14182zI0, "kotlinTypeRefiner");
        KU1 ku1 = (KU1) this.f8713f.invoke(c14182zI0);
        return ku1 == null ? this : ku1;
    }

    @Override // p000.AbstractC13206tI0
    /* renamed from: y */
    public final InterfaceC10139aZ0 mo367y() {
        return this.f8712e;
    }

    @Override // p000.KU1
    /* renamed from: z0 */
    public final KU1 mo365w0(boolean z) {
        return z == this.f8711d ? this : z ? new C91(this, 1) : new C91(this, 0);
    }
}
