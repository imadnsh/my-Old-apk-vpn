.class public final LUa2;
.super LVa2;
.source "SourceFile"


# instance fields
.field public final g:Ljava/util/function/LongSupplier;


# direct methods
.method public constructor <init>(LC;Lx;Ljava/lang/Long;)V
    .locals 4

    invoke-direct {p0, p1, p2}, LVa2;-><init>(LC;Ljava/util/function/Supplier;)V

    invoke-virtual {p3}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    const-wide v2, 0xffffffffL

    cmp-long p2, v0, v2

    if-nez p2, :cond_1

    instance-of p2, p1, LD;

    if-eqz p2, :cond_0

    new-instance p2, LRa2;

    const/4 p3, 0x0

    invoke-direct {p2, p1, p3}, LRa2;-><init>(LC;I)V

    goto :goto_0

    :cond_0
    new-instance p2, LRa2;

    const/4 p3, 0x1

    invoke-direct {p2, p1, p3}, LRa2;-><init>(LC;I)V

    goto :goto_0

    :cond_1
    instance-of p2, p1, LD;

    if-eqz p2, :cond_2

    invoke-virtual {p3}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    long-to-double v0, v0

    invoke-static {v0, v1}, Ljava/lang/Math;->log(D)D

    move-result-wide v0

    const-wide/high16 v2, 0x4000000000000000L    # 2.0

    invoke-static {v2, v3}, Ljava/lang/Math;->log(D)D

    move-result-wide v2

    div-double/2addr v0, v2

    invoke-static {v0, v1}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v0

    double-to-int p2, v0

    const/16 v0, 0x8

    const/4 v1, 0x1

    invoke-static {p2, v1, v0, v1}, LLz;->d(IIII)I

    move-result p2

    new-instance v0, LSa2;

    invoke-direct {v0, p1, p2, p3}, LSa2;-><init>(LC;ILjava/lang/Long;)V

    move-object p2, v0

    goto :goto_0

    :cond_2
    new-instance p2, LTa2;

    invoke-direct {p2, p1, p3}, LTa2;-><init>(LC;Ljava/lang/Long;)V

    :goto_0
    iput-object p2, p0, LUa2;->g:Ljava/util/function/LongSupplier;

    return-void
.end method


# virtual methods
.method public final b(Ljava/time/Instant;)V
    .locals 4

    invoke-virtual {p0, p1}, LVa2;->c(Ljava/time/Instant;)V

    iget-wide v0, p0, LVa2;->b:J

    const-wide/high16 v2, -0x4000000000000000L    # -2.0

    or-long/2addr v0, v2

    iget-object p1, p0, LUa2;->g:Ljava/util/function/LongSupplier;

    invoke-interface {p1}, Ljava/util/function/LongSupplier;->getAsLong()J

    move-result-wide v2

    add-long/2addr v2, v0

    iput-wide v2, p0, LVa2;->b:J

    const-wide/16 v0, 0x0

    cmp-long p1, v2, v0

    if-nez p1, :cond_0

    iget-wide v0, p0, LVa2;->a:J

    const-wide/32 v2, 0xf000

    or-long/2addr v0, v2

    const-wide/16 v2, 0x1

    add-long/2addr v0, v2

    iput-wide v0, p0, LVa2;->a:J

    :cond_0
    return-void
.end method
