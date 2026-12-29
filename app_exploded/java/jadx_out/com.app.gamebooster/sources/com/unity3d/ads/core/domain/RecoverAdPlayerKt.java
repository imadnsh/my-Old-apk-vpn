package com.unity3d.ads.core.domain;

import com.unity3d.ads.adplayer.AdPlayer;
import com.unity3d.ads.adplayer.DeferredAdPlayer;
import com.unity3d.ads.adplayer.WebViewContainer;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.InterfaceC10711e02;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\"\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0000\u0010\u0003¨\u0006\u0004"}, m32050d2 = {"isRenderProcessGone", "", "Lcom/unity3d/ads/adplayer/AdPlayer;", "(Lcom/unity3d/ads/adplayer/AdPlayer;)Z", "unity-ads_defaultRelease"}, m32051k = 2, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class RecoverAdPlayerKt {
    public static final boolean isRenderProcessGone(AdPlayer adPlayer) {
        InterfaceC10711e02 isRenderProcessGone;
        AbstractC10379bz0.m10865q(adPlayer, "<this>");
        if (!(adPlayer instanceof DeferredAdPlayer)) {
            return ((Boolean) adPlayer.getWebViewContainer().getIsRenderProcessGone().getValue()).booleanValue();
        }
        WebViewContainer createdWebViewContainer = ((DeferredAdPlayer) adPlayer).getCreatedWebViewContainer();
        return (createdWebViewContainer == null || (isRenderProcessGone = createdWebViewContainer.getIsRenderProcessGone()) == null || !((Boolean) isRenderProcessGone.getValue()).booleanValue()) ? false : true;
    }
}
