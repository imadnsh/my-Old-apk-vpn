.class public final LCW0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lcom/google/android/material/button/MaterialButton;

.field public b:LBS1;

.field public c:LKY1;

.field public d:Lm;

.field public e:I

.field public f:I

.field public g:I

.field public h:I

.field public i:I

.field public j:I

.field public k:Landroid/graphics/PorterDuff$Mode;

.field public l:Landroid/content/res/ColorStateList;

.field public m:Landroid/content/res/ColorStateList;

.field public n:Landroid/content/res/ColorStateList;

.field public o:LRW0;

.field public p:Z

.field public q:Z

.field public r:Z

.field public s:Z

.field public t:Z

.field public u:Landroid/graphics/drawable/RippleDrawable;

.field public v:I


# direct methods
.method public constructor <init>(Lcom/google/android/material/button/MaterialButton;LBS1;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-boolean v0, p0, LCW0;->p:Z

    iput-boolean v0, p0, LCW0;->q:Z

    iput-boolean v0, p0, LCW0;->r:Z

    const/4 v0, 0x1

    iput-boolean v0, p0, LCW0;->t:Z

    iput-object p1, p0, LCW0;->a:Lcom/google/android/material/button/MaterialButton;

    iput-object p2, p0, LCW0;->b:LBS1;

    return-void
.end method


# virtual methods
.method public final a(Z)LRW0;
    .locals 2

    iget-object v0, p0, LCW0;->u:Landroid/graphics/drawable/RippleDrawable;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/graphics/drawable/LayerDrawable;->getNumberOfLayers()I

    move-result v0

    if-lez v0, :cond_0

    iget-object v0, p0, LCW0;->u:Landroid/graphics/drawable/RippleDrawable;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/graphics/drawable/LayerDrawable;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v0

    check-cast v0, Landroid/graphics/drawable/InsetDrawable;

    invoke-virtual {v0}, Landroid/graphics/drawable/DrawableWrapper;->getDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    check-cast v0, Landroid/graphics/drawable/LayerDrawable;

    xor-int/lit8 p1, p1, 0x1

    invoke-virtual {v0, p1}, Landroid/graphics/drawable/LayerDrawable;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object p1

    check-cast p1, LRW0;

    return-object p1

    :cond_0
    const/4 p1, 0x0

    return-object p1
.end method

.method public final b(II)V
    .locals 8

    iget-object v0, p0, LCW0;->a:Lcom/google/android/material/button/MaterialButton;

    invoke-virtual {v0}, Landroid/view/View;->getPaddingStart()I

    move-result v1

    invoke-virtual {v0}, Landroid/view/View;->getPaddingTop()I

    move-result v2

    invoke-virtual {v0}, Landroid/view/View;->getPaddingEnd()I

    move-result v3

    invoke-virtual {v0}, Landroid/view/View;->getPaddingBottom()I

    move-result v4

    iget v5, p0, LCW0;->g:I

    iget v6, p0, LCW0;->h:I

    iput p2, p0, LCW0;->h:I

    iput p1, p0, LCW0;->g:I

    iget-boolean v7, p0, LCW0;->q:Z

    if-nez v7, :cond_0

    invoke-virtual {p0}, LCW0;->c()V

    :cond_0
    add-int/2addr v2, p1

    sub-int/2addr v2, v5

    add-int/2addr v4, p2

    sub-int/2addr v4, v6

    invoke-virtual {v0, v1, v2, v3, v4}, Landroid/view/View;->setPaddingRelative(IIII)V

    return-void
.end method

.method public final c()V
    .locals 12

    new-instance v0, LRW0;

    iget-object v1, p0, LCW0;->b:LBS1;

    invoke-direct {v0, v1}, LRW0;-><init>(LBS1;)V

    iget-object v1, p0, LCW0;->c:LKY1;

    if-eqz v1, :cond_0

    invoke-virtual {v0, v1}, LRW0;->o(LKY1;)V

    :cond_0
    iget-object v1, p0, LCW0;->d:Lm;

    if-eqz v1, :cond_1

    iput-object v1, v0, LRW0;->E:Lm;

    :cond_1
    iget-object v1, p0, LCW0;->a:Lcom/google/android/material/button/MaterialButton;

    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v2

    invoke-virtual {v0, v2}, LRW0;->m(Landroid/content/Context;)V

    iget-object v2, p0, LCW0;->l:Landroid/content/res/ColorStateList;

    invoke-virtual {v0, v2}, LRW0;->setTintList(Landroid/content/res/ColorStateList;)V

    iget-object v2, p0, LCW0;->k:Landroid/graphics/PorterDuff$Mode;

    if-eqz v2, :cond_2

    invoke-virtual {v0, v2}, LRW0;->setTintMode(Landroid/graphics/PorterDuff$Mode;)V

    :cond_2
    iget v2, p0, LCW0;->j:I

    int-to-float v2, v2

    iget-object v3, p0, LCW0;->m:Landroid/content/res/ColorStateList;

    iget-object v4, v0, LRW0;->b:LPW0;

    iput v2, v4, LPW0;->j:F

    invoke-virtual {v0}, LRW0;->invalidateSelf()V

    iget-object v2, v0, LRW0;->b:LPW0;

    iget-object v4, v2, LPW0;->d:Landroid/content/res/ColorStateList;

    if-eq v4, v3, :cond_3

    iput-object v3, v2, LPW0;->d:Landroid/content/res/ColorStateList;

    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getState()[I

    move-result-object v2

    invoke-virtual {v0, v2}, LRW0;->onStateChange([I)Z

    :cond_3
    new-instance v2, LRW0;

    iget-object v3, p0, LCW0;->b:LBS1;

    invoke-direct {v2, v3}, LRW0;-><init>(LBS1;)V

    iget-object v3, p0, LCW0;->c:LKY1;

    if-eqz v3, :cond_4

    invoke-virtual {v2, v3}, LRW0;->o(LKY1;)V

    :cond_4
    const/4 v3, 0x0

    invoke-virtual {v2, v3}, LRW0;->setTint(I)V

    iget v4, p0, LCW0;->j:I

    int-to-float v4, v4

    iget-boolean v5, p0, LCW0;->p:Z

    if-eqz v5, :cond_5

    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v5

    const v6, 0x7f04015a

    invoke-static {v6, v1}, LK8;->j0(ILandroid/view/View;)Landroid/util/TypedValue;

    move-result-object v6

    invoke-static {v5, v6}, LLV1;->Y(Landroid/content/Context;Landroid/util/TypedValue;)I

    move-result v5

    goto :goto_0

    :cond_5
    move v5, v3

    :goto_0
    iget-object v6, v2, LRW0;->b:LPW0;

    iput v4, v6, LPW0;->j:F

    invoke-virtual {v2}, LRW0;->invalidateSelf()V

    invoke-static {v5}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object v4

    iget-object v5, v2, LRW0;->b:LPW0;

    iget-object v6, v5, LPW0;->d:Landroid/content/res/ColorStateList;

    if-eq v6, v4, :cond_6

    iput-object v4, v5, LPW0;->d:Landroid/content/res/ColorStateList;

    invoke-virtual {v2}, Landroid/graphics/drawable/Drawable;->getState()[I

    move-result-object v4

    invoke-virtual {v2, v4}, LRW0;->onStateChange([I)Z

    :cond_6
    new-instance v4, LRW0;

    iget-object v5, p0, LCW0;->b:LBS1;

    invoke-direct {v4, v5}, LRW0;-><init>(LBS1;)V

    iput-object v4, p0, LCW0;->o:LRW0;

    iget-object v5, p0, LCW0;->c:LKY1;

    if-eqz v5, :cond_7

    invoke-virtual {v4, v5}, LRW0;->o(LKY1;)V

    :cond_7
    iget-object v4, p0, LCW0;->o:LRW0;

    const/4 v5, -0x1

    invoke-virtual {v4, v5}, LRW0;->setTint(I)V

    new-instance v4, Landroid/graphics/drawable/RippleDrawable;

    iget-object v5, p0, LCW0;->n:Landroid/content/res/ColorStateList;

    invoke-static {v5}, LpJ1;->b(Landroid/content/res/ColorStateList;)Landroid/content/res/ColorStateList;

    move-result-object v5

    new-instance v7, Landroid/graphics/drawable/LayerDrawable;

    const/4 v6, 0x2

    new-array v6, v6, [Landroid/graphics/drawable/Drawable;

    aput-object v2, v6, v3

    const/4 v2, 0x1

    aput-object v0, v6, v2

    invoke-direct {v7, v6}, Landroid/graphics/drawable/LayerDrawable;-><init>([Landroid/graphics/drawable/Drawable;)V

    new-instance v6, Landroid/graphics/drawable/InsetDrawable;

    iget v8, p0, LCW0;->e:I

    iget v9, p0, LCW0;->g:I

    iget v10, p0, LCW0;->f:I

    iget v11, p0, LCW0;->h:I

    invoke-direct/range {v6 .. v11}, Landroid/graphics/drawable/InsetDrawable;-><init>(Landroid/graphics/drawable/Drawable;IIII)V

    iget-object v0, p0, LCW0;->o:LRW0;

    invoke-direct {v4, v5, v6, v0}, Landroid/graphics/drawable/RippleDrawable;-><init>(Landroid/content/res/ColorStateList;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    iput-object v4, p0, LCW0;->u:Landroid/graphics/drawable/RippleDrawable;

    invoke-virtual {v1, v4}, Lcom/google/android/material/button/MaterialButton;->setInternalBackground(Landroid/graphics/drawable/Drawable;)V

    invoke-virtual {p0, v3}, LCW0;->a(Z)LRW0;

    move-result-object v0

    if-eqz v0, :cond_8

    iget v2, p0, LCW0;->v:I

    int-to-float v2, v2

    invoke-virtual {v0, v2}, LRW0;->p(F)V

    invoke-virtual {v1}, Landroid/view/View;->getDrawableState()[I

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/graphics/drawable/Drawable;->setState([I)Z

    :cond_8
    return-void
.end method

.method public final d()V
    .locals 3

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, LCW0;->a(Z)LRW0;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v1, p0, LCW0;->b:LBS1;

    invoke-virtual {v0, v1}, LRW0;->r(LBS1;)V

    iget-object v1, p0, LCW0;->c:LKY1;

    if-eqz v1, :cond_0

    invoke-virtual {v0, v1}, LRW0;->o(LKY1;)V

    :cond_0
    const/4 v0, 0x1

    invoke-virtual {p0, v0}, LCW0;->a(Z)LRW0;

    move-result-object v1

    if-eqz v1, :cond_1

    iget-object v2, p0, LCW0;->b:LBS1;

    invoke-virtual {v1, v2}, LRW0;->r(LBS1;)V

    iget-object v2, p0, LCW0;->c:LKY1;

    if-eqz v2, :cond_1

    invoke-virtual {v1, v2}, LRW0;->o(LKY1;)V

    :cond_1
    iget-object v1, p0, LCW0;->u:Landroid/graphics/drawable/RippleDrawable;

    if-eqz v1, :cond_3

    invoke-virtual {v1}, Landroid/graphics/drawable/LayerDrawable;->getNumberOfLayers()I

    move-result v1

    if-le v1, v0, :cond_3

    iget-object v1, p0, LCW0;->u:Landroid/graphics/drawable/RippleDrawable;

    invoke-virtual {v1}, Landroid/graphics/drawable/LayerDrawable;->getNumberOfLayers()I

    move-result v1

    const/4 v2, 0x2

    if-le v1, v2, :cond_2

    iget-object v0, p0, LCW0;->u:Landroid/graphics/drawable/RippleDrawable;

    invoke-virtual {v0, v2}, Landroid/graphics/drawable/LayerDrawable;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v0

    check-cast v0, LeT1;

    goto :goto_0

    :cond_2
    iget-object v1, p0, LCW0;->u:Landroid/graphics/drawable/RippleDrawable;

    invoke-virtual {v1, v0}, Landroid/graphics/drawable/LayerDrawable;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v0

    check-cast v0, LeT1;

    goto :goto_0

    :cond_3
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_5

    instance-of v1, v0, LRW0;

    if-eqz v1, :cond_4

    check-cast v0, LRW0;

    iget-object v1, p0, LCW0;->b:LBS1;

    invoke-virtual {v0, v1}, LRW0;->r(LBS1;)V

    iget-object v1, p0, LCW0;->c:LKY1;

    if-eqz v1, :cond_5

    invoke-virtual {v0, v1}, LRW0;->o(LKY1;)V

    return-void

    :cond_4
    iget-object v1, p0, LCW0;->b:LBS1;

    invoke-interface {v1}, LBS1;->c()LDS1;

    move-result-object v1

    invoke-interface {v0, v1}, LeT1;->setShapeAppearanceModel(LDS1;)V

    :cond_5
    return-void
.end method

.method public final e()V
    .locals 6

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, LCW0;->a(Z)LRW0;

    move-result-object v1

    const/4 v2, 0x1

    invoke-virtual {p0, v2}, LCW0;->a(Z)LRW0;

    move-result-object v2

    if-eqz v1, :cond_2

    iget v3, p0, LCW0;->j:I

    int-to-float v3, v3

    iget-object v4, p0, LCW0;->m:Landroid/content/res/ColorStateList;

    iget-object v5, v1, LRW0;->b:LPW0;

    iput v3, v5, LPW0;->j:F

    invoke-virtual {v1}, LRW0;->invalidateSelf()V

    iget-object v3, v1, LRW0;->b:LPW0;

    iget-object v5, v3, LPW0;->d:Landroid/content/res/ColorStateList;

    if-eq v5, v4, :cond_0

    iput-object v4, v3, LPW0;->d:Landroid/content/res/ColorStateList;

    invoke-virtual {v1}, Landroid/graphics/drawable/Drawable;->getState()[I

    move-result-object v3

    invoke-virtual {v1, v3}, LRW0;->onStateChange([I)Z

    :cond_0
    if-eqz v2, :cond_2

    iget v1, p0, LCW0;->j:I

    int-to-float v1, v1

    iget-boolean v3, p0, LCW0;->p:Z

    if-eqz v3, :cond_1

    iget-object v0, p0, LCW0;->a:Lcom/google/android/material/button/MaterialButton;

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v3

    const v4, 0x7f04015a

    invoke-static {v4, v0}, LK8;->j0(ILandroid/view/View;)Landroid/util/TypedValue;

    move-result-object v0

    invoke-static {v3, v0}, LLV1;->Y(Landroid/content/Context;Landroid/util/TypedValue;)I

    move-result v0

    :cond_1
    iget-object v3, v2, LRW0;->b:LPW0;

    iput v1, v3, LPW0;->j:F

    invoke-virtual {v2}, LRW0;->invalidateSelf()V

    invoke-static {v0}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object v0

    iget-object v1, v2, LRW0;->b:LPW0;

    iget-object v3, v1, LPW0;->d:Landroid/content/res/ColorStateList;

    if-eq v3, v0, :cond_2

    iput-object v0, v1, LPW0;->d:Landroid/content/res/ColorStateList;

    invoke-virtual {v2}, Landroid/graphics/drawable/Drawable;->getState()[I

    move-result-object v0

    invoke-virtual {v2, v0}, LRW0;->onStateChange([I)Z

    :cond_2
    return-void
.end method
