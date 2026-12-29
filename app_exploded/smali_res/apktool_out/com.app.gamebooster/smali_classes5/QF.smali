.class public final LQF;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/ViewTreeObserver$OnPreDrawListener;


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LWo2;)V
    .locals 1

    const/4 v0, 0x3

    iput v0, p0, LQF;->a:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, LQF;->b:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LQF;->a:I

    iput-object p1, p0, LQF;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onPreDraw()Z
    .locals 17

    move-object/from16 v0, p0

    iget v1, v0, LQF;->a:I

    packed-switch v1, :pswitch_data_0

    const/4 v1, 0x2

    const-string v2, "ViewTarget"

    invoke-static {v2, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result v1

    if-eqz v1, :cond_0

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v3, "OnGlobalLayoutListener called attachStateListener="

    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v2, v1}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    :cond_0
    iget-object v1, v0, LQF;->b:Ljava/lang/Object;

    check-cast v1, Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LWo2;

    if-eqz v1, :cond_8

    iget-object v2, v1, LWo2;->b:Ljava/util/ArrayList;

    iget-object v3, v1, LWo2;->a:Landroid/view/View;

    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v4

    if-eqz v4, :cond_1

    goto/16 :goto_2

    :cond_1
    invoke-virtual {v3}, Landroid/view/View;->getPaddingLeft()I

    move-result v4

    invoke-virtual {v3}, Landroid/view/View;->getPaddingRight()I

    move-result v5

    add-int/2addr v5, v4

    invoke-virtual {v3}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v4

    const/4 v6, 0x0

    if-eqz v4, :cond_2

    iget v4, v4, Landroid/view/ViewGroup$LayoutParams;->width:I

    goto :goto_0

    :cond_2
    move v4, v6

    :goto_0
    invoke-virtual {v3}, Landroid/view/View;->getWidth()I

    move-result v7

    invoke-virtual {v1, v7, v4, v5}, LWo2;->a(III)I

    move-result v4

    invoke-virtual {v3}, Landroid/view/View;->getPaddingTop()I

    move-result v5

    invoke-virtual {v3}, Landroid/view/View;->getPaddingBottom()I

    move-result v7

    add-int/2addr v7, v5

    invoke-virtual {v3}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v5

    if-eqz v5, :cond_3

    iget v6, v5, Landroid/view/ViewGroup$LayoutParams;->height:I

    :cond_3
    invoke-virtual {v3}, Landroid/view/View;->getHeight()I

    move-result v5

    invoke-virtual {v1, v5, v6, v7}, LWo2;->a(III)I

    move-result v5

    const/high16 v6, -0x80000000

    if-gtz v4, :cond_4

    if-ne v4, v6, :cond_8

    :cond_4
    if-gtz v5, :cond_5

    if-ne v5, v6, :cond_8

    :cond_5
    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    invoke-virtual {v6}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :goto_1
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_6

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LzV1;

    check-cast v7, LWU1;

    invoke-virtual {v7, v4, v5}, LWU1;->l(II)V

    goto :goto_1

    :cond_6
    invoke-virtual {v3}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object v3

    invoke-virtual {v3}, Landroid/view/ViewTreeObserver;->isAlive()Z

    move-result v4

    if-eqz v4, :cond_7

    iget-object v4, v1, LWo2;->c:LQF;

    invoke-virtual {v3, v4}, Landroid/view/ViewTreeObserver;->removeOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V

    :cond_7
    const/4 v3, 0x0

    iput-object v3, v1, LWo2;->c:LQF;

    invoke-virtual {v2}, Ljava/util/ArrayList;->clear()V

    :cond_8
    :goto_2
    const/4 v1, 0x1

    return v1

    :pswitch_0
    sget-boolean v1, LpY1;->a:Z

    if-eqz v1, :cond_9

    const/4 v1, 0x0

    goto :goto_3

    :cond_9
    iget-object v1, v0, LQF;->b:Ljava/lang/Object;

    check-cast v1, Landroid/view/View;

    invoke-virtual {v1}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object v1

    invoke-virtual {v1, v0}, Landroid/view/ViewTreeObserver;->removeOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V

    const/4 v1, 0x1

    :goto_3
    return v1

    :pswitch_1
    iget-object v1, v0, LQF;->b:Ljava/lang/Object;

    check-cast v1, Lb00;

    iget-object v2, v1, Lb00;->d:Ljava/lang/Object;

    check-cast v2, Landroid/widget/EditText;

    invoke-virtual {v2}, Landroid/widget/TextView;->getSelectionStart()I

    move-result v3

    invoke-virtual {v2}, Landroid/widget/TextView;->getSelectionEnd()I

    move-result v4

    invoke-virtual {v2}, Landroid/view/View;->getHeight()I

    move-result v5

    invoke-virtual {v2}, Landroid/widget/TextView;->getLayout()Landroid/text/Layout;

    move-result-object v6

    if-nez v6, :cond_a

    goto/16 :goto_6

    :cond_a
    iget v7, v1, Lb00;->a:I

    if-ne v7, v3, :cond_b

    iget v7, v1, Lb00;->b:I

    if-ne v7, v4, :cond_b

    iget v7, v1, Lb00;->c:I

    if-eq v7, v5, :cond_10

    :cond_b
    iput v3, v1, Lb00;->a:I

    iput v4, v1, Lb00;->b:I

    iput v5, v1, Lb00;->c:I

    invoke-static {v3, v4}, Ljava/lang/Math;->min(II)I

    move-result v7

    invoke-static {v3, v4}, Ljava/lang/Math;->max(II)I

    move-result v8

    invoke-virtual {v6, v7}, Landroid/text/Layout;->getLineForOffset(I)I

    move-result v9

    invoke-virtual {v6, v9}, Landroid/text/Layout;->getLineTop(I)I

    move-result v9

    invoke-virtual {v6}, Landroid/text/Layout;->getHeight()I

    move-result v10

    sget v11, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v12, 0x1d

    const/4 v13, 0x0

    if-lt v11, v12, :cond_c

    invoke-static {v2}, LBB1;->g(Landroid/widget/EditText;)Landroid/graphics/drawable/Drawable;

    move-result-object v11

    if-eqz v11, :cond_c

    invoke-virtual {v11}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    move-result v13

    :cond_c
    invoke-virtual {v2}, Landroid/widget/TextView;->getGravity()I

    move-result v11

    and-int/lit8 v11, v11, 0x70

    invoke-virtual {v2}, Landroid/view/View;->getPaddingTop()I

    move-result v12

    invoke-virtual {v2}, Landroid/view/View;->getPaddingBottom()I

    move-result v14

    add-int/2addr v14, v12

    invoke-virtual {v2}, Landroid/widget/TextView;->getLineHeight()I

    move-result v12

    div-int/lit8 v12, v12, 0x2

    sub-int/2addr v5, v14

    if-gt v10, v5, :cond_f

    const/16 v14, 0x10

    if-eq v11, v14, :cond_e

    const/16 v14, 0x50

    if-eq v11, v14, :cond_d

    invoke-virtual {v2}, Landroid/view/View;->getPaddingTop()I

    move-result v5

    :goto_4
    add-int/2addr v5, v12

    goto :goto_5

    :cond_d
    invoke-virtual {v2}, Landroid/view/View;->getPaddingTop()I

    move-result v11

    sub-int/2addr v5, v10

    add-int/2addr v5, v11

    goto :goto_4

    :cond_e
    sub-int/2addr v5, v10

    div-int/lit8 v5, v5, 0x2

    invoke-virtual {v2}, Landroid/view/View;->getPaddingTop()I

    move-result v10

    add-int/2addr v10, v5

    add-int v5, v10, v12

    goto :goto_5

    :cond_f
    invoke-virtual {v2}, Landroid/view/View;->getPaddingTop()I

    move-result v5

    goto :goto_4

    :goto_5
    invoke-virtual {v6, v7}, Landroid/text/Layout;->getPrimaryHorizontal(I)F

    move-result v7

    add-int/2addr v9, v5

    invoke-virtual {v2}, Landroid/view/View;->getScrollY()I

    move-result v10

    sub-int/2addr v9, v10

    int-to-float v9, v9

    invoke-virtual {v6, v8}, Landroid/text/Layout;->getLineForOffset(I)I

    move-result v10

    invoke-virtual {v6, v8}, Landroid/text/Layout;->getPrimaryHorizontal(I)F

    move-result v8

    invoke-virtual {v6, v10}, Landroid/text/Layout;->getLineBottom(I)I

    move-result v6

    int-to-float v10, v13

    add-float/2addr v8, v10

    add-int/2addr v6, v5

    invoke-virtual {v2}, Landroid/view/View;->getScrollY()I

    move-result v2

    sub-int/2addr v6, v2

    int-to-float v2, v6

    iget-object v1, v1, Lb00;->e:Ljava/lang/Object;

    move-object v10, v1

    check-cast v10, LKe0;

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    invoke-static {v7}, LsC2;->B(F)D

    move-result-wide v3

    invoke-static {v3, v4}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v13

    invoke-static {v9}, LsC2;->B(F)D

    move-result-wide v3

    invoke-static {v3, v4}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v14

    invoke-static {v8}, LsC2;->B(F)D

    move-result-wide v3

    invoke-static {v3, v4}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v15

    invoke-static {v2}, LsC2;->B(F)D

    move-result-wide v1

    invoke-static {v1, v2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v16

    invoke-interface/range {v10 .. v16}, LKe0;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_10
    :goto_6
    const/4 v1, 0x1

    return v1

    :pswitch_2
    iget-object v1, v0, LQF;->b:Ljava/lang/Object;

    check-cast v1, Landroidx/coordinatorlayout/widget/CoordinatorLayout;

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, Landroidx/coordinatorlayout/widget/CoordinatorLayout;->p(I)V

    const/4 v1, 0x1

    return v1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
