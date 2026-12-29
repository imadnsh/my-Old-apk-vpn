package com.vungle.ads.internal;

import android.os.Handler;
import com.vungle.ads.VungleError;
import com.vungle.ads.internal.presenter.InterfaceC6206b;
import com.vungle.ads.internal.signals.C6269j;
import com.vungle.ads.internal.util.AbstractC6340a0;
import p000.AbstractC10379bz0;

/* renamed from: com.vungle.ads.internal.j0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C5972j0 implements InterfaceC6206b {

    /* renamed from: a */
    public final /* synthetic */ C5976k0 f41871a;

    public C5972j0(C5976k0 c5976k0) {
        this.f41871a = c5976k0;
    }

    @Override // com.vungle.ads.internal.presenter.InterfaceC6206b
    public final void onAdClick(String str) {
        Handler handler = AbstractC6340a0.f42746a;
        AbstractC6340a0.m28500a(new C5867d0(this.f41871a));
        this.f41871a.getDisplayToClickMetric().mo28076d();
        AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
        C6256s1 displayToClickMetric = this.f41871a.getDisplayToClickMetric();
        analyticsClient.m27573a(displayToClickMetric, this.f41871a.getLogEntry(), displayToClickMetric.f41827b);
    }

    @Override // com.vungle.ads.internal.presenter.InterfaceC6206b
    public final void onAdEnd(String str) {
        Handler handler = AbstractC6340a0.f42746a;
        AbstractC6340a0.m28500a(new C5892e0(this.f41871a));
        this.f41871a.getShowToCloseMetric().mo28076d();
        AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
        C6256s1 showToCloseMetric = this.f41871a.getShowToCloseMetric();
        analyticsClient.m27573a(showToCloseMetric, this.f41871a.getLogEntry(), showToCloseMetric.f41827b);
    }

    @Override // com.vungle.ads.internal.presenter.InterfaceC6206b
    public final void onAdImpression(String str) {
        Handler handler = AbstractC6340a0.f42746a;
        AbstractC6340a0.m28500a(new C5942f0(this.f41871a));
        this.f41871a.getPresentToDisplayMetric().mo28076d();
        AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
        C6256s1 presentToDisplayMetric = this.f41871a.getPresentToDisplayMetric();
        analyticsClient.m27573a(presentToDisplayMetric, this.f41871a.getLogEntry(), presentToDisplayMetric.f41827b);
        this.f41871a.getDisplayToClickMetric().mo28077e();
    }

    @Override // com.vungle.ads.internal.presenter.InterfaceC6206b
    public final void onAdLeftApplication(String str) {
        Handler handler = AbstractC6340a0.f42746a;
        AbstractC6340a0.m28500a(new C5946g0(this.f41871a));
        AnalyticsClient.m27563a(AnalyticsClient.INSTANCE, this.f41871a.getLeaveApplicationMetric(), this.f41871a.getLogEntry(), 4);
    }

    @Override // com.vungle.ads.internal.presenter.InterfaceC6206b
    public final void onAdRewarded(String str) {
    }

    @Override // com.vungle.ads.internal.presenter.InterfaceC6206b
    public final void onAdStart(String str) {
        C6269j signalManager$vungle_ads_release = this.f41871a.getSignalManager$vungle_ads_release();
        synchronized (signalManager$vungle_ads_release) {
            signalManager$vungle_ads_release.f42560h.f42540f++;
        }
        this.f41871a.getAdInternal$vungle_ads_release().f42623l.mo28076d();
        AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
        C6256s1 c6256s1 = this.f41871a.getAdInternal$vungle_ads_release().f42623l;
        analyticsClient.m27573a(c6256s1, this.f41871a.getLogEntry(), c6256s1.f41827b);
        this.f41871a.getPresentToDisplayMetric().mo28077e();
        Handler handler = AbstractC6340a0.f42746a;
        AbstractC6340a0.m28500a(new C5950h0(this.f41871a));
    }

    @Override // com.vungle.ads.internal.presenter.InterfaceC6206b
    public final void onFailure(VungleError vungleError) {
        AbstractC10379bz0.m10865q(vungleError, "error");
        Handler handler = AbstractC6340a0.f42746a;
        AbstractC6340a0.m28500a(new C5954i0(this.f41871a, vungleError));
        this.f41871a.getShowToFailMetric().mo28076d();
        AnalyticsClient.INSTANCE.m27573a(this.f41871a.getShowToFailMetric(), this.f41871a.getLogEntry(), vungleError.getCom.adapty.internal.data.serialization.BackendInternalErrorDeserializer.CODE java.lang.String() + '-' + vungleError.getErrorMessage());
    }
}
