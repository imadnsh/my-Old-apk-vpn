package com.adapty.p007ui.onboardings.internal.serialization;

import com.adapty.internal.crossplatform.AdaptyUIActionTypeAdapterFactory;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.adapty.p007ui.onboardings.AdaptyOnboardingMetaParams;
import com.adapty.p007ui.onboardings.actions.AdaptyOnboardingAction;
import com.adapty.p007ui.onboardings.actions.AdaptyOnboardingCloseAction;
import com.adapty.p007ui.onboardings.actions.AdaptyOnboardingCustomAction;
import com.adapty.p007ui.onboardings.actions.AdaptyOnboardingLoadedAction;
import com.adapty.p007ui.onboardings.actions.AdaptyOnboardingOpenPaywallAction;
import com.adapty.p007ui.onboardings.actions.AdaptyOnboardingStateUpdatedAction;
import com.adapty.p007ui.onboardings.actions.AdaptyOnboardingStateUpdatedParams;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import org.json.JSONObject;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;

@Metadata(m32049d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ&\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u000fR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0010\u0082\u0002\u000f\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u0011"}, m32050d2 = {"Lcom/adapty/ui/onboardings/internal/serialization/OnboardingActionsParser;", "Lcom/adapty/ui/onboardings/internal/serialization/JsonObjectParser;", "Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingAction;", "Lcom/adapty/ui/onboardings/internal/serialization/MetaParamsParser;", "metaParamsParser", "Lcom/adapty/ui/onboardings/internal/serialization/OnboardingStateUpdatedParamsParser;", "stateUpdatedParamsParser", "<init>", "(Lcom/adapty/ui/onboardings/internal/serialization/MetaParamsParser;Lcom/adapty/ui/onboardings/internal/serialization/OnboardingStateUpdatedParamsParser;)V", "Lorg/json/JSONObject;", "input", "LjI1;", "parse-IoAF18A", "(Lorg/json/JSONObject;)Ljava/lang/Object;", "parse", "Lcom/adapty/ui/onboardings/internal/serialization/MetaParamsParser;", "Lcom/adapty/ui/onboardings/internal/serialization/OnboardingStateUpdatedParamsParser;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class OnboardingActionsParser implements JsonObjectParser<AdaptyOnboardingAction> {
    private final MetaParamsParser metaParamsParser;
    private final OnboardingStateUpdatedParamsParser stateUpdatedParamsParser;

    public OnboardingActionsParser(MetaParamsParser metaParamsParser, OnboardingStateUpdatedParamsParser onboardingStateUpdatedParamsParser) {
        AbstractC10379bz0.m10865q(metaParamsParser, "metaParamsParser");
        AbstractC10379bz0.m10865q(onboardingStateUpdatedParamsParser, "stateUpdatedParamsParser");
        this.metaParamsParser = metaParamsParser;
        this.stateUpdatedParamsParser = onboardingStateUpdatedParamsParser;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @Override // com.adapty.p007ui.onboardings.internal.serialization.JsonObjectParser
    /* renamed from: parse-IoAF18A */
    public Object mo36627parseIoAF18A(JSONObject input) {
        AbstractC10379bz0.m10865q(input, "input");
        try {
            String string = input.getString("type");
            if (string != null) {
                switch (string.hashCode()) {
                    case -1349088399:
                        if (string.equals(AdaptyUIActionTypeAdapterFactory.TYPE_CUSTOM)) {
                            String string2 = input.getString(AdaptyUiEventListener.ACTION_ID);
                            AbstractC10379bz0.m10864p(string2, "input.getString(\"action_id\")");
                            MetaParamsParser metaParamsParser = this.metaParamsParser;
                            JSONObject jSONObject = input.getJSONObject("meta");
                            AbstractC10379bz0.m10864p(jSONObject, "input.getJSONObject(\"meta\")");
                            Object mo36627parseIoAF18A = metaParamsParser.mo36627parseIoAF18A(jSONObject);
                            AbstractC13426uh0.m34954S(mo36627parseIoAF18A);
                            return new AdaptyOnboardingCustomAction(string2, (AdaptyOnboardingMetaParams) mo36627parseIoAF18A);
                        }
                        break;
                    case -1159714035:
                        if (string.equals("state_updated")) {
                            String string3 = input.getString("element_id");
                            AbstractC10379bz0.m10864p(string3, "input.getString(\"element_id\")");
                            MetaParamsParser metaParamsParser2 = this.metaParamsParser;
                            JSONObject jSONObject2 = input.getJSONObject("meta");
                            AbstractC10379bz0.m10864p(jSONObject2, "input.getJSONObject(\"meta\")");
                            Object mo36627parseIoAF18A2 = metaParamsParser2.mo36627parseIoAF18A(jSONObject2);
                            AbstractC13426uh0.m34954S(mo36627parseIoAF18A2);
                            Object mo36627parseIoAF18A3 = this.stateUpdatedParamsParser.mo36627parseIoAF18A(input);
                            AbstractC13426uh0.m34954S(mo36627parseIoAF18A3);
                            return new AdaptyOnboardingStateUpdatedAction(string3, (AdaptyOnboardingMetaParams) mo36627parseIoAF18A2, (AdaptyOnboardingStateUpdatedParams) mo36627parseIoAF18A3);
                        }
                        break;
                    case -299462275:
                        if (string.equals("open_paywall")) {
                            String string4 = input.getString(AdaptyUiEventListener.ACTION_ID);
                            AbstractC10379bz0.m10864p(string4, "input.getString(\"action_id\")");
                            MetaParamsParser metaParamsParser3 = this.metaParamsParser;
                            JSONObject jSONObject3 = input.getJSONObject("meta");
                            AbstractC10379bz0.m10864p(jSONObject3, "input.getJSONObject(\"meta\")");
                            Object mo36627parseIoAF18A4 = metaParamsParser3.mo36627parseIoAF18A(jSONObject3);
                            AbstractC13426uh0.m34954S(mo36627parseIoAF18A4);
                            return new AdaptyOnboardingOpenPaywallAction(string4, (AdaptyOnboardingMetaParams) mo36627parseIoAF18A4);
                        }
                        break;
                    case 94756344:
                        if (string.equals(AdaptyUIActionTypeAdapterFactory.TYPE_CLOSE)) {
                            String string5 = input.getString(AdaptyUiEventListener.ACTION_ID);
                            AbstractC10379bz0.m10864p(string5, "input.getString(\"action_id\")");
                            MetaParamsParser metaParamsParser4 = this.metaParamsParser;
                            JSONObject jSONObject4 = input.getJSONObject("meta");
                            AbstractC10379bz0.m10864p(jSONObject4, "input.getJSONObject(\"meta\")");
                            Object mo36627parseIoAF18A5 = metaParamsParser4.mo36627parseIoAF18A(jSONObject4);
                            AbstractC13426uh0.m34954S(mo36627parseIoAF18A5);
                            return new AdaptyOnboardingCloseAction(string5, (AdaptyOnboardingMetaParams) mo36627parseIoAF18A5);
                        }
                        break;
                    case 1153036969:
                        if (string.equals("onboarding_loaded")) {
                            MetaParamsParser metaParamsParser5 = this.metaParamsParser;
                            JSONObject jSONObject5 = input.getJSONObject("meta");
                            AbstractC10379bz0.m10864p(jSONObject5, "input.getJSONObject(\"meta\")");
                            Object mo36627parseIoAF18A6 = metaParamsParser5.mo36627parseIoAF18A(jSONObject5);
                            AbstractC13426uh0.m34954S(mo36627parseIoAF18A6);
                            return new AdaptyOnboardingLoadedAction((AdaptyOnboardingMetaParams) mo36627parseIoAF18A6);
                        }
                        break;
                }
            }
            throw new IllegalArgumentException("Unknown action type: " + input.getString("type"));
        } catch (Throwable th) {
            return AbstractC13426uh0.m34972o(th);
        }
    }
}
