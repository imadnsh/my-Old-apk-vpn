.class public final Lt72;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:Ljava/lang/Throwable;

.field public g:I

.field public final synthetic h:Lu72;

.field public final synthetic i:Ln72;


# direct methods
.method public constructor <init>(Lu72;Ln72;LyF;)V
    .locals 0

    iput-object p1, p0, Lt72;->h:Lu72;

    iput-object p2, p0, Lt72;->i:Ln72;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance p1, Lt72;

    iget-object v0, p0, Lt72;->h:Lu72;

    iget-object v1, p0, Lt72;->i:Ln72;

    invoke-direct {p1, v0, v1, p2}, Lt72;-><init>(Lu72;Ln72;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lt72;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lt72;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lt72;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lt72;->g:I

    sget-object v2, LTi2;->a:LTi2;

    const/4 v3, 0x4

    const/4 v4, 0x3

    const/4 v5, 0x2

    const/4 v6, 0x1

    iget-object v7, p0, Lt72;->h:Lu72;

    if-eqz v1, :cond_4

    if-eq v1, v6, :cond_3

    if-eq v1, v5, :cond_2

    if-eq v1, v4, :cond_1

    if-eq v1, v3, :cond_0

    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_0
    iget-object v0, p0, Lt72;->f:Ljava/lang/Throwable;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_5

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_2

    :cond_2
    :try_start_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_3

    :cond_3
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :cond_4
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    :try_start_1
    iget-object p1, v7, Lu72;->d:Lg82;

    if-eqz p1, :cond_5

    iput v6, p0, Lt72;->g:I

    invoke-virtual {p1, p0}, Lg82;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_5

    goto :goto_4

    :cond_5
    :goto_0
    iget-object p1, p0, Lt72;->i:Ln72;

    iput v5, p0, Lt72;->g:I

    invoke-interface {p1, v7, p0}, Ln72;->a(Lc72;LP32;)Ljava/lang/Object;

    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-ne p1, v0, :cond_6

    goto :goto_4

    :cond_6
    :goto_1
    iget-object p1, v7, Lu72;->e:Lh82;

    if-eqz p1, :cond_7

    iput v4, p0, Lt72;->g:I

    invoke-virtual {p1, p0}, Lh82;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    if-ne v2, v0, :cond_7

    goto :goto_4

    :cond_7
    :goto_2
    return-object v2

    :goto_3
    iget-object v1, v7, Lu72;->e:Lh82;

    if-eqz v1, :cond_9

    iput-object p1, p0, Lt72;->f:Ljava/lang/Throwable;

    iput v3, p0, Lt72;->g:I

    invoke-virtual {v1, p0}, Lh82;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    if-ne v2, v0, :cond_8

    :goto_4
    return-object v0

    :cond_8
    move-object v0, p1

    :goto_5
    move-object p1, v0

    :cond_9
    throw p1
.end method
