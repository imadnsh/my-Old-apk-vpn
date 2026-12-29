.class public final Lcom/vungle/ads/internal/presenter/z;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/vungle/ads/internal/ui/m;


# instance fields
.field public final synthetic a:Lcom/vungle/ads/internal/presenter/b0;

.field public final synthetic b:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/vungle/ads/internal/presenter/b0;Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Lcom/vungle/ads/internal/presenter/z;->a:Lcom/vungle/ads/internal/presenter/b0;

    iput-object p2, p0, Lcom/vungle/ads/internal/presenter/z;->b:Ljava/lang/String;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Z)V
    .locals 5

    if-nez p1, :cond_1

    new-instance v0, Lcom/vungle/ads/LinkError;

    sget-object v1, Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;->DEEPLINK_OPEN_FAILED:Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;

    iget-object v2, p0, Lcom/vungle/ads/internal/presenter/z;->a:Lcom/vungle/ads/internal/presenter/b0;

    invoke-static {v2}, Lcom/vungle/ads/internal/presenter/b0;->a(Lcom/vungle/ads/internal/presenter/b0;)Z

    move-result v2

    if-eqz v2, :cond_0

    const-string v2, "Fail to open deeplink"

    goto :goto_0

    :cond_0
    const-string v2, "Fail to open "

    invoke-static {v2}, Lcom/iab/omid/library/vungle/internal/l;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    iget-object v3, p0, Lcom/vungle/ads/internal/presenter/z;->b:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    :goto_0
    invoke-direct {v0, v1, v2}, Lcom/vungle/ads/LinkError;-><init>(Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;Ljava/lang/String;)V

    iget-object v1, p0, Lcom/vungle/ads/internal/presenter/z;->a:Lcom/vungle/ads/internal/presenter/b0;

    invoke-virtual {v1}, Lcom/vungle/ads/internal/presenter/b0;->a()Lcom/vungle/ads/internal/util/u;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/vungle/ads/VungleError;->setLogEntry$vungle_ads_release(Lcom/vungle/ads/internal/util/u;)Lcom/vungle/ads/VungleError;

    move-result-object v0

    invoke-virtual {v0}, Lcom/vungle/ads/VungleError;->logErrorNoReturnValue$vungle_ads_release()V

    :cond_1
    iget-object v0, p0, Lcom/vungle/ads/internal/presenter/z;->a:Lcom/vungle/ads/internal/presenter/b0;

    iget-object v0, v0, Lcom/vungle/ads/internal/presenter/b0;->c:Lcom/vungle/ads/internal/model/m0;

    invoke-static {p1}, Ljava/lang/String;->valueOf(Z)Ljava/lang/String;

    move-result-object p1

    const/4 v1, 0x0

    const-string v2, "deeplink.click"

    invoke-virtual {v0, v2, p1, v1}, Lcom/vungle/ads/internal/model/m0;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;

    move-result-object p1

    if-eqz p1, :cond_2

    iget-object v0, p0, Lcom/vungle/ads/internal/presenter/z;->a:Lcom/vungle/ads/internal/presenter/b0;

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    new-instance v3, Lcom/vungle/ads/internal/network/p;

    invoke-direct {v3, v1}, Lcom/vungle/ads/internal/network/p;-><init>(Ljava/lang/String;)V

    iput-object v2, v3, Lcom/vungle/ads/internal/network/p;->i:Ljava/lang/String;

    invoke-virtual {v0}, Lcom/vungle/ads/internal/presenter/b0;->a()Lcom/vungle/ads/internal/util/u;

    move-result-object v1

    iput-object v1, v3, Lcom/vungle/ads/internal/network/p;->j:Lcom/vungle/ads/internal/util/u;

    invoke-virtual {v3}, Lcom/vungle/ads/internal/network/p;->a()Lcom/vungle/ads/internal/network/q;

    move-result-object v1

    invoke-virtual {v0}, Lcom/vungle/ads/internal/presenter/b0;->b()Lcom/vungle/ads/internal/network/r;

    move-result-object v3

    const/4 v4, 0x0

    invoke-virtual {v3, v1, v4}, Lcom/vungle/ads/internal/network/r;->a(Lcom/vungle/ads/internal/network/q;Z)V

    goto :goto_1

    :cond_2
    return-void
.end method
