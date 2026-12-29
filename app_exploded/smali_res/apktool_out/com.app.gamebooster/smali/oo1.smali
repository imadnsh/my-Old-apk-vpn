.class public final synthetic Loo1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Lh11;

.field public final synthetic b:LV31;

.field public final synthetic c:LwB;

.field public final synthetic d:Lbn;

.field public final synthetic e:Lte0;


# direct methods
.method public synthetic constructor <init>(Lh11;LV31;LwB;Lbn;Lte0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Loo1;->a:Lh11;

    iput-object p2, p0, Loo1;->b:LV31;

    iput-object p3, p0, Loo1;->c:LwB;

    iput-object p4, p0, Loo1;->d:Lbn;

    iput-object p5, p0, Loo1;->e:Lte0;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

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

    if-eqz p2, :cond_3

    invoke-virtual {p1}, LfC;->L()Ljava/lang/Object;

    move-result-object p2

    sget-object v0, LWB;->a:LZ81;

    if-ne p2, v0, :cond_1

    new-instance p2, Lcb;

    const/4 v0, 0x5

    iget-object v1, p0, Loo1;->b:LV31;

    invoke-direct {p2, v1, v0}, Lcb;-><init>(LV31;I)V

    invoke-virtual {p1, p2}, LfC;->j0(Ljava/lang/Object;)V

    :cond_1
    check-cast p2, Lkotlin/jvm/functions/Function1;

    iget-object v0, p0, Loo1;->a:Lh11;

    invoke-static {v0, p2}, LR81;->N(Lh11;Lkotlin/jvm/functions/Function1;)Lh11;

    move-result-object p2

    sget-object v0, LyV0;->b:LDn;

    invoke-static {v3, v0}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v0

    iget-wide v4, p1, LfC;->T:J

    invoke-static {v4, v5}, Ljava/lang/Long;->hashCode(J)I

    move-result v1

    invoke-virtual {p1}, LfC;->l()Lsn1;

    move-result-object v4

    invoke-static {p1, p2}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object p2

    sget-object v5, LUB;->S8:LTB;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v5, LTB;->b:LQC;

    invoke-virtual {p1}, LfC;->c0()V

    iget-boolean v6, p1, LfC;->S:Z

    if-eqz v6, :cond_2

    invoke-virtual {p1, v5}, LfC;->k(Lte0;)V

    goto :goto_1

    :cond_2
    invoke-virtual {p1}, LfC;->m0()V

    :goto_1
    sget-object v5, LTB;->f:LAb;

    invoke-static {p1, v0, v5}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v0, LTB;->e:LAb;

    invoke-static {p1, v4, v0}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    sget-object v1, LTB;->g:LAb;

    invoke-static {p1, v0, v1}, LC90;->P(LXB;Ljava/lang/Integer;Lkotlin/jvm/functions/Function2;)V

    sget-object v0, LTB;->h:Li3;

    invoke-static {p1, v0}, LC90;->V(LXB;Lkotlin/jvm/functions/Function1;)V

    sget-object v0, LTB;->d:LAb;

    invoke-static {p1, p2, v0}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    iget-object v0, p0, Loo1;->c:LwB;

    invoke-virtual {v0, p1, p2}, LwB;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/4 p2, 0x6

    iget-object v0, p0, Loo1;->d:Lbn;

    iget-object v1, p0, Loo1;->e:Lte0;

    invoke-virtual {v0, v1, p1, p2}, Lbn;->b(Lte0;LXB;I)V

    invoke-virtual {p1, v3}, LfC;->p(Z)V

    goto :goto_2

    :cond_3
    invoke-virtual {p1}, LfC;->R()V

    :goto_2
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
