.class public abstract LUW0;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method static constructor <clinit>()V
    .locals 2

    sget-object v0, LQC;->M:LQC;

    new-instance v1, LPM0;

    invoke-direct {v1, v0}, LPM0;-><init>(Lte0;)V

    return-void
.end method

.method public static final a(LKz;LfT1;Lrh2;LwB;LXB;I)V
    .locals 14

    move-object/from16 v0, p4

    check-cast v0, LfC;

    const v1, -0x7ec9fb7e

    invoke-virtual {v0, v1}, LfC;->a0(I)LfC;

    invoke-virtual {v0, p0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    const/4 v1, 0x4

    goto :goto_0

    :cond_0
    const/4 v1, 0x2

    :goto_0
    or-int v1, p5, v1

    or-int/lit16 v1, v1, 0x90

    and-int/lit16 v1, v1, 0x493

    const/16 v2, 0x492

    if-ne v1, v2, :cond_2

    invoke-virtual {v0}, LfC;->A()Z

    move-result v1

    if-nez v1, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {v0}, LfC;->R()V

    move-object v8, p1

    move-object/from16 v9, p2

    move-object/from16 v10, p3

    goto/16 :goto_4

    :cond_2
    :goto_1
    invoke-virtual {v0}, LfC;->T()V

    and-int/lit8 v1, p5, 0x1

    if-eqz v1, :cond_4

    invoke-virtual {v0}, LfC;->y()Z

    move-result v1

    if-eqz v1, :cond_3

    goto :goto_2

    :cond_3
    invoke-virtual {v0}, LfC;->R()V

    move-object v1, p1

    move-object/from16 v2, p2

    goto :goto_3

    :cond_4
    :goto_2
    sget-object v1, LgT1;->a:LD02;

    invoke-virtual {v0, v1}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LfT1;

    sget-object v2, Lsh2;->a:LD02;

    invoke-virtual {v0, v2}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lrh2;

    :goto_3
    invoke-virtual {v0}, LfC;->q()V

    const/4 v3, 0x0

    const/4 v4, 0x7

    const/4 v5, 0x0

    invoke-static {v5, v0, v3, v4}, LjJ1;->a(FLXB;II)LHu0;

    move-result-object v3

    iget-wide v4, p0, LKz;->a:J

    invoke-virtual {v0, v4, v5}, LfC;->e(J)Z

    move-result v6

    invoke-virtual {v0}, LfC;->L()Ljava/lang/Object;

    move-result-object v7

    if-nez v6, :cond_5

    sget-object v6, LWB;->a:LZ81;

    if-ne v7, v6, :cond_6

    :cond_5
    new-instance v7, Lz92;

    const v6, 0x3ecccccd    # 0.4f

    invoke-static {v6, v4, v5}, Lzz;->b(FJ)J

    move-result-wide v8

    invoke-direct {v7, v4, v5, v8, v9}, Lz92;-><init>(JJ)V

    invoke-virtual {v0, v7}, LfC;->j0(Ljava/lang/Object;)V

    :cond_6
    check-cast v7, Lz92;

    sget-object v4, LMz;->a:LD02;

    invoke-virtual {v4, p0}, LD02;->a(Ljava/lang/Object;)Lfv1;

    move-result-object v8

    sget-object v4, LJu0;->a:LYC;

    invoke-virtual {v4, v3}, LYC;->a(Ljava/lang/Object;)Lfv1;

    move-result-object v9

    sget-object v3, LoJ1;->a:LD02;

    sget-object v4, LOA;->b:LOA;

    invoke-virtual {v3, v4}, LD02;->a(Ljava/lang/Object;)Lfv1;

    move-result-object v10

    sget-object v3, LgT1;->a:LD02;

    invoke-virtual {v3, v1}, LD02;->a(Ljava/lang/Object;)Lfv1;

    move-result-object v11

    sget-object v3, LA92;->a:LYC;

    invoke-virtual {v3, v7}, LYC;->a(Ljava/lang/Object;)Lfv1;

    move-result-object v12

    sget-object v3, Lsh2;->a:LD02;

    invoke-virtual {v3, v2}, LD02;->a(Ljava/lang/Object;)Lfv1;

    move-result-object v13

    filled-new-array/range {v8 .. v13}, [Lfv1;

    move-result-object v3

    new-instance v4, Lb7;

    const/16 v5, 0x8

    move-object/from16 v10, p3

    invoke-direct {v4, v5, v2, v10}, Lb7;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    const v5, -0x3f9276be

    invoke-static {v5, v4, v0}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v4

    const/16 v5, 0x38

    invoke-static {v3, v4, v0, v5}, LGz0;->c([Lfv1;Lkotlin/jvm/functions/Function2;LXB;I)V

    move-object v8, v1

    move-object v9, v2

    :goto_4
    invoke-virtual {v0}, LfC;->r()LND1;

    move-result-object v0

    if-eqz v0, :cond_7

    new-instance v6, LCH;

    move-object v7, p0

    move/from16 v11, p5

    invoke-direct/range {v6 .. v11}, LCH;-><init>(LKz;LfT1;Lrh2;LwB;I)V

    iput-object v6, v0, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_7
    return-void
.end method
