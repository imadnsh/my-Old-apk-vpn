package com.unity3d.ads.core.extensions;

import com.unity3d.ads.AdFormat;
import com.unity3d.ads.core.data.model.LoadConfigurationInternal;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import p000.AbstractC10379bz0;
import p000.C8002r5;
import p000.EnumC6473e5;

@Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001f\u0010\u0007\u001a\u00020\u0001*\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m32050d2 = {"Lcom/unity3d/ads/AdFormat;", "Le5;", "toProtoAdFormat", "(Lcom/unity3d/ads/AdFormat;)Le5;", "Lcom/unity3d/ads/core/data/model/LoadConfigurationInternal;", "Lr5;", "bannerSize", "toLoadRequestAdFormat", "(Lcom/unity3d/ads/core/data/model/LoadConfigurationInternal;Lr5;)Le5;", "unity-ads_defaultRelease"}, m32051k = 2, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class AdFormatExtensions {

    @Metadata(m32051k = 3, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AdFormat.values().length];
            try {
                iArr[AdFormat.UNSPECIFIED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AdFormat.BANNER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AdFormat.INTERSTITIAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AdFormat.REWARDED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final EnumC6473e5 toLoadRequestAdFormat(LoadConfigurationInternal loadConfigurationInternal, C8002r5 c8002r5) {
        AdFormat adFormat;
        if (c8002r5 != null) {
            return EnumC6473e5.AD_FORMAT_BANNER;
        }
        if (loadConfigurationInternal == null || (adFormat = loadConfigurationInternal.getAdFormat()) == null) {
            adFormat = AdFormat.UNSPECIFIED;
        }
        return toProtoAdFormat(adFormat);
    }

    public static final EnumC6473e5 toProtoAdFormat(AdFormat adFormat) {
        AbstractC10379bz0.m10865q(adFormat, "<this>");
        int i = WhenMappings.$EnumSwitchMapping$0[adFormat.ordinal()];
        if (i == 1) {
            return EnumC6473e5.AD_FORMAT_UNSPECIFIED;
        }
        if (i == 2) {
            return EnumC6473e5.AD_FORMAT_BANNER;
        }
        if (i == 3) {
            return EnumC6473e5.AD_FORMAT_INTERSTITIAL;
        }
        if (i == 4) {
            return EnumC6473e5.AD_FORMAT_REWARDED;
        }
        throw new NoWhenBranchMatchedException();
    }
}
