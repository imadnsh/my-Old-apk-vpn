package p000;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Pair;

/* renamed from: oA0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C12369oA0 extends AU1 implements InterfaceC10576dA0 {

    /* renamed from: G */
    public static final C1752aS f53791G = new C1752aS();

    /* renamed from: H */
    public static final C1752aS f53792H = new C1752aS();

    /* renamed from: E */
    public int f53793E;

    /* renamed from: F */
    public final boolean f53794F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12369oA0(InterfaceC7602lM interfaceC7602lM, AU1 au1, InterfaceC1368Ud interfaceC1368Ud, C12352o41 c12352o41, int i, IX1 ix1, boolean z) {
        super(interfaceC7602lM, au1, interfaceC1368Ud, c12352o41, i, ix1);
        if (interfaceC7602lM == null) {
            m32949t0(0);
            throw null;
        }
        if (interfaceC1368Ud == null) {
            m32949t0(1);
            throw null;
        }
        if (c12352o41 == null) {
            m32949t0(2);
            throw null;
        }
        if (i == 0) {
            m32949t0(3);
            throw null;
        }
        this.f53793E = 0;
        this.f53794F = z;
    }

    /* renamed from: W0 */
    public static C12369oA0 m32948W0(InterfaceC7602lM interfaceC7602lM, SK0 sk0, C12352o41 c12352o41, C13048sK1 c13048sK1, boolean z) {
        if (interfaceC7602lM == null) {
            m32949t0(5);
            throw null;
        }
        if (c12352o41 != null) {
            return new C12369oA0(interfaceC7602lM, null, sk0, c12352o41, 1, c13048sK1, z);
        }
        m32949t0(7);
        throw null;
    }

    /* renamed from: t0 */
    public static /* synthetic */ void m32949t0(int i) {
        String str = (i == 13 || i == 18 || i == 21) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 13 || i == 18 || i == 21) ? 2 : 3];
        switch (i) {
            case 1:
            case 6:
            case 16:
                objArr[0] = "annotations";
                break;
            case 2:
            case 7:
                objArr[0] = "name";
                break;
            case 3:
            case 15:
                objArr[0] = "kind";
                break;
            case 4:
            case 8:
            case 17:
                objArr[0] = "source";
                break;
            case 5:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 9:
                objArr[0] = "contextReceiverParameters";
                break;
            case 10:
                objArr[0] = "typeParameters";
                break;
            case 11:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case 12:
                objArr[0] = "visibility";
                break;
            case 13:
            case 18:
            case 21:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor";
                break;
            case 14:
                objArr[0] = "newOwner";
                break;
            case 19:
                objArr[0] = "enhancedValueParameterTypes";
                break;
            case 20:
                objArr[0] = "enhancedReturnType";
                break;
        }
        if (i == 13) {
            objArr[1] = "initialize";
        } else if (i == 18) {
            objArr[1] = "createSubstitutedCopy";
        } else if (i != 21) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor";
        } else {
            objArr[1] = "enhance";
        }
        switch (i) {
            case 5:
            case 6:
            case 7:
            case 8:
                objArr[2] = "createJavaMethod";
                break;
            case 9:
            case 10:
            case 11:
            case 12:
                objArr[2] = "initialize";
                break;
            case 13:
            case 18:
            case 21:
                break;
            case 14:
            case 15:
            case 16:
            case 17:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 19:
            case 20:
                objArr[2] = "enhance";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String format = String.format(str, objArr);
        if (i != 13 && i != 18 && i != 21) {
            throw new IllegalArgumentException(format);
        }
        throw new IllegalStateException(format);
    }

    @Override // p000.AU1, p000.AbstractC9958Ye0
    /* renamed from: J0 */
    public final AbstractC9958Ye0 mo186J0(int i, InterfaceC1368Ud interfaceC1368Ud, InterfaceC7602lM interfaceC7602lM, InterfaceC9850We0 interfaceC9850We0, C12352o41 c12352o41, IX1 ix1) {
        if (interfaceC7602lM == null) {
            m32949t0(14);
            throw null;
        }
        if (i == 0) {
            m32949t0(15);
            throw null;
        }
        if (interfaceC1368Ud == null) {
            m32949t0(16);
            throw null;
        }
        AU1 au1 = (AU1) interfaceC9850We0;
        if (c12352o41 == null) {
            c12352o41 = getName();
        }
        C12369oA0 c12369oA0 = new C12369oA0(interfaceC7602lM, au1, interfaceC1368Ud, c12352o41, i, ix1, this.f53794F);
        int i2 = this.f53793E;
        boolean z = false;
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        throw null;
                    }
                }
            }
            z = true;
        }
        c12369oA0.m32950X0(z, AbstractC8432xM.m35715a(i2));
        return c12369oA0;
    }

    @Override // p000.AU1
    /* renamed from: V0 */
    public final AU1 mo190V0(C11251hK0 c11251hK0, C11251hK0 c11251hK02, List list, List list2, List list3, AbstractC13206tI0 abstractC13206tI0, N01 n01, C0621JR c0621jr, Map map) {
        C7502jw c7502jw;
        if (list == null) {
            m32949t0(9);
            throw null;
        }
        if (list2 == null) {
            m32949t0(10);
            throw null;
        }
        if (list3 == null) {
            m32949t0(11);
            throw null;
        }
        if (c0621jr == null) {
            m32949t0(12);
            throw null;
        }
        super.mo190V0(c11251hK0, c11251hK02, list, list2, list3, abstractC13206tI0, n01, c0621jr, map);
        for (C7772nw c7772nw : AbstractC13424ug1.f58583d) {
            C10428cG1 c10428cG1 = c7772nw.f53635b;
            C12352o41 c12352o41 = c7772nw.f53634a;
            if (c12352o41 == null || AbstractC10379bz0.m10859k(getName(), c12352o41)) {
                if (c10428cG1 != null) {
                    String m32911b = getName().m32911b();
                    AbstractC10379bz0.m10864p(m32911b, "asString(...)");
                    if (!c10428cG1.m11017c(m32911b)) {
                        continue;
                    }
                }
                Collection collection = c7772nw.f53636c;
                if (collection == null || collection.contains(getName())) {
                    InterfaceC6726hw[] interfaceC6726hwArr = c7772nw.f53638e;
                    int length = interfaceC6726hwArr.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            c7502jw = ((String) c7772nw.f53637d.invoke(this)) != null ? new C7502jw(false) : C7502jw.f50493c;
                        } else {
                            if (interfaceC6726hwArr[i].mo8636a(this) != null) {
                                c7502jw = new C7502jw(false);
                                break;
                            }
                            i++;
                        }
                    }
                    this.f18724n = c7502jw.f51252a;
                    return this;
                }
            }
        }
        c7502jw = C7502jw.f50492b;
        this.f18724n = c7502jw.f51252a;
        return this;
    }

    @Override // p000.AbstractC9958Ye0, p000.InterfaceC7564kt
    /* renamed from: X */
    public final boolean mo4879X() {
        return AbstractC8432xM.m35715a(this.f53793E);
    }

    /* renamed from: X0 */
    public final void m32950X0(boolean z, boolean z2) {
        this.f53793E = z ? z2 ? 4 : 2 : z2 ? 3 : 1;
    }

    @Override // p000.InterfaceC10576dA0
    /* renamed from: q0 */
    public final InterfaceC10576dA0 mo28786q0(AbstractC13206tI0 abstractC13206tI0, ArrayList arrayList, AbstractC13206tI0 abstractC13206tI02, Pair pair) {
        ArrayList m10872x = AbstractC10379bz0.m10872x(arrayList, mo1413z(), this);
        C11251hK0 m33608A = abstractC13206tI0 == null ? null : AbstractC12776qh2.m33608A(this, abstractC13206tI0, W81.f16751c);
        C9904Xe0 m8661N0 = m8661N0(Qg2.f12593b);
        m8661N0.f17811g = m10872x;
        m8661N0.f17815k = abstractC13206tI02;
        m8661N0.f17813i = m33608A;
        m8661N0.f17820p = true;
        m8661N0.f17819o = true;
        C12369oA0 c12369oA0 = (C12369oA0) m8661N0.f17828x.mo8660K0(m8661N0);
        if (pair != null) {
            c12369oA0.m8662O0((C1752aS) pair.f51157a, pair.f51158b);
        }
        if (c12369oA0 != null) {
            return c12369oA0;
        }
        m32949t0(21);
        throw null;
    }
}
