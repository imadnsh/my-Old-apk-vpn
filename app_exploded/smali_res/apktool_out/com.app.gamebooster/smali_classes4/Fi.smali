.class public final synthetic LFi;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;

.field public final synthetic e:Ljava/io/Serializable;

.field public final synthetic f:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lcom/unity3d/ads/core/domain/HandleInvocationsFromAdViewer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/unity3d/ads/core/data/model/AdObject;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    iput v0, p0, LFi;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LFi;->c:Ljava/lang/Object;

    iput-object p2, p0, LFi;->b:Ljava/lang/String;

    iput-object p3, p0, LFi;->d:Ljava/lang/Object;

    iput-object p4, p0, LFi;->e:Ljava/io/Serializable;

    iput-object p5, p0, LFi;->f:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lexpo/modules/kotlin/jni/PromiseImpl;LIi;Ljava/lang/String;[Ljava/lang/Object;Lhg;)V
    .locals 1

    .line 2
    const/4 v0, 0x0

    iput v0, p0, LFi;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LFi;->c:Ljava/lang/Object;

    iput-object p2, p0, LFi;->d:Ljava/lang/Object;

    iput-object p3, p0, LFi;->b:Ljava/lang/String;

    iput-object p4, p0, LFi;->e:Ljava/io/Serializable;

    iput-object p5, p0, LFi;->f:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 7

    iget v0, p0, LFi;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LFi;->c:Ljava/lang/Object;

    check-cast v0, Lcom/unity3d/ads/core/domain/HandleInvocationsFromAdViewer;

    iget-object v1, p0, LFi;->d:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    iget-object v2, p0, LFi;->e:Ljava/io/Serializable;

    check-cast v2, Ljava/lang/String;

    iget-object v3, p0, LFi;->f:Ljava/lang/Object;

    check-cast v3, Lcom/unity3d/ads/core/data/model/AdObject;

    iget-object v4, p0, LFi;->b:Ljava/lang/String;

    invoke-static {v0, v4, v1, v2, v3}, Lcom/unity3d/ads/core/domain/HandleInvocationsFromAdViewer;->u(Lcom/unity3d/ads/core/domain/HandleInvocationsFromAdViewer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/unity3d/ads/core/data/model/AdObject;)Lcom/unity3d/ads/adplayer/ExposedFunction;

    move-result-object v0

    return-object v0

    :pswitch_0
    iget-object v0, p0, LFi;->c:Ljava/lang/Object;

    check-cast v0, Lexpo/modules/kotlin/jni/PromiseImpl;

    iget-object v1, p0, LFi;->d:Ljava/lang/Object;

    check-cast v1, LIi;

    iget-object v2, p0, LFi;->b:Ljava/lang/String;

    iget-object v3, p0, LFi;->e:Ljava/io/Serializable;

    check-cast v3, [Ljava/lang/Object;

    iget-object v4, p0, LFi;->f:Ljava/lang/Object;

    check-cast v4, Lhg;

    :try_start_0
    invoke-virtual {v1, v3, v0, v4}, LIi;->g([Ljava/lang/Object;Lkt1;Lhg;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_4

    :catchall_0
    move-exception v3

    :try_start_1
    instance-of v4, v3, Lexpo/modules/kotlin/exception/CodedException;

    if-nez v4, :cond_1

    instance-of v4, v3, Lexpo/modules/core/errors/CodedException;

    if-eqz v4, :cond_0

    new-instance v4, Lexpo/modules/kotlin/exception/CodedException;

    move-object v5, v3

    check-cast v5, Lexpo/modules/core/errors/CodedException;

    invoke-virtual {v5}, Lexpo/modules/core/errors/CodedException;->a()Ljava/lang/String;

    move-result-object v5

    move-object v6, v3

    check-cast v6, Lexpo/modules/core/errors/CodedException;

    invoke-virtual {v6}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v6

    check-cast v3, Lexpo/modules/core/errors/CodedException;

    invoke-virtual {v3}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v3

    invoke-direct {v4, v5, v6, v3}, Lexpo/modules/kotlin/exception/CodedException;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_0

    :catchall_1
    move-exception v1

    goto :goto_1

    :cond_0
    new-instance v4, Lexpo/modules/kotlin/exception/UnexpectedException;

    invoke-direct {v4, v3}, Lexpo/modules/kotlin/exception/UnexpectedException;-><init>(Ljava/lang/Throwable;)V

    goto :goto_0

    :cond_1
    move-object v4, v3

    check-cast v4, Lexpo/modules/kotlin/exception/CodedException;

    :goto_0
    new-instance v3, Lexpo/modules/kotlin/exception/FunctionCallException;

    iget-object v1, v1, Lhe;->a:Ljava/lang/String;

    invoke-direct {v3, v1, v2, v4}, Lexpo/modules/kotlin/exception/FunctionCallException;-><init>(Ljava/lang/String;Ljava/lang/String;Lexpo/modules/kotlin/exception/CodedException;)V

    throw v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :goto_1
    iget-boolean v2, v0, Lexpo/modules/kotlin/jni/PromiseImpl;->a:Z

    if-nez v2, :cond_4

    instance-of v2, v1, Lexpo/modules/kotlin/exception/CodedException;

    if-eqz v2, :cond_2

    check-cast v1, Lexpo/modules/kotlin/exception/CodedException;

    goto :goto_3

    :cond_2
    instance-of v2, v1, Lexpo/modules/core/errors/CodedException;

    if-eqz v2, :cond_3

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

    :cond_3
    new-instance v2, Lexpo/modules/kotlin/exception/UnexpectedException;

    invoke-direct {v2, v1}, Lexpo/modules/kotlin/exception/UnexpectedException;-><init>(Ljava/lang/Throwable;)V

    goto :goto_2

    :goto_3
    invoke-virtual {v0, v1}, Lexpo/modules/kotlin/jni/PromiseImpl;->f(Lexpo/modules/kotlin/exception/CodedException;)V

    :goto_4
    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :cond_4
    throw v1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
