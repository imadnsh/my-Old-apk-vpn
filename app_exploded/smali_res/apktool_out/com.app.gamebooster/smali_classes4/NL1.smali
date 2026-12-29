.class public final synthetic LNL1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    iput p1, p0, LNL1;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 40

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    iget v2, v0, LNL1;->a:I

    const/4 v4, 0x7

    const/4 v5, 0x6

    const/4 v6, 0x4

    const/4 v7, 0x3

    const-string v8, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>"

    const-string v9, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>"

    const/4 v11, -0x1

    const-string v12, "null cannot be cast to non-null type kotlin.Int"

    const/4 v13, 0x2

    sget-object v14, LTi2;->a:LTi2;

    const/16 v16, 0x20

    const-string v10, "it"

    const-wide v17, 0xffffffffL

    const/4 v15, 0x1

    const/4 v3, 0x0

    const/16 v19, 0x0

    packed-switch v2, :pswitch_data_0

    check-cast v1, LW72;

    invoke-virtual {v1}, LW72;->e()Ljava/lang/Integer;

    move-result-object v2

    if-eqz v2, :cond_0

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    new-instance v4, LUQ;

    iget-wide v5, v1, LW72;->f:J

    sget v1, Lv92;->c:I

    and-long v5, v5, v17

    long-to-int v1, v5

    sub-int/2addr v1, v2

    invoke-direct {v4, v1, v3}, LUQ;-><init>(II)V

    move-object/from16 v19, v4

    :cond_0
    return-object v19

    :pswitch_0
    check-cast v1, LW72;

    iget-object v2, v1, LW72;->g:Lwd;

    iget-object v2, v2, Lwd;->b:Ljava/lang/String;

    iget-wide v4, v1, LW72;->f:J

    sget v6, Lv92;->c:I

    and-long v4, v4, v17

    long-to-int v4, v4

    invoke-static {v4, v2}, Lqh2;->J(ILjava/lang/String;)I

    move-result v2

    if-eq v2, v11, :cond_1

    new-instance v4, LUQ;

    iget-wide v5, v1, LW72;->f:J

    and-long v5, v5, v17

    long-to-int v1, v5

    sub-int/2addr v2, v1

    invoke-direct {v4, v3, v2}, LUQ;-><init>(II)V

    move-object/from16 v19, v4

    :cond_1
    return-object v19

    :pswitch_1
    check-cast v1, LW72;

    iget-object v2, v1, LW72;->g:Lwd;

    iget-object v2, v2, Lwd;->b:Ljava/lang/String;

    iget-wide v4, v1, LW72;->f:J

    sget v6, Lv92;->c:I

    and-long v4, v4, v17

    long-to-int v4, v4

    if-gtz v4, :cond_2

    :goto_0
    move v2, v11

    goto :goto_1

    :cond_2
    invoke-static {}, Lqh2;->Q()LOZ;

    move-result-object v5

    if-nez v5, :cond_4

    if-gtz v4, :cond_3

    goto :goto_0

    :cond_3
    invoke-static {v2, v4, v11}, Ljava/lang/Character;->offsetByCodePoints(Ljava/lang/CharSequence;II)I

    move-result v2

    goto :goto_1

    :cond_4
    add-int/lit8 v6, v4, -0x1

    invoke-virtual {v5, v6, v2}, LOZ;->b(ILjava/lang/CharSequence;)I

    move-result v5

    if-gez v5, :cond_6

    if-gtz v4, :cond_5

    goto :goto_0

    :cond_5
    invoke-static {v2, v4, v11}, Ljava/lang/Character;->offsetByCodePoints(Ljava/lang/CharSequence;II)I

    move-result v2

    goto :goto_1

    :cond_6
    move v2, v5

    :goto_1
    if-ne v2, v11, :cond_7

    goto :goto_2

    :cond_7
    new-instance v4, LUQ;

    iget-wide v5, v1, LW72;->f:J

    and-long v5, v5, v17

    long-to-int v1, v5

    sub-int/2addr v1, v2

    invoke-direct {v4, v1, v3}, LUQ;-><init>(II)V

    move-object/from16 v19, v4

    :goto_2
    return-object v19

    :pswitch_2
    check-cast v1, Ljava/lang/Float;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-object v14

    :pswitch_3
    check-cast v1, Lhd;

    return-object v14

    :pswitch_4
    check-cast v1, Ljava/lang/String;

    invoke-static {v1, v10}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v1}, Lx12;->K0(Ljava/lang/CharSequence;)Z

    move-result v2

    const-string v3, "  "

    if-eqz v2, :cond_8

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v2

    if-ge v2, v13, :cond_9

    move-object v1, v3

    goto :goto_3

    :cond_8
    invoke-virtual {v3, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    :cond_9
    :goto_3
    return-object v1

    :pswitch_5
    check-cast v1, LTW1;

    sget-object v1, LVW1;->a:LNL1;

    return-object v14

    :pswitch_6
    check-cast v1, Ljava/lang/Number;

    const/4 v1, 0x0

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    return-object v1

    :pswitch_7
    check-cast v1, Lcom/unity3d/services/core/di/ServicesRegistry;

    invoke-static {v1}, Lcom/unity3d/services/core/di/ServiceProvider;->Z1(Lcom/unity3d/services/core/di/ServicesRegistry;)LTi2;

    move-result-object v1

    return-object v1

    :pswitch_8
    check-cast v1, LXD0;

    invoke-static {v1, v10}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v1}, LpY0;->G(LXD0;)LyF0;

    move-result-object v2

    if-nez v2, :cond_b

    invoke-static {v1}, Lbz0;->J(LXD0;)Z

    move-result v2

    if-eqz v2, :cond_a

    new-instance v2, Lhq1;

    invoke-direct {v2, v1}, Lhq1;-><init>(LXD0;)V

    goto :goto_4

    :cond_a
    move-object/from16 v2, v19

    :cond_b
    :goto_4
    if-eqz v2, :cond_c

    invoke-static {v2}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v19

    :cond_c
    return-object v19

    :pswitch_9
    check-cast v1, LXD0;

    invoke-static {v1, v10}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v1}, LpY0;->G(LXD0;)LyF0;

    move-result-object v2

    if-nez v2, :cond_d

    invoke-static {v1}, Lbz0;->J(LXD0;)Z

    move-result v2

    if-eqz v2, :cond_e

    new-instance v2, Lhq1;

    invoke-direct {v2, v1}, Lhq1;-><init>(LXD0;)V

    :cond_d
    move-object/from16 v19, v2

    :cond_e
    return-object v19

    :pswitch_a
    if-nez v1, :cond_f

    goto :goto_5

    :cond_f
    move v15, v3

    :goto_5
    invoke-static {v15}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    return-object v1

    :pswitch_b
    check-cast v1, LpQ1;

    invoke-static {v1, v10}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v1}, LpQ1;->iterator()Ljava/util/Iterator;

    move-result-object v1

    return-object v1

    :pswitch_c
    check-cast v1, Lmd;

    iget v2, v1, Lmd;->a:F

    iget v1, v1, Lmd;->b:F

    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v2

    int-to-long v2, v2

    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v1

    int-to-long v4, v1

    shl-long v1, v2, v16

    and-long v3, v4, v17

    or-long/2addr v1, v3

    new-instance v3, Lsd1;

    invoke-direct {v3, v1, v2}, Lsd1;-><init>(J)V

    return-object v3

    :pswitch_d
    check-cast v1, Lsd1;

    iget-wide v2, v1, Lsd1;->a:J

    const-wide v4, 0x7fffffff7fffffffL

    and-long/2addr v4, v2

    const-wide v6, 0x7fc000007fc00000L    # 2.247117487993712E307

    cmp-long v4, v4, v6

    if-eqz v4, :cond_10

    new-instance v4, Lmd;

    shr-long v2, v2, v16

    long-to-int v2, v2

    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v2

    iget-wide v5, v1, Lsd1;->a:J

    and-long v5, v5, v17

    long-to-int v1, v5

    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v1

    invoke-direct {v4, v2, v1}, Lmd;-><init>(FF)V

    goto :goto_6

    :cond_10
    sget-object v4, LGP1;->a:Lmd;

    :goto_6
    return-object v4

    :pswitch_e
    check-cast v1, LYP1;

    sget-object v2, LWP1;->a:[LqF0;

    sget-object v2, LUP1;->e:LXP1;

    invoke-interface {v1, v2, v14}, LYP1;->a(LXP1;Ljava/lang/Object;)V

    return-object v14

    :pswitch_f
    check-cast v1, Ldq1;

    if-nez v1, :cond_11

    goto :goto_7

    :cond_11
    iget v1, v1, Ldq1;->a:I

    if-ne v1, v13, :cond_12

    move v3, v15

    :cond_12
    :goto_7
    xor-int/lit8 v1, v3, 0x1

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    return-object v1

    :pswitch_10
    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    new-instance v2, LHN1;

    invoke-direct {v2, v1}, LHN1;-><init>(I)V

    return-object v2

    :pswitch_11
    check-cast v1, LSM1;

    invoke-static {v1, v10}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v1}, LSM1;->getScreen()LDM1;

    move-result-object v1

    invoke-virtual {v1}, LDM1;->getActivityState()LyM1;

    move-result-object v1

    sget-object v2, LyM1;->a:LyM1;

    if-ne v1, v2, :cond_13

    goto :goto_8

    :cond_13
    move v15, v3

    :goto_8
    invoke-static {v15}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    return-object v1

    :pswitch_12
    check-cast v1, LSM1;

    invoke-static {v1, v10}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, LbN1;

    return-object v1

    :pswitch_13
    check-cast v1, LSM1;

    invoke-static {v1, v10}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v1}, LSM1;->a()Z

    move-result v1

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    return-object v1

    :pswitch_14
    invoke-static {v1, v12}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    new-instance v2, Lm92;

    invoke-direct {v2, v1}, Lm92;-><init>(I)V

    return-object v2

    :pswitch_15
    invoke-static {v1, v9}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Ljava/util/List;

    new-instance v2, Ln92;

    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    sget-object v4, Lth0;->h:LPH1;

    sget-object v5, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v3, v5}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_15

    :cond_14
    move-object/from16 v3, v19

    goto :goto_9

    :cond_15
    if-eqz v3, :cond_14

    iget-object v4, v4, LPH1;->b:Ljava/lang/Object;

    check-cast v4, Lkotlin/jvm/functions/Function1;

    invoke-interface {v4, v3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lm92;

    :goto_9
    invoke-static {v3}, Lbz0;->n(Ljava/lang/Object;)V

    iget v3, v3, Lm92;->a:I

    invoke-interface {v1, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    if-eqz v1, :cond_16

    move-object/from16 v19, v1

    check-cast v19, Ljava/lang/Boolean;

    :cond_16
    invoke-static/range {v19 .. v19}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual/range {v19 .. v19}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    invoke-direct {v2, v3, v1}, Ln92;-><init>(IZ)V

    return-object v2

    :pswitch_16
    invoke-static {v1, v12}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    new-instance v2, LmO0;

    invoke-direct {v2, v1}, LmO0;-><init>(I)V

    return-object v2

    :pswitch_17
    invoke-static {v1, v12}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    new-instance v2, Lc00;

    invoke-direct {v2, v1}, Lc00;-><init>(I)V

    return-object v2

    :pswitch_18
    invoke-static {v1, v9}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Ljava/util/List;

    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    if-eqz v2, :cond_17

    check-cast v2, Ljava/lang/Boolean;

    goto :goto_a

    :cond_17
    move-object/from16 v2, v19

    :goto_a
    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    invoke-interface {v1, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    sget-object v3, Lth0;->e:LPH1;

    sget-object v4, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v1, v4}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_19

    :cond_18
    :goto_b
    move-object/from16 v1, v19

    goto :goto_c

    :cond_19
    if-eqz v1, :cond_18

    iget-object v3, v3, LPH1;->b:Ljava/lang/Object;

    check-cast v3, Lkotlin/jvm/functions/Function1;

    invoke-interface {v3, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    move-object/from16 v19, v1

    check-cast v19, Lc00;

    goto :goto_b

    :goto_c
    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    iget v1, v1, Lc00;->a:I

    new-instance v3, LBo1;

    invoke-direct {v3, v1, v2}, LBo1;-><init>(IZ)V

    return-object v3

    :pswitch_19
    invoke-static {v1, v8}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Ljava/util/List;

    new-instance v20, LPX1;

    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    sget v3, Lzz;->h:I

    sget-object v3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v2, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    if-eqz v2, :cond_1b

    invoke-virtual {v2, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_1a

    sget-wide v8, Lzz;->g:J

    new-instance v2, Lzz;

    invoke-direct {v2, v8, v9}, Lzz;-><init>(J)V

    goto :goto_d

    :cond_1a
    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    invoke-static {v2}, LyB2;->e(I)J

    move-result-wide v8

    new-instance v2, Lzz;

    invoke-direct {v2, v8, v9}, Lzz;-><init>(J)V

    goto :goto_d

    :cond_1b
    move-object/from16 v2, v19

    :goto_d
    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    iget-wide v8, v2, Lzz;->a:J

    invoke-interface {v1, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    sget-object v10, LM92;->b:[LN92;

    sget-object v10, LPL1;->x:LOL1;

    iget-object v10, v10, LOL1;->b:Lkotlin/jvm/functions/Function1;

    invoke-static {v2, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    if-eqz v2, :cond_1c

    invoke-interface {v10, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LM92;

    goto :goto_e

    :cond_1c
    move-object/from16 v2, v19

    :goto_e
    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    iget-wide v11, v2, LM92;->a:J

    invoke-interface {v1, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    sget-object v13, Loc0;->b:Loc0;

    sget-object v13, LPL1;->n:LPH1;

    invoke-static {v2, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v14

    if-eqz v14, :cond_1e

    :cond_1d
    move-object/from16 v25, v19

    goto :goto_f

    :cond_1e
    if-eqz v2, :cond_1d

    iget-object v13, v13, LPH1;->b:Ljava/lang/Object;

    check-cast v13, Lkotlin/jvm/functions/Function1;

    invoke-interface {v13, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Loc0;

    move-object/from16 v25, v2

    :goto_f
    invoke-interface {v1, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    sget-object v7, LPL1;->v:LPH1;

    invoke-static {v2, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_20

    :cond_1f
    move-object/from16 v26, v19

    goto :goto_10

    :cond_20
    if-eqz v2, :cond_1f

    iget-object v7, v7, LPH1;->b:Ljava/lang/Object;

    check-cast v7, Lkotlin/jvm/functions/Function1;

    invoke-interface {v7, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lhc0;

    move-object/from16 v26, v2

    :goto_10
    invoke-interface {v1, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    sget-object v6, LPL1;->w:LPH1;

    invoke-static {v2, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_22

    :cond_21
    move-object/from16 v27, v19

    goto :goto_11

    :cond_22
    if-eqz v2, :cond_21

    iget-object v6, v6, LPH1;->b:Ljava/lang/Object;

    check-cast v6, Lkotlin/jvm/functions/Function1;

    invoke-interface {v6, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lic0;

    move-object/from16 v27, v2

    :goto_11
    invoke-interface {v1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    if-eqz v2, :cond_23

    check-cast v2, Ljava/lang/String;

    move-object/from16 v29, v2

    goto :goto_12

    :cond_23
    move-object/from16 v29, v19

    :goto_12
    invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    invoke-static {v2, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    if-eqz v2, :cond_24

    invoke-interface {v10, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LM92;

    goto :goto_13

    :cond_24
    move-object/from16 v2, v19

    :goto_13
    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    iget-wide v4, v2, LM92;->a:J

    const/16 v2, 0x8

    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    sget-object v6, LPL1;->o:LPH1;

    invoke-static {v2, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_26

    :cond_25
    move-object/from16 v32, v19

    goto :goto_14

    :cond_26
    if-eqz v2, :cond_25

    iget-object v6, v6, LPH1;->b:Ljava/lang/Object;

    check-cast v6, Lkotlin/jvm/functions/Function1;

    invoke-interface {v6, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LUm;

    move-object/from16 v32, v2

    :goto_14
    const/16 v2, 0x9

    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    sget-object v6, LPL1;->l:LPH1;

    invoke-static {v2, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_28

    :cond_27
    move-object/from16 v33, v19

    goto :goto_15

    :cond_28
    if-eqz v2, :cond_27

    iget-object v6, v6, LPH1;->b:Ljava/lang/Object;

    check-cast v6, Lkotlin/jvm/functions/Function1;

    invoke-interface {v6, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LE82;

    move-object/from16 v33, v2

    :goto_15
    const/16 v2, 0xa

    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    sget-object v6, LJQ0;->c:LJQ0;

    sget-object v6, LPL1;->A:LPH1;

    invoke-static {v2, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_2a

    :cond_29
    move-object/from16 v34, v19

    goto :goto_16

    :cond_2a
    if-eqz v2, :cond_29

    iget-object v6, v6, LPH1;->b:Ljava/lang/Object;

    check-cast v6, Lkotlin/jvm/functions/Function1;

    invoke-interface {v6, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LJQ0;

    move-object/from16 v34, v2

    :goto_16
    const/16 v2, 0xb

    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    invoke-static {v2, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    if-eqz v2, :cond_2c

    invoke-virtual {v2, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_2b

    sget-wide v6, Lzz;->g:J

    new-instance v2, Lzz;

    invoke-direct {v2, v6, v7}, Lzz;-><init>(J)V

    goto :goto_17

    :cond_2b
    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    invoke-static {v2}, LyB2;->e(I)J

    move-result-wide v6

    new-instance v2, Lzz;

    invoke-direct {v2, v6, v7}, Lzz;-><init>(J)V

    goto :goto_17

    :cond_2c
    move-object/from16 v2, v19

    :goto_17
    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    iget-wide v6, v2, Lzz;->a:J

    const/16 v2, 0xc

    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    sget-object v10, LPL1;->k:LPH1;

    invoke-static {v2, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_2e

    :cond_2d
    move-object/from16 v37, v19

    goto :goto_18

    :cond_2e
    if-eqz v2, :cond_2d

    iget-object v10, v10, LPH1;->b:Ljava/lang/Object;

    check-cast v10, Lkotlin/jvm/functions/Function1;

    invoke-interface {v10, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lv72;

    move-object/from16 v37, v2

    :goto_18
    const/16 v2, 0xd

    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    sget-object v2, LsS1;->d:LsS1;

    sget-object v2, LPL1;->q:LPH1;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_30

    :cond_2f
    :goto_19
    move-object/from16 v38, v19

    goto :goto_1a

    :cond_30
    if-eqz v1, :cond_2f

    iget-object v2, v2, LPH1;->b:Ljava/lang/Object;

    check-cast v2, Lkotlin/jvm/functions/Function1;

    invoke-interface {v2, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    move-object/from16 v19, v1

    check-cast v19, LsS1;

    goto :goto_19

    :goto_1a
    const v39, 0xc020

    const/16 v28, 0x0

    move-wide/from16 v30, v4

    move-wide/from16 v35, v6

    move-wide/from16 v21, v8

    move-wide/from16 v23, v11

    invoke-direct/range {v20 .. v39}, LPX1;-><init>(JJLoc0;Lhc0;Lic0;LIb0;Ljava/lang/String;JLUm;LE82;LJQ0;JLv72;LsS1;I)V

    return-object v20

    :pswitch_1a
    invoke-static {v1, v8}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Ljava/util/List;

    new-instance v20, Lql1;

    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    sget-object v3, LPL1;->s:LOL1;

    sget-object v8, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v2, v8}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    if-eqz v2, :cond_31

    iget-object v3, v3, LOL1;->b:Lkotlin/jvm/functions/Function1;

    invoke-interface {v3, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LJ62;

    goto :goto_1b

    :cond_31
    move-object/from16 v2, v19

    :goto_1b
    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    iget v2, v2, LJ62;->a:I

    invoke-interface {v1, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    sget-object v9, LPL1;->t:LOL1;

    invoke-static {v3, v8}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    if-eqz v3, :cond_32

    iget-object v9, v9, LOL1;->b:Lkotlin/jvm/functions/Function1;

    invoke-interface {v9, v3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lz72;

    goto :goto_1c

    :cond_32
    move-object/from16 v3, v19

    :goto_1c
    invoke-static {v3}, Lbz0;->n(Ljava/lang/Object;)V

    iget v3, v3, Lz72;->a:I

    invoke-interface {v1, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v9

    sget-object v10, LM92;->b:[LN92;

    sget-object v10, LPL1;->x:LOL1;

    invoke-static {v9, v8}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    if-eqz v9, :cond_33

    iget-object v10, v10, LOL1;->b:Lkotlin/jvm/functions/Function1;

    invoke-interface {v10, v9}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, LM92;

    goto :goto_1d

    :cond_33
    move-object/from16 v9, v19

    :goto_1d
    invoke-static {v9}, Lbz0;->n(Ljava/lang/Object;)V

    iget-wide v9, v9, LM92;->a:J

    invoke-interface {v1, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    sget-object v11, LF82;->c:LF82;

    sget-object v11, LPL1;->m:LPH1;

    invoke-static {v7, v8}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_35

    :cond_34
    move-object/from16 v25, v19

    goto :goto_1e

    :cond_35
    if-eqz v7, :cond_34

    iget-object v11, v11, LPH1;->b:Ljava/lang/Object;

    check-cast v11, Lkotlin/jvm/functions/Function1;

    invoke-interface {v11, v7}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LF82;

    move-object/from16 v25, v7

    :goto_1e
    invoke-interface {v1, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    sget-object v7, Lth0;->d:LPH1;

    invoke-static {v6, v8}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_37

    :cond_36
    move-object/from16 v26, v19

    goto :goto_1f

    :cond_37
    if-eqz v6, :cond_36

    iget-object v7, v7, LPH1;->b:Ljava/lang/Object;

    check-cast v7, Lkotlin/jvm/functions/Function1;

    invoke-interface {v7, v6}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LBo1;

    move-object/from16 v26, v6

    :goto_1f
    const/4 v6, 0x5

    invoke-interface {v1, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    sget-object v7, LrO0;->d:LrO0;

    sget-object v7, LPL1;->C:LPH1;

    invoke-static {v6, v8}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_39

    :cond_38
    move-object/from16 v27, v19

    goto :goto_20

    :cond_39
    if-eqz v6, :cond_38

    iget-object v7, v7, LPH1;->b:Ljava/lang/Object;

    check-cast v7, Lkotlin/jvm/functions/Function1;

    invoke-interface {v7, v6}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LrO0;

    move-object/from16 v27, v6

    :goto_20
    invoke-interface {v1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    sget-object v6, Lth0;->f:LPH1;

    invoke-static {v5, v8}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_3b

    :cond_3a
    move-object/from16 v5, v19

    goto :goto_21

    :cond_3b
    if-eqz v5, :cond_3a

    iget-object v6, v6, LPH1;->b:Ljava/lang/Object;

    check-cast v6, Lkotlin/jvm/functions/Function1;

    invoke-interface {v6, v5}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LmO0;

    :goto_21
    invoke-static {v5}, Lbz0;->n(Ljava/lang/Object;)V

    iget v5, v5, LmO0;->a:I

    invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    sget-object v6, LPL1;->u:LOL1;

    invoke-static {v4, v8}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    if-eqz v4, :cond_3c

    iget-object v6, v6, LOL1;->b:Lkotlin/jvm/functions/Function1;

    invoke-interface {v6, v4}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LIl0;

    goto :goto_22

    :cond_3c
    move-object/from16 v4, v19

    :goto_22
    invoke-static {v4}, Lbz0;->n(Ljava/lang/Object;)V

    iget v4, v4, LIl0;->a:I

    const/16 v6, 0x8

    invoke-interface {v1, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    sget-object v6, Lth0;->g:LPH1;

    invoke-static {v1, v8}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_3e

    :cond_3d
    :goto_23
    move/from16 v21, v2

    move/from16 v22, v3

    move/from16 v29, v4

    move/from16 v28, v5

    move-wide/from16 v23, v9

    move-object/from16 v30, v19

    goto :goto_24

    :cond_3e
    if-eqz v1, :cond_3d

    iget-object v6, v6, LPH1;->b:Ljava/lang/Object;

    check-cast v6, Lkotlin/jvm/functions/Function1;

    invoke-interface {v6, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    move-object/from16 v19, v1

    check-cast v19, Ln92;

    goto :goto_23

    :goto_24
    invoke-direct/range {v20 .. v30}, Lql1;-><init>(IIJLF82;LBo1;LrO0;IILn92;)V

    return-object v20

    :pswitch_1b
    new-instance v2, LDk2;

    if-eqz v1, :cond_3f

    move-object/from16 v19, v1

    check-cast v19, Ljava/lang/String;

    :cond_3f
    move-object/from16 v1, v19

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-direct {v2, v1}, LDk2;-><init>(Ljava/lang/String;)V

    return-object v2

    :pswitch_1c
    new-instance v2, Lzm2;

    if-eqz v1, :cond_40

    move-object/from16 v19, v1

    check-cast v19, Ljava/lang/String;

    :cond_40
    move-object/from16 v1, v19

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-direct {v2, v1}, Lzm2;-><init>(Ljava/lang/String;)V

    return-object v2

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
