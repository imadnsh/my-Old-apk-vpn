.class public final Lcom/adapty/ui/AdaptyFlowScreenKt;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001ac\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0001\u001a\u00020\u00002\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00072\u0008\u0008\u0002\u0010\n\u001a\u00020\t2\u0008\u0008\u0002\u0010\u000c\u001a\u00020\u000b2\u0008\u0008\u0002\u0010\u000e\u001a\u00020\r2\n\u0008\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0007\u00a2\u0006\u0004\u0008\u0012\u0010\u0013\u00a8\u0006\u0014"
    }
    d2 = {
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration;",
        "flowConfiguration",
        "",
        "Lcom/adapty/models/AdaptyPaywallProduct;",
        "products",
        "Lcom/adapty/ui/listeners/AdaptyFlowEventListener;",
        "eventListener",
        "Lcom/adapty/ui/AdaptyFlowInsets;",
        "insets",
        "Lcom/adapty/ui/AdaptyCustomAssets;",
        "customAssets",
        "Lcom/adapty/ui/listeners/AdaptyUiTagResolver;",
        "tagResolver",
        "Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;",
        "timerResolver",
        "Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;",
        "observerModeHandler",
        "LTi2;",
        "AdaptyFlowScreen",
        "(Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Ljava/util/List;Lcom/adapty/ui/listeners/AdaptyFlowEventListener;Lcom/adapty/ui/AdaptyFlowInsets;Lcom/adapty/ui/AdaptyCustomAssets;Lcom/adapty/ui/listeners/AdaptyUiTagResolver;Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;LXB;II)V",
        "adapty-ui_release"
    }
    k = 0x2
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static final AdaptyFlowScreen(Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Ljava/util/List;Lcom/adapty/ui/listeners/AdaptyFlowEventListener;Lcom/adapty/ui/AdaptyFlowInsets;Lcom/adapty/ui/AdaptyCustomAssets;Lcom/adapty/ui/listeners/AdaptyUiTagResolver;Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;LXB;II)V
    .locals 15
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration;",
            "Ljava/util/List<",
            "Lcom/adapty/models/AdaptyPaywallProduct;",
            ">;",
            "Lcom/adapty/ui/listeners/AdaptyFlowEventListener;",
            "Lcom/adapty/ui/AdaptyFlowInsets;",
            "Lcom/adapty/ui/AdaptyCustomAssets;",
            "Lcom/adapty/ui/listeners/AdaptyUiTagResolver;",
            "Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;",
            "Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;",
            "LXB;",
            "II)V"
        }
    .end annotation

    move/from16 v10, p10

    const-string v0, "flowConfiguration"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "eventListener"

    move-object/from16 v3, p2

    invoke-static {v3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    move-object/from16 v0, p8

    check-cast v0, LfC;

    const v1, 0x2f2dfc18

    invoke-virtual {v0, v1}, LfC;->a0(I)LfC;

    and-int/lit8 v1, v10, 0x8

    if-eqz v1, :cond_0

    sget-object v1, Lcom/adapty/ui/AdaptyFlowInsets;->Unspecified:Lcom/adapty/ui/AdaptyFlowInsets;

    move-object v4, v1

    goto :goto_0

    :cond_0
    move-object/from16 v4, p3

    :goto_0
    and-int/lit8 v1, v10, 0x10

    if-eqz v1, :cond_1

    sget-object v1, Lcom/adapty/ui/AdaptyCustomAssets;->Empty:Lcom/adapty/ui/AdaptyCustomAssets;

    move-object v5, v1

    goto :goto_1

    :cond_1
    move-object/from16 v5, p4

    :goto_1
    and-int/lit8 v1, v10, 0x20

    if-eqz v1, :cond_2

    sget-object v1, Lcom/adapty/ui/listeners/AdaptyUiTagResolver;->Default:Lcom/adapty/ui/listeners/AdaptyUiTagResolver;

    move-object v6, v1

    goto :goto_2

    :cond_2
    move-object/from16 v6, p5

    :goto_2
    and-int/lit8 v1, v10, 0x40

    if-eqz v1, :cond_3

    sget-object v1, Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;->Default:Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;

    move-object v7, v1

    goto :goto_3

    :cond_3
    move-object/from16 v7, p6

    :goto_3
    and-int/lit16 v1, v10, 0x80

    if-eqz v1, :cond_4

    const/4 v1, 0x0

    move-object v8, v1

    goto :goto_4

    :cond_4
    move-object/from16 v8, p7

    :goto_4
    sget-object v1, LP8;->b:LD02;

    invoke-virtual {v0, v1}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/content/Context;

    invoke-virtual {v0}, LfC;->L()Ljava/lang/Object;

    move-result-object v2

    sget-object v9, LWB;->a:LZ81;

    if-ne v2, v9, :cond_5

    sget-object v2, Lcom/adapty/ui/internal/ui/FlowViewModelArgs;->Companion:Lcom/adapty/ui/internal/ui/FlowViewModelArgs$Companion;

    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    move-result-object v9

    invoke-virtual {v9}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v9}, Ljava/lang/String;->hashCode()I

    move-result v9

    invoke-static {v9}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v9

    invoke-static {v1}, Lcom/adapty/ui/internal/utils/UtilsKt;->getCurrentLocale(Landroid/content/Context;)Ljava/util/Locale;

    move-result-object v11

    const-string v12, "context.getCurrentLocale()"

    invoke-static {v11, v12}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v2, v9, v11}, Lcom/adapty/ui/internal/ui/FlowViewModelArgs$Companion;->create(Ljava/lang/String;Ljava/util/Locale;)Lcom/adapty/ui/internal/ui/FlowViewModelArgs;

    move-result-object v2

    invoke-virtual {v0, v2}, LfC;->j0(Ljava/lang/Object;)V

    :cond_5
    check-cast v2, Lcom/adapty/ui/internal/ui/FlowViewModelArgs;

    if-nez v2, :cond_7

    invoke-virtual {v0}, LfC;->r()LND1;

    move-result-object v11

    if-nez v11, :cond_6

    goto/16 :goto_9

    :cond_6
    new-instance v0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$vmArgs$2;

    move-object v1, p0

    move-object/from16 v2, p1

    move/from16 v9, p9

    invoke-direct/range {v0 .. v10}, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$vmArgs$2;-><init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Ljava/util/List;Lcom/adapty/ui/listeners/AdaptyFlowEventListener;Lcom/adapty/ui/AdaptyFlowInsets;Lcom/adapty/ui/AdaptyCustomAssets;Lcom/adapty/ui/listeners/AdaptyUiTagResolver;Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;II)V

    iput-object v0, v11, LND1;->d:Lkotlin/jvm/functions/Function2;

    return-void

    :cond_7
    invoke-virtual {p0}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->getId$adapty_ui_release()Ljava/lang/String;

    move-result-object v3

    new-instance v9, Lcom/adapty/ui/internal/ui/FlowViewModelFactory;

    invoke-direct {v9, v2}, Lcom/adapty/ui/internal/ui/FlowViewModelFactory;-><init>(Lcom/adapty/ui/internal/ui/FlowViewModelArgs;)V

    const v10, 0x671a9c9b

    invoke-virtual {v0, v10}, LfC;->Z(I)V

    sget-object v10, LHQ0;->a:LYC;

    invoke-virtual {v0, v10}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Luo2;

    const/4 v11, 0x0

    if-nez v10, :cond_8

    const v10, 0x4b1d16e9    # 1.0295017E7f

    invoke-virtual {v0, v10}, LfC;->Y(I)V

    sget-object v10, LP8;->f:LD02;

    invoke-virtual {v0, v10}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Landroid/view/View;

    invoke-static {v10}, Lap2;->a(Landroid/view/View;)Luo2;

    move-result-object v10

    :goto_5
    invoke-virtual {v0, v11}, LfC;->p(Z)V

    goto :goto_6

    :cond_8
    const v12, 0x4b1d128d    # 1.0293901E7f

    invoke-virtual {v0, v12}, LfC;->Y(I)V

    goto :goto_5

    :goto_6
    if-eqz v10, :cond_e

    instance-of v12, v10, Lxj0;

    if-eqz v12, :cond_9

    move-object v12, v10

    check-cast v12, Lxj0;

    invoke-interface {v12}, Lxj0;->getDefaultViewModelCreationExtras()LtH;

    move-result-object v12

    goto :goto_7

    :cond_9
    sget-object v12, LrH;->b:LrH;

    :goto_7
    const-class v13, Lcom/adapty/ui/internal/ui/FlowViewModel;

    sget-object v14, LIF1;->a:LJF1;

    invoke-virtual {v14, v13}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v13

    invoke-interface {v10}, Luo2;->getViewModelStore()Lto2;

    move-result-object v10

    const-string v14, "store"

    invoke-static {v10, v14}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v14, "extras"

    invoke-static {v12, v14}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v14, LRQ1;

    invoke-direct {v14, v10, v9, v12}, LRQ1;-><init>(Lto2;Lro2;LtH;)V

    if-eqz v3, :cond_a

    invoke-virtual {v14, v3, v13}, LRQ1;->g(Ljava/lang/String;LXD0;)Lno2;

    move-result-object v3

    goto :goto_8

    :cond_a
    invoke-interface {v13}, LXD0;->h()Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_d

    const-string v9, "androidx.lifecycle.ViewModelProvider.DefaultKey:"

    invoke-virtual {v9, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v14, v3, v13}, LRQ1;->g(Ljava/lang/String;LXD0;)Lno2;

    move-result-object v3

    :goto_8
    invoke-virtual {v0, v11}, LfC;->p(Z)V

    check-cast v3, Lcom/adapty/ui/internal/ui/FlowViewModel;

    invoke-static {v3}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    move-object v11, v8

    move-object v8, v5

    move-object v5, v1

    new-instance v1, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1;

    move-object/from16 v12, p1

    move-object v9, v6

    move-object v10, v7

    move-object/from16 v6, p2

    move-object v7, v4

    move-object v4, v2

    move-object v2, v3

    move-object v3, p0

    invoke-direct/range {v1 .. v12}, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1;-><init>(Lcom/adapty/ui/internal/ui/FlowViewModel;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Lcom/adapty/ui/internal/ui/FlowViewModelArgs;Landroid/content/Context;Lcom/adapty/ui/listeners/AdaptyFlowEventListener;Lcom/adapty/ui/AdaptyFlowInsets;Lcom/adapty/ui/AdaptyCustomAssets;Lcom/adapty/ui/listeners/AdaptyUiTagResolver;Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;Ljava/util/List;)V

    move-object v3, v1

    move-object v4, v7

    move-object v5, v8

    move-object v6, v9

    move-object v7, v10

    move-object v8, v11

    invoke-static {p0, v3, v0}, LGz0;->e(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;LXB;)V

    invoke-virtual {v2}, Lcom/adapty/ui/internal/ui/FlowViewModel;->getDataState()LV31;

    move-result-object v3

    invoke-interface {v3}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v3

    if-eqz v3, :cond_b

    const/16 v3, 0x8

    invoke-static {v2, v0, v3}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt;->AdaptyFlowInternal(Lcom/adapty/ui/internal/ui/FlowViewModel;LXB;I)V

    :cond_b
    invoke-virtual {v0}, LfC;->r()LND1;

    move-result-object v11

    if-nez v11, :cond_c

    :goto_9
    return-void

    :cond_c
    new-instance v0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$2;

    move-object v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move/from16 v9, p9

    move/from16 v10, p10

    invoke-direct/range {v0 .. v10}, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$2;-><init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Ljava/util/List;Lcom/adapty/ui/listeners/AdaptyFlowEventListener;Lcom/adapty/ui/AdaptyFlowInsets;Lcom/adapty/ui/AdaptyCustomAssets;Lcom/adapty/ui/listeners/AdaptyUiTagResolver;Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;II)V

    iput-object v0, v11, LND1;->d:Lkotlin/jvm/functions/Function2;

    return-void

    :cond_d
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string v0, "Local and anonymous classes can not be ViewModels"

    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_e
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string v0, "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner"

    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method
