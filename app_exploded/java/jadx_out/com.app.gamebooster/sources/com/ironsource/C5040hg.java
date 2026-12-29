package com.ironsource;

import p000.AbstractC10379bz0;
import p000.C12235nN0;
import p000.C12400oN0;
import p000.InterfaceC13705wN0;

/* renamed from: com.ironsource.hg */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C5040hg implements InterfaceC13705wN0 {
    @Override // p000.InterfaceC13705wN0
    public void onAdClicked(C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        C5345t8.m24245a().m24275b(C5334sg.f37810a.m24188a(c12400oN0));
    }

    @Override // p000.InterfaceC13705wN0
    public void onAdClosed(C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        C5345t8.m24245a().m24277c(C5334sg.f37810a.m24188a(c12400oN0));
    }

    @Override // p000.InterfaceC13705wN0
    public void onAdDisplayFailed(C12235nN0 c12235nN0, C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c12235nN0, "error");
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        C5345t8 m24245a = C5345t8.m24245a();
        C5334sg c5334sg = C5334sg.f37810a;
        m24245a.m24273a(c5334sg.m24189a(c12235nN0), c5334sg.m24188a(c12400oN0));
    }

    @Override // p000.InterfaceC13705wN0
    public void onAdDisplayed(C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        C5345t8.m24245a().m24280f(C5334sg.f37810a.m24188a(c12400oN0));
    }

    @Override // p000.InterfaceC13705wN0
    public void onAdInfoChanged(C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
    }

    @Override // p000.InterfaceC13705wN0
    public void onAdLoadFailed(C12235nN0 c12235nN0) {
        AbstractC10379bz0.m10865q(c12235nN0, "error");
        C5345t8.m24245a().m24272a(C5334sg.f37810a.m24189a(c12235nN0));
    }

    @Override // p000.InterfaceC13705wN0
    public void onAdLoaded(C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        C5345t8.m24245a().m24279e(C5334sg.f37810a.m24188a(c12400oN0));
    }
}
