.class public final Le3;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:Ljava/lang/Object;

.field public final synthetic k:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    iput p1, p0, Le3;->i:I

    iput-object p2, p0, Le3;->j:Ljava/lang/Object;

    iput-object p3, p0, Le3;->k:Ljava/lang/Object;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 18

    move-object/from16 v1, p0

    iget v0, v1, Le3;->i:I

    packed-switch v0, :pswitch_data_0

    move-object/from16 v0, p1

    check-cast v0, Lio/sentry/android/replay/capture/j;

    iget-object v2, v1, Le3;->j:Ljava/lang/Object;

    check-cast v2, Lio/sentry/android/replay/capture/m;

    const-string v3, "segment"

    invoke-static {v0, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v3, v0, Lio/sentry/android/replay/capture/h;

    if-eqz v3, :cond_0

    check-cast v0, Lio/sentry/android/replay/capture/h;

    iget-object v3, v2, Lio/sentry/android/replay/capture/m;->w:Lio/sentry/h0;

    invoke-static {v0, v3}, Lio/sentry/android/replay/capture/h;->a(Lio/sentry/android/replay/capture/h;Lio/sentry/h0;)V

    :cond_0
    const/4 v0, -0x1

    invoke-virtual {v2, v0}, Lio/sentry/android/replay/capture/c;->k(I)V

    iget-object v0, v1, Le3;->k:Ljava/lang/Object;

    check-cast v0, Ljava/io/File;

    invoke-static {v0}, Lio/sentry/util/b;->g(Ljava/io/File;)Z

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_0
    move-object/from16 v0, p1

    check-cast v0, Lio/sentry/rrweb/b;

    const-string v2, "event"

    invoke-static {v0, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-wide v2, v0, Lio/sentry/rrweb/b;->b:J

    iget-object v4, v1, Le3;->j:Ljava/lang/Object;

    check-cast v4, Ljava/util/Date;

    invoke-virtual {v4}, Ljava/util/Date;->getTime()J

    move-result-wide v4

    cmp-long v2, v2, v4

    if-ltz v2, :cond_1

    iget-object v2, v1, Le3;->k:Ljava/lang/Object;

    check-cast v2, Ljava/util/ArrayList;

    invoke-interface {v2, v0}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    :cond_1
    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_1
    move-object/from16 v0, p1

    check-cast v0, Lio/sentry/android/replay/capture/j;

    const-string v2, "segment"

    invoke-static {v0, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v2, v1, Le3;->j:Ljava/lang/Object;

    check-cast v2, Lio/sentry/android/replay/capture/e;

    iget-object v3, v2, Lio/sentry/android/replay/capture/e;->y:Ljava/util/ArrayList;

    iget-object v2, v2, Lio/sentry/android/replay/capture/e;->w:Lio/sentry/h0;

    invoke-static {v3}, Lyz;->B0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lio/sentry/android/replay/capture/h;

    :goto_0
    if-eqz v4, :cond_2

    invoke-static {v4, v2}, Lio/sentry/android/replay/capture/h;->a(Lio/sentry/android/replay/capture/h;Lio/sentry/h0;)V

    invoke-static {v3}, Lyz;->B0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lio/sentry/android/replay/capture/h;

    const-wide/16 v5, 0x64

    invoke-static {v5, v6}, Ljava/lang/Thread;->sleep(J)V

    goto :goto_0

    :cond_2
    instance-of v3, v0, Lio/sentry/android/replay/capture/h;

    if-eqz v3, :cond_3

    check-cast v0, Lio/sentry/android/replay/capture/h;

    invoke-static {v0, v2}, Lio/sentry/android/replay/capture/h;->a(Lio/sentry/android/replay/capture/h;Lio/sentry/h0;)V

    iget-object v2, v1, Le3;->k:Ljava/lang/Object;

    check-cast v2, Lkotlin/jvm/functions/Function1;

    iget-object v0, v0, Lio/sentry/android/replay/capture/h;->a:Lio/sentry/W2;

    iget-object v0, v0, Lio/sentry/W2;->u:Ljava/util/Date;

    const-string v3, "getTimestamp(...)"

    invoke-static {v0, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v2, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_3
    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_2
    move-object/from16 v0, p1

    check-cast v0, Ldo1;

    iget-object v2, v1, Le3;->j:Ljava/lang/Object;

    check-cast v2, Leo1;

    iget-object v3, v1, Le3;->k:Ljava/lang/Object;

    check-cast v3, Lfw2;

    iget v3, v3, Lfw2;->a:F

    const/4 v4, 0x0

    invoke-virtual {v0, v2, v4, v4, v3}, Ldo1;->k(Leo1;IIF)V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_3
    move-object/from16 v0, p1

    check-cast v0, Lm8;

    iget-object v2, v1, Le3;->k:Ljava/lang/Object;

    check-cast v2, Lkotlin/jvm/functions/Function2;

    iget-object v3, v1, Le3;->j:Ljava/lang/Object;

    check-cast v3, LGv2;

    iget-boolean v4, v3, LGv2;->c:Z

    if-nez v4, :cond_5

    iget-object v0, v0, Lm8;->a:LXN0;

    invoke-interface {v0}, LXN0;->getLifecycle()LHN0;

    move-result-object v0

    iput-object v2, v3, LGv2;->e:Lkotlin/jvm/functions/Function2;

    iget-object v4, v3, LGv2;->d:LHN0;

    if-nez v4, :cond_4

    iput-object v0, v3, LGv2;->d:LHN0;

    invoke-virtual {v0, v3}, LHN0;->a(LWN0;)V

    goto :goto_1

    :cond_4
    check-cast v0, LZN0;

    iget-object v0, v0, LZN0;->d:LFN0;

    sget-object v4, LFN0;->c:LFN0;

    invoke-virtual {v0, v4}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    move-result v0

    if-ltz v0, :cond_5

    iget-object v0, v3, LGv2;->b:LLC;

    new-instance v4, LFv2;

    const/4 v5, 0x1

    invoke-direct {v4, v3, v2, v5}, LFv2;-><init>(LGv2;Lkotlin/jvm/functions/Function2;I)V

    new-instance v2, LwB;

    const/4 v3, 0x1

    const v5, 0x4f523a4f

    invoke-direct {v2, v4, v3, v5}, LwB;-><init>(Ljava/lang/Object;ZI)V

    invoke-virtual {v0, v2}, LLC;->A(Lkotlin/jvm/functions/Function2;)V

    :cond_5
    :goto_1
    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_4
    move-object/from16 v0, p1

    check-cast v0, LKE;

    iget-object v2, v1, Le3;->j:Ljava/lang/Object;

    check-cast v2, LF7;

    invoke-static {v2}, Lvb2;->q(LF7;)J

    move-result-wide v3

    const/16 v5, 0x20

    shr-long/2addr v3, v5

    long-to-int v3, v3

    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v3

    move-object v4, v0

    check-cast v4, LwJ0;

    invoke-virtual {v4, v3}, LwJ0;->f0(F)F

    move-result v0

    invoke-static {v2}, Lvb2;->q(LF7;)J

    move-result-wide v5

    const-wide v7, 0xffffffffL

    and-long/2addr v5, v7

    long-to-int v3, v5

    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v3

    invoke-virtual {v4, v3}, LwJ0;->f0(F)F

    move-result v3

    invoke-static {v0, v3}, Lrh0;->d(FF)J

    move-result-wide v8

    sget v0, LAb2;->c:F

    invoke-virtual {v4, v0}, LwJ0;->f0(F)F

    move-result v0

    const/4 v3, 0x2

    int-to-float v3, v3

    div-float v7, v0, v3

    iget-object v0, v1, Le3;->k:Ljava/lang/Object;

    check-cast v0, LXa2;

    iget-wide v12, v0, LXa2;->b:J

    sget-wide v5, Lzz;->b:J

    const/4 v10, 0x0

    const/16 v11, 0x38

    invoke-static/range {v4 .. v11}, LIW;->g(LIW;JFJII)V

    invoke-virtual {v4}, LwJ0;->a()V

    const/16 v10, 0xb

    move-wide v5, v12

    invoke-static/range {v4 .. v11}, LIW;->g(LIW;JFJII)V

    move v15, v7

    move-wide v13, v8

    sget v7, LAb2;->d:F

    invoke-virtual {v4, v7}, LwJ0;->f0(F)F

    move-result v11

    iget-object v7, v2, LF7;->d:LMb;

    invoke-virtual {v7}, LMb;->d()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/Number;

    invoke-virtual {v7}, Ljava/lang/Number;->floatValue()F

    move-result v7

    float-to-double v7, v7

    invoke-static {v7, v8}, Ljava/lang/Math;->cos(D)D

    move-result-wide v7

    double-to-float v7, v7

    mul-float/2addr v7, v15

    iget-object v2, v2, LF7;->d:LMb;

    invoke-virtual {v2}, LMb;->d()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v2

    float-to-double v8, v2

    invoke-static {v8, v9}, Ljava/lang/Math;->sin(D)D

    move-result-wide v8

    double-to-float v2, v8

    mul-float/2addr v2, v15

    invoke-static {v7, v2}, Lrh0;->d(FF)J

    move-result-wide v7

    invoke-static {v13, v14, v7, v8}, Lsd1;->f(JJ)J

    move-result-wide v9

    iget-object v2, v4, LwJ0;->a:Lvu;

    invoke-interface {v2}, LIW;->b()J

    move-result-wide v7

    invoke-static {v7, v8}, LyB2;->u(J)J

    move-result-wide v7

    const/4 v12, 0x3

    invoke-virtual/range {v4 .. v12}, LwJ0;->p(JJJFI)V

    sget v7, LAb2;->b:F

    invoke-virtual {v4, v7}, LwJ0;->f0(F)F

    move-result v7

    div-float/2addr v7, v3

    invoke-interface {v2}, LIW;->b()J

    move-result-wide v2

    invoke-static {v2, v3}, LyB2;->u(J)J

    move-result-wide v8

    const/4 v10, 0x0

    const/16 v11, 0x78

    invoke-static/range {v4 .. v11}, LIW;->g(LIW;JFJII)V

    iget-wide v5, v0, LXa2;->e:J

    const/4 v10, 0x4

    const/16 v11, 0x38

    move-wide v8, v13

    move v7, v15

    invoke-static/range {v4 .. v11}, LIW;->g(LIW;JFJII)V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_5
    move-object/from16 v0, p1

    check-cast v0, LYI0;

    iget-object v2, v1, Le3;->j:Ljava/lang/Object;

    check-cast v2, LV31;

    invoke-interface {v0}, LYI0;->f()LYI0;

    move-result-object v3

    if-eqz v3, :cond_6

    invoke-interface {v3}, LYI0;->o()J

    move-result-wide v3

    invoke-static {v3, v4}, LH02;->x(J)J

    move-result-wide v3

    goto :goto_2

    :cond_6
    const-wide/16 v3, 0x0

    :goto_2
    new-instance v5, Lyx0;

    invoke-direct {v5, v3, v4}, Lyx0;-><init>(J)V

    invoke-interface {v2, v5}, LV31;->setValue(Ljava/lang/Object;)V

    iget-object v2, v1, Le3;->k:Ljava/lang/Object;

    check-cast v2, LV31;

    invoke-static {v0}, Lth0;->i(LYI0;)LiE1;

    move-result-object v0

    invoke-virtual {v0}, LiE1;->b()J

    move-result-wide v3

    new-instance v0, Lsd1;

    invoke-direct {v0, v3, v4}, Lsd1;-><init>(J)V

    invoke-interface {v2, v0}, LV31;->setValue(Ljava/lang/Object;)V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_6
    move-object/from16 v0, p1

    check-cast v0, LJs;

    iget-object v2, v1, Le3;->j:Ljava/lang/Object;

    check-cast v2, LAS1;

    iget-object v3, v0, LJs;->a:Lrr;

    invoke-interface {v3}, Lrr;->b()J

    move-result-wide v3

    iget-object v5, v0, LJs;->a:Lrr;

    invoke-interface {v5}, Lrr;->getLayoutDirection()LbJ0;

    move-result-object v5

    invoke-interface {v2, v3, v4, v5, v0}, LAS1;->createOutline-Pq9zytI(JLbJ0;LcR;)Lvh1;

    move-result-object v2

    new-instance v3, Le3;

    iget-object v4, v1, Le3;->k:Ljava/lang/Object;

    check-cast v4, LI72;

    const/16 v5, 0x13

    invoke-direct {v3, v5, v2, v4}, Le3;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    new-instance v2, Lt7;

    const/16 v4, 0xa

    invoke-direct {v2, v3, v4}, Lt7;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v0, v2}, LJs;->a(Lkotlin/jvm/functions/Function1;)Lty2;

    move-result-object v0

    return-object v0

    :pswitch_7
    move-object/from16 v0, p1

    check-cast v0, LIW;

    iget-object v2, v1, Le3;->j:Ljava/lang/Object;

    check-cast v2, Lvh1;

    iget-object v3, v1, Le3;->k:Ljava/lang/Object;

    check-cast v3, LI72;

    invoke-virtual {v3}, LI72;->a()J

    move-result-wide v3

    invoke-static {v0, v2, v3, v4}, LY51;->q(LIW;Lvh1;J)V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_8
    move-object/from16 v2, p1

    check-cast v2, Ldo1;

    iget-object v0, v1, Le3;->j:Ljava/lang/Object;

    move-object v3, v0

    check-cast v3, Leo1;

    iget-object v0, v1, Le3;->k:Ljava/lang/Object;

    check-cast v0, LBU1;

    iget-object v6, v0, LBU1;->m:LUc1;

    const/4 v7, 0x4

    const/4 v4, 0x0

    const/4 v5, 0x0

    invoke-static/range {v2 .. v7}, Ldo1;->w(Ldo1;Leo1;IILkotlin/jvm/functions/Function1;I)V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_9
    sget-object v0, LTi2;->a:LTi2;

    move-object/from16 v2, p1

    check-cast v2, Ljava/lang/Throwable;

    iget-object v3, v1, Le3;->j:Ljava/lang/Object;

    check-cast v3, Lt7;

    invoke-virtual {v3, v2}, Lt7;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v3, v1, Le3;->k:Ljava/lang/Object;

    check-cast v3, LRQ1;

    iget-object v3, v3, LRQ1;->c:Ljava/lang/Object;

    check-cast v3, Ljr;

    const/4 v4, 0x0

    invoke-virtual {v3, v4, v2}, Ljr;->i(ZLjava/lang/Throwable;)Z

    :cond_7
    invoke-virtual {v3}, Ljr;->n()Ljava/lang/Object;

    move-result-object v4

    invoke-static {v4}, LNv;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    if-eqz v4, :cond_9

    check-cast v4, LUZ0;

    iget-object v4, v4, LUZ0;->b:LQA;

    if-nez v2, :cond_8

    new-instance v5, Ljava/util/concurrent/CancellationException;

    const-string v6, "DataStore scope was cancelled before updateData could complete"

    invoke-direct {v5, v6}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    goto :goto_3

    :cond_8
    move-object v5, v2

    :goto_3
    invoke-virtual {v4, v5}, LQA;->g0(Ljava/lang/Throwable;)Z

    move-object v4, v0

    goto :goto_4

    :cond_9
    const/4 v4, 0x0

    :goto_4
    if-nez v4, :cond_7

    return-object v0

    :pswitch_a
    const-string v0, "onTouchEvent"

    move-object/from16 v2, p1

    check-cast v2, Landroid/view/MotionEvent;

    iget-object v3, v1, Le3;->k:Ljava/lang/Object;

    check-cast v3, Lbq1;

    invoke-virtual {v2}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v4

    const/4 v5, 0x0

    if-nez v4, :cond_c

    iget-object v4, v1, Le3;->j:Ljava/lang/Object;

    check-cast v4, LTs;

    iget-object v3, v3, Lbq1;->a:Ltb;

    if-eqz v3, :cond_b

    invoke-virtual {v3, v2}, Ltb;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_a

    sget-object v0, LZp1;->b:LZp1;

    goto :goto_5

    :cond_a
    sget-object v0, LZp1;->c:LZp1;

    :goto_5
    iput-object v0, v4, LTs;->c:Ljava/lang/Object;

    goto :goto_6

    :cond_b
    invoke-static {v0}, Lbz0;->d0(Ljava/lang/String;)V

    throw v5

    :cond_c
    iget-object v3, v3, Lbq1;->a:Ltb;

    if-eqz v3, :cond_d

    invoke-virtual {v3, v2}, Ltb;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :goto_6
    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :cond_d
    invoke-static {v0}, Lbz0;->d0(Ljava/lang/String;)V

    throw v5

    :pswitch_b
    move-object/from16 v0, p1

    check-cast v0, LKE;

    iget-object v2, v1, Le3;->j:Ljava/lang/Object;

    check-cast v2, LM72;

    invoke-interface {v2}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LoV1;

    iget-wide v2, v2, LoV1;->a:J

    invoke-static {v2, v3}, LoV1;->d(J)F

    move-result v4

    const/4 v5, 0x0

    cmpl-float v6, v4, v5

    if-lez v6, :cond_12

    sget v6, LIh1;->a:F

    check-cast v0, LwJ0;

    invoke-virtual {v0, v6}, LwJ0;->f0(F)F

    move-result v6

    iget-object v7, v0, LwJ0;->a:Lvu;

    iget-object v8, v1, Le3;->k:Ljava/lang/Object;

    check-cast v8, Lrk1;

    invoke-virtual {v0}, LwJ0;->getLayoutDirection()LbJ0;

    move-result-object v9

    check-cast v8, Ltk1;

    invoke-virtual {v8, v9}, Ltk1;->a(LbJ0;)F

    move-result v8

    invoke-virtual {v0, v8}, LwJ0;->f0(F)F

    move-result v8

    sub-float/2addr v8, v6

    add-float/2addr v4, v8

    const/4 v9, 0x2

    int-to-float v9, v9

    mul-float/2addr v6, v9

    add-float/2addr v6, v4

    invoke-virtual {v0}, LwJ0;->getLayoutDirection()LbJ0;

    move-result-object v4

    sget-object v10, LHh1;->a:[I

    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    move-result v4

    aget v4, v10, v4

    const/4 v11, 0x1

    if-ne v4, v11, :cond_e

    invoke-interface {v7}, LIW;->b()J

    move-result-wide v12

    invoke-static {v12, v13}, LoV1;->d(J)F

    move-result v4

    sub-float/2addr v4, v6

    :goto_7
    move v13, v4

    goto :goto_8

    :cond_e
    cmpg-float v4, v8, v5

    if-gez v4, :cond_f

    move v4, v5

    goto :goto_7

    :cond_f
    move v4, v8

    goto :goto_7

    :goto_8
    invoke-virtual {v0}, LwJ0;->getLayoutDirection()LbJ0;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    move-result v4

    aget v4, v10, v4

    if-ne v4, v11, :cond_11

    invoke-interface {v7}, LIW;->b()J

    move-result-wide v10

    invoke-static {v10, v11}, LoV1;->d(J)F

    move-result v4

    cmpg-float v6, v8, v5

    if-gez v6, :cond_10

    goto :goto_9

    :cond_10
    move v5, v8

    :goto_9
    sub-float v6, v4, v5

    :cond_11
    move v15, v6

    invoke-static {v2, v3}, LoV1;->b(J)F

    move-result v2

    neg-float v3, v2

    div-float v14, v3, v9

    div-float v16, v2, v9

    iget-object v2, v7, Lvu;->b:LHS;

    invoke-virtual {v2}, LHS;->G()J

    move-result-wide v3

    invoke-virtual {v2}, LHS;->B()Ltu;

    move-result-object v5

    invoke-interface {v5}, Ltu;->n()V

    :try_start_0
    iget-object v5, v2, LHS;->a:Ljava/lang/Object;

    check-cast v5, LQ71;

    iget-object v5, v5, LQ71;->a:Ljava/lang/Object;

    check-cast v5, LHS;

    invoke-virtual {v5}, LHS;->B()Ltu;

    move-result-object v12

    const/16 v17, 0x0

    invoke-interface/range {v12 .. v17}, Ltu;->e(FFFFI)V

    invoke-virtual {v0}, LwJ0;->a()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v2}, LHS;->B()Ltu;

    move-result-object v0

    invoke-interface {v0}, Ltu;->h()V

    invoke-virtual {v2, v3, v4}, LHS;->V(J)V

    goto :goto_a

    :catchall_0
    move-exception v0

    invoke-virtual {v2}, LHS;->B()Ltu;

    move-result-object v5

    invoke-interface {v5}, Ltu;->h()V

    invoke-virtual {v2, v3, v4}, LHS;->V(J)V

    throw v0

    :cond_12
    check-cast v0, LwJ0;

    invoke-virtual {v0}, LwJ0;->a()V

    :goto_a
    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_c
    sget-object v0, LTi2;->a:LTi2;

    iget-object v2, v1, Le3;->j:Ljava/lang/Object;

    check-cast v2, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v3, 0x0

    const/4 v4, 0x1

    invoke-virtual {v2, v3, v4}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    move-result v2

    if-eqz v2, :cond_13

    iget-object v2, v1, Le3;->k:Ljava/lang/Object;

    check-cast v2, Ljr;

    invoke-interface {v2, v0}, LhQ1;->l(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_13
    return-object v0

    :pswitch_d
    move-object/from16 v0, p1

    check-cast v0, Ljava/util/List;

    new-instance v2, LQL;

    const/4 v3, 0x0

    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Long;

    const/4 v4, 0x1

    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Long;

    move-object v6, v5

    new-instance v5, LBx0;

    const/4 v7, 0x2

    invoke-interface {v0, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    const-string v8, "null cannot be cast to non-null type kotlin.Int"

    invoke-static {v7, v8}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v7, Ljava/lang/Integer;

    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    move-result v7

    const/4 v9, 0x3

    invoke-interface {v0, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v9

    invoke-static {v9, v8}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v9, Ljava/lang/Integer;

    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    move-result v9

    invoke-direct {v5, v7, v9, v4}, Lzx0;-><init>(III)V

    const/4 v4, 0x4

    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0, v8}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    iget-object v4, v1, Le3;->j:Ljava/lang/Object;

    move-object v7, v4

    check-cast v7, LjP1;

    iget-object v4, v1, Le3;->k:Ljava/lang/Object;

    move-object v8, v4

    check-cast v8, Ljava/util/Locale;

    move-object v4, v6

    move v6, v0

    invoke-direct/range {v2 .. v8}, LQL;-><init>(Ljava/lang/Long;Ljava/lang/Long;LBx0;ILjP1;Ljava/util/Locale;)V

    return-object v2

    :pswitch_e
    move-object/from16 v0, p1

    check-cast v0, LYP1;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v3, v1, Le3;->j:Ljava/lang/Object;

    check-cast v3, Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, ", "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v3, v1, Le3;->k:Ljava/lang/Object;

    check-cast v3, Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v0, v2}, LWP1;->b(LYP1;Ljava/lang/String;)V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_f
    move-object/from16 v0, p1

    check-cast v0, Ljava/lang/Throwable;

    iget-object v2, v1, Le3;->j:Ljava/lang/Object;

    check-cast v2, Lut;

    if-eqz v0, :cond_15

    instance-of v3, v0, Ljava/util/concurrent/CancellationException;

    if-eqz v3, :cond_14

    const/4 v0, 0x1

    iput-boolean v0, v2, Lut;->d:Z

    iget-object v3, v2, Lut;->b:Lyt;

    if-eqz v3, :cond_16

    iget-object v3, v3, Lyt;->b:Lxt;

    invoke-virtual {v3, v0}, LZ1;->cancel(Z)Z

    move-result v0

    if-eqz v0, :cond_16

    const/4 v0, 0x0

    iput-object v0, v2, Lut;->a:Ljava/lang/Object;

    iput-object v0, v2, Lut;->b:Lyt;

    iput-object v0, v2, Lut;->c:LHH1;

    goto :goto_b

    :cond_14
    invoke-virtual {v2, v0}, Lut;->b(Ljava/lang/Throwable;)V

    goto :goto_b

    :cond_15
    iget-object v0, v1, Le3;->k:Ljava/lang/Object;

    check-cast v0, LvQ;

    invoke-virtual {v0}, LnB0;->E()Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v2, v0}, Lut;->a(Ljava/lang/Object;)V

    :cond_16
    :goto_b
    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_10
    move-object/from16 v2, p1

    check-cast v2, Ldo1;

    iget-object v0, v1, Le3;->j:Ljava/lang/Object;

    move-object v3, v0

    check-cast v3, Leo1;

    iget-object v0, v1, Le3;->k:Ljava/lang/Object;

    check-cast v0, LXo;

    iget-object v6, v0, LXo;->a:Lkotlin/jvm/functions/Function1;

    const/4 v7, 0x4

    const/4 v4, 0x0

    const/4 v5, 0x0

    invoke-static/range {v2 .. v7}, Ldo1;->w(Ldo1;Leo1;IILkotlin/jvm/functions/Function1;I)V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_11
    move-object/from16 v0, p1

    check-cast v0, Ldo1;

    iget-object v2, v1, Le3;->j:Ljava/lang/Object;

    check-cast v2, Leo1;

    iget-object v3, v1, Le3;->k:Ljava/lang/Object;

    check-cast v3, LfF;

    iget-object v3, v3, LfF;->c:LKl1;

    invoke-virtual {v3}, LKl1;->h()F

    move-result v3

    const/4 v4, 0x0

    invoke-virtual {v0, v2, v4, v4, v3}, Ldo1;->k(Leo1;IIF)V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_12
    move-object/from16 v0, p1

    check-cast v0, Lh11;

    iget-object v2, v1, Le3;->j:Ljava/lang/Object;

    check-cast v2, Landroidx/compose/ui/node/LayoutNode;

    iget-object v3, v1, Le3;->k:Ljava/lang/Object;

    check-cast v3, Lh11;

    invoke-interface {v0, v3}, Lh11;->then(Lh11;)Lh11;

    move-result-object v0

    invoke-virtual {v2, v0}, Landroidx/compose/ui/node/LayoutNode;->g0(Lh11;)V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_13
    move-object/from16 v0, p1

    check-cast v0, Ljava/lang/Throwable;

    iget-object v0, v1, Le3;->j:Ljava/lang/Object;

    check-cast v0, Lmb;

    iget-object v0, v0, Lmb;->b:Ljava/lang/Object;

    check-cast v0, Landroid/view/Choreographer;

    iget-object v2, v1, Le3;->k:Ljava/lang/Object;

    check-cast v2, Llb;

    invoke-virtual {v0, v2}, Landroid/view/Choreographer;->removeFrameCallback(Landroid/view/Choreographer$FrameCallback;)V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_14
    move-object/from16 v0, p1

    check-cast v0, Ljava/lang/Throwable;

    iget-object v0, v1, Le3;->j:Ljava/lang/Object;

    check-cast v0, Lkb;

    iget-object v2, v1, Le3;->k:Ljava/lang/Object;

    check-cast v2, Llb;

    iget-object v3, v0, Lkb;->d:Ljava/lang/Object;

    monitor-enter v3

    :try_start_1
    iget-object v0, v0, Lkb;->f:Ljava/util/ArrayList;

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    monitor-exit v3

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :catchall_1
    move-exception v0

    monitor-exit v3

    throw v0

    :pswitch_15
    move-object/from16 v0, p1

    check-cast v0, LPU;

    iget-object v0, v1, Le3;->j:Ljava/lang/Object;

    check-cast v0, Lxq1;

    iget-object v2, v1, Le3;->k:Ljava/lang/Object;

    check-cast v2, Lzq1;

    invoke-virtual {v0, v2}, Lxq1;->setPositionProvider(Lzq1;)V

    invoke-virtual {v0}, Lxq1;->i()V

    new-instance v0, Lsa;

    const/4 v2, 0x0

    invoke-direct {v0, v2}, Lsa;-><init>(I)V

    return-object v0

    :pswitch_16
    move-object/from16 v0, p1

    check-cast v0, Ljava/lang/Throwable;

    iget-object v0, v1, Le3;->j:Ljava/lang/Object;

    check-cast v0, LIw0;

    iget-object v2, v0, LIw0;->c:Ljava/lang/Object;

    monitor-enter v2

    const/4 v3, 0x1

    :try_start_2
    iput-boolean v3, v0, LIw0;->e:Z

    iget-object v3, v0, LIw0;->d:LX31;

    iget-object v4, v3, LX31;->a:[Ljava/lang/Object;

    iget v3, v3, LX31;->c:I

    const/4 v5, 0x0

    :goto_c
    const/4 v6, 0x0

    if-ge v5, v3, :cond_18

    aget-object v7, v4, v5

    check-cast v7, Ljr2;

    invoke-virtual {v7}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lzc1;

    if-eqz v7, :cond_17

    iget-object v8, v7, Lzc1;->b:LaE1;

    if-eqz v8, :cond_17

    invoke-virtual {v7, v8}, Lzc1;->a(LaE1;)V

    iput-object v6, v7, Lzc1;->b:LaE1;

    :cond_17
    add-int/lit8 v5, v5, 0x1

    goto :goto_c

    :catchall_2
    move-exception v0

    goto :goto_d

    :cond_18
    iget-object v0, v0, LIw0;->d:LX31;

    invoke-virtual {v0}, LX31;->h()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    monitor-exit v2

    iget-object v0, v1, Le3;->k:Ljava/lang/Object;

    check-cast v0, Loa;

    iget-object v0, v0, Loa;->b:LO82;

    iget-object v2, v0, LO82;->b:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v2, v6}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    iget-object v0, v0, LO82;->a:LUo1;

    invoke-interface {v0}, LUo1;->c()V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :goto_d
    monitor-exit v2

    throw v0

    :pswitch_17
    move-object/from16 v0, p1

    check-cast v0, LSG;

    new-instance v0, LIw0;

    iget-object v2, v1, Le3;->j:Ljava/lang/Object;

    check-cast v2, LfN0;

    new-instance v3, Lma;

    iget-object v4, v1, Le3;->k:Ljava/lang/Object;

    check-cast v4, Loa;

    const/4 v5, 0x0

    invoke-direct {v3, v4, v5}, Lma;-><init>(Ljava/lang/Object;I)V

    invoke-direct {v0, v2, v3}, LIw0;-><init>(LfN0;Lma;)V

    return-object v0

    :pswitch_18
    move-object/from16 v0, p1

    check-cast v0, LPU;

    iget-object v0, v1, Le3;->j:Ljava/lang/Object;

    check-cast v0, Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v2

    iget-object v3, v1, Le3;->k:Ljava/lang/Object;

    check-cast v3, LO8;

    invoke-virtual {v2, v3}, Landroid/content/Context;->registerComponentCallbacks(Landroid/content/ComponentCallbacks;)V

    new-instance v2, LM8;

    const/4 v4, 0x1

    invoke-direct {v2, v4, v0, v3}, LM8;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    return-object v2

    :pswitch_19
    move-object/from16 v0, p1

    check-cast v0, LPU;

    iget-object v0, v1, Le3;->j:Ljava/lang/Object;

    check-cast v0, Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v2

    iget-object v3, v1, Le3;->k:Ljava/lang/Object;

    check-cast v3, LN8;

    invoke-virtual {v2, v3}, Landroid/content/Context;->registerComponentCallbacks(Landroid/content/ComponentCallbacks;)V

    new-instance v2, LM8;

    const/4 v4, 0x0

    invoke-direct {v2, v4, v0, v3}, LM8;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    return-object v2

    :pswitch_1a
    move-object/from16 v0, p1

    check-cast v0, LEN0;

    sget-object v2, LEN0;->ON_RESUME:LEN0;

    if-ne v0, v2, :cond_1a

    iget-object v0, v1, Le3;->j:Ljava/lang/Object;

    check-cast v0, LFP0;

    iget-object v2, v1, Le3;->k:Ljava/lang/Object;

    check-cast v2, Landroid/view/accessibility/AccessibilityManager;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v2}, Landroid/view/accessibility/AccessibilityManager;->isEnabled()Z

    move-result v3

    iget-object v4, v0, LFP0;->a:LOl1;

    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v3

    invoke-virtual {v4, v3}, LOl1;->setValue(Ljava/lang/Object;)V

    invoke-virtual {v2, v0}, Landroid/view/accessibility/AccessibilityManager;->addAccessibilityStateChangeListener(Landroid/view/accessibility/AccessibilityManager$AccessibilityStateChangeListener;)Z

    iget-object v3, v0, LFP0;->b:LEP0;

    if-eqz v3, :cond_19

    invoke-virtual {v2}, Landroid/view/accessibility/AccessibilityManager;->isTouchExplorationEnabled()Z

    move-result v4

    iget-object v5, v3, LEP0;->a:LOl1;

    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v4

    invoke-virtual {v5, v4}, LOl1;->setValue(Ljava/lang/Object;)V

    invoke-virtual {v2, v3}, Landroid/view/accessibility/AccessibilityManager;->addTouchExplorationStateChangeListener(Landroid/view/accessibility/AccessibilityManager$TouchExplorationStateChangeListener;)Z

    :cond_19
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v4, 0x21

    if-lt v3, v4, :cond_1a

    iget-object v0, v0, LFP0;->c:LDP0;

    if-eqz v0, :cond_1a

    invoke-static {v2}, LFP0;->b(Landroid/view/accessibility/AccessibilityManager;)Z

    move-result v3

    iget-object v4, v0, LDP0;->a:LOl1;

    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v3

    invoke-virtual {v4, v3}, LOl1;->setValue(Ljava/lang/Object;)V

    invoke-static {v0}, LZH;->e(Ljava/lang/Object;)Landroid/view/accessibility/AccessibilityManager$AccessibilityServicesStateChangeListener;

    move-result-object v0

    invoke-static {v2, v0}, LCP0;->a(Landroid/view/accessibility/AccessibilityManager;Landroid/view/accessibility/AccessibilityManager$AccessibilityServicesStateChangeListener;)V

    :cond_1a
    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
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
