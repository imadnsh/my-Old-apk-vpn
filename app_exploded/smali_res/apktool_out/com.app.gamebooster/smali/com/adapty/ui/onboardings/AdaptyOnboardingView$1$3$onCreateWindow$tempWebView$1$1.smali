.class public final Lcom/adapty/ui/onboardings/AdaptyOnboardingView$1$3$onCreateWindow$tempWebView$1$1;
.super Landroid/webkit/WebViewClient;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/onboardings/AdaptyOnboardingView$1$3;->onCreateWindow(Landroid/webkit/WebView;ZZLandroid/os/Message;)Z
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016\u00a8\u0006\u0008"
    }
    d2 = {
        "com/adapty/ui/onboardings/AdaptyOnboardingView$1$3$onCreateWindow$tempWebView$1$1",
        "Landroid/webkit/WebViewClient;",
        "shouldOverrideUrlLoading",
        "",
        "view",
        "Landroid/webkit/WebView;",
        "request",
        "Landroid/webkit/WebResourceRequest;",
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
.field final synthetic $isUserGesture:Z

.field final synthetic $mainWebView:Landroid/webkit/WebView;

.field final synthetic this$0:Lcom/adapty/ui/onboardings/AdaptyOnboardingView$1$3;


# direct methods
.method public constructor <init>(ZLcom/adapty/ui/onboardings/AdaptyOnboardingView$1$3;Landroid/webkit/WebView;)V
    .locals 0

    iput-boolean p1, p0, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$1$3$onCreateWindow$tempWebView$1$1;->$isUserGesture:Z

    iput-object p2, p0, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$1$3$onCreateWindow$tempWebView$1$1;->this$0:Lcom/adapty/ui/onboardings/AdaptyOnboardingView$1$3;

    iput-object p3, p0, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$1$3$onCreateWindow$tempWebView$1$1;->$mainWebView:Landroid/webkit/WebView;

    invoke-direct {p0}, Landroid/webkit/WebViewClient;-><init>()V

    return-void
.end method


# virtual methods
.method public shouldOverrideUrlLoading(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Z
    .locals 2

    if-eqz p2, :cond_0

    invoke-interface {p2}, Landroid/webkit/WebResourceRequest;->getUrl()Landroid/net/Uri;

    move-result-object p2

    if-eqz p2, :cond_0

    invoke-virtual {p2}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object p2

    goto :goto_0

    :cond_0
    const/4 p2, 0x0

    :goto_0
    if-eqz p2, :cond_2

    iget-boolean v0, p0, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$1$3$onCreateWindow$tempWebView$1$1;->$isUserGesture:Z

    if-eqz v0, :cond_1

    const-string v0, "://"

    const/4 v1, 0x0

    invoke-static {p2, v0, v1}, Lx12;->y0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$1$3$onCreateWindow$tempWebView$1$1;->this$0:Lcom/adapty/ui/onboardings/AdaptyOnboardingView$1$3;

    invoke-static {v0, p2}, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$1$3;->access$openExternalUrl(Lcom/adapty/ui/onboardings/AdaptyOnboardingView$1$3;Ljava/lang/String;)V

    goto :goto_1

    :cond_1
    iget-object v0, p0, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$1$3$onCreateWindow$tempWebView$1$1;->$mainWebView:Landroid/webkit/WebView;

    if-eqz v0, :cond_2

    invoke-virtual {v0, p2}, Landroid/webkit/WebView;->loadUrl(Ljava/lang/String;)V

    :cond_2
    :goto_1
    if-eqz p1, :cond_3

    invoke-virtual {p1}, Landroid/webkit/WebView;->destroy()V

    :cond_3
    const/4 p1, 0x1

    return p1
.end method
