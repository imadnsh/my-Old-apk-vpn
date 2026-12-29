.class public final LIv0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LjV0;

.field public final b:LU20;

.field public final c:LuF;

.field public d:Ltv0;

.field public e:LQ51;

.field public final f:Ljava/util/ArrayList;

.field public g:Z

.field public h:Z

.field public final i:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public j:Ljava/lang/Integer;

.field public k:LzZ1;

.field public l:LzZ1;

.field public m:LzZ1;

.field public volatile n:Z


# direct methods
.method public constructor <init>(LjV0;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LIv0;->a:LjV0;

    invoke-static {}, Ljava/util/concurrent/Executors;->newSingleThreadExecutor()Ljava/util/concurrent/ExecutorService;

    move-result-object p1

    const-string v0, "newSingleThreadExecutor(...)"

    invoke-static {p1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, LU20;

    invoke-direct {v0, p1}, LU20;-><init>(Ljava/util/concurrent/Executor;)V

    iput-object v0, p0, LIv0;->b:LU20;

    invoke-static {}, LYI;->b()Lk32;

    move-result-object p1

    invoke-static {p1, v0}, LsC2;->L(LFG;LHG;)LHG;

    move-result-object p1

    invoke-static {p1}, LZI;->b(LHG;)LuF;

    move-result-object p1

    iput-object p1, p0, LIv0;->c:LuF;

    sget-object p1, Ltv0;->a:Ltv0;

    iput-object p1, p0, LIv0;->d:Ltv0;

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, LIv0;->f:Ljava/util/ArrayList;

    new-instance p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v0, 0x0

    invoke-direct {p1, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object p1, p0, LIv0;->i:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 p1, 0x1

    iput-boolean p1, p0, LIv0;->n:Z

    return-void
.end method

.method public static final a(LIv0;Lwv0;)V
    .locals 7

    const/16 v0, 0x64

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    iget-object v1, p0, LIv0;->f:Ljava/util/ArrayList;

    iget-object v2, p0, LIv0;->e:LQ51;

    iget-object v3, p0, LIv0;->i:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v3

    if-nez v3, :cond_7

    if-nez v2, :cond_0

    goto :goto_3

    :cond_0
    iget-object v3, p0, LIv0;->k:LzZ1;

    const/4 v4, 0x0

    if-eqz v3, :cond_1

    invoke-virtual {v3, v4}, LnB0;->c(Ljava/util/concurrent/CancellationException;)V

    :cond_1
    iput-object v4, p0, LIv0;->k:LzZ1;

    invoke-virtual {p0}, LIv0;->c()V

    sget-object v3, Luv0;->a:Luv0;

    invoke-virtual {p1, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2

    const/16 p1, 0xd6

    goto :goto_0

    :cond_2
    instance-of v3, p1, Lvv0;

    if-eqz v3, :cond_6

    check-cast p1, Lvv0;

    iget p1, p1, Lvv0;->a:I

    :goto_0
    const/4 v3, 0x0

    if-nez p1, :cond_3

    const/4 v5, 0x1

    goto :goto_1

    :cond_3
    move v5, v3

    :goto_1
    invoke-static {v1}, Ltz;->u1(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v6

    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    if-eqz v5, :cond_4

    iput-object v0, p0, LIv0;->j:Ljava/lang/Integer;

    :cond_4
    iput-object v4, p0, LIv0;->e:LQ51;

    sget-object v1, Ltv0;->a:Ltv0;

    iput-object v1, p0, LIv0;->d:Ltv0;

    iput-boolean v3, p0, LIv0;->g:Z

    iput-boolean v3, p0, LIv0;->h:Z

    iput-object v4, p0, LIv0;->l:LzZ1;

    if-eqz v5, :cond_5

    iget-boolean v1, p0, LIv0;->n:Z

    if-eqz v1, :cond_5

    iget-object p0, p0, LIv0;->a:LjV0;

    invoke-virtual {p0, v0}, LjV0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_5
    new-instance p0, LKv0;

    invoke-direct {p0, p1}, LKv0;-><init>(I)V

    invoke-virtual {v2, p0}, LQ51;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    check-cast v6, Ljava/lang/Iterable;

    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_2
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result p1

    if-eqz p1, :cond_7

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lte0;

    invoke-interface {p1}, Lte0;->invoke()Ljava/lang/Object;

    goto :goto_2

    :cond_6
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p0

    :cond_7
    :goto_3
    return-void
.end method

.method public static final b(LIv0;ILAF;)Ljava/lang/Object;
    .locals 10

    iget-object v0, p0, LIv0;->i:Ljava/util/concurrent/atomic/AtomicBoolean;

    iget-object v1, p0, LIv0;->b:LU20;

    instance-of v2, p2, LCv0;

    if-eqz v2, :cond_0

    move-object v2, p2

    check-cast v2, LCv0;

    iget v3, v2, LCv0;->i:I

    const/high16 v4, -0x80000000

    and-int v5, v3, v4

    if-eqz v5, :cond_0

    sub-int/2addr v3, v4

    iput v3, v2, LCv0;->i:I

    goto :goto_0

    :cond_0
    new-instance v2, LCv0;

    invoke-direct {v2, p0, p2}, LCv0;-><init>(LIv0;LAF;)V

    :goto_0
    iget-object p2, v2, LCv0;->g:Ljava/lang/Object;

    sget-object v3, LTG;->a:LTG;

    iget v4, v2, LCv0;->i:I

    const/4 v5, 0x3

    const/4 v6, 0x2

    const/4 v7, 0x1

    const/4 v8, 0x0

    sget-object v9, LTi2;->a:LTi2;

    if-eqz v4, :cond_4

    if-eq v4, v7, :cond_3

    if-eq v4, v6, :cond_2

    if-ne v4, v5, :cond_1

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    return-object v9

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    return-object v9

    :cond_3
    iget p1, v2, LCv0;->f:I

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_4
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result p2

    if-eqz p2, :cond_5

    goto :goto_3

    :cond_5
    new-instance p2, LFv0;

    invoke-direct {p2, p0, v8}, LFv0;-><init>(LIv0;LyF;)V

    iput p1, v2, LCv0;->f:I

    iput v7, v2, LCv0;->i:I

    invoke-static {v1, p2, v2}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v3, :cond_6

    goto :goto_2

    :cond_6
    :goto_1
    check-cast p2, Lxv0;

    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    move-result p2

    if-eqz p2, :cond_a

    if-eq p2, v7, :cond_9

    if-ne p2, v6, :cond_8

    invoke-static {p1}, Lcom/app/gamebooster/Utils;->appLoad(I)I

    move-result p2

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v0

    if-eqz v0, :cond_7

    goto :goto_3

    :cond_7
    new-instance v0, LEv0;

    invoke-direct {v0, p0, p2, v8}, LEv0;-><init>(LIv0;ILyF;)V

    iput p1, v2, LCv0;->f:I

    iput v5, v2, LCv0;->i:I

    invoke-static {v1, v0, v2}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p0

    if-ne p0, v3, :cond_a

    goto :goto_2

    :cond_8
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p0

    :cond_9
    new-instance p2, LDv0;

    invoke-direct {p2, p0, v8}, LDv0;-><init>(LIv0;LyF;)V

    iput p1, v2, LCv0;->f:I

    iput v6, v2, LCv0;->i:I

    invoke-static {v1, p2, v2}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p0

    if-ne p0, v3, :cond_a

    :goto_2
    return-object v3

    :cond_a
    :goto_3
    return-object v9
.end method


# virtual methods
.method public final c()V
    .locals 2

    iget-object v0, p0, LIv0;->m:LzZ1;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0, v1}, LnB0;->c(Ljava/util/concurrent/CancellationException;)V

    :cond_0
    iput-object v1, p0, LIv0;->m:LzZ1;

    const/4 v0, 0x0

    iput-boolean v0, p0, LIv0;->h:Z

    return-void
.end method
