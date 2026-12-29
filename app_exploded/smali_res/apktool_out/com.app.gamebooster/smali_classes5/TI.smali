.class public final LTI;
.super Landroidx/appcompat/widget/Toolbar;
.source "SourceFile"


# instance fields
.field public final U:LcN1;

.field public final V:Z

.field public final W:Z

.field public a0:Z

.field public b0:LSw0;

.field public c0:Z

.field public d0:Z

.field public final e0:LSI;


# direct methods
.method public constructor <init>(Landroid/content/Context;LcN1;)V
    .locals 1

    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    invoke-direct {p0, p1, v0}, Landroidx/appcompat/widget/Toolbar;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    iput-object p2, p0, LTI;->U:LcN1;

    const/4 p1, 0x1

    iput-boolean p1, p0, LTI;->V:Z

    iput-boolean p1, p0, LTI;->W:Z

    sget-object p1, LSw0;->e:LSw0;

    iput-object p1, p0, LTI;->b0:LSw0;

    invoke-virtual {p0}, Landroidx/appcompat/widget/Toolbar;->getMenu()Landroid/view/Menu;

    new-instance p1, LSI;

    const/4 p2, 0x0

    invoke-direct {p1, p0, p2}, LSI;-><init>(Ljava/lang/Object;I)V

    iput-object p1, p0, LTI;->e0:LSI;

    return-void
.end method


# virtual methods
.method public final getConfig()LcN1;
    .locals 1

    iget-object v0, p0, LTI;->U:LcN1;

    return-object v0
.end method

