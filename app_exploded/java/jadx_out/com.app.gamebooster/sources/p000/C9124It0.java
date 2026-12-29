package p000;

/* renamed from: It0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9124It0 extends EI0 implements InterfaceC13254te0 {

    /* renamed from: i */
    public final /* synthetic */ C9502Pt0 f6670i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9124It0(C9502Pt0 c9502Pt0) {
        super(0);
        this.f6670i = c9502Pt0;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        C9502Pt0 c9502Pt0 = this.f6670i;
        InterfaceC11817kp0 interfaceC11817kp0 = c9502Pt0.f11981r;
        long currentTimeMillis = System.currentTimeMillis();
        C14039yR1 c14039yR1 = ((HR1) c9502Pt0.f11965b).f5782f;
        return Long.valueOf(currentTimeMillis - (c14039yR1 != null ? c14039yR1.getStartTime() : System.currentTimeMillis()));
    }
}
