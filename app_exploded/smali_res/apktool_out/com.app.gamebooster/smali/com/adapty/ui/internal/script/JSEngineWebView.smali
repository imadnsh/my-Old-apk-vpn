.class public final Lcom/adapty/ui/internal/script/JSEngineWebView;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/adapty/ui/internal/script/JSEngine;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000o\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0004\n\u0002\u0010\u0000\n\u0002\u0008\u0005\n\u0002\u0010\u000b\n\u0002\u0008\u0005\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0005*\u0001\u001e\u0008\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0013\u0010\u000b\u001a\u00020\nH\u0097@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u001b\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0011\u001a\u00020\rH\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u0013\u0010\u0010J#\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0012H\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u001b\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020\rH\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u0019\u0010\u0010J\u001d\u0010\u001a\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0014\u001a\u00020\rH\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u001a\u0010\u0010J\u0013\u0010\u001b\u001a\u00020\nH\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u001b\u0010\u000cJ\r\u0010\u001c\u001a\u00020\n\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0002\u00a2\u0006\u0004\u0008\u001f\u0010 J\u0013\u0010!\u001a\u00020\nH\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008!\u0010\u000cJ\u0013\u0010\"\u001a\u00020\nH\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\"\u0010\u000cJ\u000f\u0010#\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008#\u0010\u001dJ\u001b\u0010$\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008$\u0010\u0010J\u0019\u0010&\u001a\u00020\r2\u0008\u0010%\u001a\u0004\u0018\u00010\rH\u0002\u00a2\u0006\u0004\u0008&\u0010\'R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010(R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010)R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0007\u0010*R\u0018\u0010,\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008,\u0010-R\u0018\u0010/\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008/\u00100R\u0014\u00102\u001a\u0002018\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00082\u00103R=\u00106\u001a\u001a\u0008\u0001\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\n05\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u0001048\u0006@\u0006X\u0086\u000e\u00f8\u0001\u0000\u00a2\u0006\u0012\n\u0004\u00086\u00107\u001a\u0004\u00088\u00109\"\u0004\u0008:\u0010;R\u001c\u0010=\u001a\u0008\u0012\u0004\u0012\u00020\n0<8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008=\u0010>R\u0014\u0010?\u001a\u00020\r8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008?\u0010@\u0082\u0002\u0004\n\u0002\u0008\u0019\u00a8\u0006A"
    }
    d2 = {
        "Lcom/adapty/ui/internal/script/JSEngineWebView;",
        "Lcom/adapty/ui/internal/script/JSEngine;",
        "Landroid/content/Context;",
        "context",
        "Lcom/adapty/ui/internal/script/JSActionBridge;",
        "jsActionBridge",
        "LTi0;",
        "gson",
        "<init>",
        "(Landroid/content/Context;Lcom/adapty/ui/internal/script/JSActionBridge;LTi0;)V",
        "LTi2;",
        "initialize",
        "(LyF;)Ljava/lang/Object;",
        "",
        "script",
        "loadScript",
        "(Ljava/lang/String;LyF;)Ljava/lang/Object;",
        "jsExpr",
        "",
        "execute",
        "name",
        "value",
        "put",
        "(Ljava/lang/String;Ljava/lang/Object;LyF;)Ljava/lang/Object;",
        "",
        "has",
        "get",
        "reset",
        "close",
        "()V",
        "com/adapty/ui/internal/script/JSEngineWebView$createWebViewClient$1",
        "createWebViewClient",
        "()Lcom/adapty/ui/internal/script/JSEngineWebView$createWebViewClient$1;",
        "reinitialize",
        "awaitPageLoaded",
        "startPollLoop",
        "evaluateJavascriptSuspend",
        "raw",
        "stripJsResult",
        "(Ljava/lang/String;)Ljava/lang/String;",
        "Landroid/content/Context;",
        "Lcom/adapty/ui/internal/script/JSActionBridge;",
        "LTi0;",
        "Landroid/webkit/WebView;",
        "webView",
        "Landroid/webkit/WebView;",
        "LZA0;",
        "pollJob",
        "LZA0;",
        "LSG;",
        "bgScope",
        "LSG;",
        "Lkotlin/Function1;",
        "LyF;",
        "onRendererGone",
        "Lkotlin/jvm/functions/Function1;",
        "getOnRendererGone",
        "()Lkotlin/jvm/functions/Function1;",
        "setOnRendererGone",
        "(Lkotlin/jvm/functions/Function1;)V",
        "LPA;",
        "pageLoaded",
        "LPA;",
        "setupScript",
        "Ljava/lang/String;",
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
.field private final bgScope:LSG;

.field private final context:Landroid/content/Context;

.field private final gson:LTi0;

.field private final jsActionBridge:Lcom/adapty/ui/internal/script/JSActionBridge;

.field private onRendererGone:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation
.end field

.field private volatile pageLoaded:LPA;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LPA;"
        }
    .end annotation
.end field

.field private pollJob:LZA0;

.field private final setupScript:Ljava/lang/String;

.field private webView:Landroid/webkit/WebView;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/adapty/ui/internal/script/JSActionBridge;LTi0;)V
    .locals 1

    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "jsActionBridge"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "gson"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/ui/internal/script/JSEngineWebView;->context:Landroid/content/Context;

    iput-object p2, p0, Lcom/adapty/ui/internal/script/JSEngineWebView;->jsActionBridge:Lcom/adapty/ui/internal/script/JSActionBridge;

    iput-object p3, p0, Lcom/adapty/ui/internal/script/JSEngineWebView;->gson:LTi0;

    sget-object p1, LJU;->a:LAP;

    invoke-static {}, LYI;->b()Lk32;

    move-result-object p2

    invoke-virtual {p1, p2}, Lr0;->plus(LHG;)LHG;

    move-result-object p1

    invoke-static {p1}, LZI;->b(LHG;)LuF;

    move-result-object p1

    iput-object p1, p0, Lcom/adapty/ui/internal/script/JSEngineWebView;->bgScope:LSG;

    invoke-static {}, LC90;->a()LQA;

    move-result-object p1

    iput-object p1, p0, Lcom/adapty/ui/internal/script/JSEngineWebView;->pageLoaded:LPA;

    const-string p1, "// Make sure these are global bindings (use var)\nvar __adaptyScriptOk = true;\nvar __adaptyLastScriptError = null;\nwindow.addEventListener(\'error\', function (e) {\n  window.__adaptyLastScriptError = (e && e.message) ? e.message : \'unknown error\';\n});\nvar __rpcQueue = [];\nfunction postToHost(rpc) {\n  try {\n    var msg = (typeof rpc === \'string\') ? rpc : JSON.stringify(rpc);\n    __rpcQueue.push(msg);\n  } catch (e) {\n    __rpcQueue.push(JSON.stringify({ method: \"logMessageFromJS\", params: [\"postToHost error: \" + e.toString(), \"ERROR\"] }));\n  }\n}\nfunction __dequeueRpc() {\n  if (__rpcQueue.length > 0) {\n    var m = __rpcQueue.shift();\n    return m;\n  }\n  return null;\n}\n\nvar _pendingPromises = {};\nvar _promiseIdCounter = 0;\n\nfunction _resolveJsPromise(promiseId, result, error) {\n  var p = _pendingPromises[promiseId];\n  if (!p) return;\n  try {\n    if (error) p.reject(new Error(error));\n    else p.resolve(result);\n  } catch(e) {\n    postToHost({ method: \"logMessageFromJS\", params: [\"_resolveJsPromise error: \" + e.toString(), \"ERROR\"] });\n  }\n  delete _pendingPromises[promiseId];\n}\n\nfunction logMessageFromJS(message, level) {\n  postToHost({ method: \'logMessageFromJS\', params: [message, level] });\n}\n"

    iput-object p1, p0, Lcom/adapty/ui/internal/script/JSEngineWebView;->setupScript:Ljava/lang/String;

    return-void
