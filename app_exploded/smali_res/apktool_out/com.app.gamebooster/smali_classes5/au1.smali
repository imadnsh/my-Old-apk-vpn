.class public final Lau1;
.super LIf0;
.source "SourceFile"

# interfaces
.implements La01;


# instance fields
.field public b:I

.field public c:Lbu1;

.field public d:Ljava/util/List;

.field public e:Liu1;

.field public f:Lcu1;


# direct methods
.method public static e()Lau1;
    .locals 2

    new-instance v0, Lau1;

    invoke-direct {v0}, LIf0;-><init>()V

    sget-object v1, Lbu1;->b:Lbu1;

    iput-object v1, v0, Lau1;->c:Lbu1;

    sget-object v1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object v1, v0, Lau1;->d:Ljava/util/List;

    sget-object v1, Liu1;->l:Liu1;

    iput-object v1, v0, Lau1;->e:Liu1;

    sget-object v1, Lcu1;->b:Lcu1;

    iput-object v1, v0, Lau1;->f:Lcu1;

    return-object v0
.end method


# virtual methods
.method public final a()LD1;
    .locals 2

    invoke-virtual {p0}, Lau1;->d()Ldu1;

    move-result-object v0

    invoke-virtual {v0}, Ldu1;->isInitialized()Z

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
    sget-object v1, Ldu1;->j:LtD0;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, Ldu1;

    invoke-direct {v1, p1, p2}, Ldu1;-><init>(Lez;LX40;)V
    :try_end_0
    .catch Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {p0, v1}, Lau1;->f(Ldu1;)V

    return-object p0

    :catchall_0
    move-exception p1

    goto :goto_0

    :catch_0
    move-exception p1

    :try_start_1
    iget-object p2, p1, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;->a:LD1;

    check-cast p2, Ldu1;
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

    invoke-virtual {p0, v0}, Lau1;->f(Ldu1;)V

    :cond_0
    throw p1
.end method

.method public final bridge synthetic c(LUf0;)LIf0;
    .locals 0

    check-cast p1, Ldu1;

    invoke-virtual {p0, p1}, Lau1;->f(Ldu1;)V

    return-object p0
.end method

.method public final clone()Ljava/lang/Object;
    .locals 2

    invoke-static {}, Lau1;->e()Lau1;

    move-result-object v0

    invoke-virtual {p0}, Lau1;->d()Ldu1;

    move-result-object v1

    invoke-virtual {v0, v1}, Lau1;->f(Ldu1;)V

    return-object v0
.end method

