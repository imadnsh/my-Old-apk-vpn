.class public final LEw1;
.super Landroid/view/ViewGroup;
.source "SourceFile"

# interfaces
.implements LJ61;
.implements LuB1;


# static fields
.field public static final u:Landroid/util/TypedValue;

.field public static v:LEw1;

.field public static w:LEw1;

.field public static final x:LDw1;


# instance fields
.field public a:Ljava/lang/Integer;

.field public b:Ljava/lang/Integer;

.field public c:Z

.field public d:Z

.field public e:F

.field public f:F

.field public g:F

.field public h:F

.field public i:F

.field public j:F

.field public k:Ljava/lang/Integer;

.field public l:Ljava/lang/String;

.field public m:Z

.field public n:LOp1;

.field public o:I

.field public p:Z

.field public q:J

.field public r:I

.field public s:Z

.field public t:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Landroid/util/TypedValue;

    invoke-direct {v0}, Landroid/util/TypedValue;-><init>()V

    sput-object v0, LEw1;->u:Landroid/util/TypedValue;

    new-instance v0, LDw1;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LDw1;-><init>(I)V

    sput-object v0, LEw1;->x:LDw1;

    return-void
.end method

.method private final getHasBorderRadii()Z
    .locals 2

    iget v0, p0, LEw1;->e:F

    const/4 v1, 0x0

    cmpg-float v0, v0, v1

    if-nez v0, :cond_0

    iget v0, p0, LEw1;->f:F

    cmpg-float v0, v0, v1

    if-nez v0, :cond_0

    iget v0, p0, LEw1;->g:F

    cmpg-float v0, v0, v1

    if-nez v0, :cond_0

    iget v0, p0, LEw1;->h:F

    cmpg-float v0, v0, v1

    if-nez v0, :cond_0

    iget v0, p0, LEw1;->i:F

    cmpg-float v0, v0, v1

    if-nez v0, :cond_0

    const/4 v0, 0x0

    return v0

    :cond_0
    const/4 v0, 0x1

    return v0
.end method

.method public static k(Loi;)Z
    .locals 3

    invoke-virtual {p0}, Loi;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_0
    move-object v0, p0

    check-cast v0, Li1;

    invoke-virtual {v0}, Li1;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-virtual {v0}, Li1;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/View;

    instance-of v1, v0, LEw1;

    if-eqz v1, :cond_1

    move-object v1, v0

    check-cast v1, LEw1;

    iget-boolean v2, v1, LEw1;->t:Z

    if-nez v2, :cond_2

    invoke-virtual {v1}, Landroid/view/View;->isPressed()Z

    move-result v1

    if-eqz v1, :cond_1

    goto :goto_0

    :cond_1
    instance-of v1, v0, Landroid/view/ViewGroup;

    if-eqz v1, :cond_0

    check-cast v0, Landroid/view/ViewGroup;

    new-instance v1, Loi;

    const/16 v2, 0x8

    invoke-direct {v1, v0, v2}, Loi;-><init>(Ljava/lang/Object;I)V

    invoke-static {v1}, LEw1;->k(Loi;)Z

    move-result v0

    if-eqz v0, :cond_0

    :cond_2
    :goto_0
    const/4 p0, 0x1

    return p0

    :cond_3
    const/4 p0, 0x0

    return p0
.end method


