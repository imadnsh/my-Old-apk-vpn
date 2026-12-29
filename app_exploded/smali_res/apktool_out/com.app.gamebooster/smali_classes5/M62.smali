.class public final synthetic LM62;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LO62;


# direct methods
.method public synthetic constructor <init>(LO62;I)V
    .locals 0

    iput p2, p0, LM62;->a:I

    iput-object p1, p0, LM62;->b:LO62;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 24

    move-object/from16 v0, p0

    iget v1, v0, LM62;->a:I

    packed-switch v1, :pswitch_data_0

    move-object/from16 v1, p1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    iget-object v2, v0, LM62;->b:LO62;

    iget-object v3, v2, LO62;->q:LN62;

    if-nez v3, :cond_0

    const/4 v1, 0x0

    goto :goto_0

    :cond_0
    iget-object v4, v2, LO62;->m:Lkotlin/jvm/functions/Function1;

    if-eqz v4, :cond_1

    invoke-interface {v4, v3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1
    iget-object v3, v2, LO62;->q:LN62;

    if-eqz v3, :cond_2

    iput-boolean v1, v3, LN62;->c:Z

    :cond_2
    invoke-static {v2}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object v1

    invoke-virtual {v1}, Landroidx/compose/ui/node/LayoutNode;->H()V

    invoke-static {v2}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object v1

    invoke-virtual {v1}, Landroidx/compose/ui/node/LayoutNode;->G()V

    invoke-static {v2}, Laz0;->u(LHW;)V

    const/4 v1, 0x1

    :goto_0
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    return-object v1

    :pswitch_0
    move-object/from16 v3, p1

    check-cast v3, Lwd;

    iget-object v1, v0, LM62;->b:LO62;

    iget-object v2, v1, LO62;->q:LN62;

    sget-object v10, Ls00;->a:Ls00;

    if-eqz v2, :cond_4

    iget-object v4, v2, LN62;->b:Lwd;

    invoke-static {v3, v4}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_3

    goto :goto_1

    :cond_3
    iput-object v3, v2, LN62;->b:Lwd;

    iget-object v2, v2, LN62;->d:LV21;

    if-eqz v2, :cond_5

    iget-object v4, v1, LO62;->b:LF92;

    iget-object v5, v1, LO62;->c:LHb0;

    iget v6, v1, LO62;->e:I

    iget-boolean v7, v1, LO62;->f:Z

    iget v8, v1, LO62;->g:I

    iget v9, v1, LO62;->h:I

    iget-object v11, v1, LO62;->l:LW62;

    iput-object v3, v2, LV21;->a:Lwd;

    invoke-virtual {v2, v4}, LV21;->f(LF92;)V

    iput-object v5, v2, LV21;->b:LHb0;

    iput v6, v2, LV21;->c:I

    iput-boolean v7, v2, LV21;->d:Z

    iput v8, v2, LV21;->e:I

    iput v9, v2, LV21;->f:I

    iput-object v10, v2, LV21;->g:Ljava/util/List;

    iput-object v11, v2, LV21;->h:LW62;

    iget-wide v3, v2, LV21;->s:J

    const/4 v5, 0x2

    shl-long/2addr v3, v5

    const-wide/16 v5, 0x2

    or-long/2addr v3, v5

    iput-wide v3, v2, LV21;->s:J

    const/4 v3, 0x0

    iput-object v3, v2, LV21;->m:LsN;

    iput-object v3, v2, LV21;->o:Le92;

    const/4 v4, -0x1

    iput v4, v2, LV21;->q:I

    iput v4, v2, LV21;->p:I

    iput-object v3, v2, LV21;->r:LU21;

    goto :goto_1

    :cond_4
    new-instance v12, LN62;

    iget-object v2, v1, LO62;->a:Lwd;

    invoke-direct {v12, v2, v3}, LN62;-><init>(Lwd;Lwd;)V

    new-instance v2, LV21;

    iget-object v4, v1, LO62;->b:LF92;

    iget-object v5, v1, LO62;->c:LHb0;

    iget v6, v1, LO62;->e:I

    iget-boolean v7, v1, LO62;->f:Z

    iget v8, v1, LO62;->g:I

    iget v9, v1, LO62;->h:I

    iget-object v11, v1, LO62;->l:LW62;

    invoke-direct/range {v2 .. v11}, LV21;-><init>(Lwd;LF92;LHb0;IZIILjava/util/List;LW62;)V

    invoke-virtual {v1}, LO62;->r0()LV21;

    move-result-object v3

    iget-object v3, v3, LV21;->k:LcR;

    invoke-virtual {v2, v3}, LV21;->d(LcR;)V

    iput-object v2, v12, LN62;->d:LV21;

    iput-object v12, v1, LO62;->q:LN62;

    :cond_5
    :goto_1
    invoke-static {v1}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object v2

    invoke-virtual {v2}, Landroidx/compose/ui/node/LayoutNode;->H()V

    invoke-static {v1}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object v2

    invoke-virtual {v2}, Landroidx/compose/ui/node/LayoutNode;->G()V

    invoke-static {v1}, Laz0;->u(LHW;)V

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    return-object v1

    :pswitch_1
    move-object/from16 v1, p1

    check-cast v1, Ljava/util/List;

    iget-object v2, v0, LM62;->b:LO62;

    invoke-virtual {v2}, LO62;->r0()LV21;

    move-result-object v3

    iget-object v3, v3, LV21;->o:Le92;

    if-eqz v3, :cond_7

    iget-object v4, v3, Le92;->a:LZ82;

    new-instance v5, LZ82;

    iget-object v6, v4, LZ82;->a:Lwd;

    iget-object v7, v2, LO62;->b:LF92;

    iget-object v2, v2, LO62;->k:LHz;

    if-eqz v2, :cond_6

    invoke-interface {v2}, LHz;->a()J

    move-result-wide v8

    goto :goto_2

    :cond_6
    sget-wide v8, Lzz;->g:J

    :goto_2
    const/16 v22, 0x0

    const v23, 0xfffffe

    const-wide/16 v10, 0x0

    const/4 v12, 0x0

    const-wide/16 v13, 0x0

    const-wide/16 v15, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const-wide/16 v19, 0x0

    const/16 v21, 0x0

    invoke-static/range {v7 .. v23}, LF92;->e(LF92;JJLIb0;JJLv72;IJLrO0;LVo1;I)LF92;

    move-result-object v7

    iget-object v8, v4, LZ82;->c:Ljava/util/List;

    iget v9, v4, LZ82;->d:I

    iget-boolean v10, v4, LZ82;->e:Z

    iget v11, v4, LZ82;->f:I

    iget-object v12, v4, LZ82;->g:LcR;

    iget-object v13, v4, LZ82;->h:LbJ0;

    iget-object v14, v4, LZ82;->i:LHb0;

    move-object/from16 p1, v5

    iget-wide v4, v4, LZ82;->j:J

    move-wide v15, v4

    move-object/from16 v5, p1

    invoke-direct/range {v5 .. v16}, LZ82;-><init>(Lwd;LF92;Ljava/util/List;IZILcR;LbJ0;LHb0;J)V

    iget-wide v6, v3, Le92;->c:J

    new-instance v2, Le92;

    iget-object v3, v3, Le92;->b:LS21;

    invoke-direct {v2, v5, v3, v6, v7}, Le92;-><init>(LZ82;LS21;J)V

    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_3

    :cond_7
    const/4 v2, 0x0

    :goto_3
    if-eqz v2, :cond_8

    const/4 v1, 0x1

    goto :goto_4

    :cond_8
    const/4 v1, 0x0

    :goto_4
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    return-object v1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
