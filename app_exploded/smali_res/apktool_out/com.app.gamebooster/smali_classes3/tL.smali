.class public final LtL;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic i:LxM0;

.field public final synthetic j:LBx0;

.field public final synthetic k:Lgt;

.field public final synthetic l:Ljt;

.field public final synthetic m:Lkotlin/jvm/functions/Function1;

.field public final synthetic n:Let;

.field public final synthetic o:Ljava/lang/Long;

.field public final synthetic p:LbL;

.field public final synthetic q:LjP1;

.field public final synthetic r:LTK;


# direct methods
.method public constructor <init>(LxM0;LBx0;Lgt;Ljt;Lkotlin/jvm/functions/Function1;Let;Ljava/lang/Long;LbL;LjP1;LTK;)V
    .locals 0

    iput-object p1, p0, LtL;->i:LxM0;

    iput-object p2, p0, LtL;->j:LBx0;

    iput-object p3, p0, LtL;->k:Lgt;

    iput-object p4, p0, LtL;->l:Ljt;

    iput-object p5, p0, LtL;->m:Lkotlin/jvm/functions/Function1;

    iput-object p6, p0, LtL;->n:Let;

    iput-object p7, p0, LtL;->o:Ljava/lang/Long;

    iput-object p8, p0, LtL;->p:LbL;

    iput-object p9, p0, LtL;->q:LjP1;

    iput-object p10, p0, LtL;->r:LTK;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 25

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

    move-result v4

    if-nez v4, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v2}, LfC;->R()V

    goto/16 :goto_1

    :cond_1
    :goto_0
    sget-object v2, LqL;->j:LqL;

    const/4 v4, 0x0

    sget-object v5, Le11;->a:Le11;

    invoke-static {v5, v4, v2}, LNP1;->c(Lh11;ZLkotlin/jvm/functions/Function1;)Lh11;

    move-result-object v6

    sget-object v2, LXK;->a:LXK;

    new-instance v2, LpY;

    invoke-direct {v2, v3}, LpY;-><init>(I)V

    new-instance v3, LkM;

    invoke-direct {v3, v2}, LkM;-><init>(Lr90;)V

    move-object v14, v1

    check-cast v14, LfC;

    invoke-virtual {v14, v3}, LfC;->f(Ljava/lang/Object;)Z

    move-result v1

    iget-object v7, v0, LtL;->i:LxM0;

    invoke-virtual {v14, v7}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v1, v2

    invoke-virtual {v14}, LfC;->L()Ljava/lang/Object;

    move-result-object v2

    sget-object v4, LWB;->a:LZ81;

    if-nez v1, :cond_2

    if-ne v2, v4, :cond_3

    :cond_2
    sget-object v1, LwN;->l:LwN;

    new-instance v2, LsM0;

    invoke-direct {v2, v7, v1}, LsM0;-><init>(LxM0;LMW1;)V

    new-instance v1, LWK;

    invoke-direct {v1, v2}, LWK;-><init>(LsM0;)V

    const/high16 v2, 0x43c80000    # 400.0f

    const/4 v5, 0x5

    const/4 v8, 0x0

    invoke-static {v2, v5, v8}, LK8;->x0(FILjava/lang/Object;)LMY1;

    move-result-object v2

    sget v5, LKW1;->a:F

    new-instance v5, LGW1;

    invoke-direct {v5, v1, v3, v2}, LGW1;-><init>(LLW1;LkM;LMY1;)V

    invoke-virtual {v14, v5}, LfC;->j0(Ljava/lang/Object;)V

    move-object v2, v5

    :cond_3
    move-object v11, v2

    check-cast v11, LGW1;

    iget-object v1, v0, LtL;->j:LBx0;

    invoke-virtual {v14, v1}, LfC;->h(Ljava/lang/Object;)Z

    move-result v1

    iget-object v2, v0, LtL;->k:Lgt;

    invoke-virtual {v14, v2}, LfC;->h(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v1, v2

    iget-object v2, v0, LtL;->l:Ljt;

    invoke-virtual {v14, v2}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v1, v2

    iget-object v2, v0, LtL;->m:Lkotlin/jvm/functions/Function1;

    invoke-virtual {v14, v2}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v1, v2

    iget-object v2, v0, LtL;->n:Let;

    invoke-virtual {v14, v2}, LfC;->f(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v1, v3

    iget-object v3, v0, LtL;->o:Ljava/lang/Long;

    invoke-virtual {v14, v3}, LfC;->f(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v1, v3

    iget-object v3, v0, LtL;->p:LbL;

    invoke-virtual {v14, v3}, LfC;->h(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v1, v3

    iget-object v3, v0, LtL;->q:LjP1;

    invoke-virtual {v14, v3}, LfC;->f(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v1, v3

    iget-object v3, v0, LtL;->r:LTK;

    invoke-virtual {v14, v3}, LfC;->f(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v1, v3

    invoke-virtual {v14}, LfC;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v1, :cond_4

    if-ne v3, v4, :cond_5

    :cond_4
    new-instance v15, LsL;

    iget-object v1, v0, LtL;->j:LBx0;

    iget-object v3, v0, LtL;->k:Lgt;

    iget-object v4, v0, LtL;->l:Ljt;

    iget-object v5, v0, LtL;->m:Lkotlin/jvm/functions/Function1;

    iget-object v8, v0, LtL;->o:Ljava/lang/Long;

    iget-object v9, v0, LtL;->p:LbL;

    iget-object v10, v0, LtL;->q:LjP1;

    iget-object v12, v0, LtL;->r:LTK;

    move-object/from16 v16, v1

    move-object/from16 v20, v2

    move-object/from16 v17, v3

    move-object/from16 v18, v4

    move-object/from16 v19, v5

    move-object/from16 v21, v8

    move-object/from16 v22, v9

    move-object/from16 v23, v10

    move-object/from16 v24, v12

    invoke-direct/range {v15 .. v24}, LsL;-><init>(LBx0;Lgt;Ljt;Lkotlin/jvm/functions/Function1;Let;Ljava/lang/Long;LbL;LjP1;LTK;)V

    invoke-virtual {v14, v15}, LfC;->j0(Ljava/lang/Object;)V

    move-object v3, v15

    :cond_5
    move-object v13, v3

    check-cast v13, Lkotlin/jvm/functions/Function1;

    const/4 v15, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v12, 0x0

    invoke-static/range {v6 .. v15}, LGz0;->m(Lh11;LxM0;Lrk1;LIh;Ln7;La90;ZLkotlin/jvm/functions/Function1;LXB;I)V

    :goto_1
    sget-object v1, LTi2;->a:LTi2;

    return-object v1
.end method
