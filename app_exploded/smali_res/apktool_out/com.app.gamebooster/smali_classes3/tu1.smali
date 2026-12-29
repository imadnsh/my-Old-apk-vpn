.class public final Ltu1;
.super LIf0;
.source "SourceFile"

# interfaces
.implements La01;


# instance fields
.field public b:I

.field public c:I

.field public d:I

.field public e:Luu1;


# direct methods
.method public static e()Ltu1;
    .locals 2

    new-instance v0, Ltu1;

    invoke-direct {v0}, LIf0;-><init>()V

    const/4 v1, -0x1

    iput v1, v0, Ltu1;->c:I

    sget-object v1, Luu1;->c:Luu1;

    iput-object v1, v0, Ltu1;->e:Luu1;

    return-object v0
.end method


# virtual methods
.method public final a()LD1;
    .locals 2

    invoke-virtual {p0}, Ltu1;->d()Lvu1;

    move-result-object v0

    invoke-virtual {v0}, Lvu1;->isInitialized()Z

    move-result v1

    if-eqz v1, :cond_0

    return-object v0

    :cond_0
    new-instance v0, Lkotlin/reflect/jvm/internal/impl/protobuf/UninitializedMessageException;

    invoke-direct {v0}, Lkotlin/reflect/jvm/internal/impl/protobuf/UninitializedMessageException;-><init>()V

    throw v0
.end method

.method public final b(Lez;LX40;)LIf0;
    .locals 1

    const/4 p2, 0x0

    :try_start_0
    sget-object v0, Lvu1;->i:LtD0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, Lvu1;

    invoke-direct {v0, p1}, Lvu1;-><init>(Lez;)V
    :try_end_0
    .catch Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {p0, v0}, Ltu1;->f(Lvu1;)V

    return-object p0

    :catchall_0
    move-exception p1

    goto :goto_0

    :catch_0
    move-exception p1

    :try_start_1
    iget-object v0, p1, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;->a:LD1;

    check-cast v0, Lvu1;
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

    invoke-virtual {p0, p2}, Ltu1;->f(Lvu1;)V

    :cond_0
    throw p1
.end method

.method public final bridge synthetic c(LUf0;)LIf0;
    .locals 0

    check-cast p1, Lvu1;

    invoke-virtual {p0, p1}, Ltu1;->f(Lvu1;)V

    return-object p0
.end method

.method public final clone()Ljava/lang/Object;
    .locals 2

    invoke-static {}, Ltu1;->e()Ltu1;

    move-result-object v0

    invoke-virtual {p0}, Ltu1;->d()Lvu1;

    move-result-object v1

    invoke-virtual {v0, v1}, Ltu1;->f(Lvu1;)V

    return-object v0
.end method

.method public final d()Lvu1;
    .locals 5

    new-instance v0, Lvu1;

    invoke-direct {v0, p0}, Lvu1;-><init>(Ltu1;)V

    iget v1, p0, Ltu1;->b:I

    and-int/lit8 v2, v1, 0x1

    const/4 v3, 0x1

    if-ne v2, v3, :cond_0

    goto :goto_0

    :cond_0
    const/4 v3, 0x0

    :goto_0
    iget v2, p0, Ltu1;->c:I

    iput v2, v0, Lvu1;->c:I

    and-int/lit8 v2, v1, 0x2

    const/4 v4, 0x2

    if-ne v2, v4, :cond_1

    or-int/lit8 v3, v3, 0x2

    :cond_1
    iget v2, p0, Ltu1;->d:I

    iput v2, v0, Lvu1;->d:I

    const/4 v2, 0x4

    and-int/2addr v1, v2

    if-ne v1, v2, :cond_2

    or-int/lit8 v3, v3, 0x4

    :cond_2
    iget-object v1, p0, Ltu1;->e:Luu1;

    iput-object v1, v0, Lvu1;->e:Luu1;

    iput v3, v0, Lvu1;->b:I

    return-object v0
.end method

.method public final f(Lvu1;)V
    .locals 4

    sget-object v0, Lvu1;->h:Lvu1;

    if-ne p1, v0, :cond_0

    return-void

    :cond_0
    iget v0, p1, Lvu1;->b:I

    and-int/lit8 v1, v0, 0x1

    const/4 v2, 0x1

    if-ne v1, v2, :cond_1

    iget v1, p1, Lvu1;->c:I

    iget v3, p0, Ltu1;->b:I

    or-int/2addr v2, v3

    iput v2, p0, Ltu1;->b:I

    iput v1, p0, Ltu1;->c:I

    :cond_1
    and-int/lit8 v1, v0, 0x2

    const/4 v2, 0x2

    if-ne v1, v2, :cond_2

    iget v1, p1, Lvu1;->d:I

    iget v3, p0, Ltu1;->b:I

    or-int/2addr v2, v3

    iput v2, p0, Ltu1;->b:I

    iput v1, p0, Ltu1;->d:I

    :cond_2
    const/4 v1, 0x4

    and-int/2addr v0, v1

    if-ne v0, v1, :cond_3

    iget-object v0, p1, Lvu1;->e:Luu1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v2, p0, Ltu1;->b:I

    or-int/2addr v1, v2

    iput v1, p0, Ltu1;->b:I

    iput-object v0, p0, Ltu1;->e:Luu1;

    :cond_3
    iget-object v0, p0, LIf0;->a:Lvs;

    iget-object p1, p1, Lvu1;->a:Lvs;

    invoke-virtual {v0, p1}, Lvs;->b(Lvs;)Lvs;

    move-result-object p1

    iput-object p1, p0, LIf0;->a:Lvs;

    return-void
.end method
