package com.unity3d.ads.core.domain;

import android.content.Context;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.unity3d.ads.adplayer.AndroidWebViewClient;
import com.unity3d.ads.adplayer.AndroidWebViewContainer;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.services.core.properties.ApplicationContextProvider;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.AbstractC0685KG;
import p000.AbstractC13426uh0;
import p000.EnumC1281TG;
import p000.InterfaceC1218SG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.unity3d.ads.core.domain.AndroidGetWebViewContainerUseCase$invoke$2", m28806f = "AndroidGetWebViewContainerUseCase.kt", m28807l = {}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "Lcom/unity3d/ads/adplayer/AndroidWebViewContainer;", "<anonymous>", "(LSG;)Lcom/unity3d/ads/adplayer/AndroidWebViewContainer;"}, m32051k = 3, m32052mv = {2, 1, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class AndroidGetWebViewContainerUseCase$invoke$2 extends P32 implements Function2 {
    final /* synthetic */ AdObject $adObject;
    final /* synthetic */ InterfaceC1218SG $adPlayerScope;
    final /* synthetic */ AndroidWebViewClient $newWebViewClient;
    int label;
    final /* synthetic */ AndroidGetWebViewContainerUseCase this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidGetWebViewContainerUseCase$invoke$2(AndroidGetWebViewContainerUseCase androidGetWebViewContainerUseCase, AndroidWebViewClient androidWebViewClient, InterfaceC1218SG interfaceC1218SG, AdObject adObject, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.this$0 = androidGetWebViewContainerUseCase;
        this.$newWebViewClient = androidWebViewClient;
        this.$adPlayerScope = interfaceC1218SG;
        this.$adObject = adObject;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new AndroidGetWebViewContainerUseCase$invoke$2(this.this$0, this.$newWebViewClient, this.$adPlayerScope, this.$adObject, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((AndroidGetWebViewContainerUseCase$invoke$2) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        ApplicationContextProvider applicationContextProvider;
        SendWebViewClientErrorDiagnostics sendWebViewClientErrorDiagnostics;
        AbstractC0685KG abstractC0685KG;
        AbstractC0685KG abstractC0685KG2;
        ApplicationContextProvider applicationContextProvider2;
        SendDiagnosticEvent sendDiagnosticEvent;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC13426uh0.m34954S(obj);
        applicationContextProvider = this.this$0.contextProvider;
        Context applicationContext = applicationContextProvider.getApplicationContext();
        if (applicationContext == null) {
            throw new IllegalStateException("AndroidGetWebViewContainerUseCase: ApplicationContext not initialized");
        }
        WebView webView = new WebView(applicationContext);
        AndroidWebViewClient androidWebViewClient = this.$newWebViewClient;
        WebSettings settings = webView.getSettings();
        settings.setAllowFileAccess(false);
        settings.setBlockNetworkImage(false);
        settings.setBlockNetworkLoads(false);
        settings.setBuiltInZoomControls(false);
        settings.setCacheMode(-1);
        settings.setDatabaseEnabled(false);
        settings.setDisplayZoomControls(false);
        settings.setDomStorageEnabled(false);
        settings.setGeolocationEnabled(false);
        settings.setJavaScriptCanOpenWindowsAutomatically(false);
        settings.setJavaScriptEnabled(true);
        settings.setLoadWithOverviewMode(false);
        settings.setLoadsImagesAutomatically(true);
        settings.setMediaPlaybackRequiresUserGesture(false);
        settings.setMixedContentMode(1);
        settings.setNeedInitialFocus(true);
        settings.setSupportMultipleWindows(false);
        settings.setSupportZoom(false);
        settings.setUseWideViewPort(true);
        settings.setMediaPlaybackRequiresUserGesture(false);
        webView.setWebViewClient(androidWebViewClient);
        webView.setHorizontalScrollBarEnabled(false);
        webView.setVerticalScrollBarEnabled(false);
        webView.setInitialScale(0);
        webView.setBackgroundColor(0);
        webView.setBackgroundResource(0);
        AndroidWebViewClient androidWebViewClient2 = this.$newWebViewClient;
        sendWebViewClientErrorDiagnostics = this.this$0.sendWebViewClientErrorDiagnostics;
        abstractC0685KG = this.this$0.mainDispatcher;
        abstractC0685KG2 = this.this$0.defaultDispatcher;
        InterfaceC1218SG interfaceC1218SG = this.$adPlayerScope;
        applicationContextProvider2 = this.this$0.contextProvider;
        AdObject adObject = this.$adObject;
        sendDiagnosticEvent = this.this$0.sendDiagnosticEvent;
        return new AndroidWebViewContainer(webView, androidWebViewClient2, sendWebViewClientErrorDiagnostics, abstractC0685KG, abstractC0685KG2, interfaceC1218SG, applicationContextProvider2, adObject, sendDiagnosticEvent);
    }
}
