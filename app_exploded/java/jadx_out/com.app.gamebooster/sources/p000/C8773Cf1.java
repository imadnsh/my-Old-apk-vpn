package p000;

import java.util.Set;

/* renamed from: Cf1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C8773Cf1 extends S80 {

    /* renamed from: d */
    public static final C8773Cf1 f2126d = new C8773Cf1(0, 1, 1);

    @Override // p000.S80
    /* renamed from: c */
    public final void mo263c(C0997Ow c0997Ow, InterfaceC8521yh interfaceC8521yh, C11602jW1 c11602jW1, C13366uG1 c13366uG1, InterfaceC9691Tf1 interfaceC9691Tf1) {
        ND1 nd1 = (ND1) c0997Ow.m5449f(0);
        Set set = c13366uG1.f58316a;
        if (set == null) {
            return;
        }
        C9597Rm1 c9597Rm1 = new C9597Rm1(set);
        O31 o31 = c13366uG1.f58324i;
        if (o31 == null) {
            long[] jArr = XL1.f17624a;
            o31 = new O31();
            c13366uG1.f58324i = o31;
        }
        o31.m5141m(nd1, c9597Rm1);
        c13366uG1.f58320e.m8107b(new C13692wG1(c9597Rm1, -1));
    }
}
