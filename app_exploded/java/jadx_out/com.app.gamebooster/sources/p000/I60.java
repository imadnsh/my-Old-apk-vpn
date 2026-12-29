package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class I60 implements InterfaceC11213h50 {
    @Override // p000.InterfaceC11213h50
    /* renamed from: a */
    public final int mo1718a() {
        return 3;
    }

    @Override // p000.InterfaceC11213h50
    /* renamed from: b */
    public final int mo1719b(InterfaceC7564kt interfaceC7564kt, InterfaceC7564kt interfaceC7564kt2, InterfaceC6464dx interfaceC6464dx) {
        AbstractC10379bz0.m10865q(interfaceC7564kt, "superDescriptor");
        AbstractC10379bz0.m10865q(interfaceC7564kt2, "subDescriptor");
        if (!(interfaceC7564kt2 instanceof InterfaceC14276zt1) || !(interfaceC7564kt instanceof InterfaceC14276zt1)) {
            return 3;
        }
        InterfaceC14276zt1 interfaceC14276zt1 = (InterfaceC14276zt1) interfaceC7564kt2;
        InterfaceC14276zt1 interfaceC14276zt12 = (InterfaceC14276zt1) interfaceC7564kt;
        if (!AbstractC10379bz0.m10859k(interfaceC14276zt1.getName(), interfaceC14276zt12.getName())) {
            return 3;
        }
        if (C90.m1065Q(interfaceC14276zt1) && C90.m1065Q(interfaceC14276zt12)) {
            return 1;
        }
        return (C90.m1065Q(interfaceC14276zt1) || C90.m1065Q(interfaceC14276zt12)) ? 2 : 3;
    }
}
