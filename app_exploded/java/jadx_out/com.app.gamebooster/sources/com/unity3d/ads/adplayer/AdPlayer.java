package com.unity3d.ads.adplayer;

import com.ironsource.C5383v8;
import com.unity3d.services.ads.offerwall.OfferwallEvent;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;
import kotlin.Metadata;
import p000.A91;
import p000.AbstractC10379bz0;
import p000.AbstractC1676ZI;
import p000.InterfaceC1218SG;
import p000.InterfaceC13999y90;
import p000.InterfaceC8489yF;
import p000.S31;
import p000.Ti2;
import p000.U51;

@Metadata(m32049d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000 =2\u00020\u0001:\u0001=J\u0010\u0010\u0003\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b\u0003\u0010\u0004J(\u0010\b\u001a\u00020\u00022\u0016\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0005H¦@¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H&¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002H\u0097@¢\u0006\u0004\b\u0010\u0010\u0004J\u0018\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011H¦@¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0011H¦@¢\u0006\u0004\b\u0016\u0010\u0014J\u0018\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0011H¦@¢\u0006\u0004\b\u0018\u0010\u0014J\u0010\u0010\u0019\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0019\u0010\u0004J\u0018\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u001aH¦@¢\u0006\u0004\b\u001c\u0010\u001dJ\u0018\u0010 \u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u001eH¦@¢\u0006\u0004\b \u0010!J\u0018\u0010\"\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u001eH¦@¢\u0006\u0004\b\"\u0010!J\u0018\u0010#\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u001eH¦@¢\u0006\u0004\b#\u0010!J\u0018\u0010%\u001a\u00020\u00022\u0006\u0010$\u001a\u00020\u0006H¦@¢\u0006\u0004\b%\u0010&J\u0018\u0010(\u001a\u00020\u00022\u0006\u0010$\u001a\u00020'H¦@¢\u0006\u0004\b(\u0010)R\u0014\u0010-\u001a\u00020*8&X¦\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,R\u0014\u00101\u001a\u00020.8&X¦\u0004¢\u0006\u0006\u001a\u0004\b/\u00100R\u001a\u00106\u001a\b\u0012\u0004\u0012\u000203028&X¦\u0004¢\u0006\u0006\u001a\u0004\b4\u00105R\u001a\u00109\u001a\b\u0012\u0004\u0012\u000207028&X¦\u0004¢\u0006\u0006\u001a\u0004\b8\u00105R\u001a\u0010<\u001a\b\u0012\u0004\u0012\u00020:028&X¦\u0004¢\u0006\u0006\u001a\u0004\b;\u00105¨\u0006>"}, m32050d2 = {"Lcom/unity3d/ads/adplayer/AdPlayer;", "", "LTi2;", "prepare", "(LyF;)Ljava/lang/Object;", "", "", "unityAdsShowOptions", "requestShow", "(Ljava/util/Map;LyF;)Ljava/lang/Object;", "dispatchShowCompleted", "()V", "Lcom/unity3d/ads/adplayer/ShowOptions;", "showOptions", "show", "(Lcom/unity3d/ads/adplayer/ShowOptions;)V", "destroy", "", "isMuted", "sendMuteChange", "(ZLyF;)Ljava/lang/Object;", C5383v8.f38077k, "sendVisibilityChange", "isFocused", "sendFocusChange", "sendActivityDestroyed", "", "volume", "sendVolumeChange", "(DLyF;)Ljava/lang/Object;", "", "value", "sendUserConsentChange", "([BLyF;)Ljava/lang/Object;", "sendPrivacyFsmChange", "onAllowedPiiChange", "event", "onBroadcastEvent", "(Ljava/lang/String;LyF;)Ljava/lang/Object;", "Lcom/unity3d/services/ads/offerwall/OfferwallEvent;", "sendOfferwallEvent", "(Lcom/unity3d/services/ads/offerwall/OfferwallEvent;LyF;)Ljava/lang/Object;", "LSG;", "getScope", "()LSG;", "scope", "Lcom/unity3d/ads/adplayer/WebViewContainer;", "getWebViewContainer", "()Lcom/unity3d/ads/adplayer/WebViewContainer;", "webViewContainer", "Ly90;", "Lcom/unity3d/ads/core/data/model/ShowEvent;", "getOnShowEvent", "()Ly90;", "onShowEvent", "Lcom/unity3d/ads/core/data/model/OfferwallShowEvent;", "getOnOfferwallEvent", "onOfferwallEvent", "Lcom/unity3d/ads/adplayer/model/LoadEvent;", "getOnLoadEvent", "onLoadEvent", "Companion", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public interface AdPlayer {
    public static final String AD_REFRESH_EVENT = "AD_REFRESH";

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;
    public static final int OFFERWALL_EVENT_QUEUE_SIZE = 5;

    @Metadata(m32049d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m32050d2 = {"Lcom/unity3d/ads/adplayer/AdPlayer$Companion;", "", "<init>", "()V", "LS31;", "", "broadcastEventChannel", "LS31;", "getBroadcastEventChannel", "()LS31;", "", "OFFERWALL_EVENT_QUEUE_SIZE", "I", "AD_REFRESH_EVENT", "Ljava/lang/String;", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public static final String AD_REFRESH_EVENT = "AD_REFRESH";
        public static final int OFFERWALL_EVENT_QUEUE_SIZE = 5;
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final S31 broadcastEventChannel = U51.m7245d(0, 0, null, 7);

        private Companion() {
        }

        public final S31 getBroadcastEventChannel() {
            return broadcastEventChannel;
        }
    }

    @Metadata(m32051k = 3, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class DefaultImpls {
        public static Object destroy(AdPlayer adPlayer, InterfaceC8489yF interfaceC8489yF) {
            AbstractC1676ZI.m8932k(adPlayer.getScope(), null);
            return Ti2.f14964a;
        }

        public static Object prepare(AdPlayer adPlayer, InterfaceC8489yF interfaceC8489yF) {
            return Ti2.f14964a;
        }

        public static void show(AdPlayer adPlayer, ShowOptions showOptions) {
            AbstractC10379bz0.m10865q(showOptions, "showOptions");
            throw new A91();
        }
    }

    Object destroy(InterfaceC8489yF interfaceC8489yF);

    void dispatchShowCompleted();

    InterfaceC13999y90 getOnLoadEvent();

    InterfaceC13999y90 getOnOfferwallEvent();

    InterfaceC13999y90 getOnShowEvent();

    InterfaceC1218SG getScope();

    WebViewContainer getWebViewContainer();

    Object onAllowedPiiChange(byte[] bArr, InterfaceC8489yF interfaceC8489yF);

    Object onBroadcastEvent(String str, InterfaceC8489yF interfaceC8489yF);

    Object prepare(InterfaceC8489yF interfaceC8489yF);

    Object requestShow(Map<String, ? extends Object> map, InterfaceC8489yF interfaceC8489yF);

    Object sendActivityDestroyed(InterfaceC8489yF interfaceC8489yF);

    Object sendFocusChange(boolean z, InterfaceC8489yF interfaceC8489yF);

    Object sendMuteChange(boolean z, InterfaceC8489yF interfaceC8489yF);

    Object sendOfferwallEvent(OfferwallEvent offerwallEvent, InterfaceC8489yF interfaceC8489yF);

    Object sendPrivacyFsmChange(byte[] bArr, InterfaceC8489yF interfaceC8489yF);

    Object sendUserConsentChange(byte[] bArr, InterfaceC8489yF interfaceC8489yF);

    Object sendVisibilityChange(boolean z, InterfaceC8489yF interfaceC8489yF);

    Object sendVolumeChange(double d, InterfaceC8489yF interfaceC8489yF);

    void show(ShowOptions showOptions);
}
