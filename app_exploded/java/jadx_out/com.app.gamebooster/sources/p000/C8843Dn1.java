package p000;

import java.util.Arrays;
import java.util.ListIterator;

/* renamed from: Dn1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C8843Dn1 extends AbstractC0669K1 {

    /* renamed from: a */
    public final Object[] f2906a;

    /* renamed from: b */
    public final Object[] f2907b;

    /* renamed from: c */
    public final int f2908c;

    /* renamed from: d */
    public final int f2909d;

    public C8843Dn1(Object[] objArr, Object[] objArr2, int i, int i2) {
        this.f2906a = objArr;
        this.f2907b = objArr2;
        this.f2908c = i;
        this.f2909d = i2;
        if (!(size() > 32)) {
            AbstractC9119Iq1.m3678a("Trie-based persistent vector should have at least 33 elements, got " + size());
        }
        size();
        size();
        int length = objArr2.length;
    }

    /* renamed from: n */
    public static Object[] m1608n(Object[] objArr, int i, int i2, Object obj, C0613JJ c0613jj) {
        Object[] copyOf;
        int m8399F = Y51.m8399F(i2, i);
        if (i == 0) {
            if (m8399F == 0) {
                copyOf = new Object[32];
            } else {
                copyOf = Arrays.copyOf(objArr, 32);
                AbstractC10379bz0.m10864p(copyOf, "copyOf(...)");
            }
            AbstractC7626li.m32291j0(objArr, m8399F + 1, copyOf, m8399F, 31);
            c0613jj.f7017a = objArr[31];
            copyOf[m8399F] = obj;
            return copyOf;
        }
        Object[] copyOf2 = Arrays.copyOf(objArr, 32);
        AbstractC10379bz0.m10864p(copyOf2, "copyOf(...)");
        int i3 = i - 5;
        Object obj2 = objArr[m8399F];
        AbstractC10379bz0.m10863o(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        copyOf2[m8399F] = m1608n((Object[]) obj2, i3, i2, obj, c0613jj);
        while (true) {
            m8399F++;
            if (m8399F >= 32 || copyOf2[m8399F] == null) {
                break;
            }
            Object obj3 = objArr[m8399F];
            AbstractC10379bz0.m10863o(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            copyOf2[m8399F] = m1608n((Object[]) obj3, i3, 0, c0613jj.f7017a, c0613jj);
        }
        return copyOf2;
    }

    /* renamed from: q */
    public static Object[] m1609q(Object[] objArr, int i, int i2, C0613JJ c0613jj) {
        Object[] m1609q;
        int m8399F = Y51.m8399F(i2, i);
        if (i == 5) {
            c0613jj.f7017a = objArr[m8399F];
            m1609q = null;
        } else {
            Object obj = objArr[m8399F];
            AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            m1609q = m1609q((Object[]) obj, i - 5, i2, c0613jj);
        }
        if (m1609q == null && m8399F == 0) {
            return null;
        }
        Object[] copyOf = Arrays.copyOf(objArr, 32);
        AbstractC10379bz0.m10864p(copyOf, "copyOf(...)");
        copyOf[m8399F] = m1609q;
        return copyOf;
    }

    /* renamed from: w */
    public static Object[] m1610w(int i, int i2, Object obj, Object[] objArr) {
        int m8399F = Y51.m8399F(i2, i);
        Object[] copyOf = Arrays.copyOf(objArr, 32);
        AbstractC10379bz0.m10864p(copyOf, "copyOf(...)");
        if (i == 0) {
            copyOf[m8399F] = obj;
            return copyOf;
        }
        Object obj2 = copyOf[m8399F];
        AbstractC10379bz0.m10863o(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        copyOf[m8399F] = m1610w(i - 5, i2, obj, (Object[]) obj2);
        return copyOf;
    }

    @Override // p000.AbstractC0669K1
    /* renamed from: a */
    public final AbstractC0669K1 mo1611a(int i, Object obj) {
        AbstractC13100sh0.m34372u(i, size());
        if (i == size()) {
            return mo1612b(obj);
        }
        int m1622v = m1622v();
        Object[] objArr = this.f2906a;
        if (i >= m1622v) {
            return m1617o(obj, objArr, i - m1622v);
        }
        C0613JJ c0613jj = new C0613JJ(null);
        return m1617o(c0613jj.f7017a, m1608n(objArr, this.f2909d, i, obj, c0613jj), 0);
    }

    @Override // p000.AbstractC0669K1
    /* renamed from: b */
    public final AbstractC0669K1 mo1612b(Object obj) {
        int size = size() - m1622v();
        Object[] objArr = this.f2906a;
        Object[] objArr2 = this.f2907b;
        if (size >= 32) {
            Object[] objArr3 = new Object[32];
            objArr3[0] = obj;
            return m1618r(objArr, objArr2, objArr3);
        }
        Object[] copyOf = Arrays.copyOf(objArr2, 32);
        AbstractC10379bz0.m10864p(copyOf, "copyOf(...)");
        copyOf[size] = obj;
        return new C8843Dn1(objArr, copyOf, size() + 1, this.f2909d);
    }

    @Override // p000.AbstractC0669K1
    /* renamed from: f */
    public final C8897En1 mo1613f() {
        return new C8897En1(this, this.f2906a, this.f2907b, this.f2909d);
    }

    @Override // java.util.List
    public final Object get(int i) {
        Object[] objArr;
        AbstractC13100sh0.m34371t(i, size());
        if (m1622v() <= i) {
            objArr = this.f2907b;
        } else {
            objArr = this.f2906a;
            for (int i2 = this.f2909d; i2 > 0; i2 -= 5) {
                Object obj = objArr[Y51.m8399F(i, i2)];
                AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArr = (Object[]) obj;
            }
        }
        return objArr[i & 31];
    }

    @Override // p000.AbstractC7580l0
    public final int getSize() {
        return this.f2908c;
    }

    @Override // p000.AbstractC0669K1
    /* renamed from: j */
    public final AbstractC0669K1 mo1614j(C0594J1 c0594j1) {
        C8897En1 c8897En1 = new C8897En1(this, this.f2906a, this.f2907b, this.f2909d);
        c8897En1.m1977L(c0594j1);
        return c8897En1.m1986d();
    }

    @Override // p000.AbstractC0669K1
    /* renamed from: l */
    public final AbstractC0669K1 mo1615l(int i) {
        AbstractC13100sh0.m34371t(i, size());
        int m1622v = m1622v();
        Object[] objArr = this.f2906a;
        int i2 = this.f2909d;
        return i >= m1622v ? m1621u(objArr, m1622v, i2, i - m1622v) : m1621u(m1620t(objArr, i2, i, new C0613JJ(this.f2907b[0])), m1622v, i2, 0);
    }

    @Override // p000.AbstractC7581l1, java.util.List
    public final ListIterator listIterator(int i) {
        AbstractC13100sh0.m34372u(i, size());
        return new C8951Fn1(this.f2906a, i, this.f2907b, size(), (this.f2909d / 5) + 1);
    }

    @Override // p000.AbstractC0669K1
    /* renamed from: m */
    public final AbstractC0669K1 mo1616m(int i, Object obj) {
        AbstractC13100sh0.m34371t(i, size());
        int m1622v = m1622v();
        Object[] objArr = this.f2906a;
        Object[] objArr2 = this.f2907b;
        int i2 = this.f2909d;
        if (m1622v > i) {
            return new C8843Dn1(m1610w(i2, i, obj, objArr), objArr2, size(), i2);
        }
        Object[] copyOf = Arrays.copyOf(objArr2, 32);
        AbstractC10379bz0.m10864p(copyOf, "copyOf(...)");
        copyOf[i & 31] = obj;
        return new C8843Dn1(objArr, copyOf, size(), i2);
    }

    /* renamed from: o */
    public final C8843Dn1 m1617o(Object obj, Object[] objArr, int i) {
        int size = size() - m1622v();
        Object[] objArr2 = this.f2907b;
        Object[] copyOf = Arrays.copyOf(objArr2, 32);
        AbstractC10379bz0.m10864p(copyOf, "copyOf(...)");
        if (size < 32) {
            AbstractC7626li.m32291j0(objArr2, i + 1, copyOf, i, size);
            copyOf[i] = obj;
            return new C8843Dn1(objArr, copyOf, size() + 1, this.f2909d);
        }
        Object obj2 = objArr2[31];
        AbstractC7626li.m32291j0(objArr2, i + 1, copyOf, i, size - 1);
        copyOf[i] = obj;
        Object[] objArr3 = new Object[32];
        objArr3[0] = obj2;
        return m1618r(objArr, copyOf, objArr3);
    }

    /* renamed from: r */
    public final C8843Dn1 m1618r(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int size = size() >> 5;
        int i = this.f2909d;
        if (size <= (1 << i)) {
            return new C8843Dn1(m1619s(i, objArr, objArr2), objArr3, size() + 1, i);
        }
        Object[] objArr4 = new Object[32];
        objArr4[0] = objArr;
        int i2 = i + 5;
        return new C8843Dn1(m1619s(i2, objArr4, objArr2), objArr3, size() + 1, i2);
    }

    /* renamed from: s */
    public final Object[] m1619s(int i, Object[] objArr, Object[] objArr2) {
        Object[] objArr3;
        int m8399F = Y51.m8399F(size() - 1, i);
        if (objArr != null) {
            objArr3 = Arrays.copyOf(objArr, 32);
            AbstractC10379bz0.m10864p(objArr3, "copyOf(...)");
        } else {
            objArr3 = new Object[32];
        }
        if (i == 5) {
            objArr3[m8399F] = objArr2;
            return objArr3;
        }
        objArr3[m8399F] = m1619s(i - 5, (Object[]) objArr3[m8399F], objArr2);
        return objArr3;
    }

    /* renamed from: t */
    public final Object[] m1620t(Object[] objArr, int i, int i2, C0613JJ c0613jj) {
        Object[] copyOf;
        int m8399F = Y51.m8399F(i2, i);
        if (i == 0) {
            if (m8399F == 0) {
                copyOf = new Object[32];
            } else {
                copyOf = Arrays.copyOf(objArr, 32);
                AbstractC10379bz0.m10864p(copyOf, "copyOf(...)");
            }
            AbstractC7626li.m32291j0(objArr, m8399F, copyOf, m8399F + 1, 32);
            copyOf[31] = c0613jj.f7017a;
            c0613jj.f7017a = objArr[m8399F];
            return copyOf;
        }
        int m8399F2 = objArr[31] == null ? Y51.m8399F(m1622v() - 1, i) : 31;
        Object[] copyOf2 = Arrays.copyOf(objArr, 32);
        AbstractC10379bz0.m10864p(copyOf2, "copyOf(...)");
        int i3 = i - 5;
        int i4 = m8399F + 1;
        if (i4 <= m8399F2) {
            while (true) {
                Object obj = copyOf2[m8399F2];
                AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                copyOf2[m8399F2] = m1620t((Object[]) obj, i3, 0, c0613jj);
                if (m8399F2 == i4) {
                    break;
                }
                m8399F2--;
            }
        }
        Object obj2 = copyOf2[m8399F];
        AbstractC10379bz0.m10863o(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        copyOf2[m8399F] = m1620t((Object[]) obj2, i3, i2, c0613jj);
        return copyOf2;
    }

    /* renamed from: u */
    public final AbstractC0669K1 m1621u(Object[] objArr, int i, int i2, int i3) {
        int size = size() - i;
        if (size != 1) {
            Object[] objArr2 = this.f2907b;
            Object[] copyOf = Arrays.copyOf(objArr2, 32);
            AbstractC10379bz0.m10864p(copyOf, "copyOf(...)");
            int i4 = size - 1;
            if (i3 < i4) {
                AbstractC7626li.m32291j0(objArr2, i3, copyOf, i3 + 1, size);
            }
            copyOf[i4] = null;
            return new C8843Dn1(objArr, copyOf, (i + size) - 1, i2);
        }
        if (i2 == 0) {
            if (objArr.length == 33) {
                objArr = Arrays.copyOf(objArr, 32);
                AbstractC10379bz0.m10864p(objArr, "copyOf(...)");
            }
            return new C12091mW1(objArr);
        }
        C0613JJ c0613jj = new C0613JJ(null);
        Object[] m1609q = m1609q(objArr, i2, i - 1, c0613jj);
        AbstractC10379bz0.m10862n(m1609q);
        Object obj = c0613jj.f7017a;
        AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr3 = (Object[]) obj;
        if (m1609q[1] != null) {
            return new C8843Dn1(m1609q, objArr3, i, i2);
        }
        Object obj2 = m1609q[0];
        AbstractC10379bz0.m10863o(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        return new C8843Dn1((Object[]) obj2, objArr3, i, i2 - 5);
    }

    /* renamed from: v */
    public final int m1622v() {
        return (size() - 1) & (-32);
    }
}
