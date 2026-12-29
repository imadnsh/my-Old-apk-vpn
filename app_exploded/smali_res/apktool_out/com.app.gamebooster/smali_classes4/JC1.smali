.class public final LJC1;
.super Lvy1;
.source "SourceFile"


# static fields
.field public static final synthetic y:I


# instance fields
.field public final x:LIC1;


# direct methods
.method public constructor <init>(Landroid/view/View;IZ)V
    .locals 1

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p1, p2, p3}, Lvy1;-><init>(Landroid/view/View;IZ)V

    iget-object p1, p0, Lvy1;->q:Landroid/view/View;

    const p2, 0x7f0a0036

    invoke-virtual {p1, p2}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LIC1;

    iput-object p1, p0, LJC1;->x:LIC1;

    return-void
.end method


# virtual methods
.method public final D(II)Ljava/lang/Object;
    .locals 3

    invoke-virtual {p0}, LJC1;->F()Landroid/text/Spanned;

    move-result-object v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return-object v1

    :cond_0
    const-class v2, Landroid/text/style/ClickableSpan;

    invoke-interface {v0, p1, p2, v2}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    move-result-object p1

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    array-length p2, p1

    if-nez p2, :cond_1

    return-object v1

    :cond_1
    const/4 p2, 0x0

    aget-object p1, p1, p2

    return-object p1
.end method

