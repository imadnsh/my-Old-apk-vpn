package p000;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

/* renamed from: i9 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6741i9 implements InterfaceC12255nX0 {

    /* renamed from: b */
    public static final C6741i9 f46934b = new C6741i9(0);

    /* renamed from: c */
    public static final C6741i9 f46935c = new C6741i9(1);

    /* renamed from: d */
    public static final C6741i9 f46936d = new C6741i9(2);

    /* renamed from: e */
    public static final C6741i9 f46937e = new C6741i9(3);

    /* renamed from: f */
    public static final C6741i9 f46938f = new C6741i9(4);

    /* renamed from: g */
    public static final C0301Eb f46939g = new C0301Eb(29);

    /* renamed from: h */
    public static final C6741i9 f46940h = new C6741i9(5);

    /* renamed from: i */
    public static final C6741i9 f46941i = new C6741i9(6);

    /* renamed from: j */
    public static final C6741i9 f46942j = new C6741i9(7);

    /* renamed from: k */
    public static final C6741i9 f46943k = new C6741i9(8);

    /* renamed from: l */
    public static final C6741i9 f46944l = new C6741i9(9);

    /* renamed from: a */
    public final /* synthetic */ int f46945a;

    public /* synthetic */ C6741i9(int i) {
        this.f46945a = i;
    }

    @Override // p000.InterfaceC12255nX0
    /* renamed from: measure-3p2s80s */
    public final InterfaceC12420oX0 mo36418measure3p2s80s(InterfaceC12584pX0 interfaceC12584pX0, List list, long j) {
        switch (this.f46945a) {
            case 0:
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                int i = 0;
                int i2 = 0;
                for (int i3 = 0; i3 < size; i3++) {
                    AbstractC10837eo1 mo936P = ((InterfaceC11440iX0) list.get(i3)).mo936P(j);
                    i = Math.max(i, mo936P.f44409a);
                    i2 = Math.max(i2, mo936P.f44410b);
                    arrayList.add(mo936P);
                }
                if (list.isEmpty()) {
                    i = C7945qE.m33515j(j);
                    i2 = C7945qE.m33514i(j);
                }
                return interfaceC12584pX0.mo3059R(i, i2, C13157t00.f57499a, new C6675h9(0, arrayList));
            case 1:
                int size2 = list.size();
                C13157t00 c13157t00 = C13157t00.f57499a;
                if (size2 == 0) {
                    return interfaceC12584pX0.mo3059R(0, 0, c13157t00, C6734i3.f46809s);
                }
                if (size2 == 1) {
                    AbstractC10837eo1 mo936P2 = ((InterfaceC11440iX0) list.get(0)).mo936P(j);
                    return interfaceC12584pX0.mo3059R(mo936P2.f44409a, mo936P2.f44410b, c13157t00, new C7515k8(mo936P2, 1));
                }
                ArrayList arrayList2 = new ArrayList(list.size());
                int size3 = list.size();
                int i4 = 0;
                int i5 = 0;
                for (int i6 = 0; i6 < size3; i6++) {
                    AbstractC10837eo1 mo936P3 = ((InterfaceC11440iX0) list.get(i6)).mo936P(j);
                    i4 = Math.max(i4, mo936P3.f44409a);
                    i5 = Math.max(i5, mo936P3.f44410b);
                    arrayList2.add(mo936P3);
                }
                return interfaceC12584pX0.mo3059R(i4, i5, c13157t00, new C6675h9(1, arrayList2));
            case 2:
                ArrayList arrayList3 = new ArrayList(list.size());
                int size4 = list.size();
                for (int i7 = 0; i7 < size4; i7++) {
                    arrayList3.add(((InterfaceC11440iX0) list.get(i7)).mo936P(j));
                }
                return interfaceC12584pX0.mo3059R(C7945qE.m33513h(j), C7945qE.m33512g(j), C13157t00.f57499a, new C8582zd(0, arrayList3));
            case 3:
                return interfaceC12584pX0.mo3059R(C7945qE.m33515j(j), C7945qE.m33514i(j), C13157t00.f57499a, new C0301Eb(29));
            case 4:
                return interfaceC12584pX0.mo3059R(C7945qE.m33513h(j), C7945qE.m33512g(j), C13157t00.f57499a, f46939g);
            case 5:
                return interfaceC12584pX0.mo3059R(C7945qE.m33515j(j), C7945qE.m33514i(j), C13157t00.f57499a, new C0301Eb(29));
            case 6:
                ArrayList arrayList4 = new ArrayList(list.size());
                int size5 = list.size();
                int i8 = 0;
                int i9 = 0;
                for (int i10 = 0; i10 < size5; i10++) {
                    AbstractC10837eo1 mo936P4 = ((InterfaceC11440iX0) list.get(i10)).mo936P(j);
                    i8 = Math.max(i8, mo936P4.f44409a);
                    i9 = Math.max(i9, mo936P4.f44410b);
                    arrayList4.add(mo936P4);
                }
                return interfaceC12584pX0.mo3059R(i8, i9, C13157t00.f57499a, new C8582zd(2, arrayList4));
            case 7:
                return interfaceC12584pX0.mo3059R(C7945qE.m33511f(j) ? C7945qE.m33513h(j) : 0, C7945qE.m33510e(j) ? C7945qE.m33512g(j) : 0, C13157t00.f57499a, new C0301Eb(29));
            case 8:
                int size6 = list.size();
                for (int i11 = 0; i11 < size6; i11++) {
                    InterfaceC11440iX0 interfaceC11440iX0 = (InterfaceC11440iX0) list.get(i11);
                    if (AbstractC10379bz0.m10859k(AbstractC0492HP.m3140x(interfaceC11440iX0), "Spacer")) {
                        AbstractC10837eo1 mo936P5 = interfaceC11440iX0.mo936P(C7945qE.m33506a(j, 0, interfaceC12584pX0.mo1649G(AbstractC8657Ab2.f348g), 0, 0, 12));
                        ArrayList arrayList5 = new ArrayList(list.size());
                        int size7 = list.size();
                        for (int i12 = 0; i12 < size7; i12++) {
                            Object obj = list.get(i12);
                            if (!AbstractC10379bz0.m10859k(AbstractC0492HP.m3140x((InterfaceC11440iX0) obj), "Spacer")) {
                                arrayList5.add(obj);
                            }
                        }
                        ArrayList arrayList6 = new ArrayList(arrayList5.size());
                        int size8 = arrayList5.size();
                        for (int i13 = 0; i13 < size8; i13++) {
                            arrayList6.add(((InterfaceC11440iX0) arrayList5.get(i13)).mo936P(C7945qE.m33506a(j, 0, C7945qE.m33513h(j) / 2, 0, 0, 12)));
                        }
                        return interfaceC12584pX0.mo3059R(C7945qE.m33513h(j), C7945qE.m33512g(j), C13157t00.f57499a, new C12266nb2(arrayList6, mo936P5, 0));
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            default:
                int size9 = list.size();
                for (int i14 = 0; i14 < size9; i14++) {
                    InterfaceC11440iX0 interfaceC11440iX02 = (InterfaceC11440iX0) list.get(i14);
                    if (AbstractC10379bz0.m10859k(AbstractC0492HP.m3140x(interfaceC11440iX02), "Spacer")) {
                        AbstractC10837eo1 mo936P6 = interfaceC11440iX02.mo936P(C7945qE.m33506a(j, 0, 0, 0, interfaceC12584pX0.mo1649G(AbstractC8657Ab2.f348g), 3));
                        ArrayList arrayList7 = new ArrayList(list.size());
                        int size10 = list.size();
                        for (int i15 = 0; i15 < size10; i15++) {
                            Object obj2 = list.get(i15);
                            if (!AbstractC10379bz0.m10859k(AbstractC0492HP.m3140x((InterfaceC11440iX0) obj2), "Spacer")) {
                                arrayList7.add(obj2);
                            }
                        }
                        ArrayList arrayList8 = new ArrayList(arrayList7.size());
                        int size11 = arrayList7.size();
                        for (int i16 = 0; i16 < size11; i16++) {
                            arrayList8.add(((InterfaceC11440iX0) arrayList7.get(i16)).mo936P(C7945qE.m33506a(j, 0, 0, 0, C7945qE.m33512g(j) / 2, 3)));
                        }
                        return interfaceC12584pX0.mo3059R(C7945qE.m33513h(j), C7945qE.m33512g(j), C13157t00.f57499a, new C12266nb2(arrayList8, mo936P6, 1));
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
    }
}