.method public final d()Ldu1;
    .locals 5

    new-instance v0, Ldu1;

    invoke-direct {v0, p0}, Ldu1;-><init>(Lau1;)V

    iget v1, p0, Lau1;->b:I

    and-int/lit8 v2, v1, 0x1

    const/4 v3, 0x1

    if-ne v2, v3, :cond_0

    goto :goto_0

    :cond_0
    const/4 v3, 0x0

    :goto_0
    iget-object v2, p0, Lau1;->c:Lbu1;

    iput-object v2, v0, Ldu1;->c:Lbu1;

    and-int/lit8 v2, v1, 0x2

    const/4 v4, 0x2

    if-ne v2, v4, :cond_1

    iget-object v2, p0, Lau1;->d:Ljava/util/List;

    invoke-static {v2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v2

    iput-object v2, p0, Lau1;->d:Ljava/util/List;

    iget v2, p0, Lau1;->b:I

    and-int/lit8 v2, v2, -0x3

    iput v2, p0, Lau1;->b:I

    :cond_1
    iget-object v2, p0, Lau1;->d:Ljava/util/List;

    iput-object v2, v0, Ldu1;->d:Ljava/util/List;

    and-int/lit8 v2, v1, 0x4

    const/4 v4, 0x4

    if-ne v2, v4, :cond_2

    or-int/lit8 v3, v3, 0x2

    :cond_2
    iget-object v2, p0, Lau1;->e:Liu1;

    iput-object v2, v0, Ldu1;->e:Liu1;

    const/16 v2, 0x8

    and-int/2addr v1, v2

    if-ne v1, v2, :cond_3

    or-int/lit8 v3, v3, 0x4

    :cond_3
    iget-object v1, p0, Lau1;->f:Lcu1;

    iput-object v1, v0, Ldu1;->f:Lcu1;

    iput v3, v0, Ldu1;->b:I

    return-object v0
.end method

.method public final f(Ldu1;)V
    .locals 4

    sget-object v0, Ldu1;->i:Ldu1;

    if-ne p1, v0, :cond_0

    return-void

    :cond_0
    iget v0, p1, Ldu1;->b:I

    const/4 v1, 0x1

    and-int/2addr v0, v1

    if-ne v0, v1, :cond_1

    iget-object v0, p1, Ldu1;->c:Lbu1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v2, p0, Lau1;->b:I

    or-int/2addr v1, v2

    iput v1, p0, Lau1;->b:I

    iput-object v0, p0, Lau1;->c:Lbu1;

    :cond_1
    iget-object v0, p1, Ldu1;->d:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    const/4 v1, 0x2

    if-nez v0, :cond_4

    iget-object v0, p0, Lau1;->d:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p1, Ldu1;->d:Ljava/util/List;

    iput-object v0, p0, Lau1;->d:Ljava/util/List;

    iget v0, p0, Lau1;->b:I

    and-int/lit8 v0, v0, -0x3

    iput v0, p0, Lau1;->b:I

    goto :goto_0

    :cond_2
    iget v0, p0, Lau1;->b:I

    and-int/2addr v0, v1

    if-eq v0, v1, :cond_3

    new-instance v0, Ljava/util/ArrayList;

    iget-object v2, p0, Lau1;->d:Ljava/util/List;

    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v0, p0, Lau1;->d:Ljava/util/List;

    iget v0, p0, Lau1;->b:I

    or-int/2addr v0, v1

    iput v0, p0, Lau1;->b:I

    :cond_3
    iget-object v0, p0, Lau1;->d:Ljava/util/List;

    iget-object v2, p1, Ldu1;->d:Ljava/util/List;

    invoke-interface {v0, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_4
    :goto_0
    iget v0, p1, Ldu1;->b:I

    and-int/2addr v0, v1

    const/4 v2, 0x4

    if-ne v0, v1, :cond_6

    iget-object v0, p1, Ldu1;->e:Liu1;

    iget v1, p0, Lau1;->b:I

    and-int/2addr v1, v2

    if-ne v1, v2, :cond_5

    iget-object v1, p0, Lau1;->e:Liu1;

    sget-object v3, Liu1;->l:Liu1;

    if-eq v1, v3, :cond_5

    invoke-static {}, Lgu1;->e()Lgu1;

    move-result-object v3

    invoke-virtual {v3, v1}, Lgu1;->f(Liu1;)V

    invoke-virtual {v3, v0}, Lgu1;->f(Liu1;)V

    invoke-virtual {v3}, Lgu1;->d()Liu1;

    move-result-object v0

    iput-object v0, p0, Lau1;->e:Liu1;

    goto :goto_1

    :cond_5
    iput-object v0, p0, Lau1;->e:Liu1;

    :goto_1
    iget v0, p0, Lau1;->b:I

    or-int/2addr v0, v2

    iput v0, p0, Lau1;->b:I

    :cond_6
    iget v0, p1, Ldu1;->b:I

    and-int/2addr v0, v2

    if-ne v0, v2, :cond_7

    iget-object v0, p1, Ldu1;->f:Lcu1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v1, p0, Lau1;->b:I

    or-int/lit8 v1, v1, 0x8

    iput v1, p0, Lau1;->b:I

    iput-object v0, p0, Lau1;->f:Lcu1;

    :cond_7
    iget-object v0, p0, LIf0;->a:Lvs;

    iget-object p1, p1, Ldu1;->a:Lvs;

    invoke-virtual {v0, p1}, Lvs;->b(Lvs;)Lvs;

    move-result-object p1

    iput-object p1, p0, LIf0;->a:Lvs;

    return-void
.end method
