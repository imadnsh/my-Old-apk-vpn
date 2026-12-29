.class public final LrP;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/lang/String;

.field public b:I

.field public c:J

.field public final d:LrY0;

.field public e:Z

.field public f:Z

.field public final synthetic g:LsP;


# direct methods
.method public constructor <init>(LsP;Ljava/lang/String;ILrY0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LrP;->g:LsP;

    iput-object p2, p0, LrP;->a:Ljava/lang/String;

    iput p3, p0, LrP;->b:I

    if-nez p4, :cond_0

    const-wide/16 p1, -0x1

    goto :goto_0

    :cond_0
    iget-wide p1, p4, LrY0;->d:J

    :goto_0
    iput-wide p1, p0, LrP;->c:J

    if-eqz p4, :cond_1

    invoke-virtual {p4}, LrY0;->b()Z

    move-result p1

    if-eqz p1, :cond_1

    iput-object p4, p0, LrP;->d:LrY0;

    :cond_1
    return-void
.end method


# virtual methods
.method public final a(LN7;)Z
    .locals 9

    iget-object v0, p1, LN7;->d:LrY0;

    iget-object v1, p1, LN7;->b:Landroidx/media3/common/Timeline;

    iget-object v2, p1, LN7;->d:LrY0;

    const/4 v3, 0x1

    const/4 v4, 0x0

    if-nez v0, :cond_1

    iget v0, p0, LrP;->b:I

    iget p1, p1, LN7;->c:I

    if-eq v0, p1, :cond_0

    return v3

    :cond_0
    return v4

    :cond_1
    iget-wide v5, p0, LrP;->c:J

    const-wide/16 v7, -0x1

    cmp-long p1, v5, v7

    if-nez p1, :cond_2

    return v4

    :cond_2
    iget-wide v7, v0, LrY0;->d:J

    cmp-long p1, v7, v5

    if-lez p1, :cond_3

    return v3

    :cond_3
    iget-object p1, p0, LrP;->d:LrY0;

    if-nez p1, :cond_4

    return v4

    :cond_4
    iget-object v0, v0, LrY0;->a:Ljava/lang/Object;

    invoke-virtual {v1, v0}, Landroidx/media3/common/Timeline;->getIndexOfPeriod(Ljava/lang/Object;)I

    move-result v0

    iget-object v5, p1, LrY0;->a:Ljava/lang/Object;

    invoke-virtual {v1, v5}, Landroidx/media3/common/Timeline;->getIndexOfPeriod(Ljava/lang/Object;)I

    move-result v1

    iget-wide v5, v2, LrY0;->d:J

    iget-wide v7, p1, LrY0;->d:J

    cmp-long v5, v5, v7

    if-ltz v5, :cond_c

    if-ge v0, v1, :cond_5

    goto :goto_2

    :cond_5
    if-le v0, v1, :cond_6

    return v3

    :cond_6
    invoke-virtual {v2}, LrY0;->b()Z

    move-result v0

    if-eqz v0, :cond_9

    iget v0, v2, LrY0;->b:I

    iget v1, v2, LrY0;->c:I

    iget v2, p1, LrY0;->b:I

    if-gt v0, v2, :cond_8

    if-ne v0, v2, :cond_7

    iget p1, p1, LrY0;->c:I

    if-le v1, p1, :cond_7

    goto :goto_0

    :cond_7
    return v4

    :cond_8
    :goto_0
    return v3

    :cond_9
    iget v0, v2, LrY0;->e:I

    const/4 v1, -0x1

    if-eq v0, v1, :cond_b

    iget p1, p1, LrY0;->b:I

    if-le v0, p1, :cond_a

    goto :goto_1

    :cond_a
    return v4

    :cond_b
    :goto_1
    return v3

    :cond_c
    :goto_2
    return v4
.end method

.method public final b(Landroidx/media3/common/Timeline;Landroidx/media3/common/Timeline;)Z
    .locals 5

    iget v0, p0, LrP;->b:I

    invoke-virtual {p1}, Landroidx/media3/common/Timeline;->getWindowCount()I

    move-result v1

    const/4 v2, -0x1

    if-lt v0, v1, :cond_1

    invoke-virtual {p2}, Landroidx/media3/common/Timeline;->getWindowCount()I

    move-result p1

    if-ge v0, p1, :cond_0

    goto :goto_1

    :cond_0
    move v0, v2

    goto :goto_1

    :cond_1
    iget-object v1, p0, LrP;->g:LsP;

    iget-object v3, v1, LsP;->a:Landroidx/media3/common/Timeline$Window;

    iget-object v4, v1, LsP;->a:Landroidx/media3/common/Timeline$Window;

    invoke-virtual {p1, v0, v3}, Landroidx/media3/common/Timeline;->getWindow(ILandroidx/media3/common/Timeline$Window;)Landroidx/media3/common/Timeline$Window;

    iget v0, v4, Landroidx/media3/common/Timeline$Window;->firstPeriodIndex:I

    :goto_0
    iget v3, v4, Landroidx/media3/common/Timeline$Window;->lastPeriodIndex:I

    if-gt v0, v3, :cond_0

    invoke-virtual {p1, v0}, Landroidx/media3/common/Timeline;->getUidOfPeriod(I)Ljava/lang/Object;

    move-result-object v3

    invoke-virtual {p2, v3}, Landroidx/media3/common/Timeline;->getIndexOfPeriod(Ljava/lang/Object;)I

    move-result v3

    if-eq v3, v2, :cond_2

    iget-object p1, v1, LsP;->b:Landroidx/media3/common/Timeline$Period;

    invoke-virtual {p2, v3, p1}, Landroidx/media3/common/Timeline;->getPeriod(ILandroidx/media3/common/Timeline$Period;)Landroidx/media3/common/Timeline$Period;

    move-result-object p1

    iget v0, p1, Landroidx/media3/common/Timeline$Period;->windowIndex:I

    goto :goto_1

    :cond_2
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :goto_1
    iput v0, p0, LrP;->b:I

    const/4 p1, 0x0

    if-ne v0, v2, :cond_3

    return p1

    :cond_3
    const/4 v0, 0x1

    iget-object v1, p0, LrP;->d:LrY0;

    if-nez v1, :cond_4

    return v0

    :cond_4
    iget-object v1, v1, LrY0;->a:Ljava/lang/Object;

    invoke-virtual {p2, v1}, Landroidx/media3/common/Timeline;->getIndexOfPeriod(Ljava/lang/Object;)I

    move-result p2

    if-eq p2, v2, :cond_5

    return v0

    :cond_5
    return p1
.end method
