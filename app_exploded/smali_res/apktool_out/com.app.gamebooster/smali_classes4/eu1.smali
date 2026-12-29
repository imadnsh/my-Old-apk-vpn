.class public final Leu1;
.super LNf0;
.source "SourceFile"


# instance fields
.field public d:I

.field public e:I

.field public f:Ljava/util/List;


# virtual methods
.method public final a()LD1;
    .locals 2

    invoke-virtual {p0}, Leu1;->e()Lfu1;

    move-result-object v0

    invoke-virtual {v0}, Lfu1;->isInitialized()Z

    move-result v1

    if-eqz v1, :cond_0

    return-object v0

    :cond_0
    new-instance v0, Lkotlin/reflect/jvm/internal/impl/protobuf/UninitializedMessageException;

    invoke-direct {v0}, Lkotlin/reflect/jvm/internal/impl/protobuf/UninitializedMessageException;-><init>()V

    throw v0
.end method

.method public final b(Lez;LX40;)LIf0;
    .locals 2

    const/4 v0, 0x0

    :try_start_0
    sget-object v1, Lfu1;->i:LtD0;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, Lfu1;

    invoke-direct {v1, p1, p2}, Lfu1;-><init>(Lez;LX40;)V
    :try_end_0
    .catch Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {p0, v1}, Leu1;->f(Lfu1;)V

    return-object p0

    :catchall_0
    move-exception p1

    goto :goto_0

    :catch_0
    move-exception p1

    :try_start_1
    iget-object p2, p1, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;->a:LD1;

    check-cast p2, Lfu1;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :try_start_2
    throw p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    :catchall_1
    move-exception p1

    move-object v0, p2

    :goto_0
    if-eqz v0, :cond_0

    invoke-virtual {p0, v0}, Leu1;->f(Lfu1;)V

    :cond_0
    throw p1
.end method

.method public final bridge synthetic c(LUf0;)LIf0;
    .locals 0

    check-cast p1, Lfu1;

    invoke-virtual {p0, p1}, Leu1;->f(Lfu1;)V

    return-object p0
.end method

.method public final clone()Ljava/lang/Object;
    .locals 2

    new-instance v0, Leu1;

    invoke-direct {v0}, LNf0;-><init>()V

    sget-object v1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object v1, v0, Leu1;->f:Ljava/util/List;

    invoke-virtual {p0}, Leu1;->e()Lfu1;

    move-result-object v1

    invoke-virtual {v0, v1}, Leu1;->f(Lfu1;)V

    return-object v0
.end method

.method public final e()Lfu1;
    .locals 4

    new-instance v0, Lfu1;

    invoke-direct {v0, p0}, Lfu1;-><init>(Leu1;)V

    iget v1, p0, Leu1;->d:I

    and-int/lit8 v2, v1, 0x1

    const/4 v3, 0x1

    if-ne v2, v3, :cond_0

    goto :goto_0

    :cond_0
    const/4 v3, 0x0

    :goto_0
    iget v2, p0, Leu1;->e:I

    iput v2, v0, Lfu1;->d:I

    const/4 v2, 0x2

    and-int/2addr v1, v2

    if-ne v1, v2, :cond_1

    iget-object v1, p0, Leu1;->f:Ljava/util/List;

    invoke-static {v1}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v1

    iput-object v1, p0, Leu1;->f:Ljava/util/List;

    iget v1, p0, Leu1;->d:I

    and-int/lit8 v1, v1, -0x3

    iput v1, p0, Leu1;->d:I

    :cond_1
    iget-object v1, p0, Leu1;->f:Ljava/util/List;

    iput-object v1, v0, Lfu1;->e:Ljava/util/List;

    iput v3, v0, Lfu1;->c:I

    return-object v0
.end method

.method public final f(Lfu1;)V
    .locals 3

    sget-object v0, Lfu1;->h:Lfu1;

    if-ne p1, v0, :cond_0

    return-void

    :cond_0
    iget v0, p1, Lfu1;->c:I

    const/4 v1, 0x1

    and-int/2addr v0, v1

    if-ne v0, v1, :cond_1

    iget v0, p1, Lfu1;->d:I

    iget v2, p0, Leu1;->d:I

    or-int/2addr v1, v2

    iput v1, p0, Leu1;->d:I

    iput v0, p0, Leu1;->e:I

    :cond_1
    iget-object v0, p1, Lfu1;->e:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_4

    iget-object v0, p0, Leu1;->f:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p1, Lfu1;->e:Ljava/util/List;

    iput-object v0, p0, Leu1;->f:Ljava/util/List;

    iget v0, p0, Leu1;->d:I

    and-int/lit8 v0, v0, -0x3

    iput v0, p0, Leu1;->d:I

    goto :goto_0

    :cond_2
    iget v0, p0, Leu1;->d:I

    const/4 v1, 0x2

    and-int/2addr v0, v1

    if-eq v0, v1, :cond_3

    new-instance v0, Ljava/util/ArrayList;

    iget-object v2, p0, Leu1;->f:Ljava/util/List;

    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v0, p0, Leu1;->f:Ljava/util/List;

    iget v0, p0, Leu1;->d:I

    or-int/2addr v0, v1

    iput v0, p0, Leu1;->d:I

    :cond_3
    iget-object v0, p0, Leu1;->f:Ljava/util/List;

    iget-object v1, p1, Lfu1;->e:Ljava/util/List;

    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_4
    :goto_0
    invoke-virtual {p0, p1}, LNf0;->d(LOf0;)V

    iget-object v0, p0, LIf0;->a:Lvs;

    iget-object p1, p1, Lfu1;->b:Lvs;

    invoke-virtual {v0, p1}, Lvs;->b(Lvs;)Lvs;

    move-result-object p1

    iput-object p1, p0, LIf0;->a:Lvs;

    return-void
.end method
