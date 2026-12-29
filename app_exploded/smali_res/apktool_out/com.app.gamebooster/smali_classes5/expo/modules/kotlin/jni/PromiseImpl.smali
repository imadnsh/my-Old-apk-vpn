.class public final Lexpo/modules/kotlin/jni/PromiseImpl;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkt1;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008\u0007\u0018\u00002\u00020\u0001B\u0011\u0008\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0081\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u0006\u001a\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\t"
    }
    d2 = {
        "Lexpo/modules/kotlin/jni/PromiseImpl;",
        "Lkt1;",
        "Lexpo/modules/kotlin/jni/JavaCallback;",
        "callback",
        "<init>",
        "(Lexpo/modules/kotlin/jni/JavaCallback;)V",
        "Lexpo/modules/kotlin/jni/JavaCallback;",
        "g",
        "()Lexpo/modules/kotlin/jni/JavaCallback;",
        "expo-modules-core_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x2,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field public a:Z

.field private final callback:Lexpo/modules/kotlin/jni/JavaCallback;


# direct methods
.method public constructor <init>(Lexpo/modules/kotlin/jni/JavaCallback;)V
    .locals 1

    const-string v0, "callback"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lexpo/modules/kotlin/jni/PromiseImpl;->callback:Lexpo/modules/kotlin/jni/JavaCallback;

    return-void
.end method


# virtual methods
.method public final a(Z)V
    .locals 1

    iget-boolean v0, p0, Lexpo/modules/kotlin/jni/PromiseImpl;->a:Z

    if-nez v0, :cond_0

    iget-object v0, p0, Lexpo/modules/kotlin/jni/PromiseImpl;->callback:Lexpo/modules/kotlin/jni/JavaCallback;

    invoke-virtual {v0, p1}, Lexpo/modules/kotlin/jni/JavaCallback;->i(Z)V

    const/4 p1, 0x1

    iput-boolean p1, p0, Lexpo/modules/kotlin/jni/PromiseImpl;->a:Z

    return-void

    :cond_0
    new-instance p1, Lexpo/modules/kotlin/exception/PromiseAlreadySettledException;

    invoke-direct {p1}, Lexpo/modules/kotlin/exception/PromiseAlreadySettledException;-><init>()V

    throw p1
.end method

.method public final b(I)V
    .locals 1

    iget-boolean v0, p0, Lexpo/modules/kotlin/jni/PromiseImpl;->a:Z

    if-nez v0, :cond_0

    iget-object v0, p0, Lexpo/modules/kotlin/jni/PromiseImpl;->callback:Lexpo/modules/kotlin/jni/JavaCallback;

    invoke-virtual {v0, p1}, Lexpo/modules/kotlin/jni/JavaCallback;->e(I)V

    const/4 p1, 0x1

    iput-boolean p1, p0, Lexpo/modules/kotlin/jni/PromiseImpl;->a:Z

    return-void

    :cond_0
    new-instance p1, Lexpo/modules/kotlin/exception/PromiseAlreadySettledException;

    invoke-direct {p1}, Lexpo/modules/kotlin/exception/PromiseAlreadySettledException;-><init>()V

    throw p1
.end method

.method public final c(D)V
    .locals 1

    iget-boolean v0, p0, Lexpo/modules/kotlin/jni/PromiseImpl;->a:Z

    if-nez v0, :cond_0

    iget-object v0, p0, Lexpo/modules/kotlin/jni/PromiseImpl;->callback:Lexpo/modules/kotlin/jni/JavaCallback;

    invoke-virtual {v0, p1, p2}, Lexpo/modules/kotlin/jni/JavaCallback;->b(D)V

    const/4 p1, 0x1

    iput-boolean p1, p0, Lexpo/modules/kotlin/jni/PromiseImpl;->a:Z

    return-void

    :cond_0
    new-instance p1, Lexpo/modules/kotlin/exception/PromiseAlreadySettledException;

    invoke-direct {p1}, Lexpo/modules/kotlin/exception/PromiseAlreadySettledException;-><init>()V

    throw p1
.end method

.method public final d(F)V
    .locals 1

    iget-boolean v0, p0, Lexpo/modules/kotlin/jni/PromiseImpl;->a:Z

    if-nez v0, :cond_0

    iget-object v0, p0, Lexpo/modules/kotlin/jni/PromiseImpl;->callback:Lexpo/modules/kotlin/jni/JavaCallback;

    invoke-virtual {v0, p1}, Lexpo/modules/kotlin/jni/JavaCallback;->d(F)V

    const/4 p1, 0x1

    iput-boolean p1, p0, Lexpo/modules/kotlin/jni/PromiseImpl;->a:Z

    return-void

    :cond_0
    new-instance p1, Lexpo/modules/kotlin/exception/PromiseAlreadySettledException;

    invoke-direct {p1}, Lexpo/modules/kotlin/exception/PromiseAlreadySettledException;-><init>()V

    throw p1
.end method

.method public final e()V
    .locals 1

    iget-boolean v0, p0, Lexpo/modules/kotlin/jni/PromiseImpl;->a:Z

    if-nez v0, :cond_0

    iget-object v0, p0, Lexpo/modules/kotlin/jni/PromiseImpl;->callback:Lexpo/modules/kotlin/jni/JavaCallback;

    invoke-virtual {v0}, Lexpo/modules/kotlin/jni/JavaCallback;->a()V

    const/4 v0, 0x1

    iput-boolean v0, p0, Lexpo/modules/kotlin/jni/PromiseImpl;->a:Z

    return-void

    :cond_0
    new-instance v0, Lexpo/modules/kotlin/exception/PromiseAlreadySettledException;

    invoke-direct {v0}, Lexpo/modules/kotlin/exception/PromiseAlreadySettledException;-><init>()V

    throw v0
.end method

.method public final f(Lexpo/modules/kotlin/exception/CodedException;)V
    .locals 2

    invoke-virtual {p1}, Lexpo/modules/kotlin/exception/CodedException;->getCode()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object p1

    invoke-virtual {p0, v0, v1, p1}, Lexpo/modules/kotlin/jni/PromiseImpl;->reject(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method public final g()Lexpo/modules/kotlin/jni/JavaCallback;
    .locals 1

    iget-object v0, p0, Lexpo/modules/kotlin/jni/PromiseImpl;->callback:Lexpo/modules/kotlin/jni/JavaCallback;

    return-object v0
.end method

.method public final reject(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
    .locals 1

    const-string v0, "code"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-boolean v0, p0, Lexpo/modules/kotlin/jni/PromiseImpl;->a:Z

    if-nez v0, :cond_2

    iget-object v0, p0, Lexpo/modules/kotlin/jni/PromiseImpl;->callback:Lexpo/modules/kotlin/jni/JavaCallback;

    if-nez p2, :cond_1

    if-eqz p3, :cond_0

    invoke-virtual {p3}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p2

    goto :goto_0

    :cond_0
    const/4 p2, 0x0

    :goto_0
    if-nez p2, :cond_1

    const-string p2, "unknown"

    :cond_1
    invoke-virtual {v0, p1, p2}, Lexpo/modules/kotlin/jni/JavaCallback;->h(Ljava/lang/String;Ljava/lang/String;)V

    const/4 p1, 0x1

    iput-boolean p1, p0, Lexpo/modules/kotlin/jni/PromiseImpl;->a:Z

    return-void

    :cond_2
    new-instance p1, Lexpo/modules/kotlin/exception/PromiseAlreadySettledException;

    invoke-direct {p1}, Lexpo/modules/kotlin/exception/PromiseAlreadySettledException;-><init>()V

    throw p1
.end method

.method public final resolve(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lexpo/modules/kotlin/jni/PromiseImpl;->a:Z

    if-nez v0, :cond_0

    .line 2
    iget-object v0, p0, Lexpo/modules/kotlin/jni/PromiseImpl;->callback:Lexpo/modules/kotlin/jni/JavaCallback;

    invoke-virtual {v0, p1}, Lexpo/modules/kotlin/jni/JavaCallback;->f(Ljava/lang/Object;)V

    const/4 p1, 0x1

    .line 3
    iput-boolean p1, p0, Lexpo/modules/kotlin/jni/PromiseImpl;->a:Z

    return-void

    .line 4
    :cond_0
    new-instance p1, Lexpo/modules/kotlin/exception/PromiseAlreadySettledException;

    invoke-direct {p1}, Lexpo/modules/kotlin/exception/PromiseAlreadySettledException;-><init>()V

    .line 5
    throw p1
.end method

.method public final resolve(Ljava/lang/String;)V
    .locals 1

    const-string v0, "result"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-boolean v0, p0, Lexpo/modules/kotlin/jni/PromiseImpl;->a:Z

    if-nez v0, :cond_0

    .line 7
    iget-object v0, p0, Lexpo/modules/kotlin/jni/PromiseImpl;->callback:Lexpo/modules/kotlin/jni/JavaCallback;

    invoke-virtual {v0, p1}, Lexpo/modules/kotlin/jni/JavaCallback;->g(Ljava/lang/String;)V

    const/4 p1, 0x1

    .line 8
    iput-boolean p1, p0, Lexpo/modules/kotlin/jni/PromiseImpl;->a:Z

    return-void

    .line 9
    :cond_0
    new-instance p1, Lexpo/modules/kotlin/exception/PromiseAlreadySettledException;

    invoke-direct {p1}, Lexpo/modules/kotlin/exception/PromiseAlreadySettledException;-><init>()V

    .line 10
    throw p1
.end method
