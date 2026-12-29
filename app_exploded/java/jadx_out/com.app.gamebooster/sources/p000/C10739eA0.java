package p000;

import java.util.ArrayList;
import kotlin.Pair;

/* renamed from: eA0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C10739eA0 extends C1652Yw implements InterfaceC10576dA0 {

    /* renamed from: F */
    public Boolean f43874F;

    /* renamed from: G */
    public Boolean f43875G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10739eA0(InterfaceC6464dx interfaceC6464dx, C10739eA0 c10739eA0, InterfaceC1368Ud interfaceC1368Ud, boolean z, int i, IX1 ix1) {
        super(interfaceC6464dx, c10739eA0, interfaceC1368Ud, z, i, ix1);
        if (interfaceC6464dx == null) {
            m29021t0(0);
            throw null;
        }
        if (interfaceC1368Ud == null) {
            m29021t0(1);
            throw null;
        }
        if (i == 0) {
            m29021t0(2);
            throw null;
        }
        if (ix1 == null) {
            m29021t0(3);
            throw null;
        }
        this.f43874F = null;
        this.f43875G = null;
    }

    /* renamed from: Y0 */
    public static C10739eA0 m29020Y0(InterfaceC6464dx interfaceC6464dx, InterfaceC1368Ud interfaceC1368Ud, boolean z, C13048sK1 c13048sK1) {
        if (interfaceC6464dx != null) {
            return new C10739eA0(interfaceC6464dx, null, interfaceC1368Ud, z, 1, c13048sK1);
        }
        m29021t0(4);
        throw null;
    }

    /* renamed from: t0 */
    public static /* synthetic */ void m29021t0(int i) {
        String str = (i == 11 || i == 18) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 11 || i == 18) ? 2 : 3];
        switch (i) {
            case 1:
            case 5:
            case 9:
            case 15:
                objArr[0] = "annotations";
                break;
            case 2:
            case 8:
            case 13:
                objArr[0] = "kind";
                break;
            case 3:
            case 6:
            case 10:
                objArr[0] = "source";
                break;
            case 4:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 7:
            case 12:
                objArr[0] = "newOwner";
                break;
            case 11:
            case 18:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaClassConstructorDescriptor";
                break;
            case 14:
                objArr[0] = "sourceElement";
                break;
            case 16:
                objArr[0] = "enhancedValueParameterTypes";
                break;
            case 17:
                objArr[0] = "enhancedReturnType";
                break;
        }
        if (i == 11) {
            objArr[1] = "createSubstitutedCopy";
        } else if (i != 18) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaClassConstructorDescriptor";
        } else {
            objArr[1] = "enhance";
        }
        switch (i) {
            case 4:
            case 5:
            case 6:
                objArr[2] = "createJavaConstructor";
                break;
            case 7:
            case 8:
            case 9:
            case 10:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 11:
            case 18:
                break;
            case 12:
            case 13:
            case 14:
            case 15:
                objArr[2] = "createDescriptor";
                break;
            case 16:
            case 17:
                objArr[2] = "enhance";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String format = String.format(str, objArr);
        if (i != 11 && i != 18) {
            throw new IllegalArgumentException(format);
        }
        throw new IllegalStateException(format);
    }

    @Override // p000.C1652Yw, p000.AbstractC9958Ye0
    /* renamed from: J0 */
    public final /* bridge */ /* synthetic */ AbstractC9958Ye0 mo186J0(int i, InterfaceC1368Ud interfaceC1368Ud, InterfaceC7602lM interfaceC7602lM, InterfaceC9850We0 interfaceC9850We0, C12352o41 c12352o41, IX1 ix1) {
        return m29022Z0(interfaceC7602lM, interfaceC9850We0, i, interfaceC1368Ud, ix1);
    }

    @Override // p000.AbstractC9958Ye0
    /* renamed from: P0 */
    public final void mo8663P0(boolean z) {
        this.f43874F = Boolean.valueOf(z);
    }

    @Override // p000.AbstractC9958Ye0
    /* renamed from: Q0 */
    public final void mo8664Q0(boolean z) {
        this.f43875G = Boolean.valueOf(z);
    }

    @Override // p000.C1652Yw
    /* renamed from: S0 */
    public final /* bridge */ /* synthetic */ C1652Yw mo186J0(int i, InterfaceC1368Ud interfaceC1368Ud, InterfaceC7602lM interfaceC7602lM, InterfaceC9850We0 interfaceC9850We0, C12352o41 c12352o41, IX1 ix1) {
        return m29022Z0(interfaceC7602lM, interfaceC9850We0, i, interfaceC1368Ud, ix1);
    }

    @Override // p000.AbstractC9958Ye0, p000.InterfaceC7564kt
    /* renamed from: X */
    public final boolean mo4879X() {
        return this.f43875G.booleanValue();
    }

    /* renamed from: Z0 */
    public final C10739eA0 m29022Z0(InterfaceC7602lM interfaceC7602lM, InterfaceC9850We0 interfaceC9850We0, int i, InterfaceC1368Ud interfaceC1368Ud, IX1 ix1) {
        if (interfaceC7602lM == null) {
            m29021t0(7);
            throw null;
        }
        if (i == 0) {
            m29021t0(8);
            throw null;
        }
        if (interfaceC1368Ud == null) {
            m29021t0(9);
            throw null;
        }
        if (ix1 == null) {
            m29021t0(10);
            throw null;
        }
        if (i != 1 && i != 4) {
            throw new IllegalStateException("Attempt at creating a constructor that is not a declaration: \ncopy from: " + this + "\nnewOwner: " + interfaceC7602lM + "\nkind: " + AbstractC8323vk.m35214y(i));
        }
        InterfaceC6464dx interfaceC6464dx = (InterfaceC6464dx) interfaceC7602lM;
        C10739eA0 c10739eA0 = (C10739eA0) interfaceC9850We0;
        if (i == 0) {
            m29021t0(13);
            throw null;
        }
        C10739eA0 c10739eA02 = new C10739eA0(interfaceC6464dx, c10739eA0, interfaceC1368Ud, this.f18915E, i, ix1);
        Boolean bool = this.f43874F;
        bool.getClass();
        c10739eA02.f43874F = bool;
        Boolean bool2 = this.f43875G;
        bool2.getClass();
        c10739eA02.f43875G = bool2;
        return c10739eA02;
    }

    @Override // p000.InterfaceC10576dA0
    /* renamed from: q0 */
    public final InterfaceC10576dA0 mo28786q0(AbstractC13206tI0 abstractC13206tI0, ArrayList arrayList, AbstractC13206tI0 abstractC13206tI02, Pair pair) {
        C10739eA0 m29022Z0 = m29022Z0(mo521f(), null, mo908b(), getAnnotations(), getSource());
        m29022Z0.mo187M0(abstractC13206tI0 == null ? null : AbstractC12776qh2.m33608A(m29022Z0, abstractC13206tI0, W81.f16751c), this.f18721k, C12994s00.f56619a, getTypeParameters(), AbstractC10379bz0.m10872x(arrayList, mo1413z(), m29022Z0), abstractC13206tI02, mo916k(), getVisibility());
        if (pair != null) {
            m29022Z0.m8662O0((C1752aS) pair.f51157a, pair.f51158b);
        }
        return m29022Z0;
    }
}
