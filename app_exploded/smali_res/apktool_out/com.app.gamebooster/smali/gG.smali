.class public final synthetic LgG;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Lq82;

.field public final synthetic b:LeN0;

.field public final synthetic c:Z

.field public final synthetic d:Lkotlin/jvm/functions/Function1;

.field public final synthetic e:LB82;

.field public final synthetic f:Lvd1;

.field public final synthetic g:LcR;

.field public final synthetic h:I


# direct methods
.method public synthetic constructor <init>(Lq82;LeN0;ZLkotlin/jvm/functions/Function1;LB82;Lvd1;LcR;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LgG;->a:Lq82;

    iput-object p2, p0, LgG;->b:LeN0;

    iput-boolean p3, p0, LgG;->c:Z

    iput-object p4, p0, LgG;->d:Lkotlin/jvm/functions/Function1;

    iput-object p5, p0, LgG;->e:LB82;

    iput-object p6, p0, LgG;->f:Lvd1;

    iput-object p7, p0, LgG;->g:LcR;

    iput p8, p0, LgG;->h:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p2

    and-int/lit8 v0, p2, 0x3

    const/4 v1, 0x2

    const/4 v2, 0x1

    const/4 v3, 0x0

    if-eq v0, v1, :cond_0

    move v0, v2

    goto :goto_0

    :cond_0
    move v0, v3

    :goto_0
    and-int/2addr p2, v2

    check-cast p1, LfC;

    invoke-virtual {p1, p2, v0}, LfC;->O(IZ)Z

    move-result p2

    if-eqz p2, :cond_4

    new-instance v4, LoG;

    iget-object v5, p0, LgG;->b:LeN0;

    iget-object v6, p0, LgG;->d:Lkotlin/jvm/functions/Function1;

    iget-object v7, p0, LgG;->e:LB82;

    iget-object v8, p0, LgG;->f:Lvd1;

    iget-object v9, p0, LgG;->g:LcR;

    iget v10, p0, LgG;->h:I

    invoke-direct/range {v4 .. v10}, LoG;-><init>(LeN0;Lkotlin/jvm/functions/Function1;LB82;Lvd1;LcR;I)V

    iget-wide v0, p1, LfC;->T:J

    invoke-static {v0, v1}, Ljava/lang/Long;->hashCode(J)I

    move-result p2

    invoke-virtual {p1}, LfC;->l()Lsn1;

    move-result-object v0

    sget-object v1, Le11;->a:Le11;

    invoke-static {p1, v1}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v1

    sget-object v6, LUB;->S8:LTB;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v6, LTB;->b:LQC;

    invoke-virtual {p1}, LfC;->c0()V

    iget-boolean v7, p1, LfC;->S:Z

    if-eqz v7, :cond_1

    invoke-virtual {p1, v6}, LfC;->k(Lte0;)V

    goto :goto_1

    :cond_1
    invoke-virtual {p1}, LfC;->m0()V

    :goto_1
    sget-object v6, LTB;->f:LAb;

    invoke-static {p1, v4, v6}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v4, LTB;->e:LAb;

    invoke-static {p1, v0, v4}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    sget-object v0, LTB;->g:LAb;

    invoke-static {p1, p2, v0}, LC90;->P(LXB;Ljava/lang/Integer;Lkotlin/jvm/functions/Function2;)V

    sget-object p2, LTB;->h:Li3;

    invoke-static {p1, p2}, LC90;->V(LXB;Lkotlin/jvm/functions/Function1;)V

    sget-object p2, LTB;->d:LAb;

    invoke-static {p1, v1, p2}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-virtual {p1, v2}, LfC;->p(Z)V

    invoke-virtual {v5}, LeN0;->a()Loj0;

    move-result-object p2

    sget-object v0, Loj0;->a:Loj0;

    iget-boolean v1, p0, LgG;->c:Z

    if-eq p2, v0, :cond_2

    invoke-virtual {v5}, LeN0;->c()LYI0;

    move-result-object p2

    if-eqz p2, :cond_2

    invoke-virtual {v5}, LeN0;->c()LYI0;

    move-result-object p2

    invoke-static {p2}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-interface {p2}, LYI0;->k()Z

    move-result p2

    if-eqz p2, :cond_2

    if-eqz v1, :cond_2

    goto :goto_2

    :cond_2
    move v2, v3

    :goto_2
    iget-object p2, p0, LgG;->a:Lq82;

    invoke-static {p2, v2, p1, v3}, LCg2;->g(Lq82;ZLXB;I)V

    invoke-virtual {v5}, LeN0;->a()Loj0;

    move-result-object v0

    sget-object v2, Loj0;->c:Loj0;

    if-ne v0, v2, :cond_3

    if-eqz v1, :cond_3

    const v0, -0x2a98f0d6

    invoke-virtual {p1, v0}, LfC;->Y(I)V

    invoke-static {p2, p1, v3}, LCg2;->h(Lq82;LXB;I)V

    :goto_3
    invoke-virtual {p1, v3}, LfC;->p(Z)V

    goto :goto_4

    :cond_3
    const p2, -0x2c8c14e6

    invoke-virtual {p1, p2}, LfC;->Y(I)V

    goto :goto_3

    :cond_4
    invoke-virtual {p1}, LfC;->R()V

    :goto_4
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
