.class public final synthetic LmJ;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILandroid/graphics/Bitmap;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, LmJ;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, LmJ;->b:I

    iput-object p2, p0, LmJ;->c:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(LEL0;II)V
    .locals 0

    .line 2
    iput p3, p0, LmJ;->a:I

    iput-object p1, p0, LmJ;->c:Ljava/lang/Object;

    iput p2, p0, LmJ;->b:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    iget v0, p0, LmJ;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LmJ;->c:Ljava/lang/Object;

    check-cast v0, LIk1;

    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p2

    and-int/lit8 v1, p2, 0x3

    const/4 v2, 0x2

    const/4 v3, 0x0

    const/4 v4, 0x1

    if-eq v1, v2, :cond_0

    move v1, v4

    goto :goto_0

    :cond_0
    move v1, v3

    :goto_0
    and-int/2addr p2, v4

    check-cast p1, LfC;

    invoke-virtual {p1, p2, v1}, LfC;->O(IZ)Z

    move-result p2

    if-eqz p2, :cond_1

    iget-object p2, v0, LIk1;->b:LFB1;

    invoke-virtual {p2}, LFB1;->g0()LH9;

    move-result-object p2

    iget v0, p0, LmJ;->b:I

    invoke-virtual {p2, v0}, LH9;->h(I)LPy0;

    move-result-object p2

    iget v1, p2, LPy0;->a:I

    sub-int/2addr v0, v1

    iget-object p2, p2, LPy0;->c:LxL0;

    check-cast p2, LBk1;

    iget-object p2, p2, LBk1;->b:LIe0;

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    sget-object v2, LMk1;->a:LMk1;

    invoke-interface {p2, v2, v0, p1, v1}, LIe0;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1

    :cond_1
    invoke-virtual {p1}, LfC;->R()V

    :goto_1
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    iget-object v0, p0, LmJ;->c:Ljava/lang/Object;

    check-cast v0, LkM0;

    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p2

    and-int/lit8 v1, p2, 0x3

    const/4 v2, 0x2

    const/4 v3, 0x0

    const/4 v4, 0x1

    if-eq v1, v2, :cond_2

    move v1, v4

    goto :goto_2

    :cond_2
    move v1, v3

    :goto_2
    and-int/2addr p2, v4

    check-cast p1, LfC;

    invoke-virtual {p1, p2, v1}, LfC;->O(IZ)Z

    move-result p2

    if-eqz p2, :cond_3

    iget-object p2, v0, LkM0;->b:LjM0;

    iget-object p2, p2, LjM0;->f:LH9;

    iget v1, p0, LmJ;->b:I

    invoke-virtual {p2, v1}, LH9;->h(I)LPy0;

    move-result-object p2

    iget v2, p2, LPy0;->a:I

    sub-int/2addr v1, v2

    iget-object p2, p2, LPy0;->c:LxL0;

    check-cast p2, LiM0;

    iget-object p2, p2, LiM0;->a:LwB;

    iget-object v0, v0, LkM0;->c:LPK0;

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {p2, v0, v1, p1, v2}, LwB;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_3

    :cond_3
    invoke-virtual {p1}, LfC;->R()V

    :goto_3
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_1
    iget-object v0, p0, LmJ;->c:Ljava/lang/Object;

    check-cast v0, LpK0;

    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p2

    and-int/lit8 v1, p2, 0x3

    const/4 v2, 0x2

    const/4 v3, 0x1

    if-eq v1, v2, :cond_4

    move v1, v3

    goto :goto_4

    :cond_4
    const/4 v1, 0x0

    :goto_4
    and-int/2addr p2, v3

    check-cast p1, LfC;

    invoke-virtual {p1, p2, v1}, LfC;->O(IZ)Z

    move-result p2

    if-eqz p2, :cond_5

    iget-object p2, v0, LpK0;->b:LoK0;

    iget-object p2, p2, LoK0;->g:LH9;

    iget v0, p0, LmJ;->b:I

    invoke-virtual {p2, v0}, LH9;->h(I)LPy0;

    move-result-object p2

    iget v1, p2, LPy0;->a:I

    sub-int/2addr v0, v1

    iget-object p2, p2, LPy0;->c:LxL0;

    check-cast p2, LnK0;

    iget-object p2, p2, LnK0;->c:LwB;

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    const/4 v1, 0x6

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    sget-object v2, LrK0;->a:LrK0;

    invoke-virtual {p2, v2, v0, p1, v1}, LwB;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_5

    :cond_5
    invoke-virtual {p1}, LfC;->R()V

    :goto_5
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_2
    iget-object v0, p0, LmJ;->c:Ljava/lang/Object;

    check-cast v0, Landroid/graphics/Bitmap;

    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p2

    and-int/lit8 v1, p2, 0x3

    const/4 v2, 0x2

    const/4 v3, 0x0

    const/4 v4, 0x1

    if-eq v1, v2, :cond_6

    move v1, v4

    goto :goto_6

    :cond_6
    move v1, v3

    :goto_6
    and-int/2addr p2, v4

    move-object v8, p1

    check-cast v8, LfC;

    invoke-virtual {v8, p2, v1}, LfC;->O(IZ)Z

    move-result p1

    if-eqz p1, :cond_7

    new-instance v4, LCa;

    iget p1, p0, LmJ;->b:I

    invoke-direct {v4, p1}, LCa;-><init>(I)V

    const/16 p1, 0x50

    int-to-float p1, p1

    invoke-static {p1}, LsC2;->U(F)Lfh0;

    move-result-object v5

    const/16 v9, 0x30

    const/16 v10, 0x18

    const/4 v6, 0x0

    const/4 v7, 0x0

    invoke-static/range {v4 .. v10}, LHP;->d(LCr0;Lfh0;ILCz;LXB;II)V

    invoke-static {v0, v8, v3}, LrJ;->f(Landroid/graphics/Bitmap;LXB;I)V

    goto :goto_7

    :cond_7
    invoke-virtual {v8}, LfC;->R()V

    :goto_7
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
