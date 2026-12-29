package com.unity3d.ads.core.domain.events;

import com.google.protobuf.AbstractC3086e;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.C7740nT;
import p000.C7811oT;
import p000.C7891pT;

@Metadata(m32049d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0086\u0002¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/events/GetDiagnosticEventBatchRequest;", "", "<init>", "()V", "", "LnT;", "diagnosticEvents", "LpT;", "invoke", "(Ljava/util/List;)LpT;", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class GetDiagnosticEventBatchRequest {
    public final C7891pT invoke(List<C7740nT> diagnosticEvents) {
        AbstractC10379bz0.m10865q(diagnosticEvents, "diagnosticEvents");
        C7811oT m33230i = C7891pT.m33230i();
        AbstractC10379bz0.m10864p(m33230i, "newBuilder(...)");
        AbstractC10379bz0.m10864p(m33230i.m33001d(), "getBatchList(...)");
        m33230i.m32999b(diagnosticEvents);
        AbstractC3086e build = m33230i.build();
        AbstractC10379bz0.m10864p(build, "build(...)");
        return (C7891pT) build;
    }
}
