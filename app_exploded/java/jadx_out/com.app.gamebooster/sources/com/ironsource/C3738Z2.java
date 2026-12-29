package com.ironsource;

import android.content.Context;
import com.ironsource.C5126m4;
import com.unity3d.ironsourceads.banner.BannerAdView;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.Z2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C3738Z2 implements InterfaceC3720Y2 {

    /* renamed from: a */
    private final InterfaceC5450z1 f30318a;

    /* renamed from: b */
    private final Executor f30319b;

    public C3738Z2(InterfaceC5450z1 interfaceC5450z1, Executor executor) {
        AbstractC10379bz0.m10865q(interfaceC5450z1, "analytics");
        AbstractC10379bz0.m10865q(executor, "callbackExecutor");
        this.f30318a = interfaceC5450z1;
        this.f30319b = executor;
    }

    @Override // com.ironsource.InterfaceC3720Y2
    /* renamed from: a */
    public BannerAdView mo20241a(C4955da c4955da, C5402w8 c5402w8, C5209o2 c5209o2) {
        AbstractC10379bz0.m10865q(c4955da, C5126m4.i.f35990s0);
        AbstractC10379bz0.m10865q(c5402w8, "adContainer");
        AbstractC10379bz0.m10865q(c5209o2, "auctionDataReporter");
        C5008g3 c5008g3 = new C5008g3(c4955da, c5402w8, c5209o2, this.f30318a, null, null, null, null, null, 496, null);
        Context context = c5008g3.m21783d().getContext();
        AbstractC10379bz0.m10864p(context, "getContext(...)");
        BannerAdView bannerAdView = new BannerAdView(context);
        bannerAdView.f41391a = c5008g3;
        c5008g3.m21779a(new WeakReference<>(bannerAdView));
        c5008g3.m21781b(new WeakReference<>(bannerAdView));
        return bannerAdView;
    }
}
