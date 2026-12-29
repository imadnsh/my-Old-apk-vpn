package com.ironsource;

import android.app.Activity;
import com.ironsource.C5126m4;
import com.ironsource.mediationsdk.logger.IronSourceError;
import p000.AbstractC10379bz0;
import p000.C12400oN0;

@InterfaceC3460Jb
/* renamed from: com.ironsource.W6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3688W6 implements InterfaceC3706X6 {

    /* renamed from: a */
    private final C3598R6 f30113a;

    /* renamed from: b */
    private final C3383F6 f30114b;

    public C3688W6(C3598R6 c3598r6, C3383F6 c3383f6) {
        AbstractC10379bz0.m10865q(c3598r6, C5126m4.f.f35843e);
        AbstractC10379bz0.m10865q(c3383f6, "adUnit");
        this.f30113a = c3598r6;
        this.f30114b = c3383f6;
    }

    @Override // com.ironsource.InterfaceC3706X6
    /* renamed from: a */
    public void mo19567a(Activity activity) {
        AbstractC10379bz0.m10865q(activity, "activity");
        this.f30113a.m19453d().mo18698c(new IronSourceError(628, "Show called before load success"));
    }

    @Override // com.ironsource.InterfaceC3706X6
    /* renamed from: b */
    public void mo19569b(IronSourceError ironSourceError) {
        C3598R6 c3598r6 = this.f30113a;
        c3598r6.m19449a(new C3616S6(c3598r6, this.f30114b, false, 4, null));
        this.f30113a.m19453d().mo18696b(ironSourceError);
    }

    @Override // com.ironsource.InterfaceC3706X6
    /* renamed from: c */
    public void mo19572c(C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        C3598R6 c3598r6 = this.f30113a;
        c3598r6.m19449a(new C3670V6(c3598r6, this.f30114b));
        this.f30113a.m19453d().mo18697b(c12400oN0);
    }

    @Override // com.ironsource.InterfaceC3706X6
    public void loadAd() {
        this.f30113a.m19453d().mo18696b(new IronSourceError(627, "Load called before load success"));
    }

    @Override // com.ironsource.InterfaceC3706X6
    /* renamed from: b */
    public void mo19570b(C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        this.f30113a.m19450a("load success with better ad while loading");
    }

    @Override // com.ironsource.InterfaceC3706X6
    /* renamed from: c */
    public void mo19571c(IronSourceError ironSourceError) {
        this.f30113a.m19450a("show failed while loading");
    }

    @Override // com.ironsource.InterfaceC3706X6
    /* renamed from: a */
    public void mo19566a() {
        this.f30113a.m19450a("ad expired while loading");
    }

    @Override // com.ironsource.InterfaceC3706X6
    /* renamed from: a */
    public void mo19568a(C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        this.f30113a.m19450a("show success while loading");
    }
}
