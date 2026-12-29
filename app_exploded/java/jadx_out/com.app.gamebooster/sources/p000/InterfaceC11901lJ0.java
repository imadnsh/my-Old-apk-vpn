package p000;

/* renamed from: lJ0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public interface InterfaceC11901lJ0 extends InterfaceC10876f11 {
    default int maxIntrinsicHeight(InterfaceC9728Ty0 interfaceC9728Ty0, InterfaceC9674Sy0 interfaceC9674Sy0, int i) {
        return mo36436measure3p2s80s(new C11358hz0(interfaceC9728Ty0, interfaceC9728Ty0.getLayoutDirection()), new C0491HO(interfaceC9674Sy0, BX0.f1127b, CX0.f1982b, 1), AbstractC8158tE.m34612b(i, 0, 13)).getHeight();
    }

    default int maxIntrinsicWidth(InterfaceC9728Ty0 interfaceC9728Ty0, InterfaceC9674Sy0 interfaceC9674Sy0, int i) {
        return mo36436measure3p2s80s(new C11358hz0(interfaceC9728Ty0, interfaceC9728Ty0.getLayoutDirection()), new C0491HO(interfaceC9674Sy0, BX0.f1127b, CX0.f1981a, 1), AbstractC8158tE.m34612b(0, i, 7)).getWidth();
    }

    /* renamed from: measure-3p2s80s */
    InterfaceC12420oX0 mo36436measure3p2s80s(InterfaceC12584pX0 interfaceC12584pX0, InterfaceC11440iX0 interfaceC11440iX0, long j);

    default int minIntrinsicHeight(InterfaceC9728Ty0 interfaceC9728Ty0, InterfaceC9674Sy0 interfaceC9674Sy0, int i) {
        return mo36436measure3p2s80s(new C11358hz0(interfaceC9728Ty0, interfaceC9728Ty0.getLayoutDirection()), new C0491HO(interfaceC9674Sy0, BX0.f1126a, CX0.f1982b, 1), AbstractC8158tE.m34612b(i, 0, 13)).getHeight();
    }

    default int minIntrinsicWidth(InterfaceC9728Ty0 interfaceC9728Ty0, InterfaceC9674Sy0 interfaceC9674Sy0, int i) {
        return mo36436measure3p2s80s(new C11358hz0(interfaceC9728Ty0, interfaceC9728Ty0.getLayoutDirection()), new C0491HO(interfaceC9674Sy0, BX0.f1126a, CX0.f1981a, 1), AbstractC8158tE.m34612b(0, i, 7)).getWidth();
    }
}
