.class public final Lcom/vungle/ads/internal/embeddedbrowser/j0;
.super Landroid/webkit/WebViewClient;
.source "SourceFile"


# instance fields
.field public final a:Lcom/vungle/ads/internal/embeddedbrowser/x;

.field public final b:Lcom/vungle/ads/internal/embeddedbrowser/i0;

.field public final c:Lte0;

.field public d:Ljava/lang/Long;

.field public e:Z

.field public f:Ljava/lang/String;

.field public g:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lcom/vungle/ads/internal/embeddedbrowser/x;Lcom/vungle/ads/internal/embeddedbrowser/i0;)V
    .locals 1

    .line 1
    sget-object v0, Lcom/vungle/ads/internal/embeddedbrowser/h0;->a:Lcom/vungle/ads/internal/embeddedbrowser/h0;

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/vungle/ads/internal/embeddedbrowser/j0;-><init>(Lcom/vungle/ads/internal/embeddedbrowser/x;Lcom/vungle/ads/internal/embeddedbrowser/i0;Lte0;)V

    return-void
.end method

.method public constructor <init>(Lcom/vungle/ads/internal/embeddedbrowser/x;Lcom/vungle/ads/internal/embeddedbrowser/i0;Lte0;)V
    .locals 1

    const-string v0, "policy"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "listener"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "clock"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-direct {p0}, Landroid/webkit/WebViewClient;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/vungle/ads/internal/embeddedbrowser/j0;->a:Lcom/vungle/ads/internal/embeddedbrowser/x;

    .line 5
    iput-object p2, p0, Lcom/vungle/ads/internal/embeddedbrowser/j0;->b:Lcom/vungle/ads/internal/embeddedbrowser/i0;

    .line 6
    iput-object p3, p0, Lcom/vungle/ads/internal/embeddedbrowser/j0;->c:Lte0;

    const/4 p1, 0x1

    .line 7
    iput-boolean p1, p0, Lcom/vungle/ads/internal/embeddedbrowser/j0;->e:Z

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/vungle/ads/internal/embeddedbrowser/j0;->c:Lte0;

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Long;

    iput-object v0, p0, Lcom/vungle/ads/internal/embeddedbrowser/j0;->d:Ljava/lang/Long;

    return-void
.end method

.method public final a(Ljava/lang/String;)V
    .locals 1

    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/vungle/ads/internal/embeddedbrowser/j0;->e:Z

    .line 3
    iput-object p1, p0, Lcom/vungle/ads/internal/embeddedbrowser/j0;->f:Ljava/lang/String;

    const/4 p1, 0x0

    .line 4
    iput-object p1, p0, Lcom/vungle/ads/internal/embeddedbrowser/j0;->g:Ljava/lang/String;

    return-void
.end method

