.class public abstract Lcom/vungle/ads/internal/ilrd/provider/a;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static a(Ljava/lang/Iterable;Ljava/util/Set;Lkotlin/jvm/functions/Function1;)Ljava/lang/String;
    .locals 8

    const-string v0, "keys"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "exclude"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "value"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_5

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-interface {p1, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_0

    invoke-interface {p2, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    const-string v3, "element"

    const-string v4, "key"

    if-nez v2, :cond_1

    sget-object v2, LbC0;->INSTANCE:LbC0;

    invoke-static {v1, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v2, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LOB0;

    goto :goto_0

    :cond_1
    instance-of v5, v2, Ljava/lang/Number;

    if-eqz v5, :cond_3

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->doubleValue()D

    move-result-wide v5

    invoke-static {v5, v6}, Ljava/lang/Double;->isInfinite(D)Z

    move-result v7

    if-nez v7, :cond_2

    invoke-static {v5, v6}, Ljava/lang/Double;->isNaN(D)Z

    move-result v5

    if-nez v5, :cond_2

    invoke-static {v2}, LQB0;->a(Ljava/lang/Number;)LkC0;

    move-result-object v2

    goto :goto_1

    :cond_2
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, LQB0;->b(Ljava/lang/String;)LkC0;

    move-result-object v2

    :goto_1
    invoke-static {v1, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v2, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LOB0;

    goto :goto_0

    :cond_3
    instance-of v5, v2, Ljava/lang/Boolean;

    if-eqz v5, :cond_4

    check-cast v2, Ljava/lang/Boolean;

    sget-object v3, LQB0;->a:Low0;

    new-instance v3, LYB0;

    const/4 v5, 0x0

    const/4 v6, 0x0

    invoke-direct {v3, v2, v5, v6}, LYB0;-><init>(Ljava/lang/Object;ZLAQ1;)V

    invoke-static {v1, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v0, v1, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LOB0;

    goto :goto_0

    :cond_4
    instance-of v5, v2, Ljava/lang/String;

    if-eqz v5, :cond_0

    check-cast v2, Ljava/lang/String;

    invoke-static {v2}, LQB0;->b(Ljava/lang/String;)LkC0;

    move-result-object v2

    invoke-static {v1, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v2, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LOB0;

    goto/16 :goto_0

    :cond_5
    new-instance p0, LfC0;

    invoke-direct {p0, v0}, LfC0;-><init>(Ljava/util/Map;)V

    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    move-result p1

    if-eqz p1, :cond_6

    const-string p0, ""

    return-object p0

    :cond_6
    invoke-virtual {p0}, LfC0;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method
