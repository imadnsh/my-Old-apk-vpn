.class public final LyL;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:J

.field public final synthetic k:LTK;

.field public final synthetic l:Lkotlin/jvm/functions/Function1;

.field public final synthetic m:LjP1;

.field public final synthetic n:Ljava/lang/Object;

.field public final synthetic o:Ljava/lang/Object;

.field public final synthetic p:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lgt;JLBx0;LTK;Lh11;Lkotlin/jvm/functions/Function1;LjP1;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LyL;->i:I

    .line 1
    iput-object p1, p0, LyL;->n:Ljava/lang/Object;

    iput-wide p2, p0, LyL;->j:J

    iput-object p4, p0, LyL;->o:Ljava/lang/Object;

    iput-object p5, p0, LyL;->k:LTK;

    iput-object p6, p0, LyL;->p:Ljava/lang/Object;

    iput-object p7, p0, LyL;->l:Lkotlin/jvm/functions/Function1;

    iput-object p8, p0, LyL;->m:LjP1;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method

.method public constructor <init>(Ljt;Lkotlin/jvm/functions/Function1;JLjava/lang/Long;LbL;LjP1;LTK;I)V
    .locals 0

    const/4 p9, 0x0

    iput p9, p0, LyL;->i:I

    .line 2
    iput-object p1, p0, LyL;->n:Ljava/lang/Object;

    iput-object p2, p0, LyL;->l:Lkotlin/jvm/functions/Function1;

    iput-wide p3, p0, LyL;->j:J

    iput-object p5, p0, LyL;->o:Ljava/lang/Object;

    iput-object p6, p0, LyL;->p:Ljava/lang/Object;

    iput-object p7, p0, LyL;->m:LjP1;

    iput-object p8, p0, LyL;->k:LTK;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 25

    move-object/from16 v0, p0

    iget v1, v0, LyL;->i:I

    packed-switch v1, :pswitch_data_0

    move-object/from16 v1, p1

    check-cast v1, LXB;

    move-object/from16 v2, p2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    iget-object v3, v0, LyL;->o:Ljava/lang/Object;

    check-cast v3, LBx0;

    iget-object v4, v0, LyL;->n:Ljava/lang/Object;

    check-cast v4, Lgt;

    and-int/lit8 v2, v2, 0x3

    const/4 v5, 0x2

    if-ne v2, v5, :cond_1

    move-object v2, v1

    check-cast v2, LfC;

    invoke-virtual {v2}, LfC;->A()Z

    move-result v6

    if-nez v6, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v2}, LfC;->R()V

    goto/16 :goto_3

    :cond_1
    :goto_0
    invoke-virtual {v4}, Lgt;->b()Let;

    move-result-object v2

    move-object v6, v4

    check-cast v6, Lht;

    iget v7, v2, Let;->a:I

    iget v2, v2, Let;->b:I

    const/4 v8, 0x1

    invoke-static {v7, v2, v8}, Ljava/time/LocalDate;->of(III)Ljava/time/LocalDate;

    move-result-object v2

    invoke-virtual {v6, v2}, Lht;->d(Ljava/time/LocalDate;)Ljt;

    move-result-object v2

    iget v13, v2, Ljt;->a:I

    iget-wide v6, v0, LyL;->j:J

    invoke-virtual {v4, v6, v7}, Lgt;->a(J)Ljt;

    move-result-object v2

    iget v12, v2, Ljt;->a:I

    iget v2, v3, Lzx0;->a:I

    sub-int v2, v12, v2

    add-int/lit8 v2, v2, -0x3

    const/4 v4, 0x0

    invoke-static {v4, v2}, Ljava/lang/Math;->max(II)I

    move-result v2

    invoke-static {v2, v1, v5}, LKK0;->a(ILXB;I)LHK0;

    move-result-object v8

    iget-object v2, v0, LyL;->k:LTK;

    iget-wide v5, v2, LTK;->a:J

    check-cast v1, LfC;

    invoke-virtual {v1}, LfC;->L()Ljava/lang/Object;

    move-result-object v7

    sget-object v9, LWB;->a:LZ81;

    if-ne v7, v9, :cond_2

    invoke-static {v1}, LGz0;->H(LXB;)LSG;

    move-result-object v7

    new-instance v10, LUC;

    invoke-direct {v10, v7}, LUC;-><init>(LSG;)V

    invoke-virtual {v1, v10}, LfC;->j0(Ljava/lang/Object;)V

    move-object v7, v10

    :cond_2
    check-cast v7, LUC;

    iget-object v7, v7, LUC;->a:LSG;

    const v10, 0x7f130161

    invoke-static {v1, v10}, LK8;->N(LXB;I)Ljava/lang/String;

    move-result-object v10

    const v11, 0x7f130162

    invoke-static {v1, v11}, LK8;->N(LXB;I)Ljava/lang/String;

    move-result-object v11

    new-instance v17, LFi0;

    invoke-direct/range {v17 .. v17}, Ljava/lang/Object;-><init>()V

    iget-object v14, v0, LyL;->p:Ljava/lang/Object;

    check-cast v14, Lh11;

    sget-object v15, LeM;->d:Lcl0;

    invoke-static {v14, v5, v6, v15}, LGz0;->z(Lh11;JLAS1;)Lh11;

    move-result-object v5

    sget-object v6, LqL;->o:LqL;

    invoke-static {v5, v4, v6}, LNP1;->c(Lh11;ZLkotlin/jvm/functions/Function1;)Lh11;

    move-result-object v4

    sget-object v19, LLh;->e:LHh;

    sget v5, LNL;->g:F

    invoke-static {v5}, LLh;->g(F)LJh;

    move-result-object v18

    invoke-virtual {v1, v3}, LfC;->h(Ljava/lang/Object;)Z

    move-result v3

    invoke-virtual {v1, v8}, LfC;->f(Ljava/lang/Object;)Z

    move-result v5

    or-int/2addr v3, v5

    invoke-virtual {v1, v7}, LfC;->h(Ljava/lang/Object;)Z

    move-result v5

    or-int/2addr v3, v5

    invoke-virtual {v1, v10}, LfC;->f(Ljava/lang/Object;)Z

    move-result v5

    or-int/2addr v3, v5

    invoke-virtual {v1, v11}, LfC;->f(Ljava/lang/Object;)Z

    move-result v5

    or-int/2addr v3, v5

    invoke-virtual {v1, v12}, LfC;->d(I)Z

    move-result v5

    or-int/2addr v3, v5

    invoke-virtual {v1, v13}, LfC;->d(I)Z

    move-result v5

    or-int/2addr v3, v5

    iget-object v5, v0, LyL;->l:Lkotlin/jvm/functions/Function1;

    invoke-virtual {v1, v5}, LfC;->f(Ljava/lang/Object;)Z

    move-result v5

    or-int/2addr v3, v5

    iget-object v5, v0, LyL;->m:LjP1;

    invoke-virtual {v1, v5}, LfC;->f(Ljava/lang/Object;)Z

    move-result v5

    or-int/2addr v3, v5

    invoke-virtual {v1, v2}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v2, v3

    iget-object v3, v0, LyL;->o:Ljava/lang/Object;

    check-cast v3, LBx0;

    invoke-virtual {v1}, LfC;->L()Ljava/lang/Object;

    move-result-object v5

    if-nez v2, :cond_4

    if-ne v5, v9, :cond_3

    goto :goto_1

    :cond_3
    move-object/from16 v16, v8

    goto :goto_2

    :cond_4
    :goto_1
    new-instance v6, LHL;

    iget-object v14, v0, LyL;->l:Lkotlin/jvm/functions/Function1;

    iget-object v15, v0, LyL;->m:LjP1;

    iget-object v2, v0, LyL;->k:LTK;

    move-object/from16 v16, v2

    move-object v9, v7

    move-object v7, v3

    invoke-direct/range {v6 .. v16}, LHL;-><init>(LBx0;LHK0;LSG;Ljava/lang/String;Ljava/lang/String;IILkotlin/jvm/functions/Function1;LjP1;LTK;)V

    move-object/from16 v16, v8

    invoke-virtual {v1, v6}, LfC;->j0(Ljava/lang/Object;)V

    move-object v5, v6

    :goto_2
    move-object/from16 v22, v5

    check-cast v22, Lkotlin/jvm/functions/Function1;

    const/high16 v24, 0x1b0000

    move-object/from16 v14, v17

    const/16 v17, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    move-object/from16 v23, v1

    move-object v15, v4

    invoke-static/range {v14 .. v24}, LQF0;->c(LFi0;Lh11;LHK0;Lrk1;LKh;LIh;La90;ZLkotlin/jvm/functions/Function1;LXB;I)V

    :goto_3
    sget-object v1, LTi2;->a:LTi2;

    return-object v1

    :pswitch_0
    move-object/from16 v10, p1

    check-cast v10, LXB;

    move-object/from16 v1, p2

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    iget-object v1, v0, LyL;->n:Ljava/lang/Object;

    move-object v2, v1

    check-cast v2, Ljt;

    iget-object v1, v0, LyL;->o:Ljava/lang/Object;

    move-object v6, v1

    check-cast v6, Ljava/lang/Long;

    iget-object v1, v0, LyL;->p:Ljava/lang/Object;

    move-object v7, v1

    check-cast v7, LbL;

    const v1, 0x36001

    invoke-static {v1}, LCg2;->r0(I)I

    move-result v11

    iget-object v3, v0, LyL;->l:Lkotlin/jvm/functions/Function1;

    iget-wide v4, v0, LyL;->j:J

    iget-object v8, v0, LyL;->m:LjP1;

    iget-object v9, v0, LyL;->k:LTK;

    invoke-static/range {v2 .. v11}, LNL;->g(Ljt;Lkotlin/jvm/functions/Function1;JLjava/lang/Long;LbL;LjP1;LTK;LXB;I)V

    sget-object v1, LTi2;->a:LTi2;

    return-object v1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
