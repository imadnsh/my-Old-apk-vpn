package com.adapty.p007ui.onboardings.listeners;

import android.app.Activity;
import android.content.Context;
import com.adapty.p007ui.internal.utils.UtilsKt;
import com.adapty.p007ui.onboardings.actions.AdaptyOnboardingCloseAction;
import com.adapty.p007ui.onboardings.actions.AdaptyOnboardingCustomAction;
import com.adapty.p007ui.onboardings.actions.AdaptyOnboardingLoadedAction;
import com.adapty.p007ui.onboardings.actions.AdaptyOnboardingOpenPaywallAction;
import com.adapty.p007ui.onboardings.actions.AdaptyOnboardingStateUpdatedAction;
import com.adapty.p007ui.onboardings.errors.AdaptyOnboardingError;
import com.adapty.p007ui.onboardings.events.AdaptyOnboardingAnalyticsEvent;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.InterfaceC7607lR;

@InterfaceC7607lR
@Metadata(m32049d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m32050d2 = {"Lcom/adapty/ui/onboardings/listeners/AdaptyOnboardingDefaultEventListener;", "Lcom/adapty/ui/onboardings/listeners/AdaptyOnboardingEventListener;", "<init>", "()V", "Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingLoadedAction;", "action", "Landroid/content/Context;", "context", "LTi2;", "onFinishLoading", "(Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingLoadedAction;Landroid/content/Context;)V", "Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingCloseAction;", "onCloseAction", "(Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingCloseAction;Landroid/content/Context;)V", "Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingOpenPaywallAction;", "onOpenPaywallAction", "(Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingOpenPaywallAction;Landroid/content/Context;)V", "Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingCustomAction;", "onCustomAction", "(Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingCustomAction;Landroid/content/Context;)V", "Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingStateUpdatedAction;", "onStateUpdatedAction", "(Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingStateUpdatedAction;Landroid/content/Context;)V", "Lcom/adapty/ui/onboardings/events/AdaptyOnboardingAnalyticsEvent;", "event", "onAnalyticsEvent", "(Lcom/adapty/ui/onboardings/events/AdaptyOnboardingAnalyticsEvent;Landroid/content/Context;)V", "Lcom/adapty/ui/onboardings/errors/AdaptyOnboardingError;", "error", "onError", "(Lcom/adapty/ui/onboardings/errors/AdaptyOnboardingError;Landroid/content/Context;)V", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class AdaptyOnboardingDefaultEventListener implements AdaptyOnboardingEventListener {
    public static final int $stable = 0;

    @Override // com.adapty.p007ui.onboardings.listeners.AdaptyOnboardingEventListener
    public void onAnalyticsEvent(AdaptyOnboardingAnalyticsEvent event, Context context) {
        AbstractC10379bz0.m10865q(event, "event");
        AbstractC10379bz0.m10865q(context, "context");
    }

    @Override // com.adapty.p007ui.onboardings.listeners.AdaptyOnboardingEventListener
    public void onCloseAction(AdaptyOnboardingCloseAction action, Context context) {
        AbstractC10379bz0.m10865q(action, "action");
        AbstractC10379bz0.m10865q(context, "context");
        Activity activityOrNull = UtilsKt.getActivityOrNull(context);
        if (activityOrNull != null) {
            activityOrNull.onBackPressed();
        }
    }

    @Override // com.adapty.p007ui.onboardings.listeners.AdaptyOnboardingEventListener
    public void onCustomAction(AdaptyOnboardingCustomAction action, Context context) {
        AbstractC10379bz0.m10865q(action, "action");
        AbstractC10379bz0.m10865q(context, "context");
    }

    @Override // com.adapty.p007ui.onboardings.listeners.AdaptyOnboardingEventListener
    public void onError(AdaptyOnboardingError error, Context context) {
        AbstractC10379bz0.m10865q(error, "error");
        AbstractC10379bz0.m10865q(context, "context");
    }

    @Override // com.adapty.p007ui.onboardings.listeners.AdaptyOnboardingEventListener
    public void onFinishLoading(AdaptyOnboardingLoadedAction action, Context context) {
        AbstractC10379bz0.m10865q(action, "action");
        AbstractC10379bz0.m10865q(context, "context");
    }

    @Override // com.adapty.p007ui.onboardings.listeners.AdaptyOnboardingEventListener
    public void onOpenPaywallAction(AdaptyOnboardingOpenPaywallAction action, Context context) {
        AbstractC10379bz0.m10865q(action, "action");
        AbstractC10379bz0.m10865q(context, "context");
    }

    @Override // com.adapty.p007ui.onboardings.listeners.AdaptyOnboardingEventListener
    public void onStateUpdatedAction(AdaptyOnboardingStateUpdatedAction action, Context context) {
        AbstractC10379bz0.m10865q(action, "action");
        AbstractC10379bz0.m10865q(context, "context");
    }
}
