package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class Qr2 extends C0305Ee {

    /* renamed from: e */
    public final /* synthetic */ int f12734e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Qr2(String str, String str2, int i) {
        super(str, str2, 2);
        this.f12734e = i;
    }

    @Override // p000.AbstractC0370Fe
    /* renamed from: b */
    public final boolean mo2325b() {
        switch (this.f12734e) {
            case 0:
                if (!super.mo2325b() || !Or2.m5410b("MULTI_PROCESS")) {
                    return false;
                }
                boolean z = Mr2.f9699a;
                if (Rr2.f13402e.mo2325b()) {
                    return Tr2.f15032a.getStatics().isMultiProcessEnabled();
                }
                throw Rr2.m6480a();
            default:
                if (Or2.m5410b("MULTI_PROFILE")) {
                    return super.mo2325b();
                }
                return false;
        }
    }
}