# virtual methods
.method public final a()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final b(Landroid/view/MotionEvent;)Z
    .locals 6

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    move-result v0

    const/4 v1, 0x3

    const/4 v2, 0x0

    if-eq v0, v1, :cond_d

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    move-result v0

    const/4 v1, 0x1

    if-eq v0, v1, :cond_d

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result p1

    const/4 v0, 0x6

    if-ne p1, v0, :cond_0

    goto/16 :goto_7

    :cond_0
    move p1, v2

    :goto_0
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v0

    if-ge p1, v0, :cond_1

    move v0, v1

    goto :goto_1

    :cond_1
    move v0, v2

    :goto_1
    if-eqz v0, :cond_9

    add-int/lit8 v0, p1, 0x1

    invoke-virtual {p0, p1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object p1

    if-eqz p1, :cond_8

    instance-of v3, p1, LEw1;

    if-eqz v3, :cond_2

    move-object v3, p1

    check-cast v3, LEw1;

    iget-boolean v4, v3, LEw1;->t:Z

    if-nez v4, :cond_c

    invoke-virtual {v3}, Landroid/view/View;->isPressed()Z

    move-result v3

    if-eqz v3, :cond_2

    goto/16 :goto_6

    :cond_2
    instance-of v3, p1, Landroid/view/ViewGroup;

    if-eqz v3, :cond_7

    check-cast p1, Landroid/view/ViewGroup;

    new-instance v3, Li1;

    const/16 v4, 0xa

    invoke-direct {v3, p1, v4}, Li1;-><init>(Ljava/lang/Object;I)V

    :cond_3
    invoke-virtual {v3}, Li1;->hasNext()Z

    move-result p1

    if-eqz p1, :cond_6

    invoke-virtual {v3}, Li1;->next()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/view/View;

    instance-of v4, p1, LEw1;

    if-eqz v4, :cond_4

    move-object v4, p1

    check-cast v4, LEw1;

    iget-boolean v5, v4, LEw1;->t:Z

    if-nez v5, :cond_5

    invoke-virtual {v4}, Landroid/view/View;->isPressed()Z

    move-result v4

    if-eqz v4, :cond_4

    goto :goto_2

    :cond_4
    instance-of v4, p1, Landroid/view/ViewGroup;

    if-eqz v4, :cond_3

    check-cast p1, Landroid/view/ViewGroup;

    new-instance v4, Loi;

    const/16 v5, 0x8

    invoke-direct {v4, p1, v5}, Loi;-><init>(Ljava/lang/Object;I)V

    invoke-static {v4}, LEw1;->k(Loi;)Z

    move-result p1

    if-eqz p1, :cond_3

    :cond_5
    :goto_2
    move p1, v1

    goto :goto_3

    :cond_6
    move p1, v2

    :goto_3
    if-eqz p1, :cond_7

    goto :goto_6

    :cond_7
    move p1, v0

    goto :goto_0

    :cond_8
    new-instance p1, Ljava/lang/IndexOutOfBoundsException;

    invoke-direct {p1}, Ljava/lang/IndexOutOfBoundsException;-><init>()V

    throw p1

    :cond_9
    sget-object p1, LEw1;->v:LEw1;

    if-nez p1, :cond_a

    sput-object p0, LEw1;->v:LEw1;

    :goto_4
    move v2, v1

    goto :goto_6

    :cond_a
    iget-boolean v0, p0, LEw1;->m:Z

    if-eqz v0, :cond_b

    if-ne p1, p0, :cond_c

    :goto_5
    goto :goto_4

    :cond_b
    iget-boolean p1, p1, LEw1;->m:Z

    if-nez p1, :cond_c

    goto :goto_5

    :cond_c
    :goto_6
    if-eqz v2, :cond_d

    iput-boolean v1, p0, LEw1;->t:Z

    :cond_d
    :goto_7
    return v2
.end method

.method public final c()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final d()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final dispatchDrawableHotspotChanged(FF)V
    .locals 0

    return-void
.end method

.method public final drawableHotspotChanged(FF)V
    .locals 1

    sget-object v0, LEw1;->v:LEw1;

    if-eqz v0, :cond_1

    if-ne v0, p0, :cond_0

    goto :goto_0

    :cond_0
    return-void

    :cond_1
    :goto_0
    invoke-super {p0, p1, p2}, Landroid/view/View;->drawableHotspotChanged(FF)V

    return-void
.end method

.method public final f(Ljg0;)Ljava/lang/Boolean;
    .locals 1

    const-string v0, "handler"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 p1, 0x0

    return-object p1
.end method

.method public final g(Landroid/view/View;Landroid/view/MotionEvent;)Ljava/lang/Boolean;
    .locals 0

    if-eqz p1, :cond_0

    invoke-virtual {p1, p2}, Landroid/view/View;->onTouchEvent(Landroid/view/MotionEvent;)Z

    move-result p1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1

    :cond_0
    const/4 p1, 0x0

    return-object p1
.end method

.method public final getBorderBottomLeftRadius()F
    .locals 1

    iget v0, p0, LEw1;->h:F

    return v0
.end method

.method public final getBorderBottomRightRadius()F
    .locals 1

    iget v0, p0, LEw1;->i:F

    return v0
.end method

.method public final getBorderColor()Ljava/lang/Integer;
    .locals 1

    iget-object v0, p0, LEw1;->k:Ljava/lang/Integer;

    return-object v0
.end method

.method public final getBorderRadius()F
    .locals 1

    iget v0, p0, LEw1;->e:F

    return v0
.end method

.method public final getBorderStyle()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LEw1;->l:Ljava/lang/String;

    return-object v0
.end method

.method public final getBorderTopLeftRadius()F
    .locals 1

    iget v0, p0, LEw1;->f:F

    return v0
.end method

.method public final getBorderTopRightRadius()F
    .locals 1

    iget v0, p0, LEw1;->g:F

    return v0
.end method

.method public final getBorderWidth()F
    .locals 1

    iget v0, p0, LEw1;->j:F

    return v0
.end method

.method public final getExclusive()Z
    .locals 1

    iget-boolean v0, p0, LEw1;->m:Z

    return v0
.end method

.method public getPointerEvents()LOp1;
    .locals 1

    iget-object v0, p0, LEw1;->n:LOp1;

    return-object v0
.end method

.method public final getRippleColor()Ljava/lang/Integer;
    .locals 1

    iget-object v0, p0, LEw1;->a:Ljava/lang/Integer;

    return-object v0
.end method

.method public final getRippleRadius()Ljava/lang/Integer;
    .locals 1

    iget-object v0, p0, LEw1;->b:Ljava/lang/Integer;

    return-object v0
.end method

.method public final getUseBorderlessDrawable()Z
    .locals 1

    iget-boolean v0, p0, LEw1;->d:Z

    return v0
.end method

.method public final getUseDrawableOnForeground()Z
    .locals 1

    iget-boolean v0, p0, LEw1;->c:Z

    return v0
.end method

.method public final h(Landroid/view/MotionEvent;)V
    .locals 0

    return-void
.end method

.method public final i(Landroid/view/MotionEvent;)V
    .locals 0

    sget-object p1, LEw1;->v:LEw1;

    if-ne p1, p0, :cond_0

    const/4 p1, 0x0

    sput-object p1, LEw1;->v:LEw1;

    sput-object p0, LEw1;->w:LEw1;

    :cond_0
    const/4 p1, 0x0

    iput-boolean p1, p0, LEw1;->t:Z

    return-void
.end method

.method public final j()[F
    .locals 8

    iget v0, p0, LEw1;->f:F

    iget v1, p0, LEw1;->g:F

    iget v2, p0, LEw1;->i:F

    iget v3, p0, LEw1;->h:F

    const/16 v4, 0x8

    new-array v5, v4, [F

    const/4 v6, 0x0

    aput v0, v5, v6

    const/4 v7, 0x1

    aput v0, v5, v7

    const/4 v0, 0x2

    aput v1, v5, v0

    const/4 v0, 0x3

    aput v1, v5, v0

    const/4 v0, 0x4

    aput v2, v5, v0

    const/4 v0, 0x5

    aput v2, v5, v0

    const/4 v0, 0x6

    aput v3, v5, v0

    const/4 v0, 0x7

    aput v3, v5, v0

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0, v4}, Ljava/util/ArrayList;-><init>(I)V

    :goto_0
    if-ge v6, v4, :cond_1

    aget v1, v5, v6

    const/4 v2, 0x0

    cmpg-float v2, v1, v2

    if-nez v2, :cond_0

    iget v1, p0, LEw1;->e:F

    :cond_0
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v6, v6, 0x1

    goto :goto_0

    :cond_1
    invoke-static {v0}, Ltz;->s1(Ljava/util/List;)[F

    move-result-object v0

    return-object v0
.end method

.method public final l()V
    .locals 13

    iget-boolean v0, p0, LEw1;->p:Z

    if-nez v0, :cond_0

    goto/16 :goto_6

    :cond_0
    const/4 v0, 0x0

    iput-boolean v0, p0, LEw1;->p:Z

    iget v1, p0, LEw1;->o:I

    const/4 v2, 0x0

    if-nez v1, :cond_1

    invoke-virtual {p0, v2}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    :cond_1
    invoke-virtual {p0, v2}, Landroid/view/View;->setForeground(Landroid/graphics/drawable/Drawable;)V

    iget-object v1, p0, LEw1;->a:Ljava/lang/Integer;

    const/4 v3, 0x1

    if-nez v1, :cond_2

    goto :goto_0

    :cond_2
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    if-nez v1, :cond_3

    move-object v1, v2

    goto :goto_3

    :cond_3
    :goto_0
    const v1, 0x101009e

    filled-new-array {v1}, [I

    move-result-object v1

    filled-new-array {v1}, [[I

    move-result-object v1

    iget-object v4, p0, LEw1;->b:Ljava/lang/Integer;

    iget-object v5, p0, LEw1;->a:Ljava/lang/Integer;

    if-eqz v5, :cond_4

    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v5

    filled-new-array {v5}, [I

    move-result-object v5

    new-instance v6, Landroid/content/res/ColorStateList;

    invoke-direct {v6, v1, v5}, Landroid/content/res/ColorStateList;-><init>([[I[I)V

    goto :goto_1

    :cond_4
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v5

    invoke-virtual {v5}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v5

    const v6, 0x101042c

    sget-object v7, LEw1;->u:Landroid/util/TypedValue;

    invoke-virtual {v5, v6, v7, v3}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    iget v5, v7, Landroid/util/TypedValue;->data:I

    filled-new-array {v5}, [I

    move-result-object v5

    new-instance v6, Landroid/content/res/ColorStateList;

    invoke-direct {v6, v1, v5}, Landroid/content/res/ColorStateList;-><init>([[I[I)V

    :goto_1
    new-instance v1, Landroid/graphics/drawable/RippleDrawable;

    iget-boolean v5, p0, LEw1;->d:Z

    if-eqz v5, :cond_5

    move-object v5, v2

    goto :goto_2

    :cond_5
    new-instance v5, Landroid/graphics/drawable/ShapeDrawable;

    new-instance v7, Landroid/graphics/drawable/shapes/RectShape;

    invoke-direct {v7}, Landroid/graphics/drawable/shapes/RectShape;-><init>()V

    invoke-direct {v5, v7}, Landroid/graphics/drawable/ShapeDrawable;-><init>(Landroid/graphics/drawable/shapes/Shape;)V

    :goto_2
    invoke-direct {v1, v6, v2, v5}, Landroid/graphics/drawable/RippleDrawable;-><init>(Landroid/content/res/ColorStateList;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    if-eqz v4, :cond_6

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    int-to-float v4, v4

    invoke-static {v4}, Lth0;->X(F)F

    move-result v4

    float-to-int v4, v4

    invoke-virtual {v1, v4}, Landroid/graphics/drawable/RippleDrawable;->setRadius(I)V

    :cond_6
    :goto_3
    new-instance v4, Landroid/graphics/drawable/PaintDrawable;

    invoke-direct {v4, v0}, Landroid/graphics/drawable/PaintDrawable;-><init>(I)V

    invoke-direct {p0}, LEw1;->getHasBorderRadii()Z

    move-result v5

    if-eqz v5, :cond_7

    invoke-virtual {p0}, LEw1;->j()[F

    move-result-object v5

    invoke-virtual {v4, v5}, Landroid/graphics/drawable/PaintDrawable;->setCornerRadii([F)V

    :cond_7
    iget v5, p0, LEw1;->j:F

    const/4 v6, 0x0

    cmpl-float v5, v5, v6

    const/4 v7, 0x2

    if-lez v5, :cond_b

    invoke-virtual {v4}, Landroid/graphics/drawable/ShapeDrawable;->getPaint()Landroid/graphics/Paint;

    move-result-object v5

    sget-object v8, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    invoke-virtual {v5, v8}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    iget v8, p0, LEw1;->j:F

    invoke-virtual {v5, v8}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    iget-object v8, p0, LEw1;->k:Ljava/lang/Integer;

    if-eqz v8, :cond_8

    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    move-result v8

    goto :goto_4

    :cond_8
    const/high16 v8, -0x1000000

    :goto_4
    invoke-virtual {v5, v8}, Landroid/graphics/Paint;->setColor(I)V

    iget-object v8, p0, LEw1;->l:Ljava/lang/String;

    const-string v9, "dotted"

    invoke-static {v8, v9}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    const/4 v10, 0x4

    const/4 v11, 0x3

    if-eqz v9, :cond_9

    new-instance v8, Landroid/graphics/DashPathEffect;

    iget v9, p0, LEw1;->j:F

    new-array v10, v10, [F

    aput v9, v10, v0

    aput v9, v10, v3

    aput v9, v10, v7

    aput v9, v10, v11

    invoke-direct {v8, v10, v6}, Landroid/graphics/DashPathEffect;-><init>([FF)V

    goto :goto_5

    :cond_9
    const-string v9, "dashed"

    invoke-static {v8, v9}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_a

    new-instance v8, Landroid/graphics/DashPathEffect;

    iget v9, p0, LEw1;->j:F

    int-to-float v12, v11

    mul-float/2addr v9, v12

    new-array v10, v10, [F

    aput v9, v10, v0

    aput v9, v10, v3

    aput v9, v10, v7

    aput v9, v10, v11

    invoke-direct {v8, v10, v6}, Landroid/graphics/DashPathEffect;-><init>([FF)V

    goto :goto_5

    :cond_a
    move-object v8, v2

    :goto_5
    invoke-virtual {v5, v8}, Landroid/graphics/Paint;->setPathEffect(Landroid/graphics/PathEffect;)Landroid/graphics/PathEffect;

    :cond_b
    invoke-direct {p0}, LEw1;->getHasBorderRadii()Z

    move-result v5

    if-eqz v5, :cond_c

    if-eqz v1, :cond_c

    new-instance v5, Landroid/graphics/drawable/PaintDrawable;

    const/4 v6, -0x1

    invoke-direct {v5, v6}, Landroid/graphics/drawable/PaintDrawable;-><init>(I)V

    invoke-virtual {p0}, LEw1;->j()[F

    move-result-object v6

    invoke-virtual {v5, v6}, Landroid/graphics/drawable/PaintDrawable;->setCornerRadii([F)V

    const v6, 0x102002e

    invoke-virtual {v1, v6, v5}, Landroid/graphics/drawable/RippleDrawable;->setDrawableByLayerId(ILandroid/graphics/drawable/Drawable;)Z

    :cond_c
    iget-boolean v5, p0, LEw1;->c:Z

    if-eqz v5, :cond_e

    invoke-virtual {p0, v1}, Landroid/view/View;->setForeground(Landroid/graphics/drawable/Drawable;)V

    iget v0, p0, LEw1;->o:I

    if-eqz v0, :cond_d

    invoke-virtual {p0, v0, v4, v2}, LEw1;->m(ILandroid/graphics/drawable/PaintDrawable;Landroid/graphics/drawable/RippleDrawable;)V

    :cond_d
    :goto_6
    return-void

    :cond_e
    iget v2, p0, LEw1;->o:I

    if-nez v2, :cond_f

    iget-object v5, p0, LEw1;->a:Ljava/lang/Integer;

    if-nez v5, :cond_f

    new-instance v2, Landroid/graphics/drawable/LayerDrawable;

    new-array v5, v7, [Landroid/graphics/drawable/Drawable;

    aput-object v1, v5, v0

    aput-object v4, v5, v3

    invoke-direct {v2, v5}, Landroid/graphics/drawable/LayerDrawable;-><init>([Landroid/graphics/drawable/Drawable;)V

    invoke-virtual {p0, v2}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    return-void

    :cond_f
    invoke-virtual {p0, v2, v4, v1}, LEw1;->m(ILandroid/graphics/drawable/PaintDrawable;Landroid/graphics/drawable/RippleDrawable;)V

    return-void
.end method

.method public final m(ILandroid/graphics/drawable/PaintDrawable;Landroid/graphics/drawable/RippleDrawable;)V
    .locals 5

    new-instance v0, Landroid/graphics/drawable/PaintDrawable;

    invoke-direct {v0, p1}, Landroid/graphics/drawable/PaintDrawable;-><init>(I)V

    invoke-direct {p0}, LEw1;->getHasBorderRadii()Z

    move-result p1

    if-eqz p1, :cond_0

    invoke-virtual {p0}, LEw1;->j()[F

    move-result-object p1

    invoke-virtual {v0, p1}, Landroid/graphics/drawable/PaintDrawable;->setCornerRadii([F)V

    :cond_0
    new-instance p1, Landroid/graphics/drawable/LayerDrawable;

    const/4 v1, 0x2

    const/4 v2, 0x1

    const/4 v3, 0x0

    if-eqz p3, :cond_1

    const/4 v4, 0x3

    new-array v4, v4, [Landroid/graphics/drawable/Drawable;

    aput-object v0, v4, v3

    aput-object p3, v4, v2

    aput-object p2, v4, v1

    goto :goto_0

    :cond_1
    new-array v4, v1, [Landroid/graphics/drawable/Drawable;

    aput-object v0, v4, v3

    aput-object p2, v4, v2

    :goto_0
    invoke-direct {p1, v4}, Landroid/graphics/drawable/LayerDrawable;-><init>([Landroid/graphics/drawable/Drawable;)V

    invoke-virtual {p0, p1}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    return-void
.end method

.method public final onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V
    .locals 2

    const-string v0, "info"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-super {p0, p1}, Landroid/view/View;->onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V

    const v0, 0x7f0a029a

    invoke-virtual {p0, v0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    move-result-object v0

    instance-of v1, v0, Ljava/lang/String;

    if-eqz v1, :cond_0

    check-cast v0, Ljava/lang/String;

    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityNodeInfo;->setViewIdResourceName(Ljava/lang/String;)V

    :cond_0
    return-void
.end method

.method public final onInterceptTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    const-string v0, "event"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-super {p0, p1}, Landroid/view/ViewGroup;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    invoke-virtual {p0, p1}, LEw1;->onTouchEvent(Landroid/view/MotionEvent;)Z

    invoke-virtual {p0}, Landroid/view/View;->isPressed()Z

    move-result p1

    return p1
.end method

.method public final onKeyUp(ILandroid/view/KeyEvent;)Z
    .locals 1

    const/4 v0, 0x1

    iput-boolean v0, p0, LEw1;->s:Z

    invoke-super {p0, p1, p2}, Landroid/view/View;->onKeyUp(ILandroid/view/KeyEvent;)Z

    move-result p1

    return p1
.end method

.method public final onLayout(ZIIII)V
    .locals 0

    return-void
.end method

.method public final onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 8

    const-string v0, "event"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getEventTime()J

    move-result-wide v0

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    move-result v2

    sget-object v3, LEw1;->v:LEw1;

    const/4 v4, 0x0

    if-eqz v3, :cond_1

    if-eq v3, p0, :cond_1

    iget-boolean v3, v3, LEw1;->m:Z

    if-eqz v3, :cond_1

    invoke-virtual {p0}, Landroid/view/View;->isPressed()Z

    move-result p1

    if-eqz p1, :cond_0

    invoke-virtual {p0, v4}, LEw1;->setPressed(Z)V

    :cond_0
    iput-wide v0, p0, LEw1;->q:J

    iput v2, p0, LEw1;->r:I

    return v4

    :cond_1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    move-result v3

    const/4 v5, 0x3

    if-ne v3, v5, :cond_2

    sget-object v3, LEw1;->v:LEw1;

    if-ne v3, p0, :cond_2

    const/4 v3, 0x0

    sput-object v3, LEw1;->v:LEw1;

    sput-object p0, LEw1;->w:LEw1;

    :cond_2
    iget-wide v6, p0, LEw1;->q:J

    cmp-long v3, v6, v0

    if-nez v3, :cond_4

    iget v3, p0, LEw1;->r:I

    if-ne v3, v2, :cond_4

    if-ne v2, v5, :cond_3

    goto :goto_0

    :cond_3
    return v4

    :cond_4
    :goto_0
    iput-wide v0, p0, LEw1;->q:J

    iput v2, p0, LEw1;->r:I

    invoke-super {p0, p1}, Landroid/view/View;->onTouchEvent(Landroid/view/MotionEvent;)Z

    move-result p1

    return p1
.end method

.method public final performClick()Z
    .locals 7

    const/4 v0, 0x0

    move v1, v0

    :goto_0
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v2

    const/4 v3, 0x1

    if-ge v1, v2, :cond_0

    move v2, v3

    goto :goto_1

    :cond_0
    move v2, v0

    :goto_1
    if-eqz v2, :cond_8

    add-int/lit8 v2, v1, 0x1

    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v1

    if-eqz v1, :cond_7

    instance-of v4, v1, LEw1;

    if-eqz v4, :cond_1

    move-object v4, v1

    check-cast v4, LEw1;

    iget-boolean v5, v4, LEw1;->t:Z

    if-nez v5, :cond_11

    invoke-virtual {v4}, Landroid/view/View;->isPressed()Z

    move-result v4

    if-eqz v4, :cond_1

    goto/16 :goto_6

    :cond_1
    instance-of v4, v1, Landroid/view/ViewGroup;

    if-eqz v4, :cond_6

    check-cast v1, Landroid/view/ViewGroup;

    new-instance v4, Li1;

    const/16 v5, 0xa

    invoke-direct {v4, v1, v5}, Li1;-><init>(Ljava/lang/Object;I)V

    :cond_2
    invoke-virtual {v4}, Li1;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_4

    invoke-virtual {v4}, Li1;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/view/View;

    instance-of v5, v1, LEw1;

    if-eqz v5, :cond_3

    move-object v5, v1

    check-cast v5, LEw1;

    iget-boolean v6, v5, LEw1;->t:Z

    if-nez v6, :cond_5

    invoke-virtual {v5}, Landroid/view/View;->isPressed()Z

    move-result v5

    if-eqz v5, :cond_3

    goto :goto_2

    :cond_3
    instance-of v5, v1, Landroid/view/ViewGroup;

    if-eqz v5, :cond_2

    check-cast v1, Landroid/view/ViewGroup;

    new-instance v5, Loi;

    const/16 v6, 0x8

    invoke-direct {v5, v1, v6}, Loi;-><init>(Ljava/lang/Object;I)V

    invoke-static {v5}, LEw1;->k(Loi;)Z

    move-result v1

    if-eqz v1, :cond_2

    goto :goto_2

    :cond_4
    move v3, v0

    :cond_5
    :goto_2
    if-eqz v3, :cond_6

    goto/16 :goto_6

    :cond_6
    move v1, v2

    goto :goto_0

    :cond_7
    new-instance v0, Ljava/lang/IndexOutOfBoundsException;

    invoke-direct {v0}, Ljava/lang/IndexOutOfBoundsException;-><init>()V

    throw v0

    :cond_8
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    const-string v2, "getContext(...)"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "accessibility"

    invoke-virtual {v1, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    const-string v2, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager"

    invoke-static {v1, v2}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Landroid/view/accessibility/AccessibilityManager;

    invoke-virtual {v1}, Landroid/view/accessibility/AccessibilityManager;->isTouchExplorationEnabled()Z

    move-result v1

    const/4 v2, 0x0

    if-eqz v1, :cond_b

    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v1

    move-object v3, v2

    :goto_3
    if-eqz v1, :cond_a

    instance-of v4, v1, LPw1;

    if-eqz v4, :cond_9

    move-object v3, v1

    check-cast v3, LPw1;

    :cond_9
    invoke-interface {v1}, Landroid/view/ViewParent;->getParent()Landroid/view/ViewParent;

    move-result-object v1

    goto :goto_3

    :cond_a
    if-eqz v3, :cond_f

    invoke-virtual {v3, p0}, LPw1;->i(LEw1;)V

    goto :goto_5

    :cond_b
    iget-boolean v1, p0, LEw1;->s:Z

    if-eqz v1, :cond_f

    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v1

    move-object v3, v2

    :goto_4
    if-eqz v1, :cond_d

    instance-of v4, v1, LPw1;

    if-eqz v4, :cond_c

    move-object v3, v1

    check-cast v3, LPw1;

    :cond_c
    invoke-interface {v1}, Landroid/view/ViewParent;->getParent()Landroid/view/ViewParent;

    move-result-object v1

    goto :goto_4

    :cond_d
    if-eqz v3, :cond_e

    invoke-virtual {v3, p0}, LPw1;->i(LEw1;)V

    :cond_e
    iput-boolean v0, p0, LEw1;->s:Z

    :cond_f
    :goto_5
    sget-object v1, LEw1;->w:LEw1;

    if-ne v1, p0, :cond_11

    sget-object v0, LEw1;->v:LEw1;

    if-ne v0, p0, :cond_10

    sput-object v2, LEw1;->v:LEw1;

    sput-object p0, LEw1;->w:LEw1;

    :cond_10
    sput-object v2, LEw1;->w:LEw1;

    invoke-super {p0}, Landroid/view/View;->performClick()Z

    move-result v0

    :cond_11
    :goto_6
    return v0
.end method

.method public setBackgroundColor(I)V
    .locals 0

    iput p1, p0, LEw1;->o:I

    const/4 p1, 0x1

    iput-boolean p1, p0, LEw1;->p:Z

    return-void
.end method

.method public final setBorderBottomLeftRadius(F)V
    .locals 1

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    mul-float/2addr p1, v0

    iput p1, p0, LEw1;->h:F

    const/4 p1, 0x1

    iput-boolean p1, p0, LEw1;->p:Z

    return-void
.end method

.method public final setBorderBottomRightRadius(F)V
    .locals 1

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    mul-float/2addr p1, v0

    iput p1, p0, LEw1;->i:F

    const/4 p1, 0x1

    iput-boolean p1, p0, LEw1;->p:Z

    return-void
.end method

.method public final setBorderColor(Ljava/lang/Integer;)V
    .locals 0

    iput-object p1, p0, LEw1;->k:Ljava/lang/Integer;

    const/4 p1, 0x1

    iput-boolean p1, p0, LEw1;->p:Z

    return-void
.end method

.method public final setBorderRadius(F)V
    .locals 1

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    mul-float/2addr p1, v0

    iput p1, p0, LEw1;->e:F

    const/4 p1, 0x1

    iput-boolean p1, p0, LEw1;->p:Z

    return-void
.end method

.method public final setBorderStyle(Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, LEw1;->l:Ljava/lang/String;

    const/4 p1, 0x1

    iput-boolean p1, p0, LEw1;->p:Z

    return-void
.end method

.method public final setBorderTopLeftRadius(F)V
    .locals 1

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    mul-float/2addr p1, v0

    iput p1, p0, LEw1;->f:F

    const/4 p1, 0x1

    iput-boolean p1, p0, LEw1;->p:Z

    return-void
.end method

.method public final setBorderTopRightRadius(F)V
    .locals 1

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    mul-float/2addr p1, v0

    iput p1, p0, LEw1;->g:F

    const/4 p1, 0x1

    iput-boolean p1, p0, LEw1;->p:Z

    return-void
.end method

.method public final setBorderWidth(F)V
    .locals 1

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    mul-float/2addr p1, v0

    iput p1, p0, LEw1;->j:F

    const/4 p1, 0x1

    iput-boolean p1, p0, LEw1;->p:Z

    return-void
.end method

.method public final setExclusive(Z)V
    .locals 0

    iput-boolean p1, p0, LEw1;->m:Z

    return-void
.end method

.method public setPointerEvents(LOp1;)V
    .locals 1

    const-string v0, "<set-?>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, LEw1;->n:LOp1;

    return-void
.end method

.method public setPressed(Z)V
    .locals 7

    iget-boolean v0, p0, LEw1;->m:Z

    const/4 v1, 0x0

    if-nez v0, :cond_9

    sget-object v0, LEw1;->v:LEw1;

    const/4 v2, 0x1

    if-eqz v0, :cond_0

    iget-boolean v0, v0, LEw1;->m:Z

    if-ne v0, v2, :cond_0

    goto/16 :goto_4

    :cond_0
    move v0, v1

    :goto_0
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v3

    if-ge v0, v3, :cond_1

    move v3, v2

    goto :goto_1

    :cond_1
    move v3, v1

    :goto_1
    if-eqz v3, :cond_a

    add-int/lit8 v3, v0, 0x1

    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v0

    if-eqz v0, :cond_8

    instance-of v4, v0, LEw1;

    if-eqz v4, :cond_2

    move-object v4, v0

    check-cast v4, LEw1;

    iget-boolean v5, v4, LEw1;->t:Z

    if-nez v5, :cond_9

    invoke-virtual {v4}, Landroid/view/View;->isPressed()Z

    move-result v4

    if-eqz v4, :cond_2

    goto :goto_4

    :cond_2
    instance-of v4, v0, Landroid/view/ViewGroup;

    if-eqz v4, :cond_7

    check-cast v0, Landroid/view/ViewGroup;

    new-instance v4, Li1;

    const/16 v5, 0xa

    invoke-direct {v4, v0, v5}, Li1;-><init>(Ljava/lang/Object;I)V

    :cond_3
    invoke-virtual {v4}, Li1;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_6

    invoke-virtual {v4}, Li1;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/View;

    instance-of v5, v0, LEw1;

    if-eqz v5, :cond_4

    move-object v5, v0

    check-cast v5, LEw1;

    iget-boolean v6, v5, LEw1;->t:Z

    if-nez v6, :cond_5

    invoke-virtual {v5}, Landroid/view/View;->isPressed()Z

    move-result v5

    if-eqz v5, :cond_4

    goto :goto_2

    :cond_4
    instance-of v5, v0, Landroid/view/ViewGroup;

    if-eqz v5, :cond_3

    check-cast v0, Landroid/view/ViewGroup;

    new-instance v5, Loi;

    const/16 v6, 0x8

    invoke-direct {v5, v0, v6}, Loi;-><init>(Ljava/lang/Object;I)V

    invoke-static {v5}, LEw1;->k(Loi;)Z

    move-result v0

    if-eqz v0, :cond_3

    :cond_5
    :goto_2
    move v0, v2

    goto :goto_3

    :cond_6
    move v0, v1

    :goto_3
    if-eqz v0, :cond_7

    goto :goto_4

    :cond_7
    move v0, v3

    goto :goto_0

    :cond_8
    new-instance p1, Ljava/lang/IndexOutOfBoundsException;

    invoke-direct {p1}, Ljava/lang/IndexOutOfBoundsException;-><init>()V

    throw p1

    :cond_9
    :goto_4
    move v2, v1

    :cond_a
    if-eqz p1, :cond_b

    sget-object v0, LEw1;->v:LEw1;

    if-eq v0, p0, :cond_b

    if-eqz v2, :cond_c

    :cond_b
    iput-boolean p1, p0, LEw1;->t:Z

    invoke-super {p0, p1}, Landroid/view/View;->setPressed(Z)V

    :cond_c
    if-nez p1, :cond_d

    sget-object p1, LEw1;->v:LEw1;

    if-ne p1, p0, :cond_d

    iput-boolean v1, p0, LEw1;->t:Z

    :cond_d
    return-void
.end method

.method public final setRippleColor(Ljava/lang/Integer;)V
    .locals 0

    iput-object p1, p0, LEw1;->a:Ljava/lang/Integer;

    const/4 p1, 0x1

    iput-boolean p1, p0, LEw1;->p:Z

    return-void
.end method

.method public final setRippleRadius(Ljava/lang/Integer;)V
    .locals 0

    iput-object p1, p0, LEw1;->b:Ljava/lang/Integer;

    const/4 p1, 0x1

    iput-boolean p1, p0, LEw1;->p:Z

    return-void
.end method

.method public final setTouched(Z)V
    .locals 0

    iput-boolean p1, p0, LEw1;->t:Z

    return-void
.end method

.method public final setUseBorderlessDrawable(Z)V
    .locals 0

    iput-boolean p1, p0, LEw1;->d:Z

    return-void
.end method

.method public final setUseDrawableOnForeground(Z)V
    .locals 0

    iput-boolean p1, p0, LEw1;->c:Z

    const/4 p1, 0x1

    iput-boolean p1, p0, LEw1;->p:Z

    return-void
.end method

.method public final shouldDelayChildPressedState()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method
