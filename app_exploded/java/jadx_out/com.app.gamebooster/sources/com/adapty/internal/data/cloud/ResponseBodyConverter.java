package com.adapty.internal.data.cloud;

import com.google.android.gms.ads.RequestConfiguration;
import com.ironsource.C5115lf;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.reflect.Type;
import kotlin.Metadata;

@Metadata(m32049d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\ba\u0018\u00002\u00020\u0001J#\u0010\u0002\u001a\u0002H\u0003\"\u0004\b\u0000\u0010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¢\u0006\u0002\u0010\b¨\u0006\t"}, m32050d2 = {"Lcom/adapty/internal/data/cloud/ResponseBodyConverter;", "", "convert", RequestConfiguration.MAX_AD_CONTENT_RATING_T, C5115lf.f35640n, "", "typeOfT", "Ljava/lang/reflect/Type;", "(Ljava/lang/String;Ljava/lang/reflect/Type;)Ljava/lang/Object;", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public interface ResponseBodyConverter {
    <T> T convert(String response, Type typeOfT);
}
