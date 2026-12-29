package com.unity3d.ads.core.domain;

import com.google.protobuf.AbstractC3086e;
import com.unity3d.ads.core.configuration.AndroidManifestIntPropertyReader;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.E62;
import p000.F62;

@Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0096\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\t¨\u0006\u000b"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/AndroidTestDataInfo;", "Lcom/unity3d/ads/core/domain/GetTestDataInfo;", "Lcom/unity3d/ads/core/configuration/AndroidManifestIntPropertyReader;", "androidManifestIntPropertyReader", "<init>", "(Lcom/unity3d/ads/core/configuration/AndroidManifestIntPropertyReader;)V", "LF62;", "invoke", "()LF62;", "Lcom/unity3d/ads/core/configuration/AndroidManifestIntPropertyReader;", "Companion", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class AndroidTestDataInfo implements GetTestDataInfo {
    public static final String EXCHANGE_TEST_MODE = "ExchangeTestMode";
    private final AndroidManifestIntPropertyReader androidManifestIntPropertyReader;

    public AndroidTestDataInfo(AndroidManifestIntPropertyReader androidManifestIntPropertyReader) {
        AbstractC10379bz0.m10865q(androidManifestIntPropertyReader, "androidManifestIntPropertyReader");
        this.androidManifestIntPropertyReader = androidManifestIntPropertyReader;
    }

    @Override // com.unity3d.ads.core.domain.GetTestDataInfo
    public F62 invoke() {
        E62 m2089g = F62.m2089g();
        AbstractC10379bz0.m10864p(m2089g, "newBuilder(...)");
        Integer propertyByName = this.androidManifestIntPropertyReader.getPropertyByName(EXCHANGE_TEST_MODE);
        if (propertyByName != null) {
            m2089g.m1782b(propertyByName.intValue());
        }
        AbstractC3086e build = m2089g.build();
        AbstractC10379bz0.m10864p(build, "build(...)");
        F62 f62 = (F62) build;
        if (f62.m2090f()) {
            return f62;
        }
        return null;
    }
}
