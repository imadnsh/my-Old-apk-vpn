.class public final Lcom/adapty/ui/internal/store/ConfigState;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\"\n\u0002\u0010\u0008\n\u0002\u0008\u0002\u0008\u0080\u0008\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0008\u0010\u0008\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\u000c\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u00a2\u0006\u0002\u0010\u0016J\t\u0010*\u001a\u00020\u0003H\u00c6\u0003J\t\u0010+\u001a\u00020\u0015H\u00c6\u0003J\t\u0010,\u001a\u00020\u0005H\u00c6\u0003J\t\u0010-\u001a\u00020\u0007H\u00c6\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\tH\u00c6\u0003J\t\u0010/\u001a\u00020\u000bH\u00c6\u0003J\t\u00100\u001a\u00020\rH\u00c6\u0003J\t\u00101\u001a\u00020\u000fH\u00c6\u0003J\t\u00102\u001a\u00020\u0011H\u00c6\u0003J\t\u00103\u001a\u00020\u0013H\u00c6\u0003Jo\u00104\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0002\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00052\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00072\n\u0008\u0002\u0010\u0008\u001a\u0004\u0018\u00010\t2\u0008\u0008\u0002\u0010\n\u001a\u00020\u000b2\u0008\u0008\u0002\u0010\u000c\u001a\u00020\r2\u0008\u0008\u0002\u0010\u000e\u001a\u00020\u000f2\u0008\u0008\u0002\u0010\u0010\u001a\u00020\u00112\u0008\u0008\u0002\u0010\u0012\u001a\u00020\u00132\u0008\u0008\u0002\u0010\u0014\u001a\u00020\u0015H\u00c6\u0001J\u0013\u00105\u001a\u00020\u00052\u0008\u00106\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u00107\u001a\u000208H\u00d6\u0001J\t\u00109\u001a\u00020\u0007H\u00d6\u0001R\u0011\u0010\u000e\u001a\u00020\u000f\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0017\u0010\u0018R\u0011\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0019\u0010\u001aR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0004\u0010\u001bR\u0013\u0010\u0008\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u001c\u0010\u001dR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u001e\u0010\u001fR\u0011\u0010\u0014\u001a\u00020\u0015\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008 \u0010!R\u0011\u0010\u0010\u001a\u00020\u0011\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\"\u0010#R\u0011\u0010\u0012\u001a\u00020\u0013\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008$\u0010%R\u0011\u0010\u000c\u001a\u00020\r\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008&\u0010\'R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008(\u0010)\u00a8\u0006:"
    }
    d2 = {
        "Lcom/adapty/ui/internal/store/ConfigState;",
        "",
        "viewConfig",
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration;",
        "isObserverMode",
        "",
        "placementId",
        "",
        "observerModeHandler",
        "Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;",
        "eventListener",
        "Lcom/adapty/ui/listeners/AdaptyFlowEventListener;",
        "userInsets",
        "Lcom/adapty/ui/AdaptyFlowInsets;",
        "customAssets",
        "Lcom/adapty/ui/AdaptyCustomAssets;",
        "tagResolver",
        "Lcom/adapty/ui/listeners/AdaptyUiTagResolver;",
        "timerResolver",
        "Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;",
        "productLoadingFailureCallback",
        "Lcom/adapty/ui/internal/utils/ProductLoadingFailureCallback;",
        "(Lcom/adapty/ui/AdaptyUI$FlowConfiguration;ZLjava/lang/String;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;Lcom/adapty/ui/listeners/AdaptyFlowEventListener;Lcom/adapty/ui/AdaptyFlowInsets;Lcom/adapty/ui/AdaptyCustomAssets;Lcom/adapty/ui/listeners/AdaptyUiTagResolver;Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;Lcom/adapty/ui/internal/utils/ProductLoadingFailureCallback;)V",
        "getCustomAssets",
        "()Lcom/adapty/ui/AdaptyCustomAssets;",
        "getEventListener",
        "()Lcom/adapty/ui/listeners/AdaptyFlowEventListener;",
        "()Z",
        "getObserverModeHandler",
        "()Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;",
        "getPlacementId",
        "()Ljava/lang/String;",
        "getProductLoadingFailureCallback",
        "()Lcom/adapty/ui/internal/utils/ProductLoadingFailureCallback;",
        "getTagResolver",
        "()Lcom/adapty/ui/listeners/AdaptyUiTagResolver;",
        "getTimerResolver",
        "()Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;",
        "getUserInsets",
        "()Lcom/adapty/ui/AdaptyFlowInsets;",
        "getViewConfig",
        "()Lcom/adapty/ui/AdaptyUI$FlowConfiguration;",
        "component1",
        "component10",
        "component2",
        "component3",
        "component4",
        "component5",
        "component6",
        "component7",
        "component8",
        "component9",
        "copy",
        "equals",
        "other",
        "hashCode",
        "",
        "toString",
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
.field private final customAssets:Lcom/adapty/ui/AdaptyCustomAssets;

.field private final eventListener:Lcom/adapty/ui/listeners/AdaptyFlowEventListener;

.field private final isObserverMode:Z

.field private final observerModeHandler:Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;

.field private final placementId:Ljava/lang/String;

.field private final productLoadingFailureCallback:Lcom/adapty/ui/internal/utils/ProductLoadingFailureCallback;

.field private final tagResolver:Lcom/adapty/ui/listeners/AdaptyUiTagResolver;

.field private final timerResolver:Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;

.field private final userInsets:Lcom/adapty/ui/AdaptyFlowInsets;

.field private final viewConfig:Lcom/adapty/ui/AdaptyUI$FlowConfiguration;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration;ZLjava/lang/String;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;Lcom/adapty/ui/listeners/AdaptyFlowEventListener;Lcom/adapty/ui/AdaptyFlowInsets;Lcom/adapty/ui/AdaptyCustomAssets;Lcom/adapty/ui/listeners/AdaptyUiTagResolver;Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;Lcom/adapty/ui/internal/utils/ProductLoadingFailureCallback;)V
    .locals 1

    const-string v0, "viewConfig"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "placementId"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "eventListener"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "userInsets"

    invoke-static {p6, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "customAssets"

    invoke-static {p7, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "tagResolver"

    invoke-static {p8, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "timerResolver"

    invoke-static {p9, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "productLoadingFailureCallback"

    invoke-static {p10, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/ui/internal/store/ConfigState;->viewConfig:Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    iput-boolean p2, p0, Lcom/adapty/ui/internal/store/ConfigState;->isObserverMode:Z

    iput-object p3, p0, Lcom/adapty/ui/internal/store/ConfigState;->placementId:Ljava/lang/String;

    iput-object p4, p0, Lcom/adapty/ui/internal/store/ConfigState;->observerModeHandler:Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;

    iput-object p5, p0, Lcom/adapty/ui/internal/store/ConfigState;->eventListener:Lcom/adapty/ui/listeners/AdaptyFlowEventListener;

    iput-object p6, p0, Lcom/adapty/ui/internal/store/ConfigState;->userInsets:Lcom/adapty/ui/AdaptyFlowInsets;

    iput-object p7, p0, Lcom/adapty/ui/internal/store/ConfigState;->customAssets:Lcom/adapty/ui/AdaptyCustomAssets;

    iput-object p8, p0, Lcom/adapty/ui/internal/store/ConfigState;->tagResolver:Lcom/adapty/ui/listeners/AdaptyUiTagResolver;

    iput-object p9, p0, Lcom/adapty/ui/internal/store/ConfigState;->timerResolver:Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;

    iput-object p10, p0, Lcom/adapty/ui/internal/store/ConfigState;->productLoadingFailureCallback:Lcom/adapty/ui/internal/utils/ProductLoadingFailureCallback;

    return-void
.end method

.method public static synthetic copy$default(Lcom/adapty/ui/internal/store/ConfigState;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;ZLjava/lang/String;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;Lcom/adapty/ui/listeners/AdaptyFlowEventListener;Lcom/adapty/ui/AdaptyFlowInsets;Lcom/adapty/ui/AdaptyCustomAssets;Lcom/adapty/ui/listeners/AdaptyUiTagResolver;Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;Lcom/adapty/ui/internal/utils/ProductLoadingFailureCallback;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/ConfigState;
    .locals 0

    and-int/lit8 p12, p11, 0x1

    if-eqz p12, :cond_0

    iget-object p1, p0, Lcom/adapty/ui/internal/store/ConfigState;->viewConfig:Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    :cond_0
    and-int/lit8 p12, p11, 0x2

    if-eqz p12, :cond_1

    iget-boolean p2, p0, Lcom/adapty/ui/internal/store/ConfigState;->isObserverMode:Z

    :cond_1
    and-int/lit8 p12, p11, 0x4

    if-eqz p12, :cond_2

    iget-object p3, p0, Lcom/adapty/ui/internal/store/ConfigState;->placementId:Ljava/lang/String;

    :cond_2
    and-int/lit8 p12, p11, 0x8

    if-eqz p12, :cond_3

    iget-object p4, p0, Lcom/adapty/ui/internal/store/ConfigState;->observerModeHandler:Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;

    :cond_3
    and-int/lit8 p12, p11, 0x10

    if-eqz p12, :cond_4

    iget-object p5, p0, Lcom/adapty/ui/internal/store/ConfigState;->eventListener:Lcom/adapty/ui/listeners/AdaptyFlowEventListener;

    :cond_4
    and-int/lit8 p12, p11, 0x20

    if-eqz p12, :cond_5

    iget-object p6, p0, Lcom/adapty/ui/internal/store/ConfigState;->userInsets:Lcom/adapty/ui/AdaptyFlowInsets;

    :cond_5
    and-int/lit8 p12, p11, 0x40

    if-eqz p12, :cond_6

    iget-object p7, p0, Lcom/adapty/ui/internal/store/ConfigState;->customAssets:Lcom/adapty/ui/AdaptyCustomAssets;

    :cond_6
    and-int/lit16 p12, p11, 0x80

    if-eqz p12, :cond_7

    iget-object p8, p0, Lcom/adapty/ui/internal/store/ConfigState;->tagResolver:Lcom/adapty/ui/listeners/AdaptyUiTagResolver;

    :cond_7
    and-int/lit16 p12, p11, 0x100

    if-eqz p12, :cond_8

    iget-object p9, p0, Lcom/adapty/ui/internal/store/ConfigState;->timerResolver:Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;

    :cond_8
    and-int/lit16 p11, p11, 0x200

    if-eqz p11, :cond_9

    iget-object p10, p0, Lcom/adapty/ui/internal/store/ConfigState;->productLoadingFailureCallback:Lcom/adapty/ui/internal/utils/ProductLoadingFailureCallback;

    :cond_9
    move-object p11, p9

    move-object p12, p10

    move-object p9, p7

    move-object p10, p8

    move-object p7, p5

    move-object p8, p6

    move-object p5, p3

    move-object p6, p4

    move-object p3, p1

    move p4, p2

    move-object p2, p0

    invoke-virtual/range {p2 .. p12}, Lcom/adapty/ui/internal/store/ConfigState;->copy(Lcom/adapty/ui/AdaptyUI$FlowConfiguration;ZLjava/lang/String;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;Lcom/adapty/ui/listeners/AdaptyFlowEventListener;Lcom/adapty/ui/AdaptyFlowInsets;Lcom/adapty/ui/AdaptyCustomAssets;Lcom/adapty/ui/listeners/AdaptyUiTagResolver;Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;Lcom/adapty/ui/internal/utils/ProductLoadingFailureCallback;)Lcom/adapty/ui/internal/store/ConfigState;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final component1()Lcom/adapty/ui/AdaptyUI$FlowConfiguration;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/store/ConfigState;->viewConfig:Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    return-object v0
.end method

.method public final component10()Lcom/adapty/ui/internal/utils/ProductLoadingFailureCallback;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/store/ConfigState;->productLoadingFailureCallback:Lcom/adapty/ui/internal/utils/ProductLoadingFailureCallback;

    return-object v0
.end method

.method public final component2()Z
    .locals 1

    iget-boolean v0, p0, Lcom/adapty/ui/internal/store/ConfigState;->isObserverMode:Z

    return v0
.end method

.method public final component3()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/store/ConfigState;->placementId:Ljava/lang/String;

    return-object v0
.end method

.method public final component4()Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/store/ConfigState;->observerModeHandler:Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;

    return-object v0
.end method

.method public final component5()Lcom/adapty/ui/listeners/AdaptyFlowEventListener;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/store/ConfigState;->eventListener:Lcom/adapty/ui/listeners/AdaptyFlowEventListener;

    return-object v0
.end method

.method public final component6()Lcom/adapty/ui/AdaptyFlowInsets;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/store/ConfigState;->userInsets:Lcom/adapty/ui/AdaptyFlowInsets;

    return-object v0
.end method

.method public final component7()Lcom/adapty/ui/AdaptyCustomAssets;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/store/ConfigState;->customAssets:Lcom/adapty/ui/AdaptyCustomAssets;

    return-object v0
.end method

.method public final component8()Lcom/adapty/ui/listeners/AdaptyUiTagResolver;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/store/ConfigState;->tagResolver:Lcom/adapty/ui/listeners/AdaptyUiTagResolver;

    return-object v0
.end method

.method public final component9()Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/store/ConfigState;->timerResolver:Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;

    return-object v0
.end method

.method public final copy(Lcom/adapty/ui/AdaptyUI$FlowConfiguration;ZLjava/lang/String;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;Lcom/adapty/ui/listeners/AdaptyFlowEventListener;Lcom/adapty/ui/AdaptyFlowInsets;Lcom/adapty/ui/AdaptyCustomAssets;Lcom/adapty/ui/listeners/AdaptyUiTagResolver;Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;Lcom/adapty/ui/internal/utils/ProductLoadingFailureCallback;)Lcom/adapty/ui/internal/store/ConfigState;
    .locals 12

    const-string v0, "viewConfig"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "placementId"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "eventListener"

    move-object/from16 v6, p5

    invoke-static {v6, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "userInsets"

    move-object/from16 v7, p6

    invoke-static {v7, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "customAssets"

    move-object/from16 v8, p7

    invoke-static {v8, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "tagResolver"

    move-object/from16 v9, p8

    invoke-static {v9, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "timerResolver"

    move-object/from16 v10, p9

    invoke-static {v10, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "productLoadingFailureCallback"

    move-object/from16 v11, p10

    invoke-static {v11, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, Lcom/adapty/ui/internal/store/ConfigState;

    move-object v2, p1

    move v3, p2

    move-object v4, p3

    move-object/from16 v5, p4

    invoke-direct/range {v1 .. v11}, Lcom/adapty/ui/internal/store/ConfigState;-><init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration;ZLjava/lang/String;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;Lcom/adapty/ui/listeners/AdaptyFlowEventListener;Lcom/adapty/ui/AdaptyFlowInsets;Lcom/adapty/ui/AdaptyCustomAssets;Lcom/adapty/ui/listeners/AdaptyUiTagResolver;Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;Lcom/adapty/ui/internal/utils/ProductLoadingFailureCallback;)V

    return-object v1
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/adapty/ui/internal/store/ConfigState;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/adapty/ui/internal/store/ConfigState;

    iget-object v1, p0, Lcom/adapty/ui/internal/store/ConfigState;->viewConfig:Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    iget-object v3, p1, Lcom/adapty/ui/internal/store/ConfigState;->viewConfig:Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-boolean v1, p0, Lcom/adapty/ui/internal/store/ConfigState;->isObserverMode:Z

    iget-boolean v3, p1, Lcom/adapty/ui/internal/store/ConfigState;->isObserverMode:Z

    if-eq v1, v3, :cond_3

    return v2

    :cond_3
    iget-object v1, p0, Lcom/adapty/ui/internal/store/ConfigState;->placementId:Ljava/lang/String;

    iget-object v3, p1, Lcom/adapty/ui/internal/store/ConfigState;->placementId:Ljava/lang/String;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    return v2

    :cond_4
    iget-object v1, p0, Lcom/adapty/ui/internal/store/ConfigState;->observerModeHandler:Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;

    iget-object v3, p1, Lcom/adapty/ui/internal/store/ConfigState;->observerModeHandler:Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    return v2

    :cond_5
    iget-object v1, p0, Lcom/adapty/ui/internal/store/ConfigState;->eventListener:Lcom/adapty/ui/listeners/AdaptyFlowEventListener;

    iget-object v3, p1, Lcom/adapty/ui/internal/store/ConfigState;->eventListener:Lcom/adapty/ui/listeners/AdaptyFlowEventListener;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_6

    return v2

    :cond_6
    iget-object v1, p0, Lcom/adapty/ui/internal/store/ConfigState;->userInsets:Lcom/adapty/ui/AdaptyFlowInsets;

    iget-object v3, p1, Lcom/adapty/ui/internal/store/ConfigState;->userInsets:Lcom/adapty/ui/AdaptyFlowInsets;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_7

    return v2

    :cond_7
    iget-object v1, p0, Lcom/adapty/ui/internal/store/ConfigState;->customAssets:Lcom/adapty/ui/AdaptyCustomAssets;

    iget-object v3, p1, Lcom/adapty/ui/internal/store/ConfigState;->customAssets:Lcom/adapty/ui/AdaptyCustomAssets;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_8

    return v2

    :cond_8
    iget-object v1, p0, Lcom/adapty/ui/internal/store/ConfigState;->tagResolver:Lcom/adapty/ui/listeners/AdaptyUiTagResolver;

    iget-object v3, p1, Lcom/adapty/ui/internal/store/ConfigState;->tagResolver:Lcom/adapty/ui/listeners/AdaptyUiTagResolver;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_9

    return v2

    :cond_9
    iget-object v1, p0, Lcom/adapty/ui/internal/store/ConfigState;->timerResolver:Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;

    iget-object v3, p1, Lcom/adapty/ui/internal/store/ConfigState;->timerResolver:Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_a

    return v2

    :cond_a
    iget-object v1, p0, Lcom/adapty/ui/internal/store/ConfigState;->productLoadingFailureCallback:Lcom/adapty/ui/internal/utils/ProductLoadingFailureCallback;

    iget-object p1, p1, Lcom/adapty/ui/internal/store/ConfigState;->productLoadingFailureCallback:Lcom/adapty/ui/internal/utils/ProductLoadingFailureCallback;

    invoke-static {v1, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_b

    return v2

    :cond_b
    return v0
.end method

.method public final getCustomAssets()Lcom/adapty/ui/AdaptyCustomAssets;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/store/ConfigState;->customAssets:Lcom/adapty/ui/AdaptyCustomAssets;

    return-object v0
.end method

.method public final getEventListener()Lcom/adapty/ui/listeners/AdaptyFlowEventListener;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/store/ConfigState;->eventListener:Lcom/adapty/ui/listeners/AdaptyFlowEventListener;

    return-object v0
.end method

.method public final getObserverModeHandler()Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/store/ConfigState;->observerModeHandler:Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;

    return-object v0
.end method

.method public final getPlacementId()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/store/ConfigState;->placementId:Ljava/lang/String;

    return-object v0
.end method

.method public final getProductLoadingFailureCallback()Lcom/adapty/ui/internal/utils/ProductLoadingFailureCallback;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/store/ConfigState;->productLoadingFailureCallback:Lcom/adapty/ui/internal/utils/ProductLoadingFailureCallback;

    return-object v0
.end method

.method public final getTagResolver()Lcom/adapty/ui/listeners/AdaptyUiTagResolver;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/store/ConfigState;->tagResolver:Lcom/adapty/ui/listeners/AdaptyUiTagResolver;

    return-object v0
.end method

.method public final getTimerResolver()Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/store/ConfigState;->timerResolver:Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;

    return-object v0
.end method

.method public final getUserInsets()Lcom/adapty/ui/AdaptyFlowInsets;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/store/ConfigState;->userInsets:Lcom/adapty/ui/AdaptyFlowInsets;

    return-object v0
.end method

.method public final getViewConfig()Lcom/adapty/ui/AdaptyUI$FlowConfiguration;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/store/ConfigState;->viewConfig:Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    return-object v0
.end method

.method public hashCode()I
    .locals 3

    iget-object v0, p0, Lcom/adapty/ui/internal/store/ConfigState;->viewConfig:Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    const/16 v1, 0x1f

    mul-int/2addr v0, v1

    iget-boolean v2, p0, Lcom/adapty/ui/internal/store/ConfigState;->isObserverMode:Z

    if-eqz v2, :cond_0

    const/4 v2, 0x1

    :cond_0
    add-int/2addr v0, v2

    mul-int/2addr v0, v1

    iget-object v2, p0, Lcom/adapty/ui/internal/store/ConfigState;->placementId:Ljava/lang/String;

    invoke-static {v0, v1, v2}, Lt92;->c(IILjava/lang/String;)I

    move-result v0

    iget-object v2, p0, Lcom/adapty/ui/internal/store/ConfigState;->observerModeHandler:Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;

    if-nez v2, :cond_1

    const/4 v2, 0x0

    goto :goto_0

    :cond_1
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    move-result v2

    :goto_0
    add-int/2addr v0, v2

    mul-int/2addr v0, v1

    iget-object v2, p0, Lcom/adapty/ui/internal/store/ConfigState;->eventListener:Lcom/adapty/ui/listeners/AdaptyFlowEventListener;

    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    move-result v2

    add-int/2addr v2, v0

    mul-int/2addr v2, v1

    iget-object v0, p0, Lcom/adapty/ui/internal/store/ConfigState;->userInsets:Lcom/adapty/ui/AdaptyFlowInsets;

    invoke-virtual {v0}, Lcom/adapty/ui/AdaptyFlowInsets;->hashCode()I

    move-result v0

    add-int/2addr v0, v2

    mul-int/2addr v0, v1

    iget-object v2, p0, Lcom/adapty/ui/internal/store/ConfigState;->customAssets:Lcom/adapty/ui/AdaptyCustomAssets;

    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    move-result v2

    add-int/2addr v2, v0

    mul-int/2addr v2, v1

    iget-object v0, p0, Lcom/adapty/ui/internal/store/ConfigState;->tagResolver:Lcom/adapty/ui/listeners/AdaptyUiTagResolver;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    add-int/2addr v0, v2

    mul-int/2addr v0, v1

    iget-object v2, p0, Lcom/adapty/ui/internal/store/ConfigState;->timerResolver:Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;

    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    move-result v2

    add-int/2addr v2, v0

    mul-int/2addr v2, v1

    iget-object v0, p0, Lcom/adapty/ui/internal/store/ConfigState;->productLoadingFailureCallback:Lcom/adapty/ui/internal/utils/ProductLoadingFailureCallback;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    add-int/2addr v0, v2

    return v0
.end method

.method public final isObserverMode()Z
    .locals 1

    iget-boolean v0, p0, Lcom/adapty/ui/internal/store/ConfigState;->isObserverMode:Z

    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 12

    iget-object v0, p0, Lcom/adapty/ui/internal/store/ConfigState;->viewConfig:Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    iget-boolean v1, p0, Lcom/adapty/ui/internal/store/ConfigState;->isObserverMode:Z

    iget-object v2, p0, Lcom/adapty/ui/internal/store/ConfigState;->placementId:Ljava/lang/String;

    iget-object v3, p0, Lcom/adapty/ui/internal/store/ConfigState;->observerModeHandler:Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;

    iget-object v4, p0, Lcom/adapty/ui/internal/store/ConfigState;->eventListener:Lcom/adapty/ui/listeners/AdaptyFlowEventListener;

    iget-object v5, p0, Lcom/adapty/ui/internal/store/ConfigState;->userInsets:Lcom/adapty/ui/AdaptyFlowInsets;

    iget-object v6, p0, Lcom/adapty/ui/internal/store/ConfigState;->customAssets:Lcom/adapty/ui/AdaptyCustomAssets;

    iget-object v7, p0, Lcom/adapty/ui/internal/store/ConfigState;->tagResolver:Lcom/adapty/ui/listeners/AdaptyUiTagResolver;

    iget-object v8, p0, Lcom/adapty/ui/internal/store/ConfigState;->timerResolver:Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;

    iget-object v9, p0, Lcom/adapty/ui/internal/store/ConfigState;->productLoadingFailureCallback:Lcom/adapty/ui/internal/utils/ProductLoadingFailureCallback;

    new-instance v10, Ljava/lang/StringBuilder;

    const-string v11, "ConfigState(viewConfig="

    invoke-direct {v10, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v10, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", isObserverMode="

    invoke-virtual {v10, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v0, ", placementId="

    invoke-virtual {v10, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ", observerModeHandler="

    invoke-virtual {v10, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", eventListener="

    invoke-virtual {v10, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", userInsets="

    invoke-virtual {v10, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", customAssets="

    invoke-virtual {v10, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", tagResolver="

    invoke-virtual {v10, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", timerResolver="

    invoke-virtual {v10, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", productLoadingFailureCallback="

    invoke-virtual {v10, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ")"

    invoke-virtual {v10, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
