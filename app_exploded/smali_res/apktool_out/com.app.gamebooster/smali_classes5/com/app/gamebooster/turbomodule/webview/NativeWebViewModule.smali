.class public final Lcom/app/gamebooster/turbomodule/webview/NativeWebViewModule;
.super Lcom/app/gamebooster/turbomodule/NativeWebViewSpec;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0012\n\u0002\u0010\u0008\n\u0002\u0008\u0007\n\u0002\u0010\t\n\u0002\u0008\u000e\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0007\u0018\u0000 E2\u00020\u0001:\u0002F\u0015B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000c\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u001d\u0010\u0016\u001a\u0004\u0018\u00010\u00152\n\u0008\u0002\u0010\u0014\u001a\u0004\u0018\u00010\tH\u0002\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u000c\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u001f\u0010\u001f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008!\u0010\u0008J\u001f\u0010$\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\tH\u0000\u00a2\u0006\u0004\u0008#\u0010 J/\u0010*\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010%\u001a\u00020\t2\u0006\u0010&\u001a\u00020\r2\u0006\u0010\'\u001a\u00020\rH\u0000\u00a2\u0006\u0004\u0008(\u0010)J/\u00100\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010%\u001a\u00020\t2\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020\tH\u0000\u00a2\u0006\u0004\u0008.\u0010/J7\u00107\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u00101\u001a\u00020\t2\u0006\u0010%\u001a\u00020\t2\u0006\u00102\u001a\u00020\t2\u0006\u00104\u001a\u000203H\u0000\u00a2\u0006\u0004\u00085\u00106J\'\u0010<\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u00108\u001a\u00020\t2\u0006\u00109\u001a\u00020\tH\u0000\u00a2\u0006\u0004\u0008:\u0010;J\u000f\u0010=\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008=\u0010\u0008R\u0014\u0010>\u001a\u00020\u00108\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008>\u0010?R\u0018\u0010@\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008@\u0010AR\u0014\u0010C\u001a\u00020B8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008C\u0010D\u00a8\u0006G"
    }
    d2 = {
        "Lcom/app/gamebooster/turbomodule/webview/NativeWebViewModule;",
        "Lcom/app/gamebooster/turbomodule/NativeWebViewSpec;",
        "Lcom/facebook/react/bridge/ReactApplicationContext;",
        "reactContext",
        "<init>",
        "(Lcom/facebook/react/bridge/ReactApplicationContext;)V",
        "LTi2;",
        "settleHostDestroyed",
        "()V",
        "",
        "instanceId",
        "Lcom/facebook/react/bridge/Promise;",
        "promise",
        "",
        "reservePending",
        "(Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)Z",
        "",
        "result",
        "resolvePending",
        "(Ljava/lang/String;Ljava/lang/Object;)V",
        "expectedInstanceId",
        "LS61;",
        "takePending",
        "(Ljava/lang/String;)LS61;",
        "Lcom/facebook/react/bridge/ReadableMap;",
        "options",
        "openWebView",
        "(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V",
        "closeWebView",
        "(Ljava/lang/String;)V",
        "json",
        "postMessageToWebView",
        "(Ljava/lang/String;Ljava/lang/String;)V",
        "prewarmWebView",
        "body",
        "dispatchMessage$app_productionRelease",
        "dispatchMessage",
        "url",
        "loading",
        "canGoBack",
        "dispatchNavigation$app_productionRelease",
        "(Ljava/lang/String;Ljava/lang/String;ZZ)V",
        "dispatchNavigation",
        "",
        "code",
        "description",
        "dispatchError$app_productionRelease",
        "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V",
        "dispatchError",
        "reason",
        "matchedPattern",
        "",
        "durationMs",
        "dispatchOutcome$app_productionRelease",
        "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V",
        "dispatchOutcome",
        "errorCode",
        "errorMessage",
        "dispatchFailure$app_productionRelease",
        "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V",
        "dispatchFailure",
        "invalidate",
        "pendingLock",
        "Ljava/lang/Object;",
        "pendingPresentation",
        "LS61;",
        "Lcom/facebook/react/bridge/LifecycleEventListener;",
        "lifecycleEventListener",
        "Lcom/facebook/react/bridge/LifecycleEventListener;",
        "Companion",
        "R61",
        "app_productionRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x2,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final $stable:I = 0x8

.field public static final Companion:LR61;

.field public static final NAME:Ljava/lang/String; = "NativeWebView"

.field private static final TAG:Ljava/lang/String; = "NativeWebView"

.field private static final prewarmed:Ljava/util/concurrent/atomic/AtomicBoolean;


# instance fields
.field private final lifecycleEventListener:Lcom/facebook/react/bridge/LifecycleEventListener;

.field private final pendingLock:Ljava/lang/Object;

.field private pendingPresentation:LS61;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LR61;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lcom/app/gamebooster/turbomodule/webview/NativeWebViewModule;->Companion:LR61;

    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    sput-object v0, Lcom/app/gamebooster/turbomodule/webview/NativeWebViewModule;->prewarmed:Ljava/util/concurrent/atomic/AtomicBoolean;

    return-void
.end method

.method public constructor <init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V
    .locals 2

    const-string v0, "reactContext"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p1}, Lcom/app/gamebooster/turbomodule/NativeWebViewSpec;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lcom/app/gamebooster/turbomodule/webview/NativeWebViewModule;->pendingLock:Ljava/lang/Object;

    new-instance v0, LPx0;

    const/4 v1, 0x1

    invoke-direct {v0, p0, v1}, LPx0;-><init>(Ljava/lang/Object;I)V

    iput-object v0, p0, Lcom/app/gamebooster/turbomodule/webview/NativeWebViewModule;->lifecycleEventListener:Lcom/facebook/react/bridge/LifecycleEventListener;

    new-instance v1, Ljava/lang/ref/WeakReference;

    invoke-direct {v1, p0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    sput-object v1, LNr2;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {p1, v0}, Lcom/facebook/react/bridge/ReactContext;->addLifecycleEventListener(Lcom/facebook/react/bridge/LifecycleEventListener;)V

    return-void
.end method

.method public static synthetic a(Lcom/app/gamebooster/turbomodule/webview/NativeWebViewModule;)V
    .locals 0

    invoke-static {p0}, Lcom/app/gamebooster/turbomodule/webview/NativeWebViewModule;->prewarmWebView$lambda$4(Lcom/app/gamebooster/turbomodule/webview/NativeWebViewModule;)V

    return-void
.end method

.method public static final synthetic access$settleHostDestroyed(Lcom/app/gamebooster/turbomodule/webview/NativeWebViewModule;)V
    .locals 0

    invoke-direct {p0}, Lcom/app/gamebooster/turbomodule/webview/NativeWebViewModule;->settleHostDestroyed()V

    return-void
.end method

.method private static final dispatchOutcome$lambda$8(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLcom/facebook/react/bridge/WritableMap;)LTi2;
    .locals 1

    const-string v0, "$this$ok"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "reason"

    invoke-interface {p5, v0, p0}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string p0, "url"

    invoke-interface {p5, p0, p1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string p0, "matchedPattern"

    invoke-interface {p5, p0, p2}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string p0, "durationMs"

    long-to-double p1, p3

    invoke-interface {p5, p0, p1, p2}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    sget-object p0, LTi2;->a:LTi2;

    return-object p0
.end method

.method private static final prewarmWebView$lambda$4(Lcom/app/gamebooster/turbomodule/webview/NativeWebViewModule;)V
    .locals 2

    :try_start_0
    new-instance v0, Landroid/webkit/WebView;

    invoke-virtual {p0}, Lcom/facebook/react/bridge/BaseJavaModule;->getReactApplicationContext()Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object p0

    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p0

    invoke-direct {v0, p0}, Landroid/webkit/WebView;-><init>(Landroid/content/Context;)V

    invoke-virtual {v0}, Landroid/webkit/WebView;->destroy()V

    invoke-static {}, Landroid/webkit/CookieManager;->getInstance()Landroid/webkit/CookieManager;

    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p0

    invoke-static {p0}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object p0

    :goto_0
    invoke-static {p0}, LjI1;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object p0

    if-eqz p0, :cond_0

    const-string v0, "NativeWebView"

    const-string v1, "WebView prewarm failed"

    invoke-static {v0, v1, p0}, Lio/sentry/android/core/S;->A(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :cond_0
    return-void
.end method

.method private final reservePending(Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)Z
    .locals 2

    iget-object v0, p0, Lcom/app/gamebooster/turbomodule/webview/NativeWebViewModule;->pendingLock:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lcom/app/gamebooster/turbomodule/webview/NativeWebViewModule;->pendingPresentation:LS61;

    if-eqz v1, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    :cond_0
    new-instance v1, LS61;

    invoke-direct {v1, p2, p1}, LS61;-><init>(Lcom/facebook/react/bridge/Promise;Ljava/lang/String;)V

    iput-object v1, p0, Lcom/app/gamebooster/turbomodule/webview/NativeWebViewModule;->pendingPresentation:LS61;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 p1, 0x1

    :goto_0
    monitor-exit v0

    return p1

    :catchall_0
    move-exception p1

    monitor-exit v0

    throw p1
.end method

.method private final resolvePending(Ljava/lang/String;Ljava/lang/Object;)V
    .locals 0

    invoke-direct {p0, p1}, Lcom/app/gamebooster/turbomodule/webview/NativeWebViewModule;->takePending(Ljava/lang/String;)LS61;

    move-result-object p1

    if-eqz p1, :cond_0

    iget-object p1, p1, LS61;->b:Lcom/facebook/react/bridge/Promise;

    if-eqz p1, :cond_0

    invoke-interface {p1, p2}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    :cond_0
    return-void
.end method

.method public static safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Landroid/app/Activity;Landroid/content/Intent;)V
    .locals 1
    .param p0, "p0"    # Landroid/app/Activity;
    .param p1, "p1"    # Landroid/content/Intent;

    const-string v0, "SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V"

    invoke-static {v0}, Lcom/safedk/android/utils/Logger;->d(Ljava/lang/String;)I

    if-nez p1, :cond_0

    return-void

    :cond_0
    const-string v0, "com.facebook.react"

    invoke-static {p1, v0}, Lcom/safedk/android/analytics/brandsafety/BrandSafetyUtils;->detectAdClick(Landroid/content/Intent;Ljava/lang/String;)V

    invoke-virtual {p0, p1}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    return-void
.end method

.method private final settleHostDestroyed()V
    .locals 5

    const/4 v0, 0x0

    const/4 v1, 0x1

    invoke-static {p0, v0, v1, v0}, Lcom/app/gamebooster/turbomodule/webview/NativeWebViewModule;->takePending$default(Lcom/app/gamebooster/turbomodule/webview/NativeWebViewModule;Ljava/lang/String;ILjava/lang/Object;)LS61;

    move-result-object v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-object v0, v0, LS61;->b:Lcom/facebook/react/bridge/Promise;

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v1

    const-string v2, "createMap(...)"

    const-string v3, "code"

    const-string v4, "WEBVIEW_HOST_DESTROYED"

    invoke-static {v1, v2, v3, v4}, Lt92;->g(Lcom/facebook/react/bridge/WritableMap;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v2

    const-string v3, "message"

    const-string v4, "The host was destroyed while the web view was presented."

    invoke-interface {v2, v3, v4}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string v3, "error"

    invoke-interface {v1, v3, v2}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    invoke-interface {v0, v1}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void
.end method

.method private final takePending(Ljava/lang/String;)LS61;
    .locals 4

    iget-object v0, p0, Lcom/app/gamebooster/turbomodule/webview/NativeWebViewModule;->pendingLock:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lcom/app/gamebooster/turbomodule/webview/NativeWebViewModule;->pendingPresentation:LS61;

    const/4 v2, 0x0

    if-nez v1, :cond_0

    :goto_0
    move-object v1, v2

    goto :goto_1

    :cond_0
    if-eqz p1, :cond_1

    iget-object v3, v1, LS61;->a:Ljava/lang/String;

    invoke-static {v3, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_1

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_1
    iput-object v2, p0, Lcom/app/gamebooster/turbomodule/webview/NativeWebViewModule;->pendingPresentation:LS61;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_1
    monitor-exit v0

    return-object v1

    :goto_2
    monitor-exit v0

    throw p1
.end method

.method public static synthetic takePending$default(Lcom/app/gamebooster/turbomodule/webview/NativeWebViewModule;Ljava/lang/String;ILjava/lang/Object;)LS61;
    .locals 0

    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    const/4 p1, 0x0

    :cond_0
    invoke-direct {p0, p1}, Lcom/app/gamebooster/turbomodule/webview/NativeWebViewModule;->takePending(Ljava/lang/String;)LS61;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public closeWebView(Ljava/lang/String;)V
    .locals 2

    const-string v0, "instanceId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, LT72;

    const/16 v1, 0x1d

    invoke-direct {v0, v1}, LT72;-><init>(I)V

    const-string v1, "close"

    invoke-static {p1, v1, v0}, LKr2;->a(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V

    return-void
.end method

.method public final dispatchError$app_productionRelease(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V
    .locals 4

    const-string v0, "instanceId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "url"

    invoke-static {p2, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "description"

    invoke-static {p4, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v3

    invoke-interface {v3, v0, p1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {v3, v1, p2}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string p1, "code"

    invoke-interface {v3, p1, p3}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    invoke-interface {v3, v2, p4}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {p0, v3}, Lcom/app/gamebooster/turbomodule/NativeWebViewSpec;->emitOnWebViewError(Lcom/facebook/react/bridge/ReadableMap;)V

    return-void
.end method

.method public final dispatchFailure$app_productionRelease(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 3

    const-string v0, "instanceId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "errorCode"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "errorMessage"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v1, "createMap(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v1

    const-string v2, "code"

    invoke-interface {v1, v2, p2}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string p2, "message"

    invoke-interface {v1, p2, p3}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string p2, "error"

    invoke-interface {v0, p2, v1}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    invoke-direct {p0, p1, v0}, Lcom/app/gamebooster/turbomodule/webview/NativeWebViewModule;->resolvePending(Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method public final dispatchMessage$app_productionRelease(Ljava/lang/String;Ljava/lang/String;)V
    .locals 3

    const-string v0, "instanceId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "body"

    invoke-static {p2, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v2

    invoke-interface {v2, v0, p1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {v2, v1, p2}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {p0, v2}, Lcom/app/gamebooster/turbomodule/NativeWebViewSpec;->emitOnWebViewMessage(Lcom/facebook/react/bridge/ReadableMap;)V

    return-void
.end method

.method public final dispatchNavigation$app_productionRelease(Ljava/lang/String;Ljava/lang/String;ZZ)V
    .locals 3

    const-string v0, "instanceId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "url"

    invoke-static {p2, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v2

    invoke-interface {v2, v0, p1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {v2, v1, p2}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string p1, "loading"

    invoke-interface {v2, p1, p3}, Lcom/facebook/react/bridge/WritableMap;->putBoolean(Ljava/lang/String;Z)V

    const-string p1, "canGoBack"

    invoke-interface {v2, p1, p4}, Lcom/facebook/react/bridge/WritableMap;->putBoolean(Ljava/lang/String;Z)V

    invoke-virtual {p0, v2}, Lcom/app/gamebooster/turbomodule/NativeWebViewSpec;->emitOnWebViewNavigation(Lcom/facebook/react/bridge/ReadableMap;)V

    return-void
.end method

.method public final dispatchOutcome$app_productionRelease(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V
    .locals 7

    const-string v0, "instanceId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "reason"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "url"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "matchedPattern"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v6

    const-string v0, "createMap(...)"

    invoke-static {v6, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v1, p2

    move-object v2, p3

    move-object v3, p4

    move-wide v4, p5

    invoke-static/range {v1 .. v6}, Lcom/app/gamebooster/turbomodule/webview/NativeWebViewModule;->dispatchOutcome$lambda$8(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLcom/facebook/react/bridge/WritableMap;)LTi2;

    invoke-direct {p0, p1, v6}, Lcom/app/gamebooster/turbomodule/webview/NativeWebViewModule;->resolvePending(Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method public invalidate()V
    .locals 2

    invoke-direct {p0}, Lcom/app/gamebooster/turbomodule/webview/NativeWebViewModule;->settleHostDestroyed()V

    invoke-virtual {p0}, Lcom/facebook/react/bridge/BaseJavaModule;->getReactApplicationContext()Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object v0

    iget-object v1, p0, Lcom/app/gamebooster/turbomodule/webview/NativeWebViewModule;->lifecycleEventListener:Lcom/facebook/react/bridge/LifecycleEventListener;

    invoke-virtual {v0, v1}, Lcom/facebook/react/bridge/ReactContext;->removeLifecycleEventListener(Lcom/facebook/react/bridge/LifecycleEventListener;)V

    sget-object v0, LNr2;->a:Ljava/lang/ref/WeakReference;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/app/gamebooster/turbomodule/webview/NativeWebViewModule;

    goto :goto_0

    :cond_0
    move-object v0, v1

    :goto_0
    if-ne v0, p0, :cond_1

    sput-object v1, LNr2;->a:Ljava/lang/ref/WeakReference;

    :cond_1
    invoke-super {p0}, Lcom/facebook/react/bridge/BaseJavaModule;->invalidate()V

    return-void
.end method

.method public openWebView(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V
    .locals 30

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    const-string v0, "options"

    invoke-static {v2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "promise"

    invoke-static {v3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v4, Ljs2;

    const-string v0, "instanceId"

    invoke-interface {v2, v0}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v5, ""

    if-nez v0, :cond_0

    move-object v6, v5

    goto :goto_0

    :cond_0
    move-object v6, v0

    :goto_0
    const-string v0, "url"

    invoke-interface {v2, v0}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_1

    move-object v7, v5

    goto :goto_1

    :cond_1
    move-object v7, v0

    :goto_1
    const-string v0, "headersJson"

    invoke-interface {v2, v0}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_2

    move-object v0, v5

    :cond_2
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v8

    sget-object v9, Lt00;->a:Lt00;

    if-nez v8, :cond_3

    goto :goto_4

    :cond_3
    :try_start_0
    new-instance v8, Lorg/json/JSONObject;

    invoke-direct {v8, v0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    invoke-virtual {v8}, Lorg/json/JSONObject;->keys()Ljava/util/Iterator;

    move-result-object v0

    const-string v10, "keys(...)"

    invoke-static {v0, v10}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0}, LuQ1;->f0(Ljava/util/Iterator;)LpQ1;

    move-result-object v0

    new-instance v10, LK7;

    const/4 v11, 0x1

    invoke-direct {v10, v8, v11}, LK7;-><init>(Lorg/json/JSONObject;I)V

    invoke-static {v0, v10}, LuQ1;->p0(LpQ1;Lkotlin/jvm/functions/Function1;)LU70;

    move-result-object v0

    invoke-static {v0}, LfW0;->s0(LpQ1;)Ljava/util/Map;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception v0

    invoke-static {v0}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v0

    :goto_2
    instance-of v8, v0, LiI1;

    if-eqz v8, :cond_4

    goto :goto_3

    :cond_4
    move-object v9, v0

    :goto_3
    check-cast v9, Ljava/util/Map;

    :goto_4
    const-string v0, "backgroundColor"

    invoke-interface {v2, v0}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_5

    move-object v8, v5

    goto :goto_5

    :cond_5
    move-object v8, v0

    :goto_5
    const-string v0, "showCloseButton"

    invoke-interface {v2, v0}, Lcom/facebook/react/bridge/ReadableMap;->getBoolean(Ljava/lang/String;)Z

    move-result v0

    const-string v10, "closeButtonPosition"

    invoke-interface {v2, v10}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    if-nez v10, :cond_6

    move-object v10, v5

    :cond_6
    const-string v11, "showLoadingIndicator"

    invoke-interface {v2, v11}, Lcom/facebook/react/bridge/ReadableMap;->getBoolean(Ljava/lang/String;)Z

    move-result v11

    const-string v12, "loadingIndicatorColor"

    invoke-interface {v2, v12}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v12

    if-nez v12, :cond_7

    move-object v12, v5

    :cond_7
    const-string v13, "javaScriptEnabled"

    invoke-interface {v2, v13}, Lcom/facebook/react/bridge/ReadableMap;->getBoolean(Ljava/lang/String;)Z

    move-result v13

    const-string v14, "domStorageEnabled"

    invoke-interface {v2, v14}, Lcom/facebook/react/bridge/ReadableMap;->getBoolean(Ljava/lang/String;)Z

    move-result v14

    const-string v15, "cacheEnabled"

    invoke-interface {v2, v15}, Lcom/facebook/react/bridge/ReadableMap;->getBoolean(Ljava/lang/String;)Z

    move-result v15

    move/from16 v16, v0

    const-string v0, "incognito"

    invoke-interface {v2, v0}, Lcom/facebook/react/bridge/ReadableMap;->getBoolean(Ljava/lang/String;)Z

    move-result v0

    move/from16 v17, v0

    const-string v0, "sharedCookiesEnabled"

    invoke-interface {v2, v0}, Lcom/facebook/react/bridge/ReadableMap;->getBoolean(Ljava/lang/String;)Z

    move-result v0

    move/from16 v18, v0

    const-string v0, "androidBackGoesBack"

    invoke-interface {v2, v0}, Lcom/facebook/react/bridge/ReadableMap;->getBoolean(Ljava/lang/String;)Z

    move-result v0

    move/from16 v19, v0

    const-string v0, "closeOnUrlPatterns"

    invoke-static {v2, v0}, Lis2;->b(Lcom/facebook/react/bridge/ReadableMap;Ljava/lang/String;)Ljava/util/List;

    move-result-object v0

    move-object/from16 v20, v0

    const-string v0, "blockedUrlPatterns"

    invoke-static {v2, v0}, Lis2;->b(Lcom/facebook/react/bridge/ReadableMap;Ljava/lang/String;)Ljava/util/List;

    move-result-object v0

    move-object/from16 v21, v0

    const-string v0, "externalUrlPatterns"

    invoke-static {v2, v0}, Lis2;->b(Lcom/facebook/react/bridge/ReadableMap;Ljava/lang/String;)Ljava/util/List;

    move-result-object v0

    move-object/from16 v22, v0

    const-string v0, "singleLoadUrlPatterns"

    invoke-static {v2, v0}, Lis2;->b(Lcom/facebook/react/bridge/ReadableMap;Ljava/lang/String;)Ljava/util/List;

    move-result-object v0

    move-object/from16 v23, v0

    const-string v0, "clearHistoryAfterFirstNonSingleLoad"

    invoke-interface {v2, v0}, Lcom/facebook/react/bridge/ReadableMap;->getBoolean(Ljava/lang/String;)Z

    move-result v0

    move/from16 v24, v0

    const-string v0, "messageHandlerName"

    invoke-interface {v2, v0}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_8

    goto :goto_6

    :cond_8
    move-object v5, v0

    :goto_6
    const-string v0, "messageAllowedOrigins"

    invoke-static {v2, v0}, Lis2;->b(Lcom/facebook/react/bridge/ReadableMap;Ljava/lang/String;)Ljava/util/List;

    move-result-object v25

    const-string v0, "initialLoadTimeoutMs"

    move-object/from16 v26, v4

    move-object/from16 v27, v5

    invoke-interface {v2, v0}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v4

    double-to-long v4, v4

    move-wide/from16 v28, v4

    move-object v5, v6

    move-object v6, v7

    move-object v7, v9

    move/from16 v9, v16

    move/from16 v16, v17

    move/from16 v17, v18

    move/from16 v18, v19

    move-object/from16 v19, v20

    move-object/from16 v20, v21

    move-object/from16 v21, v22

    move-object/from16 v22, v23

    move/from16 v23, v24

    move-object/from16 v4, v26

    move-object/from16 v24, v27

    move-wide/from16 v26, v28

    invoke-direct/range {v4 .. v27}, Ljs2;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;ZLjava/lang/String;ZLjava/lang/String;ZZZZZZLjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;ZLjava/lang/String;Ljava/util/List;J)V

    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v0

    const-string v2, "error"

    const-string v6, "createMap(...)"

    const-string v7, "message"

    const-string v8, "code"

    if-nez v0, :cond_9

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v4, "WEBVIEW_INVALID_URL"

    invoke-static {v0, v6, v8, v4}, Lt92;->g(Lcom/facebook/react/bridge/WritableMap;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v4

    const-string v5, "The web view URL is empty."

    invoke-interface {v4, v7, v5}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {v0, v2, v4}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    invoke-interface {v3, v0}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void

    :cond_9
    invoke-virtual {v1}, Lcom/facebook/react/bridge/BaseJavaModule;->getReactApplicationContext()Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object v0

    invoke-virtual {v0}, Lcom/facebook/react/bridge/ReactContext;->getCurrentActivity()Landroid/app/Activity;

    move-result-object v0

    if-nez v0, :cond_a

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v4, "WEBVIEW_NO_ACTIVITY"

    invoke-static {v0, v6, v8, v4}, Lt92;->g(Lcom/facebook/react/bridge/WritableMap;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v4

    const-string v5, "Cannot open the web view because there is no current activity."

    invoke-interface {v4, v7, v5}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {v0, v2, v4}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    invoke-interface {v3, v0}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void

    :cond_a
    invoke-direct {v1, v5, v3}, Lcom/app/gamebooster/turbomodule/webview/NativeWebViewModule;->reservePending(Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)Z

    move-result v5

    if-nez v5, :cond_b

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v4, "WEBVIEW_ALREADY_PRESENTED"

    invoke-static {v0, v6, v8, v4}, Lt92;->g(Lcom/facebook/react/bridge/WritableMap;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v4

    const-string v5, "A native web view is already presented."

    invoke-interface {v4, v7, v5}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {v0, v2, v4}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    invoke-interface {v3, v0}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void

    :cond_b
    :try_start_1
    sget v3, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->o:I

    invoke-static {v0, v4}, LDr2;->c(Landroid/app/Activity;Ljs2;)Landroid/content/Intent;

    move-result-object v3

    invoke-static {v0, v3}, Lcom/app/gamebooster/turbomodule/webview/NativeWebViewModule;->safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Landroid/app/Activity;Landroid/content/Intent;)V

    sget-object v0, LTi2;->a:LTi2;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_7

    :catchall_1
    move-exception v0

    invoke-static {v0}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v0

    :goto_7
    invoke-static {v0}, LjI1;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object v0

    if-eqz v0, :cond_d

    const-string v3, "NativeWebView"

    const-string v5, "Failed to present the web view"

    invoke-static {v3, v5, v0}, Lio/sentry/android/core/S;->A(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    iget-object v3, v4, Ljs2;->a:Ljava/lang/String;

    invoke-direct {v1, v3}, Lcom/app/gamebooster/turbomodule/webview/NativeWebViewModule;->takePending(Ljava/lang/String;)LS61;

    move-result-object v3

    if-eqz v3, :cond_d

    iget-object v3, v3, LS61;->b:Lcom/facebook/react/bridge/Promise;

    if-eqz v3, :cond_d

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_c

    const-string v0, "Failed to present the web view."

    :cond_c
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v4

    const-string v5, "WEBVIEW_PRESENTATION_FAILED"

    invoke-static {v4, v6, v8, v5}, Lt92;->g(Lcom/facebook/react/bridge/WritableMap;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v5

    invoke-interface {v5, v7, v0}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {v4, v2, v5}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    invoke-interface {v3, v4}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    :cond_d
    return-void
.end method

.method public postMessageToWebView(Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    const-string v0, "instanceId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "json"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lkr0;

    const/4 v1, 0x1

    invoke-direct {v0, p2, v1}, Lkr0;-><init>(Ljava/lang/String;I)V

    const-string p2, "postMessage"

    invoke-static {p1, p2, v0}, LKr2;->a(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V

    return-void
.end method

.method public prewarmWebView()V
    .locals 3

    sget-object v0, Lcom/app/gamebooster/turbomodule/webview/NativeWebViewModule;->prewarmed:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x0

    const/4 v2, 0x1

    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    new-instance v0, LoV0;

    const/16 v1, 0xa

    invoke-direct {v0, p0, v1}, LoV0;-><init>(Ljava/lang/Object;I)V

    invoke-static {v0}, Lcom/facebook/react/bridge/UiThreadUtil;->runOnUiThread(Ljava/lang/Runnable;)Z

    return-void
.end method
