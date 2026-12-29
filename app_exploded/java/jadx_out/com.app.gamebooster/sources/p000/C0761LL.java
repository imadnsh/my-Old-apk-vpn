package p000;

/* renamed from: LL */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0761LL extends EI0 implements InterfaceC13254te0 {

    /* renamed from: i */
    public final /* synthetic */ int f8632i;

    /* renamed from: j */
    public final /* synthetic */ HK0 f8633j;

    /* renamed from: k */
    public final /* synthetic */ InterfaceC1218SG f8634k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0761LL(HK0 hk0, InterfaceC1218SG interfaceC1218SG, int i) {
        super(0);
        this.f8632i = i;
        this.f8633j = hk0;
        this.f8634k = interfaceC1218SG;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        boolean z;
        boolean z2;
        switch (this.f8632i) {
            case 0:
                HK0 hk0 = this.f8633j;
                if (hk0.mo3055d()) {
                    AbstractC13263th0.m34687G(this.f8634k, null, null, new C0690KL(hk0, null), 3);
                    z = true;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            default:
                HK0 hk02 = this.f8633j;
                if (hk02.mo3054c()) {
                    AbstractC13263th0.m34687G(this.f8634k, null, null, new C0828ML(hk02, null), 3);
                    z2 = true;
                } else {
                    z2 = false;
                }
                return Boolean.valueOf(z2);
        }
    }
}
