.class public final LPe2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Llp0;
.implements Lnn0;


# instance fields
.field public final a:LDY;

.field public final b:Ljava/util/concurrent/ConcurrentHashMap;


# direct methods
.method public constructor <init>(LRe2;LDY;)V
    .locals 1

    const-string v0, "triggerModelStore"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_dynamicTriggerController"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LPe2;->a:LDY;

    new-instance p2, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {p2}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object p2, p0, LPe2;->b:Ljava/util/concurrent/ConcurrentHashMap;

    iget-object p1, p1, Lc11;->c:LF20;

    invoke-virtual {p1, p0}, LF20;->i(Ljava/lang/Object;)V

    return-void
.end method

.method public static f(Ljava/lang/Number;Ljava/lang/Number;LLe2$b;)Z
    .locals 4

    invoke-virtual {p0}, Ljava/lang/Number;->doubleValue()D

    move-result-wide v0

    invoke-virtual {p1}, Ljava/lang/Number;->doubleValue()D

    move-result-wide p0

    sget-object v2, LMe2;->a:[I

    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    move-result v3

    aget v2, v2, v3

    const/4 v3, 0x0

    packed-switch v2, :pswitch_data_0

    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p0

    :pswitch_0
    cmpl-double p2, p0, v0

    if-gtz p2, :cond_0

    cmpg-double p0, p0, v0

    if-nez p0, :cond_1

    goto :goto_0

    :pswitch_1
    cmpg-double p0, p0, v0

    if-ltz p0, :cond_0

    if-nez p0, :cond_1

    goto :goto_0

    :pswitch_2
    cmpl-double p0, p0, v0

    if-lez p0, :cond_1

    goto :goto_0

    :pswitch_3
    cmpg-double p0, p0, v0

    if-gez p0, :cond_1

    goto :goto_0

    :pswitch_4
    new-instance p0, Ljava/lang/StringBuilder;

    const-string p1, "Attempted to use an invalid operator with a numeric value: "

    invoke-direct {p0, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    const/4 p1, 0x0

    invoke-static {p0, p1}, LPS0;->b(Ljava/lang/String;Ljava/lang/Throwable;)V

    return v3

    :pswitch_5
    cmpg-double p0, p0, v0

    if-nez p0, :cond_0

    goto :goto_1

    :pswitch_6
    cmpg-double p0, p0, v0

    if-nez p0, :cond_1

    :cond_0
    :goto_0
    const/4 p0, 0x1

    return p0

    :cond_1
    :goto_1
    return v3

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static k(Ljava/lang/String;Ljava/lang/String;LLe2$b;)Z
    .locals 4

    sget-object v0, LMe2;->a:[I

    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    aget v0, v0, v1

    const/4 v1, 0x1

    if-eq v0, v1, :cond_2

    const/4 v2, 0x0

    const/4 v3, 0x2

    if-eq v0, v3, :cond_0

    new-instance p0, Ljava/lang/StringBuilder;

    const-string p1, "Attempted to use an invalid operator for a string trigger comparison: "

    invoke-direct {p0, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    const/4 p1, 0x0

    invoke-static {p0, p1}, LPS0;->b(Ljava/lang/String;Ljava/lang/Throwable;)V

    return v2

    :cond_0
    invoke-static {p0, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_1

    return v1

    :cond_1
    return v2

    :cond_2
    invoke-static {p0, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p0

    return p0
.end method


# virtual methods
.method public final a(LYs0;)Z
    .locals 20

    move-object/from16 v1, p0

    move-object/from16 v0, p1

    const-string v2, "message"

    invoke-static {v0, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v2, v0, LYs0;->c:Ljava/lang/Object;

    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    move-result v2

    const/4 v3, 0x1

    if-eqz v2, :cond_0

    move/from16 v16, v3

    goto/16 :goto_e

    :cond_0
    iget-object v0, v0, LYs0;->c:Ljava/lang/Object;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1d

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_1b

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LLe2;

    iget-object v6, v5, LLe2;->b:LLe2$a;

    sget-object v7, LLe2$a;->UNKNOWN:LLe2$a;

    if-ne v6, v7, :cond_1

    :goto_2
    move/from16 v16, v3

    const/16 p1, 0x0

    const/4 v3, 0x0

    goto/16 :goto_c

    :cond_1
    sget-object v7, LLe2$a;->CUSTOM:LLe2$a;

    if-eq v6, v7, :cond_f

    iget-object v6, v1, LPe2;->a:LDY;

    iget-object v7, v5, LLe2;->e:Ljava/lang/Object;

    if-nez v7, :cond_2

    goto :goto_2

    :cond_2
    iget-object v7, v6, LDY;->d:Ljava/util/ArrayList;

    monitor-enter v7

    :try_start_0
    iget-object v8, v5, LLe2;->e:Ljava/lang/Object;

    instance-of v8, v8, Ljava/lang/Number;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez v8, :cond_3

    monitor-exit v7

    goto :goto_2

    :cond_3
    :try_start_1
    iget-object v8, v5, LLe2;->b:LLe2$a;

    sget-object v9, LEY;->a:[I

    invoke-virtual {v8}, Ljava/lang/Enum;->ordinal()I

    move-result v8

    aget v8, v9, v8

    if-eq v8, v3, :cond_7

    const/4 v11, 0x2

    if-eq v8, v11, :cond_4

    const-wide/16 v11, 0x0

    goto :goto_4

    :cond_4
    iget-object v8, v6, LDY;->a:Lsu0;

    iget-object v11, v8, Lsu0;->b:Ljava/lang/String;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-eqz v11, :cond_5

    monitor-exit v7

    goto :goto_2

    :cond_5
    :try_start_2
    iget-object v8, v8, Lsu0;->c:Ljava/lang/Long;

    if-nez v8, :cond_6

    const-wide/32 v11, 0xf423f

    goto :goto_4

    :cond_6
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v11

    invoke-virtual {v8}, Ljava/lang/Long;->longValue()J

    move-result-wide v13

    goto :goto_3

    :catchall_0
    move-exception v0

    goto/16 :goto_9

    :cond_7
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v11

    iget-object v8, v6, LDY;->b:Lbp0;

    check-cast v8, LHR1;

    iget-object v8, v8, LHR1;->f:LyR1;

    if-eqz v8, :cond_8

    invoke-virtual {v8}, LyR1;->getStartTime()J

    move-result-wide v13

    goto :goto_3

    :cond_8
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v13

    :goto_3
    sub-long/2addr v11, v13

    :goto_4
    iget-object v8, v5, LLe2;->a:Ljava/lang/String;

    iget-object v13, v5, LLe2;->e:Ljava/lang/Object;

    check-cast v13, Ljava/lang/Number;

    invoke-static {v13}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v13}, Ljava/lang/Number;->doubleValue()D

    move-result-wide v13

    const/16 v15, 0x3e8

    move/from16 v16, v3

    const/16 p1, 0x0

    int-to-double v3, v15

    mul-double/2addr v13, v3

    double-to-long v3, v13

    long-to-double v13, v3

    const-wide/16 v17, 0x0

    long-to-double v9, v11

    iget-object v5, v5, LLe2;->d:LLe2$b;

    sget-object v15, LEY;->b:[I

    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    move-result v19

    aget v15, v15, v19

    packed-switch v15, :pswitch_data_0

    new-instance v9, Ljava/lang/StringBuilder;

    const-string v10, "Attempted to apply an invalid operator on a time-based in-app-message trigger: "

    invoke-direct {v9, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v9, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    const/4 v9, 0x0

    invoke-static {v5, v9}, LPS0;->b(Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_9
    move/from16 v5, p1

    goto :goto_6

    :pswitch_0
    invoke-static {v13, v14, v9, v10}, LDY;->a(DD)Z

    move-result v5

    if-nez v5, :cond_9

    :cond_a
    :goto_5
    move/from16 v5, v16

    goto :goto_6

    :pswitch_1
    invoke-static {v13, v14, v9, v10}, LDY;->a(DD)Z

    move-result v5

    goto :goto_6

    :pswitch_2
    cmpl-double v5, v9, v13

    if-gez v5, :cond_a

    invoke-static {v13, v14, v9, v10}, LDY;->a(DD)Z

    move-result v5

    if-eqz v5, :cond_9

    goto :goto_5

    :pswitch_3
    cmpl-double v5, v9, v13

    if-ltz v5, :cond_9

    goto :goto_5

    :pswitch_4
    cmpg-double v5, v9, v13

    if-lez v5, :cond_a

    invoke-static {v13, v14, v9, v10}, LDY;->a(DD)Z

    move-result v5

    if-eqz v5, :cond_9

    goto :goto_5

    :pswitch_5
    cmpg-double v5, v9, v13

    if-gez v5, :cond_9

    goto :goto_5

    :goto_6
    if-eqz v5, :cond_b

    iget-object v3, v6, LDY;->c:LF20;

    new-instance v4, LFY;

    invoke-direct {v4, v8}, LFY;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v4}, LF20;->a(Lkotlin/jvm/functions/Function1;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    monitor-exit v7

    :goto_7
    move/from16 v3, v16

    goto/16 :goto_c

    :cond_b
    sub-long/2addr v3, v11

    cmp-long v5, v3, v17

    if-gtz v5, :cond_d

    monitor-exit v7

    :catch_0
    :cond_c
    :goto_8
    move/from16 v3, p1

    goto/16 :goto_c

    :cond_d
    :try_start_3
    iget-object v5, v6, LDY;->d:Ljava/util/ArrayList;

    invoke-virtual {v5, v8}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v5
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    if-eqz v5, :cond_e

    monitor-exit v7

    goto :goto_8

    :cond_e
    :try_start_4
    sget-object v5, LIY;->a:LIY;

    new-instance v9, LHY;

    invoke-direct {v9, v6, v8}, LHY;-><init>(LDY;Ljava/lang/String;)V

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v9, v8, v3, v4}, LIY;->a(LHY;Ljava/lang/String;J)V

    iget-object v3, v6, LDY;->d:Ljava/util/ArrayList;

    invoke-virtual {v3, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    monitor-exit v7

    goto :goto_8

    :goto_9
    monitor-exit v7

    throw v0

    :cond_f
    move/from16 v16, v3

    const/16 p1, 0x0

    iget-object v3, v5, LLe2;->d:LLe2$b;

    iget-object v4, v1, LPe2;->b:Ljava/util/concurrent/ConcurrentHashMap;

    iget-object v6, v5, LLe2;->c:Ljava/lang/String;

    invoke-virtual {v4, v6}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    if-nez v4, :cond_10

    sget-object v4, LLe2$b;->NOT_EXISTS:LLe2$b;

    if-ne v3, v4, :cond_c

    :goto_a
    goto :goto_7

    :cond_10
    sget-object v6, LLe2$b;->EXISTS:LLe2$b;

    if-ne v3, v6, :cond_11

    goto :goto_a

    :cond_11
    sget-object v6, LLe2$b;->NOT_EXISTS:LLe2$b;

    if-ne v3, v6, :cond_12

    goto :goto_8

    :cond_12
    sget-object v6, LLe2$b;->CONTAINS:LLe2$b;

    if-ne v3, v6, :cond_13

    instance-of v3, v4, Ljava/util/Collection;

    if-eqz v3, :cond_c

    check-cast v4, Ljava/util/Collection;

    iget-object v3, v5, LLe2;->e:Ljava/lang/Object;

    invoke-interface {v4, v3}, Ljava/util/Collection;->contains(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_c

    goto :goto_a

    :cond_13
    instance-of v6, v4, Ljava/lang/String;

    if-eqz v6, :cond_14

    iget-object v7, v5, LLe2;->e:Ljava/lang/Object;

    instance-of v8, v7, Ljava/lang/String;

    if-eqz v8, :cond_14

    check-cast v7, Ljava/lang/String;

    invoke-static {v7}, Lbz0;->n(Ljava/lang/Object;)V

    move-object v8, v4

    check-cast v8, Ljava/lang/String;

    invoke-static {v7, v8, v3}, LPe2;->k(Ljava/lang/String;Ljava/lang/String;LLe2$b;)Z

    move-result v7

    if-eqz v7, :cond_14

    goto :goto_a

    :cond_14
    iget-object v7, v5, LLe2;->e:Ljava/lang/Object;

    instance-of v8, v7, Ljava/lang/Number;

    if-eqz v8, :cond_15

    instance-of v8, v4, Ljava/lang/Number;

    if-eqz v8, :cond_15

    check-cast v7, Ljava/lang/Number;

    invoke-static {v7}, Lbz0;->n(Ljava/lang/Object;)V

    move-object v8, v4

    check-cast v8, Ljava/lang/Number;

    invoke-static {v7, v8, v3}, LPe2;->f(Ljava/lang/Number;Ljava/lang/Number;LLe2$b;)Z

    move-result v7

    if-eqz v7, :cond_15

    goto :goto_a

    :cond_15
    iget-object v5, v5, LLe2;->e:Ljava/lang/Object;

    if-nez v5, :cond_16

    goto/16 :goto_8

    :cond_16
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v7, LLe2$b;->EQUAL_TO:LLe2$b;

    if-eq v3, v7, :cond_18

    sget-object v7, LLe2$b;->NOT_EQUAL_TO:LLe2$b;

    if-ne v3, v7, :cond_17

    goto :goto_b

    :cond_17
    if-eqz v6, :cond_c

    instance-of v6, v5, Ljava/lang/Number;

    if-eqz v6, :cond_c

    check-cast v5, Ljava/lang/Number;

    check-cast v4, Ljava/lang/String;

    :try_start_5
    invoke-static {v4}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    move-result-wide v6
    :try_end_5
    .catch Ljava/lang/NumberFormatException; {:try_start_5 .. :try_end_5} :catch_0

    invoke-virtual {v5}, Ljava/lang/Number;->doubleValue()D

    move-result-wide v4

    invoke-static {v4, v5}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v4

    invoke-static {v6, v7}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v5

    invoke-static {v4, v5, v3}, LPe2;->f(Ljava/lang/Number;Ljava/lang/Number;LLe2$b;)Z

    move-result v3

    goto :goto_c

    :cond_18
    :goto_b
    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v6

    instance-of v7, v4, Ljava/lang/Number;

    if-eqz v7, :cond_19

    new-instance v6, Ljava/text/DecimalFormat;

    const-string v7, "0.#"

    invoke-direct {v6, v7}, Ljava/text/DecimalFormat;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v4}, Ljava/text/Format;->format(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v6

    const-string v4, "format(...)"

    invoke-static {v6, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    :cond_19
    invoke-static {v5, v6, v3}, LPe2;->k(Ljava/lang/String;Ljava/lang/String;LLe2$b;)Z

    move-result v3

    :goto_c
    if-nez v3, :cond_1a

    move/from16 v4, p1

    goto :goto_d

    :cond_1a
    move/from16 v3, v16

    goto/16 :goto_1

    :cond_1b
    move/from16 v16, v3

    move/from16 v4, v16

    :goto_d
    if-eqz v4, :cond_1c

    :goto_e
    return v16

    :cond_1c
    move/from16 v3, v16

    goto/16 :goto_0

    :cond_1d
    const/16 p1, 0x0

    return p1

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final b(LYs0;Ljava/util/Collection;)Z
    .locals 5

    const-string v0, "message"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "triggersKeys"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p1, LYs0;->c:Ljava/lang/Object;

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    invoke-interface {p2}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :cond_1
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_5

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_3
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_2

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LLe2;

    iget-object v4, v3, LLe2;->c:Ljava/lang/String;

    invoke-static {v0, v4}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_4

    iget-object v3, v3, LLe2;->a:Ljava/lang/String;

    invoke-static {v0, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_3

    :cond_4
    const/4 p1, 0x1

    return p1

    :cond_5
    :goto_0
    const/4 p1, 0x0

    return p1
.end method

.method public final c(LT01;Ljava/lang/String;)V
    .locals 3

    const-string v0, "args"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "tag"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p1, LT01;->a:LQ01;

    check-cast p1, LQe2;

    invoke-virtual {p1}, LQe2;->getKey()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1}, LQe2;->getValue()Ljava/lang/Object;

    move-result-object v0

    iget-object v1, p0, LPe2;->b:Ljava/util/concurrent/ConcurrentHashMap;

    monitor-enter v1

    :try_start_0
    iget-object v2, p0, LPe2;->b:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v2, p2, v0}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v1

    iget-object p2, p0, LPe2;->a:LDY;

    iget-object p2, p2, LDY;->c:LF20;

    new-instance v0, LOe2;

    invoke-direct {v0, p1}, LOe2;-><init>(LQe2;)V

    invoke-virtual {p2, v0}, LF20;->a(Lkotlin/jvm/functions/Function1;)V

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v1

    throw p1
.end method

.method public final e(LYs0;)Z
    .locals 3

    iget-object p1, p1, LYs0;->c:Ljava/lang/Object;

    if-eqz p1, :cond_4

    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LLe2;

    iget-object v1, v1, LLe2;->b:LLe2$a;

    sget-object v2, LLe2$a;->CUSTOM:LLe2$a;

    if-eq v1, v2, :cond_4

    sget-object v2, LLe2$a;->UNKNOWN:LLe2$a;

    if-ne v1, v2, :cond_2

    goto :goto_0

    :cond_3
    const/4 p1, 0x1

    return p1

    :cond_4
    :goto_0
    const/4 p1, 0x0

    return p1
.end method

.method public final g(LQ01;Ljava/lang/String;)V
    .locals 3

    check-cast p1, LQe2;

    const-string v0, "model"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "tag"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, LQe2;->getKey()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1}, LQe2;->getValue()Ljava/lang/Object;

    move-result-object v0

    iget-object v1, p0, LPe2;->b:Ljava/util/concurrent/ConcurrentHashMap;

    monitor-enter v1

    :try_start_0
    iget-object v2, p0, LPe2;->b:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v2, p2, v0}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v1

    iget-object p2, p0, LPe2;->a:LDY;

    iget-object p2, p2, LDY;->c:LF20;

    new-instance v0, LNe2;

    invoke-direct {v0, p1}, LNe2;-><init>(LQe2;)V

    invoke-virtual {p2, v0}, LF20;->a(Lkotlin/jvm/functions/Function1;)V

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v1

    throw p1
.end method

.method public final h(LQ01;Ljava/lang/String;)V
    .locals 1

    check-cast p1, LQe2;

    const-string v0, "model"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "tag"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, LQe2;->getKey()Ljava/lang/String;

    move-result-object p1

    iget-object p2, p0, LPe2;->b:Ljava/util/concurrent/ConcurrentHashMap;

    monitor-enter p2

    :try_start_0
    iget-object v0, p0, LPe2;->b:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v0, p1}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p2

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p2

    throw p1
.end method

.method public final i(Ljava/lang/Object;)V
    .locals 1

    check-cast p1, Lmp0;

    iget-object v0, p0, LPe2;->a:LDY;

    iget-object v0, v0, LDY;->c:LF20;

    invoke-virtual {v0, p1}, LF20;->i(Ljava/lang/Object;)V

    return-void
.end method
