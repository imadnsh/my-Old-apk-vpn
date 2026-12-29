.class public Lcom/horcrux/svg/Z;
.super Lcom/horcrux/svg/g;
.source "SourceFile"


# instance fields
.field public f:LCK1;

.field public g:LCK1;

.field public h:Ljava/lang/String;

.field public i:I

.field public j:Lr92;

.field public k:Ljava/util/ArrayList;

.field public l:Ljava/util/ArrayList;

.field public m:Ljava/util/ArrayList;

.field public n:Ljava/util/ArrayList;

.field public o:Ljava/util/ArrayList;

.field public p:D


# direct methods
.method public constructor <init>(Lcom/facebook/react/bridge/ReactContext;)V
    .locals 2

    invoke-direct {p0, p1}, Lcom/horcrux/svg/g;-><init>(Lcom/facebook/react/bridge/ReactContext;)V

    const/4 p1, 0x0

    iput-object p1, p0, Lcom/horcrux/svg/Z;->f:LCK1;

    iput-object p1, p0, Lcom/horcrux/svg/Z;->g:LCK1;

    iput-object p1, p0, Lcom/horcrux/svg/Z;->h:Ljava/lang/String;

    const/4 p1, 0x1

    iput p1, p0, Lcom/horcrux/svg/Z;->i:I

    const-wide/high16 v0, 0x7ff8000000000000L    # Double.NaN

    iput-wide v0, p0, Lcom/horcrux/svg/Z;->p:D

    return-void
.end method


# virtual methods
.method public clearCache()V
    .locals 2

    const-wide/high16 v0, 0x7ff8000000000000L    # Double.NaN

    iput-wide v0, p0, Lcom/horcrux/svg/Z;->p:D

    invoke-super {p0}, Lcom/horcrux/svg/VirtualView;->clearCache()V

    return-void
.end method

.method public draw(Landroid/graphics/Canvas;Landroid/graphics/Paint;F)V
    .locals 0

    invoke-virtual {p0, p1}, Lcom/horcrux/svg/g;->p(Landroid/graphics/Canvas;)V

    invoke-virtual {p0, p1, p2}, Lcom/horcrux/svg/VirtualView;->clip(Landroid/graphics/Canvas;Landroid/graphics/Paint;)V

    invoke-virtual {p0, p1, p2}, Lcom/horcrux/svg/Z;->q(Landroid/graphics/Canvas;Landroid/graphics/Paint;)Landroid/graphics/Path;

    invoke-virtual {p0}, Lcom/horcrux/svg/Z;->o()V

    invoke-virtual {p0, p1, p2, p3}, Lcom/horcrux/svg/g;->i(Landroid/graphics/Canvas;Landroid/graphics/Paint;F)V

    invoke-virtual {p0}, Lcom/horcrux/svg/g;->n()V

    return-void
.end method

.method public getPath(Landroid/graphics/Canvas;Landroid/graphics/Paint;)Landroid/graphics/Path;
    .locals 1

    iget-object v0, p0, Lcom/horcrux/svg/VirtualView;->mPath:Landroid/graphics/Path;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    invoke-virtual {p0, p1}, Lcom/horcrux/svg/g;->p(Landroid/graphics/Canvas;)V

    invoke-virtual {p0, p1, p2}, Lcom/horcrux/svg/Z;->q(Landroid/graphics/Canvas;Landroid/graphics/Paint;)Landroid/graphics/Path;

    move-result-object p1

    return-object p1
.end method

