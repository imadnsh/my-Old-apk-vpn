.class public interface abstract Lcom/adapty/ui/onboardings/listeners/AdaptyOnboardingEventListener;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008g\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u001f\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H&\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u000c2\u0006\u0010\u0005\u001a\u00020\u0004H&\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u001f\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0004H&\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u001f\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0004H&\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u001f\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u0004H&\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u001f\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u0004H&\u00a2\u0006\u0004\u0008\u001b\u0010\u001c\u00a8\u0006\u001d"
    }
    d2 = {
        "Lcom/adapty/ui/onboardings/listeners/AdaptyOnboardingEventListener;",
        "",
        "Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingLoadedAction;",
        "action",
        "Landroid/content/Context;",
        "context",
        "LTi2;",
        "onFinishLoading",
        "(Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingLoadedAction;Landroid/content/Context;)V",
        "Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingCloseAction;",
        "onCloseAction",
        "(Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingCloseAction;Landroid/content/Context;)V",
        "Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingOpenPaywallAction;",
        "onOpenPaywallAction",
        "(Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingOpenPaywallAction;Landroid/content/Context;)V",
        "Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingCustomAction;",
        "onCustomAction",
        "(Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingCustomAction;Landroid/content/Context;)V",
        "Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingStateUpdatedAction;",
        "onStateUpdatedAction",
        "(Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingStateUpdatedAction;Landroid/content/Context;)V",
        "Lcom/adapty/ui/onboardings/events/AdaptyOnboardingAnalyticsEvent;",
        "event",
        "onAnalyticsEvent",
        "(Lcom/adapty/ui/onboardings/events/AdaptyOnboardingAnalyticsEvent;Landroid/content/Context;)V",
        "Lcom/adapty/ui/onboardings/errors/AdaptyOnboardingError;",
        "error",
        "onError",
        "(Lcom/adapty/ui/onboardings/errors/AdaptyOnboardingError;Landroid/content/Context;)V",
        "adapty-ui_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation

.annotation runtime LlR;
.end annotation


# virtual methods
.method public abstract onAnalyticsEvent(Lcom/adapty/ui/onboardings/events/AdaptyOnboardingAnalyticsEvent;Landroid/content/Context;)V
.end method

.method public abstract onCloseAction(Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingCloseAction;Landroid/content/Context;)V
.end method

.method public abstract onCustomAction(Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingCustomAction;Landroid/content/Context;)V
.end method

.method public abstract onError(Lcom/adapty/ui/onboardings/errors/AdaptyOnboardingError;Landroid/content/Context;)V
.end method

.method public abstract onFinishLoading(Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingLoadedAction;Landroid/content/Context;)V
.end method

.method public abstract onOpenPaywallAction(Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingOpenPaywallAction;Landroid/content/Context;)V
.end method

.method public abstract onStateUpdatedAction(Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingStateUpdatedAction;Landroid/content/Context;)V
.end method
