.class public final LYg;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LFG;


# instance fields
.field public final synthetic a:Ljava/util/concurrent/atomic/AtomicReference;

.field public final synthetic b:Lzs1;


# direct methods
.method public constructor <init>(Ljava/util/concurrent/atomic/AtomicReference;Lzs1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LYg;->a:Ljava/util/concurrent/atomic/AtomicReference;

    iput-object p2, p0, LYg;->b:Lzs1;

    return-void
.end method


# virtual methods
.method public final a(Lkotlin/jvm/functions/Function2;LAF;)V
    .locals 4

    instance-of v0, p2, LXg;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, LXg;

    iget v1, v0, LXg;->i:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LXg;->i:I

    goto :goto_0

    :cond_0
    new-instance v0, LXg;

    invoke-direct {v0, p0, p2}, LXg;-><init>(LYg;LAF;)V

    :goto_0
    iget-object p2, v0, LXg;->g:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LXg;->i:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-eq v2, v3, :cond_1

    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_2
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    iput-object p1, v0, LXg;->f:Lkotlin/jvm/functions/Function2;

    iput v3, v0, LXg;->i:I

    new-instance p2, Lnu;

    invoke-static {v0}, Lbv2;->y(LyF;)LyF;

    move-result-object v0

    invoke-direct {p2, v3, v0}, Lnu;-><init>(ILyF;)V

    invoke-virtual {p2}, Lnu;->t()V

    new-instance v0, Lt7;

    const/16 v2, 0x8

    iget-object v3, p0, LYg;->b:Lzs1;

    invoke-direct {v0, v3, v2}, Lt7;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {p2, v0}, Lnu;->v(Lkotlin/jvm/functions/Function1;)V

    iget-object v0, p0, LYg;->a:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v0, p2}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Llu;

    if-eqz v0, :cond_3

    const/4 v2, 0x0

    invoke-interface {v0, v2}, Llu;->j(Ljava/lang/Throwable;)Z

    :cond_3
    check-cast v3, Lws1;

    invoke-virtual {v3, p1}, Lws1;->l(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {p2}, Lnu;->s()Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_4

    return-void

    :cond_4
    :goto_1
    new-instance p1, Lkotlin/KotlinNothingValueException;

    invoke-direct {p1}, Lkotlin/KotlinNothingValueException;-><init>()V

    throw p1
.end method

.method public final fold(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;
    .locals 0

    invoke-interface {p2, p1, p0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final get(LGG;)LFG;
    .locals 0

    invoke-static {p0, p1}, LsC2;->z(LFG;LGG;)LFG;

    move-result-object p1

    return-object p1
.end method

.method public getKey()LGG;
    .locals 1

    sget-object v0, LU81;->d:LU81;

    return-object v0
.end method

.method public final minusKey(LGG;)LHG;
    .locals 0

    invoke-static {p0, p1}, LsC2;->H(LFG;LGG;)LHG;

    move-result-object p1

    return-object p1
.end method

.method public final plus(LHG;)LHG;
    .locals 0

    invoke-static {p0, p1}, LsC2;->L(LFG;LHG;)LHG;

    move-result-object p1

    return-object p1
.end method
