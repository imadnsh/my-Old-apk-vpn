.class public final LZM1;
.super Lnt2;
.source "SourceFile"


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LD42;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LZM1;->a:I

    .line 1
    iput-object p1, p0, LZM1;->c:Ljava/lang/Object;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, Lnt2;-><init>(I)V

    .line 2
    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, LZM1;->b:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LKT1;LaN1;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LZM1;->a:I

    iput-object p1, p0, LZM1;->b:Ljava/lang/Object;

    iput-object p2, p0, LZM1;->c:Ljava/lang/Object;

    const/4 p1, 0x0

    .line 3
    invoke-direct {p0, p1}, Lnt2;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final onEnd(Lut2;)V
    .locals 5

    iget v0, p0, LZM1;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LZM1;->c:Ljava/lang/Object;

    check-cast v0, LD42;

    iget-object v0, v0, LD42;->b:Ljava/util/ArrayList;

    iget-object v1, p1, Lut2;->a:Ltt2;

    invoke-virtual {v1}, Ltt2;->d()I

    move-result v1

    and-int/lit16 v1, v1, 0x207

    if-eqz v1, :cond_3

    iget-object v1, p0, LZM1;->b:Ljava/lang/Object;

    check-cast v1, Ljava/util/HashMap;

    invoke-virtual {v1, p1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result p1

    const/4 v1, 0x1

    sub-int/2addr p1, v1

    :goto_0
    if-ltz p1, :cond_3

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LKt1;

    iget v3, v2, LKt1;->c:I

    if-lez v3, :cond_0

    move v4, v1

    goto :goto_1

    :cond_0
    const/4 v4, 0x0

    :goto_1
    add-int/lit8 v3, v3, -0x1

    iput v3, v2, LKt1;->c:I

    if-eqz v4, :cond_2

    if-nez v3, :cond_2

    iget-object v2, v2, LKt1;->a:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v3

    sub-int/2addr v3, v1

    if-gez v3, :cond_1

    goto :goto_2

    :cond_1
    invoke-static {v3, v2}, Lt92;->h(ILjava/util/ArrayList;)Ljava/lang/ClassCastException;

    move-result-object p1

    throw p1

    :cond_2
    :goto_2
    add-int/lit8 p1, p1, -0x1

    goto :goto_0

    :cond_3
    return-void

    :pswitch_0
    iget-object p1, p0, LZM1;->c:Ljava/lang/Object;

    check-cast p1, LaN1;

    invoke-virtual {p1}, LRM1;->getScreen()LDM1;

    move-result-object p1

    invoke-virtual {p1}, LDM1;->e()V

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public onPrepare(Lut2;)V
    .locals 3

    iget v0, p0, LZM1;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0, p1}, Lnt2;->onPrepare(Lut2;)V

    return-void

    :pswitch_0
    iget-object v0, p0, LZM1;->c:Ljava/lang/Object;

    check-cast v0, LD42;

    iget-object v0, v0, LD42;->b:Ljava/util/ArrayList;

    iget-object p1, p1, Lut2;->a:Ltt2;

    invoke-virtual {p1}, Ltt2;->d()I

    move-result p1

    and-int/lit16 p1, p1, 0x207

    if-eqz p1, :cond_0

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result p1

    add-int/lit8 p1, p1, -0x1

    :goto_0
    if-ltz p1, :cond_0

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LKt1;

    iget v2, v1, LKt1;->c:I

    add-int/lit8 v2, v2, 0x1

    iput v2, v1, LKt1;->c:I

    add-int/lit8 p1, p1, -0x1

    goto :goto_0

    :cond_0
    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method

