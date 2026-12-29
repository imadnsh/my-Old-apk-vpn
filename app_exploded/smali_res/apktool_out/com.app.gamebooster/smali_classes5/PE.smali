.class public final LPE;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:LQE;

.field public final synthetic i:Lnk2;

.field public final synthetic j:LJq;

.field public final synthetic k:J


# direct methods
.method public constructor <init>(LQE;Lnk2;LJq;JLyF;)V
    .locals 0

    iput-object p1, p0, LPE;->h:LQE;

    iput-object p2, p0, LPE;->i:Lnk2;

    iput-object p3, p0, LPE;->j:LJq;

    iput-wide p4, p0, LPE;->k:J

    const/4 p1, 0x2

    invoke-direct {p0, p1, p6}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 7

    new-instance v0, LPE;

    iget-object v3, p0, LPE;->j:LJq;

    iget-wide v4, p0, LPE;->k:J

    iget-object v1, p0, LPE;->h:LQE;

    iget-object v2, p0, LPE;->i:Lnk2;

    move-object v6, p2

    invoke-direct/range {v0 .. v6}, LPE;-><init>(LQE;Lnk2;LJq;JLyF;)V

    iput-object p1, v0, LPE;->g:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LPE;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LPE;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LPE;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    iget-object v2, p0, LPE;->h:LQE;

    iget-object v8, v2, LQE;->f:Lty2;

    sget-object v9, LTG;->a:LTG;

    iget v0, p0, LPE;->f:I

    const/4 v10, 0x1

    const/4 v11, 0x0

    const/4 v12, 0x0

    if-eqz v0, :cond_1

    if-ne v0, v10, :cond_0

    :try_start_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    move-object p1, v0

    goto :goto_2

    :catch_0
    move-exception v0

    move-object p1, v0

    move-object v12, p1

    goto :goto_1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LPE;->g:Ljava/lang/Object;

    check-cast p1, LSG;

    invoke-interface {p1}, LSG;->getCoroutineContext()LHG;

    move-result-object p1

    invoke-static {p1}, Luh0;->y(LHG;)LZA0;

    move-result-object v6

    :try_start_1
    iput-boolean v10, v2, LQE;->i:Z

    iget-object p1, v2, LQE;->b:LlO1;

    sget-object v13, LZ31;->a:LZ31;

    new-instance v0, LOE;

    iget-object v1, p0, LPE;->i:Lnk2;

    iget-object v3, p0, LPE;->j:LJq;

    iget-wide v4, p0, LPE;->k:J

    const/4 v7, 0x0

    invoke-direct/range {v0 .. v7}, LOE;-><init>(Lnk2;LQE;LJq;JLZA0;LyF;)V

    iput v10, p0, LPE;->f:I

    invoke-virtual {p1, v13, v0, p0}, LlO1;->f(LZ31;Lkotlin/jvm/functions/Function2;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v9, :cond_2

    return-object v9

    :cond_2
    :goto_0
    invoke-virtual {v8}, Lty2;->i()V
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    iput-boolean v11, v2, LQE;->i:Z

    invoke-virtual {v8, v12}, Lty2;->d(Ljava/util/concurrent/CancellationException;)V

    iput-boolean v11, v2, LQE;->g:Z

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :goto_1
    :try_start_2
    throw v12
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :goto_2
    iput-boolean v11, v2, LQE;->i:Z

    invoke-virtual {v8, v12}, Lty2;->d(Ljava/util/concurrent/CancellationException;)V

    iput-boolean v11, v2, LQE;->g:Z

    throw p1
.end method
