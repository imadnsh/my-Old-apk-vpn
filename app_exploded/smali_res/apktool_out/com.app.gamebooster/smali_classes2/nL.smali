.class public final LnL;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:LwB;


# direct methods
.method public synthetic constructor <init>(LwB;I)V
    .locals 0

    iput p2, p0, LnL;->i:I

    iput-object p1, p0, LnL;->j:LwB;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    iget v0, p0, LnL;->i:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    and-int/lit8 p2, p2, 0x3

    const/4 v0, 0x2

    if-ne p2, v0, :cond_1

    move-object p2, p1

    check-cast p2, LfC;

    invoke-virtual {p2}, LfC;->A()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p2}, LfC;->R()V

    goto :goto_2

    :cond_1
    :goto_0
    sget-object p2, Le11;->a:Le11;

    const/high16 v0, 0x3f800000    # 1.0f

    invoke-static {p2, v0}, Landroidx/compose/foundation/layout/b;->d(Lh11;F)Lh11;

    move-result-object p2

    sget-object v0, LyV0;->f:LDn;

    const/4 v1, 0x0

    invoke-static {v1, v0}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v0

    invoke-static {p1}, Lrh0;->y(LXB;)I

    move-result v2

    move-object v3, p1

    check-cast v3, LfC;

    invoke-virtual {v3}, LfC;->l()Lsn1;

    move-result-object v4

    invoke-static {p1, p2}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object p2

    sget-object v5, LUB;->S8:LTB;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v5, LTB;->b:LQC;

    invoke-virtual {v3}, LfC;->c0()V

    iget-boolean v6, v3, LfC;->S:Z

    if-eqz v6, :cond_2

    invoke-virtual {v3, v5}, LfC;->k(Lte0;)V

    goto :goto_1

    :cond_2
    invoke-virtual {v3}, LfC;->m0()V

    :goto_1
    sget-object v5, LTB;->f:LAb;

    invoke-static {p1, v0, v5}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v0, LTB;->e:LAb;

    invoke-static {p1, v4, v0}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v0, LTB;->g:LAb;

    iget-boolean v4, v3, LfC;->S:Z

    if-nez v4, :cond_3

    invoke-virtual {v3}, LfC;->L()Ljava/lang/Object;

    move-result-object v4

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v4, v5}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_4

    :cond_3
    invoke-static {v2, v3, v2, v0}, LLz;->s(ILfC;ILAb;)V

    :cond_4
    sget-object v0, LTB;->d:LAb;

    invoke-static {p1, p2, v0}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    iget-object v0, p0, LnL;->j:LwB;

    invoke-virtual {v0, p1, p2}, LwB;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/4 p1, 0x1

    invoke-virtual {v3, p1}, LfC;->p(Z)V

    :goto_2
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    and-int/lit8 p2, p2, 0x3

    const/4 v0, 0x2

    if-ne p2, v0, :cond_6

    move-object p2, p1

    check-cast p2, LfC;

    invoke-virtual {p2}, LfC;->A()Z

    move-result v0

    if-nez v0, :cond_5

    goto :goto_3

    :cond_5
    invoke-virtual {p2}, LfC;->R()V

    goto :goto_5

    :cond_6
    :goto_3
    sget p2, LOL;->d:F

    sget v0, LOL;->c:F

    sget-object v1, Le11;->a:Le11;

    invoke-static {v1, p2, v0}, Landroidx/compose/foundation/layout/b;->i(Lh11;FF)Lh11;

    move-result-object p2

    sget-object v0, LyV0;->f:LDn;

    const/4 v1, 0x0

    invoke-static {v1, v0}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v0

    invoke-static {p1}, Lrh0;->y(LXB;)I

    move-result v2

    move-object v3, p1

    check-cast v3, LfC;

    invoke-virtual {v3}, LfC;->l()Lsn1;

    move-result-object v4

    invoke-static {p1, p2}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object p2

    sget-object v5, LUB;->S8:LTB;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v5, LTB;->b:LQC;

    invoke-virtual {v3}, LfC;->c0()V

    iget-boolean v6, v3, LfC;->S:Z

    if-eqz v6, :cond_7

    invoke-virtual {v3, v5}, LfC;->k(Lte0;)V

    goto :goto_4

    :cond_7
    invoke-virtual {v3}, LfC;->m0()V

    :goto_4
    sget-object v5, LTB;->f:LAb;

    invoke-static {p1, v0, v5}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v0, LTB;->e:LAb;

    invoke-static {p1, v4, v0}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v0, LTB;->g:LAb;

    iget-boolean v4, v3, LfC;->S:Z

    if-nez v4, :cond_8

    invoke-virtual {v3}, LfC;->L()Ljava/lang/Object;

    move-result-object v4

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v4, v5}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_9

    :cond_8
    invoke-static {v2, v3, v2, v0}, LLz;->s(ILfC;ILAb;)V

    :cond_9
    sget-object v0, LTB;->d:LAb;

    invoke-static {p1, p2, v0}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    iget-object v0, p0, LnL;->j:LwB;

    invoke-virtual {v0, p1, p2}, LwB;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/4 p1, 0x1

    invoke-virtual {v3, p1}, LfC;->p(Z)V

    :goto_5
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
