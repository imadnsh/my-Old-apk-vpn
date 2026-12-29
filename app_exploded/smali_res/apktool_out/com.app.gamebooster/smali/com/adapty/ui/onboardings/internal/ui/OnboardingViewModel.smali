.class public final Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel;
.super Lno2;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u000b\n\u0002\u0008\n\u0008\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00082\u0006\u0010\u000c\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\u00082\u0006\u0010\u0010\u001a\u00020\u000f\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0017\u0010\u0018R\u0016\u0010\u001a\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001a\u0010\u001bR \u0010\u001f\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u001e0\u001d0\u001c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001f\u0010 R\u001d\u0010\"\u001a\u0008\u0012\u0004\u0012\u00020\u001e0!8\u0006\u00a2\u0006\u000c\n\u0004\u0008\"\u0010#\u001a\u0004\u0008$\u0010%R \u0010&\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00060\u001d0\u001c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008&\u0010 R\u001d\u0010\'\u001a\u0008\u0012\u0004\u0012\u00020\u00060!8\u0006\u00a2\u0006\u000c\n\u0004\u0008\'\u0010#\u001a\u0004\u0008(\u0010%R \u0010)\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u000f0\u001d0\u001c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008)\u0010 R\u001d\u0010*\u001a\u0008\u0012\u0004\u0012\u00020\u000f0!8\u0006\u00a2\u0006\u000c\n\u0004\u0008*\u0010#\u001a\u0004\u0008+\u0010%R \u0010-\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020,0\u001d0\u001c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008-\u0010 R\u001d\u0010.\u001a\u0008\u0012\u0004\u0012\u00020,0!8\u0006\u00a2\u0006\u000c\n\u0004\u0008.\u0010#\u001a\u0004\u0008/\u0010%R$\u00101\u001a\u0004\u0018\u0001008\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u00081\u00102\u001a\u0004\u00083\u00104\"\u0004\u00085\u00106R\"\u00108\u001a\u0002078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u00088\u00109\u001a\u0004\u0008:\u0010;\"\u0004\u0008<\u0010=R\"\u0010>\u001a\u0002078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008>\u00109\u001a\u0004\u0008?\u0010;\"\u0004\u0008@\u0010=\u00a8\u0006A"
    }
    d2 = {
        "Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel;",
        "Lno2;",
        "Lcom/adapty/ui/onboardings/internal/serialization/OnboardingCommonDeserializer;",
        "deserializer",
        "<init>",
        "(Lcom/adapty/ui/onboardings/internal/serialization/OnboardingCommonDeserializer;)V",
        "Lcom/adapty/ui/onboardings/events/AdaptyOnboardingAnalyticsEvent;",
        "event",
        "LTi2;",
        "handleAnalyticsEvent",
        "(Lcom/adapty/ui/onboardings/events/AdaptyOnboardingAnalyticsEvent;)V",
        "",
        "message",
        "processMessage",
        "(Ljava/lang/String;)V",
        "Lcom/adapty/ui/onboardings/errors/AdaptyOnboardingError;",
        "error",
        "emitError",
        "(Lcom/adapty/ui/onboardings/errors/AdaptyOnboardingError;)V",
        "clearState",
        "()V",
        "Lcom/adapty/ui/onboardings/internal/serialization/OnboardingCommonDeserializer;",
        "Ljava/util/concurrent/atomic/AtomicLong;",
        "sessionCounter",
        "Ljava/util/concurrent/atomic/AtomicLong;",
        "",
        "currentSessionId",
        "J",
        "LS31;",
        "Lcom/adapty/ui/onboardings/internal/ui/SessionedEmission;",
        "Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingAction;",
        "_actions",
        "LS31;",
        "Ly90;",
        "actions",
        "Ly90;",
        "getActions",
        "()Ly90;",
        "_analytics",
        "analytics",
        "getAnalytics",
        "_errors",
        "errors",
        "getErrors",
        "Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingLoadedAction;",
        "_onboardingLoaded",
        "onboardingLoaded",
        "getOnboardingLoaded",
        "Lcom/adapty/ui/onboardings/AdaptyOnboardingConfiguration;",
        "onboardingConfig",
        "Lcom/adapty/ui/onboardings/AdaptyOnboardingConfiguration;",
        "getOnboardingConfig",
        "()Lcom/adapty/ui/onboardings/AdaptyOnboardingConfiguration;",
        "setOnboardingConfig",
        "(Lcom/adapty/ui/onboardings/AdaptyOnboardingConfiguration;)V",
        "",
        "hasFinishedLoading",
        "Z",
        "getHasFinishedLoading",
        "()Z",
        "setHasFinishedLoading",
        "(Z)V",
        "safeAreaPaddings",
        "getSafeAreaPaddings",
        "setSafeAreaPaddings",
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


# instance fields
.field private final _actions:LS31;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LS31;"
        }
    .end annotation
