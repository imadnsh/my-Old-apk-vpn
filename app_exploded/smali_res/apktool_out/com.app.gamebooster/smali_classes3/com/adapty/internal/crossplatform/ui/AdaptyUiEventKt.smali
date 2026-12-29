.class public final Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventKt;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000R\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\u0010%\n\u0000\u001a\u000c\u0010\t\u001a\u00020\n*\u00020\u0002H\u0002\u001a\u001a\u0010\u000b\u001a\u00020\u000c*\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011\u001a\u001a\u0010\u000b\u001a\u00020\u000c*\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u0011\u001a\u001a\u0010\u000b\u001a\u00020\u000c*\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u0011\u001a\u001a\u0010\u000b\u001a\u00020\u000c*\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u0011\u001a\u001a\u0010\u000b\u001a\u00020\u000c*\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u0011\u001a\u001a\u0010\u000b\u001a\u00020\u000c*\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0011\u001a\u001a\u0010\u000b\u001a\u00020\u000c*\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0011\u001a\u0018\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00190\u0018*\u00020\u0015H\u0002\u001a\u0018\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u001a*\u00020\u0006H\u0002\"\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00028BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0003\u0010\u0004\"\u0018\u0010\u0005\u001a\u00020\u0001*\u00020\u00068BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\u001b"
    }
    d2 = {
        "message",
        "",
        "Lcom/adapty/ui/onboardings/errors/AdaptyOnboardingError;",
        "getMessage",
        "(Lcom/adapty/ui/onboardings/errors/AdaptyOnboardingError;)Ljava/lang/String;",
        "name",
        "Lcom/adapty/ui/onboardings/events/AdaptyOnboardingAnalyticsEvent;",
        "getName",
        "(Lcom/adapty/ui/onboardings/events/AdaptyOnboardingAnalyticsEvent;)Ljava/lang/String;",
        "asAdaptyError",
        "Lcom/adapty/errors/AdaptyError;",
        "fromOnboardingEvent",
        "Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;",
        "Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent$Companion;",
        "event",
        "Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingCloseAction;",
        "view",
        "Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingView;",
        "Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingCustomAction;",
        "Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingLoadedAction;",
        "Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingOpenPaywallAction;",
        "Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingStateUpdatedAction;",
        "error",
        "toMap",
        "",
        "",
        "",
        "crossplatform_release"
    }
    k = 0x2
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method private static final asAdaptyError(Lcom/adapty/ui/onboardings/errors/AdaptyOnboardingError;)Lcom/adapty/errors/AdaptyError;
    .locals 3

    sget-object v0, Lcom/adapty/errors/AdaptyErrorCode;->UNKNOWN:Lcom/adapty/errors/AdaptyErrorCode;

    invoke-static {p0}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventKt;->getMessage(Lcom/adapty/ui/onboardings/errors/AdaptyOnboardingError;)Ljava/lang/String;

    move-result-object p0

    const/4 v1, 0x0

    const/4 v2, 0x1

    invoke-static {v1, p0, v0, v2, v1}, Lcom/adapty/internal/utils/LibraryGroupInternalsKt;->adaptyError$default(Ljava/lang/Throwable;Ljava/lang/String;Lcom/adapty/errors/AdaptyErrorCode;ILjava/lang/Object;)Lcom/adapty/errors/AdaptyError;

    move-result-object p0

    return-object p0
.end method

