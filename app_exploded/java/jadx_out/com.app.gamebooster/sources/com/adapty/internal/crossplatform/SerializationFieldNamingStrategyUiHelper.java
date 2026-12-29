package com.adapty.internal.crossplatform;

import com.adapty.p007ui.onboardings.AdaptyOnboardingMetaParams;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.task.C6282f;
import java.lang.reflect.Field;
import kotlin.Metadata;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¨\u0006\u0007"}, m32050d2 = {"Lcom/adapty/internal/crossplatform/SerializationFieldNamingStrategyUiHelper;", "", "()V", "translateNameOrSkip", "", C6282f.f42590e, "Ljava/lang/reflect/Field;", "crossplatform_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class SerializationFieldNamingStrategyUiHelper {
    public final String translateNameOrSkip(Field f) {
        if (AbstractC10379bz0.m10859k(f != null ? f.getDeclaringClass() : null, AdaptyOnboardingMetaParams.class) && AbstractC10379bz0.m10859k(f.getName(), "screenClientId")) {
            return "screen_cid";
        }
        return null;
    }
}
