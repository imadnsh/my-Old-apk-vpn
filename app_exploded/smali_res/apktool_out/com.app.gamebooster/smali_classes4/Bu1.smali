.class public final LBu1;
.super LNf0;
.source "SourceFile"


# instance fields
.field public d:I

.field public e:Ljava/util/List;

.field public f:Z

.field public g:I

.field public h:LCu1;

.field public i:I

.field public j:I

.field public k:I

.field public l:I

.field public m:I

.field public n:LCu1;

.field public o:I

.field public p:LCu1;

.field public q:I

.field public r:I


# direct methods
.method public static f()LBu1;
    .locals 2

    new-instance v0, LBu1;

    invoke-direct {v0}, LNf0;-><init>()V

    sget-object v1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object v1, v0, LBu1;->e:Ljava/util/List;

    sget-object v1, LCu1;->t:LCu1;

    iput-object v1, v0, LBu1;->h:LCu1;

    iput-object v1, v0, LBu1;->n:LCu1;

    iput-object v1, v0, LBu1;->p:LCu1;

    return-object v0
.end method


# virtual methods
.method public final a()LD1;
    .locals 2

    invoke-virtual {p0}, LBu1;->e()LCu1;

    move-result-object v0

    invoke-virtual {v0}, LCu1;->isInitialized()Z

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
    sget-object v1, LCu1;->u:LtD0;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, LCu1;

    invoke-direct {v1, p1, p2}, LCu1;-><init>(Lez;LX40;)V
    :try_end_0
    .catch Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {p0, v1}, LBu1;->g(LCu1;)LBu1;

    return-object p0

    :catchall_0
    move-exception p1

    goto :goto_0

    :catch_0
    move-exception p1

    :try_start_1
    iget-object p2, p1, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;->a:LD1;

    check-cast p2, LCu1;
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

    invoke-virtual {p0, v0}, LBu1;->g(LCu1;)LBu1;

    :cond_0
    throw p1
.end method

.method public final bridge synthetic c(LUf0;)LIf0;
    .locals 0

    check-cast p1, LCu1;

    invoke-virtual {p0, p1}, LBu1;->g(LCu1;)LBu1;

    return-object p0
.end method

.method public final clone()Ljava/lang/Object;
    .locals 2

    invoke-static {}, LBu1;->f()LBu1;

    move-result-object v0

    invoke-virtual {p0}, LBu1;->e()LCu1;

    move-result-object v1

    invoke-virtual {v0, v1}, LBu1;->g(LCu1;)LBu1;

    return-object v0
.end method

