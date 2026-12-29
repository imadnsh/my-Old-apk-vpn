.class public final LOs0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LBm0;


# instance fields
.field public final a:Lym0;

.field public final b:Lnm0;

.field public final c:LXs0;

.field public d:I


# direct methods
.method public constructor <init>(Lym0;Lnm0;LXs0;)V
    .locals 1

    const-string v0, "_httpClient"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_deviceService"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_hydrator"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LOs0;->a:Lym0;

    iput-object p2, p0, LOs0;->b:Lnm0;

    iput-object p3, p0, LOs0;->c:LXs0;

    return-void
.end method

.method public static h(ILjava/lang/String;Ljava/lang/String;)V
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Encountered a "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p0, " error while attempting in-app message "

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p0, " request: "

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    const/4 p1, 0x0

    invoke-static {p0, p1}, LPS0;->c(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method public static i(Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Successful post for in-app message "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p0, " request: "

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    const/4 p1, 0x0

    invoke-static {p0, p1}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;LuK1;Lte0;Ljava/lang/String;LAF;)Ljava/lang/Object;
    .locals 20

    move-object/from16 v0, p5

    instance-of v1, v0, LCs0;

    if-eqz v1, :cond_0

    move-object v1, v0

    check-cast v1, LCs0;

    iget v2, v1, LCs0;->o:I

    const/high16 v3, -0x80000000

    and-int v4, v2, v3

    if-eqz v4, :cond_0

    sub-int/2addr v2, v3

    iput v2, v1, LCs0;->o:I

    move-object/from16 v2, p0

    goto :goto_0

    :cond_0
    new-instance v1, LCs0;

    move-object/from16 v2, p0

    invoke-direct {v1, v2, v0}, LCs0;-><init>(LOs0;LyF;)V

    :goto_0
    iget-object v0, v1, LCs0;->m:Ljava/lang/Object;

    sget-object v3, LTG;->a:LTG;

    iget v4, v1, LCs0;->o:I

    const/4 v5, 0x3

    const/4 v6, 0x2

    const/4 v7, 0x1

    if-eqz v4, :cond_4

    if-eq v4, v7, :cond_3

    if-eq v4, v6, :cond_2

    if-ne v4, v5, :cond_1

    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V

    return-object v0

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    iget v4, v1, LCs0;->l:I

    iget v9, v1, LCs0;->k:I

    iget-object v10, v1, LCs0;->j:Ljava/lang/String;

    iget-object v11, v1, LCs0;->i:Lte0;

    iget-object v12, v1, LCs0;->h:LuK1;

    iget-object v13, v1, LCs0;->g:Ljava/lang/String;

    iget-object v14, v1, LCs0;->f:LOs0;

    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V

    move v0, v6

    const/16 p5, 0x0

    goto/16 :goto_7

    :cond_3
    iget v4, v1, LCs0;->l:I

    iget v9, v1, LCs0;->k:I

    iget-object v10, v1, LCs0;->j:Ljava/lang/String;

    iget-object v11, v1, LCs0;->i:Lte0;

    iget-object v12, v1, LCs0;->h:LuK1;

    iget-object v13, v1, LCs0;->g:Ljava/lang/String;

    iget-object v14, v1, LCs0;->f:LOs0;

    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V

    const/16 p5, 0x0

    goto/16 :goto_4

    :cond_4
    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V

    const/4 v0, 0x0

    move-object/from16 v4, p3

    move-object/from16 v14, p4

    move v9, v0

    move v11, v9

    move-object v10, v1

    move-object v12, v2

    move-object/from16 v0, p1

    move-object/from16 v1, p2

    :goto_1
    if-lez v9, :cond_5

    new-instance v13, Ljava/lang/Integer;

    invoke-direct {v13, v9}, Ljava/lang/Integer;-><init>(I)V

    :goto_2
    move v15, v11

    goto :goto_3

    :cond_5
    const/4 v13, 0x0

    goto :goto_2

    :goto_3
    iget-object v11, v1, LuK1;->a:Ljava/lang/String;

    invoke-interface {v4}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v16

    check-cast v16, Ljava/lang/Number;

    move/from16 p1, v9

    const/16 p5, 0x0

    invoke-virtual/range {v16 .. v16}, Ljava/lang/Number;->longValue()J

    move-result-wide v8

    new-instance v16, LAg1;

    move-object/from16 v17, v12

    move-object v12, v13

    new-instance v13, Ljava/lang/Long;

    invoke-direct {v13, v8, v9}, Ljava/lang/Long;-><init>(J)V

    move v8, v15

    const/4 v15, 0x1

    move-object/from16 v9, v16

    const/16 v16, 0x0

    move-object/from16 v18, v10

    const/4 v10, 0x0

    move v7, v8

    move-object/from16 v5, v17

    move-object/from16 v6, v18

    move/from16 v8, p1

    invoke-direct/range {v9 .. v16}, LAg1;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    iget-object v10, v5, LOs0;->a:Lym0;

    iput-object v5, v6, LCs0;->f:LOs0;

    iput-object v0, v6, LCs0;->g:Ljava/lang/String;

    iput-object v1, v6, LCs0;->h:LuK1;

    iput-object v4, v6, LCs0;->i:Lte0;

    iput-object v14, v6, LCs0;->j:Ljava/lang/String;

    iput v8, v6, LCs0;->k:I

    iput v7, v6, LCs0;->l:I

    const/4 v11, 0x1

    iput v11, v6, LCs0;->o:I

    check-cast v10, Ltl0;

    invoke-virtual {v10, v0, v9, v6}, Ltl0;->d(Ljava/lang/String;LAg1;LAF;)Ljava/lang/Object;

    move-result-object v9

    if-ne v9, v3, :cond_6

    goto/16 :goto_9

    :cond_6
    move-object v13, v0

    move-object v12, v1

    move-object v11, v4

    move-object v1, v6

    move v4, v7

    move-object v0, v9

    move-object v10, v14

    move-object v14, v5

    move v9, v8

    :goto_4
    check-cast v0, LBl0;

    invoke-virtual {v0}, LBl0;->a()Z

    move-result v5

    iget-object v6, v0, LBl0;->c:Ljava/lang/Integer;

    iget v7, v0, LBl0;->a:I

    iget-object v8, v0, LBl0;->b:Ljava/lang/String;

    if-eqz v5, :cond_8

    if-eqz v8, :cond_7

    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0, v8}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    goto :goto_5

    :cond_7
    move-object/from16 v0, p5

    :goto_5
    if-eqz v0, :cond_a

    invoke-virtual {v14, v0}, LOs0;->e(Lorg/json/JSONObject;)Ljava/util/ArrayList;

    move-result-object v0

    return-object v0

    :cond_8
    const/16 v5, 0x1a9

    if-eq v7, v5, :cond_c

    const/16 v5, 0x1ad

    if-ne v7, v5, :cond_9

    goto :goto_6

    :cond_9
    sget-object v0, Lt81;->a:Lt81;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v7}, Lt81;->a(I)Lt81$a;

    move-result-object v0

    sget-object v1, Lt81$a;->UNAUTHORIZED:Lt81$a;

    if-eq v0, v1, :cond_b

    :cond_a
    return-object p5

    :cond_b
    new-instance v0, Lcom/onesignal/common/exceptions/BackendException;

    invoke-direct {v0, v7, v8, v6}, Lcom/onesignal/common/exceptions/BackendException;-><init>(ILjava/lang/String;Ljava/lang/Integer;)V

    throw v0

    :cond_c
    :goto_6
    iget-object v0, v0, LBl0;->d:Ljava/lang/Integer;

    if-eqz v0, :cond_d

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    move v4, v0

    :cond_d
    if-eqz v6, :cond_f

    invoke-virtual {v6}, Ljava/lang/Number;->intValue()I

    move-result v0

    int-to-long v5, v0

    const-wide/16 v7, 0x3e8

    mul-long/2addr v5, v7

    iput-object v14, v1, LCs0;->f:LOs0;

    iput-object v13, v1, LCs0;->g:Ljava/lang/String;

    iput-object v12, v1, LCs0;->h:LuK1;

    iput-object v11, v1, LCs0;->i:Lte0;

    iput-object v10, v1, LCs0;->j:Ljava/lang/String;

    iput v9, v1, LCs0;->k:I

    iput v4, v1, LCs0;->l:I

    const/4 v0, 0x2

    iput v0, v1, LCs0;->o:I

    invoke-static {v5, v6, v1}, LFB1;->Y(JLyF;)Ljava/lang/Object;

    move-result-object v5

    if-ne v5, v3, :cond_e

    goto :goto_9

    :cond_e
    :goto_7
    move-object/from16 v19, v10

    move-object v10, v1

    move-object v1, v12

    move-object v12, v14

    move-object/from16 v14, v19

    move-object/from16 v19, v11

    move v11, v4

    move-object/from16 v4, v19

    const/16 v19, 0x1

    goto :goto_8

    :cond_f
    const/4 v0, 0x2

    goto :goto_7

    :goto_8
    add-int/lit8 v9, v9, 0x1

    if-le v9, v11, :cond_11

    move-object/from16 v5, p5

    iput-object v5, v10, LCs0;->f:LOs0;

    iput-object v5, v10, LCs0;->g:Ljava/lang/String;

    iput-object v5, v10, LCs0;->h:LuK1;

    iput-object v5, v10, LCs0;->i:Lte0;

    iput-object v5, v10, LCs0;->j:Ljava/lang/String;

    const/4 v6, 0x3

    iput v6, v10, LCs0;->o:I

    invoke-virtual {v12, v13, v4, v14, v10}, LOs0;->b(Ljava/lang/String;Lte0;Ljava/lang/String;LAF;)Ljava/io/Serializable;

    move-result-object v0

    if-ne v0, v3, :cond_10

    :goto_9
    return-object v3

    :cond_10
    return-object v0

    :cond_11
    move v6, v0

    move-object v0, v13

    move/from16 v7, v19

    const/4 v5, 0x3

    goto/16 :goto_1
