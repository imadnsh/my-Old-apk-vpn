.class public final Lbh1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lao0;
.implements Lep0;
.implements LZo0;


# instance fields
.field public final a:LMm0;

.field public final b:Lco0;

.field public final c:Lbo0;

.field public final d:LZn0;

.field public final e:LpD;

.field public final f:LLq0;

.field public final g:Lip0;

.field public final h:Lnm0;

.field public i:Ljava/util/Set;


# direct methods
.method public constructor <init>(Lbp0;LMm0;Lco0;Lbo0;LZn0;LpD;LLq0;Lip0;Lnm0;Lkp0;)V
    .locals 1

    const-string v0, "_session"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_influenceManager"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_outcomeEventsCache"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_outcomeEventsPreferences"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_outcomeEventsBackend"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_configModelStore"

    invoke-static {p6, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_identityModelStore"

    invoke-static {p7, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_subscriptionManager"

    invoke-static {p8, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_deviceService"

    invoke-static {p9, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_time"

    invoke-static {p10, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lbh1;->a:LMm0;

    iput-object p3, p0, Lbh1;->b:Lco0;

    iput-object p4, p0, Lbh1;->c:Lbo0;

    iput-object p5, p0, Lbh1;->d:LZn0;

    iput-object p6, p0, Lbh1;->e:LpD;

    iput-object p7, p0, Lbh1;->f:LLq0;

    iput-object p8, p0, Lbh1;->g:Lip0;

    iput-object p9, p0, Lbh1;->h:Lnm0;

    new-instance p2, Ljava/util/LinkedHashSet;

    invoke-direct {p2}, Ljava/util/LinkedHashSet;-><init>()V

    iput-object p2, p0, Lbh1;->i:Ljava/util/Set;

    check-cast p4, Lch1;

    iget-object p2, p4, Lch1;->a:LCo0;

    const-string p3, "PREFS_OS_UNATTRIBUTED_UNIQUE_OUTCOME_EVENTS_SENT"

    check-cast p2, Llr1;

    invoke-virtual {p2, p3}, Llr1;->d(Ljava/lang/String;)Ljava/util/Set;

    move-result-object p2

    if-eqz p2, :cond_0

    check-cast p2, Ljava/lang/Iterable;

    invoke-static {p2}, Ltz;->x1(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object p2

    goto :goto_0

    :cond_0
    new-instance p2, Ljava/util/LinkedHashSet;

    invoke-direct {p2}, Ljava/util/LinkedHashSet;-><init>()V

    :goto_0
    iput-object p2, p0, Lbh1;->i:Ljava/util/Set;

    check-cast p1, LHR1;

    invoke-virtual {p1, p0}, LHR1;->i(Ljava/lang/Object;)V

    return-void
.end method

.method public static final a(Lbh1;LAF;)Ljava/lang/Object;
    .locals 5

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    instance-of v0, p1, LYg1;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, LYg1;

    iget v1, v0, LYg1;->j:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LYg1;->j:I

    goto :goto_0

    :cond_0
    new-instance v0, LYg1;

    invoke-direct {v0, p0, p1}, LYg1;-><init>(Lbh1;LyF;)V

    :goto_0
    iget-object p1, v0, LYg1;->h:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LYg1;->j:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eqz v2, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p0, v0, LYg1;->g:Ljava/util/Iterator;

    iget-object v2, v0, LYg1;->f:Lbh1;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_2

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    iget-object p0, v0, LYg1;->f:Lbh1;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lbh1;->b:Lco0;

    iput-object p0, v0, LYg1;->f:Lbh1;

    iput v4, v0, LYg1;->j:I

    check-cast p1, Loh1;

    invoke-virtual {p1, v0}, Loh1;->d(LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_4

    goto :goto_3

    :cond_4
    :goto_1
    check-cast p1, Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    move-object v2, p0

    move-object p0, p1

    :cond_5
    :goto_2
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result p1

    if-eqz p1, :cond_6

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LQg1;

    iput-object v2, v0, LYg1;->f:Lbh1;

    iput-object p0, v0, LYg1;->g:Ljava/util/Iterator;

    iput v3, v0, LYg1;->j:I

    invoke-virtual {v2, p1, v0}, Lbh1;->g(LQg1;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_5

    :goto_3
    return-object v1

    :cond_6
    sget-object p0, LTi2;->a:LTi2;

    return-object p0
.end method


# virtual methods
.method public final b(Ljava/lang/String;Ljava/util/ArrayList;LAF;)Ljava/lang/Object;
    .locals 4

    instance-of v0, p3, LUg1;

    if-eqz v0, :cond_0

    move-object v0, p3

    check-cast v0, LUg1;

    iget v1, v0, LUg1;->h:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LUg1;->h:I

    goto :goto_0

    :cond_0
    new-instance v0, LUg1;

    invoke-direct {v0, p0, p3}, LUg1;-><init>(Lbh1;LyF;)V

    :goto_0
    iget-object p3, v0, LUg1;->f:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LUg1;->h:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    iput v3, v0, LUg1;->h:I

    iget-object p3, p0, Lbh1;->b:Lco0;

    check-cast p3, Loh1;

    invoke-virtual {p3, p1, p2, v0}, Loh1;->e(Ljava/lang/String;Ljava/util/List;LAF;)Ljava/lang/Object;

    move-result-object p3

    if-ne p3, v1, :cond_3

    return-object v1

    :cond_3
    :goto_1
    check-cast p3, Ljava/util/List;

    check-cast p3, Ljava/util/Collection;

    invoke-interface {p3}, Ljava/util/Collection;->isEmpty()Z

    move-result p1

    if-eqz p1, :cond_4

    const/4 p1, 0x0

    return-object p1

    :cond_4
    return-object p3
.end method

.method public final c(LQg1;LAF;)Ljava/lang/Object;
    .locals 9

    iget-object v0, p0, Lbh1;->e:LpD;

    invoke-virtual {v0}, LmV1;->a()LQ01;

    move-result-object v0

    check-cast v0, LoD;

    invoke-virtual {v0}, LoD;->getAppId()Ljava/lang/String;

    move-result-object v2

    iget-object v0, p0, Lbh1;->g:Lip0;

    check-cast v0, Lw22;

    iget-object v0, v0, Lw22;->e:Lq22;

    invoke-virtual {v0}, Lq22;->a()LGo0;

    move-result-object v0

    check-cast v0, Li22;

    invoke-virtual {v0}, Li22;->a()Ljava/lang/String;

    move-result-object v4

    sget-object v0, LC22;->Companion:LC22$a;

    iget-object v1, p0, Lbh1;->h:Lnm0;

    check-cast v1, LgT;

    invoke-virtual {v1}, LgT;->a()Llm0;

    move-result-object v1

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v1}, LC22$a;->a(Llm0;)LC22;

    move-result-object v0

    invoke-virtual {v0}, LC22;->a()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4}, Ljava/lang/String;->length()I

    move-result v0

    if-eqz v0, :cond_3

    invoke-virtual {v5}, Ljava/lang/String;->length()I

    move-result v0

    if-eqz v0, :cond_3

    sget-object v0, LPg1;->g:LPg1$a;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1}, LPg1$a;->a(LQg1;)LPg1;

    move-result-object v7

    iget-object p1, v7, LPg1;->a:Lpv0;

    sget-object v0, LTg1;->a:[I

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    aget p1, v0, p1

    const/4 v0, 0x1

    if-eq p1, v0, :cond_1

    const/4 v0, 0x2

    if-eq p1, v0, :cond_0

    const/4 p1, 0x0

    :goto_0
    move-object v6, p1

    goto :goto_1

    :cond_0
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    goto :goto_0

    :cond_1
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    goto :goto_0

    :goto_1
    iget-object p1, p0, Lbh1;->f:LLq0;

    invoke-virtual {p1}, LmV1;->a()LQ01;

    move-result-object p1

    check-cast p1, LKq0;

    invoke-virtual {p1}, LKq0;->getOnesignalId()Ljava/lang/String;

    move-result-object v3

    iget-object p1, p0, Lbh1;->d:LZn0;

    move-object v1, p1

    check-cast v1, LSg1;

    move-object v8, p2

    invoke-virtual/range {v1 .. v8}, LSg1;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;LPg1;LAF;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    if-ne p1, p2, :cond_2

    return-object p1

    :cond_2
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :cond_3
    new-instance v0, Lcom/onesignal/common/exceptions/BackendException;

    const/4 v4, 0x6

    const/4 v5, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    invoke-direct/range {v0 .. v5}, Lcom/onesignal/common/exceptions/BackendException;-><init>(ILjava/lang/String;Ljava/lang/Integer;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    throw v0
.end method

.method public final d(Ljava/lang/String;FJLjava/util/List;LAF;)Ljava/lang/Object;
    .locals 19

    move-object/from16 v1, p0

    move-object/from16 v0, p6

    instance-of v2, v0, LWg1;

    if-eqz v2, :cond_0

    move-object v2, v0

    check-cast v2, LWg1;

    iget v3, v2, LWg1;->l:I

    const/high16 v4, -0x80000000

    and-int v5, v3, v4

    if-eqz v5, :cond_0

    sub-int/2addr v3, v4

    iput v3, v2, LWg1;->l:I

    goto :goto_0

    :cond_0
    new-instance v2, LWg1;

    invoke-direct {v2, v1, v0}, LWg1;-><init>(Lbh1;LyF;)V

    :goto_0
    iget-object v0, v2, LWg1;->j:Ljava/lang/Object;

    sget-object v3, LTG;->a:LTG;

    iget v4, v2, LWg1;->l:I

    const/4 v5, 0x1

    const/4 v6, 0x3

    const/4 v7, 0x2

    const/4 v8, 0x0

    if-eqz v4, :cond_4

    if-eq v4, v5, :cond_3

    if-eq v4, v7, :cond_2

    if-ne v4, v6, :cond_1

    goto :goto_1

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    :goto_1
    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_a

    :cond_3
    iget-wide v9, v2, LWg1;->i:J

    iget-object v4, v2, LWg1;->h:LQg1;

    iget-object v11, v2, LWg1;->g:Ljava/lang/String;

    iget-object v12, v2, LWg1;->f:Lbh1;

    :try_start_0
    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Lcom/onesignal/common/exceptions/BackendException; {:try_start_0 .. :try_end_0} :catch_0

    goto/16 :goto_3

    :catch_0
    move-exception v0

    move-object v5, v12

    move-object v12, v11

    goto/16 :goto_7

    :cond_4
    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v9

    const/16 v0, 0x3e8

    int-to-long v11, v0

    div-long/2addr v9, v11

    invoke-interface/range {p5 .. p5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    const/4 v4, 0x0

    move-object v11, v8

    move-object v12, v11

    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v13

    if-eqz v13, :cond_f

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Liv0;

    iget-object v14, v13, Liv0;->a:Lpv0;

    sget-object v15, LTg1;->a:[I

    invoke-virtual {v14}, Ljava/lang/Enum;->ordinal()I

    move-result v14

    aget v14, v15, v14

    if-eq v14, v5, :cond_b

    if-eq v14, v7, :cond_7

    if-eq v14, v6, :cond_6

    const/4 v15, 0x4

    if-eq v14, v15, :cond_5

    goto :goto_2

    :cond_5
    new-instance v14, Ljava/lang/StringBuilder;

    const-string v15, "OutcomeEventsController.sendAndCreateOutcomeEvent: Outcomes disabled for channel: "

    invoke-direct {v14, v15}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v13, v13, Liv0;->b:Ljv0;

    invoke-virtual {v14, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v13

    invoke-static {v13}, LPS0;->f(Ljava/lang/String;)V

    goto :goto_2

    :cond_6
    move v4, v5

    goto :goto_2

    :cond_7
    if-nez v12, :cond_8

    new-instance v12, Lqh1;

    invoke-direct {v12, v8, v8, v6, v8}, Lqh1;-><init>(Lorg/json/JSONArray;Lorg/json/JSONArray;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    :cond_8
    iget-object v14, v13, Liv0;->b:Ljv0;

    sget-object v15, LTg1;->b:[I

    invoke-virtual {v14}, Ljava/lang/Enum;->ordinal()I

    move-result v14

    aget v14, v15, v14

    if-eq v14, v5, :cond_a

    if-eq v14, v7, :cond_9

    goto :goto_2

    :cond_9
    iget-object v13, v13, Liv0;->c:Lorg/json/JSONArray;

    iput-object v13, v12, Lqh1;->a:Lorg/json/JSONArray;

    goto :goto_2

    :cond_a
    iget-object v13, v13, Liv0;->c:Lorg/json/JSONArray;

    iput-object v13, v12, Lqh1;->b:Lorg/json/JSONArray;

    goto :goto_2

    :cond_b
    if-nez v11, :cond_c

    new-instance v11, Lqh1;

    invoke-direct {v11, v8, v8, v6, v8}, Lqh1;-><init>(Lorg/json/JSONArray;Lorg/json/JSONArray;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    :cond_c
    iget-object v14, v13, Liv0;->b:Ljv0;

    sget-object v15, LTg1;->b:[I

    invoke-virtual {v14}, Ljava/lang/Enum;->ordinal()I

    move-result v14

    aget v14, v15, v14

    if-eq v14, v5, :cond_e

    if-eq v14, v7, :cond_d

    goto :goto_2

    :cond_d
    iget-object v13, v13, Liv0;->c:Lorg/json/JSONArray;

    iput-object v13, v11, Lqh1;->a:Lorg/json/JSONArray;

    goto :goto_2

    :cond_e
    iget-object v13, v13, Liv0;->c:Lorg/json/JSONArray;

    iput-object v13, v11, Lqh1;->b:Lorg/json/JSONArray;

    goto :goto_2

    :cond_f
    if-nez v11, :cond_10

    if-nez v12, :cond_10

    if-nez v4, :cond_10

    const-string v0, "OutcomeEventsController.sendAndCreateOutcomeEvent: Outcomes disabled for all channels"

    invoke-static {v0}, LPS0;->f(Ljava/lang/String;)V

    return-object v8

    :cond_10
    new-instance v13, Lph1;

    invoke-direct {v13, v11, v12}, Lph1;-><init>(Lqh1;Lqh1;)V

    new-instance v11, LQg1;

    const-wide/16 v17, 0x0

    move-object/from16 v12, p1

    move/from16 v14, p2

    move-wide/from16 v15, p3

    invoke-direct/range {v11 .. v18}, LQg1;-><init>(Ljava/lang/String;Lph1;FJJ)V

    :try_start_1
    iput-object v1, v2, LWg1;->f:Lbh1;
    :try_end_1
    .catch Lcom/onesignal/common/exceptions/BackendException; {:try_start_1 .. :try_end_1} :catch_2

    move-object/from16 v12, p1

    :try_start_2
    iput-object v12, v2, LWg1;->g:Ljava/lang/String;

    iput-object v11, v2, LWg1;->h:LQg1;

    iput-wide v9, v2, LWg1;->i:J

    iput v5, v2, LWg1;->l:I

    invoke-virtual {v1, v11, v2}, Lbh1;->c(LQg1;LAF;)Ljava/lang/Object;

    move-result-object v0
    :try_end_2
    .catch Lcom/onesignal/common/exceptions/BackendException; {:try_start_2 .. :try_end_2} :catch_1

    if-ne v0, v3, :cond_11

    goto/16 :goto_9

    :cond_11
    move-object v4, v11

    move-object v11, v12

    move-object v12, v1

    :goto_3
    :try_start_3
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v0, v4, LQg1;->b:Lph1;

    if-eqz v0, :cond_13

    iget-object v13, v0, Lph1;->a:Lqh1;

    if-nez v13, :cond_12

    iget-object v0, v0, Lph1;->b:Lqh1;

    if-nez v0, :cond_12

    goto :goto_4

    :cond_12
    new-instance v0, LVg1;

    invoke-direct {v0, v12, v4, v8}, LVg1;-><init>(Lbh1;LQg1;LyF;)V

    invoke-static {v0, v5}, LLV1;->h0(Lkotlin/jvm/functions/Function1;Z)V

    goto :goto_5

    :cond_13
    :goto_4
    iget-object v0, v12, Lbh1;->c:Lbo0;

    iget-object v5, v12, Lbh1;->i:Ljava/util/Set;

    check-cast v0, Lch1;

    iget-object v0, v0, Lch1;->a:LCo0;

    const-string v13, "PREFS_OS_UNATTRIBUTED_UNIQUE_OUTCOME_EVENTS_SENT"

    check-cast v0, Llr1;

    invoke-virtual {v0, v13, v5}, Llr1;->g(Ljava/lang/String;Ljava/util/Set;)V

    :goto_5
    sget-object v0, LPg1;->g:LPg1$a;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v4}, LPg1$a;->a(LQg1;)LPg1;

    move-result-object v0
    :try_end_3
    .catch Lcom/onesignal/common/exceptions/BackendException; {:try_start_3 .. :try_end_3} :catch_0

    return-object v0

    :catch_1
    move-exception v0

    :goto_6
    move-object v5, v1

    move-object v4, v11

    goto :goto_7

    :catch_2
    move-exception v0

    move-object/from16 v12, p1

    goto :goto_6

    :goto_7
    sget-object v11, Lt81;->a:Lt81;

    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v11, v0, Lcom/onesignal/common/exceptions/BackendException;->a:I

    invoke-static {v11}, Lt81;->a(I)Lt81$a;

    move-result-object v13

    const-string v14, " failed with status code: "

    const-string v15, " and response: "

    const-string v6, "OutcomeEventsController.sendAndCreateOutcomeEvent: Sending outcome with name: "

    invoke-static {v6, v12, v14, v11, v15}, Lvk;->q(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    iget-object v0, v0, Lcom/onesignal/common/exceptions/BackendException;->b:Ljava/lang/String;

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    sget-object v6, Lt81$a;->RETRYABLE:Lt81$a;

    if-ne v13, v6, :cond_15

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, " Outcome event was cached and will be reattempted on app cold start"

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v8}, LPS0;->c(Ljava/lang/String;Ljava/lang/Throwable;)V

    iput-wide v9, v4, LQg1;->e:J

    iget-object v0, v5, Lbh1;->b:Lco0;

    iput-object v8, v2, LWg1;->f:Lbh1;

    iput-object v8, v2, LWg1;->g:Ljava/lang/String;

    iput-object v8, v2, LWg1;->h:LQg1;

    iput v7, v2, LWg1;->l:I

    check-cast v0, Loh1;

    sget-object v5, LJU;->a:LAP;

    sget-object v5, LIO;->b:LIO;

    new-instance v6, Lmh1;

    invoke-direct {v6, v4, v0, v8}, Lmh1;-><init>(LQg1;Loh1;LyF;)V

    invoke-static {v5, v6, v2}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object v0

    sget-object v2, LTG;->a:LTG;

    if-ne v0, v2, :cond_14

    goto :goto_8

    :cond_14
    sget-object v0, LTi2;->a:LTi2;

    :goto_8
    if-ne v0, v3, :cond_16

    goto :goto_9

    :cond_15
    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, " Outcome event will be omitted!"

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v8}, LPS0;->g(Ljava/lang/String;Ljava/lang/Throwable;)V

    iget-object v0, v5, Lbh1;->b:Lco0;

    iput-object v8, v2, LWg1;->f:Lbh1;

    iput-object v8, v2, LWg1;->g:Ljava/lang/String;

    iput-object v8, v2, LWg1;->h:LQg1;

    const/4 v5, 0x3

    iput v5, v2, LWg1;->l:I

    check-cast v0, Loh1;

    invoke-virtual {v0, v4, v2}, Loh1;->c(LQg1;LAF;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v3, :cond_16

    :goto_9
    return-object v3

    :cond_16
    :goto_a
    return-object v8
.end method

.method public final e(J)V
    .locals 0

    return-void
.end method

.method public final f()V
    .locals 0

    return-void
.end method

.method public final g(LQg1;LAF;)Ljava/lang/Object;
    .locals 10

    instance-of v0, p2, LXg1;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, LXg1;

    iget v1, v0, LXg1;->j:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LXg1;->j:I

    goto :goto_0

    :cond_0
    new-instance v0, LXg1;

    invoke-direct {v0, p0, p2}, LXg1;-><init>(Lbh1;LyF;)V

    :goto_0
    iget-object p2, v0, LXg1;->h:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LXg1;->j:I

    const/4 v3, 0x3

    const/4 v4, 0x1

    const/4 v5, 0x2

    if-eqz v2, :cond_4

    if-eq v2, v4, :cond_3

    if-eq v2, v5, :cond_2

    if-ne v2, v3, :cond_1

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_4

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object p1, v0, LXg1;->g:LQg1;

    iget-object v2, v0, LXg1;->f:Lbh1;

    :try_start_0
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Lcom/onesignal/common/exceptions/BackendException; {:try_start_0 .. :try_end_0} :catch_0

    goto/16 :goto_4

    :catch_0
    move-exception p2

    goto :goto_2

    :cond_3
    iget-object p1, v0, LXg1;->g:LQg1;

    iget-object v2, v0, LXg1;->f:Lbh1;

    :try_start_1
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_1
    .catch Lcom/onesignal/common/exceptions/BackendException; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_1

    :cond_4
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    :try_start_2
    iput-object p0, v0, LXg1;->f:Lbh1;

    iput-object p1, v0, LXg1;->g:LQg1;

    iput v4, v0, LXg1;->j:I

    invoke-virtual {p0, p1, v0}, Lbh1;->c(LQg1;LAF;)Ljava/lang/Object;

    move-result-object p2
    :try_end_2
    .catch Lcom/onesignal/common/exceptions/BackendException; {:try_start_2 .. :try_end_2} :catch_1

    if-ne p2, v1, :cond_5

    goto/16 :goto_3

    :cond_5
    move-object v2, p0

    :goto_1
    :try_start_3
    iget-object p2, v2, Lbh1;->b:Lco0;

    iput-object v2, v0, LXg1;->f:Lbh1;

    iput-object p1, v0, LXg1;->g:LQg1;

    iput v5, v0, LXg1;->j:I

    check-cast p2, Loh1;

    invoke-virtual {p2, p1, v0}, Loh1;->c(LQg1;LAF;)Ljava/lang/Object;

    move-result-object p1
    :try_end_3
    .catch Lcom/onesignal/common/exceptions/BackendException; {:try_start_3 .. :try_end_3} :catch_0

    if-ne p1, v1, :cond_7

    goto :goto_3

    :catch_1
    move-exception p2

    move-object v2, p0

    :goto_2
    sget-object v4, Lt81;->a:Lt81;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v4, p2, Lcom/onesignal/common/exceptions/BackendException;->a:I

    invoke-static {v4}, Lt81;->a(I)Lt81$a;

    move-result-object v5

    new-instance v6, Ljava/lang/StringBuilder;

    const-string v7, "OutcomeEventsController.sendSavedOutcomeEvent: Sending outcome with name: "

    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v7, p1, LQg1;->a:Ljava/lang/String;

    const-string v8, " failed with status code: "

    const-string v9, " and response: "

    invoke-static {v4, v7, v8, v9, v6}, Lvk;->s(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    iget-object p2, p2, Lcom/onesignal/common/exceptions/BackendException;->b:Ljava/lang/String;

    invoke-virtual {v6, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    sget-object v4, Lt81$a;->RETRYABLE:Lt81$a;

    const/4 v6, 0x0

    if-ne v5, v4, :cond_6

    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, " Outcome event was cached and will be reattempted on app cold start"

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1, v6}, LPS0;->c(Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_4

    :cond_6
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, " Outcome event will be omitted!"

    invoke-virtual {v4, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-static {p2, v6}, LPS0;->g(Ljava/lang/String;Ljava/lang/Throwable;)V

    iget-object p2, v2, Lbh1;->b:Lco0;

    iput-object v6, v0, LXg1;->f:Lbh1;

    iput-object v6, v0, LXg1;->g:LQg1;

    iput v3, v0, LXg1;->j:I

    check-cast p2, Loh1;

    invoke-virtual {p2, p1, v0}, Loh1;->c(LQg1;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_7

    :goto_3
    return-object v1

    :cond_7
    :goto_4
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final h(Ljava/lang/String;Ljava/util/ArrayList;LAF;)Ljava/lang/Object;
    .locals 12

    instance-of v0, p3, LZg1;

    if-eqz v0, :cond_0

    move-object v0, p3

    check-cast v0, LZg1;

    iget v1, v0, LZg1;->k:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LZg1;->k:I

    :goto_0
    move-object v7, v0

    goto :goto_1

    :cond_0
    new-instance v0, LZg1;

    invoke-direct {v0, p0, p3}, LZg1;-><init>(Lbh1;LyF;)V

    goto :goto_0

    :goto_1
    iget-object p3, v7, LZg1;->i:Ljava/lang/Object;

    sget-object v0, LTG;->a:LTG;

    iget v1, v7, LZg1;->k:I

    const-string v2, "\n                    "

    const-string v3, "\n                    Outcome name: "

    const/4 v4, 0x3

    const/4 v5, 0x1

    const/4 v6, 0x2

    const/4 v8, 0x0

    if-eqz v1, :cond_4

    if-eq v1, v5, :cond_3

    if-eq v1, v6, :cond_2

    if-ne v1, v4, :cond_1

    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    return-object p3

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    return-object p3

    :cond_3
    iget-object p1, v7, LZg1;->h:Ljava/util/ArrayList;

    iget-object p2, v7, LZg1;->g:Ljava/lang/String;

    iget-object v1, v7, LZg1;->f:Lbh1;

    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    move v11, v6

    move-object v6, p1

    move-object p1, p2

    move-object p2, p3

    move p3, v11

    goto/16 :goto_4

    :cond_4
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    move p3, v6

    invoke-static {p2}, Ltz;->v1(Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object v6

    invoke-virtual {p2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :cond_5
    :goto_2
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_6

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Liv0;

    iget-object v9, v1, Liv0;->a:Lpv0;

    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v10, Lpv0;->DISABLED:Lpv0;

    if-ne v9, v10, :cond_5

    new-instance v9, Ljava/lang/StringBuilder;

    const-string v10, "OutcomeEventsController.removeDisabledInfluences: Outcomes disabled for channel: "

    invoke-direct {v9, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v10, v1, Liv0;->b:Ljv0;

    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v9

    invoke-static {v9, v8}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-virtual {v6, v1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_6
    invoke-virtual {v6}, Ljava/util/ArrayList;->isEmpty()Z

    move-result p2

    if-eqz p2, :cond_7

    const-string p1, "OutcomeEventsController.sendUniqueOutcomeEvent: Unique Outcome disabled for current session"

    invoke-static {p1, v8}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-object v8

    :cond_7
    invoke-virtual {v6}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :cond_8
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_d

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Liv0;

    iget-object v1, v1, Liv0;->a:Lpv0;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v9, Lpv0;->DIRECT:Lpv0;

    if-ne v1, v9, :cond_9

    goto :goto_3

    :cond_9
    sget-object v9, Lpv0;->INDIRECT:Lpv0;

    if-ne v1, v9, :cond_8

    :goto_3
    iput-object p0, v7, LZg1;->f:Lbh1;

    iput-object p1, v7, LZg1;->g:Ljava/lang/String;

    iput-object v6, v7, LZg1;->h:Ljava/util/ArrayList;

    iput v5, v7, LZg1;->k:I

    invoke-virtual {p0, p1, v6, v7}, Lbh1;->b(Ljava/lang/String;Ljava/util/ArrayList;LAF;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v0, :cond_a

    goto/16 :goto_5

    :cond_a
    move-object v1, p0

    :goto_4
    check-cast p2, Ljava/util/List;

    if-nez p2, :cond_b

    new-instance p2, Ljava/lang/StringBuilder;

    const-string p3, "\n                    Measure endpoint will not send because unique outcome already sent for:\n                    SessionInfluences: "

    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Ly12;->e0(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1, v8}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-object v8

    :cond_b
    iput-object v8, v7, LZg1;->f:Lbh1;

    iput-object v8, v7, LZg1;->g:Ljava/lang/String;

    iput-object v8, v7, LZg1;->h:Ljava/util/ArrayList;

    iput p3, v7, LZg1;->k:I

    const/4 v3, 0x0

    const-wide/16 v4, 0x0

    move-object v2, p1

    move-object v6, p2

    invoke-virtual/range {v1 .. v7}, Lbh1;->d(Ljava/lang/String;FJLjava/util/List;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_c

    goto :goto_5

    :cond_c
    return-object p1

    :cond_d
    iget-object p2, p0, Lbh1;->i:Ljava/util/Set;

    invoke-interface {p2, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_e

    new-instance p2, Ljava/lang/StringBuilder;

    const-string p3, "\n                    Measure endpoint will not send because unique outcome already sent for:\n                    Session: "

    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    sget-object p3, Lpv0;->UNATTRIBUTED:Lpv0;

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Ly12;->e0(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1, v8}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-object v8

    :cond_e
    iget-object p2, p0, Lbh1;->i:Ljava/util/Set;

    invoke-interface {p2, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    iput v4, v7, LZg1;->k:I

    const/4 v3, 0x0

    const-wide/16 v4, 0x0

    move-object v1, p0

    move-object v2, p1

    invoke-virtual/range {v1 .. v7}, Lbh1;->d(Ljava/lang/String;FJLjava/util/List;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_f

    :goto_5
    return-object v0

    :cond_f
    return-object p1
.end method

.method public final q()V
    .locals 3

    const-string v0, "OutcomeEventsController.sessionStarted: Cleaning outcomes for new session"

    const/4 v1, 0x0

    invoke-static {v0, v1}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    new-instance v0, Ljava/util/LinkedHashSet;

    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    iput-object v0, p0, Lbh1;->i:Ljava/util/Set;

    iget-object v1, p0, Lbh1;->c:Lbo0;

    check-cast v1, Lch1;

    iget-object v1, v1, Lch1;->a:LCo0;

    const-string v2, "PREFS_OS_UNATTRIBUTED_UNIQUE_OUTCOME_EVENTS_SENT"

    check-cast v1, Llr1;

    invoke-virtual {v1, v2, v0}, Llr1;->g(Ljava/lang/String;Ljava/util/Set;)V

    return-void
.end method

.method public final start()V
    .locals 2

    new-instance v0, Lah1;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lah1;-><init>(Lbh1;LyF;)V

    const/4 v1, 0x1

    invoke-static {v0, v1}, LLV1;->h0(Lkotlin/jvm/functions/Function1;Z)V

    return-void
.end method
