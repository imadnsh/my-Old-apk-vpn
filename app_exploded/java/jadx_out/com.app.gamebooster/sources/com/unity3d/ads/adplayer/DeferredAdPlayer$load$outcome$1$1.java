package com.unity3d.ads.adplayer;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10379bz0;
import p000.C10319bf0;
import p000.Ti2;

@Metadata(m32051k = 3, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public /* synthetic */ class DeferredAdPlayer$load$outcome$1$1 extends C10319bf0 implements Function1 {
    public DeferredAdPlayer$load$outcome$1$1(Object obj) {
        super(1, 0, DeferredAdPlayer.class, obj, "onWebViewCreated", "onWebViewCreated(Lcom/unity3d/ads/adplayer/AdPlayer;)V");
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((AdPlayer) obj);
        return Ti2.f14964a;
    }

    public final void invoke(AdPlayer adPlayer) {
        AbstractC10379bz0.m10865q(adPlayer, "p0");
        ((DeferredAdPlayer) this.receiver).onWebViewCreated(adPlayer);
    }
}
