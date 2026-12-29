package com.unity3d.services.core.properties;

import com.google.android.gms.ads.RequestConfiguration;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Lazy;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC13019s81;
import p000.InterfaceC13254te0;

@Metadata(m32049d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\fR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\rR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00028\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m32050d2 = {"Lcom/unity3d/services/core/properties/ContextGatedLazy;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlin/Lazy;", "Lcom/unity3d/services/core/properties/ApplicationContextProvider;", "contextProvider", "Lkotlin/Function0;", "initializer", "<init>", "(Lcom/unity3d/services/core/properties/ApplicationContextProvider;Lte0;)V", "", "isInitialized", "()Z", "Lcom/unity3d/services/core/properties/ApplicationContextProvider;", "Lte0;", "cached", "Lkotlin/Lazy;", "getValue", "()Ljava/lang/Object;", "value", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class ContextGatedLazy<T> implements Lazy {
    private final Lazy cached;
    private final ApplicationContextProvider contextProvider;
    private final InterfaceC13254te0 initializer;

    public ContextGatedLazy(ApplicationContextProvider applicationContextProvider, InterfaceC13254te0 interfaceC13254te0) {
        AbstractC10379bz0.m10865q(applicationContextProvider, "contextProvider");
        AbstractC10379bz0.m10865q(interfaceC13254te0, "initializer");
        this.contextProvider = applicationContextProvider;
        this.initializer = interfaceC13254te0;
        this.cached = AbstractC13019s81.m34078U(interfaceC13254te0);
    }

    @Override // kotlin.Lazy
    public T getValue() {
        return (this.cached.isInitialized() || this.contextProvider.getApplicationContext() != null) ? (T) this.cached.getValue() : (T) this.initializer.invoke();
    }

    @Override // kotlin.Lazy
    public boolean isInitialized() {
        return this.cached.isInitialized();
    }
}
