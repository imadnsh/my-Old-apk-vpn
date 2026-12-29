.class public final Lze1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public f:I

.field public final synthetic g:Lve1;


# direct methods
.method public constructor <init>(Lve1;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lve1;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lze1;->g:Lve1;

    const/4 p1, 0x1

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(LyF;)LyF;
    .locals 2

    new-instance v0, Lze1;

    iget-object v1, p0, Lze1;->g:Lve1;

    invoke-direct {v0, v1, p1}, Lze1;-><init>(Lve1;LyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, LyF;

    invoke-virtual {p0, p1}, Lze1;->create(LyF;)LyF;

    move-result-object p1

    check-cast p1, Lze1;

    sget-object v0, LTi2;->a:LTi2;

    invoke-virtual {p1, v0}, Lze1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lze1;->f:I

    const/4 v2, 0x1

    iget-object v3, p0, Lze1;->g:Lve1;

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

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

    goto :goto_3

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    :try_start_1
    const-string p1, "before-upload"

    invoke-static {v3, p1}, Lve1;->a(Lve1;Ljava/lang/String;)V

    iput v2, p0, Lze1;->f:I

    invoke-static {v3, p0}, Lve1;->b(Lve1;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    const-string p1, "after-cleanup"

    invoke-static {v3, p1}, Lve1;->a(Lve1;Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_2

    :goto_1
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "OneSignal: Crash uploader failed to start: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {p1, v0, p1}, LGD0;->u(Ljava/lang/Throwable;Ljava/lang/StringBuilder;Ljava/lang/Throwable;)V

    :goto_2
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :goto_3
    throw p1
.end method
