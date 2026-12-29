.class public final Lju1;
.super LNf0;
.source "SourceFile"


# instance fields
.field public d:I

.field public e:I

.field public f:I

.field public g:I

.field public h:LCu1;

.field public i:I

.field public j:Ljava/util/List;

.field public k:LCu1;

.field public l:I

.field public m:Ljava/util/List;

.field public n:Ljava/util/List;

.field public o:Ljava/util/List;

.field public p:Ljava/util/List;

.field public q:LIu1;

.field public r:Ljava/util/List;

.field public s:LZt1;

.field public t:Ljava/util/List;

.field public u:Ljava/util/List;

.field public v:Ljava/util/List;


# direct methods
.method public static f()Lju1;
    .locals 3

    new-instance v0, Lju1;

    invoke-direct {v0}, LNf0;-><init>()V

    const/4 v1, 0x6

    iput v1, v0, Lju1;->e:I

    iput v1, v0, Lju1;->f:I

    sget-object v1, LCu1;->t:LCu1;

    iput-object v1, v0, Lju1;->h:LCu1;

    sget-object v2, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object v2, v0, Lju1;->j:Ljava/util/List;

    iput-object v1, v0, Lju1;->k:LCu1;

    iput-object v2, v0, Lju1;->m:Ljava/util/List;

    iput-object v2, v0, Lju1;->n:Ljava/util/List;

    iput-object v2, v0, Lju1;->o:Ljava/util/List;

    iput-object v2, v0, Lju1;->p:Ljava/util/List;

    sget-object v1, LIu1;->g:LIu1;

    iput-object v1, v0, Lju1;->q:LIu1;

    iput-object v2, v0, Lju1;->r:Ljava/util/List;

    sget-object v1, LZt1;->e:LZt1;

    iput-object v1, v0, Lju1;->s:LZt1;

    iput-object v2, v0, Lju1;->t:Ljava/util/List;

    iput-object v2, v0, Lju1;->u:Ljava/util/List;

    iput-object v2, v0, Lju1;->v:Ljava/util/List;

    return-object v0
.end method


# virtual methods
.method public final a()LD1;
    .locals 2

    invoke-virtual {p0}, Lju1;->e()Lku1;

    move-result-object v0

    invoke-virtual {v0}, Lku1;->isInitialized()Z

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
    sget-object v1, Lku1;->z:LtD0;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, Lku1;

    invoke-direct {v1, p1, p2}, Lku1;-><init>(Lez;LX40;)V
    :try_end_0
    .catch Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {p0, v1}, Lju1;->g(Lku1;)V

    return-object p0

    :catchall_0
    move-exception p1

    goto :goto_0

    :catch_0
    move-exception p1

    :try_start_1
    iget-object p2, p1, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;->a:LD1;

    check-cast p2, Lku1;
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

    invoke-virtual {p0, v0}, Lju1;->g(Lku1;)V

    :cond_0
    throw p1
.end method

.method public final bridge synthetic c(LUf0;)LIf0;
    .locals 0

    check-cast p1, Lku1;

    invoke-virtual {p0, p1}, Lju1;->g(Lku1;)V

    return-object p0
.end method

.method public final clone()Ljava/lang/Object;
    .locals 2

    invoke-static {}, Lju1;->f()Lju1;

    move-result-object v0

    invoke-virtual {p0}, Lju1;->e()Lku1;

    move-result-object v1

    invoke-virtual {v0, v1}, Lju1;->g(Lku1;)V

    return-object v0
.end method

