package p000;

import java.util.List;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: Kh1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9209Kh1 implements InterfaceC12255nX0 {

    /* renamed from: a */
    public final Function1 f8115a;

    /* renamed from: b */
    public final boolean f8116b;

    /* renamed from: c */
    public final float f8117c;

    /* renamed from: d */
    public final InterfaceC12947rk1 f8118d;

    public C9209Kh1(Function1 function1, boolean z, float f, InterfaceC12947rk1 interfaceC12947rk1) {
        this.f8115a = function1;
        this.f8116b = z;
        this.f8117c = f;
        this.f8118d = interfaceC12947rk1;
    }

    /* renamed from: a */
    public final int m4160a(InterfaceC9728Ty0 interfaceC9728Ty0, List list, int i, Function2 function2) {
        Object obj;
        int i2;
        int i3;
        Object obj2;
        int i4;
        Object obj3;
        Object obj4;
        int i5;
        Object obj5;
        int i6;
        Object obj6;
        Object obj7;
        int size = list.size();
        int i7 = 0;
        while (true) {
            if (i7 >= size) {
                obj = null;
                break;
            }
            obj = list.get(i7);
            if (AbstractC10379bz0.m10859k(S72.m6648c((InterfaceC9674Sy0) obj), "Leading")) {
                break;
            }
            i7++;
        }
        InterfaceC9674Sy0 interfaceC9674Sy0 = (InterfaceC9674Sy0) obj;
        if (interfaceC9674Sy0 != null) {
            i2 = i == Integer.MAX_VALUE ? i : i - interfaceC9674Sy0.mo935N(Integer.MAX_VALUE);
            i3 = ((Number) function2.invoke(interfaceC9674Sy0, Integer.valueOf(i))).intValue();
        } else {
            i2 = i;
            i3 = 0;
        }
        int size2 = list.size();
        int i8 = 0;
        while (true) {
            if (i8 >= size2) {
                obj2 = null;
                break;
            }
            obj2 = list.get(i8);
            if (AbstractC10379bz0.m10859k(S72.m6648c((InterfaceC9674Sy0) obj2), "Trailing")) {
                break;
            }
            i8++;
        }
        InterfaceC9674Sy0 interfaceC9674Sy02 = (InterfaceC9674Sy0) obj2;
        if (interfaceC9674Sy02 != null) {
            int mo935N = interfaceC9674Sy02.mo935N(Integer.MAX_VALUE);
            if (i2 != Integer.MAX_VALUE) {
                i2 -= mo935N;
            }
            i4 = ((Number) function2.invoke(interfaceC9674Sy02, Integer.valueOf(i))).intValue();
        } else {
            i4 = 0;
        }
        int size3 = list.size();
        int i9 = 0;
        while (true) {
            if (i9 >= size3) {
                obj3 = null;
                break;
            }
            obj3 = list.get(i9);
            if (AbstractC10379bz0.m10859k(S72.m6648c((InterfaceC9674Sy0) obj3), "Label")) {
                break;
            }
            i9++;
        }
        Object obj8 = (InterfaceC9674Sy0) obj3;
        int intValue = obj8 != null ? ((Number) function2.invoke(obj8, Integer.valueOf(AbstractC6490eM.m29057b0(this.f8117c, i2, i)))).intValue() : 0;
        int size4 = list.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size4) {
                obj4 = null;
                break;
            }
            obj4 = list.get(i10);
            if (AbstractC10379bz0.m10859k(S72.m6648c((InterfaceC9674Sy0) obj4), "Prefix")) {
                break;
            }
            i10++;
        }
        InterfaceC9674Sy0 interfaceC9674Sy03 = (InterfaceC9674Sy0) obj4;
        if (interfaceC9674Sy03 != null) {
            i5 = ((Number) function2.invoke(interfaceC9674Sy03, Integer.valueOf(i2))).intValue();
            int mo935N2 = interfaceC9674Sy03.mo935N(Integer.MAX_VALUE);
            if (i2 != Integer.MAX_VALUE) {
                i2 -= mo935N2;
            }
        } else {
            i5 = 0;
        }
        int size5 = list.size();
        int i11 = 0;
        while (true) {
            if (i11 >= size5) {
                obj5 = null;
                break;
            }
            obj5 = list.get(i11);
            if (AbstractC10379bz0.m10859k(S72.m6648c((InterfaceC9674Sy0) obj5), "Suffix")) {
                break;
            }
            i11++;
        }
        InterfaceC9674Sy0 interfaceC9674Sy04 = (InterfaceC9674Sy0) obj5;
        if (interfaceC9674Sy04 != null) {
            int intValue2 = ((Number) function2.invoke(interfaceC9674Sy04, Integer.valueOf(i2))).intValue();
            int mo935N3 = interfaceC9674Sy04.mo935N(Integer.MAX_VALUE);
            if (i2 != Integer.MAX_VALUE) {
                i2 -= mo935N3;
            }
            i6 = intValue2;
        } else {
            i6 = 0;
        }
        int size6 = list.size();
        for (int i12 = 0; i12 < size6; i12++) {
            Object obj9 = list.get(i12);
            if (AbstractC10379bz0.m10859k(S72.m6648c((InterfaceC9674Sy0) obj9), "TextField")) {
                int intValue3 = ((Number) function2.invoke(obj9, Integer.valueOf(i2))).intValue();
                int size7 = list.size();
                int i13 = 0;
                while (true) {
                    if (i13 >= size7) {
                        obj6 = null;
                        break;
                    }
                    obj6 = list.get(i13);
                    if (AbstractC10379bz0.m10859k(S72.m6648c((InterfaceC9674Sy0) obj6), "Hint")) {
                        break;
                    }
                    i13++;
                }
                Object obj10 = (InterfaceC9674Sy0) obj6;
                int intValue4 = obj10 != null ? ((Number) function2.invoke(obj10, Integer.valueOf(i2))).intValue() : 0;
                int size8 = list.size();
                int i14 = 0;
                while (true) {
                    if (i14 >= size8) {
                        obj7 = null;
                        break;
                    }
                    Object obj11 = list.get(i14);
                    if (AbstractC10379bz0.m10859k(S72.m6648c((InterfaceC9674Sy0) obj11), "Supporting")) {
                        obj7 = obj11;
                        break;
                    }
                    i14++;
                }
                Object obj12 = (InterfaceC9674Sy0) obj7;
                return AbstractC9101Ih1.m3651c(i3, i4, i5, i6, intValue3, intValue, intValue4, obj12 != null ? ((Number) function2.invoke(obj12, Integer.valueOf(i))).intValue() : 0, this.f8117c, S72.f13671a, interfaceC9728Ty0.getDensity(), this.f8118d);
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    /* renamed from: b */
    public final int m4161b(InterfaceC9728Ty0 interfaceC9728Ty0, List list, int i, Function2 function2) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            Object obj7 = list.get(i2);
            if (AbstractC10379bz0.m10859k(S72.m6648c((InterfaceC9674Sy0) obj7), "TextField")) {
                int intValue = ((Number) function2.invoke(obj7, Integer.valueOf(i))).intValue();
                int size2 = list.size();
                int i3 = 0;
                while (true) {
                    obj = null;
                    if (i3 >= size2) {
                        obj2 = null;
                        break;
                    }
                    obj2 = list.get(i3);
                    if (AbstractC10379bz0.m10859k(S72.m6648c((InterfaceC9674Sy0) obj2), "Label")) {
                        break;
                    }
                    i3++;
                }
                InterfaceC9674Sy0 interfaceC9674Sy0 = (InterfaceC9674Sy0) obj2;
                int intValue2 = interfaceC9674Sy0 != null ? ((Number) function2.invoke(interfaceC9674Sy0, Integer.valueOf(i))).intValue() : 0;
                int size3 = list.size();
                int i4 = 0;
                while (true) {
                    if (i4 >= size3) {
                        obj3 = null;
                        break;
                    }
                    obj3 = list.get(i4);
                    if (AbstractC10379bz0.m10859k(S72.m6648c((InterfaceC9674Sy0) obj3), "Trailing")) {
                        break;
                    }
                    i4++;
                }
                InterfaceC9674Sy0 interfaceC9674Sy02 = (InterfaceC9674Sy0) obj3;
                int intValue3 = interfaceC9674Sy02 != null ? ((Number) function2.invoke(interfaceC9674Sy02, Integer.valueOf(i))).intValue() : 0;
                int size4 = list.size();
                int i5 = 0;
                while (true) {
                    if (i5 >= size4) {
                        obj4 = null;
                        break;
                    }
                    obj4 = list.get(i5);
                    if (AbstractC10379bz0.m10859k(S72.m6648c((InterfaceC9674Sy0) obj4), "Leading")) {
                        break;
                    }
                    i5++;
                }
                InterfaceC9674Sy0 interfaceC9674Sy03 = (InterfaceC9674Sy0) obj4;
                int intValue4 = interfaceC9674Sy03 != null ? ((Number) function2.invoke(interfaceC9674Sy03, Integer.valueOf(i))).intValue() : 0;
                int size5 = list.size();
                int i6 = 0;
                while (true) {
                    if (i6 >= size5) {
                        obj5 = null;
                        break;
                    }
                    obj5 = list.get(i6);
                    if (AbstractC10379bz0.m10859k(S72.m6648c((InterfaceC9674Sy0) obj5), "Prefix")) {
                        break;
                    }
                    i6++;
                }
                InterfaceC9674Sy0 interfaceC9674Sy04 = (InterfaceC9674Sy0) obj5;
                int intValue5 = interfaceC9674Sy04 != null ? ((Number) function2.invoke(interfaceC9674Sy04, Integer.valueOf(i))).intValue() : 0;
                int size6 = list.size();
                int i7 = 0;
                while (true) {
                    if (i7 >= size6) {
                        obj6 = null;
                        break;
                    }
                    obj6 = list.get(i7);
                    if (AbstractC10379bz0.m10859k(S72.m6648c((InterfaceC9674Sy0) obj6), "Suffix")) {
                        break;
                    }
                    i7++;
                }
                InterfaceC9674Sy0 interfaceC9674Sy05 = (InterfaceC9674Sy0) obj6;
                int intValue6 = interfaceC9674Sy05 != null ? ((Number) function2.invoke(interfaceC9674Sy05, Integer.valueOf(i))).intValue() : 0;
                int size7 = list.size();
                int i8 = 0;
                while (true) {
                    if (i8 >= size7) {
                        break;
                    }
                    Object obj8 = list.get(i8);
                    if (AbstractC10379bz0.m10859k(S72.m6648c((InterfaceC9674Sy0) obj8), "Hint")) {
                        obj = obj8;
                        break;
                    }
                    i8++;
                }
                InterfaceC9674Sy0 interfaceC9674Sy06 = (InterfaceC9674Sy0) obj;
                return AbstractC9101Ih1.m3652d(intValue4, intValue3, intValue5, intValue6, intValue, intValue2, interfaceC9674Sy06 != null ? ((Number) function2.invoke(interfaceC9674Sy06, Integer.valueOf(i))).intValue() : 0, this.f8117c, S72.f13671a, interfaceC9728Ty0.getDensity(), this.f8118d);
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    @Override // p000.InterfaceC12255nX0
    public final int maxIntrinsicHeight(InterfaceC9728Ty0 interfaceC9728Ty0, List list, int i) {
        return m4160a(interfaceC9728Ty0, list, i, C12312nr0.f53559I);
    }

    @Override // p000.InterfaceC12255nX0
    public final int maxIntrinsicWidth(InterfaceC9728Ty0 interfaceC9728Ty0, List list, int i) {
        return m4161b(interfaceC9728Ty0, list, i, C12312nr0.f53560J);
    }

    @Override // p000.InterfaceC12255nX0
    /* renamed from: measure-3p2s80s */
    public final InterfaceC12420oX0 mo36418measure3p2s80s(InterfaceC12584pX0 interfaceC12584pX0, List list, long j) {
        Object obj;
        Object obj2;
        Object obj3;
        AbstractC10837eo1 abstractC10837eo1;
        AbstractC10837eo1 abstractC10837eo12;
        Object obj4;
        int i;
        AbstractC10837eo1 abstractC10837eo13;
        Object obj5;
        int i2;
        Object obj6;
        Object obj7;
        int i3;
        C9209Kh1 c9209Kh1 = this;
        List list2 = list;
        C13273tk1 c13273tk1 = (C13273tk1) c9209Kh1.f8118d;
        int mo1649G = interfaceC12584pX0.mo1649G(c13273tk1.f57964d);
        long m33506a = C7945qE.m33506a(j, 0, 0, 0, 0, 10);
        int size = list2.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size) {
                obj = null;
                break;
            }
            obj = list2.get(i4);
            if (AbstractC10379bz0.m10859k(AbstractC0492HP.m3140x((InterfaceC11440iX0) obj), "Leading")) {
                break;
            }
            i4++;
        }
        InterfaceC11440iX0 interfaceC11440iX0 = (InterfaceC11440iX0) obj;
        AbstractC10837eo1 mo936P = interfaceC11440iX0 != null ? interfaceC11440iX0.mo936P(m33506a) : null;
        float f = S72.f13672b;
        int i5 = mo936P != null ? mo936P.f44409a : 0;
        int max = Math.max(0, mo936P != null ? mo936P.f44410b : 0);
        int size2 = list2.size();
        int i6 = 0;
        while (true) {
            if (i6 >= size2) {
                obj2 = null;
                break;
            }
            obj2 = list2.get(i6);
            if (AbstractC10379bz0.m10859k(AbstractC0492HP.m3140x((InterfaceC11440iX0) obj2), "Trailing")) {
                break;
            }
            i6++;
        }
        InterfaceC11440iX0 interfaceC11440iX02 = (InterfaceC11440iX0) obj2;
        AbstractC10837eo1 mo936P2 = interfaceC11440iX02 != null ? interfaceC11440iX02.mo936P(AbstractC8158tE.m34620j(-i5, 0, 2, m33506a)) : null;
        int i7 = i5 + (mo936P2 != null ? mo936P2.f44409a : 0);
        int max2 = Math.max(max, mo936P2 != null ? mo936P2.f44410b : 0);
        int size3 = list2.size();
        int i8 = 0;
        while (true) {
            if (i8 >= size3) {
                obj3 = null;
                break;
            }
            obj3 = list2.get(i8);
            if (AbstractC10379bz0.m10859k(AbstractC0492HP.m3140x((InterfaceC11440iX0) obj3), "Prefix")) {
                break;
            }
            i8++;
        }
        InterfaceC11440iX0 interfaceC11440iX03 = (InterfaceC11440iX0) obj3;
        if (interfaceC11440iX03 != null) {
            abstractC10837eo1 = mo936P;
            abstractC10837eo12 = interfaceC11440iX03.mo936P(AbstractC8158tE.m34620j(-i7, 0, 2, m33506a));
        } else {
            abstractC10837eo1 = mo936P;
            abstractC10837eo12 = null;
        }
        int i9 = i7 + (abstractC10837eo12 != null ? abstractC10837eo12.f44409a : 0);
        int max3 = Math.max(max2, abstractC10837eo12 != null ? abstractC10837eo12.f44410b : 0);
        int size4 = list2.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size4) {
                obj4 = null;
                break;
            }
            obj4 = list2.get(i10);
            if (AbstractC10379bz0.m10859k(AbstractC0492HP.m3140x((InterfaceC11440iX0) obj4), "Suffix")) {
                break;
            }
            i10++;
        }
        InterfaceC11440iX0 interfaceC11440iX04 = (InterfaceC11440iX0) obj4;
        if (interfaceC11440iX04 != null) {
            i = i9;
            abstractC10837eo13 = interfaceC11440iX04.mo936P(AbstractC8158tE.m34620j(-i9, 0, 2, m33506a));
        } else {
            i = i9;
            abstractC10837eo13 = null;
        }
        int i11 = i + (abstractC10837eo13 != null ? abstractC10837eo13.f44409a : 0);
        int max4 = Math.max(max3, abstractC10837eo13 != null ? abstractC10837eo13.f44410b : 0);
        int mo1649G2 = interfaceC12584pX0.mo1649G(c13273tk1.m34738b(interfaceC12584pX0.getLayoutDirection())) + interfaceC12584pX0.mo1649G(c13273tk1.m34737a(interfaceC12584pX0.getLayoutDirection()));
        int i12 = -i11;
        int m29057b0 = AbstractC6490eM.m29057b0(c9209Kh1.f8117c, i12 - mo1649G2, -mo1649G2);
        int i13 = -mo1649G;
        long m34619i = AbstractC8158tE.m34619i(m29057b0, i13, m33506a);
        int size5 = list2.size();
        int i14 = 0;
        while (true) {
            if (i14 >= size5) {
                obj5 = null;
                break;
            }
            obj5 = list2.get(i14);
            int i15 = i14;
            int i16 = size5;
            if (AbstractC10379bz0.m10859k(AbstractC0492HP.m3140x((InterfaceC11440iX0) obj5), "Label")) {
                break;
            }
            i14 = i15 + 1;
            size5 = i16;
        }
        InterfaceC11440iX0 interfaceC11440iX05 = (InterfaceC11440iX0) obj5;
        AbstractC10837eo1 mo936P3 = interfaceC11440iX05 != null ? interfaceC11440iX05.mo936P(m34619i) : null;
        c9209Kh1.f8115a.invoke(new C12417oV1(mo936P3 != null ? AbstractC14007yB2.m36032i(mo936P3.f44409a, mo936P3.f44410b) : 0L));
        int size6 = list2.size();
        int i17 = 0;
        while (true) {
            if (i17 >= size6) {
                i2 = i13;
                obj6 = null;
                break;
            }
            obj6 = list2.get(i17);
            int i18 = size6;
            i2 = i13;
            if (AbstractC10379bz0.m10859k(AbstractC0492HP.m3140x((InterfaceC11440iX0) obj6), "Supporting")) {
                break;
            }
            i17++;
            i13 = i2;
            size6 = i18;
        }
        InterfaceC11440iX0 interfaceC11440iX06 = (InterfaceC11440iX0) obj6;
        int mo932E = interfaceC11440iX06 != null ? interfaceC11440iX06.mo932E(C7945qE.m33515j(j)) : 0;
        int max5 = Math.max((mo936P3 != null ? mo936P3.f44410b : 0) / 2, interfaceC12584pX0.mo1649G(c13273tk1.f57962b));
        long j2 = m33506a;
        long m33506a2 = C7945qE.m33506a(AbstractC8158tE.m34619i(i12, (i2 - max5) - mo932E, j), 0, 0, 0, 0, 11);
        int size7 = list2.size();
        int i19 = 0;
        while (i19 < size7) {
            InterfaceC11440iX0 interfaceC11440iX07 = (InterfaceC11440iX0) list2.get(i19);
            int i20 = size7;
            if (AbstractC10379bz0.m10859k(AbstractC0492HP.m3140x(interfaceC11440iX07), "TextField")) {
                AbstractC10837eo1 mo936P4 = interfaceC11440iX07.mo936P(m33506a2);
                long m33506a3 = C7945qE.m33506a(m33506a2, 0, 0, 0, 0, 14);
                int size8 = list2.size();
                int i21 = 0;
                while (true) {
                    if (i21 >= size8) {
                        obj7 = null;
                        break;
                    }
                    Object obj8 = list2.get(i21);
                    int i22 = size8;
                    if (AbstractC10379bz0.m10859k(AbstractC0492HP.m3140x((InterfaceC11440iX0) obj8), "Hint")) {
                        obj7 = obj8;
                        break;
                    }
                    i21++;
                    size8 = i22;
                }
                InterfaceC11440iX0 interfaceC11440iX08 = (InterfaceC11440iX0) obj7;
                AbstractC10837eo1 mo936P5 = interfaceC11440iX08 != null ? interfaceC11440iX08.mo936P(m33506a3) : null;
                int max6 = Math.max(max4, Math.max(mo936P4.f44410b, mo936P5 != null ? mo936P5.f44410b : 0) + max5 + mo1649G);
                AbstractC10837eo1 abstractC10837eo14 = abstractC10837eo1;
                int m3652d = AbstractC9101Ih1.m3652d(abstractC10837eo1 != null ? abstractC10837eo14.f44409a : 0, mo936P2 != null ? mo936P2.f44409a : 0, abstractC10837eo12 != null ? abstractC10837eo12.f44409a : 0, abstractC10837eo13 != null ? abstractC10837eo13.f44409a : 0, mo936P4.f44409a, mo936P3 != null ? mo936P3.f44409a : 0, mo936P5 != null ? mo936P5.f44409a : 0, c9209Kh1.f8117c, j, interfaceC12584pX0.getDensity(), c9209Kh1.f8118d);
                int i23 = 0;
                AbstractC10837eo1 mo936P6 = interfaceC11440iX06 != null ? interfaceC11440iX06.mo936P(C7945qE.m33506a(AbstractC8158tE.m34620j(0, -max6, 1, j2), 0, m3652d, 0, 0, 9)) : null;
                int i24 = mo936P6 != null ? mo936P6.f44410b : 0;
                if (abstractC10837eo14 != null) {
                    i23 = abstractC10837eo14.f44410b;
                    i3 = 0;
                } else {
                    i3 = 0;
                }
                AbstractC10837eo1 abstractC10837eo15 = mo936P6;
                int m3651c = AbstractC9101Ih1.m3651c(i23, mo936P2 != null ? mo936P2.f44410b : i3, abstractC10837eo12 != null ? abstractC10837eo12.f44410b : i3, abstractC10837eo13 != null ? abstractC10837eo13.f44410b : i3, mo936P4.f44410b, mo936P3 != null ? mo936P3.f44410b : 0, mo936P5 != null ? mo936P5.f44410b : 0, mo936P6 != null ? mo936P6.f44410b : 0, c9209Kh1.f8117c, j, interfaceC12584pX0.getDensity(), c9209Kh1.f8118d);
                int i25 = m3651c - i24;
                int size9 = list.size();
                int i26 = 0;
                while (i26 < size9) {
                    InterfaceC11440iX0 interfaceC11440iX09 = (InterfaceC11440iX0) list.get(i26);
                    int i27 = m3651c;
                    AbstractC10837eo1 abstractC10837eo16 = mo936P3;
                    if (AbstractC10379bz0.m10859k(AbstractC0492HP.m3140x(interfaceC11440iX09), "Container")) {
                        return interfaceC12584pX0.mo3059R(m3652d, i27, C13157t00.f57499a, new C9155Jh1(i27, m3652d, abstractC10837eo14, mo936P2, abstractC10837eo12, abstractC10837eo13, mo936P4, abstractC10837eo16, mo936P5, interfaceC11440iX09.mo936P(AbstractC8158tE.m34611a(m3652d != Integer.MAX_VALUE ? m3652d : 0, m3652d, i25 != Integer.MAX_VALUE ? i25 : 0, i25)), abstractC10837eo15, c9209Kh1, interfaceC12584pX0));
                    }
                    m3651c = i27;
                    i26++;
                    c9209Kh1 = this;
                    mo936P4 = mo936P4;
                    abstractC10837eo15 = abstractC10837eo15;
                    abstractC10837eo13 = abstractC10837eo13;
                    mo936P3 = abstractC10837eo16;
                    mo936P5 = mo936P5;
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
            i19++;
            c9209Kh1 = this;
            j2 = j2;
            list2 = list2;
            size7 = i20;
            m33506a2 = m33506a2;
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    @Override // p000.InterfaceC12255nX0
    public final int minIntrinsicHeight(InterfaceC9728Ty0 interfaceC9728Ty0, List list, int i) {
        return m4160a(interfaceC9728Ty0, list, i, C12312nr0.f53561K);
    }

    @Override // p000.InterfaceC12255nX0
    public final int minIntrinsicWidth(InterfaceC9728Ty0 interfaceC9728Ty0, List list, int i) {
        return m4161b(interfaceC9728Ty0, list, i, C12312nr0.f53562L);
    }
}
