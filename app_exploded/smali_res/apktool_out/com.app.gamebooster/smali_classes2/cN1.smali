.class public final LcN1;
.super Lw50;
.source "SourceFile"

# interfaces
.implements LuB1;


# static fields
.field public static final synthetic C:I


# instance fields
.field public A:Z

.field public final B:LfN1;

.field public final f:LTT;

.field public final g:Ljava/util/ArrayList;

.field public final h:LTI;

.field public i:Z

.field public j:Z

.field public k:Ljava/lang/String;

.field public l:I

.field public m:Ljava/lang/String;

.field public n:Ljava/lang/String;

.field public o:F

.field public p:I

.field public q:Ljava/lang/Integer;

.field public r:Z

.field public s:Z

.field public t:Z

.field public u:Z

.field public v:I

.field public w:Z

.field public final x:I

.field public final y:I

.field public final z:Lpv;


# direct methods
.method public constructor <init>(LS92;)V
    .locals 4

    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, LTT;

    const/4 v1, 0x2

    invoke-direct {v0, v1}, LTT;-><init>(I)V

    invoke-direct {p0, p1}, Landroid/view/ViewGroup;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, LcN1;->f:LTT;

    new-instance v0, Ljava/util/ArrayList;

    const/4 v1, 0x3

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    iput-object v0, p0, LcN1;->g:Ljava/util/ArrayList;

    new-instance v0, Lpv;

    const/16 v1, 0x12

    invoke-direct {v0, p0, v1}, Lpv;-><init>(Ljava/lang/Object;I)V

    iput-object v0, p0, LcN1;->z:Lpv;

    new-instance v0, LfN1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, LcN1;->B:LfN1;

    const/16 v0, 0x8

    invoke-virtual {p0, v0}, Landroid/view/View;->setVisibility(I)V

    new-instance v0, LTI;

    invoke-direct {v0, p1, p0}, LTI;-><init>(Landroid/content/Context;LcN1;)V

    iput-object v0, p0, LcN1;->h:LTI;

    invoke-virtual {v0}, Landroidx/appcompat/widget/Toolbar;->getContentInsetStart()I

    move-result v1

    iput v1, p0, LcN1;->x:I

    invoke-virtual {v0}, Landroidx/appcompat/widget/Toolbar;->getContentInsetStartWithNavigation()I

    move-result v1

    iput v1, p0, LcN1;->y:I

    new-instance v1, Landroid/util/TypedValue;

    invoke-direct {v1}, Landroid/util/TypedValue;-><init>()V

    invoke-virtual {p1}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object p1

    const v2, 0x1010433

    const/4 v3, 0x1

    invoke-virtual {p1, v2, v1, v3}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    move-result p1

    if-eqz p1, :cond_0

    iget p1, v1, Landroid/util/TypedValue;->data:I

    invoke-virtual {v0, p1}, Landroid/view/View;->setBackgroundColor(I)V

    :cond_0
    const/4 p1, 0x0

    invoke-virtual {v0, p1}, Landroid/view/ViewGroup;->setClipChildren(Z)V

    return-void
.end method

