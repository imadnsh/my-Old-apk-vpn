.class public final LaV1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LmY0;
.implements LcQ0;


# instance fields
.field public final a:LSJ;

.field public final b:LMJ;

.field public final c:Lud2;

.field public final d:LXO;

.field public final e:LwY0;

.field public final f:LVc2;

.field public final g:Ljava/util/ArrayList;

.field public final h:J

.field public final i:LHS;

.field public final j:Landroidx/media3/common/Format;

.field public final k:Z

.field public l:Z

.field public m:[B

.field public n:I


# direct methods
.method public constructor <init>(LSJ;LMJ;Lud2;Landroidx/media3/common/Format;JLXO;LwY0;Z)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LaV1;->a:LSJ;

    iput-object p2, p0, LaV1;->b:LMJ;

    iput-object p3, p0, LaV1;->c:Lud2;

    iput-object p4, p0, LaV1;->j:Landroidx/media3/common/Format;

    iput-wide p5, p0, LaV1;->h:J

    iput-object p7, p0, LaV1;->d:LXO;

    iput-object p8, p0, LaV1;->e:LwY0;

    iput-boolean p9, p0, LaV1;->k:Z

    new-instance p1, LVc2;

    new-instance p2, Landroidx/media3/common/TrackGroup;

    filled-new-array {p4}, [Landroidx/media3/common/Format;

    move-result-object p3

    invoke-direct {p2, p3}, Landroidx/media3/common/TrackGroup;-><init>([Landroidx/media3/common/Format;)V

    filled-new-array {p2}, [Landroidx/media3/common/TrackGroup;

    move-result-object p2

    invoke-direct {p1, p2}, LVc2;-><init>([Landroidx/media3/common/TrackGroup;)V

    iput-object p1, p0, LaV1;->f:LVc2;

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, LaV1;->g:Ljava/util/ArrayList;

    new-instance p1, LHS;

    const-string p2, "SingleSampleMediaPeriod"

    invoke-direct {p1, p2}, LHS;-><init>(Ljava/lang/String;)V

    iput-object p1, p0, LaV1;->i:LHS;

    return-void
.end method


# virtual methods
.method public final a(LeQ0;JJZ)V
    .locals 11

    check-cast p1, LZU1;

    iget-object p1, p1, LZU1;->b:LI02;

    new-instance v1, LYP0;

    iget-object p1, p1, LI02;->c:Landroid/net/Uri;

    move-wide p1, p4

    invoke-direct {v1, p1, p2}, LYP0;-><init>(J)V

    iget-object p1, p0, LaV1;->d:LXO;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-wide/16 v7, 0x0

    iget-wide v9, p0, LaV1;->h:J

    iget-object v0, p0, LaV1;->e:LwY0;

    const/4 v2, 0x1

    const/4 v3, -0x1

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    invoke-virtual/range {v0 .. v10}, LwY0;->b(LYP0;IILandroidx/media3/common/Format;ILjava/lang/Object;JJ)V

    return-void
.end method

.method public final b([Ld40;[Z[LoL1;[ZJ)J
    .locals 4

    const/4 v0, 0x0

    :goto_0
    array-length v1, p1

    if-ge v0, v1, :cond_3

    aget-object v1, p3, v0

    iget-object v2, p0, LaV1;->g:Ljava/util/ArrayList;

    if-eqz v1, :cond_1

    aget-object v3, p1, v0

    if-eqz v3, :cond_0

    aget-boolean v3, p2, v0

    if-nez v3, :cond_1

    :cond_0
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    const/4 v1, 0x0

    aput-object v1, p3, v0

    :cond_1
    aget-object v1, p3, v0

    if-nez v1, :cond_2

    aget-object v1, p1, v0

    if-eqz v1, :cond_2

    new-instance v1, LYU1;

    invoke-direct {v1, p0}, LYU1;-><init>(LaV1;)V

    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    aput-object v1, p3, v0

    const/4 v1, 0x1

    aput-boolean v1, p4, v0

    :cond_2
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_3
    return-wide p5
.end method

.method public final c()J
    .locals 2

    iget-boolean v0, p0, LaV1;->l:Z

    if-nez v0, :cond_1

    iget-object v0, p0, LaV1;->i:LHS;

    invoke-virtual {v0}, LHS;->I()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const-wide/16 v0, 0x0

    return-wide v0

    :cond_1
    :goto_0
    const-wide/high16 v0, -0x8000000000000000L

    return-wide v0
.end method

.method public final d(JLWO1;)J
    .locals 0

    return-wide p1
.end method

.method public final e(LeQ0;JJ)V
    .locals 11

    check-cast p1, LZU1;

    iget-object p2, p1, LZU1;->b:LI02;

    iget-wide p2, p2, LI02;->b:J

    long-to-int p2, p2

    iput p2, p0, LaV1;->n:I

    iget-object p2, p1, LZU1;->c:[B

    invoke-static {p2}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, [B

    iput-object p2, p0, LaV1;->m:[B

    const/4 p2, 0x1

    iput-boolean p2, p0, LaV1;->l:Z

    iget-object p1, p1, LZU1;->b:LI02;

    new-instance v1, LYP0;

    iget-object p1, p1, LI02;->c:Landroid/net/Uri;

    move-wide p1, p4

    invoke-direct {v1, p1, p2}, LYP0;-><init>(J)V

    iget-object p1, p0, LaV1;->d:LXO;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-wide/16 v7, 0x0

    iget-wide v9, p0, LaV1;->h:J

    iget-object v0, p0, LaV1;->e:LwY0;

    const/4 v2, 0x1

    const/4 v3, -0x1

    iget-object v4, p0, LaV1;->j:Landroidx/media3/common/Format;

    const/4 v5, 0x0

    const/4 v6, 0x0

    invoke-virtual/range {v0 .. v10}, LwY0;->d(LYP0;IILandroidx/media3/common/Format;ILjava/lang/Object;JJ)V

    return-void
.end method

.method public final f(J)J
    .locals 4

    const/4 v0, 0x0

    :goto_0
    iget-object v1, p0, LaV1;->g:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v2

    if-ge v0, v2, :cond_1

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LYU1;

    iget v2, v1, LYU1;->a:I

    const/4 v3, 0x2

    if-ne v2, v3, :cond_0

    const/4 v2, 0x1

    iput v2, v1, LYU1;->a:I

    :cond_0
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_1
    return-wide p1
.end method

.method public final g()J
    .locals 2

    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    return-wide v0
.end method

.method public final isLoading()Z
    .locals 1

    iget-object v0, p0, LaV1;->i:LHS;

    invoke-virtual {v0}, LHS;->I()Z

    move-result v0

    return v0
.end method

.method public final j()V
    .locals 0

    return-void
.end method

.method public final l(LlY0;J)V
    .locals 0

    invoke-interface {p1, p0}, LlY0;->onPrepared(LmY0;)V

    return-void
.end method

.method public final m()LVc2;
    .locals 1

    iget-object v0, p0, LaV1;->f:LVc2;

    return-object v0
.end method

.method public final o(LqQ0;)Z
    .locals 14

    iget-boolean p1, p0, LaV1;->l:Z

    if-nez p1, :cond_2

    iget-object p1, p0, LaV1;->i:LHS;

    invoke-virtual {p1}, LHS;->I()Z

    move-result v0

    if-nez v0, :cond_2

    iget-object v0, p1, LHS;->c:Ljava/lang/Object;

    check-cast v0, Ljava/io/IOException;

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, LaV1;->b:LMJ;

    invoke-interface {v0}, LMJ;->createDataSource()LOJ;

    move-result-object v0

    iget-object v1, p0, LaV1;->c:Lud2;

    if-eqz v1, :cond_1

    invoke-interface {v0, v1}, LOJ;->addTransferListener(Lud2;)V

    :cond_1
    new-instance v1, LZU1;

    iget-object v2, p0, LaV1;->a:LSJ;

    invoke-direct {v1, v0, v2}, LZU1;-><init>(LOJ;LSJ;)V

    iget-object v0, p0, LaV1;->d:LXO;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v0, 0x3

    invoke-virtual {p1, v1, p0, v0}, LHS;->X(LeQ0;LcQ0;I)J

    new-instance v4, LYP0;

    invoke-direct {v4, v2}, LYP0;-><init>(LSJ;)V

    const-wide/16 v10, 0x0

    iget-wide v12, p0, LaV1;->h:J

    iget-object v3, p0, LaV1;->e:LwY0;

    const/4 v5, 0x1

    const/4 v6, -0x1

    iget-object v7, p0, LaV1;->j:Landroidx/media3/common/Format;

    const/4 v8, 0x0

    const/4 v9, 0x0

    invoke-virtual/range {v3 .. v13}, LwY0;->h(LYP0;IILandroidx/media3/common/Format;ILjava/lang/Object;JJ)V

    const/4 p1, 0x1

    return p1

    :cond_2
    :goto_0
    const/4 p1, 0x0

    return p1
.end method

.method public final p()J
    .locals 2

    iget-boolean v0, p0, LaV1;->l:Z

    if-eqz v0, :cond_0

    const-wide/high16 v0, -0x8000000000000000L

    return-wide v0

    :cond_0
    const-wide/16 v0, 0x0

    return-wide v0
.end method

.method public final r(JZ)V
    .locals 0

    return-void
.end method

.method public final s(LeQ0;JJLjava/io/IOException;I)LXP0;
    .locals 13

    move-object/from16 v11, p6

    move/from16 v0, p7

    check-cast p1, LZU1;

    iget-object p1, p1, LZU1;->b:LI02;

    new-instance v1, LYP0;

    iget-object p1, p1, LI02;->c:Landroid/net/Uri;

    move-wide/from16 v2, p4

    invoke-direct {v1, v2, v3}, LYP0;-><init>(J)V

    iget-wide v2, p0, LaV1;->h:J

    invoke-static {v2, v3}, Landroidx/media3/common/util/Util;->usToMs(J)J

    iget-object p1, p0, LaV1;->d:LXO;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    instance-of p1, v11, Landroidx/media3/common/ParserException;

    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    if-nez p1, :cond_2

    instance-of p1, v11, Ljava/io/FileNotFoundException;

    if-nez p1, :cond_2

    instance-of p1, v11, Landroidx/media3/datasource/HttpDataSource$CleartextNotPermittedException;

    if-nez p1, :cond_2

    instance-of p1, v11, Landroidx/media3/exoplayer/upstream/Loader$UnexpectedLoaderException;

    if-nez p1, :cond_2

    sget p1, Landroidx/media3/datasource/DataSourceException;->b:I

    move-object p1, v11

    :goto_0
    if-eqz p1, :cond_1

    instance-of v4, p1, Landroidx/media3/datasource/DataSourceException;

    if-eqz v4, :cond_0

    move-object v4, p1

    check-cast v4, Landroidx/media3/datasource/DataSourceException;

    iget v4, v4, Landroidx/media3/datasource/DataSourceException;->a:I

    const/16 v5, 0x7d8

    if-ne v4, v5, :cond_0

    goto :goto_1

    :cond_0
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object p1

    goto :goto_0

    :cond_1
    add-int/lit8 p1, v0, -0x1

    mul-int/lit16 p1, p1, 0x3e8

    const/16 v4, 0x1388

    invoke-static {p1, v4}, Ljava/lang/Math;->min(II)I

    move-result p1

    int-to-long v4, p1

    goto :goto_2

    :cond_2
    :goto_1
    move-wide v4, v2

    :goto_2
    cmp-long p1, v4, v2

    const/4 v2, 0x1

    const/4 v3, 0x0

    if-eqz p1, :cond_4

    const/4 v6, 0x3

    if-lt v0, v6, :cond_3

    goto :goto_3

    :cond_3
    move v0, v3

    goto :goto_4

    :cond_4
    :goto_3
    move v0, v2

    :goto_4
    iget-boolean v6, p0, LaV1;->k:Z

    if-eqz v6, :cond_5

    if-eqz v0, :cond_5

    const-string p1, "SingleSampleMediaPeriod"

    const-string v0, "Loading failed, treating as end-of-stream."

    invoke-static {p1, v0, v11}, Landroidx/media3/common/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    iput-boolean v2, p0, LaV1;->l:Z

    sget-object p1, LHS;->h:LXP0;

    goto :goto_5

    :cond_5
    if-eqz p1, :cond_6

    new-instance p1, LXP0;

    invoke-direct {p1, v3, v4, v5, v3}, LXP0;-><init>(IJZ)V

    goto :goto_5

    :cond_6
    sget-object p1, LHS;->i:LXP0;

    :goto_5
    iget v0, p1, LXP0;->a:I

    if-eqz v0, :cond_7

    if-ne v0, v2, :cond_8

    :cond_7
    move v3, v2

    :cond_8
    xor-int/lit8 v12, v3, 0x1

    const-wide/16 v7, 0x0

    iget-wide v9, p0, LaV1;->h:J

    iget-object v0, p0, LaV1;->e:LwY0;

    const/4 v2, 0x1

    const/4 v3, -0x1

    iget-object v4, p0, LaV1;->j:Landroidx/media3/common/Format;

    const/4 v5, 0x0

    const/4 v6, 0x0

    invoke-virtual/range {v0 .. v12}, LwY0;->f(LYP0;IILandroidx/media3/common/Format;ILjava/lang/Object;JJLjava/io/IOException;Z)V

    return-object p1
.end method

.method public final t(J)V
    .locals 0

    return-void
.end method
