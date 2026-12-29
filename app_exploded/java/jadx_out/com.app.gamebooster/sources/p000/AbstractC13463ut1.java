package p000;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* renamed from: ut1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC13463ut1 extends AbstractC7800oM implements InterfaceC13300tt1 {

    /* renamed from: f */
    public boolean f58696f;

    /* renamed from: g */
    public final boolean f58697g;

    /* renamed from: h */
    public final N01 f58698h;

    /* renamed from: i */
    public final InterfaceC14276zt1 f58699i;

    /* renamed from: j */
    public final boolean f58700j;

    /* renamed from: k */
    public final int f58701k;

    /* renamed from: l */
    public C0621JR f58702l;

    /* renamed from: m */
    public InterfaceC9850We0 f58703m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC13463ut1(N01 n01, C0621JR c0621jr, InterfaceC14276zt1 interfaceC14276zt1, InterfaceC1368Ud interfaceC1368Ud, C12352o41 c12352o41, boolean z, boolean z2, boolean z3, int i, IX1 ix1) {
        super(interfaceC14276zt1.mo521f(), interfaceC1368Ud, c12352o41, ix1);
        if (n01 == null) {
            m35007t0(0);
            throw null;
        }
        if (c0621jr == null) {
            m35007t0(1);
            throw null;
        }
        if (interfaceC1368Ud == null) {
            m35007t0(3);
            throw null;
        }
        if (ix1 == null) {
            m35007t0(5);
            throw null;
        }
        this.f58703m = null;
        this.f58698h = n01;
        this.f58702l = c0621jr;
        this.f58699i = interfaceC14276zt1;
        this.f58696f = z;
        this.f58697g = z2;
        this.f58700j = z3;
        this.f58701k = i;
    }

    /* renamed from: t0 */
    public static /* synthetic */ void m35007t0(int i) {
        String str;
        int i2;
        switch (i) {
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 7:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i) {
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                i2 = 2;
                break;
            case 7:
            default:
                i2 = 3;
                break;
        }
        Object[] objArr = new Object[i2];
        switch (i) {
            case 1:
                objArr[0] = "visibility";
                break;
            case 2:
                objArr[0] = "correspondingProperty";
                break;
            case 3:
                objArr[0] = "annotations";
                break;
            case 4:
                objArr[0] = "name";
                break;
            case 5:
                objArr[0] = "source";
                break;
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyAccessorDescriptorImpl";
                break;
            case 7:
                objArr[0] = "substitutor";
                break;
            case 16:
                objArr[0] = "overriddenDescriptors";
                break;
            default:
                objArr[0] = "modality";
                break;
        }
        switch (i) {
            case 6:
                objArr[1] = "getKind";
                break;
            case 7:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyAccessorDescriptorImpl";
                break;
            case 8:
                objArr[1] = "substitute";
                break;
            case 9:
                objArr[1] = "getTypeParameters";
                break;
            case 10:
                objArr[1] = "getModality";
                break;
            case 11:
                objArr[1] = "getVisibility";
                break;
            case 12:
                objArr[1] = "getCorrespondingVariable";
                break;
            case 13:
                objArr[1] = "getCorrespondingProperty";
                break;
            case 14:
                objArr[1] = "getContextReceiverParameters";
                break;
            case 15:
                objArr[1] = "getOverriddenDescriptors";
                break;
        }
        switch (i) {
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                break;
            case 7:
                objArr[2] = "substitute";
                break;
            case 16:
                objArr[2] = "setOverriddenDescriptors";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String format = String.format(str, objArr);
        switch (i) {
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                throw new IllegalStateException(format);
            case 7:
            default:
                throw new IllegalArgumentException(format);
        }
    }

    @Override // p000.InterfaceC7703mt
    /* renamed from: C */
    public final InterfaceC7703mt mo895C(InterfaceC6464dx interfaceC6464dx, N01 n01, C0621JR c0621jr) {
        throw new UnsupportedOperationException("Accessors must be copied by the corresponding property");
    }

    @Override // p000.InterfaceC7564kt
    /* renamed from: E */
    public final C11251hK0 mo896E() {
        return m35008H0().mo896E();
    }

    /* renamed from: H0 */
    public final InterfaceC14276zt1 m35008H0() {
        InterfaceC14276zt1 interfaceC14276zt1 = this.f58699i;
        if (interfaceC14276zt1 != null) {
            return interfaceC14276zt1;
        }
        m35007t0(13);
        throw null;
    }

    @Override // p000.InterfaceC7564kt
    /* renamed from: I */
    public final C11251hK0 mo899I() {
        return m35008H0().mo899I();
    }

    /* renamed from: I0 */
    public final ArrayList m35009I0(boolean z) {
        ArrayList arrayList = new ArrayList(0);
        for (InterfaceC14276zt1 interfaceC14276zt1 : m35008H0().mo913g()) {
            AbstractC7670mM getter = z ? interfaceC14276zt1.getGetter() : interfaceC14276zt1.getSetter();
            if (getter != null) {
                arrayList.add(getter);
            }
        }
        return arrayList;
    }

    @Override // p000.QY0
    /* renamed from: P */
    public final boolean mo906P() {
        return false;
    }

    @Override // p000.InterfaceC7564kt
    /* renamed from: X */
    public final boolean mo4879X() {
        return false;
    }

    @Override // p000.QY0
    /* renamed from: Z */
    public final boolean mo907Z() {
        return false;
    }

    @Override // p000.InterfaceC7703mt
    /* renamed from: b */
    public final int mo908b() {
        int i = this.f58701k;
        if (i != 0) {
            return i;
        }
        m35007t0(6);
        throw null;
    }

    @Override // p000.InterfaceC9850We0, p000.M22
    /* renamed from: c */
    public final InterfaceC9850We0 mo910c(Qg2 qg2) {
        if (qg2 != null) {
            return this;
        }
        m35007t0(7);
        throw null;
    }

    @Override // p000.InterfaceC9850We0
    /* renamed from: d0 */
    public final InterfaceC9850We0 mo7976d0() {
        return this.f58703m;
    }

    @Override // p000.InterfaceC7564kt
    /* renamed from: f0 */
    public final List mo912f0() {
        List mo912f0 = m35008H0().mo912f0();
        if (mo912f0 != null) {
            return mo912f0;
        }
        m35007t0(14);
        throw null;
    }

    @Override // p000.InterfaceC7564kt
    public final List getTypeParameters() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        m35007t0(9);
        throw null;
    }

    @Override // p000.InterfaceC7953qM, p000.QY0
    public final C0621JR getVisibility() {
        C0621JR c0621jr = this.f58702l;
        if (c0621jr != null) {
            return c0621jr;
        }
        m35007t0(11);
        throw null;
    }

    @Override // p000.InterfaceC9850We0
    /* renamed from: i0 */
    public final boolean mo7977i0() {
        return false;
    }

    @Override // p000.QY0
    public final boolean isExternal() {
        return this.f58697g;
    }

    @Override // p000.InterfaceC9850We0
    public final boolean isInfix() {
        return false;
    }

    @Override // p000.InterfaceC9850We0
    public final boolean isInline() {
        return this.f58700j;
    }

    @Override // p000.InterfaceC9850We0
    public final boolean isOperator() {
        return false;
    }

    @Override // p000.InterfaceC9850We0
    public final boolean isSuspend() {
        return false;
    }

    @Override // p000.InterfaceC7703mt
    /* renamed from: j0 */
    public final void mo915j0(Collection collection) {
        if (collection != null) {
            return;
        }
        m35007t0(16);
        throw null;
    }

    @Override // p000.QY0
    /* renamed from: k */
    public final N01 mo916k() {
        N01 n01 = this.f58698h;
        if (n01 != null) {
            return n01;
        }
        m35007t0(10);
        throw null;
    }

    @Override // p000.InterfaceC9850We0
    /* renamed from: k0 */
    public final boolean mo7978k0() {
        return false;
    }

    @Override // p000.InterfaceC7564kt
    /* renamed from: n */
    public final Object mo918n(C1752aS c1752aS) {
        return null;
    }

    @Override // p000.InterfaceC9850We0
    /* renamed from: u */
    public final boolean mo5627u() {
        return false;
    }

    @Override // p000.M22
    /* renamed from: c */
    public final /* bridge */ /* synthetic */ InterfaceC7733nM mo910c(Qg2 qg2) {
        mo910c(qg2);
        return this;
    }
}
