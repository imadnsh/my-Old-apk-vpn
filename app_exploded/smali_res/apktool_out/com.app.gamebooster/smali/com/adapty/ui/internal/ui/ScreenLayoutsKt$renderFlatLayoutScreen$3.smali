.class final Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderFlatLayoutScreen$3;
.super LEI0;
.source "SourceFile"

# interfaces
.implements LHe0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/ScreenLayoutsKt;->renderFlatLayoutScreen(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen$Flat;Lkotlin/jvm/functions/Function1;LXB;I)V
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
.field final synthetic $$dirty:I

.field final synthetic $dispatch:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation
.end field

.field final synthetic $measuredContentHeightPxState:Lr31;

.field final synthetic $measuredFooterHeightPxState:Lr31;

.field final synthetic $screen:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen$Flat;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen$Flat;Lkotlin/jvm/functions/Function1;ILr31;Lr31;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen$Flat;",
            "Lkotlin/jvm/functions/Function1;",
            "I",
            "Lr31;",
            "Lr31;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderFlatLayoutScreen$3;->$screen:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen$Flat;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderFlatLayoutScreen$3;->$dispatch:Lkotlin/jvm/functions/Function1;

    iput p3, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderFlatLayoutScreen$3;->$$dirty:I

    iput-object p4, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderFlatLayoutScreen$3;->$measuredContentHeightPxState:Lr31;

    iput-object p5, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderFlatLayoutScreen$3;->$measuredFooterHeightPxState:Lr31;

    const/4 p1, 0x3

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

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

    invoke-virtual {p0, p1, p2, p3}, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderFlatLayoutScreen$3;->invoke(Ljq;LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(Ljq;LXB;I)V
    .locals 24

    move-object/from16 v0, p0

    move-object/from16 v2, p1

    const-string v1, "$this$BoxWithConstraints"

    invoke-static {v2, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    and-int/lit8 v1, p3, 0xe

    if-nez v1, :cond_1

    move-object/from16 v1, p2

    check-cast v1, LfC;

    invoke-virtual {v1, v2}, LfC;->f(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    const/4 v1, 0x4

    goto :goto_0

    :cond_0
    const/4 v1, 0x2

    :goto_0
    or-int v1, p3, v1

    goto :goto_1

    :cond_1
    move/from16 v1, p3

    :goto_1
    and-int/lit8 v1, v1, 0x5b

    const/16 v3, 0x12

    if-ne v1, v3, :cond_3

    .line 2
    move-object/from16 v1, p2

    check-cast v1, LfC;

    invoke-virtual {v1}, LfC;->A()Z

    move-result v3

    if-nez v3, :cond_2

    goto :goto_2

    .line 3
    :cond_2
    invoke-virtual {v1}, LfC;->R()V

    return-void

    .line 4
    :cond_3
    :goto_2
    iget-object v1, v0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderFlatLayoutScreen$3;->$screen:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen$Flat;

    invoke-virtual {v1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen;->getBackgrounds$adapty_ui_release()Ljava/util/List;

    move-result-object v3

    iget-object v4, v0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderFlatLayoutScreen$3;->$dispatch:Lkotlin/jvm/functions/Function1;

    move-object v1, v2

    check-cast v1, Lkq;

    sget-object v9, LTA1;->b:LTA1;

    .line 5
    invoke-virtual {v9}, LTA1;->o()Lh11;

    move-result-object v5

    .line 6
    iget v6, v0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderFlatLayoutScreen$3;->$$dirty:I

    and-int/lit8 v6, v6, 0x70

    or-int/lit8 v7, v6, 0x8

    const/4 v8, 0x0

    move-object/from16 v6, p2

    invoke-static/range {v3 .. v8}, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt;->access$renderAlignedElements(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lh11;LXB;II)V

    .line 7
    sget-object v3, LTC;->h:LD02;

    .line 8
    move-object/from16 v14, p2

    check-cast v14, LfC;

    invoke-virtual {v14, v3}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v3

    .line 9
    move-object/from16 v23, v3

    check-cast v23, LcR;

    .line 10
    iget-object v3, v0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderFlatLayoutScreen$3;->$screen:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen$Flat;

    invoke-virtual {v3}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen$Flat;->getContentWrapper$adapty_ui_release()Lcom/adapty/ui/internal/utils/ContentWrapper;

    move-result-object v17

    .line 11
    invoke-virtual/range {v17 .. v17}, Lcom/adapty/ui/internal/utils/ContentWrapper;->getContent()Lcom/adapty/ui/internal/ui/element/UIElement;

    move-result-object v3

    invoke-static {v3}, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt;->access$declaresScreenMinHeight(Lcom/adapty/ui/internal/ui/element/UIElement;)Z

    move-result v3

    .line 12
    invoke-static {v14}, Luh0;->N(LXB;)LHN1;

    move-result-object v10

    .line 13
    iget-object v12, v0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderFlatLayoutScreen$3;->$dispatch:Lkotlin/jvm/functions/Function1;

    iget v4, v0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderFlatLayoutScreen$3;->$$dirty:I

    shl-int/lit8 v4, v4, 0x3

    and-int/lit16 v4, v4, 0x380

    or-int/lit8 v15, v4, 0x30

    const/16 v16, 0x8

    const-string v11, "content"

    const/4 v13, 0x0

    invoke-static/range {v10 .. v16}, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt;->access$handleScrollCommand(LHN1;Ljava/lang/String;Lkotlin/jvm/functions/Function1;ZLXB;II)V

    .line 14
    iget-object v4, v0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderFlatLayoutScreen$3;->$screen:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen$Flat;

    invoke-virtual {v4}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen;->getContentScrollValue$adapty_ui_release()Lcom/adapty/ui/internal/utils/TwoWayBinding;

    move-result-object v11

    iget-object v12, v0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderFlatLayoutScreen$3;->$dispatch:Lkotlin/jvm/functions/Function1;

    iget v4, v0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderFlatLayoutScreen$3;->$$dirty:I

    shl-int/lit8 v4, v4, 0x3

    and-int/lit16 v4, v4, 0x380

    or-int/lit8 v15, v4, 0x40

    invoke-static/range {v10 .. v16}, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt;->access$observeScrollValue(LHN1;Lcom/adapty/ui/internal/utils/TwoWayBinding;Lkotlin/jvm/functions/Function1;ZLXB;II)V

    .line 15
    sget-object v4, LDj1;->a:LYC;

    const/4 v5, 0x0

    .line 16
    invoke-virtual {v4, v5}, LYC;->a(Ljava/lang/Object;)Lfv1;

    move-result-object v6

    .line 17
    new-instance v15, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderFlatLayoutScreen$3$1;

    iget-object v7, v0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderFlatLayoutScreen$3;->$measuredContentHeightPxState:Lr31;

    iget-object v8, v0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderFlatLayoutScreen$3;->$dispatch:Lkotlin/jvm/functions/Function1;

    iget v11, v0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderFlatLayoutScreen$3;->$$dirty:I

    iget-object v12, v0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderFlatLayoutScreen$3;->$measuredFooterHeightPxState:Lr31;

    move/from16 v16, v3

    move-object/from16 v19, v7

    move-object/from16 v20, v8

    move-object/from16 v18, v10

    move/from16 v21, v11

    move-object/from16 v22, v12

    invoke-direct/range {v15 .. v23}, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderFlatLayoutScreen$3$1;-><init>(ZLcom/adapty/ui/internal/utils/ContentWrapper;LHN1;Lr31;Lkotlin/jvm/functions/Function1;ILr31;LcR;)V

    const v3, -0x17bfed83

    invoke-static {v14, v3, v15}, LFB1;->S(LXB;ILEI0;)LwB;

    move-result-object v3

    const/16 v8, 0x38

    .line 18
    invoke-static {v6, v3, v14, v8}, LGz0;->b(Lfv1;Lkotlin/jvm/functions/Function2;LXB;I)V

    .line 19
    iget-object v3, v0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderFlatLayoutScreen$3;->$screen:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen$Flat;

    invoke-virtual {v3}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen$Flat;->getFooter$adapty_ui_release()Lcom/adapty/ui/internal/ui/element/UIElement;

    move-result-object v3

    const v6, -0xcb84020

    invoke-virtual {v14, v6}, LfC;->Z(I)V

    const/4 v6, 0x0

    if-nez v3, :cond_4

    move-object v2, v9

    move v9, v6

    goto/16 :goto_5

    :cond_4
    iget-object v7, v0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderFlatLayoutScreen$3;->$measuredFooterHeightPxState:Lr31;

    iget-object v12, v0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderFlatLayoutScreen$3;->$dispatch:Lkotlin/jvm/functions/Function1;

    iget v10, v0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderFlatLayoutScreen$3;->$$dirty:I

    iget-object v11, v0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderFlatLayoutScreen$3;->$screen:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen$Flat;

    .line 20
    invoke-virtual {v14, v7}, LfC;->f(Ljava/lang/Object;)Z

    move-result v13

    .line 21
    invoke-virtual {v14}, LfC;->L()Ljava/lang/Object;

    move-result-object v15

    if-nez v13, :cond_5

    .line 22
    sget-object v13, LWB;->a:LZ81;

    if-ne v15, v13, :cond_6

    .line 23
    :cond_5
    new-instance v15, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderFlatLayoutScreen$3$2$footerSizeProbe$1$1;

    invoke-direct {v15, v7}, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderFlatLayoutScreen$3$2$footerSizeProbe$1$1;-><init>(Lr31;)V

    .line 24
    invoke-virtual {v14, v15}, LfC;->j0(Ljava/lang/Object;)V

    .line 25
    :cond_6
    check-cast v15, Lkotlin/jvm/functions/Function1;

    .line 26
    sget-object v13, Le11;->a:Le11;

    invoke-static {v13, v15}, LFB1;->o0(Lh11;Lkotlin/jvm/functions/Function1;)Lh11;

    move-result-object v17

    .line 27
    check-cast v7, LLl1;

    invoke-virtual {v7}, LLl1;->h()I

    move-result v7

    move-object/from16 p3, v9

    if-lez v7, :cond_8

    .line 28
    iget-wide v8, v1, Lkq;->b:J

    .line 29
    invoke-static {v8, v9}, LqE;->g(J)I

    move-result v1

    if-lt v7, v1, :cond_7

    const v1, -0x4655b85d

    .line 30
    invoke-virtual {v14, v1}, LfC;->Z(I)V

    move v7, v10

    .line 31
    invoke-static {v14}, Luh0;->N(LXB;)LHN1;

    move-result-object v10

    shl-int/lit8 v1, v7, 0x3

    and-int/lit16 v1, v1, 0x380

    or-int/lit8 v15, v1, 0x30

    const/16 v16, 0x8

    move-object v8, v11

    .line 32
    const-string v11, "footer"

    const/4 v13, 0x0

    invoke-static/range {v10 .. v16}, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt;->access$handleScrollCommand(LHN1;Ljava/lang/String;Lkotlin/jvm/functions/Function1;ZLXB;II)V

    .line 33
    invoke-virtual {v8}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen;->getFooterScrollValue$adapty_ui_release()Lcom/adapty/ui/internal/utils/TwoWayBinding;

    move-result-object v11

    or-int/lit8 v15, v1, 0x40

    invoke-static/range {v10 .. v16}, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt;->access$observeScrollValue(LHN1;Lcom/adapty/ui/internal/utils/TwoWayBinding;Lkotlin/jvm/functions/Function1;ZLXB;II)V

    .line 34
    invoke-virtual {v4, v5}, LYC;->a(Ljava/lang/Object;)Lfv1;

    move-result-object v8

    .line 35
    new-instance v1, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderFlatLayoutScreen$3$2$1;

    move-object v4, v3

    move v9, v6

    move-object v3, v10

    move-object v5, v12

    move-object/from16 v6, v17

    invoke-direct/range {v1 .. v7}, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderFlatLayoutScreen$3$2$1;-><init>(Ljq;LHN1;Lcom/adapty/ui/internal/ui/element/UIElement;Lkotlin/jvm/functions/Function1;Lh11;I)V

    const v2, -0x781b7fa1

    invoke-static {v14, v2, v1}, LFB1;->S(LXB;ILEI0;)LwB;

    move-result-object v1

    const/16 v2, 0x38

    .line 36
    invoke-static {v8, v1, v14, v2}, LGz0;->b(Lfv1;Lkotlin/jvm/functions/Function2;LXB;I)V

    .line 37
    invoke-virtual {v14, v9}, LfC;->p(Z)V

    move-object/from16 v2, p3

    goto :goto_5

    :cond_7
    move-object v4, v3

    move v9, v6

    move v7, v10

    :goto_3
    move-object/from16 v6, v17

    goto :goto_4

    :cond_8
    move-object v4, v3

    move v7, v10

    move v9, v6

    goto :goto_3

    :goto_4
    const v1, -0x4655b4cb

    .line 38
    invoke-virtual {v14, v1}, LfC;->Z(I)V

    .line 39
    sget-object v1, LyV0;->i:LDn;

    move-object/from16 v2, p3

    .line 40
    invoke-virtual {v2, v1}, LTA1;->e(Lp7;)Lh11;

    move-result-object v1

    .line 41
    invoke-interface {v1, v6}, Lh11;->then(Lh11;)Lh11;

    move-result-object v1

    .line 42
    invoke-static {v1, v4, v14, v9}, Lcom/adapty/ui/internal/ui/ModifierKt;->fillWithBaseParams(Lh11;Lcom/adapty/ui/internal/ui/element/UIElement;LXB;I)Lh11;

    move-result-object v1

    and-int/lit8 v3, v7, 0x70

    .line 43
    invoke-static {v4, v12, v1, v14, v3}, Lcom/adapty/ui/internal/ui/element/ElementBaseKt;->render(Lcom/adapty/ui/internal/ui/element/UIElement;Lkotlin/jvm/functions/Function1;Lh11;LXB;I)V

    .line 44
    invoke-virtual {v14, v9}, LfC;->p(Z)V

    .line 45
    :goto_5
    invoke-virtual {v14, v9}, LfC;->p(Z)V

    .line 46
    iget-object v1, v0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderFlatLayoutScreen$3;->$screen:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen$Flat;

    invoke-virtual {v1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen;->getOverlays$adapty_ui_release()Ljava/util/List;

    move-result-object v10

    iget-object v11, v0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderFlatLayoutScreen$3;->$dispatch:Lkotlin/jvm/functions/Function1;

    .line 47
    invoke-virtual {v2}, LTA1;->o()Lh11;

    move-result-object v12

    .line 48
    iget v1, v0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderFlatLayoutScreen$3;->$$dirty:I

    and-int/lit8 v1, v1, 0x70

    or-int/lit8 v1, v1, 0x8

    const/4 v15, 0x0

    move-object v13, v14

    move v14, v1

    invoke-static/range {v10 .. v15}, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt;->access$renderAlignedElements(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lh11;LXB;II)V

    return-void
.end method
