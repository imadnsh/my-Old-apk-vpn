.class final Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation runtime LdM;
    c = "com.adapty.ui.internal.ui.element.ScreenHolderElement$toComposable$1$1$1"
    f = "ScreenHolderElement.kt"
    l = {
        0x6a
    }
    m = "invokeSuspend"
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1;->invoke(LXB;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LP32;",
        "Lkotlin/jvm/functions/Function2;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic $capturedPrevEntry:Lcom/adapty/ui/internal/ui/NavigationEntry;

.field final synthetic $currentEntry$delegate:LV31;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LV31;"
        }
    .end annotation
.end field

.field final synthetic $dispatch:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation
.end field

.field final synthetic $eventDispatcher:Lcom/adapty/ui/internal/ui/event/EventDispatcher;

.field final synthetic $isTransitioning$delegate:LV31;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LV31;"
        }
    .end annotation
.end field

.field final synthetic $navigatorConfig:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;

.field final synthetic $previousEntry$delegate:LV31;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LV31;"
        }
    .end annotation
.end field

.field final synthetic $screenBundle:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$ScreenBundle;

.field final synthetic $totalDuration:J

.field label:I


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/ui/NavigationEntry;Lcom/adapty/ui/internal/ui/event/EventDispatcher;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$ScreenBundle;JLV31;Lkotlin/jvm/functions/Function1;LV31;LV31;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/ui/NavigationEntry;",
            "Lcom/adapty/ui/internal/ui/event/EventDispatcher;",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$ScreenBundle;",
            "J",
            "LV31;",
            "Lkotlin/jvm/functions/Function1;",
            "LV31;",
            "LV31;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$1;->$capturedPrevEntry:Lcom/adapty/ui/internal/ui/NavigationEntry;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$1;->$eventDispatcher:Lcom/adapty/ui/internal/ui/event/EventDispatcher;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$1;->$navigatorConfig:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;

    iput-object p4, p0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$1;->$screenBundle:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$ScreenBundle;

    iput-wide p5, p0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$1;->$totalDuration:J

    iput-object p7, p0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$1;->$currentEntry$delegate:LV31;

    iput-object p8, p0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    iput-object p9, p0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$1;->$isTransitioning$delegate:LV31;

    iput-object p10, p0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$1;->$previousEntry$delegate:LV31;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p11}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "LyF;",
            ")",
            "LyF;"
        }
    .end annotation

    new-instance v0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$1;

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$1;->$capturedPrevEntry:Lcom/adapty/ui/internal/ui/NavigationEntry;

    iget-object v2, p0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$1;->$eventDispatcher:Lcom/adapty/ui/internal/ui/event/EventDispatcher;

    iget-object v3, p0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$1;->$navigatorConfig:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;

    iget-object v4, p0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$1;->$screenBundle:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$ScreenBundle;

    iget-wide v5, p0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$1;->$totalDuration:J

    iget-object v7, p0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$1;->$currentEntry$delegate:LV31;

    iget-object v8, p0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    iget-object v9, p0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$1;->$isTransitioning$delegate:LV31;

    iget-object v10, p0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$1;->$previousEntry$delegate:LV31;

    move-object v11, p2

    invoke-direct/range {v0 .. v11}, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$1;-><init>(Lcom/adapty/ui/internal/ui/NavigationEntry;Lcom/adapty/ui/internal/ui/event/EventDispatcher;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$ScreenBundle;JLV31;Lkotlin/jvm/functions/Function1;LV31;LV31;LyF;)V

    return-object v0
.end method

