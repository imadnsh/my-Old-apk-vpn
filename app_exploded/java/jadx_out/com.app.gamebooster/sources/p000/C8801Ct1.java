package p000;

import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* renamed from: Ct1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C8801Ct1 extends AbstractC13463ut1 implements InterfaceC13300tt1 {

    /* renamed from: n */
    public AbstractC13206tI0 f2266n;

    /* renamed from: o */
    public final C8801Ct1 f2267o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8801Ct1(InterfaceC14276zt1 interfaceC14276zt1, InterfaceC1368Ud interfaceC1368Ud, N01 n01, C0621JR c0621jr, boolean z, boolean z2, boolean z3, int i, C8801Ct1 c8801Ct1, IX1 ix1) {
        super(n01, c0621jr, interfaceC14276zt1, interfaceC1368Ud, C12352o41.m32910g("<get-" + interfaceC14276zt1.getName() + ">"), z, z2, z3, i, ix1);
        if (interfaceC1368Ud == null) {
            m1410t0(1);
            throw null;
        }
        if (n01 == null) {
            m1410t0(2);
            throw null;
        }
        if (c0621jr == null) {
            m1410t0(3);
            throw null;
        }
        if (i == 0) {
            m1410t0(4);
            throw null;
        }
        if (ix1 == null) {
            m1410t0(5);
            throw null;
        }
        this.f2267o = c8801Ct1 != null ? c8801Ct1 : this;
    }

    /* renamed from: t0 */
    public static /* synthetic */ void m1410t0(int i) {
        String str = (i == 6 || i == 7 || i == 8) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 6 || i == 7 || i == 8) ? 2 : 3];
        switch (i) {
            case 1:
                objArr[0] = "annotations";
                break;
            case 2:
                objArr[0] = "modality";
                break;
            case 3:
                objArr[0] = "visibility";
                break;
            case 4:
                objArr[0] = "kind";
                break;
            case 5:
                objArr[0] = "source";
                break;
            case 6:
            case 7:
            case 8:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyGetterDescriptorImpl";
                break;
            default:
                objArr[0] = "correspondingProperty";
                break;
        }
        if (i == 6) {
            objArr[1] = "getOverriddenDescriptors";
        } else if (i == 7) {
            objArr[1] = "getValueParameters";
        } else if (i != 8) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyGetterDescriptorImpl";
        } else {
            objArr[1] = "getOriginal";
        }
        if (i != 6 && i != 7 && i != 8) {
            objArr[2] = "<init>";
        }
        String format = String.format(str, objArr);
        if (i != 6 && i != 7 && i != 8) {
            throw new IllegalArgumentException(format);
        }
        throw new IllegalStateException(format);
    }

    @Override // p000.AbstractC7800oM, p000.AbstractC7670mM, p000.InterfaceC7602lM, p000.InterfaceC9850We0, p000.InterfaceC7703mt, p000.InterfaceC7564kt
    /* renamed from: J0, reason: merged with bridge method [inline-methods] */
    public final C8801Ct1 mo191a() {
        C8801Ct1 c8801Ct1 = this.f2267o;
        if (c8801Ct1 != null) {
            return c8801Ct1;
        }
        m1410t0(8);
        throw null;
    }

    /* renamed from: K0 */
    public final void m1412K0(AbstractC13206tI0 abstractC13206tI0) {
        if (abstractC13206tI0 == null) {
            abstractC13206tI0 = m35008H0().getType();
        }
        this.f2266n = abstractC13206tI0;
    }

    @Override // p000.InterfaceC7602lM
    /* renamed from: c0 */
    public final Object mo520c0(InterfaceC7884pM interfaceC7884pM, Object obj) {
        return interfaceC7884pM.mo5895e(this, obj);
    }

    @Override // p000.InterfaceC7703mt
    /* renamed from: g */
    public final Collection mo913g() {
        return m35009I0(true);
    }

    @Override // p000.InterfaceC7564kt
    public final AbstractC13206tI0 getReturnType() {
        return this.f2266n;
    }

    @Override // p000.InterfaceC7564kt
    /* renamed from: z */
    public final List mo1413z() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        m1410t0(7);
        throw null;
    }
}
