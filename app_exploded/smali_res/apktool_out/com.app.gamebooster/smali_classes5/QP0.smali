.class public final LQP0;
.super LRP0;
.source "SourceFile"

# interfaces
.implements LPN0;


# instance fields
.field public final e:LXN0;

.field public final synthetic f:LSP0;


# direct methods
.method public constructor <init>(LSP0;LXN0;Lld1;)V
    .locals 0

    iput-object p1, p0, LQP0;->f:LSP0;

    invoke-direct {p0, p1, p3}, LRP0;-><init>(LSP0;Lld1;)V

    iput-object p2, p0, LQP0;->e:LXN0;

    return-void
.end method


# virtual methods
.method public final b()V
    .locals 1

    iget-object v0, p0, LQP0;->e:LXN0;

    invoke-interface {v0}, LXN0;->getLifecycle()LHN0;

    move-result-object v0

    invoke-virtual {v0, p0}, LHN0;->b(LWN0;)V

    return-void
.end method

.method public final c(LXN0;)Z
    .locals 1

    iget-object v0, p0, LQP0;->e:LXN0;

    if-ne v0, p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public final d()Z
    .locals 2

    iget-object v0, p0, LQP0;->e:LXN0;

    invoke-interface {v0}, LXN0;->getLifecycle()LHN0;

    move-result-object v0

    check-cast v0, LZN0;

    iget-object v0, v0, LZN0;->d:LFN0;

    sget-object v1, LFN0;->d:LFN0;

    invoke-virtual {v0, v1}, LFN0;->a(LFN0;)Z

    move-result v0

    return v0
.end method

.method public final onStateChanged(LXN0;LEN0;)V
    .locals 2

    iget-object p1, p0, LQP0;->e:LXN0;

    invoke-interface {p1}, LXN0;->getLifecycle()LHN0;

    move-result-object p2

    check-cast p2, LZN0;

    iget-object p2, p2, LZN0;->d:LFN0;

    sget-object v0, LFN0;->a:LFN0;

    if-ne p2, v0, :cond_0

    iget-object p1, p0, LQP0;->f:LSP0;

    iget-object p2, p0, LRP0;->a:Lld1;

    invoke-virtual {p1, p2}, LSP0;->h(Lld1;)V

    return-void

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eq v0, p2, :cond_1

    invoke-virtual {p0}, LQP0;->d()Z

    move-result v0

    invoke-virtual {p0, v0}, LRP0;->a(Z)V

    invoke-interface {p1}, LXN0;->getLifecycle()LHN0;

    move-result-object v0

    check-cast v0, LZN0;

    iget-object v0, v0, LZN0;->d:LFN0;

    move-object v1, v0

    move-object v0, p2

    move-object p2, v1

    goto :goto_0

    :cond_1
    return-void
.end method
