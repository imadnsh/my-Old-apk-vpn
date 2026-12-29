package com.ironsource;

import android.app.Activity;
import com.ironsource.C5126m4;
import com.ironsource.mediationsdk.logger.IronSourceError;
import p000.AbstractC10379bz0;
import p000.C12400oN0;

@InterfaceC3460Jb
/* renamed from: com.ironsource.T6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3634T6 implements InterfaceC3706X6 {

    /* renamed from: a */
    private final C3598R6 f29889a;

    /* renamed from: b */
    private final C3383F6 f29890b;

    /* renamed from: c */
    private final C3383F6 f29891c;

    /* renamed from: d */
    private C12400oN0 f29892d;

    public C3634T6(C3598R6 c3598r6, C3383F6 c3383f6, C3383F6 c3383f62, C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c3598r6, C5126m4.f.f35843e);
        AbstractC10379bz0.m10865q(c3383f6, "currentAdUnit");
        AbstractC10379bz0.m10865q(c3383f62, "progressiveAdUnit");
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        this.f29889a = c3598r6;
        this.f29890b = c3383f6;
        this.f29891c = c3383f62;
        this.f29892d = c12400oN0;
    }

    @Override // com.ironsource.InterfaceC3706X6
    /* renamed from: a */
    public void mo19567a(Activity activity) {
        AbstractC10379bz0.m10865q(activity, "activity");
        this.f29889a.m19453d().mo18698c(new IronSourceError(628, "Show called before load success"));
    }

    @Override // com.ironsource.InterfaceC3706X6
    /* renamed from: b */
    public void mo19569b(IronSourceError ironSourceError) {
        this.f29889a.m19450a("load failed on progressive ad unit that already loaded");
    }

    @Override // com.ironsource.InterfaceC3706X6
    /* renamed from: c */
    public void mo19572c(C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        this.f29889a.m19450a("load success on progressive ad unit is already loaded");
    }

    @Override // com.ironsource.InterfaceC3706X6
    public void loadAd() {
        this.f29889a.m19453d().mo18697b(this.f29892d);
        C3598R6 c3598r6 = this.f29889a;
        c3598r6.m19449a(new C3670V6(c3598r6, this.f29891c));
    }

    @Override // com.ironsource.InterfaceC3706X6
    /* renamed from: b */
    public void mo19570b(C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        this.f29892d = c12400oN0;
    }

    @Override // com.ironsource.InterfaceC3706X6
    /* renamed from: c */
    public void mo19571c(IronSourceError ironSourceError) {
        this.f29889a.m19450a("show failed on progressive ad unit that already loaded");
    }

    @Override // com.ironsource.InterfaceC3706X6
    /* renamed from: a */
    public void mo19566a() {
        C3598R6 c3598r6 = this.f29889a;
        c3598r6.m19449a(new C3616S6(c3598r6, this.f29890b, true));
    }

    @Override // com.ironsource.InterfaceC3706X6
    /* renamed from: a */
    public void mo19568a(C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        this.f29889a.m19450a("show success on progressive ad unit that already loaded");
    }
}
