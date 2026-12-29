package p000;

import java.io.Serializable;

/* renamed from: P5 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C1007P5 implements InterfaceC9526Qe0, Serializable {
    private final int arity;
    private final int flags;
    private final boolean isTopLevel = false;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private final String signature;

    public C1007P5(int i, int i2, Class cls, Object obj, String str, String str2) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.arity = i;
        this.flags = i2 >> 1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1007P5)) {
            return false;
        }
        C1007P5 c1007p5 = (C1007P5) obj;
        return this.isTopLevel == c1007p5.isTopLevel && this.arity == c1007p5.arity && this.flags == c1007p5.flags && AbstractC10379bz0.m10859k(this.receiver, c1007p5.receiver) && AbstractC10379bz0.m10859k(this.owner, c1007p5.owner) && this.name.equals(c1007p5.name) && this.signature.equals(c1007p5.signature);
    }

    @Override // p000.InterfaceC9526Qe0
    public int getArity() {
        return this.arity;
    }

    public InterfaceC12217nE0 getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        return this.isTopLevel ? IF1.f6249a.mo3769c(cls) : IF1.f6249a.mo3768b(cls);
    }

    public int hashCode() {
        Object obj = this.receiver;
        int hashCode = (obj != null ? obj.hashCode() : 0) * 31;
        Class cls = this.owner;
        return ((((AbstractC13186t92.m34585c(AbstractC13186t92.m34585c((hashCode + (cls != null ? cls.hashCode() : 0)) * 31, 31, this.name), 31, this.signature) + (this.isTopLevel ? 1231 : 1237)) * 31) + this.arity) * 31) + this.flags;
    }

    public String toString() {
        return IF1.f6249a.mo3776j(this);
    }
}
