.class public final Leo2;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:Lw11;

.field public final b:LTn2;

.field public final c:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lw11;LTn2;Ljava/lang/String;)V
    .locals 1

    const-string v0, "definition"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Leo2;->a:Lw11;

    iput-object p2, p0, Leo2;->b:LTn2;

    iput-object p3, p0, Leo2;->c:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/String;
    .locals 3

    iget-object v0, p0, Leo2;->c:Ljava/lang/String;

    if-nez v0, :cond_0

    iget-object v0, p0, Leo2;->a:Lw11;

    iget-object v0, v0, Lw11;->b:Lq11;

    iget-object v0, v0, Lq11;->a:Ljava/lang/String;

    iget-object v1, p0, Leo2;->b:LTn2;

    iget-object v1, v1, LTn2;->a:Ljava/lang/String;

    const-string v2, "_"

    invoke-static {v0, v2, v1}, Lvk;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    :cond_0
    return-object v0
.end method

.method public final b(Landroid/view/View;)V
    .locals 5

    iget-object v0, p0, Leo2;->b:LTn2;

    const-string v1, "view"

    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    :try_start_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception v1

    instance-of v2, p1, LZ10;

    if-nez v2, :cond_1

    instance-of v2, p1, LI10;

    if-eqz v2, :cond_0

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v2, 0x1

    :goto_1
    if-eqz v2, :cond_2

    return-void

    :cond_2
    instance-of v2, v1, Lexpo/modules/kotlin/exception/CodedException;

    if-eqz v2, :cond_3

    check-cast v1, Lexpo/modules/kotlin/exception/CodedException;

    goto :goto_3

    :cond_3
    instance-of v2, v1, Lexpo/modules/core/errors/CodedException;

    if-eqz v2, :cond_4

    new-instance v2, Lexpo/modules/kotlin/exception/CodedException;

    check-cast v1, Lexpo/modules/core/errors/CodedException;

    invoke-virtual {v1}, Lexpo/modules/core/errors/CodedException;->a()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v1

    invoke-direct {v2, v3, v4, v1}, Lexpo/modules/kotlin/exception/CodedException;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_2
    move-object v1, v2

    goto :goto_3

    :cond_4
    new-instance v2, Lexpo/modules/kotlin/exception/UnexpectedException;

    invoke-direct {v2, v1}, Lexpo/modules/kotlin/exception/UnexpectedException;-><init>(Ljava/lang/Throwable;)V

    goto :goto_2

    :goto_3
    sget-object v2, LSF;->a:LT41;

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "\u274c \'"

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v4, "\' wasn\'t able to destroy itself"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3, v1}, LT41;->p(Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1, v1}, LTn2;->a(Landroid/view/View;Lexpo/modules/kotlin/exception/CodedException;)V

    return-void
.end method

.method public final c(Landroid/view/View;Lcom/facebook/react/bridge/ReadableMap;)Ljava/util/ArrayList;
    .locals 9

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Leo2;->b:LTn2;

    iget-object v0, v0, LTn2;->d:Ljava/util/Map;

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p2}, Lcom/facebook/react/bridge/ReadableMap;->keySetIterator()Lcom/facebook/react/bridge/ReadableMapKeySetIterator;

    move-result-object v2

    :cond_0
    :goto_0
    invoke-interface {v2}, Lcom/facebook/react/bridge/ReadableMapKeySetIterator;->hasNextKey()Z

    move-result v3

    if-eqz v3, :cond_7

    invoke-interface {v2}, Lcom/facebook/react/bridge/ReadableMapKeySetIterator;->nextKey()Ljava/lang/String;

    move-result-object v3

    invoke-interface {v0, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LbD;

    if-eqz v4, :cond_0

    :try_start_0
    invoke-interface {p2, v3}, Lcom/facebook/react/bridge/ReadableMap;->getDynamic(Ljava/lang/String;)Lcom/facebook/react/bridge/Dynamic;

    move-result-object v5

    iget-object v6, p0, Leo2;->a:Lw11;

    iget-object v6, v6, Lw11;->a:Ln11;

    iget-object v6, v6, Ln11;->a:LqK1;

    if-eqz v6, :cond_1

    iget-object v6, v6, LqK1;->b:Ljava/lang/ref/WeakReference;

    invoke-virtual {v6}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lhg;

    goto :goto_1

    :cond_1
    const/4 v6, 0x0

    :goto_1
    invoke-virtual {v4, v5, p1, v6}, LbD;->a(Lcom/facebook/react/bridge/Dynamic;Landroid/view/View;Lhg;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_2
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :catchall_0
    move-exception v4

    :try_start_1
    instance-of v5, p1, LZ10;

    if-nez v5, :cond_3

    instance-of v5, p1, LI10;

    if-eqz v5, :cond_2

    goto :goto_3

    :cond_2
    const/4 v5, 0x0

    goto :goto_4

    :cond_3
    :goto_3
    const/4 v5, 0x1

    :goto_4
    if-eqz v5, :cond_4

    goto :goto_2

    :cond_4
    instance-of v5, v4, Lexpo/modules/kotlin/exception/CodedException;

    if-eqz v5, :cond_5

    check-cast v4, Lexpo/modules/kotlin/exception/CodedException;

    goto :goto_6

    :catchall_1
    move-exception p1

    goto :goto_7

    :cond_5
    instance-of v5, v4, Lexpo/modules/core/errors/CodedException;

    if-eqz v5, :cond_6

    new-instance v5, Lexpo/modules/kotlin/exception/CodedException;

    move-object v6, v4

    check-cast v6, Lexpo/modules/core/errors/CodedException;

    invoke-virtual {v6}, Lexpo/modules/core/errors/CodedException;->a()Ljava/lang/String;

    move-result-object v6

    move-object v7, v4

    check-cast v7, Lexpo/modules/core/errors/CodedException;

    invoke-virtual {v7}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v7

    check-cast v4, Lexpo/modules/core/errors/CodedException;

    invoke-virtual {v4}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v4

    invoke-direct {v5, v6, v7, v4}, Lexpo/modules/kotlin/exception/CodedException;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_5
    move-object v4, v5

    goto :goto_6

    :cond_6
    new-instance v5, Lexpo/modules/kotlin/exception/UnexpectedException;

    invoke-direct {v5, v4}, Lexpo/modules/kotlin/exception/UnexpectedException;-><init>(Ljava/lang/Throwable;)V

    goto :goto_5

    :goto_6
    sget-object v5, LSF;->a:LT41;

    invoke-virtual {p0}, Leo2;->a()Ljava/lang/String;

    move-result-object v6

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    const-string v8, "\u274c Cannot set the \'"

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v6, "\' prop on the \'"

    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v6, "\'"

    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v5, v6, v4}, LT41;->p(Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-static {p1, v4}, LTn2;->a(Landroid/view/View;Lexpo/modules/kotlin/exception/CodedException;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_2

    :goto_7
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    throw p1

    :cond_7
    return-object v1
.end method
