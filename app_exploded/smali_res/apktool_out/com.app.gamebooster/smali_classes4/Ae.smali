.class public final synthetic LAe;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;I)V
    .locals 0

    .line 1
    iput p3, p0, LAe;->a:I

    iput p1, p0, LAe;->b:I

    iput-object p2, p0, LAe;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;II)V
    .locals 0

    .line 2
    iput p3, p0, LAe;->a:I

    iput-object p1, p0, LAe;->c:Ljava/lang/Object;

    iput p2, p0, LAe;->b:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 6

    iget v0, p0, LAe;->a:I

    const/4 v1, 0x0

    iget v2, p0, LAe;->b:I

    iget-object v3, p0, LAe;->c:Ljava/lang/Object;

    packed-switch v0, :pswitch_data_0

    check-cast v3, Lcom/applovin/impl/r2;

    invoke-static {v3, v2}, Lcom/applovin/impl/r2;->d(Lcom/applovin/impl/r2;I)V

    return-void

    :pswitch_0
    check-cast v3, Lcom/applovin/impl/sdk/j$a;

    invoke-static {v3, v2}, Lcom/applovin/impl/sdk/j;->b(Lcom/applovin/impl/sdk/j$a;I)V

    return-void

    :pswitch_1
    check-cast v3, Lcom/applovin/impl/adview/a;

    invoke-static {v3, v2}, Lcom/applovin/impl/adview/a;->q(Lcom/applovin/impl/adview/a;I)V

    return-void

    :pswitch_2
    check-cast v3, Lcom/google/android/material/sidesheet/SideSheetBehavior;

    iget-object v0, v3, Lcom/google/android/material/sidesheet/SideSheetBehavior;->p:Ljava/lang/ref/WeakReference;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/View;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_1

    invoke-virtual {v3, v0, v2, v1}, Lcom/google/android/material/sidesheet/SideSheetBehavior;->u(Landroid/view/View;IZ)V

    :cond_1
    return-void

    :pswitch_3
    check-cast v3, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    iput v2, v3, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->m:I

    return-void

    :pswitch_4
    check-cast v3, Lsh0;

    invoke-virtual {v3, v2}, Lsh0;->P(I)V

    return-void

    :pswitch_5
    check-cast v3, LAB1;

    const-string v0, "pre_rootView.onAttachedToReactInstance"

    invoke-static {v0, v2}, Lth0;->r(Ljava/lang/String;I)V

    check-cast v3, LEB1;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, LWz0;

    invoke-direct {v0, v3}, LWz0;-><init>(Landroid/view/ViewGroup;)V

    iput-object v0, v3, LEB1;->h:LWz0;

    sget-boolean v0, Lcom/facebook/react/config/ReactFeatureFlags;->dispatchPointerEvents:Z

    if-eqz v0, :cond_2

    new-instance v0, LSz0;

    invoke-direct {v0, v3}, LSz0;-><init>(Landroid/view/ViewGroup;)V

    iput-object v0, v3, LEB1;->i:LSz0;

    :cond_2
    return-void

    :pswitch_6
    check-cast v3, Ljava/lang/ref/WeakReference;

    sget-object v0, Lcom/facebook/react/runtime/ReactHostImpl;->A:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {v3}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/facebook/react/runtime/ReactInstance;

    if-eqz v0, :cond_3

    invoke-virtual {v0, v2}, Lcom/facebook/react/runtime/ReactInstance;->f(I)V

    :cond_3
    return-void

    :pswitch_7
    check-cast v3, Lcom/applovin/mediation/nativeAds/adPlacer/MaxAdPlacer;

    invoke-static {v3, v2}, Lcom/applovin/mediation/nativeAds/adPlacer/MaxAdPlacer;->a(Lcom/applovin/mediation/nativeAds/adPlacer/MaxAdPlacer;I)V

    return-void

    :pswitch_8
    check-cast v3, Lcom/google/android/material/button/MaterialButton;

    sget-object v0, Lcom/google/android/material/button/MaterialButton;->N:[I

    invoke-virtual {v3, v2}, Lcom/google/android/material/button/MaterialButton;->setIconSize(I)V

    return-void

    :pswitch_9
    check-cast v3, LrG0;

    iget-object v0, v3, LrG0;->a:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-static {v0}, LpY0;->t(Lcom/facebook/react/bridge/ReactContext;)I

    move-result v0

    if-eq v0, v2, :cond_4

    iget-object v0, v3, LrG0;->a:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-virtual {v0}, Lcom/facebook/react/bridge/ReactContext;->getCurrentActivity()Landroid/app/Activity;

    move-result-object v0

    if-eqz v0, :cond_4

    invoke-virtual {v0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    if-eqz v0, :cond_4

    invoke-virtual {v0, v2}, Landroid/view/Window;->setSoftInputMode(I)V

    :cond_4
    return-void

    :pswitch_a
    check-cast v3, LfM;

    iget-object v0, v3, LfM;->b:Ljava/util/HashMap;

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, v3, LfM;->c:Ljava/util/HashMap;

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v3}, Landroid/view/View;->invalidate()V

    return-void

    :pswitch_b
    check-cast v3, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;

    invoke-static {v3, v2}, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->b(Lcom/qmdeve/blurview/base/BaseBlurViewGroup;I)V

    return-void

    :pswitch_c
    check-cast v3, Lcom/qmdeve/blurview/base/BaseBlurView;

    invoke-static {v3, v2}, Lcom/qmdeve/blurview/base/BaseBlurView;->c(Lcom/qmdeve/blurview/base/BaseBlurView;I)V

    return-void

    :pswitch_d
    check-cast v3, LKj;

    iget-object v0, v3, LKj;->b:LMj;

    const/4 v3, -0x3

    const/4 v4, -0x2

    const/4 v5, 0x1

    if-eq v2, v3, :cond_8

    if-eq v2, v4, :cond_8

    const/4 v1, -0x1

    if-eq v2, v1, :cond_6

    if-eq v2, v5, :cond_5

    const-string v0, "AudioFocusManager"

    const-string v1, "Unknown focus change type: "

    invoke-static {v2, v1, v0}, LGD0;->q(ILjava/lang/String;Ljava/lang/String;)V

    goto :goto_2

    :cond_5
    const/4 v1, 0x2

    invoke-virtual {v0, v1}, LMj;->c(I)V

    iget-object v0, v0, LMj;->c:LLj;

    if-eqz v0, :cond_c

    invoke-interface {v0, v5}, LLj;->executePlayerCommand(I)V

    goto :goto_2

    :cond_6
    iget-object v2, v0, LMj;->c:LLj;

    if-eqz v2, :cond_7

    invoke-interface {v2, v1}, LLj;->executePlayerCommand(I)V

    :cond_7
    invoke-virtual {v0}, LMj;->a()V

    invoke-virtual {v0, v5}, LMj;->c(I)V

    goto :goto_2

    :cond_8
    if-eq v2, v4, :cond_a

    iget-object v2, v0, LMj;->d:Landroidx/media3/common/AudioAttributes;

    if-eqz v2, :cond_9

    iget v2, v2, Landroidx/media3/common/AudioAttributes;->contentType:I

    if-ne v2, v5, :cond_9

    goto :goto_1

    :cond_9
    const/4 v1, 0x4

    invoke-virtual {v0, v1}, LMj;->c(I)V

    goto :goto_2

    :cond_a
    :goto_1
    iget-object v2, v0, LMj;->c:LLj;

    if-eqz v2, :cond_b

    invoke-interface {v2, v1}, LLj;->executePlayerCommand(I)V

    :cond_b
    const/4 v1, 0x3

    invoke-virtual {v0, v1}, LMj;->c(I)V

    :cond_c
    :goto_2
    return-void

    :pswitch_e
    check-cast v3, Lcom/facebook/react/bridge/Promise;

    invoke-static {v2, v3}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->q(ILcom/facebook/react/bridge/Promise;)V

    return-void

    :pswitch_f
    check-cast v3, Ljava/util/function/IntConsumer;

    invoke-interface {v3, v2}, Ljava/util/function/IntConsumer;->accept(I)V

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
