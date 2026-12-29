.class public final synthetic Lcom/vungle/ads/internal/downloader/p;
.super Lbf0;
.source "SourceFile"

# interfaces
.implements Lte0;


# direct methods
.method public constructor <init>(Lcom/vungle/ads/internal/downloader/u;)V
    .locals 7

    const-string v6, "getOrCreatePreDownloader()Lcom/vungle/ads/internal/downloader/AssetDownloader;"

    const/4 v2, 0x0

    const/4 v1, 0x0

    const-class v3, Lcom/vungle/ads/internal/downloader/u;

    const-string v5, "getOrCreatePreDownloader"

    move-object v0, p0

    move-object v4, p1

    invoke-direct/range {v0 .. v6}, Laf0;-><init>(IILjava/lang/Class;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 5

    iget-object v0, p0, Lot;->receiver:Ljava/lang/Object;

    check-cast v0, Lcom/vungle/ads/internal/downloader/u;

    iget-object v1, v0, Lcom/vungle/ads/internal/downloader/u;->h:Lcom/vungle/ads/internal/downloader/i;

    if-nez v1, :cond_2

    iget-object v1, v0, Lcom/vungle/ads/internal/downloader/u;->c:Ljava/util/concurrent/locks/ReentrantLock;

    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantLock;->lock()V

    :try_start_0
    iget-boolean v2, v0, Lcom/vungle/ads/internal/downloader/u;->e:Z

    if-eqz v2, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    iget-object v2, v0, Lcom/vungle/ads/internal/downloader/u;->h:Lcom/vungle/ads/internal/downloader/i;

    if-nez v2, :cond_1

    new-instance v2, Lcom/vungle/ads/internal/downloader/i;

    iget-object v3, v0, Lcom/vungle/ads/internal/downloader/u;->a:Lcom/vungle/ads/internal/executor/a;

    check-cast v3, Lcom/vungle/ads/internal/executor/d;

    iget-object v3, v3, Lcom/vungle/ads/internal/executor/d;->g:Lcom/vungle/ads/internal/executor/j;

    iget-object v4, v0, Lcom/vungle/ads/internal/downloader/u;->b:Lcom/vungle/ads/internal/util/PathProvider;

    invoke-direct {v2, v3, v4}, Lcom/vungle/ads/internal/downloader/i;-><init>(Lcom/vungle/ads/internal/executor/j;Lcom/vungle/ads/internal/util/PathProvider;)V

    iput-object v2, v0, Lcom/vungle/ads/internal/downloader/u;->h:Lcom/vungle/ads/internal/downloader/i;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_1
    move-object v0, v2

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :goto_0
    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    return-object v0

    :goto_1
    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    throw v0

    :cond_2
    return-object v1
.end method
