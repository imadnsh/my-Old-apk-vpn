.class public final Lcom/vungle/ads/internal/ui/o;
.super Landroid/webkit/WebViewRenderProcessClient;
.source "SourceFile"


# instance fields
.field public a:Lcom/vungle/ads/internal/ui/view/o;


# direct methods
.method public constructor <init>(Lcom/vungle/ads/internal/ui/view/o;)V
    .locals 0

    invoke-direct {p0}, Landroid/webkit/WebViewRenderProcessClient;-><init>()V

    iput-object p1, p0, Lcom/vungle/ads/internal/ui/o;->a:Lcom/vungle/ads/internal/ui/view/o;

    return-void
.end method


# virtual methods
.method public final onRenderProcessResponsive(Landroid/webkit/WebView;Landroid/webkit/WebViewRenderProcess;)V
    .locals 0

    const-string p2, "webView"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public final onRenderProcessUnresponsive(Landroid/webkit/WebView;Landroid/webkit/WebViewRenderProcess;)V
    .locals 1

    const-string v0, "webView"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-boolean v0, Lcom/vungle/ads/internal/util/w;->a:Z

    new-instance v0, Lcom/vungle/ads/internal/ui/n;

    invoke-direct {v0, p1, p2}, Lcom/vungle/ads/internal/ui/n;-><init>(Landroid/webkit/WebView;Landroid/webkit/WebViewRenderProcess;)V

    const-string p1, "VungleWebClient"

    invoke-static {p1, v0}, Lcom/vungle/ads/internal/util/v;->a(Ljava/lang/String;Lte0;)V

    iget-object p1, p0, Lcom/vungle/ads/internal/ui/o;->a:Lcom/vungle/ads/internal/ui/view/o;

    if-eqz p1, :cond_0

    check-cast p1, Lcom/vungle/ads/internal/presenter/u;

    invoke-virtual {p1}, Lcom/vungle/ads/internal/presenter/u;->g()V

    :cond_0
    return-void
.end method
