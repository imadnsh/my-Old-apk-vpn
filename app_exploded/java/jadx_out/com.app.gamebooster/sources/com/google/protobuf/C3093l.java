package com.google.protobuf;

import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.Arrays;
import p000.AbstractC6466dz;
import p000.AbstractC7505jz;
import p000.AbstractC8264us;
import p000.Q71;

/* renamed from: com.google.protobuf.l */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C3093l {

    /* renamed from: f */
    public static final C3093l f27449f = new C3093l(0, new int[0], new Object[0], false);

    /* renamed from: a */
    public int f27450a;

    /* renamed from: b */
    public int[] f27451b;

    /* renamed from: c */
    public Object[] f27452c;

    /* renamed from: d */
    public int f27453d;

    /* renamed from: e */
    public boolean f27454e;

    public C3093l() {
        this(0, new int[8], new Object[8], true);
    }

    /* renamed from: e */
    public static C3093l m16815e(C3093l c3093l, C3093l c3093l2) {
        int i = c3093l.f27450a + c3093l2.f27450a;
        int[] copyOf = Arrays.copyOf(c3093l.f27451b, i);
        System.arraycopy(c3093l2.f27451b, 0, copyOf, c3093l.f27450a, c3093l2.f27450a);
        Object[] copyOf2 = Arrays.copyOf(c3093l.f27452c, i);
        System.arraycopy(c3093l2.f27452c, 0, copyOf2, c3093l.f27450a, c3093l2.f27450a);
        return new C3093l(i, copyOf, copyOf2, true);
    }

    /* renamed from: a */
    public final void m16816a() {
        if (!this.f27454e) {
            throw new UnsupportedOperationException();
        }
    }

    /* renamed from: b */
    public final void m16817b(int i) {
        int[] iArr = this.f27451b;
        if (i > iArr.length) {
            int i2 = this.f27450a;
            int i3 = (i2 / 2) + i2;
            if (i3 >= i) {
                i = i3;
            }
            if (i < 8) {
                i = 8;
            }
            this.f27451b = Arrays.copyOf(iArr, i);
            this.f27452c = Arrays.copyOf(this.f27452c, i);
        }
    }

    /* renamed from: c */
    public final int m16818c() {
        int m31827Q0;
        int m31829S0;
        int m31827Q02;
        int i = this.f27453d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.f27450a; i3++) {
            int i4 = this.f27451b[i3];
            int i5 = i4 >>> 3;
            int i6 = i4 & 7;
            if (i6 != 0) {
                if (i6 == 1) {
                    ((Long) this.f27452c[i3]).getClass();
                    m31827Q02 = AbstractC7505jz.m31827Q0(i5) + 8;
                } else if (i6 == 2) {
                    m31827Q02 = AbstractC7505jz.m31823M0(i5, (AbstractC8264us) this.f27452c[i3]);
                } else if (i6 == 3) {
                    m31827Q0 = AbstractC7505jz.m31827Q0(i5) * 2;
                    m31829S0 = ((C3093l) this.f27452c[i3]).m16818c();
                } else {
                    if (i6 != 5) {
                        throw new IllegalStateException(InvalidProtocolBufferException.m16644c());
                    }
                    ((Integer) this.f27452c[i3]).getClass();
                    m31827Q02 = AbstractC7505jz.m31827Q0(i5) + 4;
                }
                i2 = m31827Q02 + i2;
            } else {
                long longValue = ((Long) this.f27452c[i3]).longValue();
                m31827Q0 = AbstractC7505jz.m31827Q0(i5);
                m31829S0 = AbstractC7505jz.m31829S0(longValue);
            }
            i2 = m31829S0 + m31827Q0 + i2;
        }
        this.f27453d = i2;
        return i2;
    }

    /* renamed from: d */
    public final boolean m16819d(int i, AbstractC6466dz abstractC6466dz) {
        int mo16679z;
        m16816a();
        int i2 = i >>> 3;
        int i3 = i & 7;
        if (i3 == 0) {
            m16820f(i, Long.valueOf(abstractC6466dz.mo16672r()));
            return true;
        }
        if (i3 == 1) {
            m16820f(i, Long.valueOf(abstractC6466dz.mo16669o()));
            return true;
        }
        if (i3 == 2) {
            m16820f(i, abstractC6466dz.mo16665k());
            return true;
        }
        if (i3 != 3) {
            if (i3 == 4) {
                return false;
            }
            if (i3 != 5) {
                throw InvalidProtocolBufferException.m16644c();
            }
            m16820f(i, Integer.valueOf(abstractC6466dz.mo16668n()));
            return true;
        }
        C3093l c3093l = new C3093l();
        do {
            mo16679z = abstractC6466dz.mo16679z();
            if (mo16679z == 0) {
                break;
            }
        } while (c3093l.m16819d(mo16679z, abstractC6466dz));
        abstractC6466dz.mo16659a((i2 << 3) | 4);
        m16820f(i, c3093l);
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C3093l)) {
            return false;
        }
        C3093l c3093l = (C3093l) obj;
        int i = this.f27450a;
        if (i == c3093l.f27450a) {
            int[] iArr = this.f27451b;
            int[] iArr2 = c3093l.f27451b;
            int i2 = 0;
            while (true) {
                if (i2 >= i) {
                    Object[] objArr = this.f27452c;
                    Object[] objArr2 = c3093l.f27452c;
                    int i3 = this.f27450a;
                    for (int i4 = 0; i4 < i3; i4++) {
                        if (objArr[i4].equals(objArr2[i4])) {
                        }
                    }
                    return true;
                }
                if (iArr[i2] != iArr2[i2]) {
                    break;
                }
                i2++;
            }
        }
        return false;
    }

    /* renamed from: f */
    public final void m16820f(int i, Object obj) {
        m16816a();
        m16817b(this.f27450a + 1);
        int[] iArr = this.f27451b;
        int i2 = this.f27450a;
        iArr[i2] = i;
        this.f27452c[i2] = obj;
        this.f27450a = i2 + 1;
    }

    /* renamed from: g */
    public final void m16821g(Q71 q71) {
        if (this.f27450a == 0) {
            return;
        }
        q71.getClass();
        AbstractC7505jz abstractC7505jz = (AbstractC7505jz) q71.f12243a;
        for (int i = 0; i < this.f27450a; i++) {
            int i2 = this.f27451b[i];
            Object obj = this.f27452c[i];
            int i3 = i2 >>> 3;
            int i4 = i2 & 7;
            if (i4 == 0) {
                abstractC7505jz.mo29674m1(i3, ((Long) obj).longValue());
            } else if (i4 == 1) {
                abstractC7505jz.mo29663b1(i3, ((Long) obj).longValue());
            } else if (i4 == 2) {
                abstractC7505jz.mo29659X0(i3, (AbstractC8264us) obj);
            } else if (i4 == 3) {
                abstractC7505jz.mo29671j1(i3, 3);
                ((C3093l) obj).m16821g(q71);
                abstractC7505jz.mo29671j1(i3, 4);
            } else {
                if (i4 != 5) {
                    throw new RuntimeException(InvalidProtocolBufferException.m16644c());
                }
                abstractC7505jz.mo29661Z0(i3, ((Integer) obj).intValue());
            }
        }
    }

    public final int hashCode() {
        int i = this.f27450a;
        int i2 = (IronSourceError.ERROR_NON_EXISTENT_INSTANCE + i) * 31;
        int[] iArr = this.f27451b;
        int i3 = 17;
        int i4 = 17;
        for (int i5 = 0; i5 < i; i5++) {
            i4 = (i4 * 31) + iArr[i5];
        }
        int i6 = (i2 + i4) * 31;
        Object[] objArr = this.f27452c;
        int i7 = this.f27450a;
        for (int i8 = 0; i8 < i7; i8++) {
            i3 = (i3 * 31) + objArr[i8].hashCode();
        }
        return i6 + i3;
    }

    public C3093l(int i, int[] iArr, Object[] objArr, boolean z) {
        this.f27453d = -1;
        this.f27450a = i;
        this.f27451b = iArr;
        this.f27452c = objArr;
        this.f27454e = z;
    }
}
