.class public final Lcom/adapty/ui/internal/script/JSEngineAndroidx$Companion;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adapty/ui/internal/script/JSEngineAndroidx;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\'\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00080\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\t\u0010\nJ/\u0010\u000c\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00080\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0008H\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u000c\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010\u0010R\u0016\u0010\u0011\u001a\u00020\u00088\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010\u0012R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010\u0014\u0082\u0002\u0004\n\u0002\u0008\u0019\u00a8\u0006\u0015"
    }
    d2 = {
        "Lcom/adapty/ui/internal/script/JSEngineAndroidx$Companion;",
        "",
        "<init>",
        "()V",
        "Landroid/content/Context;",
        "context",
        "Lkotlin/Pair;",
        "LCA0;",
        "",
        "acquireSandbox",
        "(Landroid/content/Context;LyF;)Ljava/lang/Object;",
        "failedGeneration",
        "reconnectSandbox",
        "(Landroid/content/Context;JLyF;)Ljava/lang/Object;",
        "Lkotlinx/coroutines/sync/Mutex;",
        "sandboxMutex",
        "Lkotlinx/coroutines/sync/Mutex;",
        "sharedGeneration",
        "J",
        "sharedSandbox",
        "LCA0;",
        "adapty-ui_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/adapty/ui/internal/script/JSEngineAndroidx$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final acquireSandbox(Landroid/content/Context;LyF;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p2, Lcom/adapty/ui/internal/script/JSEngineAndroidx$Companion$acquireSandbox$1;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$Companion$acquireSandbox$1;

    iget v1, v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$Companion$acquireSandbox$1;->label:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$Companion$acquireSandbox$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$Companion$acquireSandbox$1;

    invoke-direct {v0, p0, p2}, Lcom/adapty/ui/internal/script/JSEngineAndroidx$Companion$acquireSandbox$1;-><init>(Lcom/adapty/ui/internal/script/JSEngineAndroidx$Companion;LyF;)V

    :goto_0
    iget-object p2, v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$Companion$acquireSandbox$1;->result:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$Companion$acquireSandbox$1;->label:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    const/4 v5, 0x0

    if-eqz v2, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p1, v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$Companion$acquireSandbox$1;->L$0:Ljava/lang/Object;

    check-cast p1, Lkotlinx/coroutines/sync/Mutex;

    :try_start_0
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_4

    :catchall_0
    move-exception p2

    goto/16 :goto_5

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object p1, v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$Companion$acquireSandbox$1;->L$1:Ljava/lang/Object;

    check-cast p1, Lkotlinx/coroutines/sync/Mutex;

    iget-object v2, v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$Companion$acquireSandbox$1;->L$0:Ljava/lang/Object;

    check-cast v2, Landroid/content/Context;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    move-object p2, p1

    move-object p1, v2

    goto :goto_1

    :cond_3
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    invoke-static {}, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->access$getSandboxMutex$cp()Lkotlinx/coroutines/sync/Mutex;

    move-result-object p2

    iput-object p1, v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$Companion$acquireSandbox$1;->L$0:Ljava/lang/Object;

    iput-object p2, v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$Companion$acquireSandbox$1;->L$1:Ljava/lang/Object;

    iput v4, v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$Companion$acquireSandbox$1;->label:I

    check-cast p2, Lj41;

    invoke-virtual {p2, v0}, Lj41;->e(LyF;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v1, :cond_4

    goto :goto_3

    :cond_4
    :goto_1
    :try_start_1
    invoke-static {}, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->access$getSharedSandbox$cp()LCA0;

    move-result-object v2

    if-eqz v2, :cond_5

    invoke-static {}, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->access$getSharedGeneration$cp()J

    move-result-wide v0

    new-instance p1, Ljava/lang/Long;

    invoke-direct {p1, v0, v1}, Ljava/lang/Long;-><init>(J)V

    new-instance v0, Lkotlin/Pair;

    invoke-direct {v0, v2, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    check-cast p2, Lj41;

    invoke-virtual {p2, v5}, Lj41;->g(Ljava/lang/Object;)V

    return-object v0

    :goto_2
    move-object v6, p2

    move-object p2, p1

    move-object p1, v6

    goto :goto_5

    :catchall_1
    move-exception p1

    goto :goto_2

    :cond_5
    :try_start_2
    invoke-static {p1}, LCA0;->c(Landroid/content/Context;)Lyt;

    move-result-object p1

    iput-object p2, v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$Companion$acquireSandbox$1;->L$0:Ljava/lang/Object;

    iput-object v5, v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$Companion$acquireSandbox$1;->L$1:Ljava/lang/Object;

    iput v3, v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$Companion$acquireSandbox$1;->label:I

    invoke-static {p1, v0}, Lcom/adapty/ui/internal/script/ListenableFutureAwaitKt;->await(Lcom/google/common/util/concurrent/ListenableFuture;LyF;)Ljava/lang/Object;

    move-result-object p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    if-ne p1, v1, :cond_6

    :goto_3
    return-object v1

    :cond_6
    move-object v6, p2

    move-object p2, p1

    move-object p1, v6

    :goto_4
    :try_start_3
    check-cast p2, LCA0;

    invoke-static {p2}, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->access$setSharedSandbox$cp(LCA0;)V

    invoke-static {}, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->access$getSharedGeneration$cp()J

    move-result-wide v0

    new-instance v2, Ljava/lang/Long;

    invoke-direct {v2, v0, v1}, Ljava/lang/Long;-><init>(J)V

    new-instance v0, Lkotlin/Pair;

    invoke-direct {v0, p2, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    check-cast p1, Lj41;

    invoke-virtual {p1, v5}, Lj41;->g(Ljava/lang/Object;)V

    return-object v0

    :goto_5
    check-cast p1, Lj41;

    invoke-virtual {p1, v5}, Lj41;->g(Ljava/lang/Object;)V

    throw p2
.end method

.method public final reconnectSandbox(Landroid/content/Context;JLyF;)Ljava/lang/Object;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "J",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p4, Lcom/adapty/ui/internal/script/JSEngineAndroidx$Companion$reconnectSandbox$1;

    if-eqz v0, :cond_0

    move-object v0, p4

    check-cast v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$Companion$reconnectSandbox$1;

    iget v1, v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$Companion$reconnectSandbox$1;->label:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$Companion$reconnectSandbox$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$Companion$reconnectSandbox$1;

    invoke-direct {v0, p0, p4}, Lcom/adapty/ui/internal/script/JSEngineAndroidx$Companion$reconnectSandbox$1;-><init>(Lcom/adapty/ui/internal/script/JSEngineAndroidx$Companion;LyF;)V

    :goto_0
    iget-object p4, v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$Companion$reconnectSandbox$1;->result:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$Companion$reconnectSandbox$1;->label:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    const/4 v5, 0x0

    if-eqz v2, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p1, v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$Companion$reconnectSandbox$1;->L$0:Ljava/lang/Object;

    check-cast p1, Lkotlinx/coroutines/sync/Mutex;

    :try_start_0
    invoke-static {p4}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_3

    :catchall_0
    move-exception p2

    goto/16 :goto_4

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-wide p2, v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$Companion$reconnectSandbox$1;->J$0:J

    iget-object p1, v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$Companion$reconnectSandbox$1;->L$1:Ljava/lang/Object;

    check-cast p1, Lkotlinx/coroutines/sync/Mutex;

    iget-object v2, v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$Companion$reconnectSandbox$1;->L$0:Ljava/lang/Object;

    check-cast v2, Landroid/content/Context;

    invoke-static {p4}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    invoke-static {p4}, Luh0;->S(Ljava/lang/Object;)V

    invoke-static {}, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->access$getSandboxMutex$cp()Lkotlinx/coroutines/sync/Mutex;

    move-result-object p4

    iput-object p1, v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$Companion$reconnectSandbox$1;->L$0:Ljava/lang/Object;

    iput-object p4, v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$Companion$reconnectSandbox$1;->L$1:Ljava/lang/Object;

    iput-wide p2, v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$Companion$reconnectSandbox$1;->J$0:J

    iput v4, v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$Companion$reconnectSandbox$1;->label:I

    check-cast p4, Lj41;

    invoke-virtual {p4, v0}, Lj41;->e(LyF;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v1, :cond_4

    goto :goto_2

    :cond_4
    move-object v2, p1

    move-object p1, p4

    :goto_1
    :try_start_1
    invoke-static {}, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->access$getSharedGeneration$cp()J

    move-result-wide v6

    cmp-long p2, v6, p2

    if-eqz p2, :cond_5

    invoke-static {}, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->access$getSharedSandbox$cp()LCA0;

    move-result-object p2

    if-eqz p2, :cond_7

    invoke-static {}, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->access$getSharedGeneration$cp()J

    move-result-wide p3

    new-instance v0, Ljava/lang/Long;

    invoke-direct {v0, p3, p4}, Ljava/lang/Long;-><init>(J)V

    new-instance p3, Lkotlin/Pair;

    invoke-direct {p3, p2, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    check-cast p1, Lj41;

    invoke-virtual {p1, v5}, Lj41;->g(Ljava/lang/Object;)V

    return-object p3

    :cond_5
    :try_start_2
    invoke-static {}, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->access$getSharedSandbox$cp()LCA0;

    move-result-object p2

    if-eqz p2, :cond_6

    invoke-virtual {p2}, LCA0;->close()V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :catch_0
    :cond_6
    :try_start_3
    invoke-static {v5}, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->access$setSharedSandbox$cp(LCA0;)V

    invoke-static {}, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->access$getSharedGeneration$cp()J

    move-result-wide p2

    const-wide/16 v6, 0x1

    add-long/2addr p2, v6

    invoke-static {p2, p3}, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->access$setSharedGeneration$cp(J)V

    :cond_7
    invoke-static {v2}, LCA0;->c(Landroid/content/Context;)Lyt;

    move-result-object p2

    iput-object p1, v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$Companion$reconnectSandbox$1;->L$0:Ljava/lang/Object;

    iput-object v5, v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$Companion$reconnectSandbox$1;->L$1:Ljava/lang/Object;

    iput v3, v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$Companion$reconnectSandbox$1;->label:I

    invoke-static {p2, v0}, Lcom/adapty/ui/internal/script/ListenableFutureAwaitKt;->await(Lcom/google/common/util/concurrent/ListenableFuture;LyF;)Ljava/lang/Object;

    move-result-object p4

    if-ne p4, v1, :cond_8

    :goto_2
    return-object v1

    :cond_8
    :goto_3
    check-cast p4, LCA0;

    invoke-static {p4}, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->access$setSharedSandbox$cp(LCA0;)V

    invoke-static {}, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->access$getSharedGeneration$cp()J

    move-result-wide p2

    new-instance v0, Ljava/lang/Long;

    invoke-direct {v0, p2, p3}, Ljava/lang/Long;-><init>(J)V

    new-instance p2, Lkotlin/Pair;

    invoke-direct {p2, p4, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    check-cast p1, Lj41;

    invoke-virtual {p1, v5}, Lj41;->g(Ljava/lang/Object;)V

    return-object p2

    :goto_4
    check-cast p1, Lj41;

    invoke-virtual {p1, v5}, Lj41;->g(Ljava/lang/Object;)V

    throw p2
.end method
