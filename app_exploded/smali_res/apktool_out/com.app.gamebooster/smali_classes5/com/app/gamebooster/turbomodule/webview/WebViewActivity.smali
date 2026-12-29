.class public final Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;
.super Landroidx/activity/ComponentActivity;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0005"
    }
    d2 = {
        "Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;",
        "Landroidx/activity/ComponentActivity;",
        "<init>",
        "()V",
        "Dr2",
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
.field public static final synthetic o:I


# instance fields
.field public b:Ljava/lang/String;

.field public c:Ljs2;

.field public d:LRQ1;

.field public e:Landroid/widget/FrameLayout;

.field public f:Landroid/webkit/WebView;

.field public g:Landroid/widget/ProgressBar;

.field public h:LIr2;

.field public final i:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public final j:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public final k:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public l:Z

.field public m:J

.field public final n:LZn2;


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Landroidx/activity/ComponentActivity;-><init>()V

    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object v0, p0, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->i:Ljava/util/concurrent/atomic/AtomicBoolean;

    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object v0, p0, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->j:Ljava/util/concurrent/atomic/AtomicBoolean;

    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object v0, p0, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->k:Ljava/util/concurrent/atomic/AtomicBoolean;

    new-instance v0, LZn2;

    const/4 v1, 0x3

    invoke-direct {v0, p0, v1}, LZn2;-><init>(Ljava/lang/Object;I)V

    iput-object v0, p0, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->n:LZn2;

    return-void
.end method

.method public static final e(Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;Landroid/webkit/WebView;)V
    .locals 2

    iget-boolean v0, p0, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->l:Z

    if-eqz v0, :cond_0

    return-void

    :cond_0
    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->l:Z

    iget-object v0, p0, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->e:Landroid/widget/FrameLayout;

    if-eqz v0, :cond_2

    iget-object v1, p0, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->n:LZn2;

    invoke-virtual {v0, v1}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    iget-object p0, p0, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->g:Landroid/widget/ProgressBar;

    if-eqz p0, :cond_1

    const/16 v0, 0x8

    invoke-virtual {p0, v0}, Landroid/view/View;->setVisibility(I)V

    :cond_1
    invoke-virtual {p1}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object p0

    const/high16 p1, 0x3f800000    # 1.0f

    invoke-virtual {p0, p1}, Landroid/view/ViewPropertyAnimator;->alpha(F)Landroid/view/ViewPropertyAnimator;

    move-result-object p0

    const-wide/16 v0, 0x96

    invoke-virtual {p0, v0, v1}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    move-result-object p0

    invoke-virtual {p0}, Landroid/view/ViewPropertyAnimator;->start()V

    return-void

    :cond_2
    const-string p0, "container"

    invoke-static {p0}, Lbz0;->d0(Ljava/lang/String;)V

    const/4 p0, 0x0

    throw p0
.end method

.method public static i(ILjava/lang/String;)I
    .locals 1

    :try_start_0
    invoke-static {p1}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result p1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    invoke-static {p1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object p1

    :goto_0
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    instance-of v0, p1, LiI1;

    if-eqz v0, :cond_0

    move-object p1, p0

    :cond_0
    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p0

    return p0
.end method


# virtual methods
.method public final f(Ljava/lang/String;Ljava/lang/String;)V
    .locals 3

    const/4 v0, 0x0

    const/4 v1, 0x1

    iget-object v2, p0, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->i:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v2, v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    new-instance v0, Landroid/content/Intent;

    invoke-direct {v0}, Landroid/content/Intent;-><init>()V

    invoke-virtual {p0}, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->h()Ljava/lang/String;

    move-result-object v1

    const-string v2, "instanceId"

    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const-string v1, "errorCode"

    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const-string v1, "errorMessage"

    invoke-virtual {v0, v1, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const/4 v2, -0x1

    invoke-virtual {p0, v2, v0}, Landroid/app/Activity;->setResult(ILandroid/content/Intent;)V

    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    invoke-virtual {p0}, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->h()Ljava/lang/String;

    move-result-object v0

    invoke-static {p2, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v1, LNr2;->a:Ljava/lang/ref/WeakReference;

    if-eqz v1, :cond_1

    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/app/gamebooster/turbomodule/webview/NativeWebViewModule;

    goto :goto_0

    :cond_1
    const/4 v1, 0x0

    :goto_0
    if-nez v1, :cond_2

    const-string p1, "NativeWebView"

    const-string p2, "emit failure: module is gone, event dropped"

    invoke-static {p1, p2}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    return-void

    :cond_2
    invoke-virtual {v1, v0, p1, p2}, Lcom/app/gamebooster/turbomodule/webview/NativeWebViewModule;->dispatchFailure$app_productionRelease(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public final g(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 11

    const/4 v0, 0x0

    const/4 v1, 0x1

    iget-object v2, p0, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->i:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v2, v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    iget-wide v2, p0, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->m:J

    sub-long v9, v0, v2

    new-instance v0, Landroid/content/Intent;

    invoke-direct {v0}, Landroid/content/Intent;-><init>()V

    const-string v1, "instanceId"

    invoke-virtual {p0}, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->h()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const-string v1, "reason"

    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const-string v1, "url"

    invoke-virtual {v0, v1, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const-string v1, "matchedPattern"

    invoke-virtual {v0, v1, p3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const-string v1, "durationMs"

    invoke-virtual {v0, v1, v9, v10}, Landroid/content/Intent;->putExtra(Ljava/lang/String;J)Landroid/content/Intent;

    const/4 v1, -0x1

    invoke-virtual {p0, v1, v0}, Landroid/app/Activity;->setResult(ILandroid/content/Intent;)V

    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    invoke-virtual {p0}, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->h()Ljava/lang/String;

    move-result-object v5

    sget-object v0, LNr2;->a:Ljava/lang/ref/WeakReference;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/app/gamebooster/turbomodule/webview/NativeWebViewModule;

    :goto_0
    move-object v4, v0

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    goto :goto_0

    :goto_1
    if-nez v4, :cond_2

    const-string p1, "NativeWebView"

    const-string p2, "emit outcome: module is gone, event dropped"

    invoke-static {p1, p2}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    return-void

    :cond_2
    move-object v6, p1

    move-object v7, p2

    move-object v8, p3

    invoke-virtual/range {v4 .. v10}, Lcom/app/gamebooster/turbomodule/webview/NativeWebViewModule;->dispatchOutcome$app_productionRelease(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    return-void
.end method

.method public final h()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->b:Ljava/lang/String;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    const-string v0, "instanceId"

    invoke-static {v0}, Lbz0;->d0(Ljava/lang/String;)V

    const/4 v0, 0x0

    throw v0
.end method

.method public final j(I)V
    .locals 7

    new-instance v0, Landroid/webkit/WebView;

    invoke-direct {v0, p0}, Landroid/webkit/WebView;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->f:Landroid/webkit/WebView;

    invoke-virtual {v0}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    move-result-object v0

    iget-object v1, p0, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->c:Ljs2;

    const-string v2, "options"

    const/4 v3, 0x0

    if-eqz v1, :cond_14

    iget-boolean v1, v1, Ljs2;->i:Z

    invoke-virtual {v0, v1}, Landroid/webkit/WebSettings;->setJavaScriptEnabled(Z)V

    iget-object v1, p0, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->c:Ljs2;

    if-eqz v1, :cond_13

    iget-boolean v1, v1, Ljs2;->j:Z

    invoke-virtual {v0, v1}, Landroid/webkit/WebSettings;->setDomStorageEnabled(Z)V

    iget-object v1, p0, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->c:Ljs2;

    if-eqz v1, :cond_12

    iget-boolean v1, v1, Ljs2;->k:Z

    const/4 v4, -0x1

    const/4 v5, 0x2

    if-eqz v1, :cond_0

    move v1, v4

    goto :goto_0

    :cond_0
    move v1, v5

    :goto_0
    invoke-virtual {v0, v1}, Landroid/webkit/WebSettings;->setCacheMode(I)V

    invoke-virtual {v0, v5}, Landroid/webkit/WebSettings;->setMixedContentMode(I)V

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/webkit/WebSettings;->setMediaPlaybackRequiresUserGesture(Z)V

    const/4 v6, 0x1

    invoke-virtual {v0, v6}, Landroid/webkit/WebSettings;->setUseWideViewPort(Z)V

    invoke-virtual {v0, v6}, Landroid/webkit/WebSettings;->setLoadWithOverviewMode(Z)V

    invoke-virtual {v0, v1}, Landroid/webkit/WebSettings;->setJavaScriptCanOpenWindowsAutomatically(Z)V

    invoke-virtual {v0, v1}, Landroid/webkit/WebSettings;->setSupportMultipleWindows(Z)V

    iget-object v0, p0, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->f:Landroid/webkit/WebView;

    const-string v1, "webView"

    if-eqz v0, :cond_11

    invoke-virtual {v0, v5, v3}, Landroid/webkit/WebView;->setLayerType(ILandroid/graphics/Paint;)V

    iget-object v0, p0, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->f:Landroid/webkit/WebView;

    if-eqz v0, :cond_10

    invoke-virtual {v0, p1}, Landroid/webkit/WebView;->setBackgroundColor(I)V

    iget-object p1, p0, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->f:Landroid/webkit/WebView;

    if-eqz p1, :cond_f

    invoke-virtual {p1, v5}, Landroid/webkit/WebView;->setOverScrollMode(I)V

    iget-object p1, p0, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->f:Landroid/webkit/WebView;

    if-eqz p1, :cond_e

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Landroid/view/View;->setAlpha(F)V

    invoke-static {}, Landroid/webkit/CookieManager;->getInstance()Landroid/webkit/CookieManager;

    move-result-object p1

    invoke-virtual {p1, v6}, Landroid/webkit/CookieManager;->setAcceptCookie(Z)V

    iget-object v0, p0, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->f:Landroid/webkit/WebView;

    if-eqz v0, :cond_d

    iget-object v5, p0, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->c:Ljs2;

    if-eqz v5, :cond_c

    iget-boolean v5, v5, Ljs2;->l:Z

    xor-int/2addr v5, v6

    invoke-virtual {p1, v0, v5}, Landroid/webkit/CookieManager;->setAcceptThirdPartyCookies(Landroid/webkit/WebView;Z)V

    iget-object p1, p0, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->c:Ljs2;

    if-eqz p1, :cond_b

    iget-boolean p1, p1, Ljs2;->l:Z

    if-eqz p1, :cond_2

    iget-object p1, p0, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->f:Landroid/webkit/WebView;

    if-eqz p1, :cond_1

    invoke-virtual {p1, v6}, Landroid/webkit/WebView;->clearCache(Z)V

    invoke-static {}, Landroid/webkit/WebStorage;->getInstance()Landroid/webkit/WebStorage;

    move-result-object p1

    invoke-virtual {p1}, Landroid/webkit/WebStorage;->deleteAllData()V

    goto :goto_1

    :cond_1
    invoke-static {v1}, Lbz0;->d0(Ljava/lang/String;)V

    throw v3

    :cond_2
    :goto_1
    iget-object p1, p0, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->c:Ljs2;

    if-eqz p1, :cond_a

    iget-object p1, p1, Ljs2;->t:Ljava/lang/String;

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p1

    if-lez p1, :cond_6

    new-instance p1, LIr2;

    invoke-virtual {p0}, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->h()Ljava/lang/String;

    move-result-object v0

    iget-object v5, p0, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->c:Ljs2;

    if-eqz v5, :cond_5

    iget-object v6, v5, Ljs2;->u:Ljava/lang/Object;

    iget-object v5, v5, Ljs2;->b:Ljava/lang/String;

    invoke-direct {p1, v0, v5, v6}, LIr2;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V

    iput-object p1, p0, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->h:LIr2;

    iget-object v0, p0, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->f:Landroid/webkit/WebView;

    if-eqz v0, :cond_4

    iget-object v5, p0, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->c:Ljs2;

    if-eqz v5, :cond_3

    iget-object v2, v5, Ljs2;->t:Ljava/lang/String;

    invoke-virtual {v0, p1, v2}, Landroid/webkit/WebView;->addJavascriptInterface(Ljava/lang/Object;Ljava/lang/String;)V

    goto :goto_2

    :cond_3
    invoke-static {v2}, Lbz0;->d0(Ljava/lang/String;)V

    throw v3

    :cond_4
    invoke-static {v1}, Lbz0;->d0(Ljava/lang/String;)V

    throw v3

    :cond_5
    invoke-static {v2}, Lbz0;->d0(Ljava/lang/String;)V

    throw v3

    :cond_6
    :goto_2
    iget-object p1, p0, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->f:Landroid/webkit/WebView;

    if-eqz p1, :cond_9

    new-instance v0, Lkw1;

    const/4 v2, 0x1

    invoke-direct {v0, p0, v2}, Lkw1;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {p1, v0}, Landroid/webkit/WebView;->setWebViewClient(Landroid/webkit/WebViewClient;)V

    iget-object p1, p0, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->e:Landroid/widget/FrameLayout;

    if-eqz p1, :cond_8

    iget-object v0, p0, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->f:Landroid/webkit/WebView;

    if-eqz v0, :cond_7

    new-instance v1, Landroid/widget/FrameLayout$LayoutParams;

    invoke-direct {v1, v4, v4}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {p1, v0, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    return-void

    :cond_7
    invoke-static {v1}, Lbz0;->d0(Ljava/lang/String;)V

    throw v3

    :cond_8
    const-string p1, "container"

    invoke-static {p1}, Lbz0;->d0(Ljava/lang/String;)V

    throw v3

    :cond_9
    invoke-static {v1}, Lbz0;->d0(Ljava/lang/String;)V

    throw v3

    :cond_a
    invoke-static {v2}, Lbz0;->d0(Ljava/lang/String;)V

    throw v3

    :cond_b
    invoke-static {v2}, Lbz0;->d0(Ljava/lang/String;)V

    throw v3

    :cond_c
    invoke-static {v2}, Lbz0;->d0(Ljava/lang/String;)V

    throw v3

    :cond_d
    invoke-static {v1}, Lbz0;->d0(Ljava/lang/String;)V

    throw v3

    :cond_e
    invoke-static {v1}, Lbz0;->d0(Ljava/lang/String;)V

    throw v3

    :cond_f
    invoke-static {v1}, Lbz0;->d0(Ljava/lang/String;)V

    throw v3

    :cond_10
    invoke-static {v1}, Lbz0;->d0(Ljava/lang/String;)V

    throw v3

    :cond_11
    invoke-static {v1}, Lbz0;->d0(Ljava/lang/String;)V

    throw v3

    :cond_12
    invoke-static {v2}, Lbz0;->d0(Ljava/lang/String;)V

    throw v3

    :cond_13
    invoke-static {v2}, Lbz0;->d0(Ljava/lang/String;)V

    throw v3

    :cond_14
    invoke-static {v2}, Lbz0;->d0(Ljava/lang/String;)V

    throw v3
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 29

    move-object/from16 v1, p0

    invoke-super/range {p0 .. p1}, Landroidx/activity/ComponentActivity;->onCreate(Landroid/os/Bundle;)V

    invoke-virtual {v1}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v2, "com.app.gamebooster.webview.OPTIONS"

    invoke-virtual {v0, v2}, Landroid/content/Intent;->getBundleExtra(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v0

    if-nez v0, :cond_0

    const/4 v0, 0x0

    invoke-virtual {v1, v0}, Landroid/app/Activity;->setResult(I)V

    invoke-virtual {v1}, Landroid/app/Activity;->finish()V

    return-void

    :cond_0
    const-string v2, "headers"

    invoke-virtual {v0, v2}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v2

    if-eqz v2, :cond_4

    invoke-virtual {v2}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    move-result-object v4

    if-eqz v4, :cond_4

    check-cast v4, Ljava/lang/Iterable;

    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_1
    :goto_0
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_3

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    invoke-virtual {v2, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    if-eqz v7, :cond_2

    new-instance v8, Lkotlin/Pair;

    invoke-direct {v8, v6, v7}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_1

    :cond_2
    const/4 v8, 0x0

    :goto_1
    if-eqz v8, :cond_1

    invoke-virtual {v5, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_3
    invoke-static {v5}, LfW0;->t0(Ljava/util/ArrayList;)Ljava/util/Map;

    move-result-object v2

    goto :goto_2

    :cond_4
    const/4 v2, 0x0

    :goto_2
    if-nez v2, :cond_5

    sget-object v2, Lt00;->a:Lt00;

    :cond_5
    move-object v7, v2

    new-instance v4, Ljs2;

    const-string v2, "instanceId"

    invoke-virtual {v0, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const-string v5, ""

    if-nez v2, :cond_6

    move-object v2, v5

    :cond_6
    const-string v6, "url"

    invoke-virtual {v0, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    if-nez v6, :cond_7

    move-object v6, v5

    :cond_7
    const-string v8, "backgroundColor"

    invoke-virtual {v0, v8}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    if-nez v8, :cond_8

    move-object v8, v5

    :cond_8
    const-string v9, "showCloseButton"

    invoke-virtual {v0, v9}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    move-result v9

    const-string v10, "closeButtonPosition"

    invoke-virtual {v0, v10}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    if-nez v10, :cond_9

    move-object v10, v5

    :cond_9
    const-string v11, "showLoadingIndicator"

    invoke-virtual {v0, v11}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    move-result v11

    const-string v12, "loadingIndicatorColor"

    invoke-virtual {v0, v12}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v12

    if-nez v12, :cond_a

    move-object v12, v5

    :cond_a
    const-string v13, "javaScriptEnabled"

    invoke-virtual {v0, v13}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    move-result v13

    const-string v14, "domStorageEnabled"

    invoke-virtual {v0, v14}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    move-result v14

    const-string v15, "cacheEnabled"

    invoke-virtual {v0, v15}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    move-result v15

    const/16 v28, 0x0

    const-string v3, "incognito"

    invoke-virtual {v0, v3}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    move-result v16

    const-string v3, "sharedCookiesEnabled"

    invoke-virtual {v0, v3}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    move-result v17

    const-string v3, "androidBackGoesBack"

    invoke-virtual {v0, v3}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    move-result v18

    const-string v3, "closeOnUrlPatterns"

    invoke-virtual {v0, v3}, Landroid/os/Bundle;->getStringArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    move-result-object v3

    sget-object v19, Ls00;->a:Ls00;

    if-nez v3, :cond_b

    move-object/from16 v3, v19

    :cond_b
    move-object/from16 v20, v2

    const-string v2, "blockedUrlPatterns"

    invoke-virtual {v0, v2}, Landroid/os/Bundle;->getStringArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    move-result-object v2

    if-nez v2, :cond_c

    move-object/from16 v21, v19

    goto :goto_3

    :cond_c
    move-object/from16 v21, v2

    :goto_3
    const-string v2, "externalUrlPatterns"

    invoke-virtual {v0, v2}, Landroid/os/Bundle;->getStringArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    move-result-object v2

    if-nez v2, :cond_d

    move-object/from16 v22, v19

    goto :goto_4

    :cond_d
    move-object/from16 v22, v2

    :goto_4
    const-string v2, "singleLoadUrlPatterns"

    invoke-virtual {v0, v2}, Landroid/os/Bundle;->getStringArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    move-result-object v2

    if-nez v2, :cond_e

    move-object/from16 v23, v19

    goto :goto_5

    :cond_e
    move-object/from16 v23, v2

    :goto_5
    const-string v2, "clearHistoryAfterFirstNonSingleLoad"

    invoke-virtual {v0, v2}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    move-result v2

    move/from16 v24, v2

    const-string v2, "messageHandlerName"

    invoke-virtual {v0, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    if-nez v2, :cond_f

    goto :goto_6

    :cond_f
    move-object v5, v2

    :goto_6
    const-string v2, "messageAllowedOrigins"

    invoke-virtual {v0, v2}, Landroid/os/Bundle;->getStringArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    move-result-object v2

    if-nez v2, :cond_10

    move-object/from16 v25, v19

    goto :goto_7

    :cond_10
    move-object/from16 v25, v2

    :goto_7
    const-string v2, "initialLoadTimeoutMs"

    invoke-virtual {v0, v2}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    move-result-wide v26

    move/from16 v19, v24

    move-object/from16 v24, v5

    move-object/from16 v5, v20

    move-object/from16 v20, v21

    move-object/from16 v21, v22

    move-object/from16 v22, v23

    move/from16 v23, v19

    move-object/from16 v19, v3

    invoke-direct/range {v4 .. v27}, Ljs2;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;ZLjava/lang/String;ZLjava/lang/String;ZZZZZZLjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;ZLjava/lang/String;Ljava/util/List;J)V

    iput-object v4, v1, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->c:Ljs2;

    iput-object v5, v1, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->b:Ljava/lang/String;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    iput-wide v2, v1, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->m:J

    if-eqz p1, :cond_11

    const-string v0, "WEBVIEW_HOST_DESTROYED"

    const-string v2, "The web view was recreated before it could report an outcome."

    invoke-virtual {v1, v0, v2}, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->f(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_11
    new-instance v0, LRQ1;

    iget-object v2, v1, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->c:Ljs2;

    const-string v3, "options"

    if-eqz v2, :cond_28

    iget-object v4, v2, Ljs2;->p:Ljava/lang/Object;

    iget-object v5, v2, Ljs2;->q:Ljava/lang/Object;

    iget-object v6, v2, Ljs2;->r:Ljava/lang/Object;

    iget-object v2, v2, Ljs2;->o:Ljava/lang/Object;

    invoke-direct {v0, v4, v5, v6, v2}, LRQ1;-><init>(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V

    iput-object v0, v1, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->d:LRQ1;

    iget-object v0, v1, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->c:Ljs2;

    if-eqz v0, :cond_27

    iget-object v0, v0, Ljs2;->d:Ljava/lang/String;

    const/high16 v2, -0x1000000

    invoke-static {v2, v0}, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->i(ILjava/lang/String;)I

    move-result v0

    invoke-virtual {v1}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v2

    invoke-virtual {v2}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v2

    invoke-virtual {v2, v0}, Landroid/view/View;->setBackgroundColor(I)V

    new-instance v2, Landroid/widget/FrameLayout;

    invoke-direct {v2, v1}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    invoke-virtual {v2, v0}, Landroid/view/View;->setBackgroundColor(I)V

    iput-object v2, v1, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->e:Landroid/widget/FrameLayout;

    invoke-virtual {v1, v2}, Landroidx/activity/ComponentActivity;->setContentView(Landroid/view/View;)V

    :try_start_0
    invoke-virtual {v1, v0}, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->j(I)V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    iget-object v0, v1, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->c:Ljs2;

    if-eqz v0, :cond_25

    iget-boolean v0, v0, Ljs2;->g:Z

    const/4 v2, 0x1

    const-string v4, "container"

    if-nez v0, :cond_12

    goto :goto_8

    :cond_12
    new-instance v0, Landroid/widget/ProgressBar;

    invoke-direct {v0, v1}, Landroid/widget/ProgressBar;-><init>(Landroid/content/Context;)V

    invoke-virtual {v0, v2}, Landroid/widget/ProgressBar;->setIndeterminate(Z)V

    iget-object v5, v1, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->c:Ljs2;

    if-eqz v5, :cond_24

    iget-object v5, v5, Ljs2;->h:Ljava/lang/String;

    const/4 v6, -0x1

    invoke-static {v6, v5}, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->i(ILjava/lang/String;)I

    move-result v5

    invoke-static {v5}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object v5

    invoke-virtual {v0, v5}, Landroid/widget/ProgressBar;->setIndeterminateTintList(Landroid/content/res/ColorStateList;)V

    iput-object v0, v1, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->g:Landroid/widget/ProgressBar;

    iget-object v5, v1, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->e:Landroid/widget/FrameLayout;

    if-eqz v5, :cond_23

    new-instance v6, Landroid/widget/FrameLayout$LayoutParams;

    const/16 v7, 0x11

    const/4 v8, -0x2

    invoke-direct {v6, v8, v8, v7}, Landroid/widget/FrameLayout$LayoutParams;-><init>(III)V

    invoke-virtual {v5, v0, v6}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    :goto_8
    iget-object v0, v1, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->c:Ljs2;

    if-eqz v0, :cond_22

    iget-boolean v0, v0, Ljs2;->e:Z

    if-eqz v0, :cond_16

    new-instance v0, LJr2;

    invoke-direct {v0, v1}, LJr2;-><init>(Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;)V

    const/16 v5, 0x2a

    int-to-float v5, v5

    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v6

    invoke-virtual {v6}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v6

    iget v6, v6, Landroid/util/DisplayMetrics;->density:F

    mul-float/2addr v5, v6

    float-to-int v5, v5

    const/16 v6, 0x10

    int-to-float v6, v6

    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v7

    invoke-virtual {v7}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v7

    iget v7, v7, Landroid/util/DisplayMetrics;->density:F

    mul-float/2addr v6, v7

    float-to-int v6, v6

    iget-object v7, v1, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->c:Ljs2;

    if-eqz v7, :cond_15

    iget-object v7, v7, Ljs2;->f:Ljava/lang/String;

    const-string v8, "topLeft"

    invoke-virtual {v7, v8}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_13

    const v7, 0x800003

    goto :goto_9

    :cond_13
    const v7, 0x800005

    :goto_9
    new-instance v8, Lpv;

    const/16 v9, 0x14

    invoke-direct {v8, v1, v9}, Lpv;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v0, v8}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v8, v1, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->e:Landroid/widget/FrameLayout;

    if-eqz v8, :cond_14

    new-instance v9, Landroid/widget/FrameLayout$LayoutParams;

    or-int/lit8 v7, v7, 0x30

    invoke-direct {v9, v5, v5, v7}, Landroid/widget/FrameLayout$LayoutParams;-><init>(III)V

    iput v6, v9, Landroid/widget/FrameLayout$LayoutParams;->topMargin:I

    invoke-virtual {v9, v6}, Landroid/view/ViewGroup$MarginLayoutParams;->setMarginStart(I)V

    invoke-virtual {v9, v6}, Landroid/view/ViewGroup$MarginLayoutParams;->setMarginEnd(I)V

    invoke-virtual {v8, v0, v9}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    new-instance v5, LCr2;

    invoke-direct {v5, v6}, LCr2;-><init>(I)V

    sget-object v6, Lxn2;->a:Ljava/util/WeakHashMap;

    invoke-static {v0, v5}, Lpn2;->m(Landroid/view/View;LLd1;)V

    goto :goto_a

    :cond_14
    invoke-static {v4}, Lbz0;->d0(Ljava/lang/String;)V

    throw v28

    :cond_15
    invoke-static {v3}, Lbz0;->d0(Ljava/lang/String;)V

    throw v28

    :cond_16
    :goto_a
    invoke-virtual {v1}, Landroidx/activity/ComponentActivity;->getOnBackPressedDispatcher()LUd1;

    move-result-object v0

    new-instance v5, LiX1;

    const/16 v6, 0xd

    invoke-direct {v5, v1, v6}, LiX1;-><init>(Ljava/lang/Object;I)V

    invoke-static {v0, v1, v5}, Lsh0;->m(LUd1;LXN0;Lkotlin/jvm/functions/Function1;)V

    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, v1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    sput-object v0, LKr2;->a:Ljava/lang/ref/WeakReference;

    iget-object v0, v1, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->d:LRQ1;

    if-eqz v0, :cond_21

    iget-object v5, v1, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->c:Ljs2;

    if-eqz v5, :cond_20

    iget-object v5, v5, Ljs2;->b:Ljava/lang/String;

    iget-object v0, v0, LRQ1;->c:Ljava/lang/Object;

    check-cast v0, Ljava/util/ArrayList;

    invoke-static {v5, v0}, LRQ1;->n(Ljava/lang/String;Ljava/util/ArrayList;)Z

    move-result v0

    if-eqz v0, :cond_17

    iget-object v0, v1, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->j:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    :cond_17
    iget-object v0, v1, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->c:Ljs2;

    if-eqz v0, :cond_1f

    iget-boolean v2, v0, Ljs2;->m:Z

    if-eqz v2, :cond_19

    iget-boolean v0, v0, Ljs2;->l:Z

    if-eqz v0, :cond_18

    goto :goto_b

    :cond_18
    invoke-static {}, Landroid/webkit/CookieManager;->getInstance()Landroid/webkit/CookieManager;

    move-result-object v0

    invoke-virtual {v0}, Landroid/webkit/CookieManager;->flush()V

    :cond_19
    :goto_b
    iget-object v0, v1, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->f:Landroid/webkit/WebView;

    if-eqz v0, :cond_1e

    iget-object v2, v1, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->c:Ljs2;

    if-eqz v2, :cond_1d

    iget-object v5, v2, Ljs2;->b:Ljava/lang/String;

    iget-object v2, v2, Ljs2;->c:Ljava/util/Map;

    invoke-virtual {v0, v5, v2}, Landroid/webkit/WebView;->loadUrl(Ljava/lang/String;Ljava/util/Map;)V

    iget-object v0, v1, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->c:Ljs2;

    if-eqz v0, :cond_1c

    iget-wide v2, v0, Ljs2;->v:J

    const-wide/16 v5, 0x0

    cmp-long v0, v2, v5

    if-lez v0, :cond_1b

    iget-object v0, v1, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->e:Landroid/widget/FrameLayout;

    if-eqz v0, :cond_1a

    iget-object v4, v1, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->n:LZn2;

    invoke-virtual {v0, v4, v2, v3}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    return-void

    :cond_1a
    invoke-static {v4}, Lbz0;->d0(Ljava/lang/String;)V

    throw v28

    :cond_1b
    return-void

    :cond_1c
    invoke-static {v3}, Lbz0;->d0(Ljava/lang/String;)V

    throw v28

    :cond_1d
    invoke-static {v3}, Lbz0;->d0(Ljava/lang/String;)V

    throw v28

    :cond_1e
    const-string v0, "webView"

    invoke-static {v0}, Lbz0;->d0(Ljava/lang/String;)V

    throw v28

    :cond_1f
    invoke-static {v3}, Lbz0;->d0(Ljava/lang/String;)V

    throw v28

    :cond_20
    invoke-static {v3}, Lbz0;->d0(Ljava/lang/String;)V

    throw v28

    :cond_21
    const-string v0, "policy"

    invoke-static {v0}, Lbz0;->d0(Ljava/lang/String;)V

    throw v28

    :cond_22
    invoke-static {v3}, Lbz0;->d0(Ljava/lang/String;)V

    throw v28

    :cond_23
    invoke-static {v4}, Lbz0;->d0(Ljava/lang/String;)V

    throw v28

    :cond_24
    invoke-static {v3}, Lbz0;->d0(Ljava/lang/String;)V

    throw v28

    :cond_25
    invoke-static {v3}, Lbz0;->d0(Ljava/lang/String;)V

    throw v28

    :catch_0
    move-exception v0

    const-string v2, "NativeWebView"

    const-string v3, "Failed to initialize the web view"

    invoke-static {v2, v3, v0}, Lio/sentry/android/core/S;->A(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_26

    const-string v0, "Failed to initialize the web view."

    :cond_26
    const-string v2, "WEBVIEW_PRESENTATION_FAILED"

    invoke-virtual {v1, v2, v0}, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->f(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_27
    invoke-static {v3}, Lbz0;->d0(Ljava/lang/String;)V

    throw v28

    :cond_28
    invoke-static {v3}, Lbz0;->d0(Ljava/lang/String;)V

    throw v28
.end method

.method public final onDestroy()V
    .locals 5

    iget-object v0, p0, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->b:Ljava/lang/String;

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    const/4 v0, 0x0

    const/4 v2, 0x1

    iget-object v3, p0, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->i:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v3, v0, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-virtual {p0}, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->h()Ljava/lang/String;

    move-result-object v0

    sget-object v2, LNr2;->a:Ljava/lang/ref/WeakReference;

    if-eqz v2, :cond_0

    invoke-virtual {v2}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/app/gamebooster/turbomodule/webview/NativeWebViewModule;

    goto :goto_0

    :cond_0
    move-object v2, v1

    :goto_0
    if-nez v2, :cond_1

    const-string v0, "NativeWebView"

    const-string v2, "emit failure: module is gone, event dropped"

    invoke-static {v0, v2}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_1

    :cond_1
    const-string v3, "WEBVIEW_HOST_DESTROYED"

    const-string v4, "The web view was destroyed before it could report an outcome."

    invoke-virtual {v2, v0, v3, v4}, Lcom/app/gamebooster/turbomodule/webview/NativeWebViewModule;->dispatchFailure$app_productionRelease(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    :cond_2
    :goto_1
    iget-object v0, p0, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->e:Landroid/widget/FrameLayout;

    if-eqz v0, :cond_3

    iget-object v2, p0, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->n:LZn2;

    invoke-virtual {v0, v2}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    :cond_3
    sget-object v0, LKr2;->a:Ljava/lang/ref/WeakReference;

    if-eqz v0, :cond_4

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;

    goto :goto_2

    :cond_4
    move-object v0, v1

    :goto_2
    if-ne v0, p0, :cond_5

    sput-object v1, LKr2;->a:Ljava/lang/ref/WeakReference;

    :cond_5
    iget-object v0, p0, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->f:Landroid/webkit/WebView;

    if-eqz v0, :cond_15

    iget-object v0, p0, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->c:Ljs2;

    const-string v2, "options"

    if-eqz v0, :cond_14

    iget-object v0, v0, Ljs2;->t:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    const-string v3, "webView"

    if-lez v0, :cond_8

    iget-object v0, p0, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->f:Landroid/webkit/WebView;

    if-eqz v0, :cond_7

    iget-object v4, p0, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->c:Ljs2;

    if-eqz v4, :cond_6

    iget-object v2, v4, Ljs2;->t:Ljava/lang/String;

    invoke-virtual {v0, v2}, Landroid/webkit/WebView;->removeJavascriptInterface(Ljava/lang/String;)V

    goto :goto_3

    :cond_6
    invoke-static {v2}, Lbz0;->d0(Ljava/lang/String;)V

    throw v1

    :cond_7
    invoke-static {v3}, Lbz0;->d0(Ljava/lang/String;)V

    throw v1

    :cond_8
    :goto_3
    iget-object v0, p0, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->f:Landroid/webkit/WebView;

    if-eqz v0, :cond_13

    invoke-virtual {v0}, Landroid/webkit/WebView;->stopLoading()V

    iget-object v0, p0, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->f:Landroid/webkit/WebView;

    if-eqz v0, :cond_12

    invoke-virtual {v0, v1}, Landroid/webkit/WebView;->setWebChromeClient(Landroid/webkit/WebChromeClient;)V

    iget-object v0, p0, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->f:Landroid/webkit/WebView;

    if-eqz v0, :cond_11

    new-instance v2, Landroid/webkit/WebViewClient;

    invoke-direct {v2}, Landroid/webkit/WebViewClient;-><init>()V

    invoke-virtual {v0, v2}, Landroid/webkit/WebView;->setWebViewClient(Landroid/webkit/WebViewClient;)V

    iget-object v0, p0, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->f:Landroid/webkit/WebView;

    if-eqz v0, :cond_10

    const-string v2, "about:blank"

    invoke-virtual {v0, v2}, Landroid/webkit/WebView;->loadUrl(Ljava/lang/String;)V

    iget-object v0, p0, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->f:Landroid/webkit/WebView;

    if-eqz v0, :cond_f

    invoke-virtual {v0}, Landroid/webkit/WebView;->clearHistory()V

    iget-object v0, p0, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->f:Landroid/webkit/WebView;

    if-eqz v0, :cond_e

    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    instance-of v2, v0, Landroid/view/ViewGroup;

    if-eqz v2, :cond_9

    check-cast v0, Landroid/view/ViewGroup;

    goto :goto_4

    :cond_9
    move-object v0, v1

    :goto_4
    if-eqz v0, :cond_b

    iget-object v2, p0, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->f:Landroid/webkit/WebView;

    if-eqz v2, :cond_a

    invoke-virtual {v0, v2}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    goto :goto_5

    :cond_a
    invoke-static {v3}, Lbz0;->d0(Ljava/lang/String;)V

    throw v1

    :cond_b
    :goto_5
    iget-object v0, p0, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->f:Landroid/webkit/WebView;

    if-eqz v0, :cond_d

    invoke-virtual {v0}, Landroid/view/ViewGroup;->removeAllViews()V

    iget-object v0, p0, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->f:Landroid/webkit/WebView;

    if-eqz v0, :cond_c

    invoke-virtual {v0}, Landroid/webkit/WebView;->destroy()V

    goto :goto_6

    :cond_c
    invoke-static {v3}, Lbz0;->d0(Ljava/lang/String;)V

    throw v1

    :cond_d
    invoke-static {v3}, Lbz0;->d0(Ljava/lang/String;)V

    throw v1

    :cond_e
    invoke-static {v3}, Lbz0;->d0(Ljava/lang/String;)V

    throw v1

    :cond_f
    invoke-static {v3}, Lbz0;->d0(Ljava/lang/String;)V

    throw v1

    :cond_10
    invoke-static {v3}, Lbz0;->d0(Ljava/lang/String;)V

    throw v1

    :cond_11
    invoke-static {v3}, Lbz0;->d0(Ljava/lang/String;)V

    throw v1

    :cond_12
    invoke-static {v3}, Lbz0;->d0(Ljava/lang/String;)V

    throw v1

    :cond_13
    invoke-static {v3}, Lbz0;->d0(Ljava/lang/String;)V

    throw v1

    :cond_14
    invoke-static {v2}, Lbz0;->d0(Ljava/lang/String;)V

    throw v1

    :cond_15
    :goto_6
    invoke-super {p0}, Landroid/app/Activity;->onDestroy()V

    return-void
.end method

.method public final onPause()V
    .locals 3

    invoke-super {p0}, Landroid/app/Activity;->onPause()V

    iget-object v0, p0, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->f:Landroid/webkit/WebView;

    if-nez v0, :cond_0

    return-void

    :cond_0
    const/4 v1, 0x0

    const-string v2, "webView"

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Landroid/webkit/WebView;->onPause()V

    iget-object v0, p0, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->f:Landroid/webkit/WebView;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroid/webkit/WebView;->pauseTimers()V

    return-void

    :cond_1
    invoke-static {v2}, Lbz0;->d0(Ljava/lang/String;)V

    throw v1

    :cond_2
    invoke-static {v2}, Lbz0;->d0(Ljava/lang/String;)V

    throw v1
.end method

.method public final onResume()V
    .locals 3

    invoke-super {p0}, Landroid/app/Activity;->onResume()V

    iget-object v0, p0, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->f:Landroid/webkit/WebView;

    if-nez v0, :cond_0

    return-void

    :cond_0
    const/4 v1, 0x0

    const-string v2, "webView"

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Landroid/webkit/WebView;->onResume()V

    iget-object v0, p0, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->f:Landroid/webkit/WebView;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroid/webkit/WebView;->resumeTimers()V

    return-void

    :cond_1
    invoke-static {v2}, Lbz0;->d0(Ljava/lang/String;)V

    throw v1

    :cond_2
    invoke-static {v2}, Lbz0;->d0(Ljava/lang/String;)V

    throw v1
.end method
