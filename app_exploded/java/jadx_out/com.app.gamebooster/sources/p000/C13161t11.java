package p000;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.InvalidModuleException;

/* renamed from: t11, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13161t11 extends AbstractC7670mM implements InterfaceC12998s11 {

    /* renamed from: d */
    public final C14038yR0 f57503d;

    /* renamed from: e */
    public final AbstractC11247hI0 f57504e;

    /* renamed from: f */
    public final Map f57505f;

    /* renamed from: g */
    public final InterfaceC10825ek1 f57506g;

    /* renamed from: h */
    public C12835r11 f57507h;

    /* renamed from: i */
    public InterfaceC9915Xj1 f57508i;

    /* renamed from: j */
    public final boolean f57509j;

    /* renamed from: k */
    public final C13061sR0 f57510k;

    /* renamed from: l */
    public final C13497v42 f57511l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13161t11(C12352o41 c12352o41, C14038yR0 c14038yR0, AbstractC11247hI0 abstractC11247hI0, int i) {
        super(W81.f16751c, c12352o41);
        AbstractC10379bz0.m10865q(c12352o41, "moduleName");
        this.f57503d = c14038yR0;
        this.f57504e = abstractC11247hI0;
        if (!c12352o41.f53732b) {
            throw new IllegalArgumentException("Module name must be special: " + c12352o41);
        }
        this.f57505f = C13157t00.f57499a;
        InterfaceC10825ek1.f44366a.getClass();
        InterfaceC10825ek1 interfaceC10825ek1 = (InterfaceC10825ek1) mo3723n0(U81.f15240j);
        this.f57506g = interfaceC10825ek1 == null ? C10662dk1.f43575b : interfaceC10825ek1;
        this.f57509j = true;
        this.f57510k = c14038yR0.m36093b(new C0463H(this, 22));
        this.f57511l = AbstractC13019s81.m34078U(new NC0(this, 1));
    }

    /* renamed from: G0 */
    public final void m34545G0() {
        if (this.f57509j) {
            return;
        }
        if (mo3723n0(AbstractC14007yB2.f60959c) != null) {
            throw new ClassCastException();
        }
        String str = "Accessing invalid module descriptor " + this;
        AbstractC10379bz0.m10865q(str, "message");
        throw new InvalidModuleException(str);
    }

    @Override // p000.InterfaceC12998s11
    /* renamed from: L */
    public final InterfaceC10498ck1 mo3719L(C9576Rc0 c9576Rc0) {
        AbstractC10379bz0.m10865q(c9576Rc0, "fqName");
        m34545G0();
        return (InterfaceC10498ck1) this.f57510k.invoke(c9576Rc0);
    }

    @Override // p000.InterfaceC7602lM
    /* renamed from: c0 */
    public final Object mo520c0(InterfaceC7884pM interfaceC7884pM, Object obj) {
        return interfaceC7884pM.mo5902n(this, obj);
    }

    @Override // p000.InterfaceC12998s11
    /* renamed from: e */
    public final AbstractC11247hI0 mo3720e() {
        return this.f57504e;
    }

    @Override // p000.InterfaceC7602lM
    /* renamed from: f */
    public final InterfaceC7602lM mo521f() {
        return null;
    }

    @Override // p000.InterfaceC12998s11
    /* renamed from: h0 */
    public final List mo3721h0() {
        if (this.f57507h != null) {
            return C12994s00.f56619a;
        }
        StringBuilder sb = new StringBuilder("Dependencies of module ");
        String str = getName().f53731a;
        AbstractC10379bz0.m10864p(str, "toString(...)");
        sb.append(str);
        sb.append(" were not set");
        throw new AssertionError(sb.toString());
    }

    @Override // p000.InterfaceC12998s11
    /* renamed from: j */
    public final Collection mo3722j(C9576Rc0 c9576Rc0, Function1 function1) {
        AbstractC10379bz0.m10865q(c9576Rc0, "fqName");
        m34545G0();
        m34545G0();
        return ((C7874pC) this.f57511l.getValue()).mo7598j(c9576Rc0, function1);
    }

    @Override // p000.InterfaceC12998s11
    /* renamed from: n0 */
    public final Object mo3723n0(C8488yE c8488yE) {
        AbstractC10379bz0.m10865q(c8488yE, "capability");
        Object obj = this.f57505f.get(c8488yE);
        if (obj == null) {
            return null;
        }
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.InterfaceC12998s11
    /* renamed from: q */
    public final boolean mo3724q(InterfaceC12998s11 interfaceC12998s11) {
        AbstractC10379bz0.m10865q(interfaceC12998s11, "targetModule");
        if (equals(interfaceC12998s11)) {
            return true;
        }
        AbstractC10379bz0.m10862n(this.f57507h);
        if (AbstractC8207tz.m34790L0(C13972y00.f60869a, interfaceC12998s11)) {
            return true;
        }
        mo3721h0();
        if (interfaceC12998s11 instanceof Void) {
        }
        return interfaceC12998s11.mo3721h0().contains(this);
    }

    @Override // p000.AbstractC7670mM, p000.AbstractC0000A
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(AbstractC7670mM.m32449F0(this));
        if (!this.f57509j) {
            sb.append(" !isValid");
        }
        sb.append(" packageFragmentProvider: ");
        InterfaceC9915Xj1 interfaceC9915Xj1 = this.f57508i;
        sb.append(interfaceC9915Xj1 != null ? interfaceC9915Xj1.getClass().getSimpleName() : null);
        return sb.toString();
    }
}
