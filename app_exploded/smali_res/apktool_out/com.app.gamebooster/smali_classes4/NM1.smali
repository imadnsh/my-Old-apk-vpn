.class public final LNM1;
.super LTC1;
.source "SourceFile"


# instance fields
.field public final a:Lcom/facebook/react/bridge/ReactContext;

.field public b:I

.field public c:Z

.field public d:F

.field public e:I

.field public f:Z

.field public final g:LIT1;


# direct methods
.method public constructor <init>(LS92;)V
    .locals 2

    const-string v0, "reactContext"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p1}, LTC1;-><init>(Landroid/content/Context;)V

    iput-object p1, p0, LNM1;->a:Lcom/facebook/react/bridge/ReactContext;

    new-instance v0, Lrb;

    invoke-direct {v0, p0}, Lrb;-><init>(LNM1;)V

    iget-object p1, p1, LS92;->a:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-virtual {p1}, Lcom/facebook/react/bridge/ReactContext;->getCurrentActivity()Landroid/app/Activity;

    move-result-object p1

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object p1

    const-string v1, "getDecorView(...)"

    invoke-static {p1, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p1, v0}, Lxn2;->s(Landroid/view/View;Lnt2;)V

    new-instance p1, LIT1;

    const/4 v0, 0x2

    invoke-direct {p1, p0, v0}, LIT1;-><init>(Ljava/lang/Object;I)V

    iput-object p1, p0, LNM1;->g:LIT1;

    return-void

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "[RNScreens] Context detached from activity while creating ScreenFooter"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method private final getHasReceivedInitialLayoutFromParent()Z
    .locals 1

    iget v0, p0, LNM1;->b:I

    if-lez v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method private final getReactHeight()I
    .locals 1

    invoke-virtual {p0}, Landroid/view/View;->getMeasuredHeight()I

    move-result v0

    return v0
.end method

.method private final getReactWidth()I
    .locals 1

    invoke-virtual {p0}, Landroid/view/View;->getMeasuredWidth()I

    move-result v0

    return v0
.end method

.method private final getScreenParent()LDM1;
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

.method private final getSheetBehavior()Lcom/google/android/material/bottomsheet/BottomSheetBehavior;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/android/material/bottomsheet/BottomSheetBehavior<",
            "LDM1;",
            ">;"
        }
    .end annotation

    invoke-direct {p0}, LNM1;->getScreenParent()LDM1;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, LDM1;->getSheetBehavior()Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    move-result-object v0

    return-object v0

    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Required value was null."

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static final synthetic i(LNM1;)I
    .locals 0

    invoke-direct {p0}, LNM1;->getReactHeight()I

    move-result p0

    return p0
.end method

.method public static final k(LNM1;F)I
    .locals 2

    invoke-direct {p0}, LNM1;->getScreenParent()LDM1;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/view/View;->getTop()I

    move-result p0

    return p0

    :cond_0
    const/4 v0, 0x4

    invoke-virtual {p0, v0}, LNM1;->o(I)I

    move-result v0

    int-to-float v0, v0

    const/4 v1, 0x3

    invoke-virtual {p0, v1}, LNM1;->o(I)I

    move-result p0

    int-to-float p0, p0

    const/high16 v1, 0x3f800000    # 1.0f

    sub-float/2addr v1, p1

    mul-float/2addr v1, v0

    mul-float/2addr p1, p0

    add-float/2addr p1, v1

    float-to-int p0, p1

    return p0
.end method


# virtual methods
.method public final getReactContext()Lcom/facebook/react/bridge/ReactContext;
    .locals 1

    iget-object v0, p0, LNM1;->a:Lcom/facebook/react/bridge/ReactContext;

    return-object v0
.end method

.method public final l(IIII)V
    .locals 0

    sub-int/2addr p1, p2

    sub-int/2addr p1, p3

    const/4 p2, 0x0

    invoke-static {p4, p2}, Ljava/lang/Math;->max(II)I

    move-result p3

    sub-int/2addr p1, p3

    invoke-direct {p0}, LNM1;->getReactHeight()I

    move-result p3

    invoke-static {p1, p2}, Ljava/lang/Math;->max(II)I

    move-result p1

    invoke-virtual {p0, p1}, Landroid/view/View;->setTop(I)V

    invoke-virtual {p0}, Landroid/view/View;->getTop()I

    move-result p1

    add-int/2addr p1, p3

    invoke-virtual {p0, p1}, Landroid/view/View;->setBottom(I)V

    return-void
