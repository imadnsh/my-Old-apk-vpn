.class public final LSt0;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public f:I

.field public final synthetic g:Lbt0;

.field public final synthetic h:LYs0;

.field public final synthetic i:LPt0;


# direct methods
.method public constructor <init>(Lbt0;LYs0;LPt0;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lbt0;",
            "LYs0;",
            "LPt0;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, LSt0;->g:Lbt0;

    iput-object p2, p0, LSt0;->h:LYs0;

    iput-object p3, p0, LSt0;->i:LPt0;

    const/4 p1, 0x1

    invoke-direct {p0, p1, p4}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(LyF;)LyF;
    .locals 4

    new-instance v0, LSt0;

    iget-object v1, p0, LSt0;->h:LYs0;

    iget-object v2, p0, LSt0;->i:LPt0;

    iget-object v3, p0, LSt0;->g:Lbt0;

    invoke-direct {v0, v3, v1, v2, p1}, LSt0;-><init>(Lbt0;LYs0;LPt0;LyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, LyF;

    invoke-virtual {p0, p1}, LSt0;->create(LyF;)LyF;

    move-result-object p1

    check-cast p1, LSt0;

    sget-object v0, LTi2;->a:LTi2;

    invoke-virtual {p1, v0}, LSt0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LSt0;->f:I

    const/4 v2, 0x4

    const/4 v3, 0x3

    const/4 v4, 0x1

    const/4 v5, 0x2

    iget-object v6, p0, LSt0;->h:LYs0;

    iget-object v7, p0, LSt0;->i:LPt0;

    iget-object v8, p0, LSt0;->g:Lbt0;

    if-eqz v1, :cond_4

    if-eq v1, v4, :cond_3

    if-eq v1, v5, :cond_2

    if-eq v1, v3, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_8

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_3

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_2

    :cond_3
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_4
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-boolean p1, v6, LYs0;->i:Z

    if-eqz p1, :cond_5

    const/4 p1, 0x0

    goto :goto_0

    :cond_5
    iput-boolean v4, v6, LYs0;->i:Z

    move p1, v4

    :goto_0
    iput-boolean p1, v8, Lbt0;->h:Z

    iput v4, p0, LSt0;->f:I

    invoke-static {v7, v6, v8, p0}, LPt0;->z(LPt0;LYs0;Lbt0;LP32;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_6

    goto/16 :goto_7

    :cond_6
    :goto_1
    iget-object p1, v8, Lbt0;->f:Ljava/util/ArrayList;

    iput v5, p0, LSt0;->f:I

    invoke-static {v7, v6, p1, p0}, LPt0;->v(LPt0;LYs0;Ljava/util/ArrayList;LP32;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_7

    goto/16 :goto_7

    :cond_7
    :goto_2
    invoke-static {v7, v8}, LPt0;->x(LPt0;Lbt0;)V

    iput v3, p0, LSt0;->f:I

    invoke-static {v7, v6, v8, p0}, LPt0;->A(LPt0;LYs0;Lbt0;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_8

    goto/16 :goto_7

    :cond_8
    :goto_3
    iget-object p1, v7, LPt0;->e:Lop0;

    iget-object v1, v8, Lbt0;->g:Lqt0;

    if-eqz v1, :cond_f

    iget-object v3, v1, Lqt0;->a:Lorg/json/JSONObject;

    if-eqz v3, :cond_e

    sget-object v4, LNz0;->a:LNz0;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v3}, Lorg/json/JSONObject;->keys()Ljava/util/Iterator;

    move-result-object v4

    const-string v5, "keys(...)"

    invoke-static {v4, v5}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v5, Ljava/util/LinkedHashMap;

    invoke-direct {v5}, Ljava/util/LinkedHashMap;-><init>()V

    :catchall_0
    :goto_4
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_d

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/String;

    :try_start_0
    invoke-virtual {v3, v9}, Lorg/json/JSONObject;->opt(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v10

    instance-of v11, v10, Lorg/json/JSONArray;

    if-nez v11, :cond_c

    instance-of v11, v10, Lorg/json/JSONObject;

    if-eqz v11, :cond_9

    goto :goto_6

    :cond_9
    invoke-virtual {v3, v9}, Lorg/json/JSONObject;->isNull(Ljava/lang/String;)Z

    move-result v11
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const-string v12, ""

    if-nez v11, :cond_b

    :try_start_1
    invoke-virtual {v12, v10}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_a

    goto :goto_5

    :cond_a
    invoke-virtual {v10}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v10

    invoke-interface {v5, v9, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_4

    :cond_b
    :goto_5
    invoke-interface {v5, v9, v12}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_4

    :cond_c
    :goto_6
    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    const-string v11, "Omitting key \'"

    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v9, "\'! sendTags DO NOT supported nested values!"

    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v9

    const/4 v10, 0x0

    invoke-static {v9, v10}, LPS0;->g(Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_4

    :cond_d
    move-object v3, p1

    check-cast v3, LOk2;

    invoke-virtual {v3, v5}, LOk2;->a(Ljava/util/HashMap;)V

    :cond_e
    iget-object v1, v1, Lqt0;->b:Lorg/json/JSONArray;

    if-eqz v1, :cond_f

    sget-object v3, LNz0;->a:LNz0;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v1}, LNz0;->e(Lorg/json/JSONArray;)Ljava/util/LinkedHashSet;

    move-result-object v1

    check-cast p1, LOk2;

    invoke-virtual {p1, v1}, LOk2;->e(Ljava/util/AbstractCollection;)V

    :cond_f
    iget-object p1, v6, LYs0;->a:Ljava/lang/String;

    iget-object v1, v8, Lbt0;->e:Ljava/util/ArrayList;

    iput v2, p0, LSt0;->f:I

    invoke-static {v7, p1, v1, p0}, LPt0;->y(LPt0;Ljava/lang/String;Ljava/util/ArrayList;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_10

    :goto_7
    return-object v0

    :cond_10
    :goto_8
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
