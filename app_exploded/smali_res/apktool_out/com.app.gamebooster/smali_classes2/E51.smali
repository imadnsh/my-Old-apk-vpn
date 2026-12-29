.class public final LE51;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic f:LF51;

.field public final synthetic g:Ljava/io/File;


# direct methods
.method public constructor <init>(LF51;Ljava/io/File;LyF;)V
    .locals 0

    iput-object p1, p0, LE51;->f:LF51;

    iput-object p2, p0, LE51;->g:Ljava/io/File;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance p1, LE51;

    iget-object v0, p0, LE51;->f:LF51;

    iget-object v1, p0, LE51;->g:Ljava/io/File;

    invoke-direct {p1, v0, v1, p2}, LE51;-><init>(LF51;Ljava/io/File;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LE51;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LE51;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LE51;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 35

    move-object/from16 v1, p0

    const-string v2, "mode=async thread="

    sget-object v0, LTG;->a:LTG;

    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object v0, v1, LE51;->g:Ljava/io/File;

    const-string v3, "dataDir"

    const-string v4, "NativeCoreInit"

    iget-object v5, v1, LE51;->f:LF51;

    iget-object v6, v5, LF51;->c:Lu51;

    iget-object v7, v5, LF51;->a:Lo30;

    iget-object v8, v5, LF51;->h:Lte0;

    const-string v9, "init returned "

    const-string v10, "setupLogger returned "

    const-string v11, "/data"

    const-string v12, "/logs"

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v13

    invoke-virtual {v13}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    move-result-object v13

    :try_start_0
    invoke-interface {v8}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Ljava/lang/Number;

    invoke-virtual {v14}, Ljava/lang/Number;->longValue()J

    move-result-wide v14

    move-object/from16 p1, v0

    iget-object v0, v5, LF51;->b:LT42;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v0, "app"

    invoke-static {v0}, Ljava/lang/System;->loadLibrary(Ljava/lang/String;)V

    invoke-interface {v8}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v0

    move-object/from16 v16, v6

    invoke-static/range {p1 .. p1}, Lrh0;->I(Ljava/io/File;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v6, v12}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v6, v11}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-interface {v8}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/lang/Number;

    move-object/from16 v17, v7

    move-object/from16 v18, v8

    invoke-virtual {v11}, Ljava/lang/Number;->longValue()J

    move-result-wide v7

    iget-object v11, v5, LF51;->f:Lte0;

    invoke-interface {v11}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/lang/Boolean;

    invoke-virtual {v11}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v11
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_7

    :try_start_1
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_6

    move-object/from16 v16, v5

    :try_start_2
    const-string v5, "-----BEGIN PUBLIC KEY-----\nMIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEA1MT/+CM9msfGWve4+cee\nnhtvff9ZvW53y8UrmPbm1IuwMhkZ/Evp/rEVPOrvm3A53zS5PxI2GhEPTCkd9B9t\nomcTC5NZaSPwGj8PcNSjP/LgUsto/RnUjOJrWBW6nmDw6N/980robxwp4fLVXEh0\nMjUnrFIhrNdylOXYeFzKEXiataiEa7ktPeZDKIpPSgkYrTFs2UD1WQslJOIl5UBM\n8pLi5pEkzQQECBDo49XXfuYK1WZ5URdcZH4i1Nw3EbIwzW6D/NuMhHi1J9tvCckL\nGnZ7jFNNfGHXcynklCSy3k+xQ1vvTLX7MD80se2YsKdagHFqOh+iVldoprz3hnyH\nkwIDAQAB\n-----END PUBLIC KEY-----\n"

    move-object/from16 v19, v17

    check-cast v19, Lp30;

    invoke-virtual/range {v19 .. v19}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_5

    move-object/from16 p1, v13

    :try_start_3
    const-string v13, "logDir"

    invoke-static {v12, v13}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v13, 0x1

    invoke-static {v12, v11, v13, v5}, Lcom/app/gamebooster/SoftrouterService;->setupLogger(Ljava/lang/String;IILjava/lang/String;)I

    move-result v5

    invoke-interface/range {v18 .. v18}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/lang/Number;

    move-wide/from16 v19, v14

    move v15, v13

    invoke-virtual {v11}, Ljava/lang/Number;->longValue()J

    move-result-wide v13

    move-object/from16 v11, v17

    check-cast v11, Lp30;

    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v6, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v6}, Lcom/app/gamebooster/SoftrouterService;->init(Ljava/lang/String;)I

    move-result v3

    invoke-interface/range {v18 .. v18}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/lang/Number;

    move-object/from16 v21, v12

    invoke-virtual {v11}, Ljava/lang/Number;->longValue()J

    move-result-wide v11

    const-string v22, "https://report.mobile.app.com:9004/insert"

    move-object/from16 v23, v17

    check-cast v23, Lp30;

    invoke-virtual/range {v23 .. v23}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static/range {v22 .. v22}, Lcom/app/gamebooster/Utils;->setRttStatEndpoint(Ljava/lang/String;)V

    check-cast v17, Lp30;

    invoke-virtual/range {v17 .. v17}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v15}, Lcom/app/gamebooster/Utils;->setRttStatInterval(I)V

    invoke-interface/range {v18 .. v18}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v15

    check-cast v15, Ljava/lang/Number;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_4

    move-object/from16 v23, v2

    move/from16 v17, v3

    :try_start_4
    invoke-virtual {v15}, Ljava/lang/Number;->longValue()J

    move-result-wide v2

    new-instance v22, LB51;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    move-object v15, v4

    move/from16 v18, v5

    move-wide/from16 v4, v19

    :try_start_5
    invoke-static {v4, v5, v0, v1}, LF51;->d(JJ)J

    move-result-wide v25

    invoke-static {v0, v1, v7, v8}, LF51;->d(JJ)J

    move-result-wide v27

    invoke-static {v7, v8, v13, v14}, LF51;->d(JJ)J

    move-result-wide v29

    invoke-static {v13, v14, v11, v12}, LF51;->d(JJ)J

    move-result-wide v31

    invoke-static {v11, v12, v2, v3}, LF51;->d(JJ)J

    move-result-wide v33

    move-object/from16 v24, v22

    invoke-direct/range {v24 .. v34}, LB51;-><init>(JJJJJ)V

    move-object/from16 v22, v24

    move-wide/from16 v0, v25

    move-wide/from16 v2, v27

    move-wide/from16 v4, v29

    move-wide/from16 v7, v31

    move-wide/from16 v11, v33

    if-eqz v18, :cond_0

    new-instance v13, Ljava/lang/StringBuilder;

    invoke-direct {v13, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    move/from16 v10, v18

    invoke-virtual {v13, v10}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v13

    invoke-static {v15, v13}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_1

    :catchall_0
    move-exception v0

    :goto_0
    move-object/from16 v9, v23

    goto/16 :goto_5

    :cond_0
    move/from16 v10, v18

    :goto_1
    if-eqz v17, :cond_1

    new-instance v13, Ljava/lang/StringBuilder;

    invoke-direct {v13, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    move/from16 v9, v17

    invoke-virtual {v13, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v13

    invoke-static {v15, v13}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_2

    :cond_1
    move/from16 v9, v17

    :goto_2
    add-long v25, v0, v2

    add-long v25, v25, v4

    add-long v25, v25, v7

    add-long v13, v25, v11

    move-object/from16 v19, v6

    new-instance v6, Ljava/lang/StringBuilder;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    move/from16 v17, v9

    move-object/from16 v9, v23

    :try_start_6
    invoke-direct {v6, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    move/from16 v18, v10

    move-object/from16 v10, p1

    :try_start_7
    invoke-virtual {v6, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    move-object/from16 p1, v10

    :try_start_8
    const-string v10, " total="

    invoke-virtual {v6, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v13, v14}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v10, "ms loadLibrary="

    invoke-virtual {v6, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v0, "ms directories="

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v0, "ms logger="

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v0, "ms init="

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v7, v8}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v0, "ms rtt="

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v11, v12}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v0, "ms"

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v15, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    move/from16 v20, v18

    move-object/from16 v18, v21

    move/from16 v21, v17

    new-instance v17, Lw51;

    invoke-direct/range {v17 .. v22}, Lw51;-><init>(Ljava/lang/String;Ljava/lang/String;IILB51;)V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_1

    move-object/from16 v1, v16

    move-object/from16 v2, v17

    goto :goto_6

    :catchall_1
    move-exception v0

    goto :goto_5

    :catchall_2
    move-exception v0

    move-object/from16 p1, v10

    goto :goto_5

    :catchall_3
    move-exception v0

    move-object v15, v4

    goto/16 :goto_0

    :catchall_4
    move-exception v0

    move-object v9, v2

    move-object v15, v4

    goto :goto_5

    :catchall_5
    move-exception v0

    :goto_3
    move-object v9, v2

    move-object v15, v4

    goto :goto_4

    :catchall_6
    move-exception v0

    move-object/from16 v16, v5

    goto :goto_3

    :catchall_7
    move-exception v0

    move-object v9, v2

    move-object v15, v4

    move-object/from16 v16, v5

    :goto_4
    move-object/from16 p1, v13

    :goto_5
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    move-object/from16 v10, p1

    invoke-virtual {v1, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, " native init failed"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v15, v1, v0}, Lio/sentry/android/core/S;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    move-object/from16 v1, v16

    iget-object v2, v1, LF51;->i:LoQ1;

    new-instance v3, LW51;

    invoke-direct {v3, v0}, LW51;-><init>(Ljava/lang/Throwable;)V

    invoke-virtual {v2, v3}, LoQ1;->a(LX51;)V

    new-instance v2, Lv51;

    invoke-direct {v2, v0}, Lv51;-><init>(Ljava/lang/Throwable;)V

    :goto_6
    iget-object v0, v1, LF51;->m:Lg02;

    new-instance v3, Ly51;

    invoke-direct {v3, v2}, Ly51;-><init>(Lx51;)V

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v4, 0x0

    invoke-virtual {v0, v4, v3}, Lg02;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    iget-object v0, v1, LF51;->l:LQA;

    invoke-virtual {v0, v2}, LnB0;->T(Ljava/lang/Object;)Z

    sget-object v0, LTi2;->a:LTi2;

    return-object v0
.end method
