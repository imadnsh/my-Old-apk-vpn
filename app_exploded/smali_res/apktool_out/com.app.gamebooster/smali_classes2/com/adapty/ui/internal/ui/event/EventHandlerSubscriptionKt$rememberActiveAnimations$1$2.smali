.class final synthetic Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LA90;
.implements LPe0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1001
    name = null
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
.field final synthetic $$this$LaunchedEffect:LSG;

.field final synthetic $active:LV31;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LV31;"
        }
    .end annotation
.end field

.field final synthetic $dispatch:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation
.end field

.field final synthetic $dispatcher:Lcom/adapty/ui/internal/ui/event/EventDispatcher;

.field final synthetic $entry:Lcom/adapty/ui/internal/ui/NavigationEntry;

.field final synthetic $handlers:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/event/EventHandler;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $ownEpoch:J

.field final synthetic $ownInstanceId:Ljava/lang/String;

.field final synthetic $processedSequences:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/String;JLjava/util/Set;LV31;Ljava/util/List;Lcom/adapty/ui/internal/ui/event/EventDispatcher;LSG;Lkotlin/jvm/functions/Function1;Lcom/adapty/ui/internal/ui/NavigationEntry;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "J",
            "Ljava/util/Set<",
            "Ljava/lang/Long;",
            ">;",
            "LV31;",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/event/EventHandler;",
            ">;",
            "Lcom/adapty/ui/internal/ui/event/EventDispatcher;",
            "LSG;",
            "Lkotlin/jvm/functions/Function1;",
            "Lcom/adapty/ui/internal/ui/NavigationEntry;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1$2;->$ownInstanceId:Ljava/lang/String;

    iput-wide p2, p0, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1$2;->$ownEpoch:J

    iput-object p4, p0, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1$2;->$processedSequences:Ljava/util/Set;

    iput-object p5, p0, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1$2;->$active:LV31;

    iput-object p6, p0, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1$2;->$handlers:Ljava/util/List;

    iput-object p7, p0, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1$2;->$dispatcher:Lcom/adapty/ui/internal/ui/event/EventDispatcher;

    iput-object p8, p0, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1$2;->$$this$LaunchedEffect:LSG;

    iput-object p9, p0, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1$2;->$dispatch:Lkotlin/jvm/functions/Function1;

    iput-object p10, p0, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1$2;->$entry:Lcom/adapty/ui/internal/ui/NavigationEntry;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final emit(Lcom/adapty/ui/internal/ui/event/DispatchedEvent;LyF;)Ljava/lang/Object;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/ui/event/DispatchedEvent;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1$2;->$ownInstanceId:Ljava/lang/String;

    iget-wide v1, p0, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1$2;->$ownEpoch:J

    iget-object v3, p0, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1$2;->$processedSequences:Ljava/util/Set;

    iget-object v4, p0, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1$2;->$active:LV31;

    iget-object v5, p0, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1$2;->$handlers:Ljava/util/List;

    iget-object v6, p0, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1$2;->$dispatcher:Lcom/adapty/ui/internal/ui/event/EventDispatcher;

    iget-object v7, p0, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1$2;->$$this$LaunchedEffect:LSG;

    iget-object v8, p0, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1$2;->$dispatch:Lkotlin/jvm/functions/Function1;

    iget-object v9, p0, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1$2;->$entry:Lcom/adapty/ui/internal/ui/NavigationEntry;

    move-object v10, p1

    move-object v11, p2

    invoke-static/range {v0 .. v11}, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1;->access$invokeSuspend$processEvent$6(Ljava/lang/String;JLjava/util/Set;LV31;Ljava/util/List;Lcom/adapty/ui/internal/ui/event/EventDispatcher;LSG;Lkotlin/jvm/functions/Function1;Lcom/adapty/ui/internal/ui/NavigationEntry;Lcom/adapty/ui/internal/ui/event/DispatchedEvent;LyF;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public bridge synthetic emit(Ljava/lang/Object;LyF;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, Lcom/adapty/ui/internal/ui/event/DispatchedEvent;

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1$2;->emit(Lcom/adapty/ui/internal/ui/event/DispatchedEvent;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 1

    instance-of v0, p1, LA90;

    if-eqz v0, :cond_0

    instance-of v0, p1, LPe0;

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1$2;->getFunctionDelegate()LGe0;

    move-result-object v0

    check-cast p1, LPe0;

    invoke-interface {p1}, LPe0;->getFunctionDelegate()LGe0;

    move-result-object p1

    invoke-static {v0, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public final getFunctionDelegate()LGe0;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LGe0;"
        }
    .end annotation

    new-instance v0, LP5;

    const/4 v2, 0x4

    sget-object v4, Lot;->NO_RECEIVER:Ljava/lang/Object;

    const/4 v1, 0x2

    const-class v3, Laz0;

    const-string v5, "processEvent"

    const-string v6, "invokeSuspend$processEvent(Ljava/lang/String;JLjava/util/Set;Landroidx/compose/runtime/MutableState;Ljava/util/List;Lcom/adapty/ui/internal/ui/event/EventDispatcher;Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function1;Lcom/adapty/ui/internal/ui/NavigationEntry;Lcom/adapty/ui/internal/ui/event/DispatchedEvent;)V"

    invoke-direct/range {v0 .. v6}, LP5;-><init>(IILjava/lang/Class;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    return-object v0
.end method

.method public final hashCode()I
    .locals 1

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1$2;->getFunctionDelegate()LGe0;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    return v0
.end method
