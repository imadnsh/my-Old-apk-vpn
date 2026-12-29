.class public final LGD;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcm0;


# instance fields
.field public final a:Lj41;

.field public final b:Ljava/util/LinkedHashMap;

.field public final c:Ljava/util/ArrayList;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lj41;

    invoke-direct {v0}, Lj41;-><init>()V

    iput-object v0, p0, LGD;->a:Lj41;

    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object v0, p0, LGD;->b:Ljava/util/LinkedHashMap;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, LGD;->c:Ljava/util/ArrayList;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 11

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iget-object v1, p0, LGD;->c:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_0
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_8

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lkotlin/Pair;

    iget-object v4, v3, Lkotlin/Pair;->a:Ljava/lang/Object;

    check-cast v4, Lbm0;

    iget-object v3, v3, Lkotlin/Pair;->b:Ljava/lang/Object;

    check-cast v3, LPA;

    move-object v5, v4

    check-cast v5, Lsp0;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v6, p0, LGD;->b:Ljava/util/LinkedHashMap;

    const-string v7, "indexedTokens"

    invoke-static {v6, v7}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v7, v5, Lsp0;->a:Ljava/lang/String;

    invoke-virtual {v6, v7}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/util/Map;

    if-nez v7, :cond_1

    goto :goto_0

    :cond_1
    sget-object v8, Ltp0;->USER:Ltp0;

    invoke-interface {v7, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    if-eqz v7, :cond_0

    iget-object v5, v5, Lsp0;->a:Ljava/lang/String;

    invoke-virtual {v6, v5}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/Map;

    const/4 v6, 0x0

    if-nez v5, :cond_2

    goto :goto_2

    :cond_2
    const/4 v7, 0x2

    new-array v7, v7, [LuK1;

    invoke-interface {v5, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    const/4 v9, 0x0

    aput-object v8, v7, v9

    sget-object v8, Ltp0;->SUBSCRIPTION:Ltp0;

    invoke-interface {v5, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    const/4 v8, 0x1

    aput-object v5, v7, v8

    invoke-static {v7}, Lli;->u0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v5

    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-nez v7, :cond_3

    goto :goto_1

    :cond_3
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-nez v7, :cond_4

    goto :goto_1

    :cond_4
    move-object v7, v6

    check-cast v7, LuK1;

    iget-object v7, v7, LuK1;->a:Ljava/lang/String;

    :cond_5
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    move-object v9, v8

    check-cast v9, LuK1;

    iget-object v9, v9, LuK1;->a:Ljava/lang/String;

    invoke-virtual {v7, v9}, Ljava/lang/String;->compareTo(Ljava/lang/Object;)I

    move-result v10

    if-gez v10, :cond_6

    move-object v6, v8

    move-object v7, v9

    :cond_6
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-nez v8, :cond_5

    :goto_1
    check-cast v6, LuK1;

    :goto_2
    move-object v5, v3

    check-cast v5, LnB0;

    invoke-virtual {v5}, LnB0;->R()Z

    move-result v5

    if-nez v5, :cond_7

    move-object v5, v3

    check-cast v5, LQA;

    invoke-virtual {v5, v6}, LnB0;->T(Ljava/lang/Object;)Z

    :cond_7
    new-instance v5, Lkotlin/Pair;

    invoke-direct {v5, v4, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto/16 :goto_0

    :cond_8
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->removeAll(Ljava/util/Collection;)Z

    return-void
.end method

.method public final b(Lsp0;LAF;)Ljava/lang/Object;
    .locals 4

    instance-of v0, p2, LED;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, LED;

    iget v1, v0, LED;->k:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LED;->k:I

    goto :goto_0

    :cond_0
    new-instance v0, LED;

    invoke-direct {v0, p0, p2}, LED;-><init>(LGD;LyF;)V

    :goto_0
    iget-object p2, v0, LED;->i:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LED;->k:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p1, v0, LED;->h:Lj41;

    iget-object v1, v0, LED;->g:Lsp0;

    iget-object v0, v0, LED;->f:LGD;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    move-object p2, p1

    move-object p1, v1

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    iput-object p0, v0, LED;->f:LGD;

    iput-object p1, v0, LED;->g:Lsp0;

    iget-object p2, p0, LGD;->a:Lj41;

    iput-object p2, v0, LED;->h:Lj41;

    iput v3, v0, LED;->k:I

    invoke-virtual {p2, v0}, Lj41;->e(LyF;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v1, :cond_3

    return-object v1

    :cond_3
    move-object v0, p0

    :goto_1
    const/4 v1, 0x0

    :try_start_0
    invoke-static {}, LC90;->a()LQA;

    move-result-object v2

    new-instance v3, Lkotlin/Pair;

    invoke-direct {v3, p1, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    iget-object p1, v0, LGD;->c:Ljava/util/ArrayList;

    invoke-virtual {p1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v0}, LGD;->a()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {p2, v1}, Lj41;->g(Ljava/lang/Object;)V

    return-object v2

    :catchall_0
    move-exception p1

    invoke-virtual {p2, v1}, Lj41;->g(Ljava/lang/Object;)V

    throw p1
.end method

.method public final c()V
    .locals 7

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iget-object v1, p0, LGD;->c:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lkotlin/Pair;

    iget-object v4, v3, Lkotlin/Pair;->a:Ljava/lang/Object;

    check-cast v4, Lbm0;

    iget-object v3, v3, Lkotlin/Pair;->b:Ljava/lang/Object;

    check-cast v3, LPA;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-object v5, v3

    check-cast v5, LnB0;

    invoke-virtual {v5}, LnB0;->R()Z

    move-result v5

    if-nez v5, :cond_0

    const/4 v5, 0x0

    move-object v6, v3

    check-cast v6, LQA;

    invoke-virtual {v6, v5}, LnB0;->T(Ljava/lang/Object;)Z

    :cond_0
    new-instance v5, Lkotlin/Pair;

    invoke-direct {v5, v4, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->removeAll(Ljava/util/Collection;)Z

    return-void
.end method

.method public final d(Ljava/lang/String;Ltp0;LuK1;LAF;)Ljava/lang/Object;
    .locals 4

    instance-of v0, p4, LFD;

    if-eqz v0, :cond_0

    move-object v0, p4

    check-cast v0, LFD;

    iget v1, v0, LFD;->m:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LFD;->m:I

    goto :goto_0

    :cond_0
    new-instance v0, LFD;

    invoke-direct {v0, p0, p4}, LFD;-><init>(LGD;LyF;)V

    :goto_0
    iget-object p4, v0, LFD;->k:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LFD;->m:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p1, v0, LFD;->j:Lj41;

    iget-object p3, v0, LFD;->i:LuK1;

    iget-object p2, v0, LFD;->h:Ltp0;

    iget-object v1, v0, LFD;->g:Ljava/lang/String;

    iget-object v0, v0, LFD;->f:LGD;

    invoke-static {p4}, Luh0;->S(Ljava/lang/Object;)V

    move-object p4, p1

    move-object p1, v1

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p4}, Luh0;->S(Ljava/lang/Object;)V

    iput-object p0, v0, LFD;->f:LGD;

    iput-object p1, v0, LFD;->g:Ljava/lang/String;

    iput-object p2, v0, LFD;->h:Ltp0;

    iput-object p3, v0, LFD;->i:LuK1;

    iget-object p4, p0, LGD;->a:Lj41;

    iput-object p4, v0, LFD;->j:Lj41;

    iput v3, v0, LFD;->m:I

    invoke-virtual {p4, v0}, Lj41;->e(LyF;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v1, :cond_3

    return-object v1

    :cond_3
    move-object v0, p0

    :goto_1
    const/4 v1, 0x0

    :try_start_0
    iget-object v2, v0, LGD;->b:Ljava/util/LinkedHashMap;

    invoke-virtual {v2, p1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    if-nez v3, :cond_4

    new-instance v3, Ljava/util/LinkedHashMap;

    invoke-direct {v3}, Ljava/util/LinkedHashMap;-><init>()V

    invoke-interface {v2, p1, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_2

    :catchall_0
    move-exception p1

    goto :goto_3

    :cond_4
    :goto_2
    check-cast v3, Ljava/util/Map;

    invoke-interface {v3, p2, p3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v0}, LGD;->a()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {p4, v1}, Lj41;->g(Ljava/lang/Object;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :goto_3
    invoke-virtual {p4, v1}, Lj41;->g(Ljava/lang/Object;)V

    throw p1
.end method