.end field

.field private final _analytics:LS31;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LS31;"
        }
    .end annotation
.end field

.field private final _errors:LS31;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LS31;"
        }
    .end annotation
.end field

.field private final _onboardingLoaded:LS31;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LS31;"
        }
    .end annotation
.end field

.field private final actions:Ly90;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ly90;"
        }
    .end annotation
.end field

.field private final analytics:Ly90;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ly90;"
        }
    .end annotation
.end field

.field private currentSessionId:J

.field private final deserializer:Lcom/adapty/ui/onboardings/internal/serialization/OnboardingCommonDeserializer;

.field private final errors:Ly90;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ly90;"
        }
    .end annotation
.end field

.field private hasFinishedLoading:Z

.field private onboardingConfig:Lcom/adapty/ui/onboardings/AdaptyOnboardingConfiguration;

.field private final onboardingLoaded:Ly90;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ly90;"
        }
    .end annotation
.end field

.field private safeAreaPaddings:Z

.field private final sessionCounter:Ljava/util/concurrent/atomic/AtomicLong;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/onboardings/internal/serialization/OnboardingCommonDeserializer;)V
    .locals 5

    const-string v0, "deserializer"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Lno2;-><init>()V

    iput-object p1, p0, Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel;->deserializer:Lcom/adapty/ui/onboardings/internal/serialization/OnboardingCommonDeserializer;

    new-instance p1, Ljava/util/concurrent/atomic/AtomicLong;

    const-wide/16 v0, 0x0

    invoke-direct {p1, v0, v1}, Ljava/util/concurrent/atomic/AtomicLong;-><init>(J)V

    iput-object p1, p0, Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel;->sessionCounter:Ljava/util/concurrent/atomic/AtomicLong;

    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicLong;->incrementAndGet()J

    move-result-wide v0

    iput-wide v0, p0, Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel;->currentSessionId:J

    const/4 p1, 0x0

    const/4 v0, 0x1

    const/4 v1, 0x0

    const/4 v2, 0x5

    invoke-static {p1, v0, v1, v2}, LU51;->d(IILcr;I)LpT1;

    move-result-object v3

    iput-object v3, p0, Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel;->_actions:LS31;

    new-instance v4, LsD1;

    invoke-direct {v4, v3}, LsD1;-><init>(LpT1;)V

    new-instance v3, Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel$special$$inlined$filter$1;

    invoke-direct {v3, v4, p0}, Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel$special$$inlined$filter$1;-><init>(Ly90;Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel;)V

    new-instance v4, Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel$special$$inlined$map$1;

    invoke-direct {v4, v3}, Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel$special$$inlined$map$1;-><init>(Ly90;)V

    iput-object v4, p0, Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel;->actions:Ly90;

    invoke-static {p1, v0, v1, v2}, LU51;->d(IILcr;I)LpT1;

    move-result-object v3

    iput-object v3, p0, Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel;->_analytics:LS31;

    new-instance v4, LsD1;

    invoke-direct {v4, v3}, LsD1;-><init>(LpT1;)V

    new-instance v3, Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel$special$$inlined$filter$2;

    invoke-direct {v3, v4, p0}, Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel$special$$inlined$filter$2;-><init>(Ly90;Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel;)V

    new-instance v4, Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel$special$$inlined$map$2;

    invoke-direct {v4, v3}, Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel$special$$inlined$map$2;-><init>(Ly90;)V

    iput-object v4, p0, Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel;->analytics:Ly90;

    invoke-static {p1, v0, v1, v2}, LU51;->d(IILcr;I)LpT1;

    move-result-object v3

    iput-object v3, p0, Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel;->_errors:LS31;

    new-instance v4, LsD1;

    invoke-direct {v4, v3}, LsD1;-><init>(LpT1;)V

    new-instance v3, Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel$special$$inlined$filter$3;

    invoke-direct {v3, v4, p0}, Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel$special$$inlined$filter$3;-><init>(Ly90;Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel;)V

    new-instance v4, Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel$special$$inlined$map$3;

    invoke-direct {v4, v3}, Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel$special$$inlined$map$3;-><init>(Ly90;)V

    iput-object v4, p0, Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel;->errors:Ly90;

    invoke-static {p1, v0, v1, v2}, LU51;->d(IILcr;I)LpT1;

    move-result-object p1

    iput-object p1, p0, Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel;->_onboardingLoaded:LS31;

    new-instance v1, LsD1;

    invoke-direct {v1, p1}, LsD1;-><init>(LpT1;)V

    new-instance p1, Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel$special$$inlined$filter$4;

    invoke-direct {p1, v1, p0}, Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel$special$$inlined$filter$4;-><init>(Ly90;Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel;)V

    new-instance v1, Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel$special$$inlined$map$4;

    invoke-direct {v1, p1}, Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel$special$$inlined$map$4;-><init>(Ly90;)V

    iput-object v1, p0, Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel;->onboardingLoaded:Ly90;

    iput-boolean v0, p0, Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel;->safeAreaPaddings:Z

    return-void
