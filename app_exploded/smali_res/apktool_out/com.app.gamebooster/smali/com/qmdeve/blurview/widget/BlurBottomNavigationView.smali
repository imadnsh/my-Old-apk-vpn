.class public Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;
.super Lcom/qmdeve/blurview/base/BaseBlurView;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/qmdeve/blurview/widget/BlurBottomNavigationView$OnTabSelectedListener;
    }
.end annotation


# instance fields
.field private mCurrentSelected:I

.field private final mFixedHeightPx:I

.field private mIconSize:F

.field public mIsObscuredByNavigationBar:Z

.field private mMenuItems:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/qmdeve/blurview/util/MenuUtils$MenuItem;",
            ">;"
        }
    .end annotation
.end field

.field private mMenuResId:I

.field public mNavigationBarHeight:I

.field private mOnTabSelectedListener:Lcom/qmdeve/blurview/widget/BlurBottomNavigationView$OnTabSelectedListener;

.field private mSelectedColor:I

.field private final mTabViewManager:Lcom/qmdeve/blurview/TabViewManager;

.field private mTabViews:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/qmdeve/blurview/TabView;",
            ">;"
        }
    .end annotation
.end field

.field private mTextBold:Z

.field private mTextSize:F

.field private mUnselectedColor:I

.field private mViewPager:LHo2;

.field private mViewPager2:LGo2;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1, p2}, Lcom/qmdeve/blurview/base/BaseBlurView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const/4 p1, 0x0

    .line 3
    iput p1, p0, Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;->mCurrentSelected:I

    .line 4
    iput p1, p0, Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;->mNavigationBarHeight:I

    .line 5
    iput-boolean p1, p0, Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;->mIsObscuredByNavigationBar:Z

    .line 6
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    const/high16 p2, 0x42700000    # 60.0f

    invoke-static {p1, p2}, Lcom/qmdeve/blurview/util/Utils;->dp2px(Landroid/content/res/Resources;F)F

    move-result p1

    float-to-int p1, p1

    iput p1, p0, Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;->mFixedHeightPx:I

    .line 7
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;->mTabViews:Ljava/util/List;

    .line 8
    new-instance p1, Lcom/qmdeve/blurview/TabViewManager;

    invoke-direct {p1, p0}, Lcom/qmdeve/blurview/TabViewManager;-><init>(Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;)V

    iput-object p1, p0, Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;->mTabViewManager:Lcom/qmdeve/blurview/TabViewManager;

    return-void
.end method

.method private static checkObscuredByNavigationBar(Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;)V
    .locals 4

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1e

    const/4 v2, 0x1

    const/4 v3, 0x0

    if-lt v0, v1, :cond_1

    invoke-virtual {p0}, Landroid/view/View;->getRootWindowInsets()Landroid/view/WindowInsets;

    move-result-object v0

    if-eqz v0, :cond_3

    invoke-static {}, Lwt2;->q()I

    move-result v1

    invoke-static {v0, v1}, Lwt2;->d(Landroid/view/WindowInsets;I)Landroid/graphics/Insets;

    move-result-object v0

    invoke-static {v0}, LxD;->D(Landroid/graphics/Insets;)I

    move-result v0

    if-lez v0, :cond_0

    goto :goto_0

    :cond_0
    move v2, v3

    :goto_0
    iput v0, p0, Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;->mNavigationBarHeight:I

    goto :goto_2

    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->getRootWindowInsets()Landroid/view/WindowInsets;

    move-result-object v0

    if-eqz v0, :cond_3

    invoke-virtual {v0}, Landroid/view/WindowInsets;->getSystemWindowInsetBottom()I

    move-result v0

    if-lez v0, :cond_2

    goto :goto_1

    :cond_2
    move v2, v3

    :goto_1
    iput v0, p0, Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;->mNavigationBarHeight:I

    :goto_2
    move v3, v2

    :cond_3
    iput-boolean v3, p0, Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;->mIsObscuredByNavigationBar:Z

    if-eqz v3, :cond_4

    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    :cond_4
    return-void
.end method

