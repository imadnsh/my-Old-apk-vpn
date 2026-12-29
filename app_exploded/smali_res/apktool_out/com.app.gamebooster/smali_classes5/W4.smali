.class public final LW4;
.super Landroid/net/ConnectivityManager$NetworkCallback;
.source "SourceFile"


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    iput p2, p0, LW4;->a:I

    iput-object p1, p0, LW4;->b:Ljava/lang/Object;

    invoke-direct {p0}, Landroid/net/ConnectivityManager$NetworkCallback;-><init>()V

    return-void
.end method


# virtual methods
.method public a()V
    .locals 5

    iget-object v0, p0, LW4;->b:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/core/internal/util/b;

    iget-object v0, v0, Lio/sentry/android/core/internal/util/b;->k:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    iget-object v0, p0, LW4;->b:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/core/internal/util/b;

    iget-object v0, v0, Lio/sentry/android/core/internal/util/b;->f:Lio/sentry/util/a;

    invoke-virtual {v0}, Lio/sentry/util/a;->c()V

    :try_start_0
    iget-object v2, p0, LW4;->b:Ljava/lang/Object;

    check-cast v2, Lio/sentry/android/core/internal/util/b;

    const/4 v3, 0x0

    iput-object v3, v2, Lio/sentry/android/core/internal/util/b;->h:Landroid/net/NetworkCapabilities;

    iget-object v2, p0, LW4;->b:Ljava/lang/Object;

    check-cast v2, Lio/sentry/android/core/internal/util/b;

    iput-object v3, v2, Lio/sentry/android/core/internal/util/b;->i:Landroid/net/Network;

    iget-object v2, p0, LW4;->b:Ljava/lang/Object;

    check-cast v2, Lio/sentry/android/core/internal/util/b;

    iget-object v3, v2, Lio/sentry/android/core/internal/util/b;->d:Lio/sentry/android/core/internal/util/c;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v3

    iput-wide v3, v2, Lio/sentry/android/core/internal/util/b;->j:J

    iget-object v2, p0, LW4;->b:Ljava/lang/Object;

    check-cast v2, Lio/sentry/android/core/internal/util/b;

    iget-object v2, v2, Lio/sentry/android/core/internal/util/b;->b:Lio/sentry/android/core/SentryAndroidOptions;

    invoke-virtual {v2}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v2

    sget-object v3, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v4, "Cache cleared - network lost/unavailable"

    new-array v1, v1, [Ljava/lang/Object;

    invoke-interface {v2, v3, v4, v1}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    iget-object v1, p0, LW4;->b:Ljava/lang/Object;

    check-cast v1, Lio/sentry/android/core/internal/util/b;

    iget-object v1, v1, Lio/sentry/android/core/internal/util/b;->e:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lio/sentry/T;

    sget-object v3, Lio/sentry/S;->DISCONNECTED:Lio/sentry/S;

    invoke-interface {v2, v3}, Lio/sentry/T;->e(Lio/sentry/S;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_1

    :cond_0
    invoke-virtual {v0}, Lio/sentry/util/a;->close()V

    return-void

    :goto_1
    :try_start_1
    invoke-virtual {v0}, Lio/sentry/util/a;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_2

    :catchall_1
    move-exception v0

    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_2
    throw v1
.end method

.method public onAvailable(Landroid/net/Network;)V
    .locals 3

    iget v0, p0, LW4;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0, p1}, Landroid/net/ConnectivityManager$NetworkCallback;->onAvailable(Landroid/net/Network;)V

    return-void

    :pswitch_0
    iget-object v0, p0, LW4;->b:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/core/internal/util/b;

    iput-object p1, v0, Lio/sentry/android/core/internal/util/b;->i:Landroid/net/Network;

    iget-object v0, p0, LW4;->b:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/core/internal/util/b;

    iget-object v0, v0, Lio/sentry/android/core/internal/util/b;->k:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->getAndSet(Z)Z

    move-result v0

    if-nez v0, :cond_1

    sget-object v0, Lio/sentry/android/core/internal/util/b;->n:Lio/sentry/util/a;

    invoke-virtual {v0}, Lio/sentry/util/a;->c()V

    :try_start_0
    sget-object v1, Lio/sentry/android/core/internal/util/b;->o:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/net/ConnectivityManager$NetworkCallback;

    invoke-virtual {v2, p1}, Landroid/net/ConnectivityManager$NetworkCallback;->onAvailable(Landroid/net/Network;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    invoke-virtual {v0}, Lio/sentry/util/a;->close()V

    goto :goto_3

    :goto_1
    :try_start_1
    invoke-virtual {v0}, Lio/sentry/util/a;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_2

    :catchall_1
    move-exception v0

    invoke-virtual {p1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_2
    throw p1

    :cond_1
    :goto_3
    return-void

    :pswitch_1
    const-string v0, "network"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, LW4;->b:Ljava/lang/Object;

    check-cast p1, LKi2;

    iget-object v0, p1, LKi2;->c:Landroid/os/Handler;

    iget-object p1, p1, LKi2;->d:LeA1;

    invoke-virtual {v0, p1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    const-wide/16 v1, 0xfa

    invoke-virtual {v0, p1, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    return-void

    :pswitch_2
    const-string v0, "network"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "[ConnectivityManager] The default network is now: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/app/gamebooster/Utils;->syslogX(Ljava/lang/String;)V

    return-void

    :pswitch_3
    new-instance p1, Lx4;

    const/4 v0, 0x2

    const/4 v1, 0x1

    invoke-direct {p1, p0, v1, v0}, Lx4;-><init>(Ljava/lang/Object;ZI)V

    invoke-static {}, Lfl2;->f()Landroid/os/Handler;

    move-result-object v0

    invoke-virtual {v0, p1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x2
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public onCapabilitiesChanged(Landroid/net/Network;Landroid/net/NetworkCapabilities;)V
    .locals 7

    iget v0, p0, LW4;->a:I

    packed-switch v0, :pswitch_data_0

    :pswitch_0
    invoke-super {p0, p1, p2}, Landroid/net/ConnectivityManager$NetworkCallback;->onCapabilitiesChanged(Landroid/net/Network;Landroid/net/NetworkCapabilities;)V

    return-void

    :pswitch_1
    iget-object v0, p0, LW4;->b:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/core/internal/util/b;

    iget-object v0, v0, Lio/sentry/android/core/internal/util/b;->i:Landroid/net/Network;

    invoke-virtual {p1, v0}, Landroid/net/Network;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    goto/16 :goto_a

    :cond_0
    iget-object v0, p0, LW4;->b:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/core/internal/util/b;

    iget-object v0, v0, Lio/sentry/android/core/internal/util/b;->h:Landroid/net/NetworkCapabilities;

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-nez v0, :cond_1

    move v3, v2

    goto :goto_0

    :cond_1
    move v3, v1

    :goto_0
    if-nez p2, :cond_2

    goto :goto_1

    :cond_2
    move v2, v1

    :goto_1
    if-eq v3, v2, :cond_3

    goto :goto_4

    :cond_3
    if-nez v0, :cond_4

    if-nez p2, :cond_4

    goto/16 :goto_8

    :cond_4
    sget-object v2, Lio/sentry/android/core/internal/util/b;->q:[I

    array-length v3, v2

    move v4, v1

    :goto_2
    if-ge v4, v3, :cond_6

    aget v5, v2, v4

    if-eqz v5, :cond_5

    invoke-virtual {v0, v5}, Landroid/net/NetworkCapabilities;->hasCapability(I)Z

    move-result v6

    invoke-virtual {p2, v5}, Landroid/net/NetworkCapabilities;->hasCapability(I)Z

    move-result v5

    if-eq v6, v5, :cond_5

    goto :goto_4

    :cond_5
    add-int/lit8 v4, v4, 0x1

    goto :goto_2

    :cond_6
    sget-object v2, Lio/sentry/android/core/internal/util/b;->p:[I

    array-length v3, v2

    :goto_3
    if-ge v1, v3, :cond_9

    aget v4, v2, v1

    invoke-virtual {v0, v4}, Landroid/net/NetworkCapabilities;->hasTransport(I)Z

    move-result v5

    invoke-virtual {p2, v4}, Landroid/net/NetworkCapabilities;->hasTransport(I)Z

    move-result v4

    if-eq v5, v4, :cond_8

    :goto_4
    iget-object v0, p0, LW4;->b:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/core/internal/util/b;

    invoke-virtual {v0, p2}, Lio/sentry/android/core/internal/util/b;->H(Landroid/net/NetworkCapabilities;)V

    iget-object v0, p0, LW4;->b:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/core/internal/util/b;

    invoke-virtual {v0}, Lio/sentry/android/core/internal/util/b;->i()Lio/sentry/S;

    move-result-object v0

    iget-object v1, p0, LW4;->b:Ljava/lang/Object;

    check-cast v1, Lio/sentry/android/core/internal/util/b;

    iget-object v1, v1, Lio/sentry/android/core/internal/util/b;->f:Lio/sentry/util/a;

    invoke-virtual {v1}, Lio/sentry/util/a;->c()V

    :try_start_0
    iget-object v2, p0, LW4;->b:Ljava/lang/Object;

    check-cast v2, Lio/sentry/android/core/internal/util/b;

    iget-object v2, v2, Lio/sentry/android/core/internal/util/b;->e:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_5
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_7

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lio/sentry/T;

    invoke-interface {v3, v0}, Lio/sentry/T;->e(Lio/sentry/S;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_5

    :catchall_0
    move-exception p1

    goto :goto_6

    :cond_7
    invoke-virtual {v1}, Lio/sentry/util/a;->close()V

    goto :goto_8

    :goto_6
    :try_start_1
    invoke-virtual {v1}, Lio/sentry/util/a;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_7

    :catchall_1
    move-exception p2

    invoke-virtual {p1, p2}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_7
    throw p1

    :cond_8
    add-int/lit8 v1, v1, 0x1

    goto :goto_3

    :cond_9
    :goto_8
    sget-object v0, Lio/sentry/android/core/internal/util/b;->n:Lio/sentry/util/a;

    invoke-virtual {v0}, Lio/sentry/util/a;->c()V

    :try_start_2
    sget-object v1, Lio/sentry/android/core/internal/util/b;->o:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_9
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_a

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/net/ConnectivityManager$NetworkCallback;

    invoke-virtual {v2, p1, p2}, Landroid/net/ConnectivityManager$NetworkCallback;->onCapabilitiesChanged(Landroid/net/Network;Landroid/net/NetworkCapabilities;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    goto :goto_9

    :catchall_2
    move-exception p1

    goto :goto_b

    :cond_a
    invoke-virtual {v0}, Lio/sentry/util/a;->close()V

    :goto_a
    return-void

    :goto_b
    :try_start_3
    invoke-virtual {v0}, Lio/sentry/util/a;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    goto :goto_c

    :catchall_3
    move-exception p2

    invoke-virtual {p1, p2}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_c
    throw p1

    :pswitch_2
    const-string v0, "network"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "networkCapabilities"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, LW4;->b:Ljava/lang/Object;

    check-cast p1, LKi2;

    invoke-virtual {p1}, LKi2;->a()V

    return-void

    :pswitch_3
    const-string v0, "network"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "networkCapabilities"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "[ConnectivityManager] The default network "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, " changed capabilities: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-static {p2}, Lcom/app/gamebooster/Utils;->syslogX(Ljava/lang/String;)V

    iget-object p2, p0, LW4;->b:Ljava/lang/Object;

    check-cast p2, Lcom/app/gamebooster/SoftrouterService;

    iget-object p2, p2, Lcom/app/gamebooster/SoftrouterService;->h:Landroid/net/ConnectivityManager;

    if-nez p2, :cond_b

    goto/16 :goto_e

    :cond_b
    invoke-virtual {p2, p1}, Landroid/net/ConnectivityManager;->getLinkProperties(Landroid/net/Network;)Landroid/net/LinkProperties;

    move-result-object p1

    if-nez p1, :cond_c

    goto/16 :goto_e

    :cond_c
    invoke-virtual {p2}, Landroid/net/ConnectivityManager;->getActiveNetwork()Landroid/net/Network;

    move-result-object v0

    if-nez v0, :cond_d

    goto :goto_e

    :cond_d
    invoke-virtual {p2, v0}, Landroid/net/ConnectivityManager;->getLinkProperties(Landroid/net/Network;)Landroid/net/LinkProperties;

    move-result-object p2

    if-nez p2, :cond_e

    goto :goto_e

    :cond_e
    invoke-virtual {p2}, Landroid/net/LinkProperties;->getInterfaceName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1}, Landroid/net/LinkProperties;->getInterfaceName()Ljava/lang/String;

    move-result-object p1

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Active default network "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ", currently changed network "

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/app/gamebooster/Utils;->syslogX(Ljava/lang/String;)V

    invoke-virtual {p2}, Landroid/net/LinkProperties;->getRoutes()Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_f
    :goto_d
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p2

    if-eqz p2, :cond_11

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Landroid/net/RouteInfo;

    invoke-virtual {p2}, Landroid/net/RouteInfo;->isDefaultRoute()Z

    move-result v0

    if-eqz v0, :cond_f

    invoke-virtual {p2}, Landroid/net/RouteInfo;->getGateway()Ljava/net/InetAddress;

    move-result-object p2

    if-nez p2, :cond_10

    goto :goto_d

    :cond_10
    instance-of v0, p2, Ljava/net/Inet4Address;

    if-eqz v0, :cond_f

    check-cast p2, Ljava/net/Inet4Address;

    invoke-virtual {p2}, Ljava/net/Inet4Address;->getHostAddress()Ljava/lang/String;

    move-result-object p1

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Updating gateway in libleaf: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/app/gamebooster/Utils;->syslogX(Ljava/lang/String;)V

    invoke-virtual {p2}, Ljava/net/Inet4Address;->getHostAddress()Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_11

    invoke-static {p1}, Lcom/app/gamebooster/Utils;->onGatewayDetected(Ljava/lang/String;)V

    :cond_11
    :goto_e
    return-void

    :pswitch_4
    const-string v0, "network"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "capabilities"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, Ly80;->h()Ly80;

    move-result-object p1

    sget-object v0, Lp81;->a:Ljava/lang/String;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Network capabilities changed: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, v0, p2}, Ly80;->e(Ljava/lang/String;Ljava/lang/String;)V

    iget-object p1, p0, LW4;->b:Ljava/lang/Object;

    check-cast p1, Lo81;

    iget-object p2, p1, Lo81;->f:Landroid/net/ConnectivityManager;

    invoke-static {p2}, Lp81;->a(Landroid/net/ConnectivityManager;)Ln81;

    move-result-object p2

    invoke-virtual {p1, p2}, LjE;->h(Ljava/lang/Object;)V

    return-void

    :pswitch_5
    const-string v0, "network"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "networkCapabilities"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p2}, LE2;->c(Landroid/net/NetworkCapabilities;)Landroid/net/TransportInfo;

    move-result-object p1

    instance-of p2, p1, Landroid/net/wifi/WifiInfo;

    const/4 v0, 0x0

    if-eqz p2, :cond_12

    check-cast p1, Landroid/net/wifi/WifiInfo;

    goto :goto_f

    :cond_12
    move-object p1, v0

    :goto_f
    if-nez p1, :cond_13

    goto :goto_10

    :cond_13
    iget-object p2, p0, LW4;->b:Ljava/lang/Object;

    check-cast p2, Landroid/content/Context;

    invoke-virtual {p2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p2

    const-string v1, "wifi"

    invoke-virtual {p2, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p2

    instance-of v1, p2, Landroid/net/wifi/WifiManager;

    if-eqz v1, :cond_14

    move-object v0, p2

    check-cast v0, Landroid/net/wifi/WifiManager;

    :cond_14
    if-nez v0, :cond_15

    goto :goto_10

    :cond_15
    invoke-virtual {p1}, Landroid/net/wifi/WifiInfo;->getRssi()I

    move-result p1

    invoke-static {v0}, LS2;->c(Landroid/net/wifi/WifiManager;)I

    move-result p2

    invoke-static {v0, p1}, LS2;->d(Landroid/net/wifi/WifiManager;I)I

    move-result v0

    new-instance v1, LYs2;

    mul-int/lit8 v2, v0, 0x64

    div-int/2addr v2, p2

    invoke-direct {v1, v0, p1, v2}, LYs2;-><init>(III)V

    sput-object v1, LZI;->c:LYs2;

    :goto_10
    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_0
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method public onLinkPropertiesChanged(Landroid/net/Network;Landroid/net/LinkProperties;)V
    .locals 3

    iget v0, p0, LW4;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0, p1, p2}, Landroid/net/ConnectivityManager$NetworkCallback;->onLinkPropertiesChanged(Landroid/net/Network;Landroid/net/LinkProperties;)V

    return-void

    :pswitch_0
    const-string v0, "network"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "linkProperties"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, LW4;->b:Ljava/lang/Object;

    check-cast p1, LKi2;

    iget-object p2, p1, LKi2;->c:Landroid/os/Handler;

    iget-object p1, p1, LKi2;->d:LeA1;

    invoke-virtual {p2, p1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    const-wide/16 v0, 0xfa

    invoke-virtual {p2, p1, v0, v1}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    return-void

    :pswitch_1
    const-string v0, "network"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "linkProperties"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "[ConnectivityManager] The default network "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, " changed link properties: "

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/app/gamebooster/Utils;->syslogX(Ljava/lang/String;)V

    invoke-virtual {p2}, Landroid/net/LinkProperties;->getDnsServers()Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/net/InetAddress;

    invoke-virtual {v0}, Ljava/net/InetAddress;->getHostAddress()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "[ConnectivityManager] New DNS "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/app/gamebooster/Utils;->syslogX(Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    invoke-virtual {p2}, Landroid/net/LinkProperties;->getInterfaceName()Ljava/lang/String;

    move-result-object p1

    iget-object p2, p0, LW4;->b:Ljava/lang/Object;

    check-cast p2, Lcom/app/gamebooster/SoftrouterService;

    iget-object p2, p2, Lcom/app/gamebooster/SoftrouterService;->b:Landroid/os/ParcelFileDescriptor;

    if-eqz p2, :cond_1

    if-eqz p1, :cond_1

    const-string p2, "tun"

    const/4 v0, 0x0

    invoke-static {p1, p2, v0}, LE12;->v0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result p1

    if-nez p1, :cond_1

    const-string p1, "[ConnectivityManager] Non VPN interface, ping routes"

    invoke-static {p1}, Lcom/app/gamebooster/Utils;->syslogX(Ljava/lang/String;)V

    :cond_1
    return-void

    :pswitch_data_0
    .packed-switch 0x3
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public onLost(Landroid/net/Network;)V
    .locals 3

    iget v0, p0, LW4;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0, p1}, Landroid/net/ConnectivityManager$NetworkCallback;->onLost(Landroid/net/Network;)V

    return-void

    :pswitch_0
    iget-object v0, p0, LW4;->b:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/core/internal/util/b;

    iget-object v0, v0, Lio/sentry/android/core/internal/util/b;->i:Landroid/net/Network;

    invoke-virtual {p1, v0}, Landroid/net/Network;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_1

    :cond_0
    invoke-virtual {p0}, LW4;->a()V

    sget-object v0, Lio/sentry/android/core/internal/util/b;->n:Lio/sentry/util/a;

    invoke-virtual {v0}, Lio/sentry/util/a;->c()V

    :try_start_0
    sget-object v1, Lio/sentry/android/core/internal/util/b;->o:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/net/ConnectivityManager$NetworkCallback;

    invoke-virtual {v2, p1}, Landroid/net/ConnectivityManager$NetworkCallback;->onLost(Landroid/net/Network;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_1
    invoke-virtual {v0}, Lio/sentry/util/a;->close()V

    :goto_1
    return-void

    :goto_2
    :try_start_1
    invoke-virtual {v0}, Lio/sentry/util/a;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_3

    :catchall_1
    move-exception v0

    invoke-virtual {p1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_3
    throw p1

    :pswitch_1
    const-string v0, "network"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, LW4;->b:Ljava/lang/Object;

    check-cast p1, LKi2;

    invoke-virtual {p1}, LKi2;->a()V

    return-void

    :pswitch_2
    const-string v0, "network"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "[ConnectivityManager] The application no longer has a default network. The last default network was "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/app/gamebooster/Utils;->syslogX(Ljava/lang/String;)V

    return-void

    :pswitch_3
    new-instance p1, Lx4;

    const/4 v0, 0x2

    const/4 v1, 0x0

    invoke-direct {p1, p0, v1, v0}, Lx4;-><init>(Ljava/lang/Object;ZI)V

    invoke-static {}, Lfl2;->f()Landroid/os/Handler;

    move-result-object v0

    invoke-virtual {v0, p1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void

    :pswitch_4
    const-string v0, "network"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, Ly80;->h()Ly80;

    move-result-object p1

    sget-object v0, Lp81;->a:Ljava/lang/String;

    const-string v1, "Network connection lost"

    invoke-virtual {p1, v0, v1}, Ly80;->e(Ljava/lang/String;Ljava/lang/String;)V

    iget-object p1, p0, LW4;->b:Ljava/lang/Object;

    check-cast p1, Lo81;

    iget-object v0, p1, Lo81;->f:Landroid/net/ConnectivityManager;

    invoke-static {v0}, Lp81;->a(Landroid/net/ConnectivityManager;)Ln81;

    move-result-object v0

    invoke-virtual {p1, v0}, LjE;->h(Ljava/lang/Object;)V

    return-void

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public onUnavailable()V
    .locals 3

    iget v0, p0, LW4;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0}, Landroid/net/ConnectivityManager$NetworkCallback;->onUnavailable()V

    return-void

    :pswitch_0
    invoke-virtual {p0}, LW4;->a()V

    sget-object v0, Lio/sentry/android/core/internal/util/b;->n:Lio/sentry/util/a;

    invoke-virtual {v0}, Lio/sentry/util/a;->c()V

    :try_start_0
    sget-object v1, Lio/sentry/android/core/internal/util/b;->o:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/net/ConnectivityManager$NetworkCallback;

    invoke-virtual {v2}, Landroid/net/ConnectivityManager$NetworkCallback;->onUnavailable()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_1

    :cond_0
    invoke-virtual {v0}, Lio/sentry/util/a;->close()V

    return-void

    :goto_1
    :try_start_1
    invoke-virtual {v0}, Lio/sentry/util/a;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_2

    :catchall_1
    move-exception v0

    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_2
    throw v1

    :pswitch_1
    iget-object v0, p0, LW4;->b:Ljava/lang/Object;

    check-cast v0, LKi2;

    invoke-virtual {v0}, LKi2;->a()V

    return-void

    :pswitch_data_0
    .packed-switch 0x4
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
