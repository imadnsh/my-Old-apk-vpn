.class public final synthetic Lcn;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;

.field public final synthetic e:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;LGe0;II)V
    .locals 0

    .line 2
    iput p6, p0, Lcn;->a:I

    iput-object p1, p0, Lcn;->b:Ljava/lang/Object;

    iput-object p2, p0, Lcn;->c:Ljava/lang/Object;

    iput-object p3, p0, Lcn;->d:Ljava/lang/Object;

    iput-object p4, p0, Lcn;->e:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 3
    iput p5, p0, Lcn;->a:I

    iput-object p1, p0, Lcn;->b:Ljava/lang/Object;

    iput-object p2, p0, Lcn;->c:Ljava/lang/Object;

    iput-object p3, p0, Lcn;->d:Ljava/lang/Object;

    iput-object p4, p0, Lcn;->e:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lte0;Lh11;LSL0;LGL0;I)V
    .locals 0

    .line 1
    const/4 p5, 0x2

    iput p5, p0, Lcn;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcn;->c:Ljava/lang/Object;

    iput-object p2, p0, Lcn;->b:Ljava/lang/Object;

    iput-object p3, p0, Lcn;->d:Ljava/lang/Object;

    iput-object p4, p0, Lcn;->e:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 21

    move-object/from16 v0, p0

    iget v1, v0, Lcn;->a:I

    sget-object v2, LTi2;->a:LTi2;

    iget-object v3, v0, Lcn;->e:Ljava/lang/Object;

    iget-object v4, v0, Lcn;->d:Ljava/lang/Object;

    iget-object v5, v0, Lcn;->c:Ljava/lang/Object;

    iget-object v6, v0, Lcn;->b:Ljava/lang/Object;

    const/4 v7, 0x1

    packed-switch v1, :pswitch_data_0

    check-cast v6, Lcom/facebook/react/runtime/ReactHostImpl;

    check-cast v5, Ljava/lang/String;

    check-cast v4, Ljava/lang/String;

    check-cast v3, Ljava/lang/String;

    move-object/from16 v1, p1

    check-cast v1, Lr62;

    move-object/from16 v2, p2

    check-cast v2, Ljava/lang/String;

    sget-object v7, Lcom/facebook/react/runtime/ReactHostImpl;->A:Ljava/util/concurrent/atomic/AtomicInteger;

    const-string v7, "task"

    invoke-static {v1, v7}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v7, "stage"

    invoke-static {v2, v7}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v1}, Lr62;->d()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lcom/facebook/react/runtime/ReactInstance;

    iget-object v8, v6, Lcom/facebook/react/runtime/ReactHostImpl;->l:Lcom/facebook/react/runtime/ReactInstance;

    const-string v9, "Stage: "

    invoke-virtual {v9, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const-string v9, " reason: "

    invoke-static {v5, v9, v4}, Lvk;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v1}, Lr62;->f()Z

    move-result v9

    const/4 v10, 0x0

    const-string v11, ". "

    if-eqz v9, :cond_1

    invoke-virtual {v1}, Lr62;->c()Ljava/lang/Exception;

    move-result-object v1

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v1

    const-string v7, "Fault reason: "

    invoke-static {v7, v1}, Lvk;->m(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v7, ": ReactInstance task faulted. "

    invoke-static {v5, v7, v2, v11, v1}, LxM;->k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-static {v11, v4, v1}, LLz;->l(Ljava/lang/String;Ljava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v6, v3, v1, v10}, Lcom/facebook/react/runtime/ReactHostImpl;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    :goto_0
    move-object v7, v8

    goto :goto_1

    :cond_0
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "Required value was null."

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_1
    invoke-virtual {v1}, Lr62;->e()Z

    move-result v1

    if-eqz v1, :cond_2

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, ": ReactInstance task cancelled. "

    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v6, v3, v1, v10}, Lcom/facebook/react/runtime/ReactHostImpl;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    goto :goto_0

    :cond_2
    if-nez v7, :cond_3

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, ": ReactInstance task returned null. "

    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v6, v3, v1, v10}, Lcom/facebook/react/runtime/ReactHostImpl;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    goto :goto_0

    :cond_3
    if-eqz v8, :cond_4

    invoke-virtual {v7, v8}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, ": Detected two different ReactInstances. Returning old. "

    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v6, v3, v1, v10}, Lcom/facebook/react/runtime/ReactHostImpl;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    :cond_4
    :goto_1
    return-object v7

    :pswitch_0
    move-object v8, v6

    check-cast v8, Ljava/lang/String;

    move-object v9, v5

    check-cast v9, Ljava/lang/Integer;

    move-object v10, v4

    check-cast v10, Ljava/lang/String;

    move-object v11, v3

    check-cast v11, Lte0;

    move-object/from16 v12, p1

    check-cast v12, LXB;

    move-object/from16 v1, p2

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v7}, LCg2;->r0(I)I

    move-result v13

    invoke-static/range {v8 .. v13}, Ls81;->c(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lte0;LXB;I)V

    return-object v2

    :pswitch_1
    move-object v14, v5

    check-cast v14, Lte0;

    move-object v15, v6

    check-cast v15, Lh11;

    move-object/from16 v16, v4

    check-cast v16, LSL0;

    move-object/from16 v17, v3

    check-cast v17, LGL0;

    move-object/from16 v18, p1

    check-cast v18, LXB;

    move-object/from16 v1, p2

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v7}, LCg2;->r0(I)I

    move-result v19

    invoke-static/range {v14 .. v19}, LGa2;->c(Lte0;Lh11;LSL0;LGL0;LXB;I)V

    return-object v2

    :pswitch_2
    check-cast v6, Lh11;

    check-cast v5, LN30;

    check-cast v4, LJg1;

    check-cast v3, Lkotlin/jvm/functions/Function1;

    move v1, v7

    move-object/from16 v7, p1

    check-cast v7, LXB;

    move-object/from16 v8, p2

    check-cast v8, Ljava/lang/Integer;

    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v1}, LCg2;->r0(I)I

    move-result v8

    move-object/from16 v20, v6

    move-object v6, v3

    move-object/from16 v3, v20

    move-object/from16 v20, v5

    move-object v5, v4

    move-object/from16 v4, v20

    invoke-static/range {v3 .. v8}, Lr40;->d(Lh11;LN30;LJg1;Lkotlin/jvm/functions/Function1;LXB;I)V

    return-object v2

    :pswitch_3
    move v1, v7

    check-cast v6, Lh11;

    check-cast v5, LV31;

    check-cast v4, LwB;

    check-cast v3, Lbn;

    move-object/from16 v7, p1

    check-cast v7, LXB;

    move-object/from16 v8, p2

    check-cast v8, Ljava/lang/Integer;

    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    move-result v8

    and-int/lit8 v9, v8, 0x3

    const/4 v10, 0x2

    const/4 v11, 0x0

    if-eq v9, v10, :cond_5

    move v9, v1

    goto :goto_2

    :cond_5
    move v9, v11

    :goto_2
    and-int/2addr v8, v1

    check-cast v7, LfC;

    invoke-virtual {v7, v8, v9}, LfC;->O(IZ)Z

    move-result v8

    if-eqz v8, :cond_9

    invoke-virtual {v7}, LfC;->L()Ljava/lang/Object;

    move-result-object v8

    sget-object v9, LWB;->a:LZ81;

    if-ne v8, v9, :cond_6

    new-instance v8, Lcb;

    invoke-direct {v8, v5, v1}, Lcb;-><init>(LV31;I)V

    invoke-virtual {v7, v8}, LfC;->j0(Ljava/lang/Object;)V

    :cond_6
    check-cast v8, Lkotlin/jvm/functions/Function1;

    invoke-static {v6, v8}, LR81;->N(Lh11;Lkotlin/jvm/functions/Function1;)Lh11;

    move-result-object v6

    sget-object v8, LyV0;->b:LDn;

    invoke-static {v1, v8}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v8

    iget-wide v12, v7, LfC;->T:J

    invoke-static {v12, v13}, Ljava/lang/Long;->hashCode(J)I

    move-result v10

    invoke-virtual {v7}, LfC;->l()Lsn1;

    move-result-object v12

    invoke-static {v7, v6}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v6

    sget-object v13, LUB;->S8:LTB;

    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v13, LTB;->b:LQC;

    invoke-virtual {v7}, LfC;->c0()V

    iget-boolean v14, v7, LfC;->S:Z

    if-eqz v14, :cond_7

    invoke-virtual {v7, v13}, LfC;->k(Lte0;)V

    goto :goto_3

    :cond_7
    invoke-virtual {v7}, LfC;->m0()V

    :goto_3
    sget-object v13, LTB;->f:LAb;

    invoke-static {v7, v8, v13}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v8, LTB;->e:LAb;

    invoke-static {v7, v12, v8}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    sget-object v10, LTB;->g:LAb;

    invoke-static {v7, v8, v10}, LC90;->P(LXB;Ljava/lang/Integer;Lkotlin/jvm/functions/Function2;)V

    sget-object v8, LTB;->h:Li3;

    invoke-static {v7, v8}, LC90;->V(LXB;Lkotlin/jvm/functions/Function1;)V

    sget-object v8, LTB;->d:LAb;

    invoke-static {v7, v6, v8}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-virtual {v4, v7, v6}, LwB;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v7}, LfC;->L()Ljava/lang/Object;

    move-result-object v4

    if-ne v4, v9, :cond_8

    new-instance v4, Lab;

    invoke-direct {v4, v5, v1}, Lab;-><init>(LV31;I)V

    invoke-virtual {v7, v4}, LfC;->j0(Ljava/lang/Object;)V

    :cond_8
    check-cast v4, Lte0;

    const/4 v5, 0x6

    invoke-virtual {v3, v4, v7, v5}, Lbn;->b(Lte0;LXB;I)V

    invoke-virtual {v7, v1}, LfC;->p(Z)V

    goto :goto_4

    :cond_9
    invoke-virtual {v7}, LfC;->R()V

    :goto_4
    return-object v2

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
