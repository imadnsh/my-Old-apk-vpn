.class public final LgZ1;
.super Landroid/view/ViewGroup;
.source "SourceFile"

# interfaces
.implements Lsd0;


# static fields
.field public static final synthetic i:[LqF0;


# instance fields
.field public final a:LS92;

.field public final b:LfZ1;

.field public c:Z

.field public d:Ljava/lang/ref/WeakReference;

.field public final e:LfZ1;

.field public f:Ljava/lang/String;

.field public g:LkZ1;

.field public h:LLr1;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    new-instance v0, LL31;

    const-class v1, LgZ1;

    const-string v2, "isPreventNativeDismissEnabled"

    const-string v3, "isPreventNativeDismissEnabled$react_native_screens_release()Z"

    const/4 v4, 0x0

    invoke-direct {v0, v1, v2, v3, v4}, LL31;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    sget-object v2, LIF1;->a:LJF1;

    invoke-virtual {v2, v0}, LJF1;->f(LL31;)LIE0;

    move-result-object v0

    const-string v3, "activityMode"

    const-string v5, "getActivityMode()Lcom/swmansion/rnscreens/gamma/stack/screen/StackScreen$ActivityMode;"

    invoke-static {v1, v3, v5, v4, v2}, LMm1;->h(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;ILJF1;)LIE0;

    move-result-object v1

    const/4 v2, 0x2

    new-array v2, v2, [LqF0;

    aput-object v0, v2, v4

    const/4 v0, 0x1

    aput-object v1, v2, v0

    sput-object v2, LgZ1;->i:[LqF0;

    return-void
.end method

.method public constructor <init>(LS92;)V
    .locals 2

    invoke-direct {p0, p1}, Landroid/view/ViewGroup;-><init>(Landroid/content/Context;)V

    iput-object p1, p0, LgZ1;->a:LS92;

    const/4 p1, 0x1

    invoke-virtual {p0, p1}, Landroid/view/ViewGroup;->setTransitionGroup(Z)V

    new-instance v0, LfZ1;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, LfZ1;-><init>(LgZ1;I)V

    iput-object v0, p0, LgZ1;->b:LfZ1;

    new-instance v0, Ljava/lang/ref/WeakReference;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, LgZ1;->d:Ljava/lang/ref/WeakReference;

    sget-object v0, LeZ1;->a:LeZ1;

    new-instance v0, LfZ1;

    invoke-direct {v0, p0, p1}, LfZ1;-><init>(LgZ1;I)V

    iput-object v0, p0, LgZ1;->e:LfZ1;

    return-void
.end method


# virtual methods
.method public final getActivityMode()LeZ1;
    .locals 2

    sget-object v0, LgZ1;->i:[LqF0;

    const/4 v1, 0x1

    aget-object v0, v0, v1

    iget-object v1, p0, LgZ1;->e:LfZ1;

    invoke-virtual {v1, p0, v0}, Ljd1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LeZ1;

    return-object v0
.end method

.method public getAssociatedFragment()Landroidx/fragment/app/o;
    .locals 2

    const/4 v0, 0x0

    :try_start_0
    invoke-static {p0}, Landroidx/fragment/app/x;->C(Landroid/view/ViewGroup;)Landroidx/fragment/app/o;

    move-result-object v1
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-object v1, v0

    :goto_0
    if-eqz v1, :cond_1

    instance-of v0, v1, LlZ1;

    if-eqz v0, :cond_0

    move-object v0, v1

    goto :goto_1

    :cond_0
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v0

    const-string v1, "[RNScreens] Unexpected fragment type: "

    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/IllegalStateException;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_1
    :goto_1
    return-object v0
.end method

.method public final getEventEmitter$react_native_screens_release()LkZ1;
    .locals 1

    iget-object v0, p0, LgZ1;->g:LkZ1;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    const-string v0, "eventEmitter"

    invoke-static {v0}, Lbz0;->d0(Ljava/lang/String;)V

    const/4 v0, 0x0

    throw v0
.end method

.method public final getPreventNativeDismissChangeObserver$react_native_screens_release()LLr1;
    .locals 1

    iget-object v0, p0, LgZ1;->h:LLr1;

    return-object v0
.end method

.method public final getScreenKey()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LgZ1;->f:Ljava/lang/String;

    return-object v0
.end method

.method public final getStackHost$react_native_screens_release()Ljava/lang/ref/WeakReference;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/ref/WeakReference<",
            "LcZ1;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, LgZ1;->d:Ljava/lang/ref/WeakReference;

    return-object v0
.end method

.method public final onLayout(ZIIII)V
    .locals 0

    return-void
.end method

.method public final setActivityMode(LeZ1;)V
    .locals 2

    const-string v0, "<set-?>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LgZ1;->i:[LqF0;

    const/4 v1, 0x1

    aget-object v0, v0, v1

    iget-object v1, p0, LgZ1;->e:LfZ1;

    invoke-virtual {v1, p0, v0, p1}, Ljd1;->setValue(Ljava/lang/Object;LqF0;Ljava/lang/Object;)V

    return-void
.end method

.method public final setEventEmitter$react_native_screens_release(LkZ1;)V
    .locals 1

    const-string v0, "<set-?>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, LgZ1;->g:LkZ1;

    return-void
.end method

.method public final setNativelyDismissed$react_native_screens_release(Z)V
    .locals 1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    iput-boolean p1, p0, LgZ1;->c:Z

    return-void

    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "[RNScreens] Natively dismissed StackScreen must remain dismissed."

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final setPreventNativeDismissChangeObserver$react_native_screens_release(LLr1;)V
    .locals 0

    iput-object p1, p0, LgZ1;->h:LLr1;

    return-void
.end method

.method public final setPreventNativeDismissEnabled$react_native_screens_release(Z)V
    .locals 2

    sget-object v0, LgZ1;->i:[LqF0;

    const/4 v1, 0x0

    aget-object v0, v0, v1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    iget-object v1, p0, LgZ1;->b:LfZ1;

    invoke-virtual {v1, p0, v0, p1}, Ljd1;->setValue(Ljava/lang/Object;LqF0;Ljava/lang/Object;)V

    return-void
.end method

.method public final setScreenKey(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, LgZ1;->f:Ljava/lang/String;

    if-nez v0, :cond_0

    iput-object p1, p0, LgZ1;->f:Ljava/lang/String;

    return-void

    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "[RNScreens] StackScreen can\'t change its screenKey."

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final setStackHost$react_native_screens_release(Ljava/lang/ref/WeakReference;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/ref/WeakReference<",
            "LcZ1;",
            ">;)V"
        }
    .end annotation

    const-string v0, "<set-?>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, LgZ1;->d:Ljava/lang/ref/WeakReference;

    return-void
.end method
