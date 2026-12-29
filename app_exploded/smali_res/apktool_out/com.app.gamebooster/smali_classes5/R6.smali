.class public final LR6;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:Lkotlin/jvm/functions/Function2;


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/functions/Function2;I)V
    .locals 0

    iput p2, p0, LR6;->i:I

    iput-object p1, p0, LR6;->j:Lkotlin/jvm/functions/Function2;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    iget v0, p0, LR6;->i:I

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
    sget-object p2, LyV0;->h:LDn;

    const/4 v0, 0x0

    invoke-static {v0, p2}, Lbq;->d(ZLp7;)LnX0;

    move-result-object p2

    invoke-static {p1}, Lrh0;->y(LXB;)I

    move-result v1

    move-object v2, p1

    check-cast v2, LfC;

    invoke-virtual {v2}, LfC;->l()Lsn1;

    move-result-object v3

    sget-object v4, Le11;->a:Le11;

    invoke-static {p1, v4}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v4

    sget-object v5, LUB;->S8:LTB;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v5, LTB;->b:LQC;

    invoke-virtual {v2}, LfC;->c0()V

    iget-boolean v6, v2, LfC;->S:Z

    if-eqz v6, :cond_2

    invoke-virtual {v2, v5}, LfC;->k(Lte0;)V

    goto :goto_1

    :cond_2
    invoke-virtual {v2}, LfC;->m0()V

    :goto_1
    sget-object v5, LTB;->f:LAb;

    invoke-static {p1, p2, v5}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object p2, LTB;->e:LAb;

    invoke-static {p1, v3, p2}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object p2, LTB;->g:LAb;

    iget-boolean v3, v2, LfC;->S:Z

    if-nez v3, :cond_3

    invoke-virtual {v2}, LfC;->L()Ljava/lang/Object;

    move-result-object v3

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v3, v5}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_4

    :cond_3
    invoke-static {v1, v2, v1, p2}, LLz;->s(ILfC;ILAb;)V

    :cond_4
    sget-object p2, LTB;->d:LAb;

    invoke-static {p1, v4, p2}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    iget-object v0, p0, LR6;->j:Lkotlin/jvm/functions/Function2;

    invoke-interface {v0, p1, p2}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/4 p1, 0x1

    invoke-virtual {v2, p1}, LfC;->p(Z)V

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

    goto/16 :goto_6

    :cond_6
    :goto_3
    const/high16 p2, 0x3f800000    # 1.0f

    float-to-double v0, p2

    const-wide/16 v2, 0x0

    cmpl-double v0, v0, v2

    if-lez v0, :cond_7

    goto :goto_4

    :cond_7
    const-string v0, "invalid weight; must be greater than zero"

    invoke-static {v0}, Lqw0;->a(Ljava/lang/String;)V

    :goto_4
    new-instance v0, LeK0;

    const v1, 0x7f7fffff    # Float.MAX_VALUE

    cmpl-float v2, p2, v1

    if-lez v2, :cond_8

    move p2, v1

    :cond_8
    const/4 v1, 0x1

    invoke-direct {v0, p2, v1}, LeK0;-><init>(FZ)V

    sget-object p2, LyV0;->b:LDn;

    const/4 v2, 0x0

    invoke-static {v2, p2}, Lbq;->d(ZLp7;)LnX0;

    move-result-object p2

    invoke-static {p1}, Lrh0;->y(LXB;)I

    move-result v3

    move-object v4, p1

    check-cast v4, LfC;

    invoke-virtual {v4}, LfC;->l()Lsn1;

    move-result-object v5

    invoke-static {p1, v0}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v0

    sget-object v6, LUB;->S8:LTB;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v6, LTB;->b:LQC;

    invoke-virtual {v4}, LfC;->c0()V

    iget-boolean v7, v4, LfC;->S:Z

    if-eqz v7, :cond_9

    invoke-virtual {v4, v6}, LfC;->k(Lte0;)V

    goto :goto_5

    :cond_9
    invoke-virtual {v4}, LfC;->m0()V

    :goto_5
    sget-object v6, LTB;->f:LAb;

    invoke-static {p1, p2, v6}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object p2, LTB;->e:LAb;

    invoke-static {p1, v5, p2}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object p2, LTB;->g:LAb;

    iget-boolean v5, v4, LfC;->S:Z

    if-nez v5, :cond_a

    invoke-virtual {v4}, LfC;->L()Ljava/lang/Object;

    move-result-object v5

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v5, v6}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_b

    :cond_a
    invoke-static {v3, v4, v3, p2}, LLz;->s(ILfC;ILAb;)V

    :cond_b
    sget-object p2, LTB;->d:LAb;

    invoke-static {p1, v0, p2}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    iget-object v0, p0, LR6;->j:Lkotlin/jvm/functions/Function2;

    invoke-interface {v0, p1, p2}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v4, v1}, LfC;->p(Z)V

    :goto_6
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_1
    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    and-int/lit8 p2, p2, 0x3

    const/4 v0, 0x2

    if-ne p2, v0, :cond_d

    move-object p2, p1

    check-cast p2, LfC;

    invoke-virtual {p2}, LfC;->A()Z

    move-result v0

    if-nez v0, :cond_c

    goto :goto_7

    :cond_c
    invoke-virtual {p2}, LfC;->R()V

    goto/16 :goto_a

    :cond_d
    :goto_7
    const/high16 p2, 0x3f800000    # 1.0f

    float-to-double v0, p2

    const-wide/16 v2, 0x0

    cmpl-double v0, v0, v2

    if-lez v0, :cond_e

    goto :goto_8

    :cond_e
    const-string v0, "invalid weight; must be greater than zero"

    invoke-static {v0}, Lqw0;->a(Ljava/lang/String;)V

    :goto_8
    new-instance v0, LeK0;

    const v1, 0x7f7fffff    # Float.MAX_VALUE

    cmpl-float v2, p2, v1

    if-lez v2, :cond_f

    move p2, v1

    :cond_f
    const/4 v1, 0x0

    invoke-direct {v0, p2, v1}, LeK0;-><init>(FZ)V

    sget-object p2, Ld7;->g:Ltk1;

    invoke-static {v0, p2}, LH02;->G(Lh11;Lrk1;)Lh11;

    move-result-object p2

    sget-object v0, LyV0;->n:LBn;

    new-instance v2, LVk0;

    invoke-direct {v2, v0}, LVk0;-><init>(LBn;)V

    invoke-interface {p2, v2}, Lh11;->then(Lh11;)Lh11;

    move-result-object p2

    sget-object v0, LyV0;->b:LDn;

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

    if-eqz v6, :cond_10

    invoke-virtual {v3, v5}, LfC;->k(Lte0;)V

    goto :goto_9

    :cond_10
    invoke-virtual {v3}, LfC;->m0()V

    :goto_9
    sget-object v5, LTB;->f:LAb;

    invoke-static {p1, v0, v5}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v0, LTB;->e:LAb;

    invoke-static {p1, v4, v0}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v0, LTB;->g:LAb;

    iget-boolean v4, v3, LfC;->S:Z

    if-nez v4, :cond_11

    invoke-virtual {v3}, LfC;->L()Ljava/lang/Object;

    move-result-object v4

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v4, v5}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_12

    :cond_11
    invoke-static {v2, v3, v2, v0}, LLz;->s(ILfC;ILAb;)V

    :cond_12
    sget-object v0, LTB;->d:LAb;

    invoke-static {p1, p2, v0}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    iget-object v0, p0, LR6;->j:Lkotlin/jvm/functions/Function2;

    invoke-interface {v0, p1, p2}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/4 p1, 0x1

    invoke-virtual {v3, p1}, LfC;->p(Z)V

    :goto_a
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_2
    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    and-int/lit8 p2, p2, 0x3

    const/4 v0, 0x2

    if-ne p2, v0, :cond_14

    move-object p2, p1

    check-cast p2, LfC;

    invoke-virtual {p2}, LfC;->A()Z

    move-result v0

    if-nez v0, :cond_13

    goto :goto_b

    :cond_13
    invoke-virtual {p2}, LfC;->R()V

    goto :goto_d

    :cond_14
    :goto_b
    sget-object p2, Le11;->a:Le11;

    sget-object v0, Ld7;->f:Ltk1;

    invoke-static {p2, v0}, LH02;->G(Lh11;Lrk1;)Lh11;

    move-result-object p2

    sget-object v0, LyV0;->n:LBn;

    new-instance v1, LVk0;

    invoke-direct {v1, v0}, LVk0;-><init>(LBn;)V

    invoke-interface {p2, v1}, Lh11;->then(Lh11;)Lh11;

    move-result-object p2

    sget-object v0, LyV0;->b:LDn;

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

    if-eqz v6, :cond_15

    invoke-virtual {v3, v5}, LfC;->k(Lte0;)V

    goto :goto_c

    :cond_15
    invoke-virtual {v3}, LfC;->m0()V

    :goto_c
    sget-object v5, LTB;->f:LAb;

    invoke-static {p1, v0, v5}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v0, LTB;->e:LAb;

    invoke-static {p1, v4, v0}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v0, LTB;->g:LAb;

    iget-boolean v4, v3, LfC;->S:Z

    if-nez v4, :cond_16

    invoke-virtual {v3}, LfC;->L()Ljava/lang/Object;

    move-result-object v4

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v4, v5}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_17

    :cond_16
    invoke-static {v2, v3, v2, v0}, LLz;->s(ILfC;ILAb;)V

    :cond_17
    sget-object v0, LTB;->d:LAb;

    invoke-static {p1, p2, v0}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    iget-object v0, p0, LR6;->j:Lkotlin/jvm/functions/Function2;

    invoke-interface {v0, p1, p2}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/4 p1, 0x1

    invoke-virtual {v3, p1}, LfC;->p(Z)V

    :goto_d
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
