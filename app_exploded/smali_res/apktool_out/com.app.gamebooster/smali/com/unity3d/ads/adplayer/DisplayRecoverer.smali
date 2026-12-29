.class public final Lcom/unity3d/ads/adplayer/DisplayRecoverer;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/unity3d/ads/adplayer/DisplayRecoverer$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0010\t\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u000f\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0000\u0018\u0000 @2\u00020\u0001:\u0001@BI\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\u000c\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0018\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0082@\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0002\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u0002H\u0002\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u001f\u0010#\u001a\u00020\"2\u0006\u0010\u001f\u001a\u00020\u000c2\u0006\u0010!\u001a\u00020 H\u0002\u00a2\u0006\u0004\u0008#\u0010$J\u001d\u0010)\u001a\u0008\u0012\u0004\u0012\u00020\u001c0&2\u0006\u0010%\u001a\u00020\u000cH\u0002\u00a2\u0006\u0004\u0008\'\u0010(J\u0015\u0010,\u001a\u00020\u001c2\u0006\u0010+\u001a\u00020*\u00a2\u0006\u0004\u0008,\u0010-J\u0018\u0010/\u001a\u00020\u00142\u0006\u0010.\u001a\u00020\u0014H\u0086@\u00a2\u0006\u0004\u0008/\u0010\u0017J\r\u00100\u001a\u00020\u001c\u00a2\u0006\u0004\u00080\u00101R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u00102R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u00103R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0007\u00104R\u0014\u0010\t\u001a\u00020\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\t\u00105R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000b\u00106R\u0014\u0010\r\u001a\u00020\u000c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\r\u00107R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000f\u00108R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0011\u00109R\u0014\u0010;\u001a\u00020:8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008;\u0010<R\u0014\u0010>\u001a\u00020=8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008>\u0010?\u00a8\u0006A"
    }
    d2 = {
        "Lcom/unity3d/ads/adplayer/DisplayRecoverer;",
        "",
        "",
        "opportunityId",
        "Lcom/unity3d/ads/core/data/model/AdObject;",
        "adObject",
        "Lcom/unity3d/ads/core/data/repository/SessionRepository;",
        "sessionRepository",
        "Lcom/unity3d/ads/core/data/repository/FocusRepository;",
        "focusRepository",
        "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;",
        "sendDiagnosticEvent",
        "Landroid/content/Context;",
        "context",
        "Lcom/unity3d/ads/core/data/repository/OrientationRepository;",
        "orientationRepository",
        "Lcom/unity3d/ads/adplayer/AndroidShowOptions;",
        "showOptions",
        "<init>",
        "(Ljava/lang/String;Lcom/unity3d/ads/core/data/model/AdObject;Lcom/unity3d/ads/core/data/repository/SessionRepository;Lcom/unity3d/ads/core/data/repository/FocusRepository;Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;Landroid/content/Context;Lcom/unity3d/ads/core/data/repository/OrientationRepository;Lcom/unity3d/ads/adplayer/AndroidShowOptions;)V",
        "",
        "taskRemoved",
        "attemptDisplayRecovery",
        "(ZLyF;)Ljava/lang/Object;",
        "",
        "maxBackgroundAgeMs",
        "()J",
        "reason",
        "LTi2;",
        "fail",
        "(Ljava/lang/String;)V",
        "providedContext",
        "",
        "intentFlags",
        "Landroid/content/Intent;",
        "getIntent",
        "(Landroid/content/Context;I)Landroid/content/Intent;",
        "startContext",
        "LjI1;",
        "launchDisplay-IoAF18A",
        "(Landroid/content/Context;)Ljava/lang/Object;",
        "launchDisplay",
        "LSG;",
        "scope",
        "start",
        "(LSG;)V",
        "sdkAlreadyDestroyed",
        "handleExternalDestroy",
        "stop",
        "()V",
        "Ljava/lang/String;",
        "Lcom/unity3d/ads/core/data/model/AdObject;",
        "Lcom/unity3d/ads/core/data/repository/SessionRepository;",
        "Lcom/unity3d/ads/core/data/repository/FocusRepository;",
        "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;",
        "Landroid/content/Context;",
        "Lcom/unity3d/ads/core/data/repository/OrientationRepository;",
        "Lcom/unity3d/ads/adplayer/AndroidShowOptions;",
        "Ljava/util/concurrent/atomic/AtomicBoolean;",
        "incidentInProgress",
        "Ljava/util/concurrent/atomic/AtomicBoolean;",
        "Ljava/util/concurrent/atomic/AtomicLong;",
        "displayHiddenAtMs",
        "Ljava/util/concurrent/atomic/AtomicLong;",
        "Companion",
        "unity-ads_defaultRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final Companion:Lcom/unity3d/ads/adplayer/DisplayRecoverer$Companion;

.field public static final DEFAULT_MAX_BACKGROUND_AGE_MS:J = 0x7530L

.field public static final EXTRA_RECOVERY_REATTACH:Ljava/lang/String; = "isRecoveryReattach"

.field private static final RECOVERY_TIMEOUT_MS:J = 0x1388L


# instance fields
.field private final adObject:Lcom/unity3d/ads/core/data/model/AdObject;

.field private final context:Landroid/content/Context;

.field private final displayHiddenAtMs:Ljava/util/concurrent/atomic/AtomicLong;

.field private final focusRepository:Lcom/unity3d/ads/core/data/repository/FocusRepository;

.field private final incidentInProgress:Ljava/util/concurrent/atomic/AtomicBoolean;

.field private final opportunityId:Ljava/lang/String;

.field private final orientationRepository:Lcom/unity3d/ads/core/data/repository/OrientationRepository;

.field private final sendDiagnosticEvent:Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;

.field private final sessionRepository:Lcom/unity3d/ads/core/data/repository/SessionRepository;

.field private final showOptions:Lcom/unity3d/ads/adplayer/AndroidShowOptions;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/unity3d/ads/adplayer/DisplayRecoverer$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/unity3d/ads/adplayer/DisplayRecoverer$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/unity3d/ads/adplayer/DisplayRecoverer;->Companion:Lcom/unity3d/ads/adplayer/DisplayRecoverer$Companion;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Lcom/unity3d/ads/core/data/model/AdObject;Lcom/unity3d/ads/core/data/repository/SessionRepository;Lcom/unity3d/ads/core/data/repository/FocusRepository;Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;Landroid/content/Context;Lcom/unity3d/ads/core/data/repository/OrientationRepository;Lcom/unity3d/ads/adplayer/AndroidShowOptions;)V
    .locals 1

    const-string v0, "opportunityId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "sessionRepository"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "focusRepository"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "sendDiagnosticEvent"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "context"

    invoke-static {p6, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "orientationRepository"

    invoke-static {p7, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "showOptions"

    invoke-static {p8, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/unity3d/ads/adplayer/DisplayRecoverer;->opportunityId:Ljava/lang/String;

    iput-object p2, p0, Lcom/unity3d/ads/adplayer/DisplayRecoverer;->adObject:Lcom/unity3d/ads/core/data/model/AdObject;

    iput-object p3, p0, Lcom/unity3d/ads/adplayer/DisplayRecoverer;->sessionRepository:Lcom/unity3d/ads/core/data/repository/SessionRepository;

    iput-object p4, p0, Lcom/unity3d/ads/adplayer/DisplayRecoverer;->focusRepository:Lcom/unity3d/ads/core/data/repository/FocusRepository;

    iput-object p5, p0, Lcom/unity3d/ads/adplayer/DisplayRecoverer;->sendDiagnosticEvent:Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;

    iput-object p6, p0, Lcom/unity3d/ads/adplayer/DisplayRecoverer;->context:Landroid/content/Context;

    iput-object p7, p0, Lcom/unity3d/ads/adplayer/DisplayRecoverer;->orientationRepository:Lcom/unity3d/ads/core/data/repository/OrientationRepository;

    iput-object p8, p0, Lcom/unity3d/ads/adplayer/DisplayRecoverer;->showOptions:Lcom/unity3d/ads/adplayer/AndroidShowOptions;

    new-instance p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 p2, 0x0

    invoke-direct {p1, p2}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object p1, p0, Lcom/unity3d/ads/adplayer/DisplayRecoverer;->incidentInProgress:Ljava/util/concurrent/atomic/AtomicBoolean;

    new-instance p1, Ljava/util/concurrent/atomic/AtomicLong;

    const-wide/16 p2, 0x0

    invoke-direct {p1, p2, p3}, Ljava/util/concurrent/atomic/AtomicLong;-><init>(J)V

    iput-object p1, p0, Lcom/unity3d/ads/adplayer/DisplayRecoverer;->displayHiddenAtMs:Ljava/util/concurrent/atomic/AtomicLong;

    return-void
.end method

.method public static final synthetic access$attemptDisplayRecovery(Lcom/unity3d/ads/adplayer/DisplayRecoverer;ZLyF;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1, p2}, Lcom/unity3d/ads/adplayer/DisplayRecoverer;->attemptDisplayRecovery(ZLyF;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$getAdObject$p(Lcom/unity3d/ads/adplayer/DisplayRecoverer;)Lcom/unity3d/ads/core/data/model/AdObject;
    .locals 0

    iget-object p0, p0, Lcom/unity3d/ads/adplayer/DisplayRecoverer;->adObject:Lcom/unity3d/ads/core/data/model/AdObject;

    return-object p0
.end method

.method public static final synthetic access$getDisplayHiddenAtMs$p(Lcom/unity3d/ads/adplayer/DisplayRecoverer;)Ljava/util/concurrent/atomic/AtomicLong;
    .locals 0

    iget-object p0, p0, Lcom/unity3d/ads/adplayer/DisplayRecoverer;->displayHiddenAtMs:Ljava/util/concurrent/atomic/AtomicLong;

    return-object p0
.end method

.method public static final synthetic access$getFocusRepository$p(Lcom/unity3d/ads/adplayer/DisplayRecoverer;)Lcom/unity3d/ads/core/data/repository/FocusRepository;
    .locals 0

    iget-object p0, p0, Lcom/unity3d/ads/adplayer/DisplayRecoverer;->focusRepository:Lcom/unity3d/ads/core/data/repository/FocusRepository;

    return-object p0
.end method

.method public static final synthetic access$getIncidentInProgress$p(Lcom/unity3d/ads/adplayer/DisplayRecoverer;)Ljava/util/concurrent/atomic/AtomicBoolean;
    .locals 0

    iget-object p0, p0, Lcom/unity3d/ads/adplayer/DisplayRecoverer;->incidentInProgress:Ljava/util/concurrent/atomic/AtomicBoolean;

    return-object p0
.end method

.method public static final synthetic access$getOpportunityId$p(Lcom/unity3d/ads/adplayer/DisplayRecoverer;)Ljava/lang/String;
    .locals 0

    iget-object p0, p0, Lcom/unity3d/ads/adplayer/DisplayRecoverer;->opportunityId:Ljava/lang/String;

    return-object p0
.end method

.method public static final synthetic access$getSendDiagnosticEvent$p(Lcom/unity3d/ads/adplayer/DisplayRecoverer;)Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;
    .locals 0

    iget-object p0, p0, Lcom/unity3d/ads/adplayer/DisplayRecoverer;->sendDiagnosticEvent:Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;

    return-object p0
.end method

.method public static final synthetic access$launchDisplay-IoAF18A(Lcom/unity3d/ads/adplayer/DisplayRecoverer;Landroid/content/Context;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Lcom/unity3d/ads/adplayer/DisplayRecoverer;->launchDisplay-IoAF18A(Landroid/content/Context;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private final attemptDisplayRecovery(ZLyF;)Ljava/lang/Object;
    .locals 21
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    move-object/from16 v0, p0

    move-object/from16 v1, p2

    instance-of v2, v1, Lcom/unity3d/ads/adplayer/DisplayRecoverer$attemptDisplayRecovery$1;

    if-eqz v2, :cond_0

    move-object v2, v1

    check-cast v2, Lcom/unity3d/ads/adplayer/DisplayRecoverer$attemptDisplayRecovery$1;

    iget v3, v2, Lcom/unity3d/ads/adplayer/DisplayRecoverer$attemptDisplayRecovery$1;->label:I

    const/high16 v4, -0x80000000

    and-int v5, v3, v4

    if-eqz v5, :cond_0

    sub-int/2addr v3, v4

    iput v3, v2, Lcom/unity3d/ads/adplayer/DisplayRecoverer$attemptDisplayRecovery$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v2, Lcom/unity3d/ads/adplayer/DisplayRecoverer$attemptDisplayRecovery$1;

    invoke-direct {v2, v0, v1}, Lcom/unity3d/ads/adplayer/DisplayRecoverer$attemptDisplayRecovery$1;-><init>(Lcom/unity3d/ads/adplayer/DisplayRecoverer;LyF;)V

    :goto_0
    iget-object v1, v2, Lcom/unity3d/ads/adplayer/DisplayRecoverer$attemptDisplayRecovery$1;->result:Ljava/lang/Object;

    sget-object v3, LTG;->a:LTG;

    iget v4, v2, Lcom/unity3d/ads/adplayer/DisplayRecoverer$attemptDisplayRecovery$1;->label:I

    const-wide/16 v5, 0x1388

    const/4 v7, 0x2

    const/4 v8, 0x0

    const/4 v9, 0x1

    if-eqz v4, :cond_3

    if-eq v4, v9, :cond_2

    if-ne v4, v7, :cond_1

    invoke-static {v1}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_4

    :cond_1
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_2
    invoke-static {v1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    invoke-static {v1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object v10, v0, Lcom/unity3d/ads/adplayer/DisplayRecoverer;->sendDiagnosticEvent:Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;

    iget-object v15, v0, Lcom/unity3d/ads/adplayer/DisplayRecoverer;->adObject:Lcom/unity3d/ads/core/data/model/AdObject;

    const/16 v19, 0xee

    const/16 v20, 0x0

    const-string v11, "native_show_display_recovery_attempt"

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    invoke-static/range {v10 .. v20}, Lcom/unity3d/ads/core/domain/SendDiagnosticEvent$DefaultImpls;->invoke$default(Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;Ljava/lang/String;Ljava/lang/Double;Ljava/util/Map;Ljava/util/Map;Lcom/unity3d/ads/core/data/model/AdObject;Ljava/lang/Integer;Lus;Lcom/unity3d/ads/MediationInfo;ILjava/lang/Object;)V

    if-eqz p1, :cond_4

    const-string v1, "task_removed"

    invoke-direct {v0, v1}, Lcom/unity3d/ads/adplayer/DisplayRecoverer;->fail(Ljava/lang/String;)V

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object v1

    :cond_4
    iget-object v1, v0, Lcom/unity3d/ads/adplayer/DisplayRecoverer;->displayHiddenAtMs:Ljava/util/concurrent/atomic/AtomicLong;

    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    move-result-wide v10

    const-wide/16 v12, 0x0

    cmp-long v1, v10, v12

    if-eqz v1, :cond_5

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v12

    sub-long/2addr v12, v10

    invoke-direct {v0}, Lcom/unity3d/ads/adplayer/DisplayRecoverer;->maxBackgroundAgeMs()J

    move-result-wide v10

    cmp-long v1, v12, v10

    if-lez v1, :cond_5

    const-string v1, "background_age_exceeded"

    invoke-direct {v0, v1}, Lcom/unity3d/ads/adplayer/DisplayRecoverer;->fail(Ljava/lang/String;)V

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object v1

    :cond_5
    new-instance v1, Lcom/unity3d/ads/adplayer/DisplayRecoverer$attemptDisplayRecovery$foregrounded$1;

    invoke-direct {v1, v0, v8}, Lcom/unity3d/ads/adplayer/DisplayRecoverer$attemptDisplayRecovery$foregrounded$1;-><init>(Lcom/unity3d/ads/adplayer/DisplayRecoverer;LyF;)V

    iput v9, v2, Lcom/unity3d/ads/adplayer/DisplayRecoverer$attemptDisplayRecovery$1;->label:I

    invoke-static {v5, v6, v1, v2}, LC90;->m0(JLkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v3, :cond_6

    goto :goto_3

    :cond_6
    :goto_1
    check-cast v1, Landroid/app/Activity;

    if-nez v1, :cond_7

    const-string v1, "foreground_timeout"

    invoke-direct {v0, v1}, Lcom/unity3d/ads/adplayer/DisplayRecoverer;->fail(Ljava/lang/String;)V

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object v1

    :cond_7
    iget-object v4, v0, Lcom/unity3d/ads/adplayer/DisplayRecoverer;->adObject:Lcom/unity3d/ads/core/data/model/AdObject;

    if-eqz v4, :cond_8

    invoke-virtual {v4}, Lcom/unity3d/ads/core/data/model/AdObject;->getActivity()Ljava/lang/ref/WeakReference;

    move-result-object v4

    if-eqz v4, :cond_8

    invoke-virtual {v4}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroid/app/Activity;

    goto :goto_2

    :cond_8
    move-object v4, v8

    :goto_2
    if-eqz v4, :cond_9

    if-eq v4, v1, :cond_9

    const-string v1, "host_mismatch"

    invoke-direct {v0, v1}, Lcom/unity3d/ads/adplayer/DisplayRecoverer;->fail(Ljava/lang/String;)V

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object v1

    :cond_9
    new-instance v4, Lcom/unity3d/ads/adplayer/DisplayRecoverer$attemptDisplayRecovery$confirmed$1;

    invoke-direct {v4, v0, v1, v8}, Lcom/unity3d/ads/adplayer/DisplayRecoverer$attemptDisplayRecovery$confirmed$1;-><init>(Lcom/unity3d/ads/adplayer/DisplayRecoverer;Landroid/app/Activity;LyF;)V

    iput v7, v2, Lcom/unity3d/ads/adplayer/DisplayRecoverer$attemptDisplayRecovery$1;->label:I

    invoke-static {v5, v6, v4, v2}, LC90;->m0(JLkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v3, :cond_a

    :goto_3
    return-object v3

    :cond_a
    :goto_4
    check-cast v1, Lcom/unity3d/ads/adplayer/DisplayMessage;

    if-eqz v1, :cond_b

    iget-object v10, v0, Lcom/unity3d/ads/adplayer/DisplayRecoverer;->sendDiagnosticEvent:Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;

    iget-object v15, v0, Lcom/unity3d/ads/adplayer/DisplayRecoverer;->adObject:Lcom/unity3d/ads/core/data/model/AdObject;

    const/16 v19, 0xee

    const/16 v20, 0x0

    const-string v11, "native_show_display_recovery_success"

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    invoke-static/range {v10 .. v20}, Lcom/unity3d/ads/core/domain/SendDiagnosticEvent$DefaultImpls;->invoke$default(Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;Ljava/lang/String;Ljava/lang/Double;Ljava/util/Map;Ljava/util/Map;Lcom/unity3d/ads/core/data/model/AdObject;Ljava/lang/Integer;Lus;Lcom/unity3d/ads/MediationInfo;ILjava/lang/Object;)V

    goto :goto_5

    :cond_b
    const-string v1, "confirm_timeout"

    invoke-direct {v0, v1}, Lcom/unity3d/ads/adplayer/DisplayRecoverer;->fail(Ljava/lang/String;)V

    const/4 v9, 0x0

    :goto_5
    invoke-static {v9}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    return-object v1
.end method

.method private final fail(Ljava/lang/String;)V
    .locals 11

    iget-object v0, p0, Lcom/unity3d/ads/adplayer/DisplayRecoverer;->sendDiagnosticEvent:Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;

    const-string v1, "reason"

    invoke-static {v1, p1}, LLz;->p(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;

    move-result-object v3

    iget-object v5, p0, Lcom/unity3d/ads/adplayer/DisplayRecoverer;->adObject:Lcom/unity3d/ads/core/data/model/AdObject;

    const/16 v9, 0xea

    const/4 v10, 0x0

    const-string v1, "native_show_display_recovery_failure"

    const/4 v2, 0x0

    const/4 v4, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    invoke-static/range {v0 .. v10}, Lcom/unity3d/ads/core/domain/SendDiagnosticEvent$DefaultImpls;->invoke$default(Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;Ljava/lang/String;Ljava/lang/Double;Ljava/util/Map;Ljava/util/Map;Lcom/unity3d/ads/core/data/model/AdObject;Ljava/lang/Integer;Lus;Lcom/unity3d/ads/MediationInfo;ILjava/lang/Object;)V

    return-void
.end method

.method private final getIntent(Landroid/content/Context;I)Landroid/content/Intent;
    .locals 2

    new-instance v0, Landroid/content/Intent;

    const-class v1, Lcom/unity3d/ads/adplayer/FullScreenWebViewDisplay;

    invoke-direct {v0, p1, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string p1, "opportunityId"

    iget-object v1, p0, Lcom/unity3d/ads/adplayer/DisplayRecoverer;->opportunityId:Ljava/lang/String;

    invoke-virtual {v0, p1, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    iget-object p1, p0, Lcom/unity3d/ads/adplayer/DisplayRecoverer;->showOptions:Lcom/unity3d/ads/adplayer/AndroidShowOptions;

    invoke-virtual {p1}, Lcom/unity3d/ads/adplayer/AndroidShowOptions;->getUnityAdsShowOptions()Ljava/util/Map;

    move-result-object p1

    if-eqz p1, :cond_0

    new-instance v1, Lorg/json/JSONObject;

    invoke-direct {v1, p1}, Lorg/json/JSONObject;-><init>(Ljava/util/Map;)V

    invoke-virtual {v1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v1, "showOptions"

    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    :cond_0
    invoke-virtual {v0, p2}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    iget-object p1, p0, Lcom/unity3d/ads/adplayer/DisplayRecoverer;->orientationRepository:Lcom/unity3d/ads/core/data/repository/OrientationRepository;

    invoke-virtual {p1}, Lcom/unity3d/ads/core/data/repository/OrientationRepository;->getResumedActivityOrientation()Le02;

    move-result-object p1

    invoke-interface {p1}, Le02;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p1

    const-string p2, "orientation"

    invoke-virtual {v0, p2, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    const-string p1, "isRecoveryReattach"

    const/4 p2, 0x1

    invoke-virtual {v0, p1, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    return-object v0
.end method

.method private final launchDisplay-IoAF18A(Landroid/content/Context;)Ljava/lang/Object;
    .locals 5

    sget-object v0, LTi2;->a:LTi2;

    iget-object v1, p0, Lcom/unity3d/ads/adplayer/DisplayRecoverer;->sessionRepository:Lcom/unity3d/ads/core/data/repository/SessionRepository;

    invoke-interface {v1}, Lcom/unity3d/ads/core/data/repository/SessionRepository;->getNativeConfiguration()Lg51;

    move-result-object v1

    invoke-virtual {v1}, Lg51;->I()I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :goto_0
    const/high16 v1, 0x10010000

    if-eqz v2, :cond_1

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    goto :goto_1

    :cond_1
    move v2, v1

    :goto_1
    :try_start_0
    invoke-direct {p0, p1, v2}, Lcom/unity3d/ads/adplayer/DisplayRecoverer;->getIntent(Landroid/content/Context;I)Landroid/content/Intent;

    move-result-object v3

    invoke-static {p1, v3}, Lcom/unity3d/ads/adplayer/DisplayRecoverer;->safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Landroid/content/Context;Landroid/content/Intent;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    move-object v3, v0

    goto :goto_2

    :catchall_0
    move-exception v3

    invoke-static {v3}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v3

    :goto_2
    invoke-static {v3}, LjI1;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object v4

    if-nez v4, :cond_2

    goto :goto_5

    :cond_2
    if-eq v2, v1, :cond_3

    :try_start_1
    invoke-direct {p0, p1, v1}, Lcom/unity3d/ads/adplayer/DisplayRecoverer;->getIntent(Landroid/content/Context;I)Landroid/content/Intent;

    move-result-object v1

    invoke-static {p1, v1}, Lcom/unity3d/ads/adplayer/DisplayRecoverer;->safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Landroid/content/Context;Landroid/content/Intent;)V

    goto :goto_4

    :catchall_1
    move-exception p1

    goto :goto_3

    :cond_3
    throw v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :goto_3
    invoke-static {p1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v0

    :goto_4
    move-object v3, v0

    :goto_5
    return-object v3
.end method

.method private final maxBackgroundAgeMs()J
    .locals 2

    iget-object v0, p0, Lcom/unity3d/ads/adplayer/DisplayRecoverer;->sessionRepository:Lcom/unity3d/ads/core/data/repository/SessionRepository;

    invoke-interface {v0}, Lcom/unity3d/ads/core/data/repository/SessionRepository;->getFeatureFlags()Ld51;

    move-result-object v0

    invoke-virtual {v0}, Ld51;->x()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    if-eqz v1, :cond_1

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v0

    int-to-long v0, v0

    return-wide v0

    :cond_1
    const-wide/16 v0, 0x7530

    return-wide v0
.end method

.method public static safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 1
    .param p0, "p0"    # Landroid/content/Context;
    .param p1, "p1"    # Landroid/content/Intent;

    const-string v0, "SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V"

    invoke-static {v0}, Lcom/safedk/android/utils/Logger;->d(Ljava/lang/String;)I

    if-nez p1, :cond_0

    return-void

    :cond_0
    const-string v0, "com.unity3d.ads"

    invoke-static {p1, v0}, Lcom/safedk/android/analytics/brandsafety/BrandSafetyUtils;->detectAdClick(Landroid/content/Intent;Ljava/lang/String;)V

    invoke-virtual {p0, p1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    return-void
.end method


# virtual methods
.method public final handleExternalDestroy(ZLyF;)Ljava/lang/Object;
    .locals 18
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    move-object/from16 v1, p0

    move-object/from16 v0, p2

    instance-of v2, v0, Lcom/unity3d/ads/adplayer/DisplayRecoverer$handleExternalDestroy$1;

    if-eqz v2, :cond_0

    move-object v2, v0

    check-cast v2, Lcom/unity3d/ads/adplayer/DisplayRecoverer$handleExternalDestroy$1;

    iget v3, v2, Lcom/unity3d/ads/adplayer/DisplayRecoverer$handleExternalDestroy$1;->label:I

    const/high16 v4, -0x80000000

    and-int v5, v3, v4

    if-eqz v5, :cond_0

    sub-int/2addr v3, v4

    iput v3, v2, Lcom/unity3d/ads/adplayer/DisplayRecoverer$handleExternalDestroy$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v2, Lcom/unity3d/ads/adplayer/DisplayRecoverer$handleExternalDestroy$1;

    invoke-direct {v2, v1, v0}, Lcom/unity3d/ads/adplayer/DisplayRecoverer$handleExternalDestroy$1;-><init>(Lcom/unity3d/ads/adplayer/DisplayRecoverer;LyF;)V

    :goto_0
    iget-object v0, v2, Lcom/unity3d/ads/adplayer/DisplayRecoverer$handleExternalDestroy$1;->result:Ljava/lang/Object;

    sget-object v3, LTG;->a:LTG;

    iget v4, v2, Lcom/unity3d/ads/adplayer/DisplayRecoverer$handleExternalDestroy$1;->label:I

    const/4 v5, 0x0

    const/4 v6, 0x1

    if-eqz v4, :cond_2

    if-ne v4, v6, :cond_1

    :try_start_0
    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception v0

    goto :goto_3

    :catch_0
    move-exception v0

    goto :goto_5

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V

    iget-object v0, v1, Lcom/unity3d/ads/adplayer/DisplayRecoverer;->incidentInProgress:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0, v5, v6}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    move-result v0

    if-nez v0, :cond_3

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    return-object v0

    :cond_3
    :try_start_1
    invoke-static {v1}, Lcom/unity3d/ads/adplayer/DisplayRecoverer;->access$getSendDiagnosticEvent$p(Lcom/unity3d/ads/adplayer/DisplayRecoverer;)Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;

    move-result-object v7

    const-string v8, "native_show_display_external_destroy"

    invoke-static {v1}, Lcom/unity3d/ads/adplayer/DisplayRecoverer;->access$getAdObject$p(Lcom/unity3d/ads/adplayer/DisplayRecoverer;)Lcom/unity3d/ads/core/data/model/AdObject;

    move-result-object v12

    const/16 v16, 0xee

    const/16 v17, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    invoke-static/range {v7 .. v17}, Lcom/unity3d/ads/core/domain/SendDiagnosticEvent$DefaultImpls;->invoke$default(Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;Ljava/lang/String;Ljava/lang/Double;Ljava/util/Map;Ljava/util/Map;Lcom/unity3d/ads/core/data/model/AdObject;Ljava/lang/Integer;Lus;Lcom/unity3d/ads/MediationInfo;ILjava/lang/Object;)V

    sget-object v0, Lcom/unity3d/ads/adplayer/AdTaskRemovalDetectionService;->Companion:Lcom/unity3d/ads/adplayer/AdTaskRemovalDetectionService$Companion;

    invoke-virtual {v0}, Lcom/unity3d/ads/adplayer/AdTaskRemovalDetectionService$Companion;->consumeTaskRemoved()Z

    move-result v0

    if-nez p1, :cond_5

    iput v6, v2, Lcom/unity3d/ads/adplayer/DisplayRecoverer$handleExternalDestroy$1;->label:I

    invoke-static {v1, v0, v2}, Lcom/unity3d/ads/adplayer/DisplayRecoverer;->access$attemptDisplayRecovery(Lcom/unity3d/ads/adplayer/DisplayRecoverer;ZLyF;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v3, :cond_4

    return-object v3

    :cond_4
    :goto_1
    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_5

    goto :goto_2

    :cond_5
    move v6, v5

    :goto_2
    if-eqz v6, :cond_6

    invoke-static {v1}, Lcom/unity3d/ads/adplayer/DisplayRecoverer;->access$getIncidentInProgress$p(Lcom/unity3d/ads/adplayer/DisplayRecoverer;)Ljava/util/concurrent/atomic/AtomicBoolean;

    move-result-object v0

    invoke-virtual {v0, v5}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    :cond_6
    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_4

    :goto_3
    invoke-static {v0}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v0

    :goto_4
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    instance-of v3, v0, LiI1;

    if-eqz v3, :cond_7

    move-object v0, v2

    :cond_7
    return-object v0

    :goto_5
    throw v0
.end method

.method public final start(LSG;)V
    .locals 4

    const-string v0, "scope"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lcom/unity3d/ads/adplayer/AndroidFullscreenWebViewAdPlayer;->Companion:Lcom/unity3d/ads/adplayer/AndroidFullscreenWebViewAdPlayer$Companion;

    invoke-virtual {v0}, Lcom/unity3d/ads/adplayer/AndroidFullscreenWebViewAdPlayer$Companion;->getDisplayMessages()LS31;

    move-result-object v0

    new-instance v1, Lcom/unity3d/ads/adplayer/DisplayRecoverer$start$$inlined$filterIsInstance$1;

    invoke-direct {v1, v0}, Lcom/unity3d/ads/adplayer/DisplayRecoverer$start$$inlined$filterIsInstance$1;-><init>(Ly90;)V

    new-instance v0, Lcom/unity3d/ads/adplayer/DisplayRecoverer$start$$inlined$filter$1;

    invoke-direct {v0, v1, p0}, Lcom/unity3d/ads/adplayer/DisplayRecoverer$start$$inlined$filter$1;-><init>(Ly90;Lcom/unity3d/ads/adplayer/DisplayRecoverer;)V

    new-instance v1, Lcom/unity3d/ads/adplayer/DisplayRecoverer$start$2;

    const/4 v2, 0x0

    invoke-direct {v1, p0, v2}, Lcom/unity3d/ads/adplayer/DisplayRecoverer$start$2;-><init>(Lcom/unity3d/ads/adplayer/DisplayRecoverer;LyF;)V

    new-instance v2, LW90;

    const/4 v3, 0x2

    invoke-direct {v2, v0, v1, v3}, LW90;-><init>(Ly90;Lkotlin/jvm/functions/Function2;I)V

    invoke-static {v2, p1}, LC90;->R(Ly90;LSG;)LzZ1;

    return-void
.end method

.method public final stop()V
    .locals 2

    sget-object v0, Lcom/unity3d/ads/adplayer/AdTaskRemovalDetectionService;->Companion:Lcom/unity3d/ads/adplayer/AdTaskRemovalDetectionService$Companion;

    iget-object v1, p0, Lcom/unity3d/ads/adplayer/DisplayRecoverer;->context:Landroid/content/Context;

    invoke-virtual {v0, v1}, Lcom/unity3d/ads/adplayer/AdTaskRemovalDetectionService$Companion;->stop(Landroid/content/Context;)V

    return-void
.end method
