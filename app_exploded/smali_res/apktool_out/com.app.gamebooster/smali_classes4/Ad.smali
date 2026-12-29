.class public abstract LAd;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lkotlin/Pair;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lkotlin/Pair;

    sget-object v1, Ls00;->a:Ls00;

    invoke-direct {v0, v1, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    sput-object v0, LAd;->a:Lkotlin/Pair;

    return-void
.end method

.method public static final a(Lwd;Ljava/util/List;LXB;I)V
    .locals 16

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move/from16 v2, p3

    move-object/from16 v3, p2

    check-cast v3, LfC;

    const v4, -0x6af76057

    invoke-virtual {v3, v4}, LfC;->a0(I)LfC;

    and-int/lit8 v4, v2, 0x6

    if-nez v4, :cond_1

    invoke-virtual {v3, v0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_0

    const/4 v4, 0x4

    goto :goto_0

    :cond_0
    const/4 v4, 0x2

    :goto_0
    or-int/2addr v4, v2

    goto :goto_1

    :cond_1
    move v4, v2

    :goto_1
    and-int/lit8 v5, v2, 0x30

    if-nez v5, :cond_3

    invoke-virtual {v3, v1}, LfC;->h(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_2

    const/16 v5, 0x20

    goto :goto_2

    :cond_2
    const/16 v5, 0x10

    :goto_2
    or-int/2addr v4, v5

    :cond_3
    and-int/lit8 v5, v4, 0x13

    const/16 v6, 0x12

    const/4 v8, 0x1

    if-eq v5, v6, :cond_4

    move v5, v8

    goto :goto_3

    :cond_4
    const/4 v5, 0x0

    :goto_3
    and-int/2addr v4, v8

    invoke-virtual {v3, v4, v5}, LfC;->O(IZ)Z

    move-result v4

    if-eqz v4, :cond_7

    move-object v4, v1

    check-cast v4, Ljava/util/Collection;

    invoke-interface {v4}, Ljava/util/Collection;->size()I

    move-result v4

    const/4 v5, 0x0

    :goto_4
    if-ge v5, v4, :cond_8

    invoke-interface {v1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lvd;

    iget-object v9, v6, Lvd;->a:Ljava/lang/Object;

    check-cast v9, LHe0;

    iget v10, v6, Lvd;->b:I

    iget v6, v6, Lvd;->c:I

    invoke-virtual {v3}, LfC;->L()Ljava/lang/Object;

    move-result-object v11

    sget-object v12, LWB;->a:LZ81;

    if-ne v11, v12, :cond_5

    sget-object v11, Li9;->d:Li9;

    invoke-virtual {v3, v11}, LfC;->j0(Ljava/lang/Object;)V

    :cond_5
    check-cast v11, LnX0;

    iget-wide v12, v3, LfC;->T:J

    invoke-static {v12, v13}, Ljava/lang/Long;->hashCode(J)I

    move-result v12

    invoke-virtual {v3}, LfC;->l()Lsn1;

    move-result-object v13

    sget-object v14, Le11;->a:Le11;

    invoke-static {v3, v14}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v14

    sget-object v15, LUB;->S8:LTB;

    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v15, LTB;->b:LQC;

    invoke-virtual {v3}, LfC;->c0()V

    const/16 p2, 0x0

    iget-boolean v7, v3, LfC;->S:Z

    if-eqz v7, :cond_6

    invoke-virtual {v3, v15}, LfC;->k(Lte0;)V

    goto :goto_5

    :cond_6
    invoke-virtual {v3}, LfC;->m0()V

    :goto_5
    sget-object v7, LTB;->f:LAb;

    invoke-static {v3, v11, v7}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v7, LTB;->e:LAb;

    invoke-static {v3, v13, v7}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    sget-object v11, LTB;->g:LAb;

    invoke-static {v3, v7, v11}, LC90;->P(LXB;Ljava/lang/Integer;Lkotlin/jvm/functions/Function2;)V

    sget-object v7, LTB;->h:Li3;

    invoke-static {v3, v7}, LC90;->V(LXB;Lkotlin/jvm/functions/Function1;)V

    sget-object v7, LTB;->d:LAb;

    invoke-static {v3, v14, v7}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-virtual {v0, v10, v6}, Lwd;->b(II)Lwd;

    move-result-object v6

    iget-object v6, v6, Lwd;->b:Ljava/lang/String;

    invoke-static/range {p2 .. p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-interface {v9, v6, v3, v7}, LHe0;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v3, v8}, LfC;->p(Z)V

    add-int/lit8 v5, v5, 0x1

    goto :goto_4

    :cond_7
    invoke-virtual {v3}, LfC;->R()V

    :cond_8
    invoke-virtual {v3}, LfC;->r()LND1;

    move-result-object v3

    if-eqz v3, :cond_9

    new-instance v4, Lyd;

    const/4 v5, 0x0

    invoke-direct {v4, v0, v1, v2, v5}, Lyd;-><init>(Ljava/lang/Object;Ljava/lang/Object;II)V

    iput-object v4, v3, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_9
    return-void
.end method