.method public final onProgress(LQt2;Ljava/util/List;)LQt2;
    .locals 6

    iget v0, p0, LZM1;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LZM1;->c:Ljava/lang/Object;

    check-cast v0, LD42;

    iget-object v0, v0, LD42;->b:Ljava/util/ArrayList;

    new-instance v1, Landroid/graphics/RectF;

    const/high16 v2, 0x3f800000    # 1.0f

    invoke-direct {v1, v2, v2, v2, v2}, Landroid/graphics/RectF;-><init>(FFFF)V

    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result v2

    add-int/lit8 v2, v2, -0x1

    :goto_0
    if-ltz v2, :cond_4

    invoke-interface {p2, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lut2;

    iget-object v4, p0, LZM1;->b:Ljava/lang/Object;

    check-cast v4, Ljava/util/HashMap;

    invoke-virtual {v4, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Integer;

    if-eqz v4, :cond_3

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    iget-object v3, v3, Lut2;->a:Ltt2;

    invoke-virtual {v3}, Ltt2;->a()F

    move-result v3

    and-int/lit8 v5, v4, 0x1

    if-eqz v5, :cond_0

    iput v3, v1, Landroid/graphics/RectF;->left:F

    :cond_0
    and-int/lit8 v5, v4, 0x2

    if-eqz v5, :cond_1

    iput v3, v1, Landroid/graphics/RectF;->top:F

    :cond_1
    and-int/lit8 v5, v4, 0x4

    if-eqz v5, :cond_2

    iput v3, v1, Landroid/graphics/RectF;->right:F

    :cond_2
    and-int/lit8 v4, v4, 0x8

    if-eqz v4, :cond_3

    iput v3, v1, Landroid/graphics/RectF;->bottom:F

    :cond_3
    add-int/lit8 v2, v2, -0x1

    goto :goto_0

    :cond_4
    const/16 p2, 0x207

    iget-object v1, p1, LQt2;->a:LMt2;

    invoke-virtual {v1, p2}, LMt2;->g(I)LSw0;

    move-result-object p2

    const/16 v1, 0x40

    iget-object v2, p1, LQt2;->a:LMt2;

    invoke-virtual {v2, v1}, LMt2;->g(I)LSw0;

    move-result-object v1

    invoke-static {p2, v1}, LSw0;->b(LSw0;LSw0;)LSw0;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result p2

    add-int/lit8 p2, p2, -0x1

    :goto_1
    if-ltz p2, :cond_6

    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LKt1;

    iget-object v1, v1, LKt1;->a:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v2

    add-int/lit8 v2, v2, -0x1

    if-gez v2, :cond_5

    add-int/lit8 p2, p2, -0x1

    goto :goto_1

    :cond_5
    invoke-static {v2, v1}, Lt92;->h(ILjava/util/ArrayList;)Ljava/lang/ClassCastException;

    move-result-object p1

    throw p1

    :cond_6
    return-object p1

    :pswitch_0
    const-string v0, "insets"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "runningAnimations"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v0, 0x1e

    if-lt p2, v0, :cond_7

    iget-object p2, p0, LZM1;->b:Ljava/lang/Object;

    check-cast p2, LKT1;

    const/16 v0, 0x8

    iget-object v1, p1, LQt2;->a:LMt2;

    invoke-virtual {v1, v0}, LMt2;->g(I)LSw0;

    move-result-object v0

    iget v0, v0, LSw0;->d:I

    iput v0, p2, LKT1;->f:I

    iget-boolean v0, p2, LKT1;->d:Z

    if-nez v0, :cond_7

    const/4 v0, 0x0

    invoke-virtual {p2, v0}, LKT1;->f(F)V

    :cond_7
    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public onStart(Lut2;Lmt2;)Lmt2;
    .locals 5

    iget v0, p0, LZM1;->a:I

    packed-switch v0, :pswitch_data_0

    return-object p2

    :pswitch_0
    iget-object v0, p1, Lut2;->a:Ltt2;

    invoke-virtual {v0}, Ltt2;->d()I

    move-result v0

    and-int/lit16 v0, v0, 0x207

    if-eqz v0, :cond_4

    iget-object v0, p2, Lmt2;->b:LSw0;

    iget-object v1, p2, Lmt2;->a:LSw0;

    iget v2, v0, LSw0;->a:I

    iget v3, v1, LSw0;->a:I

    if-eq v2, v3, :cond_0

    const/4 v2, 0x1

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :goto_0
    iget v3, v0, LSw0;->b:I

    iget v4, v1, LSw0;->b:I

    if-eq v3, v4, :cond_1

    or-int/lit8 v2, v2, 0x2

    :cond_1
    iget v3, v0, LSw0;->c:I

    iget v4, v1, LSw0;->c:I

    if-eq v3, v4, :cond_2

    or-int/lit8 v2, v2, 0x4

    :cond_2
    iget v0, v0, LSw0;->d:I

    iget v1, v1, LSw0;->d:I

    if-eq v0, v1, :cond_3

    or-int/lit8 v2, v2, 0x8

    :cond_3
    iget-object v0, p0, LZM1;->b:Ljava/lang/Object;

    check-cast v0, Ljava/util/HashMap;

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v0, p1, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_4
    return-object p2

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method
