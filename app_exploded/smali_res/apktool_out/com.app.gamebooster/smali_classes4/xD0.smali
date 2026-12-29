.class public final LxD0;
.super LIf0;
.source "SourceFile"

# interfaces
.implements La01;


# instance fields
.field public b:I

.field public c:LvD0;

.field public d:LwD0;

.field public e:LwD0;

.field public f:LwD0;

.field public g:LwD0;


# direct methods
.method public static e()LxD0;
    .locals 2

    new-instance v0, LxD0;

    invoke-direct {v0}, LIf0;-><init>()V

    sget-object v1, LvD0;->g:LvD0;

    iput-object v1, v0, LxD0;->c:LvD0;

    sget-object v1, LwD0;->g:LwD0;

    iput-object v1, v0, LxD0;->d:LwD0;

    iput-object v1, v0, LxD0;->e:LwD0;

    iput-object v1, v0, LxD0;->f:LwD0;

    iput-object v1, v0, LxD0;->g:LwD0;

    return-object v0
.end method


# virtual methods
.method public final a()LD1;
    .locals 1

    invoke-virtual {p0}, LxD0;->d()LyD0;

    move-result-object v0

    invoke-virtual {v0}, LyD0;->isInitialized()Z

    return-object v0
.end method

.method public final b(Lez;LX40;)LIf0;
    .locals 2

    const/4 v0, 0x0

    :try_start_0
    sget-object v1, LyD0;->k:LtD0;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, LyD0;

    invoke-direct {v1, p1, p2}, LyD0;-><init>(Lez;LX40;)V
    :try_end_0
    .catch Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {p0, v1}, LxD0;->f(LyD0;)V

    return-object p0

    :catchall_0
    move-exception p1

    goto :goto_0

    :catch_0
    move-exception p1

    :try_start_1
    iget-object p2, p1, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;->a:LD1;

    check-cast p2, LyD0;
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

    invoke-virtual {p0, v0}, LxD0;->f(LyD0;)V

    :cond_0
    throw p1
.end method

.method public final bridge synthetic c(LUf0;)LIf0;
    .locals 0

    check-cast p1, LyD0;

    invoke-virtual {p0, p1}, LxD0;->f(LyD0;)V

    return-object p0
.end method

.method public final clone()Ljava/lang/Object;
    .locals 2

    invoke-static {}, LxD0;->e()LxD0;

    move-result-object v0

    invoke-virtual {p0}, LxD0;->d()LyD0;

    move-result-object v1

    invoke-virtual {v0, v1}, LxD0;->f(LyD0;)V

    return-object v0
.end method

.method public final d()LyD0;
    .locals 5

    new-instance v0, LyD0;

    invoke-direct {v0, p0}, LyD0;-><init>(LxD0;)V

    iget v1, p0, LxD0;->b:I

    and-int/lit8 v2, v1, 0x1

    const/4 v3, 0x1

    if-ne v2, v3, :cond_0

    goto :goto_0

    :cond_0
    const/4 v3, 0x0

    :goto_0
    iget-object v2, p0, LxD0;->c:LvD0;

    iput-object v2, v0, LyD0;->c:LvD0;

    and-int/lit8 v2, v1, 0x2

    const/4 v4, 0x2

    if-ne v2, v4, :cond_1

    or-int/lit8 v3, v3, 0x2

    :cond_1
    iget-object v2, p0, LxD0;->d:LwD0;

    iput-object v2, v0, LyD0;->d:LwD0;

    and-int/lit8 v2, v1, 0x4

    const/4 v4, 0x4

    if-ne v2, v4, :cond_2

    or-int/lit8 v3, v3, 0x4

    :cond_2
    iget-object v2, p0, LxD0;->e:LwD0;

    iput-object v2, v0, LyD0;->e:LwD0;

    and-int/lit8 v2, v1, 0x8

    const/16 v4, 0x8

    if-ne v2, v4, :cond_3

    or-int/lit8 v3, v3, 0x8

    :cond_3
    iget-object v2, p0, LxD0;->f:LwD0;

    iput-object v2, v0, LyD0;->f:LwD0;

    const/16 v2, 0x10

    and-int/2addr v1, v2

    if-ne v1, v2, :cond_4

    or-int/lit8 v3, v3, 0x10

    :cond_4
    iget-object v1, p0, LxD0;->g:LwD0;

    iput-object v1, v0, LyD0;->g:LwD0;

    iput v3, v0, LyD0;->b:I

    return-object v0
.end method

