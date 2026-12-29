package p000;

import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class TY0 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final VY0 f14787a;

    /* renamed from: b */
    public final boolean f14788b;

    /* renamed from: c */
    public final C13140su1 f14789c;

    public TY0(VY0 vy0, boolean z, C13140su1 c13140su1) {
        this.f14787a = vy0;
        this.f14788b = z;
        this.f14789c = c13140su1;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        List list;
        VY0 vy0 = this.f14787a;
        BL0 bl0 = vy0.f16319a;
        InterfaceC7602lM interfaceC7602lM = (InterfaceC7602lM) bl0.f989c;
        InterfaceC0107Bd interfaceC0107Bd = (InterfaceC0107Bd) ((C0834MR) bl0.f987a).f9338e;
        AbstractC0392G m7665a = vy0.m7665a(interfaceC7602lM);
        if (m7665a != null) {
            boolean z = this.f14788b;
            C13140su1 c13140su1 = this.f14789c;
            list = z ? AbstractC8207tz.m34825u1(interfaceC0107Bd.mo4457t(m7665a, c13140su1)) : AbstractC8207tz.m34825u1(interfaceC0107Bd.mo4456s(m7665a, c13140su1));
        } else {
            list = null;
        }
        return list == null ? C12994s00.f56619a : list;
    }
}
