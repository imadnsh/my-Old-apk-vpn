package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: UU */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1359UU extends AbstractC10579dB0 {

    /* renamed from: e */
    public final /* synthetic */ int f15461e;

    /* renamed from: f */
    public final Object f15462f;

    public /* synthetic */ C1359UU(Object obj, int i) {
        this.f15461e = i;
        this.f15462f = obj;
    }

    @Override // p000.AbstractC10579dB0
    /* renamed from: i */
    public final boolean mo7316i() {
        switch (this.f15461e) {
        }
        return false;
    }

    @Override // p000.AbstractC10579dB0
    /* renamed from: j */
    public final void mo7317j(Throwable th) {
        switch (this.f15461e) {
            case 0:
                ((InterfaceC1167RU) this.f15462f).dispose();
                break;
            case 1:
                ((Function1) this.f15462f).invoke(th);
                break;
            default:
                C11231hB0 c11231hB0 = (C11231hB0) this.f15462f;
                Object obj = C12209nB0.f53001a.get(m28791h());
                if (!(obj instanceof C1339UA)) {
                    c11231hB0.resumeWith(AbstractC0677K8.m4006C0(obj));
                    break;
                } else {
                    c11231hB0.resumeWith(AbstractC13426uh0.m34972o(((C1339UA) obj).f15266a));
                    break;
                }
        }
    }
}
