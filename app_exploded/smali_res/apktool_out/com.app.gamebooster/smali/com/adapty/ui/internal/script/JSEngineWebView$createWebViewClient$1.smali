.class public final Lcom/adapty/ui/internal/script/JSEngineWebView$createWebViewClient$1;
.super Landroid/webkit/WebViewClient;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/script/JSEngineWebView;->createWebViewClient()Lcom/adapty/ui/internal/script/JSEngineWebView$createWebViewClient$1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u001f\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\r\u00a8\u0006\u000e"
    }
    d2 = {
        "com/adapty/ui/internal/script/JSEngineWebView$createWebViewClient$1",
        "Landroid/webkit/WebViewClient;",
        "Landroid/webkit/WebView;",
        "view",
        "",
        "url",
        "LTi2;",
        "onPageFinished",
        "(Landroid/webkit/WebView;Ljava/lang/String;)V",
        "Landroid/webkit/RenderProcessGoneDetail;",
        "detail",
        "",
        "onRenderProcessGone",
        "(Landroid/webkit/WebView;Landroid/webkit/RenderProcessGoneDetail;)Z",
        "adapty-ui_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic this$0:Lcom/adapty/ui/internal/script/JSEngineWebView;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/script/JSEngineWebView;)V
    .locals 0

    iput-object p1, p0, Lcom/adapty/ui/internal/script/JSEngineWebView$createWebViewClient$1;->this$0:Lcom/adapty/ui/internal/script/JSEngineWebView;

    invoke-direct {p0}, Landroid/webkit/WebViewClient;-><init>()V

    return-void
.end method


# virtual methods
.method public onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V
    .locals 0

    iget-object p1, p0, Lcom/adapty/ui/internal/script/JSEngineWebView$createWebViewClient$1;->this$0:Lcom/adapty/ui/internal/script/JSEngineWebView;

    invoke-static {p1}, Lcom/adapty/ui/internal/script/JSEngineWebView;->access$getPageLoaded$p(Lcom/adapty/ui/internal/script/JSEngineWebView;)LPA;

    move-result-object p1

    sget-object p2, LTi2;->a:LTi2;

    check-cast p1, LQA;

    invoke-virtual {p1, p2}, LnB0;->T(Ljava/lang/Object;)Z

    return-void
.end method

.method public onRenderProcessGone(Landroid/webkit/WebView;Landroid/webkit/RenderProcessGoneDetail;)Z
    .locals 2

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "detail"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p2}, Landroid/webkit/RenderProcessGoneDetail;->didCrash()Z

    move-result p2

    sget-object v0, Lcom/adapty/utils/AdaptyLogLevel;->WARN:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance v1, Lcom/adapty/ui/internal/script/JSEngineWebView$createWebViewClient$1$onRenderProcessGone$1;

    invoke-direct {v1, p2}, Lcom/adapty/ui/internal/script/JSEngineWebView$createWebViewClient$1$onRenderProcessGone$1;-><init>(Z)V

    invoke-static {v0, v1}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    iget-object p2, p0, Lcom/adapty/ui/internal/script/JSEngineWebView$createWebViewClient$1;->this$0:Lcom/adapty/ui/internal/script/JSEngineWebView;

    invoke-static {p2}, Lcom/adapty/ui/internal/script/JSEngineWebView;->access$getWebView$p(Lcom/adapty/ui/internal/script/JSEngineWebView;)Landroid/webkit/WebView;

    move-result-object p2

    if-ne p1, p2, :cond_0

    iget-object p2, p0, Lcom/adapty/ui/internal/script/JSEngineWebView$createWebViewClient$1;->this$0:Lcom/adapty/ui/internal/script/JSEngineWebView;

    const/4 v0, 0x0

    invoke-static {p2, v0}, Lcom/adapty/ui/internal/script/JSEngineWebView;->access$setWebView$p(Lcom/adapty/ui/internal/script/JSEngineWebView;Landroid/webkit/WebView;)V

    invoke-virtual {p1}, Landroid/webkit/WebView;->destroy()V

    iget-object p1, p0, Lcom/adapty/ui/internal/script/JSEngineWebView$createWebViewClient$1;->this$0:Lcom/adapty/ui/internal/script/JSEngineWebView;

    invoke-static {p1}, Lcom/adapty/ui/internal/script/JSEngineWebView;->access$getBgScope$p(Lcom/adapty/ui/internal/script/JSEngineWebView;)LSG;

    move-result-object p1

    new-instance p2, Lcom/adapty/ui/internal/script/JSEngineWebView$createWebViewClient$1$onRenderProcessGone$2;

    iget-object v1, p0, Lcom/adapty/ui/internal/script/JSEngineWebView$createWebViewClient$1;->this$0:Lcom/adapty/ui/internal/script/JSEngineWebView;

    invoke-direct {p2, v1, v0}, Lcom/adapty/ui/internal/script/JSEngineWebView$createWebViewClient$1$onRenderProcessGone$2;-><init>(Lcom/adapty/ui/internal/script/JSEngineWebView;LyF;)V

    const/4 v1, 0x3

    invoke-static {p1, v0, v0, p2, v1}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    :cond_0
    const/4 p1, 0x1

    return p1
.end method
