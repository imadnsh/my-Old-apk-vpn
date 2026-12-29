.class public final LO72;
.super LEI0;
.source "SourceFile"

# interfaces
.implements LHe0;


# instance fields
.field public final synthetic i:Ld02;

.field public final synthetic j:J

.field public final synthetic k:LF92;

.field public final synthetic l:Lkotlin/jvm/functions/Function2;


# direct methods
.method public constructor <init>(LZd2;JLF92;Lkotlin/jvm/functions/Function2;)V
    .locals 0

    iput-object p1, p0, LO72;->i:Ld02;

    iput-wide p2, p0, LO72;->j:J

    iput-object p4, p0, LO72;->k:LF92;

    iput-object p5, p0, LO72;->l:Lkotlin/jvm/functions/Function2;

    const/4 p1, 0x3

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    check-cast p1, Lh11;

    check-cast p2, LXB;

    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    move-result p3

    and-int/lit8 v0, p3, 0x6

    if-nez v0, :cond_1

    move-object v0, p2

    check-cast v0, LfC;

    invoke-virtual {v0, p1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr p3, v0

    :cond_1
    and-int/lit8 p3, p3, 0x13

    const/16 v0, 0x12

    if-ne p3, v0, :cond_3

    move-object p3, p2

    check-cast p3, LfC;

    invoke-virtual {p3}, LfC;->A()Z

    move-result v0

    if-nez v0, :cond_2

    goto :goto_1

    :cond_2
    invoke-virtual {p3}, LfC;->R()V

    goto/16 :goto_3

    :cond_3
    :goto_1
    move-object v5, p2

    check-cast v5, LfC;

    iget-object p2, p0, LO72;->i:Ld02;

    invoke-virtual {v5, p2}, LfC;->f(Ljava/lang/Object;)Z

    move-result p3

    invoke-virtual {v5}, LfC;->L()Ljava/lang/Object;

    move-result-object v0

    if-nez p3, :cond_4

    sget-object p3, LWB;->a:LZ81;

    if-ne v0, p3, :cond_5

    :cond_4
    new-instance v0, LAH;

    const/4 p3, 0x1

    invoke-direct {v0, p2, p3}, LAH;-><init>(Ld02;I)V

    invoke-virtual {v5, v0}, LfC;->j0(Ljava/lang/Object;)V

    :cond_5
    check-cast v0, Lkotlin/jvm/functions/Function1;

    invoke-static {p1, v0}, LCg2;->W(Lh11;Lkotlin/jvm/functions/Function1;)Lh11;

    move-result-object p1

    sget-object p2, LyV0;->b:LDn;

    const/4 p3, 0x0

    invoke-static {p3, p2}, Lbq;->d(ZLp7;)LnX0;

    move-result-object p2

    iget-wide v0, v5, LfC;->T:J

    invoke-static {v0, v1}, Ljava/lang/Long;->hashCode(J)I

    move-result p3

    invoke-virtual {v5}, LfC;->l()Lsn1;

    move-result-object v0

    invoke-static {v5, p1}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object p1

    sget-object v1, LUB;->S8:LTB;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v1, LTB;->b:LQC;

    invoke-virtual {v5}, LfC;->c0()V

    iget-boolean v2, v5, LfC;->S:Z

    if-eqz v2, :cond_6

    invoke-virtual {v5, v1}, LfC;->k(Lte0;)V

    goto :goto_2

    :cond_6
    invoke-virtual {v5}, LfC;->m0()V

    :goto_2
    sget-object v1, LTB;->f:LAb;

    invoke-static {v5, p2, v1}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object p2, LTB;->e:LAb;

    invoke-static {v5, v0, p2}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object p2, LTB;->g:LAb;

    iget-boolean v0, v5, LfC;->S:Z

    if-nez v0, :cond_7

    invoke-virtual {v5}, LfC;->L()Ljava/lang/Object;

    move-result-object v0

    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_8

    :cond_7
    invoke-static {p3, v5, p3, p2}, LLz;->s(ILfC;ILAb;)V

    :cond_8
    sget-object p2, LTB;->d:LAb;

    invoke-static {v5, p1, p2}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    const/4 v6, 0x0

    iget-wide v1, p0, LO72;->j:J

    iget-object v3, p0, LO72;->k:LF92;

    iget-object v4, p0, LO72;->l:Lkotlin/jvm/functions/Function2;

    invoke-static/range {v1 .. v6}, LS72;->b(JLF92;Lkotlin/jvm/functions/Function2;LXB;I)V

    const/4 p1, 0x1

    invoke-virtual {v5, p1}, LfC;->p(Z)V

    :goto_3
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
