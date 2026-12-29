.class public final LVY0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LBL0;

.field public final b:LHw0;


# direct methods
.method public constructor <init>(LBL0;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LVY0;->a:LBL0;

    new-instance v0, LHw0;

    iget-object p1, p1, LBL0;->a:Ljava/lang/Object;

    check-cast p1, LMR;

    iget-object v1, p1, LMR;->b:Ljava/lang/Object;

    check-cast v1, Ls11;

    iget-object p1, p1, LMR;->l:Ljava/lang/Object;

    check-cast p1, LTs;

    invoke-direct {v0, v1, p1}, LHw0;-><init>(Ls11;LTs;)V

    iput-object v0, p0, LVY0;->b:LHw0;

    return-void
.end method


# virtual methods
.method public final a(LlM;)LG;
    .locals 4

    instance-of v0, p1, LUj1;

    if-eqz v0, :cond_0

    new-instance v0, LSu1;

    check-cast p1, LUj1;

    check-cast p1, LVj1;

    iget-object p1, p1, LVj1;->f:LRc0;

    iget-object v1, p0, LVY0;->a:LBL0;

    iget-object v2, v1, LBL0;->b:Ljava/lang/Object;

    check-cast v2, Lq41;

    iget-object v3, v1, LBL0;->d:Ljava/lang/Object;

    check-cast v3, LQU1;

    iget-object v1, v1, LBL0;->g:Ljava/lang/Object;

    check-cast v1, LZR;

    invoke-direct {v0, p1, v2, v3, v1}, LSu1;-><init>(LRc0;Lq41;LQU1;LIX1;)V

    return-object v0

    :cond_0
    instance-of v0, p1, LXR;

    if-eqz v0, :cond_1

    check-cast p1, LXR;

    iget-object p1, p1, LXR;->u:LRu1;

    return-object p1

    :cond_1
    const/4 p1, 0x0

    return-object p1
.end method

.method public final b(LOf0;II)LUd;
    .locals 3

    sget-object v0, LT80;->c:LQ80;

    invoke-virtual {v0, p2}, LQ80;->f(I)Ljava/lang/Boolean;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    if-nez p2, :cond_0

    sget-object p1, LW81;->c:LTd;

    return-object p1

    :cond_0
    new-instance p2, Lt91;

    iget-object v0, p0, LVY0;->a:LBL0;

    iget-object v0, v0, LBL0;->a:Ljava/lang/Object;

    check-cast v0, LMR;

    iget-object v0, v0, LMR;->a:Ljava/lang/Object;

    check-cast v0, LyR0;

    new-instance v1, LSY0;

    const/4 v2, 0x0

    invoke-direct {v1, p0, p1, p3, v2}, LSY0;-><init>(LVY0;LD1;II)V

    invoke-direct {p2, v0, v1}, Lt91;-><init>(LyR0;Lte0;)V

    return-object p2
.end method

.method public final c(Lsu1;Z)LUd;
    .locals 3

    sget-object v0, LT80;->c:LQ80;

    iget v1, p1, Lsu1;->d:I

    invoke-virtual {v0, v1}, LQ80;->f(I)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_0

    sget-object p1, LW81;->c:LTd;

    return-object p1

    :cond_0
    new-instance v0, Lt91;

    iget-object v1, p0, LVY0;->a:LBL0;

    iget-object v1, v1, LBL0;->a:Ljava/lang/Object;

    check-cast v1, LMR;

    iget-object v1, v1, LMR;->a:Ljava/lang/Object;

    check-cast v1, LyR0;

    new-instance v2, LTY0;

    invoke-direct {v2, p0, p2, p1}, LTY0;-><init>(LVY0;ZLsu1;)V

    invoke-direct {v0, v1, v2}, Lt91;-><init>(LyR0;Lte0;)V

    return-object v0
.end method

.method public final d(LXt1;Z)LPR;
    .locals 14

    move-object v6, p1

    iget-object v12, p0, LVY0;->a:LBL0;

    iget-object v0, v12, LBL0;->c:Ljava/lang/Object;

    check-cast v0, LlM;

    const-string v1, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor"

    invoke-static {v0, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v1, v0

    check-cast v1, Ldx;

    new-instance v0, LPR;

    iget v2, v6, LXt1;->d:I

    const/4 v13, 0x1

    invoke-virtual {p0, p1, v2, v13}, LVY0;->b(LOf0;II)LUd;

    move-result-object v3

    iget-object v2, v12, LBL0;->b:Ljava/lang/Object;

    move-object v7, v2

    check-cast v7, Lq41;

    iget-object v2, v12, LBL0;->d:Ljava/lang/Object;

    move-object v8, v2

    check-cast v8, LQU1;

    iget-object v2, v12, LBL0;->e:Ljava/lang/Object;

    move-object v9, v2

    check-cast v9, LBm2;

    iget-object v2, v12, LBL0;->g:Ljava/lang/Object;

    move-object v10, v2

    check-cast v10, LZR;

    const/4 v2, 0x0

    const/4 v5, 0x1

    const/4 v11, 0x0

    move/from16 v4, p2

    invoke-direct/range {v0 .. v11}, LPR;-><init>(Ldx;LzE;LUd;ZILXt1;Lq41;LQU1;LBm2;LZR;LIX1;)V

    sget-object v2, Ls00;->a:Ls00;

    invoke-static {v12, v0, v2}, LBL0;->b(LBL0;LoM;Ljava/util/List;)LBL0;

    move-result-object v2

    iget-object v2, v2, LBL0;->i:Ljava/lang/Object;

    check-cast v2, LVY0;

    iget-object v3, v6, LXt1;->e:Ljava/util/List;

    const-string v4, "getValueParameterList(...)"

    invoke-static {v3, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v2, v3, p1, v13}, LVY0;->g(Ljava/util/List;LOf0;I)Ljava/util/List;

    move-result-object v2

    sget-object v3, LT80;->d:LR80;

    iget v4, v6, LXt1;->d:I

    invoke-virtual {v3, v4}, LR80;->d(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LQu1;

    invoke-static {v3}, Lje0;->v(LQu1;)LJR;

    move-result-object v3

    invoke-virtual {v0, v2, v3}, LYw;->V0(Ljava/util/List;LJR;)V

    invoke-interface {v1}, Ldx;->h()LKU1;

    move-result-object v2

    invoke-virtual {v0, v2}, LYe0;->R0(LKU1;)V

    invoke-interface {v1}, LQY0;->Z()Z

    move-result v1

    iput-boolean v1, v0, LYe0;->s:Z

    sget-object v1, LT80;->o:LQ80;

    iget v2, v6, LXt1;->d:I

    invoke-virtual {v1, v2}, LQ80;->f(I)Ljava/lang/Boolean;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    xor-int/2addr v1, v13

    iput-boolean v1, v0, LYe0;->w:Z

    return-object v0
.end method

.method public final e(Lku1;)LkS;
    .locals 28

    move-object/from16 v0, p0

    move-object/from16 v7, p1

    sget-object v13, LW81;->c:LTd;

    iget-object v14, v0, LVY0;->a:LBL0;

    iget-object v1, v14, LBL0;->b:Ljava/lang/Object;

    check-cast v1, Lq41;

    iget-object v2, v14, LBL0;->d:Ljava/lang/Object;

    move-object v9, v2

    check-cast v9, LQU1;

    const-string v2, "proto"

    invoke-static {v7, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget v2, v7, Lku1;->c:I

    const/4 v15, 0x1

    and-int/2addr v2, v15

    if-ne v2, v15, :cond_0

    iget v2, v7, Lku1;->d:I

    goto :goto_0

    :cond_0
    iget v2, v7, Lku1;->e:I

    and-int/lit8 v3, v2, 0x3f

    shr-int/lit8 v2, v2, 0x8

    shl-int/lit8 v2, v2, 0x6

    add-int/2addr v2, v3

    :goto_0
    invoke-virtual {v0, v7, v2, v15}, LVY0;->b(LOf0;II)LUd;

    move-result-object v4

    iget v3, v7, Lku1;->c:I

    and-int/lit8 v5, v3, 0x20

    const/16 v6, 0x20

    if-ne v5, v6, :cond_1

    goto :goto_1

    :cond_1
    const/16 v5, 0x40

    and-int/2addr v3, v5

    if-ne v3, v5, :cond_2

    :goto_1
    new-instance v3, LNR;

    iget-object v5, v14, LBL0;->a:Ljava/lang/Object;

    check-cast v5, LMR;

    iget-object v5, v5, LMR;->a:Ljava/lang/Object;

    check-cast v5, LyR0;

    new-instance v6, LSY0;

    const/4 v8, 0x1

    invoke-direct {v6, v0, v7, v15, v8}, LSY0;-><init>(LVY0;LD1;II)V

    invoke-direct {v3, v5, v6}, LNR;-><init>(LV02;Lte0;)V

    goto :goto_2

    :cond_2
    move-object v3, v13

    :goto_2
    iget-object v5, v14, LBL0;->c:Ljava/lang/Object;

    check-cast v5, LlM;

    invoke-static {v5}, LIR;->g(LlM;)LRc0;

    move-result-object v5

    iget v6, v7, Lku1;->f:I

    invoke-static {v1, v6}, Lbv2;->w(Lq41;I)Lo41;

    move-result-object v6

    invoke-virtual {v5, v6}, LRc0;->a(Lo41;)LRc0;

    move-result-object v5

    sget-object v6, LN32;->a:LRc0;

    invoke-virtual {v5, v6}, LRc0;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_3

    sget-object v5, LBm2;->b:LBm2;

    :goto_3
    move-object v10, v5

    goto :goto_4

    :cond_3
    iget-object v5, v14, LBL0;->e:Ljava/lang/Object;

    check-cast v5, LBm2;

    goto :goto_3

    :goto_4
    new-instance v16, LkS;

    iget-object v5, v14, LBL0;->c:Ljava/lang/Object;

    check-cast v5, LlM;

    iget v6, v7, Lku1;->f:I

    invoke-static {v1, v6}, Lbv2;->w(Lq41;I)Lo41;

    move-result-object v1

    sget-object v6, LT80;->p:LR80;

    invoke-virtual {v6, v2}, LR80;->d(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Llu1;

    invoke-static {v6}, Lje0;->G(Llu1;)I

    move-result v6

    iget-object v8, v14, LBL0;->b:Ljava/lang/Object;

    check-cast v8, Lq41;

    iget-object v11, v14, LBL0;->g:Ljava/lang/Object;

    check-cast v11, LZR;

    move-object v12, v3

    const/4 v3, 0x0

    move-object/from16 v17, v12

    const/4 v12, 0x0

    move/from16 v26, v2

    move-object v2, v5

    move-object/from16 v15, v17

    move-object v5, v1

    move-object/from16 v1, v16

    invoke-direct/range {v1 .. v12}, LkS;-><init>(LlM;LAU1;LUd;Lo41;ILku1;Lq41;LQU1;LBm2;LZR;LIX1;)V

    iget-object v2, v7, Lku1;->i:Ljava/util/List;

    const-string v3, "getTypeParameterList(...)"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v14, v1, v2}, LBL0;->b(LBL0;LoM;Ljava/util/List;)LBL0;

    move-result-object v2

    iget-object v3, v2, LBL0;->h:Ljava/lang/Object;

    check-cast v3, Lrg2;

    invoke-static {v7, v9}, Lpe0;->L(Lku1;LQU1;)LCu1;

    move-result-object v4

    const/4 v5, 0x0

    if-eqz v4, :cond_4

    invoke-virtual {v3, v4}, Lrg2;->g(LCu1;)LtI0;

    move-result-object v4

    if-eqz v4, :cond_4

    invoke-static {v1, v4, v15}, Lqh2;->A(Lkt;LtI0;LUd;)LhK0;

    move-result-object v4

    move-object/from16 v17, v4

    goto :goto_5

    :cond_4
    move-object/from16 v17, v5

    :goto_5
    iget-object v4, v14, LBL0;->c:Ljava/lang/Object;

    check-cast v4, LlM;

    instance-of v6, v4, Ldx;

    if-eqz v6, :cond_5

    check-cast v4, Ldx;

    goto :goto_6

    :cond_5
    move-object v4, v5

    :goto_6
    if-eqz v4, :cond_6

    invoke-interface {v4}, Ldx;->s0()LhK0;

    move-result-object v4

    move-object/from16 v18, v4

    goto :goto_7

    :cond_6
    move-object/from16 v18, v5

    :goto_7
    invoke-static {v7, v9}, Lpe0;->k(Lku1;LQU1;)Ljava/util/List;

    move-result-object v4

    check-cast v4, Ljava/lang/Iterable;

    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    const/4 v8, 0x0

    :goto_8
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_9

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    add-int/lit8 v11, v8, 0x1

    if-ltz v8, :cond_8

    check-cast v10, LCu1;

    invoke-virtual {v3, v10}, Lrg2;->g(LCu1;)LtI0;

    move-result-object v10

    invoke-static {v1, v10, v5, v13, v8}, Lqh2;->u(Lkt;LtI0;Lo41;LUd;I)LhK0;

    move-result-object v8

    if-eqz v8, :cond_7

    invoke-virtual {v6, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_7
    move v8, v11

    goto :goto_8

    :cond_8
    invoke-static {}, LUv2;->p0()V

    throw v5

    :cond_9
    invoke-virtual {v3}, Lrg2;->b()Ljava/util/List;

    move-result-object v20

    iget-object v2, v2, LBL0;->i:Ljava/lang/Object;

    check-cast v2, LVY0;

    iget-object v4, v7, Lku1;->p:Ljava/util/List;

    const-string v5, "getValueParameterList(...)"

    invoke-static {v4, v5}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v5, 0x1

    invoke-virtual {v2, v4, v7, v5}, LVY0;->g(Ljava/util/List;LOf0;I)Ljava/util/List;

    move-result-object v21

    invoke-static {v7, v9}, Lpe0;->S(Lku1;LQU1;)LCu1;

    move-result-object v2

    invoke-virtual {v3, v2}, Lrg2;->g(LCu1;)LtI0;

    move-result-object v22

    sget-object v2, LT80;->e:LR80;

    move/from16 v3, v26

    invoke-virtual {v2, v3}, LR80;->d(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lmu1;

    invoke-static {v2}, Lbz2;->D(Lmu1;)LN01;

    move-result-object v23

    sget-object v2, LT80;->d:LR80;

    invoke-virtual {v2, v3}, LR80;->d(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LQu1;

    invoke-static {v2}, Lje0;->v(LQu1;)LJR;

    move-result-object v24

    sget-object v25, Lt00;->a:Lt00;

    move-object/from16 v16, v1

    move-object/from16 v19, v6

    invoke-virtual/range {v16 .. v25}, LAU1;->V0(LhK0;LhK0;Ljava/util/List;Ljava/util/List;Ljava/util/List;LtI0;LN01;LJR;Ljava/util/Map;)LAU1;

    sget-object v2, LT80;->q:LQ80;

    invoke-virtual {v2, v3}, LQ80;->f(I)Ljava/lang/Boolean;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    iput-boolean v2, v1, LYe0;->n:Z

    sget-object v2, LT80;->r:LQ80;

    invoke-virtual {v2, v3}, LQ80;->f(I)Ljava/lang/Boolean;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    iput-boolean v2, v1, LYe0;->o:Z

    sget-object v2, LT80;->u:LQ80;

    invoke-virtual {v2, v3}, LQ80;->f(I)Ljava/lang/Boolean;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    iput-boolean v2, v1, LYe0;->p:Z

    sget-object v2, LT80;->s:LQ80;

    invoke-virtual {v2, v3}, LQ80;->f(I)Ljava/lang/Boolean;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    iput-boolean v2, v1, LYe0;->q:Z

    sget-object v2, LT80;->t:LQ80;

    invoke-virtual {v2, v3}, LQ80;->f(I)Ljava/lang/Boolean;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    iput-boolean v2, v1, LYe0;->r:Z

    sget-object v2, LT80;->v:LQ80;

    invoke-virtual {v2, v3}, LQ80;->f(I)Ljava/lang/Boolean;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    iput-boolean v2, v1, LYe0;->v:Z

    sget-object v2, LT80;->w:LQ80;

    invoke-virtual {v2, v3}, LQ80;->f(I)Ljava/lang/Boolean;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    iput-boolean v2, v1, LYe0;->s:Z

    sget-object v2, LT80;->x:LQ80;

    invoke-virtual {v2, v3}, LQ80;->f(I)Ljava/lang/Boolean;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    const/16 v27, 0x1

    xor-int/lit8 v2, v2, 0x1

    iput-boolean v2, v1, LYe0;->w:Z

    iget-object v2, v14, LBL0;->a:Ljava/lang/Object;

    check-cast v2, LMR;

    iget-object v2, v2, LMR;->m:Ljava/lang/Object;

    check-cast v2, LyV0;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-object v1
.end method

.method public final f(Lsu1;Z)LjS;
    .locals 33

    move-object/from16 v0, p0

    move-object/from16 v15, p1

    sget-object v1, LW81;->c:LTd;

    iget-object v2, v0, LVY0;->a:LBL0;

    iget-object v3, v2, LBL0;->b:Ljava/lang/Object;

    check-cast v3, Lq41;

    iget-object v4, v2, LBL0;->d:Ljava/lang/Object;

    move-object/from16 v17, v4

    check-cast v17, LQU1;

    const-string v4, "proto"

    invoke-static {v15, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget v4, v15, Lsu1;->c:I

    const/4 v5, 0x1

    and-int/2addr v4, v5

    const/16 v20, 0x6

    if-ne v4, v5, :cond_0

    iget v4, v15, Lsu1;->d:I

    goto :goto_0

    :cond_0
    iget v4, v15, Lsu1;->e:I

    and-int/lit8 v6, v4, 0x3f

    shr-int/lit8 v4, v4, 0x8

    shl-int/lit8 v4, v4, 0x6

    add-int/2addr v4, v6

    :goto_0
    const/16 v6, 0xa

    if-eqz p2, :cond_3

    iget-object v8, v15, Lsu1;->u:Ljava/util/List;

    const-string v9, "getAnnotationList(...)"

    invoke-static {v8, v9}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v8, Ljava/lang/Iterable;

    new-instance v9, Ljava/util/ArrayList;

    invoke-static {v8, v6}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v10

    invoke-direct {v9, v10}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v8}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v8

    :goto_1
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_1

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, LRt1;

    invoke-static {v10}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v11, v0, LVY0;->b:LHw0;

    invoke-virtual {v11, v10, v3}, LHw0;->f(LRt1;Lq41;)LJd;

    move-result-object v10

    invoke-virtual {v9, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_1
    invoke-virtual {v9}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v8

    if-eqz v8, :cond_2

    move-object v8, v1

    goto :goto_2

    :cond_2
    new-instance v8, LWd;

    const/4 v10, 0x0

    invoke-direct {v8, v9, v10}, LWd;-><init>(Ljava/util/List;I)V

    goto :goto_2

    :cond_3
    const/4 v8, 0x0

    :goto_2
    new-instance v22, LjS;

    iget-object v9, v2, LBL0;->c:Ljava/lang/Object;

    check-cast v9, LlM;

    if-nez v8, :cond_4

    const/4 v8, 0x2

    invoke-virtual {v0, v15, v4, v8}, LVY0;->b(LOf0;II)LUd;

    move-result-object v8

    :cond_4
    sget-object v10, LT80;->e:LR80;

    invoke-virtual {v10, v4}, LR80;->d(I)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lmu1;

    invoke-static {v10}, Lbz2;->D(Lmu1;)LN01;

    move-result-object v10

    sget-object v11, LT80;->d:LR80;

    invoke-virtual {v11, v4}, LR80;->d(I)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, LQu1;

    invoke-static {v11}, Lje0;->v(LQu1;)LJR;

    move-result-object v11

    sget-object v12, LT80;->y:LQ80;

    invoke-virtual {v12, v4}, LQ80;->f(I)Ljava/lang/Boolean;

    move-result-object v12

    invoke-virtual {v12}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v12

    iget v13, v15, Lsu1;->f:I

    invoke-static {v3, v13}, Lbv2;->w(Lq41;I)Lo41;

    move-result-object v3

    sget-object v13, LT80;->p:LR80;

    invoke-virtual {v13, v4}, LR80;->d(I)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Llu1;

    invoke-static {v13}, Lje0;->G(Llu1;)I

    move-result v13

    sget-object v14, LT80;->C:LQ80;

    invoke-virtual {v14, v4}, LQ80;->f(I)Ljava/lang/Boolean;

    move-result-object v14

    invoke-virtual {v14}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v14

    sget-object v5, LT80;->B:LQ80;

    invoke-virtual {v5, v4}, LQ80;->f(I)Ljava/lang/Boolean;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v5

    sget-object v6, LT80;->E:LQ80;

    invoke-virtual {v6, v4}, LQ80;->f(I)Ljava/lang/Boolean;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v6

    sget-object v7, LT80;->F:LQ80;

    invoke-virtual {v7, v4}, LQ80;->f(I)Ljava/lang/Boolean;

    move-result-object v7

    invoke-virtual {v7}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v7

    move-object/from16 v21, v1

    sget-object v1, LT80;->G:LQ80;

    invoke-virtual {v1, v4}, LQ80;->f(I)Ljava/lang/Boolean;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    move/from16 p2, v1

    iget-object v1, v2, LBL0;->b:Ljava/lang/Object;

    check-cast v1, Lq41;

    move-object/from16 v23, v1

    iget-object v1, v2, LBL0;->e:Ljava/lang/Object;

    check-cast v1, LBm2;

    move-object/from16 v24, v1

    iget-object v1, v2, LBL0;->g:Ljava/lang/Object;

    check-cast v1, LZR;

    move/from16 v25, v4

    move-object v4, v8

    move-object v8, v3

    const/4 v3, 0x0

    move-object/from16 v19, v1

    move-object v0, v2

    move-object v2, v9

    move v9, v13

    move-object/from16 v32, v21

    move-object/from16 v1, v22

    move-object/from16 v16, v23

    move-object/from16 v18, v24

    move v13, v7

    move v7, v12

    move v12, v6

    move-object v6, v11

    move v11, v5

    move-object v5, v10

    move v10, v14

    move/from16 v14, p2

    move/from16 p2, v25

    invoke-direct/range {v1 .. v19}, LjS;-><init>(LlM;Lzt1;LUd;LN01;LJR;ZLo41;IZZZZZLsu1;Lq41;LQU1;LBm2;LZR;)V

    move-object/from16 v4, v17

    iget-object v2, v15, Lsu1;->i:Ljava/util/List;

    const-string v3, "getTypeParameterList(...)"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0, v1, v2}, LBL0;->b(LBL0;LoM;Ljava/util/List;)LBL0;

    move-result-object v2

    iget-object v3, v2, LBL0;->h:Ljava/lang/Object;

    check-cast v3, Lrg2;

    sget-object v5, LT80;->z:LQ80;

    move/from16 v6, p2

    invoke-virtual {v5, v6}, LQ80;->f(I)Ljava/lang/Boolean;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v5

    const/4 v7, 0x3

    if-eqz v5, :cond_6

    iget v8, v15, Lsu1;->c:I

    and-int/lit8 v9, v8, 0x20

    const/16 v10, 0x20

    if-ne v9, v10, :cond_5

    goto :goto_3

    :cond_5
    const/16 v9, 0x40

    and-int/2addr v8, v9

    if-ne v8, v9, :cond_6

    :goto_3
    new-instance v8, LNR;

    iget-object v9, v0, LBL0;->a:Ljava/lang/Object;

    check-cast v9, LMR;

    iget-object v9, v9, LMR;->a:Ljava/lang/Object;

    check-cast v9, LyR0;

    new-instance v10, LSY0;

    const/4 v11, 0x1

    move-object/from16 v12, p0

    invoke-direct {v10, v12, v15, v7, v11}, LSY0;-><init>(LVY0;LD1;II)V

    invoke-direct {v8, v9, v10}, LNR;-><init>(LV02;Lte0;)V

    goto :goto_4

    :cond_6
    move-object/from16 v12, p0

    move-object/from16 v8, v32

    :goto_4
    invoke-static {v15, v4}, Lpe0;->T(Lsu1;LQU1;)LCu1;

    move-result-object v9

    invoke-virtual {v3, v9}, Lrg2;->g(LCu1;)LtI0;

    move-result-object v10

    invoke-virtual {v3}, Lrg2;->b()Ljava/util/List;

    move-result-object v11

    iget-object v9, v0, LBL0;->c:Ljava/lang/Object;

    check-cast v9, LlM;

    instance-of v13, v9, Ldx;

    if-eqz v13, :cond_7

    check-cast v9, Ldx;

    goto :goto_5

    :cond_7
    const/4 v9, 0x0

    :goto_5
    if-eqz v9, :cond_8

    invoke-interface {v9}, Ldx;->s0()LhK0;

    move-result-object v9

    move-object v12, v9

    goto :goto_6

    :cond_8
    const/4 v12, 0x0

    :goto_6
    invoke-static {v15, v4}, Lpe0;->M(Lsu1;LQU1;)LCu1;

    move-result-object v9

    if-eqz v9, :cond_9

    invoke-virtual {v3, v9}, Lrg2;->g(LCu1;)LtI0;

    move-result-object v9

    if-eqz v9, :cond_9

    invoke-static {v1, v9, v8}, Lqh2;->A(Lkt;LtI0;LUd;)LhK0;

    move-result-object v8

    move-object v13, v8

    goto :goto_7

    :cond_9
    const/4 v13, 0x0

    :goto_7
    invoke-static {v15, v4}, Lpe0;->l(Lsu1;LQU1;)Ljava/util/List;

    move-result-object v4

    check-cast v4, Ljava/lang/Iterable;

    new-instance v14, Ljava/util/ArrayList;

    const/16 v8, 0xa

    invoke-static {v4, v8}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v8

    invoke-direct {v14, v8}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    const/4 v9, 0x0

    :goto_8
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v16

    if-eqz v16, :cond_b

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v16

    add-int/lit8 v17, v9, 0x1

    if-ltz v9, :cond_a

    move-object/from16 v8, v16

    check-cast v8, LCu1;

    invoke-virtual {v3, v8}, Lrg2;->g(LCu1;)LtI0;

    move-result-object v8

    move-object/from16 v18, v3

    move-object/from16 v7, v32

    const/4 v3, 0x0

    invoke-static {v1, v8, v3, v7, v9}, Lqh2;->u(Lkt;LtI0;Lo41;LUd;I)LhK0;

    move-result-object v8

    invoke-virtual {v14, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move/from16 v9, v17

    move-object/from16 v3, v18

    const/4 v7, 0x3

    goto :goto_8

    :cond_a
    const/4 v3, 0x0

    invoke-static {}, LUv2;->p0()V

    throw v3

    :cond_b
    move-object v9, v1

    const/4 v3, 0x0

    move-object/from16 v1, p0

    invoke-virtual/range {v9 .. v14}, LBt1;->O0(LtI0;Ljava/util/List;LhK0;LhK0;Ljava/util/List;)V

    move-object/from16 v22, v9

    sget-object v4, LT80;->c:LQ80;

    invoke-virtual {v4, v6}, LQ80;->f(I)Ljava/lang/Boolean;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    sget-object v7, LT80;->d:LR80;

    invoke-virtual {v7, v6}, LR80;->d(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, LQu1;

    sget-object v9, LT80;->e:LR80;

    invoke-virtual {v9, v6}, LR80;->d(I)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lmu1;

    invoke-static {v4, v8, v10}, LT80;->b(ZLQu1;Lmu1;)I

    move-result v4

    sget-object v31, LIX1;->j9:Ltd1;

    if-eqz v5, :cond_e

    iget v5, v15, Lsu1;->c:I

    const/16 v8, 0x100

    and-int/2addr v5, v8

    if-ne v5, v8, :cond_c

    iget v5, v15, Lsu1;->q:I

    goto :goto_9

    :cond_c
    move v5, v4

    :goto_9
    sget-object v8, LT80;->K:LQ80;

    invoke-virtual {v8, v5}, LQ80;->f(I)Ljava/lang/Boolean;

    move-result-object v8

    invoke-virtual {v8}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v8

    sget-object v10, LT80;->L:LQ80;

    invoke-virtual {v10, v5}, LQ80;->f(I)Ljava/lang/Boolean;

    move-result-object v10

    invoke-virtual {v10}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v27

    sget-object v10, LT80;->M:LQ80;

    invoke-virtual {v10, v5}, LQ80;->f(I)Ljava/lang/Boolean;

    move-result-object v10

    invoke-virtual {v10}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v28

    const/4 v10, 0x3

    invoke-virtual {v1, v15, v5, v10}, LVY0;->b(LOf0;II)LUd;

    move-result-object v23

    if-eqz v8, :cond_d

    new-instance v21, LCt1;

    invoke-virtual {v9, v5}, LR80;->d(I)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lmu1;

    invoke-static {v10}, Lbz2;->D(Lmu1;)LN01;

    move-result-object v24

    invoke-virtual {v7, v5}, LR80;->d(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LQu1;

    invoke-static {v5}, Lje0;->v(LQu1;)LJR;

    move-result-object v25

    const/4 v5, 0x1

    xor-int/lit8 v26, v8, 0x1

    invoke-virtual/range {v22 .. v22}, LBt1;->b()I

    move-result v29

    const/16 v30, 0x0

    invoke-direct/range {v21 .. v31}, LCt1;-><init>(Lzt1;LUd;LN01;LJR;ZZZILCt1;LIX1;)V

    move-object/from16 v8, v22

    move-object/from16 v10, v21

    goto :goto_a

    :cond_d
    move-object/from16 v8, v22

    move-object/from16 v10, v23

    const/4 v5, 0x1

    invoke-static {v8, v10}, Lqh2;->v(Lzt1;LUd;)LCt1;

    move-result-object v10

    :goto_a
    invoke-virtual {v8}, LBt1;->getReturnType()LtI0;

    move-result-object v11

    invoke-virtual {v10, v11}, LCt1;->K0(LtI0;)V

    goto :goto_b

    :cond_e
    move-object/from16 v8, v22

    const/4 v5, 0x1

    move-object v10, v3

    :goto_b
    sget-object v11, LT80;->A:LQ80;

    invoke-virtual {v11, v6}, LQ80;->f(I)Ljava/lang/Boolean;

    move-result-object v11

    invoke-virtual {v11}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v11

    if-eqz v11, :cond_12

    iget v11, v15, Lsu1;->c:I

    const/16 v12, 0x200

    and-int/2addr v11, v12

    if-ne v11, v12, :cond_f

    iget v4, v15, Lsu1;->r:I

    :cond_f
    sget-object v11, LT80;->K:LQ80;

    invoke-virtual {v11, v4}, LQ80;->f(I)Ljava/lang/Boolean;

    move-result-object v11

    invoke-virtual {v11}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v11

    sget-object v12, LT80;->L:LQ80;

    invoke-virtual {v12, v4}, LQ80;->f(I)Ljava/lang/Boolean;

    move-result-object v12

    invoke-virtual {v12}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v27

    sget-object v12, LT80;->M:LQ80;

    invoke-virtual {v12, v4}, LQ80;->f(I)Ljava/lang/Boolean;

    move-result-object v12

    invoke-virtual {v12}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v28

    const/4 v12, 0x4

    invoke-virtual {v1, v15, v4, v12}, LVY0;->b(LOf0;II)LUd;

    move-result-object v23

    if-eqz v11, :cond_11

    new-instance v21, LIt1;

    invoke-virtual {v9, v4}, LR80;->d(I)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Lmu1;

    invoke-static {v9}, Lbz2;->D(Lmu1;)LN01;

    move-result-object v24

    invoke-virtual {v7, v4}, LR80;->d(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LQu1;

    invoke-static {v4}, Lje0;->v(LQu1;)LJR;

    move-result-object v25

    xor-int/lit8 v26, v11, 0x1

    invoke-virtual {v8}, LBt1;->b()I

    move-result v29

    const/16 v30, 0x0

    move-object/from16 v22, v8

    invoke-direct/range {v21 .. v31}, LIt1;-><init>(Lzt1;LUd;LN01;LJR;ZZZILIt1;LIX1;)V

    move-object/from16 v7, v21

    sget-object v4, Ls00;->a:Ls00;

    invoke-static {v2, v7, v4}, LBL0;->b(LBL0;LoM;Ljava/util/List;)LBL0;

    move-result-object v2

    iget-object v2, v2, LBL0;->i:Ljava/lang/Object;

    check-cast v2, LVY0;

    iget-object v4, v15, Lsu1;->p:LKu1;

    invoke-static {v4}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v4

    invoke-virtual {v2, v4, v15, v12}, LVY0;->g(Ljava/util/List;LOf0;I)Ljava/util/List;

    move-result-object v2

    invoke-static {v2}, Ltz;->j1(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LMl2;

    if-eqz v2, :cond_10

    iput-object v2, v7, LIt1;->n:LMl2;

    goto :goto_c

    :cond_10
    invoke-static/range {v20 .. v20}, LIt1;->t0(I)V

    throw v3

    :cond_11
    move-object/from16 v2, v23

    invoke-static {v8, v2}, Lqh2;->w(Lzt1;LUd;)LIt1;

    move-result-object v7

    goto :goto_c

    :cond_12
    move-object v7, v3

    :goto_c
    sget-object v2, LT80;->D:LQ80;

    invoke-virtual {v2, v6}, LQ80;->f(I)Ljava/lang/Boolean;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-eqz v2, :cond_13

    new-instance v2, LRY0;

    const/4 v4, 0x0

    invoke-direct {v2, v1, v15, v8, v4}, LRY0;-><init>(LVY0;Lsu1;LjS;I)V

    invoke-virtual {v8, v3, v2}, LBt1;->M0(LuR0;Lte0;)V

    :cond_13
    iget-object v0, v0, LBL0;->c:Ljava/lang/Object;

    check-cast v0, LlM;

    instance-of v2, v0, Ldx;

    if-eqz v2, :cond_14

    check-cast v0, Ldx;

    goto :goto_d

    :cond_14
    move-object v0, v3

    :goto_d
    if-eqz v0, :cond_15

    invoke-interface {v0}, Ldx;->b()Lmx;

    move-result-object v0

    goto :goto_e

    :cond_15
    move-object v0, v3

    :goto_e
    sget-object v2, Lmx;->e:Lmx;

    if-ne v0, v2, :cond_16

    new-instance v0, LRY0;

    const/4 v2, 0x1

    invoke-direct {v0, v1, v15, v8, v2}, LRY0;-><init>(LVY0;Lsu1;LjS;I)V

    invoke-virtual {v8, v3, v0}, LBt1;->M0(LuR0;Lte0;)V

    :cond_16
    new-instance v0, Ly60;

    const/4 v2, 0x0

    invoke-virtual {v1, v15, v2}, LVY0;->c(Lsu1;Z)LUd;

    move-result-object v2

    invoke-direct {v0, v2}, LA;-><init>(LUd;)V

    new-instance v2, Ly60;

    invoke-virtual {v1, v15, v5}, LVY0;->c(Lsu1;Z)LUd;

    move-result-object v3

    invoke-direct {v2, v3}, LA;-><init>(LUd;)V

    invoke-virtual {v8, v10, v7, v0, v2}, LBt1;->L0(LCt1;LIt1;Ly60;Ly60;)V

    return-object v8
.end method

.method public final g(Ljava/util/List;LOf0;I)Ljava/util/List;
    .locals 25

    move-object/from16 v1, p0

    iget-object v7, v1, LVY0;->a:LBL0;

    iget-object v0, v7, LBL0;->d:Ljava/lang/Object;

    move-object v8, v0

    check-cast v8, LQU1;

    iget-object v0, v7, LBL0;->h:Ljava/lang/Object;

    move-object v9, v0

    check-cast v9, Lrg2;

    iget-object v0, v7, LBL0;->c:Ljava/lang/Object;

    check-cast v0, LlM;

    const-string v2, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.CallableDescriptor"

    invoke-static {v0, v2}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v11, v0

    check-cast v11, Lkt;

    invoke-interface {v11}, LlM;->f()LlM;

    move-result-object v0

    const-string v2, "getContainingDeclaration(...)"

    invoke-static {v0, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v1, v0}, LVY0;->a(LlM;)LG;

    move-result-object v2

    move-object/from16 v0, p1

    check-cast v0, Ljava/lang/Iterable;

    new-instance v10, Ljava/util/ArrayList;

    const/16 v3, 0xa

    invoke-static {v0, v3}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v3

    invoke-direct {v10, v3}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v22

    const/16 v23, 0x0

    move/from16 v13, v23

    :goto_0
    invoke-interface/range {v22 .. v22}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-interface/range {v22 .. v22}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    add-int/lit8 v24, v13, 0x1

    const/4 v12, 0x0

    if-ltz v13, :cond_3

    move-object v6, v0

    check-cast v6, LKu1;

    iget v0, v6, LKu1;->c:I

    const/4 v3, 0x1

    and-int/2addr v0, v3

    if-ne v0, v3, :cond_0

    iget v0, v6, LKu1;->d:I

    move v14, v0

    goto :goto_1

    :cond_0
    move/from16 v14, v23

    :goto_1
    if-eqz v2, :cond_1

    sget-object v0, LT80;->c:LQ80;

    invoke-virtual {v0, v14}, LQ80;->f(I)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_1

    new-instance v15, Lt91;

    iget-object v0, v7, LBL0;->a:Ljava/lang/Object;

    check-cast v0, LMR;

    iget-object v0, v0, LMR;->a:Ljava/lang/Object;

    check-cast v0, LyR0;

    move-object v3, v0

    new-instance v0, LUY0;

    move/from16 v4, p3

    move v5, v13

    move-object v13, v3

    move-object/from16 v3, p2

    invoke-direct/range {v0 .. v6}, LUY0;-><init>(LVY0;LG;LD1;IILKu1;)V

    invoke-direct {v15, v13, v0}, Lt91;-><init>(LyR0;Lte0;)V

    goto :goto_2

    :cond_1
    move v5, v13

    sget-object v15, LW81;->c:LTd;

    :goto_2
    iget-object v0, v7, LBL0;->b:Ljava/lang/Object;

    check-cast v0, Lq41;

    iget v1, v6, LKu1;->e:I

    invoke-static {v0, v1}, Lbv2;->w(Lq41;I)Lo41;

    move-result-object v0

    invoke-static {v6, v8}, Lpe0;->Z(LKu1;LQU1;)LCu1;

    move-result-object v1

    invoke-virtual {v9, v1}, Lrg2;->g(LCu1;)LtI0;

    move-result-object v16

    sget-object v1, LT80;->H:LQ80;

    invoke-virtual {v1, v14}, LQ80;->f(I)Ljava/lang/Boolean;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v17

    sget-object v1, LT80;->I:LQ80;

    invoke-virtual {v1, v14}, LQ80;->f(I)Ljava/lang/Boolean;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v18

    sget-object v1, LT80;->J:LQ80;

    invoke-virtual {v1, v14}, LQ80;->f(I)Ljava/lang/Boolean;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v19

    invoke-static {v6, v8}, Lpe0;->j0(LKu1;LQU1;)LCu1;

    move-result-object v1

    if-eqz v1, :cond_2

    invoke-virtual {v9, v1}, Lrg2;->g(LCu1;)LtI0;

    move-result-object v12

    :cond_2
    move-object v1, v10

    move-object/from16 v20, v12

    new-instance v10, LMl2;

    const/4 v12, 0x0

    sget-object v21, LIX1;->j9:Ltd1;

    move v13, v5

    move-object v14, v15

    move-object v15, v0

    invoke-direct/range {v10 .. v21}, LMl2;-><init>(Lkt;LMl2;ILUd;Lo41;LtI0;ZZZLtI0;LIX1;)V

    invoke-virtual {v1, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move-object v10, v1

    move/from16 v13, v24

    move-object/from16 v1, p0

    goto/16 :goto_0

    :cond_3
    invoke-static {}, LUv2;->p0()V

    throw v12

    :cond_4
    move-object v1, v10

    invoke-static {v1}, Ltz;->u1(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v0

    return-object v0
.end method
