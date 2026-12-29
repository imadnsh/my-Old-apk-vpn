package p000;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;
import kotlin.jvm.functions.Function1;

/* renamed from: En1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C8897En1 extends AbstractC0465H1 implements Collection, InterfaceC14012yE0 {

    /* renamed from: a */
    public AbstractC0669K1 f3702a;

    /* renamed from: b */
    public Object[] f3703b;

    /* renamed from: c */
    public Object[] f3704c;

    /* renamed from: d */
    public int f3705d;

    /* renamed from: e */
    public C10381bz2 f3706e = new C10381bz2(28);

    /* renamed from: f */
    public Object[] f3707f;

    /* renamed from: g */
    public Object[] f3708g;

    /* renamed from: h */
    public int f3709h;

    public C8897En1(AbstractC0669K1 abstractC0669K1, Object[] objArr, Object[] objArr2, int i) {
        this.f3702a = abstractC0669K1;
        this.f3703b = objArr;
        this.f3704c = objArr2;
        this.f3705d = i;
        this.f3707f = objArr;
        this.f3708g = objArr2;
        this.f3709h = abstractC0669K1.size();
    }

    /* renamed from: f */
    public static void m1971f(Object[] objArr, int i, Iterator it) {
        while (i < 32 && it.hasNext()) {
            objArr[i] = it.next();
            i++;
        }
    }

    /* renamed from: B */
    public final void m1972B(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int i = this.f3709h;
        int i2 = i >> 5;
        int i3 = this.f3705d;
        if (i2 > (1 << i3)) {
            this.f3707f = m1973E(this.f3705d + 5, m1996u(objArr), objArr2);
            this.f3708g = objArr3;
            this.f3705d += 5;
            this.f3709h++;
            return;
        }
        if (objArr == null) {
            this.f3707f = objArr2;
            this.f3708g = objArr3;
            this.f3709h = i + 1;
        } else {
            this.f3707f = m1973E(i3, objArr, objArr2);
            this.f3708g = objArr3;
            this.f3709h++;
        }
    }

    /* renamed from: E */
    public final Object[] m1973E(int i, Object[] objArr, Object[] objArr2) {
        int m8399F = Y51.m8399F(mo1984a() - 1, i);
        Object[] m1993r = m1993r(objArr);
        if (i == 5) {
            m1993r[m8399F] = objArr2;
            return m1993r;
        }
        m1993r[m8399F] = m1973E(i - 5, (Object[]) m1993r[m8399F], objArr2);
        return m1993r;
    }

    /* renamed from: F */
    public final int m1974F(Function1 function1, Object[] objArr, int i, int i2, C0613JJ c0613jj, ArrayList arrayList, ArrayList arrayList2) {
        if (m1991o(objArr)) {
            arrayList.add(objArr);
        }
        Object obj = c0613jj.f7017a;
        AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr2 = (Object[]) obj;
        Object[] objArr3 = objArr2;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj2 = objArr[i3];
            if (!((Boolean) function1.invoke(obj2)).booleanValue()) {
                if (i2 == 32) {
                    objArr3 = !arrayList.isEmpty() ? (Object[]) arrayList.remove(arrayList.size() - 1) : m1995t();
                    i2 = 0;
                }
                objArr3[i2] = obj2;
                i2++;
            }
        }
        c0613jj.f7017a = objArr3;
        if (objArr2 != objArr3) {
            arrayList2.add(objArr2);
        }
        return i2;
    }

    /* renamed from: J */
    public final int m1975J(Function1 function1, Object[] objArr, int i, C0613JJ c0613jj) {
        Object[] objArr2 = objArr;
        int i2 = i;
        boolean z = false;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (((Boolean) function1.invoke(obj)).booleanValue()) {
                if (!z) {
                    objArr2 = m1993r(objArr);
                    z = true;
                    i2 = i3;
                }
            } else if (z) {
                objArr2[i2] = obj;
                i2++;
            }
        }
        c0613jj.f7017a = objArr2;
        return i2;
    }

    /* renamed from: K */
    public final int m1976K(Function1 function1, int i, C0613JJ c0613jj) {
        int m1975J = m1975J(function1, this.f3708g, i, c0613jj);
        if (m1975J == i) {
            return i;
        }
        Object obj = c0613jj.f7017a;
        AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr = (Object[]) obj;
        Arrays.fill(objArr, m1975J, i, (Object) null);
        this.f3708g = objArr;
        this.f3709h -= i - m1975J;
        return m1975J;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0046, code lost:
    
        if (r0 != r8) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0016, code lost:
    
        if (m1976K(r1, r8, r5) != r8) goto L6;
     */
    /* renamed from: L */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m1977L(kotlin.jvm.functions.Function1 r16) {
        /*
            Method dump skipped, instructions count: 221
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C8897En1.m1977L(kotlin.jvm.functions.Function1):boolean");
    }

    /* renamed from: N */
    public final Object[] m1978N(Object[] objArr, int i, int i2, C0613JJ c0613jj) {
        int m8399F = Y51.m8399F(i2, i);
        if (i == 0) {
            Object obj = objArr[m8399F];
            Object[] m1993r = m1993r(objArr);
            AbstractC7626li.m32291j0(objArr, m8399F, m1993r, m8399F + 1, 32);
            m1993r[31] = c0613jj.f7017a;
            c0613jj.f7017a = obj;
            return m1993r;
        }
        int m8399F2 = objArr[31] == null ? Y51.m8399F(m1980P() - 1, i) : 31;
        Object[] m1993r2 = m1993r(objArr);
        int i3 = i - 5;
        int i4 = m8399F + 1;
        if (i4 <= m8399F2) {
            while (true) {
                Object obj2 = m1993r2[m8399F2];
                AbstractC10379bz0.m10863o(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                m1993r2[m8399F2] = m1978N((Object[]) obj2, i3, 0, c0613jj);
                if (m8399F2 == i4) {
                    break;
                }
                m8399F2--;
            }
        }
        Object obj3 = m1993r2[m8399F];
        AbstractC10379bz0.m10863o(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        m1993r2[m8399F] = m1978N((Object[]) obj3, i3, i2, c0613jj);
        return m1993r2;
    }

    /* renamed from: O */
    public final Object m1979O(Object[] objArr, int i, int i2, int i3) {
        int i4 = this.f3709h - i;
        if (i4 == 1) {
            Object obj = this.f3708g[0];
            m1999x(objArr, i, i2);
            return obj;
        }
        Object[] objArr2 = this.f3708g;
        Object obj2 = objArr2[i3];
        Object[] m1993r = m1993r(objArr2);
        AbstractC7626li.m32291j0(objArr2, i3, m1993r, i3 + 1, i4);
        m1993r[i4 - 1] = null;
        this.f3707f = objArr;
        this.f3708g = m1993r;
        this.f3709h = (i + i4) - 1;
        this.f3705d = i2;
        return obj2;
    }

    /* renamed from: P */
    public final int m1980P() {
        int i = this.f3709h;
        if (i <= 32) {
            return 0;
        }
        return (i - 1) & (-32);
    }

    /* renamed from: R */
    public final Object[] m1981R(Object[] objArr, int i, int i2, Object obj, C0613JJ c0613jj) {
        int m8399F = Y51.m8399F(i2, i);
        Object[] m1993r = m1993r(objArr);
        if (i != 0) {
            Object obj2 = m1993r[m8399F];
            AbstractC10379bz0.m10863o(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            m1993r[m8399F] = m1981R((Object[]) obj2, i - 5, i2, obj, c0613jj);
            return m1993r;
        }
        if (m1993r != objArr) {
            ((AbstractList) this).modCount++;
        }
        c0613jj.f7017a = m1993r[m8399F];
        m1993r[m8399F] = obj;
        return m1993r;
    }

    /* renamed from: S */
    public final void m1982S(Collection collection, int i, Object[] objArr, int i2, Object[][] objArr2, int i3, Object[] objArr3) {
        Object[] m1995t;
        if (i3 < 1) {
            AbstractC9119Iq1.m3678a("requires at least one nullBuffer");
        }
        Object[] m1993r = m1993r(objArr);
        objArr2[0] = m1993r;
        int i4 = i & 31;
        int size = ((collection.size() + i) - 1) & 31;
        int i5 = (i2 - i4) + size;
        if (i5 < 32) {
            AbstractC7626li.m32291j0(m1993r, size + 1, objArr3, i4, i2);
        } else {
            int i6 = i5 - 31;
            if (i3 == 1) {
                m1995t = m1993r;
            } else {
                m1995t = m1995t();
                i3--;
                objArr2[i3] = m1995t;
            }
            int i7 = i2 - i6;
            AbstractC7626li.m32291j0(m1993r, 0, objArr3, i7, i2);
            AbstractC7626li.m32291j0(m1993r, size + 1, m1995t, i4, i7);
            objArr3 = m1995t;
        }
        Iterator it = collection.iterator();
        m1971f(m1993r, i4, it);
        for (int i8 = 1; i8 < i3; i8++) {
            Object[] m1995t2 = m1995t();
            m1971f(m1995t2, 0, it);
            objArr2[i8] = m1995t2;
        }
        m1971f(objArr3, 0, it);
    }

    /* renamed from: T */
    public final int m1983T() {
        int i = this.f3709h;
        return i <= 32 ? i : i - ((i - 1) & (-32));
    }

    @Override // p000.AbstractC0465H1
    /* renamed from: a */
    public final int mo1984a() {
        return this.f3709h;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        AbstractC13100sh0.m34372u(i, mo1984a());
        if (i == mo1984a()) {
            add(obj);
            return;
        }
        ((AbstractList) this).modCount++;
        int m1980P = m1980P();
        if (i >= m1980P) {
            m1990n(obj, this.f3707f, i - m1980P);
            return;
        }
        C0613JJ c0613jj = new C0613JJ(null);
        Object[] objArr = this.f3707f;
        AbstractC10379bz0.m10862n(objArr);
        m1990n(c0613jj.f7017a, m1989m(objArr, this.f3705d, i, obj, c0613jj), 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        Collection collection2;
        C8897En1 c8897En1;
        Object[] m1995t;
        AbstractC13100sh0.m34372u(i, this.f3709h);
        if (i == this.f3709h) {
            return addAll(collection);
        }
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int i2 = (i >> 5) << 5;
        int size = ((collection.size() + (this.f3709h - i2)) - 1) / 32;
        if (size == 0) {
            int i3 = i & 31;
            int size2 = ((collection.size() + i) - 1) & 31;
            Object[] objArr = this.f3708g;
            Object[] m1993r = m1993r(objArr);
            AbstractC7626li.m32291j0(objArr, size2 + 1, m1993r, i3, m1983T());
            m1971f(m1993r, i3, collection.iterator());
            this.f3708g = m1993r;
            this.f3709h = collection.size() + this.f3709h;
            return true;
        }
        Object[][] objArr2 = new Object[size][];
        int m1983T = m1983T();
        int size3 = collection.size() + this.f3709h;
        if (size3 > 32) {
            size3 -= (size3 - 1) & (-32);
        }
        if (i >= m1980P()) {
            m1995t = m1995t();
            collection2 = collection;
            m1982S(collection2, i, this.f3708g, m1983T, objArr2, size, m1995t);
            c8897En1 = this;
            objArr2 = objArr2;
        } else {
            collection2 = collection;
            c8897En1 = this;
            if (size3 > m1983T) {
                int i4 = size3 - m1983T;
                Object[] m1994s = m1994s(i4, c8897En1.f3708g);
                c8897En1.m1988l(collection2, i, i4, objArr2, size, m1994s);
                objArr2 = objArr2;
                m1995t = m1994s;
            } else {
                Object[] objArr3 = c8897En1.f3708g;
                m1995t = m1995t();
                int i5 = m1983T - size3;
                AbstractC7626li.m32291j0(objArr3, 0, m1995t, i5, m1983T);
                int i6 = 32 - i5;
                Object[] m1994s2 = m1994s(i6, c8897En1.f3708g);
                int i7 = size - 1;
                objArr2[i7] = m1994s2;
                c8897En1.m1988l(collection2, i, i6, objArr2, i7, m1994s2);
                collection2 = collection2;
            }
        }
        c8897En1.f3707f = m2001z(c8897En1.f3707f, i2, objArr2);
        c8897En1.f3708g = m1995t;
        c8897En1.f3709h = collection2.size() + c8897En1.f3709h;
        return true;
    }

    @Override // p000.AbstractC0465H1
    /* renamed from: b */
    public final Object mo1985b(int i) {
        AbstractC13100sh0.m34371t(i, mo1984a());
        ((AbstractList) this).modCount++;
        int m1980P = m1980P();
        if (i >= m1980P) {
            return m1979O(this.f3707f, m1980P, this.f3705d, i - m1980P);
        }
        C0613JJ c0613jj = new C0613JJ(this.f3708g[0]);
        Object[] objArr = this.f3707f;
        AbstractC10379bz0.m10862n(objArr);
        m1979O(m1978N(objArr, this.f3705d, i, c0613jj), m1980P, this.f3705d, 0);
        return c0613jj.f7017a;
    }

    /* renamed from: d */
    public final AbstractC0669K1 m1986d() {
        AbstractC0669K1 c8843Dn1;
        Object[] objArr = this.f3707f;
        if (objArr == this.f3703b && this.f3708g == this.f3704c) {
            c8843Dn1 = this.f3702a;
        } else {
            this.f3706e = new C10381bz2(28);
            this.f3703b = objArr;
            Object[] objArr2 = this.f3708g;
            this.f3704c = objArr2;
            if (objArr != null) {
                c8843Dn1 = new C8843Dn1(objArr, objArr2, this.f3709h, this.f3705d);
            } else if (objArr2.length == 0) {
                c8843Dn1 = C12091mW1.f52503b;
            } else {
                Object[] copyOf = Arrays.copyOf(objArr2, this.f3709h);
                AbstractC10379bz0.m10864p(copyOf, "copyOf(...)");
                c8843Dn1 = new C12091mW1(copyOf);
            }
        }
        this.f3702a = c8843Dn1;
        return c8843Dn1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        Object[] objArr;
        AbstractC13100sh0.m34371t(i, mo1984a());
        if (m1980P() <= i) {
            objArr = this.f3708g;
        } else {
            objArr = this.f3707f;
            AbstractC10379bz0.m10862n(objArr);
            for (int i2 = this.f3705d; i2 > 0; i2 -= 5) {
                Object obj = objArr[Y51.m8399F(i, i2)];
                AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArr = (Object[]) obj;
            }
        }
        return objArr[i & 31];
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    /* renamed from: j */
    public final int m1987j() {
        return ((AbstractList) this).modCount;
    }

    /* renamed from: l */
    public final void m1988l(Collection collection, int i, int i2, Object[][] objArr, int i3, Object[] objArr2) {
        if (this.f3707f == null) {
            throw new IllegalStateException("root is null");
        }
        int i4 = i >> 5;
        AbstractC7649m1 m1992q = m1992q(m1980P() >> 5);
        int i5 = i3;
        Object[] objArr3 = objArr2;
        while (m1992q.f52021a - 1 != i4) {
            Object[] objArr4 = (Object[]) m1992q.previous();
            AbstractC7626li.m32291j0(objArr4, 0, objArr3, 32 - i2, 32);
            objArr3 = m1994s(i2, objArr4);
            i5--;
            objArr[i5] = objArr3;
        }
        Object[] objArr5 = (Object[]) m1992q.previous();
        int m1980P = i3 - (((m1980P() >> 5) - 1) - i4);
        if (m1980P < i3) {
            objArr2 = objArr[m1980P];
            AbstractC10379bz0.m10862n(objArr2);
        }
        m1982S(collection, i, objArr5, 32, objArr, m1980P, objArr2);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        AbstractC13100sh0.m34372u(i, this.f3709h);
        return new C9005Gn1(this, i);
    }

    /* renamed from: m */
    public final Object[] m1989m(Object[] objArr, int i, int i2, Object obj, C0613JJ c0613jj) {
        Object obj2;
        int m8399F = Y51.m8399F(i2, i);
        if (i == 0) {
            c0613jj.f7017a = objArr[31];
            Object[] m1993r = m1993r(objArr);
            AbstractC7626li.m32291j0(objArr, m8399F + 1, m1993r, m8399F, 31);
            m1993r[m8399F] = obj;
            return m1993r;
        }
        Object[] m1993r2 = m1993r(objArr);
        int i3 = i - 5;
        Object obj3 = m1993r2[m8399F];
        AbstractC10379bz0.m10863o(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        m1993r2[m8399F] = m1989m((Object[]) obj3, i3, i2, obj, c0613jj);
        while (true) {
            m8399F++;
            if (m8399F >= 32 || (obj2 = m1993r2[m8399F]) == null) {
                break;
            }
            m1993r2[m8399F] = m1989m((Object[]) obj2, i3, 0, c0613jj.f7017a, c0613jj);
        }
        return m1993r2;
    }

    /* renamed from: n */
    public final void m1990n(Object obj, Object[] objArr, int i) {
        int m1983T = m1983T();
        Object[] m1993r = m1993r(this.f3708g);
        if (m1983T < 32) {
            AbstractC7626li.m32291j0(this.f3708g, i + 1, m1993r, i, m1983T);
            m1993r[i] = obj;
            this.f3707f = objArr;
            this.f3708g = m1993r;
            this.f3709h++;
            return;
        }
        Object[] objArr2 = this.f3708g;
        Object obj2 = objArr2[31];
        AbstractC7626li.m32291j0(objArr2, i + 1, m1993r, i, 31);
        m1993r[i] = obj;
        m1972B(objArr, m1993r, m1996u(obj2));
    }

    /* renamed from: o */
    public final boolean m1991o(Object[] objArr) {
        return objArr.length == 33 && objArr[32] == this.f3706e;
    }

    /* renamed from: q */
    public final AbstractC7649m1 m1992q(int i) {
        Object[] objArr = this.f3707f;
        if (objArr == null) {
            throw new IllegalStateException("Invalid root");
        }
        int m1980P = m1980P() >> 5;
        AbstractC13100sh0.m34372u(i, m1980P);
        int i2 = this.f3705d;
        return i2 == 0 ? new C1914ar(objArr, i) : new Ge2(objArr, i, m1980P, i2 / 5);
    }

    /* renamed from: r */
    public final Object[] m1993r(Object[] objArr) {
        if (objArr == null) {
            return m1995t();
        }
        if (m1991o(objArr)) {
            return objArr;
        }
        Object[] m1995t = m1995t();
        int length = objArr.length;
        if (length > 32) {
            length = 32;
        }
        AbstractC7626li.m32294m0(objArr, 0, m1995t, length, 6);
        return m1995t;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        return m1977L(new C0594J1(1, collection));
    }

    /* renamed from: s */
    public final Object[] m1994s(int i, Object[] objArr) {
        if (m1991o(objArr)) {
            AbstractC7626li.m32291j0(objArr, i, objArr, 0, 32 - i);
            return objArr;
        }
        Object[] m1995t = m1995t();
        AbstractC7626li.m32291j0(objArr, i, m1995t, 0, 32 - i);
        return m1995t;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        AbstractC13100sh0.m34371t(i, mo1984a());
        if (m1980P() > i) {
            C0613JJ c0613jj = new C0613JJ(null);
            Object[] objArr = this.f3707f;
            AbstractC10379bz0.m10862n(objArr);
            this.f3707f = m1981R(objArr, this.f3705d, i, obj, c0613jj);
            return c0613jj.f7017a;
        }
        Object[] m1993r = m1993r(this.f3708g);
        if (m1993r != this.f3708g) {
            ((AbstractList) this).modCount++;
        }
        int i2 = i & 31;
        Object obj2 = m1993r[i2];
        m1993r[i2] = obj;
        this.f3708g = m1993r;
        return obj2;
    }

    /* renamed from: t */
    public final Object[] m1995t() {
        Object[] objArr = new Object[33];
        objArr[32] = this.f3706e;
        return objArr;
    }

    /* renamed from: u */
    public final Object[] m1996u(Object obj) {
        Object[] objArr = new Object[33];
        objArr[0] = obj;
        objArr[32] = this.f3706e;
        return objArr;
    }

    /* renamed from: v */
    public final Object[] m1997v(Object[] objArr, int i, int i2) {
        if (i2 < 0) {
            AbstractC9119Iq1.m3678a("shift should be positive");
        }
        if (i2 == 0) {
            return objArr;
        }
        int m8399F = Y51.m8399F(i, i2);
        Object obj = objArr[m8399F];
        AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object m1997v = m1997v((Object[]) obj, i, i2 - 5);
        if (m8399F < 31) {
            int i3 = m8399F + 1;
            if (objArr[i3] != null) {
                if (m1991o(objArr)) {
                    Arrays.fill(objArr, i3, 32, (Object) null);
                }
                Object[] m1995t = m1995t();
                AbstractC7626li.m32291j0(objArr, 0, m1995t, 0, i3);
                objArr = m1995t;
            }
        }
        if (m1997v == objArr[m8399F]) {
            return objArr;
        }
        Object[] m1993r = m1993r(objArr);
        m1993r[m8399F] = m1997v;
        return m1993r;
    }

    /* renamed from: w */
    public final Object[] m1998w(Object[] objArr, int i, int i2, C0613JJ c0613jj) {
        Object[] m1998w;
        int m8399F = Y51.m8399F(i2 - 1, i);
        if (i == 5) {
            c0613jj.f7017a = objArr[m8399F];
            m1998w = null;
        } else {
            Object obj = objArr[m8399F];
            AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            m1998w = m1998w((Object[]) obj, i - 5, i2, c0613jj);
        }
        if (m1998w == null && m8399F == 0) {
            return null;
        }
        Object[] m1993r = m1993r(objArr);
        m1993r[m8399F] = m1998w;
        return m1993r;
    }

    /* renamed from: x */
    public final void m1999x(Object[] objArr, int i, int i2) {
        if (i2 == 0) {
            this.f3707f = null;
            if (objArr == null) {
                objArr = new Object[0];
            }
            this.f3708g = objArr;
            this.f3709h = i;
            this.f3705d = i2;
            return;
        }
        C0613JJ c0613jj = new C0613JJ(null);
        AbstractC10379bz0.m10862n(objArr);
        Object[] m1998w = m1998w(objArr, i2, i, c0613jj);
        AbstractC10379bz0.m10862n(m1998w);
        Object obj = c0613jj.f7017a;
        AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        this.f3708g = (Object[]) obj;
        this.f3709h = i;
        if (m1998w[1] == null) {
            this.f3707f = (Object[]) m1998w[0];
            this.f3705d = i2 - 5;
        } else {
            this.f3707f = m1998w;
            this.f3705d = i2;
        }
    }

    /* renamed from: y */
    public final Object[] m2000y(Object[] objArr, int i, int i2, Iterator it) {
        if (!it.hasNext()) {
            AbstractC9119Iq1.m3678a("invalid buffersIterator");
        }
        if (!(i2 >= 0)) {
            AbstractC9119Iq1.m3678a("negative shift");
        }
        if (i2 == 0) {
            return (Object[]) it.next();
        }
        Object[] m1993r = m1993r(objArr);
        int m8399F = Y51.m8399F(i, i2);
        int i3 = i2 - 5;
        m1993r[m8399F] = m2000y((Object[]) m1993r[m8399F], i, i3, it);
        while (true) {
            m8399F++;
            if (m8399F >= 32 || !it.hasNext()) {
                break;
            }
            m1993r[m8399F] = m2000y((Object[]) m1993r[m8399F], 0, i3, it);
        }
        return m1993r;
    }

    /* renamed from: z */
    public final Object[] m2001z(Object[] objArr, int i, Object[][] objArr2) {
        C6732i1 m33297y = AbstractC12586pY0.m33297y(objArr2);
        int i2 = i >> 5;
        int i3 = this.f3705d;
        Object[] m2000y = i2 < (1 << i3) ? m2000y(objArr, i, i3, m33297y) : m1993r(objArr);
        while (m33297y.hasNext()) {
            this.f3705d += 5;
            m2000y = m1996u(m2000y);
            int i4 = this.f3705d;
            m2000y(m2000y, 1 << i4, i4, m33297y);
        }
        return m2000y;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        ((AbstractList) this).modCount++;
        int m1983T = m1983T();
        if (m1983T < 32) {
            Object[] m1993r = m1993r(this.f3708g);
            m1993r[m1983T] = obj;
            this.f3708g = m1993r;
            this.f3709h = mo1984a() + 1;
        } else {
            m1972B(this.f3707f, this.f3708g, m1996u(obj));
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int m1983T = m1983T();
        Iterator it = collection.iterator();
        if (32 - m1983T >= collection.size()) {
            Object[] m1993r = m1993r(this.f3708g);
            m1971f(m1993r, m1983T, it);
            this.f3708g = m1993r;
            this.f3709h = collection.size() + this.f3709h;
            return true;
        }
        int size = ((collection.size() + m1983T) - 1) / 32;
        Object[][] objArr = new Object[size][];
        Object[] m1993r2 = m1993r(this.f3708g);
        m1971f(m1993r2, m1983T, it);
        objArr[0] = m1993r2;
        for (int i = 1; i < size; i++) {
            Object[] m1995t = m1995t();
            m1971f(m1995t, 0, it);
            objArr[i] = m1995t;
        }
        this.f3707f = m2001z(this.f3707f, m1980P(), objArr);
        Object[] m1995t2 = m1995t();
        m1971f(m1995t2, 0, it);
        this.f3708g = m1995t2;
        this.f3709h = collection.size() + this.f3709h;
        return true;
    }
}
