.class public final LLk0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LcQ0;
.implements LhQ0;
.implements LtQ1;
.implements Lr50;
.implements LmL1;


# static fields
.field public static final Y:Ljava/util/Set;


# instance fields
.field public A:I

.field public B:I

.field public C:Z

.field public D:Z

.field public E:I

.field public F:Landroidx/media3/common/Format;

.field public G:Landroidx/media3/common/Format;

.field public H:Z

.field public I:LVc2;

.field public J:Ljava/util/Set;

.field public K:[I

.field public L:I

.field public M:Z

.field public N:[Z

.field public O:[Z

.field public P:J

.field public Q:J

.field public R:Z

.field public S:Z

.field public T:Z

.field public U:Z

.field public V:J

.field public W:Landroidx/media3/common/DrmInitData;

.field public X:Lrk0;

.field public final a:Ljava/lang/String;

.field public final b:I

.field public final c:LK71;

.field public final d:Lpk0;

.field public final e:LQM;

.field public final f:Landroidx/media3/common/Format;

.field public final g:LvX;

.field public final h:LrX;

.field public final i:LXO;

.field public final j:LHS;

.field public final k:LwY0;

.field public final l:I

.field public final m:LiV1;

.field public final n:Ljava/util/ArrayList;

.field public final o:Ljava/util/List;

.field public final p:LIk0;

.field public final q:LIk0;

.field public final r:Landroid/os/Handler;

.field public final s:Ljava/util/ArrayList;

.field public final t:Ljava/util/Map;

.field public u:Lzw;

.field public v:[LKk0;

.field public w:[I

.field public final x:Ljava/util/HashSet;

.field public final y:Landroid/util/SparseIntArray;

.field public z:LJk0;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, Ljava/util/HashSet;

    const/4 v1, 0x1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const/4 v2, 0x2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    const/4 v3, 0x5

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    filled-new-array {v1, v2, v3}, [Ljava/lang/Integer;

    move-result-object v1

    invoke-static {v1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    invoke-static {v0}, Ljava/util/Collections;->unmodifiableSet(Ljava/util/Set;)Ljava/util/Set;

    move-result-object v0

    sput-object v0, LLk0;->Y:Ljava/util/Set;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;ILK71;Lpk0;Ljava/util/Map;LQM;JLandroidx/media3/common/Format;LvX;LrX;LXO;LwY0;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LLk0;->a:Ljava/lang/String;

    iput p2, p0, LLk0;->b:I

    iput-object p3, p0, LLk0;->c:LK71;

    iput-object p4, p0, LLk0;->d:Lpk0;

    iput-object p5, p0, LLk0;->t:Ljava/util/Map;

    iput-object p6, p0, LLk0;->e:LQM;

    iput-object p9, p0, LLk0;->f:Landroidx/media3/common/Format;

    iput-object p10, p0, LLk0;->g:LvX;

    iput-object p11, p0, LLk0;->h:LrX;

    iput-object p12, p0, LLk0;->i:LXO;

    iput-object p13, p0, LLk0;->k:LwY0;

    iput p14, p0, LLk0;->l:I

    new-instance p1, LHS;

    const-string p2, "Loader:HlsSampleStreamWrapper"

    invoke-direct {p1, p2}, LHS;-><init>(Ljava/lang/String;)V

    iput-object p1, p0, LLk0;->j:LHS;

    new-instance p1, LiV1;

    const/4 p2, 0x4

    invoke-direct {p1, p2}, LiV1;-><init>(I)V

    const/4 p2, 0x0

    iput-object p2, p1, LiV1;->c:Ljava/lang/Object;

    const/4 p3, 0x0

    iput-boolean p3, p1, LiV1;->b:Z

    iput-object p2, p1, LiV1;->d:Ljava/lang/Object;

    iput-object p1, p0, LLk0;->m:LiV1;

    new-array p1, p3, [I

    iput-object p1, p0, LLk0;->w:[I

    new-instance p1, Ljava/util/HashSet;

    sget-object p2, LLk0;->Y:Ljava/util/Set;

    invoke-interface {p2}, Ljava/util/Set;->size()I

    move-result p4

    invoke-direct {p1, p4}, Ljava/util/HashSet;-><init>(I)V

    iput-object p1, p0, LLk0;->x:Ljava/util/HashSet;

    new-instance p1, Landroid/util/SparseIntArray;

    invoke-interface {p2}, Ljava/util/Set;->size()I

    move-result p2

    invoke-direct {p1, p2}, Landroid/util/SparseIntArray;-><init>(I)V

    iput-object p1, p0, LLk0;->y:Landroid/util/SparseIntArray;

    new-array p1, p3, [LKk0;

    iput-object p1, p0, LLk0;->v:[LKk0;

    new-array p1, p3, [Z

    iput-object p1, p0, LLk0;->O:[Z

    new-array p1, p3, [Z

    iput-object p1, p0, LLk0;->N:[Z

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, LLk0;->n:Ljava/util/ArrayList;

    invoke-static {p1}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object p1

    iput-object p1, p0, LLk0;->o:Ljava/util/List;

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, LLk0;->s:Ljava/util/ArrayList;

    new-instance p1, LIk0;

    const/4 p2, 0x0

    invoke-direct {p1, p0, p2}, LIk0;-><init>(LLk0;I)V

    iput-object p1, p0, LLk0;->p:LIk0;

    new-instance p1, LIk0;

    const/4 p2, 0x1

    invoke-direct {p1, p0, p2}, LIk0;-><init>(LLk0;I)V

    iput-object p1, p0, LLk0;->q:LIk0;

    invoke-static {}, Landroidx/media3/common/util/Util;->createHandlerForCurrentLooper()Landroid/os/Handler;

    move-result-object p1

    iput-object p1, p0, LLk0;->r:Landroid/os/Handler;

    iput-wide p7, p0, LLk0;->P:J

    iput-wide p7, p0, LLk0;->Q:J

    return-void
.end method

.method public static A(I)I
    .locals 3

    const/4 v0, 0x2

    const/4 v1, 0x1

    if-eq p0, v1, :cond_2

    const/4 v2, 0x3

    if-eq p0, v0, :cond_1

    if-eq p0, v2, :cond_0

    const/4 p0, 0x0

    return p0

    :cond_0
    return v1

    :cond_1
    return v2

    :cond_2
    return v0
.end method

.method public static v(II)LeU;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Unmapped track with id "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p0, " of type "

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    const-string p1, "HlsSampleStreamWrapper"

    invoke-static {p1, p0}, Landroidx/media3/common/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)V

    new-instance p0, LeU;

    invoke-direct {p0}, LeU;-><init>()V

    return-object p0
.end method

.method public static x(Landroidx/media3/common/Format;Landroidx/media3/common/Format;Z)Landroidx/media3/common/Format;
    .locals 7

    if-nez p0, :cond_0

    return-object p1

    :cond_0
    iget-object v0, p1, Landroidx/media3/common/Format;->sampleMimeType:Ljava/lang/String;

    invoke-static {v0}, Landroidx/media3/common/MimeTypes;->getTrackType(Ljava/lang/String;)I

    move-result v0

    iget-object v1, p0, Landroidx/media3/common/Format;->codecs:Ljava/lang/String;

    invoke-static {v1, v0}, Landroidx/media3/common/util/Util;->getCodecCountOfType(Ljava/lang/String;I)I

    move-result v1

    const/4 v2, 0x1

    if-ne v1, v2, :cond_1

    iget-object v1, p0, Landroidx/media3/common/Format;->codecs:Ljava/lang/String;

    invoke-static {v1, v0}, Landroidx/media3/common/util/Util;->getCodecsOfType(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Landroidx/media3/common/MimeTypes;->getMediaMimeType(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    goto :goto_0

    :cond_1
    iget-object v1, p0, Landroidx/media3/common/Format;->codecs:Ljava/lang/String;

    iget-object v3, p1, Landroidx/media3/common/Format;->sampleMimeType:Ljava/lang/String;

    invoke-static {v1, v3}, Landroidx/media3/common/MimeTypes;->getCodecsCorrespondingToMimeType(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v3, p1, Landroidx/media3/common/Format;->sampleMimeType:Ljava/lang/String;

    :goto_0
    invoke-virtual {p1}, Landroidx/media3/common/Format;->buildUpon()Landroidx/media3/common/Format$Builder;

    move-result-object v4

    iget-object v5, p0, Landroidx/media3/common/Format;->id:Ljava/lang/String;

    invoke-virtual {v4, v5}, Landroidx/media3/common/Format$Builder;->setId(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v4

    iget-object v5, p0, Landroidx/media3/common/Format;->label:Ljava/lang/String;

    invoke-virtual {v4, v5}, Landroidx/media3/common/Format$Builder;->setLabel(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v4

    iget-object v5, p0, Landroidx/media3/common/Format;->labels:Ljava/util/List;

    invoke-virtual {v4, v5}, Landroidx/media3/common/Format$Builder;->setLabels(Ljava/util/List;)Landroidx/media3/common/Format$Builder;

    move-result-object v4

    iget-object v5, p0, Landroidx/media3/common/Format;->language:Ljava/lang/String;

    invoke-virtual {v4, v5}, Landroidx/media3/common/Format$Builder;->setLanguage(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v4

    iget v5, p0, Landroidx/media3/common/Format;->selectionFlags:I

    invoke-virtual {v4, v5}, Landroidx/media3/common/Format$Builder;->setSelectionFlags(I)Landroidx/media3/common/Format$Builder;

    move-result-object v4

    iget v5, p0, Landroidx/media3/common/Format;->roleFlags:I

    invoke-virtual {v4, v5}, Landroidx/media3/common/Format$Builder;->setRoleFlags(I)Landroidx/media3/common/Format$Builder;

    move-result-object v4

    const/4 v5, -0x1

    if-eqz p2, :cond_2

    iget v6, p0, Landroidx/media3/common/Format;->averageBitrate:I

    goto :goto_1

    :cond_2
    move v6, v5

    :goto_1
    invoke-virtual {v4, v6}, Landroidx/media3/common/Format$Builder;->setAverageBitrate(I)Landroidx/media3/common/Format$Builder;

    move-result-object v4

    if-eqz p2, :cond_3

    iget p2, p0, Landroidx/media3/common/Format;->peakBitrate:I

    goto :goto_2

    :cond_3
    move p2, v5

    :goto_2
    invoke-virtual {v4, p2}, Landroidx/media3/common/Format$Builder;->setPeakBitrate(I)Landroidx/media3/common/Format$Builder;

    move-result-object p2

    invoke-virtual {p2, v1}, Landroidx/media3/common/Format$Builder;->setCodecs(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object p2

    const/4 v1, 0x2

    if-ne v0, v1, :cond_4

    iget v1, p0, Landroidx/media3/common/Format;->width:I

    invoke-virtual {p2, v1}, Landroidx/media3/common/Format$Builder;->setWidth(I)Landroidx/media3/common/Format$Builder;

    move-result-object v1

    iget v4, p0, Landroidx/media3/common/Format;->height:I

    invoke-virtual {v1, v4}, Landroidx/media3/common/Format$Builder;->setHeight(I)Landroidx/media3/common/Format$Builder;

    move-result-object v1

    iget v4, p0, Landroidx/media3/common/Format;->frameRate:F

    invoke-virtual {v1, v4}, Landroidx/media3/common/Format$Builder;->setFrameRate(F)Landroidx/media3/common/Format$Builder;

    :cond_4
    if-eqz v3, :cond_5

    invoke-virtual {p2, v3}, Landroidx/media3/common/Format$Builder;->setSampleMimeType(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    :cond_5
    iget v1, p0, Landroidx/media3/common/Format;->channelCount:I

    if-eq v1, v5, :cond_6

    if-ne v0, v2, :cond_6

    invoke-virtual {p2, v1}, Landroidx/media3/common/Format$Builder;->setChannelCount(I)Landroidx/media3/common/Format$Builder;

    :cond_6
    iget-object p0, p0, Landroidx/media3/common/Format;->metadata:Landroidx/media3/common/Metadata;

    if-eqz p0, :cond_8

    iget-object p1, p1, Landroidx/media3/common/Format;->metadata:Landroidx/media3/common/Metadata;

    if-eqz p1, :cond_7

    invoke-virtual {p1, p0}, Landroidx/media3/common/Metadata;->copyWithAppendedEntriesFrom(Landroidx/media3/common/Metadata;)Landroidx/media3/common/Metadata;

    move-result-object p0

    :cond_7
    invoke-virtual {p2, p0}, Landroidx/media3/common/Format$Builder;->setMetadata(Landroidx/media3/common/Metadata;)Landroidx/media3/common/Format$Builder;

    :cond_8
    invoke-virtual {p2}, Landroidx/media3/common/Format$Builder;->build()Landroidx/media3/common/Format;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final B()Z
    .locals 4

    iget-wide v0, p0, LLk0;->Q:J

    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v0, v0, v2

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final C()V
    .locals 16

    move-object/from16 v0, p0

    iget-boolean v1, v0, LLk0;->H:Z

    if-nez v1, :cond_1a

    iget-object v1, v0, LLk0;->K:[I

    if-nez v1, :cond_1a

    iget-boolean v1, v0, LLk0;->C:Z

    if-nez v1, :cond_0

    goto/16 :goto_12

    :cond_0
    iget-object v1, v0, LLk0;->v:[LKk0;

    array-length v2, v1

    const/4 v3, 0x0

    move v4, v3

    :goto_0
    if-ge v4, v2, :cond_2

    aget-object v5, v1, v4

    invoke-virtual {v5}, LnL1;->o()Landroidx/media3/common/Format;

    move-result-object v5

    if-nez v5, :cond_1

    goto/16 :goto_12

    :cond_1
    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_2
    iget-object v1, v0, LLk0;->I:LVc2;

    const/4 v2, 0x3

    const/4 v4, -0x1

    if-eqz v1, :cond_a

    iget v1, v1, LVc2;->a:I

    new-array v5, v1, [I

    iput-object v5, v0, LLk0;->K:[I

    invoke-static {v5, v4}, Ljava/util/Arrays;->fill([II)V

    move v4, v3

    :goto_1
    if-ge v4, v1, :cond_9

    move v5, v3

    :goto_2
    iget-object v6, v0, LLk0;->v:[LKk0;

    array-length v7, v6

    if-ge v5, v7, :cond_8

    aget-object v6, v6, v5

    invoke-virtual {v6}, LnL1;->o()Landroidx/media3/common/Format;

    move-result-object v6

    invoke-static {v6}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Landroidx/media3/common/Format;

    iget-object v7, v0, LLk0;->I:LVc2;

    invoke-virtual {v7, v4}, LVc2;->a(I)Landroidx/media3/common/TrackGroup;

    move-result-object v7

    invoke-virtual {v7, v3}, Landroidx/media3/common/TrackGroup;->getFormat(I)Landroidx/media3/common/Format;

    move-result-object v7

    iget-object v8, v6, Landroidx/media3/common/Format;->sampleMimeType:Ljava/lang/String;

    iget-object v9, v7, Landroidx/media3/common/Format;->sampleMimeType:Ljava/lang/String;

    invoke-static {v8}, Landroidx/media3/common/MimeTypes;->getTrackType(Ljava/lang/String;)I

    move-result v10

    if-eq v10, v2, :cond_3

    invoke-static {v9}, Landroidx/media3/common/MimeTypes;->getTrackType(Ljava/lang/String;)I

    move-result v6

    if-ne v10, v6, :cond_7

    goto :goto_3

    :cond_3
    invoke-static {v8, v9}, Landroidx/media3/common/util/Util;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_4

    goto :goto_4

    :cond_4
    const-string v9, "application/cea-608"

    invoke-virtual {v9, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_5

    const-string v9, "application/cea-708"

    invoke-virtual {v9, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_6

    :cond_5
    iget v6, v6, Landroidx/media3/common/Format;->accessibilityChannel:I

    iget v7, v7, Landroidx/media3/common/Format;->accessibilityChannel:I

    if-ne v6, v7, :cond_7

    :cond_6
    :goto_3
    iget-object v6, v0, LLk0;->K:[I

    aput v5, v6, v4

    goto :goto_5

    :cond_7
    :goto_4
    add-int/lit8 v5, v5, 0x1

    goto :goto_2

    :cond_8
    :goto_5
    add-int/lit8 v4, v4, 0x1

    goto :goto_1

    :cond_9
    iget-object v1, v0, LLk0;->s:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_6
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1a

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LHk0;

    invoke-virtual {v2}, LHk0;->d()V

    goto :goto_6

    :cond_a
    iget-object v1, v0, LLk0;->v:[LKk0;

    array-length v1, v1

    const/4 v5, -0x2

    move v6, v3

    move v8, v4

    move v7, v5

    :goto_7
    const/4 v9, 0x1

    const/4 v10, 0x2

    if-ge v6, v1, :cond_10

    iget-object v11, v0, LLk0;->v:[LKk0;

    aget-object v11, v11, v6

    invoke-virtual {v11}, LnL1;->o()Landroidx/media3/common/Format;

    move-result-object v11

    invoke-static {v11}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Landroidx/media3/common/Format;

    iget-object v11, v11, Landroidx/media3/common/Format;->sampleMimeType:Ljava/lang/String;

    invoke-static {v11}, Landroidx/media3/common/MimeTypes;->isVideo(Ljava/lang/String;)Z

    move-result v12

    if-eqz v12, :cond_b

    move v9, v10

    goto :goto_8

    :cond_b
    invoke-static {v11}, Landroidx/media3/common/MimeTypes;->isAudio(Ljava/lang/String;)Z

    move-result v10

    if-eqz v10, :cond_c

    goto :goto_8

    :cond_c
    invoke-static {v11}, Landroidx/media3/common/MimeTypes;->isText(Ljava/lang/String;)Z

    move-result v9

    if-eqz v9, :cond_d

    move v9, v2

    goto :goto_8

    :cond_d
    move v9, v5

    :goto_8
    invoke-static {v9}, LLk0;->A(I)I

    move-result v10

    invoke-static {v7}, LLk0;->A(I)I

    move-result v11

    if-le v10, v11, :cond_e

    move v8, v6

    move v7, v9

    goto :goto_9

    :cond_e
    if-ne v9, v7, :cond_f

    if-eq v8, v4, :cond_f

    move v8, v4

    :cond_f
    :goto_9
    add-int/lit8 v6, v6, 0x1

    goto :goto_7

    :cond_10
    iget-object v2, v0, LLk0;->d:Lpk0;

    iget-object v2, v2, Lpk0;->h:Landroidx/media3/common/TrackGroup;

    iget v5, v2, Landroidx/media3/common/TrackGroup;->length:I

    iput v4, v0, LLk0;->L:I

    new-array v4, v1, [I

    iput-object v4, v0, LLk0;->K:[I

    move v4, v3

    :goto_a
    if-ge v4, v1, :cond_11

    iget-object v6, v0, LLk0;->K:[I

    aput v4, v6, v4

    add-int/lit8 v4, v4, 0x1

    goto :goto_a

    :cond_11
    new-array v4, v1, [Landroidx/media3/common/TrackGroup;

    move v6, v3

    :goto_b
    if-ge v6, v1, :cond_18

    iget-object v11, v0, LLk0;->v:[LKk0;

    aget-object v11, v11, v6

    invoke-virtual {v11}, LnL1;->o()Landroidx/media3/common/Format;

    move-result-object v11

    invoke-static {v11}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Landroidx/media3/common/Format;

    iget-object v12, v0, LLk0;->a:Ljava/lang/String;

    iget-object v13, v0, LLk0;->f:Landroidx/media3/common/Format;

    if-ne v6, v8, :cond_15

    new-array v14, v5, [Landroidx/media3/common/Format;

    move v15, v3

    :goto_c
    if-ge v15, v5, :cond_14

    invoke-virtual {v2, v15}, Landroidx/media3/common/TrackGroup;->getFormat(I)Landroidx/media3/common/Format;

    move-result-object v3

    if-ne v7, v9, :cond_12

    if-eqz v13, :cond_12

    invoke-virtual {v3, v13}, Landroidx/media3/common/Format;->withManifestFormatInfo(Landroidx/media3/common/Format;)Landroidx/media3/common/Format;

    move-result-object v3

    :cond_12
    if-ne v5, v9, :cond_13

    invoke-virtual {v11, v3}, Landroidx/media3/common/Format;->withManifestFormatInfo(Landroidx/media3/common/Format;)Landroidx/media3/common/Format;

    move-result-object v3

    goto :goto_d

    :cond_13
    invoke-static {v3, v11, v9}, LLk0;->x(Landroidx/media3/common/Format;Landroidx/media3/common/Format;Z)Landroidx/media3/common/Format;

    move-result-object v3

    :goto_d
    aput-object v3, v14, v15

    add-int/lit8 v15, v15, 0x1

    const/4 v3, 0x0

    goto :goto_c

    :cond_14
    new-instance v3, Landroidx/media3/common/TrackGroup;

    invoke-direct {v3, v12, v14}, Landroidx/media3/common/TrackGroup;-><init>(Ljava/lang/String;[Landroidx/media3/common/Format;)V

    aput-object v3, v4, v6

    iput v6, v0, LLk0;->L:I

    const/4 v14, 0x0

    goto :goto_10

    :cond_15
    if-ne v7, v10, :cond_16

    iget-object v3, v11, Landroidx/media3/common/Format;->sampleMimeType:Ljava/lang/String;

    invoke-static {v3}, Landroidx/media3/common/MimeTypes;->isAudio(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_16

    goto :goto_e

    :cond_16
    const/4 v13, 0x0

    :goto_e
    const-string v3, ":muxed:"

    invoke-static {v12, v3}, LMm1;->w(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    if-ge v6, v8, :cond_17

    move v12, v6

    goto :goto_f

    :cond_17
    add-int/lit8 v12, v6, -0x1

    :goto_f
    invoke-virtual {v3, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    new-instance v12, Landroidx/media3/common/TrackGroup;

    const/4 v14, 0x0

    invoke-static {v13, v11, v14}, LLk0;->x(Landroidx/media3/common/Format;Landroidx/media3/common/Format;Z)Landroidx/media3/common/Format;

    move-result-object v11

    filled-new-array {v11}, [Landroidx/media3/common/Format;

    move-result-object v11

    invoke-direct {v12, v3, v11}, Landroidx/media3/common/TrackGroup;-><init>(Ljava/lang/String;[Landroidx/media3/common/Format;)V

    aput-object v12, v4, v6

    :goto_10
    add-int/lit8 v6, v6, 0x1

    move v3, v14

    goto :goto_b

    :cond_18
    move v14, v3

    invoke-virtual {v0, v4}, LLk0;->w([Landroidx/media3/common/TrackGroup;)LVc2;

    move-result-object v1

    iput-object v1, v0, LLk0;->I:LVc2;

    iget-object v1, v0, LLk0;->J:Ljava/util/Set;

    if-nez v1, :cond_19

    move v3, v9

    goto :goto_11

    :cond_19
    move v3, v14

    :goto_11
    invoke-static {v3}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    sget-object v1, Ljava/util/Collections;->EMPTY_SET:Ljava/util/Set;

    iput-object v1, v0, LLk0;->J:Ljava/util/Set;

    iput-boolean v9, v0, LLk0;->D:Z

    iget-object v1, v0, LLk0;->c:LK71;

    invoke-virtual {v1}, LK71;->u()V

    :cond_1a
    :goto_12
    return-void
.end method

.method public final D()V
    .locals 4

    iget-object v0, p0, LLk0;->j:LHS;

    iget-object v1, v0, LHS;->c:Ljava/lang/Object;

    check-cast v1, Ljava/io/IOException;

    if-nez v1, :cond_8

    iget-object v0, v0, LHS;->b:Ljava/lang/Object;

    check-cast v0, LdQ0;

    if-eqz v0, :cond_1

    iget v1, v0, LdQ0;->a:I

    iget-object v2, v0, LdQ0;->e:Ljava/io/IOException;

    if-eqz v2, :cond_1

    iget v0, v0, LdQ0;->f:I

    if-gt v0, v1, :cond_0

    goto :goto_0

    :cond_0
    throw v2

    :cond_1
    :goto_0
    iget-object v0, p0, LLk0;->d:Lpk0;

    iget-object v1, v0, Lpk0;->n:Landroidx/media3/exoplayer/source/BehindLiveWindowException;

    if-nez v1, :cond_7

    iget-object v1, v0, Lpk0;->o:Landroid/net/Uri;

    if-eqz v1, :cond_6

    iget-boolean v2, v0, Lpk0;->s:Z

    if-eqz v2, :cond_6

    iget-object v0, v0, Lpk0;->g:LxO;

    iget-object v0, v0, LxO;->d:Ljava/util/HashMap;

    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LwO;

    iget-object v1, v0, LwO;->b:LHS;

    iget-object v2, v1, LHS;->c:Ljava/lang/Object;

    check-cast v2, Ljava/io/IOException;

    if-nez v2, :cond_5

    iget-object v1, v1, LHS;->b:Ljava/lang/Object;

    check-cast v1, LdQ0;

    if-eqz v1, :cond_3

    iget v2, v1, LdQ0;->a:I

    iget-object v3, v1, LdQ0;->e:Ljava/io/IOException;

    if-eqz v3, :cond_3

    iget v1, v1, LdQ0;->f:I

    if-gt v1, v2, :cond_2

    goto :goto_1

    :cond_2
    throw v3

    :cond_3
    :goto_1
    iget-object v0, v0, LwO;->j:Ljava/io/IOException;

    if-nez v0, :cond_4

    goto :goto_2

    :cond_4
    throw v0

    :cond_5
    throw v2

    :cond_6
    :goto_2
    return-void

    :cond_7
    throw v1

    :cond_8
    throw v1
.end method

.method public final varargs E([Landroidx/media3/common/TrackGroup;[I)V
    .locals 5

    invoke-virtual {p0, p1}, LLk0;->w([Landroidx/media3/common/TrackGroup;)LVc2;

    move-result-object p1

    iput-object p1, p0, LLk0;->I:LVc2;

    new-instance p1, Ljava/util/HashSet;

    invoke-direct {p1}, Ljava/util/HashSet;-><init>()V

    iput-object p1, p0, LLk0;->J:Ljava/util/Set;

    array-length p1, p2

    const/4 v0, 0x0

    move v1, v0

    :goto_0
    if-ge v1, p1, :cond_0

    aget v2, p2, v1

    iget-object v3, p0, LLk0;->J:Ljava/util/Set;

    iget-object v4, p0, LLk0;->I:LVc2;

    invoke-virtual {v4, v2}, LVc2;->a(I)Landroidx/media3/common/TrackGroup;

    move-result-object v2

    invoke-interface {v3, v2}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    iput v0, p0, LLk0;->L:I

    new-instance p1, LPP;

    const/16 p2, 0x11

    iget-object v0, p0, LLk0;->c:LK71;

    invoke-direct {p1, v0, p2}, LPP;-><init>(Ljava/lang/Object;I)V

    iget-object p2, p0, LLk0;->r:Landroid/os/Handler;

    invoke-virtual {p2, p1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    const/4 p1, 0x1

    iput-boolean p1, p0, LLk0;->D:Z

    return-void
.end method

.method public final F()V
    .locals 6

    iget-object v0, p0, LLk0;->v:[LKk0;

    array-length v1, v0

    const/4 v2, 0x0

    move v3, v2

    :goto_0
    if-ge v3, v1, :cond_0

    aget-object v4, v0, v3

    iget-boolean v5, p0, LLk0;->R:Z

    invoke-virtual {v4, v5}, LnL1;->u(Z)V

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_0
    iput-boolean v2, p0, LLk0;->R:Z

    return-void
.end method

.method public final G(JZ)Z
    .locals 8

    iput-wide p1, p0, LLk0;->P:J

    invoke-virtual {p0}, LLk0;->B()Z

    move-result v0

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    iput-wide p1, p0, LLk0;->Q:J

    return v1

    :cond_0
    iget-object v0, p0, LLk0;->d:Lpk0;

    iget-boolean v0, v0, Lpk0;->p:Z

    const/4 v2, 0x0

    iget-object v3, p0, LLk0;->n:Ljava/util/ArrayList;

    const/4 v4, 0x0

    if-eqz v0, :cond_2

    move v0, v4

    :goto_0
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v5

    if-ge v0, v5, :cond_2

    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lrk0;

    iget-wide v6, v5, Lzw;->g:J

    cmp-long v6, v6, p1

    if-nez v6, :cond_1

    goto :goto_1

    :cond_1
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_2
    move-object v5, v2

    :goto_1
    iget-boolean v0, p0, LLk0;->C:Z

    if-eqz v0, :cond_7

    if-nez p3, :cond_7

    iget-object p3, p0, LLk0;->v:[LKk0;

    array-length p3, p3

    move v0, v4

    :goto_2
    if-ge v0, p3, :cond_6

    iget-object v6, p0, LLk0;->v:[LKk0;

    aget-object v6, v6, v0

    if-eqz v5, :cond_3

    invoke-virtual {v5, v0}, Lrk0;->d(I)I

    move-result v7

    invoke-virtual {v6, v7}, LnL1;->v(I)Z

    move-result v6

    goto :goto_3

    :cond_3
    invoke-virtual {v6, p1, p2, v4}, LnL1;->w(JZ)Z

    move-result v6

    :goto_3
    if-nez v6, :cond_5

    iget-object v6, p0, LLk0;->O:[Z

    aget-boolean v6, v6, v0

    if-nez v6, :cond_4

    iget-boolean v6, p0, LLk0;->M:Z

    if-nez v6, :cond_5

    :cond_4
    move p3, v4

    goto :goto_4

    :cond_5
    add-int/lit8 v0, v0, 0x1

    goto :goto_2

    :cond_6
    move p3, v1

    :goto_4
    if-eqz p3, :cond_7

    return v4

    :cond_7
    iput-wide p1, p0, LLk0;->Q:J

    iput-boolean v4, p0, LLk0;->T:Z

    invoke-virtual {v3}, Ljava/util/ArrayList;->clear()V

    iget-object p1, p0, LLk0;->j:LHS;

    invoke-virtual {p1}, LHS;->I()Z

    move-result p2

    if-eqz p2, :cond_9

    iget-boolean p2, p0, LLk0;->C:Z

    if-eqz p2, :cond_8

    iget-object p2, p0, LLk0;->v:[LKk0;

    array-length p3, p2

    :goto_5
    if-ge v4, p3, :cond_8

    aget-object v0, p2, v4

    invoke-virtual {v0}, LnL1;->g()V

    add-int/lit8 v4, v4, 0x1

    goto :goto_5

    :cond_8
    invoke-virtual {p1}, LHS;->s()V

    return v1

    :cond_9
    iput-object v2, p1, LHS;->c:Ljava/lang/Object;

    invoke-virtual {p0}, LLk0;->F()V

    return v1
.end method

.method public final a(LeQ0;JJZ)V
    .locals 12

    check-cast p1, Lzw;

    const/4 v0, 0x0

    iput-object v0, p0, LLk0;->u:Lzw;

    new-instance v2, LYP0;

    iget-wide v0, p1, Lzw;->a:J

    iget-object v0, p1, Lzw;->i:LI02;

    iget-object v0, v0, LI02;->c:Landroid/net/Uri;

    move-wide/from16 v0, p4

    invoke-direct {v2, v0, v1}, LYP0;-><init>(J)V

    iget-object v0, p0, LLk0;->i:LXO;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v3, p1, Lzw;->c:I

    iget-object v5, p1, Lzw;->d:Landroidx/media3/common/Format;

    iget v6, p1, Lzw;->e:I

    iget-object v7, p1, Lzw;->f:Ljava/lang/Object;

    iget-wide v8, p1, Lzw;->g:J

    iget-wide v10, p1, Lzw;->h:J

    iget-object v1, p0, LLk0;->k:LwY0;

    iget v4, p0, LLk0;->b:I

    invoke-virtual/range {v1 .. v11}, LwY0;->b(LYP0;IILandroidx/media3/common/Format;ILjava/lang/Object;JJ)V

    if-nez p6, :cond_2

    invoke-virtual {p0}, LLk0;->B()Z

    move-result p1

    if-nez p1, :cond_0

    iget p1, p0, LLk0;->E:I

    if-nez p1, :cond_1

    :cond_0
    invoke-virtual {p0}, LLk0;->F()V

    :cond_1
    iget p1, p0, LLk0;->E:I

    if-lez p1, :cond_2

    iget-object p1, p0, LLk0;->c:LK71;

    invoke-virtual {p1, p0}, LK71;->onContinueLoadingRequested(LtQ1;)V

    :cond_2
    return-void
.end method

.method public final c()J
    .locals 2

    invoke-virtual {p0}, LLk0;->B()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-wide v0, p0, LLk0;->Q:J

    return-wide v0

    :cond_0
    iget-boolean v0, p0, LLk0;->T:Z

    if-eqz v0, :cond_1

    const-wide/high16 v0, -0x8000000000000000L

    return-wide v0

    :cond_1
    invoke-virtual {p0}, LLk0;->z()Lrk0;

    move-result-object v0

    iget-wide v0, v0, Lzw;->h:J

    return-wide v0
.end method

.method public final e(LeQ0;JJ)V
    .locals 12

    check-cast p1, Lzw;

    const/4 v0, 0x0

    iput-object v0, p0, LLk0;->u:Lzw;

    instance-of v0, p1, Llk0;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Llk0;

    iget-object v1, v0, Llk0;->j:[B

    iget-object v2, p0, LLk0;->d:Lpk0;

    iput-object v1, v2, Lpk0;->m:[B

    iget-object v1, v2, Lpk0;->j:Lty2;

    iget-object v2, v0, Lzw;->b:LSJ;

    iget-object v2, v2, LSJ;->a:Landroid/net/Uri;

    iget-object v0, v0, Llk0;->l:[B

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [B

    iget-object v1, v1, Lty2;->a:Ljava/lang/Object;

    check-cast v1, Lre0;

    invoke-static {v2}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/net/Uri;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [B

    invoke-virtual {v1, v2, v0}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [B

    :cond_0
    new-instance v2, LYP0;

    iget-wide v0, p1, Lzw;->a:J

    iget-object v0, p1, Lzw;->i:LI02;

    iget-object v0, v0, LI02;->c:Landroid/net/Uri;

    move-wide/from16 v0, p4

    invoke-direct {v2, v0, v1}, LYP0;-><init>(J)V

    iget-object v0, p0, LLk0;->i:LXO;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v3, p1, Lzw;->c:I

    iget-object v5, p1, Lzw;->d:Landroidx/media3/common/Format;

    iget v6, p1, Lzw;->e:I

    iget-object v7, p1, Lzw;->f:Ljava/lang/Object;

    iget-wide v8, p1, Lzw;->g:J

    iget-wide v10, p1, Lzw;->h:J

    iget-object v1, p0, LLk0;->k:LwY0;

    iget v4, p0, LLk0;->b:I

    invoke-virtual/range {v1 .. v11}, LwY0;->d(LYP0;IILandroidx/media3/common/Format;ILjava/lang/Object;JJ)V

    iget-boolean p1, p0, LLk0;->D:Z

    if-nez p1, :cond_1

    new-instance p1, LpQ0;

    invoke-direct {p1}, LpQ0;-><init>()V

    iget-wide v0, p0, LLk0;->P:J

    iput-wide v0, p1, LpQ0;->a:J

    new-instance v0, LqQ0;

    invoke-direct {v0, p1}, LqQ0;-><init>(LpQ0;)V

    invoke-virtual {p0, v0}, LLk0;->o(LqQ0;)Z

    return-void

    :cond_1
    iget-object p1, p0, LLk0;->c:LK71;

    invoke-virtual {p1, p0}, LK71;->onContinueLoadingRequested(LtQ1;)V

    return-void
.end method

.method public final h(LVO1;)V
    .locals 0

    return-void
.end method

.method public final i()V
    .locals 6

    iget-object v0, p0, LLk0;->v:[LKk0;

    array-length v1, v0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_1

    aget-object v3, v0, v2

    const/4 v4, 0x1

    invoke-virtual {v3, v4}, LnL1;->u(Z)V

    iget-object v4, v3, LnL1;->h:LoX;

    if-eqz v4, :cond_0

    iget-object v5, v3, LnL1;->e:LrX;

    invoke-interface {v4, v5}, LoX;->d(LrX;)V

    const/4 v4, 0x0

    iput-object v4, v3, LnL1;->h:LoX;

    iput-object v4, v3, LnL1;->g:Landroidx/media3/common/Format;

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    return-void
.end method

.method public final isLoading()Z
    .locals 1

    iget-object v0, p0, LLk0;->j:LHS;

    invoke-virtual {v0}, LHS;->I()Z

    move-result v0

    return v0
.end method

.method public final k()V
    .locals 2

    const/4 v0, 0x1

    iput-boolean v0, p0, LLk0;->U:Z

    iget-object v0, p0, LLk0;->r:Landroid/os/Handler;

    iget-object v1, p0, LLk0;->q:LIk0;

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public final n(II)LYc2;
    .locals 10

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    sget-object v1, LLk0;->Y:Ljava/util/Set;

    invoke-interface {v1, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    const/4 v2, 0x0

    iget-object v3, p0, LLk0;->x:Ljava/util/HashSet;

    iget-object v4, p0, LLk0;->y:Landroid/util/SparseIntArray;

    const/4 v5, 0x0

    if-eqz v0, :cond_3

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {v1, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkArgument(Z)V

    const/4 v0, -0x1

    invoke-virtual {v4, p2, v0}, Landroid/util/SparseIntArray;->get(II)I

    move-result v1

    if-ne v1, v0, :cond_0

    goto :goto_1

    :cond_0
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v3, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, LLk0;->w:[I

    aput p1, v0, v1

    :cond_1
    iget-object v0, p0, LLk0;->w:[I

    aget v0, v0, v1

    if-ne v0, p1, :cond_2

    iget-object v0, p0, LLk0;->v:[LKk0;

    aget-object v5, v0, v1

    goto :goto_1

    :cond_2
    invoke-static {p1, p2}, LLk0;->v(II)LeU;

    move-result-object v5

    goto :goto_1

    :cond_3
    move v0, v2

    :goto_0
    iget-object v1, p0, LLk0;->v:[LKk0;

    array-length v6, v1

    if-ge v0, v6, :cond_5

    iget-object v6, p0, LLk0;->w:[I

    aget v6, v6, v0

    if-ne v6, p1, :cond_4

    aget-object v5, v1, v0

    goto :goto_1

    :cond_4
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_5
    :goto_1
    if-nez v5, :cond_d

    iget-boolean v0, p0, LLk0;->U:Z

    if-eqz v0, :cond_6

    invoke-static {p1, p2}, LLk0;->v(II)LeU;

    move-result-object p1

    return-object p1

    :cond_6
    iget-object v0, p0, LLk0;->v:[LKk0;

    array-length v0, v0

    const/4 v1, 0x1

    if-eq p2, v1, :cond_7

    const/4 v5, 0x2

    if-ne p2, v5, :cond_8

    :cond_7
    move v2, v1

    :cond_8
    new-instance v5, LKk0;

    iget-object v6, p0, LLk0;->h:LrX;

    iget-object v7, p0, LLk0;->t:Ljava/util/Map;

    iget-object v8, p0, LLk0;->e:LQM;

    iget-object v9, p0, LLk0;->g:LvX;

    invoke-direct {v5, v8, v9, v6, v7}, LKk0;-><init>(LQM;LvX;LrX;Ljava/util/Map;)V

    iget-wide v6, p0, LLk0;->P:J

    iput-wide v6, v5, LnL1;->t:J

    if-eqz v2, :cond_9

    iget-object v6, p0, LLk0;->W:Landroidx/media3/common/DrmInitData;

    iput-object v6, v5, LKk0;->I:Landroidx/media3/common/DrmInitData;

    iput-boolean v1, v5, LnL1;->z:Z

    :cond_9
    iget-wide v6, p0, LLk0;->V:J

    iget-wide v8, v5, LnL1;->F:J

    cmp-long v8, v8, v6

    if-eqz v8, :cond_a

    iput-wide v6, v5, LnL1;->F:J

    iput-boolean v1, v5, LnL1;->z:Z

    :cond_a
    iget-object v1, p0, LLk0;->X:Lrk0;

    if-eqz v1, :cond_b

    iget v1, v1, Lrk0;->k:I

    int-to-long v6, v1

    iput-wide v6, v5, LnL1;->C:J

    :cond_b
    iput-object p0, v5, LnL1;->f:Ljava/lang/Object;

    iget-object v1, p0, LLk0;->w:[I

    add-int/lit8 v6, v0, 0x1

    invoke-static {v1, v6}, Ljava/util/Arrays;->copyOf([II)[I

    move-result-object v1

    iput-object v1, p0, LLk0;->w:[I

    aput p1, v1, v0

    iget-object p1, p0, LLk0;->v:[LKk0;

    invoke-static {p1, v5}, Landroidx/media3/common/util/Util;->nullSafeArrayAppend([Ljava/lang/Object;Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p1

    check-cast p1, [LKk0;

    iput-object p1, p0, LLk0;->v:[LKk0;

    iget-object p1, p0, LLk0;->O:[Z

    invoke-static {p1, v6}, Ljava/util/Arrays;->copyOf([ZI)[Z

    move-result-object p1

    iput-object p1, p0, LLk0;->O:[Z

    aput-boolean v2, p1, v0

    iget-boolean p1, p0, LLk0;->M:Z

    or-int/2addr p1, v2

    iput-boolean p1, p0, LLk0;->M:Z

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-virtual {v3, p1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    invoke-virtual {v4, p2, v0}, Landroid/util/SparseIntArray;->append(II)V

    invoke-static {p2}, LLk0;->A(I)I

    move-result p1

    iget v1, p0, LLk0;->A:I

    invoke-static {v1}, LLk0;->A(I)I

    move-result v1

    if-le p1, v1, :cond_c

    iput v0, p0, LLk0;->B:I

    iput p2, p0, LLk0;->A:I

    :cond_c
    iget-object p1, p0, LLk0;->N:[Z

    invoke-static {p1, v6}, Ljava/util/Arrays;->copyOf([ZI)[Z

    move-result-object p1

    iput-object p1, p0, LLk0;->N:[Z

    :cond_d
    const/4 p1, 0x5

    if-ne p2, p1, :cond_f

    iget-object p1, p0, LLk0;->z:LJk0;

    if-nez p1, :cond_e

    new-instance p1, LJk0;

    iget p2, p0, LLk0;->l:I

    invoke-direct {p1, v5, p2}, LJk0;-><init>(LYc2;I)V

    iput-object p1, p0, LLk0;->z:LJk0;

    :cond_e
    iget-object p1, p0, LLk0;->z:LJk0;

    return-object p1

    :cond_f
    return-object v5
.end method

.method public final o(LqQ0;)Z
    .locals 70

    move-object/from16 v0, p0

    iget-boolean v1, v0, LLk0;->T:Z

    const/4 v2, 0x0

    if-nez v1, :cond_3e

    iget-object v1, v0, LLk0;->j:LHS;

    invoke-virtual {v1}, LHS;->I()Z

    move-result v3

    if-nez v3, :cond_3e

    iget-object v3, v1, LHS;->c:Ljava/lang/Object;

    check-cast v3, Ljava/io/IOException;

    if-eqz v3, :cond_0

    return v2

    :cond_0
    invoke-virtual {v0}, LLk0;->B()Z

    move-result v3

    if-eqz v3, :cond_2

    sget-object v3, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iget-wide v4, v0, LLk0;->Q:J

    iget-object v6, v0, LLk0;->v:[LKk0;

    array-length v7, v6

    move v8, v2

    :goto_0
    if-ge v8, v7, :cond_1

    aget-object v9, v6, v8

    iget-wide v10, v0, LLk0;->Q:J

    iput-wide v10, v9, LnL1;->t:J

    add-int/lit8 v8, v8, 0x1

    goto :goto_0

    :cond_1
    :goto_1
    move-object v13, v3

    goto :goto_4

    :cond_2
    invoke-virtual {v0}, LLk0;->z()Lrk0;

    move-result-object v3

    iget-boolean v4, v3, Lrk0;->H:Z

    if-eqz v4, :cond_3

    iget-wide v3, v3, Lzw;->h:J

    :goto_2
    move-wide v4, v3

    goto :goto_3

    :cond_3
    iget-wide v4, v0, LLk0;->P:J

    iget-wide v6, v3, Lzw;->g:J

    invoke-static {v4, v5, v6, v7}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v3

    goto :goto_2

    :goto_3
    iget-object v3, v0, LLk0;->o:Ljava/util/List;

    goto :goto_1

    :goto_4
    iget-object v15, v0, LLk0;->m:LiV1;

    const/4 v3, 0x0

    iput-object v3, v15, LiV1;->c:Ljava/lang/Object;

    iput-boolean v2, v15, LiV1;->b:Z

    iput-object v3, v15, LiV1;->d:Ljava/lang/Object;

    iget-boolean v6, v0, LLk0;->D:Z

    if-nez v6, :cond_5

    invoke-interface {v13}, Ljava/util/List;->isEmpty()Z

    move-result v6

    if-nez v6, :cond_4

    goto :goto_6

    :cond_4
    move/from16 v16, v2

    :goto_5
    move-object/from16 v17, v3

    goto :goto_7

    :cond_5
    :goto_6
    const/16 v16, 0x1

    goto :goto_5

    :goto_7
    iget-object v3, v0, LLk0;->d:Lpk0;

    iget-object v6, v3, Lpk0;->j:Lty2;

    iget-object v8, v3, Lpk0;->e:[Landroid/net/Uri;

    iget-object v9, v3, Lpk0;->g:LxO;

    invoke-interface {v13}, Ljava/util/List;->isEmpty()Z

    move-result v10

    if-eqz v10, :cond_6

    move-object/from16 v10, v17

    goto :goto_8

    :cond_6
    invoke-static {v13}, LsC2;->C(Ljava/lang/Iterable;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lrk0;

    :goto_8
    if-nez v10, :cond_7

    const/4 v12, -0x1

    :goto_9
    move-object/from16 v14, p1

    move-object/from16 v19, v8

    goto :goto_a

    :cond_7
    iget-object v12, v3, Lpk0;->h:Landroidx/media3/common/TrackGroup;

    iget-object v14, v10, Lzw;->d:Landroidx/media3/common/Format;

    invoke-virtual {v12, v14}, Landroidx/media3/common/TrackGroup;->indexOf(Landroidx/media3/common/Format;)I

    move-result v12

    goto :goto_9

    :goto_a
    iget-wide v7, v14, LqQ0;->a:J

    sub-long v20, v4, v7

    move/from16 v22, v12

    iget-wide v11, v3, Lpk0;->r:J

    move-object/from16 v24, v3

    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v25, v11, v2

    if-eqz v25, :cond_8

    sub-long/2addr v11, v7

    goto :goto_b

    :cond_8
    move-wide v11, v2

    :goto_b
    move-wide/from16 v25, v2

    move-object/from16 v2, v24

    if-eqz v10, :cond_9

    iget-boolean v3, v2, Lpk0;->p:Z

    if-nez v3, :cond_9

    move-object/from16 v24, v15

    iget-wide v14, v10, Lzw;->h:J

    move-object v3, v6

    move-wide/from16 v27, v7

    iget-wide v6, v10, Lzw;->g:J

    sub-long/2addr v14, v6

    sub-long v6, v20, v14

    move-object/from16 v29, v9

    const-wide/16 v8, 0x0

    invoke-static {v8, v9, v6, v7}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v20

    cmp-long v6, v11, v25

    if-eqz v6, :cond_a

    sub-long/2addr v11, v14

    invoke-static {v8, v9, v11, v12}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v11

    goto :goto_c

    :cond_9
    move-object v3, v6

    move-wide/from16 v27, v7

    move-object/from16 v29, v9

    move-object/from16 v24, v15

    :cond_a
    :goto_c
    invoke-virtual {v2, v10, v4, v5}, Lpk0;->a(Lrk0;J)[LFX0;

    move-result-object v14

    iget-object v6, v2, Lpk0;->q:Ld40;

    move-wide v7, v4

    move-object v4, v10

    move-wide/from16 v9, v20

    move-wide/from16 v20, v7

    move-object/from16 p1, v3

    move/from16 v3, v22

    move-wide/from16 v7, v27

    move-object/from16 v15, v29

    const/4 v5, -0x1

    invoke-interface/range {v6 .. v14}, Ld40;->k(JJJLjava/util/List;[LFX0;)V

    iget-object v6, v2, Lpk0;->q:Ld40;

    invoke-interface {v6}, Ld40;->o()I

    move-result v12

    if-eq v3, v12, :cond_b

    const/4 v7, 0x1

    goto :goto_d

    :cond_b
    const/4 v7, 0x0

    :goto_d
    aget-object v11, v19, v12

    invoke-virtual {v15, v11}, LxO;->d(Landroid/net/Uri;)Z

    move-result v6

    if-nez v6, :cond_c

    move-object/from16 v13, v24

    iput-object v11, v13, LiV1;->d:Ljava/lang/Object;

    iget-boolean v3, v2, Lpk0;->s:Z

    iget-object v4, v2, Lpk0;->o:Landroid/net/Uri;

    invoke-virtual {v11, v4}, Landroid/net/Uri;->equals(Ljava/lang/Object;)Z

    move-result v4

    and-int/2addr v3, v4

    iput-boolean v3, v2, Lpk0;->s:Z

    iput-object v11, v2, Lpk0;->o:Landroid/net/Uri;

    :goto_e
    move-object v15, v1

    goto/16 :goto_32

    :cond_c
    move-object/from16 v13, v24

    const/4 v6, 0x1

    invoke-virtual {v15, v6, v11}, LxO;->b(ZLandroid/net/Uri;)Lyk0;

    move-result-object v8

    invoke-static {v8}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget-boolean v6, v8, LDk0;->c:Z

    iget-wide v9, v8, Lyk0;->h:J

    iput-boolean v6, v2, Lpk0;->p:Z

    iget-boolean v6, v8, Lyk0;->o:Z

    if-eqz v6, :cond_d

    move/from16 v22, v3

    move-object/from16 v24, v4

    move-wide/from16 v5, v25

    goto :goto_f

    :cond_d
    iget-wide v5, v8, Lyk0;->u:J

    add-long/2addr v5, v9

    move/from16 v22, v3

    move-object/from16 v24, v4

    iget-wide v3, v15, LxO;->n:J

    sub-long/2addr v5, v3

    :goto_f
    iput-wide v5, v2, Lpk0;->r:J

    iget-wide v3, v15, LxO;->n:J

    sub-long/2addr v9, v3

    move-object v3, v2

    move v5, v7

    move-object v6, v8

    move-wide v7, v9

    move-wide/from16 v9, v20

    move/from16 v14, v22

    move-object/from16 v4, v24

    const/4 v2, -0x1

    move-object/from16 v20, v11

    move/from16 v21, v12

    invoke-virtual/range {v3 .. v10}, Lpk0;->c(Lrk0;ZLyk0;JJ)Landroid/util/Pair;

    move-result-object v11

    iget-object v12, v11, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v12, Ljava/lang/Long;

    invoke-virtual {v12}, Ljava/lang/Long;->longValue()J

    move-result-wide v27

    iget-object v11, v11, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v11, Ljava/lang/Integer;

    invoke-virtual {v11}, Ljava/lang/Integer;->intValue()I

    move-result v11

    move-object/from16 v24, v3

    iget-wide v2, v6, Lyk0;->k:J

    cmp-long v2, v27, v2

    if-gez v2, :cond_e

    if-eqz v4, :cond_e

    if-eqz v5, :cond_e

    aget-object v11, v19, v14

    const/4 v6, 0x1

    invoke-virtual {v15, v6, v11}, LxO;->b(ZLandroid/net/Uri;)Lyk0;

    move-result-object v2

    invoke-static {v2}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget-wide v5, v2, Lyk0;->h:J

    iget-wide v7, v15, LxO;->n:J

    sub-long v7, v5, v7

    const/4 v5, 0x0

    move-object v6, v2

    move-object/from16 v3, v24

    invoke-virtual/range {v3 .. v10}, Lpk0;->c(Lrk0;ZLyk0;JJ)Landroid/util/Pair;

    move-result-object v2

    iget-object v5, v2, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v5, Ljava/lang/Long;

    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    move-result-wide v27

    iget-object v2, v2, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    move v5, v2

    move v2, v14

    :goto_10
    move-wide v9, v7

    move-object v8, v6

    move-wide/from16 v6, v27

    goto :goto_11

    :cond_e
    move-object/from16 v3, v24

    move v5, v11

    move-object/from16 v11, v20

    move/from16 v2, v21

    goto :goto_10

    :goto_11
    iget-object v12, v8, Lyk0;->r:Lns0;

    move-wide/from16 v21, v9

    iget-wide v9, v8, Lyk0;->k:J

    move-wide/from16 v27, v9

    iget-object v9, v8, LDk0;->a:Ljava/lang/String;

    iget-boolean v10, v8, LDk0;->c:Z

    move/from16 v24, v10

    if-eq v2, v14, :cond_f

    const/4 v10, -0x1

    if-eq v14, v10, :cond_f

    aget-object v10, v19, v14

    iget-object v14, v15, LxO;->d:Ljava/util/HashMap;

    invoke-virtual {v14, v10}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, LwO;

    if-eqz v10, :cond_f

    const/4 v14, 0x0

    iput-boolean v14, v10, LwO;->k:Z

    :cond_f
    cmp-long v10, v6, v27

    if-gez v10, :cond_10

    new-instance v2, Landroidx/media3/exoplayer/source/BehindLiveWindowException;

    invoke-direct {v2}, Landroidx/media3/exoplayer/source/BehindLiveWindowException;-><init>()V

    iput-object v2, v3, Lpk0;->n:Landroidx/media3/exoplayer/source/BehindLiveWindowException;

    goto/16 :goto_e

    :cond_10
    iget-object v10, v8, Lyk0;->s:Lns0;

    sub-long v14, v6, v27

    long-to-int v14, v14

    invoke-interface {v12}, Ljava/util/List;->size()I

    move-result v15

    const-wide/16 v29, 0x1

    if-ne v14, v15, :cond_12

    const/4 v15, -0x1

    if-eq v5, v15, :cond_11

    goto :goto_12

    :cond_11
    const/4 v5, 0x0

    :goto_12
    invoke-interface {v10}, Ljava/util/List;->size()I

    move-result v14

    if-ge v5, v14, :cond_16

    new-instance v14, Lok0;

    invoke-interface {v10, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lwk0;

    invoke-direct {v14, v10, v6, v7, v5}, Lok0;-><init>(Lwk0;JI)V

    move-object v5, v14

    goto :goto_13

    :cond_12
    invoke-interface {v12, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v15

    check-cast v15, Lvk0;

    move/from16 v19, v14

    const/4 v14, -0x1

    if-ne v5, v14, :cond_13

    new-instance v5, Lok0;

    invoke-direct {v5, v15, v6, v7, v14}, Lok0;-><init>(Lwk0;JI)V

    goto :goto_13

    :cond_13
    iget-object v14, v15, Lvk0;->m:Lns0;

    invoke-interface {v14}, Ljava/util/List;->size()I

    move-result v14

    if-ge v5, v14, :cond_14

    new-instance v10, Lok0;

    iget-object v14, v15, Lvk0;->m:Lns0;

    invoke-interface {v14, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Lwk0;

    invoke-direct {v10, v14, v6, v7, v5}, Lok0;-><init>(Lwk0;JI)V

    move-object v5, v10

    goto :goto_13

    :cond_14
    const/16 v18, 0x1

    add-int/lit8 v14, v19, 0x1

    invoke-interface {v12}, Ljava/util/List;->size()I

    move-result v5

    if-ge v14, v5, :cond_15

    new-instance v5, Lok0;

    invoke-interface {v12, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lwk0;

    add-long v6, v6, v29

    const/4 v14, -0x1

    invoke-direct {v5, v10, v6, v7, v14}, Lok0;-><init>(Lwk0;JI)V

    goto :goto_13

    :cond_15
    invoke-interface {v10}, Ljava/util/List;->isEmpty()Z

    move-result v5

    if-nez v5, :cond_16

    new-instance v5, Lok0;

    const/4 v15, 0x0

    invoke-interface {v10, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lwk0;

    add-long v6, v6, v29

    invoke-direct {v5, v10, v6, v7, v15}, Lok0;-><init>(Lwk0;JI)V

    goto :goto_13

    :cond_16
    const/4 v5, 0x0

    :goto_13
    if-nez v5, :cond_1a

    iget-boolean v5, v8, Lyk0;->o:Z

    if-nez v5, :cond_17

    iput-object v11, v13, LiV1;->d:Ljava/lang/Object;

    iget-boolean v2, v3, Lpk0;->s:Z

    iget-object v4, v3, Lpk0;->o:Landroid/net/Uri;

    invoke-virtual {v11, v4}, Landroid/net/Uri;->equals(Ljava/lang/Object;)Z

    move-result v4

    and-int/2addr v2, v4

    iput-boolean v2, v3, Lpk0;->s:Z

    iput-object v11, v3, Lpk0;->o:Landroid/net/Uri;

    goto/16 :goto_e

    :cond_17
    if-nez v16, :cond_18

    invoke-interface {v12}, Ljava/util/List;->isEmpty()Z

    move-result v5

    if-eqz v5, :cond_19

    :cond_18
    const/4 v6, 0x1

    goto :goto_14

    :cond_19
    new-instance v5, Lok0;

    invoke-static {v12}, LsC2;->C(Ljava/lang/Iterable;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lwk0;

    invoke-interface {v12}, Ljava/util/List;->size()I

    move-result v7

    int-to-long v14, v7

    add-long v14, v27, v14

    sub-long v14, v14, v29

    const/4 v12, -0x1

    invoke-direct {v5, v6, v14, v15, v12}, Lok0;-><init>(Lwk0;JI)V

    goto :goto_15

    :goto_14
    iput-boolean v6, v13, LiV1;->b:Z

    goto/16 :goto_e

    :cond_1a
    :goto_15
    iget-boolean v6, v5, Lok0;->d:Z

    iget-object v7, v5, Lok0;->a:Lwk0;

    const/4 v14, 0x0

    iput-boolean v14, v3, Lpk0;->s:Z

    const/4 v10, 0x0

    iput-object v10, v3, Lpk0;->o:Landroid/net/Uri;

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    iget-object v10, v7, Lwk0;->b:Lvk0;

    iget-wide v14, v7, Lwk0;->e:J

    if-eqz v10, :cond_1c

    iget-object v10, v10, Lwk0;->g:Ljava/lang/String;

    if-nez v10, :cond_1b

    goto :goto_17

    :cond_1b
    invoke-static {v9, v10}, Landroidx/media3/common/util/UriUtil;->resolveToUri(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v10

    :goto_16
    move/from16 v16, v6

    const/4 v12, 0x1

    goto :goto_18

    :cond_1c
    :goto_17
    const/4 v10, 0x0

    goto :goto_16

    :goto_18
    invoke-virtual {v3, v10, v2, v12}, Lpk0;->d(Landroid/net/Uri;IZ)Llk0;

    move-result-object v6

    iput-object v6, v13, LiV1;->c:Ljava/lang/Object;

    if-eqz v6, :cond_1d

    goto :goto_1f

    :cond_1d
    iget-object v6, v7, Lwk0;->g:Ljava/lang/String;

    if-nez v6, :cond_1e

    const/4 v6, 0x0

    :goto_19
    move-wide/from16 v19, v14

    const/4 v12, 0x0

    goto :goto_1a

    :cond_1e
    invoke-static {v9, v6}, Landroidx/media3/common/util/UriUtil;->resolveToUri(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v6

    goto :goto_19

    :goto_1a
    invoke-virtual {v3, v6, v2, v12}, Lpk0;->d(Landroid/net/Uri;IZ)Llk0;

    move-result-object v14

    iput-object v14, v13, LiV1;->c:Ljava/lang/Object;

    if-eqz v14, :cond_1f

    goto :goto_1f

    :cond_1f
    if-nez v4, :cond_21

    sget-object v12, Lrk0;->L:Ljava/util/concurrent/atomic/AtomicInteger;

    :cond_20
    :goto_1b
    const/16 v56, 0x0

    goto :goto_1e

    :cond_21
    iget-object v12, v4, Lrk0;->m:Landroid/net/Uri;

    invoke-virtual {v11, v12}, Landroid/net/Uri;->equals(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_22

    iget-boolean v12, v4, Lrk0;->H:Z

    if-eqz v12, :cond_22

    goto :goto_1b

    :cond_22
    add-long v14, v21, v19

    instance-of v12, v7, Ltk0;

    if-eqz v12, :cond_25

    move-object v12, v7

    check-cast v12, Ltk0;

    iget-boolean v12, v12, Ltk0;->l:Z

    if-nez v12, :cond_24

    iget v12, v5, Lok0;->c:I

    if-nez v12, :cond_23

    if-eqz v24, :cond_23

    goto :goto_1c

    :cond_23
    const/16 v24, 0x0

    goto :goto_1d

    :cond_24
    :goto_1c
    const/16 v24, 0x1

    :cond_25
    :goto_1d
    if-eqz v24, :cond_26

    move-wide/from16 v27, v14

    iget-wide v14, v4, Lzw;->h:J

    cmp-long v12, v27, v14

    if-gez v12, :cond_20

    :cond_26
    const/16 v56, 0x1

    :goto_1e
    if-eqz v56, :cond_27

    if-eqz v16, :cond_27

    :goto_1f
    goto/16 :goto_e

    :cond_27
    iget-object v12, v3, Lpk0;->a:Lqk0;

    iget-object v14, v3, Lpk0;->b:LOJ;

    iget-object v15, v3, Lpk0;->f:[Landroidx/media3/common/Format;

    aget-object v31, v15, v2

    iget-object v2, v3, Lpk0;->i:Ljava/util/List;

    iget-object v15, v3, Lpk0;->q:Ld40;

    invoke-interface {v15}, Ld40;->q()I

    move-result v38

    iget-object v15, v3, Lpk0;->q:Ld40;

    invoke-interface {v15}, Ld40;->h()Ljava/lang/Object;

    move-result-object v39

    iget-boolean v15, v3, Lpk0;->l:Z

    move-object/from16 v37, v2

    iget-object v2, v3, Lpk0;->d:LGU1;

    if-nez v6, :cond_28

    invoke-virtual/range {p1 .. p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-object/from16 v28, v12

    move/from16 v50, v15

    const/4 v6, 0x0

    move-object/from16 v12, p1

    goto :goto_20

    :cond_28
    move-object/from16 v28, v12

    move/from16 v50, v15

    move-object/from16 v12, p1

    iget-object v15, v12, Lty2;->a:Ljava/lang/Object;

    check-cast v15, Lre0;

    invoke-virtual {v15, v6}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, [B

    :goto_20
    if-nez v10, :cond_29

    const/4 v10, 0x0

    goto :goto_21

    :cond_29
    iget-object v12, v12, Lty2;->a:Ljava/lang/Object;

    check-cast v12, Lre0;

    invoke-virtual {v12, v10}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, [B

    :goto_21
    iget-object v3, v3, Lpk0;->k:Lup1;

    sget-object v12, Lrk0;->L:Ljava/util/concurrent/atomic/AtomicInteger;

    sget-object v63, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    iget-object v12, v7, Lwk0;->a:Ljava/lang/String;

    move-object v15, v1

    iget-wide v0, v7, Lwk0;->c:J

    invoke-static {v9, v12}, Landroidx/media3/common/util/UriUtil;->resolveToUri(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v12

    move-wide/from16 v29, v0

    iget-wide v0, v7, Lwk0;->i:J

    move-wide/from16 v64, v0

    iget-wide v0, v7, Lwk0;->j:J

    if-eqz v16, :cond_2a

    const/16 v24, 0x8

    move/from16 v69, v24

    :goto_22
    move-wide/from16 v66, v0

    goto :goto_23

    :cond_2a
    const/16 v69, 0x0

    goto :goto_22

    :goto_23
    const-string v0, "The uri must be set."

    invoke-static {v12, v0}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v57, LSJ;

    const-wide/16 v59, 0x0

    const/16 v61, 0x1

    const/16 v62, 0x0

    const/16 v68, 0x0

    move-object/from16 v58, v12

    invoke-direct/range {v57 .. v69}, LSJ;-><init>(Landroid/net/Uri;JI[BLjava/util/Map;JJLjava/lang/String;I)V

    move-wide/from16 v32, v29

    move-object/from16 v30, v57

    move-wide/from16 v33, v32

    if-eqz v6, :cond_2b

    const/16 v32, 0x1

    goto :goto_24

    :cond_2b
    const/16 v32, 0x0

    :goto_24
    if-eqz v32, :cond_2c

    iget-object v1, v7, Lwk0;->h:Ljava/lang/String;

    invoke-static {v1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-static {v1}, Lrk0;->c(Ljava/lang/String;)[B

    move-result-object v1

    goto :goto_25

    :cond_2c
    const/4 v1, 0x0

    :goto_25
    if-eqz v6, :cond_2d

    invoke-static {v1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v12, LC6;

    invoke-direct {v12, v14, v6, v1}, LC6;-><init>(LOJ;[B[B)V

    move-object/from16 v29, v12

    goto :goto_26

    :cond_2d
    move-object/from16 v29, v14

    :goto_26
    iget-object v1, v7, Lwk0;->b:Lvk0;

    if-eqz v1, :cond_31

    if-eqz v10, :cond_2e

    const/4 v6, 0x1

    goto :goto_27

    :cond_2e
    const/4 v6, 0x0

    :goto_27
    if-eqz v6, :cond_2f

    iget-object v12, v1, Lwk0;->h:Ljava/lang/String;

    invoke-static {v12}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/lang/String;

    invoke-static {v12}, Lrk0;->c(Ljava/lang/String;)[B

    move-result-object v12

    :goto_28
    move-object/from16 v24, v3

    goto :goto_29

    :cond_2f
    const/4 v12, 0x0

    goto :goto_28

    :goto_29
    iget-object v3, v1, Lwk0;->a:Ljava/lang/String;

    invoke-static {v9, v3}, Landroidx/media3/common/util/UriUtil;->resolveToUri(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v3

    move-object v9, v5

    move/from16 p1, v6

    iget-wide v5, v1, Lwk0;->i:J

    move-wide/from16 v64, v5

    iget-wide v5, v1, Lwk0;->j:J

    invoke-static {v3, v0}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v57, LSJ;

    const-wide/16 v59, 0x0

    const/16 v61, 0x1

    const/16 v62, 0x0

    const/16 v68, 0x0

    const/16 v69, 0x0

    move-object/from16 v58, v3

    move-wide/from16 v66, v5

    invoke-direct/range {v57 .. v69}, LSJ;-><init>(Landroid/net/Uri;JI[BLjava/util/Map;JJLjava/lang/String;I)V

    if-eqz v10, :cond_30

    invoke-static {v12}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, LC6;

    invoke-direct {v0, v14, v10, v12}, LC6;-><init>(LOJ;[B[B)V

    move-object v3, v0

    goto :goto_2a

    :cond_30
    move-object v3, v14

    :goto_2a
    move/from16 v35, p1

    move-wide/from16 v0, v33

    move-object/from16 v33, v3

    move-object/from16 v3, v57

    goto :goto_2b

    :cond_31
    move-object/from16 v24, v3

    move-object v9, v5

    move-wide/from16 v0, v33

    const/4 v3, 0x0

    const/16 v33, 0x0

    const/16 v35, 0x0

    :goto_2b
    add-long v40, v21, v19

    add-long v42, v40, v0

    iget v0, v8, Lyk0;->j:I

    iget v1, v7, Lwk0;->d:I

    add-int/2addr v0, v1

    if-eqz v4, :cond_36

    iget-object v1, v4, Lrk0;->q:LSJ;

    if-eq v3, v1, :cond_33

    if-eqz v3, :cond_32

    if-eqz v1, :cond_32

    iget-object v5, v3, LSJ;->a:Landroid/net/Uri;

    iget-object v6, v1, LSJ;->a:Landroid/net/Uri;

    invoke-virtual {v5, v6}, Landroid/net/Uri;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_32

    iget-wide v5, v3, LSJ;->f:J

    move-wide/from16 v19, v5

    iget-wide v5, v1, LSJ;->f:J

    cmp-long v1, v19, v5

    if-nez v1, :cond_32

    goto :goto_2c

    :cond_32
    const/4 v1, 0x0

    goto :goto_2d

    :cond_33
    :goto_2c
    const/4 v1, 0x1

    :goto_2d
    iget-object v5, v4, Lrk0;->m:Landroid/net/Uri;

    invoke-virtual {v11, v5}, Landroid/net/Uri;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_34

    iget-boolean v5, v4, Lrk0;->H:Z

    if-eqz v5, :cond_34

    const/4 v5, 0x1

    goto :goto_2e

    :cond_34
    const/4 v5, 0x0

    :goto_2e
    iget-object v6, v4, Lrk0;->y:LBq0;

    iget-object v8, v4, Lrk0;->z:Landroidx/media3/common/util/ParsableByteArray;

    if-eqz v1, :cond_35

    if-eqz v5, :cond_35

    iget-boolean v1, v4, Lrk0;->J:Z

    if-nez v1, :cond_35

    iget v1, v4, Lrk0;->l:I

    if-ne v1, v0, :cond_35

    iget-object v1, v4, Lrk0;->C:Lsc;

    goto :goto_2f

    :cond_35
    const/4 v1, 0x0

    :goto_2f
    move-object/from16 v53, v1

    :goto_30
    move-object/from16 v54, v6

    move-object/from16 v55, v8

    goto :goto_31

    :cond_36
    new-instance v6, LBq0;

    const/4 v10, 0x0

    invoke-direct {v6, v10}, LBq0;-><init>(Lzq0;)V

    new-instance v8, Landroidx/media3/common/util/ParsableByteArray;

    const/16 v1, 0xa

    invoke-direct {v8, v1}, Landroidx/media3/common/util/ParsableByteArray;-><init>(I)V

    move-object/from16 v53, v10

    goto :goto_30

    :goto_31
    new-instance v27, Lrk0;

    iget-wide v4, v9, Lok0;->b:J

    iget v1, v9, Lok0;->c:I

    const/16 v18, 0x1

    xor-int/lit8 v47, v16, 0x1

    iget-boolean v6, v7, Lwk0;->k:Z

    iget-object v2, v2, LGU1;->a:Ljava/lang/Object;

    check-cast v2, Landroid/util/SparseArray;

    invoke-virtual {v2, v0}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Landroidx/media3/common/util/TimestampAdjuster;

    if-nez v8, :cond_37

    new-instance v8, Landroidx/media3/common/util/TimestampAdjuster;

    const-wide v9, 0x7ffffffffffffffeL

    invoke-direct {v8, v9, v10}, Landroidx/media3/common/util/TimestampAdjuster;-><init>(J)V

    invoke-virtual {v2, v0, v8}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    :cond_37
    move-object/from16 v51, v8

    iget-object v2, v7, Lwk0;->f:Landroidx/media3/common/DrmInitData;

    move/from16 v48, v0

    move/from16 v46, v1

    move-object/from16 v52, v2

    move-object/from16 v34, v3

    move-wide/from16 v44, v4

    move/from16 v49, v6

    move-object/from16 v36, v11

    move-object/from16 v57, v24

    invoke-direct/range {v27 .. v57}, Lrk0;-><init>(Lqk0;LOJ;LSJ;Landroidx/media3/common/Format;ZLOJ;LSJ;ZLandroid/net/Uri;Ljava/util/List;ILjava/lang/Object;JJJIZIZZLandroidx/media3/common/util/TimestampAdjuster;Landroidx/media3/common/DrmInitData;Lsc;LBq0;Landroidx/media3/common/util/ParsableByteArray;ZLup1;)V

    move-object/from16 v0, v27

    iput-object v0, v13, LiV1;->c:Ljava/lang/Object;

    :goto_32
    iget-boolean v0, v13, LiV1;->b:Z

    iget-object v1, v13, LiV1;->c:Ljava/lang/Object;

    check-cast v1, Lzw;

    iget-object v2, v13, LiV1;->d:Ljava/lang/Object;

    check-cast v2, Landroid/net/Uri;

    if-eqz v0, :cond_38

    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    move-object/from16 v0, p0

    iput-wide v3, v0, LLk0;->Q:J

    const/4 v6, 0x1

    iput-boolean v6, v0, LLk0;->T:Z

    return v6

    :cond_38
    move-object/from16 v0, p0

    const/4 v6, 0x1

    if-nez v1, :cond_3a

    if-eqz v2, :cond_39

    iget-object v1, v0, LLk0;->c:LK71;

    iget-object v1, v1, LK71;->b:Ljava/lang/Object;

    check-cast v1, Lsk0;

    iget-object v1, v1, Lsk0;->b:LxO;

    iget-object v1, v1, LxO;->d:Ljava/util/HashMap;

    invoke-virtual {v1, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LwO;

    invoke-virtual {v1, v6}, LwO;->d(Z)V

    const/16 v23, 0x0

    return v23

    :cond_39
    const/16 v23, 0x0

    goto/16 :goto_35

    :cond_3a
    instance-of v2, v1, Lrk0;

    if-eqz v2, :cond_3d

    move-object v2, v1

    check-cast v2, Lrk0;

    iput-object v2, v0, LLk0;->X:Lrk0;

    iget-object v3, v2, Lzw;->d:Landroidx/media3/common/Format;

    iput-object v3, v0, LLk0;->F:Landroidx/media3/common/Format;

    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    iput-wide v3, v0, LLk0;->Q:J

    iget-object v3, v0, LLk0;->n:Ljava/util/ArrayList;

    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-static {}, Lns0;->n()Lis0;

    move-result-object v3

    iget-object v4, v0, LLk0;->v:[LKk0;

    array-length v5, v4

    const/4 v14, 0x0

    :goto_33
    if-ge v14, v5, :cond_3b

    aget-object v6, v4, v14

    iget v7, v6, LnL1;->q:I

    iget v6, v6, LnL1;->p:I

    add-int/2addr v7, v6

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-virtual {v3, v6}, Les0;->a(Ljava/lang/Object;)V

    add-int/lit8 v14, v14, 0x1

    goto :goto_33

    :cond_3b
    invoke-virtual {v3}, Lis0;->g()LgG1;

    move-result-object v3

    iput-object v0, v2, Lrk0;->D:LLk0;

    iput-object v3, v2, Lrk0;->I:Lns0;

    iget-object v3, v0, LLk0;->v:[LKk0;

    array-length v4, v3

    const/4 v5, 0x0

    :goto_34
    if-ge v5, v4, :cond_3d

    aget-object v6, v3, v5

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v7, v2, Lrk0;->k:I

    int-to-long v7, v7

    iput-wide v7, v6, LnL1;->C:J

    iget-boolean v7, v2, Lrk0;->n:Z

    if-eqz v7, :cond_3c

    const/4 v12, 0x1

    iput-boolean v12, v6, LnL1;->G:Z

    :cond_3c
    add-int/lit8 v5, v5, 0x1

    goto :goto_34

    :cond_3d
    iput-object v1, v0, LLk0;->u:Lzw;

    iget-object v2, v0, LLk0;->i:LXO;

    iget v3, v1, Lzw;->c:I

    invoke-virtual {v2, v3}, LXO;->b(I)I

    move-result v2

    invoke-virtual {v15, v1, v0, v2}, LHS;->X(LeQ0;LcQ0;I)J

    new-instance v4, LYP0;

    iget-object v2, v1, Lzw;->b:LSJ;

    invoke-direct {v4, v2}, LYP0;-><init>(LSJ;)V

    iget v5, v1, Lzw;->c:I

    iget-object v7, v1, Lzw;->d:Landroidx/media3/common/Format;

    iget v8, v1, Lzw;->e:I

    iget-object v9, v1, Lzw;->f:Ljava/lang/Object;

    iget-wide v10, v1, Lzw;->g:J

    iget-wide v12, v1, Lzw;->h:J

    iget-object v3, v0, LLk0;->k:LwY0;

    iget v6, v0, LLk0;->b:I

    invoke-virtual/range {v3 .. v13}, LwY0;->h(LYP0;IILandroidx/media3/common/Format;ILjava/lang/Object;JJ)V

    const/16 v18, 0x1

    return v18

    :cond_3e
    move/from16 v23, v2

    :goto_35
    return v23
.end method

.method public final p()J
    .locals 8

    iget-object v0, p0, LLk0;->n:Ljava/util/ArrayList;

    iget-boolean v1, p0, LLk0;->T:Z

    if-eqz v1, :cond_0

    const-wide/high16 v0, -0x8000000000000000L

    return-wide v0

    :cond_0
    invoke-virtual {p0}, LLk0;->B()Z

    move-result v1

    if-eqz v1, :cond_1

    iget-wide v0, p0, LLk0;->Q:J

    return-wide v0

    :cond_1
    iget-wide v1, p0, LLk0;->P:J

    invoke-virtual {p0}, LLk0;->z()Lrk0;

    move-result-object v3

    iget-boolean v4, v3, Lrk0;->H:Z

    if-eqz v4, :cond_2

    goto :goto_0

    :cond_2
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v3

    const/4 v4, 0x1

    if-le v3, v4, :cond_3

    const/4 v3, 0x2

    invoke-static {v3, v0}, Lvk;->g(ILjava/util/ArrayList;)Ljava/lang/Object;

    move-result-object v0

    move-object v3, v0

    check-cast v3, Lrk0;

    goto :goto_0

    :cond_3
    const/4 v3, 0x0

    :goto_0
    if-eqz v3, :cond_4

    iget-wide v3, v3, Lzw;->h:J

    invoke-static {v1, v2, v3, v4}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v1

    :cond_4
    iget-boolean v0, p0, LLk0;->C:Z

    if-eqz v0, :cond_5

    iget-object v0, p0, LLk0;->v:[LKk0;

    array-length v3, v0

    const/4 v4, 0x0

    :goto_1
    if-ge v4, v3, :cond_5

    aget-object v5, v0, v4

    monitor-enter v5

    :try_start_0
    iget-wide v6, v5, LnL1;->v:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v5

    invoke-static {v1, v2, v6, v7}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v1

    add-int/lit8 v4, v4, 0x1

    goto :goto_1

    :catchall_0
    move-exception v0

    :try_start_1
    monitor-exit v5
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0

    :cond_5
    return-wide v1
.end method

.method public final q()V
    .locals 2

    iget-object v0, p0, LLk0;->r:Landroid/os/Handler;

    iget-object v1, p0, LLk0;->p:LIk0;

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public final s(LeQ0;JJLjava/io/IOException;I)LXP0;
    .locals 17

    move-object/from16 v0, p0

    move-object/from16 v12, p6

    move-object/from16 v1, p1

    check-cast v1, Lzw;

    instance-of v2, v1, Lrk0;

    if-eqz v2, :cond_1

    move-object v3, v1

    check-cast v3, Lrk0;

    iget-boolean v3, v3, Lrk0;->K:Z

    if-nez v3, :cond_1

    instance-of v3, v12, Landroidx/media3/datasource/HttpDataSource$InvalidResponseCodeException;

    if-eqz v3, :cond_1

    move-object v3, v12

    check-cast v3, Landroidx/media3/datasource/HttpDataSource$InvalidResponseCodeException;

    iget v3, v3, Landroidx/media3/datasource/HttpDataSource$InvalidResponseCodeException;->d:I

    const/16 v4, 0x19a

    if-eq v3, v4, :cond_0

    const/16 v4, 0x194

    if-ne v3, v4, :cond_1

    :cond_0
    sget-object v1, LHS;->g:LXP0;

    return-object v1

    :cond_1
    iget-object v3, v1, Lzw;->i:LI02;

    iget-wide v3, v3, LI02;->b:J

    move v5, v2

    new-instance v2, LYP0;

    iget-object v6, v1, Lzw;->i:LI02;

    iget-object v6, v6, LI02;->c:Landroid/net/Uri;

    move-wide/from16 v6, p4

    invoke-direct {v2, v6, v7}, LYP0;-><init>(J)V

    iget-wide v6, v1, Lzw;->g:J

    invoke-static {v6, v7}, Landroidx/media3/common/util/Util;->usToMs(J)J

    iget-wide v6, v1, Lzw;->h:J

    invoke-static {v6, v7}, Landroidx/media3/common/util/Util;->usToMs(J)J

    new-instance v6, Ldm;

    const/16 v7, 0xa

    move/from16 v8, p7

    invoke-direct {v6, v12, v8, v7}, Ldm;-><init>(Ljava/lang/Object;II)V

    iget-object v7, v0, LLk0;->d:Lpk0;

    iget-object v8, v7, Lpk0;->q:Ld40;

    invoke-static {v8}, Lcd2;->a(Ld40;)Lti;

    move-result-object v8

    iget-object v9, v0, LLk0;->i:LXO;

    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v8, v6}, LXO;->a(Lti;Ldm;)LXP0;

    move-result-object v8

    const/4 v9, 0x0

    if-eqz v8, :cond_2

    iget v10, v8, LXP0;->a:I

    const/4 v11, 0x2

    if-ne v10, v11, :cond_2

    iget-wide v10, v8, LXP0;->b:J

    iget-object v8, v7, Lpk0;->q:Ld40;

    iget-object v7, v7, Lpk0;->h:Landroidx/media3/common/TrackGroup;

    iget-object v13, v1, Lzw;->d:Landroidx/media3/common/Format;

    invoke-virtual {v7, v13}, Landroidx/media3/common/TrackGroup;->indexOf(Landroidx/media3/common/Format;)I

    move-result v7

    invoke-interface {v8, v7}, Ld40;->j(I)I

    move-result v7

    invoke-interface {v8, v7, v10, v11}, Ld40;->f(IJ)Z

    move-result v7

    move v14, v7

    goto :goto_0

    :cond_2
    move v14, v9

    :goto_0
    const/4 v7, 0x1

    if-eqz v14, :cond_6

    if-eqz v5, :cond_5

    const-wide/16 v5, 0x0

    cmp-long v3, v3, v5

    if-nez v3, :cond_5

    iget-object v3, v0, LLk0;->n:Ljava/util/ArrayList;

    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v4

    sub-int/2addr v4, v7

    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lrk0;

    if-ne v4, v1, :cond_3

    move v4, v7

    goto :goto_1

    :cond_3
    move v4, v9

    :goto_1
    invoke-static {v4}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v4

    if-eqz v4, :cond_4

    iget-wide v3, v0, LLk0;->P:J

    iput-wide v3, v0, LLk0;->Q:J

    goto :goto_2

    :cond_4
    invoke-static {v3}, LsC2;->C(Ljava/lang/Iterable;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lrk0;

    iput-boolean v7, v3, Lrk0;->J:Z

    :cond_5
    :goto_2
    sget-object v3, LHS;->h:LXP0;

    :goto_3
    move-object v15, v3

    goto :goto_4

    :cond_6
    invoke-static {v6}, LXO;->c(Ldm;)J

    move-result-wide v3

    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v5, v3, v5

    if-eqz v5, :cond_7

    new-instance v5, LXP0;

    const/4 v6, 0x0

    invoke-direct {v5, v9, v3, v4, v6}, LXP0;-><init>(IJZ)V

    move-object v3, v5

    goto :goto_3

    :cond_7
    sget-object v3, LHS;->i:LXP0;

    goto :goto_3

    :goto_4
    iget v3, v15, LXP0;->a:I

    if-eqz v3, :cond_9

    if-ne v3, v7, :cond_8

    goto :goto_5

    :cond_8
    move/from16 v16, v9

    goto :goto_6

    :cond_9
    :goto_5
    move/from16 v16, v7

    :goto_6
    xor-int/lit8 v13, v16, 0x1

    iget v3, v1, Lzw;->c:I

    iget-object v5, v1, Lzw;->d:Landroidx/media3/common/Format;

    iget v6, v1, Lzw;->e:I

    iget-object v7, v1, Lzw;->f:Ljava/lang/Object;

    iget-wide v8, v1, Lzw;->g:J

    iget-wide v10, v1, Lzw;->h:J

    iget-object v1, v0, LLk0;->k:LwY0;

    iget v4, v0, LLk0;->b:I

    invoke-virtual/range {v1 .. v13}, LwY0;->f(LYP0;IILandroidx/media3/common/Format;ILjava/lang/Object;JJLjava/io/IOException;Z)V

    if-nez v16, :cond_a

    const/4 v1, 0x0

    iput-object v1, v0, LLk0;->u:Lzw;

    :cond_a
    if-eqz v14, :cond_c

    iget-boolean v1, v0, LLk0;->D:Z

    if-nez v1, :cond_b

    new-instance v1, LpQ0;

    invoke-direct {v1}, LpQ0;-><init>()V

    iget-wide v2, v0, LLk0;->P:J

    iput-wide v2, v1, LpQ0;->a:J

    new-instance v2, LqQ0;

    invoke-direct {v2, v1}, LqQ0;-><init>(LpQ0;)V

    invoke-virtual {v0, v2}, LLk0;->o(LqQ0;)Z

    return-object v15

    :cond_b
    iget-object v1, v0, LLk0;->c:LK71;

    invoke-virtual {v1, v0}, LK71;->onContinueLoadingRequested(LtQ1;)V

    :cond_c
    return-object v15
.end method

.method public final t(J)V
    .locals 5

    iget-object v0, p0, LLk0;->j:LHS;

    iget-object v1, v0, LHS;->c:Ljava/lang/Object;

    check-cast v1, Ljava/io/IOException;

    if-eqz v1, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0}, LLk0;->B()Z

    move-result v1

    if-eqz v1, :cond_1

    goto :goto_4

    :cond_1
    invoke-virtual {v0}, LHS;->I()Z

    move-result v1

    iget-object v2, p0, LLk0;->d:Lpk0;

    iget-object v3, p0, LLk0;->o:Ljava/util/List;

    if-eqz v1, :cond_3

    iget-object v1, p0, LLk0;->u:Lzw;

    invoke-static {v1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v1, p0, LLk0;->u:Lzw;

    iget-object v4, v2, Lpk0;->n:Landroidx/media3/exoplayer/source/BehindLiveWindowException;

    if-eqz v4, :cond_2

    const/4 p1, 0x0

    goto :goto_0

    :cond_2
    iget-object v2, v2, Lpk0;->q:Ld40;

    invoke-interface {v2, p1, p2, v1, v3}, Ld40;->c(JLzw;Ljava/util/List;)Z

    move-result p1

    :goto_0
    if-eqz p1, :cond_8

    invoke-virtual {v0}, LHS;->s()V

    return-void

    :cond_3
    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v0

    :goto_1
    const/4 v1, 0x2

    if-lez v0, :cond_4

    add-int/lit8 v4, v0, -0x1

    invoke-interface {v3, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lrk0;

    invoke-virtual {v2, v4}, Lpk0;->b(Lrk0;)I

    move-result v4

    if-ne v4, v1, :cond_4

    add-int/lit8 v0, v0, -0x1

    goto :goto_1

    :cond_4
    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v4

    if-ge v0, v4, :cond_5

    invoke-virtual {p0, v0}, LLk0;->y(I)V

    :cond_5
    iget-object v0, v2, Lpk0;->n:Landroidx/media3/exoplayer/source/BehindLiveWindowException;

    if-nez v0, :cond_7

    iget-object v0, v2, Lpk0;->q:Ld40;

    invoke-interface {v0}, Ld40;->length()I

    move-result v0

    if-ge v0, v1, :cond_6

    goto :goto_2

    :cond_6
    iget-object v0, v2, Lpk0;->q:Ld40;

    invoke-interface {v0, p1, p2, v3}, Ld40;->n(JLjava/util/List;)I

    move-result p1

    goto :goto_3

    :cond_7
    :goto_2
    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result p1

    :goto_3
    iget-object p2, p0, LLk0;->n:Ljava/util/ArrayList;

    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    move-result p2

    if-ge p1, p2, :cond_8

    invoke-virtual {p0, p1}, LLk0;->y(I)V

    :cond_8
    :goto_4
    return-void
.end method

.method public final u()V
    .locals 1

    iget-boolean v0, p0, LLk0;->D:Z

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    iget-object v0, p0, LLk0;->I:LVc2;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, LLk0;->J:Ljava/util/Set;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public final w([Landroidx/media3/common/TrackGroup;)LVc2;
    .locals 7

    const/4 v0, 0x0

    move v1, v0

    :goto_0
    array-length v2, p1

    if-ge v1, v2, :cond_1

    aget-object v2, p1, v1

    iget v3, v2, Landroidx/media3/common/TrackGroup;->length:I

    new-array v3, v3, [Landroidx/media3/common/Format;

    move v4, v0

    :goto_1
    iget v5, v2, Landroidx/media3/common/TrackGroup;->length:I

    if-ge v4, v5, :cond_0

    invoke-virtual {v2, v4}, Landroidx/media3/common/TrackGroup;->getFormat(I)Landroidx/media3/common/Format;

    move-result-object v5

    iget-object v6, p0, LLk0;->g:LvX;

    invoke-interface {v6, v5}, LvX;->d(Landroidx/media3/common/Format;)I

    move-result v6

    invoke-virtual {v5, v6}, Landroidx/media3/common/Format;->copyWithCryptoType(I)Landroidx/media3/common/Format;

    move-result-object v5

    aput-object v5, v3, v4

    add-int/lit8 v4, v4, 0x1

    goto :goto_1

    :cond_0
    new-instance v4, Landroidx/media3/common/TrackGroup;

    iget-object v2, v2, Landroidx/media3/common/TrackGroup;->id:Ljava/lang/String;

    invoke-direct {v4, v2, v3}, Landroidx/media3/common/TrackGroup;-><init>(Ljava/lang/String;[Landroidx/media3/common/Format;)V

    aput-object v4, p1, v1

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_1
    new-instance v0, LVc2;

    invoke-direct {v0, p1}, LVc2;-><init>([Landroidx/media3/common/TrackGroup;)V

    return-object v0
.end method

.method public final y(I)V
    .locals 17

    move-object/from16 v0, p0

    iget-object v1, v0, LLk0;->j:LHS;

    invoke-virtual {v1}, LHS;->I()Z

    move-result v1

    const/4 v2, 0x1

    xor-int/2addr v1, v2

    invoke-static {v1}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    move/from16 v1, p1

    :goto_0
    iget-object v3, v0, LLk0;->n:Ljava/util/ArrayList;

    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v4

    const/4 v6, -0x1

    if-ge v1, v4, :cond_3

    move v4, v1

    :goto_1
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v7

    if-ge v4, v7, :cond_1

    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lrk0;

    iget-boolean v7, v7, Lrk0;->n:Z

    if-eqz v7, :cond_0

    goto :goto_3

    :cond_0
    add-int/lit8 v4, v4, 0x1

    goto :goto_1

    :cond_1
    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lrk0;

    const/4 v7, 0x0

    :goto_2
    iget-object v8, v0, LLk0;->v:[LKk0;

    array-length v8, v8

    if-ge v7, v8, :cond_4

    invoke-virtual {v4, v7}, Lrk0;->d(I)I

    move-result v8

    iget-object v9, v0, LLk0;->v:[LKk0;

    aget-object v9, v9, v7

    invoke-virtual {v9}, LnL1;->l()I

    move-result v9

    if-le v9, v8, :cond_2

    :goto_3
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_2
    add-int/lit8 v7, v7, 0x1

    goto :goto_2

    :cond_3
    move v1, v6

    :cond_4
    if-ne v1, v6, :cond_5

    return-void

    :cond_5
    invoke-virtual {v0}, LLk0;->z()Lrk0;

    move-result-object v4

    iget-wide v6, v4, Lzw;->h:J

    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lrk0;

    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v8

    invoke-static {v3, v1, v8}, Landroidx/media3/common/util/Util;->removeRange(Ljava/util/List;II)V

    const/4 v1, 0x0

    :goto_4
    iget-object v8, v0, LLk0;->v:[LKk0;

    array-length v8, v8

    if-ge v1, v8, :cond_c

    invoke-virtual {v4, v1}, Lrk0;->d(I)I

    move-result v8

    iget-object v9, v0, LLk0;->v:[LKk0;

    aget-object v9, v9, v1

    iget-object v10, v9, LnL1;->a:LkL1;

    invoke-virtual {v9, v8}, LnL1;->h(I)J

    move-result-wide v8

    iget v11, v10, LkL1;->b:I

    iget-wide v12, v10, LkL1;->g:J

    cmp-long v12, v8, v12

    if-gtz v12, :cond_6

    move v12, v2

    goto :goto_5

    :cond_6
    const/4 v12, 0x0

    :goto_5
    invoke-static {v12}, Landroidx/media3/common/util/Assertions;->checkArgument(Z)V

    iput-wide v8, v10, LkL1;->g:J

    const-wide/16 v12, 0x0

    cmp-long v12, v8, v12

    if-eqz v12, :cond_7

    iget-object v12, v10, LkL1;->d:LjL1;

    iget-wide v13, v12, LjL1;->a:J

    cmp-long v8, v8, v13

    if-nez v8, :cond_8

    :cond_7
    move-wide v15, v6

    goto :goto_7

    :cond_8
    :goto_6
    iget-wide v8, v10, LkL1;->g:J

    iget-wide v13, v12, LjL1;->b:J

    cmp-long v8, v8, v13

    if-lez v8, :cond_9

    iget-object v12, v12, LjL1;->d:LjL1;

    goto :goto_6

    :cond_9
    iget-object v8, v12, LjL1;->d:LjL1;

    invoke-static {v8}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, LjL1;

    invoke-virtual {v10, v8}, LkL1;->a(LjL1;)V

    new-instance v9, LjL1;

    iget-wide v13, v12, LjL1;->b:J

    invoke-direct {v9, v13, v14, v11}, LjL1;-><init>(JI)V

    iput-object v9, v12, LjL1;->d:LjL1;

    iget-wide v13, v10, LkL1;->g:J

    move-wide v15, v6

    iget-wide v5, v12, LjL1;->b:J

    cmp-long v5, v13, v5

    if-nez v5, :cond_a

    move-object v12, v9

    :cond_a
    iput-object v12, v10, LkL1;->f:LjL1;

    iget-object v5, v10, LkL1;->e:LjL1;

    if-ne v5, v8, :cond_b

    iput-object v9, v10, LkL1;->e:LjL1;

    goto :goto_8

    :goto_7
    iget-object v5, v10, LkL1;->d:LjL1;

    invoke-virtual {v10, v5}, LkL1;->a(LjL1;)V

    new-instance v5, LjL1;

    iget-wide v6, v10, LkL1;->g:J

    invoke-direct {v5, v6, v7, v11}, LjL1;-><init>(JI)V

    iput-object v5, v10, LkL1;->d:LjL1;

    iput-object v5, v10, LkL1;->e:LjL1;

    iput-object v5, v10, LkL1;->f:LjL1;

    :cond_b
    :goto_8
    add-int/lit8 v1, v1, 0x1

    move-wide v6, v15

    goto :goto_4

    :cond_c
    move-wide v15, v6

    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_d

    iget-wide v1, v0, LLk0;->P:J

    iput-wide v1, v0, LLk0;->Q:J

    :goto_9
    const/4 v1, 0x0

    goto :goto_a

    :cond_d
    invoke-static {v3}, LsC2;->C(Ljava/lang/Iterable;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lrk0;

    iput-boolean v2, v1, Lrk0;->J:Z

    goto :goto_9

    :goto_a
    iput-boolean v1, v0, LLk0;->T:Z

    iget v7, v0, LLk0;->A:I

    iget-wide v1, v4, Lzw;->g:J

    new-instance v5, LhY0;

    invoke-static {v1, v2}, Landroidx/media3/common/util/Util;->usToMs(J)J

    move-result-wide v11

    invoke-static/range {v15 .. v16}, Landroidx/media3/common/util/Util;->usToMs(J)J

    move-result-wide v13

    const/4 v6, 0x1

    const/4 v8, 0x0

    const/4 v9, 0x3

    const/4 v10, 0x0

    invoke-direct/range {v5 .. v14}, LhY0;-><init>(IILandroidx/media3/common/Format;ILjava/lang/Object;JJ)V

    iget-object v1, v0, LLk0;->k:LwY0;

    invoke-virtual {v1, v5}, LwY0;->j(LhY0;)V

    return-void
.end method

.method public final z()Lrk0;
    .locals 2

    iget-object v0, p0, LLk0;->n:Ljava/util/ArrayList;

    const/4 v1, 0x1

    invoke-static {v1, v0}, Lvk;->g(ILjava/util/ArrayList;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lrk0;

    return-object v0
.end method
