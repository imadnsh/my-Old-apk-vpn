.class public final Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/unity3d/ads/core/domain/RecoverAdPlayer;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0010\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0000\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\u000c\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u000c\u0010\u0012\u001a\u0008\u0012\u0004\u0012\u00020\u00110\u0010\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\'\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0011H\u0002\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJN\u0010\'\u001a\u00020&2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u001d2\u0008\u0010\u001f\u001a\u0004\u0018\u00010\u00172\u0008\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010\"\u001a\u00020\u00112\u0006\u0010$\u001a\u00020#2\u0008\u0010%\u001a\u0004\u0018\u00010#H\u0082@\u00a2\u0006\u0004\u0008\'\u0010(J,\u0010)\u001a\u00020\u001a2\u0008\u0010\u001f\u001a\u0004\u0018\u00010\u00172\u0008\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010\"\u001a\u00020\u0011H\u0082@\u00a2\u0006\u0004\u0008)\u0010*J1\u0010+\u001a\u00020&2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010$\u001a\u00020#2\u0008\u0010%\u001a\u0004\u0018\u00010#H\u0002\u00a2\u0006\u0004\u0008+\u0010,J\u0018\u0010-\u001a\u00020&2\u0006\u0010\u0016\u001a\u00020\u0015H\u0096B\u00a2\u0006\u0004\u0008-\u0010.R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010/R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u00100R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0007\u00101R\u0014\u0010\t\u001a\u00020\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\t\u00102R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000b\u00103R\u0014\u0010\r\u001a\u00020\u000c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\r\u00104R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000f\u00105R\u001a\u0010\u0012\u001a\u0008\u0012\u0004\u0012\u00020\u00110\u00108\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0012\u00106R\u0014\u00108\u001a\u0002078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00088\u00109\u00a8\u0006:"
    }
    d2 = {
        "Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer;",
        "Lcom/unity3d/ads/core/domain/RecoverAdPlayer;",
        "Lcom/unity3d/ads/core/domain/GetWebViewContainerUseCase;",
        "getWebViewContainerUseCase",
        "Lcom/unity3d/ads/core/domain/GetWebViewBridgeUseCase;",
        "getWebViewBridge",
        "Lcom/unity3d/ads/core/domain/GetAdPlayer;",
        "getAdPlayer",
        "Lcom/unity3d/ads/core/domain/HandleInvocationsFromAdViewer;",
        "getHandleInvocationsFromAdViewer",
        "Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;",
        "deviceInfoRepository",
        "Lcom/unity3d/ads/core/data/repository/SessionRepository;",
        "sessionRepository",
        "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;",
        "sendDiagnosticEvent",
        "Lkotlin/Function0;",
        "LSG;",
        "createAdPlayerScope",
        "<init>",
        "(Lcom/unity3d/ads/core/domain/GetWebViewContainerUseCase;Lcom/unity3d/ads/core/domain/GetWebViewBridgeUseCase;Lcom/unity3d/ads/core/domain/GetAdPlayer;Lcom/unity3d/ads/core/domain/HandleInvocationsFromAdViewer;Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;Lcom/unity3d/ads/core/data/repository/SessionRepository;Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;Lte0;)V",
        "Lcom/unity3d/ads/core/data/model/AdObject;",
        "adObject",
        "Lcom/unity3d/ads/adplayer/AdPlayer;",
        "deadPlayer",
        "deadScope",
        "LTi2;",
        "restore",
        "(Lcom/unity3d/ads/core/data/model/AdObject;Lcom/unity3d/ads/adplayer/AdPlayer;LSG;)V",
        "LLa2;",
        "startTime",
        "newPlayer",
        "Lcom/unity3d/ads/adplayer/WebViewContainer;",
        "newContainer",
        "adPlayerScope",
        "",
        "reason",
        "reasonDebug",
        "Lcom/unity3d/ads/core/domain/RecoverAdPlayer$Result;",
        "cleanUpAndFail",
        "(Lcom/unity3d/ads/core/data/model/AdObject;LLa2;Lcom/unity3d/ads/adplayer/AdPlayer;Lcom/unity3d/ads/adplayer/WebViewContainer;LSG;Ljava/lang/String;Ljava/lang/String;LyF;)Ljava/lang/Object;",
        "destroy",
        "(Lcom/unity3d/ads/adplayer/AdPlayer;Lcom/unity3d/ads/adplayer/WebViewContainer;LSG;LyF;)Ljava/lang/Object;",
        "failed",
        "(Lcom/unity3d/ads/core/data/model/AdObject;LLa2;Ljava/lang/String;Ljava/lang/String;)Lcom/unity3d/ads/core/domain/RecoverAdPlayer$Result;",
        "invoke",
        "(Lcom/unity3d/ads/core/data/model/AdObject;LyF;)Ljava/lang/Object;",
        "Lcom/unity3d/ads/core/domain/GetWebViewContainerUseCase;",
        "Lcom/unity3d/ads/core/domain/GetWebViewBridgeUseCase;",
        "Lcom/unity3d/ads/core/domain/GetAdPlayer;",
        "Lcom/unity3d/ads/core/domain/HandleInvocationsFromAdViewer;",
        "Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;",
        "Lcom/unity3d/ads/core/data/repository/SessionRepository;",
        "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;",
        "Lte0;",
        "Lkotlinx/coroutines/sync/Mutex;",
        "mutex",
        "Lkotlinx/coroutines/sync/Mutex;",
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


# instance fields
.field private final createAdPlayerScope:Lte0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lte0;"
        }
    .end annotation
.end field

.field private final deviceInfoRepository:Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;

.field private final getAdPlayer:Lcom/unity3d/ads/core/domain/GetAdPlayer;

.field private final getHandleInvocationsFromAdViewer:Lcom/unity3d/ads/core/domain/HandleInvocationsFromAdViewer;

.field private final getWebViewBridge:Lcom/unity3d/ads/core/domain/GetWebViewBridgeUseCase;

.field private final getWebViewContainerUseCase:Lcom/unity3d/ads/core/domain/GetWebViewContainerUseCase;

.field private final mutex:Lkotlinx/coroutines/sync/Mutex;

.field private final sendDiagnosticEvent:Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;

.field private final sessionRepository:Lcom/unity3d/ads/core/data/repository/SessionRepository;


