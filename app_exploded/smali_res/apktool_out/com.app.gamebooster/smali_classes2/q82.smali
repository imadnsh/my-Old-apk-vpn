.class public final Lq82;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final A:LiV1;

.field public B:Z

.field public final a:LNi2;

.field public b:Lvd1;

.field public c:Lkotlin/jvm/functions/Function1;

.field public d:LeN0;

.field public final e:LOl1;

.field public f:LPp2;

.field public g:Lte0;

.field public h:Lay;

.field public i:LSG;

.field public j:LNo1;

.field public k:Luj0;

.field public l:LZa0;

.field public final m:LOl1;

.field public final n:LOl1;

.field public o:J

.field public p:Lv92;

.field public q:J

.field public final r:LOl1;

.field public final s:LOl1;

.field public t:I

.field public u:LB82;

.field public v:LiV1;

.field public w:Lv92;

.field public final x:LOl1;

.field public final y:LhL1;

.field public final z:Lo82;


# direct methods
.method public constructor <init>(LNi2;)V
    .locals 5

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lq82;->a:LNi2;

    sget-object p1, Lvl2;->a:LAd1;

    iput-object p1, p0, Lq82;->b:Lvd1;

    new-instance p1, LSB0;

    const/16 v0, 0x9

    invoke-direct {p1, v0}, LSB0;-><init>(I)V

    iput-object p1, p0, Lq82;->c:Lkotlin/jvm/functions/Function1;

    new-instance p1, LB82;

    const/4 v0, 0x0

    const-wide/16 v1, 0x0

    const/4 v3, 0x7

    invoke-direct {p1, v0, v1, v2, v3}, LB82;-><init>(Ljava/lang/String;JI)V

    invoke-static {p1}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object p1

    iput-object p1, p0, Lq82;->e:LOl1;

    sget-object p1, LTA1;->h:LqP1;

    iput-object p1, p0, Lq82;->f:LPp2;

    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {p1}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object v4

    iput-object v4, p0, Lq82;->m:LOl1;

    invoke-static {p1}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object p1

    iput-object p1, p0, Lq82;->n:LOl1;

    iput-wide v1, p0, Lq82;->o:J

    iput-wide v1, p0, Lq82;->q:J

    invoke-static {v0}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object p1

    iput-object p1, p0, Lq82;->r:LOl1;

    invoke-static {v0}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object p1

    iput-object p1, p0, Lq82;->s:LOl1;

    const/4 p1, -0x1

    iput p1, p0, Lq82;->t:I

    new-instance p1, LB82;

    invoke-direct {p1, v0, v1, v2, v3}, LB82;-><init>(Ljava/lang/String;JI)V

    iput-object p1, p0, Lq82;->u:LB82;

    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {p1}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object p1

    iput-object p1, p0, Lq82;->x:LOl1;

    new-instance p1, LhL1;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    sget-object v0, Ltc2;->a:Ltc2;

    iput-object v0, p1, LhL1;->b:Ljava/lang/Object;

    iput-object p1, p0, Lq82;->y:LhL1;

    new-instance p1, Lo82;

    invoke-direct {p1, p0}, Lo82;-><init>(Lq82;)V

    iput-object p1, p0, Lq82;->z:Lo82;

    new-instance p1, LiV1;

    invoke-direct {p1, p0}, LiV1;-><init>(Lq82;)V

    iput-object p1, p0, Lq82;->A:LiV1;

    return-void
.end method

