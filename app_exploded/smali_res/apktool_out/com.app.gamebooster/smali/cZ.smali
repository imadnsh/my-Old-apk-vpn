.class public final LcZ;
.super LTC1;
.source "SourceFile"


# instance fields
.field public final a:LS92;

.field public b:Z

.field public c:Z

.field public d:Z

.field public e:Z

.field public f:LTC1;

.field public g:Z

.field public h:LeG0;

.field public final i:LfG0;

.field public final j:LI01;


# direct methods
.method public constructor <init>(LS92;)V
    .locals 10

    invoke-direct {p0, p1}, LTC1;-><init>(Landroid/content/Context;)V

    iput-object p1, p0, LcZ;->a:LS92;

    new-instance v0, LfG0;

    iget-boolean v1, p0, LcZ;->c:Z

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-boolean v1, v0, LfG0;->a:Z

    iput-object v0, p0, LcZ;->i:LfG0;

    new-instance v1, LI01;

    new-instance v2, Lp8;

    const/4 v8, 0x0

    const/4 v9, 0x4

    const/4 v3, 0x0

    const-class v5, LcZ;

    const-string v6, "getKeyboardCallback"

    const-string v7, "getKeyboardCallback()Lcom/reactnativekeyboardcontroller/listeners/KeyboardAnimationCallback;"

    move-object v4, p0

    invoke-direct/range {v2 .. v9}, Lp8;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;II)V

    invoke-direct {v1, p0, p1, v0, v2}, LI01;-><init>(LcZ;LS92;LfG0;Lp8;)V

    iput-object v1, v4, LcZ;->j:LI01;

    new-instance p1, Ljava/lang/ref/WeakReference;

    invoke-direct {p1, p0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    sput-object p1, LFB1;->e:Ljava/lang/ref/WeakReference;

    return-void
.end method

.method private final getKeyboardCallback()LeG0;
    .locals 1

    iget-object v0, p0, LcZ;->h:LeG0;

    return-object v0
.end method

.method public static final synthetic i(LcZ;)LeG0;
    .locals 0

    invoke-direct {p0}, LcZ;->getKeyboardCallback()LeG0;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final getActive()Z
    .locals 1

    iget-boolean v0, p0, LcZ;->e:Z

    return v0
.end method

.method public final getCallback$react_native_keyboard_controller_release()LeG0;
    .locals 1

    iget-object v0, p0, LcZ;->h:LeG0;

    return-object v0
.end method

.method public final getReactContext()LS92;
    .locals 1

    iget-object v0, p0, LcZ;->a:LS92;

    return-object v0
.end method

.method public final k()V
    .locals 3

    iget-object v0, p0, LcZ;->a:LS92;

    iget-object v1, v0, LS92;->a:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-virtual {v1}, Lcom/facebook/react/bridge/ReactContext;->getCurrentActivity()Landroid/app/Activity;

    move-result-object v1

    if-eqz v1, :cond_2

    new-instance v1, LTC1;

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v2

    invoke-direct {v1, v2}, LTC1;-><init>(Landroid/content/Context;)V

    iput-object v1, p0, LcZ;->f:LTC1;

    invoke-static {v0}, LpY0;->n(Lcom/facebook/react/bridge/ReactContext;)Landroid/view/ViewGroup;

    move-result-object v1

    if-eqz v1, :cond_0

    iget-object v2, p0, LcZ;->f:LTC1;

    invoke-virtual {v1, v2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    :cond_0
    new-instance v1, LeG0;

    iget-object v2, p0, LcZ;->i:LfG0;

    invoke-direct {v1, p0, p0, v0, v2}, LeG0;-><init>(LcZ;Landroid/view/ViewGroup;LS92;LfG0;)V

    iput-object v1, p0, LcZ;->h:LeG0;

    iget-object v0, p0, LcZ;->f:LTC1;

    if-eqz v0, :cond_3

    invoke-static {v0, v1}, Lxn2;->s(Landroid/view/View;Lnt2;)V

    iget-object v1, p0, LcZ;->h:LeG0;

    invoke-static {v0, v1}, Lpn2;->m(Landroid/view/View;LLd1;)V

    invoke-virtual {v0}, Landroid/view/View;->isAttachedToWindow()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-virtual {v0}, Landroid/view/View;->requestApplyInsets()V

    goto :goto_0

    :cond_1
    new-instance v1, LPn2;

    const/4 v2, 0x0

    invoke-direct {v1, v2}, LPn2;-><init>(I)V

    invoke-virtual {v0, v1}, Landroid/view/View;->addOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    goto :goto_0

    :cond_2
    sget v0, LdZ;->a:I

    :cond_3
    :goto_0
    iget-object v0, p0, LcZ;->j:LI01;

    iget-object v1, v0, LI01;->f:Lcom/facebook/react/uimanager/events/EventDispatcher;

    if-eqz v1, :cond_4

    invoke-interface {v1, v0}, Lcom/facebook/react/uimanager/events/EventDispatcher;->n(Lg20;)V

    :cond_4
    return-void
.end method

.method public final l()V
    .locals 4

    iget-object v0, p0, LcZ;->h:LeG0;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, LeG0;->a()V

    :cond_0
    iget-object v0, p0, LcZ;->f:LTC1;

    new-instance v1, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v2

    invoke-direct {v1, v2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    new-instance v2, LPP;

    const/16 v3, 0x8

    invoke-direct {v2, v0, v3}, LPP;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    iget-object v0, p0, LcZ;->j:LI01;

    iget-object v1, v0, LI01;->f:Lcom/facebook/react/uimanager/events/EventDispatcher;

    if-eqz v1, :cond_1

    invoke-interface {v1, v0}, Lcom/facebook/react/uimanager/events/EventDispatcher;->c(Lg20;)V

    :cond_1
    return-void
.end method

.method public final m()V
    .locals 3

    const-string v0, "<this>"

    iget-object v1, p0, LcZ;->a:LS92;

    invoke-static {v1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v1}, LS92;->getCurrentActivity()Landroid/app/Activity;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_1

    new-instance v1, LFb;

    const/4 v2, 0x1

    invoke-direct {v1, p0, v2}, LFb;-><init>(Ljava/lang/Object;I)V

    sget-object v2, Lxn2;->a:Ljava/util/WeakHashMap;

    invoke-static {v0, v1}, Lpn2;->m(Landroid/view/View;LLd1;)V

    :cond_1
    return-void
.end method

.method public final onAttachedToWindow()V
    .locals 1

    invoke-super {p0}, LTC1;->onAttachedToWindow()V

    iget-boolean v0, p0, LcZ;->g:Z

    if-nez v0, :cond_0

    const/4 v0, 0x1

    iput-boolean v0, p0, LcZ;->g:Z

    return-void

    :cond_0
    invoke-virtual {p0}, LcZ;->k()V

    return-void
.end method

.method public final onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 1

    const-string v0, "newConfig"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, LcZ;->m()V

    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    move-result p1

    if-eqz p1, :cond_0

    invoke-virtual {p0}, Landroid/view/View;->requestApplyInsets()V

    return-void

    :cond_0
    new-instance p1, LPn2;

    const/4 v0, 0x0

    invoke-direct {p1, v0}, LPn2;-><init>(I)V

    invoke-virtual {p0, p1}, Landroid/view/View;->addOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 0

    invoke-super {p0}, Landroid/view/View;->onDetachedFromWindow()V

    invoke-virtual {p0}, LcZ;->l()V

    return-void
.end method

.method public final setActive(Z)V
    .locals 0

    iput-boolean p1, p0, LcZ;->e:Z

    if-eqz p1, :cond_0

    invoke-virtual {p0}, LcZ;->m()V

    invoke-virtual {p0}, LcZ;->k()V

    return-void

    :cond_0
    invoke-virtual {p0}, LcZ;->m()V

    invoke-virtual {p0}, LcZ;->l()V

    return-void
.end method

.method public final setCallback$react_native_keyboard_controller_release(LeG0;)V
    .locals 0

    iput-object p1, p0, LcZ;->h:LeG0;

    return-void
.end method

.method public final setNavigationBarTranslucent(Z)V
    .locals 1

    iput-boolean p1, p0, LcZ;->c:Z

    iget-object v0, p0, LcZ;->i:LfG0;

    iput-boolean p1, v0, LfG0;->a:Z

    return-void
.end method

.method public final setPreserveEdgeToEdge(Z)V
    .locals 0

    iput-boolean p1, p0, LcZ;->d:Z

    return-void
.end method

.method public final setStatusBarTranslucent(Z)V
    .locals 0

    iput-boolean p1, p0, LcZ;->b:Z

    return-void
.end method