# direct methods
.method public constructor <init>(Lcom/unity3d/ads/core/domain/GetWebViewContainerUseCase;Lcom/unity3d/ads/core/domain/GetWebViewBridgeUseCase;Lcom/unity3d/ads/core/domain/GetAdPlayer;Lcom/unity3d/ads/core/domain/HandleInvocationsFromAdViewer;Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;Lcom/unity3d/ads/core/data/repository/SessionRepository;Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;Lte0;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/unity3d/ads/core/domain/GetWebViewContainerUseCase;",
            "Lcom/unity3d/ads/core/domain/GetWebViewBridgeUseCase;",
            "Lcom/unity3d/ads/core/domain/GetAdPlayer;",
            "Lcom/unity3d/ads/core/domain/HandleInvocationsFromAdViewer;",
            "Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;",
            "Lcom/unity3d/ads/core/data/repository/SessionRepository;",
            "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;",
            "Lte0;",
            ")V"
        }
    .end annotation

    const-string v0, "getWebViewContainerUseCase"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "getWebViewBridge"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "getAdPlayer"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "getHandleInvocationsFromAdViewer"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "deviceInfoRepository"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "sessionRepository"

    invoke-static {p6, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "sendDiagnosticEvent"

    invoke-static {p7, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "createAdPlayerScope"

    invoke-static {p8, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer;->getWebViewContainerUseCase:Lcom/unity3d/ads/core/domain/GetWebViewContainerUseCase;

    iput-object p2, p0, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer;->getWebViewBridge:Lcom/unity3d/ads/core/domain/GetWebViewBridgeUseCase;

    iput-object p3, p0, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer;->getAdPlayer:Lcom/unity3d/ads/core/domain/GetAdPlayer;

    iput-object p4, p0, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer;->getHandleInvocationsFromAdViewer:Lcom/unity3d/ads/core/domain/HandleInvocationsFromAdViewer;

    iput-object p5, p0, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer;->deviceInfoRepository:Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;

    iput-object p6, p0, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer;->sessionRepository:Lcom/unity3d/ads/core/data/repository/SessionRepository;

    iput-object p7, p0, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer;->sendDiagnosticEvent:Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;

    iput-object p8, p0, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer;->createAdPlayerScope:Lte0;

    new-instance p1, Lj41;

    invoke-direct {p1}, Lj41;-><init>()V

    iput-object p1, p0, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer;->mutex:Lkotlinx/coroutines/sync/Mutex;

    return-void
.end method

.method public static final synthetic access$cleanUpAndFail(Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer;Lcom/unity3d/ads/core/data/model/AdObject;LLa2;Lcom/unity3d/ads/adplayer/AdPlayer;Lcom/unity3d/ads/adplayer/WebViewContainer;LSG;Ljava/lang/String;Ljava/lang/String;LyF;)Ljava/lang/Object;
    .locals 0

    invoke-direct/range {p0 .. p8}, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer;->cleanUpAndFail(Lcom/unity3d/ads/core/data/model/AdObject;LLa2;Lcom/unity3d/ads/adplayer/AdPlayer;Lcom/unity3d/ads/adplayer/WebViewContainer;LSG;Ljava/lang/String;Ljava/lang/String;LyF;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$destroy(Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer;Lcom/unity3d/ads/adplayer/AdPlayer;Lcom/unity3d/ads/adplayer/WebViewContainer;LSG;LyF;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1, p2, p3, p4}, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer;->destroy(Lcom/unity3d/ads/adplayer/AdPlayer;Lcom/unity3d/ads/adplayer/WebViewContainer;LSG;LyF;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$getGetAdPlayer$p(Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer;)Lcom/unity3d/ads/core/domain/GetAdPlayer;
    .locals 0

    iget-object p0, p0, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer;->getAdPlayer:Lcom/unity3d/ads/core/domain/GetAdPlayer;

    return-object p0
.end method

.method public static final synthetic access$getGetHandleInvocationsFromAdViewer$p(Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer;)Lcom/unity3d/ads/core/domain/HandleInvocationsFromAdViewer;
    .locals 0

    iget-object p0, p0, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer;->getHandleInvocationsFromAdViewer:Lcom/unity3d/ads/core/domain/HandleInvocationsFromAdViewer;

    return-object p0
.end method

.method public static final synthetic access$getGetWebViewBridge$p(Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer;)Lcom/unity3d/ads/core/domain/GetWebViewBridgeUseCase;
    .locals 0

    iget-object p0, p0, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer;->getWebViewBridge:Lcom/unity3d/ads/core/domain/GetWebViewBridgeUseCase;

    return-object p0
.end method

.method public static final synthetic access$getGetWebViewContainerUseCase$p(Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer;)Lcom/unity3d/ads/core/domain/GetWebViewContainerUseCase;
    .locals 0

    iget-object p0, p0, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer;->getWebViewContainerUseCase:Lcom/unity3d/ads/core/domain/GetWebViewContainerUseCase;

    return-object p0
.end method

.method private final cleanUpAndFail(Lcom/unity3d/ads/core/data/model/AdObject;LLa2;Lcom/unity3d/ads/adplayer/AdPlayer;Lcom/unity3d/ads/adplayer/WebViewContainer;LSG;Ljava/lang/String;Ljava/lang/String;LyF;)Ljava/lang/Object;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/unity3d/ads/core/data/model/AdObject;",
            "LLa2;",
            "Lcom/unity3d/ads/adplayer/AdPlayer;",
            "Lcom/unity3d/ads/adplayer/WebViewContainer;",
            "LSG;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    move-object/from16 v0, p8

    instance-of v2, v0, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$cleanUpAndFail$1;

    if-eqz v2, :cond_0

    move-object v2, v0

    check-cast v2, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$cleanUpAndFail$1;

    iget v3, v2, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$cleanUpAndFail$1;->label:I

    const/high16 v4, -0x80000000

    and-int v5, v3, v4

    if-eqz v5, :cond_0

    sub-int/2addr v3, v4

    iput v3, v2, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$cleanUpAndFail$1;->label:I

    :goto_0
    move-object v6, v2

    goto :goto_1

    :cond_0
    new-instance v2, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$cleanUpAndFail$1;

    invoke-direct {v2, p0, v0}, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$cleanUpAndFail$1;-><init>(Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer;LyF;)V

    goto :goto_0

    :goto_1
    iget-object v0, v6, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$cleanUpAndFail$1;->result:Ljava/lang/Object;

    sget-object v7, LTG;->a:LTG;

    iget v2, v6, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$cleanUpAndFail$1;->label:I

    const/4 v8, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v8, :cond_1

    iget-object v2, v6, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$cleanUpAndFail$1;->L$3:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    iget-object v3, v6, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$cleanUpAndFail$1;->L$2:Ljava/lang/Object;

    check-cast v3, Ljava/lang/String;

    iget-object v4, v6, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$cleanUpAndFail$1;->L$1:Ljava/lang/Object;

    check-cast v4, LLa2;

    iget-object v5, v6, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$cleanUpAndFail$1;->L$0:Ljava/lang/Object;

    check-cast v5, Lcom/unity3d/ads/core/data/model/AdObject;

    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V

    move-object v0, v4

    move-object v4, v3

    move-object v3, v0

    move-object v0, v5

    goto :goto_2

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V

    sget-object v9, Lr91;->a:Lr91;

    new-instance v0, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$cleanUpAndFail$2;

    const/4 v5, 0x0

    move-object v1, p0

    move-object v2, p3

    move-object v3, p4

    move-object v4, p5

    invoke-direct/range {v0 .. v5}, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$cleanUpAndFail$2;-><init>(Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer;Lcom/unity3d/ads/adplayer/AdPlayer;Lcom/unity3d/ads/adplayer/WebViewContainer;LSG;LyF;)V

    move-object v2, v0

    iput-object p1, v6, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$cleanUpAndFail$1;->L$0:Ljava/lang/Object;

    iput-object p2, v6, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$cleanUpAndFail$1;->L$1:Ljava/lang/Object;

    move-object/from16 v4, p6

    iput-object v4, v6, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$cleanUpAndFail$1;->L$2:Ljava/lang/Object;

    move-object/from16 v5, p7

    iput-object v5, v6, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$cleanUpAndFail$1;->L$3:Ljava/lang/Object;

    iput v8, v6, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$cleanUpAndFail$1;->label:I

    invoke-static {v9, v2, v6}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v7, :cond_3

    return-object v7

    :cond_3
    move-object v0, p1

    move-object v3, p2

    move-object v2, v5

    :goto_2
    invoke-direct {p0, v0, v3, v4, v2}, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer;->failed(Lcom/unity3d/ads/core/data/model/AdObject;LLa2;Ljava/lang/String;Ljava/lang/String;)Lcom/unity3d/ads/core/domain/RecoverAdPlayer$Result;

    move-result-object v0

    return-object v0
.end method

.method private final destroy(Lcom/unity3d/ads/adplayer/AdPlayer;Lcom/unity3d/ads/adplayer/WebViewContainer;LSG;LyF;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/unity3d/ads/adplayer/AdPlayer;",
            "Lcom/unity3d/ads/adplayer/WebViewContainer;",
            "LSG;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    sget-object v0, LTi2;->a:LTi2;

    if-eqz p1, :cond_0

    invoke-interface {p1, p4}, Lcom/unity3d/ads/adplayer/AdPlayer;->destroy(LyF;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    if-ne p1, p2, :cond_1

    return-object p1

    :cond_0
    if-eqz p2, :cond_2

    invoke-interface {p2, p4}, Lcom/unity3d/ads/adplayer/WebViewContainer;->destroy(LyF;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    if-ne p1, p2, :cond_1

    return-object p1

    :cond_1
    return-object v0

    :cond_2
    const/4 p1, 0x0

    invoke-static {p3, p1}, LZI;->k(LSG;Ljava/util/concurrent/CancellationException;)V

    return-object v0
.end method

.method private final failed(Lcom/unity3d/ads/core/data/model/AdObject;LLa2;Ljava/lang/String;Ljava/lang/String;)Lcom/unity3d/ads/core/domain/RecoverAdPlayer$Result;
    .locals 11

    iget-object v0, p0, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer;->sendDiagnosticEvent:Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;

    invoke-static {p2}, Lcom/unity3d/ads/core/extensions/TimeExtensionsKt;->elapsedMillis(LLa2;)D

    move-result-wide v1

    invoke-static {v1, v2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v2

    new-instance p2, LGV0;

    invoke-direct {p2}, LGV0;-><init>()V

    const-string v1, "reason"

    invoke-virtual {p2, v1, p3}, LGV0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    if-eqz p4, :cond_0

    const-string v1, "reason_debug"

    invoke-virtual {p2, v1, p4}, LGV0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    invoke-virtual {p2}, LGV0;->b()LGV0;

    move-result-object v3

    const/16 v9, 0xe8

    const/4 v10, 0x0

    const-string v1, "native_ad_player_recovery_failure_time"

    const/4 v4, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    move-object v5, p1

    invoke-static/range {v0 .. v10}, Lcom/unity3d/ads/core/domain/SendDiagnosticEvent$DefaultImpls;->invoke$default(Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;Ljava/lang/String;Ljava/lang/Double;Ljava/util/Map;Ljava/util/Map;Lcom/unity3d/ads/core/data/model/AdObject;Ljava/lang/Integer;Lus;Lcom/unity3d/ads/MediationInfo;ILjava/lang/Object;)V

    new-instance p1, Lcom/unity3d/ads/core/domain/RecoverAdPlayer$Result$Failed;

    invoke-direct {p1, p3}, Lcom/unity3d/ads/core/domain/RecoverAdPlayer$Result$Failed;-><init>(Ljava/lang/String;)V

    return-object p1
.end method

.method private final restore(Lcom/unity3d/ads/core/data/model/AdObject;Lcom/unity3d/ads/adplayer/AdPlayer;LSG;)V
    .locals 0

    invoke-virtual {p1, p2}, Lcom/unity3d/ads/core/data/model/AdObject;->setAdPlayer(Lcom/unity3d/ads/adplayer/AdPlayer;)V

    invoke-virtual {p1, p3}, Lcom/unity3d/ads/core/data/model/AdObject;->setAdScope(LSG;)V

    return-void
.end method


# virtual methods
.method public invoke(Lcom/unity3d/ads/core/data/model/AdObject;LyF;)Ljava/lang/Object;
    .locals 32
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/unity3d/ads/core/data/model/AdObject;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    move-object/from16 v1, p0

    move-object/from16 v0, p2

    instance-of v2, v0, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;

    if-eqz v2, :cond_0

    move-object v2, v0

    check-cast v2, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;

    iget v3, v2, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->label:I

    const/high16 v4, -0x80000000

    and-int v5, v3, v4

    if-eqz v5, :cond_0

    sub-int/2addr v3, v4

    iput v3, v2, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->label:I

    :goto_0
    move-object v9, v2

    goto :goto_1

    :cond_0
    new-instance v2, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;

    invoke-direct {v2, v1, v0}, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;-><init>(Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer;LyF;)V

    goto :goto_0

    :goto_1
    iget-object v0, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->result:Ljava/lang/Object;

    sget-object v10, LTG;->a:LTG;

    iget v2, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->label:I

    const/4 v8, 0x1

    const/4 v11, 0x0

    packed-switch v2, :pswitch_data_0

    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :pswitch_0
    iget v2, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->I$0:I

    iget-object v3, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->L$3:Ljava/lang/Object;

    check-cast v3, LSG;

    iget-object v4, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->L$2:Ljava/lang/Object;

    check-cast v4, Lcom/unity3d/ads/adplayer/AdPlayer;

    iget-object v5, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->L$1:Ljava/lang/Object;

    check-cast v5, Lkotlinx/coroutines/sync/Mutex;

    iget-object v6, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->L$0:Ljava/lang/Object;

    check-cast v6, Lcom/unity3d/ads/core/data/model/AdObject;

    :try_start_0
    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    move-object v7, v1

    goto/16 :goto_1c

    :catchall_0
    move-exception v0

    goto/16 :goto_27

    :pswitch_1
    iget v2, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->I$0:I

    iget-object v3, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->L$4:Ljava/lang/Object;

    check-cast v3, Ljava/util/concurrent/CancellationException;

    iget-object v4, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->L$3:Ljava/lang/Object;

    check-cast v4, LSG;

    iget-object v5, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->L$2:Ljava/lang/Object;

    check-cast v5, Lcom/unity3d/ads/adplayer/AdPlayer;

    iget-object v6, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->L$1:Ljava/lang/Object;

    check-cast v6, Lkotlinx/coroutines/sync/Mutex;

    iget-object v7, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->L$0:Ljava/lang/Object;

    check-cast v7, Lcom/unity3d/ads/core/data/model/AdObject;

    :try_start_1
    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    move-object v13, v4

    move-object v4, v5

    move-object v5, v6

    move-object v6, v7

    goto/16 :goto_22

    :catchall_1
    move-exception v0

    move-object v3, v4

    move-object v4, v5

    move-object v5, v6

    move-object v6, v7

    goto/16 :goto_27

    :pswitch_2
    iget v2, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->I$0:I

    iget-object v3, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->L$3:Ljava/lang/Object;

    check-cast v3, LSG;

    iget-object v4, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->L$2:Ljava/lang/Object;

    check-cast v4, Lcom/unity3d/ads/adplayer/AdPlayer;

    iget-object v5, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->L$1:Ljava/lang/Object;

    check-cast v5, Lkotlinx/coroutines/sync/Mutex;

    iget-object v6, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->L$0:Ljava/lang/Object;

    check-cast v6, Lcom/unity3d/ads/core/data/model/AdObject;

    :try_start_2
    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto/16 :goto_25

    :pswitch_3
    iget v8, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->I$0:I

    iget-wide v2, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->J$0:J

    iget-object v4, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->L$6:Ljava/lang/Object;

    check-cast v4, LYE1;

    iget-object v5, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->L$5:Ljava/lang/Object;

    check-cast v5, LYE1;

    iget-object v6, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->L$4:Ljava/lang/Object;

    check-cast v6, LSG;

    iget-object v7, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->L$3:Ljava/lang/Object;

    check-cast v7, LSG;

    iget-object v12, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->L$2:Ljava/lang/Object;

    check-cast v12, Lcom/unity3d/ads/adplayer/AdPlayer;

    iget-object v13, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->L$1:Ljava/lang/Object;

    check-cast v13, Lkotlinx/coroutines/sync/Mutex;

    iget-object v14, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->L$0:Ljava/lang/Object;

    check-cast v14, Lcom/unity3d/ads/core/data/model/AdObject;

    :try_start_3
    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_3
    .catch Lkotlinx/coroutines/TimeoutCancellationException; {:try_start_3 .. :try_end_3} :catch_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    move-object/from16 v27, v13

    move-object v13, v7

    move-object v7, v1

    goto/16 :goto_8

    :catchall_2
    move-exception v0

    move-object v11, v7

    move-object v7, v1

    move-object v1, v14

    move-object v14, v13

    move-object v13, v11

    move v11, v8

    goto/16 :goto_1b

    :catch_0
    move-exception v0

    move-object v2, v4

    move-object v3, v5

    move-object v4, v6

    move-object v15, v14

    move-object v6, v0

    move-object v14, v13

    move-object v13, v7

    :goto_2
    move-object v7, v1

    goto/16 :goto_21

    :catch_1
    move v11, v8

    move-object v1, v14

    move-object v14, v13

    move-object v13, v7

    goto/16 :goto_23

    :pswitch_4
    iget v2, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->I$0:I

    iget-wide v3, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->J$0:J

    iget-object v5, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->L$6:Ljava/lang/Object;

    check-cast v5, LYE1;

    iget-object v6, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->L$5:Ljava/lang/Object;

    check-cast v6, LYE1;

    iget-object v7, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->L$4:Ljava/lang/Object;

    check-cast v7, LSG;

    iget-object v12, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->L$3:Ljava/lang/Object;

    check-cast v12, LSG;

    iget-object v13, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->L$2:Ljava/lang/Object;

    check-cast v13, Lcom/unity3d/ads/adplayer/AdPlayer;

    iget-object v14, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->L$1:Ljava/lang/Object;

    check-cast v14, Lkotlinx/coroutines/sync/Mutex;

    iget-object v15, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->L$0:Ljava/lang/Object;

    check-cast v15, Lcom/unity3d/ads/core/data/model/AdObject;

    :try_start_4
    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_4
    .catch Lkotlinx/coroutines/TimeoutCancellationException; {:try_start_4 .. :try_end_4} :catch_3
    .catch Ljava/util/concurrent/CancellationException; {:try_start_4 .. :try_end_4} :catch_2
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    move v1, v2

    move-object v2, v13

    move-object v13, v12

    move-object v12, v6

    move-object v6, v7

    move-wide/from16 v30, v3

    move-object v3, v14

    move-object v4, v15

    move-wide/from16 v14, v30

    :goto_3
    move-object v11, v5

    goto/16 :goto_6

    :catchall_3
    move-exception v0

    move-object v11, v13

    move-object v13, v12

    move-object v12, v11

    move v11, v2

    move-wide v2, v3

    move-object v4, v5

    move-object v5, v6

    move-object v6, v7

    move-object v7, v1

    move-object v1, v15

    goto/16 :goto_1b

    :catch_2
    move-exception v0

    move-object v3, v13

    move-object v13, v12

    move-object v12, v3

    move v8, v2

    move-object v2, v5

    move-object v3, v6

    move-object v4, v7

    move-object v6, v0

    goto :goto_2

    :catch_3
    move-object v1, v13

    move-object v13, v12

    move-object v12, v1

    move v11, v2

    move-wide v2, v3

    move-object v4, v5

    move-object v5, v6

    move-object v6, v7

    move-object v1, v15

    goto/16 :goto_23

    :pswitch_5
    iget-object v2, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->L$1:Ljava/lang/Object;

    check-cast v2, Lkotlinx/coroutines/sync/Mutex;

    iget-object v3, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->L$0:Ljava/lang/Object;

    check-cast v3, Lcom/unity3d/ads/core/data/model/AdObject;

    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V

    move-object v12, v2

    move-object v2, v3

    goto :goto_4

    :pswitch_6
    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V

    iget-object v0, v1, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer;->mutex:Lkotlinx/coroutines/sync/Mutex;

    move-object/from16 v2, p1

    iput-object v2, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->L$0:Ljava/lang/Object;

    iput-object v0, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->L$1:Ljava/lang/Object;

    iput v8, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->label:I

    check-cast v0, Lj41;

    invoke-virtual {v0, v9}, Lj41;->e(LyF;)Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v10, :cond_1

    goto/16 :goto_24

    :cond_1
    move-object v12, v0

    :goto_4
    :try_start_5
    invoke-virtual {v2}, Lcom/unity3d/ads/core/data/model/AdObject;->getAdPlayer()Lcom/unity3d/ads/adplayer/AdPlayer;

    move-result-object v13
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1b

    if-nez v13, :cond_2

    :try_start_6
    sget-object v0, Lcom/unity3d/ads/core/domain/RecoverAdPlayer$Result$NotRecoverable;->INSTANCE:Lcom/unity3d/ads/core/domain/RecoverAdPlayer$Result$NotRecoverable;
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    check-cast v12, Lj41;

    invoke-virtual {v12, v11}, Lj41;->g(Ljava/lang/Object;)V

    return-object v0

    :catchall_4
    move-exception v0

    goto/16 :goto_29

    :cond_2
    :try_start_7
    invoke-interface {v13}, Lcom/unity3d/ads/adplayer/AdPlayer;->getScope()LSG;

    move-result-object v0

    invoke-static {v0}, LZI;->F(LSG;)Z

    move-result v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1b

    if-eqz v0, :cond_3

    :try_start_8
    sget-object v0, Lcom/unity3d/ads/core/domain/RecoverAdPlayer$Result$NotNeeded;->INSTANCE:Lcom/unity3d/ads/core/domain/RecoverAdPlayer$Result$NotNeeded;
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    check-cast v12, Lj41;

    invoke-virtual {v12, v11}, Lj41;->g(Ljava/lang/Object;)V

    return-object v0

    :cond_3
    :try_start_9
    iget-object v0, v1, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer;->sessionRepository:Lcom/unity3d/ads/core/data/repository/SessionRepository;

    invoke-interface {v0}, Lcom/unity3d/ads/core/data/repository/SessionRepository;->getNativeConfiguration()Lg51;

    move-result-object v0

    invoke-virtual {v0}, Lg51;->z()Ld51;

    move-result-object v0

    invoke-virtual {v0}, Ld51;->y()Z

    move-result v0

    invoke-static {v13}, Lcom/unity3d/ads/core/domain/RecoverAdPlayerKt;->isRenderProcessGone(Lcom/unity3d/ads/adplayer/AdPlayer;)Z

    move-result v3

    if-eqz v0, :cond_4

    if-eqz v3, :cond_4

    instance-of v0, v13, Lcom/unity3d/ads/adplayer/EmbeddableAdPlayer;

    if-eqz v0, :cond_5

    :cond_4
    move-object v3, v12

    goto/16 :goto_28

    :cond_5
    invoke-static {}, LP11;->a()J

    move-result-wide v14

    invoke-virtual {v2}, Lcom/unity3d/ads/core/data/model/AdObject;->getAdViewerLoadData$unity_ads_defaultRelease()Lcom/unity3d/ads/core/data/model/AdViewerLoadData;

    move-result-object v6
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_1b

    if-nez v6, :cond_6

    :try_start_a
    new-instance v0, LCb2;

    invoke-direct {v0, v14, v15}, LCb2;-><init>(J)V

    const-string v3, "no_load_data"

    invoke-direct {v1, v2, v0, v3, v11}, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer;->failed(Lcom/unity3d/ads/core/data/model/AdObject;LLa2;Ljava/lang/String;Ljava/lang/String;)Lcom/unity3d/ads/core/domain/RecoverAdPlayer$Result;

    move-result-object v0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_4

    check-cast v12, Lj41;

    invoke-virtual {v12, v11}, Lj41;->g(Ljava/lang/Object;)V

    return-object v0

    :cond_6
    :try_start_b
    invoke-virtual {v2, v8}, Lcom/unity3d/ads/core/data/model/AdObject;->setRecovered$unity_ads_defaultRelease(Z)V

    invoke-virtual {v2}, Lcom/unity3d/ads/core/data/model/AdObject;->getAdScope()LSG;

    move-result-object v3

    iget-object v0, v1, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer;->createAdPlayerScope:Lte0;

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v0

    move-object v4, v0

    check-cast v4, LSG;

    move-object v5, v2

    move-object v2, v4

    new-instance v4, LYE1;

    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    move-object v7, v5

    new-instance v5, LYE1;

    invoke-direct {v5}, Ljava/lang/Object;-><init>()V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_1b

    :try_start_c
    iget-object v0, v1, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer;->sessionRepository:Lcom/unity3d/ads/core/data/repository/SessionRepository;
    :try_end_c
    .catch Lkotlinx/coroutines/TimeoutCancellationException; {:try_start_c .. :try_end_c} :catch_1a
    .catch Ljava/util/concurrent/CancellationException; {:try_start_c .. :try_end_c} :catch_18
    .catchall {:try_start_c .. :try_end_c} :catchall_10

    :try_start_d
    invoke-interface {v0}, Lcom/unity3d/ads/core/data/repository/SessionRepository;->getNativeConfiguration()Lg51;

    move-result-object v0

    invoke-virtual {v0}, Lg51;->n()LW41;

    move-result-object v0

    invoke-virtual {v0}, LW41;->k()I

    move-result v0
    :try_end_d
    .catch Lkotlinx/coroutines/TimeoutCancellationException; {:try_start_d .. :try_end_d} :catch_19
    .catch Ljava/util/concurrent/CancellationException; {:try_start_d .. :try_end_d} :catch_18
    .catchall {:try_start_d .. :try_end_d} :catchall_10

    move-object/from16 p1, v12

    int-to-long v11, v0

    :try_start_e
    new-instance v0, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$2$loadEvent$1;
    :try_end_e
    .catch Lkotlinx/coroutines/TimeoutCancellationException; {:try_start_e .. :try_end_e} :catch_17
    .catch Ljava/util/concurrent/CancellationException; {:try_start_e .. :try_end_e} :catch_16
    .catchall {:try_start_e .. :try_end_e} :catchall_f

    move-object v1, v7

    const/4 v7, 0x0

    move-object v8, v3

    move-object/from16 v3, p0

    :try_start_f
    invoke-direct/range {v0 .. v7}, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$2$loadEvent$1;-><init>(Lcom/unity3d/ads/core/data/model/AdObject;LSG;Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer;LYE1;LYE1;Lcom/unity3d/ads/core/data/model/AdViewerLoadData;LyF;)V
    :try_end_f
    .catch Lkotlinx/coroutines/TimeoutCancellationException; {:try_start_f .. :try_end_f} :catch_15
    .catch Ljava/util/concurrent/CancellationException; {:try_start_f .. :try_end_f} :catch_14
    .catchall {:try_start_f .. :try_end_f} :catchall_e

    :try_start_10
    iput-object v1, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->L$0:Ljava/lang/Object;
    :try_end_10
    .catch Lkotlinx/coroutines/TimeoutCancellationException; {:try_start_10 .. :try_end_10} :catch_13
    .catch Ljava/util/concurrent/CancellationException; {:try_start_10 .. :try_end_10} :catch_12
    .catchall {:try_start_10 .. :try_end_10} :catchall_d

    move-object/from16 v3, p1

    :try_start_11
    iput-object v3, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->L$1:Ljava/lang/Object;

    iput-object v13, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->L$2:Ljava/lang/Object;

    iput-object v8, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->L$3:Ljava/lang/Object;

    iput-object v2, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->L$4:Ljava/lang/Object;

    iput-object v4, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->L$5:Ljava/lang/Object;

    iput-object v5, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->L$6:Ljava/lang/Object;

    iput-wide v14, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->J$0:J
    :try_end_11
    .catch Lkotlinx/coroutines/TimeoutCancellationException; {:try_start_11 .. :try_end_11} :catch_11
    .catch Ljava/util/concurrent/CancellationException; {:try_start_11 .. :try_end_11} :catch_10
    .catchall {:try_start_11 .. :try_end_11} :catchall_c

    const/4 v6, 0x0

    :try_start_12
    iput v6, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->I$0:I

    const/4 v7, 0x2

    iput v7, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->label:I

    invoke-static {v11, v12, v0, v9}, LC90;->l0(JLkotlin/jvm/functions/Function2;LAF;)Ljava/lang/Object;

    move-result-object v0
    :try_end_12
    .catch Lkotlinx/coroutines/TimeoutCancellationException; {:try_start_12 .. :try_end_12} :catch_f
    .catch Ljava/util/concurrent/CancellationException; {:try_start_12 .. :try_end_12} :catch_e
    .catchall {:try_start_12 .. :try_end_12} :catchall_b

    if-ne v0, v10, :cond_7

    :goto_5
    move-object/from16 v1, p0

    goto/16 :goto_24

    :cond_7
    move-object v12, v4

    move-object v4, v1

    move v1, v6

    move-object v6, v2

    move-object v2, v13

    move-object v13, v8

    goto/16 :goto_3

    :goto_6
    :try_start_13
    check-cast v0, Lcom/unity3d/ads/adplayer/model/LoadEvent;

    instance-of v5, v0, Lcom/unity3d/ads/adplayer/model/LoadEvent$Error;

    if-eqz v5, :cond_a

    new-instance v5, LCb2;

    invoke-direct {v5, v14, v15}, LCb2;-><init>(J)V

    iget-object v7, v11, LYE1;->a:Ljava/lang/Object;

    check-cast v7, Lcom/unity3d/ads/adplayer/AdPlayer;

    iget-object v8, v12, LYE1;->a:Ljava/lang/Object;

    check-cast v8, Lcom/unity3d/ads/adplayer/WebViewContainer;

    move-object/from16 v16, v7

    const-string v7, "ad_viewer_error"

    check-cast v0, Lcom/unity3d/ads/adplayer/model/LoadEvent$Error;

    invoke-virtual {v0}, Lcom/unity3d/ads/adplayer/model/LoadEvent$Error;->getMessage()Ljava/lang/String;

    move-result-object v0

    iput-object v4, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->L$0:Ljava/lang/Object;

    iput-object v3, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->L$1:Ljava/lang/Object;

    iput-object v2, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->L$2:Ljava/lang/Object;

    iput-object v13, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->L$3:Ljava/lang/Object;

    iput-object v6, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->L$4:Ljava/lang/Object;

    iput-object v12, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->L$5:Ljava/lang/Object;

    iput-object v11, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->L$6:Ljava/lang/Object;

    iput-wide v14, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->J$0:J

    iput v1, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->I$0:I

    move-object/from16 p1, v0

    const/4 v0, 0x3

    iput v0, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->label:I
    :try_end_13
    .catch Lkotlinx/coroutines/TimeoutCancellationException; {:try_start_13 .. :try_end_13} :catch_8
    .catch Ljava/util/concurrent/CancellationException; {:try_start_13 .. :try_end_13} :catch_7
    .catchall {:try_start_13 .. :try_end_13} :catchall_7

    move/from16 v29, v1

    move-object/from16 v28, v2

    move-object/from16 v27, v3

    move-object v2, v4

    move-object v3, v5

    move-object v5, v8

    move-object/from16 v4, v16

    move-object/from16 v1, p0

    move-object/from16 v8, p1

    :try_start_14
    invoke-direct/range {v1 .. v9}, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer;->cleanUpAndFail(Lcom/unity3d/ads/core/data/model/AdObject;LLa2;Lcom/unity3d/ads/adplayer/AdPlayer;Lcom/unity3d/ads/adplayer/WebViewContainer;LSG;Ljava/lang/String;Ljava/lang/String;LyF;)Ljava/lang/Object;

    move-result-object v0
    :try_end_14
    .catch Lkotlinx/coroutines/TimeoutCancellationException; {:try_start_14 .. :try_end_14} :catch_5
    .catch Ljava/util/concurrent/CancellationException; {:try_start_14 .. :try_end_14} :catch_4
    .catchall {:try_start_14 .. :try_end_14} :catchall_6

    move-object v7, v1

    if-ne v0, v10, :cond_8

    :goto_7
    move-object v1, v7

    goto/16 :goto_24

    :cond_8
    move-object v14, v2

    move-object/from16 v12, v28

    move/from16 v8, v29

    :goto_8
    if-nez v8, :cond_9

    :try_start_15
    invoke-direct {v7, v14, v12, v13}, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer;->restore(Lcom/unity3d/ads/core/data/model/AdObject;Lcom/unity3d/ads/adplayer/AdPlayer;LSG;)V
    :try_end_15
    .catchall {:try_start_15 .. :try_end_15} :catchall_5

    goto :goto_9

    :catchall_5
    move-exception v0

    move-object v1, v7

    move-object/from16 v12, v27

    goto/16 :goto_29

    :cond_9
    :goto_9
    move-object/from16 v1, v27

    check-cast v1, Lj41;

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, Lj41;->g(Ljava/lang/Object;)V

    return-object v0

    :catchall_6
    move-exception v0

    move-object v7, v1

    :goto_a
    move-object v1, v2

    move-object v4, v11

    move-object v5, v12

    move-wide v2, v14

    move-object/from16 v14, v27

    move-object/from16 v12, v28

    move/from16 v11, v29

    goto/16 :goto_1b

    :catch_4
    move-exception v0

    move-object v7, v1

    :goto_b
    move-object v15, v2

    move-object v4, v6

    move-object v2, v11

    move-object v3, v12

    move-object/from16 v14, v27

    move-object/from16 v12, v28

    move/from16 v8, v29

    :goto_c
    move-object v6, v0

    goto/16 :goto_21

    :catch_5
    move-object v7, v1

    :catch_6
    :goto_d
    move-object v1, v2

    move-object v4, v11

    move-object v5, v12

    move-wide v2, v14

    move-object/from16 v14, v27

    move-object/from16 v12, v28

    move/from16 v11, v29

    goto/16 :goto_23

    :catchall_7
    move-exception v0

    move-object/from16 v7, p0

    move/from16 v29, v1

    move-object/from16 v28, v2

    move-object/from16 v27, v3

    move-object v2, v4

    goto :goto_a

    :catch_7
    move-exception v0

    move-object/from16 v7, p0

    move/from16 v29, v1

    move-object/from16 v28, v2

    move-object/from16 v27, v3

    move-object v2, v4

    goto :goto_b

    :catch_8
    move-object/from16 v7, p0

    move/from16 v29, v1

    move-object/from16 v28, v2

    move-object/from16 v27, v3

    move-object v2, v4

    goto :goto_d

    :cond_a
    move-object/from16 v7, p0

    move/from16 v29, v1

    move-object/from16 v28, v2

    move-object/from16 v27, v3

    move-object v2, v4

    :try_start_16
    iget-object v0, v11, LYE1;->a:Ljava/lang/Object;

    if-eqz v0, :cond_b

    check-cast v0, Lcom/unity3d/ads/adplayer/AdPlayer;

    iget-object v1, v7, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer;->deviceInfoRepository:Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;

    invoke-interface {v1}, Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;->getAllowedPii()LW31;

    move-result-object v1

    new-instance v3, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$2$1;

    const/4 v4, 0x0

    invoke-direct {v3, v0, v4}, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$2$1;-><init>(Lcom/unity3d/ads/adplayer/AdPlayer;LyF;)V

    new-instance v4, LW90;

    const/4 v5, 0x2

    invoke-direct {v4, v1, v3, v5}, LW90;-><init>(Ly90;Lkotlin/jvm/functions/Function2;I)V

    invoke-interface {v0}, Lcom/unity3d/ads/adplayer/AdPlayer;->getScope()LSG;

    move-result-object v0

    invoke-static {v4, v0}, LC90;->R(Ly90;LSG;)LzZ1;

    iget-object v0, v7, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer;->sendDiagnosticEvent:Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;

    const-string v17, "native_ad_player_recovery_success_time"

    new-instance v1, LCb2;

    invoke-direct {v1, v14, v15}, LCb2;-><init>(J)V

    invoke-static {v1}, Lcom/unity3d/ads/core/extensions/TimeExtensionsKt;->elapsedMillis(LLa2;)D

    move-result-wide v3

    new-instance v1, Ljava/lang/Double;

    invoke-direct {v1, v3, v4}, Ljava/lang/Double;-><init>(D)V
    :try_end_16
    .catch Lkotlinx/coroutines/TimeoutCancellationException; {:try_start_16 .. :try_end_16} :catch_6
    .catch Ljava/util/concurrent/CancellationException; {:try_start_16 .. :try_end_16} :catch_d
    .catchall {:try_start_16 .. :try_end_16} :catchall_a

    const/16 v25, 0xec

    const/16 v26, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    move-object/from16 v16, v0

    move-object/from16 v18, v1

    move-object/from16 v21, v2

    :try_start_17
    invoke-static/range {v16 .. v26}, Lcom/unity3d/ads/core/domain/SendDiagnosticEvent$DefaultImpls;->invoke$default(Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;Ljava/lang/String;Ljava/lang/Double;Ljava/util/Map;Ljava/util/Map;Lcom/unity3d/ads/core/data/model/AdObject;Ljava/lang/Integer;Lus;Lcom/unity3d/ads/MediationInfo;ILjava/lang/Object;)V
    :try_end_17
    .catch Lkotlinx/coroutines/TimeoutCancellationException; {:try_start_17 .. :try_end_17} :catch_c
    .catch Ljava/util/concurrent/CancellationException; {:try_start_17 .. :try_end_17} :catch_b
    .catchall {:try_start_17 .. :try_end_17} :catchall_9

    :try_start_18
    sget-object v0, Lcom/unity3d/ads/core/domain/RecoverAdPlayer$Result$Recovered;->INSTANCE:Lcom/unity3d/ads/core/domain/RecoverAdPlayer$Result$Recovered;
    :try_end_18
    .catch Lkotlinx/coroutines/TimeoutCancellationException; {:try_start_18 .. :try_end_18} :catch_a
    .catch Ljava/util/concurrent/CancellationException; {:try_start_18 .. :try_end_18} :catch_9
    .catchall {:try_start_18 .. :try_end_18} :catchall_8

    move-object/from16 v3, v27

    check-cast v3, Lj41;

    const/4 v2, 0x0

    invoke-virtual {v3, v2}, Lj41;->g(Ljava/lang/Object;)V

    return-object v0

    :catchall_8
    move-exception v0

    move-object v1, v2

    move-object v4, v11

    move-object v5, v12

    move-wide v2, v14

    move-object/from16 v14, v27

    move-object/from16 v12, v28

    const/4 v11, 0x1

    goto/16 :goto_1b

    :catch_9
    move-exception v0

    move-object v15, v2

    move-object v4, v6

    move-object v2, v11

    move-object v3, v12

    move-object/from16 v14, v27

    move-object/from16 v12, v28

    const/4 v8, 0x1

    goto/16 :goto_c

    :catch_a
    move-object v1, v2

    move-object v4, v11

    move-object v5, v12

    move-wide v2, v14

    move-object/from16 v14, v27

    move-object/from16 v12, v28

    const/4 v11, 0x1

    goto/16 :goto_23

    :catchall_9
    move-exception v0

    move-object/from16 v2, v21

    goto/16 :goto_a

    :catch_b
    move-exception v0

    move-object/from16 v2, v21

    goto/16 :goto_b

    :catch_c
    move-object/from16 v2, v21

    goto/16 :goto_d

    :catchall_a
    move-exception v0

    goto/16 :goto_a

    :catch_d
    move-exception v0

    goto/16 :goto_b

    :cond_b
    :try_start_19
    const-string v0, "Required value was null."

    new-instance v1, Ljava/lang/IllegalArgumentException;

    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1
    :try_end_19
    .catch Lkotlinx/coroutines/TimeoutCancellationException; {:try_start_19 .. :try_end_19} :catch_6
    .catch Ljava/util/concurrent/CancellationException; {:try_start_19 .. :try_end_19} :catch_d
    .catchall {:try_start_19 .. :try_end_19} :catchall_a

    :catchall_b
    move-exception v0

    :goto_e
    move-object/from16 v7, p0

    :goto_f
    move-object v11, v5

    move-object v5, v4

    move-object v4, v11

    move v11, v6

    move-object v12, v13

    move-object v6, v2

    move-object v13, v8

    move-wide/from16 v30, v14

    move-object v14, v3

    move-wide/from16 v2, v30

    goto/16 :goto_1b

    :catch_e
    move-exception v0

    :goto_10
    move-object/from16 v7, p0

    :goto_11
    move-object v15, v1

    move-object v14, v3

    move-object v3, v4

    move-object v12, v13

    move-object v4, v2

    move-object v2, v5

    move-object v13, v8

    move v8, v6

    goto/16 :goto_c

    :catch_f
    :goto_12
    move-object/from16 v7, p0

    :goto_13
    move-object v11, v5

    move-object v5, v4

    move-object v4, v11

    move v11, v6

    move-object v12, v13

    move-object v6, v2

    move-object v13, v8

    move-wide/from16 v30, v14

    move-object v14, v3

    move-wide/from16 v2, v30

    goto/16 :goto_23

    :catchall_c
    move-exception v0

    const/4 v6, 0x0

    goto :goto_e

    :catch_10
    move-exception v0

    const/4 v6, 0x0

    goto :goto_10

    :catch_11
    const/4 v6, 0x0

    goto :goto_12

    :catchall_d
    move-exception v0

    const/4 v6, 0x0

    move-object/from16 v7, p0

    :goto_14
    move-object/from16 v3, p1

    goto :goto_f

    :catch_12
    move-exception v0

    const/4 v6, 0x0

    move-object/from16 v7, p0

    :goto_15
    move-object/from16 v3, p1

    goto :goto_11

    :catch_13
    const/4 v6, 0x0

    move-object/from16 v7, p0

    :goto_16
    move-object/from16 v3, p1

    goto :goto_13

    :catchall_e
    move-exception v0

    move-object v7, v3

    :goto_17
    const/4 v6, 0x0

    goto :goto_14

    :catch_14
    move-exception v0

    move-object v7, v3

    :goto_18
    const/4 v6, 0x0

    goto :goto_15

    :catch_15
    move-object v7, v3

    :goto_19
    const/4 v6, 0x0

    goto :goto_16

    :catchall_f
    move-exception v0

    move-object v6, v7

    move-object v7, v1

    move-object v1, v6

    move-object v8, v3

    goto :goto_17

    :catch_16
    move-exception v0

    move-object v6, v7

    move-object v7, v1

    move-object v1, v6

    move-object v8, v3

    goto :goto_18

    :catch_17
    move-object v6, v7

    move-object v7, v1

    move-object v1, v6

    move-object v8, v3

    goto :goto_19

    :catchall_10
    move-exception v0

    move-object v6, v7

    move-object v7, v1

    move-object v1, v6

    move-object v8, v3

    move-object v3, v12

    const/4 v6, 0x0

    goto :goto_f

    :catch_18
    move-exception v0

    move-object v6, v7

    move-object v7, v1

    move-object v1, v6

    move-object v8, v3

    move-object v3, v12

    const/4 v6, 0x0

    goto :goto_11

    :catch_19
    move-object v6, v7

    move-object v7, v1

    move-object v1, v6

    move-object v8, v3

    :goto_1a
    move-object v3, v12

    const/4 v6, 0x0

    goto :goto_13

    :goto_1b
    :try_start_1a
    new-instance v8, LCb2;

    invoke-direct {v8, v2, v3}, LCb2;-><init>(J)V
    :try_end_1a
    .catchall {:try_start_1a .. :try_end_1a} :catchall_15

    :try_start_1b
    iget-object v2, v4, LYE1;->a:Ljava/lang/Object;

    move-object v4, v2

    check-cast v4, Lcom/unity3d/ads/adplayer/AdPlayer;

    iget-object v2, v5, LYE1;->a:Ljava/lang/Object;

    move-object v5, v2

    check-cast v5, Lcom/unity3d/ads/adplayer/WebViewContainer;
    :try_end_1b
    .catchall {:try_start_1b .. :try_end_1b} :catchall_14

    :try_start_1c
    const-string v7, "exception"

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    iput-object v1, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->L$0:Ljava/lang/Object;

    iput-object v14, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->L$1:Ljava/lang/Object;

    iput-object v12, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->L$2:Ljava/lang/Object;

    iput-object v13, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->L$3:Ljava/lang/Object;

    const/4 v2, 0x0

    iput-object v2, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->L$4:Ljava/lang/Object;

    iput-object v2, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->L$5:Ljava/lang/Object;

    iput-object v2, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->L$6:Ljava/lang/Object;

    iput v11, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->I$0:I

    const/4 v2, 0x6

    iput v2, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->label:I
    :try_end_1c
    .catchall {:try_start_1c .. :try_end_1c} :catchall_13

    move-object v2, v1

    move-object v3, v8

    move-object/from16 v1, p0

    move-object v8, v0

    :try_start_1d
    invoke-direct/range {v1 .. v9}, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer;->cleanUpAndFail(Lcom/unity3d/ads/core/data/model/AdObject;LLa2;Lcom/unity3d/ads/adplayer/AdPlayer;Lcom/unity3d/ads/adplayer/WebViewContainer;LSG;Ljava/lang/String;Ljava/lang/String;LyF;)Ljava/lang/Object;

    move-result-object v0
    :try_end_1d
    .catchall {:try_start_1d .. :try_end_1d} :catchall_12

    move-object v7, v1

    if-ne v0, v10, :cond_c

    goto/16 :goto_7

    :cond_c
    move-object v6, v2

    move v2, v11

    move-object v4, v12

    move-object v3, v13

    move-object v5, v14

    :goto_1c
    if-nez v2, :cond_d

    :try_start_1e
    invoke-direct {v7, v6, v4, v3}, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer;->restore(Lcom/unity3d/ads/core/data/model/AdObject;Lcom/unity3d/ads/adplayer/AdPlayer;LSG;)V
    :try_end_1e
    .catchall {:try_start_1e .. :try_end_1e} :catchall_11

    goto :goto_1d

    :catchall_11
    move-exception v0

    move-object v12, v5

    move-object v1, v7

    goto/16 :goto_29

    :cond_d
    :goto_1d
    check-cast v5, Lj41;

    const/4 v2, 0x0

    invoke-virtual {v5, v2}, Lj41;->g(Ljava/lang/Object;)V

    return-object v0

    :catchall_12
    move-exception v0

    move-object v7, v1

    :goto_1e
    move-object v6, v2

    :goto_1f
    move v2, v11

    move-object v4, v12

    move-object v3, v13

    move-object v5, v14

    goto/16 :goto_27

    :catchall_13
    move-exception v0

    move-object/from16 v7, p0

    :goto_20
    move-object v2, v1

    move-object v6, v2

    move-object v1, v7

    goto :goto_1f

    :catchall_14
    move-exception v0

    goto :goto_20

    :catchall_15
    move-exception v0

    goto :goto_20

    :goto_21
    :try_start_1f
    sget-object v11, Lr91;->a:Lr91;

    new-instance v0, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$2$2;

    const/4 v5, 0x0

    move-object v1, v7

    invoke-direct/range {v0 .. v5}, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$2$2;-><init>(Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer;LYE1;LYE1;LSG;LyF;)V

    iput-object v15, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->L$0:Ljava/lang/Object;

    iput-object v14, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->L$1:Ljava/lang/Object;

    iput-object v12, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->L$2:Ljava/lang/Object;

    iput-object v13, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->L$3:Ljava/lang/Object;

    iput-object v6, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->L$4:Ljava/lang/Object;

    const/4 v2, 0x0

    iput-object v2, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->L$5:Ljava/lang/Object;

    iput-object v2, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->L$6:Ljava/lang/Object;

    iput v8, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->I$0:I

    const/4 v1, 0x5

    iput v1, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->label:I

    invoke-static {v11, v0, v9}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object v0
    :try_end_1f
    .catchall {:try_start_1f .. :try_end_1f} :catchall_17

    if-ne v0, v10, :cond_e

    goto/16 :goto_5

    :cond_e
    move-object v3, v6

    move v2, v8

    move-object v4, v12

    move-object v5, v14

    move-object v6, v15

    :goto_22
    :try_start_20
    throw v3
    :try_end_20
    .catchall {:try_start_20 .. :try_end_20} :catchall_16

    :catchall_16
    move-exception v0

    move-object/from16 v1, p0

    move-object v3, v13

    goto/16 :goto_27

    :catchall_17
    move-exception v0

    move-object/from16 v1, p0

    move v2, v8

    move-object v4, v12

    move-object v3, v13

    move-object v5, v14

    move-object v6, v15

    goto :goto_27

    :catch_1a
    move-object v8, v3

    move-object v1, v7

    goto/16 :goto_1a

    :goto_23
    :try_start_21
    new-instance v0, LCb2;

    invoke-direct {v0, v2, v3}, LCb2;-><init>(J)V

    iget-object v2, v4, LYE1;->a:Ljava/lang/Object;

    move-object v4, v2

    check-cast v4, Lcom/unity3d/ads/adplayer/AdPlayer;

    iget-object v2, v5, LYE1;->a:Ljava/lang/Object;

    move-object v5, v2

    check-cast v5, Lcom/unity3d/ads/adplayer/WebViewContainer;

    const-string v7, "timeout"

    iput-object v1, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->L$0:Ljava/lang/Object;

    iput-object v14, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->L$1:Ljava/lang/Object;

    iput-object v12, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->L$2:Ljava/lang/Object;

    iput-object v13, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->L$3:Ljava/lang/Object;

    const/4 v2, 0x0

    iput-object v2, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->L$4:Ljava/lang/Object;

    iput-object v2, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->L$5:Ljava/lang/Object;

    iput-object v2, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->L$6:Ljava/lang/Object;

    iput v11, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->I$0:I

    const/4 v2, 0x4

    iput v2, v9, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$1;->label:I
    :try_end_21
    .catchall {:try_start_21 .. :try_end_21} :catchall_1a

    const/4 v8, 0x0

    move-object v3, v0

    move-object v2, v1

    move-object/from16 v1, p0

    :try_start_22
    invoke-direct/range {v1 .. v9}, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer;->cleanUpAndFail(Lcom/unity3d/ads/core/data/model/AdObject;LLa2;Lcom/unity3d/ads/adplayer/AdPlayer;Lcom/unity3d/ads/adplayer/WebViewContainer;LSG;Ljava/lang/String;Ljava/lang/String;LyF;)Ljava/lang/Object;

    move-result-object v0
    :try_end_22
    .catchall {:try_start_22 .. :try_end_22} :catchall_19

    if-ne v0, v10, :cond_f

    :goto_24
    return-object v10

    :cond_f
    move-object v6, v2

    move v2, v11

    move-object v4, v12

    move-object v3, v13

    move-object v5, v14

    :goto_25
    if-nez v2, :cond_10

    :try_start_23
    invoke-direct {v1, v6, v4, v3}, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer;->restore(Lcom/unity3d/ads/core/data/model/AdObject;Lcom/unity3d/ads/adplayer/AdPlayer;LSG;)V
    :try_end_23
    .catchall {:try_start_23 .. :try_end_23} :catchall_18

    goto :goto_26

    :catchall_18
    move-exception v0

    move-object v12, v5

    goto :goto_29

    :cond_10
    :goto_26
    check-cast v5, Lj41;

    const/4 v2, 0x0

    invoke-virtual {v5, v2}, Lj41;->g(Ljava/lang/Object;)V

    return-object v0

    :catchall_19
    move-exception v0

    goto/16 :goto_1e

    :catchall_1a
    move-exception v0

    move-object v2, v1

    move-object/from16 v1, p0

    goto/16 :goto_1e

    :goto_27
    if-nez v2, :cond_11

    :try_start_24
    invoke-direct {v1, v6, v4, v3}, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer;->restore(Lcom/unity3d/ads/core/data/model/AdObject;Lcom/unity3d/ads/adplayer/AdPlayer;LSG;)V

    :cond_11
    throw v0
    :try_end_24
    .catchall {:try_start_24 .. :try_end_24} :catchall_18

    :catchall_1b
    move-exception v0

    move-object v3, v12

    goto :goto_29

    :goto_28
    :try_start_25
    sget-object v0, Lcom/unity3d/ads/core/domain/RecoverAdPlayer$Result$NotRecoverable;->INSTANCE:Lcom/unity3d/ads/core/domain/RecoverAdPlayer$Result$NotRecoverable;
    :try_end_25
    .catchall {:try_start_25 .. :try_end_25} :catchall_1c

    move-object v12, v3

    check-cast v12, Lj41;

    const/4 v2, 0x0

    invoke-virtual {v12, v2}, Lj41;->g(Ljava/lang/Object;)V

    return-object v0

    :catchall_1c
    move-exception v0

    move-object v12, v3

    :goto_29
    check-cast v12, Lj41;

    const/4 v2, 0x0

    invoke-virtual {v12, v2}, Lj41;->g(Ljava/lang/Object;)V

    throw v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
