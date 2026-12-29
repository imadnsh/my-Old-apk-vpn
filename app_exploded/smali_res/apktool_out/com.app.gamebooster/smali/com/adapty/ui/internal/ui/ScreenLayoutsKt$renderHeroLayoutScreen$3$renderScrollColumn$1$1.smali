.class final Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3$renderScrollColumn$1$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3$renderScrollColumn$1;->invoke(LXB;I)V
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
.field final synthetic $$dirty:I

.field final synthetic $boxMaxHeightPx:I

.field final synthetic $contentFillsViewport:Z

.field final synthetic $contentTopPadding:F

.field final synthetic $contentWrapper:Lcom/adapty/ui/internal/utils/ContentWrapper;

.field final synthetic $density:LcR;

.field final synthetic $dispatch:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation
.end field

.field final synthetic $measuredContentHeightPxState:Lr31;

.field final synthetic $measuredFooterHeightPxState:Lr31;

.field final synthetic $scrollState:LHN1;

.field final synthetic $wrapperProps:Lcom/adapty/ui/internal/ui/element/BaseProps;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/utils/ContentWrapper;LHN1;FLcR;Lcom/adapty/ui/internal/ui/element/BaseProps;ILr31;ZLr31;Lkotlin/jvm/functions/Function1;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/utils/ContentWrapper;",
            "LHN1;",
            "F",
            "LcR;",
            "Lcom/adapty/ui/internal/ui/element/BaseProps;",
            "I",
            "Lr31;",
            "Z",
            "Lr31;",
            "Lkotlin/jvm/functions/Function1;",
            "I)V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3$renderScrollColumn$1$1;->$contentWrapper:Lcom/adapty/ui/internal/utils/ContentWrapper;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3$renderScrollColumn$1$1;->$scrollState:LHN1;

    iput p3, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3$renderScrollColumn$1$1;->$contentTopPadding:F

    iput-object p4, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3$renderScrollColumn$1$1;->$density:LcR;

    iput-object p5, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3$renderScrollColumn$1$1;->$wrapperProps:Lcom/adapty/ui/internal/ui/element/BaseProps;

    iput p6, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3$renderScrollColumn$1$1;->$boxMaxHeightPx:I

    iput-object p7, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3$renderScrollColumn$1$1;->$measuredFooterHeightPxState:Lr31;

    iput-boolean p8, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3$renderScrollColumn$1$1;->$contentFillsViewport:Z

    iput-object p9, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3$renderScrollColumn$1$1;->$measuredContentHeightPxState:Lr31;

    iput-object p10, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3$renderScrollColumn$1$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    iput p11, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3$renderScrollColumn$1$1;->$$dirty:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3$renderScrollColumn$1$1;->invoke(LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(LXB;I)V
    .locals 30

    move-object/from16 v0, p0

    move-object/from16 v5, p1

    and-int/lit8 v1, p2, 0xb

    const/4 v2, 0x2

    if-ne v1, v2, :cond_1

    .line 2
    move-object v1, v5

    check-cast v1, LfC;

    invoke-virtual {v1}, LfC;->A()Z

    move-result v3

    if-nez v3, :cond_0

    goto :goto_0

    .line 3
    :cond_0
    invoke-virtual {v1}, LfC;->R()V

    return-void

    .line 4
    :cond_1
    :goto_0
    iget-object v1, v0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3$renderScrollColumn$1$1;->$contentWrapper:Lcom/adapty/ui/internal/utils/ContentWrapper;

    invoke-virtual {v1}, Lcom/adapty/ui/internal/utils/ContentWrapper;->getContentAlign()Lcom/adapty/ui/internal/ui/attributes/Align;

    move-result-object v1

    invoke-static {v1}, Lcom/adapty/ui/internal/ui/attributes/AlignKt;->toComposeHorizontalAlignment(Lcom/adapty/ui/internal/ui/attributes/Align;)Ll7;

    move-result-object v1

    .line 5
    sget-object v3, Le11;->a:Le11;

    const/high16 v4, 0x3f800000    # 1.0f

    invoke-static {v3, v4}, Landroidx/compose/foundation/layout/b;->d(Lh11;F)Lh11;

    move-result-object v6

    .line 6
    invoke-static {v6}, Lfk0;->P(Lh11;)Lh11;

    move-result-object v6

    .line 7
    invoke-static {v6, v4}, Landroidx/compose/foundation/layout/b;->c(Lh11;F)Lh11;

    move-result-object v6

    .line 8
    iget-object v7, v0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3$renderScrollColumn$1$1;->$scrollState:LHN1;

    const/16 v8, 0xe

    invoke-static {v6, v7, v8}, Luh0;->V(Lh11;LHN1;I)Lh11;

    move-result-object v6

    .line 9
    iget v7, v0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3$renderScrollColumn$1$1;->$contentTopPadding:F

    const/16 v8, 0xd

    const/4 v9, 0x0

    invoke-static {v9, v7, v9, v9, v8}, LH02;->d(FFFFI)Ltk1;

    move-result-object v7

    invoke-static {v6, v7}, LH02;->G(Lh11;Lrk1;)Lh11;

    move-result-object v6

    .line 10
    iget-object v7, v0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3$renderScrollColumn$1$1;->$contentWrapper:Lcom/adapty/ui/internal/utils/ContentWrapper;

    invoke-virtual {v7}, Lcom/adapty/ui/internal/utils/ContentWrapper;->getOffset()Lcom/adapty/ui/internal/ui/attributes/Offset;

    move-result-object v7

    const/16 v8, 0x40

    invoke-static {v6, v7, v5, v8}, Lcom/adapty/ui/internal/ui/ModifierKt;->offsetOrSkip(Lh11;Lcom/adapty/ui/internal/ui/attributes/Offset;LXB;I)Lh11;

    move-result-object v6

    .line 11
    iget-object v8, v0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3$renderScrollColumn$1$1;->$density:LcR;

    move v7, v2

    iget-object v2, v0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3$renderScrollColumn$1$1;->$wrapperProps:Lcom/adapty/ui/internal/ui/element/BaseProps;

    iget v10, v0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3$renderScrollColumn$1$1;->$boxMaxHeightPx:I

    iget-object v11, v0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3$renderScrollColumn$1$1;->$contentWrapper:Lcom/adapty/ui/internal/utils/ContentWrapper;

    iget-object v12, v0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3$renderScrollColumn$1$1;->$measuredFooterHeightPxState:Lr31;

    iget v13, v0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3$renderScrollColumn$1$1;->$contentTopPadding:F

    iget-boolean v14, v0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3$renderScrollColumn$1$1;->$contentFillsViewport:Z

    iget-object v15, v0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3$renderScrollColumn$1$1;->$measuredContentHeightPxState:Lr31;

    iget-object v9, v0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3$renderScrollColumn$1$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    iget v7, v0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3$renderScrollColumn$1$1;->$$dirty:I

    move/from16 v17, v4

    .line 12
    sget-object v4, LLh;->c:LW81;

    move/from16 v18, v7

    const/4 v7, 0x0

    .line 13
    invoke-static {v4, v1, v5, v7}, LYz;->a(LKh;Ll7;LXB;I)LaA;

    move-result-object v1

    .line 14
    invoke-static {v5}, Lrh0;->y(LXB;)I

    move-result v4

    .line 15
    move-object v7, v5

    check-cast v7, LfC;

    .line 16
    invoke-virtual {v7}, LfC;->l()Lsn1;

    move-result-object v0

    .line 17
    invoke-static {v5, v6}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v6

    .line 18
    sget-object v20, LUB;->S8:LTB;

    invoke-virtual/range {v20 .. v20}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-object/from16 v20, v11

    .line 19
    sget-object v11, LTB;->b:LQC;

    .line 20
    invoke-virtual {v7}, LfC;->c0()V

    move-object/from16 v21, v2

    .line 21
    iget-boolean v2, v7, LfC;->S:Z

    if-eqz v2, :cond_2

    .line 22
    invoke-virtual {v7, v11}, LfC;->k(Lte0;)V

    goto :goto_1

    .line 23
    :cond_2
    invoke-virtual {v7}, LfC;->m0()V

    .line 24
    :goto_1
    sget-object v2, LTB;->f:LAb;

    .line 25
    invoke-static {v5, v1, v2}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 26
    sget-object v1, LTB;->e:LAb;

    .line 27
    invoke-static {v5, v0, v1}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 28
    sget-object v0, LTB;->g:LAb;

    move-object/from16 v22, v1

    .line 29
    iget-boolean v1, v7, LfC;->S:Z

    if-nez v1, :cond_3

    .line 30
    invoke-virtual {v7}, LfC;->L()Ljava/lang/Object;

    move-result-object v1

    move-object/from16 v23, v2

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-static {v1, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    goto :goto_2

    :cond_3
    move-object/from16 v23, v2

    .line 31
    :goto_2
    invoke-static {v4, v7, v4, v0}, LLz;->s(ILfC;ILAb;)V

    .line 32
    :cond_4
    sget-object v1, LTB;->d:LAb;

    .line 33
    invoke-static {v5, v6, v1}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 34
    invoke-interface {v8, v13}, LcR;->G(F)I

    move-result v2

    sub-int v2, v10, v2

    if-gez v2, :cond_5

    const/4 v2, 0x0

    :cond_5
    invoke-interface {v8, v2}, LcR;->X(I)F

    move-result v2

    if-eqz v21, :cond_6

    int-to-float v4, v10

    mul-float v4, v4, v17

    float-to-int v4, v4

    if-gez v4, :cond_7

    :cond_6
    const/4 v4, 0x0

    .line 35
    :cond_7
    invoke-interface {v8, v4}, LcR;->X(I)F

    move-result v28

    .line 36
    invoke-virtual/range {v20 .. v20}, Lcom/adapty/ui/internal/utils/ContentWrapper;->getContentAlign()Lcom/adapty/ui/internal/ui/attributes/Align;

    move-result-object v6

    invoke-static {v6}, Lcom/adapty/ui/internal/ui/attributes/AlignKt;->toComposeAlignment(Lcom/adapty/ui/internal/ui/attributes/Align;)Lp7;

    move-result-object v10

    move/from16 v6, v17

    .line 37
    invoke-static {v3, v6}, Landroidx/compose/foundation/layout/b;->d(Lh11;F)Lh11;

    move-result-object v13

    const v6, -0x52b5d919

    .line 38
    invoke-virtual {v7, v6}, LfC;->Z(I)V

    if-eqz v21, :cond_8

    .line 39
    invoke-static {v3, v4}, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt;->access$cancelReserveHeight(Lh11;I)Lh11;

    move-result-object v2

    const/16 v6, 0x46

    move-object v4, v7

    const/4 v7, 0x6

    move-object/from16 v16, v1

    move-object v1, v3

    const/4 v3, 0x0

    move-object/from16 v17, v4

    const/4 v4, 0x0

    move-object/from16 v19, v16

    move-object/from16 v16, v12

    move-object/from16 v12, v17

    move/from16 v17, v14

    move-object/from16 v14, v23

    move-object/from16 v23, v19

    move-object/from16 v19, v15

    move-object/from16 v15, v22

    move-object/from16 v22, v8

    move-object v8, v2

    move-object/from16 v2, v21

    move-object/from16 v21, v9

    const/4 v9, 0x0

    .line 40
    invoke-static/range {v1 .. v7}, Lcom/adapty/ui/internal/ui/ModifierKt;->fillWithBaseParams(Lh11;Lcom/adapty/ui/internal/ui/element/BaseProps;ZZLXB;II)Lh11;

    move-result-object v2

    invoke-interface {v8, v2}, Lh11;->then(Lh11;)Lh11;

    move-result-object v24

    const/16 v27, 0x0

    const/16 v29, 0x7

    const/16 v25, 0x0

    const/16 v26, 0x0

    .line 41
    invoke-static/range {v24 .. v29}, LH02;->L(Lh11;FFFFI)Lh11;

    move-result-object v2

    goto :goto_3

    :cond_8
    move-object/from16 v21, v9

    move-object/from16 v16, v12

    move/from16 v17, v14

    move-object/from16 v19, v15

    move-object/from16 v15, v22

    move-object/from16 v14, v23

    const/4 v9, 0x0

    move-object/from16 v23, v1

    move-object v1, v3

    move-object v12, v7

    move-object/from16 v22, v8

    const/4 v3, 0x0

    const/4 v7, 0x2

    .line 42
    invoke-static {v1, v2, v3, v7}, Landroidx/compose/foundation/layout/b;->g(Lh11;FFI)Lh11;

    move-result-object v2

    .line 43
    :goto_3
    invoke-virtual {v12, v9}, LfC;->p(Z)V

    .line 44
    invoke-interface {v13, v2}, Lh11;->then(Lh11;)Lh11;

    move-result-object v2

    .line 45
    invoke-static {v9, v10}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v3

    .line 46
    invoke-static {v5}, Lrh0;->y(LXB;)I

    move-result v4

    .line 47
    invoke-virtual {v12}, LfC;->l()Lsn1;

    move-result-object v6

    .line 48
    invoke-static {v5, v2}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v2

    .line 49
    invoke-virtual {v12}, LfC;->c0()V

    .line 50
    iget-boolean v7, v12, LfC;->S:Z

    if-eqz v7, :cond_9

    .line 51
    invoke-virtual {v12, v11}, LfC;->k(Lte0;)V

    goto :goto_4

    .line 52
    :cond_9
    invoke-virtual {v12}, LfC;->m0()V

    .line 53
    :goto_4
    invoke-static {v5, v3, v14}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 54
    invoke-static {v5, v6, v15}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 55
    iget-boolean v3, v12, LfC;->S:Z

    if-nez v3, :cond_b

    .line 56
    invoke-virtual {v12}, LfC;->L()Ljava/lang/Object;

    move-result-object v3

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v3, v6}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_a

    goto :goto_6

    :cond_a
    :goto_5
    move-object/from16 v0, v23

    goto :goto_7

    .line 57
    :cond_b
    :goto_6
    invoke-static {v4, v12, v4, v0}, LLz;->s(ILfC;ILAb;)V

    goto :goto_5

    .line 58
    :goto_7
    invoke-static {v5, v2, v0}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    if-eqz v17, :cond_f

    const v0, -0xd410847

    .line 59
    invoke-virtual {v12, v0}, LfC;->Z(I)V

    .line 60
    move-object/from16 v15, v19

    check-cast v15, LLl1;

    invoke-virtual {v15}, LLl1;->h()I

    move-result v0

    .line 61
    invoke-virtual/range {v20 .. v20}, Lcom/adapty/ui/internal/utils/ContentWrapper;->getContent()Lcom/adapty/ui/internal/ui/element/UIElement;

    move-result-object v2

    .line 62
    invoke-virtual {v12, v15}, LfC;->f(Ljava/lang/Object;)Z

    move-result v3

    .line 63
    invoke-virtual {v12}, LfC;->L()Ljava/lang/Object;

    move-result-object v4

    if-nez v3, :cond_c

    .line 64
    sget-object v3, LWB;->a:LZ81;

    if-ne v4, v3, :cond_d

    .line 65
    :cond_c
    new-instance v4, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3$renderScrollColumn$1$1$1$1$1$1;

    invoke-direct {v4, v15}, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3$renderScrollColumn$1$1$1$1$1$1;-><init>(Lr31;)V

    .line 66
    invoke-virtual {v12, v4}, LfC;->j0(Ljava/lang/Object;)V

    .line 67
    :cond_d
    check-cast v4, Lkotlin/jvm/functions/Function1;

    .line 68
    invoke-static {v1, v4}, LFB1;->o0(Lh11;Lkotlin/jvm/functions/Function1;)Lh11;

    move-result-object v3

    if-lez v0, :cond_e

    move-object/from16 v4, v22

    .line 69
    invoke-interface {v4, v0}, LcR;->X(I)F

    move-result v0

    invoke-static {v1, v0}, Landroidx/compose/foundation/layout/b;->e(Lh11;F)Lh11;

    move-result-object v0

    goto :goto_8

    :cond_e
    move-object/from16 v4, v22

    const/4 v0, 0x0

    .line 70
    invoke-static {v1, v0}, Lsh0;->n(Lh11;F)Lh11;

    move-result-object v0

    .line 71
    :goto_8
    invoke-interface {v3, v0}, Lh11;->then(Lh11;)Lh11;

    move-result-object v0

    .line 72
    invoke-virtual/range {v20 .. v20}, Lcom/adapty/ui/internal/utils/ContentWrapper;->getContent()Lcom/adapty/ui/internal/ui/element/UIElement;

    move-result-object v3

    invoke-static {v0, v3, v5, v9}, Lcom/adapty/ui/internal/ui/ModifierKt;->fillWithBaseParams(Lh11;Lcom/adapty/ui/internal/ui/element/UIElement;LXB;I)Lh11;

    move-result-object v0

    and-int/lit8 v3, v18, 0x70

    move-object/from16 v6, v21

    .line 73
    invoke-static {v2, v6, v0, v5, v3}, Lcom/adapty/ui/internal/ui/element/ElementBaseKt;->render(Lcom/adapty/ui/internal/ui/element/UIElement;Lkotlin/jvm/functions/Function1;Lh11;LXB;I)V

    .line 74
    invoke-virtual {v12, v9}, LfC;->p(Z)V

    goto :goto_9

    :cond_f
    move-object/from16 v6, v21

    move-object/from16 v4, v22

    const v0, -0xd4103b1

    .line 75
    invoke-virtual {v12, v0}, LfC;->Z(I)V

    .line 76
    invoke-virtual/range {v20 .. v20}, Lcom/adapty/ui/internal/utils/ContentWrapper;->getContent()Lcom/adapty/ui/internal/ui/element/UIElement;

    move-result-object v0

    .line 77
    invoke-virtual/range {v20 .. v20}, Lcom/adapty/ui/internal/utils/ContentWrapper;->getContent()Lcom/adapty/ui/internal/ui/element/UIElement;

    move-result-object v2

    const/4 v3, 0x6

    invoke-static {v1, v2, v5, v3}, Lcom/adapty/ui/internal/ui/ModifierKt;->fillWithBaseParams(Lh11;Lcom/adapty/ui/internal/ui/element/UIElement;LXB;I)Lh11;

    move-result-object v2

    and-int/lit8 v3, v18, 0x70

    .line 78
    invoke-static {v0, v6, v2, v5, v3}, Lcom/adapty/ui/internal/ui/element/ElementBaseKt;->render(Lcom/adapty/ui/internal/ui/element/UIElement;Lkotlin/jvm/functions/Function1;Lh11;LXB;I)V

    .line 79
    invoke-virtual {v12, v9}, LfC;->p(Z)V

    :goto_9
    const/4 v0, 0x1

    .line 80
    invoke-virtual {v12, v0}, LfC;->p(Z)V

    .line 81
    move-object/from16 v2, v16

    check-cast v2, LLl1;

    invoke-virtual {v2}, LLl1;->h()I

    move-result v2

    if-lez v2, :cond_10

    .line 82
    invoke-interface {v4, v2}, LcR;->X(I)F

    move-result v2

    invoke-static {v1, v2}, Landroidx/compose/foundation/layout/b;->e(Lh11;F)Lh11;

    move-result-object v1

    invoke-static {v5, v1}, LGz0;->q(LXB;Lh11;)V

    .line 83
    :cond_10
    invoke-virtual {v12, v0}, LfC;->p(Z)V

    return-void
.end method
