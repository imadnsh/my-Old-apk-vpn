.class public final Lxr0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final k:Ljava/util/concurrent/CancellationException;


# instance fields
.field public final a:LBs1;

.field public final b:Lm32;

.field public final c:Lm32;

.field public final d:LJc0;

.field public final e:LIc0;

.field public final f:LdZ0;

.field public final g:LdZ0;

.field public final h:LwN;

.field public final i:Ljava/util/concurrent/atomic/AtomicLong;

.field public final j:Lzr0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Ljava/util/concurrent/CancellationException;

    const-string v1, "Prefetching is not enabled"

    invoke-direct {v0, v1}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    sput-object v0, Lxr0;->k:Ljava/util/concurrent/CancellationException;

    new-instance v0, Ljava/util/concurrent/CancellationException;

    const-string v1, "ImageRequest is null"

    invoke-direct {v0, v1}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    new-instance v0, Ljava/util/concurrent/CancellationException;

    const-string v1, "Modified URL is null"

    invoke-direct {v0, v1}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(LBs1;Ljava/util/Set;Ljava/util/Set;Lm32;Lgz2;Lgz2;Lm32;LwN;LHU1;LiU;Lzr0;)V
    .locals 1

    const-string v0, "producerSequenceFactory"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "requestListeners"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "requestListener2s"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "isPrefetchEnabledSupplier"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "bitmapMemoryCache"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "encodedMemoryCache"

    invoke-static {p6, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "diskCachesStoreSupplier"

    invoke-static {p7, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "cacheKeyFactory"

    invoke-static {p8, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "threadHandoffProducerQueue"

    invoke-static {p9, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p9, "suppressBitmapPrefetchingSupplier"

    invoke-static {p10, p9}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p9, "config"

    invoke-static {p11, p9}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lxr0;->a:LBs1;

    iput-object p4, p0, Lxr0;->b:Lm32;

    iput-object p7, p0, Lxr0;->c:Lm32;

    new-instance p1, LJc0;

    invoke-direct {p1, p2}, LJc0;-><init>(Ljava/util/Set;)V

    iput-object p1, p0, Lxr0;->d:LJc0;

    new-instance p1, LIc0;

    invoke-direct {p1, p3}, LIc0;-><init>(Ljava/util/Set;)V

    iput-object p1, p0, Lxr0;->e:LIc0;

    new-instance p1, Ljava/util/concurrent/atomic/AtomicLong;

    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicLong;-><init>()V

    iput-object p1, p0, Lxr0;->i:Ljava/util/concurrent/atomic/AtomicLong;

    iput-object p5, p0, Lxr0;->f:LdZ0;

    iput-object p6, p0, Lxr0;->g:LdZ0;

    iput-object p8, p0, Lxr0;->h:LwN;

    iput-object p11, p0, Lxr0;->j:Lzr0;

    return-void
.end method


# virtual methods
.method public final a(LIr0;Ljava/lang/Object;LHr0;LsH1;Ljava/lang/String;)Lt0;
    .locals 8

    if-nez p1, :cond_0

    new-instance p1, Ljava/lang/NullPointerException;

    invoke-direct {p1}, Ljava/lang/NullPointerException;-><init>()V

    invoke-static {p1}, Lfk0;->Q(Ljava/lang/Exception;)LxU1;

    move-result-object p1

    return-object p1

    :cond_0
    :try_start_0
    iget-object v0, p0, Lxr0;->a:LBs1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lpe0;->F()V

    invoke-virtual {v0, p1}, LBs1;->a(LIr0;)Lus1;

    move-result-object v1

    iget-object v2, p1, LIr0;->p:LDq1;

    if-eqz v2, :cond_1

    invoke-virtual {v0, v1}, LBs1;->c(Lus1;)Lus1;

    move-result-object v1

    :cond_1
    move-object v2, v1

    if-nez p3, :cond_2

    sget-object p3, LHr0;->b:LHr0;

    :cond_2
    move-object v1, p0

    move-object v3, p1

    move-object v5, p2

    move-object v4, p3

    move-object v6, p4

    move-object v7, p5

    goto :goto_0

    :catch_0
    move-exception v0

    move-object p1, v0

    goto :goto_1

    :goto_0
    invoke-virtual/range {v1 .. v7}, Lxr0;->d(Lus1;LIr0;LHr0;Ljava/lang/Object;LsH1;Ljava/lang/String;)Lt0;

    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object p1

    :goto_1
    invoke-static {p1}, Lfk0;->Q(Ljava/lang/Exception;)LxU1;

    move-result-object p1

    return-object p1
.end method

.method public final b(Landroid/net/Uri;LGr0;)Z
    .locals 4

    invoke-static {p1}, LJr0;->d(Landroid/net/Uri;)LJr0;

    move-result-object p1

    iput-object p2, p1, LJr0;->g:LGr0;

    invoke-virtual {p1}, LJr0;->a()LIr0;

    move-result-object p1

    iget-object p2, p0, Lxr0;->c:Lm32;

    invoke-interface {p2}, Lm32;->get()Ljava/lang/Object;

    move-result-object p2

    const-string v0, "get(...)"

    invoke-static {p2, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p2, LsU;

    iget-object v0, p0, Lxr0;->h:LwN;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v1, p1, LIr0;->b:Landroid/net/Uri;

    invoke-virtual {v0, v1}, LwN;->F(Landroid/net/Uri;)LtU1;

    move-result-object v0

    iget-object v1, p1, LIr0;->a:LGr0;

    const-string v2, "getCacheChoice(...)"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, Landroid/os/StrictMode;->allowThreadDiskReads()Landroid/os/StrictMode$ThreadPolicy;

    move-result-object v2

    :try_start_0
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    if-eqz v1, :cond_2

    const/4 v3, 0x1

    if-eq v1, v3, :cond_1

    const/4 p2, 0x2

    if-ne v1, p2, :cond_0

    invoke-virtual {p0, p1}, Lxr0;->c(LIr0;)Z

    move-result p1

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :cond_1
    invoke-virtual {p2}, LsU;->b()Lor;

    move-result-object p1

    invoke-virtual {p1, v0}, Lor;->b(LtU1;)Z

    move-result p1

    goto :goto_0

    :cond_2
    invoke-virtual {p2}, LsU;->c()Lor;

    move-result-object p1

    invoke-virtual {p1, v0}, Lor;->b(LtU1;)Z

    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_0
    invoke-static {v2}, Landroid/os/StrictMode;->setThreadPolicy(Landroid/os/StrictMode$ThreadPolicy;)V

    return p1

    :goto_1
    invoke-static {v2}, Landroid/os/StrictMode;->setThreadPolicy(Landroid/os/StrictMode$ThreadPolicy;)V

    throw p1
.end method

.method public final c(LIr0;)Z
    .locals 2

    iget-object v0, p0, Lxr0;->c:Lm32;

    invoke-interface {v0}, Lm32;->get()Ljava/lang/Object;

    move-result-object v0

    const-string v1, "get(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, LsU;

    iget-object v1, p0, Lxr0;->h:LwN;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object p1, p1, LIr0;->b:Landroid/net/Uri;

    invoke-virtual {v1, p1}, LwN;->F(Landroid/net/Uri;)LtU1;

    move-result-object p1

    invoke-virtual {v0}, LsU;->a()Lss0;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map$Entry;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lor;

    invoke-virtual {v1, p1}, Lor;->b(LtU1;)Z

    move-result v1

    if-eqz v1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_1
    const/4 p1, 0x0

    return p1
.end method

.method public final d(Lus1;LIr0;LHr0;Ljava/lang/Object;LsH1;Ljava/lang/String;)Lt0;
    .locals 12

    invoke-static {}, Lpe0;->F()V

    new-instance v4, Luy0;

    if-eqz p2, :cond_4

    const/4 v0, 0x1

    const/4 v11, 0x0

    iget-object v1, p0, Lxr0;->d:LJc0;

    if-nez p5, :cond_0

    goto :goto_0

    :cond_0
    new-instance v2, LJc0;

    const/4 v3, 0x2

    new-array v3, v3, [LsH1;

    aput-object v1, v3, v11

    aput-object p5, v3, v0

    invoke-direct {v2, v3}, LJc0;-><init>([LsH1;)V

    move-object v1, v2

    :goto_0
    iget-object v2, p0, Lxr0;->e:LIc0;

    invoke-direct {v4, v1, v2}, Luy0;-><init>(LJc0;LIc0;)V

    :try_start_0
    iget-object v1, p2, LIr0;->l:LHr0;

    iget v2, v1, LHr0;->a:I

    iget v5, p3, LHr0;->a:I

    if-le v2, v5, :cond_1

    move-object v6, v1

    :goto_1
    move v1, v0

    goto :goto_2

    :cond_1
    move-object v6, p3

    goto :goto_1

    :goto_2
    new-instance v0, LoS1;

    iget-object v2, p0, Lxr0;->i:Ljava/util/concurrent/atomic/AtomicLong;

    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicLong;->getAndIncrement()J

    move-result-wide v2

    invoke-static {v2, v3}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object v2

    iget-boolean v3, p2, LIr0;->e:Z

    if-nez v3, :cond_3

    iget-object v3, p2, LIr0;->b:Landroid/net/Uri;

    invoke-static {v3}, LCk2;->c(Landroid/net/Uri;)Z

    move-result v3

    if-nez v3, :cond_2

    goto :goto_3

    :cond_2
    move v8, v11

    goto :goto_4

    :catch_0
    move-exception v0

    move-object p1, v0

    goto :goto_5

    :cond_3
    :goto_3
    move v8, v1

    :goto_4
    iget-object v9, p2, LIr0;->k:LZr1;

    iget-object v10, p0, Lxr0;->j:Lzr0;

    const/4 v7, 0x0

    move-object v1, p2

    move-object/from16 v5, p4

    move-object/from16 v3, p6

    invoke-direct/range {v0 .. v10}, LDm;-><init>(LIr0;Ljava/lang/String;Ljava/lang/String;Lys1;Ljava/lang/Object;LHr0;ZZLZr1;Lzr0;)V

    invoke-static {}, Lpe0;->F()V

    new-instance p2, LWy;

    invoke-direct {p2, p1, v0, v4, v11}, LWy;-><init>(Lus1;LoS1;Luy0;I)V

    invoke-static {}, Lpe0;->F()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object p2

    :goto_5
    invoke-static {p1}, Lfk0;->Q(Ljava/lang/Exception;)LxU1;

    move-result-object p1

    return-object p1

    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "Required value was null."

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final e(Lus1;LIr0;Ljava/lang/Object;)Lt0;
    .locals 11

    sget-object v9, LZr1;->c:LZr1;

    new-instance v4, Luy0;

    iget-object v0, p0, Lxr0;->d:LJc0;

    iget-object v1, p0, Lxr0;->e:LIc0;

    invoke-direct {v4, v0, v1}, Luy0;-><init>(LJc0;LIc0;)V

    iget-object v0, p2, LIr0;->b:Landroid/net/Uri;

    const-string v1, "getSourceUri(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    :goto_0
    move-object v1, p2

    goto :goto_1

    :cond_0
    invoke-static {p2}, LJr0;->b(LIr0;)LJr0;

    move-result-object p2

    iput-object v0, p2, LJr0;->a:Landroid/net/Uri;

    invoke-virtual {p2}, LJr0;->a()LIr0;

    move-result-object p2

    goto :goto_0

    :goto_1
    :try_start_0
    iget-object p2, v1, LIr0;->l:LHr0;

    iget v0, p2, LHr0;->a:I
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    const/4 v2, 0x1

    if-le v0, v2, :cond_1

    :goto_2
    move-object v6, p2

    goto :goto_3

    :cond_1
    sget-object p2, LHr0;->b:LHr0;

    goto :goto_2

    :goto_3
    :try_start_1
    new-instance v0, LoS1;

    iget-object p2, p0, Lxr0;->i:Ljava/util/concurrent/atomic/AtomicLong;

    invoke-virtual {p2}, Ljava/util/concurrent/atomic/AtomicLong;->getAndIncrement()J

    move-result-wide v2

    invoke-static {v2, v3}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object v2

    iget-object v10, p0, Lxr0;->j:Lzr0;

    iget-object p2, v10, Lzr0;->u:Lne0;

    const/4 v8, 0x0

    const/4 v3, 0x0

    const/4 v7, 0x1

    move-object v5, p3

    invoke-direct/range {v0 .. v10}, LDm;-><init>(LIr0;Ljava/lang/String;Ljava/lang/String;Lys1;Ljava/lang/Object;LHr0;ZZLZr1;Lzr0;)V

    new-instance p2, LWy;

    const/4 p3, 0x1

    invoke-direct {p2, p1, v0, v4, p3}, LWy;-><init>(Lus1;LoS1;Luy0;I)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    return-object p2

    :catch_0
    move-exception v0

    move-object p1, v0

    invoke-static {p1}, Lfk0;->Q(Ljava/lang/Exception;)LxU1;

    move-result-object p1

    return-object p1
.end method