.method public final onApplyWindowInsets(Landroid/view/WindowInsets;)Landroid/view/WindowInsets;
    .locals 6

    invoke-super {p0, p1}, Landroid/view/View;->onApplyWindowInsets(Landroid/view/WindowInsets;)Landroid/view/WindowInsets;

    move-result-object p1

    const/16 v0, 0x80

    invoke-static {p0, v0, p1}, La61;->z0(LTI;ILandroid/view/WindowInsets;)LSw0;

    move-result-object v0

    const/16 v1, 0x207

    invoke-static {p0, v1, p1}, La61;->z0(LTI;ILandroid/view/WindowInsets;)LSw0;

    move-result-object v1

    iget v2, v0, LSw0;->a:I

    iget v3, v1, LSw0;->a:I

    add-int/2addr v2, v3

    iget v3, v0, LSw0;->c:I

    iget v4, v1, LSw0;->c:I

    add-int/2addr v3, v4

    const/4 v4, 0x0

    invoke-static {v2, v4, v3, v4}, LSw0;->c(IIII)LSw0;

    move-result-object v2

    iget v3, v0, LSw0;->b:I

    iget-boolean v5, p0, LTI;->W:Z

    if-eqz v5, :cond_0

    iget v1, v1, LSw0;->b:I

    goto :goto_0

    :cond_0
    move v1, v4

    :goto_0
    invoke-static {v3, v1}, Ljava/lang/Math;->max(II)I

    move-result v1

    iget v0, v0, LSw0;->d:I

    invoke-static {v0, v4}, Ljava/lang/Math;->max(II)I

    move-result v0

    invoke-static {v4, v1, v4, v0}, LSw0;->c(IIII)LSw0;

    move-result-object v0

    iget v1, v2, LSw0;->a:I

    iget v3, v0, LSw0;->a:I

    add-int/2addr v1, v3

    iget v3, v2, LSw0;->b:I

    iget v4, v0, LSw0;->b:I

    add-int/2addr v3, v4

    iget v4, v2, LSw0;->c:I

    iget v5, v0, LSw0;->c:I

    add-int/2addr v4, v5

    iget v2, v2, LSw0;->d:I

    iget v0, v0, LSw0;->d:I

    add-int/2addr v2, v0

    invoke-static {v1, v3, v4, v2}, LSw0;->c(IIII)LSw0;

    move-result-object v0

    iget-object v1, p0, LTI;->b0:LSw0;

    invoke-static {v1, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    iput-object v0, p0, LTI;->b0:LSw0;

    iget v1, v0, LSw0;->a:I

    iget v2, v0, LSw0;->b:I

    iget v3, v0, LSw0;->c:I

    iget v0, v0, LSw0;->d:I

    const/4 v4, 0x1

    iput-boolean v4, p0, LTI;->a0:Z

    iget-boolean v4, p0, LTI;->V:Z

    iput-boolean v4, p0, LTI;->c0:Z

    invoke-virtual {p0, v1, v2, v3, v0}, Landroid/view/View;->setPadding(IIII)V

    :cond_1
    return-object p1
.end method

.method public final onLayout(ZIIII)V
    .locals 0

    invoke-super/range {p0 .. p5}, Landroidx/appcompat/widget/Toolbar;->onLayout(ZIIII)V

    move p2, p1

    move-object p1, p0

    const/4 p3, 0x0

    if-nez p2, :cond_1

    iget-boolean p2, p1, LTI;->c0:Z

    if-eqz p2, :cond_0

    goto :goto_0

    :cond_0
    move p2, p3

    goto :goto_1

    :cond_1
    :goto_0
    const/4 p2, 0x1

    :goto_1
    iget-object p4, p1, LTI;->U:LcN1;

    invoke-virtual {p4, p0, p2}, LcN1;->c(LTI;Z)V

    iput-boolean p3, p1, LTI;->c0:Z

    return-void
.end method

.method public final requestLayout()V
    .locals 7

    invoke-super {p0}, Landroid/view/View;->requestLayout()V

    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    instance-of v1, v0, LhI;

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    check-cast v0, LhI;

    goto :goto_0

    :cond_0
    move-object v0, v2

    :goto_0
    if-eqz v0, :cond_1

    iget-boolean v1, p0, LTI;->a0:Z

    if-eqz v1, :cond_1

    invoke-virtual {v0}, Landroid/view/View;->isInLayout()Z

    move-result v1

    if-nez v1, :cond_1

    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    move-result v1

    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    move-result v3

    const/high16 v4, 0x40000000    # 2.0f

    invoke-static {v3, v4}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result v3

    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    move-result v5

    add-int/2addr v5, v1

    invoke-static {v5, v4}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result v4

    invoke-virtual {v0, v3, v4}, Landroid/view/View;->measure(II)V

    invoke-virtual {v0}, Landroid/view/View;->getLeft()I

    move-result v3

    invoke-virtual {v0}, Landroid/view/View;->getTop()I

    move-result v4

    invoke-virtual {v0}, Landroid/view/View;->getRight()I

    move-result v5

    invoke-virtual {v0}, Landroid/view/View;->getBottom()I

    move-result v6

    add-int/2addr v6, v1

    invoke-virtual {v0, v3, v4, v5, v6}, Landroid/view/View;->layout(IIII)V

    const/4 v0, 0x0

    iput-boolean v0, p0, LTI;->a0:Z

    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    const-string v1, "null cannot be cast to non-null type com.facebook.react.uimanager.ThemedReactContext"

    invoke-static {v0, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, LS92;

    iget-object v0, v0, LS92;->a:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-virtual {v0}, Lcom/facebook/react/bridge/ReactContext;->getCurrentActivity()Landroid/app/Activity;

    move-result-object v0

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    move-result-object v0

    if-eqz v0, :cond_2

    iget v0, v0, Landroid/view/WindowManager$LayoutParams;->softInputMode:I

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    :cond_2
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1d

    if-gt v0, v1, :cond_5

    if-nez v2, :cond_3

    goto :goto_1

    :cond_3
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/16 v1, 0x20

    if-ne v0, v1, :cond_5

    iget-boolean v0, p0, LTI;->d0:Z

    if-nez v0, :cond_5

    iget-object v0, p0, LTI;->e0:LSI;

    if-eqz v0, :cond_5

    const/4 v1, 0x1

    iput-boolean v1, p0, LTI;->d0:Z

    sget-object v1, LYy1;->f:LYy1;

    if-eqz v1, :cond_4

    sget-object v2, LXy1;->c:LXy1;

    invoke-virtual {v1, v2, v0}, LYy1;->b(LXy1;Landroid/view/Choreographer$FrameCallback;)V

    return-void

    :cond_4
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "ReactChoreographer needs to be initialized."

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_5
    :goto_1
    return-void
.end method
