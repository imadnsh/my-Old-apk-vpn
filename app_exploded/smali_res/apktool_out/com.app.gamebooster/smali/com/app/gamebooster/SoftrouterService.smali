.class public final Lcom/app/gamebooster/SoftrouterService;
.super Landroid/net/VpnService;
.source "SourceFile"

# interfaces
.implements Lnq2;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\n\n\u0002\u0010\u000b\n\u0002\u0008\u000b\u0008\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u001eB\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005H\u0086 \u00a2\u0006\u0004\u0008\u0006\u0010\u0004J\u0094\u0001\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0008\u001a\u00020\u00072\u0008\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u000c\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00072\u0008\u0010\u0018\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0019\u001a\u00020\u0014H\u0086 \u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0005H\u0086 \u00a2\u0006\u0004\u0008\u001c\u0010\u0004J\u0010\u0010\u001d\u001a\u00020\u0005H\u0086 \u00a2\u0006\u0004\u0008\u001d\u0010\u0004\u00a8\u0006\u001f"
    }
    d2 = {
        "Lcom/app/gamebooster/SoftrouterService;",
        "Landroid/net/VpnService;",
        "Lnq2;",
        "<init>",
        "()V",
        "LTi2;",
        "initialize",
        "",
        "tunFd",
        "",
        "dnsServers",
        "jFinalServerId",
        "jRegionId",
        "jFinalServerContinent",
        "jAppId",
        "jPingType",
        "jPingExperiments",
        "jPingPackets",
        "jSimultaneousPing",
        "rateLimitPercent",
        "",
        "allowMultiBridgeRoute",
        "jTcpRoutes",
        "jUdpRoutes",
        "jProxyRules",
        "jStats",
        "startClient",
        "(ILjava/lang/String;IIIIIIIIIZIILjava/lang/String;Z)I",
        "sendStatistics",
        "sendSimpleStatistics",
        "sh0",
        "app_productionRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x2,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final synthetic j:I


# instance fields
.field public final a:Ljava/lang/Object;

.field public b:Landroid/os/ParcelFileDescriptor;

.field public c:I

.field public d:LNq2;

.field public final e:Ljq2;

.field public final f:Llq2;

.field public final g:Lfq2;

.field public volatile h:Landroid/net/ConnectivityManager;

.field public final i:LW4;


# direct methods
.method public constructor <init>()V
    .locals 6

    invoke-direct {p0}, Landroid/net/VpnService;-><init>()V

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lcom/app/gamebooster/SoftrouterService;->a:Ljava/lang/Object;

    const/4 v0, -0x1

    iput v0, p0, Lcom/app/gamebooster/SoftrouterService;->c:I

    sget-object v0, LwN;->g:LjU;

    const-string v1, "KoinApplication has not been started"

    if-eqz v0, :cond_2

    iget-object v0, v0, LjU;->b:Ljava/lang/Object;

    check-cast v0, LTs;

    iget-object v0, v0, LTs;->e:Ljava/lang/Object;

    check-cast v0, LsM1;

    sget-object v2, LIF1;->a:LJF1;

    const-class v3, Ljq2;

    const/4 v4, 0x0

    invoke-static {v2, v3, v0, v4, v4}, LLz;->f(LJF1;Ljava/lang/Class;LsM1;LLv1;Lwl1;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljq2;

    iput-object v0, p0, Lcom/app/gamebooster/SoftrouterService;->e:Ljq2;

    sget-object v0, LwN;->g:LjU;

    if-eqz v0, :cond_1

    iget-object v0, v0, LjU;->b:Ljava/lang/Object;

    check-cast v0, LTs;

    iget-object v0, v0, LTs;->e:Ljava/lang/Object;

    check-cast v0, LsM1;

    const-class v3, Llq2;

    invoke-static {v2, v3, v0, v4, v4}, LLz;->f(LJF1;Ljava/lang/Class;LsM1;LLv1;Lwl1;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Llq2;

    iput-object v0, p0, Lcom/app/gamebooster/SoftrouterService;->f:Llq2;

    new-instance v0, LeA1;

    const/16 v3, 0xd

    invoke-direct {v0, p0, v3}, LeA1;-><init>(Ljava/lang/Object;I)V

    sget-object v3, LwN;->g:LjU;

    if-eqz v3, :cond_0

    iget-object v1, v3, LjU;->b:Ljava/lang/Object;

    check-cast v1, LTs;

    iget-object v1, v1, LTs;->e:Ljava/lang/Object;

    check-cast v1, LsM1;

    const-class v3, Lfq2;

    invoke-virtual {v2, v3}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v2

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    filled-new-array {v0}, [Ljava/lang/Object;

    move-result-object v0

    new-instance v3, Lwl1;

    invoke-static {v0}, Lli;->Q0([Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object v0

    const/4 v5, 0x2

    invoke-direct {v3, v5, v0}, Lwl1;-><init>(ILjava/util/ArrayList;)V

    invoke-virtual {v1, v2, v3, v4}, LsM1;->a(LXD0;Lwl1;LLv1;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lfq2;

    iput-object v0, p0, Lcom/app/gamebooster/SoftrouterService;->g:Lfq2;

    new-instance v0, LW4;

    const/4 v1, 0x3

    invoke-direct {v0, p0, v1}, LW4;-><init>(Ljava/lang/Object;I)V

    iput-object v0, p0, Lcom/app/gamebooster/SoftrouterService;->i:LW4;

    return-void

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static final native init(Ljava/lang/String;)I
.end method

.method public static final native initWithStats(Ljava/lang/String;)I
.end method

.method public static final native isSoftrouterStarted()I
.end method

.method public static final native setupLogger(Ljava/lang/String;IILjava/lang/String;)I
.end method

.method public static final native stopClient()V
.end method


# virtual methods
.method public final a()V
    .locals 7

    const-string v0, "Exception when closing TUN interface: "

    const-string v1, "Close TUN fd="

    iget-object v2, p0, Lcom/app/gamebooster/SoftrouterService;->a:Ljava/lang/Object;

    monitor-enter v2

    :try_start_0
    iget-object v3, p0, Lcom/app/gamebooster/SoftrouterService;->b:Landroid/os/ParcelFileDescriptor;

    if-eqz v3, :cond_0

    const-string v4, "Softrouter service"

    iget v5, p0, Lcom/app/gamebooster/SoftrouterService;->c:I

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v4, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    invoke-virtual {v3}, Landroid/os/ParcelFileDescriptor;->close()V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :catch_0
    move-exception v1

    :try_start_2
    const-string v3, "Softrouter service"

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v3, v0}, Lio/sentry/android/core/S;->h(Ljava/lang/String;Ljava/lang/String;)I

    :goto_0
    const/4 v0, 0x0

    iput-object v0, p0, Lcom/app/gamebooster/SoftrouterService;->b:Landroid/os/ParcelFileDescriptor;

    :cond_0
    const/4 v0, -0x1

    iput v0, p0, Lcom/app/gamebooster/SoftrouterService;->c:I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    monitor-exit v2

    return-void

    :goto_1
    monitor-exit v2

    throw v0
.end method

.method public final b(Lmq2;)I
    .locals 8

    const-string v0, "config"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "Softrouter service"

    const-string v1, "Opening TUN interface"

    invoke-static {v0, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    const-string v0, "Softrouter service"

    iget v1, p1, Lmq2;->h:I

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "User appId: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    const-string v0, "Softrouter service"

    iget-object v1, p1, Lmq2;->i:Ljava/util/List;

    move-object v2, v1

    check-cast v2, Ljava/lang/Iterable;

    const-string v3, ", "

    const/4 v6, 0x0

    const/16 v7, 0x3e

    const/4 v4, 0x0

    const/4 v5, 0x0

    invoke-static/range {v2 .. v7}, Ltz;->X0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "User packages: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    new-instance v1, Landroid/net/VpnService$Builder;

    invoke-direct {v1, p0}, Landroid/net/VpnService$Builder;-><init>(Landroid/net/VpnService;)V

    iget-object v0, p1, Lmq2;->i:Ljava/util/List;

    check-cast v0, Ljava/lang/Iterable;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    move-object v3, v0

    check-cast v3, Ljava/lang/String;

    :try_start_0
    invoke-virtual {v1, v3}, Landroid/net/VpnService$Builder;->addAllowedApplication(Ljava/lang/String;)Landroid/net/VpnService$Builder;

    move-result-object v0

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "addAllowedApplication ("

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, ") error "

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v3, "Softrouter service"

    invoke-static {v3, v0}, Lio/sentry/android/core/S;->h(Ljava/lang/String;Ljava/lang/String;)I

    invoke-static {v0}, Lcom/app/gamebooster/Utils;->syslogX(Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    const/4 v2, -0x1

    :try_start_1
    const-string v0, "app"

    invoke-virtual {v1, v0}, Landroid/net/VpnService$Builder;->setSession(Ljava/lang/String;)Landroid/net/VpnService$Builder;

    const-string v0, "10.7.7.2"

    const/16 v3, 0x18

    invoke-virtual {v1, v0, v3}, Landroid/net/VpnService$Builder;->addAddress(Ljava/lang/String;I)Landroid/net/VpnService$Builder;

    move-result-object v0

    const-string v3, "0.0.0.0"

    const/4 v4, 0x0

    invoke-virtual {v0, v3, v4}, Landroid/net/VpnService$Builder;->addRoute(Ljava/lang/String;I)Landroid/net/VpnService$Builder;

    iget-object p1, p1, Lmq2;->j:Ljava/lang/String;

    if-eqz p1, :cond_1

    const-string v0, "system"

    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    const-string v0, ","

    filled-new-array {v0}, [Ljava/lang/String;

    move-result-object v0

    const/4 v3, 0x6

    invoke-static {p1, v0, v3}, Lx12;->X0(Ljava/lang/CharSequence;[Ljava/lang/String;I)Ljava/util/List;

    move-result-object p1

    check-cast p1, Ljava/lang/Iterable;

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-static {v0}, Lx12;->n1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Landroid/net/VpnService$Builder;->addDnsServer(Ljava/lang/String;)Landroid/net/VpnService$Builder;

    goto :goto_1

    :catch_1
    move-exception v0

    move-object p1, v0

    goto :goto_4

    :cond_1
    iget-object p1, p0, Lcom/app/gamebooster/SoftrouterService;->a:Ljava/lang/Object;

    monitor-enter p1
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    :try_start_2
    invoke-virtual {v1}, Landroid/net/VpnService$Builder;->establish()Landroid/os/ParcelFileDescriptor;

    move-result-object v0

    iput-object v0, p0, Lcom/app/gamebooster/SoftrouterService;->b:Landroid/os/ParcelFileDescriptor;

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Landroid/os/ParcelFileDescriptor;->getFd()I

    move-result v0

    goto :goto_2

    :catchall_0
    move-exception v0

    goto :goto_3

    :cond_2
    move v0, v2

    :goto_2
    iput v0, p0, Lcom/app/gamebooster/SoftrouterService;->c:I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :try_start_3
    monitor-exit p1

    iget-object p1, p0, Lcom/app/gamebooster/SoftrouterService;->e:Ljq2;

    new-instance v1, Liq2;

    const/4 v3, 0x3

    const/4 v4, 0x0

    invoke-direct {v1, v3, v4}, Liq2;-><init>(ILjava/lang/String;)V

    iget-object p1, p1, Ljq2;->a:LpT1;

    invoke-virtual {p1, v1}, LpT1;->b(Ljava/lang/Object;)Z

    move v2, v0

    goto :goto_5

    :goto_3
    monitor-exit p1

    throw v0
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_1

    :goto_4
    invoke-virtual {p0}, Lcom/app/gamebooster/SoftrouterService;->a()V

    const-string v0, "Softrouter service"

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v3, "openTunnel() error: "

    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v0, p1}, Lio/sentry/android/core/S;->h(Ljava/lang/String;Ljava/lang/String;)I

    :goto_5
    return v2
.end method

.method public final c(ILmq2;)I
    .locals 19

    move-object/from16 v0, p2

    const-string v1, "config"

    invoke-static {v0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v4, v0, Lmq2;->j:Ljava/lang/String;

    iget v5, v0, Lmq2;->a:I

    iget v6, v0, Lmq2;->b:I

    iget v7, v0, Lmq2;->c:I

    iget v8, v0, Lmq2;->h:I

    iget v9, v0, Lmq2;->d:I

    iget v10, v0, Lmq2;->e:I

    iget v11, v0, Lmq2;->f:I

    iget v12, v0, Lmq2;->g:I

    iget v13, v0, Lmq2;->l:I

    iget-boolean v14, v0, Lmq2;->m:Z

    iget v15, v0, Lmq2;->n:I

    iget v1, v0, Lmq2;->o:I

    iget-object v0, v0, Lmq2;->p:Ljava/lang/String;

    const/16 v18, 0x0

    move-object/from16 v2, p0

    move/from16 v3, p1

    move-object/from16 v17, v0

    move/from16 v16, v1

    invoke-virtual/range {v2 .. v18}, Lcom/app/gamebooster/SoftrouterService;->startClient(ILjava/lang/String;IIIIIIIIIZIILjava/lang/String;Z)I

    move-result v0

    return v0
.end method

.method public final d()V
    .locals 3

    iget-object v0, p0, Lcom/app/gamebooster/SoftrouterService;->h:Landroid/net/ConnectivityManager;

    if-nez v0, :cond_0

    return-void

    :cond_0
    const/4 v1, 0x0

    iput-object v1, p0, Lcom/app/gamebooster/SoftrouterService;->h:Landroid/net/ConnectivityManager;

    :try_start_0
    iget-object v1, p0, Lcom/app/gamebooster/SoftrouterService;->i:LW4;

    invoke-virtual {v0, v1}, Landroid/net/ConnectivityManager;->unregisterNetworkCallback(Landroid/net/ConnectivityManager$NetworkCallback;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception v0

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Error unregistering network callback: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "Softrouter service"

    invoke-static {v1, v0}, Lio/sentry/android/core/S;->h(Ljava/lang/String;Ljava/lang/String;)I

    return-void
.end method

.method public final native initialize()V
.end method

.method public final onCreate()V
    .locals 5

    sget-object v0, LwN;->g:LjU;

    if-eqz v0, :cond_0

    iget-object v0, v0, LjU;->b:Ljava/lang/Object;

    check-cast v0, LTs;

    iget-object v0, v0, LTs;->e:Ljava/lang/Object;

    check-cast v0, LsM1;

    const-class v1, LNq2;

    sget-object v2, LIF1;->a:LJF1;

    invoke-virtual {v2, v1}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v1

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    filled-new-array {p0}, [Ljava/lang/Object;

    move-result-object v2

    new-instance v3, Lwl1;

    invoke-static {v2}, Lli;->Q0([Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object v2

    const/4 v4, 0x2

    invoke-direct {v3, v4, v2}, Lwl1;-><init>(ILjava/util/ArrayList;)V

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v3, v2}, LsM1;->a(LXD0;Lwl1;LLv1;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LNq2;

    iput-object v0, p0, Lcom/app/gamebooster/SoftrouterService;->d:LNq2;

    return-void

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "KoinApplication has not been started"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final onDestroy()V
    .locals 3

    invoke-super {p0}, Landroid/app/Service;->onDestroy()V

    iget-object v0, p0, Lcom/app/gamebooster/SoftrouterService;->g:Lfq2;

    iget-object v1, v0, Lfq2;->e:Ljr;

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, Ljr;->h(Ljava/lang/Throwable;)Z

    iget-object v0, v0, Lfq2;->d:LuF;

    invoke-static {v0, v2}, LZI;->k(LSG;Ljava/util/concurrent/CancellationException;)V

    iget-object v0, p0, Lcom/app/gamebooster/SoftrouterService;->d:LNq2;

    if-eqz v0, :cond_0

    sget-object v1, Lsq2;->a:Lsq2;

    invoke-virtual {v0, v1}, LNq2;->g(Lxq2;)V

    const/4 v0, 0x1

    :try_start_0
    invoke-virtual {p0, v0}, Landroid/app/Service;->stopForeground(Z)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception v0

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Error stopping foreground: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "Softrouter service"

    invoke-static {v1, v0}, Lio/sentry/android/core/S;->h(Ljava/lang/String;Ljava/lang/String;)I

    return-void

    :cond_0
    const-string v0, "sessionManager"

    invoke-static {v0}, Lbz0;->d0(Ljava/lang/String;)V

    throw v2
.end method

.method public final onStartCommand(Landroid/content/Intent;II)I
    .locals 5

    const/4 p2, 0x1

    const-string p3, "Softrouter service"

    if-nez p1, :cond_0

    const-string p1, "Service restarted by system"

    invoke-static {p3, p1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    return p2

    :cond_0
    invoke-virtual {p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "service action "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {p3, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    invoke-virtual {p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    const-string v2, "sessionManager"

    if-eqz v0, :cond_7

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v3

    const v4, -0x58f040a7

    if-eq v3, v4, :cond_4

    const v4, 0x2198a2c0    # 1.0343E-18f

    if-eq v3, v4, :cond_1

    goto :goto_0

    :cond_1
    const-string v3, "com.app.gamebooster.LANGUAGE_CHANGE"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    goto :goto_0

    :cond_2
    iget-object p1, p0, Lcom/app/gamebooster/SoftrouterService;->d:LNq2;

    if-eqz p1, :cond_3

    sget-object p3, Luq2;->a:Luq2;

    invoke-virtual {p1, p3}, LNq2;->g(Lxq2;)V

    return p2

    :cond_3
    invoke-static {v2}, Lbz0;->d0(Ljava/lang/String;)V

    throw v1

    :cond_4
    const-string v3, "com.app.gamebooster.STOP"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_5

    goto :goto_0

    :cond_5
    iget-object p1, p0, Lcom/app/gamebooster/SoftrouterService;->d:LNq2;

    if-eqz p1, :cond_6

    sget-object p2, Ltq2;->a:Ltq2;

    invoke-virtual {p1, p2}, LNq2;->g(Lxq2;)V

    const/4 p1, 0x2

    return p1

    :cond_6
    invoke-static {v2}, Lbz0;->d0(Ljava/lang/String;)V

    throw v1

    :cond_7
    :goto_0
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v3, 0x22

    if-lt v0, v3, :cond_8

    invoke-static {p1}, LZH;->l(Landroid/content/Intent;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lmq2;

    goto :goto_1

    :cond_8
    const-string v0, "com.app.gamebooster.SESSION_CONFIG"

    invoke-virtual {p1, v0}, Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Lmq2;

    :goto_1
    if-nez p1, :cond_9

    const-string p1, "Start requested without session parameters; ignoring."

    invoke-static {p3, p1}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I

    return p2

    :cond_9
    iget-object p3, p0, Lcom/app/gamebooster/SoftrouterService;->d:LNq2;

    if-eqz p3, :cond_a

    new-instance v0, Lrq2;

    invoke-direct {v0, p1}, Lrq2;-><init>(Lmq2;)V

    invoke-virtual {p3, v0}, LNq2;->g(Lxq2;)V

    return p2

    :cond_a
    invoke-static {v2}, Lbz0;->d0(Ljava/lang/String;)V

    throw v1
.end method

.method public final onTaskRemoved(Landroid/content/Intent;)V
    .locals 1

    iget-object p1, p0, Lcom/app/gamebooster/SoftrouterService;->d:LNq2;

    if-eqz p1, :cond_0

    sget-object v0, Ltq2;->a:Ltq2;

    invoke-virtual {p1, v0}, LNq2;->g(Lxq2;)V

    return-void

    :cond_0
    const-string p1, "sessionManager"

    invoke-static {p1}, Lbz0;->d0(Ljava/lang/String;)V

    const/4 p1, 0x0

    throw p1
.end method

.method public final native sendSimpleStatistics()V
.end method

.method public final native sendStatistics()V
.end method

.method public final native startClient(ILjava/lang/String;IIIIIIIIIZIILjava/lang/String;Z)I
.end method
