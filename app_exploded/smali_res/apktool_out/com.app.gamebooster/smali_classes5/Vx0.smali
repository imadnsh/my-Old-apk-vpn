.class public final LVx0;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public final synthetic g:LWx0;


# direct methods
.method public constructor <init>(LWx0;LyF;)V
    .locals 0

    iput-object p1, p0, LVx0;->g:LWx0;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 1

    new-instance p1, LVx0;

    iget-object v0, p0, LVx0;->g:LWx0;

    invoke-direct {p1, v0, p2}, LVx0;-><init>(LWx0;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LVx0;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LVx0;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LVx0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LVx0;->f:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LVx0;->g:LWx0;

    invoke-virtual {p1}, LWx0;->a()V

    iget-object p1, p0, LVx0;->g:LWx0;

    iput v2, p0, LVx0;->f:I

    new-instance v1, Lnu;

    invoke-static {p0}, Lbv2;->y(LyF;)LyF;

    move-result-object v3

    invoke-direct {v1, v2, v3}, Lnu;-><init>(ILyF;)V

    invoke-virtual {v1}, Lnu;->t()V

    iget-object v2, p1, LWx0;->c:Ljava/lang/Object;

    monitor-enter v2

    const/16 v3, 0x14

    :try_start_0
    iput v3, p1, LWx0;->d:I

    iput-object v1, p1, LWx0;->f:Lnu;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v2

    new-instance v2, Lt7;

    const/16 v3, 0x1b

    invoke-direct {v2, p1, v3}, Lt7;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v1, v2}, Lnu;->v(Lkotlin/jvm/functions/Function1;)V

    invoke-virtual {v1}, Lnu;->s()Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :catchall_0
    move-exception p1

    monitor-exit v2

    throw p1
.end method
