package p000;

import androidx.appcompat.app.AppCompatActivity;

/* renamed from: U4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1333U4 {

    /* renamed from: a */
    public final /* synthetic */ C7770nu f15163a;

    /* renamed from: b */
    public final /* synthetic */ InterfaceC1177Re f15164b;

    /* renamed from: c */
    public final /* synthetic */ C9568Qz0 f15165c;

    public C1333U4(C7770nu c7770nu, InterfaceC1177Re interfaceC1177Re, C9568Qz0 c9568Qz0) {
        this.f15163a = c7770nu;
        this.f15164b = interfaceC1177Re;
        this.f15165c = c9568Qz0;
    }

    /* renamed from: a */
    public final void m7224a(AppCompatActivity appCompatActivity) {
        Object m34972o;
        C7770nu c7770nu = this.f15163a;
        if (c7770nu.isActive()) {
            this.f15164b.mo6138e(this);
            try {
                ((C6773ig) this.f15165c.f12837a).m30362k(appCompatActivity);
                m34972o = Ti2.f14964a;
            } catch (Throwable th) {
                m34972o = AbstractC13426uh0.m34972o(th);
            }
            c7770nu.resumeWith(m34972o);
        }
    }
}
