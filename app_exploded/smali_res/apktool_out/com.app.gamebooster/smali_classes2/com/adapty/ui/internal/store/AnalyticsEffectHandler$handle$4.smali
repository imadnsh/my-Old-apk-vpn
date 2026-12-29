.class final Lcom/adapty/ui/internal/store/AnalyticsEffectHandler$handle$4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/adapty/utils/ErrorCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/store/AnalyticsEffectHandler;->handle(Lcom/adapty/ui/internal/store/Effect;Lkotlin/jvm/functions/Function1;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Lcom/adapty/errors/AdaptyError;",
        "error",
        "LTi2;",
        "<anonymous>",
        "(Lcom/adapty/errors/AdaptyError;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation


# instance fields
.field final synthetic $effect:Lcom/adapty/ui/internal/store/Effect;

.field final synthetic this$0:Lcom/adapty/ui/internal/store/AnalyticsEffectHandler;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/store/AnalyticsEffectHandler;Lcom/adapty/ui/internal/store/Effect;)V
    .locals 0

    iput-object p1, p0, Lcom/adapty/ui/internal/store/AnalyticsEffectHandler$handle$4;->this$0:Lcom/adapty/ui/internal/store/AnalyticsEffectHandler;

    iput-object p2, p0, Lcom/adapty/ui/internal/store/AnalyticsEffectHandler$handle$4;->$effect:Lcom/adapty/ui/internal/store/Effect;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onResult(Lcom/adapty/errors/AdaptyError;)V
    .locals 4

    if-eqz p1, :cond_0

    .line 2
    sget-object v0, Lcom/adapty/utils/AdaptyLogLevel;->ERROR:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance v1, Lcom/adapty/ui/internal/store/AnalyticsEffectHandler$handle$4$onResult$1;

    iget-object v2, p0, Lcom/adapty/ui/internal/store/AnalyticsEffectHandler$handle$4;->this$0:Lcom/adapty/ui/internal/store/AnalyticsEffectHandler;

    iget-object v3, p0, Lcom/adapty/ui/internal/store/AnalyticsEffectHandler$handle$4;->$effect:Lcom/adapty/ui/internal/store/Effect;

    invoke-direct {v1, v2, v3, p1}, Lcom/adapty/ui/internal/store/AnalyticsEffectHandler$handle$4$onResult$1;-><init>(Lcom/adapty/ui/internal/store/AnalyticsEffectHandler;Lcom/adapty/ui/internal/store/Effect;Lcom/adapty/errors/AdaptyError;)V

    invoke-static {v0, v1}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    return-void

    .line 3
    :cond_0
    sget-object p1, Lcom/adapty/utils/AdaptyLogLevel;->VERBOSE:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance v0, Lcom/adapty/ui/internal/store/AnalyticsEffectHandler$handle$4$onResult$2;

    iget-object v1, p0, Lcom/adapty/ui/internal/store/AnalyticsEffectHandler$handle$4;->this$0:Lcom/adapty/ui/internal/store/AnalyticsEffectHandler;

    iget-object v2, p0, Lcom/adapty/ui/internal/store/AnalyticsEffectHandler$handle$4;->$effect:Lcom/adapty/ui/internal/store/Effect;

    invoke-direct {v0, v1, v2}, Lcom/adapty/ui/internal/store/AnalyticsEffectHandler$handle$4$onResult$2;-><init>(Lcom/adapty/ui/internal/store/AnalyticsEffectHandler;Lcom/adapty/ui/internal/store/Effect;)V

    invoke-static {p1, v0}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    return-void
.end method

.method public bridge synthetic onResult(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/adapty/errors/AdaptyError;

    invoke-virtual {p0, p1}, Lcom/adapty/ui/internal/store/AnalyticsEffectHandler$handle$4;->onResult(Lcom/adapty/errors/AdaptyError;)V

    return-void
.end method
