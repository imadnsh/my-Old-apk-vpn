package com.unity3d.ads.core.domain;

import com.adapty.internal.crossplatform.AdaptyImmutableMapTypeAdapterFactory;
import com.google.protobuf.AbstractC3086e;
import com.ironsource.C5216o9;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.core.data.model.LoadConfigurationInternal;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC8264us;
import p000.C11638jj2;
import p000.C11801kj2;
import p000.C6541f5;
import p000.C6605g5;
import p000.C6736i5;
import p000.EnumC6473e5;
import p000.InterfaceC8489yF;
import p000.K31;
import p000.MY0;

@Metadata(m32049d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J<\u0010\u0012\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0096B¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015¨\u0006\u0016"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/AndroidGetAdPlayerConfigRequest;", "Lcom/unity3d/ads/core/domain/GetAdPlayerConfigRequest;", "Lcom/unity3d/ads/core/domain/GetUniversalRequestForPayLoad;", "getUniversalRequestForPayLoad", "Lcom/unity3d/ads/core/domain/MediationInfoConverter;", "mediationInfoConverter", "<init>", "(Lcom/unity3d/ads/core/domain/GetUniversalRequestForPayLoad;Lcom/unity3d/ads/core/domain/MediationInfoConverter;)V", "", "placement", "Lus;", "opportunityId", "configToken", "Le5;", C5216o9.f36907f, "Lcom/unity3d/ads/core/data/model/LoadConfigurationInternal;", "loadConfiguration", "Lnj2;", "invoke", "(Ljava/lang/String;Lus;Lus;Le5;Lcom/unity3d/ads/core/data/model/LoadConfigurationInternal;LyF;)Ljava/lang/Object;", "Lcom/unity3d/ads/core/domain/GetUniversalRequestForPayLoad;", "Lcom/unity3d/ads/core/domain/MediationInfoConverter;", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class AndroidGetAdPlayerConfigRequest implements GetAdPlayerConfigRequest {
    private final GetUniversalRequestForPayLoad getUniversalRequestForPayLoad;
    private final MediationInfoConverter mediationInfoConverter;

    public AndroidGetAdPlayerConfigRequest(GetUniversalRequestForPayLoad getUniversalRequestForPayLoad, MediationInfoConverter mediationInfoConverter) {
        AbstractC10379bz0.m10865q(getUniversalRequestForPayLoad, "getUniversalRequestForPayLoad");
        AbstractC10379bz0.m10865q(mediationInfoConverter, "mediationInfoConverter");
        this.getUniversalRequestForPayLoad = getUniversalRequestForPayLoad;
        this.mediationInfoConverter = mediationInfoConverter;
    }

    @Override // com.unity3d.ads.core.domain.GetAdPlayerConfigRequest
    public Object invoke(String str, AbstractC8264us abstractC8264us, AbstractC8264us abstractC8264us2, EnumC6473e5 enumC6473e5, LoadConfigurationInternal loadConfigurationInternal, InterfaceC8489yF interfaceC8489yF) {
        C6605g5 m30187n = C6736i5.m30187n();
        AbstractC10379bz0.m10864p(m30187n, "newBuilder(...)");
        final C6541f5 c6541f5 = new C6541f5(m30187n);
        AbstractC10379bz0.m10865q(abstractC8264us2, "value");
        m30187n.m29691f(abstractC8264us2);
        AbstractC10379bz0.m10865q(str, "value");
        m30187n.m29695j(str);
        AbstractC10379bz0.m10865q(abstractC8264us, "value");
        m30187n.m29692g(abstractC8264us);
        if (enumC6473e5 != null) {
            m30187n.m29690e(enumC6473e5);
        }
        if (loadConfigurationInternal != null) {
            String mediationAdUnitId = loadConfigurationInternal.getMediationAdUnitId();
            if (mediationAdUnitId != null) {
                new K31(c6541f5) { // from class: com.unity3d.ads.core.domain.AndroidGetAdPlayerConfigRequest$invoke$request$1$2$2
                    @Override // p000.InterfaceC10425cF0
                    public Object get() {
                        String m29688c = ((C6541f5) this.receiver).f44644a.m29688c();
                        AbstractC10379bz0.m10864p(m29688c, "getMediationAdUnitId(...)");
                        return m29688c;
                    }

                    @Override // p000.EE0
                    public void set(Object obj) {
                        C6541f5 c6541f52 = (C6541f5) this.receiver;
                        String str2 = (String) obj;
                        c6541f52.getClass();
                        AbstractC10379bz0.m10865q(str2, "value");
                        c6541f52.f44644a.m29693h(str2);
                    }
                }.set(mediationAdUnitId);
            }
            MediationInfo mediationInfo = loadConfigurationInternal.getMediationInfo();
            if (mediationInfo != null) {
                MY0 invoke = this.mediationInfoConverter.invoke(mediationInfo);
                AbstractC10379bz0.m10865q(invoke, "value");
                m30187n.m29694i(invoke);
            }
            AbstractC10379bz0.m10864p(m30187n.m29687b(), "getExtrasMap(...)");
            Map<String, String> extras = loadConfigurationInternal.getExtras();
            AbstractC10379bz0.m10865q(extras, AdaptyImmutableMapTypeAdapterFactory.MAP);
            m30187n.m29689d(extras);
        }
        AbstractC3086e build = m30187n.build();
        AbstractC10379bz0.m10864p(build, "build(...)");
        C11638jj2 m32032u = C11801kj2.m32032u();
        AbstractC10379bz0.m10864p(m32032u, "newBuilder(...)");
        m32032u.m31748d((C6736i5) build);
        AbstractC3086e build2 = m32032u.build();
        AbstractC10379bz0.m10864p(build2, "build(...)");
        return this.getUniversalRequestForPayLoad.invoke((C11801kj2) build2, interfaceC8489yF);
    }
}
