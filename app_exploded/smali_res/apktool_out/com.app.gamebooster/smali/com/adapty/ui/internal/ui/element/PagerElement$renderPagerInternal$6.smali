.class final Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$6;
.super LEI0;
.source "SourceFile"

# interfaces
.implements LHe0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/PagerElement;->renderPagerInternal(Lkotlin/jvm/functions/Function1;Lh11;LXB;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$6$WhenMappings;
    }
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

.field final synthetic $modifier:Lh11;

.field final synthetic $pagerState:LXk1;

.field final synthetic $pages:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/element/UIElement;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic this$0:Lcom/adapty/ui/internal/ui/element/PagerElement;


# direct methods
.method public constructor <init>(Lh11;ILcom/adapty/ui/internal/ui/element/PagerElement;LXk1;Lkotlin/jvm/functions/Function1;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lh11;",
            "I",
            "Lcom/adapty/ui/internal/ui/element/PagerElement;",
            "LXk1;",
            "Lkotlin/jvm/functions/Function1;",
            "Ljava/util/List<",
            "+",
            "Lcom/adapty/ui/internal/ui/element/UIElement;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$6;->$modifier:Lh11;

    iput p2, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$6;->$$dirty:I

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$6;->this$0:Lcom/adapty/ui/internal/ui/element/PagerElement;

    iput-object p4, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$6;->$pagerState:LXk1;

    iput-object p5, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$6;->$dispatch:Lkotlin/jvm/functions/Function1;

    iput-object p6, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$6;->$pages:Ljava/util/List;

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

    invoke-virtual {p0, p1, p2, p3}, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$6;->invoke(Ljq;LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(Ljq;LXB;I)V
    .locals 19

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v4, p2

    sget-object v7, LyV0;->o:LBn;

    sget-object v2, LyV0;->f:LDn;

    const-string v3, "$this$BoxWithConstraints"

    invoke-static {v1, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    and-int/lit8 v3, p3, 0xe

    if-nez v3, :cond_1

    move-object v3, v4

    check-cast v3, LfC;

    invoke-virtual {v3, v1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_0

    const/4 v3, 0x4

    goto :goto_0

    :cond_0
    const/4 v3, 0x2

    :goto_0
    or-int v3, p3, v3

    goto :goto_1

    :cond_1
    move/from16 v3, p3

    :goto_1
    and-int/lit8 v3, v3, 0x5b

    const/16 v6, 0x12

    if-ne v3, v6, :cond_3

    .line 2
    move-object v3, v4

    check-cast v3, LfC;

    invoke-virtual {v3}, LfC;->A()Z

    move-result v6

    if-nez v6, :cond_2

    goto :goto_2

    .line 3
    :cond_2
    invoke-virtual {v3}, LfC;->R()V

    return-void

    .line 4
    :cond_3
    :goto_2
    check-cast v1, Lkq;

    .line 5
    iget-wide v8, v1, Lkq;->b:J

    .line 6
    invoke-static {v8, v9}, LqE;->c(J)Z

    move-result v1

    .line 7
    iget-object v3, v0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$6;->$modifier:Lh11;

    iget-object v9, v0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$6;->this$0:Lcom/adapty/ui/internal/ui/element/PagerElement;

    iget-object v10, v0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$6;->$pagerState:LXk1;

    iget v13, v0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$6;->$$dirty:I

    iget-object v11, v0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$6;->$dispatch:Lkotlin/jvm/functions/Function1;

    iget-object v12, v0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$6;->$pages:Ljava/util/List;

    .line 8
    sget-object v6, LLh;->c:LW81;

    .line 9
    sget-object v8, LyV0;->n:LBn;

    const/4 v14, 0x0

    .line 10
    invoke-static {v6, v8, v4, v14}, LYz;->a(LKh;Ll7;LXB;I)LaA;

    move-result-object v6

    .line 11
    invoke-static {v4}, Lrh0;->y(LXB;)I

    move-result v8

    .line 12
    move-object v15, v4

    check-cast v15, LfC;

    .line 13
    invoke-virtual {v15}, LfC;->l()Lsn1;

    move-result-object v14

    .line 14
    invoke-static {v4, v3}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v3

    .line 15
    sget-object v16, LUB;->S8:LTB;

    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    sget-object v5, LTB;->b:LQC;

    .line 17
    invoke-virtual {v15}, LfC;->c0()V

    .line 18
    iget-boolean v0, v15, LfC;->S:Z

    if-eqz v0, :cond_4

    .line 19
    invoke-virtual {v15, v5}, LfC;->k(Lte0;)V

    goto :goto_3

    .line 20
    :cond_4
    invoke-virtual {v15}, LfC;->m0()V

    .line 21
    :goto_3
    sget-object v0, LTB;->f:LAb;

    .line 22
    invoke-static {v4, v6, v0}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 23
    sget-object v0, LTB;->e:LAb;

    .line 24
    invoke-static {v4, v14, v0}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 25
    sget-object v0, LTB;->g:LAb;

    .line 26
    iget-boolean v5, v15, LfC;->S:Z

    if-nez v5, :cond_5

    .line 27
    invoke-virtual {v15}, LfC;->L()Ljava/lang/Object;

    move-result-object v5

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v5, v6}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_6

    .line 28
    :cond_5
    invoke-static {v8, v15, v8, v0}, LLz;->s(ILfC;ILAb;)V

    .line 29
    :cond_6
    sget-object v0, LTB;->d:LAb;

    .line 30
    invoke-static {v4, v3, v0}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    const/4 v0, 0x1

    if-eqz v1, :cond_9

    const/high16 v1, 0x3f800000    # 1.0f

    float-to-double v5, v1

    const-wide/16 v17, 0x0

    cmpl-double v3, v5, v17

    if-lez v3, :cond_7

    goto :goto_4

    .line 31
    :cond_7
    const-string v3, "invalid weight; must be greater than zero"

    .line 32
    invoke-static {v3}, Lqw0;->a(Ljava/lang/String;)V

    .line 33
    :goto_4
    new-instance v3, LeK0;

    const v5, 0x7f7fffff    # Float.MAX_VALUE

    cmpl-float v6, v1, v5

    if-lez v6, :cond_8

    move v1, v5

    :cond_8
    invoke-direct {v3, v1, v0}, LeK0;-><init>(FZ)V

    goto :goto_5

    .line 34
    :cond_9
    sget-object v3, Le11;->a:Le11;

    .line 35
    :goto_5
    sget-object v1, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$6$1$viewportModifier$1;->INSTANCE:Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$6$1$viewportModifier$1;

    invoke-static {v3, v1}, LCg2;->W(Lh11;Lkotlin/jvm/functions/Function1;)Lh11;

    move-result-object v1

    .line 36
    sget-object v3, Lcom/adapty/ui/internal/ui/ZeroIntrinsicsModifier;->INSTANCE:Lcom/adapty/ui/internal/ui/ZeroIntrinsicsModifier;

    invoke-interface {v1, v3}, Lh11;->then(Lh11;)Lh11;

    move-result-object v1

    .line 37
    invoke-virtual {v9}, Lcom/adapty/ui/internal/ui/element/PagerElement;->getPagerIndicator$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/PagerIndicator;

    move-result-object v3

    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/attributes/PagerIndicator;->getVAlign()Lcom/adapty/ui/internal/ui/attributes/VerticalAlign;

    move-result-object v3

    sget-object v5, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$6$WhenMappings;->$EnumSwitchMapping$0:[I

    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    move-result v3

    aget v3, v5, v3

    if-eq v3, v0, :cond_b

    const/4 v5, 0x2

    if-eq v3, v5, :cond_a

    const v1, -0x67e9446c

    .line 38
    invoke-virtual {v15, v1}, LfC;->Z(I)V

    const/4 v1, 0x0

    .line 39
    invoke-virtual {v15, v1}, LfC;->p(Z)V

    goto/16 :goto_6

    :cond_a
    const v3, -0x67e9482b

    .line 40
    invoke-virtual {v15, v3}, LfC;->Z(I)V

    .line 41
    new-instance v8, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$6$1$2;

    invoke-direct/range {v8 .. v13}, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$6$1$2;-><init>(Lcom/adapty/ui/internal/ui/element/PagerElement;LXk1;Lkotlin/jvm/functions/Function1;Ljava/util/List;I)V

    const v3, -0xd568799

    invoke-static {v4, v3, v8}, LFB1;->S(LXB;ILEI0;)LwB;

    move-result-object v3

    const/16 v5, 0xc30

    const/4 v6, 0x4

    invoke-static/range {v1 .. v6}, Lpe0;->c(Lh11;Lp7;LwB;LXB;II)V

    .line 42
    invoke-virtual {v9}, Lcom/adapty/ui/internal/ui/element/PagerElement;->getPagerIndicator$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/PagerIndicator;

    move-result-object v3

    .line 43
    new-instance v4, LVk0;

    invoke-direct {v4, v7}, LVk0;-><init>(LBn;)V

    shl-int/lit8 v1, v13, 0x3

    and-int/lit16 v1, v1, 0x1c00

    or-int/lit8 v6, v1, 0x40

    const/4 v7, 0x0

    move-object/from16 v5, p2

    move-object v1, v9

    move-object v2, v10

    .line 44
    invoke-static/range {v1 .. v7}, Lcom/adapty/ui/internal/ui/element/PagerElement;->access$renderHorizontalPagerIndicator(Lcom/adapty/ui/internal/ui/element/PagerElement;LXk1;Lcom/adapty/ui/internal/ui/attributes/PagerIndicator;Lh11;LXB;II)V

    const/4 v1, 0x0

    .line 45
    invoke-virtual {v15, v1}, LfC;->p(Z)V

    goto :goto_6

    :cond_b
    move-object/from16 v16, v1

    move-object v14, v2

    const v1, -0x67e94bfa

    .line 46
    invoke-virtual {v15, v1}, LfC;->Z(I)V

    .line 47
    invoke-virtual {v9}, Lcom/adapty/ui/internal/ui/element/PagerElement;->getPagerIndicator$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/PagerIndicator;

    move-result-object v3

    .line 48
    new-instance v4, LVk0;

    invoke-direct {v4, v7}, LVk0;-><init>(LBn;)V

    shl-int/lit8 v1, v13, 0x3

    and-int/lit16 v1, v1, 0x1c00

    or-int/lit8 v6, v1, 0x40

    const/4 v7, 0x0

    move-object/from16 v5, p2

    move-object v1, v9

    move-object v2, v10

    .line 49
    invoke-static/range {v1 .. v7}, Lcom/adapty/ui/internal/ui/element/PagerElement;->access$renderHorizontalPagerIndicator(Lcom/adapty/ui/internal/ui/element/PagerElement;LXk1;Lcom/adapty/ui/internal/ui/attributes/PagerIndicator;Lh11;LXB;II)V

    move-object v4, v5

    .line 50
    new-instance v8, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$6$1$1;

    invoke-direct/range {v8 .. v13}, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$6$1$1;-><init>(Lcom/adapty/ui/internal/ui/element/PagerElement;LXk1;Lkotlin/jvm/functions/Function1;Ljava/util/List;I)V

    const v1, 0xb637b3e

    invoke-static {v4, v1, v8}, LFB1;->S(LXB;ILEI0;)LwB;

    move-result-object v3

    const/16 v5, 0xc30

    const/4 v6, 0x4

    move-object v2, v14

    move-object/from16 v1, v16

    invoke-static/range {v1 .. v6}, Lpe0;->c(Lh11;Lp7;LwB;LXB;II)V

    const/4 v1, 0x0

    .line 51
    invoke-virtual {v15, v1}, LfC;->p(Z)V

    .line 52
    :goto_6
    invoke-virtual {v15, v0}, LfC;->p(Z)V

    return-void
.end method
