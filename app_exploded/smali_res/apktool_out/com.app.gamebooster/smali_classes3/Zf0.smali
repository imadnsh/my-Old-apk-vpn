.class public final LZf0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LbX;


# instance fields
.field public final a:Landroid/graphics/drawable/ColorDrawable;

.field public final b:Landroid/content/res/Resources;

.field public c:LbK1;

.field public final d:LyJ1;

.field public final e:LK50;

.field public final f:LEc0;


# direct methods
.method public constructor <init>(Lag0;)V
    .locals 6

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Landroid/graphics/drawable/ColorDrawable;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    iput-object v0, p0, LZf0;->a:Landroid/graphics/drawable/ColorDrawable;

    invoke-static {}, Lpe0;->F()V

    iget-object v2, p1, Lag0;->a:Landroid/content/res/Resources;

    iput-object v2, p0, LZf0;->b:Landroid/content/res/Resources;

    iget-object v2, p1, Lag0;->g:LbK1;

    iput-object v2, p0, LZf0;->c:LbK1;

    new-instance v2, LEc0;

    invoke-direct {v2, v0}, LEc0;-><init>(Landroid/graphics/drawable/Drawable;)V

    iput-object v2, p0, LZf0;->f:LEc0;

    const/4 v0, 0x7

    new-array v0, v0, [Landroid/graphics/drawable/Drawable;

    const/4 v3, 0x0

    invoke-virtual {p0, v3}, LZf0;->a(LWL1;)Landroid/graphics/drawable/Drawable;

    move-result-object v4

    aput-object v4, v0, v1

    iget-object v4, p1, Lag0;->b:LUL1;

    invoke-virtual {p0, v4}, LZf0;->a(LWL1;)Landroid/graphics/drawable/Drawable;

    move-result-object v4

    const/4 v5, 0x1

    aput-object v4, v0, v5

    iget-object v4, p1, Lag0;->f:LUL1;

    invoke-virtual {v2, v3}, LEc0;->setColorFilter(Landroid/graphics/ColorFilter;)V

    invoke-static {v2, v4}, LNv2;->e(Landroid/graphics/drawable/Drawable;LWL1;)Landroid/graphics/drawable/Drawable;

    move-result-object v2

    const/4 v4, 0x2

    aput-object v2, v0, v4

    iget-object v2, p1, Lag0;->e:LUL1;

    invoke-virtual {p0, v2}, LZf0;->a(LWL1;)Landroid/graphics/drawable/Drawable;

    move-result-object v2

    const/4 v4, 0x3

    aput-object v2, v0, v4

    iget-object v2, p1, Lag0;->c:LUL1;

    invoke-virtual {p0, v2}, LZf0;->a(LWL1;)Landroid/graphics/drawable/Drawable;

    move-result-object v2

    const/4 v4, 0x4

    aput-object v2, v0, v4

    iget-object p1, p1, Lag0;->d:LUL1;

    invoke-virtual {p0, p1}, LZf0;->a(LWL1;)Landroid/graphics/drawable/Drawable;

    move-result-object p1

    const/4 v2, 0x5

    aput-object p1, v0, v2

    new-instance p1, LK50;

    invoke-direct {p1, v0}, LK50;-><init>([Landroid/graphics/drawable/Drawable;)V

    iput-object p1, p0, LZf0;->e:LK50;

    const/16 v0, 0x12c

    iput v0, p1, LK50;->l:I

    iget v0, p1, LK50;->k:I

    if-ne v0, v5, :cond_0

    iput v1, p1, LK50;->k:I

    :cond_0
    iget-object v0, p0, LZf0;->c:LbK1;

    invoke-static {p1, v0}, LNv2;->d(Landroid/graphics/drawable/Drawable;LbK1;)Landroid/graphics/drawable/Drawable;

    move-result-object p1

    new-instance v0, LyJ1;

    invoke-direct {v0, p1}, LEc0;-><init>(Landroid/graphics/drawable/Drawable;)V

    iput-object v3, v0, LyJ1;->d:Landroid/graphics/drawable/Drawable;

    iput-object v0, p0, LZf0;->d:LyJ1;

    invoke-virtual {v0}, LEc0;->mutate()Landroid/graphics/drawable/Drawable;

    invoke-virtual {p0}, LZf0;->g()V

    invoke-static {}, Lpe0;->F()V

    return-void
.end method


# virtual methods
.method public final a(LWL1;)Landroid/graphics/drawable/Drawable;
    .locals 3

    iget-object v0, p0, LZf0;->c:LbK1;

    iget-object v1, p0, LZf0;->b:Landroid/content/res/Resources;

    const/4 v2, 0x0

    invoke-static {v2, v0, v1}, LNv2;->c(Landroid/graphics/drawable/Drawable;LbK1;Landroid/content/res/Resources;)Landroid/graphics/drawable/Drawable;

    move-result-object v0

    invoke-static {v0, p1}, LNv2;->e(Landroid/graphics/drawable/Drawable;LWL1;)Landroid/graphics/drawable/Drawable;

    move-result-object p1

    return-object p1
.end method

.method public final b(I)V
    .locals 3

    if-ltz p1, :cond_0

    const/4 v0, 0x0

    iget-object v1, p0, LZf0;->e:LK50;

    iput v0, v1, LK50;->k:I

    iget-object v0, v1, LK50;->q:[Z

    const/4 v2, 0x1

    aput-boolean v2, v0, p1

    invoke-virtual {v1}, LK50;->invalidateSelf()V

    :cond_0
    return-void
.end method

.method public final c()V
    .locals 1

    const/4 v0, 0x1

    invoke-virtual {p0, v0}, LZf0;->d(I)V

    const/4 v0, 0x2

    invoke-virtual {p0, v0}, LZf0;->d(I)V

    const/4 v0, 0x3

    invoke-virtual {p0, v0}, LZf0;->d(I)V

    const/4 v0, 0x4

    invoke-virtual {p0, v0}, LZf0;->d(I)V

    const/4 v0, 0x5

    invoke-virtual {p0, v0}, LZf0;->d(I)V

    return-void
.end method

.method public final d(I)V
    .locals 3

    if-ltz p1, :cond_0

    iget-object v0, p0, LZf0;->e:LK50;

    const/4 v1, 0x0

    iput v1, v0, LK50;->k:I

    iget-object v2, v0, LK50;->q:[Z

    aput-boolean v1, v2, p1

    invoke-virtual {v0}, LK50;->invalidateSelf()V

    :cond_0
    return-void
.end method

.method public final e(I)LPW;
    .locals 5

    iget-object v0, p0, LZf0;->e:LK50;

    iget-object v1, v0, LK50;->d:[LPW;

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-ltz p1, :cond_0

    move v4, v3

    goto :goto_0

    :cond_0
    move v4, v2

    :goto_0
    if-eqz v4, :cond_5

    array-length v4, v1

    if-ge p1, v4, :cond_1

    move v2, v3

    :cond_1
    if-eqz v2, :cond_4

    aget-object v2, v1, p1

    if-nez v2, :cond_2

    new-instance v2, LSh;

    invoke-direct {v2, v0, p1}, LSh;-><init>(LK50;I)V

    aput-object v2, v1, p1

    :cond_2
    aget-object p1, v1, p1

    invoke-interface {p1}, LPW;->q()Landroid/graphics/drawable/Drawable;

    invoke-interface {p1}, LPW;->q()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    instance-of v0, v0, LTL1;

    if-eqz v0, :cond_3

    invoke-interface {p1}, LPW;->q()Landroid/graphics/drawable/Drawable;

    move-result-object p1

    check-cast p1, LTL1;

    :cond_3
    return-object p1

    :cond_4
    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-direct {p1}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw p1

    :cond_5
    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-direct {p1}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw p1
.end method

.method public final f(I)LTL1;
    .locals 2

    invoke-virtual {p0, p1}, LZf0;->e(I)LPW;

    move-result-object p1

    instance-of v0, p1, LTL1;

    if-eqz v0, :cond_0

    check-cast p1, LTL1;

    return-object p1

    :cond_0
    sget-object v0, LUL1;->m:LUL1;

    sget-object v1, LNv2;->a:Landroid/graphics/drawable/ColorDrawable;

    invoke-interface {p1, v1}, LPW;->e(Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable;

    move-result-object v1

    invoke-static {v1, v0}, LNv2;->e(Landroid/graphics/drawable/Drawable;LWL1;)Landroid/graphics/drawable/Drawable;

    move-result-object v0

    invoke-interface {p1, v0}, LPW;->e(Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable;

    const-string p1, "Parent has no child drawable!"

    invoke-static {v0, p1}, LGa2;->n(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, LTL1;

    return-object v0
.end method

.method public final g()V
    .locals 3

    iget-object v0, p0, LZf0;->e:LK50;

    if-eqz v0, :cond_0

    iget v1, v0, LK50;->r:I

    const/4 v2, 0x1

    add-int/2addr v1, v2

    iput v1, v0, LK50;->r:I

    const/4 v1, 0x0

    iput v1, v0, LK50;->k:I

    iget-object v1, v0, LK50;->q:[Z

    invoke-static {v1, v2}, Ljava/util/Arrays;->fill([ZZ)V

    invoke-virtual {v0}, LK50;->invalidateSelf()V

    invoke-virtual {p0}, LZf0;->c()V

    invoke-virtual {p0, v2}, LZf0;->b(I)V

    invoke-virtual {v0}, LK50;->c()V

    invoke-virtual {v0}, LK50;->a()V

    :cond_0
    return-void
.end method

.method public final h(Landroid/graphics/drawable/Drawable;FZ)V
    .locals 2

    iget-object v0, p0, LZf0;->c:LbK1;

    iget-object v1, p0, LZf0;->b:Landroid/content/res/Resources;

    invoke-static {p1, v0, v1}, LNv2;->c(Landroid/graphics/drawable/Drawable;LbK1;Landroid/content/res/Resources;)Landroid/graphics/drawable/Drawable;

    move-result-object p1

    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    iget-object v0, p0, LZf0;->f:LEc0;

    invoke-virtual {v0, p1}, LEc0;->u(Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable;

    iget-object p1, p0, LZf0;->e:LK50;

    iget v0, p1, LK50;->r:I

    add-int/lit8 v0, v0, 0x1

    iput v0, p1, LK50;->r:I

    invoke-virtual {p0}, LZf0;->c()V

    const/4 v0, 0x2

    invoke-virtual {p0, v0}, LZf0;->b(I)V

    invoke-virtual {p0, p2}, LZf0;->i(F)V

    if-eqz p3, :cond_0

    invoke-virtual {p1}, LK50;->c()V

    :cond_0
    invoke-virtual {p1}, LK50;->a()V

    return-void
.end method

.method public final i(F)V
    .locals 3

    iget-object v0, p0, LZf0;->e:LK50;

    const/4 v1, 0x3

    invoke-virtual {v0, v1}, LK50;->d(I)Landroid/graphics/drawable/Drawable;

    move-result-object v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    const v2, 0x3f7fbe77    # 0.999f

    cmpl-float v2, p1, v2

    if-ltz v2, :cond_2

    instance-of v2, v0, Landroid/graphics/drawable/Animatable;

    if-eqz v2, :cond_1

    move-object v2, v0

    check-cast v2, Landroid/graphics/drawable/Animatable;

    invoke-interface {v2}, Landroid/graphics/drawable/Animatable;->stop()V

    :cond_1
    invoke-virtual {p0, v1}, LZf0;->d(I)V

    goto :goto_0

    :cond_2
    instance-of v2, v0, Landroid/graphics/drawable/Animatable;

    if-eqz v2, :cond_3

    move-object v2, v0

    check-cast v2, Landroid/graphics/drawable/Animatable;

    invoke-interface {v2}, Landroid/graphics/drawable/Animatable;->start()V

    :cond_3
    invoke-virtual {p0, v1}, LZf0;->b(I)V

    :goto_0
    const v1, 0x461c4000    # 10000.0f

    mul-float/2addr p1, v1

    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    move-result p1

    invoke-virtual {v0, p1}, Landroid/graphics/drawable/Drawable;->setLevel(I)Z

    return-void
.end method
