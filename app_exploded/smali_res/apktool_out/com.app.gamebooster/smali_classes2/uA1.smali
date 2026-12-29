.class public final LuA1;
.super LTC1;
.source "SourceFile"

# interfaces
.implements LDJ1;


# instance fields
.field public a:Lt02;

.field public b:Lcom/facebook/react/uimanager/events/EventDispatcher;

.field public c:I

.field public d:I

.field public final e:LWz0;

.field public final f:LSz0;


# direct methods
.method public constructor <init>(LS92;)V
    .locals 0

    invoke-direct {p0, p1}, LTC1;-><init>(Landroid/content/Context;)V

    new-instance p1, LWz0;

    invoke-direct {p1, p0}, LWz0;-><init>(Landroid/view/ViewGroup;)V

    iput-object p1, p0, LuA1;->e:LWz0;

    sget-boolean p1, Lcom/facebook/react/config/ReactFeatureFlags;->dispatchPointerEvents:Z

    if-eqz p1, :cond_0

    new-instance p1, LSz0;

    invoke-direct {p1, p0}, LSz0;-><init>(Landroid/view/ViewGroup;)V

    iput-object p1, p0, LuA1;->f:LSz0;

    :cond_0
    return-void
.end method

.method private final getReactContext()LS92;
    .locals 2

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    const-string v1, "null cannot be cast to non-null type com.facebook.react.uimanager.ThemedReactContext"

    invoke-static {v0, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, LS92;

    return-object v0
.end method

.method public static final synthetic i(LuA1;)LS92;
    .locals 0

    invoke-direct {p0}, LuA1;->getReactContext()LS92;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final a(Landroid/view/View;Landroid/view/MotionEvent;)V
    .locals 2

    const-string v0, "ev"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LuA1;->b:Lcom/facebook/react/uimanager/events/EventDispatcher;

    if-eqz v0, :cond_0

    iget-object v1, p0, LuA1;->e:LWz0;

    invoke-virtual {v1, p2, v0}, LWz0;->c(Landroid/view/MotionEvent;Lcom/facebook/react/uimanager/events/EventDispatcher;)V

    iget-object v1, p0, LuA1;->f:LSz0;

    if-eqz v1, :cond_0

    invoke-virtual {v1, p1, p2, v0}, LSz0;->f(Landroid/view/View;Landroid/view/MotionEvent;Lcom/facebook/react/uimanager/events/EventDispatcher;)V

    :cond_0
    return-void
.end method

.method public final b(Landroid/view/View;Landroid/view/MotionEvent;)V
    .locals 0

    iget-object p1, p0, LuA1;->b:Lcom/facebook/react/uimanager/events/EventDispatcher;

    if-eqz p1, :cond_0

    iget-object p1, p0, LuA1;->e:LWz0;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 p2, 0x0

    iput-boolean p2, p1, LWz0;->d:Z

    :cond_0
    iget-object p1, p0, LuA1;->f:LSz0;

    if-eqz p1, :cond_1

    const/4 p2, -0x1

    iput p2, p1, LSz0;->e:I

    :cond_1
    return-void
.end method

.method public final getEventDispatcher$ReactAndroid_release()Lcom/facebook/react/uimanager/events/EventDispatcher;
    .locals 1

    iget-object v0, p0, LuA1;->b:Lcom/facebook/react/uimanager/events/EventDispatcher;

    return-object v0
.end method

.method public final getStateWrapper$ReactAndroid_release()Lt02;
    .locals 1

    iget-object v0, p0, LuA1;->a:Lt02;

    return-object v0
.end method

.method public final onHoverEvent(Landroid/view/MotionEvent;)Z
    .locals 3

    const-string v0, "event"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LuA1;->b:Lcom/facebook/react/uimanager/events/EventDispatcher;

    if-eqz v0, :cond_0

    iget-object v1, p0, LuA1;->f:LSz0;

    if-eqz v1, :cond_0

    const/4 v2, 0x0

    invoke-virtual {v1, p1, v0, v2}, LSz0;->handleMotionEvent(Landroid/view/MotionEvent;Lcom/facebook/react/uimanager/events/EventDispatcher;Z)V

    :cond_0
    invoke-super {p0, p1}, LTC1;->onHoverEvent(Landroid/view/MotionEvent;)Z

    move-result p1

    return p1
.end method

.method public final onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V
    .locals 1

    const-string v0, "info"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-super {p0, p1}, Landroid/view/View;->onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V

    const v0, 0x7f0a029a

    invoke-virtual {p0, v0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    if-eqz v0, :cond_0

    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityNodeInfo;->setViewIdResourceName(Ljava/lang/String;)V

    :cond_0
    return-void
.end method

.method public final onInterceptHoverEvent(Landroid/view/MotionEvent;)Z
    .locals 3

    const-string v0, "event"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LuA1;->b:Lcom/facebook/react/uimanager/events/EventDispatcher;

    if-eqz v0, :cond_0

    iget-object v1, p0, LuA1;->f:LSz0;

    if-eqz v1, :cond_0

    const/4 v2, 0x1

    invoke-virtual {v1, p1, v0, v2}, LSz0;->handleMotionEvent(Landroid/view/MotionEvent;Lcom/facebook/react/uimanager/events/EventDispatcher;Z)V

    :cond_0
    invoke-super {p0, p1}, LTC1;->onHoverEvent(Landroid/view/MotionEvent;)Z

    move-result p1

    return p1
.end method

.method public final onInterceptTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 3

    const-string v0, "event"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LuA1;->b:Lcom/facebook/react/uimanager/events/EventDispatcher;

    if-eqz v0, :cond_0

    iget-object v1, p0, LuA1;->e:LWz0;

    invoke-direct {p0}, LuA1;->getReactContext()LS92;

    move-result-object v2

    invoke-virtual {v1, p1, v0, v2}, LWz0;->b(Landroid/view/MotionEvent;Lcom/facebook/react/uimanager/events/EventDispatcher;Lcom/facebook/react/bridge/ReactContext;)V

    iget-object v1, p0, LuA1;->f:LSz0;

    if-eqz v1, :cond_0

    const/4 v2, 0x1

    invoke-virtual {v1, p1, v0, v2}, LSz0;->handleMotionEvent(Landroid/view/MotionEvent;Lcom/facebook/react/uimanager/events/EventDispatcher;Z)V

    :cond_0
    invoke-super {p0, p1}, LTC1;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z

    move-result p1

    return p1
.end method

.method public final onSizeChanged(IIII)V
    .locals 3

    invoke-super {p0, p1, p2, p3, p4}, LTC1;->onSizeChanged(IIII)V

    iput p1, p0, LuA1;->c:I

    iput p2, p0, LuA1;->d:I

    int-to-float p1, p1

    invoke-static {p1}, Lth0;->W(F)F

    move-result p1

    int-to-float p2, p2

    invoke-static {p2}, Lth0;->W(F)F

    move-result p2

    iget-object p3, p0, LuA1;->a:Lt02;

    if-eqz p3, :cond_0

    new-instance p4, Lcom/facebook/react/bridge/WritableNativeMap;

    invoke-direct {p4}, Lcom/facebook/react/bridge/WritableNativeMap;-><init>()V

    const-string v0, "screenWidth"

    float-to-double v1, p1

    invoke-interface {p4, v0, v1, v2}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    const-string p1, "screenHeight"

    float-to-double v0, p2

    invoke-interface {p4, p1, v0, v1}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    invoke-interface {p3, p4}, Lt02;->updateState(Lcom/facebook/react/bridge/WritableMap;)V

    return-void

    :cond_0
    invoke-direct {p0}, LuA1;->getReactContext()LS92;

    move-result-object p1

    invoke-direct {p0}, LuA1;->getReactContext()LS92;

    move-result-object p2

    new-instance p3, Lgb;

    const/4 p4, 0x1

    invoke-direct {p3, p0, p2, p4}, Lgb;-><init>(Ljava/lang/Object;Lcom/facebook/react/bridge/ReactContext;I)V

    invoke-virtual {p1, p3}, Lcom/facebook/react/bridge/ReactContext;->runOnNativeModulesQueueThread(Ljava/lang/Runnable;)V

    return-void
.end method

.method public final onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 3

    const-string v0, "event"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LuA1;->b:Lcom/facebook/react/uimanager/events/EventDispatcher;

    if-eqz v0, :cond_0

    iget-object v1, p0, LuA1;->e:LWz0;

    invoke-direct {p0}, LuA1;->getReactContext()LS92;

    move-result-object v2

    invoke-virtual {v1, p1, v0, v2}, LWz0;->b(Landroid/view/MotionEvent;Lcom/facebook/react/uimanager/events/EventDispatcher;Lcom/facebook/react/bridge/ReactContext;)V

    iget-object v1, p0, LuA1;->f:LSz0;

    if-eqz v1, :cond_0

    const/4 v2, 0x0

    invoke-virtual {v1, p1, v0, v2}, LSz0;->handleMotionEvent(Landroid/view/MotionEvent;Lcom/facebook/react/uimanager/events/EventDispatcher;Z)V

    :cond_0
    invoke-super {p0, p1}, LTC1;->onTouchEvent(Landroid/view/MotionEvent;)Z

    const/4 p1, 0x1

    return p1
.end method

.method public final requestDisallowInterceptTouchEvent(Z)V
    .locals 0

    return-void
.end method

.method public final setEventDispatcher$ReactAndroid_release(Lcom/facebook/react/uimanager/events/EventDispatcher;)V
    .locals 0

    iput-object p1, p0, LuA1;->b:Lcom/facebook/react/uimanager/events/EventDispatcher;

    return-void
.end method

.method public final setStateWrapper$ReactAndroid_release(Lt02;)V
    .locals 0

    iput-object p1, p0, LuA1;->a:Lt02;

    return-void
.end method