.method public static final fromOnboardingEvent(Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent$Companion;Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingCloseAction;Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingView;)Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;
    .locals 3

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "event"

    invoke-static {p1, p0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "view"

    invoke-static {p2, p0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    new-instance v0, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;

    .line 22
    new-instance v1, Lkotlin/Pair;

    invoke-direct {v1, p0, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 23
    invoke-virtual {p1}, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingAction;->getMeta()Lcom/adapty/ui/onboardings/AdaptyOnboardingMetaParams;

    move-result-object p0

    .line 24
    new-instance p2, Lkotlin/Pair;

    const-string v2, "meta"

    invoke-direct {p2, v2, p0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 25
    invoke-virtual {p1}, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingCloseAction;->getActionId()Ljava/lang/String;

    move-result-object p0

    .line 26
    new-instance p1, Lkotlin/Pair;

    const-string v2, "action_id"

    invoke-direct {p1, v2, p0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 27
    filled-new-array {v1, p2, p1}, [Lkotlin/Pair;

    move-result-object p0

    .line 28
    const-string p1, "onboarding_on_close_action"

    invoke-direct {v0, p1, p0}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;-><init>(Ljava/lang/String;[Lkotlin/Pair;)V

    return-object v0
.end method

.method public static final fromOnboardingEvent(Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent$Companion;Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingCustomAction;Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingView;)Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;
    .locals 3

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "event"

    invoke-static {p1, p0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "view"

    invoke-static {p2, p0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    new-instance v0, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;

    .line 30
    new-instance v1, Lkotlin/Pair;

    invoke-direct {v1, p0, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 31
    invoke-virtual {p1}, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingAction;->getMeta()Lcom/adapty/ui/onboardings/AdaptyOnboardingMetaParams;

    move-result-object p0

    .line 32
    new-instance p2, Lkotlin/Pair;

    const-string v2, "meta"

    invoke-direct {p2, v2, p0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 33
    invoke-virtual {p1}, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingCustomAction;->getActionId()Ljava/lang/String;

    move-result-object p0

    .line 34
    new-instance p1, Lkotlin/Pair;

    const-string v2, "action_id"

    invoke-direct {p1, v2, p0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 35
    filled-new-array {v1, p2, p1}, [Lkotlin/Pair;

    move-result-object p0

    .line 36
    const-string p1, "onboarding_on_custom_action"

    invoke-direct {v0, p1, p0}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;-><init>(Ljava/lang/String;[Lkotlin/Pair;)V

    return-object v0
.end method

.method public static final fromOnboardingEvent(Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent$Companion;Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingLoadedAction;Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingView;)Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;
    .locals 2

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "event"

    invoke-static {p1, p0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "view"

    invoke-static {p2, p0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    new-instance v0, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;

    .line 16
    new-instance v1, Lkotlin/Pair;

    invoke-direct {v1, p0, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 17
    invoke-virtual {p1}, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingAction;->getMeta()Lcom/adapty/ui/onboardings/AdaptyOnboardingMetaParams;

    move-result-object p0

    .line 18
    new-instance p1, Lkotlin/Pair;

    const-string p2, "meta"

    invoke-direct {p1, p2, p0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 19
    filled-new-array {v1, p1}, [Lkotlin/Pair;

    move-result-object p0

    .line 20
    const-string p1, "onboarding_did_finish_loading"

    invoke-direct {v0, p1, p0}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;-><init>(Ljava/lang/String;[Lkotlin/Pair;)V

    return-object v0
.end method

.method public static final fromOnboardingEvent(Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent$Companion;Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingOpenPaywallAction;Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingView;)Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;
    .locals 3

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "event"

    invoke-static {p1, p0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "view"

    invoke-static {p2, p0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    new-instance v0, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;

    .line 38
    new-instance v1, Lkotlin/Pair;

    invoke-direct {v1, p0, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 39
    invoke-virtual {p1}, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingAction;->getMeta()Lcom/adapty/ui/onboardings/AdaptyOnboardingMetaParams;

    move-result-object p0

    .line 40
    new-instance p2, Lkotlin/Pair;

    const-string v2, "meta"

    invoke-direct {p2, v2, p0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 41
    invoke-virtual {p1}, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingOpenPaywallAction;->getActionId()Ljava/lang/String;

    move-result-object p0

    .line 42
    new-instance p1, Lkotlin/Pair;

    const-string v2, "action_id"

    invoke-direct {p1, v2, p0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 43
    filled-new-array {v1, p2, p1}, [Lkotlin/Pair;

    move-result-object p0

    .line 44
    const-string p1, "onboarding_on_paywall_action"

    invoke-direct {v0, p1, p0}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;-><init>(Ljava/lang/String;[Lkotlin/Pair;)V

    return-object v0
.end method

.method public static final fromOnboardingEvent(Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent$Companion;Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingStateUpdatedAction;Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingView;)Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;
    .locals 3

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "event"

    invoke-static {p1, p0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "view"

    invoke-static {p2, p0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 45
    new-instance v0, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;

    .line 46
    new-instance v1, Lkotlin/Pair;

    invoke-direct {v1, p0, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 47
    invoke-virtual {p1}, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingAction;->getMeta()Lcom/adapty/ui/onboardings/AdaptyOnboardingMetaParams;

    move-result-object p0

    .line 48
    new-instance p2, Lkotlin/Pair;

    const-string v2, "meta"

    invoke-direct {p2, v2, p0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 49
    invoke-static {p1}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventKt;->toMap(Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingStateUpdatedAction;)Ljava/util/Map;

    move-result-object p0

    .line 50
    new-instance p1, Lkotlin/Pair;

    const-string v2, "action"

    invoke-direct {p1, v2, p0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 51
    filled-new-array {v1, p2, p1}, [Lkotlin/Pair;

    move-result-object p0

    .line 52
    const-string p1, "onboarding_on_state_updated_action"

    invoke-direct {v0, p1, p0}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;-><init>(Ljava/lang/String;[Lkotlin/Pair;)V

    return-object v0
.end method

.method public static final fromOnboardingEvent(Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent$Companion;Lcom/adapty/ui/onboardings/errors/AdaptyOnboardingError;Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingView;)Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;
    .locals 3

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "error"

    invoke-static {p1, p0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "view"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    new-instance v1, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;

    .line 2
    new-instance v2, Lkotlin/Pair;

    invoke-direct {v2, v0, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 3
    invoke-static {p1}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventKt;->asAdaptyError(Lcom/adapty/ui/onboardings/errors/AdaptyOnboardingError;)Lcom/adapty/errors/AdaptyError;

    move-result-object p1

    .line 4
    new-instance p2, Lkotlin/Pair;

    invoke-direct {p2, p0, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 5
    filled-new-array {v2, p2}, [Lkotlin/Pair;

    move-result-object p0

    .line 6
    const-string p1, "onboarding_did_fail_with_error"

    invoke-direct {v1, p1, p0}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;-><init>(Ljava/lang/String;[Lkotlin/Pair;)V

    return-object v1
.end method

.method public static final fromOnboardingEvent(Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent$Companion;Lcom/adapty/ui/onboardings/events/AdaptyOnboardingAnalyticsEvent;Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingView;)Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;
    .locals 4

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "event"

    invoke-static {p1, p0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "view"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    new-instance v1, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;

    .line 8
    new-instance v2, Lkotlin/Pair;

    invoke-direct {v2, v0, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 9
    invoke-virtual {p1}, Lcom/adapty/ui/onboardings/events/AdaptyOnboardingAnalyticsEvent;->getMeta()Lcom/adapty/ui/onboardings/AdaptyOnboardingMetaParams;

    move-result-object p2

    .line 10
    new-instance v0, Lkotlin/Pair;

    const-string v3, "meta"

    invoke-direct {v0, v3, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 11
    invoke-static {p1}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventKt;->toMap(Lcom/adapty/ui/onboardings/events/AdaptyOnboardingAnalyticsEvent;)Ljava/util/Map;

    move-result-object p1

    .line 12
    new-instance p2, Lkotlin/Pair;

    invoke-direct {p2, p0, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 13
    filled-new-array {v2, v0, p2}, [Lkotlin/Pair;

    move-result-object p0

    .line 14
    const-string p1, "onboarding_on_analytics_action"

    invoke-direct {v1, p1, p0}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;-><init>(Ljava/lang/String;[Lkotlin/Pair;)V

    return-object v1
.end method

.method private static final getMessage(Lcom/adapty/ui/onboardings/errors/AdaptyOnboardingError;)Ljava/lang/String;
    .locals 1

    instance-of v0, p0, Lcom/adapty/ui/onboardings/errors/AdaptyOnboardingError$ActivateOnce;

    if-eqz v0, :cond_0

    const-string p0, "AdaptyOnboardingError.ActivateOnce"

    return-object p0

    :cond_0
    instance-of v0, p0, Lcom/adapty/ui/onboardings/errors/AdaptyOnboardingError$NotActivated;

    if-eqz v0, :cond_1

    const-string p0, "AdaptyOnboardingError.NotActivated"

    return-object p0

    :cond_1
    instance-of v0, p0, Lcom/adapty/ui/onboardings/errors/AdaptyOnboardingError$Unknown;

    if-eqz v0, :cond_2

    const-string p0, "AdaptyOnboardingError.Unknown"

    return-object p0

    :cond_2
    instance-of v0, p0, Lcom/adapty/ui/onboardings/errors/AdaptyOnboardingError$WebKit$Http;

    if-eqz v0, :cond_3

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_3
    instance-of v0, p0, Lcom/adapty/ui/onboardings/errors/AdaptyOnboardingError$WebKit$Ssl;

    if-eqz v0, :cond_4

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_4
    instance-of v0, p0, Lcom/adapty/ui/onboardings/errors/AdaptyOnboardingError$WebKit$WebResource;

    if-eqz v0, :cond_5

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_5
    instance-of p0, p0, Lcom/adapty/ui/onboardings/errors/AdaptyOnboardingError$WrongApiKey;

    if-eqz p0, :cond_6

    const-string p0, "AdaptyOnboardingError.WrongApiKey"

    return-object p0

    :cond_6
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p0
.end method

.method private static final getName(Lcom/adapty/ui/onboardings/events/AdaptyOnboardingAnalyticsEvent;)Ljava/lang/String;
    .locals 1

    instance-of v0, p0, Lcom/adapty/ui/onboardings/events/AdaptyOnboardingAnalyticsEvent$OnboardingCompleted;

    if-eqz v0, :cond_0

    const-string p0, "onboarding_completed"

    return-object p0

    :cond_0
    instance-of v0, p0, Lcom/adapty/ui/onboardings/events/AdaptyOnboardingAnalyticsEvent$OnboardingStarted;

    if-eqz v0, :cond_1

    const-string p0, "onboarding_started"

    return-object p0

    :cond_1
    instance-of v0, p0, Lcom/adapty/ui/onboardings/events/AdaptyOnboardingAnalyticsEvent$ProductsScreenPresented;

    if-eqz v0, :cond_2

    const-string p0, "products_screen_presented"

    return-object p0

    :cond_2
    instance-of v0, p0, Lcom/adapty/ui/onboardings/events/AdaptyOnboardingAnalyticsEvent$RegistrationScreenPresented;

    if-eqz v0, :cond_3

    const-string p0, "registration_screen_presented"

    return-object p0

    :cond_3
    instance-of v0, p0, Lcom/adapty/ui/onboardings/events/AdaptyOnboardingAnalyticsEvent$ScreenCompleted;

    if-eqz v0, :cond_4

    const-string p0, "screen_completed"

    return-object p0

    :cond_4
    instance-of v0, p0, Lcom/adapty/ui/onboardings/events/AdaptyOnboardingAnalyticsEvent$ScreenPresented;

    if-eqz v0, :cond_5

    const-string p0, "screen_presented"

    return-object p0

    :cond_5
    instance-of v0, p0, Lcom/adapty/ui/onboardings/events/AdaptyOnboardingAnalyticsEvent$SecondScreenPresented;

    if-eqz v0, :cond_6

    const-string p0, "second_screen_presented"

    return-object p0

    :cond_6
    instance-of v0, p0, Lcom/adapty/ui/onboardings/events/AdaptyOnboardingAnalyticsEvent$Unknown;

    if-eqz v0, :cond_7

    const-string p0, "unknown"

    return-object p0

    :cond_7
    instance-of p0, p0, Lcom/adapty/ui/onboardings/events/AdaptyOnboardingAnalyticsEvent$UserEmailCollected;

    if-eqz p0, :cond_8

    const-string p0, "user_email_collected"

    return-object p0

    :cond_8
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p0
.end method

.method private static final toMap(Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingStateUpdatedAction;)Ljava/util/Map;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingStateUpdatedAction;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 8
    invoke-virtual {p0}, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingStateUpdatedAction;->getParams()Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingStateUpdatedParams;

    move-result-object v0

    .line 9
    instance-of v1, v0, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingStateUpdatedParams$DatePicker;

    const-string v2, "element_type"

    const-string v3, "element_id"

    const-string v4, "value"

    if-eqz v1, :cond_0

    .line 10
    invoke-virtual {p0}, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingStateUpdatedAction;->getElementId()Ljava/lang/String;

    move-result-object p0

    .line 11
    new-instance v1, Lkotlin/Pair;

    invoke-direct {v1, v3, p0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 12
    new-instance p0, Lkotlin/Pair;

    const-string v3, "date_picker"

    invoke-direct {p0, v2, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 13
    check-cast v0, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingStateUpdatedParams$DatePicker;

    invoke-virtual {v0}, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingStateUpdatedParams$DatePicker;->getParams()Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingDatePickerParams;

    move-result-object v2

    invoke-virtual {v2}, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingDatePickerParams;->getDay()Ljava/lang/Integer;

    move-result-object v2

    .line 14
    new-instance v3, Lkotlin/Pair;

    const-string v5, "day"

    invoke-direct {v3, v5, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 15
    invoke-virtual {v0}, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingStateUpdatedParams$DatePicker;->getParams()Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingDatePickerParams;

    move-result-object v2

    invoke-virtual {v2}, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingDatePickerParams;->getMonth()Ljava/lang/Integer;

    move-result-object v2

    .line 16
    new-instance v5, Lkotlin/Pair;

    const-string v6, "month"

    invoke-direct {v5, v6, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 17
    invoke-virtual {v0}, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingStateUpdatedParams$DatePicker;->getParams()Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingDatePickerParams;

    move-result-object v0

    invoke-virtual {v0}, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingDatePickerParams;->getYear()Ljava/lang/Integer;

    move-result-object v0

    .line 18
    new-instance v2, Lkotlin/Pair;

    const-string v6, "year"

    invoke-direct {v2, v6, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 19
    filled-new-array {v3, v5, v2}, [Lkotlin/Pair;

    move-result-object v0

    .line 20
    invoke-static {v0}, LfW0;->j0([Lkotlin/Pair;)Ljava/util/Map;

    move-result-object v0

    .line 21
    new-instance v2, Lkotlin/Pair;

    invoke-direct {v2, v4, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 22
    filled-new-array {v1, p0, v2}, [Lkotlin/Pair;

    move-result-object p0

    .line 23
    invoke-static {p0}, LfW0;->j0([Lkotlin/Pair;)Ljava/util/Map;

    move-result-object p0

    return-object p0

    .line 24
    :cond_0
    instance-of v1, v0, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingStateUpdatedParams$Input;

    if-eqz v1, :cond_4

    .line 25
    invoke-virtual {p0}, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingStateUpdatedAction;->getElementId()Ljava/lang/String;

    move-result-object p0

    .line 26
    new-instance v1, Lkotlin/Pair;

    invoke-direct {v1, v3, p0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 27
    new-instance p0, Lkotlin/Pair;

    const-string v3, "input"

    invoke-direct {p0, v2, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 28
    check-cast v0, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingStateUpdatedParams$Input;

    invoke-virtual {v0}, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingStateUpdatedParams$Input;->getParams()Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingInputParams;

    move-result-object v0

    .line 29
    instance-of v2, v0, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingInputParams$Email;

    const-string v3, "type"

    if-eqz v2, :cond_1

    .line 30
    new-instance v2, Lkotlin/Pair;

    const-string v5, "email"

    invoke-direct {v2, v3, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 31
    check-cast v0, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingInputParams$Email;

    invoke-virtual {v0}, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingInputParams$Email;->getValue()Ljava/lang/String;

    move-result-object v0

    .line 32
    new-instance v3, Lkotlin/Pair;

    invoke-direct {v3, v4, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 33
    filled-new-array {v2, v3}, [Lkotlin/Pair;

    move-result-object v0

    .line 34
    invoke-static {v0}, LfW0;->j0([Lkotlin/Pair;)Ljava/util/Map;

    move-result-object v0

    goto :goto_0

    .line 35
    :cond_1
    instance-of v2, v0, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingInputParams$Number;

    if-eqz v2, :cond_2

    .line 36
    new-instance v2, Lkotlin/Pair;

    const-string v5, "number"

    invoke-direct {v2, v3, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 37
    check-cast v0, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingInputParams$Number;

    invoke-virtual {v0}, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingInputParams$Number;->getValue()D

    move-result-wide v5

    invoke-static {v5, v6}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v0

    .line 38
    new-instance v3, Lkotlin/Pair;

    invoke-direct {v3, v4, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 39
    filled-new-array {v2, v3}, [Lkotlin/Pair;

    move-result-object v0

    .line 40
    invoke-static {v0}, LfW0;->j0([Lkotlin/Pair;)Ljava/util/Map;

    move-result-object v0

    goto :goto_0

    .line 41
    :cond_2
    instance-of v2, v0, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingInputParams$Text;

    if-eqz v2, :cond_3

    .line 42
    new-instance v2, Lkotlin/Pair;

    const-string v5, "text"

    invoke-direct {v2, v3, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 43
    check-cast v0, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingInputParams$Text;

    invoke-virtual {v0}, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingInputParams$Text;->getValue()Ljava/lang/String;

    move-result-object v0

    .line 44
    new-instance v3, Lkotlin/Pair;

    invoke-direct {v3, v4, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 45
    filled-new-array {v2, v3}, [Lkotlin/Pair;

    move-result-object v0

    .line 46
    invoke-static {v0}, LfW0;->j0([Lkotlin/Pair;)Ljava/util/Map;

    move-result-object v0

    .line 47
    :goto_0
    new-instance v2, Lkotlin/Pair;

    invoke-direct {v2, v4, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 48
    filled-new-array {v1, p0, v2}, [Lkotlin/Pair;

    move-result-object p0

    .line 49
    invoke-static {p0}, LfW0;->j0([Lkotlin/Pair;)Ljava/util/Map;

    move-result-object p0

    return-object p0

    .line 50
    :cond_3
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p0

    .line 51
    :cond_4
    instance-of v1, v0, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingStateUpdatedParams$MultiSelect;

    const-string v5, "label"

    const-string v6, "id"

    if-eqz v1, :cond_6

    .line 52
    invoke-virtual {p0}, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingStateUpdatedAction;->getElementId()Ljava/lang/String;

    move-result-object p0

    .line 53
    new-instance v1, Lkotlin/Pair;

    invoke-direct {v1, v3, p0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 54
    new-instance p0, Lkotlin/Pair;

    const-string v3, "multi_select"

    invoke-direct {p0, v2, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 55
    check-cast v0, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingStateUpdatedParams$MultiSelect;

    invoke-virtual {v0}, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingStateUpdatedParams$MultiSelect;->getParams()Ljava/util/Collection;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    .line 56
    new-instance v2, Ljava/util/ArrayList;

    const/16 v3, 0xa

    invoke-static {v0, v3}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v3

    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 57
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_5

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    .line 58
    check-cast v3, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingSelectParams;

    .line 59
    invoke-virtual {v3}, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingSelectParams;->getId()Ljava/lang/String;

    move-result-object v7

    .line 60
    new-instance v8, Lkotlin/Pair;

    invoke-direct {v8, v6, v7}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 61
    invoke-virtual {v3}, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingSelectParams;->getValue()Ljava/lang/String;

    move-result-object v7

    .line 62
    new-instance v9, Lkotlin/Pair;

    invoke-direct {v9, v4, v7}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 63
    invoke-virtual {v3}, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingSelectParams;->getLabel()Ljava/lang/String;

    move-result-object v3

    .line 64
    new-instance v7, Lkotlin/Pair;

    invoke-direct {v7, v5, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 65
    filled-new-array {v8, v9, v7}, [Lkotlin/Pair;

    move-result-object v3

    .line 66
    invoke-static {v3}, LfW0;->j0([Lkotlin/Pair;)Ljava/util/Map;

    move-result-object v3

    .line 67
    invoke-interface {v2, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_1

    .line 68
    :cond_5
    new-instance v0, Lkotlin/Pair;

    invoke-direct {v0, v4, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 69
    filled-new-array {v1, p0, v0}, [Lkotlin/Pair;

    move-result-object p0

    .line 70
    invoke-static {p0}, LfW0;->j0([Lkotlin/Pair;)Ljava/util/Map;

    move-result-object p0

    return-object p0

    .line 71
    :cond_6
    instance-of v1, v0, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingStateUpdatedParams$Select;

    if-eqz v1, :cond_7

    .line 72
    invoke-virtual {p0}, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingStateUpdatedAction;->getElementId()Ljava/lang/String;

    move-result-object p0

    .line 73
    new-instance v1, Lkotlin/Pair;

    invoke-direct {v1, v3, p0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 74
    new-instance p0, Lkotlin/Pair;

    const-string v3, "select"

    invoke-direct {p0, v2, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 75
    check-cast v0, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingStateUpdatedParams$Select;

    invoke-virtual {v0}, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingStateUpdatedParams$Select;->getParams()Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingSelectParams;

    move-result-object v2

    invoke-virtual {v2}, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingSelectParams;->getId()Ljava/lang/String;

    move-result-object v2

    .line 76
    new-instance v3, Lkotlin/Pair;

    invoke-direct {v3, v6, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 77
    invoke-virtual {v0}, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingStateUpdatedParams$Select;->getParams()Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingSelectParams;

    move-result-object v2

    invoke-virtual {v2}, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingSelectParams;->getValue()Ljava/lang/String;

    move-result-object v2

    .line 78
    new-instance v6, Lkotlin/Pair;

    invoke-direct {v6, v4, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 79
    invoke-virtual {v0}, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingStateUpdatedParams$Select;->getParams()Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingSelectParams;

    move-result-object v0

    invoke-virtual {v0}, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingSelectParams;->getLabel()Ljava/lang/String;

    move-result-object v0

    .line 80
    new-instance v2, Lkotlin/Pair;

    invoke-direct {v2, v5, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 81
    filled-new-array {v3, v6, v2}, [Lkotlin/Pair;

    move-result-object v0

    .line 82
    invoke-static {v0}, LfW0;->j0([Lkotlin/Pair;)Ljava/util/Map;

    move-result-object v0

    .line 83
    new-instance v2, Lkotlin/Pair;

    invoke-direct {v2, v4, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 84
    filled-new-array {v1, p0, v2}, [Lkotlin/Pair;

    move-result-object p0

    .line 85
    invoke-static {p0}, LfW0;->j0([Lkotlin/Pair;)Ljava/util/Map;

    move-result-object p0

    return-object p0

    :cond_7
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p0
.end method

.method private static final toMap(Lcom/adapty/ui/onboardings/events/AdaptyOnboardingAnalyticsEvent;)Ljava/util/Map;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/onboardings/events/AdaptyOnboardingAnalyticsEvent;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {p0}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventKt;->getName(Lcom/adapty/ui/onboardings/events/AdaptyOnboardingAnalyticsEvent;)Ljava/lang/String;

    move-result-object v0

    .line 2
    new-instance v1, Lkotlin/Pair;

    const-string v2, "name"

    invoke-direct {v1, v2, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 3
    filled-new-array {v1}, [Lkotlin/Pair;

    move-result-object v0

    .line 4
    invoke-static {v0}, LfW0;->l0([Lkotlin/Pair;)Ljava/util/LinkedHashMap;

    move-result-object v0

    .line 5
    instance-of v1, p0, Lcom/adapty/ui/onboardings/events/AdaptyOnboardingAnalyticsEvent$ScreenCompleted;

    if-eqz v1, :cond_1

    .line 6
    check-cast p0, Lcom/adapty/ui/onboardings/events/AdaptyOnboardingAnalyticsEvent$ScreenCompleted;

    invoke-virtual {p0}, Lcom/adapty/ui/onboardings/events/AdaptyOnboardingAnalyticsEvent$ScreenCompleted;->getElementId()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_0

    const-string v2, "element_id"

    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    .line 7
    :cond_0
    invoke-virtual {p0}, Lcom/adapty/ui/onboardings/events/AdaptyOnboardingAnalyticsEvent$ScreenCompleted;->getReply()Ljava/lang/String;

    move-result-object p0

    if-eqz p0, :cond_1

    const-string v1, "reply"

    invoke-interface {v0, v1, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/String;

    :cond_1
    return-object v0
.end method
