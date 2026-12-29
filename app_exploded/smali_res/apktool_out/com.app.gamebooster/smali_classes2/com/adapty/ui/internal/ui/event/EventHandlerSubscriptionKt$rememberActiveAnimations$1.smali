.class final Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation runtime LdM;
    c = "com.adapty.ui.internal.ui.event.EventHandlerSubscriptionKt$rememberActiveAnimations$1"
    f = "EventHandlerSubscription.kt"
    l = {
        0x53
    }
    m = "invokeSuspend"
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt;->rememberActiveAnimations(Lcom/adapty/ui/internal/ui/element/BaseProps;Lkotlin/jvm/functions/Function1;LXB;I)Ld02;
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

.field private synthetic L$0:Ljava/lang/Object;

.field label:I


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/ui/event/EventDispatcher;Ljava/lang/String;JLjava/util/Set;LV31;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lcom/adapty/ui/internal/ui/NavigationEntry;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/ui/event/EventDispatcher;",
            "Ljava/lang/String;",
            "J",
            "Ljava/util/Set<",
            "Ljava/lang/Long;",
            ">;",
            "LV31;",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/event/EventHandler;",
            ">;",
            "Lkotlin/jvm/functions/Function1;",
            "Lcom/adapty/ui/internal/ui/NavigationEntry;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1;->$dispatcher:Lcom/adapty/ui/internal/ui/event/EventDispatcher;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1;->$ownInstanceId:Ljava/lang/String;

    iput-wide p3, p0, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1;->$ownEpoch:J

    iput-object p5, p0, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1;->$processedSequences:Ljava/util/Set;

    iput-object p6, p0, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1;->$active:LV31;

    iput-object p7, p0, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1;->$handlers:Ljava/util/List;

    iput-object p8, p0, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    iput-object p9, p0, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1;->$entry:Lcom/adapty/ui/internal/ui/NavigationEntry;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p10}, LP32;-><init>(ILyF;)V

    return-void
.end method

