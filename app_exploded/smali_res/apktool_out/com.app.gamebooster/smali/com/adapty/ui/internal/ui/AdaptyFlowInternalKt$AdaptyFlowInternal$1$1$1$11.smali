.class final Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1;->invoke(Ljq;LXB;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LEI0;",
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

.field final synthetic $userArgs:Lcom/adapty/ui/internal/ui/UserArgs;

.field final synthetic $viewConfig:Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

.field final synthetic $viewModel:Lcom/adapty/ui/internal/ui/FlowViewModel;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/ui/FlowViewModel;Lkotlin/jvm/functions/Function1;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Lcom/adapty/ui/internal/ui/UserArgs;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/ui/FlowViewModel;",
            "Lkotlin/jvm/functions/Function1;",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration;",
            "Lcom/adapty/ui/internal/ui/UserArgs;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11;->$viewModel:Lcom/adapty/ui/internal/ui/FlowViewModel;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11;->$dispatch:Lkotlin/jvm/functions/Function1;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11;->$viewConfig:Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    iput-object p4, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11;->$userArgs:Lcom/adapty/ui/internal/ui/UserArgs;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method

.method public static final synthetic access$invoke$lambda$2(Ld02;)Ljava/util/Map;
    .locals 0

    invoke-static {p0}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11;->invoke$lambda$2(Ld02;)Ljava/util/Map;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$invoke$lambda$4(Ld02;)Ljava/util/Map;
    .locals 0

    invoke-static {p0}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11;->invoke$lambda$4(Ld02;)Ljava/util/Map;

    move-result-object p0

    return-object p0
.end method

.method private static final invoke$lambda$2(Ld02;)Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ld02;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/adapty/ui/internal/ui/NavigationEntry;",
            ">;"
        }
    .end annotation

    invoke-interface {p0}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/util/Map;

    return-object p0
.end method

.method private static final invoke$lambda$4(Ld02;)Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ld02;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/adapty/ui/internal/store/ClosingNavigator;",
            ">;"
        }
    .end annotation

    invoke-interface {p0}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/util/Map;

    return-object p0
.end method

