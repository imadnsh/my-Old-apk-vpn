package com.adapty.p007ui.onboardings.internal.serialization;

import com.adapty.p007ui.onboardings.AdaptyOnboardingMetaParams;
import com.adapty.p007ui.onboardings.events.AdaptyOnboardingAnalyticsEvent;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;
import p000.AbstractC10379bz0;
import p000.AbstractC10949fW0;
import p000.C11411iI1;
import p000.C11574jI1;

@Metadata(m32049d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J&\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\rR5\u0010\u0011\u001a \u0012\u0004\u0012\u00020\u000f\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\t0\u00100\u000e8\u0002X\u0082\u0004ø\u0001\u0002¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012\u0082\u0002\u000f\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u0013"}, m32050d2 = {"Lcom/adapty/ui/onboardings/internal/serialization/OnboardingEventsParser;", "Lcom/adapty/ui/onboardings/internal/serialization/JsonObjectParser;", "Lcom/adapty/ui/onboardings/events/AdaptyOnboardingAnalyticsEvent;", "Lcom/adapty/ui/onboardings/internal/serialization/MetaParamsParser;", "metaParamsParser", "<init>", "(Lcom/adapty/ui/onboardings/internal/serialization/MetaParamsParser;)V", "Lorg/json/JSONObject;", "input", "LjI1;", "parse-IoAF18A", "(Lorg/json/JSONObject;)Ljava/lang/Object;", "parse", "Lcom/adapty/ui/onboardings/internal/serialization/MetaParamsParser;", "", "", "Lkotlin/Function1;", "eventParsers", "Ljava/util/Map;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class OnboardingEventsParser implements JsonObjectParser<AdaptyOnboardingAnalyticsEvent> {
    private final Map<String, Function1> eventParsers;
    private final MetaParamsParser metaParamsParser;

    public OnboardingEventsParser(MetaParamsParser metaParamsParser) {
        AbstractC10379bz0.m10865q(metaParamsParser, "metaParamsParser");
        this.metaParamsParser = metaParamsParser;
        this.eventParsers = AbstractC10949fW0.m29437j0(new Pair("onboarding_started", new OnboardingEventsParser$eventParsers$1(this)), new Pair("screen_presented", new OnboardingEventsParser$eventParsers$2(this)), new Pair("screen_completed", new OnboardingEventsParser$eventParsers$3(this)), new Pair("second_screen_presented", new OnboardingEventsParser$eventParsers$4(this)), new Pair("registration_screen_presented", new OnboardingEventsParser$eventParsers$5(this)), new Pair("products_screen_presented", new OnboardingEventsParser$eventParsers$6(this)), new Pair("user_email_collected", new OnboardingEventsParser$eventParsers$7(this)), new Pair("onboarding_completed", new OnboardingEventsParser$eventParsers$8(this)));
    }

    @Override // com.adapty.p007ui.onboardings.internal.serialization.JsonObjectParser
    /* renamed from: parse-IoAF18A */
    public Object mo36627parseIoAF18A(JSONObject input) {
        AbstractC10379bz0.m10865q(input, "input");
        Function1 function1 = this.eventParsers.get(input.getString("name"));
        if (function1 != null) {
            return ((C11574jI1) function1.invoke(input)).f49919a;
        }
        MetaParamsParser metaParamsParser = this.metaParamsParser;
        JSONObject optJSONObject = input.optJSONObject("meta");
        if (optJSONObject == null) {
            optJSONObject = new JSONObject();
        }
        Object mo36627parseIoAF18A = metaParamsParser.mo36627parseIoAF18A(optJSONObject);
        if (mo36627parseIoAF18A instanceof C11411iI1) {
            return mo36627parseIoAF18A;
        }
        String string = input.getString("name");
        AbstractC10379bz0.m10864p(string, "input.getString(\"name\")");
        return new AdaptyOnboardingAnalyticsEvent.Unknown((AdaptyOnboardingMetaParams) mo36627parseIoAF18A, string);
    }
}
