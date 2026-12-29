.class public final synthetic LB92;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LD92;


# direct methods
.method public synthetic constructor <init>(LD92;I)V
    .locals 0

    iput p2, p0, LB92;->a:I

    iput-object p1, p0, LB92;->b:LD92;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 33

    move-object/from16 v0, p0

    iget v1, v0, LB92;->a:I

    packed-switch v1, :pswitch_data_0

    move-object/from16 v1, p1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    iget-object v2, v0, LB92;->b:LD92;

    iget-object v3, v2, LD92;->l:LC92;

    if-nez v3, :cond_0

    const/4 v1, 0x0

    goto :goto_0

    :cond_0
    iput-boolean v1, v3, LC92;->c:Z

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
    move-object/from16 v1, p1

    check-cast v1, Lwd;

    iget-object v3, v1, Lwd;->b:Ljava/lang/String;

    iget-object v1, v0, LB92;->b:LD92;

    iget-object v2, v1, LD92;->l:LC92;

    if-eqz v2, :cond_2

    iget-object v4, v2, LC92;->b:Ljava/lang/String;

    invoke-static {v3, v4}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_1

    goto :goto_1

    :cond_1
    iput-object v3, v2, LC92;->b:Ljava/lang/String;

    iget-object v2, v2, LC92;->d:Lpl1;

    if-eqz v2, :cond_3

    iget-object v4, v1, LD92;->b:LF92;

    iget-object v5, v1, LD92;->c:LHb0;

    iget v6, v1, LD92;->d:I

    iget-boolean v7, v1, LD92;->e:Z

    iget v8, v1, LD92;->f:I

    iget v9, v1, LD92;->g:I

    iput-object v3, v2, Lpl1;->a:Ljava/lang/String;

    iput-object v4, v2, Lpl1;->b:LF92;

    iput-object v5, v2, Lpl1;->c:LHb0;

    iput v6, v2, Lpl1;->d:I

    iput-boolean v7, v2, Lpl1;->e:Z

    iput v8, v2, Lpl1;->f:I

    iput v9, v2, Lpl1;->g:I

    iget-wide v3, v2, Lpl1;->s:J

    const/4 v5, 0x2

    shl-long/2addr v3, v5

    const-wide/16 v5, 0x2

    or-long/2addr v3, v5

    iput-wide v3, v2, Lpl1;->s:J

    invoke-virtual {v2}, Lpl1;->c()V

    goto :goto_1

    :cond_2
    new-instance v10, LC92;

    iget-object v2, v1, LD92;->a:Ljava/lang/String;

    invoke-direct {v10, v2, v3}, LC92;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    new-instance v2, Lpl1;

    iget-object v4, v1, LD92;->b:LF92;

    iget-object v5, v1, LD92;->c:LHb0;

    iget v6, v1, LD92;->d:I

    iget-boolean v7, v1, LD92;->e:Z

    iget v8, v1, LD92;->f:I

    iget v9, v1, LD92;->g:I

    invoke-direct/range {v2 .. v9}, Lpl1;-><init>(Ljava/lang/String;LF92;LHb0;IZII)V

    invoke-virtual {v1}, LD92;->r0()Lpl1;

    move-result-object v3

    iget-object v3, v3, Lpl1;->i:LcR;

    invoke-virtual {v2, v3}, Lpl1;->d(LcR;)V

    iput-object v2, v10, LC92;->d:Lpl1;

    iput-object v10, v1, LD92;->l:LC92;

    :cond_3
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

    iget-object v2, v0, LB92;->b:LD92;

    invoke-virtual {v2}, LD92;->r0()Lpl1;

    move-result-object v3

    iget-object v4, v2, LD92;->b:LF92;

    iget-object v2, v2, LD92;->h:LHz;

    if-eqz v2, :cond_4

    invoke-interface {v2}, LHz;->a()J

    move-result-wide v5

    goto :goto_2

    :cond_4
    sget-wide v5, Lzz;->g:J

    :goto_2
    const/16 v19, 0x0

    const v20, 0xfffffe

    const-wide/16 v7, 0x0

    const/4 v9, 0x0

    const-wide/16 v10, 0x0

    const-wide/16 v12, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const-wide/16 v16, 0x0

    const/16 v18, 0x0

    invoke-static/range {v4 .. v20}, LF92;->e(LF92;JJLIb0;JJLv72;IJLrO0;LVo1;I)LF92;

    move-result-object v23

    iget-object v2, v3, Lpl1;->o:LbJ0;

    const/4 v4, 0x0

    if-nez v2, :cond_5

    :goto_3
    move-object v7, v4

    goto :goto_4

    :cond_5
    iget-object v5, v3, Lpl1;->i:LcR;

    if-nez v5, :cond_6

    goto :goto_3

    :cond_6
    new-instance v6, Lwd;

    iget-object v7, v3, Lpl1;->a:Ljava/lang/String;

    invoke-direct {v6, v7}, Lwd;-><init>(Ljava/lang/String;)V

    iget-object v7, v3, Lpl1;->j:Lda;

    if-nez v7, :cond_7

    goto :goto_3

    :cond_7
    iget-object v7, v3, Lpl1;->n:Lol1;

    if-nez v7, :cond_8

    goto :goto_3

    :cond_8
    iget-wide v7, v3, Lpl1;->p:J

    const-wide v9, -0x1fffffffdL

    and-long v31, v7, v9

    new-instance v7, Le92;

    new-instance v21, LZ82;

    iget v8, v3, Lpl1;->f:I

    iget-boolean v9, v3, Lpl1;->e:Z

    iget v10, v3, Lpl1;->d:I

    iget-object v11, v3, Lpl1;->c:LHb0;

    sget-object v24, Ls00;->a:Ls00;

    move-object/from16 v29, v2

    move-object/from16 v28, v5

    move-object/from16 v22, v6

    move/from16 v25, v8

    move/from16 v26, v9

    move/from16 v27, v10

    move-object/from16 v30, v11

    invoke-direct/range {v21 .. v32}, LZ82;-><init>(Lwd;LF92;Ljava/util/List;IZILcR;LbJ0;LHb0;J)V

    move-object/from16 v2, v21

    move-object/from16 v25, v28

    new-instance v11, LS21;

    new-instance v21, LsN;

    move-object/from16 v26, v30

    invoke-direct/range {v21 .. v26}, LsN;-><init>(Lwd;LF92;Ljava/util/List;LcR;LHb0;)V

    iget v15, v3, Lpl1;->f:I

    iget v5, v3, Lpl1;->d:I

    move/from16 v16, v5

    move-object/from16 v12, v21

    move-wide/from16 v13, v31

    invoke-direct/range {v11 .. v16}, LS21;-><init>(LsN;JII)V

    iget-wide v5, v3, Lpl1;->l:J

    invoke-direct {v7, v2, v11, v5, v6}, Le92;-><init>(LZ82;LS21;J)V

    :goto_4
    if-eqz v7, :cond_9

    invoke-interface {v1, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    move-object v4, v7

    :cond_9
    if-eqz v4, :cond_a

    const/4 v1, 0x1

    goto :goto_5

    :cond_a
    const/4 v1, 0x0

    :goto_5
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    return-object v1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
