.class final Lcom/adapty/ui/internal/script/JSEngineAndroidx$startPollLoop$1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation runtime LdM;
    c = "com.adapty.ui.internal.script.JSEngineAndroidx$startPollLoop$1"
    f = "JSEngineAndroidx.kt"
    l = {
        0x94,
        0x96,
        0xa3,
        0xa7
    }
    m = "invokeSuspend"
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/script/JSEngineAndroidx;->startPollLoop()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LP32;",
        "Lkotlin/jvm/functions/Function2;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LSG;",
        "LTi2;",
        "<anonymous>",
        "(LSG;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation


# instance fields
.field J$0:J

.field private synthetic L$0:Ljava/lang/Object;

.field label:I

.field final synthetic this$0:Lcom/adapty/ui/internal/script/JSEngineAndroidx;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/script/JSEngineAndroidx;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/script/JSEngineAndroidx;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$startPollLoop$1;->this$0:Lcom/adapty/ui/internal/script/JSEngineAndroidx;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "LyF;",
            ")",
            "LyF;"
        }
    .end annotation

    new-instance v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$startPollLoop$1;

    iget-object v1, p0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$startPollLoop$1;->this$0:Lcom/adapty/ui/internal/script/JSEngineAndroidx;

    invoke-direct {v0, v1, p2}, Lcom/adapty/ui/internal/script/JSEngineAndroidx$startPollLoop$1;-><init>(Lcom/adapty/ui/internal/script/JSEngineAndroidx;LyF;)V

    iput-object p1, v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$startPollLoop$1;->L$0:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(LSG;LyF;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LSG;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/script/JSEngineAndroidx$startPollLoop$1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lcom/adapty/ui/internal/script/JSEngineAndroidx$startPollLoop$1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lcom/adapty/ui/internal/script/JSEngineAndroidx$startPollLoop$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/script/JSEngineAndroidx$startPollLoop$1;->invoke(LSG;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$startPollLoop$1;->label:I

    sget-object v2, LTi2;->a:LTi2;

    const/4 v3, 0x4

    const/4 v4, 0x3

    const/4 v5, 0x2

    const/4 v6, 0x1

    const/4 v7, 0x0

    if-eqz v1, :cond_4

    if-eq v1, v6, :cond_3

    if-eq v1, v5, :cond_2

    if-eq v1, v4, :cond_1

    if-ne v1, v3, :cond_0

    iget-object v1, p0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$startPollLoop$1;->L$0:Ljava/lang/Object;

    check-cast v1, LSG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    return-object v2

    :cond_2
    iget-wide v8, p0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$startPollLoop$1;->J$0:J

    iget-object v1, p0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$startPollLoop$1;->L$0:Ljava/lang/Object;

    check-cast v1, LSG;

    :try_start_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    goto/16 :goto_3

    :cond_3
    iget-wide v8, p0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$startPollLoop$1;->J$0:J

    iget-object v1, p0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$startPollLoop$1;->L$0:Ljava/lang/Object;

    check-cast v1, LSG;

    :try_start_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_1

    :cond_4
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$startPollLoop$1;->L$0:Ljava/lang/Object;

    check-cast p1, LSG;

    move-object v1, p1

    :cond_5
    :goto_0
    invoke-static {v1}, LZI;->F(LSG;)Z

    move-result p1

    if-eqz p1, :cond_a

    iget-object p1, p0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$startPollLoop$1;->this$0:Lcom/adapty/ui/internal/script/JSEngineAndroidx;

    invoke-static {p1}, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->access$getSandboxGeneration$p(Lcom/adapty/ui/internal/script/JSEngineAndroidx;)J

    move-result-wide v8

    :try_start_2
    iget-object p1, p0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$startPollLoop$1;->this$0:Lcom/adapty/ui/internal/script/JSEngineAndroidx;

    invoke-static {p1}, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->access$getJsIsolate$p(Lcom/adapty/ui/internal/script/JSEngineAndroidx;)LwA0;

    move-result-object p1

    if-eqz p1, :cond_7

    const-string v10, "__nextRpc()"

    invoke-virtual {p1, v10}, LwA0;->g(Ljava/lang/String;)Lcom/google/common/util/concurrent/ListenableFuture;

    move-result-object p1

    if-eqz p1, :cond_7

    iput-object v1, p0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$startPollLoop$1;->L$0:Ljava/lang/Object;

    iput-wide v8, p0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$startPollLoop$1;->J$0:J

    iput v6, p0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$startPollLoop$1;->label:I

    invoke-static {p1, p0}, Lcom/adapty/ui/internal/script/ListenableFutureAwaitKt;->await(Lcom/google/common/util/concurrent/ListenableFuture;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_6

    goto :goto_4

    :cond_6
    :goto_1
    check-cast p1, Ljava/lang/String;

    goto :goto_2

    :cond_7
    move-object p1, v7

    :goto_2
    if-eqz p1, :cond_5

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v10

    if-nez v10, :cond_8

    goto :goto_0

    :cond_8
    const-string v10, "null"

    invoke-virtual {p1, v10}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_5

    sget-object v10, LJU;->a:LAP;

    sget-object v10, LlV0;->a:Lqj0;

    new-instance v11, Lcom/adapty/ui/internal/script/JSEngineAndroidx$startPollLoop$1$1;

    iget-object v12, p0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$startPollLoop$1;->this$0:Lcom/adapty/ui/internal/script/JSEngineAndroidx;

    invoke-direct {v11, v12, p1, v7}, Lcom/adapty/ui/internal/script/JSEngineAndroidx$startPollLoop$1$1;-><init>(Lcom/adapty/ui/internal/script/JSEngineAndroidx;Ljava/lang/String;LyF;)V

    iput-object v1, p0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$startPollLoop$1;->L$0:Ljava/lang/Object;

    iput-wide v8, p0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$startPollLoop$1;->J$0:J

    iput v5, p0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$startPollLoop$1;->label:I

    invoke-static {v10, v11, p0}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    if-ne p1, v0, :cond_5

    goto :goto_4

    :goto_3
    invoke-static {p1}, Lcom/adapty/ui/internal/script/JSEngineAndroidxKt;->isSandboxDead(Ljava/lang/Throwable;)Z

    move-result v10

    if-eqz v10, :cond_9

    sget-object v1, Lcom/adapty/utils/AdaptyLogLevel;->WARN:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance v3, Lcom/adapty/ui/internal/script/JSEngineAndroidx$startPollLoop$1$2;

    invoke-direct {v3, p1}, Lcom/adapty/ui/internal/script/JSEngineAndroidx$startPollLoop$1$2;-><init>(Ljava/lang/Exception;)V

    invoke-static {v1, v3}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    iget-object p1, p0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$startPollLoop$1;->this$0:Lcom/adapty/ui/internal/script/JSEngineAndroidx;

    iput-object v7, p0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$startPollLoop$1;->L$0:Ljava/lang/Object;

    iput v4, p0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$startPollLoop$1;->label:I

    invoke-static {p1, v8, v9, p0}, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->access$reinitializeSandbox(Lcom/adapty/ui/internal/script/JSEngineAndroidx;JLyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_a

    goto :goto_4

    :cond_9
    sget-object v8, Lcom/adapty/utils/AdaptyLogLevel;->ERROR:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance v9, Lcom/adapty/ui/internal/script/JSEngineAndroidx$startPollLoop$1$3;

    invoke-direct {v9, p1}, Lcom/adapty/ui/internal/script/JSEngineAndroidx$startPollLoop$1$3;-><init>(Ljava/lang/Exception;)V

    invoke-static {v8, v9}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    iput-object v1, p0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$startPollLoop$1;->L$0:Ljava/lang/Object;

    iput v3, p0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$startPollLoop$1;->label:I

    const-wide/16 v8, 0x32

    invoke-static {v8, v9, p0}, LFB1;->Y(JLyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_5

    :goto_4
    return-object v0

    :cond_a
    return-object v2
.end method
