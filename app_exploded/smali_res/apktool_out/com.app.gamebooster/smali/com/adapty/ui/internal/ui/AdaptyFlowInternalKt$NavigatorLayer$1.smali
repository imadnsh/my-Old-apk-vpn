.class final Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$NavigatorLayer$1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation runtime LdM;
    c = "com.adapty.ui.internal.ui.AdaptyFlowInternalKt$NavigatorLayer$1"
    f = "AdaptyFlowInternal.kt"
    l = {
        0x278
    }
    m = "invokeSuspend"
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt;->NavigatorLayer(Lcom/adapty/ui/internal/ui/VisibleNavigator;Lkotlin/jvm/functions/Function1;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$ScreenBundle;LXB;I)V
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
.field final synthetic $dispatch:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation
.end field

.field final synthetic $entry:Lcom/adapty/ui/internal/ui/NavigationEntry;

.field final synthetic $eventDispatcher:Lcom/adapty/ui/internal/ui/event/EventDispatcher;

.field final synthetic $hasAppeared$delegate:LV31;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LV31;"
        }
    .end annotation
.end field

.field final synthetic $navId:Ljava/lang/String;

.field final synthetic $onDidAppear:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/element/Action;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $onWillAppear:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/element/Action;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $totalDuration:J

.field label:I


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/ui/event/EventDispatcher;Lcom/adapty/ui/internal/ui/NavigationEntry;Ljava/util/List;Lkotlin/jvm/functions/Function1;JLjava/lang/String;Ljava/util/List;LV31;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/ui/event/EventDispatcher;",
            "Lcom/adapty/ui/internal/ui/NavigationEntry;",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/element/Action;",
            ">;",
            "Lkotlin/jvm/functions/Function1;",
            "J",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/element/Action;",
            ">;",
            "LV31;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$NavigatorLayer$1;->$eventDispatcher:Lcom/adapty/ui/internal/ui/event/EventDispatcher;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$NavigatorLayer$1;->$entry:Lcom/adapty/ui/internal/ui/NavigationEntry;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$NavigatorLayer$1;->$onWillAppear:Ljava/util/List;

    iput-object p4, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$NavigatorLayer$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    iput-wide p5, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$NavigatorLayer$1;->$totalDuration:J

    iput-object p7, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$NavigatorLayer$1;->$navId:Ljava/lang/String;

    iput-object p8, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$NavigatorLayer$1;->$onDidAppear:Ljava/util/List;

    iput-object p9, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$NavigatorLayer$1;->$hasAppeared$delegate:LV31;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p10}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "LyF;",
            ")",
            "LyF;"
        }
    .end annotation

    new-instance v0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$NavigatorLayer$1;

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$NavigatorLayer$1;->$eventDispatcher:Lcom/adapty/ui/internal/ui/event/EventDispatcher;

    iget-object v2, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$NavigatorLayer$1;->$entry:Lcom/adapty/ui/internal/ui/NavigationEntry;

    iget-object v3, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$NavigatorLayer$1;->$onWillAppear:Ljava/util/List;

    iget-object v4, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$NavigatorLayer$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    iget-wide v5, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$NavigatorLayer$1;->$totalDuration:J

    iget-object v7, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$NavigatorLayer$1;->$navId:Ljava/lang/String;

    iget-object v8, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$NavigatorLayer$1;->$onDidAppear:Ljava/util/List;

    iget-object v9, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$NavigatorLayer$1;->$hasAppeared$delegate:LV31;

    move-object v10, p2

    invoke-direct/range {v0 .. v10}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$NavigatorLayer$1;-><init>(Lcom/adapty/ui/internal/ui/event/EventDispatcher;Lcom/adapty/ui/internal/ui/NavigationEntry;Ljava/util/List;Lkotlin/jvm/functions/Function1;JLjava/lang/String;Ljava/util/List;LV31;LyF;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$NavigatorLayer$1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$NavigatorLayer$1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$NavigatorLayer$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$NavigatorLayer$1;->invoke(LSG;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$NavigatorLayer$1;->label:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object v3, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$NavigatorLayer$1;->$eventDispatcher:Lcom/adapty/ui/internal/ui/event/EventDispatcher;

    sget-object v4, Lcom/adapty/ui/internal/ui/event/LifecyclePhase;->WILL_APPEAR:Lcom/adapty/ui/internal/ui/event/LifecyclePhase;

    iget-object p1, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$NavigatorLayer$1;->$entry:Lcom/adapty/ui/internal/ui/NavigationEntry;

    invoke-virtual {p1}, Lcom/adapty/ui/internal/ui/NavigationEntry;->getScreenInstanceId()Ljava/lang/String;

    move-result-object v5

    iget-object p1, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$NavigatorLayer$1;->$entry:Lcom/adapty/ui/internal/ui/NavigationEntry;

    invoke-virtual {p1}, Lcom/adapty/ui/internal/ui/NavigationEntry;->getTransitionId()Ljava/lang/String;

    move-result-object v6

    iget-object p1, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$NavigatorLayer$1;->$entry:Lcom/adapty/ui/internal/ui/NavigationEntry;

    invoke-virtual {p1}, Lcom/adapty/ui/internal/ui/NavigationEntry;->getEpoch()J

    move-result-wide v7

    invoke-virtual/range {v3 .. v8}, Lcom/adapty/ui/internal/ui/event/EventDispatcher;->publishLifecycle(Lcom/adapty/ui/internal/ui/event/LifecyclePhase;Ljava/lang/String;Ljava/lang/String;J)V

    iget-object p1, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$NavigatorLayer$1;->$onWillAppear:Ljava/util/List;

    check-cast p1, Ljava/util/Collection;

    if-eqz p1, :cond_3

    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    move-result p1

    if-eqz p1, :cond_2

    goto :goto_0

    :cond_2
    iget-object p1, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$NavigatorLayer$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    new-instance v1, Lcom/adapty/ui/internal/store/Message$ActionsRequested;

    iget-object v3, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$NavigatorLayer$1;->$onWillAppear:Ljava/util/List;

    iget-object v4, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$NavigatorLayer$1;->$entry:Lcom/adapty/ui/internal/ui/NavigationEntry;

    invoke-direct {v1, v3, v4}, Lcom/adapty/ui/internal/store/Message$ActionsRequested;-><init>(Ljava/util/List;Lcom/adapty/ui/internal/ui/NavigationEntry;)V

    invoke-interface {p1, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_3
    :goto_0
    iget-wide v3, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$NavigatorLayer$1;->$totalDuration:J

    const-wide/16 v5, 0x0

    cmp-long p1, v3, v5

    if-lez p1, :cond_4

    iput v2, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$NavigatorLayer$1;->label:I

    invoke-static {v3, v4, p0}, LFB1;->Y(JLyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_4

    return-object v0

    :cond_4
    :goto_1
    iget-object p1, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$NavigatorLayer$1;->$hasAppeared$delegate:LV31;

    invoke-static {p1, v2}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt;->access$NavigatorLayer$lambda$17(LV31;Z)V

    iget-object p1, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$NavigatorLayer$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    new-instance v0, Lcom/adapty/ui/internal/store/Message$NavigatorAppeared;

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$NavigatorLayer$1;->$navId:Ljava/lang/String;

    invoke-direct {v0, v1}, Lcom/adapty/ui/internal/store/Message$NavigatorAppeared;-><init>(Ljava/lang/String;)V

    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v2, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$NavigatorLayer$1;->$eventDispatcher:Lcom/adapty/ui/internal/ui/event/EventDispatcher;

    sget-object v3, Lcom/adapty/ui/internal/ui/event/LifecyclePhase;->DID_APPEAR:Lcom/adapty/ui/internal/ui/event/LifecyclePhase;

    iget-object p1, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$NavigatorLayer$1;->$entry:Lcom/adapty/ui/internal/ui/NavigationEntry;

    invoke-virtual {p1}, Lcom/adapty/ui/internal/ui/NavigationEntry;->getScreenInstanceId()Ljava/lang/String;

    move-result-object v4

    iget-object p1, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$NavigatorLayer$1;->$entry:Lcom/adapty/ui/internal/ui/NavigationEntry;

    invoke-virtual {p1}, Lcom/adapty/ui/internal/ui/NavigationEntry;->getTransitionId()Ljava/lang/String;

    move-result-object v5

    iget-object p1, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$NavigatorLayer$1;->$entry:Lcom/adapty/ui/internal/ui/NavigationEntry;

    invoke-virtual {p1}, Lcom/adapty/ui/internal/ui/NavigationEntry;->getEpoch()J

    move-result-wide v6

    invoke-virtual/range {v2 .. v7}, Lcom/adapty/ui/internal/ui/event/EventDispatcher;->publishLifecycle(Lcom/adapty/ui/internal/ui/event/LifecyclePhase;Ljava/lang/String;Ljava/lang/String;J)V

    iget-object p1, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$NavigatorLayer$1;->$onDidAppear:Ljava/util/List;

    check-cast p1, Ljava/util/Collection;

    if-eqz p1, :cond_6

    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    move-result p1

    if-eqz p1, :cond_5

    goto :goto_2

    :cond_5
    iget-object p1, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$NavigatorLayer$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    new-instance v0, Lcom/adapty/ui/internal/store/Message$ActionsRequested;

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$NavigatorLayer$1;->$onDidAppear:Ljava/util/List;

    iget-object v2, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$NavigatorLayer$1;->$entry:Lcom/adapty/ui/internal/ui/NavigationEntry;

    invoke-direct {v0, v1, v2}, Lcom/adapty/ui/internal/store/Message$ActionsRequested;-><init>(Ljava/util/List;Lcom/adapty/ui/internal/ui/NavigationEntry;)V

    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_6
    :goto_2
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
