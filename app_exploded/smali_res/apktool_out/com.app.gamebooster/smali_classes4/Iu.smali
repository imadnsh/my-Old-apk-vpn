.class public final synthetic LIu;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnLayoutChangeListener;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    iput p2, p0, LIu;->a:I

    iput-object p1, p0, LIu;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onLayoutChange(Landroid/view/View;IIIIIIII)V
    .locals 10

    iget v0, p0, LIu;->a:I

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x2

    const/4 v4, 0x1

    iget-object v5, p0, LIu;->b:Ljava/lang/Object;

    packed-switch v0, :pswitch_data_0

    check-cast v5, Lio/sentry/android/replay/E;

    sub-int p2, p4, p2

    sub-int p3, p5, p3

    sub-int v0, p8, p6

    sub-int v1, p9, p7

    if-ne p2, v0, :cond_0

    if-ne p3, v1, :cond_0

    goto :goto_0

    :cond_0
    iget-object p2, v5, Lio/sentry/android/replay/E;->g:Ljava/util/ArrayList;

    invoke-static {p2}, Ltz;->b1(Ljava/util/List;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/ref/WeakReference;

    if-eqz p2, :cond_1

    invoke-virtual {p2}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object p2

    move-object v2, p2

    check-cast v2, Landroid/view/View;

    :cond_1
    invoke-static {p1, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_2

    goto :goto_0

    :cond_2
    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v5, p1}, Lio/sentry/android/replay/E;->e(Landroid/view/View;)V

    :goto_0
    return-void

    :pswitch_0
    check-cast v5, Lsp1;

    iget-object p3, v5, Lsp1;->a:Lnp1;

    invoke-virtual {p3}, Landroid/view/View;->getWidth()I

    move-result v0

    invoke-virtual {p3}, Landroid/view/View;->getPaddingLeft()I

    move-result v2

    sub-int/2addr v0, v2

    invoke-virtual {p3}, Landroid/view/View;->getPaddingRight()I

    move-result v2

    sub-int/2addr v0, v2

    invoke-virtual {p3}, Landroid/view/View;->getHeight()I

    move-result v2

    invoke-virtual {p3}, Landroid/view/View;->getPaddingBottom()I

    move-result v6

    sub-int/2addr v2, v6

    invoke-virtual {p3}, Landroid/view/View;->getPaddingTop()I

    move-result p3

    sub-int/2addr v2, p3

    iget-object p3, v5, Lsp1;->c:Landroid/view/ViewGroup;

    invoke-static {p3}, Lsp1;->c(Landroid/view/View;)I

    move-result v6

    if-eqz p3, :cond_3

    invoke-virtual {p3}, Landroid/view/View;->getPaddingLeft()I

    move-result v7

    invoke-virtual {p3}, Landroid/view/View;->getPaddingRight()I

    move-result v8

    add-int/2addr v8, v7

    goto :goto_1

    :cond_3
    move v8, v1

    :goto_1
    sub-int/2addr v6, v8

    if-nez p3, :cond_4

    move v7, v1

    goto :goto_2

    :cond_4
    invoke-virtual {p3}, Landroid/view/View;->getHeight()I

    move-result v7

    invoke-virtual {p3}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v8

    instance-of v9, v8, Landroid/view/ViewGroup$MarginLayoutParams;

    if-eqz v9, :cond_5

    check-cast v8, Landroid/view/ViewGroup$MarginLayoutParams;

    iget v9, v8, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    iget v8, v8, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    add-int/2addr v9, v8

    add-int/2addr v7, v9

    :cond_5
    :goto_2
    if-eqz p3, :cond_6

    invoke-virtual {p3}, Landroid/view/View;->getPaddingTop()I

    move-result v8

    invoke-virtual {p3}, Landroid/view/View;->getPaddingBottom()I

    move-result p3

    add-int/2addr p3, v8

    goto :goto_3

    :cond_6
    move p3, v1

    :goto_3
    sub-int/2addr v7, p3

    iget-object p3, v5, Lsp1;->i:Landroid/view/ViewGroup;

    invoke-static {p3}, Lsp1;->c(Landroid/view/View;)I

    move-result p3

    iget-object v8, v5, Lsp1;->k:Landroid/view/View;

    invoke-static {v8}, Lsp1;->c(Landroid/view/View;)I

    move-result v8

    add-int/2addr v8, p3

    invoke-static {v6, v8}, Ljava/lang/Math;->max(II)I

    move-result p3

    iget-object v6, v5, Lsp1;->d:Landroid/view/ViewGroup;

    if-nez v6, :cond_7

    move v8, v1

    goto :goto_4

    :cond_7
    invoke-virtual {v6}, Landroid/view/View;->getHeight()I

    move-result v8

    invoke-virtual {v6}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v6

    instance-of v9, v6, Landroid/view/ViewGroup$MarginLayoutParams;

    if-eqz v9, :cond_8

    check-cast v6, Landroid/view/ViewGroup$MarginLayoutParams;

    iget v9, v6, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    iget v6, v6, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    add-int/2addr v9, v6

    add-int/2addr v8, v9

    :cond_8
    :goto_4
    mul-int/2addr v8, v3

    add-int/2addr v8, v7

    if-le v0, p3, :cond_a

    if-gt v2, v8, :cond_9

    goto :goto_5

    :cond_9
    move p3, v1

    goto :goto_6

    :cond_a
    :goto_5
    move p3, v4

    :goto_6
    iget-boolean v0, v5, Lsp1;->A:Z

    if-eq v0, p3, :cond_b

    iput-boolean p3, v5, Lsp1;->A:Z

    new-instance p3, Lop1;

    invoke-direct {p3, v5, v4}, Lop1;-><init>(Lsp1;I)V

    invoke-virtual {p1, p3}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    :cond_b
    sub-int p2, p4, p2

    sub-int p3, p8, p6

    if-eq p2, p3, :cond_c

    move v1, v4

    :cond_c
    iget-boolean p2, v5, Lsp1;->A:Z

    if-nez p2, :cond_d

    if-eqz v1, :cond_d

    new-instance p2, Lop1;

    invoke-direct {p2, v5, v3}, Lop1;-><init>(Lsp1;I)V

    invoke-virtual {p1, p2}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    :cond_d
    return-void

    :pswitch_1
    check-cast v5, Lnp1;

    iget v0, v5, Lnp1;->l:I

    iget-object v1, v5, Lnp1;->k:Landroid/widget/PopupWindow;

    sub-int p2, p4, p2

    sub-int p3, p5, p3

    sub-int v2, p8, p6

    sub-int v3, p9, p7

    if-ne p2, v2, :cond_e

    if-eq p3, v3, :cond_f

    :cond_e
    invoke-virtual {v1}, Landroid/widget/PopupWindow;->isShowing()Z

    move-result p2

    if-eqz p2, :cond_f

    invoke-virtual {v5}, Lnp1;->q()V

    invoke-virtual {v5}, Landroid/view/View;->getWidth()I

    move-result p2

    invoke-virtual {v1}, Landroid/widget/PopupWindow;->getWidth()I

    move-result p3

    sub-int/2addr p2, p3

    sub-int/2addr p2, v0

    invoke-virtual {v1}, Landroid/widget/PopupWindow;->getHeight()I

    move-result p3

    neg-int p3, p3

    sub-int/2addr p3, v0

    const/4 v0, -0x1

    const/4 v2, -0x1

    move p4, p2

    move p5, p3

    move/from16 p6, v0

    move-object p2, v1

    move/from16 p7, v2

    move-object p3, p1

    invoke-virtual/range {p2 .. p7}, Landroid/widget/PopupWindow;->update(Landroid/view/View;IIII)V

    :cond_f
    return-void

    :pswitch_2
    check-cast v5, Lcom/app/gamebooster/features/overlay/OverlayService;

    sget p1, Lcom/app/gamebooster/features/overlay/OverlayService;->t:I

    invoke-virtual {v5}, Lcom/app/gamebooster/features/overlay/OverlayService;->a()V

    return-void

    :pswitch_3
    check-cast v5, LIp;

    iget-object p1, v5, Ld71;->r:Landroid/view/View;

    iget-object v0, v5, Ld71;->t:Landroid/widget/ImageView;

    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    move-result v6

    if-nez v6, :cond_10

    iget-object v6, v5, Ld71;->a0:LOl;

    if-eqz v6, :cond_10

    new-instance v7, Landroid/graphics/Rect;

    invoke-direct {v7}, Landroid/graphics/Rect;-><init>()V

    invoke-virtual {v0, v7}, Landroid/view/View;->getDrawingRect(Landroid/graphics/Rect;)V

    invoke-virtual {v6, v7}, Landroid/graphics/drawable/Drawable;->setBounds(Landroid/graphics/Rect;)V

    invoke-virtual {v6, v0, v2}, LOl;->k(Landroid/view/View;Landroid/widget/FrameLayout;)V

    :cond_10
    iget-object v0, v5, Ld71;->q:Landroid/widget/LinearLayout;

    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    check-cast v0, Landroid/widget/FrameLayout$LayoutParams;

    sub-int p2, p4, p2

    iget v2, v0, Landroid/widget/FrameLayout$LayoutParams;->rightMargin:I

    add-int/2addr p2, v2

    iget v2, v0, Landroid/widget/FrameLayout$LayoutParams;->leftMargin:I

    add-int/2addr p2, v2

    sub-int p3, p5, p3

    iget v2, v0, Landroid/widget/FrameLayout$LayoutParams;->topMargin:I

    add-int/2addr p3, v2

    iget v0, v0, Landroid/widget/FrameLayout$LayoutParams;->bottomMargin:I

    add-int/2addr p3, v0

    iget v0, v5, Ld71;->b0:I

    if-ne v0, v4, :cond_13

    iget v0, v5, Ld71;->S:I

    const/4 v2, -0x2

    if-ne v0, v2, :cond_13

    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    check-cast v0, Landroid/widget/FrameLayout$LayoutParams;

    iget v6, v5, Ld71;->S:I

    if-ne v6, v2, :cond_11

    invoke-virtual {p1}, Landroid/view/View;->getMeasuredWidth()I

    move-result v2

    if-eq v2, p2, :cond_11

    iget v1, v5, Ld71;->Q:I

    invoke-virtual {v5}, Landroid/view/View;->getMeasuredWidth()I

    move-result v2

    iget v5, v5, Ld71;->V:I

    mul-int/2addr v5, v3

    sub-int/2addr v2, v5

    invoke-static {v1, v2}, Ljava/lang/Math;->min(II)I

    move-result v1

    invoke-static {p2, v1}, Ljava/lang/Math;->max(II)I

    move-result p2

    iput p2, v0, Landroid/widget/FrameLayout$LayoutParams;->width:I

    move v1, v4

    :cond_11
    invoke-virtual {p1}, Landroid/view/View;->getMeasuredHeight()I

    move-result p2

    if-ge p2, p3, :cond_12

    iput p3, v0, Landroid/widget/FrameLayout$LayoutParams;->height:I

    goto :goto_7

    :cond_12
    move v4, v1

    :goto_7
    if-eqz v4, :cond_13

    invoke-virtual {p1, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    :cond_13
    return-void

    :pswitch_4
    check-cast v5, Lwb0;

    invoke-virtual {v5}, Lwb0;->c()V

    return-void

    :pswitch_5
    check-cast v5, Lcom/google/android/material/carousel/CarouselLayoutManager;

    sub-int p2, p4, p2

    sub-int v1, p8, p6

    if-ne p2, v1, :cond_14

    sub-int p2, p5, p3

    sub-int p3, p9, p7

    if-eq p2, p3, :cond_15

    :cond_14
    new-instance p2, Lk5;

    const/16 p3, 0xe

    invoke-direct {p2, v5, p3}, Lk5;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {p1, p2}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    :cond_15
    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
