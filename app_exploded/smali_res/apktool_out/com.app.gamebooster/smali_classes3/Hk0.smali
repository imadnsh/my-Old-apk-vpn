.class public final LHk0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LoL1;


# instance fields
.field public final a:I

.field public final b:LLk0;

.field public c:I


# direct methods
.method public constructor <init>(LLk0;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LHk0;->b:LLk0;

    iput p2, p0, LHk0;->a:I

    const/4 p1, -0x1

    iput p1, p0, LHk0;->c:I

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 4

    iget v0, p0, LHk0;->c:I

    const/4 v1, -0x2

    iget-object v2, p0, LHk0;->b:LLk0;

    if-eq v0, v1, :cond_3

    const/4 v1, -0x1

    if-ne v0, v1, :cond_0

    invoke-virtual {v2}, LLk0;->D()V

    return-void

    :cond_0
    const/4 v1, -0x3

    if-eq v0, v1, :cond_2

    invoke-virtual {v2}, LLk0;->D()V

    iget-object v1, v2, LLk0;->v:[LKk0;

    aget-object v0, v1, v0

    iget-object v1, v0, LnL1;->h:LoX;

    if-eqz v1, :cond_2

    invoke-interface {v1}, LoX;->getState()I

    move-result v1

    const/4 v2, 0x1

    if-eq v1, v2, :cond_1

    goto :goto_0

    :cond_1
    iget-object v0, v0, LnL1;->h:LoX;

    invoke-interface {v0}, LoX;->getError()Landroidx/media3/exoplayer/drm/DrmSession$DrmSessionException;

    move-result-object v0

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/media3/exoplayer/drm/DrmSession$DrmSessionException;

    throw v0

    :cond_2
    :goto_0
    return-void

    :cond_3
    new-instance v0, Landroidx/media3/exoplayer/hls/SampleQueueMappingException;

    invoke-virtual {v2}, LLk0;->u()V

    iget-object v1, v2, LLk0;->I:LVc2;

    iget v2, p0, LHk0;->a:I

    invoke-virtual {v1, v2}, LVc2;->a(I)Landroidx/media3/common/TrackGroup;

    move-result-object v1

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, Landroidx/media3/common/TrackGroup;->getFormat(I)Landroidx/media3/common/Format;

    move-result-object v1

    iget-object v1, v1, Landroidx/media3/common/Format;->sampleMimeType:Ljava/lang/String;

    const-string v2, "Unable to bind a sample queue to TrackGroup with MIME type "

    const-string v3, "."

    invoke-static {v2, v1, v3}, Lvk;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final b(Lgz2;LJM;I)I
    .locals 19

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    iget v3, v0, LHk0;->c:I

    const/4 v4, -0x3

    if-ne v3, v4, :cond_0

    const/4 v1, 0x4

    invoke-virtual {v2, v1}, LWi;->e(I)V

    const/4 v1, -0x4

    return v1

    :cond_0
    invoke-virtual {v0}, LHk0;->e()Z

    move-result v3

    if-eqz v3, :cond_d

    iget v3, v0, LHk0;->c:I

    iget-object v5, v0, LHk0;->b:LLk0;

    iget-object v6, v5, LLk0;->n:Ljava/util/ArrayList;

    invoke-virtual {v5}, LLk0;->B()Z

    move-result v7

    if-eqz v7, :cond_1

    goto/16 :goto_5

    :cond_1
    invoke-virtual {v6}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v7

    const/4 v8, 0x0

    if-nez v7, :cond_6

    move v7, v8

    :goto_0
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    move-result v9

    add-int/lit8 v9, v9, -0x1

    if-ge v7, v9, :cond_4

    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Lrk0;

    iget v9, v9, Lrk0;->k:I

    iget-object v10, v5, LLk0;->v:[LKk0;

    array-length v10, v10

    move v11, v8

    :goto_1
    if-ge v11, v10, :cond_3

    iget-object v12, v5, LLk0;->N:[Z

    aget-boolean v12, v12, v11

    if-eqz v12, :cond_2

    iget-object v12, v5, LLk0;->v:[LKk0;

    aget-object v12, v12, v11

    invoke-virtual {v12}, LnL1;->s()J

    move-result-wide v12

    int-to-long v14, v9

    cmp-long v12, v12, v14

    if-nez v12, :cond_2

    goto :goto_2

    :cond_2
    add-int/lit8 v11, v11, 0x1

    goto :goto_1

    :cond_3
    add-int/lit8 v7, v7, 0x1

    goto :goto_0

    :cond_4
    :goto_2
    invoke-static {v6, v8, v7}, Landroidx/media3/common/util/Util;->removeRange(Ljava/util/List;II)V

    invoke-virtual {v6, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lrk0;

    iget-object v12, v7, Lzw;->d:Landroidx/media3/common/Format;

    iget-object v9, v5, LLk0;->G:Landroidx/media3/common/Format;

    invoke-virtual {v12, v9}, Landroidx/media3/common/Format;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_5

    iget-object v9, v5, LLk0;->k:LwY0;

    iget v11, v5, LLk0;->b:I

    iget v13, v7, Lzw;->e:I

    iget-object v14, v7, Lzw;->f:Ljava/lang/Object;

    move-object v10, v9

    iget-wide v8, v7, Lzw;->g:J

    move-wide v7, v8

    new-instance v9, LhY0;

    invoke-static {v7, v8}, Landroidx/media3/common/util/Util;->usToMs(J)J

    move-result-wide v15

    const-wide v17, -0x7fffffffffffffffL    # -4.9E-324

    move-object v7, v10

    const/4 v10, 0x1

    invoke-direct/range {v9 .. v18}, LhY0;-><init>(IILandroidx/media3/common/Format;ILjava/lang/Object;JJ)V

    invoke-virtual {v7, v9}, LwY0;->a(LhY0;)V

    :cond_5
    iput-object v12, v5, LLk0;->G:Landroidx/media3/common/Format;

    :cond_6
    invoke-virtual {v6}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v7

    if-nez v7, :cond_7

    const/4 v7, 0x0

    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lrk0;

    iget-boolean v8, v8, Lrk0;->K:Z

    if-nez v8, :cond_8

    goto :goto_5

    :cond_7
    const/4 v7, 0x0

    :cond_8
    iget-object v4, v5, LLk0;->v:[LKk0;

    aget-object v4, v4, v3

    iget-boolean v8, v5, LLk0;->T:Z

    move/from16 v9, p3

    invoke-virtual {v4, v1, v2, v9, v8}, LnL1;->t(Lgz2;LJM;IZ)I

    move-result v2

    const/4 v4, -0x5

    if-ne v2, v4, :cond_c

    iget-object v4, v1, Lgz2;->c:Ljava/lang/Object;

    check-cast v4, Landroidx/media3/common/Format;

    invoke-static {v4}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroidx/media3/common/Format;

    iget v8, v5, LLk0;->B:I

    if-ne v3, v8, :cond_b

    iget-object v8, v5, LLk0;->v:[LKk0;

    aget-object v3, v8, v3

    invoke-virtual {v3}, LnL1;->s()J

    move-result-wide v8

    invoke-static {v8, v9}, LUv2;->q(J)I

    move-result v3

    move v8, v7

    :goto_3
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    move-result v7

    if-ge v8, v7, :cond_9

    invoke-virtual {v6, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lrk0;

    iget v7, v7, Lrk0;->k:I

    if-eq v7, v3, :cond_9

    add-int/lit8 v8, v8, 0x1

    goto :goto_3

    :cond_9
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    move-result v3

    if-ge v8, v3, :cond_a

    invoke-virtual {v6, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lrk0;

    iget-object v3, v3, Lzw;->d:Landroidx/media3/common/Format;

    goto :goto_4

    :cond_a
    iget-object v3, v5, LLk0;->F:Landroidx/media3/common/Format;

    invoke-static {v3}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroidx/media3/common/Format;

    :goto_4
    invoke-virtual {v4, v3}, Landroidx/media3/common/Format;->withManifestFormatInfo(Landroidx/media3/common/Format;)Landroidx/media3/common/Format;

    move-result-object v4

    :cond_b
    iput-object v4, v1, Lgz2;->c:Ljava/lang/Object;

    :cond_c
    return v2

    :cond_d
    :goto_5
    return v4
.end method

.method public final c(J)I
    .locals 4

    invoke-virtual {p0}, LHk0;->e()Z

    move-result v0

    if-eqz v0, :cond_6

    iget v0, p0, LHk0;->c:I

    iget-object v1, p0, LHk0;->b:LLk0;

    invoke-virtual {v1}, LLk0;->B()Z

    move-result v2

    if-eqz v2, :cond_0

    goto :goto_2

    :cond_0
    iget-object v2, v1, LLk0;->v:[LKk0;

    aget-object v2, v2, v0

    iget-boolean v3, v1, LLk0;->T:Z

    invoke-virtual {v2, p1, p2, v3}, LnL1;->n(JZ)I

    move-result p1

    iget-object p2, v1, LLk0;->n:Ljava/util/ArrayList;

    if-eqz p2, :cond_2

    invoke-virtual {p2}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_1

    goto :goto_0

    :cond_1
    const/4 v1, 0x1

    invoke-static {v1, p2}, Lvk;->g(ILjava/util/ArrayList;)Ljava/lang/Object;

    move-result-object p2

    goto :goto_1

    :cond_2
    invoke-virtual {p2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p2

    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_4

    :cond_3
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-nez v3, :cond_3

    move-object p2, v1

    goto :goto_1

    :cond_4
    :goto_0
    const/4 p2, 0x0

    :goto_1
    check-cast p2, Lrk0;

    if-eqz p2, :cond_5

    iget-boolean v1, p2, Lrk0;->K:Z

    if-nez v1, :cond_5

    invoke-virtual {v2}, LnL1;->l()I

    move-result v1

    invoke-virtual {p2, v0}, Lrk0;->d(I)I

    move-result p2

    sub-int/2addr p2, v1

    invoke-static {p1, p2}, Ljava/lang/Math;->min(II)I

    move-result p1

    :cond_5
    invoke-virtual {v2, p1}, LnL1;->x(I)V

    return p1

    :cond_6
    :goto_2
    const/4 p1, 0x0

    return p1
.end method

.method public final d()V
    .locals 6

    iget v0, p0, LHk0;->c:I

    const/4 v1, 0x1

    const/4 v2, -0x1

    if-ne v0, v2, :cond_0

    move v0, v1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkArgument(Z)V

    iget-object v0, p0, LHk0;->b:LLk0;

    invoke-virtual {v0}, LLk0;->u()V

    iget-object v3, v0, LLk0;->K:[I

    invoke-static {v3}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v3, v0, LLk0;->K:[I

    iget v4, p0, LHk0;->a:I

    aget v3, v3, v4

    const/4 v5, -0x2

    if-ne v3, v2, :cond_2

    iget-object v1, v0, LLk0;->J:Ljava/util/Set;

    iget-object v0, v0, LLk0;->I:LVc2;

    invoke-virtual {v0, v4}, LVc2;->a(I)Landroidx/media3/common/TrackGroup;

    move-result-object v0

    invoke-interface {v1, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    const/4 v3, -0x3

    goto :goto_2

    :cond_1
    :goto_1
    move v3, v5

    goto :goto_2

    :cond_2
    iget-object v0, v0, LLk0;->N:[Z

    aget-boolean v2, v0, v3

    if-eqz v2, :cond_3

    goto :goto_1

    :cond_3
    aput-boolean v1, v0, v3

    :goto_2
    iput v3, p0, LHk0;->c:I

    return-void
.end method

.method public final e()Z
    .locals 2

    iget v0, p0, LHk0;->c:I

    const/4 v1, -0x1

    if-eq v0, v1, :cond_0

    const/4 v1, -0x3

    if-eq v0, v1, :cond_0

    const/4 v1, -0x2

    if-eq v0, v1, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final isReady()Z
    .locals 3

    iget v0, p0, LHk0;->c:I

    const/4 v1, -0x3

    if-eq v0, v1, :cond_1

    invoke-virtual {p0}, LHk0;->e()Z

    move-result v0

    if-eqz v0, :cond_0

    iget v0, p0, LHk0;->c:I

    iget-object v1, p0, LHk0;->b:LLk0;

    invoke-virtual {v1}, LLk0;->B()Z

    move-result v2

    if-nez v2, :cond_0

    iget-object v2, v1, LLk0;->v:[LKk0;

    aget-object v0, v2, v0

    iget-boolean v1, v1, LLk0;->T:Z

    invoke-virtual {v0, v1}, LnL1;->p(Z)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    return v0

    :cond_1
    :goto_0
    const/4 v0, 0x1

    return v0
.end method
