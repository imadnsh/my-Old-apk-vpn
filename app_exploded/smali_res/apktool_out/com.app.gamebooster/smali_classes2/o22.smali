.class public final Lo22;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lgp0;


# instance fields
.field public final a:Lym0;


# direct methods
.method public constructor <init>(Lym0;)V
    .locals 1

    const-string v0, "_httpClient"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lo22;->a:Lym0;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LA22;Ljava/lang/String;LAF;)Ljava/io/Serializable;
    .locals 14

    move-object/from16 v0, p6

    instance-of v1, v0, Lj22;

    if-eqz v1, :cond_0

    move-object v1, v0

    check-cast v1, Lj22;

    iget v2, v1, Lj22;->h:I

    const/high16 v3, -0x80000000

    and-int v4, v2, v3

    if-eqz v4, :cond_0

    sub-int/2addr v2, v3

    iput v2, v1, Lj22;->h:I

    goto :goto_0

    :cond_0
    new-instance v1, Lj22;

    invoke-direct {v1, p0, v0}, Lj22;-><init>(Lo22;LyF;)V

    :goto_0
    iget-object v0, v1, Lj22;->f:Ljava/lang/Object;

    sget-object v2, LTG;->a:LTG;

    iget v3, v1, Lj22;->h:I

    const-string v4, "subscription"

    const/4 v5, 0x1

    if-eqz v3, :cond_2

    if-ne v3, v5, :cond_1

    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V

    sget-object v0, LLz0;->a:LLz0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static/range {p4 .. p4}, LLz0;->b(LA22;)Lorg/json/JSONObject;

    move-result-object v0

    new-instance v3, Lorg/json/JSONObject;

    invoke-direct {v3}, Lorg/json/JSONObject;-><init>()V

    invoke-virtual {v3, v4, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object v0

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v6, "apps/"

    invoke-direct {v3, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "/users/by/"

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-object/from16 p1, p2

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 p1, 0x2f

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    move-object/from16 p1, p3

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "/subscriptions"

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    new-instance v6, LAg1;

    const/16 v12, 0xf

    const/4 v13, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    move-object/from16 v11, p5

    invoke-direct/range {v6 .. v13}, LAg1;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    iput v5, v1, Lj22;->h:I

    iget-object v3, p0, Lo22;->a:Lym0;

    check-cast v3, Ltl0;

    invoke-virtual {v3, p1, v0, v6, v1}, Ltl0;->g(Ljava/lang/String;Lorg/json/JSONObject;LAg1;LAF;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v2, :cond_3

    return-object v2

    :cond_3
    :goto_1
    check-cast v0, LBl0;

    invoke-virtual {v0}, LBl0;->a()Z

    move-result p1

    iget-object v1, v0, LBl0;->b:Ljava/lang/String;

    if-eqz p1, :cond_9

    const/4 p1, 0x0

    if-eqz v1, :cond_4

    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0, v1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    goto :goto_2

    :cond_4
    move-object v0, p1

    :goto_2
    if-eqz v0, :cond_5

    invoke-static {v4, v0}, LLV1;->d0(Ljava/lang/String;Lorg/json/JSONObject;)Lorg/json/JSONObject;

    move-result-object v1

    goto :goto_3

    :cond_5
    move-object v1, p1

    :goto_3
    if-eqz v1, :cond_8

    const-string v2, "id"

    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v3

    if-nez v3, :cond_6

    goto :goto_4

    :cond_6
    const-string v3, "ryw_token"

    invoke-static {v3, v0}, LLV1;->f0(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/String;

    move-result-object v3

    const-string v4, "ryw_delay"

    invoke-static {v4, v0}, LLV1;->e0(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/Long;

    move-result-object v0

    if-eqz v3, :cond_7

    new-instance p1, LuK1;

    invoke-direct {p1, v3, v0}, LuK1;-><init>(Ljava/lang/String;Ljava/lang/Long;)V

    :cond_7
    new-instance v0, Lkotlin/Pair;

    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object v0

    :cond_8
    :goto_4
    return-object p1

    :cond_9
    new-instance p1, Lcom/onesignal/common/exceptions/BackendException;

    iget v2, v0, LBl0;->a:I

    iget-object v0, v0, LBl0;->c:Ljava/lang/Integer;

    invoke-direct {p1, v2, v1, v0}, Lcom/onesignal/common/exceptions/BackendException;-><init>(ILjava/lang/String;Ljava/lang/Integer;)V

    throw p1
.end method

.method public final b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LAF;)Ljava/lang/Object;
    .locals 18

    move-object/from16 v0, p0

    move-object/from16 v1, p4

    instance-of v2, v1, Lk22;

    if-eqz v2, :cond_0

    move-object v2, v1

    check-cast v2, Lk22;

    iget v3, v2, Lk22;->h:I

    const/high16 v4, -0x80000000

    and-int v5, v3, v4

    if-eqz v5, :cond_0

    sub-int/2addr v3, v4

    iput v3, v2, Lk22;->h:I

    :goto_0
    move-object v9, v2

    goto :goto_1

    :cond_0
    new-instance v2, Lk22;

    invoke-direct {v2, v0, v1}, Lk22;-><init>(Lo22;LyF;)V

    goto :goto_0

    :goto_1
    iget-object v1, v9, Lk22;->f:Ljava/lang/Object;

    sget-object v2, LTG;->a:LTG;

    iget v3, v9, Lk22;->h:I

    const/4 v4, 0x1

    if-eqz v3, :cond_2

    if-ne v3, v4, :cond_1

    invoke-static {v1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_2

    :cond_1
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_2
    invoke-static {v1}, Luh0;->S(Ljava/lang/Object;)V

    const-string v1, "apps/"

    const-string v3, "/subscriptions/"

    move-object/from16 v5, p1

    move-object/from16 v6, p2

    invoke-static {v1, v5, v3, v6}, LMm1;->s(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    new-instance v8, LAg1;

    const/16 v16, 0xf

    const/16 v17, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    move-object/from16 v15, p3

    move-object v10, v8

    invoke-direct/range {v10 .. v17}, LAg1;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    iput v4, v9, Lk22;->h:I

    iget-object v3, v0, Lo22;->a:Lym0;

    check-cast v3, Ltl0;

    iget-object v4, v3, Ltl0;->c:LpD;

    invoke-virtual {v4}, LmV1;->a()LQ01;

    move-result-object v4

    check-cast v4, LoD;

    invoke-virtual {v4}, LoD;->getHttpTimeout()I

    move-result v7

    const-string v5, "DELETE"

    const/4 v6, 0x0

    move-object v4, v1

    invoke-virtual/range {v3 .. v9}, Ltl0;->e(Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;ILAg1;LAF;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v2, :cond_3

    return-object v2

    :cond_3
    :goto_2
    check-cast v1, LBl0;

    invoke-virtual {v1}, LBl0;->a()Z

    move-result v2

    if-eqz v2, :cond_4

    sget-object v1, LTi2;->a:LTi2;

    return-object v1

    :cond_4
    new-instance v2, Lcom/onesignal/common/exceptions/BackendException;

    iget v3, v1, LBl0;->a:I

    iget-object v4, v1, LBl0;->b:Ljava/lang/String;

    iget-object v1, v1, LBl0;->c:Ljava/lang/Integer;

    invoke-direct {v2, v3, v4, v1}, Lcom/onesignal/common/exceptions/BackendException;-><init>(ILjava/lang/String;Ljava/lang/Integer;)V

    throw v2
.end method

.method public final c(Ljava/lang/String;Ljava/lang/String;LAF;)Ljava/io/Serializable;
    .locals 5

    instance-of v0, p3, Ll22;

    if-eqz v0, :cond_0

    move-object v0, p3

    check-cast v0, Ll22;

    iget v1, v0, Ll22;->h:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Ll22;->h:I

    goto :goto_0

    :cond_0
    new-instance v0, Ll22;

    invoke-direct {v0, p0, p3}, Ll22;-><init>(Lo22;LyF;)V

    :goto_0
    iget-object p3, v0, Ll22;->f:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Ll22;->h:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    const-string p3, "/subscriptions/"

    const-string v2, "/user/identity"

    const-string v4, "apps/"

    invoke-static {v4, p1, p3, p2, v2}, LLz;->k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput v3, v0, Ll22;->h:I

    iget-object p2, p0, Lo22;->a:Lym0;

    invoke-static {p2, p1, v0}, LFB1;->d0(Lym0;Ljava/lang/String;LAF;)Ljava/lang/Object;

    move-result-object p3

    if-ne p3, v1, :cond_3

    return-object v1

    :cond_3
    :goto_1
    check-cast p3, LBl0;

    invoke-virtual {p3}, LBl0;->a()Z

    move-result p1

    iget-object p2, p3, LBl0;->b:Ljava/lang/String;

    if-eqz p1, :cond_6

    new-instance p1, Lorg/json/JSONObject;

    invoke-static {p2}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-direct {p1, p2}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    const-string p2, "identity"

    invoke-static {p2, p1}, LLV1;->d0(Ljava/lang/String;Lorg/json/JSONObject;)Lorg/json/JSONObject;

    move-result-object p1

    if-eqz p1, :cond_5

    invoke-static {p1}, LLV1;->j0(Lorg/json/JSONObject;)Ljava/util/HashMap;

    move-result-object p1

    new-instance p2, Ljava/util/LinkedHashMap;

    invoke-virtual {p1}, Ljava/util/HashMap;->size()I

    move-result p3

    invoke-static {p3}, LgW0;->e0(I)I

    move-result p3

    invoke-direct {p2, p3}, Ljava/util/LinkedHashMap;-><init>(I)V

    invoke-virtual {p1}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    move-result-object p1

    check-cast p1, Ljava/lang/Iterable;

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p3

    if-eqz p3, :cond_4

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Ljava/util/Map$Entry;

    invoke-interface {p3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v0

    invoke-interface {p3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object p3

    invoke-static {p3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p3

    invoke-interface {p2, v0, p3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_2

    :cond_4
    return-object p2

    :cond_5
    sget-object p1, Lt00;->a:Lt00;

    return-object p1

    :cond_6
    new-instance p1, Lcom/onesignal/common/exceptions/BackendException;

    iget v0, p3, LBl0;->a:I

    iget-object p3, p3, LBl0;->c:Ljava/lang/Integer;

    invoke-direct {p1, v0, p2, p3}, Lcom/onesignal/common/exceptions/BackendException;-><init>(ILjava/lang/String;Ljava/lang/Integer;)V

    throw p1
.end method

.method public final d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LAF;)Ljava/lang/Object;
    .locals 13

    move-object/from16 v0, p6

    instance-of v1, v0, Lm22;

    if-eqz v1, :cond_0

    move-object v1, v0

    check-cast v1, Lm22;

    iget v2, v1, Lm22;->h:I

    const/high16 v3, -0x80000000

    and-int v4, v2, v3

    if-eqz v4, :cond_0

    sub-int/2addr v2, v3

    iput v2, v1, Lm22;->h:I

    goto :goto_0

    :cond_0
    new-instance v1, Lm22;

    invoke-direct {v1, p0, v0}, Lm22;-><init>(Lo22;LyF;)V

    :goto_0
    iget-object v0, v1, Lm22;->f:Ljava/lang/Object;

    sget-object v2, LTG;->a:LTG;

    iget v3, v1, Lm22;->h:I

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

    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    new-instance v3, Lorg/json/JSONObject;

    invoke-direct {v3}, Lorg/json/JSONObject;-><init>()V

    move-object/from16 v5, p3

    move-object/from16 v6, p4

    invoke-virtual {v3, v5, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object v3

    const-string v5, "identity"

    invoke-virtual {v0, v5, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object v0

    const-string v3, "/subscriptions/"

    const-string v5, "/owner"

    const-string v6, "apps/"

    invoke-static {v6, p1, v3, p2, v5}, LLz;->k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    new-instance v5, LAg1;

    const/16 v11, 0xf

    const/4 v12, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    move-object/from16 v10, p5

    invoke-direct/range {v5 .. v12}, LAg1;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    iput v4, v1, Lm22;->h:I

    iget-object p2, p0, Lo22;->a:Lym0;

    check-cast p2, Ltl0;

    invoke-virtual {p2, p1, v0, v5, v1}, Ltl0;->f(Ljava/lang/String;Lorg/json/JSONObject;LAg1;LAF;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v2, :cond_3

    return-object v2

    :cond_3
    :goto_1
    check-cast v0, LBl0;

    invoke-virtual {v0}, LBl0;->a()Z

    move-result p1

    if-eqz p1, :cond_4

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :cond_4
    new-instance p1, Lcom/onesignal/common/exceptions/BackendException;

    iget p2, v0, LBl0;->a:I

    iget-object v1, v0, LBl0;->b:Ljava/lang/String;

    iget-object v0, v0, LBl0;->c:Ljava/lang/Integer;

    invoke-direct {p1, p2, v1, v0}, Lcom/onesignal/common/exceptions/BackendException;-><init>(ILjava/lang/String;Ljava/lang/Integer;)V

    throw p1
.end method

.method public final e(Ljava/lang/String;Ljava/lang/String;LA22;Ljava/lang/String;LAF;)Ljava/lang/Object;
    .locals 13

    move-object/from16 v0, p5

    instance-of v1, v0, Ln22;

    if-eqz v1, :cond_0

    move-object v1, v0

    check-cast v1, Ln22;

    iget v2, v1, Ln22;->h:I

    const/high16 v3, -0x80000000

    and-int v4, v2, v3

    if-eqz v4, :cond_0

    sub-int/2addr v2, v3

    iput v2, v1, Ln22;->h:I

    goto :goto_0

    :cond_0
    new-instance v1, Ln22;

    invoke-direct {v1, p0, v0}, Ln22;-><init>(Lo22;LyF;)V

    :goto_0
    iget-object v0, v1, Ln22;->f:Ljava/lang/Object;

    sget-object v2, LTG;->a:LTG;

    iget v3, v1, Ln22;->h:I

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

    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    sget-object v3, LLz0;->a:LLz0;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static/range {p3 .. p3}, LLz0;->b(LA22;)Lorg/json/JSONObject;

    move-result-object v3

    const-string v5, "subscription"

    invoke-virtual {v0, v5, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object v0

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v5, "apps/"

    invoke-direct {v3, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "/subscriptions/"

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    new-instance v5, LAg1;

    const/16 v11, 0xf

    const/4 v12, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    move-object/from16 v10, p4

    invoke-direct/range {v5 .. v12}, LAg1;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    iput v4, v1, Ln22;->h:I

    iget-object p2, p0, Lo22;->a:Lym0;

    check-cast p2, Ltl0;

    invoke-virtual {p2, p1, v0, v5, v1}, Ltl0;->f(Ljava/lang/String;Lorg/json/JSONObject;LAg1;LAF;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v2, :cond_3

    return-object v2

    :cond_3
    :goto_1
    check-cast v0, LBl0;

    invoke-virtual {v0}, LBl0;->a()Z

    move-result p1

    iget-object p2, v0, LBl0;->b:Ljava/lang/String;

    if-eqz p1, :cond_8

    const/4 p1, 0x0

    if-eqz p2, :cond_4

    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0, p2}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    goto :goto_2

    :cond_4
    move-object v0, p1

    :goto_2
    if-eqz v0, :cond_5

    const-string p2, "ryw_token"

    invoke-static {p2, v0}, LLV1;->f0(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/String;

    move-result-object p2

    goto :goto_3

    :cond_5
    move-object p2, p1

    :goto_3
    if-eqz v0, :cond_6

    const-string v1, "ryw_delay"

    invoke-static {v1, v0}, LLV1;->e0(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/Long;

    move-result-object v0

    goto :goto_4

    :cond_6
    move-object v0, p1

    :goto_4
    if-eqz p2, :cond_7

    new-instance p1, LuK1;

    invoke-direct {p1, p2, v0}, LuK1;-><init>(Ljava/lang/String;Ljava/lang/Long;)V

    :cond_7
    return-object p1

    :cond_8
    new-instance p1, Lcom/onesignal/common/exceptions/BackendException;

    iget v1, v0, LBl0;->a:I

    iget-object v0, v0, LBl0;->c:Ljava/lang/Integer;

    invoke-direct {p1, v1, p2, v0}, Lcom/onesignal/common/exceptions/BackendException;-><init>(ILjava/lang/String;Ljava/lang/Integer;)V

    throw p1
.end method
