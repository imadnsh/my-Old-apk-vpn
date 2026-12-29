package p000;

import java.util.Arrays;
import kotlin.NoWhenBranchMatchedException;

/* renamed from: pT1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C12577pT1 extends AbstractC1926b2 implements S31, InterfaceC13999y90, InterfaceC12276nf0 {

    /* renamed from: e */
    public final int f54833e;

    /* renamed from: f */
    public final int f54834f;

    /* renamed from: g */
    public final EnumC6392cr f54835g;

    /* renamed from: h */
    public Object[] f54836h;

    /* renamed from: i */
    public long f54837i;

    /* renamed from: j */
    public long f54838j;

    /* renamed from: k */
    public int f54839k;

    /* renamed from: l */
    public int f54840l;

    public C12577pT1(int i, int i2, EnumC6392cr enumC6392cr) {
        this.f54833e = i;
        this.f54834f = i2;
        this.f54835g = enumC6392cr;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|(3:(6:(1:(1:11)(2:47|48))(1:49)|12|13|14|15|(3:16|(3:38|39|(3:41|42|43)(1:44))(4:18|(1:23)|32|(2:34|35)(1:36))|37))(4:50|51|52|53)|29|30)(5:59|60|61|(2:63|(1:65))|67)|54|55|15|(3:16|(0)(0)|37)))|70|6|(0)(0)|54|55|15|(3:16|(0)(0)|37)) */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00ba, code lost:
    
        throw r2.mo8855g();
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00a9, code lost:
    
        r10 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00aa, code lost:
    
        r5 = r8;
        r8 = r10;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00ad A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0098 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void m33234k(p000.C12577pT1 r8, p000.A90 r9, p000.InterfaceC8489yF r10) {
        /*
            Method dump skipped, instructions count: 208
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C12577pT1.m33234k(pT1, A90, yF):void");
    }

    @Override // p000.InterfaceC12276nf0
    /* renamed from: a */
    public final InterfaceC13999y90 mo29679a(InterfaceC0481HG interfaceC0481HG, int i, EnumC6392cr enumC6392cr) {
        return U51.m7260s(this, interfaceC0481HG, i, enumC6392cr);
    }

    @Override // p000.S31
    /* renamed from: b */
    public final boolean mo6630b(Object obj) {
        int i;
        boolean z;
        InterfaceC8489yF[] interfaceC8489yFArr = AbstractC1676ZI.f19136a;
        synchronized (this) {
            if (m33242q(obj)) {
                interfaceC8489yFArr = m33239n(interfaceC8489yFArr);
                z = true;
            } else {
                z = false;
            }
        }
        for (InterfaceC8489yF interfaceC8489yF : interfaceC8489yFArr) {
            if (interfaceC8489yF != null) {
                interfaceC8489yF.resumeWith(Ti2.f14964a);
            }
        }
        return z;
    }

    @Override // p000.S31
    /* renamed from: c */
    public final void mo6631c() {
        synchronized (this) {
            try {
                try {
                    m33245t(m33240o() + this.f54839k, this.f54838j, m33240o() + this.f54839k, m33240o() + this.f54839k + this.f54840l);
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    @Override // p000.InterfaceC13999y90
    public final Object collect(A90 a90, InterfaceC8489yF interfaceC8489yF) {
        m33234k(this, a90, interfaceC8489yF);
        return EnumC1281TG.f14601a;
    }

    @Override // p000.AbstractC1926b2
    /* renamed from: e */
    public final AbstractC1990c2 mo10533e() {
        C12740qT1 c12740qT1 = new C12740qT1();
        c12740qT1.f55612a = -1L;
        return c12740qT1;
    }

    @Override // p000.S31, p000.A90
    public final Object emit(Object obj, InterfaceC8489yF interfaceC8489yF) {
        Throwable th;
        InterfaceC8489yF[] m33239n;
        C12248nT1 c12248nT1;
        if (mo6630b(obj)) {
            return Ti2.f14964a;
        }
        C7770nu c7770nu = new C7770nu(1, AbstractC10369bv2.m10803y(interfaceC8489yF));
        c7770nu.m32863t();
        InterfaceC8489yF[] interfaceC8489yFArr = AbstractC1676ZI.f19136a;
        synchronized (this) {
            try {
                if (m33242q(obj)) {
                    try {
                        c7770nu.resumeWith(Ti2.f14964a);
                        m33239n = m33239n(interfaceC8489yFArr);
                        c12248nT1 = null;
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                } else {
                    try {
                        C12248nT1 c12248nT12 = new C12248nT1(this, m33240o() + this.f54839k + this.f54840l, obj, c7770nu);
                        m33238m(c12248nT12);
                        this.f54840l++;
                        if (this.f54834f == 0) {
                            interfaceC8489yFArr = m33239n(interfaceC8489yFArr);
                        }
                        m33239n = interfaceC8489yFArr;
                        c12248nT1 = c12248nT12;
                    } catch (Throwable th3) {
                        th = th3;
                        th = th;
                        throw th;
                    }
                }
                if (c12248nT1 != null) {
                    c7770nu.m32866w(new C6461du(c12248nT1, 2));
                }
                for (InterfaceC8489yF interfaceC8489yF2 : m33239n) {
                    if (interfaceC8489yF2 != null) {
                        interfaceC8489yF2.resumeWith(Ti2.f14964a);
                    }
                }
                Object m32862s = c7770nu.m32862s();
                EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
                if (m32862s != enumC1281TG) {
                    m32862s = Ti2.f14964a;
                }
                return m32862s == enumC1281TG ? m32862s : Ti2.f14964a;
            } catch (Throwable th4) {
                th = th4;
            }
        }
    }

    @Override // p000.AbstractC1926b2
    /* renamed from: f */
    public final AbstractC1990c2[] mo10534f() {
        return new C12740qT1[2];
    }

    /* renamed from: i */
    public final Object m33235i(C12740qT1 c12740qT1, C12413oT1 c12413oT1) {
        C7770nu c7770nu = new C7770nu(1, AbstractC10369bv2.m10803y(c12413oT1));
        c7770nu.m32863t();
        synchronized (this) {
            try {
                if (m33243r(c12740qT1) < 0) {
                    c12740qT1.f55613b = c7770nu;
                } else {
                    c7770nu.resumeWith(Ti2.f14964a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Object m32862s = c7770nu.m32862s();
        return m32862s == EnumC1281TG.f14601a ? m32862s : Ti2.f14964a;
    }

    /* renamed from: j */
    public final void m33236j() {
        if (this.f54834f != 0 || this.f54840l > 1) {
            Object[] objArr = this.f54836h;
            AbstractC10379bz0.m10862n(objArr);
            while (this.f54840l > 0) {
                long m33240o = m33240o();
                int i = this.f54839k;
                int i2 = this.f54840l;
                if (objArr[((int) ((m33240o + (i + i2)) - 1)) & (objArr.length - 1)] != U51.f15183e) {
                    return;
                }
                this.f54840l = i2 - 1;
                U51.m7251j(objArr, m33240o() + this.f54839k + this.f54840l, null);
            }
        }
    }

    /* renamed from: l */
    public final void m33237l() {
        AbstractC1990c2[] abstractC1990c2Arr;
        Object[] objArr = this.f54836h;
        AbstractC10379bz0.m10862n(objArr);
        U51.m7251j(objArr, m33240o(), null);
        this.f54839k--;
        long m33240o = m33240o() + 1;
        if (this.f54837i < m33240o) {
            this.f54837i = m33240o;
        }
        if (this.f54838j < m33240o) {
            if (this.f21628b != 0 && (abstractC1990c2Arr = this.f21627a) != null) {
                for (AbstractC1990c2 abstractC1990c2 : abstractC1990c2Arr) {
                    if (abstractC1990c2 != null) {
                        C12740qT1 c12740qT1 = (C12740qT1) abstractC1990c2;
                        long j = c12740qT1.f55612a;
                        if (j >= 0 && j < m33240o) {
                            c12740qT1.f55612a = m33240o;
                        }
                    }
                }
            }
            this.f54838j = m33240o;
        }
    }

    /* renamed from: m */
    public final void m33238m(Object obj) {
        int i = this.f54839k + this.f54840l;
        Object[] objArr = this.f54836h;
        if (objArr == null) {
            objArr = m33241p(null, 0, 2);
        } else if (i >= objArr.length) {
            objArr = m33241p(objArr, i, objArr.length * 2);
        }
        U51.m7251j(objArr, m33240o() + i, obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v6, types: [java.lang.Object, java.lang.Object[]] */
    /* renamed from: n */
    public final InterfaceC8489yF[] m33239n(InterfaceC8489yF[] interfaceC8489yFArr) {
        AbstractC1990c2[] abstractC1990c2Arr;
        C12740qT1 c12740qT1;
        C7770nu c7770nu;
        int length = interfaceC8489yFArr.length;
        if (this.f21628b != 0 && (abstractC1990c2Arr = this.f21627a) != null) {
            int length2 = abstractC1990c2Arr.length;
            int i = 0;
            interfaceC8489yFArr = interfaceC8489yFArr;
            while (i < length2) {
                AbstractC1990c2 abstractC1990c2 = abstractC1990c2Arr[i];
                if (abstractC1990c2 != null && (c7770nu = (c12740qT1 = (C12740qT1) abstractC1990c2).f55613b) != null && m33243r(c12740qT1) >= 0) {
                    int length3 = interfaceC8489yFArr.length;
                    interfaceC8489yFArr = interfaceC8489yFArr;
                    if (length >= length3) {
                        ?? copyOf = Arrays.copyOf(interfaceC8489yFArr, Math.max(2, interfaceC8489yFArr.length * 2));
                        AbstractC10379bz0.m10864p(copyOf, "copyOf(...)");
                        interfaceC8489yFArr = copyOf;
                    }
                    interfaceC8489yFArr[length] = c7770nu;
                    c12740qT1.f55613b = null;
                    length++;
                }
                i++;
                interfaceC8489yFArr = interfaceC8489yFArr;
            }
        }
        return interfaceC8489yFArr;
    }

    /* renamed from: o */
    public final long m33240o() {
        return Math.min(this.f54838j, this.f54837i);
    }

    /* renamed from: p */
    public final Object[] m33241p(Object[] objArr, int i, int i2) {
        if (i2 <= 0) {
            throw new IllegalStateException("Buffer size overflow");
        }
        Object[] objArr2 = new Object[i2];
        this.f54836h = objArr2;
        if (objArr != null) {
            long m33240o = m33240o();
            for (int i3 = 0; i3 < i; i3++) {
                long j = i3 + m33240o;
                U51.m7251j(objArr2, j, objArr[((int) j) & (objArr.length - 1)]);
            }
        }
        return objArr2;
    }

    /* renamed from: q */
    public final boolean m33242q(Object obj) {
        int i = this.f21628b;
        int i2 = this.f54833e;
        if (i != 0) {
            int i3 = this.f54839k;
            int i4 = this.f54834f;
            if (i3 >= i4 && this.f54838j <= this.f54837i) {
                int ordinal = this.f54835g.ordinal();
                if (ordinal == 0) {
                    return false;
                }
                if (ordinal != 1) {
                    if (ordinal != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
            }
            m33238m(obj);
            int i5 = this.f54839k + 1;
            this.f54839k = i5;
            if (i5 > i4) {
                m33237l();
            }
            long m33240o = m33240o() + this.f54839k;
            long j = this.f54837i;
            if (((int) (m33240o - j)) > i2) {
                m33245t(1 + j, this.f54838j, m33240o() + this.f54839k, m33240o() + this.f54839k + this.f54840l);
            }
        } else if (i2 != 0) {
            m33238m(obj);
            int i6 = this.f54839k + 1;
            this.f54839k = i6;
            if (i6 > i2) {
                m33237l();
            }
            this.f54838j = m33240o() + this.f54839k;
            return true;
        }
        return true;
    }

    /* renamed from: r */
    public final long m33243r(C12740qT1 c12740qT1) {
        long j = c12740qT1.f55612a;
        if (j < m33240o() + this.f54839k) {
            return j;
        }
        if (this.f54834f <= 0 && j <= m33240o() && this.f54840l != 0) {
            return j;
        }
        return -1L;
    }

    /* renamed from: s */
    public final Object m33244s(C12740qT1 c12740qT1) {
        Object obj;
        InterfaceC8489yF[] interfaceC8489yFArr = AbstractC1676ZI.f19136a;
        synchronized (this) {
            try {
                long m33243r = m33243r(c12740qT1);
                if (m33243r < 0) {
                    obj = U51.f15183e;
                } else {
                    long j = c12740qT1.f55612a;
                    Object[] objArr = this.f54836h;
                    AbstractC10379bz0.m10862n(objArr);
                    Object obj2 = objArr[((int) m33243r) & (objArr.length - 1)];
                    if (obj2 instanceof C12248nT1) {
                        obj2 = ((C12248nT1) obj2).f53224c;
                    }
                    c12740qT1.f55612a = m33243r + 1;
                    Object obj3 = obj2;
                    interfaceC8489yFArr = m33246u(j);
                    obj = obj3;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        for (InterfaceC8489yF interfaceC8489yF : interfaceC8489yFArr) {
            if (interfaceC8489yF != null) {
                interfaceC8489yF.resumeWith(Ti2.f14964a);
            }
        }
        return obj;
    }

    /* renamed from: t */
    public final void m33245t(long j, long j2, long j3, long j4) {
        long min = Math.min(j2, j);
        for (long m33240o = m33240o(); m33240o < min; m33240o++) {
            Object[] objArr = this.f54836h;
            AbstractC10379bz0.m10862n(objArr);
            U51.m7251j(objArr, m33240o, null);
        }
        this.f54837i = j;
        this.f54838j = j2;
        this.f54839k = (int) (j3 - min);
        this.f54840l = (int) (j4 - j3);
    }

    /* renamed from: u */
    public final InterfaceC8489yF[] m33246u(long j) {
        long j2;
        long j3;
        long j4;
        InterfaceC8489yF[] interfaceC8489yFArr;
        InterfaceC8489yF[] interfaceC8489yFArr2;
        AbstractC1990c2[] abstractC1990c2Arr;
        C7894pV c7894pV = U51.f15183e;
        InterfaceC8489yF[] interfaceC8489yFArr3 = AbstractC1676ZI.f19136a;
        if (j <= this.f54838j) {
            long m33240o = m33240o();
            long j5 = this.f54839k + m33240o;
            int i = this.f54834f;
            if (i == 0 && this.f54840l > 0) {
                j5++;
            }
            int i2 = 0;
            if (this.f21628b != 0 && (abstractC1990c2Arr = this.f21627a) != null) {
                for (AbstractC1990c2 abstractC1990c2 : abstractC1990c2Arr) {
                    if (abstractC1990c2 != null) {
                        long j6 = ((C12740qT1) abstractC1990c2).f55612a;
                        if (j6 >= 0 && j6 < j5) {
                            j5 = j6;
                        }
                    }
                }
            }
            if (j5 > this.f54838j) {
                long m33240o2 = m33240o() + this.f54839k;
                int min = this.f21628b > 0 ? Math.min(this.f54840l, i - ((int) (m33240o2 - j5))) : this.f54840l;
                long j7 = this.f54840l + m33240o2;
                if (min > 0) {
                    j4 = 1;
                    Object[] objArr = this.f54836h;
                    AbstractC10379bz0.m10862n(objArr);
                    j2 = m33240o;
                    InterfaceC8489yF[] interfaceC8489yFArr4 = new InterfaceC8489yF[min];
                    long j8 = m33240o2;
                    while (true) {
                        if (m33240o2 >= j7) {
                            interfaceC8489yFArr2 = interfaceC8489yFArr4;
                            j3 = j5;
                            break;
                        }
                        interfaceC8489yFArr2 = interfaceC8489yFArr4;
                        Object obj = objArr[(objArr.length - 1) & ((int) m33240o2)];
                        if (obj != c7894pV) {
                            AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type kotlinx.coroutines.flow.SharedFlowImpl.Emitter");
                            C12248nT1 c12248nT1 = (C12248nT1) obj;
                            int i3 = i2 + 1;
                            j3 = j5;
                            interfaceC8489yFArr2[i2] = c12248nT1.f53225d;
                            U51.m7251j(objArr, m33240o2, c7894pV);
                            U51.m7251j(objArr, j8, c12248nT1.f53224c);
                            j8++;
                            if (i3 >= min) {
                                break;
                            }
                            i2 = i3;
                        } else {
                            j3 = j5;
                        }
                        m33240o2++;
                        interfaceC8489yFArr4 = interfaceC8489yFArr2;
                        j5 = j3;
                    }
                    m33240o2 = j8;
                    interfaceC8489yFArr = interfaceC8489yFArr2;
                } else {
                    j2 = m33240o;
                    j3 = j5;
                    j4 = 1;
                    interfaceC8489yFArr = interfaceC8489yFArr3;
                }
                int i4 = (int) (m33240o2 - j2);
                long j9 = this.f21628b == 0 ? m33240o2 : j3;
                long max = Math.max(this.f54837i, m33240o2 - Math.min(this.f54833e, i4));
                if (i == 0 && max < j7) {
                    Object[] objArr2 = this.f54836h;
                    AbstractC10379bz0.m10862n(objArr2);
                    if (AbstractC10379bz0.m10859k(objArr2[((int) max) & (objArr2.length - 1)], c7894pV)) {
                        m33240o2 += j4;
                        max += j4;
                    }
                }
                m33245t(max, j9, m33240o2, j7);
                m33236j();
                return interfaceC8489yFArr.length == 0 ? interfaceC8489yFArr : m33239n(interfaceC8489yFArr);
            }
        }
        return interfaceC8489yFArr3;
    }
}
