package com.unity3d.ads.core.domain;

import com.unity3d.ads.core.data.model.LoadConfigurationInternal;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC8264us;
import p000.C8002r5;
import p000.InterfaceC8489yF;

@Metadata(m32049d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J8\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bH¦B¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/GetAdRequest;", "", "", "placement", "Lus;", "impressionOpportunity", "Lr5;", "size", "Lcom/unity3d/ads/core/data/model/LoadConfigurationInternal;", "loadConfiguration", "Lnj2;", "invoke", "(Ljava/lang/String;Lus;Lr5;Lcom/unity3d/ads/core/data/model/LoadConfigurationInternal;LyF;)Ljava/lang/Object;", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public interface GetAdRequest {

    @Metadata(m32051k = 3, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class DefaultImpls {
        public static /* synthetic */ Object invoke$default(GetAdRequest getAdRequest, String str, AbstractC8264us abstractC8264us, C8002r5 c8002r5, LoadConfigurationInternal loadConfigurationInternal, InterfaceC8489yF interfaceC8489yF, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: invoke");
            }
            if ((i & 4) != 0) {
                c8002r5 = null;
            }
            if ((i & 8) != 0) {
                loadConfigurationInternal = null;
            }
            return getAdRequest.invoke(str, abstractC8264us, c8002r5, loadConfigurationInternal, interfaceC8489yF);
        }
    }

    Object invoke(String str, AbstractC8264us abstractC8264us, C8002r5 c8002r5, LoadConfigurationInternal loadConfigurationInternal, InterfaceC8489yF interfaceC8489yF);
}
