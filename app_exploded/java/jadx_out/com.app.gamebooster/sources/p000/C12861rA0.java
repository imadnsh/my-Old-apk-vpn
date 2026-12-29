package p000;

import java.util.ArrayList;
import kotlin.Pair;

/* renamed from: rA0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C12861rA0 extends C8747Bt1 implements InterfaceC10576dA0 {

    /* renamed from: B */
    public final boolean f55986B;

    /* renamed from: C */
    public final Pair f55987C;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12861rA0(InterfaceC7602lM interfaceC7602lM, InterfaceC1368Ud interfaceC1368Ud, N01 n01, C0621JR c0621jr, boolean z, C12352o41 c12352o41, IX1 ix1, InterfaceC14276zt1 interfaceC14276zt1, int i, boolean z2, Pair pair) {
        super(interfaceC7602lM, interfaceC14276zt1, interfaceC1368Ud, n01, c0621jr, z, c12352o41, i, ix1, false, false, false, false, false);
        if (interfaceC7602lM == null) {
            m33773t0(0);
            throw null;
        }
        if (interfaceC1368Ud == null) {
            m33773t0(1);
            throw null;
        }
        if (n01 == null) {
            m33773t0(2);
            throw null;
        }
        if (c0621jr == null) {
            m33773t0(3);
            throw null;
        }
        if (c12352o41 == null) {
            m33773t0(4);
            throw null;
        }
        if (ix1 == null) {
            m33773t0(5);
            throw null;
        }
        if (i == 0) {
            m33773t0(6);
            throw null;
        }
        this.f55986B = z2;
        this.f55987C = pair;
    }

    /* renamed from: P0 */
    public static C12861rA0 m33772P0(InterfaceC7602lM interfaceC7602lM, SK0 sk0, C0621JR c0621jr, boolean z, C12352o41 c12352o41, C13048sK1 c13048sK1, boolean z2) {
        N01 n01 = N01.f9825b;
        if (interfaceC7602lM == null) {
            m33773t0(7);
            throw null;
        }
        if (c12352o41 != null) {
            return new C12861rA0(interfaceC7602lM, sk0, n01, c0621jr, z, c12352o41, c13048sK1, null, 1, z2, null);
        }
        m33773t0(11);
        throw null;
    }

    /* renamed from: t0 */
    public static /* synthetic */ void m33773t0(int i) {
        String str = i != 21 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i != 21 ? 3 : 2];
        switch (i) {
            case 1:
            case 8:
                objArr[0] = "annotations";
                break;
            case 2:
            case 9:
                objArr[0] = "modality";
                break;
            case 3:
            case 10:
                objArr[0] = "visibility";
                break;
            case 4:
            case 11:
                objArr[0] = "name";
                break;
            case 5:
            case 12:
            case 18:
                objArr[0] = "source";
                break;
            case 6:
            case 16:
                objArr[0] = "kind";
                break;
            case 7:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 13:
                objArr[0] = "newOwner";
                break;
            case 14:
                objArr[0] = "newModality";
                break;
            case 15:
                objArr[0] = "newVisibility";
                break;
            case 17:
                objArr[0] = "newName";
                break;
            case 19:
                objArr[0] = "enhancedValueParameterTypes";
                break;
            case 20:
                objArr[0] = "enhancedReturnType";
                break;
            case 21:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaPropertyDescriptor";
                break;
            case 22:
                objArr[0] = "inType";
                break;
        }
        if (i != 21) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaPropertyDescriptor";
        } else {
            objArr[1] = "enhance";
        }
        switch (i) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
                objArr[2] = "create";
                break;
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 19:
            case 20:
                objArr[2] = "enhance";
                break;
            case 21:
                break;
            case 22:
                objArr[2] = "setInType";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String format = String.format(str, objArr);
        if (i == 21) {
            throw new IllegalStateException(format);
        }
    }

    @Override // p000.C8747Bt1
    /* renamed from: J0 */
    public final C8747Bt1 mo901J0(InterfaceC7602lM interfaceC7602lM, N01 n01, C0621JR c0621jr, InterfaceC14276zt1 interfaceC14276zt1, int i, C12352o41 c12352o41) {
        if (interfaceC7602lM == null) {
            m33773t0(13);
            throw null;
        }
        if (n01 == null) {
            m33773t0(14);
            throw null;
        }
        if (c0621jr == null) {
            m33773t0(15);
            throw null;
        }
        if (i == 0) {
            m33773t0(16);
            throw null;
        }
        if (c12352o41 == null) {
            m33773t0(17);
            throw null;
        }
        return new C12861rA0(interfaceC7602lM, getAnnotations(), n01, c0621jr, this.f1369g, c12352o41, IX1.f6443j9, interfaceC14276zt1, i, this.f55986B, this.f55987C);
    }

    @Override // p000.C8747Bt1
    /* renamed from: N0 */
    public final void mo904N0(AbstractC13206tI0 abstractC13206tI0) {
    }

    @Override // p000.Ql2, p000.InterfaceC7564kt
    /* renamed from: X */
    public final boolean mo4879X() {
        return false;
    }

    @Override // p000.C8747Bt1, p000.Pl2
    public final boolean isConst() {
        AbstractC13206tI0 type = getType();
        if (!this.f55986B) {
            return false;
        }
        AbstractC10379bz0.m10865q(type, "type");
        if (((!AbstractC11247hI0.m29998G(type) && !AbstractC11478ik2.m30371a(type)) || Ug2.m7392e(type)) && !AbstractC11247hI0.m29999H(type)) {
            return false;
        }
        C1501Wd c1501Wd = AbstractC13588vg2.f59268a;
        C9576Rc0 c9576Rc0 = KC0.f7784p;
        AbstractC10379bz0.m10864p(c9576Rc0, "ENHANCED_NULLABILITY_ANNOTATION");
        return !AbstractC10075a61.m9153Q(type, c9576Rc0) || AbstractC11247hI0.m29999H(type);
    }

    @Override // p000.C8747Bt1, p000.InterfaceC7564kt
    /* renamed from: n */
    public final Object mo918n(C1752aS c1752aS) {
        Pair pair = this.f55987C;
        if (pair == null || !((C1752aS) pair.f51157a).equals(c1752aS)) {
            return null;
        }
        return pair.f51158b;
    }

    @Override // p000.InterfaceC10576dA0
    /* renamed from: q0 */
    public final InterfaceC10576dA0 mo28786q0(AbstractC13206tI0 abstractC13206tI0, ArrayList arrayList, AbstractC13206tI0 abstractC13206tI02, Pair pair) {
        AbstractC13206tI0 abstractC13206tI03;
        C8801Ct1 c8801Ct1;
        C9125It1 c9125It1;
        InterfaceC14276zt1 mo191a = mo191a() == this ? null : mo191a();
        C12861rA0 c12861rA0 = new C12861rA0(mo521f(), getAnnotations(), mo916k(), getVisibility(), this.f1369g, getName(), getSource(), mo191a, mo908b(), this.f55986B, pair);
        C8801Ct1 c8801Ct12 = this.f1386x;
        if (c8801Ct12 != null) {
            C8801Ct1 c8801Ct13 = new C8801Ct1(c12861rA0, c8801Ct12.getAnnotations(), c8801Ct12.mo916k(), c8801Ct12.getVisibility(), c8801Ct12.f58696f, c8801Ct12.f58697g, c8801Ct12.f58700j, mo908b(), mo191a == null ? null : mo191a.getGetter(), c8801Ct12.getSource());
            c8801Ct13.f58703m = c8801Ct12.f58703m;
            abstractC13206tI03 = abstractC13206tI02;
            c8801Ct13.f2266n = abstractC13206tI03;
            c8801Ct1 = c8801Ct13;
        } else {
            abstractC13206tI03 = abstractC13206tI02;
            c8801Ct1 = null;
        }
        C9125It1 c9125It12 = this.f1387y;
        if (c9125It12 != null) {
            C9125It1 c9125It13 = c9125It12;
            c9125It1 = new C9125It1(c12861rA0, c9125It12.getAnnotations(), c9125It13.mo916k(), c9125It13.getVisibility(), c9125It13.f58696f, c9125It13.f58697g, c9125It13.f58700j, mo908b(), mo191a == null ? null : mo191a.getSetter(), c9125It12.getSource());
            c9125It1.f58703m = c9125It1.f58703m;
            Ml2 ml2 = (Ml2) c9125It12.mo1413z().get(0);
            if (ml2 == null) {
                C9125It1.m3690t0(6);
                throw null;
            }
            c9125It1.f6671n = ml2;
        } else {
            c9125It1 = null;
        }
        c12861rA0.m902L0(c8801Ct1, c9125It1, this.f1388z, this.f1368A);
        InterfaceC13254te0 interfaceC13254te0 = this.f1371i;
        if (interfaceC13254te0 != null) {
            c12861rA0.m903M0(this.f1370h, interfaceC13254te0);
        }
        c12861rA0.mo915j0(mo913g());
        c12861rA0.m905O0(abstractC13206tI03, getTypeParameters(), this.f1383u, abstractC13206tI0 != null ? AbstractC12776qh2.m33608A(this, abstractC13206tI0, W81.f16751c) : null, C12994s00.f56619a);
        return c12861rA0;
    }
}
