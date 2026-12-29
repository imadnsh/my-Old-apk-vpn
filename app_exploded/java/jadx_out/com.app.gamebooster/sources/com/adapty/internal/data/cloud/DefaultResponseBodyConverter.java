package com.adapty.internal.data.cloud;

import com.google.android.gms.ads.RequestConfiguration;
import com.ironsource.C5115lf;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.reflect.Type;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.C9696Ti0;

@Metadata(m32049d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J-\u0010\f\u001a\n \u000b*\u0004\u0018\u00018\u00008\u0000\"\u0004\b\u0000\u0010\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000e¨\u0006\u000f"}, m32050d2 = {"Lcom/adapty/internal/data/cloud/DefaultResponseBodyConverter;", "Lcom/adapty/internal/data/cloud/ResponseBodyConverter;", "LTi0;", "gson", "<init>", "(LTi0;)V", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", C5115lf.f35640n, "Ljava/lang/reflect/Type;", "typeOfT", "kotlin.jvm.PlatformType", "convert", "(Ljava/lang/String;Ljava/lang/reflect/Type;)Ljava/lang/Object;", "LTi0;", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class DefaultResponseBodyConverter implements ResponseBodyConverter {
    private final C9696Ti0 gson;

    public DefaultResponseBodyConverter(C9696Ti0 c9696Ti0) {
        AbstractC10379bz0.m10865q(c9696Ti0, "gson");
        this.gson = c9696Ti0;
    }

    @Override // com.adapty.internal.data.cloud.ResponseBodyConverter
    public <T> T convert(String response, Type typeOfT) {
        AbstractC10379bz0.m10865q(response, C5115lf.f35640n);
        AbstractC10379bz0.m10865q(typeOfT, "typeOfT");
        return (T) this.gson.m7075e(response, typeOfT);
    }
}
