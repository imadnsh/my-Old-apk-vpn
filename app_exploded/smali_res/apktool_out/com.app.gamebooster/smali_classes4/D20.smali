.class public final LD20;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic f:LF20;

.field public final synthetic g:Lkotlin/jvm/functions/Function1;


# direct methods
.method public constructor <init>(LF20;Lkotlin/jvm/functions/Function1;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LF20;",
            "Lkotlin/jvm/functions/Function1;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, LD20;->f:LF20;

    iput-object p2, p0, LD20;->g:Lkotlin/jvm/functions/Function1;

    const/4 p1, 0x1

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(LyF;)LyF;
    .locals 3

    new-instance v0, LD20;

    iget-object v1, p0, LD20;->f:LF20;

    iget-object v2, p0, LD20;->g:Lkotlin/jvm/functions/Function1;

    invoke-direct {v0, v1, v2, p1}, LD20;-><init>(LF20;Lkotlin/jvm/functions/Function1;LyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, LyF;

    invoke-virtual {p0, p1}, LD20;->create(LyF;)LyF;

    move-result-object p1

    check-cast p1, LD20;

    sget-object v0, LTi2;->a:LTi2;

    invoke-virtual {p1, v0}, LD20;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object v0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    sget-object v0, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LD20;->f:LF20;

    iget-object v0, p1, LF20;->a:Ljava/util/List;

    monitor-enter v0

    :try_start_0
    iget-object p1, p1, LF20;->a:Ljava/util/List;

    check-cast p1, Ljava/lang/Iterable;

    invoke-static {p1}, Ltz;->u1(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    iget-object v1, p0, LD20;->g:Lkotlin/jvm/functions/Function1;

    invoke-interface {v1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :catchall_0
    move-exception p1

    monitor-exit v0

    throw p1
.end method
