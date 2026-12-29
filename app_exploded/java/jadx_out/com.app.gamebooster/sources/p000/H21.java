package p000;

import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class H21 implements InterfaceC12255nX0 {

    /* renamed from: a */
    public final C14218za0 f5436a;

    public H21(C14218za0 c14218za0) {
        this.f5436a = c14218za0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof H21) && AbstractC10379bz0.m10859k(this.f5436a, ((H21) obj).f5436a);
    }

    public final int hashCode() {
        return this.f5436a.hashCode();
    }

    @Override // p000.InterfaceC12255nX0
    public final int maxIntrinsicHeight(InterfaceC9728Ty0 interfaceC9728Ty0, List list, int i) {
        ArrayList m33929w = AbstractC12937rh0.m33929w(interfaceC9728Ty0);
        C14218za0 c14218za0 = this.f5436a;
        C13894xa0 c13894xa0 = c14218za0.f61879f;
        List list2 = (List) AbstractC8207tz.m34798T0(1, m33929w);
        InterfaceC9674Sy0 interfaceC9674Sy0 = list2 != null ? (InterfaceC9674Sy0) AbstractC8207tz.m34797S0(list2) : null;
        List list3 = (List) AbstractC8207tz.m34798T0(2, m33929w);
        c13894xa0.m35809a(interfaceC9674Sy0, list3 != null ? (InterfaceC9674Sy0) AbstractC8207tz.m34797S0(list3) : null, AbstractC8158tE.m34612b(i, 0, 13));
        List list4 = (List) AbstractC8207tz.m34797S0(m33929w);
        if (list4 == null) {
            list4 = C12994s00.f56619a;
        }
        return C14218za0.m36329f(list4, i, interfaceC9728Ty0.mo1649G(c14218za0.f61876c), interfaceC9728Ty0.mo1649G(c14218za0.f61878e), c14218za0.f61879f);
    }

    @Override // p000.InterfaceC12255nX0
    public final int maxIntrinsicWidth(InterfaceC9728Ty0 interfaceC9728Ty0, List list, int i) {
        ArrayList m33929w = AbstractC12937rh0.m33929w(interfaceC9728Ty0);
        C14218za0 c14218za0 = this.f5436a;
        C13894xa0 c13894xa0 = c14218za0.f61879f;
        List list2 = (List) AbstractC8207tz.m34798T0(1, m33929w);
        InterfaceC9674Sy0 interfaceC9674Sy0 = list2 != null ? (InterfaceC9674Sy0) AbstractC8207tz.m34797S0(list2) : null;
        List list3 = (List) AbstractC8207tz.m34798T0(2, m33929w);
        c13894xa0.m35809a(interfaceC9674Sy0, list3 != null ? (InterfaceC9674Sy0) AbstractC8207tz.m34797S0(list3) : null, AbstractC8158tE.m34612b(0, i, 7));
        List list4 = (List) AbstractC8207tz.m34797S0(m33929w);
        if (list4 == null) {
            list4 = C12994s00.f56619a;
        }
        int mo1649G = interfaceC9728Ty0.mo1649G(c14218za0.f61876c);
        int size = list4.size();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i2 < size) {
            int mo935N = ((InterfaceC9674Sy0) list4.get(i2)).mo935N(i) + mo1649G;
            int i6 = i2 + 1;
            if (i6 - i4 == Integer.MAX_VALUE || i6 == list4.size()) {
                i3 = Math.max(i3, (i5 + mo935N) - mo1649G);
                i4 = i2;
                i5 = 0;
            } else {
                i5 += mo935N;
            }
            i2 = i6;
        }
        return i3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.InterfaceC12255nX0
    /* renamed from: measure-3p2s80s */
    public final InterfaceC12420oX0 mo36418measure3p2s80s(InterfaceC12584pX0 interfaceC12584pX0, List list, long j) {
        InterfaceC11440iX0 interfaceC11440iX0;
        InterfaceC11440iX0 interfaceC11440iX02;
        Iterator it;
        C14218za0 c14218za0;
        int i;
        C13311tx0 c13311tx0;
        AbstractC10837eo1 abstractC10837eo1;
        C1317Tp c1317Tp;
        int i2;
        int i3;
        int i4;
        char c;
        int i5;
        InterfaceC11440iX0 interfaceC11440iX03;
        long j2;
        AbstractC10837eo1 abstractC10837eo12;
        C13311tx0 c13311tx02;
        Integer num;
        AbstractC10837eo1 abstractC10837eo13;
        C13311tx0 c13311tx03;
        C1317Tp c1317Tp2;
        int i6;
        Integer num2;
        int i7;
        long m34771a;
        long m34771a2;
        ArrayList m33929w = AbstractC12937rh0.m33929w(interfaceC12584pX0);
        final C14218za0 c14218za02 = this.f5436a;
        final C13894xa0 c13894xa0 = c14218za02.f61879f;
        boolean isEmpty = m33929w.isEmpty();
        C13157t00 c13157t00 = C13157t00.f57499a;
        final int i8 = 0;
        if (!isEmpty) {
            if (C7945qE.m33512g(j) != 0) {
                List list2 = (List) AbstractC8207tz.m34795Q0(m33929w);
                if (list2.isEmpty()) {
                    return interfaceC12584pX0.mo3059R(0, 0, c13157t00, new C0301Eb(29));
                }
                final int i9 = 1;
                List list3 = (List) AbstractC8207tz.m34798T0(1, m33929w);
                InterfaceC11440iX0 interfaceC11440iX04 = list3 != null ? (InterfaceC11440iX0) AbstractC8207tz.m34797S0(list3) : null;
                List list4 = (List) AbstractC8207tz.m34798T0(2, m33929w);
                InterfaceC11440iX0 interfaceC11440iX05 = list4 != null ? (InterfaceC11440iX0) AbstractC8207tz.m34797S0(list4) : null;
                list2.size();
                c13894xa0.getClass();
                IJ0 ij0 = IJ0.f6297a;
                long m7237J = U51.m7237J(U51.m7257p(10, U51.m7256o(j, ij0)));
                if (interfaceC11440iX04 != null) {
                    AbstractC11621je0.m31645F(interfaceC11440iX04, c14218za02, m7237J, new Function1() { // from class: wa0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            int i10;
                            int i11;
                            int i12;
                            int i13;
                            AbstractC10837eo1 abstractC10837eo14 = (AbstractC10837eo1) obj;
                            switch (i8) {
                                case 0:
                                    if (abstractC10837eo14 != null) {
                                        c14218za02.getClass();
                                        i10 = abstractC10837eo14.mo29123l0();
                                        i11 = abstractC10837eo14.mo29121i0();
                                    } else {
                                        i10 = 0;
                                        i11 = 0;
                                    }
                                    new C13311tx0(C13311tx0.m34771a(i10, i11));
                                    c13894xa0.getClass();
                                    break;
                                default:
                                    if (abstractC10837eo14 != null) {
                                        c14218za02.getClass();
                                        i12 = abstractC10837eo14.mo29123l0();
                                        i13 = abstractC10837eo14.mo29121i0();
                                    } else {
                                        i12 = 0;
                                        i13 = 0;
                                    }
                                    new C13311tx0(C13311tx0.m34771a(i12, i13));
                                    c13894xa0.getClass();
                                    break;
                            }
                            return Ti2.f14964a;
                        }
                    });
                }
                if (interfaceC11440iX05 != null) {
                    AbstractC11621je0.m31645F(interfaceC11440iX05, c14218za02, m7237J, new Function1() { // from class: wa0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            int i10;
                            int i11;
                            int i12;
                            int i13;
                            AbstractC10837eo1 abstractC10837eo14 = (AbstractC10837eo1) obj;
                            switch (i9) {
                                case 0:
                                    if (abstractC10837eo14 != null) {
                                        c14218za02.getClass();
                                        i10 = abstractC10837eo14.mo29123l0();
                                        i11 = abstractC10837eo14.mo29121i0();
                                    } else {
                                        i10 = 0;
                                        i11 = 0;
                                    }
                                    new C13311tx0(C13311tx0.m34771a(i10, i11));
                                    c13894xa0.getClass();
                                    break;
                                default:
                                    if (abstractC10837eo14 != null) {
                                        c14218za02.getClass();
                                        i12 = abstractC10837eo14.mo29123l0();
                                        i13 = abstractC10837eo14.mo29121i0();
                                    } else {
                                        i12 = 0;
                                        i13 = 0;
                                    }
                                    new C13311tx0(C13311tx0.m34771a(i12, i13));
                                    c13894xa0.getClass();
                                    break;
                            }
                            return Ti2.f14964a;
                        }
                    });
                }
                Iterator it2 = list2.iterator();
                float f = c14218za02.f61876c;
                float f2 = c14218za02.f61878e;
                long m7256o = U51.m7256o(j, ij0);
                C13894xa0 c13894xa02 = c14218za02.f61879f;
                X31 x31 = new X31(new InterfaceC12420oX0[16]);
                int m33513h = C7945qE.m33513h(m7256o);
                int m33515j = C7945qE.m33515j(m7256o);
                int m33512g = C7945qE.m33512g(m7256o);
                C12515p31 c12515p31 = AbstractC13963xx0.f60838a;
                C12515p31 c12515p312 = new C12515p31();
                ArrayList arrayList = new ArrayList();
                int ceil = (int) Math.ceil(interfaceC12584pX0.mo1656f0(f));
                int ceil2 = (int) Math.ceil(interfaceC12584pX0.mo1656f0(f2));
                long m34611a = AbstractC8158tE.m34611a(0, m33513h, 0, m33512g);
                long m7237J2 = U51.m7237J(U51.m7257p(14, m34611a));
                if (it2.hasNext()) {
                    try {
                        interfaceC11440iX0 = (InterfaceC11440iX0) it2.next();
                    } catch (IndexOutOfBoundsException unused) {
                        interfaceC11440iX0 = null;
                    }
                    interfaceC11440iX02 = interfaceC11440iX0;
                } else {
                    interfaceC11440iX02 = null;
                }
                if (interfaceC11440iX02 != null) {
                    if (Y51.m8398E(Y51.m8397D(interfaceC11440iX02)) == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                        Y51.m8397D(interfaceC11440iX02);
                        abstractC10837eo1 = interfaceC11440iX02.mo936P(m7237J2);
                        it = it2;
                        m34771a2 = C13311tx0.m34771a(abstractC10837eo1.mo29123l0(), abstractC10837eo1.mo29121i0());
                    } else {
                        it = it2;
                        int mo934L = interfaceC11440iX02.mo934L(Integer.MAX_VALUE);
                        m34771a2 = C13311tx0.m34771a(mo934L, interfaceC11440iX02.mo932E(mo934L));
                        abstractC10837eo1 = null;
                    }
                    c14218za0 = c14218za02;
                    i = ceil;
                    c13311tx0 = new C13311tx0(m34771a2);
                } else {
                    it = it2;
                    c14218za0 = c14218za02;
                    i = ceil;
                    c13311tx0 = null;
                    abstractC10837eo1 = null;
                }
                Integer valueOf = c13311tx0 != null ? Integer.valueOf((int) (c13311tx0.f58090a >> 32)) : null;
                Integer valueOf2 = c13311tx0 != null ? Integer.valueOf((int) (c13311tx0.f58090a & 4294967295L)) : null;
                int[] iArr = new int[16];
                int[] iArr2 = new int[16];
                C14218za0 c14218za03 = c14218za0;
                C12678q31 c12678q31 = new C12678q31();
                C1114Qh c1114Qh = new C1114Qh(c13894xa02, m7256o, i, ceil2);
                int i10 = i;
                C13311tx0 c13311tx04 = c13311tx0;
                C1317Tp m6083b = c1114Qh.m6083b(it.hasNext(), 0, C13311tx0.m34771a(m33513h, m33512g), c13311tx04, 0, 0, 0, false, false);
                if (m6083b.f14998c) {
                    c1317Tp = m6083b;
                    c1114Qh.m6082a(c1317Tp, c13311tx04 != null, -1, 0, m33513h, 0);
                } else {
                    c1317Tp = m6083b;
                }
                int i11 = i10;
                int i12 = m33513h;
                int i13 = m33515j;
                int i14 = m33512g;
                C12678q31 c12678q312 = c12678q31;
                InterfaceC11440iX0 interfaceC11440iX06 = interfaceC11440iX02;
                C1317Tp c1317Tp3 = c1317Tp;
                int i15 = 0;
                int i16 = 0;
                int i17 = 0;
                int i18 = 0;
                int i19 = 0;
                int i20 = 0;
                int i21 = 0;
                int i22 = 0;
                int[] iArr3 = iArr2;
                AbstractC10837eo1 abstractC10837eo14 = abstractC10837eo1;
                int[] iArr4 = iArr;
                Integer num3 = valueOf2;
                Integer num4 = valueOf;
                while (!c1317Tp3.f14998c && interfaceC11440iX06 != null) {
                    AbstractC10379bz0.m10862n(num4);
                    int intValue = num4.intValue();
                    AbstractC10379bz0.m10862n(num3);
                    int intValue2 = num3.intValue();
                    int i23 = i18;
                    int i24 = i19 + intValue;
                    int max = Math.max(i15, intValue2);
                    int i25 = i12 - intValue;
                    int i26 = i16 + 1;
                    c13894xa02.getClass();
                    arrayList.add(interfaceC11440iX06);
                    c12515p312.m33137i(i16, abstractC10837eo14);
                    interfaceC11440iX06.mo3081t();
                    int i27 = i26 - i20;
                    if (it.hasNext()) {
                        try {
                            interfaceC11440iX03 = (InterfaceC11440iX0) it.next();
                        } catch (IndexOutOfBoundsException unused2) {
                            interfaceC11440iX03 = null;
                        }
                        interfaceC11440iX06 = interfaceC11440iX03;
                    } else {
                        interfaceC11440iX06 = null;
                    }
                    if (interfaceC11440iX06 != null) {
                        if (Y51.m8398E(Y51.m8397D(interfaceC11440iX06)) == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                            Y51.m8397D(interfaceC11440iX06);
                            abstractC10837eo12 = interfaceC11440iX06.mo936P(m7237J2);
                            j2 = m7237J2;
                            m34771a = C13311tx0.m34771a(abstractC10837eo12.mo29123l0(), abstractC10837eo12.mo29121i0());
                        } else {
                            j2 = m7237J2;
                            int mo934L2 = interfaceC11440iX06.mo934L(Integer.MAX_VALUE);
                            m34771a = C13311tx0.m34771a(mo934L2, interfaceC11440iX06.mo932E(mo934L2));
                            abstractC10837eo12 = null;
                        }
                        c13311tx02 = new C13311tx0(m34771a);
                    } else {
                        j2 = m7237J2;
                        abstractC10837eo12 = null;
                        c13311tx02 = null;
                    }
                    Integer valueOf3 = c13311tx02 != null ? Integer.valueOf(((int) (c13311tx02.f58090a >> 32)) + i11) : null;
                    Integer valueOf4 = c13311tx02 != null ? Integer.valueOf((int) (c13311tx02.f58090a & 4294967295L)) : null;
                    boolean hasNext = it.hasNext();
                    int i28 = i21;
                    long m34771a3 = C13311tx0.m34771a(i25, i14);
                    if (c13311tx02 == null) {
                        num = valueOf4;
                        abstractC10837eo13 = abstractC10837eo12;
                        c13311tx03 = null;
                    } else {
                        AbstractC10379bz0.m10862n(valueOf3);
                        int intValue3 = valueOf3.intValue();
                        AbstractC10379bz0.m10862n(valueOf4);
                        num = valueOf4;
                        abstractC10837eo13 = abstractC10837eo12;
                        c13311tx03 = new C13311tx0(C13311tx0.m34771a(intValue3, num.intValue()));
                    }
                    C1317Tp m6083b2 = c1114Qh.m6083b(hasNext, i27, m34771a3, c13311tx03, i28, i22, max, false, false);
                    if (m6083b2.f14997b) {
                        int min = Math.min(Math.max(i13, i24), m33513h);
                        int i29 = i22 + max;
                        c1317Tp2 = m6083b2;
                        c1114Qh.m6082a(c1317Tp2, c13311tx02 != null, i28, i29, i25, i27);
                        int i30 = i23 + 1;
                        if (iArr3.length < i30) {
                            iArr3 = Arrays.copyOf(iArr3, Math.max(i30, (iArr3.length * 3) / 2));
                            AbstractC10379bz0.m10864p(iArr3, "copyOf(...)");
                        }
                        iArr3[i23] = max;
                        i18 = i23 + 1;
                        i14 = (i14 - i29) - ceil2;
                        int i31 = i17 + 1;
                        if (iArr4.length < i31) {
                            iArr4 = Arrays.copyOf(iArr4, Math.max(i31, (iArr4.length * 3) / 2));
                            AbstractC10379bz0.m10864p(iArr4, "copyOf(...)");
                        }
                        iArr4[i17] = i26;
                        i17++;
                        num2 = valueOf3 != null ? Integer.valueOf(valueOf3.intValue() - i11) : null;
                        i21 = i28 + 1;
                        i22 = i29 + ceil2;
                        i13 = min;
                        i20 = i26;
                        i6 = m33513h;
                        i7 = 0;
                        max = 0;
                    } else {
                        c1317Tp2 = m6083b2;
                        i6 = i25;
                        num2 = valueOf3;
                        i7 = i24;
                        i18 = i23;
                        i21 = i28;
                    }
                    num4 = num2;
                    i16 = i26;
                    num3 = num;
                    abstractC10837eo14 = abstractC10837eo13;
                    c1317Tp3 = c1317Tp2;
                    i12 = i6;
                    i15 = max;
                    i19 = i7;
                    m7237J2 = j2;
                }
                int i32 = i18;
                int size = arrayList.size();
                AbstractC10837eo1[] abstractC10837eo1Arr = new AbstractC10837eo1[size];
                for (int i33 = 0; i33 < size; i33++) {
                    abstractC10837eo1Arr[i33] = c12515p312.m35548b(i33);
                }
                int[] iArr5 = new int[i17];
                int[] iArr6 = new int[i17];
                int i34 = i13;
                int i35 = 0;
                int i36 = 0;
                int i37 = 0;
                while (i36 < i17) {
                    int i38 = iArr4[i36];
                    if (i36 < 0 || i36 >= (i4 = i32)) {
                        FB1.m2133G0("Index must be between 0 and size");
                        throw null;
                    }
                    int i39 = iArr3[i36];
                    C12678q31 c12678q313 = c12678q312;
                    if (c12678q313.m33469b(i36)) {
                        i5 = i4;
                        c = 65535;
                    } else {
                        c = 65535;
                        if (C7945qE.m33512g(m34611a) == Integer.MAX_VALUE) {
                            i5 = i4;
                            i39 = Integer.MAX_VALUE;
                        } else {
                            i39 = C7945qE.m33512g(m34611a) - i37;
                            i5 = i4;
                        }
                    }
                    c12678q312 = c12678q313;
                    int i40 = i11;
                    int i41 = i5;
                    int i42 = i17;
                    int[] iArr7 = iArr5;
                    InterfaceC12420oX0 m9202t0 = AbstractC10075a61.m9202t0(c14218za03, i34, C7945qE.m33514i(m34611a), C7945qE.m33513h(m34611a), i39, i40, interfaceC12584pX0, arrayList, abstractC10837eo1Arr, i35, i38, iArr7, i36);
                    int width = m9202t0.getWidth();
                    int height = m9202t0.getHeight();
                    iArr6[i36] = height;
                    i37 += height;
                    i34 = Math.max(i34, width);
                    x31.m8107b(m9202t0);
                    i36++;
                    i35 = i38;
                    iArr5 = iArr7;
                    i17 = i42;
                    i32 = i41;
                    iArr4 = iArr4;
                    i11 = i40;
                }
                int[] iArr8 = iArr5;
                if (x31.f17380c == 0) {
                    i2 = 0;
                    i3 = 0;
                } else {
                    i2 = i34;
                    i3 = i37;
                }
                InterfaceC0719Kh interfaceC0719Kh = c14218za03.f61875b;
                int mo1649G = ((x31.f17380c - 1) * interfaceC12584pX0.mo1649G(interfaceC0719Kh.mo3274d())) + i3;
                int m33514i = C7945qE.m33514i(m7256o);
                int m33512g2 = C7945qE.m33512g(m7256o);
                if (mo1649G < m33514i) {
                    mo1649G = m33514i;
                }
                if (mo1649G <= m33512g2) {
                    m33512g2 = mo1649G;
                }
                interfaceC0719Kh.mo3276f(interfaceC12584pX0, m33512g2, iArr6, iArr8);
                int m33515j2 = C7945qE.m33515j(m7256o);
                int m33513h2 = C7945qE.m33513h(m7256o);
                if (i2 < m33515j2) {
                    i2 = m33515j2;
                }
                if (i2 <= m33513h2) {
                    m33513h2 = i2;
                }
                return interfaceC12584pX0.mo3059R(m33513h2, m33512g2, c13157t00, new C7507k0(x31, 17));
            }
            c13894xa0.getClass();
            EnumC13568va0 enumC13568va0 = EnumC13568va0.f59154a;
            EnumC13568va0 enumC13568va02 = EnumC13568va0.f59154a;
        }
        return interfaceC12584pX0.mo3059R(0, 0, c13157t00, new C0301Eb(29));
    }

    @Override // p000.InterfaceC12255nX0
    public final int minIntrinsicHeight(InterfaceC9728Ty0 interfaceC9728Ty0, List list, int i) {
        ArrayList m33929w = AbstractC12937rh0.m33929w(interfaceC9728Ty0);
        C14218za0 c14218za0 = this.f5436a;
        C13894xa0 c13894xa0 = c14218za0.f61879f;
        List list2 = (List) AbstractC8207tz.m34798T0(1, m33929w);
        InterfaceC9674Sy0 interfaceC9674Sy0 = list2 != null ? (InterfaceC9674Sy0) AbstractC8207tz.m34797S0(list2) : null;
        List list3 = (List) AbstractC8207tz.m34798T0(2, m33929w);
        c13894xa0.m35809a(interfaceC9674Sy0, list3 != null ? (InterfaceC9674Sy0) AbstractC8207tz.m34797S0(list3) : null, AbstractC8158tE.m34612b(i, 0, 13));
        List list4 = (List) AbstractC8207tz.m34797S0(m33929w);
        if (list4 == null) {
            list4 = C12994s00.f56619a;
        }
        return C14218za0.m36329f(list4, i, interfaceC9728Ty0.mo1649G(c14218za0.f61876c), interfaceC9728Ty0.mo1649G(c14218za0.f61878e), c14218za0.f61879f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.InterfaceC12255nX0
    public final int minIntrinsicWidth(InterfaceC9728Ty0 interfaceC9728Ty0, List list, int i) {
        int i2;
        int[] iArr;
        List list2;
        long j;
        int i3;
        long m34771a;
        int i4;
        C13311tx0 c13311tx0;
        ArrayList m33929w = AbstractC12937rh0.m33929w(interfaceC9728Ty0);
        C14218za0 c14218za0 = this.f5436a;
        C13894xa0 c13894xa0 = c14218za0.f61879f;
        int i5 = 1;
        List list3 = (List) AbstractC8207tz.m34798T0(1, m33929w);
        InterfaceC9674Sy0 interfaceC9674Sy0 = list3 != null ? (InterfaceC9674Sy0) AbstractC8207tz.m34797S0(list3) : null;
        char c = 2;
        List list4 = (List) AbstractC8207tz.m34798T0(2, m33929w);
        c13894xa0.m35809a(interfaceC9674Sy0, list4 != null ? (InterfaceC9674Sy0) AbstractC8207tz.m34797S0(list4) : null, AbstractC8158tE.m34612b(0, i, 7));
        List list5 = (List) AbstractC8207tz.m34797S0(m33929w);
        if (list5 == null) {
            list5 = C12994s00.f56619a;
        }
        int mo1649G = interfaceC9728Ty0.mo1649G(c14218za0.f61876c);
        int mo1649G2 = interfaceC9728Ty0.mo1649G(c14218za0.f61878e);
        C13894xa0 c13894xa02 = c14218za0.f61879f;
        long m34771a2 = C13311tx0.m34771a(0, 0);
        if (list5.isEmpty()) {
            return 0;
        }
        int size = list5.size();
        int[] iArr2 = new int[size];
        int size2 = list5.size();
        int[] iArr3 = new int[size2];
        List list6 = list5;
        int size3 = list6.size();
        int i6 = 0;
        while (i6 < size3) {
            InterfaceC9674Sy0 interfaceC9674Sy02 = (InterfaceC9674Sy0) list5.get(i6);
            char c2 = c;
            int mo934L = interfaceC9674Sy02.mo934L(i);
            iArr2[i6] = mo934L;
            iArr3[i6] = interfaceC9674Sy02.mo932E(mo934L);
            i6++;
            c = c2;
        }
        if (Integer.MAX_VALUE < list5.size()) {
            c13894xa02.getClass();
            EnumC13568va0 enumC13568va0 = EnumC13568va0.f59154a;
        }
        if (Integer.MAX_VALUE >= list5.size()) {
            c13894xa02.getClass();
            EnumC13568va0 enumC13568va02 = EnumC13568va0.f59154a;
        }
        int min = Math.min(Integer.MAX_VALUE, list5.size());
        int i7 = 0;
        for (int i8 = 0; i8 < size; i8++) {
            i7 += iArr2[i8];
        }
        int size4 = ((list5.size() - 1) * mo1649G) + i7;
        if (size2 == 0) {
            throw new NoSuchElementException();
        }
        int i9 = iArr3[0];
        int i10 = size2 - 1;
        if (1 <= i10) {
            int i11 = 1;
            i2 = 0;
            while (true) {
                int i12 = iArr3[i11];
                if (i9 < i12) {
                    i9 = i12;
                }
                if (i11 == i10) {
                    break;
                }
                i11++;
            }
        } else {
            i2 = 0;
        }
        if (size == 0) {
            throw new NoSuchElementException();
        }
        int i13 = iArr2[i2];
        int i14 = size - 1;
        if (1 <= i14) {
            int i15 = 1;
            while (true) {
                int i16 = iArr2[i15];
                if (i13 < i16) {
                    i13 = i16;
                }
                if (i15 == i14) {
                    break;
                }
                i15++;
            }
        }
        int i17 = size4;
        while (i13 <= i17 && i9 != i) {
            int i18 = (i13 + i17) / 2;
            if (list5.isEmpty()) {
                list2 = list5;
                m34771a = m34771a2;
                j = m34771a;
                iArr = iArr2;
            } else {
                int i19 = i2;
                C1114Qh c1114Qh = new C1114Qh(c13894xa02, AbstractC8158tE.m34611a(i19, i18, i19, Integer.MAX_VALUE), mo1649G, mo1649G2);
                InterfaceC9674Sy0 interfaceC9674Sy03 = (InterfaceC9674Sy0) AbstractC8207tz.m34798T0(i19, list5);
                int i20 = interfaceC9674Sy03 != null ? iArr3[i19] : i19;
                if (interfaceC9674Sy03 != null) {
                    i19 = iArr2[i19];
                }
                iArr = iArr2;
                int i21 = 0;
                if (c1114Qh.m6083b(list5.size() > i5 ? i5 : 0, 0, C13311tx0.m34771a(i18, Integer.MAX_VALUE), interfaceC9674Sy03 == null ? null : new C13311tx0(C13311tx0.m34771a(i19, i20)), 0, 0, 0, false, false).f14998c) {
                    c13894xa02.getClass();
                    EnumC13568va0 enumC13568va03 = EnumC13568va0.f59154a;
                    list2 = list5;
                    m34771a = m34771a2;
                    j = m34771a;
                } else {
                    int size5 = list6.size();
                    int i22 = i18;
                    int i23 = 0;
                    int i24 = 0;
                    int i25 = 0;
                    int i26 = 0;
                    int i27 = 0;
                    while (true) {
                        if (i25 >= size5) {
                            list2 = list5;
                            j = m34771a2;
                            i3 = i26;
                            break;
                        }
                        int i28 = i22 - i19;
                        int i29 = i25 + 1;
                        int max = Math.max(i24, i20);
                        InterfaceC9674Sy0 interfaceC9674Sy04 = (InterfaceC9674Sy0) AbstractC8207tz.m34798T0(i29, list5);
                        i20 = interfaceC9674Sy04 != null ? iArr3[i29] : 0;
                        if (interfaceC9674Sy04 != null) {
                            list2 = list5;
                            i4 = iArr[i29] + mo1649G;
                        } else {
                            list2 = list5;
                            i4 = 0;
                        }
                        boolean z = i25 + 2 < list2.size();
                        int i30 = i29 - i27;
                        int i31 = i23;
                        long m34771a3 = C13311tx0.m34771a(i28, Integer.MAX_VALUE);
                        if (interfaceC9674Sy04 == null) {
                            j = m34771a2;
                            c13311tx0 = null;
                        } else {
                            j = m34771a2;
                            c13311tx0 = new C13311tx0(C13311tx0.m34771a(i4, i20));
                        }
                        C1317Tp m6083b = c1114Qh.m6083b(z, i30, m34771a3, c13311tx0, i31, i21, max, false, false);
                        if (m6083b.f14997b) {
                            int i32 = max + mo1649G2 + i21;
                            c1114Qh.m6082a(m6083b, interfaceC9674Sy04 != null, i31, i32, i28, i30);
                            i4 -= mo1649G;
                            i23 = i31 + 1;
                            if (m6083b.f14998c) {
                                i21 = i32;
                                i3 = i29;
                                break;
                            }
                            i22 = i18;
                            i21 = i32;
                            i27 = i29;
                            i24 = 0;
                        } else {
                            i22 = i28;
                            i23 = i31;
                            i24 = max;
                        }
                        i19 = i4;
                        list5 = list2;
                        i25 = i29;
                        i26 = i25;
                        m34771a2 = j;
                    }
                    m34771a = C13311tx0.m34771a(i21 - mo1649G2, i3);
                }
            }
            i9 = (int) (m34771a >> 32);
            int i33 = (int) (m34771a & 4294967295L);
            if (i9 > i || i33 < min) {
                i13 = i18 + 1;
                if (i13 > i17) {
                    return i13;
                }
            } else {
                if (i9 >= i) {
                    return i18;
                }
                i17 = i18 - 1;
            }
            size4 = i18;
            iArr2 = iArr;
            list5 = list2;
            m34771a2 = j;
            i5 = 1;
            i2 = 0;
        }
        return size4;
    }

    public final String toString() {
        return "MultiContentMeasurePolicyImpl(measurePolicy=" + this.f5436a + ')';
    }
}
