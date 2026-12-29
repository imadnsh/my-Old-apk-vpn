.class public final LD32;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic i:Lh11;

.field public final synthetic j:LAS1;

.field public final synthetic k:J

.field public final synthetic l:F

.field public final synthetic m:F

.field public final synthetic n:LwB;


# direct methods
.method public constructor <init>(Lh11;LAS1;JFFLwB;)V
    .locals 0

    iput-object p1, p0, LD32;->i:Lh11;

    iput-object p2, p0, LD32;->j:LAS1;

    iput-wide p3, p0, LD32;->k:J

    iput p5, p0, LD32;->l:F

    iput p6, p0, LD32;->m:F

    iput-object p7, p0, LD32;->n:LwB;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    and-int/lit8 p2, p2, 0x3

    sget-object v0, LTi2;->a:LTi2;

    const/4 v1, 0x2

    if-ne p2, v1, :cond_1

    move-object p2, p1

    check-cast p2, LfC;

    invoke-virtual {p2}, LfC;->A()Z

    move-result v2

    if-nez v2, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p2}, LfC;->R()V

    return-object v0

    :cond_1
    :goto_0
    iget-wide v2, p0, LD32;->k:J

    iget p2, p0, LD32;->l:F

    invoke-static {v2, v3, p2, p1}, LG32;->d(JFLXB;)J

    move-result-wide v6

    sget-object p2, LTC;->h:LD02;

    check-cast p1, LfC;

    invoke-virtual {p1, p2}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object p2

    iget v2, p0, LD32;->m:F

    check-cast p2, LcR;

    invoke-interface {p2, v2}, LcR;->f0(F)F

    move-result v9

    iget-object v4, p0, LD32;->i:Lh11;

    iget-object v5, p0, LD32;->j:LAS1;

    const/4 v8, 0x0

    invoke-static/range {v4 .. v9}, LG32;->c(Lh11;LAS1;JLFp;F)Lh11;

    move-result-object p2

    sget-object v2, LLj1;->y:LLj1;

    const/4 v3, 0x0

    invoke-static {p2, v3, v2}, LNP1;->c(Lh11;ZLkotlin/jvm/functions/Function1;)Lh11;

    move-result-object p2

    new-instance v2, LC32;

    const/4 v4, 0x0

    invoke-direct {v2, v1, v4}, LP32;-><init>(ILyF;)V

    sget-object v1, LS32;->a:LLp1;

    new-instance v1, LQ32;

    new-instance v5, LR32;

    invoke-direct {v5, v2}, LR32;-><init>(Lkotlin/jvm/functions/Function2;)V

    const/4 v2, 0x6

    invoke-direct {v1, v0, v4, v5, v2}, LQ32;-><init>(Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/ui/input/pointer/PointerInputEventHandler;I)V

    invoke-interface {p2, v1}, Lh11;->then(Lh11;)Lh11;

    move-result-object p2

    sget-object v1, LyV0;->b:LDn;

    const/4 v2, 0x1

    invoke-static {v2, v1}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v1

    iget-wide v4, p1, LfC;->T:J

    invoke-static {v4, v5}, Ljava/lang/Long;->hashCode(J)I

    move-result v4

    invoke-virtual {p1}, LfC;->l()Lsn1;

    move-result-object v5

    invoke-static {p1, p2}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object p2

    sget-object v6, LUB;->S8:LTB;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v6, LTB;->b:LQC;

    invoke-virtual {p1}, LfC;->c0()V

    iget-boolean v7, p1, LfC;->S:Z

    if-eqz v7, :cond_2

    invoke-virtual {p1, v6}, LfC;->k(Lte0;)V

    goto :goto_1

    :cond_2
    invoke-virtual {p1}, LfC;->m0()V

    :goto_1
    sget-object v6, LTB;->f:LAb;

    invoke-static {p1, v1, v6}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v1, LTB;->e:LAb;

    invoke-static {p1, v5, v1}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v1, LTB;->g:LAb;

    iget-boolean v5, p1, LfC;->S:Z

    if-nez v5, :cond_3

    invoke-virtual {p1}, LfC;->L()Ljava/lang/Object;

    move-result-object v5

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v5, v6}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_4

    :cond_3
    invoke-static {v4, p1, v4, v1}, LLz;->s(ILfC;ILAb;)V

    :cond_4
    sget-object v1, LTB;->d:LAb;

    invoke-static {p1, p2, v1}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    iget-object v1, p0, LD32;->n:LwB;

    invoke-virtual {v1, p1, p2}, LwB;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {p1, v2}, LfC;->p(Z)V

    return-object v0
.end method
