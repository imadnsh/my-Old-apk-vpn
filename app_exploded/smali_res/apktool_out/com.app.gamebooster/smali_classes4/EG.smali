.class public final LEG;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:LP32;

.field public final synthetic i:LuF;

.field public final synthetic j:Landroid/content/BroadcastReceiver$PendingResult;


# direct methods
.method public constructor <init>(Lkotlin/jvm/functions/Function2;LuF;Landroid/content/BroadcastReceiver$PendingResult;LyF;)V
    .locals 0

    check-cast p1, LP32;

    iput-object p1, p0, LEG;->h:LP32;

    iput-object p2, p0, LEG;->i:LuF;

    iput-object p3, p0, LEG;->j:Landroid/content/BroadcastReceiver$PendingResult;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 4

    new-instance v0, LEG;

    iget-object v1, p0, LEG;->i:LuF;

    iget-object v2, p0, LEG;->j:Landroid/content/BroadcastReceiver$PendingResult;

    iget-object v3, p0, LEG;->h:LP32;

    invoke-direct {v0, v3, v1, v2, p2}, LEG;-><init>(Lkotlin/jvm/functions/Function2;LuF;Landroid/content/BroadcastReceiver$PendingResult;LyF;)V

    iput-object p1, v0, LEG;->g:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LEG;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LEG;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LEG;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LEG;->f:I

    const/4 v2, 0x0

    const-string v3, "Error thrown when trying to finish broadcast"

    iget-object v4, p0, LEG;->j:Landroid/content/BroadcastReceiver$PendingResult;

    const-string v5, "GlanceAppWidget"

    iget-object v6, p0, LEG;->i:LuF;

    const/4 v7, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v7, :cond_0

    :try_start_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :catch_0
    move-exception p1

    goto :goto_4

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LEG;->g:Ljava/lang/Object;

    check-cast p1, LSG;

    :try_start_1
    iget-object v1, p0, LEG;->h:LP32;

    iput v7, p0, LEG;->f:I

    invoke-interface {v1, p1, p0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    :try_start_2
    invoke-static {v6, v2}, LZI;->k(LSG;Ljava/util/concurrent/CancellationException;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    goto :goto_2

    :catchall_1
    move-exception p1

    goto :goto_6

    :goto_1
    :try_start_3
    const-string v0, "BroadcastReceiver execution failed"

    invoke-static {v5, v0, p1}, Lio/sentry/android/core/S;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    goto :goto_0

    :goto_2
    :try_start_4
    invoke-virtual {v4}, Landroid/content/BroadcastReceiver$PendingResult;->finish()V
    :try_end_4
    .catch Ljava/lang/IllegalStateException; {:try_start_4 .. :try_end_4} :catch_1

    goto :goto_3

    :catch_1
    move-exception p1

    invoke-static {v5, v3, p1}, Lio/sentry/android/core/S;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :goto_3
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :catchall_2
    move-exception p1

    goto :goto_5

    :goto_4
    :try_start_5
    throw p1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    :goto_5
    :try_start_6
    invoke-static {v6, v2}, LZI;->k(LSG;Ljava/util/concurrent/CancellationException;)V

    throw p1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    :goto_6
    :try_start_7
    invoke-virtual {v4}, Landroid/content/BroadcastReceiver$PendingResult;->finish()V
    :try_end_7
    .catch Ljava/lang/IllegalStateException; {:try_start_7 .. :try_end_7} :catch_2

    goto :goto_7

    :catch_2
    move-exception v0

    invoke-static {v5, v3, v0}, Lio/sentry/android/core/S;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :goto_7
    throw p1
.end method
