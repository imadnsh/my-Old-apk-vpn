.class final Lcom/adapty/ui/internal/store/JsEffectHandler$handle$1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation runtime LdM;
    c = "com.adapty.ui.internal.store.JsEffectHandler$handle$1"
    f = "JsEffectHandler.kt"
    l = {
        0x22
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

.field final synthetic $jsActions:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/element/Action;",
            ">;"
        }
    .end annotation
.end field

.field L$0:Ljava/lang/Object;

.field L$1:Ljava/lang/Object;

.field L$2:Ljava/lang/Object;

.field label:I

.field final synthetic this$0:Lcom/adapty/ui/internal/store/JsEffectHandler;


# direct methods
.method public constructor <init>(Ljava/util/List;Lcom/adapty/ui/internal/store/JsEffectHandler;Lcom/adapty/ui/internal/store/Effect;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/element/Action;",
            ">;",
            "Lcom/adapty/ui/internal/store/JsEffectHandler;",
            "Lcom/adapty/ui/internal/store/Effect;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/store/JsEffectHandler$handle$1;->$jsActions:Ljava/util/List;

    iput-object p2, p0, Lcom/adapty/ui/internal/store/JsEffectHandler$handle$1;->this$0:Lcom/adapty/ui/internal/store/JsEffectHandler;

    iput-object p3, p0, Lcom/adapty/ui/internal/store/JsEffectHandler$handle$1;->$effect:Lcom/adapty/ui/internal/store/Effect;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "LyF;",
            ")",
            "LyF;"
        }
    .end annotation

    new-instance p1, Lcom/adapty/ui/internal/store/JsEffectHandler$handle$1;

    iget-object v0, p0, Lcom/adapty/ui/internal/store/JsEffectHandler$handle$1;->$jsActions:Ljava/util/List;

    iget-object v1, p0, Lcom/adapty/ui/internal/store/JsEffectHandler$handle$1;->this$0:Lcom/adapty/ui/internal/store/JsEffectHandler;

    iget-object v2, p0, Lcom/adapty/ui/internal/store/JsEffectHandler$handle$1;->$effect:Lcom/adapty/ui/internal/store/Effect;

    invoke-direct {p1, v0, v1, v2, p2}, Lcom/adapty/ui/internal/store/JsEffectHandler$handle$1;-><init>(Ljava/util/List;Lcom/adapty/ui/internal/store/JsEffectHandler;Lcom/adapty/ui/internal/store/Effect;LyF;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/store/JsEffectHandler$handle$1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lcom/adapty/ui/internal/store/JsEffectHandler$handle$1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lcom/adapty/ui/internal/store/JsEffectHandler$handle$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/store/JsEffectHandler$handle$1;->invoke(LSG;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lcom/adapty/ui/internal/store/JsEffectHandler$handle$1;->label:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    iget-object v1, p0, Lcom/adapty/ui/internal/store/JsEffectHandler$handle$1;->L$2:Ljava/lang/Object;

    check-cast v1, Ljava/util/Iterator;

    iget-object v3, p0, Lcom/adapty/ui/internal/store/JsEffectHandler$handle$1;->L$1:Ljava/lang/Object;

    check-cast v3, Lcom/adapty/ui/internal/store/Effect;

    iget-object v4, p0, Lcom/adapty/ui/internal/store/JsEffectHandler$handle$1;->L$0:Ljava/lang/Object;

    check-cast v4, Lcom/adapty/ui/internal/store/JsEffectHandler;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/adapty/ui/internal/store/JsEffectHandler$handle$1;->$jsActions:Ljava/util/List;

    check-cast p1, Ljava/lang/Iterable;

    iget-object v1, p0, Lcom/adapty/ui/internal/store/JsEffectHandler$handle$1;->this$0:Lcom/adapty/ui/internal/store/JsEffectHandler;

    iget-object v3, p0, Lcom/adapty/ui/internal/store/JsEffectHandler$handle$1;->$effect:Lcom/adapty/ui/internal/store/Effect;

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    move-object v4, v1

    move-object v1, p1

    :cond_2
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result p1

    if-eqz p1, :cond_3

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/adapty/ui/internal/ui/element/Action;

    invoke-static {v4}, Lcom/adapty/ui/internal/store/JsEffectHandler;->access$getStateHandler$p(Lcom/adapty/ui/internal/store/JsEffectHandler;)Lcom/adapty/ui/internal/script/StateHandler;

    move-result-object v5

    invoke-virtual {p1}, Lcom/adapty/ui/internal/ui/element/Action;->getFunc$adapty_ui_release()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {p1}, Lcom/adapty/ui/internal/ui/element/Action;->getParams$adapty_ui_release()Ljava/util/Map;

    move-result-object v7

    invoke-virtual {p1}, Lcom/adapty/ui/internal/ui/element/Action;->getScope$adapty_ui_release()Lcom/adapty/ui/internal/utils/Scope;

    move-result-object v8

    move-object p1, v3

    check-cast p1, Lcom/adapty/ui/internal/store/Effect$ExecuteJSActions;

    invoke-virtual {p1}, Lcom/adapty/ui/internal/store/Effect$ExecuteJSActions;->getScreen()Lcom/adapty/ui/internal/ui/NavigationEntry;

    move-result-object v9

    iput-object v4, p0, Lcom/adapty/ui/internal/store/JsEffectHandler$handle$1;->L$0:Ljava/lang/Object;

    iput-object v3, p0, Lcom/adapty/ui/internal/store/JsEffectHandler$handle$1;->L$1:Ljava/lang/Object;

    iput-object v1, p0, Lcom/adapty/ui/internal/store/JsEffectHandler$handle$1;->L$2:Ljava/lang/Object;

    iput v2, p0, Lcom/adapty/ui/internal/store/JsEffectHandler$handle$1;->label:I

    move-object v10, p0

    invoke-interface/range {v5 .. v10}, Lcom/adapty/ui/internal/script/StateHandler;->executeAction(Ljava/lang/String;Ljava/util/Map;Lcom/adapty/ui/internal/utils/Scope;Lcom/adapty/ui/internal/ui/NavigationEntry;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_3
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
