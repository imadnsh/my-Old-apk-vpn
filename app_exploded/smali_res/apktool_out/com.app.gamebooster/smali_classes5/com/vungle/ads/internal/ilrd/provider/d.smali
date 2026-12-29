.class public final Lcom/vungle/ads/internal/ilrd/provider/d;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroid/os/Bundle;


# direct methods
.method public constructor <init>(Landroid/os/Bundle;)V
    .locals 0

    iput-object p1, p0, Lcom/vungle/ads/internal/ilrd/provider/d;->a:Landroid/os/Bundle;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    check-cast p1, Ljava/lang/String;

    const-string v0, "it"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lcom/vungle/ads/internal/ilrd/provider/MaxCommunicatorSubscriber;->a:Lcom/vungle/ads/internal/ilrd/provider/MaxCommunicatorSubscriber;

    iget-object v1, p0, Lcom/vungle/ads/internal/ilrd/provider/d;->a:Landroid/os/Bundle;

    invoke-static {v0, v1, p1}, Lcom/vungle/ads/internal/ilrd/provider/MaxCommunicatorSubscriber;->a(Lcom/vungle/ads/internal/ilrd/provider/MaxCommunicatorSubscriber;Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
