.class public final LzH;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:Ljava/lang/Object;

.field public final synthetic k:Ljava/lang/Object;

.field public final synthetic l:Ljava/lang/Object;

.field public final synthetic m:Ljava/lang/Object;

.field public final synthetic n:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Ljava/lang/Object;Lh11;Llf2;Ljava/lang/String;LwB;I)V
    .locals 0

    const/4 p6, 0x0

    iput p6, p0, LzH;->i:I

    .line 1
    iput-object p1, p0, LzH;->j:Ljava/lang/Object;

    iput-object p2, p0, LzH;->k:Ljava/lang/Object;

    iput-object p3, p0, LzH;->l:Ljava/lang/Object;

    iput-object p4, p0, LzH;->m:Ljava/lang/Object;

    iput-object p5, p0, LzH;->n:Ljava/lang/Object;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method

.method public constructor <init>(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;LTK;LF92;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LzH;->i:I

    .line 2
    iput-object p1, p0, LzH;->j:Ljava/lang/Object;

    iput-object p2, p0, LzH;->k:Ljava/lang/Object;

    iput-object p3, p0, LzH;->l:Ljava/lang/Object;

    iput-object p4, p0, LzH;->m:Ljava/lang/Object;

    iput-object p5, p0, LzH;->n:Ljava/lang/Object;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

    move-object/from16 v0, p0

    iget v1, v0, LzH;->i:I

    packed-switch v1, :pswitch_data_0

    move-object/from16 v6, p1

    check-cast v6, LXB;

    move-object/from16 v1, p2

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    move-result v1

    and-int/lit8 v1, v1, 0x3

    const/4 v2, 0x2

    if-ne v1, v2, :cond_1

    move-object v1, v6

    check-cast v1, LfC;

    invoke-virtual {v1}, LfC;->A()Z

    move-result v2

    if-nez v2, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v1}, LfC;->R()V

    goto/16 :goto_a

    :cond_1
    :goto_0
    sget-object v1, Le11;->a:Le11;

    const/high16 v2, 0x3f800000    # 1.0f

    invoke-static {v1, v2}, Landroidx/compose/foundation/layout/b;->d(Lh11;F)Lh11;

    move-result-object v3

    iget-object v4, v0, LzH;->j:Ljava/lang/Object;

    check-cast v4, Lkotlin/jvm/functions/Function2;

    iget-object v5, v0, LzH;->k:Ljava/lang/Object;

    check-cast v5, Lkotlin/jvm/functions/Function2;

    iget-object v7, v0, LzH;->l:Ljava/lang/Object;

    check-cast v7, Lkotlin/jvm/functions/Function2;

    iget-object v8, v0, LzH;->m:Ljava/lang/Object;

    check-cast v8, LTK;

    iget-object v9, v0, LzH;->n:Ljava/lang/Object;

    check-cast v9, LF92;

    sget-object v10, LLh;->c:LW81;

    sget-object v11, LyV0;->n:LBn;

    const/4 v12, 0x0

    invoke-static {v10, v11, v6, v12}, LYz;->a(LKh;Ll7;LXB;I)LaA;

    move-result-object v10

    invoke-static {v6}, Lrh0;->y(LXB;)I

    move-result v11

    move-object v13, v6

    check-cast v13, LfC;

    invoke-virtual {v13}, LfC;->l()Lsn1;

    move-result-object v14

    invoke-static {v6, v3}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v3

    sget-object v15, LUB;->S8:LTB;

    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v15, LTB;->b:LQC;

    invoke-virtual {v13}, LfC;->c0()V

    iget-boolean v12, v13, LfC;->S:Z

    if-eqz v12, :cond_2

    invoke-virtual {v13, v15}, LfC;->k(Lte0;)V

    goto :goto_1

    :cond_2
    invoke-virtual {v13}, LfC;->m0()V

    :goto_1
    sget-object v12, LTB;->f:LAb;

    invoke-static {v6, v10, v12}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v10, LTB;->e:LAb;

    invoke-static {v6, v14, v10}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v14, LTB;->g:LAb;

    iget-boolean v2, v13, LfC;->S:Z

    if-nez v2, :cond_3

    invoke-virtual {v13}, LfC;->L()Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v16, v7

    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-static {v2, v7}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_4

    goto :goto_2

    :cond_3
    move-object/from16 v16, v7

    :goto_2
    invoke-static {v11, v13, v11, v14}, LLz;->s(ILfC;ILAb;)V

    :cond_4
    sget-object v2, LTB;->d:LAb;

    invoke-static {v6, v3, v2}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    if-eqz v4, :cond_5

    if-eqz v5, :cond_5

    sget-object v3, LLh;->f:LHh;

    :goto_3
    const/high16 v7, 0x3f800000    # 1.0f

    goto :goto_4

    :cond_5
    if-eqz v4, :cond_6

    sget-object v3, LLh;->a:LV81;

    goto :goto_3

    :cond_6
    sget-object v3, LLh;->b:LU81;

    goto :goto_3

    :goto_4
    invoke-static {v1, v7}, Landroidx/compose/foundation/layout/b;->d(Lh11;F)Lh11;

    move-result-object v1

    sget-object v7, LyV0;->l:LCn;

    const/16 v11, 0x30

    invoke-static {v3, v7, v6, v11}, LiK1;->a(LIh;Ln7;LXB;I)LjK1;

    move-result-object v3

    invoke-static {v6}, Lrh0;->y(LXB;)I

    move-result v7

    invoke-virtual {v13}, LfC;->l()Lsn1;

    move-result-object v11

    invoke-static {v6, v1}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v1

    invoke-virtual {v13}, LfC;->c0()V

    iget-boolean v0, v13, LfC;->S:Z

    if-eqz v0, :cond_7

    invoke-virtual {v13, v15}, LfC;->k(Lte0;)V

    goto :goto_5

    :cond_7
    invoke-virtual {v13}, LfC;->m0()V

    :goto_5
    invoke-static {v6, v3, v12}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v6, v11, v10}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    iget-boolean v0, v13, LfC;->S:Z

    if-nez v0, :cond_8

    invoke-virtual {v13}, LfC;->L()Ljava/lang/Object;

    move-result-object v0

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-static {v0, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_9

    :cond_8
    invoke-static {v7, v13, v7, v14}, LLz;->s(ILfC;ILAb;)V

    :cond_9
    invoke-static {v6, v1, v2}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    const v0, -0x4cbb5268

    invoke-virtual {v13, v0}, LfC;->Y(I)V

    if-eqz v4, :cond_a

    new-instance v0, LR6;

    const/4 v1, 0x2

    invoke-direct {v0, v4, v1}, LR6;-><init>(Lkotlin/jvm/functions/Function2;I)V

    const v1, -0x39576ef8

    invoke-static {v1, v0, v6}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v0

    const/16 v1, 0x30

    invoke-static {v9, v0, v6, v1}, LV82;->a(LF92;LwB;LXB;I)V

    :cond_a
    const/4 v0, 0x0

    invoke-virtual {v13, v0}, LfC;->p(Z)V

    const v1, -0x4cbb32dc

    invoke-virtual {v13, v1}, LfC;->Y(I)V

    if-nez v5, :cond_b

    goto :goto_6

    :cond_b
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-interface {v5, v6, v1}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :goto_6
    invoke-virtual {v13, v0}, LfC;->p(Z)V

    const/4 v0, 0x1

    invoke-virtual {v13, v0}, LfC;->p(Z)V

    const v1, 0x76eb6036

    invoke-virtual {v13, v1}, LfC;->Y(I)V

    if-nez v16, :cond_d

    if-nez v4, :cond_d

    if-eqz v5, :cond_c

    goto :goto_8

    :cond_c
    :goto_7
    const/4 v1, 0x0

    goto :goto_9

    :cond_d
    :goto_8
    iget-wide v4, v8, LTK;->x:J

    const/4 v7, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    invoke-static/range {v2 .. v7}, LHP;->c(Lh11;FJLXB;I)V

    goto :goto_7

    :goto_9
    invoke-virtual {v13, v1}, LfC;->p(Z)V

    invoke-virtual {v13, v0}, LfC;->p(Z)V

    :goto_a
    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_0
    move-object/from16 v6, p1

    check-cast v6, LXB;

    move-object/from16 v0, p2

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    move-object/from16 v0, p0

    iget-object v1, v0, LzH;->k:Ljava/lang/Object;

    move-object v2, v1

    check-cast v2, Lh11;

    iget-object v1, v0, LzH;->l:Ljava/lang/Object;

    move-object v3, v1

    check-cast v3, Llf2;

    iget-object v1, v0, LzH;->m:Ljava/lang/Object;

    move-object v4, v1

    check-cast v4, Ljava/lang/String;

    iget-object v1, v0, LzH;->n:Ljava/lang/Object;

    move-object v5, v1

    check-cast v5, LwB;

    const/16 v1, 0x6181

    invoke-static {v1}, LCg2;->r0(I)I

    move-result v7

    iget-object v1, v0, LzH;->j:Ljava/lang/Object;

    invoke-static/range {v1 .. v7}, LC90;->c(Ljava/lang/Object;Lh11;Llf2;Ljava/lang/String;LwB;LXB;I)V

    sget-object v1, LTi2;->a:LTi2;

    return-object v1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
