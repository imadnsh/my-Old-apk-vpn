.class public final Lj52;
.super Landroid/widget/FrameLayout;
.source "SourceFile"

# interfaces
.implements Lq52;
.implements LFK1;
.implements Landroid/view/View$OnLayoutChangeListener;


# static fields
.field public static final synthetic F:[LqF0;


# instance fields
.field public final A:Li52;

.field public final B:Li52;

.field public final C:Li52;

.field public final D:Li52;

.field public final E:Lcl1;

.field public final a:LS92;

.field public final b:LsV0;

.field public final c:Lty2;

.field public final d:LvF;

.field public final e:LMp;

.field public final f:Landroid/widget/FrameLayout;

.field public g:Lk52;

.field public h:Landroidx/fragment/app/x;

.field public final i:Ljava/util/ArrayList;

.field public j:Ljava/lang/Integer;

.field public k:Z

.field public l:LKK1;

.field public final m:LpI1;

.field public final n:LPH1;

.field public final o:Li52;

.field public final p:Li52;

.field public final q:Li52;

.field public final r:Li52;

.field public final s:Li52;

.field public final t:Li52;

.field public final u:Li52;

.field public final v:Li52;

.field public final w:Li52;

.field public final x:Li52;

.field public final y:Li52;

.field public final z:Li52;


# direct methods
.method static constructor <clinit>()V
    .locals 20

    new-instance v0, LL31;

    const-class v1, Lj52;

    const-string v2, "tabBarBackgroundColor"

    const-string v3, "getTabBarBackgroundColor()Ljava/lang/Integer;"

    const/4 v4, 0x0

    invoke-direct {v0, v1, v2, v3, v4}, LL31;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    sget-object v2, LIF1;->a:LJF1;

    invoke-virtual {v2, v0}, LJF1;->f(LL31;)LIE0;

    move-result-object v0

    const-string v3, "tabBarItemActiveIndicatorColor"

    const-string v5, "getTabBarItemActiveIndicatorColor()Ljava/lang/Integer;"

    invoke-static {v1, v3, v5, v4, v2}, LMm1;->h(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;ILJF1;)LIE0;

    move-result-object v3

    const-string v5, "isTabBarItemActiveIndicatorEnabled"

    const-string v6, "isTabBarItemActiveIndicatorEnabled()Z"

    invoke-static {v1, v5, v6, v4, v2}, LMm1;->h(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;ILJF1;)LIE0;

    move-result-object v5

    const-string v6, "tabBarItemIconColor"

    const-string v7, "getTabBarItemIconColor()Ljava/lang/Integer;"

    invoke-static {v1, v6, v7, v4, v2}, LMm1;->h(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;ILJF1;)LIE0;

    move-result-object v6

    const-string v7, "tabBarItemTitleFontFamily"

    const-string v8, "getTabBarItemTitleFontFamily()Ljava/lang/String;"

    invoke-static {v1, v7, v8, v4, v2}, LMm1;->h(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;ILJF1;)LIE0;

    move-result-object v7

    const-string v8, "tabBarItemIconColorActive"

    const-string v9, "getTabBarItemIconColorActive()Ljava/lang/Integer;"

    invoke-static {v1, v8, v9, v4, v2}, LMm1;->h(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;ILJF1;)LIE0;

    move-result-object v8

    const-string v9, "tabBarItemTitleFontColor"

    const-string v10, "getTabBarItemTitleFontColor()Ljava/lang/Integer;"

    invoke-static {v1, v9, v10, v4, v2}, LMm1;->h(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;ILJF1;)LIE0;

    move-result-object v9

    const-string v10, "tabBarItemTitleFontColorActive"

    const-string v11, "getTabBarItemTitleFontColorActive()Ljava/lang/Integer;"

    invoke-static {v1, v10, v11, v4, v2}, LMm1;->h(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;ILJF1;)LIE0;

    move-result-object v10

    const-string v11, "tabBarItemTitleFontSize"

    const-string v12, "getTabBarItemTitleFontSize()Ljava/lang/Float;"

    invoke-static {v1, v11, v12, v4, v2}, LMm1;->h(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;ILJF1;)LIE0;

    move-result-object v11

    const-string v12, "tabBarItemTitleFontSizeActive"

    const-string v13, "getTabBarItemTitleFontSizeActive()Ljava/lang/Float;"

    invoke-static {v1, v12, v13, v4, v2}, LMm1;->h(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;ILJF1;)LIE0;

    move-result-object v12

    const-string v13, "tabBarItemTitleFontWeight"

    const-string v14, "getTabBarItemTitleFontWeight()Ljava/lang/String;"

    invoke-static {v1, v13, v14, v4, v2}, LMm1;->h(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;ILJF1;)LIE0;

    move-result-object v13

    const-string v14, "tabBarItemTitleFontStyle"

    const-string v15, "getTabBarItemTitleFontStyle()Ljava/lang/String;"

    invoke-static {v1, v14, v15, v4, v2}, LMm1;->h(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;ILJF1;)LIE0;

    move-result-object v14

    const-string v15, "tabBarItemRippleColor"

    move-object/from16 v16, v0

    const-string v0, "getTabBarItemRippleColor()Ljava/lang/Integer;"

    invoke-static {v1, v15, v0, v4, v2}, LMm1;->h(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;ILJF1;)LIE0;

    move-result-object v0

    const-string v15, "tabBarItemLabelVisibilityMode"

    move-object/from16 v17, v0

    const-string v0, "getTabBarItemLabelVisibilityMode()Ljava/lang/String;"

    invoke-static {v1, v15, v0, v4, v2}, LMm1;->h(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;ILJF1;)LIE0;

    move-result-object v0

    const-string v15, "tabBarHidden"

    move-object/from16 v18, v0

    const-string v0, "getTabBarHidden()Z"

    invoke-static {v1, v15, v0, v4, v2}, LMm1;->h(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;ILJF1;)LIE0;

    move-result-object v0

    const-string v15, "nativeContainerBackgroundColor"

    move-object/from16 v19, v0

    const-string v0, "getNativeContainerBackgroundColor()Ljava/lang/Integer;"

    invoke-static {v1, v15, v0, v4, v2}, LMm1;->h(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;ILJF1;)LIE0;

    move-result-object v0

    const/16 v1, 0x10

    new-array v1, v1, [LqF0;

    aput-object v16, v1, v4

    const/4 v2, 0x1

    aput-object v3, v1, v2

    const/4 v2, 0x2

    aput-object v5, v1, v2

    const/4 v2, 0x3

    aput-object v6, v1, v2

    const/4 v2, 0x4

    aput-object v7, v1, v2

    const/4 v2, 0x5

    aput-object v8, v1, v2

    const/4 v2, 0x6

    aput-object v9, v1, v2

    const/4 v2, 0x7

    aput-object v10, v1, v2

    const/16 v2, 0x8

    aput-object v11, v1, v2

    const/16 v2, 0x9

    aput-object v12, v1, v2

    const/16 v2, 0xa

    aput-object v13, v1, v2

    const/16 v2, 0xb

    aput-object v14, v1, v2

    const/16 v2, 0xc

    aput-object v17, v1, v2

    const/16 v2, 0xd

    aput-object v18, v1, v2

    const/16 v2, 0xe

    aput-object v19, v1, v2

    const/16 v2, 0xf

    aput-object v0, v1, v2

    sput-object v1, Lj52;->F:[LqF0;

    return-void
.end method

.method public constructor <init>(LS92;)V
    .locals 10

    invoke-direct {p0, p1}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    iput-object p1, p0, Lj52;->a:LS92;

    new-instance v0, LsV0;

    invoke-direct {v0, p0}, LsV0;-><init>(Lj52;)V

    iput-object v0, p0, Lj52;->b:LsV0;

    new-instance v0, Lty2;

    invoke-direct {v0, p0}, Lty2;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Lj52;->c:Lty2;

    new-instance v0, LvF;

    const v1, 0x7f140338

    invoke-direct {v0, p1, v1}, LvF;-><init>(Landroid/content/Context;I)V

    iput-object v0, p0, Lj52;->d:LvF;

    new-instance v1, LMp;

    invoke-direct {v1, v0}, Lo71;-><init>(LvF;)V

    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v2

    const/4 v8, 0x0

    new-array v7, v8, [I

    const/4 v3, 0x0

    sget-object v4, LRv1;->d:[I

    const v5, 0x7f04009c

    const v6, 0x7f14047f

    invoke-static/range {v2 .. v7}, LeM;->h0(Landroid/content/Context;Landroid/util/AttributeSet;[III[I)LpI1;

    move-result-object v2

    iget-object v3, v2, LpI1;->c:Ljava/lang/Object;

    check-cast v3, Landroid/content/res/TypedArray;

    const/4 v4, 0x2

    const/4 v5, 0x1

    invoke-virtual {v3, v4, v5}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v6

    invoke-virtual {v1, v6}, LMp;->setItemHorizontalTranslationEnabled(Z)V

    invoke-virtual {v3, v8}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v6

    if-eqz v6, :cond_0

    invoke-virtual {v3, v8, v8}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v3

    invoke-virtual {v1, v3}, Landroid/view/View;->setMinimumHeight(I)V

    :cond_0
    invoke-virtual {v2}, LpI1;->p()V

    new-instance v2, LX81;

    const/16 v3, 0xd

    invoke-direct {v2, v3}, LX81;-><init>(I)V

    invoke-static {v1, v2}, Lhp2;->a(Landroid/view/View;Lep2;)V

    new-instance v2, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v6, -0x2

    const/16 v7, 0x50

    const/4 v9, -0x1

    invoke-direct {v2, v9, v6, v7}, Landroid/widget/FrameLayout$LayoutParams;-><init>(III)V

    invoke-virtual {v1, v2}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    iput-object v1, p0, Lj52;->e:LMp;

    new-instance v2, Landroid/widget/FrameLayout;

    invoke-direct {v2, p1}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    new-instance p1, Landroid/widget/FrameLayout$LayoutParams;

    invoke-direct {p1, v9, v9}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v2, p1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    sget-object p1, LJn2;->a:Ly80;

    sget-object p1, LJn2;->a:Ly80;

    iget v6, p1, Ly80;->b:I

    add-int/lit8 v7, v6, 0x2

    iput v7, p1, Ly80;->b:I

    const/16 v9, 0xa

    rem-int/2addr v7, v9

    if-ne v7, v5, :cond_1

    add-int/lit8 v7, v6, 0x4

    iput v7, p1, Ly80;->b:I

    :cond_1
    invoke-virtual {v2, v6}, Landroid/view/View;->setId(I)V

    iput-object v2, p0, Lj52;->f:Landroid/widget/FrameLayout;

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lj52;->i:Ljava/util/ArrayList;

    new-instance v6, LpI1;

    invoke-direct {v6, v0, v1, p1}, LpI1;-><init>(LvF;LMp;Ljava/util/ArrayList;)V

    iput-object v6, p0, Lj52;->m:LpI1;

    new-instance v0, LPH1;

    invoke-direct {v0, v8, v1, p1}, LPH1;-><init>(ZLjava/lang/Object;Ljava/lang/Object;)V

    iput-object v0, p0, Lj52;->n:LPH1;

    new-instance p1, Li52;

    const/4 v0, 0x7

    invoke-direct {p1, p0, v0, v8}, Li52;-><init>(Lj52;IZ)V

    iput-object p1, p0, Lj52;->o:Li52;

    new-instance p1, Li52;

    const/16 v0, 0x8

    invoke-direct {p1, p0, v0, v8}, Li52;-><init>(Lj52;IZ)V

    iput-object p1, p0, Lj52;->p:Li52;

    new-instance p1, Li52;

    const/16 v0, 0x9

    invoke-direct {p1, p0, v0}, Li52;-><init>(Lj52;I)V

    iput-object p1, p0, Lj52;->q:Li52;

    new-instance p1, Li52;

    invoke-direct {p1, p0, v9, v8}, Li52;-><init>(Lj52;IZ)V

    iput-object p1, p0, Lj52;->r:Li52;

    new-instance p1, Li52;

    const/16 v0, 0xb

    invoke-direct {p1, p0, v0, v8}, Li52;-><init>(Lj52;IZ)V

    iput-object p1, p0, Lj52;->s:Li52;

    new-instance p1, Li52;

    const/16 v0, 0xc

    invoke-direct {p1, p0, v0, v8}, Li52;-><init>(Lj52;IZ)V

    iput-object p1, p0, Lj52;->t:Li52;

    new-instance p1, Li52;

    invoke-direct {p1, p0, v3, v8}, Li52;-><init>(Lj52;IZ)V

    iput-object p1, p0, Lj52;->u:Li52;

    new-instance p1, Li52;

    const/16 v0, 0xe

    invoke-direct {p1, p0, v0, v8}, Li52;-><init>(Lj52;IZ)V

    iput-object p1, p0, Lj52;->v:Li52;

    new-instance p1, Li52;

    const/16 v0, 0xf

    invoke-direct {p1, p0, v0, v8}, Li52;-><init>(Lj52;IZ)V

    iput-object p1, p0, Lj52;->w:Li52;

    new-instance p1, Li52;

    invoke-direct {p1, p0, v8, v8}, Li52;-><init>(Lj52;IZ)V

    iput-object p1, p0, Lj52;->x:Li52;

    new-instance p1, Li52;

    invoke-direct {p1, p0, v5, v8}, Li52;-><init>(Lj52;IZ)V

    iput-object p1, p0, Lj52;->y:Li52;

    new-instance p1, Li52;

    invoke-direct {p1, p0, v4, v8}, Li52;-><init>(Lj52;IZ)V

    iput-object p1, p0, Lj52;->z:Li52;

    new-instance p1, Li52;

    const/4 v0, 0x3

    invoke-direct {p1, p0, v0, v8}, Li52;-><init>(Lj52;IZ)V

    iput-object p1, p0, Lj52;->A:Li52;

    new-instance p1, Li52;

    const/4 v3, 0x4

    invoke-direct {p1, p0, v3, v8}, Li52;-><init>(Lj52;IZ)V

    iput-object p1, p0, Lj52;->B:Li52;

    new-instance p1, Li52;

    const/4 v3, 0x5

    invoke-direct {p1, p0, v3}, Li52;-><init>(Lj52;I)V

    iput-object p1, p0, Lj52;->C:Li52;

    new-instance p1, Li52;

    const/4 v3, 0x6

    invoke-direct {p1, p0, v3, v8}, Li52;-><init>(Lj52;IZ)V

    iput-object p1, p0, Lj52;->D:Li52;

    invoke-virtual {p0, v2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    new-instance p1, Lg52;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    invoke-virtual {v1, p1}, Landroid/view/View;->addOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    new-instance p1, LWX0;

    const/16 v2, 0x17

    invoke-direct {p1, p0, v2}, LWX0;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v1, p1}, Lo71;->setOnItemSelectedListener(Lm71;)V

    new-instance p1, Lcl1;

    invoke-direct {p1, p0, v0}, Lcl1;-><init>(Ljava/lang/Object;I)V

    iput-object p1, p0, Lj52;->E:Lcl1;

    return-void
.end method

.method public static a(Lj52;Landroid/view/MenuItem;)V
    .locals 14

    const-string v0, "item"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Item selected "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "message"

    invoke-static {v0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p1}, Landroid/view/MenuItem;->getItemId()I

    move-result v0

    iget-object v1, p0, Lj52;->i:Ljava/util/ArrayList;

    invoke-static {v0, v1}, Ltz;->T0(ILjava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lt52;

    invoke-direct {p0}, Lj52;->getCurrentFocusedTab()Lt52;

    move-result-object v1

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    const/4 v2, 0x0

    if-eqz v1, :cond_b

    iget-object v1, p0, Lj52;->c:Lty2;

    iget-object v1, v1, Lty2;->a:Ljava/lang/Object;

    check-cast v1, Lj52;

    iget-object v3, v1, Lj52;->f:Landroid/widget/FrameLayout;

    invoke-direct {v1}, Lj52;->getCurrentFocusedTab()Lt52;

    move-result-object v1

    iget-object v4, v1, Lt52;->a:Lp52;

    invoke-virtual {v4}, Lp52;->getShouldUseRepeatedTabSelectionPopToRootSpecialEffect()Z

    move-result v4

    const/4 v5, 0x1

    const/4 v6, 0x0

    const-string v7, "view"

    if-eqz v4, :cond_8

    invoke-static {v3, v7}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v4, v3

    :goto_0
    if-eqz v4, :cond_1

    instance-of v8, v4, LWM1;

    if-eqz v8, :cond_0

    check-cast v4, LWM1;

    goto :goto_1

    :cond_0
    instance-of v8, v4, Landroid/view/ViewGroup;

    if-eqz v8, :cond_1

    check-cast v4, Landroid/view/ViewGroup;

    invoke-virtual {v4}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v8

    if-eqz v8, :cond_1

    invoke-virtual {v4, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v4

    goto :goto_0

    :cond_1
    move-object v4, v6

    :goto_1
    if-eqz v4, :cond_8

    iget-object v8, v4, LHM1;->a:Ljava/util/ArrayList;

    invoke-virtual {v8}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v9

    move v10, v2

    :goto_2
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    move-result v11

    const/4 v12, -0x1

    if-eqz v11, :cond_3

    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v11

    check-cast v11, LSM1;

    invoke-interface {v11}, LSM1;->getScreen()LDM1;

    move-result-object v11

    invoke-virtual {v11}, LDM1;->getActivityState()LyM1;

    move-result-object v11

    sget-object v13, LyM1;->a:LyM1;

    if-eq v11, v13, :cond_2

    goto :goto_3

    :cond_2
    add-int/lit8 v10, v10, 0x1

    goto :goto_2

    :cond_3
    move v10, v12

    :goto_3
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    move-result v9

    invoke-virtual {v8, v9}, Ljava/util/ArrayList;->listIterator(I)Ljava/util/ListIterator;

    move-result-object v9

    :cond_4
    invoke-interface {v9}, Ljava/util/ListIterator;->hasPrevious()Z

    move-result v11

    if-eqz v11, :cond_5

    invoke-interface {v9}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    move-result-object v11

    check-cast v11, LSM1;

    invoke-interface {v11}, LSM1;->getScreen()LDM1;

    move-result-object v11

    invoke-virtual {v11}, LDM1;->getActivityState()LyM1;

    move-result-object v11

    sget-object v13, LyM1;->a:LyM1;

    if-eq v11, v13, :cond_4

    invoke-interface {v9}, Ljava/util/ListIterator;->nextIndex()I

    move-result v12

    :cond_5
    if-ltz v10, :cond_8

    if-le v12, v10, :cond_8

    add-int/2addr v10, v5

    if-gt v10, v12, :cond_7

    :goto_4
    invoke-virtual {v8, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LSM1;

    invoke-interface {v1}, LSM1;->getScreen()LDM1;

    move-result-object v1

    const-string v2, "screen"

    invoke-static {v1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v4}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v2

    instance-of v2, v2, Lcom/facebook/react/bridge/ReactContext;

    if-eqz v2, :cond_6

    invoke-virtual {v4}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v2

    invoke-static {v2}, LLV1;->E(Landroid/content/Context;)I

    move-result v2

    invoke-virtual {v4}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v3

    const-string v6, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext"

    invoke-static {v3, v6}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v3, Lcom/facebook/react/bridge/ReactContext;

    invoke-virtual {v1}, Landroid/view/View;->getId()I

    move-result v6

    invoke-static {v3, v6}, LLV1;->z(Lcom/facebook/react/bridge/ReactContext;I)Lcom/facebook/react/uimanager/events/EventDispatcher;

    move-result-object v3

    if-eqz v3, :cond_6

    new-instance v6, Lr52;

    invoke-virtual {v1}, Landroid/view/View;->getId()I

    move-result v1

    const/16 v7, 0x10

    invoke-direct {v6, v2, v1, v7}, Lr52;-><init>(III)V

    invoke-interface {v3, v6}, Lcom/facebook/react/uimanager/events/EventDispatcher;->g(Ld20;)V

    :cond_6
    if-eq v10, v12, :cond_7

    add-int/lit8 v10, v10, 0x1

    goto :goto_4

    :cond_7
    :goto_5
    move v2, v5

    goto :goto_8

    :cond_8
    iget-object v1, v1, Lt52;->a:Lp52;

    invoke-virtual {v1}, Lp52;->getShouldUseRepeatedTabSelectionScrollToTopSpecialEffect()Z

    move-result v1

    if-eqz v1, :cond_b

    invoke-static {v3, v7}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    :goto_6
    if-eqz v3, :cond_a

    instance-of v1, v3, Landroid/widget/ScrollView;

    if-eqz v1, :cond_9

    move-object v6, v3

    check-cast v6, Landroid/widget/ScrollView;

    goto :goto_7

    :cond_9
    instance-of v1, v3, Landroid/view/ViewGroup;

    if-eqz v1, :cond_a

    check-cast v3, Landroid/view/ViewGroup;

    invoke-virtual {v3}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v1

    if-eqz v1, :cond_a

    invoke-virtual {v3, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v3

    goto :goto_6

    :cond_a
    :goto_7
    if-eqz v6, :cond_b

    invoke-virtual {v6}, Landroid/view/View;->getScrollY()I

    move-result v1

    if-lez v1, :cond_b

    invoke-virtual {v6}, Landroid/view/View;->getScrollX()I

    move-result v1

    invoke-virtual {v6, v1, v2}, Landroid/widget/ScrollView;->smoothScrollTo(II)V

    goto :goto_5

    :cond_b
    :goto_8
    move v8, v2

    if-eqz v0, :cond_d

    iget-object v0, v0, Lt52;->a:Lp52;

    if-eqz v0, :cond_d

    invoke-virtual {v0}, Lp52;->getTabKey()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_c

    goto :goto_a

    :cond_c
    :goto_9
    move-object v4, v0

    goto :goto_b

    :cond_d
    :goto_a
    const-string v0, "undefined"

    goto :goto_9

    :goto_b
    invoke-virtual {p0}, Lj52;->getEventEmitter$react_native_screens_release()Lk52;

    move-result-object p0

    invoke-interface {p1}, Landroid/view/MenuItem;->getItemId()I

    move-result v7

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object p1, p0, Ltm;->c:Ljava/lang/Object;

    check-cast p1, Lcom/facebook/react/uimanager/events/EventDispatcher;

    new-instance v3, Ll52;

    iget-object v0, p0, Ltm;->b:Ljava/lang/Object;

    check-cast v0, Lcom/facebook/react/bridge/ReactContext;

    invoke-static {v0}, LLV1;->E(Landroid/content/Context;)I

    move-result v5

    iget v6, p0, Ltm;->a:I

    invoke-direct/range {v3 .. v8}, Ll52;-><init>(Ljava/lang/String;IIIZ)V

    invoke-interface {p1, v3}, Lcom/facebook/react/uimanager/events/EventDispatcher;->g(Ld20;)V

    return-void
.end method

.method public static final b(Lj52;)V
    .locals 3

    iget-object v0, p0, Lj52;->e:LMp;

    iget-object v1, p0, Lj52;->m:LpI1;

    invoke-virtual {v1, p0}, LpI1;->t(Lj52;)V

    invoke-direct {p0}, Lj52;->getSelectedTabsScreenFragmentId()Ljava/lang/Integer;

    move-result-object v1

    if-eqz v1, :cond_1

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    move-result v1

    invoke-virtual {v0}, Lo71;->getSelectedItemId()I

    move-result v2

    if-eq v2, v1, :cond_0

    invoke-virtual {v0, v1}, Lo71;->setSelectedItemId(I)V

    :cond_0
    new-instance v0, LeA1;

    const/16 v1, 0x13

    invoke-direct {v0, p0, v1}, LeA1;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {p0, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    return-void

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string v0, "[RNScreens] A single selected tab must be present"

    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static final c(Lj52;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p2, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_0

    iget-object p0, p0, Lj52;->b:LsV0;

    const/4 p1, 0x1

    iput-boolean p1, p0, LsV0;->c:Z

    invoke-virtual {p0}, LsV0;->b()V

    :cond_0
    return-void
.end method

.method public static final d(Lj52;)V
    .locals 5

    invoke-direct {p0}, Lj52;->getCurrentFocusedTab()Lt52;

    move-result-object v0

    invoke-direct {p0}, Lj52;->getRequireFragmentManager()Landroidx/fragment/app/x;

    move-result-object v1

    iget-object v1, v1, Landroidx/fragment/app/x;->c:Landroidx/fragment/app/B;

    invoke-virtual {v1}, Landroidx/fragment/app/B;->f()Ljava/util/List;

    move-result-object v1

    const-string v2, "getFragments(...)"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Ljava/lang/Iterable;

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    instance-of v4, v3, Lt52;

    if-eqz v4, :cond_0

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v1

    const/4 v3, 0x1

    if-gt v1, v3, :cond_4

    invoke-static {v2}, Ltz;->S0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lt52;

    if-ne v0, v1, :cond_2

    return-void

    :cond_2
    invoke-direct {p0}, Lj52;->getRequireFragmentManager()Landroidx/fragment/app/x;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v4, Landroidx/fragment/app/a;

    invoke-direct {v4, v2}, Landroidx/fragment/app/a;-><init>(Landroidx/fragment/app/x;)V

    iput-boolean v3, v4, Lxd0;->p:Z

    if-eqz v1, :cond_3

    invoke-virtual {v4, v1}, Landroidx/fragment/app/a;->k(Landroidx/fragment/app/o;)Landroidx/fragment/app/a;

    :cond_3
    iget-object p0, p0, Lj52;->f:Landroid/widget/FrameLayout;

    invoke-virtual {p0}, Landroid/view/View;->getId()I

    move-result p0

    const/4 v1, 0x0

    invoke-virtual {v4, p0, v0, v1, v3}, Landroidx/fragment/app/a;->c(ILandroidx/fragment/app/o;Ljava/lang/String;I)V

    invoke-virtual {v4}, Landroidx/fragment/app/a;->i()V

    return-void

    :cond_4
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string v0, "[RNScreens] There can be only a single focused tab"

    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method private final getCurrentFocusedTab()Lt52;
    .locals 3

    iget-object v0, p0, Lj52;->i:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    move-object v2, v1

    check-cast v2, Lt52;

    iget-object v2, v2, Lt52;->a:Lp52;

    iget-boolean v2, v2, Lp52;->o:Z

    if-eqz v2, :cond_0

    goto :goto_0

    :cond_1
    const/4 v1, 0x0

    :goto_0
    if-eqz v1, :cond_2

    check-cast v1, Lt52;

    return-object v1

    :cond_2
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "[RNScreens] No focused tab present"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method private final getRequireFragmentManager()Landroidx/fragment/app/x;
    .locals 2

    iget-object v0, p0, Lj52;->h:Landroidx/fragment/app/x;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "[RNScreens] Nullish fragment manager"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method private final getSelectedTabsScreenFragmentId()Ljava/lang/Integer;
    .locals 3

    iget-object v0, p0, Lj52;->i:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_0

    const/4 v0, 0x0

    return-object v0

    :cond_0
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    const/4 v1, 0x0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lt52;

    iget-object v2, v2, Lt52;->a:Lp52;

    iget-boolean v2, v2, Lp52;->o:Z

    if-eqz v2, :cond_1

    goto :goto_1

    :cond_1
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_2
    const/4 v1, -0x1

    :goto_1
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0
.end method


# virtual methods
.method public final dispatchApplyWindowInsets(Landroid/view/WindowInsets;)Landroid/view/WindowInsets;
    .locals 2

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1e

    if-lt v0, v1, :cond_0

    invoke-super {p0, p1}, Landroid/view/View;->dispatchApplyWindowInsets(Landroid/view/WindowInsets;)Landroid/view/WindowInsets;

    move-result-object p1

    return-object p1

    :cond_0
    if-eqz p1, :cond_1

    invoke-virtual {p1}, Landroid/view/WindowInsets;->isConsumed()Z

    move-result v0

    goto :goto_0

    :cond_1
    const/4 v0, 0x1

    :goto_0
    if-eqz v0, :cond_2

    goto :goto_2

    :cond_2
    new-instance v0, Li1;

    const/16 v1, 0xa

    invoke-direct {v0, p0, v1}, Li1;-><init>(Ljava/lang/Object;I)V

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/view/View;

    invoke-virtual {v1, p1}, Landroid/view/View;->dispatchApplyWindowInsets(Landroid/view/WindowInsets;)Landroid/view/WindowInsets;

    goto :goto_1

    :cond_3
    :goto_2
    return-object p1
.end method

.method public final e()V
    .locals 3

    iget-boolean v0, p0, Lj52;->k:Z

    if-nez v0, :cond_1

    iget-object v0, p0, Lj52;->E:Lcl1;

    if-eqz v0, :cond_1

    const/4 v1, 0x1

    iput-boolean v1, p0, Lj52;->k:Z

    sget-object v1, LYy1;->f:LYy1;

    if-eqz v1, :cond_0

    sget-object v2, LXy1;->c:LXy1;

    invoke-virtual {v1, v2, v0}, LYy1;->b(LXy1;Landroid/view/Choreographer$FrameCallback;)V

    return-void

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "ReactChoreographer needs to be initialized."

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    return-void
.end method

.method public final f(Ljava/lang/Integer;)V
    .locals 3

    invoke-virtual {p0}, Lj52;->getTabBarHidden()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    :cond_0
    if-eqz p1, :cond_1

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    goto :goto_0

    :cond_1
    iget-object p1, p0, Lj52;->e:LMp;

    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    move-result p1

    :goto_0
    iget-object v0, p0, Lj52;->l:LKK1;

    if-eqz v0, :cond_4

    new-instance v1, LVY;

    int-to-float p1, p1

    const/4 v2, 0x0

    invoke-direct {v1, v2, v2, v2, p1}, LVY;-><init>(FFFF)V

    iget-object p1, v0, LKK1;->b:LVY;

    invoke-virtual {v1, p1}, LVY;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_4

    iput-object v1, v0, LKK1;->b:LVY;

    iget-object p1, v0, LKK1;->g:LRw0;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v1, LRw0;->a:LRw0;

    if-eq p1, v1, :cond_3

    sget-object v1, LRw0;->c:LRw0;

    if-ne p1, v1, :cond_2

    goto :goto_1

    :cond_2
    return-void

    :cond_3
    :goto_1
    const/4 p1, 0x1

    iput-boolean p1, v0, LKK1;->d:Z

    :cond_4
    return-void
.end method

.method public final getEventEmitter$react_native_screens_release()Lk52;
    .locals 1

    iget-object v0, p0, Lj52;->g:Lk52;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    const-string v0, "eventEmitter"

    invoke-static {v0}, Lbz0;->d0(Ljava/lang/String;)V

    const/4 v0, 0x0

    throw v0
.end method

.method public getInterfaceInsets()LVY;
    .locals 3

    new-instance v0, LVY;

    iget-object v1, p0, Lj52;->e:LMp;

    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    move-result v1

    int-to-float v1, v1

    const/4 v2, 0x0

    invoke-direct {v0, v2, v2, v2, v1}, LVY;-><init>(FFFF)V

    return-object v0
.end method

.method public final getNativeContainerBackgroundColor()Ljava/lang/Integer;
    .locals 2

    sget-object v0, Lj52;->F:[LqF0;

    const/16 v1, 0xf

    aget-object v0, v0, v1

    iget-object v1, p0, Lj52;->D:Li52;

    invoke-virtual {v1, p0, v0}, Ljd1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    return-object v0
.end method

.method public final getReactContext()LS92;
    .locals 1

    iget-object v0, p0, Lj52;->a:LS92;

    return-object v0
.end method

.method public final getTabBarBackgroundColor()Ljava/lang/Integer;
    .locals 2

    sget-object v0, Lj52;->F:[LqF0;

    const/4 v1, 0x0

    aget-object v0, v0, v1

    iget-object v1, p0, Lj52;->o:Li52;

    invoke-virtual {v1, p0, v0}, Ljd1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    return-object v0
.end method

.method public final getTabBarHidden()Z
    .locals 2

    sget-object v0, Lj52;->F:[LqF0;

    const/16 v1, 0xe

    aget-object v0, v0, v1

    iget-object v1, p0, Lj52;->C:Li52;

    invoke-virtual {v1, p0, v0}, Ljd1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0
.end method

.method public final getTabBarItemActiveIndicatorColor()Ljava/lang/Integer;
    .locals 2

    sget-object v0, Lj52;->F:[LqF0;

    const/4 v1, 0x1

    aget-object v0, v0, v1

    iget-object v1, p0, Lj52;->p:Li52;

    invoke-virtual {v1, p0, v0}, Ljd1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    return-object v0
.end method

.method public final getTabBarItemIconColor()Ljava/lang/Integer;
    .locals 2

    sget-object v0, Lj52;->F:[LqF0;

    const/4 v1, 0x3

    aget-object v0, v0, v1

    iget-object v1, p0, Lj52;->r:Li52;

    invoke-virtual {v1, p0, v0}, Ljd1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    return-object v0
.end method

.method public final getTabBarItemIconColorActive()Ljava/lang/Integer;
    .locals 2

    sget-object v0, Lj52;->F:[LqF0;

    const/4 v1, 0x5

    aget-object v0, v0, v1

    iget-object v1, p0, Lj52;->t:Li52;

    invoke-virtual {v1, p0, v0}, Ljd1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    return-object v0
.end method

.method public final getTabBarItemLabelVisibilityMode()Ljava/lang/String;
    .locals 2

    sget-object v0, Lj52;->F:[LqF0;

    const/16 v1, 0xd

    aget-object v0, v0, v1

    iget-object v1, p0, Lj52;->B:Li52;

    invoke-virtual {v1, p0, v0}, Ljd1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    return-object v0
.end method

.method public final getTabBarItemRippleColor()Ljava/lang/Integer;
    .locals 2

    sget-object v0, Lj52;->F:[LqF0;

    const/16 v1, 0xc

    aget-object v0, v0, v1

    iget-object v1, p0, Lj52;->A:Li52;

    invoke-virtual {v1, p0, v0}, Ljd1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    return-object v0
.end method

.method public final getTabBarItemTitleFontColor()Ljava/lang/Integer;
    .locals 2

    sget-object v0, Lj52;->F:[LqF0;

    const/4 v1, 0x6

    aget-object v0, v0, v1

    iget-object v1, p0, Lj52;->u:Li52;

    invoke-virtual {v1, p0, v0}, Ljd1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    return-object v0
.end method

.method public final getTabBarItemTitleFontColorActive()Ljava/lang/Integer;
    .locals 2

    sget-object v0, Lj52;->F:[LqF0;

    const/4 v1, 0x7

    aget-object v0, v0, v1

    iget-object v1, p0, Lj52;->v:Li52;

    invoke-virtual {v1, p0, v0}, Ljd1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    return-object v0
.end method

.method public final getTabBarItemTitleFontFamily()Ljava/lang/String;
    .locals 2

    sget-object v0, Lj52;->F:[LqF0;

    const/4 v1, 0x4

    aget-object v0, v0, v1

    iget-object v1, p0, Lj52;->s:Li52;

    invoke-virtual {v1, p0, v0}, Ljd1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    return-object v0
.end method

.method public final getTabBarItemTitleFontSize()Ljava/lang/Float;
    .locals 2

    sget-object v0, Lj52;->F:[LqF0;

    const/16 v1, 0x8

    aget-object v0, v0, v1

    iget-object v1, p0, Lj52;->w:Li52;

    invoke-virtual {v1, p0, v0}, Ljd1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Float;

    return-object v0
.end method

.method public final getTabBarItemTitleFontSizeActive()Ljava/lang/Float;
    .locals 2

    sget-object v0, Lj52;->F:[LqF0;

    const/16 v1, 0x9

    aget-object v0, v0, v1

    iget-object v1, p0, Lj52;->x:Li52;

    invoke-virtual {v1, p0, v0}, Ljd1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Float;

    return-object v0
.end method

.method public final getTabBarItemTitleFontStyle()Ljava/lang/String;
    .locals 2

    sget-object v0, Lj52;->F:[LqF0;

    const/16 v1, 0xb

    aget-object v0, v0, v1

    iget-object v1, p0, Lj52;->z:Li52;

    invoke-virtual {v1, p0, v0}, Ljd1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    return-object v0
.end method

.method public final getTabBarItemTitleFontWeight()Ljava/lang/String;
    .locals 2

    sget-object v0, Lj52;->F:[LqF0;

    const/16 v1, 0xa

    aget-object v0, v0, v1

    iget-object v1, p0, Lj52;->y:Li52;

    invoke-virtual {v1, p0, v0}, Ljd1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    return-object v0
.end method

.method public final onAttachedToWindow()V
    .locals 3

    invoke-virtual {p0}, Landroid/view/View;->getId()I

    move-result v0

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "TabsHost ["

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, "] attached to window"

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "message"

    invoke-static {v0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-super {p0}, Landroid/view/View;->onAttachedToWindow()V

    invoke-static {p0}, LFB1;->a0(Landroid/view/ViewGroup;)Landroidx/fragment/app/x;

    move-result-object v0

    if-eqz v0, :cond_0

    iput-object v0, p0, Lj52;->h:Landroidx/fragment/app/x;

    iget-object v0, p0, Lj52;->b:LsV0;

    invoke-virtual {v0}, LsV0;->a()V

    invoke-virtual {v0}, LsV0;->d()V

    return-void

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "[RNScreens] Nullish fragment manager - can\'t run container operations"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 2

    invoke-super {p0, p1}, Landroid/view/View;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    if-eqz p1, :cond_3

    iget p1, p1, Landroid/content/res/Configuration;->uiMode:I

    and-int/lit8 p1, p1, 0x30

    iget-object v0, p0, Lj52;->j:Ljava/lang/Integer;

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-eq p1, v0, :cond_3

    :goto_0
    const/16 v0, 0x10

    iget-object v1, p0, Lj52;->d:LvF;

    if-eq p1, v0, :cond_2

    const/16 v0, 0x20

    if-eq p1, v0, :cond_1

    const v0, 0x7f140338

    invoke-virtual {v1, v0}, LvF;->setTheme(I)V

    goto :goto_1

    :cond_1
    const v0, 0x7f140330

    invoke-virtual {v1, v0}, LvF;->setTheme(I)V

    goto :goto_1

    :cond_2
    const v0, 0x7f140346

    invoke-virtual {v1, v0}, LvF;->setTheme(I)V

    :goto_1
    iget-object v0, p0, Lj52;->m:LpI1;

    invoke-virtual {v0, p0}, LpI1;->t(Lj52;)V

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    iput-object p1, p0, Lj52;->j:Ljava/lang/Integer;

    :cond_3
    return-void
.end method

.method public final onLayoutChange(Landroid/view/View;IIIIIIII)V
    .locals 0

    instance-of p2, p1, LMp;

    if-eqz p2, :cond_1

    sub-int/2addr p9, p7

    sub-int/2addr p5, p3

    if-eq p5, p9, :cond_0

    invoke-static {p5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-virtual {p0, p1}, Lj52;->f(Ljava/lang/Integer;)V

    :cond_0
    return-void

    :cond_1
    new-instance p2, Ljava/lang/StringBuilder;

    const-string p3, "[RNScreens] TabsHost\'s onLayoutChange expects BottomNavigationView, received "

    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, " instead"

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2
.end method

.method public final requestLayout()V
    .locals 0

    invoke-super {p0}, Landroid/view/View;->requestLayout()V

    invoke-virtual {p0}, Lj52;->e()V

    return-void
.end method

.method public final setEventEmitter$react_native_screens_release(Lk52;)V
    .locals 1

    const-string v0, "<set-?>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, Lj52;->g:Lk52;

    return-void
.end method

.method public final setNativeContainerBackgroundColor(Ljava/lang/Integer;)V
    .locals 2

    sget-object v0, Lj52;->F:[LqF0;

    const/16 v1, 0xf

    aget-object v0, v0, v1

    iget-object v1, p0, Lj52;->D:Li52;

    invoke-virtual {v1, p0, v0, p1}, Ljd1;->setValue(Ljava/lang/Object;LqF0;Ljava/lang/Object;)V

    return-void
.end method

.method public setOnInterfaceInsetsChangeListener(LKK1;)V
    .locals 1

    const-string v0, "listener"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lj52;->l:LKK1;

    if-nez v0, :cond_0

    iget-object v0, p0, Lj52;->e:LMp;

    invoke-virtual {v0, p0}, Landroid/view/View;->addOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    :cond_0
    iput-object p1, p0, Lj52;->l:LKK1;

    return-void
.end method

.method public final setTabBarBackgroundColor(Ljava/lang/Integer;)V
    .locals 2

    sget-object v0, Lj52;->F:[LqF0;

    const/4 v1, 0x0

    aget-object v0, v0, v1

    iget-object v1, p0, Lj52;->o:Li52;

    invoke-virtual {v1, p0, v0, p1}, Ljd1;->setValue(Ljava/lang/Object;LqF0;Ljava/lang/Object;)V

    return-void
.end method

.method public final setTabBarHidden(Z)V
    .locals 2

    sget-object v0, Lj52;->F:[LqF0;

    const/16 v1, 0xe

    aget-object v0, v0, v1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    iget-object v1, p0, Lj52;->C:Li52;

    invoke-virtual {v1, p0, v0, p1}, Ljd1;->setValue(Ljava/lang/Object;LqF0;Ljava/lang/Object;)V

    return-void
.end method

.method public final setTabBarItemActiveIndicatorColor(Ljava/lang/Integer;)V
    .locals 2

    sget-object v0, Lj52;->F:[LqF0;

    const/4 v1, 0x1

    aget-object v0, v0, v1

    iget-object v1, p0, Lj52;->p:Li52;

    invoke-virtual {v1, p0, v0, p1}, Ljd1;->setValue(Ljava/lang/Object;LqF0;Ljava/lang/Object;)V

    return-void
.end method

.method public final setTabBarItemActiveIndicatorEnabled(Z)V
    .locals 2

    sget-object v0, Lj52;->F:[LqF0;

    const/4 v1, 0x2

    aget-object v0, v0, v1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    iget-object v1, p0, Lj52;->q:Li52;

    invoke-virtual {v1, p0, v0, p1}, Ljd1;->setValue(Ljava/lang/Object;LqF0;Ljava/lang/Object;)V

    return-void
.end method

.method public final setTabBarItemIconColor(Ljava/lang/Integer;)V
    .locals 2

    sget-object v0, Lj52;->F:[LqF0;

    const/4 v1, 0x3

    aget-object v0, v0, v1

    iget-object v1, p0, Lj52;->r:Li52;

    invoke-virtual {v1, p0, v0, p1}, Ljd1;->setValue(Ljava/lang/Object;LqF0;Ljava/lang/Object;)V

    return-void
.end method

.method public final setTabBarItemIconColorActive(Ljava/lang/Integer;)V
    .locals 2

    sget-object v0, Lj52;->F:[LqF0;

    const/4 v1, 0x5

    aget-object v0, v0, v1

    iget-object v1, p0, Lj52;->t:Li52;

    invoke-virtual {v1, p0, v0, p1}, Ljd1;->setValue(Ljava/lang/Object;LqF0;Ljava/lang/Object;)V

    return-void
.end method

.method public final setTabBarItemLabelVisibilityMode(Ljava/lang/String;)V
    .locals 2

    sget-object v0, Lj52;->F:[LqF0;

    const/16 v1, 0xd

    aget-object v0, v0, v1

    iget-object v1, p0, Lj52;->B:Li52;

    invoke-virtual {v1, p0, v0, p1}, Ljd1;->setValue(Ljava/lang/Object;LqF0;Ljava/lang/Object;)V

    return-void
.end method

.method public final setTabBarItemRippleColor(Ljava/lang/Integer;)V
    .locals 2

    sget-object v0, Lj52;->F:[LqF0;

    const/16 v1, 0xc

    aget-object v0, v0, v1

    iget-object v1, p0, Lj52;->A:Li52;

    invoke-virtual {v1, p0, v0, p1}, Ljd1;->setValue(Ljava/lang/Object;LqF0;Ljava/lang/Object;)V

    return-void
.end method

.method public final setTabBarItemTitleFontColor(Ljava/lang/Integer;)V
    .locals 2

    sget-object v0, Lj52;->F:[LqF0;

    const/4 v1, 0x6

    aget-object v0, v0, v1

    iget-object v1, p0, Lj52;->u:Li52;

    invoke-virtual {v1, p0, v0, p1}, Ljd1;->setValue(Ljava/lang/Object;LqF0;Ljava/lang/Object;)V

    return-void
.end method

.method public final setTabBarItemTitleFontColorActive(Ljava/lang/Integer;)V
    .locals 2

    sget-object v0, Lj52;->F:[LqF0;

    const/4 v1, 0x7

    aget-object v0, v0, v1

    iget-object v1, p0, Lj52;->v:Li52;

    invoke-virtual {v1, p0, v0, p1}, Ljd1;->setValue(Ljava/lang/Object;LqF0;Ljava/lang/Object;)V

    return-void
.end method

.method public final setTabBarItemTitleFontFamily(Ljava/lang/String;)V
    .locals 2

    sget-object v0, Lj52;->F:[LqF0;

    const/4 v1, 0x4

    aget-object v0, v0, v1

    iget-object v1, p0, Lj52;->s:Li52;

    invoke-virtual {v1, p0, v0, p1}, Ljd1;->setValue(Ljava/lang/Object;LqF0;Ljava/lang/Object;)V

    return-void
.end method

.method public final setTabBarItemTitleFontSize(Ljava/lang/Float;)V
    .locals 2

    sget-object v0, Lj52;->F:[LqF0;

    const/16 v1, 0x8

    aget-object v0, v0, v1

    iget-object v1, p0, Lj52;->w:Li52;

    invoke-virtual {v1, p0, v0, p1}, Ljd1;->setValue(Ljava/lang/Object;LqF0;Ljava/lang/Object;)V

    return-void
.end method

.method public final setTabBarItemTitleFontSizeActive(Ljava/lang/Float;)V
    .locals 2

    sget-object v0, Lj52;->F:[LqF0;

    const/16 v1, 0x9

    aget-object v0, v0, v1

    iget-object v1, p0, Lj52;->x:Li52;

    invoke-virtual {v1, p0, v0, p1}, Ljd1;->setValue(Ljava/lang/Object;LqF0;Ljava/lang/Object;)V

    return-void
.end method

.method public final setTabBarItemTitleFontStyle(Ljava/lang/String;)V
    .locals 2

    sget-object v0, Lj52;->F:[LqF0;

    const/16 v1, 0xb

    aget-object v0, v0, v1

    iget-object v1, p0, Lj52;->z:Li52;

    invoke-virtual {v1, p0, v0, p1}, Ljd1;->setValue(Ljava/lang/Object;LqF0;Ljava/lang/Object;)V

    return-void
.end method

.method public final setTabBarItemTitleFontWeight(Ljava/lang/String;)V
    .locals 2

    sget-object v0, Lj52;->F:[LqF0;

    const/16 v1, 0xa

    aget-object v0, v0, v1

    iget-object v1, p0, Lj52;->y:Li52;

    invoke-virtual {v1, p0, v0, p1}, Ljd1;->setValue(Ljava/lang/Object;LqF0;Ljava/lang/Object;)V

    return-void
.end method
