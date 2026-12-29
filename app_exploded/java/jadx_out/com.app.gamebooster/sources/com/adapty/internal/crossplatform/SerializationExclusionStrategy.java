package com.adapty.internal.crossplatform;

import com.adapty.internal.domain.models.BackendProduct;
import com.adapty.models.AdaptyRemoteConfig;
import com.android.billingclient.api.ProductDetails;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.task.C6282f;
import java.lang.reflect.Field;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.C13827x60;

@Metadata(m32049d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000B\u0007¢\u0006\u0004\b\u0001\u0010\u0002J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00020\u00052\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\bH\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m32050d2 = {"Lcom/adapty/internal/crossplatform/SerializationExclusionStrategy;", "<init>", "()V", "Lx60;", C6282f.f42590e, "", "shouldSkipField", "(Lx60;)Z", "Ljava/lang/Class;", "clazz", "shouldSkipClass", "(Ljava/lang/Class;)Z", "crossplatform_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class SerializationExclusionStrategy {
    public boolean shouldSkipClass(Class<?> clazz) {
        AbstractC10379bz0.m10865q(clazz, "clazz");
        return clazz.equals(ProductDetails.class);
    }

    public boolean shouldSkipField(C13827x60 f) {
        AbstractC10379bz0.m10865q(f, C6282f.f42590e);
        Field field = f.f60134a;
        if (AbstractC10379bz0.m10859k(field.getDeclaringClass(), AdaptyRemoteConfig.class) && AbstractC10379bz0.m10859k(field.getName(), "dataMap")) {
            return true;
        }
        if (AbstractC10379bz0.m10859k(field.getDeclaringClass(), BackendProduct.class) && AbstractC10379bz0.m10859k(field.getName(), "paywallProductIndex")) {
            return true;
        }
        return AbstractC10379bz0.m10859k(field.getDeclaringClass(), BackendProduct.class) && AbstractC10379bz0.m10859k(field.getName(), "duration");
    }
}
