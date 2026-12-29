package p000;

import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class RC0 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ int f12945a;

    /* renamed from: b */
    public final TC0 f12946b;

    public /* synthetic */ RC0(TC0 tc0, int i) {
        this.f12945a = i;
        this.f12946b = tc0;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        switch (this.f12945a) {
            case 0:
                List m7483R = Uv2.m7483R(AbstractC1176Rd.m6443a(this.f12946b.f14568a.f57504e, "This member is not fully supported by Kotlin compiler, so it may be absent or have different signature in next major version", "", "WARNING"));
                return m7483R.isEmpty() ? W81.f16751c : new C1501Wd(m7483R, 0);
            default:
                return this.f12946b.f14568a.f57504e.m30009e();
        }
    }
}
