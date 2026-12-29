.class public abstract LEt1;
.super LHt1;
.source "SourceFile"

# interfaces
.implements LhF0;


# virtual methods
.method public computeReflected()LSD0;
    .locals 1

    sget-object v0, LIF1;->a:LJF1;

    invoke-virtual {v0, p0}, LJF1;->h(LEt1;)LhF0;

    move-result-object v0

    return-object v0
.end method

.method public getDelegate(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    invoke-virtual {p0}, LHt1;->getReflected()LqF0;

    move-result-object v0

    check-cast v0, LhF0;

    invoke-interface {v0, p1}, LhF0;->getDelegate(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic getGetter()LaF0;
    .locals 1

    .line 1
    invoke-virtual {p0}, LEt1;->getGetter()LgF0;

    move-result-object v0

    return-object v0
.end method

.method public getGetter()LgF0;
    .locals 1

    .line 2
    invoke-virtual {p0}, LHt1;->getReflected()LqF0;

    move-result-object v0

    check-cast v0, LhF0;

    invoke-interface {v0}, LhF0;->getGetter()LgF0;

    move-result-object v0

    return-object v0
.end method

.method public invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    invoke-interface {p0, p1}, LhF0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
