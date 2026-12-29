.class public final LE32;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic i:Lh11;

.field public final synthetic j:LAS1;

.field public final synthetic k:J

.field public final synthetic l:F

.field public final synthetic m:Ls31;

.field public final synthetic n:Z

.field public final synthetic o:Lte0;

.field public final synthetic p:F

.field public final synthetic q:LwB;


# direct methods
.method public constructor <init>(Lh11;LAS1;JFLs31;ZLte0;FLwB;)V
    .locals 0

    iput-object p1, p0, LE32;->i:Lh11;

    iput-object p2, p0, LE32;->j:LAS1;

    iput-wide p3, p0, LE32;->k:J

    iput p5, p0, LE32;->l:F

    iput-object p6, p0, LE32;->m:Ls31;

    iput-boolean p7, p0, LE32;->n:Z

    iput-object p8, p0, LE32;->o:Lte0;

    iput p9, p0, LE32;->p:F

    iput-object p10, p0, LE32;->q:LwB;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    check-cast v1, LXB;

    move-object/from16 v2, p2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    and-int/lit8 v2, v2, 0x3

    const/4 v3, 0x2

    if-ne v2, v3, :cond_1

    move-object v2, v1

    check-cast v2, LfC;

    invoke-virtual {v2}, LfC;->A()Z

    move-result v3

    if-nez v3, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v2}, LfC;->R()V

    goto/16 :goto_2

    :cond_1
    :goto_0
    sget-object v2, LTx0;->a:LD02;

    sget-object v2, Lx01;->a:Lx01;

    iget-object v3, v0, LE32;->i:Lh11;

    invoke-interface {v3, v2}, Lh11;->then(Lh11;)Lh11;

    move-result-object v4

    iget-wide v2, v0, LE32;->k:J

    iget v5, v0, LE32;->l:F

    invoke-static {v2, v3, v5, v1}, LG32;->d(JFLXB;)J

    move-result-wide v6

    sget-object v2, LTC;->h:LD02;

    check-cast v1, LfC;

    invoke-virtual {v1, v2}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v2

    iget v3, v0, LE32;->p:F

    check-cast v2, LcR;

    invoke-interface {v2, v3}, LcR;->f0(F)F

    move-result v9

    iget-object v5, v0, LE32;->j:LAS1;

    const/4 v8, 0x0

    invoke-static/range {v4 .. v9}, LG32;->c(Lh11;LAS1;JLFp;F)Lh11;

    move-result-object v10

    const/4 v2, 0x0

    const/4 v3, 0x7

    const/4 v4, 0x0

    invoke-static {v2, v1, v4, v3}, LjJ1;->a(FLXB;II)LHu0;

    move-result-object v12

    iget-object v15, v0, LE32;->o:Lte0;

    const/16 v16, 0x18

    iget-object v11, v0, LE32;->m:Ls31;

    iget-boolean v13, v0, LE32;->n:Z

    const/4 v14, 0x0

    invoke-static/range {v10 .. v16}, Ls81;->p(Lh11;Ls31;LHu0;ZLqJ1;Lte0;I)Lh11;

    move-result-object v2

    sget-object v3, LyV0;->b:LDn;

    const/4 v5, 0x1

    invoke-static {v5, v3}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v3

    iget-wide v6, v1, LfC;->T:J

    invoke-static {v6, v7}, Ljava/lang/Long;->hashCode(J)I

    move-result v6

    invoke-virtual {v1}, LfC;->l()Lsn1;

    move-result-object v7

    invoke-static {v1, v2}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v2

    sget-object v8, LUB;->S8:LTB;

    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v8, LTB;->b:LQC;

    invoke-virtual {v1}, LfC;->c0()V

    iget-boolean v9, v1, LfC;->S:Z

    if-eqz v9, :cond_2

    invoke-virtual {v1, v8}, LfC;->k(Lte0;)V

    goto :goto_1

    :cond_2
    invoke-virtual {v1}, LfC;->m0()V

    :goto_1
    sget-object v8, LTB;->f:LAb;

    invoke-static {v1, v3, v8}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v3, LTB;->e:LAb;

    invoke-static {v1, v7, v3}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v3, LTB;->g:LAb;

    iget-boolean v7, v1, LfC;->S:Z

    if-nez v7, :cond_3

    invoke-virtual {v1}, LfC;->L()Ljava/lang/Object;

    move-result-object v7

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-static {v7, v8}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_4

    :cond_3
    invoke-static {v6, v1, v6, v3}, LLz;->s(ILfC;ILAb;)V

    :cond_4
    sget-object v3, LTB;->d:LAb;

    invoke-static {v1, v2, v3}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    iget-object v3, v0, LE32;->q:LwB;

    invoke-virtual {v3, v1, v2}, LwB;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v1, v5}, LfC;->p(Z)V

    :goto_2
    sget-object v1, LTi2;->a:LTi2;

    return-object v1
.end method
