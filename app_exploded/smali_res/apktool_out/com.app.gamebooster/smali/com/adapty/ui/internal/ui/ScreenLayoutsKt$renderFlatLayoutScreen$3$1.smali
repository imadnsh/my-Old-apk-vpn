.class final Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderFlatLayoutScreen$3$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderFlatLayoutScreen$3;->invoke(Ljq;LXB;I)V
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

.field final synthetic $contentFillsViewport:Z

.field final synthetic $contentScrollState:LHN1;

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


# direct methods
.method public constructor <init>(ZLcom/adapty/ui/internal/utils/ContentWrapper;LHN1;Lr31;Lkotlin/jvm/functions/Function1;ILr31;LcR;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Lcom/adapty/ui/internal/utils/ContentWrapper;",
            "LHN1;",
            "Lr31;",
            "Lkotlin/jvm/functions/Function1;",
            "I",
            "Lr31;",
            "LcR;",
            ")V"
        }
    .end annotation

    iput-boolean p1, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderFlatLayoutScreen$3$1;->$contentFillsViewport:Z

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderFlatLayoutScreen$3$1;->$contentWrapper:Lcom/adapty/ui/internal/utils/ContentWrapper;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderFlatLayoutScreen$3$1;->$contentScrollState:LHN1;

    iput-object p4, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderFlatLayoutScreen$3$1;->$measuredContentHeightPxState:Lr31;

    iput-object p5, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderFlatLayoutScreen$3$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    iput p6, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderFlatLayoutScreen$3$1;->$$dirty:I

    iput-object p7, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderFlatLayoutScreen$3$1;->$measuredFooterHeightPxState:Lr31;

    iput-object p8, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderFlatLayoutScreen$3$1;->$density:LcR;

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

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderFlatLayoutScreen$3$1;->invoke(LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(LXB;I)V
    .locals 16

    move-object/from16 v0, p0

    and-int/lit8 v1, p2, 0xb

    const/4 v2, 0x2

    if-ne v1, v2, :cond_1

    .line 2
    move-object/from16 v1, p1

    check-cast v1, LfC;

    invoke-virtual {v1}, LfC;->A()Z

    move-result v2

    if-nez v2, :cond_0

    goto :goto_0

    .line 3
    :cond_0
    invoke-virtual {v1}, LfC;->R()V

    return-void

    .line 4
    :cond_1
    :goto_0
    iget-boolean v1, v0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderFlatLayoutScreen$3$1;->$contentFillsViewport:Z

    const/16 v2, 0xe

    const/high16 v3, 0x3f800000    # 1.0f

    sget-object v4, Le11;->a:Le11;

    const/4 v5, 0x1

    const/4 v6, 0x0

    if-eqz v1, :cond_6

    move-object/from16 v1, p1

    check-cast v1, LfC;

    const v7, -0x4655c52f

    invoke-virtual {v1, v7}, LfC;->Z(I)V

    .line 5
    iget-object v7, v0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderFlatLayoutScreen$3$1;->$contentWrapper:Lcom/adapty/ui/internal/utils/ContentWrapper;

    invoke-virtual {v7}, Lcom/adapty/ui/internal/utils/ContentWrapper;->getContentAlign()Lcom/adapty/ui/internal/ui/attributes/Align;

    move-result-object v7

    invoke-static {v7}, Lcom/adapty/ui/internal/ui/attributes/AlignKt;->toComposeHorizontalAlignment(Lcom/adapty/ui/internal/ui/attributes/Align;)Ll7;

    move-result-object v7

    .line 6
    invoke-static {v4, v3}, Landroidx/compose/foundation/layout/b;->d(Lh11;F)Lh11;

    move-result-object v3

    .line 7
    invoke-static {v3}, Lfk0;->P(Lh11;)Lh11;

    move-result-object v3

    .line 8
    iget-object v8, v0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderFlatLayoutScreen$3$1;->$contentScrollState:LHN1;

    invoke-static {v3, v8, v2}, Luh0;->V(Lh11;LHN1;I)Lh11;

    move-result-object v2

    .line 9
    iget-object v3, v0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderFlatLayoutScreen$3$1;->$measuredContentHeightPxState:Lr31;

    iget-object v9, v0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderFlatLayoutScreen$3$1;->$contentWrapper:Lcom/adapty/ui/internal/utils/ContentWrapper;

    iget-object v10, v0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderFlatLayoutScreen$3$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    iget v14, v0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderFlatLayoutScreen$3$1;->$$dirty:I

    iget-object v15, v0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderFlatLayoutScreen$3$1;->$measuredFooterHeightPxState:Lr31;

    iget-object v13, v0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderFlatLayoutScreen$3$1;->$density:LcR;

    .line 10
    sget-object v8, LLh;->c:LW81;

    .line 11
    invoke-static {v8, v7, v1, v6}, LYz;->a(LKh;Ll7;LXB;I)LaA;

    move-result-object v7

    .line 12
    iget-wide v11, v1, LfC;->T:J

    .line 13
    invoke-static {v11, v12}, Ljava/lang/Long;->hashCode(J)I

    move-result v8

    .line 14
    invoke-virtual {v1}, LfC;->l()Lsn1;

    move-result-object v11

    .line 15
    invoke-static {v1, v2}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v2

    .line 16
    sget-object v12, LUB;->S8:LTB;

    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    sget-object v12, LTB;->b:LQC;

    .line 18
    invoke-virtual {v1}, LfC;->c0()V

    .line 19
    iget-boolean v6, v1, LfC;->S:Z

    if-eqz v6, :cond_2

    .line 20
    invoke-virtual {v1, v12}, LfC;->k(Lte0;)V

    goto :goto_1

    .line 21
    :cond_2
    invoke-virtual {v1}, LfC;->m0()V

    .line 22
    :goto_1
    sget-object v6, LTB;->f:LAb;

    .line 23
    invoke-static {v1, v7, v6}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 24
    sget-object v6, LTB;->e:LAb;

    .line 25
    invoke-static {v1, v11, v6}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 26
    sget-object v6, LTB;->g:LAb;

    .line 27
    iget-boolean v7, v1, LfC;->S:Z

    if-nez v7, :cond_3

    .line 28
    invoke-virtual {v1}, LfC;->L()Ljava/lang/Object;

    move-result-object v7

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    invoke-static {v7, v11}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_4

    .line 29
    :cond_3
    invoke-static {v8, v1, v8, v6}, LLz;->s(ILfC;ILAb;)V

    .line 30
    :cond_4
    sget-object v6, LTB;->d:LAb;

    .line 31
    invoke-static {v1, v2, v6}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 32
    move-object v11, v3

    check-cast v11, LLl1;

    invoke-virtual {v11}, LLl1;->h()I

    move-result v12

    .line 33
    invoke-virtual {v9}, Lcom/adapty/ui/internal/utils/ContentWrapper;->getContent()Lcom/adapty/ui/internal/ui/element/UIElement;

    move-result-object v2

    new-instance v8, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderFlatLayoutScreen$3$1$1$1;

    invoke-direct/range {v8 .. v14}, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderFlatLayoutScreen$3$1$1$1;-><init>(Lcom/adapty/ui/internal/utils/ContentWrapper;Lkotlin/jvm/functions/Function1;Lr31;ILcR;I)V

    const v3, -0x6d5d72bd

    invoke-static {v1, v3, v8}, LFB1;->S(LXB;ILEI0;)LwB;

    move-result-object v3

    and-int/lit8 v6, v14, 0x70

    or-int/lit16 v6, v6, 0x180

    invoke-static {v2, v10, v3, v1, v6}, Lcom/adapty/ui/internal/ui/element/ElementBaseKt;->withActiveAnimations(Lcom/adapty/ui/internal/ui/element/UIElement;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;LXB;I)V

    .line 34
    check-cast v15, LLl1;

    invoke-virtual {v15}, LLl1;->h()I

    move-result v2

    if-lez v2, :cond_5

    .line 35
    invoke-interface {v13, v2}, LcR;->X(I)F

    move-result v2

    invoke-static {v4, v2}, Landroidx/compose/foundation/layout/b;->e(Lh11;F)Lh11;

    move-result-object v2

    invoke-static {v1, v2}, LGz0;->q(LXB;Lh11;)V

    .line 36
    :cond_5
    invoke-virtual {v1, v5}, LfC;->p(Z)V

    const/4 v2, 0x0

    .line 37
    invoke-virtual {v1, v2}, LfC;->p(Z)V

    return-void

    .line 38
    :cond_6
    move-object/from16 v1, p1

    check-cast v1, LfC;

    const v6, -0x4655be35

    invoke-virtual {v1, v6}, LfC;->Z(I)V

    .line 39
    iget-object v6, v0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderFlatLayoutScreen$3$1;->$contentWrapper:Lcom/adapty/ui/internal/utils/ContentWrapper;

    invoke-virtual {v6}, Lcom/adapty/ui/internal/utils/ContentWrapper;->getContentAlign()Lcom/adapty/ui/internal/ui/attributes/Align;

    move-result-object v6

    invoke-static {v6}, Lcom/adapty/ui/internal/ui/attributes/AlignKt;->toComposeHorizontalAlignment(Lcom/adapty/ui/internal/ui/attributes/Align;)Ll7;

    move-result-object v6

    .line 40
    invoke-static {v4, v3}, Landroidx/compose/foundation/layout/b;->d(Lh11;F)Lh11;

    move-result-object v3

    .line 41
    invoke-static {v3}, Lfk0;->P(Lh11;)Lh11;

    move-result-object v3

    .line 42
    iget-object v7, v0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderFlatLayoutScreen$3$1;->$contentScrollState:LHN1;

    invoke-static {v3, v7, v2}, Luh0;->V(Lh11;LHN1;I)Lh11;

    move-result-object v2

    .line 43
    iget-object v3, v0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderFlatLayoutScreen$3$1;->$contentWrapper:Lcom/adapty/ui/internal/utils/ContentWrapper;

    iget-object v7, v0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderFlatLayoutScreen$3$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    iget v8, v0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderFlatLayoutScreen$3$1;->$$dirty:I

    iget-object v9, v0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderFlatLayoutScreen$3$1;->$measuredFooterHeightPxState:Lr31;

    iget-object v10, v0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderFlatLayoutScreen$3$1;->$density:LcR;

    .line 44
    sget-object v11, LLh;->c:LW81;

    const/4 v12, 0x0

    .line 45
    invoke-static {v11, v6, v1, v12}, LYz;->a(LKh;Ll7;LXB;I)LaA;

    move-result-object v6

    .line 46
    iget-wide v11, v1, LfC;->T:J

    .line 47
    invoke-static {v11, v12}, Ljava/lang/Long;->hashCode(J)I

    move-result v11

    .line 48
    invoke-virtual {v1}, LfC;->l()Lsn1;

    move-result-object v12

    .line 49
    invoke-static {v1, v2}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v2

    .line 50
    sget-object v13, LUB;->S8:LTB;

    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 51
    sget-object v13, LTB;->b:LQC;

    .line 52
    invoke-virtual {v1}, LfC;->c0()V

    .line 53
    iget-boolean v14, v1, LfC;->S:Z

    if-eqz v14, :cond_7

    .line 54
    invoke-virtual {v1, v13}, LfC;->k(Lte0;)V

    goto :goto_2

    .line 55
    :cond_7
    invoke-virtual {v1}, LfC;->m0()V

    .line 56
    :goto_2
    sget-object v13, LTB;->f:LAb;

    .line 57
    invoke-static {v1, v6, v13}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 58
    sget-object v6, LTB;->e:LAb;

    .line 59
    invoke-static {v1, v12, v6}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 60
    sget-object v6, LTB;->g:LAb;

    .line 61
    iget-boolean v12, v1, LfC;->S:Z

    if-nez v12, :cond_8

    .line 62
    invoke-virtual {v1}, LfC;->L()Ljava/lang/Object;

    move-result-object v12

    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    invoke-static {v12, v13}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v12

    if-nez v12, :cond_9

    .line 63
    :cond_8
    invoke-static {v11, v1, v11, v6}, LLz;->s(ILfC;ILAb;)V

    .line 64
    :cond_9
    sget-object v6, LTB;->d:LAb;

    .line 65
    invoke-static {v1, v2, v6}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 66
    invoke-virtual {v3}, Lcom/adapty/ui/internal/utils/ContentWrapper;->getContent()Lcom/adapty/ui/internal/ui/element/UIElement;

    move-result-object v2

    new-instance v6, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderFlatLayoutScreen$3$1$2$1;

    invoke-direct {v6, v3, v7, v8}, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderFlatLayoutScreen$3$1$2$1;-><init>(Lcom/adapty/ui/internal/utils/ContentWrapper;Lkotlin/jvm/functions/Function1;I)V

    const v3, 0x33a9529a

    invoke-static {v1, v3, v6}, LFB1;->S(LXB;ILEI0;)LwB;

    move-result-object v3

    and-int/lit8 v6, v8, 0x70

    or-int/lit16 v6, v6, 0x180

    invoke-static {v2, v7, v3, v1, v6}, Lcom/adapty/ui/internal/ui/element/ElementBaseKt;->withActiveAnimations(Lcom/adapty/ui/internal/ui/element/UIElement;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;LXB;I)V

    .line 67
    check-cast v9, LLl1;

    invoke-virtual {v9}, LLl1;->h()I

    move-result v2

    if-lez v2, :cond_a

    .line 68
    invoke-interface {v10, v2}, LcR;->X(I)F

    move-result v2

    invoke-static {v4, v2}, Landroidx/compose/foundation/layout/b;->e(Lh11;F)Lh11;

    move-result-object v2

    invoke-static {v1, v2}, LGz0;->q(LXB;Lh11;)V

    .line 69
    :cond_a
    invoke-virtual {v1, v5}, LfC;->p(Z)V

    const/4 v2, 0x0

    .line 70
    invoke-virtual {v1, v2}, LfC;->p(Z)V

    return-void
.end method
