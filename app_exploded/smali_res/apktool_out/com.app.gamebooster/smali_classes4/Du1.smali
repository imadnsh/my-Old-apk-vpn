.class public final LDu1;
.super LNf0;
.source "SourceFile"


# instance fields
.field public d:I

.field public e:I

.field public f:I

.field public g:Ljava/util/List;

.field public h:LCu1;

.field public i:I

.field public j:LCu1;

.field public k:I

.field public l:Ljava/util/List;

.field public m:Ljava/util/List;

.field public n:Ljava/util/List;


# direct methods
.method public static f()LDu1;
    .locals 3

    new-instance v0, LDu1;

    invoke-direct {v0}, LNf0;-><init>()V

    const/4 v1, 0x6

    iput v1, v0, LDu1;->e:I

    sget-object v1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object v1, v0, LDu1;->g:Ljava/util/List;

    sget-object v2, LCu1;->t:LCu1;

    iput-object v2, v0, LDu1;->h:LCu1;

    iput-object v2, v0, LDu1;->j:LCu1;

    iput-object v1, v0, LDu1;->l:Ljava/util/List;

    iput-object v1, v0, LDu1;->m:Ljava/util/List;

    iput-object v1, v0, LDu1;->n:Ljava/util/List;

    return-object v0
.end method


# virtual methods
.method public final a()LD1;
    .locals 2

    invoke-virtual {p0}, LDu1;->e()LEu1;

    move-result-object v0

    invoke-virtual {v0}, LEu1;->isInitialized()Z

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
    sget-object v1, LEu1;->q:LtD0;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, LEu1;

    invoke-direct {v1, p1, p2}, LEu1;-><init>(Lez;LX40;)V
    :try_end_0
    .catch Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {p0, v1}, LDu1;->g(LEu1;)V

    return-object p0

    :catchall_0
    move-exception p1

    goto :goto_0

    :catch_0
    move-exception p1

    :try_start_1
    iget-object p2, p1, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;->a:LD1;

    check-cast p2, LEu1;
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

    invoke-virtual {p0, v0}, LDu1;->g(LEu1;)V

    :cond_0
    throw p1
.end method

.method public final bridge synthetic c(LUf0;)LIf0;
    .locals 0

    check-cast p1, LEu1;

    invoke-virtual {p0, p1}, LDu1;->g(LEu1;)V

    return-object p0
.end method

.method public final clone()Ljava/lang/Object;
    .locals 2

    invoke-static {}, LDu1;->f()LDu1;

    move-result-object v0

    invoke-virtual {p0}, LDu1;->e()LEu1;

    move-result-object v1

    invoke-virtual {v0, v1}, LDu1;->g(LEu1;)V

    return-object v0
.end method

