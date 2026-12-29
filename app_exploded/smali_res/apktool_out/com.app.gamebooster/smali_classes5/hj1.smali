.class public final Lhj1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:Ljj1;


# direct methods
.method public constructor <init>(Ljj1;LyF;)V
    .locals 0

    iput-object p1, p0, Lhj1;->h:Ljj1;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance v0, Lhj1;

    iget-object v1, p0, Lhj1;->h:Ljj1;

    invoke-direct {v0, v1, p2}, Lhj1;-><init>(Ljj1;LyF;)V

    iput-object p1, v0, Lhj1;->g:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lhj1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lhj1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lhj1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 33

    move-object/from16 v1, p0

    iget-object v2, v1, Lhj1;->h:Ljj1;

    iget-object v3, v2, Ljj1;->b:Lg02;

    iget-object v0, v1, Lhj1;->g:Ljava/lang/Object;

    check-cast v0, LSG;

    sget-object v4, LTG;->a:LTG;

    iget v5, v1, Lhj1;->f:I

    const/4 v6, 0x1

    if-eqz v5, :cond_1

    if-ne v5, v6, :cond_0

    goto :goto_0

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    :goto_0
    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V

    move-object v5, v0

    :cond_2
    invoke-static {v5}, LZI;->F(LSG;)Z

    move-result v0

    const-string v7, "OverlayMetricsManager"

    if-eqz v0, :cond_11

    :try_start_0
    invoke-static {}, Lcom/app/gamebooster/Utils;->getSessionStatistics()Lcom/app/gamebooster/SessionStatisticsData;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception v0

    invoke-static {v0}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v0

    :goto_1
    invoke-static {v0}, LjI1;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object v8

    if-eqz v8, :cond_3

    const-string v9, "startSessionMetrics: getSessionStatistics failed"

    invoke-static {v7, v9, v8}, Lio/sentry/android/core/S;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :cond_3
    instance-of v8, v0, LiI1;

    if-eqz v8, :cond_4

    const/4 v0, 0x0

    :cond_4
    check-cast v0, Lcom/app/gamebooster/SessionStatisticsData;

    if-eqz v0, :cond_5

    iget v10, v0, Lcom/app/gamebooster/SessionStatisticsData;->duration:I

    goto :goto_2

    :cond_5
    const/4 v10, 0x0

    :goto_2
    invoke-virtual {v3}, Lg02;->getValue()Ljava/lang/Object;

    move-result-object v11

    check-cast v11, LXh1;

    iget-object v11, v11, LXh1;->i:LXn1;

    invoke-static {v2, v11}, Ljj1;->a(Ljj1;LXn1;)Ljava/lang/Integer;

    move-result-object v11

    if-eqz v0, :cond_6

    move v12, v6

    goto :goto_3

    :cond_6
    const/4 v12, 0x0

    :goto_3
    if-eqz v11, :cond_7

    invoke-virtual {v11}, Ljava/lang/Integer;->intValue()I

    move-result v13

    goto :goto_4

    :cond_7
    const/4 v13, -0x1

    :goto_4
    new-instance v14, Ljava/lang/StringBuilder;

    const-string v15, "sessionTick: session="

    invoke-direct {v14, v15}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v14, v12}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v12, " duration="

    invoke-virtual {v14, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v14, v10}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v10, "s loss="

    invoke-virtual {v14, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v14, v13}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v10, "%"

    invoke-virtual {v14, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v10

    invoke-static {v7, v10}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    :cond_8
    invoke-virtual {v3}, Lg02;->getValue()Ljava/lang/Object;

    move-result-object v7

    move-object v12, v7

    check-cast v12, LXh1;

    if-nez v11, :cond_9

    iget-object v10, v12, LXh1;->p:Ljava/lang/Integer;

    move-object/from16 v28, v10

    goto :goto_5

    :cond_9
    move-object/from16 v28, v11

    :goto_5
    sget-object v10, Lnj1;->c:Lnj1;

    iget-object v13, v12, LXh1;->i:LXn1;

    iget v13, v13, LXn1;->a:I

    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    iget-boolean v14, v12, LXh1;->h:Z

    if-eqz v14, :cond_a

    goto :goto_6

    :cond_a
    const/4 v13, 0x0

    :goto_6
    const/4 v14, 0x0

    if-eqz v13, :cond_b

    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    move-result v13

    int-to-float v13, v13

    goto :goto_7

    :cond_b
    move v13, v14

    :goto_7
    invoke-virtual {v2, v10, v13}, Ljj1;->b(Lnj1;F)V

    sget-object v10, Lnj1;->d:Lnj1;

    if-eqz v28, :cond_c

    invoke-virtual/range {v28 .. v28}, Ljava/lang/Integer;->intValue()I

    move-result v13

    int-to-float v14, v13

    :cond_c
    invoke-virtual {v2, v10, v14}, Ljj1;->b(Lnj1;F)V

    sget-object v10, Lnj1;->e:Lnj1;

    iget-object v13, v12, LXh1;->f:Lvj1;

    iget-object v13, v13, Lvj1;->e:Ljava/lang/String;

    invoke-static {v13}, Ljj1;->f(Ljava/lang/String;)F

    move-result v13

    invoke-virtual {v2, v10, v13}, Ljj1;->b(Lnj1;F)V

    sget-object v10, Lnj1;->g:Lnj1;

    iget-object v13, v12, LXh1;->g:Lvj1;

    iget-object v13, v13, Lvj1;->e:Ljava/lang/String;

    invoke-static {v13}, Ljj1;->f(Ljava/lang/String;)F

    move-result v13

    invoke-virtual {v2, v10, v13}, Ljj1;->b(Lnj1;F)V

    sget-object v10, Lnj1;->h:Lnj1;

    iget-object v13, v12, LXh1;->c:Lvj1;

    iget-object v13, v13, Lvj1;->e:Ljava/lang/String;

    invoke-static {v13}, Ljj1;->f(Ljava/lang/String;)F

    move-result v13

    invoke-virtual {v2, v10, v13}, Ljj1;->b(Lnj1;F)V

    sget-object v10, Lnj1;->f:Lnj1;

    iget-object v13, v12, LXh1;->b:Lvj1;

    iget-object v13, v13, Lvj1;->e:Ljava/lang/String;

    invoke-static {v13}, Ljj1;->f(Ljava/lang/String;)F

    move-result v13

    invoke-virtual {v2, v10, v13}, Ljj1;->b(Lnj1;F)V

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v13

    new-instance v10, Ljava/text/SimpleDateFormat;

    const-string v15, "HH:mm"

    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    move-result-object v8

    invoke-direct {v10, v15, v8}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    new-instance v8, Ljava/util/Date;

    invoke-direct {v8, v13, v14}, Ljava/util/Date;-><init>(J)V

    invoke-virtual {v10, v8}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    move-result-object v8

    const-string v10, "format(...)"

    invoke-static {v8, v10}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz v0, :cond_d

    iget v10, v0, Lcom/app/gamebooster/SessionStatisticsData;->duration:I

    goto :goto_8

    :cond_d
    const/4 v10, 0x0

    :goto_8
    const-wide/16 v15, 0x3e8

    if-eqz v0, :cond_f

    iget-wide v13, v0, Lcom/app/gamebooster/SessionStatisticsData;->started_at:J

    invoke-static {v13, v14}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v17

    const-wide/16 v18, 0x0

    cmp-long v13, v13, v18

    if-lez v13, :cond_e

    goto :goto_9

    :cond_e
    const/16 v17, 0x0

    :goto_9
    if-eqz v17, :cond_f

    invoke-virtual/range {v17 .. v17}, Ljava/lang/Number;->longValue()J

    move-result-wide v13

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v17

    sub-long v17, v17, v13

    div-long v13, v17, v15

    long-to-int v13, v13

    if-gez v13, :cond_10

    :cond_f
    const/4 v13, 0x0

    :cond_10
    invoke-static {v10, v13}, Ljava/lang/Math;->max(II)I

    move-result v10

    div-int/lit16 v13, v10, 0xe10

    rem-int/lit16 v14, v10, 0xe10

    div-int/lit8 v14, v14, 0x3c

    rem-int/lit8 v10, v10, 0x3c

    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    move-result-object v9

    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v14

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    filled-new-array {v13, v14, v10}, [Ljava/lang/Object;

    move-result-object v10

    const/4 v13, 0x3

    invoke-static {v10, v13}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v10

    const-string v13, "%02d:%02d:%02d"

    invoke-static {v9, v13, v10}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v26

    iget-object v9, v12, LXh1;->i:LXn1;

    iget v9, v9, LXn1;->g:I

    invoke-virtual {v2}, Ljj1;->d()Ljava/util/LinkedHashMap;

    move-result-object v23

    const/16 v25, 0x0

    const/16 v30, 0x37ff

    const/4 v13, 0x0

    const/4 v14, 0x0

    move-wide/from16 v16, v15

    const/4 v15, 0x0

    move-wide/from16 v17, v16

    const/16 v16, 0x0

    move-wide/from16 v18, v17

    const/16 v17, 0x0

    move-wide/from16 v19, v18

    const/16 v18, 0x0

    move-wide/from16 v20, v19

    const/16 v19, 0x0

    move-wide/from16 v21, v20

    const/16 v20, 0x0

    move-wide/from16 v31, v21

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v24, 0x0

    move-object/from16 v27, v8

    move/from16 v29, v9

    move-wide/from16 v8, v31

    invoke-static/range {v12 .. v30}, LXh1;->a(LXh1;Lvj1;Lvj1;Lvj1;Lvj1;Lvj1;Lvj1;Lvj1;ZLXn1;LwD;Ljava/util/LinkedHashMap;IILjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;II)LXh1;

    move-result-object v10

    invoke-virtual {v3, v7, v10}, Lg02;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_8

    iput-object v5, v1, Lhj1;->g:Ljava/lang/Object;

    iput v6, v1, Lhj1;->f:I

    invoke-static {v8, v9, v1}, LFB1;->Y(JLyF;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v4, :cond_2

    return-object v4

    :cond_11
    const-string v0, "startSessionMetrics: loop exited (isActive=false)"

    invoke-static {v7, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    sget-object v0, LTi2;->a:LTi2;

    return-object v0
.end method
