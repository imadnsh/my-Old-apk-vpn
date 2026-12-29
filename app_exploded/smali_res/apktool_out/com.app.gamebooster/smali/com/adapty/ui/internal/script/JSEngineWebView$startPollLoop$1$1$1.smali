.class final Lcom/adapty/ui/internal/script/JSEngineWebView$startPollLoop$1$1$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements LHe0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/script/JSEngineWebView$startPollLoop$1$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
.field final synthetic this$0:Lcom/adapty/ui/internal/script/JSEngineWebView;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/script/JSEngineWebView;)V
    .locals 0

    iput-object p1, p0, Lcom/adapty/ui/internal/script/JSEngineWebView$startPollLoop$1$1$1;->this$0:Lcom/adapty/ui/internal/script/JSEngineWebView;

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

    invoke-virtual {p0, p1, p2, p3}, Lcom/adapty/ui/internal/script/JSEngineWebView$startPollLoop$1$1$1;->invoke(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;)V
    .locals 3

    const-string v0, "promiseId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lcom/adapty/ui/internal/script/JSEngineWebView$startPollLoop$1$1$1;->this$0:Lcom/adapty/ui/internal/script/JSEngineWebView;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "_resolveJsPromise("

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 3
    invoke-static {v0}, Lcom/adapty/ui/internal/script/JSEngineWebView;->access$getGson$p(Lcom/adapty/ui/internal/script/JSEngineWebView;)LTi0;

    move-result-object v2

    invoke-virtual {v2, p1}, LTi0;->j(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 4
    const-string p1, ", "

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    if-eqz p3, :cond_0

    .line 5
    invoke-static {v0}, Lcom/adapty/ui/internal/script/JSEngineWebView;->access$getGson$p(Lcom/adapty/ui/internal/script/JSEngineWebView;)LTi0;

    move-result-object p1

    invoke-virtual {p1, p3}, LTi0;->j(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/StringBuilder;

    const-string p3, "null, "

    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_0

    .line 6
    :cond_0
    invoke-static {v0}, Lcom/adapty/ui/internal/script/JSEngineWebView;->access$getGson$p(Lcom/adapty/ui/internal/script/JSEngineWebView;)LTi0;

    move-result-object p1

    invoke-virtual {p1, p2}, LTi0;->j(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, ", null"

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 7
    :goto_0
    const-string p1, ");"

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 8
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string p2, "toString(...)"

    invoke-static {p1, p2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    sget-object p2, LJU;->a:LAP;

    .line 10
    sget-object p2, LlV0;->a:Lqj0;

    .line 11
    new-instance p3, Lcom/adapty/ui/internal/script/JSEngineWebView$startPollLoop$1$1$1$1;

    iget-object v0, p0, Lcom/adapty/ui/internal/script/JSEngineWebView$startPollLoop$1$1$1;->this$0:Lcom/adapty/ui/internal/script/JSEngineWebView;

    const/4 v1, 0x0

    invoke-direct {p3, v0, p1, v1}, Lcom/adapty/ui/internal/script/JSEngineWebView$startPollLoop$1$1$1$1;-><init>(Lcom/adapty/ui/internal/script/JSEngineWebView;Ljava/lang/String;LyF;)V

    invoke-static {p2, p3}, Lth0;->T(LHG;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;

    return-void
.end method
