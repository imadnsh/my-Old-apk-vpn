.class public final Lcom/vungle/ads/internal/ilrd/provider/e;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:Lcom/vungle/ads/internal/ilrd/provider/MaxCommunicatorSubscriber;

.field public final synthetic b:Lcom/applovin/communicator/AppLovinCommunicatorMessage;


# direct methods
.method public constructor <init>(Lcom/vungle/ads/internal/ilrd/provider/MaxCommunicatorSubscriber;Lcom/applovin/communicator/AppLovinCommunicatorMessage;)V
    .locals 0

    iput-object p1, p0, Lcom/vungle/ads/internal/ilrd/provider/e;->a:Lcom/vungle/ads/internal/ilrd/provider/MaxCommunicatorSubscriber;

    iput-object p2, p0, Lcom/vungle/ads/internal/ilrd/provider/e;->b:Lcom/applovin/communicator/AppLovinCommunicatorMessage;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    iget-object v0, p0, Lcom/vungle/ads/internal/ilrd/provider/e;->a:Lcom/vungle/ads/internal/ilrd/provider/MaxCommunicatorSubscriber;

    iget-object v1, p0, Lcom/vungle/ads/internal/ilrd/provider/e;->b:Lcom/applovin/communicator/AppLovinCommunicatorMessage;

    invoke-virtual {v1}, Lcom/applovin/communicator/AppLovinCommunicatorMessage;->getMessageData()Landroid/os/Bundle;

    move-result-object v1

    const-string v2, "message.messageData"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v1}, Lcom/vungle/ads/internal/ilrd/provider/MaxCommunicatorSubscriber;->a(Landroid/os/Bundle;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;

    move-result-object v0

    return-object v0
.end method
