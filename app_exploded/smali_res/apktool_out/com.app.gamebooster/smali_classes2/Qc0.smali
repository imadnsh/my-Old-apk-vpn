.class public final LQc0;
.super Landroid/widget/FrameLayout;
.source "SourceFile"


# instance fields
.field public final a:Landroid/widget/TextView;

.field public final b:LNc0;

.field public final c:LPc0;


# direct methods
.method public constructor <init>(Lcom/facebook/react/bridge/ReactContext;)V
    .locals 9

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-direct {p0, p1}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    const v0, 0x7f0d0163

    invoke-static {p1, v0, p0}, Landroid/view/View;->inflate(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroid/view/View;

    const v0, 0x7f0a01b5

    invoke-virtual {p0, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    const-string v1, "null cannot be cast to non-null type android.widget.TextView"

    invoke-static {v0, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LQc0;->a:Landroid/widget/TextView;

    new-instance v0, LNc0;

    invoke-direct {v0, p1}, LNc0;-><init>(Lcom/facebook/react/bridge/ReactContext;)V

    iput-object v0, p0, LQc0;->b:LNc0;

    new-instance p1, LPc0;

    invoke-direct {p1, p0}, LPc0;-><init>(LQc0;)V

    iput-object p1, p0, LQc0;->c:LPc0;

    const/4 v7, 0x0

    iget-boolean v8, v0, LNc0;->k:Z

    const-wide/16 v2, 0x0

    const-wide/16 v4, 0x0

    const/4 v6, 0x0

    move-object v1, p0

    invoke-virtual/range {v1 .. v8}, LQc0;->a(DDIIZ)V

    return-void
.end method


# virtual methods
.method public final a(DDIIZ)V
    .locals 1

    sget-object v0, Ljava/util/Locale;->US:Ljava/util/Locale;

    invoke-static {p1, p2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object p1

    invoke-static {p5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    invoke-static {p6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p5

    filled-new-array {p1, p2, p5}, [Ljava/lang/Object;

    move-result-object p1

    const/4 p2, 0x3

    invoke-static {p1, p2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p1

    const-string p2, "UI: %.1f fps\n%d dropped so far\n%d stutters (4+) so far"

    invoke-static {v0, p2, p1}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    if-nez p7, :cond_0

    invoke-static {p3, p4}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object p2

    filled-new-array {p2}, [Ljava/lang/Object;

    move-result-object p2

    const/4 p3, 0x1

    invoke-static {p2, p3}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p2

    const-string p3, "\nJS: %.1f fps"

    invoke-static {v0, p3, p2}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    :cond_0
    iget-object p2, p0, LQc0;->a:Landroid/widget/TextView;

    invoke-virtual {p2, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const-string p2, "ReactNative"

    invoke-static {p2, p1}, Lv50;->b(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public final onAttachedToWindow()V
    .locals 8

    invoke-super {p0}, Landroid/view/View;->onAttachedToWindow()V

    iget-object v0, p0, LQc0;->b:LNc0;

    const-wide/16 v1, -0x1

    iput-wide v1, v0, LNc0;->d:J

    iput-wide v1, v0, LNc0;->e:J

    const/4 v1, 0x0

    iput v1, v0, LNc0;->f:I

    iput v1, v0, LNc0;->h:I

    iput v1, v0, LNc0;->i:I

    iget-wide v2, v0, LNc0;->j:D

    iget-object v4, v0, LNc0;->c:LFT;

    iget-object v5, v0, LNc0;->a:Lcom/facebook/react/bridge/ReactContext;

    const-class v6, Lcom/facebook/react/uimanager/UIManagerModule;

    invoke-virtual {v5, v6}, Lcom/facebook/react/bridge/ReactContext;->getNativeModule(Ljava/lang/Class;)Lcom/facebook/react/bridge/NativeModule;

    move-result-object v6

    check-cast v6, Lcom/facebook/react/uimanager/UIManagerModule;

    invoke-virtual {v5}, Lcom/facebook/react/bridge/ReactContext;->isBridgeless()Z

    move-result v7

    if-nez v7, :cond_0

    invoke-virtual {v5}, Lcom/facebook/react/bridge/ReactContext;->getCatalystInstance()Lcom/facebook/react/bridge/CatalystInstance;

    move-result-object v5

    invoke-interface {v5, v4}, Lcom/facebook/react/bridge/CatalystInstance;->addBridgeIdleDebugListener(Lcom/facebook/react/bridge/NotThreadSafeBridgeIdleDebugListener;)V

    iput-boolean v1, v0, LNc0;->k:Z

    goto :goto_0

    :cond_0
    const/4 v5, 0x1

    iput-boolean v5, v0, LNc0;->k:Z

    :goto_0
    if-eqz v6, :cond_1

    invoke-virtual {v6, v4}, Lcom/facebook/react/uimanager/UIManagerModule;->setViewHierarchyUpdateDebugListener(LE91;)V

    :cond_1
    iput-wide v2, v0, LNc0;->j:D

    new-instance v2, LMc0;

    const/4 v3, 0x0

    invoke-direct {v2, v0, v3}, LMc0;-><init>(LNc0;I)V

    invoke-static {v2}, Lcom/facebook/react/bridge/UiThreadUtil;->runOnUiThread(Ljava/lang/Runnable;)Z

    iget-object v0, p0, LQc0;->c:LPc0;

    iput-boolean v1, v0, LPc0;->a:Z

    iget-object v1, v0, LPc0;->d:LQc0;

    invoke-virtual {v1, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 4

    invoke-super {p0}, Landroid/view/View;->onDetachedFromWindow()V

    iget-object v0, p0, LQc0;->b:LNc0;

    iget-object v1, v0, LNc0;->a:Lcom/facebook/react/bridge/ReactContext;

    const-class v2, Lcom/facebook/react/uimanager/UIManagerModule;

    invoke-virtual {v1, v2}, Lcom/facebook/react/bridge/ReactContext;->getNativeModule(Ljava/lang/Class;)Lcom/facebook/react/bridge/NativeModule;

    move-result-object v2

    check-cast v2, Lcom/facebook/react/uimanager/UIManagerModule;

    invoke-virtual {v1}, Lcom/facebook/react/bridge/ReactContext;->isBridgeless()Z

    move-result v3

    if-nez v3, :cond_0

    invoke-virtual {v1}, Lcom/facebook/react/bridge/ReactContext;->getCatalystInstance()Lcom/facebook/react/bridge/CatalystInstance;

    move-result-object v1

    iget-object v3, v0, LNc0;->c:LFT;

    invoke-interface {v1, v3}, Lcom/facebook/react/bridge/CatalystInstance;->removeBridgeIdleDebugListener(Lcom/facebook/react/bridge/NotThreadSafeBridgeIdleDebugListener;)V

    :cond_0
    if-eqz v2, :cond_1

    const/4 v1, 0x0

    invoke-virtual {v2, v1}, Lcom/facebook/react/uimanager/UIManagerModule;->setViewHierarchyUpdateDebugListener(LE91;)V

    :cond_1
    new-instance v1, LMc0;

    const/4 v2, 0x1

    invoke-direct {v1, v0, v2}, LMc0;-><init>(LNc0;I)V

    invoke-static {v1}, Lcom/facebook/react/bridge/UiThreadUtil;->runOnUiThread(Ljava/lang/Runnable;)Z

    iget-object v0, p0, LQc0;->c:LPc0;

    const/4 v1, 0x1

    iput-boolean v1, v0, LPc0;->a:Z

    return-void
.end method