.end method

.method public static final synthetic access$getCurrentSessionId$p(Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel;)J
    .locals 2

    iget-wide v0, p0, Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel;->currentSessionId:J

    return-wide v0
.end method

.method private final handleAnalyticsEvent(Lcom/adapty/ui/onboardings/events/AdaptyOnboardingAnalyticsEvent;)V
    .locals 4

    iget-object v0, p0, Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel;->_analytics:LS31;

    new-instance v1, Lcom/adapty/ui/onboardings/internal/ui/SessionedEmission;

    iget-wide v2, p0, Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel;->currentSessionId:J

    invoke-direct {v1, p1, v2, v3}, Lcom/adapty/ui/onboardings/internal/ui/SessionedEmission;-><init>(Ljava/lang/Object;J)V

    invoke-interface {v0, v1}, LS31;->b(Ljava/lang/Object;)Z

    instance-of v0, p1, Lcom/adapty/ui/onboardings/events/AdaptyOnboardingAnalyticsEvent$ScreenPresented;

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel;->onboardingConfig:Lcom/adapty/ui/onboardings/AdaptyOnboardingConfiguration;

    if-eqz v0, :cond_0

    sget-object v1, Lcom/adapty/Adapty;->INSTANCE:Lcom/adapty/Adapty;

    invoke-virtual {v0}, Lcom/adapty/ui/onboardings/AdaptyOnboardingConfiguration;->getOnboarding$adapty_ui_release()Lcom/adapty/models/AdaptyOnboarding;

    move-result-object v0

    invoke-virtual {p1}, Lcom/adapty/ui/onboardings/events/AdaptyOnboardingAnalyticsEvent;->getMeta()Lcom/adapty/ui/onboardings/AdaptyOnboardingMetaParams;

    move-result-object v2

    invoke-virtual {v2}, Lcom/adapty/ui/onboardings/AdaptyOnboardingMetaParams;->getScreenClientId()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1}, Lcom/adapty/ui/onboardings/events/AdaptyOnboardingAnalyticsEvent;->getMeta()Lcom/adapty/ui/onboardings/AdaptyOnboardingMetaParams;

    move-result-object v3

    invoke-virtual {v3}, Lcom/adapty/ui/onboardings/AdaptyOnboardingMetaParams;->getScreenIndex()I

    move-result v3

    invoke-virtual {p1}, Lcom/adapty/ui/onboardings/events/AdaptyOnboardingAnalyticsEvent;->getMeta()Lcom/adapty/ui/onboardings/AdaptyOnboardingMetaParams;

    move-result-object p1

    invoke-virtual {p1}, Lcom/adapty/ui/onboardings/AdaptyOnboardingMetaParams;->isLastScreen()Z

    move-result p1

    invoke-virtual {v1, v0, v2, v3, p1}, Lcom/adapty/Adapty;->logShowOnboardingInternal$adapty_release(Lcom/adapty/models/AdaptyOnboarding;Ljava/lang/String;IZ)V

    :cond_0
    return-void
