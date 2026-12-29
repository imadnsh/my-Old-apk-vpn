package p000;

import androidx.compose.p003ui.input.pointer.PointerInputEventHandler;

/* renamed from: a82, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C10082a82 implements PointerInputEventHandler {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC1218SG f19853a;

    /* renamed from: b */
    public final /* synthetic */ V31 f19854b;

    /* renamed from: c */
    public final /* synthetic */ InterfaceC13004s31 f19855c;

    /* renamed from: d */
    public final /* synthetic */ V31 f19856d;

    public C10082a82(InterfaceC1218SG interfaceC1218SG, V31 v31, InterfaceC13004s31 interfaceC13004s31, V31 v312) {
        this.f19853a = interfaceC1218SG;
        this.f19854b = v31;
        this.f19855c = interfaceC13004s31;
        this.f19856d = v312;
    }

    @Override // androidx.compose.p003ui.input.pointer.PointerInputEventHandler
    public final Object invoke(InterfaceC9981Yp1 interfaceC9981Yp1, InterfaceC8489yF interfaceC8489yF) {
        Z72 z72 = new Z72(this.f19853a, this.f19854b, this.f19855c, null);
        C2026cb c2026cb = new C2026cb(this.f19856d, 7);
        C8241uW c8241uW = AbstractC10402c62.f22264a;
        Object m8934m = AbstractC1676ZI.m8934m(new L52(interfaceC9981Yp1, z72, c2026cb, new C8851Dr1(interfaceC9981Yp1), null), interfaceC8489yF);
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        Ti2 ti2 = Ti2.f14964a;
        if (m8934m != enumC1281TG) {
            m8934m = ti2;
        }
        return m8934m == enumC1281TG ? m8934m : ti2;
    }
}
