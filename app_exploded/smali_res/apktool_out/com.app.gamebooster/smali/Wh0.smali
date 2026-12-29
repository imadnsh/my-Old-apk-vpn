.class public final LWh0;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:Lkotlinx/coroutines/sync/Mutex;

.field public g:LQh0;

.field public h:LTE1;

.field public i:LYE1;

.field public j:I

.field public final synthetic k:LQh0;

.field public final synthetic l:LTE1;

.field public final synthetic m:LYE1;


# direct methods
.method public constructor <init>(LQh0;LTE1;LYE1;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LQh0;",
            "LTE1;",
            "LYE1;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, LWh0;->k:LQh0;

    iput-object p2, p0, LWh0;->l:LTE1;

    iput-object p3, p0, LWh0;->m:LYE1;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 3

    new-instance p1, LWh0;

    iget-object v0, p0, LWh0;->l:LTE1;

    iget-object v1, p0, LWh0;->m:LYE1;

    iget-object v2, p0, LWh0;->k:LQh0;

    invoke-direct {p1, v2, v0, v1, p2}, LWh0;-><init>(LQh0;LTE1;LYE1;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LWh0;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LWh0;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LWh0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LWh0;->j:I

    const/4 v2, 0x2

    const/4 v3, 0x1

    const/4 v4, 0x0

    if-eqz v1, :cond_2

    if-eq v1, v3, :cond_1

    if-ne v1, v2, :cond_0

    iget-object v0, p0, LWh0;->f:Lkotlinx/coroutines/sync/Mutex;

    :try_start_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Lkotlinx/coroutines/TimeoutCancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_3

    :catchall_0
    move-exception p1

    goto/16 :goto_5

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    iget-object v1, p0, LWh0;->i:LYE1;

    iget-object v5, p0, LWh0;->h:LTE1;

    iget-object v6, p0, LWh0;->g:LQh0;

    iget-object v7, p0, LWh0;->f:Lkotlinx/coroutines/sync/Mutex;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    move-object p1, v7

    goto :goto_0

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object v6, p0, LWh0;->k:LQh0;

    iget-object p1, v6, LQh0;->d:Lj41;

    iput-object p1, p0, LWh0;->f:Lkotlinx/coroutines/sync/Mutex;

    iput-object v6, p0, LWh0;->g:LQh0;

    iget-object v5, p0, LWh0;->l:LTE1;

    iput-object v5, p0, LWh0;->h:LTE1;

    iget-object v1, p0, LWh0;->m:LYE1;

    iput-object v1, p0, LWh0;->i:LYE1;

    iput v3, p0, LWh0;->j:I

    invoke-virtual {p1, p0}, Lj41;->e(LyF;)Ljava/lang/Object;

    move-result-object v7

    if-ne v7, v0, :cond_3

    goto :goto_2

    :cond_3
    :goto_0
    :try_start_1
    iget-object v7, v6, LQh0;->f:LYh0;

    if-eqz v7, :cond_7

    iget-object v0, v6, LQh0;->h:Landroid/location/Location;

    if-eqz v0, :cond_4

    iget-object v0, v6, LQh0;->e:LF20;

    new-instance v1, LUh0;

    invoke-direct {v1, v6}, LUh0;-><init>(LQh0;)V

    invoke-virtual {v0, v1}, LF20;->a(Lkotlin/jvm/functions/Function1;)V

    goto :goto_1

    :catchall_1
    move-exception v0

    move-object v9, v0

    move-object v0, p1

    move-object p1, v9

    goto :goto_5

    :cond_4
    invoke-virtual {v6}, LQh0;->getLastLocation()Landroid/location/Location;

    move-result-object v0

    if-eqz v0, :cond_5

    invoke-static {v6, v0}, LQh0;->a(LQh0;Landroid/location/Location;)V

    :cond_5
    :goto_1
    iget-object v0, v6, LQh0;->g:LQh0$d;

    if-eqz v0, :cond_6

    invoke-virtual {v0, v3}, LQh0$d;->c(Z)V

    :cond_6
    iput-boolean v3, v5, LTE1;->a:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_4

    :cond_7
    :try_start_2
    sget-object v3, LQh0;->i:LQh0$a;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget v3, LQh0;->j:I

    int-to-long v7, v3

    new-instance v3, LVh0;

    invoke-direct {v3, v1, v6, v5, v4}, LVh0;-><init>(LYE1;LQh0;LTE1;LyF;)V

    iput-object p1, p0, LWh0;->f:Lkotlinx/coroutines/sync/Mutex;

    iput-object v4, p0, LWh0;->g:LQh0;

    iput-object v4, p0, LWh0;->h:LTE1;

    iput-object v4, p0, LWh0;->i:LYE1;

    iput v2, p0, LWh0;->j:I

    invoke-static {v7, v8, v3, p0}, LC90;->l0(JLkotlin/jvm/functions/Function2;LAF;)Ljava/lang/Object;

    move-result-object v1
    :try_end_2
    .catch Lkotlinx/coroutines/TimeoutCancellationException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    if-ne v1, v0, :cond_8

    :goto_2
    return-object v0

    :cond_8
    move-object v0, p1

    :goto_3
    move-object p1, v0

    goto :goto_4

    :catch_0
    move-object v0, p1

    :catch_1
    :try_start_3
    const-string p1, "Location permission exists but GoogleApiClient timed out. Maybe related to mismatch google-play aar versions."

    invoke-static {p1, v4}, LPS0;->g(Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    goto :goto_3

    :goto_4
    check-cast p1, Lj41;

    invoke-virtual {p1, v4}, Lj41;->g(Ljava/lang/Object;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :goto_5
    check-cast v0, Lj41;

    invoke-virtual {v0, v4}, Lj41;->g(Ljava/lang/Object;)V

    throw p1
.end method
