.class public final LSt1;
.super LNf0;
.source "SourceFile"


# instance fields
.field public A:LIu1;

.field public B:Ljava/util/List;

.field public C:LPu1;

.field public D:Ljava/util/List;

.field public d:I

.field public e:I

.field public f:I

.field public g:I

.field public h:Ljava/util/List;

.field public i:Ljava/util/List;

.field public j:Ljava/util/List;

.field public k:Ljava/util/List;

.field public l:Ljava/util/List;

.field public m:Ljava/util/List;

.field public n:Ljava/util/List;

.field public o:Ljava/util/List;

.field public p:Ljava/util/List;

.field public q:Ljava/util/List;

.field public r:Ljava/util/List;

.field public s:Ljava/util/List;

.field public t:I

.field public u:LCu1;

.field public v:I

.field public w:Ljava/util/List;

.field public x:Ljava/util/List;

.field public y:Ljava/util/List;

.field public z:Ljava/util/List;


# direct methods
.method public static f()LSt1;
    .locals 3

    new-instance v0, LSt1;

    invoke-direct {v0}, LNf0;-><init>()V

    const/4 v1, 0x6

    iput v1, v0, LSt1;->e:I

    sget-object v1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object v1, v0, LSt1;->h:Ljava/util/List;

    iput-object v1, v0, LSt1;->i:Ljava/util/List;

    iput-object v1, v0, LSt1;->j:Ljava/util/List;

    iput-object v1, v0, LSt1;->k:Ljava/util/List;

    iput-object v1, v0, LSt1;->l:Ljava/util/List;

    iput-object v1, v0, LSt1;->m:Ljava/util/List;

    iput-object v1, v0, LSt1;->n:Ljava/util/List;

    iput-object v1, v0, LSt1;->o:Ljava/util/List;

    iput-object v1, v0, LSt1;->p:Ljava/util/List;

    iput-object v1, v0, LSt1;->q:Ljava/util/List;

    iput-object v1, v0, LSt1;->r:Ljava/util/List;

    iput-object v1, v0, LSt1;->s:Ljava/util/List;

    sget-object v2, LCu1;->t:LCu1;

    iput-object v2, v0, LSt1;->u:LCu1;

    iput-object v1, v0, LSt1;->w:Ljava/util/List;

    iput-object v1, v0, LSt1;->x:Ljava/util/List;

    iput-object v1, v0, LSt1;->y:Ljava/util/List;

    iput-object v1, v0, LSt1;->z:Ljava/util/List;

    sget-object v2, LIu1;->g:LIu1;

    iput-object v2, v0, LSt1;->A:LIu1;

    iput-object v1, v0, LSt1;->B:Ljava/util/List;

    sget-object v2, LPu1;->e:LPu1;

    iput-object v2, v0, LSt1;->C:LPu1;

    iput-object v1, v0, LSt1;->D:Ljava/util/List;

    return-object v0
.end method


# virtual methods
.method public final a()LD1;
    .locals 2

    invoke-virtual {p0}, LSt1;->e()LUt1;

    move-result-object v0

    invoke-virtual {v0}, LUt1;->isInitialized()Z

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
    sget-object v1, LUt1;->M:LtD0;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, LUt1;

    invoke-direct {v1, p1, p2}, LUt1;-><init>(Lez;LX40;)V
    :try_end_0
    .catch Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {p0, v1}, LSt1;->g(LUt1;)V

    return-object p0

    :catchall_0
    move-exception p1

    goto :goto_0

    :catch_0
    move-exception p1

    :try_start_1
    iget-object p2, p1, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;->a:LD1;

    check-cast p2, LUt1;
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

    invoke-virtual {p0, v0}, LSt1;->g(LUt1;)V

    :cond_0
    throw p1
.end method

.method public final bridge synthetic c(LUf0;)LIf0;
    .locals 0

    check-cast p1, LUt1;

    invoke-virtual {p0, p1}, LSt1;->g(LUt1;)V

    return-object p0
.end method

.method public final clone()Ljava/lang/Object;
    .locals 2

    invoke-static {}, LSt1;->f()LSt1;

    move-result-object v0

    invoke-virtual {p0}, LSt1;->e()LUt1;

    move-result-object v1

    invoke-virtual {v0, v1}, LSt1;->g(LUt1;)V

    return-object v0
.end method

