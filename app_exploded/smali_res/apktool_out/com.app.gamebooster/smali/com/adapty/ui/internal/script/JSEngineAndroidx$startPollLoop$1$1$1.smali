.class final Lcom/adapty/ui/internal/script/JSEngineAndroidx$startPollLoop$1$1$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements LHe0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/script/JSEngineAndroidx$startPollLoop$1$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LEI0;",
        "LHe0;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0016\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0008\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0006\u0010\u0007"
    }
    d2 = {
        "",
        "promiseId",
        "",
        "result",
        "error",
        "LTi2;",
        "invoke",
        "(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;)V",
        "<anonymous>"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/adapty/ui/internal/script/JSEngineAndroidx;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/script/JSEngineAndroidx;)V
    .locals 0

    iput-object p1, p0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$startPollLoop$1$1$1;->this$0:Lcom/adapty/ui/internal/script/JSEngineAndroidx;

    const/4 p1, 0x3

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/String;

    check-cast p3, Ljava/lang/String;

    invoke-virtual {p0, p1, p2, p3}, Lcom/adapty/ui/internal/script/JSEngineAndroidx$startPollLoop$1$1$1;->invoke(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;)V
    .locals 2

    const-string v0, "promiseId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    const-string v0, "_resolveJsPromise(\'"

    if-eqz p3, :cond_0

    .line 3
    iget-object p2, p0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$startPollLoop$1$1$1;->this$0:Lcom/adapty/ui/internal/script/JSEngineAndroidx;

    invoke-static {p2}, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->access$getGson$p(Lcom/adapty/ui/internal/script/JSEngineAndroidx;)LTi0;

    move-result-object p2

    invoke-virtual {p2, p3}, LTi0;->j(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p2

    const-string p3, "\', null, "

    const-string v1, ");"

    .line 4
    invoke-static {v0, p1, p3, p2, v1}, LLz;->k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    goto :goto_0

    .line 5
    :cond_0
    iget-object p3, p0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$startPollLoop$1$1$1;->this$0:Lcom/adapty/ui/internal/script/JSEngineAndroidx;

    invoke-static {p3}, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->access$getGson$p(Lcom/adapty/ui/internal/script/JSEngineAndroidx;)LTi0;

    move-result-object p3

    invoke-virtual {p3, p2}, LTi0;->j(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p2

    const-string p3, "\', "

    const-string v1, ", null);"

    .line 6
    invoke-static {v0, p1, p3, p2, v1}, LLz;->k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 7
    :goto_0
    iget-object p2, p0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$startPollLoop$1$1$1;->this$0:Lcom/adapty/ui/internal/script/JSEngineAndroidx;

    invoke-static {p2}, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->access$getJsIsolate$p(Lcom/adapty/ui/internal/script/JSEngineAndroidx;)LwA0;

    move-result-object p2

    if-eqz p2, :cond_1

    invoke-virtual {p2, p1}, LwA0;->g(Ljava/lang/String;)Lcom/google/common/util/concurrent/ListenableFuture;

    :cond_1
    return-void
.end method
