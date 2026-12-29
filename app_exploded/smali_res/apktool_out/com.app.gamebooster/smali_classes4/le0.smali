.class public final Lle0;
.super LH82;
.source "SourceFile"


# instance fields
.field public final b:I

.field public final c:Lcom/facebook/react/bridge/ReadableMap;

.field public final d:Lz0;

.field public final e:Ljava/lang/Object;

.field public final f:Ljava/lang/String;

.field public g:Landroid/widget/TextView;

.field public final h:Landroid/net/Uri;

.field public final i:I

.field public final j:I

.field public final k:LYe;

.field public l:LyJ1;


# direct methods
.method public constructor <init>(Landroid/content/res/Resources;IIILandroid/net/Uri;Lcom/facebook/react/bridge/ReadableMap;Lz0;Ljava/lang/Object;Ljava/lang/String;)V
    .locals 1

    const-string v0, "draweeControllerBuilder"

    invoke-static {p7, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Landroid/text/style/ReplacementSpan;-><init>()V

    iput p4, p0, Lle0;->b:I

    iput-object p6, p0, Lle0;->c:Lcom/facebook/react/bridge/ReadableMap;

    iput-object p7, p0, Lle0;->d:Lz0;

    iput-object p8, p0, Lle0;->e:Ljava/lang/Object;

    iput-object p9, p0, Lle0;->f:Ljava/lang/String;

    if-nez p5, :cond_0

    sget-object p5, Landroid/net/Uri;->EMPTY:Landroid/net/Uri;

    const-string p4, "EMPTY"

    invoke-static {p5, p4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    :cond_0
    iput-object p5, p0, Lle0;->h:Landroid/net/Uri;

    int-to-double p3, p3

    double-to-float p3, p3

    invoke-static {p3}, Lth0;->X(F)F

    move-result p3

    float-to-int p3, p3

    iput p3, p0, Lle0;->i:I

    int-to-double p2, p2

    double-to-float p2, p2

    invoke-static {p2}, Lth0;->X(F)F

    move-result p2

    float-to-int p2, p2

    iput p2, p0, Lle0;->j:I

    new-instance p2, LYe;

    new-instance p3, Lag0;

    invoke-direct {p3, p1}, Lag0;-><init>(Landroid/content/res/Resources;)V

    new-instance p1, LZf0;

    invoke-direct {p1, p3}, LZf0;-><init>(Lag0;)V

    invoke-direct {p2, p1}, LYe;-><init>(LZf0;)V

    iput-object p2, p0, Lle0;->k:LYe;

    return-void
.end method


# virtual methods
.method public final draw(Landroid/graphics/Canvas;Ljava/lang/CharSequence;IIFIIILandroid/graphics/Paint;)V
    .locals 2

    const-string p3, "canvas"

    invoke-static {p1, p3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p3, "text"

    invoke-static {p2, p3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p2, "paint"

    invoke-static {p9, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p2, p0, Lle0;->l:LyJ1;

    const/4 p3, 0x2

    const-string p4, "Required value was null."

    if-nez p2, :cond_6

    iget-object p2, p0, Lle0;->h:Landroid/net/Uri;

    invoke-static {p2}, LJr0;->d(Landroid/net/Uri;)LJr0;

    move-result-object p2

    sget-object p6, LZq0;->a:LZq0;

    new-instance p8, LiB1;

    iget-object v0, p0, Lle0;->c:Lcom/facebook/react/bridge/ReadableMap;

    invoke-direct {p8, p2, v0, p6}, LiB1;-><init>(LJr0;Lcom/facebook/react/bridge/ReadableMap;LZq0;)V

    iget-object p2, p0, Lle0;->k:LYe;

    iget-object p6, p2, LYe;->g:Ljava/lang/Object;

    check-cast p6, LbX;

    invoke-virtual {p6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    check-cast p6, LZf0;

    iget-object v0, p0, Lle0;->f:Ljava/lang/String;

    invoke-static {v0}, Lsh0;->Z(Ljava/lang/String;)LUv2;

    move-result-object v0

    invoke-virtual {p6, p3}, LZf0;->f(I)LTL1;

    move-result-object p6

    invoke-virtual {p6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v1, p6, LTL1;->d:LWL1;

    invoke-static {v1, v0}, LC90;->y(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    iput-object v0, p6, LTL1;->d:LWL1;

    invoke-virtual {p6}, LTL1;->v()V

    invoke-virtual {p6}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    :goto_0
    iget-object p6, p0, Lle0;->d:Lz0;

    invoke-virtual {p6}, Lz0;->b()V

    iget-object v0, p2, LYe;->b:Ljava/lang/Object;

    check-cast v0, LYW;

    iput-object v0, p6, Lz0;->f:LYW;

    iget-object v0, p0, Lle0;->e:Ljava/lang/Object;

    if-eqz v0, :cond_1

    iput-object v0, p6, Lz0;->a:Ljava/lang/Object;

    :cond_1
    iput-object p8, p6, Lz0;->b:LIr0;

    invoke-virtual {p6}, Lz0;->a()Lao1;

    move-result-object p8

    invoke-virtual {p2, p8}, LYe;->i(LYW;)V

    invoke-virtual {p6}, Lz0;->b()V

    iget-object p2, p2, LYe;->g:Ljava/lang/Object;

    check-cast p2, LbX;

    if-nez p2, :cond_2

    const/4 p2, 0x0

    goto :goto_1

    :cond_2
    check-cast p2, LZf0;

    iget-object p2, p2, LZf0;->d:LyJ1;

    :goto_1
    if-eqz p2, :cond_5

    iget p6, p0, Lle0;->i:I

    iget p8, p0, Lle0;->j:I

    const/4 v0, 0x0

    invoke-virtual {p2, v0, v0, p6, p8}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    iget p6, p0, Lle0;->b:I

    if-eqz p6, :cond_4

    sget p8, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v0, 0x1d

    if-lt p8, v0, :cond_3

    new-instance p8, Landroid/graphics/BlendModeColorFilter;

    sget-object p8, Landroid/graphics/BlendMode;->SRC_IN:Landroid/graphics/BlendMode;

    new-instance v0, Landroid/graphics/BlendModeColorFilter;

    invoke-direct {v0, p6, p8}, Landroid/graphics/BlendModeColorFilter;-><init>(ILandroid/graphics/BlendMode;)V

    invoke-virtual {p2, v0}, LEc0;->setColorFilter(Landroid/graphics/ColorFilter;)V

    goto :goto_2

    :cond_3
    new-instance p8, Landroid/graphics/PorterDuffColorFilter;

    sget-object v0, Landroid/graphics/PorterDuff$Mode;->SRC_IN:Landroid/graphics/PorterDuff$Mode;

    invoke-direct {p8, p6, v0}, Landroid/graphics/PorterDuffColorFilter;-><init>(ILandroid/graphics/PorterDuff$Mode;)V

    invoke-virtual {p2, p8}, LEc0;->setColorFilter(Landroid/graphics/ColorFilter;)V

    :cond_4
    :goto_2
    iget-object p6, p0, Lle0;->g:Landroid/widget/TextView;

    invoke-virtual {p2, p6}, Landroid/graphics/drawable/Drawable;->setCallback(Landroid/graphics/drawable/Drawable$Callback;)V

    iput-object p2, p0, Lle0;->l:LyJ1;

    goto :goto_3

    :cond_5
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1, p4}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_6
    :goto_3
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    iget-object p2, p0, Lle0;->l:LyJ1;

    if-eqz p2, :cond_7

    invoke-virtual {p9}, Landroid/graphics/Paint;->descent()F

    move-result p4

    invoke-virtual {p9}, Landroid/graphics/Paint;->ascent()F

    move-result p6

    sub-float/2addr p4, p6

    float-to-int p4, p4

    invoke-virtual {p9}, Landroid/graphics/Paint;->descent()F

    move-result p6

    float-to-int p6, p6

    add-int/2addr p7, p6

    div-int/2addr p4, p3

    sub-int/2addr p7, p4

    invoke-virtual {p2}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    move-result-object p4

    invoke-virtual {p4}, Landroid/graphics/Rect;->height()I

    move-result p4

    div-int/2addr p4, p3

    sub-int/2addr p7, p4

    int-to-float p3, p7

    invoke-virtual {p1, p5, p3}, Landroid/graphics/Canvas;->translate(FF)V

    invoke-virtual {p2, p1}, LyJ1;->draw(Landroid/graphics/Canvas;)V

    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    return-void

    :cond_7
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1, p4}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final getSize(Landroid/graphics/Paint;Ljava/lang/CharSequence;IILandroid/graphics/Paint$FontMetricsInt;)I
    .locals 0

    const-string p3, "paint"

    invoke-static {p1, p3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "text"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz p5, :cond_0

    iget p1, p0, Lle0;->j:I

    neg-int p1, p1

    iput p1, p5, Landroid/graphics/Paint$FontMetricsInt;->ascent:I

    const/4 p2, 0x0

    iput p2, p5, Landroid/graphics/Paint$FontMetricsInt;->descent:I

    iput p1, p5, Landroid/graphics/Paint$FontMetricsInt;->top:I

    iput p2, p5, Landroid/graphics/Paint$FontMetricsInt;->bottom:I

    :cond_0
    iget p1, p0, Lle0;->i:I

    return p1
.end method