.method public final e()LUt1;
    .locals 5

    new-instance v0, LUt1;

    invoke-direct {v0, p0}, LUt1;-><init>(LSt1;)V

    iget v1, p0, LSt1;->d:I

    and-int/lit8 v2, v1, 0x1

    const/4 v3, 0x1

    if-ne v2, v3, :cond_0

    goto :goto_0

    :cond_0
    const/4 v3, 0x0

    :goto_0
    iget v2, p0, LSt1;->e:I

    iput v2, v0, LUt1;->d:I

    and-int/lit8 v2, v1, 0x2

    const/4 v4, 0x2

    if-ne v2, v4, :cond_1

    or-int/lit8 v3, v3, 0x2

    :cond_1
    iget v2, p0, LSt1;->f:I

    iput v2, v0, LUt1;->e:I

    and-int/lit8 v2, v1, 0x4

    const/4 v4, 0x4

    if-ne v2, v4, :cond_2

    or-int/lit8 v3, v3, 0x4

    :cond_2
    iget v2, p0, LSt1;->g:I

    iput v2, v0, LUt1;->f:I

    and-int/lit8 v2, v1, 0x8

    const/16 v4, 0x8

    if-ne v2, v4, :cond_3

    iget-object v2, p0, LSt1;->h:Ljava/util/List;

    invoke-static {v2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v2

    iput-object v2, p0, LSt1;->h:Ljava/util/List;

    iget v2, p0, LSt1;->d:I

    and-int/lit8 v2, v2, -0x9

    iput v2, p0, LSt1;->d:I

    :cond_3
    iget-object v2, p0, LSt1;->h:Ljava/util/List;

    iput-object v2, v0, LUt1;->g:Ljava/util/List;

    iget v2, p0, LSt1;->d:I

    const/16 v4, 0x10

    and-int/2addr v2, v4

    if-ne v2, v4, :cond_4

    iget-object v2, p0, LSt1;->i:Ljava/util/List;

    invoke-static {v2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v2

    iput-object v2, p0, LSt1;->i:Ljava/util/List;

    iget v2, p0, LSt1;->d:I

    and-int/lit8 v2, v2, -0x11

    iput v2, p0, LSt1;->d:I

    :cond_4
    iget-object v2, p0, LSt1;->i:Ljava/util/List;

    iput-object v2, v0, LUt1;->h:Ljava/util/List;

    iget v2, p0, LSt1;->d:I

    const/16 v4, 0x20

    and-int/2addr v2, v4

    if-ne v2, v4, :cond_5

    iget-object v2, p0, LSt1;->j:Ljava/util/List;

    invoke-static {v2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v2

    iput-object v2, p0, LSt1;->j:Ljava/util/List;

    iget v2, p0, LSt1;->d:I

    and-int/lit8 v2, v2, -0x21

    iput v2, p0, LSt1;->d:I

    :cond_5
    iget-object v2, p0, LSt1;->j:Ljava/util/List;

    iput-object v2, v0, LUt1;->i:Ljava/util/List;

    iget v2, p0, LSt1;->d:I

    const/16 v4, 0x40

    and-int/2addr v2, v4

    if-ne v2, v4, :cond_6

    iget-object v2, p0, LSt1;->k:Ljava/util/List;

    invoke-static {v2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v2

    iput-object v2, p0, LSt1;->k:Ljava/util/List;

    iget v2, p0, LSt1;->d:I

    and-int/lit8 v2, v2, -0x41

    iput v2, p0, LSt1;->d:I

    :cond_6
    iget-object v2, p0, LSt1;->k:Ljava/util/List;

    iput-object v2, v0, LUt1;->k:Ljava/util/List;

    iget v2, p0, LSt1;->d:I

    const/16 v4, 0x80

    and-int/2addr v2, v4

    if-ne v2, v4, :cond_7

    iget-object v2, p0, LSt1;->l:Ljava/util/List;

    invoke-static {v2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v2

    iput-object v2, p0, LSt1;->l:Ljava/util/List;

    iget v2, p0, LSt1;->d:I

    and-int/lit16 v2, v2, -0x81

    iput v2, p0, LSt1;->d:I

    :cond_7
    iget-object v2, p0, LSt1;->l:Ljava/util/List;

    iput-object v2, v0, LUt1;->m:Ljava/util/List;

    iget v2, p0, LSt1;->d:I

    const/16 v4, 0x100

    and-int/2addr v2, v4

    if-ne v2, v4, :cond_8

    iget-object v2, p0, LSt1;->m:Ljava/util/List;

    invoke-static {v2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v2

    iput-object v2, p0, LSt1;->m:Ljava/util/List;

    iget v2, p0, LSt1;->d:I

    and-int/lit16 v2, v2, -0x101

    iput v2, p0, LSt1;->d:I

    :cond_8
    iget-object v2, p0, LSt1;->m:Ljava/util/List;

    iput-object v2, v0, LUt1;->n:Ljava/util/List;

    iget v2, p0, LSt1;->d:I

    const/16 v4, 0x200

    and-int/2addr v2, v4

    if-ne v2, v4, :cond_9

    iget-object v2, p0, LSt1;->n:Ljava/util/List;

    invoke-static {v2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v2

    iput-object v2, p0, LSt1;->n:Ljava/util/List;

    iget v2, p0, LSt1;->d:I

    and-int/lit16 v2, v2, -0x201

    iput v2, p0, LSt1;->d:I

    :cond_9
    iget-object v2, p0, LSt1;->n:Ljava/util/List;

    iput-object v2, v0, LUt1;->p:Ljava/util/List;

    iget v2, p0, LSt1;->d:I

    const/16 v4, 0x400

    and-int/2addr v2, v4

    if-ne v2, v4, :cond_a

    iget-object v2, p0, LSt1;->o:Ljava/util/List;

    invoke-static {v2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v2

    iput-object v2, p0, LSt1;->o:Ljava/util/List;

    iget v2, p0, LSt1;->d:I

    and-int/lit16 v2, v2, -0x401

    iput v2, p0, LSt1;->d:I

    :cond_a
    iget-object v2, p0, LSt1;->o:Ljava/util/List;

    iput-object v2, v0, LUt1;->q:Ljava/util/List;

    iget v2, p0, LSt1;->d:I

    const/16 v4, 0x800

    and-int/2addr v2, v4

    if-ne v2, v4, :cond_b

    iget-object v2, p0, LSt1;->p:Ljava/util/List;

    invoke-static {v2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v2

    iput-object v2, p0, LSt1;->p:Ljava/util/List;

    iget v2, p0, LSt1;->d:I

    and-int/lit16 v2, v2, -0x801

    iput v2, p0, LSt1;->d:I

    :cond_b
    iget-object v2, p0, LSt1;->p:Ljava/util/List;

    iput-object v2, v0, LUt1;->r:Ljava/util/List;

    iget v2, p0, LSt1;->d:I

    const/16 v4, 0x1000

    and-int/2addr v2, v4

    if-ne v2, v4, :cond_c

    iget-object v2, p0, LSt1;->q:Ljava/util/List;

    invoke-static {v2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v2

    iput-object v2, p0, LSt1;->q:Ljava/util/List;

    iget v2, p0, LSt1;->d:I

    and-int/lit16 v2, v2, -0x1001

    iput v2, p0, LSt1;->d:I

    :cond_c
    iget-object v2, p0, LSt1;->q:Ljava/util/List;

    iput-object v2, v0, LUt1;->s:Ljava/util/List;

    iget v2, p0, LSt1;->d:I

    const/16 v4, 0x2000

    and-int/2addr v2, v4

    if-ne v2, v4, :cond_d

    iget-object v2, p0, LSt1;->r:Ljava/util/List;

    invoke-static {v2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v2

    iput-object v2, p0, LSt1;->r:Ljava/util/List;

    iget v2, p0, LSt1;->d:I

    and-int/lit16 v2, v2, -0x2001

    iput v2, p0, LSt1;->d:I

    :cond_d
    iget-object v2, p0, LSt1;->r:Ljava/util/List;

    iput-object v2, v0, LUt1;->t:Ljava/util/List;

    iget v2, p0, LSt1;->d:I

    const/16 v4, 0x4000

    and-int/2addr v2, v4

    if-ne v2, v4, :cond_e

    iget-object v2, p0, LSt1;->s:Ljava/util/List;

    invoke-static {v2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v2

    iput-object v2, p0, LSt1;->s:Ljava/util/List;

    iget v2, p0, LSt1;->d:I

    and-int/lit16 v2, v2, -0x4001

    iput v2, p0, LSt1;->d:I

    :cond_e
    iget-object v2, p0, LSt1;->s:Ljava/util/List;

    iput-object v2, v0, LUt1;->u:Ljava/util/List;

    const v2, 0x8000

    and-int v4, v1, v2

    if-ne v4, v2, :cond_f

    or-int/lit8 v3, v3, 0x8

    :cond_f
    iget v2, p0, LSt1;->t:I

    iput v2, v0, LUt1;->w:I

    const/high16 v2, 0x10000

    and-int v4, v1, v2

    if-ne v4, v2, :cond_10

    or-int/lit8 v3, v3, 0x10

    :cond_10
    iget-object v2, p0, LSt1;->u:LCu1;

    iput-object v2, v0, LUt1;->x:LCu1;

    const/high16 v2, 0x20000

    and-int v4, v1, v2

    if-ne v4, v2, :cond_11

    or-int/lit8 v3, v3, 0x20

    :cond_11
    iget v2, p0, LSt1;->v:I

    iput v2, v0, LUt1;->y:I

    iget v2, p0, LSt1;->d:I

    const/high16 v4, 0x40000

    and-int/2addr v2, v4

    if-ne v2, v4, :cond_12

    iget-object v2, p0, LSt1;->w:Ljava/util/List;

    invoke-static {v2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v2

    iput-object v2, p0, LSt1;->w:Ljava/util/List;

    iget v2, p0, LSt1;->d:I

    const v4, -0x40001

    and-int/2addr v2, v4

    iput v2, p0, LSt1;->d:I

    :cond_12
    iget-object v2, p0, LSt1;->w:Ljava/util/List;

    iput-object v2, v0, LUt1;->z:Ljava/util/List;

    iget v2, p0, LSt1;->d:I

    const/high16 v4, 0x80000

    and-int/2addr v2, v4

    if-ne v2, v4, :cond_13

    iget-object v2, p0, LSt1;->x:Ljava/util/List;

    invoke-static {v2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v2

    iput-object v2, p0, LSt1;->x:Ljava/util/List;

    iget v2, p0, LSt1;->d:I

    const v4, -0x80001

    and-int/2addr v2, v4

    iput v2, p0, LSt1;->d:I

    :cond_13
    iget-object v2, p0, LSt1;->x:Ljava/util/List;

    iput-object v2, v0, LUt1;->B:Ljava/util/List;

    iget v2, p0, LSt1;->d:I

    const/high16 v4, 0x100000

    and-int/2addr v2, v4

    if-ne v2, v4, :cond_14

    iget-object v2, p0, LSt1;->y:Ljava/util/List;

    invoke-static {v2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v2

    iput-object v2, p0, LSt1;->y:Ljava/util/List;

    iget v2, p0, LSt1;->d:I

    const v4, -0x100001

    and-int/2addr v2, v4

    iput v2, p0, LSt1;->d:I

    :cond_14
    iget-object v2, p0, LSt1;->y:Ljava/util/List;

    iput-object v2, v0, LUt1;->C:Ljava/util/List;

    iget v2, p0, LSt1;->d:I

    const/high16 v4, 0x200000

    and-int/2addr v2, v4

    if-ne v2, v4, :cond_15

    iget-object v2, p0, LSt1;->z:Ljava/util/List;

    invoke-static {v2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v2

    iput-object v2, p0, LSt1;->z:Ljava/util/List;

    iget v2, p0, LSt1;->d:I

    const v4, -0x200001

    and-int/2addr v2, v4

    iput v2, p0, LSt1;->d:I

    :cond_15
    iget-object v2, p0, LSt1;->z:Ljava/util/List;

    iput-object v2, v0, LUt1;->E:Ljava/util/List;

    const/high16 v2, 0x400000

    and-int v4, v1, v2

    if-ne v4, v2, :cond_16

    or-int/lit8 v3, v3, 0x40

    :cond_16
    iget-object v2, p0, LSt1;->A:LIu1;

    iput-object v2, v0, LUt1;->F:LIu1;

    iget v2, p0, LSt1;->d:I

    const/high16 v4, 0x800000

    and-int/2addr v2, v4

    if-ne v2, v4, :cond_17

    iget-object v2, p0, LSt1;->B:Ljava/util/List;

    invoke-static {v2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v2

    iput-object v2, p0, LSt1;->B:Ljava/util/List;

    iget v2, p0, LSt1;->d:I

    const v4, -0x800001

    and-int/2addr v2, v4

    iput v2, p0, LSt1;->d:I

    :cond_17
    iget-object v2, p0, LSt1;->B:Ljava/util/List;

    iput-object v2, v0, LUt1;->G:Ljava/util/List;

    const/high16 v2, 0x1000000

    and-int/2addr v1, v2

    if-ne v1, v2, :cond_18

    or-int/lit16 v3, v3, 0x80

    :cond_18
    iget-object v1, p0, LSt1;->C:LPu1;

    iput-object v1, v0, LUt1;->H:LPu1;

    iget v1, p0, LSt1;->d:I

    const/high16 v2, 0x2000000

    and-int/2addr v1, v2

    if-ne v1, v2, :cond_19

    iget-object v1, p0, LSt1;->D:Ljava/util/List;

    invoke-static {v1}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v1

    iput-object v1, p0, LSt1;->D:Ljava/util/List;

    iget v1, p0, LSt1;->d:I

    const v2, -0x2000001

    and-int/2addr v1, v2

    iput v1, p0, LSt1;->d:I

    :cond_19
    iget-object v1, p0, LSt1;->D:Ljava/util/List;

    iput-object v1, v0, LUt1;->I:Ljava/util/List;

    iput v3, v0, LUt1;->c:I

    return-object v0
.end method

.method public final g(LUt1;)V
    .locals 8

    sget-object v0, LUt1;->L:LUt1;

    if-ne p1, v0, :cond_0

    return-void

    :cond_0
    iget v0, p1, LUt1;->c:I

    and-int/lit8 v1, v0, 0x1

    const/4 v2, 0x1

    if-ne v1, v2, :cond_1

    iget v1, p1, LUt1;->d:I

    iget v3, p0, LSt1;->d:I

    or-int/2addr v2, v3

    iput v2, p0, LSt1;->d:I

    iput v1, p0, LSt1;->e:I

    :cond_1
    and-int/lit8 v1, v0, 0x2

    const/4 v2, 0x2

    if-ne v1, v2, :cond_2

    iget v1, p1, LUt1;->e:I

    iget v3, p0, LSt1;->d:I

    or-int/2addr v2, v3

    iput v2, p0, LSt1;->d:I

    iput v1, p0, LSt1;->f:I

    :cond_2
    const/4 v1, 0x4

    and-int/2addr v0, v1

    if-ne v0, v1, :cond_3

    iget v0, p1, LUt1;->f:I

    iget v2, p0, LSt1;->d:I

    or-int/2addr v1, v2

    iput v1, p0, LSt1;->d:I

    iput v0, p0, LSt1;->g:I

    :cond_3
    iget-object v0, p1, LUt1;->g:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    const/16 v1, 0x8

    if-nez v0, :cond_6

    iget-object v0, p0, LSt1;->h:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_4

    iget-object v0, p1, LUt1;->g:Ljava/util/List;

    iput-object v0, p0, LSt1;->h:Ljava/util/List;

    iget v0, p0, LSt1;->d:I

    and-int/lit8 v0, v0, -0x9

    iput v0, p0, LSt1;->d:I

    goto :goto_0

    :cond_4
    iget v0, p0, LSt1;->d:I

    and-int/2addr v0, v1

    if-eq v0, v1, :cond_5

    new-instance v0, Ljava/util/ArrayList;

    iget-object v2, p0, LSt1;->h:Ljava/util/List;

    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v0, p0, LSt1;->h:Ljava/util/List;

    iget v0, p0, LSt1;->d:I

    or-int/2addr v0, v1

    iput v0, p0, LSt1;->d:I

    :cond_5
    iget-object v0, p0, LSt1;->h:Ljava/util/List;

    iget-object v2, p1, LUt1;->g:Ljava/util/List;

    invoke-interface {v0, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_6
    :goto_0
    iget-object v0, p1, LUt1;->h:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    const/16 v2, 0x10

    if-nez v0, :cond_9

    iget-object v0, p0, LSt1;->i:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_7

    iget-object v0, p1, LUt1;->h:Ljava/util/List;

    iput-object v0, p0, LSt1;->i:Ljava/util/List;

    iget v0, p0, LSt1;->d:I

    and-int/lit8 v0, v0, -0x11

    iput v0, p0, LSt1;->d:I

    goto :goto_1

    :cond_7
    iget v0, p0, LSt1;->d:I

    and-int/2addr v0, v2

    if-eq v0, v2, :cond_8

    new-instance v0, Ljava/util/ArrayList;

    iget-object v3, p0, LSt1;->i:Ljava/util/List;

    invoke-direct {v0, v3}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v0, p0, LSt1;->i:Ljava/util/List;

    iget v0, p0, LSt1;->d:I

    or-int/2addr v0, v2

    iput v0, p0, LSt1;->d:I

    :cond_8
    iget-object v0, p0, LSt1;->i:Ljava/util/List;

    iget-object v3, p1, LUt1;->h:Ljava/util/List;

    invoke-interface {v0, v3}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_9
    :goto_1
    iget-object v0, p1, LUt1;->i:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    const/16 v3, 0x20

    if-nez v0, :cond_c

    iget-object v0, p0, LSt1;->j:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_a

    iget-object v0, p1, LUt1;->i:Ljava/util/List;

    iput-object v0, p0, LSt1;->j:Ljava/util/List;

    iget v0, p0, LSt1;->d:I

    and-int/lit8 v0, v0, -0x21

    iput v0, p0, LSt1;->d:I

    goto :goto_2

    :cond_a
    iget v0, p0, LSt1;->d:I

    and-int/2addr v0, v3

    if-eq v0, v3, :cond_b

    new-instance v0, Ljava/util/ArrayList;

    iget-object v4, p0, LSt1;->j:Ljava/util/List;

    invoke-direct {v0, v4}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v0, p0, LSt1;->j:Ljava/util/List;

    iget v0, p0, LSt1;->d:I

    or-int/2addr v0, v3

    iput v0, p0, LSt1;->d:I

    :cond_b
    iget-object v0, p0, LSt1;->j:Ljava/util/List;

    iget-object v4, p1, LUt1;->i:Ljava/util/List;

    invoke-interface {v0, v4}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_c
    :goto_2
    iget-object v0, p1, LUt1;->k:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    const/16 v4, 0x40

    if-nez v0, :cond_f

    iget-object v0, p0, LSt1;->k:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_d

    iget-object v0, p1, LUt1;->k:Ljava/util/List;

    iput-object v0, p0, LSt1;->k:Ljava/util/List;

    iget v0, p0, LSt1;->d:I

    and-int/lit8 v0, v0, -0x41

    iput v0, p0, LSt1;->d:I

    goto :goto_3

    :cond_d
    iget v0, p0, LSt1;->d:I

    and-int/2addr v0, v4

    if-eq v0, v4, :cond_e

    new-instance v0, Ljava/util/ArrayList;

    iget-object v5, p0, LSt1;->k:Ljava/util/List;

    invoke-direct {v0, v5}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v0, p0, LSt1;->k:Ljava/util/List;

    iget v0, p0, LSt1;->d:I

    or-int/2addr v0, v4

    iput v0, p0, LSt1;->d:I

    :cond_e
    iget-object v0, p0, LSt1;->k:Ljava/util/List;

    iget-object v5, p1, LUt1;->k:Ljava/util/List;

    invoke-interface {v0, v5}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_f
    :goto_3
    iget-object v0, p1, LUt1;->m:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    const/16 v5, 0x80

    if-nez v0, :cond_12

    iget-object v0, p0, LSt1;->l:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_10

    iget-object v0, p1, LUt1;->m:Ljava/util/List;

    iput-object v0, p0, LSt1;->l:Ljava/util/List;

    iget v0, p0, LSt1;->d:I

    and-int/lit16 v0, v0, -0x81

    iput v0, p0, LSt1;->d:I

    goto :goto_4

    :cond_10
    iget v0, p0, LSt1;->d:I

    and-int/2addr v0, v5

    if-eq v0, v5, :cond_11

    new-instance v0, Ljava/util/ArrayList;

    iget-object v6, p0, LSt1;->l:Ljava/util/List;

    invoke-direct {v0, v6}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v0, p0, LSt1;->l:Ljava/util/List;

    iget v0, p0, LSt1;->d:I

    or-int/2addr v0, v5

    iput v0, p0, LSt1;->d:I

    :cond_11
    iget-object v0, p0, LSt1;->l:Ljava/util/List;

    iget-object v6, p1, LUt1;->m:Ljava/util/List;

    invoke-interface {v0, v6}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_12
    :goto_4
    iget-object v0, p1, LUt1;->n:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_15

    iget-object v0, p0, LSt1;->m:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_13

    iget-object v0, p1, LUt1;->n:Ljava/util/List;

    iput-object v0, p0, LSt1;->m:Ljava/util/List;

    iget v0, p0, LSt1;->d:I

    and-int/lit16 v0, v0, -0x101

    iput v0, p0, LSt1;->d:I

    goto :goto_5

    :cond_13
    iget v0, p0, LSt1;->d:I

    const/16 v6, 0x100

    and-int/2addr v0, v6

    if-eq v0, v6, :cond_14

    new-instance v0, Ljava/util/ArrayList;

    iget-object v7, p0, LSt1;->m:Ljava/util/List;

    invoke-direct {v0, v7}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v0, p0, LSt1;->m:Ljava/util/List;

    iget v0, p0, LSt1;->d:I

    or-int/2addr v0, v6

    iput v0, p0, LSt1;->d:I

    :cond_14
    iget-object v0, p0, LSt1;->m:Ljava/util/List;

    iget-object v6, p1, LUt1;->n:Ljava/util/List;

    invoke-interface {v0, v6}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_15
    :goto_5
    iget-object v0, p1, LUt1;->p:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_18

    iget-object v0, p0, LSt1;->n:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_16

    iget-object v0, p1, LUt1;->p:Ljava/util/List;

    iput-object v0, p0, LSt1;->n:Ljava/util/List;

    iget v0, p0, LSt1;->d:I

    and-int/lit16 v0, v0, -0x201

    iput v0, p0, LSt1;->d:I

    goto :goto_6

    :cond_16
    iget v0, p0, LSt1;->d:I

    const/16 v6, 0x200

    and-int/2addr v0, v6

    if-eq v0, v6, :cond_17

    new-instance v0, Ljava/util/ArrayList;

    iget-object v7, p0, LSt1;->n:Ljava/util/List;

    invoke-direct {v0, v7}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v0, p0, LSt1;->n:Ljava/util/List;

    iget v0, p0, LSt1;->d:I

    or-int/2addr v0, v6

    iput v0, p0, LSt1;->d:I

    :cond_17
    iget-object v0, p0, LSt1;->n:Ljava/util/List;

    iget-object v6, p1, LUt1;->p:Ljava/util/List;

    invoke-interface {v0, v6}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_18
    :goto_6
    iget-object v0, p1, LUt1;->q:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_1b

    iget-object v0, p0, LSt1;->o:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_19

    iget-object v0, p1, LUt1;->q:Ljava/util/List;

    iput-object v0, p0, LSt1;->o:Ljava/util/List;

    iget v0, p0, LSt1;->d:I

    and-int/lit16 v0, v0, -0x401

    iput v0, p0, LSt1;->d:I

    goto :goto_7

    :cond_19
    iget v0, p0, LSt1;->d:I

    const/16 v6, 0x400

    and-int/2addr v0, v6

    if-eq v0, v6, :cond_1a

    new-instance v0, Ljava/util/ArrayList;

    iget-object v7, p0, LSt1;->o:Ljava/util/List;

    invoke-direct {v0, v7}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v0, p0, LSt1;->o:Ljava/util/List;

    iget v0, p0, LSt1;->d:I

    or-int/2addr v0, v6

    iput v0, p0, LSt1;->d:I

    :cond_1a
    iget-object v0, p0, LSt1;->o:Ljava/util/List;

    iget-object v6, p1, LUt1;->q:Ljava/util/List;

    invoke-interface {v0, v6}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_1b
    :goto_7
    iget-object v0, p1, LUt1;->r:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_1e

    iget-object v0, p0, LSt1;->p:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_1c

    iget-object v0, p1, LUt1;->r:Ljava/util/List;

    iput-object v0, p0, LSt1;->p:Ljava/util/List;

    iget v0, p0, LSt1;->d:I

    and-int/lit16 v0, v0, -0x801

    iput v0, p0, LSt1;->d:I

    goto :goto_8

    :cond_1c
    iget v0, p0, LSt1;->d:I

    const/16 v6, 0x800

    and-int/2addr v0, v6

    if-eq v0, v6, :cond_1d

    new-instance v0, Ljava/util/ArrayList;

    iget-object v7, p0, LSt1;->p:Ljava/util/List;

    invoke-direct {v0, v7}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v0, p0, LSt1;->p:Ljava/util/List;

    iget v0, p0, LSt1;->d:I

    or-int/2addr v0, v6

    iput v0, p0, LSt1;->d:I

    :cond_1d
    iget-object v0, p0, LSt1;->p:Ljava/util/List;

    iget-object v6, p1, LUt1;->r:Ljava/util/List;

    invoke-interface {v0, v6}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_1e
    :goto_8
    iget-object v0, p1, LUt1;->s:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_21

    iget-object v0, p0, LSt1;->q:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_1f

    iget-object v0, p1, LUt1;->s:Ljava/util/List;

    iput-object v0, p0, LSt1;->q:Ljava/util/List;

    iget v0, p0, LSt1;->d:I

    and-int/lit16 v0, v0, -0x1001

    iput v0, p0, LSt1;->d:I

    goto :goto_9

    :cond_1f
    iget v0, p0, LSt1;->d:I

    const/16 v6, 0x1000

    and-int/2addr v0, v6

    if-eq v0, v6, :cond_20

    new-instance v0, Ljava/util/ArrayList;

    iget-object v7, p0, LSt1;->q:Ljava/util/List;

    invoke-direct {v0, v7}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v0, p0, LSt1;->q:Ljava/util/List;

    iget v0, p0, LSt1;->d:I

    or-int/2addr v0, v6

    iput v0, p0, LSt1;->d:I

    :cond_20
    iget-object v0, p0, LSt1;->q:Ljava/util/List;

    iget-object v6, p1, LUt1;->s:Ljava/util/List;

    invoke-interface {v0, v6}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_21
    :goto_9
    iget-object v0, p1, LUt1;->t:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_24

    iget-object v0, p0, LSt1;->r:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_22

    iget-object v0, p1, LUt1;->t:Ljava/util/List;

    iput-object v0, p0, LSt1;->r:Ljava/util/List;

    iget v0, p0, LSt1;->d:I

    and-int/lit16 v0, v0, -0x2001

    iput v0, p0, LSt1;->d:I

    goto :goto_a

    :cond_22
    iget v0, p0, LSt1;->d:I

    const/16 v6, 0x2000

    and-int/2addr v0, v6

    if-eq v0, v6, :cond_23

    new-instance v0, Ljava/util/ArrayList;

    iget-object v7, p0, LSt1;->r:Ljava/util/List;

    invoke-direct {v0, v7}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v0, p0, LSt1;->r:Ljava/util/List;

    iget v0, p0, LSt1;->d:I

    or-int/2addr v0, v6

    iput v0, p0, LSt1;->d:I

    :cond_23
    iget-object v0, p0, LSt1;->r:Ljava/util/List;

    iget-object v6, p1, LUt1;->t:Ljava/util/List;

    invoke-interface {v0, v6}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_24
    :goto_a
    iget-object v0, p1, LUt1;->u:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_27

    iget-object v0, p0, LSt1;->s:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_25

    iget-object v0, p1, LUt1;->u:Ljava/util/List;

    iput-object v0, p0, LSt1;->s:Ljava/util/List;

    iget v0, p0, LSt1;->d:I

    and-int/lit16 v0, v0, -0x4001

    iput v0, p0, LSt1;->d:I

    goto :goto_b

    :cond_25
    iget v0, p0, LSt1;->d:I

    const/16 v6, 0x4000

    and-int/2addr v0, v6

    if-eq v0, v6, :cond_26

    new-instance v0, Ljava/util/ArrayList;

    iget-object v7, p0, LSt1;->s:Ljava/util/List;

    invoke-direct {v0, v7}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v0, p0, LSt1;->s:Ljava/util/List;

    iget v0, p0, LSt1;->d:I

    or-int/2addr v0, v6

    iput v0, p0, LSt1;->d:I

    :cond_26
    iget-object v0, p0, LSt1;->s:Ljava/util/List;

    iget-object v6, p1, LUt1;->u:Ljava/util/List;

    invoke-interface {v0, v6}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_27
    :goto_b
    iget v0, p1, LUt1;->c:I

    and-int/lit8 v6, v0, 0x8

    if-ne v6, v1, :cond_28

    iget v1, p1, LUt1;->w:I

    iget v6, p0, LSt1;->d:I

    const v7, 0x8000

    or-int/2addr v6, v7

    iput v6, p0, LSt1;->d:I

    iput v1, p0, LSt1;->t:I

    :cond_28
    and-int/2addr v0, v2

    if-ne v0, v2, :cond_2a

    iget-object v0, p1, LUt1;->x:LCu1;

    iget v1, p0, LSt1;->d:I

    const/high16 v2, 0x10000

    and-int/2addr v1, v2

    if-ne v1, v2, :cond_29

    iget-object v1, p0, LSt1;->u:LCu1;

    sget-object v6, LCu1;->t:LCu1;

    if-eq v1, v6, :cond_29

    invoke-static {v1}, LCu1;->p(LCu1;)LBu1;

    move-result-object v1

    invoke-virtual {v1, v0}, LBu1;->g(LCu1;)LBu1;

    invoke-virtual {v1}, LBu1;->e()LCu1;

    move-result-object v0

    iput-object v0, p0, LSt1;->u:LCu1;

    goto :goto_c

    :cond_29
    iput-object v0, p0, LSt1;->u:LCu1;

    :goto_c
    iget v0, p0, LSt1;->d:I

    or-int/2addr v0, v2

    iput v0, p0, LSt1;->d:I

    :cond_2a
    iget v0, p1, LUt1;->c:I

    and-int/2addr v0, v3

    if-ne v0, v3, :cond_2b

    iget v0, p1, LUt1;->y:I

    iget v1, p0, LSt1;->d:I

    const/high16 v2, 0x20000

    or-int/2addr v1, v2

    iput v1, p0, LSt1;->d:I

    iput v0, p0, LSt1;->v:I

    :cond_2b
    iget-object v0, p1, LUt1;->z:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_2e

    iget-object v0, p0, LSt1;->w:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_2c

    iget-object v0, p1, LUt1;->z:Ljava/util/List;

    iput-object v0, p0, LSt1;->w:Ljava/util/List;

    iget v0, p0, LSt1;->d:I

    const v1, -0x40001

    and-int/2addr v0, v1

    iput v0, p0, LSt1;->d:I

    goto :goto_d

    :cond_2c
    iget v0, p0, LSt1;->d:I

    const/high16 v1, 0x40000

    and-int/2addr v0, v1

    if-eq v0, v1, :cond_2d

    new-instance v0, Ljava/util/ArrayList;

    iget-object v2, p0, LSt1;->w:Ljava/util/List;

    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v0, p0, LSt1;->w:Ljava/util/List;

    iget v0, p0, LSt1;->d:I

    or-int/2addr v0, v1

    iput v0, p0, LSt1;->d:I

    :cond_2d
    iget-object v0, p0, LSt1;->w:Ljava/util/List;

    iget-object v1, p1, LUt1;->z:Ljava/util/List;

    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_2e
    :goto_d
    iget-object v0, p1, LUt1;->B:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_31

    iget-object v0, p0, LSt1;->x:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_2f

    iget-object v0, p1, LUt1;->B:Ljava/util/List;

    iput-object v0, p0, LSt1;->x:Ljava/util/List;

    iget v0, p0, LSt1;->d:I

    const v1, -0x80001

    and-int/2addr v0, v1

    iput v0, p0, LSt1;->d:I

    goto :goto_e

    :cond_2f
    iget v0, p0, LSt1;->d:I

    const/high16 v1, 0x80000

    and-int/2addr v0, v1

    if-eq v0, v1, :cond_30

    new-instance v0, Ljava/util/ArrayList;

    iget-object v2, p0, LSt1;->x:Ljava/util/List;

    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v0, p0, LSt1;->x:Ljava/util/List;

    iget v0, p0, LSt1;->d:I

    or-int/2addr v0, v1

    iput v0, p0, LSt1;->d:I

    :cond_30
    iget-object v0, p0, LSt1;->x:Ljava/util/List;

    iget-object v1, p1, LUt1;->B:Ljava/util/List;

    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_31
    :goto_e
    iget-object v0, p1, LUt1;->C:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_34

    iget-object v0, p0, LSt1;->y:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_32

    iget-object v0, p1, LUt1;->C:Ljava/util/List;

    iput-object v0, p0, LSt1;->y:Ljava/util/List;

    iget v0, p0, LSt1;->d:I

    const v1, -0x100001

    and-int/2addr v0, v1

    iput v0, p0, LSt1;->d:I

    goto :goto_f

    :cond_32
    iget v0, p0, LSt1;->d:I

    const/high16 v1, 0x100000

    and-int/2addr v0, v1

    if-eq v0, v1, :cond_33

    new-instance v0, Ljava/util/ArrayList;

    iget-object v2, p0, LSt1;->y:Ljava/util/List;

    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v0, p0, LSt1;->y:Ljava/util/List;

    iget v0, p0, LSt1;->d:I

    or-int/2addr v0, v1

    iput v0, p0, LSt1;->d:I

    :cond_33
    iget-object v0, p0, LSt1;->y:Ljava/util/List;

    iget-object v1, p1, LUt1;->C:Ljava/util/List;

    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_34
    :goto_f
    iget-object v0, p1, LUt1;->E:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_37

    iget-object v0, p0, LSt1;->z:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_35

    iget-object v0, p1, LUt1;->E:Ljava/util/List;

    iput-object v0, p0, LSt1;->z:Ljava/util/List;

    iget v0, p0, LSt1;->d:I

    const v1, -0x200001

    and-int/2addr v0, v1

    iput v0, p0, LSt1;->d:I

    goto :goto_10

    :cond_35
    iget v0, p0, LSt1;->d:I

    const/high16 v1, 0x200000

    and-int/2addr v0, v1

    if-eq v0, v1, :cond_36

    new-instance v0, Ljava/util/ArrayList;

    iget-object v2, p0, LSt1;->z:Ljava/util/List;

    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v0, p0, LSt1;->z:Ljava/util/List;

    iget v0, p0, LSt1;->d:I

    or-int/2addr v0, v1

    iput v0, p0, LSt1;->d:I

    :cond_36
    iget-object v0, p0, LSt1;->z:Ljava/util/List;

    iget-object v1, p1, LUt1;->E:Ljava/util/List;

    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_37
    :goto_10
    iget v0, p1, LUt1;->c:I

    and-int/2addr v0, v4

    if-ne v0, v4, :cond_39

    iget-object v0, p1, LUt1;->F:LIu1;

    iget v1, p0, LSt1;->d:I

    const/high16 v2, 0x400000

    and-int/2addr v1, v2

    if-ne v1, v2, :cond_38

    iget-object v1, p0, LSt1;->A:LIu1;

    sget-object v3, LIu1;->g:LIu1;

    if-eq v1, v3, :cond_38

    invoke-static {v1}, LIu1;->g(LIu1;)LQt1;

    move-result-object v1

    invoke-virtual {v1, v0}, LQt1;->h(LIu1;)V

    invoke-virtual {v1}, LQt1;->e()LIu1;

    move-result-object v0

    iput-object v0, p0, LSt1;->A:LIu1;

    goto :goto_11

    :cond_38
    iput-object v0, p0, LSt1;->A:LIu1;

    :goto_11
    iget v0, p0, LSt1;->d:I

    or-int/2addr v0, v2

    iput v0, p0, LSt1;->d:I

    :cond_39
    iget-object v0, p1, LUt1;->G:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_3c

    iget-object v0, p0, LSt1;->B:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_3a

    iget-object v0, p1, LUt1;->G:Ljava/util/List;

    iput-object v0, p0, LSt1;->B:Ljava/util/List;

    iget v0, p0, LSt1;->d:I

    const v1, -0x800001

    and-int/2addr v0, v1

    iput v0, p0, LSt1;->d:I

    goto :goto_12

    :cond_3a
    iget v0, p0, LSt1;->d:I

    const/high16 v1, 0x800000

    and-int/2addr v0, v1

    if-eq v0, v1, :cond_3b

    new-instance v0, Ljava/util/ArrayList;

    iget-object v2, p0, LSt1;->B:Ljava/util/List;

    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v0, p0, LSt1;->B:Ljava/util/List;

    iget v0, p0, LSt1;->d:I

    or-int/2addr v0, v1

    iput v0, p0, LSt1;->d:I

    :cond_3b
    iget-object v0, p0, LSt1;->B:Ljava/util/List;

    iget-object v1, p1, LUt1;->G:Ljava/util/List;

    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_3c
    :goto_12
    iget v0, p1, LUt1;->c:I

    and-int/2addr v0, v5

    if-ne v0, v5, :cond_3e

    iget-object v0, p1, LUt1;->H:LPu1;

    iget v1, p0, LSt1;->d:I

    const/high16 v2, 0x1000000

    and-int/2addr v1, v2

    if-ne v1, v2, :cond_3d

    iget-object v1, p0, LSt1;->C:LPu1;

    sget-object v3, LPu1;->e:LPu1;

    if-eq v1, v3, :cond_3d

    new-instance v3, LYt1;

    const/4 v4, 0x2

    invoke-direct {v3, v4}, LYt1;-><init>(I)V

    sget-object v4, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object v4, v3, LYt1;->d:Ljava/util/List;

    invoke-virtual {v3, v1}, LYt1;->k(LPu1;)V

    invoke-virtual {v3, v0}, LYt1;->k(LPu1;)V

    invoke-virtual {v3}, LYt1;->g()LPu1;

    move-result-object v0

    iput-object v0, p0, LSt1;->C:LPu1;

    goto :goto_13

    :cond_3d
    iput-object v0, p0, LSt1;->C:LPu1;

    :goto_13
    iget v0, p0, LSt1;->d:I

    or-int/2addr v0, v2

    iput v0, p0, LSt1;->d:I

    :cond_3e
    iget-object v0, p1, LUt1;->I:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_41

    iget-object v0, p0, LSt1;->D:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_3f

    iget-object v0, p1, LUt1;->I:Ljava/util/List;

    iput-object v0, p0, LSt1;->D:Ljava/util/List;

    iget v0, p0, LSt1;->d:I

    const v1, -0x2000001

    and-int/2addr v0, v1

    iput v0, p0, LSt1;->d:I

    goto :goto_14

    :cond_3f
    iget v0, p0, LSt1;->d:I

    const/high16 v1, 0x2000000

    and-int/2addr v0, v1

    if-eq v0, v1, :cond_40

    new-instance v0, Ljava/util/ArrayList;

    iget-object v2, p0, LSt1;->D:Ljava/util/List;

    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v0, p0, LSt1;->D:Ljava/util/List;

    iget v0, p0, LSt1;->d:I

    or-int/2addr v0, v1

    iput v0, p0, LSt1;->d:I

    :cond_40
    iget-object v0, p0, LSt1;->D:Ljava/util/List;

    iget-object v1, p1, LUt1;->I:Ljava/util/List;

    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_41
    :goto_14
    invoke-virtual {p0, p1}, LNf0;->d(LOf0;)V

    iget-object v0, p0, LIf0;->a:Lvs;

    iget-object p1, p1, LUt1;->b:Lvs;

    invoke-virtual {v0, p1}, Lvs;->b(Lvs;)Lvs;

    move-result-object p1

    iput-object p1, p0, LIf0;->a:Lvs;

    return-void
.end method
