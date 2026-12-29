.class final Lcom/adapty/ui/internal/store/ObserverModeEffectHandler$handle$3$invoke$2;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation runtime LdM;
    c = "com.adapty.ui.internal.store.ObserverModeEffectHandler$handle$3$invoke$2"
    f = "ObserverModeEffectHandler.kt"
    l = {}
    m = "invokeSuspend"
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/store/ObserverModeEffectHandler$handle$3;->invoke()V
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
.field final synthetic $dispatch:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation
.end field

.field final synthetic $effect:Lcom/adapty/ui/internal/store/Effect;

.field label:I


# direct methods
.method public constructor <init>(Lkotlin/jvm/functions/Function1;Lcom/adapty/ui/internal/store/Effect;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1;",
            "Lcom/adapty/ui/internal/store/Effect;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/store/ObserverModeEffectHandler$handle$3$invoke$2;->$dispatch:Lkotlin/jvm/functions/Function1;

    iput-object p2, p0, Lcom/adapty/ui/internal/store/ObserverModeEffectHandler$handle$3$invoke$2;->$effect:Lcom/adapty/ui/internal/store/Effect;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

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

    new-instance p1, Lcom/adapty/ui/internal/store/ObserverModeEffectHandler$handle$3$invoke$2;

    iget-object v0, p0, Lcom/adapty/ui/internal/store/ObserverModeEffectHandler$handle$3$invoke$2;->$dispatch:Lkotlin/jvm/functions/Function1;

    iget-object v1, p0, Lcom/adapty/ui/internal/store/ObserverModeEffectHandler$handle$3$invoke$2;->$effect:Lcom/adapty/ui/internal/store/Effect;

    invoke-direct {p1, v0, v1, p2}, Lcom/adapty/ui/internal/store/ObserverModeEffectHandler$handle$3$invoke$2;-><init>(Lkotlin/jvm/functions/Function1;Lcom/adapty/ui/internal/store/Effect;LyF;)V

    return-object p1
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
    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/store/ObserverModeEffectHandler$handle$3$invoke$2;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lcom/adapty/ui/internal/store/ObserverModeEffectHandler$handle$3$invoke$2;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lcom/adapty/ui/internal/store/ObserverModeEffectHandler$handle$3$invoke$2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/store/ObserverModeEffectHandler$handle$3$invoke$2;->invoke(LSG;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    sget-object v0, LTG;->a:LTG;

    iget v0, p0, Lcom/adapty/ui/internal/store/ObserverModeEffectHandler$handle$3$invoke$2;->label:I

    if-nez v0, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/adapty/ui/internal/store/ObserverModeEffectHandler$handle$3$invoke$2;->$dispatch:Lkotlin/jvm/functions/Function1;

    new-instance v0, Lcom/adapty/ui/internal/store/Message$ObserverPurchaseFinished;

    iget-object v1, p0, Lcom/adapty/ui/internal/store/ObserverModeEffectHandler$handle$3$invoke$2;->$effect:Lcom/adapty/ui/internal/store/Effect;

    check-cast v1, Lcom/adapty/ui/internal/store/Effect$InitiateObserverModePurchase;

    invoke-virtual {v1}, Lcom/adapty/ui/internal/store/Effect$InitiateObserverModePurchase;->getProduct()Lcom/adapty/models/AdaptyPaywallProduct;

    move-result-object v1

    invoke-direct {v0, v1}, Lcom/adapty/ui/internal/store/Message$ObserverPurchaseFinished;-><init>(Lcom/adapty/models/AdaptyPaywallProduct;)V

    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
