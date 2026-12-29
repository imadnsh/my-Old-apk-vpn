.class public final Lkw1;
.super Landroid/webkit/WebViewClient;
.source "SourceFile"


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    iput p2, p0, Lkw1;->a:I

    iput-object p1, p0, Lkw1;->b:Ljava/lang/Object;

    invoke-direct {p0}, Landroid/webkit/WebViewClient;-><init>()V

    return-void
.end method

.method public static safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 1
    .param p0, "p0"    # Landroid/content/Context;
    .param p1, "p1"    # Landroid/content/Intent;

    const-string v0, "SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V"

    invoke-static {v0}, Lcom/safedk/android/utils/Logger;->d(Ljava/lang/String;)I

    if-nez p1, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0, p1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    return-void
.end method


# virtual methods
.method public doUpdateVisitedHistory(Landroid/webkit/WebView;Ljava/lang/String;Z)V
    .locals 4

    iget v0, p0, Lkw1;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0, p1, p2, p3}, Landroid/webkit/WebViewClient;->doUpdateVisitedHistory(Landroid/webkit/WebView;Ljava/lang/String;Z)V

    return-void

    :pswitch_0
    iget-object v0, p0, Lkw1;->b:Ljava/lang/Object;

    check-cast v0, Ldz2;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "ProbeWebView::doUpdateVisitedHistory:"

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "<URL>"

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v3, v0, Ldz2;->b:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    iput-object v1, v0, Ldz2;->b:Ljava/lang/String;

    invoke-super {p0, p1, p2, p3}, Landroid/webkit/WebViewClient;->doUpdateVisitedHistory(Landroid/webkit/WebView;Ljava/lang/String;Z)V

    return-void

    :pswitch_data_0
    .packed-switch 0x4
        :pswitch_0
    .end packed-switch
.end method

