.class public final Lpu1;
.super LNf0;
.source "SourceFile"


# instance fields
.field public d:I

.field public e:Lxu1;

.field public f:Lwu1;

.field public g:Lou1;

.field public h:Ljava/util/List;


# direct methods
.method public static f()Lpu1;
    .locals 2

    new-instance v0, Lpu1;

    invoke-direct {v0}, LNf0;-><init>()V

    sget-object v1, Lxu1;->e:Lxu1;

    iput-object v1, v0, Lpu1;->e:Lxu1;

    sget-object v1, Lwu1;->e:Lwu1;

    iput-object v1, v0, Lpu1;->f:Lwu1;

    sget-object v1, Lou1;->k:Lou1;

    iput-object v1, v0, Lpu1;->g:Lou1;

    sget-object v1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object v1, v0, Lpu1;->h:Ljava/util/List;

    return-object v0
.end method


# virtual methods
.method public final a()LD1;
    .locals 2

    invoke-virtual {p0}, Lpu1;->e()Lqu1;

    move-result-object v0

    invoke-virtual {v0}, Lqu1;->isInitialized()Z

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
    sget-object v1, Lqu1;->k:LtD0;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, Lqu1;

    invoke-direct {v1, p1, p2}, Lqu1;-><init>(Lez;LX40;)V
    :try_end_0
    .catch Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {p0, v1}, Lpu1;->g(Lqu1;)V

    return-object p0

    :catchall_0
    move-exception p1

    goto :goto_0

    :catch_0
    move-exception p1

    :try_start_1
    iget-object p2, p1, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;->a:LD1;

    check-cast p2, Lqu1;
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

    invoke-virtual {p0, v0}, Lpu1;->g(Lqu1;)V

    :cond_0
    throw p1
.end method

.method public final bridge synthetic c(LUf0;)LIf0;
    .locals 0

    check-cast p1, Lqu1;

    invoke-virtual {p0, p1}, Lpu1;->g(Lqu1;)V

    return-object p0
.end method

.method public final clone()Ljava/lang/Object;
    .locals 2

    invoke-static {}, Lpu1;->f()Lpu1;

    move-result-object v0

    invoke-virtual {p0}, Lpu1;->e()Lqu1;

    move-result-object v1

    invoke-virtual {v0, v1}, Lpu1;->g(Lqu1;)V

    return-object v0
.end method

.method public final e()Lqu1;
    .locals 5

    new-instance v0, Lqu1;

    invoke-direct {v0, p0}, Lqu1;-><init>(Lpu1;)V

    iget v1, p0, Lpu1;->d:I

    and-int/lit8 v2, v1, 0x1

    const/4 v3, 0x1

    if-ne v2, v3, :cond_0

    goto :goto_0

    :cond_0
    const/4 v3, 0x0

    :goto_0
    iget-object v2, p0, Lpu1;->e:Lxu1;

    iput-object v2, v0, Lqu1;->d:Lxu1;

    and-int/lit8 v2, v1, 0x2

    const/4 v4, 0x2

    if-ne v2, v4, :cond_1

    or-int/lit8 v3, v3, 0x2

    :cond_1
    iget-object v2, p0, Lpu1;->f:Lwu1;

    iput-object v2, v0, Lqu1;->e:Lwu1;

    and-int/lit8 v2, v1, 0x4

    const/4 v4, 0x4

    if-ne v2, v4, :cond_2

    or-int/lit8 v3, v3, 0x4

    :cond_2
    iget-object v2, p0, Lpu1;->g:Lou1;

    iput-object v2, v0, Lqu1;->f:Lou1;

    const/16 v2, 0x8

    and-int/2addr v1, v2

    if-ne v1, v2, :cond_3

    iget-object v1, p0, Lpu1;->h:Ljava/util/List;

    invoke-static {v1}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v1

    iput-object v1, p0, Lpu1;->h:Ljava/util/List;

    iget v1, p0, Lpu1;->d:I

    and-int/lit8 v1, v1, -0x9

    iput v1, p0, Lpu1;->d:I

    :cond_3
    iget-object v1, p0, Lpu1;->h:Ljava/util/List;

    iput-object v1, v0, Lqu1;->g:Ljava/util/List;

    iput v3, v0, Lqu1;->c:I

    return-object v0
.end method

