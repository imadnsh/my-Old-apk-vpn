package com.unity3d.ads.core.domain;

import com.unity3d.ads.core.data.model.AdObject;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import org.json.JSONArray;
import p000.InterfaceC8489yF;
import p000.InterfaceC9040He0;

@Metadata(m32049d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001Jv\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2,\b\u0002\u0010\u0011\u001a&\b\u0001\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\rH¦B¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/CacheFile;", "", "", "url", "Lcom/unity3d/ads/core/data/model/AdObject;", "adObject", "Lorg/json/JSONArray;", "headers", "", HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, "intervalMs", "", "mandatory", "Lkotlin/Function3;", "", "LyF;", "LTi2;", "onProgress", "Lcom/unity3d/ads/core/data/model/CacheResult;", "invoke", "(Ljava/lang/String;Lcom/unity3d/ads/core/data/model/AdObject;Lorg/json/JSONArray;IILjava/lang/Boolean;LHe0;LyF;)Ljava/lang/Object;", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public interface CacheFile {

    @Metadata(m32051k = 3, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class DefaultImpls {
        public static /* synthetic */ Object invoke$default(CacheFile cacheFile, String str, AdObject adObject, JSONArray jSONArray, int i, int i2, Boolean bool, InterfaceC9040He0 interfaceC9040He0, InterfaceC8489yF interfaceC8489yF, int i3, Object obj) {
            InterfaceC9040He0 interfaceC9040He02;
            CacheFile cacheFile2;
            String str2;
            AdObject adObject2;
            JSONArray jSONArray2;
            int i4;
            InterfaceC8489yF interfaceC8489yF2;
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: invoke");
            }
            if ((i3 & 16) != 0) {
                i2 = Integer.MAX_VALUE;
            }
            int i5 = i2;
            Boolean bool2 = (i3 & 32) != 0 ? null : bool;
            if ((i3 & 64) != 0) {
                interfaceC9040He02 = null;
                str2 = str;
                adObject2 = adObject;
                jSONArray2 = jSONArray;
                i4 = i;
                interfaceC8489yF2 = interfaceC8489yF;
                cacheFile2 = cacheFile;
            } else {
                interfaceC9040He02 = interfaceC9040He0;
                cacheFile2 = cacheFile;
                str2 = str;
                adObject2 = adObject;
                jSONArray2 = jSONArray;
                i4 = i;
                interfaceC8489yF2 = interfaceC8489yF;
            }
            return cacheFile2.invoke(str2, adObject2, jSONArray2, i4, i5, bool2, interfaceC9040He02, interfaceC8489yF2);
        }
    }

    Object invoke(String str, AdObject adObject, JSONArray jSONArray, int i, int i2, Boolean bool, InterfaceC9040He0 interfaceC9040He0, InterfaceC8489yF interfaceC8489yF);
}
