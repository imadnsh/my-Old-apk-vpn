package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class Rd2 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ int f13267a;

    /* renamed from: b */
    public final /* synthetic */ C10645de2 f13268b;

    public /* synthetic */ Rd2(C10645de2 c10645de2, int i) {
        this.f13267a = i;
        this.f13268b = c10645de2;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        switch (this.f13267a) {
            case 0:
                C10645de2 c10645de2 = this.f13268b;
                return Boolean.valueOf((AbstractC10379bz0.m10859k(c10645de2.f43504d.getValue(), c10645de2.m28847c()) && c10645de2.f43507g.m4778h() == Long.MIN_VALUE && !((Boolean) c10645de2.f43508h.getValue()).booleanValue()) ? false : true);
            default:
                return Long.valueOf(this.f13268b.m28846b());
        }
    }
}
