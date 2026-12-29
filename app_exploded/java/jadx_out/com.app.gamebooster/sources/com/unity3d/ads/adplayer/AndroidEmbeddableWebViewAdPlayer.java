package com.unity3d.ads.adplayer;

import android.content.Context;
import android.view.View;
import android.webkit.WebView;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.ironsource.C5383v8;
import com.unity3d.ads.core.data.datasource.LifecycleDataSource;
import com.unity3d.ads.core.data.repository.OpenMeasurementRepository;
import com.unity3d.services.ads.offerwall.OfferwallEvent;
import com.unity3d.services.banners.BannerView;
import com.unity3d.services.banners.BannerViewCache;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC13263th0;
import p000.AbstractC13935xn2;
import p000.AbstractC1676ZI;
import p000.InterfaceC1218SG;
import p000.InterfaceC13999y90;
import p000.InterfaceC8489yF;

@Metadata(m32049d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B7\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0013H\u0096@¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0013H\u0096A¢\u0006\u0004\b\u0018\u0010\u0017J(\u0010\u001c\u001a\u00020\u00132\u0016\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u001a\u0018\u00010\u0019H\u0096A¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0013H\u0096\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0018\u0010\"\u001a\u00020\u00132\u0006\u0010!\u001a\u00020 H\u0096A¢\u0006\u0004\b\"\u0010#J\u0018\u0010%\u001a\u00020\u00132\u0006\u0010$\u001a\u00020 H\u0096A¢\u0006\u0004\b%\u0010#J\u0018\u0010'\u001a\u00020\u00132\u0006\u0010&\u001a\u00020 H\u0096A¢\u0006\u0004\b'\u0010#J\u0010\u0010(\u001a\u00020\u0013H\u0096A¢\u0006\u0004\b(\u0010\u0017J\u0018\u0010+\u001a\u00020\u00132\u0006\u0010*\u001a\u00020)H\u0096A¢\u0006\u0004\b+\u0010,J\u0018\u0010/\u001a\u00020\u00132\u0006\u0010.\u001a\u00020-H\u0096A¢\u0006\u0004\b/\u00100J\u0018\u00101\u001a\u00020\u00132\u0006\u0010.\u001a\u00020-H\u0096A¢\u0006\u0004\b1\u00100J\u0018\u00102\u001a\u00020\u00132\u0006\u0010.\u001a\u00020-H\u0096A¢\u0006\u0004\b2\u00100J\u0018\u00104\u001a\u00020\u00132\u0006\u00103\u001a\u00020\u0005H\u0096A¢\u0006\u0004\b4\u00105J\u0018\u00107\u001a\u00020\u00132\u0006\u00103\u001a\u000206H\u0096A¢\u0006\u0004\b7\u00108R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u00109R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010:R\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010;\u001a\u0004\b<\u0010=R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010>R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010?R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010@R\u0014\u0010D\u001a\u00020A8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bB\u0010CR\u001a\u0010I\u001a\b\u0012\u0004\u0012\u00020F0E8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bG\u0010HR\u001a\u0010L\u001a\b\u0012\u0004\u0012\u00020J0E8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bK\u0010HR\u001a\u0010O\u001a\b\u0012\u0004\u0012\u00020M0E8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bN\u0010H¨\u0006P"}, m32050d2 = {"Lcom/unity3d/ads/adplayer/AndroidEmbeddableWebViewAdPlayer;", "Lcom/unity3d/ads/adplayer/AdPlayer;", "Lcom/unity3d/ads/adplayer/EmbeddableAdPlayer;", "Lcom/unity3d/ads/adplayer/WebViewAdPlayer;", "webViewAdPlayer", "", "opportunityId", "Lcom/unity3d/ads/adplayer/WebViewContainer;", "webViewContainer", "Lcom/unity3d/ads/core/data/repository/OpenMeasurementRepository;", "openMeasurementRepository", "Lcom/unity3d/ads/core/data/datasource/LifecycleDataSource;", "lifecycleDataSource", "Landroid/content/Context;", "context", "<init>", "(Lcom/unity3d/ads/adplayer/WebViewAdPlayer;Ljava/lang/String;Lcom/unity3d/ads/adplayer/WebViewContainer;Lcom/unity3d/ads/core/data/repository/OpenMeasurementRepository;Lcom/unity3d/ads/core/data/datasource/LifecycleDataSource;Landroid/content/Context;)V", "Lcom/unity3d/ads/adplayer/ShowOptions;", "showOptions", "LTi2;", "show", "(Lcom/unity3d/ads/adplayer/ShowOptions;)V", "destroy", "(LyF;)Ljava/lang/Object;", "prepare", "", "", "unityAdsShowOptions", "requestShow", "(Ljava/util/Map;LyF;)Ljava/lang/Object;", "dispatchShowCompleted", "()V", "", "isMuted", "sendMuteChange", "(ZLyF;)Ljava/lang/Object;", C5383v8.f38077k, "sendVisibilityChange", "isFocused", "sendFocusChange", "sendActivityDestroyed", "", "volume", "sendVolumeChange", "(DLyF;)Ljava/lang/Object;", "", "value", "sendUserConsentChange", "([BLyF;)Ljava/lang/Object;", "sendPrivacyFsmChange", "onAllowedPiiChange", "event", "onBroadcastEvent", "(Ljava/lang/String;LyF;)Ljava/lang/Object;", "Lcom/unity3d/services/ads/offerwall/OfferwallEvent;", "sendOfferwallEvent", "(Lcom/unity3d/services/ads/offerwall/OfferwallEvent;LyF;)Ljava/lang/Object;", "Lcom/unity3d/ads/adplayer/WebViewAdPlayer;", "Ljava/lang/String;", "Lcom/unity3d/ads/adplayer/WebViewContainer;", "getWebViewContainer", "()Lcom/unity3d/ads/adplayer/WebViewContainer;", "Lcom/unity3d/ads/core/data/repository/OpenMeasurementRepository;", "Lcom/unity3d/ads/core/data/datasource/LifecycleDataSource;", "Landroid/content/Context;", "LSG;", "getScope", "()LSG;", "scope", "Ly90;", "Lcom/unity3d/ads/core/data/model/ShowEvent;", "getOnShowEvent", "()Ly90;", "onShowEvent", "Lcom/unity3d/ads/core/data/model/OfferwallShowEvent;", "getOnOfferwallEvent", "onOfferwallEvent", "Lcom/unity3d/ads/adplayer/model/LoadEvent;", "getOnLoadEvent", "onLoadEvent", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AndroidEmbeddableWebViewAdPlayer implements AdPlayer, EmbeddableAdPlayer {
    private final Context context;
    private final LifecycleDataSource lifecycleDataSource;
    private final OpenMeasurementRepository openMeasurementRepository;
    private final String opportunityId;
    private final WebViewAdPlayer webViewAdPlayer;
    private final WebViewContainer webViewContainer;

    public AndroidEmbeddableWebViewAdPlayer(WebViewAdPlayer webViewAdPlayer, String str, WebViewContainer webViewContainer, OpenMeasurementRepository openMeasurementRepository, LifecycleDataSource lifecycleDataSource, Context context) {
        AbstractC10379bz0.m10865q(webViewAdPlayer, "webViewAdPlayer");
        AbstractC10379bz0.m10865q(str, "opportunityId");
        AbstractC10379bz0.m10865q(webViewContainer, "webViewContainer");
        AbstractC10379bz0.m10865q(openMeasurementRepository, "openMeasurementRepository");
        AbstractC10379bz0.m10865q(lifecycleDataSource, "lifecycleDataSource");
        AbstractC10379bz0.m10865q(context, "context");
        this.webViewAdPlayer = webViewAdPlayer;
        this.opportunityId = str;
        this.webViewContainer = webViewContainer;
        this.openMeasurementRepository = openMeasurementRepository;
        this.lifecycleDataSource = lifecycleDataSource;
        this.context = context;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0076, code lost:
    
        if (com.unity3d.ads.adplayer.AdPlayer.DefaultImpls.destroy(r7, r0) == r1) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0078, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x006d, code lost:
    
        if (r8.destroy(r0) != r1) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0060, code lost:
    
        if (p000.FB1.m2152Y(1000, r0) == r1) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // com.unity3d.ads.adplayer.AdPlayer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object destroy(p000.InterfaceC8489yF r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof com.unity3d.ads.adplayer.AndroidEmbeddableWebViewAdPlayer$destroy$1
            if (r0 == 0) goto L13
            r0 = r8
            com.unity3d.ads.adplayer.AndroidEmbeddableWebViewAdPlayer$destroy$1 r0 = (com.unity3d.ads.adplayer.AndroidEmbeddableWebViewAdPlayer$destroy$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.unity3d.ads.adplayer.AndroidEmbeddableWebViewAdPlayer$destroy$1 r0 = new com.unity3d.ads.adplayer.AndroidEmbeddableWebViewAdPlayer$destroy$1
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3d
            if (r2 == r5) goto L39
            if (r2 == r4) goto L35
            if (r2 != r3) goto L2d
            p000.AbstractC13426uh0.m34954S(r8)
            goto L79
        L2d:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L35:
            p000.AbstractC13426uh0.m34954S(r8)
            goto L70
        L39:
            p000.AbstractC13426uh0.m34954S(r8)
            goto L63
        L3d:
            p000.AbstractC13426uh0.m34954S(r8)
            com.unity3d.ads.adplayer.WebViewAdPlayer r8 = r7.webViewAdPlayer
            r8.dispatchShowCompleted()
            com.unity3d.ads.core.data.repository.OpenMeasurementRepository r8 = r7.openMeasurementRepository
            java.lang.String r2 = r7.opportunityId
            java.lang.String r6 = "<this>"
            p000.AbstractC10379bz0.m10865q(r2, r6)
            rs r2 = p000.AbstractC8264us.m35000j(r2)
            boolean r8 = r8.hasSessionFinished(r2)
            if (r8 == 0) goto L63
            r0.label = r5
            r5 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r8 = p000.FB1.m2152Y(r5, r0)
            if (r8 != r1) goto L63
            goto L78
        L63:
            com.unity3d.ads.adplayer.WebViewContainer r8 = r7.getWebViewContainer()
            r0.label = r4
            java.lang.Object r8 = r8.destroy(r0)
            if (r8 != r1) goto L70
            goto L78
        L70:
            r0.label = r3
            java.lang.Object r8 = com.unity3d.ads.adplayer.AdPlayer.DefaultImpls.destroy(r7, r0)
            if (r8 != r1) goto L79
        L78:
            return r1
        L79:
            Ti2 r8 = p000.Ti2.f14964a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.adplayer.AndroidEmbeddableWebViewAdPlayer.destroy(yF):java.lang.Object");
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public void dispatchShowCompleted() {
        this.webViewAdPlayer.dispatchShowCompleted();
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public InterfaceC13999y90 getOnLoadEvent() {
        return this.webViewAdPlayer.getOnLoadEvent();
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public InterfaceC13999y90 getOnOfferwallEvent() {
        return this.webViewAdPlayer.getOnOfferwallEvent();
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public InterfaceC13999y90 getOnShowEvent() {
        return this.webViewAdPlayer.getOnShowEvent();
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public InterfaceC1218SG getScope() {
        return this.webViewAdPlayer.getScope();
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public WebViewContainer getWebViewContainer() {
        return this.webViewContainer;
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public Object onAllowedPiiChange(byte[] bArr, InterfaceC8489yF interfaceC8489yF) {
        return this.webViewAdPlayer.onAllowedPiiChange(bArr, interfaceC8489yF);
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public Object onBroadcastEvent(String str, InterfaceC8489yF interfaceC8489yF) {
        return this.webViewAdPlayer.onBroadcastEvent(str, interfaceC8489yF);
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public Object prepare(InterfaceC8489yF interfaceC8489yF) {
        return this.webViewAdPlayer.prepare(interfaceC8489yF);
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public Object requestShow(Map<String, ? extends Object> map, InterfaceC8489yF interfaceC8489yF) {
        return this.webViewAdPlayer.requestShow(map, interfaceC8489yF);
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public Object sendActivityDestroyed(InterfaceC8489yF interfaceC8489yF) {
        return this.webViewAdPlayer.sendActivityDestroyed(interfaceC8489yF);
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public Object sendFocusChange(boolean z, InterfaceC8489yF interfaceC8489yF) {
        return this.webViewAdPlayer.sendFocusChange(z, interfaceC8489yF);
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public Object sendMuteChange(boolean z, InterfaceC8489yF interfaceC8489yF) {
        return this.webViewAdPlayer.sendMuteChange(z, interfaceC8489yF);
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public Object sendOfferwallEvent(OfferwallEvent offerwallEvent, InterfaceC8489yF interfaceC8489yF) {
        return this.webViewAdPlayer.sendOfferwallEvent(offerwallEvent, interfaceC8489yF);
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public Object sendPrivacyFsmChange(byte[] bArr, InterfaceC8489yF interfaceC8489yF) {
        return this.webViewAdPlayer.sendPrivacyFsmChange(bArr, interfaceC8489yF);
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public Object sendUserConsentChange(byte[] bArr, InterfaceC8489yF interfaceC8489yF) {
        return this.webViewAdPlayer.sendUserConsentChange(bArr, interfaceC8489yF);
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public Object sendVisibilityChange(boolean z, InterfaceC8489yF interfaceC8489yF) {
        return this.webViewAdPlayer.sendVisibilityChange(z, interfaceC8489yF);
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public Object sendVolumeChange(double d, InterfaceC8489yF interfaceC8489yF) {
        return this.webViewAdPlayer.sendVolumeChange(d, interfaceC8489yF);
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public void show(final ShowOptions showOptions) {
        AbstractC10379bz0.m10865q(showOptions, "showOptions");
        if (!(showOptions instanceof AndroidShowOptions)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        BannerViewCache bannerViewCache = BannerViewCache.getInstance();
        BannerView bannerView = bannerViewCache.getBannerView(this.opportunityId);
        if (bannerView == null) {
            throw new IllegalStateException((bannerViewCache.isBannerViewDeleted(this.opportunityId) ? "BannerView has been deleted" : "BannerView not found").toString());
        }
        AbstractC13263th0.m34687G(AbstractC1676ZI.m8924c(), null, null, new AndroidEmbeddableWebViewAdPlayer$show$1(this, bannerView, null), 3);
        final WebView webView = getWebViewContainer().getWebView();
        WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
        if (webView.isAttachedToWindow()) {
            AbstractC13263th0.m34687G(this.webViewAdPlayer.getScope(), null, null, new AndroidEmbeddableWebViewAdPlayer$show$2$1(this, showOptions, null), 3);
            if (webView.isAttachedToWindow()) {
                webView.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC5700x3d8f0a64(webView, this));
            } else {
                AbstractC13263th0.m34687G(this.webViewAdPlayer.getScope(), null, null, new AndroidEmbeddableWebViewAdPlayer$show$2$2$1(this, null), 3);
            }
        } else {
            webView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.unity3d.ads.adplayer.AndroidEmbeddableWebViewAdPlayer$show$$inlined$doOnAttach$1
                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewAttachedToWindow(View view) {
                    AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
                    webView.removeOnAttachStateChangeListener(this);
                    AbstractC13263th0.m34687G(this.webViewAdPlayer.getScope(), null, null, new AndroidEmbeddableWebViewAdPlayer$show$2$1(this, showOptions, null), 3);
                    WeakHashMap weakHashMap2 = AbstractC13935xn2.f60606a;
                    if (view.isAttachedToWindow()) {
                        view.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC5700x3d8f0a64(view, this));
                    } else {
                        AbstractC13263th0.m34687G(this.webViewAdPlayer.getScope(), null, null, new AndroidEmbeddableWebViewAdPlayer$show$2$2$1(this, null), 3);
                    }
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewDetachedFromWindow(View view) {
                    AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
                }
            });
        }
        AbstractC13263th0.m34687G(AbstractC1676ZI.m8924c(), null, null, new AndroidEmbeddableWebViewAdPlayer$show$3(bannerView, this, null), 3);
    }
}
