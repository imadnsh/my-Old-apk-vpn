package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: Mq */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0859Mq extends AbstractC8121sl {

    /* renamed from: a */
    public C7770nu f9677a;

    /* renamed from: b */
    public Function1 f9678b;

    @Override // p000.AbstractC8121sl
    /* renamed from: a */
    public final void mo4827a() {
        this.f9678b = null;
        this.f9677a = null;
    }

    @Override // p000.AbstractC8121sl
    /* renamed from: b */
    public final void mo4828b(Throwable th) {
        C7770nu c7770nu = this.f9677a;
        if (c7770nu != null) {
            c7770nu.resumeWith(AbstractC13426uh0.m34972o(th));
        }
    }
}
