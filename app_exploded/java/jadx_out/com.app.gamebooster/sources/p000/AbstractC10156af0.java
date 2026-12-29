package p000;

/* renamed from: af0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC10156af0 extends AbstractC7854ot implements InterfaceC9526Qe0, InterfaceC13198tE0 {
    private final int arity;
    private final int flags;

    public AbstractC10156af0(int i, int i2, Class cls, Object obj, String str, String str2) {
        super(obj, cls, str, str2, (i2 & 1) == 1);
        this.arity = i;
        this.flags = 0;
    }

    @Override // p000.AbstractC7854ot
    public SD0 computeReflected() {
        return IF1.f6249a.mo3767a(this);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC10156af0) {
            AbstractC10156af0 abstractC10156af0 = (AbstractC10156af0) obj;
            return getName().equals(abstractC10156af0.getName()) && getSignature().equals(abstractC10156af0.getSignature()) && this.flags == abstractC10156af0.flags && this.arity == abstractC10156af0.arity && AbstractC10379bz0.m10859k(getBoundReceiver(), abstractC10156af0.getBoundReceiver()) && AbstractC10379bz0.m10859k(getOwner(), abstractC10156af0.getOwner());
        }
        if (obj instanceof InterfaceC13198tE0) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // p000.InterfaceC9526Qe0
    public int getArity() {
        return this.arity;
    }

    public int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner() == null ? 0 : getOwner().hashCode() * 31)) * 31);
    }

    @Override // p000.InterfaceC13198tE0
    public boolean isExternal() {
        return getReflected().isExternal();
    }

    @Override // p000.InterfaceC13198tE0
    public boolean isInfix() {
        return getReflected().isInfix();
    }

    @Override // p000.InterfaceC13198tE0
    public boolean isInline() {
        return getReflected().isInline();
    }

    @Override // p000.InterfaceC13198tE0
    public boolean isOperator() {
        return getReflected().isOperator();
    }

    @Override // p000.AbstractC7854ot, p000.SD0, p000.InterfaceC13198tE0
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public String toString() {
        SD0 compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }

    @Override // p000.AbstractC7854ot
    public InterfaceC13198tE0 getReflected() {
        SD0 compute = compute();
        if (compute != this) {
            return (InterfaceC13198tE0) compute;
        }
        throw new C12717qI0();
    }
}