.method public final e()LCu1;
    .locals 5

    new-instance v0, LCu1;

    invoke-direct {v0, p0}, LCu1;-><init>(LBu1;)V

    iget v1, p0, LBu1;->d:I

    and-int/lit8 v2, v1, 0x1

    const/4 v3, 0x1

    if-ne v2, v3, :cond_0

    iget-object v2, p0, LBu1;->e:Ljava/util/List;

    invoke-static {v2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v2

    iput-object v2, p0, LBu1;->e:Ljava/util/List;

    iget v2, p0, LBu1;->d:I

    and-int/lit8 v2, v2, -0x2

    iput v2, p0, LBu1;->d:I

    :cond_0
    iget-object v2, p0, LBu1;->e:Ljava/util/List;

    iput-object v2, v0, LCu1;->d:Ljava/util/List;

    and-int/lit8 v2, v1, 0x2

    const/4 v4, 0x2

    if-ne v2, v4, :cond_1

    goto :goto_0

    :cond_1
    const/4 v3, 0x0

    :goto_0
    iget-boolean v2, p0, LBu1;->f:Z

    iput-boolean v2, v0, LCu1;->e:Z

    and-int/lit8 v2, v1, 0x4

    const/4 v4, 0x4

    if-ne v2, v4, :cond_2

    or-int/lit8 v3, v3, 0x2

    :cond_2
    iget v2, p0, LBu1;->g:I

    iput v2, v0, LCu1;->f:I

    and-int/lit8 v2, v1, 0x8

    const/16 v4, 0x8

    if-ne v2, v4, :cond_3

    or-int/lit8 v3, v3, 0x4

    :cond_3
    iget-object v2, p0, LBu1;->h:LCu1;

    iput-object v2, v0, LCu1;->g:LCu1;

    and-int/lit8 v2, v1, 0x10

    const/16 v4, 0x10

    if-ne v2, v4, :cond_4

    or-int/lit8 v3, v3, 0x8

    :cond_4
    iget v2, p0, LBu1;->i:I

    iput v2, v0, LCu1;->h:I

    and-int/lit8 v2, v1, 0x20

    const/16 v4, 0x20

    if-ne v2, v4, :cond_5

    or-int/lit8 v3, v3, 0x10

    :cond_5
    iget v2, p0, LBu1;->j:I

    iput v2, v0, LCu1;->i:I

    and-int/lit8 v2, v1, 0x40

    const/16 v4, 0x40

    if-ne v2, v4, :cond_6

    or-int/lit8 v3, v3, 0x20

    :cond_6
    iget v2, p0, LBu1;->k:I

    iput v2, v0, LCu1;->j:I

    and-int/lit16 v2, v1, 0x80

    const/16 v4, 0x80

    if-ne v2, v4, :cond_7

    or-int/lit8 v3, v3, 0x40

    :cond_7
    iget v2, p0, LBu1;->l:I

    iput v2, v0, LCu1;->k:I

    and-int/lit16 v2, v1, 0x100

    const/16 v4, 0x100

    if-ne v2, v4, :cond_8

    or-int/lit16 v3, v3, 0x80

    :cond_8
    iget v2, p0, LBu1;->m:I

    iput v2, v0, LCu1;->l:I

    and-int/lit16 v2, v1, 0x200

    const/16 v4, 0x200

    if-ne v2, v4, :cond_9

    or-int/lit16 v3, v3, 0x100

    :cond_9
    iget-object v2, p0, LBu1;->n:LCu1;

    iput-object v2, v0, LCu1;->m:LCu1;

    and-int/lit16 v2, v1, 0x400

    const/16 v4, 0x400

    if-ne v2, v4, :cond_a

    or-int/lit16 v3, v3, 0x200

    :cond_a
    iget v2, p0, LBu1;->o:I

    iput v2, v0, LCu1;->n:I

    and-int/lit16 v2, v1, 0x800

    const/16 v4, 0x800

    if-ne v2, v4, :cond_b

    or-int/lit16 v3, v3, 0x400

    :cond_b
    iget-object v2, p0, LBu1;->p:LCu1;

    iput-object v2, v0, LCu1;->o:LCu1;

    and-int/lit16 v2, v1, 0x1000

    const/16 v4, 0x1000

    if-ne v2, v4, :cond_c

    or-int/lit16 v3, v3, 0x800

    :cond_c
    iget v2, p0, LBu1;->q:I

    iput v2, v0, LCu1;->p:I

    const/16 v2, 0x2000

    and-int/2addr v1, v2

    if-ne v1, v2, :cond_d

    or-int/lit16 v3, v3, 0x1000

    :cond_d
    iget v1, p0, LBu1;->r:I

    iput v1, v0, LCu1;->q:I

    iput v3, v0, LCu1;->c:I

    return-object v0
.end method

.method public final g(LCu1;)LBu1;
    .locals 5

    sget-object v0, LCu1;->t:LCu1;

    if-ne p1, v0, :cond_0

    return-object p0

    :cond_0
    iget-object v1, p1, LCu1;->d:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    move-result v1

    const/4 v2, 0x1

    if-nez v1, :cond_3

    iget-object v1, p0, LBu1;->e:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_1

    iget-object v1, p1, LCu1;->d:Ljava/util/List;

    iput-object v1, p0, LBu1;->e:Ljava/util/List;

    iget v1, p0, LBu1;->d:I

    and-int/lit8 v1, v1, -0x2

    iput v1, p0, LBu1;->d:I

    goto :goto_0

    :cond_1
    iget v1, p0, LBu1;->d:I

    and-int/2addr v1, v2

    if-eq v1, v2, :cond_2

    new-instance v1, Ljava/util/ArrayList;

    iget-object v3, p0, LBu1;->e:Ljava/util/List;

    invoke-direct {v1, v3}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v1, p0, LBu1;->e:Ljava/util/List;

    iget v1, p0, LBu1;->d:I

    or-int/2addr v1, v2

    iput v1, p0, LBu1;->d:I

    :cond_2
    iget-object v1, p0, LBu1;->e:Ljava/util/List;

    iget-object v3, p1, LCu1;->d:Ljava/util/List;

    invoke-interface {v1, v3}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_3
    :goto_0
    iget v1, p1, LCu1;->c:I

    and-int/lit8 v3, v1, 0x1

    const/4 v4, 0x2

    if-ne v3, v2, :cond_4

    iget-boolean v2, p1, LCu1;->e:Z

    iget v3, p0, LBu1;->d:I

    or-int/2addr v3, v4

    iput v3, p0, LBu1;->d:I

    iput-boolean v2, p0, LBu1;->f:Z

    :cond_4
    and-int/lit8 v2, v1, 0x2

    const/4 v3, 0x4

    if-ne v2, v4, :cond_5

    iget v2, p1, LCu1;->f:I

    iget v4, p0, LBu1;->d:I

    or-int/2addr v4, v3

    iput v4, p0, LBu1;->d:I

    iput v2, p0, LBu1;->g:I

    :cond_5
    and-int/2addr v1, v3

    const/16 v2, 0x8

    if-ne v1, v3, :cond_7

    iget-object v1, p1, LCu1;->g:LCu1;

    iget v3, p0, LBu1;->d:I

    and-int/2addr v3, v2

    if-ne v3, v2, :cond_6

    iget-object v3, p0, LBu1;->h:LCu1;

    if-eq v3, v0, :cond_6

    invoke-static {v3}, LCu1;->p(LCu1;)LBu1;

    move-result-object v3

    invoke-virtual {v3, v1}, LBu1;->g(LCu1;)LBu1;

    invoke-virtual {v3}, LBu1;->e()LCu1;

    move-result-object v1

    iput-object v1, p0, LBu1;->h:LCu1;

    goto :goto_1

    :cond_6
    iput-object v1, p0, LBu1;->h:LCu1;

    :goto_1
    iget v1, p0, LBu1;->d:I

    or-int/2addr v1, v2

    iput v1, p0, LBu1;->d:I

    :cond_7
    iget v1, p1, LCu1;->c:I

    and-int/2addr v1, v2

    if-ne v1, v2, :cond_8

    iget v1, p1, LCu1;->h:I

    iget v2, p0, LBu1;->d:I

    or-int/lit8 v2, v2, 0x10

    iput v2, p0, LBu1;->d:I

    iput v1, p0, LBu1;->i:I

    :cond_8
    invoke-virtual {p1}, LCu1;->n()Z

    move-result v1

    const/16 v2, 0x20

    if-eqz v1, :cond_9

    iget v1, p1, LCu1;->i:I

    iget v3, p0, LBu1;->d:I

    or-int/2addr v3, v2

    iput v3, p0, LBu1;->d:I

    iput v1, p0, LBu1;->j:I

    :cond_9
    iget v1, p1, LCu1;->c:I

    and-int/lit8 v3, v1, 0x20

    const/16 v4, 0x40

    if-ne v3, v2, :cond_a

    iget v2, p1, LCu1;->j:I

    iget v3, p0, LBu1;->d:I

    or-int/2addr v3, v4

    iput v3, p0, LBu1;->d:I

    iput v2, p0, LBu1;->k:I

    :cond_a
    and-int/lit8 v2, v1, 0x40

    const/16 v3, 0x80

    if-ne v2, v4, :cond_b

    iget v2, p1, LCu1;->k:I

    iget v4, p0, LBu1;->d:I

    or-int/2addr v4, v3

    iput v4, p0, LBu1;->d:I

    iput v2, p0, LBu1;->l:I

    :cond_b
    and-int/lit16 v2, v1, 0x80

    const/16 v4, 0x100

    if-ne v2, v3, :cond_c

    iget v2, p1, LCu1;->l:I

    iget v3, p0, LBu1;->d:I

    or-int/2addr v3, v4

    iput v3, p0, LBu1;->d:I

    iput v2, p0, LBu1;->m:I

    :cond_c
    and-int/2addr v1, v4

    const/16 v2, 0x200

    if-ne v1, v4, :cond_e

    iget-object v1, p1, LCu1;->m:LCu1;

    iget v3, p0, LBu1;->d:I

    and-int/2addr v3, v2

    if-ne v3, v2, :cond_d

    iget-object v3, p0, LBu1;->n:LCu1;

    if-eq v3, v0, :cond_d

    invoke-static {v3}, LCu1;->p(LCu1;)LBu1;

    move-result-object v3

    invoke-virtual {v3, v1}, LBu1;->g(LCu1;)LBu1;

    invoke-virtual {v3}, LBu1;->e()LCu1;

    move-result-object v1

    iput-object v1, p0, LBu1;->n:LCu1;

    goto :goto_2

    :cond_d
    iput-object v1, p0, LBu1;->n:LCu1;

    :goto_2
    iget v1, p0, LBu1;->d:I

    or-int/2addr v1, v2

    iput v1, p0, LBu1;->d:I

    :cond_e
    iget v1, p1, LCu1;->c:I

    and-int/lit16 v3, v1, 0x200

    const/16 v4, 0x400

    if-ne v3, v2, :cond_f

    iget v2, p1, LCu1;->n:I

    iget v3, p0, LBu1;->d:I

    or-int/2addr v3, v4

    iput v3, p0, LBu1;->d:I

    iput v2, p0, LBu1;->o:I

    :cond_f
    and-int/2addr v1, v4

    const/16 v2, 0x800

    if-ne v1, v4, :cond_11

    iget-object v1, p1, LCu1;->o:LCu1;

    iget v3, p0, LBu1;->d:I

    and-int/2addr v3, v2

    if-ne v3, v2, :cond_10

    iget-object v3, p0, LBu1;->p:LCu1;

    if-eq v3, v0, :cond_10

    invoke-static {v3}, LCu1;->p(LCu1;)LBu1;

    move-result-object v0

    invoke-virtual {v0, v1}, LBu1;->g(LCu1;)LBu1;

    invoke-virtual {v0}, LBu1;->e()LCu1;

    move-result-object v0

    iput-object v0, p0, LBu1;->p:LCu1;

    goto :goto_3

    :cond_10
    iput-object v1, p0, LBu1;->p:LCu1;

    :goto_3
    iget v0, p0, LBu1;->d:I

    or-int/2addr v0, v2

    iput v0, p0, LBu1;->d:I

    :cond_11
    iget v0, p1, LCu1;->c:I

    and-int/lit16 v1, v0, 0x800

    const/16 v3, 0x1000

    if-ne v1, v2, :cond_12

    iget v1, p1, LCu1;->p:I

    iget v2, p0, LBu1;->d:I

    or-int/2addr v2, v3

    iput v2, p0, LBu1;->d:I

    iput v1, p0, LBu1;->q:I

    :cond_12
    and-int/2addr v0, v3

    if-ne v0, v3, :cond_13

    iget v0, p1, LCu1;->q:I

    iget v1, p0, LBu1;->d:I

    or-int/lit16 v1, v1, 0x2000

    iput v1, p0, LBu1;->d:I

    iput v0, p0, LBu1;->r:I

    :cond_13
    invoke-virtual {p0, p1}, LNf0;->d(LOf0;)V

    iget-object v0, p0, LIf0;->a:Lvs;

    iget-object p1, p1, LCu1;->b:Lvs;

    invoke-virtual {v0, p1}, Lvs;->b(Lvs;)Lvs;

    move-result-object p1

    iput-object p1, p0, LIf0;->a:Lvs;

    return-object p0
.end method
