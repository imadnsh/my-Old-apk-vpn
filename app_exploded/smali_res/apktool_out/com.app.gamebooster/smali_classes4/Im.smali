.class public abstract LIm;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LTG1;
.implements LUG1;


# instance fields
.field public final a:Ljava/lang/Object;

.field public final b:I

.field public final c:Lgz2;

.field public d:LVG1;

.field public e:I

.field public f:Lup1;

.field public g:Landroidx/media3/common/util/Clock;

.field public h:I

.field public i:LoL1;

.field public j:[Landroidx/media3/common/Format;

.field public k:J

.field public l:J

.field public m:J

.field public n:Z

.field public o:Z

.field public p:Landroidx/media3/common/Timeline;

.field public q:LoQ;


# direct methods
.method public constructor <init>(I)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, LIm;->a:Ljava/lang/Object;

    iput p1, p0, LIm;->b:I

    new-instance p1, Lgz2;

    const/16 v0, 0xe

    const/4 v1, 0x0

    invoke-direct {p1, v0, v1}, Lgz2;-><init>(IC)V

    iput-object p1, p0, LIm;->c:Lgz2;

    const-wide/high16 v0, -0x8000000000000000L

    iput-wide v0, p0, LIm;->m:J

    sget-object p1, Landroidx/media3/common/Timeline;->EMPTY:Landroidx/media3/common/Timeline;

    iput-object p1, p0, LIm;->p:Landroidx/media3/common/Timeline;

    return-void
.end method


# virtual methods
.method public handleMessage(ILjava/lang/Object;)V
    .locals 0

    return-void
.end method

.method public i()I
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public isEnded()Z
    .locals 1

    invoke-virtual {p0}, LIm;->o()Z

    move-result v0

    return v0
.end method

.method public k()LGX0;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public final l(Ljava/lang/Exception;Landroidx/media3/common/Format;ZI)Landroidx/media3/exoplayer/ExoPlaybackException;
    .locals 10

    const/4 v0, 0x4

    if-eqz p2, :cond_0

    iget-boolean v1, p0, LIm;->o:Z

    if-nez v1, :cond_0

    const/4 v1, 0x1

    iput-boolean v1, p0, LIm;->o:Z

    const/4 v1, 0x0

    :try_start_0
    invoke-interface {p0, p2}, LUG1;->e(Landroidx/media3/common/Format;)I

    move-result v2
    :try_end_0
    .catch Landroidx/media3/exoplayer/ExoPlaybackException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    and-int/lit8 v2, v2, 0x7

    iput-boolean v1, p0, LIm;->o:Z

    goto :goto_0

    :catchall_0
    move-exception v0

    iput-boolean v1, p0, LIm;->o:Z

    throw v0

    :catch_0
    iput-boolean v1, p0, LIm;->o:Z

    :cond_0
    move v2, v0

    :goto_0
    invoke-interface {p0}, LTG1;->getName()Ljava/lang/String;

    move-result-object v5

    iget v6, p0, LIm;->e:I

    new-instance v1, Landroidx/media3/exoplayer/ExoPlaybackException;

    if-nez p2, :cond_1

    move v8, v0

    goto :goto_1

    :cond_1
    move v8, v2

    :goto_1
    const/4 v2, 0x1

    move-object v3, p1

    move-object v7, p2

    move v9, p3

    move v4, p4

    invoke-direct/range {v1 .. v9}, Landroidx/media3/exoplayer/ExoPlaybackException;-><init>(ILjava/lang/Throwable;ILjava/lang/String;ILandroidx/media3/common/Format;IZ)V

    return-object v1
.end method

.method public final m()Landroidx/media3/common/util/Clock;
    .locals 1

    iget-object v0, p0, LIm;->g:Landroidx/media3/common/util/Clock;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/media3/common/util/Clock;

    return-object v0
.end method

.method public final n()LVG1;
    .locals 1

    iget-object v0, p0, LIm;->d:LVG1;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LVG1;

    return-object v0
.end method

.method public final o()Z
    .locals 4

    iget-wide v0, p0, LIm;->m:J

    const-wide/high16 v2, -0x8000000000000000L

    cmp-long v0, v0, v2

    if-nez v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public abstract p()V
.end method

.method public q(ZZ)V
    .locals 0

    return-void
.end method

.method public abstract r(JZ)V
.end method

.method public s()V
    .locals 0

    return-void
.end method

.method public t()V
    .locals 0

    return-void
.end method

.method public u()V
    .locals 0

    return-void
.end method

.method public v()V
    .locals 0

    return-void
.end method

.method public abstract w([Landroidx/media3/common/Format;JJ)V
.end method

.method public final x(Lgz2;LJM;I)I
    .locals 5

    iget-object v0, p0, LIm;->i:LoL1;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LoL1;

    invoke-interface {v0, p1, p2, p3}, LoL1;->b(Lgz2;LJM;I)I

    move-result p3

    const/4 v0, -0x4

    if-ne p3, v0, :cond_2

    const/4 p1, 0x4

    invoke-virtual {p2, p1}, LWi;->i(I)Z

    move-result p1

    if-eqz p1, :cond_1

    const-wide/high16 p1, -0x8000000000000000L

    iput-wide p1, p0, LIm;->m:J

    iget-boolean p1, p0, LIm;->n:Z

    if-eqz p1, :cond_0

    return v0

    :cond_0
    const/4 p1, -0x3

    return p1

    :cond_1
    iget-wide v0, p2, LJM;->g:J

    iget-wide v2, p0, LIm;->k:J

    add-long/2addr v0, v2

    iput-wide v0, p2, LJM;->g:J

    iget-wide p1, p0, LIm;->m:J

    invoke-static {p1, p2, v0, v1}, Ljava/lang/Math;->max(JJ)J

    move-result-wide p1

    iput-wide p1, p0, LIm;->m:J

    return p3

    :cond_2
    const/4 p2, -0x5

    if-ne p3, p2, :cond_3

    iget-object p2, p1, Lgz2;->c:Ljava/lang/Object;

    check-cast p2, Landroidx/media3/common/Format;

    invoke-static {p2}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Landroidx/media3/common/Format;

    iget-wide v0, p2, Landroidx/media3/common/Format;->subsampleOffsetUs:J

    const-wide v2, 0x7fffffffffffffffL

    cmp-long v0, v0, v2

    if-eqz v0, :cond_3

    invoke-virtual {p2}, Landroidx/media3/common/Format;->buildUpon()Landroidx/media3/common/Format$Builder;

    move-result-object v0

    iget-wide v1, p2, Landroidx/media3/common/Format;->subsampleOffsetUs:J

    iget-wide v3, p0, LIm;->k:J

    add-long/2addr v1, v3

    invoke-virtual {v0, v1, v2}, Landroidx/media3/common/Format$Builder;->setSubsampleOffsetUs(J)Landroidx/media3/common/Format$Builder;

    move-result-object p2

    invoke-virtual {p2}, Landroidx/media3/common/Format$Builder;->build()Landroidx/media3/common/Format;

    move-result-object p2

    iput-object p2, p1, Lgz2;->c:Ljava/lang/Object;

    :cond_3
    return p3
.end method

.method public final y([Landroidx/media3/common/Format;LoL1;JJLrY0;)V
    .locals 6

    iget-boolean p7, p0, LIm;->n:Z

    xor-int/lit8 p7, p7, 0x1

    invoke-static {p7}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    iput-object p2, p0, LIm;->i:LoL1;

    iget-wide v0, p0, LIm;->m:J

    const-wide/high16 v2, -0x8000000000000000L

    cmp-long p2, v0, v2

    if-nez p2, :cond_0

    iput-wide p3, p0, LIm;->m:J

    :cond_0
    iput-object p1, p0, LIm;->j:[Landroidx/media3/common/Format;

    iput-wide p5, p0, LIm;->k:J

    move-object v0, p0

    move-object v1, p1

    move-wide v2, p3

    move-wide v4, p5

    invoke-virtual/range {v0 .. v5}, LIm;->w([Landroidx/media3/common/Format;JJ)V

    return-void
.end method

.method public final z()V
    .locals 1

    iget v0, p0, LIm;->h:I

    if-nez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    iget-object v0, p0, LIm;->c:Lgz2;

    invoke-virtual {v0}, Lgz2;->k()V

    invoke-virtual {p0}, LIm;->t()V

    return-void
.end method
