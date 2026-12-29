package com.adapty.p007ui.internal.store;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC0017AF;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;

@InterfaceC6427dM(m28805c = "com.adapty.ui.internal.store.DataLoadingEffectHandler$handle$1", m28806f = "DataLoadingEffectHandler.kt", m28807l = {Sdk.SDKMetric.SDKMetricType.AD_BACKGROUND_BEFORE_IMPRESSION_VALUE, Sdk.SDKMetric.SDKMetricType.ASSET_PARTIAL_DOWNLOAD_DURATION_MS_VALUE, Sdk.SDKMetric.SDKMetricType.APP_BACKGROUND_DURING_AD_LOAD_VALUE}, m28808m = "invokeSuspend$loadWithRetry")
@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class DataLoadingEffectHandler$handle$1$loadWithRetry$1 extends AbstractC0017AF {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;

    public DataLoadingEffectHandler$handle$1$loadWithRetry$1(InterfaceC8489yF interfaceC8489yF) {
        super(interfaceC8489yF);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        Object invokeSuspend$loadWithRetry;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        invokeSuspend$loadWithRetry = DataLoadingEffectHandler$handle$1.invokeSuspend$loadWithRetry(null, null, null, this);
        return invokeSuspend$loadWithRetry;
    }
}
