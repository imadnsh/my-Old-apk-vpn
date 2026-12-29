.class public abstract Lp0;
.super Landroidx/media3/common/Timeline;
.source "SourceFile"


# static fields
.field public static final synthetic c:I


# instance fields
.field public final a:I

.field public final b:LWT1;


# direct methods
.method public constructor <init>(LWT1;)V
    .locals 0

    invoke-direct {p0}, Landroidx/media3/common/Timeline;-><init>()V

    iput-object p1, p0, Lp0;->b:LWT1;

    check-cast p1, LVT1;

    iget-object p1, p1, LVT1;->b:[I

    array-length p1, p1

    iput p1, p0, Lp0;->a:I

    return-void
.end method


# virtual methods
.method public final a(IZ)I
    .locals 2

    const/4 v0, -0x1

    if-eqz p2, :cond_1

    iget-object p2, p0, Lp0;->b:LWT1;

    check-cast p2, LVT1;

    iget-object v1, p2, LVT1;->c:[I

    aget p1, v1, p1

    add-int/lit8 p1, p1, 0x1

    iget-object p2, p2, LVT1;->b:[I

    array-length v1, p2

    if-ge p1, v1, :cond_0

    aget p1, p2, p1

    return p1

    :cond_0
    return v0

    :cond_1
    iget p2, p0, Lp0;->a:I

    add-int/lit8 p2, p2, -0x1

    if-ge p1, p2, :cond_2

    add-int/lit8 p1, p1, 0x1

    return p1

    :cond_2
    return v0
.end method

.method public final b(IZ)I
    .locals 2

    const/4 v0, -0x1

    if-eqz p2, :cond_1

    iget-object p2, p0, Lp0;->b:LWT1;

    check-cast p2, LVT1;

    iget-object v1, p2, LVT1;->c:[I

    aget p1, v1, p1

    add-int/2addr p1, v0

    if-ltz p1, :cond_0

    iget-object p2, p2, LVT1;->b:[I

    aget p1, p2, p1

    return p1

    :cond_0
    return v0

    :cond_1
    if-lez p1, :cond_2

    add-int/lit8 p1, p1, -0x1

    return p1

    :cond_2
    return v0
.end method

.method public final getFirstWindowIndex(Z)I
    .locals 5

    iget v0, p0, Lp0;->a:I

    const/4 v1, -0x1

    if-nez v0, :cond_0

    goto :goto_1

    :cond_0
    const/4 v0, 0x0

    if-eqz p1, :cond_2

    iget-object v2, p0, Lp0;->b:LWT1;

    check-cast v2, LVT1;

    iget-object v2, v2, LVT1;->b:[I

    array-length v3, v2

    if-lez v3, :cond_1

    aget v0, v2, v0

    goto :goto_0

    :cond_1
    move v0, v1

    :cond_2
    :goto_0
    move-object v2, p0

    check-cast v2, LEp1;

    iget-object v3, v2, LEp1;->h:[Landroidx/media3/common/Timeline;

    aget-object v4, v3, v0

    invoke-virtual {v4}, Landroidx/media3/common/Timeline;->isEmpty()Z

    move-result v4

    if-eqz v4, :cond_3

    invoke-virtual {p0, v0, p1}, Lp0;->a(IZ)I

    move-result v0

    if-ne v0, v1, :cond_2

    :goto_1
    return v1

    :cond_3
    iget-object v1, v2, LEp1;->g:[I

    aget v1, v1, v0

    aget-object v0, v3, v0

    invoke-virtual {v0, p1}, Landroidx/media3/common/Timeline;->getFirstWindowIndex(Z)I

    move-result p1

    add-int/2addr p1, v1

    return p1
.end method

.method public final getIndexOfPeriod(Ljava/lang/Object;)I
    .locals 4

    instance-of v0, p1, Landroid/util/Pair;

    const/4 v1, -0x1

    if-nez v0, :cond_0

    goto :goto_1

    :cond_0
    check-cast p1, Landroid/util/Pair;

    iget-object v0, p1, Landroid/util/Pair;->first:Ljava/lang/Object;

    iget-object p1, p1, Landroid/util/Pair;->second:Ljava/lang/Object;

    move-object v2, p0

    check-cast v2, LEp1;

    iget-object v3, v2, LEp1;->j:Ljava/util/HashMap;

    invoke-virtual {v3, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    if-nez v0, :cond_1

    move v0, v1

    goto :goto_0

    :cond_1
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    :goto_0
    if-ne v0, v1, :cond_2

    goto :goto_1

    :cond_2
    iget-object v3, v2, LEp1;->h:[Landroidx/media3/common/Timeline;

    aget-object v3, v3, v0

    invoke-virtual {v3, p1}, Landroidx/media3/common/Timeline;->getIndexOfPeriod(Ljava/lang/Object;)I

    move-result p1

    if-ne p1, v1, :cond_3

    :goto_1
    return v1

    :cond_3
    iget-object v1, v2, LEp1;->f:[I

    aget v0, v1, v0

    add-int/2addr v0, p1

    return v0
.end method

.method public final getLastWindowIndex(Z)I
    .locals 5

    const/4 v0, -0x1

    iget v1, p0, Lp0;->a:I

    if-nez v1, :cond_0

    goto :goto_1

    :cond_0
    if-eqz p1, :cond_2

    iget-object v1, p0, Lp0;->b:LWT1;

    check-cast v1, LVT1;

    iget-object v1, v1, LVT1;->b:[I

    array-length v2, v1

    if-lez v2, :cond_1

    array-length v2, v1

    add-int/lit8 v2, v2, -0x1

    aget v1, v1, v2

    goto :goto_0

    :cond_1
    move v1, v0

    goto :goto_0

    :cond_2
    add-int/lit8 v1, v1, -0x1

    :cond_3
    :goto_0
    move-object v2, p0

    check-cast v2, LEp1;

    iget-object v3, v2, LEp1;->h:[Landroidx/media3/common/Timeline;

    aget-object v4, v3, v1

    invoke-virtual {v4}, Landroidx/media3/common/Timeline;->isEmpty()Z

    move-result v4

    if-eqz v4, :cond_4

    invoke-virtual {p0, v1, p1}, Lp0;->b(IZ)I

    move-result v1

    if-ne v1, v0, :cond_3

    :goto_1
    return v0

    :cond_4
    iget-object v0, v2, LEp1;->g:[I

    aget v0, v0, v1

    aget-object v1, v3, v1

    invoke-virtual {v1, p1}, Landroidx/media3/common/Timeline;->getLastWindowIndex(Z)I

    move-result p1

    add-int/2addr p1, v0

    return p1
.end method

.method public final getNextWindowIndex(IIZ)I
    .locals 7

    move-object v0, p0

    check-cast v0, LEp1;

    add-int/lit8 v1, p1, 0x1

    iget-object v2, v0, LEp1;->g:[I

    const/4 v3, 0x0

    invoke-static {v2, v1, v3, v3}, Landroidx/media3/common/util/Util;->binarySearchFloor([IIZZ)I

    move-result v1

    aget v4, v2, v1

    iget-object v0, v0, LEp1;->h:[Landroidx/media3/common/Timeline;

    aget-object v5, v0, v1

    sub-int/2addr p1, v4

    const/4 v6, 0x2

    if-ne p2, v6, :cond_0

    goto :goto_0

    :cond_0
    move v3, p2

    :goto_0
    invoke-virtual {v5, p1, v3, p3}, Landroidx/media3/common/Timeline;->getNextWindowIndex(IIZ)I

    move-result p1

    const/4 v3, -0x1

    if-eq p1, v3, :cond_1

    add-int/2addr v4, p1

    return v4

    :cond_1
    invoke-virtual {p0, v1, p3}, Lp0;->a(IZ)I

    move-result p1

    :goto_1
    if-eq p1, v3, :cond_2

    aget-object v1, v0, p1

    invoke-virtual {v1}, Landroidx/media3/common/Timeline;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-virtual {p0, p1, p3}, Lp0;->a(IZ)I

    move-result p1

    goto :goto_1

    :cond_2
    if-eq p1, v3, :cond_3

    aget p2, v2, p1

    aget-object p1, v0, p1

    invoke-virtual {p1, p3}, Landroidx/media3/common/Timeline;->getFirstWindowIndex(Z)I

    move-result p1

    add-int/2addr p1, p2

    return p1

    :cond_3
    if-ne p2, v6, :cond_4

    invoke-virtual {p0, p3}, Lp0;->getFirstWindowIndex(Z)I

    move-result p1

    return p1

    :cond_4
    return v3
.end method

.method public final getPeriod(ILandroidx/media3/common/Timeline$Period;Z)Landroidx/media3/common/Timeline$Period;
    .locals 5

    move-object v0, p0

    check-cast v0, LEp1;

    add-int/lit8 v1, p1, 0x1

    const/4 v2, 0x0

    iget-object v3, v0, LEp1;->f:[I

    invoke-static {v3, v1, v2, v2}, Landroidx/media3/common/util/Util;->binarySearchFloor([IIZZ)I

    move-result v1

    iget-object v2, v0, LEp1;->g:[I

    aget v2, v2, v1

    aget v3, v3, v1

    iget-object v4, v0, LEp1;->h:[Landroidx/media3/common/Timeline;

    aget-object v4, v4, v1

    sub-int/2addr p1, v3

    invoke-virtual {v4, p1, p2, p3}, Landroidx/media3/common/Timeline;->getPeriod(ILandroidx/media3/common/Timeline$Period;Z)Landroidx/media3/common/Timeline$Period;

    iget p1, p2, Landroidx/media3/common/Timeline$Period;->windowIndex:I

    add-int/2addr p1, v2

    iput p1, p2, Landroidx/media3/common/Timeline$Period;->windowIndex:I

    if-eqz p3, :cond_0

    iget-object p1, v0, LEp1;->i:[Ljava/lang/Object;

    aget-object p1, p1, v1

    iget-object p3, p2, Landroidx/media3/common/Timeline$Period;->uid:Ljava/lang/Object;

    invoke-static {p3}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p3

    invoke-static {p1, p3}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    move-result-object p1

    iput-object p1, p2, Landroidx/media3/common/Timeline$Period;->uid:Ljava/lang/Object;

    :cond_0
    return-object p2
.end method

.method public final getPeriodByUid(Ljava/lang/Object;Landroidx/media3/common/Timeline$Period;)Landroidx/media3/common/Timeline$Period;
    .locals 4

    move-object v0, p1

    check-cast v0, Landroid/util/Pair;

    iget-object v1, v0, Landroid/util/Pair;->first:Ljava/lang/Object;

    iget-object v0, v0, Landroid/util/Pair;->second:Ljava/lang/Object;

    move-object v2, p0

    check-cast v2, LEp1;

    iget-object v3, v2, LEp1;->j:Ljava/util/HashMap;

    invoke-virtual {v3, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    if-nez v1, :cond_0

    const/4 v1, -0x1

    goto :goto_0

    :cond_0
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    :goto_0
    iget-object v3, v2, LEp1;->g:[I

    aget v3, v3, v1

    iget-object v2, v2, LEp1;->h:[Landroidx/media3/common/Timeline;

    aget-object v1, v2, v1

    invoke-virtual {v1, v0, p2}, Landroidx/media3/common/Timeline;->getPeriodByUid(Ljava/lang/Object;Landroidx/media3/common/Timeline$Period;)Landroidx/media3/common/Timeline$Period;

    iget v0, p2, Landroidx/media3/common/Timeline$Period;->windowIndex:I

    add-int/2addr v0, v3

    iput v0, p2, Landroidx/media3/common/Timeline$Period;->windowIndex:I

    iput-object p1, p2, Landroidx/media3/common/Timeline$Period;->uid:Ljava/lang/Object;

    return-object p2
.end method

.method public final getPreviousWindowIndex(IIZ)I
    .locals 7

    move-object v0, p0

    check-cast v0, LEp1;

    add-int/lit8 v1, p1, 0x1

    iget-object v2, v0, LEp1;->g:[I

    const/4 v3, 0x0

    invoke-static {v2, v1, v3, v3}, Landroidx/media3/common/util/Util;->binarySearchFloor([IIZZ)I

    move-result v1

    aget v4, v2, v1

    iget-object v0, v0, LEp1;->h:[Landroidx/media3/common/Timeline;

    aget-object v5, v0, v1

    sub-int/2addr p1, v4

    const/4 v6, 0x2

    if-ne p2, v6, :cond_0

    goto :goto_0

    :cond_0
    move v3, p2

    :goto_0
    invoke-virtual {v5, p1, v3, p3}, Landroidx/media3/common/Timeline;->getPreviousWindowIndex(IIZ)I

    move-result p1

    const/4 v3, -0x1

    if-eq p1, v3, :cond_1

    add-int/2addr v4, p1

    return v4

    :cond_1
    invoke-virtual {p0, v1, p3}, Lp0;->b(IZ)I

    move-result p1

    :goto_1
    if-eq p1, v3, :cond_2

    aget-object v1, v0, p1

    invoke-virtual {v1}, Landroidx/media3/common/Timeline;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-virtual {p0, p1, p3}, Lp0;->b(IZ)I

    move-result p1

    goto :goto_1

    :cond_2
    if-eq p1, v3, :cond_3

    aget p2, v2, p1

    aget-object p1, v0, p1

    invoke-virtual {p1, p3}, Landroidx/media3/common/Timeline;->getLastWindowIndex(Z)I

    move-result p1

    add-int/2addr p1, p2

    return p1

    :cond_3
    if-ne p2, v6, :cond_4

    invoke-virtual {p0, p3}, Lp0;->getLastWindowIndex(Z)I

    move-result p1

    return p1

    :cond_4
    return v3
.end method

.method public final getUidOfPeriod(I)Ljava/lang/Object;
    .locals 4

    move-object v0, p0

    check-cast v0, LEp1;

    add-int/lit8 v1, p1, 0x1

    const/4 v2, 0x0

    iget-object v3, v0, LEp1;->f:[I

    invoke-static {v3, v1, v2, v2}, Landroidx/media3/common/util/Util;->binarySearchFloor([IIZZ)I

    move-result v1

    aget v2, v3, v1

    iget-object v3, v0, LEp1;->h:[Landroidx/media3/common/Timeline;

    aget-object v3, v3, v1

    sub-int/2addr p1, v2

    invoke-virtual {v3, p1}, Landroidx/media3/common/Timeline;->getUidOfPeriod(I)Ljava/lang/Object;

    move-result-object p1

    iget-object v0, v0, LEp1;->i:[Ljava/lang/Object;

    aget-object v0, v0, v1

    invoke-static {v0, p1}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    move-result-object p1

    return-object p1
.end method

.method public final getWindow(ILandroidx/media3/common/Timeline$Window;J)Landroidx/media3/common/Timeline$Window;
    .locals 5

    move-object v0, p0

    check-cast v0, LEp1;

    add-int/lit8 v1, p1, 0x1

    const/4 v2, 0x0

    iget-object v3, v0, LEp1;->g:[I

    invoke-static {v3, v1, v2, v2}, Landroidx/media3/common/util/Util;->binarySearchFloor([IIZZ)I

    move-result v1

    aget v2, v3, v1

    iget-object v3, v0, LEp1;->f:[I

    aget v3, v3, v1

    iget-object v4, v0, LEp1;->h:[Landroidx/media3/common/Timeline;

    aget-object v4, v4, v1

    sub-int/2addr p1, v2

    invoke-virtual {v4, p1, p2, p3, p4}, Landroidx/media3/common/Timeline;->getWindow(ILandroidx/media3/common/Timeline$Window;J)Landroidx/media3/common/Timeline$Window;

    iget-object p1, v0, LEp1;->i:[Ljava/lang/Object;

    aget-object p1, p1, v1

    sget-object p3, Landroidx/media3/common/Timeline$Window;->SINGLE_WINDOW_UID:Ljava/lang/Object;

    iget-object p4, p2, Landroidx/media3/common/Timeline$Window;->uid:Ljava/lang/Object;

    invoke-virtual {p3, p4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p3

    if-eqz p3, :cond_0

    goto :goto_0

    :cond_0
    iget-object p3, p2, Landroidx/media3/common/Timeline$Window;->uid:Ljava/lang/Object;

    invoke-static {p1, p3}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    move-result-object p1

    :goto_0
    iput-object p1, p2, Landroidx/media3/common/Timeline$Window;->uid:Ljava/lang/Object;

    iget p1, p2, Landroidx/media3/common/Timeline$Window;->firstPeriodIndex:I

    add-int/2addr p1, v3

    iput p1, p2, Landroidx/media3/common/Timeline$Window;->firstPeriodIndex:I

    iget p1, p2, Landroidx/media3/common/Timeline$Window;->lastPeriodIndex:I

    add-int/2addr p1, v3

    iput p1, p2, Landroidx/media3/common/Timeline$Window;->lastPeriodIndex:I

    return-object p2
.end method
