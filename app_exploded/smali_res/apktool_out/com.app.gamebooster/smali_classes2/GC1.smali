.class public final LGC1;
.super LYf;
.source "SourceFile"

# interfaces
.implements Lcz1;


# static fields
.field public static final t:Landroid/view/ViewGroup$LayoutParams;


# instance fields
.field public h:Z

.field public i:I

.field public j:Landroid/text/TextUtils$TruncateAt;

.field public k:Z

.field public l:F

.field public m:F

.field public n:F

.field public o:I

.field public p:Z

.field public q:Z

.field public r:LUh1;

.field public s:Landroid/text/Spannable;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Landroid/view/ViewGroup$LayoutParams;

    const/4 v1, 0x0

    invoke-direct {v0, v1, v1}, Landroid/view/ViewGroup$LayoutParams;-><init>(II)V

    sput-object v0, LGC1;->t:Landroid/view/ViewGroup$LayoutParams;

    return-void
.end method

.method private getReactContext()Lcom/facebook/react/bridge/ReactContext;
    .locals 2

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    instance-of v1, v0, LXb2;

    if-eqz v1, :cond_0

    check-cast v0, LXb2;

    invoke-virtual {v0}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    move-result-object v0

    check-cast v0, Lcom/facebook/react/bridge/ReactContext;

    return-object v0

    :cond_0
    check-cast v0, Lcom/facebook/react/bridge/ReactContext;

    return-object v0
.end method


# virtual methods
.method public final dispatchHoverEvent(Landroid/view/MotionEvent;)Z
    .locals 2

    invoke-static {p0}, Lxn2;->f(Landroid/view/View;)Landroid/view/View$AccessibilityDelegate;

    move-result-object v0

    if-eqz v0, :cond_2

    invoke-static {p0}, Lxn2;->e(Landroid/view/View;)LC2;

    move-result-object v0

    instance-of v1, v0, Lu40;

    if-eqz v1, :cond_2

    check-cast v0, Lu40;

    invoke-virtual {v0, p1}, Lu40;->l(Landroid/view/MotionEvent;)Z

    move-result v0

    if-nez v0, :cond_1

    invoke-super {p0, p1}, Landroid/view/View;->dispatchHoverEvent(Landroid/view/MotionEvent;)Z

    move-result p1

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    return p1

    :cond_1
    :goto_0
    const/4 p1, 0x1

    return p1

    :cond_2
    invoke-super {p0, p1}, Landroid/view/View;->dispatchHoverEvent(Landroid/view/MotionEvent;)Z

    move-result p1

    return p1
.end method

.method public final dispatchKeyEvent(Landroid/view/KeyEvent;)Z
    .locals 2

    invoke-static {p0}, Lxn2;->e(Landroid/view/View;)LC2;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Landroid/widget/TextView;->getMovementMethod()Landroid/text/method/MovementMethod;

    move-result-object v1

    if-nez v1, :cond_0

    instance-of v1, v0, LJC1;

    if-eqz v1, :cond_0

    check-cast v0, LJC1;

    invoke-virtual {v0, p1}, Lu40;->m(Landroid/view/KeyEvent;)Z

    move-result v0

    if-nez v0, :cond_1

    :cond_0
    invoke-super {p0, p1}, Landroid/view/View;->dispatchKeyEvent(Landroid/view/KeyEvent;)Z

    move-result p1

    if-eqz p1, :cond_2

    :cond_1
    const/4 p1, 0x1

    return p1

    :cond_2
    const/4 p1, 0x0

    return p1
.end method

.method public final g()V
    .locals 2

    iget v0, p0, LGC1;->l:F

    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, 0x0

    iget v1, p0, LGC1;->l:F

    invoke-virtual {p0, v0, v1}, Landroid/widget/TextView;->setTextSize(IF)V

    :cond_0
    iget v0, p0, LGC1;->n:F

    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    move-result v0

    if-nez v0, :cond_1

    iget v0, p0, LGC1;->n:F

    invoke-super {p0, v0}, Landroid/widget/TextView;->setLetterSpacing(F)V

    :cond_1
    return-void
.end method

.method public getGravityHorizontal()I
    .locals 2

    invoke-virtual {p0}, Landroid/widget/TextView;->getGravity()I

    move-result v0

    const v1, 0x800007

    and-int/2addr v0, v1

    return v0
.end method

.method public getSpanned()Landroid/text/Spannable;
    .locals 1

    iget-object v0, p0, LGC1;->s:Landroid/text/Spannable;

    return-object v0
.end method

.method public final h()V
    .locals 1

    const v0, 0x7fffffff

    iput v0, p0, LGC1;->i:I

    const/4 v0, 0x0

    iput-boolean v0, p0, LGC1;->k:Z

    iput v0, p0, LGC1;->o:I

    iput-boolean v0, p0, LGC1;->p:Z

    iput-boolean v0, p0, LGC1;->q:Z

    sget-object v0, Landroid/text/TextUtils$TruncateAt;->END:Landroid/text/TextUtils$TruncateAt;

    iput-object v0, p0, LGC1;->j:Landroid/text/TextUtils$TruncateAt;

    const/high16 v0, 0x7fc00000    # Float.NaN

    iput v0, p0, LGC1;->l:F

    iput v0, p0, LGC1;->m:F

    const/4 v0, 0x0

    iput v0, p0, LGC1;->n:F

    sget-object v0, LUh1;->b:LUh1;

    iput-object v0, p0, LGC1;->r:LUh1;

    const/4 v0, 0x0

    iput-object v0, p0, LGC1;->s:Landroid/text/Spannable;

    return-void
