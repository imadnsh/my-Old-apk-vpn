.class public final LN72;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic i:LF92;

.field public final synthetic j:LF92;

.field public final synthetic k:F

.field public final synthetic l:Ld02;

.field public final synthetic m:Lkotlin/jvm/functions/Function2;

.field public final synthetic n:Z

.field public final synthetic o:Ld02;


# direct methods
.method public constructor <init>(LF92;LF92;FLZd2;Lkotlin/jvm/functions/Function2;ZLZd2;)V
    .locals 0

    iput-object p1, p0, LN72;->i:LF92;

    iput-object p2, p0, LN72;->j:LF92;

    iput p3, p0, LN72;->k:F

    iput-object p4, p0, LN72;->l:Ld02;

    iput-object p5, p0, LN72;->m:Lkotlin/jvm/functions/Function2;

    iput-boolean p6, p0, LN72;->n:Z

    iput-object p7, p0, LN72;->o:Ld02;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 35

    move-object/from16 v0, p0

    move-object/from16 v5, p1

    check-cast v5, LXB;

    move-object/from16 v1, p2

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    move-result v1

    and-int/lit8 v1, v1, 0x3

    const/4 v2, 0x2

    if-ne v1, v2, :cond_1

    move-object v1, v5

    check-cast v1, LfC;

    invoke-virtual {v1}, LfC;->A()Z

    move-result v2

    if-nez v2, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v1}, LfC;->R()V

    goto/16 :goto_8

    :cond_1
    :goto_0
    new-instance v6, LF92;

    iget-object v1, v0, LN72;->i:LF92;

    iget-object v2, v1, LF92;->a:LPX1;

    iget-object v3, v0, LN72;->j:LF92;

    iget-object v4, v3, LF92;->a:LPX1;

    sget-object v7, LQX1;->d:LD82;

    iget-object v7, v2, LPX1;->a:LD82;

    iget-object v8, v4, LPX1;->a:LD82;

    instance-of v9, v7, LTq;

    sget-object v10, LC82;->a:LC82;

    iget v11, v0, LN72;->k:F

    const-wide/16 v12, 0x10

    if-nez v9, :cond_3

    instance-of v14, v8, LTq;

    if-nez v14, :cond_3

    invoke-interface {v7}, LD82;->b()J

    move-result-wide v14

    invoke-interface {v8}, LD82;->b()J

    move-result-wide v7

    invoke-static {v14, v15, v7, v8, v11}, LyB2;->L(JJF)J

    move-result-wide v7

    cmp-long v9, v7, v12

    if-eqz v9, :cond_2

    new-instance v10, LSz;

    invoke-direct {v10, v7, v8}, LSz;-><init>(J)V

    :cond_2
    :goto_1
    move-object v13, v10

    goto :goto_2

    :cond_3
    if-eqz v9, :cond_7

    instance-of v9, v8, LTq;

    if-eqz v9, :cond_7

    check-cast v7, LTq;

    iget-object v9, v7, LTq;->a:LqS1;

    check-cast v8, LTq;

    iget-object v14, v8, LTq;->a:LqS1;

    invoke-static {v11, v9, v14}, LQX1;->b(FLjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, LRq;

    iget v7, v7, LTq;->b:F

    iget v8, v8, LTq;->b:F

    invoke-static {v7, v8, v11}, LeM;->a0(FFF)F

    move-result v7

    if-nez v9, :cond_4

    goto :goto_1

    :cond_4
    instance-of v8, v9, LAX1;

    if-eqz v8, :cond_5

    check-cast v9, LAX1;

    iget-wide v8, v9, LAX1;->a:J

    invoke-static {v7, v8, v9}, LQF0;->M(FJ)J

    move-result-wide v7

    cmp-long v9, v7, v12

    if-eqz v9, :cond_2

    new-instance v10, LSz;

    invoke-direct {v10, v7, v8}, LSz;-><init>(J)V

    goto :goto_1

    :cond_5
    instance-of v8, v9, LqS1;

    if-eqz v8, :cond_6

    new-instance v10, LTq;

    check-cast v9, LqS1;

    invoke-direct {v10, v9, v7}, LTq;-><init>(LqS1;F)V

    goto :goto_1

    :cond_6
    new-instance v1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v1

    :cond_7
    invoke-static {v11, v7, v8}, LQX1;->b(FLjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    move-object v10, v7

    check-cast v10, LD82;

    goto :goto_1

    :goto_2
    iget-object v7, v2, LPX1;->f:LIb0;

    iget-object v8, v4, LPX1;->f:LIb0;

    invoke-static {v11, v7, v8}, LQX1;->b(FLjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    move-object/from16 v19, v7

    check-cast v19, LIb0;

    iget-wide v7, v2, LPX1;->b:J

    iget-wide v9, v4, LPX1;->b:J

    invoke-static {v7, v8, v9, v10, v11}, LQX1;->c(JJF)J

    move-result-wide v14

    iget-object v7, v2, LPX1;->c:Loc0;

    if-nez v7, :cond_8

    sget-object v7, Loc0;->e:Loc0;

    :cond_8
    iget-object v8, v4, LPX1;->c:Loc0;

    if-nez v8, :cond_9

    sget-object v8, Loc0;->e:Loc0;

    :cond_9
    iget v7, v7, Loc0;->a:I

    iget v8, v8, Loc0;->a:I

    invoke-static {v11, v7, v8}, LeM;->b0(FII)I

    move-result v7

    const/4 v8, 0x1

    const/16 v9, 0x3e8

    invoke-static {v7, v8, v9}, Lfk0;->r(III)I

    move-result v7

    new-instance v8, Loc0;

    invoke-direct {v8, v7}, Loc0;-><init>(I)V

    iget-object v7, v2, LPX1;->d:Lhc0;

    iget-object v9, v4, LPX1;->d:Lhc0;

    invoke-static {v11, v7, v9}, LQX1;->b(FLjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    move-object/from16 v17, v7

    check-cast v17, Lhc0;

    iget-object v7, v2, LPX1;->e:Lic0;

    iget-object v9, v4, LPX1;->e:Lic0;

    invoke-static {v11, v7, v9}, LQX1;->b(FLjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    move-object/from16 v18, v7

    check-cast v18, Lic0;

    iget-object v7, v2, LPX1;->g:Ljava/lang/String;

    iget-object v9, v4, LPX1;->g:Ljava/lang/String;

    invoke-static {v11, v7, v9}, LQX1;->b(FLjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    move-object/from16 v20, v7

    check-cast v20, Ljava/lang/String;

    iget-wide v9, v2, LPX1;->h:J

    move-object/from16 v16, v8

    iget-wide v7, v4, LPX1;->h:J

    invoke-static {v9, v10, v7, v8, v11}, LQX1;->c(JJF)J

    move-result-wide v21

    iget-object v7, v2, LPX1;->i:LUm;

    const/4 v8, 0x0

    if-eqz v7, :cond_a

    iget v7, v7, LUm;->a:F

    goto :goto_3

    :cond_a
    move v7, v8

    :goto_3
    iget-object v9, v4, LPX1;->i:LUm;

    if-eqz v9, :cond_b

    iget v8, v9, LUm;->a:F

    :cond_b
    invoke-static {v7, v8, v11}, LeM;->a0(FFF)F

    move-result v7

    iget-object v8, v2, LPX1;->j:LE82;

    sget-object v9, LE82;->c:LE82;

    if-nez v8, :cond_c

    move-object v8, v9

    :cond_c
    iget-object v10, v4, LPX1;->j:LE82;

    if-nez v10, :cond_d

    goto :goto_4

    :cond_d
    move-object v9, v10

    :goto_4
    new-instance v10, LE82;

    iget v12, v8, LE82;->a:F

    move-object/from16 p1, v5

    iget v5, v9, LE82;->a:F

    invoke-static {v12, v5, v11}, LeM;->a0(FFF)F

    move-result v5

    iget v8, v8, LE82;->b:F

    iget v9, v9, LE82;->b:F

    invoke-static {v8, v9, v11}, LeM;->a0(FFF)F

    move-result v8

    invoke-direct {v10, v5, v8}, LE82;-><init>(FF)V

    iget-object v5, v2, LPX1;->k:LJQ0;

    iget-object v8, v4, LPX1;->k:LJQ0;

    invoke-static {v11, v5, v8}, LQX1;->b(FLjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    move-object/from16 v25, v5

    check-cast v25, LJQ0;

    iget-wide v8, v2, LPX1;->l:J

    move-object/from16 p2, v13

    iget-wide v12, v4, LPX1;->l:J

    invoke-static {v8, v9, v12, v13, v11}, LyB2;->L(JJF)J

    move-result-wide v26

    iget-object v5, v2, LPX1;->m:Lv72;

    iget-object v8, v4, LPX1;->m:Lv72;

    invoke-static {v11, v5, v8}, LQX1;->b(FLjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    move-object/from16 v28, v5

    check-cast v28, Lv72;

    iget-object v5, v2, LPX1;->n:LsS1;

    if-nez v5, :cond_e

    new-instance v5, LsS1;

    invoke-direct {v5}, LsS1;-><init>()V

    :cond_e
    iget-object v8, v4, LPX1;->n:LsS1;

    if-nez v8, :cond_f

    new-instance v8, LsS1;

    invoke-direct {v8}, LsS1;-><init>()V

    :cond_f
    new-instance v29, LsS1;

    iget-wide v12, v5, LsS1;->a:J

    move-object/from16 v24, v10

    iget-wide v9, v8, LsS1;->a:J

    invoke-static {v12, v13, v9, v10, v11}, LyB2;->L(JJF)J

    move-result-wide v30

    iget-wide v9, v5, LsS1;->b:J

    iget-wide v12, v8, LsS1;->b:J

    invoke-static {v9, v10, v12, v13, v11}, Lrh0;->F(JJF)J

    move-result-wide v32

    iget v5, v5, LsS1;->c:F

    iget v8, v8, LsS1;->c:F

    invoke-static {v5, v8, v11}, LeM;->a0(FFF)F

    move-result v34

    invoke-direct/range {v29 .. v34}, LsS1;-><init>(JJF)V

    iget-object v5, v2, LPX1;->o:LQo1;

    iget-object v8, v4, LPX1;->o:LQo1;

    if-nez v5, :cond_10

    if-nez v8, :cond_10

    const/16 v30, 0x0

    goto :goto_5

    :cond_10
    if-nez v5, :cond_11

    sget-object v5, LQo1;->a:LQo1;

    :cond_11
    move-object/from16 v30, v5

    :goto_5
    iget-object v2, v2, LPX1;->p:LJW;

    iget-object v4, v4, LPX1;->p:LJW;

    invoke-static {v11, v2, v4}, LQX1;->b(FLjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v31, v2

    check-cast v31, LJW;

    new-instance v12, LPX1;

    new-instance v2, LUm;

    invoke-direct {v2, v7}, LUm;-><init>(F)V

    move-object/from16 v13, p2

    move-object/from16 v23, v2

    invoke-direct/range {v12 .. v31}, LPX1;-><init>(LD82;JLoc0;Lhc0;Lic0;LIb0;Ljava/lang/String;JLUm;LE82;LJQ0;JLv72;LsS1;LQo1;LJW;)V

    iget-object v1, v1, LF92;->b:Lql1;

    iget-object v2, v3, LF92;->b:Lql1;

    sget v3, Lrl1;->b:I

    new-instance v13, Lql1;

    iget v3, v1, Lql1;->a:I

    new-instance v4, LJ62;

    invoke-direct {v4, v3}, LJ62;-><init>(I)V

    iget v3, v2, Lql1;->a:I

    new-instance v5, LJ62;

    invoke-direct {v5, v3}, LJ62;-><init>(I)V

    invoke-static {v11, v4, v5}, LQX1;->b(FLjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LJ62;

    iget v14, v3, LJ62;->a:I

    iget v3, v1, Lql1;->b:I

    new-instance v4, Lz72;

    invoke-direct {v4, v3}, Lz72;-><init>(I)V

    iget v3, v2, Lql1;->b:I

    new-instance v5, Lz72;

    invoke-direct {v5, v3}, Lz72;-><init>(I)V

    invoke-static {v11, v4, v5}, LQX1;->b(FLjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lz72;

    iget v15, v3, Lz72;->a:I

    iget-wide v3, v1, Lql1;->c:J

    iget-wide v7, v2, Lql1;->c:J

    invoke-static {v3, v4, v7, v8, v11}, LQX1;->c(JJF)J

    move-result-wide v16

    iget-object v3, v1, Lql1;->d:LF82;

    if-nez v3, :cond_12

    sget-object v3, LF82;->c:LF82;

    :cond_12
    iget-object v4, v2, Lql1;->d:LF82;

    if-nez v4, :cond_13

    sget-object v4, LF82;->c:LF82;

    :cond_13
    new-instance v5, LF82;

    iget-wide v7, v3, LF82;->a:J

    iget-wide v9, v4, LF82;->a:J

    invoke-static {v7, v8, v9, v10, v11}, LQX1;->c(JJF)J

    move-result-wide v7

    iget-wide v9, v3, LF82;->b:J

    iget-wide v3, v4, LF82;->b:J

    invoke-static {v9, v10, v3, v4, v11}, LQX1;->c(JJF)J

    move-result-wide v3

    invoke-direct {v5, v7, v8, v3, v4}, LF82;-><init>(JJ)V

    iget-object v3, v1, Lql1;->e:LBo1;

    iget-object v4, v2, Lql1;->e:LBo1;

    if-nez v3, :cond_14

    if-nez v4, :cond_14

    const/16 v19, 0x0

    goto :goto_7

    :cond_14
    sget-object v7, LBo1;->c:LBo1;

    if-nez v3, :cond_15

    move-object v9, v7

    goto :goto_6

    :cond_15
    move-object v9, v3

    :goto_6
    iget-boolean v3, v9, LBo1;->a:Z

    if-nez v4, :cond_16

    move-object v4, v7

    :cond_16
    iget-boolean v7, v4, LBo1;->a:Z

    if-ne v3, v7, :cond_17

    move-object/from16 v19, v9

    goto :goto_7

    :cond_17
    new-instance v8, LBo1;

    iget v9, v9, LBo1;->b:I

    new-instance v10, Lc00;

    invoke-direct {v10, v9}, Lc00;-><init>(I)V

    iget v4, v4, LBo1;->b:I

    new-instance v9, Lc00;

    invoke-direct {v9, v4}, Lc00;-><init>(I)V

    invoke-static {v11, v10, v9}, LQX1;->b(FLjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lc00;

    iget v4, v4, Lc00;->a:I

    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v3

    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v7

    invoke-static {v11, v3, v7}, LQX1;->b(FLjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    invoke-direct {v8, v4, v3}, LBo1;-><init>(IZ)V

    move-object/from16 v19, v8

    :goto_7
    iget-object v3, v1, Lql1;->f:LrO0;

    iget-object v4, v2, Lql1;->f:LrO0;

    invoke-static {v11, v3, v4}, LQX1;->b(FLjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    move-object/from16 v20, v3

    check-cast v20, LrO0;

    iget v3, v1, Lql1;->g:I

    new-instance v4, LmO0;

    invoke-direct {v4, v3}, LmO0;-><init>(I)V

    iget v3, v2, Lql1;->g:I

    new-instance v7, LmO0;

    invoke-direct {v7, v3}, LmO0;-><init>(I)V

    invoke-static {v11, v4, v7}, LQX1;->b(FLjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LmO0;

    iget v3, v3, LmO0;->a:I

    iget v4, v1, Lql1;->h:I

    new-instance v7, LIl0;

    invoke-direct {v7, v4}, LIl0;-><init>(I)V

    iget v4, v2, Lql1;->h:I

    new-instance v8, LIl0;

    invoke-direct {v8, v4}, LIl0;-><init>(I)V

    invoke-static {v11, v7, v8}, LQX1;->b(FLjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LIl0;

    iget v4, v4, LIl0;->a:I

    iget-object v1, v1, Lql1;->i:Ln92;

    iget-object v2, v2, Lql1;->i:Ln92;

    invoke-static {v11, v1, v2}, LQX1;->b(FLjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    move-object/from16 v23, v1

    check-cast v23, Ln92;

    move/from16 v21, v3

    move/from16 v22, v4

    move-object/from16 v18, v5

    invoke-direct/range {v13 .. v23}, Lql1;-><init>(IIJLF82;LBo1;LrO0;IILn92;)V

    invoke-direct {v6, v12, v13}, LF92;-><init>(LPX1;Lql1;)V

    iget-boolean v1, v0, LN72;->n:Z

    if-eqz v1, :cond_18

    iget-object v1, v0, LN72;->o:Ld02;

    invoke-interface {v1}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lzz;

    iget-wide v7, v1, Lzz;->a:J

    const/16 v19, 0x0

    const v20, 0xfffffe

    const-wide/16 v9, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const-wide/16 v13, 0x0

    const/4 v15, 0x0

    const-wide/16 v16, 0x0

    const/16 v18, 0x0

    invoke-static/range {v6 .. v20}, LF92;->a(LF92;JJLoc0;LIb0;JLF12;JLVo1;LrO0;I)LF92;

    move-result-object v6

    :cond_18
    move-object v3, v6

    iget-object v1, v0, LN72;->l:Ld02;

    invoke-interface {v1}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lzz;

    iget-wide v1, v1, Lzz;->a:J

    iget-object v4, v0, LN72;->m:Lkotlin/jvm/functions/Function2;

    const/4 v6, 0x0

    move-object/from16 v5, p1

    invoke-static/range {v1 .. v6}, LS72;->b(JLF92;Lkotlin/jvm/functions/Function2;LXB;I)V

    :goto_8
    sget-object v1, LTi2;->a:LTi2;

    return-object v1
.end method
