.class public final Lcom/unity3d/coherence/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lmz;


# instance fields
.field public final a:J

.field public final b:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

.field public final c:Ljava/util/concurrent/atomic/AtomicInteger;

.field public d:[B

.field public e:[J

.field public f:Z


# direct methods
.method public constructor <init>(J[B)V
    .locals 6

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-direct {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;-><init>()V

    iput-object v0, p0, Lcom/unity3d/coherence/e;->b:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    new-instance v0, Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    iput-object v0, p0, Lcom/unity3d/coherence/e;->c:Ljava/util/concurrent/atomic/AtomicInteger;

    array-length v0, p3

    if-eqz v0, :cond_4

    iput-wide p1, p0, Lcom/unity3d/coherence/e;->a:J

    invoke-virtual {p3}, [B->clone()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, [B

    iput-object p1, p0, Lcom/unity3d/coherence/e;->d:[B

    const/4 p1, 0x1

    new-array p1, p1, [J

    iput-object p1, p0, Lcom/unity3d/coherence/e;->e:[J

    :try_start_0
    iget-wide p1, p0, Lcom/unity3d/coherence/e;->a:J

    const/4 p3, 0x0

    :goto_0
    iget-object v0, p0, Lcom/unity3d/coherence/e;->e:[J

    array-length v0, v0

    if-ge p3, v0, :cond_1

    iget-object v0, p0, Lcom/unity3d/coherence/e;->d:[B

    invoke-static {p1, p2, v0}, Lcom/unity3d/coherence/CoherenceBridge;->vmCreate(J[B)J

    move-result-wide v0

    const-wide/16 v2, 0x0

    cmp-long v2, v0, v2

    if-eqz v2, :cond_0

    iget-object v2, p0, Lcom/unity3d/coherence/e;->e:[J

    aput-wide v0, v2, p3

    add-int/lit8 p3, p3, 0x1

    goto :goto_0

    :cond_0
    invoke-static {p1, p2}, Lcom/unity3d/coherence/CoherenceBridge;->vmLastError(J)Ljava/lang/String;

    move-result-object p1

    new-instance p2, Lcom/unity3d/coherence/CoherenceException;

    const-string v0, "create_vm failed on slot "

    const-string v1, ": "

    invoke-static {p3, v0, v1, p1}, LxM;->c(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw p2
    :try_end_0
    .catch Lcom/unity3d/coherence/CoherenceException; {:try_start_0 .. :try_end_0} :catch_0

    :cond_1
    return-void

    :catch_0
    move-exception p1

    iget-object p2, p0, Lcom/unity3d/coherence/e;->e:[J

    if-eqz p2, :cond_3

    const/4 p3, 0x0

    :goto_1
    array-length v0, p2

    if-ge p3, v0, :cond_3

    aget-wide v0, p2, p3

    const-wide/16 v2, 0x0

    cmp-long v4, v0, v2

    if-eqz v4, :cond_2

    iget-wide v4, p0, Lcom/unity3d/coherence/e;->a:J

    invoke-static {v4, v5, v0, v1}, Lcom/unity3d/coherence/CoherenceBridge;->vmDrop(JJ)V

    aput-wide v2, p2, p3

    :cond_2
    add-int/lit8 p3, p3, 0x1

    goto :goto_1

    :cond_3
    throw p1

    :cond_4
    new-instance p1, Lcom/unity3d/coherence/CoherenceException;

    const-string p2, "wasmBytes is null or empty"

    invoke-direct {p1, p2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw p1
.end method


# virtual methods
.method public final c([B)[B
    .locals 8

    const-string v0, "slot "

    iget-object v1, p0, Lcom/unity3d/coherence/e;->b:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v2

    invoke-virtual {v2}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->lock()V

    :try_start_0
    iget-boolean v2, p0, Lcom/unity3d/coherence/e;->f:Z

    if-nez v2, :cond_5

    iget-object v2, p0, Lcom/unity3d/coherence/e;->e:[J

    array-length v2, v2

    if-eqz v2, :cond_4

    iget-object v2, p0, Lcom/unity3d/coherence/e;->c:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    move-result v2

    iget-object v3, p0, Lcom/unity3d/coherence/e;->e:[J

    array-length v3, v3

    invoke-static {v2, v3}, Ljava/lang/Math;->floorMod(II)I

    move-result v2

    iget-object v3, p0, Lcom/unity3d/coherence/e;->e:[J

    aget-wide v4, v3, v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const-wide/16 v6, 0x0

    cmp-long v3, v4, v6

    if-eqz v3, :cond_3

    :try_start_1
    iget-wide v2, p0, Lcom/unity3d/coherence/e;->a:J

    invoke-static {v2, v3, v4, v5, p1}, Lcom/unity3d/coherence/CoherenceBridge;->vmInvokeMain(JJ[B)Lcom/unity3d/coherence/VmInvokeResult;

    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :try_start_2
    iget v0, p1, Lcom/unity3d/coherence/VmInvokeResult;->status:I

    if-nez v0, :cond_1

    iget-object p1, p1, Lcom/unity3d/coherence/VmInvokeResult;->bytes:[B

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    new-array p1, p1, [B
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :goto_0
    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    return-object p1

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_1
    :try_start_3
    new-instance v0, Lcom/unity3d/coherence/CoherenceException;

    iget-object p1, p1, Lcom/unity3d/coherence/VmInvokeResult;->errorMessage:Ljava/lang/String;

    if-eqz p1, :cond_2

    goto :goto_1

    :cond_2
    const-string p1, ""

    :goto_1
    invoke-direct {v0, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw v0

    :catchall_1
    move-exception p1

    new-instance v0, Lcom/unity3d/coherence/CoherenceException;

    invoke-virtual {p1}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_3
    new-instance p1, Lcom/unity3d/coherence/CoherenceException;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, " has no VM"

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_4
    new-instance p1, Lcom/unity3d/coherence/CoherenceException;

    const-string v0, "no VMs"

    invoke-direct {p1, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_5
    new-instance p1, Lcom/unity3d/coherence/CoherenceException;

    const-string v0, "pipeline closed"

    invoke-direct {p1, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :goto_2
    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    throw p1
.end method

.method public final close()V
    .locals 10

    iget-object v0, p0, Lcom/unity3d/coherence/e;->b:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;->lock()V

    :try_start_0
    iget-boolean v1, p0, Lcom/unity3d/coherence/e;->f:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v1, :cond_0

    :goto_0
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;->unlock()V

    return-void

    :cond_0
    const/4 v1, 0x1

    :try_start_1
    iput-boolean v1, p0, Lcom/unity3d/coherence/e;->f:Z

    iget-object v1, p0, Lcom/unity3d/coherence/e;->e:[J

    const/4 v2, 0x0

    if-nez v1, :cond_1

    goto :goto_2

    :cond_1
    move v3, v2

    :goto_1
    array-length v4, v1

    if-ge v3, v4, :cond_3

    aget-wide v4, v1, v3

    const-wide/16 v6, 0x0

    cmp-long v8, v4, v6

    if-eqz v8, :cond_2

    iget-wide v8, p0, Lcom/unity3d/coherence/e;->a:J

    invoke-static {v8, v9, v4, v5}, Lcom/unity3d/coherence/CoherenceBridge;->vmDrop(JJ)V

    aput-wide v6, v1, v3

    :cond_2
    add-int/lit8 v3, v3, 0x1

    goto :goto_1

    :cond_3
    :goto_2
    new-array v1, v2, [J

    iput-object v1, p0, Lcom/unity3d/coherence/e;->e:[J
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v1

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;->unlock()V

    throw v1
.end method

.method public final e([B)V
    .locals 10

    array-length v0, p1

    if-eqz v0, :cond_5

    iget-object v0, p0, Lcom/unity3d/coherence/e;->b:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;->lock()V

    :try_start_0
    iget-boolean v1, p0, Lcom/unity3d/coherence/e;->f:Z

    if-nez v1, :cond_4

    invoke-virtual {p1}, [B->clone()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, [B

    iput-object p1, p0, Lcom/unity3d/coherence/e;->d:[B

    const/4 p1, 0x0

    const/4 v1, -0x1

    const/4 v2, 0x0

    :goto_0
    iget-object v3, p0, Lcom/unity3d/coherence/e;->e:[J

    array-length v4, v3

    if-ge v2, v4, :cond_2

    aget-wide v4, v3, v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const-wide/16 v6, 0x0

    cmp-long v3, v4, v6

    iget-wide v8, p0, Lcom/unity3d/coherence/e;->a:J

    if-eqz v3, :cond_0

    :try_start_1
    invoke-static {v8, v9, v4, v5}, Lcom/unity3d/coherence/CoherenceBridge;->vmDrop(JJ)V

    iget-object v3, p0, Lcom/unity3d/coherence/e;->e:[J

    aput-wide v6, v3, v2

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_0
    :goto_1
    iget-object v3, p0, Lcom/unity3d/coherence/e;->d:[B

    invoke-static {v8, v9, v3}, Lcom/unity3d/coherence/CoherenceBridge;->vmCreate(J[B)J

    move-result-wide v3

    cmp-long v5, v3, v6

    if-nez v5, :cond_1

    if-nez p1, :cond_1

    invoke-static {v8, v9}, Lcom/unity3d/coherence/CoherenceBridge;->vmLastError(J)Ljava/lang/String;

    move-result-object p1

    move v1, v2

    :cond_1
    iget-object v5, p0, Lcom/unity3d/coherence/e;->e:[J

    aput-wide v3, v5, v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_2
    if-nez p1, :cond_3

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;

    move-result-object p1

    invoke-virtual {p1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;->unlock()V

    return-void

    :cond_3
    :try_start_2
    new-instance v2, Lcom/unity3d/coherence/CoherenceException;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "create_vm failed on slot "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ": "

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v2, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw v2

    :cond_4
    new-instance p1, Lcom/unity3d/coherence/CoherenceException;

    const-string v1, "pipeline closed"

    invoke-direct {p1, v1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :goto_2
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;->unlock()V

    throw p1

    :cond_5
    new-instance p1, Lcom/unity3d/coherence/CoherenceException;

    const-string v0, "wasmBytes is null or empty"

    invoke-direct {p1, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw p1
.end method
