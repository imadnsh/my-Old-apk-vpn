.class public abstract LVa2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/function/Function;


# static fields
.field public static final f:I


# instance fields
.field public a:J

.field public b:J

.field public final c:LC;

.field public final d:Ljava/util/function/Supplier;

.field public final e:Ljava/util/concurrent/locks/ReentrantLock;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    invoke-static {}, Ljava/time/Clock;->systemUTC()Ljava/time/Clock;

    move-result-object v0

    const/4 v1, 0x0

    move v2, v1

    :goto_0
    const/4 v3, 0x3

    if-ge v1, v3, :cond_1

    invoke-virtual {v0}, Ljava/time/Clock;->instant()Ljava/time/Instant;

    move-result-object v3

    invoke-virtual {v3}, Ljava/time/Instant;->getNano()I

    move-result v3

    const v4, 0xf4240

    rem-int/2addr v3, v4

    if-eqz v3, :cond_0

    const/4 v3, 0x2

    goto :goto_1

    :cond_0
    const/4 v3, 0x1

    :goto_1
    invoke-static {v2, v3}, Ljava/lang/Math;->max(II)I

    move-result v2

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_1
    sput v2, LVa2;->f:I

    return-void
.end method

.method public constructor <init>(LC;Ljava/util/function/Supplier;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-wide/16 v0, 0x0

    iput-wide v0, p0, LVa2;->a:J

    iput-wide v0, p0, LVa2;->b:J

    new-instance v0, Ljava/util/concurrent/locks/ReentrantLock;

    invoke-direct {v0}, Ljava/util/concurrent/locks/ReentrantLock;-><init>()V

    iput-object v0, p0, LVa2;->e:Ljava/util/concurrent/locks/ReentrantLock;

    iput-object p1, p0, LVa2;->c:LC;

    iput-object p2, p0, LVa2;->d:Ljava/util/function/Supplier;

    invoke-interface {p2}, Ljava/util/function/Supplier;->get()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/time/Instant;

    invoke-virtual {p0, p1}, LVa2;->d(Ljava/time/Instant;)V

    return-void
.end method


# virtual methods
.method public final a(Ljava/time/Instant;)Ljava/util/UUID;
    .locals 9

    iget-object v0, p0, LVa2;->e:Ljava/util/concurrent/locks/ReentrantLock;

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantLock;->lock()V

    if-eqz p1, :cond_0

    :try_start_0
    invoke-virtual {p0, p1}, LVa2;->d(Ljava/time/Instant;)V

    new-instance p1, Ljava/util/UUID;

    iget-wide v1, p0, LVa2;->a:J

    iget-wide v3, p0, LVa2;->b:J

    invoke-direct {p1, v1, v2, v3, v4}, Ljava/util/UUID;-><init>(JJ)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    return-object p1

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    :try_start_1
    iget-object p1, p0, LVa2;->d:Ljava/util/function/Supplier;

    invoke-interface {p1}, Ljava/util/function/Supplier;->get()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/time/Instant;

    iget-wide v1, p0, LVa2;->a:J

    const/16 v3, 0x10

    ushr-long/2addr v1, v3

    invoke-virtual {p1}, Ljava/time/Instant;->toEpochMilli()J

    move-result-wide v3

    sub-long v5, v1, v3

    invoke-static {v5, v6}, Ljava/lang/Math;->abs(J)J

    move-result-wide v5

    const-wide/16 v7, 0x3e8

    cmp-long v5, v7, v5

    if-lez v5, :cond_1

    invoke-static {v1, v2, v3, v4}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v3

    :cond_1
    cmp-long v1, v3, v1

    if-nez v1, :cond_2

    invoke-virtual {p0, p1}, LVa2;->b(Ljava/time/Instant;)V

    goto :goto_0

    :cond_2
    invoke-virtual {p0, p1}, LVa2;->d(Ljava/time/Instant;)V

    :goto_0
    new-instance p1, Ljava/util/UUID;

    iget-wide v1, p0, LVa2;->a:J

    iget-wide v3, p0, LVa2;->b:J

    invoke-direct {p1, v1, v2, v3, v4}, Ljava/util/UUID;-><init>(JJ)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    return-object p1

    :goto_1
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    throw p1
.end method

.method public final bridge synthetic apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Ljava/time/Instant;

    invoke-virtual {p0, p1}, LVa2;->a(Ljava/time/Instant;)Ljava/util/UUID;

    move-result-object p1

    return-object p1
.end method

.method public abstract b(Ljava/time/Instant;)V
.end method

.method public final c(Ljava/time/Instant;)V
    .locals 8

    sget v0, LVa2;->f:I

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    return-void

    :cond_0
    invoke-virtual {p1}, Ljava/time/Instant;->getNano()I

    move-result p1

    int-to-long v0, p1

    const-wide/32 v2, 0xf4240

    rem-long/2addr v0, v2

    const/16 p1, 0xc

    shl-long/2addr v0, p1

    div-long/2addr v0, v2

    iget-wide v2, p0, LVa2;->a:J

    const-wide/32 v4, -0xf001

    and-long/2addr v4, v2

    const-wide/32 v6, -0x10000

    and-long/2addr v2, v6

    const-wide/16 v6, 0xfff

    and-long/2addr v0, v6

    or-long/2addr v0, v2

    cmp-long p1, v0, v4

    if-lez p1, :cond_1

    move-wide v4, v0

    :cond_1
    iput-wide v4, p0, LVa2;->a:J

    return-void
.end method

.method public final d(Ljava/time/Instant;)V
    .locals 5

    invoke-virtual {p1}, Ljava/time/Instant;->toEpochMilli()J

    move-result-wide v0

    const/16 v2, 0x10

    shl-long/2addr v0, v2

    iput-wide v0, p0, LVa2;->a:J

    iget-object v0, p0, LVa2;->c:LC;

    invoke-interface {v0}, LC;->nextLong()J

    move-result-wide v1

    iput-wide v1, p0, LVa2;->b:J

    sget v1, LVa2;->f:I

    const/4 v2, 0x1

    if-ne v1, v2, :cond_0

    iget-wide v1, p0, LVa2;->a:J

    const-wide/32 v3, -0x10000

    and-long/2addr v1, v3

    const/4 p1, 0x2

    invoke-interface {v0, p1}, LC;->F(I)J

    move-result-wide v3

    or-long v0, v1, v3

    iput-wide v0, p0, LVa2;->a:J

    return-void

    :cond_0
    invoke-virtual {p0, p1}, LVa2;->c(Ljava/time/Instant;)V

    return-void
.end method
