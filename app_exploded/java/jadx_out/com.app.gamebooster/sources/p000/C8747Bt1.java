package p000;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* renamed from: Bt1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C8747Bt1 extends Ql2 implements InterfaceC14276zt1 {

    /* renamed from: A */
    public C13990y60 f1368A;

    /* renamed from: g */
    public final boolean f1369g;

    /* renamed from: h */
    public C13387uR0 f1370h;

    /* renamed from: i */
    public InterfaceC13254te0 f1371i;

    /* renamed from: j */
    public final N01 f1372j;

    /* renamed from: k */
    public C0621JR f1373k;

    /* renamed from: l */
    public Collection f1374l;

    /* renamed from: m */
    public final InterfaceC14276zt1 f1375m;

    /* renamed from: n */
    public final int f1376n;

    /* renamed from: o */
    public final boolean f1377o;

    /* renamed from: p */
    public final boolean f1378p;

    /* renamed from: q */
    public final boolean f1379q;

    /* renamed from: r */
    public final boolean f1380r;

    /* renamed from: s */
    public final boolean f1381s;

    /* renamed from: t */
    public List f1382t;

    /* renamed from: u */
    public C11251hK0 f1383u;

    /* renamed from: v */
    public C11251hK0 f1384v;

    /* renamed from: w */
    public ArrayList f1385w;

    /* renamed from: x */
    public C8801Ct1 f1386x;

    /* renamed from: y */
    public C9125It1 f1387y;

    /* renamed from: z */
    public C13990y60 f1388z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8747Bt1(InterfaceC7602lM interfaceC7602lM, InterfaceC14276zt1 interfaceC14276zt1, InterfaceC1368Ud interfaceC1368Ud, N01 n01, C0621JR c0621jr, boolean z, C12352o41 c12352o41, int i, IX1 ix1, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        super(interfaceC7602lM, interfaceC1368Ud, c12352o41, null, ix1);
        if (interfaceC7602lM == null) {
            m894t0(0);
            throw null;
        }
        if (interfaceC1368Ud == null) {
            m894t0(1);
            throw null;
        }
        if (n01 == null) {
            m894t0(2);
            throw null;
        }
        if (c0621jr == null) {
            m894t0(3);
            throw null;
        }
        if (c12352o41 == null) {
            m894t0(4);
            throw null;
        }
        if (i == 0) {
            m894t0(5);
            throw null;
        }
        if (ix1 == null) {
            m894t0(6);
            throw null;
        }
        this.f1369g = z;
        this.f1374l = null;
        this.f1382t = Collections.EMPTY_LIST;
        this.f1372j = n01;
        this.f1373k = c0621jr;
        this.f1375m = interfaceC14276zt1 == null ? this : interfaceC14276zt1;
        this.f1376n = i;
        this.f1377o = z2;
        this.f1378p = z3;
        this.f1379q = z4;
        this.f1380r = z5;
        this.f1381s = z6;
    }

    /* renamed from: I0 */
    public static C8747Bt1 m892I0(InterfaceC7602lM interfaceC7602lM, N01 n01, C0621JR c0621jr, boolean z, C12352o41 c12352o41, int i, IX1 ix1) {
        C1305Td c1305Td = W81.f16751c;
        if (interfaceC7602lM == null) {
            m894t0(7);
            throw null;
        }
        if (c0621jr == null) {
            m894t0(10);
            throw null;
        }
        if (c12352o41 == null) {
            m894t0(11);
            throw null;
        }
        if (i == 0) {
            m894t0(12);
            throw null;
        }
        if (ix1 != null) {
            return new C8747Bt1(interfaceC7602lM, null, c1305Td, n01, c0621jr, z, c12352o41, i, ix1, false, false, false, false, false);
        }
        m894t0(13);
        throw null;
    }

    /* renamed from: K0 */
    public static InterfaceC9850We0 m893K0(Qg2 qg2, InterfaceC13300tt1 interfaceC13300tt1) {
        if (interfaceC13300tt1 == null) {
            m894t0(31);
            throw null;
        }
        InterfaceC9850We0 interfaceC9850We0 = ((AbstractC13463ut1) interfaceC13300tt1).f58703m;
        if (interfaceC9850We0 != null) {
            return interfaceC9850We0.mo910c(qg2);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x011e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0099  */
    /* renamed from: t0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ void m894t0(int r11) {
        /*
            Method dump skipped, instructions count: 538
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C8747Bt1.m894t0(int):void");
    }

    @Override // p000.Ql2, p000.InterfaceC7564kt
    /* renamed from: E */
    public final C11251hK0 mo896E() {
        return this.f1383u;
    }

    @Override // p000.Pl2
    /* renamed from: H */
    public final boolean mo897H() {
        return this.f1369g;
    }

    @Override // p000.InterfaceC7703mt
    /* renamed from: H0, reason: merged with bridge method [inline-methods] */
    public final C8747Bt1 mo895C(InterfaceC7602lM interfaceC7602lM, N01 n01, C0621JR c0621jr) {
        C8693At1 c8693At1 = new C8693At1(this);
        if (interfaceC7602lM == null) {
            C8693At1.m351a(0);
            throw null;
        }
        c8693At1.f626a = interfaceC7602lM;
        c8693At1.f629d = null;
        c8693At1.f627b = n01;
        if (c0621jr == null) {
            C8693At1.m351a(8);
            throw null;
        }
        c8693At1.f628c = c0621jr;
        c8693At1.f630e = 2;
        c8693At1.f632g = false;
        C8747Bt1 m352b = c8693At1.m352b();
        if (m352b != null) {
            return m352b;
        }
        m894t0(42);
        throw null;
    }

    @Override // p000.Ql2, p000.InterfaceC7564kt
    /* renamed from: I */
    public final C11251hK0 mo899I() {
        return this.f1384v;
    }

    @Override // p000.InterfaceC14276zt1
    /* renamed from: J */
    public final C13990y60 mo900J() {
        return this.f1368A;
    }

    /* renamed from: J0 */
    public C8747Bt1 mo901J0(InterfaceC7602lM interfaceC7602lM, N01 n01, C0621JR c0621jr, InterfaceC14276zt1 interfaceC14276zt1, int i, C12352o41 c12352o41) {
        if (interfaceC7602lM == null) {
            m894t0(32);
            throw null;
        }
        if (n01 == null) {
            m894t0(33);
            throw null;
        }
        if (c0621jr == null) {
            m894t0(34);
            throw null;
        }
        if (i == 0) {
            m894t0(35);
            throw null;
        }
        if (c12352o41 == null) {
            m894t0(36);
            throw null;
        }
        return new C8747Bt1(interfaceC7602lM, interfaceC14276zt1, getAnnotations(), n01, c0621jr, this.f1369g, c12352o41, i, IX1.f6443j9, this.f1377o, isConst(), this.f1379q, isExternal(), this.f1381s);
    }

    /* renamed from: L0 */
    public final void m902L0(C8801Ct1 c8801Ct1, C9125It1 c9125It1, C13990y60 c13990y60, C13990y60 c13990y602) {
        this.f1386x = c8801Ct1;
        this.f1387y = c9125It1;
        this.f1388z = c13990y60;
        this.f1368A = c13990y602;
    }

    /* renamed from: M0 */
    public final void m903M0(C13387uR0 c13387uR0, InterfaceC13254te0 interfaceC13254te0) {
        if (interfaceC13254te0 == null) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "compileTimeInitializerFactory", "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorWithInitializerImpl", "setCompileTimeInitializer"));
        }
        this.f1371i = interfaceC13254te0;
        if (c13387uR0 == null) {
            c13387uR0 = (C13387uR0) interfaceC13254te0.invoke();
        }
        this.f1370h = c13387uR0;
    }

    /* renamed from: N0 */
    public void mo904N0(AbstractC13206tI0 abstractC13206tI0) {
    }

    /* renamed from: O0 */
    public final void m905O0(AbstractC13206tI0 abstractC13206tI0, List list, C11251hK0 c11251hK0, C11251hK0 c11251hK02, List list2) {
        if (abstractC13206tI0 == null) {
            m894t0(17);
            throw null;
        }
        if (list == null) {
            m894t0(18);
            throw null;
        }
        if (list2 == null) {
            m894t0(19);
            throw null;
        }
        this.f12659f = abstractC13206tI0;
        this.f1385w = new ArrayList(list);
        this.f1384v = c11251hK02;
        this.f1383u = c11251hK0;
        this.f1382t = list2;
    }

    @Override // p000.QY0
    /* renamed from: P */
    public final boolean mo906P() {
        return false;
    }

    @Override // p000.QY0
    /* renamed from: Z */
    public final boolean mo907Z() {
        return this.f1379q;
    }

    @Override // p000.InterfaceC7703mt
    /* renamed from: b */
    public final int mo908b() {
        int i = this.f1376n;
        if (i != 0) {
            return i;
        }
        m894t0(39);
        throw null;
    }

    @Override // p000.Pl2
    /* renamed from: b0 */
    public final AbstractC0682KD mo909b0() {
        C13387uR0 c13387uR0 = this.f1370h;
        if (c13387uR0 != null) {
            return (AbstractC0682KD) c13387uR0.invoke();
        }
        return null;
    }

    @Override // p000.InterfaceC7602lM
    /* renamed from: c0 */
    public final Object mo520c0(InterfaceC7884pM interfaceC7884pM, Object obj) {
        return interfaceC7884pM.mo5888J(this, obj);
    }

    @Override // p000.InterfaceC14276zt1
    /* renamed from: e0 */
    public final C13990y60 mo911e0() {
        return this.f1388z;
    }

    @Override // p000.InterfaceC7564kt
    /* renamed from: f0 */
    public final List mo912f0() {
        List list = this.f1382t;
        if (list != null) {
            return list;
        }
        m894t0(22);
        throw null;
    }

    @Override // p000.InterfaceC7564kt, p000.InterfaceC7703mt
    /* renamed from: g */
    public final Collection mo913g() {
        Collection collection = this.f1374l;
        if (collection == null) {
            collection = Collections.EMPTY_LIST;
        }
        if (collection != null) {
            return collection;
        }
        m894t0(41);
        throw null;
    }

    @Override // p000.Pl2
    /* renamed from: g0 */
    public final boolean mo914g0() {
        return this.f1377o;
    }

    @Override // p000.InterfaceC14276zt1
    public final C8801Ct1 getGetter() {
        return this.f1386x;
    }

    @Override // p000.Ql2, p000.InterfaceC7564kt
    public final AbstractC13206tI0 getReturnType() {
        AbstractC13206tI0 type = getType();
        if (type != null) {
            return type;
        }
        m894t0(23);
        throw null;
    }

    @Override // p000.InterfaceC14276zt1
    public final C9125It1 getSetter() {
        return this.f1387y;
    }

    @Override // p000.Ql2, p000.InterfaceC7564kt
    public final List getTypeParameters() {
        ArrayList arrayList = this.f1385w;
        if (arrayList != null) {
            return arrayList;
        }
        throw new IllegalStateException("typeParameters == null for " + this);
    }

    @Override // p000.InterfaceC7953qM, p000.QY0
    public final C0621JR getVisibility() {
        C0621JR c0621jr = this.f1373k;
        if (c0621jr != null) {
            return c0621jr;
        }
        m894t0(25);
        throw null;
    }

    @Override // p000.Pl2
    public boolean isConst() {
        return this.f1378p;
    }

    @Override // p000.QY0
    public boolean isExternal() {
        return this.f1380r;
    }

    @Override // p000.InterfaceC7703mt
    /* renamed from: j0 */
    public final void mo915j0(Collection collection) {
        if (collection != null) {
            this.f1374l = collection;
        } else {
            m894t0(40);
            throw null;
        }
    }

    @Override // p000.QY0
    /* renamed from: k */
    public final N01 mo916k() {
        N01 n01 = this.f1372j;
        if (n01 != null) {
            return n01;
        }
        m894t0(24);
        throw null;
    }

    @Override // p000.InterfaceC14276zt1
    /* renamed from: m */
    public final ArrayList mo917m() {
        ArrayList arrayList = new ArrayList(2);
        C8801Ct1 c8801Ct1 = this.f1386x;
        if (c8801Ct1 != null) {
            arrayList.add(c8801Ct1);
        }
        C9125It1 c9125It1 = this.f1387y;
        if (c9125It1 != null) {
            arrayList.add(c9125It1);
        }
        return arrayList;
    }

    @Override // p000.InterfaceC7564kt
    /* renamed from: n */
    public Object mo918n(C1752aS c1752aS) {
        return null;
    }

    @Override // p000.InterfaceC14276zt1
    /* renamed from: t */
    public final boolean mo919t() {
        return this.f1381s;
    }

    @Override // p000.M22
    /* renamed from: c */
    public final InterfaceC14276zt1 mo910c(Qg2 qg2) {
        if (qg2 == null) {
            m894t0(27);
            throw null;
        }
        if (qg2.f12594a.mo2027e()) {
            return this;
        }
        C8693At1 c8693At1 = new C8693At1(this);
        Og2 m6078f = qg2.m6078f();
        if (m6078f == null) {
            C8693At1.m351a(15);
            throw null;
        }
        c8693At1.f631f = m6078f;
        c8693At1.f629d = mo191a();
        return c8693At1.m352b();
    }

    @Override // p000.AbstractC7800oM, p000.AbstractC7670mM, p000.InterfaceC7602lM, p000.InterfaceC9850We0, p000.InterfaceC7703mt, p000.InterfaceC7564kt
    /* renamed from: a */
    public final InterfaceC14276zt1 mo191a() {
        InterfaceC14276zt1 interfaceC14276zt1 = this.f1375m;
        InterfaceC14276zt1 mo191a = interfaceC14276zt1 == this ? this : interfaceC14276zt1.mo191a();
        if (mo191a != null) {
            return mo191a;
        }
        m894t0(38);
        throw null;
    }
}
