.class public final Lvr1;
.super Lz;
.source "SourceFile"


# instance fields
.field public final synthetic e:I


# direct methods
.method public synthetic constructor <init>(ILy;I)V
    .locals 0

    iput p3, p0, Lvr1;->e:I

    invoke-direct {p0, p1, p2}, Lz;-><init>(ILy;)V

    return-void
.end method


# virtual methods
.method public final a()Ljava/util/UUID;
    .locals 10

    iget v0, p0, Lvr1;->e:I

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

    const/16 v4, 0x8

    invoke-interface {v0, v4}, LC;->F(I)J

    move-result-wide v4

    const/4 v6, 0x2

    invoke-interface {v0, v6}, LC;->F(I)J

    move-result-wide v6

    const/16 v0, 0x30

    shl-long/2addr v6, v0

    const-wide v8, 0xffffffffffffL

    and-long/2addr v2, v8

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

    const/4 v4, 0x2

    invoke-interface {v0, v4}, LC;->F(I)J

    move-result-wide v4

    const/16 v6, 0x8

    invoke-interface {v0, v6}, LC;->F(I)J

    move-result-wide v6

    const/16 v0, 0x10

    shl-long/2addr v2, v0

    const-wide/32 v8, 0xffff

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
