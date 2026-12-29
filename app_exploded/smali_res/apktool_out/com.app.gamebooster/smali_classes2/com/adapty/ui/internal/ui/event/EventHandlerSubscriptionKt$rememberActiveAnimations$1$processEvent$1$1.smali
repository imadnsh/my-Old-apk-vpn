.class final Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1$processEvent$1$1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation runtime LdM;
    c = "com.adapty.ui.internal.ui.event.EventHandlerSubscriptionKt$rememberActiveAnimations$1$processEvent$1$1"
    f = "EventHandlerSubscription.kt"
    l = {
        0x3d
    }
    m = "invokeSuspend"
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1;->invokeSuspend$processEvent(Ljava/lang/String;JLjava/util/Set;LV31;Ljava/util/List;Lcom/adapty/ui/internal/ui/event/EventDispatcher;LSG;Lkotlin/jvm/functions/Function1;Lcom/adapty/ui/internal/ui/NavigationEntry;Lcom/adapty/ui/internal/ui/event/DispatchedEvent;)V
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
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic $dispatch:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation
.end field

.field final synthetic $entry:Lcom/adapty/ui/internal/ui/NavigationEntry;

.field final synthetic $finishActions:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/element/Action;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $totalMs:Ljava/lang/Long;

.field label:I


# direct methods
.method public constructor <init>(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;Ljava/util/List;Lcom/adapty/ui/internal/ui/NavigationEntry;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Long;",
            "Lkotlin/jvm/functions/Function1;",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/element/Action;",
            ">;",
            "Lcom/adapty/ui/internal/ui/NavigationEntry;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1$processEvent$1$1;->$totalMs:Ljava/lang/Long;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1$processEvent$1$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1$processEvent$1$1;->$finishActions:Ljava/util/List;

    iput-object p4, p0, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1$processEvent$1$1;->$entry:Lcom/adapty/ui/internal/ui/NavigationEntry;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "LyF;",
            ")",
            "LyF;"
        }
    .end annotation

    new-instance v0, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1$processEvent$1$1;

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1$processEvent$1$1;->$totalMs:Ljava/lang/Long;

    iget-object v2, p0, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1$processEvent$1$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    iget-object v3, p0, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1$processEvent$1$1;->$finishActions:Ljava/util/List;

    iget-object v4, p0, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1$processEvent$1$1;->$entry:Lcom/adapty/ui/internal/ui/NavigationEntry;

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1$processEvent$1$1;-><init>(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;Ljava/util/List;Lcom/adapty/ui/internal/ui/NavigationEntry;LyF;)V

    return-object v0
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
    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1$processEvent$1$1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1$processEvent$1$1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1$processEvent$1$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1$processEvent$1$1;->invoke(LSG;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1$processEvent$1$1;->label:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1$processEvent$1$1;->$totalMs:Ljava/lang/Long;

    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    move-result-wide v3

    const-wide/16 v5, 0x0

    cmp-long p1, v3, v5

    if-lez p1, :cond_2

    iget-object p1, p0, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1$processEvent$1$1;->$totalMs:Ljava/lang/Long;

    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    move-result-wide v3

    iput v2, p0, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1$processEvent$1$1;->label:I

    invoke-static {v3, v4, p0}, LFB1;->Y(JLyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    iget-object p1, p0, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1$processEvent$1$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    new-instance v0, Lcom/adapty/ui/internal/store/Message$ActionsRequested;

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1$processEvent$1$1;->$finishActions:Ljava/util/List;

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v2, p0, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1$processEvent$1$1;->$entry:Lcom/adapty/ui/internal/ui/NavigationEntry;

    invoke-direct {v0, v1, v2}, Lcom/adapty/ui/internal/store/Message$ActionsRequested;-><init>(Ljava/util/List;Lcom/adapty/ui/internal/ui/NavigationEntry;)V

    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
