.class public final LS6;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic i:Lkotlin/jvm/functions/Function2;

.field public final synthetic j:Lkotlin/jvm/functions/Function2;

.field public final synthetic k:J

.field public final synthetic l:J

.field public final synthetic m:J

.field public final synthetic n:LwB;


# direct methods
.method public constructor <init>(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;JJJJLwB;)V
    .locals 0

    iput-object p1, p0, LS6;->i:Lkotlin/jvm/functions/Function2;

    iput-object p2, p0, LS6;->j:Lkotlin/jvm/functions/Function2;

    iput-wide p5, p0, LS6;->k:J

    iput-wide p7, p0, LS6;->l:J

    iput-wide p9, p0, LS6;->m:J

    iput-object p11, p0, LS6;->n:LwB;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    move-object v4, p1

    check-cast v4, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p1

    and-int/lit8 p1, p1, 0x3

    const/4 p2, 0x2

    if-ne p1, p2, :cond_1

    move-object p1, v4

    check-cast p1, LfC;

    invoke-virtual {p1}, LfC;->A()Z

    move-result p2

    if-nez p2, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, LfC;->R()V

    goto/16 :goto_5

    :cond_1
    :goto_0
    sget-object p1, Le11;->a:Le11;

    sget-object p2, Ld7;->e:Ltk1;

    invoke-static {p1, p2}, LH02;->G(Lh11;Lrk1;)Lh11;

    move-result-object p1

    sget-object p2, LLh;->c:LW81;

    sget-object v0, LyV0;->n:LBn;

    const/4 v6, 0x0

    invoke-static {p2, v0, v4, v6}, LYz;->a(LKh;Ll7;LXB;I)LaA;

    move-result-object p2

    invoke-static {v4}, Lrh0;->y(LXB;)I

    move-result v0

    move-object v7, v4

    check-cast v7, LfC;

    invoke-virtual {v7}, LfC;->l()Lsn1;

    move-result-object v1

    invoke-static {v4, p1}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object p1

    sget-object v2, LUB;->S8:LTB;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v8, LTB;->b:LQC;

    invoke-virtual {v7}, LfC;->c0()V

    iget-boolean v2, v7, LfC;->S:Z

    if-eqz v2, :cond_2

    invoke-virtual {v7, v8}, LfC;->k(Lte0;)V

    goto :goto_1

    :cond_2
    invoke-virtual {v7}, LfC;->m0()V

    :goto_1
    sget-object v9, LTB;->f:LAb;

    invoke-static {v4, p2, v9}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object p2, LTB;->e:LAb;

    invoke-static {v4, v1, p2}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v10, LTB;->g:LAb;

    iget-boolean v1, v7, LfC;->S:Z

    if-nez v1, :cond_3

    invoke-virtual {v7}, LfC;->L()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-static {v1, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    :cond_3
    invoke-static {v0, v7, v0, v10}, LLz;->s(ILfC;ILAb;)V

    :cond_4
    sget-object v11, LTB;->d:LAb;

    invoke-static {v4, p1, v11}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    const p1, -0x72bcbb1b

    invoke-virtual {v7, p1}, LfC;->Y(I)V

    invoke-virtual {v7, v6}, LfC;->p(Z)V

    const p1, -0x72bc94c7

    invoke-virtual {v7, p1}, LfC;->Y(I)V

    iget-object p1, p0, LS6;->i:Lkotlin/jvm/functions/Function2;

    if-nez p1, :cond_5

    goto :goto_2

    :cond_5
    sget v0, LDT;->c:I

    invoke-static {v4, v0}, Lsh2;->a(LXB;I)LF92;

    move-result-object v2

    new-instance v0, LR6;

    invoke-direct {v0, p1, v6}, LR6;-><init>(Lkotlin/jvm/functions/Function2;I)V

    const p1, 0x19e52984

    invoke-static {p1, v0, v4}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v3

    const/16 v5, 0x180

    iget-wide v0, p0, LS6;->k:J

    invoke-static/range {v0 .. v5}, Lrh0;->e(JLF92;Lkotlin/jvm/functions/Function2;LXB;I)V

    :goto_2
    invoke-virtual {v7, v6}, LfC;->p(Z)V

    const p1, -0x72bc32ef

    invoke-virtual {v7, p1}, LfC;->Y(I)V

    const/4 p1, 0x1

    iget-object v0, p0, LS6;->j:Lkotlin/jvm/functions/Function2;

    if-nez v0, :cond_6

    goto :goto_3

    :cond_6
    sget v1, LDT;->e:I

    invoke-static {v4, v1}, Lsh2;->a(LXB;I)LF92;

    move-result-object v2

    new-instance v1, LR6;

    invoke-direct {v1, v0, p1}, LR6;-><init>(Lkotlin/jvm/functions/Function2;I)V

    const v0, -0x2f7edefb

    invoke-static {v0, v1, v4}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v3

    const/16 v5, 0x180

    iget-wide v0, p0, LS6;->l:J

    invoke-static/range {v0 .. v5}, Lrh0;->e(JLF92;Lkotlin/jvm/functions/Function2;LXB;I)V

    :goto_3
    invoke-virtual {v7, v6}, LfC;->p(Z)V

    sget-object v0, LyV0;->p:LBn;

    new-instance v1, LVk0;

    invoke-direct {v1, v0}, LVk0;-><init>(LBn;)V

    sget-object v0, LyV0;->b:LDn;

    invoke-static {v6, v0}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v0

    invoke-static {v4}, Lrh0;->y(LXB;)I

    move-result v2

    invoke-virtual {v7}, LfC;->l()Lsn1;

    move-result-object v3

    invoke-static {v4, v1}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v1

    invoke-virtual {v7}, LfC;->c0()V

    iget-boolean v5, v7, LfC;->S:Z

    if-eqz v5, :cond_7

    invoke-virtual {v7, v8}, LfC;->k(Lte0;)V

    goto :goto_4

    :cond_7
    invoke-virtual {v7}, LfC;->m0()V

    :goto_4
    invoke-static {v4, v0, v9}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v4, v3, p2}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    iget-boolean p2, v7, LfC;->S:Z

    if-nez p2, :cond_8

    invoke-virtual {v7}, LfC;->L()Ljava/lang/Object;

    move-result-object p2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-static {p2, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_9

    :cond_8
    invoke-static {v2, v7, v2, v10}, LLz;->s(ILfC;ILAb;)V

    :cond_9
    invoke-static {v4, v1, v11}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget p2, LDT;->a:I

    const/16 p2, 0xa

    invoke-static {v4, p2}, Lsh2;->a(LXB;I)LF92;

    move-result-object v2

    const/4 v5, 0x0

    iget-wide v0, p0, LS6;->m:J

    iget-object v3, p0, LS6;->n:LwB;

    invoke-static/range {v0 .. v5}, Lrh0;->e(JLF92;Lkotlin/jvm/functions/Function2;LXB;I)V

    invoke-virtual {v7, p1}, LfC;->p(Z)V

    invoke-virtual {v7, p1}, LfC;->p(Z)V

    :goto_5
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
