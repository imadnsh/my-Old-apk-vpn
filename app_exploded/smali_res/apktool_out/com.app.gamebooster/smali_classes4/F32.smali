.class public final LF32;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic i:Lh11;

.field public final synthetic j:LAS1;

.field public final synthetic k:J

.field public final synthetic l:F

.field public final synthetic m:LFp;

.field public final synthetic n:Z

.field public final synthetic o:Z

.field public final synthetic p:Lte0;

.field public final synthetic q:F

.field public final synthetic r:LwB;


# direct methods
.method public constructor <init>(Lh11;LAS1;JFLFp;ZZLte0;FLwB;)V
    .locals 0

    iput-object p1, p0, LF32;->i:Lh11;

    iput-object p2, p0, LF32;->j:LAS1;

    iput-wide p3, p0, LF32;->k:J

    iput p5, p0, LF32;->l:F

    iput-object p6, p0, LF32;->m:LFp;

    iput-boolean p7, p0, LF32;->n:Z

    iput-boolean p8, p0, LF32;->o:Z

    iput-object p9, p0, LF32;->p:Lte0;

    iput p10, p0, LF32;->q:F

    iput-object p11, p0, LF32;->r:LwB;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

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

    goto/16 :goto_2

    :cond_1
    :goto_0
    sget-object p2, LTx0;->a:LD02;

    sget-object p2, Lx01;->a:Lx01;

    iget-object v0, p0, LF32;->i:Lh11;

    invoke-interface {v0, p2}, Lh11;->then(Lh11;)Lh11;

    move-result-object v1

    iget-wide v2, p0, LF32;->k:J

    iget p2, p0, LF32;->l:F

    invoke-static {v2, v3, p2, p1}, LG32;->d(JFLXB;)J

    move-result-wide v3

    sget-object p2, LTC;->h:LD02;

    check-cast p1, LfC;

    invoke-virtual {p1, p2}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object p2

    iget v0, p0, LF32;->q:F

    check-cast p2, LcR;

    invoke-interface {p2, v0}, LcR;->f0(F)F

    move-result v6

    iget-object v2, p0, LF32;->j:LAS1;

    iget-object v5, p0, LF32;->m:LFp;

    invoke-static/range {v1 .. v6}, LG32;->c(Lh11;LAS1;JLFp;F)Lh11;

    move-result-object p2

    const/4 v0, 0x0

    const/4 v1, 0x7

    const/4 v2, 0x0

    invoke-static {v0, p1, v2, v1}, LjJ1;->a(FLXB;II)LHu0;

    move-result-object v0

    iget-boolean v1, p0, LF32;->o:Z

    iget-object v3, p0, LF32;->p:Lte0;

    iget-boolean v4, p0, LF32;->n:Z

    invoke-static {p2, v4, v0, v1, v3}, LGz0;->X(Lh11;ZLHu0;ZLte0;)Lh11;

    move-result-object p2

    sget-object v0, LyV0;->b:LDn;

    const/4 v1, 0x1

    invoke-static {v1, v0}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v0

    iget-wide v3, p1, LfC;->T:J

    invoke-static {v3, v4}, Ljava/lang/Long;->hashCode(J)I

    move-result v3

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

    sget-object v0, LTB;->g:LAb;

    iget-boolean v4, p1, LfC;->S:Z

    if-nez v4, :cond_3

    invoke-virtual {p1}, LfC;->L()Ljava/lang/Object;

    move-result-object v4

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v4, v5}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_4

    :cond_3
    invoke-static {v3, p1, v3, v0}, LLz;->s(ILfC;ILAb;)V

    :cond_4
    sget-object v0, LTB;->d:LAb;

    invoke-static {p1, p2, v0}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    iget-object v0, p0, LF32;->r:LwB;

    invoke-virtual {v0, p1, p2}, LwB;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {p1, v1}, LfC;->p(Z)V

    :goto_2
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
