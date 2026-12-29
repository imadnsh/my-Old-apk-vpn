.class public final LLu1;
.super LIf0;
.source "SourceFile"

# interfaces
.implements La01;


# instance fields
.field public b:I

.field public c:I

.field public d:I

.field public e:LMu1;

.field public f:I

.field public g:I

.field public h:LNu1;


# direct methods
.method public static e()LLu1;
    .locals 2

    new-instance v0, LLu1;

    invoke-direct {v0}, LIf0;-><init>()V

    sget-object v1, LMu1;->c:LMu1;

    iput-object v1, v0, LLu1;->e:LMu1;

    sget-object v1, LNu1;->b:LNu1;

    iput-object v1, v0, LLu1;->h:LNu1;

    return-object v0
.end method


# virtual methods
.method public final a()LD1;
    .locals 1

    invoke-virtual {p0}, LLu1;->d()LOu1;

    move-result-object v0

    invoke-virtual {v0}, LOu1;->isInitialized()Z

    return-object v0
.end method

.method public final b(Lez;LX40;)LIf0;
    .locals 1

    const/4 p2, 0x0

    :try_start_0
    sget-object v0, LOu1;->l:LtD0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, LOu1;

    invoke-direct {v0, p1}, LOu1;-><init>(Lez;)V
    :try_end_0
    .catch Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {p0, v0}, LLu1;->f(LOu1;)V

    return-object p0

    :catchall_0
    move-exception p1

    goto :goto_0

    :catch_0
    move-exception p1

    :try_start_1
    iget-object v0, p1, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;->a:LD1;

    check-cast v0, LOu1;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :try_start_2
    throw p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    :catchall_1
    move-exception p1

    move-object p2, v0

    :goto_0
    if-eqz p2, :cond_0

    invoke-virtual {p0, p2}, LLu1;->f(LOu1;)V

    :cond_0
    throw p1
.end method

.method public final bridge synthetic c(LUf0;)LIf0;
    .locals 0

    check-cast p1, LOu1;

    invoke-virtual {p0, p1}, LLu1;->f(LOu1;)V

    return-object p0
.end method

.method public final clone()Ljava/lang/Object;
    .locals 2

    invoke-static {}, LLu1;->e()LLu1;

    move-result-object v0

    invoke-virtual {p0}, LLu1;->d()LOu1;

    move-result-object v1

    invoke-virtual {v0, v1}, LLu1;->f(LOu1;)V

    return-object v0
.end method

.method public final d()LOu1;
    .locals 5

    new-instance v0, LOu1;

    invoke-direct {v0, p0}, LOu1;-><init>(LLu1;)V

    iget v1, p0, LLu1;->b:I

    and-int/lit8 v2, v1, 0x1

    const/4 v3, 0x1

    if-ne v2, v3, :cond_0

    goto :goto_0

    :cond_0
    const/4 v3, 0x0

    :goto_0
    iget v2, p0, LLu1;->c:I

    iput v2, v0, LOu1;->c:I

    and-int/lit8 v2, v1, 0x2

    const/4 v4, 0x2

    if-ne v2, v4, :cond_1

    or-int/lit8 v3, v3, 0x2

    :cond_1
    iget v2, p0, LLu1;->d:I

    iput v2, v0, LOu1;->d:I

    and-int/lit8 v2, v1, 0x4

    const/4 v4, 0x4

    if-ne v2, v4, :cond_2

    or-int/lit8 v3, v3, 0x4

    :cond_2
    iget-object v2, p0, LLu1;->e:LMu1;

    iput-object v2, v0, LOu1;->e:LMu1;

    and-int/lit8 v2, v1, 0x8

    const/16 v4, 0x8

    if-ne v2, v4, :cond_3

    or-int/lit8 v3, v3, 0x8

    :cond_3
    iget v2, p0, LLu1;->f:I

    iput v2, v0, LOu1;->f:I

    and-int/lit8 v2, v1, 0x10

    const/16 v4, 0x10

    if-ne v2, v4, :cond_4

    or-int/lit8 v3, v3, 0x10

    :cond_4
    iget v2, p0, LLu1;->g:I

    iput v2, v0, LOu1;->g:I

    const/16 v2, 0x20

    and-int/2addr v1, v2

    if-ne v1, v2, :cond_5

    or-int/lit8 v3, v3, 0x20

    :cond_5
    iget-object v1, p0, LLu1;->h:LNu1;

    iput-object v1, v0, LOu1;->h:LNu1;

    iput v3, v0, LOu1;->b:I

    return-object v0
.end method

.method public final f(LOu1;)V
    .locals 4

    sget-object v0, LOu1;->k:LOu1;

    if-ne p1, v0, :cond_0

    return-void

    :cond_0
    iget v0, p1, LOu1;->b:I

    and-int/lit8 v1, v0, 0x1

    const/4 v2, 0x1

    if-ne v1, v2, :cond_1

    iget v1, p1, LOu1;->c:I

    iget v3, p0, LLu1;->b:I

    or-int/2addr v2, v3

    iput v2, p0, LLu1;->b:I

    iput v1, p0, LLu1;->c:I

    :cond_1
    and-int/lit8 v1, v0, 0x2

    const/4 v2, 0x2

    if-ne v1, v2, :cond_2

    iget v1, p1, LOu1;->d:I

    iget v3, p0, LLu1;->b:I

    or-int/2addr v2, v3

    iput v2, p0, LLu1;->b:I

    iput v1, p0, LLu1;->d:I

    :cond_2
    const/4 v1, 0x4

    and-int/2addr v0, v1

    if-ne v0, v1, :cond_3

    iget-object v0, p1, LOu1;->e:LMu1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v2, p0, LLu1;->b:I

    or-int/2addr v1, v2

    iput v1, p0, LLu1;->b:I

    iput-object v0, p0, LLu1;->e:LMu1;

    :cond_3
    iget v0, p1, LOu1;->b:I

    and-int/lit8 v1, v0, 0x8

    const/16 v2, 0x8

    if-ne v1, v2, :cond_4

    iget v1, p1, LOu1;->f:I

    iget v3, p0, LLu1;->b:I

    or-int/2addr v2, v3

    iput v2, p0, LLu1;->b:I

    iput v1, p0, LLu1;->f:I

    :cond_4
    and-int/lit8 v1, v0, 0x10

    const/16 v2, 0x10

    if-ne v1, v2, :cond_5

    iget v1, p1, LOu1;->g:I

    iget v3, p0, LLu1;->b:I

    or-int/2addr v2, v3

    iput v2, p0, LLu1;->b:I

    iput v1, p0, LLu1;->g:I

    :cond_5
    const/16 v1, 0x20

    and-int/2addr v0, v1

    if-ne v0, v1, :cond_6

    iget-object v0, p1, LOu1;->h:LNu1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v2, p0, LLu1;->b:I

    or-int/2addr v1, v2

    iput v1, p0, LLu1;->b:I

    iput-object v0, p0, LLu1;->h:LNu1;

    :cond_6
    iget-object v0, p0, LIf0;->a:Lvs;

    iget-object p1, p1, LOu1;->a:Lvs;

    invoke-virtual {v0, p1}, Lvs;->b(Lvs;)Lvs;

    move-result-object p1

    iput-object p1, p0, LIf0;->a:Lvs;

    return-void
.end method
