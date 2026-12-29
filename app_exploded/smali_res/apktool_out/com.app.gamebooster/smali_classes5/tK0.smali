.class public final LtK0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:I

.field public b:I

.field public final c:Ljava/lang/Object;

.field public final d:Ljava/lang/Object;

.field public final e:Ljava/lang/Object;

.field public final f:Ljava/lang/Object;


# direct methods
.method public constructor <init>(I)V
    .locals 3

    .line 8
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    new-instance v0, Lgz2;

    const/16 v1, 0x10

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lgz2;-><init>(IB)V

    iput-object v0, p0, LtK0;->c:Ljava/lang/Object;

    .line 10
    new-instance v0, LUU0;

    const/4 v1, 0x0

    .line 11
    invoke-direct {v0, v1}, LUU0;-><init>(I)V

    .line 12
    iput-object v0, p0, LtK0;->d:Ljava/lang/Object;

    .line 13
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, LtK0;->e:Ljava/lang/Object;

    .line 14
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, LtK0;->f:Ljava/lang/Object;

    .line 15
    iput p1, p0, LtK0;->a:I

    return-void
.end method

.method public constructor <init>(LAK0;IILsK0;LCK0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LtK0;->d:Ljava/lang/Object;

    .line 3
    iput-object p1, p0, LtK0;->c:Ljava/lang/Object;

    .line 4
    iput p2, p0, LtK0;->a:I

    .line 5
    iput p3, p0, LtK0;->b:I

    .line 6
    iput-object p4, p0, LtK0;->e:Ljava/lang/Object;

    .line 7
    iput-object p5, p0, LtK0;->f:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lne0;LpI1;IILjava/util/Random;Ljava/util/HashMap;)V
    .locals 0

    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LtK0;->f:Ljava/lang/Object;

    iput-object p2, p0, LtK0;->c:Ljava/lang/Object;

    iput p3, p0, LtK0;->a:I

    iput p4, p0, LtK0;->b:I

    iput-object p5, p0, LtK0;->d:Ljava/lang/Object;

    iput-object p6, p0, LtK0;->e:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public a(Ljava/io/DataOutputStream;I)V
    .locals 9

    iget-object v0, p0, LtK0;->c:Ljava/lang/Object;

    check-cast v0, LpI1;

    const/4 v1, 0x7

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-lez p2, :cond_0

    iget-object p2, v0, LpI1;->b:Ljava/lang/Object;

    check-cast p2, [B

    sget-object v4, Ljava/nio/ByteOrder;->BIG_ENDIAN:Ljava/nio/ByteOrder;

    const/4 v4, 0x2

    const/4 v5, 0x3

    invoke-static {v4, p2, v5}, Lwp2;->d(I[BI)J

    move-result-wide v6

    long-to-int p2, v6

    add-int/2addr p2, v3

    iget-object v6, v0, LpI1;->b:Ljava/lang/Object;

    check-cast v6, [B

    int-to-long v7, p2

    invoke-static {v7, v8, v6, v4, v5}, Lwp2;->b(J[BII)V

    iput-object v6, v0, LpI1;->b:Ljava/lang/Object;

    iget p2, p0, LtK0;->a:I

    int-to-long v4, p2

    invoke-virtual {v0}, LpI1;->l()J

    move-result-wide v6

    add-long/2addr v6, v4

    iget-object p2, v0, LpI1;->b:Ljava/lang/Object;

    check-cast p2, [B

    const/4 v4, 0x4

    invoke-static {v6, v7, p2, v4, v1}, Lwp2;->b(J[BII)V

    iput-object p2, v0, LpI1;->b:Ljava/lang/Object;

    aget-byte v4, p2, v3

    invoke-static {v4, v1, v2}, Lwp2;->a(BIZ)B

    move-result v1

    aput-byte v1, p2, v3

    goto :goto_0

    :cond_0
    iget-object p2, v0, LpI1;->b:Ljava/lang/Object;

    check-cast p2, [B

    aget-byte v4, p2, v3

    invoke-static {v4, v1, v3}, Lwp2;->a(BIZ)B

    move-result v1

    aput-byte v1, p2, v3

    :goto_0
    iget p2, p0, LtK0;->b:I

    new-array v1, p2, [B

    iget-object v3, p0, LtK0;->d:Ljava/lang/Object;

    check-cast v3, Ljava/util/Random;

    invoke-virtual {v3, v1}, Ljava/util/Random;->nextBytes([B)V

    iput-object v1, v0, LpI1;->d:Ljava/lang/Object;

    iget-object v1, v0, LpI1;->b:Ljava/lang/Object;

    check-cast v1, [B

    array-length v3, v1

    iget-object v4, v0, LpI1;->c:Ljava/lang/Object;

    check-cast v4, [B

    if-eqz v4, :cond_1

    array-length v5, v4

    goto :goto_1

    :cond_1
    move v5, v2

    :goto_1
    add-int/2addr v3, v5

    add-int/2addr v3, p2

    new-array p2, v3, [B

    array-length v3, v1

    invoke-static {v1, v2, p2, v2, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iget-object v1, v0, LpI1;->b:Ljava/lang/Object;

    check-cast v1, [B

    array-length v1, v1

    if-eqz v4, :cond_2

    array-length v3, v4

    invoke-static {v4, v2, p2, v1, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    array-length v3, v4

    add-int/2addr v1, v3

    :cond_2
    iget-object v0, v0, LpI1;->d:Ljava/lang/Object;

    check-cast v0, [B

    if-eqz v0, :cond_3

    array-length v3, v0

    invoke-static {v0, v2, p2, v1, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    :cond_3
    invoke-virtual {p1, p2}, Ljava/io/OutputStream;->write([B)V

    return-void
.end method

.method public b(Ljava/net/DatagramPacket;)Z
    .locals 7

    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v0

    invoke-virtual {p1}, Ljava/net/DatagramPacket;->getData()[B

    move-result-object p1

    new-instance v2, Ljava/lang/String;

    invoke-direct {v2, p1}, Ljava/lang/String;-><init>([B)V

    const-string v3, "VOIP_TEST_START"

    invoke-virtual {v2, v3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v3

    const/4 v4, 0x1

    const-string v5, "VOIP_RESULT"

    if-nez v3, :cond_1

    invoke-virtual {v2, v5}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v3

    if-eqz v3, :cond_0

    goto :goto_0

    :cond_0
    :try_start_0
    new-instance v2, LpI1;

    invoke-direct {v2, p1}, LpI1;-><init>([B)V

    iget-object p1, p0, LtK0;->e:Ljava/lang/Object;

    check-cast p1, Ljava/util/HashMap;

    iget-object v3, v2, LpI1;->b:Ljava/lang/Object;

    check-cast v3, [B

    sget-object v5, Ljava/nio/ByteOrder;->BIG_ENDIAN:Ljava/nio/ByteOrder;

    const/4 v5, 0x2

    const/4 v6, 0x3

    invoke-static {v5, v3, v6}, Lwp2;->d(I[BI)J

    move-result-wide v5

    long-to-int v3, v5

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    new-instance v5, Loy2;

    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    iput-object v2, v5, Loy2;->a:LpI1;

    iput-wide v0, v5, Loy2;->b:J

    invoke-virtual {p1, v3, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return v4

    :catch_0
    move-exception p1

    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    goto :goto_1

    :cond_1
    :goto_0
    iget-object p1, p0, LtK0;->f:Ljava/lang/Object;

    check-cast p1, Lne0;

    const-string v0, "Outgoing (UL) voice stream: "

    const-string v1, "receivedCmdResponse() -> "

    :try_start_1
    invoke-virtual {v2}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v2

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    invoke-virtual {v2, v5}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_2

    const-string v1, "\\|"

    invoke-virtual {v2, v1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v1

    aget-object v1, v1, v4

    iget-object v2, p1, Lne0;->b:Ljava/lang/Object;

    check-cast v2, LTi0;

    const-class v3, LLx2;

    invoke-virtual {v2, v1, v3}, LTi0;->d(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LLx2;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    iget-object v0, p1, Lne0;->c:Ljava/lang/Object;

    check-cast v0, Ljava/util/HashMap;

    const-string v2, "UL"

    invoke-virtual {v1}, LLx2;->a()Lcom/speedchecker/android/sdk/Public/RtpResult;

    move-result-object v1

    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iput-boolean v4, p1, Lne0;->a:Z
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_1

    :catch_1
    move-exception p1

    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :cond_2
    :goto_1
    const/4 p1, 0x0

    return p1
.end method

.method public c(II)J
    .locals 3

    iget-object v0, p0, LtK0;->c:Ljava/lang/Object;

    check-cast v0, LAK0;

    iget-object v1, v0, LAK0;->a:[I

    const/4 v2, 0x1

    if-ne p2, v2, :cond_0

    aget p1, v1, p1

    goto :goto_0

    :cond_0
    add-int/2addr p2, p1

    sub-int/2addr p2, v2

    iget-object v0, v0, LAK0;->b:[I

    aget v2, v0, p2

    aget p2, v1, p2

    add-int/2addr v2, p2

    aget p1, v0, p1

    sub-int p1, v2, p1

    :goto_0
    const/4 p2, 0x0

    if-gez p1, :cond_1

    move p1, p2

    :cond_1
    if-ltz p1, :cond_2

    goto :goto_1

    :cond_2
    const-string v0, "width must be >= 0"

    invoke-static {v0}, Luw0;->a(Ljava/lang/String;)V

    :goto_1
    const v0, 0x7fffffff

    invoke-static {p1, p1, p2, v0}, LtE;->h(IIII)J

    move-result-wide p1

    return-wide p1
.end method

.method public d(Ljava/lang/Class;I)V
    .locals 3

    invoke-virtual {p0, p1}, LtK0;->j(Ljava/lang/Class;)Ljava/util/NavigableMap;

    move-result-object p1

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v1

    const/4 v2, 0x1

    if-ne v1, v2, :cond_0

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    invoke-interface {p1, p2}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    return-void

    :cond_0
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    sub-int/2addr v0, v2

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {p1, p2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void

    :cond_1
    new-instance p1, Ljava/lang/NullPointerException;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Tried to decrement empty size, size: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p2, ", this: "

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public e(I)V
    .locals 5

    :cond_0
    :goto_0
    iget v0, p0, LtK0;->b:I

    if-le v0, p1, :cond_1

    iget-object v0, p0, LtK0;->c:Ljava/lang/Object;

    check-cast v0, Lgz2;

    invoke-virtual {v0}, Lgz2;->u()Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, LH02;->o(Ljava/lang/Object;)V

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {p0, v1}, LtK0;->g(Ljava/lang/Class;)LSr;

    move-result-object v1

    iget v2, p0, LtK0;->b:I

    invoke-virtual {v1, v0}, LSr;->a(Ljava/lang/Object;)I

    move-result v3

    invoke-virtual {v1}, LSr;->b()I

    move-result v4

    mul-int/2addr v4, v3

    sub-int/2addr v2, v4

    iput v2, p0, LtK0;->b:I

    invoke-virtual {v1, v0}, LSr;->a(Ljava/lang/Object;)I

    move-result v2

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v3

    invoke-virtual {p0, v3, v2}, LtK0;->d(Ljava/lang/Class;I)V

    invoke-virtual {v1}, LSr;->c()Ljava/lang/String;

    move-result-object v2

    const/4 v3, 0x2

    invoke-static {v2, v3}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-virtual {v1}, LSr;->c()Ljava/lang/String;

    move-result-object v2

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "evicted: "

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, LSr;->a(Ljava/lang/Object;)I

    move-result v0

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v2, v0}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_0

    :cond_1
    return-void
.end method

.method public declared-synchronized f(Ljava/lang/Class;I)Ljava/lang/Object;
    .locals 3

    monitor-enter p0

    :try_start_0
    invoke-virtual {p0, p1}, LtK0;->j(Ljava/lang/Class;)Ljava/util/NavigableMap;

    move-result-object v0

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/NavigableMap;->ceilingKey(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    if-eqz v0, :cond_3

    iget v1, p0, LtK0;->b:I

    if-eqz v1, :cond_1

    iget v2, p0, LtK0;->a:I

    div-int/2addr v2, v1

    const/4 v1, 0x2

    if-lt v2, v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v1

    mul-int/lit8 v2, p2, 0x8

    if-gt v1, v2, :cond_3

    :cond_1
    :goto_0
    iget-object p2, p0, LtK0;->d:Ljava/lang/Object;

    check-cast p2, LUU0;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    iget-object v1, p2, LA;->b:Ljava/lang/Object;

    check-cast v1, Ljava/util/ArrayDeque;

    invoke-virtual {v1}, Ljava/util/ArrayDeque;->poll()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lpq1;

    if-nez v1, :cond_2

    invoke-virtual {p2}, LUU0;->F0()Lpq1;

    move-result-object v1

    :cond_2
    check-cast v1, LTU0;

    iput v0, v1, LTU0;->b:I

    iput-object p1, v1, LTU0;->c:Ljava/lang/Class;

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_3
    iget-object v0, p0, LtK0;->d:Ljava/lang/Object;

    check-cast v0, LUU0;

    iget-object v1, v0, LA;->b:Ljava/lang/Object;

    check-cast v1, Ljava/util/ArrayDeque;

    invoke-virtual {v1}, Ljava/util/ArrayDeque;->poll()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lpq1;

    if-nez v1, :cond_4

    invoke-virtual {v0}, LUU0;->F0()Lpq1;

    move-result-object v1

    :cond_4
    check-cast v1, LTU0;

    iput p2, v1, LTU0;->b:I

    iput-object p1, v1, LTU0;->c:Ljava/lang/Class;

    :goto_1
    invoke-virtual {p0, v1, p1}, LtK0;->i(LTU0;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-object p1

    :goto_2
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public g(Ljava/lang/Class;)LSr;
    .locals 3

    iget-object v0, p0, LtK0;->f:Ljava/lang/Object;

    check-cast v0, Ljava/util/HashMap;

    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LSr;

    if-nez v1, :cond_2

    const-class v1, [I

    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    new-instance v1, LSr;

    const/4 v2, 0x1

    invoke-direct {v1, v2}, LSr;-><init>(I)V

    goto :goto_0

    :cond_0
    const-class v1, [B

    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    new-instance v1, LSr;

    const/4 v2, 0x0

    invoke-direct {v1, v2}, LSr;-><init>(I)V

    :goto_0
    invoke-virtual {v0, p1, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-object v1

    :cond_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object p1

    const-string v1, "No array pool found for: "

    invoke-virtual {v1, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    return-object v1
.end method

.method public h(I)LyK0;
    .locals 13

    iget-object v0, p0, LtK0;->f:Ljava/lang/Object;

    check-cast v0, LCK0;

    invoke-virtual {v0, p1}, LCK0;->d(I)Lqc0;

    move-result-object v0

    iget v1, v0, Lqc0;->a:I

    iget-object v2, v0, Lqc0;->b:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v3

    const/4 v4, 0x0

    if-eqz v3, :cond_1

    add-int v5, v1, v3

    iget v6, p0, LtK0;->a:I

    if-ne v5, v6, :cond_0

    goto :goto_0

    :cond_0
    iget v5, p0, LtK0;->b:I

    move v11, v5

    goto :goto_1

    :cond_1
    :goto_0
    move v11, v4

    :goto_1
    new-array v5, v3, [LxK0;

    move v8, v4

    :goto_2
    if-ge v4, v3, :cond_2

    invoke-interface {v2, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LGi0;

    iget-wide v6, v6, LGi0;->a:J

    long-to-int v9, v6

    move v12, v11

    invoke-virtual {p0, v8, v9}, LtK0;->c(II)J

    move-result-wide v10

    iget-object v6, p0, LtK0;->e:Ljava/lang/Object;

    check-cast v6, LsK0;

    add-int v7, v1, v4

    invoke-virtual/range {v6 .. v12}, LsK0;->F0(IIIJI)LxK0;

    move-result-object v6

    add-int/2addr v8, v9

    aput-object v6, v5, v4

    add-int/lit8 v4, v4, 0x1

    move v11, v12

    goto :goto_2

    :cond_2
    move v12, v11

    iget-object v10, v0, Lqc0;->b:Ljava/util/List;

    new-instance v6, LyK0;

    iget-object v0, p0, LtK0;->d:Ljava/lang/Object;

    move-object v9, v0

    check-cast v9, LAK0;

    move v7, p1

    move-object v8, v5

    invoke-direct/range {v6 .. v11}, LyK0;-><init>(I[LxK0;LAK0;Ljava/util/List;I)V

    return-object v6
.end method

.method public i(LTU0;Ljava/lang/Class;)Ljava/lang/Object;
    .locals 5

    invoke-virtual {p0, p2}, LtK0;->g(Ljava/lang/Class;)LSr;

    move-result-object v0

    iget-object v1, p0, LtK0;->c:Ljava/lang/Object;

    check-cast v1, Lgz2;

    invoke-virtual {v1, p1}, Lgz2;->n(Lpq1;)Ljava/lang/Object;

    move-result-object v1

    if-eqz v1, :cond_0

    iget v2, p0, LtK0;->b:I

    invoke-virtual {v0, v1}, LSr;->a(Ljava/lang/Object;)I

    move-result v3

    invoke-virtual {v0}, LSr;->b()I

    move-result v4

    mul-int/2addr v4, v3

    sub-int/2addr v2, v4

    iput v2, p0, LtK0;->b:I

    invoke-virtual {v0, v1}, LSr;->a(Ljava/lang/Object;)I

    move-result v2

    invoke-virtual {p0, p2, v2}, LtK0;->d(Ljava/lang/Class;I)V

    :cond_0
    if-nez v1, :cond_2

    invoke-virtual {v0}, LSr;->c()Ljava/lang/String;

    move-result-object p2

    const/4 v1, 0x2

    invoke-static {p2, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result p2

    if-eqz p2, :cond_1

    invoke-virtual {v0}, LSr;->c()Ljava/lang/String;

    move-result-object p2

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Allocated "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v2, p1, LTU0;->b:I

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v2, " bytes"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {p2, v1}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    :cond_1
    iget p1, p1, LTU0;->b:I

    iget p2, v0, LSr;->a:I

    packed-switch p2, :pswitch_data_0

    new-array p1, p1, [I

    goto :goto_0

    :pswitch_0
    new-array p1, p1, [B

    :goto_0
    return-object p1

    :cond_2
    return-object v1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public j(Ljava/lang/Class;)Ljava/util/NavigableMap;
    .locals 2

    iget-object v0, p0, LtK0;->e:Ljava/lang/Object;

    check-cast v0, Ljava/util/HashMap;

    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/NavigableMap;

    if-nez v1, :cond_0

    new-instance v1, Ljava/util/TreeMap;

    invoke-direct {v1}, Ljava/util/TreeMap;-><init>()V

    invoke-virtual {v0, p1, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    return-object v1
.end method

.method public declared-synchronized k(Ljava/lang/Object;)V
    .locals 5

    monitor-enter p0

    :try_start_0
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {p0, v0}, LtK0;->g(Ljava/lang/Class;)LSr;

    move-result-object v1

    invoke-virtual {v1, p1}, LSr;->a(Ljava/lang/Object;)I

    move-result v2

    invoke-virtual {v1}, LSr;->b()I

    move-result v1

    mul-int/2addr v1, v2

    iget v3, p0, LtK0;->a:I

    div-int/lit8 v3, v3, 0x2

    if-gt v1, v3, :cond_2

    iget-object v3, p0, LtK0;->d:Ljava/lang/Object;

    check-cast v3, LUU0;

    iget-object v4, v3, LA;->b:Ljava/lang/Object;

    check-cast v4, Ljava/util/ArrayDeque;

    invoke-virtual {v4}, Ljava/util/ArrayDeque;->poll()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lpq1;

    if-nez v4, :cond_0

    invoke-virtual {v3}, LUU0;->F0()Lpq1;

    move-result-object v4

    :cond_0
    check-cast v4, LTU0;

    iput v2, v4, LTU0;->b:I

    iput-object v0, v4, LTU0;->c:Ljava/lang/Class;

    iget-object v2, p0, LtK0;->c:Ljava/lang/Object;

    check-cast v2, Lgz2;

    invoke-virtual {v2, v4, p1}, Lgz2;->s(Lpq1;Ljava/lang/Object;)V

    invoke-virtual {p0, v0}, LtK0;->j(Ljava/lang/Class;)Ljava/util/NavigableMap;

    move-result-object p1

    iget v0, v4, LTU0;->b:I

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    iget v2, v4, LTU0;->b:I

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    const/4 v3, 0x1

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    add-int/2addr v3, v0

    :goto_0
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {p1, v2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget p1, p0, LtK0;->b:I

    add-int/2addr p1, v1

    iput p1, p0, LtK0;->b:I

    iget p1, p0, LtK0;->a:I

    invoke-virtual {p0, p1}, LtK0;->e(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_2
    monitor-exit p0

    return-void

    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method
