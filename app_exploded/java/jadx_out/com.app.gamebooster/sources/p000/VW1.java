package p000;

import java.util.Collection;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class VW1 {

    /* renamed from: a */
    public static final NL1 f16301a = new NL1(23);

    /* renamed from: b */
    public static final C12555pI1 f16302b = new C12555pI1(5);

    /* renamed from: c */
    public static final Object f16303c = new Object();

    /* renamed from: d */
    public static TW1 f16304d;

    /* renamed from: e */
    public static long f16305e;

    /* renamed from: f */
    public static final RW1 f16306f;

    /* renamed from: g */
    public static final C0473H9 f16307g;

    /* renamed from: h */
    public static Object f16308h;

    /* renamed from: i */
    public static Object f16309i;

    /* renamed from: j */
    public static final C9154Jh0 f16310j;

    /* renamed from: k */
    public static final C6451dj f16311k;

    static {
        TW1 tw1 = TW1.f14744e;
        f16304d = tw1;
        long j = 1;
        f16305e = j + j;
        RW1 rw1 = new RW1();
        rw1.f13199c = new long[16];
        rw1.f13200d = new int[16];
        int[] iArr = new int[16];
        int i = 0;
        while (i < 16) {
            int i2 = i + 1;
            iArr[i] = i2;
            i = i2;
        }
        rw1.f13201e = iArr;
        f16306f = rw1;
        C0473H9 c0473h9 = new C0473H9(14);
        c0473h9.f5504c = new int[16];
        c0473h9.f5505d = new C11825kr2[16];
        f16307g = c0473h9;
        C12994s00 c12994s00 = C12994s00.f56619a;
        f16308h = c12994s00;
        f16309i = c12994s00;
        long j2 = f16305e;
        f16305e = j + j2;
        C9154Jh0 c9154Jh0 = new C9154Jh0(j2, tw1, null, new C0301Eb(28));
        f16304d = f16304d.m7013j(c9154Jh0.f10926b);
        f16310j = c9154Jh0;
        f16311k = new C6451dj(0);
    }

    /* renamed from: a */
    public static final void m7641a() {
        m7645e(f16301a);
    }

    /* renamed from: b */
    public static final HashMap m7642b(long j, T31 t31, TW1 tw1) {
        long[] jArr;
        TW1 tw12;
        long[] jArr2;
        TW1 tw13;
        int i;
        int i2;
        AbstractC12833r02 m7659s;
        P31 mo6909x = t31.mo6909x();
        if (mo6909x != null) {
            long mo5219g = t31.mo5219g();
            TW1 m7012f = t31.mo5216d().m7013j(mo5219g).m7012f(t31.f14367j);
            Object[] objArr = mo6909x.f11324b;
            long[] jArr3 = mo6909x.f11323a;
            int length = jArr3.length - 2;
            if (length >= 0) {
                int i3 = 0;
                HashMap hashMap = null;
                while (true) {
                    long j2 = jArr3[i3];
                    if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i4 = 8;
                        int i5 = 8 - ((~(i3 - length)) >>> 31);
                        int i6 = 0;
                        while (i6 < i5) {
                            if ((j2 & 255) < 128) {
                                InterfaceC12507p02 interfaceC12507p02 = (InterfaceC12507p02) objArr[(i3 << 3) + i6];
                                AbstractC12833r02 mo4179d = interfaceC12507p02.mo4179d();
                                jArr2 = jArr3;
                                i = i4;
                                i2 = i6;
                                AbstractC12833r02 m7659s2 = m7659s(mo4179d, j, tw1);
                                if (m7659s2 == null || (m7659s = m7659s(mo4179d, mo5219g, m7012f)) == null || m7659s2.equals(m7659s)) {
                                    tw13 = m7012f;
                                } else {
                                    tw13 = m7012f;
                                    AbstractC12833r02 m7659s3 = m7659s(mo4179d, mo5219g, t31.mo5216d());
                                    if (m7659s3 == null) {
                                        m7658r();
                                        throw null;
                                    }
                                    AbstractC12833r02 mo4180f = interfaceC12507p02.mo4180f(m7659s, m7659s2, m7659s3);
                                    if (mo4180f == null) {
                                        return null;
                                    }
                                    if (hashMap == null) {
                                        hashMap = new HashMap();
                                    }
                                    hashMap.put(m7659s2, mo4180f);
                                    hashMap = hashMap;
                                }
                            } else {
                                jArr2 = jArr3;
                                tw13 = m7012f;
                                i = i4;
                                i2 = i6;
                            }
                            j2 >>= i;
                            i6 = i2 + 1;
                            i4 = i;
                            jArr3 = jArr2;
                            m7012f = tw13;
                        }
                        jArr = jArr3;
                        tw12 = m7012f;
                        if (i5 != i4) {
                            return hashMap;
                        }
                    } else {
                        jArr = jArr3;
                        tw12 = m7012f;
                    }
                    if (i3 == length) {
                        return hashMap;
                    }
                    i3++;
                    jArr3 = jArr;
                    m7012f = tw12;
                }
            }
        }
        return null;
    }

    /* renamed from: c */
    public static final void m7643c(OW1 ow1) {
        long j;
        if (f16304d.m7011d(ow1.mo5219g())) {
            return;
        }
        StringBuilder sb = new StringBuilder("Snapshot is not open: snapshotId=");
        sb.append(ow1.mo5219g());
        sb.append(", disposed=");
        sb.append(ow1.f10927c);
        sb.append(", applied=");
        T31 t31 = ow1 instanceof T31 ? (T31) ow1 : null;
        sb.append(t31 != null ? Boolean.valueOf(t31.f14370m) : "read-only");
        sb.append(", lowestPin=");
        synchronized (f16303c) {
            RW1 rw1 = f16306f;
            j = rw1.f13197a > 0 ? ((long[]) rw1.f13199c)[0] : -1L;
        }
        sb.append(j);
        throw new IllegalStateException(sb.toString().toString());
    }

    /* renamed from: d */
    public static final TW1 m7644d(TW1 tw1, long j, long j2) {
        while (AbstractC10379bz0.m10870v(j, j2) < 0) {
            tw1 = tw1.m7013j(j);
            j++;
        }
        return tw1;
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Object, java.util.List] */
    /* renamed from: e */
    public static final Object m7645e(Function1 function1) {
        P31 p31;
        Object m7662v;
        C9154Jh0 c9154Jh0 = f16310j;
        synchronized (f16303c) {
            try {
                p31 = c9154Jh0.f14365h;
                if (p31 != null) {
                    f16311k.addAndGet(1);
                }
                m7662v = m7662v(c9154Jh0, function1);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (p31 != null) {
            try {
                ?? r4 = f16308h;
                int size = ((Collection) r4).size();
                for (int i = 0; i < size; i++) {
                    ((Function2) r4.get(i)).invoke(new C10114aM1(p31), c9154Jh0);
                }
            } finally {
                f16311k.addAndGet(-1);
            }
        }
        synchronized (f16303c) {
            m7646f();
            if (p31 != null) {
                Object[] objArr = p31.f11324b;
                long[] jArr = p31.f11323a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i2 = 0;
                    while (true) {
                        long j = jArr[i2];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i3 = 8 - ((~(i2 - length)) >>> 31);
                            for (int i4 = 0; i4 < i3; i4++) {
                                if ((255 & j) < 128) {
                                    m7657q((InterfaceC12507p02) objArr[(i2 << 3) + i4]);
                                }
                                j >>= 8;
                            }
                            if (i3 != 8) {
                                break;
                            }
                        }
                        if (i2 == length) {
                            break;
                        }
                        i2++;
                    }
                }
            }
        }
        return m7662v;
    }

    /* renamed from: f */
    public static final void m7646f() {
        C0473H9 c0473h9 = f16307g;
        int i = c0473h9.f5503b;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i2 >= i) {
                break;
            }
            C11825kr2 c11825kr2 = ((C11825kr2[]) c0473h9.f5505d)[i2];
            Object obj = c11825kr2 != null ? c11825kr2.get() : null;
            if (obj != null && m7656p((InterfaceC12507p02) obj)) {
                if (i3 != i2) {
                    ((C11825kr2[]) c0473h9.f5505d)[i3] = c11825kr2;
                    int[] iArr = (int[]) c0473h9.f5504c;
                    iArr[i3] = iArr[i2];
                }
                i3++;
            }
            i2++;
        }
        for (int i4 = i3; i4 < i; i4++) {
            ((C11825kr2[]) c0473h9.f5505d)[i4] = null;
            ((int[]) c0473h9.f5504c)[i4] = 0;
        }
        if (i3 != i) {
            c0473h9.f5503b = i3;
        }
    }

    /* renamed from: g */
    public static final OW1 m7647g(OW1 ow1, Function1 function1, boolean z) {
        boolean z2 = ow1 instanceof T31;
        if (z2 || ow1 == null) {
            return new C12930re2(z2 ? (T31) ow1 : null, function1, null, false, z);
        }
        return new C13093se2(ow1, function1, false, z);
    }

    /* renamed from: h */
    public static final AbstractC12833r02 m7648h(AbstractC12833r02 abstractC12833r02) {
        AbstractC12833r02 m7659s;
        OW1 m7650j = m7650j();
        AbstractC12833r02 m7659s2 = m7659s(abstractC12833r02, m7650j.mo5219g(), m7650j.mo5216d());
        if (m7659s2 != null) {
            return m7659s2;
        }
        synchronized (f16303c) {
            OW1 m7650j2 = m7650j();
            m7659s = m7659s(abstractC12833r02, m7650j2.mo5219g(), m7650j2.mo5216d());
        }
        if (m7659s != null) {
            return m7659s;
        }
        m7658r();
        throw null;
    }

    /* renamed from: i */
    public static final AbstractC12833r02 m7649i(AbstractC12833r02 abstractC12833r02, OW1 ow1) {
        AbstractC12833r02 m7659s;
        AbstractC12833r02 m7659s2 = m7659s(abstractC12833r02, ow1.mo5219g(), ow1.mo5216d());
        if (m7659s2 != null) {
            return m7659s2;
        }
        synchronized (f16303c) {
            m7659s = m7659s(abstractC12833r02, ow1.mo5219g(), ow1.mo5216d());
        }
        if (m7659s != null) {
            return m7659s;
        }
        m7658r();
        throw null;
    }

    /* renamed from: j */
    public static final OW1 m7650j() {
        OW1 ow1 = (OW1) f16302b.get();
        return ow1 == null ? f16310j : ow1;
    }

    /* renamed from: k */
    public static final Function1 m7651k(Function1 function1, Function1 function12, boolean z) {
        if (!z) {
            function12 = null;
        }
        return (function1 == null || function12 == null || function1 == function12) ? function1 == null ? function12 : function1 : new UW1(function1, function12, 0);
    }

    /* renamed from: l */
    public static final Function1 m7652l(Function1 function1, Function1 function12) {
        return (function1 == null || function12 == null || function1 == function12) ? function1 == null ? function12 : function1 : new UW1(function1, function12, 1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0044, code lost:
    
        r3 = r0;
     */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final p000.AbstractC12833r02 m7653m(p000.AbstractC12833r02 r10, p000.InterfaceC12507p02 r11) {
        /*
            r02 r0 = r11.mo4179d()
            long r1 = p000.VW1.f16305e
            RW1 r3 = p000.VW1.f16306f
            int r4 = r3.f13197a
            if (r4 <= 0) goto L14
            java.lang.Object r1 = r3.f13199c
            long[] r1 = (long[]) r1
            r2 = 0
            r2 = r1[r2]
            r1 = r2
        L14:
            r3 = 1
            long r3 = (long) r3
            long r1 = r1 - r3
            r3 = 0
            r4 = r3
        L19:
            if (r0 == 0) goto L4b
            long r5 = r0.f55899a
            r7 = 0
            int r9 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r9 != 0) goto L24
            goto L44
        L24:
            int r7 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r7 == 0) goto L48
            int r7 = p000.AbstractC10379bz0.m10870v(r5, r1)
            if (r7 > 0) goto L48
            TW1 r7 = p000.TW1.f14744e
            boolean r5 = r7.m7011d(r5)
            if (r5 != 0) goto L48
            if (r4 != 0) goto L3a
            r4 = r0
            goto L48
        L3a:
            long r1 = r0.f55899a
            long r5 = r4.f55899a
            int r1 = p000.AbstractC10379bz0.m10870v(r1, r5)
            if (r1 >= 0) goto L46
        L44:
            r3 = r0
            goto L4b
        L46:
            r3 = r4
            goto L4b
        L48:
            r02 r0 = r0.f55900b
            goto L19
        L4b:
            r0 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            if (r3 == 0) goto L55
            r3.f55899a = r0
            return r3
        L55:
            r02 r10 = r10.mo7956b(r0)
            r02 r0 = r11.mo4179d()
            r10.f55900b = r0
            r11.mo4177b(r10)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.VW1.m7653m(r02, p02):r02");
    }

    /* renamed from: n */
    public static final void m7654n(OW1 ow1, InterfaceC12507p02 interfaceC12507p02) {
        ow1.mo5228t(ow1.mo5220h() + 1);
        Function1 mo5221i = ow1.mo5221i();
        if (mo5221i != null) {
            mo5221i.invoke(interfaceC12507p02);
        }
    }

    /* renamed from: o */
    public static final AbstractC12833r02 m7655o(AbstractC12833r02 abstractC12833r02, AbstractC12670q02 abstractC12670q02, OW1 ow1, AbstractC12833r02 abstractC12833r022) {
        AbstractC12833r02 m7653m;
        if (ow1.mo5218f()) {
            ow1.mo5223n(abstractC12670q02);
        }
        long mo5219g = ow1.mo5219g();
        if (abstractC12833r022.f55899a == mo5219g) {
            return abstractC12833r022;
        }
        synchronized (f16303c) {
            m7653m = m7653m(abstractC12833r02, abstractC12670q02);
        }
        m7653m.f55899a = mo5219g;
        if (abstractC12833r022.f55899a != 1) {
            ow1.mo5223n(abstractC12670q02);
        }
        return m7653m;
    }

    /* renamed from: p */
    public static final boolean m7656p(InterfaceC12507p02 interfaceC12507p02) {
        AbstractC12833r02 abstractC12833r02;
        long j = f16305e;
        RW1 rw1 = f16306f;
        if (rw1.f13197a > 0) {
            j = ((long[]) rw1.f13199c)[0];
        }
        AbstractC12833r02 abstractC12833r022 = null;
        AbstractC12833r02 abstractC12833r023 = null;
        int i = 0;
        for (AbstractC12833r02 mo4179d = interfaceC12507p02.mo4179d(); mo4179d != null; mo4179d = mo4179d.f55900b) {
            long j2 = mo4179d.f55899a;
            if (j2 != 0) {
                if (AbstractC10379bz0.m10870v(j2, j) >= 0) {
                    i++;
                } else if (abstractC12833r022 == null) {
                    i++;
                    abstractC12833r022 = mo4179d;
                } else {
                    if (AbstractC10379bz0.m10870v(mo4179d.f55899a, abstractC12833r022.f55899a) < 0) {
                        abstractC12833r02 = abstractC12833r022;
                        abstractC12833r022 = mo4179d;
                    } else {
                        abstractC12833r02 = mo4179d;
                    }
                    if (abstractC12833r023 == null) {
                        abstractC12833r023 = interfaceC12507p02.mo4179d();
                        AbstractC12833r02 abstractC12833r024 = abstractC12833r023;
                        while (true) {
                            if (abstractC12833r023 == null) {
                                abstractC12833r023 = abstractC12833r024;
                                break;
                            }
                            if (AbstractC10379bz0.m10870v(abstractC12833r023.f55899a, j) >= 0) {
                                break;
                            }
                            if (AbstractC10379bz0.m10870v(abstractC12833r024.f55899a, abstractC12833r023.f55899a) < 0) {
                                abstractC12833r024 = abstractC12833r023;
                            }
                            abstractC12833r023 = abstractC12833r023.f55900b;
                        }
                    }
                    abstractC12833r022.f55899a = 0L;
                    abstractC12833r022.mo7955a(abstractC12833r023);
                    abstractC12833r022 = abstractC12833r02;
                }
            }
        }
        return i > 1;
    }

    /* renamed from: q */
    public static final void m7657q(InterfaceC12507p02 interfaceC12507p02) {
        if (m7656p(interfaceC12507p02)) {
            C0473H9 c0473h9 = f16307g;
            int i = c0473h9.f5503b;
            int identityHashCode = System.identityHashCode(interfaceC12507p02);
            int i2 = -1;
            if (i > 0) {
                int i3 = c0473h9.f5503b - 1;
                int i4 = 0;
                while (true) {
                    if (i4 > i3) {
                        i2 = -(i4 + 1);
                        break;
                    }
                    int i5 = (i4 + i3) >>> 1;
                    int i6 = ((int[]) c0473h9.f5504c)[i5];
                    if (i6 < identityHashCode) {
                        i4 = i5 + 1;
                    } else if (i6 > identityHashCode) {
                        i3 = i5 - 1;
                    } else {
                        C11825kr2 c11825kr2 = ((C11825kr2[]) c0473h9.f5505d)[i5];
                        if (interfaceC12507p02 != (c11825kr2 != null ? c11825kr2.get() : null)) {
                            for (int i7 = i5 - 1; -1 < i7 && ((int[]) c0473h9.f5504c)[i7] == identityHashCode; i7--) {
                                C11825kr2 c11825kr22 = ((C11825kr2[]) c0473h9.f5505d)[i7];
                                if ((c11825kr22 != null ? c11825kr22.get() : null) == interfaceC12507p02) {
                                    i2 = i7;
                                    break;
                                }
                            }
                            i5++;
                            int i8 = c0473h9.f5503b;
                            while (true) {
                                if (i5 >= i8) {
                                    i2 = -(c0473h9.f5503b + 1);
                                    break;
                                } else {
                                    if (((int[]) c0473h9.f5504c)[i5] != identityHashCode) {
                                        i2 = -(i5 + 1);
                                        break;
                                    }
                                    C11825kr2 c11825kr23 = ((C11825kr2[]) c0473h9.f5505d)[i5];
                                    if ((c11825kr23 != null ? c11825kr23.get() : null) == interfaceC12507p02) {
                                        break;
                                    } else {
                                        i5++;
                                    }
                                }
                            }
                        }
                        i2 = i5;
                    }
                }
                if (i2 >= 0) {
                    return;
                }
            }
            int i9 = -(i2 + 1);
            C11825kr2[] c11825kr2Arr = (C11825kr2[]) c0473h9.f5505d;
            int length = c11825kr2Arr.length;
            if (i == length) {
                int i10 = length * 2;
                C11825kr2[] c11825kr2Arr2 = new C11825kr2[i10];
                int[] iArr = new int[i10];
                int i11 = i9 + 1;
                System.arraycopy(c11825kr2Arr, i9, c11825kr2Arr2, i11, i - i9);
                System.arraycopy((C11825kr2[]) c0473h9.f5505d, 0, c11825kr2Arr2, 0, i9);
                AbstractC7626li.m32288g0(i11, i9, i, (int[]) c0473h9.f5504c, iArr);
                AbstractC7626li.m32292k0(0, i9, 6, (int[]) c0473h9.f5504c, iArr);
                c0473h9.f5505d = c11825kr2Arr2;
                c0473h9.f5504c = iArr;
            } else {
                int i12 = i9 + 1;
                System.arraycopy(c11825kr2Arr, i9, c11825kr2Arr, i12, i - i9);
                int[] iArr2 = (int[]) c0473h9.f5504c;
                AbstractC7626li.m32288g0(i12, i9, i, iArr2, iArr2);
            }
            ((C11825kr2[]) c0473h9.f5505d)[i9] = new C11825kr2(interfaceC12507p02);
            ((int[]) c0473h9.f5504c)[i9] = identityHashCode;
            c0473h9.f5503b++;
        }
    }

    /* renamed from: r */
    public static final void m7658r() {
        throw new IllegalStateException("Reading a state that was created after the snapshot was taken or in a snapshot that has not yet been applied");
    }

    /* renamed from: s */
    public static final AbstractC12833r02 m7659s(AbstractC12833r02 abstractC12833r02, long j, TW1 tw1) {
        AbstractC12833r02 abstractC12833r022 = null;
        while (abstractC12833r02 != null) {
            long j2 = abstractC12833r02.f55899a;
            if (j2 != 0 && AbstractC10379bz0.m10870v(j2, j) <= 0 && !tw1.m7011d(j2) && (abstractC12833r022 == null || AbstractC10379bz0.m10870v(abstractC12833r022.f55899a, abstractC12833r02.f55899a) < 0)) {
                abstractC12833r022 = abstractC12833r02;
            }
            abstractC12833r02 = abstractC12833r02.f55900b;
        }
        if (abstractC12833r022 != null) {
            return abstractC12833r022;
        }
        return null;
    }

    /* renamed from: t */
    public static final AbstractC12833r02 m7660t(AbstractC12833r02 abstractC12833r02, InterfaceC12507p02 interfaceC12507p02) {
        AbstractC12833r02 m7659s;
        OW1 m7650j = m7650j();
        Function1 mo5217e = m7650j.mo5217e();
        if (mo5217e != null) {
            mo5217e.invoke(interfaceC12507p02);
        }
        AbstractC12833r02 m7659s2 = m7659s(abstractC12833r02, m7650j.mo5219g(), m7650j.mo5216d());
        if (m7659s2 != null) {
            return m7659s2;
        }
        synchronized (f16303c) {
            OW1 m7650j2 = m7650j();
            AbstractC12833r02 mo4179d = interfaceC12507p02.mo4179d();
            AbstractC10379bz0.m10863o(mo4179d, "null cannot be cast to non-null type T of androidx.compose.runtime.snapshots.SnapshotKt.readable");
            m7659s = m7659s(mo4179d, m7650j2.mo5219g(), m7650j2.mo5216d());
            if (m7659s == null) {
                m7658r();
                throw null;
            }
        }
        return m7659s;
    }

    /* renamed from: u */
    public static final void m7661u(int i) {
        RW1 rw1 = f16306f;
        int i2 = ((int[]) rw1.f13201e)[i];
        rw1.m6426d(i2, rw1.f13197a - 1);
        rw1.f13197a--;
        long[] jArr = (long[]) rw1.f13199c;
        long j = jArr[i2];
        int i3 = i2;
        while (i3 > 0) {
            int i4 = ((i3 + 1) >> 1) - 1;
            if (AbstractC10379bz0.m10870v(jArr[i4], j) <= 0) {
                break;
            }
            rw1.m6426d(i4, i3);
            i3 = i4;
        }
        long[] jArr2 = (long[]) rw1.f13199c;
        int i5 = rw1.f13197a >> 1;
        while (i2 < i5) {
            int i6 = (i2 + 1) << 1;
            int i7 = i6 - 1;
            if (i6 < rw1.f13197a && AbstractC10379bz0.m10870v(jArr2[i6], jArr2[i7]) < 0) {
                if (AbstractC10379bz0.m10870v(jArr2[i6], jArr2[i2]) >= 0) {
                    break;
                }
                rw1.m6426d(i6, i2);
                i2 = i6;
            } else {
                if (AbstractC10379bz0.m10870v(jArr2[i7], jArr2[i2]) >= 0) {
                    break;
                }
                rw1.m6426d(i7, i2);
                i2 = i7;
            }
        }
        ((int[]) rw1.f13201e)[i] = rw1.f13198b;
        rw1.f13198b = i;
    }

    /* renamed from: v */
    public static final Object m7662v(C9154Jh0 c9154Jh0, Function1 function1) {
        long j = c9154Jh0.f10926b;
        Object invoke = function1.invoke(f16304d.m7010b(j));
        long j2 = f16305e;
        f16305e = 1 + j2;
        TW1 m7010b = f16304d.m7010b(j);
        f16304d = m7010b;
        c9154Jh0.f10926b = j2;
        c9154Jh0.f10925a = m7010b;
        c9154Jh0.f14364g = 0;
        c9154Jh0.f14365h = null;
        c9154Jh0.m5224o();
        f16304d = f16304d.m7013j(j2);
        return invoke;
    }

    /* renamed from: w */
    public static final AbstractC12833r02 m7663w(AbstractC12833r02 abstractC12833r02, InterfaceC12507p02 interfaceC12507p02, OW1 ow1) {
        AbstractC12833r02 m7659s;
        if (ow1.mo5218f()) {
            ow1.mo5223n(interfaceC12507p02);
        }
        long mo5219g = ow1.mo5219g();
        AbstractC12833r02 m7659s2 = m7659s(abstractC12833r02, mo5219g, ow1.mo5216d());
        if (m7659s2 == null) {
            m7658r();
            throw null;
        }
        if (m7659s2.f55899a == ow1.mo5219g()) {
            return m7659s2;
        }
        synchronized (f16303c) {
            m7659s = m7659s(interfaceC12507p02.mo4179d(), mo5219g, ow1.mo5216d());
            if (m7659s == null) {
                m7658r();
                throw null;
            }
            if (m7659s.f55899a != mo5219g) {
                AbstractC12833r02 m7653m = m7653m(m7659s, interfaceC12507p02);
                m7653m.mo7955a(m7659s);
                m7653m.f55899a = ow1.mo5219g();
                m7659s = m7653m;
            }
        }
        if (m7659s2.f55899a != 1) {
            ow1.mo5223n(interfaceC12507p02);
        }
        return m7659s;
    }
}
