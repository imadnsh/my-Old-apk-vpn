.class public final Lcom/adapty/ui/onboardings/AdaptyOnboardingView$1$3;
.super Landroid/webkit/WebChromeClient;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/onboardings/AdaptyOnboardingView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J3\u0010\u000e\u001a\u00020\t2\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0008\u0010\r\u001a\u0004\u0018\u00010\u000cH\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\u000f\u00a8\u0006\u0010"
    }
    d2 = {
        "com/adapty/ui/onboardings/AdaptyOnboardingView$1$3",
        "Landroid/webkit/WebChromeClient;",
        "",
        "url",
        "LTi2;",
        "openExternalUrl",
        "(Ljava/lang/String;)V",
        "Landroid/webkit/WebView;",
        "view",
        "",
        "isDialog",
        "isUserGesture",
        "Landroid/os/Message;",
        "resultMsg",
        "onCreateWindow",
        "(Landroid/webkit/WebView;ZZLandroid/os/Message;)Z",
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
.field final synthetic $context:Landroid/content/Context;

.field final synthetic this$0:Lcom/adapty/ui/onboardings/AdaptyOnboardingView;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/adapty/ui/onboardings/AdaptyOnboardingView;)V
    .locals 0

    iput-object p1, p0, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$1$3;->$context:Landroid/content/Context;

    iput-object p2, p0, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$1$3;->this$0:Lcom/adapty/ui/onboardings/AdaptyOnboardingView;

    invoke-direct {p0}, Landroid/webkit/WebChromeClient;-><init>()V

    return-void
.end method

.method public static final synthetic access$openExternalUrl(Lcom/adapty/ui/onboardings/AdaptyOnboardingView$1$3;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0, p1}, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$1$3;->openExternalUrl(Ljava/lang/String;)V

    return-void
.end method

.method private final openExternalUrl(Ljava/lang/String;)V
    .locals 3

    :try_start_0
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    invoke-static {v0}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v0

    :goto_0
    instance-of v1, v0, LiI1;

    if-eqz v1, :cond_0

    const/4 v0, 0x0

    :cond_0
    check-cast v0, Landroid/net/Uri;

    if-nez v0, :cond_1

    sget-object v0, Lcom/adapty/utils/AdaptyLogLevel;->WARN:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance v1, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$1$3$openExternalUrl$uri$2$1;

    invoke-direct {v1, p1}, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$1$3$openExternalUrl$uri$2$1;-><init>(Ljava/lang/String;)V

    invoke-static {v0, v1}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    return-void

    :cond_1
    iget-object p1, p0, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$1$3;->this$0:Lcom/adapty/ui/onboardings/AdaptyOnboardingView;

    iget-object v1, p0, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$1$3;->$context:Landroid/content/Context;

    new-instance v2, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$1$3$openExternalUrl$$inlined$withViewModel$1;

    invoke-direct {v2, p1, p1, v1, v0}, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$1$3$openExternalUrl$$inlined$withViewModel$1;-><init>(Lcom/adapty/ui/onboardings/AdaptyOnboardingView;Lcom/adapty/ui/onboardings/AdaptyOnboardingView;Landroid/content/Context;Landroid/net/Uri;)V

    invoke-static {p1, v2}, Lcom/adapty/ui/onboardings/AdaptyOnboardingView;->access$runOnceWhenAttached(Lcom/adapty/ui/onboardings/AdaptyOnboardingView;Lte0;)V

    return-void
.end method


# virtual methods
.method public onCreateWindow(Landroid/webkit/WebView;ZZLandroid/os/Message;)Z
    .locals 3

    const/4 p2, 0x0

    const/4 v0, 0x0

    if-eqz p3, :cond_2

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Landroid/webkit/WebView;->getHitTestResult()Landroid/webkit/WebView$HitTestResult;

    move-result-object v1

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Landroid/webkit/WebView$HitTestResult;->getExtra()Ljava/lang/String;

    move-result-object v1

    goto :goto_0

    :cond_0
    move-object v1, v0

    :goto_0
    if-eqz v1, :cond_2

    const-string p3, "://"

    invoke-static {v1, p3, p2}, Lx12;->y0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result p3

    if-eqz p3, :cond_1

    invoke-direct {p0, v1}, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$1$3;->openExternalUrl(Ljava/lang/String;)V

    return p2

    :cond_1
    invoke-virtual {p1, v1}, Landroid/webkit/WebView;->loadUrl(Ljava/lang/String;)V

    return p2

    :cond_2
    if-eqz p4, :cond_3

    iget-object v1, p4, Landroid/os/Message;->obj:Ljava/lang/Object;

    goto :goto_1

    :cond_3
    move-object v1, v0

    :goto_1
    instance-of v2, v1, Landroid/webkit/WebView$WebViewTransport;

    if-eqz v2, :cond_4

    move-object v0, v1

    check-cast v0, Landroid/webkit/WebView$WebViewTransport;

    :cond_4
    if-nez v0, :cond_5

    return p2

    :cond_5
    new-instance p2, Landroid/webkit/WebView;

    iget-object v1, p0, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$1$3;->$context:Landroid/content/Context;

    invoke-direct {p2, v1}, Landroid/webkit/WebView;-><init>(Landroid/content/Context;)V

    new-instance v1, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$1$3$onCreateWindow$tempWebView$1$1;

    invoke-direct {v1, p3, p0, p1}, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$1$3$onCreateWindow$tempWebView$1$1;-><init>(ZLcom/adapty/ui/onboardings/AdaptyOnboardingView$1$3;Landroid/webkit/WebView;)V

    invoke-virtual {p2, v1}, Landroid/webkit/WebView;->setWebViewClient(Landroid/webkit/WebViewClient;)V

    invoke-virtual {v0, p2}, Landroid/webkit/WebView$WebViewTransport;->setWebView(Landroid/webkit/WebView;)V

    invoke-virtual {p4}, Landroid/os/Message;->sendToTarget()V

    const/4 p1, 0x1

    return p1
.end method
