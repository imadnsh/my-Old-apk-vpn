.class public final LJk2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lnp0;


# instance fields
.field public final a:Lym0;


# direct methods
.method public constructor <init>(Lym0;)V
    .locals 1

    const-string v0, "_httpClient"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LJk2;->a:Lym0;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;Ljava/util/Map;Ljava/util/ArrayList;Ljava/util/LinkedHashMap;Ljava/lang/String;LAF;)Ljava/lang/Object;
    .locals 13

    move-object/from16 v0, p6

    instance-of v1, v0, LGk2;

    if-eqz v1, :cond_0

    move-object v1, v0

    check-cast v1, LGk2;

    iget v2, v1, LGk2;->h:I

    const/high16 v3, -0x80000000

    and-int v4, v2, v3

    if-eqz v4, :cond_0

    sub-int/2addr v2, v3

    iput v2, v1, LGk2;->h:I

    goto :goto_0

    :cond_0
    new-instance v1, LGk2;

    invoke-direct {v1, p0, v0}, LGk2;-><init>(LJk2;LyF;)V

    :goto_0
    iget-object v0, v1, LGk2;->f:Ljava/lang/Object;

    sget-object v2, LTG;->a:LTG;

    iget v3, v1, LGk2;->h:I

    const/4 v4, 0x1

    if-eqz v3, :cond_2

    if-ne v3, v4, :cond_1

    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_2

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V

    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    invoke-interface {p2}, Ljava/util/Map;->isEmpty()Z

    move-result v3

    if-nez v3, :cond_3

    new-instance v3, Lorg/json/JSONObject;

    invoke-direct {v3}, Lorg/json/JSONObject;-><init>()V

    invoke-static {v3, p2}, LLV1;->R(Lorg/json/JSONObject;Ljava/util/Map;)V

    const-string p2, "identity"

    invoke-virtual {v0, p2, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_3
    invoke-interface/range {p3 .. p3}, Ljava/util/Collection;->isEmpty()Z

    move-result p2

    if-nez p2, :cond_5

    sget-object p2, LLz0;->a:LLz0;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string p2, "subscriptions"

    move-object/from16 v3, p3

    invoke-static {v3, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v5, Lorg/json/JSONArray;

    invoke-direct {v5}, Lorg/json/JSONArray;-><init>()V

    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_4

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LA22;

    invoke-static {v6}, LLz0;->b(LA22;)Lorg/json/JSONObject;

    move-result-object v6

    invoke-virtual {v5, v6}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    goto :goto_1

    :cond_4
    invoke-virtual {v0, p2, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_5
    invoke-interface/range {p4 .. p4}, Ljava/util/Map;->isEmpty()Z

    move-result p2

    if-nez p2, :cond_6

    new-instance p2, Lorg/json/JSONObject;

    invoke-direct {p2}, Lorg/json/JSONObject;-><init>()V

    move-object/from16 v3, p4

    invoke-static {p2, v3}, LLV1;->R(Lorg/json/JSONObject;Ljava/util/Map;)V

    const-string v3, "properties"

    invoke-virtual {v0, v3, p2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_6
    const-string p2, "refresh_device_metadata"

    invoke-virtual {v0, p2, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    const-string p2, "apps/"

    const-string v3, "/users"

    invoke-static {p2, p1, v3}, Lvk;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    new-instance v5, LAg1;

    const/16 v11, 0xf

    const/4 v12, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    move-object/from16 v10, p5

    invoke-direct/range {v5 .. v12}, LAg1;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    iput v4, v1, LGk2;->h:I

    iget-object p2, p0, LJk2;->a:Lym0;

    check-cast p2, Ltl0;

    invoke-virtual {p2, p1, v0, v5, v1}, Ltl0;->g(Ljava/lang/String;Lorg/json/JSONObject;LAg1;LAF;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v2, :cond_7

    return-object v2

    :cond_7
    :goto_2
    check-cast v0, LBl0;

    invoke-virtual {v0}, LBl0;->a()Z

    move-result p1

    iget-object p2, v0, LBl0;->b:Ljava/lang/String;

    if-eqz p1, :cond_8

    sget-object p1, LLz0;->a:LLz0;

    new-instance v0, Lorg/json/JSONObject;

    invoke-static {p2}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-direct {v0, p2}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0}, LLz0;->a(Lorg/json/JSONObject;)LoH;

    move-result-object p1

    return-object p1

    :cond_8
    new-instance p1, Lcom/onesignal/common/exceptions/BackendException;

    iget v1, v0, LBl0;->a:I

    iget-object v0, v0, LBl0;->c:Ljava/lang/Integer;

    invoke-direct {p1, v1, p2, v0}, Lcom/onesignal/common/exceptions/BackendException;-><init>(ILjava/lang/String;Ljava/lang/Integer;)V

    throw p1
.end method

.method public final b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LAF;)Ljava/lang/Object;
    .locals 13

    move-object/from16 v0, p5

    instance-of v1, v0, LHk2;

    if-eqz v1, :cond_0

    move-object v1, v0

    check-cast v1, LHk2;

    iget v2, v1, LHk2;->h:I

    const/high16 v3, -0x80000000

    and-int v4, v2, v3

    if-eqz v4, :cond_0

    sub-int/2addr v2, v3

    iput v2, v1, LHk2;->h:I

    goto :goto_0

    :cond_0
    new-instance v1, LHk2;

    invoke-direct {v1, p0, v0}, LHk2;-><init>(LJk2;LyF;)V

    :goto_0
    iget-object v0, v1, LHk2;->f:Ljava/lang/Object;

    sget-object v2, LTG;->a:LTG;

    iget v3, v1, LHk2;->h:I

    const/4 v4, 0x1

    if-eqz v3, :cond_2

    if-ne v3, v4, :cond_1

    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v3, "apps/"

    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "/users/by/"

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 p1, 0x2f

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    move-object/from16 p1, p3

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    new-instance v5, LAg1;

    const/16 v11, 0xf

    const/4 v12, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    move-object/from16 v10, p4

    invoke-direct/range {v5 .. v12}, LAg1;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    iput v4, v1, LHk2;->h:I

    iget-object p2, p0, LJk2;->a:Lym0;

    check-cast p2, Ltl0;

    invoke-virtual {p2, p1, v5, v1}, Ltl0;->d(Ljava/lang/String;LAg1;LAF;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v2, :cond_3

    return-object v2

    :cond_3
    :goto_1
    check-cast v0, LBl0;

    invoke-virtual {v0}, LBl0;->a()Z

    move-result p1

    iget-object p2, v0, LBl0;->b:Ljava/lang/String;

    if-eqz p1, :cond_4

    sget-object p1, LLz0;->a:LLz0;

    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0, p2}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0}, LLz0;->a(Lorg/json/JSONObject;)LoH;

    move-result-object p1

    return-object p1

    :cond_4
    new-instance p1, Lcom/onesignal/common/exceptions/BackendException;

    iget v1, v0, LBl0;->a:I

    iget-object v0, v0, LBl0;->c:Ljava/lang/Integer;

    invoke-direct {p1, v1, p2, v0}, Lcom/onesignal/common/exceptions/BackendException;-><init>(ILjava/lang/String;Ljava/lang/Integer;)V

    throw p1
.end method

.method public final c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lst1;ZLot1;Ljava/lang/String;LAF;)Ljava/lang/Object;
    .locals 17

    move-object/from16 v0, p0

    move-object/from16 v1, p4

    move-object/from16 v2, p6

    move-object/from16 v3, p8

    instance-of v4, v3, LIk2;

    if-eqz v4, :cond_0

    move-object v4, v3

    check-cast v4, LIk2;

    iget v5, v4, LIk2;->h:I

    const/high16 v6, -0x80000000

    and-int v7, v5, v6

    if-eqz v7, :cond_0

    sub-int/2addr v5, v6

    iput v5, v4, LIk2;->h:I

    goto :goto_0

    :cond_0
    new-instance v4, LIk2;

    invoke-direct {v4, v0, v3}, LIk2;-><init>(LJk2;LyF;)V

    :goto_0
    iget-object v3, v4, LIk2;->f:Ljava/lang/Object;

    sget-object v5, LTG;->a:LTG;

    iget v6, v4, LIk2;->h:I

    const/4 v7, 0x1

    const/4 v8, 0x0

    if-eqz v6, :cond_2

    if-ne v6, v7, :cond_1

    invoke-static {v3}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_3

    :cond_1
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_2
    invoke-static {v3}, Luh0;->S(Ljava/lang/Object;)V

    new-instance v3, Lorg/json/JSONObject;

    invoke-direct {v3}, Lorg/json/JSONObject;-><init>()V

    const-string v6, "refresh_device_metadata"

    move/from16 v9, p5

    invoke-virtual {v3, v6, v9}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    move-result-object v3

    iget-object v6, v1, Lst1;->a:Ljava/util/Map;

    iget-object v9, v1, Lst1;->f:Ljava/lang/Double;

    iget-object v10, v1, Lst1;->e:Ljava/lang/Double;

    iget-object v11, v1, Lst1;->d:Ljava/lang/String;

    iget-object v12, v1, Lst1;->c:Ljava/lang/String;

    iget-object v13, v1, Lst1;->b:Ljava/lang/String;

    if-nez v6, :cond_3

    if-nez v13, :cond_3

    if-nez v12, :cond_3

    if-nez v11, :cond_3

    if-nez v10, :cond_3

    if-eqz v9, :cond_a

    :cond_3
    sget-object v6, LLz0;->a:LLz0;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v6, Lorg/json/JSONObject;

    invoke-direct {v6}, Lorg/json/JSONObject;-><init>()V

    iget-object v1, v1, Lst1;->a:Ljava/util/Map;

    if-eqz v1, :cond_4

    new-instance v14, LMz0;

    invoke-direct {v14, v1}, LMz0;-><init>(Ljava/util/Map;)V

    new-instance v1, Lorg/json/JSONObject;

    invoke-direct {v1}, Lorg/json/JSONObject;-><init>()V

    invoke-virtual {v14, v1}, LMz0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    const-string v14, "tags"

    invoke-virtual {v6, v14, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_4
    if-eqz v13, :cond_5

    const-string v1, "language"

    invoke-virtual {v6, v1, v13}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_5
    if-eqz v12, :cond_6

    const-string v1, "timezone_id"

    invoke-virtual {v6, v1, v12}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_6
    if-eqz v10, :cond_7

    const-string v1, "lat"

    invoke-virtual {v6, v1, v10}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_7
    if-eqz v9, :cond_8

    const-string v1, "long"

    invoke-virtual {v6, v1, v9}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_8
    if-eqz v11, :cond_9

    const-string v1, "country"

    invoke-virtual {v6, v1, v11}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_9
    const-string v1, "properties"

    invoke-virtual {v3, v1, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_a
    iget-object v1, v2, Lot1;->a:Ljava/lang/Long;

    iget-object v6, v2, Lot1;->d:Ljava/util/List;

    iget-object v9, v2, Lot1;->c:Ljava/math/BigDecimal;

    iget-object v10, v2, Lot1;->b:Ljava/lang/Integer;

    if-nez v1, :cond_b

    if-nez v10, :cond_b

    if-nez v9, :cond_b

    if-eqz v6, :cond_13

    :cond_b
    sget-object v1, LLz0;->a:LLz0;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, Lorg/json/JSONObject;

    invoke-direct {v1}, Lorg/json/JSONObject;-><init>()V

    iget-object v2, v2, Lot1;->a:Ljava/lang/Long;

    if-eqz v2, :cond_c

    const-string v11, "session_time"

    invoke-virtual {v1, v11, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_c
    if-eqz v10, :cond_d

    const-string v2, "session_count"

    invoke-virtual {v1, v2, v10}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_d
    if-eqz v9, :cond_e

    invoke-virtual {v9}, Ljava/math/BigDecimal;->toString()Ljava/lang/String;

    move-result-object v2

    goto :goto_1

    :cond_e
    move-object v2, v8

    :goto_1
    if-eqz v2, :cond_f

    const-string v9, "amount_spent"

    invoke-virtual {v1, v9, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_f
    const-string v2, "create"

    sget-object v9, LKz0;->i:LKz0;

    invoke-static {v9, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz v6, :cond_12

    new-instance v2, Lorg/json/JSONArray;

    invoke-direct {v2}, Lorg/json/JSONArray;-><init>()V

    check-cast v6, Ljava/lang/Iterable;

    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :cond_10
    :goto_2
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_11

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    invoke-virtual {v9, v10}, LKz0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lorg/json/JSONObject;

    if-eqz v10, :cond_10

    invoke-virtual {v2, v10}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    goto :goto_2

    :cond_11
    const-string v6, "purchases"

    invoke-virtual {v1, v6, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_12
    const-string v2, "deltas"

    invoke-virtual {v3, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_13
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "apps/"

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    move-object/from16 v2, p1

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "/users/by/"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-object/from16 v2, p2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v2, 0x2f

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    move-object/from16 v2, p3

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v3}, Lbz0;->n(Ljava/lang/Object;)V

    new-instance v9, LAg1;

    const/16 v15, 0xf

    const/16 v16, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    move-object/from16 v14, p7

    invoke-direct/range {v9 .. v16}, LAg1;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    iput v7, v4, LIk2;->h:I

    iget-object v2, v0, LJk2;->a:Lym0;

    check-cast v2, Ltl0;

    invoke-virtual {v2, v1, v3, v9, v4}, Ltl0;->f(Ljava/lang/String;Lorg/json/JSONObject;LAg1;LAF;)Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v5, :cond_14

    return-object v5

    :cond_14
    :goto_3
    check-cast v3, LBl0;

    invoke-virtual {v3}, LBl0;->a()Z

    move-result v1

    iget-object v2, v3, LBl0;->b:Ljava/lang/String;

    if-eqz v1, :cond_19

    if-eqz v2, :cond_15

    new-instance v1, Lorg/json/JSONObject;

    invoke-direct {v1, v2}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    goto :goto_4

    :cond_15
    move-object v1, v8

    :goto_4
    if-eqz v1, :cond_16

    const-string v2, "ryw_token"

    invoke-static {v2, v1}, LLV1;->f0(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/String;

    move-result-object v2

    goto :goto_5

    :cond_16
    move-object v2, v8

    :goto_5
    if-eqz v1, :cond_17

    const-string v3, "ryw_delay"

    invoke-static {v3, v1}, LLV1;->e0(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/Long;

    move-result-object v1

    goto :goto_6

    :cond_17
    move-object v1, v8

    :goto_6
    if-eqz v2, :cond_18

    new-instance v3, LuK1;

    invoke-direct {v3, v2, v1}, LuK1;-><init>(Ljava/lang/String;Ljava/lang/Long;)V

    return-object v3

    :cond_18
    return-object v8

    :cond_19
    new-instance v1, Lcom/onesignal/common/exceptions/BackendException;

    iget v4, v3, LBl0;->a:I

    iget-object v3, v3, LBl0;->c:Ljava/lang/Integer;

    invoke-direct {v1, v4, v2, v3}, Lcom/onesignal/common/exceptions/BackendException;-><init>(ILjava/lang/String;Ljava/lang/Integer;)V

    throw v1
.end method
