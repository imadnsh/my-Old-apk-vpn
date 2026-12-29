.class public abstract Lo71;
.super Landroid/widget/FrameLayout;
.source "SourceFile"


# instance fields
.field public final a:Le71;

.field public final b:LJp;

.field public final c:Lj71;

.field public d:Lt32;

.field public e:Lm71;


# direct methods
.method public constructor <init>(LvF;)V
    .locals 16

    move-object/from16 v0, p0

    const/4 v1, 0x0

    new-array v2, v1, [I

    const v6, 0x7f04009c

    const v7, 0x7f14047f

    const/4 v4, 0x0

    move-object/from16 v3, p1

    invoke-static {v6, v7, v3, v4, v2}, Luh0;->W(IILandroid/content/Context;Landroid/util/AttributeSet;[I)Landroid/content/Context;

    move-result-object v2

    invoke-direct {v0, v2, v4, v6}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    new-instance v2, Lj71;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    iput-boolean v1, v2, Lj71;->b:Z

    iput-object v2, v0, Lo71;->c:Lj71;

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v3

    const/16 v9, 0x11

    const/16 v10, 0xf

    filled-new-array {v9, v10}, [I

    move-result-object v8

    sget-object v5, LRv1;->C:[I

    invoke-static/range {v3 .. v8}, LeM;->h0(Landroid/content/Context;Landroid/util/AttributeSet;[III[I)LpI1;

    move-result-object v5

    new-instance v8, Le71;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v11

    invoke-virtual {v0}, Lo71;->getMaxItemCount()I

    move-result v12

    invoke-direct {v8, v3, v11, v12}, Le71;-><init>(Landroid/content/Context;Ljava/lang/Class;I)V

    iput-object v8, v0, Lo71;->a:Le71;

    new-instance v11, LJp;

    invoke-direct {v11, v3}, LJp;-><init>(Landroid/content/Context;)V

    iput-object v11, v0, Lo71;->b:LJp;

    invoke-virtual {v0}, Landroid/view/View;->getSuggestedMinimumHeight()I

    move-result v12

    invoke-virtual {v11, v12}, Landroid/view/View;->setMinimumHeight(I)V

    invoke-virtual {v0}, Lo71;->getCollapsedMaxItemCount()I

    move-result v12

    invoke-virtual {v11, v12}, Lh71;->setCollapsedMaxItemCount(I)V

    iput-object v11, v2, Lj71;->a:LJp;

    const/4 v12, 0x1

    iput v12, v2, Lj71;->c:I

    invoke-virtual {v11, v2}, Lh71;->setPresenter(Lj71;)V

    iget-object v13, v8, LpZ0;->a:Landroid/content/Context;

    invoke-virtual {v8, v2, v13}, LpZ0;->b(LIZ0;Landroid/content/Context;)V

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v13

    invoke-virtual {v2, v13, v8}, Lj71;->k(Landroid/content/Context;LpZ0;)V

    iget-object v2, v5, LpI1;->c:Ljava/lang/Object;

    check-cast v2, Landroid/content/res/TypedArray;

    const/16 v8, 0xb

    invoke-virtual {v2, v8}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v13

    if-eqz v13, :cond_0

    invoke-virtual {v5, v8}, LpI1;->f(I)Landroid/content/res/ColorStateList;

    move-result-object v13

    invoke-virtual {v11, v13}, Lh71;->setIconTintList(Landroid/content/res/ColorStateList;)V

    goto :goto_0

    :cond_0
    invoke-virtual {v11}, Lh71;->c()Landroid/content/res/ColorStateList;

    move-result-object v13

    invoke-virtual {v11, v13}, Lh71;->setIconTintList(Landroid/content/res/ColorStateList;)V

    :goto_0
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v13

    const v14, 0x7f0703f3

    invoke-virtual {v13, v14}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v13

    const/16 v14, 0xa

    invoke-virtual {v2, v14, v13}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v13

    invoke-virtual {v0, v13}, Lo71;->setItemIconSize(I)V

    invoke-virtual {v2, v9}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v13

    if-eqz v13, :cond_1

    invoke-virtual {v2, v9, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v9

    invoke-virtual {v0, v9}, Lo71;->setItemTextAppearanceInactive(I)V

    :cond_1
    invoke-virtual {v2, v10}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v9

    if-eqz v9, :cond_2

    invoke-virtual {v2, v10, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v9

    invoke-virtual {v0, v9}, Lo71;->setItemTextAppearanceActive(I)V

    :cond_2
    const/4 v9, 0x4

    invoke-virtual {v2, v9}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v10

    if-eqz v10, :cond_3

    invoke-virtual {v2, v9, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v10

    invoke-virtual {v0, v10}, Lo71;->setHorizontalItemTextAppearanceInactive(I)V

    :cond_3
    const/4 v10, 0x3

    invoke-virtual {v2, v10}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v13

    if-eqz v13, :cond_4

    invoke-virtual {v2, v10, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v13

    invoke-virtual {v0, v13}, Lo71;->setHorizontalItemTextAppearanceActive(I)V

    :cond_4
    const/16 v13, 0x10

    invoke-virtual {v2, v13, v12}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v13

    invoke-virtual {v0, v13}, Lo71;->setItemTextAppearanceActiveBoldEnabled(Z)V

    const/16 v13, 0x12

    invoke-virtual {v2, v13}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v15

    if-eqz v15, :cond_5

    invoke-virtual {v5, v13}, LpI1;->f(I)Landroid/content/res/ColorStateList;

    move-result-object v13

    invoke-virtual {v0, v13}, Lo71;->setItemTextColor(Landroid/content/res/ColorStateList;)V

    :cond_5
    invoke-virtual {v0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    move-result-object v13

    invoke-static {v13}, Lfk0;->K(Landroid/graphics/drawable/Drawable;)Landroid/content/res/ColorStateList;

    move-result-object v15

    if-eqz v13, :cond_6

    if-eqz v15, :cond_8

    :cond_6
    invoke-static {v3, v4, v6, v7}, LDS1;->g(Landroid/content/Context;Landroid/util/AttributeSet;II)LCS1;

    move-result-object v4

    invoke-virtual {v4}, LCS1;->a()LDS1;

    move-result-object v4

    new-instance v6, LRW0;

    invoke-direct {v6, v4}, LRW0;-><init>(LDS1;)V

    if-eqz v15, :cond_7

    invoke-virtual {v6, v15}, LRW0;->q(Landroid/content/res/ColorStateList;)V

    :cond_7
    invoke-virtual {v6, v3}, LRW0;->m(Landroid/content/Context;)V

    invoke-virtual {v0, v6}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    :cond_8
    const/16 v4, 0xd

    invoke-virtual {v2, v4}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v6

    if-eqz v6, :cond_9

    invoke-virtual {v2, v4, v1}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v4

    invoke-virtual {v0, v4}, Lo71;->setItemPaddingTop(I)V

    :cond_9
    const/16 v4, 0xc

    invoke-virtual {v2, v4}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v6

    if-eqz v6, :cond_a

    invoke-virtual {v2, v4, v1}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v4

    invoke-virtual {v0, v4}, Lo71;->setItemPaddingBottom(I)V

    :cond_a
    invoke-virtual {v2, v1}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v4

    if-eqz v4, :cond_b

    invoke-virtual {v2, v1, v1}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v4

    invoke-virtual {v0, v4}, Lo71;->setActiveIndicatorLabelPadding(I)V

    :cond_b
    const/4 v4, 0x5

    invoke-virtual {v2, v4}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v6

    if-eqz v6, :cond_c

    invoke-virtual {v2, v4, v1}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v6

    invoke-virtual {v0, v6}, Lo71;->setIconLabelHorizontalSpacing(I)V

    :cond_c
    const/4 v6, 0x2

    invoke-virtual {v2, v6}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v7

    if-eqz v7, :cond_d

    invoke-virtual {v2, v6, v1}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v7

    int-to-float v7, v7

    invoke-virtual {v0, v7}, Lo71;->setElevation(F)V

    :cond_d
    invoke-static {v3, v5, v12}, LYI;->j(Landroid/content/Context;LpI1;I)Landroid/content/res/ColorStateList;

    move-result-object v7

    invoke-virtual {v0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    move-result-object v13

    invoke-virtual {v13}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    move-result-object v13

    invoke-virtual {v13, v7}, Landroid/graphics/drawable/Drawable;->setTintList(Landroid/content/res/ColorStateList;)V

    const/16 v7, 0x15

    const/4 v13, -0x1

    invoke-virtual {v2, v7, v13}, Landroid/content/res/TypedArray;->getInteger(II)I

    move-result v7

    invoke-virtual {v0, v7}, Lo71;->setLabelVisibilityMode(I)V

    const/16 v7, 0x9

    invoke-virtual {v2, v7, v1}, Landroid/content/res/TypedArray;->getInteger(II)I

    move-result v15

    invoke-virtual {v0, v15}, Lo71;->setItemIconGravity(I)V

    const/16 v15, 0x31

    move/from16 p1, v13

    const/16 v13, 0x8

    invoke-virtual {v2, v13, v15}, Landroid/content/res/TypedArray;->getInteger(II)I

    move-result v15

    invoke-virtual {v0, v15}, Lo71;->setItemGravity(I)V

    const/4 v15, 0x7

    invoke-virtual {v2, v15, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v8

    if-eqz v8, :cond_e

    invoke-virtual {v11, v8}, Lh71;->setItemBackgroundRes(I)V

    goto :goto_1

    :cond_e
    const/16 v8, 0xe

    invoke-static {v3, v5, v8}, LYI;->j(Landroid/content/Context;LpI1;I)Landroid/content/res/ColorStateList;

    move-result-object v8

    invoke-virtual {v0, v8}, Lo71;->setItemRippleColor(Landroid/content/res/ColorStateList;)V

    :goto_1
    const/16 v8, 0x16

    invoke-virtual {v2, v8, v12}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v8

    invoke-direct {v0, v8}, Lo71;->setMeasureBottomPaddingFromLabelBaseline(Z)V

    const/16 v8, 0x13

    invoke-virtual {v2, v8, v1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v8

    invoke-virtual {v0, v8}, Lo71;->setLabelFontScalingEnabled(Z)V

    const/16 v8, 0x14

    invoke-virtual {v2, v8, v12}, Landroid/content/res/TypedArray;->getInteger(II)I

    move-result v8

    invoke-virtual {v0, v8}, Lo71;->setLabelMaxLines(I)V

    const/4 v8, 0x6

    invoke-virtual {v2, v8, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v6

    if-eqz v6, :cond_16

    invoke-virtual {v0, v12}, Lo71;->setItemActiveIndicatorEnabled(Z)V

    sget-object v10, LRv1;->B:[I

    invoke-virtual {v3, v6, v10}, Landroid/content/Context;->obtainStyledAttributes(I[I)Landroid/content/res/TypedArray;

    move-result-object v6

    invoke-virtual {v6, v12, v1}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v10

    invoke-virtual {v0, v10}, Lo71;->setItemActiveIndicatorWidth(I)V

    invoke-virtual {v6, v1, v1}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v8

    invoke-virtual {v0, v8}, Lo71;->setItemActiveIndicatorHeight(I)V

    invoke-virtual {v6, v14, v1}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    move-result v8

    invoke-virtual {v0, v8}, Lo71;->setItemActiveIndicatorMarginHorizontal(I)V

    invoke-virtual {v6, v7}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object v14

    const/4 v1, -0x2

    if-eqz v14, :cond_11

    invoke-static/range {p1 .. p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v12, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_f

    move/from16 v1, p1

    goto :goto_2

    :cond_f
    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v12, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_10

    goto :goto_2

    :cond_10
    invoke-virtual {v6, v7, v1}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v1

    :cond_11
    :goto_2
    invoke-virtual {v0, v1}, Lo71;->setItemActiveIndicatorExpandedWidth(I)V

    invoke-virtual {v6, v15, v10}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v1

    invoke-virtual {v0, v1}, Lo71;->setItemActiveIndicatorExpandedHeight(I)V

    invoke-virtual {v6, v13, v8}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    move-result v1

    invoke-virtual {v0, v1}, Lo71;->setItemActiveIndicatorExpandedMarginHorizontal(I)V

    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const v7, 0x7f0702c2

    invoke-virtual {v1, v7}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v1

    invoke-virtual {v6, v4, v1}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    move-result v4

    invoke-virtual {v6, v9, v1}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    move-result v1

    invoke-virtual {v0}, Landroid/view/View;->getLayoutDirection()I

    move-result v7

    const/4 v8, 0x1

    if-ne v7, v8, :cond_12

    move v7, v1

    :goto_3
    const/4 v9, 0x6

    const/4 v10, 0x0

    goto :goto_4

    :cond_12
    move v7, v4

    goto :goto_3

    :goto_4
    invoke-virtual {v6, v9, v10}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    move-result v9

    invoke-virtual {v0}, Landroid/view/View;->getLayoutDirection()I

    move-result v12

    if-ne v12, v8, :cond_13

    :goto_5
    const/4 v1, 0x3

    goto :goto_6

    :cond_13
    move v4, v1

    goto :goto_5

    :goto_6
    invoke-virtual {v6, v1, v10}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    move-result v1

    iget-object v8, v11, Lh71;->V:Landroid/graphics/Rect;

    iput v7, v8, Landroid/graphics/Rect;->left:I

    iput v9, v8, Landroid/graphics/Rect;->top:I

    iput v4, v8, Landroid/graphics/Rect;->right:I

    iput v1, v8, Landroid/graphics/Rect;->bottom:I

    iget-object v1, v11, Lh71;->g:[Lg71;

    if-eqz v1, :cond_15

    array-length v4, v1

    const/4 v10, 0x0

    :goto_7
    if-ge v10, v4, :cond_15

    aget-object v7, v1, v10

    instance-of v9, v7, Ld71;

    if-eqz v9, :cond_14

    check-cast v7, Ld71;

    invoke-virtual {v7, v8}, Ld71;->setActiveIndicatorExpandedPadding(Landroid/graphics/Rect;)V

    :cond_14
    add-int/lit8 v10, v10, 0x1

    goto :goto_7

    :cond_15
    const/4 v1, 0x2

    invoke-static {v3, v6, v1}, LYI;->k(Landroid/content/Context;Landroid/content/res/TypedArray;I)Landroid/content/res/ColorStateList;

    move-result-object v1

    invoke-virtual {v0, v1}, Lo71;->setItemActiveIndicatorColor(Landroid/content/res/ColorStateList;)V

    const/16 v1, 0xb

    const/4 v10, 0x0

    invoke-virtual {v6, v1, v10}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v1

    invoke-static {v3, v1, v10}, LDS1;->e(Landroid/content/Context;II)LCS1;

    move-result-object v1

    invoke-virtual {v1}, LCS1;->a()LDS1;

    move-result-object v1

    invoke-virtual {v0, v1}, Lo71;->setItemActiveIndicatorShapeAppearance(LDS1;)V

    invoke-virtual {v6}, Landroid/content/res/TypedArray;->recycle()V

    goto :goto_8

    :cond_16
    move v10, v1

    :goto_8
    const/16 v1, 0x17

    invoke-virtual {v2, v1}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v3

    if-eqz v3, :cond_17

    invoke-virtual {v2, v1, v10}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v1

    iget-object v2, v0, Lo71;->c:Lj71;

    const/4 v8, 0x1

    iput-boolean v8, v2, Lj71;->b:Z

    invoke-direct {v0}, Lo71;->getMenuInflater()Landroid/view/MenuInflater;

    move-result-object v3

    iget-object v4, v0, Lo71;->a:Le71;

    invoke-virtual {v3, v1, v4}, Landroid/view/MenuInflater;->inflate(ILandroid/view/Menu;)V

    iput-boolean v10, v2, Lj71;->b:Z

    invoke-virtual {v2, v8}, Lj71;->h(Z)V

    :cond_17
    invoke-virtual {v5}, LpI1;->p()V

    iget-object v1, v0, Lo71;->b:LJp;

    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    iget-object v1, v0, Lo71;->a:Le71;

    new-instance v2, LOw2;

    move-object v3, v0

    check-cast v3, LMp;

    invoke-direct {v2, v3}, LOw2;-><init>(Ljava/lang/Object;)V

    iput-object v2, v1, LpZ0;->e:LnZ0;

    return-void
.end method

.method private getMenuInflater()Landroid/view/MenuInflater;
    .locals 2

    iget-object v0, p0, Lo71;->d:Lt32;

    if-nez v0, :cond_0

    new-instance v0, Lt32;

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-direct {v0, v1}, Lt32;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Lo71;->d:Lt32;

    :cond_0
    iget-object v0, p0, Lo71;->d:Lt32;

    return-object v0
.end method

.method private setMeasureBottomPaddingFromLabelBaseline(Z)V
    .locals 1

    iget-object v0, p0, Lo71;->b:LJp;

    invoke-virtual {v0, p1}, Lh71;->setMeasurePaddingFromLabelBaseline(Z)V

    return-void
.end method


# virtual methods
.method public getActiveIndicatorLabelPadding()I
    .locals 1

    iget-object v0, p0, Lo71;->b:LJp;

    invoke-virtual {v0}, Lh71;->getActiveIndicatorLabelPadding()I

    move-result v0

    return v0
.end method

.method public getCollapsedMaxItemCount()I
    .locals 1

    invoke-virtual {p0}, Lo71;->getMaxItemCount()I

    move-result v0

    return v0
.end method

.method public getHorizontalItemTextAppearanceActive()I
    .locals 1

    iget-object v0, p0, Lo71;->b:LJp;

    invoke-virtual {v0}, Lh71;->getHorizontalItemTextAppearanceActive()I

    move-result v0

    return v0
.end method

.method public getHorizontalItemTextAppearanceInactive()I
    .locals 1

    iget-object v0, p0, Lo71;->b:LJp;

    invoke-virtual {v0}, Lh71;->getHorizontalItemTextAppearanceInactive()I

    move-result v0

    return v0
.end method

.method public getIconLabelHorizontalSpacing()I
    .locals 1

    iget-object v0, p0, Lo71;->b:LJp;

    invoke-virtual {v0}, Lh71;->getIconLabelHorizontalSpacing()I

    move-result v0

    return v0
.end method

.method public getItemActiveIndicatorColor()Landroid/content/res/ColorStateList;
    .locals 1

    iget-object v0, p0, Lo71;->b:LJp;

    invoke-virtual {v0}, Lh71;->getItemActiveIndicatorColor()Landroid/content/res/ColorStateList;

    move-result-object v0

    return-object v0
.end method

.method public getItemActiveIndicatorExpandedHeight()I
    .locals 1

    iget-object v0, p0, Lo71;->b:LJp;

    invoke-virtual {v0}, Lh71;->getItemActiveIndicatorExpandedHeight()I

    move-result v0

    return v0
.end method

.method public getItemActiveIndicatorExpandedMarginHorizontal()I
    .locals 1

    iget-object v0, p0, Lo71;->b:LJp;

    invoke-virtual {v0}, Lh71;->getItemActiveIndicatorExpandedMarginHorizontal()I

    move-result v0

    return v0
.end method

.method public getItemActiveIndicatorExpandedWidth()I
    .locals 1

    iget-object v0, p0, Lo71;->b:LJp;

    invoke-virtual {v0}, Lh71;->getItemActiveIndicatorExpandedWidth()I

    move-result v0

    return v0
.end method

.method public getItemActiveIndicatorHeight()I
    .locals 1

    iget-object v0, p0, Lo71;->b:LJp;

    invoke-virtual {v0}, Lh71;->getItemActiveIndicatorHeight()I

    move-result v0

    return v0
.end method

.method public getItemActiveIndicatorMarginHorizontal()I
    .locals 1

    iget-object v0, p0, Lo71;->b:LJp;

    invoke-virtual {v0}, Lh71;->getItemActiveIndicatorMarginHorizontal()I

    move-result v0

    return v0
.end method

.method public getItemActiveIndicatorShapeAppearance()LDS1;
    .locals 1

    iget-object v0, p0, Lo71;->b:LJp;

    invoke-virtual {v0}, Lh71;->getItemActiveIndicatorShapeAppearance()LDS1;

    move-result-object v0

    return-object v0
.end method

.method public getItemActiveIndicatorWidth()I
    .locals 1

    iget-object v0, p0, Lo71;->b:LJp;

    invoke-virtual {v0}, Lh71;->getItemActiveIndicatorWidth()I

    move-result v0

    return v0
.end method

.method public getItemBackground()Landroid/graphics/drawable/Drawable;
    .locals 1

    iget-object v0, p0, Lo71;->b:LJp;

    invoke-virtual {v0}, Lh71;->getItemBackground()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    return-object v0
.end method

.method public getItemBackgroundResource()I
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    iget-object v0, p0, Lo71;->b:LJp;

    invoke-virtual {v0}, Lh71;->getItemBackgroundRes()I

    move-result v0

    return v0
.end method

.method public getItemGravity()I
    .locals 1

    iget-object v0, p0, Lo71;->b:LJp;

    invoke-virtual {v0}, Lh71;->getItemGravity()I

    move-result v0

    return v0
.end method

.method public getItemIconGravity()I
    .locals 1

    iget-object v0, p0, Lo71;->b:LJp;

    invoke-virtual {v0}, Lh71;->getItemIconGravity()I

    move-result v0

    return v0
.end method

.method public getItemIconSize()I
    .locals 1

    iget-object v0, p0, Lo71;->b:LJp;

    invoke-virtual {v0}, Lh71;->getItemIconSize()I

    move-result v0

    return v0
.end method

.method public getItemIconTintList()Landroid/content/res/ColorStateList;
    .locals 1

    iget-object v0, p0, Lo71;->b:LJp;

    invoke-virtual {v0}, Lh71;->getIconTintList()Landroid/content/res/ColorStateList;

    move-result-object v0

    return-object v0
.end method

.method public getItemPaddingBottom()I
    .locals 1

    iget-object v0, p0, Lo71;->b:LJp;

    invoke-virtual {v0}, Lh71;->getItemPaddingBottom()I

    move-result v0

    return v0
.end method

.method public getItemPaddingTop()I
    .locals 1

    iget-object v0, p0, Lo71;->b:LJp;

    invoke-virtual {v0}, Lh71;->getItemPaddingTop()I

    move-result v0

    return v0
.end method

.method public getItemRippleColor()Landroid/content/res/ColorStateList;
    .locals 1

    iget-object v0, p0, Lo71;->b:LJp;

    invoke-virtual {v0}, Lh71;->getItemRippleColor()Landroid/content/res/ColorStateList;

    move-result-object v0

    return-object v0
.end method

.method public getItemTextAppearanceActive()I
    .locals 1

    iget-object v0, p0, Lo71;->b:LJp;

    invoke-virtual {v0}, Lh71;->getItemTextAppearanceActive()I

    move-result v0

    return v0
.end method

.method public getItemTextAppearanceInactive()I
    .locals 1

    iget-object v0, p0, Lo71;->b:LJp;

    invoke-virtual {v0}, Lh71;->getItemTextAppearanceInactive()I

    move-result v0

    return v0
.end method

.method public getItemTextColor()Landroid/content/res/ColorStateList;
    .locals 1

    iget-object v0, p0, Lo71;->b:LJp;

    invoke-virtual {v0}, Lh71;->getItemTextColor()Landroid/content/res/ColorStateList;

    move-result-object v0

    return-object v0
.end method

.method public getLabelVisibilityMode()I
    .locals 1

    iget-object v0, p0, Lo71;->b:LJp;

    invoke-virtual {v0}, Lh71;->getLabelVisibilityMode()I

    move-result v0

    return v0
.end method

.method public abstract getMaxItemCount()I
.end method

.method public getMenu()Landroid/view/Menu;
    .locals 1

    iget-object v0, p0, Lo71;->a:Le71;

    return-object v0
.end method

.method public getMenuView()LLZ0;
    .locals 1

    iget-object v0, p0, Lo71;->b:LJp;

    return-object v0
.end method

.method public getMenuViewGroup()Landroid/view/ViewGroup;
    .locals 1

    iget-object v0, p0, Lo71;->b:LJp;

    return-object v0
.end method

.method public getPresenter()Lj71;
    .locals 1

    iget-object v0, p0, Lo71;->c:Lj71;

    return-object v0
.end method

.method public getScaleLabelTextWithFont()Z
    .locals 1

    iget-object v0, p0, Lo71;->b:LJp;

    invoke-virtual {v0}, Lh71;->getScaleLabelTextWithFont()Z

    move-result v0

    return v0
.end method

.method public getSelectedItemId()I
    .locals 1

    iget-object v0, p0, Lo71;->b:LJp;

    invoke-virtual {v0}, Lh71;->getSelectedItemId()I

    move-result v0

    return v0
.end method

.method public final onAttachedToWindow()V
    .locals 2

    invoke-super {p0}, Landroid/view/View;->onAttachedToWindow()V

    invoke-virtual {p0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    instance-of v1, v0, LRW0;

    if-eqz v1, :cond_0

    check-cast v0, LRW0;

    invoke-static {p0, v0}, LZI;->P(Landroid/view/View;LRW0;)V

    :cond_0
    return-void
.end method

.method public final onRestoreInstanceState(Landroid/os/Parcelable;)V
    .locals 4

    instance-of v0, p1, Ln71;

    if-nez v0, :cond_0

    invoke-super {p0, p1}, Landroid/view/View;->onRestoreInstanceState(Landroid/os/Parcelable;)V

    return-void

    :cond_0
    check-cast p1, Ln71;

    iget-object v0, p1, Lu;->a:Landroid/os/Parcelable;

    invoke-super {p0, v0}, Landroid/view/View;->onRestoreInstanceState(Landroid/os/Parcelable;)V

    iget-object p1, p1, Ln71;->c:Landroid/os/Bundle;

    iget-object v0, p0, Lo71;->a:Le71;

    iget-object v0, v0, LpZ0;->u:Ljava/util/concurrent/CopyOnWriteArrayList;

    const-string v1, "android:menu:presenters"

    invoke-virtual {p1, v1}, Landroid/os/Bundle;->getSparseParcelableArray(Ljava/lang/String;)Landroid/util/SparseArray;

    move-result-object p1

    if-eqz p1, :cond_4

    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_2
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_4

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/ref/WeakReference;

    invoke-virtual {v2}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LIZ0;

    if-nez v3, :cond_3

    invoke-virtual {v0, v2}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_3
    invoke-interface {v3}, LIZ0;->getId()I

    move-result v2

    if-lez v2, :cond_2

    invoke-virtual {p1, v2}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/os/Parcelable;

    if-eqz v2, :cond_2

    invoke-interface {v3, v2}, LIZ0;->e(Landroid/os/Parcelable;)V

    goto :goto_0

    :cond_4
    :goto_1
    return-void
.end method

.method public final onSaveInstanceState()Landroid/os/Parcelable;
    .locals 7

    invoke-super {p0}, Landroid/view/View;->onSaveInstanceState()Landroid/os/Parcelable;

    move-result-object v0

    new-instance v1, Ln71;

    invoke-direct {v1, v0}, Lu;-><init>(Landroid/os/Parcelable;)V

    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    iput-object v0, v1, Ln71;->c:Landroid/os/Bundle;

    iget-object v2, p0, Lo71;->a:Le71;

    iget-object v2, v2, LpZ0;->u:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v2}, Ljava/util/concurrent/CopyOnWriteArrayList;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_0

    return-object v1

    :cond_0
    new-instance v3, Landroid/util/SparseArray;

    invoke-direct {v3}, Landroid/util/SparseArray;-><init>()V

    invoke-virtual {v2}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_1
    :goto_0
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_3

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/ref/WeakReference;

    invoke-virtual {v5}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LIZ0;

    if-nez v6, :cond_2

    invoke-virtual {v2, v5}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_2
    invoke-interface {v6}, LIZ0;->getId()I

    move-result v5

    if-lez v5, :cond_1

    invoke-interface {v6}, LIZ0;->g()Landroid/os/Parcelable;

    move-result-object v6

    if-eqz v6, :cond_1

    invoke-virtual {v3, v5, v6}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    goto :goto_0

    :cond_3
    const-string v2, "android:menu:presenters"

    invoke-virtual {v0, v2, v3}, Landroid/os/Bundle;->putSparseParcelableArray(Ljava/lang/String;Landroid/util/SparseArray;)V

    return-object v1
.end method

.method public setActiveIndicatorLabelPadding(I)V
    .locals 1

    iget-object v0, p0, Lo71;->b:LJp;

    invoke-virtual {v0, p1}, Lh71;->setActiveIndicatorLabelPadding(I)V

    return-void
.end method

.method public setElevation(F)V
    .locals 2

    invoke-super {p0, p1}, Landroid/view/View;->setElevation(F)V

    invoke-virtual {p0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    instance-of v1, v0, LRW0;

    if-eqz v1, :cond_0

    check-cast v0, LRW0;

    invoke-virtual {v0, p1}, LRW0;->p(F)V

    :cond_0
    return-void
.end method

.method public setHorizontalItemTextAppearanceActive(I)V
    .locals 1

    iget-object v0, p0, Lo71;->b:LJp;

    invoke-virtual {v0, p1}, Lh71;->setHorizontalItemTextAppearanceActive(I)V

    return-void
.end method

.method public setHorizontalItemTextAppearanceInactive(I)V
    .locals 1

    iget-object v0, p0, Lo71;->b:LJp;

    invoke-virtual {v0, p1}, Lh71;->setHorizontalItemTextAppearanceInactive(I)V

    return-void
.end method

.method public setIconLabelHorizontalSpacing(I)V
    .locals 1

    iget-object v0, p0, Lo71;->b:LJp;

    invoke-virtual {v0, p1}, Lh71;->setIconLabelHorizontalSpacing(I)V

    return-void
.end method

.method public setItemActiveIndicatorColor(Landroid/content/res/ColorStateList;)V
    .locals 1

    iget-object v0, p0, Lo71;->b:LJp;

    invoke-virtual {v0, p1}, Lh71;->setItemActiveIndicatorColor(Landroid/content/res/ColorStateList;)V

    return-void
.end method

.method public setItemActiveIndicatorEnabled(Z)V
    .locals 1

    iget-object v0, p0, Lo71;->b:LJp;

    invoke-virtual {v0, p1}, Lh71;->setItemActiveIndicatorEnabled(Z)V

    return-void
.end method

.method public setItemActiveIndicatorExpandedHeight(I)V
    .locals 1

    iget-object v0, p0, Lo71;->b:LJp;

    invoke-virtual {v0, p1}, Lh71;->setItemActiveIndicatorExpandedHeight(I)V

    return-void
.end method

.method public setItemActiveIndicatorExpandedMarginHorizontal(I)V
    .locals 1

    iget-object v0, p0, Lo71;->b:LJp;

    invoke-virtual {v0, p1}, Lh71;->setItemActiveIndicatorExpandedMarginHorizontal(I)V

    return-void
.end method

.method public setItemActiveIndicatorExpandedWidth(I)V
    .locals 1

    iget-object v0, p0, Lo71;->b:LJp;

    invoke-virtual {v0, p1}, Lh71;->setItemActiveIndicatorExpandedWidth(I)V

    return-void
.end method

.method public setItemActiveIndicatorHeight(I)V
    .locals 1

    iget-object v0, p0, Lo71;->b:LJp;

    invoke-virtual {v0, p1}, Lh71;->setItemActiveIndicatorHeight(I)V

    return-void
.end method

.method public setItemActiveIndicatorMarginHorizontal(I)V
    .locals 1

    iget-object v0, p0, Lo71;->b:LJp;

    invoke-virtual {v0, p1}, Lh71;->setItemActiveIndicatorMarginHorizontal(I)V

    return-void
.end method

.method public setItemActiveIndicatorShapeAppearance(LDS1;)V
    .locals 1

    iget-object v0, p0, Lo71;->b:LJp;

    invoke-virtual {v0, p1}, Lh71;->setItemActiveIndicatorShapeAppearance(LDS1;)V

    return-void
.end method

.method public setItemActiveIndicatorWidth(I)V
    .locals 1

    iget-object v0, p0, Lo71;->b:LJp;

    invoke-virtual {v0, p1}, Lh71;->setItemActiveIndicatorWidth(I)V

    return-void
.end method

.method public setItemBackground(Landroid/graphics/drawable/Drawable;)V
    .locals 1

    iget-object v0, p0, Lo71;->b:LJp;

    invoke-virtual {v0, p1}, Lh71;->setItemBackground(Landroid/graphics/drawable/Drawable;)V

    return-void
.end method

.method public setItemBackgroundResource(I)V
    .locals 1

    iget-object v0, p0, Lo71;->b:LJp;

    invoke-virtual {v0, p1}, Lh71;->setItemBackgroundRes(I)V

    return-void
.end method

.method public setItemGravity(I)V
    .locals 2

    iget-object v0, p0, Lo71;->b:LJp;

    invoke-virtual {v0}, Lh71;->getItemGravity()I

    move-result v1

    if-eq v1, p1, :cond_0

    invoke-virtual {v0, p1}, Lh71;->setItemGravity(I)V

    iget-object p1, p0, Lo71;->c:Lj71;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Lj71;->h(Z)V

    :cond_0
    return-void
.end method

.method public setItemIconGravity(I)V
    .locals 2

    iget-object v0, p0, Lo71;->b:LJp;

    invoke-virtual {v0}, Lh71;->getItemIconGravity()I

    move-result v1

    if-eq v1, p1, :cond_0

    invoke-virtual {v0, p1}, Lh71;->setItemIconGravity(I)V

    iget-object p1, p0, Lo71;->c:Lj71;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Lj71;->h(Z)V

    :cond_0
    return-void
.end method

.method public setItemIconSize(I)V
    .locals 1

    iget-object v0, p0, Lo71;->b:LJp;

    invoke-virtual {v0, p1}, Lh71;->setItemIconSize(I)V

    return-void
.end method

.method public setItemIconSizeRes(I)V
    .locals 1

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0, p1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result p1

    invoke-virtual {p0, p1}, Lo71;->setItemIconSize(I)V

    return-void
.end method

.method public setItemIconTintList(Landroid/content/res/ColorStateList;)V
    .locals 1

    iget-object v0, p0, Lo71;->b:LJp;

    invoke-virtual {v0, p1}, Lh71;->setIconTintList(Landroid/content/res/ColorStateList;)V

    return-void
.end method

.method public setItemPaddingBottom(I)V
    .locals 1

    iget-object v0, p0, Lo71;->b:LJp;

    invoke-virtual {v0, p1}, Lh71;->setItemPaddingBottom(I)V

    return-void
.end method

.method public setItemPaddingTop(I)V
    .locals 1

    iget-object v0, p0, Lo71;->b:LJp;

    invoke-virtual {v0, p1}, Lh71;->setItemPaddingTop(I)V

    return-void
.end method

.method public setItemRippleColor(Landroid/content/res/ColorStateList;)V
    .locals 1

    iget-object v0, p0, Lo71;->b:LJp;

    invoke-virtual {v0, p1}, Lh71;->setItemRippleColor(Landroid/content/res/ColorStateList;)V

    return-void
.end method

.method public setItemTextAppearanceActive(I)V
    .locals 1

    iget-object v0, p0, Lo71;->b:LJp;

    invoke-virtual {v0, p1}, Lh71;->setItemTextAppearanceActive(I)V

    return-void
.end method

.method public setItemTextAppearanceActiveBoldEnabled(Z)V
    .locals 1

    iget-object v0, p0, Lo71;->b:LJp;

    invoke-virtual {v0, p1}, Lh71;->setItemTextAppearanceActiveBoldEnabled(Z)V

    return-void
.end method

.method public setItemTextAppearanceInactive(I)V
    .locals 1

    iget-object v0, p0, Lo71;->b:LJp;

    invoke-virtual {v0, p1}, Lh71;->setItemTextAppearanceInactive(I)V

    return-void
.end method

.method public setItemTextColor(Landroid/content/res/ColorStateList;)V
    .locals 1

    iget-object v0, p0, Lo71;->b:LJp;

    invoke-virtual {v0, p1}, Lh71;->setItemTextColor(Landroid/content/res/ColorStateList;)V

    return-void
.end method

.method public setLabelFontScalingEnabled(Z)V
    .locals 1

    iget-object v0, p0, Lo71;->b:LJp;

    invoke-virtual {v0, p1}, Lh71;->setLabelFontScalingEnabled(Z)V

    return-void
.end method

.method public setLabelMaxLines(I)V
    .locals 1

    iget-object v0, p0, Lo71;->b:LJp;

    invoke-virtual {v0, p1}, Lh71;->setLabelMaxLines(I)V

    return-void
.end method

.method public setLabelVisibilityMode(I)V
    .locals 2

    iget-object v0, p0, Lo71;->b:LJp;

    invoke-virtual {v0}, Lh71;->getLabelVisibilityMode()I

    move-result v1

    if-eq v1, p1, :cond_0

    invoke-virtual {v0, p1}, Lh71;->setLabelVisibilityMode(I)V

    iget-object p1, p0, Lo71;->c:Lj71;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Lj71;->h(Z)V

    :cond_0
    return-void
.end method

.method public setOnItemReselectedListener(Ll71;)V
    .locals 0

    return-void
.end method

.method public setOnItemSelectedListener(Lm71;)V
    .locals 0

    iput-object p1, p0, Lo71;->e:Lm71;

    return-void
.end method

.method public setSelectedItemId(I)V
    .locals 3

    iget-object v0, p0, Lo71;->a:Le71;

    invoke-virtual {v0, p1}, LpZ0;->findItem(I)Landroid/view/MenuItem;

    move-result-object p1

    if-eqz p1, :cond_1

    iget-object v1, p0, Lo71;->c:Lj71;

    const/4 v2, 0x0

    invoke-virtual {v0, p1, v1, v2}, LpZ0;->q(Landroid/view/MenuItem;LIZ0;I)Z

    move-result v0

    invoke-interface {p1}, Landroid/view/MenuItem;->isCheckable()Z

    move-result v1

    if-eqz v1, :cond_1

    if-eqz v0, :cond_0

    invoke-interface {p1}, Landroid/view/MenuItem;->isChecked()Z

    move-result v0

    if-eqz v0, :cond_1

    :cond_0
    iget-object v0, p0, Lo71;->b:LJp;

    invoke-virtual {v0, p1}, Lh71;->setCheckedItem(Landroid/view/MenuItem;)V

    :cond_1
    return-void
.end method