.method public final e()Lku1;
    .locals 5

    new-instance v0, Lku1;

    invoke-direct {v0, p0}, Lku1;-><init>(Lju1;)V

    iget v1, p0, Lju1;->d:I

    and-int/lit8 v2, v1, 0x1

    const/4 v3, 0x1

    if-ne v2, v3, :cond_0

    goto :goto_0

    :cond_0
    const/4 v3, 0x0

    :goto_0
    iget v2, p0, Lju1;->e:I

    iput v2, v0, Lku1;->d:I

    and-int/lit8 v2, v1, 0x2

    const/4 v4, 0x2

    if-ne v2, v4, :cond_1

    or-int/lit8 v3, v3, 0x2

    :cond_1
    iget v2, p0, Lju1;->f:I

    iput v2, v0, Lku1;->e:I

    and-int/lit8 v2, v1, 0x4

    const/4 v4, 0x4

    if-ne v2, v4, :cond_2

    or-int/lit8 v3, v3, 0x4

    :cond_2
    iget v2, p0, Lju1;->g:I

    iput v2, v0, Lku1;->f:I

    and-int/lit8 v2, v1, 0x8

    const/16 v4, 0x8

    if-ne v2, v4, :cond_3

    or-int/lit8 v3, v3, 0x8

    :cond_3
    iget-object v2, p0, Lju1;->h:LCu1;

    iput-object v2, v0, Lku1;->g:LCu1;

    and-int/lit8 v2, v1, 0x10

    const/16 v4, 0x10

    if-ne v2, v4, :cond_4

    or-int/lit8 v3, v3, 0x10

    :cond_4
    iget v2, p0, Lju1;->i:I

    iput v2, v0, Lku1;->h:I

    and-int/lit8 v2, v1, 0x20

    const/16 v4, 0x20

    if-ne v2, v4, :cond_5

    iget-object v2, p0, Lju1;->j:Ljava/util/List;

    invoke-static {v2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v2

    iput-object v2, p0, Lju1;->j:Ljava/util/List;

    iget v2, p0, Lju1;->d:I

    and-int/lit8 v2, v2, -0x21

    iput v2, p0, Lju1;->d:I

    :cond_5
    iget-object v2, p0, Lju1;->j:Ljava/util/List;

    iput-object v2, v0, Lku1;->i:Ljava/util/List;

    and-int/lit8 v2, v1, 0x40

    const/16 v4, 0x40

    if-ne v2, v4, :cond_6

    or-int/lit8 v3, v3, 0x20

    :cond_6
    iget-object v2, p0, Lju1;->k:LCu1;

    iput-object v2, v0, Lku1;->j:LCu1;

    and-int/lit16 v2, v1, 0x80

    const/16 v4, 0x80

    if-ne v2, v4, :cond_7

    or-int/lit8 v3, v3, 0x40

    :cond_7
    iget v2, p0, Lju1;->l:I

    iput v2, v0, Lku1;->k:I

    iget v2, p0, Lju1;->d:I

    const/16 v4, 0x100

    and-int/2addr v2, v4

    if-ne v2, v4, :cond_8

    iget-object v2, p0, Lju1;->m:Ljava/util/List;

    invoke-static {v2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v2

    iput-object v2, p0, Lju1;->m:Ljava/util/List;

    iget v2, p0, Lju1;->d:I

    and-int/lit16 v2, v2, -0x101

    iput v2, p0, Lju1;->d:I

    :cond_8
    iget-object v2, p0, Lju1;->m:Ljava/util/List;

    iput-object v2, v0, Lku1;->l:Ljava/util/List;

    iget v2, p0, Lju1;->d:I

    const/16 v4, 0x200

    and-int/2addr v2, v4

    if-ne v2, v4, :cond_9

    iget-object v2, p0, Lju1;->n:Ljava/util/List;

    invoke-static {v2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v2

    iput-object v2, p0, Lju1;->n:Ljava/util/List;

    iget v2, p0, Lju1;->d:I

    and-int/lit16 v2, v2, -0x201

    iput v2, p0, Lju1;->d:I

    :cond_9
    iget-object v2, p0, Lju1;->n:Ljava/util/List;

    iput-object v2, v0, Lku1;->m:Ljava/util/List;

    iget v2, p0, Lju1;->d:I

    const/16 v4, 0x400

    and-int/2addr v2, v4

    if-ne v2, v4, :cond_a

    iget-object v2, p0, Lju1;->o:Ljava/util/List;

    invoke-static {v2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v2

    iput-object v2, p0, Lju1;->o:Ljava/util/List;

    iget v2, p0, Lju1;->d:I

    and-int/lit16 v2, v2, -0x401

    iput v2, p0, Lju1;->d:I

    :cond_a
    iget-object v2, p0, Lju1;->o:Ljava/util/List;

    iput-object v2, v0, Lku1;->o:Ljava/util/List;

    iget v2, p0, Lju1;->d:I

    const/16 v4, 0x800

    and-int/2addr v2, v4

    if-ne v2, v4, :cond_b

    iget-object v2, p0, Lju1;->p:Ljava/util/List;

    invoke-static {v2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v2

    iput-object v2, p0, Lju1;->p:Ljava/util/List;

    iget v2, p0, Lju1;->d:I

    and-int/lit16 v2, v2, -0x801

    iput v2, p0, Lju1;->d:I

    :cond_b
    iget-object v2, p0, Lju1;->p:Ljava/util/List;

    iput-object v2, v0, Lku1;->p:Ljava/util/List;

    and-int/lit16 v2, v1, 0x1000

    const/16 v4, 0x1000

    if-ne v2, v4, :cond_c

    or-int/lit16 v3, v3, 0x80

    :cond_c
    iget-object v2, p0, Lju1;->q:LIu1;

    iput-object v2, v0, Lku1;->q:LIu1;

    iget v2, p0, Lju1;->d:I

    const/16 v4, 0x2000

    and-int/2addr v2, v4

    if-ne v2, v4, :cond_d

    iget-object v2, p0, Lju1;->r:Ljava/util/List;

    invoke-static {v2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v2

    iput-object v2, p0, Lju1;->r:Ljava/util/List;

    iget v2, p0, Lju1;->d:I

    and-int/lit16 v2, v2, -0x2001

    iput v2, p0, Lju1;->d:I

    :cond_d
    iget-object v2, p0, Lju1;->r:Ljava/util/List;

    iput-object v2, v0, Lku1;->r:Ljava/util/List;

    const/16 v2, 0x4000

    and-int/2addr v1, v2

    if-ne v1, v2, :cond_e

    or-int/lit16 v3, v3, 0x100

    :cond_e
    iget-object v1, p0, Lju1;->s:LZt1;

    iput-object v1, v0, Lku1;->s:LZt1;

    iget v1, p0, Lju1;->d:I

    const v2, 0x8000

    and-int/2addr v1, v2

    if-ne v1, v2, :cond_f

    iget-object v1, p0, Lju1;->t:Ljava/util/List;

    invoke-static {v1}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v1

    iput-object v1, p0, Lju1;->t:Ljava/util/List;

    iget v1, p0, Lju1;->d:I

    const v2, -0x8001

    and-int/2addr v1, v2

    iput v1, p0, Lju1;->d:I

    :cond_f
    iget-object v1, p0, Lju1;->t:Ljava/util/List;

    iput-object v1, v0, Lku1;->t:Ljava/util/List;

    iget v1, p0, Lju1;->d:I

    const/high16 v2, 0x10000

    and-int/2addr v1, v2

    if-ne v1, v2, :cond_10

    iget-object v1, p0, Lju1;->u:Ljava/util/List;

    invoke-static {v1}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v1

    iput-object v1, p0, Lju1;->u:Ljava/util/List;

    iget v1, p0, Lju1;->d:I

    const v2, -0x10001

    and-int/2addr v1, v2

    iput v1, p0, Lju1;->d:I

    :cond_10
    iget-object v1, p0, Lju1;->u:Ljava/util/List;

    iput-object v1, v0, Lku1;->u:Ljava/util/List;

    iget v1, p0, Lju1;->d:I

    const/high16 v2, 0x20000

    and-int/2addr v1, v2

    if-ne v1, v2, :cond_11

    iget-object v1, p0, Lju1;->v:Ljava/util/List;

    invoke-static {v1}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v1

    iput-object v1, p0, Lju1;->v:Ljava/util/List;

    iget v1, p0, Lju1;->d:I

    const v2, -0x20001

    and-int/2addr v1, v2

    iput v1, p0, Lju1;->d:I

    :cond_11
    iget-object v1, p0, Lju1;->v:Ljava/util/List;

    iput-object v1, v0, Lku1;->v:Ljava/util/List;

    iput v3, v0, Lku1;->c:I

    return-object v0
.end method

.method public final g(Lku1;)V
    .locals 5

    sget-object v0, Lku1;->y:Lku1;

    if-ne p1, v0, :cond_0

    return-void

    :cond_0
    iget v0, p1, Lku1;->c:I

    and-int/lit8 v1, v0, 0x1

    const/4 v2, 0x1

    if-ne v1, v2, :cond_1

    iget v1, p1, Lku1;->d:I

    iget v3, p0, Lju1;->d:I

    or-int/2addr v2, v3

    iput v2, p0, Lju1;->d:I

    iput v1, p0, Lju1;->e:I

    :cond_1
    and-int/lit8 v1, v0, 0x2

    const/4 v2, 0x2

    if-ne v1, v2, :cond_2

    iget v1, p1, Lku1;->e:I

    iget v3, p0, Lju1;->d:I

    or-int/2addr v2, v3

    iput v2, p0, Lju1;->d:I

    iput v1, p0, Lju1;->f:I

    :cond_2
    and-int/lit8 v1, v0, 0x4

    const/4 v2, 0x4

    if-ne v1, v2, :cond_3

    iget v1, p1, Lku1;->f:I

    iget v3, p0, Lju1;->d:I

    or-int/2addr v2, v3

    iput v2, p0, Lju1;->d:I

    iput v1, p0, Lju1;->g:I

    :cond_3
    const/16 v1, 0x8

    and-int/2addr v0, v1

    if-ne v0, v1, :cond_5

    iget-object v0, p1, Lku1;->g:LCu1;

    iget v2, p0, Lju1;->d:I

    and-int/2addr v2, v1

    if-ne v2, v1, :cond_4

    iget-object v2, p0, Lju1;->h:LCu1;

    sget-object v3, LCu1;->t:LCu1;

    if-eq v2, v3, :cond_4

    invoke-static {v2}, LCu1;->p(LCu1;)LBu1;

    move-result-object v2

    invoke-virtual {v2, v0}, LBu1;->g(LCu1;)LBu1;

    invoke-virtual {v2}, LBu1;->e()LCu1;

    move-result-object v0

    iput-object v0, p0, Lju1;->h:LCu1;

    goto :goto_0

    :cond_4
    iput-object v0, p0, Lju1;->h:LCu1;

    :goto_0
    iget v0, p0, Lju1;->d:I

    or-int/2addr v0, v1

    iput v0, p0, Lju1;->d:I

    :cond_5
    iget v0, p1, Lku1;->c:I

    const/16 v1, 0x10

    and-int/2addr v0, v1

    if-ne v0, v1, :cond_6

    iget v0, p1, Lku1;->h:I

    iget v2, p0, Lju1;->d:I

    or-int/2addr v1, v2

    iput v1, p0, Lju1;->d:I

    iput v0, p0, Lju1;->i:I

    :cond_6
    iget-object v0, p1, Lku1;->i:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    const/16 v1, 0x20

    if-nez v0, :cond_9

    iget-object v0, p0, Lju1;->j:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_7

    iget-object v0, p1, Lku1;->i:Ljava/util/List;

    iput-object v0, p0, Lju1;->j:Ljava/util/List;

    iget v0, p0, Lju1;->d:I

    and-int/lit8 v0, v0, -0x21

    iput v0, p0, Lju1;->d:I

    goto :goto_1

    :cond_7
    iget v0, p0, Lju1;->d:I

    and-int/2addr v0, v1

    if-eq v0, v1, :cond_8

    new-instance v0, Ljava/util/ArrayList;

    iget-object v2, p0, Lju1;->j:Ljava/util/List;

    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v0, p0, Lju1;->j:Ljava/util/List;

    iget v0, p0, Lju1;->d:I

    or-int/2addr v0, v1

    iput v0, p0, Lju1;->d:I

    :cond_8
    iget-object v0, p0, Lju1;->j:Ljava/util/List;

    iget-object v2, p1, Lku1;->i:Ljava/util/List;

    invoke-interface {v0, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_9
    :goto_1
    iget v0, p1, Lku1;->c:I

    and-int/2addr v0, v1

    const/16 v2, 0x40

    if-ne v0, v1, :cond_b

    iget-object v0, p1, Lku1;->j:LCu1;

    iget v1, p0, Lju1;->d:I

    and-int/2addr v1, v2

    if-ne v1, v2, :cond_a

    iget-object v1, p0, Lju1;->k:LCu1;

    sget-object v3, LCu1;->t:LCu1;

    if-eq v1, v3, :cond_a

    invoke-static {v1}, LCu1;->p(LCu1;)LBu1;

    move-result-object v1

    invoke-virtual {v1, v0}, LBu1;->g(LCu1;)LBu1;

    invoke-virtual {v1}, LBu1;->e()LCu1;

    move-result-object v0

    iput-object v0, p0, Lju1;->k:LCu1;

    goto :goto_2

    :cond_a
    iput-object v0, p0, Lju1;->k:LCu1;

    :goto_2
    iget v0, p0, Lju1;->d:I

    or-int/2addr v0, v2

    iput v0, p0, Lju1;->d:I

    :cond_b
    iget v0, p1, Lku1;->c:I

    and-int/2addr v0, v2

    const/16 v1, 0x80

    if-ne v0, v2, :cond_c

    iget v0, p1, Lku1;->k:I

    iget v2, p0, Lju1;->d:I

    or-int/2addr v2, v1

    iput v2, p0, Lju1;->d:I

    iput v0, p0, Lju1;->l:I

    :cond_c
    iget-object v0, p1, Lku1;->l:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    const/16 v2, 0x100

    if-nez v0, :cond_f

    iget-object v0, p0, Lju1;->m:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_d

    iget-object v0, p1, Lku1;->l:Ljava/util/List;

    iput-object v0, p0, Lju1;->m:Ljava/util/List;

    iget v0, p0, Lju1;->d:I

    and-int/lit16 v0, v0, -0x101

    iput v0, p0, Lju1;->d:I

    goto :goto_3

    :cond_d
    iget v0, p0, Lju1;->d:I

    and-int/2addr v0, v2

    if-eq v0, v2, :cond_e

    new-instance v0, Ljava/util/ArrayList;

    iget-object v3, p0, Lju1;->m:Ljava/util/List;

    invoke-direct {v0, v3}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v0, p0, Lju1;->m:Ljava/util/List;

    iget v0, p0, Lju1;->d:I

    or-int/2addr v0, v2

    iput v0, p0, Lju1;->d:I

    :cond_e
    iget-object v0, p0, Lju1;->m:Ljava/util/List;

    iget-object v3, p1, Lku1;->l:Ljava/util/List;

    invoke-interface {v0, v3}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_f
    :goto_3
    iget-object v0, p1, Lku1;->m:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_12

    iget-object v0, p0, Lju1;->n:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_10

    iget-object v0, p1, Lku1;->m:Ljava/util/List;

    iput-object v0, p0, Lju1;->n:Ljava/util/List;

    iget v0, p0, Lju1;->d:I

    and-int/lit16 v0, v0, -0x201

    iput v0, p0, Lju1;->d:I

    goto :goto_4

    :cond_10
    iget v0, p0, Lju1;->d:I

    const/16 v3, 0x200

    and-int/2addr v0, v3

    if-eq v0, v3, :cond_11

    new-instance v0, Ljava/util/ArrayList;

    iget-object v4, p0, Lju1;->n:Ljava/util/List;

    invoke-direct {v0, v4}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v0, p0, Lju1;->n:Ljava/util/List;

    iget v0, p0, Lju1;->d:I

    or-int/2addr v0, v3

    iput v0, p0, Lju1;->d:I

    :cond_11
    iget-object v0, p0, Lju1;->n:Ljava/util/List;

    iget-object v3, p1, Lku1;->m:Ljava/util/List;

    invoke-interface {v0, v3}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_12
    :goto_4
    iget-object v0, p1, Lku1;->o:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_15

    iget-object v0, p0, Lju1;->o:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_13

    iget-object v0, p1, Lku1;->o:Ljava/util/List;

    iput-object v0, p0, Lju1;->o:Ljava/util/List;

    iget v0, p0, Lju1;->d:I

    and-int/lit16 v0, v0, -0x401

    iput v0, p0, Lju1;->d:I

    goto :goto_5

    :cond_13
    iget v0, p0, Lju1;->d:I

    const/16 v3, 0x400

    and-int/2addr v0, v3

    if-eq v0, v3, :cond_14

    new-instance v0, Ljava/util/ArrayList;

    iget-object v4, p0, Lju1;->o:Ljava/util/List;

    invoke-direct {v0, v4}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v0, p0, Lju1;->o:Ljava/util/List;

    iget v0, p0, Lju1;->d:I

    or-int/2addr v0, v3

    iput v0, p0, Lju1;->d:I

    :cond_14
    iget-object v0, p0, Lju1;->o:Ljava/util/List;

    iget-object v3, p1, Lku1;->o:Ljava/util/List;

    invoke-interface {v0, v3}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_15
    :goto_5
    iget-object v0, p1, Lku1;->p:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_18

    iget-object v0, p0, Lju1;->p:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_16

    iget-object v0, p1, Lku1;->p:Ljava/util/List;

    iput-object v0, p0, Lju1;->p:Ljava/util/List;

    iget v0, p0, Lju1;->d:I

    and-int/lit16 v0, v0, -0x801

    iput v0, p0, Lju1;->d:I

    goto :goto_6

    :cond_16
    iget v0, p0, Lju1;->d:I

    const/16 v3, 0x800

    and-int/2addr v0, v3

    if-eq v0, v3, :cond_17

    new-instance v0, Ljava/util/ArrayList;

    iget-object v4, p0, Lju1;->p:Ljava/util/List;

    invoke-direct {v0, v4}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v0, p0, Lju1;->p:Ljava/util/List;

    iget v0, p0, Lju1;->d:I

    or-int/2addr v0, v3

    iput v0, p0, Lju1;->d:I

    :cond_17
    iget-object v0, p0, Lju1;->p:Ljava/util/List;

    iget-object v3, p1, Lku1;->p:Ljava/util/List;

    invoke-interface {v0, v3}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_18
    :goto_6
    iget v0, p1, Lku1;->c:I

    and-int/2addr v0, v1

    if-ne v0, v1, :cond_1a

    iget-object v0, p1, Lku1;->q:LIu1;

    iget v1, p0, Lju1;->d:I

    const/16 v3, 0x1000

    and-int/2addr v1, v3

    if-ne v1, v3, :cond_19

    iget-object v1, p0, Lju1;->q:LIu1;

    sget-object v4, LIu1;->g:LIu1;

    if-eq v1, v4, :cond_19

    invoke-static {v1}, LIu1;->g(LIu1;)LQt1;

    move-result-object v1

    invoke-virtual {v1, v0}, LQt1;->h(LIu1;)V

    invoke-virtual {v1}, LQt1;->e()LIu1;

    move-result-object v0

    iput-object v0, p0, Lju1;->q:LIu1;

    goto :goto_7

    :cond_19
    iput-object v0, p0, Lju1;->q:LIu1;

    :goto_7
    iget v0, p0, Lju1;->d:I

    or-int/2addr v0, v3

    iput v0, p0, Lju1;->d:I

    :cond_1a
    iget-object v0, p1, Lku1;->r:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_1d

    iget-object v0, p0, Lju1;->r:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_1b

    iget-object v0, p1, Lku1;->r:Ljava/util/List;

    iput-object v0, p0, Lju1;->r:Ljava/util/List;

    iget v0, p0, Lju1;->d:I

    and-int/lit16 v0, v0, -0x2001

    iput v0, p0, Lju1;->d:I

    goto :goto_8

    :cond_1b
    iget v0, p0, Lju1;->d:I

    const/16 v1, 0x2000

    and-int/2addr v0, v1

    if-eq v0, v1, :cond_1c

    new-instance v0, Ljava/util/ArrayList;

    iget-object v3, p0, Lju1;->r:Ljava/util/List;

    invoke-direct {v0, v3}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v0, p0, Lju1;->r:Ljava/util/List;

    iget v0, p0, Lju1;->d:I

    or-int/2addr v0, v1

    iput v0, p0, Lju1;->d:I

    :cond_1c
    iget-object v0, p0, Lju1;->r:Ljava/util/List;

    iget-object v1, p1, Lku1;->r:Ljava/util/List;

    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_1d
    :goto_8
    iget v0, p1, Lku1;->c:I

    and-int/2addr v0, v2

    if-ne v0, v2, :cond_1f

    iget-object v0, p1, Lku1;->s:LZt1;

    iget v1, p0, Lju1;->d:I

    const/16 v2, 0x4000

    and-int/2addr v1, v2

    if-ne v1, v2, :cond_1e

    iget-object v1, p0, Lju1;->s:LZt1;

    sget-object v3, LZt1;->e:LZt1;

    if-eq v1, v3, :cond_1e

    new-instance v3, LYt1;

    const/4 v4, 0x0

    invoke-direct {v3, v4}, LYt1;-><init>(I)V

    sget-object v4, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object v4, v3, LYt1;->d:Ljava/util/List;

    invoke-virtual {v3, v1}, LYt1;->h(LZt1;)V

    invoke-virtual {v3, v0}, LYt1;->h(LZt1;)V

    invoke-virtual {v3}, LYt1;->d()LZt1;

    move-result-object v0

    iput-object v0, p0, Lju1;->s:LZt1;

    goto :goto_9

    :cond_1e
    iput-object v0, p0, Lju1;->s:LZt1;

    :goto_9
    iget v0, p0, Lju1;->d:I

    or-int/2addr v0, v2

    iput v0, p0, Lju1;->d:I

    :cond_1f
    iget-object v0, p1, Lku1;->t:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_22

    iget-object v0, p0, Lju1;->t:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_20

    iget-object v0, p1, Lku1;->t:Ljava/util/List;

    iput-object v0, p0, Lju1;->t:Ljava/util/List;

    iget v0, p0, Lju1;->d:I

    const v1, -0x8001

    and-int/2addr v0, v1

    iput v0, p0, Lju1;->d:I

    goto :goto_a

    :cond_20
    iget v0, p0, Lju1;->d:I

    const v1, 0x8000

    and-int/2addr v0, v1

    if-eq v0, v1, :cond_21

    new-instance v0, Ljava/util/ArrayList;

    iget-object v2, p0, Lju1;->t:Ljava/util/List;

    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v0, p0, Lju1;->t:Ljava/util/List;

    iget v0, p0, Lju1;->d:I

    or-int/2addr v0, v1

    iput v0, p0, Lju1;->d:I

    :cond_21
    iget-object v0, p0, Lju1;->t:Ljava/util/List;

    iget-object v1, p1, Lku1;->t:Ljava/util/List;

    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_22
    :goto_a
    iget-object v0, p1, Lku1;->u:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_25

    iget-object v0, p0, Lju1;->u:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_23

    iget-object v0, p1, Lku1;->u:Ljava/util/List;

    iput-object v0, p0, Lju1;->u:Ljava/util/List;

    iget v0, p0, Lju1;->d:I

    const v1, -0x10001

    and-int/2addr v0, v1

    iput v0, p0, Lju1;->d:I

    goto :goto_b

    :cond_23
    iget v0, p0, Lju1;->d:I

    const/high16 v1, 0x10000

    and-int/2addr v0, v1

    if-eq v0, v1, :cond_24

    new-instance v0, Ljava/util/ArrayList;

    iget-object v2, p0, Lju1;->u:Ljava/util/List;

    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v0, p0, Lju1;->u:Ljava/util/List;

    iget v0, p0, Lju1;->d:I

    or-int/2addr v0, v1

    iput v0, p0, Lju1;->d:I

    :cond_24
    iget-object v0, p0, Lju1;->u:Ljava/util/List;

    iget-object v1, p1, Lku1;->u:Ljava/util/List;

    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_25
    :goto_b
    iget-object v0, p1, Lku1;->v:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_28

    iget-object v0, p0, Lju1;->v:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_26

    iget-object v0, p1, Lku1;->v:Ljava/util/List;

    iput-object v0, p0, Lju1;->v:Ljava/util/List;

    iget v0, p0, Lju1;->d:I

    const v1, -0x20001

    and-int/2addr v0, v1

    iput v0, p0, Lju1;->d:I

    goto :goto_c

    :cond_26
    iget v0, p0, Lju1;->d:I

    const/high16 v1, 0x20000

    and-int/2addr v0, v1

    if-eq v0, v1, :cond_27

    new-instance v0, Ljava/util/ArrayList;

    iget-object v2, p0, Lju1;->v:Ljava/util/List;

    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v0, p0, Lju1;->v:Ljava/util/List;

    iget v0, p0, Lju1;->d:I

    or-int/2addr v0, v1

    iput v0, p0, Lju1;->d:I

    :cond_27
    iget-object v0, p0, Lju1;->v:Ljava/util/List;

    iget-object v1, p1, Lku1;->v:Ljava/util/List;

    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_28
    :goto_c
    invoke-virtual {p0, p1}, LNf0;->d(LOf0;)V

    iget-object v0, p0, LIf0;->a:Lvs;

    iget-object p1, p1, Lku1;->b:Lvs;

    invoke-virtual {v0, p1}, Lvs;->b(Lvs;)Lvs;

    move-result-object p1

    iput-object p1, p0, LIf0;->a:Lvs;

    return-void
.end method
