.class public final Lcom/vungle/ads/internal/presenter/n;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:Lcom/vungle/ads/internal/presenter/u;


# direct methods
.method public constructor <init>(Lcom/vungle/ads/internal/presenter/u;)V
    .locals 0

    iput-object p1, p0, Lcom/vungle/ads/internal/presenter/n;->a:Lcom/vungle/ads/internal/presenter/u;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    iget-object v0, p0, Lcom/vungle/ads/internal/presenter/n;->a:Lcom/vungle/ads/internal/presenter/u;

    iget-object v0, v0, Lcom/vungle/ads/internal/presenter/u;->d:Lcom/vungle/ads/internal/ui/x;

    iget-object v1, v0, Lcom/vungle/ads/internal/ui/x;->m:Landroid/webkit/WebView;

    if-eqz v1, :cond_0

    const-string v2, "window.vungle.mraidBridgeExt.notifyPresentAppStoreFailed(0)"

    invoke-virtual {v0, v1, v2}, Lcom/vungle/ads/internal/ui/x;->a(Landroid/webkit/WebView;Ljava/lang/String;)V

    :cond_0
    sget-object v0, LTi2;->a:LTi2;

    return-object v0
.end method
