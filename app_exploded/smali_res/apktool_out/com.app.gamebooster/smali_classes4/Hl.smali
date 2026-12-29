.class public final LHl;
.super Lg11;
.source "SourceFile"

# interfaces
.implements LHW;
.implements Lnd1;
.implements LOP1;


# instance fields
.field public a:J

.field public b:LRq;

.field public c:F

.field public d:LAS1;

.field public e:J

.field public f:LbJ0;

.field public g:Lvh1;

.field public h:LAS1;

.field public i:Lvh1;


# virtual methods
.method public final E()V
    .locals 2

    const-wide v0, 0x7fc000007fc00000L    # 2.247117487993712E307

    iput-wide v0, p0, LHl;->e:J

    const/4 v0, 0x0

    iput-object v0, p0, LHl;->f:LbJ0;

    iput-object v0, p0, LHl;->g:Lvh1;

    iput-object v0, p0, LHl;->h:LAS1;

    invoke-static {p0}, Laz0;->u(LHW;)V

    return-void
.end method

.method public final J(LYP1;)V
    .locals 1

    iget-object v0, p0, LHl;->d:LAS1;

    invoke-static {p1, v0}, LWP1;->f(LYP1;LAS1;)V

    return-void
.end method

.method public final a()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final draw(LKE;)V
    .locals 21

    move-object/from16 v0, p0

    iget-object v1, v0, LHl;->d:LAS1;

    sget-object v2, LeM;->d:Lcl0;

    if-ne v1, v2, :cond_2

    iget-wide v1, v0, LHl;->a:J

    sget-wide v3, Lzz;->g:J

    invoke-static {v1, v2, v3, v4}, Lzz;->c(JJ)Z

    move-result v1

    if-nez v1, :cond_0

    iget-wide v2, v0, LHl;->a:J

    const-wide/16 v4, 0x0

    const/16 v6, 0x7e

    move-object/from16 v1, p1

    invoke-static/range {v1 .. v6}, LIW;->l(LIW;JJI)V

    :cond_0
    iget-object v2, v0, LHl;->b:LRq;

    if-eqz v2, :cond_1

    iget v7, v0, LHl;->c:F

    const/4 v8, 0x0

    const/16 v9, 0x76

    const-wide/16 v3, 0x0

    const-wide/16 v5, 0x0

    move-object/from16 v1, p1

    invoke-static/range {v1 .. v9}, LIW;->o0(LKE;LRq;JJFLJW;I)V

    goto/16 :goto_2

    :cond_1
    move-object/from16 v1, p1

    goto/16 :goto_2

    :cond_2
    move-object/from16 v1, p1

    move-object v2, v1

    check-cast v2, LwJ0;

    iget-object v3, v2, LwJ0;->a:Lvu;

    invoke-interface {v3}, LIW;->b()J

    move-result-wide v4

    iget-wide v6, v0, LHl;->e:J

    invoke-static {v4, v5, v6, v7}, LoV1;->a(JJ)Z

    move-result v4

    if-eqz v4, :cond_3

    invoke-virtual {v2}, LwJ0;->getLayoutDirection()LbJ0;

    move-result-object v4

    iget-object v5, v0, LHl;->f:LbJ0;

    if-ne v4, v5, :cond_3

    iget-object v4, v0, LHl;->h:LAS1;

    iget-object v5, v0, LHl;->d:LAS1;

    invoke-static {v4, v5}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_3

    iget-object v4, v0, LHl;->g:Lvh1;

    invoke-static {v4}, Lbz0;->n(Ljava/lang/Object;)V

    goto :goto_0

    :cond_3
    new-instance v4, LV9;

    const/4 v5, 0x3

    invoke-direct {v4, v5, v0, v2}, LV9;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-static {v0, v4}, Lpe0;->I(Lg11;Lte0;)V

    iget-object v4, v0, LHl;->i:Lvh1;

    const/4 v5, 0x0

    iput-object v5, v0, LHl;->i:Lvh1;

    :goto_0
    iput-object v4, v0, LHl;->g:Lvh1;

    invoke-interface {v3}, LIW;->b()J

    move-result-wide v5

    iput-wide v5, v0, LHl;->e:J

    invoke-virtual {v2}, LwJ0;->getLayoutDirection()LbJ0;

    move-result-object v3

    iput-object v3, v0, LHl;->f:LbJ0;

    iget-object v3, v0, LHl;->d:LAS1;

    iput-object v3, v0, LHl;->h:LAS1;

    invoke-static {v4}, Lbz0;->n(Ljava/lang/Object;)V

    iget-wide v5, v0, LHl;->a:J

    sget-wide v7, Lzz;->g:J

    invoke-static {v5, v6, v7, v8}, Lzz;->c(JJ)Z

    move-result v3

    if-nez v3, :cond_4

    iget-wide v5, v0, LHl;->a:J

    invoke-static {v1, v4, v5, v6}, LY51;->q(LIW;Lvh1;J)V

    :cond_4
    iget-object v3, v0, LHl;->b:LRq;

    if-eqz v3, :cond_9

    iget v5, v0, LHl;->c:F

    instance-of v6, v4, Lth1;

    const-wide v8, 0xffffffffL

    const/16 v10, 0x20

    sget-object v11, LG70;->a:LG70;

    if-eqz v6, :cond_5

    check-cast v4, Lth1;

    iget-object v4, v4, Lth1;->a:LiE1;

    iget v6, v4, LiE1;->a:F

    iget v7, v4, LiE1;->b:F

    invoke-static {v6}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v6

    int-to-long v12, v6

    invoke-static {v7}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v6

    int-to-long v6, v6

    shl-long/2addr v12, v10

    and-long/2addr v6, v8

    or-long/2addr v6, v12

    invoke-static {v4}, LY51;->R(LiE1;)J

    move-result-wide v8

    move-wide/from16 v19, v8

    move v8, v5

    move-wide v4, v6

    move-wide/from16 v6, v19

    move-object v9, v11

    invoke-virtual/range {v2 .. v9}, LwJ0;->f(LRq;JJFLJW;)V

    goto/16 :goto_2

    :cond_5
    move-object v6, v11

    instance-of v7, v4, Luh1;

    move v11, v7

    const/4 v7, 0x3

    if-eqz v11, :cond_7

    move-object v11, v4

    check-cast v11, Luh1;

    move-object v4, v3

    iget-object v3, v11, Luh1;->b:Lia;

    if-eqz v3, :cond_6

    :goto_1
    invoke-virtual/range {v2 .. v7}, LwJ0;->a0(Lkm1;LRq;FLJW;I)V

    goto/16 :goto_2

    :cond_6
    move-object v3, v4

    iget-object v4, v11, Luh1;->a:LMJ1;

    iget-wide v11, v4, LMJ1;->h:J

    shr-long/2addr v11, v10

    long-to-int v7, v11

    invoke-static {v7}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v7

    iget v11, v4, LMJ1;->a:F

    iget v12, v4, LMJ1;->b:F

    invoke-static {v11}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v11

    int-to-long v13, v11

    invoke-static {v12}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v11

    int-to-long v11, v11

    shl-long/2addr v13, v10

    and-long/2addr v11, v8

    or-long/2addr v11, v13

    invoke-virtual {v4}, LMJ1;->b()F

    move-result v13

    invoke-virtual {v4}, LMJ1;->a()F

    move-result v4

    invoke-static {v13}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v13

    int-to-long v13, v13

    invoke-static {v4}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v4

    move-wide v15, v8

    int-to-long v8, v4

    shl-long/2addr v13, v10

    and-long/2addr v8, v15

    or-long/2addr v8, v13

    invoke-static {v7}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v4

    int-to-long v13, v4

    invoke-static {v7}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v4

    move v7, v10

    move-wide/from16 v17, v11

    int-to-long v10, v4

    shl-long v12, v13, v7

    and-long/2addr v10, v15

    or-long/2addr v10, v12

    move-wide/from16 v19, v10

    move-object v11, v6

    move-wide v6, v8

    move-wide/from16 v8, v19

    move v10, v5

    move-wide/from16 v4, v17

    invoke-virtual/range {v2 .. v11}, LwJ0;->j(LRq;JJJFLJW;)V

    goto :goto_2

    :cond_7
    instance-of v8, v4, Lsh1;

    if-eqz v8, :cond_8

    check-cast v4, Lsh1;

    iget-object v4, v4, Lsh1;->a:Lkm1;

    move-object/from16 v19, v4

    move-object v4, v3

    move-object/from16 v3, v19

    goto :goto_1

    :cond_8
    new-instance v1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v1

    :cond_9
    :goto_2
    check-cast v1, LwJ0;

    invoke-virtual {v1}, LwJ0;->a()V

    return-void
.end method

.method public final getShouldAutoInvalidate()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method