.method public final g(Lqu1;)V
    .locals 5

    sget-object v0, Lqu1;->j:Lqu1;

    if-ne p1, v0, :cond_0

    return-void

    :cond_0
    iget v0, p1, Lqu1;->c:I

    const/4 v1, 0x1

    and-int/2addr v0, v1

    if-ne v0, v1, :cond_2

    iget-object v0, p1, Lqu1;->d:Lxu1;

    iget v2, p0, Lpu1;->d:I

    and-int/2addr v2, v1

    if-ne v2, v1, :cond_1

    iget-object v2, p0, Lpu1;->e:Lxu1;

    sget-object v3, Lxu1;->e:Lxu1;

    if-eq v2, v3, :cond_1

    new-instance v3, LYt1;

    const/4 v4, 0x3

    invoke-direct {v3, v4}, LYt1;-><init>(I)V

    sget-object v4, LHM0;->b:Lyj2;

    iput-object v4, v3, LYt1;->d:Ljava/util/List;

    invoke-virtual {v3, v2}, LYt1;->j(Lxu1;)V

    invoke-virtual {v3, v0}, LYt1;->j(Lxu1;)V

    invoke-virtual {v3}, LYt1;->f()Lxu1;

    move-result-object v0

    iput-object v0, p0, Lpu1;->e:Lxu1;

    goto :goto_0

    :cond_1
    iput-object v0, p0, Lpu1;->e:Lxu1;

    :goto_0
    iget v0, p0, Lpu1;->d:I

    or-int/2addr v0, v1

    iput v0, p0, Lpu1;->d:I

    :cond_2
    iget v0, p1, Lqu1;->c:I

    const/4 v1, 0x2

    and-int/2addr v0, v1

    if-ne v0, v1, :cond_4

    iget-object v0, p1, Lqu1;->e:Lwu1;

    iget v2, p0, Lpu1;->d:I

    and-int/2addr v2, v1

    if-ne v2, v1, :cond_3

    iget-object v2, p0, Lpu1;->f:Lwu1;

    sget-object v3, Lwu1;->e:Lwu1;

    if-eq v2, v3, :cond_3

    new-instance v3, LYt1;

    const/4 v4, 0x1

    invoke-direct {v3, v4}, LYt1;-><init>(I)V

    sget-object v4, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object v4, v3, LYt1;->d:Ljava/util/List;

    invoke-virtual {v3, v2}, LYt1;->i(Lwu1;)V

    invoke-virtual {v3, v0}, LYt1;->i(Lwu1;)V

    invoke-virtual {v3}, LYt1;->e()Lwu1;

    move-result-object v0

    iput-object v0, p0, Lpu1;->f:Lwu1;

    goto :goto_1

    :cond_3
    iput-object v0, p0, Lpu1;->f:Lwu1;

    :goto_1
    iget v0, p0, Lpu1;->d:I

    or-int/2addr v0, v1

    iput v0, p0, Lpu1;->d:I

    :cond_4
    iget v0, p1, Lqu1;->c:I

    const/4 v1, 0x4

    and-int/2addr v0, v1

    if-ne v0, v1, :cond_6

    iget-object v0, p1, Lqu1;->f:Lou1;

    iget v2, p0, Lpu1;->d:I

    and-int/2addr v2, v1

    if-ne v2, v1, :cond_5

    iget-object v2, p0, Lpu1;->g:Lou1;

    sget-object v3, Lou1;->k:Lou1;

    if-eq v2, v3, :cond_5

    invoke-static {}, Lnu1;->f()Lnu1;

    move-result-object v3

    invoke-virtual {v3, v2}, Lnu1;->g(Lou1;)V

    invoke-virtual {v3, v0}, Lnu1;->g(Lou1;)V

    invoke-virtual {v3}, Lnu1;->e()Lou1;

    move-result-object v0

    iput-object v0, p0, Lpu1;->g:Lou1;

    goto :goto_2

    :cond_5
    iput-object v0, p0, Lpu1;->g:Lou1;

    :goto_2
    iget v0, p0, Lpu1;->d:I

    or-int/2addr v0, v1

    iput v0, p0, Lpu1;->d:I

    :cond_6
    iget-object v0, p1, Lqu1;->g:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_9

    iget-object v0, p0, Lpu1;->h:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_7

    iget-object v0, p1, Lqu1;->g:Ljava/util/List;

    iput-object v0, p0, Lpu1;->h:Ljava/util/List;

    iget v0, p0, Lpu1;->d:I

    and-int/lit8 v0, v0, -0x9

    iput v0, p0, Lpu1;->d:I

    goto :goto_3

    :cond_7
    iget v0, p0, Lpu1;->d:I

    const/16 v1, 0x8

    and-int/2addr v0, v1

    if-eq v0, v1, :cond_8

    new-instance v0, Ljava/util/ArrayList;

    iget-object v2, p0, Lpu1;->h:Ljava/util/List;

    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v0, p0, Lpu1;->h:Ljava/util/List;

    iget v0, p0, Lpu1;->d:I

    or-int/2addr v0, v1

    iput v0, p0, Lpu1;->d:I

    :cond_8
    iget-object v0, p0, Lpu1;->h:Ljava/util/List;

    iget-object v1, p1, Lqu1;->g:Ljava/util/List;

    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_9
    :goto_3
    invoke-virtual {p0, p1}, LNf0;->d(LOf0;)V

    iget-object v0, p0, LIf0;->a:Lvs;

    iget-object p1, p1, Lqu1;->b:Lvs;

    invoke-virtual {v0, p1}, Lvs;->b(Lvs;)Lvs;

    move-result-object p1

    iput-object p1, p0, LIf0;->a:Lvs;

    return-void
.end method
