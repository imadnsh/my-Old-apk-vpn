.class public final LF80;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LDd1;


# instance fields
.field public a:LH80;

.field public b:LQz0;

.field public c:J

.field public d:J


# virtual methods
.method public final a(Lp50;)J
    .locals 6

    iget-wide v0, p0, LF80;->d:J

    const-wide/16 v2, 0x0

    cmp-long p1, v0, v2

    const-wide/16 v2, -0x1

    if-ltz p1, :cond_0

    const-wide/16 v4, 0x2

    add-long/2addr v0, v4

    neg-long v0, v0

    iput-wide v2, p0, LF80;->d:J

    return-wide v0

    :cond_0
    return-wide v2
.end method

.method public final b()LVO1;
    .locals 5

    iget-wide v0, p0, LF80;->c:J

    const-wide/16 v2, -0x1

    cmp-long v0, v0, v2

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    new-instance v0, Lgl;

    iget-object v1, p0, LF80;->a:LH80;

    iget-wide v2, p0, LF80;->c:J

    const/4 v4, 0x1

    invoke-direct {v0, v1, v2, v3, v4}, Lgl;-><init>(Ljava/lang/Object;JI)V

    return-object v0
.end method

.method public final c(J)V
    .locals 2

    iget-object v0, p0, LF80;->b:LQz0;

    iget-object v0, v0, LQz0;->a:Ljava/lang/Object;

    check-cast v0, [J

    const/4 v1, 0x1

    invoke-static {v0, p1, p2, v1, v1}, Landroidx/media3/common/util/Util;->binarySearchFloor([JJZZ)I

    move-result p1

    aget-wide p1, v0, p1

    iput-wide p1, p0, LF80;->d:J

    return-void
.end method
