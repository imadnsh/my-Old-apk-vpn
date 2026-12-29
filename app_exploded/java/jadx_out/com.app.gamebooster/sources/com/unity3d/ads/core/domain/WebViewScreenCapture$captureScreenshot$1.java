package com.unity3d.ads.core.domain;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC0017AF;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;

@InterfaceC6427dM(m28805c = "com.unity3d.ads.core.domain.WebViewScreenCapture", m28806f = "WebViewScreenCapture.kt", m28807l = {Sdk.SDKMetric.SDKMetricType.NATIVE_PLAY_ASSET_TYPE_VALUE, Sdk.SDKMetric.SDKMetricType.NATIVE_PLAY_ASSET_TYPE_VALUE}, m28808m = "captureScreenshot")
@Metadata(m32051k = 3, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class WebViewScreenCapture$captureScreenshot$1 extends AbstractC0017AF {
    double D$0;
    int I$0;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ WebViewScreenCapture this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebViewScreenCapture$captureScreenshot$1(WebViewScreenCapture webViewScreenCapture, InterfaceC8489yF interfaceC8489yF) {
        super(interfaceC8489yF);
        this.this$0 = webViewScreenCapture;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.captureScreenshot(null, 0, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, this);
    }
}