.method public final e()LEu1;
    .locals 5

    new-instance v0, LEu1;

    invoke-direct {v0, p0}, LEu1;-><init>(LDu1;)V

    iget v1, p0, LDu1;->d:I

    and-int/lit8 v2, v1, 0x1

    const/4 v3, 0x1

    if-ne v2, v3, :cond_0

    goto :goto_0

    :cond_0
    const/4 v3, 0x0

    :goto_0
    iget v2, p0, LDu1;->e:I

    iput v2, v0, LEu1;->d:I

    and-int/lit8 v2, v1, 0x2

    const/4 v4, 0x2

    if-ne v2, v4, :cond_1

    or-int/lit8 v3, v3, 0x2

    :cond_1
    iget v2, p0, LDu1;->f:I

    iput v2, v0, LEu1;->e:I

    and-int/lit8 v2, v1, 0x4

    const/4 v4, 0x4

    if-ne v2, v4, :cond_2

    iget-object v2, p0, LDu1;->g:Ljava/util/List;

    invoke-static {v2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v2

    iput-object v2, p0, LDu1;->g:Ljava/util/List;

    iget v2, p0, LDu1;->d:I

    and-int/lit8 v2, v2, -0x5

    iput v2, p0, LDu1;->d:I

    :cond_2
    iget-object v2, p0, LDu1;->g:Ljava/util/List;

    iput-object v2, v0, LEu1;->f:Ljava/util/List;

    and-int/lit8 v2, v1, 0x8

    const/16 v4, 0x8

    if-ne v2, v4, :cond_3

    or-int/lit8 v3, v3, 0x4

    :cond_3
    iget-object v2, p0, LDu1;->h:LCu1;

    iput-object v2, v0, LEu1;->g:LCu1;

    and-int/lit8 v2, v1, 0x10

    const/16 v4, 0x10

    if-ne v2, v4, :cond_4

    or-int/lit8 v3, v3, 0x8

    :cond_4
    iget v2, p0, LDu1;->i:I

    iput v2, v0, LEu1;->h:I

    and-int/lit8 v2, v1, 0x20

    const/16 v4, 0x20

    if-ne v2, v4, :cond_5

    or-int/lit8 v3, v3, 0x10

    :cond_5
    iget-object v2, p0, LDu1;->j:LCu1;

    iput-object v2, v0, LEu1;->i:LCu1;

    const/16 v2, 0x40

    and-int/2addr v1, v2

    if-ne v1, v2, :cond_6

    or-int/lit8 v3, v3, 0x20

    :cond_6
    iget v1, p0, LDu1;->k:I

    iput v1, v0, LEu1;->j:I

    iget v1, p0, LDu1;->d:I

    const/16 v2, 0x80

    and-int/2addr v1, v2

    if-ne v1, v2, :cond_7

    iget-object v1, p0, LDu1;->l:Ljava/util/List;

    invoke-static {v1}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v1

    iput-object v1, p0, LDu1;->l:Ljava/util/List;

    iget v1, p0, LDu1;->d:I

    and-int/lit16 v1, v1, -0x81

    iput v1, p0, LDu1;->d:I

    :cond_7
    iget-object v1, p0, LDu1;->l:Ljava/util/List;

    iput-object v1, v0, LEu1;->k:Ljava/util/List;

    iget v1, p0, LDu1;->d:I

    const/16 v2, 0x100

    and-int/2addr v1, v2

    if-ne v1, v2, :cond_8

    iget-object v1, p0, LDu1;->m:Ljava/util/List;

    invoke-static {v1}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v1

    iput-object v1, p0, LDu1;->m:Ljava/util/List;

    iget v1, p0, LDu1;->d:I

    and-int/lit16 v1, v1, -0x101

    iput v1, p0, LDu1;->d:I

    :cond_8
    iget-object v1, p0, LDu1;->m:Ljava/util/List;

    iput-object v1, v0, LEu1;->l:Ljava/util/List;

    iget v1, p0, LDu1;->d:I

    const/16 v2, 0x200

    and-int/2addr v1, v2

    if-ne v1, v2, :cond_9

    iget-object v1, p0, LDu1;->n:Ljava/util/List;

    invoke-static {v1}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v1

    iput-object v1, p0, LDu1;->n:Ljava/util/List;

    iget v1, p0, LDu1;->d:I

    and-int/lit16 v1, v1, -0x201

    iput v1, p0, LDu1;->d:I

    :cond_9
    iget-object v1, p0, LDu1;->n:Ljava/util/List;

    iput-object v1, v0, LEu1;->m:Ljava/util/List;

    iput v3, v0, LEu1;->c:I

    return-object v0
.end method

.method public final g(LEu1;)V
    .locals 4

    sget-object v0, LEu1;->p:LEu1;

    if-ne p1, v0, :cond_0

    return-void

    :cond_0
    iget v0, p1, LEu1;->c:I

    and-int/lit8 v1, v0, 0x1

    const/4 v2, 0x1

    if-ne v1, v2, :cond_1

    iget v1, p1, LEu1;->d:I

    iget v3, p0, LDu1;->d:I

    or-int/2addr v2, v3

    iput v2, p0, LDu1;->d:I

    iput v1, p0, LDu1;->e:I

    :cond_1
    const/4 v1, 0x2

    and-int/2addr v0, v1

    if-ne v0, v1, :cond_2

    iget v0, p1, LEu1;->e:I

    iget v2, p0, LDu1;->d:I

    or-int/2addr v1, v2

    iput v1, p0, LDu1;->d:I

    iput v0, p0, LDu1;->f:I

    :cond_2
    iget-object v0, p1, LEu1;->f:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    const/4 v1, 0x4

    if-nez v0, :cond_5

    iget-object v0, p0, LDu1;->g:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_3

    iget-object v0, p1, LEu1;->f:Ljava/util/List;

    iput-object v0, p0, LDu1;->g:Ljava/util/List;

    iget v0, p0, LDu1;->d:I

    and-int/lit8 v0, v0, -0x5

    iput v0, p0, LDu1;->d:I

    goto :goto_0

    :cond_3
    iget v0, p0, LDu1;->d:I

    and-int/2addr v0, v1

    if-eq v0, v1, :cond_4

    new-instance v0, Ljava/util/ArrayList;

    iget-object v2, p0, LDu1;->g:Ljava/util/List;

    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v0, p0, LDu1;->g:Ljava/util/List;

    iget v0, p0, LDu1;->d:I

    or-int/2addr v0, v1

    iput v0, p0, LDu1;->d:I

    :cond_4
    iget-object v0, p0, LDu1;->g:Ljava/util/List;

    iget-object v2, p1, LEu1;->f:Ljava/util/List;

    invoke-interface {v0, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_5
    :goto_0
    iget v0, p1, LEu1;->c:I

    and-int/2addr v0, v1

    const/16 v2, 0x8

    if-ne v0, v1, :cond_7

    iget-object v0, p1, LEu1;->g:LCu1;

    iget v1, p0, LDu1;->d:I

    and-int/2addr v1, v2

    if-ne v1, v2, :cond_6

    iget-object v1, p0, LDu1;->h:LCu1;

    sget-object v3, LCu1;->t:LCu1;

    if-eq v1, v3, :cond_6

    invoke-static {v1}, LCu1;->p(LCu1;)LBu1;

    move-result-object v1

    invoke-virtual {v1, v0}, LBu1;->g(LCu1;)LBu1;

    invoke-virtual {v1}, LBu1;->e()LCu1;

    move-result-object v0

    iput-object v0, p0, LDu1;->h:LCu1;

    goto :goto_1

    :cond_6
    iput-object v0, p0, LDu1;->h:LCu1;

    :goto_1
    iget v0, p0, LDu1;->d:I

    or-int/2addr v0, v2

    iput v0, p0, LDu1;->d:I

    :cond_7
    iget v0, p1, LEu1;->c:I

    and-int/lit8 v1, v0, 0x8

    const/16 v3, 0x10

    if-ne v1, v2, :cond_8

    iget v1, p1, LEu1;->h:I

    iget v2, p0, LDu1;->d:I

    or-int/2addr v2, v3

    iput v2, p0, LDu1;->d:I

    iput v1, p0, LDu1;->i:I

    :cond_8
    and-int/2addr v0, v3

    const/16 v1, 0x20

    if-ne v0, v3, :cond_a

    iget-object v0, p1, LEu1;->i:LCu1;

    iget v2, p0, LDu1;->d:I

    and-int/2addr v2, v1

    if-ne v2, v1, :cond_9

    iget-object v2, p0, LDu1;->j:LCu1;

    sget-object v3, LCu1;->t:LCu1;

    if-eq v2, v3, :cond_9

    invoke-static {v2}, LCu1;->p(LCu1;)LBu1;

    move-result-object v2

    invoke-virtual {v2, v0}, LBu1;->g(LCu1;)LBu1;

    invoke-virtual {v2}, LBu1;->e()LCu1;

    move-result-object v0

    iput-object v0, p0, LDu1;->j:LCu1;

    goto :goto_2

    :cond_9
    iput-object v0, p0, LDu1;->j:LCu1;

    :goto_2
    iget v0, p0, LDu1;->d:I

    or-int/2addr v0, v1

    iput v0, p0, LDu1;->d:I

    :cond_a
    iget v0, p1, LEu1;->c:I

    and-int/2addr v0, v1

    if-ne v0, v1, :cond_b

    iget v0, p1, LEu1;->j:I

    iget v1, p0, LDu1;->d:I

    or-int/lit8 v1, v1, 0x40

    iput v1, p0, LDu1;->d:I

    iput v0, p0, LDu1;->k:I

    :cond_b
    iget-object v0, p1, LEu1;->k:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_e

    iget-object v0, p0, LDu1;->l:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_c

    iget-object v0, p1, LEu1;->k:Ljava/util/List;

    iput-object v0, p0, LDu1;->l:Ljava/util/List;

    iget v0, p0, LDu1;->d:I

    and-int/lit16 v0, v0, -0x81

    iput v0, p0, LDu1;->d:I

    goto :goto_3

    :cond_c
    iget v0, p0, LDu1;->d:I

    const/16 v1, 0x80

    and-int/2addr v0, v1

    if-eq v0, v1, :cond_d

    new-instance v0, Ljava/util/ArrayList;

    iget-object v2, p0, LDu1;->l:Ljava/util/List;

    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v0, p0, LDu1;->l:Ljava/util/List;

    iget v0, p0, LDu1;->d:I

    or-int/2addr v0, v1

    iput v0, p0, LDu1;->d:I

    :cond_d
    iget-object v0, p0, LDu1;->l:Ljava/util/List;

    iget-object v1, p1, LEu1;->k:Ljava/util/List;

    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_e
    :goto_3
    iget-object v0, p1, LEu1;->l:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_11

    iget-object v0, p0, LDu1;->m:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_f

    iget-object v0, p1, LEu1;->l:Ljava/util/List;

    iput-object v0, p0, LDu1;->m:Ljava/util/List;

    iget v0, p0, LDu1;->d:I

    and-int/lit16 v0, v0, -0x101

    iput v0, p0, LDu1;->d:I

    goto :goto_4

    :cond_f
    iget v0, p0, LDu1;->d:I

    const/16 v1, 0x100

    and-int/2addr v0, v1

    if-eq v0, v1, :cond_10

    new-instance v0, Ljava/util/ArrayList;

    iget-object v2, p0, LDu1;->m:Ljava/util/List;

    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v0, p0, LDu1;->m:Ljava/util/List;

    iget v0, p0, LDu1;->d:I

    or-int/2addr v0, v1

    iput v0, p0, LDu1;->d:I

    :cond_10
    iget-object v0, p0, LDu1;->m:Ljava/util/List;

    iget-object v1, p1, LEu1;->l:Ljava/util/List;

    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_11
    :goto_4
    iget-object v0, p1, LEu1;->m:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_14

    iget-object v0, p0, LDu1;->n:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_12

    iget-object v0, p1, LEu1;->m:Ljava/util/List;

    iput-object v0, p0, LDu1;->n:Ljava/util/List;

    iget v0, p0, LDu1;->d:I

    and-int/lit16 v0, v0, -0x201

    iput v0, p0, LDu1;->d:I

    goto :goto_5

    :cond_12
    iget v0, p0, LDu1;->d:I

    const/16 v1, 0x200

    and-int/2addr v0, v1

    if-eq v0, v1, :cond_13

    new-instance v0, Ljava/util/ArrayList;

    iget-object v2, p0, LDu1;->n:Ljava/util/List;

    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v0, p0, LDu1;->n:Ljava/util/List;

    iget v0, p0, LDu1;->d:I

    or-int/2addr v0, v1

    iput v0, p0, LDu1;->d:I

    :cond_13
    iget-object v0, p0, LDu1;->n:Ljava/util/List;

    iget-object v1, p1, LEu1;->m:Ljava/util/List;

    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_14
    :goto_5
    invoke-virtual {p0, p1}, LNf0;->d(LOf0;)V

    iget-object v0, p0, LIf0;->a:Lvs;

    iget-object p1, p1, LEu1;->b:Lvs;

    invoke-virtual {v0, p1}, Lvs;->b(Lvs;)Lvs;

    move-result-object p1

    iput-object p1, p0, LIf0;->a:Lvs;

    return-void
.end method
