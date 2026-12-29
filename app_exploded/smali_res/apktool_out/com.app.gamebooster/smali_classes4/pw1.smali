.class public final Lpw1;
.super Landroid/webkit/WebView;
.source "SourceFile"

# interfaces
.implements Lcom/facebook/react/bridge/LifecycleEventListener;


# instance fields
.field public a:Ljava/lang/String;

.field public b:Ljava/lang/String;

.field public c:Low1;

.field public d:LK71;

.field public e:Z

.field public f:Ljava/lang/String;

.field public g:Lcom/reactnativecommunity/webview/RNCWebViewMessagingModule;

.field public h:Lcom/reactnativecommunity/webview/a;

.field public i:Z

.field public j:Lie1;

.field public k:Z

.field public l:Z

.field public m:LCU1;

.field public n:Ljava/util/List;

.field public o:Landroid/webkit/WebChromeClient;

.field public p:Ljava/lang/String;


# virtual methods
.method public final a(Landroid/webkit/WebView;Ld20;)V
    .locals 1

    invoke-virtual {p0}, Lpw1;->getThemedReactContext()LS92;

    move-result-object v0

    invoke-static {p1}, LAw1;->a(Landroid/webkit/WebView;)I

    move-result p1

    invoke-static {v0, p1}, LLV1;->z(Lcom/facebook/react/bridge/ReactContext;I)Lcom/facebook/react/uimanager/events/EventDispatcher;

    move-result-object p1

    invoke-interface {p1, p2}, Lcom/facebook/react/uimanager/events/EventDispatcher;->g(Ld20;)V

    return-void
.end method

.method public final b()V
    .locals 5

    invoke-virtual {p0}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    move-result-object v0

    invoke-virtual {v0}, Landroid/webkit/WebSettings;->getJavaScriptEnabled()Z

    move-result v0

    if-eqz v0, :cond_1

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "(function(){\n    window.ReactNativeWebView = window.ReactNativeWebView || {};\n    window.ReactNativeWebView.injectedObjectJson = function () { return "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Lpw1;->p:Ljava/lang/String;

    const/4 v2, 0x0

    if-nez v1, :cond_0

    move-object v1, v2

    goto :goto_0

    :cond_0
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v3, "`"

    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v4, p0, Lpw1;->p:Ljava/lang/String;

    invoke-static {v4, v3, v1}, LLz;->l(Ljava/lang/String;Ljava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    move-result-object v1

    :goto_0
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "; };\n})();"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0, v2}, Landroid/webkit/WebView;->evaluateJavascript(Ljava/lang/String;Landroid/webkit/ValueCallback;)V

    :cond_1
    return-void
.end method

.method public final c(Ljava/lang/String;Ljava/lang/String;)V
    .locals 9

    invoke-virtual {p0}, Lpw1;->getThemedReactContext()LS92;

    iget-object v0, p0, Lpw1;->h:Lcom/reactnativecommunity/webview/a;

    if-eqz v0, :cond_0

    new-instance v1, LMu;

    const/4 v6, 0x2

    move-object v3, p0

    move-object v2, p0

    move-object v5, p1

    move-object v4, p2

    invoke-direct/range {v1 .. v6}, LMu;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {p0, v1}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    return-void

    :cond_0
    move-object v2, p0

    move-object v5, p1

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v6

    const-string p1, "data"

    invoke-interface {v6, p1, v5}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    iget-object p1, v2, Lpw1;->g:Lcom/reactnativecommunity/webview/RNCWebViewMessagingModule;

    if-eqz p1, :cond_1

    new-instance p1, Lcom/facebook/react/bridge/WritableNativeMap;

    invoke-direct {p1}, Lcom/facebook/react/bridge/WritableNativeMap;-><init>()V

    const-string p2, "nativeEvent"

    invoke-virtual {p1, p2, v6}, Lcom/facebook/react/bridge/WritableNativeMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    const-string p2, "messagingModuleName"

    iget-object v0, v2, Lpw1;->f:Ljava/lang/String;

    invoke-virtual {p1, p2, v0}, Lcom/facebook/react/bridge/WritableNativeMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    iget-object p2, v2, Lpw1;->g:Lcom/reactnativecommunity/webview/RNCWebViewMessagingModule;

    invoke-interface {p2, p1}, Lcom/reactnativecommunity/webview/RNCWebViewMessagingModule;->onMessage(Lcom/facebook/react/bridge/WritableMap;)V

    return-void

    :cond_1
    new-instance v3, Lsy1;

    invoke-static {p0}, LLV1;->F(Landroid/view/View;)I

    move-result v4

    invoke-static {p0}, LAw1;->a(Landroid/webkit/WebView;)I

    move-result v5

    const/16 v7, 0x8

    const/4 v8, 0x0

    invoke-direct/range {v3 .. v8}, Lsy1;-><init>(IILcom/facebook/react/bridge/WritableMap;IZ)V

    invoke-virtual {p0, p0, v3}, Lpw1;->a(Landroid/webkit/WebView;Ld20;)V

    return-void
