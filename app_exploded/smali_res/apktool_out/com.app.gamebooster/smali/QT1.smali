.class public final LQT1;
.super Lz;
.source "SourceFile"


# instance fields
.field public final synthetic e:I

.field public final f:I


# direct methods
.method public constructor <init>(I)V
    .locals 1

    iput p1, p0, LQT1;->e:I

    packed-switch p1, :pswitch_data_0

    new-instance p1, LPT1;

    const/4 v0, 0x0

    invoke-direct {p1, v0}, LA;-><init>(I)V

    const/4 v0, 0x5

    invoke-direct {p0, v0, p1}, Lz;-><init>(ILy;)V

    iget-object v0, p1, LPT1;->d:Ljava/lang/Integer;

    if-nez v0, :cond_0

    const v0, 0xea60

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    iput-object v0, p1, LPT1;->d:Ljava/lang/Integer;

    :cond_0
    iget-object p1, p1, LPT1;->d:Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    iput p1, p0, LQT1;->f:I

    return-void

    :pswitch_0
    new-instance p1, LPT1;

    const/4 v0, 0x0

    invoke-direct {p1, v0}, LA;-><init>(I)V

    const/4 v0, 0x5

    invoke-direct {p0, v0, p1}, Lz;-><init>(ILy;)V

    iget-object v0, p1, LPT1;->d:Ljava/lang/Integer;

    if-nez v0, :cond_1

    const v0, 0xea60

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    iput-object v0, p1, LPT1;->d:Ljava/lang/Integer;

    :cond_1
    iget-object p1, p1, LPT1;->d:Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    iput p1, p0, LQT1;->f:I

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public final a()Ljava/util/UUID;
    .locals 12

    iget v0, p0, LQT1;->e:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LE;->b:LC;

    iget-object v1, p0, LE;->c:Ljava/util/concurrent/locks/ReentrantLock;

    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantLock;->lock()V

    :try_start_0
    iget-object v2, p0, Lz;->d:Lx;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Ljava/time/Instant;->now()Ljava/time/Instant;

    move-result-object v2

    invoke-virtual {v2}, Ljava/time/Instant;->toEpochMilli()J

    move-result-wide v2

    iget v4, p0, LQT1;->f:I

    int-to-long v4, v4

    div-long/2addr v2, v4

    const/16 v4, 0x8

    invoke-interface {v0, v4}, LC;->F(I)J

    move-result-wide v4

    const/4 v6, 0x6

    invoke-interface {v0, v6}, LC;->F(I)J

    move-result-wide v6

    const-wide v8, 0xffff00000000L

    and-long/2addr v8, v6

    const/16 v0, 0x10

    shl-long/2addr v8, v0

    const-wide/32 v10, 0xffff

    and-long/2addr v2, v10

    const/16 v0, 0x20

    shl-long/2addr v2, v0

    or-long/2addr v2, v8

    const-wide v8, 0xffffffffL

    and-long/2addr v6, v8

    or-long/2addr v2, v6

    invoke-virtual {p0, v4, v5, v2, v3}, Lol2;->b(JJ)Ljava/util/UUID;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    return-object v0

    :catchall_0
    move-exception v0

    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    throw v0

    :pswitch_0
    iget-object v0, p0, LE;->b:LC;

    iget-object v1, p0, LE;->c:Ljava/util/concurrent/locks/ReentrantLock;

    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantLock;->lock()V

    :try_start_1
    iget-object v2, p0, Lz;->d:Lx;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Ljava/time/Instant;->now()Ljava/time/Instant;

    move-result-object v2

    invoke-virtual {v2}, Ljava/time/Instant;->toEpochMilli()J

    move-result-wide v2

    iget v4, p0, LQT1;->f:I

    int-to-long v4, v4

    div-long/2addr v2, v4

    const/4 v4, 0x6

    invoke-interface {v0, v4}, LC;->F(I)J

    move-result-wide v4

    const/16 v6, 0x8

    invoke-interface {v0, v6}, LC;->F(I)J

    move-result-wide v6

    const/16 v0, 0x30

    shl-long/2addr v2, v0

    const-wide v8, 0xffffffffffffL

    and-long/2addr v4, v8

    or-long/2addr v2, v4

    invoke-virtual {p0, v2, v3, v6, v7}, Lol2;->b(JJ)Ljava/util/UUID;

    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    return-object v0

    :catchall_1
    move-exception v0

    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    throw v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
