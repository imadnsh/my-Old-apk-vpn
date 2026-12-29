package p000;

/* renamed from: u0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8209u0 extends AbstractC7759nm {

    /* renamed from: a */
    public final /* synthetic */ String f58133a;

    /* renamed from: b */
    public final /* synthetic */ boolean f58134b;

    /* renamed from: c */
    public final /* synthetic */ AbstractC8341w0 f58135c;

    public C8209u0(AbstractC8341w0 abstractC8341w0, String str, boolean z) {
        this.f58135c = abstractC8341w0;
        this.f58133a = str;
        this.f58134b = z;
    }

    @Override // p000.AbstractC7759nm, p000.InterfaceC0487HK
    /* renamed from: a */
    public final void mo3050a(InterfaceC0890NJ interfaceC0890NJ) {
        AbstractC8140t0 abstractC8140t0 = (AbstractC8140t0) interfaceC0890NJ;
        boolean m34533f = abstractC8140t0.m34533f();
        float m34531d = abstractC8140t0.m34531d();
        String str = this.f58133a;
        AbstractC8341w0 abstractC8341w0 = this.f58135c;
        if (!abstractC8341w0.m35265g(str, abstractC8140t0)) {
            abstractC8341w0.m35266h("ignore_old_datasource @ onProgress", null);
            abstractC8140t0.close();
        } else {
            if (m34533f) {
                return;
            }
            C10014Zf0 c10014Zf0 = abstractC8341w0.f59449f;
            K50 k50 = c10014Zf0.f19475e;
            if (k50.m3961d(3) == null) {
                return;
            }
            k50.f7625r++;
            c10014Zf0.m9033i(m34531d);
            k50.m3959a();
        }
    }

    @Override // p000.AbstractC7759nm
    /* renamed from: d */
    public final void mo16839d(InterfaceC0890NJ interfaceC0890NJ) {
        AbstractC8140t0 abstractC8140t0 = (AbstractC8140t0) interfaceC0890NJ;
        this.f58135c.m35269k(this.f58133a, abstractC8140t0, abstractC8140t0.m34530c(), true);
    }

    @Override // p000.AbstractC7759nm
    /* renamed from: e */
    public final void mo16840e(AbstractC8140t0 abstractC8140t0) {
        boolean m34533f = abstractC8140t0.m34533f();
        float m34531d = abstractC8140t0.m34531d();
        Object result = abstractC8140t0.getResult();
        AbstractC8341w0 abstractC8341w0 = this.f58135c;
        if (result != null) {
            abstractC8341w0.m35270l(this.f58133a, abstractC8140t0, result, m34531d, m34533f, this.f58134b, false);
        } else if (m34533f) {
            abstractC8341w0.m35269k(this.f58133a, abstractC8140t0, new NullPointerException(), true);
        }
    }
}
