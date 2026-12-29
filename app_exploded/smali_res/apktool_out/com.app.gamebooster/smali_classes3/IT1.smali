.class public final LIT1;
.super LQp;
.source "SourceFile"


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    iput p2, p0, LIT1;->a:I

    iput-object p1, p0, LIT1;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private final c(Landroid/view/View;F)V
    .locals 0

    return-void
.end method

.method private final d(Landroid/view/View;F)V
    .locals 0

    return-void
.end method


# virtual methods
.method public final a(Landroid/view/View;F)V
    .locals 3

    iget p1, p0, LIT1;->a:I

    packed-switch p1, :pswitch_data_0

    iget-object p1, p0, LIT1;->b:Ljava/lang/Object;

    check-cast p1, LNM1;

    const/4 v0, 0x0

    invoke-static {p2, v0}, Ljava/lang/Math;->max(FF)F

    move-result p2

    iput p2, p1, LNM1;->d:F

    iget-boolean p2, p1, LNM1;->c:Z

    if-nez p2, :cond_0

    iget p2, p1, LNM1;->b:I

    invoke-static {p1}, LNM1;->i(LNM1;)I

    move-result v0

    iget v1, p1, LNM1;->d:F

    invoke-static {p1, v1}, LNM1;->k(LNM1;F)I

    move-result v1

    iget v2, p1, LNM1;->e:I

    invoke-virtual {p1, p2, v0, v1, v2}, LNM1;->l(IIII)V

    :cond_0
    :pswitch_0
    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public final b(ILandroid/view/View;)V
    .locals 12

    iget v0, p0, LIT1;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object p2, p0, LIT1;->b:Ljava/lang/Object;

    check-cast p2, LNM1;

    const/4 v0, 0x6

    const/4 v1, 0x4

    const/4 v2, 0x3

    if-eq p1, v2, :cond_0

    if-eq p1, v1, :cond_0

    const/4 v3, 0x5

    if-eq p1, v3, :cond_0

    if-eq p1, v0, :cond_0

    goto :goto_0

    :cond_0
    if-eq p1, v2, :cond_1

    if-eq p1, v1, :cond_1

    if-eq p1, v0, :cond_1

    goto :goto_0

    :cond_1
    iget v0, p2, LNM1;->b:I

    invoke-static {p2}, LNM1;->i(LNM1;)I

    move-result v1

    invoke-virtual {p2, p1}, LNM1;->o(I)I

    move-result p1

    iget v2, p2, LNM1;->e:I

    invoke-virtual {p2, v0, v1, p1, v2}, LNM1;->l(IIII)V

    :goto_0
    return-void

    :pswitch_0
    iget-object p2, p0, LIT1;->b:Ljava/lang/Object;

    check-cast p2, LKT1;

    iget-object v0, p2, LKT1;->a:LDM1;

    const/4 v1, 0x6

    const/4 v2, 0x4

    const/4 v3, 0x0

    const/4 v4, 0x5

    const/4 v5, 0x1

    const/4 v6, 0x3

    if-eq p1, v6, :cond_2

    if-eq p1, v2, :cond_2

    if-eq p1, v4, :cond_2

    if-eq p1, v1, :cond_2

    move v7, v3

    goto :goto_1

    :cond_2
    move v7, v5

    :goto_1
    if-eqz v7, :cond_d

    invoke-virtual {v0}, LDM1;->getSheetDetents()LMT1;

    move-result-object v8

    iget-object v8, v8, LMT1;->a:Ljava/util/List;

    invoke-interface {v8}, Ljava/util/List;->size()I

    move-result v8

    const-string v9, " for detentCount "

    const-string v10, "[RNScreens] Invalid state "

    if-eq v8, v5, :cond_8

    const/4 v11, 0x2

    if-eq v8, v11, :cond_5

    if-ne v8, v6, :cond_4

    if-eq p1, v6, :cond_c

    if-eq p1, v2, :cond_b

    if-eq p1, v4, :cond_9

    if-ne p1, v1, :cond_3

    goto :goto_2

    :cond_3
    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-static {p1, v10, v8, v9}, LGD0;->f(ILjava/lang/String;ILjava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2

    :cond_4
    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-static {p1, v10, v8, v9}, LGD0;->f(ILjava/lang/String;ILjava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2

    :cond_5
    if-eq p1, v6, :cond_7

    if-eq p1, v2, :cond_b

    if-ne p1, v4, :cond_6

    goto :goto_3

    :cond_6
    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-static {p1, v10, v8, v9}, LGD0;->f(ILjava/lang/String;ILjava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2

    :cond_7
    :goto_2
    move v11, v5

    goto :goto_4

    :cond_8
    if-eq p1, v6, :cond_b

    if-ne p1, v4, :cond_a

    :cond_9
    :goto_3
    const/4 v11, -0x1

    goto :goto_4

    :cond_a
    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-static {p1, v10, v8, v9}, LGD0;->f(ILjava/lang/String;ILjava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2

    :cond_b
    move v11, v3

    :cond_c
    :goto_4
    iput v11, p2, LKT1;->g:I

    :cond_d
    iget p2, p2, LKT1;->g:I

    iget-object v1, v0, LDM1;->e:LS92;

    invoke-static {v1}, LLV1;->E(Landroid/content/Context;)I

    move-result v1

    invoke-virtual {v0}, LDM1;->getReactEventDispatcher()Lcom/facebook/react/uimanager/events/EventDispatcher;

    move-result-object v2

    if-eqz v2, :cond_e

    new-instance v6, LLT1;

    invoke-virtual {v0}, Landroid/view/View;->getId()I

    move-result v8

    invoke-direct {v6, v1, v8, p2, v7}, LLT1;-><init>(IIIZ)V

    invoke-interface {v2, v6}, Lcom/facebook/react/uimanager/events/EventDispatcher;->g(Ld20;)V

    :cond_e
    if-eqz v7, :cond_f

    invoke-virtual {v0}, LDM1;->e()V

    :cond_f
    iget-object p2, v0, LDM1;->h:LHM1;

    if-nez p2, :cond_10

    move v1, v5

    goto :goto_5

    :cond_10
    instance-of v1, p2, LWM1;

    :goto_5
    if-eqz v1, :cond_14

    check-cast p2, LWM1;

    if-eqz p2, :cond_11

    invoke-virtual {p2}, LWM1;->l()V

    :cond_11
    if-ne p1, v4, :cond_12

    move v3, v5

    :cond_12
    if-eqz v3, :cond_13

    invoke-virtual {v0}, LDM1;->getFragment()Landroidx/fragment/app/o;

    move-result-object p1

    const-string p2, "null cannot be cast to non-null type com.swmansion.rnscreens.ScreenStackFragment"

    invoke-static {p1, p2}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, LaN1;

    invoke-virtual {p1}, LaN1;->p()V

    :cond_13
    return-void

    :cond_14
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "[RNScreens] Expected native stack screen."

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :pswitch_1
    const/4 v0, 0x4

    if-ne p1, v0, :cond_15

    invoke-virtual {p2}, Landroid/view/View;->getRootWindowInsets()Landroid/view/WindowInsets;

    move-result-object p1

    const/4 v0, 0x0

    invoke-static {v0, p1}, LQt2;->g(Landroid/view/View;Landroid/view/WindowInsets;)LQt2;

    move-result-object p1

    const/16 v0, 0x8

    iget-object p1, p1, LQt2;->a:LMt2;

    invoke-virtual {p1, v0}, LMt2;->q(I)Z

    move-result p1

    if-eqz p1, :cond_15

    invoke-virtual {p2}, Landroid/view/View;->requestFocus()Z

    iget-object p1, p0, LIT1;->b:Ljava/lang/Object;

    check-cast p1, LKT1;

    invoke-virtual {p1}, LKT1;->c()Landroid/view/inputmethod/InputMethodManager;

    move-result-object p1

    if-eqz p1, :cond_15

    invoke-virtual {p2}, Landroid/view/View;->getWindowToken()Landroid/os/IBinder;

    move-result-object p2

    const/4 v0, 0x0

    invoke-virtual {p1, p2, v0}, Landroid/view/inputmethod/InputMethodManager;->hideSoftInputFromWindow(Landroid/os/IBinder;I)Z

    :cond_15
    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
