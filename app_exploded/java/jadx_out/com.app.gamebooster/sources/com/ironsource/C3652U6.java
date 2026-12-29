package com.ironsource;

import android.app.Activity;
import com.ironsource.C5126m4;
import com.ironsource.mediationsdk.logger.IronSourceError;
import p000.AbstractC10379bz0;
import p000.C12400oN0;

@InterfaceC3460Jb
/* renamed from: com.ironsource.U6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3652U6 implements InterfaceC3706X6 {

    /* renamed from: a */
    private final C3598R6 f29972a;

    /* renamed from: b */
    private final C3383F6 f29973b;

    /* renamed from: c */
    private final C3383F6 f29974c;

    public C3652U6(C3598R6 c3598r6, C3383F6 c3383f6, C3383F6 c3383f62) {
        AbstractC10379bz0.m10865q(c3598r6, C5126m4.f.f35843e);
        AbstractC10379bz0.m10865q(c3383f6, "currentAdUnit");
        AbstractC10379bz0.m10865q(c3383f62, "progressiveAdUnit");
        this.f29972a = c3598r6;
        this.f29973b = c3383f6;
        this.f29974c = c3383f62;
    }

    @Override // com.ironsource.InterfaceC3706X6
    /* renamed from: a */
    public void mo19567a(Activity activity) {
        AbstractC10379bz0.m10865q(activity, "activity");
        this.f29972a.m19453d().mo18698c(new IronSourceError(631, "Show called while progressive loading another ad"));
    }

    @Override // com.ironsource.InterfaceC3706X6
    /* renamed from: b */
    public void mo19569b(IronSourceError ironSourceError) {
        C3598R6 c3598r6 = this.f29972a;
        c3598r6.m19449a(new C3616S6(c3598r6, this.f29973b, false, 4, null));
    }

    @Override // com.ironsource.InterfaceC3706X6
    /* renamed from: c */
    public void mo19572c(C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        C3598R6 c3598r6 = this.f29972a;
        c3598r6.m19449a(new C3634T6(c3598r6, this.f29973b, this.f29974c, c12400oN0));
    }

    @Override // com.ironsource.InterfaceC3706X6
    public void loadAd() {
        C3598R6 c3598r6 = this.f29972a;
        c3598r6.m19449a(new C3688W6(c3598r6, this.f29974c));
    }

    @Override // com.ironsource.InterfaceC3706X6
    /* renamed from: b */
    public void mo19570b(C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        this.f29972a.m19450a("load success with better ad before progressive load success");
    }

    @Override // com.ironsource.InterfaceC3706X6
    /* renamed from: a */
    public void mo19566a() {
        this.f29972a.m19450a("ad expired before progressive load success");
    }

    @Override // com.ironsource.InterfaceC3706X6
    /* renamed from: a */
    public void mo19568a(C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        this.f29972a.m19450a("show success before progressive load success");
    }

    @Override // com.ironsource.InterfaceC3706X6
    /* renamed from: c */
    public void mo19571c(IronSourceError ironSourceError) {
        this.f29972a.m19450a("show failed before progressive load success");
    }
}
