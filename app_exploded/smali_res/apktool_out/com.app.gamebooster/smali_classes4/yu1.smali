.class public final Lyu1;
.super LIf0;
.source "SourceFile"

# interfaces
.implements La01;


# instance fields
.field public b:I

.field public c:Lzu1;

.field public d:LCu1;

.field public e:I


# direct methods
.method public static e()Lyu1;
    .locals 2

    new-instance v0, Lyu1;

    invoke-direct {v0}, LIf0;-><init>()V

    sget-object v1, Lzu1;->d:Lzu1;

    iput-object v1, v0, Lyu1;->c:Lzu1;

    sget-object v1, LCu1;->t:LCu1;

    iput-object v1, v0, Lyu1;->d:LCu1;

    return-object v0
.end method


# virtual methods
.method public final a()LD1;
    .locals 2

    invoke-virtual {p0}, Lyu1;->d()LAu1;

    move-result-object v0

    invoke-virtual {v0}, LAu1;->isInitialized()Z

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
    sget-object v1, LAu1;->i:LtD0;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, LAu1;

    invoke-direct {v1, p1, p2}, LAu1;-><init>(Lez;LX40;)V
    :try_end_0
    .catch Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {p0, v1}, Lyu1;->f(LAu1;)V

    return-object p0

    :catchall_0
    move-exception p1

    goto :goto_0

    :catch_0
    move-exception p1

    :try_start_1
    iget-object p2, p1, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;->a:LD1;

    check-cast p2, LAu1;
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

    invoke-virtual {p0, v0}, Lyu1;->f(LAu1;)V

    :cond_0
    throw p1
.end method

.method public final bridge synthetic c(LUf0;)LIf0;
    .locals 0

    check-cast p1, LAu1;

    invoke-virtual {p0, p1}, Lyu1;->f(LAu1;)V

    return-object p0
.end method

.method public final clone()Ljava/lang/Object;
    .locals 2

    invoke-static {}, Lyu1;->e()Lyu1;

    move-result-object v0

    invoke-virtual {p0}, Lyu1;->d()LAu1;

    move-result-object v1

    invoke-virtual {v0, v1}, Lyu1;->f(LAu1;)V

    return-object v0
.end method

.method public final d()LAu1;
    .locals 5

    new-instance v0, LAu1;

    invoke-direct {v0, p0}, LAu1;-><init>(Lyu1;)V

    iget v1, p0, Lyu1;->b:I

    and-int/lit8 v2, v1, 0x1

    const/4 v3, 0x1

    if-ne v2, v3, :cond_0

    goto :goto_0

    :cond_0
    const/4 v3, 0x0

    :goto_0
    iget-object v2, p0, Lyu1;->c:Lzu1;

    iput-object v2, v0, LAu1;->c:Lzu1;

    and-int/lit8 v2, v1, 0x2

    const/4 v4, 0x2

    if-ne v2, v4, :cond_1

    or-int/lit8 v3, v3, 0x2

    :cond_1
    iget-object v2, p0, Lyu1;->d:LCu1;

    iput-object v2, v0, LAu1;->d:LCu1;

    const/4 v2, 0x4

    and-int/2addr v1, v2

    if-ne v1, v2, :cond_2

    or-int/lit8 v3, v3, 0x4

    :cond_2
    iget v1, p0, Lyu1;->e:I

    iput v1, v0, LAu1;->e:I

    iput v3, v0, LAu1;->b:I

    return-object v0
.end method

.method public final f(LAu1;)V
    .locals 4

    sget-object v0, LAu1;->h:LAu1;

    if-ne p1, v0, :cond_0

    return-void

    :cond_0
    iget v0, p1, LAu1;->b:I

    const/4 v1, 0x1

    and-int/2addr v0, v1

    if-ne v0, v1, :cond_1

    iget-object v0, p1, LAu1;->c:Lzu1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v2, p0, Lyu1;->b:I

    or-int/2addr v1, v2

    iput v1, p0, Lyu1;->b:I

    iput-object v0, p0, Lyu1;->c:Lzu1;

    :cond_1
    iget v0, p1, LAu1;->b:I

    const/4 v1, 0x2

    and-int/2addr v0, v1

    if-ne v0, v1, :cond_3

    iget-object v0, p1, LAu1;->d:LCu1;

    iget v2, p0, Lyu1;->b:I

    and-int/2addr v2, v1

    if-ne v2, v1, :cond_2

    iget-object v2, p0, Lyu1;->d:LCu1;

    sget-object v3, LCu1;->t:LCu1;

    if-eq v2, v3, :cond_2

    invoke-static {v2}, LCu1;->p(LCu1;)LBu1;

    move-result-object v2

    invoke-virtual {v2, v0}, LBu1;->g(LCu1;)LBu1;

    invoke-virtual {v2}, LBu1;->e()LCu1;

    move-result-object v0

    iput-object v0, p0, Lyu1;->d:LCu1;

    goto :goto_0

    :cond_2
    iput-object v0, p0, Lyu1;->d:LCu1;

    :goto_0
    iget v0, p0, Lyu1;->b:I

    or-int/2addr v0, v1

    iput v0, p0, Lyu1;->b:I

    :cond_3
    iget v0, p1, LAu1;->b:I

    const/4 v1, 0x4

    and-int/2addr v0, v1

    if-ne v0, v1, :cond_4

    iget v0, p1, LAu1;->e:I

    iget v2, p0, Lyu1;->b:I

    or-int/2addr v1, v2

    iput v1, p0, Lyu1;->b:I

    iput v0, p0, Lyu1;->e:I

    :cond_4
    iget-object v0, p0, LIf0;->a:Lvs;

    iget-object p1, p1, LAu1;->a:Lvs;

    invoke-virtual {v0, p1}, Lvs;->b(Lvs;)Lvs;

    move-result-object p1

    iput-object p1, p0, LIf0;->a:Lvs;

    return-void
.end method
