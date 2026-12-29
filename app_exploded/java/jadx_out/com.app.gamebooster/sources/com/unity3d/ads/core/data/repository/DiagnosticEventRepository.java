package com.unity3d.ads.core.data.repository;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.C10235b51;
import p000.C7740nT;
import p000.InterfaceC12085mT1;

@Metadata(m32049d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0004H&¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\f\u0010\rR \u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u000f0\u000e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m32050d2 = {"Lcom/unity3d/ads/core/data/repository/DiagnosticEventRepository;", "", "LnT;", "diagnosticEvent", "LTi2;", "addDiagnosticEvent", "(LnT;)V", "flush", "()V", "clear", "Lb51;", "diagnosticsEventsConfiguration", "configure", "(Lb51;)V", "LmT1;", "", "getDiagnosticEvents", "()LmT1;", "diagnosticEvents", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public interface DiagnosticEventRepository {
    void addDiagnosticEvent(C7740nT diagnosticEvent);

    void clear();

    void configure(C10235b51 diagnosticsEventsConfiguration);

    void flush();

    InterfaceC12085mT1 getDiagnosticEvents();
}
