.class final Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$2;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation runtime LdM;
    c = "com.adapty.ui.internal.ui.element.ScreenHolderElement$toComposable$1$1$2"
    f = "ScreenHolderElement.kt"
    l = {}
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

.field final synthetic $navigatorConfig:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;

.field final synthetic $previousEntry$delegate:LV31;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LV31;"
        }
    .end annotation
.end field

.field final synthetic $screenBundle:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$ScreenBundle;

.field label:I


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/ui/event/EventDispatcher;Lcom/adapty/ui/internal/ui/NavigationEntry;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$ScreenBundle;LV31;Lkotlin/jvm/functions/Function1;LV31;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/ui/event/EventDispatcher;",
            "Lcom/adapty/ui/internal/ui/NavigationEntry;",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$ScreenBundle;",
            "LV31;",
            "Lkotlin/jvm/functions/Function1;",
            "LV31;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$2;->$eventDispatcher:Lcom/adapty/ui/internal/ui/event/EventDispatcher;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$2;->$capturedPrevEntry:Lcom/adapty/ui/internal/ui/NavigationEntry;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$2;->$navigatorConfig:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;

    iput-object p4, p0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$2;->$screenBundle:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$ScreenBundle;

    iput-object p5, p0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$2;->$currentEntry$delegate:LV31;

    iput-object p6, p0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$2;->$dispatch:Lkotlin/jvm/functions/Function1;

    iput-object p7, p0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$2;->$previousEntry$delegate:LV31;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p8}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "LyF;",
            ")",
            "LyF;"
        }
    .end annotation

    new-instance v0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$2;

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$2;->$eventDispatcher:Lcom/adapty/ui/internal/ui/event/EventDispatcher;

    iget-object v2, p0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$2;->$capturedPrevEntry:Lcom/adapty/ui/internal/ui/NavigationEntry;

    iget-object v3, p0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$2;->$navigatorConfig:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;

    iget-object v4, p0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$2;->$screenBundle:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$ScreenBundle;

    iget-object v5, p0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$2;->$currentEntry$delegate:LV31;

    iget-object v6, p0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$2;->$dispatch:Lkotlin/jvm/functions/Function1;

    iget-object v7, p0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$2;->$previousEntry$delegate:LV31;

    move-object v8, p2

    invoke-direct/range {v0 .. v8}, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$2;-><init>(Lcom/adapty/ui/internal/ui/event/EventDispatcher;Lcom/adapty/ui/internal/ui/NavigationEntry;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$ScreenBundle;LV31;Lkotlin/jvm/functions/Function1;LV31;LyF;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$2;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$2;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$2;->invoke(LSG;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    sget-object v0, LTG;->a:LTG;

    iget v0, p0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$2;->label:I

    if-nez v0, :cond_8

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$2;->$eventDispatcher:Lcom/adapty/ui/internal/ui/event/EventDispatcher;

    sget-object v2, Lcom/adapty/ui/internal/ui/event/LifecyclePhase;->WILL_DISAPPEAR:Lcom/adapty/ui/internal/ui/event/LifecyclePhase;

    iget-object p1, p0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$2;->$capturedPrevEntry:Lcom/adapty/ui/internal/ui/NavigationEntry;

    invoke-virtual {p1}, Lcom/adapty/ui/internal/ui/NavigationEntry;->getScreenInstanceId()Ljava/lang/String;

    move-result-object v3

    iget-object p1, p0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$2;->$capturedPrevEntry:Lcom/adapty/ui/internal/ui/NavigationEntry;

    invoke-virtual {p1}, Lcom/adapty/ui/internal/ui/NavigationEntry;->getTransitionId()Ljava/lang/String;

    move-result-object v4

    iget-object p1, p0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$2;->$capturedPrevEntry:Lcom/adapty/ui/internal/ui/NavigationEntry;

    invoke-virtual {p1}, Lcom/adapty/ui/internal/ui/NavigationEntry;->getEpoch()J

    move-result-wide v5

    invoke-virtual/range {v1 .. v6}, Lcom/adapty/ui/internal/ui/event/EventDispatcher;->publishLifecycle(Lcom/adapty/ui/internal/ui/event/LifecyclePhase;Ljava/lang/String;Ljava/lang/String;J)V

    iget-object v7, p0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$2;->$eventDispatcher:Lcom/adapty/ui/internal/ui/event/EventDispatcher;

    sget-object v8, Lcom/adapty/ui/internal/ui/event/LifecyclePhase;->WILL_APPEAR:Lcom/adapty/ui/internal/ui/event/LifecyclePhase;

    iget-object p1, p0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$2;->$currentEntry$delegate:LV31;

    invoke-static {p1}, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1;->access$invoke$lambda$4(LV31;)Lcom/adapty/ui/internal/ui/NavigationEntry;

    move-result-object p1

    invoke-virtual {p1}, Lcom/adapty/ui/internal/ui/NavigationEntry;->getScreenInstanceId()Ljava/lang/String;

    move-result-object v9

    iget-object p1, p0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$2;->$currentEntry$delegate:LV31;

    invoke-static {p1}, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1;->access$invoke$lambda$4(LV31;)Lcom/adapty/ui/internal/ui/NavigationEntry;

    move-result-object p1

    invoke-virtual {p1}, Lcom/adapty/ui/internal/ui/NavigationEntry;->getTransitionId()Ljava/lang/String;

    move-result-object v10

    iget-object p1, p0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$2;->$currentEntry$delegate:LV31;

    invoke-static {p1}, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1;->access$invoke$lambda$4(LV31;)Lcom/adapty/ui/internal/ui/NavigationEntry;

    move-result-object p1

    invoke-virtual {p1}, Lcom/adapty/ui/internal/ui/NavigationEntry;->getEpoch()J

    move-result-wide v11

    invoke-virtual/range {v7 .. v12}, Lcom/adapty/ui/internal/ui/event/EventDispatcher;->publishLifecycle(Lcom/adapty/ui/internal/ui/event/LifecyclePhase;Ljava/lang/String;Ljava/lang/String;J)V

    iget-object p1, p0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$2;->$navigatorConfig:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;

    const/4 v0, 0x0

    if-eqz p1, :cond_3

    sget-object v1, Lcom/adapty/ui/internal/ui/LifecycleEvent;->WILL_DISAPPEAR:Lcom/adapty/ui/internal/ui/LifecycleEvent;

    iget-object v2, p0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$2;->$capturedPrevEntry:Lcom/adapty/ui/internal/ui/NavigationEntry;

    iget-object v3, p0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$2;->$screenBundle:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$ScreenBundle;

    invoke-static {v1, v2, v3, p1}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt;->resolveScreenLifecycle(Lcom/adapty/ui/internal/ui/LifecycleEvent;Lcom/adapty/ui/internal/ui/NavigationEntry;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$ScreenBundle;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;)Ljava/util/List;

    move-result-object p1

    if-eqz p1, :cond_1

    move-object v1, p1

    check-cast v1, Ljava/util/Collection;

    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    move-object p1, v0

    :goto_0
    if-eqz p1, :cond_1

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$2;->$dispatch:Lkotlin/jvm/functions/Function1;

    iget-object v2, p0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$2;->$capturedPrevEntry:Lcom/adapty/ui/internal/ui/NavigationEntry;

    new-instance v3, Lcom/adapty/ui/internal/store/Message$ActionsRequested;

    invoke-direct {v3, p1, v2}, Lcom/adapty/ui/internal/store/Message$ActionsRequested;-><init>(Ljava/util/List;Lcom/adapty/ui/internal/ui/NavigationEntry;)V

    invoke-interface {v1, v3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1
    sget-object p1, Lcom/adapty/ui/internal/ui/LifecycleEvent;->WILL_APPEAR:Lcom/adapty/ui/internal/ui/LifecycleEvent;

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$2;->$currentEntry$delegate:LV31;

    invoke-static {v1}, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1;->access$invoke$lambda$4(LV31;)Lcom/adapty/ui/internal/ui/NavigationEntry;

    move-result-object v1

    iget-object v2, p0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$2;->$screenBundle:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$ScreenBundle;

    iget-object v3, p0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$2;->$navigatorConfig:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;

    invoke-static {p1, v1, v2, v3}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt;->resolveScreenLifecycle(Lcom/adapty/ui/internal/ui/LifecycleEvent;Lcom/adapty/ui/internal/ui/NavigationEntry;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$ScreenBundle;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;)Ljava/util/List;

    move-result-object p1

    if-eqz p1, :cond_3

    move-object v1, p1

    check-cast v1, Ljava/util/Collection;

    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_2

    goto :goto_1

    :cond_2
    move-object p1, v0

    :goto_1
    if-eqz p1, :cond_3

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$2;->$dispatch:Lkotlin/jvm/functions/Function1;

    iget-object v2, p0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$2;->$currentEntry$delegate:LV31;

    new-instance v3, Lcom/adapty/ui/internal/store/Message$ActionsRequested;

    invoke-static {v2}, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1;->access$invoke$lambda$4(LV31;)Lcom/adapty/ui/internal/ui/NavigationEntry;

    move-result-object v2

    invoke-direct {v3, p1, v2}, Lcom/adapty/ui/internal/store/Message$ActionsRequested;-><init>(Ljava/util/List;Lcom/adapty/ui/internal/ui/NavigationEntry;)V

    invoke-interface {v1, v3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_3
    iget-object v4, p0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$2;->$eventDispatcher:Lcom/adapty/ui/internal/ui/event/EventDispatcher;

    sget-object v5, Lcom/adapty/ui/internal/ui/event/LifecyclePhase;->DID_DISAPPEAR:Lcom/adapty/ui/internal/ui/event/LifecyclePhase;

    iget-object p1, p0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$2;->$capturedPrevEntry:Lcom/adapty/ui/internal/ui/NavigationEntry;

    invoke-virtual {p1}, Lcom/adapty/ui/internal/ui/NavigationEntry;->getScreenInstanceId()Ljava/lang/String;

    move-result-object v6

    iget-object p1, p0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$2;->$capturedPrevEntry:Lcom/adapty/ui/internal/ui/NavigationEntry;

    invoke-virtual {p1}, Lcom/adapty/ui/internal/ui/NavigationEntry;->getTransitionId()Ljava/lang/String;

    move-result-object v7

    iget-object p1, p0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$2;->$capturedPrevEntry:Lcom/adapty/ui/internal/ui/NavigationEntry;

    invoke-virtual {p1}, Lcom/adapty/ui/internal/ui/NavigationEntry;->getEpoch()J

    move-result-wide v8

    invoke-virtual/range {v4 .. v9}, Lcom/adapty/ui/internal/ui/event/EventDispatcher;->publishLifecycle(Lcom/adapty/ui/internal/ui/event/LifecyclePhase;Ljava/lang/String;Ljava/lang/String;J)V

    iget-object p1, p0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$2;->$navigatorConfig:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;

    if-eqz p1, :cond_5

    sget-object v1, Lcom/adapty/ui/internal/ui/LifecycleEvent;->DID_DISAPPEAR:Lcom/adapty/ui/internal/ui/LifecycleEvent;

    iget-object v2, p0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$2;->$capturedPrevEntry:Lcom/adapty/ui/internal/ui/NavigationEntry;

    iget-object v3, p0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$2;->$screenBundle:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$ScreenBundle;

    invoke-static {v1, v2, v3, p1}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt;->resolveScreenLifecycle(Lcom/adapty/ui/internal/ui/LifecycleEvent;Lcom/adapty/ui/internal/ui/NavigationEntry;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$ScreenBundle;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;)Ljava/util/List;

    move-result-object p1

    if-eqz p1, :cond_5

    move-object v1, p1

    check-cast v1, Ljava/util/Collection;

    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_4

    goto :goto_2

    :cond_4
    move-object p1, v0

    :goto_2
    if-eqz p1, :cond_5

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$2;->$dispatch:Lkotlin/jvm/functions/Function1;

    iget-object v2, p0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$2;->$capturedPrevEntry:Lcom/adapty/ui/internal/ui/NavigationEntry;

    new-instance v3, Lcom/adapty/ui/internal/store/Message$ActionsRequested;

    invoke-direct {v3, p1, v2}, Lcom/adapty/ui/internal/store/Message$ActionsRequested;-><init>(Ljava/util/List;Lcom/adapty/ui/internal/ui/NavigationEntry;)V

    invoke-interface {v1, v3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_5
    iget-object v4, p0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$2;->$eventDispatcher:Lcom/adapty/ui/internal/ui/event/EventDispatcher;

    sget-object v5, Lcom/adapty/ui/internal/ui/event/LifecyclePhase;->DID_APPEAR:Lcom/adapty/ui/internal/ui/event/LifecyclePhase;

    iget-object p1, p0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$2;->$currentEntry$delegate:LV31;

    invoke-static {p1}, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1;->access$invoke$lambda$4(LV31;)Lcom/adapty/ui/internal/ui/NavigationEntry;

    move-result-object p1

    invoke-virtual {p1}, Lcom/adapty/ui/internal/ui/NavigationEntry;->getScreenInstanceId()Ljava/lang/String;

    move-result-object v6

    iget-object p1, p0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$2;->$currentEntry$delegate:LV31;

    invoke-static {p1}, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1;->access$invoke$lambda$4(LV31;)Lcom/adapty/ui/internal/ui/NavigationEntry;

    move-result-object p1

    invoke-virtual {p1}, Lcom/adapty/ui/internal/ui/NavigationEntry;->getTransitionId()Ljava/lang/String;

    move-result-object v7

    iget-object p1, p0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$2;->$currentEntry$delegate:LV31;

    invoke-static {p1}, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1;->access$invoke$lambda$4(LV31;)Lcom/adapty/ui/internal/ui/NavigationEntry;

    move-result-object p1

    invoke-virtual {p1}, Lcom/adapty/ui/internal/ui/NavigationEntry;->getEpoch()J

    move-result-wide v8

    invoke-virtual/range {v4 .. v9}, Lcom/adapty/ui/internal/ui/event/EventDispatcher;->publishLifecycle(Lcom/adapty/ui/internal/ui/event/LifecyclePhase;Ljava/lang/String;Ljava/lang/String;J)V

    iget-object p1, p0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$2;->$navigatorConfig:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;

    if-eqz p1, :cond_7

    sget-object p1, Lcom/adapty/ui/internal/ui/LifecycleEvent;->DID_APPEAR:Lcom/adapty/ui/internal/ui/LifecycleEvent;

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$2;->$currentEntry$delegate:LV31;

    invoke-static {v1}, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1;->access$invoke$lambda$4(LV31;)Lcom/adapty/ui/internal/ui/NavigationEntry;

    move-result-object v1

    iget-object v2, p0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$2;->$screenBundle:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$ScreenBundle;

    iget-object v3, p0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$2;->$navigatorConfig:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;

    invoke-static {p1, v1, v2, v3}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt;->resolveScreenLifecycle(Lcom/adapty/ui/internal/ui/LifecycleEvent;Lcom/adapty/ui/internal/ui/NavigationEntry;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$ScreenBundle;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;)Ljava/util/List;

    move-result-object p1

    if-eqz p1, :cond_7

    move-object v1, p1

    check-cast v1, Ljava/util/Collection;

    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_6

    goto :goto_3

    :cond_6
    move-object p1, v0

    :goto_3
    if-eqz p1, :cond_7

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$2;->$dispatch:Lkotlin/jvm/functions/Function1;

    iget-object v2, p0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$2;->$currentEntry$delegate:LV31;

    new-instance v3, Lcom/adapty/ui/internal/store/Message$ActionsRequested;

    invoke-static {v2}, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1;->access$invoke$lambda$4(LV31;)Lcom/adapty/ui/internal/ui/NavigationEntry;

    move-result-object v2

    invoke-direct {v3, p1, v2}, Lcom/adapty/ui/internal/store/Message$ActionsRequested;-><init>(Ljava/util/List;Lcom/adapty/ui/internal/ui/NavigationEntry;)V

    invoke-interface {v1, v3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_7
    iget-object p1, p0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$2;->$previousEntry$delegate:LV31;

    invoke-static {p1, v0}, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1;->access$invoke$lambda$2(LV31;Lcom/adapty/ui/internal/ui/NavigationEntry;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :cond_8
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
