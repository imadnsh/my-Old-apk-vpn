.class public final Lbh0;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public final synthetic g:Landroid/content/Context;

.field public final synthetic h:Lch0;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lch0;LyF;)V
    .locals 0

    iput-object p1, p0, Lbh0;->g:Landroid/content/Context;

    iput-object p2, p0, Lbh0;->h:Lch0;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance p1, Lbh0;

    iget-object v0, p0, Lbh0;->g:Landroid/content/Context;

    iget-object v1, p0, Lbh0;->h:Lch0;

    invoke-direct {p1, v0, v1, p2}, Lbh0;-><init>(Landroid/content/Context;Lch0;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lbh0;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lbh0;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lbh0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lbh0;->f:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    :try_start_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lbh0;->g:Landroid/content/Context;

    iget-object v1, p0, Lbh0;->h:Lch0;

    :try_start_1
    new-instance v3, LVg0;

    invoke-direct {v3, p1}, LVg0;-><init>(Landroid/content/Context;)V

    invoke-virtual {v1}, Lch0;->b()LLg0;

    move-result-object p1

    iput v2, p0, Lbh0;->f:I

    invoke-virtual {v3, v1, p1, p0}, LVg0;->c(Lch0;LLg0;Lbh0;)Ljava/lang/Object;

    move-result-object p1
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-ne p1, v0, :cond_2

    return-object v0

    :goto_0
    const-string v0, "GlanceAppWidget"

    const-string v1, "Error in Glance App Widget"

    invoke-static {v0, v1, p1}, Lio/sentry/android/core/S;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :catch_0
    :cond_2
    :goto_1
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
