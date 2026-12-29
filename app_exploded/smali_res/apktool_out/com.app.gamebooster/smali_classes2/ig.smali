.class public final Lig;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:Ljava/lang/Object;

.field public b:Ljava/lang/Object;

.field public c:Ljava/lang/Object;

.field public d:Ljava/lang/Object;

.field public e:Ljava/lang/Object;

.field public f:Ljava/lang/Object;

.field public g:Ljava/lang/Object;

.field public h:Ljava/lang/Object;


# direct methods
.method public static a(Lig;LKx2;)V
    .locals 20

    move-object/from16 v1, p0

    const-string v2, "time="

    const-string v3, ""

    :try_start_0
    new-instance v5, Lqy2;

    invoke-direct {v5}, Lqy2;-><init>()V

    invoke-interface/range {p1 .. p1}, LKx2;->o()Ljava/util/TreeMap;

    move-result-object v6

    invoke-interface/range {p1 .. p1}, LKx2;->m()[Lry2;

    move-result-object v7

    invoke-interface/range {p1 .. p1}, LKx2;->b()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v5, v0}, Lqy2;->f(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :try_start_1
    invoke-interface/range {p1 .. p1}, LKx2;->b()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/net/InetAddress;->getByName(Ljava/lang/String;)Ljava/net/InetAddress;

    move-result-object v0
    :try_end_1
    .catch Ljava/net/UnknownHostException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    goto/16 :goto_d

    :catch_1
    move-exception v0

    :try_start_2
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/net/InetAddress;->getHostAddress()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v5, v0}, Lqy2;->j(Ljava/lang/String;)V

    :cond_0
    invoke-interface/range {p1 .. p1}, LKx2;->c()J

    move-result-wide v8

    invoke-virtual {v5, v8, v9}, Lqy2;->b(J)V

    invoke-interface/range {p1 .. p1}, LKx2;->d()J

    move-result-wide v8

    invoke-virtual {v5, v8, v9}, Lqy2;->i(J)V

    new-instance v8, LMx2;

    invoke-direct {v8}, Ljava/lang/Object;-><init>()V

    iget-object v0, v1, Lig;->e:Ljava/lang/Object;

    check-cast v0, Landroid/content/Context;

    iget-object v9, v1, Lig;->a:Ljava/lang/Object;

    check-cast v9, Landroid/location/Location;

    invoke-static {v0, v9}, LUr2;->c(Landroid/content/Context;Landroid/location/Location;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v8, v0}, LMx2;->c(Ljava/lang/String;)V

    invoke-static {}, Lbz2;->t()Lbz2;

    move-result-object v0

    iget-object v9, v1, Lig;->e:Ljava/lang/Object;

    check-cast v9, Landroid/content/Context;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v9}, Lbz2;->x(Landroid/content/Context;)Landroid/telephony/TelephonyManager;

    move-result-object v0

    iget-object v9, v1, Lig;->e:Ljava/lang/Object;

    check-cast v9, Landroid/content/Context;

    invoke-static {v9, v0}, LSw2;->E(Landroid/content/Context;Landroid/telephony/TelephonyManager;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v8, v0}, LMx2;->e(Ljava/lang/String;)V

    iget-object v0, v1, Lig;->e:Ljava/lang/Object;

    check-cast v0, Landroid/content/Context;

    iget-object v9, v1, Lig;->a:Ljava/lang/Object;

    check-cast v9, Landroid/location/Location;

    invoke-static {v0, v9}, LUr2;->f(Landroid/content/Context;Landroid/location/Location;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v8, v0}, LMx2;->f(Ljava/lang/String;)V

    const-string v0, "\"ip\": \""
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    :try_start_3
    const-string v9, "https://edns.ip-api.com/json"

    const-wide/16 v10, 0x1000

    invoke-static {v9, v10, v11}, LRx2;->q(Ljava/lang/String;J)Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v9}, Ljava/lang/String;->isEmpty()Z

    move-result v10

    if-nez v10, :cond_1

    const-string v10, "\"dns\""

    invoke-virtual {v9, v10}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v10

    if-eqz v10, :cond_1

    invoke-virtual {v9, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v10

    if-eqz v10, :cond_1

    invoke-virtual {v9, v0}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    move-result v0

    add-int/lit8 v0, v0, 0x7

    const-string v10, "\""

    invoke-virtual {v9, v10}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    move-result v10

    invoke-virtual {v9, v0, v10}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v0
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_2

    goto :goto_3

    :catch_2
    move-exception v0

    goto :goto_2

    :cond_1
    :goto_1
    move-object v0, v3

    goto :goto_3

    :goto_2
    :try_start_4
    const-string v9, "GetDNSResolverIP"

    invoke-static {v0, v9}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;Ljava/lang/String;)V

    goto :goto_1

    :goto_3
    invoke-virtual {v8, v0}, LMx2;->g(Ljava/lang/String;)V

    iget-object v0, v1, Lig;->a:Ljava/lang/Object;

    check-cast v0, Landroid/location/Location;

    invoke-virtual {v0}, Landroid/location/Location;->getAccuracy()F

    move-result v0

    float-to-int v0, v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v8, v0}, LMx2;->b(Ljava/lang/Integer;)V

    invoke-static {v3}, LRx2;->g(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v8, v0}, LMx2;->h(Ljava/lang/String;)V

    iget-object v0, v1, Lig;->a:Ljava/lang/Object;

    check-cast v0, Landroid/location/Location;

    invoke-virtual {v0}, Landroid/location/Location;->getLatitude()D

    move-result-wide v9

    double-to-float v0, v9

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    invoke-virtual {v8, v0}, LMx2;->a(Ljava/lang/Float;)V

    iget-object v0, v1, Lig;->a:Ljava/lang/Object;

    check-cast v0, Landroid/location/Location;

    invoke-virtual {v0}, Landroid/location/Location;->getLongitude()D

    move-result-wide v9

    double-to-float v0, v9

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    invoke-virtual {v8, v0}, LMx2;->d(Ljava/lang/Float;)V

    invoke-virtual {v8}, LMx2;->i()V

    iget-object v0, v1, Lig;->e:Ljava/lang/Object;

    check-cast v0, Landroid/content/Context;

    invoke-static {v0}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v0

    invoke-virtual {v0}, LDz2;->y()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v8, v0}, LMx2;->j(Ljava/lang/String;)V

    invoke-virtual {v8}, LMx2;->k()V

    new-instance v9, LJw2;

    invoke-direct {v9}, Ljava/lang/Object;-><init>()V

    invoke-interface/range {p1 .. p1}, LKx2;->a()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v9, v0}, LJw2;->b(Ljava/lang/String;)V

    invoke-interface/range {p1 .. p1}, LKx2;->e()Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v9, v0}, LJw2;->a(Ljava/lang/Integer;)V

    invoke-interface/range {p1 .. p1}, LKx2;->h()Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/16 v10, 0x3e8

    div-int/2addr v10, v0

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v9, v0}, LJw2;->c(Ljava/lang/Integer;)V

    invoke-interface/range {p1 .. p1}, LKx2;->f()Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v9, v0}, LJw2;->d(Ljava/lang/Integer;)V

    invoke-interface/range {p1 .. p1}, LKx2;->g()Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v9, v0}, LJw2;->e(Ljava/lang/Integer;)V

    new-instance v10, Ljava/util/ArrayList;

    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    const-string v12, "|"

    if-eqz v7, :cond_6

    const/4 v0, 0x0

    :goto_4
    :try_start_5
    array-length v13, v7

    if-ge v0, v13, :cond_6

    aget-object v13, v7, v0

    if-nez v13, :cond_2

    move-object/from16 v17, v5

    move-object/from16 v18, v6

    const/16 v16, 0x0

    goto/16 :goto_8

    :cond_2
    iget-short v14, v13, Lry2;->d:S

    new-instance v15, Ljava/lang/StringBuilder;

    invoke-direct {v15}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v15, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v15, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v15}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v15

    const/16 v16, 0x0

    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v11, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-object/from16 v17, v5

    iget-wide v4, v13, Lry2;->c:J

    invoke-virtual {v11, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/4 v4, -0x1

    if-eq v14, v4, :cond_3

    const/4 v11, 0x1

    goto :goto_5

    :cond_3
    move/from16 v11, v16

    :goto_5
    invoke-virtual {v5, v11}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v11, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    if-eq v14, v4, :cond_4

    invoke-static {v14}, Ljava/lang/Short;->valueOf(S)Ljava/lang/Short;

    move-result-object v4

    goto :goto_6

    :cond_4
    move-object v4, v3

    :goto_6
    invoke-virtual {v11, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    iget-wide v14, v13, Lry2;->b:J

    const-wide/16 v18, -0x1

    cmp-long v11, v14, v18

    if-eqz v11, :cond_5

    sget-object v11, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    move-object/from16 v18, v6

    iget-wide v5, v13, Lry2;->a:J

    sub-long/2addr v14, v5

    sget-object v5, Ljava/util/concurrent/TimeUnit;->MICROSECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {v11, v14, v15, v5}, Ljava/util/concurrent/TimeUnit;->convert(JLjava/util/concurrent/TimeUnit;)J

    move-result-wide v5

    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v11, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    long-to-double v4, v5

    const-wide v13, 0x408f400000000000L    # 1000.0

    div-double/2addr v4, v13

    invoke-virtual {v11, v4, v5}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    goto :goto_7

    :cond_5
    move-object/from16 v18, v6

    :goto_7
    invoke-static {v4}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    invoke-virtual {v10, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :goto_8
    add-int/lit8 v0, v0, 0x1

    move-object/from16 v5, v17

    move-object/from16 v6, v18

    goto/16 :goto_4

    :cond_6
    move-object/from16 v17, v5

    move-object/from16 v18, v6

    const/16 v16, 0x0

    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    if-eqz v18, :cond_b

    invoke-virtual/range {v18 .. v18}, Ljava/util/AbstractMap;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_b

    invoke-virtual/range {v18 .. v18}, Ljava/util/TreeMap;->keySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :goto_9
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_b

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_0

    move-object/from16 v6, v18

    :try_start_6
    invoke-virtual {v6, v0}, Ljava/util/TreeMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    const-string v7, "\\|"

    invoke-virtual {v0, v7}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v0

    array-length v7, v0

    const/4 v15, 0x1

    if-le v7, v15, :cond_9

    aget-object v7, v0, v15

    const-string v11, "statistics"

    invoke-virtual {v7, v11}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v7

    if-nez v7, :cond_9

    aget-object v7, v0, v15

    const-string v11, "min/avg/max/mdev"

    invoke-virtual {v7, v11}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v7

    if-nez v7, :cond_9

    aget-object v7, v0, v15

    const-string v11, "bytes of data."

    invoke-virtual {v7, v11}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v7

    if-nez v7, :cond_9

    aget-object v7, v0, v15

    const-string v11, " packets transmitted, "

    invoke-virtual {v7, v11}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v7

    if-eqz v7, :cond_7

    goto :goto_a

    :cond_7
    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    aget-object v11, v0, v16

    invoke-virtual {v7, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    const/4 v15, 0x1

    aget-object v0, v0, v15

    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v11, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v7

    invoke-virtual {v11, v7}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v0, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v11

    if-eqz v11, :cond_a

    invoke-virtual {v0, v2}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    move-result v11

    const-string v13, "ms"

    invoke-virtual {v0, v13}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    move-result v13

    if-ltz v11, :cond_9

    if-gez v13, :cond_8

    goto :goto_a

    :cond_8
    add-int/lit8 v11, v11, 0x5

    invoke-virtual {v0, v11, v13}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v0

    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v11, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {v0}, Ljava/lang/Float;->valueOf(Ljava/lang/String;)Ljava/lang/Float;

    move-result-object v0

    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    goto :goto_b

    :catch_3
    move-exception v0

    goto :goto_c

    :cond_9
    :goto_a
    move-object/from16 v18, v6

    goto/16 :goto_9

    :cond_a
    :goto_b
    invoke-virtual {v4, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_3

    goto :goto_a

    :goto_c
    :try_start_7
    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    goto :goto_a

    :cond_b
    new-instance v0, Lox2;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    invoke-interface/range {p1 .. p1}, LKx2;->i()Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v0, v2}, Lox2;->b(Ljava/lang/Integer;)V

    invoke-interface/range {p1 .. p1}, LKx2;->n()Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v0, v2}, Lox2;->e(Ljava/lang/Integer;)V

    invoke-interface/range {p1 .. p1}, LKx2;->j()Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v0, v2}, Lox2;->c(Ljava/lang/Integer;)V

    invoke-static/range {v16 .. v16}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v0, v2}, Lox2;->a(Ljava/lang/Integer;)V

    invoke-interface/range {p1 .. p1}, LKx2;->k()Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v0, v2}, Lox2;->d(Ljava/lang/Integer;)V

    move-object/from16 v2, v17

    invoke-virtual {v2, v8}, Lqy2;->e(LMx2;)V

    invoke-virtual {v2, v9}, Lqy2;->c(LJw2;)V

    invoke-virtual {v2, v10}, Lqy2;->g(Ljava/util/ArrayList;)V

    invoke-virtual {v2, v4}, Lqy2;->k(Ljava/util/ArrayList;)V

    invoke-virtual {v2, v0}, Lqy2;->d(Lox2;)V

    invoke-interface/range {p1 .. p1}, LKx2;->p()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Lqy2;->l(Ljava/lang/String;)V

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "JSON -> "

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    new-instance v3, LTi0;

    invoke-direct {v3}, LTi0;-><init>()V

    invoke-virtual {v3, v2}, LTi0;->j(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    iget-object v0, v1, Lig;->e:Ljava/lang/Object;

    check-cast v0, Landroid/content/Context;

    move/from16 v3, v16

    invoke-virtual {v1, v0, v2, v3}, Lig;->b(Landroid/content/Context;Lqy2;I)V
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_0

    goto :goto_e

    :goto_d
    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    const/4 v15, 0x1

    invoke-virtual {v1, v15}, Lig;->c(Z)V

    :goto_e
    return-void
.end method

.method public static d(Landroid/content/Context;Ljava/lang/String;)Z
    .locals 7

    const-string v0, "/loga"

    const-string v1, "AkamaiTest::SendBackupToLogA:responseCode -> "

    const-string v2, "AkamaiTest::SendBackupToLogA: Prepared data -> "

    const-string v3, "AkamaiTest:SendBackupToLogA: URL -> "

    const-string v4, "AkamaiTest::SendBackupToLogA - START"

    invoke-static {v4}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    const/4 v4, 0x0

    const/4 v5, 0x0

    :try_start_0
    invoke-static {p0}, Ldr2;->a(Landroid/content/Context;)Lxw2;

    move-result-object v6

    iget-object v6, v6, Lxw2;->p:Ljava/lang/String;

    invoke-static {p0}, Lwx2;->c(Landroid/content/Context;)Ljava/lang/String;

    move-result-object p0

    if-eqz p0, :cond_0

    move-object v6, p0

    :cond_0
    new-instance p0, Ljava/lang/StringBuilder;

    invoke-direct {p0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    new-instance p0, Ljava/net/URL;

    invoke-virtual {v6, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    move-result-object p0

    check-cast p0, Ljava/net/HttpURLConnection;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :try_start_1
    const-string v0, "POST"

    invoke-virtual {p0, v0}, Ljava/net/HttpURLConnection;->setRequestMethod(Ljava/lang/String;)V

    const-string v0, "Content-Type"

    const-string v3, "application/json"

    invoke-virtual {p0, v0, v3}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {p0, v4}, Ljava/net/HttpURLConnection;->setChunkedStreamingMode(I)V

    const/4 v0, 0x1

    invoke-virtual {p0, v0}, Ljava/net/URLConnection;->setDoOutput(Z)V

    invoke-virtual {p0, v0}, Ljava/net/URLConnection;->setDoInput(Z)V

    const v3, 0xea60

    invoke-virtual {p0, v3}, Ljava/net/URLConnection;->setConnectTimeout(I)V

    invoke-virtual {p0, v3}, Ljava/net/URLConnection;->setReadTimeout(I)V

    new-instance v3, Ljava/io/DataOutputStream;

    invoke-virtual {p0}, Ljava/net/URLConnection;->getOutputStream()Ljava/io/OutputStream;

    move-result-object v5

    invoke-direct {v3, v5}, Ljava/io/DataOutputStream;-><init>(Ljava/io/OutputStream;)V

    const-string v5, "\\\\u"

    const-string v6, "\\u"

    invoke-virtual {p1, v5, v6}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object p1

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    invoke-virtual {v3, p1}, Ljava/io/DataOutputStream;->writeBytes(Ljava/lang/String;)V

    invoke-virtual {v3}, Ljava/io/DataOutputStream;->flush()V

    invoke-virtual {v3}, Ljava/io/OutputStream;->close()V

    invoke-virtual {p0}, Ljava/net/HttpURLConnection;->getResponseCode()I

    move-result p1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    const/16 v1, 0xc8

    if-ne p1, v1, :cond_1

    move v4, v0

    :cond_1
    invoke-virtual {p0}, Ljava/net/HttpURLConnection;->disconnect()V

    return v4

    :catchall_0
    move-exception p1

    move-object v5, p0

    goto :goto_1

    :catch_0
    move-exception p1

    move-object v5, p0

    goto :goto_0

    :catchall_1
    move-exception p1

    goto :goto_1

    :catch_1
    move-exception p1

    :goto_0
    :try_start_2
    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    if-eqz v5, :cond_2

    invoke-virtual {v5}, Ljava/net/HttpURLConnection;->disconnect()V

    :cond_2
    return v4

    :goto_1
    if-eqz v5, :cond_3

    invoke-virtual {v5}, Ljava/net/HttpURLConnection;->disconnect()V

    :cond_3
    throw p1
.end method


# virtual methods
.method public b(Landroid/content/Context;Lqy2;I)V
    .locals 27

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    const-string v0, "/loga"

    const-string v5, ":"

    const-string v6, "AkamaiTest::SendToLogA:Retry:"

    const-string v7, "|"

    const-string v8, "AkamaiTest:SendToLogA: URL -> "

    const-string v9, "AkamaiTest::SendToLogA - START"

    invoke-static {v9}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    new-instance v9, Lorg/json/JSONObject;

    invoke-direct {v9}, Lorg/json/JSONObject;-><init>()V

    iput-object v2, v1, Lig;->e:Ljava/lang/Object;

    const/4 v10, 0x1

    const/4 v11, 0x0

    const/4 v13, 0x0

    :try_start_0
    invoke-static {v2}, Ldr2;->a(Landroid/content/Context;)Lxw2;

    move-result-object v14

    iget-object v14, v14, Lxw2;->p:Ljava/lang/String;

    invoke-static {v2}, Lwx2;->c(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v15

    if-eqz v15, :cond_0

    move-object v14, v15

    :cond_0
    new-instance v15, Ljava/lang/StringBuilder;

    invoke-direct {v15, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v15, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v15, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v15}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-static {v8}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    new-instance v8, Ljava/net/URL;

    invoke-virtual {v14, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v8, v0}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    invoke-virtual {v8}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    move-result-object v0

    move-object v8, v0

    check-cast v8, Ljava/net/HttpURLConnection;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_13
    .catchall {:try_start_0 .. :try_end_0} :catchall_3

    :try_start_1
    const-string v0, "POST"

    invoke-virtual {v8, v0}, Ljava/net/HttpURLConnection;->setRequestMethod(Ljava/lang/String;)V

    const-string v0, "Content-Type"

    const-string v14, "application/json"

    invoke-virtual {v8, v0, v14}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v8, v11}, Ljava/net/HttpURLConnection;->setChunkedStreamingMode(I)V

    invoke-virtual {v8, v10}, Ljava/net/URLConnection;->setDoOutput(Z)V

    invoke-virtual {v8, v10}, Ljava/net/URLConnection;->setDoInput(Z)V

    const v0, 0xea60

    invoke-virtual {v8, v0}, Ljava/net/URLConnection;->setConnectTimeout(I)V

    invoke-virtual {v8, v0}, Ljava/net/URLConnection;->setReadTimeout(I)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_11
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    :try_start_2
    iget-object v0, v1, Lig;->a:Ljava/lang/Object;

    check-cast v0, Landroid/location/Location;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_12
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    if-nez v0, :cond_3

    :try_start_3
    filled-new-array {v13}, [Landroid/location/Location;

    move-result-object v0

    iget-object v14, v1, Lig;->g:Ljava/lang/Object;

    check-cast v14, Ltx2;

    new-instance v15, LDh2;

    invoke-direct {v15, v0}, LDh2;-><init>(Ljava/lang/Object;)V

    invoke-interface {v14, v15}, Ltx2;->b(LDh2;)V

    move v14, v11

    :goto_0
    const/16 v15, 0x8

    if-ge v14, v15, :cond_2

    aget-object v15, v0, v11

    if-eqz v15, :cond_1

    goto :goto_1

    :cond_1
    const-wide/16 v15, 0x3e8

    invoke-static/range {v15 .. v16}, LSw2;->m(J)V

    add-int/lit8 v14, v14, 0x1

    goto :goto_0

    :catchall_0
    move-exception v0

    move-object v13, v8

    goto/16 :goto_1b

    :catch_0
    move-exception v0

    move-object/from16 v4, p2

    move-object v3, v6

    move-object v13, v8

    move/from16 v16, v10

    const/4 v12, -0x1

    move-object v6, v5

    move/from16 v5, p3

    goto/16 :goto_16

    :cond_2
    :goto_1
    aget-object v0, v0, v11

    iput-object v0, v1, Lig;->a:Ljava/lang/Object;
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :cond_3
    :try_start_4
    invoke-static {}, LSw2;->y()Ljava/lang/String;

    move-result-object v0
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_11
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    :try_start_5
    iget-object v14, v1, Lig;->a:Ljava/lang/Object;

    check-cast v14, Landroid/location/Location;
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_12
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    :try_start_6
    invoke-static {v2, v14}, LUr2;->f(Landroid/content/Context;Landroid/location/Location;)Ljava/lang/String;

    move-result-object v14
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_11
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    :try_start_7
    iget-object v15, v1, Lig;->a:Ljava/lang/Object;

    check-cast v15, Landroid/location/Location;
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_12
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    :try_start_8
    invoke-static {v2, v15}, LUr2;->c(Landroid/content/Context;Landroid/location/Location;)Ljava/lang/String;

    move-result-object v15
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_11
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    move/from16 v16, v10

    :try_start_9
    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    sget-object v12, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    invoke-virtual {v10, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sget-object v12, Landroid/os/Build;->MODEL:Ljava/lang/String;

    invoke-virtual {v10, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v2}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v12

    invoke-static {v2}, Lxy2;->h(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v13

    invoke-static {v2}, LRx2;->b(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v11

    invoke-static {}, Lbz2;->t()Lbz2;

    move-result-object v18
    :try_end_9
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_10
    .catchall {:try_start_9 .. :try_end_9} :catchall_2

    :try_start_a
    invoke-virtual/range {v18 .. v18}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_a
    .catch Ljava/lang/Exception; {:try_start_a .. :try_end_a} :catch_f
    .catchall {:try_start_a .. :try_end_a} :catchall_2

    move-object/from16 v18, v8

    :try_start_b
    invoke-static {v2}, Lbz2;->A(Landroid/content/Context;)Landroid/telephony/TelephonyManager;

    move-result-object v8
    :try_end_b
    .catch Ljava/lang/Exception; {:try_start_b .. :try_end_b} :catch_e
    .catchall {:try_start_b .. :try_end_b} :catchall_1

    move-object/from16 v19, v5

    const-string v5, ""

    if-eqz v8, :cond_4

    :try_start_c
    invoke-virtual {v8}, Landroid/telephony/TelephonyManager;->getSimOperator()Ljava/lang/String;

    move-result-object v20

    invoke-virtual {v8}, Landroid/telephony/TelephonyManager;->getNetworkOperator()Ljava/lang/String;

    move-result-object v21

    invoke-static {v2, v8}, Lxy2;->a(Landroid/content/Context;Landroid/telephony/TelephonyManager;)Ljava/lang/String;

    move-result-object v22

    invoke-static {v2, v8}, LSw2;->E(Landroid/content/Context;Landroid/telephony/TelephonyManager;)Ljava/lang/String;

    move-result-object v23
    :try_end_c
    .catch Ljava/lang/Exception; {:try_start_c .. :try_end_c} :catch_1
    .catchall {:try_start_c .. :try_end_c} :catchall_1

    move-object/from16 v4, v20

    move-object/from16 v20, v8

    move-object v8, v4

    move-object/from16 v4, v21

    move-object/from16 v21, v6

    move-object/from16 v6, v22

    move-object/from16 v22, v7

    move-object/from16 v7, v23

    :goto_2
    move-object/from16 v23, v12

    goto :goto_5

    :catchall_1
    move-exception v0

    :goto_3
    move-object/from16 v13, v18

    goto/16 :goto_1b

    :catch_1
    move-exception v0

    move-object/from16 v4, p2

    move/from16 v5, p3

    move-object v3, v6

    move-object/from16 v13, v18

    move-object/from16 v6, v19

    :goto_4
    const/4 v12, -0x1

    goto/16 :goto_16

    :cond_4
    move-object v4, v5

    move-object/from16 v21, v6

    move-object/from16 v22, v7

    move-object/from16 v20, v8

    move-object v6, v4

    move-object v7, v6

    move-object v8, v7

    goto :goto_2

    :goto_5
    :try_start_d
    invoke-virtual/range {v20 .. v20}, Landroid/telephony/TelephonyManager;->getCellLocation()Landroid/telephony/CellLocation;

    move-result-object v12
    :try_end_d
    .catch Ljava/lang/Exception; {:try_start_d .. :try_end_d} :catch_2
    .catchall {:try_start_d .. :try_end_d} :catchall_1

    move-object/from16 v20, v10

    :try_start_e
    instance-of v10, v12, Landroid/telephony/gsm/GsmCellLocation;

    if-eqz v10, :cond_5

    check-cast v12, Landroid/telephony/gsm/GsmCellLocation;
    :try_end_e
    .catch Ljava/lang/Exception; {:try_start_e .. :try_end_e} :catch_3
    .catchall {:try_start_e .. :try_end_e} :catchall_1

    goto :goto_6

    :catch_2
    move-object/from16 v20, v10

    :catch_3
    :cond_5
    const/4 v12, 0x0

    :goto_6
    if-eqz v12, :cond_6

    :try_start_f
    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    move-object/from16 v24, v12

    invoke-virtual/range {v24 .. v24}, Landroid/telephony/gsm/GsmCellLocation;->getCid()I

    move-result v12

    invoke-virtual {v10, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v10

    new-instance v12, Ljava/lang/StringBuilder;

    invoke-direct {v12}, Ljava/lang/StringBuilder;-><init>()V

    move-object/from16 v17, v10

    invoke-virtual/range {v24 .. v24}, Landroid/telephony/gsm/GsmCellLocation;->getLac()I

    move-result v10

    invoke-virtual {v12, v10}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v12, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v10

    new-instance v12, Ljava/lang/StringBuilder;

    invoke-direct {v12}, Ljava/lang/StringBuilder;-><init>()V

    move-object/from16 v25, v10

    invoke-virtual/range {v24 .. v24}, Landroid/telephony/gsm/GsmCellLocation;->getPsc()I

    move-result v10

    invoke-virtual {v12, v10}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v12, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5
    :try_end_f
    .catch Ljava/lang/Exception; {:try_start_f .. :try_end_f} :catch_4
    .catchall {:try_start_f .. :try_end_f} :catchall_1

    move-object v12, v5

    move-object/from16 v5, v17

    move-object/from16 v10, v25

    :goto_7
    move-object/from16 v24, v7

    goto :goto_9

    :catch_4
    move-exception v0

    :goto_8
    move-object/from16 v4, p2

    move/from16 v5, p3

    move-object/from16 v13, v18

    move-object/from16 v6, v19

    move-object/from16 v3, v21

    goto :goto_4

    :cond_6
    const/4 v5, 0x0

    const/4 v10, 0x0

    const/4 v12, 0x0

    goto :goto_7

    :goto_9
    :try_start_10
    invoke-static {v2}, Lxy2;->g(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v7

    invoke-static {v2}, Lxy2;->c(Landroid/content/Context;)Ljava/util/HashMap;

    move-result-object v17

    invoke-static {v2}, LSw2;->Q(Landroid/content/Context;)Ljava/lang/Boolean;

    move-result-object v25
    :try_end_10
    .catch Ljava/lang/Exception; {:try_start_10 .. :try_end_10} :catch_b
    .catchall {:try_start_10 .. :try_end_10} :catchall_1

    if-eqz v25, :cond_7

    :try_start_11
    const-string v3, "Charging"

    invoke-virtual/range {v25 .. v25}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    invoke-virtual {v9, v3, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;
    :try_end_11
    .catch Ljava/lang/Exception; {:try_start_11 .. :try_end_11} :catch_5
    .catchall {:try_start_11 .. :try_end_11} :catchall_1

    goto :goto_a

    :catch_5
    move-exception v0

    move-object/from16 v2, p1

    goto :goto_8

    :cond_7
    :goto_a
    :try_start_12
    iget-object v2, v1, Lig;->a:Ljava/lang/Object;

    check-cast v2, Landroid/location/Location;
    :try_end_12
    .catch Ljava/lang/Exception; {:try_start_12 .. :try_end_12} :catch_d
    .catchall {:try_start_12 .. :try_end_12} :catchall_1

    if-eqz v2, :cond_8

    :try_start_13
    const-string v3, "Lat"

    move-object/from16 v25, v11

    move-object/from16 v26, v12

    invoke-virtual {v2}, Landroid/location/Location;->getLatitude()D

    move-result-wide v11

    invoke-virtual {v9, v3, v11, v12}, Lorg/json/JSONObject;->put(Ljava/lang/String;D)Lorg/json/JSONObject;

    const-string v2, "Lon"

    iget-object v3, v1, Lig;->a:Ljava/lang/Object;

    check-cast v3, Landroid/location/Location;

    invoke-virtual {v3}, Landroid/location/Location;->getLongitude()D

    move-result-wide v11

    invoke-virtual {v9, v2, v11, v12}, Lorg/json/JSONObject;->put(Ljava/lang/String;D)Lorg/json/JSONObject;

    const-string v2, "Acc"

    iget-object v3, v1, Lig;->a:Ljava/lang/Object;

    check-cast v3, Landroid/location/Location;

    invoke-virtual {v3}, Landroid/location/Location;->getAccuracy()F

    move-result v3

    float-to-double v11, v3

    invoke-virtual {v9, v2, v11, v12}, Lorg/json/JSONObject;->put(Ljava/lang/String;D)Lorg/json/JSONObject;

    goto :goto_b

    :cond_8
    move-object/from16 v25, v11

    move-object/from16 v26, v12

    :goto_b
    if-eqz v14, :cond_9

    invoke-virtual {v14}, Ljava/lang/String;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_9

    const-string v2, "CountryCodeL"

    invoke-virtual {v9, v2, v14}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_9
    if-eqz v15, :cond_a

    invoke-virtual {v15}, Ljava/lang/String;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_a

    const-string v2, "CityName"

    invoke-virtual {v9, v2, v15}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_a
    if-eqz v0, :cond_b

    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_b

    const-string v2, "OS"

    invoke-virtual {v9, v2, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_b
    if-eqz v4, :cond_c

    invoke-virtual {v4}, Ljava/lang/String;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_c

    const-string v0, "NetworkOperator"

    invoke-virtual {v9, v0, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_c
    if-eqz v8, :cond_d

    invoke-virtual {v8}, Ljava/lang/String;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_d

    const-string v0, "SimOperator"

    invoke-virtual {v9, v0, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_d
    if-eqz v6, :cond_e

    invoke-virtual {v6}, Ljava/lang/String;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_e

    const-string v0, "CellularType"

    invoke-virtual {v9, v0, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_e
    if-eqz v13, :cond_f

    invoke-virtual {v13}, Ljava/lang/String;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_f

    const-string v0, "RSSI"

    invoke-virtual {v9, v0, v13}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_f
    if-eqz v5, :cond_10

    invoke-virtual {v5}, Ljava/lang/String;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_10

    const-string v0, "CID"

    invoke-virtual {v9, v0, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_10
    if-eqz v10, :cond_11

    invoke-virtual {v10}, Ljava/lang/String;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_11

    const-string v0, "LAC"

    invoke-virtual {v9, v0, v10}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_11
    if-eqz v26, :cond_12

    invoke-virtual/range {v26 .. v26}, Ljava/lang/String;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_12

    const-string v0, "PSC"

    move-object/from16 v5, v26

    invoke-virtual {v9, v0, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_13
    .catch Ljava/lang/Exception; {:try_start_13 .. :try_end_13} :catch_5
    .catchall {:try_start_13 .. :try_end_13} :catchall_1

    :cond_12
    :try_start_14
    invoke-static/range {p1 .. p1}, LRx2;->M(Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object v0
    :try_end_14
    .catch Ljava/lang/Exception; {:try_start_14 .. :try_end_14} :catch_c
    .catchall {:try_start_14 .. :try_end_14} :catchall_1

    if-eqz v0, :cond_13

    :try_start_15
    const-string v2, "LinkSpeed"

    invoke-virtual {v9, v2, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_13
    if-eqz v17, :cond_14

    invoke-virtual/range {v17 .. v17}, Ljava/util/HashMap;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_14

    invoke-virtual/range {v17 .. v17}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_c
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_14

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/Map$Entry;

    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v9, v3, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto :goto_c

    :cond_14
    if-eqz v7, :cond_15

    invoke-virtual {v7}, Ljava/lang/String;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_15

    const-string v0, "SignalStrengthString"

    invoke-virtual {v9, v0, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_15
    .catch Ljava/lang/Exception; {:try_start_15 .. :try_end_15} :catch_5
    .catchall {:try_start_15 .. :try_end_15} :catchall_1

    :cond_15
    :try_start_16
    invoke-virtual/range {v25 .. v25}, Ljava/lang/String;->isEmpty()Z

    move-result v0
    :try_end_16
    .catch Ljava/lang/Exception; {:try_start_16 .. :try_end_16} :catch_c
    .catchall {:try_start_16 .. :try_end_16} :catchall_1

    if-nez v0, :cond_16

    :try_start_17
    const-string v0, "BSSID"

    move-object/from16 v2, v25

    invoke-virtual {v9, v0, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_17
    .catch Ljava/lang/Exception; {:try_start_17 .. :try_end_17} :catch_5
    .catchall {:try_start_17 .. :try_end_17} :catchall_1

    :cond_16
    move-object/from16 v2, p1

    :try_start_18
    invoke-static {v2, v14}, LSy2;->b(Landroid/content/Context;Ljava/lang/String;)Z

    move-result v0
    :try_end_18
    .catch Ljava/lang/Exception; {:try_start_18 .. :try_end_18} :catch_b
    .catchall {:try_start_18 .. :try_end_18} :catchall_1

    if-eqz v0, :cond_17

    :try_start_19
    const-string v0, "NONE"
    :try_end_19
    .catch Ljava/lang/Exception; {:try_start_19 .. :try_end_19} :catch_4
    .catchall {:try_start_19 .. :try_end_19} :catchall_1

    goto :goto_d

    :cond_17
    :try_start_1a
    invoke-static {v2}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v0

    invoke-virtual {v0}, LDz2;->y()Ljava/lang/String;

    move-result-object v0

    :goto_d
    new-instance v3, LTi0;

    invoke-direct {v3}, LTi0;-><init>()V
    :try_end_1a
    .catch Ljava/lang/Exception; {:try_start_1a .. :try_end_1a} :catch_b
    .catchall {:try_start_1a .. :try_end_1a} :catchall_1

    move-object/from16 v4, p2

    :try_start_1b
    invoke-virtual {v3, v4}, LTi0;->j(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    const-string v5, "ActiveConnection"

    move-object/from16 v6, v24

    invoke-virtual {v9, v5, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v5, "DeviceInfo"

    move-object/from16 v6, v20

    invoke-virtual {v9, v5, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v5, "PackageName"

    move-object/from16 v6, v23

    invoke-virtual {v9, v5, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v5, "TestResult"

    invoke-static {v3}, Lqs2;->c(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v9, v5, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v3, "UniqueID"

    invoke-virtual {v9, v3, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v0, "Version"

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "4.2.299|"

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {v2}, Lxy2;->i(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v9, v0, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v0, "OSVersion"

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-object/from16 v5, v22

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sget-object v5, Landroid/os/Build$VERSION;->RELEASE:Ljava/lang/String;

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v9, v0, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v0, "Retry"

    invoke-static/range {p3 .. p3}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v9, v0, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    new-instance v0, Ljava/io/DataOutputStream;

    invoke-virtual/range {v18 .. v18}, Ljava/net/URLConnection;->getOutputStream()Ljava/io/OutputStream;

    move-result-object v3

    invoke-direct {v0, v3}, Ljava/io/DataOutputStream;-><init>(Ljava/io/OutputStream;)V

    invoke-virtual {v9}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v3

    const-string v5, "\\\\u"

    const-string v6, "\\u"

    invoke-virtual {v3, v5, v6}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object v3

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "AkamaiTest:: -> SendToLogA: Prepared data -> "

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    invoke-virtual {v0, v3}, Ljava/io/DataOutputStream;->writeBytes(Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/io/DataOutputStream;->flush()V

    invoke-virtual {v0}, Ljava/io/OutputStream;->close()V

    invoke-virtual/range {v18 .. v18}, Ljava/net/HttpURLConnection;->getResponseCode()I

    move-result v12
    :try_end_1b
    .catch Ljava/lang/Exception; {:try_start_1b .. :try_end_1b} :catch_a
    .catchall {:try_start_1b .. :try_end_1b} :catchall_1

    :try_start_1c
    invoke-virtual/range {v18 .. v18}, Ljava/net/HttpURLConnection;->getResponseMessage()Ljava/lang/String;

    move-result-object v0

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "AkamaiTest::SendToLogA:Response:"

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V
    :try_end_1c
    .catch Ljava/lang/Exception; {:try_start_1c .. :try_end_1c} :catch_9
    .catchall {:try_start_1c .. :try_end_1c} :catchall_1

    move-object/from16 v3, v21

    :try_start_1d
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
    :try_end_1d
    .catch Ljava/lang/Exception; {:try_start_1d .. :try_end_1d} :catch_8
    .catchall {:try_start_1d .. :try_end_1d} :catchall_1

    move/from16 v5, p3

    :try_start_1e
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;
    :try_end_1e
    .catch Ljava/lang/Exception; {:try_start_1e .. :try_end_1e} :catch_7
    .catchall {:try_start_1e .. :try_end_1e} :catchall_1

    move-object/from16 v6, v19

    :try_start_1f
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    invoke-virtual {v4}, Lqy2;->a()Ljava/util/List;

    move-result-object v0

    if-eqz v0, :cond_18

    invoke-virtual {v4}, Lqy2;->a()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->size()I

    goto :goto_f

    :catch_6
    move-exception v0

    :goto_e
    move-object/from16 v13, v18

    goto/16 :goto_16

    :cond_18
    :goto_f
    invoke-virtual {v4}, Lqy2;->h()Ljava/util/List;

    move-result-object v0

    if-eqz v0, :cond_19

    invoke-virtual {v4}, Lqy2;->h()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->size()I

    :cond_19
    const/4 v7, 0x0

    invoke-virtual {v1, v7}, Lig;->c(Z)V
    :try_end_1f
    .catch Ljava/lang/Exception; {:try_start_1f .. :try_end_1f} :catch_6
    .catchall {:try_start_1f .. :try_end_1f} :catchall_1

    invoke-virtual/range {v18 .. v18}, Ljava/net/HttpURLConnection;->disconnect()V

    goto/16 :goto_17

    :catch_7
    move-exception v0

    :goto_10
    move-object/from16 v6, v19

    goto :goto_e

    :catch_8
    move-exception v0

    move/from16 v5, p3

    goto :goto_10

    :catch_9
    move-exception v0

    move/from16 v5, p3

    move-object/from16 v6, v19

    move-object/from16 v3, v21

    goto :goto_e

    :catch_a
    move-exception v0

    :goto_11
    move/from16 v5, p3

    move-object/from16 v6, v19

    move-object/from16 v3, v21

    :goto_12
    move-object/from16 v13, v18

    goto/16 :goto_4

    :catch_b
    move-exception v0

    :goto_13
    move-object/from16 v4, p2

    goto :goto_11

    :catch_c
    move-exception v0

    move-object/from16 v2, p1

    goto :goto_13

    :catch_d
    move-exception v0

    move-object/from16 v2, p1

    move-object/from16 v4, p2

    goto :goto_11

    :catch_e
    move-exception v0

    :goto_14
    move-object/from16 v4, p2

    move-object v3, v6

    goto :goto_15

    :catch_f
    move-exception v0

    move-object/from16 v18, v8

    goto :goto_14

    :catchall_2
    move-exception v0

    move-object/from16 v18, v8

    goto/16 :goto_3

    :catch_10
    move-exception v0

    move-object/from16 v4, p2

    move-object v3, v6

    move-object/from16 v18, v8

    :goto_15
    move-object v6, v5

    move/from16 v5, p3

    goto :goto_12

    :catch_11
    move-exception v0

    move-object/from16 v4, p2

    move-object v3, v6

    move-object/from16 v18, v8

    move/from16 v16, v10

    goto :goto_15

    :catch_12
    move-exception v0

    move-object/from16 v4, p2

    move-object v3, v6

    move-object/from16 v18, v8

    move/from16 v16, v10

    goto :goto_15

    :catchall_3
    move-exception v0

    const/4 v13, 0x0

    goto/16 :goto_1b

    :catch_13
    move-exception v0

    move-object/from16 v4, p2

    move-object v3, v6

    move/from16 v16, v10

    move-object v6, v5

    move/from16 v5, p3

    const/4 v12, -0x1

    const/4 v13, 0x0

    :goto_16
    :try_start_20
    const-string v7, "AkamaiTest::SendToLogA: %d"

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    filled-new-array {v8}, [Ljava/lang/Object;

    move-result-object v8

    invoke-static {v0, v7, v8}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)V
    :try_end_20
    .catchall {:try_start_20 .. :try_end_20} :catchall_4

    if-eqz v13, :cond_1a

    invoke-virtual {v13}, Ljava/net/HttpURLConnection;->disconnect()V

    :cond_1a
    :goto_17
    const/4 v0, 0x3

    const/16 v7, 0xc8

    if-eq v12, v7, :cond_1b

    if-ge v5, v0, :cond_1b

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    add-int/lit8 v3, v5, 0x1

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    invoke-virtual {v1, v2, v4, v3}, Lig;->b(Landroid/content/Context;Lqy2;I)V

    goto :goto_1a

    :cond_1b
    if-eq v12, v7, :cond_1c

    if-ne v5, v0, :cond_1c

    iget-object v0, v1, Lig;->a:Ljava/lang/Object;

    check-cast v0, Landroid/location/Location;

    if-eqz v0, :cond_1c

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v3, "! AkamaiTest::BACKUP! -> "

    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v9}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    :try_start_21
    const-string v0, "Backup"

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3

    invoke-virtual {v9, v0, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    new-instance v0, LGw2;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3

    iput-wide v3, v0, LGw2;->b:J

    const-string v3, "logA"

    iput-object v3, v0, LGw2;->c:Ljava/lang/String;

    invoke-virtual {v9}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v3

    iput-object v3, v0, LGw2;->d:Ljava/lang/String;

    invoke-static {v2}, Lcom/speedchecker/android/sdk/Room/AppDatabase;->d(Landroid/content/Context;)Lcom/speedchecker/android/sdk/Room/AppDatabase;

    move-result-object v2

    invoke-virtual {v2}, Lcom/speedchecker/android/sdk/Room/AppDatabase;->c()LXx2;

    move-result-object v2

    filled-new-array {v0}, [LGw2;

    move-result-object v0

    invoke-virtual {v2, v0}, LXx2;->n([LGw2;)V
    :try_end_21
    .catch Ljava/lang/Exception; {:try_start_21 .. :try_end_21} :catch_14

    :goto_18
    const/4 v7, 0x0

    goto :goto_19

    :catch_14
    move-exception v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    goto :goto_18

    :goto_19
    invoke-virtual {v1, v7}, Lig;->c(Z)V

    :cond_1c
    :goto_1a
    return-void

    :catchall_4
    move-exception v0

    :goto_1b
    if-eqz v13, :cond_1d

    invoke-virtual {v13}, Ljava/net/HttpURLConnection;->disconnect()V

    :cond_1d
    throw v0
.end method

.method public c(Z)V
    .locals 1

    iget-object v0, p0, Lig;->g:Ljava/lang/Object;

    check-cast v0, Ltx2;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Ltx2;->a()V

    :cond_0
    iget-object v0, p0, Lig;->f:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Thread;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    :cond_1
    iget-object v0, p0, Lig;->b:Ljava/lang/Object;

    check-cast v0, LHx2;

    if-eqz v0, :cond_2

    invoke-interface {v0, p1}, LHx2;->a(Z)V

    :cond_2
    return-void
.end method

.method public e(Z)V
    .locals 12

    iget-object v0, p0, Lig;->g:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/replay/video/b;

    iget-object v1, p0, Lig;->f:Ljava/lang/Object;

    check-cast v1, Landroid/media/MediaCodec$BufferInfo;

    iget-object v2, p0, Lig;->d:Ljava/lang/Object;

    check-cast v2, Landroid/media/MediaCodec;

    iget-object v3, p0, Lig;->a:Ljava/lang/Object;

    check-cast v3, Lio/sentry/U2;

    invoke-virtual {v3}, Lio/sentry/U2;->getSessionReplay()Lio/sentry/Y2;

    move-result-object v4

    iget-boolean v4, v4, Lio/sentry/Y2;->o:Z

    const/4 v5, 0x0

    if-eqz v4, :cond_0

    invoke-virtual {v3}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v4

    sget-object v6, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    new-instance v7, Ljava/lang/StringBuilder;

    const-string v8, "[Encoder]: drainCodec("

    invoke-direct {v7, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v7, p1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const/16 v8, 0x29

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    new-array v8, v5, [Ljava/lang/Object;

    invoke-interface {v4, v6, v7, v8}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    :cond_0
    if-eqz p1, :cond_2

    invoke-virtual {v3}, Lio/sentry/U2;->getSessionReplay()Lio/sentry/Y2;

    move-result-object v4

    iget-boolean v4, v4, Lio/sentry/Y2;->o:Z

    if-eqz v4, :cond_1

    invoke-virtual {v3}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v4

    sget-object v6, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v7, "[Encoder]: sending EOS to encoder"

    new-array v8, v5, [Ljava/lang/Object;

    invoke-interface {v4, v6, v7, v8}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    :cond_1
    invoke-virtual {v2}, Landroid/media/MediaCodec;->signalEndOfInputStream()V

    :cond_2
    invoke-virtual {v2}, Landroid/media/MediaCodec;->getOutputBuffers()[Ljava/nio/ByteBuffer;

    move-result-object v4

    move v6, v5

    :cond_3
    const-wide/32 v7, 0x186a0

    invoke-virtual {v2, v1, v7, v8}, Landroid/media/MediaCodec;->dequeueOutputBuffer(Landroid/media/MediaCodec$BufferInfo;J)I

    move-result v7

    const/4 v8, -0x1

    if-ne v7, v8, :cond_5

    if-nez p1, :cond_4

    goto/16 :goto_2

    :cond_4
    add-int/lit8 v6, v6, 0x1

    invoke-virtual {v3}, Lio/sentry/U2;->getSessionReplay()Lio/sentry/Y2;

    move-result-object v7

    iget-boolean v7, v7, Lio/sentry/Y2;->o:Z

    if-eqz v7, :cond_13

    invoke-virtual {v3}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v7

    sget-object v8, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v9, "[Encoder]: no output available, spinning to await EOS"

    new-array v10, v5, [Ljava/lang/Object;

    invoke-interface {v7, v8, v9, v10}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    goto/16 :goto_3

    :cond_5
    const/4 v8, -0x3

    if-ne v7, v8, :cond_7

    invoke-virtual {v2}, Landroid/media/MediaCodec;->getOutputBuffers()[Ljava/nio/ByteBuffer;

    move-result-object v4

    :cond_6
    :goto_0
    move v6, v5

    goto/16 :goto_3

    :cond_7
    const/4 v8, -0x2

    if-ne v7, v8, :cond_a

    iget-boolean v6, v0, Lio/sentry/android/replay/video/b;->c:Z

    if-nez v6, :cond_9

    invoke-virtual {v2}, Landroid/media/MediaCodec;->getOutputFormat()Landroid/media/MediaFormat;

    move-result-object v6

    const-string v7, "getOutputFormat(...)"

    invoke-static {v6, v7}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v3}, Lio/sentry/U2;->getSessionReplay()Lio/sentry/Y2;

    move-result-object v7

    iget-boolean v7, v7, Lio/sentry/Y2;->o:Z

    if-eqz v7, :cond_8

    invoke-virtual {v3}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v7

    sget-object v8, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    new-instance v9, Ljava/lang/StringBuilder;

    const-string v10, "[Encoder]: encoder output format changed: "

    invoke-direct {v9, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v9, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v9

    new-array v10, v5, [Ljava/lang/Object;

    invoke-interface {v7, v8, v9, v10}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    :cond_8
    iget-object v7, v0, Lio/sentry/android/replay/video/b;->b:Landroid/media/MediaMuxer;

    invoke-virtual {v7, v6}, Landroid/media/MediaMuxer;->addTrack(Landroid/media/MediaFormat;)I

    move-result v6

    iput v6, v0, Lio/sentry/android/replay/video/b;->d:I

    invoke-virtual {v7}, Landroid/media/MediaMuxer;->start()V

    const/4 v6, 0x1

    iput-boolean v6, v0, Lio/sentry/android/replay/video/b;->c:Z

    goto :goto_0

    :cond_9
    new-instance p1, Ljava/lang/RuntimeException;

    const-string v0, "format changed twice"

    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_a
    if-gez v7, :cond_c

    invoke-virtual {v3}, Lio/sentry/U2;->getSessionReplay()Lio/sentry/Y2;

    move-result-object v8

    iget-boolean v8, v8, Lio/sentry/Y2;->o:Z

    if-eqz v8, :cond_b

    invoke-virtual {v3}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v8

    sget-object v9, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v10, "[Encoder]: unexpected result from encoder.dequeueOutputBuffer: "

    invoke-static {v7, v10}, LMm1;->l(ILjava/lang/String;)Ljava/lang/String;

    move-result-object v7

    new-array v10, v5, [Ljava/lang/Object;

    invoke-interface {v8, v9, v7, v10}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    :cond_b
    add-int/lit8 v6, v6, 0x1

    goto/16 :goto_3

    :cond_c
    if-eqz v4, :cond_14

    aget-object v6, v4, v7

    if-eqz v6, :cond_14

    iget v8, v1, Landroid/media/MediaCodec$BufferInfo;->flags:I

    and-int/lit8 v8, v8, 0x2

    if-eqz v8, :cond_e

    invoke-virtual {v3}, Lio/sentry/U2;->getSessionReplay()Lio/sentry/Y2;

    move-result-object v8

    iget-boolean v8, v8, Lio/sentry/Y2;->o:Z

    if-eqz v8, :cond_d

    invoke-virtual {v3}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v8

    sget-object v9, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v10, "[Encoder]: ignoring BUFFER_FLAG_CODEC_CONFIG"

    new-array v11, v5, [Ljava/lang/Object;

    invoke-interface {v8, v9, v10, v11}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    :cond_d
    iput v5, v1, Landroid/media/MediaCodec$BufferInfo;->size:I

    :cond_e
    iget v8, v1, Landroid/media/MediaCodec$BufferInfo;->size:I

    if-eqz v8, :cond_10

    iget-boolean v8, v0, Lio/sentry/android/replay/video/b;->c:Z

    if-eqz v8, :cond_f

    iget-wide v8, v0, Lio/sentry/android/replay/video/b;->a:J

    iget v10, v0, Lio/sentry/android/replay/video/b;->e:I

    add-int/lit8 v11, v10, 0x1

    iput v11, v0, Lio/sentry/android/replay/video/b;->e:I

    int-to-long v10, v10

    mul-long/2addr v8, v10

    iput-wide v8, v0, Lio/sentry/android/replay/video/b;->f:J

    iput-wide v8, v1, Landroid/media/MediaCodec$BufferInfo;->presentationTimeUs:J

    iget-object v8, v0, Lio/sentry/android/replay/video/b;->b:Landroid/media/MediaMuxer;

    iget v9, v0, Lio/sentry/android/replay/video/b;->d:I

    invoke-virtual {v8, v9, v6, v1}, Landroid/media/MediaMuxer;->writeSampleData(ILjava/nio/ByteBuffer;Landroid/media/MediaCodec$BufferInfo;)V

    invoke-virtual {v3}, Lio/sentry/U2;->getSessionReplay()Lio/sentry/Y2;

    move-result-object v6

    iget-boolean v6, v6, Lio/sentry/Y2;->o:Z

    if-eqz v6, :cond_10

    invoke-virtual {v3}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v6

    sget-object v8, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    new-instance v9, Ljava/lang/StringBuilder;

    const-string v10, "[Encoder]: sent "

    invoke-direct {v9, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v10, v1, Landroid/media/MediaCodec$BufferInfo;->size:I

    const-string v11, " bytes to muxer"

    invoke-static {v10, v11, v9}, LLz;->g(ILjava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    move-result-object v9

    new-array v10, v5, [Ljava/lang/Object;

    invoke-interface {v6, v8, v9, v10}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    goto :goto_1

    :cond_f
    new-instance p1, Ljava/lang/RuntimeException;

    const-string v0, "muxer hasn\'t started"

    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_10
    :goto_1
    invoke-virtual {v2, v7, v5}, Landroid/media/MediaCodec;->releaseOutputBuffer(IZ)V

    iget v6, v1, Landroid/media/MediaCodec$BufferInfo;->flags:I

    and-int/lit8 v6, v6, 0x4

    if-eqz v6, :cond_6

    invoke-virtual {v3}, Lio/sentry/U2;->getSessionReplay()Lio/sentry/Y2;

    move-result-object v0

    iget-boolean v0, v0, Lio/sentry/Y2;->o:Z

    if-eqz v0, :cond_12

    if-nez p1, :cond_11

    invoke-virtual {v3}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p1

    sget-object v0, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v1, "[Encoder]: reached end of stream unexpectedly"

    new-array v2, v5, [Ljava/lang/Object;

    invoke-interface {p1, v0, v1, v2}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    return-void

    :cond_11
    invoke-virtual {v3}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p1

    sget-object v0, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v1, "[Encoder]: end of stream reached"

    new-array v2, v5, [Ljava/lang/Object;

    invoke-interface {p1, v0, v1, v2}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    :cond_12
    :goto_2
    return-void

    :cond_13
    :goto_3
    const/16 v7, 0xa

    if-lt v6, v7, :cond_3

    invoke-virtual {v3}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p1

    sget-object v0, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string v1, "[Encoder]: encoder made no progress for "

    const-string v2, " iterations, dropping the remaining frames"

    invoke-static {v6, v1, v2}, LGD0;->h(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    new-array v2, v5, [Ljava/lang/Object;

    invoke-interface {p1, v0, v1, v2}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    return-void

    :cond_14
    new-instance p1, Ljava/lang/RuntimeException;

    const-string v0, "encoderOutputBuffer "

    const-string v1, " was null"

    invoke-static {v7, v0, v1}, LGD0;->h(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public f(Landroid/graphics/Bitmap;)V
    .locals 4

    sget-object v0, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    const-string v1, "MANUFACTURER"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "xiaomi"

    const/4 v2, 0x1

    invoke-static {v0, v1, v2}, Lx12;->y0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v1

    const/4 v3, 0x0

    if-nez v1, :cond_2

    const-string v1, "motorola"

    invoke-static {v0, v1, v2}, Lx12;->y0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v0

    if-nez v0, :cond_2

    sget-object v0, Lio/sentry/android/replay/util/g;->SOC_MANUFACTURER:Lio/sentry/android/replay/util/g;

    invoke-static {v0}, Lio/sentry/android/replay/util/i;->a(Lio/sentry/android/replay/util/g;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "spreadtrum"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_2

    invoke-static {v0}, Lio/sentry/android/replay/util/i;->a(Lio/sentry/android/replay/util/g;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "unisoc"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lig;->h:Ljava/lang/Object;

    check-cast v0, Landroid/view/Surface;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroid/view/Surface;->lockHardwareCanvas()Landroid/graphics/Canvas;

    move-result-object v0

    goto :goto_1

    :cond_1
    move-object v0, v3

    goto :goto_1

    :cond_2
    :goto_0
    iget-object v0, p0, Lig;->h:Ljava/lang/Object;

    check-cast v0, Landroid/view/Surface;

    if-eqz v0, :cond_1

    invoke-virtual {v0, v3}, Landroid/view/Surface;->lockCanvas(Landroid/graphics/Rect;)Landroid/graphics/Canvas;

    move-result-object v0

    :goto_1
    if-eqz v0, :cond_3

    const/4 v1, 0x0

    invoke-virtual {v0, p1, v1, v1, v3}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    :cond_3
    iget-object p1, p0, Lig;->h:Ljava/lang/Object;

    check-cast p1, Landroid/view/Surface;

    if-eqz p1, :cond_4

    invoke-virtual {p1, v0}, Landroid/view/Surface;->unlockCanvasAndPost(Landroid/graphics/Canvas;)V

    :cond_4
    const/4 p1, 0x0

    invoke-virtual {p0, p1}, Lig;->e(Z)V

    return-void
.end method

.method public g()LIo;
    .locals 8

    iget-object v0, p0, Lig;->a:Ljava/lang/Object;

    check-cast v0, Lmq1;

    iget-object v1, v0, Lmq1;->b:LZ81;

    iget-object v2, v0, Lmq1;->d:LY81;

    iget-object v3, p0, Lig;->c:Ljava/lang/Object;

    check-cast v3, LIo;

    if-nez v3, :cond_5

    iget-object v3, v0, Lmq1;->i:Ljava/lang/String;

    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    move-result v4

    const/4 v5, 0x3

    const/4 v6, 0x2

    const/4 v7, 0x1

    sparse-switch v4, :sswitch_data_0

    goto :goto_0

    :sswitch_0
    const-string v4, "dummy"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_0

    const/4 v3, 0x0

    goto :goto_1

    :sswitch_1
    const-string v4, "dummy_with_tracking"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_0

    move v3, v7

    goto :goto_1

    :sswitch_2
    const-string v4, "experimental"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_0

    move v3, v6

    goto :goto_1

    :sswitch_3
    const-string v4, "legacy"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_0

    const/4 v3, 0x4

    goto :goto_1

    :sswitch_4
    const-string v4, "legacy_default_params"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_0

    move v3, v5

    goto :goto_1

    :cond_0
    :goto_0
    const/4 v3, -0x1

    :goto_1
    if-eqz v3, :cond_4

    if-eq v3, v7, :cond_3

    if-eq v3, v6, :cond_2

    if-eq v3, v5, :cond_1

    new-instance v3, LWq;

    iget-object v0, v0, Lmq1;->a:Lnq1;

    invoke-direct {v3, v2, v0, v1}, LWq;-><init>(LY81;Lnq1;LZ81;)V

    iput-object v3, p0, Lig;->c:Ljava/lang/Object;

    goto :goto_2

    :cond_1
    new-instance v0, LWq;

    invoke-static {}, LuN;->a()Lnq1;

    move-result-object v3

    invoke-direct {v0, v2, v3, v1}, LWq;-><init>(LY81;Lnq1;LZ81;)V

    iput-object v0, p0, Lig;->c:Ljava/lang/Object;

    goto :goto_2

    :cond_2
    new-instance v1, Laj;

    iget v0, v0, Lmq1;->j:I

    invoke-static {}, LZ81;->y()LZ81;

    move-result-object v2

    invoke-direct {v1, v0, v2}, Laj;-><init>(ILZ81;)V

    iput-object v1, p0, Lig;->c:Ljava/lang/Object;

    goto :goto_2

    :cond_3
    new-instance v0, LK71;

    const/16 v1, 0xd

    invoke-direct {v0, v1}, LK71;-><init>(I)V

    iput-object v0, p0, Lig;->c:Ljava/lang/Object;

    goto :goto_2

    :cond_4
    new-instance v0, LVX;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lig;->c:Ljava/lang/Object;

    :cond_5
    :goto_2
    iget-object v0, p0, Lig;->c:Ljava/lang/Object;

    check-cast v0, LIo;

    return-object v0

    :sswitch_data_0
    .sparse-switch
        -0x6f64eb86 -> :sswitch_4
        -0x41f50c37 -> :sswitch_3
        -0x181d2318 -> :sswitch_2
        -0x17f85147 -> :sswitch_1
        0x5b804a8 -> :sswitch_0
    .end sparse-switch
.end method

.method public h(I)LHw0;
    .locals 10

    iget-object v0, p0, Lig;->f:Ljava/lang/Object;

    check-cast v0, LHw0;

    if-nez v0, :cond_6

    iget-object v0, p0, Lig;->a:Ljava/lang/Object;

    check-cast v0, Lmq1;

    iget-object v1, v0, Lmq1;->f:LZ81;

    iget-object v2, v0, Lmq1;->e:Lnq1;

    iget-object v0, v0, Lmq1;->d:LY81;

    const-class v3, Loq1;

    const-class v4, Lnq1;

    const-class v5, LlZ0;

    const/4 v6, 0x0

    if-eqz p1, :cond_4

    const/4 v7, 0x1

    if-eq p1, v7, :cond_2

    const/4 v7, 0x2

    if-ne p1, v7, :cond_1

    iget-object v7, p0, Lig;->b:Ljava/lang/Object;

    check-cast v7, LhZ0;

    if-nez v7, :cond_0

    :try_start_0
    const-class v7, Lcom/facebook/imagepipeline/memory/AshmemMemoryChunkPool;

    filled-new-array {v5, v4, v3}, [Ljava/lang/Class;

    move-result-object v3

    invoke-virtual {v7, v3}, Ljava/lang/Class;->getConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object v3

    filled-new-array {v0, v2, v1}, [Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v3, v0}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LhZ0;

    iput-object v0, p0, Lig;->b:Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_4
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_3
    .catch Ljava/lang/InstantiationException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    iput-object v6, p0, Lig;->b:Ljava/lang/Object;

    goto :goto_0

    :catch_1
    iput-object v6, p0, Lig;->b:Ljava/lang/Object;

    goto :goto_0

    :catch_2
    iput-object v6, p0, Lig;->b:Ljava/lang/Object;

    goto :goto_0

    :catch_3
    iput-object v6, p0, Lig;->b:Ljava/lang/Object;

    goto :goto_0

    :catch_4
    iput-object v6, p0, Lig;->b:Ljava/lang/Object;

    :cond_0
    :goto_0
    iget-object v0, p0, Lig;->b:Ljava/lang/Object;

    check-cast v0, LhZ0;

    goto/16 :goto_8

    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "Invalid MemoryChunkType"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object v7, p0, Lig;->d:Ljava/lang/Object;

    check-cast v7, LhZ0;

    if-nez v7, :cond_3

    :try_start_1
    const-class v7, Lcom/facebook/imagepipeline/memory/BufferMemoryChunkPool;

    filled-new-array {v5, v4, v3}, [Ljava/lang/Class;

    move-result-object v3

    invoke-virtual {v7, v3}, Ljava/lang/Class;->getConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object v3

    filled-new-array {v0, v2, v1}, [Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v3, v0}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LhZ0;

    iput-object v0, p0, Lig;->d:Ljava/lang/Object;
    :try_end_1
    .catch Ljava/lang/ClassNotFoundException; {:try_start_1 .. :try_end_1} :catch_9
    .catch Ljava/lang/IllegalAccessException; {:try_start_1 .. :try_end_1} :catch_8
    .catch Ljava/lang/InstantiationException; {:try_start_1 .. :try_end_1} :catch_7
    .catch Ljava/lang/NoSuchMethodException; {:try_start_1 .. :try_end_1} :catch_6
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_1 .. :try_end_1} :catch_5

    goto :goto_1

    :catch_5
    iput-object v6, p0, Lig;->d:Ljava/lang/Object;

    goto :goto_1

    :catch_6
    iput-object v6, p0, Lig;->d:Ljava/lang/Object;

    goto :goto_1

    :catch_7
    iput-object v6, p0, Lig;->d:Ljava/lang/Object;

    goto :goto_1

    :catch_8
    iput-object v6, p0, Lig;->d:Ljava/lang/Object;

    goto :goto_1

    :catch_9
    iput-object v6, p0, Lig;->d:Ljava/lang/Object;

    :cond_3
    :goto_1
    iget-object v0, p0, Lig;->d:Ljava/lang/Object;

    check-cast v0, LhZ0;

    goto :goto_8

    :cond_4
    const-string v7, ""

    const-string v8, "PoolFactory"

    iget-object v9, p0, Lig;->e:Ljava/lang/Object;

    check-cast v9, LhZ0;

    if-nez v9, :cond_5

    :try_start_2
    const-class v9, Lcom/facebook/imagepipeline/memory/NativeMemoryChunkPool;

    filled-new-array {v5, v4, v3}, [Ljava/lang/Class;

    move-result-object v3

    invoke-virtual {v9, v3}, Ljava/lang/Class;->getConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object v3

    filled-new-array {v0, v2, v1}, [Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v3, v0}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LhZ0;

    iput-object v0, p0, Lig;->e:Ljava/lang/Object;
    :try_end_2
    .catch Ljava/lang/ClassNotFoundException; {:try_start_2 .. :try_end_2} :catch_e
    .catch Ljava/lang/IllegalAccessException; {:try_start_2 .. :try_end_2} :catch_d
    .catch Ljava/lang/InstantiationException; {:try_start_2 .. :try_end_2} :catch_c
    .catch Ljava/lang/NoSuchMethodException; {:try_start_2 .. :try_end_2} :catch_b
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_2 .. :try_end_2} :catch_a

    goto :goto_7

    :catch_a
    move-exception v0

    goto :goto_2

    :catch_b
    move-exception v0

    goto :goto_3

    :catch_c
    move-exception v0

    goto :goto_4

    :catch_d
    move-exception v0

    goto :goto_5

    :catch_e
    move-exception v0

    goto :goto_6

    :goto_2
    invoke-static {v8, v7, v0}, Lv50;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    iput-object v6, p0, Lig;->e:Ljava/lang/Object;

    goto :goto_7

    :goto_3
    invoke-static {v8, v7, v0}, Lv50;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    iput-object v6, p0, Lig;->e:Ljava/lang/Object;

    goto :goto_7

    :goto_4
    invoke-static {v8, v7, v0}, Lv50;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    iput-object v6, p0, Lig;->e:Ljava/lang/Object;

    goto :goto_7

    :goto_5
    invoke-static {v8, v7, v0}, Lv50;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    iput-object v6, p0, Lig;->e:Ljava/lang/Object;

    goto :goto_7

    :goto_6
    invoke-static {v8, v7, v0}, Lv50;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    iput-object v6, p0, Lig;->e:Ljava/lang/Object;

    :cond_5
    :goto_7
    iget-object v0, p0, Lig;->e:Ljava/lang/Object;

    check-cast v0, LhZ0;

    :goto_8
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "failed to get pool for chunk type: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v0, p1}, LGa2;->n(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance p1, LHw0;

    invoke-virtual {p0}, Lig;->i()Ldm;

    move-result-object v1

    invoke-direct {p1, v0, v1}, LHw0;-><init>(LhZ0;Ldm;)V

    iput-object p1, p0, Lig;->f:Ljava/lang/Object;

    :cond_6
    iget-object p1, p0, Lig;->f:Ljava/lang/Object;

    check-cast p1, LHw0;

    return-object p1
.end method

.method public i()Ldm;
    .locals 5

    iget-object v0, p0, Lig;->g:Ljava/lang/Object;

    check-cast v0, Ldm;

    if-nez v0, :cond_1

    new-instance v0, Ldm;

    iget-object v1, p0, Lig;->h:Ljava/lang/Object;

    check-cast v1, LYf0;

    if-nez v1, :cond_0

    new-instance v1, LYf0;

    iget-object v2, p0, Lig;->a:Ljava/lang/Object;

    check-cast v2, Lmq1;

    iget-object v3, v2, Lmq1;->d:LY81;

    iget-object v4, v2, Lmq1;->g:Lnq1;

    iget-object v2, v2, Lmq1;->h:LZ81;

    invoke-direct {v1, v3, v4, v2}, LYf0;-><init>(LlZ0;Lnq1;LZ81;)V

    iput-object v1, p0, Lig;->h:Ljava/lang/Object;

    :cond_0
    iget-object v1, p0, Lig;->h:Ljava/lang/Object;

    check-cast v1, LYf0;

    invoke-direct {v0, v1}, Ldm;-><init>(LYf0;)V

    iput-object v0, p0, Lig;->g:Ljava/lang/Object;

    :cond_1
    iget-object v0, p0, Lig;->g:Ljava/lang/Object;

    check-cast v0, Ldm;

    return-object v0
.end method

.method public j()V
    .locals 10

    const-string v0, "Failed to release MediaMuxer"

    iget-object v1, p0, Lig;->g:Ljava/lang/Object;

    check-cast v1, Lio/sentry/android/replay/video/b;

    const-string v2, "Failed to release Surface"

    const-string v3, "Failed to release MediaCodec"

    iget-object v4, p0, Lig;->d:Ljava/lang/Object;

    check-cast v4, Landroid/media/MediaCodec;

    iget-object v5, p0, Lig;->a:Ljava/lang/Object;

    check-cast v5, Lio/sentry/U2;

    const/4 v6, 0x1

    :try_start_0
    invoke-virtual {p0, v6}, Lig;->e(Z)V

    invoke-virtual {v4}, Landroid/media/MediaCodec;->stop()V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_3
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    invoke-virtual {v4}, Landroid/media/MediaCodec;->release()V
    :try_end_1
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_0

    :catch_0
    move-exception v4

    invoke-virtual {v5}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v6

    sget-object v7, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    invoke-interface {v6, v7, v3, v4}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_0
    :try_start_2
    iget-object v3, p0, Lig;->h:Ljava/lang/Object;

    check-cast v3, Landroid/view/Surface;

    if-eqz v3, :cond_0

    invoke-virtual {v3}, Landroid/view/Surface;->release()V
    :try_end_2
    .catch Ljava/lang/RuntimeException; {:try_start_2 .. :try_end_2} :catch_1

    goto :goto_1

    :catch_1
    move-exception v3

    invoke-virtual {v5}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v4

    sget-object v6, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    invoke-interface {v4, v6, v2, v3}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_0
    :goto_1
    :try_start_3
    invoke-virtual {v1}, Lio/sentry/android/replay/video/b;->a()V
    :try_end_3
    .catch Ljava/lang/RuntimeException; {:try_start_3 .. :try_end_3} :catch_2

    goto :goto_4

    :catch_2
    move-exception v1

    invoke-virtual {v5}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v2

    sget-object v3, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    invoke-interface {v2, v3, v0, v1}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_4

    :catchall_0
    move-exception v6

    goto :goto_5

    :catch_3
    move-exception v6

    :try_start_4
    invoke-virtual {v5}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v7

    sget-object v8, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v9, "Failed to properly release video encoder"

    invoke-interface {v7, v8, v9, v6}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    :try_start_5
    invoke-virtual {v4}, Landroid/media/MediaCodec;->release()V
    :try_end_5
    .catch Ljava/lang/RuntimeException; {:try_start_5 .. :try_end_5} :catch_4

    goto :goto_2

    :catch_4
    move-exception v4

    invoke-virtual {v5}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v6

    sget-object v7, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    invoke-interface {v6, v7, v3, v4}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_2
    :try_start_6
    iget-object v3, p0, Lig;->h:Ljava/lang/Object;

    check-cast v3, Landroid/view/Surface;

    if-eqz v3, :cond_1

    invoke-virtual {v3}, Landroid/view/Surface;->release()V
    :try_end_6
    .catch Ljava/lang/RuntimeException; {:try_start_6 .. :try_end_6} :catch_5

    goto :goto_3

    :catch_5
    move-exception v3

    invoke-virtual {v5}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v4

    sget-object v6, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    invoke-interface {v4, v6, v2, v3}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_1
    :goto_3
    :try_start_7
    invoke-virtual {v1}, Lio/sentry/android/replay/video/b;->a()V
    :try_end_7
    .catch Ljava/lang/RuntimeException; {:try_start_7 .. :try_end_7} :catch_6

    goto :goto_4

    :catch_6
    move-exception v1

    invoke-virtual {v5}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v2

    sget-object v3, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    invoke-interface {v2, v3, v0, v1}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_4
    return-void

    :goto_5
    :try_start_8
    invoke-virtual {v4}, Landroid/media/MediaCodec;->release()V
    :try_end_8
    .catch Ljava/lang/RuntimeException; {:try_start_8 .. :try_end_8} :catch_7

    goto :goto_6

    :catch_7
    move-exception v4

    invoke-virtual {v5}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v7

    sget-object v8, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    invoke-interface {v7, v8, v3, v4}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_6
    :try_start_9
    iget-object v3, p0, Lig;->h:Ljava/lang/Object;

    check-cast v3, Landroid/view/Surface;

    if-eqz v3, :cond_2

    invoke-virtual {v3}, Landroid/view/Surface;->release()V
    :try_end_9
    .catch Ljava/lang/RuntimeException; {:try_start_9 .. :try_end_9} :catch_8

    goto :goto_7

    :catch_8
    move-exception v3

    invoke-virtual {v5}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v4

    sget-object v7, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    invoke-interface {v4, v7, v2, v3}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_2
    :goto_7
    :try_start_a
    invoke-virtual {v1}, Lio/sentry/android/replay/video/b;->a()V
    :try_end_a
    .catch Ljava/lang/RuntimeException; {:try_start_a .. :try_end_a} :catch_9

    goto :goto_8

    :catch_9
    move-exception v1

    invoke-virtual {v5}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v2

    sget-object v3, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    invoke-interface {v2, v3, v0, v1}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_8
    throw v6
.end method

.method public k(Landroidx/appcompat/app/AppCompatActivity;)V
    .locals 10

    new-instance v0, LHS;

    invoke-direct {v0, p1}, LHS;-><init>(Landroidx/appcompat/app/AppCompatActivity;)V

    iget-object p1, v0, LHS;->c:Ljava/lang/Object;

    check-cast p1, Lv42;

    invoke-virtual {p1}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/os/Bundle;

    const-string v1, "launchedKeys"

    invoke-virtual {v0, v1}, Landroid/os/Bundle;->getStringArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    move-result-object v0

    if-eqz v0, :cond_0

    iput-object v0, p0, Lig;->g:Ljava/lang/Object;

    :cond_0
    invoke-virtual {p1}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/os/Bundle;

    const-string v1, "keyToParamsForFallbackCallback"

    invoke-virtual {v0, v1}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v0

    const/4 v1, 0x0

    const/16 v2, 0x21

    const/16 v3, 0x10

    const/16 v4, 0xa

    if-eqz v0, :cond_4

    invoke-virtual {v0}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    move-result-object v5

    const-string v6, "keySet(...)"

    invoke-static {v5, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v5, Ljava/lang/Iterable;

    new-instance v6, Ljava/util/LinkedHashMap;

    invoke-static {v5, v4}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v7

    invoke-static {v7}, LgW0;->e0(I)I

    move-result v7

    if-ge v7, v3, :cond_1

    move v7, v3

    :cond_1
    invoke-direct {v6, v7}, Ljava/util/LinkedHashMap;-><init>(I)V

    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :goto_0
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_5

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    move-object v8, v7

    check-cast v8, Ljava/lang/String;

    sget v9, Landroid/os/Build$VERSION;->SDK_INT:I

    if-lt v9, v2, :cond_2

    invoke-static {v0, v8}, LZH;->k(Landroid/os/Bundle;Ljava/lang/String;)Ljava/io/Serializable;

    move-result-object v9

    goto :goto_1

    :cond_2
    invoke-virtual {v0, v8}, Landroid/os/Bundle;->getSerializable(Ljava/lang/String;)Ljava/io/Serializable;

    move-result-object v9

    :goto_1
    if-eqz v9, :cond_3

    invoke-interface {v6, v7, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_3
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "For a key \'"

    const-string v1, "\' there should be a serializable class available"

    invoke-static {v0, v8, v1}, Lvk;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_4
    move-object v6, v1

    :cond_5
    if-eqz v6, :cond_6

    iget-object v0, p0, Lig;->f:Ljava/lang/Object;

    check-cast v0, Ljava/util/HashMap;

    invoke-virtual {v0, v6}, Ljava/util/HashMap;->putAll(Ljava/util/Map;)V

    :cond_6
    invoke-virtual {p1}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/os/Bundle;

    const-string v5, "pendingResult"

    invoke-virtual {v0, v5}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v0

    if-eqz v0, :cond_7

    iget-object v5, p0, Lig;->h:Ljava/lang/Object;

    check-cast v5, Landroid/os/Bundle;

    invoke-virtual {v5, v0}, Landroid/os/Bundle;->putAll(Landroid/os/Bundle;)V

    :cond_7
    invoke-virtual {p1}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/os/Bundle;

    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    if-lt v5, v2, :cond_8

    invoke-static {v0}, LZH;->j(Landroid/os/Bundle;)Ljava/io/Serializable;

    move-result-object v0

    goto :goto_2

    :cond_8
    const-string v2, "random"

    invoke-virtual {v0, v2}, Landroid/os/Bundle;->getSerializable(Ljava/lang/String;)Ljava/io/Serializable;

    move-result-object v0

    :goto_2
    if-eqz v0, :cond_9

    check-cast v0, Ljava/util/Random;

    iput-object v0, p0, Lig;->a:Ljava/lang/Object;

    :cond_9
    invoke-virtual {p1}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/os/Bundle;

    const-string v0, "keyToRequestCode"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object p1

    if-eqz p1, :cond_b

    invoke-virtual {p1}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    move-result-object v0

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    check-cast v0, Ljava/lang/Iterable;

    new-instance v1, Ljava/util/LinkedHashMap;

    invoke-static {v0, v4}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v2

    invoke-static {v2}, LgW0;->e0(I)I

    move-result v2

    if-ge v2, v3, :cond_a

    goto :goto_3

    :cond_a
    move v3, v2

    :goto_3
    invoke-direct {v1, v3}, Ljava/util/LinkedHashMap;-><init>(I)V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_4
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_b

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, Ljava/lang/String;

    invoke-virtual {p1, v3}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    move-result v3

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-interface {v1, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_4

    :cond_b
    if-eqz v1, :cond_c

    invoke-interface {v1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object p1

    check-cast p1, Ljava/lang/Iterable;

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_5
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_c

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map$Entry;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    move-result v0

    iget-object v2, p0, Lig;->c:Ljava/lang/Object;

    check-cast v2, Ljava/util/HashMap;

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-virtual {v2, v1, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v2, p0, Lig;->b:Ljava/lang/Object;

    check-cast v2, Ljava/util/HashMap;

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v2, v0, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_5

    :cond_c
    return-void
.end method
