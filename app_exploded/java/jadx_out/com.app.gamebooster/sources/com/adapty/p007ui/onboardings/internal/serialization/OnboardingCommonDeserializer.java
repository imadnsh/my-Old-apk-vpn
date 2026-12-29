package com.adapty.p007ui.onboardings.internal.serialization;

import com.adapty.internal.crossplatform.AdaptyUIActionTypeAdapterFactory;
import com.adapty.p007ui.internal.utils.UtilsKt;
import com.adapty.p007ui.onboardings.actions.AdaptyOnboardingAction;
import com.adapty.p007ui.onboardings.events.AdaptyOnboardingAnalyticsEvent;
import com.adapty.p007ui.onboardings.internal.util.OneOf;
import com.adapty.utils.AdaptyLogLevel;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Set;
import kotlin.Metadata;
import org.json.JSONObject;
import p000.AbstractC10379bz0;
import p000.AbstractC13019s81;
import p000.AbstractC13426uh0;
import p000.AbstractC7626li;
import p000.C11411iI1;
import p000.C11574jI1;

@Metadata(m32049d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 \u00132\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001:\u0001\u0013B\u0017\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ2\u0010\u0010\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0011R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0012\u0082\u0002\u000f\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u0014"}, m32050d2 = {"Lcom/adapty/ui/onboardings/internal/serialization/OnboardingCommonDeserializer;", "Lcom/adapty/ui/onboardings/internal/serialization/Deserializer;", "Lcom/adapty/ui/onboardings/internal/util/OneOf;", "Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingAction;", "Lcom/adapty/ui/onboardings/events/AdaptyOnboardingAnalyticsEvent;", "Lcom/adapty/ui/onboardings/internal/serialization/OnboardingActionsParser;", "actionsParser", "Lcom/adapty/ui/onboardings/internal/serialization/OnboardingCommonEventParser;", "commonEventsParser", "<init>", "(Lcom/adapty/ui/onboardings/internal/serialization/OnboardingActionsParser;Lcom/adapty/ui/onboardings/internal/serialization/OnboardingCommonEventParser;)V", "", "input", "LjI1;", "deserialize-IoAF18A", "(Ljava/lang/String;)Ljava/lang/Object;", "deserialize", "Lcom/adapty/ui/onboardings/internal/serialization/OnboardingActionsParser;", "Lcom/adapty/ui/onboardings/internal/serialization/OnboardingCommonEventParser;", "Companion", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class OnboardingCommonDeserializer implements Deserializer<OneOf<AdaptyOnboardingAction, AdaptyOnboardingAnalyticsEvent>> {
    private static final Set<String> actionTypes = AbstractC7626li.m32280R0(new String[]{"state_updated", "open_paywall", AdaptyUIActionTypeAdapterFactory.TYPE_CLOSE, AdaptyUIActionTypeAdapterFactory.TYPE_CUSTOM, "onboarding_loaded"});
    private static final Set<String> eventTypes = AbstractC13019s81.m34095f0("analytics");
    private final OnboardingActionsParser actionsParser;
    private final OnboardingCommonEventParser commonEventsParser;

    public OnboardingCommonDeserializer(OnboardingActionsParser onboardingActionsParser, OnboardingCommonEventParser onboardingCommonEventParser) {
        AbstractC10379bz0.m10865q(onboardingActionsParser, "actionsParser");
        AbstractC10379bz0.m10865q(onboardingCommonEventParser, "commonEventsParser");
        this.actionsParser = onboardingActionsParser;
        this.commonEventsParser = onboardingCommonEventParser;
    }

    @Override // com.adapty.p007ui.onboardings.internal.serialization.Deserializer
    /* renamed from: deserialize-IoAF18A */
    public Object mo36626deserializeIoAF18A(String input) {
        Object m34972o;
        AbstractC10379bz0.m10865q(input, "input");
        try {
            JSONObject jSONObject = new JSONObject(input);
            String string = jSONObject.getString("type");
            if (actionTypes.contains(string)) {
                Object mo36627parseIoAF18A = this.actionsParser.mo36627parseIoAF18A(jSONObject);
                if (!(mo36627parseIoAF18A instanceof C11411iI1)) {
                    mo36627parseIoAF18A = new OneOf.First((AdaptyOnboardingAction) mo36627parseIoAF18A);
                }
                AbstractC13426uh0.m34954S(mo36627parseIoAF18A);
                m34972o = (OneOf) mo36627parseIoAF18A;
            } else {
                if (!eventTypes.contains(string)) {
                    throw new IllegalArgumentException("Failed to parse the type '" + string + "' in root");
                }
                Object mo36627parseIoAF18A2 = this.commonEventsParser.mo36627parseIoAF18A(jSONObject);
                if (!(mo36627parseIoAF18A2 instanceof C11411iI1)) {
                    mo36627parseIoAF18A2 = new OneOf.Second((AdaptyOnboardingAnalyticsEvent) mo36627parseIoAF18A2);
                }
                AbstractC13426uh0.m34954S(mo36627parseIoAF18A2);
                m34972o = (OneOf) mo36627parseIoAF18A2;
            }
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        Throwable m31478a = C11574jI1.m31478a(m34972o);
        if (m31478a != null) {
            UtilsKt.log(AdaptyLogLevel.ERROR, new OnboardingCommonDeserializer$deserialize$2$1(m31478a, input));
        }
        return m34972o;
    }
}
