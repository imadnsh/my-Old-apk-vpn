.class public final LqT1;
.super Lc2;
.source "SourceFile"


# instance fields
.field public a:J

.field public b:Lnu;


# virtual methods
.method public final a(Lb2;)Z
    .locals 4

    check-cast p1, LpT1;

    iget-wide v0, p0, LqT1;->a:J

    const-wide/16 v2, 0x0

    cmp-long v0, v0, v2

    if-ltz v0, :cond_0

    const/4 p1, 0x0

    return p1

    :cond_0
    iget-wide v0, p1, LpT1;->i:J

    iget-wide v2, p1, LpT1;->j:J

    cmp-long v2, v0, v2

    if-gez v2, :cond_1

    iput-wide v0, p1, LpT1;->j:J

    :cond_1
    iput-wide v0, p0, LqT1;->a:J

    const/4 p1, 0x1

    return p1
.end method

.method public final b(Lb2;)[LyF;
    .locals 4

    check-cast p1, LpT1;

    iget-wide v0, p0, LqT1;->a:J

    const-wide/16 v2, -0x1

    iput-wide v2, p0, LqT1;->a:J

    const/4 v2, 0x0

    iput-object v2, p0, LqT1;->b:Lnu;

    invoke-virtual {p1, v0, v1}, LpT1;->u(J)[LyF;

    move-result-object p1

    return-object p1
.end method
