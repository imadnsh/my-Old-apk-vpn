.class final Lcom/adapty/ui/internal/store/DataLoadingEffectHandler$handle$1$load$2$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/adapty/utils/ResultCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/store/DataLoadingEffectHandler$handle$1;->invokeSuspend$load(Lcom/adapty/models/AdaptyFlow;Lcom/adapty/ui/internal/store/DataLoadingEffectHandler;LyF;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/adapty/utils/ResultCallback<",
        "Ljava/util/List<",
        "+",
        "Lcom/adapty/models/AdaptyPaywallProduct;",
        ">;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0005\u0010\u0006"
    }
    d2 = {
        "Lcom/adapty/utils/AdaptyResult;",
        "",
        "Lcom/adapty/models/AdaptyPaywallProduct;",
        "result",
        "LTi2;",
        "<anonymous>",
        "(Lcom/adapty/utils/AdaptyResult;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation


# instance fields
.field final synthetic $continuation:Llu;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Llu;"
        }
    .end annotation
.end field

.field final synthetic this$0:Lcom/adapty/ui/internal/store/DataLoadingEffectHandler;


# direct methods
.method public constructor <init>(Llu;Lcom/adapty/ui/internal/store/DataLoadingEffectHandler;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llu;",
            "Lcom/adapty/ui/internal/store/DataLoadingEffectHandler;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler$handle$1$load$2$1;->$continuation:Llu;

    iput-object p2, p0, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler$handle$1$load$2$1;->this$0:Lcom/adapty/ui/internal/store/DataLoadingEffectHandler;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onResult(Lcom/adapty/utils/AdaptyResult;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/utils/AdaptyResult<",
            "Ljava/util/List<",
            "Lcom/adapty/models/AdaptyPaywallProduct;",
            ">;>;)V"
        }
    .end annotation

    const-string v0, "result"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    instance-of v0, p1, Lcom/adapty/utils/AdaptyResult$Success;

    if-eqz v0, :cond_0

    .line 3
    iget-object v0, p0, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler$handle$1$load$2$1;->$continuation:Llu;

    invoke-interface {v0, p1}, LyF;->resumeWith(Ljava/lang/Object;)V

    .line 4
    sget-object p1, Lcom/adapty/utils/AdaptyLogLevel;->VERBOSE:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance v0, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler$handle$1$load$2$1$onResult$1;

    iget-object v1, p0, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler$handle$1$load$2$1;->this$0:Lcom/adapty/ui/internal/store/DataLoadingEffectHandler;

    invoke-direct {v0, v1}, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler$handle$1$load$2$1$onResult$1;-><init>(Lcom/adapty/ui/internal/store/DataLoadingEffectHandler;)V

    invoke-static {p1, v0}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    return-void

    .line 5
    :cond_0
    instance-of v0, p1, Lcom/adapty/utils/AdaptyResult$Error;

    if-eqz v0, :cond_1

    .line 6
    iget-object v0, p0, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler$handle$1$load$2$1;->$continuation:Llu;

    invoke-interface {v0, p1}, LyF;->resumeWith(Ljava/lang/Object;)V

    .line 7
    sget-object v0, Lcom/adapty/utils/AdaptyLogLevel;->ERROR:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance v1, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler$handle$1$load$2$1$onResult$2;

    iget-object v2, p0, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler$handle$1$load$2$1;->this$0:Lcom/adapty/ui/internal/store/DataLoadingEffectHandler;

    invoke-direct {v1, v2, p1}, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler$handle$1$load$2$1$onResult$2;-><init>(Lcom/adapty/ui/internal/store/DataLoadingEffectHandler;Lcom/adapty/utils/AdaptyResult;)V

    invoke-static {v0, v1}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    :cond_1
    return-void
.end method

.method public bridge synthetic onResult(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/adapty/utils/AdaptyResult;

    invoke-virtual {p0, p1}, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler$handle$1$load$2$1;->onResult(Lcom/adapty/utils/AdaptyResult;)V

    return-void
.end method
