.class public final LL32;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:LM32;

.field public g:Ljava/lang/String;

.field public h:Lexpo/modules/kotlin/jni/PromiseImpl;

.field public i:I

.field public synthetic j:Ljava/lang/Object;

.field public final synthetic k:Lexpo/modules/kotlin/jni/PromiseImpl;

.field public final synthetic l:LM32;

.field public final synthetic m:Ljava/lang/String;

.field public final synthetic n:[Ljava/lang/Object;

.field public final synthetic o:Lhg;


# direct methods
.method public constructor <init>(Lexpo/modules/kotlin/jni/PromiseImpl;LM32;Ljava/lang/String;[Ljava/lang/Object;Lhg;LyF;)V
    .locals 0

    iput-object p1, p0, LL32;->k:Lexpo/modules/kotlin/jni/PromiseImpl;

    iput-object p2, p0, LL32;->l:LM32;

    iput-object p3, p0, LL32;->m:Ljava/lang/String;

    iput-object p4, p0, LL32;->n:[Ljava/lang/Object;

    iput-object p5, p0, LL32;->o:Lhg;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p6}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 7

    new-instance v0, LL32;

    iget-object v4, p0, LL32;->n:[Ljava/lang/Object;

    iget-object v5, p0, LL32;->o:Lhg;

    iget-object v1, p0, LL32;->k:Lexpo/modules/kotlin/jni/PromiseImpl;

    iget-object v2, p0, LL32;->l:LM32;

    iget-object v3, p0, LL32;->m:Ljava/lang/String;

    move-object v6, p2

    invoke-direct/range {v0 .. v6}, LL32;-><init>(Lexpo/modules/kotlin/jni/PromiseImpl;LM32;Ljava/lang/String;[Ljava/lang/Object;Lhg;LyF;)V

    iput-object p1, v0, LL32;->j:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LL32;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LL32;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LL32;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    iget-object v0, p0, LL32;->j:Ljava/lang/Object;

    check-cast v0, LSG;

    sget-object v1, LTG;->a:LTG;

    iget v2, p0, LL32;->i:I

    iget-object v3, p0, LL32;->k:Lexpo/modules/kotlin/jni/PromiseImpl;

    const/4 v4, 0x1

    if-eqz v2, :cond_1

    if-ne v2, v4, :cond_0

    iget-object v1, p0, LL32;->h:Lexpo/modules/kotlin/jni/PromiseImpl;

    iget-object v2, p0, LL32;->g:Ljava/lang/String;

    iget-object v4, p0, LL32;->f:LM32;

    :try_start_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    :try_start_1
    iget-object p1, p0, LL32;->l:LM32;

    iget-object v2, p0, LL32;->m:Ljava/lang/String;

    iget-object v5, p0, LL32;->n:[Ljava/lang/Object;

    iget-object v6, p0, LL32;->o:Lhg;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    :try_start_2
    iget-object v7, p1, LM32;->h:LP32;

    invoke-static {p1, v5, v6}, Lhe;->b(Lhe;[Ljava/lang/Object;Lhg;)[Ljava/lang/Object;

    move-result-object v5

    iput-object v0, p0, LL32;->j:Ljava/lang/Object;

    iput-object p1, p0, LL32;->f:LM32;

    iput-object v2, p0, LL32;->g:Ljava/lang/String;

    iput-object v3, p0, LL32;->h:Lexpo/modules/kotlin/jni/PromiseImpl;

    iput v4, p0, LL32;->i:I

    invoke-interface {v7, v0, v5, p0}, LHe0;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    if-ne v4, v1, :cond_2

    return-object v1

    :cond_2
    move-object v1, v4

    move-object v4, p1

    move-object p1, v1

    move-object v1, v3

    :goto_0
    :try_start_3
    invoke-static {v0}, LZI;->F(LSG;)Z

    move-result v0

    if-eqz v0, :cond_7

    invoke-virtual {v1, p1}, Lexpo/modules/kotlin/jni/PromiseImpl;->resolve(Ljava/lang/Object;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    goto/16 :goto_6

    :catchall_1
    move-exception v0

    move-object v4, p1

    move-object p1, v0

    :goto_1
    :try_start_4
    nop

    instance-of v0, p1, Lexpo/modules/kotlin/exception/CodedException;

    if-nez v0, :cond_4

    instance-of v0, p1, Lexpo/modules/core/errors/CodedException;

    if-eqz v0, :cond_3

    new-instance v0, Lexpo/modules/kotlin/exception/CodedException;

    move-object v1, p1

    check-cast v1, Lexpo/modules/core/errors/CodedException;

    invoke-virtual {v1}, Lexpo/modules/core/errors/CodedException;->a()Ljava/lang/String;

    move-result-object v1

    move-object v5, p1

    check-cast v5, Lexpo/modules/core/errors/CodedException;

    invoke-virtual {v5}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v5

    check-cast p1, Lexpo/modules/core/errors/CodedException;

    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object p1

    invoke-direct {v0, v1, v5, p1}, Lexpo/modules/kotlin/exception/CodedException;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_2

    :catchall_2
    move-exception p1

    goto :goto_3

    :cond_3
    new-instance v0, Lexpo/modules/kotlin/exception/UnexpectedException;

    invoke-direct {v0, p1}, Lexpo/modules/kotlin/exception/UnexpectedException;-><init>(Ljava/lang/Throwable;)V

    goto :goto_2

    :cond_4
    move-object v0, p1

    check-cast v0, Lexpo/modules/kotlin/exception/CodedException;

    :goto_2
    new-instance p1, Lexpo/modules/kotlin/exception/FunctionCallException;

    iget-object v1, v4, Lhe;->a:Ljava/lang/String;

    invoke-direct {p1, v1, v2, v0}, Lexpo/modules/kotlin/exception/FunctionCallException;-><init>(Ljava/lang/String;Ljava/lang/String;Lexpo/modules/kotlin/exception/CodedException;)V

    throw p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    :goto_3
    iget-boolean v0, v3, Lexpo/modules/kotlin/jni/PromiseImpl;->a:Z

    if-nez v0, :cond_8

    instance-of v0, p1, Lexpo/modules/kotlin/exception/CodedException;

    if-eqz v0, :cond_5

    check-cast p1, Lexpo/modules/kotlin/exception/CodedException;

    goto :goto_5

    :cond_5
    instance-of v0, p1, Lexpo/modules/core/errors/CodedException;

    if-eqz v0, :cond_6

    new-instance v0, Lexpo/modules/kotlin/exception/CodedException;

    check-cast p1, Lexpo/modules/core/errors/CodedException;

    invoke-virtual {p1}, Lexpo/modules/core/errors/CodedException;->a()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object p1

    invoke-direct {v0, v1, v2, p1}, Lexpo/modules/kotlin/exception/CodedException;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_4
    move-object p1, v0

    goto :goto_5

    :cond_6
    new-instance v0, Lexpo/modules/kotlin/exception/UnexpectedException;

    invoke-direct {v0, p1}, Lexpo/modules/kotlin/exception/UnexpectedException;-><init>(Ljava/lang/Throwable;)V

    goto :goto_4

    :goto_5
    invoke-virtual {v3, p1}, Lexpo/modules/kotlin/jni/PromiseImpl;->f(Lexpo/modules/kotlin/exception/CodedException;)V

    :cond_7
    :goto_6
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :cond_8
    throw p1
.end method
