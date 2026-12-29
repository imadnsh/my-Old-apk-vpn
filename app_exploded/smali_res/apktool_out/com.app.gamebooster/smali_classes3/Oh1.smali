.class public final LOh1;
.super LTC1;
.source "SourceFile"

# interfaces
.implements LDJ1;


# instance fields
.field public final a:LS92;

.field public final b:LWz0;

.field public final c:LQz0;

.field public d:Lcom/facebook/react/uimanager/events/EventDispatcher;

.field public e:Lt02;

.field public f:Z


# direct methods
.method public constructor <init>(LS92;)V
    .locals 2

    invoke-direct {p0, p1}, LTC1;-><init>(Landroid/content/Context;)V

    iput-object p1, p0, LOh1;->a:LS92;

    new-instance p1, LWz0;

    invoke-direct {p1, p0}, LWz0;-><init>(Landroid/view/ViewGroup;)V

    iput-object p1, p0, LOh1;->b:LWz0;

    sget-boolean p1, Lcom/facebook/react/config/ReactFeatureFlags;->dispatchPointerEvents:Z

    if-eqz p1, :cond_0

    new-instance p1, LQz0;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    new-instance v0, LSz0;

    invoke-direct {v0, p0}, LSz0;-><init>(Landroid/view/ViewGroup;)V

    iput-object v0, p1, LQz0;->a:Ljava/lang/Object;

    new-instance v0, Lmj0;

    const/16 v1, 0x10

    invoke-direct {v0, v1}, Lmj0;-><init>(I)V

    invoke-static {v0}, Ls81;->U(Lte0;)Lv42;

    move-result-object v0

    iput-object v0, p1, LQz0;->b:Ljava/lang/Object;

    iput-object p1, p0, LOh1;->c:LQz0;

    :cond_0
    return-void
.end method


# virtual methods
.method public final a(Landroid/view/View;Landroid/view/MotionEvent;)V
    .locals 2

    const-string v0, "ev"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LOh1;->d:Lcom/facebook/react/uimanager/events/EventDispatcher;

    if-eqz v0, :cond_0

    iget-object v1, p0, LOh1;->b:LWz0;

    invoke-virtual {v1, p2, v0}, LWz0;->c(Landroid/view/MotionEvent;Lcom/facebook/react/uimanager/events/EventDispatcher;)V

    iget-object v1, p0, LOh1;->c:LQz0;

    if-eqz v1, :cond_0

    iget-object v1, v1, LQz0;->a:Ljava/lang/Object;

    check-cast v1, LSz0;

    invoke-virtual {v1, p1, p2, v0}, LSz0;->f(Landroid/view/View;Landroid/view/MotionEvent;Lcom/facebook/react/uimanager/events/EventDispatcher;)V

    :cond_0
    return-void
.end method

.method public final b(Landroid/view/View;Landroid/view/MotionEvent;)V
    .locals 0

    iget-object p1, p0, LOh1;->d:Lcom/facebook/react/uimanager/events/EventDispatcher;

    if-eqz p1, :cond_0

    iget-object p1, p0, LOh1;->b:LWz0;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 p2, 0x0

    iput-boolean p2, p1, LWz0;->d:Z

    :cond_0
    iget-object p1, p0, LOh1;->c:LQz0;

    if-eqz p1, :cond_1

    iget-object p1, p1, LQz0;->a:Ljava/lang/Object;

    check-cast p1, LSz0;

    const/4 p2, -0x1

    iput p2, p1, LSz0;->e:I

    :cond_1
    return-void
.end method

.method public final getEventDispatcher$react_native_keyboard_controller_release()Lcom/facebook/react/uimanager/events/EventDispatcher;
    .locals 1

    iget-object v0, p0, LOh1;->d:Lcom/facebook/react/uimanager/events/EventDispatcher;

    return-object v0
.end method

.method public final getStateWrapper$react_native_keyboard_controller_release()Lt02;
    .locals 1

    iget-object v0, p0, LOh1;->e:Lt02;

    return-object v0
.end method

.method public final i(II)V
    .locals 3

    new-instance v0, Lcom/facebook/react/bridge/WritableNativeMap;

    invoke-direct {v0}, Lcom/facebook/react/bridge/WritableNativeMap;-><init>()V

    int-to-float p1, p1

    invoke-static {p1}, LsC2;->B(F)D

    move-result-wide v1

    const-string p1, "screenWidth"

    invoke-interface {v0, p1, v1, v2}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    int-to-float p1, p2

    invoke-static {p1}, LsC2;->B(F)D

    move-result-wide p1

    const-string v1, "screenHeight"

    invoke-interface {v0, v1, p1, p2}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    iget-object p1, p0, LOh1;->e:Lt02;

    if-eqz p1, :cond_0

    invoke-interface {p1, v0}, Lt02;->updateState(Lcom/facebook/react/bridge/WritableMap;)V

    :cond_0
    return-void
.end method

