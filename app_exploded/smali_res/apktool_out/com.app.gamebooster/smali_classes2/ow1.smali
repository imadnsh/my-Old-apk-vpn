.class public final Low1;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:Lpw1;


# virtual methods
.method public postMessage(Ljava/lang/String;)V
    .locals 3
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    iget-object v0, p0, Low1;->a:Lpw1;

    invoke-virtual {v0}, Lpw1;->getMessagingEnabled()Z

    move-result v1

    if-eqz v1, :cond_0

    new-instance v1, Lc01;

    const/16 v2, 0x14

    invoke-direct {v1, v2, p0, p1}, Lc01;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v0, v1}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    return-void

    :cond_0
    const-string p1, "RNCWebViewBridge"

    const-string v0, "ReactNativeWebView.postMessage method was called but messaging is disabled. Pass an onMessage handler to the WebView."

    invoke-static {p1, v0}, Lv50;->s(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method
