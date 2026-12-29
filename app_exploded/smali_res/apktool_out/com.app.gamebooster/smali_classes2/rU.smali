.class public final synthetic LrU;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LsU;

.field public final synthetic c:LtU;


# direct methods
.method public synthetic constructor <init>(LsU;LtU;I)V
    .locals 0

    iput p3, p0, LrU;->a:I

    iput-object p1, p0, LrU;->b:LsU;

    iput-object p2, p0, LrU;->c:LtU;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 14

    iget v0, p0, LrU;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LrU;->c:LtU;

    iget-object v1, v0, LtU;->c:LV20;

    iget-object v2, v0, LtU;->b:Lig;

    iget-object v3, p0, LrU;->b:LsU;

    iget-object v3, v3, LsU;->e:Ljava/lang/Object;

    invoke-interface {v3}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/Map;

    new-instance v4, Ljava/util/LinkedHashMap;

    invoke-interface {v3}, Ljava/util/Map;->size()I

    move-result v5

    invoke-static {v5}, LgW0;->e0(I)I

    move-result v5

    invoke-direct {v4, v5}, Ljava/util/LinkedHashMap;-><init>(I)V

    invoke-interface {v3}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v3

    check-cast v3, Ljava/lang/Iterable;

    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_0

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/Map$Entry;

    invoke-interface {v5}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v6

    invoke-interface {v5}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v5

    move-object v8, v5

    check-cast v8, LQ60;

    new-instance v7, Lor;

    const/4 v5, 0x0

    invoke-virtual {v2, v5}, Lig;->h(I)LHw0;

    move-result-object v9

    const-string v5, "getPooledByteBufferFactory(...)"

    invoke-static {v9, v5}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v2}, Lig;->i()Ldm;

    move-result-object v10

    const-string v5, "getPooledByteStreams(...)"

    invoke-static {v10, v5}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v5, v1

    check-cast v5, LsN;

    iget-object v11, v5, LsN;->e:Ljava/lang/Object;

    check-cast v11, Ljava/util/concurrent/ExecutorService;

    const-string v12, "forLocalStorageRead(...)"

    invoke-static {v11, v12}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v5, v5, LsN;->e:Ljava/lang/Object;

    move-object v12, v5

    check-cast v12, Ljava/util/concurrent/ExecutorService;

    const-string v5, "forLocalStorageWrite(...)"

    invoke-static {v12, v5}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v13, v0, LtU;->d:LX81;

    invoke-direct/range {v7 .. v13}, Lor;-><init>(LQ60;LHw0;Ldm;Ljava/util/concurrent/Executor;Ljava/util/concurrent/Executor;LX81;)V

    invoke-interface {v4, v6, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_0
    new-instance v0, Lss0;

    invoke-direct {v0, v4}, Ljava/util/HashMap;-><init>(Ljava/util/Map;)V

    return-object v0

    :pswitch_0
    new-instance v5, Lor;

    iget-object v0, p0, LrU;->b:LsU;

    iget-object v0, v0, LsU;->c:Ljava/lang/Object;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    move-object v6, v0

    check-cast v6, LQ60;

    iget-object v0, p0, LrU;->c:LtU;

    iget-object v1, v0, LtU;->b:Lig;

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, Lig;->h(I)LHw0;

    move-result-object v7

    const-string v2, "getPooledByteBufferFactory(...)"

    invoke-static {v7, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v1}, Lig;->i()Ldm;

    move-result-object v8

    const-string v1, "getPooledByteStreams(...)"

    invoke-static {v8, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v1, v0, LtU;->c:LV20;

    check-cast v1, LsN;

    iget-object v2, v1, LsN;->e:Ljava/lang/Object;

    move-object v9, v2

    check-cast v9, Ljava/util/concurrent/ExecutorService;

    const-string v2, "forLocalStorageRead(...)"

    invoke-static {v9, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v1, v1, LsN;->e:Ljava/lang/Object;

    move-object v10, v1

    check-cast v10, Ljava/util/concurrent/ExecutorService;

    const-string v1, "forLocalStorageWrite(...)"

    invoke-static {v10, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v11, v0, LtU;->d:LX81;

    invoke-direct/range {v5 .. v11}, Lor;-><init>(LQ60;LHw0;Ldm;Ljava/util/concurrent/Executor;Ljava/util/concurrent/Executor;LX81;)V

    return-object v5

    :pswitch_1
    new-instance v6, Lor;

    iget-object v0, p0, LrU;->b:LsU;

    iget-object v0, v0, LsU;->a:Ljava/lang/Object;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    move-object v7, v0

    check-cast v7, LQ60;

    iget-object v0, p0, LrU;->c:LtU;

    iget-object v1, v0, LtU;->b:Lig;

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, Lig;->h(I)LHw0;

    move-result-object v8

    const-string v2, "getPooledByteBufferFactory(...)"

    invoke-static {v8, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v1}, Lig;->i()Ldm;

    move-result-object v9

    const-string v1, "getPooledByteStreams(...)"

    invoke-static {v9, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v1, v0, LtU;->c:LV20;

    check-cast v1, LsN;

    iget-object v2, v1, LsN;->e:Ljava/lang/Object;

    move-object v10, v2

    check-cast v10, Ljava/util/concurrent/ExecutorService;

    const-string v2, "forLocalStorageRead(...)"

    invoke-static {v10, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v1, v1, LsN;->e:Ljava/lang/Object;

    move-object v11, v1

    check-cast v11, Ljava/util/concurrent/ExecutorService;

    const-string v1, "forLocalStorageWrite(...)"

    invoke-static {v11, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v12, v0, LtU;->d:LX81;

    invoke-direct/range {v6 .. v12}, Lor;-><init>(LQ60;LHw0;Ldm;Ljava/util/concurrent/Executor;Ljava/util/concurrent/Executor;LX81;)V

    return-object v6

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