.method private static final invoke$lambda$6(Ld02;)Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ld02;",
            ")",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/VisibleNavigator;",
            ">;"
        }
    .end annotation

    invoke-interface {p0}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/util/List;

    return-object p0
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11;->invoke(LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(LXB;I)V
    .locals 9

    and-int/lit8 p2, p2, 0xb

    const/4 v0, 0x2

    if-ne p2, v0, :cond_1

    .line 2
    move-object p2, p1

    check-cast p2, LfC;

    invoke-virtual {p2}, LfC;->A()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    .line 3
    :cond_0
    invoke-virtual {p2}, LfC;->R()V

    return-void

    .line 4
    :cond_1
    :goto_0
    sget-object p2, LP8;->b:LD02;

    .line 5
    check-cast p1, LfC;

    invoke-virtual {p1, p2}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v0

    .line 6
    check-cast v0, Landroid/content/Context;

    .line 7
    invoke-virtual {p1}, LfC;->L()Ljava/lang/Object;

    move-result-object v1

    .line 8
    sget-object v2, LWB;->a:LZ81;

    if-ne v1, v2, :cond_2

    .line 9
    invoke-static {p1}, LGz0;->H(LXB;)LSG;

    move-result-object v1

    .line 10
    invoke-virtual {p1, v1}, LfC;->j0(Ljava/lang/Object;)V

    .line 11
    :cond_2
    check-cast v1, LSG;

    .line 12
    iget-object v1, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11;->$viewModel:Lcom/adapty/ui/internal/ui/FlowViewModel;

    iget-object v3, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11;->$userArgs:Lcom/adapty/ui/internal/ui/UserArgs;

    .line 13
    invoke-virtual {p1, v1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v1

    .line 14
    invoke-virtual {p1}, LfC;->L()Ljava/lang/Object;

    move-result-object v4

    if-nez v1, :cond_3

    if-ne v4, v2, :cond_4

    .line 15
    :cond_3
    new-instance v4, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;

    .line 16
    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/UserArgs;->getEventListener$adapty_ui_release()Lcom/adapty/ui/listeners/AdaptyFlowEventListener;

    move-result-object v1

    .line 17
    new-instance v3, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$contextAwareListener$1$1;

    invoke-direct {v3, v0}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$contextAwareListener$1$1;-><init>(Landroid/content/Context;)V

    .line 18
    invoke-direct {v4, v1, v3}, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;-><init>(Lcom/adapty/ui/listeners/AdaptyFlowEventListener;Lte0;)V

    .line 19
    invoke-virtual {p1, v4}, LfC;->j0(Ljava/lang/Object;)V

    .line 20
    :cond_4
    check-cast v4, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;

    .line 21
    iget-object v1, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11;->$viewModel:Lcom/adapty/ui/internal/ui/FlowViewModel;

    invoke-virtual {v1, v4}, Lcom/adapty/ui/internal/ui/FlowViewModel;->setContextAwareListener(Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;)V

    .line 22
    iget-object v1, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11;->$viewModel:Lcom/adapty/ui/internal/ui/FlowViewModel;

    new-instance v3, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$1;

    invoke-direct {v3, v1, v0}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$1;-><init>(Lcom/adapty/ui/internal/ui/FlowViewModel;Landroid/content/Context;)V

    invoke-static {v1, v3, p1}, LGz0;->e(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;LXB;)V

    const/4 v0, 0x0

    .line 23
    invoke-static {p1, v0}, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt;->ForceAdjustResize(LXB;I)V

    .line 24
    iget-object v1, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11;->$viewModel:Lcom/adapty/ui/internal/ui/FlowViewModel;

    iget-object v3, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11;->$dispatch:Lkotlin/jvm/functions/Function1;

    const/16 v4, 0x8

    invoke-static {v1, v3, p1, v4}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt;->access$createActionHandler(Lcom/adapty/ui/internal/ui/FlowViewModel;Lkotlin/jvm/functions/Function1;LXB;I)V

    .line 25
    iget-object v1, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11;->$viewConfig:Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    invoke-virtual {v1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->getNavigators$adapty_ui_release()Ljava/util/Map;

    move-result-object v7

    .line 26
    iget-object v1, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11;->$viewModel:Lcom/adapty/ui/internal/ui/FlowViewModel;

    .line 27
    invoke-virtual {p1}, LfC;->L()Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v2, :cond_5

    .line 28
    new-instance v3, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$navEntries$2$1;

    invoke-direct {v3, v1}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$navEntries$2$1;-><init>(Lcom/adapty/ui/internal/ui/FlowViewModel;)V

    invoke-static {v3}, Lje0;->t(Lte0;)LrR;

    move-result-object v3

    .line 29
    invoke-virtual {p1, v3}, LfC;->j0(Ljava/lang/Object;)V

    .line 30
    :cond_5
    check-cast v3, Ld02;

    .line 31
    iget-object v1, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11;->$viewModel:Lcom/adapty/ui/internal/ui/FlowViewModel;

    .line 32
    invoke-virtual {p1}, LfC;->L()Ljava/lang/Object;

    move-result-object v4

    if-ne v4, v2, :cond_6

    .line 33
    new-instance v4, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$closingEntries$2$1;

    invoke-direct {v4, v1}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$closingEntries$2$1;-><init>(Lcom/adapty/ui/internal/ui/FlowViewModel;)V

    invoke-static {v4}, Lje0;->t(Lte0;)LrR;

    move-result-object v4

    .line 34
    invoke-virtual {p1, v4}, LfC;->j0(Ljava/lang/Object;)V

    .line 35
    :cond_6
    check-cast v4, Ld02;

    .line 36
    invoke-virtual {p1}, LfC;->L()Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v2, :cond_7

    .line 37
    new-instance v1, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$visibleNavigators$2$1;

    invoke-direct {v1, v3, v7, v4}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$visibleNavigators$2$1;-><init>(Ld02;Ljava/util/Map;Ld02;)V

    invoke-static {v1}, Lje0;->t(Lte0;)LrR;

    move-result-object v1

    .line 38
    invoke-virtual {p1, v1}, LfC;->j0(Ljava/lang/Object;)V

    .line 39
    :cond_7
    check-cast v1, Ld02;

    .line 40
    sget-object v2, LBQ0;->a:LYC;

    const v2, -0x7b43639d

    .line 41
    invoke-virtual {p1, v2}, LfC;->Z(I)V

    .line 42
    sget-object v2, LBQ0;->a:LYC;

    .line 43
    invoke-virtual {p1, v2}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v2

    .line 44
    check-cast v2, LVd1;

    const v3, 0x64249efd

    invoke-virtual {p1, v3}, LfC;->Z(I)V

    if-nez v2, :cond_8

    .line 45
    sget-object v2, LP8;->f:LD02;

    .line 46
    invoke-virtual {p1, v2}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/view/View;

    .line 47
    const-string v3, "<this>"

    invoke-static {v2, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 48
    sget-object v3, LLj1;->H:LLj1;

    invoke-static {v2, v3}, LuQ1;->m0(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)LpQ1;

    move-result-object v2

    .line 49
    sget-object v3, LLj1;->I:LLj1;

    invoke-static {v2, v3}, LuQ1;->p0(LpQ1;Lkotlin/jvm/functions/Function1;)LU70;

    move-result-object v2

    .line 50
    invoke-static {v2}, LuQ1;->j0(LpQ1;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LVd1;

    .line 51
    :cond_8
    invoke-virtual {p1, v0}, LfC;->p(Z)V

    const/4 v3, 0x0

    if-nez v2, :cond_b

    .line 52
    invoke-virtual {p1, p2}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Landroid/content/Context;

    .line 53
    :goto_1
    instance-of v2, p2, Landroid/content/ContextWrapper;

    if-eqz v2, :cond_a

    .line 54
    instance-of v2, p2, LVd1;

    if-eqz v2, :cond_9

    goto :goto_2

    .line 55
    :cond_9
    check-cast p2, Landroid/content/ContextWrapper;

    invoke-virtual {p2}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    move-result-object p2

    goto :goto_1

    :cond_a
    move-object p2, v3

    .line 56
    :goto_2
    move-object v2, p2

    check-cast v2, LVd1;

    .line 57
    :cond_b
    invoke-virtual {p1, v0}, LfC;->p(Z)V

    if-eqz v2, :cond_c

    .line 58
    invoke-interface {v2}, LVd1;->getOnBackPressedDispatcher()LUd1;

    move-result-object v3

    :cond_c
    move-object v4, v3

    .line 59
    iget-object v5, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11;->$viewModel:Lcom/adapty/ui/internal/ui/FlowViewModel;

    new-instance v3, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$2;

    iget-object v6, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11;->$viewConfig:Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    iget-object v8, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11;->$dispatch:Lkotlin/jvm/functions/Function1;

    invoke-direct/range {v3 .. v8}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$2;-><init>(LUd1;Lcom/adapty/ui/internal/ui/FlowViewModel;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Ljava/util/Map;Lkotlin/jvm/functions/Function1;)V

    invoke-static {v4, v5, v3, p1}, LGz0;->d(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;LXB;)V

    const p2, 0x2926495a

    invoke-virtual {p1, p2}, LfC;->Z(I)V

    .line 60
    invoke-static {v1}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11;->invoke$lambda$6(Ld02;)Ljava/util/List;

    move-result-object p2

    check-cast p2, Ljava/lang/Iterable;

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11;->$dispatch:Lkotlin/jvm/functions/Function1;

    iget-object v2, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11;->$viewConfig:Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    .line 61
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :goto_3
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_d

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/adapty/ui/internal/ui/VisibleNavigator;

    const v4, 0x156fc628

    .line 62
    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/VisibleNavigator;->getNavId()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {p1, v4, v5}, LfC;->V(ILjava/lang/Object;)V

    .line 63
    invoke-virtual {v2}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->getScreens$adapty_ui_release()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$ScreenBundle;

    move-result-object v4

    const/16 v5, 0x208

    .line 64
    invoke-static {v3, v1, v4, p1, v5}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt;->access$NavigatorLayer(Lcom/adapty/ui/internal/ui/VisibleNavigator;Lkotlin/jvm/functions/Function1;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$ScreenBundle;LXB;I)V

    .line 65
    invoke-virtual {p1, v0}, LfC;->p(Z)V

    goto :goto_3

    .line 66
    :cond_d
    invoke-virtual {p1, v0}, LfC;->p(Z)V

    .line 67
    new-instance p2, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$4;

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11;->$viewModel:Lcom/adapty/ui/internal/ui/FlowViewModel;

    invoke-direct {p2, v0}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$4;-><init>(Lcom/adapty/ui/internal/ui/FlowViewModel;)V

    new-instance v0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$5;

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11;->$viewModel:Lcom/adapty/ui/internal/ui/FlowViewModel;

    invoke-direct {v0, v1}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$5;-><init>(Lcom/adapty/ui/internal/ui/FlowViewModel;)V

    const/4 v1, 0x6

    sget-object v2, LTi2;->a:LTi2;

    invoke-static {v2, p2, v0, p1, v1}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt;->OnScreenLifecycle(Ljava/lang/Object;Lte0;Lte0;LXB;I)V

    return-void
.end method