.end method

.method public final destroy()V
    .locals 1

    iget-object v0, p0, Lpw1;->o:Landroid/webkit/WebChromeClient;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/webkit/WebChromeClient;->onHideCustomView()V

    :cond_0
    invoke-super {p0}, Landroid/webkit/WebView;->destroy()V

    return-void
.end method

.method public getMessagingEnabled()Z
    .locals 1

    iget-boolean v0, p0, Lpw1;->e:Z

    return v0
.end method

.method public getRNCWebViewClient()Lcom/reactnativecommunity/webview/a;
    .locals 1

    iget-object v0, p0, Lpw1;->h:Lcom/reactnativecommunity/webview/a;

    return-object v0
.end method

.method public getReactApplicationContext()Lcom/facebook/react/bridge/ReactApplicationContext;
    .locals 1

    invoke-virtual {p0}, Lpw1;->getThemedReactContext()LS92;

    move-result-object v0

    iget-object v0, v0, LS92;->a:Lcom/facebook/react/bridge/ReactApplicationContext;

    return-object v0
.end method

.method public getThemedReactContext()LS92;
    .locals 1

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    check-cast v0, LS92;

    return-object v0
.end method

.method public getWebChromeClient()Landroid/webkit/WebChromeClient;
    .locals 1

    iget-object v0, p0, Lpw1;->o:Landroid/webkit/WebChromeClient;

    return-object v0
.end method

.method public final onHostDestroy()V
    .locals 1

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Lpw1;->setWebViewClient(Landroid/webkit/WebViewClient;)V

    invoke-virtual {p0}, Lpw1;->destroy()V

    return-void
.end method

.method public final onHostPause()V
    .locals 0

    return-void
.end method

.method public final onHostResume()V
    .locals 0

    return-void
.end method

.method public final onScrollChanged(IIII)V
    .locals 11

    invoke-super {p0, p1, p2, p3, p4}, Landroid/webkit/WebView;->onScrollChanged(IIII)V

    iget-boolean p3, p0, Lpw1;->k:Z

    if-nez p3, :cond_0

    goto :goto_0

    :cond_0
    iget-object p3, p0, Lpw1;->j:Lie1;

    if-nez p3, :cond_1

    new-instance p3, Lie1;

    invoke-direct {p3}, Lie1;-><init>()V

    iput-object p3, p0, Lpw1;->j:Lie1;

    :cond_1
    iget-object p3, p0, Lpw1;->j:Lie1;

    invoke-virtual {p3, p1, p2}, Lie1;->a(II)Z

    move-result p3

    if-eqz p3, :cond_2

    invoke-static {p0}, LLV1;->F(Landroid/view/View;)I

    move-result v0

    invoke-static {p0}, LAw1;->a(Landroid/webkit/WebView;)I

    move-result v1

    sget-object v2, LvN1;->d:LvN1;

    int-to-float v3, p1

    int-to-float v4, p2

    iget-object p1, p0, Lpw1;->j:Lie1;

    iget v5, p1, Lie1;->c:F

    iget v6, p1, Lie1;->d:F

    invoke-virtual {p0}, Landroid/view/View;->computeHorizontalScrollRange()I

    move-result v7

    invoke-virtual {p0}, Landroid/view/View;->computeVerticalScrollRange()I

    move-result v8

    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result v9

    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result v10

    sget-object p1, LsN1;->k:Luq1;

    invoke-static/range {v0 .. v10}, LYI;->B(IILvN1;FFFFIIII)LsN1;

    move-result-object p1

    invoke-virtual {p0, p0, p1}, Lpw1;->a(Landroid/webkit/WebView;Ld20;)V

    :cond_2
    :goto_0
    return-void
