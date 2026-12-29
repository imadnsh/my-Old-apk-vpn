package p000;

import com.ironsource.C4942cg;
import com.ironsource.mediationsdk.testSuite.TestSuiteActivity;
import com.unity3d.mediation.banner.LevelPlayBannerAdView;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class Zx2 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f19723a;

    /* renamed from: b */
    public final /* synthetic */ TestSuiteActivity f19724b;

    /* renamed from: c */
    public final /* synthetic */ LevelPlayBannerAdView f19725c;

    public /* synthetic */ Zx2(TestSuiteActivity testSuiteActivity, LevelPlayBannerAdView levelPlayBannerAdView, int i) {
        this.f19723a = i;
        this.f19724b = testSuiteActivity;
        this.f19725c = levelPlayBannerAdView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f19723a) {
            case 0:
                C4942cg.m21335b(this.f19724b, this.f19725c);
                break;
            default:
                C4942cg.m21333a(this.f19724b, this.f19725c);
                break;
        }
    }
}
