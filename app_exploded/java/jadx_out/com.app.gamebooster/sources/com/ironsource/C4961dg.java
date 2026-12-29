package com.ironsource;

import p000.AbstractC10379bz0;
import p000.C12235nN0;
import p000.C12400oN0;
import p000.InterfaceC12727qN0;

/* renamed from: com.ironsource.dg */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4961dg implements InterfaceC12727qN0 {
    @Override // p000.InterfaceC12727qN0
    public void onAdClicked(C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        C3559P2.m19272a().m19299b(C5334sg.f37810a.m24188a(c12400oN0));
    }

    @Override // p000.InterfaceC12727qN0
    public void onAdCollapsed(C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
    }

    @Override // p000.InterfaceC12727qN0
    public void onAdDisplayFailed(C12400oN0 c12400oN0, C12235nN0 c12235nN0) {
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        AbstractC10379bz0.m10865q(c12235nN0, "error");
    }

    @Override // p000.InterfaceC12727qN0
    public void onAdDisplayed(C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        C3559P2.m19272a().m19303f(C5334sg.f37810a.m24188a(c12400oN0));
    }

    @Override // p000.InterfaceC12727qN0
    public void onAdExpanded(C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
    }

    @Override // p000.InterfaceC12727qN0
    public void onAdLeftApplication(C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        C3559P2.m19272a().m19300c(C5334sg.f37810a.m24188a(c12400oN0));
    }

    @Override // p000.InterfaceC12727qN0
    public void onAdLoadFailed(C12235nN0 c12235nN0) {
        AbstractC10379bz0.m10865q(c12235nN0, "error");
        C3559P2.m19272a().m19296a(C5334sg.f37810a.m24189a(c12235nN0));
    }

    @Override // p000.InterfaceC12727qN0
    public void onAdLoaded(C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        C3559P2.m19272a().m19301d(C5334sg.f37810a.m24188a(c12400oN0));
    }
}
