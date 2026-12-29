package com.ironsource;

import android.app.Activity;
import com.ironsource.C5400w6;
import com.ironsource.InterfaceC5081k0;
import p000.AbstractC10379bz0;
import p000.C12235nN0;
import p000.C12400oN0;
import p000.C13157t00;

/* renamed from: com.ironsource.B6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3311B6 implements InterfaceC3365E6 {

    /* renamed from: a */
    private final C5218ob f28115a;

    /* renamed from: b */
    private final InterfaceC3363E4 f28116b;

    /* renamed from: c */
    private final long f28117c;

    /* renamed from: d */
    private final C12400oN0 f28118d;

    public C3311B6(C5218ob c5218ob, InterfaceC3363E4 interfaceC3363E4) {
        AbstractC10379bz0.m10865q(c5218ob, "adInternal");
        AbstractC10379bz0.m10865q(interfaceC3363E4, "currentTimeProvider");
        this.f28115a = c5218ob;
        this.f28116b = interfaceC3363E4;
        this.f28117c = interfaceC3363E4.mo18200a();
        String uuid = c5218ob.m23293e().toString();
        AbstractC10379bz0.m10864p(uuid, "toString(...)");
        this.f28118d = new C12400oN0(uuid, c5218ob.m23296h(), c5218ob.m23292d().toString(), null, null, null, C13157t00.f57499a);
    }

    @Override // com.ironsource.InterfaceC3365E6
    /* renamed from: a */
    public void mo17593a(Activity activity, String str) {
        AbstractC10379bz0.m10865q(activity, "activity");
        String uuid = this.f28115a.m23293e().toString();
        AbstractC10379bz0.m10864p(uuid, "toString(...)");
        this.f28115a.m23287a(new C12235nN0(628, uuid, this.f28115a.m23296h(), "Show is called while loading ad"), this.f28118d);
    }

    @Override // com.ironsource.InterfaceC3365E6
    /* renamed from: b */
    public C12400oN0 mo17595b() {
        return this.f28118d;
    }

    @Override // com.ironsource.InterfaceC3365E6
    /* renamed from: c */
    public InterfaceC5081k0 mo17597c() {
        return new InterfaceC5081k0.a("Ad is loading");
    }

    @Override // com.ironsource.InterfaceC3365E6
    public void loadAd() {
        String uuid = this.f28115a.m23293e().toString();
        AbstractC10379bz0.m10864p(uuid, "toString(...)");
        this.f28115a.m23286a(new C12235nN0(627, uuid, this.f28115a.m23296h(), "Load is already called"), this.f28116b.mo18200a() - this.f28117c);
    }

    @Override // com.ironsource.InterfaceC3365E6
    public void onAdClicked() {
        this.f28115a.m23289b("onAdClicked on loading state");
    }

    @Override // com.ironsource.InterfaceC3365E6
    public void onAdClosed() {
        this.f28115a.m23289b("onAdClosed on loading state");
    }

    @Override // com.ironsource.InterfaceC3365E6
    public void onAdDisplayed(C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        this.f28115a.m23289b("onAdDisplayed on loading state");
    }

    @Override // com.ironsource.InterfaceC3365E6
    public void onAdInfoChanged(C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        this.f28115a.m23289b("onAdInfoChanged on loading state");
    }

    @Override // com.ironsource.InterfaceC3365E6
    public void onAdLoadFailed(C12235nN0 c12235nN0) {
        AbstractC10379bz0.m10865q(c12235nN0, "error");
        this.f28115a.m23286a(c12235nN0, this.f28116b.mo18200a() - this.f28117c);
        this.f28115a.m23282a(C5400w6.a.f38147e);
    }

    @Override // com.ironsource.InterfaceC3365E6
    public void onAdLoaded(C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        C5218ob c5218ob = this.f28115a;
        c5218ob.m23280a(new C3293A6(c5218ob, c12400oN0, this.f28116b));
        this.f28115a.m23288a(c12400oN0);
    }

    @Override // com.ironsource.InterfaceC3365E6
    /* renamed from: b */
    public void mo17596b(C12235nN0 c12235nN0) {
        AbstractC10379bz0.m10865q(c12235nN0, "error");
        this.f28115a.m23289b("onAdDisplayFailed on loading state with error: ".concat(c12235nN0.m32696a()));
    }

    @Override // com.ironsource.InterfaceC3365E6
    /* renamed from: a */
    public void mo17592a() {
        this.f28115a.m23289b("onAdExpired on loading state");
    }

    @Override // com.ironsource.InterfaceC3365E6
    /* renamed from: a */
    public void mo17594a(C12235nN0 c12235nN0) {
        AbstractC10379bz0.m10865q(c12235nN0, "error");
        this.f28115a.m23289b("onAdFailedWhileShown on loading state with error: ".concat(c12235nN0.m32696a()));
    }
}
