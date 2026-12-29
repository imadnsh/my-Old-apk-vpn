.class public final LpA;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:LaB0;

.field public g:I

.field public synthetic h:Ljava/lang/Object;

.field public final synthetic i:Ly90;

.field public final synthetic j:Ly90;

.field public final synthetic k:LA90;

.field public final synthetic l:LP32;


# direct methods
.method public constructor <init>(Ly90;Ly90;LA90;LHe0;LyF;)V
    .locals 0

    iput-object p1, p0, LpA;->i:Ly90;

    iput-object p2, p0, LpA;->j:Ly90;

    iput-object p3, p0, LpA;->k:LA90;

    check-cast p4, LP32;

    iput-object p4, p0, LpA;->l:LP32;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 6

    new-instance v0, LpA;

    iget-object v3, p0, LpA;->k:LA90;

    iget-object v4, p0, LpA;->l:LP32;

    iget-object v1, p0, LpA;->i:Ly90;

    iget-object v2, p0, LpA;->j:Ly90;

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, LpA;-><init>(Ly90;Ly90;LA90;LHe0;LyF;)V

    iput-object p1, v0, LpA;->h:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LpA;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LpA;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LpA;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 19

    move-object/from16 v1, p0

    sget-object v0, LTG;->a:LTG;

    iget v2, v1, LpA;->g:I

    sget-object v3, LTi2;->a:LTi2;

    const/4 v4, 0x1

    const/4 v5, 0x0

    if-eqz v2, :cond_1

    if-ne v2, v4, :cond_0

    iget-object v2, v1, LpA;->f:LaB0;

    iget-object v0, v1, LpA;->h:Ljava/lang/Object;

    move-object v4, v0

    check-cast v4, LAD1;

    :try_start_0
    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Lkotlinx/coroutines/flow/internal/AbortFlowException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    goto/16 :goto_4

    :catch_0
    move-exception v0

    goto/16 :goto_3

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object v2, v1, LpA;->h:Ljava/lang/Object;

    check-cast v2, LSG;

    new-instance v6, LoA;

    iget-object v7, v1, LpA;->i:Ly90;

    invoke-direct {v6, v7, v5}, LoA;-><init>(Ly90;LyF;)V

    sget-object v7, Lcr;->a:Lcr;

    sget-object v8, LVG;->a:LVG;

    const/4 v9, 0x4

    const/4 v10, 0x0

    invoke-static {v10, v9, v7}, Luh0;->a(IILcr;)Ljr;

    move-result-object v7

    sget-object v9, Lp00;->a:Lp00;

    invoke-static {v2, v9}, LK8;->T(LSG;LHG;)LHG;

    move-result-object v9

    new-instance v14, Lws1;

    invoke-direct {v14, v9, v7}, Lws1;-><init>(LHG;Ljr;)V

    invoke-virtual {v14, v8, v14, v6}, Lq0;->i0(LVG;Lq0;Lkotlin/jvm/functions/Function2;)V

    invoke-static {}, Luh0;->c()LaB0;

    move-result-object v6

    new-instance v7, LH;

    const/16 v8, 0xa

    invoke-direct {v7, v6, v8}, LH;-><init>(Ljava/lang/Object;I)V

    invoke-interface {v14, v7}, LhQ1;->k(Lkotlin/jvm/functions/Function1;)V

    :try_start_1
    invoke-interface {v2}, LSG;->getCoroutineContext()LHG;

    move-result-object v12

    invoke-static {v12}, LHP;->S(LHG;)Ljava/lang/Object;

    move-result-object v13

    invoke-interface {v2}, LSG;->getCoroutineContext()LHG;

    move-result-object v2

    invoke-interface {v2, v6}, LHG;->plus(LHG;)LHG;

    move-result-object v2

    new-instance v10, LmA;

    iget-object v11, v1, LpA;->j:Ly90;

    iget-object v15, v1, LpA;->k:LA90;

    iget-object v7, v1, LpA;->l:LP32;
    :try_end_1
    .catch Lkotlinx/coroutines/flow/internal/AbortFlowException; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    const/16 v18, 0x0

    move-object/from16 v17, v6

    move-object/from16 v16, v7

    :try_start_2
    invoke-direct/range {v10 .. v18}, LmA;-><init>(Ly90;LHG;Ljava/lang/Object;Lws1;LA90;LHe0;LaB0;LyF;)V
    :try_end_2
    .catch Lkotlinx/coroutines/flow/internal/AbortFlowException; {:try_start_2 .. :try_end_2} :catch_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    :try_start_3
    iput-object v14, v1, LpA;->h:Ljava/lang/Object;

    iput-object v6, v1, LpA;->f:LaB0;

    iput v4, v1, LpA;->g:I

    invoke-static {v2}, LHP;->S(LHG;)Ljava/lang/Object;

    move-result-object v4

    invoke-static {v2, v3, v4, v10, v1}, Lth0;->d0(LHG;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object v2
    :try_end_3
    .catch Lkotlinx/coroutines/flow/internal/AbortFlowException; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    if-ne v2, v0, :cond_2

    return-object v0

    :cond_2
    move-object v4, v14

    :goto_0
    invoke-interface {v4, v5}, LAD1;->c(Ljava/util/concurrent/CancellationException;)V

    return-object v3

    :goto_1
    move-object v4, v14

    goto :goto_4

    :goto_2
    move-object v2, v6

    move-object v4, v14

    goto :goto_3

    :catchall_1
    move-exception v0

    goto :goto_1

    :catch_1
    move-exception v0

    goto :goto_2

    :catch_2
    move-exception v0

    move-object/from16 v6, v17

    goto :goto_2

    :goto_3
    :try_start_4
    iget-object v6, v0, Lkotlinx/coroutines/flow/internal/AbortFlowException;->a:Ljava/lang/Object;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    if-ne v6, v2, :cond_3

    invoke-interface {v4, v5}, LAD1;->c(Ljava/util/concurrent/CancellationException;)V

    return-object v3

    :cond_3
    :try_start_5
    throw v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    :goto_4
    invoke-interface {v4, v5}, LAD1;->c(Ljava/util/concurrent/CancellationException;)V

    throw v0
.end method
