package com.adapty.p007ui.onboardings.internal.serialization;

import com.adapty.p007ui.onboardings.AdaptyOnboardingMetaParams;
import com.adapty.p007ui.onboardings.events.AdaptyOnboardingAnalyticsEvent;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.C11574jI1;
import p000.EI0;

@Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {"Lorg/json/JSONObject;", "input", "LjI1;", "Lcom/adapty/ui/onboardings/events/AdaptyOnboardingAnalyticsEvent$ScreenCompleted;", "invoke-IoAF18A", "(Lorg/json/JSONObject;)Ljava/lang/Object;", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class OnboardingEventsParser$eventParsers$3 extends EI0 implements Function1 {
    final /* synthetic */ OnboardingEventsParser this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnboardingEventsParser$eventParsers$3(OnboardingEventsParser onboardingEventsParser) {
        super(1);
        this.this$0 = onboardingEventsParser;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* synthetic */ Object invoke(Object obj) {
        return new C11574jI1(m36630invokeIoAF18A((JSONObject) obj));
    }

    /* renamed from: invoke-IoAF18A, reason: not valid java name */
    public final Object m36630invokeIoAF18A(JSONObject jSONObject) {
        MetaParamsParser metaParamsParser;
        AbstractC10379bz0.m10865q(jSONObject, "input");
        metaParamsParser = this.this$0.metaParamsParser;
        JSONObject jSONObject2 = jSONObject.getJSONObject("meta");
        AbstractC10379bz0.m10864p(jSONObject2, "input.getJSONObject(\"meta\")");
        Object mo36627parseIoAF18A = metaParamsParser.mo36627parseIoAF18A(jSONObject2);
        AbstractC13426uh0.m34954S(mo36627parseIoAF18A);
        AdaptyOnboardingMetaParams adaptyOnboardingMetaParams = (AdaptyOnboardingMetaParams) mo36627parseIoAF18A;
        JSONObject optJSONObject = jSONObject.optJSONObject("params");
        return new AdaptyOnboardingAnalyticsEvent.ScreenCompleted(adaptyOnboardingMetaParams, optJSONObject != null ? optJSONObject.optString("element_id") : null, optJSONObject != null ? optJSONObject.optString("reply") : null);
    }
}
