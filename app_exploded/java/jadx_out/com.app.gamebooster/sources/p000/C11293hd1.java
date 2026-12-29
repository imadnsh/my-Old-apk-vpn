package p000;

import java.util.ArrayList;

/* renamed from: hd1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C11293hd1 extends EI0 implements InterfaceC13254te0 {

    /* renamed from: i */
    public final /* synthetic */ C10641dd1 f46415i;

    /* renamed from: j */
    public final /* synthetic */ EnumC10477cd1 f46416j;

    /* renamed from: k */
    public final /* synthetic */ C11430iS0 f46417k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11293hd1(C10641dd1 c10641dd1, EnumC10477cd1 enumC10477cd1, C11430iS0 c11430iS0) {
        super(0);
        this.f46415i = c10641dd1;
        this.f46416j = enumC10477cd1;
        this.f46417k = c11430iS0;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        C10641dd1 c10641dd1 = this.f46415i;
        InterfaceC11322hn0 interfaceC11322hn0 = c10641dd1.f43488g;
        ArrayList arrayList = c10641dd1.f43489h;
        int i = c10641dd1.f43490i;
        int i2 = c10641dd1.f43485d;
        EnumC10477cd1 enumC10477cd1 = this.f46416j;
        if (i >= i2) {
            return "dropped " + enumC10477cd1.m11072c() + ", per-process cap of " + i2 + " reached";
        }
        C11430iS0 c11430iS0 = this.f46417k;
        if (interfaceC11322hn0 != null) {
            c10641dd1.f43490i = i + 1;
            AbstractC13263th0.m34687G(c10641dd1.f43486e, null, null, new C11130gd1(Uv2.m7483R(c11430iS0), interfaceC11322hn0, c10641dd1, null), 3);
            return null;
        }
        if (arrayList.size() >= c10641dd1.f43484c) {
            return "dropped " + enumC10477cd1.m11072c() + ", pre-attach queue is full";
        }
        c10641dd1.f43490i++;
        arrayList.add(c11430iS0);
        return "queued " + enumC10477cd1.m11072c() + " until remote telemetry is attached";
    }
}
