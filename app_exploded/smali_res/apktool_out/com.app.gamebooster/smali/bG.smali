.class public final synthetic LbG;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lq82;


# direct methods
.method public synthetic constructor <init>(Lq82;I)V
    .locals 0

    iput p2, p0, LbG;->a:I

    iput-object p1, p0, LbG;->b:Lq82;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 20

    move-object/from16 v0, p0

    iget v1, v0, LbG;->a:I

    iget-object v2, v0, LbG;->b:Lq82;

    packed-switch v1, :pswitch_data_0

    move-object/from16 v1, p1

    check-cast v1, LYI0;

    iget-object v3, v2, Lq82;->d:LeN0;

    sget-object v4, LiE1;->e:LiE1;

    if-eqz v3, :cond_7

    iget-boolean v6, v3, LeN0;->p:Z

    if-nez v6, :cond_0

    goto :goto_0

    :cond_0
    const/4 v3, 0x0

    :goto_0
    if-eqz v3, :cond_7

    iget-object v6, v2, Lq82;->b:Lvd1;

    invoke-virtual {v2}, Lq82;->n()LB82;

    move-result-object v7

    iget-wide v7, v7, LB82;->b:J

    sget v9, Lv92;->c:I

    const/16 v9, 0x20

    shr-long/2addr v7, v9

    long-to-int v7, v7

    invoke-interface {v6, v7}, Lvd1;->N(I)I

    move-result v6

    iget-object v7, v2, Lq82;->b:Lvd1;

    invoke-virtual {v2}, Lq82;->n()LB82;

    move-result-object v8

    iget-wide v10, v8, LB82;->b:J

    const-wide v12, 0xffffffffL

    and-long/2addr v10, v12

    long-to-int v8, v10

    invoke-interface {v7, v8}, Lvd1;->N(I)I

    move-result v7

    iget-object v8, v2, Lq82;->d:LeN0;

    const-wide/16 v10, 0x0

    if-eqz v8, :cond_1

    invoke-virtual {v8}, LeN0;->c()LYI0;

    move-result-object v8

    if-eqz v8, :cond_1

    const/4 v14, 0x1

    invoke-virtual {v2, v14}, Lq82;->l(Z)J

    move-result-wide v14

    invoke-interface {v8, v14, v15}, LYI0;->W(J)J

    move-result-wide v14

    goto :goto_1

    :cond_1
    move-wide v14, v10

    :goto_1
    iget-object v8, v2, Lq82;->d:LeN0;

    if-eqz v8, :cond_2

    invoke-virtual {v8}, LeN0;->c()LYI0;

    move-result-object v8

    if-eqz v8, :cond_2

    const/4 v10, 0x0

    invoke-virtual {v2, v10}, Lq82;->l(Z)J

    move-result-wide v10

    invoke-interface {v8, v10, v11}, LYI0;->W(J)J

    move-result-wide v10

    :cond_2
    iget-object v8, v2, Lq82;->d:LeN0;

    const/16 v16, 0x0

    if-eqz v8, :cond_4

    invoke-virtual {v8}, LeN0;->c()LYI0;

    move-result-object v8

    if-eqz v8, :cond_4

    invoke-virtual {v3}, LeN0;->d()Lf92;

    move-result-object v5

    if-eqz v5, :cond_3

    iget-object v5, v5, Lf92;->a:Le92;

    invoke-virtual {v5, v6}, Le92;->c(I)LiE1;

    move-result-object v5

    iget v5, v5, LiE1;->b:F

    goto :goto_2

    :cond_3
    move/from16 v5, v16

    :goto_2
    invoke-static/range {v16 .. v16}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v6

    move/from16 v17, v9

    move-wide/from16 v18, v10

    int-to-long v9, v6

    invoke-static {v5}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v5

    int-to-long v5, v5

    shl-long v9, v9, v17

    and-long/2addr v5, v12

    or-long/2addr v5, v9

    invoke-interface {v8, v5, v6}, LYI0;->W(J)J

    move-result-wide v5

    and-long/2addr v5, v12

    long-to-int v5, v5

    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v5

    goto :goto_3

    :cond_4
    move/from16 v17, v9

    move-wide/from16 v18, v10

    move/from16 v5, v16

    :goto_3
    iget-object v6, v2, Lq82;->d:LeN0;

    if-eqz v6, :cond_6

    invoke-virtual {v6}, LeN0;->c()LYI0;

    move-result-object v6

    if-eqz v6, :cond_6

    invoke-virtual {v3}, LeN0;->d()Lf92;

    move-result-object v8

    if-eqz v8, :cond_5

    iget-object v8, v8, Lf92;->a:Le92;

    invoke-virtual {v8, v7}, Le92;->c(I)LiE1;

    move-result-object v7

    iget v7, v7, LiE1;->b:F

    goto :goto_4

    :cond_5
    move/from16 v7, v16

    :goto_4
    invoke-static/range {v16 .. v16}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v8

    int-to-long v8, v8

    invoke-static {v7}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v7

    int-to-long v10, v7

    shl-long v7, v8, v17

    and-long v9, v10, v12

    or-long/2addr v7, v9

    invoke-interface {v6, v7, v8}, LYI0;->W(J)J

    move-result-wide v6

    and-long/2addr v6, v12

    long-to-int v6, v6

    invoke-static {v6}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v16

    :cond_6
    move/from16 v6, v16

    shr-long v7, v14, v17

    long-to-int v7, v7

    invoke-static {v7}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v8

    shr-long v9, v18, v17

    long-to-int v9, v9

    invoke-static {v9}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v10

    invoke-static {v8, v10}, Ljava/lang/Math;->min(FF)F

    move-result v8

    invoke-static {v7}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v7

    invoke-static {v9}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v9

    invoke-static {v7, v9}, Ljava/lang/Math;->max(FF)F

    move-result v7

    invoke-static {v5, v6}, Ljava/lang/Math;->min(FF)F

    move-result v5

    and-long v9, v14, v12

    long-to-int v6, v9

    invoke-static {v6}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v6

    and-long v9, v18, v12

    long-to-int v9, v9

    invoke-static {v9}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v9

    invoke-static {v6, v9}, Ljava/lang/Math;->max(FF)F

    move-result v6

    const/16 v9, 0x19

    int-to-float v9, v9

    iget-object v3, v3, LeN0;->a:Ly72;

    iget-object v3, v3, Ly72;->g:LcR;

    invoke-interface {v3}, LcR;->getDensity()F

    move-result v3

    mul-float/2addr v3, v9

    add-float/2addr v3, v6

    new-instance v6, LiE1;

    invoke-direct {v6, v8, v5, v7, v3}, LiE1;-><init>(FFFF)V

    goto :goto_5

    :cond_7
    move-object v6, v4

    :goto_5
    iget-object v2, v2, Lq82;->d:LeN0;

    if-eqz v2, :cond_a

    invoke-virtual {v2}, LeN0;->c()LYI0;

    move-result-object v2

    if-nez v2, :cond_8

    goto :goto_6

    :cond_8
    invoke-interface {v2}, LYI0;->k()Z

    move-result v3

    if-eqz v3, :cond_b

    invoke-interface {v1}, LYI0;->k()Z

    move-result v3

    if-nez v3, :cond_9

    goto :goto_7

    :cond_9
    invoke-virtual {v6}, LiE1;->d()J

    move-result-wide v3

    invoke-static {v2}, Lth0;->v(LYI0;)LYI0;

    move-result-object v2

    invoke-interface {v1, v2, v3, v4}, LYI0;->x(LYI0;J)J

    move-result-wide v1

    invoke-virtual {v6}, LiE1;->c()J

    move-result-wide v3

    invoke-static {v1, v2, v3, v4}, LUv2;->g(JJ)LiE1;

    move-result-object v4

    goto :goto_7

    :cond_a
    :goto_6
    const/4 v4, 0x0

    :cond_b
    :goto_7
    return-object v4

    :pswitch_0
    move-object/from16 v1, p1

    check-cast v1, Lsd1;

    invoke-virtual {v2}, Lq82;->r()V

    sget-object v1, LTi2;->a:LTi2;

    return-object v1

    :pswitch_1
    move-object/from16 v1, p1

    check-cast v1, LPU;

    new-instance v1, LL8;

    const/4 v3, 0x5

    invoke-direct {v1, v2, v3}, LL8;-><init>(Ljava/lang/Object;I)V

    return-object v1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
