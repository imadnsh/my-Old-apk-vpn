package com.adapty.internal.utils;

import com.adapty.internal.crossplatform.AdaptyImmutableMapTypeAdapterFactory;
import com.adapty.models.AdaptySubscriptionUpdateParameters;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, m32050d2 = {"Lcom/adapty/internal/utils/ReplacementModeMapper;", "", "()V", AdaptyImmutableMapTypeAdapterFactory.MAP, "", "replacementMode", "Lcom/adapty/models/AdaptySubscriptionUpdateParameters$ReplacementMode;", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class ReplacementModeMapper {

    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AdaptySubscriptionUpdateParameters.ReplacementMode.values().length];
            try {
                iArr[AdaptySubscriptionUpdateParameters.ReplacementMode.WITH_TIME_PRORATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AdaptySubscriptionUpdateParameters.ReplacementMode.WITHOUT_PRORATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AdaptySubscriptionUpdateParameters.ReplacementMode.CHARGE_PRORATED_PRICE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AdaptySubscriptionUpdateParameters.ReplacementMode.DEFERRED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AdaptySubscriptionUpdateParameters.ReplacementMode.CHARGE_FULL_PRICE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final int map(AdaptySubscriptionUpdateParameters.ReplacementMode replacementMode) {
        AbstractC10379bz0.m10865q(replacementMode, "replacementMode");
        int i = WhenMappings.$EnumSwitchMapping$0[replacementMode.ordinal()];
        int i2 = 1;
        if (i != 1) {
            i2 = 3;
            if (i != 2) {
                if (i == 3) {
                    return 2;
                }
                if (i == 4) {
                    return 6;
                }
                if (i == 5) {
                    return 5;
                }
                throw new NoWhenBranchMatchedException();
            }
        }
        return i2;
    }
}
