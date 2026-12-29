package p000;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;

/* renamed from: hK0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11251hK0 extends AbstractC7670mM implements InterfaceC13113sl1 {

    /* renamed from: d */
    public final /* synthetic */ int f46222d = 0;

    /* renamed from: e */
    public final InterfaceC7602lM f46223e;

    /* renamed from: f */
    public final DD1 f46224f;

    public C11251hK0(InterfaceC6464dx interfaceC6464dx) {
        super(W81.f16751c, AbstractC10954fY1.f45045d);
        this.f46223e = interfaceC6464dx;
        this.f46224f = new C14272zs0(interfaceC6464dx);
    }

    /* renamed from: G0 */
    public static /* synthetic */ void m30034G0(int i) {
        String str;
        int i2;
        switch (i) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                i2 = 2;
                break;
            default:
                i2 = 3;
                break;
        }
        Object[] objArr = new Object[i2];
        switch (i) {
            case 2:
                objArr[0] = "name";
                break;
            case 3:
                objArr[0] = "substitutor";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractReceiverParameterDescriptor";
                break;
            default:
                objArr[0] = "annotations";
                break;
        }
        switch (i) {
            case 4:
                objArr[1] = "getContextReceiverParameters";
                break;
            case 5:
                objArr[1] = "getTypeParameters";
                break;
            case 6:
                objArr[1] = "getType";
                break;
            case 7:
                objArr[1] = "getValueParameters";
                break;
            case 8:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case 9:
                objArr[1] = "getVisibility";
                break;
            case 10:
                objArr[1] = "getOriginal";
                break;
            case 11:
                objArr[1] = "getSource";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractReceiverParameterDescriptor";
                break;
        }
        switch (i) {
            case 3:
                objArr[2] = "substitute";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String format = String.format(str, objArr);
        switch (i) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                throw new IllegalStateException(format);
            default:
                throw new IllegalArgumentException(format);
        }
    }

    /* renamed from: t0 */
    public static /* synthetic */ void m30035t0(int i) {
        String str = (i == 1 || i == 2) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 1 || i == 2) ? 2 : 3];
        if (i == 1 || i == 2) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazyClassReceiverParameterDescriptor";
        } else if (i != 3) {
            objArr[0] = "descriptor";
        } else {
            objArr[0] = "newOwner";
        }
        if (i == 1) {
            objArr[1] = "getValue";
        } else if (i != 2) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazyClassReceiverParameterDescriptor";
        } else {
            objArr[1] = "getContainingDeclaration";
        }
        if (i != 1 && i != 2) {
            if (i != 3) {
                objArr[2] = "<init>";
            } else {
                objArr[2] = "copy";
            }
        }
        String format = String.format(str, objArr);
        if (i != 1 && i != 2) {
            throw new IllegalArgumentException(format);
        }
        throw new IllegalStateException(format);
    }

    /* renamed from: u0 */
    public static /* synthetic */ void m30036u0(int i) {
        String str = (i == 7 || i == 8) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 7 || i == 8) ? 2 : 3];
        switch (i) {
            case 1:
            case 4:
                objArr[0] = "value";
                break;
            case 2:
            case 5:
                objArr[0] = "annotations";
                break;
            case 3:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 6:
                objArr[0] = "name";
                break;
            case 7:
            case 8:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ReceiverParameterDescriptorImpl";
                break;
            case 9:
                objArr[0] = "newOwner";
                break;
            case 10:
                objArr[0] = "outType";
                break;
        }
        if (i == 7) {
            objArr[1] = "getValue";
        } else if (i != 8) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ReceiverParameterDescriptorImpl";
        } else {
            objArr[1] = "getContainingDeclaration";
        }
        switch (i) {
            case 7:
            case 8:
                break;
            case 9:
                objArr[2] = "copy";
                break;
            case 10:
                objArr[2] = "setOutType";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String format = String.format(str, objArr);
        if (i != 7 && i != 8) {
            throw new IllegalArgumentException(format);
        }
        throw new IllegalStateException(format);
    }

    @Override // p000.InterfaceC7564kt
    /* renamed from: E */
    public final C11251hK0 mo896E() {
        return null;
    }

    /* renamed from: H0 */
    public final DD1 m30037H0() {
        switch (this.f46222d) {
            case 0:
                C14272zs0 c14272zs0 = (C14272zs0) this.f46224f;
                if (c14272zs0 != null) {
                    return c14272zs0;
                }
                m30035t0(1);
                throw null;
            default:
                AbstractC0000A abstractC0000A = (AbstractC0000A) this.f46224f;
                if (abstractC0000A != null) {
                    return abstractC0000A;
                }
                m30036u0(7);
                throw null;
        }
    }

    @Override // p000.InterfaceC7564kt
    /* renamed from: I */
    public final C11251hK0 mo899I() {
        return null;
    }

    @Override // p000.M22
    /* renamed from: I0, reason: merged with bridge method [inline-methods] */
    public final C11251hK0 mo910c(Qg2 qg2) {
        if (qg2 == null) {
            m30034G0(3);
            throw null;
        }
        if (!qg2.f12594a.mo2027e()) {
            AbstractC13206tI0 m6080i = mo521f() instanceof InterfaceC6464dx ? qg2.m6080i(getType(), Rl2.f13335e) : qg2.m6080i(getType(), Rl2.f13333c);
            if (m6080i == null) {
                return null;
            }
            if (m6080i != getType()) {
                return new C11251hK0(mo521f(), new Qd2(m6080i), getAnnotations());
            }
        }
        return this;
    }

    @Override // p000.InterfaceC7564kt
    /* renamed from: X */
    public final boolean mo4879X() {
        return false;
    }

    @Override // p000.AbstractC7670mM, p000.InterfaceC7602lM, p000.InterfaceC9850We0, p000.InterfaceC7703mt, p000.InterfaceC7564kt
    /* renamed from: a */
    public final InterfaceC7564kt mo191a() {
        return this;
    }

    @Override // p000.InterfaceC7602lM
    /* renamed from: c0 */
    public final Object mo520c0(InterfaceC7884pM interfaceC7884pM, Object obj) {
        return interfaceC7884pM.mo5897h(this, obj);
    }

    @Override // p000.InterfaceC7602lM
    /* renamed from: f */
    public final InterfaceC7602lM mo521f() {
        switch (this.f46222d) {
            case 0:
                InterfaceC6464dx interfaceC6464dx = (InterfaceC6464dx) this.f46223e;
                if (interfaceC6464dx != null) {
                    return interfaceC6464dx;
                }
                m30035t0(2);
                throw null;
            default:
                InterfaceC7602lM interfaceC7602lM = this.f46223e;
                if (interfaceC7602lM != null) {
                    return interfaceC7602lM;
                }
                m30036u0(8);
                throw null;
        }
    }

    @Override // p000.InterfaceC7564kt, p000.InterfaceC7703mt
    /* renamed from: g */
    public final Collection mo913g() {
        Set set = Collections.EMPTY_SET;
        if (set != null) {
            return set;
        }
        m30034G0(8);
        throw null;
    }

    @Override // p000.InterfaceC7564kt
    public final AbstractC13206tI0 getReturnType() {
        return getType();
    }

    @Override // p000.InterfaceC7733nM
    public final IX1 getSource() {
        return IX1.f6443j9;
    }

    @Override // p000.AbstractC0000A, p000.DD1
    public final AbstractC13206tI0 getType() {
        AbstractC13206tI0 type = m30037H0().getType();
        if (type != null) {
            return type;
        }
        m30034G0(6);
        throw null;
    }

    @Override // p000.InterfaceC7564kt
    public final List getTypeParameters() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        m30034G0(5);
        throw null;
    }

    @Override // p000.InterfaceC7953qM, p000.QY0
    public final C0621JR getVisibility() {
        C0621JR c0621jr = AbstractC0696KR.f7911f;
        if (c0621jr != null) {
            return c0621jr;
        }
        m30034G0(9);
        throw null;
    }

    @Override // p000.AbstractC7670mM, p000.AbstractC0000A
    public String toString() {
        switch (this.f46222d) {
            case 0:
                return "class " + ((InterfaceC6464dx) this.f46223e).getName() + "::this";
            default:
                return super.toString();
        }
    }

    @Override // p000.InterfaceC7564kt
    /* renamed from: z */
    public final List mo1413z() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        m30034G0(7);
        throw null;
    }

    @Override // p000.AbstractC7670mM, p000.InterfaceC7602lM, p000.InterfaceC9850We0, p000.InterfaceC7703mt, p000.InterfaceC7564kt
    /* renamed from: a */
    public final InterfaceC7602lM mo191a() {
        return this;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C11251hK0(InterfaceC7602lM interfaceC7602lM, AbstractC0000A abstractC0000A, InterfaceC1368Ud interfaceC1368Ud) {
        this(interfaceC7602lM, abstractC0000A, interfaceC1368Ud, AbstractC10954fY1.f45045d);
        if (interfaceC7602lM == null) {
            m30036u0(0);
            throw null;
        }
        if (interfaceC1368Ud != null) {
        } else {
            m30036u0(2);
            throw null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11251hK0(InterfaceC7602lM interfaceC7602lM, AbstractC0000A abstractC0000A, InterfaceC1368Ud interfaceC1368Ud, C12352o41 c12352o41) {
        super(interfaceC1368Ud, c12352o41);
        if (interfaceC7602lM == null) {
            m30036u0(3);
            throw null;
        }
        if (interfaceC1368Ud == null) {
            m30036u0(5);
            throw null;
        }
        if (c12352o41 != null) {
            this.f46223e = interfaceC7602lM;
            this.f46224f = abstractC0000A;
            return;
        }
        m30036u0(6);
        throw null;
    }
}
