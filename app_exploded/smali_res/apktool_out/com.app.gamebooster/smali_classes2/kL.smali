.class public final LkL;
.super LEI0;
.source "SourceFile"

# interfaces
.implements LHe0;


# instance fields
.field public final synthetic i:J

.field public final synthetic j:LV31;

.field public final synthetic k:LSG;

.field public final synthetic l:LxM0;

.field public final synthetic m:LBx0;

.field public final synthetic n:Ljt;

.field public final synthetic o:LjP1;

.field public final synthetic p:Lgt;

.field public final synthetic q:LTK;


# direct methods
.method public constructor <init>(JLV31;LSG;LxM0;LBx0;Ljt;LjP1;Lgt;LTK;)V
    .locals 0

    iput-wide p1, p0, LkL;->i:J

    iput-object p3, p0, LkL;->j:LV31;

    iput-object p4, p0, LkL;->k:LSG;

    iput-object p5, p0, LkL;->l:LxM0;

    iput-object p6, p0, LkL;->m:LBx0;

    iput-object p7, p0, LkL;->n:Ljt;

    iput-object p8, p0, LkL;->o:LjP1;

    iput-object p9, p0, LkL;->p:Lgt;

    iput-object p10, p0, LkL;->q:LTK;

    const/4 p1, 0x3

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    check-cast p1, LQc;

    check-cast p2, LXB;

    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    const p1, 0x7f13016b

    invoke-static {p2, p1}, LK8;->N(LXB;I)Ljava/lang/String;

    move-result-object p1

    move-object v4, p2

    check-cast v4, LfC;

    invoke-virtual {v4, p1}, LfC;->f(Ljava/lang/Object;)Z

    move-result p2

    invoke-virtual {v4}, LfC;->L()Ljava/lang/Object;

    move-result-object p3

    sget-object v0, LWB;->a:LZ81;

    if-nez p2, :cond_0

    if-ne p3, v0, :cond_1

    :cond_0
    new-instance p3, La7;

    const/4 p2, 0x2

    invoke-direct {p3, p1, p2}, La7;-><init>(Ljava/lang/String;I)V

    invoke-virtual {v4, p3}, LfC;->j0(Ljava/lang/Object;)V

    :cond_1
    check-cast p3, Lkotlin/jvm/functions/Function1;

    sget-object p1, Le11;->a:Le11;

    const/4 p2, 0x0

    invoke-static {p1, p2, p3}, LNP1;->c(Lh11;ZLkotlin/jvm/functions/Function1;)Lh11;

    move-result-object p3

    sget-object v1, LLh;->c:LW81;

    sget-object v2, LyV0;->n:LBn;

    invoke-static {v1, v2, v4, p2}, LYz;->a(LKh;Ll7;LXB;I)LaA;

    move-result-object p2

    iget-wide v1, v4, LfC;->T:J

    invoke-static {v1, v2}, Ljava/lang/Long;->hashCode(J)I

    move-result v1

    invoke-virtual {v4}, LfC;->l()Lsn1;

    move-result-object v2

    invoke-static {v4, p3}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object p3

    sget-object v3, LUB;->S8:LTB;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v3, LTB;->b:LQC;

    invoke-virtual {v4}, LfC;->c0()V

    iget-boolean v5, v4, LfC;->S:Z

    if-eqz v5, :cond_2

    invoke-virtual {v4, v3}, LfC;->k(Lte0;)V

    goto :goto_0

    :cond_2
    invoke-virtual {v4}, LfC;->m0()V

    :goto_0
    sget-object v3, LTB;->f:LAb;

    invoke-static {v4, p2, v3}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object p2, LTB;->e:LAb;

    invoke-static {v4, v2, p2}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object p2, LTB;->g:LAb;

    iget-boolean v2, v4, LfC;->S:Z

    if-nez v2, :cond_3

    invoke-virtual {v4}, LfC;->L()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-static {v2, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_4

    :cond_3
    invoke-static {v1, v4, v1, p2}, LLz;->s(ILfC;ILAb;)V

    :cond_4
    sget-object p2, LTB;->d:LAb;

    invoke-static {v4, p3, p2}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget p2, LNL;->a:F

    const/4 p3, 0x7

    int-to-float p3, p3

    mul-float/2addr p2, p3

    sget p3, LYU;->a:F

    sub-float/2addr p2, p3

    invoke-static {p1, p2}, Landroidx/compose/foundation/layout/b;->h(Lh11;F)Lh11;

    move-result-object p1

    sget p2, LNL;->c:F

    const/4 p3, 0x0

    const/4 v1, 0x2

    invoke-static {p1, p2, p3, v1}, LH02;->J(Lh11;FFI)Lh11;

    move-result-object p1

    iget-object v7, p0, LkL;->j:LV31;

    invoke-virtual {v4, v7}, LfC;->f(Ljava/lang/Object;)Z

    move-result p2

    iget-object v6, p0, LkL;->k:LSG;

    invoke-virtual {v4, v6}, LfC;->h(Ljava/lang/Object;)Z

    move-result p3

    or-int/2addr p2, p3

    iget-object v8, p0, LkL;->l:LxM0;

    invoke-virtual {v4, v8}, LfC;->f(Ljava/lang/Object;)Z

    move-result p3

    or-int/2addr p2, p3

    iget-object v9, p0, LkL;->m:LBx0;

    invoke-virtual {v4, v9}, LfC;->h(Ljava/lang/Object;)Z

    move-result p3

    or-int/2addr p2, p3

    iget-object v10, p0, LkL;->n:Ljt;

    invoke-virtual {v4, v10}, LfC;->f(Ljava/lang/Object;)Z

    move-result p3

    or-int/2addr p2, p3

    invoke-virtual {v4}, LfC;->L()Ljava/lang/Object;

    move-result-object p3

    if-nez p2, :cond_6

    if-ne p3, v0, :cond_5

    goto :goto_1

    :cond_5
    move-object v6, v9

    goto :goto_2

    :cond_6
    :goto_1
    new-instance v5, Lqa;

    const/4 v11, 0x1

    invoke-direct/range {v5 .. v11}, Lqa;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    move-object v6, v9

    invoke-virtual {v4, v5}, LfC;->j0(Ljava/lang/Object;)V

    move-object p3, v5

    :goto_2
    move-object v3, p3

    check-cast v3, Lkotlin/jvm/functions/Function1;

    const/4 v9, 0x6

    iget-wide v1, p0, LkL;->i:J

    move-object v8, v4

    iget-object v4, p0, LkL;->o:LjP1;

    iget-object v5, p0, LkL;->p:Lgt;

    iget-object v7, p0, LkL;->q:LTK;

    move-object v0, p1

    invoke-static/range {v0 .. v9}, LNL;->m(Lh11;JLkotlin/jvm/functions/Function1;LjP1;Lgt;LBx0;LTK;LXB;I)V

    iget-wide v2, v7, LTK;->x:J

    const/4 v5, 0x0

    const/4 v0, 0x0

    const/4 v1, 0x0

    move-object v4, v8

    invoke-static/range {v0 .. v5}, LHP;->c(Lh11;FJLXB;I)V

    const/4 p1, 0x1

    invoke-virtual {v8, p1}, LfC;->p(Z)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
