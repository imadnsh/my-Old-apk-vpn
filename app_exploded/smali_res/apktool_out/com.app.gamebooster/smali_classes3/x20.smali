.class public abstract Lx20;
.super LKG;
.source "SourceFile"


# static fields
.field public static final synthetic e:I


# instance fields
.field public b:J

.field public c:Z

.field public d:LRh;


# virtual methods
.method public final k0(Z)V
    .locals 4

    iget-wide v0, p0, Lx20;->b:J

    if-eqz p1, :cond_0

    const-wide v2, 0x100000000L

    goto :goto_0

    :cond_0
    const-wide/16 v2, 0x1

    :goto_0
    sub-long/2addr v0, v2

    iput-wide v0, p0, Lx20;->b:J

    const-wide/16 v2, 0x0

    cmp-long p1, v0, v2

    if-lez p1, :cond_1

    goto :goto_1

    :cond_1
    iget-boolean p1, p0, Lx20;->c:Z

    if-eqz p1, :cond_2

    invoke-virtual {p0}, Lx20;->shutdown()V

    :cond_2
    :goto_1
    return-void
.end method

.method public final l0(LFU;)V
    .locals 1

    iget-object v0, p0, Lx20;->d:LRh;

    if-nez v0, :cond_0

    new-instance v0, LRh;

    invoke-direct {v0}, LRh;-><init>()V

    iput-object v0, p0, Lx20;->d:LRh;

    :cond_0
    invoke-virtual {v0, p1}, LRh;->addLast(Ljava/lang/Object;)V

    return-void
.end method

.method public abstract m0()Ljava/lang/Thread;
.end method

.method public final n0(Z)V
    .locals 4

    iget-wide v0, p0, Lx20;->b:J

    if-eqz p1, :cond_0

    const-wide v2, 0x100000000L

    goto :goto_0

    :cond_0
    const-wide/16 v2, 0x1

    :goto_0
    add-long/2addr v2, v0

    iput-wide v2, p0, Lx20;->b:J

    if-nez p1, :cond_1

    const/4 p1, 0x1

    iput-boolean p1, p0, Lx20;->c:Z

    :cond_1
    return-void
.end method

.method public abstract o0()J
.end method

.method public final p0()Z
    .locals 2

    iget-object v0, p0, Lx20;->d:LRh;

    if-nez v0, :cond_0

    goto :goto_1

    :cond_0
    invoke-virtual {v0}, LRh;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_1

    const/4 v0, 0x0

    goto :goto_0

    :cond_1
    invoke-virtual {v0}, LRh;->removeFirst()Ljava/lang/Object;

    move-result-object v0

    :goto_0
    check-cast v0, LFU;

    if-nez v0, :cond_2

    :goto_1
    const/4 v0, 0x0

    return v0

    :cond_2
    invoke-virtual {v0}, LFU;->run()V

    const/4 v0, 0x1

    return v0
.end method

.method public q0(JLu20;)V
    .locals 1

    sget-object v0, LgO;->i:LgO;

    invoke-virtual {v0, p1, p2, p3}, Lw20;->v0(JLu20;)V

    return-void
.end method

.method public abstract shutdown()V
.end method
