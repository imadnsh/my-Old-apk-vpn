.class public final Lcom/swmansion/rnscreens/utils/ScreenDummyLayoutHelper;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/facebook/react/bridge/LifecycleEventListener;


# annotations
.annotation build Lcom/facebook/jni/annotations/DoNotStrip;
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\u0008\u0004\u0008\u0001\u0018\u00002\u00020\u0001:\u0001\tJ\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0003\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\n"
    }
    d2 = {
        "Lcom/swmansion/rnscreens/utils/ScreenDummyLayoutHelper;",
        "Lcom/facebook/react/bridge/LifecycleEventListener;",
        "",
        "fontSize",
        "",
        "isTitleEmpty",
        "",
        "computeDummyLayout",
        "(IZ)F",
        "MM1",
        "react-native-screens_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x2,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final j:LMM1;

.field public static k:Ljava/lang/ref/WeakReference;


# instance fields
.field public a:Landroidx/coordinatorlayout/widget/CoordinatorLayout;

.field public b:LOe;

.field public c:Landroid/view/View;

.field public d:Landroidx/appcompat/widget/Toolbar;

.field public e:F

.field public f:I

.field public g:LLs;

.field public h:Ljava/lang/ref/WeakReference;

.field public volatile i:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LMM1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lcom/swmansion/rnscreens/utils/ScreenDummyLayoutHelper;->j:LMM1;

    new-instance v0, Ljava/lang/ref/WeakReference;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    sput-object v0, Lcom/swmansion/rnscreens/utils/ScreenDummyLayoutHelper;->k:Ljava/lang/ref/WeakReference;

    return-void
.end method

.method private final computeDummyLayout(IZ)F
    .locals 10
    .annotation build Lcom/facebook/jni/annotations/DoNotStrip;
    .end annotation

    iget-boolean v0, p0, Lcom/swmansion/rnscreens/utils/ScreenDummyLayoutHelper;->i:Z

    if-nez v0, :cond_0

    new-instance v0, LR71;

    const/16 v1, 0x12

    invoke-direct {v0, v1}, LR71;-><init>(I)V

    invoke-virtual {p0, v0}, Lcom/swmansion/rnscreens/utils/ScreenDummyLayoutHelper;->c(Lte0;)Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/swmansion/rnscreens/utils/ScreenDummyLayoutHelper;->b(Lcom/facebook/react/bridge/ReactApplicationContext;)Z

    move-result v0

    if-nez v0, :cond_0

    const-string p1, "ScreenDummyLayoutHelper"

    const-string p2, "[RNScreens] Failed to late-init layout while computing header height. This is most likely a race-condition-bug in react-native-screens, please file an issue at https://github.com/software-mansion/react-native-screens/issues"

    invoke-static {p1, p2}, Lio/sentry/android/core/S;->h(Ljava/lang/String;Ljava/lang/String;)I

    const/4 p1, 0x0

    return p1

    :cond_0
    iget-object v0, p0, Lcom/swmansion/rnscreens/utils/ScreenDummyLayoutHelper;->g:LLs;

    new-instance v1, LNs;

    invoke-direct {v1, p1, p2}, LNs;-><init>(IZ)V

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v0, v0, LLs;->b:Ljava/lang/Object;

    check-cast v0, LNs;

    iget v2, v0, LNs;->a:I

    const/high16 v3, -0x80000000

    if-eq v2, v3, :cond_1

    invoke-virtual {v0, v1}, LNs;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object p1, p0, Lcom/swmansion/rnscreens/utils/ScreenDummyLayoutHelper;->g:LLs;

    iget p1, p1, LLs;->a:F

    return p1

    :cond_1
    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Lcom/swmansion/rnscreens/utils/ScreenDummyLayoutHelper;->c(Lte0;)Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object v1

    invoke-virtual {v1}, Lcom/facebook/react/bridge/ReactContext;->getCurrentActivity()Landroid/app/Activity;

    move-result-object v1

    if-eqz v1, :cond_e

    invoke-virtual {v1}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v1

    invoke-virtual {v1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v1

    const-string v2, "getDecorView(...)"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v2, Lxn2;->a:Ljava/util/WeakHashMap;

    invoke-static {v1}, Lqn2;->a(Landroid/view/View;)LQt2;

    move-result-object v2

    const/4 v3, 0x0

    if-nez v2, :cond_2

    move v2, v3

    goto :goto_0

    :cond_2
    const/16 v4, 0x287

    iget-object v2, v2, LQt2;->a:LMt2;

    invoke-virtual {v2, v4}, LMt2;->g(I)LSw0;

    move-result-object v2

    iget v2, v2, LSw0;->b:I

    :goto_0
    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    move-result v4

    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    move-result v1

    const/high16 v5, 0x40000000    # 2.0f

    invoke-static {v4, v5}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result v6

    invoke-static {v1, v5}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result v5

    const-string v7, "toolbar"

    if-eqz p2, :cond_5

    iget-object v8, p0, Lcom/swmansion/rnscreens/utils/ScreenDummyLayoutHelper;->d:Landroidx/appcompat/widget/Toolbar;

    if-eqz v8, :cond_4

    const-string v9, ""

    invoke-virtual {v8, v9}, Landroidx/appcompat/widget/Toolbar;->setTitle(Ljava/lang/CharSequence;)V

    iget-object v8, p0, Lcom/swmansion/rnscreens/utils/ScreenDummyLayoutHelper;->d:Landroidx/appcompat/widget/Toolbar;

    if-eqz v8, :cond_3

    invoke-virtual {v8, v3}, Landroidx/appcompat/widget/Toolbar;->setContentInsetStartWithNavigation(I)V

    goto :goto_1

    :cond_3
    invoke-static {v7}, Lbz0;->d0(Ljava/lang/String;)V

    throw v0

    :cond_4
    invoke-static {v7}, Lbz0;->d0(Ljava/lang/String;)V

    throw v0

    :cond_5
    iget-object v8, p0, Lcom/swmansion/rnscreens/utils/ScreenDummyLayoutHelper;->d:Landroidx/appcompat/widget/Toolbar;

    if-eqz v8, :cond_d

    const-string v9, "FontSize123!#$"

    invoke-virtual {v8, v9}, Landroidx/appcompat/widget/Toolbar;->setTitle(Ljava/lang/CharSequence;)V

    iget-object v8, p0, Lcom/swmansion/rnscreens/utils/ScreenDummyLayoutHelper;->d:Landroidx/appcompat/widget/Toolbar;

    if-eqz v8, :cond_c

    iget v9, p0, Lcom/swmansion/rnscreens/utils/ScreenDummyLayoutHelper;->f:I

    invoke-virtual {v8, v9}, Landroidx/appcompat/widget/Toolbar;->setContentInsetStartWithNavigation(I)V

    :goto_1
    sget v8, LcN1;->C:I

    iget-object v8, p0, Lcom/swmansion/rnscreens/utils/ScreenDummyLayoutHelper;->d:Landroidx/appcompat/widget/Toolbar;

    if-eqz v8, :cond_b

    invoke-static {v8}, LsC2;->x(Landroidx/appcompat/widget/Toolbar;)Landroid/widget/TextView;

    move-result-object v7

    if-eqz v7, :cond_7

    const/4 v8, -0x1

    if-eq p1, v8, :cond_6

    int-to-float v8, p1

    goto :goto_2

    :cond_6
    iget v8, p0, Lcom/swmansion/rnscreens/utils/ScreenDummyLayoutHelper;->e:F

    :goto_2
    invoke-virtual {v7, v8}, Landroid/widget/TextView;->setTextSize(F)V

    :cond_7
    iget-object v7, p0, Lcom/swmansion/rnscreens/utils/ScreenDummyLayoutHelper;->a:Landroidx/coordinatorlayout/widget/CoordinatorLayout;

    const-string v8, "coordinatorLayout"

    if-eqz v7, :cond_a

    invoke-virtual {v7, v6, v5}, Landroid/view/View;->measure(II)V

    iget-object v5, p0, Lcom/swmansion/rnscreens/utils/ScreenDummyLayoutHelper;->a:Landroidx/coordinatorlayout/widget/CoordinatorLayout;

    if-eqz v5, :cond_9

    invoke-virtual {v5, v3, v3, v4, v1}, Landroid/view/View;->layout(IIII)V

    iget-object v1, p0, Lcom/swmansion/rnscreens/utils/ScreenDummyLayoutHelper;->b:LOe;

    if-eqz v1, :cond_8

    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    move-result v0

    int-to-float v0, v0

    int-to-float v1, v2

    add-float/2addr v0, v1

    invoke-static {v0}, Lth0;->W(F)F

    move-result v0

    new-instance v1, LLs;

    new-instance v2, LNs;

    invoke-direct {v2, p1, p2}, LNs;-><init>(IZ)V

    invoke-direct {v1, v2, v0}, LLs;-><init>(LNs;F)V

    iput-object v1, p0, Lcom/swmansion/rnscreens/utils/ScreenDummyLayoutHelper;->g:LLs;

    return v0

    :cond_8
    const-string p1, "appBarLayout"

    invoke-static {p1}, Lbz0;->d0(Ljava/lang/String;)V

    throw v0

    :cond_9
    invoke-static {v8}, Lbz0;->d0(Ljava/lang/String;)V

    throw v0

    :cond_a
    invoke-static {v8}, Lbz0;->d0(Ljava/lang/String;)V

    throw v0

    :cond_b
    invoke-static {v7}, Lbz0;->d0(Ljava/lang/String;)V

    throw v0

    :cond_c
    invoke-static {v7}, Lbz0;->d0(Ljava/lang/String;)V

    throw v0

    :cond_d
    invoke-static {v7}, Lbz0;->d0(Ljava/lang/String;)V

    throw v0

    :cond_e
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "[RNScreens] Attempt to use context detached from activity"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public static final getInstance()Lcom/swmansion/rnscreens/utils/ScreenDummyLayoutHelper;
    .locals 1
    .annotation build Lcom/facebook/jni/annotations/DoNotStrip;
    .end annotation

    sget-object v0, Lcom/swmansion/rnscreens/utils/ScreenDummyLayoutHelper;->j:LMM1;

    invoke-virtual {v0}, LMM1;->getInstance()Lcom/swmansion/rnscreens/utils/ScreenDummyLayoutHelper;

    move-result-object v0

    return-object v0
.end method


# virtual methods
.method public final a(Landroid/app/Activity;)V
    .locals 6

    new-instance v0, Landroidx/coordinatorlayout/widget/CoordinatorLayout;

    const/4 v1, 0x0

    invoke-direct {v0, p1, v1}, Landroidx/coordinatorlayout/widget/CoordinatorLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    iput-object v0, p0, Lcom/swmansion/rnscreens/utils/ScreenDummyLayoutHelper;->a:Landroidx/coordinatorlayout/widget/CoordinatorLayout;

    new-instance v0, LOe;

    invoke-direct {v0, p1}, LOe;-><init>(Landroid/content/Context;)V

    new-instance v2, LPF;

    const/4 v3, -0x2

    const/4 v4, -0x1

    invoke-direct {v2, v4, v3}, LPF;-><init>(II)V

    invoke-virtual {v0, v2}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    iput-object v0, p0, Lcom/swmansion/rnscreens/utils/ScreenDummyLayoutHelper;->b:LOe;

    new-instance v0, Landroidx/appcompat/widget/Toolbar;

    invoke-direct {v0, p1, v1}, Landroidx/appcompat/widget/Toolbar;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const-string v2, "FontSize123!#$"

    invoke-virtual {v0, v2}, Landroidx/appcompat/widget/Toolbar;->setTitle(Ljava/lang/CharSequence;)V

    new-instance v2, LNe;

    invoke-direct {v2}, LNe;-><init>()V

    const/4 v3, 0x0

    iput v3, v2, LNe;->a:I

    invoke-virtual {v0, v2}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    iput-object v0, p0, Lcom/swmansion/rnscreens/utils/ScreenDummyLayoutHelper;->d:Landroidx/appcompat/widget/Toolbar;

    sget v2, LcN1;->C:I

    invoke-static {v0}, LsC2;->x(Landroidx/appcompat/widget/Toolbar;)Landroid/widget/TextView;

    move-result-object v0

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v0}, Landroid/widget/TextView;->getTextSize()F

    move-result v0

    iput v0, p0, Lcom/swmansion/rnscreens/utils/ScreenDummyLayoutHelper;->e:F

    iget-object v0, p0, Lcom/swmansion/rnscreens/utils/ScreenDummyLayoutHelper;->d:Landroidx/appcompat/widget/Toolbar;

    const-string v2, "toolbar"

    if-eqz v0, :cond_5

    invoke-virtual {v0}, Landroidx/appcompat/widget/Toolbar;->getContentInsetStartWithNavigation()I

    move-result v0

    iput v0, p0, Lcom/swmansion/rnscreens/utils/ScreenDummyLayoutHelper;->f:I

    iget-object v0, p0, Lcom/swmansion/rnscreens/utils/ScreenDummyLayoutHelper;->b:LOe;

    const-string v3, "appBarLayout"

    if-eqz v0, :cond_4

    iget-object v5, p0, Lcom/swmansion/rnscreens/utils/ScreenDummyLayoutHelper;->d:Landroidx/appcompat/widget/Toolbar;

    if-eqz v5, :cond_3

    invoke-virtual {v0, v5}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    new-instance v0, Landroid/view/View;

    invoke-direct {v0, p1}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    new-instance p1, LPF;

    invoke-direct {p1, v4, v4}, LPF;-><init>(II)V

    invoke-virtual {v0, p1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    iput-object v0, p0, Lcom/swmansion/rnscreens/utils/ScreenDummyLayoutHelper;->c:Landroid/view/View;

    iget-object p1, p0, Lcom/swmansion/rnscreens/utils/ScreenDummyLayoutHelper;->a:Landroidx/coordinatorlayout/widget/CoordinatorLayout;

    if-eqz p1, :cond_2

    iget-object v0, p0, Lcom/swmansion/rnscreens/utils/ScreenDummyLayoutHelper;->b:LOe;

    if-eqz v0, :cond_1

    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    iget-object v0, p0, Lcom/swmansion/rnscreens/utils/ScreenDummyLayoutHelper;->c:Landroid/view/View;

    if-eqz v0, :cond_0

    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    const/4 p1, 0x1

    iput-boolean p1, p0, Lcom/swmansion/rnscreens/utils/ScreenDummyLayoutHelper;->i:Z

    return-void

    :cond_0
    const-string p1, "dummyContentView"

    invoke-static {p1}, Lbz0;->d0(Ljava/lang/String;)V

    throw v1

    :cond_1
    invoke-static {v3}, Lbz0;->d0(Ljava/lang/String;)V

    throw v1

    :cond_2
    const-string p1, "coordinatorLayout"

    invoke-static {p1}, Lbz0;->d0(Ljava/lang/String;)V

    throw v1

    :cond_3
    invoke-static {v2}, Lbz0;->d0(Ljava/lang/String;)V

    throw v1

    :cond_4
    invoke-static {v3}, Lbz0;->d0(Ljava/lang/String;)V

    throw v1

    :cond_5
    invoke-static {v2}, Lbz0;->d0(Ljava/lang/String;)V

    throw v1
.end method

.method public final b(Lcom/facebook/react/bridge/ReactApplicationContext;)Z
    .locals 2

    iget-boolean v0, p0, Lcom/swmansion/rnscreens/utils/ScreenDummyLayoutHelper;->i:Z

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    return v1

    :cond_0
    invoke-virtual {p1}, Lcom/facebook/react/bridge/ReactContext;->hasCurrentActivity()Z

    move-result v0

    if-nez v0, :cond_1

    const/4 p1, 0x0

    return p1

    :cond_1
    invoke-virtual {p1}, Lcom/facebook/react/bridge/ReactContext;->getCurrentActivity()Landroid/app/Activity;

    move-result-object p1

    if-eqz p1, :cond_3

    monitor-enter p0

    :try_start_0
    iget-boolean v0, p0, Lcom/swmansion/rnscreens/utils/ScreenDummyLayoutHelper;->i:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v0, :cond_2

    monitor-exit p0

    return v1

    :cond_2
    :try_start_1
    invoke-virtual {p0, p1}, Lcom/swmansion/rnscreens/utils/ScreenDummyLayoutHelper;->a(Landroid/app/Activity;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit p0

    return v1

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1

    :cond_3
    const-string p1, "[RNScreens] Attempt to use context detached from activity. This could happen only due to race-condition."

    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final c(Lte0;)Lcom/facebook/react/bridge/ReactApplicationContext;
    .locals 2

    iget-object v0, p0, Lcom/swmansion/rnscreens/utils/ScreenDummyLayoutHelper;->h:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    if-nez p1, :cond_0

    new-instance p1, LR71;

    const/16 v1, 0x14

    invoke-direct {p1, v1}, LR71;-><init>(I)V

    :cond_0
    if-eqz v0, :cond_1

    check-cast v0, Lcom/facebook/react/bridge/ReactApplicationContext;

    return-object v0

    :cond_1
    invoke-interface {p1}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object p1

    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final onHostDestroy()V
    .locals 1

    iget-object v0, p0, Lcom/swmansion/rnscreens/utils/ScreenDummyLayoutHelper;->h:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/facebook/react/bridge/ReactApplicationContext;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p0}, Lcom/facebook/react/bridge/ReactContext;->removeLifecycleEventListener(Lcom/facebook/react/bridge/LifecycleEventListener;)V

    :cond_0
    return-void
.end method

.method public final onHostPause()V
    .locals 0

    return-void
.end method

.method public final onHostResume()V
    .locals 2

    new-instance v0, LR71;

    const/16 v1, 0x13

    invoke-direct {v0, v1}, LR71;-><init>(I)V

    invoke-virtual {p0, v0}, Lcom/swmansion/rnscreens/utils/ScreenDummyLayoutHelper;->c(Lte0;)Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/swmansion/rnscreens/utils/ScreenDummyLayoutHelper;->b(Lcom/facebook/react/bridge/ReactApplicationContext;)Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-virtual {v0, p0}, Lcom/facebook/react/bridge/ReactContext;->removeLifecycleEventListener(Lcom/facebook/react/bridge/LifecycleEventListener;)V

    return-void

    :cond_0
    const-string v0, "ScreenDummyLayoutHelper"

    const-string v1, "[RNScreens] Failed to initialise dummy layout in onHostResume."

    invoke-static {v0, v1}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I

    return-void
.end method