.method public final invoke(LSG;LyF;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LSG;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$1;->invoke(LSG;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

    move-object/from16 v0, p0

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$1;->label:I

    const/4 v3, 0x1

    const/4 v4, 0x0

    if-eqz v2, :cond_1

    if-ne v2, v3, :cond_0

    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_2

    :cond_0
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_1
    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object v2, v0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$1;->$capturedPrevEntry:Lcom/adapty/ui/internal/ui/NavigationEntry;

    if-eqz v2, :cond_2

    iget-object v5, v0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$1;->$eventDispatcher:Lcom/adapty/ui/internal/ui/event/EventDispatcher;

    sget-object v6, Lcom/adapty/ui/internal/ui/event/LifecyclePhase;->WILL_DISAPPEAR:Lcom/adapty/ui/internal/ui/event/LifecyclePhase;

    invoke-virtual {v2}, Lcom/adapty/ui/internal/ui/NavigationEntry;->getScreenInstanceId()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v2}, Lcom/adapty/ui/internal/ui/NavigationEntry;->getTransitionId()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v2}, Lcom/adapty/ui/internal/ui/NavigationEntry;->getEpoch()J

    move-result-wide v9

    invoke-virtual/range {v5 .. v10}, Lcom/adapty/ui/internal/ui/event/EventDispatcher;->publishLifecycle(Lcom/adapty/ui/internal/ui/event/LifecyclePhase;Ljava/lang/String;Ljava/lang/String;J)V

    :cond_2
    iget-object v11, v0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$1;->$eventDispatcher:Lcom/adapty/ui/internal/ui/event/EventDispatcher;

    sget-object v12, Lcom/adapty/ui/internal/ui/event/LifecyclePhase;->WILL_APPEAR:Lcom/adapty/ui/internal/ui/event/LifecyclePhase;

    iget-object v2, v0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$1;->$currentEntry$delegate:LV31;

    invoke-static {v2}, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1;->access$invoke$lambda$4(LV31;)Lcom/adapty/ui/internal/ui/NavigationEntry;

    move-result-object v2

    invoke-virtual {v2}, Lcom/adapty/ui/internal/ui/NavigationEntry;->getScreenInstanceId()Ljava/lang/String;

    move-result-object v13

    iget-object v2, v0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$1;->$currentEntry$delegate:LV31;

    invoke-static {v2}, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1;->access$invoke$lambda$4(LV31;)Lcom/adapty/ui/internal/ui/NavigationEntry;

    move-result-object v2

    invoke-virtual {v2}, Lcom/adapty/ui/internal/ui/NavigationEntry;->getTransitionId()Ljava/lang/String;

    move-result-object v14

    iget-object v2, v0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$1;->$currentEntry$delegate:LV31;

    invoke-static {v2}, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1;->access$invoke$lambda$4(LV31;)Lcom/adapty/ui/internal/ui/NavigationEntry;

    move-result-object v2

    invoke-virtual {v2}, Lcom/adapty/ui/internal/ui/NavigationEntry;->getEpoch()J

    move-result-wide v15

    invoke-virtual/range {v11 .. v16}, Lcom/adapty/ui/internal/ui/event/EventDispatcher;->publishLifecycle(Lcom/adapty/ui/internal/ui/event/LifecyclePhase;Ljava/lang/String;Ljava/lang/String;J)V

    iget-object v2, v0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$1;->$navigatorConfig:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;

    if-eqz v2, :cond_6

    iget-object v5, v0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$1;->$capturedPrevEntry:Lcom/adapty/ui/internal/ui/NavigationEntry;

    if-eqz v5, :cond_4

    iget-object v6, v0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$1;->$screenBundle:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$ScreenBundle;

    iget-object v7, v0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    sget-object v8, Lcom/adapty/ui/internal/ui/LifecycleEvent;->WILL_DISAPPEAR:Lcom/adapty/ui/internal/ui/LifecycleEvent;

    invoke-static {v8, v5, v6, v2}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt;->resolveScreenLifecycle(Lcom/adapty/ui/internal/ui/LifecycleEvent;Lcom/adapty/ui/internal/ui/NavigationEntry;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$ScreenBundle;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;)Ljava/util/List;

    move-result-object v2

    if-eqz v2, :cond_4

    move-object v6, v2

    check-cast v6, Ljava/util/Collection;

    invoke-interface {v6}, Ljava/util/Collection;->isEmpty()Z

    move-result v6

    if-nez v6, :cond_3

    goto :goto_0

    :cond_3
    move-object v2, v4

    :goto_0
    if-eqz v2, :cond_4

    new-instance v6, Lcom/adapty/ui/internal/store/Message$ActionsRequested;

    invoke-direct {v6, v2, v5}, Lcom/adapty/ui/internal/store/Message$ActionsRequested;-><init>(Ljava/util/List;Lcom/adapty/ui/internal/ui/NavigationEntry;)V

    invoke-interface {v7, v6}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_4
    sget-object v2, Lcom/adapty/ui/internal/ui/LifecycleEvent;->WILL_APPEAR:Lcom/adapty/ui/internal/ui/LifecycleEvent;

    iget-object v5, v0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$1;->$currentEntry$delegate:LV31;

    invoke-static {v5}, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1;->access$invoke$lambda$4(LV31;)Lcom/adapty/ui/internal/ui/NavigationEntry;

    move-result-object v5

    iget-object v6, v0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$1;->$screenBundle:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$ScreenBundle;

    iget-object v7, v0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$1;->$navigatorConfig:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;

    invoke-static {v2, v5, v6, v7}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt;->resolveScreenLifecycle(Lcom/adapty/ui/internal/ui/LifecycleEvent;Lcom/adapty/ui/internal/ui/NavigationEntry;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$ScreenBundle;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;)Ljava/util/List;

    move-result-object v2

    if-eqz v2, :cond_6

    move-object v5, v2

    check-cast v5, Ljava/util/Collection;

    invoke-interface {v5}, Ljava/util/Collection;->isEmpty()Z

    move-result v5

    if-nez v5, :cond_5

    goto :goto_1

    :cond_5
    move-object v2, v4

    :goto_1
    if-eqz v2, :cond_6

    iget-object v5, v0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    iget-object v6, v0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$1;->$currentEntry$delegate:LV31;

    new-instance v7, Lcom/adapty/ui/internal/store/Message$ActionsRequested;

    invoke-static {v6}, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1;->access$invoke$lambda$4(LV31;)Lcom/adapty/ui/internal/ui/NavigationEntry;

    move-result-object v6

    invoke-direct {v7, v2, v6}, Lcom/adapty/ui/internal/store/Message$ActionsRequested;-><init>(Ljava/util/List;Lcom/adapty/ui/internal/ui/NavigationEntry;)V

    invoke-interface {v5, v7}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_6
    iget-wide v5, v0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$1;->$totalDuration:J

    const-wide/16 v7, 0x0

    cmp-long v2, v5, v7

    if-lez v2, :cond_7

    iput v3, v0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$1;->label:I

    invoke-static {v5, v6, v0}, LFB1;->Y(JLyF;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v1, :cond_7

    return-object v1

    :cond_7
    :goto_2
    iget-object v1, v0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$1;->$capturedPrevEntry:Lcom/adapty/ui/internal/ui/NavigationEntry;

    if-eqz v1, :cond_8

    iget-object v5, v0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$1;->$eventDispatcher:Lcom/adapty/ui/internal/ui/event/EventDispatcher;

    sget-object v6, Lcom/adapty/ui/internal/ui/event/LifecyclePhase;->DID_DISAPPEAR:Lcom/adapty/ui/internal/ui/event/LifecyclePhase;

    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/NavigationEntry;->getScreenInstanceId()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/NavigationEntry;->getTransitionId()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/NavigationEntry;->getEpoch()J

    move-result-wide v9

    invoke-virtual/range {v5 .. v10}, Lcom/adapty/ui/internal/ui/event/EventDispatcher;->publishLifecycle(Lcom/adapty/ui/internal/ui/event/LifecyclePhase;Ljava/lang/String;Ljava/lang/String;J)V

    :cond_8
    iget-object v11, v0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$1;->$eventDispatcher:Lcom/adapty/ui/internal/ui/event/EventDispatcher;

    sget-object v12, Lcom/adapty/ui/internal/ui/event/LifecyclePhase;->DID_APPEAR:Lcom/adapty/ui/internal/ui/event/LifecyclePhase;

    iget-object v1, v0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$1;->$currentEntry$delegate:LV31;

    invoke-static {v1}, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1;->access$invoke$lambda$4(LV31;)Lcom/adapty/ui/internal/ui/NavigationEntry;

    move-result-object v1

    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/NavigationEntry;->getScreenInstanceId()Ljava/lang/String;

    move-result-object v13

    iget-object v1, v0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$1;->$currentEntry$delegate:LV31;

    invoke-static {v1}, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1;->access$invoke$lambda$4(LV31;)Lcom/adapty/ui/internal/ui/NavigationEntry;

    move-result-object v1

    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/NavigationEntry;->getTransitionId()Ljava/lang/String;

    move-result-object v14

    iget-object v1, v0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$1;->$currentEntry$delegate:LV31;

    invoke-static {v1}, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1;->access$invoke$lambda$4(LV31;)Lcom/adapty/ui/internal/ui/NavigationEntry;

    move-result-object v1

    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/NavigationEntry;->getEpoch()J

    move-result-wide v15

    invoke-virtual/range {v11 .. v16}, Lcom/adapty/ui/internal/ui/event/EventDispatcher;->publishLifecycle(Lcom/adapty/ui/internal/ui/event/LifecyclePhase;Ljava/lang/String;Ljava/lang/String;J)V

    iget-object v1, v0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$1;->$navigatorConfig:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;

    if-eqz v1, :cond_c

    iget-object v2, v0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$1;->$capturedPrevEntry:Lcom/adapty/ui/internal/ui/NavigationEntry;

    if-eqz v2, :cond_a

    iget-object v3, v0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$1;->$screenBundle:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$ScreenBundle;

    iget-object v5, v0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    sget-object v6, Lcom/adapty/ui/internal/ui/LifecycleEvent;->DID_DISAPPEAR:Lcom/adapty/ui/internal/ui/LifecycleEvent;

    invoke-static {v6, v2, v3, v1}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt;->resolveScreenLifecycle(Lcom/adapty/ui/internal/ui/LifecycleEvent;Lcom/adapty/ui/internal/ui/NavigationEntry;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$ScreenBundle;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;)Ljava/util/List;

    move-result-object v1

    if-eqz v1, :cond_a

    move-object v3, v1

    check-cast v3, Ljava/util/Collection;

    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    move-result v3

    if-nez v3, :cond_9

    goto :goto_3

    :cond_9
    move-object v1, v4

    :goto_3
    if-eqz v1, :cond_a

    new-instance v3, Lcom/adapty/ui/internal/store/Message$ActionsRequested;

    invoke-direct {v3, v1, v2}, Lcom/adapty/ui/internal/store/Message$ActionsRequested;-><init>(Ljava/util/List;Lcom/adapty/ui/internal/ui/NavigationEntry;)V

    invoke-interface {v5, v3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_a
    sget-object v1, Lcom/adapty/ui/internal/ui/LifecycleEvent;->DID_APPEAR:Lcom/adapty/ui/internal/ui/LifecycleEvent;

    iget-object v2, v0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$1;->$currentEntry$delegate:LV31;

    invoke-static {v2}, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1;->access$invoke$lambda$4(LV31;)Lcom/adapty/ui/internal/ui/NavigationEntry;

    move-result-object v2

    iget-object v3, v0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$1;->$screenBundle:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$ScreenBundle;

    iget-object v5, v0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$1;->$navigatorConfig:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;

    invoke-static {v1, v2, v3, v5}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt;->resolveScreenLifecycle(Lcom/adapty/ui/internal/ui/LifecycleEvent;Lcom/adapty/ui/internal/ui/NavigationEntry;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$ScreenBundle;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;)Ljava/util/List;

    move-result-object v1

    if-eqz v1, :cond_c

    move-object v2, v1

    check-cast v2, Ljava/util/Collection;

    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_b

    goto :goto_4

    :cond_b
    move-object v1, v4

    :goto_4
    if-eqz v1, :cond_c

    iget-object v2, v0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    iget-object v3, v0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$1;->$currentEntry$delegate:LV31;

    new-instance v5, Lcom/adapty/ui/internal/store/Message$ActionsRequested;

    invoke-static {v3}, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1;->access$invoke$lambda$4(LV31;)Lcom/adapty/ui/internal/ui/NavigationEntry;

    move-result-object v3

    invoke-direct {v5, v1, v3}, Lcom/adapty/ui/internal/store/Message$ActionsRequested;-><init>(Ljava/util/List;Lcom/adapty/ui/internal/ui/NavigationEntry;)V

    invoke-interface {v2, v5}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_c
    iget-object v1, v0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$1;->$isTransitioning$delegate:LV31;

    const/4 v2, 0x0

    invoke-static {v1, v2}, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1;->access$invoke$lambda$8(LV31;Z)V

    iget-object v1, v0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$1;->$previousEntry$delegate:LV31;

    invoke-static {v1, v4}, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1;->access$invoke$lambda$2(LV31;Lcom/adapty/ui/internal/ui/NavigationEntry;)V

    sget-object v1, LTi2;->a:LTi2;

    return-object v1
.end method
