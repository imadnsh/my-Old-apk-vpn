.class public final LTZ0;
.super LoC;
.source "SourceFile"


# static fields
.field public static final r:Landroidx/media3/common/MediaItem;


# instance fields
.field public final k:[LtY0;

.field public final l:[Landroidx/media3/common/Timeline;

.field public final m:Ljava/util/ArrayList;

.field public final n:LyV0;

.field public o:I

.field public p:[[J

.field public q:Landroidx/media3/exoplayer/source/MergingMediaSource$IllegalMergeException;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Landroidx/media3/common/MediaItem$Builder;

    invoke-direct {v0}, Landroidx/media3/common/MediaItem$Builder;-><init>()V

    const-string v1, "MergingMediaSource"

    invoke-virtual {v0, v1}, Landroidx/media3/common/MediaItem$Builder;->setMediaId(Ljava/lang/String;)Landroidx/media3/common/MediaItem$Builder;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/media3/common/MediaItem$Builder;->build()Landroidx/media3/common/MediaItem;

    move-result-object v0

    sput-object v0, LTZ0;->r:Landroidx/media3/common/MediaItem;

    return-void
.end method

.method public varargs constructor <init>([LtY0;)V
    .locals 2

    new-instance v0, LyV0;

    const/16 v1, 0x12

    invoke-direct {v0, v1}, LyV0;-><init>(I)V

    invoke-direct {p0}, LoC;-><init>()V

    iput-object p1, p0, LTZ0;->k:[LtY0;

    iput-object v0, p0, LTZ0;->n:LyV0;

    new-instance v0, Ljava/util/ArrayList;

    invoke-static {p1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v0, p0, LTZ0;->m:Ljava/util/ArrayList;

    const/4 v0, -0x1

    iput v0, p0, LTZ0;->o:I

    array-length p1, p1

    new-array p1, p1, [Landroidx/media3/common/Timeline;

    iput-object p1, p0, LTZ0;->l:[Landroidx/media3/common/Timeline;

    const/4 p1, 0x0

    new-array p1, p1, [[J

    iput-object p1, p0, LTZ0;->p:[[J

    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    const-string p1, "expectedKeys"

    const/16 v0, 0x8

    invoke-static {v0, p1}, LCg2;->y(ILjava/lang/String;)V

    const/4 p1, 0x2

    const-string v1, "expectedValuesPerKey"

    invoke-static {p1, v1}, LCg2;->y(ILjava/lang/String;)V

    invoke-static {v0}, LGA;->a(I)LGA;

    move-result-object p1

    new-instance v0, La31;

    invoke-direct {v0}, La31;-><init>()V

    new-instance v1, Lb31;

    invoke-direct {v1, p1}, Lb31;-><init>(Ljava/util/Map;)V

    iput-object v0, v1, Lb31;->f:La31;

    return-void
.end method


# virtual methods
.method public final a()Landroidx/media3/common/MediaItem;
    .locals 2

    iget-object v0, p0, LTZ0;->k:[LtY0;

    array-length v1, v0

    if-lez v1, :cond_0

    const/4 v1, 0x0

    aget-object v0, v0, v1

    invoke-interface {v0}, LtY0;->a()Landroidx/media3/common/MediaItem;

    move-result-object v0

    return-object v0

    :cond_0
    sget-object v0, LTZ0;->r:Landroidx/media3/common/MediaItem;

    return-object v0
.end method

.method public final b(Landroidx/media3/common/MediaItem;)V
    .locals 2

    iget-object v0, p0, LTZ0;->k:[LtY0;

    const/4 v1, 0x0

    aget-object v0, v0, v1

    invoke-interface {v0, p1}, LtY0;->b(Landroidx/media3/common/MediaItem;)V

    return-void
.end method

.method public final c(LrY0;LQM;J)LmY0;
    .locals 11

    iget-object v0, p0, LTZ0;->k:[LtY0;

    array-length v1, v0

    new-array v2, v1, [LmY0;

    iget-object v3, p0, LTZ0;->l:[Landroidx/media3/common/Timeline;

    const/4 v4, 0x0

    aget-object v5, v3, v4

    iget-object v6, p1, LrY0;->a:Ljava/lang/Object;

    invoke-virtual {v5, v6}, Landroidx/media3/common/Timeline;->getIndexOfPeriod(Ljava/lang/Object;)I

    move-result v5

    :goto_0
    if-ge v4, v1, :cond_0

    aget-object v6, v3, v4

    invoke-virtual {v6, v5}, Landroidx/media3/common/Timeline;->getUidOfPeriod(I)Ljava/lang/Object;

    move-result-object v6

    invoke-virtual {p1, v6}, LrY0;->a(Ljava/lang/Object;)LrY0;

    move-result-object v6

    aget-object v7, v0, v4

    iget-object v8, p0, LTZ0;->p:[[J

    aget-object v8, v8, v5

    aget-wide v9, v8, v4

    sub-long v8, p3, v9

    invoke-interface {v7, v6, p2, v8, v9}, LtY0;->c(LrY0;LQM;J)LmY0;

    move-result-object v6

    aput-object v6, v2, v4

    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_0
    new-instance p1, LSZ0;

    iget-object p2, p0, LTZ0;->p:[[J

    aget-object p2, p2, v5

    iget-object p3, p0, LTZ0;->n:LyV0;

    invoke-direct {p1, p3, p2, v2}, LSZ0;-><init>(LyV0;[J[LmY0;)V

    return-object p1
.end method

.method public final d()V
    .locals 1

    iget-object v0, p0, LTZ0;->q:Landroidx/media3/exoplayer/source/MergingMediaSource$IllegalMergeException;

    if-nez v0, :cond_0

    invoke-super {p0}, LoC;->d()V

    return-void

    :cond_0
    throw v0
.end method

.method public final g(Landroidx/media3/common/MediaItem;)Z
    .locals 3

    iget-object v0, p0, LTZ0;->k:[LtY0;

    array-length v1, v0

    const/4 v2, 0x0

    if-lez v1, :cond_0

    aget-object v0, v0, v2

    invoke-interface {v0, p1}, LtY0;->g(Landroidx/media3/common/MediaItem;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    return v2
.end method

.method public final h(LmY0;)V
    .locals 4

    check-cast p1, LSZ0;

    const/4 v0, 0x0

    :goto_0
    iget-object v1, p0, LTZ0;->k:[LtY0;

    array-length v2, v1

    if-ge v0, v2, :cond_1

    aget-object v1, v1, v0

    iget-object v2, p1, LSZ0;->a:[LmY0;

    aget-object v2, v2, v0

    instance-of v3, v2, LNa2;

    if-eqz v3, :cond_0

    check-cast v2, LNa2;

    iget-object v2, v2, LNa2;->a:LmY0;

    :cond_0
    invoke-interface {v1, v2}, LtY0;->h(LmY0;)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_1
    return-void
.end method

.method public final p(Lud2;)V
    .locals 2

    iput-object p1, p0, LoC;->j:Lud2;

    invoke-static {}, Landroidx/media3/common/util/Util;->createHandlerForCurrentLooper()Landroid/os/Handler;

    move-result-object p1

    iput-object p1, p0, LoC;->i:Landroid/os/Handler;

    const/4 p1, 0x0

    :goto_0
    iget-object v0, p0, LTZ0;->k:[LtY0;

    array-length v1, v0

    if-ge p1, v1, :cond_0

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    aget-object v0, v0, p1

    invoke-virtual {p0, v1, v0}, LoC;->z(Ljava/lang/Object;LtY0;)V

    add-int/lit8 p1, p1, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method

.method public final s()V
    .locals 2

    invoke-super {p0}, LoC;->s()V

    iget-object v0, p0, LTZ0;->l:[Landroidx/media3/common/Timeline;

    const/4 v1, 0x0

    invoke-static {v0, v1}, Ljava/util/Arrays;->fill([Ljava/lang/Object;Ljava/lang/Object;)V

    const/4 v0, -0x1

    iput v0, p0, LTZ0;->o:I

    iput-object v1, p0, LTZ0;->q:Landroidx/media3/exoplayer/source/MergingMediaSource$IllegalMergeException;

    iget-object v0, p0, LTZ0;->m:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    iget-object v1, p0, LTZ0;->k:[LtY0;

    invoke-static {v0, v1}, Ljava/util/Collections;->addAll(Ljava/util/Collection;[Ljava/lang/Object;)Z

    return-void
.end method

.method public final v(Ljava/lang/Object;LrY0;)LrY0;
    .locals 0

    check-cast p1, Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    if-nez p1, :cond_0

    return-object p2

    :cond_0
    const/4 p1, 0x0

    return-object p1
.end method

.method public final y(Ljava/lang/Object;LAm;Landroidx/media3/common/Timeline;)V
    .locals 6

    check-cast p1, Ljava/lang/Integer;

    iget-object v0, p0, LTZ0;->q:Landroidx/media3/exoplayer/source/MergingMediaSource$IllegalMergeException;

    if-eqz v0, :cond_0

    goto :goto_1

    :cond_0
    iget v0, p0, LTZ0;->o:I

    const/4 v1, -0x1

    if-ne v0, v1, :cond_1

    invoke-virtual {p3}, Landroidx/media3/common/Timeline;->getPeriodCount()I

    move-result v0

    iput v0, p0, LTZ0;->o:I

    goto :goto_0

    :cond_1
    invoke-virtual {p3}, Landroidx/media3/common/Timeline;->getPeriodCount()I

    move-result v0

    iget v1, p0, LTZ0;->o:I

    if-eq v0, v1, :cond_2

    new-instance p1, Landroidx/media3/exoplayer/source/MergingMediaSource$IllegalMergeException;

    invoke-direct {p1}, Ljava/io/IOException;-><init>()V

    iput-object p1, p0, LTZ0;->q:Landroidx/media3/exoplayer/source/MergingMediaSource$IllegalMergeException;

    return-void

    :cond_2
    :goto_0
    iget-object v0, p0, LTZ0;->p:[[J

    array-length v0, v0

    const/4 v1, 0x0

    iget-object v2, p0, LTZ0;->l:[Landroidx/media3/common/Timeline;

    if-nez v0, :cond_3

    iget v0, p0, LTZ0;->o:I

    array-length v3, v2

    const/4 v4, 0x2

    new-array v4, v4, [I

    const/4 v5, 0x1

    aput v3, v4, v5

    aput v0, v4, v1

    sget-object v0, Ljava/lang/Long;->TYPE:Ljava/lang/Class;

    invoke-static {v0, v4}, Ljava/lang/reflect/Array;->newInstance(Ljava/lang/Class;[I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [[J

    iput-object v0, p0, LTZ0;->p:[[J

    :cond_3
    iget-object v0, p0, LTZ0;->m:Ljava/util/ArrayList;

    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    aput-object p3, v2, p1

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result p1

    if-eqz p1, :cond_4

    aget-object p1, v2, v1

    invoke-virtual {p0, p1}, LAm;->q(Landroidx/media3/common/Timeline;)V

    :cond_4
    :goto_1
    return-void
.end method
