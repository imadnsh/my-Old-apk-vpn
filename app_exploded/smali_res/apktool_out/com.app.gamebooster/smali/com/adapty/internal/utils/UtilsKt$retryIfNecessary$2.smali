.class final Lcom/adapty/internal/utils/UtilsKt$retryIfNecessary$2;
.super LP32;
.source "SourceFile"

# interfaces
.implements LIe0;


# annotations
.annotation runtime LdM;
    c = "com.adapty.internal.utils.UtilsKt$retryIfNecessary$2"
    f = "utils.kt"
    l = {
        0xed,
        0xef,
        0xf9,
        0xff
    }
    m = "invokeSuspend"
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/internal/utils/UtilsKt;->retryIfNecessary(Ly90;JLkotlin/jvm/functions/Function1;)Ly90;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LP32;",
        "LIe0;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\u0010\u0007\u001a\u00020\u0006\"\u0004\u0008\u0000\u0010\u0000*\u0008\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u008a@\u00a2\u0006\u0004\u0008\u0007\u0010\u0008"
    }
    d2 = {
        "T",
        "LA90;",
        "",
        "error",
        "",
        "attempt",
        "",
        "<anonymous>",
        "(LA90;Ljava/lang/Throwable;J)Z"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation


# instance fields
.field final synthetic $getDelay:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation
.end field

.field final synthetic $maxAttemptCount:J

.field I$0:I

.field I$1:I

.field synthetic J$0:J

.field private synthetic L$0:Ljava/lang/Object;

.field synthetic L$1:Ljava/lang/Object;

.field Z$0:Z

.field label:I


# direct methods
.method public constructor <init>(JLkotlin/jvm/functions/Function1;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Lkotlin/jvm/functions/Function1;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-wide p1, p0, Lcom/adapty/internal/utils/UtilsKt$retryIfNecessary$2;->$maxAttemptCount:J

    iput-object p3, p0, Lcom/adapty/internal/utils/UtilsKt$retryIfNecessary$2;->$getDelay:Lkotlin/jvm/functions/Function1;

    const/4 p1, 0x4

    invoke-direct {p0, p1, p4}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final invoke(LA90;Ljava/lang/Throwable;JLyF;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LA90;",
            "Ljava/lang/Throwable;",
            "J",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/adapty/internal/utils/UtilsKt$retryIfNecessary$2;

    iget-wide v1, p0, Lcom/adapty/internal/utils/UtilsKt$retryIfNecessary$2;->$maxAttemptCount:J

    iget-object v3, p0, Lcom/adapty/internal/utils/UtilsKt$retryIfNecessary$2;->$getDelay:Lkotlin/jvm/functions/Function1;

    invoke-direct {v0, v1, v2, v3, p5}, Lcom/adapty/internal/utils/UtilsKt$retryIfNecessary$2;-><init>(JLkotlin/jvm/functions/Function1;LyF;)V

    iput-object p1, v0, Lcom/adapty/internal/utils/UtilsKt$retryIfNecessary$2;->L$0:Ljava/lang/Object;

    iput-object p2, v0, Lcom/adapty/internal/utils/UtilsKt$retryIfNecessary$2;->L$1:Ljava/lang/Object;

    iput-wide p3, v0, Lcom/adapty/internal/utils/UtilsKt$retryIfNecessary$2;->J$0:J

    sget-object p1, LTi2;->a:LTi2;

    invoke-virtual {v0, p1}, Lcom/adapty/internal/utils/UtilsKt$retryIfNecessary$2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 2
    move-object v1, p1

    check-cast v1, LA90;

    move-object v2, p2

    check-cast v2, Ljava/lang/Throwable;

    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->longValue()J

    move-result-wide v3

    move-object v5, p4

    check-cast v5, LyF;

    move-object v0, p0

    invoke-virtual/range {v0 .. v5}, Lcom/adapty/internal/utils/UtilsKt$retryIfNecessary$2;->invoke(LA90;Ljava/lang/Throwable;JLyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 19

    move-object/from16 v1, p0

    sget-object v2, LTG;->a:LTG;

    iget v0, v1, Lcom/adapty/internal/utils/UtilsKt$retryIfNecessary$2;->label:I

    const-class v5, Lcom/adapty/internal/data/cloud/NetConfigManager;

    const/4 v6, 0x4

    const/4 v7, 0x3

    const/4 v8, 0x2

    const/4 v9, 0x1

    const/4 v10, 0x0

    if-eqz v0, :cond_3

    if-eq v0, v9, :cond_2

    if-eq v0, v8, :cond_2

    if-eq v0, v7, :cond_1

    if-ne v0, v6, :cond_0

    goto :goto_0

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    iget v0, v1, Lcom/adapty/internal/utils/UtilsKt$retryIfNecessary$2;->I$1:I

    iget v7, v1, Lcom/adapty/internal/utils/UtilsKt$retryIfNecessary$2;->I$0:I

    iget-boolean v8, v1, Lcom/adapty/internal/utils/UtilsKt$retryIfNecessary$2;->Z$0:Z

    iget-object v11, v1, Lcom/adapty/internal/utils/UtilsKt$retryIfNecessary$2;->L$1:Ljava/lang/Object;

    check-cast v11, Lcom/adapty/internal/utils/ConnectivityHelper;

    iget-object v12, v1, Lcom/adapty/internal/utils/UtilsKt$retryIfNecessary$2;->L$0:Ljava/lang/Object;

    check-cast v12, Ljava/lang/Throwable;

    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V

    move-object v3, v11

    const-wide/16 v15, -0x1

    goto/16 :goto_3

    :cond_2
    :goto_0
    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_6

    :cond_3
    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object v0, v1, Lcom/adapty/internal/utils/UtilsKt$retryIfNecessary$2;->L$0:Ljava/lang/Object;

    check-cast v0, LA90;

    iget-object v0, v1, Lcom/adapty/internal/utils/UtilsKt$retryIfNecessary$2;->L$1:Ljava/lang/Object;

    move-object v12, v0

    check-cast v12, Ljava/lang/Throwable;

    iget-wide v13, v1, Lcom/adapty/internal/utils/UtilsKt$retryIfNecessary$2;->J$0:J

    instance-of v0, v12, Lcom/adapty/errors/AdaptyError;

    if-eqz v0, :cond_10

    const-wide/16 v15, -0x1

    iget-wide v3, v1, Lcom/adapty/internal/utils/UtilsKt$retryIfNecessary$2;->$maxAttemptCount:J

    const-wide/16 v17, 0x0

    cmp-long v0, v17, v3

    if-gtz v0, :cond_4

    cmp-long v0, v3, v13

    if-gtz v0, :cond_4

    goto/16 :goto_7

    :cond_4
    instance-of v0, v12, Lcom/adapty/internal/data/cloud/Response$Error;

    if-eqz v0, :cond_6

    sget-object v0, Lcom/adapty/internal/data/models/NetConfig;->Companion:Lcom/adapty/internal/data/models/NetConfig$Companion;

    invoke-virtual {v0}, Lcom/adapty/internal/data/models/NetConfig$Companion;->getSWITCHING_STATUSES()Ljava/util/List;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    move-object v3, v12

    check-cast v3, Lcom/adapty/internal/data/cloud/Response$Error;

    invoke-virtual {v3}, Lcom/adapty/internal/data/cloud/Response$Error;->getBackendError()Lcom/adapty/internal/data/models/BackendError;

    move-result-object v4

    if-eqz v4, :cond_5

    invoke-virtual {v4}, Lcom/adapty/internal/data/models/BackendError;->getResponseCode()I

    move-result v4

    new-instance v11, Ljava/lang/Integer;

    invoke-direct {v11, v4}, Ljava/lang/Integer;-><init>(I)V

    goto :goto_1

    :cond_5
    move-object v11, v10

    :goto_1
    invoke-static {v0, v11}, Ltz;->L0(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_6

    sget-object v0, Lcom/adapty/internal/di/Dependencies;->INSTANCE:Lcom/adapty/internal/di/Dependencies;

    sget-object v2, LIF1;->a:LJF1;

    invoke-virtual {v2, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v2

    invoke-virtual {v0, v10, v2, v10}, Lcom/adapty/internal/di/Dependencies;->resolve(Ljava/lang/String;LXD0;Lte0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/adapty/internal/data/cloud/NetConfigManager;

    invoke-virtual {v3}, Lcom/adapty/internal/data/cloud/Response$Error;->getRequest()Lcom/adapty/internal/data/cloud/Request;

    move-result-object v2

    invoke-virtual {v2}, Lcom/adapty/internal/data/cloud/Request;->getBaseUrl()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Lcom/adapty/internal/data/cloud/NetConfigManager;->switch(Ljava/lang/String;)V

    goto/16 :goto_6

    :cond_6
    move-object v3, v12

    check-cast v3, Lcom/adapty/errors/AdaptyError;

    invoke-virtual {v3}, Lcom/adapty/errors/AdaptyError;->getAdaptyErrorCode()Lcom/adapty/errors/AdaptyErrorCode;

    move-result-object v0

    sget-object v4, Lcom/adapty/errors/AdaptyErrorCode;->SERVER_ERROR:Lcom/adapty/errors/AdaptyErrorCode;

    const-wide/16 v6, 0x7d0

    if-ne v0, v4, :cond_8

    iget-wide v3, v1, Lcom/adapty/internal/utils/UtilsKt$retryIfNecessary$2;->$maxAttemptCount:J

    cmp-long v0, v3, v15

    if-nez v0, :cond_7

    iget-object v0, v1, Lcom/adapty/internal/utils/UtilsKt$retryIfNecessary$2;->$getDelay:Lkotlin/jvm/functions/Function1;

    new-instance v3, Ljava/lang/Long;

    invoke-direct {v3, v13, v14}, Ljava/lang/Long;-><init>(J)V

    invoke-interface {v0, v3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v3

    iput-object v10, v1, Lcom/adapty/internal/utils/UtilsKt$retryIfNecessary$2;->L$0:Ljava/lang/Object;

    iput v9, v1, Lcom/adapty/internal/utils/UtilsKt$retryIfNecessary$2;->label:I

    invoke-static {v3, v4, v1}, LFB1;->Y(JLyF;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v2, :cond_f

    goto/16 :goto_4

    :cond_7
    iput-object v10, v1, Lcom/adapty/internal/utils/UtilsKt$retryIfNecessary$2;->L$0:Ljava/lang/Object;

    iput v8, v1, Lcom/adapty/internal/utils/UtilsKt$retryIfNecessary$2;->label:I

    invoke-static {v6, v7, v1}, LFB1;->Y(JLyF;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v2, :cond_f

    goto/16 :goto_4

    :cond_8
    invoke-virtual {v3}, Lcom/adapty/errors/AdaptyError;->getOriginalError()Ljava/lang/Throwable;

    move-result-object v0

    instance-of v0, v0, Ljava/io/IOException;

    const/4 v4, 0x0

    if-eqz v0, :cond_e

    :try_start_0
    sget-object v0, Lcom/adapty/internal/di/Dependencies;->INSTANCE:Lcom/adapty/internal/di/Dependencies;

    const-class v8, Lcom/adapty/internal/utils/ConnectivityHelper;

    sget-object v13, LIF1;->a:LJF1;

    invoke-virtual {v13, v8}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v8

    invoke-virtual {v0, v10, v8, v10}, Lcom/adapty/internal/di/Dependencies;->resolve(Ljava/lang/String;LXD0;Lte0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/adapty/internal/utils/ConnectivityHelper;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception v0

    invoke-static {v0}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v0

    :goto_2
    instance-of v8, v0, LiI1;

    if-eqz v8, :cond_9

    move-object v0, v10

    :cond_9
    check-cast v0, Lcom/adapty/internal/utils/ConnectivityHelper;

    invoke-virtual {v3}, Lcom/adapty/errors/AdaptyError;->getOriginalError()Ljava/lang/Throwable;

    move-result-object v8

    check-cast v8, Ljava/io/IOException;

    invoke-static {v8}, Lcom/adapty/internal/utils/UtilsKt;->isServerUnreachableError(Ljava/io/IOException;)Z

    move-result v8

    invoke-virtual {v3}, Lcom/adapty/errors/AdaptyError;->getOriginalError()Ljava/lang/Throwable;

    move-result-object v3

    instance-of v3, v3, Ljava/net/UnknownHostException;

    if-eqz v0, :cond_a

    invoke-virtual {v0}, Lcom/adapty/internal/utils/ConnectivityHelper;->hasInternetConnectivity()Z

    move-result v13

    if-ne v13, v9, :cond_a

    move v4, v9

    :cond_a
    iput-object v12, v1, Lcom/adapty/internal/utils/UtilsKt$retryIfNecessary$2;->L$0:Ljava/lang/Object;

    iput-object v0, v1, Lcom/adapty/internal/utils/UtilsKt$retryIfNecessary$2;->L$1:Ljava/lang/Object;

    iput-boolean v8, v1, Lcom/adapty/internal/utils/UtilsKt$retryIfNecessary$2;->Z$0:Z

    iput v3, v1, Lcom/adapty/internal/utils/UtilsKt$retryIfNecessary$2;->I$0:I

    iput v4, v1, Lcom/adapty/internal/utils/UtilsKt$retryIfNecessary$2;->I$1:I

    const/4 v13, 0x3

    iput v13, v1, Lcom/adapty/internal/utils/UtilsKt$retryIfNecessary$2;->label:I

    invoke-static {v6, v7, v1}, LFB1;->Y(JLyF;)Ljava/lang/Object;

    move-result-object v6

    if-ne v6, v2, :cond_b

    goto :goto_4

    :cond_b
    move v7, v3

    move-object v3, v0

    move v0, v4

    :goto_3
    if-nez v8, :cond_d

    if-eqz v7, :cond_c

    if-eqz v0, :cond_c

    goto :goto_5

    :cond_c
    iget-wide v4, v1, Lcom/adapty/internal/utils/UtilsKt$retryIfNecessary$2;->$maxAttemptCount:J

    cmp-long v0, v4, v15

    if-nez v0, :cond_f

    if-eqz v3, :cond_f

    iput-object v10, v1, Lcom/adapty/internal/utils/UtilsKt$retryIfNecessary$2;->L$0:Ljava/lang/Object;

    iput-object v10, v1, Lcom/adapty/internal/utils/UtilsKt$retryIfNecessary$2;->L$1:Ljava/lang/Object;

    const/4 v11, 0x4

    iput v11, v1, Lcom/adapty/internal/utils/UtilsKt$retryIfNecessary$2;->label:I

    invoke-virtual {v3, v1}, Lcom/adapty/internal/utils/ConnectivityHelper;->waitForInternetConnectivity(LyF;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v2, :cond_f

    :goto_4
    return-object v2

    :cond_d
    :goto_5
    instance-of v0, v12, Lcom/adapty/internal/data/cloud/Response$Error;

    if-eqz v0, :cond_f

    sget-object v0, Lcom/adapty/internal/di/Dependencies;->INSTANCE:Lcom/adapty/internal/di/Dependencies;

    sget-object v2, LIF1;->a:LJF1;

    invoke-virtual {v2, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v2

    invoke-virtual {v0, v10, v2, v10}, Lcom/adapty/internal/di/Dependencies;->resolve(Ljava/lang/String;LXD0;Lte0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/adapty/internal/data/cloud/NetConfigManager;

    check-cast v12, Lcom/adapty/internal/data/cloud/Response$Error;

    invoke-virtual {v12}, Lcom/adapty/internal/data/cloud/Response$Error;->getRequest()Lcom/adapty/internal/data/cloud/Request;

    move-result-object v2

    invoke-virtual {v2}, Lcom/adapty/internal/data/cloud/Request;->getBaseUrl()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Lcom/adapty/internal/data/cloud/NetConfigManager;->switch(Ljava/lang/String;)V

    goto :goto_6

    :cond_e
    move v9, v4

    :cond_f
    :goto_6
    invoke-static {v9}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    :cond_10
    :goto_7
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object v0
.end method
