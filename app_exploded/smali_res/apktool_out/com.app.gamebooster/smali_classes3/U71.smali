.class public final LU71;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:Landroid/net/Network;

.field public final synthetic h:I

.field public final synthetic i:Ljava/lang/String;

.field public final synthetic j:LO5;


# direct methods
.method public constructor <init>(Landroid/net/Network;ILjava/lang/String;LO5;LyF;)V
    .locals 0

    iput-object p1, p0, LU71;->g:Landroid/net/Network;

    iput p2, p0, LU71;->h:I

    iput-object p3, p0, LU71;->i:Ljava/lang/String;

    iput-object p4, p0, LU71;->j:LO5;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 6

    new-instance v0, LU71;

    iget-object v3, p0, LU71;->i:Ljava/lang/String;

    iget-object v4, p0, LU71;->j:LO5;

    iget-object v1, p0, LU71;->g:Landroid/net/Network;

    iget v2, p0, LU71;->h:I

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, LU71;-><init>(Landroid/net/Network;ILjava/lang/String;LO5;LyF;)V

    iput-object p1, v0, LU71;->f:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LU71;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LU71;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LU71;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    iget v0, p0, LU71;->h:I

    iget-object v1, p0, LU71;->f:Ljava/lang/Object;

    check-cast v1, LSG;

    sget-object v2, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    new-instance p1, Ljava/net/Socket;

    invoke-direct {p1}, Ljava/net/Socket;-><init>()V

    invoke-interface {v1}, LSG;->getCoroutineContext()LHG;

    move-result-object v2

    invoke-static {v2}, Luh0;->y(LHG;)LZA0;

    move-result-object v2

    new-instance v3, LjV0;

    invoke-direct {v3, v1, p1}, LjV0;-><init>(LSG;Ljava/net/Socket;)V

    invoke-interface {v2, v3}, LZA0;->A(Lkotlin/jvm/functions/Function1;)LRU;

    move-result-object v1

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v2

    :try_start_0
    iget-object v4, p0, LU71;->g:Landroid/net/Network;

    if-eqz v4, :cond_0

    invoke-virtual {v4, p1}, Landroid/net/Network;->bindSocket(Ljava/net/Socket;)V

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_2

    :cond_0
    :goto_0
    invoke-virtual {p1, v0}, Ljava/net/Socket;->setSoTimeout(I)V

    new-instance v4, Ljava/net/InetSocketAddress;

    iget-object v5, p0, LU71;->i:Ljava/lang/String;

    const/16 v6, 0x1bb

    invoke-direct {v4, v5, v6}, Ljava/net/InetSocketAddress;-><init>(Ljava/lang/String;I)V

    invoke-virtual {p1, v4, v0}, Ljava/net/Socket;->connect(Ljava/net/SocketAddress;I)V

    iget-object v0, p0, LU71;->j:LO5;

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v4

    sub-long/2addr v4, v2

    long-to-double v2, v4

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-wide/high16 v4, 0x4024000000000000L    # 10.0

    mul-double/2addr v2, v4

    invoke-static {v2, v3}, Ljava/lang/Math;->rint(D)D

    move-result-wide v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    div-double/2addr v2, v4

    invoke-interface {v1}, LRU;->dispose()V

    :try_start_1
    invoke-virtual {p1}, Ljava/net/Socket;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_1

    :catchall_1
    move-exception p1

    invoke-static {p1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    :goto_1
    new-instance p1, Ljava/lang/Double;

    invoke-direct {p1, v2, v3}, Ljava/lang/Double;-><init>(D)V

    return-object p1

    :goto_2
    invoke-interface {v1}, LRU;->dispose()V

    :try_start_2
    invoke-virtual {p1}, Ljava/net/Socket;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    goto :goto_3

    :catchall_2
    move-exception p1

    invoke-static {p1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    :goto_3
    throw v0
.end method
