package com.unity3d.ads.core.domain;

import com.applovin.sdk.AppLovinMediationProvider;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Locale;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.EnumC1388Ux;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0001¨\u0006\u0004"}, m32050d2 = {"providerName", "", "Lcom/unity3d/ads/core/domain/MediationProviderParser;", "name", "unity-ads_defaultRelease"}, m32051k = 2, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class MediationProviderParserKt {

    @Metadata(m32051k = 3, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[EnumC1388Ux.values().length];
            try {
                iArr[4] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[3] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[2] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final String providerName(MediationProviderParser mediationProviderParser, String str) {
        AbstractC10379bz0.m10865q(mediationProviderParser, "<this>");
        AbstractC10379bz0.m10865q(str, "name");
        int ordinal = mediationProviderParser.invoke(str).ordinal();
        if (ordinal == 2) {
            return AppLovinMediationProvider.ADMOB;
        }
        if (ordinal == 3) {
            return AppLovinMediationProvider.MAX;
        }
        if (ordinal == 4) {
            return "levelplay";
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        AbstractC10379bz0.m10864p(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }
}