.end method

.method public final onSizeChanged(IIII)V
    .locals 6

    invoke-super {p0, p1, p2, p3, p4}, Landroid/webkit/WebView;->onSizeChanged(IIII)V

    iget-boolean p3, p0, Lpw1;->i:Z

    if-eqz p3, :cond_0

    new-instance v0, LdF;

    invoke-static {p0}, LLV1;->F(Landroid/view/View;)I

    move-result v1

    invoke-static {p0}, LAw1;->a(Landroid/webkit/WebView;)I

    move-result v2

    const/4 v5, 0x0

    move v3, p1

    move v4, p2

    invoke-direct/range {v0 .. v5}, LdF;-><init>(IIIII)V

    invoke-virtual {p0, p0, v0}, Lpw1;->a(Landroid/webkit/WebView;Ld20;)V

    :cond_0
    return-void
.end method

.method public final onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    iget-boolean v0, p0, Lpw1;->l:Z

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->requestDisallowInterceptTouchEvent(Z)V

    :cond_0
    invoke-super {p0, p1}, Landroid/webkit/WebView;->onTouchEvent(Landroid/view/MotionEvent;)Z

    move-result p1

    return p1
.end method

.method public setBasicAuthCredential(Lew1;)V
    .locals 1

    iget-object v0, p0, Lpw1;->h:Lcom/reactnativecommunity/webview/a;

    iput-object p1, v0, Lcom/reactnativecommunity/webview/a;->c:Lew1;

    return-void
.end method

.method public setHasScrollEvent(Z)V
    .locals 0

    iput-boolean p1, p0, Lpw1;->k:Z

    return-void
.end method

.method public setInjectedJavaScriptObject(Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Lpw1;->p:Ljava/lang/String;

    invoke-virtual {p0}, Lpw1;->b()V

    return-void
.end method

.method public setMenuCustomItems(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;>;)V"
        }
    .end annotation

    iput-object p1, p0, Lpw1;->n:Ljava/util/List;

    return-void
.end method

