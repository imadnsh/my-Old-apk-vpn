package com.ironsource;

import android.app.Activity;
import com.ironsource.C5400w6;
import com.ironsource.InterfaceC5081k0;
import com.ironsource.mediationsdk.logger.IronLog;
import p000.AbstractC10379bz0;
import p000.C12235nN0;
import p000.C12400oN0;
import p000.RunnableC7579l;

/* renamed from: com.ironsource.C6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3329C6 implements InterfaceC3365E6 {

    /* renamed from: a */
    private final C5218ob f28210a;

    /* renamed from: b */
    private final C12400oN0 f28211b;

    public C3329C6(C5218ob c5218ob, C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c5218ob, "adInternal");
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        this.f28210a = c5218ob;
        this.f28211b = c12400oN0;
    }

    @Override // com.ironsource.InterfaceC3365E6
    /* renamed from: a */
    public void mo17593a(Activity activity, String str) {
        AbstractC10379bz0.m10865q(activity, "activity");
        String uuid = this.f28210a.m23293e().toString();
        AbstractC10379bz0.m10864p(uuid, "toString(...)");
        this.f28210a.m23287a(new C12235nN0(630, uuid, this.f28210a.m23296h(), "Ad is already showing"), this.f28211b);
    }

    @Override // com.ironsource.InterfaceC3365E6
    /* renamed from: c */
    public InterfaceC5081k0 mo17597c() {
        return new InterfaceC5081k0.a("ad is showing");
    }

    @Override // com.ironsource.InterfaceC3365E6
    public void loadAd() {
        String uuid = this.f28210a.m23293e().toString();
        AbstractC10379bz0.m10864p(uuid, "toString(...)");
        C5218ob.m23253a(this.f28210a, new C12235nN0(629, uuid, this.f28210a.m23296h(), "Load is called while ad is showing"), 0L, 2, null);
    }

    @Override // com.ironsource.InterfaceC3365E6
    public void onAdClicked() {
        this.f28210a.m23289b("onAdClicked on showing state");
    }

    @Override // com.ironsource.InterfaceC3365E6
    public void onAdClosed() {
        this.f28210a.m23289b("onAdClosed on showing state");
    }

    @Override // com.ironsource.InterfaceC3365E6
    public void onAdDisplayed(C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        C5413x0 m23294f = this.f28210a.m23294f();
        String str = this.f28211b.f53958f;
        if (str == null) {
            str = "";
        }
        C12400oN0 c12400oN02 = new C12400oN0(c12400oN0, str);
        IronLog.INTERNAL.verbose(C5413x0.m24624a(m23294f, "onAdDisplayed adInfo: " + c12400oN02, (String) null, 2, (Object) null));
        m23294f.m24638f().m19313h().m18473d();
        C5218ob c5218ob = this.f28210a;
        c5218ob.m23280a(new C3347D6(c5218ob, c12400oN02));
        m23294f.m18883b(new RunnableC7579l(20, this, c12400oN02));
    }

    @Override // com.ironsource.InterfaceC3365E6
    public void onAdInfoChanged(C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        this.f28210a.m23289b("onAdInfoChanged on showing state");
    }

    @Override // com.ironsource.InterfaceC3365E6
    public void onAdLoadFailed(C12235nN0 c12235nN0) {
        AbstractC10379bz0.m10865q(c12235nN0, "error");
        this.f28210a.m23289b("onAdLoadFailed on showing state with error: ".concat(c12235nN0.m32696a()));
    }

    @Override // com.ironsource.InterfaceC3365E6
    public void onAdLoaded(C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        this.f28210a.m23289b("onAdLoaded on showing state");
    }

    @Override // com.ironsource.InterfaceC3365E6
    /* renamed from: b */
    public void mo17596b(C12235nN0 c12235nN0) {
        AbstractC10379bz0.m10865q(c12235nN0, "error");
        this.f28210a.m23280a(m17894a(c12235nN0, this.f28211b));
        this.f28210a.m23287a(c12235nN0, this.f28211b);
    }

    @Override // com.ironsource.InterfaceC3365E6
    /* renamed from: b */
    public C12400oN0 mo17595b() {
        return this.f28211b;
    }

    /* renamed from: a */
    private final InterfaceC3365E6 m17894a(C12235nN0 c12235nN0, C12400oN0 c12400oN0) {
        if (C5250q5.f37065a.m23451a(C5334sg.f37810a.m24189a(c12235nN0))) {
            C5218ob c5218ob = this.f28210a;
            return new C3293A6(c5218ob, c12400oN0, c5218ob.m23298j());
        }
        return new C5400w6(this.f28210a, C5400w6.a.f38146d);
    }

    @Override // com.ironsource.InterfaceC3365E6
    /* renamed from: a */
    public void mo17592a() {
        this.f28210a.m23289b("onAdExpired on showing state");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m17895a(C3329C6 c3329c6, C12400oN0 c12400oN0) {
        InterfaceC5237pb m23299k = c3329c6.f28210a.m23299k();
        if (m23299k != null) {
            m23299k.onAdDisplayed(c12400oN0);
        }
    }

    @Override // com.ironsource.InterfaceC3365E6
    /* renamed from: a */
    public void mo17594a(C12235nN0 c12235nN0) {
        AbstractC10379bz0.m10865q(c12235nN0, "error");
        this.f28210a.m23289b("onAdFailedWhileShown on showing state with error: ".concat(c12235nN0.m32696a()));
    }
}
