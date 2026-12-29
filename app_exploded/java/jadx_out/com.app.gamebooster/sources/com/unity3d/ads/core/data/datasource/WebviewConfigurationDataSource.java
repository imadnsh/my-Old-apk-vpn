package com.unity3d.ads.core.data.datasource;

import com.unity3d.ads.datastore.WebviewConfigurationStore;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.C90;
import p000.EnumC1281TG;
import p000.InterfaceC1284TJ;
import p000.InterfaceC8489yF;
import p000.J90;
import p000.Ti2;

@Metadata(m32049d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0003H\u0086@¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0003H\u0086@¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\r¨\u0006\u000e"}, m32050d2 = {"Lcom/unity3d/ads/core/data/datasource/WebviewConfigurationDataSource;", "", "LTJ;", "Lcom/unity3d/ads/datastore/WebviewConfigurationStore$WebViewConfigurationStore;", "webviewConfigurationStore", "<init>", "(LTJ;)V", "get", "(LyF;)Ljava/lang/Object;", "data", "LTi2;", "set", "(Lcom/unity3d/ads/datastore/WebviewConfigurationStore$WebViewConfigurationStore;LyF;)Ljava/lang/Object;", "LTJ;", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class WebviewConfigurationDataSource {
    private final InterfaceC1284TJ webviewConfigurationStore;

    public WebviewConfigurationDataSource(InterfaceC1284TJ interfaceC1284TJ) {
        AbstractC10379bz0.m10865q(interfaceC1284TJ, "webviewConfigurationStore");
        this.webviewConfigurationStore = interfaceC1284TJ;
    }

    public final Object get(InterfaceC8489yF interfaceC8489yF) {
        return C90.m1051C(new J90(this.webviewConfigurationStore.getData(), new WebviewConfigurationDataSource$get$2(null)), interfaceC8489yF);
    }

    public final Object set(WebviewConfigurationStore.WebViewConfigurationStore webViewConfigurationStore, InterfaceC8489yF interfaceC8489yF) {
        Object mo142a = this.webviewConfigurationStore.mo142a(new WebviewConfigurationDataSource$set$2(webViewConfigurationStore, null), interfaceC8489yF);
        return mo142a == EnumC1281TG.f14601a ? mo142a : Ti2.f14964a;
    }
}
