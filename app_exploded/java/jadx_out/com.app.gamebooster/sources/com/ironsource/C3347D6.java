package com.ironsource;

import android.app.Activity;
import com.ironsource.C5400w6;
import com.ironsource.InterfaceC5081k0;
import com.ironsource.mediationsdk.logger.IronLog;
import p000.AbstractC10379bz0;
import p000.C12235nN0;
import p000.C12400oN0;
import p000.RunnableC1944bJ;

/* renamed from: com.ironsource.D6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3347D6 implements InterfaceC3365E6 {

    /* renamed from: a */
    private final C5218ob f28282a;

    /* renamed from: b */
    private final C12400oN0 f28283b;

    public C3347D6(C5218ob c5218ob, C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c5218ob, "adInternal");
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        this.f28282a = c5218ob;
        this.f28283b = c12400oN0;
    }

    @Override // com.ironsource.InterfaceC3365E6
    /* renamed from: a */
    public void mo17593a(Activity activity, String str) {
        AbstractC10379bz0.m10865q(activity, "activity");
        String uuid = this.f28282a.m23293e().toString();
        AbstractC10379bz0.m10864p(uuid, "toString(...)");
        this.f28282a.m23287a(new C12235nN0(630, uuid, this.f28282a.m23296h(), "Ad is already shown"), this.f28283b);
    }

    @Override // com.ironsource.InterfaceC3365E6
    /* renamed from: b */
    public C12400oN0 mo17595b() {
        return this.f28283b;
    }

    @Override // com.ironsource.InterfaceC3365E6
    public void loadAd() {
        String uuid = this.f28282a.m23293e().toString();
        AbstractC10379bz0.m10864p(uuid, "toString(...)");
        C5218ob.m23253a(this.f28282a, new C12235nN0(629, uuid, this.f28282a.m23296h(), "Load is called while ad is shown"), 0L, 2, null);
    }

    @Override // com.ironsource.InterfaceC3365E6
    public void onAdClicked() {
        IronLog.INTERNAL.verbose(C5413x0.m24624a(this.f28282a.m23294f(), "onAdClicked adInfo: " + this.f28283b, (String) null, 2, (Object) null));
        this.f28282a.m23294f().m18883b(new RunnableC1944bJ(this, 0));
    }

    @Override // com.ironsource.InterfaceC3365E6
    public void onAdClosed() {
        IronLog.INTERNAL.verbose(C5413x0.m24624a(this.f28282a.m23294f(), "onAdClosed adInfo: " + this.f28283b, (String) null, 2, (Object) null));
        this.f28282a.m23282a(C5400w6.a.f38144b);
        this.f28282a.m23294f().m18883b(new RunnableC1944bJ(this, 1));
    }

    @Override // com.ironsource.InterfaceC3365E6
    public void onAdDisplayed(C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        this.f28282a.m23289b("onAdDisplayed on shown state");
    }

    @Override // com.ironsource.InterfaceC3365E6
    public void onAdInfoChanged(C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        this.f28282a.m23289b("onAdInfoChanged on shown state");
    }

    @Override // com.ironsource.InterfaceC3365E6
    public void onAdLoadFailed(C12235nN0 c12235nN0) {
        AbstractC10379bz0.m10865q(c12235nN0, "error");
        this.f28282a.m23289b("onAdLoadFailed on shown state with error: ".concat(c12235nN0.m32696a()));
    }

    @Override // com.ironsource.InterfaceC3365E6
    public void onAdLoaded(C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        this.f28282a.m23289b("onAdLoaded on shown state");
    }

    @Override // com.ironsource.InterfaceC3365E6
    /* renamed from: b */
    public void mo17596b(C12235nN0 c12235nN0) {
        AbstractC10379bz0.m10865q(c12235nN0, "error");
        this.f28282a.m23289b("onAdDisplayFailed on shown state with error: ".concat(c12235nN0.m32696a()));
    }

    @Override // com.ironsource.InterfaceC3365E6
    /* renamed from: c */
    public InterfaceC5081k0 mo17597c() {
        return new InterfaceC5081k0.a("ad is shown");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static final void m18106b(C3347D6 c3347d6) {
        InterfaceC5237pb m23299k = c3347d6.f28282a.m23299k();
        if (m23299k != null) {
            m23299k.onAdClosed(c3347d6.f28283b);
        }
    }

    @Override // com.ironsource.InterfaceC3365E6
    /* renamed from: a */
    public void mo17592a() {
        this.f28282a.m23289b("onAdExpired on shown state");
    }

    @Override // com.ironsource.InterfaceC3365E6
    /* renamed from: a */
    public void mo17594a(C12235nN0 c12235nN0) {
        AbstractC10379bz0.m10865q(c12235nN0, "error");
        this.f28282a.m23287a(c12235nN0, this.f28283b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m18105a(C3347D6 c3347d6) {
        InterfaceC5237pb m23299k = c3347d6.f28282a.m23299k();
        if (m23299k != null) {
            m23299k.onAdClicked(c3347d6.f28283b);
        }
    }
}