.end method

.method public final m(I)V
    .locals 3

    iput p1, p0, LNM1;->b:I

    invoke-direct {p0}, LNM1;->getReactHeight()I

    move-result v0

    invoke-direct {p0}, LNM1;->getSheetBehavior()Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    move-result-object v1

    if-eqz v1, :cond_0

    iget v1, v1, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->O:I

    invoke-virtual {p0, v1}, LNM1;->o(I)I

    move-result v1

    const/4 v2, 0x0

    invoke-virtual {p0, p1, v0, v1, v2}, LNM1;->l(IIII)V

    return-void

    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "Required value was null."

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final n(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;)V
    .locals 1

    iget-boolean v0, p0, LNM1;->f:Z

    if-nez v0, :cond_0

    iget-object v0, p0, LNM1;->g:LIT1;

    invoke-virtual {p1, v0}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->t(LQp;)V

    const/4 p1, 0x1

    iput-boolean p1, p0, LNM1;->f:Z

    :cond_0
    return-void
.end method

.method public final o(I)I
    .locals 2

    invoke-direct {p0}, LNM1;->getSheetBehavior()Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    move-result-object v0

    if-eqz v0, :cond_5

    const/4 v1, 0x3

    if-eq p1, v1, :cond_4

    const/4 v1, 0x4

    if-eq p1, v1, :cond_2

    const/4 v1, 0x5

    if-eq p1, v1, :cond_1

    const/4 v1, 0x6

    if-ne p1, v1, :cond_0

    iget p1, p0, LNM1;->b:I

    int-to-float p1, p1

    const/4 v1, 0x1

    int-to-float v1, v1

    iget v0, v0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->G:F

    sub-float/2addr v1, v0

    mul-float/2addr v1, p1

    float-to-int p1, v1

    return p1

    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "[RNScreens] use of stable-state method for unstable state"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    iget p1, p0, LNM1;->b:I

    return p1

    :cond_2
    iget p1, p0, LNM1;->b:I

    iget-boolean v1, v0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->g:Z

    if-eqz v1, :cond_3

    const/4 v0, -0x1

    goto :goto_0

    :cond_3
    iget v0, v0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->f:I

    :goto_0
    sub-int/2addr p1, v0

    return p1

    :cond_4
    invoke-virtual {v0}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->A()I

    move-result p1

    return p1

    :cond_5
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "Required value was null."

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final onAttachedToWindow()V
    .locals 1

    invoke-super {p0}, LTC1;->onAttachedToWindow()V

    invoke-direct {p0}, LNM1;->getSheetBehavior()Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {p0, v0}, LNM1;->n(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;)V

    :cond_0
    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 2

    invoke-super {p0}, Landroid/view/View;->onDetachedFromWindow()V

    invoke-direct {p0}, LNM1;->getSheetBehavior()Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-boolean v1, p0, LNM1;->f:Z

    if-eqz v1, :cond_0

    iget-object v1, p0, LNM1;->g:LIT1;

    iget-object v0, v0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->Z:Ljava/util/ArrayList;

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    const/4 v0, 0x0

    iput-boolean v0, p0, LNM1;->f:Z

    :cond_0
    return-void
.end method

.method public final onLayout(ZIIII)V
    .locals 0

    invoke-super/range {p0 .. p5}, LTC1;->onLayout(ZIIII)V

    move-object p1, p0

    invoke-direct {p0}, LNM1;->getHasReceivedInitialLayoutFromParent()Z

    move-result p2

    if-nez p2, :cond_0

    return-void

    :cond_0
    iget p2, p1, LNM1;->b:I

    sub-int/2addr p5, p3

    invoke-direct {p0}, LNM1;->getSheetBehavior()Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    move-result-object p3

    if-eqz p3, :cond_1

    iget p3, p3, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->O:I

    invoke-virtual {p0, p3}, LNM1;->o(I)I

    move-result p3

    iget p4, p1, LNM1;->e:I

    invoke-virtual {p0, p2, p5, p3, p4}, LNM1;->l(IIII)V

    return-void

    :cond_1
    new-instance p2, Ljava/lang/IllegalArgumentException;

    const-string p3, "Required value was null."

    invoke-direct {p2, p3}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2
.end method
