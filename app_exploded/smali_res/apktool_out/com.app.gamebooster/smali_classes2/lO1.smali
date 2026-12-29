.class public final LlO1;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:LdO1;

.field public b:Ls9;

.field public c:La90;

.field public d:LFg1;

.field public e:Z

.field public f:Lv71;

.field public final g:LcO1;

.field public final h:LTN1;

.field public i:Z

.field public j:I

.field public k:LFN1;

.field public final l:LiO1;

.field public final m:LjV0;


# direct methods
.method public constructor <init>(LdO1;Ls9;La90;LFg1;ZLv71;LcO1;LTN1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LlO1;->a:LdO1;

    iput-object p2, p0, LlO1;->b:Ls9;

    iput-object p3, p0, LlO1;->c:La90;

    iput-object p4, p0, LlO1;->d:LFg1;

    iput-boolean p5, p0, LlO1;->e:Z

    iput-object p6, p0, LlO1;->f:Lv71;

    iput-object p7, p0, LlO1;->g:LcO1;

    iput-object p8, p0, LlO1;->h:LTN1;

    const/4 p1, 0x1

    iput p1, p0, LlO1;->j:I

    sget-object p1, LRN1;->b:LON1;

    iput-object p1, p0, LlO1;->k:LFN1;

    new-instance p1, LiO1;

    invoke-direct {p1, p0}, LiO1;-><init>(LlO1;)V

    iput-object p1, p0, LlO1;->l:LiO1;

    new-instance p1, LjV0;

    const/16 p2, 0x19

    invoke-direct {p1, p0, p2}, LjV0;-><init>(Ljava/lang/Object;I)V

    iput-object p1, p0, LlO1;->m:LjV0;

    return-void
.end method


# virtual methods
.method public final a(JLAF;)Ljava/lang/Object;
    .locals 11

    instance-of v0, p3, LfO1;

    if-eqz v0, :cond_0

    move-object v0, p3

    check-cast v0, LfO1;

    iget v1, v0, LfO1;->i:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LfO1;->i:I

    goto :goto_0

    :cond_0
    new-instance v0, LfO1;

    invoke-direct {v0, p0, p3}, LfO1;-><init>(LlO1;LAF;)V

    :goto_0
    iget-object p3, v0, LfO1;->g:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LfO1;->i:I

    const/4 v3, 0x0

    const/4 v4, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v4, :cond_1

    iget-object p1, v0, LfO1;->f:LXE1;

    :try_start_0
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    move-object v6, p0

    goto :goto_1

    :catchall_0
    move-exception v0

    move-object p1, v0

    move-object v6, p0

    goto :goto_3

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    new-instance v7, LXE1;

    invoke-direct {v7}, Ljava/lang/Object;-><init>()V

    iput-wide p1, v7, LXE1;->a:J

    iput-boolean v4, p0, LlO1;->i:Z

    :try_start_1
    sget-object p3, LZ31;->a:LZ31;

    new-instance v5, LhO1;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    const/4 v10, 0x0

    move-object v6, p0

    move-wide v8, p1

    :try_start_2
    invoke-direct/range {v5 .. v10}, LhO1;-><init>(LlO1;LXE1;JLyF;)V

    iput-object v7, v0, LfO1;->f:LXE1;

    iput v4, v0, LfO1;->i:I

    invoke-virtual {p0, p3, v5, v0}, LlO1;->f(LZ31;Lkotlin/jvm/functions/Function2;LAF;)Ljava/lang/Object;

    move-result-object p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    if-ne p1, v1, :cond_3

    return-object v1

    :cond_3
    move-object p1, v7

    :goto_1
    iput-boolean v3, v6, LlO1;->i:Z

    iget-wide p1, p1, LXE1;->a:J

    new-instance p3, Ltm2;

    invoke-direct {p3, p1, p2}, Ltm2;-><init>(J)V

    return-object p3

    :catchall_1
    move-exception v0

    :goto_2
    move-object p1, v0

    goto :goto_3

    :catchall_2
    move-exception v0

    move-object v6, p0

    goto :goto_2

    :goto_3
    iput-boolean v3, v6, LlO1;->i:Z

    throw p1
.end method

.method public final b(JZLP32;)Ljava/lang/Object;
    .locals 3

    sget-object v0, LTi2;->a:LTi2;

    if-eqz p3, :cond_0

    iget-object p3, p0, LlO1;->c:La90;

    sget-object v1, LRN1;->a:LNL1;

    instance-of p3, p3, LmO;

    if-eqz p3, :cond_0

    goto :goto_2

    :cond_0
    iget-object p3, p0, LlO1;->d:LFg1;

    sget-object v1, LFg1;->b:LFg1;

    const/4 v2, 0x0

    if-ne p3, v1, :cond_1

    const/4 p3, 0x1

    :goto_0
    invoke-static {p1, p2, v2, v2, p3}, Ltm2;->a(JFFI)J

    move-result-wide p1

    goto :goto_1

    :cond_1
    const/4 p3, 0x2

    goto :goto_0

    :goto_1
    new-instance p3, LjO1;

    const/4 v1, 0x0

    invoke-direct {p3, p0, v1}, LjO1;-><init>(LlO1;LyF;)V

    iget-object v1, p0, LlO1;->b:Ls9;

    if-eqz v1, :cond_3

    iget-object v2, p0, LlO1;->a:LdO1;

    invoke-interface {v2}, LdO1;->d()Z

    move-result v2

    if-nez v2, :cond_2

    iget-object v2, p0, LlO1;->a:LdO1;

    invoke-interface {v2}, LdO1;->c()Z

    move-result v2

    if-eqz v2, :cond_3

    :cond_2
    invoke-virtual {v1, p1, p2, p3, p4}, Ls9;->b(JLjO1;LAF;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    if-ne p1, p2, :cond_4

    return-object p1

    :cond_3
    new-instance v1, LjO1;

    iget-object p3, p3, LjO1;->i:LlO1;

    invoke-direct {v1, p3, p4}, LjO1;-><init>(LlO1;LyF;)V

    iput-wide p1, v1, LjO1;->h:J

    invoke-virtual {v1, v0}, LjO1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    if-ne p1, p2, :cond_4

    return-object p1

    :cond_4
    :goto_2
    return-object v0
.end method

.method public final c(LFN1;JI)J
    .locals 24

    move-object/from16 v0, p0

    move-wide/from16 v1, p2

    iget-object v3, v0, LlO1;->f:Lv71;

    iget-object v3, v3, Lv71;->a:Lz71;

    const/16 v4, 0x10

    const-class v5, Lz71;

    const-string v6, "visitAncestors called on an unattached node"

    const/high16 v7, 0x40000

    const/4 v9, 0x1

    const/4 v10, 0x0

    if-eqz v3, :cond_c

    invoke-virtual {v3}, Lg11;->isAttached()Z

    move-result v11

    if-eqz v11, :cond_c

    invoke-interface {v3}, LJQ;->getNode()Lg11;

    move-result-object v11

    invoke-virtual {v11}, Lg11;->isAttached()Z

    move-result v11

    if-nez v11, :cond_0

    invoke-static {v6}, Lsw0;->b(Ljava/lang/String;)V

    :cond_0
    invoke-interface {v3}, LJQ;->getNode()Lg11;

    move-result-object v11

    invoke-virtual {v11}, Lg11;->getParent$ui()Lg11;

    move-result-object v11

    invoke-static {v3}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object v12

    :goto_0
    if-eqz v12, :cond_b

    iget-object v13, v12, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    iget-object v13, v13, LqN;->g:Ljava/lang/Object;

    check-cast v13, Lg11;

    invoke-virtual {v13}, Lg11;->getAggregateChildKindSet$ui()I

    move-result v13

    and-int/2addr v13, v7

    if-eqz v13, :cond_9

    :goto_1
    if-eqz v11, :cond_9

    invoke-virtual {v11}, Lg11;->getKindSet$ui()I

    move-result v13

    and-int/2addr v13, v7

    if-eqz v13, :cond_8

    move-object v14, v10

    move-object v13, v11

    :goto_2
    if-eqz v13, :cond_8

    instance-of v15, v13, Lze2;

    if-eqz v15, :cond_1

    check-cast v13, Lze2;

    iget-object v15, v3, Lz71;->d:Ljava/lang/String;

    move/from16 v16, v7

    invoke-interface {v13}, Lze2;->c()Ljava/lang/Object;

    move-result-object v7

    invoke-static {v15, v7}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_7

    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v7

    if-ne v5, v7, :cond_7

    goto/16 :goto_7

    :cond_1
    move/from16 v16, v7

    invoke-virtual {v13}, Lg11;->getKindSet$ui()I

    move-result v7

    and-int v7, v7, v16

    if-eqz v7, :cond_7

    instance-of v7, v13, LLQ;

    if-eqz v7, :cond_7

    move-object v7, v13

    check-cast v7, LLQ;

    iget-object v7, v7, LLQ;->b:Lg11;

    const/4 v15, 0x0

    :goto_3
    if-eqz v7, :cond_6

    invoke-virtual {v7}, Lg11;->getKindSet$ui()I

    move-result v17

    and-int v17, v17, v16

    if-eqz v17, :cond_5

    add-int/lit8 v15, v15, 0x1

    if-ne v15, v9, :cond_2

    move-object v13, v7

    goto :goto_4

    :cond_2
    if-nez v14, :cond_3

    new-instance v14, LX31;

    new-array v8, v4, [Lg11;

    invoke-direct {v14, v8}, LX31;-><init>([Ljava/lang/Object;)V

    :cond_3
    if-eqz v13, :cond_4

    invoke-virtual {v14, v13}, LX31;->b(Ljava/lang/Object;)V

    move-object v13, v10

    :cond_4
    invoke-virtual {v14, v7}, LX31;->b(Ljava/lang/Object;)V

    :cond_5
    :goto_4
    invoke-virtual {v7}, Lg11;->getChild$ui()Lg11;

    move-result-object v7

    goto :goto_3

    :cond_6
    if-ne v15, v9, :cond_7

    :goto_5
    move/from16 v7, v16

    goto :goto_2

    :cond_7
    invoke-static {v14}, LIK1;->M(LX31;)Lg11;

    move-result-object v13

    goto :goto_5

    :cond_8
    move/from16 v16, v7

    invoke-virtual {v11}, Lg11;->getParent$ui()Lg11;

    move-result-object v11

    move/from16 v7, v16

    goto :goto_1

    :cond_9
    move/from16 v16, v7

    invoke-virtual {v12}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v12

    if-eqz v12, :cond_a

    iget-object v7, v12, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    if-eqz v7, :cond_a

    iget-object v7, v7, LqN;->f:Ljava/lang/Object;

    check-cast v7, Lw52;

    move-object v11, v7

    goto :goto_6

    :cond_a
    move-object v11, v10

    :goto_6
    move/from16 v7, v16

    goto/16 :goto_0

    :cond_b
    move/from16 v16, v7

    move-object v13, v10

    :goto_7
    check-cast v13, Lz71;

    goto :goto_8

    :cond_c
    move/from16 v16, v7

    move-object v13, v10

    :goto_8
    move/from16 v3, p4

    if-eqz v13, :cond_d

    invoke-virtual {v13, v3, v1, v2}, Lz71;->v(IJ)J

    move-result-wide v11

    goto :goto_9

    :cond_d
    const-wide/16 v11, 0x0

    :goto_9
    invoke-static {v1, v2, v11, v12}, Lsd1;->f(JJ)J

    move-result-wide v1

    iget-object v13, v0, LlO1;->d:LFg1;

    sget-object v14, LFg1;->b:LFg1;

    const/4 v15, 0x0

    if-ne v13, v14, :cond_e

    invoke-static {v1, v2, v9, v15}, Lsd1;->a(JIF)J

    move-result-wide v13

    goto :goto_a

    :cond_e
    const/4 v13, 0x2

    invoke-static {v1, v2, v13, v15}, Lsd1;->a(JIF)J

    move-result-wide v13

    :goto_a
    invoke-virtual {v0, v13, v14}, LlO1;->e(J)J

    move-result-wide v13

    invoke-virtual {v0, v13, v14}, LlO1;->g(J)F

    move-result v13

    move-object/from16 v14, p1

    invoke-interface {v14, v13}, LFN1;->a(F)F

    move-result v13

    invoke-virtual {v0, v13}, LlO1;->h(F)J

    move-result-wide v13

    invoke-virtual {v0, v13, v14}, LlO1;->e(J)J

    move-result-wide v13

    iget-object v15, v0, LlO1;->g:LcO1;

    invoke-virtual {v15}, Lg11;->isAttached()Z

    move-result v18

    if-nez v18, :cond_f

    goto :goto_b

    :cond_f
    invoke-static {v15}, LIK1;->t0(LJQ;)LJj1;

    move-result-object v15

    check-cast v15, Landroidx/compose/ui/platform/AndroidComposeView;

    invoke-virtual {v15}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object v15

    :try_start_0
    sget-object v18, Landroidx/compose/ui/platform/AndroidComposeView;->P0:Ljava/lang/reflect/Method;

    if-nez v18, :cond_10

    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v7

    const-string v8, "dispatchOnScrollChanged"

    invoke-virtual {v7, v8, v10}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v7

    invoke-virtual {v7, v9}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    sput-object v7, Landroidx/compose/ui/platform/AndroidComposeView;->P0:Ljava/lang/reflect/Method;

    :cond_10
    sget-object v7, Landroidx/compose/ui/platform/AndroidComposeView;->P0:Ljava/lang/reflect/Method;

    if-eqz v7, :cond_11

    invoke-virtual {v7, v15, v10}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :cond_11
    :goto_b
    invoke-static {v1, v2, v13, v14}, Lsd1;->f(JJ)J

    move-result-wide v22

    iget-object v1, v0, LlO1;->f:Lv71;

    iget-object v1, v1, Lv71;->a:Lz71;

    if-eqz v1, :cond_1e

    invoke-virtual {v1}, Lg11;->isAttached()Z

    move-result v2

    if-eqz v2, :cond_1e

    invoke-interface {v1}, LJQ;->getNode()Lg11;

    move-result-object v2

    invoke-virtual {v2}, Lg11;->isAttached()Z

    move-result v2

    if-nez v2, :cond_12

    invoke-static {v6}, Lsw0;->b(Ljava/lang/String;)V

    :cond_12
    invoke-interface {v1}, LJQ;->getNode()Lg11;

    move-result-object v2

    invoke-virtual {v2}, Lg11;->getParent$ui()Lg11;

    move-result-object v2

    invoke-static {v1}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object v6

    :goto_c
    if-eqz v6, :cond_1d

    iget-object v7, v6, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    iget-object v7, v7, LqN;->g:Ljava/lang/Object;

    check-cast v7, Lg11;

    invoke-virtual {v7}, Lg11;->getAggregateChildKindSet$ui()I

    move-result v7

    and-int v7, v7, v16

    if-eqz v7, :cond_1b

    :goto_d
    if-eqz v2, :cond_1b

    invoke-virtual {v2}, Lg11;->getKindSet$ui()I

    move-result v7

    and-int v7, v7, v16

    if-eqz v7, :cond_1a

    move-object v7, v2

    move-object v8, v10

    :goto_e
    if-eqz v7, :cond_1a

    instance-of v15, v7, Lze2;

    if-eqz v15, :cond_13

    check-cast v7, Lze2;

    iget-object v15, v1, Lz71;->d:Ljava/lang/String;

    invoke-interface {v7}, Lze2;->c()Ljava/lang/Object;

    move-result-object v10

    invoke-static {v15, v10}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_19

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v10

    if-ne v5, v10, :cond_19

    move-object v10, v7

    goto :goto_13

    :cond_13
    invoke-virtual {v7}, Lg11;->getKindSet$ui()I

    move-result v10

    and-int v10, v10, v16

    if-eqz v10, :cond_19

    instance-of v10, v7, LLQ;

    if-eqz v10, :cond_19

    move-object v10, v7

    check-cast v10, LLQ;

    iget-object v10, v10, LLQ;->b:Lg11;

    const/4 v15, 0x0

    :goto_f
    if-eqz v10, :cond_18

    invoke-virtual {v10}, Lg11;->getKindSet$ui()I

    move-result v19

    and-int v19, v19, v16

    if-eqz v19, :cond_17

    add-int/lit8 v15, v15, 0x1

    if-ne v15, v9, :cond_14

    move-object v7, v10

    goto :goto_10

    :cond_14
    if-nez v8, :cond_15

    new-instance v8, LX31;

    new-array v9, v4, [Lg11;

    invoke-direct {v8, v9}, LX31;-><init>([Ljava/lang/Object;)V

    :cond_15
    if-eqz v7, :cond_16

    invoke-virtual {v8, v7}, LX31;->b(Ljava/lang/Object;)V

    const/4 v7, 0x0

    :cond_16
    invoke-virtual {v8, v10}, LX31;->b(Ljava/lang/Object;)V

    :cond_17
    :goto_10
    invoke-virtual {v10}, Lg11;->getChild$ui()Lg11;

    move-result-object v10

    const/4 v9, 0x1

    goto :goto_f

    :cond_18
    if-ne v15, v9, :cond_19

    :goto_11
    const/4 v10, 0x0

    goto :goto_e

    :cond_19
    invoke-static {v8}, LIK1;->M(LX31;)Lg11;

    move-result-object v7

    goto :goto_11

    :cond_1a
    invoke-virtual {v2}, Lg11;->getParent$ui()Lg11;

    move-result-object v2

    const/4 v10, 0x0

    goto :goto_d

    :cond_1b
    invoke-virtual {v6}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v6

    if-eqz v6, :cond_1c

    iget-object v2, v6, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    if-eqz v2, :cond_1c

    iget-object v2, v2, LqN;->f:Ljava/lang/Object;

    check-cast v2, Lw52;

    goto :goto_12

    :cond_1c
    const/4 v2, 0x0

    :goto_12
    const/4 v10, 0x0

    goto/16 :goto_c

    :cond_1d
    const/4 v10, 0x0

    :goto_13
    check-cast v10, Lz71;

    move-object/from16 v18, v10

    goto :goto_14

    :cond_1e
    const/16 v18, 0x0

    :goto_14
    if-eqz v18, :cond_1f

    move/from16 v19, v3

    move-wide/from16 v20, v13

    invoke-virtual/range {v18 .. v23}, Lz71;->F(IJJ)J

    move-result-wide v7

    move-wide/from16 v1, v20

    goto :goto_15

    :cond_1f
    move-wide v1, v13

    const-wide/16 v7, 0x0

    :goto_15
    invoke-static {v11, v12, v1, v2}, Lsd1;->g(JJ)J

    move-result-wide v1

    invoke-static {v1, v2, v7, v8}, Lsd1;->g(JJ)J

    move-result-wide v1

    return-wide v1
.end method

.method public final d(F)F
    .locals 1

    iget-boolean v0, p0, LlO1;->e:Z

    if-eqz v0, :cond_0

    const/4 v0, -0x1

    int-to-float v0, v0

    mul-float/2addr p1, v0

    :cond_0
    return p1
.end method

.method public final e(J)J
    .locals 1

    iget-boolean v0, p0, LlO1;->e:Z

    if-eqz v0, :cond_0

    const/high16 v0, -0x40800000    # -1.0f

    invoke-static {v0, p1, p2}, Lsd1;->h(FJ)J

    move-result-wide p1

    :cond_0
    return-wide p1
.end method

.method public final f(LZ31;Lkotlin/jvm/functions/Function2;LAF;)Ljava/lang/Object;
    .locals 3

    iget-object v0, p0, LlO1;->a:LdO1;

    new-instance v1, LkO1;

    const/4 v2, 0x0

    invoke-direct {v1, p0, p2, v2}, LkO1;-><init>(LlO1;Lkotlin/jvm/functions/Function2;LyF;)V

    invoke-interface {v0, p1, v1, p3}, LdO1;->b(LZ31;Lkotlin/jvm/functions/Function2;LAF;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final g(J)F
    .locals 2

    iget-object v0, p0, LlO1;->d:LFg1;

    sget-object v1, LFg1;->b:LFg1;

    if-ne v0, v1, :cond_0

    const/16 v0, 0x20

    shr-long/2addr p1, v0

    :goto_0
    long-to-int p1, p1

    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p1

    return p1

    :cond_0
    const-wide v0, 0xffffffffL

    and-long/2addr p1, v0

    goto :goto_0
.end method

.method public final h(F)J
    .locals 8

    const/4 v0, 0x0

    cmpg-float v1, p1, v0

    if-nez v1, :cond_0

    const-wide/16 v0, 0x0

    return-wide v0

    :cond_0
    iget-object v1, p0, LlO1;->d:LFg1;

    sget-object v2, LFg1;->b:LFg1;

    const-wide v3, 0xffffffffL

    const/16 v5, 0x20

    if-ne v1, v2, :cond_1

    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p1

    int-to-long v1, p1

    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p1

    int-to-long v6, p1

    shl-long v0, v1, v5

    :goto_0
    and-long v2, v6, v3

    or-long/2addr v0, v2

    return-wide v0

    :cond_1
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v0

    int-to-long v0, v0

    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p1

    int-to-long v6, p1

    shl-long/2addr v0, v5

    goto :goto_0
.end method

.method public final i(J)F
    .locals 5

    const-wide v0, 0xffffffffL

    and-long/2addr v0, p1

    long-to-int v0, v0

    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v1

    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    move-result v1

    const/16 v2, 0x20

    shr-long/2addr p1, v2

    long-to-int p1, p1

    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p2

    invoke-static {p2}, Ljava/lang/Math;->abs(F)F

    move-result p2

    float-to-double v1, v1

    float-to-double v3, p2

    invoke-static {v1, v2, v3, v4}, Ljava/lang/Math;->atan2(DD)D

    move-result-wide v1

    double-to-float p2, v1

    float-to-double v1, p2

    const-wide v3, 0x3fe921fb54442d18L    # 0.7853981633974483

    cmpl-double p2, v1, v3

    const/4 v1, 0x0

    if-ltz p2, :cond_1

    iget-object p1, p0, LlO1;->d:LFg1;

    sget-object p2, LFg1;->a:LFg1;

    if-ne p1, p2, :cond_0

    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p1

    return p1

    :cond_0
    return v1

    :cond_1
    iget-object p2, p0, LlO1;->d:LFg1;

    sget-object v0, LFg1;->b:LFg1;

    if-ne p2, v0, :cond_2

    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p1

    return p1

    :cond_2
    return v1
.end method