.end method


# virtual methods
.method public final clearState()V
    .locals 2

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel;->hasFinishedLoading:Z

    const/4 v0, 0x0

    iput-object v0, p0, Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel;->onboardingConfig:Lcom/adapty/ui/onboardings/AdaptyOnboardingConfiguration;

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel;->safeAreaPaddings:Z

    iget-object v0, p0, Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel;->sessionCounter:Ljava/util/concurrent/atomic/AtomicLong;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicLong;->incrementAndGet()J

    move-result-wide v0

    iput-wide v0, p0, Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel;->currentSessionId:J

    return-void
.end method

.method public final emitError(Lcom/adapty/ui/onboardings/errors/AdaptyOnboardingError;)V
    .locals 4

    const-string v0, "error"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel;->_errors:LS31;

    new-instance v1, Lcom/adapty/ui/onboardings/internal/ui/SessionedEmission;

    iget-wide v2, p0, Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel;->currentSessionId:J

    invoke-direct {v1, p1, v2, v3}, Lcom/adapty/ui/onboardings/internal/ui/SessionedEmission;-><init>(Ljava/lang/Object;J)V

    invoke-interface {v0, v1}, LS31;->b(Ljava/lang/Object;)Z

    return-void
.end method

.method public final getActions()Ly90;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ly90;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel;->actions:Ly90;

    return-object v0
.end method

.method public final getAnalytics()Ly90;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ly90;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel;->analytics:Ly90;

    return-object v0
.end method

.method public final getErrors()Ly90;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ly90;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel;->errors:Ly90;

    return-object v0
.end method

.method public final getHasFinishedLoading()Z
    .locals 1

    iget-boolean v0, p0, Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel;->hasFinishedLoading:Z

    return v0
.end method

.method public final getOnboardingConfig()Lcom/adapty/ui/onboardings/AdaptyOnboardingConfiguration;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel;->onboardingConfig:Lcom/adapty/ui/onboardings/AdaptyOnboardingConfiguration;

    return-object v0
.end method

.method public final getOnboardingLoaded()Ly90;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ly90;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel;->onboardingLoaded:Ly90;

    return-object v0
.end method

.method public final getSafeAreaPaddings()Z
    .locals 1

    iget-boolean v0, p0, Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel;->safeAreaPaddings:Z

    return v0
.end method