.method public final a(Ljava/lang/String;Ljava/lang/String;Lcom/vungle/ads/internal/embeddedbrowser/e;Z)Z
    .locals 3

    .line 5
    iget-object v0, p0, Lcom/vungle/ads/internal/embeddedbrowser/j0;->a:Lcom/vungle/ads/internal/embeddedbrowser/x;

    invoke-static {p1, v0}, Lcom/vungle/ads/internal/embeddedbrowser/u;->a(Ljava/lang/String;Lcom/vungle/ads/internal/embeddedbrowser/x;)Lcom/vungle/ads/internal/embeddedbrowser/s;

    move-result-object v0

    .line 6
    sget-boolean v1, Lcom/vungle/ads/internal/util/w;->a:Z

    const-string v1, "[nav] "

    const-string v2, " decision="

    .line 7
    invoke-static {v1, p2, v2}, LLz;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p2

    .line 8
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " url="

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {p1}, Lcom/vungle/ads/internal/embeddedbrowser/u;->d(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    const-string v1, "EmbeddedBrowser"

    invoke-static {v1, p2}, Lcom/vungle/ads/internal/util/v;->a(Ljava/lang/String;Ljava/lang/String;)I

    .line 9
    instance-of p2, v0, Lcom/vungle/ads/internal/embeddedbrowser/p;

    const/4 v2, 0x1

    if-eqz p2, :cond_0

    if-eqz p3, :cond_2

    iget-object p2, p0, Lcom/vungle/ads/internal/embeddedbrowser/j0;->b:Lcom/vungle/ads/internal/embeddedbrowser/i0;

    check-cast p2, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;

    invoke-virtual {p2, p1, p3}, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->a(Ljava/lang/String;Lcom/vungle/ads/internal/embeddedbrowser/e;)Z

    move-result p1

    if-eqz p1, :cond_2

    goto :goto_0

    .line 10
    :cond_0
    instance-of p2, v0, Lcom/vungle/ads/internal/embeddedbrowser/q;

    if-eqz p2, :cond_3

    .line 11
    iget-object p2, p0, Lcom/vungle/ads/internal/embeddedbrowser/j0;->b:Lcom/vungle/ads/internal/embeddedbrowser/i0;

    check-cast p2, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;

    invoke-virtual {p2}, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->b()Z

    move-result p2

    if-eqz p2, :cond_1

    iget-object p2, p0, Lcom/vungle/ads/internal/embeddedbrowser/j0;->b:Lcom/vungle/ads/internal/embeddedbrowser/i0;

    check-cast p2, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;

    invoke-virtual {p2, p1}, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->c(Ljava/lang/String;)Z

    move-result p1

    return p1

    :cond_1
    if-eqz p3, :cond_2

    .line 12
    iget-object p2, p0, Lcom/vungle/ads/internal/embeddedbrowser/j0;->b:Lcom/vungle/ads/internal/embeddedbrowser/i0;

    check-cast p2, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;

    invoke-virtual {p2, p1, p3}, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->a(Ljava/lang/String;Lcom/vungle/ads/internal/embeddedbrowser/e;)Z

    move-result p1

    if-eqz p1, :cond_2

    :goto_0
    return v2

    :cond_2
    const/4 p1, 0x0

    return p1

    .line 13
    :cond_3
    instance-of p2, v0, Lcom/vungle/ads/internal/embeddedbrowser/r;

    if-eqz p2, :cond_5

    .line 14
    iget-boolean p2, p0, Lcom/vungle/ads/internal/embeddedbrowser/j0;->e:Z

    if-eqz p2, :cond_4

    invoke-static {p1}, Lcom/vungle/ads/internal/embeddedbrowser/f;->a(Ljava/lang/String;)Z

    move-result p2

    if-eqz p2, :cond_4

    .line 15
    iget-object p2, p0, Lcom/vungle/ads/internal/embeddedbrowser/j0;->b:Lcom/vungle/ads/internal/embeddedbrowser/i0;

    check-cast p2, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;

    invoke-virtual {p2, p4, p1}, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->a(ZLjava/lang/String;)Z

    .line 16
    :cond_4
    const-string p1, "non-http(s) navigation cancelled"

    invoke-static {v1, p1}, Lcom/vungle/ads/internal/util/v;->a(Ljava/lang/String;Ljava/lang/String;)I

    return v2

    .line 17
    :cond_5
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1
.end method

.method public final doUpdateVisitedHistory(Landroid/webkit/WebView;Ljava/lang/String;Z)V
    .locals 1

    if-nez p1, :cond_0

    return-void

    :cond_0
    sget-boolean p3, Lcom/vungle/ads/internal/util/w;->a:Z

    const-string p3, "[page] committed "

    invoke-static {p3}, Lcom/iab/omid/library/vungle/internal/l;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p3

    invoke-static {p2}, Lcom/vungle/ads/internal/embeddedbrowser/u;->d(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p3

    const-string v0, "EmbeddedBrowser"

    invoke-static {v0, p3}, Lcom/vungle/ads/internal/util/v;->a(Ljava/lang/String;Ljava/lang/String;)I

    iget-object p3, p0, Lcom/vungle/ads/internal/embeddedbrowser/j0;->b:Lcom/vungle/ads/internal/embeddedbrowser/i0;

    check-cast p3, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;

    invoke-virtual {p3, p2}, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->a(Ljava/lang/String;)V

    iget-object p2, p0, Lcom/vungle/ads/internal/embeddedbrowser/j0;->b:Lcom/vungle/ads/internal/embeddedbrowser/i0;

    invoke-virtual {p1}, Landroid/webkit/WebView;->canGoBack()Z

    move-result p3

    invoke-virtual {p1}, Landroid/webkit/WebView;->canGoForward()Z

    move-result p1

    check-cast p2, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;

    invoke-virtual {p2, p3, p1}, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->a(ZZ)V

    return-void
.end method

.method public onLoadResource(Landroid/webkit/WebView;Ljava/lang/String;)V
    .locals 1
    .param p1, "view"    # Landroid/webkit/WebView;
    .param p2, "url"    # Ljava/lang/String;

    invoke-super {p0, p1, p2}, Landroid/webkit/WebViewClient;->onLoadResource(Landroid/webkit/WebView;Ljava/lang/String;)V

    const-string v0, "com.vungle"

    invoke-static {v0, p1, p2}, Lcom/safedk/android/analytics/brandsafety/creatives/CreativeInfoManager;->onResourceLoaded(Ljava/lang/String;Landroid/webkit/WebView;Ljava/lang/String;)V

    return-void
.end method

.method public final onPageCommitVisible(Landroid/webkit/WebView;Ljava/lang/String;)V
    .locals 1

    sget-boolean p1, Lcom/vungle/ads/internal/util/w;->a:Z

    const-string p1, "[page] visible "

    invoke-static {p1}, Lcom/iab/omid/library/vungle/internal/l;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    invoke-static {p2}, Lcom/vungle/ads/internal/embeddedbrowser/u;->d(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v0, "EmbeddedBrowser"

    invoke-static {v0, p1}, Lcom/vungle/ads/internal/util/v;->a(Ljava/lang/String;Ljava/lang/String;)I

    iget-object p1, p0, Lcom/vungle/ads/internal/embeddedbrowser/j0;->b:Lcom/vungle/ads/internal/embeddedbrowser/i0;

    check-cast p1, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;

    invoke-virtual {p1, p2}, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->a(Ljava/lang/String;)V

    iget-object p1, p0, Lcom/vungle/ads/internal/embeddedbrowser/j0;->b:Lcom/vungle/ads/internal/embeddedbrowser/i0;

    check-cast p1, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;

    iget-boolean p2, p1, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->k:Z

    if-nez p2, :cond_0

    const/4 p2, 0x1

    iput-boolean p2, p1, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->d:Z

    invoke-virtual {p1}, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->c()V

    :cond_0
    return-void
.end method

.method public final onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V
    .locals 1

    sget-boolean p1, Lcom/vungle/ads/internal/util/w;->a:Z

    const-string p1, "[page] finished "

    invoke-static {p1}, Lcom/iab/omid/library/vungle/internal/l;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    invoke-static {p2}, Lcom/vungle/ads/internal/embeddedbrowser/u;->d(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v0, "EmbeddedBrowser"

    invoke-static {v0, p1}, Lcom/vungle/ads/internal/util/v;->a(Ljava/lang/String;Ljava/lang/String;)I

    iget-object p1, p0, Lcom/vungle/ads/internal/embeddedbrowser/j0;->b:Lcom/vungle/ads/internal/embeddedbrowser/i0;

    check-cast p1, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;

    invoke-virtual {p1, p2}, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->b(Ljava/lang/String;)V

    return-void
.end method

.method public final onPageStarted(Landroid/webkit/WebView;Ljava/lang/String;Landroid/graphics/Bitmap;)V
    .locals 5

    const-string v0, "LiftoffMonetize|SafeDK: Execution> Lcom/vungle/ads/internal/embeddedbrowser/j0;->onPageStarted(Landroid/webkit/WebView;Ljava/lang/String;Landroid/graphics/Bitmap;)V"

    invoke-static {v0}, Lcom/safedk/android/utils/Logger;->d(Ljava/lang/String;)I

    const-string v0, "com.vungle"

    const-string v0, "com.vungle"

    invoke-static {v0, p1, p2}, Lcom/safedk/android/analytics/brandsafety/BrandSafetyUtils;->onWebViewPageStarted(Ljava/lang/String;Landroid/webkit/WebView;Ljava/lang/String;)V

    invoke-virtual/range {p0 .. p3}, Lcom/vungle/ads/internal/embeddedbrowser/j0;->safedk_j0_onPageStarted_92125b1739cbb6c1d4556d72b0e98639(Landroid/webkit/WebView;Ljava/lang/String;Landroid/graphics/Bitmap;)V

    return-void
.end method

.method public final onReceivedError(Landroid/webkit/WebView;ILjava/lang/String;Ljava/lang/String;)V
    .locals 5

    const-string v0, "LiftoffMonetize|SafeDK: Execution> Lcom/vungle/ads/internal/embeddedbrowser/j0;->onReceivedError(Landroid/webkit/WebView;ILjava/lang/String;Ljava/lang/String;)V"

    invoke-static {v0}, Lcom/safedk/android/utils/Logger;->d(Ljava/lang/String;)I

    const-string v0, "com.vungle"

    const-string v0, "com.vungle"

    invoke-static {v0, p1, p2, p3, p4}, Lcom/safedk/android/analytics/brandsafety/BrandSafetyUtils;->onWebViewReceivedError(Ljava/lang/String;Landroid/webkit/WebView;ILjava/lang/String;Ljava/lang/String;)V

    invoke-virtual/range {p0 .. p4}, Lcom/vungle/ads/internal/embeddedbrowser/j0;->safedk_j0_onReceivedError_47997cd10cc0842db5330baf096a4e3a(Landroid/webkit/WebView;ILjava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public final onReceivedError(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;Landroid/webkit/WebResourceError;)V
    .locals 5

    const-string v0, "LiftoffMonetize|SafeDK: Execution> Lcom/vungle/ads/internal/embeddedbrowser/j0;->onReceivedError(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;Landroid/webkit/WebResourceError;)V"

    invoke-static {v0}, Lcom/safedk/android/utils/Logger;->d(Ljava/lang/String;)I

    const-string v0, "com.vungle"

    const-string v0, "com.vungle"

    invoke-static {v0, p1, p2, p3}, Lcom/safedk/android/analytics/brandsafety/BrandSafetyUtils;->onWebViewReceivedError(Ljava/lang/String;Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;Landroid/webkit/WebResourceError;)V

    invoke-virtual/range {p0 .. p3}, Lcom/vungle/ads/internal/embeddedbrowser/j0;->safedk_j0_onReceivedError_9811ca1c274363644fb389af8ab3d6bb(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;Landroid/webkit/WebResourceError;)V

    return-void
.end method

.method public final onReceivedSslError(Landroid/webkit/WebView;Landroid/webkit/SslErrorHandler;Landroid/net/http/SslError;)V
    .locals 0

    if-eqz p2, :cond_0

    invoke-virtual {p2}, Landroid/webkit/SslErrorHandler;->cancel()V

    :cond_0
    if-eqz p3, :cond_1

    invoke-virtual {p3}, Landroid/net/http/SslError;->getUrl()Ljava/lang/String;

    move-result-object p1

    goto :goto_0

    :cond_1
    const/4 p1, 0x0

    :goto_0
    if-nez p1, :cond_2

    goto :goto_1

    :cond_2
    iget-object p2, p0, Lcom/vungle/ads/internal/embeddedbrowser/j0;->f:Ljava/lang/String;

    invoke-virtual {p1, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_3

    :goto_1
    return-void

    :cond_3
    sget-boolean p2, Lcom/vungle/ads/internal/util/w;->a:Z

    const-string p2, "[page] main-frame ssl error primary="

    invoke-static {p2}, Lcom/iab/omid/library/vungle/internal/l;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p2

    invoke-virtual {p3}, Landroid/net/http/SslError;->getPrimaryError()I

    move-result p3

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p3, " url="

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {p1}, Lcom/vungle/ads/internal/embeddedbrowser/u;->d(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p3

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    const-string p3, "EmbeddedBrowser"

    invoke-static {p3, p2}, Lcom/vungle/ads/internal/util/v;->a(Ljava/lang/String;Ljava/lang/String;)I

    iput-object p1, p0, Lcom/vungle/ads/internal/embeddedbrowser/j0;->g:Ljava/lang/String;

    iget-object p2, p0, Lcom/vungle/ads/internal/embeddedbrowser/j0;->b:Lcom/vungle/ads/internal/embeddedbrowser/i0;

    const/16 p3, -0xb

    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p3

    check-cast p2, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;

    invoke-virtual {p2, p1, p3}, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->a(Ljava/lang/String;Ljava/lang/Integer;)V

    return-void
.end method

.method public final onRenderProcessGone(Landroid/webkit/WebView;Landroid/webkit/RenderProcessGoneDetail;)Z
    .locals 5

    sget-boolean p1, Lcom/vungle/ads/internal/util/w;->a:Z

    const-string p1, "EmbeddedBrowser"

    const-string p2, "render process gone"

    invoke-static {p1, p2}, Lcom/vungle/ads/internal/util/v;->c(Ljava/lang/String;Ljava/lang/String;)V

    iget-object p1, p0, Lcom/vungle/ads/internal/embeddedbrowser/j0;->b:Lcom/vungle/ads/internal/embeddedbrowser/i0;

    check-cast p1, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;

    iget-object p2, p1, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->a:Lcom/vungle/ads/internal/embeddedbrowser/i;

    const/4 v0, 0x1

    if-eqz p2, :cond_0

    sget-object v1, Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;->EMBEDDED_BROWSER_NAVIGATION_FAILED:Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;

    iget-object v2, p2, Lcom/vungle/ads/internal/embeddedbrowser/i;->d:Lcom/vungle/ads/internal/embeddedbrowser/f0;

    iget-object p2, p2, Lcom/vungle/ads/internal/embeddedbrowser/i;->c:Lcom/vungle/ads/internal/util/u;

    const-string v3, "reason=render_process_gone;first_page="

    invoke-static {v3}, Lcom/iab/omid/library/vungle/internal/l;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    iget-boolean v4, p1, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->q:Z

    xor-int/2addr v4, v0

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v1, v2, p2, v3}, Lcom/vungle/ads/internal/embeddedbrowser/g0;->a(Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;Lcom/vungle/ads/internal/embeddedbrowser/f0;Lcom/vungle/ads/internal/util/u;Ljava/lang/String;)V

    :cond_0
    const-string p2, "render_process_gone"

    iput-object p2, p1, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->s:Ljava/lang/String;

    invoke-virtual {p1}, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->finish()V

    return v0
.end method

.method public safedk_j0_onPageStarted_92125b1739cbb6c1d4556d72b0e98639(Landroid/webkit/WebView;Ljava/lang/String;Landroid/graphics/Bitmap;)V
    .locals 0
    .param p1, "p0"    # Landroid/webkit/WebView;
    .param p2, "p1"    # Ljava/lang/String;
    .param p3, "p2"    # Landroid/graphics/Bitmap;

    sget-boolean p1, Lcom/vungle/ads/internal/util/w;->a:Z

    const-string p1, "[page] started "

    invoke-static {p1}, Lcom/iab/omid/library/vungle/internal/l;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    invoke-static {p2}, Lcom/vungle/ads/internal/embeddedbrowser/u;->d(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string p2, "EmbeddedBrowser"

    invoke-static {p2, p1}, Lcom/vungle/ads/internal/util/v;->a(Ljava/lang/String;Ljava/lang/String;)I

    iget-object p1, p0, Lcom/vungle/ads/internal/embeddedbrowser/j0;->b:Lcom/vungle/ads/internal/embeddedbrowser/i0;

    check-cast p1, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;

    const/4 p2, 0x0

    iput-boolean p2, p1, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->k:Z

    return-void
.end method

.method public safedk_j0_onReceivedError_47997cd10cc0842db5330baf096a4e3a(Landroid/webkit/WebView;ILjava/lang/String;Ljava/lang/String;)V
    .locals 0
    .param p1, "p0"    # Landroid/webkit/WebView;
    .param p2, "p1"    # I
    .param p3, "p2"    # Ljava/lang/String;
    .param p4, "p3"    # Ljava/lang/String;

    .line 1
    return-void
.end method

.method public safedk_j0_onReceivedError_9811ca1c274363644fb389af8ab3d6bb(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;Landroid/webkit/WebResourceError;)V
    .locals 3
    .param p1, "p0"    # Landroid/webkit/WebView;
    .param p2, "p1"    # Landroid/webkit/WebResourceRequest;
    .param p3, "p2"    # Landroid/webkit/WebResourceError;

    if-eqz p2, :cond_4

    .line 2
    invoke-interface {p2}, Landroid/webkit/WebResourceRequest;->isForMainFrame()Z

    move-result p1

    const/4 v0, 0x1

    if-ne p1, v0, :cond_4

    .line 3
    invoke-interface {p2}, Landroid/webkit/WebResourceRequest;->getUrl()Landroid/net/Uri;

    move-result-object p1

    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object p1

    iget-object v0, p0, Lcom/vungle/ads/internal/embeddedbrowser/j0;->g:Ljava/lang/String;

    invoke-static {p1, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    return-void

    .line 4
    :cond_0
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const/4 v0, 0x0

    if-eqz p3, :cond_1

    invoke-virtual {p3}, Landroid/webkit/WebResourceError;->getErrorCode()I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    goto :goto_0

    :cond_1
    move-object v1, v0

    :goto_0
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ": "

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    if-eqz p3, :cond_2

    invoke-virtual {p3}, Landroid/webkit/WebResourceError;->getDescription()Ljava/lang/CharSequence;

    move-result-object v1

    goto :goto_1

    :cond_2
    move-object v1, v0

    :goto_1
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    .line 5
    sget-boolean v1, Lcom/vungle/ads/internal/util/w;->a:Z

    const-string v1, "[page] main-frame error "

    const-string v2, " url="

    .line 6
    invoke-static {v1, p1, v2}, LLz;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    .line 7
    invoke-interface {p2}, Landroid/webkit/WebResourceRequest;->getUrl()Landroid/net/Uri;

    move-result-object v1

    invoke-virtual {v1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lcom/vungle/ads/internal/embeddedbrowser/u;->d(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v1, "EmbeddedBrowser"

    invoke-static {v1, p1}, Lcom/vungle/ads/internal/util/v;->a(Ljava/lang/String;Ljava/lang/String;)I

    if-eqz p3, :cond_3

    .line 8
    invoke-virtual {p3}, Landroid/webkit/WebResourceError;->getErrorCode()I

    move-result p1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    .line 9
    :cond_3
    iget-object p1, p0, Lcom/vungle/ads/internal/embeddedbrowser/j0;->b:Lcom/vungle/ads/internal/embeddedbrowser/i0;

    invoke-interface {p2}, Landroid/webkit/WebResourceRequest;->getUrl()Landroid/net/Uri;

    move-result-object p2

    invoke-virtual {p2}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object p2

    check-cast p1, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;

    invoke-virtual {p1, p2, v0}, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->a(Ljava/lang/String;Ljava/lang/Integer;)V

    :cond_4
    return-void
.end method

.method public safedk_j0_shouldOverrideUrlLoading_3b19226d01488eb1ff38d9d40c7681c5(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Z
    .locals 9
    .param p1, "p0"    # Landroid/webkit/WebView;
    .param p2, "p1"    # Landroid/webkit/WebResourceRequest;

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "request"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-interface {p2}, Landroid/webkit/WebResourceRequest;->getUrl()Landroid/net/Uri;

    move-result-object p1

    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v0, "request.url.toString()"

    invoke-static {p1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-interface {p2}, Landroid/webkit/WebResourceRequest;->isForMainFrame()Z

    move-result v0

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-nez v0, :cond_2

    .line 3
    iget-boolean v0, p0, Lcom/vungle/ads/internal/embeddedbrowser/j0;->e:Z

    const-string v3, "EmbeddedBrowser"

    if-eqz v0, :cond_0

    invoke-static {p1}, Lcom/vungle/ads/internal/embeddedbrowser/f;->a(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 4
    iget-object v0, p0, Lcom/vungle/ads/internal/embeddedbrowser/j0;->b:Lcom/vungle/ads/internal/embeddedbrowser/i0;

    invoke-interface {p2}, Landroid/webkit/WebResourceRequest;->hasGesture()Z

    move-result v4

    check-cast v0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;

    invoke-virtual {v0, v4, p1}, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->a(ZLjava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 5
    sget-boolean p1, Lcom/vungle/ads/internal/util/w;->a:Z

    const-string p1, "[nav] SUBFRAME custom scheme opened the advertiser app"

    invoke-static {v3, p1}, Lcom/vungle/ads/internal/util/v;->a(Ljava/lang/String;Ljava/lang/String;)I

    return v2

    .line 6
    :cond_0
    invoke-static {p1}, Lcom/vungle/ads/internal/embeddedbrowser/f;->a(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_1

    const-string v0, "custom scheme not opened"

    goto :goto_0

    :cond_1
    const-string v0, "loaded in the frame"

    .line 7
    :goto_0
    sget-boolean v2, Lcom/vungle/ads/internal/util/w;->a:Z

    const-string v2, "[nav] SUBFRAME "

    const-string v4, " gesture="

    .line 8
    invoke-static {v2, v0, v4}, LLz;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    .line 9
    invoke-interface {p2}, Landroid/webkit/WebResourceRequest;->hasGesture()Z

    move-result p2

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string p2, " url="

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {p1}, Lcom/vungle/ads/internal/embeddedbrowser/u;->d(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v3, p1}, Lcom/vungle/ads/internal/util/v;->a(Ljava/lang/String;Ljava/lang/String;)I

    return v1

    .line 10
    :cond_2
    invoke-interface {p2}, Landroid/webkit/WebResourceRequest;->isRedirect()Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    .line 11
    sget-object v3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v0, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    const/4 v4, 0x0

    if-eqz v3, :cond_4

    sget-object v3, Lcom/vungle/ads/internal/embeddedbrowser/e;->c:Lcom/vungle/ads/internal/embeddedbrowser/e;

    iget-boolean v5, p0, Lcom/vungle/ads/internal/embeddedbrowser/j0;->e:Z

    if-eqz v5, :cond_3

    goto :goto_2

    :cond_3
    :goto_1
    move-object v3, v4

    goto :goto_2

    .line 12
    :cond_4
    invoke-interface {p2}, Landroid/webkit/WebResourceRequest;->hasGesture()Z

    move-result v3

    .line 13
    iget-object v5, p0, Lcom/vungle/ads/internal/embeddedbrowser/j0;->d:Ljava/lang/Long;

    if-eqz v5, :cond_5

    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    move-result-wide v5

    if-eqz v3, :cond_5

    .line 14
    iget-object v3, p0, Lcom/vungle/ads/internal/embeddedbrowser/j0;->c:Lte0;

    invoke-interface {v3}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->longValue()J

    move-result-wide v7

    sub-long/2addr v7, v5

    const-wide/16 v5, 0x3e8

    cmp-long v3, v7, v5

    if-gtz v3, :cond_5

    .line 15
    sget-object v3, Lcom/vungle/ads/internal/embeddedbrowser/e;->d:Lcom/vungle/ads/internal/embeddedbrowser/e;

    iput-boolean v2, p0, Lcom/vungle/ads/internal/embeddedbrowser/j0;->e:Z

    goto :goto_2

    .line 16
    :cond_5
    iput-boolean v1, p0, Lcom/vungle/ads/internal/embeddedbrowser/j0;->e:Z

    goto :goto_1

    .line 17
    :goto_2
    const-string v5, "mainFrame gesture="

    invoke-static {v5}, Lcom/iab/omid/library/vungle/internal/l;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    .line 18
    invoke-interface {p2}, Landroid/webkit/WebResourceRequest;->hasGesture()Z

    move-result v6

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v6, " redirect="

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, " app_check="

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    if-eqz v3, :cond_6

    move v1, v2

    :cond_6
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 19
    invoke-interface {p2}, Landroid/webkit/WebResourceRequest;->hasGesture()Z

    move-result p2

    .line 20
    invoke-virtual {p0, p1, v0, v3, p2}, Lcom/vungle/ads/internal/embeddedbrowser/j0;->a(Ljava/lang/String;Ljava/lang/String;Lcom/vungle/ads/internal/embeddedbrowser/e;Z)Z

    move-result p2

    if-nez p2, :cond_7

    .line 21
    iput-object p1, p0, Lcom/vungle/ads/internal/embeddedbrowser/j0;->f:Ljava/lang/String;

    .line 22
    iput-object v4, p0, Lcom/vungle/ads/internal/embeddedbrowser/j0;->g:Ljava/lang/String;

    :cond_7
    return p2
.end method

.method public safedk_j0_shouldOverrideUrlLoading_750041e41c60896b6831f55d42488cc9(Landroid/webkit/WebView;Ljava/lang/String;)Z
    .locals 2
    .param p1, "p0"    # Landroid/webkit/WebView;
    .param p2, "p1"    # Ljava/lang/String;

    const/4 p1, 0x0

    if-nez p2, :cond_0

    return p1

    .line 27
    :cond_0
    const-string v0, "legacy"

    const/4 v1, 0x0

    invoke-virtual {p0, p2, v0, v1, p1}, Lcom/vungle/ads/internal/embeddedbrowser/j0;->a(Ljava/lang/String;Ljava/lang/String;Lcom/vungle/ads/internal/embeddedbrowser/e;Z)Z

    move-result p1

    return p1
.end method

.method public shouldInterceptRequest(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Landroid/webkit/WebResourceResponse;
    .locals 2
    .param p1, "view"    # Landroid/webkit/WebView;
    .param p2, "webResourceRequest"    # Landroid/webkit/WebResourceRequest;

    invoke-super {p0, p1, p2}, Landroid/webkit/WebViewClient;->shouldInterceptRequest(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Landroid/webkit/WebResourceResponse;

    move-result-object v1

    const-string v0, "com.vungle"

    invoke-static {v0, p1, p2, v1}, Lcom/safedk/android/analytics/brandsafety/creatives/CreativeInfoManager;->onWebViewResponseWithHeaders(Ljava/lang/String;Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;Landroid/webkit/WebResourceResponse;)Landroid/webkit/WebResourceResponse;

    move-result-object v1

    return-object v1
.end method

.method public final shouldOverrideUrlLoading(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Z
    .locals 5

    const-string v0, "LiftoffMonetize|SafeDK: Execution> Lcom/vungle/ads/internal/embeddedbrowser/j0;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Z"

    invoke-static {v0}, Lcom/safedk/android/utils/Logger;->d(Ljava/lang/String;)I

    const-string v0, "com.vungle"

    invoke-virtual/range {p0 .. p2}, Lcom/vungle/ads/internal/embeddedbrowser/j0;->safedk_j0_shouldOverrideUrlLoading_3b19226d01488eb1ff38d9d40c7681c5(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Z

    move-result v2

    const-string v0, "com.vungle"

    invoke-static {v0, p1, p2, v2}, Lcom/safedk/android/analytics/brandsafety/BrandSafetyUtils;->onShouldOverrideUrlLoading(Ljava/lang/String;Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;Z)V

    return v2
.end method

.method public final shouldOverrideUrlLoading(Landroid/webkit/WebView;Ljava/lang/String;)Z
    .locals 5

    const-string v0, "LiftoffMonetize|SafeDK: Execution> Lcom/vungle/ads/internal/embeddedbrowser/j0;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Ljava/lang/String;)Z"

    invoke-static {v0}, Lcom/safedk/android/utils/Logger;->d(Ljava/lang/String;)I

    const-string v0, "com.vungle"

    invoke-virtual/range {p0 .. p2}, Lcom/vungle/ads/internal/embeddedbrowser/j0;->safedk_j0_shouldOverrideUrlLoading_750041e41c60896b6831f55d42488cc9(Landroid/webkit/WebView;Ljava/lang/String;)Z

    move-result v2

    const-string v0, "com.vungle"

    invoke-static {v0, p1, p2, v2}, Lcom/safedk/android/analytics/brandsafety/BrandSafetyUtils;->onShouldOverrideUrlLoading(Ljava/lang/String;Landroid/webkit/WebView;Ljava/lang/String;Z)V

    return v2
.end method
