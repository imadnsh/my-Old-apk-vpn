.class public final LkW0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LmY0;
.implements LlY0;


# instance fields
.field public final a:LrY0;

.field public final b:J

.field public final c:LQM;

.field public d:LtY0;

.field public e:LmY0;

.field public f:LlY0;

.field public g:Z

.field public h:J


# direct methods
.method public constructor <init>(LrY0;LQM;J)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LkW0;->a:LrY0;

    iput-object p2, p0, LkW0;->c:LQM;

    iput-wide p3, p0, LkW0;->b:J

    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    iput-wide p1, p0, LkW0;->h:J

    return-void
.end method


# virtual methods
.method public final a(LrY0;)V
    .locals 4

    iget-wide v0, p0, LkW0;->h:J

    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v2, v0, v2

    if-eqz v2, :cond_0

    goto :goto_0

    :cond_0
    iget-wide v0, p0, LkW0;->b:J

    :goto_0
    iget-object v2, p0, LkW0;->d:LtY0;

    invoke-static {v2}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LtY0;

    iget-object v3, p0, LkW0;->c:LQM;

    invoke-interface {v2, p1, v3, v0, v1}, LtY0;->c(LrY0;LQM;J)LmY0;

    move-result-object p1

    iput-object p1, p0, LkW0;->e:LmY0;

    iget-object v2, p0, LkW0;->f:LlY0;

    if-eqz v2, :cond_1

    invoke-interface {p1, p0, v0, v1}, LmY0;->l(LlY0;J)V

    :cond_1
    return-void
.end method

.method public final b([Ld40;[Z[LoL1;[ZJ)J
    .locals 12

    iget-wide v0, p0, LkW0;->h:J

    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v4, v0, v2

    if-eqz v4, :cond_0

    iget-wide v4, p0, LkW0;->b:J

    cmp-long v4, p5, v4

    if-nez v4, :cond_0

    move-wide v10, v0

    goto :goto_0

    :cond_0
    move-wide/from16 v10, p5

    :goto_0
    iput-wide v2, p0, LkW0;->h:J

    iget-object v0, p0, LkW0;->e:LmY0;

    invoke-static {v0}, Landroidx/media3/common/util/Util;->castNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    move-object v5, v0

    check-cast v5, LmY0;

    move-object v6, p1

    move-object v7, p2

    move-object v8, p3

    move-object/from16 v9, p4

    invoke-interface/range {v5 .. v11}, LmY0;->b([Ld40;[Z[LoL1;[ZJ)J

    move-result-wide p1

    return-wide p1
.end method

.method public final c()J
    .locals 2

    iget-object v0, p0, LkW0;->e:LmY0;

    invoke-static {v0}, Landroidx/media3/common/util/Util;->castNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LmY0;

    invoke-interface {v0}, LtQ1;->c()J

    move-result-wide v0

    return-wide v0
.end method

.method public final d(JLWO1;)J
    .locals 1

    iget-object v0, p0, LkW0;->e:LmY0;

    invoke-static {v0}, Landroidx/media3/common/util/Util;->castNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LmY0;

    invoke-interface {v0, p1, p2, p3}, LmY0;->d(JLWO1;)J

    move-result-wide p1

    return-wide p1
.end method

.method public final f(J)J
    .locals 1

    iget-object v0, p0, LkW0;->e:LmY0;

    invoke-static {v0}, Landroidx/media3/common/util/Util;->castNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LmY0;

    invoke-interface {v0, p1, p2}, LmY0;->f(J)J

    move-result-wide p1

    return-wide p1
.end method

.method public final g()J
    .locals 2

    iget-object v0, p0, LkW0;->e:LmY0;

    invoke-static {v0}, Landroidx/media3/common/util/Util;->castNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LmY0;

    invoke-interface {v0}, LmY0;->g()J

    move-result-wide v0

    return-wide v0
.end method

.method public final isLoading()Z
    .locals 1

    iget-object v0, p0, LkW0;->e:LmY0;

    if-eqz v0, :cond_0

    invoke-interface {v0}, LtQ1;->isLoading()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final j()V
    .locals 1

    :try_start_0
    iget-object v0, p0, LkW0;->e:LmY0;

    if-eqz v0, :cond_0

    invoke-interface {v0}, LmY0;->j()V

    return-void

    :catch_0
    move-exception v0

    goto :goto_0

    :cond_0
    iget-object v0, p0, LkW0;->d:LtY0;

    if-eqz v0, :cond_1

    invoke-interface {v0}, LtY0;->d()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    :cond_1
    return-void

    :goto_0
    throw v0
.end method

.method public final l(LlY0;J)V
    .locals 2

    iput-object p1, p0, LkW0;->f:LlY0;

    iget-object p1, p0, LkW0;->e:LmY0;

    if-eqz p1, :cond_1

    iget-wide p2, p0, LkW0;->h:J

    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v0, p2, v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    iget-wide p2, p0, LkW0;->b:J

    :goto_0
    invoke-interface {p1, p0, p2, p3}, LmY0;->l(LlY0;J)V

    :cond_1
    return-void
.end method

.method public final m()LVc2;
    .locals 1

    iget-object v0, p0, LkW0;->e:LmY0;

    invoke-static {v0}, Landroidx/media3/common/util/Util;->castNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LmY0;

    invoke-interface {v0}, LmY0;->m()LVc2;

    move-result-object v0

    return-object v0
.end method

.method public final o(LqQ0;)Z
    .locals 1

    iget-object v0, p0, LkW0;->e:LmY0;

    if-eqz v0, :cond_0

    invoke-interface {v0, p1}, LtQ1;->o(LqQ0;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public final onContinueLoadingRequested(LtQ1;)V
    .locals 0

    check-cast p1, LmY0;

    iget-object p1, p0, LkW0;->f:LlY0;

    invoke-static {p1}, Landroidx/media3/common/util/Util;->castNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LlY0;

    invoke-interface {p1, p0}, LsQ1;->onContinueLoadingRequested(LtQ1;)V

    return-void
.end method

.method public final onPrepared(LmY0;)V
    .locals 0

    iget-object p1, p0, LkW0;->f:LlY0;

    invoke-static {p1}, Landroidx/media3/common/util/Util;->castNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LlY0;

    invoke-interface {p1, p0}, LlY0;->onPrepared(LmY0;)V

    return-void
.end method

.method public final p()J
    .locals 2

    iget-object v0, p0, LkW0;->e:LmY0;

    invoke-static {v0}, Landroidx/media3/common/util/Util;->castNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LmY0;

    invoke-interface {v0}, LtQ1;->p()J

    move-result-wide v0

    return-wide v0
.end method

.method public final r(JZ)V
    .locals 1

    iget-object v0, p0, LkW0;->e:LmY0;

    invoke-static {v0}, Landroidx/media3/common/util/Util;->castNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LmY0;

    invoke-interface {v0, p1, p2, p3}, LmY0;->r(JZ)V

    return-void
.end method

.method public final t(J)V
    .locals 1

    iget-object v0, p0, LkW0;->e:LmY0;

    invoke-static {v0}, Landroidx/media3/common/util/Util;->castNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LmY0;

    invoke-interface {v0, p1, p2}, LtQ1;->t(J)V

    return-void
.end method
