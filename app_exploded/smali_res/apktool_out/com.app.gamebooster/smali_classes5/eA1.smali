.class public final synthetic LeA1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    iput p2, p0, LeA1;->a:I

    iput-object p1, p0, LeA1;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 13

    iget v0, p0, LeA1;->a:I

    const/4 v1, 0x2

    const/4 v2, 0x3

    const/4 v3, 0x1

    const/4 v4, 0x0

    const/4 v5, 0x0

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LeA1;->b:Ljava/lang/Object;

    check-cast v0, LPQ1;

    invoke-virtual {v0}, LPQ1;->invoke()Ljava/lang/Object;

    return-void

    :pswitch_0
    iget-object v0, p0, LeA1;->b:Ljava/lang/Object;

    check-cast v0, Landroid/widget/EditText;

    instance-of v1, v0, Lsz1;

    if-eqz v1, :cond_0

    check-cast v0, Lsz1;

    invoke-virtual {v0}, Lsz1;->i()Z

    goto :goto_0

    :cond_0
    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroid/view/View;->requestFocus()Z

    :cond_1
    :goto_0
    return-void

    :pswitch_1
    iget-object v0, p0, LeA1;->b:Ljava/lang/Object;

    check-cast v0, Lcom/unity3d/ads/core/domain/InternalLoadListener;

    invoke-static {v0}, Lcom/unity3d/services/ads/UnityAdsImplementation;->b(Lcom/unity3d/ads/core/domain/InternalLoadListener;)V

    return-void

    :pswitch_2
    iget-object v0, p0, LeA1;->b:Ljava/lang/Object;

    check-cast v0, LKi2;

    invoke-virtual {v0}, LKi2;->a()V

    return-void

    :pswitch_3
    iget-object v0, p0, LeA1;->b:Ljava/lang/Object;

    check-cast v0, LTc2;

    sget-object v1, LTc2;->m:LTc2$a;

    iput-boolean v3, v0, LTc2;->l:Z

    :try_start_0
    iget-object v1, v0, LTc2;->h:Ljava/lang/reflect/Method;

    if-nez v1, :cond_2

    sget-object v1, LTc2;->m:LTc2$a;

    sget-object v6, LTc2;->o:Ljava/lang/Class;

    invoke-static {v1, v6}, LTc2$a;->a(LTc2$a;Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v1

    iput-object v1, v0, LTc2;->h:Ljava/lang/reflect/Method;

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v1, v3}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    goto :goto_1

    :catchall_0
    move-exception v1

    goto/16 :goto_3

    :cond_2
    :goto_1
    iget-object v1, v0, LTc2;->h:Ljava/lang/reflect/Method;

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v3, v0, LTc2;->g:Ljava/lang/Object;

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    iget-object v6, v0, LTc2;->a:LWl0;

    check-cast v6, Lcom/onesignal/core/internal/application/impl/a;

    iget-object v6, v6, Lcom/onesignal/core/internal/application/impl/a;->e:Landroid/content/Context;

    invoke-static {v6}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v6}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v6

    const-string v7, "inapp"

    filled-new-array {v2, v6, v7, v5}, [Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v1, v3, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    const-string v2, "null cannot be cast to non-null type android.os.Bundle"

    invoke-static {v1, v2}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Landroid/os/Bundle;

    const-string v2, "RESPONSE_CODE"

    invoke-virtual {v1, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    move-result v2

    if-nez v2, :cond_6

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    const-string v5, "INAPP_PURCHASE_ITEM_LIST"

    invoke-virtual {v1, v5}, Landroid/os/Bundle;->getStringArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    move-result-object v5

    const-string v6, "INAPP_PURCHASE_DATA_LIST"

    invoke-virtual {v1, v6}, Landroid/os/Bundle;->getStringArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    move-result-object v1

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v6

    move v7, v4

    :goto_2
    if-ge v7, v6, :cond_4

    invoke-virtual {v1, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/String;

    invoke-static {v5}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v5, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/String;

    new-instance v10, Lorg/json/JSONObject;

    invoke-direct {v10, v8}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    const-string v8, "purchaseToken"

    invoke-virtual {v10, v8}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    iget-object v10, v0, LTc2;->j:Ljava/util/ArrayList;

    invoke-virtual {v10, v8}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_3

    invoke-virtual {v3, v8}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_3

    invoke-virtual {v3, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v2, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_3
    add-int/lit8 v7, v7, 0x1

    goto :goto_2

    :cond_4
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v5

    if-lez v5, :cond_5

    invoke-virtual {v0, v2, v3}, LTc2;->a(Ljava/util/ArrayList;Ljava/util/ArrayList;)V

    goto :goto_4

    :cond_5
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v1

    if-nez v1, :cond_6

    iput-boolean v4, v0, LTc2;->k:Z

    iget-object v1, v0, LTc2;->b:LCo0;

    const-string v2, "GTPlayerPurchases"

    const-string v3, "ExistingPurchases"

    sget-object v5, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    check-cast v1, Llr1;

    invoke-virtual {v1, v5, v2, v3}, Llr1;->e(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_4

    :goto_3
    invoke-virtual {v1}, Ljava/lang/Throwable;->printStackTrace()V

    :cond_6
    :goto_4
    iput-boolean v4, v0, LTc2;->l:Z

    return-void

    :pswitch_4
    iget-object v0, p0, LeA1;->b:Ljava/lang/Object;

    check-cast v0, LQ82;

    iget-object v6, v0, LQ82;->b:LjU;

    iput-object v5, v0, LQ82;->n:LeA1;

    iget-object v7, v0, LQ82;->m:LX31;

    iget-object v0, v0, LQ82;->a:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->isFocused()Z

    move-result v8

    if-nez v8, :cond_7

    invoke-virtual {v0}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/View;->findFocus()Landroid/view/View;

    move-result-object v0

    if-eqz v0, :cond_7

    invoke-virtual {v0}, Landroid/view/View;->onCheckIsTextEditor()Z

    move-result v0

    if-ne v0, v3, :cond_7

    invoke-virtual {v7}, LX31;->h()V

    goto/16 :goto_b

    :cond_7
    iget-object v0, v7, LX31;->a:[Ljava/lang/Object;

    iget v8, v7, LX31;->c:I

    move v10, v4

    move-object v9, v5

    :goto_5
    if-ge v10, v8, :cond_e

    aget-object v11, v0, v10

    check-cast v11, LP82;

    invoke-virtual {v11}, Ljava/lang/Enum;->ordinal()I

    move-result v12

    if-eqz v12, :cond_c

    if-eq v12, v3, :cond_b

    if-eq v12, v1, :cond_9

    if-ne v12, v2, :cond_8

    goto :goto_6

    :cond_8
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v0

    :cond_9
    :goto_6
    sget-object v12, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v5, v12}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v12

    if-nez v12, :cond_d

    sget-object v9, LP82;->c:LP82;

    if-ne v11, v9, :cond_a

    move v9, v3

    goto :goto_7

    :cond_a
    move v9, v4

    :goto_7
    invoke-static {v9}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v9

    goto :goto_9

    :cond_b
    sget-object v5, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    :goto_8
    move-object v9, v5

    goto :goto_9

    :cond_c
    sget-object v5, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    goto :goto_8

    :cond_d
    :goto_9
    add-int/lit8 v10, v10, 0x1

    goto :goto_5

    :cond_e
    invoke-virtual {v7}, LX31;->h()V

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v5, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_f

    iget-object v0, v6, LjU;->c:Ljava/lang/Object;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/inputmethod/InputMethodManager;

    iget-object v1, v6, LjU;->b:Ljava/lang/Object;

    check-cast v1, Landroid/view/View;

    invoke-virtual {v0, v1}, Landroid/view/inputmethod/InputMethodManager;->restartInput(Landroid/view/View;)V

    :cond_f
    if-eqz v9, :cond_11

    invoke-virtual {v9}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_10

    iget-object v0, v6, LjU;->d:Ljava/lang/Object;

    check-cast v0, LzX1;

    iget-object v0, v0, LzX1;->a:Ljava/lang/Object;

    check-cast v0, LT41;

    invoke-virtual {v0}, LT41;->B()V

    goto :goto_a

    :cond_10
    iget-object v0, v6, LjU;->d:Ljava/lang/Object;

    check-cast v0, LzX1;

    iget-object v0, v0, LzX1;->a:Ljava/lang/Object;

    check-cast v0, LT41;

    invoke-virtual {v0}, LT41;->r()V

    :cond_11
    :goto_a
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v5, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_12

    iget-object v0, v6, LjU;->c:Ljava/lang/Object;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/inputmethod/InputMethodManager;

    iget-object v1, v6, LjU;->b:Ljava/lang/Object;

    check-cast v1, Landroid/view/View;

    invoke-virtual {v0, v1}, Landroid/view/inputmethod/InputMethodManager;->restartInput(Landroid/view/View;)V

    :cond_12
    :goto_b
    return-void

    :pswitch_5
    iget-object v0, p0, LeA1;->b:Ljava/lang/Object;

    check-cast v0, Lcom/google/android/material/textfield/TextInputLayout;

    iget-object v0, v0, Lcom/google/android/material/textfield/TextInputLayout;->e:Landroid/widget/EditText;

    invoke-virtual {v0}, Landroid/view/View;->requestLayout()V

    return-void

    :pswitch_6
    iget-object v0, p0, LeA1;->b:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/Tb;

    invoke-static {v0}, Lcom/ironsource/Tb;->b(Lcom/ironsource/Tb;)V

    return-void

    :pswitch_7
    iget-object v0, p0, LeA1;->b:Ljava/lang/Object;

    check-cast v0, Ld62;

    invoke-virtual {v0}, Ljg0;->m()V

    return-void

    :pswitch_8
    iget-object v0, p0, LeA1;->b:Ljava/lang/Object;

    check-cast v0, LsV0;

    iget-boolean v1, v0, LsV0;->a:Z

    if-eqz v1, :cond_13

    invoke-virtual {v0}, LsV0;->d()V

    :cond_13
    return-void

    :pswitch_9
    iget-object v0, p0, LeA1;->b:Ljava/lang/Object;

    check-cast v0, Lj52;

    invoke-virtual {v0}, Lj52;->e()V

    return-void

    :pswitch_a
    iget-object v0, p0, LeA1;->b:Ljava/lang/Object;

    check-cast v0, LD42;

    iget-object v0, v0, LD42;->a:LC42;

    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v1

    instance-of v2, v1, Landroid/view/ViewGroup;

    if-eqz v2, :cond_14

    check-cast v1, Landroid/view/ViewGroup;

    invoke-virtual {v1, v0}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    :cond_14
    return-void

    :pswitch_b
    iget-object v0, p0, LeA1;->b:Ljava/lang/Object;

    check-cast v0, Lcom/facebook/react/fabric/mounting/SurfaceMountingManager;

    invoke-static {v0}, Lcom/facebook/react/fabric/mounting/SurfaceMountingManager;->a(Lcom/facebook/react/fabric/mounting/SurfaceMountingManager;)V

    return-void

    :pswitch_c
    iget-object v0, p0, LeA1;->b:Ljava/lang/Object;

    check-cast v0, Li12;

    invoke-virtual {v0}, Li12;->c()V

    return-void

    :pswitch_d
    iget-object v0, p0, LeA1;->b:Ljava/lang/Object;

    check-cast v0, LYY1;

    invoke-virtual {v0}, LYY1;->B()V

    return-void

    :pswitch_e
    iget-object v0, p0, LeA1;->b:Ljava/lang/Object;

    check-cast v0, LjY1;

    iget-object v1, v0, LjY1;->h:Landroid/view/Surface;

    if-eqz v1, :cond_15

    iget-object v2, v0, LjY1;->a:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v2}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_c
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_15

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LiY1;

    invoke-interface {v3, v1}, LiY1;->onVideoSurfaceDestroyed(Landroid/view/Surface;)V

    goto :goto_c

    :cond_15
    iget-object v2, v0, LjY1;->g:Landroid/graphics/SurfaceTexture;

    if-eqz v2, :cond_16

    invoke-virtual {v2}, Landroid/graphics/SurfaceTexture;->release()V

    :cond_16
    if-eqz v1, :cond_17

    invoke-virtual {v1}, Landroid/view/Surface;->release()V

    :cond_17
    iput-object v5, v0, LjY1;->g:Landroid/graphics/SurfaceTexture;

    iput-object v5, v0, LjY1;->h:Landroid/view/Surface;

    return-void

    :pswitch_f
    iget-object v0, p0, LeA1;->b:Ljava/lang/Object;

    check-cast v0, Lcom/app/gamebooster/SoftrouterService;

    iget-object v1, v0, Lcom/app/gamebooster/SoftrouterService;->f:Llq2;

    iget-object v1, v1, Llq2;->a:Lg02;

    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v1, v5, v2}, Lg02;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    iget-object v0, v0, Lcom/app/gamebooster/SoftrouterService;->d:LNq2;

    if-eqz v0, :cond_18

    sget-object v1, Lqq2;->a:Lqq2;

    invoke-virtual {v0, v1}, LNq2;->g(Lxq2;)V

    return-void

    :cond_18
    const-string v0, "sessionManager"

    invoke-static {v0}, Lbz0;->d0(Ljava/lang/String;)V

    throw v5

    :pswitch_10
    iget-object v0, p0, LeA1;->b:Ljava/lang/Object;

    check-cast v0, LSp;

    iput-boolean v4, v0, LSp;->c:Z

    iget-object v2, v0, LSp;->e:Ljava/lang/Object;

    check-cast v2, Lcom/google/android/material/sidesheet/SideSheetBehavior;

    iget-object v3, v2, Lcom/google/android/material/sidesheet/SideSheetBehavior;->i:LDn2;

    if-eqz v3, :cond_19

    invoke-virtual {v3}, LDn2;->g()Z

    move-result v3

    if-eqz v3, :cond_19

    iget v1, v0, LSp;->b:I

    invoke-virtual {v0, v1}, LSp;->a(I)V

    goto :goto_d

    :cond_19
    iget v3, v2, Lcom/google/android/material/sidesheet/SideSheetBehavior;->h:I

    if-ne v3, v1, :cond_1a

    iget v0, v0, LSp;->b:I

    invoke-virtual {v2, v0}, Lcom/google/android/material/sidesheet/SideSheetBehavior;->s(I)V

    :cond_1a
    :goto_d
    return-void

    :pswitch_11
    iget-object v0, p0, LeA1;->b:Ljava/lang/Object;

    check-cast v0, LSM1;

    if-eqz v0, :cond_1b

    invoke-interface {v0}, LSM1;->getScreen()LDM1;

    move-result-object v0

    if-eqz v0, :cond_1b

    invoke-virtual {v0}, Landroid/view/View;->bringToFront()V

    :cond_1b
    return-void

    :pswitch_12
    iget-object v0, p0, LeA1;->b:Ljava/lang/Object;

    check-cast v0, LHM1;

    invoke-virtual {v0}, LHM1;->g()V

    return-void

    :pswitch_13
    iget-object v0, p0, LeA1;->b:Ljava/lang/Object;

    check-cast v0, LiJ1;

    invoke-static {v0}, LiJ1;->a(LiJ1;)V

    return-void

    :pswitch_14
    iget-object v0, p0, LeA1;->b:Ljava/lang/Object;

    check-cast v0, LmI1;

    invoke-virtual {v0}, LmI1;->L0()V

    return-void

    :pswitch_15
    iget-object v0, p0, LeA1;->b:Ljava/lang/Object;

    check-cast v0, LTs;

    invoke-virtual {v0}, LTs;->show()V

    return-void

    :pswitch_16
    iget-object v0, p0, LeA1;->b:Ljava/lang/Object;

    check-cast v0, LWD1;

    monitor-enter v0

    :try_start_1
    iget-boolean v1, v0, LWD1;->e:Z

    if-nez v1, :cond_1c

    invoke-virtual {v0}, LWD1;->a()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_e

    :catchall_1
    move-exception v1

    goto :goto_f

    :cond_1c
    :goto_e
    monitor-exit v0

    return-void

    :goto_f
    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    throw v1

    :pswitch_17
    iget-object v0, p0, LeA1;->b:Ljava/lang/Object;

    check-cast v0, LlC1;

    iget-object v0, v0, LlC1;->c:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/ViewGroup;

    if-eqz v0, :cond_1d

    invoke-virtual {v0}, Landroid/view/ViewGroup;->removeAllViews()V

    const/4 v1, -0x1

    invoke-virtual {v0, v1}, Landroid/view/View;->setId(I)V

    :cond_1d
    return-void

    :pswitch_18
    iget-object v0, p0, LeA1;->b:Ljava/lang/Object;

    check-cast v0, LXA1;

    iput-object v5, v0, LXA1;->s:LeA1;

    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v1

    :goto_10
    if-eqz v1, :cond_1e

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v2

    const-string v4, "com.swmansion.rnscreens.Screen"

    invoke-virtual {v2, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1f

    instance-of v2, v1, Landroid/view/ViewGroup;

    if-eqz v2, :cond_1e

    check-cast v1, Landroid/view/ViewGroup;

    goto :goto_11

    :cond_1e
    move-object v1, v5

    goto :goto_11

    :cond_1f
    invoke-interface {v1}, Landroid/view/ViewParent;->getParent()Landroid/view/ViewParent;

    move-result-object v1

    goto :goto_10

    :goto_11
    if-nez v1, :cond_22

    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v1

    :goto_12
    if-eqz v1, :cond_20

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v2

    const-string v4, "com.facebook.react.ReactRootView"

    invoke-virtual {v2, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_21

    instance-of v2, v1, Landroid/view/ViewGroup;

    if-eqz v2, :cond_20

    check-cast v1, Landroid/view/ViewGroup;

    goto :goto_13

    :cond_20
    move-object v1, v5

    goto :goto_13

    :cond_21
    invoke-interface {v1}, Landroid/view/ViewParent;->getParent()Landroid/view/ViewParent;

    move-result-object v1

    goto :goto_12

    :goto_13
    if-nez v1, :cond_22

    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v1

    instance-of v2, v1, Landroid/view/ViewGroup;

    if-eqz v2, :cond_23

    move-object v5, v1

    check-cast v5, Landroid/view/ViewGroup;

    goto :goto_14

    :cond_22
    move-object v5, v1

    :cond_23
    :goto_14
    iput-object v5, v0, LXA1;->n:Landroid/view/ViewGroup;

    if-eqz v5, :cond_25

    sget-object v1, LkT1;->a:Ljava/util/HashMap;

    invoke-virtual {v1, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    if-nez v2, :cond_24

    new-instance v2, LjT1;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    invoke-virtual {v1, v5, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_24
    check-cast v2, LjT1;

    iget v1, v2, LjT1;->d:I

    add-int/2addr v1, v3

    iput v1, v2, LjT1;->d:I

    :cond_25
    invoke-virtual {v0}, LXA1;->f()V

    return-void

    :pswitch_19
    iget-object v0, p0, LeA1;->b:Ljava/lang/Object;

    check-cast v0, LEA1;

    invoke-static {v0}, LEA1;->a(LEA1;)V

    return-void

    :pswitch_1a
    iget-object v0, p0, LeA1;->b:Ljava/lang/Object;

    check-cast v0, LmA1;

    iget-object v0, v0, LmA1;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LnA1;

    if-eqz v0, :cond_26

    iget-object v0, v0, LnA1;->i:LBS;

    invoke-interface {v0}, LBS;->u()V

    :cond_26
    return-void

    :pswitch_1b
    iget-object v0, p0, LeA1;->b:Ljava/lang/Object;

    check-cast v0, LnA1;

    iget-object v1, v0, LnA1;->c:Lgz2;

    if-eqz v1, :cond_27

    invoke-virtual {v0, v1}, LnA1;->l(Lgz2;)V

    iput-object v5, v0, LnA1;->c:Lgz2;

    :cond_27
    return-void

    :pswitch_1c
    iget-object v0, p0, LeA1;->b:Ljava/lang/Object;

    check-cast v0, Lcom/facebook/react/runtime/ReactInstance;

    sget-object v1, Lcom/facebook/react/runtime/ReactInstance;->h:LgA1;

    const-string v1, "initializeEagerTurboModules"

    invoke-static {v1}, Lth0;->h(Ljava/lang/String;)V

    iget-object v0, v0, Lcom/facebook/react/runtime/ReactInstance;->b:Lcom/facebook/react/internal/turbomodule/core/TurboModuleManager;

    invoke-virtual {v0}, Lcom/facebook/react/internal/turbomodule/core/TurboModuleManager;->getEagerInitModuleNames()Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_15
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_28

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-virtual {v0, v2}, Lcom/facebook/react/internal/turbomodule/core/TurboModuleManager;->getModule(Ljava/lang/String;)Lcom/facebook/react/bridge/NativeModule;

    goto :goto_15

    :cond_28
    invoke-static {}, Landroid/os/Trace;->endSection()V

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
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
