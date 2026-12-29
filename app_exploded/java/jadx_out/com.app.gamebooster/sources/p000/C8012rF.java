package p000;

/* renamed from: rF */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class C8012rF implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ int f56025a;

    /* renamed from: b */
    public final /* synthetic */ boolean f56026b;

    /* renamed from: c */
    public final /* synthetic */ Object f56027c;

    public /* synthetic */ C8012rF(boolean z, Object obj, int i) {
        this.f56025a = i;
        this.f56026b = z;
        this.f56027c = obj;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        S31 m5924i;
        switch (this.f56025a) {
            case 0:
                InterfaceC13254te0 interfaceC13254te0 = (InterfaceC13254te0) this.f56027c;
                if (this.f56026b) {
                    interfaceC13254te0.invoke();
                }
                return Ti2.f14964a;
            default:
                C1078Q9 c1078q9 = (C1078Q9) this.f56027c;
                boolean z = this.f56026b;
                Ti2 ti2 = Ti2.f14964a;
                if (z && (m5924i = c1078q9.m5924i()) != null) {
                    ((C12577pT1) m5924i).mo6630b(ti2);
                }
                return ti2;
        }
    }
}