.method public invalidate()V
    .locals 3

    iget-object v0, p0, Lcom/horcrux/svg/VirtualView;->mPath:Landroid/graphics/Path;

    if-nez v0, :cond_0

    return-void

    :cond_0
    invoke-super {p0}, Lcom/horcrux/svg/VirtualView;->invalidate()V

    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    move-object v1, p0

    :goto_0
    instance-of v2, v0, Lcom/horcrux/svg/Z;

    if-eqz v2, :cond_1

    move-object v1, v0

    check-cast v1, Lcom/horcrux/svg/Z;

    invoke-virtual {v1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    goto :goto_0

    :cond_1
    invoke-virtual {v1}, Lcom/horcrux/svg/VirtualView;->clearChildCache()V

    return-void
.end method

.method public final l(Landroid/graphics/Canvas;Landroid/graphics/Paint;)Landroid/graphics/Path;
    .locals 0

    invoke-virtual {p0, p1, p2}, Lcom/horcrux/svg/Z;->getPath(Landroid/graphics/Canvas;Landroid/graphics/Paint;)Landroid/graphics/Path;

    move-result-object p1

    return-object p1
.end method

.method public o()V
    .locals 14

    instance-of v0, p0, Lp92;

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-nez v0, :cond_0

    instance-of v0, p0, Lcom/horcrux/svg/Y;

    if-nez v0, :cond_0

    move v0, v2

    goto :goto_0

    :cond_0
    move v0, v1

    :goto_0
    invoke-virtual {p0}, Lcom/horcrux/svg/g;->m()LPh0;

    move-result-object v3

    iget-object v4, p0, Lcom/horcrux/svg/g;->a:Lcom/facebook/react/bridge/ReadableMap;

    iget-object v5, p0, Lcom/horcrux/svg/Z;->k:Ljava/util/ArrayList;

    iget-object v6, p0, Lcom/horcrux/svg/Z;->l:Ljava/util/ArrayList;

    iget-object v7, p0, Lcom/horcrux/svg/Z;->n:Ljava/util/ArrayList;

    iget-object v8, p0, Lcom/horcrux/svg/Z;->o:Ljava/util/ArrayList;

    iget-object v9, p0, Lcom/horcrux/svg/Z;->m:Ljava/util/ArrayList;

    const/4 v10, -0x1

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    if-eqz v0, :cond_1

    iput v1, v3, LPh0;->F:I

    iput v1, v3, LPh0;->E:I

    iput v1, v3, LPh0;->D:I

    iput v1, v3, LPh0;->C:I

    iput v1, v3, LPh0;->B:I

    iput v10, v3, LPh0;->K:I

    iput v10, v3, LPh0;->J:I

    iput v10, v3, LPh0;->I:I

    iput v10, v3, LPh0;->H:I

    iput v10, v3, LPh0;->G:I

    const-wide/16 v12, 0x0

    iput-wide v12, v3, LPh0;->v:D

    iput-wide v12, v3, LPh0;->u:D

    iput-wide v12, v3, LPh0;->t:D

    iput-wide v12, v3, LPh0;->s:D

    :cond_1
    invoke-virtual {v3, p0, v4}, LPh0;->f(Lcom/horcrux/svg/g;Lcom/facebook/react/bridge/ReadableMap;)V

    if-eqz v5, :cond_2

    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    move-result v0

    if-eqz v0, :cond_2

    iget v0, v3, LPh0;->B:I

    add-int/2addr v0, v2

    iput v0, v3, LPh0;->B:I

    iput v10, v3, LPh0;->G:I

    iget-object v0, v3, LPh0;->g:Ljava/util/ArrayList;

    invoke-virtual {v0, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-static {v5}, LPh0;->a(Ljava/util/ArrayList;)[LCK1;

    move-result-object v0

    iput-object v0, v3, LPh0;->w:[LCK1;

    iget-object v4, v3, LPh0;->b:Ljava/util/ArrayList;

    invoke-virtual {v4, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_2
    if-eqz v6, :cond_3

    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    move-result v0

    if-eqz v0, :cond_3

    iget v0, v3, LPh0;->C:I

    add-int/2addr v0, v2

    iput v0, v3, LPh0;->C:I

    iput v10, v3, LPh0;->H:I

    iget-object v0, v3, LPh0;->h:Ljava/util/ArrayList;

    invoke-virtual {v0, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-static {v6}, LPh0;->a(Ljava/util/ArrayList;)[LCK1;

    move-result-object v0

    iput-object v0, v3, LPh0;->x:[LCK1;

    iget-object v4, v3, LPh0;->c:Ljava/util/ArrayList;

    invoke-virtual {v4, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_3
    if-eqz v7, :cond_4

    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    move-result v0

    if-eqz v0, :cond_4

    iget v0, v3, LPh0;->D:I

    add-int/2addr v0, v2

    iput v0, v3, LPh0;->D:I

    iput v10, v3, LPh0;->I:I

    iget-object v0, v3, LPh0;->i:Ljava/util/ArrayList;

    invoke-virtual {v0, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-static {v7}, LPh0;->a(Ljava/util/ArrayList;)[LCK1;

    move-result-object v0

    iput-object v0, v3, LPh0;->y:[LCK1;

    iget-object v4, v3, LPh0;->d:Ljava/util/ArrayList;

    invoke-virtual {v4, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_4
    if-eqz v8, :cond_5

    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    move-result v0

    if-eqz v0, :cond_5

    iget v0, v3, LPh0;->E:I

    add-int/2addr v0, v2

    iput v0, v3, LPh0;->E:I

    iput v10, v3, LPh0;->J:I

    iget-object v0, v3, LPh0;->j:Ljava/util/ArrayList;

    invoke-virtual {v0, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-static {v8}, LPh0;->a(Ljava/util/ArrayList;)[LCK1;

    move-result-object v0

    iput-object v0, v3, LPh0;->z:[LCK1;

    iget-object v4, v3, LPh0;->e:Ljava/util/ArrayList;

    invoke-virtual {v4, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_5
    if-eqz v9, :cond_7

    invoke-virtual {v9}, Ljava/util/ArrayList;->size()I

    move-result v0

    if-eqz v0, :cond_7

    iget v0, v3, LPh0;->F:I

    add-int/2addr v0, v2

    iput v0, v3, LPh0;->F:I

    iput v10, v3, LPh0;->K:I

    iget-object v0, v3, LPh0;->k:Ljava/util/ArrayList;

    invoke-virtual {v0, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v9}, Ljava/util/ArrayList;->size()I

    move-result v0

    new-array v2, v0, [D

    :goto_1
    if-ge v1, v0, :cond_6

    invoke-virtual {v9, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LCK1;

    iget-wide v4, v4, LCK1;->a:D

    aput-wide v4, v2, v1

    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :cond_6
    iput-object v2, v3, LPh0;->A:[D

    iget-object v0, v3, LPh0;->f:Ljava/util/ArrayList;

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_7
    invoke-virtual {v3}, LPh0;->e()V

    return-void
.end method

.method public final q(Landroid/graphics/Canvas;Landroid/graphics/Paint;)Landroid/graphics/Path;
    .locals 1

    iget-object v0, p0, Lcom/horcrux/svg/VirtualView;->mPath:Landroid/graphics/Path;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    invoke-virtual {p0}, Lcom/horcrux/svg/Z;->o()V

    invoke-super {p0, p1, p2}, Lcom/horcrux/svg/g;->getPath(Landroid/graphics/Canvas;Landroid/graphics/Paint;)Landroid/graphics/Path;

    move-result-object p1

    iput-object p1, p0, Lcom/horcrux/svg/VirtualView;->mPath:Landroid/graphics/Path;

    invoke-virtual {p0}, Lcom/horcrux/svg/g;->n()V

    iget-object p1, p0, Lcom/horcrux/svg/VirtualView;->mPath:Landroid/graphics/Path;

    return-object p1
.end method

.method public r(Landroid/graphics/Paint;)D
    .locals 5

    iget-wide v0, p0, Lcom/horcrux/svg/Z;->p:D

    invoke-static {v0, v1}, Ljava/lang/Double;->isNaN(D)Z

    move-result v0

    if-nez v0, :cond_0

    iget-wide v0, p0, Lcom/horcrux/svg/Z;->p:D

    return-wide v0

    :cond_0
    const-wide/16 v0, 0x0

    const/4 v2, 0x0

    :goto_0
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v3

    if-ge v2, v3, :cond_2

    invoke-virtual {p0, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v3

    instance-of v4, v3, Lcom/horcrux/svg/Z;

    if-eqz v4, :cond_1

    check-cast v3, Lcom/horcrux/svg/Z;

    invoke-virtual {v3, p1}, Lcom/horcrux/svg/Z;->r(Landroid/graphics/Paint;)D

    move-result-wide v3

    add-double/2addr v3, v0

    move-wide v0, v3

    :cond_1
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_2
    iput-wide v0, p0, Lcom/horcrux/svg/Z;->p:D

    return-wide v0
.end method

.method public s(Ljava/lang/String;)V
    .locals 0

    invoke-static {p1}, Lr92;->a(Ljava/lang/String;)Lr92;

    move-result-object p1

    iput-object p1, p0, Lcom/horcrux/svg/Z;->j:Lr92;

    invoke-virtual {p0}, Lcom/horcrux/svg/Z;->invalidate()V

    return-void
.end method