.method public onLoadResource(Landroid/webkit/WebView;Ljava/lang/String;)V
    .locals 2

    iget v0, p0, Lkw1;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0, p1, p2}, Landroid/webkit/WebViewClient;->onLoadResource(Landroid/webkit/WebView;Ljava/lang/String;)V

    return-void

    :pswitch_0
    iget-object v0, p0, Lkw1;->b:Ljava/lang/Object;

    check-cast v0, Ldz2;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    invoke-super {p0, p1, p2}, Landroid/webkit/WebViewClient;->onLoadResource(Landroid/webkit/WebView;Ljava/lang/String;)V

    new-instance p1, Ljava/lang/StringBuilder;

    const-string v1, "ProbeWebView::onLoadResource:"

    invoke-direct {p1, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    iget-object p1, v0, Ldz2;->d:Ljava/util/ArrayList;

    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-static {p2}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object p1

    iget-object p2, v0, Ldz2;->c:Ljava/util/HashSet;

    invoke-virtual {p1}, Landroid/net/Uri;->getHost()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, p1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x4
        :pswitch_0
    .end packed-switch
.end method

.method public onPageCommitVisible(Landroid/webkit/WebView;Ljava/lang/String;)V
    .locals 3

    iget v0, p0, Lkw1;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0, p1, p2}, Landroid/webkit/WebViewClient;->onPageCommitVisible(Landroid/webkit/WebView;Ljava/lang/String;)V

    return-void

    :pswitch_0
    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "url"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lkw1;->b:Ljava/lang/Object;

    check-cast v0, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;

    iget-object v0, v0, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->h:LIr2;

    if-eqz v0, :cond_0

    iput-object p2, v0, LIr2;->b:Ljava/lang/String;

    :cond_0
    iget-object v0, p0, Lkw1;->b:Ljava/lang/Object;

    check-cast v0, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;

    invoke-static {v0, p1}, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->e(Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;Landroid/webkit/WebView;)V

    iget-object v0, p0, Lkw1;->b:Ljava/lang/Object;

    check-cast v0, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;

    iget-object v1, v0, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->c:Ljs2;

    const/4 v2, 0x0

    if-eqz v1, :cond_3

    iget-boolean v1, v1, Ljs2;->s:Z

    if-eqz v1, :cond_2

    iget-object v0, v0, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->d:LRQ1;

    if-eqz v0, :cond_1

    iget-object v0, v0, LRQ1;->c:Ljava/lang/Object;

    check-cast v0, Ljava/util/ArrayList;

    invoke-static {p2, v0}, LRQ1;->n(Ljava/lang/String;Ljava/util/ArrayList;)Z

    move-result p2

    if-nez p2, :cond_2

    iget-object p2, p0, Lkw1;->b:Ljava/lang/Object;

    check-cast p2, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;

    iget-object p2, p2, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->k:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v0, 0x0

    const/4 v1, 0x1

    invoke-virtual {p2, v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    move-result p2

    if-eqz p2, :cond_2

    invoke-virtual {p1}, Landroid/webkit/WebView;->clearHistory()V

    goto :goto_0

    :cond_1
    const-string p1, "policy"

    invoke-static {p1}, Lbz0;->d0(Ljava/lang/String;)V

    throw v2

    :cond_2
    :goto_0
    return-void

    :cond_3
    const-string p1, "options"

    invoke-static {p1}, Lbz0;->d0(Ljava/lang/String;)V

    throw v2

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method

.method public onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V
    .locals 3

    iget v0, p0, Lkw1;->a:I

    sparse-switch v0, :sswitch_data_0

    invoke-super {p0, p1, p2}, Landroid/webkit/WebViewClient;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V

    return-void

    :sswitch_0
    iget-object v0, p0, Lkw1;->b:Ljava/lang/Object;

    check-cast v0, Ldz2;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-super {p0, p1, p2}, Landroid/webkit/WebViewClient;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "ProbeWebView::onPageFinished:"

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    iget-object v0, v0, Ldz2;->b:Ljava/lang/String;

    invoke-virtual {v0, p2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result p2

    if-eqz p2, :cond_0

    const-string p2, "(function() {if (!(\'performance\' in window) || !(\'timing\' in window.performance) || !(\'navigation\' in window.performance)) return \'|ERROR:Performance API is not supported\';var result = \'\';var timing = window.performance.timing;"

    const-string v0, "try{ var PNT = performance.getEntriesByType(\'navigation\')[0].toJSON(); result += \'|PNT=[PNT_START]\' + JSON.stringify(PNT) + \'[PNT_END]\'; }catch{}"

    invoke-static {p2, v0}, LLz;->j(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    const-string v0, "if ((timing.domainLookupEnd-timing.domainLookupStart>5)) result += \'|dnsLookup=\'+(timing.domainLookupEnd-timing.domainLookupStart);"

    invoke-static {p2, v0}, LLz;->j(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    const-string v0, "if ((timing.connectStart != 0) && (timing.connectEnd != 0)) result += \'|initialConnection=\'+(timing.connectEnd-timing.connectStart);"

    invoke-static {p2, v0}, LLz;->j(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    const-string v0, "if ((timing.secureConnectionStart != 0) && (timing.connectEnd != 0)) result += \'|sslNegotiation=\'+(timing.connectEnd-timing.secureConnectionStart);"

    invoke-static {p2, v0}, LLz;->j(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    const-string v0, "if (timing.responseStart != 0) result += \'|TTFB=\'+(timing.responseStart-timing.navigationStart);"

    invoke-static {p2, v0}, LLz;->j(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    const-string v0, "if ((timing.responseStart != 0) && (timing.responseEnd != 0)) result += \'|contentDownload=\'+(timing.responseEnd-timing.responseStart);"

    invoke-static {p2, v0}, LLz;->j(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    const-string v0, "if (timing.domContentLoadedEventStart != 0) result += \'|domContentLoadedStart=\'+(timing.domContentLoadedEventStart-timing.navigationStart);"

    invoke-static {p2, v0}, LLz;->j(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    const-string v0, "if (timing.domContentLoadedEventEnd != 0) result += \'|domContentLoadedEnd=\'+(timing.domContentLoadedEventEnd-timing.navigationStart);"

    invoke-static {p2, v0}, LLz;->j(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    const-string v0, "if (timing.loadEventStart != 0) result += \'|loadEventStart=\'+(timing.loadEventStart-timing.navigationStart);"

    invoke-static {p2, v0}, LLz;->j(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    const-string v0, "if (timing.loadEventEnd != 0) result += \'|loadEventEnd=\'+(timing.loadEventEnd-timing.navigationStart);"

    invoke-static {p2, v0}, LLz;->j(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    const-string v0, "if (timing.domComplete != 0) result += \'|documentComplete=\'+(timing.domComplete-timing.navigationStart);"

    invoke-static {p2, v0}, LLz;->j(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    const-string v0, "if ((timing.domContentLoadedEventEnd != 0) || (timing.loadEventEnd != 0)) window.SPEEDCHECKEROBJECT.SetResult(result);"

    invoke-static {p2, v0}, LLz;->j(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    const-string v0, "return result;"

    invoke-static {p2, v0}, LLz;->j(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    const-string/jumbo v0, "})();void(0);"

    invoke-static {p2, v0}, LLz;->j(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "javascript:"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Landroid/webkit/WebView;->loadUrl(Ljava/lang/String;)V

    :cond_0
    return-void

    :sswitch_1
    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "url"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lkw1;->b:Ljava/lang/Object;

    check-cast v0, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;

    iget-object v0, v0, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->h:LIr2;

    if-eqz v0, :cond_1

    iput-object p2, v0, LIr2;->b:Ljava/lang/String;

    :cond_1
    iget-object v0, p0, Lkw1;->b:Ljava/lang/Object;

    check-cast v0, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;

    invoke-static {v0, p1}, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->e(Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;Landroid/webkit/WebView;)V

    iget-object v0, p0, Lkw1;->b:Ljava/lang/Object;

    check-cast v0, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;

    invoke-virtual {v0}, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->h()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1}, Landroid/webkit/WebView;->canGoBack()Z

    move-result p1

    sget-object v1, LNr2;->a:Ljava/lang/ref/WeakReference;

    if-eqz v1, :cond_2

    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/app/gamebooster/turbomodule/webview/NativeWebViewModule;

    goto :goto_0

    :cond_2
    const/4 v1, 0x0

    :goto_0
    if-nez v1, :cond_3

    const-string p1, "NativeWebView"

    const-string p2, "emit navigation: module is gone, event dropped"

    invoke-static {p1, p2}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_1

    :cond_3
    const/4 v2, 0x0

    invoke-virtual {v1, v0, p2, v2, p1}, Lcom/app/gamebooster/turbomodule/webview/NativeWebViewModule;->dispatchNavigation$app_productionRelease(Ljava/lang/String;Ljava/lang/String;ZZ)V

    :goto_1
    return-void

    :sswitch_data_0
    .sparse-switch
        0x1 -> :sswitch_1
        0x4 -> :sswitch_0
    .end sparse-switch
.end method

.method public onPageStarted(Landroid/webkit/WebView;Ljava/lang/String;Landroid/graphics/Bitmap;)V
    .locals 2

    iget v0, p0, Lkw1;->a:I

    sparse-switch v0, :sswitch_data_0

    invoke-super {p0, p1, p2, p3}, Landroid/webkit/WebViewClient;->onPageStarted(Landroid/webkit/WebView;Ljava/lang/String;Landroid/graphics/Bitmap;)V

    return-void

    :sswitch_0
    iget-object v0, p0, Lkw1;->b:Ljava/lang/Object;

    check-cast v0, Ldz2;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    invoke-super {p0, p1, p2, p3}, Landroid/webkit/WebViewClient;->onPageStarted(Landroid/webkit/WebView;Ljava/lang/String;Landroid/graphics/Bitmap;)V

    const-string p1, "<URL>"

    invoke-static {p1, p2}, Lvk;->m(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    new-instance p3, Ljava/lang/StringBuilder;

    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v1, v0, Ldz2;->b:Ljava/lang/String;

    invoke-virtual {p3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    iput-object p1, v0, Ldz2;->b:Ljava/lang/String;

    new-instance p1, Ljava/lang/StringBuilder;

    const-string p3, "ProbeWebView::onPageStarted:"

    invoke-direct {p1, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    return-void

    :sswitch_1
    const-string p3, "view"

    invoke-static {p1, p3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p3, "url"

    invoke-static {p2, p3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p3, p0, Lkw1;->b:Ljava/lang/Object;

    check-cast p3, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;

    iget-object p3, p3, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->h:LIr2;

    if-eqz p3, :cond_0

    iput-object p2, p3, LIr2;->b:Ljava/lang/String;

    :cond_0
    iget-object p3, p0, Lkw1;->b:Ljava/lang/Object;

    check-cast p3, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;

    invoke-virtual {p3}, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->h()Ljava/lang/String;

    move-result-object p3

    invoke-virtual {p1}, Landroid/webkit/WebView;->canGoBack()Z

    move-result p1

    sget-object v0, LNr2;->a:Ljava/lang/ref/WeakReference;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/app/gamebooster/turbomodule/webview/NativeWebViewModule;

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    if-nez v0, :cond_2

    const-string p1, "NativeWebView"

    const-string p2, "emit navigation: module is gone, event dropped"

    invoke-static {p1, p2}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_1

    :cond_2
    const/4 v1, 0x1

    invoke-virtual {v0, p3, p2, v1, p1}, Lcom/app/gamebooster/turbomodule/webview/NativeWebViewModule;->dispatchNavigation$app_productionRelease(Ljava/lang/String;Ljava/lang/String;ZZ)V

    :goto_1
    return-void

    nop

    :sswitch_data_0
    .sparse-switch
        0x1 -> :sswitch_1
        0x4 -> :sswitch_0
    .end sparse-switch
.end method

.method public onReceivedError(Landroid/webkit/WebView;ILjava/lang/String;Ljava/lang/String;)V
    .locals 1

    iget v0, p0, Lkw1;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0, p1, p2, p3, p4}, Landroid/webkit/WebViewClient;->onReceivedError(Landroid/webkit/WebView;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    .line 21
    :pswitch_0
    iget-object v0, p0, Lkw1;->b:Ljava/lang/Object;

    check-cast v0, Ldz2;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 22
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    invoke-super {p0, p1, p2, p3, p4}, Landroid/webkit/WebViewClient;->onReceivedError(Landroid/webkit/WebView;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x4
        :pswitch_0
    .end packed-switch
.end method

.method public onReceivedError(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;Landroid/webkit/WebResourceError;)V
    .locals 3

    iget v0, p0, Lkw1;->a:I

    sparse-switch v0, :sswitch_data_0

    invoke-super {p0, p1, p2, p3}, Landroid/webkit/WebViewClient;->onReceivedError(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;Landroid/webkit/WebResourceError;)V

    return-void

    .line 1
    :sswitch_0
    iget-object v0, p0, Lkw1;->b:Ljava/lang/Object;

    check-cast v0, Ldz2;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 2
    invoke-super {p0, p1, p2, p3}, Landroid/webkit/WebViewClient;->onReceivedError(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;Landroid/webkit/WebResourceError;)V

    .line 3
    iget-object p1, v0, Ldz2;->e:Ljava/util/ArrayList;

    .line 4
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-interface {p2}, Landroid/webkit/WebResourceRequest;->getUrl()Landroid/net/Uri;

    move-result-object p2

    invoke-virtual {p2}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, "#"

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Landroid/webkit/WebResourceError;->getDescription()Ljava/lang/CharSequence;

    move-result-object p2

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void

    .line 5
    :sswitch_1
    iget-object v0, p0, Lkw1;->b:Ljava/lang/Object;

    check-cast v0, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;

    const-string v1, "view"

    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "request"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "error"

    invoke-static {p3, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-interface {p2}, Landroid/webkit/WebResourceRequest;->isForMainFrame()Z

    move-result p1

    if-nez p1, :cond_0

    goto :goto_1

    .line 7
    :cond_0
    invoke-interface {p2}, Landroid/webkit/WebResourceRequest;->getUrl()Landroid/net/Uri;

    move-result-object p1

    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object p1

    const-string p2, "toString(...)"

    invoke-static {p1, p2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    iget-object p2, v0, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->d:LRQ1;

    const/4 v1, 0x0

    if-eqz p2, :cond_8

    .line 9
    iget-object p2, p2, LRQ1;->c:Ljava/lang/Object;

    check-cast p2, Ljava/util/ArrayList;

    invoke-static {p1, p2}, LRQ1;->n(Ljava/lang/String;Ljava/util/ArrayList;)Z

    move-result p2

    if-eqz p2, :cond_1

    .line 10
    iget-object p2, v0, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->j:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 11
    invoke-virtual {p2}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result p2

    if-eqz p2, :cond_1

    goto :goto_1

    .line 12
    :cond_1
    invoke-virtual {p3}, Landroid/webkit/WebResourceError;->getDescription()Ljava/lang/CharSequence;

    move-result-object p2

    if-eqz p2, :cond_2

    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    goto :goto_0

    :cond_2
    move-object p2, v1

    :goto_0
    if-nez p2, :cond_3

    const-string p2, ""

    .line 13
    :cond_3
    iget-boolean v2, v0, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->l:Z

    if-nez v2, :cond_5

    .line 14
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result p1

    if-nez p1, :cond_4

    const-string p2, "The page failed to load."

    .line 15
    :cond_4
    const-string p1, "WEBVIEW_INITIAL_LOAD_FAILED"

    invoke-virtual {v0, p1, p2}, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->f(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_1

    .line 16
    :cond_5
    invoke-virtual {v0}, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->h()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p3}, Landroid/webkit/WebResourceError;->getErrorCode()I

    move-result p3

    .line 17
    sget-object v2, LNr2;->a:Ljava/lang/ref/WeakReference;

    if-eqz v2, :cond_6

    invoke-virtual {v2}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/app/gamebooster/turbomodule/webview/NativeWebViewModule;

    :cond_6
    if-nez v1, :cond_7

    .line 18
    const-string p1, "NativeWebView"

    const-string p2, "emit error: module is gone, event dropped"

    invoke-static {p1, p2}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_1

    .line 19
    :cond_7
    invoke-virtual {v1, v0, p1, p3, p2}, Lcom/app/gamebooster/turbomodule/webview/NativeWebViewModule;->dispatchError$app_productionRelease(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V

    :goto_1
    return-void

    .line 20
    :cond_8
    const-string p1, "policy"

    invoke-static {p1}, Lbz0;->d0(Ljava/lang/String;)V

    throw v1

    :sswitch_data_0
    .sparse-switch
        0x1 -> :sswitch_1
        0x4 -> :sswitch_0
    .end sparse-switch
.end method

.method public onReceivedHttpError(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;Landroid/webkit/WebResourceResponse;)V
    .locals 1

    iget v0, p0, Lkw1;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0, p1, p2, p3}, Landroid/webkit/WebViewClient;->onReceivedHttpError(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;Landroid/webkit/WebResourceResponse;)V

    return-void

    :pswitch_0
    iget-object v0, p0, Lkw1;->b:Ljava/lang/Object;

    check-cast v0, Ldz2;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    invoke-super {p0, p1, p2, p3}, Landroid/webkit/WebViewClient;->onReceivedHttpError(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;Landroid/webkit/WebResourceResponse;)V

    iget-object p1, v0, Ldz2;->e:Ljava/util/ArrayList;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-interface {p2}, Landroid/webkit/WebResourceRequest;->getUrl()Landroid/net/Uri;

    move-result-object p2

    invoke-virtual {p2}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, "#"

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Landroid/webkit/WebResourceResponse;->getStatusCode()I

    move-result p2

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x4
        :pswitch_0
    .end packed-switch
.end method

.method public onRenderProcessGone(Landroid/webkit/WebView;Landroid/webkit/RenderProcessGoneDetail;)Z
    .locals 2

    iget v0, p0, Lkw1;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0, p1, p2}, Landroid/webkit/WebViewClient;->onRenderProcessGone(Landroid/webkit/WebView;Landroid/webkit/RenderProcessGoneDetail;)Z

    move-result p1

    return p1

    :pswitch_0
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "WebView renderer gone: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, "for WebView: "

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    const-string v0, "NativeBridge"

    invoke-static {v0, p2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    iget-object p2, p0, Lkw1;->b:Ljava/lang/Object;

    check-cast p2, LAx2;

    invoke-virtual {p2}, LI5;->h()Landroid/webkit/WebView;

    move-result-object v1

    if-ne v1, p1, :cond_0

    const-string v1, "Deallocating the Native bridge as it is unusable. No further events will be generated for this session."

    invoke-static {v0, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    new-instance v0, Lkr2;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p2, LI5;->e:Ljava/lang/Object;

    :cond_0
    invoke-virtual {p1}, Landroid/webkit/WebView;->destroy()V

    :goto_0
    const/4 p1, 0x1

    return p1

    :pswitch_1
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "WebView renderer gone: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, "for WebView: "

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    const-string v0, "NativeBridge"

    invoke-static {v0, p2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    iget-object p2, p0, Lkw1;->b:Ljava/lang/Object;

    check-cast p2, Lkx2;

    invoke-virtual {p2}, LI5;->h()Landroid/webkit/WebView;

    move-result-object v1

    if-ne v1, p1, :cond_1

    const-string v1, "Deallocating the Native bridge as it is unusable. No further events will be generated for this session."

    invoke-static {v0, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    new-instance v0, Lkr2;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p2, LI5;->e:Ljava/lang/Object;

    :cond_1
    invoke-virtual {p1}, Landroid/webkit/WebView;->destroy()V

    goto :goto_0

    nop

    :pswitch_data_0
    .packed-switch 0x2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public shouldInterceptRequest(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Landroid/webkit/WebResourceResponse;
    .locals 1

    iget v0, p0, Lkw1;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0, p1, p2}, Landroid/webkit/WebViewClient;->shouldInterceptRequest(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Landroid/webkit/WebResourceResponse;

    move-result-object p1

    return-object p1

    .line 4
    :pswitch_0
    iget-object v0, p0, Lkw1;->b:Ljava/lang/Object;

    check-cast v0, Ldz2;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-super {p0, p1, p2}, Landroid/webkit/WebViewClient;->shouldInterceptRequest(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Landroid/webkit/WebResourceResponse;

    move-result-object p1

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x4
        :pswitch_0
    .end packed-switch
.end method

.method public shouldInterceptRequest(Landroid/webkit/WebView;Ljava/lang/String;)Landroid/webkit/WebResourceResponse;
    .locals 1

    iget v0, p0, Lkw1;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0, p1, p2}, Landroid/webkit/WebViewClient;->shouldInterceptRequest(Landroid/webkit/WebView;Ljava/lang/String;)Landroid/webkit/WebResourceResponse;

    move-result-object p1

    return-object p1

    .line 1
    :pswitch_0
    iget-object v0, p0, Lkw1;->b:Ljava/lang/Object;

    check-cast v0, Ldz2;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 2
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    invoke-super {p0, p1, p2}, Landroid/webkit/WebViewClient;->shouldInterceptRequest(Landroid/webkit/WebView;Ljava/lang/String;)Landroid/webkit/WebResourceResponse;

    move-result-object p1

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x4
        :pswitch_0
    .end packed-switch
.end method

.method public shouldOverrideUrlLoading(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Z
    .locals 7

    iget v0, p0, Lkw1;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0, p1, p2}, Landroid/webkit/WebViewClient;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Z

    move-result p1

    return p1

    :pswitch_0
    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "request"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-interface {p2}, Landroid/webkit/WebResourceRequest;->getUrl()Landroid/net/Uri;

    move-result-object p1

    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object p1

    const-string p2, "toString(...)"

    invoke-static {p1, p2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    iget-object p2, p0, Lkw1;->b:Ljava/lang/Object;

    check-cast p2, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;

    .line 8
    iget-object v0, p2, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->d:LRQ1;

    .line 9
    const-string v1, "policy"

    const/4 v2, 0x0

    if-eqz v0, :cond_a

    .line 10
    iget-object v0, v0, LRQ1;->a:Ljava/lang/Object;

    check-cast v0, Ljava/util/ArrayList;

    invoke-static {p1, v0}, LRQ1;->n(Ljava/lang/String;Ljava/util/ArrayList;)Z

    move-result v0

    const/4 v3, 0x1

    if-eqz v0, :cond_0

    goto/16 :goto_1

    .line 11
    :cond_0
    iget-object v0, p2, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->d:LRQ1;

    if-eqz v0, :cond_9

    .line 12
    iget-object v0, v0, LRQ1;->b:Ljava/lang/Object;

    check-cast v0, Ljava/util/ArrayList;

    invoke-static {p1, v0}, LRQ1;->n(Ljava/lang/String;Ljava/util/ArrayList;)Z

    move-result v0

    .line 13
    const-string v4, "NativeWebView"

    if-eqz v0, :cond_1

    .line 14
    :try_start_0
    new-instance v0, Landroid/content/Intent;

    const-string v1, "android.intent.action.VIEW"

    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object p1

    invoke-direct {v0, v1, p1}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    invoke-static {p2, v0}, Lkw1;->safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Landroid/content/Context;Landroid/content/Intent;)V

    .line 15
    sget-object p1, LTi2;->a:LTi2;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    .line 16
    invoke-static {p1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object p1

    .line 17
    :goto_0
    invoke-static {p1}, LjI1;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object p1

    if-eqz p1, :cond_6

    .line 18
    const-string p2, "Failed to open a URL externally"

    invoke-static {v4, p2, p1}, Lio/sentry/android/core/S;->A(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    goto :goto_1

    .line 19
    :cond_1
    iget-object v0, p2, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->d:LRQ1;

    if-eqz v0, :cond_8

    .line 20
    iget-object v0, v0, LRQ1;->c:Ljava/lang/Object;

    check-cast v0, Ljava/util/ArrayList;

    invoke-static {p1, v0}, LRQ1;->n(Ljava/lang/String;Ljava/util/ArrayList;)Z

    move-result v0

    const/4 v5, 0x0

    if-eqz v0, :cond_2

    .line 21
    iget-object p1, p2, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->j:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 22
    invoke-virtual {p1, v3}, Ljava/util/concurrent/atomic/AtomicBoolean;->getAndSet(Z)Z

    move-result p1

    if-eqz p1, :cond_5

    .line 23
    const-string p1, "Blocked a duplicate single-load navigation"

    invoke-static {v4, p1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_1

    .line 24
    :cond_2
    iget-object v0, p2, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->d:LRQ1;

    if-eqz v0, :cond_7

    .line 25
    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {p1, v1}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v1

    const-string v4, "toLowerCase(...)"

    invoke-static {v1, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    iget-object v0, v0, LRQ1;->d:Ljava/lang/Object;

    check-cast v0, Ljava/util/ArrayList;

    .line 27
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_4

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    move-object v6, v4

    check-cast v6, Ljava/lang/String;

    .line 28
    invoke-static {v1, v6, v5}, Lx12;->y0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v6

    if-eqz v6, :cond_3

    move-object v2, v4

    .line 29
    :cond_4
    check-cast v2, Ljava/lang/String;

    if-eqz v2, :cond_5

    .line 30
    const-string v0, "closePatternMatched"

    .line 31
    invoke-virtual {p2, v0, p1, v2}, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->g(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_1

    :cond_5
    move v3, v5

    :cond_6
    :goto_1
    return v3

    .line 32
    :cond_7
    invoke-static {v1}, Lbz0;->d0(Ljava/lang/String;)V

    throw v2

    .line 33
    :cond_8
    invoke-static {v1}, Lbz0;->d0(Ljava/lang/String;)V

    throw v2

    .line 34
    :cond_9
    invoke-static {v1}, Lbz0;->d0(Ljava/lang/String;)V

    throw v2

    .line 35
    :cond_a
    invoke-static {v1}, Lbz0;->d0(Ljava/lang/String;)V

    throw v2

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method

.method public shouldOverrideUrlLoading(Landroid/webkit/WebView;Ljava/lang/String;)Z
    .locals 6

    iget v0, p0, Lkw1;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0, p1, p2}, Landroid/webkit/WebViewClient;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Ljava/lang/String;)Z

    move-result p1

    return p1

    .line 1
    :pswitch_0
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v3

    .line 2
    const-string p1, "targetUrl"

    invoke-interface {v3, p1, p2}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 3
    iget-object p1, p0, Lkw1;->b:Ljava/lang/Object;

    check-cast p1, Landroid/webkit/WebView;

    move-object p2, p1

    check-cast p2, Lpw1;

    new-instance v0, Lsy1;

    .line 4
    invoke-static {p1}, LLV1;->F(Landroid/view/View;)I

    move-result v1

    invoke-static {p1}, LAw1;->a(Landroid/webkit/WebView;)I

    move-result v2

    const/16 v4, 0x9

    const/4 v5, 0x0

    invoke-direct/range {v0 .. v5}, Lsy1;-><init>(IILcom/facebook/react/bridge/WritableMap;IZ)V

    .line 5
    invoke-virtual {p2, p1, v0}, Lpw1;->a(Landroid/webkit/WebView;Ld20;)V

    const/4 p1, 0x1

    return p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
