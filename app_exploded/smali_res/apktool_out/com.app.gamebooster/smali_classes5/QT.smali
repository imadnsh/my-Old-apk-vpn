.class public final LQT;
.super Landroid/view/ViewGroup;
.source "SourceFile"

# interfaces
.implements Ldz1;
.implements LuB1;


# instance fields
.field public final a:LTT;


# direct methods
.method public constructor <init>(LS92;F)V
    .locals 2

    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, LTT;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, LTT;-><init>(I)V

    const/4 v1, 0x0

    iput-object v1, v0, LTT;->b:Ljava/lang/Object;

    invoke-direct {p0, p1}, Landroid/view/ViewGroup;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, LQT;->a:LTT;

    new-instance p1, LTT;

    invoke-direct {p1, p0}, LTT;-><init>(LQT;)V

    iput-object p1, v0, LTT;->b:Ljava/lang/Object;

    const/4 p1, 0x0

    invoke-virtual {p0, p1}, Landroid/view/View;->setFocusable(Z)V

    const/high16 p1, -0x1000000

    invoke-virtual {p0, p1}, Landroid/view/View;->setBackgroundColor(I)V

    invoke-virtual {p0, p2}, Landroid/view/View;->setAlpha(F)V

    return-void
.end method


# virtual methods
.method public final getBlockGestures$react_native_screens_release()Z
    .locals 2

    invoke-virtual {p0}, Landroid/view/View;->getAlpha()F

    move-result v0

    const/4 v1, 0x0

    sub-float/2addr v0, v1

    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    move-result v0

    const v1, 0x38d1b717    # 1.0E-4f

    cmpg-float v0, v0, v1

    const/4 v1, 0x1

    if-gtz v0, :cond_0

    move v0, v1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    xor-int/2addr v0, v1

    return v0
.end method

.method public getPointerEvents()LOp1;
    .locals 1

    iget-object v0, p0, LQT;->a:LTT;

    invoke-virtual {v0}, LTT;->getPointerEvents()LOp1;

    move-result-object v0

    return-object v0
.end method

.method public final interceptsTouchEvent(FF)Z
    .locals 0

    invoke-virtual {p0}, LQT;->getBlockGestures$react_native_screens_release()Z

    move-result p1

    return p1
.end method

.method public final onDetachedFromWindow()V
    .locals 2

    invoke-super {p0}, Landroid/view/ViewGroup;->onDetachedFromWindow()V

    iget-object v0, p0, LQT;->a:LTT;

    const/4 v1, 0x0

    iput-object v1, v0, LTT;->b:Ljava/lang/Object;

    return-void
.end method

.method public final onLayout(ZIIII)V
    .locals 0

    return-void
.end method

.method public final onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 0

    invoke-virtual {p0}, LQT;->getBlockGestures$react_native_screens_release()Z

    move-result p1

    if-eqz p1, :cond_0

    invoke-virtual {p0}, Landroid/view/View;->callOnClick()Z

    :cond_0
    invoke-virtual {p0}, LQT;->getBlockGestures$react_native_screens_release()Z

    move-result p1

    return p1
.end method

.method public final reactTagForTouch(FF)I
    .locals 0

    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "[RNScreens] DimmingView should never be asked for the view tag!"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