.end method

.method public final hasOverlappingRendering()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final i()V
    .locals 4

    invoke-virtual {p0}, LGC1;->h()V

    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    check-cast v0, Landroid/view/ViewGroup;

    invoke-virtual {v0, p0}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    :cond_0
    invoke-static {p0}, LGa2;->c0(Landroid/view/View;)V

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, LGC1;->setBreakStrategy(I)V

    invoke-virtual {p0}, Landroid/widget/TextView;->getDefaultMovementMethod()Landroid/text/method/MovementMethod;

    move-result-object v1

    invoke-virtual {p0, v1}, Landroid/widget/TextView;->setMovementMethod(Landroid/text/method/MovementMethod;)V

    invoke-virtual {p0, v0}, Landroid/widget/TextView;->setJustificationMode(I)V

    sget-object v1, LGC1;->t:Landroid/view/ViewGroup$LayoutParams;

    invoke-virtual {p0, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    const/4 v1, 0x0

    invoke-virtual {p0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    invoke-virtual {p0}, LGC1;->g()V

    const v2, 0x800033

    invoke-virtual {p0, v2}, Landroid/widget/TextView;->setGravity(I)V

    iget v2, p0, LGC1;->i:I

    invoke-virtual {p0, v2}, LGC1;->setNumberOfLines(I)V

    iget-boolean v2, p0, LGC1;->k:Z

    invoke-virtual {p0, v2}, LGC1;->setAdjustFontSizeToFit(Z)V

    iget v2, p0, LGC1;->o:I

    invoke-virtual {p0, v2}, LGC1;->setLinkifyMask(I)V

    iget-boolean v2, p0, LGC1;->p:Z

    invoke-virtual {p0, v2}, LGC1;->setTextIsSelectable(Z)V

    const/4 v2, 0x1

    invoke-virtual {p0, v2}, LGC1;->setIncludeFontPadding(Z)V

    invoke-virtual {p0, v2}, Landroid/view/View;->setEnabled(Z)V

    invoke-virtual {p0, v0}, LGC1;->setLinkifyMask(I)V

    iget-object v3, p0, LGC1;->j:Landroid/text/TextUtils$TruncateAt;

    invoke-virtual {p0, v3}, LGC1;->setEllipsizeLocation(Landroid/text/TextUtils$TruncateAt;)V

    invoke-virtual {p0, v2}, Landroid/view/View;->setEnabled(Z)V

    const/16 v2, 0x10

    invoke-virtual {p0, v2}, Landroid/view/View;->setFocusable(I)V

    invoke-virtual {p0, v0}, LGC1;->setHyphenationFrequency(I)V

    iget v0, p0, LGC1;->i:I

    const v2, 0x7fffffff

    if-eq v0, v2, :cond_2

    iget-boolean v0, p0, LGC1;->k:Z

    if-eqz v0, :cond_1

    goto :goto_0

    :cond_1
    iget-object v1, p0, LGC1;->j:Landroid/text/TextUtils$TruncateAt;

    :cond_2
    :goto_0
    invoke-virtual {p0, v1}, Landroid/widget/TextView;->setEllipsize(Landroid/text/TextUtils$TruncateAt;)V

    return-void
.end method

.method public final invalidateDrawable(Landroid/graphics/drawable/Drawable;)V
    .locals 4

    iget-boolean v0, p0, LGC1;->h:Z

    if-eqz v0, :cond_1

    invoke-virtual {p0}, LYf;->getText()Ljava/lang/CharSequence;

    move-result-object v0

    instance-of v0, v0, Landroid/text/Spanned;

    if-eqz v0, :cond_1

    invoke-virtual {p0}, LYf;->getText()Ljava/lang/CharSequence;

    move-result-object v0

    check-cast v0, Landroid/text/Spanned;

    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    move-result v1

    const-class v2, LH82;

    const/4 v3, 0x0

    invoke-interface {v0, v3, v1, v2}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LH82;

    array-length v1, v0

    :goto_0
    if-ge v3, v1, :cond_1

    aget-object v2, v0, v3

    check-cast v2, Lle0;

    iget-object v2, v2, Lle0;->l:LyJ1;

    if-ne v2, p1, :cond_0

    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    :cond_0
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_1
    invoke-super {p0, p1}, Landroid/view/View;->invalidateDrawable(Landroid/graphics/drawable/Drawable;)V

    return-void
.end method

.method public final onAttachedToWindow()V
    .locals 7

    invoke-super {p0}, Landroid/view/View;->onAttachedToWindow()V

    iget-boolean v0, p0, LGC1;->p:Z

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {p0, v2}, LGC1;->setTextIsSelectable(Z)V

    invoke-virtual {p0, v1}, LGC1;->setTextIsSelectable(Z)V

    goto :goto_0

    :cond_0
    invoke-virtual {p0, v2}, LGC1;->setTextIsSelectable(Z)V

    :goto_0
    iget-boolean v0, p0, LGC1;->h:Z

    if-eqz v0, :cond_1

    invoke-virtual {p0}, LYf;->getText()Ljava/lang/CharSequence;

    move-result-object v0

    instance-of v0, v0, Landroid/text/Spanned;

    if-eqz v0, :cond_1

    invoke-virtual {p0}, LYf;->getText()Ljava/lang/CharSequence;

    move-result-object v0

    check-cast v0, Landroid/text/Spanned;

    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    move-result v3

    const-class v4, LH82;

    invoke-interface {v0, v2, v3, v4}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LH82;

    array-length v3, v0

    :goto_1
    if-ge v2, v3, :cond_1

    aget-object v4, v0, v2

    check-cast v4, Lle0;

    iget-object v4, v4, Lle0;->k:LYe;

    iget-object v5, v4, LYe;->c:Ljava/lang/Object;

    check-cast v5, LaX;

    sget-object v6, LZW;->o:LZW;

    invoke-virtual {v5, v6}, LaX;->a(LZW;)V

    iput-boolean v1, v4, LYe;->e:Z

    invoke-virtual {v4}, LYe;->d()V

    add-int/lit8 v2, v2, 0x1

    goto :goto_1

    :cond_1
    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 7

    invoke-super {p0}, LYf;->onDetachedFromWindow()V

    iget-boolean v0, p0, LGC1;->h:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, LYf;->getText()Ljava/lang/CharSequence;

    move-result-object v0

    instance-of v0, v0, Landroid/text/Spanned;

    if-eqz v0, :cond_0

    invoke-virtual {p0}, LYf;->getText()Ljava/lang/CharSequence;

    move-result-object v0

    check-cast v0, Landroid/text/Spanned;

    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    move-result v1

    const-class v2, LH82;

    const/4 v3, 0x0

    invoke-interface {v0, v3, v1, v2}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LH82;

    array-length v1, v0

    move v2, v3

    :goto_0
    if-ge v2, v1, :cond_0

    aget-object v4, v0, v2

    check-cast v4, Lle0;

    iget-object v4, v4, Lle0;->k:LYe;

    iget-object v5, v4, LYe;->c:Ljava/lang/Object;

    check-cast v5, LaX;

    sget-object v6, LZW;->p:LZW;

    invoke-virtual {v5, v6}, LaX;->a(LZW;)V

    iput-boolean v3, v4, LYe;->e:Z

    invoke-virtual {v4}, LYe;->d()V

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method

.method public final onDraw(Landroid/graphics/Canvas;)V
    .locals 13

    const-string v0, "ReactTextView.onDraw"

    invoke-static {v0}, Lth0;->h(Ljava/lang/String;)V

    :try_start_0
    invoke-virtual {p0}, LGC1;->getSpanned()Landroid/text/Spannable;

    move-result-object v1

    iget-boolean v0, p0, LGC1;->k:Z

    if-eqz v0, :cond_0

    if-eqz v1, :cond_0

    iget-boolean v0, p0, LGC1;->q:Z

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    iput-boolean v0, p0, LGC1;->q:Z

    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result v0

    int-to-float v2, v0

    sget-object v4, Lbw2;->b:Lbw2;

    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result v0

    int-to-float v3, v0

    iget v5, p0, LGC1;->m:F

    iget v6, p0, LGC1;->i:I

    invoke-virtual {p0}, Landroid/widget/TextView;->getIncludeFontPadding()Z

    move-result v7

    invoke-virtual {p0}, Landroid/widget/TextView;->getBreakStrategy()I

    move-result v8

    invoke-virtual {p0}, Landroid/widget/TextView;->getHyphenationFrequency()I

    move-result v9

    sget-object v10, Landroid/text/Layout$Alignment;->ALIGN_NORMAL:Landroid/text/Layout$Alignment;

    invoke-virtual {p0}, Landroid/widget/TextView;->getJustificationMode()I

    move-result v11

    invoke-virtual {p0}, Landroid/widget/TextView;->getPaint()Landroid/text/TextPaint;

    move-result-object v12

    invoke-static/range {v1 .. v12}, Ld92;->a(Landroid/text/Spannable;FFLbw2;FIZIILandroid/text/Layout$Alignment;ILandroid/text/TextPaint;)V

    invoke-virtual {p0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_0

    :catchall_0
    move-exception v0

    move-object p1, v0

    goto :goto_1

    :cond_0
    :goto_0
    iget-object v0, p0, LGC1;->r:LUh1;

    sget-object v1, LUh1;->b:LUh1;

    if-eq v0, v1, :cond_1

    invoke-static {p0, p1}, LGa2;->p(Landroid/view/View;Landroid/graphics/Canvas;)V

    :cond_1
    invoke-super {p0, p1}, Landroid/view/View;->onDraw(Landroid/graphics/Canvas;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-static {}, Landroid/os/Trace;->endSection()V

    return-void

    :goto_1
    :try_start_1
    invoke-static {}, Landroid/os/Trace;->endSection()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_2

    :catchall_1
    move-exception v0

    invoke-virtual {p1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_2
    throw p1
.end method

.method public final onFinishTemporaryDetach()V
    .locals 6

    invoke-super {p0}, Landroid/view/View;->onFinishTemporaryDetach()V

    iget-boolean v0, p0, LGC1;->h:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, LYf;->getText()Ljava/lang/CharSequence;

    move-result-object v0

    instance-of v0, v0, Landroid/text/Spanned;

    if-eqz v0, :cond_0

    invoke-virtual {p0}, LYf;->getText()Ljava/lang/CharSequence;

    move-result-object v0

    check-cast v0, Landroid/text/Spanned;

    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    move-result v1

    const-class v2, LH82;

    const/4 v3, 0x0

    invoke-interface {v0, v3, v1, v2}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LH82;

    array-length v1, v0

    :goto_0
    if-ge v3, v1, :cond_0

    aget-object v2, v0, v3

    check-cast v2, Lle0;

    iget-object v2, v2, Lle0;->k:LYe;

    iget-object v4, v2, LYe;->c:Ljava/lang/Object;

    check-cast v4, LaX;

    sget-object v5, LZW;->o:LZW;

    invoke-virtual {v4, v5}, LaX;->a(LZW;)V

    const/4 v4, 0x1

    iput-boolean v4, v2, LYe;->e:Z

    invoke-virtual {v2}, LYe;->d()V

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method

.method public final onFocusChanged(ZILandroid/graphics/Rect;)V
    .locals 2

    invoke-super {p0, p1, p2, p3}, Landroid/view/View;->onFocusChanged(ZILandroid/graphics/Rect;)V

    invoke-static {p0}, Lxn2;->e(Landroid/view/View;)LC2;

    move-result-object v0

    if-eqz v0, :cond_0

    instance-of v1, v0, LJC1;

    if-eqz v1, :cond_0

    invoke-virtual {p0}, Landroid/widget/TextView;->getMovementMethod()Landroid/text/method/MovementMethod;

    move-result-object v1

    if-nez v1, :cond_0

    check-cast v0, LJC1;

    invoke-virtual {v0, p1, p2, p3}, Lu40;->r(ZILandroid/graphics/Rect;)V

    :cond_0
    return-void
.end method

.method public final onLayout(ZIIII)V
    .locals 18

    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getId()I

    move-result v0

    invoke-virtual/range {p0 .. p0}, LYf;->getText()Ljava/lang/CharSequence;

    move-result-object v1

    instance-of v1, v1, Landroid/text/Spanned;

    if-eqz v1, :cond_0

    invoke-static {v0}, Lbp2;->a(I)I

    move-result v0

    const/4 v1, 0x2

    if-eq v0, v1, :cond_0

    invoke-direct/range {p0 .. p0}, LGC1;->getReactContext()Lcom/facebook/react/bridge/ReactContext;

    move-result-object v0

    const-class v1, Lcom/facebook/react/uimanager/UIManagerModule;

    invoke-virtual {v0, v1}, Lcom/facebook/react/bridge/ReactContext;->getNativeModule(Ljava/lang/Class;)Lcom/facebook/react/bridge/NativeModule;

    move-result-object v0

    check-cast v0, Lcom/facebook/react/uimanager/UIManagerModule;

    invoke-static {v0}, LR81;->m(Ljava/lang/Object;)V

    invoke-virtual/range {p0 .. p0}, LYf;->getText()Ljava/lang/CharSequence;

    move-result-object v1

    check-cast v1, Landroid/text/Spanned;

    invoke-virtual/range {p0 .. p0}, Landroid/widget/TextView;->getLayout()Landroid/text/Layout;

    move-result-object v2

    if-nez v2, :cond_1

    :cond_0
    move-object/from16 v13, p0

    goto/16 :goto_10

    :cond_1
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    move-result v3

    const-class v4, LI82;

    const/4 v5, 0x0

    invoke-interface {v1, v5, v3, v4}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    move-result-object v3

    check-cast v3, [LI82;

    sub-int v4, p4, p2

    sub-int v6, p5, p3

    array-length v7, v3

    move v8, v5

    :goto_0
    if-ge v8, v7, :cond_0

    aget-object v9, v3, v8

    iget v10, v9, LI82;->a:I

    invoke-virtual {v0, v10}, Lcom/facebook/react/uimanager/UIManagerModule;->resolveView(I)Landroid/view/View;

    move-result-object v10

    invoke-interface {v1, v9}, Landroid/text/Spanned;->getSpanStart(Ljava/lang/Object;)I

    move-result v11

    invoke-virtual {v2, v11}, Landroid/text/Layout;->getLineForOffset(I)I

    move-result v12

    invoke-virtual {v2, v12}, Landroid/text/Layout;->getEllipsisCount(I)I

    move-result v13

    if-lez v13, :cond_2

    invoke-virtual {v2, v12}, Landroid/text/Layout;->getLineStart(I)I

    move-result v13

    invoke-virtual {v2, v12}, Landroid/text/Layout;->getEllipsisStart(I)I

    move-result v15

    add-int/2addr v15, v13

    if-ge v11, v15, :cond_3

    :cond_2
    move-object/from16 v13, p0

    goto :goto_2

    :cond_3
    move-object/from16 v13, p0

    :cond_4
    :goto_1
    move-object/from16 v16, v0

    const/16 v0, 0x8

    goto/16 :goto_e

    :goto_2
    iget v15, v13, LGC1;->i:I

    if-ge v12, v15, :cond_4

    invoke-virtual {v2, v12}, Landroid/text/Layout;->getLineEnd(I)I

    move-result v15

    if-lt v11, v15, :cond_5

    goto :goto_1

    :cond_5
    iget v15, v9, LI82;->b:I

    iget v9, v9, LI82;->c:I

    invoke-virtual {v2, v11}, Landroid/text/Layout;->isRtlCharAt(I)Z

    move-result v5

    invoke-virtual {v2, v12}, Landroid/text/Layout;->getParagraphDirection(I)I

    move-result v14

    move-object/from16 v16, v0

    const/4 v0, -0x1

    const/16 v17, 0x1

    if-ne v14, v0, :cond_6

    move/from16 v0, v17

    goto :goto_3

    :cond_6
    const/4 v0, 0x0

    :goto_3
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    move-result v14

    add-int/lit8 v14, v14, -0x1

    if-ne v11, v14, :cond_9

    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    move-result v11

    if-lez v11, :cond_7

    invoke-virtual {v2, v12}, Landroid/text/Layout;->getLineEnd(I)I

    move-result v11

    add-int/lit8 v11, v11, -0x1

    invoke-interface {v1, v11}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v11

    const/16 v14, 0xa

    if-ne v11, v14, :cond_7

    invoke-virtual {v2, v12}, Landroid/text/Layout;->getLineMax(I)F

    move-result v11

    goto :goto_4

    :cond_7
    invoke-virtual {v2, v12}, Landroid/text/Layout;->getLineWidth(I)F

    move-result v11

    :goto_4
    if-eqz v0, :cond_8

    float-to-int v0, v11

    sub-int v0, v4, v0

    goto :goto_9

    :cond_8
    invoke-virtual {v2, v12}, Landroid/text/Layout;->getLineRight(I)F

    move-result v0

    float-to-int v0, v0

    goto :goto_8

    :cond_9
    if-ne v0, v5, :cond_a

    invoke-virtual {v2, v11}, Landroid/text/Layout;->getPrimaryHorizontal(I)F

    move-result v11

    :goto_5
    float-to-int v11, v11

    goto :goto_6

    :cond_a
    invoke-virtual {v2, v11}, Landroid/text/Layout;->getSecondaryHorizontal(I)F

    move-result v11

    goto :goto_5

    :goto_6
    if-eqz v0, :cond_b

    invoke-virtual {v2, v12}, Landroid/text/Layout;->getLineRight(I)F

    move-result v0

    float-to-int v0, v0

    sub-int/2addr v0, v11

    sub-int v0, v4, v0

    goto :goto_7

    :cond_b
    move v0, v11

    :goto_7
    if-eqz v5, :cond_c

    :goto_8
    sub-int/2addr v0, v15

    :cond_c
    :goto_9
    if-eqz v5, :cond_d

    invoke-virtual {v13}, Landroid/widget/TextView;->getTotalPaddingRight()I

    move-result v5

    :goto_a
    add-int/2addr v5, v0

    goto :goto_b

    :cond_d
    invoke-virtual {v13}, Landroid/widget/TextView;->getTotalPaddingLeft()I

    move-result v5

    goto :goto_a

    :goto_b
    add-int v0, p2, v5

    invoke-virtual {v13}, Landroid/widget/TextView;->getTotalPaddingTop()I

    move-result v11

    invoke-virtual {v2, v12}, Landroid/text/Layout;->getLineBaseline(I)I

    move-result v12

    add-int/2addr v12, v11

    sub-int/2addr v12, v9

    add-int v11, p3, v12

    if-le v4, v5, :cond_f

    if-gt v6, v12, :cond_e

    goto :goto_c

    :cond_e
    const/4 v14, 0x0

    goto :goto_d

    :cond_f
    :goto_c
    const/16 v14, 0x8

    :goto_d
    add-int/2addr v15, v0

    add-int/2addr v9, v11

    invoke-virtual {v10, v14}, Landroid/view/View;->setVisibility(I)V

    invoke-virtual {v10, v0, v11, v15, v9}, Landroid/view/View;->layout(IIII)V

    goto :goto_f

    :goto_e
    invoke-virtual {v10, v0}, Landroid/view/View;->setVisibility(I)V

    :goto_f
    add-int/lit8 v8, v8, 0x1

    move-object/from16 v0, v16

    const/4 v5, 0x0

    goto/16 :goto_0

    :goto_10
    return-void
.end method

.method public final onMeasure(II)V
    .locals 1

    const-string v0, "ReactTextView.onMeasure"

    invoke-static {v0}, Lth0;->h(Ljava/lang/String;)V

    :try_start_0
    invoke-super {p0, p1, p2}, LYf;->onMeasure(II)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-static {}, Landroid/os/Trace;->endSection()V

    return-void

    :catchall_0
    move-exception p1

    :try_start_1
    invoke-static {}, Landroid/os/Trace;->endSection()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_0

    :catchall_1
    move-exception p2

    invoke-virtual {p1, p2}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_0
    throw p1
.end method

.method public final onStartTemporaryDetach()V
    .locals 7

    invoke-super {p0}, Landroid/view/View;->onStartTemporaryDetach()V

    iget-boolean v0, p0, LGC1;->h:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, LYf;->getText()Ljava/lang/CharSequence;

    move-result-object v0

    instance-of v0, v0, Landroid/text/Spanned;

    if-eqz v0, :cond_0

    invoke-virtual {p0}, LYf;->getText()Ljava/lang/CharSequence;

    move-result-object v0

    check-cast v0, Landroid/text/Spanned;

    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    move-result v1

    const-class v2, LH82;

    const/4 v3, 0x0

    invoke-interface {v0, v3, v1, v2}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LH82;

    array-length v1, v0

    move v2, v3

    :goto_0
    if-ge v2, v1, :cond_0

    aget-object v4, v0, v2

    check-cast v4, Lle0;

    iget-object v4, v4, Lle0;->k:LYe;

    iget-object v5, v4, LYe;->c:Ljava/lang/Object;

    check-cast v5, LaX;

    sget-object v6, LZW;->p:LZW;

    invoke-virtual {v5, v6}, LaX;->a(LZW;)V

    iput-boolean v3, v4, LYe;->e:Z

    invoke-virtual {v4}, LYe;->d()V

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method

.method public final reactTagForTouch(FF)I
    .locals 6

    invoke-virtual {p0}, LYf;->getText()Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {p0}, Landroid/view/View;->getId()I

    move-result v1

    float-to-int p1, p1

    float-to-int p2, p2

    invoke-virtual {p0}, Landroid/widget/TextView;->getLayout()Landroid/text/Layout;

    move-result-object v2

    if-nez v2, :cond_0

    goto :goto_1

    :cond_0
    invoke-virtual {v2, p2}, Landroid/text/Layout;->getLineForVertical(I)I

    move-result p2

    invoke-virtual {v2, p2}, Landroid/text/Layout;->getLineLeft(I)F

    move-result v3

    float-to-int v3, v3

    invoke-virtual {v2, p2}, Landroid/text/Layout;->getLineRight(I)F

    move-result v4

    float-to-int v4, v4

    instance-of v5, v0, Landroid/text/Spanned;

    if-eqz v5, :cond_3

    if-lt p1, v3, :cond_3

    if-gt p1, v4, :cond_3

    move-object v3, v0

    check-cast v3, Landroid/text/Spanned;

    int-to-float p1, p1

    :try_start_0
    invoke-virtual {v2, p2, p1}, Landroid/text/Layout;->getOffsetForHorizontal(IF)I

    move-result p1
    :try_end_0
    .catch Ljava/lang/ArrayIndexOutOfBoundsException; {:try_start_0 .. :try_end_0} :catch_0

    const-class p2, LsC1;

    invoke-interface {v3, p1, p1, p2}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    move-result-object p2

    check-cast p2, [LsC1;

    if-eqz p2, :cond_3

    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    move-result v0

    const/4 v2, 0x0

    :goto_0
    array-length v4, p2

    if-ge v2, v4, :cond_2

    aget-object v4, p2, v2

    invoke-interface {v3, v4}, Landroid/text/Spanned;->getSpanStart(Ljava/lang/Object;)I

    move-result v4

    aget-object v5, p2, v2

    invoke-interface {v3, v5}, Landroid/text/Spanned;->getSpanEnd(Ljava/lang/Object;)I

    move-result v5

    if-lt v5, p1, :cond_1

    sub-int/2addr v5, v4

    if-gt v5, v0, :cond_1

    aget-object v0, p2, v2

    iget v0, v0, LsC1;->a:I

    move v1, v0

    move v0, v5

    :cond_1
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_2
    return v1

    :catch_0
    move-exception p1

    new-instance p2, Ljava/lang/StringBuilder;

    const-string v0, "Crash in HorizontalMeasurementProvider: "

    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string p2, "ReactNative"

    invoke-static {p2, p1}, Lv50;->h(Ljava/lang/String;Ljava/lang/String;)V

    :cond_3
    :goto_1
    return v1
.end method

.method public setAdjustFontSizeToFit(Z)V
    .locals 0

    iput-boolean p1, p0, LGC1;->k:Z

    return-void
.end method

.method public setBackgroundColor(I)V
    .locals 0

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-static {p0, p1}, LGa2;->h0(Landroid/view/View;Ljava/lang/Integer;)V

    return-void
.end method

.method public setBorderRadius(F)V
    .locals 2

    sget-object v0, LDp;->a:LDp;

    invoke-static {p1}, Ljava/lang/Float;->isNaN(F)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    :cond_0
    new-instance v0, LhN0;

    invoke-static {p1}, Lth0;->W(F)F

    move-result p1

    sget-object v1, LiN0;->a:LiN0;

    invoke-direct {v0, p1, v1}, LhN0;-><init>(FLiN0;)V

    move-object p1, v0

    :goto_0
    invoke-static {}, LDp;->values()[LDp;

    move-result-object v0

    const/4 v1, 0x0

    aget-object v0, v0, v1

    invoke-static {p0, v0, p1}, LGa2;->k0(Landroid/view/View;LDp;LhN0;)V

    return-void
.end method

.method public setBorderStyle(Ljava/lang/String;)V
    .locals 1

    if-nez p1, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    :cond_0
    sget-object v0, LGp;->a:LW81;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1}, LW81;->l(Ljava/lang/String;)LGp;

    move-result-object p1

    :goto_0
    invoke-static {p0, p1}, LGa2;->l0(Landroid/view/View;LGp;)V

    return-void
.end method

.method public setBreakStrategy(I)V
    .locals 0

    invoke-super {p0, p1}, Landroid/widget/TextView;->setBreakStrategy(I)V

    const/4 p1, 0x1

    iput-boolean p1, p0, LGC1;->q:Z

    return-void
.end method

.method public setEllipsizeLocation(Landroid/text/TextUtils$TruncateAt;)V
    .locals 0

    iput-object p1, p0, LGC1;->j:Landroid/text/TextUtils$TruncateAt;

    return-void
.end method

.method public setFontSize(F)V
    .locals 2

    iget-boolean v0, p0, LGC1;->k:Z

    if-eqz v0, :cond_0

    const/high16 v0, 0x7fc00000    # Float.NaN

    invoke-static {p1, v0}, Lth0;->Y(FF)F

    move-result p1

    float-to-double v0, p1

    invoke-static {v0, v1}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v0

    :goto_0
    double-to-float p1, v0

    goto :goto_1

    :cond_0
    invoke-static {p1}, Lth0;->X(F)F

    move-result p1

    float-to-double v0, p1

    invoke-static {v0, v1}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v0

    goto :goto_0

    :goto_1
    iput p1, p0, LGC1;->l:F

    invoke-virtual {p0}, LGC1;->g()V

    return-void
.end method

.method public setGravityHorizontal(I)V
    .locals 2

    if-nez p1, :cond_0

    const p1, 0x800003

    :cond_0
    invoke-virtual {p0}, Landroid/widget/TextView;->getGravity()I

    move-result v0

    const v1, -0x800008

    and-int/2addr v0, v1

    or-int/2addr p1, v0

    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setGravity(I)V

    return-void
.end method

.method public setGravityVertical(I)V
    .locals 1

    if-nez p1, :cond_0

    const/16 p1, 0x30

    :cond_0
    invoke-virtual {p0}, Landroid/widget/TextView;->getGravity()I

    move-result v0

    and-int/lit8 v0, v0, -0x71

    or-int/2addr p1, v0

    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setGravity(I)V

    return-void
.end method

.method public setHyphenationFrequency(I)V
    .locals 0

    invoke-super {p0, p1}, Landroid/widget/TextView;->setHyphenationFrequency(I)V

    const/4 p1, 0x1

    iput-boolean p1, p0, LGC1;->q:Z

    return-void
.end method

.method public setIncludeFontPadding(Z)V
    .locals 0

    invoke-super {p0, p1}, Landroid/widget/TextView;->setIncludeFontPadding(Z)V

    const/4 p1, 0x1

    iput-boolean p1, p0, LGC1;->q:Z

    return-void
.end method

.method public setLetterSpacing(F)V
    .locals 1

    invoke-static {p1}, Ljava/lang/Float;->isNaN(F)Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    invoke-static {p1}, Lth0;->X(F)F

    move-result p1

    iget v0, p0, LGC1;->l:F

    div-float/2addr p1, v0

    iput p1, p0, LGC1;->n:F

    invoke-virtual {p0}, LGC1;->g()V

    return-void
.end method

.method public setLinkifyMask(I)V
    .locals 0

    iput p1, p0, LGC1;->o:I

    return-void
.end method

.method public setMinimumFontSize(F)V
    .locals 0

    iput p1, p0, LGC1;->m:F

    const/4 p1, 0x1

    iput-boolean p1, p0, LGC1;->q:Z

    return-void
.end method

.method public setNumberOfLines(I)V
    .locals 0

    if-nez p1, :cond_0

    const p1, 0x7fffffff

    :cond_0
    iput p1, p0, LGC1;->i:I

    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setMaxLines(I)V

    const/4 p1, 0x1

    iput-boolean p1, p0, LGC1;->q:Z

    return-void
.end method

.method public setOverflow(Ljava/lang/String;)V
    .locals 1

    if-nez p1, :cond_0

    sget-object p1, LUh1;->b:LUh1;

    iput-object p1, p0, LGC1;->r:LUh1;

    goto :goto_0

    :cond_0
    sget-object v0, LUh1;->a:LTh1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1}, LTh1;->d(Ljava/lang/String;)LUh1;

    move-result-object p1

    if-nez p1, :cond_1

    sget-object p1, LUh1;->b:LUh1;

    :cond_1
    iput-object p1, p0, LGC1;->r:LUh1;

    :goto_0
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    return-void
.end method

.method public setSpanned(Landroid/text/Spannable;)V
    .locals 0

    iput-object p1, p0, LGC1;->s:Landroid/text/Spannable;

    const/4 p1, 0x1

    iput-boolean p1, p0, LGC1;->q:Z

    return-void
.end method

.method public setText(LFC1;)V
    .locals 6

    const-string v0, "ReactTextView.setText(ReactTextUpdate)"

    invoke-static {v0}, Lth0;->h(Ljava/lang/String;)V

    :try_start_0
    iget-boolean v0, p1, LFC1;->c:Z

    iput-boolean v0, p0, LGC1;->h:Z

    invoke-virtual {p0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    if-nez v0, :cond_0

    sget-object v0, LGC1;->t:Landroid/view/ViewGroup$LayoutParams;

    invoke-virtual {p0, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    :goto_0
    iget-object v0, p1, LFC1;->a:Landroid/text/Spannable;

    iget v1, p0, LGC1;->o:I

    if-lez v1, :cond_1

    invoke-static {v0, v1}, Landroid/text/util/Linkify;->addLinks(Landroid/text/Spannable;I)Z

    invoke-static {}, Landroid/text/method/LinkMovementMethod;->getInstance()Landroid/text/method/MovementMethod;

    move-result-object v1

    invoke-virtual {p0, v1}, Landroid/widget/TextView;->setMovementMethod(Landroid/text/method/MovementMethod;)V

    :cond_1
    invoke-virtual {p0, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget v0, p1, LFC1;->d:F

    iget v1, p1, LFC1;->e:F

    iget v2, p1, LFC1;->f:F

    iget v3, p1, LFC1;->g:F

    const/high16 v4, -0x40800000    # -1.0f

    cmpl-float v5, v0, v4

    if-eqz v5, :cond_2

    cmpl-float v5, v1, v4

    if-eqz v5, :cond_2

    cmpl-float v5, v2, v4

    if-eqz v5, :cond_2

    cmpl-float v4, v3, v4

    if-eqz v4, :cond_2

    float-to-double v4, v0

    invoke-static {v4, v5}, Ljava/lang/Math;->floor(D)D

    move-result-wide v4

    double-to-int v0, v4

    float-to-double v4, v1

    invoke-static {v4, v5}, Ljava/lang/Math;->floor(D)D

    move-result-wide v4

    double-to-int v1, v4

    float-to-double v4, v2

    invoke-static {v4, v5}, Ljava/lang/Math;->floor(D)D

    move-result-wide v4

    double-to-int v2, v4

    float-to-double v3, v3

    invoke-static {v3, v4}, Ljava/lang/Math;->floor(D)D

    move-result-wide v3

    double-to-int v3, v3

    invoke-virtual {p0, v0, v1, v2, v3}, Landroid/view/View;->setPadding(IIII)V

    :cond_2
    iget v0, p1, LFC1;->h:I

    invoke-virtual {p0}, LGC1;->getGravityHorizontal()I

    move-result v1

    if-eq v0, v1, :cond_3

    invoke-virtual {p0, v0}, LGC1;->setGravityHorizontal(I)V

    :cond_3
    invoke-virtual {p0}, Landroid/widget/TextView;->getBreakStrategy()I

    move-result v0

    iget v1, p1, LFC1;->i:I

    if-eq v0, v1, :cond_4

    invoke-virtual {p0, v1}, LGC1;->setBreakStrategy(I)V

    :cond_4
    invoke-virtual {p0}, Landroid/widget/TextView;->getJustificationMode()I

    move-result v0

    iget p1, p1, LFC1;->j:I

    if-eq v0, p1, :cond_5

    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setJustificationMode(I)V

    :cond_5
    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-static {}, Landroid/os/Trace;->endSection()V

    return-void

    :goto_1
    :try_start_1
    invoke-static {}, Landroid/os/Trace;->endSection()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_2

    :catchall_1
    move-exception v0

    invoke-virtual {p1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_2
    throw p1
.end method

.method public setTextIsSelectable(Z)V
    .locals 0

    iput-boolean p1, p0, LGC1;->p:Z

    invoke-super {p0, p1}, Landroid/widget/TextView;->setTextIsSelectable(Z)V

    return-void
.end method

.method public final verifyDrawable(Landroid/graphics/drawable/Drawable;)Z
    .locals 4

    iget-boolean v0, p0, LGC1;->h:Z

    if-eqz v0, :cond_1

    invoke-virtual {p0}, LYf;->getText()Ljava/lang/CharSequence;

    move-result-object v0

    instance-of v0, v0, Landroid/text/Spanned;

    if-eqz v0, :cond_1

    invoke-virtual {p0}, LYf;->getText()Ljava/lang/CharSequence;

    move-result-object v0

    check-cast v0, Landroid/text/Spanned;

    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    move-result v1

    const-class v2, LH82;

    const/4 v3, 0x0

    invoke-interface {v0, v3, v1, v2}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LH82;

    array-length v1, v0

    :goto_0
    if-ge v3, v1, :cond_1

    aget-object v2, v0, v3

    check-cast v2, Lle0;

    iget-object v2, v2, Lle0;->l:LyJ1;

    if-ne v2, p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_1
    invoke-super {p0, p1}, Landroid/view/View;->verifyDrawable(Landroid/graphics/drawable/Drawable;)Z

    move-result p1

    return p1
.end method