.method public setMessagingEnabled(Z)V
    .locals 3
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "AddJavascriptInterface"
        }
    .end annotation

    iget-boolean v0, p0, Lpw1;->e:Z

    if-ne v0, p1, :cond_0

    goto :goto_1

    :cond_0
    iput-boolean p1, p0, Lpw1;->e:Z

    if-eqz p1, :cond_4

    const-string p1, "WEB_MESSAGE_LISTENER"

    invoke-static {p1}, LOr2;->b(Ljava/lang/String;)Z

    move-result p1

    const-string v0, "ReactNativeWebView"

    if-eqz p1, :cond_2

    iget-object p1, p0, Lpw1;->d:LK71;

    if-nez p1, :cond_3

    new-instance p1, LK71;

    const/16 v1, 0x18

    invoke-direct {p1, p0, v1}, LK71;-><init>(Ljava/lang/Object;I)V

    iput-object p1, p0, Lpw1;->d:LK71;

    const-string p1, "*"

    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object p1

    new-instance v1, Ljava/util/HashSet;

    const/4 v2, 0x1

    invoke-direct {v1, v2}, Ljava/util/HashSet;-><init>(I)V

    const/4 v2, 0x0

    aget-object p1, p1, v2

    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v1, p1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-static {v1}, Ljava/util/Collections;->unmodifiableSet(Ljava/util/Set;)Ljava/util/Set;

    move-result-object p1

    iget-object v1, p0, Lpw1;->d:LK71;

    invoke-static {p0, v0, p1, v1}, LMr2;->a(Landroid/webkit/WebView;Ljava/lang/String;Ljava/util/Set;LLr2;)V

    goto :goto_0

    :cond_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "duplicate element: "

    invoke-static {p1, v1}, Lvk;->l(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    iget-object p1, p0, Lpw1;->c:Low1;

    if-nez p1, :cond_3

    new-instance p1, Low1;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object p0, p1, Low1;->a:Lpw1;

    iput-object p1, p0, Lpw1;->c:Low1;

    invoke-virtual {p0, p1, v0}, Landroid/webkit/WebView;->addJavascriptInterface(Ljava/lang/Object;Ljava/lang/String;)V

    :cond_3
    :goto_0
    invoke-virtual {p0}, Lpw1;->b()V

    :cond_4
    :goto_1
    return-void
.end method

.method public setNestedScrollEnabled(Z)V
    .locals 0

    iput-boolean p1, p0, Lpw1;->l:Z

    return-void
.end method

.method public setSendContentSizeChangeEvents(Z)V
    .locals 0

    iput-boolean p1, p0, Lpw1;->i:Z

    return-void
.end method

.method public setWebChromeClient(Landroid/webkit/WebChromeClient;)V
    .locals 1

    iput-object p1, p0, Lpw1;->o:Landroid/webkit/WebChromeClient;

    invoke-super {p0, p1}, Landroid/webkit/WebView;->setWebChromeClient(Landroid/webkit/WebChromeClient;)V

    instance-of v0, p1, Llw1;

    if-eqz v0, :cond_0

    check-cast p1, Llw1;

    iget-object v0, p0, Lpw1;->m:LCU1;

    iput-object v0, p1, Llw1;->j:LCU1;

    :cond_0
    return-void
.end method

.method public setWebViewClient(Landroid/webkit/WebViewClient;)V
    .locals 1

    invoke-super {p0, p1}, Landroid/webkit/WebView;->setWebViewClient(Landroid/webkit/WebViewClient;)V

    instance-of v0, p1, Lcom/reactnativecommunity/webview/a;

    if-eqz v0, :cond_0

    check-cast p1, Lcom/reactnativecommunity/webview/a;

    iput-object p1, p0, Lpw1;->h:Lcom/reactnativecommunity/webview/a;

    iget-object v0, p0, Lpw1;->m:LCU1;

    iput-object v0, p1, Lcom/reactnativecommunity/webview/a;->b:LCU1;

    :cond_0
    return-void
.end method

.method public final startActionMode(Landroid/view/ActionMode$Callback;I)Landroid/view/ActionMode;
    .locals 1

    iget-object v0, p0, Lpw1;->n:Ljava/util/List;

    if-nez v0, :cond_0

    invoke-super {p0, p1, p2}, Landroid/view/View;->startActionMode(Landroid/view/ActionMode$Callback;I)Landroid/view/ActionMode;

    move-result-object p1

    return-object p1

    :cond_0
    new-instance v0, Lnw1;

    invoke-direct {v0, p0, p1}, Lnw1;-><init>(Lpw1;Landroid/view/ActionMode$Callback;)V

    invoke-super {p0, v0, p2}, Landroid/view/View;->startActionMode(Landroid/view/ActionMode$Callback;I)Landroid/view/ActionMode;

    move-result-object p1

    return-object p1
.end method
