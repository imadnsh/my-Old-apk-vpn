.class public final LlC1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LkC1;


# instance fields
.field public final a:Lcom/facebook/react/fabric/SurfaceHandlerBinding;

.field public b:Landroid/content/Context;

.field public final c:Ljava/util/concurrent/atomic/AtomicReference;

.field public final d:Ljava/util/concurrent/atomic/AtomicReference;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 10

    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "moduleName"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, Lcom/facebook/react/fabric/SurfaceHandlerBinding;

    invoke-direct {v1, p2}, Lcom/facebook/react/fabric/SurfaceHandlerBinding;-><init>(Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object v1, p0, LlC1;->a:Lcom/facebook/react/fabric/SurfaceHandlerBinding;

    iput-object p1, p0, LlC1;->b:Landroid/content/Context;

    new-instance p2, Ljava/util/concurrent/atomic/AtomicReference;

    const/4 v0, 0x0

    invoke-direct {p2, v0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    iput-object p2, p0, LlC1;->c:Ljava/util/concurrent/atomic/AtomicReference;

    new-instance p2, Ljava/util/concurrent/atomic/AtomicReference;

    invoke-direct {p2, v0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    iput-object p2, p0, LlC1;->d:Ljava/util/concurrent/atomic/AtomicReference;

    if-eqz p3, :cond_0

    invoke-static {p3}, Lcom/facebook/react/bridge/Arguments;->fromBundle(Landroid/os/Bundle;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object p2

    const-string p3, "null cannot be cast to non-null type com.facebook.react.bridge.NativeMap"

    invoke-static {p2, p3}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v0, p2

    check-cast v0, Lcom/facebook/react/bridge/NativeMap;

    :cond_0
    invoke-virtual {v1, v0}, Lcom/facebook/react/fabric/SurfaceHandlerBinding;->setProps(Lcom/facebook/react/bridge/NativeMap;)V

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p2

    invoke-virtual {p2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p2

    iget p3, p2, Landroid/util/DisplayMetrics;->widthPixels:I

    const/high16 v0, -0x80000000

    invoke-static {p3, v0}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result v2

    iget p3, p2, Landroid/util/DisplayMetrics;->heightPixels:I

    invoke-static {p3, v0}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result v3

    const-string p3, "com.facebook.react.modules.i18nmanager.I18nUtil"

    const/4 v0, 0x0

    invoke-virtual {p1, p3, v0}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object p3

    const-string v0, "RCTI18nUtil_makeRTLFlipLeftAndRightStyles"

    const/4 v4, 0x1

    invoke-interface {p3, v0, v4}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v6

    invoke-static {p1}, LY51;->J(Landroid/content/Context;)Z

    move-result v7

    iget v8, p2, Landroid/util/DisplayMetrics;->density:F

    sget-object p2, LZI;->f:LIA1;

    check-cast p2, LJA1;

    invoke-virtual {p2}, LJA1;->enableFontScaleChangesUpdatingLayout()Z

    move-result p2

    if-eqz p2, :cond_1

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object p1

    iget p1, p1, Landroid/content/res/Configuration;->fontScale:F

    :goto_0
    move v9, p1

    goto :goto_1

    :cond_1
    const/high16 p1, 0x3f800000    # 1.0f

    goto :goto_0

    :goto_1
    const/4 v4, 0x0

    const/4 v5, 0x0

    invoke-virtual/range {v1 .. v9}, Lcom/facebook/react/fabric/SurfaceHandlerBinding;->setLayoutConstraints(IIIIZZFF)V

    return-void
.end method


# virtual methods
.method public final a(LGz1;)V
    .locals 2

    const-string v0, "host"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v0, p1, Lcom/facebook/react/runtime/ReactHostImpl;

    if-eqz v0, :cond_2

    :goto_0
    iget-object v0, p0, LlC1;->d:Ljava/util/concurrent/atomic/AtomicReference;

    const/4 v1, 0x0

    invoke-virtual {v0, v1, p1}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    return-void

    :cond_0
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "This surface is already attached to a host!"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "ReactSurfaceImpl.attach can only attach to ReactHostImpl."

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final b(LmC1;)V
    .locals 2

    :goto_0
    iget-object v0, p0, LlC1;->c:Ljava/util/concurrent/atomic/AtomicReference;

    const/4 v1, 0x0

    invoke-virtual {v0, v1, p1}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p1

    const-string v0, "getContext(...)"

    invoke-static {p1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, LlC1;->b:Landroid/content/Context;

    return-void

    :cond_0
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Trying to call ReactSurface.attachView(), but the view is already attached."

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final c()Lcom/facebook/react/runtime/ReactHostImpl;
    .locals 1

    iget-object v0, p0, LlC1;->d:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/facebook/react/runtime/ReactHostImpl;

    return-object v0
.end method

.method public final d()Lr62;
    .locals 7

    iget-object v0, p0, LlC1;->c:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_0

    sget-object v0, Lr62;->g:Lr62;

    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Trying to call ReactSurface.start(), but view is not created."

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    invoke-static {v0}, La91;->i(Ljava/lang/Exception;)Lr62;

    move-result-object v0

    return-object v0

    :cond_0
    invoke-virtual {p0}, LlC1;->c()Lcom/facebook/react/runtime/ReactHostImpl;

    move-result-object v0

    if-nez v0, :cond_1

    sget-object v0, Lr62;->g:Lr62;

    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Trying to call ReactSurface.start(), but no ReactHost is attached."

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    invoke-static {v0}, La91;->i(Ljava/lang/Exception;)Lr62;

    move-result-object v0

    return-object v0

    :cond_1
    iget-object v1, p0, LlC1;->a:Lcom/facebook/react/fabric/SurfaceHandlerBinding;

    invoke-virtual {v1}, Lcom/facebook/react/fabric/SurfaceHandlerBinding;->getSurfaceId()I

    move-result v1

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "startSurface(surfaceId = "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ")"

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "Schedule"

    invoke-virtual {v0, v1, v2}, Lcom/facebook/react/runtime/ReactHostImpl;->h(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v2, p0, LlC1;->a:Lcom/facebook/react/fabric/SurfaceHandlerBinding;

    invoke-virtual {v2}, Lcom/facebook/react/fabric/SurfaceHandlerBinding;->getSurfaceId()I

    move-result v2

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "attachSurface(surfaceId = "

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v2, ")"

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Lcom/facebook/react/runtime/ReactHostImpl;->g(Ljava/lang/String;)V

    iget-object v2, v0, Lcom/facebook/react/runtime/ReactHostImpl;->j:Ljava/util/HashSet;

    monitor-enter v2

    :try_start_0
    iget-object v3, v0, Lcom/facebook/react/runtime/ReactHostImpl;->j:Ljava/util/HashSet;

    invoke-virtual {v3, p0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v2

    iget-object v2, v0, Lcom/facebook/react/runtime/ReactHostImpl;->d:Ljava/util/concurrent/Executor;

    new-instance v3, LMz1;

    const/4 v4, 0x0

    invoke-direct {v3, v0, v1, p0, v4}, LMz1;-><init>(Lcom/facebook/react/runtime/ReactHostImpl;Ljava/lang/String;LlC1;I)V

    sget-object v5, Lr62;->g:Lr62;

    new-instance v5, LHz1;

    invoke-direct {v5, v0, v4}, LHz1;-><init>(Lcom/facebook/react/runtime/ReactHostImpl;I)V

    invoke-static {v5, v2}, La91;->g(Ljava/util/concurrent/Callable;Ljava/util/concurrent/Executor;)Lr62;

    move-result-object v4

    new-instance v5, LNz1;

    const/4 v6, 0x2

    invoke-direct {v5, v0, v1, v3, v6}, LNz1;-><init>(Lcom/facebook/react/runtime/ReactHostImpl;Ljava/lang/String;Ljava/lang/Object;I)V

    invoke-virtual {v4, v5, v2}, Lr62;->g(LxF;Ljava/util/concurrent/Executor;)Lr62;

    move-result-object v1

    new-instance v2, LPz1;

    invoke-direct {v2, v0, v6}, LPz1;-><init>(Lcom/facebook/react/runtime/ReactHostImpl;I)V

    invoke-static {v1, v2}, Lr62;->a(Lr62;LxF;)Lr62;

    move-result-object v0

    return-object v0

    :catchall_0
    move-exception v0

    monitor-exit v2

    throw v0
.end method

.method public final declared-synchronized e(IIII)V
    .locals 9

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, LlC1;->a:Lcom/facebook/react/fabric/SurfaceHandlerBinding;

    iget-object v1, p0, LlC1;->b:Landroid/content/Context;

    const-string v2, "context"

    invoke-static {v1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "RCTI18nUtil_makeRTLFlipLeftAndRightStyles"

    const-string v3, "com.facebook.react.modules.i18nmanager.I18nUtil"

    const/4 v4, 0x0

    invoke-virtual {v1, v3, v4}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v1

    const/4 v3, 0x1

    invoke-interface {v1, v2, v3}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v5

    iget-object v1, p0, LlC1;->b:Landroid/content/Context;

    invoke-static {v1}, LY51;->J(Landroid/content/Context;)Z

    move-result v6

    iget-object v1, p0, LlC1;->b:Landroid/content/Context;

    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v1

    iget v7, v1, Landroid/util/DisplayMetrics;->density:F

    iget-object v1, p0, LlC1;->b:Landroid/content/Context;

    sget-object v2, LZI;->f:LIA1;

    check-cast v2, LJA1;

    invoke-virtual {v2}, LJA1;->enableFontScaleChangesUpdatingLayout()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v1

    iget v1, v1, Landroid/content/res/Configuration;->fontScale:F

    :goto_0
    move v2, p2

    move v3, p3

    move v4, p4

    move v8, v1

    move v1, p1

    goto :goto_1

    :cond_0
    const/high16 v1, 0x3f800000    # 1.0f

    goto :goto_0

    :goto_1
    invoke-virtual/range {v0 .. v8}, Lcom/facebook/react/fabric/SurfaceHandlerBinding;->setLayoutConstraints(IIIIZZFF)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    move-object p1, v0

    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method
