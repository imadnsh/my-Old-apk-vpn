.class public final LPy1;
.super Lzy1;
.source "SourceFile"


# static fields
.field public static final synthetic q:I


# instance fields
.field public final f:Lcom/app/gamebooster/MainActivity;

.field public g:Lzy1;

.field public final h:Ljava/util/ArrayList;

.field public final i:Ljava/util/ArrayList;

.field public final j:Lbi;

.field public final k:Lv42;

.field public final l:Lv42;

.field public final m:Lv42;

.field public final n:LQA;

.field public final o:Lj41;

.field public final p:Lv42;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const-class v0, Lzy1;

    sget-object v1, LIF1;->a:LJF1;

    invoke-virtual {v1, v0}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v0

    invoke-interface {v0}, LXD0;->i()Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Lcom/app/gamebooster/MainActivity;LuP;)V
    .locals 2

    const/4 v0, 0x0

    invoke-direct {p0, p1, v0}, Lzy1;-><init>(Lcom/facebook/react/ReactActivity;Ljava/lang/String;)V

    iput-object p1, p0, LPy1;->f:Lcom/app/gamebooster/MainActivity;

    iput-object p2, p0, LPy1;->g:Lzy1;

    sget-object p1, LD40;->b:Lv42;

    invoke-static {}, LpY0;->r()Ljava/util/List;

    move-result-object p1

    check-cast p1, Ljava/lang/Iterable;

    new-instance p2, Ljava/util/ArrayList;

    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LTj1;

    invoke-interface {v0}, LTj1;->c()Ljava/util/List;

    move-result-object v0

    const-string v1, "createReactActivityLifecycleListeners(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Ljava/lang/Iterable;

    invoke-static {v0, p2}, Lyz;->x0(Ljava/lang/Iterable;Ljava/util/Collection;)V

    goto :goto_0

    :cond_0
    iput-object p2, p0, LPy1;->h:Ljava/util/ArrayList;

    sget-object p1, LD40;->b:Lv42;

    invoke-static {}, LpY0;->r()Ljava/util/List;

    move-result-object p1

    check-cast p1, Ljava/lang/Iterable;

    new-instance p2, Ljava/util/ArrayList;

    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LTj1;

    invoke-interface {v0}, LTj1;->f()V

    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    const-string v1, "createReactActivityHandlers(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Ljava/lang/Iterable;

    invoke-static {v0, p2}, Lyz;->x0(Ljava/lang/Iterable;Ljava/util/Collection;)V

    goto :goto_1

    :cond_1
    iput-object p2, p0, LPy1;->i:Ljava/util/ArrayList;

    new-instance p1, Lbi;

    const/4 p2, 0x0

    invoke-direct {p1, p2}, LcU1;-><init>(I)V

    iput-object p1, p0, LPy1;->j:Lbi;

    new-instance p1, LAy1;

    invoke-direct {p1, p0, p2}, LAy1;-><init>(LPy1;I)V

    invoke-static {p1}, Ls81;->U(Lte0;)Lv42;

    move-result-object p1

    iput-object p1, p0, LPy1;->k:Lv42;

    new-instance p1, LAy1;

    const/4 p2, 0x1

    invoke-direct {p1, p0, p2}, LAy1;-><init>(LPy1;I)V

    invoke-static {p1}, Ls81;->U(Lte0;)Lv42;

    move-result-object p1

    iput-object p1, p0, LPy1;->l:Lv42;

    new-instance p1, LAy1;

    const/4 p2, 0x2

    invoke-direct {p1, p0, p2}, LAy1;-><init>(LPy1;I)V

    invoke-static {p1}, Ls81;->U(Lte0;)Lv42;

    move-result-object p1

    iput-object p1, p0, LPy1;->m:Lv42;

    invoke-static {}, LC90;->a()LQA;

    move-result-object p1

    iput-object p1, p0, LPy1;->n:LQA;

    new-instance p1, Lj41;

    invoke-direct {p1}, Lj41;-><init>()V

    iput-object p1, p0, LPy1;->o:Lj41;

    new-instance p1, LR71;

    const/4 p2, 0x7

    invoke-direct {p1, p2}, LR71;-><init>(I)V

    invoke-static {p1}, Ls81;->U(Lte0;)Lv42;

    move-result-object p1

    iput-object p1, p0, LPy1;->p:Lv42;

    return-void
