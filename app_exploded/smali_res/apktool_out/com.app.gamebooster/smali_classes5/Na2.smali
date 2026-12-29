.class public final LNa2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LmY0;
.implements LlY0;


# instance fields
.field public final a:LmY0;

.field public final b:J

.field public c:LlY0;


# direct methods
.method public constructor <init>(LmY0;J)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LNa2;->a:LmY0;

    iput-wide p2, p0, LNa2;->b:J

    return-void
.end method


# virtual methods
.method public final b([Ld40;[Z[LoL1;[ZJ)J
    .locals 11

    array-length v0, p3

    new-array v4, v0, [LoL1;

    const/4 v0, 0x0

    move v1, v0

    :goto_0
    array-length v2, p3

    const/4 v8, 0x0

    if-ge v1, v2, :cond_1

    aget-object v2, p3, v1

    check-cast v2, LMa2;

    if-eqz v2, :cond_0

    iget-object v8, v2, LMa2;->a:LoL1;

    :cond_0
    aput-object v8, v4, v1

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_1
    iget-object v1, p0, LNa2;->a:LmY0;

    iget-wide v9, p0, LNa2;->b:J

    sub-long v6, p5, v9

    move-object v2, p1

    move-object v3, p2

    move-object v5, p4

    invoke-interface/range {v1 .. v7}, LmY0;->b([Ld40;[Z[LoL1;[ZJ)J

    move-result-wide p1

    :goto_1
    array-length v1, p3

    if-ge v0, v1, :cond_5

    aget-object v1, v4, v0

    if-nez v1, :cond_2

    aput-object v8, p3, v0

    goto :goto_2

    :cond_2
    aget-object v2, p3, v0

    if-eqz v2, :cond_3

    check-cast v2, LMa2;

    iget-object v2, v2, LMa2;->a:LoL1;

    if-eq v2, v1, :cond_4

    :cond_3
    new-instance v2, LMa2;

    invoke-direct {v2, v1, v9, v10}, LMa2;-><init>(LoL1;J)V

    aput-object v2, p3, v0

    :cond_4
    :goto_2
    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    :cond_5
    add-long/2addr p1, v9

    return-wide p1
.end method

.method public final c()J
    .locals 5

    iget-object v0, p0, LNa2;->a:LmY0;

    invoke-interface {v0}, LtQ1;->c()J

    move-result-wide v0

    const-wide/high16 v2, -0x8000000000000000L

    cmp-long v4, v0, v2

    if-nez v4, :cond_0

    return-wide v2

    :cond_0
    iget-wide v2, p0, LNa2;->b:J

    add-long/2addr v0, v2

    return-wide v0
.end method

.method public final d(JLWO1;)J
    .locals 3

    iget-wide v0, p0, LNa2;->b:J

    sub-long/2addr p1, v0

    iget-object v2, p0, LNa2;->a:LmY0;

    invoke-interface {v2, p1, p2, p3}, LmY0;->d(JLWO1;)J

    move-result-wide p1

    add-long/2addr p1, v0

    return-wide p1
.end method

.method public final f(J)J
    .locals 3

    iget-wide v0, p0, LNa2;->b:J

    sub-long/2addr p1, v0

    iget-object v2, p0, LNa2;->a:LmY0;

    invoke-interface {v2, p1, p2}, LmY0;->f(J)J

    move-result-wide p1

    add-long/2addr p1, v0

    return-wide p1
.end method

.method public final g()J
    .locals 5

    iget-object v0, p0, LNa2;->a:LmY0;

    invoke-interface {v0}, LmY0;->g()J

    move-result-wide v0

    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v4, v0, v2

    if-nez v4, :cond_0

    return-wide v2

    :cond_0
    iget-wide v2, p0, LNa2;->b:J

    add-long/2addr v0, v2

    return-wide v0
.end method

.method public final isLoading()Z
    .locals 1

    iget-object v0, p0, LNa2;->a:LmY0;

    invoke-interface {v0}, LtQ1;->isLoading()Z

    move-result v0

    return v0
.end method

.method public final j()V
    .locals 1

    iget-object v0, p0, LNa2;->a:LmY0;

    invoke-interface {v0}, LmY0;->j()V

    return-void
.end method

.method public final l(LlY0;J)V
    .locals 2

    iput-object p1, p0, LNa2;->c:LlY0;

    iget-wide v0, p0, LNa2;->b:J

    sub-long/2addr p2, v0

    iget-object p1, p0, LNa2;->a:LmY0;

    invoke-interface {p1, p0, p2, p3}, LmY0;->l(LlY0;J)V

    return-void
.end method

.method public final m()LVc2;
    .locals 1

    iget-object v0, p0, LNa2;->a:LmY0;

    invoke-interface {v0}, LmY0;->m()LVc2;

    move-result-object v0

    return-object v0
.end method

.method public final o(LqQ0;)Z
    .locals 5

    new-instance v0, LpQ0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iget-wide v1, p1, LqQ0;->a:J

    iget v3, p1, LqQ0;->b:F

    iput v3, v0, LpQ0;->b:F

    iget-wide v3, p1, LqQ0;->c:J

    iput-wide v3, v0, LpQ0;->c:J

    iget-wide v3, p0, LNa2;->b:J

    sub-long/2addr v1, v3

    iput-wide v1, v0, LpQ0;->a:J

    new-instance p1, LqQ0;

    invoke-direct {p1, v0}, LqQ0;-><init>(LpQ0;)V

    iget-object v0, p0, LNa2;->a:LmY0;

    invoke-interface {v0, p1}, LtQ1;->o(LqQ0;)Z

    move-result p1

    return p1
.end method

.method public final onContinueLoadingRequested(LtQ1;)V
    .locals 0

    check-cast p1, LmY0;

    iget-object p1, p0, LNa2;->c:LlY0;

    invoke-static {p1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LlY0;

    invoke-interface {p1, p0}, LsQ1;->onContinueLoadingRequested(LtQ1;)V

    return-void
.end method

.method public final onPrepared(LmY0;)V
    .locals 0

    iget-object p1, p0, LNa2;->c:LlY0;

    invoke-static {p1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LlY0;

    invoke-interface {p1, p0}, LlY0;->onPrepared(LmY0;)V

    return-void
.end method

.method public final p()J
    .locals 5

    iget-object v0, p0, LNa2;->a:LmY0;

    invoke-interface {v0}, LtQ1;->p()J

    move-result-wide v0

    const-wide/high16 v2, -0x8000000000000000L

    cmp-long v4, v0, v2

    if-nez v4, :cond_0

    return-wide v2

    :cond_0
    iget-wide v2, p0, LNa2;->b:J

    add-long/2addr v0, v2

    return-wide v0
.end method

.method public final r(JZ)V
    .locals 2

    iget-wide v0, p0, LNa2;->b:J

    sub-long/2addr p1, v0

    iget-object v0, p0, LNa2;->a:LmY0;

    invoke-interface {v0, p1, p2, p3}, LmY0;->r(JZ)V

    return-void
.end method

.method public final t(J)V
    .locals 2

    iget-wide v0, p0, LNa2;->b:J

    sub-long/2addr p1, v0

    iget-object v0, p0, LNa2;->a:LmY0;

    invoke-interface {v0, p1, p2}, LtQ1;->t(J)V

    return-void
.end method
