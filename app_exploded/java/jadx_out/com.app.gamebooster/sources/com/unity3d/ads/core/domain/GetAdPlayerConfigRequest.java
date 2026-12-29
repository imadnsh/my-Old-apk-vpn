package com.unity3d.ads.core.domain;

import com.ironsource.C5216o9;
import com.unity3d.ads.core.data.model.LoadConfigurationInternal;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC8264us;
import p000.EnumC6473e5;
import p000.InterfaceC8489yF;

@Metadata(m32049d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J>\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tH¦B¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/GetAdPlayerConfigRequest;", "", "", "placement", "Lus;", "opportunityId", "configToken", "Le5;", C5216o9.f36907f, "Lcom/unity3d/ads/core/data/model/LoadConfigurationInternal;", "loadConfiguration", "Lnj2;", "invoke", "(Ljava/lang/String;Lus;Lus;Le5;Lcom/unity3d/ads/core/data/model/LoadConfigurationInternal;LyF;)Ljava/lang/Object;", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public interface GetAdPlayerConfigRequest {

    @Metadata(m32051k = 3, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class DefaultImpls {
        public static /* synthetic */ Object invoke$default(GetAdPlayerConfigRequest getAdPlayerConfigRequest, String str, AbstractC8264us abstractC8264us, AbstractC8264us abstractC8264us2, EnumC6473e5 enumC6473e5, LoadConfigurationInternal loadConfigurationInternal, InterfaceC8489yF interfaceC8489yF, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: invoke");
            }
            if ((i & 16) != 0) {
                loadConfigurationInternal = null;
            }
            return getAdPlayerConfigRequest.invoke(str, abstractC8264us, abstractC8264us2, enumC6473e5, loadConfigurationInternal, interfaceC8489yF);
        }
    }

    Object invoke(String str, AbstractC8264us abstractC8264us, AbstractC8264us abstractC8264us2, EnumC6473e5 enumC6473e5, LoadConfigurationInternal loadConfigurationInternal, InterfaceC8489yF interfaceC8489yF);
}
