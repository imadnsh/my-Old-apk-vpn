.class final Lcom/adapty/ui/internal/store/PurchaseEffectHandler$handle$3$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/adapty/utils/ResultCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/store/PurchaseEffectHandler;->handle(Lcom/adapty/ui/internal/store/Effect;Lkotlin/jvm/functions/Function1;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/adapty/utils/ResultCallback<",
        "Lcom/adapty/models/AdaptyPurchaseResult;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0004\u001a\u00020\u00032\u000c\u0010\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0004\u0010\u0005"
    }
    d2 = {
        "Lcom/adapty/utils/AdaptyResult;",
        "Lcom/adapty/models/AdaptyPurchaseResult;",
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
.field final synthetic $dispatch:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation
.end field

.field final synthetic $effect:Lcom/adapty/ui/internal/store/Effect;

.field final synthetic this$0:Lcom/adapty/ui/internal/store/PurchaseEffectHandler;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/store/PurchaseEffectHandler;Lkotlin/jvm/functions/Function1;Lcom/adapty/ui/internal/store/Effect;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/store/PurchaseEffectHandler;",
            "Lkotlin/jvm/functions/Function1;",
            "Lcom/adapty/ui/internal/store/Effect;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/store/PurchaseEffectHandler$handle$3$1;->this$0:Lcom/adapty/ui/internal/store/PurchaseEffectHandler;

    iput-object p2, p0, Lcom/adapty/ui/internal/store/PurchaseEffectHandler$handle$3$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    iput-object p3, p0, Lcom/adapty/ui/internal/store/PurchaseEffectHandler$handle$3$1;->$effect:Lcom/adapty/ui/internal/store/Effect;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onResult(Lcom/adapty/utils/AdaptyResult;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/utils/AdaptyResult<",
            "Lcom/adapty/models/AdaptyPurchaseResult;",
            ">;)V"
        }
    .end annotation

    const-string v0, "result"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lcom/adapty/ui/internal/store/PurchaseEffectHandler$handle$3$1;->this$0:Lcom/adapty/ui/internal/store/PurchaseEffectHandler;

    invoke-static {v0}, Lcom/adapty/ui/internal/store/PurchaseEffectHandler;->access$getScope$p(Lcom/adapty/ui/internal/store/PurchaseEffectHandler;)LSG;

    move-result-object v0

    new-instance v1, Lcom/adapty/ui/internal/store/PurchaseEffectHandler$handle$3$1$onResult$1;

    iget-object v2, p0, Lcom/adapty/ui/internal/store/PurchaseEffectHandler$handle$3$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    iget-object v4, p0, Lcom/adapty/ui/internal/store/PurchaseEffectHandler$handle$3$1;->$effect:Lcom/adapty/ui/internal/store/Effect;

    iget-object v5, p0, Lcom/adapty/ui/internal/store/PurchaseEffectHandler$handle$3$1;->this$0:Lcom/adapty/ui/internal/store/PurchaseEffectHandler;

    const/4 v6, 0x0

    move-object v3, p1

    invoke-direct/range {v1 .. v6}, Lcom/adapty/ui/internal/store/PurchaseEffectHandler$handle$3$1$onResult$1;-><init>(Lkotlin/jvm/functions/Function1;Lcom/adapty/utils/AdaptyResult;Lcom/adapty/ui/internal/store/Effect;Lcom/adapty/ui/internal/store/PurchaseEffectHandler;LyF;)V

    const/4 p1, 0x3

    const/4 v2, 0x0

    invoke-static {v0, v2, v2, v1, p1}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    return-void
.end method

.method public bridge synthetic onResult(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/adapty/utils/AdaptyResult;

    invoke-virtual {p0, p1}, Lcom/adapty/ui/internal/store/PurchaseEffectHandler$handle$3$1;->onResult(Lcom/adapty/utils/AdaptyResult;)V

    return-void
.end method
