package com.unity3d.ads.core.domain;

import com.ironsource.C5126m4;
import com.unity3d.ads.core.data.datasource.PrivacyDeviceInfoDataSource;
import com.unity3d.ads.core.log.Logger;
import com.vungle.ads.internal.protos.Sdk;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import p000.AbstractC0685KG;
import p000.AbstractC10379bz0;
import p000.AbstractC13263th0;
import p000.InterfaceC1218SG;

@Metadata(m32049d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0013R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0014R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/AndroidWarmNonInitSignals;", "Lcom/unity3d/ads/core/domain/WarmNonInitSignals;", "LSG;", "warmUpScope", "LKG;", "ioDispatcher", "Lcom/unity3d/ads/core/data/datasource/PrivacyDeviceInfoDataSource;", "privacyDeviceInfoDataSource", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "sendDiagnosticEvent", "Lcom/unity3d/ads/core/log/Logger;", "logger", "<init>", "(LSG;LKG;Lcom/unity3d/ads/core/data/datasource/PrivacyDeviceInfoDataSource;Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;Lcom/unity3d/ads/core/log/Logger;)V", "LTi2;", "invoke", "()V", "LSG;", "LKG;", "Lcom/unity3d/ads/core/data/datasource/PrivacyDeviceInfoDataSource;", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "Lcom/unity3d/ads/core/log/Logger;", "Ljava/util/concurrent/atomic/AtomicBoolean;", C5126m4.i.f35966g0, "Ljava/util/concurrent/atomic/AtomicBoolean;", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class AndroidWarmNonInitSignals implements WarmNonInitSignals {
    private final AbstractC0685KG ioDispatcher;
    private final Logger logger;
    private final PrivacyDeviceInfoDataSource privacyDeviceInfoDataSource;
    private final SendDiagnosticEvent sendDiagnosticEvent;
    private final AtomicBoolean started;
    private final InterfaceC1218SG warmUpScope;

    public AndroidWarmNonInitSignals(InterfaceC1218SG interfaceC1218SG, AbstractC0685KG abstractC0685KG, PrivacyDeviceInfoDataSource privacyDeviceInfoDataSource, SendDiagnosticEvent sendDiagnosticEvent, Logger logger) {
        AbstractC10379bz0.m10865q(interfaceC1218SG, "warmUpScope");
        AbstractC10379bz0.m10865q(abstractC0685KG, "ioDispatcher");
        AbstractC10379bz0.m10865q(privacyDeviceInfoDataSource, "privacyDeviceInfoDataSource");
        AbstractC10379bz0.m10865q(sendDiagnosticEvent, "sendDiagnosticEvent");
        AbstractC10379bz0.m10865q(logger, "logger");
        this.warmUpScope = interfaceC1218SG;
        this.ioDispatcher = abstractC0685KG;
        this.privacyDeviceInfoDataSource = privacyDeviceInfoDataSource;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.logger = logger;
        this.started = new AtomicBoolean(false);
    }

    @Override // com.unity3d.ads.core.domain.WarmNonInitSignals
    public void invoke() {
        if (this.started.compareAndSet(false, true)) {
            AbstractC13263th0.m34687G(this.warmUpScope, null, null, new AndroidWarmNonInitSignals$invoke$1(this, null), 3);
        }
    }
}
