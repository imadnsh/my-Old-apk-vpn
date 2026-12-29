package com.ironsource;

import android.app.Activity;
import com.ironsource.C5400w6;
import com.ironsource.InterfaceC5081k0;
import com.ironsource.mediationsdk.logger.IronLog;
import p000.AbstractC10379bz0;
import p000.C12235nN0;
import p000.C12400oN0;
import p000.RunnableC7579l;

/* renamed from: com.ironsource.A6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3293A6 implements InterfaceC3365E6 {

    /* renamed from: a */
    private final C5218ob f27986a;

    /* renamed from: b */
    private C12400oN0 f27987b;

    /* renamed from: c */
    private final InterfaceC3363E4 f27988c;

    /* renamed from: d */
    private final long f27989d;

    public C3293A6(C5218ob c5218ob, C12400oN0 c12400oN0, InterfaceC3363E4 interfaceC3363E4) {
        AbstractC10379bz0.m10865q(c5218ob, "adInternal");
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        AbstractC10379bz0.m10865q(interfaceC3363E4, "currentTimeProvider");
        this.f27986a = c5218ob;
        this.f27987b = c12400oN0;
        this.f27988c = interfaceC3363E4;
        this.f27989d = interfaceC3363E4.mo18200a();
    }

    /* renamed from: d */
    private final long m17591d() {
        return this.f27988c.mo18200a() - this.f27989d;
    }

    @Override // com.ironsource.InterfaceC3365E6
    /* renamed from: a */
    public void mo17593a(Activity activity, String str) {
        AbstractC10379bz0.m10865q(activity, "activity");
        C3336Cd m24626a = this.f27986a.m23294f().m24626a(this.f27986a.m23292d(), str);
        C12400oN0 c12400oN0 = new C12400oN0(this.f27987b, str);
        this.f27987b = c12400oN0;
        C5218ob c5218ob = this.f27986a;
        c5218ob.m23280a(new C3329C6(c5218ob, c12400oN0));
        this.f27986a.m23291c().m24242a(activity, m24626a);
    }

    @Override // com.ironsource.InterfaceC3365E6
    /* renamed from: c */
    public InterfaceC5081k0 mo17597c() {
        C3667V3 mo18343a = this.f27986a.m23300l().mo20258g().mo18343a(this.f27986a.m23296h());
        return mo18343a.m19915d() ? InterfaceC5081k0.a.f35350c.m22137a(mo18343a.m19916e()) : InterfaceC5081k0.b.f35353a;
    }

    @Override // com.ironsource.InterfaceC3365E6
    public void loadAd() {
        this.f27986a.m23294f().m24638f().m19313h().m18457a(Long.valueOf(m17591d()));
        this.f27986a.m23288a(this.f27987b);
    }

    @Override // com.ironsource.InterfaceC3365E6
    public void onAdClicked() {
        this.f27986a.m23289b("onAdClicked on loaded state");
    }

    @Override // com.ironsource.InterfaceC3365E6
    public void onAdClosed() {
        this.f27986a.m23289b("onAdClosed on loaded state");
    }

    @Override // com.ironsource.InterfaceC3365E6
    public void onAdDisplayed(C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        this.f27986a.m23289b("onAdDisplayed on loaded state");
    }

    @Override // com.ironsource.InterfaceC3365E6
    public void onAdInfoChanged(C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        C5413x0 m23294f = this.f27986a.m23294f();
        IronLog.INTERNAL.verbose(C5413x0.m24624a(m23294f, "onAdInfoChanged adInfo: " + c12400oN0, (String) null, 2, (Object) null));
        m23294f.m24638f().m19313h().m18464a(this.f27987b, c12400oN0);
        this.f27987b = c12400oN0;
        m23294f.m18883b(new RunnableC7579l(0, this, c12400oN0));
    }

    @Override // com.ironsource.InterfaceC3365E6
    public void onAdLoadFailed(C12235nN0 c12235nN0) {
        AbstractC10379bz0.m10865q(c12235nN0, "error");
        this.f27986a.m23289b("onAdLoadFailed on loaded state with error: ".concat(c12235nN0.m32696a()));
    }

    @Override // com.ironsource.InterfaceC3365E6
    public void onAdLoaded(C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        this.f27986a.m23289b("onAdLoaded on loaded state");
    }

    @Override // com.ironsource.InterfaceC3365E6
    /* renamed from: b */
    public C12400oN0 mo17595b() {
        return this.f27987b;
    }

    @Override // com.ironsource.InterfaceC3365E6
    /* renamed from: b */
    public void mo17596b(C12235nN0 c12235nN0) {
        AbstractC10379bz0.m10865q(c12235nN0, "error");
        this.f27986a.m23289b("onAdDisplayFailed on loaded state with error: ".concat(c12235nN0.m32696a()));
    }

    @Override // com.ironsource.InterfaceC3365E6
    /* renamed from: a */
    public void mo17592a() {
        IronLog.INTERNAL.verbose(C5413x0.m24624a(this.f27986a.m23294f(), "onAdExpired", (String) null, 2, (Object) null));
        this.f27986a.m23282a(C5400w6.a.f38145c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m17589a(C3293A6 c3293a6, C12400oN0 c12400oN0) {
        InterfaceC5237pb m23299k = c3293a6.f27986a.m23299k();
        if (m23299k != null) {
            m23299k.onAdInfoChanged(c12400oN0);
        }
    }

    @Override // com.ironsource.InterfaceC3365E6
    /* renamed from: a */
    public void mo17594a(C12235nN0 c12235nN0) {
        AbstractC10379bz0.m10865q(c12235nN0, "error");
        this.f27986a.m23289b("onAdFailedWhileShown on loaded state with error: ".concat(c12235nN0.m32696a()));
    }
}