.method public final onAttachedToWindow()V
    .locals 2

    invoke-super {p0}, LTC1;->onAttachedToWindow()V

    iget-object v0, p0, LOh1;->a:LS92;

    invoke-static {v0}, LIK1;->d0(Landroid/content/Context;)Landroid/graphics/Point;

    move-result-object v0

    iget v1, v0, Landroid/graphics/Point;->x:I

    iget v0, v0, Landroid/graphics/Point;->y:I

    invoke-virtual {p0, v1, v0}, LOh1;->i(II)V

    const/4 v0, 0x1

    iput-boolean v0, p0, LOh1;->f:Z

    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 1

    invoke-super {p0}, Landroid/view/View;->onDetachedFromWindow()V

    const/4 v0, 0x0

    invoke-virtual {p0, v0, v0}, LOh1;->i(II)V

    iput-boolean v0, p0, LOh1;->f:Z

    return-void
.end method

.method public final onHoverEvent(Landroid/view/MotionEvent;)Z
    .locals 3

    const-string v0, "event"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LOh1;->d:Lcom/facebook/react/uimanager/events/EventDispatcher;

    if-eqz v0, :cond_0

    iget-object v1, p0, LOh1;->c:LQz0;

    if-eqz v1, :cond_0

    const/4 v2, 0x0

    invoke-virtual {v1, p1, v0, v2}, LQz0;->q(Landroid/view/MotionEvent;Lcom/facebook/react/uimanager/events/EventDispatcher;Z)V

    :cond_0
    invoke-super {p0, p1}, LTC1;->onHoverEvent(Landroid/view/MotionEvent;)Z

    move-result p1

    return p1
.end method

.method public final onInterceptHoverEvent(Landroid/view/MotionEvent;)Z
    .locals 3

    const-string v0, "event"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LOh1;->d:Lcom/facebook/react/uimanager/events/EventDispatcher;

    if-eqz v0, :cond_0

    iget-object v1, p0, LOh1;->c:LQz0;

    if-eqz v1, :cond_0

    const/4 v2, 0x1

    invoke-virtual {v1, p1, v0, v2}, LQz0;->q(Landroid/view/MotionEvent;Lcom/facebook/react/uimanager/events/EventDispatcher;Z)V

    :cond_0
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->onInterceptHoverEvent(Landroid/view/MotionEvent;)Z

    move-result p1

    return p1
.end method

.method public final onInterceptTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 3

    const-string v0, "event"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LOh1;->d:Lcom/facebook/react/uimanager/events/EventDispatcher;

    if-eqz v0, :cond_0

    :try_start_0
    iget-object v1, p0, LOh1;->b:LWz0;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v2, 0x0

    invoke-virtual {v1, p1, v0, v2}, LWz0;->b(Landroid/view/MotionEvent;Lcom/facebook/react/uimanager/events/EventDispatcher;Lcom/facebook/react/bridge/ReactContext;)V

    iget-object v1, p0, LOh1;->c:LQz0;

    if-eqz v1, :cond_0

    const/4 v2, 0x1

    invoke-virtual {v1, p1, v0, v2}, LQz0;->q(Landroid/view/MotionEvent;Lcom/facebook/react/uimanager/events/EventDispatcher;Z)V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    sget v0, LPh1;->a:I

    :cond_0
    :goto_0
    invoke-super {p0, p1}, LTC1;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z

    move-result p1

    return p1
.end method

.method public final onSizeChanged(IIII)V
    .locals 0

    invoke-super {p0, p1, p2, p3, p4}, LTC1;->onSizeChanged(IIII)V

    invoke-virtual {p0, p1, p2}, LOh1;->i(II)V

    return-void
.end method

.method public final onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 3

    const-string v0, "event"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LOh1;->d:Lcom/facebook/react/uimanager/events/EventDispatcher;

    if-eqz v0, :cond_0

    :try_start_0
    iget-object v1, p0, LOh1;->b:LWz0;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v2, 0x0

    invoke-virtual {v1, p1, v0, v2}, LWz0;->b(Landroid/view/MotionEvent;Lcom/facebook/react/uimanager/events/EventDispatcher;Lcom/facebook/react/bridge/ReactContext;)V

    iget-object v1, p0, LOh1;->c:LQz0;

    if-eqz v1, :cond_0

    const/4 v2, 0x0

    invoke-virtual {v1, p1, v0, v2}, LQz0;->q(Landroid/view/MotionEvent;Lcom/facebook/react/uimanager/events/EventDispatcher;Z)V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    sget v0, LPh1;->a:I

    :cond_0
    :goto_0
    invoke-super {p0, p1}, LTC1;->onTouchEvent(Landroid/view/MotionEvent;)Z

    const/4 p1, 0x1

    return p1
.end method

.method public final requestDisallowInterceptTouchEvent(Z)V
    .locals 0

    return-void
.end method

.method public final setAttached$react_native_keyboard_controller_release(Z)V
    .locals 0

    iput-boolean p1, p0, LOh1;->f:Z

    return-void
.end method

.method public final setEventDispatcher$react_native_keyboard_controller_release(Lcom/facebook/react/uimanager/events/EventDispatcher;)V
    .locals 0

    iput-object p1, p0, LOh1;->d:Lcom/facebook/react/uimanager/events/EventDispatcher;

    return-void
.end method

.method public final setStateWrapper$react_native_keyboard_controller_release(Lt02;)V
    .locals 0

    iput-object p1, p0, LOh1;->e:Lt02;

    return-void
.end method
