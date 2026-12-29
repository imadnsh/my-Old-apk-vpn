.class public final Lxa;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:Lxq1;

.field public final synthetic k:LV31;


# direct methods
.method public synthetic constructor <init>(Lxq1;LV31;I)V
    .locals 0

    iput p3, p0, Lxa;->i:I

    iput-object p1, p0, Lxa;->j:Lxq1;

    iput-object p2, p0, Lxa;->k:LV31;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    iget v0, p0, Lxa;->i:I

    sget-object v1, LTi2;->a:LTi2;

    iget-object v2, p0, Lxa;->k:LV31;

    iget-object v3, p0, Lxa;->j:Lxq1;

    const/4 v4, 0x2

    const/4 v5, 0x0

    const/4 v6, 0x1

    packed-switch v0, :pswitch_data_0

    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    and-int/lit8 v0, p2, 0x3

    if-eq v0, v4, :cond_0

    move v0, v6

    goto :goto_0

    :cond_0
    move v0, v5

    :goto_0
    and-int/2addr p2, v6

    check-cast p1, LfC;

    invoke-virtual {p1, p2, v0}, LfC;->O(IZ)Z

    move-result p2

    if-eqz p2, :cond_1

    sget-object p2, Lya;->b:LYC;

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {p2, v0}, LYC;->a(Ljava/lang/Object;)Lfv1;

    move-result-object p2

    new-instance v0, Lxa;

    invoke-direct {v0, v3, v2, v5}, Lxa;-><init>(Lxq1;LV31;I)V

    const v2, 0x3ceea85c

    invoke-static {v2, v0, p1}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v0

    const/16 v2, 0x38

    invoke-static {p2, v0, p1, v2}, LGz0;->b(Lfv1;Lkotlin/jvm/functions/Function2;LXB;I)V

    goto :goto_1

    :cond_1
    invoke-virtual {p1}, LfC;->R()V

    :goto_1
    return-object v1

    :pswitch_0
    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    and-int/lit8 v0, p2, 0x3

    if-eq v0, v4, :cond_2

    move v0, v6

    goto :goto_2

    :cond_2
    move v0, v5

    :goto_2
    and-int/2addr p2, v6

    check-cast p1, LfC;

    invoke-virtual {p1, p2, v0}, LfC;->O(IZ)Z

    move-result p2

    if-eqz p2, :cond_9

    invoke-virtual {p1}, LfC;->L()Ljava/lang/Object;

    move-result-object p2

    sget-object v0, LWB;->a:LZ81;

    if-ne p2, v0, :cond_3

    sget-object p2, Li3;->r:Li3;

    invoke-virtual {p1, p2}, LfC;->j0(Ljava/lang/Object;)V

    :cond_3
    check-cast p2, Lkotlin/jvm/functions/Function1;

    sget-object v4, Le11;->a:Le11;

    invoke-static {v4, v5, p2}, LNP1;->c(Lh11;ZLkotlin/jvm/functions/Function1;)Lh11;

    move-result-object p2

    invoke-virtual {p1, v3}, LfC;->h(Ljava/lang/Object;)Z

    move-result v4

    invoke-virtual {p1}, LfC;->L()Ljava/lang/Object;

    move-result-object v7

    if-nez v4, :cond_4

    if-ne v7, v0, :cond_5

    :cond_4
    new-instance v7, Lua;

    invoke-direct {v7, v3, v6}, Lua;-><init>(Lxq1;I)V

    invoke-virtual {p1, v7}, LfC;->j0(Ljava/lang/Object;)V

    :cond_5
    check-cast v7, Lkotlin/jvm/functions/Function1;

    invoke-static {p2, v7}, LFB1;->o0(Lh11;Lkotlin/jvm/functions/Function1;)Lh11;

    move-result-object p2

    invoke-virtual {v3}, Lxq1;->getCanCalculatePosition()Z

    move-result v3

    if-eqz v3, :cond_6

    const/high16 v3, 0x3f800000    # 1.0f

    goto :goto_3

    :cond_6
    const/4 v3, 0x0

    :goto_3
    invoke-static {p2, v3}, Lsh0;->n(Lh11;F)Lh11;

    move-result-object p2

    sget-object v3, Lya;->a:LYC;

    invoke-interface {v2}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lkotlin/jvm/functions/Function2;

    invoke-virtual {p1}, LfC;->L()Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v0, :cond_7

    sget-object v3, Li9;->c:Li9;

    invoke-virtual {p1, v3}, LfC;->j0(Ljava/lang/Object;)V

    :cond_7
    check-cast v3, LnX0;

    iget-wide v7, p1, LfC;->T:J

    invoke-static {v7, v8}, Ljava/lang/Long;->hashCode(J)I

    move-result v0

    invoke-virtual {p1}, LfC;->l()Lsn1;

    move-result-object v4

    invoke-static {p1, p2}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object p2

    sget-object v7, LUB;->S8:LTB;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v7, LTB;->b:LQC;

    invoke-virtual {p1}, LfC;->c0()V

    iget-boolean v8, p1, LfC;->S:Z

    if-eqz v8, :cond_8

    invoke-virtual {p1, v7}, LfC;->k(Lte0;)V

    goto :goto_4

    :cond_8
    invoke-virtual {p1}, LfC;->m0()V

    :goto_4
    sget-object v7, LTB;->f:LAb;

    invoke-static {p1, v3, v7}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v3, LTB;->e:LAb;

    invoke-static {p1, v4, v3}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    sget-object v3, LTB;->g:LAb;

    invoke-static {p1, v0, v3}, LC90;->P(LXB;Ljava/lang/Integer;Lkotlin/jvm/functions/Function2;)V

    sget-object v0, LTB;->h:Li3;

    invoke-static {p1, v0}, LC90;->V(LXB;Lkotlin/jvm/functions/Function1;)V

    sget-object v0, LTB;->d:LAb;

    invoke-static {p1, p2, v0}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    invoke-interface {v2, p1, p2}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {p1, v6}, LfC;->p(Z)V

    goto :goto_5

    :cond_9
    invoke-virtual {p1}, LfC;->R()V

    :goto_5
    return-object v1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
