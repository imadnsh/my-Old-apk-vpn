package p000;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;

/* renamed from: gx */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C6662gx extends AbstractC6529ex {

    /* renamed from: g */
    public final N01 f45940g;

    /* renamed from: h */
    public final EnumC7707mx f45941h;

    /* renamed from: i */
    public final C8136sx f45942i;

    /* renamed from: j */
    public InterfaceC10139aZ0 f45943j;

    /* renamed from: k */
    public Set f45944k;

    /* renamed from: l */
    public C1652Yw f45945l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6662gx(InterfaceC7602lM interfaceC7602lM, C12352o41 c12352o41, N01 n01, EnumC7707mx enumC7707mx, Collection collection, V02 v02) {
        super(v02, interfaceC7602lM, c12352o41, IX1.f6443j9);
        if (interfaceC7602lM == null) {
            m29922R(0);
            throw null;
        }
        if (c12352o41 == null) {
            m29922R(1);
            throw null;
        }
        if (v02 == null) {
            m29922R(6);
            throw null;
        }
        this.f45940g = n01;
        this.f45941h = enumC7707mx;
        this.f45942i = new C8136sx(this, Collections.EMPTY_LIST, collection, v02);
    }

    /* renamed from: R */
    public static /* synthetic */ void m29922R(int i) {
        String str;
        int i2;
        switch (i) {
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 12:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i) {
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                i2 = 2;
                break;
            case 12:
            default:
                i2 = 3;
                break;
        }
        Object[] objArr = new Object[i2];
        switch (i) {
            case 1:
                objArr[0] = "name";
                break;
            case 2:
                objArr[0] = "modality";
                break;
            case 3:
                objArr[0] = "kind";
                break;
            case 4:
                objArr[0] = "supertypes";
                break;
            case 5:
                objArr[0] = "source";
                break;
            case 6:
                objArr[0] = "storageManager";
                break;
            case 7:
                objArr[0] = "unsubstitutedMemberScope";
                break;
            case 8:
                objArr[0] = "constructors";
                break;
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorImpl";
                break;
            case 12:
                objArr[0] = "kotlinTypeRefiner";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i) {
            case 9:
                objArr[1] = "getAnnotations";
                break;
            case 10:
                objArr[1] = "getTypeConstructor";
                break;
            case 11:
                objArr[1] = "getConstructors";
                break;
            case 12:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorImpl";
                break;
            case 13:
                objArr[1] = "getUnsubstitutedMemberScope";
                break;
            case 14:
                objArr[1] = "getStaticScope";
                break;
            case 15:
                objArr[1] = "getKind";
                break;
            case 16:
                objArr[1] = "getModality";
                break;
            case 17:
                objArr[1] = "getVisibility";
                break;
            case 18:
                objArr[1] = "getDeclaredTypeParameters";
                break;
            case 19:
                objArr[1] = "getSealedSubclasses";
                break;
        }
        switch (i) {
            case 7:
            case 8:
                objArr[2] = "initialize";
                break;
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                break;
            case 12:
                objArr[2] = "getUnsubstitutedMemberScope";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String format = String.format(str, objArr);
        switch (i) {
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                throw new IllegalStateException(format);
            case 12:
            default:
                throw new IllegalArgumentException(format);
        }
    }

    @Override // p000.AbstractC12343o11
    /* renamed from: G */
    public final InterfaceC10139aZ0 mo4948G(C14182zI0 c14182zI0) {
        InterfaceC10139aZ0 interfaceC10139aZ0 = this.f45943j;
        if (interfaceC10139aZ0 != null) {
            return interfaceC10139aZ0;
        }
        m29922R(13);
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
        EnumC7707mx enumC7707mx = this.f45941h;
        if (enumC7707mx != null) {
            return enumC7707mx;
        }
        m29922R(15);
        throw null;
    }

    @Override // p000.InterfaceC6464dx
    /* renamed from: d */
    public final Collection mo4958d() {
        Set set = this.f45944k;
        if (set != null) {
            return set;
        }
        m29922R(11);
        throw null;
    }

    @Override // p000.InterfaceC8037rd
    public final InterfaceC1368Ud getAnnotations() {
        return W81.f16751c;
    }

    @Override // p000.InterfaceC6464dx, p000.QY0
    public final C0621JR getVisibility() {
        C0621JR c0621jr = AbstractC0696KR.f7910e;
        if (c0621jr != null) {
            return c0621jr;
        }
        m29922R(17);
        throw null;
    }

    @Override // p000.InterfaceC6464dx, p000.InterfaceC0063Ax
    /* renamed from: i */
    public final List mo394i() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        m29922R(18);
        throw null;
    }

    @Override // p000.InterfaceC6464dx
    public final boolean isInline() {
        return false;
    }

    @Override // p000.InterfaceC6464dx, p000.QY0
    /* renamed from: k */
    public final N01 mo916k() {
        N01 n01 = this.f45940g;
        if (n01 != null) {
            return n01;
        }
        m29922R(16);
        throw null;
    }

    @Override // p000.InterfaceC6464dx
    /* renamed from: l */
    public final boolean mo4959l() {
        return false;
    }

    /* renamed from: l0 */
    public final void m29923l0(InterfaceC10139aZ0 interfaceC10139aZ0, Set set, C1652Yw c1652Yw) {
        this.f45943j = interfaceC10139aZ0;
        this.f45944k = set;
        this.f45945l = c1652Yw;
    }

    @Override // p000.InterfaceC8602zx
    /* renamed from: o */
    public final InterfaceC11466ig2 mo2811o() {
        C8136sx c8136sx = this.f45942i;
        if (c8136sx != null) {
            return c8136sx;
        }
        m29922R(10);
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

    public String toString() {
        return "class " + getName();
    }

    @Override // p000.InterfaceC6464dx
    /* renamed from: v */
    public final C1652Yw mo4962v() {
        return this.f45945l;
    }
}
