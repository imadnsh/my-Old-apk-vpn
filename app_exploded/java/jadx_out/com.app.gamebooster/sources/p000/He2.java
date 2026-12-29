package p000;

import java.util.Arrays;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class He2 {

    /* renamed from: e */
    public static final He2 f5921e = new He2(0, 0, new Object[0], null);

    /* renamed from: a */
    public int f5922a;

    /* renamed from: b */
    public int f5923b;

    /* renamed from: c */
    public final C10381bz2 f5924c;

    /* renamed from: d */
    public Object[] f5925d;

    public He2(int i, int i2, Object[] objArr, C10381bz2 c10381bz2) {
        this.f5922a = i;
        this.f5923b = i2;
        this.f5924c = c10381bz2;
        this.f5925d = objArr;
    }

    /* renamed from: j */
    public static He2 m3247j(int i, Object obj, Object obj2, int i2, Object obj3, Object obj4, int i3, C10381bz2 c10381bz2) {
        if (i3 > 30) {
            return new He2(0, 0, new Object[]{obj, obj2, obj3, obj4}, c10381bz2);
        }
        int m5954H = QF0.m5954H(i, i3);
        int m5954H2 = QF0.m5954H(i2, i3);
        if (m5954H != m5954H2) {
            return new He2((1 << m5954H) | (1 << m5954H2), 0, m5954H < m5954H2 ? new Object[]{obj, obj2, obj3, obj4} : new Object[]{obj3, obj4, obj, obj2}, c10381bz2);
        }
        return new He2(0, 1 << m5954H, new Object[]{m3247j(i, obj, obj2, i2, obj3, obj4, i3 + 5, c10381bz2)}, c10381bz2);
    }

    /* renamed from: a */
    public final Object[] m3248a(int i, int i2, int i3, Object obj, Object obj2, int i4, C10381bz2 c10381bz2) {
        Object obj3 = this.f5925d[i];
        He2 m3247j = m3247j(obj3 != null ? obj3.hashCode() : 0, obj3, m3270x(i), i3, obj, obj2, i4 + 5, c10381bz2);
        int m3266t = m3266t(i2);
        int i5 = m3266t + 1;
        Object[] objArr = this.f5925d;
        Object[] objArr2 = new Object[objArr.length - 1];
        AbstractC7626li.m32294m0(objArr, 0, objArr2, i, 6);
        AbstractC7626li.m32291j0(objArr, i, objArr2, i + 2, i5);
        objArr2[m3266t - 1] = m3247j;
        AbstractC7626li.m32291j0(objArr, m3266t, objArr2, i5, objArr.length);
        return objArr2;
    }

    /* renamed from: b */
    public final int m3249b() {
        if (this.f5923b == 0) {
            return this.f5925d.length / 2;
        }
        int bitCount = Integer.bitCount(this.f5922a);
        int length = this.f5925d.length;
        for (int i = bitCount * 2; i < length; i++) {
            bitCount += m3265s(i).m3249b();
        }
        return bitCount;
    }

    /* renamed from: c */
    public final boolean m3250c(Object obj) {
        C14287zx0 m29588r0 = C10987fk0.m29588r0(C10987fk0.m29598w0(0, this.f5925d.length), 2);
        int i = m29588r0.f62137a;
        int i2 = m29588r0.f62138b;
        int i3 = m29588r0.f62139c;
        if ((i3 > 0 && i <= i2) || (i3 < 0 && i2 <= i)) {
            while (!AbstractC10379bz0.m10859k(obj, this.f5925d[i])) {
                if (i != i2) {
                    i += i3;
                }
            }
            return true;
        }
        return false;
    }

    /* renamed from: d */
    public final boolean m3251d(int i, int i2, Object obj) {
        int m5954H = 1 << QF0.m5954H(i, i2);
        if (m3255h(m5954H)) {
            return AbstractC10379bz0.m10859k(obj, this.f5925d[m3253f(m5954H)]);
        }
        if (!m3256i(m5954H)) {
            return false;
        }
        He2 m3265s = m3265s(m3266t(m5954H));
        return i2 == 30 ? m3265s.m3250c(obj) : m3265s.m3251d(i, i2 + 5, obj);
    }

    /* renamed from: e */
    public final boolean m3252e(He2 he2) {
        if (this == he2) {
            return true;
        }
        if (this.f5923b == he2.f5923b && this.f5922a == he2.f5922a) {
            int length = this.f5925d.length;
            for (int i = 0; i < length; i++) {
                if (this.f5925d[i] == he2.f5925d[i]) {
                }
            }
            return true;
        }
        return false;
    }

    /* renamed from: f */
    public final int m3253f(int i) {
        return Integer.bitCount((i - 1) & this.f5922a) * 2;
    }

    /* renamed from: g */
    public final Object m3254g(int i, int i2, Object obj) {
        int m5954H = 1 << QF0.m5954H(i, i2);
        if (m3255h(m5954H)) {
            int m3253f = m3253f(m5954H);
            if (AbstractC10379bz0.m10859k(obj, this.f5925d[m3253f])) {
                return m3270x(m3253f);
            }
            return null;
        }
        if (!m3256i(m5954H)) {
            return null;
        }
        He2 m3265s = m3265s(m3266t(m5954H));
        if (i2 != 30) {
            return m3265s.m3254g(i, i2 + 5, obj);
        }
        C14287zx0 m29588r0 = C10987fk0.m29588r0(C10987fk0.m29598w0(0, m3265s.f5925d.length), 2);
        int i3 = m29588r0.f62137a;
        int i4 = m29588r0.f62138b;
        int i5 = m29588r0.f62139c;
        if ((i5 <= 0 || i3 > i4) && (i5 >= 0 || i4 > i3)) {
            return null;
        }
        while (!AbstractC10379bz0.m10859k(obj, m3265s.f5925d[i3])) {
            if (i3 == i4) {
                return null;
            }
            i3 += i5;
        }
        return m3265s.m3270x(i3);
    }

    /* renamed from: h */
    public final boolean m3255h(int i) {
        return (i & this.f5922a) != 0;
    }

    /* renamed from: i */
    public final boolean m3256i(int i) {
        return (i & this.f5923b) != 0;
    }

    /* renamed from: k */
    public final He2 m3257k(int i, C12793qn1 c12793qn1) {
        c12793qn1.m33687e(c12793qn1.f55775e - 1);
        c12793qn1.f55773c = m3270x(i);
        Object[] objArr = this.f5925d;
        if (objArr.length == 2) {
            return null;
        }
        if (this.f5924c != c12793qn1.f55771a) {
            return new He2(0, 0, QF0.m5976h(i, objArr), c12793qn1.f55771a);
        }
        this.f5925d = QF0.m5976h(i, objArr);
        return this;
    }

    /* renamed from: l */
    public final He2 m3258l(int i, Object obj, Object obj2, int i2, C12793qn1 c12793qn1) {
        C12793qn1 c12793qn12;
        He2 m3258l;
        int m5954H = 1 << QF0.m5954H(i, i2);
        boolean m3255h = m3255h(m5954H);
        C10381bz2 c10381bz2 = this.f5924c;
        if (m3255h) {
            int m3253f = m3253f(m5954H);
            if (!AbstractC10379bz0.m10859k(obj, this.f5925d[m3253f])) {
                c12793qn1.m33687e(c12793qn1.f55775e + 1);
                C10381bz2 c10381bz22 = c12793qn1.f55771a;
                if (c10381bz2 != c10381bz22) {
                    return new He2(this.f5922a ^ m5954H, this.f5923b | m5954H, m3248a(m3253f, m5954H, i, obj, obj2, i2, c10381bz22), c10381bz22);
                }
                this.f5925d = m3248a(m3253f, m5954H, i, obj, obj2, i2, c10381bz22);
                this.f5922a ^= m5954H;
                this.f5923b |= m5954H;
                return this;
            }
            c12793qn1.f55773c = m3270x(m3253f);
            if (m3270x(m3253f) == obj2) {
                return this;
            }
            if (c10381bz2 == c12793qn1.f55771a) {
                this.f5925d[m3253f + 1] = obj2;
                return this;
            }
            c12793qn1.f55774d++;
            Object[] objArr = this.f5925d;
            Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
            AbstractC10379bz0.m10864p(copyOf, "copyOf(...)");
            copyOf[m3253f + 1] = obj2;
            return new He2(this.f5922a, this.f5923b, copyOf, c12793qn1.f55771a);
        }
        if (!m3256i(m5954H)) {
            c12793qn1.m33687e(c12793qn1.f55775e + 1);
            C10381bz2 c10381bz23 = c12793qn1.f55771a;
            int m3253f2 = m3253f(m5954H);
            if (c10381bz2 != c10381bz23) {
                return new He2(this.f5922a | m5954H, this.f5923b, QF0.m5973e(this.f5925d, m3253f2, obj, obj2), c10381bz23);
            }
            this.f5925d = QF0.m5973e(this.f5925d, m3253f2, obj, obj2);
            this.f5922a |= m5954H;
            return this;
        }
        int m3266t = m3266t(m5954H);
        He2 m3265s = m3265s(m3266t);
        if (i2 == 30) {
            C14287zx0 m29588r0 = C10987fk0.m29588r0(C10987fk0.m29598w0(0, m3265s.f5925d.length), 2);
            int i3 = m29588r0.f62137a;
            int i4 = m29588r0.f62138b;
            int i5 = m29588r0.f62139c;
            if ((i5 > 0 && i3 <= i4) || (i5 < 0 && i4 <= i3)) {
                while (!AbstractC10379bz0.m10859k(obj, m3265s.f5925d[i3])) {
                    if (i3 != i4) {
                        i3 += i5;
                    }
                }
                c12793qn1.f55773c = m3265s.m3270x(i3);
                if (m3265s.f5924c == c12793qn1.f55771a) {
                    m3265s.f5925d[i3 + 1] = obj2;
                    m3258l = m3265s;
                } else {
                    c12793qn1.f55774d++;
                    Object[] objArr2 = m3265s.f5925d;
                    Object[] copyOf2 = Arrays.copyOf(objArr2, objArr2.length);
                    AbstractC10379bz0.m10864p(copyOf2, "copyOf(...)");
                    copyOf2[i3 + 1] = obj2;
                    m3258l = new He2(0, 0, copyOf2, c12793qn1.f55771a);
                }
                c12793qn12 = c12793qn1;
            }
            c12793qn1.m33687e(c12793qn1.f55775e + 1);
            m3258l = new He2(0, 0, QF0.m5973e(m3265s.f5925d, 0, obj, obj2), c12793qn1.f55771a);
            c12793qn12 = c12793qn1;
        } else {
            c12793qn12 = c12793qn1;
            m3258l = m3265s.m3258l(i, obj, obj2, i2 + 5, c12793qn12);
        }
        return m3265s == m3258l ? this : m3264r(m3266t, m3258l, c12793qn12.f55771a);
    }

    /* renamed from: m */
    public final He2 m3259m(He2 he2, int i, C1952bR c1952bR, C12793qn1 c12793qn1) {
        Object[] objArr;
        He2 m3247j;
        if (this == he2) {
            c1952bR.f21791a += m3249b();
            return this;
        }
        int i2 = 0;
        if (i > 30) {
            C10381bz2 c10381bz2 = c12793qn1.f55771a;
            int i3 = he2.f5923b;
            Object[] objArr2 = this.f5925d;
            Object[] copyOf = Arrays.copyOf(objArr2, objArr2.length + he2.f5925d.length);
            AbstractC10379bz0.m10864p(copyOf, "copyOf(...)");
            int length = this.f5925d.length;
            C14287zx0 m29588r0 = C10987fk0.m29588r0(C10987fk0.m29598w0(0, he2.f5925d.length), 2);
            int i4 = m29588r0.f62137a;
            int i5 = m29588r0.f62138b;
            int i6 = m29588r0.f62139c;
            if ((i6 > 0 && i4 <= i5) || (i6 < 0 && i5 <= i4)) {
                while (true) {
                    if (m3250c(he2.f5925d[i4])) {
                        c1952bR.f21791a++;
                    } else {
                        Object[] objArr3 = he2.f5925d;
                        copyOf[length] = objArr3[i4];
                        copyOf[length + 1] = objArr3[i4 + 1];
                        length += 2;
                    }
                    if (i4 == i5) {
                        break;
                    }
                    i4 += i6;
                }
            }
            if (length != this.f5925d.length) {
                if (length == he2.f5925d.length) {
                    return he2;
                }
                if (length == copyOf.length) {
                    return new He2(0, 0, copyOf, c10381bz2);
                }
                Object[] copyOf2 = Arrays.copyOf(copyOf, length);
                AbstractC10379bz0.m10864p(copyOf2, "copyOf(...)");
                return new He2(0, 0, copyOf2, c10381bz2);
            }
        } else {
            int i7 = this.f5923b | he2.f5923b;
            int i8 = this.f5922a;
            int i9 = he2.f5922a;
            int i10 = (i8 ^ i9) & (~i7);
            int i11 = i8 & i9;
            int i12 = i10;
            while (i11 != 0) {
                int lowestOneBit = Integer.lowestOneBit(i11);
                if (AbstractC10379bz0.m10859k(this.f5925d[m3253f(lowestOneBit)], he2.f5925d[he2.m3253f(lowestOneBit)])) {
                    i12 |= lowestOneBit;
                } else {
                    i7 |= lowestOneBit;
                }
                i11 ^= lowestOneBit;
            }
            if ((i7 & i12) != 0) {
                AbstractC9119Iq1.m3679b("Check failed.");
            }
            He2 he22 = (AbstractC10379bz0.m10859k(this.f5924c, c12793qn1.f55771a) && this.f5922a == i12 && this.f5923b == i7) ? this : new He2(i12, i7, new Object[Integer.bitCount(i7) + (Integer.bitCount(i12) * 2)], null);
            int i13 = i7;
            int i14 = 0;
            while (i13 != 0) {
                int lowestOneBit2 = Integer.lowestOneBit(i13);
                Object[] objArr4 = he22.f5925d;
                int length2 = (objArr4.length - 1) - i14;
                if (m3256i(lowestOneBit2)) {
                    m3247j = m3265s(m3266t(lowestOneBit2));
                    if (he2.m3256i(lowestOneBit2)) {
                        m3247j = m3247j.m3259m(he2.m3265s(he2.m3266t(lowestOneBit2)), i + 5, c1952bR, c12793qn1);
                        objArr = objArr4;
                    } else if (he2.m3255h(lowestOneBit2)) {
                        int m3253f = he2.m3253f(lowestOneBit2);
                        Object obj = he2.f5925d[m3253f];
                        Object m3270x = he2.m3270x(m3253f);
                        int i15 = c12793qn1.f55775e;
                        objArr = objArr4;
                        m3247j = m3247j.m3258l(obj != null ? obj.hashCode() : i2, obj, m3270x, i + 5, c12793qn1);
                        if (c12793qn1.f55775e == i15) {
                            c1952bR.f21791a++;
                        }
                    } else {
                        objArr = objArr4;
                    }
                } else {
                    objArr = objArr4;
                    if (he2.m3256i(lowestOneBit2)) {
                        He2 m3265s = he2.m3265s(he2.m3266t(lowestOneBit2));
                        if (m3255h(lowestOneBit2)) {
                            int m3253f2 = m3253f(lowestOneBit2);
                            Object obj2 = this.f5925d[m3253f2];
                            int i16 = i + 5;
                            if (m3265s.m3251d(obj2 != null ? obj2.hashCode() : 0, i16, obj2)) {
                                c1952bR.f21791a++;
                            } else {
                                m3247j = m3265s.m3258l(obj2 != null ? obj2.hashCode() : 0, obj2, m3270x(m3253f2), i16, c12793qn1);
                            }
                        }
                        m3247j = m3265s;
                    } else {
                        int m3253f3 = m3253f(lowestOneBit2);
                        Object obj3 = this.f5925d[m3253f3];
                        Object m3270x2 = m3270x(m3253f3);
                        int m3253f4 = he2.m3253f(lowestOneBit2);
                        Object obj4 = he2.f5925d[m3253f4];
                        m3247j = m3247j(obj3 != null ? obj3.hashCode() : 0, obj3, m3270x2, obj4 != null ? obj4.hashCode() : 0, obj4, he2.m3270x(m3253f4), i + 5, c12793qn1.f55771a);
                    }
                }
                objArr[length2] = m3247j;
                i14++;
                i13 ^= lowestOneBit2;
                i2 = 0;
            }
            int i17 = 0;
            while (i12 != 0) {
                int lowestOneBit3 = Integer.lowestOneBit(i12);
                int i18 = i17 * 2;
                if (he2.m3255h(lowestOneBit3)) {
                    int m3253f5 = he2.m3253f(lowestOneBit3);
                    Object[] objArr5 = he22.f5925d;
                    objArr5[i18] = he2.f5925d[m3253f5];
                    objArr5[i18 + 1] = he2.m3270x(m3253f5);
                    if (m3255h(lowestOneBit3)) {
                        c1952bR.f21791a++;
                    }
                } else {
                    int m3253f6 = m3253f(lowestOneBit3);
                    Object[] objArr6 = he22.f5925d;
                    objArr6[i18] = this.f5925d[m3253f6];
                    objArr6[i18 + 1] = m3270x(m3253f6);
                }
                i17++;
                i12 ^= lowestOneBit3;
            }
            if (!m3252e(he22)) {
                return he2.m3252e(he22) ? he2 : he22;
            }
        }
        return this;
    }

    /* renamed from: n */
    public final He2 m3260n(int i, Object obj, int i2, C12793qn1 c12793qn1) {
        He2 m3260n;
        int m5954H = 1 << QF0.m5954H(i, i2);
        if (m3255h(m5954H)) {
            int m3253f = m3253f(m5954H);
            if (AbstractC10379bz0.m10859k(obj, this.f5925d[m3253f])) {
                return m3262p(m3253f, m5954H, c12793qn1);
            }
        } else if (m3256i(m5954H)) {
            int m3266t = m3266t(m5954H);
            He2 m3265s = m3265s(m3266t);
            if (i2 == 30) {
                C14287zx0 m29588r0 = C10987fk0.m29588r0(C10987fk0.m29598w0(0, m3265s.f5925d.length), 2);
                int i3 = m29588r0.f62137a;
                int i4 = m29588r0.f62138b;
                int i5 = m29588r0.f62139c;
                if ((i5 > 0 && i3 <= i4) || (i5 < 0 && i4 <= i3)) {
                    while (!AbstractC10379bz0.m10859k(obj, m3265s.f5925d[i3])) {
                        if (i3 != i4) {
                            i3 += i5;
                        }
                    }
                    m3260n = m3265s.m3257k(i3, c12793qn1);
                }
                m3260n = m3265s;
                break;
            }
            m3260n = m3265s.m3260n(i, obj, i2 + 5, c12793qn1);
            return m3263q(m3265s, m3260n, m3266t, m5954H, c12793qn1.f55771a);
        }
        return this;
    }

    /* renamed from: o */
    public final He2 m3261o(int i, Object obj, Object obj2, int i2, C12793qn1 c12793qn1) {
        He2 he2;
        He2 m3261o;
        int m5954H = 1 << QF0.m5954H(i, i2);
        if (m3255h(m5954H)) {
            int m3253f = m3253f(m5954H);
            if (AbstractC10379bz0.m10859k(obj, this.f5925d[m3253f]) && AbstractC10379bz0.m10859k(obj2, m3270x(m3253f))) {
                return m3262p(m3253f, m5954H, c12793qn1);
            }
        } else if (m3256i(m5954H)) {
            int m3266t = m3266t(m5954H);
            He2 m3265s = m3265s(m3266t);
            if (i2 == 30) {
                C14287zx0 m29588r0 = C10987fk0.m29588r0(C10987fk0.m29598w0(0, m3265s.f5925d.length), 2);
                int i3 = m29588r0.f62137a;
                int i4 = m29588r0.f62138b;
                int i5 = m29588r0.f62139c;
                if ((i5 > 0 && i3 <= i4) || (i5 < 0 && i4 <= i3)) {
                    while (true) {
                        if (!AbstractC10379bz0.m10859k(obj, m3265s.f5925d[i3]) || !AbstractC10379bz0.m10859k(obj2, m3265s.m3270x(i3))) {
                            if (i3 == i4) {
                                break;
                            }
                            i3 += i5;
                        } else {
                            m3261o = m3265s.m3257k(i3, c12793qn1);
                            break;
                        }
                    }
                    he2 = m3265s;
                }
                m3261o = m3265s;
                he2 = m3265s;
            } else {
                he2 = m3265s;
                m3261o = he2.m3261o(i, obj, obj2, i2 + 5, c12793qn1);
            }
            return m3263q(he2, m3261o, m3266t, m5954H, c12793qn1.f55771a);
        }
        return this;
    }

    /* renamed from: p */
    public final He2 m3262p(int i, int i2, C12793qn1 c12793qn1) {
        c12793qn1.m33687e(c12793qn1.f55775e - 1);
        c12793qn1.f55773c = m3270x(i);
        Object[] objArr = this.f5925d;
        if (objArr.length == 2) {
            return null;
        }
        if (this.f5924c != c12793qn1.f55771a) {
            return new He2(i2 ^ this.f5922a, this.f5923b, QF0.m5976h(i, objArr), c12793qn1.f55771a);
        }
        this.f5925d = QF0.m5976h(i, objArr);
        this.f5922a ^= i2;
        return this;
    }

    /* renamed from: q */
    public final He2 m3263q(He2 he2, He2 he22, int i, int i2, C10381bz2 c10381bz2) {
        C10381bz2 c10381bz22 = this.f5924c;
        if (he22 != null) {
            return (c10381bz22 == c10381bz2 || he2 != he22) ? m3264r(i, he22, c10381bz2) : this;
        }
        Object[] objArr = this.f5925d;
        if (objArr.length == 1) {
            return null;
        }
        if (c10381bz22 != c10381bz2) {
            return new He2(this.f5922a, i2 ^ this.f5923b, QF0.m5977i(i, objArr), c10381bz2);
        }
        this.f5925d = QF0.m5977i(i, objArr);
        this.f5923b ^= i2;
        return this;
    }

    /* renamed from: r */
    public final He2 m3264r(int i, He2 he2, C10381bz2 c10381bz2) {
        Object[] objArr = this.f5925d;
        if (objArr.length == 1 && he2.f5925d.length == 2 && he2.f5923b == 0) {
            he2.f5922a = this.f5923b;
            return he2;
        }
        if (this.f5924c == c10381bz2) {
            objArr[i] = he2;
            return this;
        }
        Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
        AbstractC10379bz0.m10864p(copyOf, "copyOf(...)");
        copyOf[i] = he2;
        return new He2(this.f5922a, this.f5923b, copyOf, c10381bz2);
    }

    /* renamed from: s */
    public final He2 m3265s(int i) {
        Object obj = this.f5925d[i];
        AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode>");
        return (He2) obj;
    }

    /* renamed from: t */
    public final int m3266t(int i) {
        return (this.f5925d.length - 1) - Integer.bitCount((i - 1) & this.f5923b);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x00d9, code lost:
    
        if (r14 != null) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00e5, code lost:
    
        r14.f43602c = m3269w(r12, r4, (p000.He2) r14.f43602c);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00ef, code lost:
    
        return r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00e2, code lost:
    
        if (r14 == null) goto L35;
     */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p000.C6454dm m3267u(java.lang.Object r12, int r13, int r14, java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.He2.m3267u(java.lang.Object, int, int, java.lang.Object):dm");
    }

    /* renamed from: v */
    public final He2 m3268v(int i, int i2, Object obj) {
        He2 m3268v;
        int m5954H = 1 << QF0.m5954H(i, i2);
        if (m3255h(m5954H)) {
            int m3253f = m3253f(m5954H);
            if (AbstractC10379bz0.m10859k(obj, this.f5925d[m3253f])) {
                Object[] objArr = this.f5925d;
                if (objArr.length != 2) {
                    return new He2(this.f5922a ^ m5954H, this.f5923b, QF0.m5976h(m3253f, objArr), null);
                }
                return null;
            }
            return this;
        }
        if (m3256i(m5954H)) {
            int m3266t = m3266t(m5954H);
            He2 m3265s = m3265s(m3266t);
            if (i2 == 30) {
                C14287zx0 m29588r0 = C10987fk0.m29588r0(C10987fk0.m29598w0(0, m3265s.f5925d.length), 2);
                int i3 = m29588r0.f62137a;
                int i4 = m29588r0.f62138b;
                int i5 = m29588r0.f62139c;
                if ((i5 > 0 && i3 <= i4) || (i5 < 0 && i4 <= i3)) {
                    while (!AbstractC10379bz0.m10859k(obj, m3265s.f5925d[i3])) {
                        if (i3 != i4) {
                            i3 += i5;
                        }
                    }
                    Object[] objArr2 = m3265s.f5925d;
                    m3268v = objArr2.length == 2 ? null : new He2(0, 0, QF0.m5976h(i3, objArr2), null);
                }
                m3268v = m3265s;
                break;
            }
            m3268v = m3265s.m3268v(i, i2 + 5, obj);
            if (m3268v == null) {
                Object[] objArr3 = this.f5925d;
                if (objArr3.length != 1) {
                    return new He2(this.f5922a, m5954H ^ this.f5923b, QF0.m5977i(m3266t, objArr3), null);
                }
                return null;
            }
            if (m3265s != m3268v) {
                return m3269w(m3266t, m5954H, m3268v);
            }
        }
        return this;
    }

    /* renamed from: w */
    public final He2 m3269w(int i, int i2, He2 he2) {
        Object[] objArr = he2.f5925d;
        if (objArr.length != 2 || he2.f5923b != 0) {
            Object[] objArr2 = this.f5925d;
            Object[] copyOf = Arrays.copyOf(objArr2, objArr2.length);
            AbstractC10379bz0.m10864p(copyOf, "copyOf(...)");
            copyOf[i] = he2;
            return new He2(this.f5922a, this.f5923b, copyOf, null);
        }
        if (this.f5925d.length == 1) {
            he2.f5922a = this.f5923b;
            return he2;
        }
        int m3253f = m3253f(i2);
        Object[] objArr3 = this.f5925d;
        Object obj = objArr[0];
        Object obj2 = objArr[1];
        Object[] copyOf2 = Arrays.copyOf(objArr3, objArr3.length + 1);
        AbstractC10379bz0.m10864p(copyOf2, "copyOf(...)");
        AbstractC7626li.m32291j0(copyOf2, i + 2, copyOf2, i + 1, objArr3.length);
        AbstractC7626li.m32291j0(copyOf2, m3253f + 2, copyOf2, m3253f, i);
        copyOf2[m3253f] = obj;
        copyOf2[m3253f + 1] = obj2;
        return new He2(this.f5922a ^ i2, i2 ^ this.f5923b, copyOf2, null);
    }

    /* renamed from: x */
    public final Object m3270x(int i) {
        return this.f5925d[i + 1];
    }
}
