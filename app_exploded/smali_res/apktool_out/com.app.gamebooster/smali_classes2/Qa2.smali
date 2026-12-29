.class public final LQa2;
.super LVa2;
.source "SourceFile"


# virtual methods
.method public final b(Ljava/time/Instant;)V
    .locals 6

    invoke-virtual {p0, p1}, LVa2;->c(Ljava/time/Instant;)V

    iget-wide v0, p0, LVa2;->b:J

    const-wide/high16 v2, -0x4000000000000000L    # -2.0

    or-long/2addr v0, v2

    const-wide/16 v2, 0x1

    add-long/2addr v0, v2

    iput-wide v0, p0, LVa2;->b:J

    const-wide/16 v4, 0x0

    cmp-long p1, v0, v4

    if-nez p1, :cond_0

    iget-wide v0, p0, LVa2;->a:J

    const-wide/32 v4, 0xf000

    or-long/2addr v0, v4

    add-long/2addr v0, v2

    iput-wide v0, p0, LVa2;->a:J

    :cond_0
    return-void
.end method
