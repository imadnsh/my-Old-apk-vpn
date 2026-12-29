.class public final Lws1;
.super Lq0;
.source "SourceFile"

# interfaces
.implements Lzs1;
.implements Ltv;


# instance fields
.field public final d:Ljr;


# direct methods
.method public constructor <init>(LHG;Ljr;)V
    .locals 1

    const/4 v0, 0x1

    invoke-direct {p0, p1, v0}, Lq0;-><init>(LHG;Z)V

    iput-object p2, p0, Lws1;->d:Ljr;

    return-void
.end method


# virtual methods
.method public final b(LyF;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lws1;->d:Ljr;

    invoke-interface {v0, p1, p2}, LhQ1;->b(LyF;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final c(Ljava/util/concurrent/CancellationException;)V
    .locals 2

    invoke-virtual {p0}, LnB0;->Q()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    if-nez p1, :cond_1

    new-instance p1, Lkotlinx/coroutines/JobCancellationException;

    invoke-virtual {p0}, Lq0;->w()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    invoke-direct {p1, v0, v1, p0}, Lkotlinx/coroutines/JobCancellationException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;LnB0;)V

    :cond_1
    invoke-virtual {p0, p1}, Lws1;->u(Ljava/util/concurrent/CancellationException;)V

    return-void
.end method

.method public final d(LyF;)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lws1;->d:Ljr;

    invoke-virtual {v0, p1}, Ljr;->d(LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final g0(ZLjava/lang/Throwable;)V
    .locals 2

    iget-object v0, p0, Lws1;->d:Ljr;

    const/4 v1, 0x0

    invoke-virtual {v0, v1, p2}, Ljr;->i(ZLjava/lang/Throwable;)Z

    move-result v0

    if-nez v0, :cond_0

    if-nez p1, :cond_0

    iget-object p1, p0, Lq0;->c:LHG;

    invoke-static {p1, p2}, LYI;->q(LHG;Ljava/lang/Throwable;)V

    :cond_0
    return-void
.end method

.method public final h0(Ljava/lang/Object;)V
    .locals 1

    check-cast p1, LTi2;

    iget-object p1, p0, Lws1;->d:Ljr;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Ljr;->h(Ljava/lang/Throwable;)Z

    return-void
.end method

.method public final iterator()Ler;
    .locals 2

    iget-object v0, p0, Lws1;->d:Ljr;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, Ler;

    invoke-direct {v1, v0}, Ler;-><init>(Ljr;)V

    return-object v1
.end method

.method public final j0(Ljava/lang/Throwable;)Z
    .locals 2

    iget-object v0, p0, Lws1;->d:Ljr;

    const/4 v1, 0x0

    invoke-virtual {v0, v1, p1}, Ljr;->i(ZLjava/lang/Throwable;)Z

    move-result p1

    return p1
.end method

.method public final k(Lkotlin/jvm/functions/Function1;)V
    .locals 1

    iget-object v0, p0, Lws1;->d:Ljr;

    invoke-virtual {v0, p1}, Ljr;->k(Lkotlin/jvm/functions/Function1;)V

    return-void
.end method

.method public final l(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lws1;->d:Ljr;

    invoke-interface {v0, p1}, LhQ1;->l(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final m(LP32;)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lws1;->d:Ljr;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0, p1}, Ljr;->D(Ljr;LAF;)Ljava/lang/Object;

    move-result-object p1

    sget-object v0, LTG;->a:LTG;

    return-object p1
.end method

.method public final n()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lws1;->d:Ljr;

    invoke-virtual {v0}, Ljr;->n()Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final u(Ljava/util/concurrent/CancellationException;)V
    .locals 2

    iget-object v0, p0, Lws1;->d:Ljr;

    const/4 v1, 0x1

    invoke-virtual {v0, v1, p1}, Ljr;->i(ZLjava/lang/Throwable;)Z

    invoke-virtual {p0, p1}, LnB0;->t(Ljava/lang/Object;)Z

    return-void
.end method