.end method

.method public final b(Ljava/lang/String;Lte0;Ljava/lang/String;LAF;)Ljava/io/Serializable;
    .locals 13

    move-object/from16 v0, p4

    instance-of v1, v0, LDs0;

    if-eqz v1, :cond_0

    move-object v1, v0

    check-cast v1, LDs0;

    iget v2, v1, LDs0;->i:I

    const/high16 v3, -0x80000000

    and-int v4, v2, v3

    if-eqz v4, :cond_0

    sub-int/2addr v2, v3

    iput v2, v1, LDs0;->i:I

    goto :goto_0

    :cond_0
    new-instance v1, LDs0;

    invoke-direct {v1, p0, v0}, LDs0;-><init>(LOs0;LyF;)V

    :goto_0
    iget-object v0, v1, LDs0;->g:Ljava/lang/Object;

    sget-object v2, LTG;->a:LTG;

    iget v3, v1, LDs0;->i:I

    const/4 v4, 0x1

    if-eqz v3, :cond_2

    if-ne v3, v4, :cond_1

    iget-object p1, v1, LDs0;->f:LOs0;

    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V

    new-instance v5, LAg1;

    invoke-interface {p2}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object p2

    move-object v9, p2

    check-cast v9, Ljava/lang/Long;

    const/4 v11, 0x7

    const/4 v12, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    move-object/from16 v10, p3

    invoke-direct/range {v5 .. v12}, LAg1;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    iput-object p0, v1, LDs0;->f:LOs0;

    iput v4, v1, LDs0;->i:I

    iget-object p2, p0, LOs0;->a:Lym0;

    check-cast p2, Ltl0;

    invoke-virtual {p2, p1, v5, v1}, Ltl0;->d(Ljava/lang/String;LAg1;LAF;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v2, :cond_3

    return-object v2

    :cond_3
    move-object p1, p0

    :goto_1
    check-cast v0, LBl0;

    invoke-virtual {v0}, LBl0;->a()Z

    move-result p2

    iget v1, v0, LBl0;->a:I

    iget-object v2, v0, LBl0;->b:Ljava/lang/String;

    const/4 v3, 0x0

    if-eqz p2, :cond_5

    if-eqz v2, :cond_4

    new-instance p2, Lorg/json/JSONObject;

    invoke-direct {p2, v2}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    goto :goto_2

    :cond_4
    move-object p2, v3

    :goto_2
    if-eqz p2, :cond_6

    invoke-virtual {p1, p2}, LOs0;->e(Lorg/json/JSONObject;)Ljava/util/ArrayList;

    move-result-object p1

    return-object p1

    :cond_5
    sget-object p1, Lt81;->a:Lt81;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v1}, Lt81;->a(I)Lt81$a;

    move-result-object p1

    sget-object p2, Lt81$a;->UNAUTHORIZED:Lt81$a;

    if-eq p1, p2, :cond_7

    :cond_6
    return-object v3

    :cond_7
    new-instance p1, Lcom/onesignal/common/exceptions/BackendException;

    iget-object p2, v0, LBl0;->c:Ljava/lang/Integer;

    invoke-direct {p1, v1, v2, p2}, Lcom/onesignal/common/exceptions/BackendException;-><init>(ILjava/lang/String;Ljava/lang/Integer;)V

    throw p1
