package p000;

/* renamed from: fV0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class C10947fV0 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ int f45003a;

    /* renamed from: b */
    public final /* synthetic */ C11273hV0 f45004b;

    public /* synthetic */ C10947fV0(C11273hV0 c11273hV0, int i) {
        this.f45003a = i;
        this.f45004b = c11273hV0;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        switch (this.f45003a) {
            case 0:
                this.f45004b.m30070t0();
                return Ti2.f14964a;
            case 1:
                return new C13089sd1(this.f45004b.f46323i);
            default:
                YI0 yi0 = (YI0) this.f45004b.f46321g.getValue();
                return new C13089sd1(yi0 != null ? yi0.mo8551W(0L) : 9205357640488583168L);
        }
    }
}
