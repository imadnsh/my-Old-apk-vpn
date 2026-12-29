.class final Lcom/adapty/ui/internal/store/ObserverModeEffectHandler$handle$3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$PurchaseFinishCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/store/ObserverModeEffectHandler;->handle(Lcom/adapty/ui/internal/store/Effect;Lkotlin/jvm/functions/Function1;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "LTi2;",
        "<anonymous>",
        "()V"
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

.field final synthetic this$0:Lcom/adapty/ui/internal/store/ObserverModeEffectHandler;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/store/ObserverModeEffectHandler;Lkotlin/jvm/functions/Function1;Lcom/adapty/ui/internal/store/Effect;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/store/ObserverModeEffectHandler;",
            "Lkotlin/jvm/functions/Function1;",
            "Lcom/adapty/ui/internal/store/Effect;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/store/ObserverModeEffectHandler$handle$3;->this$0:Lcom/adapty/ui/internal/store/ObserverModeEffectHandler;

    iput-object p2, p0, Lcom/adapty/ui/internal/store/ObserverModeEffectHandler$handle$3;->$dispatch:Lkotlin/jvm/functions/Function1;

    iput-object p3, p0, Lcom/adapty/ui/internal/store/ObserverModeEffectHandler$handle$3;->$effect:Lcom/adapty/ui/internal/store/Effect;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()V
    .locals 5

    sget-object v0, Lcom/adapty/utils/AdaptyLogLevel;->VERBOSE:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance v1, Lcom/adapty/ui/internal/store/ObserverModeEffectHandler$handle$3$invoke$1;

    iget-object v2, p0, Lcom/adapty/ui/internal/store/ObserverModeEffectHandler$handle$3;->this$0:Lcom/adapty/ui/internal/store/ObserverModeEffectHandler;

    invoke-direct {v1, v2}, Lcom/adapty/ui/internal/store/ObserverModeEffectHandler$handle$3$invoke$1;-><init>(Lcom/adapty/ui/internal/store/ObserverModeEffectHandler;)V

    invoke-static {v0, v1}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    iget-object v0, p0, Lcom/adapty/ui/internal/store/ObserverModeEffectHandler$handle$3;->this$0:Lcom/adapty/ui/internal/store/ObserverModeEffectHandler;

    invoke-static {v0}, Lcom/adapty/ui/internal/store/ObserverModeEffectHandler;->access$getScope$p(Lcom/adapty/ui/internal/store/ObserverModeEffectHandler;)LSG;

    move-result-object v0

    new-instance v1, Lcom/adapty/ui/internal/store/ObserverModeEffectHandler$handle$3$invoke$2;

    iget-object v2, p0, Lcom/adapty/ui/internal/store/ObserverModeEffectHandler$handle$3;->$dispatch:Lkotlin/jvm/functions/Function1;

    iget-object v3, p0, Lcom/adapty/ui/internal/store/ObserverModeEffectHandler$handle$3;->$effect:Lcom/adapty/ui/internal/store/Effect;

    const/4 v4, 0x0

    invoke-direct {v1, v2, v3, v4}, Lcom/adapty/ui/internal/store/ObserverModeEffectHandler$handle$3$invoke$2;-><init>(Lkotlin/jvm/functions/Function1;Lcom/adapty/ui/internal/store/Effect;LyF;)V

    const/4 v2, 0x3

    invoke-static {v0, v4, v4, v1, v2}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    return-void
.end method
