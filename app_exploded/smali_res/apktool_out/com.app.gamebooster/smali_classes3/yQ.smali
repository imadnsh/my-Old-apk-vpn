.class public final LyQ;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcr0;


# static fields
.field public static g:LyQ;


# instance fields
.field public final synthetic a:I

.field public b:Ljava/lang/Object;

.field public c:Ljava/lang/Object;

.field public d:Ljava/lang/Object;

.field public e:Ljava/lang/Object;

.field public f:Ljava/lang/Object;


# direct methods
.method public constructor <init>(I)V
    .locals 7

    iput p1, p0, LyQ;->a:I

    sparse-switch p1, :sswitch_data_0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance p1, Ljava/lang/Object;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LyQ;->b:Ljava/lang/Object;

    .line 4
    new-instance p1, LW3;

    const/16 v0, 0xa

    invoke-direct {p1, p0, v0}, LW3;-><init>(Ljava/lang/Object;I)V

    iput-object p1, p0, LyQ;->f:Ljava/lang/Object;

    .line 5
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, LyQ;->d:Ljava/lang/Object;

    .line 6
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, LyQ;->e:Ljava/lang/Object;

    .line 7
    new-instance p1, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-direct {p1, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object p1, p0, LyQ;->c:Ljava/lang/Object;

    return-void

    .line 8
    :sswitch_0
    new-instance v2, Lio/sentry/protocol/w;

    .line 9
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 10
    new-instance v3, Lio/sentry/j3;

    .line 11
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v4, 0x0

    move-object v1, p0

    .line 12
    invoke-direct/range {v1 .. v6}, LyQ;-><init>(Lio/sentry/protocol/w;Lio/sentry/j3;Lio/sentry/j3;Lio/sentry/c;Ljava/lang/Boolean;)V

    return-void

    :sswitch_1
    move-object v1, p0

    .line 13
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    new-instance p1, Ljava/lang/Object;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 15
    iput-object p1, v1, LyQ;->b:Ljava/lang/Object;

    .line 16
    new-instance p1, Ldj;

    const/4 v0, 0x0

    .line 17
    invoke-direct {p1, v0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 18
    iput-object p1, v1, LyQ;->d:Ljava/lang/Object;

    .line 19
    new-instance p1, LE31;

    invoke-direct {p1}, LE31;-><init>()V

    .line 20
    iput-object p1, v1, LyQ;->e:Ljava/lang/Object;

    .line 21
    new-instance p1, LE31;

    invoke-direct {p1}, LE31;-><init>()V

    .line 22
    iput-object p1, v1, LyQ;->f:Ljava/lang/Object;

    return-void

    :sswitch_data_0
    .sparse-switch
        0x1 -> :sswitch_1
        0x6 -> :sswitch_0
    .end sparse-switch
.end method

.method public synthetic constructor <init>(IZ)V
    .locals 0

    .line 1
    iput p1, p0, LyQ;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(LOw2;Lm;LHU1;Lno1;)V
    .locals 1

    const/4 v0, 0x2

    iput v0, p0, LyQ;->a:I

    .line 44
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 45
    new-instance v0, LQ71;

    invoke-direct {v0, p0}, LQ71;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, LyQ;->f:Ljava/lang/Object;

    .line 46
    iput-object p1, p0, LyQ;->b:Ljava/lang/Object;

    .line 47
    iput-object p2, p0, LyQ;->c:Ljava/lang/Object;

    .line 48
    iput-object p3, p0, LyQ;->d:Ljava/lang/Object;

    .line 49
    iput-object p4, p0, LyQ;->e:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lcom/facebook/react/bridge/ReadableArray;Ljava/util/ArrayList;Ljava/lang/Boolean;Lcom/facebook/react/bridge/ReactApplicationContext;)V
    .locals 3

    const/4 v0, 0x5

    iput v0, p0, LyQ;->a:I

    .line 23
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 24
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, LyQ;->d:Ljava/lang/Object;

    const/4 v0, 0x0

    .line 25
    :goto_0
    invoke-interface {p1}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    move-result v1

    if-ge v0, v1, :cond_1

    .line 26
    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/ReadableArray;->getString(I)Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_0

    .line 27
    invoke-static {v1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v1

    .line 28
    iget-object v2, p0, LyQ;->d:Ljava/lang/Object;

    check-cast v2, Ljava/util/ArrayList;

    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_0
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    .line 29
    :cond_1
    iput-object p2, p0, LyQ;->e:Ljava/lang/Object;

    .line 30
    iput-object p3, p0, LyQ;->f:Ljava/lang/Object;

    .line 31
    iput-object p4, p0, LyQ;->b:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lio/sentry/protocol/w;Lio/sentry/j3;Lio/sentry/j3;Lio/sentry/c;Ljava/lang/Boolean;)V
    .locals 1

    const/4 v0, 0x6

    iput v0, p0, LyQ;->a:I

    .line 32
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 33
    iput-object p1, p0, LyQ;->b:Ljava/lang/Object;

    .line 34
    iput-object p2, p0, LyQ;->c:Ljava/lang/Object;

    .line 35
    iput-object p3, p0, LyQ;->d:Ljava/lang/Object;

    const/4 p1, 0x0

    .line 36
    invoke-static {p4, p5, p1, p1}, Lio/sentry/util/b;->h(Lio/sentry/c;Ljava/lang/Boolean;Ljava/lang/Double;Ljava/lang/Double;)Lio/sentry/c;

    move-result-object p1

    iput-object p1, p0, LyQ;->f:Ljava/lang/Object;

    .line 37
    iput-object p5, p0, LyQ;->e:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LyQ;)V
    .locals 7

    const/4 v0, 0x6

    iput v0, p0, LyQ;->a:I

    .line 38
    iget-object v0, p1, LyQ;->b:Ljava/lang/Object;

    move-object v2, v0

    check-cast v2, Lio/sentry/protocol/w;

    .line 39
    iget-object v0, p1, LyQ;->c:Ljava/lang/Object;

    move-object v3, v0

    check-cast v3, Lio/sentry/j3;

    .line 40
    iget-object v0, p1, LyQ;->d:Ljava/lang/Object;

    move-object v4, v0

    check-cast v4, Lio/sentry/j3;

    .line 41
    iget-object v0, p1, LyQ;->f:Ljava/lang/Object;

    move-object v5, v0

    check-cast v5, Lio/sentry/c;

    .line 42
    iget-object p1, p1, LyQ;->e:Ljava/lang/Object;

    move-object v6, p1

    check-cast v6, Ljava/lang/Boolean;

    move-object v1, p0

    .line 43
    invoke-direct/range {v1 .. v6}, LyQ;-><init>(Lio/sentry/protocol/w;Lio/sentry/j3;Lio/sentry/j3;Lio/sentry/c;Ljava/lang/Boolean;)V

    return-void
