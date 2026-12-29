.class public final LsM1;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LLv1;

.field public final b:Ljava/lang/String;

.field public final c:Z

.field public final d:LjU;

.field public final e:Ljava/util/LinkedHashSet;

.field public f:Ljava/lang/Object;

.field public final g:Ljava/util/LinkedHashSet;

.field public h:Ljava/lang/ThreadLocal;

.field public i:Z


# direct methods
.method public constructor <init>(LLv1;Ljava/lang/String;ZLjU;)V
    .locals 1

    const-string v0, "scopeQualifier"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "id"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LsM1;->a:LLv1;

    iput-object p2, p0, LsM1;->b:Ljava/lang/String;

    iput-boolean p3, p0, LsM1;->c:Z

    iput-object p4, p0, LsM1;->d:LjU;

    new-instance p1, Ljava/util/LinkedHashSet;

    invoke-direct {p1}, Ljava/util/LinkedHashSet;-><init>()V

    iput-object p1, p0, LsM1;->e:Ljava/util/LinkedHashSet;

    new-instance p1, Ljava/util/LinkedHashSet;

    invoke-direct {p1}, Ljava/util/LinkedHashSet;-><init>()V

    iput-object p1, p0, LsM1;->g:Ljava/util/LinkedHashSet;

    return-void
.end method


