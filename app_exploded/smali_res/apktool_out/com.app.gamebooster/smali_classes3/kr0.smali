.class public final synthetic Lkr0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;I)V
    .locals 0

    iput p2, p0, Lkr0;->a:I

    iput-object p1, p0, Lkr0;->b:Ljava/lang/String;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    iget v0, p0, Lkr0;->a:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;

    const-string v0, "it"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "json"

    iget-object v1, p0, Lkr0;->b:Ljava/lang/String;

    invoke-static {v1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p1, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->c:Ljs2;

    const-string v2, "options"

    const/4 v3, 0x0

    if-eqz v0, :cond_3

    iget-object v0, v0, Ljs2;->t:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p1, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->c:Ljs2;

    if-eqz v0, :cond_2

    iget-object v0, v0, Ljs2;->t:Ljava/lang/String;

    invoke-static {v1}, Lorg/json/JSONObject;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object p1, p1, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->f:Landroid/webkit/WebView;

    if-eqz p1, :cond_1

    const-string v2, "; if (h && typeof h.onMessage === \'function\') { h.onMessage("

    const-string v4, "); } })();"

    const-string v5, "(function(){ var h = window."

    invoke-static {v5, v0, v2, v1, v4}, LLz;->k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0, v3}, Landroid/webkit/WebView;->evaluateJavascript(Ljava/lang/String;Landroid/webkit/ValueCallback;)V

    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :cond_1
    const-string p1, "webView"

    invoke-static {p1}, Lbz0;->d0(Ljava/lang/String;)V

    throw v3

    :cond_2
    invoke-static {v2}, Lbz0;->d0(Ljava/lang/String;)V

    throw v3

    :cond_3
    invoke-static {v2}, Lbz0;->d0(Ljava/lang/String;)V

    throw v3

    :pswitch_0
    check-cast p1, LYP1;

    iget-object v0, p0, Lkr0;->b:Ljava/lang/String;

    invoke-static {p1, v0}, LWP1;->b(LYP1;Ljava/lang/String;)V

    const/4 v0, 0x5

    invoke-static {p1, v0}, LWP1;->d(LYP1;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
