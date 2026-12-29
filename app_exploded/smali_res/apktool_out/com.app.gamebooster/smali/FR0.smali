.class public final LFR0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:I

.field public final b:I

.field public final c:J

.field public final d:Lkotlin/jvm/functions/Function2;

.field public final e:Lj41;

.field public final f:Ljava/util/ArrayList;

.field public final g:Lj41;

.field public final h:Ljr;


# direct methods
.method public constructor <init>(LSG;IIJLkotlin/jvm/functions/Function2;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LSG;",
            "IIJ",
            "Lkotlin/jvm/functions/Function2;",
            ")V"
        }
    .end annotation

    const-string v0, "scope"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "onExport"

    invoke-static {p6, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p2, p0, LFR0;->a:I

    iput p3, p0, LFR0;->b:I

    iput-wide p4, p0, LFR0;->c:J

    iput-object p6, p0, LFR0;->d:Lkotlin/jvm/functions/Function2;

    new-instance p2, Lj41;

    invoke-direct {p2}, Lj41;-><init>()V

    iput-object p2, p0, LFR0;->e:Lj41;

    new-instance p2, Ljava/util/ArrayList;

    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    iput-object p2, p0, LFR0;->f:Ljava/util/ArrayList;

    new-instance p2, Lj41;

    invoke-direct {p2}, Lj41;-><init>()V

    iput-object p2, p0, LFR0;->g:Lj41;

    const/4 p2, -0x1

    const/4 p3, 0x6

    const/4 p4, 0x0

    invoke-static {p2, p3, p4}, Luh0;->a(IILcr;)Ljr;

    move-result-object p2

    iput-object p2, p0, LFR0;->h:Ljr;

    new-instance p2, LFR0$a;

    invoke-direct {p2, p0, p4}, LFR0$a;-><init>(LFR0;LyF;)V

    const/4 p3, 0x3

    invoke-static {p1, p4, p4, p2, p3}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    return-void
.end method


# virtual methods
.method public final a(LAF;)Ljava/lang/Object;
    .locals 9

    instance-of v0, p1, LGR0;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, LGR0;

    iget v1, v0, LGR0;->k:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LGR0;->k:I

    goto :goto_0

    :cond_0
    new-instance v0, LGR0;

    invoke-direct {v0, p0, p1}, LGR0;-><init>(LFR0;LyF;)V

    :goto_0
    iget-object p1, v0, LGR0;->i:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LGR0;->k:I

    const/4 v3, 0x3

    const/4 v4, 0x2

    const/4 v5, 0x1

    const/4 v6, 0x0

    if-eqz v2, :cond_4

    if-eq v2, v5, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v3, :cond_1

    iget-object v0, v0, LGR0;->f:Ljava/lang/Object;

    check-cast v0, Lkotlinx/coroutines/sync/Mutex;

    :try_start_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_5

    :catchall_0
    move-exception p1

    goto/16 :goto_8

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object v2, v0, LGR0;->h:Lj41;

    iget-object v4, v0, LGR0;->g:Lkotlinx/coroutines/sync/Mutex;

    iget-object v5, v0, LGR0;->f:Ljava/lang/Object;

    check-cast v5, LFR0;

    :try_start_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    move-object p1, v4

    goto :goto_2

    :catchall_1
    move-exception p1

    move-object v0, v4

    goto/16 :goto_8

    :cond_3
    iget-object v2, v0, LGR0;->g:Lkotlinx/coroutines/sync/Mutex;

    iget-object v5, v0, LGR0;->f:Ljava/lang/Object;

    check-cast v5, LFR0;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    move-object p1, v2

    goto :goto_1

    :cond_4
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iput-object p0, v0, LGR0;->f:Ljava/lang/Object;

    iget-object p1, p0, LFR0;->g:Lj41;

    iput-object p1, v0, LGR0;->g:Lkotlinx/coroutines/sync/Mutex;

    iput v5, v0, LGR0;->k:I

    invoke-virtual {p1, v0}, Lj41;->e(LyF;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v1, :cond_5

    goto :goto_4

    :cond_5
    move-object v5, p0

    :goto_1
    :try_start_2
    iget-object v2, v5, LFR0;->e:Lj41;

    iput-object v5, v0, LGR0;->f:Ljava/lang/Object;

    iput-object p1, v0, LGR0;->g:Lkotlinx/coroutines/sync/Mutex;

    iput-object v2, v0, LGR0;->h:Lj41;

    iput v4, v0, LGR0;->k:I

    invoke-virtual {v2, v0}, Lj41;->e(LyF;)Ljava/lang/Object;

    move-result-object v4
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_3

    if-ne v4, v1, :cond_6

    goto :goto_4

    :cond_6
    :goto_2
    :try_start_3
    iget-object v4, v5, LFR0;->f:Ljava/util/ArrayList;

    invoke-virtual {v4}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v7

    if-eqz v7, :cond_7

    sget-object v4, Ls00;->a:Ls00;

    goto :goto_3

    :catchall_2
    move-exception v0

    goto :goto_7

    :cond_7
    invoke-static {v4}, Ltz;->u1(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v7

    invoke-virtual {v4}, Ljava/util/ArrayList;->clear()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    move-object v4, v7

    :goto_3
    :try_start_4
    invoke-virtual {v2, v6}, Lj41;->g(Ljava/lang/Object;)V

    invoke-interface {v4}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_9

    iget-object v2, v5, LFR0;->d:Lkotlin/jvm/functions/Function2;

    iput-object p1, v0, LGR0;->f:Ljava/lang/Object;

    iput-object v6, v0, LGR0;->g:Lkotlinx/coroutines/sync/Mutex;

    iput-object v6, v0, LGR0;->h:Lj41;

    iput v3, v0, LGR0;->k:I

    invoke-interface {v2, v4, v0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    if-ne v0, v1, :cond_8

    :goto_4
    return-object v1

    :cond_8
    move-object v0, p1

    :goto_5
    move-object p1, v0

    goto :goto_6

    :catchall_3
    move-exception v0

    move-object v8, v0

    move-object v0, p1

    move-object p1, v8

    goto :goto_8

    :cond_9
    :goto_6
    check-cast p1, Lj41;

    invoke-virtual {p1, v6}, Lj41;->g(Ljava/lang/Object;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :goto_7
    :try_start_5
    invoke-virtual {v2, v6}, Lj41;->g(Ljava/lang/Object;)V

    throw v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    :goto_8
    check-cast v0, Lj41;

    invoke-virtual {v0, v6}, Lj41;->g(Ljava/lang/Object;)V

    throw p1
.end method

.method public final b(LD00;LAF;)Ljava/lang/Object;
    .locals 7

    instance-of v0, p2, LHR0;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, LHR0;

    iget v1, v0, LHR0;->k:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LHR0;->k:I

    goto :goto_0

    :cond_0
    new-instance v0, LHR0;

    invoke-direct {v0, p0, p2}, LHR0;-><init>(LFR0;LyF;)V

    :goto_0
    iget-object p2, v0, LHR0;->i:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LHR0;->k:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p1, v0, LHR0;->h:Lj41;

    iget-object v1, v0, LHR0;->g:Ljava/lang/Object;

    iget-object v0, v0, LHR0;->f:LFR0;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    move-object p2, p1

    move-object p1, v1

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    iput-object p0, v0, LHR0;->f:LFR0;

    iput-object p1, v0, LHR0;->g:Ljava/lang/Object;

    iget-object p2, p0, LFR0;->e:Lj41;

    iput-object p2, v0, LHR0;->h:Lj41;

    iput v3, v0, LHR0;->k:I

    invoke-virtual {p2, v0}, Lj41;->e(LyF;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v1, :cond_3

    return-object v1

    :cond_3
    move-object v0, p0

    :goto_1
    const/4 v1, 0x0

    :try_start_0
    iget-object v2, v0, LFR0;->f:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v4

    iget v5, v0, LFR0;->a:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    sget-object v6, LTi2;->a:LTi2;

    if-lt v4, v5, :cond_4

    invoke-virtual {p2, v1}, Lj41;->g(Ljava/lang/Object;)V

    return-object v6

    :cond_4
    :try_start_1
    invoke-virtual {v2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result p1

    iget v2, v0, LFR0;->b:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-lt p1, v2, :cond_5

    goto :goto_2

    :cond_5
    const/4 v3, 0x0

    :goto_2
    invoke-virtual {p2, v1}, Lj41;->g(Ljava/lang/Object;)V

    if-eqz v3, :cond_6

    iget-object p1, v0, LFR0;->h:Ljr;

    invoke-interface {p1, v6}, LhQ1;->l(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_6
    return-object v6

    :catchall_0
    move-exception p1

    invoke-virtual {p2, v1}, Lj41;->g(Ljava/lang/Object;)V

    throw p1
.end method
