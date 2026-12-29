.class public final Lcom/adapty/ui/onboardings/AdaptyOnboardingView;
.super Landroid/widget/FrameLayout;
.source "SourceFile"


# annotations
.annotation build Landroid/annotation/SuppressLint;
    value = {
        "SetJavaScriptEnabled"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\n\u0008\u0007\u0018\u00002\u00020\u0001B\'\u0008\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J%\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u0012\u001a\u00020\u0011\u00a2\u0006\u0004\u0008\u000f\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0011\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u000e\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000eH\u0014\u00a2\u0006\u0004\u0008\u0018\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0003\u001a\u00020\u0002H\u0002\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002\u00a2\u0006\u0004\u0008\u001f\u0010 J\u000f\u0010!\u001a\u00020\u000eH\u0002\u00a2\u0006\u0004\u0008!\u0010\u0017J\u0017\u0010$\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020\"H\u0002\u00a2\u0006\u0004\u0008$\u0010%J\u0017\u0010\'\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020&H\u0002\u00a2\u0006\u0004\u0008\'\u0010(J\u000f\u0010)\u001a\u00020\u000eH\u0002\u00a2\u0006\u0004\u0008)\u0010\u0017J#\u0010-\u001a\u00020\u000e*\u00020*2\u0006\u0010,\u001a\u00020+2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002\u00a2\u0006\u0004\u0008-\u0010.J\u000f\u0010/\u001a\u00020\u000eH\u0002\u00a2\u0006\u0004\u0008/\u0010\u0017J&\u00103\u001a\u00020\u000e2\u0014\u0008\u0004\u00102\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\u000e00H\u0082\u0008\u00a2\u0006\u0004\u00083\u00104J\u001d\u00106\u001a\u00020\u000e2\u000c\u0010#\u001a\u0008\u0012\u0004\u0012\u00020\u000e05H\u0002\u00a2\u0006\u0004\u00086\u00107J\u000f\u00108\u001a\u00020\u000eH\u0002\u00a2\u0006\u0004\u00088\u0010\u0017R\u0014\u00109\u001a\u00020*8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00089\u0010:R\u0014\u0010<\u001a\u00020;8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008<\u0010=R\u0018\u0010\r\u001a\u0004\u0018\u00010\u000c8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\r\u0010>R\u0014\u0010@\u001a\u00020?8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008@\u0010AR \u0010C\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u000e050B8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008C\u0010DR\u001b\u0010J\u001a\u00020E8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008F\u0010G\u001a\u0004\u0008H\u0010IR\u001d\u0010N\u001a\u0004\u0018\u0001018BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008K\u0010G\u001a\u0004\u0008L\u0010M\u00a8\u0006O"
    }
    d2 = {
        "Lcom/adapty/ui/onboardings/AdaptyOnboardingView;",
        "Landroid/widget/FrameLayout;",
        "Landroid/content/Context;",
        "context",
        "Landroid/util/AttributeSet;",
        "attrs",
        "",
        "defStyleAttr",
        "<init>",
        "(Landroid/content/Context;Landroid/util/AttributeSet;I)V",
        "Lcom/adapty/ui/onboardings/AdaptyOnboardingConfiguration;",
        "viewConfig",
        "Lcom/adapty/ui/onboardings/listeners/AdaptyOnboardingEventListener;",
        "delegate",
        "LTi2;",
        "show",
        "(Lcom/adapty/ui/onboardings/AdaptyOnboardingConfiguration;Lcom/adapty/ui/onboardings/listeners/AdaptyOnboardingEventListener;)V",
        "",
        "safeAreaPaddings",
        "(Lcom/adapty/ui/onboardings/AdaptyOnboardingConfiguration;Lcom/adapty/ui/onboardings/listeners/AdaptyOnboardingEventListener;Z)V",
        "canGoBack",
        "()Z",
        "goBack",
        "()V",
        "onDetachedFromWindow",
        "Lcom/adapty/ui/onboardings/PlaceholderView$Default;",
        "createDefaultPlaceholderView",
        "(Landroid/content/Context;)Lcom/adapty/ui/onboardings/PlaceholderView$Default;",
        "Lcom/adapty/ui/onboardings/PlaceholderView$Custom;",
        "tryCreateCustomPlaceholderView",
        "(Landroid/content/Context;)Lcom/adapty/ui/onboardings/PlaceholderView$Custom;",
        "overrideSafeAreaPaddingsIfNeeded",
        "(Landroid/content/Context;)LTi2;",
        "observeViewModel",
        "Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingAction;",
        "action",
        "handleAction",
        "(Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingAction;)V",
        "Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingLoadedAction;",
        "triggerFinishLoading",
        "(Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingLoadedAction;)V",
        "sendInsetsToWebView",
        "Landroid/webkit/WebView;",
        "LSw0;",
        "insets",
        "applyInsetsDp",
        "(Landroid/webkit/WebView;LSw0;Landroid/content/Context;)V",
        "injectUniversalInsetSupport",
        "Lkotlin/Function1;",
        "Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel;",
        "block",
        "withViewModel",
        "(Lkotlin/jvm/functions/Function1;)V",
        "Lkotlin/Function0;",
        "runOnceWhenAttached",
        "(Lte0;)V",
        "executePendingActions",
        "webView",
        "Landroid/webkit/WebView;",
        "Lcom/adapty/ui/onboardings/PlaceholderView;",
        "placeholderView",
        "Lcom/adapty/ui/onboardings/PlaceholderView;",
        "Lcom/adapty/ui/onboardings/listeners/AdaptyOnboardingEventListener;",
        "LSG;",
        "coroutineScope",
        "LSG;",
        "Ljava/util/Queue;",
        "pendingActions",
        "Ljava/util/Queue;",
        "Lcom/adapty/internal/data/cloud/BrowserLauncher;",
        "browserLauncher$delegate",
        "Lkotlin/Lazy;",
        "getBrowserLauncher",
        "()Lcom/adapty/internal/data/cloud/BrowserLauncher;",
        "browserLauncher",
        "viewModel$delegate",
        "getViewModel",
        "()Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel;",
        "viewModel",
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

.annotation runtime LlR;
.end annotation


# static fields
.field public static final $stable:I = 0x8


# instance fields
.field private final browserLauncher$delegate:Lkotlin/Lazy;

.field private final coroutineScope:LSG;

.field private delegate:Lcom/adapty/ui/onboardings/listeners/AdaptyOnboardingEventListener;

.field private final pendingActions:Ljava/util/Queue;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Queue<",
            "Lte0;",
            ">;"
        }
    .end annotation
