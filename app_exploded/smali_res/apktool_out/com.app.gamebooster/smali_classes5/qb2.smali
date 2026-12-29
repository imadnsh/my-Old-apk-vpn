.class public final Lqb2;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:Lxb2;

.field public final synthetic k:I

.field public final synthetic l:J


# direct methods
.method public constructor <init>(ILxb2;IJ)V
    .locals 0

    iput p1, p0, Lqb2;->i:I

    iput-object p2, p0, Lqb2;->j:Lxb2;

    iput p3, p0, Lqb2;->k:I

    iput-wide p4, p0, Lqb2;->l:J

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 24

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
    iget-object v2, v0, Lqb2;->j:Lxb2;

    invoke-interface {v2}, Lxb2;->g()Z

    move-result v2

    iget v3, v0, Lqb2;->i:I

    iget v4, v0, Lqb2;->k:I

    invoke-static {v3, v2, v4, v1}, Lvb2;->s(IZILXB;)Ljava/lang/String;

    move-result-object v2

    sget-object v3, LyV0;->f:LDn;

    const/4 v5, 0x0

    invoke-static {v5, v3}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v3

    invoke-static {v1}, Lrh0;->y(LXB;)I

    move-result v6

    move-object v7, v1

    check-cast v7, LfC;

    invoke-virtual {v7}, LfC;->l()Lsn1;

    move-result-object v8

    sget-object v9, Le11;->a:Le11;

    invoke-static {v1, v9}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v10

    sget-object v11, LUB;->S8:LTB;

    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v11, LTB;->b:LQC;

    invoke-virtual {v7}, LfC;->c0()V

    iget-boolean v12, v7, LfC;->S:Z

    if-eqz v12, :cond_2

    invoke-virtual {v7, v11}, LfC;->k(Lte0;)V

    goto :goto_1

    :cond_2
    invoke-virtual {v7}, LfC;->m0()V

    :goto_1
    sget-object v11, LTB;->f:LAb;

    invoke-static {v1, v3, v11}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v3, LTB;->e:LAb;

    invoke-static {v1, v8, v3}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v3, LTB;->g:LAb;

    iget-boolean v8, v7, LfC;->S:Z

    if-nez v8, :cond_3

    invoke-virtual {v7}, LfC;->L()Ljava/lang/Object;

    move-result-object v8

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    invoke-static {v8, v11}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_4

    :cond_3
    invoke-static {v6, v7, v6, v3}, LLz;->s(ILfC;ILAb;)V

    :cond_4
    sget-object v3, LTB;->d:LAb;

    invoke-static {v1, v10, v3}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-virtual {v7, v2}, LfC;->f(Ljava/lang/Object;)Z

    move-result v3

    invoke-virtual {v7}, LfC;->L()Ljava/lang/Object;

    move-result-object v6

    if-nez v3, :cond_5

    sget-object v3, LWB;->a:LZ81;

    if-ne v6, v3, :cond_6

    :cond_5
    new-instance v6, La7;

    const/16 v3, 0xc

    invoke-direct {v6, v2, v3}, La7;-><init>(Ljava/lang/String;I)V

    invoke-virtual {v7, v6}, LfC;->j0(Ljava/lang/Object;)V

    :cond_6
    check-cast v6, Lkotlin/jvm/functions/Function1;

    invoke-static {v9, v5, v6}, LNP1;->c(Lh11;ZLkotlin/jvm/functions/Function1;)Lh11;

    move-result-object v2

    const/4 v3, 0x6

    invoke-static {v4, v3}, Lft;->a(II)Ljava/lang/String;

    move-result-object v3

    const/16 v21, 0x0

    const v22, 0x1fff8

    move-object/from16 v19, v1

    move-object v1, v3

    iget-wide v3, v0, Lqb2;->l:J

    const-wide/16 v5, 0x0

    move-object v8, v7

    const/4 v7, 0x0

    move-object v10, v8

    const-wide/16 v8, 0x0

    move-object v11, v10

    const/4 v10, 0x0

    move-object v12, v11

    const/4 v11, 0x0

    move-object v14, v12

    const-wide/16 v12, 0x0

    move-object v15, v14

    const/4 v14, 0x0

    move-object/from16 v16, v15

    const/4 v15, 0x0

    move-object/from16 v17, v16

    const/16 v16, 0x0

    move-object/from16 v18, v17

    const/16 v17, 0x0

    move-object/from16 v20, v18

    const/16 v18, 0x0

    move-object/from16 v23, v20

    const/16 v20, 0x0

    move-object/from16 v0, v23

    invoke-static/range {v1 .. v22}, LV82;->b(Ljava/lang/String;Lh11;JJLIb0;JLv72;LJ62;JIZIILF92;LXB;III)V

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, LfC;->p(Z)V

    :goto_2
    sget-object v0, LTi2;->a:LTi2;

    return-object v0
.end method
