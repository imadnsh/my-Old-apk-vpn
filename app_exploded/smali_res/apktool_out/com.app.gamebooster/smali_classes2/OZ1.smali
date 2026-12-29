.class public final LOZ1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lp50;


# instance fields
.field public final a:Lp50;

.field public final b:J


# direct methods
.method public constructor <init>(Lp50;J)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LOZ1;->a:Lp50;

    invoke-interface {p1}, Lp50;->getPosition()J

    move-result-wide v0

    cmp-long p1, v0, p2

    if-ltz p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    invoke-static {p1}, Landroidx/media3/common/util/Assertions;->checkArgument(Z)V

    iput-wide p2, p0, LOZ1;->b:J

    return-void
.end method


# virtual methods
.method public final a([BIIZ)Z
    .locals 1

    iget-object v0, p0, LOZ1;->a:Lp50;

    invoke-interface {v0, p1, p2, p3, p4}, Lp50;->a([BIIZ)Z

    move-result p1

    return p1
.end method

.method public final b()V
    .locals 1

    iget-object v0, p0, LOZ1;->a:Lp50;

    invoke-interface {v0}, Lp50;->b()V

    return-void
.end method

.method public final c([BIIZ)Z
    .locals 1

    const/4 p2, 0x0

    iget-object v0, p0, LOZ1;->a:Lp50;

    invoke-interface {v0, p1, p2, p3, p4}, Lp50;->c([BIIZ)Z

    move-result p1

    return p1
.end method

.method public final d(I[BI)V
    .locals 1

    iget-object v0, p0, LOZ1;->a:Lp50;

    invoke-interface {v0, p1, p2, p3}, Lp50;->d(I[BI)V

    return-void
.end method

.method public final e()J
    .locals 4

    iget-object v0, p0, LOZ1;->a:Lp50;

    invoke-interface {v0}, Lp50;->e()J

    move-result-wide v0

    iget-wide v2, p0, LOZ1;->b:J

    sub-long/2addr v0, v2

    return-wide v0
.end method

.method public final f(I)V
    .locals 1

    iget-object v0, p0, LOZ1;->a:Lp50;

    invoke-interface {v0, p1}, Lp50;->f(I)V

    return-void
.end method

.method public final g(I[BI)I
    .locals 1

    iget-object v0, p0, LOZ1;->a:Lp50;

    invoke-interface {v0, p1, p2, p3}, Lp50;->g(I[BI)I

    move-result p1

    return p1
.end method

.method public final getLength()J
    .locals 4

    iget-object v0, p0, LOZ1;->a:Lp50;

    invoke-interface {v0}, Lp50;->getLength()J

    move-result-wide v0

    iget-wide v2, p0, LOZ1;->b:J

    sub-long/2addr v0, v2

    return-wide v0
.end method

.method public final getPosition()J
    .locals 4

    iget-object v0, p0, LOZ1;->a:Lp50;

    invoke-interface {v0}, Lp50;->getPosition()J

    move-result-wide v0

    iget-wide v2, p0, LOZ1;->b:J

    sub-long/2addr v0, v2

    return-wide v0
.end method

.method public final h(I)I
    .locals 1

    iget-object v0, p0, LOZ1;->a:Lp50;

    invoke-interface {v0, p1}, Lp50;->h(I)I

    move-result p1

    return p1
.end method

.method public final i(I)V
    .locals 1

    iget-object v0, p0, LOZ1;->a:Lp50;

    invoke-interface {v0, p1}, Lp50;->i(I)V

    return-void
.end method

.method public final read([BII)I
    .locals 1

    iget-object v0, p0, LOZ1;->a:Lp50;

    invoke-interface {v0, p1, p2, p3}, Landroidx/media3/common/DataReader;->read([BII)I

    move-result p1

    return p1
.end method

.method public final readFully([BII)V
    .locals 1

    iget-object v0, p0, LOZ1;->a:Lp50;

    invoke-interface {v0, p1, p2, p3}, Lp50;->readFully([BII)V

    return-void
.end method
