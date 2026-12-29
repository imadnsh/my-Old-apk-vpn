.class public final Landroidx/media3/exoplayer/n;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Landroidx/media3/common/Timeline$Period;

.field public final b:Landroidx/media3/common/Timeline$Window;

.field public final c:LJ7;

.field public final d:Landroidx/media3/common/util/HandlerWrapper;

.field public final e:Landroidx/media3/exoplayer/b;

.field public f:J

.field public g:I

.field public h:Z

.field public i:LnY0;

.field public j:LnY0;

.field public k:LnY0;

.field public l:I

.field public m:Ljava/lang/Object;

.field public n:J

.field public o:Landroidx/media3/exoplayer/ExoPlayer$PreloadConfiguration;

.field public p:Ljava/util/ArrayList;


# direct methods
.method public constructor <init>(LJ7;Landroidx/media3/common/util/HandlerWrapper;Landroidx/media3/exoplayer/b;Landroidx/media3/exoplayer/ExoPlayer$PreloadConfiguration;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/media3/exoplayer/n;->c:LJ7;

    iput-object p2, p0, Landroidx/media3/exoplayer/n;->d:Landroidx/media3/common/util/HandlerWrapper;

    iput-object p3, p0, Landroidx/media3/exoplayer/n;->e:Landroidx/media3/exoplayer/b;

    iput-object p4, p0, Landroidx/media3/exoplayer/n;->o:Landroidx/media3/exoplayer/ExoPlayer$PreloadConfiguration;

    new-instance p1, Landroidx/media3/common/Timeline$Period;

    invoke-direct {p1}, Landroidx/media3/common/Timeline$Period;-><init>()V

    iput-object p1, p0, Landroidx/media3/exoplayer/n;->a:Landroidx/media3/common/Timeline$Period;

    new-instance p1, Landroidx/media3/common/Timeline$Window;

    invoke-direct {p1}, Landroidx/media3/common/Timeline$Window;-><init>()V

    iput-object p1, p0, Landroidx/media3/exoplayer/n;->b:Landroidx/media3/common/Timeline$Window;

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Landroidx/media3/exoplayer/n;->p:Ljava/util/ArrayList;

    return-void
.end method

.method public static o(Landroidx/media3/common/Timeline;Ljava/lang/Object;JJLandroidx/media3/common/Timeline$Window;Landroidx/media3/common/Timeline$Period;)LrY0;
    .locals 14

    move-wide/from16 v0, p2

    move-object/from16 v2, p6

    move-object/from16 v4, p7

    invoke-virtual {p0, p1, v4}, Landroidx/media3/common/Timeline;->getPeriodByUid(Ljava/lang/Object;Landroidx/media3/common/Timeline$Period;)Landroidx/media3/common/Timeline$Period;

    iget v5, v4, Landroidx/media3/common/Timeline$Period;->windowIndex:I

    invoke-virtual {p0, v5, v2}, Landroidx/media3/common/Timeline;->getWindow(ILandroidx/media3/common/Timeline$Window;)Landroidx/media3/common/Timeline$Window;

    invoke-virtual/range {p0 .. p1}, Landroidx/media3/common/Timeline;->getIndexOfPeriod(Ljava/lang/Object;)I

    move-result v5

    move-object v7, p1

    :goto_0
    invoke-virtual {v4}, Landroidx/media3/common/Timeline$Period;->getAdGroupCount()I

    move-result v3

    const/4 v6, -0x1

    if-eqz v3, :cond_5

    const/4 v8, 0x1

    const/4 v9, 0x0

    if-ne v3, v8, :cond_0

    invoke-virtual {v4, v9}, Landroidx/media3/common/Timeline$Period;->isLivePostrollPlaceholder(I)Z

    move-result v10

    if-nez v10, :cond_5

    :cond_0
    invoke-virtual {v4}, Landroidx/media3/common/Timeline$Period;->getRemovedAdGroupCount()I

    move-result v10

    invoke-virtual {v4, v10}, Landroidx/media3/common/Timeline$Period;->isServerSideInsertedAdGroup(I)Z

    move-result v10

    if-eqz v10, :cond_5

    const-wide/16 v10, 0x0

    invoke-virtual {v4, v10, v11}, Landroidx/media3/common/Timeline$Period;->getAdGroupIndexForPositionUs(J)I

    move-result v12

    if-eq v12, v6, :cond_1

    goto :goto_4

    :cond_1
    iget-wide v12, v4, Landroidx/media3/common/Timeline$Period;->durationUs:J

    cmp-long v12, v12, v10

    if-nez v12, :cond_2

    goto :goto_3

    :cond_2
    add-int/lit8 v12, v3, -0x1

    invoke-virtual {v4, v12}, Landroidx/media3/common/Timeline$Period;->isLivePostrollPlaceholder(I)Z

    move-result v12

    if-eqz v12, :cond_3

    const/4 v12, 0x2

    goto :goto_1

    :cond_3
    move v12, v8

    :goto_1
    sub-int/2addr v3, v12

    :goto_2
    if-gt v9, v3, :cond_4

    invoke-virtual {v4, v9}, Landroidx/media3/common/Timeline$Period;->getContentResumeOffsetUs(I)J

    move-result-wide v12

    add-long/2addr v10, v12

    add-int/lit8 v9, v9, 0x1

    goto :goto_2

    :cond_4
    iget-wide v12, v4, Landroidx/media3/common/Timeline$Period;->durationUs:J

    cmp-long v3, v12, v10

    if-gtz v3, :cond_5

    :goto_3
    iget v3, v2, Landroidx/media3/common/Timeline$Window;->lastPeriodIndex:I

    if-gt v5, v3, :cond_5

    invoke-virtual {p0, v5, v4, v8}, Landroidx/media3/common/Timeline;->getPeriod(ILandroidx/media3/common/Timeline$Period;Z)Landroidx/media3/common/Timeline$Period;

    iget-object v3, v4, Landroidx/media3/common/Timeline$Period;->uid:Ljava/lang/Object;

    invoke-static {v3}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    add-int/lit8 v5, v5, 0x1

    goto :goto_0

    :cond_5
    :goto_4
    invoke-virtual {p0, v7, v4}, Landroidx/media3/common/Timeline;->getPeriodByUid(Ljava/lang/Object;Landroidx/media3/common/Timeline$Period;)Landroidx/media3/common/Timeline$Period;

    invoke-virtual {v4, v0, v1}, Landroidx/media3/common/Timeline$Period;->getAdGroupIndexForPositionUs(J)I

    move-result v8

    if-ne v8, v6, :cond_6

    invoke-virtual {v4, v0, v1}, Landroidx/media3/common/Timeline$Period;->getAdGroupIndexAfterPositionUs(J)I

    move-result p0

    new-instance v0, LrY0;

    move-wide/from16 v10, p4

    invoke-direct {v0, v7, v10, v11, p0}, LrY0;-><init>(Ljava/lang/Object;JI)V

    return-object v0

    :cond_6
    move-wide/from16 v10, p4

    invoke-virtual {v4, v8}, Landroidx/media3/common/Timeline$Period;->getFirstAdIndexToPlay(I)I

    move-result v9

    new-instance v6, LrY0;

    const/4 v12, -0x1

    invoke-direct/range {v6 .. v12}, LrY0;-><init>(Ljava/lang/Object;IIJI)V

    return-object v6
.end method


# virtual methods
.method public final a()LnY0;
    .locals 3

    iget-object v0, p0, Landroidx/media3/exoplayer/n;->i:LnY0;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return-object v1

    :cond_0
    iget-object v2, p0, Landroidx/media3/exoplayer/n;->j:LnY0;

    if-ne v0, v2, :cond_1

    iget-object v2, v0, LnY0;->l:LnY0;

    iput-object v2, p0, Landroidx/media3/exoplayer/n;->j:LnY0;

    :cond_1
    invoke-virtual {v0}, LnY0;->g()V

    iget v0, p0, Landroidx/media3/exoplayer/n;->l:I

    add-int/lit8 v0, v0, -0x1

    iput v0, p0, Landroidx/media3/exoplayer/n;->l:I

    if-nez v0, :cond_2

    iput-object v1, p0, Landroidx/media3/exoplayer/n;->k:LnY0;

    iget-object v0, p0, Landroidx/media3/exoplayer/n;->i:LnY0;

    iget-object v1, v0, LnY0;->b:Ljava/lang/Object;

    iput-object v1, p0, Landroidx/media3/exoplayer/n;->m:Ljava/lang/Object;

    iget-object v0, v0, LnY0;->f:LoY0;

    iget-object v0, v0, LoY0;->a:LrY0;

    iget-wide v0, v0, LrY0;->d:J

    iput-wide v0, p0, Landroidx/media3/exoplayer/n;->n:J

    :cond_2
    iget-object v0, p0, Landroidx/media3/exoplayer/n;->i:LnY0;

    iget-object v0, v0, LnY0;->l:LnY0;

    iput-object v0, p0, Landroidx/media3/exoplayer/n;->i:LnY0;

    invoke-virtual {p0}, Landroidx/media3/exoplayer/n;->l()V

    iget-object v0, p0, Landroidx/media3/exoplayer/n;->i:LnY0;

    return-object v0
.end method

.method public final b()V
    .locals 3

    iget v0, p0, Landroidx/media3/exoplayer/n;->l:I

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/n;->i:LnY0;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LnY0;

    iget-object v1, v0, LnY0;->b:Ljava/lang/Object;

    iput-object v1, p0, Landroidx/media3/exoplayer/n;->m:Ljava/lang/Object;

    iget-object v1, v0, LnY0;->f:LoY0;

    iget-object v1, v1, LoY0;->a:LrY0;

    iget-wide v1, v1, LrY0;->d:J

    iput-wide v1, p0, Landroidx/media3/exoplayer/n;->n:J

    :goto_0
    if-eqz v0, :cond_1

    invoke-virtual {v0}, LnY0;->g()V

    iget-object v0, v0, LnY0;->l:LnY0;

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    iput-object v0, p0, Landroidx/media3/exoplayer/n;->i:LnY0;

    iput-object v0, p0, Landroidx/media3/exoplayer/n;->k:LnY0;

    iput-object v0, p0, Landroidx/media3/exoplayer/n;->j:LnY0;

    const/4 v0, 0x0

    iput v0, p0, Landroidx/media3/exoplayer/n;->l:I

    invoke-virtual {p0}, Landroidx/media3/exoplayer/n;->l()V

    return-void
.end method

.method public final c(Landroidx/media3/common/Timeline;LnY0;J)LoY0;
    .locals 20

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v9, p2

    iget-object v2, v9, LnY0;->f:LoY0;

    iget-object v3, v2, LoY0;->a:LrY0;

    iget-object v10, v2, LoY0;->a:LrY0;

    iget-wide v11, v2, LoY0;->c:J

    iget-object v2, v3, LrY0;->a:Ljava/lang/Object;

    invoke-virtual {v1, v2}, Landroidx/media3/common/Timeline;->getIndexOfPeriod(Ljava/lang/Object;)I

    move-result v2

    iget v5, v0, Landroidx/media3/exoplayer/n;->g:I

    iget-boolean v6, v0, Landroidx/media3/exoplayer/n;->h:Z

    iget-object v3, v0, Landroidx/media3/exoplayer/n;->a:Landroidx/media3/common/Timeline$Period;

    iget-object v4, v0, Landroidx/media3/exoplayer/n;->b:Landroidx/media3/common/Timeline$Window;

    invoke-virtual/range {v1 .. v6}, Landroidx/media3/common/Timeline;->getNextPeriodIndex(ILandroidx/media3/common/Timeline$Period;Landroidx/media3/common/Timeline$Window;IZ)I

    move-result v2

    const/4 v3, -0x1

    const/4 v13, 0x0

    if-ne v2, v3, :cond_0

    return-object v13

    :cond_0
    iget-object v14, v0, Landroidx/media3/exoplayer/n;->a:Landroidx/media3/common/Timeline$Period;

    const/4 v15, 0x1

    invoke-virtual {v1, v2, v14, v15}, Landroidx/media3/common/Timeline;->getPeriod(ILandroidx/media3/common/Timeline$Period;Z)Landroidx/media3/common/Timeline$Period;

    move-result-object v3

    iget v4, v3, Landroidx/media3/common/Timeline$Period;->windowIndex:I

    iget-object v3, v14, Landroidx/media3/common/Timeline$Period;->uid:Ljava/lang/Object;

    invoke-static {v3}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    iget-wide v5, v10, LrY0;->d:J

    iget-object v7, v0, Landroidx/media3/exoplayer/n;->b:Landroidx/media3/common/Timeline$Window;

    invoke-virtual {v1, v4, v7}, Landroidx/media3/common/Timeline;->getWindow(ILandroidx/media3/common/Timeline$Window;)Landroidx/media3/common/Timeline$Window;

    move-result-object v7

    iget v7, v7, Landroidx/media3/common/Timeline$Window;->firstPeriodIndex:I

    const-wide v16, -0x7fffffffffffffffL    # -4.9E-324

    move-object/from16 v18, v13

    move-object/from16 v19, v14

    const-wide/16 v13, 0x0

    if-ne v7, v2, :cond_4

    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    move-wide/from16 v2, p3

    invoke-static {v13, v14, v2, v3}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v7

    iget-object v2, v0, Landroidx/media3/exoplayer/n;->b:Landroidx/media3/common/Timeline$Window;

    iget-object v3, v0, Landroidx/media3/exoplayer/n;->a:Landroidx/media3/common/Timeline$Period;

    invoke-virtual/range {v1 .. v8}, Landroidx/media3/common/Timeline;->getPeriodPositionUs(Landroidx/media3/common/Timeline$Window;Landroidx/media3/common/Timeline$Period;IJJ)Landroid/util/Pair;

    move-result-object v2

    if-nez v2, :cond_1

    return-object v18

    :cond_1
    iget-object v3, v2, Landroid/util/Pair;->first:Ljava/lang/Object;

    iget-object v1, v2, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v1, Ljava/lang/Long;

    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    move-result-wide v13

    iget-object v1, v9, LnY0;->l:LnY0;

    if-eqz v1, :cond_2

    iget-object v2, v1, LnY0;->b:Ljava/lang/Object;

    invoke-virtual {v2, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    iget-object v1, v1, LnY0;->f:LoY0;

    iget-object v1, v1, LoY0;->a:LrY0;

    iget-wide v5, v1, LrY0;->d:J

    :goto_0
    move-object v2, v3

    move-wide v3, v13

    move-wide/from16 v13, v16

    goto :goto_1

    :cond_2
    invoke-virtual {v0, v3}, Landroidx/media3/exoplayer/n;->q(Ljava/lang/Object;)J

    move-result-wide v1

    const-wide/16 v4, -0x1

    cmp-long v4, v1, v4

    if-nez v4, :cond_3

    iget-wide v1, v0, Landroidx/media3/exoplayer/n;->f:J

    const-wide/16 v4, 0x1

    add-long/2addr v4, v1

    iput-wide v4, v0, Landroidx/media3/exoplayer/n;->f:J

    :cond_3
    move-wide v5, v1

    goto :goto_0

    :cond_4
    move-object v2, v3

    move-wide v3, v13

    :goto_1
    iget-object v7, v0, Landroidx/media3/exoplayer/n;->b:Landroidx/media3/common/Timeline$Window;

    iget-object v8, v0, Landroidx/media3/exoplayer/n;->a:Landroidx/media3/common/Timeline$Period;

    move-object/from16 v1, p1

    invoke-static/range {v1 .. v8}, Landroidx/media3/exoplayer/n;->o(Landroidx/media3/common/Timeline;Ljava/lang/Object;JJLandroidx/media3/common/Timeline$Window;Landroidx/media3/common/Timeline$Period;)LrY0;

    move-result-object v2

    cmp-long v5, v13, v16

    if-eqz v5, :cond_8

    cmp-long v5, v11, v16

    if-eqz v5, :cond_8

    iget-object v5, v10, LrY0;->a:Ljava/lang/Object;

    move-object/from16 v6, v19

    invoke-virtual {v1, v5, v6}, Landroidx/media3/common/Timeline;->getPeriodByUid(Ljava/lang/Object;Landroidx/media3/common/Timeline$Period;)Landroidx/media3/common/Timeline$Period;

    move-result-object v5

    invoke-virtual {v5}, Landroidx/media3/common/Timeline$Period;->getAdGroupCount()I

    move-result v5

    invoke-virtual {v6}, Landroidx/media3/common/Timeline$Period;->getRemovedAdGroupCount()I

    move-result v7

    if-lez v5, :cond_5

    invoke-virtual {v6, v7}, Landroidx/media3/common/Timeline$Period;->isServerSideInsertedAdGroup(I)Z

    move-result v8

    if-eqz v8, :cond_5

    if-gt v5, v15, :cond_6

    invoke-virtual {v6, v7}, Landroidx/media3/common/Timeline$Period;->getAdGroupTimeUs(I)J

    move-result-wide v5

    const-wide/high16 v7, -0x8000000000000000L

    cmp-long v5, v5, v7

    if-eqz v5, :cond_5

    goto :goto_2

    :cond_5
    const/4 v15, 0x0

    :cond_6
    :goto_2
    invoke-virtual {v2}, LrY0;->b()Z

    move-result v5

    if-eqz v5, :cond_7

    if-eqz v15, :cond_7

    move-wide v5, v3

    move-wide v3, v11

    goto :goto_4

    :cond_7
    if-eqz v15, :cond_8

    move-wide v5, v11

    :goto_3
    move-wide v3, v13

    goto :goto_4

    :cond_8
    move-wide v5, v3

    goto :goto_3

    :goto_4
    invoke-virtual/range {v0 .. v6}, Landroidx/media3/exoplayer/n;->e(Landroidx/media3/common/Timeline;LrY0;JJ)LoY0;

    move-result-object v1

    return-object v1
.end method

.method public final d(Landroidx/media3/common/Timeline;LnY0;J)LoY0;
    .locals 16

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    iget-object v8, v2, LnY0;->f:LoY0;

    iget-wide v3, v2, LnY0;->o:J

    iget-wide v5, v8, LoY0;->e:J

    add-long/2addr v3, v5

    sub-long v3, v3, p3

    iget-boolean v5, v8, LoY0;->g:Z

    if-eqz v5, :cond_0

    invoke-virtual {v0, v1, v2, v3, v4}, Landroidx/media3/exoplayer/n;->c(Landroidx/media3/common/Timeline;LnY0;J)LoY0;

    move-result-object v1

    return-object v1

    :cond_0
    iget-object v9, v8, LoY0;->a:LrY0;

    iget-object v10, v9, LrY0;->a:Ljava/lang/Object;

    iget v5, v9, LrY0;->e:I

    move-object v6, v2

    iget-object v2, v0, Landroidx/media3/exoplayer/n;->a:Landroidx/media3/common/Timeline$Period;

    invoke-virtual {v1, v10, v2}, Landroidx/media3/common/Timeline;->getPeriodByUid(Ljava/lang/Object;Landroidx/media3/common/Timeline$Period;)Landroidx/media3/common/Timeline$Period;

    invoke-virtual {v9}, LrY0;->b()Z

    move-result v7

    const-wide/high16 v11, -0x8000000000000000L

    const/4 v13, -0x1

    if-eqz v7, :cond_6

    move-wide v14, v3

    iget v3, v9, LrY0;->b:I

    invoke-virtual {v2, v3}, Landroidx/media3/common/Timeline$Period;->getAdCountInAdGroup(I)I

    move-result v4

    if-ne v4, v13, :cond_1

    move-object v13, v0

    goto :goto_0

    :cond_1
    iget v5, v9, LrY0;->c:I

    invoke-virtual {v2, v3, v5}, Landroidx/media3/common/Timeline$Period;->getNextAdIndexToPlay(II)I

    move-result v5

    if-ge v5, v4, :cond_2

    iget-object v2, v9, LrY0;->a:Ljava/lang/Object;

    move v4, v5

    iget-wide v5, v8, LoY0;->c:J

    iget-wide v7, v9, LrY0;->d:J

    invoke-virtual/range {v0 .. v8}, Landroidx/media3/exoplayer/n;->f(Landroidx/media3/common/Timeline;Ljava/lang/Object;IIJJ)LoY0;

    move-result-object v1

    move-object v13, v0

    return-object v1

    :cond_2
    move-object v13, v0

    iget-wide v0, v8, LoY0;->c:J

    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v3, v0, v3

    if-nez v3, :cond_4

    iget v3, v2, Landroidx/media3/common/Timeline$Period;->windowIndex:I

    const-wide/16 v0, 0x0

    invoke-static {v0, v1, v14, v15}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v6

    iget-object v1, v13, Landroidx/media3/exoplayer/n;->b:Landroidx/media3/common/Timeline$Window;

    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    move-object/from16 v0, p1

    invoke-virtual/range {v0 .. v7}, Landroidx/media3/common/Timeline;->getPeriodPositionUs(Landroidx/media3/common/Timeline$Window;Landroidx/media3/common/Timeline$Period;IJJ)Landroid/util/Pair;

    move-result-object v1

    move-object v3, v2

    move-object v2, v0

    if-nez v1, :cond_3

    :goto_0
    const/4 v0, 0x0

    return-object v0

    :cond_3
    iget-object v0, v1, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Long;

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    goto :goto_1

    :cond_4
    move-object v3, v2

    move-object/from16 v2, p1

    :goto_1
    iget v4, v9, LrY0;->b:I

    invoke-virtual {v2, v10, v3}, Landroidx/media3/common/Timeline;->getPeriodByUid(Ljava/lang/Object;Landroidx/media3/common/Timeline$Period;)Landroidx/media3/common/Timeline$Period;

    invoke-virtual {v3, v4}, Landroidx/media3/common/Timeline$Period;->getAdGroupTimeUs(I)J

    move-result-wide v5

    cmp-long v7, v5, v11

    if-nez v7, :cond_5

    iget-wide v3, v3, Landroidx/media3/common/Timeline$Period;->durationUs:J

    goto :goto_2

    :cond_5
    invoke-virtual {v3, v4}, Landroidx/media3/common/Timeline$Period;->getContentResumeOffsetUs(I)J

    move-result-wide v3

    add-long/2addr v3, v5

    :goto_2
    iget-object v2, v9, LrY0;->a:Ljava/lang/Object;

    invoke-static {v3, v4, v0, v1}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v3

    iget-wide v5, v8, LoY0;->c:J

    iget-wide v7, v9, LrY0;->d:J

    move-object/from16 v1, p1

    move-object v0, v13

    invoke-virtual/range {v0 .. v8}, Landroidx/media3/exoplayer/n;->g(Landroidx/media3/common/Timeline;Ljava/lang/Object;JJJ)LoY0;

    move-result-object v1

    return-object v1

    :cond_6
    move-wide v14, v3

    move-object v3, v2

    if-eq v5, v13, :cond_7

    invoke-virtual {v3, v5}, Landroidx/media3/common/Timeline$Period;->isLivePostrollPlaceholder(I)Z

    move-result v2

    if-eqz v2, :cond_7

    invoke-virtual {v0, v1, v6, v14, v15}, Landroidx/media3/exoplayer/n;->c(Landroidx/media3/common/Timeline;LnY0;J)LoY0;

    move-result-object v1

    return-object v1

    :cond_7
    invoke-virtual {v3, v5}, Landroidx/media3/common/Timeline$Period;->getFirstAdIndexToPlay(I)I

    move-result v4

    invoke-virtual {v3, v5}, Landroidx/media3/common/Timeline$Period;->isServerSideInsertedAdGroup(I)Z

    move-result v2

    if-eqz v2, :cond_8

    invoke-virtual {v3, v5, v4}, Landroidx/media3/common/Timeline$Period;->getAdState(II)I

    move-result v2

    const/4 v6, 0x3

    if-ne v2, v6, :cond_8

    const/4 v2, 0x1

    goto :goto_3

    :cond_8
    const/4 v2, 0x0

    :goto_3
    invoke-virtual {v3, v5}, Landroidx/media3/common/Timeline$Period;->getAdCountInAdGroup(I)I

    move-result v6

    if-eq v4, v6, :cond_a

    if-eqz v2, :cond_9

    goto :goto_4

    :cond_9
    iget-object v2, v9, LrY0;->a:Ljava/lang/Object;

    iget v3, v9, LrY0;->e:I

    iget-wide v5, v8, LoY0;->e:J

    iget-wide v7, v9, LrY0;->d:J

    invoke-virtual/range {v0 .. v8}, Landroidx/media3/exoplayer/n;->f(Landroidx/media3/common/Timeline;Ljava/lang/Object;IIJJ)LoY0;

    move-result-object v1

    return-object v1

    :cond_a
    :goto_4
    invoke-virtual {v1, v10, v3}, Landroidx/media3/common/Timeline;->getPeriodByUid(Ljava/lang/Object;Landroidx/media3/common/Timeline$Period;)Landroidx/media3/common/Timeline$Period;

    invoke-virtual {v3, v5}, Landroidx/media3/common/Timeline$Period;->getAdGroupTimeUs(I)J

    move-result-wide v6

    cmp-long v0, v6, v11

    if-nez v0, :cond_b

    iget-wide v2, v3, Landroidx/media3/common/Timeline$Period;->durationUs:J

    :goto_5
    move-wide v3, v2

    goto :goto_6

    :cond_b
    invoke-virtual {v3, v5}, Landroidx/media3/common/Timeline$Period;->getContentResumeOffsetUs(I)J

    move-result-wide v2

    add-long/2addr v2, v6

    goto :goto_5

    :goto_6
    iget-object v2, v9, LrY0;->a:Ljava/lang/Object;

    iget-wide v5, v8, LoY0;->e:J

    iget-wide v7, v9, LrY0;->d:J

    move-object/from16 v0, p0

    invoke-virtual/range {v0 .. v8}, Landroidx/media3/exoplayer/n;->g(Landroidx/media3/common/Timeline;Ljava/lang/Object;JJJ)LoY0;

    move-result-object v1

    return-object v1
.end method

.method public final e(Landroidx/media3/common/Timeline;LrY0;JJ)LoY0;
    .locals 10

    iget-object v0, p2, LrY0;->a:Ljava/lang/Object;

    iget-object v1, p0, Landroidx/media3/exoplayer/n;->a:Landroidx/media3/common/Timeline$Period;

    invoke-virtual {p1, v0, v1}, Landroidx/media3/common/Timeline;->getPeriodByUid(Ljava/lang/Object;Landroidx/media3/common/Timeline$Period;)Landroidx/media3/common/Timeline$Period;

    invoke-virtual {p2}, LrY0;->b()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v3, p2, LrY0;->a:Ljava/lang/Object;

    iget v4, p2, LrY0;->b:I

    iget v5, p2, LrY0;->c:I

    iget-wide v8, p2, LrY0;->d:J

    move-object v1, p0

    move-object v2, p1

    move-wide v6, p3

    invoke-virtual/range {v1 .. v9}, Landroidx/media3/exoplayer/n;->f(Landroidx/media3/common/Timeline;Ljava/lang/Object;IIJJ)LoY0;

    move-result-object p1

    return-object p1

    :cond_0
    iget-object v2, p2, LrY0;->a:Ljava/lang/Object;

    iget-wide v7, p2, LrY0;->d:J

    move-object v0, p0

    move-object v1, p1

    move-wide v5, p3

    move-wide v3, p5

    invoke-virtual/range {v0 .. v8}, Landroidx/media3/exoplayer/n;->g(Landroidx/media3/common/Timeline;Ljava/lang/Object;JJJ)LoY0;

    move-result-object p1

    return-object p1
.end method

.method public final f(Landroidx/media3/common/Timeline;Ljava/lang/Object;IIJJ)LoY0;
    .locals 14

    new-instance v0, LrY0;

    const/4 v6, -0x1

    move-object/from16 v1, p2

    move/from16 v2, p3

    move/from16 v3, p4

    move-wide/from16 v4, p7

    invoke-direct/range {v0 .. v6}, LrY0;-><init>(Ljava/lang/Object;IIJI)V

    iget-object v1, p0, Landroidx/media3/exoplayer/n;->a:Landroidx/media3/common/Timeline$Period;

    move-object/from16 v4, p2

    invoke-virtual {p1, v4, v1}, Landroidx/media3/common/Timeline;->getPeriodByUid(Ljava/lang/Object;Landroidx/media3/common/Timeline$Period;)Landroidx/media3/common/Timeline$Period;

    move-result-object p1

    invoke-virtual {p1, v2, v3}, Landroidx/media3/common/Timeline$Period;->getAdDurationUs(II)J

    move-result-wide v8

    invoke-virtual {v1, v2}, Landroidx/media3/common/Timeline$Period;->getFirstAdIndexToPlay(I)I

    move-result p1

    const-wide/16 v4, 0x0

    if-ne v3, p1, :cond_0

    invoke-virtual {v1}, Landroidx/media3/common/Timeline$Period;->getAdResumePositionUs()J

    move-result-wide v6

    goto :goto_0

    :cond_0
    move-wide v6, v4

    :goto_0
    invoke-virtual {v1, v2}, Landroidx/media3/common/Timeline$Period;->isServerSideInsertedAdGroup(I)Z

    move-result v10

    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long p1, v8, v1

    if-eqz p1, :cond_1

    cmp-long p1, v6, v8

    if-ltz p1, :cond_1

    const-wide/16 v1, 0x1

    sub-long v1, v8, v1

    invoke-static {v4, v5, v1, v2}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v6

    :cond_1
    move-object v1, v0

    move-wide v2, v6

    new-instance v0, LoY0;

    const/4 v12, 0x0

    const/4 v13, 0x0

    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    const/4 v11, 0x0

    move-wide/from16 v4, p5

    invoke-direct/range {v0 .. v13}, LoY0;-><init>(LrY0;JJJJZZZZ)V

    return-object v0
.end method

.method public final g(Landroidx/media3/common/Timeline;Ljava/lang/Object;JJJ)LoY0;
    .locals 26

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move-wide/from16 v3, p3

    iget-object v5, v0, Landroidx/media3/exoplayer/n;->a:Landroidx/media3/common/Timeline$Period;

    invoke-virtual {v1, v2, v5}, Landroidx/media3/common/Timeline;->getPeriodByUid(Ljava/lang/Object;Landroidx/media3/common/Timeline$Period;)Landroidx/media3/common/Timeline$Period;

    invoke-virtual {v5, v3, v4}, Landroidx/media3/common/Timeline$Period;->getAdGroupIndexAfterPositionUs(J)I

    move-result v6

    const/4 v7, 0x0

    const/4 v8, 0x1

    const/4 v9, -0x1

    if-eq v6, v9, :cond_0

    invoke-virtual {v5, v6}, Landroidx/media3/common/Timeline$Period;->isLivePostrollPlaceholder(I)Z

    move-result v10

    if-eqz v10, :cond_0

    move v10, v8

    goto :goto_0

    :cond_0
    move v10, v7

    :goto_0
    if-ne v6, v9, :cond_1

    invoke-virtual {v5}, Landroidx/media3/common/Timeline$Period;->getAdGroupCount()I

    move-result v11

    if-lez v11, :cond_2

    invoke-virtual {v5}, Landroidx/media3/common/Timeline$Period;->getRemovedAdGroupCount()I

    move-result v11

    invoke-virtual {v5, v11}, Landroidx/media3/common/Timeline$Period;->isServerSideInsertedAdGroup(I)Z

    move-result v11

    if-eqz v11, :cond_2

    move v11, v8

    goto :goto_1

    :cond_1
    invoke-virtual {v5, v6}, Landroidx/media3/common/Timeline$Period;->isServerSideInsertedAdGroup(I)Z

    move-result v11

    if-eqz v11, :cond_2

    invoke-virtual {v5, v6}, Landroidx/media3/common/Timeline$Period;->getAdGroupTimeUs(I)J

    move-result-wide v11

    iget-wide v13, v5, Landroidx/media3/common/Timeline$Period;->durationUs:J

    cmp-long v11, v11, v13

    if-nez v11, :cond_2

    invoke-virtual {v5, v6}, Landroidx/media3/common/Timeline$Period;->hasPlayedAdGroup(I)Z

    move-result v11

    if-eqz v11, :cond_2

    move v11, v8

    move v6, v9

    goto :goto_1

    :cond_2
    move v11, v7

    :goto_1
    new-instance v13, LrY0;

    move-wide/from16 v14, p7

    invoke-direct {v13, v2, v14, v15, v6}, LrY0;-><init>(Ljava/lang/Object;JI)V

    invoke-virtual {v13}, LrY0;->b()Z

    move-result v2

    if-nez v2, :cond_3

    if-ne v6, v9, :cond_3

    move v2, v8

    goto :goto_2

    :cond_3
    move v2, v7

    :goto_2
    invoke-virtual {v0, v1, v13}, Landroidx/media3/exoplayer/n;->k(Landroidx/media3/common/Timeline;LrY0;)Z

    move-result v24

    invoke-virtual {v0, v1, v13, v2}, Landroidx/media3/exoplayer/n;->j(Landroidx/media3/common/Timeline;LrY0;Z)Z

    move-result v25

    if-eq v6, v9, :cond_4

    invoke-virtual {v5, v6}, Landroidx/media3/common/Timeline$Period;->isServerSideInsertedAdGroup(I)Z

    move-result v1

    if-eqz v1, :cond_4

    if-nez v10, :cond_4

    move/from16 v22, v8

    goto :goto_3

    :cond_4
    move/from16 v22, v7

    :goto_3
    const-wide v14, -0x7fffffffffffffffL    # -4.9E-324

    if-eq v6, v9, :cond_5

    if-nez v10, :cond_5

    invoke-virtual {v5, v6}, Landroidx/media3/common/Timeline$Period;->getAdGroupTimeUs(I)J

    move-result-wide v9

    :goto_4
    move-wide/from16 v18, v9

    goto :goto_5

    :cond_5
    if-eqz v11, :cond_6

    iget-wide v9, v5, Landroidx/media3/common/Timeline$Period;->durationUs:J

    goto :goto_4

    :cond_6
    move-wide/from16 v18, v14

    :goto_5
    cmp-long v1, v18, v14

    if-eqz v1, :cond_8

    const-wide/high16 v9, -0x8000000000000000L

    cmp-long v1, v18, v9

    if-nez v1, :cond_7

    goto :goto_6

    :cond_7
    move-wide/from16 v20, v18

    goto :goto_7

    :cond_8
    :goto_6
    iget-wide v5, v5, Landroidx/media3/common/Timeline$Period;->durationUs:J

    move-wide/from16 v20, v5

    :goto_7
    cmp-long v1, v20, v14

    if-eqz v1, :cond_b

    cmp-long v1, v3, v20

    if-ltz v1, :cond_b

    if-nez v25, :cond_9

    if-nez v11, :cond_a

    :cond_9
    move v7, v8

    :cond_a
    int-to-long v3, v7

    sub-long v3, v20, v3

    const-wide/16 v5, 0x0

    invoke-static {v5, v6, v3, v4}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v3

    :cond_b
    move-wide v14, v3

    new-instance v12, LoY0;

    move-wide/from16 v16, p5

    move/from16 v23, v2

    invoke-direct/range {v12 .. v25}, LoY0;-><init>(LrY0;JJJJZZZZ)V

    return-object v12
.end method

.method public final h(Landroidx/media3/common/Timeline;LoY0;)LoY0;
    .locals 19

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    iget-object v3, v2, LoY0;->a:LrY0;

    invoke-virtual {v3}, LrY0;->b()Z

    move-result v4

    iget v5, v3, LrY0;->e:I

    const/4 v6, 0x0

    const/4 v7, 0x1

    const/4 v8, -0x1

    if-nez v4, :cond_0

    if-ne v5, v8, :cond_0

    move v12, v7

    goto :goto_0

    :cond_0
    move v12, v6

    :goto_0
    iget v4, v3, LrY0;->b:I

    invoke-virtual {v0, v1, v3}, Landroidx/media3/exoplayer/n;->k(Landroidx/media3/common/Timeline;LrY0;)Z

    move-result v13

    invoke-virtual {v0, v1, v3, v12}, Landroidx/media3/exoplayer/n;->j(Landroidx/media3/common/Timeline;LrY0;Z)Z

    move-result v14

    iget-object v9, v2, LoY0;->a:LrY0;

    iget-object v9, v9, LrY0;->a:Ljava/lang/Object;

    iget-object v10, v0, Landroidx/media3/exoplayer/n;->a:Landroidx/media3/common/Timeline$Period;

    invoke-virtual {v1, v9, v10}, Landroidx/media3/common/Timeline;->getPeriodByUid(Ljava/lang/Object;Landroidx/media3/common/Timeline$Period;)Landroidx/media3/common/Timeline$Period;

    invoke-virtual {v3}, LrY0;->b()Z

    move-result v1

    const-wide v15, -0x7fffffffffffffffL    # -4.9E-324

    if-nez v1, :cond_2

    if-ne v5, v8, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {v10, v5}, Landroidx/media3/common/Timeline$Period;->getAdGroupTimeUs(I)J

    move-result-wide v17

    goto :goto_2

    :cond_2
    :goto_1
    move-wide/from16 v17, v15

    :goto_2
    invoke-virtual {v3}, LrY0;->b()Z

    move-result v1

    if-eqz v1, :cond_3

    iget v1, v3, LrY0;->c:I

    invoke-virtual {v10, v4, v1}, Landroidx/media3/common/Timeline$Period;->getAdDurationUs(II)J

    move-result-wide v15

    goto :goto_4

    :cond_3
    cmp-long v1, v17, v15

    if-eqz v1, :cond_5

    const-wide/high16 v15, -0x8000000000000000L

    cmp-long v1, v17, v15

    if-nez v1, :cond_4

    goto :goto_3

    :cond_4
    move-wide/from16 v15, v17

    goto :goto_4

    :cond_5
    :goto_3
    invoke-virtual {v10}, Landroidx/media3/common/Timeline$Period;->getDurationUs()J

    move-result-wide v15

    :goto_4
    invoke-virtual {v3}, LrY0;->b()Z

    move-result v1

    if-eqz v1, :cond_7

    invoke-virtual {v10, v4}, Landroidx/media3/common/Timeline$Period;->isServerSideInsertedAdGroup(I)Z

    move-result v6

    :cond_6
    move v11, v6

    goto :goto_5

    :cond_7
    if-eq v5, v8, :cond_6

    invoke-virtual {v10, v5}, Landroidx/media3/common/Timeline$Period;->isServerSideInsertedAdGroup(I)Z

    move-result v1

    if-eqz v1, :cond_6

    move v11, v7

    :goto_5
    new-instance v1, LoY0;

    move-object v5, v3

    iget-wide v3, v2, LoY0;->b:J

    iget-wide v6, v2, LoY0;->c:J

    move-object v2, v5

    move-wide v5, v6

    move-wide v9, v15

    move-wide/from16 v7, v17

    invoke-direct/range {v1 .. v14}, LoY0;-><init>(LrY0;JJJJZZZZ)V

    return-object v1
.end method

.method public final i(Landroidx/media3/common/Timeline;)V
    .locals 13

    iget-object v2, p0, Landroidx/media3/exoplayer/n;->o:Landroidx/media3/exoplayer/ExoPlayer$PreloadConfiguration;

    iget-wide v2, v2, Landroidx/media3/exoplayer/ExoPlayer$PreloadConfiguration;->targetPreloadDurationUs:J

    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v2, v2, v4

    const/4 v9, 0x0

    if-eqz v2, :cond_7

    iget-object v10, p0, Landroidx/media3/exoplayer/n;->k:LnY0;

    if-nez v10, :cond_0

    goto/16 :goto_3

    :cond_0
    new-instance v11, Ljava/util/ArrayList;

    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    iget-object v2, v10, LnY0;->f:LoY0;

    iget-object v2, v2, LoY0;->a:LrY0;

    iget-object v2, v2, LrY0;->a:Ljava/lang/Object;

    iget-object v12, p0, Landroidx/media3/exoplayer/n;->a:Landroidx/media3/common/Timeline$Period;

    invoke-virtual {p1, v2, v12}, Landroidx/media3/common/Timeline;->getPeriodByUid(Ljava/lang/Object;Landroidx/media3/common/Timeline$Period;)Landroidx/media3/common/Timeline$Period;

    move-result-object v2

    iget v2, v2, Landroidx/media3/common/Timeline$Period;->windowIndex:I

    iget v3, p0, Landroidx/media3/exoplayer/n;->g:I

    iget-boolean v4, p0, Landroidx/media3/exoplayer/n;->h:Z

    invoke-virtual {p1, v2, v3, v4}, Landroidx/media3/common/Timeline;->getNextWindowIndex(IIZ)I

    move-result v4

    const/4 v2, -0x1

    if-eq v4, v2, :cond_1

    iget-object v3, p0, Landroidx/media3/exoplayer/n;->a:Landroidx/media3/common/Timeline$Period;

    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    iget-object v2, p0, Landroidx/media3/exoplayer/n;->b:Landroidx/media3/common/Timeline$Window;

    const-wide/16 v7, 0x0

    move-object v1, p1

    invoke-virtual/range {v1 .. v8}, Landroidx/media3/common/Timeline;->getPeriodPositionUs(Landroidx/media3/common/Timeline$Window;Landroidx/media3/common/Timeline$Period;IJJ)Landroid/util/Pair;

    move-result-object v2

    goto :goto_0

    :cond_1
    const/4 v2, 0x0

    :goto_0
    if-eqz v2, :cond_5

    iget-object v3, v2, Landroid/util/Pair;->first:Ljava/lang/Object;

    invoke-virtual {p1, v3, v12}, Landroidx/media3/common/Timeline;->getPeriodByUid(Ljava/lang/Object;Landroidx/media3/common/Timeline$Period;)Landroidx/media3/common/Timeline$Period;

    move-result-object v3

    iget v3, v3, Landroidx/media3/common/Timeline$Period;->windowIndex:I

    iget-object v4, p0, Landroidx/media3/exoplayer/n;->b:Landroidx/media3/common/Timeline$Window;

    invoke-virtual {p1, v3, v4}, Landroidx/media3/common/Timeline;->getWindow(ILandroidx/media3/common/Timeline$Window;)Landroidx/media3/common/Timeline$Window;

    move-result-object v3

    invoke-virtual {v3}, Landroidx/media3/common/Timeline$Window;->isLive()Z

    move-result v3

    if-nez v3, :cond_5

    iget-object v3, v2, Landroid/util/Pair;->first:Ljava/lang/Object;

    invoke-virtual {p0, v3}, Landroidx/media3/exoplayer/n;->q(Ljava/lang/Object;)J

    move-result-wide v3

    const-wide/16 v5, -0x1

    cmp-long v5, v3, v5

    if-nez v5, :cond_2

    iget-wide v3, p0, Landroidx/media3/exoplayer/n;->f:J

    const-wide/16 v5, 0x1

    add-long/2addr v5, v3

    iput-wide v5, p0, Landroidx/media3/exoplayer/n;->f:J

    :cond_2
    move-wide v5, v3

    iget-object v3, v2, Landroid/util/Pair;->first:Ljava/lang/Object;

    iget-object v2, v2, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v2, Ljava/lang/Long;

    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    move-result-wide v7

    move-object v2, v3

    move-wide v3, v7

    iget-object v7, p0, Landroidx/media3/exoplayer/n;->b:Landroidx/media3/common/Timeline$Window;

    iget-object v8, p0, Landroidx/media3/exoplayer/n;->a:Landroidx/media3/common/Timeline$Period;

    move-object v1, p1

    invoke-static/range {v1 .. v8}, Landroidx/media3/exoplayer/n;->o(Landroidx/media3/common/Timeline;Ljava/lang/Object;JJLandroidx/media3/common/Timeline$Window;Landroidx/media3/common/Timeline$Period;)LrY0;

    move-result-object v2

    invoke-virtual {v2}, LrY0;->b()Z

    move-result v1

    if-eqz v1, :cond_3

    iget-object v1, v2, LrY0;->a:Ljava/lang/Object;

    move-wide v5, v3

    iget v3, v2, LrY0;->b:I

    iget v4, v2, LrY0;->c:I

    iget-wide v7, v2, LrY0;->d:J

    move-object v0, p0

    move-object v2, v1

    move-object v1, p1

    invoke-virtual/range {v0 .. v8}, Landroidx/media3/exoplayer/n;->f(Landroidx/media3/common/Timeline;Ljava/lang/Object;IIJJ)LoY0;

    move-result-object v1

    goto :goto_1

    :cond_3
    iget-object v0, v2, LrY0;->a:Ljava/lang/Object;

    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    iget-wide v7, v2, LrY0;->d:J

    move-object v1, p1

    move-object v2, v0

    move-object v0, p0

    invoke-virtual/range {v0 .. v8}, Landroidx/media3/exoplayer/n;->g(Landroidx/media3/common/Timeline;Ljava/lang/Object;JJJ)LoY0;

    move-result-object v1

    :goto_1
    invoke-virtual {p0, v1}, Landroidx/media3/exoplayer/n;->n(LoY0;)LnY0;

    move-result-object v2

    if-nez v2, :cond_4

    iget-wide v2, v10, LnY0;->o:J

    iget-object v4, v10, LnY0;->f:LoY0;

    iget-wide v4, v4, LoY0;->e:J

    add-long/2addr v2, v4

    iget-wide v4, v1, LoY0;->b:J

    sub-long/2addr v2, v4

    iget-object v4, p0, Landroidx/media3/exoplayer/n;->e:Landroidx/media3/exoplayer/b;

    iget-object v4, v4, Landroidx/media3/exoplayer/b;->b:Ljava/lang/Object;

    check-cast v4, Landroidx/media3/exoplayer/ExoPlayerImplInternal;

    invoke-static {v4, v1, v2, v3}, Landroidx/media3/exoplayer/ExoPlayerImplInternal;->a(Landroidx/media3/exoplayer/ExoPlayerImplInternal;LoY0;J)LnY0;

    move-result-object v2

    :cond_4
    invoke-virtual {v11, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_5
    :goto_2
    iget-object v1, p0, Landroidx/media3/exoplayer/n;->p:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v1

    if-ge v9, v1, :cond_6

    iget-object v1, p0, Landroidx/media3/exoplayer/n;->p:Ljava/util/ArrayList;

    invoke-virtual {v1, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LnY0;

    invoke-virtual {v1}, LnY0;->g()V

    add-int/lit8 v9, v9, 0x1

    goto :goto_2

    :cond_6
    iput-object v11, p0, Landroidx/media3/exoplayer/n;->p:Ljava/util/ArrayList;

    return-void

    :cond_7
    :goto_3
    iget-object v1, p0, Landroidx/media3/exoplayer/n;->p:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_9

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    :goto_4
    iget-object v2, p0, Landroidx/media3/exoplayer/n;->p:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v2

    if-ge v9, v2, :cond_8

    iget-object v2, p0, Landroidx/media3/exoplayer/n;->p:Ljava/util/ArrayList;

    invoke-virtual {v2, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LnY0;

    invoke-virtual {v2}, LnY0;->g()V

    add-int/lit8 v9, v9, 0x1

    goto :goto_4

    :cond_8
    iput-object v1, p0, Landroidx/media3/exoplayer/n;->p:Ljava/util/ArrayList;

    :cond_9
    return-void
.end method

.method public final j(Landroidx/media3/common/Timeline;LrY0;Z)Z
    .locals 6

    iget-object p2, p2, LrY0;->a:Ljava/lang/Object;

    invoke-virtual {p1, p2}, Landroidx/media3/common/Timeline;->getIndexOfPeriod(Ljava/lang/Object;)I

    move-result v1

    iget-object p2, p0, Landroidx/media3/exoplayer/n;->a:Landroidx/media3/common/Timeline$Period;

    invoke-virtual {p1, v1, p2}, Landroidx/media3/common/Timeline;->getPeriod(ILandroidx/media3/common/Timeline$Period;)Landroidx/media3/common/Timeline$Period;

    move-result-object p2

    iget p2, p2, Landroidx/media3/common/Timeline$Period;->windowIndex:I

    iget-object v0, p0, Landroidx/media3/exoplayer/n;->b:Landroidx/media3/common/Timeline$Window;

    invoke-virtual {p1, p2, v0}, Landroidx/media3/common/Timeline;->getWindow(ILandroidx/media3/common/Timeline$Window;)Landroidx/media3/common/Timeline$Window;

    move-result-object p2

    iget-boolean p2, p2, Landroidx/media3/common/Timeline$Window;->isDynamic:Z

    if-nez p2, :cond_0

    iget v4, p0, Landroidx/media3/exoplayer/n;->g:I

    iget-boolean v5, p0, Landroidx/media3/exoplayer/n;->h:Z

    iget-object v2, p0, Landroidx/media3/exoplayer/n;->a:Landroidx/media3/common/Timeline$Period;

    iget-object v3, p0, Landroidx/media3/exoplayer/n;->b:Landroidx/media3/common/Timeline$Window;

    move-object v0, p1

    invoke-virtual/range {v0 .. v5}, Landroidx/media3/common/Timeline;->isLastPeriod(ILandroidx/media3/common/Timeline$Period;Landroidx/media3/common/Timeline$Window;IZ)Z

    move-result p1

    if-eqz p1, :cond_0

    if-eqz p3, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public final k(Landroidx/media3/common/Timeline;LrY0;)Z
    .locals 4

    invoke-virtual {p2}, LrY0;->b()Z

    move-result v0

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-nez v0, :cond_0

    iget v0, p2, LrY0;->e:I

    const/4 v3, -0x1

    if-ne v0, v3, :cond_0

    move v0, v1

    goto :goto_0

    :cond_0
    move v0, v2

    :goto_0
    iget-object p2, p2, LrY0;->a:Ljava/lang/Object;

    if-nez v0, :cond_1

    goto :goto_1

    :cond_1
    iget-object v0, p0, Landroidx/media3/exoplayer/n;->a:Landroidx/media3/common/Timeline$Period;

    invoke-virtual {p1, p2, v0}, Landroidx/media3/common/Timeline;->getPeriodByUid(Ljava/lang/Object;Landroidx/media3/common/Timeline$Period;)Landroidx/media3/common/Timeline$Period;

    move-result-object v0

    iget v0, v0, Landroidx/media3/common/Timeline$Period;->windowIndex:I

    invoke-virtual {p1, p2}, Landroidx/media3/common/Timeline;->getIndexOfPeriod(Ljava/lang/Object;)I

    move-result p2

    iget-object v3, p0, Landroidx/media3/exoplayer/n;->b:Landroidx/media3/common/Timeline$Window;

    invoke-virtual {p1, v0, v3}, Landroidx/media3/common/Timeline;->getWindow(ILandroidx/media3/common/Timeline$Window;)Landroidx/media3/common/Timeline$Window;

    move-result-object p1

    iget p1, p1, Landroidx/media3/common/Timeline$Window;->lastPeriodIndex:I

    if-ne p1, p2, :cond_2

    return v1

    :cond_2
    :goto_1
    return v2
.end method

.method public final l()V
    .locals 4

    invoke-static {}, Lns0;->n()Lis0;

    move-result-object v0

    iget-object v1, p0, Landroidx/media3/exoplayer/n;->i:LnY0;

    :goto_0
    if-eqz v1, :cond_0

    iget-object v2, v1, LnY0;->f:LoY0;

    iget-object v2, v2, LoY0;->a:LrY0;

    invoke-virtual {v0, v2}, Les0;->a(Ljava/lang/Object;)V

    iget-object v1, v1, LnY0;->l:LnY0;

    goto :goto_0

    :cond_0
    iget-object v1, p0, Landroidx/media3/exoplayer/n;->j:LnY0;

    if-nez v1, :cond_1

    const/4 v1, 0x0

    goto :goto_1

    :cond_1
    iget-object v1, v1, LnY0;->f:LoY0;

    iget-object v1, v1, LoY0;->a:LrY0;

    :goto_1
    new-instance v2, LG7;

    const/16 v3, 0x17

    invoke-direct {v2, p0, v0, v1, v3}, LG7;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    iget-object v0, p0, Landroidx/media3/exoplayer/n;->d:Landroidx/media3/common/util/HandlerWrapper;

    invoke-interface {v0, v2}, Landroidx/media3/common/util/HandlerWrapper;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public final m(LnY0;)Z
    .locals 3

    invoke-static {p1}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, Landroidx/media3/exoplayer/n;->k:LnY0;

    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    return v1

    :cond_0
    iput-object p1, p0, Landroidx/media3/exoplayer/n;->k:LnY0;

    :goto_0
    iget-object p1, p1, LnY0;->l:LnY0;

    if-eqz p1, :cond_2

    invoke-static {p1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LnY0;

    iget-object v0, p0, Landroidx/media3/exoplayer/n;->j:LnY0;

    const/4 v2, 0x1

    if-ne p1, v0, :cond_1

    iget-object v0, p0, Landroidx/media3/exoplayer/n;->i:LnY0;

    iput-object v0, p0, Landroidx/media3/exoplayer/n;->j:LnY0;

    move v1, v2

    :cond_1
    invoke-virtual {p1}, LnY0;->g()V

    iget v0, p0, Landroidx/media3/exoplayer/n;->l:I

    sub-int/2addr v0, v2

    iput v0, p0, Landroidx/media3/exoplayer/n;->l:I

    goto :goto_0

    :cond_2
    iget-object p1, p0, Landroidx/media3/exoplayer/n;->k:LnY0;

    invoke-static {p1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LnY0;

    iget-object v0, p1, LnY0;->l:LnY0;

    if-nez v0, :cond_3

    goto :goto_1

    :cond_3
    invoke-virtual {p1}, LnY0;->b()V

    const/4 v0, 0x0

    iput-object v0, p1, LnY0;->l:LnY0;

    invoke-virtual {p1}, LnY0;->c()V

    :goto_1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/n;->l()V

    return v1
.end method

.method public final n(LoY0;)LnY0;
    .locals 8

    const/4 v0, 0x0

    :goto_0
    iget-object v1, p0, Landroidx/media3/exoplayer/n;->p:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v1

    if-ge v0, v1, :cond_2

    iget-object v1, p0, Landroidx/media3/exoplayer/n;->p:Ljava/util/ArrayList;

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LnY0;

    iget-object v1, v1, LnY0;->f:LoY0;

    iget-wide v2, v1, LoY0;->e:J

    iget-wide v4, p1, LoY0;->e:J

    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v6, v2, v6

    if-eqz v6, :cond_0

    cmp-long v2, v2, v4

    if-nez v2, :cond_1

    :cond_0
    iget-wide v2, v1, LoY0;->b:J

    iget-wide v4, p1, LoY0;->b:J

    cmp-long v2, v2, v4

    if-nez v2, :cond_1

    iget-object v1, v1, LoY0;->a:LrY0;

    iget-object v2, p1, LoY0;->a:LrY0;

    invoke-virtual {v1, v2}, LrY0;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    iget-object p1, p0, Landroidx/media3/exoplayer/n;->p:Ljava/util/ArrayList;

    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LnY0;

    return-object p1

    :cond_1
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_2
    const/4 p1, 0x0

    return-object p1
.end method

.method public final p(Landroidx/media3/common/Timeline;Ljava/lang/Object;J)LrY0;
    .locals 14

    move-object/from16 v0, p2

    iget-object v1, p0, Landroidx/media3/exoplayer/n;->a:Landroidx/media3/common/Timeline$Period;

    invoke-virtual {p1, v0, v1}, Landroidx/media3/common/Timeline;->getPeriodByUid(Ljava/lang/Object;Landroidx/media3/common/Timeline$Period;)Landroidx/media3/common/Timeline$Period;

    move-result-object v2

    iget v2, v2, Landroidx/media3/common/Timeline$Period;->windowIndex:I

    iget-object v3, p0, Landroidx/media3/exoplayer/n;->m:Ljava/lang/Object;

    const/4 v4, -0x1

    if-eqz v3, :cond_1

    invoke-virtual {p1, v3}, Landroidx/media3/common/Timeline;->getIndexOfPeriod(Ljava/lang/Object;)I

    move-result v3

    if-eq v3, v4, :cond_1

    invoke-virtual {p1, v3, v1}, Landroidx/media3/common/Timeline;->getPeriod(ILandroidx/media3/common/Timeline$Period;)Landroidx/media3/common/Timeline$Period;

    move-result-object v3

    iget v3, v3, Landroidx/media3/common/Timeline$Period;->windowIndex:I

    if-ne v3, v2, :cond_1

    iget-wide v2, p0, Landroidx/media3/exoplayer/n;->n:J

    :cond_0
    :goto_0
    move-wide v10, v2

    goto :goto_3

    :cond_1
    iget-object v3, p0, Landroidx/media3/exoplayer/n;->i:LnY0;

    :goto_1
    if-eqz v3, :cond_3

    iget-object v5, v3, LnY0;->b:Ljava/lang/Object;

    invoke-virtual {v5, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_2

    iget-object v2, v3, LnY0;->f:LoY0;

    iget-object v2, v2, LoY0;->a:LrY0;

    iget-wide v2, v2, LrY0;->d:J

    goto :goto_0

    :cond_2
    iget-object v3, v3, LnY0;->l:LnY0;

    goto :goto_1

    :cond_3
    iget-object v3, p0, Landroidx/media3/exoplayer/n;->i:LnY0;

    :goto_2
    if-eqz v3, :cond_5

    iget-object v5, v3, LnY0;->b:Ljava/lang/Object;

    invoke-virtual {p1, v5}, Landroidx/media3/common/Timeline;->getIndexOfPeriod(Ljava/lang/Object;)I

    move-result v5

    if-eq v5, v4, :cond_4

    invoke-virtual {p1, v5, v1}, Landroidx/media3/common/Timeline;->getPeriod(ILandroidx/media3/common/Timeline$Period;)Landroidx/media3/common/Timeline$Period;

    move-result-object v5

    iget v5, v5, Landroidx/media3/common/Timeline$Period;->windowIndex:I

    if-ne v5, v2, :cond_4

    iget-object v2, v3, LnY0;->f:LoY0;

    iget-object v2, v2, LoY0;->a:LrY0;

    iget-wide v2, v2, LrY0;->d:J

    goto :goto_0

    :cond_4
    iget-object v3, v3, LnY0;->l:LnY0;

    goto :goto_2

    :cond_5
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/n;->q(Ljava/lang/Object;)J

    move-result-wide v2

    const-wide/16 v5, -0x1

    cmp-long v5, v2, v5

    if-eqz v5, :cond_6

    goto :goto_0

    :cond_6
    iget-wide v2, p0, Landroidx/media3/exoplayer/n;->f:J

    const-wide/16 v5, 0x1

    add-long/2addr v5, v2

    iput-wide v5, p0, Landroidx/media3/exoplayer/n;->f:J

    iget-object v5, p0, Landroidx/media3/exoplayer/n;->i:LnY0;

    if-nez v5, :cond_0

    iput-object v0, p0, Landroidx/media3/exoplayer/n;->m:Ljava/lang/Object;

    iput-wide v2, p0, Landroidx/media3/exoplayer/n;->n:J

    goto :goto_0

    :goto_3
    invoke-virtual {p1, v0, v1}, Landroidx/media3/common/Timeline;->getPeriodByUid(Ljava/lang/Object;Landroidx/media3/common/Timeline$Period;)Landroidx/media3/common/Timeline$Period;

    iget v2, v1, Landroidx/media3/common/Timeline$Period;->windowIndex:I

    iget-object v3, p0, Landroidx/media3/exoplayer/n;->b:Landroidx/media3/common/Timeline$Window;

    invoke-virtual {p1, v2, v3}, Landroidx/media3/common/Timeline;->getWindow(ILandroidx/media3/common/Timeline$Window;)Landroidx/media3/common/Timeline$Window;

    invoke-virtual/range {p1 .. p2}, Landroidx/media3/common/Timeline;->getIndexOfPeriod(Ljava/lang/Object;)I

    move-result v2

    const/4 v5, 0x0

    move v6, v5

    :goto_4
    iget v7, v3, Landroidx/media3/common/Timeline$Window;->firstPeriodIndex:I

    if-lt v2, v7, :cond_9

    const/4 v7, 0x1

    invoke-virtual {p1, v2, v1, v7}, Landroidx/media3/common/Timeline;->getPeriod(ILandroidx/media3/common/Timeline$Period;Z)Landroidx/media3/common/Timeline$Period;

    invoke-virtual {v1}, Landroidx/media3/common/Timeline$Period;->getAdGroupCount()I

    move-result v8

    if-lez v8, :cond_7

    goto :goto_5

    :cond_7
    move v7, v5

    :goto_5
    or-int/2addr v6, v7

    iget-wide v8, v1, Landroidx/media3/common/Timeline$Period;->durationUs:J

    invoke-virtual {v1, v8, v9}, Landroidx/media3/common/Timeline$Period;->getAdGroupIndexForPositionUs(J)I

    move-result v8

    if-eq v8, v4, :cond_8

    iget-object v0, v1, Landroidx/media3/common/Timeline$Period;->uid:Ljava/lang/Object;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    :cond_8
    if-eqz v6, :cond_a

    if-eqz v7, :cond_9

    iget-wide v7, v1, Landroidx/media3/common/Timeline$Period;->durationUs:J

    const-wide/16 v12, 0x0

    cmp-long v7, v7, v12

    if-eqz v7, :cond_a

    :cond_9
    move-object v7, v0

    goto :goto_6

    :cond_a
    add-int/lit8 v2, v2, -0x1

    goto :goto_4

    :goto_6
    iget-object v12, p0, Landroidx/media3/exoplayer/n;->b:Landroidx/media3/common/Timeline$Window;

    iget-object v13, p0, Landroidx/media3/exoplayer/n;->a:Landroidx/media3/common/Timeline$Period;

    move-object v6, p1

    move-wide/from16 v8, p3

    invoke-static/range {v6 .. v13}, Landroidx/media3/exoplayer/n;->o(Landroidx/media3/common/Timeline;Ljava/lang/Object;JJLandroidx/media3/common/Timeline$Window;Landroidx/media3/common/Timeline$Period;)LrY0;

    move-result-object p1

    return-object p1
.end method

.method public final q(Ljava/lang/Object;)J
    .locals 3

    const/4 v0, 0x0

    :goto_0
    iget-object v1, p0, Landroidx/media3/exoplayer/n;->p:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v1

    if-ge v0, v1, :cond_1

    iget-object v1, p0, Landroidx/media3/exoplayer/n;->p:Ljava/util/ArrayList;

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LnY0;

    iget-object v2, v1, LnY0;->b:Ljava/lang/Object;

    invoke-virtual {v2, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    iget-object p1, v1, LnY0;->f:LoY0;

    iget-object p1, p1, LoY0;->a:LrY0;

    iget-wide v0, p1, LrY0;->d:J

    return-wide v0

    :cond_0
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_1
    const-wide/16 v0, -0x1

    return-wide v0
.end method

.method public final r(Landroidx/media3/common/Timeline;)Z
    .locals 8

    iget-object v0, p0, Landroidx/media3/exoplayer/n;->i:LnY0;

    const/4 v1, 0x1

    if-nez v0, :cond_0

    return v1

    :cond_0
    iget-object v2, v0, LnY0;->b:Ljava/lang/Object;

    invoke-virtual {p1, v2}, Landroidx/media3/common/Timeline;->getIndexOfPeriod(Ljava/lang/Object;)I

    move-result v2

    move v3, v2

    :goto_0
    iget v6, p0, Landroidx/media3/exoplayer/n;->g:I

    iget-boolean v7, p0, Landroidx/media3/exoplayer/n;->h:Z

    iget-object v4, p0, Landroidx/media3/exoplayer/n;->a:Landroidx/media3/common/Timeline$Period;

    iget-object v5, p0, Landroidx/media3/exoplayer/n;->b:Landroidx/media3/common/Timeline$Window;

    move-object v2, p1

    invoke-virtual/range {v2 .. v7}, Landroidx/media3/common/Timeline;->getNextPeriodIndex(ILandroidx/media3/common/Timeline$Period;Landroidx/media3/common/Timeline$Window;IZ)I

    move-result v3

    :goto_1
    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LnY0;

    iget-object p1, p1, LnY0;->l:LnY0;

    if-eqz p1, :cond_1

    iget-object p1, v0, LnY0;->f:LoY0;

    iget-boolean p1, p1, LoY0;->g:Z

    if-nez p1, :cond_1

    iget-object v0, v0, LnY0;->l:LnY0;

    goto :goto_1

    :cond_1
    iget-object p1, v0, LnY0;->l:LnY0;

    const/4 v4, -0x1

    if-eq v3, v4, :cond_4

    if-nez p1, :cond_2

    goto :goto_2

    :cond_2
    iget-object v4, p1, LnY0;->b:Ljava/lang/Object;

    invoke-virtual {v2, v4}, Landroidx/media3/common/Timeline;->getIndexOfPeriod(Ljava/lang/Object;)I

    move-result v4

    if-eq v4, v3, :cond_3

    goto :goto_2

    :cond_3
    move-object v0, p1

    move-object p1, v2

    goto :goto_0

    :cond_4
    :goto_2
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/n;->m(LnY0;)Z

    move-result p1

    iget-object v3, v0, LnY0;->f:LoY0;

    invoke-virtual {p0, v2, v3}, Landroidx/media3/exoplayer/n;->h(Landroidx/media3/common/Timeline;LoY0;)LoY0;

    move-result-object v2

    iput-object v2, v0, LnY0;->f:LoY0;

    xor-int/2addr p1, v1

    return p1
.end method

.method public final s(Landroidx/media3/common/Timeline;JJ)Z
    .locals 13

    iget-object v0, p0, Landroidx/media3/exoplayer/n;->i:LnY0;

    const/4 v1, 0x0

    :goto_0
    const/4 v2, 0x1

    if-eqz v0, :cond_9

    iget-object v3, v0, LnY0;->f:LoY0;

    if-nez v1, :cond_0

    invoke-virtual {p0, p1, v3}, Landroidx/media3/exoplayer/n;->h(Landroidx/media3/common/Timeline;LoY0;)LoY0;

    move-result-object v1

    move-wide v4, p2

    goto :goto_2

    :cond_0
    move-wide v4, p2

    invoke-virtual {p0, p1, v1, v4, v5}, Landroidx/media3/exoplayer/n;->d(Landroidx/media3/common/Timeline;LnY0;J)LoY0;

    move-result-object v6

    if-nez v6, :cond_1

    invoke-virtual {p0, v1}, Landroidx/media3/exoplayer/n;->m(LnY0;)Z

    move-result p1

    :goto_1
    xor-int/2addr p1, v2

    return p1

    :cond_1
    iget-wide v7, v3, LoY0;->b:J

    iget-wide v9, v6, LoY0;->b:J

    cmp-long v7, v7, v9

    if-nez v7, :cond_8

    iget-object v7, v3, LoY0;->a:LrY0;

    iget-object v8, v6, LoY0;->a:LrY0;

    invoke-virtual {v7, v8}, LrY0;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_8

    move-object v1, v6

    :goto_2
    iget-wide v6, v1, LoY0;->e:J

    iget-wide v8, v3, LoY0;->c:J

    invoke-virtual {v1, v8, v9}, LoY0;->a(J)LoY0;

    move-result-object v1

    iput-object v1, v0, LnY0;->f:LoY0;

    iget-wide v8, v3, LoY0;->e:J

    const-wide v10, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v1, v8, v10

    if-eqz v1, :cond_7

    cmp-long v1, v8, v6

    if-nez v1, :cond_2

    goto :goto_5

    :cond_2
    invoke-virtual {v0}, LnY0;->i()V

    cmp-long p1, v6, v10

    if-nez p1, :cond_3

    const-wide v3, 0x7fffffffffffffffL

    goto :goto_3

    :cond_3
    iget-wide v3, v0, LnY0;->o:J

    add-long/2addr v3, v6

    :goto_3
    iget-object p1, p0, Landroidx/media3/exoplayer/n;->j:LnY0;

    const/4 v1, 0x0

    if-ne v0, p1, :cond_5

    iget-object p1, v0, LnY0;->f:LoY0;

    iget-boolean p1, p1, LoY0;->f:Z

    if-nez p1, :cond_5

    const-wide/high16 v5, -0x8000000000000000L

    cmp-long p1, p4, v5

    if-eqz p1, :cond_4

    cmp-long p1, p4, v3

    if-ltz p1, :cond_5

    :cond_4
    move p1, v2

    goto :goto_4

    :cond_5
    move p1, v1

    :goto_4
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/n;->m(LnY0;)Z

    move-result v0

    if-nez v0, :cond_6

    if-nez p1, :cond_6

    goto :goto_6

    :cond_6
    return v1

    :cond_7
    :goto_5
    iget-object v1, v0, LnY0;->l:LnY0;

    move-object v12, v1

    move-object v1, v0

    move-object v0, v12

    goto :goto_0

    :cond_8
    invoke-virtual {p0, v1}, Landroidx/media3/exoplayer/n;->m(LnY0;)Z

    move-result p1

    goto :goto_1

    :cond_9
    :goto_6
    return v2
.end method