.end method

.method public final c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LAF;)Ljava/lang/Object;
    .locals 7

    instance-of v0, p4, LEs0;

    if-eqz v0, :cond_0

    move-object v0, p4

    check-cast v0, LEs0;

    iget v1, v0, LEs0;->i:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LEs0;->i:I

    goto :goto_0

    :cond_0
    new-instance v0, LEs0;

    invoke-direct {v0, p0, p4}, LEs0;-><init>(LOs0;LyF;)V

    :goto_0
    iget-object p4, v0, LEs0;->g:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LEs0;->i:I

    const/4 v3, 0x0

    const/4 v4, 0x1

    const/4 v5, 0x0

    if-eqz v2, :cond_2

    if-ne v2, v4, :cond_1

    iget-object p1, v0, LEs0;->f:LOs0;

    invoke-static {p4}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_2

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p4}, Luh0;->S(Ljava/lang/Object;)V

    if-nez p3, :cond_3

    new-instance p1, Ljava/lang/StringBuilder;

    const-string p3, "Unable to find a variant for in-app message "

    invoke-direct {p1, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1, v3}, LPS0;->b(Ljava/lang/String;Ljava/lang/Throwable;)V

    move-object p1, v3

    goto :goto_1

    :cond_3
    const-string p4, "/variants/"

    const-string v2, "/html?app_id="

    const-string v6, "in_app_messages/"

    invoke-static {v6, p2, p4, p3, v2}, Lt92;->k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p2

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    :goto_1
    if-nez p1, :cond_4

    new-instance p1, Lng0;

    invoke-direct {p1, v3, v5}, Lng0;-><init>(Lct0;Z)V

    return-object p1

    :cond_4
    iput-object p0, v0, LEs0;->f:LOs0;

    iput v4, v0, LEs0;->i:I

    iget-object p2, p0, LOs0;->a:Lym0;

    invoke-static {p2, p1, v0}, LFB1;->d0(Lym0;Ljava/lang/String;LAF;)Ljava/lang/Object;

    move-result-object p4

    if-ne p4, v1, :cond_5

    return-object v1

    :cond_5
    move-object p1, p0

    :goto_2
    check-cast p4, LBl0;

    invoke-virtual {p4}, LBl0;->a()Z

    move-result p2

    iget p3, p4, LBl0;->a:I

    iget-object p4, p4, LBl0;->b:Ljava/lang/String;

    if-eqz p2, :cond_6

    iput v5, p1, LOs0;->d:I

    new-instance p2, Lorg/json/JSONObject;

    invoke-static {p4}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-direct {p2, p4}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    new-instance p3, Lng0;

    iget-object p1, p1, LOs0;->c:LXs0;

    invoke-virtual {p1, p2}, LXs0;->a(Lorg/json/JSONObject;)Lct0;

    move-result-object p1

    invoke-direct {p3, p1, v5}, Lng0;-><init>(Lct0;Z)V

    return-object p3

    :cond_6
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string p2, "html"

    invoke-static {p3, p2, p4}, LOs0;->h(ILjava/lang/String;Ljava/lang/String;)V

    sget-object p2, Lt81;->a:Lt81;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p3}, Lt81;->a(I)Lt81$a;

    move-result-object p2

    sget-object p3, Lt81$a;->RETRYABLE:Lt81$a;

    if-ne p2, p3, :cond_8

    iget p2, p1, LOs0;->d:I

    sget p3, Lt81;->b:I

    if-lt p2, p3, :cond_7

    goto :goto_3

    :cond_7
    add-int/2addr p2, v4

    iput p2, p1, LOs0;->d:I

    new-instance p1, Lng0;

    invoke-direct {p1, v3, v4}, Lng0;-><init>(Lct0;Z)V

    return-object p1

    :cond_8
    :goto_3
    iput v5, p1, LOs0;->d:I

    new-instance p1, Lng0;

    invoke-direct {p1, v3, v5}, Lng0;-><init>(Lct0;Z)V

    return-object p1
