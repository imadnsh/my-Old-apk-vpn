.class public abstract Ljg0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static I:[Landroid/view/MotionEvent$PointerProperties;

.field public static J:[Landroid/view/MotionEvent$PointerCoords;

.field public static K:S


# instance fields
.field public A:Lne1;

.field public B:LJw1;

.field public C:I

.field public D:I

.field public E:I

.field public F:Z

.field public G:Z

.field public H:Z

.field public final a:[I

.field public b:I

.field public final c:[I

.field public d:I

.field public e:Landroid/view/View;

.field public f:I

.field public g:F

.field public h:Z

.field public i:Z

.field public j:I

.field public k:Lcom/facebook/react/bridge/WritableArray;

.field public l:Lcom/facebook/react/bridge/WritableArray;

.field public m:I

.field public n:I

.field public final o:[Lig0;

.field public p:Z

.field public q:[F

.field public r:S

.field public s:F

.field public t:F

.field public u:Z

.field public v:F

.field public w:F

.field public x:I

.field public y:Z

.field public z:Llg0;


# direct methods
.method public constructor <init>()V
    .locals 5

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/16 v0, 0xc

    new-array v1, v0, [I

    iput-object v1, p0, Ljg0;->a:[I

    const/4 v1, 0x2

    new-array v2, v1, [I

    const/4 v3, 0x0

    move v4, v3

    :goto_0
    if-ge v4, v1, :cond_0

    aput v3, v2, v4

    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_0
    iput-object v2, p0, Ljg0;->c:[I

    const/4 v1, 0x1

    iput-boolean v1, p0, Ljg0;->i:Z

    new-array v1, v0, [Lig0;

    :goto_1
    if-ge v3, v0, :cond_1

    const/4 v2, 0x0

    aput-object v2, v1, v3

    add-int/lit8 v3, v3, 0x1

    goto :goto_1

    :cond_1
    iput-object v1, p0, Ljg0;->o:[Lig0;

    const/4 v0, 0x4

    iput v0, p0, Ljg0;->C:I

    return-void
.end method

.method public static f(Lig0;)Lcom/facebook/react/bridge/WritableMap;
    .locals 4

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v1, "id"

    iget v2, p0, Lig0;->a:I

    invoke-interface {v0, v1, v2}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    iget v1, p0, Lig0;->b:F

    invoke-static {v1}, Lth0;->W(F)F

    move-result v1

    float-to-double v1, v1

    const-string v3, "x"

    invoke-interface {v0, v3, v1, v2}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    iget v1, p0, Lig0;->c:F

    invoke-static {v1}, Lth0;->W(F)F

    move-result v1

    float-to-double v1, v1

    const-string v3, "y"

    invoke-interface {v0, v3, v1, v2}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    iget v1, p0, Lig0;->d:F

    invoke-static {v1}, Lth0;->W(F)F

    move-result v1

    float-to-double v1, v1

    const-string v3, "absoluteX"

    invoke-interface {v0, v3, v1, v2}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    iget p0, p0, Lig0;->e:F

    invoke-static {p0}, Lth0;->W(F)F

    move-result p0

    float-to-double v1, p0

    const-string p0, "absoluteY"

    invoke-interface {v0, p0, v1, v2}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    return-object v0
.end method

.method public static n(Landroid/content/Context;)Landroid/app/Activity;
    .locals 1

    instance-of v0, p0, Lcom/facebook/react/bridge/ReactContext;

    if-eqz v0, :cond_0

    check-cast p0, Lcom/facebook/react/bridge/ReactContext;

    invoke-virtual {p0}, Lcom/facebook/react/bridge/ReactContext;->getCurrentActivity()Landroid/app/Activity;

    move-result-object p0

    return-object p0

    :cond_0
    instance-of v0, p0, Landroid/app/Activity;

    if-eqz v0, :cond_1

    check-cast p0, Landroid/app/Activity;

    return-object p0

    :cond_1
    instance-of v0, p0, Landroid/content/ContextWrapper;

    if-eqz v0, :cond_2

    check-cast p0, Landroid/content/ContextWrapper;

    invoke-virtual {p0}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    move-result-object p0

    invoke-static {p0}, Ljg0;->n(Landroid/content/Context;)Landroid/app/Activity;

    move-result-object p0

    return-object p0

    :cond_2
    const/4 p0, 0x0

    return-object p0
.end method


# virtual methods
.method public A()V
    .locals 4

    const/4 v0, 0x0

    iput-boolean v0, p0, Ljg0;->p:Z

    iput-boolean v0, p0, Ljg0;->u:Z

    iput-boolean v0, p0, Ljg0;->y:Z

    iget-object v1, p0, Ljg0;->e:Landroid/view/View;

    const/4 v2, 0x1

    if-eqz v1, :cond_0

    iget-boolean v1, p0, Ljg0;->i:Z

    if-eq v1, v2, :cond_0

    new-instance v1, Lhg0;

    const/4 v3, 0x0

    invoke-direct {v1, v3, p0}, Lhg0;-><init>(ILjg0;)V

    invoke-static {v1}, Lcom/facebook/react/bridge/UiThreadUtil;->runOnUiThread(Ljava/lang/Runnable;)Z

    :cond_0
    iput-boolean v2, p0, Ljg0;->i:Z

    const/4 v1, 0x0

    iput-object v1, p0, Ljg0;->q:[F

    iput v0, p0, Ljg0;->D:I

    return-void
.end method

.method public B()V
    .locals 0

    return-void
.end method

.method public final C(FFFFFF)V
    .locals 2

    iget-object v0, p0, Ljg0;->q:[F

    if-nez v0, :cond_0

    const/4 v0, 0x6

    new-array v0, v0, [F

    iput-object v0, p0, Ljg0;->q:[F

    :cond_0
    iget-object v0, p0, Ljg0;->q:[F

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    const/4 v1, 0x0

    aput p1, v0, v1

    iget-object v0, p0, Ljg0;->q:[F

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    const/4 v1, 0x1

    aput p2, v0, v1

    iget-object v0, p0, Ljg0;->q:[F

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    const/4 v1, 0x2

    aput p3, v0, v1

    iget-object v0, p0, Ljg0;->q:[F

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    const/4 v1, 0x3

    aput p4, v0, v1

    iget-object v0, p0, Ljg0;->q:[F

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    const/4 v1, 0x4

    aput p5, v0, v1

    iget-object v0, p0, Ljg0;->q:[F

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    const/4 v1, 0x5

    aput p6, v0, v1

    invoke-static {p5}, Ljava/lang/Float;->isNaN(F)Z

    move-result v0

    if-nez v0, :cond_2

    invoke-static {p1}, Ljava/lang/Float;->isNaN(F)Z

    move-result v0

    if-nez v0, :cond_2

    invoke-static {p3}, Ljava/lang/Float;->isNaN(F)Z

    move-result v0

    if-eqz v0, :cond_1

    goto :goto_0

    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Cannot have all of left, right and width defined"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    :goto_0
    invoke-static {p5}, Ljava/lang/Float;->isNaN(F)Z

    move-result p5

    if-nez p5, :cond_4

    invoke-static {p1}, Ljava/lang/Float;->isNaN(F)Z

    move-result p1

    if-eqz p1, :cond_4

    invoke-static {p3}, Ljava/lang/Float;->isNaN(F)Z

    move-result p1

    if-nez p1, :cond_3

    goto :goto_1

    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "When width is set one of left or right pads need to be defined"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_4
    :goto_1
    invoke-static {p6}, Ljava/lang/Float;->isNaN(F)Z

    move-result p1

    if-nez p1, :cond_6

    invoke-static {p4}, Ljava/lang/Float;->isNaN(F)Z

    move-result p1

    if-nez p1, :cond_6

    invoke-static {p2}, Ljava/lang/Float;->isNaN(F)Z

    move-result p1

    if-eqz p1, :cond_5

    goto :goto_2

    :cond_5
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Cannot have all of top, bottom and height defined"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_6
    :goto_2
    invoke-static {p6}, Ljava/lang/Float;->isNaN(F)Z

    move-result p1

    if-nez p1, :cond_8

    invoke-static {p4}, Ljava/lang/Float;->isNaN(F)Z

    move-result p1

    if-eqz p1, :cond_8

    invoke-static {p2}, Ljava/lang/Float;->isNaN(F)Z

    move-result p1

    if-nez p1, :cond_7

    goto :goto_3

    :cond_7
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "When height is set one of top or bottom pads need to be defined"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_8
    :goto_3
    return-void
.end method

.method public D(Ljg0;)Z
    .locals 1

    const-string v0, "handler"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    if-ne p1, p0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Ljg0;->B:LJw1;

    if-eqz v0, :cond_2

    instance-of v0, p1, LM61;

    if-eqz v0, :cond_1

    check-cast p1, LM61;

    iget-boolean p1, p1, LM61;->M:Z

    return p1

    :cond_1
    instance-of p1, p1, LNw1;

    if-eqz p1, :cond_2

    const/4 p1, 0x1

    return p1

    :cond_2
    :goto_0
    const/4 p1, 0x0

    return p1
.end method

.method public E(Ljg0;)Z
    .locals 6

    const-string v0, "handler"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    if-ne p1, p0, :cond_0

    goto :goto_1

    :cond_0
    iget-object v0, p0, Ljg0;->B:LJw1;

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    iget-object v0, v0, LJw1;->b:Landroid/util/SparseArray;

    iget v2, p0, Ljg0;->d:I

    invoke-virtual {v0, v2}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [I

    if-eqz v0, :cond_2

    array-length v2, v0

    move v3, v1

    :goto_0
    if-ge v3, v2, :cond_2

    aget v4, v0, v3

    iget v5, p1, Ljg0;->d:I

    if-ne v4, v5, :cond_1

    :goto_1
    const/4 p1, 0x1

    return p1

    :cond_1
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_2
    return v1
.end method

.method public F(Ljg0;)Z
    .locals 6

    const-string v0, "handler"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    if-ne p1, p0, :cond_0

    goto :goto_1

    :cond_0
    iget-object v1, p0, Ljg0;->B:LJw1;

    if-eqz v1, :cond_2

    iget-object v1, v1, LJw1;->c:Landroid/util/SparseArray;

    iget v2, p0, Ljg0;->d:I

    invoke-virtual {v1, v2}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, [I

    if-eqz v1, :cond_2

    array-length v2, v1

    move v3, v0

    :goto_0
    if-ge v3, v2, :cond_2

    aget v4, v1, v3

    iget v5, p1, Ljg0;->d:I

    if-ne v4, v5, :cond_1

    const/4 p1, 0x1

    return p1

    :cond_1
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_2
    :goto_1
    return v0
.end method

.method public final G(Landroid/view/MotionEvent;)Z
    .locals 5

    const-string v0, "sourceEvent"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->getToolType(I)I

    move-result v1

    const/4 v2, 0x3

    if-eq v1, v2, :cond_0

    goto :goto_1

    :cond_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v1

    const/4 v2, 0x1

    if-eqz v1, :cond_6

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v1

    if-eq v1, v2, :cond_6

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v1

    const/4 v3, 0x6

    if-eq v1, v3, :cond_6

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v1

    const/4 v3, 0x5

    if-ne v1, v3, :cond_1

    goto :goto_2

    :cond_1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v1

    const/4 v3, 0x2

    if-eq v1, v3, :cond_3

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionButton()I

    move-result v1

    iget v4, p0, Ljg0;->D:I

    if-nez v4, :cond_2

    if-ne v1, v2, :cond_6

    goto :goto_0

    :cond_2
    and-int/2addr v1, v4

    if-eqz v1, :cond_6

    :cond_3
    :goto_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v1

    if-ne v1, v3, :cond_5

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getButtonState()I

    move-result p1

    iget v1, p0, Ljg0;->D:I

    if-nez v1, :cond_4

    if-ne p1, v2, :cond_6

    goto :goto_1

    :cond_4
    and-int/2addr p1, v1

    if-eqz p1, :cond_6

    :cond_5
    :goto_1
    return v0

    :cond_6
    :goto_2
    return v2
.end method

.method public final H(I)V
    .locals 5

    iget-object v0, p0, Ljg0;->a:[I

    aget v1, v0, p1

    const/4 v2, -0x1

    if-eq v1, v2, :cond_0

    return-void

    :cond_0
    const/4 v1, 0x0

    move v2, v1

    :goto_0
    iget v3, p0, Ljg0;->b:I

    if-ge v2, v3, :cond_4

    move v3, v1

    :goto_1
    array-length v4, v0

    if-ge v3, v4, :cond_2

    aget v4, v0, v3

    if-ne v4, v2, :cond_1

    goto :goto_2

    :cond_1
    add-int/lit8 v3, v3, 0x1

    goto :goto_1

    :cond_2
    :goto_2
    array-length v4, v0

    if-ne v3, v4, :cond_3

    goto :goto_3

    :cond_3
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_4
    :goto_3
    aput v2, v0, p1

    iget p1, p0, Ljg0;->b:I

    add-int/lit8 p1, p1, 0x1

    iput p1, p0, Ljg0;->b:I

    return-void
.end method

.method public final I(Landroid/view/MotionEvent;Landroid/view/MotionEvent;)V
    .locals 12

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v0

    const/4 v1, 0x0

    iget-object v2, p0, Ljg0;->o:[Lig0;

    const/4 v3, 0x0

    iget-object v4, p0, Ljg0;->c:[I

    const/4 v5, 0x1

    if-eqz v0, :cond_5

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v0

    const/4 v6, 0x5

    if-ne v0, v6, :cond_0

    goto/16 :goto_1

    :cond_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v0

    if-eq v0, v5, :cond_2

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v0

    const/4 v6, 0x6

    if-ne v0, v6, :cond_1

    goto :goto_0

    :cond_1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v0

    const/4 v1, 0x2

    if-ne v0, v1, :cond_3

    invoke-virtual {p0, p1, p2}, Ljg0;->j(Landroid/view/MotionEvent;Landroid/view/MotionEvent;)V

    return-void

    :cond_2
    :goto_0
    invoke-virtual {p0, p1, p2}, Ljg0;->j(Landroid/view/MotionEvent;Landroid/view/MotionEvent;)V

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionIndex()I

    move-result v0

    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->getPointerId(I)I

    move-result v11

    aget-object v0, v2, v11

    if-nez v0, :cond_4

    :cond_3
    return-void

    :cond_4
    invoke-virtual {p0}, Ljg0;->l()V

    iput-object v3, p0, Ljg0;->k:Lcom/facebook/react/bridge/WritableArray;

    const/4 v0, 0x3

    iput v0, p0, Ljg0;->m:I

    invoke-virtual {p2}, Landroid/view/MotionEvent;->getRawX()F

    move-result v0

    invoke-virtual {p2}, Landroid/view/MotionEvent;->getX()F

    move-result v6

    sub-float/2addr v0, v6

    invoke-virtual {p2}, Landroid/view/MotionEvent;->getRawY()F

    move-result v6

    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    move-result v7

    sub-float/2addr v6, v7

    move v7, v6

    new-instance v6, Lig0;

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionIndex()I

    move-result v8

    invoke-virtual {p1, v8}, Landroid/view/MotionEvent;->getX(I)F

    move-result v8

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionIndex()I

    move-result v9

    invoke-virtual {p1, v9}, Landroid/view/MotionEvent;->getY(I)F

    move-result v9

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionIndex()I

    move-result v10

    invoke-virtual {p2, v10}, Landroid/view/MotionEvent;->getX(I)F

    move-result v10

    add-float/2addr v10, v0

    aget v0, v4, v1

    int-to-float v0, v0

    sub-float/2addr v10, v0

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionIndex()I

    move-result p1

    invoke-virtual {p2, p1}, Landroid/view/MotionEvent;->getY(I)F

    move-result p1

    add-float/2addr p1, v7

    aget p2, v4, v5

    int-to-float p2, p2

    sub-float/2addr p1, p2

    move v7, v8

    move v8, v9

    move v9, v10

    move v10, p1

    invoke-direct/range {v6 .. v11}, Lig0;-><init>(FFFFI)V

    aput-object v6, v2, v11

    invoke-virtual {p0, v6}, Ljg0;->c(Lig0;)V

    aput-object v3, v2, v11

    iget p1, p0, Ljg0;->n:I

    add-int/lit8 p1, p1, -0x1

    iput p1, p0, Ljg0;->n:I

    invoke-virtual {p0}, Ljg0;->i()V

    return-void

    :cond_5
    :goto_1
    iput-object v3, p0, Ljg0;->k:Lcom/facebook/react/bridge/WritableArray;

    iput v5, p0, Ljg0;->m:I

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionIndex()I

    move-result v0

    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->getPointerId(I)I

    move-result v11

    invoke-virtual {p2}, Landroid/view/MotionEvent;->getRawX()F

    move-result v0

    invoke-virtual {p2}, Landroid/view/MotionEvent;->getX()F

    move-result v3

    sub-float/2addr v0, v3

    invoke-virtual {p2}, Landroid/view/MotionEvent;->getRawY()F

    move-result v3

    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    move-result v6

    sub-float/2addr v3, v6

    new-instance v6, Lig0;

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionIndex()I

    move-result v7

    invoke-virtual {p1, v7}, Landroid/view/MotionEvent;->getX(I)F

    move-result v7

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionIndex()I

    move-result v8

    invoke-virtual {p1, v8}, Landroid/view/MotionEvent;->getY(I)F

    move-result v8

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionIndex()I

    move-result v9

    invoke-virtual {p2, v9}, Landroid/view/MotionEvent;->getX(I)F

    move-result v9

    add-float/2addr v9, v0

    aget v0, v4, v1

    int-to-float v0, v0

    sub-float/2addr v9, v0

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionIndex()I

    move-result v0

    invoke-virtual {p2, v0}, Landroid/view/MotionEvent;->getY(I)F

    move-result v0

    add-float/2addr v0, v3

    aget v1, v4, v5

    int-to-float v1, v1

    sub-float v10, v0, v1

    invoke-direct/range {v6 .. v11}, Lig0;-><init>(FFFFI)V

    aput-object v6, v2, v11

    iget v0, p0, Ljg0;->n:I

    add-int/2addr v0, v5

    iput v0, p0, Ljg0;->n:I

    invoke-virtual {p0, v6}, Ljg0;->c(Lig0;)V

    invoke-virtual {p0}, Ljg0;->l()V

    invoke-virtual {p0}, Ljg0;->i()V

    invoke-virtual {p0, p1, p2}, Ljg0;->j(Landroid/view/MotionEvent;Landroid/view/MotionEvent;)V

    return-void
.end method

.method public a(Z)V
    .locals 1

    iget-boolean v0, p0, Ljg0;->u:Z

    if-eqz v0, :cond_0

    if-eqz p1, :cond_1

    :cond_0
    iget p1, p0, Ljg0;->f:I

    if-eqz p1, :cond_2

    const/4 v0, 0x2

    if-ne p1, v0, :cond_1

    goto :goto_0

    :cond_1
    return-void

    :cond_2
    :goto_0
    const/4 p1, 0x4

    invoke-virtual {p0, p1}, Ljg0;->s(I)V

    return-void
.end method

.method public final b(Landroid/view/MotionEvent;)Landroid/view/MotionEvent;
    .locals 29

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    invoke-virtual {v2}, Landroid/view/MotionEvent;->getPointerCount()I

    move-result v0

    iget v3, v1, Ljg0;->b:I

    const/4 v4, -0x1

    iget-object v5, v1, Ljg0;->a:[I

    const/4 v6, 0x0

    if-eq v0, v3, :cond_0

    goto :goto_1

    :cond_0
    array-length v0, v5

    move v3, v6

    :goto_0
    if-ge v3, v0, :cond_19

    aget v7, v5, v3

    if-eq v7, v4, :cond_18

    if-eq v7, v3, :cond_18

    :goto_1
    invoke-virtual {v2}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v0

    const/4 v3, 0x2

    const/4 v7, 0x5

    const/4 v8, 0x1

    if-eqz v0, :cond_3

    const/4 v9, 0x6

    if-eq v0, v8, :cond_1

    if-eq v0, v7, :cond_3

    if-eq v0, v9, :cond_1

    move v3, v0

    move v0, v4

    goto :goto_2

    :cond_1
    invoke-virtual {v2}, Landroid/view/MotionEvent;->getActionIndex()I

    move-result v0

    invoke-virtual {v2, v0}, Landroid/view/MotionEvent;->getPointerId(I)I

    move-result v7

    aget v7, v5, v7

    if-eq v7, v4, :cond_5

    iget v3, v1, Ljg0;->b:I

    if-ne v3, v8, :cond_2

    move v3, v8

    goto :goto_2

    :cond_2
    move v3, v9

    goto :goto_2

    :cond_3
    invoke-virtual {v2}, Landroid/view/MotionEvent;->getActionIndex()I

    move-result v0

    invoke-virtual {v2, v0}, Landroid/view/MotionEvent;->getPointerId(I)I

    move-result v9

    aget v9, v5, v9

    if-eq v9, v4, :cond_5

    iget v3, v1, Ljg0;->b:I

    if-ne v3, v8, :cond_4

    move v3, v6

    goto :goto_2

    :cond_4
    move v3, v7

    :cond_5
    :goto_2
    iget v7, v1, Ljg0;->b:I

    sget-object v8, Ljg0;->I:[Landroid/view/MotionEvent$PointerProperties;

    if-nez v8, :cond_6

    const/16 v8, 0xc

    new-array v9, v8, [Landroid/view/MotionEvent$PointerProperties;

    sput-object v9, Ljg0;->I:[Landroid/view/MotionEvent$PointerProperties;

    new-array v8, v8, [Landroid/view/MotionEvent$PointerCoords;

    sput-object v8, Ljg0;->J:[Landroid/view/MotionEvent$PointerCoords;

    :cond_6
    :goto_3
    const/4 v8, 0x0

    const-string v9, "pointerCoords"

    const-string v10, "pointerProps"

    if-lez v7, :cond_9

    sget-object v11, Ljg0;->I:[Landroid/view/MotionEvent$PointerProperties;

    if-eqz v11, :cond_8

    add-int/lit8 v12, v7, -0x1

    aget-object v13, v11, v12

    if-nez v13, :cond_9

    new-instance v10, Landroid/view/MotionEvent$PointerProperties;

    invoke-direct {v10}, Landroid/view/MotionEvent$PointerProperties;-><init>()V

    aput-object v10, v11, v12

    sget-object v10, Ljg0;->J:[Landroid/view/MotionEvent$PointerCoords;

    if-eqz v10, :cond_7

    new-instance v8, Landroid/view/MotionEvent$PointerCoords;

    invoke-direct {v8}, Landroid/view/MotionEvent$PointerCoords;-><init>()V

    aput-object v8, v10, v12

    add-int/lit8 v7, v7, -0x1

    goto :goto_3

    :cond_7
    invoke-static {v9}, Lbz0;->d0(Ljava/lang/String;)V

    throw v8

    :cond_8
    invoke-static {v10}, Lbz0;->d0(Ljava/lang/String;)V

    throw v8

    :cond_9
    invoke-virtual {v2}, Landroid/view/MotionEvent;->getRawX()F

    move-result v7

    invoke-virtual {v2}, Landroid/view/MotionEvent;->getX()F

    move-result v11

    sub-float/2addr v7, v11

    invoke-virtual {v2}, Landroid/view/MotionEvent;->getRawY()F

    move-result v11

    invoke-virtual {v2}, Landroid/view/MotionEvent;->getY()F

    move-result v12

    sub-float/2addr v11, v12

    invoke-virtual {v2, v7, v11}, Landroid/view/MotionEvent;->offsetLocation(FF)V

    invoke-virtual {v2}, Landroid/view/MotionEvent;->getPointerCount()I

    move-result v12

    move/from16 v17, v3

    move/from16 v18, v6

    :goto_4
    if-ge v6, v12, :cond_f

    invoke-virtual {v2, v6}, Landroid/view/MotionEvent;->getPointerId(I)I

    move-result v3

    aget v13, v5, v3

    if-eq v13, v4, :cond_e

    sget-object v13, Ljg0;->I:[Landroid/view/MotionEvent$PointerProperties;

    if-eqz v13, :cond_d

    aget-object v13, v13, v18

    invoke-virtual {v2, v6, v13}, Landroid/view/MotionEvent;->getPointerProperties(ILandroid/view/MotionEvent$PointerProperties;)V

    sget-object v13, Ljg0;->I:[Landroid/view/MotionEvent$PointerProperties;

    if-eqz v13, :cond_c

    aget-object v13, v13, v18

    invoke-static {v13}, Lbz0;->n(Ljava/lang/Object;)V

    aget v3, v5, v3

    iput v3, v13, Landroid/view/MotionEvent$PointerProperties;->id:I

    sget-object v3, Ljg0;->J:[Landroid/view/MotionEvent$PointerCoords;

    if-eqz v3, :cond_b

    aget-object v3, v3, v18

    invoke-virtual {v2, v6, v3}, Landroid/view/MotionEvent;->getPointerCoords(ILandroid/view/MotionEvent$PointerCoords;)V

    if-ne v6, v0, :cond_a

    shl-int/lit8 v3, v18, 0x8

    or-int v17, v17, v3

    :cond_a
    add-int/lit8 v18, v18, 0x1

    goto :goto_5

    :cond_b
    invoke-static {v9}, Lbz0;->d0(Ljava/lang/String;)V

    throw v8

    :cond_c
    invoke-static {v10}, Lbz0;->d0(Ljava/lang/String;)V

    throw v8

    :cond_d
    invoke-static {v10}, Lbz0;->d0(Ljava/lang/String;)V

    throw v8

    :cond_e
    :goto_5
    add-int/lit8 v6, v6, 0x1

    goto :goto_4

    :cond_f
    sget-object v0, Ljg0;->I:[Landroid/view/MotionEvent$PointerProperties;

    if-eqz v0, :cond_17

    array-length v0, v0

    if-nez v0, :cond_10

    goto :goto_6

    :cond_10
    sget-object v0, Ljg0;->J:[Landroid/view/MotionEvent$PointerCoords;

    if-eqz v0, :cond_16

    array-length v0, v0

    if-nez v0, :cond_13

    :goto_6
    new-instance v0, Ljava/lang/IllegalStateException;

    sget-object v2, Ljg0;->J:[Landroid/view/MotionEvent$PointerCoords;

    if-eqz v2, :cond_12

    array-length v2, v2

    sget-object v3, Ljg0;->I:[Landroid/view/MotionEvent$PointerProperties;

    if-nez v3, :cond_11

    invoke-static {v10}, Lbz0;->d0(Ljava/lang/String;)V

    throw v8

    :cond_11
    array-length v3, v3

    const-string v4, "pointerCoords.size="

    const-string v5, ", pointerProps.size="

    invoke-static {v2, v4, v3, v5}, LGD0;->f(ILjava/lang/String;ILjava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_12
    invoke-static {v9}, Lbz0;->d0(Ljava/lang/String;)V

    throw v8

    :cond_13
    :try_start_0
    invoke-virtual {v2}, Landroid/view/MotionEvent;->getDownTime()J

    move-result-wide v13

    invoke-virtual {v2}, Landroid/view/MotionEvent;->getEventTime()J

    move-result-wide v15

    sget-object v19, Ljg0;->I:[Landroid/view/MotionEvent$PointerProperties;

    if-eqz v19, :cond_15

    sget-object v20, Ljg0;->J:[Landroid/view/MotionEvent$PointerCoords;

    if-eqz v20, :cond_14

    invoke-virtual {v2}, Landroid/view/MotionEvent;->getMetaState()I

    move-result v21

    invoke-virtual {v2}, Landroid/view/MotionEvent;->getButtonState()I

    move-result v22

    invoke-virtual {v2}, Landroid/view/MotionEvent;->getXPrecision()F

    move-result v23

    invoke-virtual {v2}, Landroid/view/MotionEvent;->getYPrecision()F

    move-result v24

    invoke-virtual {v2}, Landroid/view/MotionEvent;->getDeviceId()I

    move-result v25

    invoke-virtual {v2}, Landroid/view/MotionEvent;->getEdgeFlags()I

    move-result v26

    invoke-virtual {v2}, Landroid/view/MotionEvent;->getSource()I

    move-result v27

    invoke-virtual {v2}, Landroid/view/MotionEvent;->getFlags()I

    move-result v28

    invoke-static/range {v13 .. v28}, Landroid/view/MotionEvent;->obtain(JJII[Landroid/view/MotionEvent$PointerProperties;[Landroid/view/MotionEvent$PointerCoords;IIFFIIII)Landroid/view/MotionEvent;

    move-result-object v0

    const-string v3, "obtain(...)"

    invoke-static {v0, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    neg-float v3, v7

    neg-float v4, v11

    invoke-virtual {v2, v3, v4}, Landroid/view/MotionEvent;->offsetLocation(FF)V

    invoke-virtual {v0, v3, v4}, Landroid/view/MotionEvent;->offsetLocation(FF)V

    return-object v0

    :catch_0
    move-exception v0

    goto :goto_7

    :cond_14
    :try_start_1
    invoke-static {v9}, Lbz0;->d0(Ljava/lang/String;)V

    throw v8

    :cond_15
    invoke-static {v10}, Lbz0;->d0(Ljava/lang/String;)V

    throw v8
    :try_end_1
    .catch Ljava/lang/IllegalArgumentException; {:try_start_1 .. :try_end_1} :catch_0

    :goto_7
    new-instance v3, Lcom/swmansion/gesturehandler/core/GestureHandler$AdaptEventException;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v4

    sget-object v6, LIF1;->a:LJF1;

    invoke-virtual {v6, v4}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v4

    invoke-interface {v4}, LXD0;->i()Ljava/lang/String;

    move-result-object v4

    iget v6, v1, Ljg0;->f:I

    iget-object v7, v1, Ljg0;->e:Landroid/view/View;

    iget-object v8, v1, Ljg0;->z:Llg0;

    iget-boolean v9, v1, Ljg0;->i:Z

    iget-boolean v10, v1, Ljg0;->F:Z

    iget-boolean v11, v1, Ljg0;->G:Z

    iget v12, v1, Ljg0;->b:I

    const/16 v13, 0x3e

    invoke-static {v13, v5}, Lli;->D0(I[I)Ljava/lang/String;

    move-result-object v5

    const-string v13, "\n    state: "

    const-string v14, "\n    view: "

    const-string v15, "\n    handler: "

    invoke-static {v15, v4, v13, v6, v14}, Lvk;->q(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v6, "\n    orchestrator: "

    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v6, "\n    isEnabled: "

    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v9}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v6, "\n    isActive: "

    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v10}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v6, "\n    isAwaiting: "

    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v11}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v6, "\n    trackedPointersCount: "

    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v6, "\n    trackedPointers: "

    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, "\n    while handling event: "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, "\n      "

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Ly12;->e0(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v3, v2, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v3

    :cond_16
    invoke-static {v9}, Lbz0;->d0(Ljava/lang/String;)V

    throw v8

    :cond_17
    invoke-static {v10}, Lbz0;->d0(Ljava/lang/String;)V

    throw v8

    :cond_18
    add-int/lit8 v3, v3, 0x1

    goto/16 :goto_0

    :cond_19
    return-object v2
.end method

.method public final c(Lig0;)V
    .locals 1

    iget-object v0, p0, Ljg0;->k:Lcom/facebook/react/bridge/WritableArray;

    if-nez v0, :cond_0

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createArray()Lcom/facebook/react/bridge/WritableArray;

    move-result-object v0

    iput-object v0, p0, Ljg0;->k:Lcom/facebook/react/bridge/WritableArray;

    :cond_0
    iget-object v0, p0, Ljg0;->k:Lcom/facebook/react/bridge/WritableArray;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {p1}, Ljg0;->f(Lig0;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    invoke-interface {v0, p1}, Lcom/facebook/react/bridge/WritableArray;->pushMap(Lcom/facebook/react/bridge/ReadableMap;)V

    return-void
.end method

.method public final d()V
    .locals 1

    iget v0, p0, Ljg0;->f:I

    if-nez v0, :cond_0

    const/4 v0, 0x2

    invoke-virtual {p0, v0}, Ljg0;->s(I)V

    :cond_0
    return-void
.end method

.method public final e()V
    .locals 2

    iget v0, p0, Ljg0;->f:I

    const/4 v1, 0x4

    if-eq v0, v1, :cond_1

    if-eqz v0, :cond_1

    const/4 v1, 0x2

    if-eq v0, v1, :cond_1

    iget-boolean v0, p0, Ljg0;->G:Z

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    return-void

    :cond_1
    :goto_0
    invoke-virtual {p0}, Ljg0;->t()V

    const/4 v0, 0x3

    invoke-virtual {p0, v0}, Ljg0;->s(I)V

    return-void
.end method

.method public g(Landroid/view/MotionEvent;)V
    .locals 6

    iget-object p1, p0, Ljg0;->A:Lne1;

    if-eqz p1, :cond_8

    check-cast p1, LHw1;

    iget v0, p0, Ljg0;->d:I

    if-ltz v0, :cond_8

    iget v0, p0, Ljg0;->f:I

    const/4 v1, 0x4

    if-eq v0, v1, :cond_0

    goto/16 :goto_2

    :cond_0
    const/4 v0, 0x0

    move v2, v0

    :goto_0
    const/16 v3, 0x9

    if-ge v2, v3, :cond_2

    sget-object v3, LIw1;->a:[Lgw2;

    aget-object v3, v3, v2

    invoke-virtual {v3}, Lgw2;->F()Ljava/lang/Class;

    move-result-object v4

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_1

    goto :goto_1

    :cond_1
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_2
    const/4 v3, 0x0

    :goto_1
    if-nez v3, :cond_3

    goto :goto_2

    :cond_3
    iget v2, p0, Ljg0;->j:I

    const/4 v4, 0x1

    if-eq v2, v4, :cond_7

    const/4 v0, 0x2

    if-eq v2, v0, :cond_6

    const/4 v0, 0x3

    const-string v4, "onGestureHandlerEvent"

    if-eq v2, v0, :cond_5

    if-eq v2, v1, :cond_4

    goto :goto_2

    :cond_4
    sget-object v0, LGw1;->d:Luq1;

    invoke-virtual {v3, p0}, Lgw2;->m(Ljg0;)Lkg0;

    move-result-object v0

    invoke-static {v0}, Luh0;->n(Lkg0;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    invoke-virtual {p1, v4, v0}, LHw1;->a(Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    return-void

    :cond_5
    sget-object v0, LGw1;->d:Luq1;

    invoke-virtual {v3, p0}, Lgw2;->m(Ljg0;)Lkg0;

    move-result-object v0

    invoke-static {v0}, Luh0;->n(Lkg0;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    invoke-virtual {p1, v4, v0}, LHw1;->a(Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    return-void

    :cond_6
    sget-object v1, LGw1;->d:Luq1;

    invoke-virtual {v3, p0}, Lgw2;->m(Ljg0;)Lkg0;

    move-result-object v1

    invoke-static {p0, v1, v4}, Luh0;->F(Ljg0;Lkg0;Z)LGw1;

    move-result-object v1

    iget-object p1, p1, LHw1;->a:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-static {p1, v0, v4}, LLV1;->H(Lcom/facebook/react/bridge/ReactContext;IZ)Lcom/facebook/react/bridge/UIManager;

    move-result-object p1

    const-string v0, "null cannot be cast to non-null type com.facebook.react.fabric.FabricUIManager"

    invoke-static {p1, v0}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Lcom/facebook/react/fabric/FabricUIManager;

    invoke-virtual {p1}, Lcom/facebook/react/fabric/FabricUIManager;->getEventDispatcher()Lcom/facebook/react/uimanager/events/EventDispatcher;

    move-result-object p1

    invoke-interface {p1, v1}, Lcom/facebook/react/uimanager/events/EventDispatcher;->g(Ld20;)V

    return-void

    :cond_7
    sget-object v1, LGw1;->d:Luq1;

    invoke-virtual {v3, p0}, Lgw2;->m(Ljg0;)Lkg0;

    move-result-object v1

    invoke-static {p0, v1, v0}, Luh0;->F(Ljg0;Lkg0;Z)LGw1;

    move-result-object v0

    invoke-virtual {p1, v0}, LHw1;->b(Ld20;)V

    :cond_8
    :goto_2
    return-void
.end method

.method public h(II)V
    .locals 5

    iget-object v0, p0, Ljg0;->A:Lne1;

    if-eqz v0, :cond_8

    check-cast v0, LHw1;

    iget v1, p0, Ljg0;->d:I

    if-gez v1, :cond_0

    goto/16 :goto_2

    :cond_0
    const/4 v1, 0x0

    :goto_0
    const/16 v2, 0x9

    if-ge v1, v2, :cond_2

    sget-object v2, LIw1;->a:[Lgw2;

    aget-object v2, v2, v1

    invoke-virtual {v2}, Lgw2;->F()Ljava/lang/Class;

    move-result-object v3

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_1

    goto :goto_1

    :cond_1
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_2
    const/4 v2, 0x0

    :goto_1
    if-nez v2, :cond_3

    goto :goto_2

    :cond_3
    iget v1, p0, Ljg0;->j:I

    const/4 v3, 0x1

    if-eq v1, v3, :cond_6

    const/4 v3, 0x2

    const-string v4, "onGestureHandlerStateChange"

    if-eq v1, v3, :cond_5

    const/4 v3, 0x3

    if-eq v1, v3, :cond_5

    const/4 v3, 0x4

    if-eq v1, v3, :cond_4

    goto :goto_2

    :cond_4
    sget-object v1, LSw1;->d:Luq1;

    invoke-virtual {v2, p0}, Lgw2;->m(Ljg0;)Lkg0;

    move-result-object v1

    invoke-static {v1, p1, p2}, Laz0;->h(Lkg0;II)Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    invoke-virtual {v0, v4, p1}, LHw1;->a(Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    return-void

    :cond_5
    sget-object v1, LSw1;->d:Luq1;

    invoke-virtual {v2, p0}, Lgw2;->m(Ljg0;)Lkg0;

    move-result-object v1

    invoke-static {v1, p1, p2}, Laz0;->h(Lkg0;II)Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    invoke-virtual {v0, v4, p1}, LHw1;->a(Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    return-void

    :cond_6
    sget-object v1, LSw1;->d:Luq1;

    invoke-virtual {v2, p0}, Lgw2;->m(Ljg0;)Lkg0;

    move-result-object v1

    sget-object v2, LSw1;->d:Luq1;

    invoke-virtual {v2}, Luq1;->b()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LSw1;

    if-nez v2, :cond_7

    new-instance v2, LSw1;

    invoke-direct {v2}, Ld20;-><init>()V

    :cond_7
    iget-object v3, p0, Ljg0;->e:Landroid/view/View;

    invoke-static {v3}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v3}, LLV1;->F(Landroid/view/View;)I

    move-result v4

    invoke-virtual {v3}, Landroid/view/View;->getId()I

    move-result v3

    invoke-virtual {v2, v4, v3}, Ld20;->init(II)V

    iput-object v1, v2, LSw1;->a:Lkg0;

    iput p1, v2, LSw1;->b:I

    iput p2, v2, LSw1;->c:I

    invoke-virtual {v0, v2}, LHw1;->b(Ld20;)V

    :cond_8
    :goto_2
    return-void
.end method

.method public final i()V
    .locals 4

    iget-object v0, p0, Ljg0;->k:Lcom/facebook/react/bridge/WritableArray;

    if-eqz v0, :cond_5

    iget-object v0, p0, Ljg0;->A:Lne1;

    if-eqz v0, :cond_5

    check-cast v0, LHw1;

    iget v1, p0, Ljg0;->d:I

    if-gez v1, :cond_0

    goto :goto_0

    :cond_0
    iget v1, p0, Ljg0;->f:I

    const/4 v2, 0x2

    const/4 v3, 0x4

    if-eq v1, v2, :cond_1

    if-eq v1, v3, :cond_1

    if-eqz v1, :cond_1

    iget-object v1, p0, Ljg0;->e:Landroid/view/View;

    if-nez v1, :cond_1

    goto :goto_0

    :cond_1
    iget v1, p0, Ljg0;->j:I

    const/4 v2, 0x1

    if-eq v1, v2, :cond_3

    if-eq v1, v3, :cond_2

    goto :goto_0

    :cond_2
    sget-object v1, LTw1;->c:Luq1;

    invoke-static {p0}, Lbz0;->z(Ljg0;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v1

    const-string v2, "onGestureHandlerEvent"

    invoke-virtual {v0, v2, v1}, LHw1;->a(Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    return-void

    :cond_3
    sget-object v1, LTw1;->c:Luq1;

    invoke-virtual {v1}, Luq1;->b()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LTw1;

    if-nez v1, :cond_4

    new-instance v1, LTw1;

    invoke-direct {v1}, Ld20;-><init>()V

    :cond_4
    iget-object v2, p0, Ljg0;->e:Landroid/view/View;

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v2}, LLV1;->F(Landroid/view/View;)I

    move-result v3

    invoke-virtual {v2}, Landroid/view/View;->getId()I

    move-result v2

    invoke-virtual {v1, v3, v2}, Ld20;->init(II)V

    invoke-static {p0}, Lbz0;->z(Ljg0;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v2

    iput-object v2, v1, LTw1;->a:Lcom/facebook/react/bridge/WritableMap;

    iget-short v2, p0, Ljg0;->r:S

    iput-short v2, v1, LTw1;->b:S

    invoke-virtual {v0, v1}, LHw1;->b(Ld20;)V

    :cond_5
    :goto_0
    return-void
.end method

.method public final j(Landroid/view/MotionEvent;Landroid/view/MotionEvent;)V
    .locals 10

    const/4 v0, 0x0

    iput-object v0, p0, Ljg0;->k:Lcom/facebook/react/bridge/WritableArray;

    const/4 v0, 0x2

    iput v0, p0, Ljg0;->m:I

    invoke-virtual {p2}, Landroid/view/MotionEvent;->getRawX()F

    move-result v0

    invoke-virtual {p2}, Landroid/view/MotionEvent;->getX()F

    move-result v1

    sub-float/2addr v0, v1

    invoke-virtual {p2}, Landroid/view/MotionEvent;->getRawY()F

    move-result v1

    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    move-result v2

    sub-float/2addr v1, v2

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getPointerCount()I

    move-result v2

    const/4 v3, 0x0

    move v4, v3

    move v5, v4

    :goto_0
    if-ge v4, v2, :cond_2

    invoke-virtual {p1, v4}, Landroid/view/MotionEvent;->getPointerId(I)I

    move-result v6

    iget-object v7, p0, Ljg0;->o:[Lig0;

    aget-object v6, v7, v6

    if-nez v6, :cond_0

    goto :goto_1

    :cond_0
    iget v7, v6, Lig0;->b:F

    invoke-virtual {p1, v4}, Landroid/view/MotionEvent;->getX(I)F

    move-result v8

    cmpg-float v7, v7, v8

    if-nez v7, :cond_1

    iget v7, v6, Lig0;->c:F

    invoke-virtual {p1, v4}, Landroid/view/MotionEvent;->getY(I)F

    move-result v8

    cmpg-float v7, v7, v8

    if-nez v7, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {p1, v4}, Landroid/view/MotionEvent;->getX(I)F

    move-result v7

    iput v7, v6, Lig0;->b:F

    invoke-virtual {p1, v4}, Landroid/view/MotionEvent;->getY(I)F

    move-result v7

    iput v7, v6, Lig0;->c:F

    invoke-virtual {p2, v4}, Landroid/view/MotionEvent;->getX(I)F

    move-result v7

    add-float/2addr v7, v0

    iget-object v8, p0, Ljg0;->c:[I

    aget v9, v8, v3

    int-to-float v9, v9

    sub-float/2addr v7, v9

    iput v7, v6, Lig0;->d:F

    invoke-virtual {p2, v4}, Landroid/view/MotionEvent;->getY(I)F

    move-result v7

    add-float/2addr v7, v1

    const/4 v9, 0x1

    aget v8, v8, v9

    int-to-float v8, v8

    sub-float/2addr v7, v8

    iput v7, v6, Lig0;->e:F

    invoke-virtual {p0, v6}, Ljg0;->c(Lig0;)V

    add-int/lit8 v5, v5, 0x1

    :goto_1
    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_2
    if-lez v5, :cond_3

    invoke-virtual {p0}, Ljg0;->l()V

    invoke-virtual {p0}, Ljg0;->i()V

    :cond_3
    return-void
.end method

.method public final k()V
    .locals 2

    iget v0, p0, Ljg0;->f:I

    const/4 v1, 0x2

    if-eq v0, v1, :cond_1

    const/4 v1, 0x4

    if-ne v0, v1, :cond_0

    goto :goto_0

    :cond_0
    return-void

    :cond_1
    :goto_0
    const/4 v0, 0x5

    invoke-virtual {p0, v0}, Ljg0;->s(I)V

    return-void
.end method

.method public final l()V
    .locals 5

    const/4 v0, 0x0

    iput-object v0, p0, Ljg0;->l:Lcom/facebook/react/bridge/WritableArray;

    iget-object v0, p0, Ljg0;->o:[Lig0;

    array-length v1, v0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_2

    aget-object v3, v0, v2

    if-eqz v3, :cond_1

    iget-object v4, p0, Ljg0;->l:Lcom/facebook/react/bridge/WritableArray;

    if-nez v4, :cond_0

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createArray()Lcom/facebook/react/bridge/WritableArray;

    move-result-object v4

    iput-object v4, p0, Ljg0;->l:Lcom/facebook/react/bridge/WritableArray;

    :cond_0
    iget-object v4, p0, Ljg0;->l:Lcom/facebook/react/bridge/WritableArray;

    invoke-static {v4}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v3}, Ljg0;->f(Lig0;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v3

    invoke-interface {v4, v3}, Lcom/facebook/react/bridge/WritableArray;->pushMap(Lcom/facebook/react/bridge/ReadableMap;)V

    :cond_1
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_2
    return-void
.end method

.method public final m()V
    .locals 2

    iget v0, p0, Ljg0;->f:I

    const/4 v1, 0x4

    if-eq v0, v1, :cond_1

    if-eqz v0, :cond_1

    const/4 v1, 0x2

    if-ne v0, v1, :cond_0

    goto :goto_0

    :cond_0
    return-void

    :cond_1
    :goto_0
    invoke-virtual {p0}, Ljg0;->u()V

    const/4 v0, 0x1

    invoke-virtual {p0, v0}, Ljg0;->s(I)V

    return-void
.end method

.method public final o()F
    .locals 3

    iget v0, p0, Ljg0;->s:F

    iget v1, p0, Ljg0;->v:F

    add-float/2addr v0, v1

    iget-object v1, p0, Ljg0;->c:[I

    const/4 v2, 0x0

    aget v1, v1, v2

    int-to-float v1, v1

    sub-float/2addr v0, v1

    return v0
.end method

.method public final p()F
    .locals 3

    iget v0, p0, Ljg0;->t:F

    iget v1, p0, Ljg0;->w:F

    add-float/2addr v0, v1

    iget-object v1, p0, Ljg0;->c:[I

    const/4 v2, 0x1

    aget v1, v1, v2

    int-to-float v1, v1

    sub-float/2addr v0, v1

    return v0
.end method

.method public final q(Ljg0;)Z
    .locals 6

    const-string v0, "other"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Ljg0;->a:[I

    array-length v1, v0

    const/4 v2, 0x0

    move v3, v2

    :goto_0
    if-ge v3, v1, :cond_1

    aget v4, v0, v3

    const/4 v5, -0x1

    if-eq v4, v5, :cond_0

    iget-object v4, p1, Ljg0;->a:[I

    aget v4, v4, v3

    if-eq v4, v5, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_1
    return v2
.end method

.method public final r(Landroid/view/View;FF)Z
    .locals 12

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    instance-of v0, p1, Lcom/horcrux/svg/VirtualView;

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-nez v0, :cond_a

    instance-of v3, p1, Lcom/horcrux/svg/SvgView;

    if-eqz v3, :cond_0

    goto/16 :goto_4

    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    move-result v0

    int-to-float v0, v0

    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    move-result p1

    int-to-float p1, p1

    iget-object v3, p0, Ljg0;->q:[F

    const/4 v4, 0x0

    if-eqz v3, :cond_9

    aget v5, v3, v2

    aget v6, v3, v1

    const/4 v7, 0x2

    aget v7, v3, v7

    const/4 v8, 0x3

    aget v8, v3, v8

    invoke-static {v5}, Ljava/lang/Float;->isNaN(F)Z

    move-result v9

    if-nez v9, :cond_1

    sub-float v9, v4, v5

    goto :goto_0

    :cond_1
    move v9, v4

    :goto_0
    invoke-static {v6}, Ljava/lang/Float;->isNaN(F)Z

    move-result v10

    if-nez v10, :cond_2

    sub-float/2addr v4, v6

    :cond_2
    invoke-static {v7}, Ljava/lang/Float;->isNaN(F)Z

    move-result v10

    if-nez v10, :cond_3

    add-float/2addr v0, v7

    :cond_3
    invoke-static {v8}, Ljava/lang/Float;->isNaN(F)Z

    move-result v10

    if-nez v10, :cond_4

    add-float/2addr p1, v8

    :cond_4
    const/4 v10, 0x4

    aget v10, v3, v10

    const/4 v11, 0x5

    aget v3, v3, v11

    invoke-static {v10}, Ljava/lang/Float;->isNaN(F)Z

    move-result v11

    if-nez v11, :cond_6

    invoke-static {v5}, Ljava/lang/Float;->isNaN(F)Z

    move-result v5

    if-eqz v5, :cond_5

    sub-float v5, v0, v10

    move v9, v5

    goto :goto_1

    :cond_5
    invoke-static {v7}, Ljava/lang/Float;->isNaN(F)Z

    move-result v5

    if-eqz v5, :cond_6

    add-float/2addr v10, v9

    move v0, v10

    :cond_6
    :goto_1
    invoke-static {v3}, Ljava/lang/Float;->isNaN(F)Z

    move-result v5

    if-nez v5, :cond_8

    invoke-static {v6}, Ljava/lang/Float;->isNaN(F)Z

    move-result v5

    if-eqz v5, :cond_7

    sub-float v3, p1, v3

    move v4, v3

    goto :goto_2

    :cond_7
    invoke-static {v8}, Ljava/lang/Float;->isNaN(F)Z

    move-result v5

    if-eqz v5, :cond_8

    add-float/2addr v3, v4

    move p1, v3

    :cond_8
    :goto_2
    move v3, v4

    move v4, v9

    goto :goto_3

    :cond_9
    move v3, v4

    :goto_3
    cmpg-float v4, v4, p2

    if-gtz v4, :cond_15

    cmpg-float p2, p2, v0

    if-gtz p2, :cond_15

    cmpg-float p2, v3, p3

    if-gtz p2, :cond_15

    cmpg-float p1, p3, p1

    if-gtz p1, :cond_15

    goto/16 :goto_b

    :cond_a
    :goto_4
    if-eqz v0, :cond_b

    move-object v0, p1

    check-cast v0, Lcom/horcrux/svg/VirtualView;

    invoke-virtual {v0}, Lcom/horcrux/svg/VirtualView;->getSvgView()Lcom/horcrux/svg/SvgView;

    move-result-object v0

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    goto :goto_5

    :cond_b
    move-object v0, p1

    check-cast v0, Lcom/horcrux/svg/SvgView;

    :goto_5
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v3

    const-string v4, "getParent(...)"

    invoke-static {v3, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v4, v3, Lcom/horcrux/svg/VirtualView;

    if-nez v4, :cond_16

    instance-of v3, v3, Lcom/horcrux/svg/SvgView;

    if-eqz v3, :cond_c

    goto/16 :goto_c

    :cond_c
    filled-new-array {v2, v2}, [I

    move-result-object v3

    filled-new-array {v2, v2}, [I

    move-result-object v4

    invoke-virtual {p1, v3}, Landroid/view/View;->getLocationOnScreen([I)V

    invoke-virtual {v0, v4}, Landroid/view/View;->getLocationOnScreen([I)V

    aget v5, v3, v2

    int-to-float v5, v5

    add-float/2addr v5, p2

    aget v6, v4, v2

    int-to-float v6, v6

    sub-float/2addr v5, v6

    aget v3, v3, v1

    int-to-float v3, v3

    add-float/2addr v3, p3

    aget v4, v4, v1

    int-to-float v4, v4

    sub-float/2addr v3, v4

    invoke-virtual {v0, v5, v3}, Lcom/horcrux/svg/SvgView;->reactTagForTouch(FF)I

    move-result v0

    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result v3

    if-ne v3, v0, :cond_d

    move v3, v1

    goto :goto_6

    :cond_d
    move v3, v2

    :goto_6
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    move-result v4

    int-to-double v4, v4

    float-to-double v6, p2

    const-wide/16 v8, 0x0

    cmpg-double p2, v8, v6

    if-gtz p2, :cond_e

    cmpg-double p2, v6, v4

    if-gtz p2, :cond_e

    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    move-result p2

    int-to-double v4, p2

    float-to-double p2, p3

    cmpg-double v6, v8, p2

    if-gtz v6, :cond_e

    cmpg-double p2, p2, v4

    if-gtz p2, :cond_e

    move p2, v1

    goto :goto_7

    :cond_e
    move p2, v2

    :goto_7
    instance-of p3, p1, Lcom/horcrux/svg/SvgView;

    if-eqz p3, :cond_14

    check-cast p1, Landroid/view/ViewGroup;

    new-instance p3, Loi;

    const/16 v4, 0x8

    invoke-direct {p3, p1, v4}, Loi;-><init>(Ljava/lang/Object;I)V

    new-instance p1, LSB0;

    const/16 v4, 0x17

    invoke-direct {p1, v4}, LSB0;-><init>(I)V

    invoke-static {p3, p1}, LuQ1;->o0(LpQ1;Lkotlin/jvm/functions/Function1;)LPd2;

    move-result-object p1

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p3

    invoke-interface {p1}, LpQ1;->iterator()Ljava/util/Iterator;

    move-result-object p1

    const/4 v0, 0x0

    :goto_8
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_11

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    if-ltz v0, :cond_10

    invoke-virtual {p3, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_f

    goto :goto_9

    :cond_f
    add-int/lit8 v0, v0, 0x1

    goto :goto_8

    :cond_10
    invoke-static {}, LUv2;->p0()V

    const/4 p1, 0x0

    throw p1

    :cond_11
    const/4 v0, -0x1

    :goto_9
    if-ltz v0, :cond_12

    move p1, v1

    goto :goto_a

    :cond_12
    move p1, v2

    :goto_a
    if-nez v3, :cond_13

    if-eqz p1, :cond_15

    :cond_13
    if-eqz p2, :cond_15

    goto :goto_b

    :cond_14
    if-eqz v3, :cond_15

    if-eqz p2, :cond_15

    :goto_b
    return v1

    :cond_15
    return v2

    :cond_16
    :goto_c
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v3

    instance-of v3, v3, Lcom/horcrux/svg/VirtualView;

    if-eqz v3, :cond_17

    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    const-string v3, "null cannot be cast to non-null type com.horcrux.svg.VirtualView"

    invoke-static {v0, v3}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Lcom/horcrux/svg/VirtualView;

    invoke-virtual {v0}, Lcom/horcrux/svg/VirtualView;->getSvgView()Lcom/horcrux/svg/SvgView;

    move-result-object v0

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    goto/16 :goto_5

    :cond_17
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    const-string v3, "null cannot be cast to non-null type com.horcrux.svg.SvgView"

    invoke-static {v0, v3}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Lcom/horcrux/svg/SvgView;

    goto/16 :goto_5
.end method

.method public final s(I)V
    .locals 12

    invoke-static {}, Lcom/facebook/react/bridge/UiThreadUtil;->assertOnUiThread()V

    iget v0, p0, Ljg0;->f:I

    if-ne v0, p1, :cond_0

    return-void

    :cond_0
    iget v0, p0, Ljg0;->n:I

    const/4 v1, 0x0

    const/4 v2, 0x3

    const/4 v3, 0x5

    const/4 v4, 0x4

    const/4 v5, 0x1

    if-lez v0, :cond_4

    if-eq p1, v3, :cond_1

    if-eq p1, v2, :cond_1

    if-ne p1, v5, :cond_4

    :cond_1
    iput v4, p0, Ljg0;->m:I

    const/4 v0, 0x0

    iput-object v0, p0, Ljg0;->k:Lcom/facebook/react/bridge/WritableArray;

    invoke-virtual {p0}, Ljg0;->l()V

    iget-object v6, p0, Ljg0;->o:[Lig0;

    array-length v7, v6

    move v8, v1

    :goto_0
    if-ge v8, v7, :cond_3

    aget-object v9, v6, v8

    if-eqz v9, :cond_2

    invoke-virtual {p0, v9}, Ljg0;->c(Lig0;)V

    :cond_2
    add-int/lit8 v8, v8, 0x1

    goto :goto_0

    :cond_3
    iput v1, p0, Ljg0;->n:I

    array-length v7, v6

    invoke-static {v1, v7, v0, v6}, Lli;->q0(IILjava/lang/Object;[Ljava/lang/Object;)V

    invoke-virtual {p0}, Ljg0;->i()V

    :cond_4
    iget v0, p0, Ljg0;->f:I

    iput p1, p0, Ljg0;->f:I

    if-ne p1, v4, :cond_5

    sget-short v6, Ljg0;->K:S

    add-int/lit8 v7, v6, 0x1

    int-to-short v7, v7

    sput-short v7, Ljg0;->K:S

    iput-short v6, p0, Ljg0;->r:S

    :cond_5
    iget-object v6, p0, Ljg0;->z:Llg0;

    invoke-static {v6}, Lbz0;->n(Ljava/lang/Object;)V

    sget-object v7, Llg0;->o:Landroid/graphics/PointF;

    iget v7, v6, Llg0;->l:I

    add-int/2addr v7, v5

    iput v7, v6, Llg0;->l:I

    iget-boolean v7, p0, Ljg0;->G:Z

    if-eqz v7, :cond_7

    if-eq p1, v2, :cond_6

    if-ne p1, v5, :cond_7

    :cond_6
    iput-boolean v1, p0, Ljg0;->G:Z

    :cond_7
    invoke-static {p1}, LwN;->k(I)Z

    move-result v7

    const/4 v8, 0x2

    if-eqz v7, :cond_d

    iget-object v7, v6, Llg0;->f:Ljava/util/ArrayList;

    invoke-static {v7}, Ltz;->u1(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v7

    invoke-interface {v7}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :cond_8
    :goto_1
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_c

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljg0;

    invoke-static {v9, p0}, LwN;->m(Ljg0;Ljg0;)Z

    move-result v10

    if-eqz v10, :cond_8

    iget-object v10, v6, Llg0;->j:Ljava/util/HashSet;

    iget v11, v9, Ljg0;->d:I

    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    invoke-virtual {v10, v11}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_9

    goto :goto_1

    :cond_9
    if-ne p1, v3, :cond_b

    invoke-virtual {v9}, Ljg0;->e()V

    iget v10, v9, Ljg0;->f:I

    if-ne v10, v3, :cond_a

    invoke-virtual {v9, v2, v8}, Ljg0;->h(II)V

    :cond_a
    iput-boolean v1, v9, Ljg0;->G:Z

    goto :goto_1

    :cond_b
    invoke-virtual {v6, v9}, Llg0;->m(Ljg0;)V

    goto :goto_1

    :cond_c
    invoke-virtual {v6}, Llg0;->a()V

    :cond_d
    if-ne p1, v4, :cond_e

    invoke-virtual {v6, p0}, Llg0;->m(Ljg0;)V

    goto :goto_3

    :cond_e
    if-eq v0, v4, :cond_11

    if-ne v0, v3, :cond_f

    goto :goto_2

    :cond_f
    if-nez v0, :cond_10

    if-eq p1, v2, :cond_14

    :cond_10
    invoke-virtual {p0, p1, v0}, Ljg0;->h(II)V

    goto :goto_3

    :cond_11
    :goto_2
    iget-boolean v1, p0, Ljg0;->F:Z

    if-eqz v1, :cond_12

    invoke-virtual {p0, p1, v0}, Ljg0;->h(II)V

    goto :goto_3

    :cond_12
    if-eq p1, v2, :cond_13

    if-ne p1, v5, :cond_14

    :cond_13
    invoke-virtual {p0, p1, v8}, Ljg0;->h(II)V

    :cond_14
    :goto_3
    iget p1, v6, Llg0;->l:I

    sub-int/2addr p1, v5

    iput p1, v6, Llg0;->l:I

    iget-boolean v0, v6, Llg0;->k:Z

    if-nez v0, :cond_16

    if-eqz p1, :cond_15

    goto :goto_4

    :cond_15
    invoke-virtual {v6}, Llg0;->b()V

    goto :goto_5

    :cond_16
    :goto_4
    iput-boolean v5, v6, Llg0;->m:Z

    :goto_5
    invoke-virtual {p0}, Ljg0;->z()V

    return-void
.end method

.method public t()V
    .locals 0

    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 4

    iget-object v0, p0, Ljg0;->e:Landroid/view/View;

    if-nez v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v0

    :goto_0
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v1

    iget v2, p0, Ljg0;->d:I

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "@["

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, "]:"

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public u()V
    .locals 0

    return-void
.end method

.method public abstract v(Landroid/view/MotionEvent;Landroid/view/MotionEvent;)V
.end method

.method public w(Landroid/view/MotionEvent;Landroid/view/MotionEvent;)V
    .locals 0

    const-string p1, "sourceEvent"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public x()V
    .locals 0

    return-void
.end method

.method public y()V
    .locals 0

    return-void
.end method

.method public z()V
    .locals 0

    return-void
.end method
