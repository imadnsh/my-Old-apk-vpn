.class public final LoG;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LnX0;


# instance fields
.field public final synthetic a:LeN0;

.field public final synthetic b:Lkotlin/jvm/functions/Function1;

.field public final synthetic c:LB82;

.field public final synthetic d:Lvd1;

.field public final synthetic e:LcR;

.field public final synthetic f:I


# direct methods
.method public constructor <init>(LeN0;Lkotlin/jvm/functions/Function1;LB82;Lvd1;LcR;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LoG;->a:LeN0;

    iput-object p2, p0, LoG;->b:Lkotlin/jvm/functions/Function1;

    iput-object p3, p0, LoG;->c:LB82;

    iput-object p4, p0, LoG;->d:Lvd1;

    iput-object p5, p0, LoG;->e:LcR;

    iput p6, p0, LoG;->f:I

    return-void
.end method


# virtual methods
.method public final maxIntrinsicWidth(LTy0;Ljava/util/List;I)I
    .locals 0

    iget-object p2, p0, LoG;->a:LeN0;

    iget-object p3, p2, LeN0;->a:Ly72;

    check-cast p1, Lk91;

    iget-object p1, p1, Lk91;->o:Landroidx/compose/ui/node/LayoutNode;

    iget-object p1, p1, Landroidx/compose/ui/node/LayoutNode;->A:LbJ0;

    invoke-virtual {p3, p1}, Ly72;->a(LbJ0;)V

    iget-object p1, p2, LeN0;->a:Ly72;

    iget-object p1, p1, Ly72;->j:LsN;

    if-eqz p1, :cond_0

    invoke-virtual {p1}, LsN;->b()F

    move-result p1

    invoke-static {p1}, LGz0;->F(F)I

    move-result p1

    return p1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "layoutIntrinsics must be called first"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final measure-3p2s80s(LpX0;Ljava/util/List;J)LoX0;
    .locals 29

    move-object/from16 v1, p0

    iget-object v0, v1, LoG;->a:LeN0;

    invoke-static {}, LeM;->J()LOW1;

    move-result-object v2

    if-eqz v2, :cond_0

    invoke-virtual {v2}, LOW1;->e()Lkotlin/jvm/functions/Function1;

    move-result-object v3

    goto :goto_0

    :cond_0
    const/4 v3, 0x0

    :goto_0
    invoke-static {v2}, LeM;->c0(LOW1;)LOW1;

    move-result-object v4

    :try_start_0
    invoke-virtual {v0}, LeN0;->d()Lf92;

    move-result-object v15
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-static {v2, v4, v3}, LeM;->m0(LOW1;LOW1;Lkotlin/jvm/functions/Function1;)V

    if-eqz v15, :cond_1

    iget-object v2, v15, Lf92;->a:Le92;

    goto :goto_1

    :cond_1
    const/4 v2, 0x0

    :goto_1
    iget-object v3, v0, LeN0;->a:Ly72;

    invoke-interface/range {p1 .. p1}, LTy0;->getLayoutDirection()LbJ0;

    move-result-object v10

    iget v4, v3, Ly72;->f:I

    iget-boolean v5, v3, Ly72;->e:Z

    iget v6, v3, Ly72;->c:I

    const-wide v16, 0xffffffffL

    const/16 v18, 0x20

    if-eqz v2, :cond_8

    iget-object v11, v2, Le92;->b:LS21;

    iget-object v12, v2, Le92;->a:LZ82;

    iget-object v13, v3, Ly72;->a:Lwd;

    iget-object v7, v3, Ly72;->b:LF92;

    iget-object v8, v3, Ly72;->i:Ljava/util/List;

    iget-object v14, v3, Ly72;->g:LcR;

    iget-object v9, v3, Ly72;->h:LHb0;

    move-object/from16 v21, v2

    iget-object v2, v11, LS21;->a:LsN;

    invoke-virtual {v2}, LsN;->a()Z

    move-result v2

    if-eqz v2, :cond_2

    move-wide/from16 v12, p3

    move-object/from16 v22, v0

    goto/16 :goto_3

    :cond_2
    iget-object v2, v12, LZ82;->a:Lwd;

    move-object/from16 v22, v0

    iget-wide v0, v12, LZ82;->j:J

    invoke-static {v2, v13}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_7

    iget-object v2, v12, LZ82;->b:LF92;

    invoke-virtual {v2, v7}, LF92;->c(LF92;)Z

    move-result v2

    if-eqz v2, :cond_7

    iget-object v2, v12, LZ82;->c:Ljava/util/List;

    invoke-static {v2, v8}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_7

    iget v2, v12, LZ82;->d:I

    if-ne v2, v6, :cond_7

    iget-boolean v2, v12, LZ82;->e:Z

    if-ne v2, v5, :cond_7

    iget v2, v12, LZ82;->f:I

    if-ne v2, v4, :cond_7

    iget-object v2, v12, LZ82;->g:LcR;

    invoke-static {v2, v14}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_7

    iget-object v2, v12, LZ82;->h:LbJ0;

    if-ne v2, v10, :cond_7

    iget-object v2, v12, LZ82;->i:LHb0;

    invoke-static {v2, v9}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_3

    goto :goto_2

    :cond_3
    invoke-static/range {p3 .. p4}, LqE;->j(J)I

    move-result v2

    invoke-static {v0, v1}, LqE;->j(J)I

    move-result v7

    if-eq v2, v7, :cond_4

    goto :goto_2

    :cond_4
    if-nez v5, :cond_5

    const/4 v2, 0x2

    if-ne v4, v2, :cond_6

    :cond_5
    invoke-static/range {p3 .. p4}, LqE;->h(J)I

    move-result v2

    invoke-static {v0, v1}, LqE;->h(J)I

    move-result v7

    if-ne v2, v7, :cond_7

    invoke-static/range {p3 .. p4}, LqE;->g(J)I

    move-result v2

    invoke-static {v0, v1}, LqE;->g(J)I

    move-result v0

    if-ne v2, v0, :cond_7

    :cond_6
    new-instance v2, LZ82;

    iget-object v0, v12, LZ82;->a:Lwd;

    iget-object v4, v3, Ly72;->b:LF92;

    iget-object v5, v12, LZ82;->c:Ljava/util/List;

    iget v6, v12, LZ82;->d:I

    iget-boolean v7, v12, LZ82;->e:Z

    iget v8, v12, LZ82;->f:I

    iget-object v9, v12, LZ82;->g:LcR;

    iget-object v10, v12, LZ82;->h:LbJ0;

    iget-object v1, v12, LZ82;->i:LHb0;

    move-object v3, v11

    move-object v11, v1

    move-object v1, v3

    move-wide/from16 v12, p3

    move-object v3, v0

    move-object/from16 v14, v21

    const/4 v0, 0x0

    invoke-direct/range {v2 .. v13}, LZ82;-><init>(Lwd;LF92;Ljava/util/List;IZILcR;LbJ0;LHb0;J)V

    iget v3, v1, LS21;->d:F

    invoke-static {v3}, LGz0;->F(F)I

    move-result v3

    iget v4, v1, LS21;->e:F

    invoke-static {v4}, LGz0;->F(F)I

    move-result v4

    int-to-long v5, v3

    shl-long v5, v5, v18

    int-to-long v3, v4

    and-long v3, v3, v16

    or-long/2addr v3, v5

    invoke-static {v12, v13, v3, v4}, LtE;->d(JJ)J

    move-result-wide v3

    new-instance v5, Le92;

    invoke-direct {v5, v2, v1, v3, v4}, Le92;-><init>(LZ82;LS21;J)V

    move-object/from16 v23, v14

    move-object/from16 p2, v15

    goto/16 :goto_8

    :cond_7
    :goto_2
    move-wide/from16 v12, p3

    :goto_3
    move-object/from16 v14, v21

    goto :goto_4

    :cond_8
    move-wide/from16 v12, p3

    move-object/from16 v22, v0

    move-object v14, v2

    :goto_4
    const/4 v0, 0x0

    invoke-virtual {v3, v10}, Ly72;->a(LbJ0;)V

    invoke-static {v12, v13}, LqE;->j(J)I

    move-result v1

    if-nez v5, :cond_9

    const/4 v2, 0x2

    if-ne v4, v2, :cond_a

    :cond_9
    invoke-static {v12, v13}, LqE;->d(J)Z

    move-result v2

    if-eqz v2, :cond_a

    invoke-static {v12, v13}, LqE;->h(J)I

    move-result v2

    goto :goto_5

    :cond_a
    const v2, 0x7fffffff

    :goto_5
    if-nez v5, :cond_b

    const/4 v5, 0x2

    if-ne v4, v5, :cond_b

    const/16 v27, 0x1

    goto :goto_6

    :cond_b
    move/from16 v27, v6

    :goto_6
    const-string v4, "layoutIntrinsics must be called first"

    if-ne v1, v2, :cond_c

    goto :goto_7

    :cond_c
    iget-object v5, v3, Ly72;->j:LsN;

    if-eqz v5, :cond_11

    invoke-virtual {v5}, LsN;->b()F

    move-result v5

    invoke-static {v5}, LGz0;->F(F)I

    move-result v5

    invoke-static {v5, v1, v2}, Lfk0;->r(III)I

    move-result v2

    :goto_7
    new-instance v23, LS21;

    iget-object v1, v3, Ly72;->j:LsN;

    if-eqz v1, :cond_10

    invoke-static {v12, v13}, LqE;->g(J)I

    move-result v4

    invoke-static {v0, v2, v0, v4}, LY51;->A(IIII)J

    move-result-wide v25

    iget v2, v3, Ly72;->f:I

    move-object/from16 v24, v1

    move/from16 v28, v2

    invoke-direct/range {v23 .. v28}, LS21;-><init>(LsN;JII)V

    move-object/from16 v1, v23

    iget v2, v1, LS21;->d:F

    invoke-static {v2}, LGz0;->F(F)I

    move-result v2

    iget v4, v1, LS21;->e:F

    invoke-static {v4}, LGz0;->F(F)I

    move-result v4

    int-to-long v5, v2

    shl-long v5, v5, v18

    int-to-long v7, v4

    and-long v7, v7, v16

    or-long v4, v5, v7

    invoke-static {v12, v13, v4, v5}, LtE;->d(JJ)J

    move-result-wide v4

    new-instance v2, Le92;

    move-object v6, v2

    new-instance v2, LZ82;

    iget-object v7, v3, Ly72;->a:Lwd;

    move-wide v8, v4

    iget-object v4, v3, Ly72;->b:LF92;

    iget-object v5, v3, Ly72;->i:Ljava/util/List;

    move-object v11, v6

    iget v6, v3, Ly72;->c:I

    move-object/from16 v19, v7

    iget-boolean v7, v3, Ly72;->e:Z

    move-wide/from16 v20, v8

    iget v8, v3, Ly72;->f:I

    iget-object v9, v3, Ly72;->g:LcR;

    iget-object v3, v3, Ly72;->h:LHb0;

    move-object v0, v11

    move-object/from16 v23, v14

    move-object/from16 p2, v15

    move-wide/from16 v14, v20

    move-object v11, v3

    move-object/from16 v3, v19

    invoke-direct/range {v2 .. v13}, LZ82;-><init>(Lwd;LF92;Ljava/util/List;IZILcR;LbJ0;LHb0;J)V

    invoke-direct {v0, v2, v1, v14, v15}, Le92;-><init>(LZ82;LS21;J)V

    move-object v5, v0

    :goto_8
    iget-wide v0, v5, Le92;->c:J

    shr-long v2, v0, v18

    long-to-int v2, v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    and-long v0, v0, v16

    long-to-int v0, v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v1

    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    move-result v0

    move-object/from16 v14, v23

    invoke-static {v14, v5}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_e

    new-instance v2, Lf92;

    if-eqz p2, :cond_d

    move-object/from16 v3, p2

    iget-object v14, v3, Lf92;->c:LYI0;

    goto :goto_9

    :cond_d
    const/4 v14, 0x0

    :goto_9
    invoke-direct {v2, v5, v14}, Lf92;-><init>(Le92;LYI0;)V

    move-object/from16 v3, v22

    iget-object v4, v3, LeN0;->i:LOl1;

    invoke-virtual {v4, v2}, LOl1;->setValue(Ljava/lang/Object;)V

    const/4 v2, 0x0

    iput-boolean v2, v3, LeN0;->p:Z

    move-object/from16 v6, p0

    iget-object v4, v6, LoG;->b:Lkotlin/jvm/functions/Function1;

    invoke-interface {v4, v5}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v4, v6, LoG;->c:LB82;

    iget-object v7, v6, LoG;->d:Lvd1;

    invoke-static {v3, v4, v7}, LCg2;->e0(LeN0;LB82;Lvd1;)V

    goto :goto_a

    :cond_e
    move-object/from16 v6, p0

    move-object/from16 v3, v22

    const/4 v2, 0x0

    :goto_a
    iget v4, v6, LoG;->f:I

    const/4 v7, 0x1

    if-ne v4, v7, :cond_f

    iget-object v4, v5, Le92;->b:LS21;

    invoke-virtual {v4, v2}, LS21;->b(I)F

    move-result v2

    invoke-static {v2}, LGz0;->F(F)I

    move-result v8

    goto :goto_b

    :cond_f
    move v8, v2

    :goto_b
    iget-object v2, v6, LoG;->e:LcR;

    invoke-interface {v2, v8}, LcR;->X(I)F

    move-result v2

    iget-object v3, v3, LeN0;->g:LOl1;

    new-instance v4, LGV;

    invoke-direct {v4, v2}, LGV;-><init>(F)V

    invoke-virtual {v3, v4}, LOl1;->setValue(Ljava/lang/Object;)V

    sget-object v2, Ls7;->a:LXk0;

    iget v3, v5, Le92;->d:F

    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    move-result v3

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    new-instance v4, Lkotlin/Pair;

    invoke-direct {v4, v2, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-object v2, Ls7;->b:LXk0;

    iget v3, v5, Le92;->e:F

    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    move-result v3

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    new-instance v5, Lkotlin/Pair;

    invoke-direct {v5, v2, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v4, v5}, [Lkotlin/Pair;

    move-result-object v2

    invoke-static {v2}, LfW0;->j0([Lkotlin/Pair;)Ljava/util/Map;

    move-result-object v2

    new-instance v3, LEb;

    const/16 v4, 0x1d

    invoke-direct {v3, v4}, LEb;-><init>(I)V

    move-object/from16 v4, p1

    invoke-interface {v4, v1, v0, v2, v3}, LpX0;->R(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)LoX0;

    move-result-object v0

    return-object v0

    :cond_10
    move-object/from16 v6, p0

    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-direct {v0, v4}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_11
    move-object/from16 v6, p0

    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-direct {v0, v4}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :catchall_0
    move-exception v0

    move-object v6, v1

    invoke-static {v2, v4, v3}, LeM;->m0(LOW1;LOW1;Lkotlin/jvm/functions/Function1;)V

    throw v0
.end method
