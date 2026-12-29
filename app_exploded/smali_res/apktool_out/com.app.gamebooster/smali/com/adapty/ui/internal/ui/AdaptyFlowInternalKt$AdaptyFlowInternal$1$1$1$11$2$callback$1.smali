.class public final Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$2$callback$1;
.super LMd1;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$2;->invoke(LPU;)LOU;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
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
.field final synthetic $backDispatcher:LUd1;

.field final synthetic $dispatch:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation
.end field

.field final synthetic $navigatorConfigs:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $viewConfig:Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

.field final synthetic $viewModel:Lcom/adapty/ui/internal/ui/FlowViewModel;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/ui/FlowViewModel;LUd1;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Ljava/util/Map;Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/ui/FlowViewModel;",
            "LUd1;",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;",
            ">;",
            "Lkotlin/jvm/functions/Function1;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$2$callback$1;->$viewModel:Lcom/adapty/ui/internal/ui/FlowViewModel;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$2$callback$1;->$backDispatcher:LUd1;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$2$callback$1;->$viewConfig:Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    iput-object p4, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$2$callback$1;->$navigatorConfigs:Ljava/util/Map;

    iput-object p5, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$2$callback$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LMd1;-><init>(Z)V

    return-void
.end method


# virtual methods
.method public handleOnBackPressed()V
    .locals 10

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$2$callback$1;->$viewModel:Lcom/adapty/ui/internal/ui/FlowViewModel;

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/FlowViewModel;->isNotifyingClose()Z

    move-result v0

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-eqz v0, :cond_1

    invoke-virtual {p0, v1}, LMd1;->setEnabled(Z)V

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$2$callback$1;->$backDispatcher:LUd1;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, LUd1;->d()V

    :cond_0
    invoke-virtual {p0, v2}, LMd1;->setEnabled(Z)V

    return-void

    :cond_1
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$2$callback$1;->$viewModel:Lcom/adapty/ui/internal/ui/FlowViewModel;

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/FlowViewModel;->getState()Lcom/adapty/ui/internal/store/FlowState;

    move-result-object v0

    const/4 v3, 0x0

    if-eqz v0, :cond_9

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/FlowState;->getNavigation()Lcom/adapty/ui/internal/store/NavigationState;

    move-result-object v0

    if-eqz v0, :cond_9

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/NavigationState;->getEntries()Ljava/util/Map;

    move-result-object v0

    if-eqz v0, :cond_9

    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v0

    if-eqz v0, :cond_9

    check-cast v0, Ljava/lang/Iterable;

    iget-object v4, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$2$callback$1;->$navigatorConfigs:Ljava/util/Map;

    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_2
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_4

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/util/Map$Entry;

    invoke-interface {v6}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    invoke-interface {v6}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lcom/adapty/ui/internal/ui/NavigationEntry;

    invoke-interface {v4, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;

    if-eqz v8, :cond_3

    new-instance v9, LUe2;

    invoke-direct {v9, v7, v8, v6}, LUe2;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    move-object v9, v3

    :goto_1
    if-eqz v9, :cond_2

    invoke-interface {v5, v9}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_4
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-nez v4, :cond_5

    goto :goto_2

    :cond_5
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-nez v4, :cond_6

    goto :goto_2

    :cond_6
    move-object v4, v3

    check-cast v4, LUe2;

    iget-object v4, v4, LUe2;->b:Ljava/lang/Object;

    check-cast v4, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;

    invoke-virtual {v4}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;->getOrder()I

    move-result v4

    :cond_7
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    move-object v6, v5

    check-cast v6, LUe2;

    iget-object v6, v6, LUe2;->b:Ljava/lang/Object;

    check-cast v6, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;

    invoke-virtual {v6}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;->getOrder()I

    move-result v6

    if-ge v4, v6, :cond_8

    move-object v3, v5

    move v4, v6

    :cond_8
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-nez v5, :cond_7

    :goto_2
    check-cast v3, LUe2;

    :cond_9
    if-eqz v3, :cond_d

    iget-object v0, v3, LUe2;->a:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    iget-object v4, v3, LUe2;->b:Ljava/lang/Object;

    check-cast v4, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;

    iget-object v3, v3, LUe2;->c:Ljava/lang/Object;

    check-cast v3, Lcom/adapty/ui/internal/ui/NavigationEntry;

    iget-object v5, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$2$callback$1;->$viewConfig:Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    invoke-virtual {v5}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->getScreens$adapty_ui_release()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$ScreenBundle;

    move-result-object v5

    invoke-virtual {v5}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$ScreenBundle;->getScreens()Ljava/util/Map;

    move-result-object v5

    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/NavigationEntry;->getScreenType()Ljava/lang/String;

    move-result-object v3

    invoke-interface {v5, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen;

    if-eqz v3, :cond_a

    invoke-virtual {v3}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen;->getOnSystemBack$adapty_ui_release()Ljava/util/List;

    move-result-object v3

    if-nez v3, :cond_b

    :cond_a
    invoke-virtual {v4}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;->getOnSystemBack()Ljava/util/List;

    move-result-object v3

    :cond_b
    if-eqz v3, :cond_d

    invoke-virtual {p0, v1}, LMd1;->setEnabled(Z)V

    check-cast v3, Ljava/lang/Iterable;

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$2$callback$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_3
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_c

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/adapty/ui/internal/ui/element/Action;

    invoke-static {v4, v0}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt;->access$backActionToMessage(Lcom/adapty/ui/internal/ui/element/Action;Ljava/lang/String;)Lcom/adapty/ui/internal/store/Message;

    move-result-object v4

    invoke-interface {v1, v4}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_3

    :cond_c
    invoke-virtual {p0, v2}, LMd1;->setEnabled(Z)V

    return-void

    :cond_d
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$2$callback$1;->$viewModel:Lcom/adapty/ui/internal/ui/FlowViewModel;

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/FlowViewModel;->getContextAwareListener$adapty_ui_release()Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;

    move-result-object v0

    if-eqz v0, :cond_e

    invoke-virtual {v0}, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;->getContext()Landroid/content/Context;

    move-result-object v3

    invoke-virtual {v0, v3}, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;->onBackPressed(Landroid/content/Context;)Z

    move-result v0

    goto :goto_4

    :cond_e
    move v0, v2

    :goto_4
    if-nez v0, :cond_10

    invoke-virtual {p0, v1}, LMd1;->setEnabled(Z)V

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$2$callback$1;->$backDispatcher:LUd1;

    if-eqz v0, :cond_f

    invoke-virtual {v0}, LUd1;->d()V

    :cond_f
    invoke-virtual {p0, v2}, LMd1;->setEnabled(Z)V

    :cond_10
    return-void
.end method
