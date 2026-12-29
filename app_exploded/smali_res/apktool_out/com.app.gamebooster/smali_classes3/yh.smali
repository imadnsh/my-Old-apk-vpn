.class public interface abstract Lyh;
.super Ljava/lang/Object;
.source "SourceFile"


# virtual methods
.method public abstract c(III)V
.end method

.method public abstract d(II)V
.end method

.method public e(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    .locals 1

    invoke-interface {p0}, Lyh;->h()Ljava/lang/Object;

    move-result-object v0

    invoke-interface {p2, v0, p1}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public abstract f(ILjava/lang/Object;)V
.end method

.method public g()V
    .locals 0

    return-void
.end method

.method public abstract h()Ljava/lang/Object;
.end method

.method public abstract m(ILjava/lang/Object;)V
.end method

.method public abstract n(Ljava/lang/Object;)V
.end method

.method public o()V
    .locals 2

    invoke-interface {p0}, Lyh;->h()Ljava/lang/Object;

    move-result-object v0

    instance-of v1, v0, LHB;

    if-eqz v1, :cond_0

    check-cast v0, LHB;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_1

    invoke-interface {v0}, LHB;->e()V

    :cond_1
    return-void
.end method

.method public abstract r()V
.end method
