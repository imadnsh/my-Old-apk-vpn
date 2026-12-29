package p000;

import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* renamed from: o2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7779o2 extends AbstractC7582l2 {

    /* renamed from: c */
    public final V81 f53707c;

    /* renamed from: d */
    public final /* synthetic */ AbstractC7864p2 f53708d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7779o2(AbstractC7864p2 abstractC7864p2, V02 v02, V81 v81) {
        super(v02);
        if (v02 == null) {
            m32894l(0);
            throw null;
        }
        this.f53708d = abstractC7864p2;
        this.f53707c = v81;
    }

    /* renamed from: l */
    public static /* synthetic */ void m32894l(int i) {
        String str = (i == 1 || i == 2 || i == 3 || i == 4 || i == 5 || i == 8) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 1 || i == 2 || i == 3 || i == 4 || i == 5 || i == 8) ? 2 : 3];
        switch (i) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 8:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor$TypeParameterTypeConstructor";
                break;
            case 6:
                objArr[0] = "type";
                break;
            case 7:
                objArr[0] = "supertypes";
                break;
            case 9:
                objArr[0] = "classifier";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        if (i == 1) {
            objArr[1] = "computeSupertypes";
        } else if (i == 2) {
            objArr[1] = "getParameters";
        } else if (i == 3) {
            objArr[1] = "getDeclarationDescriptor";
        } else if (i == 4) {
            objArr[1] = "getBuiltIns";
        } else if (i == 5) {
            objArr[1] = "getSupertypeLoopChecker";
        } else if (i != 8) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor$TypeParameterTypeConstructor";
        } else {
            objArr[1] = "processSupertypesWithoutCycles";
        }
        switch (i) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 8:
                break;
            case 6:
                objArr[2] = "reportSupertypeLoopError";
                break;
            case 7:
                objArr[2] = "processSupertypesWithoutCycles";
                break;
            case 9:
                objArr[2] = "isSameClassifier";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String format = String.format(str, objArr);
        if (i != 1 && i != 2 && i != 3 && i != 4 && i != 5 && i != 8) {
            throw new IllegalArgumentException(format);
        }
        throw new IllegalStateException(format);
    }

    @Override // p000.InterfaceC11466ig2
    /* renamed from: c */
    public final InterfaceC8602zx mo1043c() {
        AbstractC7864p2 abstractC7864p2 = this.f53708d;
        if (abstractC7864p2 != null) {
            return abstractC7864p2;
        }
        m32894l(3);
        throw null;
    }

    @Override // p000.InterfaceC11466ig2
    /* renamed from: d */
    public final boolean mo1044d() {
        return true;
    }

    @Override // p000.InterfaceC11466ig2
    /* renamed from: e */
    public final AbstractC11247hI0 mo1045e() {
        AbstractC11247hI0 m3544e = AbstractC0557IR.m3544e(this.f53708d);
        if (m3544e != null) {
            return m3544e;
        }
        m32894l(4);
        throw null;
    }

    @Override // p000.AbstractC7582l2
    /* renamed from: f */
    public final Collection mo6451f() {
        List mo2335I0 = this.f53708d.mo2335I0();
        if (mo2335I0 != null) {
            return mo2335I0;
        }
        m32894l(1);
        throw null;
    }

    @Override // p000.AbstractC7582l2
    /* renamed from: g */
    public final AbstractC13206tI0 mo5481g() {
        return X10.m8101c(W10.f16655g, new String[0]);
    }

    @Override // p000.InterfaceC11466ig2
    public final List getParameters() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        m32894l(2);
        throw null;
    }

    @Override // p000.AbstractC7582l2
    /* renamed from: h */
    public final V81 mo6452h() {
        V81 v81 = this.f53707c;
        if (v81 != null) {
            return v81;
        }
        m32894l(5);
        throw null;
    }

    @Override // p000.AbstractC7582l2
    /* renamed from: j */
    public final boolean mo5482j(InterfaceC8602zx interfaceC8602zx) {
        if (!(interfaceC8602zx instanceof Eg2)) {
            return false;
        }
        return Y81.f18279d.m8452k(this.f53708d, (Eg2) interfaceC8602zx, true, C0529I.f6130d);
    }

    @Override // p000.AbstractC7582l2
    /* renamed from: k */
    public final List mo32125k(List list) {
        List mo33129H0 = this.f53708d.mo33129H0(list);
        if (mo33129H0 != null) {
            return mo33129H0;
        }
        m32894l(8);
        throw null;
    }

    public final String toString() {
        return this.f53708d.getName().f53731a;
    }
}
