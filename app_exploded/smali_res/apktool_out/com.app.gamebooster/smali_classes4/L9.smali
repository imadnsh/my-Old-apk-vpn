.class public final LL9;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LA90;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    iput p2, p0, LL9;->a:I

    iput-object p1, p0, LL9;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;LyF;)Ljava/lang/Object;
    .locals 19

    move-object/from16 v1, p0

    move-object/from16 v0, p2

    iget v2, v1, LL9;->a:I

    packed-switch v2, :pswitch_data_0

    move-object/from16 v0, p1

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    move-result v0

    iget-object v2, v1, LL9;->b:Ljava/lang/Object;

    check-cast v2, LX11;

    iget-object v2, v2, LX11;->a:LKl1;

    invoke-virtual {v2, v0}, LKl1;->i(F)V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_0
    move-object/from16 v0, p1

    check-cast v0, Lhq2;

    sget-object v2, LTi2;->a:LTi2;

    iget v4, v0, Lhq2;->b:I

    if-gez v4, :cond_0

    goto :goto_0

    :cond_0
    new-instance v3, LXn1;

    iget-object v0, v0, Lhq2;->a:LJU1;

    iget v5, v0, LJU1;->j:I

    iget-object v6, v0, LJU1;->b:Ljava/lang/String;

    iget-object v7, v0, LJU1;->a:Ljava/lang/String;

    iget-wide v8, v0, LJU1;->k:J

    iget-object v10, v0, LJU1;->l:Ljava/lang/Double;

    iget v11, v0, LJU1;->m:I

    invoke-direct/range {v3 .. v11}, LXn1;-><init>(IILjava/lang/String;Ljava/lang/String;JLjava/lang/Double;I)V

    iget-object v0, v1, LL9;->b:Ljava/lang/Object;

    check-cast v0, LWn1;

    iget-object v0, v0, LWn1;->e:LXn1;

    invoke-virtual {v3, v0}, LXn1;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    goto :goto_0

    :cond_1
    iget-object v0, v1, LL9;->b:Ljava/lang/Object;

    check-cast v0, LWn1;

    iput-object v3, v0, LWn1;->e:LXn1;

    iget-object v0, v0, LWn1;->a:Ljj1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v4

    iput-wide v4, v0, Ljj1;->j:J

    invoke-virtual {v0, v3}, Ljj1;->c(LXn1;)V

    :goto_0
    return-object v2

    :pswitch_1
    move-object/from16 v0, p1

    check-cast v0, LTi2;

    sget-object v2, LTi2;->a:LTi2;

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v3

    iget-object v0, v1, LL9;->b:Ljava/lang/Object;

    check-cast v0, Ljj1;

    iget-wide v5, v0, Ljj1;->j:J

    sub-long/2addr v3, v5

    const-wide/16 v5, 0xbb8

    cmp-long v0, v3, v5

    if-gtz v0, :cond_2

    move-object/from16 v17, v2

    goto/16 :goto_e

    :cond_2
    iget-object v0, v1, LL9;->b:Ljava/lang/Object;

    move-object v3, v0

    check-cast v3, Ljj1;

    :try_start_0
    invoke-static {}, Lcom/app/gamebooster/Utils;->getAllConnections()Ljava/lang/String;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception v0

    invoke-static {v0}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v0

    :goto_1
    instance-of v4, v0, LiI1;

    if-eqz v4, :cond_3

    const/4 v0, 0x0

    :cond_3
    check-cast v0, Ljava/lang/String;

    if-eqz v0, :cond_6

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v4

    if-nez v4, :cond_4

    goto :goto_3

    :cond_4
    :try_start_1
    new-instance v4, Lorg/json/JSONArray;

    invoke-direct {v4, v0}, Lorg/json/JSONArray;-><init>(Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_2

    :catchall_1
    move-exception v0

    invoke-static {v0}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v4

    :goto_2
    instance-of v0, v4, LiI1;

    if-eqz v0, :cond_5

    const/4 v4, 0x0

    :cond_5
    check-cast v4, Lorg/json/JSONArray;

    if-nez v4, :cond_7

    :cond_6
    :goto_3
    move-object/from16 v17, v2

    :goto_4
    const/4 v5, 0x0

    goto/16 :goto_d

    :cond_7
    iget-object v0, v3, Ljj1;->i:Ljava/lang/String;

    const-string v6, "tcp"

    const/4 v7, 0x1

    invoke-static {v0, v6, v7}, LE12;->m0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v0

    xor-int/2addr v0, v7

    invoke-virtual {v4}, Lorg/json/JSONArray;->length()I

    move-result v6

    const/4 v10, 0x0

    const/4 v11, -0x1

    const/4 v12, -0x1

    const/4 v13, 0x0

    const/4 v14, 0x0

    :goto_5
    if-ge v10, v6, :cond_15

    invoke-virtual {v4, v10}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    move-result-object v15

    if-nez v15, :cond_8

    move-object/from16 v17, v2

    move-object/from16 v18, v4

    const/4 v5, -0x1

    goto/16 :goto_c

    :cond_8
    const-string v5, "bridges"

    invoke-virtual {v15, v5}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v5

    if-nez v5, :cond_9

    const/4 v9, -0x1

    :goto_6
    move-object/from16 v17, v2

    move-object/from16 v18, v4

    goto :goto_a

    :cond_9
    invoke-virtual {v5}, Lorg/json/JSONArray;->length()I

    move-result v8

    const/4 v7, 0x0

    const/16 v16, -0x1

    :goto_7
    if-ge v7, v8, :cond_d

    invoke-virtual {v5, v7}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    move-result-object v9

    move-object/from16 v17, v2

    if-eqz v9, :cond_a

    const-string v2, "last_rtt"

    move-object/from16 v18, v4

    const/4 v4, -0x1

    invoke-virtual {v9, v2, v4}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result v2

    move v4, v2

    goto :goto_8

    :cond_a
    move-object/from16 v18, v4

    const/4 v4, -0x1

    :goto_8
    move/from16 v9, v16

    if-lez v4, :cond_c

    if-ltz v9, :cond_b

    if-ge v4, v9, :cond_c

    :cond_b
    move/from16 v16, v4

    goto :goto_9

    :cond_c
    move/from16 v16, v9

    :goto_9
    add-int/lit8 v7, v7, 0x1

    move-object/from16 v2, v17

    move-object/from16 v4, v18

    goto :goto_7

    :cond_d
    move/from16 v9, v16

    goto :goto_6

    :goto_a
    if-lez v9, :cond_13

    const-string v2, "city"

    const-string v4, ""

    invoke-virtual {v15, v2, v4}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v4

    if-nez v4, :cond_e

    const/4 v2, 0x0

    :cond_e
    const-string v4, "protocol"

    const/4 v5, -0x1

    invoke-virtual {v15, v4, v5}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result v4

    const/4 v7, 0x1

    if-ne v4, v7, :cond_f

    move v4, v7

    goto :goto_b

    :cond_f
    const/4 v4, 0x0

    :goto_b
    if-ne v4, v0, :cond_11

    if-ltz v11, :cond_10

    if-ge v9, v11, :cond_14

    :cond_10
    move-object v14, v2

    move v11, v9

    goto :goto_c

    :cond_11
    if-ltz v12, :cond_12

    if-ge v9, v12, :cond_14

    :cond_12
    move-object v13, v2

    move v12, v9

    goto :goto_c

    :cond_13
    const/4 v5, -0x1

    const/4 v7, 0x1

    :cond_14
    :goto_c
    add-int/lit8 v10, v10, 0x1

    move-object/from16 v2, v17

    move-object/from16 v4, v18

    goto/16 :goto_5

    :cond_15
    move-object/from16 v17, v2

    if-lez v11, :cond_16

    move v12, v11

    :cond_16
    if-lez v11, :cond_17

    move-object v13, v14

    :cond_17
    if-gtz v12, :cond_18

    goto/16 :goto_4

    :cond_18
    iget-object v0, v3, Ljj1;->i:Ljava/lang/String;

    const-string v2, " ping="

    const-string v3, "ms city="

    const-string v4, "connectionPingFallback: protocol="

    invoke-static {v4, v0, v2, v12, v3}, Lvk;->q(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v2, "OverlayMetricsManager"

    invoke-static {v2, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    new-instance v5, LXn1;

    const/16 v0, 0x78

    invoke-direct {v5, v12, v12, v13, v0}, LXn1;-><init>(IILjava/lang/String;I)V

    :goto_d
    if-nez v5, :cond_19

    goto :goto_e

    :cond_19
    iget-object v0, v1, LL9;->b:Ljava/lang/Object;

    check-cast v0, Ljj1;

    invoke-virtual {v0, v5}, Ljj1;->c(LXn1;)V

    :goto_e
    return-object v17

    :pswitch_2
    move-object/from16 v2, p1

    check-cast v2, LTi2;

    sget-object v2, LTi2;->a:LTi2;

    iget-object v3, v1, LL9;->b:Ljava/lang/Object;

    check-cast v3, LAK;

    iget-object v4, v3, LAK;->h:LQ71;

    invoke-virtual {v4}, LQ71;->v()Lb02;

    move-result-object v4

    instance-of v4, v4, LV70;

    if-nez v4, :cond_1a

    const/4 v4, 0x1

    invoke-static {v3, v4, v0}, LAK;->e(LAK;ZLyF;)Ljava/lang/Object;

    move-result-object v0

    sget-object v3, LTG;->a:LTG;

    if-ne v0, v3, :cond_1a

    move-object v2, v0

    :cond_1a
    return-object v2

    :pswitch_3
    instance-of v2, v0, LnA;

    if-eqz v2, :cond_1b

    move-object v2, v0

    check-cast v2, LnA;

    iget v3, v2, LnA;->h:I

    const/high16 v4, -0x80000000

    and-int v5, v3, v4

    if-eqz v5, :cond_1b

    sub-int/2addr v3, v4

    iput v3, v2, LnA;->h:I

    goto :goto_f

    :cond_1b
    new-instance v2, LnA;

    invoke-direct {v2, v1, v0}, LnA;-><init>(LL9;LyF;)V

    :goto_f
    iget-object v0, v2, LnA;->f:Ljava/lang/Object;

    sget-object v3, LTG;->a:LTG;

    iget v4, v2, LnA;->h:I

    const/4 v5, 0x1

    if-eqz v4, :cond_1d

    if-ne v4, v5, :cond_1c

    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_11

    :cond_1c
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1d
    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V

    iget-object v0, v1, LL9;->b:Ljava/lang/Object;

    check-cast v0, Lzs1;

    check-cast v0, Lws1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-nez p1, :cond_1e

    sget-object v4, LY51;->g:LpV;

    goto :goto_10

    :cond_1e
    move-object/from16 v4, p1

    :goto_10
    iput v5, v2, LnA;->h:I

    iget-object v0, v0, Lws1;->d:Ljr;

    invoke-interface {v0, v2, v4}, LhQ1;->b(LyF;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v3, :cond_1f

    goto :goto_12

    :cond_1f
    :goto_11
    sget-object v3, LTi2;->a:LTi2;

    :goto_12
    return-object v3

    :pswitch_4
    move-object/from16 v0, p1

    check-cast v0, LRx0;

    iget-object v2, v1, LL9;->b:Ljava/lang/Object;

    check-cast v2, LlX1;

    instance-of v3, v0, Lil0;

    if-eqz v3, :cond_20

    invoke-virtual {v2, v0}, LlX1;->add(Ljava/lang/Object;)Z

    goto :goto_13

    :cond_20
    instance-of v3, v0, Ljl0;

    if-eqz v3, :cond_21

    check-cast v0, Ljl0;

    iget-object v0, v0, Ljl0;->a:Lil0;

    invoke-virtual {v2, v0}, LlX1;->remove(Ljava/lang/Object;)Z

    goto :goto_13

    :cond_21
    instance-of v3, v0, LMa0;

    if-eqz v3, :cond_22

    invoke-virtual {v2, v0}, LlX1;->add(Ljava/lang/Object;)Z

    goto :goto_13

    :cond_22
    instance-of v3, v0, LNa0;

    if-eqz v3, :cond_23

    check-cast v0, LNa0;

    iget-object v0, v0, LNa0;->a:LMa0;

    invoke-virtual {v2, v0}, LlX1;->remove(Ljava/lang/Object;)Z

    goto :goto_13

    :cond_23
    instance-of v3, v0, LFr1;

    if-eqz v3, :cond_24

    invoke-virtual {v2, v0}, LlX1;->add(Ljava/lang/Object;)Z

    goto :goto_13

    :cond_24
    instance-of v3, v0, LGr1;

    if-eqz v3, :cond_25

    check-cast v0, LGr1;

    iget-object v0, v0, LGr1;->a:LFr1;

    invoke-virtual {v2, v0}, LlX1;->remove(Ljava/lang/Object;)Z

    goto :goto_13

    :cond_25
    instance-of v3, v0, LEr1;

    if-eqz v3, :cond_26

    check-cast v0, LEr1;

    iget-object v0, v0, LEr1;->a:LFr1;

    invoke-virtual {v2, v0}, LlX1;->remove(Ljava/lang/Object;)Z

    :cond_26
    :goto_13
    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_5
    move-object/from16 v0, p1

    check-cast v0, LTi2;

    iget-object v0, v1, LL9;->b:Ljava/lang/Object;

    check-cast v0, LHw0;

    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v3, 0x22

    if-lt v2, v3, :cond_27

    invoke-virtual {v0}, LHw0;->D()Landroid/view/inputmethod/InputMethodManager;

    move-result-object v2

    iget-object v0, v0, LHw0;->b:Ljava/lang/Object;

    check-cast v0, Landroid/view/View;

    invoke-static {v2, v0}, LR2;->t(Landroid/view/inputmethod/InputMethodManager;Landroid/view/View;)V

    :cond_27
    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