.method public static final a(Lq82;)Lkotlin/Pair;
    .locals 6

    invoke-virtual {p0}, Lq82;->m()Lwd;

    move-result-object v0

    if-eqz v0, :cond_1

    iget-object v0, v0, Lwd;->b:Ljava/lang/String;

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v1, p0, Lq82;->w:Lv92;

    if-eqz v1, :cond_1

    iget-wide v1, v1, Lv92;->a:J

    iget-object v3, p0, Lq82;->b:Lvd1;

    const/16 v4, 0x20

    shr-long v4, v1, v4

    long-to-int v4, v4

    invoke-interface {v3, v4}, Lvd1;->N(I)I

    move-result v3

    iget-object p0, p0, Lq82;->b:Lvd1;

    const-wide v4, 0xffffffffL

    and-long/2addr v1, v4

    long-to-int v1, v1

    invoke-interface {p0, v1}, Lvd1;->N(I)I

    move-result p0

    invoke-static {v3, p0}, Lbv2;->g(II)J

    move-result-wide v1

    new-instance p0, Lkotlin/Pair;

    new-instance v3, Lv92;

    invoke-direct {v3, v1, v2}, Lv92;-><init>(J)V

    invoke-direct {p0, v0, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object p0

    :cond_1
    :goto_0
    const/4 p0, 0x0

    return-object p0
.end method

.method public static final b(Lq82;Lv92;)V
    .locals 11

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    iget-wide v0, p1, Lv92;->a:J

    iget-object v3, p0, Lq82;->j:LNo1;

    if-nez v3, :cond_1

    goto :goto_0

    :cond_1
    invoke-virtual {p0}, Lq82;->m()Lwd;

    move-result-object v2

    if-eqz v2, :cond_3

    iget-object v4, v2, Lwd;->b:Ljava/lang/String;

    if-nez v4, :cond_2

    goto :goto_0

    :cond_2
    iget-object v9, p0, Lq82;->b:Lvd1;

    const/16 v2, 0x20

    shr-long v5, v0, v2

    long-to-int v2, v5

    invoke-interface {v9, v2}, Lvd1;->N(I)I

    move-result v2

    const-wide v5, 0xffffffffL

    and-long/2addr v0, v5

    long-to-int v0, v0

    invoke-interface {v9, v0}, Lvd1;->N(I)I

    move-result v0

    invoke-static {v2, v0}, Lbv2;->g(II)J

    move-result-wide v5

    invoke-virtual {v4}, Ljava/lang/String;->length()I

    move-result v0

    if-lez v0, :cond_3

    invoke-static {v5, v6}, Lv92;->c(J)Z

    move-result v0

    if-nez v0, :cond_3

    iget-object v0, p0, Lq82;->i:LSG;

    if-eqz v0, :cond_3

    new-instance v2, Lm82;

    const/4 v10, 0x0

    move-object v8, p0

    move-object v7, p1

    invoke-direct/range {v2 .. v10}, Lm82;-><init>(LNo1;Ljava/lang/String;JLv92;Lq82;Lvd1;LyF;)V

    const/4 p0, 0x3

    const/4 p1, 0x0

    invoke-static {v0, p1, p1, v2, p0}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    :cond_3
    :goto_0
    return-void
.end method

.method public static final c(Lq82;LB82;JZZLqP1;Z)J
    .locals 22

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move/from16 v2, p5

    iget-object v3, v0, Lq82;->d:LeN0;

    if-eqz v3, :cond_1d

    invoke-virtual {v3}, LeN0;->d()Lf92;

    move-result-object v3

    if-nez v3, :cond_0

    goto/16 :goto_13

    :cond_0
    iget-object v4, v0, Lq82;->b:Lvd1;

    iget-wide v5, v1, LB82;->b:J

    iget-object v1, v1, LB82;->a:Lwd;

    sget v7, Lv92;->c:I

    const/16 v7, 0x20

    shr-long v8, v5, v7

    long-to-int v8, v8

    invoke-interface {v4, v8}, Lvd1;->N(I)I

    move-result v4

    iget-object v8, v0, Lq82;->b:Lvd1;

    const-wide v9, 0xffffffffL

    and-long v11, v5, v9

    long-to-int v11, v11

    invoke-interface {v8, v11}, Lvd1;->N(I)I

    move-result v8

    invoke-static {v4, v8}, Lbv2;->g(II)J

    move-result-wide v11

    const/4 v4, 0x0

    move-wide/from16 v13, p2

    invoke-virtual {v3, v13, v14, v4}, Lf92;->b(JZ)I

    move-result v8

    if-nez v2, :cond_2

    if-eqz p4, :cond_1

    goto :goto_0

    :cond_1
    shr-long v13, v11, v7

    long-to-int v13, v13

    goto :goto_1

    :cond_2
    :goto_0
    move v13, v8

    :goto_1
    if-eqz v2, :cond_4

    if-eqz p4, :cond_3

    goto :goto_2

    :cond_3
    and-long v14, v11, v9

    long-to-int v14, v14

    goto :goto_3

    :cond_4
    :goto_2
    move v14, v8

    :goto_3
    iget-object v15, v0, Lq82;->v:LiV1;

    move/from16 p1, v7

    const/4 v7, -0x1

    if-nez p4, :cond_6

    if-eqz v15, :cond_6

    move-wide/from16 v16, v9

    iget v9, v0, Lq82;->t:I

    if-ne v9, v7, :cond_5

    goto :goto_4

    :cond_5
    move v7, v9

    goto :goto_4

    :cond_6
    move-wide/from16 v16, v9

    :goto_4
    iget-object v3, v3, Lf92;->a:Le92;

    new-instance v9, LiV1;

    if-eqz p4, :cond_7

    const/4 v10, 0x0

    move-object v12, v1

    move-wide/from16 v20, v5

    goto :goto_5

    :cond_7
    new-instance v10, LpP1;

    new-instance v4, LoP1;

    move-wide/from16 v18, v11

    shr-long v11, v18, p1

    long-to-int v11, v11

    invoke-static {v3, v11}, Lrh0;->A(Le92;I)LIH1;

    move-result-object v12

    move-wide/from16 v20, v5

    const-wide/16 v5, 0x1

    invoke-direct {v4, v12, v11, v5, v6}, LoP1;-><init>(LIH1;IJ)V

    new-instance v11, LoP1;

    and-long v5, v18, v16

    long-to-int v5, v5

    invoke-static {v3, v5}, Lrh0;->A(Le92;I)LIH1;

    move-result-object v6

    move-object v12, v1

    const-wide/16 v0, 0x1

    invoke-direct {v11, v6, v5, v0, v1}, LoP1;-><init>(LIH1;IJ)V

    invoke-static/range {v18 .. v19}, Lv92;->g(J)Z

    move-result v0

    invoke-direct {v10, v4, v11, v0}, LpP1;-><init>(LoP1;LoP1;Z)V

    :goto_5
    new-instance v0, LOw;

    invoke-direct {v0, v13, v14, v7, v3}, LOw;-><init>(IIILe92;)V

    const/16 v1, 0xa

    invoke-direct {v9, v2, v10, v0, v1}, LiV1;-><init>(ZLjava/lang/Object;Ljava/lang/Object;I)V

    if-eqz v10, :cond_9

    if-eqz v15, :cond_9

    iget-boolean v0, v15, LiV1;->b:Z

    if-ne v2, v0, :cond_9

    iget-object v0, v15, LiV1;->d:Ljava/lang/Object;

    check-cast v0, LOw;

    iget v1, v0, LOw;->b:I

    if-ne v13, v1, :cond_9

    iget v0, v0, LOw;->c:I

    if-eq v14, v0, :cond_8

    goto :goto_6

    :cond_8
    move-wide/from16 v5, v20

    goto/16 :goto_c

    :cond_9
    :goto_6
    move-object/from16 v0, p0

    iput-object v9, v0, Lq82;->v:LiV1;

    iput v8, v0, Lq82;->t:I

    move-object/from16 v1, p6

    iget v1, v1, LqP1;->a:I

    const/4 v2, 0x1

    packed-switch v1, :pswitch_data_0

    iget-object v1, v9, LiV1;->c:Ljava/lang/Object;

    check-cast v1, LpP1;

    if-nez v1, :cond_a

    sget-object v1, LY81;->i:LY81;

    invoke-static {v9, v1}, LC90;->f(LiV1;LVp;)LpP1;

    move-result-object v1

    goto/16 :goto_b

    :cond_a
    iget-object v3, v1, LpP1;->b:LoP1;

    iget-object v4, v1, LpP1;->a:LoP1;

    iget-object v5, v9, LiV1;->d:Ljava/lang/Object;

    check-cast v5, LOw;

    iget-boolean v6, v9, LiV1;->b:Z

    if-eqz v6, :cond_b

    invoke-static {v9, v5, v4}, LC90;->g(LiV1;LOw;LoP1;)LoP1;

    move-result-object v5

    move-object v6, v5

    move-object v5, v3

    move-object v3, v4

    move-object v4, v6

    goto :goto_7

    :cond_b
    invoke-static {v9, v5, v3}, LC90;->g(LiV1;LOw;LoP1;)LoP1;

    move-result-object v5

    move-object v6, v5

    :goto_7
    invoke-static {v6, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_c

    goto :goto_b

    :cond_c
    invoke-virtual {v9}, LiV1;->j()LyH;

    move-result-object v1

    sget-object v3, LyH;->a:LyH;

    if-eq v1, v3, :cond_e

    invoke-virtual {v9}, LiV1;->j()LyH;

    move-result-object v1

    sget-object v3, LyH;->c:LyH;

    if-ne v1, v3, :cond_d

    iget v1, v4, LoP1;->b:I

    iget v3, v5, LoP1;->b:I

    if-le v1, v3, :cond_d

    goto :goto_8

    :cond_d
    const/4 v1, 0x0

    goto :goto_9

    :cond_e
    :goto_8
    move v1, v2

    :goto_9
    new-instance v3, LpP1;

    invoke-direct {v3, v4, v5, v1}, LpP1;-><init>(LoP1;LoP1;Z)V

    invoke-static {v3, v9}, LC90;->x(LpP1;LiV1;)LpP1;

    move-result-object v1

    goto :goto_b

    :pswitch_0
    sget-object v1, LX81;->j:LX81;

    invoke-static {v9, v1}, LC90;->f(LiV1;LVp;)LpP1;

    move-result-object v1

    goto :goto_b

    :pswitch_1
    sget-object v1, LY81;->i:LY81;

    invoke-static {v9, v1}, LC90;->f(LiV1;LVp;)LpP1;

    move-result-object v1

    goto :goto_b

    :pswitch_2
    new-instance v1, LpP1;

    iget-object v3, v9, LiV1;->d:Ljava/lang/Object;

    check-cast v3, LOw;

    iget v4, v3, LOw;->b:I

    invoke-virtual {v3, v4}, LOw;->b(I)LoP1;

    move-result-object v4

    iget v5, v3, LOw;->c:I

    invoke-virtual {v3, v5}, LOw;->b(I)LoP1;

    move-result-object v3

    invoke-virtual {v9}, LiV1;->j()LyH;

    move-result-object v5

    sget-object v6, LyH;->a:LyH;

    if-ne v5, v6, :cond_f

    move v5, v2

    goto :goto_a

    :cond_f
    const/4 v5, 0x0

    :goto_a
    invoke-direct {v1, v4, v3, v5}, LpP1;-><init>(LoP1;LoP1;Z)V

    :goto_b
    iget-object v3, v0, Lq82;->b:Lvd1;

    iget-object v4, v1, LpP1;->a:LoP1;

    iget v4, v4, LoP1;->b:I

    invoke-interface {v3, v4}, Lvd1;->A(I)I

    move-result v3

    iget-object v4, v0, Lq82;->b:Lvd1;

    iget-object v1, v1, LpP1;->b:LoP1;

    iget v1, v1, LoP1;->b:I

    invoke-interface {v4, v1}, Lvd1;->A(I)I

    move-result v1

    invoke-static {v3, v1}, Lbv2;->g(II)J

    move-result-wide v3

    move-wide/from16 v5, v20

    invoke-static {v3, v4, v5, v6}, Lv92;->b(JJ)Z

    move-result v1

    if-eqz v1, :cond_10

    :goto_c
    return-wide v5

    :cond_10
    invoke-static {v3, v4}, Lv92;->g(J)Z

    move-result v1

    invoke-static {v5, v6}, Lv92;->g(J)Z

    move-result v7

    if-eq v1, v7, :cond_11

    and-long v7, v3, v16

    long-to-int v1, v7

    shr-long v7, v3, p1

    long-to-int v7, v7

    invoke-static {v1, v7}, Lbv2;->g(II)J

    move-result-wide v7

    invoke-static {v7, v8, v5, v6}, Lv92;->b(JJ)Z

    move-result v1

    if-eqz v1, :cond_11

    move v1, v2

    goto :goto_d

    :cond_11
    const/4 v1, 0x0

    :goto_d
    invoke-static {v3, v4}, Lv92;->c(J)Z

    move-result v7

    if-eqz v7, :cond_12

    invoke-static {v5, v6}, Lv92;->c(J)Z

    move-result v5

    if-eqz v5, :cond_12

    move v5, v2

    goto :goto_e

    :cond_12
    const/4 v5, 0x0

    :goto_e
    if-eqz p7, :cond_13

    iget-object v6, v12, Lwd;->b:Ljava/lang/String;

    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v6

    if-lez v6, :cond_13

    if-nez v1, :cond_13

    if-nez v5, :cond_13

    iget-object v1, v0, Lq82;->k:Luj0;

    if-eqz v1, :cond_13

    const/16 v5, 0x9

    invoke-interface {v1, v5}, Luj0;->a(I)V

    :cond_13
    invoke-static {v12, v3, v4}, Lq82;->e(Lwd;J)LB82;

    move-result-object v1

    iget-object v5, v0, Lq82;->c:Lkotlin/jvm/functions/Function1;

    invoke-interface {v5, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v1, Lv92;

    invoke-direct {v1, v3, v4}, Lv92;-><init>(J)V

    iput-object v1, v0, Lq82;->w:Lv92;

    if-nez p7, :cond_14

    invoke-static {v3, v4}, Lv92;->c(J)Z

    move-result v1

    xor-int/2addr v1, v2

    invoke-virtual {v0, v1}, Lq82;->t(Z)V

    :cond_14
    iget-object v1, v0, Lq82;->d:LeN0;

    if-eqz v1, :cond_15

    iget-object v1, v1, LeN0;->q:LOl1;

    invoke-static/range {p7 .. p7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v5

    invoke-virtual {v1, v5}, LOl1;->setValue(Ljava/lang/Object;)V

    :cond_15
    iget-object v1, v0, Lq82;->d:LeN0;

    if-eqz v1, :cond_17

    invoke-static {v3, v4}, Lv92;->c(J)Z

    move-result v5

    if-nez v5, :cond_16

    invoke-static {v0, v2}, La61;->k0(Lq82;Z)Z

    move-result v5

    if-eqz v5, :cond_16

    move v5, v2

    goto :goto_f

    :cond_16
    const/4 v5, 0x0

    :goto_f
    iget-object v1, v1, LeN0;->m:LOl1;

    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v5

    invoke-virtual {v1, v5}, LOl1;->setValue(Ljava/lang/Object;)V

    :cond_17
    iget-object v1, v0, Lq82;->d:LeN0;

    if-eqz v1, :cond_1a

    invoke-static {v3, v4}, Lv92;->c(J)Z

    move-result v5

    if-nez v5, :cond_18

    const/4 v5, 0x0

    invoke-static {v0, v5}, La61;->k0(Lq82;Z)Z

    move-result v6

    if-eqz v6, :cond_19

    move v6, v2

    goto :goto_10

    :cond_18
    const/4 v5, 0x0

    :cond_19
    move v6, v5

    :goto_10
    iget-object v1, v1, LeN0;->n:LOl1;

    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v6

    invoke-virtual {v1, v6}, LOl1;->setValue(Ljava/lang/Object;)V

    goto :goto_11

    :cond_1a
    const/4 v5, 0x0

    :goto_11
    iget-object v1, v0, Lq82;->d:LeN0;

    if-eqz v1, :cond_1c

    invoke-static {v3, v4}, Lv92;->c(J)Z

    move-result v6

    if-eqz v6, :cond_1b

    invoke-static {v0, v2}, La61;->k0(Lq82;Z)Z

    move-result v0

    if-eqz v0, :cond_1b

    goto :goto_12

    :cond_1b
    move v2, v5

    :goto_12
    iget-object v0, v1, LeN0;->o:LOl1;

    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    invoke-virtual {v0, v1}, LOl1;->setValue(Ljava/lang/Object;)V

    :cond_1c
    return-wide v3

    :cond_1d
    :goto_13
    sget-wide v0, Lv92;->b:J

    return-wide v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static e(Lwd;J)LB82;
    .locals 2

    new-instance v0, LB82;

    const/4 v1, 0x0

    invoke-direct {v0, p0, p1, p2, v1}, LB82;-><init>(Lwd;JLv92;)V

    return-object v0
.end method


# virtual methods
.method public final d(Z)LzZ1;
    .locals 4

    iget-object v0, p0, Lq82;->i:LSG;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    sget-object v2, LVG;->d:LVG;

    new-instance v3, Li82;

    invoke-direct {v3, p0, p1, v1}, Li82;-><init>(Lq82;ZLyF;)V

    const/4 p1, 0x1

    invoke-static {v0, v1, v2, v3, p1}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    move-result-object p1

    return-object p1

    :cond_0
    return-object v1
.end method

.method public final f()V
    .locals 5

    iget-object v0, p0, Lq82;->i:LSG;

    if-eqz v0, :cond_0

    sget-object v1, LVG;->d:LVG;

    new-instance v2, Lk82;

    const/4 v3, 0x0

    invoke-direct {v2, p0, v3}, Lk82;-><init>(Lq82;LyF;)V

    const/4 v4, 0x1

    invoke-static {v0, v3, v1, v2, v4}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    :cond_0
    return-void
.end method

.method public final g(Lsd1;)V
    .locals 6

    invoke-virtual {p0}, Lq82;->n()LB82;

    move-result-object v0

    iget-wide v0, v0, LB82;->b:J

    invoke-static {v0, v1}, Lv92;->c(J)Z

    move-result v0

    if-nez v0, :cond_2

    iget-object v0, p0, Lq82;->d:LeN0;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, LeN0;->d()Lf92;

    move-result-object v0

    goto :goto_0

    :cond_0
    move-object v0, v1

    :goto_0
    if-eqz p1, :cond_1

    if-eqz v0, :cond_1

    iget-object v2, p0, Lq82;->b:Lvd1;

    iget-wide v3, p1, Lsd1;->a:J

    const/4 v5, 0x1

    invoke-virtual {v0, v3, v4, v5}, Lf92;->b(JZ)I

    move-result v0

    invoke-interface {v2, v0}, Lvd1;->A(I)I

    move-result v0

    goto :goto_1

    :cond_1
    invoke-virtual {p0}, Lq82;->n()LB82;

    move-result-object v0

    iget-wide v2, v0, LB82;->b:J

    invoke-static {v2, v3}, Lv92;->e(J)I

    move-result v0

    :goto_1
    invoke-virtual {p0}, Lq82;->n()LB82;

    move-result-object v2

    invoke-static {v0, v0}, Lbv2;->g(II)J

    move-result-wide v3

    const/4 v0, 0x5

    invoke-static {v2, v1, v3, v4, v0}, LB82;->a(LB82;Lwd;JI)LB82;

    move-result-object v0

    iget-object v1, p0, Lq82;->c:Lkotlin/jvm/functions/Function1;

    invoke-interface {v1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    iget-wide v0, v0, LB82;->b:J

    new-instance v2, Lv92;

    invoke-direct {v2, v0, v1}, Lv92;-><init>(J)V

    iput-object v2, p0, Lq82;->w:Lv92;

    :cond_2
    if-eqz p1, :cond_3

    invoke-virtual {p0}, Lq82;->n()LB82;

    move-result-object p1

    iget-object p1, p1, LB82;->a:Lwd;

    iget-object p1, p1, Lwd;->b:Ljava/lang/String;

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p1

    if-lez p1, :cond_3

    sget-object p1, Loj0;->c:Loj0;

    goto :goto_2

    :cond_3
    sget-object p1, Loj0;->a:Loj0;

    :goto_2
    invoke-virtual {p0, p1}, Lq82;->q(Loj0;)V

    const/4 p1, 0x0

    invoke-virtual {p0, p1}, Lq82;->t(Z)V

    return-void
.end method

.method public final h(Z)V
    .locals 1

    iget-object v0, p0, Lq82;->d:LeN0;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, LeN0;->b()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lq82;->l:LZa0;

    if-eqz v0, :cond_0

    invoke-static {v0}, LZa0;->a(LZa0;)Z

    :cond_0
    invoke-virtual {p0}, Lq82;->n()LB82;

    move-result-object v0

    iput-object v0, p0, Lq82;->u:LB82;

    invoke-virtual {p0, p1}, Lq82;->t(Z)V

    sget-object p1, Loj0;->b:Loj0;

    invoke-virtual {p0, p1}, Lq82;->q(Loj0;)V

    return-void
.end method

.method public final i()Lsd1;
    .locals 1

    iget-object v0, p0, Lq82;->s:LOl1;

    invoke-virtual {v0}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lsd1;

    return-object v0
.end method

.method public final j()Z
    .locals 1

    iget-object v0, p0, Lq82;->m:LOl1;

    invoke-virtual {v0}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0
.end method

.method public final k()Z
    .locals 1

    iget-object v0, p0, Lq82;->n:LOl1;

    invoke-virtual {v0}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0
.end method

.method public final l(Z)J
    .locals 11

    iget-object v0, p0, Lq82;->d:LeN0;

    if-eqz v0, :cond_a

    invoke-virtual {v0}, LeN0;->d()Lf92;

    move-result-object v0

    if-eqz v0, :cond_a

    iget-object v0, v0, Lf92;->a:Le92;

    iget-object v1, v0, Le92;->b:LS21;

    invoke-virtual {p0}, Lq82;->m()Lwd;

    move-result-object v2

    if-nez v2, :cond_0

    goto/16 :goto_6

    :cond_0
    iget-object v3, v0, Le92;->a:LZ82;

    iget-object v3, v3, LZ82;->a:Lwd;

    iget-object v3, v3, Lwd;->b:Ljava/lang/String;

    iget-object v2, v2, Lwd;->b:Ljava/lang/String;

    invoke-static {v2, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_1

    goto/16 :goto_6

    :cond_1
    const-wide v2, 0xffffffffL

    const/16 v4, 0x20

    invoke-virtual {p0}, Lq82;->n()LB82;

    move-result-object v5

    if-eqz p1, :cond_2

    iget-wide v5, v5, LB82;->b:J

    sget v7, Lv92;->c:I

    shr-long/2addr v5, v4

    :goto_0
    long-to-int v5, v5

    goto :goto_1

    :cond_2
    iget-wide v5, v5, LB82;->b:J

    sget v7, Lv92;->c:I

    and-long/2addr v5, v2

    goto :goto_0

    :goto_1
    iget-object v6, p0, Lq82;->b:Lvd1;

    invoke-interface {v6, v5}, Lvd1;->N(I)I

    move-result v5

    invoke-virtual {p0}, Lq82;->n()LB82;

    move-result-object v6

    iget-wide v6, v6, LB82;->b:J

    invoke-static {v6, v7}, Lv92;->g(J)Z

    move-result v6

    iget-wide v7, v0, Le92;->c:J

    invoke-virtual {v1, v5}, LS21;->d(I)I

    move-result v9

    iget v10, v1, LS21;->f:I

    if-lt v9, v10, :cond_3

    goto/16 :goto_6

    :cond_3
    const/4 v10, 0x0

    if-eqz p1, :cond_4

    if-eqz v6, :cond_5

    :cond_4
    if-nez p1, :cond_6

    if-eqz v6, :cond_6

    :cond_5
    move p1, v5

    goto :goto_2

    :cond_6
    add-int/lit8 p1, v5, -0x1

    invoke-static {p1, v10}, Ljava/lang/Math;->max(II)I

    move-result p1

    :goto_2
    invoke-virtual {v0, p1}, Le92;->a(I)LIH1;

    move-result-object p1

    invoke-virtual {v0, v5}, Le92;->h(I)LIH1;

    move-result-object v0

    if-ne p1, v0, :cond_7

    const/4 p1, 0x1

    goto :goto_3

    :cond_7
    move p1, v10

    :goto_3
    iget-object v0, v1, LS21;->h:Ljava/util/ArrayList;

    invoke-virtual {v1, v5}, LS21;->l(I)V

    iget-object v6, v1, LS21;->a:LsN;

    iget-object v6, v6, LsN;->b:Ljava/lang/Object;

    check-cast v6, Lwd;

    iget-object v6, v6, Lwd;->b:Ljava/lang/String;

    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v6

    if-ne v5, v6, :cond_8

    invoke-static {v0}, LUv2;->H(Ljava/util/List;)I

    move-result v6

    goto :goto_4

    :cond_8
    invoke-static {v5, v0}, Lqh2;->L(ILjava/util/List;)I

    move-result v6

    :goto_4
    invoke-virtual {v0, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lml1;

    iget-object v6, v0, Lml1;->a:Lda;

    invoke-virtual {v0, v5}, Lml1;->d(I)I

    move-result v0

    iget-object v5, v6, Lda;->d:LY82;

    if-eqz p1, :cond_9

    invoke-virtual {v5, v0, v10}, LY82;->h(IZ)F

    move-result p1

    goto :goto_5

    :cond_9
    invoke-virtual {v5, v0, v10}, LY82;->i(IZ)F

    move-result p1

    :goto_5
    shr-long v5, v7, v4

    long-to-int v0, v5

    int-to-float v0, v0

    const/4 v5, 0x0

    invoke-static {p1, v5, v0}, Lfk0;->q(FFF)F

    move-result p1

    invoke-virtual {v1, v9}, LS21;->b(I)F

    move-result v0

    and-long v6, v7, v2

    long-to-int v1, v6

    int-to-float v1, v1

    invoke-static {v0, v5, v1}, Lfk0;->q(FFF)F

    move-result v0

    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p1

    int-to-long v5, p1

    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p1

    int-to-long v0, p1

    shl-long v4, v5, v4

    and-long/2addr v0, v2

    or-long/2addr v0, v4

    return-wide v0

    :cond_a
    :goto_6
    const-wide v0, 0x7fc000007fc00000L    # 2.247117487993712E307

    return-wide v0
.end method

.method public final m()Lwd;
    .locals 1

    iget-object v0, p0, Lq82;->d:LeN0;

    if-eqz v0, :cond_0

    iget-object v0, v0, LeN0;->a:Ly72;

    if-eqz v0, :cond_0

    iget-object v0, v0, Ly72;->a:Lwd;

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public final n()LB82;
    .locals 1

    iget-object v0, p0, Lq82;->e:LOl1;

    invoke-virtual {v0}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LB82;

    return-object v0
.end method

.method public final o()V
    .locals 3

    iget-object v0, p0, Lq82;->y:LhL1;

    iget-object v0, v0, LhL1;->a:Ljava/lang/Object;

    check-cast v0, Lu72;

    if-eqz v0, :cond_1

    iget-object v1, v0, Lu72;->g:LzZ1;

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    invoke-virtual {v1, v2}, LnB0;->c(Ljava/util/concurrent/CancellationException;)V

    iput-object v2, v0, Lu72;->g:LzZ1;

    :cond_1
    :goto_0
    return-void
.end method

.method public final p()V
    .locals 5

    iget-object v0, p0, Lq82;->i:LSG;

    if-eqz v0, :cond_0

    sget-object v1, LVG;->d:LVG;

    new-instance v2, Ln82;

    const/4 v3, 0x0

    invoke-direct {v2, p0, v3}, Ln82;-><init>(Lq82;LyF;)V

    const/4 v4, 0x1

    invoke-static {v0, v3, v1, v2, v4}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    :cond_0
    return-void
.end method

.method public final q(Loj0;)V
    .locals 2

    iget-object v0, p0, Lq82;->d:LeN0;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, LeN0;->a()Loj0;

    move-result-object v1

    if-ne v1, p1, :cond_0

    const/4 v0, 0x0

    :cond_0
    if-eqz v0, :cond_1

    iget-object v0, v0, LeN0;->k:LOl1;

    invoke-virtual {v0, p1}, LOl1;->setValue(Ljava/lang/Object;)V

    :cond_1
    return-void
.end method

.method public final r()V
    .locals 7

    invoke-static {}, LeM;->J()LOW1;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, LOW1;->e()Lkotlin/jvm/functions/Function1;

    move-result-object v2

    goto :goto_0

    :cond_0
    move-object v2, v1

    :goto_0
    invoke-static {v0}, LeM;->c0(LOW1;)LOW1;

    move-result-object v3

    :try_start_0
    invoke-virtual {p0}, Lq82;->k()Z

    move-result v4

    if-eqz v4, :cond_6

    iget-object v4, p0, Lq82;->d:LeN0;

    if-eqz v4, :cond_1

    iget-object v4, v4, LeN0;->q:LOl1;

    invoke-virtual {v4}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Boolean;

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez v4, :cond_1

    goto :goto_3

    :cond_1
    invoke-static {v0, v3, v2}, LeM;->m0(LOW1;LOW1;Lkotlin/jvm/functions/Function1;)V

    iget-object v0, p0, Lq82;->y:LhL1;

    iget-object v2, v0, LhL1;->b:Ljava/lang/Object;

    check-cast v2, Ltc2;

    sget-object v3, Ltc2;->a:Ltc2;

    if-eq v2, v3, :cond_2

    goto :goto_1

    :cond_2
    const-string v2, "ToolbarRequester is not initialized."

    invoke-static {v2}, Lvw0;->c(Ljava/lang/String;)V

    :goto_1
    iget-object v0, v0, LhL1;->a:Ljava/lang/Object;

    check-cast v0, Lu72;

    if-eqz v0, :cond_5

    invoke-virtual {v0}, Lg11;->isAttached()Z

    move-result v2

    if-eqz v2, :cond_5

    iget-object v2, v0, Lu72;->g:LzZ1;

    const/4 v3, 0x1

    if-eqz v2, :cond_3

    invoke-virtual {v2}, LnB0;->isActive()Z

    move-result v2

    if-ne v2, v3, :cond_3

    goto :goto_2

    :cond_3
    sget-object v2, Lo72;->b:LYC;

    invoke-static {v0, v2}, Lbz0;->B(LNC;Ldv1;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ln72;

    if-nez v2, :cond_4

    goto :goto_2

    :cond_4
    invoke-virtual {v0}, Lg11;->getCoroutineScope()LSG;

    move-result-object v4

    sget-object v5, LVG;->d:LVG;

    new-instance v6, Lt72;

    invoke-direct {v6, v0, v2, v1}, Lt72;-><init>(Lu72;Ln72;LyF;)V

    invoke-static {v4, v1, v5, v6, v3}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    move-result-object v1

    iput-object v1, v0, Lu72;->g:LzZ1;

    :cond_5
    :goto_2
    return-void

    :catchall_0
    move-exception v1

    goto :goto_4

    :cond_6
    :goto_3
    invoke-static {v0, v3, v2}, LeM;->m0(LOW1;LOW1;Lkotlin/jvm/functions/Function1;)V

    return-void

    :goto_4
    invoke-static {v0, v3, v2}, LeM;->m0(LOW1;LOW1;Lkotlin/jvm/functions/Function1;)V

    throw v1
.end method

.method public final s(LAF;)Ljava/lang/Object;
    .locals 4

    instance-of v0, p1, Lp82;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Lp82;

    iget v1, v0, Lp82;->i:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lp82;->i:I

    goto :goto_0

    :cond_0
    new-instance v0, Lp82;

    invoke-direct {v0, p0, p1}, Lp82;-><init>(Lq82;LAF;)V

    :goto_0
    iget-object p1, v0, Lp82;->g:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lp82;->i:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object v0, v0, Lp82;->f:Lq82;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_2

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lq82;->h:Lay;

    if-eqz p1, :cond_5

    iput-object p0, v0, Lp82;->f:Lq82;

    iput v3, v0, Lp82;->i:I

    check-cast p1, Lg8;

    iget-object p1, p1, Lg8;->a:Lh8;

    iget-object p1, p1, Lh8;->a:Landroid/content/ClipboardManager;

    invoke-virtual {p1}, Landroid/content/ClipboardManager;->getPrimaryClipDescription()Landroid/content/ClipDescription;

    move-result-object p1

    const/4 v0, 0x0

    if-eqz p1, :cond_3

    const-string v2, "text/*"

    invoke-virtual {p1, v2}, Landroid/content/ClipDescription;->hasMimeType(Ljava/lang/String;)Z

    move-result p1

    if-ne p1, v3, :cond_3

    goto :goto_1

    :cond_3
    move v3, v0

    :goto_1
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    if-ne p1, v1, :cond_4

    return-object v1

    :cond_4
    move-object v0, p0

    :goto_2
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v0, v0, Lq82;->x:LOl1;

    invoke-virtual {v0, p1}, LOl1;->setValue(Ljava/lang/Object;)V

    :cond_5
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final t(Z)V
    .locals 2

    iget-object v0, p0, Lq82;->d:LeN0;

    if-eqz v0, :cond_0

    iget-object v0, v0, LeN0;->l:LOl1;

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    invoke-virtual {v0, v1}, LOl1;->setValue(Ljava/lang/Object;)V

    :cond_0
    if-eqz p1, :cond_1

    invoke-virtual {p0}, Lq82;->r()V

    return-void

    :cond_1
    invoke-virtual {p0}, Lq82;->o()V

    return-void
.end method