.method public final f(LyD0;)V
    .locals 5

    sget-object v0, LyD0;->j:LyD0;

    if-ne p1, v0, :cond_0

    return-void

    :cond_0
    iget v0, p1, LyD0;->b:I

    const/4 v1, 0x1

    and-int/2addr v0, v1

    if-ne v0, v1, :cond_2

    iget-object v0, p1, LyD0;->c:LvD0;

    iget v2, p0, LxD0;->b:I

    and-int/2addr v2, v1

    if-ne v2, v1, :cond_1

    iget-object v2, p0, LxD0;->c:LvD0;

    sget-object v3, LvD0;->g:LvD0;

    if-eq v2, v3, :cond_1

    new-instance v3, LuD0;

    const/4 v4, 0x0

    invoke-direct {v3, v4}, LuD0;-><init>(I)V

    invoke-virtual {v3, v2}, LuD0;->f(LvD0;)V

    invoke-virtual {v3, v0}, LuD0;->f(LvD0;)V

    invoke-virtual {v3}, LuD0;->d()LvD0;

    move-result-object v0

    iput-object v0, p0, LxD0;->c:LvD0;

    goto :goto_0

    :cond_1
    iput-object v0, p0, LxD0;->c:LvD0;

    :goto_0
    iget v0, p0, LxD0;->b:I

    or-int/2addr v0, v1

    iput v0, p0, LxD0;->b:I

    :cond_2
    iget v0, p1, LyD0;->b:I

    const/4 v1, 0x2

    and-int/2addr v0, v1

    if-ne v0, v1, :cond_4

    iget-object v0, p1, LyD0;->d:LwD0;

    iget v2, p0, LxD0;->b:I

    and-int/2addr v2, v1

    if-ne v2, v1, :cond_3

    iget-object v2, p0, LxD0;->d:LwD0;

    sget-object v3, LwD0;->g:LwD0;

    if-eq v2, v3, :cond_3

    invoke-static {v2}, LwD0;->g(LwD0;)LuD0;

    move-result-object v2

    invoke-virtual {v2, v0}, LuD0;->g(LwD0;)V

    invoke-virtual {v2}, LuD0;->e()LwD0;

    move-result-object v0

    iput-object v0, p0, LxD0;->d:LwD0;

    goto :goto_1

    :cond_3
    iput-object v0, p0, LxD0;->d:LwD0;

    :goto_1
    iget v0, p0, LxD0;->b:I

    or-int/2addr v0, v1

    iput v0, p0, LxD0;->b:I

    :cond_4
    invoke-virtual {p1}, LyD0;->g()Z

    move-result v0

    if-eqz v0, :cond_6

    iget-object v0, p1, LyD0;->e:LwD0;

    iget v1, p0, LxD0;->b:I

    const/4 v2, 0x4

    and-int/2addr v1, v2

    if-ne v1, v2, :cond_5

    iget-object v1, p0, LxD0;->e:LwD0;

    sget-object v3, LwD0;->g:LwD0;

    if-eq v1, v3, :cond_5

    invoke-static {v1}, LwD0;->g(LwD0;)LuD0;

    move-result-object v1

    invoke-virtual {v1, v0}, LuD0;->g(LwD0;)V

    invoke-virtual {v1}, LuD0;->e()LwD0;

    move-result-object v0

    iput-object v0, p0, LxD0;->e:LwD0;

    goto :goto_2

    :cond_5
    iput-object v0, p0, LxD0;->e:LwD0;

    :goto_2
    iget v0, p0, LxD0;->b:I

    or-int/2addr v0, v2

    iput v0, p0, LxD0;->b:I

    :cond_6
    iget v0, p1, LyD0;->b:I

    const/16 v1, 0x8

    and-int/2addr v0, v1

    if-ne v0, v1, :cond_8

    iget-object v0, p1, LyD0;->f:LwD0;

    iget v2, p0, LxD0;->b:I

    and-int/2addr v2, v1

    if-ne v2, v1, :cond_7

    iget-object v2, p0, LxD0;->f:LwD0;

    sget-object v3, LwD0;->g:LwD0;

    if-eq v2, v3, :cond_7

    invoke-static {v2}, LwD0;->g(LwD0;)LuD0;

    move-result-object v2

    invoke-virtual {v2, v0}, LuD0;->g(LwD0;)V

    invoke-virtual {v2}, LuD0;->e()LwD0;

    move-result-object v0

    iput-object v0, p0, LxD0;->f:LwD0;

    goto :goto_3

    :cond_7
    iput-object v0, p0, LxD0;->f:LwD0;

    :goto_3
    iget v0, p0, LxD0;->b:I

    or-int/2addr v0, v1

    iput v0, p0, LxD0;->b:I

    :cond_8
    iget v0, p1, LyD0;->b:I

    const/16 v1, 0x10

    and-int/2addr v0, v1

    if-ne v0, v1, :cond_a

    iget-object v0, p1, LyD0;->g:LwD0;

    iget v2, p0, LxD0;->b:I

    and-int/2addr v2, v1

    if-ne v2, v1, :cond_9

    iget-object v2, p0, LxD0;->g:LwD0;

    sget-object v3, LwD0;->g:LwD0;

    if-eq v2, v3, :cond_9

    invoke-static {v2}, LwD0;->g(LwD0;)LuD0;

    move-result-object v2

    invoke-virtual {v2, v0}, LuD0;->g(LwD0;)V

    invoke-virtual {v2}, LuD0;->e()LwD0;

    move-result-object v0

    iput-object v0, p0, LxD0;->g:LwD0;

    goto :goto_4

    :cond_9
    iput-object v0, p0, LxD0;->g:LwD0;

    :goto_4
    iget v0, p0, LxD0;->b:I

    or-int/2addr v0, v1

    iput v0, p0, LxD0;->b:I

    :cond_a
    iget-object v0, p0, LIf0;->a:Lvs;

    iget-object p1, p1, LyD0;->a:Lvs;

    invoke-virtual {v0, p1}, Lvs;->b(Lvs;)Lvs;

    move-result-object p1

    iput-object p1, p0, LIf0;->a:Lvs;

    return-void
.end method