.method public static final synthetic access$invokeSuspend$processEvent$6(Ljava/lang/String;JLjava/util/Set;LV31;Ljava/util/List;Lcom/adapty/ui/internal/ui/event/EventDispatcher;LSG;Lkotlin/jvm/functions/Function1;Lcom/adapty/ui/internal/ui/NavigationEntry;Lcom/adapty/ui/internal/ui/event/DispatchedEvent;LyF;)Ljava/lang/Object;
    .locals 0

    invoke-static/range {p0 .. p11}, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1;->invokeSuspend$processEvent$6(Ljava/lang/String;JLjava/util/Set;LV31;Ljava/util/List;Lcom/adapty/ui/internal/ui/event/EventDispatcher;LSG;Lkotlin/jvm/functions/Function1;Lcom/adapty/ui/internal/ui/NavigationEntry;Lcom/adapty/ui/internal/ui/event/DispatchedEvent;LyF;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private static final invokeSuspend$processEvent(Ljava/lang/String;JLjava/util/Set;LV31;Ljava/util/List;Lcom/adapty/ui/internal/ui/event/EventDispatcher;LSG;Lkotlin/jvm/functions/Function1;Lcom/adapty/ui/internal/ui/NavigationEntry;Lcom/adapty/ui/internal/ui/event/DispatchedEvent;)V
    .locals 14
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
            "Lcom/adapty/ui/internal/ui/event/DispatchedEvent;",
            ")V"
        }
    .end annotation

    move-object/from16 v0, p3

    move-wide v1, p1

    move-object/from16 v3, p10

    invoke-static {v3, p0, v1, v2}, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt;->access$matchesScope(Lcom/adapty/ui/internal/ui/event/DispatchedEvent;Ljava/lang/String;J)Z

    move-result p0

    if-nez p0, :cond_0

    goto/16 :goto_7

    :cond_0
    invoke-interface {v3}, Lcom/adapty/ui/internal/ui/event/DispatchedEvent;->getSequence()J

    move-result-wide v1

    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p0

    invoke-interface {v0, p0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_1

    invoke-interface/range {p4 .. p4}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/adapty/ui/internal/ui/event/AnimationPlayback;

    if-eqz v1, :cond_1

    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/event/AnimationPlayback;->getEventSequence()J

    move-result-wide v1

    invoke-interface {v3}, Lcom/adapty/ui/internal/ui/event/DispatchedEvent;->getSequence()J

    move-result-wide v4

    cmp-long v1, v1, v4

    if-nez v1, :cond_1

    goto/16 :goto_7

    :cond_1
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    move-object/from16 v2, p5

    check-cast v2, Ljava/lang/Iterable;

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    const/4 v5, 0x0

    if-eqz v4, :cond_5

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/adapty/ui/internal/ui/event/EventHandler;

    move-object/from16 v6, p6

    invoke-static {v4, v3, v6}, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt;->access$matches(Lcom/adapty/ui/internal/ui/event/EventHandler;Lcom/adapty/ui/internal/ui/event/DispatchedEvent;Lcom/adapty/ui/internal/ui/event/EventDispatcher;)Z

    move-result v7

    if-eqz v7, :cond_4

    invoke-virtual {v4}, Lcom/adapty/ui/internal/ui/event/EventHandler;->getAnimations$adapty_ui_release()Ljava/util/List;

    move-result-object v7

    check-cast v7, Ljava/util/Collection;

    invoke-virtual {v1, v7}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    invoke-virtual {v4}, Lcom/adapty/ui/internal/ui/event/EventHandler;->getOnAnimationsFinish$adapty_ui_release()Ljava/util/List;

    move-result-object v11

    move-object v7, v11

    check-cast v7, Ljava/util/Collection;

    if-eqz v7, :cond_3

    invoke-interface {v7}, Ljava/util/Collection;->isEmpty()Z

    move-result v7

    if-eqz v7, :cond_2

    goto :goto_1

    :cond_2
    if-nez p0, :cond_3

    invoke-static {v4}, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt;->access$totalAnimationDurationMillis(Lcom/adapty/ui/internal/ui/event/EventHandler;)Ljava/lang/Long;

    move-result-object v4

    move-object v9, v4

    goto :goto_2

    :cond_3
    :goto_1
    move-object v9, v5

    :goto_2
    if-eqz v9, :cond_4

    new-instance v8, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1$processEvent$1$1;

    const/4 v13, 0x0

    move-object/from16 v10, p8

    move-object/from16 v12, p9

    invoke-direct/range {v8 .. v13}, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1$processEvent$1$1;-><init>(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;Ljava/util/List;Lcom/adapty/ui/internal/ui/NavigationEntry;LyF;)V

    const/4 v4, 0x3

    move-object/from16 v7, p7

    invoke-static {v7, v5, v5, v8, v4}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    goto :goto_0

    :cond_4
    move-object/from16 v7, p7

    goto :goto_0

    :cond_5
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result p0

    if-nez p0, :cond_d

    invoke-interface/range {p4 .. p4}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/adapty/ui/internal/ui/event/AnimationPlayback;

    new-instance v2, Ljava/util/LinkedHashSet;

    invoke-direct {v2}, Ljava/util/LinkedHashSet;-><init>()V

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_3
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_6

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lcom/adapty/ui/internal/ui/attributes/Animation;

    invoke-virtual {v6}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getRole()Lcom/adapty/ui/internal/ui/attributes/Animation$Role;

    move-result-object v6

    invoke-interface {v2, v6}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_3

    :cond_6
    if-eqz p0, :cond_8

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/event/AnimationPlayback;->getAnimations()Ljava/util/List;

    move-result-object v4

    if-eqz v4, :cond_8

    check-cast v4, Ljava/lang/Iterable;

    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_7
    :goto_4
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_8

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    move-object v7, v6

    check-cast v7, Lcom/adapty/ui/internal/ui/attributes/Animation;

    invoke-virtual {v7}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getRole()Lcom/adapty/ui/internal/ui/attributes/Animation$Role;

    move-result-object v7

    invoke-interface {v2, v7}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_7

    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_4

    :cond_8
    if-nez v5, :cond_9

    sget-object v5, Ls00;->a:Ls00;

    :cond_9
    new-instance v4, LGV0;

    invoke-direct {v4}, LGV0;-><init>()V

    if-eqz p0, :cond_b

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/event/AnimationPlayback;->getSequenceByRole()Ljava/util/Map;

    move-result-object p0

    if-eqz p0, :cond_b

    invoke-interface {p0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object p0

    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_a
    :goto_5
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_b

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/util/Map$Entry;

    invoke-interface {v6}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lcom/adapty/ui/internal/ui/attributes/Animation$Role;

    invoke-interface {v6}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Number;

    invoke-virtual {v6}, Ljava/lang/Number;->longValue()J

    move-result-wide v8

    invoke-interface {v2, v7}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_a

    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v6

    invoke-virtual {v4, v7, v6}, LGV0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_5

    :cond_b
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_6
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_c

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/adapty/ui/internal/ui/attributes/Animation$Role;

    invoke-interface {v3}, Lcom/adapty/ui/internal/ui/event/DispatchedEvent;->getSequence()J

    move-result-wide v6

    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v6

    invoke-virtual {v4, v2, v6}, LGV0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_6

    :cond_c
    invoke-virtual {v4}, LGV0;->b()LGV0;

    move-result-object p0

    new-instance v2, Lcom/adapty/ui/internal/ui/event/AnimationPlayback;

    check-cast v5, Ljava/util/Collection;

    invoke-static {v1, v5}, Ltz;->f1(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object v1

    invoke-interface {v3}, Lcom/adapty/ui/internal/ui/event/DispatchedEvent;->getSequence()J

    move-result-wide v4

    invoke-direct {v2, v1, v4, v5, p0}, Lcom/adapty/ui/internal/ui/event/AnimationPlayback;-><init>(Ljava/util/List;JLjava/util/Map;)V

    move-object/from16 p0, p4

    invoke-interface {p0, v2}, LV31;->setValue(Ljava/lang/Object;)V

    invoke-interface {v3}, Lcom/adapty/ui/internal/ui/event/DispatchedEvent;->getSequence()J

    move-result-wide v1

    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p0

    invoke-interface {v0, p0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    :cond_d
    :goto_7
    return-void
.end method

.method private static final synthetic invokeSuspend$processEvent$6(Ljava/lang/String;JLjava/util/Set;LV31;Ljava/util/List;Lcom/adapty/ui/internal/ui/event/EventDispatcher;LSG;Lkotlin/jvm/functions/Function1;Lcom/adapty/ui/internal/ui/NavigationEntry;Lcom/adapty/ui/internal/ui/event/DispatchedEvent;LyF;)Ljava/lang/Object;
    .locals 0

    invoke-static/range {p0 .. p10}, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1;->invokeSuspend$processEvent(Ljava/lang/String;JLjava/util/Set;LV31;Ljava/util/List;Lcom/adapty/ui/internal/ui/event/EventDispatcher;LSG;Lkotlin/jvm/functions/Function1;Lcom/adapty/ui/internal/ui/NavigationEntry;Lcom/adapty/ui/internal/ui/event/DispatchedEvent;)V

    sget-object p0, LTi2;->a:LTi2;

    return-object p0
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "LyF;",
            ")",
            "LyF;"
        }
    .end annotation

    new-instance v0, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1;

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1;->$dispatcher:Lcom/adapty/ui/internal/ui/event/EventDispatcher;

    iget-object v2, p0, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1;->$ownInstanceId:Ljava/lang/String;

    iget-wide v3, p0, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1;->$ownEpoch:J

    iget-object v5, p0, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1;->$processedSequences:Ljava/util/Set;

    iget-object v6, p0, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1;->$active:LV31;

    iget-object v7, p0, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1;->$handlers:Ljava/util/List;

    iget-object v8, p0, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    iget-object v9, p0, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1;->$entry:Lcom/adapty/ui/internal/ui/NavigationEntry;

    move-object v10, p2

    invoke-direct/range {v0 .. v10}, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1;-><init>(Lcom/adapty/ui/internal/ui/event/EventDispatcher;Ljava/lang/String;JLjava/util/Set;LV31;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lcom/adapty/ui/internal/ui/NavigationEntry;LyF;)V

    iput-object p1, v0, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1;->L$0:Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1;->invoke(LSG;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1;->label:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-eq v1, v2, :cond_0

    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1;->L$0:Ljava/lang/Object;

    move-object v10, p1

    check-cast v10, LSG;

    iget-object p1, p0, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1;->$dispatcher:Lcom/adapty/ui/internal/ui/event/EventDispatcher;

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1;->$ownInstanceId:Ljava/lang/String;

    iget-wide v3, p0, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1;->$ownEpoch:J

    invoke-virtual {p1, v1, v3, v4}, Lcom/adapty/ui/internal/ui/event/EventDispatcher;->lifecycleHistoryFor(Ljava/lang/String;J)Ljava/util/List;

    move-result-object p1

    check-cast p1, Ljava/lang/Iterable;

    iget-object v3, p0, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1;->$ownInstanceId:Ljava/lang/String;

    iget-wide v4, p0, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1;->$ownEpoch:J

    iget-object v6, p0, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1;->$processedSequences:Ljava/util/Set;

    iget-object v7, p0, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1;->$active:LV31;

    iget-object v8, p0, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1;->$handlers:Ljava/util/List;

    iget-object v9, p0, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1;->$dispatcher:Lcom/adapty/ui/internal/ui/event/EventDispatcher;

    iget-object v11, p0, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    iget-object v12, p0, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1;->$entry:Lcom/adapty/ui/internal/ui/NavigationEntry;

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    move-object v13, v1

    check-cast v13, Lcom/adapty/ui/internal/ui/event/DispatchedEvent;

    invoke-static/range {v3 .. v13}, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1;->invokeSuspend$processEvent(Ljava/lang/String;JLjava/util/Set;LV31;Ljava/util/List;Lcom/adapty/ui/internal/ui/event/EventDispatcher;LSG;Lkotlin/jvm/functions/Function1;Lcom/adapty/ui/internal/ui/NavigationEntry;Lcom/adapty/ui/internal/ui/event/DispatchedEvent;)V

    goto :goto_0

    :cond_2
    iget-object p1, p0, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1;->$dispatcher:Lcom/adapty/ui/internal/ui/event/EventDispatcher;

    invoke-virtual {p1}, Lcom/adapty/ui/internal/ui/event/EventDispatcher;->getEvents()LmT1;

    move-result-object p1

    new-instance v3, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1$2;

    iget-object v4, p0, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1;->$ownInstanceId:Ljava/lang/String;

    iget-wide v5, p0, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1;->$ownEpoch:J

    iget-object v7, p0, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1;->$processedSequences:Ljava/util/Set;

    iget-object v8, p0, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1;->$active:LV31;

    iget-object v9, p0, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1;->$handlers:Ljava/util/List;

    move-object v11, v10

    iget-object v10, p0, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1;->$dispatcher:Lcom/adapty/ui/internal/ui/event/EventDispatcher;

    iget-object v12, p0, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    iget-object v13, p0, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1;->$entry:Lcom/adapty/ui/internal/ui/NavigationEntry;

    invoke-direct/range {v3 .. v13}, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1$2;-><init>(Ljava/lang/String;JLjava/util/Set;LV31;Ljava/util/List;Lcom/adapty/ui/internal/ui/event/EventDispatcher;LSG;Lkotlin/jvm/functions/Function1;Lcom/adapty/ui/internal/ui/NavigationEntry;)V

    iput v2, p0, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1;->label:I

    invoke-interface {p1, v3, p0}, Ly90;->collect(LA90;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_3

    return-object v0

    :cond_3
    :goto_1
    new-instance p1, Lkotlin/KotlinNothingValueException;

    invoke-direct {p1}, Lkotlin/KotlinNothingValueException;-><init>()V

    throw p1
.end method
