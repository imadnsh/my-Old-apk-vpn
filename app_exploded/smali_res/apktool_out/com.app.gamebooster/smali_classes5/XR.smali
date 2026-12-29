.class public final LXR;
.super LO;
.source "SourceFile"

# interfaces
.implements LlM;


# instance fields
.field public final e:LUt1;

.field public final f:LRn;

.field public final g:LIX1;

.field public final h:Lkx;

.field public final i:LN01;

.field public final j:LJR;

.field public final k:Lmx;

.field public final l:LBL0;

.field public final m:LbZ0;

.field public final n:LVR;

.field public final o:LwM1;

.field public final p:LTs;

.field public final q:LlM;

.field public final r:LuR0;

.field public final s:LvR0;

.field public final t:LuR0;

.field public final u:LRu1;

.field public final v:LUd;


# direct methods
.method public constructor <init>(LBL0;LUt1;Lq41;LRn;LIX1;)V
    .locals 17

    move-object/from16 v1, p0

    move-object/from16 v0, p1

    move-object/from16 v8, p2

    move-object/from16 v3, p3

    move-object/from16 v9, p5

    const-string v2, "outerContext"

    invoke-static {v0, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "classProto"

    invoke-static {v8, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "nameResolver"

    invoke-static {v3, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "sourceElement"

    invoke-static {v9, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v2, v0, LBL0;->a:Ljava/lang/Object;

    check-cast v2, LMR;

    iget-object v2, v2, LMR;->a:Ljava/lang/Object;

    check-cast v2, LyR0;

    iget v4, v8, LUt1;->e:I

    invoke-static {v3, v4}, Lbv2;->u(Lq41;I)Lkx;

    move-result-object v4

    invoke-virtual {v4}, Lkx;->f()Lo41;

    move-result-object v4

    invoke-direct {v1, v2, v4}, LO;-><init>(LV02;Lo41;)V

    iput-object v8, v1, LXR;->e:LUt1;

    move-object/from16 v6, p4

    iput-object v6, v1, LXR;->f:LRn;

    iput-object v9, v1, LXR;->g:LIX1;

    iget v2, v8, LUt1;->e:I

    invoke-static {v3, v2}, Lbv2;->u(Lq41;I)Lkx;

    move-result-object v2

    iput-object v2, v1, LXR;->h:Lkx;

    sget-object v2, LT80;->e:LR80;

    iget v4, v8, LUt1;->d:I

    invoke-virtual {v2, v4}, LR80;->d(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lmu1;

    invoke-static {v2}, Lbz2;->D(Lmu1;)LN01;

    move-result-object v2

    iput-object v2, v1, LXR;->i:LN01;

    sget-object v2, LT80;->d:LR80;

    iget v4, v8, LUt1;->d:I

    invoke-virtual {v2, v4}, LR80;->d(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LQu1;

    invoke-static {v2}, Lje0;->v(LQu1;)LJR;

    move-result-object v2

    iput-object v2, v1, LXR;->j:LJR;

    sget-object v2, LT80;->f:LR80;

    iget v4, v8, LUt1;->d:I

    invoke-virtual {v2, v4}, LR80;->d(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LTt1;

    if-nez v2, :cond_0

    const/4 v2, -0x1

    goto :goto_0

    :cond_0
    sget-object v4, LUu1;->b:[I

    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    move-result v2

    aget v2, v4, v2

    :goto_0
    packed-switch v2, :pswitch_data_0

    sget-object v2, Lmx;->a:Lmx;

    :goto_1
    move-object v10, v2

    goto :goto_2

    :pswitch_0
    sget-object v2, Lmx;->f:Lmx;

    goto :goto_1

    :pswitch_1
    sget-object v2, Lmx;->e:Lmx;

    goto :goto_1

    :pswitch_2
    sget-object v2, Lmx;->d:Lmx;

    goto :goto_1

    :pswitch_3
    sget-object v2, Lmx;->c:Lmx;

    goto :goto_1

    :pswitch_4
    sget-object v2, Lmx;->b:Lmx;

    goto :goto_1

    :pswitch_5
    sget-object v2, Lmx;->a:Lmx;

    goto :goto_1

    :goto_2
    iput-object v10, v1, LXR;->k:Lmx;

    iget-object v2, v8, LUt1;->g:Ljava/util/List;

    const-string v4, "getTypeParameterList(...)"

    invoke-static {v2, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v4, LQU1;

    iget-object v5, v8, LUt1;->F:LIu1;

    const-string v7, "getTypeTable(...)"

    invoke-static {v5, v7}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v4, v5}, LQU1;-><init>(LIu1;)V

    sget-object v5, LBm2;->b:LBm2;

    iget-object v5, v8, LUt1;->H:LPu1;

    const-string v7, "getVersionRequirementTable(...)"

    invoke-static {v5, v7}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v5}, LGa2;->t(LPu1;)LBm2;

    move-result-object v5

    invoke-virtual/range {v0 .. v6}, LBL0;->a(LlM;Ljava/util/List;Lq41;LQU1;LBm2;LRn;)LBL0;

    move-result-object v11

    move-object v12, v0

    iget-object v0, v11, LBL0;->a:Ljava/lang/Object;

    check-cast v0, LMR;

    iget-object v2, v0, LMR;->a:Ljava/lang/Object;

    move-object v13, v2

    check-cast v13, LyR0;

    iput-object v11, v1, LXR;->l:LBL0;

    sget-object v2, LT80;->m:LQ80;

    iget v3, v8, LUt1;->d:I

    invoke-virtual {v2, v3}, LQ80;->f(I)Ljava/lang/Boolean;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    sget-object v14, Lmx;->c:Lmx;

    const/4 v3, 0x0

    if-ne v10, v14, :cond_3

    if-nez v2, :cond_2

    iget-object v2, v0, LMR;->s:Ljava/lang/Object;

    check-cast v2, Lu10;

    invoke-interface {v2}, Lu10;->r()Ljava/lang/Boolean;

    move-result-object v2

    sget-object v4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v2, v4}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    goto :goto_3

    :cond_1
    move v2, v3

    goto :goto_4

    :cond_2
    :goto_3
    const/4 v2, 0x1

    :goto_4
    new-instance v4, LF02;

    invoke-direct {v4, v13, v1, v2}, LF02;-><init>(LyR0;LXR;Z)V

    goto :goto_5

    :cond_3
    sget-object v4, LZY0;->b:LZY0;

    :goto_5
    iput-object v4, v1, LXR;->m:LbZ0;

    new-instance v2, LVR;

    invoke-direct {v2, v1}, LVR;-><init>(LXR;)V

    iput-object v2, v1, LXR;->n:LVR;

    sget-object v16, LwM1;->d:Ltd1;

    iget-object v0, v0, LMR;->q:Ljava/lang/Object;

    check-cast v0, LK81;

    check-cast v0, LL81;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, LV;

    const/4 v6, 0x0

    const/4 v7, 0x4

    const/4 v1, 0x1

    move v2, v3

    const-class v3, LUR;

    const-string v4, "<init>"

    const-string v5, "<init>(Lorg/jetbrains/kotlin/serialization/deserialization/descriptors/DeserializedClassDescriptor;Lorg/jetbrains/kotlin/types/checker/KotlinTypeRefiner;)V"

    move v15, v2

    move-object/from16 v2, p0

    invoke-direct/range {v0 .. v7}, LV;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;II)V

    move-object v6, v2

    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v1, "storageManager"

    invoke-static {v13, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, LwM1;

    invoke-direct {v1, v6, v13, v0}, LwM1;-><init>(LO;LV02;Lkotlin/jvm/functions/Function1;)V

    iput-object v1, v6, LXR;->o:LwM1;

    const/4 v0, 0x0

    if-ne v10, v14, :cond_4

    new-instance v1, LTs;

    invoke-direct {v1, v6}, LTs;-><init>(LXR;)V

    goto :goto_6

    :cond_4
    move-object v1, v0

    :goto_6
    iput-object v1, v6, LXR;->p:LTs;

    iget-object v1, v12, LBL0;->c:Ljava/lang/Object;

    check-cast v1, LlM;

    iput-object v1, v6, LXR;->q:LlM;

    new-instance v2, LQR;

    invoke-direct {v2, v6, v15}, LQR;-><init>(LXR;I)V

    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v3, LuR0;

    invoke-direct {v3, v13, v2}, LuR0;-><init>(LyR0;Lte0;)V

    iput-object v3, v6, LXR;->r:LuR0;

    new-instance v2, LQR;

    const/4 v3, 0x1

    invoke-direct {v2, v6, v3}, LQR;-><init>(LXR;I)V

    new-instance v3, LvR0;

    invoke-direct {v3, v13, v2}, LuR0;-><init>(LyR0;Lte0;)V

    iput-object v3, v6, LXR;->s:LvR0;

    new-instance v2, LQR;

    const/4 v3, 0x2

    invoke-direct {v2, v6, v3}, LQR;-><init>(LXR;I)V

    new-instance v3, LuR0;

    invoke-direct {v3, v13, v2}, LuR0;-><init>(LyR0;Lte0;)V

    new-instance v2, LQR;

    const/4 v3, 0x3

    invoke-direct {v2, v6, v3}, LQR;-><init>(LXR;I)V

    invoke-virtual {v13, v2}, LyR0;->a(Lte0;)LvR0;

    new-instance v2, LQR;

    const/4 v3, 0x4

    invoke-direct {v2, v6, v3}, LQR;-><init>(LXR;I)V

    new-instance v3, LuR0;

    invoke-direct {v3, v13, v2}, LuR0;-><init>(LyR0;Lte0;)V

    iput-object v3, v6, LXR;->t:LuR0;

    move-object v2, v0

    new-instance v0, LRu1;

    iget-object v3, v11, LBL0;->b:Ljava/lang/Object;

    check-cast v3, Lq41;

    iget-object v4, v11, LBL0;->d:Ljava/lang/Object;

    check-cast v4, LQU1;

    instance-of v5, v1, LXR;

    if-eqz v5, :cond_5

    check-cast v1, LXR;

    goto :goto_7

    :cond_5
    move-object v1, v2

    :goto_7
    if-eqz v1, :cond_6

    iget-object v1, v1, LXR;->u:LRu1;

    move-object v5, v1

    :goto_8
    move-object v2, v3

    move-object v3, v4

    move-object v1, v8

    move-object v4, v9

    goto :goto_9

    :cond_6
    move-object v5, v2

    goto :goto_8

    :goto_9
    invoke-direct/range {v0 .. v5}, LRu1;-><init>(LUt1;Lq41;LQU1;LIX1;LRu1;)V

    iput-object v0, v6, LXR;->u:LRu1;

    sget-object v0, LT80;->c:LQ80;

    iget v1, v1, LUt1;->d:I

    invoke-virtual {v0, v1}, LQ80;->f(I)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_7

    sget-object v0, LW81;->c:LTd;

    goto :goto_a

    :cond_7
    new-instance v0, Lt91;

    new-instance v1, LQR;

    const/4 v2, 0x5

    invoke-direct {v1, v6, v2}, LQR;-><init>(LXR;I)V

    invoke-direct {v0, v13, v1}, Lt91;-><init>(LyR0;Lte0;)V

    :goto_a
    iput-object v0, v6, LXR;->v:LUd;

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public final G(LzI0;)LaZ0;
    .locals 2

    iget-object p1, p0, LXR;->o:LwM1;

    iget-object v0, p1, LwM1;->a:LO;

    invoke-static {v0}, LIR;->j(LlM;)Ls11;

    iget-object p1, p1, LwM1;->c:LvR0;

    sget-object v0, LwM1;->e:[LqF0;

    const/4 v1, 0x0

    aget-object v0, v0, v1

    invoke-static {p1, v0}, LR81;->I(LB91;LqF0;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LaZ0;

    return-object p1
.end method

.method public final N()LAl2;
    .locals 1

    iget-object v0, p0, LXR;->t:LuR0;

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LAl2;

    return-object v0
.end method

.method public final P()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final Q()Ljava/util/List;
    .locals 8

    iget-object v0, p0, LXR;->l:LBL0;

    iget-object v1, v0, LBL0;->d:Ljava/lang/Object;

    check-cast v1, LQU1;

    iget-object v2, p0, LXR;->e:LUt1;

    invoke-static {v2, v1}, Lpe0;->j(LUt1;LQU1;)Ljava/util/List;

    move-result-object v1

    check-cast v1, Ljava/lang/Iterable;

    new-instance v2, Ljava/util/ArrayList;

    const/16 v3, 0xa

    invoke-static {v1, v3}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v3

    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LCu1;

    iget-object v4, v0, LBL0;->h:Ljava/lang/Object;

    check-cast v4, Lrg2;

    invoke-virtual {v4, v3}, Lrg2;->g(LCu1;)LtI0;

    move-result-object v3

    new-instance v4, LhK0;

    invoke-virtual {p0}, LO;->s0()LhK0;

    move-result-object v5

    new-instance v6, LkF;

    const/4 v7, 0x0

    invoke-direct {v6, p0, v3, v7}, LkF;-><init>(Ldx;LtI0;Lo41;)V

    sget-object v3, LW81;->c:LTd;

    invoke-direct {v4, v5, v6, v3}, LhK0;-><init>(LlM;LA;LUd;)V

    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    return-object v2
.end method

.method public final S()Z
    .locals 2

    sget-object v0, LT80;->f:LR80;

    iget-object v1, p0, LXR;->e:LUt1;

    iget v1, v1, LUt1;->d:I

    invoke-virtual {v0, v1}, LR80;->d(I)Ljava/lang/Object;

    move-result-object v0

    sget-object v1, LTt1;->f:LTt1;

    if-ne v0, v1, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final V()Z
    .locals 2

    sget-object v0, LT80;->l:LQ80;

    iget-object v1, p0, LXR;->e:LUt1;

    iget v1, v1, LUt1;->d:I

    invoke-virtual {v0, v1}, LQ80;->f(I)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0
.end method

.method public final Z()Z
    .locals 2

    sget-object v0, LT80;->j:LQ80;

    iget-object v1, p0, LXR;->e:LUt1;

    iget v1, v1, LUt1;->d:I

    invoke-virtual {v0, v1}, LQ80;->f(I)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0
.end method

.method public final a0()LaZ0;
    .locals 1

    iget-object v0, p0, LXR;->m:LbZ0;

    return-object v0
.end method

.method public final b()Lmx;
    .locals 1

    iget-object v0, p0, LXR;->k:Lmx;

    return-object v0
.end method

.method public final d()Ljava/util/Collection;
    .locals 1

    iget-object v0, p0, LXR;->s:LvR0;

    invoke-virtual {v0}, LvR0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Collection;

    return-object v0
.end method

.method public final f()LlM;
    .locals 1

    iget-object v0, p0, LXR;->q:LlM;

    return-object v0
.end method

.method public final getAnnotations()LUd;
    .locals 1

    iget-object v0, p0, LXR;->v:LUd;

    return-object v0
.end method

.method public final getSource()LIX1;
    .locals 1

    iget-object v0, p0, LXR;->g:LIX1;

    return-object v0
.end method

.method public final getVisibility()LJR;
    .locals 1

    iget-object v0, p0, LXR;->j:LJR;

    return-object v0
.end method

.method public final i()Ljava/util/List;
    .locals 1

    iget-object v0, p0, LXR;->l:LBL0;

    iget-object v0, v0, LBL0;->h:Ljava/lang/Object;

    check-cast v0, Lrg2;

    invoke-virtual {v0}, Lrg2;->b()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public final isExternal()Z
    .locals 2

    sget-object v0, LT80;->i:LQ80;

    iget-object v1, p0, LXR;->e:LUt1;

    iget v1, v1, LUt1;->d:I

    invoke-virtual {v0, v1}, LQ80;->f(I)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0
.end method

.method public final isInline()Z
    .locals 4

    sget-object v0, LT80;->k:LQ80;

    iget-object v1, p0, LXR;->e:LUt1;

    iget v1, v1, LUt1;->d:I

    invoke-virtual {v0, v1}, LQ80;->f(I)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_4

    iget-object v0, p0, LXR;->f:LRn;

    iget v1, v0, LRn;->b:I

    const/4 v2, 0x1

    if-ge v1, v2, :cond_0

    goto :goto_0

    :cond_0
    if-le v1, v2, :cond_1

    goto :goto_1

    :cond_1
    iget v1, v0, LRn;->c:I

    const/4 v3, 0x4

    if-ge v1, v3, :cond_2

    goto :goto_0

    :cond_2
    if-le v1, v3, :cond_3

    goto :goto_1

    :cond_3
    iget v0, v0, LRn;->d:I

    if-gt v0, v2, :cond_4

    :goto_0
    return v2

    :cond_4
    :goto_1
    const/4 v0, 0x0

    return v0
.end method

.method public final k()LN01;
    .locals 1

    iget-object v0, p0, LXR;->i:LN01;

    return-object v0
.end method

.method public final l()Z
    .locals 4

    sget-object v0, LT80;->k:LQ80;

    iget-object v1, p0, LXR;->e:LUt1;

    iget v1, v1, LUt1;->d:I

    invoke-virtual {v0, v1}, LQ80;->f(I)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    const/4 v1, 0x2

    iget-object v2, p0, LXR;->f:LRn;

    const/4 v3, 0x1

    invoke-virtual {v2, v3, v0, v1}, LRn;->a(III)Z

    move-result v0

    if-eqz v0, :cond_0

    return v3

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final l0()LUR;
    .locals 3

    iget-object v0, p0, LXR;->l:LBL0;

    iget-object v0, v0, LBL0;->a:Ljava/lang/Object;

    check-cast v0, LMR;

    iget-object v0, v0, LMR;->q:Ljava/lang/Object;

    check-cast v0, LK81;

    check-cast v0, LL81;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v0, p0, LXR;->o:LwM1;

    iget-object v1, v0, LwM1;->a:LO;

    invoke-static {v1}, LIR;->j(LlM;)Ls11;

    iget-object v0, v0, LwM1;->c:LvR0;

    sget-object v1, LwM1;->e:[LqF0;

    const/4 v2, 0x0

    aget-object v1, v1, v2

    invoke-static {v0, v1}, LR81;->I(LB91;LqF0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LaZ0;

    check-cast v0, LUR;

    return-object v0
.end method

.method public final o()Lig2;
    .locals 1

    iget-object v0, p0, LXR;->n:LVR;

    return-object v0
.end method

.method public final o0(Lo41;)LKU1;
    .locals 5

    invoke-virtual {p0}, LXR;->l0()LUR;

    move-result-object v0

    sget-object v1, LT81;->g:LT81;

    invoke-virtual {v0, p1, v1}, LUR;->b(Lo41;LT81;)Ljava/util/Collection;

    move-result-object p1

    check-cast p1, Ljava/lang/Iterable;

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    const/4 v0, 0x0

    const/4 v1, 0x0

    move-object v2, v0

    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_2

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    move-object v4, v3

    check-cast v4, Lzt1;

    invoke-interface {v4}, Lkt;->I()LhK0;

    move-result-object v4

    if-nez v4, :cond_0

    if-eqz v1, :cond_1

    :goto_1
    move-object v2, v0

    goto :goto_2

    :cond_1
    const/4 v1, 0x1

    move-object v2, v3

    goto :goto_0

    :cond_2
    if-nez v1, :cond_3

    goto :goto_1

    :cond_3
    :goto_2
    check-cast v2, Lzt1;

    if-eqz v2, :cond_4

    invoke-interface {v2}, LBl2;->getType()LtI0;

    move-result-object v0

    :cond_4
    check-cast v0, LKU1;

    return-object v0
.end method

.method public final p0()Z
    .locals 2

    sget-object v0, LT80;->h:LQ80;

    iget-object v1, p0, LXR;->e:LUt1;

    iget v1, v1, LUt1;->d:I

    invoke-virtual {v0, v1}, LQ80;->f(I)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0
.end method

.method public final r()Z
    .locals 2

    sget-object v0, LT80;->g:LQ80;

    iget-object v1, p0, LXR;->e:LUt1;

    iget v1, v1, LUt1;->d:I

    invoke-virtual {v0, v1}, LQ80;->f(I)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "deserialized "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, LXR;->Z()Z

    move-result v1

    if-eqz v1, :cond_0

    const-string v1, "expect "

    goto :goto_0

    :cond_0
    const-string v1, ""

    :goto_0
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "class "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, LO;->getName()Lo41;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final v()LYw;
    .locals 1

    iget-object v0, p0, LXR;->r:LuR0;

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LYw;

    return-object v0
.end method
