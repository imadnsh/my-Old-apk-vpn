.class public final LKa0;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:LLa0;


# direct methods
.method public synthetic constructor <init>(LLa0;I)V
    .locals 0

    iput p2, p0, LKa0;->i:I

    iput-object p1, p0, LKa0;->j:LLa0;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    iget v0, p0, LKa0;->i:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Lfu;

    iget-object p1, p0, LKa0;->j:LLa0;

    invoke-static {p1}, Lrh0;->i(Lg11;)Landroid/view/View;

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    check-cast p1, Lfu;

    iget-object v0, p0, LKa0;->j:LLa0;

    invoke-static {v0}, Lrh0;->i(Lg11;)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v1}, Landroid/view/View;->isFocused()Z

    move-result v2

    if-nez v2, :cond_2

    invoke-virtual {v1}, Landroid/view/View;->hasFocus()Z

    move-result v2

    if-nez v2, :cond_2

    invoke-static {v0}, LIK1;->t0(LJQ;)LJj1;

    move-result-object v2

    invoke-interface {v2}, LJj1;->getFocusOwner()LTa0;

    move-result-object v2

    invoke-static {v0}, LH02;->U(LJQ;)Landroid/view/View;

    move-result-object v0

    iget v3, p1, Lfu;->a:I

    invoke-static {v3}, LPa0;->c(I)Ljava/lang/Integer;

    move-result-object v3

    const/4 v4, 0x2

    new-array v5, v4, [I

    invoke-virtual {v0, v5}, Landroid/view/View;->getLocationOnScreen([I)V

    new-array v0, v4, [I

    invoke-virtual {v1, v0}, Landroid/view/View;->getLocationOnScreen([I)V

    check-cast v2, LVa0;

    iget-object v2, v2, LVa0;->c:Ljb0;

    invoke-static {v2}, Laz0;->k(Ljb0;)Ljb0;

    move-result-object v2

    const/4 v4, 0x0

    if-eqz v2, :cond_0

    invoke-static {v2}, Laz0;->m(Ljb0;)LiE1;

    move-result-object v2

    goto :goto_0

    :cond_0
    move-object v2, v4

    :goto_0
    const/4 v6, 0x1

    if-nez v2, :cond_1

    goto :goto_1

    :cond_1
    new-instance v4, Landroid/graphics/Rect;

    iget v7, v2, LiE1;->a:F

    float-to-int v7, v7

    const/4 v8, 0x0

    aget v9, v5, v8

    add-int/2addr v7, v9

    aget v8, v0, v8

    sub-int/2addr v7, v8

    iget v10, v2, LiE1;->b:F

    float-to-int v10, v10

    aget v5, v5, v6

    add-int/2addr v10, v5

    aget v0, v0, v6

    sub-int/2addr v10, v0

    iget v11, v2, LiE1;->c:F

    float-to-int v11, v11

    add-int/2addr v11, v9

    sub-int/2addr v11, v8

    iget v2, v2, LiE1;->d:F

    float-to-int v2, v2

    add-int/2addr v2, v5

    sub-int/2addr v2, v0

    invoke-direct {v4, v7, v10, v11, v2}, Landroid/graphics/Rect;-><init>(IIII)V

    :goto_1
    invoke-static {v1, v3, v4}, LPa0;->b(Landroid/view/View;Ljava/lang/Integer;Landroid/graphics/Rect;)Z

    move-result v0

    if-nez v0, :cond_2

    iput-boolean v6, p1, Lfu;->b:Z

    :cond_2
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
