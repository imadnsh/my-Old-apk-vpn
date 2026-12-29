.class public final Lfq2;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LV;

.field public final b:LGg;

.field public final c:Lp8;

.field public final d:LuF;

.field public final e:Ljr;


# direct methods
.method public constructor <init>(LX81;LV;LGg;Lp8;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lfq2;->a:LV;

    iput-object p3, p0, Lfq2;->b:LGg;

    iput-object p4, p0, Lfq2;->c:Lp8;

    sget-object p1, LJU;->a:LAP;

    sget-object p1, LIO;->b:LIO;

    const/4 p2, 0x1

    invoke-virtual {p1, p2}, LIO;->j0(I)LKG;

    move-result-object p1

    invoke-static {}, LYI;->b()Lk32;

    move-result-object p2

    invoke-static {p2, p1}, LsC2;->L(LFG;LHG;)LHG;

    move-result-object p1

    invoke-static {p1}, LZI;->b(LHG;)LuF;

    move-result-object p1

    iput-object p1, p0, Lfq2;->d:LuF;

    const p2, 0x7fffffff

    const/4 p3, 0x6

    const/4 p4, 0x0

    invoke-static {p2, p3, p4}, Luh0;->a(IILcr;)Ljr;

    move-result-object p2

    iput-object p2, p0, Lfq2;->e:Ljr;

    new-instance p2, LVp2;

    invoke-direct {p2, p0, p4}, LVp2;-><init>(Lfq2;LyF;)V

    const/4 p3, 0x3

    invoke-static {p1, p4, p4, p2, p3}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    return-void
.end method

.method public static final a(Lfq2;LAF;)Ljava/lang/Object;
    .locals 25

    move-object/from16 v1, p0

    move-object/from16 v0, p1

    iget-object v3, v1, Lfq2;->e:Ljr;

    instance-of v2, v0, Lcq2;

    if-eqz v2, :cond_0

    move-object v2, v0

    check-cast v2, Lcq2;

    iget v4, v2, Lcq2;->j:I

    const/high16 v5, -0x80000000

    and-int v6, v4, v5

    if-eqz v6, :cond_0

    sub-int/2addr v4, v5

    iput v4, v2, Lcq2;->j:I

    goto :goto_0

    :cond_0
    new-instance v2, Lcq2;

    invoke-direct {v2, v1, v0}, Lcq2;-><init>(Lfq2;LAF;)V

    :goto_0
    iget-object v0, v2, Lcq2;->h:Ljava/lang/Object;

    sget-object v8, LTG;->a:LTG;

    iget v4, v2, Lcq2;->j:I

    sget-object v9, LTi2;->a:LTi2;

    const/4 v10, 0x3

    const/4 v11, 0x2

    const/4 v12, 0x0

    const/4 v13, 0x1

    const/4 v14, 0x0

    if-eqz v4, :cond_4

    if-eq v4, v13, :cond_3

    if-eq v4, v11, :cond_2

    if-ne v4, v10, :cond_1

    iget-object v4, v2, Lcq2;->g:LYE1;

    iget-object v5, v2, Lcq2;->f:LTE1;

    :try_start_0
    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    move-object v15, v4

    goto/16 :goto_6

    :catch_0
    move-exception v0

    move-object v15, v4

    goto/16 :goto_7

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    iget-object v4, v2, Lcq2;->g:LYE1;

    iget-object v5, v2, Lcq2;->f:LTE1;

    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_4

    :cond_3
    iget-object v4, v2, Lcq2;->g:LYE1;

    iget-object v5, v2, Lcq2;->f:LTE1;

    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V

    check-cast v0, LNv;

    iget-object v0, v0, LNv;->a:Ljava/lang/Object;

    goto :goto_2

    :cond_4
    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V

    new-instance v0, LTE1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    new-instance v4, LYE1;

    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    move-object v15, v2

    move-object v2, v0

    move-object v0, v15

    move-object v15, v4

    :goto_1
    invoke-interface {v0}, LyF;->getContext()LHG;

    move-result-object v4

    invoke-static {v4}, Luh0;->C(LHG;)Z

    move-result v4

    if-eqz v4, :cond_e

    iget-boolean v4, v2, LTE1;->a:Z

    if-nez v4, :cond_8

    iput-object v2, v0, Lcq2;->f:LTE1;

    iput-object v15, v0, Lcq2;->g:LYE1;

    iput v13, v0, Lcq2;->j:I

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v3, v0}, Ljr;->D(Ljr;LAF;)Ljava/lang/Object;

    move-result-object v4

    if-ne v4, v8, :cond_5

    goto/16 :goto_9

    :cond_5
    move-object v5, v2

    move-object v2, v0

    move-object v0, v4

    move-object v4, v15

    :goto_2
    invoke-static {v0}, LNv;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LYp2;

    if-nez v0, :cond_6

    goto/16 :goto_8

    :cond_6
    new-instance v6, LZp2;

    invoke-direct {v6, v0}, LZp2;-><init>(LYp2;)V

    :cond_7
    move-object v15, v4

    goto/16 :goto_5

    :cond_8
    new-instance v4, LhP1;

    invoke-interface {v0}, LyF;->getContext()LHG;

    move-result-object v5

    invoke-direct {v4, v5}, LhP1;-><init>(LHG;)V

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-object v5, v2

    new-instance v2, LTs;

    move-object/from16 v17, v4

    sget-object v4, Lfr;->b:Lfr;

    const/4 v6, 0x3

    invoke-static {v6, v4}, LCg2;->p(ILjava/lang/Object;)V

    move-object v7, v5

    sget-object v5, Lgr;->b:Lgr;

    invoke-static {v6, v5}, LCg2;->p(ILjava/lang/Object;)V

    const/4 v6, 0x0

    move-object/from16 v16, v7

    const/16 v7, 0x1d

    move-object/from16 v24, v16

    invoke-direct/range {v2 .. v7}, LTs;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    new-instance v4, Ldq2;

    invoke-direct {v4, v11, v14}, LP32;-><init>(ILyF;)V

    new-instance v16, LfP1;

    iget-object v5, v2, LTs;->b:Ljava/lang/Object;

    iget-object v6, v2, LTs;->c:Ljava/lang/Object;

    move-object/from16 v19, v6

    check-cast v19, LHe0;

    iget-object v6, v2, LTs;->d:Ljava/lang/Object;

    move-object/from16 v20, v6

    check-cast v20, LHe0;

    iget-object v2, v2, LTs;->e:Ljava/lang/Object;

    move-object/from16 v23, v2

    check-cast v23, LHe0;

    const/16 v21, 0x0

    move-object/from16 v22, v4

    move-object/from16 v18, v5

    invoke-direct/range {v16 .. v23}, LfP1;-><init>(LhP1;Ljava/lang/Object;LHe0;LHe0;LpV;LP32;LHe0;)V

    move-object/from16 v4, v16

    move-object/from16 v2, v17

    invoke-virtual {v2, v4, v12}, LhP1;->f(LfP1;Z)V

    new-instance v4, Leq2;

    invoke-direct {v4, v13, v14}, LP32;-><init>(ILyF;)V

    new-instance v18, Lme1;

    invoke-direct/range {v18 .. v18}, Ljava/lang/Object;-><init>()V

    sget-object v5, Lle1;->b:Lle1;

    invoke-static {v10, v5}, LCg2;->p(ILjava/lang/Object;)V

    sget-object v20, Llf0;->c:Llf0;

    new-instance v16, LfP1;

    sget-object v21, Lbz0;->h:LpV;

    const/16 v23, 0x0

    move-object/from16 v22, v4

    move-object/from16 v19, v5

    invoke-direct/range {v16 .. v23}, LfP1;-><init>(LhP1;Ljava/lang/Object;LHe0;LHe0;LpV;LP32;LHe0;)V

    move-object/from16 v4, v16

    invoke-virtual {v2, v4, v12}, LhP1;->f(LfP1;Z)V

    move-object/from16 v5, v24

    iput-object v5, v0, Lcq2;->f:LTE1;

    iput-object v15, v0, Lcq2;->g:LYE1;

    iput v11, v0, Lcq2;->j:I

    sget-object v4, LhP1;->f:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    invoke-virtual {v4, v2}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    instance-of v4, v4, LfP1;

    if-eqz v4, :cond_9

    invoke-virtual {v2, v0}, LhP1;->c(LAF;)Ljava/lang/Object;

    move-result-object v2

    goto :goto_3

    :cond_9
    invoke-virtual {v2, v0}, LhP1;->d(LAF;)Ljava/lang/Object;

    move-result-object v2

    :goto_3
    if-ne v2, v8, :cond_a

    goto :goto_9

    :cond_a
    move-object v4, v2

    move-object v2, v0

    move-object v0, v4

    move-object v4, v15

    :goto_4
    move-object v6, v0

    check-cast v6, Lbq2;

    if-nez v6, :cond_7

    goto :goto_8

    :goto_5
    :try_start_1
    instance-of v0, v6, LZp2;

    if-eqz v0, :cond_c

    check-cast v6, LZp2;

    iget-object v0, v6, LZp2;->a:LYp2;

    invoke-static {v5, v15, v0}, Lfq2;->b(LTE1;LYE1;LYp2;)V

    :cond_b
    :goto_6
    move-object v0, v2

    move-object v2, v5

    goto/16 :goto_1

    :catch_1
    move-exception v0

    goto :goto_7

    :cond_c
    sget-object v0, Laq2;->a:Laq2;

    invoke-virtual {v6, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_d

    iput-object v5, v2, Lcq2;->f:LTE1;

    iput-object v15, v2, Lcq2;->g:LYE1;

    iput v10, v2, Lcq2;->j:I

    invoke-static {v1, v15, v5, v2}, Lfq2;->c(Lfq2;LYE1;LTE1;Lcq2;)LTi2;

    if-ne v9, v8, :cond_b

    goto :goto_9

    :cond_d
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v0
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_2
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    :goto_7
    const-string v4, "VpnAnalysisProgressController"

    const-string v6, "VPN analysis event failed; returning event loop to idle"

    invoke-static {v4, v6, v0}, Lio/sentry/android/core/S;->A(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    iput-boolean v12, v5, LTE1;->a:Z

    iput-object v14, v15, LYE1;->a:Ljava/lang/Object;

    goto :goto_6

    :catch_2
    move-exception v0

    throw v0

    :cond_e
    :goto_8
    move-object v8, v9

    :goto_9
    return-object v8
.end method

.method public static final b(LTE1;LYE1;LYp2;)V
    .locals 2

    sget-object v0, LWp2;->a:LWp2;

    invoke-virtual {p2, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    const/4 p2, 0x1

    iput-boolean p2, p0, LTE1;->a:Z

    iput-object v1, p1, LYE1;->a:Ljava/lang/Object;

    return-void

    :cond_0
    sget-object v0, LXp2;->a:LXp2;

    invoke-virtual {p2, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_1

    const/4 p2, 0x0

    iput-boolean p2, p0, LTE1;->a:Z

    iput-object v1, p1, LYE1;->a:Ljava/lang/Object;

    return-void

    :cond_1
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p0
.end method

.method public static final c(Lfq2;LYE1;LTE1;Lcq2;)LTi2;
    .locals 10

    iget-object v0, p0, Lfq2;->e:Ljr;

    iget-object v1, p0, Lfq2;->b:LGg;

    invoke-static {}, Lcom/app/gamebooster/Utils;->getPingProgress()Ljava/lang/String;

    move-result-object v2

    const-string v3, "NativeVpnAnalysisProgressReading"

    const/4 v4, 0x0

    if-eqz v2, :cond_1

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v5

    if-nez v5, :cond_0

    goto :goto_0

    :cond_0
    :try_start_0
    new-instance v5, Lorg/json/JSONObject;

    invoke-direct {v5, v2}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    new-instance v2, Lgq2;

    const-string v6, "progress"

    invoke-virtual {v5, v6}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    move-result v6

    const-string v7, "total_bridges"

    invoke-virtual {v5, v7}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    move-result v7

    const-string v8, "pinged_bridges"

    invoke-virtual {v5, v8}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    move-result v8

    const-string v9, "is_finished"

    invoke-virtual {v5, v9}, Lorg/json/JSONObject;->getBoolean(Ljava/lang/String;)Z

    move-result v5

    invoke-direct {v2, v6, v7, v8, v5}, Lgq2;-><init>(IIIZ)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception v2

    const-string v5, "Failed to parse ping progress snapshot"

    invoke-static {v3, v5, v2}, Lio/sentry/android/core/S;->A(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :cond_1
    :goto_0
    move-object v2, v4

    :goto_1
    invoke-interface {p3}, LyF;->getContext()LHG;

    move-result-object v5

    invoke-static {v5}, Luh0;->C(LHG;)Z

    move-result v5

    sget-object v6, LTi2;->a:LTi2;

    if-nez v5, :cond_2

    goto/16 :goto_4

    :cond_2
    invoke-virtual {v0}, Ljr;->n()Ljava/lang/Object;

    move-result-object v5

    invoke-static {v5}, LNv;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LYp2;

    if-eqz v5, :cond_3

    invoke-static {p2, p1, v5}, Lfq2;->b(LTE1;LYE1;LYp2;)V

    return-object v6

    :cond_3
    if-nez v2, :cond_4

    goto :goto_4

    :cond_4
    iget v5, v2, Lgq2;->a:I

    iget-object v7, p1, LYE1;->a:Ljava/lang/Object;

    check-cast v7, Lgq2;

    if-eqz v7, :cond_5

    iget v8, v7, Lgq2;->a:I

    if-ge v5, v8, :cond_5

    goto :goto_4

    :cond_5
    invoke-virtual {v2, v7}, Lgq2;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_6

    goto :goto_4

    :cond_6
    iget-object v7, p0, Lfq2;->a:LV;

    invoke-virtual {v7, v2}, LV;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    iput-object v2, p1, LYE1;->a:Ljava/lang/Object;

    iget-boolean v2, v2, Lgq2;->d:Z

    if-nez v2, :cond_7

    goto :goto_4

    :cond_7
    const/16 v2, 0x64

    const/4 v7, 0x0

    if-eq v5, v2, :cond_8

    const-string p0, "unsuccessful"

    invoke-virtual {v1, p0, v4}, LGg;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iput-boolean v7, p2, LTE1;->a:Z

    iput-object v4, p1, LYE1;->a:Ljava/lang/Object;

    return-object v6

    :cond_8
    invoke-static {}, Lcom/app/gamebooster/Utils;->getRateLimitResult()Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_a

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v5

    if-nez v5, :cond_9

    goto :goto_2

    :cond_9
    :try_start_1
    new-instance v5, Lorg/json/JSONObject;

    invoke-direct {v5, v2}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    new-instance v2, Lhy1;

    const-string v8, "limited"

    invoke-virtual {v5, v8}, Lorg/json/JSONObject;->getBoolean(Ljava/lang/String;)Z

    move-result v8

    const-string v9, "method"

    invoke-virtual {v5, v9}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    move-result v5

    invoke-direct {v2, v8, v5}, Lhy1;-><init>(ZI)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_3

    :catch_1
    move-exception v2

    const-string v5, "Failed to parse rate limit result"

    invoke-static {v3, v5, v2}, Lio/sentry/android/core/S;->A(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :cond_a
    :goto_2
    move-object v2, v4

    :goto_3
    invoke-interface {p3}, LyF;->getContext()LHG;

    move-result-object p3

    invoke-static {p3}, Luh0;->C(LHG;)Z

    move-result p3

    if-nez p3, :cond_b

    :goto_4
    return-object v6

    :cond_b
    invoke-virtual {v0}, Ljr;->n()Ljava/lang/Object;

    move-result-object p3

    invoke-static {p3}, LNv;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, LYp2;

    if-eqz p3, :cond_c

    invoke-static {p2, p1, p3}, Lfq2;->b(LTE1;LYE1;LYp2;)V

    return-object v6

    :cond_c
    if-eqz v2, :cond_d

    iget-boolean p3, v2, Lhy1;->a:Z

    const/4 v0, 0x1

    if-ne p3, v0, :cond_d

    const-string p0, "rate_limit"

    invoke-virtual {v1, p0, v2}, LGg;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_5

    :cond_d
    const-string p3, "success"

    invoke-virtual {v1, p3, v4}, LGg;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object p0, p0, Lfq2;->c:Lp8;

    invoke-virtual {p0}, Lp8;->invoke()Ljava/lang/Object;

    :goto_5
    iput-boolean v7, p2, LTE1;->a:Z

    iput-object v4, p1, LYE1;->a:Ljava/lang/Object;

    return-object v6
.end method
