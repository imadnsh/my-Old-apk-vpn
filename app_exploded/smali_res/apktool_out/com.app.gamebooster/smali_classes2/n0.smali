.class public final Ln0;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Ln0;->i:I

    iput-object p1, p0, Ln0;->j:Ljava/lang/Object;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;II)V
    .locals 0

    .line 2
    iput p3, p0, Ln0;->i:I

    iput-object p1, p0, Ln0;->j:Ljava/lang/Object;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    iget v0, p0, Ln0;->i:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget-object p2, p0, Ln0;->j:Ljava/lang/Object;

    check-cast p2, Lfh0;

    const/4 v0, 0x1

    invoke-static {p2, p1, v0}, Lbz0;->d(Lfh0;LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget-object p2, p0, Ln0;->j:Ljava/lang/Object;

    check-cast p2, Lxq1;

    const/4 v0, 0x1

    invoke-static {v0}, LCg2;->r0(I)I

    move-result v0

    invoke-virtual {p2, p1, v0}, Lxq1;->Content(LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_1
    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    and-int/lit8 v0, p2, 0x3

    const/4 v1, 0x2

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-eq v0, v1, :cond_0

    move v0, v3

    goto :goto_0

    :cond_0
    move v0, v2

    :goto_0
    and-int/2addr p2, v3

    check-cast p1, LfC;

    invoke-virtual {p1, p2, v0}, LfC;->O(IZ)Z

    move-result p2

    if-eqz p2, :cond_2

    iget-object p2, p0, Ln0;->j:Ljava/lang/Object;

    check-cast p2, Ljava/util/List;

    move-object v0, p2

    check-cast v0, Ljava/util/Collection;

    invoke-interface {v0}, Ljava/util/Collection;->size()I

    move-result v0

    move v1, v2

    :goto_1
    if-ge v1, v0, :cond_3

    invoke-interface {p2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lkotlin/jvm/functions/Function2;

    iget-wide v5, p1, LfC;->T:J

    invoke-static {v5, v6}, Ljava/lang/Long;->hashCode(J)I

    move-result v5

    sget-object v6, LUB;->S8:LTB;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v6, LTB;->c:LQ4;

    invoke-virtual {p1}, LfC;->c0()V

    iget-boolean v7, p1, LfC;->S:Z

    if-eqz v7, :cond_1

    invoke-virtual {p1, v6}, LfC;->k(Lte0;)V

    goto :goto_2

    :cond_1
    invoke-virtual {p1}, LfC;->m0()V

    :goto_2
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    sget-object v6, LTB;->g:LAb;

    invoke-static {p1, v5, v6}, LC90;->P(LXB;Ljava/lang/Integer;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-interface {v4, p1, v5}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {p1, v3}, LfC;->p(Z)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :cond_2
    invoke-virtual {p1}, LfC;->R()V

    :cond_3
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_2
    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget-object p2, p0, Ln0;->j:Ljava/lang/Object;

    check-cast p2, LyT;

    const/4 v0, 0x1

    invoke-static {v0}, LCg2;->r0(I)I

    move-result v0

    invoke-virtual {p2, p1, v0}, LyT;->Content(LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_3
    check-cast p1, Lh11;

    check-cast p2, Lf11;

    iget-object v0, p0, Ln0;->j:Ljava/lang/Object;

    check-cast v0, LXB;

    instance-of v1, p2, LVB;

    if-eqz v1, :cond_4

    check-cast p2, LVB;

    iget-object p2, p2, LVB;->a:LHe0;

    const/4 v1, 0x3

    invoke-static {v1, p2}, LCg2;->p(ILjava/lang/Object;)V

    const/4 v1, 0x0

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    sget-object v2, Le11;->a:Le11;

    invoke-interface {p2, v2, v0, v1}, LHe0;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lh11;

    invoke-static {v0, p2}, Luh0;->D(LXB;Lh11;)Lh11;

    move-result-object p2

    :cond_4
    invoke-interface {p1, p2}, Lh11;->then(Lh11;)Lh11;

    move-result-object p1

    return-object p1

    :pswitch_4
    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget-object p2, p0, Ln0;->j:Ljava/lang/Object;

    check-cast p2, Landroidx/compose/ui/platform/ComposeView;

    const/4 v0, 0x1

    invoke-static {v0}, LCg2;->r0(I)I

    move-result v0

    invoke-virtual {p2, p1, v0}, Landroidx/compose/ui/platform/ComposeView;->Content(LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_5
    check-cast p1, LUp1;

    check-cast p2, Lsd1;

    iget-wide p1, p2, Lsd1;->a:J

    iget-object v0, p0, Ln0;->j:Ljava/lang/Object;

    check-cast v0, LLy;

    invoke-virtual {v0}, Lg11;->getCoroutineScope()LSG;

    move-result-object v1

    new-instance v2, LFy;

    const/4 v3, 0x0

    invoke-direct {v2, v0, p1, p2, v3}, LFy;-><init>(LLy;JLyF;)V

    const/4 p1, 0x3

    invoke-static {v1, v3, v3, v2, p1}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    iget-object v4, v0, LLy;->c:LF7;

    iget v5, v0, LLy;->f:F

    iget v6, v0, LLy;->g:F

    invoke-static {v0}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object p1

    iget-object p1, p1, Landroidx/compose/ui/node/LayoutNode;->z:LcR;

    sget p2, Lvb2;->f:F

    invoke-interface {p1, p2}, LcR;->f0(F)F

    move-result v7

    iget-wide v8, v0, LLy;->h:J

    invoke-static/range {v4 .. v9}, Lvb2;->r(Lxb2;FFFJ)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_6
    check-cast p1, Ld10;

    check-cast p2, Ld10;

    sget-object v0, Ld10;->c:Ld10;

    if-ne p1, v0, :cond_5

    if-ne p2, v0, :cond_5

    iget-object p1, p0, Ln0;->j:Ljava/lang/Object;

    check-cast p1, LP30;

    iget-object p1, p1, LP30;->a:Lee2;

    iget-boolean p1, p1, Lee2;->d:Z

    if-nez p1, :cond_5

    const/4 p1, 0x1

    goto :goto_3

    :cond_5
    const/4 p1, 0x0

    :goto_3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1

    :pswitch_7
    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p1

    check-cast p2, LQP1;

    iget-object v0, p0, Ln0;->j:Ljava/lang/Object;

    check-cast v0, LS8;

    invoke-virtual {v0, p1, p2}, LS8;->i(ILQP1;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_8
    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    and-int/lit8 v0, p2, 0x3

    const/4 v1, 0x2

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-eq v0, v1, :cond_6

    move v0, v3

    goto :goto_4

    :cond_6
    move v0, v2

    :goto_4
    and-int/2addr p2, v3

    check-cast p1, LfC;

    invoke-virtual {p1, p2, v0}, LfC;->O(IZ)Z

    move-result p2

    if-eqz p2, :cond_7

    iget-object p2, p0, Ln0;->j:Ljava/lang/Object;

    check-cast p2, Lo0;

    invoke-virtual {p2, p1, v2}, Lo0;->Content(LXB;I)V

    goto :goto_5

    :cond_7
    invoke-virtual {p1}, LfC;->R()V

    :goto_5
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
