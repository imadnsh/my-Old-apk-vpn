package com.adapty.internal.crossplatform.p005ui;

import com.adapty.errors.AdaptyError;
import com.adapty.errors.AdaptyErrorCode;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEvent;
import com.adapty.internal.utils.LibraryGroupInternalsKt;
import com.adapty.p007ui.onboardings.actions.AdaptyOnboardingCloseAction;
import com.adapty.p007ui.onboardings.actions.AdaptyOnboardingCustomAction;
import com.adapty.p007ui.onboardings.actions.AdaptyOnboardingInputParams;
import com.adapty.p007ui.onboardings.actions.AdaptyOnboardingLoadedAction;
import com.adapty.p007ui.onboardings.actions.AdaptyOnboardingOpenPaywallAction;
import com.adapty.p007ui.onboardings.actions.AdaptyOnboardingSelectParams;
import com.adapty.p007ui.onboardings.actions.AdaptyOnboardingStateUpdatedAction;
import com.adapty.p007ui.onboardings.actions.AdaptyOnboardingStateUpdatedParams;
import com.adapty.p007ui.onboardings.errors.AdaptyOnboardingError;
import com.adapty.p007ui.onboardings.events.AdaptyOnboardingAnalyticsEvent;
import com.google.android.gms.common.Scopes;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import p000.AbstractC10379bz0;
import p000.AbstractC10949fW0;
import p000.AbstractC8272uz;

