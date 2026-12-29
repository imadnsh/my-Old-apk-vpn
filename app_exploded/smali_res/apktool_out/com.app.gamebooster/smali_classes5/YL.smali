.class public final LYL;
.super Lol2;
.source "SourceFile"


# static fields
.field public static final g:J

.field public static final synthetic h:I

.field public static final synthetic i:I

.field public static final synthetic j:I


# instance fields
.field public final b:LZP;

.field public final c:Ll91;

.field public final d:LyN;

.field public final e:Ljava/util/concurrent/locks/ReentrantLock;

.field public final synthetic f:I


# direct methods
.method static constructor <clinit>()V
    .locals 7

    sget-object v0, Lrl2;->a:Ljava/time/Instant;

    invoke-virtual {v0}, Ljava/time/Instant;->getEpochSecond()J

    move-result-wide v1

    const-wide/32 v3, 0x989680

    mul-long/2addr v1, v3

    invoke-virtual {v0}, Ljava/time/Instant;->getNano()I

    move-result v0

    int-to-long v3, v0

    const-wide/16 v5, 0x64

    div-long/2addr v3, v5

    add-long/2addr v3, v1

    sput-wide v3, LYL;->g:J

    return-void
.end method

.method public synthetic constructor <init>(ILG;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    iput v0, p0, LYL;->f:I

    const/4 v0, 0x0

    invoke-direct {p0, p1, p2, v0}, LYL;-><init>(ILG;B)V

    return-void
.end method

.method public constructor <init>(ILG;B)V
    .locals 4

    .line 5
    invoke-direct {p0, p1}, Lol2;-><init>(I)V

    .line 6
    new-instance p1, Ljava/util/concurrent/locks/ReentrantLock;

    invoke-direct {p1}, Ljava/util/concurrent/locks/ReentrantLock;-><init>()V

    iput-object p1, p0, LYL;->e:Ljava/util/concurrent/locks/ReentrantLock;

    .line 7
    iget-object p1, p2, LG;->b:Ljava/lang/Object;

    check-cast p1, LZP;

    if-nez p1, :cond_1

    .line 8
    const-string p1, "os.name"

    invoke-static {p1}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_0

    .line 9
    invoke-virtual {p1}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    move-result-object p1

    const-string p3, "win"

    invoke-virtual {p1, p3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_0

    .line 10
    new-instance p1, LZP;

    const/4 p3, 0x1

    invoke-direct {p1, p3}, LZP;-><init>(I)V

    goto :goto_0

    .line 11
    :cond_0
    new-instance p1, LZP;

    const/4 p3, 0x0

    invoke-direct {p1, p3}, LZP;-><init>(I)V

    .line 12
    :goto_0
    iput-object p1, p2, LG;->b:Ljava/lang/Object;

    .line 13
    :cond_1
    iget-object p1, p2, LG;->b:Ljava/lang/Object;

    check-cast p1, LZP;

    .line 14
    iput-object p1, p0, LYL;->b:LZP;

    .line 15
    iget-object p1, p2, LG;->c:Ljava/lang/Object;

    check-cast p1, Ll91;

    if-nez p1, :cond_7

    .line 16
    const-string p1, "node"

    invoke-static {p1}, LR81;->D(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p3

    .line 17
    const-string v0, "mac"

    invoke-virtual {v0, p3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_2

    .line 18
    new-instance p1, LiP;

    const/4 p3, 0x2

    invoke-direct {p1, p3}, LiP;-><init>(I)V

    goto :goto_2

    .line 19
    :cond_2
    const-string v0, "hash"

    invoke-virtual {v0, p3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_3

    .line 20
    new-instance p1, LiP;

    const/4 p3, 0x1

    invoke-direct {p1, p3}, LiP;-><init>(I)V

    goto :goto_2

    .line 21
    :cond_3
    const-string v0, "random"

    invoke-virtual {v0, p3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result p3

    if-eqz p3, :cond_4

    .line 22
    new-instance p1, Lfy1;

    .line 23
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    goto :goto_2

    .line 24
    :cond_4
    invoke-static {p1}, LR81;->D(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const/4 p3, 0x0

    if-nez p1, :cond_5

    goto :goto_1

    .line 25
    :cond_5
    :try_start_0
    invoke-static {p1}, Ljava/lang/Long;->decode(Ljava/lang/String;)Ljava/lang/Long;

    move-result-object p3
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :goto_1
    if-eqz p3, :cond_6

    .line 26
    invoke-virtual {p3}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    const-wide v2, 0xffffffffffffL

    and-long/2addr v0, v2

    .line 27
    new-instance p1, LF;

    invoke-direct {p1, v0, v1}, LF;-><init>(J)V

    goto :goto_2

    .line 28
    :cond_6
    new-instance p1, LiP;

    const/4 p3, 0x0

    invoke-direct {p1, p3}, LiP;-><init>(I)V

    .line 29
    :goto_2
    iput-object p1, p2, LG;->c:Ljava/lang/Object;

    .line 30
    :cond_7
    iget-object p1, p2, LG;->c:Ljava/lang/Object;

    check-cast p1, Ll91;

    .line 31
    iput-object p1, p0, LYL;->c:Ll91;

    .line 32
    iget-object p1, p2, LG;->d:Ljava/lang/Object;

    check-cast p1, LyN;

    if-nez p1, :cond_8

    .line 33
    new-instance p1, LyN;

    .line 34
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    const-wide/16 v0, -0x1

    .line 35
    iput-wide v0, p1, LyN;->b:J

    .line 36
    sget-object p3, LyN;->c:LO5;

    .line 37
    monitor-enter p3

    .line 38
    :try_start_1
    new-instance v0, Ljava/util/SplittableRandom;

    invoke-direct {v0}, Ljava/util/SplittableRandom;-><init>()V

    invoke-virtual {v0}, Ljava/util/SplittableRandom;->nextInt()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Math;->abs(I)I

    move-result v0

    rem-int/lit16 v0, v0, 0x4000

    .line 39
    invoke-virtual {p3, v0}, LO5;->u(I)I

    move-result v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit p3

    .line 40
    new-instance p3, Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-direct {p3, v0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    iput-object p3, p1, LyN;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 41
    iput-object p1, p2, LG;->d:Ljava/lang/Object;

    goto :goto_3

    :catchall_0
    move-exception p1

    .line 42
    :try_start_2
    monitor-exit p3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw p1

    .line 43
    :cond_8
    :goto_3
    iget-object p1, p2, LG;->d:Ljava/lang/Object;

    check-cast p1, LyN;

    .line 44
    iput-object p1, p0, LYL;->d:LyN;

    return-void
.end method

.method public constructor <init>(LXL;)V
    .locals 2

    const/4 v0, 0x0

    iput v0, p0, LYL;->f:I

    const/4 v0, 0x3

    const/4 v1, 0x0

    .line 3
    invoke-direct {p0, v0, p1, v1}, LYL;-><init>(ILG;B)V

    .line 4
    new-instance p1, Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    return-void
.end method

.method public constructor <init>(LXL;B)V
    .locals 1

    const/4 p2, 0x2

    iput p2, p0, LYL;->f:I

    const/4 p2, 0x7

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p2, p1, v0}, LYL;-><init>(ILG;B)V

    return-void
.end method


# virtual methods
.method public a()Ljava/util/UUID;
    .locals 12

    iget v0, p0, LYL;->f:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LYL;->e:Ljava/util/concurrent/locks/ReentrantLock;

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantLock;->lock()V

    :try_start_0
    iget-object v1, p0, LYL;->b:LZP;

    invoke-interface {v1}, Ljava/util/function/LongSupplier;->getAsLong()J

    move-result-wide v1

    sget-wide v3, LYL;->g:J

    sub-long/2addr v1, v3

    const-wide v3, 0xfffffffffffffffL

    and-long/2addr v1, v3

    iget-object v3, p0, LYL;->c:Ll91;

    invoke-interface {v3}, Ljava/util/function/LongSupplier;->getAsLong()J

    move-result-wide v3

    iget-object v5, p0, LYL;->d:LyN;

    invoke-virtual {v5, v1, v2}, LyN;->applyAsLong(J)J

    move-result-wide v5

    const-wide/16 v7, 0x3fff

    and-long/2addr v5, v7

    iget v7, p0, LYL;->f:I

    packed-switch v7, :pswitch_data_1

    const-wide/high16 v7, 0xfff000000000000L

    and-long/2addr v7, v1

    const/16 v9, 0x30

    ushr-long/2addr v7, v9

    const-wide v9, 0xffff00000000L

    and-long/2addr v9, v1

    const/16 v11, 0x10

    ushr-long/2addr v9, v11

    or-long/2addr v7, v9

    const-wide v9, 0xffffffffL

    and-long/2addr v1, v9

    const/16 v9, 0x20

    shl-long/2addr v1, v9

    or-long/2addr v1, v7

    const-wide/16 v7, 0x1000

    :goto_0
    or-long/2addr v1, v7

    goto :goto_1

    :pswitch_0
    const-wide v7, 0xffffffffffff000L

    and-long/2addr v7, v1

    const/4 v9, 0x4

    shl-long/2addr v7, v9

    const-wide/16 v9, 0xfff

    and-long/2addr v1, v9

    or-long/2addr v1, v7

    const-wide/16 v7, 0x6000

    goto :goto_0

    :goto_1
    const/16 v7, 0x30

    shl-long/2addr v5, v7

    const-wide v7, 0xffffffffffffL

    and-long/2addr v3, v7

    or-long/2addr v3, v5

    const-wide v5, 0x3fffffffffffffffL    # 1.9999999999999998

    and-long/2addr v3, v5

    const-wide/high16 v5, -0x8000000000000000L

    or-long/2addr v3, v5

    new-instance v5, Ljava/util/UUID;

    invoke-direct {v5, v1, v2, v3, v4}, Ljava/util/UUID;-><init>(JJ)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    return-object v5

    :catchall_0
    move-exception v1

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    throw v1

    :pswitch_1
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    const-string v1, "Unsuported operation for DCE Security UUID factory"

    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
    .end packed-switch

    :pswitch_data_1
    .packed-switch 0x2
        :pswitch_0
    .end packed-switch
.end method