.method public static a(LcN1;)V
    .locals 2

    invoke-virtual {p0}, LcN1;->getScreenFragment()LaN1;

    move-result-object v0

    if-eqz v0, :cond_3

    invoke-direct {p0}, LcN1;->getScreenStack()LWM1;

    move-result-object p0

    if-eqz p0, :cond_1

    invoke-virtual {p0}, LWM1;->getRootScreen()LDM1;

    move-result-object p0

    invoke-virtual {v0}, LRM1;->getScreen()LDM1;

    move-result-object v1

    invoke-static {p0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_1

    invoke-virtual {v0}, Landroidx/fragment/app/o;->getParentFragment()Landroidx/fragment/app/o;

    move-result-object p0

    instance-of v0, p0, LaN1;

    if-eqz v0, :cond_3

    check-cast p0, LaN1;

    invoke-virtual {p0}, LRM1;->getScreen()LDM1;

    move-result-object v0

    invoke-virtual {v0}, LDM1;->getNativeBackButtonDismissalEnabled()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, LaN1;->o()V

    return-void

    :cond_0
    invoke-virtual {p0}, LRM1;->h()V

    return-void

    :cond_1
    invoke-virtual {v0}, LRM1;->getScreen()LDM1;

    move-result-object p0

    invoke-virtual {p0}, LDM1;->getNativeBackButtonDismissalEnabled()Z

    move-result p0

    if-eqz p0, :cond_2

    invoke-virtual {v0}, LaN1;->o()V

    return-void

    :cond_2
    invoke-virtual {v0}, LRM1;->h()V

    :cond_3
    return-void
.end method

.method private final getScreen()LDM1;
    .locals 2

    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    instance-of v1, v0, LDM1;

    if-eqz v1, :cond_0

    check-cast v0, LDM1;

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method private final getScreenStack()LWM1;
    .locals 3

    invoke-direct {p0}, LcN1;->getScreen()LDM1;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, LDM1;->getContainer()LHM1;

    move-result-object v0

    goto :goto_0

    :cond_0
    move-object v0, v1

    :goto_0
    instance-of v2, v0, LWM1;

    if-eqz v2, :cond_1

    check-cast v0, LWM1;

    return-object v0

    :cond_1
    return-object v1
.end method


# virtual methods
.method public final b()V
    .locals 1

    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-boolean v0, p0, LcN1;->t:Z

    if-nez v0, :cond_0

    invoke-direct {p0}, LcN1;->getScreen()LDM1;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-boolean v0, v0, LDM1;->q:Z

    if-nez v0, :cond_0

    invoke-virtual {p0}, LcN1;->d()V

    :cond_0
    return-void
.end method

.method public final c(LTI;Z)V
    .locals 6

    if-nez p2, :cond_0

    goto/16 :goto_2

    :cond_0
    invoke-virtual {p1}, Landroidx/appcompat/widget/Toolbar;->getNavigationIcon()Landroid/graphics/drawable/Drawable;

    move-result-object p2

    if-eqz p2, :cond_1

    invoke-virtual {p1}, Landroidx/appcompat/widget/Toolbar;->getCurrentContentInsetStart()I

    move-result p2

    invoke-virtual {p1}, Landroid/view/View;->getPaddingStart()I

    move-result v0

    add-int/2addr v0, p2

    goto :goto_0

    :cond_1
    invoke-virtual {p1}, Landroidx/appcompat/widget/Toolbar;->getCurrentContentInsetStart()I

    move-result p2

    invoke-virtual {p1}, Landroid/view/View;->getPaddingStart()I

    move-result v0

    invoke-static {p2, v0}, Ljava/lang/Math;->max(II)I

    move-result v0

    :goto_0
    iget-object p2, p0, LcN1;->g:Ljava/util/ArrayList;

    invoke-virtual {p2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :cond_2
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    move-object v2, v1

    check-cast v2, LhN1;

    invoke-virtual {v2}, LhN1;->getType()LgN1;

    move-result-object v2

    sget-object v3, LgN1;->a:LgN1;

    if-ne v2, v3, :cond_2

    goto :goto_1

    :cond_3
    const/4 v1, 0x0

    :goto_1
    check-cast v1, LhN1;

    if-eqz v1, :cond_4

    invoke-virtual {v1}, Landroid/view/View;->getLeft()I

    move-result v0

    :cond_4
    invoke-virtual {p1}, Landroidx/appcompat/widget/Toolbar;->getCurrentContentInsetEnd()I

    move-result p2

    invoke-virtual {p1}, Landroid/view/View;->getPaddingEnd()I

    move-result v1

    add-int/2addr v1, p2

    iget-object p2, p0, LcN1;->B:LfN1;

    invoke-direct {p0}, LcN1;->getScreen()LDM1;

    move-result-object v2

    invoke-virtual {p2, p0, v2}, LfN1;->a(LcN1;LDM1;)V

    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    move-result p2

    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    move-result p1

    int-to-float p2, p2

    invoke-static {p2}, Lth0;->W(F)F

    move-result p2

    int-to-float p1, p1

    invoke-static {p1}, Lth0;->W(F)F

    move-result p1

    int-to-float v0, v0

    invoke-static {v0}, Lth0;->W(F)F

    move-result v0

    int-to-float v1, v1

    invoke-static {v1}, Lth0;->W(F)F

    move-result v1

    iget v2, p0, Lw50;->b:F

    sub-float/2addr v2, p2

    invoke-static {v2}, Ljava/lang/Math;->abs(F)F

    move-result v2

    const v3, 0x3f666666    # 0.9f

    cmpg-float v2, v2, v3

    if-gez v2, :cond_5

    iget v2, p0, Lw50;->c:F

    sub-float/2addr v2, p1

    invoke-static {v2}, Ljava/lang/Math;->abs(F)F

    move-result v2

    cmpg-float v2, v2, v3

    if-gez v2, :cond_5

    iget v2, p0, Lw50;->d:F

    sub-float/2addr v2, v0

    invoke-static {v2}, Ljava/lang/Math;->abs(F)F

    move-result v2

    cmpg-float v2, v2, v3

    if-gez v2, :cond_5

    iget v2, p0, Lw50;->e:F

    sub-float/2addr v2, v1

    invoke-static {v2}, Ljava/lang/Math;->abs(F)F

    move-result v2

    cmpg-float v2, v2, v3

    if-gez v2, :cond_5

    goto :goto_2

    :cond_5
    iput p2, p0, Lw50;->b:F

    iput p1, p0, Lw50;->c:F

    iput v0, p0, Lw50;->d:F

    iput v1, p0, Lw50;->e:F

    new-instance v2, Lcom/facebook/react/bridge/WritableNativeMap;

    invoke-direct {v2}, Lcom/facebook/react/bridge/WritableNativeMap;-><init>()V

    const-string v3, "frameWidth"

    float-to-double v4, p2

    invoke-virtual {v2, v3, v4, v5}, Lcom/facebook/react/bridge/WritableNativeMap;->putDouble(Ljava/lang/String;D)V

    const-string p2, "frameHeight"

    float-to-double v3, p1

    invoke-virtual {v2, p2, v3, v4}, Lcom/facebook/react/bridge/WritableNativeMap;->putDouble(Ljava/lang/String;D)V

    const-string p1, "paddingStart"

    float-to-double v3, v0

    invoke-virtual {v2, p1, v3, v4}, Lcom/facebook/react/bridge/WritableNativeMap;->putDouble(Ljava/lang/String;D)V

    const-string p1, "paddingEnd"

    float-to-double v0, v1

    invoke-virtual {v2, p1, v0, v1}, Lcom/facebook/react/bridge/WritableNativeMap;->putDouble(Ljava/lang/String;D)V

    iget-object p1, p0, Lw50;->a:Lt02;

    if-eqz p1, :cond_6

    invoke-interface {p1, v2}, Lt02;->updateState(Lcom/facebook/react/bridge/WritableMap;)V

    :cond_6
    :goto_2
    return-void
.end method

.method public final d()V
    .locals 14

    invoke-direct {p0}, LcN1;->getScreenStack()LWM1;

    move-result-object v0

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-eqz v0, :cond_1

    invoke-virtual {v0}, LWM1;->getTopScreen()LDM1;

    move-result-object v0

    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v3

    invoke-static {v0, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    move v0, v1

    goto :goto_1

    :cond_1
    :goto_0
    move v0, v2

    :goto_1
    iget-boolean v3, p0, LcN1;->w:Z

    if-eqz v3, :cond_2c

    if-eqz v0, :cond_2c

    iget-boolean v0, p0, LcN1;->t:Z

    if-eqz v0, :cond_2

    goto/16 :goto_f

    :cond_2
    invoke-virtual {p0}, LcN1;->getScreenFragment()LaN1;

    move-result-object v0

    const/4 v3, 0x0

    if-eqz v0, :cond_3

    invoke-virtual {v0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object v0

    goto :goto_2

    :cond_3
    move-object v0, v3

    :goto_2
    check-cast v0, Landroidx/appcompat/app/AppCompatActivity;

    if-nez v0, :cond_4

    goto/16 :goto_f

    :cond_4
    iget-object v4, p0, LcN1;->n:Ljava/lang/String;

    iget-object v5, p0, LcN1;->h:LTI;

    if-eqz v4, :cond_6

    const-string v6, "rtl"

    invoke-virtual {v4, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_5

    invoke-virtual {v5, v2}, Landroid/view/View;->setLayoutDirection(I)V

    goto :goto_3

    :cond_5
    iget-object v4, p0, LcN1;->n:Ljava/lang/String;

    const-string v6, "ltr"

    invoke-static {v4, v6}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_6

    invoke-virtual {v5, v1}, Landroid/view/View;->setLayoutDirection(I)V

    :cond_6
    :goto_3
    invoke-direct {p0}, LcN1;->getScreen()LDM1;

    move-result-object v4

    if-eqz v4, :cond_9

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v6

    instance-of v6, v6, Lcom/facebook/react/bridge/ReactContext;

    if-eqz v6, :cond_7

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v6

    const-string v7, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext"

    invoke-static {v6, v7}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v6, Lcom/facebook/react/bridge/ReactContext;

    goto :goto_4

    :cond_7
    invoke-virtual {v4}, LDM1;->getFragmentWrapper()LSM1;

    move-result-object v6

    if-eqz v6, :cond_8

    check-cast v6, LRM1;

    invoke-virtual {v6}, LRM1;->m()Lcom/facebook/react/bridge/ReactContext;

    move-result-object v6

    goto :goto_4

    :cond_8
    move-object v6, v3

    :goto_4
    invoke-static {v4, v0, v6}, LK8;->z0(LDM1;Landroid/app/Activity;Lcom/facebook/react/bridge/ReactContext;)V

    :cond_9
    iget-boolean v4, p0, LcN1;->i:Z

    iget-object v6, p0, LcN1;->B:LfN1;

    if-eqz v4, :cond_c

    invoke-virtual {v5}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    if-eqz v0, :cond_b

    invoke-virtual {p0}, LcN1;->getScreenFragment()LaN1;

    move-result-object v0

    if-eqz v0, :cond_b

    iget-object v1, v0, LaN1;->h:LhI;

    if-eqz v1, :cond_a

    iget-object v2, v0, LaN1;->i:Landroidx/appcompat/widget/Toolbar;

    if-eqz v2, :cond_a

    invoke-virtual {v2}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v4

    if-ne v4, v1, :cond_a

    invoke-virtual {v1, v2}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    :cond_a
    iput-object v3, v0, LaN1;->i:Landroidx/appcompat/widget/Toolbar;

    :cond_b
    invoke-direct {p0}, LcN1;->getScreen()LDM1;

    move-result-object v0

    invoke-virtual {v6, p0, v0}, LfN1;->a(LcN1;LDM1;)V

    return-void

    :cond_c
    invoke-virtual {v5}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v4

    if-nez v4, :cond_e

    invoke-virtual {p0}, LcN1;->getScreenFragment()LaN1;

    move-result-object v4

    if-eqz v4, :cond_e

    iget-object v7, v4, LaN1;->h:LhI;

    if-eqz v7, :cond_d

    invoke-virtual {v7, v5}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    :cond_d
    new-instance v7, LNe;

    invoke-direct {v7}, LNe;-><init>()V

    iput v1, v7, LNe;->a:I

    invoke-virtual {v5, v7}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    iput-object v5, v4, LaN1;->i:Landroidx/appcompat/widget/Toolbar;

    :cond_e
    invoke-virtual {v0}, Landroidx/appcompat/app/AppCompatActivity;->g()Lbf;

    move-result-object v4

    check-cast v4, Lof;

    iget-object v7, v4, Lof;->j:Ljava/lang/Object;

    instance-of v7, v7, Landroid/app/Activity;

    if-nez v7, :cond_f

    goto :goto_6

    :cond_f
    invoke-virtual {v4}, Lof;->B()V

    iget-object v7, v4, Lof;->o:LK8;

    instance-of v8, v7, Lht2;

    if-nez v8, :cond_2b

    iput-object v3, v4, Lof;->p:Lt32;

    if-eqz v7, :cond_10

    invoke-virtual {v7}, LK8;->Z()V

    :cond_10
    iput-object v3, v4, Lof;->o:LK8;

    new-instance v7, Lsc2;

    iget-object v8, v4, Lof;->j:Ljava/lang/Object;

    instance-of v9, v8, Landroid/app/Activity;

    if-eqz v9, :cond_11

    check-cast v8, Landroid/app/Activity;

    invoke-virtual {v8}, Landroid/app/Activity;->getTitle()Ljava/lang/CharSequence;

    move-result-object v8

    goto :goto_5

    :cond_11
    iget-object v8, v4, Lof;->q:Ljava/lang/CharSequence;

    :goto_5
    iget-object v9, v4, Lof;->m:Ljf;

    invoke-direct {v7, v5, v8, v9}, Lsc2;-><init>(Landroidx/appcompat/widget/Toolbar;Ljava/lang/CharSequence;Ljf;)V

    iput-object v7, v4, Lof;->o:LK8;

    iget-object v8, v4, Lof;->m:Ljf;

    iget-object v7, v7, Lsc2;->y:Lu62;

    iput-object v7, v8, Ljf;->b:Lu62;

    invoke-virtual {v5, v2}, Landroidx/appcompat/widget/Toolbar;->setBackInvokedCallbackEnabled(Z)V

    invoke-virtual {v4}, Lof;->b()V

    :goto_6
    invoke-virtual {v0}, Landroidx/appcompat/app/AppCompatActivity;->h()LK8;

    move-result-object v0

    if-eqz v0, :cond_2a

    invoke-virtual {p0}, LcN1;->getScreenFragment()LaN1;

    move-result-object v4

    if-eqz v4, :cond_12

    invoke-virtual {v4}, LaN1;->n()Z

    move-result v4

    if-ne v4, v2, :cond_12

    iget-boolean v4, p0, LcN1;->r:Z

    if-nez v4, :cond_12

    move v4, v2

    goto :goto_7

    :cond_12
    move v4, v1

    :goto_7
    invoke-virtual {v0, v4}, LK8;->m0(Z)V

    iget-object v4, p0, LcN1;->k:Ljava/lang/String;

    invoke-virtual {v0, v4}, LK8;->t0(Ljava/lang/CharSequence;)V

    iget-object v4, p0, LcN1;->k:Ljava/lang/String;

    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v4

    if-eqz v4, :cond_13

    iput-boolean v2, p0, LcN1;->A:Z

    :cond_13
    iget-object v4, v5, LTI;->U:LcN1;

    invoke-virtual {v4}, LcN1;->getPreferredContentInsetStartWithNavigation()I

    move-result v7

    invoke-virtual {v5, v7}, Landroidx/appcompat/widget/Toolbar;->setContentInsetStartWithNavigation(I)V

    invoke-virtual {v4}, LcN1;->getPreferredContentInsetStart()I

    move-result v7

    invoke-virtual {v4}, LcN1;->getPreferredContentInsetEnd()I

    move-result v4

    invoke-virtual {v5}, Landroidx/appcompat/widget/Toolbar;->d()V

    iget-object v8, v5, Landroidx/appcompat/widget/Toolbar;->t:LnK1;

    invoke-virtual {v8, v7, v4}, LnK1;->a(II)V

    iget-object v4, p0, LcN1;->z:Lpv;

    invoke-virtual {v5, v4}, Landroidx/appcompat/widget/Toolbar;->setNavigationOnClickListener(Landroid/view/View$OnClickListener;)V

    invoke-virtual {p0}, LcN1;->getScreenFragment()LaN1;

    move-result-object v4

    const/4 v7, 0x0

    if-eqz v4, :cond_17

    iget-boolean v8, p0, LcN1;->s:Z

    iget-boolean v9, v4, LaN1;->j:Z

    if-eq v9, v8, :cond_17

    iget-object v9, v4, LaN1;->h:LhI;

    if-eqz v9, :cond_15

    if-eqz v8, :cond_14

    move v10, v7

    goto :goto_8

    :cond_14
    const/high16 v10, 0x40800000    # 4.0f

    invoke-static {v10}, Lth0;->X(F)F

    move-result v10

    :goto_8
    invoke-virtual {v9, v10}, LOe;->setElevation(F)V

    :cond_15
    iget-object v9, v4, LaN1;->h:LhI;

    if-eqz v9, :cond_16

    invoke-virtual {v9, v3}, Landroid/view/View;->setStateListAnimator(Landroid/animation/StateListAnimator;)V

    :cond_16
    iput-boolean v8, v4, LaN1;->j:Z

    :cond_17
    invoke-virtual {p0}, LcN1;->getScreenFragment()LaN1;

    move-result-object v4

    if-eqz v4, :cond_19

    iget-boolean v8, p0, LcN1;->j:Z

    iget-boolean v9, v4, LaN1;->k:Z

    if-eq v9, v8, :cond_19

    invoke-virtual {v4}, LRM1;->getScreen()LDM1;

    move-result-object v9

    invoke-virtual {v9}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v9

    const-string v10, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams"

    invoke-static {v9, v10}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v9, LPF;

    if-eqz v8, :cond_18

    move-object v10, v3

    goto :goto_9

    :cond_18
    new-instance v10, Lcom/google/android/material/appbar/AppBarLayout$ScrollingViewBehavior;

    invoke-direct {v10}, Lcom/google/android/material/appbar/AppBarLayout$ScrollingViewBehavior;-><init>()V

    :goto_9
    invoke-virtual {v9, v10}, LPF;->b(LMF;)V

    iput-boolean v8, v4, LaN1;->k:Z

    :cond_19
    invoke-static {v5}, LsC2;->x(Landroidx/appcompat/widget/Toolbar;)Landroid/widget/TextView;

    move-result-object v4

    iget v8, p0, LcN1;->l:I

    if-eqz v8, :cond_1a

    invoke-virtual {v5, v8}, Landroidx/appcompat/widget/Toolbar;->setTitleTextColor(I)V

    :cond_1a
    if-eqz v4, :cond_1d

    iget-object v8, p0, LcN1;->m:Ljava/lang/String;

    if-nez v8, :cond_1b

    iget v9, p0, LcN1;->p:I

    if-lez v9, :cond_1c

    :cond_1b
    iget v9, p0, LcN1;->p:I

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v10

    invoke-virtual {v10}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    move-result-object v10

    const-string v11, "getAssets(...)"

    invoke-static {v10, v11}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v3, v1, v9, v8, v10}, LFB1;->M(Landroid/graphics/Typeface;IILjava/lang/String;Landroid/content/res/AssetManager;)Landroid/graphics/Typeface;

    move-result-object v8

    invoke-virtual {v4, v8}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    :cond_1c
    iget v8, p0, LcN1;->o:F

    cmpl-float v7, v8, v7

    if-lez v7, :cond_1d

    invoke-virtual {v4, v8}, Landroid/widget/TextView;->setTextSize(F)V

    :cond_1d
    iget-object v4, p0, LcN1;->q:Ljava/lang/Integer;

    if-eqz v4, :cond_1e

    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    move-result v4

    invoke-virtual {v5, v4}, Landroid/view/View;->setBackgroundColor(I)V

    :cond_1e
    iget v4, p0, LcN1;->v:I

    if-eqz v4, :cond_1f

    invoke-virtual {v5}, Landroidx/appcompat/widget/Toolbar;->getNavigationIcon()Landroid/graphics/drawable/Drawable;

    move-result-object v4

    if-eqz v4, :cond_1f

    new-instance v7, Landroid/graphics/PorterDuffColorFilter;

    iget v8, p0, LcN1;->v:I

    sget-object v9, Landroid/graphics/PorterDuff$Mode;->SRC_ATOP:Landroid/graphics/PorterDuff$Mode;

    invoke-direct {v7, v8, v9}, Landroid/graphics/PorterDuffColorFilter;-><init>(ILandroid/graphics/PorterDuff$Mode;)V

    invoke-virtual {v4, v7}, Landroid/graphics/drawable/Drawable;->setColorFilter(Landroid/graphics/ColorFilter;)V

    :cond_1f
    invoke-virtual {v5}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v4

    sub-int/2addr v4, v2

    :goto_a
    const/4 v7, -0x1

    if-ge v7, v4, :cond_21

    invoke-virtual {v5, v4}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v7

    instance-of v7, v7, LhN1;

    if-eqz v7, :cond_20

    invoke-virtual {v5, v4}, Landroid/view/ViewGroup;->removeViewAt(I)V

    :cond_20
    add-int/lit8 v4, v4, -0x1

    goto :goto_a

    :cond_21
    iget-object v4, p0, LcN1;->g:Ljava/util/ArrayList;

    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    move-result v8

    move v9, v1

    :goto_b
    if-ge v9, v8, :cond_29

    invoke-virtual {v4, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v10

    const-string v11, "get(...)"

    invoke-static {v10, v11}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v10, LhN1;

    invoke-virtual {v10}, LhN1;->getType()LgN1;

    move-result-object v11

    sget-object v12, LgN1;->d:LgN1;

    if-ne v11, v12, :cond_24

    invoke-virtual {v10, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v10

    instance-of v11, v10, Landroid/widget/ImageView;

    if-eqz v11, :cond_22

    check-cast v10, Landroid/widget/ImageView;

    goto :goto_c

    :cond_22
    move-object v10, v3

    :goto_c
    if-eqz v10, :cond_23

    invoke-virtual {v10}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object v10

    invoke-virtual {v0, v10}, LK8;->o0(Landroid/graphics/drawable/Drawable;)V

    :goto_d
    add-int/lit8 v9, v9, 0x1

    goto :goto_b

    :cond_23
    new-instance v0, Lcom/facebook/react/bridge/JSApplicationIllegalArgumentException;

    const-string v1, "Back button header config view should have Image as first child"

    invoke-direct {v0, v1}, Lcom/facebook/react/bridge/JSApplicationIllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_24
    new-instance v12, Lpc2;

    invoke-direct {v12, v7}, Lpc2;-><init>(I)V

    invoke-virtual {v11}, Ljava/lang/Enum;->ordinal()I

    move-result v11

    if-eqz v11, :cond_27

    if-eq v11, v2, :cond_26

    const/4 v13, 0x2

    if-eq v11, v13, :cond_25

    goto :goto_e

    :cond_25
    const v11, 0x800005

    iput v11, v12, Lpc2;->a:I

    goto :goto_e

    :cond_26
    iput v7, v12, Landroid/view/ViewGroup$MarginLayoutParams;->width:I

    iput v2, v12, Lpc2;->a:I

    invoke-virtual {v5, v3}, Landroidx/appcompat/widget/Toolbar;->setTitle(Ljava/lang/CharSequence;)V

    goto :goto_e

    :cond_27
    iget-boolean v11, p0, LcN1;->u:Z

    if-nez v11, :cond_28

    invoke-virtual {v5, v3}, Landroidx/appcompat/widget/Toolbar;->setNavigationIcon(Landroid/graphics/drawable/Drawable;)V

    :cond_28
    invoke-virtual {v5, v3}, Landroidx/appcompat/widget/Toolbar;->setTitle(Ljava/lang/CharSequence;)V

    const v11, 0x800003

    iput v11, v12, Lpc2;->a:I

    :goto_e
    invoke-virtual {v10, v12}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    invoke-virtual {v5, v10}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    goto :goto_d

    :cond_29
    invoke-direct {p0}, LcN1;->getScreen()LDM1;

    move-result-object v0

    invoke-virtual {v6, p0, v0}, LfN1;->a(LcN1;LDM1;)V

    return-void

    :cond_2a
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Required value was null."

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2b
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead."

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2c
    :goto_f
    return-void
.end method

.method public final getConfigSubviewsCount()I
    .locals 1

    iget-object v0, p0, LcN1;->g:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    return v0
.end method

.method public final getHeaderHeightUpdateProxy()LfN1;
    .locals 1

    iget-object v0, p0, LcN1;->B:LfN1;

    return-object v0
.end method

.method public getPointerEvents()LOp1;
    .locals 1

    iget-object v0, p0, LcN1;->f:LTT;

    iget-object v0, v0, LTT;->b:Ljava/lang/Object;

    check-cast v0, LOp1;

    return-object v0
.end method

.method public final getPreferredContentInsetEnd()I
    .locals 1

    iget v0, p0, LcN1;->x:I

    return v0
.end method

.method public final getPreferredContentInsetStart()I
    .locals 1

    iget v0, p0, LcN1;->x:I

    return v0
.end method

.method public final getPreferredContentInsetStartWithNavigation()I
    .locals 1

    iget-boolean v0, p0, LcN1;->A:Z

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    return v0

    :cond_0
    iget v0, p0, LcN1;->y:I

    return v0
.end method

.method public final getScreenFragment()LaN1;
    .locals 2

    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    instance-of v1, v0, LDM1;

    if-eqz v1, :cond_0

    check-cast v0, LDM1;

    invoke-virtual {v0}, LDM1;->getFragment()Landroidx/fragment/app/o;

    move-result-object v0

    instance-of v1, v0, LaN1;

    if-eqz v1, :cond_0

    check-cast v0, LaN1;

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public final getToolbar()LTI;
    .locals 1

    iget-object v0, p0, LcN1;->h:LTI;

    return-object v0
.end method

.method public final onAttachedToWindow()V
    .locals 5

    invoke-super {p0}, Landroid/view/View;->onAttachedToWindow()V

    const/4 v0, 0x1

    iput-boolean v0, p0, LcN1;->w:Z

    invoke-static {p0}, LLV1;->F(Landroid/view/View;)I

    move-result v0

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    const-string v2, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext"

    invoke-static {v1, v2}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Lcom/facebook/react/bridge/ReactContext;

    invoke-virtual {p0}, Landroid/view/View;->getId()I

    move-result v2

    invoke-static {v1, v2}, LLV1;->z(Lcom/facebook/react/bridge/ReactContext;I)Lcom/facebook/react/uimanager/events/EventDispatcher;

    move-result-object v1

    if-eqz v1, :cond_0

    new-instance v2, Lr52;

    invoke-virtual {p0}, Landroid/view/View;->getId()I

    move-result v3

    const/16 v4, 0x8

    invoke-direct {v2, v0, v3, v4}, Lr52;-><init>(III)V

    invoke-interface {v1, v2}, Lcom/facebook/react/uimanager/events/EventDispatcher;->g(Ld20;)V

    :cond_0
    invoke-virtual {p0}, LcN1;->d()V

    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 5

    invoke-super {p0}, Landroid/view/View;->onDetachedFromWindow()V

    const/4 v0, 0x0

    iput-boolean v0, p0, LcN1;->w:Z

    invoke-static {p0}, LLV1;->F(Landroid/view/View;)I

    move-result v0

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    const-string v2, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext"

    invoke-static {v1, v2}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Lcom/facebook/react/bridge/ReactContext;

    invoke-virtual {p0}, Landroid/view/View;->getId()I

    move-result v2

    invoke-static {v1, v2}, LLV1;->z(Lcom/facebook/react/bridge/ReactContext;I)Lcom/facebook/react/uimanager/events/EventDispatcher;

    move-result-object v1

    if-eqz v1, :cond_0

    new-instance v2, Lr52;

    invoke-virtual {p0}, Landroid/view/View;->getId()I

    move-result v3

    const/16 v4, 0xa

    invoke-direct {v2, v0, v3, v4}, Lr52;-><init>(III)V

    invoke-interface {v1, v2}, Lcom/facebook/react/uimanager/events/EventDispatcher;->g(Ld20;)V

    :cond_0
    return-void
.end method

.method public final onLayout(ZIIII)V
    .locals 0

    return-void
.end method

.method public final setBackButtonInCustomView(Z)V
    .locals 0

    iput-boolean p1, p0, LcN1;->u:Z

    return-void
.end method

.method public final setBackgroundColor(Ljava/lang/Integer;)V
    .locals 0

    iput-object p1, p0, LcN1;->q:Ljava/lang/Integer;

    return-void
.end method

.method public final setDirection(Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, LcN1;->n:Ljava/lang/String;

    return-void
.end method

.method public final setHeaderHidden(Z)V
    .locals 0

    iput-boolean p1, p0, LcN1;->i:Z

    return-void
.end method

.method public final setHeaderTranslucent(Z)V
    .locals 0

    iput-boolean p1, p0, LcN1;->j:Z

    return-void
.end method

.method public final setHidden(Z)V
    .locals 0

    iput-boolean p1, p0, LcN1;->i:Z

    return-void
.end method

.method public final setHideBackButton(Z)V
    .locals 0

    iput-boolean p1, p0, LcN1;->r:Z

    return-void
.end method

.method public final setHideShadow(Z)V
    .locals 0

    iput-boolean p1, p0, LcN1;->s:Z

    return-void
.end method

.method public final setTintColor(I)V
    .locals 0

    iput p1, p0, LcN1;->v:I

    return-void
.end method

.method public final setTitle(Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, LcN1;->k:Ljava/lang/String;

    return-void
.end method

.method public final setTitleColor(I)V
    .locals 0

    iput p1, p0, LcN1;->l:I

    return-void
.end method

.method public final setTitleEmpty(Z)V
    .locals 0

    iput-boolean p1, p0, LcN1;->A:Z

    return-void
.end method

.method public final setTitleFontFamily(Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, LcN1;->m:Ljava/lang/String;

    return-void
.end method

.method public final setTitleFontSize(F)V
    .locals 0

    iput p1, p0, LcN1;->o:F

    return-void
.end method

.method public final setTitleFontWeight(Ljava/lang/String;)V
    .locals 0

    invoke-static {p1}, LFB1;->r0(Ljava/lang/String;)I

    move-result p1

    iput p1, p0, LcN1;->p:I

    return-void
.end method

.method public final setTranslucent(Z)V
    .locals 0

    iput-boolean p1, p0, LcN1;->j:Z

    return-void
.end method