@Metadata(m32049d1 = {"\u0000R\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\u0010%\n\u0000\u001a\f\u0010\t\u001a\u00020\n*\u00020\u0002H\u0002\u001a\u001a\u0010\u000b\u001a\u00020\f*\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011\u001a\u001a\u0010\u000b\u001a\u00020\f*\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u0011\u001a\u001a\u0010\u000b\u001a\u00020\f*\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u0011\u001a\u001a\u0010\u000b\u001a\u00020\f*\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u0011\u001a\u001a\u0010\u000b\u001a\u00020\f*\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u0011\u001a\u001a\u0010\u000b\u001a\u00020\f*\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0011\u001a\u001a\u0010\u000b\u001a\u00020\f*\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0011\u001a\u0018\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00190\u0018*\u00020\u0015H\u0002\u001a\u0018\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u001a*\u00020\u0006H\u0002\"\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\"\u0018\u0010\u0005\u001a\u00020\u0001*\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\u001b"}, m32050d2 = {"message", "", "Lcom/adapty/ui/onboardings/errors/AdaptyOnboardingError;", "getMessage", "(Lcom/adapty/ui/onboardings/errors/AdaptyOnboardingError;)Ljava/lang/String;", "name", "Lcom/adapty/ui/onboardings/events/AdaptyOnboardingAnalyticsEvent;", "getName", "(Lcom/adapty/ui/onboardings/events/AdaptyOnboardingAnalyticsEvent;)Ljava/lang/String;", "asAdaptyError", "Lcom/adapty/errors/AdaptyError;", "fromOnboardingEvent", "Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;", "Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent$Companion;", "event", "Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingCloseAction;", AdaptyUiEventListener.VIEW, "Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingView;", "Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingCustomAction;", "Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingLoadedAction;", "Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingOpenPaywallAction;", "Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingStateUpdatedAction;", "error", "toMap", "", "", "", "crossplatform_release"}, m32051k = 2, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class AdaptyUiEventKt {
    private static final AdaptyError asAdaptyError(AdaptyOnboardingError adaptyOnboardingError) {
        return LibraryGroupInternalsKt.adaptyError$default(null, getMessage(adaptyOnboardingError), AdaptyErrorCode.UNKNOWN, 1, null);
    }

    public static final AdaptyUiEvent fromOnboardingEvent(AdaptyUiEvent.Companion companion, AdaptyOnboardingError adaptyOnboardingError, AdaptyUiOnboardingView adaptyUiOnboardingView) {
        AbstractC10379bz0.m10865q(companion, "<this>");
        AbstractC10379bz0.m10865q(adaptyOnboardingError, "error");
        AbstractC10379bz0.m10865q(adaptyUiOnboardingView, AdaptyUiEventListener.VIEW);
        return new AdaptyUiEvent("onboarding_did_fail_with_error", (Pair<String, ? extends Object>[]) new Pair[]{new Pair(AdaptyUiEventListener.VIEW, adaptyUiOnboardingView), new Pair("error", asAdaptyError(adaptyOnboardingError))});
    }

    private static final String getMessage(AdaptyOnboardingError adaptyOnboardingError) {
        if (adaptyOnboardingError instanceof AdaptyOnboardingError.ActivateOnce) {
            return "AdaptyOnboardingError.ActivateOnce";
        }
        if (adaptyOnboardingError instanceof AdaptyOnboardingError.NotActivated) {
            return "AdaptyOnboardingError.NotActivated";
        }
        if (adaptyOnboardingError instanceof AdaptyOnboardingError.Unknown) {
            return "AdaptyOnboardingError.Unknown";
        }
        if (!(adaptyOnboardingError instanceof AdaptyOnboardingError.WebKit.Http) && !(adaptyOnboardingError instanceof AdaptyOnboardingError.WebKit.Ssl) && !(adaptyOnboardingError instanceof AdaptyOnboardingError.WebKit.WebResource)) {
            if (adaptyOnboardingError instanceof AdaptyOnboardingError.WrongApiKey) {
                return "AdaptyOnboardingError.WrongApiKey";
            }
            throw new NoWhenBranchMatchedException();
        }
        return adaptyOnboardingError.toString();
    }

    private static final String getName(AdaptyOnboardingAnalyticsEvent adaptyOnboardingAnalyticsEvent) {
        if (adaptyOnboardingAnalyticsEvent instanceof AdaptyOnboardingAnalyticsEvent.OnboardingCompleted) {
            return "onboarding_completed";
        }
        if (adaptyOnboardingAnalyticsEvent instanceof AdaptyOnboardingAnalyticsEvent.OnboardingStarted) {
            return "onboarding_started";
        }
        if (adaptyOnboardingAnalyticsEvent instanceof AdaptyOnboardingAnalyticsEvent.ProductsScreenPresented) {
            return "products_screen_presented";
        }
        if (adaptyOnboardingAnalyticsEvent instanceof AdaptyOnboardingAnalyticsEvent.RegistrationScreenPresented) {
            return "registration_screen_presented";
        }
        if (adaptyOnboardingAnalyticsEvent instanceof AdaptyOnboardingAnalyticsEvent.ScreenCompleted) {
            return "screen_completed";
        }
        if (adaptyOnboardingAnalyticsEvent instanceof AdaptyOnboardingAnalyticsEvent.ScreenPresented) {
            return "screen_presented";
        }
        if (adaptyOnboardingAnalyticsEvent instanceof AdaptyOnboardingAnalyticsEvent.SecondScreenPresented) {
            return "second_screen_presented";
        }
        if (adaptyOnboardingAnalyticsEvent instanceof AdaptyOnboardingAnalyticsEvent.Unknown) {
            return "unknown";
        }
        if (adaptyOnboardingAnalyticsEvent instanceof AdaptyOnboardingAnalyticsEvent.UserEmailCollected) {
            return "user_email_collected";
        }
        throw new NoWhenBranchMatchedException();
    }

    private static final Map<String, String> toMap(AdaptyOnboardingAnalyticsEvent adaptyOnboardingAnalyticsEvent) {
        LinkedHashMap m29439l0 = AbstractC10949fW0.m29439l0(new Pair("name", getName(adaptyOnboardingAnalyticsEvent)));
        if (adaptyOnboardingAnalyticsEvent instanceof AdaptyOnboardingAnalyticsEvent.ScreenCompleted) {
            AdaptyOnboardingAnalyticsEvent.ScreenCompleted screenCompleted = (AdaptyOnboardingAnalyticsEvent.ScreenCompleted) adaptyOnboardingAnalyticsEvent;
            String elementId = screenCompleted.getElementId();
            if (elementId != null) {
            }
            String reply = screenCompleted.getReply();
            if (reply != null) {
            }
        }
        return m29439l0;
    }

    public static final AdaptyUiEvent fromOnboardingEvent(AdaptyUiEvent.Companion companion, AdaptyOnboardingAnalyticsEvent adaptyOnboardingAnalyticsEvent, AdaptyUiOnboardingView adaptyUiOnboardingView) {
        AbstractC10379bz0.m10865q(companion, "<this>");
        AbstractC10379bz0.m10865q(adaptyOnboardingAnalyticsEvent, "event");
        AbstractC10379bz0.m10865q(adaptyUiOnboardingView, AdaptyUiEventListener.VIEW);
        return new AdaptyUiEvent("onboarding_on_analytics_action", (Pair<String, ? extends Object>[]) new Pair[]{new Pair(AdaptyUiEventListener.VIEW, adaptyUiOnboardingView), new Pair("meta", adaptyOnboardingAnalyticsEvent.getMeta()), new Pair("event", toMap(adaptyOnboardingAnalyticsEvent))});
    }

    private static final Map<String, Object> toMap(AdaptyOnboardingStateUpdatedAction adaptyOnboardingStateUpdatedAction) {
        Map m29437j0;
        AdaptyOnboardingStateUpdatedParams params = adaptyOnboardingStateUpdatedAction.getParams();
        if (params instanceof AdaptyOnboardingStateUpdatedParams.DatePicker) {
            AdaptyOnboardingStateUpdatedParams.DatePicker datePicker = (AdaptyOnboardingStateUpdatedParams.DatePicker) params;
            return AbstractC10949fW0.m29437j0(new Pair("element_id", adaptyOnboardingStateUpdatedAction.getElementId()), new Pair("element_type", "date_picker"), new Pair("value", AbstractC10949fW0.m29437j0(new Pair("day", datePicker.getParams().getDay()), new Pair("month", datePicker.getParams().getMonth()), new Pair("year", datePicker.getParams().getYear()))));
        }
        if (params instanceof AdaptyOnboardingStateUpdatedParams.Input) {
            Pair pair = new Pair("element_id", adaptyOnboardingStateUpdatedAction.getElementId());
            Pair pair2 = new Pair("element_type", "input");
            AdaptyOnboardingInputParams params2 = ((AdaptyOnboardingStateUpdatedParams.Input) params).getParams();
            if (params2 instanceof AdaptyOnboardingInputParams.Email) {
                m29437j0 = AbstractC10949fW0.m29437j0(new Pair("type", Scopes.EMAIL), new Pair("value", ((AdaptyOnboardingInputParams.Email) params2).getValue()));
            } else if (params2 instanceof AdaptyOnboardingInputParams.Number) {
                m29437j0 = AbstractC10949fW0.m29437j0(new Pair("type", "number"), new Pair("value", Double.valueOf(((AdaptyOnboardingInputParams.Number) params2).getValue())));
            } else if (params2 instanceof AdaptyOnboardingInputParams.Text) {
                m29437j0 = AbstractC10949fW0.m29437j0(new Pair("type", "text"), new Pair("value", ((AdaptyOnboardingInputParams.Text) params2).getValue()));
            } else {
                throw new NoWhenBranchMatchedException();
            }
            return AbstractC10949fW0.m29437j0(pair, pair2, new Pair("value", m29437j0));
        }
        if (params instanceof AdaptyOnboardingStateUpdatedParams.MultiSelect) {
            Pair pair3 = new Pair("element_id", adaptyOnboardingStateUpdatedAction.getElementId());
            Pair pair4 = new Pair("element_type", "multi_select");
            Collection<AdaptyOnboardingSelectParams> params3 = ((AdaptyOnboardingStateUpdatedParams.MultiSelect) params).getParams();
            ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(params3, 10));
            for (AdaptyOnboardingSelectParams adaptyOnboardingSelectParams : params3) {
                arrayList.add(AbstractC10949fW0.m29437j0(new Pair("id", adaptyOnboardingSelectParams.getId()), new Pair("value", adaptyOnboardingSelectParams.getValue()), new Pair("label", adaptyOnboardingSelectParams.getLabel())));
            }
            return AbstractC10949fW0.m29437j0(pair3, pair4, new Pair("value", arrayList));
        }
        if (!(params instanceof AdaptyOnboardingStateUpdatedParams.Select)) {
            throw new NoWhenBranchMatchedException();
        }
        AdaptyOnboardingStateUpdatedParams.Select select = (AdaptyOnboardingStateUpdatedParams.Select) params;
        return AbstractC10949fW0.m29437j0(new Pair("element_id", adaptyOnboardingStateUpdatedAction.getElementId()), new Pair("element_type", "select"), new Pair("value", AbstractC10949fW0.m29437j0(new Pair("id", select.getParams().getId()), new Pair("value", select.getParams().getValue()), new Pair("label", select.getParams().getLabel()))));
    }

    public static final AdaptyUiEvent fromOnboardingEvent(AdaptyUiEvent.Companion companion, AdaptyOnboardingLoadedAction adaptyOnboardingLoadedAction, AdaptyUiOnboardingView adaptyUiOnboardingView) {
        AbstractC10379bz0.m10865q(companion, "<this>");
        AbstractC10379bz0.m10865q(adaptyOnboardingLoadedAction, "event");
        AbstractC10379bz0.m10865q(adaptyUiOnboardingView, AdaptyUiEventListener.VIEW);
        return new AdaptyUiEvent("onboarding_did_finish_loading", (Pair<String, ? extends Object>[]) new Pair[]{new Pair(AdaptyUiEventListener.VIEW, adaptyUiOnboardingView), new Pair("meta", adaptyOnboardingLoadedAction.getMeta())});
    }

    public static final AdaptyUiEvent fromOnboardingEvent(AdaptyUiEvent.Companion companion, AdaptyOnboardingCloseAction adaptyOnboardingCloseAction, AdaptyUiOnboardingView adaptyUiOnboardingView) {
        AbstractC10379bz0.m10865q(companion, "<this>");
        AbstractC10379bz0.m10865q(adaptyOnboardingCloseAction, "event");
        AbstractC10379bz0.m10865q(adaptyUiOnboardingView, AdaptyUiEventListener.VIEW);
        return new AdaptyUiEvent("onboarding_on_close_action", (Pair<String, ? extends Object>[]) new Pair[]{new Pair(AdaptyUiEventListener.VIEW, adaptyUiOnboardingView), new Pair("meta", adaptyOnboardingCloseAction.getMeta()), new Pair(AdaptyUiEventListener.ACTION_ID, adaptyOnboardingCloseAction.getActionId())});
    }

    public static final AdaptyUiEvent fromOnboardingEvent(AdaptyUiEvent.Companion companion, AdaptyOnboardingCustomAction adaptyOnboardingCustomAction, AdaptyUiOnboardingView adaptyUiOnboardingView) {
        AbstractC10379bz0.m10865q(companion, "<this>");
        AbstractC10379bz0.m10865q(adaptyOnboardingCustomAction, "event");
        AbstractC10379bz0.m10865q(adaptyUiOnboardingView, AdaptyUiEventListener.VIEW);
        return new AdaptyUiEvent("onboarding_on_custom_action", (Pair<String, ? extends Object>[]) new Pair[]{new Pair(AdaptyUiEventListener.VIEW, adaptyUiOnboardingView), new Pair("meta", adaptyOnboardingCustomAction.getMeta()), new Pair(AdaptyUiEventListener.ACTION_ID, adaptyOnboardingCustomAction.getActionId())});
    }

    public static final AdaptyUiEvent fromOnboardingEvent(AdaptyUiEvent.Companion companion, AdaptyOnboardingOpenPaywallAction adaptyOnboardingOpenPaywallAction, AdaptyUiOnboardingView adaptyUiOnboardingView) {
        AbstractC10379bz0.m10865q(companion, "<this>");
        AbstractC10379bz0.m10865q(adaptyOnboardingOpenPaywallAction, "event");
        AbstractC10379bz0.m10865q(adaptyUiOnboardingView, AdaptyUiEventListener.VIEW);
        return new AdaptyUiEvent("onboarding_on_paywall_action", (Pair<String, ? extends Object>[]) new Pair[]{new Pair(AdaptyUiEventListener.VIEW, adaptyUiOnboardingView), new Pair("meta", adaptyOnboardingOpenPaywallAction.getMeta()), new Pair(AdaptyUiEventListener.ACTION_ID, adaptyOnboardingOpenPaywallAction.getActionId())});
    }

    public static final AdaptyUiEvent fromOnboardingEvent(AdaptyUiEvent.Companion companion, AdaptyOnboardingStateUpdatedAction adaptyOnboardingStateUpdatedAction, AdaptyUiOnboardingView adaptyUiOnboardingView) {
        AbstractC10379bz0.m10865q(companion, "<this>");
        AbstractC10379bz0.m10865q(adaptyOnboardingStateUpdatedAction, "event");
        AbstractC10379bz0.m10865q(adaptyUiOnboardingView, AdaptyUiEventListener.VIEW);
        return new AdaptyUiEvent("onboarding_on_state_updated_action", (Pair<String, ? extends Object>[]) new Pair[]{new Pair(AdaptyUiEventListener.VIEW, adaptyUiOnboardingView), new Pair("meta", adaptyOnboardingStateUpdatedAction.getMeta()), new Pair("action", toMap(adaptyOnboardingStateUpdatedAction))});
    }
}
