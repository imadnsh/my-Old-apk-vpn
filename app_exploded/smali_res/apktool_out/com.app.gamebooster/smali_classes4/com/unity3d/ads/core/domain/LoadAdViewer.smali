.class public final Lcom/unity3d/ads/core/domain/LoadAdViewer;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\n\u0008\u0000\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0018\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0082@\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J(\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0012H\u0082@\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJF\u0010\"\u001a\u00020 2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u001d2\u0014\u0008\u0002\u0010!\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00180\u001fH\u0086B\u00a2\u0006\u0004\u0008\"\u0010#R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010$R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010%R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0007\u0010&R\u0014\u0010\t\u001a\u00020\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\t\u0010\'R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010(R\u0014\u0010\r\u001a\u00020\u000c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\r\u0010)\u00a8\u0006*"
    }
    d2 = {
        "Lcom/unity3d/ads/core/domain/LoadAdViewer;",
        "",
        "Lcom/unity3d/ads/core/domain/GetWebViewContainerUseCase;",
        "getWebViewContainer",
        "Lcom/unity3d/ads/core/domain/GetWebViewBridgeUseCase;",
        "getWebViewBridge",
        "Lcom/unity3d/ads/core/domain/GetAdPlayer;",
        "getAdPlayer",
        "Lcom/unity3d/ads/core/domain/HandleInvocationsFromAdViewer;",
        "getHandleInvocationsFromAdViewer",
        "Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;",
        "deviceInfoRepository",
        "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;",
        "sendDiagnosticEvent",
        "<init>",
        "(Lcom/unity3d/ads/core/domain/GetWebViewContainerUseCase;Lcom/unity3d/ads/core/domain/GetWebViewBridgeUseCase;Lcom/unity3d/ads/core/domain/GetAdPlayer;Lcom/unity3d/ads/core/domain/HandleInvocationsFromAdViewer;Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;)V",
        "Lcom/unity3d/ads/core/data/model/AdObject;",
        "adObject",
        "Lcom/unity3d/ads/adplayer/WebViewContainer;",
        "createContainer",
        "(Lcom/unity3d/ads/core/data/model/AdObject;LyF;)Ljava/lang/Object;",
        "",
        "webViewUrl",
        "container",
        "LTi2;",
        "loadUrl",
        "(Lcom/unity3d/ads/core/data/model/AdObject;Ljava/lang/String;Lcom/unity3d/ads/adplayer/WebViewContainer;LyF;)Ljava/lang/Object;",
        "Lt5;",
        "response",
        "LjT;",
        "adType",
        "Lkotlin/Function1;",
        "Lcom/unity3d/ads/adplayer/AdPlayer;",
        "onCreated",
        "invoke",
        "(Lcom/unity3d/ads/core/data/model/AdObject;Lt5;Ljava/lang/String;LjT;Lkotlin/jvm/functions/Function1;LyF;)Ljava/lang/Object;",
        "Lcom/unity3d/ads/core/domain/GetWebViewContainerUseCase;",
        "Lcom/unity3d/ads/core/domain/GetWebViewBridgeUseCase;",
        "Lcom/unity3d/ads/core/domain/GetAdPlayer;",
        "Lcom/unity3d/ads/core/domain/HandleInvocationsFromAdViewer;",
        "Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;",
        "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;",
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
.field private final deviceInfoRepository:Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;

.field private final getAdPlayer:Lcom/unity3d/ads/core/domain/GetAdPlayer;

.field private final getHandleInvocationsFromAdViewer:Lcom/unity3d/ads/core/domain/HandleInvocationsFromAdViewer;

.field private final getWebViewBridge:Lcom/unity3d/ads/core/domain/GetWebViewBridgeUseCase;

.field private final getWebViewContainer:Lcom/unity3d/ads/core/domain/GetWebViewContainerUseCase;

.field private final sendDiagnosticEvent:Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;


# direct methods
.method public constructor <init>(Lcom/unity3d/ads/core/domain/GetWebViewContainerUseCase;Lcom/unity3d/ads/core/domain/GetWebViewBridgeUseCase;Lcom/unity3d/ads/core/domain/GetAdPlayer;Lcom/unity3d/ads/core/domain/HandleInvocationsFromAdViewer;Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;)V
    .locals 1

    const-string v0, "getWebViewContainer"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "getWebViewBridge"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "getAdPlayer"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "getHandleInvocationsFromAdViewer"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "deviceInfoRepository"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "sendDiagnosticEvent"

    invoke-static {p6, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/unity3d/ads/core/domain/LoadAdViewer;->getWebViewContainer:Lcom/unity3d/ads/core/domain/GetWebViewContainerUseCase;

    iput-object p2, p0, Lcom/unity3d/ads/core/domain/LoadAdViewer;->getWebViewBridge:Lcom/unity3d/ads/core/domain/GetWebViewBridgeUseCase;

    iput-object p3, p0, Lcom/unity3d/ads/core/domain/LoadAdViewer;->getAdPlayer:Lcom/unity3d/ads/core/domain/GetAdPlayer;

    iput-object p4, p0, Lcom/unity3d/ads/core/domain/LoadAdViewer;->getHandleInvocationsFromAdViewer:Lcom/unity3d/ads/core/domain/HandleInvocationsFromAdViewer;

    iput-object p5, p0, Lcom/unity3d/ads/core/domain/LoadAdViewer;->deviceInfoRepository:Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;

    iput-object p6, p0, Lcom/unity3d/ads/core/domain/LoadAdViewer;->sendDiagnosticEvent:Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;

    return-void
.end method

.method public static synthetic a(Lcom/unity3d/ads/core/data/model/AdObject;Lcom/unity3d/ads/adplayer/AdPlayer;)LTi2;
    .locals 0

    invoke-static {p0, p1}, Lcom/unity3d/ads/core/domain/LoadAdViewer;->invoke$lambda$0(Lcom/unity3d/ads/core/data/model/AdObject;Lcom/unity3d/ads/adplayer/AdPlayer;)LTi2;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$createContainer(Lcom/unity3d/ads/core/domain/LoadAdViewer;Lcom/unity3d/ads/core/data/model/AdObject;LyF;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1, p2}, Lcom/unity3d/ads/core/domain/LoadAdViewer;->createContainer(Lcom/unity3d/ads/core/data/model/AdObject;LyF;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$getGetWebViewContainer$p(Lcom/unity3d/ads/core/domain/LoadAdViewer;)Lcom/unity3d/ads/core/domain/GetWebViewContainerUseCase;
    .locals 0

    iget-object p0, p0, Lcom/unity3d/ads/core/domain/LoadAdViewer;->getWebViewContainer:Lcom/unity3d/ads/core/domain/GetWebViewContainerUseCase;

    return-object p0
.end method

.method public static final synthetic access$loadUrl(Lcom/unity3d/ads/core/domain/LoadAdViewer;Lcom/unity3d/ads/core/data/model/AdObject;Ljava/lang/String;Lcom/unity3d/ads/adplayer/WebViewContainer;LyF;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1, p2, p3, p4}, Lcom/unity3d/ads/core/domain/LoadAdViewer;->loadUrl(Lcom/unity3d/ads/core/data/model/AdObject;Ljava/lang/String;Lcom/unity3d/ads/adplayer/WebViewContainer;LyF;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private final createContainer(Lcom/unity3d/ads/core/data/model/AdObject;LyF;)Ljava/lang/Object;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/unity3d/ads/core/data/model/AdObject;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v2, p2, Lcom/unity3d/ads/core/domain/LoadAdViewer$createContainer$1;

    if-eqz v2, :cond_0

    move-object v2, p2

    check-cast v2, Lcom/unity3d/ads/core/domain/LoadAdViewer$createContainer$1;

    iget v3, v2, Lcom/unity3d/ads/core/domain/LoadAdViewer$createContainer$1;->label:I

    const/high16 v4, -0x80000000

    and-int v5, v3, v4

    if-eqz v5, :cond_0

    sub-int/2addr v3, v4

    iput v3, v2, Lcom/unity3d/ads/core/domain/LoadAdViewer$createContainer$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v2, Lcom/unity3d/ads/core/domain/LoadAdViewer$createContainer$1;

    invoke-direct {v2, p0, p2}, Lcom/unity3d/ads/core/domain/LoadAdViewer$createContainer$1;-><init>(Lcom/unity3d/ads/core/domain/LoadAdViewer;LyF;)V

    :goto_0
    iget-object v0, v2, Lcom/unity3d/ads/core/domain/LoadAdViewer$createContainer$1;->result:Ljava/lang/Object;

    sget-object v3, LTG;->a:LTG;

    iget v4, v2, Lcom/unity3d/ads/core/domain/LoadAdViewer$createContainer$1;->label:I

    const/4 v5, 0x1

    if-eqz v4, :cond_2

    if-ne v4, v5, :cond_1

    iget-wide v3, v2, Lcom/unity3d/ads/core/domain/LoadAdViewer$createContainer$1;->J$0:J

    iget-object v1, v2, Lcom/unity3d/ads/core/domain/LoadAdViewer$createContainer$1;->L$0:Ljava/lang/Object;

    check-cast v1, Lcom/unity3d/ads/core/data/model/AdObject;

    :try_start_0
    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception v0

    goto :goto_2

    :catch_0
    move-exception v0

    goto :goto_5

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V

    invoke-static {}, LP11;->a()J

    move-result-wide v6

    :try_start_1
    invoke-static {p0}, Lcom/unity3d/ads/core/domain/LoadAdViewer;->access$getGetWebViewContainer$p(Lcom/unity3d/ads/core/domain/LoadAdViewer;)Lcom/unity3d/ads/core/domain/GetWebViewContainerUseCase;

    move-result-object v0

    invoke-virtual {p1}, Lcom/unity3d/ads/core/data/model/AdObject;->getAdScope()LSG;

    move-result-object v4

    iput-object p1, v2, Lcom/unity3d/ads/core/domain/LoadAdViewer$createContainer$1;->L$0:Ljava/lang/Object;

    iput-wide v6, v2, Lcom/unity3d/ads/core/domain/LoadAdViewer$createContainer$1;->J$0:J

    iput v5, v2, Lcom/unity3d/ads/core/domain/LoadAdViewer$createContainer$1;->label:I

    invoke-interface {v0, v4, p1, v2}, Lcom/unity3d/ads/core/domain/GetWebViewContainerUseCase;->invoke(LSG;Lcom/unity3d/ads/core/data/model/AdObject;LyF;)Ljava/lang/Object;

    move-result-object v0
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-ne v0, v3, :cond_3

    return-object v3

    :cond_3
    move-object v1, p1

    move-wide v3, v6

    :goto_1
    move-object v6, v1

    goto :goto_3

    :catchall_1
    move-exception v0

    move-object v1, p1

    move-wide v3, v6

    :goto_2
    invoke-static {v0}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v0

    goto :goto_1

    :goto_3
    invoke-static {v3, v4}, LCb2;->b(J)J

    move-result-wide v1

    iget-object v3, p0, Lcom/unity3d/ads/core/domain/LoadAdViewer;->sendDiagnosticEvent:Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;

    instance-of v4, v0, LiI1;

    if-nez v4, :cond_4

    sget-object v4, LqT;->z:LqT;

    goto :goto_4

    :cond_4
    sget-object v4, LqT;->A:LqT;

    :goto_4
    sget-object v5, LdY;->d:LdY;

    invoke-static {v1, v2, v5}, LZX;->j(JLdY;)D

    move-result-wide v1

    move-object v5, v3

    new-instance v3, Ljava/lang/Double;

    invoke-direct {v3, v1, v2}, Ljava/lang/Double;-><init>(D)V

    const/16 v10, 0xec

    const/4 v11, 0x0

    move-object v2, v4

    const/4 v4, 0x0

    move-object v1, v5

    const/4 v5, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    invoke-static/range {v1 .. v11}, Lcom/unity3d/ads/core/domain/SendDiagnosticEvent$DefaultImpls;->invoke$default(Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;LqT;Ljava/lang/Double;Ljava/util/Map;Ljava/util/Map;Lcom/unity3d/ads/core/data/model/AdObject;Ljava/lang/Integer;Lus;Lcom/unity3d/ads/MediationInfo;ILjava/lang/Object;)V

    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V

    return-object v0

    :goto_5
    throw v0
.end method

.method public static synthetic invoke$default(Lcom/unity3d/ads/core/domain/LoadAdViewer;Lcom/unity3d/ads/core/data/model/AdObject;Lt5;Ljava/lang/String;LjT;Lkotlin/jvm/functions/Function1;LyF;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 7

    and-int/lit8 p7, p7, 0x10

    if-eqz p7, :cond_0

    new-instance p5, Lk0;

    const/16 p7, 0x1d

    invoke-direct {p5, p1, p7}, Lk0;-><init>(Ljava/lang/Object;I)V

    :cond_0
    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    move-object v5, p5

    move-object v6, p6

    invoke-virtual/range {v0 .. v6}, Lcom/unity3d/ads/core/domain/LoadAdViewer;->invoke(Lcom/unity3d/ads/core/data/model/AdObject;Lt5;Ljava/lang/String;LjT;Lkotlin/jvm/functions/Function1;LyF;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private static final invoke$lambda$0(Lcom/unity3d/ads/core/data/model/AdObject;Lcom/unity3d/ads/adplayer/AdPlayer;)LTi2;
    .locals 1

    const-string v0, "it"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p1}, Lcom/unity3d/ads/core/data/model/AdObject;->setAdPlayer(Lcom/unity3d/ads/adplayer/AdPlayer;)V

    sget-object p0, LTi2;->a:LTi2;

    return-object p0
.end method

.method private final loadUrl(Lcom/unity3d/ads/core/data/model/AdObject;Ljava/lang/String;Lcom/unity3d/ads/adplayer/WebViewContainer;LyF;)Ljava/lang/Object;
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/unity3d/ads/core/data/model/AdObject;",
            "Ljava/lang/String;",
            "Lcom/unity3d/ads/adplayer/WebViewContainer;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    move-object/from16 v1, p0

    move-object/from16 v0, p4

    instance-of v2, v0, Lcom/unity3d/ads/core/domain/LoadAdViewer$loadUrl$1;

    if-eqz v2, :cond_0

    move-object v2, v0

    check-cast v2, Lcom/unity3d/ads/core/domain/LoadAdViewer$loadUrl$1;

    iget v3, v2, Lcom/unity3d/ads/core/domain/LoadAdViewer$loadUrl$1;->label:I

    const/high16 v4, -0x80000000

    and-int v5, v3, v4

    if-eqz v5, :cond_0

    sub-int/2addr v3, v4

    iput v3, v2, Lcom/unity3d/ads/core/domain/LoadAdViewer$loadUrl$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v2, Lcom/unity3d/ads/core/domain/LoadAdViewer$loadUrl$1;

    invoke-direct {v2, v1, v0}, Lcom/unity3d/ads/core/domain/LoadAdViewer$loadUrl$1;-><init>(Lcom/unity3d/ads/core/domain/LoadAdViewer;LyF;)V

    :goto_0
    iget-object v0, v2, Lcom/unity3d/ads/core/domain/LoadAdViewer$loadUrl$1;->result:Ljava/lang/Object;

    sget-object v3, LTG;->a:LTG;

    iget v4, v2, Lcom/unity3d/ads/core/domain/LoadAdViewer$loadUrl$1;->label:I

    sget-object v5, LTi2;->a:LTi2;

    const/4 v6, 0x1

    if-eqz v4, :cond_2

    if-ne v4, v6, :cond_1

    iget-wide v3, v2, Lcom/unity3d/ads/core/domain/LoadAdViewer$loadUrl$1;->J$0:J

    iget-object v2, v2, Lcom/unity3d/ads/core/domain/LoadAdViewer$loadUrl$1;->L$0:Ljava/lang/Object;

    check-cast v2, Lcom/unity3d/ads/core/data/model/AdObject;

    :try_start_0
    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception v0

    move-wide v7, v3

    move-object v4, v2

    goto :goto_2

    :catch_0
    move-exception v0

    goto :goto_6

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V

    invoke-static {}, LP11;->a()J

    move-result-wide v7

    move-object/from16 v4, p1

    :try_start_1
    iput-object v4, v2, Lcom/unity3d/ads/core/domain/LoadAdViewer$loadUrl$1;->L$0:Ljava/lang/Object;

    iput-wide v7, v2, Lcom/unity3d/ads/core/domain/LoadAdViewer$loadUrl$1;->J$0:J

    iput v6, v2, Lcom/unity3d/ads/core/domain/LoadAdViewer$loadUrl$1;->label:I

    move-object/from16 v0, p2

    move-object/from16 v6, p3

    invoke-interface {v6, v0, v2}, Lcom/unity3d/ads/adplayer/WebViewContainer;->loadUrl(Ljava/lang/String;LyF;)Ljava/lang/Object;

    move-result-object v0
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-ne v0, v3, :cond_3

    return-object v3

    :cond_3
    move-object v2, v4

    move-wide v3, v7

    :goto_1
    move-object v11, v2

    move-object v0, v5

    goto :goto_3

    :catchall_1
    move-exception v0

    :goto_2
    invoke-static {v0}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v0

    move-object v11, v4

    move-wide v3, v7

    :goto_3
    invoke-static {v3, v4}, LCb2;->b(J)J

    move-result-wide v2

    iget-object v6, v1, Lcom/unity3d/ads/core/domain/LoadAdViewer;->sendDiagnosticEvent:Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;

    instance-of v4, v0, LiI1;

    if-nez v4, :cond_4

    sget-object v4, LqT;->G:LqT;

    :goto_4
    move-object v7, v4

    goto :goto_5

    :cond_4
    sget-object v4, LqT;->H:LqT;

    goto :goto_4

    :goto_5
    sget-object v4, LdY;->d:LdY;

    invoke-static {v2, v3, v4}, LZX;->j(JLdY;)D

    move-result-wide v2

    new-instance v8, Ljava/lang/Double;

    invoke-direct {v8, v2, v3}, Ljava/lang/Double;-><init>(D)V

    const/16 v15, 0xec

    const/16 v16, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    invoke-static/range {v6 .. v16}, Lcom/unity3d/ads/core/domain/SendDiagnosticEvent$DefaultImpls;->invoke$default(Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;LqT;Ljava/lang/Double;Ljava/util/Map;Ljava/util/Map;Lcom/unity3d/ads/core/data/model/AdObject;Ljava/lang/Integer;Lus;Lcom/unity3d/ads/MediationInfo;ILjava/lang/Object;)V

    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V

    return-object v5

    :goto_6
    throw v0
.end method


# virtual methods
.method public final invoke(Lcom/unity3d/ads/core/data/model/AdObject;Lt5;Ljava/lang/String;LjT;Lkotlin/jvm/functions/Function1;LyF;)Ljava/lang/Object;
    .locals 30
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/unity3d/ads/core/data/model/AdObject;",
            "Lt5;",
            "Ljava/lang/String;",
            "LjT;",
            "Lkotlin/jvm/functions/Function1;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    move-object/from16 v1, p0

    move-object/from16 v0, p1

    move-object/from16 v2, p6

    instance-of v3, v2, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$1;

    if-eqz v3, :cond_0

    move-object v3, v2

    check-cast v3, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$1;

    iget v4, v3, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$1;->label:I

    const/high16 v5, -0x80000000

    and-int v6, v4, v5

    if-eqz v6, :cond_0

    sub-int/2addr v4, v5

    iput v4, v3, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v3, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$1;

    invoke-direct {v3, v1, v2}, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$1;-><init>(Lcom/unity3d/ads/core/domain/LoadAdViewer;LyF;)V

    :goto_0
    iget-object v2, v3, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$1;->result:Ljava/lang/Object;

    sget-object v4, LTG;->a:LTG;

    iget v5, v3, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$1;->label:I

    const/4 v7, 0x0

    const/4 v8, 0x1

    packed-switch v5, :pswitch_data_0

    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :pswitch_0
    iget-object v0, v3, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$1;->L$0:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Throwable;

    invoke-static {v2}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_b

    :pswitch_1
    iget-object v0, v3, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$1;->L$0:Ljava/lang/Object;

    check-cast v0, Lcom/unity3d/ads/adplayer/AdPlayer;

    invoke-static {v2}, Luh0;->S(Ljava/lang/Object;)V

    return-object v0

    :pswitch_2
    iget-wide v5, v3, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$1;->J$0:J

    iget v7, v3, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$1;->I$0:I

    iget-object v0, v3, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$1;->L$3:Ljava/lang/Object;

    check-cast v0, Lcom/unity3d/ads/adplayer/AdPlayer;

    iget-object v8, v3, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$1;->L$2:Ljava/lang/Object;

    check-cast v8, LYE1;

    iget-object v10, v3, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$1;->L$1:Ljava/lang/Object;

    check-cast v10, Lcom/unity3d/ads/adplayer/WebViewContainer;

    iget-object v11, v3, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$1;->L$0:Ljava/lang/Object;

    check-cast v11, Lcom/unity3d/ads/core/data/model/AdObject;

    :try_start_0
    invoke-static {v2}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_1
    move-object/from16 v16, v11

    goto/16 :goto_5

    :catchall_0
    move-exception v0

    goto/16 :goto_9

    :pswitch_3
    iget-wide v5, v3, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$1;->J$0:J

    iget v7, v3, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$1;->I$0:I

    iget-object v0, v3, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$1;->L$3:Ljava/lang/Object;

    check-cast v0, Lcom/unity3d/ads/adplayer/AdPlayer;

    iget-object v8, v3, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$1;->L$2:Ljava/lang/Object;

    check-cast v8, LYE1;

    iget-object v10, v3, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$1;->L$1:Ljava/lang/Object;

    check-cast v10, Lcom/unity3d/ads/adplayer/WebViewContainer;

    iget-object v11, v3, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$1;->L$0:Ljava/lang/Object;

    check-cast v11, Lcom/unity3d/ads/core/data/model/AdObject;

    :try_start_1
    invoke-static {v2}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto/16 :goto_4

    :pswitch_4
    iget-wide v10, v3, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$1;->J$0:J

    iget v5, v3, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$1;->I$0:I

    iget-object v0, v3, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$1;->L$6:Ljava/lang/Object;

    move-object v12, v0

    check-cast v12, LYE1;

    iget-object v0, v3, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$1;->L$5:Ljava/lang/Object;

    move-object v13, v0

    check-cast v13, Lcom/unity3d/ads/adplayer/WebViewContainer;

    iget-object v0, v3, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$1;->L$4:Ljava/lang/Object;

    check-cast v0, Lkotlin/jvm/functions/Function1;

    iget-object v14, v3, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$1;->L$3:Ljava/lang/Object;

    check-cast v14, LjT;

    iget-object v15, v3, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$1;->L$2:Ljava/lang/Object;

    check-cast v15, Ljava/lang/String;

    iget-object v9, v3, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$1;->L$1:Ljava/lang/Object;

    check-cast v9, Lt5;

    iget-object v6, v3, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$1;->L$0:Ljava/lang/Object;

    check-cast v6, Lcom/unity3d/ads/core/data/model/AdObject;

    :try_start_2
    invoke-static {v2}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    move-wide/from16 v28, v10

    move-object v11, v6

    move-object v10, v13

    :goto_1
    move-wide/from16 v6, v28

    goto/16 :goto_3

    :catchall_1
    move-exception v0

    move v7, v5

    move-object v11, v6

    move-object v8, v12

    move-object v10, v13

    goto/16 :goto_9

    :pswitch_5
    iget-object v0, v3, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$1;->L$4:Ljava/lang/Object;

    check-cast v0, Lkotlin/jvm/functions/Function1;

    iget-object v5, v3, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$1;->L$3:Ljava/lang/Object;

    check-cast v5, LjT;

    iget-object v6, v3, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$1;->L$2:Ljava/lang/Object;

    check-cast v6, Ljava/lang/String;

    iget-object v9, v3, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$1;->L$1:Ljava/lang/Object;

    check-cast v9, Lt5;

    iget-object v10, v3, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$1;->L$0:Ljava/lang/Object;

    check-cast v10, Lcom/unity3d/ads/core/data/model/AdObject;

    invoke-static {v2}, Luh0;->S(Ljava/lang/Object;)V

    move-object/from16 v22, v6

    move-object v6, v5

    move-object/from16 v5, v22

    move-object/from16 v22, v10

    goto :goto_2

    :pswitch_6
    invoke-static {v2}, Luh0;->S(Ljava/lang/Object;)V

    iput-object v0, v3, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$1;->L$0:Ljava/lang/Object;

    move-object/from16 v2, p2

    iput-object v2, v3, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$1;->L$1:Ljava/lang/Object;

    move-object/from16 v5, p3

    iput-object v5, v3, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$1;->L$2:Ljava/lang/Object;

    move-object/from16 v6, p4

    iput-object v6, v3, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$1;->L$3:Ljava/lang/Object;

    move-object/from16 v9, p5

    iput-object v9, v3, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$1;->L$4:Ljava/lang/Object;

    iput v8, v3, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$1;->label:I

    invoke-direct {v1, v0, v3}, Lcom/unity3d/ads/core/domain/LoadAdViewer;->createContainer(Lcom/unity3d/ads/core/data/model/AdObject;LyF;)Ljava/lang/Object;

    move-result-object v10

    if-ne v10, v4, :cond_2

    goto/16 :goto_a

    :cond_2
    move-object/from16 v22, v0

    move-object v0, v9

    move-object v9, v2

    move-object v2, v10

    :goto_2
    move-object v10, v2

    check-cast v10, Lcom/unity3d/ads/adplayer/WebViewContainer;

    new-instance v2, LYE1;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    :try_start_3
    invoke-static {}, LP11;->a()J

    move-result-wide v11

    iget-object v13, v1, Lcom/unity3d/ads/core/domain/LoadAdViewer;->sendDiagnosticEvent:Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;

    sget-object v18, LqT;->B:LqT;

    const/16 v26, 0xee

    const/16 v27, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    move-object/from16 v17, v13

    invoke-static/range {v17 .. v27}, Lcom/unity3d/ads/core/domain/SendDiagnosticEvent$DefaultImpls;->invoke$default(Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;LqT;Ljava/lang/Double;Ljava/util/Map;Ljava/util/Map;Lcom/unity3d/ads/core/data/model/AdObject;Ljava/lang/Integer;Lus;Lcom/unity3d/ads/MediationInfo;ILjava/lang/Object;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_7

    move-object/from16 v13, v22

    :try_start_4
    iget-object v14, v1, Lcom/unity3d/ads/core/domain/LoadAdViewer;->getWebViewBridge:Lcom/unity3d/ads/core/domain/GetWebViewBridgeUseCase;

    invoke-virtual {v13}, Lcom/unity3d/ads/core/data/model/AdObject;->getAdScope()LSG;

    move-result-object v15

    iput-object v13, v3, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$1;->L$0:Ljava/lang/Object;

    iput-object v9, v3, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$1;->L$1:Ljava/lang/Object;

    iput-object v5, v3, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$1;->L$2:Ljava/lang/Object;

    iput-object v6, v3, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$1;->L$3:Ljava/lang/Object;

    iput-object v0, v3, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$1;->L$4:Ljava/lang/Object;

    iput-object v10, v3, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$1;->L$5:Ljava/lang/Object;

    iput-object v2, v3, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$1;->L$6:Ljava/lang/Object;

    iput v7, v3, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$1;->I$0:I

    iput-wide v11, v3, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$1;->J$0:J
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_6

    const/4 v7, 0x2

    :try_start_5
    iput v7, v3, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$1;->label:I

    invoke-interface {v14, v10, v15, v3}, Lcom/unity3d/ads/core/domain/GetWebViewBridgeUseCase;->invoke(Lcom/unity3d/ads/adplayer/WebViewContainer;LSG;LyF;)Ljava/lang/Object;

    move-result-object v7
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_5

    if-ne v7, v4, :cond_3

    goto/16 :goto_a

    :cond_3
    move-object v15, v5

    move-object v14, v6

    const/4 v5, 0x0

    move-wide/from16 v28, v11

    move-object v12, v2

    move-object v2, v7

    move-object v11, v13

    goto/16 :goto_1

    :goto_3
    :try_start_6
    check-cast v2, Lcom/unity3d/ads/adplayer/WebViewBridge;

    iget-object v13, v1, Lcom/unity3d/ads/core/domain/LoadAdViewer;->getAdPlayer:Lcom/unity3d/ads/core/domain/GetAdPlayer;

    invoke-interface {v13, v2, v10, v11, v14}, Lcom/unity3d/ads/core/domain/GetAdPlayer;->invoke(Lcom/unity3d/ads/adplayer/WebViewBridge;Lcom/unity3d/ads/adplayer/WebViewContainer;Lcom/unity3d/ads/core/data/model/AdObject;LjT;)Lcom/unity3d/ads/adplayer/AdPlayer;

    move-result-object v13

    iput-object v13, v12, LYE1;->a:Ljava/lang/Object;

    invoke-interface {v0, v13}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Lcom/unity3d/ads/core/data/model/AdViewerLoadData;

    invoke-virtual {v9}, Lt5;->n()Lus;

    move-result-object v14

    const-string v8, "getAdData(...)"

    invoke-static {v14, v8}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    move-object/from16 v19, v4

    move-object/from16 p1, v9

    const/4 v4, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x1

    :try_start_7
    invoke-static {v14, v8, v9, v4}, Lcom/unity3d/ads/core/extensions/ProtobufExtensionsKt;->toBase64$default(Lus;ZILjava/lang/Object;)Ljava/lang/String;

    move-result-object v14

    invoke-virtual/range {p1 .. p1}, Lt5;->s()Lus;

    move-result-object v4

    invoke-virtual {v4}, Lus;->r()[B

    move-result-object v4

    const/4 v8, 0x2

    invoke-static {v4, v8}, Landroid/util/Base64;->encodeToString([BI)Ljava/lang/String;

    move-result-object v4

    const-string v8, "encodeToString(...)"

    invoke-static {v4, v8}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual/range {p1 .. p1}, Lt5;->o()Lus;

    move-result-object v8

    const-string v9, "getAdDataRefreshToken(...)"

    invoke-static {v8, v9}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    move-wide/from16 v16, v6

    const/4 v6, 0x1

    const/4 v7, 0x0

    const/4 v9, 0x0

    invoke-static {v8, v9, v6, v7}, Lcom/unity3d/ads/core/extensions/ProtobufExtensionsKt;->toBase64$default(Lus;ZILjava/lang/Object;)Ljava/lang/String;

    move-result-object v6

    invoke-direct {v0, v15, v14, v4, v6}, Lcom/unity3d/ads/core/data/model/AdViewerLoadData;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v11, v0}, Lcom/unity3d/ads/core/data/model/AdObject;->setAdViewerLoadData$unity_ads_defaultRelease(Lcom/unity3d/ads/core/data/model/AdViewerLoadData;)V

    iget-object v4, v1, Lcom/unity3d/ads/core/domain/LoadAdViewer;->getHandleInvocationsFromAdViewer:Lcom/unity3d/ads/core/domain/HandleInvocationsFromAdViewer;

    invoke-virtual {v0}, Lcom/unity3d/ads/core/data/model/AdViewerLoadData;->getAdData()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v0}, Lcom/unity3d/ads/core/data/model/AdViewerLoadData;->getImpressionConfiguration()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v0}, Lcom/unity3d/ads/core/data/model/AdViewerLoadData;->getAdDataRefreshToken()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v4, v6, v0, v7, v11}, Lcom/unity3d/ads/core/domain/HandleInvocationsFromAdViewer;->invoke(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/unity3d/ads/core/data/model/AdObject;)Ljava/util/Map;

    move-result-object v0

    invoke-interface {v2, v0}, Lcom/unity3d/ads/adplayer/WebViewBridge;->setExposedFunctions(Ljava/util/Map;)V

    iget-object v0, v1, Lcom/unity3d/ads/core/domain/LoadAdViewer;->deviceInfoRepository:Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;

    invoke-interface {v0}, Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;->getAllowedPii()LW31;

    move-result-object v0

    new-instance v2, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$3;

    const/4 v4, 0x0

    invoke-direct {v2, v13, v4}, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$3;-><init>(Lcom/unity3d/ads/adplayer/AdPlayer;LyF;)V

    new-instance v4, LW90;

    const/4 v6, 0x2

    invoke-direct {v4, v0, v2, v6}, LW90;-><init>(Ly90;Lkotlin/jvm/functions/Function2;I)V

    invoke-interface {v13}, Lcom/unity3d/ads/adplayer/AdPlayer;->getScope()LSG;

    move-result-object v0

    invoke-static {v4, v0}, LC90;->R(Ly90;LSG;)LzZ1;

    iput-object v11, v3, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$1;->L$0:Ljava/lang/Object;

    iput-object v10, v3, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$1;->L$1:Ljava/lang/Object;

    iput-object v12, v3, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$1;->L$2:Ljava/lang/Object;

    iput-object v13, v3, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$1;->L$3:Ljava/lang/Object;

    const/4 v4, 0x0

    iput-object v4, v3, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$1;->L$4:Ljava/lang/Object;

    iput-object v4, v3, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$1;->L$5:Ljava/lang/Object;

    iput-object v4, v3, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$1;->L$6:Ljava/lang/Object;

    iput v5, v3, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$1;->I$0:I

    move-wide/from16 v6, v16

    iput-wide v6, v3, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$1;->J$0:J

    const/4 v0, 0x3

    iput v0, v3, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$1;->label:I

    invoke-direct {v1, v11, v15, v10, v3}, Lcom/unity3d/ads/core/domain/LoadAdViewer;->loadUrl(Lcom/unity3d/ads/core/data/model/AdObject;Ljava/lang/String;Lcom/unity3d/ads/adplayer/WebViewContainer;LyF;)Ljava/lang/Object;

    move-result-object v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    move-object/from16 v4, v19

    if-ne v0, v4, :cond_4

    goto/16 :goto_a

    :cond_4
    move-wide/from16 v28, v6

    move v7, v5

    move-wide/from16 v5, v28

    move-object v8, v12

    move-object v0, v13

    :goto_4
    :try_start_8
    invoke-interface {v0}, Lcom/unity3d/ads/adplayer/AdPlayer;->getOnLoadEvent()Ly90;

    move-result-object v2

    iput-object v11, v3, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$1;->L$0:Ljava/lang/Object;

    iput-object v10, v3, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$1;->L$1:Ljava/lang/Object;

    iput-object v8, v3, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$1;->L$2:Ljava/lang/Object;

    iput-object v0, v3, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$1;->L$3:Ljava/lang/Object;

    iput v7, v3, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$1;->I$0:I

    iput-wide v5, v3, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$1;->J$0:J

    const/4 v9, 0x4

    iput v9, v3, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$1;->label:I

    invoke-static {v2, v3}, LC90;->C(Ly90;LyF;)Ljava/lang/Object;

    move-result-object v2
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    if-ne v2, v4, :cond_1

    goto/16 :goto_a

    :goto_5
    :try_start_9
    check-cast v2, Lcom/unity3d/ads/adplayer/model/LoadEvent;

    new-instance v9, LCb2;

    invoke-direct {v9, v5, v6}, LCb2;-><init>(J)V

    invoke-static {v9}, Lcom/unity3d/ads/core/extensions/TimeExtensionsKt;->elapsedMillis(LLa2;)D

    move-result-wide v5

    instance-of v9, v2, Lcom/unity3d/ads/adplayer/model/LoadEvent$Error;

    if-nez v9, :cond_5

    iget-object v11, v1, Lcom/unity3d/ads/core/domain/LoadAdViewer;->sendDiagnosticEvent:Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;

    sget-object v12, LqT;->v:LqT;

    new-instance v13, Ljava/lang/Double;

    invoke-direct {v13, v5, v6}, Ljava/lang/Double;-><init>(D)V

    const/16 v20, 0xec

    const/16 v21, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    invoke-static/range {v11 .. v21}, Lcom/unity3d/ads/core/domain/SendDiagnosticEvent$DefaultImpls;->invoke$default(Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;LqT;Ljava/lang/Double;Ljava/util/Map;Ljava/util/Map;Lcom/unity3d/ads/core/data/model/AdObject;Ljava/lang/Integer;Lus;Lcom/unity3d/ads/MediationInfo;ILjava/lang/Object;)V

    return-object v0

    :catchall_2
    move-exception v0

    move-object/from16 v11, v16

    goto :goto_9

    :cond_5
    iget-object v11, v1, Lcom/unity3d/ads/core/domain/LoadAdViewer;->sendDiagnosticEvent:Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;

    sget-object v12, LqT;->w:LqT;

    new-instance v13, Ljava/lang/Double;

    invoke-direct {v13, v5, v6}, Ljava/lang/Double;-><init>(D)V

    const/16 v20, 0xec

    const/16 v21, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    invoke-static/range {v11 .. v21}, Lcom/unity3d/ads/core/domain/SendDiagnosticEvent$DefaultImpls;->invoke$default(Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;LqT;Ljava/lang/Double;Ljava/util/Map;Ljava/util/Map;Lcom/unity3d/ads/core/data/model/AdObject;Ljava/lang/Integer;Lus;Lcom/unity3d/ads/MediationInfo;ILjava/lang/Object;)V

    new-instance v0, Lcom/unity3d/ads/core/domain/AdViewerLoadException;

    check-cast v2, Lcom/unity3d/ads/adplayer/model/LoadEvent$Error;

    invoke-virtual {v2}, Lcom/unity3d/ads/adplayer/model/LoadEvent$Error;->getMessage()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v0, v2}, Lcom/unity3d/ads/core/domain/AdViewerLoadException;-><init>(Ljava/lang/String;)V

    throw v0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_2

    :catchall_3
    move-exception v0

    move-object/from16 v4, v19

    :goto_6
    move v7, v5

    move-object v8, v12

    goto :goto_9

    :catchall_4
    move-exception v0

    goto :goto_6

    :catchall_5
    move-exception v0

    const/4 v9, 0x0

    move-object v8, v2

    move v7, v9

    :goto_7
    move-object v11, v13

    goto :goto_9

    :catchall_6
    move-exception v0

    move v9, v7

    :goto_8
    move-object v8, v2

    goto :goto_7

    :catchall_7
    move-exception v0

    move v9, v7

    move-object/from16 v13, v22

    goto :goto_8

    :goto_9
    if-nez v7, :cond_7

    invoke-virtual {v11}, Lcom/unity3d/ads/core/data/model/AdObject;->getAdPlayer()Lcom/unity3d/ads/adplayer/AdPlayer;

    move-result-object v2

    iget-object v5, v8, LYE1;->a:Ljava/lang/Object;

    const/4 v7, 0x0

    if-ne v2, v5, :cond_6

    invoke-virtual {v11, v7}, Lcom/unity3d/ads/core/data/model/AdObject;->setAdPlayer(Lcom/unity3d/ads/adplayer/AdPlayer;)V

    :cond_6
    sget-object v2, Lr91;->a:Lr91;

    new-instance v5, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$4;

    invoke-direct {v5, v8, v10, v7}, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$4;-><init>(LYE1;Lcom/unity3d/ads/adplayer/WebViewContainer;LyF;)V

    iput-object v0, v3, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$1;->L$0:Ljava/lang/Object;

    iput-object v7, v3, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$1;->L$1:Ljava/lang/Object;

    iput-object v7, v3, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$1;->L$2:Ljava/lang/Object;

    iput-object v7, v3, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$1;->L$3:Ljava/lang/Object;

    iput-object v7, v3, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$1;->L$4:Ljava/lang/Object;

    iput-object v7, v3, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$1;->L$5:Ljava/lang/Object;

    iput-object v7, v3, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$1;->L$6:Ljava/lang/Object;

    const/4 v6, 0x6

    iput v6, v3, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$1;->label:I

    invoke-static {v2, v5, v3}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v4, :cond_7

    :goto_a
    return-object v4

    :cond_7
    :goto_b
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
