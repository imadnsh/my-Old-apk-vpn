.class public final Lsk0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LmY0;
.implements LGk0;


# instance fields
.field public final a:Lqk0;

.field public final b:LxO;

.field public final c:LtO;

.field public final d:Lud2;

.field public final e:LvX;

.field public final f:LrX;

.field public final g:LXO;

.field public final h:LwY0;

.field public final i:LQM;

.field public final j:Ljava/util/IdentityHashMap;

.field public final k:LGU1;

.field public final l:LyV0;

.field public final m:Z

.field public final n:I

.field public final o:Lup1;

.field public final p:LK71;

.field public q:LlY0;

.field public r:I

.field public s:LVc2;

.field public t:[LLk0;

.field public u:[LLk0;

.field public v:I

.field public w:LrC;


# direct methods
.method public constructor <init>(Lqk0;LxO;LtO;Lud2;LvX;LrX;LXO;LwY0;LQM;LyV0;ZILup1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lsk0;->a:Lqk0;

    iput-object p2, p0, Lsk0;->b:LxO;

    iput-object p3, p0, Lsk0;->c:LtO;

    iput-object p4, p0, Lsk0;->d:Lud2;

    iput-object p5, p0, Lsk0;->e:LvX;

    iput-object p6, p0, Lsk0;->f:LrX;

    iput-object p7, p0, Lsk0;->g:LXO;

    iput-object p8, p0, Lsk0;->h:LwY0;

    iput-object p9, p0, Lsk0;->i:LQM;

    iput-object p10, p0, Lsk0;->l:LyV0;

    iput-boolean p11, p0, Lsk0;->m:Z

    iput p12, p0, Lsk0;->n:I

    iput-object p13, p0, Lsk0;->o:Lup1;

    new-instance p1, LK71;

    const/16 p2, 0x10

    invoke-direct {p1, p0, p2}, LK71;-><init>(Ljava/lang/Object;I)V

    iput-object p1, p0, Lsk0;->p:LK71;

    invoke-virtual {p10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance p1, LrC;

    sget-object p2, Lns0;->b:Ljs0;

    sget-object p2, LgG1;->e:LgG1;

    invoke-direct {p1, p2, p2}, LrC;-><init>(Ljava/util/List;Ljava/util/List;)V

    iput-object p1, p0, Lsk0;->w:LrC;

    new-instance p1, Ljava/util/IdentityHashMap;

    invoke-direct {p1}, Ljava/util/IdentityHashMap;-><init>()V

    iput-object p1, p0, Lsk0;->j:Ljava/util/IdentityHashMap;

    new-instance p1, LGU1;

    const/4 p2, 0x3

    invoke-direct {p1, p2}, LGU1;-><init>(I)V

    iput-object p1, p0, Lsk0;->k:LGU1;

    const/4 p1, 0x0

    new-array p2, p1, [LLk0;

    iput-object p2, p0, Lsk0;->t:[LLk0;

    new-array p1, p1, [LLk0;

    iput-object p1, p0, Lsk0;->u:[LLk0;

    return-void
.end method

.method public static i(Landroidx/media3/common/Format;Landroidx/media3/common/Format;Z)Landroidx/media3/common/Format;
    .locals 12

    sget-object v0, Lns0;->b:Ljs0;

    sget-object v0, LgG1;->e:LgG1;

    const/4 v1, -0x1

    if-eqz p1, :cond_0

    iget-object v0, p1, Landroidx/media3/common/Format;->codecs:Ljava/lang/String;

    iget-object v2, p1, Landroidx/media3/common/Format;->metadata:Landroidx/media3/common/Metadata;

    iget v3, p1, Landroidx/media3/common/Format;->channelCount:I

    iget v4, p1, Landroidx/media3/common/Format;->selectionFlags:I

    iget v5, p1, Landroidx/media3/common/Format;->roleFlags:I

    iget-object v6, p1, Landroidx/media3/common/Format;->language:Ljava/lang/String;

    iget-object v7, p1, Landroidx/media3/common/Format;->label:Ljava/lang/String;

    iget-object p1, p1, Landroidx/media3/common/Format;->labels:Ljava/util/List;

    goto :goto_0

    :cond_0
    iget-object p1, p0, Landroidx/media3/common/Format;->codecs:Ljava/lang/String;

    const/4 v2, 0x1

    invoke-static {p1, v2}, Landroidx/media3/common/util/Util;->getCodecsOfType(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object p1

    iget-object v2, p0, Landroidx/media3/common/Format;->metadata:Landroidx/media3/common/Metadata;

    if-eqz p2, :cond_1

    iget v3, p0, Landroidx/media3/common/Format;->channelCount:I

    iget v4, p0, Landroidx/media3/common/Format;->selectionFlags:I

    iget v5, p0, Landroidx/media3/common/Format;->roleFlags:I

    iget-object v6, p0, Landroidx/media3/common/Format;->language:Ljava/lang/String;

    iget-object v7, p0, Landroidx/media3/common/Format;->label:Ljava/lang/String;

    iget-object v0, p0, Landroidx/media3/common/Format;->labels:Ljava/util/List;

    move-object v11, v0

    move-object v0, p1

    move-object p1, v11

    goto :goto_0

    :cond_1
    const/4 v4, 0x0

    const/4 v6, 0x0

    move-object v3, v0

    move-object v0, p1

    move-object p1, v3

    move v3, v1

    move v5, v4

    move-object v7, v6

    :goto_0
    invoke-static {v0}, Landroidx/media3/common/MimeTypes;->getMediaMimeType(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    if-eqz p2, :cond_2

    iget v9, p0, Landroidx/media3/common/Format;->averageBitrate:I

    goto :goto_1

    :cond_2
    move v9, v1

    :goto_1
    if-eqz p2, :cond_3

    iget v1, p0, Landroidx/media3/common/Format;->peakBitrate:I

    :cond_3
    new-instance p2, Landroidx/media3/common/Format$Builder;

    invoke-direct {p2}, Landroidx/media3/common/Format$Builder;-><init>()V

    iget-object v10, p0, Landroidx/media3/common/Format;->id:Ljava/lang/String;

    invoke-virtual {p2, v10}, Landroidx/media3/common/Format$Builder;->setId(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object p2

    invoke-virtual {p2, v7}, Landroidx/media3/common/Format$Builder;->setLabel(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object p2

    invoke-virtual {p2, p1}, Landroidx/media3/common/Format$Builder;->setLabels(Ljava/util/List;)Landroidx/media3/common/Format$Builder;

    move-result-object p1

    iget-object p0, p0, Landroidx/media3/common/Format;->containerMimeType:Ljava/lang/String;

    invoke-virtual {p1, p0}, Landroidx/media3/common/Format$Builder;->setContainerMimeType(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object p0

    invoke-virtual {p0, v8}, Landroidx/media3/common/Format$Builder;->setSampleMimeType(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object p0

    invoke-virtual {p0, v0}, Landroidx/media3/common/Format$Builder;->setCodecs(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object p0

    invoke-virtual {p0, v2}, Landroidx/media3/common/Format$Builder;->setMetadata(Landroidx/media3/common/Metadata;)Landroidx/media3/common/Format$Builder;

    move-result-object p0

    invoke-virtual {p0, v9}, Landroidx/media3/common/Format$Builder;->setAverageBitrate(I)Landroidx/media3/common/Format$Builder;

    move-result-object p0

    invoke-virtual {p0, v1}, Landroidx/media3/common/Format$Builder;->setPeakBitrate(I)Landroidx/media3/common/Format$Builder;

    move-result-object p0

    invoke-virtual {p0, v3}, Landroidx/media3/common/Format$Builder;->setChannelCount(I)Landroidx/media3/common/Format$Builder;

    move-result-object p0

    invoke-virtual {p0, v4}, Landroidx/media3/common/Format$Builder;->setSelectionFlags(I)Landroidx/media3/common/Format$Builder;

    move-result-object p0

    invoke-virtual {p0, v5}, Landroidx/media3/common/Format$Builder;->setRoleFlags(I)Landroidx/media3/common/Format$Builder;

    move-result-object p0

    invoke-virtual {p0, v6}, Landroidx/media3/common/Format$Builder;->setLanguage(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object p0

    invoke-virtual {p0}, Landroidx/media3/common/Format$Builder;->build()Landroidx/media3/common/Format;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final a()V
    .locals 8

    iget-object v0, p0, Lsk0;->t:[LLk0;

    array-length v1, v0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_4

    aget-object v3, v0, v2

    iget-object v4, v3, LLk0;->j:LHS;

    iget-object v5, v3, LLk0;->n:Ljava/util/ArrayList;

    invoke-virtual {v5}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v6

    if-eqz v6, :cond_0

    goto :goto_1

    :cond_0
    invoke-static {v5}, LsC2;->C(Ljava/lang/Iterable;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lrk0;

    iget-object v6, v3, LLk0;->d:Lpk0;

    invoke-virtual {v6, v5}, Lpk0;->b(Lrk0;)I

    move-result v6

    const/4 v7, 0x1

    if-ne v6, v7, :cond_1

    iput-boolean v7, v5, Lrk0;->K:Z

    goto :goto_1

    :cond_1
    if-nez v6, :cond_2

    iget-object v4, v3, LLk0;->r:Landroid/os/Handler;

    new-instance v6, LYN;

    const/16 v7, 0xb

    invoke-direct {v6, v7, v3, v5}, LYN;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v4, v6}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    goto :goto_1

    :cond_2
    const/4 v5, 0x2

    if-ne v6, v5, :cond_3

    iget-boolean v3, v3, LLk0;->T:Z

    if-nez v3, :cond_3

    invoke-virtual {v4}, LHS;->I()Z

    move-result v3

    if-eqz v3, :cond_3

    invoke-virtual {v4}, LHS;->s()V

    :cond_3
    :goto_1
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_4
    iget-object v0, p0, Lsk0;->q:LlY0;

    invoke-interface {v0, p0}, LsQ1;->onContinueLoadingRequested(LtQ1;)V

    return-void
.end method

.method public final b([Ld40;[Z[LoL1;[ZJ)J
    .locals 39

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p3

    move-wide/from16 v4, p5

    array-length v3, v1

    new-array v12, v3, [I

    array-length v3, v1

    new-array v13, v3, [I

    const/4 v3, 0x0

    :goto_0
    array-length v6, v1

    iget-object v15, v0, Lsk0;->j:Ljava/util/IdentityHashMap;

    const/4 v7, -0x1

    if-ge v3, v6, :cond_3

    aget-object v6, v2, v3

    if-nez v6, :cond_0

    move v6, v7

    goto :goto_1

    :cond_0
    invoke-virtual {v15, v6}, Ljava/util/IdentityHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Integer;

    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    move-result v6

    :goto_1
    aput v6, v12, v3

    aput v7, v13, v3

    aget-object v6, v1, v3

    if-eqz v6, :cond_2

    invoke-interface {v6}, Ld40;->l()Landroidx/media3/common/TrackGroup;

    move-result-object v6

    const/4 v8, 0x0

    :goto_2
    iget-object v9, v0, Lsk0;->t:[LLk0;

    array-length v10, v9

    if-ge v8, v10, :cond_2

    aget-object v9, v9, v8

    invoke-virtual {v9}, LLk0;->u()V

    iget-object v9, v9, LLk0;->I:LVc2;

    invoke-virtual {v9, v6}, LVc2;->b(Landroidx/media3/common/TrackGroup;)I

    move-result v9

    if-eq v9, v7, :cond_1

    aput v8, v13, v3

    goto :goto_3

    :cond_1
    add-int/lit8 v8, v8, 0x1

    goto :goto_2

    :cond_2
    :goto_3
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_3
    invoke-virtual {v15}, Ljava/util/IdentityHashMap;->clear()V

    array-length v3, v1

    new-array v6, v3, [LoL1;

    array-length v8, v1

    new-array v9, v8, [LoL1;

    array-length v10, v1

    new-array v11, v10, [Ld40;

    const/16 v16, 0x0

    iget-object v14, v0, Lsk0;->t:[LLk0;

    array-length v14, v14

    new-array v14, v14, [LLk0;

    move/from16 v17, v8

    move/from16 v8, v16

    move/from16 v18, v8

    move/from16 v19, v18

    :goto_4
    iget-object v7, v0, Lsk0;->t:[LLk0;

    array-length v7, v7

    if-ge v8, v7, :cond_2a

    move/from16 v21, v3

    move/from16 v7, v16

    :goto_5
    array-length v3, v1

    move-object/from16 v22, v6

    if-ge v7, v3, :cond_6

    aget v3, v12, v7

    if-ne v3, v8, :cond_4

    aget-object v3, v2, v7

    goto :goto_6

    :cond_4
    const/4 v3, 0x0

    :goto_6
    aput-object v3, v9, v7

    aget v3, v13, v7

    if-ne v3, v8, :cond_5

    aget-object v6, v1, v7

    goto :goto_7

    :cond_5
    const/4 v6, 0x0

    :goto_7
    aput-object v6, v11, v7

    add-int/lit8 v7, v7, 0x1

    move-object/from16 v6, v22

    goto :goto_5

    :cond_6
    iget-object v3, v0, Lsk0;->t:[LLk0;

    aget-object v3, v3, v8

    iget-object v7, v3, LLk0;->j:LHS;

    move/from16 v23, v8

    iget-object v8, v3, LLk0;->d:Lpk0;

    const/16 v24, 0x0

    iget-object v6, v8, Lpk0;->e:[Landroid/net/Uri;

    move-object/from16 v25, v6

    iget-object v6, v8, Lpk0;->g:LxO;

    move-object/from16 v26, v7

    iget-object v7, v3, LLk0;->n:Ljava/util/ArrayList;

    invoke-virtual {v3}, LLk0;->u()V

    move-object/from16 v27, v7

    iget v7, v3, LLk0;->E:I

    move/from16 v28, v7

    move-object/from16 v29, v9

    move/from16 v7, v16

    :goto_8
    if-ge v7, v10, :cond_a

    aget-object v30, v29, v7

    const/16 v31, 0x1

    move-object/from16 v9, v30

    check-cast v9, LHk0;

    if-eqz v9, :cond_8

    aget-object v30, v11, v7

    if-eqz v30, :cond_7

    aget-boolean v30, p2, v7

    if-nez v30, :cond_8

    :cond_7
    move/from16 v30, v7

    goto :goto_9

    :cond_8
    move/from16 v30, v7

    move-object/from16 v32, v11

    const/4 v11, -0x1

    goto :goto_a

    :goto_9
    iget v7, v3, LLk0;->E:I

    add-int/lit8 v7, v7, -0x1

    iput v7, v3, LLk0;->E:I

    iget v7, v9, LHk0;->c:I

    move-object/from16 v32, v11

    const/4 v11, -0x1

    if-eq v7, v11, :cond_9

    iget-object v7, v9, LHk0;->b:LLk0;

    iget v11, v9, LHk0;->a:I

    invoke-virtual {v7}, LLk0;->u()V

    move/from16 v31, v11

    iget-object v11, v7, LLk0;->K:[I

    invoke-static {v11}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v11, v7, LLk0;->K:[I

    aget v11, v11, v31

    move/from16 v31, v11

    iget-object v11, v7, LLk0;->N:[Z

    aget-boolean v11, v11, v31

    invoke-static {v11}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    iget-object v7, v7, LLk0;->N:[Z

    aput-boolean v16, v7, v31

    const/4 v11, -0x1

    iput v11, v9, LHk0;->c:I

    :cond_9
    aput-object v24, v29, v30

    :goto_a
    add-int/lit8 v7, v30, 0x1

    move-object/from16 v11, v32

    goto :goto_8

    :cond_a
    move-object/from16 v32, v11

    const/4 v11, -0x1

    const/16 v31, 0x1

    if-nez v19, :cond_b

    iget-boolean v7, v3, LLk0;->S:Z

    if-eqz v7, :cond_d

    if-nez v28, :cond_c

    :cond_b
    move-object/from16 v20, v12

    goto :goto_c

    :cond_c
    move-object/from16 v20, v12

    goto :goto_b

    :cond_d
    move-object/from16 v20, v12

    iget-wide v11, v3, LLk0;->P:J

    cmp-long v9, v4, v11

    if-eqz v9, :cond_e

    goto :goto_c

    :cond_e
    :goto_b
    move/from16 v9, v16

    goto :goto_d

    :goto_c
    move/from16 v9, v31

    :goto_d
    iget-object v11, v8, Lpk0;->q:Ld40;

    move v12, v9

    move-object v7, v11

    move/from16 v9, v16

    :goto_e
    if-ge v9, v10, :cond_14

    move/from16 v30, v9

    aget-object v9, v32, v30

    if-nez v9, :cond_f

    move/from16 v33, v10

    goto :goto_10

    :cond_f
    move/from16 v33, v10

    iget-object v10, v3, LLk0;->I:LVc2;

    move/from16 v34, v12

    invoke-interface {v9}, Ld40;->l()Landroidx/media3/common/TrackGroup;

    move-result-object v12

    invoke-virtual {v10, v12}, LVc2;->b(Landroidx/media3/common/TrackGroup;)I

    move-result v10

    iget v12, v3, LLk0;->L:I

    if-ne v10, v12, :cond_11

    iget-object v7, v8, Lpk0;->q:Ld40;

    invoke-interface {v7}, Ld40;->o()I

    move-result v7

    aget-object v7, v25, v7

    iget-object v12, v6, LxO;->d:Ljava/util/HashMap;

    invoke-virtual {v12, v7}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LwO;

    if-eqz v7, :cond_10

    move/from16 v12, v16

    iput-boolean v12, v7, LwO;->k:Z

    :cond_10
    iput-object v9, v8, Lpk0;->q:Ld40;

    move-object v7, v9

    :cond_11
    aget-object v9, v29, v30

    if-nez v9, :cond_13

    iget v9, v3, LLk0;->E:I

    add-int/lit8 v9, v9, 0x1

    iput v9, v3, LLk0;->E:I

    new-instance v9, LHk0;

    invoke-direct {v9, v3, v10}, LHk0;-><init>(LLk0;I)V

    aput-object v9, v29, v30

    aput-boolean v31, p4, v30

    iget-object v12, v3, LLk0;->K:[I

    if-eqz v12, :cond_13

    invoke-virtual {v9}, LHk0;->d()V

    if-nez v34, :cond_13

    iget-object v9, v3, LLk0;->v:[LKk0;

    iget-object v12, v3, LLk0;->K:[I

    aget v10, v12, v10

    aget-object v9, v9, v10

    invoke-virtual {v9}, LnL1;->l()I

    move-result v10

    if-eqz v10, :cond_12

    move/from16 v10, v31

    invoke-virtual {v9, v4, v5, v10}, LnL1;->w(JZ)Z

    move-result v9

    if-nez v9, :cond_12

    const/4 v9, 0x1

    goto :goto_f

    :cond_12
    const/4 v9, 0x0

    :goto_f
    move v12, v9

    goto :goto_10

    :cond_13
    move/from16 v12, v34

    :goto_10
    add-int/lit8 v9, v30, 0x1

    move/from16 v10, v33

    const/16 v16, 0x0

    const/16 v31, 0x1

    goto :goto_e

    :cond_14
    move/from16 v33, v10

    move/from16 v34, v12

    iget v9, v3, LLk0;->E:I

    if-nez v9, :cond_18

    iget-object v7, v8, Lpk0;->q:Ld40;

    invoke-interface {v7}, Ld40;->o()I

    move-result v7

    aget-object v7, v25, v7

    iget-object v6, v6, LxO;->d:Ljava/util/HashMap;

    invoke-virtual {v6, v7}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LwO;

    if-eqz v6, :cond_15

    const/4 v12, 0x0

    iput-boolean v12, v6, LwO;->k:Z

    :cond_15
    move-object/from16 v6, v24

    iput-object v6, v8, Lpk0;->n:Landroidx/media3/exoplayer/source/BehindLiveWindowException;

    iput-object v6, v3, LLk0;->G:Landroidx/media3/common/Format;

    const/4 v10, 0x1

    iput-boolean v10, v3, LLk0;->R:Z

    invoke-virtual/range {v27 .. v27}, Ljava/util/ArrayList;->clear()V

    invoke-virtual/range {v26 .. v26}, LHS;->I()Z

    move-result v6

    if-eqz v6, :cond_17

    iget-boolean v6, v3, LLk0;->C:Z

    if-eqz v6, :cond_16

    iget-object v6, v3, LLk0;->v:[LKk0;

    array-length v7, v6

    const/4 v9, 0x0

    :goto_11
    if-ge v9, v7, :cond_16

    aget-object v11, v6, v9

    invoke-virtual {v11}, LnL1;->g()V

    add-int/lit8 v9, v9, 0x1

    goto :goto_11

    :cond_16
    invoke-virtual/range {v26 .. v26}, LHS;->s()V

    goto :goto_12

    :cond_17
    invoke-virtual {v3}, LLk0;->F()V

    :goto_12
    move-object v12, v8

    move/from16 v6, v17

    move/from16 v35, v21

    move-object/from16 v36, v22

    move/from16 v38, v23

    move/from16 v9, v34

    const/16 v28, -0x1

    move-object/from16 v17, v13

    move-object/from16 v21, v14

    move-object v13, v3

    goto/16 :goto_17

    :cond_18
    const/4 v10, 0x1

    invoke-virtual/range {v27 .. v27}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v6

    if-nez v6, :cond_1c

    invoke-static {v7, v11}, Landroidx/media3/common/util/Util;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_1c

    iget-boolean v6, v3, LLk0;->S:Z

    if-nez v6, :cond_1b

    const-wide/16 v11, 0x0

    cmp-long v6, v4, v11

    if-gez v6, :cond_19

    neg-long v11, v4

    :cond_19
    invoke-virtual {v3}, LLk0;->z()Lrk0;

    move-result-object v6

    move-wide/from16 v24, v11

    invoke-virtual {v8, v6, v4, v5}, Lpk0;->a(Lrk0;J)[LFX0;

    move-result-object v11

    move-object v12, v8

    const-wide v8, -0x7fffffffffffffffL    # -4.9E-324

    move/from16 v31, v10

    iget-object v10, v3, LLk0;->o:Ljava/util/List;

    move/from16 v37, v17

    move/from16 v35, v21

    move-object/from16 v36, v22

    move/from16 v38, v23

    const/16 v28, -0x1

    move-object/from16 v17, v13

    move-object/from16 v21, v14

    move-object v13, v3

    move-object v14, v6

    move-object v3, v7

    move-wide/from16 v6, v24

    invoke-interface/range {v3 .. v11}, Ld40;->k(JJJLjava/util/List;[LFX0;)V

    iget-object v6, v12, Lpk0;->h:Landroidx/media3/common/TrackGroup;

    iget-object v7, v14, Lzw;->d:Landroidx/media3/common/Format;

    invoke-virtual {v6, v7}, Landroidx/media3/common/TrackGroup;->indexOf(Landroidx/media3/common/Format;)I

    move-result v6

    invoke-interface {v3}, Ld40;->o()I

    move-result v3

    if-eq v3, v6, :cond_1a

    const/4 v10, 0x1

    goto :goto_13

    :cond_1a
    const/4 v10, 0x1

    goto :goto_14

    :cond_1b
    move-object v12, v8

    move/from16 v37, v17

    move/from16 v35, v21

    move-object/from16 v36, v22

    move/from16 v38, v23

    const/16 v28, -0x1

    move-object/from16 v17, v13

    move-object/from16 v21, v14

    move-object v13, v3

    :goto_13
    iput-boolean v10, v13, LLk0;->R:Z

    move v3, v10

    move v9, v3

    goto :goto_15

    :cond_1c
    move-object v12, v8

    move/from16 v37, v17

    move/from16 v35, v21

    move-object/from16 v36, v22

    move/from16 v38, v23

    const/16 v28, -0x1

    move-object/from16 v17, v13

    move-object/from16 v21, v14

    move-object v13, v3

    :goto_14
    move/from16 v3, v19

    move/from16 v9, v34

    :goto_15
    if-eqz v9, :cond_1e

    invoke-virtual {v13, v4, v5, v3}, LLk0;->G(JZ)Z

    move/from16 v6, v37

    const/4 v3, 0x0

    :goto_16
    if-ge v3, v6, :cond_1f

    aget-object v7, v29, v3

    if-eqz v7, :cond_1d

    aput-boolean v10, p4, v3

    :cond_1d
    add-int/lit8 v3, v3, 0x1

    const/4 v10, 0x1

    goto :goto_16

    :cond_1e
    move/from16 v6, v37

    :cond_1f
    :goto_17
    iget-object v3, v13, LLk0;->s:Ljava/util/ArrayList;

    invoke-virtual {v3}, Ljava/util/ArrayList;->clear()V

    const/4 v7, 0x0

    :goto_18
    if-ge v7, v6, :cond_21

    aget-object v8, v29, v7

    if-eqz v8, :cond_20

    check-cast v8, LHk0;

    invoke-virtual {v3, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_20
    add-int/lit8 v7, v7, 0x1

    goto :goto_18

    :cond_21
    const/4 v10, 0x1

    iput-boolean v10, v13, LLk0;->S:Z

    const/4 v3, 0x0

    const/4 v7, 0x0

    :goto_19
    array-length v8, v1

    if-ge v3, v8, :cond_25

    aget-object v8, v29, v3

    aget v10, v17, v3

    move/from16 v11, v38

    if-ne v10, v11, :cond_22

    invoke-static {v8}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-object/from16 v10, v36

    aput-object v8, v10, v3

    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-virtual {v15, v8, v7}, Ljava/util/IdentityHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v7, 0x1

    goto :goto_1b

    :cond_22
    move-object/from16 v10, v36

    aget v14, v20, v3

    if-ne v14, v11, :cond_24

    if-nez v8, :cond_23

    const/4 v8, 0x1

    goto :goto_1a

    :cond_23
    const/4 v8, 0x0

    :goto_1a
    invoke-static {v8}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    :cond_24
    :goto_1b
    add-int/lit8 v3, v3, 0x1

    move-object/from16 v36, v10

    move/from16 v38, v11

    goto :goto_19

    :cond_25
    move-object/from16 v10, v36

    move/from16 v11, v38

    move/from16 v3, v18

    if-eqz v7, :cond_29

    aput-object v13, v21, v3

    add-int/lit8 v18, v3, 0x1

    if-nez v3, :cond_27

    const/4 v3, 0x1

    iput-boolean v3, v12, Lpk0;->l:Z

    if-nez v9, :cond_26

    iget-object v7, v0, Lsk0;->u:[LLk0;

    array-length v8, v7

    if-eqz v8, :cond_26

    const/16 v16, 0x0

    aget-object v7, v7, v16

    if-eq v13, v7, :cond_29

    :cond_26
    iget-object v7, v0, Lsk0;->k:LGU1;

    iget-object v7, v7, LGU1;->a:Ljava/lang/Object;

    check-cast v7, Landroid/util/SparseArray;

    invoke-virtual {v7}, Landroid/util/SparseArray;->clear()V

    move/from16 v19, v3

    goto :goto_1d

    :cond_27
    const/4 v3, 0x1

    iget v7, v0, Lsk0;->v:I

    if-ge v11, v7, :cond_28

    move v9, v3

    goto :goto_1c

    :cond_28
    const/4 v9, 0x0

    :goto_1c
    iput-boolean v9, v12, Lpk0;->l:Z

    :cond_29
    :goto_1d
    add-int/lit8 v8, v11, 0x1

    move-object/from16 v13, v17

    move-object/from16 v12, v20

    move-object/from16 v14, v21

    move-object/from16 v9, v29

    move-object/from16 v11, v32

    move/from16 v3, v35

    const/16 v16, 0x0

    move/from16 v17, v6

    move-object v6, v10

    move/from16 v10, v33

    goto/16 :goto_4

    :cond_2a
    move v7, v3

    move-object v10, v6

    move-object/from16 v21, v14

    move/from16 v12, v16

    move/from16 v3, v18

    invoke-static {v10, v12, v2, v12, v7}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    move-object/from16 v1, v21

    invoke-static {v1, v3}, Landroidx/media3/common/util/Util;->nullSafeArrayCopy([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v1

    check-cast v1, [LLk0;

    iput-object v1, v0, Lsk0;->u:[LLk0;

    invoke-static {v1}, Lns0;->r([Ljava/lang/Object;)LgG1;

    move-result-object v1

    new-instance v2, LJr;

    const/16 v3, 0xa

    invoke-direct {v2, v3}, LJr;-><init>(I)V

    invoke-static {v1, v2}, Laz0;->J(Ljava/util/List;LDe0;)Ljava/util/AbstractList;

    move-result-object v2

    iget-object v3, v0, Lsk0;->l:LyV0;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v3, LrC;

    invoke-direct {v3, v1, v2}, LrC;-><init>(Ljava/util/List;Ljava/util/List;)V

    iput-object v3, v0, Lsk0;->w:LrC;

    return-wide v4
.end method

.method public final c()J
    .locals 2

    iget-object v0, p0, Lsk0;->w:LrC;

    invoke-virtual {v0}, LrC;->c()J

    move-result-wide v0

    return-wide v0
.end method

.method public final d(JLWO1;)J
    .locals 13

    iget-object v0, p0, Lsk0;->u:[LLk0;

    array-length v1, v0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_4

    aget-object v3, v0, v2

    iget v4, v3, LLk0;->A:I

    const/4 v5, 0x2

    if-ne v4, v5, :cond_3

    iget-object v0, v3, LLk0;->d:Lpk0;

    iget-object v1, v0, Lpk0;->g:LxO;

    iget-object v2, v0, Lpk0;->q:Ld40;

    invoke-interface {v2}, Ld40;->b()I

    move-result v2

    iget-object v3, v0, Lpk0;->e:[Landroid/net/Uri;

    array-length v4, v3

    const/4 v5, 0x1

    if-ge v2, v4, :cond_0

    const/4 v4, -0x1

    if-eq v2, v4, :cond_0

    iget-object v0, v0, Lpk0;->q:Ld40;

    invoke-interface {v0}, Ld40;->o()I

    move-result v0

    aget-object v0, v3, v0

    invoke-virtual {v1, v5, v0}, LxO;->b(ZLandroid/net/Uri;)Lyk0;

    move-result-object v0

    goto :goto_1

    :cond_0
    const/4 v0, 0x0

    :goto_1
    if-eqz v0, :cond_4

    iget-object v2, v0, Lyk0;->r:Lns0;

    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    move-result v3

    if-nez v3, :cond_4

    iget-boolean v3, v0, LDk0;->c:Z

    if-nez v3, :cond_1

    goto :goto_4

    :cond_1
    iget-wide v3, v0, Lyk0;->h:J

    iget-wide v0, v1, LxO;->n:J

    sub-long/2addr v3, v0

    sub-long v7, p1, v3

    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    invoke-static {v2, p1, v5, v5}, Landroidx/media3/common/util/Util;->binarySearchFloor(Ljava/util/List;Ljava/lang/Comparable;ZZ)I

    move-result p1

    invoke-interface {v2, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lvk0;

    iget-wide v9, p2, Lwk0;->e:J

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result p2

    sub-int/2addr p2, v5

    if-eq p1, p2, :cond_2

    add-int/2addr p1, v5

    invoke-interface {v2, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lvk0;

    iget-wide p1, p1, Lwk0;->e:J

    move-wide v11, p1

    :goto_2
    move-object/from16 v6, p3

    goto :goto_3

    :cond_2
    move-wide v11, v9

    goto :goto_2

    :goto_3
    invoke-virtual/range {v6 .. v12}, LWO1;->a(JJJ)J

    move-result-wide p1

    add-long/2addr p1, v3

    return-wide p1

    :cond_3
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_4
    :goto_4
    return-wide p1
.end method

.method public final e(Landroid/net/Uri;Ldm;Z)Z
    .locals 17

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    iget-object v2, v0, Lsk0;->t:[LLk0;

    array-length v3, v2

    const/4 v6, 0x0

    const/4 v7, 0x1

    :goto_0
    if-ge v6, v3, :cond_b

    aget-object v8, v2, v6

    iget-object v9, v8, LLk0;->d:Lpk0;

    iget-object v10, v9, Lpk0;->e:[Landroid/net/Uri;

    invoke-static {v10, v1}, Landroidx/media3/common/util/Util;->contains([Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11

    if-nez v11, :cond_0

    move-object/from16 v8, p2

    const/4 v4, 0x1

    const/16 v16, 0x1

    goto/16 :goto_7

    :cond_0
    const-wide v11, -0x7fffffffffffffffL    # -4.9E-324

    if-nez p3, :cond_1

    iget-object v8, v8, LLk0;->i:LXO;

    iget-object v13, v9, Lpk0;->q:Ld40;

    invoke-static {v13}, Lcd2;->a(Ld40;)Lti;

    move-result-object v13

    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-object/from16 v8, p2

    invoke-static {v13, v8}, LXO;->a(Lti;Ldm;)LXP0;

    move-result-object v13

    if-eqz v13, :cond_2

    iget v14, v13, LXP0;->a:I

    const/4 v15, 0x2

    if-ne v14, v15, :cond_2

    iget-wide v13, v13, LXP0;->b:J

    goto :goto_1

    :cond_1
    move-object/from16 v8, p2

    :cond_2
    move-wide v13, v11

    :goto_1
    const/4 v15, 0x0

    const/16 v16, 0x1

    :goto_2
    array-length v4, v10

    const/4 v5, -0x1

    if-ge v15, v4, :cond_4

    aget-object v4, v10, v15

    invoke-virtual {v4, v1}, Landroid/net/Uri;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_3

    goto :goto_3

    :cond_3
    add-int/lit8 v15, v15, 0x1

    goto :goto_2

    :cond_4
    move v15, v5

    :goto_3
    if-ne v15, v5, :cond_6

    :cond_5
    :goto_4
    move/from16 v4, v16

    goto :goto_6

    :cond_6
    iget-object v4, v9, Lpk0;->q:Ld40;

    invoke-interface {v4, v15}, Ld40;->j(I)I

    move-result v4

    if-ne v4, v5, :cond_7

    goto :goto_4

    :cond_7
    iget-boolean v5, v9, Lpk0;->s:Z

    iget-object v10, v9, Lpk0;->o:Landroid/net/Uri;

    invoke-virtual {v1, v10}, Landroid/net/Uri;->equals(Ljava/lang/Object;)Z

    move-result v10

    or-int/2addr v5, v10

    iput-boolean v5, v9, Lpk0;->s:Z

    cmp-long v5, v13, v11

    if-eqz v5, :cond_5

    iget-object v5, v9, Lpk0;->q:Ld40;

    invoke-interface {v5, v4, v13, v14}, Ld40;->f(IJ)Z

    move-result v4

    if-eqz v4, :cond_9

    iget-object v4, v9, Lpk0;->g:LxO;

    iget-object v4, v4, LxO;->d:Ljava/util/HashMap;

    invoke-virtual {v4, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LwO;

    if-eqz v4, :cond_8

    invoke-static {v4, v13, v14}, LwO;->b(LwO;J)Z

    move-result v4

    xor-int/lit8 v4, v4, 0x1

    goto :goto_5

    :cond_8
    const/4 v4, 0x0

    :goto_5
    if-eqz v4, :cond_9

    goto :goto_4

    :cond_9
    const/4 v4, 0x0

    :goto_6
    if-eqz v4, :cond_a

    cmp-long v4, v13, v11

    if-eqz v4, :cond_a

    move/from16 v4, v16

    goto :goto_7

    :cond_a
    const/4 v4, 0x0

    :goto_7
    and-int/2addr v7, v4

    add-int/lit8 v6, v6, 0x1

    goto/16 :goto_0

    :cond_b
    iget-object v1, v0, Lsk0;->q:LlY0;

    invoke-interface {v1, v0}, LsQ1;->onContinueLoadingRequested(LtQ1;)V

    return v7
.end method

.method public final f(J)J
    .locals 4

    iget-object v0, p0, Lsk0;->u:[LLk0;

    array-length v1, v0

    if-lez v1, :cond_1

    const/4 v1, 0x0

    aget-object v0, v0, v1

    invoke-virtual {v0, p1, p2, v1}, LLk0;->G(JZ)Z

    move-result v0

    const/4 v1, 0x1

    :goto_0
    iget-object v2, p0, Lsk0;->u:[LLk0;

    array-length v3, v2

    if-ge v1, v3, :cond_0

    aget-object v2, v2, v1

    invoke-virtual {v2, p1, p2, v0}, LLk0;->G(JZ)Z

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    if-eqz v0, :cond_1

    iget-object v0, p0, Lsk0;->k:LGU1;

    iget-object v0, v0, LGU1;->a:Ljava/lang/Object;

    check-cast v0, Landroid/util/SparseArray;

    invoke-virtual {v0}, Landroid/util/SparseArray;->clear()V

    :cond_1
    return-wide p1
.end method

.method public final g()J
    .locals 2

    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    return-wide v0
.end method

.method public final h(Ljava/lang/String;I[Landroid/net/Uri;[Landroidx/media3/common/Format;Landroidx/media3/common/Format;Ljava/util/List;Ljava/util/Map;J)LLk0;
    .locals 16

    move-object/from16 v0, p0

    new-instance v1, Lpk0;

    iget-object v8, v0, Lsk0;->k:LGU1;

    iget-object v10, v0, Lsk0;->o:Lup1;

    iget-object v2, v0, Lsk0;->a:Lqk0;

    iget-object v3, v0, Lsk0;->b:LxO;

    iget-object v6, v0, Lsk0;->c:LtO;

    iget-object v7, v0, Lsk0;->d:Lud2;

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move-object/from16 v9, p6

    invoke-direct/range {v1 .. v10}, Lpk0;-><init>(Lqk0;LxO;[Landroid/net/Uri;[Landroidx/media3/common/Format;LtO;Lud2;LGU1;Ljava/util/List;Lup1;)V

    new-instance v2, LLk0;

    iget-object v14, v0, Lsk0;->h:LwY0;

    iget v15, v0, Lsk0;->n:I

    iget-object v4, v0, Lsk0;->p:LK71;

    iget-object v7, v0, Lsk0;->i:LQM;

    iget-object v11, v0, Lsk0;->e:LvX;

    iget-object v12, v0, Lsk0;->f:LrX;

    iget-object v13, v0, Lsk0;->g:LXO;

    move/from16 v3, p2

    move-object/from16 v10, p5

    move-object/from16 v6, p7

    move-wide/from16 v8, p8

    move-object v5, v1

    move-object v1, v2

    move-object/from16 v2, p1

    invoke-direct/range {v1 .. v15}, LLk0;-><init>(Ljava/lang/String;ILK71;Lpk0;Ljava/util/Map;LQM;JLandroidx/media3/common/Format;LvX;LrX;LXO;LwY0;I)V

    return-object v1
.end method

.method public final isLoading()Z
    .locals 1

    iget-object v0, p0, Lsk0;->w:LrC;

    invoke-virtual {v0}, LrC;->isLoading()Z

    move-result v0

    return v0
.end method

.method public final j()V
    .locals 5

    iget-object v0, p0, Lsk0;->t:[LLk0;

    array-length v1, v0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_2

    aget-object v3, v0, v2

    invoke-virtual {v3}, LLk0;->D()V

    iget-boolean v4, v3, LLk0;->T:Z

    if-eqz v4, :cond_1

    iget-boolean v3, v3, LLk0;->D:Z

    if-eqz v3, :cond_0

    goto :goto_1

    :cond_0
    const-string v0, "Loading finished before preparation is complete."

    const/4 v1, 0x0

    invoke-static {v0, v1}, Landroidx/media3/common/ParserException;->createForMalformedContainer(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object v0

    throw v0

    :cond_1
    :goto_1
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_2
    return-void
.end method

.method public final l(LlY0;J)V
    .locals 25

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    iput-object v1, v0, Lsk0;->q:LlY0;

    iget-object v1, v0, Lsk0;->b:LxO;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v2, v1, LxO;->e:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v2, v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    iget-object v1, v1, LxO;->j:LCk0;

    invoke-static {v1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    move-object v10, v1

    check-cast v10, LCk0;

    sget-object v7, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    iget-object v1, v10, LCk0;->e:Ljava/util/List;

    iget-object v11, v10, LCk0;->g:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    move-result v1

    iget-object v12, v10, LCk0;->h:Ljava/util/List;

    const/4 v13, 0x0

    iput v13, v0, Lsk0;->r:I

    new-instance v14, Ljava/util/ArrayList;

    invoke-direct {v14}, Ljava/util/ArrayList;-><init>()V

    new-instance v15, Ljava/util/ArrayList;

    invoke-direct {v15}, Ljava/util/ArrayList;-><init>()V

    iget-object v2, v0, Lsk0;->a:Lqk0;

    iget-boolean v3, v0, Lsk0;->m:Z

    if-nez v1, :cond_13

    iget-object v1, v10, LCk0;->e:Ljava/util/List;

    iget-object v5, v10, LCk0;->j:Landroidx/media3/common/Format;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v6

    new-array v8, v6, [I

    move/from16 p1, v13

    move/from16 v9, p1

    move/from16 v16, v9

    :goto_0
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v4

    move-object/from16 v18, v12

    if-ge v9, v4, :cond_3

    invoke-interface {v1, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LBk0;

    iget-object v4, v4, LBk0;->b:Landroidx/media3/common/Format;

    iget v12, v4, Landroidx/media3/common/Format;->height:I

    if-gtz v12, :cond_0

    iget-object v12, v4, Landroidx/media3/common/Format;->codecs:Ljava/lang/String;

    const/4 v0, 0x2

    invoke-static {v12, v0}, Landroidx/media3/common/util/Util;->getCodecsOfType(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v12

    if-eqz v12, :cond_1

    :cond_0
    const/16 v19, 0x2

    goto :goto_1

    :cond_1
    iget-object v0, v4, Landroidx/media3/common/Format;->codecs:Ljava/lang/String;

    const/4 v4, 0x1

    invoke-static {v0, v4}, Landroidx/media3/common/util/Util;->getCodecsOfType(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_2

    aput v4, v8, v9

    add-int/lit8 v13, v13, 0x1

    goto :goto_2

    :cond_2
    const/4 v0, -0x1

    aput v0, v8, v9

    goto :goto_2

    :goto_1
    aput v19, v8, v9

    add-int/lit8 v16, v16, 0x1

    :goto_2
    add-int/lit8 v9, v9, 0x1

    move-object/from16 v0, p0

    move-object/from16 v12, v18

    goto :goto_0

    :cond_3
    if-lez v16, :cond_4

    move/from16 v4, p1

    move v6, v3

    move/from16 v12, v16

    const/4 v0, 0x1

    goto :goto_4

    :cond_4
    if-ge v13, v6, :cond_5

    sub-int/2addr v6, v13

    move/from16 v0, p1

    move v12, v6

    const/4 v4, 0x1

    :goto_3
    move v6, v3

    goto :goto_4

    :cond_5
    move/from16 v0, p1

    move v4, v0

    move v12, v6

    goto :goto_3

    :goto_4
    new-array v3, v12, [Landroid/net/Uri;

    move v9, v4

    new-array v4, v12, [Landroidx/media3/common/Format;

    new-array v13, v12, [I

    move/from16 v20, p1

    move/from16 v16, v0

    move-object/from16 v21, v2

    move/from16 v0, v20

    :goto_5
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v2

    if-ge v0, v2, :cond_9

    if-eqz v16, :cond_6

    aget v2, v8, v0

    move-object/from16 v22, v3

    const/4 v3, 0x2

    if-ne v2, v3, :cond_8

    goto :goto_6

    :cond_6
    move-object/from16 v22, v3

    :goto_6
    if-eqz v9, :cond_7

    aget v2, v8, v0

    const/4 v3, 0x1

    if-eq v2, v3, :cond_8

    :cond_7
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LBk0;

    iget-object v3, v2, LBk0;->a:Landroid/net/Uri;

    aput-object v3, v22, v20

    iget-object v2, v2, LBk0;->b:Landroidx/media3/common/Format;

    aput-object v2, v4, v20

    add-int/lit8 v2, v20, 0x1

    aput v0, v13, v20

    move/from16 v20, v2

    :cond_8
    add-int/lit8 v0, v0, 0x1

    move-object/from16 v3, v22

    goto :goto_5

    :cond_9
    move-object/from16 v22, v3

    aget-object v0, v4, p1

    iget-object v0, v0, Landroidx/media3/common/Format;->codecs:Ljava/lang/String;

    const/4 v3, 0x2

    invoke-static {v0, v3}, Landroidx/media3/common/util/Util;->getCodecCountOfType(Ljava/lang/String;I)I

    move-result v1

    const/4 v3, 0x1

    invoke-static {v0, v3}, Landroidx/media3/common/util/Util;->getCodecCountOfType(Ljava/lang/String;I)I

    move-result v0

    if-eq v0, v3, :cond_a

    if-nez v0, :cond_b

    invoke-interface {v11}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_b

    :cond_a
    if-gt v1, v3, :cond_b

    add-int v2, v0, v1

    if-lez v2, :cond_b

    move/from16 v17, v3

    goto :goto_7

    :cond_b
    move/from16 v17, p1

    :goto_7
    if-nez v16, :cond_c

    if-lez v0, :cond_c

    move v2, v3

    :goto_8
    move-object v8, v5

    goto :goto_9

    :cond_c
    move/from16 v2, p1

    goto :goto_8

    :goto_9
    iget-object v5, v10, LCk0;->j:Landroidx/media3/common/Format;

    move v9, v6

    iget-object v6, v10, LCk0;->k:Ljava/util/List;

    move/from16 v16, v1

    const-string v1, "main"

    move/from16 v24, v9

    move-object/from16 v20, v11

    move-object/from16 v23, v21

    move-object/from16 v3, v22

    move/from16 v22, v0

    move-object v11, v8

    move/from16 v21, v16

    move-object/from16 v0, p0

    move-wide/from16 v8, p2

    invoke-virtual/range {v0 .. v9}, Lsk0;->h(Ljava/lang/String;I[Landroid/net/Uri;[Landroidx/media3/common/Format;Landroidx/media3/common/Format;Ljava/util/List;Ljava/util/Map;J)LLk0;

    move-result-object v2

    invoke-virtual {v14, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v15, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    if-eqz v24, :cond_14

    if-eqz v17, :cond_14

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    if-lez v21, :cond_10

    new-array v3, v12, [Landroidx/media3/common/Format;

    move/from16 v5, p1

    :goto_a
    if-ge v5, v12, :cond_d

    aget-object v6, v4, v5

    iget-object v8, v6, Landroidx/media3/common/Format;->codecs:Ljava/lang/String;

    const/4 v9, 0x2

    invoke-static {v8, v9}, Landroidx/media3/common/util/Util;->getCodecsOfType(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v8

    invoke-static {v8}, Landroidx/media3/common/MimeTypes;->getMediaMimeType(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v13

    new-instance v9, Landroidx/media3/common/Format$Builder;

    invoke-direct {v9}, Landroidx/media3/common/Format$Builder;-><init>()V

    move-object/from16 v17, v4

    iget-object v4, v6, Landroidx/media3/common/Format;->id:Ljava/lang/String;

    invoke-virtual {v9, v4}, Landroidx/media3/common/Format$Builder;->setId(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v4

    iget-object v9, v6, Landroidx/media3/common/Format;->label:Ljava/lang/String;

    invoke-virtual {v4, v9}, Landroidx/media3/common/Format$Builder;->setLabel(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v4

    iget-object v9, v6, Landroidx/media3/common/Format;->labels:Ljava/util/List;

    invoke-virtual {v4, v9}, Landroidx/media3/common/Format$Builder;->setLabels(Ljava/util/List;)Landroidx/media3/common/Format$Builder;

    move-result-object v4

    iget-object v9, v6, Landroidx/media3/common/Format;->containerMimeType:Ljava/lang/String;

    invoke-virtual {v4, v9}, Landroidx/media3/common/Format$Builder;->setContainerMimeType(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v4

    invoke-virtual {v4, v13}, Landroidx/media3/common/Format$Builder;->setSampleMimeType(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v4

    invoke-virtual {v4, v8}, Landroidx/media3/common/Format$Builder;->setCodecs(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v4

    iget-object v8, v6, Landroidx/media3/common/Format;->metadata:Landroidx/media3/common/Metadata;

    invoke-virtual {v4, v8}, Landroidx/media3/common/Format$Builder;->setMetadata(Landroidx/media3/common/Metadata;)Landroidx/media3/common/Format$Builder;

    move-result-object v4

    iget v8, v6, Landroidx/media3/common/Format;->averageBitrate:I

    invoke-virtual {v4, v8}, Landroidx/media3/common/Format$Builder;->setAverageBitrate(I)Landroidx/media3/common/Format$Builder;

    move-result-object v4

    iget v8, v6, Landroidx/media3/common/Format;->peakBitrate:I

    invoke-virtual {v4, v8}, Landroidx/media3/common/Format$Builder;->setPeakBitrate(I)Landroidx/media3/common/Format$Builder;

    move-result-object v4

    iget v8, v6, Landroidx/media3/common/Format;->width:I

    invoke-virtual {v4, v8}, Landroidx/media3/common/Format$Builder;->setWidth(I)Landroidx/media3/common/Format$Builder;

    move-result-object v4

    iget v8, v6, Landroidx/media3/common/Format;->height:I

    invoke-virtual {v4, v8}, Landroidx/media3/common/Format$Builder;->setHeight(I)Landroidx/media3/common/Format$Builder;

    move-result-object v4

    iget v8, v6, Landroidx/media3/common/Format;->frameRate:F

    invoke-virtual {v4, v8}, Landroidx/media3/common/Format$Builder;->setFrameRate(F)Landroidx/media3/common/Format$Builder;

    move-result-object v4

    iget v8, v6, Landroidx/media3/common/Format;->selectionFlags:I

    invoke-virtual {v4, v8}, Landroidx/media3/common/Format$Builder;->setSelectionFlags(I)Landroidx/media3/common/Format$Builder;

    move-result-object v4

    iget v6, v6, Landroidx/media3/common/Format;->roleFlags:I

    invoke-virtual {v4, v6}, Landroidx/media3/common/Format$Builder;->setRoleFlags(I)Landroidx/media3/common/Format$Builder;

    move-result-object v4

    invoke-virtual {v4}, Landroidx/media3/common/Format$Builder;->build()Landroidx/media3/common/Format;

    move-result-object v4

    aput-object v4, v3, v5

    add-int/lit8 v5, v5, 0x1

    move-object/from16 v4, v17

    goto :goto_a

    :cond_d
    move-object/from16 v17, v4

    new-instance v4, Landroidx/media3/common/TrackGroup;

    invoke-direct {v4, v1, v3}, Landroidx/media3/common/TrackGroup;-><init>(Ljava/lang/String;[Landroidx/media3/common/Format;)V

    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    if-lez v22, :cond_f

    if-nez v11, :cond_e

    invoke-interface/range {v20 .. v20}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_f

    :cond_e
    new-instance v1, Landroidx/media3/common/TrackGroup;

    aget-object v3, v17, p1

    move/from16 v4, p1

    invoke-static {v3, v11, v4}, Lsk0;->i(Landroidx/media3/common/Format;Landroidx/media3/common/Format;Z)Landroidx/media3/common/Format;

    move-result-object v3

    filled-new-array {v3}, [Landroidx/media3/common/Format;

    move-result-object v3

    const-string v4, "main:audio"

    invoke-direct {v1, v4, v3}, Landroidx/media3/common/TrackGroup;-><init>(Ljava/lang/String;[Landroidx/media3/common/Format;)V

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_f
    iget-object v1, v10, LCk0;->k:Ljava/util/List;

    if-eqz v1, :cond_12

    const/4 v3, 0x0

    :goto_b
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v4

    if-ge v3, v4, :cond_12

    const-string v4, "main:cc:"

    invoke-static {v3, v4}, LMm1;->l(ILjava/lang/String;)Ljava/lang/String;

    move-result-object v4

    new-instance v5, Landroidx/media3/common/TrackGroup;

    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Landroidx/media3/common/Format;

    move-object/from16 v8, v23

    check-cast v8, LuO;

    invoke-virtual {v8, v6}, LuO;->b(Landroidx/media3/common/Format;)Landroidx/media3/common/Format;

    move-result-object v6

    filled-new-array {v6}, [Landroidx/media3/common/Format;

    move-result-object v6

    invoke-direct {v5, v4, v6}, Landroidx/media3/common/TrackGroup;-><init>(Ljava/lang/String;[Landroidx/media3/common/Format;)V

    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v3, v3, 0x1

    goto :goto_b

    :cond_10
    move-object/from16 v17, v4

    new-array v3, v12, [Landroidx/media3/common/Format;

    const/4 v4, 0x0

    :goto_c
    if-ge v4, v12, :cond_11

    aget-object v5, v17, v4

    const/4 v6, 0x1

    invoke-static {v5, v11, v6}, Lsk0;->i(Landroidx/media3/common/Format;Landroidx/media3/common/Format;Z)Landroidx/media3/common/Format;

    move-result-object v5

    aput-object v5, v3, v4

    add-int/lit8 v4, v4, 0x1

    goto :goto_c

    :cond_11
    new-instance v4, Landroidx/media3/common/TrackGroup;

    invoke-direct {v4, v1, v3}, Landroidx/media3/common/TrackGroup;-><init>(Ljava/lang/String;[Landroidx/media3/common/Format;)V

    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_12
    new-instance v1, Landroidx/media3/common/TrackGroup;

    new-instance v3, Landroidx/media3/common/Format$Builder;

    invoke-direct {v3}, Landroidx/media3/common/Format$Builder;-><init>()V

    const-string v4, "ID3"

    invoke-virtual {v3, v4}, Landroidx/media3/common/Format$Builder;->setId(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v3

    const-string v4, "application/id3"

    invoke-virtual {v3, v4}, Landroidx/media3/common/Format$Builder;->setSampleMimeType(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v3

    invoke-virtual {v3}, Landroidx/media3/common/Format$Builder;->build()Landroidx/media3/common/Format;

    move-result-object v3

    filled-new-array {v3}, [Landroidx/media3/common/Format;

    move-result-object v3

    const-string v4, "main:id3"

    invoke-direct {v1, v4, v3}, Landroidx/media3/common/TrackGroup;-><init>(Ljava/lang/String;[Landroidx/media3/common/Format;)V

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    const/4 v4, 0x0

    new-array v3, v4, [Landroidx/media3/common/TrackGroup;

    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v3

    check-cast v3, [Landroidx/media3/common/TrackGroup;

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->indexOf(Ljava/lang/Object;)I

    move-result v0

    filled-new-array {v0}, [I

    move-result-object v0

    invoke-virtual {v2, v3, v0}, LLk0;->E([Landroidx/media3/common/TrackGroup;[I)V

    goto :goto_d

    :cond_13
    move-object/from16 v23, v2

    move/from16 v24, v3

    move-object/from16 v20, v11

    move-object/from16 v18, v12

    :cond_14
    :goto_d
    new-instance v10, Ljava/util/ArrayList;

    invoke-interface/range {v20 .. v20}, Ljava/util/List;->size()I

    move-result v0

    invoke-direct {v10, v0}, Ljava/util/ArrayList;-><init>(I)V

    new-instance v11, Ljava/util/ArrayList;

    invoke-interface/range {v20 .. v20}, Ljava/util/List;->size()I

    move-result v0

    invoke-direct {v11, v0}, Ljava/util/ArrayList;-><init>(I)V

    new-instance v12, Ljava/util/ArrayList;

    invoke-interface/range {v20 .. v20}, Ljava/util/List;->size()I

    move-result v0

    invoke-direct {v12, v0}, Ljava/util/ArrayList;-><init>(I)V

    new-instance v13, Ljava/util/HashSet;

    invoke-direct {v13}, Ljava/util/HashSet;-><init>()V

    const/4 v0, 0x0

    :goto_e
    invoke-interface/range {v20 .. v20}, Ljava/util/List;->size()I

    move-result v1

    if-ge v0, v1, :cond_1a

    move-object/from16 v1, v20

    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LAk0;

    iget-object v2, v2, LAk0;->c:Ljava/lang/String;

    invoke-virtual {v13, v2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_15

    move/from16 v19, v0

    move-object/from16 v20, v1

    move-object/from16 v0, p0

    goto/16 :goto_11

    :cond_15
    invoke-virtual {v10}, Ljava/util/ArrayList;->clear()V

    invoke-virtual {v11}, Ljava/util/ArrayList;->clear()V

    invoke-virtual {v12}, Ljava/util/ArrayList;->clear()V

    const/4 v3, 0x0

    const/16 v17, 0x1

    :goto_f
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v4

    if-ge v3, v4, :cond_18

    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LAk0;

    iget-object v4, v4, LAk0;->c:Ljava/lang/String;

    invoke-static {v2, v4}, Landroidx/media3/common/util/Util;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_17

    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LAk0;

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-virtual {v12, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v5, v4, LAk0;->a:Landroid/net/Uri;

    iget-object v4, v4, LAk0;->b:Landroidx/media3/common/Format;

    invoke-virtual {v10, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v11, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v4, v4, Landroidx/media3/common/Format;->codecs:Ljava/lang/String;

    const/4 v6, 0x1

    invoke-static {v4, v6}, Landroidx/media3/common/util/Util;->getCodecCountOfType(Ljava/lang/String;I)I

    move-result v4

    if-ne v4, v6, :cond_16

    const/4 v4, 0x1

    goto :goto_10

    :cond_16
    const/4 v4, 0x0

    :goto_10
    and-int v4, v17, v4

    move/from16 v17, v4

    :cond_17
    add-int/lit8 v3, v3, 0x1

    goto :goto_f

    :cond_18
    const-string v3, "audio:"

    invoke-virtual {v3, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const/4 v4, 0x0

    new-array v3, v4, [Landroid/net/Uri;

    invoke-static {v3}, Landroidx/media3/common/util/Util;->castNonNullTypeArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v3

    check-cast v3, [Landroid/net/Uri;

    invoke-virtual {v10, v3}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v3

    check-cast v3, [Landroid/net/Uri;

    new-array v5, v4, [Landroidx/media3/common/Format;

    invoke-virtual {v11, v5}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v4

    check-cast v4, [Landroidx/media3/common/Format;

    const/4 v5, 0x0

    sget-object v6, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    move-object/from16 v20, v1

    move-object v1, v2

    const/4 v2, 0x1

    move-wide/from16 v8, p2

    move/from16 v19, v0

    move-object/from16 v0, p0

    invoke-virtual/range {v0 .. v9}, Lsk0;->h(Ljava/lang/String;I[Landroid/net/Uri;[Landroidx/media3/common/Format;Landroidx/media3/common/Format;Ljava/util/List;Ljava/util/Map;J)LLk0;

    move-result-object v2

    invoke-static {v12}, LUv2;->r0(Ljava/util/Collection;)[I

    move-result-object v3

    invoke-virtual {v15, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v14, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    if-eqz v24, :cond_19

    if-eqz v17, :cond_19

    const/4 v4, 0x0

    new-array v3, v4, [Landroidx/media3/common/Format;

    invoke-virtual {v11, v3}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v3

    check-cast v3, [Landroidx/media3/common/Format;

    new-instance v5, Landroidx/media3/common/TrackGroup;

    invoke-direct {v5, v1, v3}, Landroidx/media3/common/TrackGroup;-><init>(Ljava/lang/String;[Landroidx/media3/common/Format;)V

    filled-new-array {v5}, [Landroidx/media3/common/TrackGroup;

    move-result-object v1

    new-array v3, v4, [I

    invoke-virtual {v2, v1, v3}, LLk0;->E([Landroidx/media3/common/TrackGroup;[I)V

    :cond_19
    :goto_11
    add-int/lit8 v1, v19, 0x1

    move v0, v1

    goto/16 :goto_e

    :cond_1a
    move-object/from16 v0, p0

    invoke-virtual {v14}, Ljava/util/ArrayList;->size()I

    move-result v1

    iput v1, v0, Lsk0;->v:I

    const/4 v10, 0x0

    :goto_12
    invoke-interface/range {v18 .. v18}, Ljava/util/List;->size()I

    move-result v1

    if-ge v10, v1, :cond_1b

    move-object/from16 v11, v18

    invoke-interface {v11, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LAk0;

    const-string v2, "subtitle:"

    const-string v3, ":"

    invoke-static {v10, v2, v3}, LMm1;->u(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    iget-object v3, v1, LAk0;->c:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    iget-object v12, v1, LAk0;->b:Landroidx/media3/common/Format;

    iget-object v1, v1, LAk0;->a:Landroid/net/Uri;

    filled-new-array {v1}, [Landroid/net/Uri;

    move-result-object v3

    filled-new-array {v12}, [Landroidx/media3/common/Format;

    move-result-object v4

    const/4 v5, 0x0

    sget-object v6, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    move-object v1, v2

    const/4 v2, 0x3

    move-wide/from16 v8, p2

    invoke-virtual/range {v0 .. v9}, Lsk0;->h(Ljava/lang/String;I[Landroid/net/Uri;[Landroidx/media3/common/Format;Landroidx/media3/common/Format;Ljava/util/List;Ljava/util/Map;J)LLk0;

    move-result-object v2

    filled-new-array {v10}, [I

    move-result-object v3

    invoke-virtual {v15, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v14, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance v3, Landroidx/media3/common/TrackGroup;

    move-object/from16 v4, v23

    check-cast v4, LuO;

    invoke-virtual {v4, v12}, LuO;->b(Landroidx/media3/common/Format;)Landroidx/media3/common/Format;

    move-result-object v4

    filled-new-array {v4}, [Landroidx/media3/common/Format;

    move-result-object v4

    invoke-direct {v3, v1, v4}, Landroidx/media3/common/TrackGroup;-><init>(Ljava/lang/String;[Landroidx/media3/common/Format;)V

    filled-new-array {v3}, [Landroidx/media3/common/TrackGroup;

    move-result-object v1

    const/4 v4, 0x0

    new-array v3, v4, [I

    invoke-virtual {v2, v1, v3}, LLk0;->E([Landroidx/media3/common/TrackGroup;[I)V

    add-int/lit8 v10, v10, 0x1

    goto :goto_12

    :cond_1b
    const/4 v4, 0x0

    new-array v1, v4, [LLk0;

    invoke-virtual {v14, v1}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v1

    check-cast v1, [LLk0;

    iput-object v1, v0, Lsk0;->t:[LLk0;

    new-array v1, v4, [[I

    invoke-virtual {v15, v1}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v1

    check-cast v1, [[I

    iget-object v1, v0, Lsk0;->t:[LLk0;

    array-length v1, v1

    iput v1, v0, Lsk0;->r:I

    move v1, v4

    :goto_13
    iget v2, v0, Lsk0;->v:I

    if-ge v1, v2, :cond_1c

    iget-object v2, v0, Lsk0;->t:[LLk0;

    aget-object v2, v2, v1

    iget-object v2, v2, LLk0;->d:Lpk0;

    const/4 v3, 0x1

    iput-boolean v3, v2, Lpk0;->l:Z

    add-int/lit8 v1, v1, 0x1

    goto :goto_13

    :cond_1c
    iget-object v1, v0, Lsk0;->t:[LLk0;

    array-length v2, v1

    move v13, v4

    :goto_14
    if-ge v13, v2, :cond_1e

    aget-object v3, v1, v13

    iget-boolean v4, v3, LLk0;->D:Z

    if-nez v4, :cond_1d

    new-instance v4, LpQ0;

    invoke-direct {v4}, LpQ0;-><init>()V

    iget-wide v5, v3, LLk0;->P:J

    iput-wide v5, v4, LpQ0;->a:J

    new-instance v5, LqQ0;

    invoke-direct {v5, v4}, LqQ0;-><init>(LpQ0;)V

    invoke-virtual {v3, v5}, LLk0;->o(LqQ0;)Z

    :cond_1d
    add-int/lit8 v13, v13, 0x1

    goto :goto_14

    :cond_1e
    iget-object v1, v0, Lsk0;->t:[LLk0;

    iput-object v1, v0, Lsk0;->u:[LLk0;

    return-void
.end method

.method public final m()LVc2;
    .locals 1

    iget-object v0, p0, Lsk0;->s:LVc2;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LVc2;

    return-object v0
.end method

.method public final o(LqQ0;)Z
    .locals 7

    iget-object v0, p0, Lsk0;->s:LVc2;

    if-nez v0, :cond_2

    iget-object p1, p0, Lsk0;->t:[LLk0;

    array-length v0, p1

    const/4 v1, 0x0

    move v2, v1

    :goto_0
    if-ge v2, v0, :cond_1

    aget-object v3, p1, v2

    iget-boolean v4, v3, LLk0;->D:Z

    if-nez v4, :cond_0

    new-instance v4, LpQ0;

    invoke-direct {v4}, LpQ0;-><init>()V

    iget-wide v5, v3, LLk0;->P:J

    iput-wide v5, v4, LpQ0;->a:J

    new-instance v5, LqQ0;

    invoke-direct {v5, v4}, LqQ0;-><init>(LpQ0;)V

    invoke-virtual {v3, v5}, LLk0;->o(LqQ0;)Z

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    return v1

    :cond_2
    iget-object v0, p0, Lsk0;->w:LrC;

    invoke-virtual {v0, p1}, LrC;->o(LqQ0;)Z

    move-result p1

    return p1
.end method

.method public final p()J
    .locals 2

    iget-object v0, p0, Lsk0;->w:LrC;

    invoke-virtual {v0}, LrC;->p()J

    move-result-wide v0

    return-wide v0
.end method

.method public final r(JZ)V
    .locals 9

    iget-object v0, p0, Lsk0;->u:[LLk0;

    array-length v1, v0

    const/4 v2, 0x0

    move v3, v2

    :goto_0
    if-ge v3, v1, :cond_2

    aget-object v4, v0, v3

    iget-boolean v5, v4, LLk0;->C:Z

    if-eqz v5, :cond_1

    invoke-virtual {v4}, LLk0;->B()Z

    move-result v5

    if-eqz v5, :cond_0

    goto :goto_2

    :cond_0
    iget-object v5, v4, LLk0;->v:[LKk0;

    array-length v5, v5

    move v6, v2

    :goto_1
    if-ge v6, v5, :cond_1

    iget-object v7, v4, LLk0;->v:[LKk0;

    aget-object v7, v7, v6

    iget-object v8, v4, LLk0;->N:[Z

    aget-boolean v8, v8, v6

    invoke-virtual {v7, p1, p2, p3, v8}, LnL1;->f(JZZ)V

    add-int/lit8 v6, v6, 0x1

    goto :goto_1

    :cond_1
    :goto_2
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_2
    return-void
.end method

.method public final t(J)V
    .locals 1

    iget-object v0, p0, Lsk0;->w:LrC;

    invoke-virtual {v0, p1, p2}, LrC;->t(J)V

    return-void
.end method
