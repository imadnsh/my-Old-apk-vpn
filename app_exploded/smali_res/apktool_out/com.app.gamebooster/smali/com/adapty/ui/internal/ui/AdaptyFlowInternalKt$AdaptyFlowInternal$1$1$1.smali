.class final Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements LHe0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1;->invoke(LXB;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LEI0;",
        "LHe0;"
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
.field final synthetic $insets:Lcom/adapty/ui/internal/utils/InsetWrapper;

.field final synthetic $insetsFallback$delegate:LV31;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LV31;"
        }
    .end annotation
.end field

.field final synthetic $userArgs:Lcom/adapty/ui/internal/ui/UserArgs;

.field final synthetic $viewConfig:Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

.field final synthetic $viewModel:Lcom/adapty/ui/internal/ui/FlowViewModel;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/utils/InsetWrapper;Lcom/adapty/ui/internal/ui/FlowViewModel;LV31;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Lcom/adapty/ui/internal/ui/UserArgs;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/utils/InsetWrapper;",
            "Lcom/adapty/ui/internal/ui/FlowViewModel;",
            "LV31;",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration;",
            "Lcom/adapty/ui/internal/ui/UserArgs;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1;->$insets:Lcom/adapty/ui/internal/utils/InsetWrapper;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1;->$viewModel:Lcom/adapty/ui/internal/ui/FlowViewModel;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1;->$insetsFallback$delegate:LV31;

    iput-object p4, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1;->$viewConfig:Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    iput-object p5, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1;->$userArgs:Lcom/adapty/ui/internal/ui/UserArgs;

    const/4 p1, 0x3

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method

.method private static final invoke$lambda$2(LV31;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LV31;",
            ")Z"
        }
    .end annotation

    invoke-interface {p0}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Boolean;

    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p0

    return p0
.end method