.end method

.method public final d(Ljava/lang/String;Ljava/lang/String;LAF;)Ljava/lang/Object;
    .locals 4

    instance-of v0, p3, LFs0;

    if-eqz v0, :cond_0

    move-object v0, p3

    check-cast v0, LFs0;

    iget v1, v0, LFs0;->i:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LFs0;->i:I

    goto :goto_0

    :cond_0
    new-instance v0, LFs0;

    invoke-direct {v0, p0, p3}, LFs0;-><init>(LOs0;LyF;)V

    :goto_0
    iget-object p3, v0, LFs0;->g:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LFs0;->i:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p1, v0, LFs0;->f:LOs0;

    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    new-instance p3, Ljava/lang/StringBuilder;

    const-string v2, "in_app_messages/device_preview?preview_id="

    invoke-direct {p3, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, "&app_id="

    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    iput-object p0, v0, LFs0;->f:LOs0;

    iput v3, v0, LFs0;->i:I

    iget-object p2, p0, LOs0;->a:Lym0;

    invoke-static {p2, p1, v0}, LFB1;->d0(Lym0;Ljava/lang/String;LAF;)Ljava/lang/Object;

    move-result-object p3

    if-ne p3, v1, :cond_3

    return-object v1

    :cond_3
    move-object p1, p0

    :goto_1
    check-cast p3, LBl0;

    invoke-virtual {p3}, LBl0;->a()Z

    move-result p2

    iget-object v0, p3, LBl0;->b:Ljava/lang/String;

    if-eqz p2, :cond_4

    new-instance p2, Lorg/json/JSONObject;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-direct {p2, v0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    iget-object p1, p1, LOs0;->c:LXs0;

    invoke-virtual {p1, p2}, LXs0;->a(Lorg/json/JSONObject;)Lct0;

    move-result-object p1

    return-object p1

    :cond_4
    iget p2, p3, LBl0;->a:I

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string p1, "html"

    invoke-static {p2, p1, v0}, LOs0;->h(ILjava/lang/String;Ljava/lang/String;)V

    const/4 p1, 0x0

    return-object p1
.end method

.method public final e(Lorg/json/JSONObject;)Ljava/util/ArrayList;
    .locals 6

    const-string v0, "in_app_messages"

    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object p1

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {p1}, Lorg/json/JSONArray;->length()I

    move-result v1

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_1

    invoke-virtual {p1, v2}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    move-result-object v3

    const-string v4, "getJSONObject(...)"

    invoke-static {v3, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v4, LYs0;

    iget-object v5, p0, LOs0;->c:LXs0;

    iget-object v5, v5, LXs0;->a:Lkp0;

    invoke-direct {v4, v3, v5}, LYs0;-><init>(Lorg/json/JSONObject;Lkp0;)V

    iget-object v3, v4, LYs0;->a:Ljava/lang/String;

    if-eqz v3, :cond_0

    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    return-object v0

    :cond_2
    const/4 p1, 0x0

    return-object p1
.end method

.method public final f(Ljava/lang/String;Ljava/lang/String;LuK1;LIt0;LAF;)Ljava/lang/Object;
    .locals 7

    instance-of v0, p5, LGs0;

    if-eqz v0, :cond_0

    move-object v0, p5

    check-cast v0, LGs0;

    iget v1, v0, LGs0;->m:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LGs0;->m:I

    :goto_0
    move-object v6, v0

    goto :goto_1

    :cond_0
    new-instance v0, LGs0;

    invoke-direct {v0, p0, p5}, LGs0;-><init>(LOs0;LyF;)V

    goto :goto_0

    :goto_1
    iget-object p5, v6, LGs0;->k:Ljava/lang/Object;

    sget-object v0, LTG;->a:LTG;

    iget v1, v6, LGs0;->m:I

    const/4 v2, 0x2

    const/4 v3, 0x1

    if-eqz v1, :cond_3

    if-eq v1, v3, :cond_2

    if-ne v1, v2, :cond_1

    invoke-static {p5}, Luh0;->S(Ljava/lang/Object;)V

    return-object p5

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object p4, v6, LGs0;->j:LIt0;

    iget-object p3, v6, LGs0;->i:LuK1;

    iget-object p2, v6, LGs0;->h:Ljava/lang/String;

    iget-object p1, v6, LGs0;->g:Ljava/lang/String;

    iget-object v1, v6, LGs0;->f:LOs0;

    invoke-static {p5}, Luh0;->S(Ljava/lang/Object;)V

    :goto_2
    move-object v3, p3

    move-object v4, p4

    goto :goto_4

    :cond_3
    invoke-static {p5}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p5, p3, LuK1;->b:Ljava/lang/Long;

    if-eqz p5, :cond_4

    invoke-virtual {p5}, Ljava/lang/Long;->longValue()J

    move-result-wide v4

    goto :goto_3

    :cond_4
    const-wide/16 v4, 0x1f4

    :goto_3
    iput-object p0, v6, LGs0;->f:LOs0;

    iput-object p1, v6, LGs0;->g:Ljava/lang/String;

    iput-object p2, v6, LGs0;->h:Ljava/lang/String;

    iput-object p3, v6, LGs0;->i:LuK1;

    iput-object p4, v6, LGs0;->j:LIt0;

    iput v3, v6, LGs0;->m:I

    invoke-static {v4, v5, v6}, LFB1;->Y(JLyF;)Ljava/lang/Object;

    move-result-object p5

    if-ne p5, v0, :cond_5

    goto :goto_5

    :cond_5
    move-object v1, p0

    goto :goto_2

    :goto_4
    const-string p3, "/subscriptions/"

    const-string p4, "/iams"

    const-string p5, "apps/"

    invoke-static {p5, p1, p3, p2, p4}, LLz;->k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const/4 p2, 0x0

    iput-object p2, v6, LGs0;->f:LOs0;

    iput-object p2, v6, LGs0;->g:Ljava/lang/String;

    iput-object p2, v6, LGs0;->h:Ljava/lang/String;

    iput-object p2, v6, LGs0;->i:LuK1;

    iput-object p2, v6, LGs0;->j:LIt0;

    iput v2, v6, LGs0;->m:I

    const/4 v5, 0x0

    move-object v2, p1

    invoke-virtual/range {v1 .. v6}, LOs0;->a(Ljava/lang/String;LuK1;Lte0;Ljava/lang/String;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_6

    :goto_5
    return-object v0

    :cond_6
    return-object p1
.end method

.method public final g(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LuK1;Lte0;Ljava/lang/String;LAF;)Ljava/lang/Object;
    .locals 6

    instance-of v0, p8, LHs0;

    if-eqz v0, :cond_0

    move-object v0, p8

    check-cast v0, LHs0;

    iget v1, v0, LHs0;->m:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LHs0;->m:I

    goto :goto_0

    :cond_0
    new-instance v0, LHs0;

    invoke-direct {v0, p0, p8}, LHs0;-><init>(LOs0;LyF;)V

    :goto_0
    iget-object p8, v0, LHs0;->k:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LHs0;->m:I

    const/4 v3, 0x3

    const/4 v4, 0x2

    const/4 v5, 0x1

    if-eqz v2, :cond_4

    if-eq v2, v5, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v3, :cond_1

    invoke-static {p8}, Luh0;->S(Ljava/lang/Object;)V

    return-object p8

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object p1, v0, LHs0;->j:Ljava/lang/String;

    iget-object p7, v0, LHs0;->i:Ljava/lang/String;

    iget-object p6, v0, LHs0;->h:Lte0;

    iget-object p5, v0, LHs0;->g:LuK1;

    iget-object p2, v0, LHs0;->f:LOs0;

    invoke-static {p8}, Luh0;->S(Ljava/lang/Object;)V

    move-object p3, p2

    move-object p2, p1

    move-object p1, p3

    :goto_1
    move-object p3, p5

    move-object p4, p6

    move-object p5, p7

    goto :goto_3

    :cond_3
    invoke-static {p8}, Luh0;->S(Ljava/lang/Object;)V

    return-object p8

    :cond_4
    invoke-static {p8}, Luh0;->S(Ljava/lang/Object;)V

    new-instance p8, Ljava/lang/StringBuilder;

    const-string v2, "apps/"

    invoke-direct {p8, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p8, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "/users/by/"

    invoke-virtual {p8, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p8, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 p1, 0x2f

    invoke-virtual {p8, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {p8, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "/subscriptions/"

    invoke-virtual {p8, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p8, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "/iams"

    invoke-virtual {p8, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    if-nez p5, :cond_6

    iput v5, v0, LHs0;->m:I

    invoke-virtual {p0, p1, p6, p7, v0}, LOs0;->b(Ljava/lang/String;Lte0;Ljava/lang/String;LAF;)Ljava/io/Serializable;

    move-result-object p1

    if-ne p1, v1, :cond_5

    goto :goto_4

    :cond_5
    return-object p1

    :cond_6
    iget-object p2, p5, LuK1;->b:Ljava/lang/Long;

    if-eqz p2, :cond_7

    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    move-result-wide p2

    goto :goto_2

    :cond_7
    const-wide/16 p2, 0x1f4

    :goto_2
    iput-object p0, v0, LHs0;->f:LOs0;

    iput-object p5, v0, LHs0;->g:LuK1;

    iput-object p6, v0, LHs0;->h:Lte0;

    iput-object p7, v0, LHs0;->i:Ljava/lang/String;

    iput-object p1, v0, LHs0;->j:Ljava/lang/String;

    iput v4, v0, LHs0;->m:I

    invoke-static {p2, p3, v0}, LFB1;->Y(JLyF;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_8

    goto :goto_4

    :cond_8
    move-object p2, p1

    move-object p1, p0

    goto :goto_1

    :goto_3
    const/4 p6, 0x0

    iput-object p6, v0, LHs0;->f:LOs0;

    iput-object p6, v0, LHs0;->g:LuK1;

    iput-object p6, v0, LHs0;->h:Lte0;

    iput-object p6, v0, LHs0;->i:Ljava/lang/String;

    iput-object p6, v0, LHs0;->j:Ljava/lang/String;

    iput v3, v0, LHs0;->m:I

    move-object p6, v0

    invoke-virtual/range {p1 .. p6}, LOs0;->a(Ljava/lang/String;LuK1;Lte0;Ljava/lang/String;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_9

    :goto_4
    return-object v1

    :cond_9
    return-object p1
.end method

.method public final j(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLAF;)Ljava/lang/Object;
    .locals 10

    move-object/from16 v0, p7

    instance-of v1, v0, LIs0;

    if-eqz v1, :cond_0

    move-object v1, v0

    check-cast v1, LIs0;

    iget v3, v1, LIs0;->i:I

    const/high16 v4, -0x80000000

    and-int v5, v3, v4

    if-eqz v5, :cond_0

    sub-int/2addr v3, v4

    iput v3, v1, LIs0;->i:I

    :goto_0
    move-object v7, v1

    goto :goto_1

    :cond_0
    new-instance v1, LIs0;

    invoke-direct {v1, p0, v0}, LIs0;-><init>(LOs0;LyF;)V

    goto :goto_0

    :goto_1
    iget-object v0, v7, LIs0;->g:Ljava/lang/Object;

    sget-object v8, LTG;->a:LTG;

    iget v1, v7, LIs0;->i:I

    const/4 v9, 0x1

    if-eqz v1, :cond_2

    if-ne v1, v9, :cond_1

    iget-object v1, v7, LIs0;->f:LOs0;

    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_2

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V

    new-instance v0, LJs0;

    move-object v2, p0

    move-object v1, p1

    move-object v3, p2

    move-object v5, p3

    move-object v4, p5

    move/from16 v6, p6

    invoke-direct/range {v0 .. v6}, LJs0;-><init>(Ljava/lang/String;LOs0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    const-string v1, "in_app_messages/"

    const-string v3, "/click"

    invoke-static {v1, p4, v3}, Lvk;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object p0, v7, LIs0;->f:LOs0;

    iput v9, v7, LIs0;->i:I

    iget-object v3, p0, LOs0;->a:Lym0;

    invoke-static {v3, v1, v0, v7}, LFB1;->u0(Lym0;Ljava/lang/String;Lorg/json/JSONObject;LAF;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v8, :cond_3

    return-object v8

    :cond_3
    move-object v1, p0

    :goto_2
    check-cast v0, LBl0;

    invoke-virtual {v0}, LBl0;->a()Z

    move-result v3

    iget v4, v0, LBl0;->a:I

    iget-object v5, v0, LBl0;->b:Ljava/lang/String;

    const-string v6, "engagement"

    if-eqz v3, :cond_4

    invoke-static {v5}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v6, v5}, LOs0;->i(Ljava/lang/String;Ljava/lang/String;)V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :cond_4
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v4, v6, v5}, LOs0;->h(ILjava/lang/String;Ljava/lang/String;)V

    new-instance v1, Lcom/onesignal/common/exceptions/BackendException;

    iget-object v0, v0, LBl0;->c:Ljava/lang/Integer;

    invoke-direct {v1, v4, v5, v0}, Lcom/onesignal/common/exceptions/BackendException;-><init>(ILjava/lang/String;Ljava/lang/Integer;)V

    throw v1
.end method

.method public final k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LAF;)Ljava/lang/Object;
    .locals 4

    instance-of v0, p5, LKs0;

    if-eqz v0, :cond_0

    move-object v0, p5

    check-cast v0, LKs0;

    iget v1, v0, LKs0;->i:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LKs0;->i:I

    goto :goto_0

    :cond_0
    new-instance v0, LKs0;

    invoke-direct {v0, p0, p5}, LKs0;-><init>(LOs0;LyF;)V

    :goto_0
    iget-object p5, v0, LKs0;->g:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LKs0;->i:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p1, v0, LKs0;->f:LOs0;

    invoke-static {p5}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p5}, Luh0;->S(Ljava/lang/Object;)V

    new-instance p5, LLs0;

    invoke-direct {p5, p1, p2, p3, p0}, LLs0;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LOs0;)V

    const-string p1, "in_app_messages/"

    const-string p2, "/impression"

    invoke-static {p1, p4, p2}, Lvk;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p0, v0, LKs0;->f:LOs0;

    iput v3, v0, LKs0;->i:I

    iget-object p2, p0, LOs0;->a:Lym0;

    invoke-static {p2, p1, p5, v0}, LFB1;->u0(Lym0;Ljava/lang/String;Lorg/json/JSONObject;LAF;)Ljava/lang/Object;

    move-result-object p5

    if-ne p5, v1, :cond_3

    return-object v1

    :cond_3
    move-object p1, p0

    :goto_1
    check-cast p5, LBl0;

    invoke-virtual {p5}, LBl0;->a()Z

    move-result p2

    iget p3, p5, LBl0;->a:I

    iget-object p4, p5, LBl0;->b:Ljava/lang/String;

    const-string v0, "impression"

    if-eqz p2, :cond_4

    invoke-static {p4}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0, p4}, LOs0;->i(Ljava/lang/String;Ljava/lang/String;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :cond_4
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p3, v0, p4}, LOs0;->h(ILjava/lang/String;Ljava/lang/String;)V

    new-instance p1, Lcom/onesignal/common/exceptions/BackendException;

    iget-object p2, p5, LBl0;->c:Ljava/lang/Integer;

    invoke-direct {p1, p3, p4, p2}, Lcom/onesignal/common/exceptions/BackendException;-><init>(ILjava/lang/String;Ljava/lang/Integer;)V

    throw p1
.end method

.method public final l(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LAF;)Ljava/lang/Object;
    .locals 9

    instance-of v1, p6, LMs0;

    if-eqz v1, :cond_0

    move-object v1, p6

    check-cast v1, LMs0;

    iget v2, v1, LMs0;->i:I

    const/high16 v3, -0x80000000

    and-int v5, v2, v3

    if-eqz v5, :cond_0

    sub-int/2addr v2, v3

    iput v2, v1, LMs0;->i:I

    :goto_0
    move-object v6, v1

    goto :goto_1

    :cond_0
    new-instance v1, LMs0;

    invoke-direct {v1, p0, p6}, LMs0;-><init>(LOs0;LyF;)V

    goto :goto_0

    :goto_1
    iget-object v0, v6, LMs0;->g:Ljava/lang/Object;

    sget-object v7, LTG;->a:LTG;

    iget v1, v6, LMs0;->i:I

    const/4 v8, 0x1

    if-eqz v1, :cond_2

    if-ne v1, v8, :cond_1

    iget-object v1, v6, LMs0;->f:LOs0;

    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_2

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V

    new-instance v0, LNs0;

    move-object v4, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v5, p5

    invoke-direct/range {v0 .. v5}, LNs0;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LOs0;Ljava/lang/String;)V

    const-string v1, "in_app_messages/"

    const-string v2, "/pageImpression"

    invoke-static {v1, p4, v2}, Lvk;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object p0, v6, LMs0;->f:LOs0;

    iput v8, v6, LMs0;->i:I

    iget-object v2, p0, LOs0;->a:Lym0;

    invoke-static {v2, v1, v0, v6}, LFB1;->u0(Lym0;Ljava/lang/String;Lorg/json/JSONObject;LAF;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v7, :cond_3

    return-object v7

    :cond_3
    move-object v1, p0

    :goto_2
    check-cast v0, LBl0;

    invoke-virtual {v0}, LBl0;->a()Z

    move-result v2

    iget v3, v0, LBl0;->a:I

    iget-object v5, v0, LBl0;->b:Ljava/lang/String;

    const-string v6, "page impression"

    if-eqz v2, :cond_4

    invoke-static {v5}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v6, v5}, LOs0;->i(Ljava/lang/String;Ljava/lang/String;)V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :cond_4
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v3, v6, v5}, LOs0;->h(ILjava/lang/String;Ljava/lang/String;)V

    new-instance v1, Lcom/onesignal/common/exceptions/BackendException;

    iget-object v0, v0, LBl0;->c:Ljava/lang/Integer;

    invoke-direct {v1, v3, v5, v0}, Lcom/onesignal/common/exceptions/BackendException;-><init>(ILjava/lang/String;Ljava/lang/Integer;)V

    throw v1
.end method
