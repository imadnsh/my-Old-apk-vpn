package com.ironsource;

import com.unity3d.mediation.rewarded.LevelPlayReward;
import p000.AN0;
import p000.AbstractC10379bz0;
import p000.C12235nN0;
import p000.C12400oN0;

/* renamed from: com.ironsource.qg */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C5261qg implements AN0 {
    @Override // p000.AN0
    public void onAdClicked(C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        C4978ee m21604a = C4978ee.m21604a();
        String str = c12400oN0.f53958f;
        if (str == null) {
            str = "";
        }
        m21604a.m21634a(new C3336Cd(0, str, false, "", 0, null), C5334sg.f37810a.m24188a(c12400oN0));
    }

    @Override // p000.AN0
    public void onAdClosed(C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        C4978ee.m21604a().m21642b(C5334sg.f37810a.m24188a(c12400oN0));
    }

    @Override // p000.AN0
    public void onAdDisplayFailed(C12235nN0 c12235nN0, C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c12235nN0, "error");
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        C4978ee m21604a = C4978ee.m21604a();
        C5334sg c5334sg = C5334sg.f37810a;
        m21604a.m21637a(c5334sg.m24189a(c12235nN0), c5334sg.m24188a(c12400oN0));
    }

    @Override // p000.AN0
    public void onAdDisplayed(C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        C4978ee.m21604a().m21644c(C5334sg.f37810a.m24188a(c12400oN0));
    }

    @Override // p000.AN0
    public void onAdInfoChanged(C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
    }

    @Override // p000.AN0
    public void onAdLoadFailed(C12235nN0 c12235nN0) {
        AbstractC10379bz0.m10865q(c12235nN0, "error");
        C4978ee.m21604a().m21636a(C5334sg.f37810a.m24189a(c12235nN0));
    }

    @Override // p000.AN0
    public void onAdLoaded(C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        C4978ee.m21604a().m21645d(C5334sg.f37810a.m24188a(c12400oN0));
    }

    @Override // p000.AN0
    public void onAdRewarded(LevelPlayReward levelPlayReward, C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(levelPlayReward, C5336t.f37825j);
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        C4978ee m21604a = C4978ee.m21604a();
        String str = c12400oN0.f53958f;
        if (str == null) {
            str = "";
        }
        m21604a.m21640b(new C3336Cd(0, str, false, levelPlayReward.getName(), levelPlayReward.getAmount(), null), C5334sg.f37810a.m24188a(c12400oN0));
    }
}
