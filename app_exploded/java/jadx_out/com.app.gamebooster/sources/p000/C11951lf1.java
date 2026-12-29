package p000;

import java.util.List;

/* renamed from: lf1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C11951lf1 extends S80 {

    /* renamed from: d */
    public static final C11951lf1 f51701d = new C11951lf1(0, 2, 1);

    @Override // p000.S80
    /* renamed from: c */
    public final void mo263c(C0997Ow c0997Ow, InterfaceC8521yh interfaceC8521yh, C11602jW1 c11602jW1, C13366uG1 c13366uG1, InterfaceC9691Tf1 interfaceC9691Tf1) {
        int i = ((C8862Dx0) c0997Ow.m5449f(0)).f3025a;
        List list = (List) c0997Ow.m5449f(1);
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = list.get(i2);
            int i3 = i + i2;
            interfaceC8521yh.mo247m(i3, obj);
            interfaceC8521yh.mo242f(i3, obj);
        }
    }
}
