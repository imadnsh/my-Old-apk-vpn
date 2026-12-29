package p000;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;

/* renamed from: j31, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11534j31 extends AbstractC6529ex {

    /* renamed from: g */
    public final EnumC7707mx f49730g;

    /* renamed from: h */
    public N01 f49731h;

    /* renamed from: i */
    public C0621JR f49732i;

    /* renamed from: j */
    public C8136sx f49733j;

    /* renamed from: k */
    public ArrayList f49734k;

    /* renamed from: l */
    public final ArrayList f49735l;

    /* renamed from: m */
    public final V02 f49736m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11534j31(C13320u00 c13320u00, C12352o41 c12352o41, V02 v02) {
        super(v02, c13320u00, c12352o41, IX1.f6443j9);
        EnumC7707mx enumC7707mx = EnumC7707mx.f52834b;
        if (v02 == null) {
            m31414R(4);
            throw null;
        }
        this.f49735l = new ArrayList();
        this.f49736m = v02;
        this.f49730g = enumC7707mx;
    }

    /* renamed from: R */
    public static /* synthetic */ void m31414R(int i) {
        String str;
        int i2;
        switch (i) {
            case 5:
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
            case 17:
            case 18:
            case 19:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i) {
            case 5:
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
            case 17:
            case 18:
            case 19:
                i2 = 2;
                break;
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            default:
                i2 = 3;
                break;
        }
        Object[] objArr = new Object[i2];
        switch (i) {
            case 1:
                objArr[0] = "kind";
                break;
            case 2:
                objArr[0] = "name";
                break;
            case 3:
                objArr[0] = "source";
                break;
            case 4:
                objArr[0] = "storageManager";
                break;
            case 5:
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
            case 17:
            case 18:
            case 19:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/MutableClassDescriptor";
                break;
            case 6:
                objArr[0] = "modality";
                break;
            case 9:
                objArr[0] = "visibility";
                break;
            case 12:
                objArr[0] = "supertype";
                break;
            case 14:
                objArr[0] = "typeParameters";
                break;
            case 16:
                objArr[0] = "kotlinTypeRefiner";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i) {
            case 5:
                objArr[1] = "getAnnotations";
                break;
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/MutableClassDescriptor";
                break;
            case 7:
                objArr[1] = "getModality";
                break;
            case 8:
                objArr[1] = "getKind";
                break;
            case 10:
                objArr[1] = "getVisibility";
                break;
            case 11:
                objArr[1] = "getTypeConstructor";
                break;
            case 13:
                objArr[1] = "getConstructors";
                break;
            case 15:
                objArr[1] = "getDeclaredTypeParameters";
                break;
            case 17:
                objArr[1] = "getUnsubstitutedMemberScope";
                break;
            case 18:
                objArr[1] = "getStaticScope";
                break;
            case 19:
                objArr[1] = "getSealedSubclasses";
                break;
        }
        switch (i) {
            case 5:
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
            case 17:
            case 18:
            case 19:
                break;
            case 6:
                objArr[2] = "setModality";
                break;
            case 9:
                objArr[2] = "setVisibility";
                break;
            case 12:
                objArr[2] = "addSupertype";
                break;
            case 14:
                objArr[2] = "setTypeParameterDescriptors";
                break;
            case 16:
                objArr[2] = "getUnsubstitutedMemberScope";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String format = String.format(str, objArr);
        switch (i) {
            case 5:
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
            case 17:
            case 18:
            case 19:
                throw new IllegalStateException(format);
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            default:
                throw new IllegalArgumentException(format);
        }
    }

    @Override // p000.AbstractC12343o11
    /* renamed from: G */
    public final InterfaceC10139aZ0 mo4948G(C14182zI0 c14182zI0) {
        return ZY0.f19402b;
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
        EnumC7707mx enumC7707mx = this.f49730g;
        if (enumC7707mx != null) {
            return enumC7707mx;
        }
        m31414R(8);
        throw null;
    }

    @Override // p000.InterfaceC6464dx
    /* renamed from: d */
    public final Collection mo4958d() {
        Set set = Collections.EMPTY_SET;
        if (set != null) {
            return set;
        }
        m31414R(13);
        throw null;
    }

    @Override // p000.InterfaceC8037rd
    public final InterfaceC1368Ud getAnnotations() {
        return W81.f16751c;
    }

    @Override // p000.InterfaceC6464dx, p000.QY0
    public final C0621JR getVisibility() {
        C0621JR c0621jr = this.f49732i;
        if (c0621jr != null) {
            return c0621jr;
        }
        m31414R(10);
        throw null;
    }

    @Override // p000.InterfaceC6464dx, p000.InterfaceC0063Ax
    /* renamed from: i */
    public final List mo394i() {
        ArrayList arrayList = this.f49734k;
        if (arrayList != null) {
            return arrayList;
        }
        m31414R(15);
        throw null;
    }

    @Override // p000.InterfaceC6464dx
    public final boolean isInline() {
        return false;
    }

    @Override // p000.InterfaceC6464dx, p000.QY0
    /* renamed from: k */
    public final N01 mo916k() {
        N01 n01 = this.f49731h;
        if (n01 != null) {
            return n01;
        }
        m31414R(7);
        throw null;
    }

    @Override // p000.InterfaceC6464dx
    /* renamed from: l */
    public final boolean mo4959l() {
        return false;
    }

    @Override // p000.InterfaceC8602zx
    /* renamed from: o */
    public final InterfaceC11466ig2 mo2811o() {
        C8136sx c8136sx = this.f49733j;
        if (c8136sx != null) {
            return c8136sx;
        }
        m31414R(11);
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
        return AbstractC7670mM.m32449F0(this);
    }

    @Override // p000.InterfaceC6464dx
    /* renamed from: v */
    public final C1652Yw mo4962v() {
        return null;
    }
}
