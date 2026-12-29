.class public final LvR1;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/util/LinkedHashMap;

.field public final synthetic b:LwR1;


# direct methods
.method public constructor <init>(LwR1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LvR1;->b:LwR1;

    new-instance p1, Ljava/util/LinkedHashMap;

    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object p1, p0, LvR1;->a:Ljava/util/LinkedHashMap;

    return-void
.end method


# virtual methods
.method public final a(Landroid/content/Context;Ljava/lang/String;LAF;)Ljava/lang/Object;
    .locals 5

    instance-of v0, p3, LtR1;

    if-eqz v0, :cond_0

    move-object v0, p3

    check-cast v0, LtR1;

    iget v1, v0, LtR1;->j:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LtR1;->j:I

    goto :goto_0

    :cond_0
    new-instance v0, LtR1;

    invoke-direct {v0, p0, p3}, LtR1;-><init>(LvR1;LAF;)V

    :goto_0
    iget-object p3, v0, LtR1;->h:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LtR1;->j:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p2, v0, LtR1;->g:Ljava/lang/String;

    iget-object p1, v0, LtR1;->f:LvR1;

    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    invoke-static {p1}, LZu2;->e(Landroid/content/Context;)LZu2;

    move-result-object p1

    new-instance p3, LQ02;

    const/4 v2, 0x1

    invoke-direct {p3, p1, p2, v2}, LQ02;-><init>(LZu2;Ljava/lang/String;I)V

    iget-object p1, p1, LZu2;->d:Lv62;

    check-cast p1, Lev2;

    iget-object p1, p1, Lev2;->a:LDQ1;

    invoke-virtual {p1, p3}, LDQ1;->execute(Ljava/lang/Runnable;)V

    iget-object p1, p3, Liu;->b:Ljava/lang/Object;

    check-cast p1, LnS1;

    iput-object p0, v0, LtR1;->f:LvR1;

    iput-object p2, v0, LtR1;->g:Ljava/lang/String;

    iput v3, v0, LtR1;->j:I

    invoke-static {p1, v0}, Luh0;->h(LnS1;LAF;)Ljava/lang/Object;

    move-result-object p3

    if-ne p3, v1, :cond_3

    return-object v1

    :cond_3
    move-object p1, p0

    :goto_1
    check-cast p3, Ljava/lang/Iterable;

    instance-of v0, p3, Ljava/util/Collection;

    const/4 v1, 0x0

    if-eqz v0, :cond_5

    move-object v0, p3

    check-cast v0, Ljava/util/Collection;

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_5

    :cond_4
    move p3, v1

    goto :goto_2

    :cond_5
    invoke-interface {p3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p3

    :cond_6
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LWu2;

    sget-object v2, LVu2;->b:LVu2;

    sget-object v4, LVu2;->a:LVu2;

    filled-new-array {v2, v4}, [LVu2;

    move-result-object v2

    invoke-static {v2}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v2

    iget-object v0, v0, LWu2;->b:LVu2;

    invoke-interface {v2, v0}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_6

    move p3, v3

    :goto_2
    iget-object p1, p1, LvR1;->a:Ljava/util/LinkedHashMap;

    invoke-virtual {p1, p2}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LVg;

    if-eqz p1, :cond_7

    iget-object p1, p1, LVg;->b:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result p1

    goto :goto_3

    :cond_7
    move p1, v1

    :goto_3
    if-eqz p1, :cond_8

    if-eqz p3, :cond_8

    goto :goto_4

    :cond_8
    move v3, v1

    :goto_4
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1
.end method

.method public final b(Landroid/content/Context;LVg;LAF;)Ljava/lang/Object;
    .locals 11

    instance-of v0, p3, LuR1;

    if-eqz v0, :cond_0

    move-object v0, p3

    check-cast v0, LuR1;

    iget v1, v0, LuR1;->j:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LuR1;->j:I

    goto :goto_0

    :cond_0
    new-instance v0, LuR1;

    invoke-direct {v0, p0, p3}, LuR1;-><init>(LvR1;LAF;)V

    :goto_0
    iget-object p3, v0, LuR1;->h:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LuR1;->j:I

    const-class v3, Landroidx/glance/session/SessionWorker;

    const/4 v4, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v4, :cond_1

    iget-object p1, v0, LuR1;->g:Landroid/content/Context;

    iget-object p2, v0, LuR1;->f:LvR1;

    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p3, p2, LVg;->a:Ljava/lang/String;

    iget-object v2, p0, LvR1;->a:Ljava/util/LinkedHashMap;

    invoke-interface {v2, p3, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, LVg;

    const/4 v2, 0x0

    if-eqz p2, :cond_3

    iget-object v5, p2, LVg;->c:Ljr;

    const/4 v6, 0x0

    invoke-virtual {v5, v6}, Ljr;->h(Ljava/lang/Throwable;)Z

    iget-object v5, p2, LVg;->b:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v5, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    iget-object p2, p2, LVg;->l:LaB0;

    invoke-virtual {p2, v6}, LnB0;->c(Ljava/util/concurrent/CancellationException;)V

    :cond_3
    new-instance p2, Ldf1;

    invoke-direct {p2, v3}, LW91;-><init>(Ljava/lang/Class;)V

    new-instance v5, Lkotlin/Pair;

    const-string v6, "KEY"

    invoke-direct {v5, v6, p3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v5}, [Lkotlin/Pair;

    move-result-object v5

    new-instance v6, LKJ;

    const/4 v7, 0x1

    invoke-direct {v6, v7}, LKJ;-><init>(I)V

    aget-object v2, v5, v2

    iget-object v5, v2, Lkotlin/Pair;->a:Ljava/lang/Object;

    check-cast v5, Ljava/lang/String;

    iget-object v2, v2, Lkotlin/Pair;->b:Ljava/lang/Object;

    invoke-virtual {v6, v2, v5}, LKJ;->b(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v6}, LKJ;->a()LsJ;

    move-result-object v2

    invoke-virtual {p2, v2}, LW91;->h(LsJ;)LW91;

    move-result-object p2

    check-cast p2, Ldf1;

    invoke-virtual {p2}, LW91;->b()Llv2;

    move-result-object p2

    check-cast p2, Lef1;

    invoke-static {p1}, LZu2;->e(Landroid/content/Context;)LZu2;

    move-result-object v2

    invoke-virtual {v2, p3, v4, p2}, Landroidx/work/WorkManager;->b(Ljava/lang/String;ILef1;)Lgz2;

    move-result-object p2

    iget-object p2, p2, Lgz2;->c:Ljava/lang/Object;

    check-cast p2, LnS1;

    iput-object p0, v0, LuR1;->f:LvR1;

    iput-object p1, v0, LuR1;->g:Landroid/content/Context;

    iput v4, v0, LuR1;->j:I

    invoke-static {p2, v0}, Luh0;->h(LnS1;LAF;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_4

    return-object v1

    :cond_4
    move-object p2, p0

    :goto_1
    iget-object p2, p2, LvR1;->b:LwR1;

    invoke-static {p1}, LZu2;->e(Landroid/content/Context;)LZu2;

    move-result-object p1

    new-instance p2, Ldf1;

    invoke-direct {p2, v3}, LW91;-><init>(Ljava/lang/Class;)V

    const-wide/16 v0, 0xe42

    sget-object p3, Ljava/util/concurrent/TimeUnit;->DAYS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {p2, v0, v1, p3}, LW91;->g(JLjava/util/concurrent/TimeUnit;)LW91;

    move-result-object p2

    check-cast p2, Ldf1;

    new-instance p3, Ljava/util/LinkedHashSet;

    invoke-direct {p3}, Ljava/util/LinkedHashSet;-><init>()V

    invoke-static {p3}, Ltz;->y1(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v10

    new-instance v0, LpE;

    const/4 v1, 0x1

    const/4 v2, 0x1

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const-wide/16 v6, -0x1

    const-wide/16 v8, -0x1

    invoke-direct/range {v0 .. v10}, LpE;-><init>(IZZZZJJLjava/util/Set;)V

    iget-object p3, p2, LW91;->c:Ljava/lang/Object;

    check-cast p3, Lpv2;

    iput-object v0, p3, Lpv2;->j:LpE;

    invoke-virtual {p2}, LW91;->b()Llv2;

    move-result-object p2

    check-cast p2, Lef1;

    const-string p3, "sessionWorkerKeepEnabled"

    const/4 v0, 0x2

    invoke-virtual {p1, p3, v0, p2}, Landroidx/work/WorkManager;->b(Ljava/lang/String;ILef1;)Lgz2;

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
