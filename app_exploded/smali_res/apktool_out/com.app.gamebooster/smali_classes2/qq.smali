.class public final Lqq;
.super LJS;
.source "SourceFile"


# virtual methods
.method public final u()V
    .locals 2

    invoke-static {}, Lcom/facebook/react/bridge/UiThreadUtil;->assertOnUiThread()V

    invoke-virtual {p0}, LJS;->g()V

    const-string v0, "BridgelessDevSupportManager.handleReloadJS()"

    iget-object v1, p0, LJS;->b:LWz1;

    iget-object v1, v1, LWz1;->a:Lcom/facebook/react/runtime/ReactHostImpl;

    invoke-virtual {v1, v0}, Lcom/facebook/react/runtime/ReactHostImpl;->j(Ljava/lang/String;)Lr62;

    return-void
.end method