.method private static final invoke$lambda$3(LV31;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LV31;",
            "Z)V"
        }
    .end annotation

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    invoke-interface {p0, p1}, LV31;->setValue(Ljava/lang/Object;)V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljq;

    check-cast p2, LXB;

    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    move-result p3

    invoke-virtual {p0, p1, p2, p3}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1;->invoke(Ljq;LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(Ljq;LXB;I)V
    .locals 27

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    const-string v2, "$this$BoxWithConstraints"

    invoke-static {v1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    and-int/lit8 v2, p3, 0xe

    if-nez v2, :cond_1

    move-object/from16 v2, p2

    check-cast v2, LfC;

    invoke-virtual {v2, v1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    const/4 v2, 0x4

    goto :goto_0

    :cond_0
    const/4 v2, 0x2

    :goto_0
    or-int v2, p3, v2

    goto :goto_1

    :cond_1
    move/from16 v2, p3

    :goto_1
    and-int/lit8 v2, v2, 0x5b

    const/16 v4, 0x12

    if-ne v2, v4, :cond_3

    .line 2
    move-object/from16 v2, p2

    check-cast v2, LfC;

    invoke-virtual {v2}, LfC;->A()Z

    move-result v4

    if-nez v4, :cond_2

    goto :goto_2

    .line 3
    :cond_2
    invoke-virtual {v2}, LfC;->R()V

    return-void

    .line 4
    :cond_3
    :goto_2
    sget-object v2, LTC;->h:LD02;

    .line 5
    move-object/from16 v4, p2

    check-cast v4, LfC;

    invoke-virtual {v4, v2}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v2

    .line 6
    check-cast v2, LcR;

    .line 7
    sget-object v5, LP8;->a:LYC;

    .line 8
    invoke-virtual {v4, v5}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v5

    .line 9
    check-cast v5, Landroid/content/res/Configuration;

    .line 10
    new-instance v6, LWE1;

    .line 11
    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    .line 12
    new-instance v7, LWE1;

    .line 13
    invoke-direct {v7}, Ljava/lang/Object;-><init>()V

    .line 14
    iget v8, v5, Landroid/content/res/Configuration;->screenHeightDp:I

    int-to-float v8, v8

    invoke-interface {v2, v8}, LcR;->G(F)I

    move-result v8

    iput v8, v6, LWE1;->a:I

    .line 15
    check-cast v1, Lkq;

    invoke-virtual {v1}, Lkq;->a()F

    move-result v8

    invoke-interface {v2, v8}, LcR;->G(F)I

    move-result v8

    iput v8, v7, LWE1;->a:I

    .line 16
    invoke-virtual {v4}, LfC;->L()Ljava/lang/Object;

    move-result-object v8

    .line 17
    sget-object v9, LWB;->a:LZ81;

    if-ne v8, v9, :cond_4

    .line 18
    sget-object v8, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v8}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object v8

    .line 19
    invoke-virtual {v4, v8}, LfC;->j0(Ljava/lang/Object;)V

    .line 20
    :cond_4
    check-cast v8, LV31;

    .line 21
    sget-object v10, LP8;->f:LD02;

    .line 22
    invoke-virtual {v4, v10}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v10

    .line 23
    check-cast v10, Landroid/view/View;

    .line 24
    sget-object v11, LTC;->n:LD02;

    .line 25
    invoke-virtual {v4, v11}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v11

    .line 26
    check-cast v11, LbJ0;

    .line 27
    iget-object v12, v0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1;->$insets:Lcom/adapty/ui/internal/utils/InsetWrapper;

    invoke-virtual {v12}, Lcom/adapty/ui/internal/utils/InsetWrapper;->isCustom()Z

    move-result v12

    const/4 v14, 0x0

    const/4 v15, 0x0

    if-nez v12, :cond_d

    const v12, 0x1cf77a66

    invoke-virtual {v4, v12}, LfC;->Z(I)V

    .line 28
    iget-object v12, v0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1;->$insets:Lcom/adapty/ui/internal/utils/InsetWrapper;

    invoke-virtual {v12, v2}, Lcom/adapty/ui/internal/utils/InsetWrapper;->getTop(LcR;)I

    move-result v12

    if-nez v12, :cond_5

    .line 29
    iget-object v12, v0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1;->$insets:Lcom/adapty/ui/internal/utils/InsetWrapper;

    invoke-virtual {v12, v2}, Lcom/adapty/ui/internal/utils/InsetWrapper;->getBottom(LcR;)I

    move-result v12

    if-nez v12, :cond_5

    .line 30
    iget-object v12, v0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1;->$insets:Lcom/adapty/ui/internal/utils/InsetWrapper;

    invoke-virtual {v12, v2, v11}, Lcom/adapty/ui/internal/utils/InsetWrapper;->getLeft(LcR;LbJ0;)I

    move-result v12

    if-nez v12, :cond_5

    .line 31
    iget-object v12, v0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1;->$insets:Lcom/adapty/ui/internal/utils/InsetWrapper;

    invoke-virtual {v12, v2, v11}, Lcom/adapty/ui/internal/utils/InsetWrapper;->getRight(LcR;LbJ0;)I

    move-result v12

    if-nez v12, :cond_5

    const/4 v12, 0x1

    goto :goto_3

    :cond_5
    move v12, v15

    :goto_3
    if-eqz v12, :cond_6

    .line 32
    invoke-static {v10}, Lcom/adapty/ui/internal/utils/InsetWrapperKt;->rootBarOrCutoutInsets(Landroid/view/View;)LSw0;

    move-result-object v16

    move-object/from16 v13, v16

    goto :goto_4

    :cond_6
    move-object v13, v14

    :goto_4
    if-eqz v12, :cond_8

    if-nez v13, :cond_7

    .line 33
    iget v12, v7, LWE1;->a:I

    iget v3, v6, LWE1;->a:I

    sub-int/2addr v12, v3

    const/16 v3, 0xa

    if-le v12, v3, :cond_8

    goto :goto_5

    .line 34
    :cond_7
    sget-object v3, LSw0;->e:LSw0;

    .line 35
    invoke-virtual {v13, v3}, LSw0;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_8

    :goto_5
    const v1, 0x1cf77d3a

    .line 36
    invoke-virtual {v4, v1}, LfC;->Z(I)V

    .line 37
    sget-object v1, Lcom/adapty/utils/AdaptyLogLevel;->VERBOSE:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance v2, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$2;

    invoke-direct {v2, v13, v6, v7}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$2;-><init>(LSw0;LWE1;LWE1;)V

    invoke-static {v1, v2}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    .line 38
    new-instance v1, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$3;

    iget-object v2, v0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1;->$insetsFallback$delegate:LV31;

    invoke-direct {v1, v10, v11, v2, v14}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$3;-><init>(Landroid/view/View;LbJ0;LV31;LyF;)V

    sget-object v2, LTi2;->a:LTi2;

    invoke-static {v4, v2, v1}, LGz0;->h(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 39
    invoke-virtual {v4, v15}, LfC;->p(Z)V

    invoke-virtual {v4, v15}, LfC;->p(Z)V

    return-void

    :cond_8
    const v3, 0x1cf77feb

    .line 40
    invoke-virtual {v4, v3}, LfC;->Z(I)V

    .line 41
    invoke-static {v8}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1;->invoke$lambda$2(LV31;)Z

    move-result v3

    if-nez v3, :cond_c

    .line 42
    sget-object v3, Lcom/adapty/utils/AdaptyLogLevel;->VERBOSE:Lcom/adapty/utils/AdaptyLogLevel;

    iget-object v12, v0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1;->$insets:Lcom/adapty/ui/internal/utils/InsetWrapper;

    iget v13, v6, LWE1;->a:I

    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    iget v14, v7, LWE1;->a:I

    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v14

    filled-new-array {v12, v2, v13, v14}, [Ljava/lang/Object;

    move-result-object v12

    iget-object v13, v0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1;->$insets:Lcom/adapty/ui/internal/utils/InsetWrapper;

    move v14, v15

    move/from16 v16, v14

    :goto_6
    const/4 v15, 0x4

    if-ge v14, v15, :cond_9

    .line 43
    aget-object v15, v12, v14

    invoke-virtual {v4, v15}, LfC;->f(Ljava/lang/Object;)Z

    move-result v15

    or-int v16, v16, v15

    add-int/lit8 v14, v14, 0x1

    goto :goto_6

    .line 44
    :cond_9
    invoke-virtual {v4}, LfC;->L()Ljava/lang/Object;

    move-result-object v12

    if-nez v16, :cond_a

    if-ne v12, v9, :cond_b

    .line 45
    :cond_a
    new-instance v12, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$4$1;

    invoke-direct {v12, v13, v2, v6, v7}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$4$1;-><init>(Lcom/adapty/ui/internal/utils/InsetWrapper;LcR;LWE1;LWE1;)V

    .line 46
    invoke-virtual {v4, v12}, LfC;->j0(Ljava/lang/Object;)V

    .line 47
    :cond_b
    check-cast v12, Lte0;

    .line 48
    invoke-static {v3, v12}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    const/4 v3, 0x1

    .line 49
    invoke-static {v8, v3}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1;->invoke$lambda$3(LV31;Z)V

    const/4 v3, 0x0

    goto :goto_7

    :cond_c
    move v3, v15

    .line 50
    :goto_7
    invoke-virtual {v4, v3}, LfC;->p(Z)V

    .line 51
    invoke-virtual {v4, v3}, LfC;->p(Z)V

    goto :goto_8

    :cond_d
    const v3, 0x1cf78155

    .line 52
    invoke-virtual {v4, v3}, LfC;->Z(I)V

    .line 53
    invoke-static {v8}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1;->invoke$lambda$2(LV31;)Z

    move-result v3

    if-nez v3, :cond_10

    .line 54
    sget-object v3, Lcom/adapty/utils/AdaptyLogLevel;->VERBOSE:Lcom/adapty/utils/AdaptyLogLevel;

    iget-object v6, v0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1;->$insets:Lcom/adapty/ui/internal/utils/InsetWrapper;

    .line 55
    invoke-virtual {v4, v6}, LfC;->f(Ljava/lang/Object;)Z

    move-result v7

    .line 56
    invoke-virtual {v4}, LfC;->L()Ljava/lang/Object;

    move-result-object v12

    if-nez v7, :cond_e

    if-ne v12, v9, :cond_f

    .line 57
    :cond_e
    new-instance v12, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$5$1;

    invoke-direct {v12, v6}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$5$1;-><init>(Lcom/adapty/ui/internal/utils/InsetWrapper;)V

    .line 58
    invoke-virtual {v4, v12}, LfC;->j0(Ljava/lang/Object;)V

    .line 59
    :cond_f
    check-cast v12, Lte0;

    .line 60
    invoke-static {v3, v12}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    const/4 v3, 0x1

    .line 61
    invoke-static {v8, v3}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1;->invoke$lambda$3(LV31;Z)V

    :cond_10
    const/4 v3, 0x0

    .line 62
    invoke-virtual {v4, v3}, LfC;->p(Z)V

    :goto_8
    const v3, 0x1cf7826f

    .line 63
    invoke-virtual {v4, v3}, LfC;->Z(I)V

    .line 64
    iget-object v3, v0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1;->$insetsFallback$delegate:LV31;

    invoke-static {v3}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt;->access$AdaptyFlowInternal$lambda$1(LV31;)Lcom/adapty/ui/AdaptyFlowInsets;

    move-result-object v3

    if-eqz v3, :cond_11

    .line 65
    invoke-virtual {v1}, Lkq;->b()F

    move-result v3

    .line 66
    new-instance v6, LGV;

    invoke-direct {v6, v3}, LGV;-><init>(F)V

    .line 67
    invoke-virtual {v1}, Lkq;->a()F

    move-result v3

    .line 68
    new-instance v7, LGV;

    invoke-direct {v7, v3}, LGV;-><init>(F)V

    .line 69
    filled-new-array {v5, v6, v7, v11}, [Ljava/lang/Object;

    move-result-object v3

    new-instance v5, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$6;

    iget-object v6, v0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1;->$insetsFallback$delegate:LV31;

    const/4 v7, 0x0

    invoke-direct {v5, v10, v11, v6, v7}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$6;-><init>(Landroid/view/View;LbJ0;LV31;LyF;)V

    invoke-static {v3, v5, v4}, LGz0;->j([Ljava/lang/Object;Lkotlin/jvm/functions/Function2;LXB;)V

    :cond_11
    const/4 v3, 0x0

    .line 70
    invoke-virtual {v4, v3}, LfC;->p(Z)V

    .line 71
    invoke-static {v2, v11, v4, v3}, Lcom/adapty/ui/internal/utils/InsetWrapperKt;->computeSafeAreaInsets(LcR;LbJ0;LXB;I)Lcom/adapty/ui/internal/utils/SafeAreaInsets;

    move-result-object v2

    .line 72
    new-instance v3, Lcom/adapty/ui/internal/utils/ScreenDimensions;

    invoke-virtual {v1}, Lkq;->b()F

    move-result v5

    invoke-virtual {v1}, Lkq;->a()F

    move-result v1

    invoke-direct {v3, v5, v1}, Lcom/adapty/ui/internal/utils/ScreenDimensions;-><init>(FF)V

    .line 73
    iget-object v1, v0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1;->$viewModel:Lcom/adapty/ui/internal/ui/FlowViewModel;

    .line 74
    invoke-virtual {v4}, LfC;->L()Ljava/lang/Object;

    move-result-object v5

    if-ne v5, v9, :cond_12

    .line 75
    new-instance v5, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$derivedAssets$1$1;

    invoke-direct {v5, v1}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$derivedAssets$1$1;-><init>(Lcom/adapty/ui/internal/ui/FlowViewModel;)V

    invoke-static {v5}, Lje0;->t(Lte0;)LrR;

    move-result-object v5

    .line 76
    invoke-virtual {v4, v5}, LfC;->j0(Ljava/lang/Object;)V

    .line 77
    :cond_12
    check-cast v5, Ld02;

    .line 78
    iget-object v1, v0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1;->$viewModel:Lcom/adapty/ui/internal/ui/FlowViewModel;

    .line 79
    invoke-virtual {v4}, LfC;->L()Ljava/lang/Object;

    move-result-object v6

    if-ne v6, v9, :cond_13

    .line 80
    new-instance v6, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$derivedTexts$1$1;

    invoke-direct {v6, v1}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$derivedTexts$1$1;-><init>(Lcom/adapty/ui/internal/ui/FlowViewModel;)V

    invoke-static {v6}, Lje0;->t(Lte0;)LrR;

    move-result-object v6

    .line 81
    invoke-virtual {v4, v6}, LfC;->j0(Ljava/lang/Object;)V

    .line 82
    :cond_13
    check-cast v6, Ld02;

    .line 83
    iget-object v1, v0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1;->$viewModel:Lcom/adapty/ui/internal/ui/FlowViewModel;

    .line 84
    invoke-virtual {v4}, LfC;->L()Ljava/lang/Object;

    move-result-object v7

    if-ne v7, v9, :cond_14

    .line 85
    new-instance v7, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$derivedProducts$1$1;

    invoke-direct {v7, v1}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$derivedProducts$1$1;-><init>(Lcom/adapty/ui/internal/ui/FlowViewModel;)V

    invoke-static {v7}, Lje0;->t(Lte0;)LrR;

    move-result-object v7

    .line 86
    invoke-virtual {v4, v7}, LfC;->j0(Ljava/lang/Object;)V

    .line 87
    :cond_14
    check-cast v7, Ld02;

    .line 88
    iget-object v1, v0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1;->$viewModel:Lcom/adapty/ui/internal/ui/FlowViewModel;

    .line 89
    invoke-virtual {v4}, LfC;->L()Ljava/lang/Object;

    move-result-object v8

    if-ne v8, v9, :cond_15

    .line 90
    new-instance v8, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$derivedScrollCommand$1$1;

    invoke-direct {v8, v1}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$derivedScrollCommand$1$1;-><init>(Lcom/adapty/ui/internal/ui/FlowViewModel;)V

    invoke-static {v8}, Lje0;->t(Lte0;)LrR;

    move-result-object v8

    .line 91
    invoke-virtual {v4, v8}, LfC;->j0(Ljava/lang/Object;)V

    .line 92
    :cond_15
    check-cast v8, Ld02;

    .line 93
    iget-object v1, v0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1;->$viewModel:Lcom/adapty/ui/internal/ui/FlowViewModel;

    .line 94
    invoke-virtual {v4}, LfC;->L()Ljava/lang/Object;

    move-result-object v10

    if-ne v10, v9, :cond_16

    .line 95
    new-instance v10, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$derivedTimerCommands$1$1;

    invoke-direct {v10, v1}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$derivedTimerCommands$1$1;-><init>(Lcom/adapty/ui/internal/ui/FlowViewModel;)V

    invoke-static {v10}, Lje0;->t(Lte0;)LrR;

    move-result-object v10

    .line 96
    invoke-virtual {v4, v10}, LfC;->j0(Ljava/lang/Object;)V

    .line 97
    :cond_16
    check-cast v10, Ld02;

    .line 98
    iget-object v1, v0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1;->$viewModel:Lcom/adapty/ui/internal/ui/FlowViewModel;

    .line 99
    invoke-virtual {v4}, LfC;->L()Ljava/lang/Object;

    move-result-object v11

    if-ne v11, v9, :cond_17

    .line 100
    new-instance v11, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$derivedFocusCommand$1$1;

    invoke-direct {v11, v1}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$derivedFocusCommand$1$1;-><init>(Lcom/adapty/ui/internal/ui/FlowViewModel;)V

    invoke-static {v11}, Lje0;->t(Lte0;)LrR;

    move-result-object v11

    .line 101
    invoke-virtual {v4, v11}, LfC;->j0(Ljava/lang/Object;)V

    .line 102
    :cond_17
    check-cast v11, Ld02;

    .line 103
    iget-object v1, v0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1;->$viewModel:Lcom/adapty/ui/internal/ui/FlowViewModel;

    .line 104
    invoke-virtual {v4}, LfC;->L()Ljava/lang/Object;

    move-result-object v12

    if-ne v12, v9, :cond_18

    .line 105
    new-instance v12, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$derivedCurrentFocusId$1$1;

    invoke-direct {v12, v1}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$derivedCurrentFocusId$1$1;-><init>(Lcom/adapty/ui/internal/ui/FlowViewModel;)V

    invoke-static {v12}, Lje0;->t(Lte0;)LrR;

    move-result-object v12

    .line 106
    invoke-virtual {v4, v12}, LfC;->j0(Ljava/lang/Object;)V

    .line 107
    :cond_18
    check-cast v12, Ld02;

    .line 108
    iget-object v1, v0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1;->$viewModel:Lcom/adapty/ui/internal/ui/FlowViewModel;

    .line 109
    invoke-virtual {v4, v1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v13

    .line 110
    invoke-virtual {v4}, LfC;->L()Ljava/lang/Object;

    move-result-object v14

    if-nez v13, :cond_19

    if-ne v14, v9, :cond_1a

    .line 111
    :cond_19
    new-instance v14, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$dispatch$1$1;

    invoke-direct {v14, v1}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$dispatch$1$1;-><init>(Lcom/adapty/ui/internal/ui/FlowViewModel;)V

    .line 112
    invoke-virtual {v4, v14}, LfC;->j0(Ljava/lang/Object;)V

    .line 113
    :cond_1a
    move-object/from16 v20, v14

    check-cast v20, Lkotlin/jvm/functions/Function1;

    .line 114
    invoke-interface {v11}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v1

    move-object/from16 v16, v1

    check-cast v16, Lcom/adapty/ui/internal/store/FocusCommand;

    const v1, 0x1cf78907

    invoke-virtual {v4, v1}, LfC;->Z(I)V

    if-eqz v16, :cond_1b

    .line 115
    sget-object v1, LTC;->i:LD02;

    .line 116
    invoke-virtual {v4, v1}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v1

    .line 117
    move-object/from16 v19, v1

    check-cast v19, LSa0;

    .line 118
    sget-object v1, LTC;->p:LD02;

    .line 119
    invoke-virtual {v4, v1}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v1

    .line 120
    move-object/from16 v18, v1

    check-cast v18, LuX1;

    .line 121
    sget-object v1, LXt2;->w:Ljava/util/WeakHashMap;

    invoke-static {v4}, Lyj1;->g(LfC;)LXt2;

    move-result-object v1

    .line 122
    iget-object v1, v1, LXt2;->c:LHb;

    .line 123
    iget-object v1, v1, LHb;->d:LOl1;

    .line 124
    invoke-virtual {v1}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 125
    invoke-static {v1, v4}, Lje0;->N(Ljava/lang/Object;LXB;)LV31;

    move-result-object v21

    .line 126
    new-instance v15, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$7;

    iget-object v1, v0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1;->$viewModel:Lcom/adapty/ui/internal/ui/FlowViewModel;

    const/16 v22, 0x0

    move-object/from16 v17, v1

    invoke-direct/range {v15 .. v22}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$7;-><init>(Lcom/adapty/ui/internal/store/FocusCommand;Lcom/adapty/ui/internal/ui/FlowViewModel;LuX1;LSa0;Lkotlin/jvm/functions/Function1;Ld02;LyF;)V

    move-object/from16 v1, v16

    move-object/from16 v14, v20

    invoke-static {v4, v1, v15}, LGz0;->h(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    :goto_9
    const/4 v1, 0x0

    goto :goto_a

    :cond_1b
    move-object/from16 v14, v20

    goto :goto_9

    .line 127
    :goto_a
    invoke-virtual {v4, v1}, LfC;->p(Z)V

    .line 128
    invoke-static {}, Lcom/adapty/ui/internal/utils/InsetWrapperKt;->getLocalSafeAreaInsets()Ldv1;

    move-result-object v1

    .line 129
    invoke-virtual {v1, v2}, Ldv1;->a(Ljava/lang/Object;)Lfv1;

    move-result-object v15

    .line 130
    invoke-static {}, Lcom/adapty/ui/internal/utils/InsetWrapperKt;->getLocalScreenDimensions()Ldv1;

    move-result-object v1

    .line 131
    invoke-virtual {v1, v3}, Ldv1;->a(Ljava/lang/Object;)Lfv1;

    move-result-object v16

    .line 132
    invoke-static {}, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->getLocalScrollCommand()Ldv1;

    move-result-object v1

    invoke-interface {v8}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v2

    .line 133
    invoke-virtual {v1, v2}, Ldv1;->a(Ljava/lang/Object;)Lfv1;

    move-result-object v17

    .line 134
    invoke-static {}, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->getLocalTimerCommands()Ldv1;

    move-result-object v1

    invoke-interface {v10}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v2

    .line 135
    invoke-virtual {v1, v2}, Ldv1;->a(Ljava/lang/Object;)Lfv1;

    move-result-object v18

    .line 136
    invoke-static {}, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->getLocalFocusCommand()Ldv1;

    move-result-object v1

    invoke-interface {v11}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v2

    .line 137
    invoke-virtual {v1, v2}, Ldv1;->a(Ljava/lang/Object;)Lfv1;

    move-result-object v19

    .line 138
    invoke-static {}, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->getLocalCurrentFocusId()Ldv1;

    move-result-object v1

    invoke-interface {v12}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v2

    .line 139
    invoke-virtual {v1, v2}, Ldv1;->a(Ljava/lang/Object;)Lfv1;

    move-result-object v20

    .line 140
    invoke-static {}, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->getLocalDispatch()Ldv1;

    move-result-object v1

    .line 141
    invoke-virtual {v1, v14}, Ldv1;->a(Ljava/lang/Object;)Lfv1;

    move-result-object v21

    .line 142
    invoke-static {}, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->getLocalResolveAssets()Ldv1;

    move-result-object v1

    .line 143
    invoke-virtual {v4, v5}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    .line 144
    invoke-virtual {v4}, LfC;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v2, :cond_1c

    if-ne v3, v9, :cond_1d

    .line 145
    :cond_1c
    new-instance v3, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$8$1;

    invoke-direct {v3, v5}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$8$1;-><init>(Ld02;)V

    .line 146
    invoke-virtual {v4, v3}, LfC;->j0(Ljava/lang/Object;)V

    .line 147
    :cond_1d
    invoke-virtual {v1, v3}, Ldv1;->a(Ljava/lang/Object;)Lfv1;

    move-result-object v22

    .line 148
    invoke-static {}, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->getLocalTexts()Ldv1;

    move-result-object v1

    invoke-interface {v6}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v2

    .line 149
    invoke-virtual {v1, v2}, Ldv1;->a(Ljava/lang/Object;)Lfv1;

    move-result-object v23

    .line 150
    invoke-static {}, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->getLocalResolveText()Ldv1;

    move-result-object v1

    new-instance v2, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$9;

    iget-object v3, v0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1;->$viewModel:Lcom/adapty/ui/internal/ui/FlowViewModel;

    invoke-direct {v2, v3, v6, v7, v5}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$9;-><init>(Lcom/adapty/ui/internal/ui/FlowViewModel;Ld02;Ld02;Ld02;)V

    .line 151
    invoke-virtual {v1, v2}, Ldv1;->a(Ljava/lang/Object;)Lfv1;

    move-result-object v24

    .line 152
    invoke-static {}, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->getLocalResolveState()Ldv1;

    move-result-object v1

    new-instance v2, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$10;

    iget-object v3, v0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1;->$viewModel:Lcom/adapty/ui/internal/ui/FlowViewModel;

    invoke-direct {v2, v3}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$10;-><init>(Lcom/adapty/ui/internal/ui/FlowViewModel;)V

    .line 153
    invoke-virtual {v1, v2}, Ldv1;->a(Ljava/lang/Object;)Lfv1;

    move-result-object v25

    .line 154
    invoke-static {}, Lcom/adapty/ui/internal/ui/event/EventDispatcherKt;->getLocalEventDispatcher()Ldv1;

    move-result-object v1

    iget-object v2, v0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1;->$viewModel:Lcom/adapty/ui/internal/ui/FlowViewModel;

    invoke-virtual {v2}, Lcom/adapty/ui/internal/ui/FlowViewModel;->getEventDispatcher()Lcom/adapty/ui/internal/ui/event/EventDispatcher;

    move-result-object v2

    .line 155
    invoke-virtual {v1, v2}, Ldv1;->a(Ljava/lang/Object;)Lfv1;

    move-result-object v26

    .line 156
    filled-new-array/range {v15 .. v26}, [Lfv1;

    move-result-object v1

    .line 157
    new-instance v2, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11;

    iget-object v3, v0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1;->$viewModel:Lcom/adapty/ui/internal/ui/FlowViewModel;

    iget-object v5, v0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1;->$viewConfig:Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    iget-object v6, v0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1;->$userArgs:Lcom/adapty/ui/internal/ui/UserArgs;

    invoke-direct {v2, v3, v14, v5, v6}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11;-><init>(Lcom/adapty/ui/internal/ui/FlowViewModel;Lkotlin/jvm/functions/Function1;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Lcom/adapty/ui/internal/ui/UserArgs;)V

    const v3, 0x8393043

    invoke-static {v4, v3, v2}, LFB1;->S(LXB;ILEI0;)LwB;

    move-result-object v2

    const/16 v3, 0x38

    .line 158
    invoke-static {v1, v2, v4, v3}, LGz0;->c([Lfv1;Lkotlin/jvm/functions/Function2;LXB;I)V

    return-void
.end method
