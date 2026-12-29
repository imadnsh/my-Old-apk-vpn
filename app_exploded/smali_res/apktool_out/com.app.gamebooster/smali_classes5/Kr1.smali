.class public final LKr1;
.super LMd1;
.source "SourceFile"

# interfaces
.implements LPN0;
.implements LLr1;


# instance fields
.field public final a:LgZ1;

.field public b:Z


# direct methods
.method public constructor <init>(LlZ1;LgZ1;)V
    .locals 1

    const-string v0, "screen"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    invoke-direct {p0, v0}, LMd1;-><init>(Z)V

    iput-object p2, p0, LKr1;->a:LgZ1;

    iput-boolean v0, p0, LKr1;->b:Z

    invoke-interface {p1}, LXN0;->getLifecycle()LHN0;

    move-result-object p1

    invoke-virtual {p1, p0}, LHN0;->a(LWN0;)V

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 4

    iget-boolean v0, p0, LKr1;->b:Z

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    iget-object v0, p0, LKr1;->a:LgZ1;

    iget-object v2, v0, LgZ1;->b:LfZ1;

    sget-object v3, LgZ1;->i:[LqF0;

    aget-object v3, v3, v1

    invoke-virtual {v2, v0, v3}, Ljd1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v1, 0x1

    :cond_0
    invoke-virtual {p0, v1}, LMd1;->setEnabled(Z)V

    return-void
.end method

.method public final handleOnBackPressed()V
    .locals 6

    iget-object v0, p0, LKr1;->a:LgZ1;

    invoke-virtual {v0}, LgZ1;->getScreenKey()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "PreventNativeDismissCallback called for screen "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "RNScreens"

    invoke-static {v2, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    invoke-virtual {v0}, LgZ1;->getEventEmitter$react_native_screens_release()LkZ1;

    move-result-object v0

    iget-object v1, v0, Ltm;->c:Ljava/lang/Object;

    check-cast v1, Lcom/facebook/react/uimanager/events/EventDispatcher;

    new-instance v2, LiZ1;

    iget-object v3, v0, Ltm;->b:Ljava/lang/Object;

    check-cast v3, Lcom/facebook/react/bridge/ReactContext;

    invoke-static {v3}, LLV1;->E(Landroid/content/Context;)I

    move-result v3

    iget v0, v0, Ltm;->a:I

    const-string v4, "topNativeDismissPrevented"

    const-string v5, "onNativeDismissPrevented"

    invoke-direct {v2, v3, v4, v0, v5}, LmZ1;-><init>(ILjava/lang/String;ILjava/lang/String;)V

    invoke-interface {v1, v2}, Lcom/facebook/react/uimanager/events/EventDispatcher;->g(Ld20;)V

    return-void
.end method

.method public final onStateChanged(LXN0;LEN0;)V
    .locals 2

    sget-object v0, LJr1;->a:[I

    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    move-result p2

    aget p2, v0, p2

    const/4 v0, 0x1

    iget-object v1, p0, LKr1;->a:LgZ1;

    if-eq p2, v0, :cond_3

    const/4 v0, 0x2

    if-eq p2, v0, :cond_2

    const/4 v0, 0x3

    if-eq p2, v0, :cond_1

    const/4 v0, 0x4

    if-eq p2, v0, :cond_0

    return-void

    :cond_0
    invoke-interface {p1}, LXN0;->getLifecycle()LHN0;

    move-result-object p1

    invoke-virtual {p1, p0}, LHN0;->b(LWN0;)V

    const/4 p1, 0x0

    invoke-virtual {v1, p1}, LgZ1;->setPreventNativeDismissChangeObserver$react_native_screens_release(LLr1;)V

    return-void

    :cond_1
    const/4 p1, 0x0

    invoke-virtual {p0, p1}, LMd1;->setEnabled(Z)V

    return-void

    :cond_2
    invoke-virtual {p0}, LKr1;->a()V

    return-void

    :cond_3
    invoke-virtual {v1, p0}, LgZ1;->setPreventNativeDismissChangeObserver$react_native_screens_release(LLr1;)V

    return-void
.end method
