package p000;

import java.util.Collections;
import java.util.List;

/* renamed from: O */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC0935O extends AbstractC12343o11 {

    /* renamed from: a */
    public final C12352o41 f10588a;

    /* renamed from: b */
    public final C13550vR0 f10589b;

    /* renamed from: c */
    public final C13550vR0 f10590c;

    /* renamed from: d */
    public final C13550vR0 f10591d;

    public AbstractC0935O(V02 v02, C12352o41 c12352o41) {
        if (v02 == null) {
            m5090R(0);
            throw null;
        }
        if (c12352o41 == null) {
            m5090R(1);
            throw null;
        }
        this.f10588a = c12352o41;
        C14038yR0 c14038yR0 = (C14038yR0) v02;
        this.f10589b = new C13550vR0(c14038yR0, new C0869N(this, 0));
        this.f10590c = new C13550vR0(c14038yR0, new C0869N(this, 1));
        this.f10591d = new C13550vR0(c14038yR0, new C0869N(this, 2));
    }

    /* renamed from: R */
    public static /* synthetic */ void m5090R(int i) {
        String str = (i == 2 || i == 3 || i == 4 || i == 5 || i == 6 || i == 9 || i == 12 || i == 14 || i == 16 || i == 17 || i == 19 || i == 20) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 2 || i == 3 || i == 4 || i == 5 || i == 6 || i == 9 || i == 12 || i == 14 || i == 16 || i == 17 || i == 19 || i == 20) ? 2 : 3];
        switch (i) {
            case 1:
                objArr[0] = "name";
                break;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            case 17:
            case 19:
            case 20:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractClassDescriptor";
                break;
            case 7:
            case 13:
                objArr[0] = "typeArguments";
                break;
            case 8:
            case 11:
                objArr[0] = "kotlinTypeRefiner";
                break;
            case 10:
            case 15:
                objArr[0] = "typeSubstitution";
                break;
            case 18:
                objArr[0] = "substitutor";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        if (i == 2) {
            objArr[1] = "getName";
        } else if (i == 3) {
            objArr[1] = "getOriginal";
        } else if (i == 4) {
            objArr[1] = "getUnsubstitutedInnerClassesScope";
        } else if (i == 5) {
            objArr[1] = "getThisAsReceiverParameter";
        } else if (i == 6) {
            objArr[1] = "getContextReceivers";
        } else if (i == 9 || i == 12 || i == 14 || i == 16) {
            objArr[1] = "getMemberScope";
        } else if (i == 17) {
            objArr[1] = "getUnsubstitutedMemberScope";
        } else if (i == 19) {
            objArr[1] = "substitute";
        } else if (i != 20) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractClassDescriptor";
        } else {
            objArr[1] = "getDefaultType";
        }
        switch (i) {
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            case 17:
            case 19:
            case 20:
                break;
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
                objArr[2] = "getMemberScope";
                break;
            case 18:
                objArr[2] = "substitute";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String format = String.format(str, objArr);
        if (i != 2 && i != 3 && i != 4 && i != 5 && i != 6 && i != 9 && i != 12 && i != 14 && i != 16 && i != 17 && i != 19 && i != 20) {
            throw new IllegalArgumentException(format);
        }
        throw new IllegalStateException(format);
    }

    @Override // p000.AbstractC12343o11
    /* renamed from: D */
    public InterfaceC10139aZ0 mo2062D(Og2 og2, C14182zI0 c14182zI0) {
        if (!og2.mo2027e()) {
            return new N22(mo4948G(c14182zI0), new Qg2(og2));
        }
        InterfaceC10139aZ0 mo4948G = mo4948G(c14182zI0);
        if (mo4948G != null) {
            return mo4948G;
        }
        m5090R(12);
        throw null;
    }

    @Override // p000.InterfaceC6464dx
    /* renamed from: M */
    public InterfaceC10139aZ0 mo4949M() {
        InterfaceC10139aZ0 interfaceC10139aZ0 = (InterfaceC10139aZ0) this.f10590c.invoke();
        if (interfaceC10139aZ0 != null) {
            return interfaceC10139aZ0;
        }
        m5090R(4);
        throw null;
    }

    @Override // p000.InterfaceC6464dx
    /* renamed from: O */
    public InterfaceC10139aZ0 mo4951O() {
        AbstractC0557IR.m3548i(AbstractC0420GR.m2602d(this));
        InterfaceC10139aZ0 mo4948G = mo4948G(C14182zI0.f61762a);
        if (mo4948G != null) {
            return mo4948G;
        }
        m5090R(17);
        throw null;
    }

    @Override // p000.InterfaceC6464dx
    /* renamed from: Q */
    public List mo4952Q() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        m5090R(6);
        throw null;
    }

    @Override // p000.M22
    /* renamed from: Y, reason: merged with bridge method [inline-methods] */
    public InterfaceC6464dx mo910c(Qg2 qg2) {
        if (qg2 != null) {
            return qg2.f12594a.mo2027e() ? this : new NM0(this, qg2);
        }
        m5090R(18);
        throw null;
    }

    @Override // p000.AbstractC12343o11, p000.InterfaceC7602lM, p000.InterfaceC9850We0, p000.InterfaceC7703mt, p000.InterfaceC7564kt
    /* renamed from: a */
    public final InterfaceC8602zx mo191a() {
        return this;
    }

    @Override // p000.InterfaceC7602lM
    /* renamed from: c0 */
    public final Object mo520c0(InterfaceC7884pM interfaceC7884pM, Object obj) {
        return interfaceC7884pM.mo5905s(this, obj);
    }

    @Override // p000.InterfaceC7602lM
    public final C12352o41 getName() {
        C12352o41 c12352o41 = this.f10588a;
        if (c12352o41 != null) {
            return c12352o41;
        }
        m5090R(2);
        throw null;
    }

    @Override // p000.InterfaceC6464dx, p000.InterfaceC8602zx
    /* renamed from: h */
    public final KU1 mo2810h() {
        KU1 ku1 = (KU1) this.f10589b.invoke();
        if (ku1 != null) {
            return ku1;
        }
        m5090R(20);
        throw null;
    }

    @Override // p000.InterfaceC6464dx
    /* renamed from: s0 */
    public final C11251hK0 mo4961s0() {
        C11251hK0 c11251hK0 = (C11251hK0) this.f10591d.invoke();
        if (c11251hK0 != null) {
            return c11251hK0;
        }
        m5090R(5);
        throw null;
    }

    @Override // p000.InterfaceC6464dx
    /* renamed from: x */
    public final InterfaceC10139aZ0 mo4963x(Og2 og2) {
        AbstractC0557IR.m3548i(AbstractC0420GR.m2602d(this));
        InterfaceC10139aZ0 mo2062D = mo2062D(og2, C14182zI0.f61762a);
        if (mo2062D != null) {
            return mo2062D;
        }
        m5090R(16);
        throw null;
    }

    @Override // p000.AbstractC12343o11, p000.InterfaceC6464dx, p000.InterfaceC7602lM, p000.InterfaceC9850We0, p000.InterfaceC7703mt, p000.InterfaceC7564kt
    /* renamed from: a */
    public final InterfaceC7602lM mo191a() {
        return this;
    }

    @Override // p000.AbstractC12343o11, p000.InterfaceC6464dx, p000.InterfaceC7602lM, p000.InterfaceC9850We0, p000.InterfaceC7703mt, p000.InterfaceC7564kt
    /* renamed from: a */
    public final InterfaceC6464dx mo191a() {
        return this;
    }
}
