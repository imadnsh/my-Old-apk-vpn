.class public final LMi2;
.super LtM1;
.source "SourceFile"


# instance fields
.field public final e:Ljava/lang/ThreadLocal;

.field private volatile threadLocalIsSet:Z


# direct methods
.method public constructor <init>(LyF;LHG;)V
    .locals 2

    sget-object v0, Lsu;->c:Lsu;

    invoke-interface {p2, v0}, LHG;->get(LGG;)LFG;

    move-result-object v1

    if-nez v1, :cond_0

    invoke-interface {p2, v0}, LHG;->plus(LHG;)LHG;

    move-result-object v0

    goto :goto_0

    :cond_0
    move-object v0, p2

    :goto_0
    invoke-direct {p0, p1, v0}, LtM1;-><init>(LyF;LHG;)V

    new-instance v0, Ljava/lang/ThreadLocal;

    invoke-direct {v0}, Ljava/lang/ThreadLocal;-><init>()V

    iput-object v0, p0, LMi2;->e:Ljava/lang/ThreadLocal;

    invoke-interface {p1}, LyF;->getContext()LHG;

    move-result-object p1

    sget-object v0, LV81;->e:LV81;

    invoke-interface {p1, v0}, LHG;->get(LGG;)LFG;

    move-result-object p1

    instance-of p1, p1, LKG;

    if-nez p1, :cond_1

    const/4 p1, 0x0

    invoke-static {p2, p1}, LHP;->V(LHG;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {p2, p1}, LHP;->O(LHG;Ljava/lang/Object;)V

    invoke-virtual {p0, p2, p1}, LMi2;->m0(LHG;Ljava/lang/Object;)V

    :cond_1
    return-void
.end method


# virtual methods
.method public final j0()V
    .locals 0

    invoke-virtual {p0}, LMi2;->l0()V

    return-void
.end method

.method public final k0()Z
    .locals 3

    iget-boolean v0, p0, LMi2;->threadLocalIsSet:Z

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    iget-object v0, p0, LMi2;->e:Ljava/lang/ThreadLocal;

    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_0

    move v0, v1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    iget-object v2, p0, LMi2;->e:Ljava/lang/ThreadLocal;

    invoke-virtual {v2}, Ljava/lang/ThreadLocal;->remove()V

    xor-int/2addr v0, v1

    return v0
.end method

.method public final l0()V
    .locals 2

    iget-boolean v0, p0, LMi2;->threadLocalIsSet:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, LMi2;->e:Ljava/lang/ThreadLocal;

    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lkotlin/Pair;

    if-eqz v0, :cond_0

    iget-object v1, v0, Lkotlin/Pair;->a:Ljava/lang/Object;

    check-cast v1, LHG;

    iget-object v0, v0, Lkotlin/Pair;->b:Ljava/lang/Object;

    invoke-static {v1, v0}, LHP;->O(LHG;Ljava/lang/Object;)V

    :cond_0
    iget-object v0, p0, LMi2;->e:Ljava/lang/ThreadLocal;

    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->remove()V

    :cond_1
    return-void
.end method

.method public final m0(LHG;Ljava/lang/Object;)V
    .locals 2

    const/4 v0, 0x1

    iput-boolean v0, p0, LMi2;->threadLocalIsSet:Z

    iget-object v0, p0, LMi2;->e:Ljava/lang/ThreadLocal;

    new-instance v1, Lkotlin/Pair;

    invoke-direct {v1, p1, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v0, v1}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    return-void
.end method

.method public final r(Ljava/lang/Object;)V
    .locals 5

    invoke-virtual {p0}, LMi2;->l0()V

    invoke-static {p1}, Lje0;->M(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    iget-object v0, p0, LtM1;->d:LyF;

    invoke-interface {v0}, LyF;->getContext()LHG;

    move-result-object v1

    const/4 v2, 0x0

    invoke-static {v1, v2}, LHP;->V(LHG;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    sget-object v4, LHP;->i:LpV;

    if-eq v3, v4, :cond_0

    invoke-static {v0, v1, v3}, LK8;->E0(LyF;LHG;Ljava/lang/Object;)LMi2;

    move-result-object v2

    :cond_0
    :try_start_0
    invoke-interface {v0, p1}, LyF;->resumeWith(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v2, :cond_2

    invoke-virtual {v2}, LMi2;->k0()Z

    move-result p1

    if-eqz p1, :cond_1

    goto :goto_0

    :cond_1
    return-void

    :cond_2
    :goto_0
    invoke-static {v1, v3}, LHP;->O(LHG;Ljava/lang/Object;)V

    return-void

    :catchall_0
    move-exception p1

    if-eqz v2, :cond_3

    invoke-virtual {v2}, LMi2;->k0()Z

    move-result v0

    if-eqz v0, :cond_4

    :cond_3
    invoke-static {v1, v3}, LHP;->O(LHG;Ljava/lang/Object;)V

    :cond_4
    throw p1
.end method
