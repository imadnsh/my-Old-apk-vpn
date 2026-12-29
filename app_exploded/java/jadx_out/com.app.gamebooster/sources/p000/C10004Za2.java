package p000;

import java.util.ArrayList;
import java.util.List;

/* renamed from: Za2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C10004Za2 implements InterfaceC12255nX0 {

    /* renamed from: a */
    public final /* synthetic */ float f19416a;

    public C10004Za2(float f) {
        this.f19416a = f;
    }

    @Override // p000.InterfaceC12255nX0
    /* renamed from: measure-3p2s80s */
    public final InterfaceC12420oX0 mo36418measure3p2s80s(InterfaceC12584pX0 interfaceC12584pX0, List list, long j) {
        EnumC11086gJ0 enumC11086gJ0;
        EnumC11086gJ0 enumC11086gJ02;
        Object obj;
        Object obj2;
        float mo1656f0 = interfaceC12584pX0.mo1656f0(this.f19416a);
        int i = 0;
        long m33506a = C7945qE.m33506a(j, 0, 0, 0, 0, 10);
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        int i2 = 0;
        while (true) {
            enumC11086gJ0 = EnumC11086gJ0.f45506b;
            enumC11086gJ02 = EnumC11086gJ0.f45505a;
            if (i2 >= size) {
                break;
            }
            Object obj3 = list.get(i2);
            InterfaceC11440iX0 interfaceC11440iX0 = (InterfaceC11440iX0) obj3;
            if (AbstractC0492HP.m3140x(interfaceC11440iX0) != enumC11086gJ02 && AbstractC0492HP.m3140x(interfaceC11440iX0) != enumC11086gJ0) {
                arrayList.add(obj3);
            }
            i2++;
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i3 = 0; i3 < size2; i3++) {
            arrayList2.add(((InterfaceC11440iX0) arrayList.get(i3)).mo936P(m33506a));
        }
        int size3 = list.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size3) {
                obj = null;
                break;
            }
            obj = list.get(i4);
            if (AbstractC0492HP.m3140x((InterfaceC11440iX0) obj) == enumC11086gJ02) {
                break;
            }
            i4++;
        }
        InterfaceC11440iX0 interfaceC11440iX02 = (InterfaceC11440iX0) obj;
        int size4 = list.size();
        while (true) {
            if (i >= size4) {
                obj2 = null;
                break;
            }
            obj2 = list.get(i);
            if (AbstractC0492HP.m3140x((InterfaceC11440iX0) obj2) == enumC11086gJ0) {
                break;
            }
            i++;
        }
        InterfaceC11440iX0 interfaceC11440iX03 = (InterfaceC11440iX0) obj2;
        return interfaceC12584pX0.mo3059R(C7945qE.m33515j(j), C7945qE.m33514i(j), C13157t00.f57499a, new C9950Ya2(interfaceC11440iX02 != null ? interfaceC11440iX02.mo936P(m33506a) : null, arrayList2, interfaceC11440iX03 != null ? interfaceC11440iX03.mo936P(m33506a) : null, j, mo1656f0, 6.2831855f / arrayList2.size()));
    }
}
