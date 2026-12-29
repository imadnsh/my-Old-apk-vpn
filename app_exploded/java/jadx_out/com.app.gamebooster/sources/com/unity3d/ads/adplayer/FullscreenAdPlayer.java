package com.unity3d.ads.adplayer;

import com.unity3d.ads.adplayer.AdPlayer;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.EnumC1281TG;
import p000.InterfaceC8489yF;
import p000.Ti2;

@Metadata(m32049d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m32050d2 = {"Lcom/unity3d/ads/adplayer/FullscreenAdPlayer;", "Lcom/unity3d/ads/adplayer/AdPlayer;", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public interface FullscreenAdPlayer extends AdPlayer {

    @Metadata(m32051k = 3, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class DefaultImpls {
        public static Object destroy(FullscreenAdPlayer fullscreenAdPlayer, InterfaceC8489yF interfaceC8489yF) {
            Object destroy = AdPlayer.DefaultImpls.destroy(fullscreenAdPlayer, interfaceC8489yF);
            return destroy == EnumC1281TG.f14601a ? destroy : Ti2.f14964a;
        }

        public static Object prepare(FullscreenAdPlayer fullscreenAdPlayer, InterfaceC8489yF interfaceC8489yF) {
            Object prepare = AdPlayer.DefaultImpls.prepare(fullscreenAdPlayer, interfaceC8489yF);
            return prepare == EnumC1281TG.f14601a ? prepare : Ti2.f14964a;
        }

        public static void show(FullscreenAdPlayer fullscreenAdPlayer, ShowOptions showOptions) {
            AbstractC10379bz0.m10865q(showOptions, "showOptions");
            AdPlayer.DefaultImpls.show(fullscreenAdPlayer, showOptions);
        }
    }
}
