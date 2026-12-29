.class public final Lrb;
.super Lnt2;
.source "SourceFile"


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Landroid/view/ViewGroup;


# direct methods
.method public constructor <init>(LNM1;)V
    .locals 1

    const/4 v0, 0x2

    iput v0, p0, Lrb;->a:I

    iput-object p1, p0, Lrb;->b:Landroid/view/ViewGroup;

    const/4 p1, 0x0

    .line 2
    invoke-direct {p0, p1}, Lnt2;-><init>(I)V

    return-void
.end method

.method public synthetic constructor <init>(Landroid/view/ViewGroup;I)V
    .locals 0

    .line 1
    iput p2, p0, Lrb;->a:I

    iput-object p1, p0, Lrb;->b:Landroid/view/ViewGroup;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, Lnt2;-><init>(I)V

    return-void
.end method


# virtual methods
.method public onEnd(Lut2;)V
    .locals 1

    iget p1, p0, Lrb;->a:I

    packed-switch p1, :pswitch_data_0

    return-void

    :pswitch_0
    iget-object p1, p0, Lrb;->b:Landroid/view/ViewGroup;

    check-cast p1, LNM1;

    const/4 v0, 0x0

    iput-boolean v0, p1, LNM1;->c:Z

    return-void

    :pswitch_data_0
    .packed-switch 0x2
        :pswitch_0
    .end packed-switch
.end method

