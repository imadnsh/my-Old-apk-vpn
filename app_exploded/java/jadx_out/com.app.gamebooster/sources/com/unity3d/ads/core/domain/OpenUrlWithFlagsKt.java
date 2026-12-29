package com.unity3d.ads.core.domain;

import com.vungle.ads.internal.protos.Sdk;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001f\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0001¢\u0006\u0002\u0010\u0005\"\u000e\u0010\u0006\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m32050d2 = {"maskFor", "", "", "Lcom/unity3d/ads/core/domain/LaunchFlag;", "sdkInt", "(Ljava/util/List;I)Ljava/lang/Integer;", "GRANT_FLAGS", "unity-ads_defaultRelease"}, m32051k = 2, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class OpenUrlWithFlagsKt {
    private static final int GRANT_FLAGS = 195;

    public static final Integer maskFor(List<LaunchFlag> list, int i) {
        AbstractC10379bz0.m10865q(list, "<this>");
        int i2 = 0;
        if (list.isEmpty()) {
            return 0;
        }
        List<LaunchFlag> list2 = list;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                if (((LaunchFlag) it.next()).getMinSdk() > i) {
                    return null;
                }
            }
        }
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            i2 |= ((LaunchFlag) it2.next()).getValue();
        }
        Integer valueOf = Integer.valueOf((~GRANT_FLAGS) & i2);
        if (valueOf.intValue() != 0) {
            return valueOf;
        }
        return null;
    }
}