.method public final processMessage(Ljava/lang/String;)V
    .locals 4

    const-string v0, "message"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel;->deserializer:Lcom/adapty/ui/onboardings/internal/serialization/OnboardingCommonDeserializer;

    invoke-virtual {v0, p1}, Lcom/adapty/ui/onboardings/internal/serialization/OnboardingCommonDeserializer;->deserialize-IoAF18A(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {p1}, LjI1;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object v0

    if-nez v0, :cond_3

    check-cast p1, Lcom/adapty/ui/onboardings/internal/util/OneOf;

    instance-of v0, p1, Lcom/adapty/ui/onboardings/internal/util/OneOf$First;

    if-eqz v0, :cond_1

    check-cast p1, Lcom/adapty/ui/onboardings/internal/util/OneOf$First;

    invoke-virtual {p1}, Lcom/adapty/ui/onboardings/internal/util/OneOf$First;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingAction;

    instance-of v0, v0, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingLoadedAction;

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel;->_onboardingLoaded:LS31;

    new-instance v1, Lcom/adapty/ui/onboardings/internal/ui/SessionedEmission;

    invoke-virtual {p1}, Lcom/adapty/ui/onboardings/internal/util/OneOf$First;->getValue()Ljava/lang/Object;

    move-result-object p1

    iget-wide v2, p0, Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel;->currentSessionId:J

    invoke-direct {v1, p1, v2, v3}, Lcom/adapty/ui/onboardings/internal/ui/SessionedEmission;-><init>(Ljava/lang/Object;J)V

    invoke-interface {v0, v1}, LS31;->b(Ljava/lang/Object;)Z

    return-void

    :cond_0
    iget-object v0, p0, Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel;->_actions:LS31;

    new-instance v1, Lcom/adapty/ui/onboardings/internal/ui/SessionedEmission;

    invoke-virtual {p1}, Lcom/adapty/ui/onboardings/internal/util/OneOf$First;->getValue()Ljava/lang/Object;

    move-result-object p1

    iget-wide v2, p0, Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel;->currentSessionId:J

    invoke-direct {v1, p1, v2, v3}, Lcom/adapty/ui/onboardings/internal/ui/SessionedEmission;-><init>(Ljava/lang/Object;J)V

    invoke-interface {v0, v1}, LS31;->b(Ljava/lang/Object;)Z

    return-void

    :cond_1
    instance-of v0, p1, Lcom/adapty/ui/onboardings/internal/util/OneOf$Second;

    if-eqz v0, :cond_2

    check-cast p1, Lcom/adapty/ui/onboardings/internal/util/OneOf$Second;

    invoke-virtual {p1}, Lcom/adapty/ui/onboardings/internal/util/OneOf$Second;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/adapty/ui/onboardings/events/AdaptyOnboardingAnalyticsEvent;

    invoke-direct {p0, p1}, Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel;->handleAnalyticsEvent(Lcom/adapty/ui/onboardings/events/AdaptyOnboardingAnalyticsEvent;)V

    return-void

    :cond_2
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :cond_3
    new-instance p1, Lcom/adapty/ui/onboardings/errors/AdaptyOnboardingError$Unknown;

    invoke-direct {p1, v0}, Lcom/adapty/ui/onboardings/errors/AdaptyOnboardingError$Unknown;-><init>(Ljava/lang/Throwable;)V

    invoke-virtual {p0, p1}, Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel;->emitError(Lcom/adapty/ui/onboardings/errors/AdaptyOnboardingError;)V

    return-void
.end method

.method public final setHasFinishedLoading(Z)V
    .locals 0

    iput-boolean p1, p0, Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel;->hasFinishedLoading:Z

    return-void
.end method

.method public final setOnboardingConfig(Lcom/adapty/ui/onboardings/AdaptyOnboardingConfiguration;)V
    .locals 0

    iput-object p1, p0, Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel;->onboardingConfig:Lcom/adapty/ui/onboardings/AdaptyOnboardingConfiguration;

    return-void
.end method

.method public final setSafeAreaPaddings(Z)V
    .locals 0

    iput-boolean p1, p0, Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel;->safeAreaPaddings:Z

    return-void
.end method