.method public final onProgress(LQt2;Ljava/util/List;)LQt2;
    .locals 6

    iget v0, p0, Lrb;->a:I

    packed-switch v0, :pswitch_data_0

    const-string v0, "insets"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "runningAnimations"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p2, p1, LQt2;->a:LMt2;

    const/16 v0, 0x8

    invoke-virtual {p2, v0}, LMt2;->g(I)LSw0;

    move-result-object v0

    iget v0, v0, LSw0;->d:I

    const/4 v1, 0x2

    invoke-virtual {p2, v1}, LMt2;->g(I)LSw0;

    move-result-object p2

    iget p2, p2, LSw0;->d:I

    iget-object v1, p0, Lrb;->b:Landroid/view/ViewGroup;

    check-cast v1, LNM1;

    sub-int/2addr v0, p2

    iput v0, v1, LNM1;->e:I

    iget p2, v1, LNM1;->b:I

    invoke-static {v1}, LNM1;->i(LNM1;)I

    move-result v0

    iget v2, v1, LNM1;->d:F

    invoke-static {v1, v2}, LNM1;->k(LNM1;F)I

    move-result v2

    iget v3, v1, LNM1;->e:I

    invoke-virtual {v1, p2, v0, v2, v3}, LNM1;->l(IIII)V

    return-object p1

    :pswitch_0
    iget-object p2, p0, Lrb;->b:Landroid/view/ViewGroup;

    check-cast p2, LyT;

    iget-boolean v0, p2, LyT;->d:Z

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    invoke-virtual {p2, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v1}, Landroid/view/View;->getLeft()I

    move-result v2

    invoke-static {v0, v2}, Ljava/lang/Math;->max(II)I

    move-result v2

    invoke-virtual {v1}, Landroid/view/View;->getTop()I

    move-result v3

    invoke-static {v0, v3}, Ljava/lang/Math;->max(II)I

    move-result v3

    invoke-virtual {p2}, Landroid/view/View;->getWidth()I

    move-result v4

    invoke-virtual {v1}, Landroid/view/View;->getRight()I

    move-result v5

    sub-int/2addr v4, v5

    invoke-static {v0, v4}, Ljava/lang/Math;->max(II)I

    move-result v4

    invoke-virtual {p2}, Landroid/view/View;->getHeight()I

    move-result p2

    invoke-virtual {v1}, Landroid/view/View;->getBottom()I

    move-result v1

    sub-int/2addr p2, v1

    invoke-static {v0, p2}, Ljava/lang/Math;->max(II)I

    move-result p2

    if-nez v2, :cond_1

    if-nez v3, :cond_1

    if-nez v4, :cond_1

    if-nez p2, :cond_1

    goto :goto_0

    :cond_1
    iget-object p1, p1, LQt2;->a:LMt2;

    invoke-virtual {p1, v2, v3, v4, p2}, LMt2;->n(IIII)LQt2;

    move-result-object p1

    :goto_0
    return-object p1

    :pswitch_1
    iget-object p2, p0, Lrb;->b:Landroid/view/ViewGroup;

    check-cast p2, LEn2;

    invoke-virtual {p2, p1}, Lyb;->n(LQt2;)LQt2;

    move-result-object p1

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final onStart(Lut2;Lmt2;)Lmt2;
    .locals 13

    iget p1, p0, Lrb;->a:I

    packed-switch p1, :pswitch_data_0

    iget-object p1, p0, Lrb;->b:Landroid/view/ViewGroup;

    check-cast p1, LNM1;

    const/4 v0, 0x1

    iput-boolean v0, p1, LNM1;->c:Z

    return-object p2

    :pswitch_0
    iget-object p1, p0, Lrb;->b:Landroid/view/ViewGroup;

    check-cast p1, LyT;

    iget-boolean v0, p1, LyT;->d:Z

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v1}, Landroid/view/View;->getLeft()I

    move-result v2

    invoke-static {v0, v2}, Ljava/lang/Math;->max(II)I

    move-result v2

    invoke-virtual {v1}, Landroid/view/View;->getTop()I

    move-result v3

    invoke-static {v0, v3}, Ljava/lang/Math;->max(II)I

    move-result v3

    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    move-result v4

    invoke-virtual {v1}, Landroid/view/View;->getRight()I

    move-result v5

    sub-int/2addr v4, v5

    invoke-static {v0, v4}, Ljava/lang/Math;->max(II)I

    move-result v4

    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    move-result p1

    invoke-virtual {v1}, Landroid/view/View;->getBottom()I

    move-result v1

    sub-int/2addr p1, v1

    invoke-static {v0, p1}, Ljava/lang/Math;->max(II)I

    move-result p1

    if-nez v2, :cond_1

    if-nez v3, :cond_1

    if-nez v4, :cond_1

    if-nez p1, :cond_1

    goto :goto_0

    :cond_1
    invoke-static {v2, v3, v4, p1}, LSw0;->c(IIII)LSw0;

    move-result-object p1

    iget v0, p1, LSw0;->a:I

    new-instance v1, Lmt2;

    iget-object v2, p2, Lmt2;->a:LSw0;

    iget v3, p1, LSw0;->b:I

    iget v4, p1, LSw0;->c:I

    iget p1, p1, LSw0;->d:I

    invoke-static {v2, v0, v3, v4, p1}, LQt2;->e(LSw0;IIII)LSw0;

    move-result-object v2

    iget-object p2, p2, Lmt2;->b:LSw0;

    invoke-static {p2, v0, v3, v4, p1}, LQt2;->e(LSw0;IIII)LSw0;

    move-result-object p1

    invoke-direct {v1, v2, p1}, Lmt2;-><init>(LSw0;LSw0;)V

    move-object p2, v1

    :goto_0
    return-object p2

    :pswitch_1
    iget-object p1, p0, Lrb;->b:Landroid/view/ViewGroup;

    check-cast p1, LEn2;

    iget-object p1, p1, Lyb;->z:Landroidx/compose/ui/node/LayoutNode;

    iget-object p1, p1, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    iget-object p1, p1, LqN;->d:Ljava/lang/Object;

    check-cast p1, LCw0;

    invoke-virtual {p1}, Lk91;->k()Z

    move-result v0

    if-nez v0, :cond_2

    goto/16 :goto_2

    :cond_2
    const-wide/16 v0, 0x0

    invoke-virtual {p1, v0, v1}, Lk91;->W(J)J

    move-result-wide v0

    invoke-static {v0, v1}, LFB1;->A0(J)J

    move-result-wide v0

    const/16 v2, 0x20

    shr-long v3, v0, v2

    long-to-int v3, v3

    const/4 v4, 0x0

    if-gez v3, :cond_3

    move v3, v4

    :cond_3
    const-wide v5, 0xffffffffL

    and-long/2addr v0, v5

    long-to-int v0, v0

    if-gez v0, :cond_4

    move v0, v4

    :cond_4
    invoke-static {p1}, Lth0;->v(LYI0;)LYI0;

    move-result-object v1

    invoke-interface {v1}, LYI0;->o()J

    move-result-wide v7

    shr-long v9, v7, v2

    long-to-int v1, v9

    and-long/2addr v7, v5

    long-to-int v7, v7

    iget-wide v8, p1, Leo1;->c:J

    shr-long v10, v8, v2

    long-to-int v10, v10

    and-long/2addr v8, v5

    long-to-int v8, v8

    int-to-float v9, v10

    int-to-float v8, v8

    invoke-static {v9}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v9

    int-to-long v9, v9

    invoke-static {v8}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v8

    int-to-long v11, v8

    shl-long v8, v9, v2

    and-long v10, v11, v5

    or-long/2addr v8, v10

    invoke-virtual {p1, v8, v9}, Lk91;->W(J)J

    move-result-wide v8

    invoke-static {v8, v9}, LFB1;->A0(J)J

    move-result-wide v8

    shr-long v10, v8, v2

    long-to-int p1, v10

    sub-int/2addr v1, p1

    if-gez v1, :cond_5

    move v1, v4

    :cond_5
    and-long/2addr v5, v8

    long-to-int p1, v5

    sub-int/2addr v7, p1

    if-gez v7, :cond_6

    goto :goto_1

    :cond_6
    move v4, v7

    :goto_1
    if-nez v3, :cond_7

    if-nez v0, :cond_7

    if-nez v1, :cond_7

    if-nez v4, :cond_7

    goto :goto_2

    :cond_7
    new-instance p1, Lmt2;

    iget-object v2, p2, Lmt2;->a:LSw0;

    invoke-static {v2, v3, v0, v1, v4}, Lyb;->m(LSw0;IIII)LSw0;

    move-result-object v2

    iget-object p2, p2, Lmt2;->b:LSw0;

    invoke-static {p2, v3, v0, v1, v4}, Lyb;->m(LSw0;IIII)LSw0;

    move-result-object p2

    invoke-direct {p1, v2, p2}, Lmt2;-><init>(LSw0;LSw0;)V

    move-object p2, p1

    :goto_2
    return-object p2

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
