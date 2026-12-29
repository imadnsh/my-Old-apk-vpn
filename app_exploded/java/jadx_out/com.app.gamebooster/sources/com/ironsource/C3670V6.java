package com.ironsource;

import android.app.Activity;
import com.ironsource.C5126m4;
import com.ironsource.mediationsdk.logger.IronSourceError;
import p000.AbstractC10379bz0;
import p000.C12400oN0;

@InterfaceC3460Jb
/* renamed from: com.ironsource.V6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3670V6 implements InterfaceC3706X6 {

    /* renamed from: a */
    private final C3598R6 f30041a;

    /* renamed from: b */
    private final C3383F6 f30042b;

    public C3670V6(C3598R6 c3598r6, C3383F6 c3383f6) {
        AbstractC10379bz0.m10865q(c3598r6, C5126m4.f.f35843e);
        AbstractC10379bz0.m10865q(c3383f6, "adUnit");
        this.f30041a = c3598r6;
        this.f30042b = c3383f6;
    }

    @Override // com.ironsource.InterfaceC3706X6
    /* renamed from: a */
    public void mo19567a(Activity activity) {
        AbstractC10379bz0.m10865q(activity, "activity");
        this.f30042b.m18324a(activity, this.f30041a);
    }

    @Override // com.ironsource.InterfaceC3706X6
    /* renamed from: b */
    public void mo19569b(IronSourceError ironSourceError) {
        this.f30041a.m19450a("load failed after ad unit is already loaded");
    }

    @Override // com.ironsource.InterfaceC3706X6
    /* renamed from: c */
    public void mo19572c(C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        this.f30041a.m19450a("Ad unit is already loaded");
    }

    @Override // com.ironsource.InterfaceC3706X6
    public void loadAd() {
        C3598R6 c3598r6 = this.f30041a;
        c3598r6.m19449a(new C3616S6(c3598r6, null, false, 4, null));
        this.f30041a.loadAd();
    }

    @Override // com.ironsource.InterfaceC3706X6
    /* renamed from: a */
    public void mo19566a() {
        C3598R6 c3598r6 = this.f30041a;
        c3598r6.m19449a(new C3616S6(c3598r6, null, true));
        this.f30041a.m19453d().mo18694a();
    }

    @Override // com.ironsource.InterfaceC3706X6
    /* renamed from: b */
    public void mo19570b(C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        this.f30041a.m19453d().onAdInfoChanged(c12400oN0);
    }

    @Override // com.ironsource.InterfaceC3706X6
    /* renamed from: c */
    public void mo19571c(IronSourceError ironSourceError) {
        if (!C5250q5.f37065a.m23451a(ironSourceError)) {
            C3598R6 c3598r6 = this.f30041a;
            c3598r6.m19449a(new C3616S6(c3598r6, null, false, 4, null));
        }
        this.f30041a.m19453d().mo18698c(ironSourceError);
    }

    @Override // com.ironsource.InterfaceC3706X6
    /* renamed from: a */
    public void mo19568a(C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        this.f30041a.m19453d().mo18695a(c12400oN0);
        C3383F6 mo18423a = this.f30041a.m19451b().mo18423a(false, this.f30041a.m19452c());
        C3598R6 c3598r6 = this.f30041a;
        c3598r6.m19449a(new C3652U6(c3598r6, this.f30042b, mo18423a));
        mo18423a.m18325a(this.f30041a);
    }
}
