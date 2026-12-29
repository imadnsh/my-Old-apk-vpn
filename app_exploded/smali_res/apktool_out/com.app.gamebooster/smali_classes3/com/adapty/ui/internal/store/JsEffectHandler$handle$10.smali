.class final Lcom/adapty/ui/internal/store/JsEffectHandler$handle$10;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation runtime LdM;
    c = "com.adapty.ui.internal.store.JsEffectHandler$handle$10"
    f = "JsEffectHandler.kt"
    l = {
        0x58
    }
    m = "invokeSuspend"
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/store/JsEffectHandler;->handle(Lcom/adapty/ui/internal/store/Effect;Lkotlin/jvm/functions/Function1;)V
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
.field final synthetic $effect:Lcom/adapty/ui/internal/store/Effect;

.field label:I

.field final synthetic this$0:Lcom/adapty/ui/internal/store/JsEffectHandler;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/store/Effect;Lcom/adapty/ui/internal/store/JsEffectHandler;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/store/Effect;",
            "Lcom/adapty/ui/internal/store/JsEffectHandler;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/store/JsEffectHandler$handle$10;->$effect:Lcom/adapty/ui/internal/store/Effect;

    iput-object p2, p0, Lcom/adapty/ui/internal/store/JsEffectHandler$handle$10;->this$0:Lcom/adapty/ui/internal/store/JsEffectHandler;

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

    new-instance p1, Lcom/adapty/ui/internal/store/JsEffectHandler$handle$10;

    iget-object v0, p0, Lcom/adapty/ui/internal/store/JsEffectHandler$handle$10;->$effect:Lcom/adapty/ui/internal/store/Effect;

    iget-object v1, p0, Lcom/adapty/ui/internal/store/JsEffectHandler$handle$10;->this$0:Lcom/adapty/ui/internal/store/JsEffectHandler;

    invoke-direct {p1, v0, v1, p2}, Lcom/adapty/ui/internal/store/JsEffectHandler$handle$10;-><init>(Lcom/adapty/ui/internal/store/Effect;Lcom/adapty/ui/internal/store/JsEffectHandler;LyF;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/store/JsEffectHandler$handle$10;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lcom/adapty/ui/internal/store/JsEffectHandler$handle$10;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lcom/adapty/ui/internal/store/JsEffectHandler$handle$10;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/store/JsEffectHandler$handle$10;->invoke(LSG;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lcom/adapty/ui/internal/store/JsEffectHandler$handle$10;->label:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/adapty/ui/internal/store/JsEffectHandler$handle$10;->$effect:Lcom/adapty/ui/internal/store/Effect;

    move-object v1, p1

    check-cast v1, Lcom/adapty/ui/internal/store/Effect$SendSDKEvent;

    instance-of v3, v1, Lcom/adapty/ui/internal/store/Effect$SendSDKEvent$ProductsLoaded;

    if-eqz v3, :cond_2

    const-string p1, "{\"name\":\"productsLoaded\"}"

    goto :goto_0

    :cond_2
    instance-of v3, v1, Lcom/adapty/ui/internal/store/Effect$SendSDKEvent$WillPurchase;

    const-string v4, "}"

    if-eqz v3, :cond_3

    iget-object v1, p0, Lcom/adapty/ui/internal/store/JsEffectHandler$handle$10;->this$0:Lcom/adapty/ui/internal/store/JsEffectHandler;

    check-cast p1, Lcom/adapty/ui/internal/store/Effect$SendSDKEvent$WillPurchase;

    invoke-virtual {p1}, Lcom/adapty/ui/internal/store/Effect$SendSDKEvent$WillPurchase;->getProductId()Ljava/lang/String;

    move-result-object p1

    invoke-static {v1, p1}, Lcom/adapty/ui/internal/store/JsEffectHandler;->access$jsonString(Lcom/adapty/ui/internal/store/JsEffectHandler;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const-string v1, "{\"name\":\"willPurchase\",\"productId\":"

    invoke-static {v1, p1, v4}, Lvk;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    goto :goto_0

    :cond_3
    instance-of v3, v1, Lcom/adapty/ui/internal/store/Effect$SendSDKEvent$DidPurchase;

    if-eqz v3, :cond_4

    iget-object v1, p0, Lcom/adapty/ui/internal/store/JsEffectHandler$handle$10;->this$0:Lcom/adapty/ui/internal/store/JsEffectHandler;

    check-cast p1, Lcom/adapty/ui/internal/store/Effect$SendSDKEvent$DidPurchase;

    invoke-virtual {p1}, Lcom/adapty/ui/internal/store/Effect$SendSDKEvent$DidPurchase;->getProductId()Ljava/lang/String;

    move-result-object p1

    invoke-static {v1, p1}, Lcom/adapty/ui/internal/store/JsEffectHandler;->access$jsonString(Lcom/adapty/ui/internal/store/JsEffectHandler;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iget-object v1, p0, Lcom/adapty/ui/internal/store/JsEffectHandler$handle$10;->this$0:Lcom/adapty/ui/internal/store/JsEffectHandler;

    iget-object v3, p0, Lcom/adapty/ui/internal/store/JsEffectHandler$handle$10;->$effect:Lcom/adapty/ui/internal/store/Effect;

    check-cast v3, Lcom/adapty/ui/internal/store/Effect$SendSDKEvent$DidPurchase;

    invoke-virtual {v3}, Lcom/adapty/ui/internal/store/Effect$SendSDKEvent$DidPurchase;->getResult()Ljava/lang/String;

    move-result-object v3

    invoke-static {v1, v3}, Lcom/adapty/ui/internal/store/JsEffectHandler;->access$jsonString(Lcom/adapty/ui/internal/store/JsEffectHandler;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v3, "{\"name\":\"didPurchase\",\"productId\":"

    const-string v5, ",\"result\":"

    invoke-static {v3, p1, v5, v1, v4}, LLz;->k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    goto :goto_0

    :cond_4
    instance-of v3, v1, Lcom/adapty/ui/internal/store/Effect$SendSDKEvent$WillRestorePurchases;

    if-eqz v3, :cond_5

    const-string p1, "{\"name\":\"willRestorePurchases\"}"

    goto :goto_0

    :cond_5
    instance-of v1, v1, Lcom/adapty/ui/internal/store/Effect$SendSDKEvent$DidRestorePurchases;

    if-eqz v1, :cond_7

    iget-object v1, p0, Lcom/adapty/ui/internal/store/JsEffectHandler$handle$10;->this$0:Lcom/adapty/ui/internal/store/JsEffectHandler;

    check-cast p1, Lcom/adapty/ui/internal/store/Effect$SendSDKEvent$DidRestorePurchases;

    invoke-virtual {p1}, Lcom/adapty/ui/internal/store/Effect$SendSDKEvent$DidRestorePurchases;->getResult()Ljava/lang/String;

    move-result-object p1

    invoke-static {v1, p1}, Lcom/adapty/ui/internal/store/JsEffectHandler;->access$jsonString(Lcom/adapty/ui/internal/store/JsEffectHandler;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const-string v1, "{\"name\":\"didRestorePurchases\",\"result\":"

    invoke-static {v1, p1, v4}, Lvk;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    :goto_0
    iget-object v1, p0, Lcom/adapty/ui/internal/store/JsEffectHandler$handle$10;->this$0:Lcom/adapty/ui/internal/store/JsEffectHandler;

    invoke-static {v1}, Lcom/adapty/ui/internal/store/JsEffectHandler;->access$getStateHandler$p(Lcom/adapty/ui/internal/store/JsEffectHandler;)Lcom/adapty/ui/internal/script/StateHandler;

    move-result-object v1

    iput v2, p0, Lcom/adapty/ui/internal/store/JsEffectHandler$handle$10;->label:I

    invoke-interface {v1, p1, p0}, Lcom/adapty/ui/internal/script/StateHandler;->sendSDKEvent(Ljava/lang/String;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_6

    return-object v0

    :cond_6
    :goto_1
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :cond_7
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1
.end method
