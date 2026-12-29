.class public final LEp1;
.super Lp0;
.source "SourceFile"


# instance fields
.field public final d:I

.field public final e:I

.field public final f:[I

.field public final g:[I

.field public final h:[Landroidx/media3/common/Timeline;

.field public final i:[Ljava/lang/Object;

.field public final j:Ljava/util/HashMap;


# direct methods
.method public constructor <init>(Ljava/util/Collection;LWT1;)V
    .locals 6

    .line 17
    invoke-interface {p1}, Ljava/util/Collection;->size()I

    move-result v0

    new-array v0, v0, [Landroidx/media3/common/Timeline;

    .line 18
    invoke-interface {p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v1

    const/4 v2, 0x0

    move v3, v2

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LyY0;

    add-int/lit8 v5, v3, 0x1

    .line 19
    invoke-interface {v4}, LyY0;->getTimeline()Landroidx/media3/common/Timeline;

    move-result-object v4

    aput-object v4, v0, v3

    move v3, v5

    goto :goto_0

    .line 20
    :cond_0
    invoke-interface {p1}, Ljava/util/Collection;->size()I

    move-result v1

    new-array v1, v1, [Ljava/lang/Object;

    .line 21
    invoke-interface {p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LyY0;

    add-int/lit8 v4, v2, 0x1

    .line 22
    invoke-interface {v3}, LyY0;->getUid()Ljava/lang/Object;

    move-result-object v3

    aput-object v3, v1, v2

    move v2, v4

    goto :goto_1

    .line 23
    :cond_1
    invoke-direct {p0, v0, v1, p2}, LEp1;-><init>([Landroidx/media3/common/Timeline;[Ljava/lang/Object;LWT1;)V

    return-void
.end method

.method public constructor <init>([Landroidx/media3/common/Timeline;[Ljava/lang/Object;LWT1;)V
    .locals 7

    .line 1
    invoke-direct {p0, p3}, Lp0;-><init>(LWT1;)V

    .line 2
    array-length p3, p1

    .line 3
    iput-object p1, p0, LEp1;->h:[Landroidx/media3/common/Timeline;

    .line 4
    new-array v0, p3, [I

    iput-object v0, p0, LEp1;->f:[I

    .line 5
    new-array p3, p3, [I

    iput-object p3, p0, LEp1;->g:[I

    .line 6
    iput-object p2, p0, LEp1;->i:[Ljava/lang/Object;

    .line 7
    new-instance p3, Ljava/util/HashMap;

    invoke-direct {p3}, Ljava/util/HashMap;-><init>()V

    iput-object p3, p0, LEp1;->j:Ljava/util/HashMap;

    .line 8
    array-length p3, p1

    const/4 v0, 0x0

    move v1, v0

    move v2, v1

    move v3, v2

    :goto_0
    if-ge v0, p3, :cond_0

    aget-object v4, p1, v0

    .line 9
    iget-object v5, p0, LEp1;->h:[Landroidx/media3/common/Timeline;

    aput-object v4, v5, v3

    .line 10
    iget-object v5, p0, LEp1;->g:[I

    aput v1, v5, v3

    .line 11
    iget-object v5, p0, LEp1;->f:[I

    aput v2, v5, v3

    .line 12
    invoke-virtual {v4}, Landroidx/media3/common/Timeline;->getWindowCount()I

    move-result v4

    add-int/2addr v1, v4

    .line 13
    iget-object v4, p0, LEp1;->h:[Landroidx/media3/common/Timeline;

    aget-object v4, v4, v3

    invoke-virtual {v4}, Landroidx/media3/common/Timeline;->getPeriodCount()I

    move-result v4

    add-int/2addr v2, v4

    .line 14
    iget-object v4, p0, LEp1;->j:Ljava/util/HashMap;

    aget-object v5, p2, v3

    add-int/lit8 v6, v3, 0x1

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-virtual {v4, v5, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    add-int/lit8 v0, v0, 0x1

    move v3, v6

    goto :goto_0

    .line 15
    :cond_0
    iput v1, p0, LEp1;->d:I

    .line 16
    iput v2, p0, LEp1;->e:I

    return-void
.end method


# virtual methods
.method public final getPeriodCount()I
    .locals 1

    iget v0, p0, LEp1;->e:I

    return v0
.end method

.method public final getWindowCount()I
    .locals 1

    iget v0, p0, LEp1;->d:I

    return v0
.end method
