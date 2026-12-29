.class final Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3;
.super LEI0;
.source "SourceFile"

# interfaces
.implements LHe0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/ScreenLayoutsKt;->renderHeroLayoutScreen(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen$Hero;Lkotlin/jvm/functions/Function1;LXB;I)V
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

.field final synthetic $coverHeight:F

.field final synthetic $dispatch:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation
.end field

.field final synthetic $measuredContentHeightPxState:Lr31;

.field final synthetic $measuredFooterHeightPxState:Lr31;

.field final synthetic $screen:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen$Hero;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen$Hero;Lkotlin/jvm/functions/Function1;IFLr31;Lr31;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen$Hero;",
            "Lkotlin/jvm/functions/Function1;",
            "IF",
            "Lr31;",
            "Lr31;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3;->$screen:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen$Hero;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3;->$dispatch:Lkotlin/jvm/functions/Function1;

    iput p3, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3;->$$dirty:I

    iput p4, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3;->$coverHeight:F

    iput-object p5, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3;->$measuredFooterHeightPxState:Lr31;

    iput-object p6, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3;->$measuredContentHeightPxState:Lr31;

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

    invoke-virtual {p0, p1, p2, p3}, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3;->invoke(Ljq;LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(Ljq;LXB;I)V
    .locals 28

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
    iget-object v1, v0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3;->$screen:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen$Hero;

    invoke-virtual {v1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen;->getBackgrounds$adapty_ui_release()Ljava/util/List;

    move-result-object v3

    iget-object v4, v0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3;->$dispatch:Lkotlin/jvm/functions/Function1;

    move-object v1, v2

    check-cast v1, Lkq;

    iget-wide v10, v1, Lkq;->b:J

    sget-object v12, LTA1;->b:LTA1;

    .line 5
    invoke-virtual {v12}, LTA1;->o()Lh11;

    move-result-object v5

    .line 6
    iget v1, v0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3;->$$dirty:I

    and-int/lit8 v1, v1, 0x70

    or-int/lit8 v7, v1, 0x8

    const/4 v8, 0x0

    move-object/from16 v6, p2

    invoke-static/range {v3 .. v8}, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt;->access$renderAlignedElements(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lh11;LXB;II)V

    move-object v7, v6

    .line 7
    sget-object v1, LyV0;->f:LDn;

    const/high16 v3, 0x3f800000    # 1.0f

    .line 8
    sget-object v13, Le11;->a:Le11;

    invoke-static {v13, v3}, Landroidx/compose/foundation/layout/b;->d(Lh11;F)Lh11;

    move-result-object v3

    .line 9
    iget v4, v0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3;->$coverHeight:F

    invoke-static {v3, v4}, Landroidx/compose/foundation/layout/b;->e(Lh11;F)Lh11;

    move-result-object v3

    .line 10
    iget-object v4, v0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3;->$screen:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen$Hero;

    iget-object v5, v0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3;->$dispatch:Lkotlin/jvm/functions/Function1;

    iget v6, v0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3;->$$dirty:I

    const/4 v14, 0x0

    .line 11
    invoke-static {v14, v1}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v1

    .line 12
    invoke-static {v7}, Lrh0;->y(LXB;)I

    move-result v8

    .line 13
    move-object v15, v7

    check-cast v15, LfC;

    .line 14
    invoke-virtual {v15}, LfC;->l()Lsn1;

    move-result-object v9

    .line 15
    invoke-static {v7, v3}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v3

    .line 16
    sget-object v16, LUB;->S8:LTB;

    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    sget-object v14, LTB;->b:LQC;

    .line 18
    invoke-virtual {v15}, LfC;->c0()V

    .line 19
    iget-boolean v2, v15, LfC;->S:Z

    if-eqz v2, :cond_4

    .line 20
    invoke-virtual {v15, v14}, LfC;->k(Lte0;)V

    goto :goto_3

    .line 21
    :cond_4
    invoke-virtual {v15}, LfC;->m0()V

    .line 22
    :goto_3
    sget-object v2, LTB;->f:LAb;

    .line 23
    invoke-static {v7, v1, v2}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 24
    sget-object v1, LTB;->e:LAb;

    .line 25
    invoke-static {v7, v9, v1}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 26
    sget-object v1, LTB;->g:LAb;

    .line 27
    iget-boolean v2, v15, LfC;->S:Z

    if-nez v2, :cond_5

    .line 28
    invoke-virtual {v15}, LfC;->L()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-static {v2, v9}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_6

    .line 29
    :cond_5
    invoke-static {v8, v15, v8, v1}, LLz;->s(ILfC;ILAb;)V

    .line 30
    :cond_6
    sget-object v1, LTB;->d:LAb;

    .line 31
    invoke-static {v7, v3, v1}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 32
    invoke-virtual {v4}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen$Hero;->getCover$adapty_ui_release()Lcom/adapty/ui/internal/ui/element/BoxElement;

    move-result-object v1

    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/element/BoxElement;->getContent()Lcom/adapty/ui/internal/ui/element/UIElement;

    move-result-object v1

    and-int/lit8 v2, v6, 0x70

    invoke-static {v1, v5, v7, v2}, Lcom/adapty/ui/internal/ui/element/ElementBaseKt;->render(Lcom/adapty/ui/internal/ui/element/UIElement;Lkotlin/jvm/functions/Function1;LXB;I)V

    const/4 v1, 0x1

    .line 33
    invoke-virtual {v15, v1}, LfC;->p(Z)V

    .line 34
    invoke-static {v10, v11}, LqE;->g(J)I

    move-result v22

    .line 35
    iget-object v2, v0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3;->$screen:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen$Hero;

    invoke-virtual {v2}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen$Hero;->getContentWrapper$adapty_ui_release()Lcom/adapty/ui/internal/utils/ContentWrapper;

    move-result-object v17

    .line 36
    invoke-virtual/range {v17 .. v17}, Lcom/adapty/ui/internal/utils/ContentWrapper;->getOffset()Lcom/adapty/ui/internal/ui/attributes/Offset;

    move-result-object v2

    const/4 v14, 0x0

    if-eqz v2, :cond_7

    invoke-virtual {v2}, Lcom/adapty/ui/internal/ui/attributes/Offset;->getY()Lcom/adapty/ui/internal/ui/attributes/DimUnit;

    move-result-object v2

    goto :goto_4

    :cond_7
    move-object v2, v14

    :goto_4
    const v3, 0x7553aa7c

    invoke-virtual {v15, v3}, LfC;->Z(I)V

    const/16 v3, 0x30

    if-nez v2, :cond_8

    move-object v4, v14

    :goto_5
    const/4 v2, 0x0

    goto :goto_6

    :cond_8
    sget-object v4, Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;->Y:Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;

    invoke-static {v2, v4, v7, v3}, Lcom/adapty/ui/internal/ui/attributes/DimUnitKt;->toExactDp(Lcom/adapty/ui/internal/ui/attributes/DimUnit;Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;LXB;I)F

    move-result v2

    .line 37
    new-instance v4, LGV;

    invoke-direct {v4, v2}, LGV;-><init>(F)V

    goto :goto_5

    .line 38
    :goto_6
    invoke-virtual {v15, v2}, LfC;->p(Z)V

    if-eqz v4, :cond_9

    .line 39
    iget v4, v4, LGV;->a:F

    goto :goto_7

    :cond_9
    int-to-float v4, v2

    .line 40
    :goto_7
    iget v2, v0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3;->$coverHeight:F

    .line 41
    new-instance v5, LGV;

    invoke-direct {v5, v2}, LGV;-><init>(F)V

    .line 42
    invoke-virtual {v15, v5}, LfC;->f(Ljava/lang/Object;)Z

    move-result v5

    .line 43
    invoke-virtual {v15}, LfC;->L()Ljava/lang/Object;

    move-result-object v6

    .line 44
    sget-object v8, LWB;->a:LZ81;

    if-nez v5, :cond_a

    if-ne v6, v8, :cond_c

    :cond_a
    add-float/2addr v2, v4

    const/4 v4, 0x0

    int-to-float v5, v4

    cmpg-float v4, v2, v5

    if-gez v4, :cond_b

    move v2, v5

    .line 45
    :cond_b
    new-instance v6, LGV;

    invoke-direct {v6, v2}, LGV;-><init>(F)V

    .line 46
    invoke-virtual {v15, v6}, LfC;->j0(Ljava/lang/Object;)V

    .line 47
    :cond_c
    check-cast v6, LGV;

    .line 48
    iget v2, v6, LGV;->a:F

    .line 49
    invoke-virtual/range {v17 .. v17}, Lcom/adapty/ui/internal/utils/ContentWrapper;->getOffset()Lcom/adapty/ui/internal/ui/attributes/Offset;

    move-result-object v4

    if-nez v4, :cond_d

    goto :goto_8

    :cond_d
    invoke-virtual {v4, v1}, Lcom/adapty/ui/internal/ui/attributes/Offset;->setConsumed(Z)V

    .line 50
    :goto_8
    sget-object v1, LTC;->h:LD02;

    .line 51
    invoke-virtual {v15, v1}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v1

    .line 52
    move-object/from16 v20, v1

    check-cast v20, LcR;

    .line 53
    invoke-virtual/range {v17 .. v17}, Lcom/adapty/ui/internal/utils/ContentWrapper;->getContent()Lcom/adapty/ui/internal/ui/element/UIElement;

    move-result-object v1

    invoke-static {v1}, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt;->access$declaresScreenMinHeight(Lcom/adapty/ui/internal/ui/element/UIElement;)Z

    move-result v24

    .line 54
    invoke-static {v7}, Luh0;->N(LXB;)LHN1;

    move-result-object v18

    .line 55
    iget-object v5, v0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3;->$dispatch:Lkotlin/jvm/functions/Function1;

    iget v1, v0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3;->$$dirty:I

    shl-int/lit8 v1, v1, 0x3

    and-int/lit16 v1, v1, 0x380

    or-int/2addr v1, v3

    const/16 v9, 0x8

    const-string v4, "content"

    const/4 v6, 0x0

    move-object v3, v8

    move v8, v1

    move-object v1, v3

    move-object/from16 v3, v18

    invoke-static/range {v3 .. v9}, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt;->access$handleScrollCommand(LHN1;Ljava/lang/String;Lkotlin/jvm/functions/Function1;ZLXB;II)V

    .line 56
    iget-object v4, v0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3;->$screen:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen$Hero;

    invoke-virtual {v4}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen;->getContentScrollValue$adapty_ui_release()Lcom/adapty/ui/internal/utils/TwoWayBinding;

    move-result-object v4

    iget-object v5, v0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3;->$dispatch:Lkotlin/jvm/functions/Function1;

    iget v6, v0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3;->$$dirty:I

    shl-int/lit8 v6, v6, 0x3

    and-int/lit16 v6, v6, 0x380

    or-int/lit8 v8, v6, 0x40

    const/4 v6, 0x0

    move-object/from16 v7, p2

    invoke-static/range {v3 .. v9}, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt;->access$observeScrollValue(LHN1;Lcom/adapty/ui/internal/utils/TwoWayBinding;Lkotlin/jvm/functions/Function1;ZLXB;II)V

    .line 57
    invoke-virtual/range {v17 .. v17}, Lcom/adapty/ui/internal/utils/ContentWrapper;->getWrapperProps()Lcom/adapty/ui/internal/ui/element/BaseProps;

    move-result-object v21

    .line 58
    new-instance v16, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3$renderScrollColumn$1;

    iget-object v4, v0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3;->$measuredFooterHeightPxState:Lr31;

    iget-object v5, v0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3;->$measuredContentHeightPxState:Lr31;

    iget-object v6, v0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3;->$dispatch:Lkotlin/jvm/functions/Function1;

    iget v8, v0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3;->$$dirty:I

    move/from16 v19, v2

    move-object/from16 v23, v4

    move-object/from16 v25, v5

    move-object/from16 v26, v6

    move/from16 v27, v8

    invoke-direct/range {v16 .. v27}, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3$renderScrollColumn$1;-><init>(Lcom/adapty/ui/internal/utils/ContentWrapper;LHN1;FLcR;Lcom/adapty/ui/internal/ui/element/BaseProps;ILr31;ZLr31;Lkotlin/jvm/functions/Function1;I)V

    move-object/from16 v3, v16

    move-object/from16 v2, v21

    const v4, -0x7a91a9b6

    invoke-static {v7, v4, v3}, LFB1;->S(LXB;ILEI0;)LwB;

    move-result-object v3

    if-eqz v2, :cond_e

    const v4, 0x7553bb25

    .line 59
    invoke-virtual {v15, v4}, LfC;->Z(I)V

    .line 60
    iget-object v4, v0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3;->$dispatch:Lkotlin/jvm/functions/Function1;

    new-instance v5, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3$2;

    invoke-direct {v5, v3}, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3$2;-><init>(Lkotlin/jvm/functions/Function2;)V

    const v3, -0x435e488

    invoke-static {v7, v3, v5}, LFB1;->S(LXB;ILEI0;)LwB;

    move-result-object v3

    iget v5, v0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3;->$$dirty:I

    and-int/lit8 v5, v5, 0x70

    or-int/lit16 v5, v5, 0x188

    invoke-static {v2, v4, v3, v7, v5}, Lcom/adapty/ui/internal/ui/element/ElementBaseKt;->withActiveAnimations(Lcom/adapty/ui/internal/ui/element/BaseProps;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;LXB;I)V

    const/4 v2, 0x0

    .line 61
    invoke-virtual {v15, v2}, LfC;->p(Z)V

    goto :goto_9

    :cond_e
    const/4 v2, 0x0

    const v4, 0x7553bb88

    .line 62
    invoke-virtual {v15, v4}, LfC;->Z(I)V

    const/4 v4, 0x6

    .line 63
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v3, v7, v4}, LwB;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 64
    invoke-virtual {v15, v2}, LfC;->p(Z)V

    .line 65
    :goto_9
    iget-object v2, v0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3;->$screen:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen$Hero;

    invoke-virtual {v2}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen$Hero;->getFooter$adapty_ui_release()Lcom/adapty/ui/internal/ui/element/UIElement;

    move-result-object v2

    const v3, 0x7553bbcd

    invoke-virtual {v15, v3}, LfC;->Z(I)V

    if-nez v2, :cond_f

    move-object v8, v7

    const/4 v2, 0x0

    goto/16 :goto_a

    :cond_f
    iget-object v3, v0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3;->$measuredFooterHeightPxState:Lr31;

    iget-object v5, v0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3;->$dispatch:Lkotlin/jvm/functions/Function1;

    iget v4, v0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3;->$$dirty:I

    iget-object v6, v0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3;->$screen:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen$Hero;

    .line 66
    invoke-virtual {v15, v3}, LfC;->f(Ljava/lang/Object;)Z

    move-result v8

    .line 67
    invoke-virtual {v15}, LfC;->L()Ljava/lang/Object;

    move-result-object v9

    if-nez v8, :cond_10

    if-ne v9, v1, :cond_11

    .line 68
    :cond_10
    new-instance v9, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3$3$footerSizeProbe$1$1;

    invoke-direct {v9, v3}, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3$3$footerSizeProbe$1$1;-><init>(Lr31;)V

    .line 69
    invoke-virtual {v15, v9}, LfC;->j0(Ljava/lang/Object;)V

    .line 70
    :cond_11
    check-cast v9, Lkotlin/jvm/functions/Function1;

    .line 71
    invoke-static {v13, v9}, LFB1;->o0(Lh11;Lkotlin/jvm/functions/Function1;)Lh11;

    move-result-object v1

    .line 72
    check-cast v3, LLl1;

    invoke-virtual {v3}, LLl1;->h()I

    move-result v3

    if-lez v3, :cond_12

    .line 73
    invoke-static {v10, v11}, LqE;->g(J)I

    move-result v8

    if-lt v3, v8, :cond_12

    const v3, -0x1c73b2f0

    .line 74
    invoke-virtual {v15, v3}, LfC;->Z(I)V

    .line 75
    invoke-static {v7}, Luh0;->N(LXB;)LHN1;

    move-result-object v3

    shl-int/lit8 v8, v4, 0x3

    and-int/lit16 v10, v8, 0x380

    or-int/lit8 v8, v10, 0x30

    const/16 v9, 0x8

    move v11, v4

    .line 76
    const-string v4, "footer"

    move-object v13, v6

    const/4 v6, 0x0

    invoke-static/range {v3 .. v9}, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt;->access$handleScrollCommand(LHN1;Ljava/lang/String;Lkotlin/jvm/functions/Function1;ZLXB;II)V

    .line 77
    invoke-virtual {v13}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen;->getFooterScrollValue$adapty_ui_release()Lcom/adapty/ui/internal/utils/TwoWayBinding;

    move-result-object v4

    or-int/lit8 v8, v10, 0x40

    move-object/from16 v7, p2

    invoke-static/range {v3 .. v9}, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt;->access$observeScrollValue(LHN1;Lcom/adapty/ui/internal/utils/TwoWayBinding;Lkotlin/jvm/functions/Function1;ZLXB;II)V

    move-object v8, v7

    .line 78
    sget-object v4, LDj1;->a:LYC;

    .line 79
    invoke-virtual {v4, v14}, LYC;->a(Ljava/lang/Object;)Lfv1;

    move-result-object v9

    move-object v6, v1

    .line 80
    new-instance v1, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3$3$1;

    move-object v4, v2

    move v7, v11

    move-object/from16 v2, p1

    invoke-direct/range {v1 .. v7}, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3$3$1;-><init>(Ljq;LHN1;Lcom/adapty/ui/internal/ui/element/UIElement;Lkotlin/jvm/functions/Function1;Lh11;I)V

    const v2, -0x4941d698

    invoke-static {v8, v2, v1}, LFB1;->S(LXB;ILEI0;)LwB;

    move-result-object v1

    const/16 v2, 0x38

    .line 81
    invoke-static {v9, v1, v8, v2}, LGz0;->b(Lfv1;Lkotlin/jvm/functions/Function2;LXB;I)V

    const/4 v2, 0x0

    .line 82
    invoke-virtual {v15, v2}, LfC;->p(Z)V

    goto :goto_a

    :cond_12
    move-object v6, v1

    move v11, v4

    move-object v8, v7

    move-object v4, v2

    const/4 v2, 0x0

    const v1, -0x1c73af5e

    .line 83
    invoke-virtual {v15, v1}, LfC;->Z(I)V

    .line 84
    sget-object v1, LyV0;->i:LDn;

    .line 85
    invoke-virtual {v12, v1}, LTA1;->e(Lp7;)Lh11;

    move-result-object v1

    .line 86
    invoke-interface {v1, v6}, Lh11;->then(Lh11;)Lh11;

    move-result-object v1

    .line 87
    invoke-static {v1, v4, v8, v2}, Lcom/adapty/ui/internal/ui/ModifierKt;->fillWithBaseParams(Lh11;Lcom/adapty/ui/internal/ui/element/UIElement;LXB;I)Lh11;

    move-result-object v1

    and-int/lit8 v3, v11, 0x70

    .line 88
    invoke-static {v4, v5, v1, v8, v3}, Lcom/adapty/ui/internal/ui/element/ElementBaseKt;->render(Lcom/adapty/ui/internal/ui/element/UIElement;Lkotlin/jvm/functions/Function1;Lh11;LXB;I)V

    .line 89
    invoke-virtual {v15, v2}, LfC;->p(Z)V

    .line 90
    :goto_a
    invoke-virtual {v15, v2}, LfC;->p(Z)V

    .line 91
    iget-object v1, v0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3;->$screen:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen$Hero;

    invoke-virtual {v1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen;->getOverlays$adapty_ui_release()Ljava/util/List;

    move-result-object v1

    iget-object v2, v0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3;->$dispatch:Lkotlin/jvm/functions/Function1;

    .line 92
    invoke-virtual {v12}, LTA1;->o()Lh11;

    move-result-object v3

    .line 93
    iget v4, v0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3;->$$dirty:I

    and-int/lit8 v4, v4, 0x70

    or-int/lit8 v5, v4, 0x8

    const/4 v6, 0x0

    move-object v4, v8

    invoke-static/range {v1 .. v6}, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt;->access$renderAlignedElements(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lh11;LXB;II)V

    return-void
.end method