.end method

.method public static final synthetic access$awaitPageLoaded(Lcom/adapty/ui/internal/script/JSEngineWebView;LyF;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Lcom/adapty/ui/internal/script/JSEngineWebView;->awaitPageLoaded(LyF;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$createWebViewClient(Lcom/adapty/ui/internal/script/JSEngineWebView;)Lcom/adapty/ui/internal/script/JSEngineWebView$createWebViewClient$1;
    .locals 0

    invoke-direct {p0}, Lcom/adapty/ui/internal/script/JSEngineWebView;->createWebViewClient()Lcom/adapty/ui/internal/script/JSEngineWebView$createWebViewClient$1;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$evaluateJavascriptSuspend(Lcom/adapty/ui/internal/script/JSEngineWebView;Ljava/lang/String;LyF;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1, p2}, Lcom/adapty/ui/internal/script/JSEngineWebView;->evaluateJavascriptSuspend(Ljava/lang/String;LyF;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$getBgScope$p(Lcom/adapty/ui/internal/script/JSEngineWebView;)LSG;
    .locals 0

    iget-object p0, p0, Lcom/adapty/ui/internal/script/JSEngineWebView;->bgScope:LSG;

    return-object p0
.end method

.method public static final synthetic access$getContext$p(Lcom/adapty/ui/internal/script/JSEngineWebView;)Landroid/content/Context;
    .locals 0

    iget-object p0, p0, Lcom/adapty/ui/internal/script/JSEngineWebView;->context:Landroid/content/Context;

    return-object p0
.end method

.method public static final synthetic access$getGson$p(Lcom/adapty/ui/internal/script/JSEngineWebView;)LTi0;
    .locals 0

    iget-object p0, p0, Lcom/adapty/ui/internal/script/JSEngineWebView;->gson:LTi0;

    return-object p0
.end method

.method public static final synthetic access$getJsActionBridge$p(Lcom/adapty/ui/internal/script/JSEngineWebView;)Lcom/adapty/ui/internal/script/JSActionBridge;
    .locals 0

    iget-object p0, p0, Lcom/adapty/ui/internal/script/JSEngineWebView;->jsActionBridge:Lcom/adapty/ui/internal/script/JSActionBridge;

    return-object p0
.end method

.method public static final synthetic access$getPageLoaded$p(Lcom/adapty/ui/internal/script/JSEngineWebView;)LPA;
    .locals 0

    iget-object p0, p0, Lcom/adapty/ui/internal/script/JSEngineWebView;->pageLoaded:LPA;

    return-object p0
.end method

.method public static final synthetic access$getSetupScript$p(Lcom/adapty/ui/internal/script/JSEngineWebView;)Ljava/lang/String;
    .locals 0

    iget-object p0, p0, Lcom/adapty/ui/internal/script/JSEngineWebView;->setupScript:Ljava/lang/String;

    return-object p0
.end method

.method public static final synthetic access$getWebView$p(Lcom/adapty/ui/internal/script/JSEngineWebView;)Landroid/webkit/WebView;
    .locals 0

    iget-object p0, p0, Lcom/adapty/ui/internal/script/JSEngineWebView;->webView:Landroid/webkit/WebView;

    return-object p0
.end method

.method public static final synthetic access$reinitialize(Lcom/adapty/ui/internal/script/JSEngineWebView;LyF;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Lcom/adapty/ui/internal/script/JSEngineWebView;->reinitialize(LyF;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$setPageLoaded$p(Lcom/adapty/ui/internal/script/JSEngineWebView;LPA;)V
    .locals 0

    iput-object p1, p0, Lcom/adapty/ui/internal/script/JSEngineWebView;->pageLoaded:LPA;

    return-void
.end method

.method public static final synthetic access$setWebView$p(Lcom/adapty/ui/internal/script/JSEngineWebView;Landroid/webkit/WebView;)V
    .locals 0

    iput-object p1, p0, Lcom/adapty/ui/internal/script/JSEngineWebView;->webView:Landroid/webkit/WebView;

    return-void
.end method

.method public static final synthetic access$stripJsResult(Lcom/adapty/ui/internal/script/JSEngineWebView;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    invoke-direct {p0, p1}, Lcom/adapty/ui/internal/script/JSEngineWebView;->stripJsResult(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method private final awaitPageLoaded(LyF;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p1, Lcom/adapty/ui/internal/script/JSEngineWebView$awaitPageLoaded$1;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Lcom/adapty/ui/internal/script/JSEngineWebView$awaitPageLoaded$1;

    iget v1, v0, Lcom/adapty/ui/internal/script/JSEngineWebView$awaitPageLoaded$1;->label:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/adapty/ui/internal/script/JSEngineWebView$awaitPageLoaded$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/adapty/ui/internal/script/JSEngineWebView$awaitPageLoaded$1;

    invoke-direct {v0, p0, p1}, Lcom/adapty/ui/internal/script/JSEngineWebView$awaitPageLoaded$1;-><init>(Lcom/adapty/ui/internal/script/JSEngineWebView;LyF;)V

    :goto_0
    iget-object p1, v0, Lcom/adapty/ui/internal/script/JSEngineWebView$awaitPageLoaded$1;->result:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lcom/adapty/ui/internal/script/JSEngineWebView$awaitPageLoaded$1;->label:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    new-instance p1, Lcom/adapty/ui/internal/script/JSEngineWebView$awaitPageLoaded$2;

    const/4 v2, 0x0

    invoke-direct {p1, p0, v2}, Lcom/adapty/ui/internal/script/JSEngineWebView$awaitPageLoaded$2;-><init>(Lcom/adapty/ui/internal/script/JSEngineWebView;LyF;)V

    iput v3, v0, Lcom/adapty/ui/internal/script/JSEngineWebView$awaitPageLoaded$1;->label:I

    const-wide/16 v2, 0x3e8

    invoke-static {v2, v3, p1, v0}, LC90;->m0(JLkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_3

    return-object v1

    :cond_3
    :goto_1
    check-cast p1, LTi2;

    if-nez p1, :cond_4

    sget-object p1, Lcom/adapty/utils/AdaptyLogLevel;->WARN:Lcom/adapty/utils/AdaptyLogLevel;

    sget-object v0, Lcom/adapty/ui/internal/script/JSEngineWebView$awaitPageLoaded$3;->INSTANCE:Lcom/adapty/ui/internal/script/JSEngineWebView$awaitPageLoaded$3;

    invoke-static {p1, v0}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    :cond_4
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method private final createWebViewClient()Lcom/adapty/ui/internal/script/JSEngineWebView$createWebViewClient$1;
    .locals 1

    new-instance v0, Lcom/adapty/ui/internal/script/JSEngineWebView$createWebViewClient$1;

    invoke-direct {v0, p0}, Lcom/adapty/ui/internal/script/JSEngineWebView$createWebViewClient$1;-><init>(Lcom/adapty/ui/internal/script/JSEngineWebView;)V

    return-object v0
.end method

.method private final evaluateJavascriptSuspend(Ljava/lang/String;LyF;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    new-instance v0, LaL1;

    invoke-static {p2}, Lbv2;->y(LyF;)LyF;

    move-result-object p2

    invoke-direct {v0, p2}, LaL1;-><init>(LyF;)V

    :try_start_0
    iget-object p2, p0, Lcom/adapty/ui/internal/script/JSEngineWebView;->webView:Landroid/webkit/WebView;

    if-eqz p2, :cond_0

    new-instance v1, Lcom/adapty/ui/internal/script/JSEngineWebView$evaluateJavascriptSuspend$2$1;

    invoke-direct {v1, v0}, Lcom/adapty/ui/internal/script/JSEngineWebView$evaluateJavascriptSuspend$2$1;-><init>(LyF;)V

    invoke-virtual {p2, p1, v1}, Landroid/webkit/WebView;->evaluateJavascript(Ljava/lang/String;Landroid/webkit/ValueCallback;)V

    sget-object p1, LTi2;->a:LTi2;

    goto :goto_0

    :catch_0
    move-exception p1

    goto :goto_1

    :cond_0
    const/4 p1, 0x0

    :goto_0
    if-nez p1, :cond_1

    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "WebView is null"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    invoke-static {p1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object p1

    invoke-virtual {v0, p1}, LaL1;->resumeWith(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :goto_1
    invoke-static {p1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object p1

    invoke-virtual {v0, p1}, LaL1;->resumeWith(Ljava/lang/Object;)V

    :cond_1
    :goto_2
    invoke-virtual {v0}, LaL1;->b()Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    return-object p1
.end method

.method private final reinitialize(LyF;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p1, Lcom/adapty/ui/internal/script/JSEngineWebView$reinitialize$1;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Lcom/adapty/ui/internal/script/JSEngineWebView$reinitialize$1;

    iget v1, v0, Lcom/adapty/ui/internal/script/JSEngineWebView$reinitialize$1;->label:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/adapty/ui/internal/script/JSEngineWebView$reinitialize$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/adapty/ui/internal/script/JSEngineWebView$reinitialize$1;

    invoke-direct {v0, p0, p1}, Lcom/adapty/ui/internal/script/JSEngineWebView$reinitialize$1;-><init>(Lcom/adapty/ui/internal/script/JSEngineWebView;LyF;)V

    :goto_0
    iget-object p1, v0, Lcom/adapty/ui/internal/script/JSEngineWebView$reinitialize$1;->result:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lcom/adapty/ui/internal/script/JSEngineWebView$reinitialize$1;->label:I

    const/4 v3, 0x3

    const/4 v4, 0x2

    const/4 v5, 0x1

    if-eqz v2, :cond_4

    if-eq v2, v5, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v3, :cond_1

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_4

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object v2, v0, Lcom/adapty/ui/internal/script/JSEngineWebView$reinitialize$1;->L$0:Ljava/lang/Object;

    check-cast v2, Lcom/adapty/ui/internal/script/JSEngineWebView;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_2

    :cond_3
    iget-object v2, v0, Lcom/adapty/ui/internal/script/JSEngineWebView$reinitialize$1;->L$0:Ljava/lang/Object;

    check-cast v2, Lcom/adapty/ui/internal/script/JSEngineWebView;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_4
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/adapty/ui/internal/script/JSEngineWebView;->pollJob:LZA0;

    if-eqz p1, :cond_5

    iput-object p0, v0, Lcom/adapty/ui/internal/script/JSEngineWebView$reinitialize$1;->L$0:Ljava/lang/Object;

    iput v5, v0, Lcom/adapty/ui/internal/script/JSEngineWebView$reinitialize$1;->label:I

    invoke-static {p1, v0}, Luh0;->k(LZA0;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_5

    goto :goto_3

    :cond_5
    move-object v2, p0

    :goto_1
    iput-object v2, v0, Lcom/adapty/ui/internal/script/JSEngineWebView$reinitialize$1;->L$0:Ljava/lang/Object;

    iput v4, v0, Lcom/adapty/ui/internal/script/JSEngineWebView$reinitialize$1;->label:I

    invoke-virtual {v2, v0}, Lcom/adapty/ui/internal/script/JSEngineWebView;->initialize(LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_6

    goto :goto_3

    :cond_6
    :goto_2
    iget-object p1, v2, Lcom/adapty/ui/internal/script/JSEngineWebView;->onRendererGone:Lkotlin/jvm/functions/Function1;

    if-eqz p1, :cond_7

    const/4 v2, 0x0

    iput-object v2, v0, Lcom/adapty/ui/internal/script/JSEngineWebView$reinitialize$1;->L$0:Ljava/lang/Object;

    iput v3, v0, Lcom/adapty/ui/internal/script/JSEngineWebView$reinitialize$1;->label:I

    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_7

    :goto_3
    return-object v1

    :cond_7
    :goto_4
    sget-object p1, Lcom/adapty/utils/AdaptyLogLevel;->INFO:Lcom/adapty/utils/AdaptyLogLevel;

    sget-object v0, Lcom/adapty/ui/internal/script/JSEngineWebView$reinitialize$2;->INSTANCE:Lcom/adapty/ui/internal/script/JSEngineWebView$reinitialize$2;

    invoke-static {p1, v0}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method private final startPollLoop()V
    .locals 4

    iget-object v0, p0, Lcom/adapty/ui/internal/script/JSEngineWebView;->pollJob:LZA0;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-interface {v0, v1}, LZA0;->c(Ljava/util/concurrent/CancellationException;)V

    :cond_0
    iget-object v0, p0, Lcom/adapty/ui/internal/script/JSEngineWebView;->bgScope:LSG;

    new-instance v2, Lcom/adapty/ui/internal/script/JSEngineWebView$startPollLoop$1;

    invoke-direct {v2, p0, v1}, Lcom/adapty/ui/internal/script/JSEngineWebView$startPollLoop$1;-><init>(Lcom/adapty/ui/internal/script/JSEngineWebView;LyF;)V

    const/4 v3, 0x3

    invoke-static {v0, v1, v1, v2, v3}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    move-result-object v0

    iput-object v0, p0, Lcom/adapty/ui/internal/script/JSEngineWebView;->pollJob:LZA0;

    return-void
.end method

.method private final stripJsResult(Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    if-nez p1, :cond_0

    const-string p1, "null"

    return-object p1

    :cond_0
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v0

    const/4 v1, 0x2

    if-lt v0, v1, :cond_2

    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    move-result v0

    if-eqz v0, :cond_1

    const/4 v0, 0x0

    invoke-interface {p1, v0}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v0

    const/16 v1, 0x22

    if-ne v0, v1, :cond_2

    invoke-static {p1}, Lx12;->L0(Ljava/lang/CharSequence;)C

    move-result v0

    if-ne v0, v1, :cond_2

    :try_start_0
    iget-object v0, p0, Lcom/adapty/ui/internal/script/JSEngineWebView;->gson:LTi0;

    const-class v1, Ljava/lang/String;

    invoke-virtual {v0, p1, v1}, LTi0;->d(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    const-string v1, "{\n                gson.f\u2026class.java)\n            }"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Ljava/lang/String;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object v0

    :catch_0
    move-exception v0

    sget-object v1, Lcom/adapty/utils/AdaptyLogLevel;->WARN:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance v2, Lcom/adapty/ui/internal/script/JSEngineWebView$stripJsResult$1;

    invoke-direct {v2, v0}, Lcom/adapty/ui/internal/script/JSEngineWebView$stripJsResult$1;-><init>(Ljava/lang/Exception;)V

    invoke-static {v1, v2}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    return-object p1

    :cond_1
    new-instance p1, Ljava/util/NoSuchElementException;

    const-string v0, "Char sequence is empty."

    invoke-direct {p1, v0}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    return-object p1
.end method


# virtual methods
.method public final close()V
    .locals 3

    iget-object v0, p0, Lcom/adapty/ui/internal/script/JSEngineWebView;->pollJob:LZA0;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-interface {v0, v1}, LZA0;->c(Ljava/util/concurrent/CancellationException;)V

    :cond_0
    iget-object v0, p0, Lcom/adapty/ui/internal/script/JSEngineWebView;->bgScope:LSG;

    invoke-static {v0, v1}, LZI;->k(LSG;Ljava/util/concurrent/CancellationException;)V

    sget-object v0, LJU;->a:LAP;

    sget-object v0, LlV0;->a:Lqj0;

    new-instance v2, Lcom/adapty/ui/internal/script/JSEngineWebView$close$1;

    invoke-direct {v2, p0, v1}, Lcom/adapty/ui/internal/script/JSEngineWebView$close$1;-><init>(Lcom/adapty/ui/internal/script/JSEngineWebView;LyF;)V

    invoke-static {v0, v2}, Lth0;->T(LHG;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;

    return-void
.end method

.method public execute(Ljava/lang/String;LyF;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p2, Lcom/adapty/ui/internal/script/JSEngineWebView$execute$1;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lcom/adapty/ui/internal/script/JSEngineWebView$execute$1;

    iget v1, v0, Lcom/adapty/ui/internal/script/JSEngineWebView$execute$1;->label:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/adapty/ui/internal/script/JSEngineWebView$execute$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/adapty/ui/internal/script/JSEngineWebView$execute$1;

    invoke-direct {v0, p0, p2}, Lcom/adapty/ui/internal/script/JSEngineWebView$execute$1;-><init>(Lcom/adapty/ui/internal/script/JSEngineWebView;LyF;)V

    :goto_0
    iget-object p2, v0, Lcom/adapty/ui/internal/script/JSEngineWebView$execute$1;->result:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lcom/adapty/ui/internal/script/JSEngineWebView$execute$1;->label:I

    const/4 v3, 0x1

    const/4 v4, 0x0

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p1, v0, Lcom/adapty/ui/internal/script/JSEngineWebView$execute$1;->L$1:Ljava/lang/Object;

    check-cast p1, Ljava/lang/String;

    iget-object v0, v0, Lcom/adapty/ui/internal/script/JSEngineWebView$execute$1;->L$0:Ljava/lang/Object;

    check-cast v0, Lcom/adapty/ui/internal/script/JSEngineWebView;

    :try_start_0
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception p2

    goto :goto_3

    :catch_1
    move-exception p1

    goto :goto_4

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p2, p0, Lcom/adapty/ui/internal/script/JSEngineWebView;->gson:LTi0;

    invoke-virtual {p2, p1}, LTi0;->j(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p2

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v5, "\n            (function() {\n              function safeStringify(v) {\n                try { return JSON.stringify(v) ?? \"null\"; }\n                catch(e) { return JSON.stringify({ \"__adapty_js_error__\": e.toString() }); }\n              }\n              try {\n                const result = (0, eval)("

    invoke-direct {v2, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, ");\n                return safeStringify(result);\n              } catch (e) {\n                return safeStringify({ \"__adapty_js_error__\": e.toString() });\n              }\n            })();\n        "

    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-static {p2}, Ly12;->e0(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    :try_start_1
    sget-object v2, LJU;->a:LAP;

    sget-object v2, LlV0;->a:Lqj0;

    new-instance v5, Lcom/adapty/ui/internal/script/JSEngineWebView$execute$raw$1;

    invoke-direct {v5, p0, p2, v4}, Lcom/adapty/ui/internal/script/JSEngineWebView$execute$raw$1;-><init>(Lcom/adapty/ui/internal/script/JSEngineWebView;Ljava/lang/String;LyF;)V

    iput-object p0, v0, Lcom/adapty/ui/internal/script/JSEngineWebView$execute$1;->L$0:Ljava/lang/Object;

    iput-object p1, v0, Lcom/adapty/ui/internal/script/JSEngineWebView$execute$1;->L$1:Ljava/lang/Object;

    iput v3, v0, Lcom/adapty/ui/internal/script/JSEngineWebView$execute$1;->label:I

    invoke-static {v2, v5, v0}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_3

    return-object v1

    :cond_3
    move-object v0, p0

    :goto_1
    check-cast p2, Ljava/lang/String;

    invoke-direct {v0, p2}, Lcom/adapty/ui/internal/script/JSEngineWebView;->stripJsResult(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    const-string v1, "null"

    invoke-static {p2, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result v1

    if-nez v1, :cond_4

    goto :goto_2

    :cond_4
    iget-object v0, v0, Lcom/adapty/ui/internal/script/JSEngineWebView;->gson:LTi0;

    const-class v1, Ljava/lang/Object;

    invoke-virtual {v0, p2, v1}, LTi0;->d(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    return-object p1

    :cond_5
    :goto_2
    return-object v4

    :goto_3
    sget-object v0, Lcom/adapty/utils/AdaptyLogLevel;->ERROR:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance v1, Lcom/adapty/ui/internal/script/JSEngineWebView$execute$2;

    invoke-direct {v1, p1, p2}, Lcom/adapty/ui/internal/script/JSEngineWebView$execute$2;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    invoke-static {v0, v1}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    return-object v4

    :goto_4
    throw p1
.end method

.method public get(Ljava/lang/String;LyF;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p2, Lcom/adapty/ui/internal/script/JSEngineWebView$get$1;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lcom/adapty/ui/internal/script/JSEngineWebView$get$1;

    iget v1, v0, Lcom/adapty/ui/internal/script/JSEngineWebView$get$1;->label:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/adapty/ui/internal/script/JSEngineWebView$get$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/adapty/ui/internal/script/JSEngineWebView$get$1;

    invoke-direct {v0, p0, p2}, Lcom/adapty/ui/internal/script/JSEngineWebView$get$1;-><init>(Lcom/adapty/ui/internal/script/JSEngineWebView;LyF;)V

    :goto_0
    iget-object p2, v0, Lcom/adapty/ui/internal/script/JSEngineWebView$get$1;->result:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lcom/adapty/ui/internal/script/JSEngineWebView$get$1;->label:I

    const/4 v3, 0x1

    const/4 v4, 0x0

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p1, v0, Lcom/adapty/ui/internal/script/JSEngineWebView$get$1;->L$1:Ljava/lang/Object;

    check-cast p1, Ljava/lang/String;

    iget-object v0, v0, Lcom/adapty/ui/internal/script/JSEngineWebView$get$1;->L$0:Ljava/lang/Object;

    check-cast v0, Lcom/adapty/ui/internal/script/JSEngineWebView;

    :try_start_0
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception p2

    goto :goto_3

    :catch_1
    move-exception p1

    goto :goto_4

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    sget-object p2, Lcom/adapty/ui/internal/script/JSPathUtils;->INSTANCE:Lcom/adapty/ui/internal/script/JSPathUtils;

    invoke-virtual {p2, p1}, Lcom/adapty/ui/internal/script/JSPathUtils;->parsePath(Ljava/lang/String;)Ljava/util/List;

    move-result-object v2

    invoke-virtual {p2, v2}, Lcom/adapty/ui/internal/script/JSPathUtils;->generateGetJsonScript(Ljava/util/List;)Ljava/lang/String;

    move-result-object p2

    :try_start_1
    sget-object v2, LJU;->a:LAP;

    sget-object v2, LlV0;->a:Lqj0;

    new-instance v5, Lcom/adapty/ui/internal/script/JSEngineWebView$get$raw$1;

    invoke-direct {v5, p0, p2, v4}, Lcom/adapty/ui/internal/script/JSEngineWebView$get$raw$1;-><init>(Lcom/adapty/ui/internal/script/JSEngineWebView;Ljava/lang/String;LyF;)V

    iput-object p0, v0, Lcom/adapty/ui/internal/script/JSEngineWebView$get$1;->L$0:Ljava/lang/Object;

    iput-object p1, v0, Lcom/adapty/ui/internal/script/JSEngineWebView$get$1;->L$1:Ljava/lang/Object;

    iput v3, v0, Lcom/adapty/ui/internal/script/JSEngineWebView$get$1;->label:I

    invoke-static {v2, v5, v0}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_3

    return-object v1

    :cond_3
    move-object v0, p0

    :goto_1
    check-cast p2, Ljava/lang/String;

    invoke-direct {v0, p2}, Lcom/adapty/ui/internal/script/JSEngineWebView;->stripJsResult(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    const-string v1, "null"

    invoke-static {p2, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result v1

    if-nez v1, :cond_4

    goto :goto_2

    :cond_4
    iget-object v0, v0, Lcom/adapty/ui/internal/script/JSEngineWebView;->gson:LTi0;

    const-class v1, Ljava/lang/Object;

    invoke-virtual {v0, p2, v1}, LTi0;->d(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    return-object p1

    :cond_5
    :goto_2
    return-object v4

    :goto_3
    sget-object v0, Lcom/adapty/utils/AdaptyLogLevel;->ERROR:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance v1, Lcom/adapty/ui/internal/script/JSEngineWebView$get$2;

    invoke-direct {v1, p1, p2}, Lcom/adapty/ui/internal/script/JSEngineWebView$get$2;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    invoke-static {v0, v1}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    return-object v4

    :goto_4
    throw p1
.end method

.method public final getOnRendererGone()Lkotlin/jvm/functions/Function1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/ui/internal/script/JSEngineWebView;->onRendererGone:Lkotlin/jvm/functions/Function1;

    return-object v0
.end method

.method public has(Ljava/lang/String;LyF;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p2, Lcom/adapty/ui/internal/script/JSEngineWebView$has$1;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lcom/adapty/ui/internal/script/JSEngineWebView$has$1;

    iget v1, v0, Lcom/adapty/ui/internal/script/JSEngineWebView$has$1;->label:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/adapty/ui/internal/script/JSEngineWebView$has$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/adapty/ui/internal/script/JSEngineWebView$has$1;

    invoke-direct {v0, p0, p2}, Lcom/adapty/ui/internal/script/JSEngineWebView$has$1;-><init>(Lcom/adapty/ui/internal/script/JSEngineWebView;LyF;)V

    :goto_0
    iget-object p2, v0, Lcom/adapty/ui/internal/script/JSEngineWebView$has$1;->result:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lcom/adapty/ui/internal/script/JSEngineWebView$has$1;->label:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p1, v0, Lcom/adapty/ui/internal/script/JSEngineWebView$has$1;->L$1:Ljava/lang/Object;

    check-cast p1, Ljava/lang/String;

    iget-object v0, v0, Lcom/adapty/ui/internal/script/JSEngineWebView$has$1;->L$0:Ljava/lang/Object;

    check-cast v0, Lcom/adapty/ui/internal/script/JSEngineWebView;

    :try_start_0
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception p2

    goto :goto_2

    :catch_1
    move-exception p1

    goto :goto_4

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    sget-object p2, Lcom/adapty/ui/internal/script/JSPathUtils;->INSTANCE:Lcom/adapty/ui/internal/script/JSPathUtils;

    invoke-virtual {p2, p1}, Lcom/adapty/ui/internal/script/JSPathUtils;->parsePath(Ljava/lang/String;)Ljava/util/List;

    move-result-object v2

    invoke-virtual {p2, v2}, Lcom/adapty/ui/internal/script/JSPathUtils;->generateHasScript(Ljava/util/List;)Ljava/lang/String;

    move-result-object p2

    :try_start_1
    sget-object v2, LJU;->a:LAP;

    sget-object v2, LlV0;->a:Lqj0;

    new-instance v4, Lcom/adapty/ui/internal/script/JSEngineWebView$has$raw$1;

    const/4 v5, 0x0

    invoke-direct {v4, p0, p2, v5}, Lcom/adapty/ui/internal/script/JSEngineWebView$has$raw$1;-><init>(Lcom/adapty/ui/internal/script/JSEngineWebView;Ljava/lang/String;LyF;)V

    iput-object p0, v0, Lcom/adapty/ui/internal/script/JSEngineWebView$has$1;->L$0:Ljava/lang/Object;

    iput-object p1, v0, Lcom/adapty/ui/internal/script/JSEngineWebView$has$1;->L$1:Ljava/lang/Object;

    iput v3, v0, Lcom/adapty/ui/internal/script/JSEngineWebView$has$1;->label:I

    invoke-static {v2, v4, v0}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_3

    return-object v1

    :cond_3
    move-object v0, p0

    :goto_1
    check-cast p2, Ljava/lang/String;

    invoke-direct {v0, p2}, Lcom/adapty/ui/internal/script/JSEngineWebView;->stripJsResult(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    const-string v0, "true"

    invoke-static {p2, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_3

    :goto_2
    sget-object v0, Lcom/adapty/utils/AdaptyLogLevel;->ERROR:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance v1, Lcom/adapty/ui/internal/script/JSEngineWebView$has$2;

    invoke-direct {v1, p1, p2}, Lcom/adapty/ui/internal/script/JSEngineWebView$has$2;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    invoke-static {v0, v1}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    const/4 p1, 0x0

    :goto_3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1

    :goto_4
    throw p1
.end method

.method public initialize(LyF;)Ljava/lang/Object;
    .locals 7
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "SetJavaScriptEnabled"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p1, Lcom/adapty/ui/internal/script/JSEngineWebView$initialize$1;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Lcom/adapty/ui/internal/script/JSEngineWebView$initialize$1;

    iget v1, v0, Lcom/adapty/ui/internal/script/JSEngineWebView$initialize$1;->label:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/adapty/ui/internal/script/JSEngineWebView$initialize$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/adapty/ui/internal/script/JSEngineWebView$initialize$1;

    invoke-direct {v0, p0, p1}, Lcom/adapty/ui/internal/script/JSEngineWebView$initialize$1;-><init>(Lcom/adapty/ui/internal/script/JSEngineWebView;LyF;)V

    :goto_0
    iget-object p1, v0, Lcom/adapty/ui/internal/script/JSEngineWebView$initialize$1;->result:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lcom/adapty/ui/internal/script/JSEngineWebView$initialize$1;->label:I

    const/4 v3, 0x0

    const/4 v4, 0x3

    const/4 v5, 0x2

    const/4 v6, 0x1

    if-eqz v2, :cond_4

    if-eq v2, v6, :cond_3

    if-eq v2, v5, :cond_2

    if-ne v2, v4, :cond_1

    iget-object v0, v0, Lcom/adapty/ui/internal/script/JSEngineWebView$initialize$1;->L$0:Ljava/lang/Object;

    check-cast v0, Lcom/adapty/ui/internal/script/JSEngineWebView;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_4

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object v2, v0, Lcom/adapty/ui/internal/script/JSEngineWebView$initialize$1;->L$0:Ljava/lang/Object;

    check-cast v2, Lcom/adapty/ui/internal/script/JSEngineWebView;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_2

    :cond_3
    iget-object v2, v0, Lcom/adapty/ui/internal/script/JSEngineWebView$initialize$1;->L$0:Ljava/lang/Object;

    check-cast v2, Lcom/adapty/ui/internal/script/JSEngineWebView;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_4
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    sget-object p1, LJU;->a:LAP;

    sget-object p1, LlV0;->a:Lqj0;

    new-instance v2, Lcom/adapty/ui/internal/script/JSEngineWebView$initialize$2;

    invoke-direct {v2, p0, v3}, Lcom/adapty/ui/internal/script/JSEngineWebView$initialize$2;-><init>(Lcom/adapty/ui/internal/script/JSEngineWebView;LyF;)V

    iput-object p0, v0, Lcom/adapty/ui/internal/script/JSEngineWebView$initialize$1;->L$0:Ljava/lang/Object;

    iput v6, v0, Lcom/adapty/ui/internal/script/JSEngineWebView$initialize$1;->label:I

    invoke-static {p1, v2, v0}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_5

    goto :goto_3

    :cond_5
    move-object v2, p0

    :goto_1
    iput-object v2, v0, Lcom/adapty/ui/internal/script/JSEngineWebView$initialize$1;->L$0:Ljava/lang/Object;

    iput v5, v0, Lcom/adapty/ui/internal/script/JSEngineWebView$initialize$1;->label:I

    invoke-direct {v2, v0}, Lcom/adapty/ui/internal/script/JSEngineWebView;->awaitPageLoaded(LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_6

    goto :goto_3

    :cond_6
    :goto_2
    sget-object p1, LJU;->a:LAP;

    sget-object p1, LlV0;->a:Lqj0;

    new-instance v5, Lcom/adapty/ui/internal/script/JSEngineWebView$initialize$3;

    invoke-direct {v5, v2, v3}, Lcom/adapty/ui/internal/script/JSEngineWebView$initialize$3;-><init>(Lcom/adapty/ui/internal/script/JSEngineWebView;LyF;)V

    iput-object v2, v0, Lcom/adapty/ui/internal/script/JSEngineWebView$initialize$1;->L$0:Ljava/lang/Object;

    iput v4, v0, Lcom/adapty/ui/internal/script/JSEngineWebView$initialize$1;->label:I

    invoke-static {p1, v5, v0}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_7

    :goto_3
    return-object v1

    :cond_7
    move-object v0, v2

    :goto_4
    invoke-direct {v0}, Lcom/adapty/ui/internal/script/JSEngineWebView;->startPollLoop()V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public loadScript(Ljava/lang/String;LyF;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p2, Lcom/adapty/ui/internal/script/JSEngineWebView$loadScript$1;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lcom/adapty/ui/internal/script/JSEngineWebView$loadScript$1;

    iget v1, v0, Lcom/adapty/ui/internal/script/JSEngineWebView$loadScript$1;->label:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/adapty/ui/internal/script/JSEngineWebView$loadScript$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/adapty/ui/internal/script/JSEngineWebView$loadScript$1;

    invoke-direct {v0, p0, p2}, Lcom/adapty/ui/internal/script/JSEngineWebView$loadScript$1;-><init>(Lcom/adapty/ui/internal/script/JSEngineWebView;LyF;)V

    :goto_0
    iget-object p2, v0, Lcom/adapty/ui/internal/script/JSEngineWebView$loadScript$1;->result:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lcom/adapty/ui/internal/script/JSEngineWebView$loadScript$1;->label:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p1, v0, Lcom/adapty/ui/internal/script/JSEngineWebView$loadScript$1;->L$0:Ljava/lang/Object;

    check-cast p1, Lcom/adapty/ui/internal/script/JSEngineWebView;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p2, p0, Lcom/adapty/ui/internal/script/JSEngineWebView;->gson:LTi0;

    invoke-virtual {p2, p1}, LTi0;->j(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/StringBuilder;

    const-string v2, "\n            window.__adaptyScriptOk = false;\n            window.__adaptyLastScriptError = null;\n            (function(src) {\n              var s = document.createElement(\'script\');\n              s.textContent = src + \"\\n;window.__adaptyScriptOk = true;\";\n              (document.head || document.documentElement).appendChild(s);\n              s.remove();\n            })("

    invoke-direct {p2, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, ");\n            window.__adaptyScriptOk ? null : String(window.__adaptyLastScriptError || \"unknown top-level script error\");\n        "

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Ly12;->e0(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    sget-object p2, LJU;->a:LAP;

    sget-object p2, LlV0;->a:Lqj0;

    new-instance v2, Lcom/adapty/ui/internal/script/JSEngineWebView$loadScript$result$1;

    const/4 v4, 0x0

    invoke-direct {v2, p0, p1, v4}, Lcom/adapty/ui/internal/script/JSEngineWebView$loadScript$result$1;-><init>(Lcom/adapty/ui/internal/script/JSEngineWebView;Ljava/lang/String;LyF;)V

    iput-object p0, v0, Lcom/adapty/ui/internal/script/JSEngineWebView$loadScript$1;->L$0:Ljava/lang/Object;

    iput v3, v0, Lcom/adapty/ui/internal/script/JSEngineWebView$loadScript$1;->label:I

    invoke-static {p2, v2, v0}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_3

    return-object v1

    :cond_3
    move-object p1, p0

    :goto_1
    check-cast p2, Ljava/lang/String;

    invoke-direct {p1, p2}, Lcom/adapty/ui/internal/script/JSEngineWebView;->stripJsResult(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const-string p2, "null"

    invoke-static {p1, p2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_5

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p2

    if-gtz p2, :cond_4

    goto :goto_2

    :cond_4
    new-instance p2, Ljava/lang/IllegalStateException;

    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p2

    :cond_5
    :goto_2
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public put(Ljava/lang/String;Ljava/lang/Object;LyF;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p2, Ljava/lang/Number;

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    move v0, v1

    goto :goto_0

    :cond_0
    instance-of v0, p2, Ljava/lang/Boolean;

    :goto_0
    if-eqz v0, :cond_1

    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    goto :goto_3

    :cond_1
    instance-of v0, p2, Ljava/lang/String;

    if-eqz v0, :cond_2

    move v0, v1

    goto :goto_1

    :cond_2
    instance-of v0, p2, Ljava/util/Map;

    :goto_1
    if-eqz v0, :cond_3

    goto :goto_2

    :cond_3
    instance-of v1, p2, Ljava/util/List;

    :goto_2
    if-eqz v1, :cond_4

    iget-object v0, p0, Lcom/adapty/ui/internal/script/JSEngineWebView;->gson:LTi0;

    invoke-virtual {v0, p2}, LTi0;->j(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p2

    :goto_3
    sget-object v0, Lcom/adapty/ui/internal/script/JSPathUtils;->INSTANCE:Lcom/adapty/ui/internal/script/JSPathUtils;

    invoke-virtual {v0, p1}, Lcom/adapty/ui/internal/script/JSPathUtils;->parsePath(Ljava/lang/String;)Ljava/util/List;

    move-result-object v1

    const-string v2, "scriptValue"

    invoke-static {p2, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0, v1, p2}, Lcom/adapty/ui/internal/script/JSPathUtils;->generateSetValueScript(Ljava/util/List;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    sget-object v0, LJU;->a:LAP;

    sget-object v0, LlV0;->a:Lqj0;

    new-instance v1, Lcom/adapty/ui/internal/script/JSEngineWebView$put$2;

    const/4 v2, 0x0

    invoke-direct {v1, p0, p2, p1, v2}, Lcom/adapty/ui/internal/script/JSEngineWebView$put$2;-><init>(Lcom/adapty/ui/internal/script/JSEngineWebView;Ljava/lang/String;Ljava/lang/String;LyF;)V

    invoke-static {v0, v1, p3}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :cond_4
    sget-object p1, Lcom/adapty/utils/AdaptyLogLevel;->WARN:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance p3, Lcom/adapty/ui/internal/script/JSEngineWebView$put$scriptValue$1;

    invoke-direct {p3, p2}, Lcom/adapty/ui/internal/script/JSEngineWebView$put$scriptValue$1;-><init>(Ljava/lang/Object;)V

    invoke-static {p1, p3}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public reset(LyF;)Ljava/lang/Object;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p1, Lcom/adapty/ui/internal/script/JSEngineWebView$reset$1;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Lcom/adapty/ui/internal/script/JSEngineWebView$reset$1;

    iget v1, v0, Lcom/adapty/ui/internal/script/JSEngineWebView$reset$1;->label:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/adapty/ui/internal/script/JSEngineWebView$reset$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/adapty/ui/internal/script/JSEngineWebView$reset$1;

    invoke-direct {v0, p0, p1}, Lcom/adapty/ui/internal/script/JSEngineWebView$reset$1;-><init>(Lcom/adapty/ui/internal/script/JSEngineWebView;LyF;)V

    :goto_0
    iget-object p1, v0, Lcom/adapty/ui/internal/script/JSEngineWebView$reset$1;->result:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lcom/adapty/ui/internal/script/JSEngineWebView$reset$1;->label:I

    sget-object v3, LTi2;->a:LTi2;

    const/4 v4, 0x5

    const/4 v5, 0x4

    const/4 v6, 0x3

    const/4 v7, 0x2

    const/4 v8, 0x1

    const/4 v9, 0x0

    if-eqz v2, :cond_6

    if-eq v2, v8, :cond_5

    if-eq v2, v7, :cond_4

    if-eq v2, v6, :cond_3

    if-eq v2, v5, :cond_2

    if-ne v2, v4, :cond_1

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    return-object v3

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object v0, v0, Lcom/adapty/ui/internal/script/JSEngineWebView$reset$1;->L$0:Ljava/lang/Object;

    check-cast v0, Lcom/adapty/ui/internal/script/JSEngineWebView;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_4

    :cond_3
    iget-object v2, v0, Lcom/adapty/ui/internal/script/JSEngineWebView$reset$1;->L$0:Ljava/lang/Object;

    check-cast v2, Lcom/adapty/ui/internal/script/JSEngineWebView;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_3

    :cond_4
    iget-object v2, v0, Lcom/adapty/ui/internal/script/JSEngineWebView$reset$1;->L$0:Ljava/lang/Object;

    check-cast v2, Lcom/adapty/ui/internal/script/JSEngineWebView;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_2

    :cond_5
    iget-object v2, v0, Lcom/adapty/ui/internal/script/JSEngineWebView$reset$1;->L$0:Ljava/lang/Object;

    check-cast v2, Lcom/adapty/ui/internal/script/JSEngineWebView;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_6
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/adapty/ui/internal/script/JSEngineWebView;->pollJob:LZA0;

    if-eqz p1, :cond_7

    iput-object p0, v0, Lcom/adapty/ui/internal/script/JSEngineWebView$reset$1;->L$0:Ljava/lang/Object;

    iput v8, v0, Lcom/adapty/ui/internal/script/JSEngineWebView$reset$1;->label:I

    invoke-static {p1, v0}, Luh0;->k(LZA0;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_7

    goto :goto_5

    :cond_7
    move-object v2, p0

    :goto_1
    iget-object p1, v2, Lcom/adapty/ui/internal/script/JSEngineWebView;->webView:Landroid/webkit/WebView;

    if-eqz p1, :cond_b

    sget-object v4, LJU;->a:LAP;

    sget-object v4, LlV0;->a:Lqj0;

    new-instance v8, Lcom/adapty/ui/internal/script/JSEngineWebView$reset$2;

    invoke-direct {v8, v2, p1, v9}, Lcom/adapty/ui/internal/script/JSEngineWebView$reset$2;-><init>(Lcom/adapty/ui/internal/script/JSEngineWebView;Landroid/webkit/WebView;LyF;)V

    iput-object v2, v0, Lcom/adapty/ui/internal/script/JSEngineWebView$reset$1;->L$0:Ljava/lang/Object;

    iput v7, v0, Lcom/adapty/ui/internal/script/JSEngineWebView$reset$1;->label:I

    invoke-static {v4, v8, v0}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_8

    goto :goto_5

    :cond_8
    :goto_2
    iput-object v2, v0, Lcom/adapty/ui/internal/script/JSEngineWebView$reset$1;->L$0:Ljava/lang/Object;

    iput v6, v0, Lcom/adapty/ui/internal/script/JSEngineWebView$reset$1;->label:I

    invoke-direct {v2, v0}, Lcom/adapty/ui/internal/script/JSEngineWebView;->awaitPageLoaded(LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_9

    goto :goto_5

    :cond_9
    :goto_3
    sget-object p1, LJU;->a:LAP;

    sget-object p1, LlV0;->a:Lqj0;

    new-instance v4, Lcom/adapty/ui/internal/script/JSEngineWebView$reset$3;

    invoke-direct {v4, v2, v9}, Lcom/adapty/ui/internal/script/JSEngineWebView$reset$3;-><init>(Lcom/adapty/ui/internal/script/JSEngineWebView;LyF;)V

    iput-object v2, v0, Lcom/adapty/ui/internal/script/JSEngineWebView$reset$1;->L$0:Ljava/lang/Object;

    iput v5, v0, Lcom/adapty/ui/internal/script/JSEngineWebView$reset$1;->label:I

    invoke-static {p1, v4, v0}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_a

    goto :goto_5

    :cond_a
    move-object v0, v2

    :goto_4
    invoke-direct {v0}, Lcom/adapty/ui/internal/script/JSEngineWebView;->startPollLoop()V

    return-object v3

    :cond_b
    iput-object v9, v0, Lcom/adapty/ui/internal/script/JSEngineWebView$reset$1;->L$0:Ljava/lang/Object;

    iput v4, v0, Lcom/adapty/ui/internal/script/JSEngineWebView$reset$1;->label:I

    invoke-virtual {v2, v0}, Lcom/adapty/ui/internal/script/JSEngineWebView;->initialize(LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_c

    :goto_5
    return-object v1

    :cond_c
    return-object v3
.end method

.method public final setOnRendererGone(Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/script/JSEngineWebView;->onRendererGone:Lkotlin/jvm/functions/Function1;

    return-void
.end method
