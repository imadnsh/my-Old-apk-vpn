package com.adapty.p007ui.onboardings.listeners;

import android.content.Context;
import com.adapty.p007ui.onboardings.actions.AdaptyOnboardingCloseAction;
import com.adapty.p007ui.onboardings.actions.AdaptyOnboardingCustomAction;
import com.adapty.p007ui.onboardings.actions.AdaptyOnboardingLoadedAction;
import com.adapty.p007ui.onboardings.actions.AdaptyOnboardingOpenPaywallAction;
import com.adapty.p007ui.onboardings.actions.AdaptyOnboardingStateUpdatedAction;
import com.adapty.p007ui.onboardings.errors.AdaptyOnboardingError;
import com.adapty.p007ui.onboardings.events.AdaptyOnboardingAnalyticsEvent;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.InterfaceC7607lR;

@InterfaceC7607lR
@Metadata(m32049d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m32050d2 = {"Lcom/adapty/ui/onboardings/listeners/AdaptyOnboardingEventListener;", "", "Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingLoadedAction;", "action", "Landroid/content/Context;", "context", "LTi2;", "onFinishLoading", "(Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingLoadedAction;Landroid/content/Context;)V", "Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingCloseAction;", "onCloseAction", "(Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingCloseAction;Landroid/content/Context;)V", "Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingOpenPaywallAction;", "onOpenPaywallAction", "(Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingOpenPaywallAction;Landroid/content/Context;)V", "Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingCustomAction;", "onCustomAction", "(Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingCustomAction;Landroid/content/Context;)V", "Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingStateUpdatedAction;", "onStateUpdatedAction", "(Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingStateUpdatedAction;Landroid/content/Context;)V", "Lcom/adapty/ui/onboardings/events/AdaptyOnboardingAnalyticsEvent;", "event", "onAnalyticsEvent", "(Lcom/adapty/ui/onboardings/events/AdaptyOnboardingAnalyticsEvent;Landroid/content/Context;)V", "Lcom/adapty/ui/onboardings/errors/AdaptyOnboardingError;", "error", "onError", "(Lcom/adapty/ui/onboardings/errors/AdaptyOnboardingError;Landroid/content/Context;)V", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public interface AdaptyOnboardingEventListener {
    void onAnalyticsEvent(AdaptyOnboardingAnalyticsEvent event, Context context);

    void onCloseAction(AdaptyOnboardingCloseAction action, Context context);

    void onCustomAction(AdaptyOnboardingCustomAction action, Context context);

    void onError(AdaptyOnboardingError error, Context context);

    void onFinishLoading(AdaptyOnboardingLoadedAction action, Context context);

    void onOpenPaywallAction(AdaptyOnboardingOpenPaywallAction action, Context context);

    void onStateUpdatedAction(AdaptyOnboardingStateUpdatedAction action, Context context);
}
