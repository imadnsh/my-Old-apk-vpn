package p000;

/* renamed from: nJ0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public interface InterfaceC12227nJ0 extends InterfaceC0620JQ {
    default int maxIntrinsicHeight(InterfaceC9728Ty0 interfaceC9728Ty0, InterfaceC9674Sy0 interfaceC9674Sy0, int i) {
        return mo36419measure3p2s80s(new C11358hz0(interfaceC9728Ty0, interfaceC9728Ty0.getLayoutDirection()), new C0491HO(interfaceC9674Sy0, EnumC12367o91.f53786b, EnumC12533p91.f54611b, 2), AbstractC8158tE.m34612b(i, 0, 13)).getHeight();
    }

    default int maxIntrinsicWidth(InterfaceC9728Ty0 interfaceC9728Ty0, InterfaceC9674Sy0 interfaceC9674Sy0, int i) {
        return mo36419measure3p2s80s(new C11358hz0(interfaceC9728Ty0, interfaceC9728Ty0.getLayoutDirection()), new C0491HO(interfaceC9674Sy0, EnumC12367o91.f53786b, EnumC12533p91.f54610a, 2), AbstractC8158tE.m34612b(0, i, 7)).getWidth();
    }

    /* renamed from: measure-3p2s80s */
    InterfaceC12420oX0 mo36419measure3p2s80s(InterfaceC12584pX0 interfaceC12584pX0, InterfaceC11440iX0 interfaceC11440iX0, long j);

    default int minIntrinsicHeight(InterfaceC9728Ty0 interfaceC9728Ty0, InterfaceC9674Sy0 interfaceC9674Sy0, int i) {
        return mo36419measure3p2s80s(new C11358hz0(interfaceC9728Ty0, interfaceC9728Ty0.getLayoutDirection()), new C0491HO(interfaceC9674Sy0, EnumC12367o91.f53785a, EnumC12533p91.f54611b, 2), AbstractC8158tE.m34612b(i, 0, 13)).getHeight();
    }

    default int minIntrinsicWidth(InterfaceC9728Ty0 interfaceC9728Ty0, InterfaceC9674Sy0 interfaceC9674Sy0, int i) {
        return mo36419measure3p2s80s(new C11358hz0(interfaceC9728Ty0, interfaceC9728Ty0.getLayoutDirection()), new C0491HO(interfaceC9674Sy0, EnumC12367o91.f53785a, EnumC12533p91.f54610a, 2), AbstractC8158tE.m34612b(0, i, 7)).getWidth();
    }
}
