.class public final LCl;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:Ljava/util/Iterator;

.field public g:I

.field public final synthetic h:Lzl;


# direct methods
.method public constructor <init>(Lzl;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzl;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, LCl;->h:Lzl;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 1

    new-instance p1, LCl;

    iget-object v0, p0, LCl;->h:Lzl;

    invoke-direct {p1, v0, p2}, LCl;-><init>(Lzl;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LCl;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LCl;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LCl;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LCl;->g:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    iget-object v1, p0, LCl;->f:Ljava/util/Iterator;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LCl;->h:Lzl;

    iget-object v1, p1, Lzl;->d:Ljava/lang/Object;

    monitor-enter v1

    const-wide/16 v3, 0x0

    :try_start_0
    iput-wide v3, p1, Lzl;->e:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v1

    iget-object p1, p0, LCl;->h:Lzl;

    iget-object p1, p1, Lzl;->b:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    move-object v1, p1

    :cond_2
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result p1

    if-eqz p1, :cond_3

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LYl0;

    iput-object v1, p0, LCl;->f:Ljava/util/Iterator;

    iput v2, p0, LCl;->g:I

    invoke-interface {p1}, LYl0;->b()V

    sget-object p1, LTi2;->a:LTi2;

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_3
    iget-object p1, p0, LCl;->h:Lzl;

    invoke-static {p1}, Lzl;->a(Lzl;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :catchall_0
    move-exception p1

    monitor-exit v1

    throw p1
.end method
