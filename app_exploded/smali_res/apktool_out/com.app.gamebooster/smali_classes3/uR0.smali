.class public LuR0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final a:LyR0;

.field public final b:Lte0;

.field public volatile c:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LyR0;Lte0;)V
    .locals 1

    if-eqz p1, :cond_0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-object v0, LxR0;->a:LxR0;

    iput-object v0, p0, LuR0;->c:Ljava/lang/Object;

    iput-object p1, p0, LuR0;->a:LyR0;

    iput-object p2, p0, LuR0;->b:Lte0;

    return-void

    :cond_0
    const/4 p1, 0x0

    invoke-static {p1}, LuR0;->a(I)V

    const/4 p1, 0x0

    throw p1
.end method

.method public static synthetic a(I)V
    .locals 8

    const/4 v0, 0x3

    const/4 v1, 0x2

    if-eq p0, v1, :cond_0

    if-eq p0, v0, :cond_0

    const-string v2, "Argument for @NotNull parameter \'%s\' of %s.%s must not be null"

    goto :goto_0

    :cond_0
    const-string v2, "@NotNull method %s.%s must not return null"

    :goto_0
    if-eq p0, v1, :cond_1

    if-eq p0, v0, :cond_1

    move v3, v0

    goto :goto_1

    :cond_1
    move v3, v1

    :goto_1
    new-array v3, v3, [Ljava/lang/Object;

    const-string v4, "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedLazyValue"

    const/4 v5, 0x0

    const/4 v6, 0x1

    if-eq p0, v6, :cond_3

    if-eq p0, v1, :cond_2

    if-eq p0, v0, :cond_2

    const-string v7, "storageManager"

    aput-object v7, v3, v5

    goto :goto_2

    :cond_2
    aput-object v4, v3, v5

    goto :goto_2

    :cond_3
    const-string v7, "computable"

    aput-object v7, v3, v5

    :goto_2
    if-eq p0, v1, :cond_5

    if-eq p0, v0, :cond_4

    aput-object v4, v3, v6

    goto :goto_3

    :cond_4
    const-string v4, "renderDebugInformation"

    aput-object v4, v3, v6

    goto :goto_3

    :cond_5
    const-string v4, "recursionDetected"

    aput-object v4, v3, v6

    :goto_3
    if-eq p0, v1, :cond_6

    if-eq p0, v0, :cond_6

    const-string v4, "<init>"

    aput-object v4, v3, v1

    :cond_6
    invoke-static {v2, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    if-eq p0, v1, :cond_7

    if-eq p0, v0, :cond_7

    new-instance p0, Ljava/lang/IllegalArgumentException;

    invoke-direct {p0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    goto :goto_4

    :cond_7
    new-instance p0, Ljava/lang/IllegalStateException;

    invoke-direct {p0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    :goto_4
    throw p0
.end method


# virtual methods
.method public b(Ljava/lang/Object;)V
    .locals 0

    return-void
.end method

.method public c(Z)LOp;
    .locals 2

    iget-object p1, p0, LuR0;->a:LyR0;

    const/4 v0, 0x0

    const-string v1, "in a lazy value"

    invoke-virtual {p1, v0, v1}, LyR0;->d(Ljava/lang/Object;Ljava/lang/String;)LOp;

    move-result-object p1

    if-eqz p1, :cond_0

    return-object p1

    :cond_0
    const/4 p1, 0x2

    invoke-static {p1}, LuR0;->a(I)V

    throw v0
.end method

.method public invoke()Ljava/lang/Object;
    .locals 5

    sget-object v0, LxR0;->c:LxR0;

    sget-object v1, LxR0;->b:LxR0;

    iget-object v2, p0, LuR0;->c:Ljava/lang/Object;

    instance-of v3, v2, LxR0;

    if-nez v3, :cond_0

    invoke-static {v2}, LpY0;->L(Ljava/lang/Object;)V

    return-object v2

    :cond_0
    iget-object v2, p0, LuR0;->a:LyR0;

    iget-object v2, v2, LyR0;->a:LDU1;

    invoke-interface {v2}, LDU1;->lock()V

    :try_start_0
    iget-object v2, p0, LuR0;->c:Ljava/lang/Object;

    instance-of v3, v2, LxR0;

    if-nez v3, :cond_1

    invoke-static {v2}, LpY0;->L(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object v0, p0, LuR0;->a:LyR0;

    iget-object v0, v0, LyR0;->a:LDU1;

    invoke-interface {v0}, LDU1;->unlock()V

    return-object v2

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_1
    if-ne v2, v1, :cond_2

    :try_start_1
    iput-object v0, p0, LuR0;->c:Ljava/lang/Object;

    const/4 v3, 0x1

    invoke-virtual {p0, v3}, LuR0;->c(Z)LOp;

    move-result-object v3

    iget-boolean v4, v3, LOp;->b:Z

    if-nez v4, :cond_2

    iget-object v0, v3, LOp;->c:Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :goto_0
    iget-object v1, p0, LuR0;->a:LyR0;

    iget-object v1, v1, LyR0;->a:LDU1;

    invoke-interface {v1}, LDU1;->unlock()V

    return-object v0

    :cond_2
    if-ne v2, v0, :cond_3

    const/4 v0, 0x0

    :try_start_2
    invoke-virtual {p0, v0}, LuR0;->c(Z)LOp;

    move-result-object v0

    iget-boolean v2, v0, LOp;->b:Z

    if-nez v2, :cond_3

    iget-object v0, v0, LOp;->c:Ljava/lang/Object;

    goto :goto_0

    :cond_3
    iput-object v1, p0, LuR0;->c:Ljava/lang/Object;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :try_start_3
    iget-object v0, p0, LuR0;->b:Lte0;

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {p0, v0}, LuR0;->b(Ljava/lang/Object;)V

    iput-object v0, p0, LuR0;->c:Ljava/lang/Object;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    goto :goto_0

    :catchall_1
    move-exception v0

    :try_start_4
    invoke-static {v0}, LeM;->Y(Ljava/lang/Throwable;)Z

    move-result v2

    if-nez v2, :cond_5

    iget-object v2, p0, LuR0;->c:Ljava/lang/Object;

    if-ne v2, v1, :cond_4

    new-instance v1, LJv2;

    invoke-direct {v1, v0}, LJv2;-><init>(Ljava/lang/Throwable;)V

    iput-object v1, p0, LuR0;->c:Ljava/lang/Object;

    :cond_4
    iget-object v1, p0, LuR0;->a:LyR0;

    iget-object v1, v1, LyR0;->b:LeZ;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    throw v0

    :cond_5
    sget-object v1, LxR0;->a:LxR0;

    iput-object v1, p0, LuR0;->c:Ljava/lang/Object;

    check-cast v0, Ljava/lang/RuntimeException;

    throw v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    :goto_1
    iget-object v1, p0, LuR0;->a:LyR0;

    iget-object v1, v1, LyR0;->a:LDU1;

    invoke-interface {v1}, LDU1;->unlock()V

    throw v0
.end method
