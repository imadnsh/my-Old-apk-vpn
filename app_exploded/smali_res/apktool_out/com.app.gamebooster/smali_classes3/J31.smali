.class public abstract LJ31;
.super LM31;
.source "SourceFile"

# interfaces
.implements LEE0;


# virtual methods
.method public computeReflected()LSD0;
    .locals 1

    sget-object v0, LIF1;->a:LJF1;

    invoke-virtual {v0, p0}, LJF1;->e(LJ31;)LEE0;

    move-result-object v0

    return-object v0
.end method

.method public getDelegate()Ljava/lang/Object;
    .locals 1

    invoke-virtual {p0}, LHt1;->getReflected()LqF0;

    move-result-object v0

    check-cast v0, LEE0;

    invoke-interface {v0}, LcF0;->getDelegate()Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic getGetter()LaF0;
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ31;->getGetter()LbF0;

    move-result-object v0

    return-object v0
.end method

.method public getGetter()LbF0;
    .locals 1

    .line 2
    invoke-virtual {p0}, LHt1;->getReflected()LqF0;

    move-result-object v0

    check-cast v0, LEE0;

    invoke-interface {v0}, LcF0;->getGetter()LbF0;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic getSetter()LCE0;
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ31;->getSetter()LDE0;

    move-result-object v0

    return-object v0
.end method

.method public getSetter()LDE0;
    .locals 1

    .line 2
    invoke-virtual {p0}, LHt1;->getReflected()LqF0;

    move-result-object v0

    check-cast v0, LEE0;

    invoke-interface {v0}, LEE0;->getSetter()LDE0;

    move-result-object v0

    return-object v0
.end method

.method public invoke()Ljava/lang/Object;
    .locals 1

    invoke-interface {p0}, LcF0;->get()Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method
