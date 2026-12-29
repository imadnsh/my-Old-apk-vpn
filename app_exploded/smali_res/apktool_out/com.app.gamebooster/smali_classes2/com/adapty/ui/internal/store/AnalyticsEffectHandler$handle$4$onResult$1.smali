.class final Lcom/adapty/ui/internal/store/AnalyticsEffectHandler$handle$4$onResult$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/store/AnalyticsEffectHandler$handle$4;->onResult(Lcom/adapty/errors/AdaptyError;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LEI0;",
        "Lte0;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n\u00a2\u0006\u0002\u0008\u0002"
    }
    d2 = {
        "<anonymous>",
        "",
        "invoke"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic $effect:Lcom/adapty/ui/internal/store/Effect;

.field final synthetic $error:Lcom/adapty/errors/AdaptyError;

.field final synthetic this$0:Lcom/adapty/ui/internal/store/AnalyticsEffectHandler;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/store/AnalyticsEffectHandler;Lcom/adapty/ui/internal/store/Effect;Lcom/adapty/errors/AdaptyError;)V
    .locals 0

    iput-object p1, p0, Lcom/adapty/ui/internal/store/AnalyticsEffectHandler$handle$4$onResult$1;->this$0:Lcom/adapty/ui/internal/store/AnalyticsEffectHandler;

    iput-object p2, p0, Lcom/adapty/ui/internal/store/AnalyticsEffectHandler$handle$4$onResult$1;->$effect:Lcom/adapty/ui/internal/store/Effect;

    iput-object p3, p0, Lcom/adapty/ui/internal/store/AnalyticsEffectHandler$handle$4$onResult$1;->$error:Lcom/adapty/errors/AdaptyError;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adapty/ui/internal/store/AnalyticsEffectHandler$handle$4$onResult$1;->invoke()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final invoke()Ljava/lang/String;
    .locals 6

    .line 2
    iget-object v0, p0, Lcom/adapty/ui/internal/store/AnalyticsEffectHandler$handle$4$onResult$1;->this$0:Lcom/adapty/ui/internal/store/AnalyticsEffectHandler;

    invoke-static {v0}, Lcom/adapty/ui/internal/store/AnalyticsEffectHandler;->access$getFlowKey$p(Lcom/adapty/ui/internal/store/AnalyticsEffectHandler;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, Lcom/adapty/ui/internal/store/AnalyticsEffectHandler$handle$4$onResult$1;->$effect:Lcom/adapty/ui/internal/store/Effect;

    check-cast v1, Lcom/adapty/ui/internal/store/Effect$LogFlowEvent;

    invoke-virtual {v1}, Lcom/adapty/ui/internal/store/Effect$LogFlowEvent;->getName()Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, Lcom/adapty/ui/internal/store/AnalyticsEffectHandler$handle$4$onResult$1;->$error:Lcom/adapty/errors/AdaptyError;

    invoke-virtual {v2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v2

    const-string v3, " logFlowEvent ("

    const-string v4, ") error: "

    .line 3
    const-string v5, "UI v4.0.2 error: "

    invoke-static {v5, v0, v3, v1, v4}, Lt92;->k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    .line 4
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
