.class public final LJ40;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LtI1;

.field public final b:Lte0;


# direct methods
.method public constructor <init>()V
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x3

    .line 1
    invoke-direct {p0, v0, v0, v1, v0}, LJ40;-><init>(LtI1;Lte0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(LtI1;Lte0;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LtI1;",
            "Lte0;",
            ")V"
        }
    .end annotation

    const-string v0, "policy"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "nextRandom"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, LJ40;->a:LtI1;

    .line 4
    iput-object p2, p0, LJ40;->b:Lte0;

    return-void
.end method

.method public synthetic constructor <init>(LtI1;Lte0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 15

    and-int/lit8 v0, p3, 0x1

    if-eqz v0, :cond_0

    .line 5
    new-instance v1, LtI1;

    const/16 v13, 0x3f

    const/4 v14, 0x0

    const/4 v2, 0x0

    const-wide/16 v3, 0x0

    const-wide/16 v5, 0x0

    const-wide/16 v7, 0x0

    const-wide/16 v9, 0x0

    const-wide/16 v11, 0x0

    invoke-direct/range {v1 .. v14}, LtI1;-><init>(IJJDDJILkotlin/jvm/internal/DefaultConstructorMarker;)V

    goto :goto_0

    :cond_0
    move-object/from16 v1, p1

    :goto_0
    and-int/lit8 v0, p3, 0x2

    if-eqz v0, :cond_1

    .line 6
    sget-object v0, LJ40$a;->i:LJ40$a;

    goto :goto_1

    :cond_1
    move-object/from16 v0, p2

    .line 7
    :goto_1
    invoke-direct {p0, v1, v0}, LJ40;-><init>(LtI1;Lte0;)V

    return-void
.end method


# virtual methods
.method public final a(LQA;LrS0;LAF;)Ljava/lang/Object;
    .locals 24

    move-object/from16 v0, p0

    move-object/from16 v1, p3

    instance-of v2, v1, LL40;

    if-eqz v2, :cond_0

    move-object v2, v1

    check-cast v2, LL40;

    iget v3, v2, LL40;->n:I

    const/high16 v4, -0x80000000

    and-int v5, v3, v4

    if-eqz v5, :cond_0

    sub-int/2addr v3, v4

    iput v3, v2, LL40;->n:I

    goto :goto_0

    :cond_0
    new-instance v2, LL40;

    invoke-direct {v2, v0, v1}, LL40;-><init>(LJ40;LyF;)V

    :goto_0
    iget-object v1, v2, LL40;->l:Ljava/lang/Object;

    sget-object v3, LTG;->a:LTG;

    iget v4, v2, LL40;->n:I

    const/4 v7, 0x2

    const/4 v8, 0x1

    if-eqz v4, :cond_3

    if-eq v4, v8, :cond_2

    if-ne v4, v7, :cond_1

    iget-wide v9, v2, LL40;->k:J

    iget-wide v11, v2, LL40;->j:J

    iget v4, v2, LL40;->i:I

    iget-object v13, v2, LL40;->h:Lkotlin/jvm/functions/Function1;

    iget-object v14, v2, LL40;->g:LuQ;

    iget-object v15, v2, LL40;->f:LJ40;

    invoke-static {v1}, Luh0;->S(Ljava/lang/Object;)V

    move-wide/from16 v16, v11

    move v12, v7

    move-wide/from16 v7, v16

    move-wide v10, v9

    const-wide/16 v16, 0x0

    move-object v9, v2

    move-object v2, v13

    goto/16 :goto_4

    :cond_1
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_2
    iget-wide v9, v2, LL40;->k:J

    iget-wide v11, v2, LL40;->j:J

    iget v4, v2, LL40;->i:I

    iget-object v13, v2, LL40;->h:Lkotlin/jvm/functions/Function1;

    iget-object v14, v2, LL40;->g:LuQ;

    iget-object v15, v2, LL40;->f:LJ40;

    invoke-static {v1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_2

    :cond_3
    invoke-static {v1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object v1, v0, LJ40;->a:LtI1;

    iget-wide v9, v1, LtI1;->b:J

    const/4 v1, 0x0

    move-object v14, v0

    move v4, v1

    move-wide v12, v9

    const-wide/16 v10, 0x0

    move-object/from16 v1, p1

    move-object v9, v2

    move-object/from16 v2, p2

    :goto_1
    add-int/2addr v4, v8

    iput-object v14, v9, LL40;->f:LJ40;

    iput-object v1, v9, LL40;->g:LuQ;

    iput-object v2, v9, LL40;->h:Lkotlin/jvm/functions/Function1;

    iput v4, v9, LL40;->i:I

    iput-wide v12, v9, LL40;->j:J

    iput-wide v10, v9, LL40;->k:J

    iput v8, v9, LL40;->n:I

    invoke-interface {v2, v9}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v15

    if-ne v15, v3, :cond_4

    goto/16 :goto_3

    :cond_4
    move-object/from16 v22, v14

    move-object v14, v1

    move-object v1, v15

    move-object/from16 v15, v22

    move-wide/from16 v22, v12

    move-object v13, v2

    move-object v2, v9

    move-wide v9, v10

    move-wide/from16 v11, v22

    :goto_2
    check-cast v1, LI40;

    sget-object v16, LK40;->a:[I

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    aget v1, v16, v1

    if-eq v1, v8, :cond_c

    if-eq v1, v7, :cond_b

    iget-object v1, v15, LJ40;->a:LtI1;

    const-wide/16 v16, 0x0

    iget v5, v1, LtI1;->a:I

    if-lt v4, v5, :cond_5

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object v1

    :cond_5
    move-object v5, v14

    check-cast v5, LnB0;

    invoke-virtual {v5}, LnB0;->R()Z

    move-result v5

    if-eqz v5, :cond_6

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object v1

    :cond_6
    iget-wide v5, v1, LtI1;->f:J

    sub-long/2addr v5, v9

    cmp-long v18, v5, v16

    if-gtz v18, :cond_7

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object v1

    :cond_7
    move-wide/from16 p1, v9

    iget-wide v8, v1, LtI1;->e:D

    const-wide/high16 v18, 0x3ff0000000000000L    # 1.0

    sub-double v18, v18, v8

    const-wide/high16 v20, 0x4000000000000000L    # 2.0

    mul-double v8, v8, v20

    iget-object v10, v15, LJ40;->b:Lte0;

    invoke-interface {v10}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/lang/Number;

    invoke-virtual {v10}, Ljava/lang/Number;->doubleValue()D

    move-result-wide v20

    mul-double v20, v20, v8

    add-double v20, v20, v18

    long-to-double v8, v11

    mul-double v10, v8, v20

    double-to-long v10, v10

    cmp-long v12, v10, v16

    if-gez v12, :cond_8

    move-wide/from16 v10, v16

    :cond_8
    invoke-static {v10, v11, v5, v6}, Ljava/lang/Math;->min(JJ)J

    move-result-wide v5

    add-long v10, p1, v5

    move-wide/from16 v18, v8

    iget-wide v7, v1, LtI1;->d:D

    mul-double v8, v18, v7

    double-to-long v7, v8

    move-object v9, v13

    iget-wide v12, v1, LtI1;->c:J

    invoke-static {v7, v8, v12, v13}, Ljava/lang/Math;->min(JJ)J

    move-result-wide v7

    new-instance v1, LM40;

    const/4 v12, 0x0

    invoke-direct {v1, v14, v12}, LM40;-><init>(LuQ;LyF;)V

    iput-object v15, v2, LL40;->f:LJ40;

    iput-object v14, v2, LL40;->g:LuQ;

    iput-object v9, v2, LL40;->h:Lkotlin/jvm/functions/Function1;

    iput v4, v2, LL40;->i:I

    iput-wide v7, v2, LL40;->j:J

    iput-wide v10, v2, LL40;->k:J

    const/4 v12, 0x2

    iput v12, v2, LL40;->n:I

    invoke-static {v5, v6, v1, v2}, LC90;->m0(JLkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v3, :cond_9

    :goto_3
    return-object v3

    :cond_9
    move-object/from16 v22, v9

    move-object v9, v2

    move-object/from16 v2, v22

    :goto_4
    if-eqz v1, :cond_a

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object v1

    :cond_a
    move-wide/from16 v22, v7

    move v7, v12

    move-wide/from16 v12, v22

    move-object v1, v14

    move-object v14, v15

    const/4 v8, 0x1

    goto/16 :goto_1

    :cond_b
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object v1

    :cond_c
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    return-object v1
.end method
