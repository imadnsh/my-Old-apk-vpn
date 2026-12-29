.class public final synthetic LOa;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:J

.field public final synthetic b:Z

.field public final synthetic c:Lh11;

.field public final synthetic d:Lwd1;


# direct methods
.method public synthetic constructor <init>(JZLh11;Lwd1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-wide p1, p0, LOa;->a:J

    iput-boolean p3, p0, LOa;->b:Z

    iput-object p4, p0, LOa;->c:Lh11;

    iput-object p5, p0, LOa;->d:Lwd1;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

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

    if-eqz p2, :cond_8

    const-wide v0, 0x7fc000007fc00000L    # 2.247117487993712E307

    iget-wide v4, p0, LOa;->a:J

    cmp-long p2, v4, v0

    iget-boolean v0, p0, LOa;->b:Z

    iget-object v6, p0, LOa;->c:Lh11;

    iget-object v1, p0, LOa;->d:Lwd1;

    sget-object v12, LWB;->a:LZ81;

    if-eqz p2, :cond_5

    const p2, 0x34c4c6

    invoke-virtual {p1, p2}, LfC;->Y(I)V

    if-eqz v0, :cond_1

    sget-object p2, Laz0;->b:LeZ;

    goto :goto_1

    :cond_1
    sget-object p2, Laz0;->a:LwN;

    :goto_1
    invoke-static {v4, v5}, LJV;->b(J)F

    move-result v7

    invoke-static {v4, v5}, LJV;->a(J)F

    move-result v8

    const/4 v10, 0x0

    const/16 v11, 0xc

    const/4 v9, 0x0

    invoke-static/range {v6 .. v11}, Landroidx/compose/foundation/layout/b;->j(Lh11;FFFFI)Lh11;

    move-result-object v4

    sget-object v5, LyV0;->k:LCn;

    invoke-static {p2, v5, p1, v3}, LiK1;->a(LIh;Ln7;LXB;I)LjK1;

    move-result-object p2

    iget-wide v5, p1, LfC;->T:J

    invoke-static {v5, v6}, Ljava/lang/Long;->hashCode(J)I

    move-result v5

    invoke-virtual {p1}, LfC;->l()Lsn1;

    move-result-object v6

    invoke-static {p1, v4}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v4

    sget-object v7, LUB;->S8:LTB;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v7, LTB;->b:LQC;

    invoke-virtual {p1}, LfC;->c0()V

    iget-boolean v8, p1, LfC;->S:Z

    if-eqz v8, :cond_2

    invoke-virtual {p1, v7}, LfC;->k(Lte0;)V

    goto :goto_2

    :cond_2
    invoke-virtual {p1}, LfC;->m0()V

    :goto_2
    sget-object v7, LTB;->f:LAb;

    invoke-static {p1, p2, v7}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object p2, LTB;->e:LAb;

    invoke-static {p1, v6, p2}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    sget-object v5, LTB;->g:LAb;

    invoke-static {p1, p2, v5}, LC90;->P(LXB;Ljava/lang/Integer;Lkotlin/jvm/functions/Function2;)V

    sget-object p2, LTB;->h:Li3;

    invoke-static {p1, p2}, LC90;->V(LXB;Lkotlin/jvm/functions/Function1;)V

    sget-object p2, LTB;->d:LAb;

    invoke-static {p1, v4, p2}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-virtual {p1, v1}, LfC;->h(Ljava/lang/Object;)Z

    move-result p2

    invoke-virtual {p1}, LfC;->L()Ljava/lang/Object;

    move-result-object v4

    if-nez p2, :cond_3

    if-ne v4, v12, :cond_4

    :cond_3
    new-instance v4, LGa;

    const/4 p2, 0x1

    invoke-direct {v4, v1, p2}, LGa;-><init>(Lwd1;I)V

    invoke-virtual {p1, v4}, LfC;->j0(Ljava/lang/Object;)V

    :cond_4
    check-cast v4, Lte0;

    const/4 p2, 0x6

    sget-object v1, Le11;->a:Le11;

    invoke-static {v1, v4, v0, p1, p2}, LCg2;->f(Lh11;Lte0;ZLXB;I)V

    invoke-virtual {p1, v2}, LfC;->p(Z)V

    invoke-virtual {p1, v3}, LfC;->p(Z)V

    goto :goto_3

    :cond_5
    const p2, 0x42f938

    invoke-virtual {p1, p2}, LfC;->Y(I)V

    invoke-virtual {p1, v1}, LfC;->h(Ljava/lang/Object;)Z

    move-result p2

    invoke-virtual {p1}, LfC;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez p2, :cond_6

    if-ne v2, v12, :cond_7

    :cond_6
    new-instance v2, LGa;

    const/4 p2, 0x0

    invoke-direct {v2, v1, p2}, LGa;-><init>(Lwd1;I)V

    invoke-virtual {p1, v2}, LfC;->j0(Ljava/lang/Object;)V

    :cond_7
    check-cast v2, Lte0;

    invoke-static {v6, v2, v0, p1, v3}, LCg2;->f(Lh11;Lte0;ZLXB;I)V

    invoke-virtual {p1, v3}, LfC;->p(Z)V

    goto :goto_3

    :cond_8
    invoke-virtual {p1}, LfC;->R()V

    :goto_3
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
