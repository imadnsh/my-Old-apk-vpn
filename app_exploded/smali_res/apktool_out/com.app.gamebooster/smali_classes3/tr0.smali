.class public final Ltr0;
.super Lnm;
.source "SourceFile"


# instance fields
.field public final synthetic a:Lcom/facebook/react/modules/image/ImageLoaderModule;

.field public final synthetic b:I

.field public final synthetic c:Lcom/facebook/react/bridge/Promise;


# direct methods
.method public constructor <init>(Lcom/facebook/react/modules/image/ImageLoaderModule;ILcom/facebook/react/bridge/Promise;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ltr0;->a:Lcom/facebook/react/modules/image/ImageLoaderModule;

    iput p2, p0, Ltr0;->b:I

    iput-object p3, p0, Ltr0;->c:Lcom/facebook/react/bridge/Promise;

    return-void
.end method


# virtual methods
.method public final d(LNJ;)V
    .locals 3

    :try_start_0
    iget-object v0, p0, Ltr0;->a:Lcom/facebook/react/modules/image/ImageLoaderModule;

    iget v1, p0, Ltr0;->b:I

    invoke-static {v0, v1}, Lcom/facebook/react/modules/image/ImageLoaderModule;->access$removeRequest(Lcom/facebook/react/modules/image/ImageLoaderModule;I)LNJ;

    iget-object v0, p0, Ltr0;->c:Lcom/facebook/react/bridge/Promise;

    const-string v1, "E_PREFETCH_FAILURE"

    move-object v2, p1

    check-cast v2, Lt0;

    invoke-virtual {v2}, Lt0;->c()Ljava/lang/Throwable;

    move-result-object v2

    invoke-interface {v0, v1, v2}, Lcom/facebook/react/bridge/Promise;->reject(Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-interface {p1}, LNJ;->close()Z

    return-void

    :catchall_0
    move-exception v0

    invoke-interface {p1}, LNJ;->close()Z

    throw v0
.end method

.method public final e(Lt0;)V
    .locals 3

    iget-object v0, p0, Ltr0;->c:Lcom/facebook/react/bridge/Promise;

    invoke-virtual {p1}, Lt0;->f()Z

    move-result v1

    if-nez v1, :cond_0

    return-void

    :cond_0
    :try_start_0
    iget-object v1, p0, Ltr0;->a:Lcom/facebook/react/modules/image/ImageLoaderModule;

    iget v2, p0, Ltr0;->b:I

    invoke-static {v1, v2}, Lcom/facebook/react/modules/image/ImageLoaderModule;->access$removeRequest(Lcom/facebook/react/modules/image/ImageLoaderModule;I)LNJ;

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-interface {v0, v1}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-interface {p1}, LNJ;->close()Z

    return-void

    :catchall_0
    move-exception v0

    goto :goto_0

    :catch_0
    move-exception v1

    :try_start_1
    const-string v2, "E_PREFETCH_FAILURE"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/Promise;->reject(Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    invoke-interface {p1}, LNJ;->close()Z

    return-void

    :goto_0
    invoke-interface {p1}, LNJ;->close()Z

    throw v0
.end method
