package com.unity3d.ads.core.domain;

import com.unity3d.ads.core.data.model.exception.InitializationException;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC0685KG;
import p000.AbstractC10379bz0;
import p000.AbstractC13263th0;
import p000.AbstractC1676ZI;

@Metadata(m32049d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\r¨\u0006\u000e"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/TriggerInitializeListener;", "", "LKG;", "coroutineDispatcher", "<init>", "(LKG;)V", "LTi2;", "success", "()V", "Lcom/unity3d/ads/core/data/model/exception/InitializationException;", "e", "error", "(Lcom/unity3d/ads/core/data/model/exception/InitializationException;)V", "LKG;", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class TriggerInitializeListener {
    private final AbstractC0685KG coroutineDispatcher;

    public TriggerInitializeListener(AbstractC0685KG abstractC0685KG) {
        AbstractC10379bz0.m10865q(abstractC0685KG, "coroutineDispatcher");
        this.coroutineDispatcher = abstractC0685KG;
    }

    public final void error(InitializationException e) {
        AbstractC10379bz0.m10865q(e, "e");
        AbstractC13263th0.m34687G(AbstractC1676ZI.m8923b(this.coroutineDispatcher), null, null, new TriggerInitializeListener$error$1(e, null), 3);
    }

    public final void success() {
        AbstractC13263th0.m34687G(AbstractC1676ZI.m8923b(this.coroutineDispatcher), null, null, new TriggerInitializeListener$success$1(null), 3);
    }
}
