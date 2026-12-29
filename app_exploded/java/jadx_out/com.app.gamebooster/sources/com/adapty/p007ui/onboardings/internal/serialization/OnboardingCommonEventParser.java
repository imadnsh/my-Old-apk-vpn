package com.adapty.p007ui.onboardings.internal.serialization;

import com.adapty.p007ui.onboardings.events.AdaptyOnboardingAnalyticsEvent;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import org.json.JSONObject;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;

@Metadata(m32049d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J&\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\r\u0082\u0002\u000f\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u000e"}, m32050d2 = {"Lcom/adapty/ui/onboardings/internal/serialization/OnboardingCommonEventParser;", "Lcom/adapty/ui/onboardings/internal/serialization/JsonObjectParser;", "Lcom/adapty/ui/onboardings/events/AdaptyOnboardingAnalyticsEvent;", "Lcom/adapty/ui/onboardings/internal/serialization/OnboardingEventsParser;", "eventsParser", "<init>", "(Lcom/adapty/ui/onboardings/internal/serialization/OnboardingEventsParser;)V", "Lorg/json/JSONObject;", "input", "LjI1;", "parse-IoAF18A", "(Lorg/json/JSONObject;)Ljava/lang/Object;", "parse", "Lcom/adapty/ui/onboardings/internal/serialization/OnboardingEventsParser;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class OnboardingCommonEventParser implements JsonObjectParser<AdaptyOnboardingAnalyticsEvent> {
    private final OnboardingEventsParser eventsParser;

    public OnboardingCommonEventParser(OnboardingEventsParser onboardingEventsParser) {
        AbstractC10379bz0.m10865q(onboardingEventsParser, "eventsParser");
        this.eventsParser = onboardingEventsParser;
    }

    @Override // com.adapty.p007ui.onboardings.internal.serialization.JsonObjectParser
    /* renamed from: parse-IoAF18A */
    public Object mo36627parseIoAF18A(JSONObject input) {
        AbstractC10379bz0.m10865q(input, "input");
        try {
            Object mo36627parseIoAF18A = this.eventsParser.mo36627parseIoAF18A(input);
            AbstractC13426uh0.m34954S(mo36627parseIoAF18A);
            return (AdaptyOnboardingAnalyticsEvent) mo36627parseIoAF18A;
        } catch (Throwable th) {
            return AbstractC13426uh0.m34972o(th);
        }
    }
}
