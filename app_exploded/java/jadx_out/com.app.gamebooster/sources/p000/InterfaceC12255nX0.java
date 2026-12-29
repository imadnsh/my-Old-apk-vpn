package p000;

import java.util.ArrayList;
import java.util.List;

/* renamed from: nX0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public interface InterfaceC12255nX0 {
    default int maxIntrinsicHeight(InterfaceC9728Ty0 interfaceC9728Ty0, List list, int i) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(new C0491HO((InterfaceC9674Sy0) list.get(i2), EnumC9782Uy0.f15897b, EnumC9998Yy0.f18934b, 0));
        }
        return mo36418measure3p2s80s(new C11358hz0(interfaceC9728Ty0, interfaceC9728Ty0.getLayoutDirection()), arrayList, AbstractC8158tE.m34612b(i, 0, 13)).getHeight();
    }

    default int maxIntrinsicWidth(InterfaceC9728Ty0 interfaceC9728Ty0, List list, int i) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(new C0491HO((InterfaceC9674Sy0) list.get(i2), EnumC9782Uy0.f15897b, EnumC9998Yy0.f18933a, 0));
        }
        return mo36418measure3p2s80s(new C11358hz0(interfaceC9728Ty0, interfaceC9728Ty0.getLayoutDirection()), arrayList, AbstractC8158tE.m34612b(0, i, 7)).getWidth();
    }

    /* renamed from: measure-3p2s80s */
    InterfaceC12420oX0 mo36418measure3p2s80s(InterfaceC12584pX0 interfaceC12584pX0, List list, long j);

    default int minIntrinsicHeight(InterfaceC9728Ty0 interfaceC9728Ty0, List list, int i) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(new C0491HO((InterfaceC9674Sy0) list.get(i2), EnumC9782Uy0.f15896a, EnumC9998Yy0.f18934b, 0));
        }
        return mo36418measure3p2s80s(new C11358hz0(interfaceC9728Ty0, interfaceC9728Ty0.getLayoutDirection()), arrayList, AbstractC8158tE.m34612b(i, 0, 13)).getHeight();
    }

    default int minIntrinsicWidth(InterfaceC9728Ty0 interfaceC9728Ty0, List list, int i) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(new C0491HO((InterfaceC9674Sy0) list.get(i2), EnumC9782Uy0.f15896a, EnumC9998Yy0.f18933a, 0));
        }
        return mo36418measure3p2s80s(new C11358hz0(interfaceC9728Ty0, interfaceC9728Ty0.getLayoutDirection()), arrayList, AbstractC8158tE.m34612b(0, i, 7)).getWidth();
    }
}