.end field

.field private final placeholderView:Lcom/adapty/ui/onboardings/PlaceholderView;

.field private final viewModel$delegate:Lkotlin/Lazy;

.field private final webView:Landroid/webkit/WebView;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 7

    .line 1
    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v5, 0x6

    const/4 v6, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v1, p0

    move-object v2, p1

    invoke-direct/range {v1 .. v6}, Lcom/adapty/ui/onboardings/AdaptyOnboardingView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 7

    .line 2
    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v5, 0x4

    const/4 v6, 0x0

    const/4 v4, 0x0

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    invoke-direct/range {v1 .. v6}, Lcom/adapty/ui/onboardings/AdaptyOnboardingView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 2

    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    invoke-direct {p0, p1, p2, p3}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 5
    invoke-static {}, LYI;->b()Lk32;

    move-result-object p2

    sget-object p3, LJU;->a:LAP;

    .line 6
    sget-object p3, LlV0;->a:Lqj0;

    .line 7
    iget-object p3, p3, Lqj0;->e:Lqj0;

    .line 8
    invoke-static {p2, p3}, LsC2;->L(LFG;LHG;)LHG;

    move-result-object p2

    .line 9
    invoke-static {p2}, LZI;->b(LHG;)LuF;

    move-result-object p2

    iput-object p2, p0, Lcom/adapty/ui/onboardings/AdaptyOnboardingView;->coroutineScope:LSG;

    .line 10
    new-instance p2, Ljava/util/ArrayDeque;

    invoke-direct {p2}, Ljava/util/ArrayDeque;-><init>()V

    iput-object p2, p0, Lcom/adapty/ui/onboardings/AdaptyOnboardingView;->pendingActions:Ljava/util/Queue;

    .line 11
    sget-object p2, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$browserLauncher$2;->INSTANCE:Lcom/adapty/ui/onboardings/AdaptyOnboardingView$browserLauncher$2;

    invoke-static {p2}, Ls81;->U(Lte0;)Lv42;

    move-result-object p2

    iput-object p2, p0, Lcom/adapty/ui/onboardings/AdaptyOnboardingView;->browserLauncher$delegate:Lkotlin/Lazy;

    .line 12
    new-instance p2, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$viewModel$2;

    invoke-direct {p2, p0}, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$viewModel$2;-><init>(Lcom/adapty/ui/onboardings/AdaptyOnboardingView;)V

    invoke-static {p2}, Ls81;->U(Lte0;)Lv42;

    move-result-object p2

    iput-object p2, p0, Lcom/adapty/ui/onboardings/AdaptyOnboardingView;->viewModel$delegate:Lkotlin/Lazy;

    .line 13
    new-instance p2, Landroid/webkit/WebView;

    invoke-direct {p2, p1}, Landroid/webkit/WebView;-><init>(Landroid/content/Context;)V

    .line 14
    invoke-virtual {p2}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    move-result-object p3

    const/4 v0, 0x1

    invoke-virtual {p3, v0}, Landroid/webkit/WebSettings;->setJavaScriptEnabled(Z)V

    .line 15
    invoke-virtual {p2}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    move-result-object p3

    invoke-virtual {p3, v0}, Landroid/webkit/WebSettings;->setDomStorageEnabled(Z)V

    .line 16
    invoke-virtual {p2}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    move-result-object p3

    const/4 v1, 0x0

    invoke-virtual {p3, v1}, Landroid/webkit/WebSettings;->setMediaPlaybackRequiresUserGesture(Z)V

    .line 17
    invoke-virtual {p2}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    move-result-object p3

    invoke-virtual {p3, v0}, Landroid/webkit/WebSettings;->setSupportMultipleWindows(Z)V

    .line 18
    invoke-virtual {p2, v0}, Landroid/view/View;->setFocusableInTouchMode(Z)V

    .line 19
    new-instance p3, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$1$1;

    invoke-direct {p3, p0}, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$1$1;-><init>(Lcom/adapty/ui/onboardings/AdaptyOnboardingView;)V

    .line 20
    const-string v0, "Android"

    .line 21
    invoke-virtual {p2, p3, v0}, Landroid/webkit/WebView;->addJavascriptInterface(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    new-instance p3, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$1$2;

    invoke-direct {p3, p0}, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$1$2;-><init>(Lcom/adapty/ui/onboardings/AdaptyOnboardingView;)V

    invoke-virtual {p2, p3}, Landroid/webkit/WebView;->setWebViewClient(Landroid/webkit/WebViewClient;)V

    .line 23
    new-instance p3, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$1$3;

    invoke-direct {p3, p1, p0}, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$1$3;-><init>(Landroid/content/Context;Lcom/adapty/ui/onboardings/AdaptyOnboardingView;)V

    invoke-virtual {p2, p3}, Landroid/webkit/WebView;->setWebChromeClient(Landroid/webkit/WebChromeClient;)V

    .line 24
    iput-object p2, p0, Lcom/adapty/ui/onboardings/AdaptyOnboardingView;->webView:Landroid/webkit/WebView;

    .line 25
    new-instance p3, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v0, -0x1

    invoke-direct {p3, v0, v0}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {p0, p2, p3}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 26
    invoke-direct {p0, p1}, Lcom/adapty/ui/onboardings/AdaptyOnboardingView;->tryCreateCustomPlaceholderView(Landroid/content/Context;)Lcom/adapty/ui/onboardings/PlaceholderView$Custom;

    move-result-object p2

    if-eqz p2, :cond_0

    .line 27
    invoke-virtual {p2}, Lcom/adapty/ui/onboardings/PlaceholderView;->getView()Landroid/view/View;

    move-result-object p3

    invoke-virtual {p0, p3}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    goto :goto_0

    .line 28
    :cond_0
    invoke-direct {p0, p1}, Lcom/adapty/ui/onboardings/AdaptyOnboardingView;->createDefaultPlaceholderView(Landroid/content/Context;)Lcom/adapty/ui/onboardings/PlaceholderView$Default;

    move-result-object p2

    .line 29
    invoke-virtual {p2}, Lcom/adapty/ui/onboardings/PlaceholderView;->getView()Landroid/view/View;

    move-result-object p3

    new-instance v0, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v1, -0x2

    invoke-direct {v0, v1, v1}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    const/16 v1, 0x11

    .line 30
    iput v1, v0, Landroid/widget/FrameLayout$LayoutParams;->gravity:I

    .line 31
    invoke-virtual {p0, p3, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 32
    :goto_0
    iput-object p2, p0, Lcom/adapty/ui/onboardings/AdaptyOnboardingView;->placeholderView:Lcom/adapty/ui/onboardings/PlaceholderView;

    .line 33
    new-instance p2, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$4;

    invoke-direct {p2, p0}, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$4;-><init>(Lcom/adapty/ui/onboardings/AdaptyOnboardingView;)V

    invoke-virtual {p0, p2}, Landroid/view/View;->addOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 34
    invoke-direct {p0, p1}, Lcom/adapty/ui/onboardings/AdaptyOnboardingView;->overrideSafeAreaPaddingsIfNeeded(Landroid/content/Context;)LTi2;

    .line 35
    invoke-direct {p0}, Lcom/adapty/ui/onboardings/AdaptyOnboardingView;->observeViewModel()V

    return-void
.end method

.method public synthetic constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p5, p4, 0x2

    if-eqz p5, :cond_0

    const/4 p2, 0x0

    :cond_0
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_1

    const/4 p3, 0x0

    .line 3
    :cond_1
    invoke-direct {p0, p1, p2, p3}, Lcom/adapty/ui/onboardings/AdaptyOnboardingView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public static final synthetic access$executePendingActions(Lcom/adapty/ui/onboardings/AdaptyOnboardingView;)V
    .locals 0

    invoke-direct {p0}, Lcom/adapty/ui/onboardings/AdaptyOnboardingView;->executePendingActions()V

    return-void
.end method

.method public static final synthetic access$getBrowserLauncher(Lcom/adapty/ui/onboardings/AdaptyOnboardingView;)Lcom/adapty/internal/data/cloud/BrowserLauncher;
    .locals 0

    invoke-direct {p0}, Lcom/adapty/ui/onboardings/AdaptyOnboardingView;->getBrowserLauncher()Lcom/adapty/internal/data/cloud/BrowserLauncher;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$getCoroutineScope$p(Lcom/adapty/ui/onboardings/AdaptyOnboardingView;)LSG;
    .locals 0

    iget-object p0, p0, Lcom/adapty/ui/onboardings/AdaptyOnboardingView;->coroutineScope:LSG;

    return-object p0
.end method

.method public static final synthetic access$getDelegate$p(Lcom/adapty/ui/onboardings/AdaptyOnboardingView;)Lcom/adapty/ui/onboardings/listeners/AdaptyOnboardingEventListener;
    .locals 0

    iget-object p0, p0, Lcom/adapty/ui/onboardings/AdaptyOnboardingView;->delegate:Lcom/adapty/ui/onboardings/listeners/AdaptyOnboardingEventListener;

    return-object p0
.end method

.method public static final synthetic access$getPendingActions$p(Lcom/adapty/ui/onboardings/AdaptyOnboardingView;)Ljava/util/Queue;
    .locals 0

    iget-object p0, p0, Lcom/adapty/ui/onboardings/AdaptyOnboardingView;->pendingActions:Ljava/util/Queue;

    return-object p0
.end method

.method public static final synthetic access$getPlaceholderView$p(Lcom/adapty/ui/onboardings/AdaptyOnboardingView;)Lcom/adapty/ui/onboardings/PlaceholderView;
    .locals 0

    iget-object p0, p0, Lcom/adapty/ui/onboardings/AdaptyOnboardingView;->placeholderView:Lcom/adapty/ui/onboardings/PlaceholderView;

    return-object p0
.end method

.method public static final synthetic access$getViewModel(Lcom/adapty/ui/onboardings/AdaptyOnboardingView;)Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel;
    .locals 0

    invoke-direct {p0}, Lcom/adapty/ui/onboardings/AdaptyOnboardingView;->getViewModel()Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$getWebView$p(Lcom/adapty/ui/onboardings/AdaptyOnboardingView;)Landroid/webkit/WebView;
    .locals 0

    iget-object p0, p0, Lcom/adapty/ui/onboardings/AdaptyOnboardingView;->webView:Landroid/webkit/WebView;

    return-object p0
.end method

.method public static final synthetic access$handleAction(Lcom/adapty/ui/onboardings/AdaptyOnboardingView;Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingAction;)V
    .locals 0

    invoke-direct {p0, p1}, Lcom/adapty/ui/onboardings/AdaptyOnboardingView;->handleAction(Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingAction;)V

    return-void
.end method

.method public static final synthetic access$injectUniversalInsetSupport(Lcom/adapty/ui/onboardings/AdaptyOnboardingView;)V
    .locals 0

    invoke-direct {p0}, Lcom/adapty/ui/onboardings/AdaptyOnboardingView;->injectUniversalInsetSupport()V

    return-void
.end method

.method public static final synthetic access$runOnceWhenAttached(Lcom/adapty/ui/onboardings/AdaptyOnboardingView;Lte0;)V
    .locals 0

    invoke-direct {p0, p1}, Lcom/adapty/ui/onboardings/AdaptyOnboardingView;->runOnceWhenAttached(Lte0;)V

    return-void
.end method

.method public static final synthetic access$sendInsetsToWebView(Lcom/adapty/ui/onboardings/AdaptyOnboardingView;)V
    .locals 0

    invoke-direct {p0}, Lcom/adapty/ui/onboardings/AdaptyOnboardingView;->sendInsetsToWebView()V

    return-void
.end method

.method public static final synthetic access$triggerFinishLoading(Lcom/adapty/ui/onboardings/AdaptyOnboardingView;Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingLoadedAction;)V
    .locals 0

    invoke-direct {p0, p1}, Lcom/adapty/ui/onboardings/AdaptyOnboardingView;->triggerFinishLoading(Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingLoadedAction;)V

    return-void
.end method

.method private final applyInsetsDp(Landroid/webkit/WebView;LSw0;Landroid/content/Context;)V
    .locals 4

    invoke-virtual {p3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p3

    invoke-virtual {p3}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p3

    iget p3, p3, Landroid/util/DisplayMetrics;->density:F

    iget v0, p2, LSw0;->b:I

    int-to-float v0, v0

    div-float/2addr v0, p3

    invoke-static {v0}, Lfk0;->l0(F)I

    move-result v0

    iget v1, p2, LSw0;->d:I

    int-to-float v1, v1

    div-float/2addr v1, p3

    invoke-static {v1}, Lfk0;->l0(F)I

    move-result v1

    iget v2, p2, LSw0;->a:I

    int-to-float v2, v2

    div-float/2addr v2, p3

    invoke-static {v2}, Lfk0;->l0(F)I

    move-result v2

    iget p2, p2, LSw0;->c:I

    int-to-float p2, p2

    div-float/2addr p2, p3

    invoke-static {p2}, Lfk0;->l0(F)I

    move-result p2

    const-string p3, "\n            if (typeof window.updateInsets === \'function\') {\n                window.updateInsets("

    const-string v3, ", "

    invoke-static {v0, p3, v1, v3, v3}, LGD0;->o(ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p3

    invoke-virtual {p3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p3, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p2, ");\n            } else {\n                console.log(\"[OnboardingView] updateInsets not defined\");\n            }\n        "

    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-static {p2}, Ly12;->e0(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    const/4 p3, 0x0

    invoke-virtual {p1, p2, p3}, Landroid/webkit/WebView;->evaluateJavascript(Ljava/lang/String;Landroid/webkit/ValueCallback;)V

    return-void
.end method

.method private final createDefaultPlaceholderView(Landroid/content/Context;)Lcom/adapty/ui/onboardings/PlaceholderView$Default;
    .locals 2

    new-instance v0, Landroid/widget/ProgressBar;

    invoke-direct {v0, p1}, Landroid/widget/ProgressBar;-><init>(Landroid/content/Context;)V

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Landroid/widget/ProgressBar;->setIndeterminate(Z)V

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    invoke-static {p1}, Lcom/adapty/ui/internal/utils/UtilsKt;->getProgressCustomColorOrNull(Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object p1

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p1

    invoke-static {p1}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroid/widget/ProgressBar;->setIndeterminateTintList(Landroid/content/res/ColorStateList;)V

    :cond_0
    new-instance p1, Lcom/adapty/ui/onboardings/PlaceholderView$Default;

    invoke-direct {p1, v0}, Lcom/adapty/ui/onboardings/PlaceholderView$Default;-><init>(Landroid/widget/ProgressBar;)V

    return-object p1
.end method

.method private final executePendingActions()V
    .locals 1

    :cond_0
    :goto_0
    iget-object v0, p0, Lcom/adapty/ui/onboardings/AdaptyOnboardingView;->pendingActions:Ljava/util/Queue;

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, Lcom/adapty/ui/onboardings/AdaptyOnboardingView;->pendingActions:Ljava/util/Queue;

    invoke-interface {v0}, Ljava/util/Queue;->poll()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lte0;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    goto :goto_0

    :cond_1
    return-void
.end method

.method private final getBrowserLauncher()Lcom/adapty/internal/data/cloud/BrowserLauncher;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/onboardings/AdaptyOnboardingView;->browserLauncher$delegate:Lkotlin/Lazy;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/adapty/internal/data/cloud/BrowserLauncher;

    return-object v0
.end method

.method private final getViewModel()Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/onboardings/AdaptyOnboardingView;->viewModel$delegate:Lkotlin/Lazy;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel;

    return-object v0
.end method

.method private final handleAction(Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingAction;)V
    .locals 3

    instance-of v0, p1, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingCloseAction;

    const-string v1, "context"

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/adapty/ui/onboardings/AdaptyOnboardingView;->delegate:Lcom/adapty/ui/onboardings/listeners/AdaptyOnboardingEventListener;

    if-eqz v0, :cond_4

    check-cast p1, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingCloseAction;

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v2

    invoke-static {v2, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v0, p1, v2}, Lcom/adapty/ui/onboardings/listeners/AdaptyOnboardingEventListener;->onCloseAction(Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingCloseAction;Landroid/content/Context;)V

    return-void

    :cond_0
    instance-of v0, p1, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingCustomAction;

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/adapty/ui/onboardings/AdaptyOnboardingView;->delegate:Lcom/adapty/ui/onboardings/listeners/AdaptyOnboardingEventListener;

    if-eqz v0, :cond_4

    check-cast p1, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingCustomAction;

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v2

    invoke-static {v2, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v0, p1, v2}, Lcom/adapty/ui/onboardings/listeners/AdaptyOnboardingEventListener;->onCustomAction(Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingCustomAction;Landroid/content/Context;)V

    return-void

    :cond_1
    instance-of v0, p1, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingOpenPaywallAction;

    if-eqz v0, :cond_2

    iget-object v0, p0, Lcom/adapty/ui/onboardings/AdaptyOnboardingView;->delegate:Lcom/adapty/ui/onboardings/listeners/AdaptyOnboardingEventListener;

    if-eqz v0, :cond_4

    check-cast p1, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingOpenPaywallAction;

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v2

    invoke-static {v2, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v0, p1, v2}, Lcom/adapty/ui/onboardings/listeners/AdaptyOnboardingEventListener;->onOpenPaywallAction(Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingOpenPaywallAction;Landroid/content/Context;)V

    return-void

    :cond_2
    instance-of v0, p1, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingStateUpdatedAction;

    if-eqz v0, :cond_3

    iget-object v0, p0, Lcom/adapty/ui/onboardings/AdaptyOnboardingView;->delegate:Lcom/adapty/ui/onboardings/listeners/AdaptyOnboardingEventListener;

    if-eqz v0, :cond_4

    check-cast p1, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingStateUpdatedAction;

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v2

    invoke-static {v2, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v0, p1, v2}, Lcom/adapty/ui/onboardings/listeners/AdaptyOnboardingEventListener;->onStateUpdatedAction(Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingStateUpdatedAction;Landroid/content/Context;)V

    return-void

    :cond_3
    instance-of v0, p1, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingLoadedAction;

    if-eqz v0, :cond_4

    iget-object v0, p0, Lcom/adapty/ui/onboardings/AdaptyOnboardingView;->delegate:Lcom/adapty/ui/onboardings/listeners/AdaptyOnboardingEventListener;

    if-eqz v0, :cond_4

    check-cast p1, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingLoadedAction;

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v2

    invoke-static {v2, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v0, p1, v2}, Lcom/adapty/ui/onboardings/listeners/AdaptyOnboardingEventListener;->onFinishLoading(Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingLoadedAction;Landroid/content/Context;)V

    :cond_4
    return-void
.end method

.method private final injectUniversalInsetSupport()V
    .locals 3

    iget-object v0, p0, Lcom/adapty/ui/onboardings/AdaptyOnboardingView;->webView:Landroid/webkit/WebView;

    const/4 v1, 0x0

    const-string v2, "window.updateInsets = function(top, bottom, left, right) {\n    console.log(\"[OnboardingView] Applying insets: top=\" + top + \" bottom=\" + bottom);\n\n    const root = document.documentElement;\n    root.style.boxSizing = \"border-box\";\n\n    document.body.style.margin = \"0\";\n    document.body.style.paddingTop = top + \"px\";\n    document.body.style.paddingBottom = bottom + \"px\";\n    document.body.style.paddingLeft = left + \"px\";\n    document.body.style.paddingRight = right + \"px\";\n    document.body.style.boxSizing = \"border-box\";\n    document.body.style.overflowX = \"hidden\";\n\n    const mainContainer = document.querySelector(\"#app, .main, .container, main, .content, body\");\n\n    if (mainContainer) {\n        mainContainer.style.boxSizing = \"border-box\";\n        mainContainer.style.paddingBottom = bottom + \"px\";\n        mainContainer.style.maxHeight = \"100vh\";\n        mainContainer.style.overflowY = \"auto\";\n    }\n\n    console.log(\"[OnboardingView] Layout adjusted\");\n};"

    invoke-virtual {v0, v2, v1}, Landroid/webkit/WebView;->evaluateJavascript(Ljava/lang/String;Landroid/webkit/ValueCallback;)V

    return-void
.end method

.method private final observeViewModel()V
    .locals 1

    new-instance v0, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$observeViewModel$$inlined$withViewModel$1;

    invoke-direct {v0, p0, p0}, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$observeViewModel$$inlined$withViewModel$1;-><init>(Lcom/adapty/ui/onboardings/AdaptyOnboardingView;Lcom/adapty/ui/onboardings/AdaptyOnboardingView;)V

    invoke-static {p0, v0}, Lcom/adapty/ui/onboardings/AdaptyOnboardingView;->access$runOnceWhenAttached(Lcom/adapty/ui/onboardings/AdaptyOnboardingView;Lte0;)V

    return-void
.end method

.method private final overrideSafeAreaPaddingsIfNeeded(Landroid/content/Context;)LTi2;
    .locals 5

    const/4 v0, 0x0

    :try_start_0
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const-string v2, "adapty_onboarding_enable_safe_area_paddings"

    const-string v3, "bool"

    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v1, v2, v3, v4}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    if-lez v1, :cond_0

    goto :goto_0

    :cond_0
    move-object v2, v0

    :goto_0
    if-eqz v2, :cond_1

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v1

    new-instance v2, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$overrideSafeAreaPaddingsIfNeeded$lambda$13$lambda$12$$inlined$withViewModel$1;

    invoke-direct {v2, p0, p1, v1}, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$overrideSafeAreaPaddingsIfNeeded$lambda$13$lambda$12$$inlined$withViewModel$1;-><init>(Lcom/adapty/ui/onboardings/AdaptyOnboardingView;Landroid/content/Context;I)V

    invoke-static {p0, v2}, Lcom/adapty/ui/onboardings/AdaptyOnboardingView;->access$runOnceWhenAttached(Lcom/adapty/ui/onboardings/AdaptyOnboardingView;Lte0;)V

    sget-object p1, LTi2;->a:LTi2;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_1
    move-object p1, v0

    goto :goto_2

    :goto_1
    invoke-static {p1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object p1

    :goto_2
    invoke-static {p1}, LjI1;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object v1

    if-nez v1, :cond_2

    move-object v0, p1

    goto :goto_3

    :cond_2
    sget-object p1, Lcom/adapty/utils/AdaptyLogLevel;->ERROR:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance v2, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$overrideSafeAreaPaddingsIfNeeded$2$1;

    invoke-direct {v2, v1}, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$overrideSafeAreaPaddingsIfNeeded$2$1;-><init>(Ljava/lang/Throwable;)V

    invoke-static {p1, v2}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    :goto_3
    check-cast v0, LTi2;

    return-object v0
.end method

.method private final runOnceWhenAttached(Lte0;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lte0;",
            ")V"
        }
    .end annotation

    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {p1}, Lte0;->invoke()Ljava/lang/Object;

    return-void

    :cond_0
    iget-object v0, p0, Lcom/adapty/ui/onboardings/AdaptyOnboardingView;->pendingActions:Ljava/util/Queue;

    invoke-interface {v0, p1}, Ljava/util/Queue;->offer(Ljava/lang/Object;)Z

    return-void
.end method

.method private final sendInsetsToWebView()V
    .locals 4

    sget-object v0, Lxn2;->a:Ljava/util/WeakHashMap;

    invoke-static {p0}, Lqn2;->a(Landroid/view/View;)LQt2;

    move-result-object v0

    if-eqz v0, :cond_0

    const/16 v1, 0x207

    iget-object v0, v0, LQt2;->a:LMt2;

    invoke-virtual {v0, v1}, LMt2;->g(I)LSw0;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v1, p0, Lcom/adapty/ui/onboardings/AdaptyOnboardingView;->webView:Landroid/webkit/WebView;

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v2

    const-string v3, "context"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, v1, v0, v2}, Lcom/adapty/ui/onboardings/AdaptyOnboardingView;->applyInsetsDp(Landroid/webkit/WebView;LSw0;Landroid/content/Context;)V

    :cond_0
    return-void
.end method

.method private final triggerFinishLoading(Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingLoadedAction;)V
    .locals 3

    iget-object v0, p0, Lcom/adapty/ui/onboardings/AdaptyOnboardingView;->placeholderView:Lcom/adapty/ui/onboardings/PlaceholderView;

    invoke-virtual {v0}, Lcom/adapty/ui/onboardings/PlaceholderView;->getView()Landroid/view/View;

    move-result-object v0

    const/16 v1, 0x8

    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    iget-object v0, p0, Lcom/adapty/ui/onboardings/AdaptyOnboardingView;->delegate:Lcom/adapty/ui/onboardings/listeners/AdaptyOnboardingEventListener;

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    const-string v2, "context"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v0, p1, v1}, Lcom/adapty/ui/onboardings/listeners/AdaptyOnboardingEventListener;->onFinishLoading(Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingLoadedAction;Landroid/content/Context;)V

    :cond_0
    new-instance p1, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$triggerFinishLoading$$inlined$withViewModel$1;

    invoke-direct {p1, p0, p0}, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$triggerFinishLoading$$inlined$withViewModel$1;-><init>(Lcom/adapty/ui/onboardings/AdaptyOnboardingView;Lcom/adapty/ui/onboardings/AdaptyOnboardingView;)V

    invoke-static {p0, p1}, Lcom/adapty/ui/onboardings/AdaptyOnboardingView;->access$runOnceWhenAttached(Lcom/adapty/ui/onboardings/AdaptyOnboardingView;Lte0;)V

    return-void
.end method

.method private final tryCreateCustomPlaceholderView(Landroid/content/Context;)Lcom/adapty/ui/onboardings/PlaceholderView$Custom;
    .locals 5

    const/4 v0, 0x0

    :try_start_0
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const-string v2, "adapty_onboarding_placeholder_view"

    const-string v3, "layout"

    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v1, v2, v3, v4}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    if-lez v1, :cond_0

    goto :goto_0

    :cond_0
    move-object v2, v0

    :goto_0
    if-eqz v2, :cond_1

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v1

    new-instance v2, Lcom/adapty/ui/onboardings/PlaceholderView$Custom;

    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object p1

    const/4 v3, 0x0

    invoke-virtual {p1, v1, p0, v3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p1

    const-string v1, "from(context).inflate(resId, this, false)"

    invoke-static {p1, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v2, p1}, Lcom/adapty/ui/onboardings/PlaceholderView$Custom;-><init>(Landroid/view/View;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_1
    move-object v2, v0

    goto :goto_2

    :goto_1
    invoke-static {p1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v2

    :goto_2
    invoke-static {v2}, LjI1;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object p1

    if-nez p1, :cond_2

    move-object v0, v2

    goto :goto_3

    :cond_2
    sget-object v1, Lcom/adapty/utils/AdaptyLogLevel;->ERROR:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance v2, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$tryCreateCustomPlaceholderView$2$1;

    invoke-direct {v2, p1}, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$tryCreateCustomPlaceholderView$2$1;-><init>(Ljava/lang/Throwable;)V

    invoke-static {v1, v2}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    :goto_3
    check-cast v0, Lcom/adapty/ui/onboardings/PlaceholderView$Custom;

    return-object v0
.end method

.method private final withViewModel(Lkotlin/jvm/functions/Function1;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1;",
            ")V"
        }
    .end annotation

    new-instance v0, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$withViewModel$1;

    invoke-direct {v0, p0, p1}, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$withViewModel$1;-><init>(Lcom/adapty/ui/onboardings/AdaptyOnboardingView;Lkotlin/jvm/functions/Function1;)V

    invoke-static {p0, v0}, Lcom/adapty/ui/onboardings/AdaptyOnboardingView;->access$runOnceWhenAttached(Lcom/adapty/ui/onboardings/AdaptyOnboardingView;Lte0;)V

    return-void
.end method


# virtual methods
.method public final canGoBack()Z
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/onboardings/AdaptyOnboardingView;->webView:Landroid/webkit/WebView;

    invoke-virtual {v0}, Landroid/webkit/WebView;->canGoBack()Z

    move-result v0

    return v0
.end method

.method public final goBack()V
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/onboardings/AdaptyOnboardingView;->webView:Landroid/webkit/WebView;

    invoke-virtual {v0}, Landroid/webkit/WebView;->goBack()V

    return-void
.end method

.method public onDetachedFromWindow()V
    .locals 2

    invoke-super {p0}, Landroid/view/View;->onDetachedFromWindow()V

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    const-string v1, "context"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0}, Lcom/adapty/ui/internal/utils/UtilsKt;->getActivityOrNull(Landroid/content/Context;)Landroid/app/Activity;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/app/Activity;->isChangingConfigurations()Z

    move-result v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-nez v0, :cond_1

    invoke-direct {p0}, Lcom/adapty/ui/onboardings/AdaptyOnboardingView;->getViewModel()Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel;->clearState()V

    :cond_1
    iget-object v0, p0, Lcom/adapty/ui/onboardings/AdaptyOnboardingView;->coroutineScope:LSG;

    const/4 v1, 0x0

    invoke-static {v0, v1}, LZI;->k(LSG;Ljava/util/concurrent/CancellationException;)V

    iput-object v1, p0, Lcom/adapty/ui/onboardings/AdaptyOnboardingView;->delegate:Lcom/adapty/ui/onboardings/listeners/AdaptyOnboardingEventListener;

    return-void
.end method

.method public final show(Lcom/adapty/ui/onboardings/AdaptyOnboardingConfiguration;Lcom/adapty/ui/onboardings/listeners/AdaptyOnboardingEventListener;)V
    .locals 3

    const-string v0, "viewConfig"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "delegate"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iput-object p2, p0, Lcom/adapty/ui/onboardings/AdaptyOnboardingView;->delegate:Lcom/adapty/ui/onboardings/listeners/AdaptyOnboardingEventListener;

    .line 2
    invoke-virtual {p1}, Lcom/adapty/ui/onboardings/AdaptyOnboardingConfiguration;->getUrl$adapty_ui_release()Ljava/lang/String;

    move-result-object p2

    .line 3
    new-instance v0, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$show$$inlined$withViewModel$1;

    invoke-direct {v0, p0, p1}, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$show$$inlined$withViewModel$1;-><init>(Lcom/adapty/ui/onboardings/AdaptyOnboardingView;Lcom/adapty/ui/onboardings/AdaptyOnboardingConfiguration;)V

    invoke-static {p0, v0}, Lcom/adapty/ui/onboardings/AdaptyOnboardingView;->access$runOnceWhenAttached(Lcom/adapty/ui/onboardings/AdaptyOnboardingView;Lte0;)V

    .line 4
    iget-object v0, p0, Lcom/adapty/ui/onboardings/AdaptyOnboardingView;->placeholderView:Lcom/adapty/ui/onboardings/PlaceholderView;

    invoke-virtual {v0}, Lcom/adapty/ui/onboardings/PlaceholderView;->getView()Landroid/view/View;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 5
    invoke-virtual {p1}, Lcom/adapty/ui/onboardings/AdaptyOnboardingConfiguration;->getRequestedLocale$adapty_ui_release()Ljava/lang/String;

    move-result-object p1

    if-nez p1, :cond_0

    .line 6
    iget-object p1, p0, Lcom/adapty/ui/onboardings/AdaptyOnboardingView;->webView:Landroid/webkit/WebView;

    invoke-virtual {p1, p2}, Landroid/webkit/WebView;->loadUrl(Ljava/lang/String;)V

    return-void

    .line 7
    :cond_0
    iget-object v0, p0, Lcom/adapty/ui/onboardings/AdaptyOnboardingView;->webView:Landroid/webkit/WebView;

    .line 8
    new-instance v1, Lkotlin/Pair;

    const-string v2, "Accept-Language"

    invoke-direct {v1, v2, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 9
    invoke-static {v1}, LgW0;->f0(Lkotlin/Pair;)Ljava/util/Map;

    move-result-object p1

    invoke-virtual {v0, p2, p1}, Landroid/webkit/WebView;->loadUrl(Ljava/lang/String;Ljava/util/Map;)V

    return-void
.end method

.method public final show(Lcom/adapty/ui/onboardings/AdaptyOnboardingConfiguration;Lcom/adapty/ui/onboardings/listeners/AdaptyOnboardingEventListener;Z)V
    .locals 1

    const-string v0, "viewConfig"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "delegate"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    new-instance v0, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$show$$inlined$withViewModel$2;

    invoke-direct {v0, p0, p3}, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$show$$inlined$withViewModel$2;-><init>(Lcom/adapty/ui/onboardings/AdaptyOnboardingView;Z)V

    invoke-static {p0, v0}, Lcom/adapty/ui/onboardings/AdaptyOnboardingView;->access$runOnceWhenAttached(Lcom/adapty/ui/onboardings/AdaptyOnboardingView;Lte0;)V

    .line 11
    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/onboardings/AdaptyOnboardingView;->show(Lcom/adapty/ui/onboardings/AdaptyOnboardingConfiguration;Lcom/adapty/ui/onboardings/listeners/AdaptyOnboardingEventListener;)V

    return-void
.end method