.end method

.method public static final a(LPy1;Ljava/lang/String;ZLAF;)Ljava/lang/Object;
    .locals 8

    iget-object v0, p0, LPy1;->h:Ljava/util/ArrayList;

    instance-of v1, p3, LDy1;

    if-eqz v1, :cond_0

    move-object v1, p3

    check-cast v1, LDy1;

    iget v2, v1, LDy1;->i:I

    const/high16 v3, -0x80000000

    and-int v4, v2, v3

    if-eqz v4, :cond_0

    sub-int/2addr v2, v3

    iput v2, v1, LDy1;->i:I

    goto :goto_0

    :cond_0
    new-instance v1, LDy1;

    invoke-direct {v1, p0, p3}, LDy1;-><init>(LPy1;LAF;)V

    :goto_0
    iget-object p3, v1, LDy1;->g:Ljava/lang/Object;

    sget-object v2, LTG;->a:LTG;

    iget v3, v1, LDy1;->i:I

    const-class v4, Ljava/lang/String;

    const/4 v5, 0x1

    sget-object v6, LTi2;->a:LTi2;

    if-eqz v3, :cond_2

    if-ne v3, v5, :cond_1

    iget-object p1, v1, LDy1;->f:Ljava/lang/String;

    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_4

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p3, p0, LPy1;->i:Ljava/util/ArrayList;

    invoke-static {p3}, Ltz;->I0(Ljava/lang/Iterable;)Loi;

    move-result-object p3

    new-instance v3, LSB0;

    const/16 v7, 0x19

    invoke-direct {v3, p0, v7}, LSB0;-><init>(LPy1;I)V

    invoke-static {p3, v3}, LuQ1;->p0(LpQ1;Lkotlin/jvm/functions/Function1;)LU70;

    move-result-object p3

    invoke-static {p3}, LuQ1;->j0(LpQ1;)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Landroid/view/ViewGroup;

    if-eqz p3, :cond_9

    const-class p2, Lzy1;

    const-string v1, "e"

    invoke-virtual {p2, v1}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object p2

    invoke-virtual {p2, v5}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    iget-object v1, p0, LPy1;->g:Lzy1;

    invoke-virtual {p2, v1}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    const-string v1, "null cannot be cast to non-null type com.facebook.react.ReactDelegate"

    invoke-static {p2, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p2, Lhz1;

    if-eqz p1, :cond_8

    invoke-virtual {p2, p1}, Lhz1;->d(Ljava/lang/String;)V

    invoke-static {}, LZI;->r()Z

    move-result p1

    const/4 v1, 0x0

    if-eqz p1, :cond_4

    iget-object p1, p2, Lhz1;->g:LkC1;

    if-eqz p1, :cond_3

    check-cast p1, LlC1;

    iget-object p1, p1, LlC1;->c:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/view/ViewGroup;

    check-cast p1, LEB1;

    goto :goto_1

    :cond_3
    move-object p1, v1

    goto :goto_1

    :cond_4
    iget-object p1, p2, Lhz1;->b:LEB1;

    :goto_1
    if-eqz p1, :cond_5

    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object p2

    goto :goto_2

    :cond_5
    move-object p2, v1

    :goto_2
    instance-of v2, p2, Landroid/view/ViewGroup;

    if-eqz v2, :cond_6

    move-object v1, p2

    check-cast v1, Landroid/view/ViewGroup;

    :cond_6
    if-eqz v1, :cond_7

    invoke-virtual {v1, p1}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    :cond_7
    const/4 p2, -0x1

    invoke-virtual {p3, p1, p2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;I)V

    iget-object p0, p0, LPy1;->f:Lcom/app/gamebooster/MainActivity;

    invoke-virtual {p0, p3}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(Landroid/view/View;)V

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_3
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result p1

    if-eqz p1, :cond_c

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LQy1;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    goto :goto_3

    :cond_8
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "Required value was null."

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_9
    if-eqz p2, :cond_b

    invoke-virtual {p0}, LPy1;->b()V

    iput-object p1, v1, LDy1;->f:Ljava/lang/String;

    iput v5, v1, LDy1;->i:I

    if-ne v6, v2, :cond_a

    return-object v2

    :cond_a
    :goto_4
    filled-new-array {v4}, [Ljava/lang/Class;

    move-result-object p2

    filled-new-array {p1}, [Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p2, p1}, LPy1;->d([Ljava/lang/Class;[Ljava/lang/Object;)V

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_5
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result p1

    if-eqz p1, :cond_c

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LQy1;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    goto :goto_5

    :cond_b
    filled-new-array {v4}, [Ljava/lang/Class;

    move-result-object p2

    filled-new-array {p1}, [Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p2, p1}, LPy1;->d([Ljava/lang/Class;[Ljava/lang/Object;)V

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_6
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result p1

    if-eqz p1, :cond_c

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LQy1;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    goto :goto_6

    :cond_c
    return-object v6
.end method

.method public static synthetic f(LPy1;Lkotlin/jvm/functions/Function2;)V
    .locals 1

    sget-object v0, LVG;->a:LVG;

    invoke-virtual {p0, v0, p1}, LPy1;->e(LVG;Lkotlin/jvm/functions/Function2;)V

    return-void
.end method


# virtual methods
.method public final b()V
    .locals 1

    iget-object v0, p0, LPy1;->m:Lv42;

    invoke-virtual {v0}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    new-instance v0, Ljava/lang/ClassCastException;

    invoke-direct {v0}, Ljava/lang/ClassCastException;-><init>()V

    throw v0
.end method

.method public final c(Ljava/lang/String;)Ljava/lang/Object;
    .locals 4

    iget-object v0, p0, LPy1;->j:Lbi;

    invoke-virtual {v0, p1}, LcU1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/reflect/Method;

    const/4 v2, 0x0

    if-nez v1, :cond_0

    const-class v1, Lzy1;

    invoke-virtual {v1, p1, v2}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v1

    const/4 v3, 0x1

    invoke-virtual {v1, v3}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    invoke-virtual {v0, p1, v1}, LcU1;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    iget-object p1, p0, LPy1;->g:Lzy1;

    invoke-virtual {v1, p1, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final composeLaunchOptions()Landroid/os/Bundle;
    .locals 1

    const-string v0, "composeLaunchOptions"

    invoke-virtual {p0, v0}, LPy1;->c(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/os/Bundle;

    return-object v0
.end method

.method public final createRootView()LEB1;
    .locals 1

    const-string v0, "createRootView"

    invoke-virtual {p0, v0}, LPy1;->c(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LEB1;

    return-object v0
.end method

.method public final d([Ljava/lang/Class;[Ljava/lang/Object;)V
    .locals 3

    iget-object v0, p0, LPy1;->j:Lbi;

    const-string v1, "loadApp"

    invoke-virtual {v0, v1}, LcU1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/reflect/Method;

    if-nez v2, :cond_0

    array-length v2, p1

    invoke-static {p1, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p1

    check-cast p1, [Ljava/lang/Class;

    const-class v2, Lzy1;

    invoke-virtual {v2, v1, p1}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v2

    const/4 p1, 0x1

    invoke-virtual {v2, p1}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    invoke-virtual {v0, v1, v2}, LcU1;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    iget-object p1, p0, LPy1;->g:Lzy1;

    array-length v0, p2

    invoke-static {p2, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p2

    invoke-virtual {v2, p1, p2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public final e(LVG;Lkotlin/jvm/functions/Function2;)V
    .locals 3

    iget-object v0, p0, LPy1;->f:Lcom/app/gamebooster/MainActivity;

    invoke-static {v0}, LC90;->N(LXN0;)LKN0;

    move-result-object v0

    new-instance v1, LBy1;

    const/4 v2, 0x0

    invoke-direct {v1, p0, p2, v2}, LBy1;-><init>(LPy1;Lkotlin/jvm/functions/Function2;LyF;)V

    const/4 p2, 0x1

    invoke-static {v0, v2, p1, v1, p2}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    return-void
.end method

.method public final getContext()Landroid/content/Context;
    .locals 1

    const-string v0, "getContext"

    invoke-virtual {p0, v0}, LPy1;->c(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/Context;

    return-object v0
.end method

.method public final getLaunchOptions()Landroid/os/Bundle;
    .locals 1

    const-string v0, "getLaunchOptions"

    invoke-virtual {p0, v0}, LPy1;->c(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/os/Bundle;

    return-object v0
.end method

.method public final getMainComponentName()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LPy1;->g:Lzy1;

    invoke-virtual {v0}, Lzy1;->getMainComponentName()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final getPlainActivity()Landroid/app/Activity;
    .locals 1

    const-string v0, "getPlainActivity"

    invoke-virtual {p0, v0}, LPy1;->c(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/Activity;

    return-object v0
.end method

.method public final getReactDelegate()Lhz1;
    .locals 1

    const-string v0, "getReactDelegate"

    invoke-virtual {p0, v0}, LPy1;->c(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lhz1;

    return-object v0
.end method

.method public final getReactHost()LGz1;
    .locals 1

    iget-object v0, p0, LPy1;->l:Lv42;

    invoke-virtual {v0}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LGz1;

    return-object v0
.end method

.method public final getReactInstanceManager()LnA1;
    .locals 2

    iget-object v0, p0, LPy1;->g:Lzy1;

    invoke-virtual {v0}, Lzy1;->getReactInstanceManager()LnA1;

    move-result-object v0

    const-string v1, "getReactInstanceManager(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method

.method public final getReactNativeHost()LUA1;
    .locals 1

    iget-object v0, p0, LPy1;->k:Lv42;

    invoke-virtual {v0}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LUA1;

    return-object v0
.end method

.method public final isFabricEnabled()Z
    .locals 1

    const-string v0, "isFabricEnabled"

    invoke-virtual {p0, v0}, LPy1;->c(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0
.end method

.method public final isWideColorGamutEnabled()Z
    .locals 1

    const-string v0, "isWideColorGamutEnabled"

    invoke-virtual {p0, v0}, LPy1;->c(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0
.end method

.method public final loadApp(Ljava/lang/String;)V
    .locals 3

    sget-object v0, LVG;->d:LVG;

    new-instance v1, LCy1;

    const/4 v2, 0x0

    invoke-direct {v1, p0, p1, v2}, LCy1;-><init>(LPy1;Ljava/lang/String;LyF;)V

    invoke-virtual {p0, v0, v1}, LPy1;->e(LVG;Lkotlin/jvm/functions/Function2;)V

    return-void
.end method

.method public final onActivityResult(IILandroid/content/Intent;)V
    .locals 6

    new-instance v0, LFy1;

    const/4 v5, 0x0

    move-object v1, p0

    move v2, p1

    move v3, p2

    move-object v4, p3

    invoke-direct/range {v0 .. v5}, LFy1;-><init>(LPy1;IILandroid/content/Intent;LyF;)V

    invoke-static {p0, v0}, LPy1;->f(LPy1;Lkotlin/jvm/functions/Function2;)V

    return-void
.end method

.method public final onBackPressed()Z
    .locals 5

    iget-object v0, p0, LPy1;->n:LQA;

    invoke-virtual {v0}, LnB0;->R()Z

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    goto :goto_2

    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    const/16 v2, 0xa

    iget-object v3, p0, LPy1;->h:Ljava/util/ArrayList;

    invoke-static {v3, v2}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v2

    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LQy1;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_2
    move v2, v1

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    const/4 v4, 0x1

    if-eqz v3, :cond_4

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    if-nez v2, :cond_3

    if-eqz v3, :cond_2

    :cond_3
    move v2, v4

    goto :goto_1

    :cond_4
    iget-object v0, p0, LPy1;->g:Lzy1;

    invoke-virtual {v0}, Lzy1;->onBackPressed()Z

    move-result v0

    if-nez v2, :cond_6

    if-eqz v0, :cond_5

    goto :goto_3

    :cond_5
    :goto_2
    return v1

    :cond_6
    :goto_3
    return v4
.end method

.method public final onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 2

    const-string v0, "newConfig"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, LGy1;

    const/4 v1, 0x0

    invoke-direct {v0, p0, p1, v1}, LGy1;-><init>(LPy1;Landroid/content/res/Configuration;LyF;)V

    invoke-static {p0, v0}, LPy1;->f(LPy1;Lkotlin/jvm/functions/Function2;)V

    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 6

    iget-object v0, p0, LPy1;->i:Ljava/util/ArrayList;

    invoke-static {v0}, Ltz;->I0(Ljava/lang/Iterable;)Loi;

    move-result-object v0

    new-instance v1, LSB0;

    const/16 v2, 0x18

    invoke-direct {v1, p0, v2}, LSB0;-><init>(LPy1;I)V

    invoke-static {v0, v1}, LuQ1;->p0(LpQ1;Lkotlin/jvm/functions/Function1;)LU70;

    move-result-object v0

    invoke-static {v0}, LuQ1;->j0(LpQ1;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lzy1;

    iget-object v1, p0, LPy1;->f:Lcom/app/gamebooster/MainActivity;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_0

    const-class v2, Lcom/facebook/react/ReactActivity;

    const-string v3, "c"

    invoke-virtual {v2, v3}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v2

    const/4 v3, 0x1

    invoke-virtual {v2, v3}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    const-class v4, Ljava/lang/reflect/Field;

    const-string v5, "accessFlags"

    invoke-virtual {v4, v5}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v4

    invoke-virtual {v4, v3}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    invoke-virtual {v2}, Ljava/lang/reflect/Field;->getModifiers()I

    move-result v3

    and-int/lit8 v3, v3, -0x11

    invoke-virtual {v4, v2, v3}, Ljava/lang/reflect/Field;->setInt(Ljava/lang/Object;I)V

    invoke-virtual {v2, v1, v0}, Ljava/lang/reflect/Field;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    iput-object v0, p0, LPy1;->g:Lzy1;

    invoke-virtual {v0, p1}, Lzy1;->onCreate(Landroid/os/Bundle;)V

    goto :goto_0

    :cond_0
    sget-object p1, LVG;->d:LVG;

    new-instance v0, LHy1;

    const/4 v2, 0x0

    invoke-direct {v0, p0, v2}, LHy1;-><init>(LPy1;LyF;)V

    invoke-virtual {p0, p1, v0}, LPy1;->e(LVG;Lkotlin/jvm/functions/Function2;)V

    :goto_0
    iget-object p1, p0, LPy1;->h:Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LQy1;

    invoke-interface {v0, v1}, LQy1;->a(Lcom/app/gamebooster/MainActivity;)V

    goto :goto_1

    :cond_1
    return-void
.end method

.method public final onDestroy()V
    .locals 4

    iget-object v0, p0, LPy1;->p:Lv42;

    invoke-virtual {v0}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LSG;

    new-instance v1, LIy1;

    const/4 v2, 0x0

    invoke-direct {v1, p0, v2}, LIy1;-><init>(LPy1;LyF;)V

    const/4 v3, 0x3

    invoke-static {v0, v2, v2, v1, v3}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    return-void
.end method

.method public final onKeyDown(ILandroid/view/KeyEvent;)Z
    .locals 5

    const-string v0, "event"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LPy1;->n:LQA;

    invoke-virtual {v0}, LnB0;->R()Z

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    goto :goto_1

    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    const/16 v2, 0xa

    iget-object v3, p0, LPy1;->i:Ljava/util/ArrayList;

    invoke-static {v3, v2}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v2

    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-nez v3, :cond_6

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_1
    move v2, v1

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    const/4 v4, 0x1

    if-eqz v3, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    if-nez v2, :cond_2

    if-eqz v3, :cond_1

    :cond_2
    move v2, v4

    goto :goto_0

    :cond_3
    if-nez v2, :cond_5

    iget-object v0, p0, LPy1;->g:Lzy1;

    invoke-virtual {v0, p1, p2}, Lzy1;->onKeyDown(ILandroid/view/KeyEvent;)Z

    move-result p1

    if-eqz p1, :cond_4

    goto :goto_2

    :cond_4
    :goto_1
    return v1

    :cond_5
    :goto_2
    return v4

    :cond_6
    invoke-static {v2}, LGD0;->d(Ljava/util/Iterator;)Ljava/lang/ClassCastException;

    move-result-object p1

    throw p1
.end method

.method public final onKeyLongPress(ILandroid/view/KeyEvent;)Z
    .locals 5

    const-string v0, "event"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LPy1;->n:LQA;

    invoke-virtual {v0}, LnB0;->R()Z

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    goto :goto_1

    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    const/16 v2, 0xa

    iget-object v3, p0, LPy1;->i:Ljava/util/ArrayList;

    invoke-static {v3, v2}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v2

    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-nez v3, :cond_6

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_1
    move v2, v1

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    const/4 v4, 0x1

    if-eqz v3, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    if-nez v2, :cond_2

    if-eqz v3, :cond_1

    :cond_2
    move v2, v4

    goto :goto_0

    :cond_3
    if-nez v2, :cond_5

    iget-object v0, p0, LPy1;->g:Lzy1;

    invoke-virtual {v0, p1, p2}, Lzy1;->onKeyLongPress(ILandroid/view/KeyEvent;)Z

    move-result p1

    if-eqz p1, :cond_4

    goto :goto_2

    :cond_4
    :goto_1
    return v1

    :cond_5
    :goto_2
    return v4

    :cond_6
    invoke-static {v2}, LGD0;->d(Ljava/util/Iterator;)Ljava/lang/ClassCastException;

    move-result-object p1

    throw p1
.end method

.method public final onKeyUp(ILandroid/view/KeyEvent;)Z
    .locals 5

    const-string v0, "event"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LPy1;->n:LQA;

    invoke-virtual {v0}, LnB0;->R()Z

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    goto :goto_1

    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    const/16 v2, 0xa

    iget-object v3, p0, LPy1;->i:Ljava/util/ArrayList;

    invoke-static {v3, v2}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v2

    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-nez v3, :cond_6

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_1
    move v2, v1

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    const/4 v4, 0x1

    if-eqz v3, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    if-nez v2, :cond_2

    if-eqz v3, :cond_1

    :cond_2
    move v2, v4

    goto :goto_0

    :cond_3
    if-nez v2, :cond_5

    iget-object v0, p0, LPy1;->g:Lzy1;

    invoke-virtual {v0, p1, p2}, Lzy1;->onKeyUp(ILandroid/view/KeyEvent;)Z

    move-result p1

    if-eqz p1, :cond_4

    goto :goto_2

    :cond_4
    :goto_1
    return v1

    :cond_5
    :goto_2
    return v4

    :cond_6
    invoke-static {v2}, LGD0;->d(Ljava/util/Iterator;)Ljava/lang/ClassCastException;

    move-result-object p1

    throw p1
.end method

.method public final onNewIntent(Landroid/content/Intent;)Z
    .locals 5

    iget-object v0, p0, LPy1;->n:LQA;

    invoke-virtual {v0}, LnB0;->R()Z

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    goto :goto_2

    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    const/16 v2, 0xa

    iget-object v3, p0, LPy1;->h:Ljava/util/ArrayList;

    invoke-static {v3, v2}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v2

    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LQy1;

    invoke-interface {v3, p1}, LQy1;->onNewIntent(Landroid/content/Intent;)Z

    move-result v3

    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v3

    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_2
    move v2, v1

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    const/4 v4, 0x1

    if-eqz v3, :cond_4

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    if-nez v2, :cond_3

    if-eqz v3, :cond_2

    :cond_3
    move v2, v4

    goto :goto_1

    :cond_4
    iget-object v0, p0, LPy1;->g:Lzy1;

    invoke-virtual {v0, p1}, Lzy1;->onNewIntent(Landroid/content/Intent;)Z

    move-result p1

    if-nez v2, :cond_6

    if-eqz p1, :cond_5

    goto :goto_3

    :cond_5
    :goto_2
    return v1

    :cond_6
    :goto_3
    return v4
.end method

.method public final onPause()V
    .locals 2

    new-instance v0, LJy1;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, LJy1;-><init>(LPy1;LyF;)V

    invoke-static {p0, v0}, LPy1;->f(LPy1;Lkotlin/jvm/functions/Function2;)V

    return-void
.end method

.method public final onRequestPermissionsResult(I[Ljava/lang/String;[I)V
    .locals 7

    const-string v0, "permissions"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "grantResults"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, LKy1;

    const/4 v6, 0x0

    move-object v2, p0

    move v3, p1

    move-object v4, p2

    move-object v5, p3

    invoke-direct/range {v1 .. v6}, LKy1;-><init>(LPy1;I[Ljava/lang/String;[ILyF;)V

    invoke-static {p0, v1}, LPy1;->f(LPy1;Lkotlin/jvm/functions/Function2;)V

    return-void
.end method

.method public final onResume()V
    .locals 2

    new-instance v0, LLy1;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, LLy1;-><init>(LPy1;LyF;)V

    invoke-static {p0, v0}, LPy1;->f(LPy1;Lkotlin/jvm/functions/Function2;)V

    return-void
.end method

.method public final onUserLeaveHint()V
    .locals 2

    new-instance v0, LMy1;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, LMy1;-><init>(LPy1;LyF;)V

    invoke-static {p0, v0}, LPy1;->f(LPy1;Lkotlin/jvm/functions/Function2;)V

    return-void
.end method

.method public final onWindowFocusChanged(Z)V
    .locals 2

    new-instance v0, LNy1;

    const/4 v1, 0x0

    invoke-direct {v0, p0, p1, v1}, LNy1;-><init>(LPy1;ZLyF;)V

    invoke-static {p0, v0}, LPy1;->f(LPy1;Lkotlin/jvm/functions/Function2;)V

    return-void
.end method

.method public final requestPermissions([Ljava/lang/String;ILdn1;)V
    .locals 7

    const-string v0, "permissions"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, LOy1;

    const/4 v6, 0x0

    move-object v2, p0

    move-object v3, p1

    move v4, p2

    move-object v5, p3

    invoke-direct/range {v1 .. v6}, LOy1;-><init>(LPy1;[Ljava/lang/String;ILdn1;LyF;)V

    invoke-static {p0, v1}, LPy1;->f(LPy1;Lkotlin/jvm/functions/Function2;)V

    return-void
.end method
