package com.adapty.p007ui.onboardings.internal.serialization;

import com.adapty.p007ui.onboardings.AdaptyOnboardingMetaParams;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import org.json.JSONObject;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;

@Metadata(m32049d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J&\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\b\u0010\t\u0082\u0002\u000f\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u000b"}, m32050d2 = {"Lcom/adapty/ui/onboardings/internal/serialization/MetaParamsParser;", "Lcom/adapty/ui/onboardings/internal/serialization/JsonObjectParser;", "Lcom/adapty/ui/onboardings/AdaptyOnboardingMetaParams;", "<init>", "()V", "Lorg/json/JSONObject;", "input", "LjI1;", "parse-IoAF18A", "(Lorg/json/JSONObject;)Ljava/lang/Object;", "parse", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class MetaParamsParser implements JsonObjectParser<AdaptyOnboardingMetaParams> {
    @Override // com.adapty.p007ui.onboardings.internal.serialization.JsonObjectParser
    /* renamed from: parse-IoAF18A */
    public Object mo36627parseIoAF18A(JSONObject input) {
        AbstractC10379bz0.m10865q(input, "input");
        try {
            String string = input.getString("onboarding_id");
            AbstractC10379bz0.m10864p(string, "input.getString(\"onboarding_id\")");
            String string2 = input.getString("screen_cid");
            AbstractC10379bz0.m10864p(string2, "input.getString(\"screen_cid\")");
            return new AdaptyOnboardingMetaParams(string, string2, input.getInt("screen_index"), input.getInt("total_screens"));
        } catch (Throwable th) {
            return AbstractC13426uh0.m34972o(th);
        }
    }
}
