.class public final Ld81;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public final synthetic g:Z

.field public final synthetic h:Ljava/lang/String;

.field public final synthetic i:LuF;

.field public final synthetic j:LQ51;

.field public final synthetic k:LQ51;


# direct methods
.method public constructor <init>(ZLjava/lang/String;LuF;LQ51;LQ51;LyF;)V
    .locals 0

    iput-boolean p1, p0, Ld81;->g:Z

    iput-object p2, p0, Ld81;->h:Ljava/lang/String;

    iput-object p3, p0, Ld81;->i:LuF;

    iput-object p4, p0, Ld81;->j:LQ51;

    iput-object p5, p0, Ld81;->k:LQ51;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p6}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 7

    new-instance v0, Ld81;

    iget-object v4, p0, Ld81;->j:LQ51;

    iget-object v5, p0, Ld81;->k:LQ51;

    iget-boolean v1, p0, Ld81;->g:Z

    iget-object v2, p0, Ld81;->h:Ljava/lang/String;

    iget-object v3, p0, Ld81;->i:LuF;

    move-object v6, p2

    invoke-direct/range {v0 .. v6}, Ld81;-><init>(ZLjava/lang/String;LuF;LQ51;LQ51;LyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Ld81;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Ld81;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Ld81;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 16

    move-object/from16 v1, p0

    const-string v2, "ERROR: "

    const-string v0, "Single ping - Google: "

    sget-object v3, LTG;->a:LTG;

    iget v4, v1, Ld81;->f:I

    const-string v5, "NetworkPingHelper"

    iget-object v6, v1, Ld81;->h:Ljava/lang/String;

    const/4 v7, 0x3

    const/4 v8, 0x2

    const/4 v9, 0x1

    iget-object v10, v1, Ld81;->i:LuF;

    const/4 v11, 0x0

    if-eqz v4, :cond_3

    if-eq v4, v9, :cond_2

    if-eq v4, v8, :cond_1

    if-ne v4, v7, :cond_0

    :try_start_0
    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_7

    :catchall_0
    move-exception v0

    goto/16 :goto_9

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    :try_start_1
    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V

    move-object v8, v11

    goto/16 :goto_3

    :catch_0
    move-exception v0

    goto/16 :goto_5

    :cond_2
    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    move-object/from16 v4, p1

    goto :goto_0

    :cond_3
    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V

    :try_start_2
    sget-object v4, Le81;->a:LT41;

    iget-boolean v12, v1, Ld81;->g:Z

    iput v9, v1, Ld81;->f:I

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v9, Lk81;

    invoke-direct {v9, v11, v4, v6, v12}, Lk81;-><init>(LyF;LT41;Ljava/lang/String;Z)V

    invoke-static {v9, v1}, LZI;->m(Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object v4

    if-ne v4, v3, :cond_4

    goto/16 :goto_6

    :cond_4
    :goto_0
    check-cast v4, Lf81;

    sget-object v9, Le81;->a:LT41;

    iget-object v9, v4, Lf81;->a:Lg81;

    const-string v12, "8.8.8.8"

    invoke-static {v9, v12}, Le81;->a(Lg81;Ljava/lang/String;)LSn1;

    move-result-object v9

    iget-object v12, v4, Lf81;->b:Lg81;

    const-string v13, "1.1.1.1"

    invoke-static {v12, v13}, Le81;->a(Lg81;Ljava/lang/String;)LSn1;

    move-result-object v12

    if-eqz v6, :cond_5

    iget-object v4, v4, Lf81;->c:Lg81;

    invoke-static {v4, v6}, Le81;->a(Lg81;Ljava/lang/String;)LSn1;

    move-result-object v4

    goto :goto_1

    :cond_5
    move-object v4, v11

    :goto_1
    iget-wide v13, v9, LSn1;->a:D

    iget-wide v7, v12, LSn1;->a:D

    move-object/from16 p1, v12

    if-eqz v4, :cond_6

    iget-wide v11, v4, LSn1;->a:D

    new-instance v6, Ljava/lang/Double;

    invoke-direct {v6, v11, v12}, Ljava/lang/Double;-><init>(D)V

    goto :goto_2

    :cond_6
    const-string v6, "null"

    :goto_2
    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v11, v13, v14}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    const-string v0, "ms, Cloudflare: "

    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11, v7, v8}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    const-string v0, "ms, Gateway: "

    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, "ms"

    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v5, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    sget-object v0, Le81;->a:LT41;

    new-instance v6, LTn1;

    move-object/from16 v7, p1

    invoke-direct {v6, v9, v7, v4}, LTn1;-><init>(LSn1;LSn1;LSn1;)V

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v6}, LT41;->u(LTn1;)Ljava/lang/String;

    move-result-object v0

    sget-object v4, LJU;->a:LAP;

    sget-object v4, LlV0;->a:Lqj0;

    new-instance v6, Lb81;

    iget-object v7, v1, Ld81;->j:LQ51;

    const/4 v8, 0x0

    invoke-direct {v6, v7, v0, v8}, Lb81;-><init>(LQ51;Ljava/lang/String;LyF;)V

    const/4 v15, 0x2

    iput v15, v1, Ld81;->f:I

    invoke-static {v4, v6, v1}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object v0
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    if-ne v0, v3, :cond_7

    goto :goto_6

    :cond_7
    :goto_3
    sget-object v0, Le81;->b:Ljava/util/concurrent/atomic/AtomicReference;

    :goto_4
    invoke-virtual {v0, v10, v8}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_8

    goto :goto_8

    :cond_8
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v2

    if-eq v2, v10, :cond_9

    goto :goto_8

    :cond_9
    const/4 v8, 0x0

    goto :goto_4

    :goto_5
    :try_start_3
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v4

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v5, v2, v0}, Lio/sentry/android/core/S;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    sget-object v2, LJU;->a:LAP;

    sget-object v2, LlV0;->a:Lqj0;

    new-instance v4, Lc81;

    iget-object v5, v1, Ld81;->k:LQ51;

    const/4 v8, 0x0

    invoke-direct {v4, v5, v0, v8}, Lc81;-><init>(LQ51;Ljava/lang/Exception;LyF;)V

    const/4 v6, 0x3

    iput v6, v1, Ld81;->f:I

    invoke-static {v2, v4, v1}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    if-ne v0, v3, :cond_a

    :goto_6
    return-object v3

    :cond_a
    :goto_7
    sget-object v0, Le81;->b:Ljava/util/concurrent/atomic/AtomicReference;

    :cond_b
    const/4 v8, 0x0

    invoke-virtual {v0, v10, v8}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_c

    goto :goto_8

    :cond_c
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v2

    if-eq v2, v10, :cond_b

    :goto_8
    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :goto_9
    sget-object v2, Le81;->b:Ljava/util/concurrent/atomic/AtomicReference;

    const/4 v8, 0x0

    :goto_a
    invoke-virtual {v2, v10, v8}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_d

    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v10, :cond_d

    goto :goto_a

    :cond_d
    throw v0
.end method