.method private initMenu()V
    .locals 6

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    iget v1, p0, Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;->mMenuResId:I

    invoke-static {v0, v1}, Lcom/qmdeve/blurview/util/MenuUtils;->parseMenu(Landroid/content/Context;I)Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;->mMenuItems:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;->mTabViews:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->clear()V

    const/4 v0, 0x0

    move v1, v0

    :goto_0
    iget-object v2, p0, Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;->mMenuItems:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v2

    if-ge v1, v2, :cond_1

    new-instance v2, Lcom/qmdeve/blurview/TabView;

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v3

    iget-object v4, p0, Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;->mMenuItems:Ljava/util/List;

    invoke-interface {v4, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/qmdeve/blurview/util/MenuUtils$MenuItem;

    iget v5, p0, Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;->mIconSize:F

    invoke-direct {v2, v3, v4, v1, v5}, Lcom/qmdeve/blurview/TabView;-><init>(Landroid/content/Context;Lcom/qmdeve/blurview/util/MenuUtils$MenuItem;IF)V

    iget-object v3, p0, Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;->mTabViews:Ljava/util/List;

    invoke-interface {v3, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_1
    invoke-virtual {p0, v0}, Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;->setSelectedTab(I)V

    return-void
.end method

.method private initMenuIfNeeded()V
    .locals 1

    iget v0, p0, Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;->mMenuResId:I

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;->mMenuItems:Ljava/util/List;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_1

    :cond_0
    invoke-direct {p0}, Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;->initMenu()V

    :cond_1
    return-void
.end method

.method private setInitialSelectedTab(Ljava/lang/Object;)V
    .locals 1

    instance-of v0, p1, LGo2;

    if-eqz v0, :cond_0

    check-cast p1, LGo2;

    invoke-virtual {p1}, LGo2;->getAdapter()Landroidx/recyclerview/widget/j;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {p1}, LGo2;->getCurrentItem()I

    move-result v0

    invoke-virtual {p1}, LGo2;->getAdapter()Landroidx/recyclerview/widget/j;

    move-result-object p1

    invoke-virtual {p1}, Landroidx/recyclerview/widget/j;->getItemCount()I

    move-result p1

    goto :goto_0

    :cond_0
    const/4 v0, -0x1

    const/4 p1, 0x0

    :goto_0
    if-ltz v0, :cond_1

    if-lez p1, :cond_1

    invoke-virtual {p0, v0}, Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;->setSelectedTab(I)V

    :cond_1
    return-void
.end method

.method private setViewPager1Listener(LHo2;)V
    .locals 0

    new-instance p1, Lcom/qmdeve/blurview/widget/BlurBottomNavigationView$1;

    invoke-direct {p1, p0}, Lcom/qmdeve/blurview/widget/BlurBottomNavigationView$1;-><init>(Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;)V

    const/4 p1, 0x0

    throw p1
.end method

.method private setViewPager2Listener(LGo2;)V
    .locals 1

    new-instance v0, Lcom/qmdeve/blurview/widget/BlurBottomNavigationView$2;

    invoke-direct {v0, p0}, Lcom/qmdeve/blurview/widget/BlurBottomNavigationView$2;-><init>(Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;)V

    iget-object p1, p1, LGo2;->c:Lyo2;

    iget-object p1, p1, Lyo2;->b:Ljava/lang/Object;

    check-cast p1, Ljava/util/ArrayList;

    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void
.end method


# virtual methods
.method public bind(Ljava/lang/Object;)V
    .locals 1

    instance-of v0, p1, LGo2;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, LGo2;

    iput-object v0, p0, Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;->mViewPager2:LGo2;

    invoke-direct {p0, v0}, Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;->setViewPager2Listener(LGo2;)V

    invoke-direct {p0, p1}, Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;->setInitialSelectedTab(Ljava/lang/Object;)V

    return-void

    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "Parameter must be instance of ViewPager or ViewPager2"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public getCurrentSelected()I
    .locals 1

    iget v0, p0, Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;->mCurrentSelected:I

    return v0
.end method

.method public getSelectedColor()I
    .locals 1

    iget v0, p0, Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;->mSelectedColor:I

    return v0
.end method

.method public getTextSize()F
    .locals 1

    iget v0, p0, Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;->mTextSize:F

    return v0
.end method

.method public getUnselectedColor()I
    .locals 1

    iget v0, p0, Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;->mUnselectedColor:I

    return v0
.end method

.method public initAttributes(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 4

    sget-object v0, Lcom/qmdeve/blurview/bottomnavigation/R$styleable;->BlurBottomNavigationView:[I

    invoke-virtual {p1, p2, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object p1

    sget p2, Lcom/qmdeve/blurview/bottomnavigation/R$styleable;->BlurBottomNavigationView_navBlurRadius:I

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const/high16 v1, 0x41c80000    # 25.0f

    invoke-static {v0, v1}, Lcom/qmdeve/blurview/util/Utils;->dp2px(Landroid/content/res/Resources;F)F

    move-result v0

    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result p2

    iput p2, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mBlurRadius:F

    const/4 p2, 0x0

    iput p2, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mCornerRadius:F

    sget p2, Lcom/qmdeve/blurview/bottomnavigation/R$styleable;->BlurBottomNavigationView_navOverlayColor:I

    const v0, -0x55000001

    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result p2

    iput p2, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mOverlayColor:I

    sget p2, Lcom/qmdeve/blurview/bottomnavigation/R$styleable;->BlurBottomNavigationView_menu:I

    const/4 v0, 0x0

    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p2

    iput p2, p0, Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;->mMenuResId:I

    sget p2, Lcom/qmdeve/blurview/bottomnavigation/R$styleable;->BlurBottomNavigationView_navSelectedColor:I

    const v1, -0xffff01

    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result p2

    iput p2, p0, Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;->mSelectedColor:I

    sget p2, Lcom/qmdeve/blurview/bottomnavigation/R$styleable;->BlurBottomNavigationView_navUnselectedColor:I

    const v1, -0x777778

    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result p2

    iput p2, p0, Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;->mUnselectedColor:I

    sget p2, Lcom/qmdeve/blurview/bottomnavigation/R$styleable;->BlurBottomNavigationView_item_iconSize:I

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v1

    const/4 v2, 0x1

    const/high16 v3, 0x41c00000    # 24.0f

    invoke-static {v2, v3, v1}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    move-result v1

    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result p2

    iput p2, p0, Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;->mIconSize:F

    sget p2, Lcom/qmdeve/blurview/bottomnavigation/R$styleable;->BlurBottomNavigationView_item_textSize:I

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v1

    const/high16 v3, 0x41400000    # 12.0f

    invoke-static {v2, v3, v1}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    move-result v1

    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result p2

    iput p2, p0, Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;->mTextSize:F

    sget p2, Lcom/qmdeve/blurview/bottomnavigation/R$styleable;->BlurBottomNavigationView_item_textBold:I

    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p2

    iput-boolean p2, p0, Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;->mTextBold:Z

    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    return-void
.end method

.method public isTextBold()Z
    .locals 1

    iget-boolean v0, p0, Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;->mTextBold:Z

    return v0
.end method

.method public onApplyWindowInsets(Landroid/view/WindowInsets;)Landroid/view/WindowInsets;
    .locals 2

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1e

    if-lt v0, v1, :cond_0

    invoke-static {}, Lwt2;->q()I

    move-result v0

    invoke-static {p1, v0}, Lwt2;->d(Landroid/view/WindowInsets;I)Landroid/graphics/Insets;

    move-result-object v0

    invoke-static {v0}, LxD;->D(Landroid/graphics/Insets;)I

    move-result v0

    iput v0, p0, Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;->mNavigationBarHeight:I

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, Landroid/view/WindowInsets;->getSystemWindowInsetBottom()I

    move-result v0

    iput v0, p0, Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;->mNavigationBarHeight:I

    :goto_0
    iget v0, p0, Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;->mNavigationBarHeight:I

    if-lez v0, :cond_1

    const/4 v0, 0x1

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    :goto_1
    iput-boolean v0, p0, Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;->mIsObscuredByNavigationBar:Z

    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    invoke-super {p0, p1}, Landroid/view/View;->onApplyWindowInsets(Landroid/view/WindowInsets;)Landroid/view/WindowInsets;

    move-result-object p1

    return-object p1
.end method

.method public onDraw(Landroid/graphics/Canvas;)V
    .locals 4

    invoke-direct {p0}, Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;->initMenuIfNeeded()V

    invoke-virtual {p0, p1}, Lcom/qmdeve/blurview/base/BaseBlurView;->drawBlurredBitmap(Landroid/graphics/Canvas;)V

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;->mTabViews:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;->mTabViewManager:Lcom/qmdeve/blurview/TabViewManager;

    iget-object v1, p0, Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;->mTabViews:Ljava/util/List;

    iget v2, p0, Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;->mCurrentSelected:I

    iget v3, p0, Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;->mFixedHeightPx:I

    invoke-virtual {v0, p1, v1, v2, v3}, Lcom/qmdeve/blurview/TabViewManager;->drawTabs(Landroid/graphics/Canvas;Ljava/util/List;II)V

    return-void

    :cond_0
    invoke-virtual {p0, p1}, Lcom/qmdeve/blurview/base/BaseBlurView;->drawPreviewBackground(Landroid/graphics/Canvas;)V

    return-void
.end method

.method public onMeasure(II)V
    .locals 4

    iget v0, p0, Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;->mFixedHeightPx:I

    iget v1, p0, Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;->mNavigationBarHeight:I

    add-int/2addr v0, v1

    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getMode(I)I

    move-result v1

    const/high16 v2, -0x80000000

    const/high16 v3, 0x40000000    # 2.0f

    if-eq v1, v2, :cond_1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getSize(I)I

    move-result p2

    iget v0, p0, Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;->mNavigationBarHeight:I

    add-int/2addr p2, v0

    invoke-static {p2, v3}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result p2

    goto :goto_1

    :cond_1
    :goto_0
    invoke-static {v0, v3}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result p2

    :goto_1
    invoke-super {p0, p1, p2}, Landroid/view/View;->onMeasure(II)V

    return-void
.end method

.method public onSizeChanged(IIII)V
    .locals 0

    invoke-super {p0, p1, p2, p3, p4}, Landroid/view/View;->onSizeChanged(IIII)V

    invoke-direct {p0}, Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;->initMenuIfNeeded()V

    invoke-static {p0}, Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;->checkObscuredByNavigationBar(Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;)V

    return-void
.end method

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 3

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;->mTabViewManager:Lcom/qmdeve/blurview/TabViewManager;

    iget-object v1, p0, Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;->mTabViews:Ljava/util/List;

    iget v2, p0, Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;->mFixedHeightPx:I

    invoke-virtual {v0, p1, v1, v2}, Lcom/qmdeve/blurview/TabViewManager;->handleTouchEvent(Landroid/view/MotionEvent;Ljava/util/List;I)Z

    move-result p1

    return p1
.end method

.method public release()V
    .locals 1

    invoke-super {p0}, Lcom/qmdeve/blurview/base/BaseBlurView;->release()V

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;->mTabViews:Ljava/util/List;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Ljava/util/List;->clear()V

    :cond_0
    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;->mMenuItems:Ljava/util/List;

    if-eqz v0, :cond_1

    invoke-interface {v0}, Ljava/util/List;->clear()V

    :cond_1
    return-void
.end method

.method public setIconSize(F)V
    .locals 0

    iput p1, p0, Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;->mIconSize:F

    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    return-void
.end method

.method public setMenu(I)V
    .locals 0

    iput p1, p0, Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;->mMenuResId:I

    invoke-direct {p0}, Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;->initMenu()V

    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    return-void
.end method

.method public setOnTabSelectedListener(Lcom/qmdeve/blurview/widget/BlurBottomNavigationView$OnTabSelectedListener;)V
    .locals 0

    iput-object p1, p0, Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;->mOnTabSelectedListener:Lcom/qmdeve/blurview/widget/BlurBottomNavigationView$OnTabSelectedListener;

    return-void
.end method

.method public setSelectedColor(I)V
    .locals 0

    iput p1, p0, Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;->mSelectedColor:I

    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    return-void
.end method

.method public setSelectedTab(I)V
    .locals 3

    if-ltz p1, :cond_3

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;->mTabViews:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    if-ge p1, v0, :cond_3

    iget v0, p0, Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;->mCurrentSelected:I

    if-ne p1, v0, :cond_0

    goto :goto_0

    :cond_0
    iput p1, p0, Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;->mCurrentSelected:I

    iget-object v1, p0, Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;->mViewPager2:LGo2;

    if-eqz v1, :cond_1

    const/4 v2, 0x1

    invoke-virtual {v1, p1, v2}, LGo2;->b(IZ)V

    :cond_1
    iget-object v1, p0, Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;->mOnTabSelectedListener:Lcom/qmdeve/blurview/widget/BlurBottomNavigationView$OnTabSelectedListener;

    if-eqz v1, :cond_2

    invoke-interface {v1, p1, v0}, Lcom/qmdeve/blurview/widget/BlurBottomNavigationView$OnTabSelectedListener;->onTabSelected(II)V

    :cond_2
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    :cond_3
    :goto_0
    return-void
.end method

.method public setTextBold(Z)V
    .locals 0

    iput-boolean p1, p0, Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;->mTextBold:Z

    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    return-void
.end method

.method public setTextSize(F)V
    .locals 0

    iput p1, p0, Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;->mTextSize:F

    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    return-void
.end method

.method public setUnselectedColor(I)V
    .locals 0

    iput p1, p0, Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;->mUnselectedColor:I

    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    return-void
.end method