.end method

.method public static f(Lio/sentry/a3;Lio/sentry/c;Lio/sentry/U2;)LyQ;
    .locals 6

    if-eqz p2, :cond_4

    invoke-virtual {p2}, Lio/sentry/U2;->getEffectiveOrgId()Ljava/lang/String;

    move-result-object v0

    const-string v1, "sentry-org_id"

    invoke-virtual {p1, v1}, Lio/sentry/c;->b(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_0

    invoke-virtual {v1}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    if-eqz v0, :cond_1

    if-eqz v1, :cond_1

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {p2}, Lio/sentry/U2;->isStrictTraceContinuation()Z

    move-result v2

    if-eqz v2, :cond_4

    if-nez v0, :cond_2

    if-nez v1, :cond_2

    goto :goto_2

    :cond_2
    if-eqz v0, :cond_3

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    goto :goto_2

    :cond_3
    :goto_1
    invoke-virtual {p2}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p0

    sget-object p1, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const/4 p2, 0x0

    new-array p2, p2, [Ljava/lang/Object;

    const-string v0, "Not continuing trace due to strict org ID validation failure."

    invoke-interface {p0, p1, v0, p2}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    new-instance p0, LyQ;

    const/4 p1, 0x6

    invoke-direct {p0, p1}, LyQ;-><init>(I)V

    return-object p0

    :cond_4
    :goto_2
    new-instance v2, Lio/sentry/j3;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    new-instance v0, LyQ;

    iget-object v1, p0, Lio/sentry/a3;->a:Lio/sentry/protocol/w;

    iget-object v3, p0, Lio/sentry/a3;->b:Lio/sentry/j3;

    iget-object v5, p0, Lio/sentry/a3;->c:Ljava/lang/Boolean;

    move-object v4, p1

    invoke-direct/range {v0 .. v5}, LyQ;-><init>(Lio/sentry/protocol/w;Lio/sentry/j3;Lio/sentry/j3;Lio/sentry/c;Ljava/lang/Boolean;)V

    return-object v0
.end method


# virtual methods
.method public a(Lsl;Lte0;)Lou;
    .locals 7

    new-instance v0, LWE1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    const/4 v1, -0x1

    iput v1, v0, LWE1;->a:I

    iget-object v1, p0, LyQ;->b:Ljava/lang/Object;

    monitor-enter v1

    :try_start_0
    iget-object v2, p0, LyQ;->c:Ljava/lang/Object;

    check-cast v2, Ljava/lang/Throwable;

    if-eqz v2, :cond_0

    invoke-virtual {p1, v2}, Lsl;->b(Ljava/lang/Throwable;)V

    sget-object p1, Lbz2;->c:LPs;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v1

    return-object p1

    :catchall_0
    move-exception p1

    goto/16 :goto_5

    :cond_0
    :try_start_1
    iget-object v2, p0, LyQ;->d:Ljava/lang/Object;

    check-cast v2, Ldj;

    :cond_1
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    move-result v3

    add-int/lit8 v4, v3, 0x1

    invoke-virtual {v2, v3, v4}, Ljava/util/concurrent/atomic/AtomicInteger;->compareAndSet(II)Z

    move-result v3

    if-eqz v3, :cond_1

    const v2, 0x7ffffff

    and-int/2addr v2, v4

    const/4 v3, 0x1

    const/4 v5, 0x0

    if-ne v2, v3, :cond_2

    move v2, v3

    goto :goto_0

    :cond_2
    move v2, v5

    :goto_0
    ushr-int/lit8 v4, v4, 0x1b

    and-int/lit8 v4, v4, 0xf

    iput v4, v0, LWE1;->a:I

    iget-object v4, p0, LyQ;->e:Ljava/lang/Object;

    check-cast v4, LE31;

    invoke-virtual {v4, p1}, LE31;->a(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit v1

    if-eqz v2, :cond_6

    if-eqz p2, :cond_6

    :try_start_2
    invoke-interface {p2}, Lte0;->invoke()Ljava/lang/Object;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    goto :goto_4

    :catchall_1
    move-exception p2

    iget-object v1, p0, LyQ;->b:Ljava/lang/Object;

    monitor-enter v1

    :try_start_3
    iget-object v2, p0, LyQ;->c:Ljava/lang/Object;

    check-cast v2, Ljava/lang/Throwable;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    if-eqz v2, :cond_3

    :goto_1
    monitor-exit v1

    goto :goto_4

    :cond_3
    :try_start_4
    iput-object p2, p0, LyQ;->c:Ljava/lang/Object;

    iget-object v2, p0, LyQ;->e:Ljava/lang/Object;

    check-cast v2, LE31;

    iget-object v4, v2, LE31;->a:[Ljava/lang/Object;

    iget v2, v2, LE31;->b:I

    :goto_2
    if-ge v5, v2, :cond_4

    aget-object v6, v4, v5

    check-cast v6, Lsl;

    invoke-virtual {v6, p2}, Lsl;->b(Ljava/lang/Throwable;)V

    add-int/lit8 v5, v5, 0x1

    goto :goto_2

    :catchall_2
    move-exception p1

    goto :goto_3

    :cond_4
    iget-object p2, p0, LyQ;->e:Ljava/lang/Object;

    check-cast p2, LE31;

    invoke-virtual {p2}, LE31;->d()V

    iget-object p2, p0, LyQ;->d:Ljava/lang/Object;

    check-cast p2, Ldj;

    :cond_5
    invoke-virtual {p2}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    move-result v2

    ushr-int/lit8 v4, v2, 0x1b

    and-int/lit8 v4, v4, 0xf

    add-int/2addr v4, v3

    and-int/lit8 v4, v4, 0xf

    shl-int/lit8 v4, v4, 0x1b

    invoke-virtual {p2, v2, v4}, Ljava/util/concurrent/atomic/AtomicInteger;->compareAndSet(II)Z

    move-result v2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    if-eqz v2, :cond_5

    goto :goto_1

    :goto_3
    monitor-exit v1

    throw p1

    :cond_6
    :goto_4
    new-instance p2, LHw0;

    new-instance v1, Lrl;

    const/4 v2, 0x0

    invoke-direct {v1, p1, p0, v0, v2}, Lrl;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-direct {p2, v1}, LHw0;-><init>(Lrl;)V

    return-object p2

    :goto_5
    monitor-exit v1

    throw p1
.end method

.method public b(LxQ;)V
    .locals 2

    iget-object v0, p0, LyQ;->b:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, LyQ;->d:Ljava/lang/Object;

    check-cast v1, Ljava/util/ArrayList;

    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public c(LF00;Lar0;)LBN;
    .locals 3

    iget-object v0, p0, LyQ;->e:Ljava/lang/Object;

    check-cast v0, Lno1;

    iget-object p2, p2, Lar0;->a:Landroid/graphics/Bitmap$Config;

    invoke-interface {v0, p1, p2}, Lno1;->a(LF00;Landroid/graphics/Bitmap$Config;)LAN;

    move-result-object p2

    :try_start_0
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v0, Lts0;->d:Lts0;

    invoke-virtual {p1}, LF00;->H()V

    iget v1, p1, LF00;->c:I

    invoke-virtual {p1}, LF00;->H()V

    iget p1, p1, LF00;->d:I

    sget v2, LBN;->i:I

    new-instance v2, LBN;

    invoke-direct {v2, p2, v0, v1, p1}, LBN;-><init>(LAN;LMv1;II)V

    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    const-string v0, "is_rounded"

    sget-object v1, Lim;->c:Ljava/util/HashSet;

    invoke-virtual {v1, v0}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    iget-object v1, v2, Lim;->a:Ljava/util/HashMap;

    invoke-virtual {v1, v0, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_0
    invoke-virtual {p2}, LAN;->close()V

    return-object v2

    :catchall_0
    move-exception p1

    invoke-static {p2}, LAN;->h(LAN;)V

    throw p1
.end method

.method public d(LF00;ILMv1;Lar0;)LVy;
    .locals 2

    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1}, LF00;->H()V

    iget-object v0, p1, LF00;->b:Ler0;

    if-eqz v0, :cond_0

    sget-object v1, Ler0;->c:Ler0;

    if-ne v0, v1, :cond_1

    :cond_0
    invoke-virtual {p1}, LF00;->i()Ljava/io/InputStream;

    move-result-object v0

    if-eqz v0, :cond_1

    sget-object v1, Lfr0;->d:Ljava/lang/Object;

    :try_start_0
    invoke-static {v0}, LYI;->n(Ljava/io/InputStream;)Ler0;

    move-result-object v0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    iput-object v0, p1, LF00;->b:Ler0;

    goto :goto_0

    :catch_0
    move-exception p1

    invoke-static {p1}, LZI;->N(Ljava/lang/Throwable;)V

    const/4 p1, 0x0

    throw p1

    :cond_1
    :goto_0
    iget-object v0, p0, LyQ;->f:Ljava/lang/Object;

    check-cast v0, LQ71;

    invoke-virtual {v0, p1, p2, p3, p4}, LQ71;->d(LF00;ILMv1;Lar0;)LVy;

    move-result-object p1

    return-object p1
.end method

.method public e(Lkotlin/jvm/functions/Function1;)V
    .locals 5

    iget-object v0, p0, LyQ;->b:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, LyQ;->e:Ljava/lang/Object;

    check-cast v1, LE31;

    iget-object v2, p0, LyQ;->f:Ljava/lang/Object;

    check-cast v2, LE31;

    iput-object v2, p0, LyQ;->e:Ljava/lang/Object;

    iput-object v1, p0, LyQ;->f:Ljava/lang/Object;

    iget-object v2, p0, LyQ;->d:Ljava/lang/Object;

    check-cast v2, Ldj;

    :cond_0
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    move-result v3

    ushr-int/lit8 v4, v3, 0x1b

    and-int/lit8 v4, v4, 0xf

    add-int/lit8 v4, v4, 0x1

    and-int/lit8 v4, v4, 0xf

    shl-int/lit8 v4, v4, 0x1b

    invoke-virtual {v2, v3, v4}, Ljava/util/concurrent/atomic/AtomicInteger;->compareAndSet(II)Z

    move-result v3

    if-eqz v3, :cond_0

    iget v2, v1, LE31;->b:I

    const/4 v3, 0x0

    :goto_0
    if-ge v3, v2, :cond_1

    invoke-virtual {v1, v3}, LE31;->f(I)Ljava/lang/Object;

    move-result-object v4

    invoke-interface {p1, v4}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_1
    invoke-virtual {v1}, LE31;->d()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-void

    :goto_1
    monitor-exit v0

    throw p1
.end method

.method public g(Landroid/net/Uri;)Z
    .locals 4

    invoke-virtual {p1}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_3

    invoke-virtual {p1}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    move-result-object v0

    const-string v2, "data"

    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-virtual {p1}, Landroid/net/Uri;->getSchemeSpecificPart()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1}, Landroid/net/Uri;->getSchemeSpecificPart()Ljava/lang/String;

    move-result-object p1

    const-string v2, ";"

    invoke-virtual {p1, v2}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    move-result p1

    invoke-virtual {v0, v1, p1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object p1

    iget-object v0, p0, LyQ;->c:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    if-nez v0, :cond_0

    iput-object p1, p0, LyQ;->c:Ljava/lang/Object;

    goto :goto_0

    :cond_0
    invoke-virtual {v0, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, LyQ;->c:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    const-string v2, "/"

    invoke-virtual {v0, v2}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v0

    aget-object v0, v0, v1

    invoke-virtual {p1, v2}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v3

    aget-object v3, v3, v1

    invoke-virtual {v0, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object p1, p0, LyQ;->c:Ljava/lang/Object;

    check-cast p1, Ljava/lang/String;

    invoke-virtual {p1, v2}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object p1

    aget-object p1, p1, v1

    const-string v0, "/*"

    invoke-virtual {p1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LyQ;->c:Ljava/lang/Object;

    goto :goto_0

    :cond_1
    iget-object v0, p0, LyQ;->c:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    invoke-virtual {v0, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result p1

    if-nez p1, :cond_2

    const-string p1, "*/*"

    iput-object p1, p0, LyQ;->c:Ljava/lang/Object;

    :cond_2
    :goto_0
    const/4 p1, 0x1

    return p1

    :cond_3
    return v1
.end method

.method public h(Landroid/net/Uri;)Z
    .locals 5

    invoke-virtual {p1}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {p1}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    move-result-object v0

    const-string v2, "content"

    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    :cond_0
    const-string v0, "file"

    invoke-virtual {p1}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_9

    :cond_1
    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Landroid/webkit/MimeTypeMap;->getFileExtensionFromUrl(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const/4 v2, 0x0

    if-eqz v0, :cond_2

    invoke-static {}, Landroid/webkit/MimeTypeMap;->getSingleton()Landroid/webkit/MimeTypeMap;

    move-result-object v3

    invoke-virtual {v3, v0}, Landroid/webkit/MimeTypeMap;->getMimeTypeFromExtension(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    goto :goto_0

    :cond_2
    move-object v0, v2

    :goto_0
    if-nez v0, :cond_4

    iget-object v0, p0, LyQ;->b:Ljava/lang/Object;

    check-cast v0, Lcom/facebook/react/bridge/ReactApplicationContext;

    iget-object v3, p0, LyQ;->f:Ljava/lang/Object;

    check-cast v3, Ljava/lang/Boolean;

    invoke-static {v0, p1, v3}, LPx1;->c(Landroid/content/Context;Landroid/net/Uri;Ljava/lang/Boolean;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Landroid/webkit/MimeTypeMap;->getFileExtensionFromUrl(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_3

    invoke-static {}, Landroid/webkit/MimeTypeMap;->getSingleton()Landroid/webkit/MimeTypeMap;

    move-result-object v0

    invoke-virtual {v0, p1}, Landroid/webkit/MimeTypeMap;->getMimeTypeFromExtension(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    :cond_3
    move-object v0, v2

    :cond_4
    const-string p1, "*/*"

    if-nez v0, :cond_5

    move-object v0, p1

    :cond_5
    iget-object v2, p0, LyQ;->c:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    if-nez v2, :cond_6

    iput-object v0, p0, LyQ;->c:Ljava/lang/Object;

    goto :goto_1

    :cond_6
    invoke-virtual {v2, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v2

    if-nez v2, :cond_7

    iget-object v2, p0, LyQ;->c:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    const-string v3, "/"

    invoke-virtual {v2, v3}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v2

    aget-object v2, v2, v1

    invoke-virtual {v0, v3}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v4

    aget-object v4, v4, v1

    invoke-virtual {v2, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_7

    iget-object p1, p0, LyQ;->c:Ljava/lang/Object;

    check-cast p1, Ljava/lang/String;

    invoke-virtual {p1, v3}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object p1

    aget-object p1, p1, v1

    const-string v0, "/*"

    invoke-virtual {p1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LyQ;->c:Ljava/lang/Object;

    goto :goto_1

    :cond_7
    iget-object v1, p0, LyQ;->c:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    invoke-virtual {v1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_8

    iput-object p1, p0, LyQ;->c:Ljava/lang/Object;

    :cond_8
    :goto_1
    const/4 p1, 0x1

    return p1

    :cond_9
    return v1
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    iget v0, p0, LyQ;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :pswitch_0
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "KmVersionRequirement(kind="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, LyQ;->b:Ljava/lang/Object;

    check-cast v1, LaI0;

    const/4 v2, 0x0

    if-eqz v1, :cond_2

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", level="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LyQ;->c:Ljava/lang/Object;

    check-cast v1, LZH0;

    if-eqz v1, :cond_1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", version="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LyQ;->f:Ljava/lang/Object;

    check-cast v1, LYH0;

    if-eqz v1, :cond_0

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", errorCode="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LyQ;->d:Ljava/lang/Object;

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", message="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LyQ;->e:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    const/16 v2, 0x29

    invoke-static {v0, v1, v2}, LGD0;->m(Ljava/lang/StringBuilder;Ljava/lang/String;C)Ljava/lang/String;

    move-result-object v0

    return-object v0

    :cond_0
    const-string v0, "version"

    invoke-static {v0}, Lbz0;->d0(Ljava/lang/String;)V

    throw v2

    :cond_1
    const-string v0, "level"

    invoke-static {v0}, Lbz0;->d0(Ljava/lang/String;)V

    throw v2

    :cond_2
    const-string v0, "kind"

    invoke-static {v0}, Lbz0;->d0(Ljava/lang/String;)V

    throw v2

    nop

    :pswitch_data_0
    .packed-switch 0x3
        :pswitch_0
    .end packed-switch
.end method
