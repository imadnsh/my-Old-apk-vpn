.class public final LwR1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LrR1;


# instance fields
.field public final a:Lj41;

.field public final b:LvR1;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lj41;

    invoke-direct {v0}, Lj41;-><init>()V

    iput-object v0, p0, LwR1;->a:Lj41;

    new-instance v0, LvR1;

    invoke-direct {v0, p0}, LvR1;-><init>(LwR1;)V

    iput-object v0, p0, LwR1;->b:LvR1;

    return-void
.end method


# virtual methods
.method public final a(Lkotlin/jvm/functions/Function2;LAF;)Ljava/lang/Object;
    .locals 7

    instance-of v0, p2, LsR1;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, LsR1;

    iget v1, v0, LsR1;->k:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LsR1;->k:I

    goto :goto_0

    :cond_0
    new-instance v0, LsR1;

    invoke-direct {v0, p0, p2}, LsR1;-><init>(LwR1;LAF;)V

    :goto_0
    iget-object p2, v0, LsR1;->i:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LsR1;->k:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    const/4 v5, 0x0

    if-eqz v2, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p1, v0, LsR1;->f:Ljava/lang/Object;

    check-cast p1, Lkotlinx/coroutines/sync/Mutex;

    :try_start_0
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_3

    :catchall_0
    move-exception p2

    goto :goto_4

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object p1, v0, LsR1;->h:Lj41;

    iget-object v2, v0, LsR1;->g:LP32;

    check-cast v2, Lkotlin/jvm/functions/Function2;

    iget-object v4, v0, LsR1;->f:Ljava/lang/Object;

    check-cast v4, LwR1;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    move-object p2, p1

    move-object p1, v2

    goto :goto_1

    :cond_3
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    iput-object p0, v0, LsR1;->f:Ljava/lang/Object;

    move-object p2, p1

    check-cast p2, LP32;

    iput-object p2, v0, LsR1;->g:LP32;

    iget-object p2, p0, LwR1;->a:Lj41;

    iput-object p2, v0, LsR1;->h:Lj41;

    iput v4, v0, LsR1;->k:I

    invoke-virtual {p2, v0}, Lj41;->e(LyF;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v1, :cond_4

    goto :goto_2

    :cond_4
    move-object v4, p0

    :goto_1
    :try_start_1
    iget-object v2, v4, LwR1;->b:LvR1;

    iput-object p2, v0, LsR1;->f:Ljava/lang/Object;

    iput-object v5, v0, LsR1;->g:LP32;

    iput-object v5, v0, LsR1;->h:Lj41;

    iput v3, v0, LsR1;->k:I

    invoke-interface {p1, v2, v0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-ne p1, v1, :cond_5

    :goto_2
    return-object v1

    :cond_5
    move-object v6, p2

    move-object p2, p1

    move-object p1, v6

    :goto_3
    check-cast p1, Lj41;

    invoke-virtual {p1, v5}, Lj41;->g(Ljava/lang/Object;)V

    return-object p2

    :catchall_1
    move-exception p1

    move-object v6, p2

    move-object p2, p1

    move-object p1, v6

    :goto_4
    check-cast p1, Lj41;

    invoke-virtual {p1, v5}, Lj41;->g(Ljava/lang/Object;)V

    throw p2
.end method