# virtual methods
.method public final a(LXD0;Lwl1;LLv1;)Ljava/lang/Object;
    .locals 8

    iget-object v0, p0, LsM1;->d:LjU;

    iget-object v1, v0, LjU;->d:Ljava/lang/Object;

    check-cast v1, LZ81;

    sget-object v2, LlN0;->a:LlN0;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v1, LlN0;->e:LlN0;

    invoke-virtual {v1, v2}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    move-result v1

    if-gtz v1, :cond_3

    const-string v1, ""

    const/16 v2, 0x27

    if-eqz p3, :cond_0

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, " with qualifier \'"

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    if-nez v3, :cond_1

    :cond_0
    move-object v3, v1

    :cond_1
    iget-boolean v4, p0, LsM1;->c:Z

    if-eqz v4, :cond_2

    goto :goto_0

    :cond_2
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v4, " - scope:\'"

    invoke-direct {v1, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v4, p0, LsM1;->b:Ljava/lang/String;

    invoke-static {v1, v4, v2}, LGD0;->m(Ljava/lang/StringBuilder;Ljava/lang/String;C)Ljava/lang/String;

    move-result-object v1

    :goto_0
    iget-object v4, v0, LjU;->d:Ljava/lang/Object;

    check-cast v4, LZ81;

    new-instance v5, Ljava/lang/StringBuilder;

    const-string v6, "|- \'"

    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {p1}, LYD0;->a(LXD0;)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "..."

    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v2, "msg"

    invoke-static {v1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, LP11;->a()J

    move-result-wide v3

    invoke-virtual {p0, p1, p2, p3}, LsM1;->c(LXD0;Lwl1;LLv1;)Ljava/lang/Object;

    move-result-object p2

    invoke-static {v3, v4}, LCb2;->b(J)J

    move-result-wide v3

    iget-object p3, v0, LjU;->d:Ljava/lang/Object;

    check-cast p3, LZ81;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {p1}, LYD0;->a(LXD0;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "\' in "

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sget-object p1, LZX;->b:LYX;

    sget-object p1, LdY;->c:LdY;

    invoke-static {v3, v4, p1}, LZX;->k(JLdY;)J

    move-result-wide v3

    long-to-double v3, v3

    const-wide v5, 0x408f400000000000L    # 1000.0

    div-double/2addr v3, v5

    invoke-virtual {v0, v3, v4}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    const-string p1, " ms"

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p2

    :cond_3
    invoke-virtual {p0, p1, p2, p3}, LsM1;->c(LXD0;Lwl1;LLv1;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final b(LXx2;)Ljava/lang/Object;
    .locals 13

    iget-object v0, p1, LXx2;->e:Ljava/lang/Object;

    check-cast v0, Lwl1;

    iget-object v1, p1, LXx2;->d:Ljava/lang/Object;

    check-cast v1, LLv1;

    iget-object v2, p1, LXx2;->f:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    iget-object v3, p1, LXx2;->c:Ljava/lang/Object;

    check-cast v3, LXD0;

    const-string v4, "|- ? "

    iget-object v5, p0, LsM1;->d:LjU;

    const/4 v6, 0x0

    if-nez v0, :cond_0

    move-object v7, v6

    goto :goto_0

    :cond_0
    iget-object v7, v5, LjU;->d:Ljava/lang/Object;

    check-cast v7, LZ81;

    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v8, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v9, " look in injected parameters"

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v7, v8}, LZ81;->u(Ljava/lang/String;)V

    invoke-virtual {v0, v3}, Lwl1;->b(LXD0;)Ljava/lang/Object;

    move-result-object v7

    :goto_0
    if-nez v7, :cond_11

    iget-object v7, v5, LjU;->c:Ljava/lang/Object;

    check-cast v7, LjU;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v8, "clazz"

    invoke-static {v3, v8}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v8, "scopeQualifier"

    iget-object v9, p0, LsM1;->a:LLv1;

    invoke-static {v9, v8}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    invoke-static {v3}, LYD0;->a(LXD0;)Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v8, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v10, 0x3a

    invoke-virtual {v8, v10}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    const-string v11, ""

    if-eqz v1, :cond_1

    invoke-interface {v1}, LLv1;->getValue()Ljava/lang/String;

    move-result-object v12

    if-nez v12, :cond_2

    :cond_1
    move-object v12, v11

    :cond_2
    invoke-virtual {v8, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v10}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    const-string v9, "toString(...)"

    invoke-static {v8, v9}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v7, v7, LjU;->c:Ljava/lang/Object;

    check-cast v7, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v7, v8}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lgx0;

    if-eqz v7, :cond_3

    invoke-virtual {v7, p1}, Lgx0;->b(LXx2;)Ljava/lang/Object;

    move-result-object p1

    goto :goto_1

    :cond_3
    move-object p1, v6

    :goto_1
    if-nez p1, :cond_4

    move-object p1, v6

    :cond_4
    if-nez p1, :cond_10

    iget-object p1, p0, LsM1;->h:Ljava/lang/ThreadLocal;

    if-eqz p1, :cond_5

    invoke-virtual {p1}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LRh;

    goto :goto_2

    :cond_5
    move-object p1, v6

    :goto_2
    if-eqz p1, :cond_7

    invoke-virtual {p1}, LRh;->isEmpty()Z

    move-result v7

    if-eqz v7, :cond_6

    goto :goto_3

    :cond_6
    iget-object v7, v5, LjU;->d:Ljava/lang/Object;

    check-cast v7, LZ81;

    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v8, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v9, " look in stack parameters"

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v7, v8}, LZ81;->u(Ljava/lang/String;)V

    invoke-virtual {p1}, LRh;->j()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lwl1;

    if-eqz p1, :cond_7

    invoke-virtual {p1, v3}, Lwl1;->b(LXD0;)Ljava/lang/Object;

    move-result-object p1

    goto :goto_4

    :cond_7
    :goto_3
    move-object p1, v6

    :goto_4
    if-nez p1, :cond_10

    iget-boolean p1, p0, LsM1;->c:Z

    if-eqz p1, :cond_9

    :cond_8
    :goto_5
    move-object p1, v6

    goto :goto_6

    :cond_9
    iget-object p1, v5, LjU;->d:Ljava/lang/Object;

    check-cast p1, LZ81;

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v8, " look at scope source"

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {p1, v7}, LZ81;->u(Ljava/lang/String;)V

    iget-object p1, p0, LsM1;->f:Ljava/lang/Object;

    invoke-interface {v3, p1}, LXD0;->g(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_8

    if-nez v1, :cond_8

    iget-object p1, p0, LsM1;->f:Ljava/lang/Object;

    if-nez p1, :cond_a

    goto :goto_5

    :cond_a
    :goto_6
    if-nez p1, :cond_10

    iget-object p1, v5, LjU;->d:Ljava/lang/Object;

    check-cast p1, LZ81;

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, " look in other scopes"

    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1, v2}, LZ81;->u(Ljava/lang/String;)V

    iget-object p1, p0, LsM1;->e:Ljava/util/LinkedHashSet;

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_b
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    const/16 v4, 0x27

    if-eqz v2, :cond_c

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LsM1;

    iget-object v7, v2, LsM1;->d:LjU;

    :try_start_0
    invoke-virtual {v2, v3, v0, v1}, LsM1;->a(LXD0;Lwl1;LLv1;)Ljava/lang/Object;

    move-result-object v2
    :try_end_0
    .catch Lorg/koin/core/error/ClosedScopeException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Lorg/koin/core/error/NoDefinitionFoundException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_8

    :catch_0
    iget-object v7, v7, LjU;->d:Ljava/lang/Object;

    check-cast v7, LZ81;

    new-instance v8, Ljava/lang/StringBuilder;

    const-string v9, "* No instance found for type \'"

    invoke-direct {v8, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {v3}, LYD0;->a(LXD0;)Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v9, "\' on scope \'"

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v7, v2}, LZ81;->u(Ljava/lang/String;)V

    goto :goto_7

    :catch_1
    iget-object v7, v7, LjU;->d:Ljava/lang/Object;

    check-cast v7, LZ81;

    new-instance v8, Ljava/lang/StringBuilder;

    const-string v9, "* Scope closed - no instance found for "

    invoke-direct {v8, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {v3}, LYD0;->a(LXD0;)Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v9, " on scope "

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v7, v2}, LZ81;->u(Ljava/lang/String;)V

    :goto_7
    move-object v2, v6

    :goto_8
    if-eqz v2, :cond_b

    move-object v6, v2

    :cond_c
    if-nez v6, :cond_f

    iget-object p1, v5, LjU;->d:Ljava/lang/Object;

    check-cast p1, LZ81;

    const-string v0, "|- << parameters"

    invoke-virtual {p1, v0}, LZ81;->u(Ljava/lang/String;)V

    if-eqz v1, :cond_e

    new-instance p1, Ljava/lang/StringBuilder;

    const-string v0, " and qualifier \'"

    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    if-nez p1, :cond_d

    goto :goto_9

    :cond_d
    move-object v11, p1

    :cond_e
    :goto_9
    new-instance p1, Lorg/koin/core/error/NoDefinitionFoundException;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "No definition found for type \'"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {v3}, LYD0;->a(LXD0;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ". Check your Modules configuration and add missing type and/or qualifier!"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "msg"

    invoke-static {v0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p1, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_f
    return-object v6

    :cond_10
    return-object p1

    :cond_11
    return-object v7
.end method

.method public final c(LXD0;Lwl1;LLv1;)Ljava/lang/Object;
    .locals 8

    iget-boolean v0, p0, LsM1;->i:Z

    const-string v1, "msg"

    if-nez v0, :cond_a

    new-instance v2, LXx2;

    iget-object v0, p0, LsM1;->d:LjU;

    iget-object v3, v0, LjU;->d:Ljava/lang/Object;

    check-cast v3, LZ81;

    move-object v4, p0

    move-object v5, p1

    move-object v7, p2

    move-object v6, p3

    invoke-direct/range {v2 .. v7}, LXx2;-><init>(LZ81;LsM1;LXD0;LLv1;Lwl1;)V

    const-string p1, "| << parameters"

    if-nez v7, :cond_0

    invoke-virtual {p0, v2}, LsM1;->b(LXx2;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :cond_0
    iget-object p2, v0, LjU;->d:Ljava/lang/Object;

    check-cast p2, LZ81;

    sget-object p3, LlN0;->a:LlN0;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v0, LlN0;->e:LlN0;

    invoke-virtual {v0, p3}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    move-result p3

    if-gtz p3, :cond_1

    new-instance p3, Ljava/lang/StringBuilder;

    const-string v0, "| >> parameters "

    invoke-direct {p3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p3, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p3

    invoke-static {p3, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    :cond_1
    iget-object p3, v4, LsM1;->h:Ljava/lang/ThreadLocal;

    if-eqz p3, :cond_2

    invoke-virtual {p3}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    move-result-object p3

    check-cast p3, LRh;

    if-nez p3, :cond_3

    :cond_2
    new-instance p3, LRh;

    invoke-direct {p3}, LRh;-><init>()V

    new-instance v0, Ljava/lang/ThreadLocal;

    invoke-direct {v0}, Ljava/lang/ThreadLocal;-><init>()V

    iput-object v0, v4, LsM1;->h:Ljava/lang/ThreadLocal;

    invoke-virtual {v0, p3}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    :cond_3
    invoke-virtual {p3, v7}, LRh;->addFirst(Ljava/lang/Object;)V

    const/4 v1, 0x0

    :try_start_0
    invoke-virtual {p0, v2}, LsM1;->b(LXx2;)Ljava/lang/Object;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {p2, p1}, LZ81;->u(Ljava/lang/String;)V

    invoke-virtual {p3}, LRh;->isEmpty()Z

    move-result p1

    if-eqz p1, :cond_4

    goto :goto_0

    :cond_4
    invoke-virtual {p3}, LRh;->removeFirst()Ljava/lang/Object;

    :goto_0
    invoke-virtual {p3}, LRh;->isEmpty()Z

    move-result p1

    if-eqz p1, :cond_6

    iget-object p1, v4, LsM1;->h:Ljava/lang/ThreadLocal;

    if-eqz p1, :cond_5

    invoke-virtual {p1}, Ljava/lang/ThreadLocal;->remove()V

    :cond_5
    iput-object v1, v4, LsM1;->h:Ljava/lang/ThreadLocal;

    :cond_6
    return-object v0

    :catchall_0
    move-exception v0

    invoke-virtual {p2, p1}, LZ81;->u(Ljava/lang/String;)V

    invoke-virtual {p3}, LRh;->isEmpty()Z

    move-result p1

    if-eqz p1, :cond_7

    goto :goto_1

    :cond_7
    invoke-virtual {p3}, LRh;->removeFirst()Ljava/lang/Object;

    :goto_1
    invoke-virtual {p3}, LRh;->isEmpty()Z

    move-result p1

    if-eqz p1, :cond_9

    iget-object p1, v4, LsM1;->h:Ljava/lang/ThreadLocal;

    if-eqz p1, :cond_8

    invoke-virtual {p1}, Ljava/lang/ThreadLocal;->remove()V

    :cond_8
    iput-object v1, v4, LsM1;->h:Ljava/lang/ThreadLocal;

    :cond_9
    throw v0

    :cond_a
    move-object v4, p0

    new-instance p1, Lorg/koin/core/error/ClosedScopeException;

    new-instance p2, Ljava/lang/StringBuilder;

    const-string p3, "Scope \'"

    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object p3, v4, LsM1;->b:Ljava/lang/String;

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p3, "\' is closed"

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-static {p2, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p1, p2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final toString()Ljava/lang/String;
    .locals 3

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "[\'"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, LsM1;->b:Ljava/lang/String;

    const-string v2, "\']"

    invoke-static {v1, v2, v0}, LLz;->l(Ljava/lang/String;Ljava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
