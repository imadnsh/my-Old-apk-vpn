.class public final Ldc1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LSn0;


# instance fields
.field public final a:LWl0;

.field public final b:LPn0;

.field public final c:Ljp0;

.field public final d:LpD;

.field public final e:LQn0;

.field public final f:Lkp0;


# direct methods
.method public constructor <init>(LWl0;LPn0;Ljp0;LpD;LQn0;Lkp0;)V
    .locals 1

    const-string v0, "_applicationService"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_dataController"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_summaryNotificationDisplayer"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_configModelStore"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_notificationRestoreProcessor"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_time"

    invoke-static {p6, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ldc1;->a:LWl0;

    iput-object p2, p0, Ldc1;->b:LPn0;

    iput-object p3, p0, Ldc1;->c:Ljp0;

    iput-object p4, p0, Ldc1;->d:LpD;

    iput-object p5, p0, Ldc1;->e:LQn0;

    iput-object p6, p0, Ldc1;->f:Lkp0;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;LAF;)Ljava/lang/Object;
    .locals 11

    instance-of v0, p2, LZb1;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, LZb1;

    iget v1, v0, LZb1;->k:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LZb1;->k:I

    goto :goto_0

    :cond_0
    new-instance v0, LZb1;

    invoke-direct {v0, p0, p2}, LZb1;-><init>(Ldc1;LyF;)V

    :goto_0
    iget-object p2, v0, LZb1;->i:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LZb1;->k:I

    sget-object v3, LTi2;->a:LTi2;

    const/4 v4, 0x3

    const/4 v5, 0x2

    const/4 v6, 0x1

    if-eqz v2, :cond_4

    if-eq v2, v6, :cond_3

    if-eq v2, v5, :cond_2

    if-ne v2, v4, :cond_1

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    return-object v3

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object p1, v0, LZb1;->f:Ljava/lang/Object;

    check-cast p1, Landroid/app/NotificationManager;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_2

    :cond_3
    iget-object p1, v0, LZb1;->h:Landroid/app/NotificationManager;

    iget-object v2, v0, LZb1;->g:Ljava/lang/String;

    iget-object v7, v0, LZb1;->f:Ljava/lang/Object;

    check-cast v7, Ldc1;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    move-object v10, p2

    move-object p2, p1

    move-object p1, v2

    move-object v2, v10

    goto :goto_1

    :cond_4
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    sget-object p2, Lta1;->a:Lta1;

    iget-object v2, p0, Ldc1;->a:LWl0;

    check-cast v2, Lcom/onesignal/core/internal/application/impl/a;

    iget-object v2, v2, Lcom/onesignal/core/internal/application/impl/a;->e:Landroid/content/Context;

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v2}, Lta1;->e(Landroid/content/Context;)Landroid/app/NotificationManager;

    move-result-object p2

    iput-object p0, v0, LZb1;->f:Ljava/lang/Object;

    iput-object p1, v0, LZb1;->g:Ljava/lang/String;

    iput-object p2, v0, LZb1;->h:Landroid/app/NotificationManager;

    iput v6, v0, LZb1;->k:I

    iget-object v2, p0, Ldc1;->b:LPn0;

    check-cast v2, Lrb1;

    const/4 v7, 0x0

    invoke-virtual {v2, p1, v7, v0}, Lrb1;->c(Ljava/lang/String;ZLAF;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v1, :cond_5

    goto :goto_4

    :cond_5
    move-object v7, p0

    :goto_1
    check-cast v2, Ljava/lang/Integer;

    if-eqz v2, :cond_9

    iget-object v8, v7, Ldc1;->d:LpD;

    iget-object v7, v7, Ldc1;->b:LPn0;

    invoke-virtual {v8}, LmV1;->a()LQ01;

    move-result-object v8

    check-cast v8, LoD;

    invoke-virtual {v8}, LoD;->getClearGroupOnSummaryClick()Z

    move-result v8

    const/4 v9, 0x0

    if-eqz v8, :cond_8

    const-string v2, "os_group_undefined"

    invoke-static {p1, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_6

    new-instance p1, Ljava/lang/Integer;

    const v0, -0x2ad2e222

    invoke-direct {p1, v0}, Ljava/lang/Integer;-><init>(I)V

    goto :goto_3

    :cond_6
    iput-object p2, v0, LZb1;->f:Ljava/lang/Object;

    iput-object v9, v0, LZb1;->g:Ljava/lang/String;

    iput-object v9, v0, LZb1;->h:Landroid/app/NotificationManager;

    iput v5, v0, LZb1;->k:I

    check-cast v7, Lrb1;

    invoke-virtual {v7, p1, v6, v0}, Lrb1;->c(Ljava/lang/String;ZLAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_7

    goto :goto_4

    :cond_7
    move-object v10, p2

    move-object p2, p1

    move-object p1, v10

    :goto_2
    check-cast p2, Ljava/lang/Integer;

    move-object v10, p2

    move-object p2, p1

    move-object p1, v10

    :goto_3
    if-eqz p1, :cond_9

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    invoke-virtual {p2, p1}, Landroid/app/NotificationManager;->cancel(I)V

    return-object v3

    :cond_8
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result p1

    iput-object v9, v0, LZb1;->f:Ljava/lang/Object;

    iput-object v9, v0, LZb1;->g:Ljava/lang/String;

    iput-object v9, v0, LZb1;->h:Landroid/app/NotificationManager;

    iput v4, v0, LZb1;->k:I

    check-cast v7, Lrb1;

    invoke-virtual {v7, p1, v6, v0}, Lrb1;->h(IZLAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_9

    :goto_4
    return-object v1

    :cond_9
    return-object v3
.end method

.method public final b(Ljava/lang/String;ZLAF;)Ljava/lang/Object;
    .locals 20

    move-object/from16 v1, p0

    move-object/from16 v0, p1

    move-object/from16 v2, p3

    instance-of v3, v2, Lac1;

    if-eqz v3, :cond_0

    move-object v3, v2

    check-cast v3, Lac1;

    iget v4, v3, Lac1;->m:I

    const/high16 v5, -0x80000000

    and-int v6, v4, v5

    if-eqz v6, :cond_0

    sub-int/2addr v4, v5

    iput v4, v3, Lac1;->m:I

    goto :goto_0

    :cond_0
    new-instance v3, Lac1;

    invoke-direct {v3, v1, v2}, Lac1;-><init>(Ldc1;LyF;)V

    :goto_0
    iget-object v2, v3, Lac1;->k:Ljava/lang/Object;

    sget-object v4, LTG;->a:LTG;

    iget v5, v3, Lac1;->m:I

    const/4 v6, 0x5

    const/4 v7, 0x4

    const/4 v8, 0x3

    const/4 v9, 0x2

    sget-object v10, LTi2;->a:LTi2;

    const/4 v11, 0x1

    if-eqz v5, :cond_6

    if-eq v5, v11, :cond_5

    if-eq v5, v9, :cond_4

    if-eq v5, v8, :cond_3

    if-eq v5, v7, :cond_2

    if-ne v5, v6, :cond_1

    :try_start_0
    invoke-static {v2}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    return-object v10

    :catch_0
    move-exception v0

    goto/16 :goto_6

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    invoke-static {v2}, Luh0;->S(Ljava/lang/Object;)V

    return-object v10

    :cond_3
    invoke-static {v2}, Luh0;->S(Ljava/lang/Object;)V

    return-object v10

    :cond_4
    iget v0, v3, Lac1;->j:I

    iget-boolean v5, v3, Lac1;->i:Z

    iget-object v12, v3, Lac1;->h:Ljava/util/List;

    check-cast v12, Ljava/util/List;

    iget-object v13, v3, Lac1;->g:Ljava/lang/String;

    iget-object v14, v3, Lac1;->f:Ldc1;

    invoke-static {v2}, Luh0;->S(Ljava/lang/Object;)V

    move-object/from16 v19, v14

    move v14, v5

    move-object/from16 v5, v19

    goto :goto_2

    :cond_5
    iget-boolean v0, v3, Lac1;->i:Z

    iget-object v5, v3, Lac1;->g:Ljava/lang/String;

    iget-object v12, v3, Lac1;->f:Ldc1;

    invoke-static {v2}, Luh0;->S(Ljava/lang/Object;)V

    move-object v14, v2

    move v2, v0

    move-object v0, v5

    move-object v5, v14

    move-object v14, v12

    goto :goto_1

    :cond_6
    invoke-static {v2}, Luh0;->S(Ljava/lang/Object;)V

    iput-object v1, v3, Lac1;->f:Ldc1;

    iput-object v0, v3, Lac1;->g:Ljava/lang/String;

    move/from16 v2, p2

    iput-boolean v2, v3, Lac1;->i:Z

    iput v11, v3, Lac1;->m:I

    iget-object v5, v1, Ldc1;->b:LPn0;

    check-cast v5, Lrb1;

    invoke-virtual {v5, v0, v3}, Lrb1;->f(Ljava/lang/String;LAF;)Ljava/lang/Object;

    move-result-object v5

    if-ne v5, v4, :cond_7

    goto/16 :goto_5

    :cond_7
    move-object v14, v1

    :goto_1
    move-object v12, v5

    check-cast v12, Ljava/util/List;

    move-object v5, v12

    check-cast v5, Ljava/util/Collection;

    invoke-interface {v5}, Ljava/util/Collection;->size()I

    move-result v5

    iget-object v13, v14, Ldc1;->b:LPn0;

    iput-object v14, v3, Lac1;->f:Ldc1;

    iput-object v0, v3, Lac1;->g:Ljava/lang/String;

    move-object v15, v12

    check-cast v15, Ljava/util/List;

    iput-object v15, v3, Lac1;->h:Ljava/util/List;

    iput-boolean v2, v3, Lac1;->i:Z

    iput v5, v3, Lac1;->j:I

    iput v9, v3, Lac1;->m:I

    check-cast v13, Lrb1;

    invoke-virtual {v13, v0, v11, v3}, Lrb1;->c(Ljava/lang/String;ZLAF;)Ljava/lang/Object;

    move-result-object v13

    if-ne v13, v4, :cond_8

    goto/16 :goto_5

    :cond_8
    move-object/from16 v19, v13

    move-object v13, v0

    move v0, v5

    move-object v5, v14

    move v14, v2

    move-object/from16 v2, v19

    :goto_2
    check-cast v2, Ljava/lang/Integer;

    if-eqz v2, :cond_d

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    const/4 v15, 0x0

    if-nez v0, :cond_a

    sget-object v0, Lta1;->a:Lta1;

    iget-object v6, v5, Ldc1;->a:LWl0;

    check-cast v6, Lcom/onesignal/core/internal/application/impl/a;

    iget-object v6, v6, Lcom/onesignal/core/internal/application/impl/a;->e:Landroid/content/Context;

    invoke-static {v6}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v6}, Lta1;->e(Landroid/content/Context;)Landroid/app/NotificationManager;

    move-result-object v0

    invoke-virtual {v0, v2}, Landroid/app/NotificationManager;->cancel(I)V

    iget-object v0, v5, Ldc1;->b:LPn0;

    iput-object v15, v3, Lac1;->f:Ldc1;

    iput-object v15, v3, Lac1;->g:Ljava/lang/String;

    iput-object v15, v3, Lac1;->h:Ljava/util/List;

    iput v8, v3, Lac1;->m:I

    move-object/from16 v16, v0

    check-cast v16, Lrb1;

    sget-object v0, LJU;->a:LAP;

    sget-object v0, LIO;->b:LIO;

    new-instance v12, LPb1;

    const/16 v18, 0x0

    const/4 v13, 0x0

    const/4 v15, 0x1

    move/from16 v17, v2

    invoke-direct/range {v12 .. v18}, LPb1;-><init>(Ljava/lang/String;ZZLrb1;ILyF;)V

    invoke-static {v0, v12, v3}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v4, :cond_9

    goto :goto_3

    :cond_9
    move-object v0, v10

    :goto_3
    if-ne v0, v4, :cond_d

    goto :goto_5

    :cond_a
    if-ne v0, v11, :cond_b

    iput-object v15, v3, Lac1;->f:Ldc1;

    iput-object v15, v3, Lac1;->g:Ljava/lang/String;

    iput-object v15, v3, Lac1;->h:Ljava/util/List;

    iput v7, v3, Lac1;->m:I

    invoke-virtual {v5, v13, v3}, Ldc1;->c(Ljava/lang/String;LAF;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v4, :cond_d

    goto :goto_5

    :cond_b
    :try_start_1
    invoke-static {v12}, Ltz;->Q0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LOn0;

    new-instance v2, Lorg/json/JSONObject;

    iget-object v7, v0, LOn0;->c:Ljava/lang/String;

    invoke-direct {v2, v7}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    new-instance v7, Lda1;

    iget-object v8, v5, Ldc1;->f:Lkp0;

    invoke-direct {v7, v2, v8}, Lda1;-><init>(Lorg/json/JSONObject;Lkp0;)V

    iput-boolean v11, v7, Lda1;->c:Z

    iget-wide v11, v0, LOn0;->d:J

    new-instance v0, Ljava/lang/Long;

    invoke-direct {v0, v11, v12}, Ljava/lang/Long;-><init>(J)V

    iput-object v0, v7, Lda1;->e:Ljava/lang/Long;

    iget-object v0, v5, Ldc1;->c:Ljp0;

    iput-object v15, v3, Lac1;->f:Ldc1;

    iput-object v15, v3, Lac1;->g:Ljava/lang/String;

    iput-object v15, v3, Lac1;->h:Ljava/util/List;

    iput v6, v3, Lac1;->m:I

    check-cast v0, Lj32;

    invoke-virtual {v0, v7, v15, v9, v3}, Lj32;->b(Lda1;LZ91$a;ILAF;)Ljava/lang/Object;

    move-result-object v0
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_0

    if-ne v0, v4, :cond_c

    goto :goto_4

    :cond_c
    move-object v0, v10

    :goto_4
    if-ne v0, v4, :cond_d

    :goto_5
    return-object v4

    :goto_6
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    :cond_d
    return-object v10
.end method

.method public final c(Ljava/lang/String;LAF;)Ljava/lang/Object;
    .locals 10

    instance-of v0, p2, Lbc1;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lbc1;

    iget v1, v0, Lbc1;->j:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lbc1;->j:I

    goto :goto_0

    :cond_0
    new-instance v0, Lbc1;

    invoke-direct {v0, p0, p2}, Lbc1;-><init>(Ldc1;LyF;)V

    :goto_0
    iget-object p2, v0, Lbc1;->h:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lbc1;->j:I

    const/4 v3, 0x1

    const/4 v4, 0x2

    if-eqz v2, :cond_3

    if-eq v2, v3, :cond_2

    if-ne v2, v4, :cond_1

    iget-object p1, v0, Lbc1;->g:Ljava/util/Iterator;

    iget-object v2, v0, Lbc1;->f:Ldc1;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_2

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object p1, v0, Lbc1;->f:Ldc1;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    iput-object p0, v0, Lbc1;->f:Ldc1;

    iput v3, v0, Lbc1;->j:I

    iget-object p2, p0, Ldc1;->b:LPn0;

    check-cast p2, Lrb1;

    invoke-virtual {p2, p1, v0}, Lrb1;->f(Ljava/lang/String;LAF;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_4

    goto :goto_4

    :cond_4
    move-object p1, p0

    :goto_1
    check-cast p2, Ljava/util/List;

    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p2

    move-object v2, p1

    move-object p1, p2

    :cond_5
    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p2

    if-eqz p2, :cond_8

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, LOn0;

    sget-object v3, Lta1;->a:Lta1;

    iget-object v5, v2, Ldc1;->a:LWl0;

    check-cast v5, Lcom/onesignal/core/internal/application/impl/a;

    iget-object v5, v5, Lcom/onesignal/core/internal/application/impl/a;->e:Landroid/content/Context;

    invoke-static {v5}, Lbz0;->n(Ljava/lang/Object;)V

    iget v6, p2, LOn0;->a:I

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v5}, Lta1;->c(Landroid/content/Context;)[Landroid/service/notification/StatusBarNotification;

    move-result-object v3

    array-length v5, v3

    const/4 v7, 0x0

    move v8, v7

    :goto_3
    if-ge v8, v5, :cond_7

    aget-object v9, v3, v8

    invoke-virtual {v9}, Landroid/service/notification/StatusBarNotification;->getId()I

    move-result v9

    if-ne v9, v6, :cond_6

    iget-object v3, v2, Ldc1;->e:LQn0;

    sget-object v5, LYb1;->GROUP_REGROUP:LYb1;

    iput-object v2, v0, Lbc1;->f:Ldc1;

    iput-object p1, v0, Lbc1;->g:Ljava/util/Iterator;

    iput v4, v0, Lbc1;->j:I

    check-cast v3, LWb1;

    invoke-virtual {v3, p2, v5, v7, v0}, LWb1;->b(LOn0;LYb1;ILAF;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_5

    :goto_4
    return-object v1

    :cond_6
    add-int/lit8 v8, v8, 0x1

    goto :goto_3

    :cond_7
    new-instance v3, Ljava/lang/StringBuilder;

    const-string v5, "restoreSummary skipped notification "

    invoke-direct {v3, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget p2, p2, LOn0;->a:I

    invoke-virtual {v3, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p2, ", not posted so its own restore handles it"

    invoke-virtual {v3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    const/4 v3, 0x0

    invoke-static {p2, v3}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_2

    :cond_8
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final d(ILAF;)Ljava/lang/Object;
    .locals 6

    instance-of v0, p2, Lcc1;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lcc1;

    iget v1, v0, Lcc1;->i:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcc1;->i:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcc1;

    invoke-direct {v0, p0, p2}, Lcc1;-><init>(Ldc1;LyF;)V

    :goto_0
    iget-object p2, v0, Lcc1;->g:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lcc1;->i:I

    sget-object v3, LTi2;->a:LTi2;

    const/4 v4, 0x2

    const/4 v5, 0x1

    if-eqz v2, :cond_3

    if-eq v2, v5, :cond_2

    if-ne v2, v4, :cond_1

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    return-object v3

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object p1, v0, Lcc1;->f:Ldc1;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    iput-object p0, v0, Lcc1;->f:Ldc1;

    iput v5, v0, Lcc1;->i:I

    iget-object p2, p0, Ldc1;->b:LPn0;

    check-cast p2, Lrb1;

    invoke-virtual {p2, p1, v0}, Lrb1;->e(ILAF;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_4

    goto :goto_2

    :cond_4
    move-object p1, p0

    :goto_1
    check-cast p2, Ljava/lang/String;

    if-eqz p2, :cond_5

    const/4 v2, 0x0

    iput-object v2, v0, Lcc1;->f:Ldc1;

    iput v4, v0, Lcc1;->i:I

    invoke-virtual {p1, p2, v5, v0}, Ldc1;->b(Ljava/lang/String;ZLAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_5

    :goto_2
    return-object v1

    :cond_5
    return-object v3
.end method
