package p000;

import java.util.List;

/* renamed from: p2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC7864p2 extends AbstractC7800oM implements Eg2 {

    /* renamed from: f */
    public final Rl2 f54532f;

    /* renamed from: g */
    public final boolean f54533g;

    /* renamed from: h */
    public final int f54534h;

    /* renamed from: i */
    public final C13550vR0 f54535i;

    /* renamed from: j */
    public final C13550vR0 f54536j;

    /* renamed from: k */
    public final C14038yR0 f54537k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC7864p2(V02 v02, InterfaceC7602lM interfaceC7602lM, InterfaceC1368Ud interfaceC1368Ud, C12352o41 c12352o41, Rl2 rl2, boolean z, int i, V81 v81) {
        super(interfaceC7602lM, interfaceC1368Ud, c12352o41, IX1.f6443j9);
        if (v02 == null) {
            m33128t0(0);
            throw null;
        }
        if (interfaceC7602lM == null) {
            m33128t0(1);
            throw null;
        }
        if (interfaceC1368Ud == null) {
            m33128t0(2);
            throw null;
        }
        if (c12352o41 == null) {
            m33128t0(3);
            throw null;
        }
        if (rl2 == null) {
            m33128t0(4);
            throw null;
        }
        if (v81 == null) {
            m33128t0(6);
            throw null;
        }
        this.f54532f = rl2;
        this.f54533g = z;
        this.f54534h = i;
        C7650m2 c7650m2 = new C7650m2(this, v02, v81);
        C14038yR0 c14038yR0 = (C14038yR0) v02;
        this.f54535i = new C13550vR0(c14038yR0, c7650m2);
        this.f54536j = new C13550vR0(c14038yR0, new C7713n2(this, c12352o41, 0));
        this.f54537k = c14038yR0;
    }

    /* renamed from: t0 */
    public static /* synthetic */ void m33128t0(int i) {
        String str;
        int i2;
        switch (i) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 12:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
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
                objArr[0] = "containingDeclaration";
                break;
            case 2:
                objArr[0] = "annotations";
                break;
            case 3:
                objArr[0] = "name";
                break;
            case 4:
                objArr[0] = "variance";
                break;
            case 5:
                objArr[0] = "source";
                break;
            case 6:
                objArr[0] = "supertypeLoopChecker";
                break;
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor";
                break;
            case 12:
                objArr[0] = "bounds";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        switch (i) {
            case 7:
                objArr[1] = "getVariance";
                break;
            case 8:
                objArr[1] = "getUpperBounds";
                break;
            case 9:
                objArr[1] = "getTypeConstructor";
                break;
            case 10:
                objArr[1] = "getDefaultType";
                break;
            case 11:
                objArr[1] = "getOriginal";
                break;
            case 12:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor";
                break;
            case 13:
                objArr[1] = "processBoundsWithoutCycles";
                break;
            case 14:
                objArr[1] = "getStorageManager";
                break;
        }
        switch (i) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                break;
            case 12:
                objArr[2] = "processBoundsWithoutCycles";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String format = String.format(str, objArr);
        switch (i) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                throw new IllegalStateException(format);
            case 12:
            default:
                throw new IllegalArgumentException(format);
        }
    }

    @Override // p000.Eg2
    /* renamed from: F */
    public final V02 mo1941F() {
        C14038yR0 c14038yR0 = this.f54537k;
        if (c14038yR0 != null) {
            return c14038yR0;
        }
        m33128t0(14);
        throw null;
    }

    @Override // p000.AbstractC7800oM
    /* renamed from: G0 */
    public final InterfaceC7733nM mo191a() {
        return this;
    }

    /* renamed from: H0 */
    public List mo33129H0(List list) {
        return list;
    }

    /* renamed from: I0 */
    public abstract List mo2335I0();

    @Override // p000.Eg2
    /* renamed from: K */
    public final boolean mo1942K() {
        return false;
    }

    @Override // p000.AbstractC7800oM, p000.AbstractC7670mM, p000.InterfaceC7602lM, p000.InterfaceC9850We0, p000.InterfaceC7703mt, p000.InterfaceC7564kt
    /* renamed from: a */
    public final InterfaceC8602zx mo191a() {
        return this;
    }

    @Override // p000.InterfaceC7602lM
    /* renamed from: c0 */
    public final Object mo520c0(InterfaceC7884pM interfaceC7884pM, Object obj) {
        return interfaceC7884pM.mo5883A(this, obj);
    }

    @Override // p000.Eg2
    public final int getIndex() {
        return this.f54534h;
    }

    @Override // p000.Eg2
    public final List getUpperBounds() {
        List mo1042b = ((C7779o2) mo2811o()).mo1042b();
        if (mo1042b != null) {
            return mo1042b;
        }
        m33128t0(8);
        throw null;
    }

    @Override // p000.InterfaceC8602zx
    /* renamed from: h */
    public final KU1 mo2810h() {
        KU1 ku1 = (KU1) this.f54536j.invoke();
        if (ku1 != null) {
            return ku1;
        }
        m33128t0(10);
        throw null;
    }

    @Override // p000.InterfaceC8602zx
    /* renamed from: o */
    public final InterfaceC11466ig2 mo2811o() {
        InterfaceC11466ig2 interfaceC11466ig2 = (InterfaceC11466ig2) this.f54535i.invoke();
        if (interfaceC11466ig2 != null) {
            return interfaceC11466ig2;
        }
        m33128t0(9);
        throw null;
    }

    @Override // p000.Eg2
    /* renamed from: p */
    public final boolean mo1943p() {
        return this.f54533g;
    }

    @Override // p000.Eg2
    /* renamed from: s */
    public final Rl2 mo1944s() {
        Rl2 rl2 = this.f54532f;
        if (rl2 != null) {
            return rl2;
        }
        m33128t0(7);
        throw null;
    }

    @Override // p000.AbstractC7800oM, p000.AbstractC7670mM, p000.InterfaceC7602lM, p000.InterfaceC9850We0, p000.InterfaceC7703mt, p000.InterfaceC7564kt
    /* renamed from: a */
    public final InterfaceC7602lM mo191a() {
        return this;
    }

    @Override // p000.AbstractC7800oM, p000.AbstractC7670mM, p000.InterfaceC7602lM, p000.InterfaceC9850We0, p000.InterfaceC7703mt, p000.InterfaceC7564kt
    /* renamed from: a */
    public final Eg2 mo191a() {
        return this;
    }
}
