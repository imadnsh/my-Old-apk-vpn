.class public final Lcom/unity3d/ads/core/domain/AndroidShow;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/unity3d/ads/core/domain/Show;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/unity3d/ads/core/domain/AndroidShow$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\t\u0008\u0000\u0018\u0000 #2\u00020\u0001:\u0001#B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\"\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0082@\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J(\u0010\u0019\u001a\u0008\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u0011\u001a\u00020\u00102\u0008\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0096\u0002\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u0018\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0096@\u00a2\u0006\u0004\u0008\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010\u001fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0007\u0010 R\u0014\u0010\t\u001a\u00020\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\t\u0010!R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010\"\u00a8\u0006$"
    }
    d2 = {
        "Lcom/unity3d/ads/core/domain/AndroidShow;",
        "Lcom/unity3d/ads/core/domain/Show;",
        "Lcom/unity3d/ads/core/data/repository/AdRepository;",
        "adRepository",
        "Lcom/unity3d/ads/core/configuration/GameServerIdReader;",
        "gameServerIdReader",
        "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;",
        "sendDiagnosticEvent",
        "Lcom/unity3d/ads/core/domain/ValidateExtrasSize;",
        "validateExtrasSize",
        "Lcom/unity3d/ads/core/data/repository/AccelerometerRepository;",
        "accelerometerRepository",
        "<init>",
        "(Lcom/unity3d/ads/core/data/repository/AdRepository;Lcom/unity3d/ads/core/configuration/GameServerIdReader;Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;Lcom/unity3d/ads/core/domain/ValidateExtrasSize;Lcom/unity3d/ads/core/data/repository/AccelerometerRepository;)V",
        "Lcom/unity3d/ads/adplayer/DeferredAdPlayer;",
        "adPlayer",
        "Lcom/unity3d/ads/core/data/model/AdObject;",
        "adObject",
        "",
        "prepare",
        "(Lcom/unity3d/ads/adplayer/DeferredAdPlayer;Lcom/unity3d/ads/core/data/model/AdObject;LyF;)Ljava/lang/Object;",
        "Lcom/unity3d/ads/UnityAdsShowOptions;",
        "showOptions",
        "Ly90;",
        "Lcom/unity3d/ads/core/data/model/ShowEvent;",
        "invoke",
        "(Lcom/unity3d/ads/core/data/model/AdObject;Lcom/unity3d/ads/UnityAdsShowOptions;)Ly90;",
        "LTi2;",
        "terminate",
        "(Lcom/unity3d/ads/core/data/model/AdObject;LyF;)Ljava/lang/Object;",
        "Lcom/unity3d/ads/core/data/repository/AdRepository;",
        "Lcom/unity3d/ads/core/configuration/GameServerIdReader;",
        "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;",
        "Lcom/unity3d/ads/core/domain/ValidateExtrasSize;",
        "Lcom/unity3d/ads/core/data/repository/AccelerometerRepository;",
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
.field private static final Companion:Lcom/unity3d/ads/core/domain/AndroidShow$Companion;

.field public static final MSG_AD_VIEWER_LOAD_FAILED:Ljava/lang/String; = "Ad viewer failed to load"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field


# instance fields
.field private final accelerometerRepository:Lcom/unity3d/ads/core/data/repository/AccelerometerRepository;

.field private final adRepository:Lcom/unity3d/ads/core/data/repository/AdRepository;

.field private final gameServerIdReader:Lcom/unity3d/ads/core/configuration/GameServerIdReader;

.field private final sendDiagnosticEvent:Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;

.field private final validateExtrasSize:Lcom/unity3d/ads/core/domain/ValidateExtrasSize;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/unity3d/ads/core/domain/AndroidShow$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/unity3d/ads/core/domain/AndroidShow$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/unity3d/ads/core/domain/AndroidShow;->Companion:Lcom/unity3d/ads/core/domain/AndroidShow$Companion;

    return-void
.end method

.method public constructor <init>(Lcom/unity3d/ads/core/data/repository/AdRepository;Lcom/unity3d/ads/core/configuration/GameServerIdReader;Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;Lcom/unity3d/ads/core/domain/ValidateExtrasSize;Lcom/unity3d/ads/core/data/repository/AccelerometerRepository;)V
    .locals 1

    const-string v0, "adRepository"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "gameServerIdReader"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "sendDiagnosticEvent"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "validateExtrasSize"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "accelerometerRepository"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/unity3d/ads/core/domain/AndroidShow;->adRepository:Lcom/unity3d/ads/core/data/repository/AdRepository;

    iput-object p2, p0, Lcom/unity3d/ads/core/domain/AndroidShow;->gameServerIdReader:Lcom/unity3d/ads/core/configuration/GameServerIdReader;

    iput-object p3, p0, Lcom/unity3d/ads/core/domain/AndroidShow;->sendDiagnosticEvent:Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;

    iput-object p4, p0, Lcom/unity3d/ads/core/domain/AndroidShow;->validateExtrasSize:Lcom/unity3d/ads/core/domain/ValidateExtrasSize;

    iput-object p5, p0, Lcom/unity3d/ads/core/domain/AndroidShow;->accelerometerRepository:Lcom/unity3d/ads/core/data/repository/AccelerometerRepository;

    return-void
.end method

.method public static final synthetic access$getAccelerometerRepository$p(Lcom/unity3d/ads/core/domain/AndroidShow;)Lcom/unity3d/ads/core/data/repository/AccelerometerRepository;
    .locals 0

    iget-object p0, p0, Lcom/unity3d/ads/core/domain/AndroidShow;->accelerometerRepository:Lcom/unity3d/ads/core/data/repository/AccelerometerRepository;

    return-object p0
.end method

.method public static final synthetic access$getAdRepository$p(Lcom/unity3d/ads/core/domain/AndroidShow;)Lcom/unity3d/ads/core/data/repository/AdRepository;
    .locals 0

    iget-object p0, p0, Lcom/unity3d/ads/core/domain/AndroidShow;->adRepository:Lcom/unity3d/ads/core/data/repository/AdRepository;

    return-object p0
.end method

.method public static final synthetic access$getGameServerIdReader$p(Lcom/unity3d/ads/core/domain/AndroidShow;)Lcom/unity3d/ads/core/configuration/GameServerIdReader;
    .locals 0

    iget-object p0, p0, Lcom/unity3d/ads/core/domain/AndroidShow;->gameServerIdReader:Lcom/unity3d/ads/core/configuration/GameServerIdReader;

    return-object p0
.end method

.method public static final synthetic access$getSendDiagnosticEvent$p(Lcom/unity3d/ads/core/domain/AndroidShow;)Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;
    .locals 0

    iget-object p0, p0, Lcom/unity3d/ads/core/domain/AndroidShow;->sendDiagnosticEvent:Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;

    return-object p0
.end method

.method public static final synthetic access$getValidateExtrasSize$p(Lcom/unity3d/ads/core/domain/AndroidShow;)Lcom/unity3d/ads/core/domain/ValidateExtrasSize;
    .locals 0

    iget-object p0, p0, Lcom/unity3d/ads/core/domain/AndroidShow;->validateExtrasSize:Lcom/unity3d/ads/core/domain/ValidateExtrasSize;

    return-object p0
.end method

.method public static final synthetic access$prepare(Lcom/unity3d/ads/core/domain/AndroidShow;Lcom/unity3d/ads/adplayer/DeferredAdPlayer;Lcom/unity3d/ads/core/data/model/AdObject;LyF;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1, p2, p3}, Lcom/unity3d/ads/core/domain/AndroidShow;->prepare(Lcom/unity3d/ads/adplayer/DeferredAdPlayer;Lcom/unity3d/ads/core/data/model/AdObject;LyF;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private final prepare(Lcom/unity3d/ads/adplayer/DeferredAdPlayer;Lcom/unity3d/ads/core/data/model/AdObject;LyF;)Ljava/lang/Object;
    .locals 21
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/unity3d/ads/adplayer/DeferredAdPlayer;",
            "Lcom/unity3d/ads/core/data/model/AdObject;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v0, p3

    instance-of v3, v0, Lcom/unity3d/ads/core/domain/AndroidShow$prepare$1;

    if-eqz v3, :cond_0

    move-object v3, v0

    check-cast v3, Lcom/unity3d/ads/core/domain/AndroidShow$prepare$1;

    iget v4, v3, Lcom/unity3d/ads/core/domain/AndroidShow$prepare$1;->label:I

    const/high16 v5, -0x80000000

    and-int v6, v4, v5

    if-eqz v6, :cond_0

    sub-int/2addr v4, v5

    iput v4, v3, Lcom/unity3d/ads/core/domain/AndroidShow$prepare$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v3, Lcom/unity3d/ads/core/domain/AndroidShow$prepare$1;

    invoke-direct {v3, v1, v0}, Lcom/unity3d/ads/core/domain/AndroidShow$prepare$1;-><init>(Lcom/unity3d/ads/core/domain/AndroidShow;LyF;)V

    :goto_0
    iget-object v0, v3, Lcom/unity3d/ads/core/domain/AndroidShow$prepare$1;->result:Ljava/lang/Object;

    sget-object v4, LTG;->a:LTG;

    iget v5, v3, Lcom/unity3d/ads/core/domain/AndroidShow$prepare$1;->label:I

    const/4 v6, 0x3

    const/4 v7, 0x2

    const/4 v8, 0x1

    const/4 v9, 0x0

    if-eqz v5, :cond_4

    if-eq v5, v8, :cond_3

    if-eq v5, v7, :cond_2

    if-eq v5, v6, :cond_1

    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    iget-object v2, v3, Lcom/unity3d/ads/core/domain/AndroidShow$prepare$1;->L$0:Ljava/lang/Object;

    check-cast v2, Ljava/lang/Throwable;

    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_b

    :cond_2
    iget-object v2, v3, Lcom/unity3d/ads/core/domain/AndroidShow$prepare$1;->L$0:Ljava/lang/Object;

    check-cast v2, Ljava/lang/Throwable;

    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_6

    :cond_3
    iget-wide v10, v3, Lcom/unity3d/ads/core/domain/AndroidShow$prepare$1;->J$0:J

    iget v2, v3, Lcom/unity3d/ads/core/domain/AndroidShow$prepare$1;->I$0:I

    iget-object v5, v3, Lcom/unity3d/ads/core/domain/AndroidShow$prepare$1;->L$1:Ljava/lang/Object;

    check-cast v5, Lcom/unity3d/ads/core/data/model/AdObject;

    iget-object v8, v3, Lcom/unity3d/ads/core/domain/AndroidShow$prepare$1;->L$0:Ljava/lang/Object;

    check-cast v8, Lcom/unity3d/ads/adplayer/DeferredAdPlayer;

    :try_start_0
    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    move-object v12, v5

    move v5, v2

    move-object v2, v8

    goto :goto_1

    :catchall_0
    move-exception v0

    move-object v12, v5

    move v5, v2

    move-object v2, v8

    goto :goto_3

    :catch_0
    move-exception v0

    move-object v12, v5

    move v5, v2

    move-object v2, v8

    goto/16 :goto_8

    :cond_4
    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V

    const/4 v5, 0x0

    :try_start_1
    invoke-static {}, LP11;->a()J

    move-result-wide v10
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_6

    :try_start_2
    iput-object v2, v3, Lcom/unity3d/ads/core/domain/AndroidShow$prepare$1;->L$0:Ljava/lang/Object;
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    move-object/from16 v12, p2

    :try_start_3
    iput-object v12, v3, Lcom/unity3d/ads/core/domain/AndroidShow$prepare$1;->L$1:Ljava/lang/Object;

    iput v5, v3, Lcom/unity3d/ads/core/domain/AndroidShow$prepare$1;->I$0:I

    iput-wide v10, v3, Lcom/unity3d/ads/core/domain/AndroidShow$prepare$1;->J$0:J

    iput v8, v3, Lcom/unity3d/ads/core/domain/AndroidShow$prepare$1;->label:I

    invoke-virtual {v2, v3}, Lcom/unity3d/ads/adplayer/DeferredAdPlayer;->prepare(LyF;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v4, :cond_5

    goto/16 :goto_a

    :cond_5
    :goto_1
    sget-object v0, LTi2;->a:LTi2;
    :try_end_3
    .catch Ljava/util/concurrent/CancellationException; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :goto_2
    move-object v15, v12

    goto :goto_4

    :catchall_1
    move-exception v0

    goto :goto_3

    :catch_1
    move-exception v0

    goto/16 :goto_8

    :catchall_2
    move-exception v0

    move-object/from16 v12, p2

    :goto_3
    :try_start_4
    invoke-static {v0}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_5

    goto :goto_2

    :goto_4
    :try_start_5
    invoke-static {v10, v11}, LCb2;->b(J)J

    move-result-wide v10

    iget-object v8, v1, Lcom/unity3d/ads/core/domain/AndroidShow;->sendDiagnosticEvent:Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;

    instance-of v12, v0, LiI1;

    if-nez v12, :cond_6

    const-string v12, "native_deferred_webview_build_success_time"

    goto :goto_5

    :catchall_3
    move-exception v0

    goto :goto_9

    :cond_6
    const-string v12, "native_deferred_webview_build_failure_time"

    :goto_5
    sget-object v13, LdY;->d:LdY;

    invoke-static {v10, v11, v13}, LZX;->j(JLdY;)D

    move-result-wide v10

    move-object v13, v12

    new-instance v12, Ljava/lang/Double;

    invoke-direct {v12, v10, v11}, Ljava/lang/Double;-><init>(D)V

    const/16 v19, 0xec

    const/16 v20, 0x0

    move-object v11, v13

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    move-object v10, v8

    invoke-static/range {v10 .. v20}, Lcom/unity3d/ads/core/domain/SendDiagnosticEvent$DefaultImpls;->invoke$default(Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;Ljava/lang/String;Ljava/lang/Double;Ljava/util/Map;Ljava/util/Map;Lcom/unity3d/ads/core/data/model/AdObject;Ljava/lang/Integer;Lus;Lcom/unity3d/ads/MediationInfo;ILjava/lang/Object;)V

    instance-of v5, v0, LiI1;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    xor-int/lit8 v8, v5, 0x1

    :try_start_6
    invoke-static {v0}, LjI1;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    if-eqz v5, :cond_8

    invoke-virtual {v15}, Lcom/unity3d/ads/core/data/model/AdObject;->getState()LW31;

    move-result-object v5

    sget-object v6, Lcom/unity3d/ads/core/data/model/AdObjectState;->COMPLETED:Lcom/unity3d/ads/core/data/model/AdObjectState;

    check-cast v5, Lg02;

    invoke-virtual {v5, v6}, Lg02;->j(Ljava/lang/Object;)V

    iget-object v5, v1, Lcom/unity3d/ads/core/domain/AndroidShow;->adRepository:Lcom/unity3d/ads/core/data/repository/AdRepository;

    invoke-virtual {v15}, Lcom/unity3d/ads/core/data/model/AdObject;->getOpportunityId()Lus;

    move-result-object v6

    invoke-interface {v5, v6}, Lcom/unity3d/ads/core/data/repository/AdRepository;->removeAd(Lus;)V

    sget-object v5, Lr91;->a:Lr91;

    new-instance v6, Lcom/unity3d/ads/core/domain/AndroidShow$prepare$3;

    invoke-direct {v6, v2, v9}, Lcom/unity3d/ads/core/domain/AndroidShow$prepare$3;-><init>(Lcom/unity3d/ads/adplayer/DeferredAdPlayer;LyF;)V

    iput-object v0, v3, Lcom/unity3d/ads/core/domain/AndroidShow$prepare$1;->L$0:Ljava/lang/Object;

    iput-object v9, v3, Lcom/unity3d/ads/core/domain/AndroidShow$prepare$1;->L$1:Ljava/lang/Object;

    iput v7, v3, Lcom/unity3d/ads/core/domain/AndroidShow$prepare$1;->label:I

    invoke-static {v5, v6, v3}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v4, :cond_7

    goto :goto_a

    :cond_7
    move-object v2, v0

    :goto_6
    move-object v0, v2

    :cond_8
    return-object v0

    :catchall_4
    move-exception v0

    move v5, v8

    goto :goto_9

    :catchall_5
    move-exception v0

    :goto_7
    move-object v15, v12

    goto :goto_9

    :catch_2
    move-exception v0

    move-object/from16 v12, p2

    :goto_8
    :try_start_7
    throw v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_5

    :catchall_6
    move-exception v0

    move-object/from16 v12, p2

    goto :goto_7

    :goto_9
    if-nez v5, :cond_a

    invoke-virtual {v15}, Lcom/unity3d/ads/core/data/model/AdObject;->getState()LW31;

    move-result-object v5

    sget-object v7, Lcom/unity3d/ads/core/data/model/AdObjectState;->COMPLETED:Lcom/unity3d/ads/core/data/model/AdObjectState;

    check-cast v5, Lg02;

    invoke-virtual {v5, v7}, Lg02;->j(Ljava/lang/Object;)V

    iget-object v5, v1, Lcom/unity3d/ads/core/domain/AndroidShow;->adRepository:Lcom/unity3d/ads/core/data/repository/AdRepository;

    invoke-virtual {v15}, Lcom/unity3d/ads/core/data/model/AdObject;->getOpportunityId()Lus;

    move-result-object v7

    invoke-interface {v5, v7}, Lcom/unity3d/ads/core/data/repository/AdRepository;->removeAd(Lus;)V

    sget-object v5, Lr91;->a:Lr91;

    new-instance v7, Lcom/unity3d/ads/core/domain/AndroidShow$prepare$3;

    invoke-direct {v7, v2, v9}, Lcom/unity3d/ads/core/domain/AndroidShow$prepare$3;-><init>(Lcom/unity3d/ads/adplayer/DeferredAdPlayer;LyF;)V

    iput-object v0, v3, Lcom/unity3d/ads/core/domain/AndroidShow$prepare$1;->L$0:Ljava/lang/Object;

    iput-object v9, v3, Lcom/unity3d/ads/core/domain/AndroidShow$prepare$1;->L$1:Ljava/lang/Object;

    iput v6, v3, Lcom/unity3d/ads/core/domain/AndroidShow$prepare$1;->label:I

    invoke-static {v5, v7, v3}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v4, :cond_9

    :goto_a
    return-object v4

    :cond_9
    move-object v2, v0

    :goto_b
    move-object v0, v2

    :cond_a
    throw v0
.end method


# virtual methods
.method public invoke(Lcom/unity3d/ads/core/data/model/AdObject;Lcom/unity3d/ads/UnityAdsShowOptions;)Ly90;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/unity3d/ads/core/data/model/AdObject;",
            "Lcom/unity3d/ads/UnityAdsShowOptions;",
            ")",
            "Ly90;"
        }
    .end annotation

    const-string v0, "adObject"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lcom/unity3d/ads/core/domain/AndroidShow$invoke$1;

    const/4 v1, 0x0

    invoke-direct {v0, p1, p0, p2, v1}, Lcom/unity3d/ads/core/domain/AndroidShow$invoke$1;-><init>(Lcom/unity3d/ads/core/data/model/AdObject;Lcom/unity3d/ads/core/domain/AndroidShow;Lcom/unity3d/ads/UnityAdsShowOptions;LyF;)V

    new-instance p1, LfK;

    invoke-direct {p1, v0}, LfK;-><init>(Lkotlin/jvm/functions/Function2;)V

    return-object p1
.end method

.method public terminate(Lcom/unity3d/ads/core/data/model/AdObject;LyF;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/unity3d/ads/core/data/model/AdObject;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    invoke-virtual {p1}, Lcom/unity3d/ads/core/data/model/AdObject;->getAdPlayer()Lcom/unity3d/ads/adplayer/AdPlayer;

    move-result-object p1

    sget-object v0, LTi2;->a:LTi2;

    if-eqz p1, :cond_0

    invoke-interface {p1, p2}, Lcom/unity3d/ads/adplayer/AdPlayer;->destroy(LyF;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    return-object v0
.end method
