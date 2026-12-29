package p000;

import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* renamed from: y10, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C13975y10 extends AbstractC6529ex {

    /* renamed from: g */
    public final C8136sx f60871g;

    /* renamed from: h */
    public final C13812x10 f60872h;

    /* renamed from: i */
    public final B91 f60873i;

    /* renamed from: j */
    public final InterfaceC1368Ud f60874j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13975y10(V02 v02, InterfaceC6464dx interfaceC6464dx, KU1 ku1, C12352o41 c12352o41, B91 b91, InterfaceC1368Ud interfaceC1368Ud, IX1 ix1) {
        super(v02, interfaceC6464dx, c12352o41, ix1);
        if (v02 == null) {
            m35967R(6);
            throw null;
        }
        if (interfaceC6464dx == null) {
            m35967R(7);
            throw null;
        }
        if (ku1 == null) {
            m35967R(8);
            throw null;
        }
        if (c12352o41 == null) {
            m35967R(9);
            throw null;
        }
        if (b91 == null) {
            m35967R(10);
            throw null;
        }
        this.f60874j = interfaceC1368Ud;
        this.f60871g = new C8136sx(this, Collections.EMPTY_LIST, Collections.singleton(ku1), v02);
        this.f60872h = new C13812x10(this, v02);
        this.f60873i = b91;
    }

    /* renamed from: R */
    public static /* synthetic */ void m35967R(int i) {
        String str;
        int i2;
        switch (i) {
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i) {
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                i2 = 2;
                break;
            default:
                i2 = 3;
                break;
        }
        Object[] objArr = new Object[i2];
        switch (i) {
            case 1:
                objArr[0] = "enumClass";
                break;
            case 2:
            case 9:
                objArr[0] = "name";
                break;
            case 3:
            case 10:
                objArr[0] = "enumMemberNames";
                break;
            case 4:
            case 11:
                objArr[0] = "annotations";
                break;
            case 5:
            case 12:
                objArr[0] = "source";
                break;
            case 6:
            default:
                objArr[0] = "storageManager";
                break;
            case 7:
                objArr[0] = "containingClass";
                break;
            case 8:
                objArr[0] = "supertype";
                break;
            case 13:
                objArr[0] = "kotlinTypeRefiner";
                break;
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor";
                break;
        }
        switch (i) {
            case 14:
                objArr[1] = "getUnsubstitutedMemberScope";
                break;
            case 15:
                objArr[1] = "getStaticScope";
                break;
            case 16:
                objArr[1] = "getConstructors";
                break;
            case 17:
                objArr[1] = "getTypeConstructor";
                break;
            case 18:
                objArr[1] = "getKind";
                break;
            case 19:
                objArr[1] = "getModality";
                break;
            case 20:
                objArr[1] = "getVisibility";
                break;
            case 21:
                objArr[1] = "getAnnotations";
                break;
            case 22:
                objArr[1] = "getDeclaredTypeParameters";
                break;
            case 23:
                objArr[1] = "getSealedSubclasses";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor";
                break;
        }
        switch (i) {
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
                objArr[2] = "<init>";
                break;
            case 13:
                objArr[2] = "getUnsubstitutedMemberScope";
                break;
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                break;
            default:
                objArr[2] = "create";
                break;
        }
        String format = String.format(str, objArr);
        switch (i) {
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                throw new IllegalStateException(format);
            default:
                throw new IllegalArgumentException(format);
        }
    }

    /* renamed from: l0 */
    public static C13975y10 m35968l0(V02 v02, InterfaceC6464dx interfaceC6464dx, C12352o41 c12352o41, C13550vR0 c13550vR0, InterfaceC1368Ud interfaceC1368Ud, IX1 ix1) {
        if (v02 == null) {
            m35967R(0);
            throw null;
        }
        if (interfaceC6464dx == null) {
            m35967R(1);
            throw null;
        }
        if (c12352o41 == null) {
            m35967R(2);
            throw null;
        }
        if (c13550vR0 != null) {
            return new C13975y10(v02, interfaceC6464dx, interfaceC6464dx.mo2810h(), c12352o41, c13550vR0, interfaceC1368Ud, ix1);
        }
        m35967R(3);
        throw null;
    }

    @Override // p000.AbstractC12343o11
    /* renamed from: G */
    public final InterfaceC10139aZ0 mo4948G(C14182zI0 c14182zI0) {
        C13812x10 c13812x10 = this.f60872h;
        if (c13812x10 != null) {
            return c13812x10;
        }
        m35967R(14);
        throw null;
    }

    @Override // p000.InterfaceC6464dx
    /* renamed from: N */
    public final Al2 mo4950N() {
        return null;
    }

    @Override // p000.QY0
    /* renamed from: P */
    public final boolean mo906P() {
        return false;
    }

    @Override // p000.InterfaceC6464dx
    /* renamed from: S */
    public final boolean mo4953S() {
        return false;
    }

    @Override // p000.InterfaceC6464dx
    /* renamed from: V */
    public final boolean mo4954V() {
        return false;
    }

    @Override // p000.QY0
    /* renamed from: Z */
    public final boolean mo907Z() {
        return false;
    }

    @Override // p000.InterfaceC6464dx
    /* renamed from: a0 */
    public final InterfaceC10139aZ0 mo4956a0() {
        return ZY0.f19402b;
    }

    @Override // p000.InterfaceC6464dx
    /* renamed from: b */
    public final EnumC7707mx mo4957b() {
        return EnumC7707mx.f52836d;
    }

    @Override // p000.InterfaceC6464dx
    /* renamed from: d */
    public final Collection mo4958d() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        m35967R(16);
        throw null;
    }

    @Override // p000.InterfaceC8037rd
    public final InterfaceC1368Ud getAnnotations() {
        InterfaceC1368Ud interfaceC1368Ud = this.f60874j;
        if (interfaceC1368Ud != null) {
            return interfaceC1368Ud;
        }
        m35967R(21);
        throw null;
    }

    @Override // p000.InterfaceC6464dx, p000.QY0
    public final C0621JR getVisibility() {
        C0621JR c0621jr = AbstractC0696KR.f7910e;
        if (c0621jr != null) {
            return c0621jr;
        }
        m35967R(20);
        throw null;
    }

    @Override // p000.InterfaceC6464dx, p000.InterfaceC0063Ax
    /* renamed from: i */
    public final List mo394i() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        m35967R(22);
        throw null;
    }

    @Override // p000.InterfaceC6464dx
    public final boolean isInline() {
        return false;
    }

    @Override // p000.InterfaceC6464dx, p000.QY0
    /* renamed from: k */
    public final N01 mo916k() {
        return N01.f9825b;
    }

    @Override // p000.InterfaceC6464dx
    /* renamed from: l */
    public final boolean mo4959l() {
        return false;
    }

    @Override // p000.InterfaceC8602zx
    /* renamed from: o */
    public final InterfaceC11466ig2 mo2811o() {
        C8136sx c8136sx = this.f60871g;
        if (c8136sx != null) {
            return c8136sx;
        }
        m35967R(17);
        throw null;
    }

    @Override // p000.InterfaceC6464dx
    /* renamed from: p0 */
    public final boolean mo4960p0() {
        return false;
    }

    @Override // p000.InterfaceC0063Ax
    /* renamed from: r */
    public final boolean mo395r() {
        return false;
    }

    public final String toString() {
        return "enum entry " + getName();
    }

    @Override // p000.InterfaceC6464dx
    /* renamed from: v */
    public final C1652Yw mo4962v() {
        return null;
    }
}