.method public final E()Landroid/text/Layout;
    .locals 3

    iget-object v0, p0, Lvy1;->q:Landroid/view/View;

    instance-of v1, v0, Lcom/facebook/react/views/text/PreparedLayoutTextView;

    const/4 v2, 0x0

    if-eqz v1, :cond_1

    const-string v1, "null cannot be cast to non-null type com.facebook.react.views.text.PreparedLayoutTextView"

    invoke-static {v0, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Lcom/facebook/react/views/text/PreparedLayoutTextView;

    invoke-virtual {v0}, Lcom/facebook/react/views/text/PreparedLayoutTextView;->getPreparedLayout()Lcom/facebook/react/views/text/PreparedLayout;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v0, v0, Lcom/facebook/react/views/text/PreparedLayout;->a:Landroid/text/Layout;

    return-object v0

    :cond_0
    return-object v2

    :cond_1
    instance-of v1, v0, Landroid/widget/TextView;

    if-eqz v1, :cond_2

    const-string v1, "null cannot be cast to non-null type android.widget.TextView"

    invoke-static {v0, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Landroid/widget/TextView;

    invoke-virtual {v0}, Landroid/widget/TextView;->getLayout()Landroid/text/Layout;

    move-result-object v0

    return-object v0

    :cond_2
    return-object v2
.end method

.method public final F()Landroid/text/Spanned;
    .locals 3

    iget-object v0, p0, Lvy1;->q:Landroid/view/View;

    instance-of v1, v0, Lcom/facebook/react/views/text/PreparedLayoutTextView;

    const/4 v2, 0x0

    if-eqz v1, :cond_2

    check-cast v0, Lcom/facebook/react/views/text/PreparedLayoutTextView;

    invoke-virtual {v0}, Lcom/facebook/react/views/text/PreparedLayoutTextView;->getPreparedLayout()Lcom/facebook/react/views/text/PreparedLayout;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v0, v0, Lcom/facebook/react/views/text/PreparedLayout;->a:Landroid/text/Layout;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/text/Layout;->getText()Ljava/lang/CharSequence;

    move-result-object v0

    goto :goto_0

    :cond_0
    move-object v0, v2

    :goto_0
    instance-of v1, v0, Landroid/text/Spanned;

    if-eqz v1, :cond_1

    check-cast v0, Landroid/text/Spanned;

    return-object v0

    :cond_1
    return-object v2

    :cond_2
    instance-of v1, v0, Landroid/widget/TextView;

    if-eqz v1, :cond_3

    check-cast v0, Landroid/widget/TextView;

    invoke-virtual {v0}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    move-result-object v0

    instance-of v1, v0, Landroid/text/Spanned;

    if-eqz v1, :cond_3

    check-cast v0, Landroid/text/Spanned;

    return-object v0

    :cond_3
    return-object v2
.end method

.method public final b(Landroid/view/View;)LO5;
    .locals 1

    const-string v0, "host"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LJC1;->x:LIC1;

    if-eqz v0, :cond_0

    invoke-virtual {p0, p1}, Lvy1;->C(Landroid/view/View;)Lx8;

    move-result-object p1

    return-object p1

    :cond_0
    const/4 p1, 0x0

    return-object p1
.end method

.method public final d(LY2;Landroid/view/View;)V
    .locals 1

    const-string v0, "host"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-super {p0, p1, p2}, Lvy1;->d(LY2;Landroid/view/View;)V

    instance-of v0, p2, Lcom/facebook/react/views/text/PreparedLayoutTextView;

    if-eqz v0, :cond_0

    check-cast p2, Lcom/facebook/react/views/text/PreparedLayoutTextView;

    invoke-virtual {p2}, Lcom/facebook/react/views/text/PreparedLayoutTextView;->getText()Ljava/lang/CharSequence;

    move-result-object p2

    invoke-virtual {p1, p2}, LY2;->v(Ljava/lang/CharSequence;)V

    :cond_0
    return-void
.end method

.method public final n(FF)I
    .locals 3

    iget-object v0, p0, LJC1;->x:LIC1;

    if-nez v0, :cond_0

    goto/16 :goto_1

    :cond_0
    iget-object v0, v0, LIC1;->a:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v1

    if-eqz v1, :cond_7

    iget-object v1, p0, Lvy1;->q:Landroid/view/View;

    instance-of v2, v1, Landroid/widget/TextView;

    if-nez v2, :cond_1

    instance-of v2, v1, Lcom/facebook/react/views/text/PreparedLayoutTextView;

    if-nez v2, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {v1}, Landroid/view/View;->getPaddingLeft()I

    move-result v2

    int-to-float v2, v2

    sub-float/2addr p1, v2

    invoke-virtual {v1}, Landroid/view/View;->getPaddingTop()I

    move-result v2

    int-to-float v2, v2

    sub-float/2addr p2, v2

    invoke-virtual {v1}, Landroid/view/View;->getScrollX()I

    move-result v2

    int-to-float v2, v2

    add-float/2addr p1, v2

    invoke-virtual {v1}, Landroid/view/View;->getScrollY()I

    move-result v1

    int-to-float v1, v1

    add-float/2addr p2, v1

    invoke-virtual {p0}, LJC1;->E()Landroid/text/Layout;

    move-result-object v1

    if-nez v1, :cond_2

    goto :goto_1

    :cond_2
    float-to-int p2, p2

    invoke-virtual {v1, p2}, Landroid/text/Layout;->getLineForVertical(I)I

    move-result p2

    invoke-virtual {v1, p2, p1}, Landroid/text/Layout;->getOffsetForHorizontal(IF)I

    move-result p1

    invoke-virtual {p0, p1, p1}, LJC1;->D(II)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/text/style/ClickableSpan;

    if-nez p1, :cond_3

    goto :goto_1

    :cond_3
    invoke-virtual {p0}, LJC1;->F()Landroid/text/Spanned;

    move-result-object p2

    if-nez p2, :cond_4

    goto :goto_1

    :cond_4
    invoke-interface {p2, p1}, Landroid/text/Spanned;->getSpanStart(Ljava/lang/Object;)I

    move-result v1

    invoke-interface {p2, p1}, Landroid/text/Spanned;->getSpanEnd(Ljava/lang/Object;)I

    move-result p1

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :cond_5
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_6

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LHC1;

    iget v2, v0, LHC1;->b:I

    if-ne v2, v1, :cond_5

    iget v2, v0, LHC1;->c:I

    if-ne v2, p1, :cond_5

    goto :goto_0

    :cond_6
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_7

    iget p1, v0, LHC1;->d:I

    return p1

    :cond_7
    :goto_1
    const/high16 p1, -0x80000000

    return p1
.end method

.method public final o(Ljava/util/ArrayList;)V
    .locals 3

    iget-object v0, p0, LJC1;->x:LIC1;

    if-nez v0, :cond_0

    goto :goto_1

    :cond_0
    iget-object v0, v0, LIC1;->a:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_1
    :goto_1
    return-void
.end method

.method public final s(II)Z
    .locals 1

    iget-object v0, p0, LJC1;->x:LIC1;

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v0, p1}, LIC1;->a(I)LHC1;

    move-result-object p1

    if-nez p1, :cond_1

    goto :goto_0

    :cond_1
    iget v0, p1, LHC1;->b:I

    iget p1, p1, LHC1;->c:I

    invoke-virtual {p0, v0, p1}, LJC1;->D(II)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/text/style/ClickableSpan;

    if-nez p1, :cond_2

    goto :goto_0

    :cond_2
    const/16 v0, 0x10

    if-ne p2, v0, :cond_3

    iget-object p2, p0, Lvy1;->q:Landroid/view/View;

    invoke-virtual {p1, p2}, Landroid/text/style/ClickableSpan;->onClick(Landroid/view/View;)V

    const/4 p1, 0x1

    return p1

    :cond_3
    :goto_0
    const/4 p1, 0x0

    return p1
.end method

.method public final u(ILY2;)V
    .locals 18

    move-object/from16 v0, p0

    move-object/from16 v1, p2

    const-string v2, ""

    const/4 v3, 0x1

    const/4 v4, 0x0

    iget-object v5, v0, LJC1;->x:LIC1;

    if-nez v5, :cond_0

    invoke-virtual {v1, v2}, LY2;->r(Ljava/lang/CharSequence;)V

    new-instance v2, Landroid/graphics/Rect;

    invoke-direct {v2, v4, v4, v3, v3}, Landroid/graphics/Rect;-><init>(IIII)V

    invoke-virtual {v1, v2}, LY2;->k(Landroid/graphics/Rect;)V

    return-void

    :cond_0
    move/from16 v6, p1

    invoke-virtual {v5, v6}, LIC1;->a(I)LHC1;

    move-result-object v5

    if-nez v5, :cond_1

    invoke-virtual {v1, v2}, LY2;->r(Ljava/lang/CharSequence;)V

    new-instance v2, Landroid/graphics/Rect;

    invoke-direct {v2, v4, v4, v3, v3}, Landroid/graphics/Rect;-><init>(IIII)V

    invoke-virtual {v1, v2}, LY2;->k(Landroid/graphics/Rect;)V

    return-void

    :cond_1
    iget-object v6, v0, Lvy1;->q:Landroid/view/View;

    instance-of v7, v6, Landroid/widget/TextView;

    if-nez v7, :cond_2

    instance-of v7, v6, Lcom/facebook/react/views/text/PreparedLayoutTextView;

    if-nez v7, :cond_2

    new-instance v7, Landroid/graphics/Rect;

    invoke-virtual {v6}, Landroid/view/View;->getWidth()I

    move-result v8

    invoke-virtual {v6}, Landroid/view/View;->getHeight()I

    move-result v9

    invoke-direct {v7, v4, v4, v8, v9}, Landroid/graphics/Rect;-><init>(IIII)V

    goto/16 :goto_2

    :cond_2
    invoke-virtual {v0}, LJC1;->E()Landroid/text/Layout;

    move-result-object v7

    if-nez v7, :cond_3

    new-instance v7, Landroid/graphics/Rect;

    invoke-virtual {v6}, Landroid/view/View;->getWidth()I

    move-result v8

    invoke-virtual {v6}, Landroid/view/View;->getHeight()I

    move-result v9

    invoke-direct {v7, v4, v4, v8, v9}, Landroid/graphics/Rect;-><init>(IIII)V

    goto/16 :goto_2

    :cond_3
    iget v8, v5, LHC1;->b:I

    iget v9, v5, LHC1;->c:I

    invoke-virtual {v7, v8}, Landroid/text/Layout;->getLineForOffset(I)I

    move-result v10

    invoke-virtual {v7, v10}, Landroid/text/Layout;->getLineEnd(I)I

    move-result v11

    invoke-virtual {v7, v9}, Landroid/text/Layout;->getLineForOffset(I)I

    move-result v12

    invoke-virtual {v7, v12}, Landroid/text/Layout;->getLineEnd(I)I

    move-result v13

    if-gt v8, v11, :cond_7

    if-le v9, v13, :cond_4

    goto :goto_1

    :cond_4
    new-instance v11, Landroid/graphics/Rect;

    invoke-direct {v11}, Landroid/graphics/Rect;-><init>()V

    invoke-virtual {v7, v8}, Landroid/text/Layout;->getPrimaryHorizontal(I)F

    move-result v8

    float-to-double v13, v8

    if-eq v10, v12, :cond_5

    move v8, v3

    goto :goto_0

    :cond_5
    move v8, v4

    :goto_0
    invoke-virtual {v7, v10, v11}, Landroid/text/Layout;->getLineBounds(ILandroid/graphics/Rect;)I

    invoke-virtual {v6}, Landroid/view/View;->getScrollY()I

    move-result v10

    invoke-virtual {v6}, Landroid/view/View;->getPaddingTop()I

    move-result v12

    add-int/2addr v12, v10

    iget v10, v11, Landroid/graphics/Rect;->top:I

    add-int/2addr v10, v12

    iput v10, v11, Landroid/graphics/Rect;->top:I

    iget v10, v11, Landroid/graphics/Rect;->bottom:I

    add-int/2addr v10, v12

    iput v10, v11, Landroid/graphics/Rect;->bottom:I

    iget v10, v11, Landroid/graphics/Rect;->left:I

    int-to-double v3, v10

    invoke-virtual {v6}, Landroid/view/View;->getPaddingLeft()I

    move-result v10

    move-wide/from16 v16, v13

    int-to-double v12, v10

    add-double v13, v16, v12

    invoke-virtual {v6}, Landroid/view/View;->getScrollX()I

    move-result v10

    move-wide/from16 v16, v3

    int-to-double v3, v10

    sub-double/2addr v13, v3

    add-double v13, v13, v16

    double-to-int v3, v13

    iput v3, v11, Landroid/graphics/Rect;->left:I

    if-eqz v8, :cond_6

    new-instance v7, Landroid/graphics/Rect;

    iget v3, v11, Landroid/graphics/Rect;->left:I

    iget v4, v11, Landroid/graphics/Rect;->top:I

    iget v8, v11, Landroid/graphics/Rect;->right:I

    iget v9, v11, Landroid/graphics/Rect;->bottom:I

    invoke-direct {v7, v3, v4, v8, v9}, Landroid/graphics/Rect;-><init>(IIII)V

    goto :goto_2

    :cond_6
    invoke-virtual {v7, v9}, Landroid/text/Layout;->getPrimaryHorizontal(I)F

    move-result v3

    float-to-double v3, v3

    new-instance v7, Landroid/graphics/Rect;

    iget v8, v11, Landroid/graphics/Rect;->left:I

    iget v9, v11, Landroid/graphics/Rect;->top:I

    double-to-int v3, v3

    iget v4, v11, Landroid/graphics/Rect;->bottom:I

    invoke-direct {v7, v8, v9, v3, v4}, Landroid/graphics/Rect;-><init>(IIII)V

    goto :goto_2

    :cond_7
    :goto_1
    const/4 v7, 0x0

    :goto_2
    if-nez v7, :cond_8

    invoke-virtual {v1, v2}, LY2;->r(Ljava/lang/CharSequence;)V

    new-instance v2, Landroid/graphics/Rect;

    const/4 v12, 0x1

    const/4 v15, 0x0

    invoke-direct {v2, v15, v15, v12, v12}, Landroid/graphics/Rect;-><init>(IIII)V

    invoke-virtual {v1, v2}, LY2;->k(Landroid/graphics/Rect;)V

    return-void

    :cond_8
    iget-object v2, v5, LHC1;->a:Ljava/lang/String;

    invoke-virtual {v1, v2}, LY2;->r(Ljava/lang/CharSequence;)V

    const/16 v2, 0x10

    invoke-virtual {v1, v2}, LY2;->a(I)V

    invoke-virtual {v1, v7}, LY2;->k(Landroid/graphics/Rect;)V

    invoke-virtual {v6}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    const v3, 0x7f13012f

    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, LY2;->t(Ljava/lang/String;)V

    sget-object v2, Lty1;->b:Lty1;

    invoke-static {v2}, Lty1;->c(Lty1;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, LY2;->n(Ljava/lang/CharSequence;)V

    return-void
.end method

.method public final v(IZ)V
    .locals 3

    iget-object v0, p0, LJC1;->x:LIC1;

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v0, p1}, LIC1;->a(I)LHC1;

    move-result-object p1

    if-nez p1, :cond_1

    goto :goto_0

    :cond_1
    iget v0, p1, LHC1;->b:I

    iget v1, p1, LHC1;->c:I

    invoke-virtual {p0, v0, v1}, LJC1;->D(II)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/text/style/ClickableSpan;

    if-nez v0, :cond_2

    goto :goto_0

    :cond_2
    instance-of v1, v0, LZy1;

    iget-object v2, p0, Lvy1;->q:Landroid/view/View;

    if-eqz v1, :cond_3

    instance-of v1, v2, Landroid/widget/TextView;

    if-eqz v1, :cond_3

    check-cast v0, LZy1;

    iput-boolean p2, v0, LZy1;->b:Z

    const-string p1, "null cannot be cast to non-null type android.widget.TextView"

    invoke-static {v2, p1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    move-object p1, v2

    check-cast p1, Landroid/widget/TextView;

    invoke-virtual {p1}, Landroid/widget/TextView;->getHighlightColor()I

    move-result p1

    iput p1, v0, LZy1;->c:I

    invoke-virtual {v2}, Landroid/view/View;->invalidate()V

    return-void

    :cond_3
    instance-of v0, v2, Lcom/facebook/react/views/text/PreparedLayoutTextView;

    if-eqz v0, :cond_5

    const-string v0, "null cannot be cast to non-null type com.facebook.react.views.text.PreparedLayoutTextView"

    if-eqz p2, :cond_4

    invoke-static {v2, v0}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v2, Lcom/facebook/react/views/text/PreparedLayoutTextView;

    iget p2, p1, LHC1;->b:I

    iget p1, p1, LHC1;->c:I

    invoke-virtual {v2, p2, p1}, Lcom/facebook/react/views/text/PreparedLayoutTextView;->c(II)V

    return-void

    :cond_4
    invoke-static {v2, v0}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v2, Lcom/facebook/react/views/text/PreparedLayoutTextView;

    invoke-virtual {v2}, Lcom/facebook/react/views/text/PreparedLayoutTextView;->a()V

    :cond_5
    :goto_0
    return-void
.end method
