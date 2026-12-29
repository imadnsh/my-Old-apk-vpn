.class public final Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$WhenMappings;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\u0008\u0006\u001a3\u0010\u0008\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0001\u00a2\u0006\u0004\u0008\u0008\u0010\t\u001a#\u0010\u0010\u001a\u00020\u000f*\u00020\n2\u0006\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u0011\u001a#\u0010\u0010\u001a\u00020\u000f*\u00020\u00122\u0006\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u0013\u001a#\u0010\u0018\u001a\u00020\u000f*\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0002\u00a2\u0006\u0004\u0008\u0018\u0010\u0019\u001a\u0015\u0010\u001a\u001a\u0004\u0018\u00010\u0016*\u00020\nH\u0002\u00a2\u0006\u0004\u0008\u001a\u0010\u001b\u00a8\u0006\u001c"
    }
    d2 = {
        "Lcom/adapty/ui/internal/ui/element/BaseProps;",
        "baseProps",
        "Lkotlin/Function1;",
        "Lcom/adapty/ui/internal/store/Message;",
        "LTi2;",
        "dispatch",
        "Ld02;",
        "Lcom/adapty/ui/internal/ui/event/AnimationPlayback;",
        "rememberActiveAnimations",
        "(Lcom/adapty/ui/internal/ui/element/BaseProps;Lkotlin/jvm/functions/Function1;LXB;I)Ld02;",
        "Lcom/adapty/ui/internal/ui/event/EventHandler;",
        "Lcom/adapty/ui/internal/ui/event/DispatchedEvent;",
        "event",
        "Lcom/adapty/ui/internal/ui/event/EventDispatcher;",
        "dispatcher",
        "",
        "matches",
        "(Lcom/adapty/ui/internal/ui/event/EventHandler;Lcom/adapty/ui/internal/ui/event/DispatchedEvent;Lcom/adapty/ui/internal/ui/event/EventDispatcher;)Z",
        "Lcom/adapty/ui/internal/ui/event/Trigger;",
        "(Lcom/adapty/ui/internal/ui/event/Trigger;Lcom/adapty/ui/internal/ui/event/DispatchedEvent;Lcom/adapty/ui/internal/ui/event/EventDispatcher;)Z",
        "",
        "ownInstanceId",
        "",
        "ownEpoch",
        "matchesScope",
        "(Lcom/adapty/ui/internal/ui/event/DispatchedEvent;Ljava/lang/String;J)Z",
        "totalAnimationDurationMillis",
        "(Lcom/adapty/ui/internal/ui/event/EventHandler;)Ljava/lang/Long;",
        "adapty-ui_release"
    }
    k = 0x2
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static final synthetic access$matches(Lcom/adapty/ui/internal/ui/event/EventHandler;Lcom/adapty/ui/internal/ui/event/DispatchedEvent;Lcom/adapty/ui/internal/ui/event/EventDispatcher;)Z
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt;->matches(Lcom/adapty/ui/internal/ui/event/EventHandler;Lcom/adapty/ui/internal/ui/event/DispatchedEvent;Lcom/adapty/ui/internal/ui/event/EventDispatcher;)Z

    move-result p0

    return p0
.end method

.method public static final synthetic access$matchesScope(Lcom/adapty/ui/internal/ui/event/DispatchedEvent;Ljava/lang/String;J)Z
    .locals 0

    invoke-static {p0, p1, p2, p3}, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt;->matchesScope(Lcom/adapty/ui/internal/ui/event/DispatchedEvent;Ljava/lang/String;J)Z

    move-result p0

    return p0
.end method

.method public static final synthetic access$totalAnimationDurationMillis(Lcom/adapty/ui/internal/ui/event/EventHandler;)Ljava/lang/Long;
    .locals 0

    invoke-static {p0}, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt;->totalAnimationDurationMillis(Lcom/adapty/ui/internal/ui/event/EventHandler;)Ljava/lang/Long;

    move-result-object p0

    return-object p0
.end method

.method private static final matches(Lcom/adapty/ui/internal/ui/event/EventHandler;Lcom/adapty/ui/internal/ui/event/DispatchedEvent;Lcom/adapty/ui/internal/ui/event/EventDispatcher;)Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/event/EventHandler;->getTriggers$adapty_ui_release()Ljava/util/List;

    move-result-object p0

    check-cast p0, Ljava/lang/Iterable;

    .line 2
    instance-of v0, p0, Ljava/util/Collection;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    move-object v0, p0

    check-cast v0, Ljava/util/Collection;

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    return v1

    .line 3
    :cond_0
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/adapty/ui/internal/ui/event/Trigger;

    .line 4
    invoke-static {v0, p1, p2}, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt;->matches(Lcom/adapty/ui/internal/ui/event/Trigger;Lcom/adapty/ui/internal/ui/event/DispatchedEvent;Lcom/adapty/ui/internal/ui/event/EventDispatcher;)Z

    move-result v0

    if-eqz v0, :cond_1

    const/4 p0, 0x1

    return p0

    :cond_2
    return v1
.end method

.method private static final matches(Lcom/adapty/ui/internal/ui/event/Trigger;Lcom/adapty/ui/internal/ui/event/DispatchedEvent;Lcom/adapty/ui/internal/ui/event/EventDispatcher;)Z
    .locals 3

    .line 5
    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/event/Trigger;->getEvents$adapty_ui_release()Ljava/util/List;

    move-result-object v0

    invoke-interface {p1}, Lcom/adapty/ui/internal/ui/event/DispatchedEvent;->getEventKey()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return v1

    .line 6
    :cond_0
    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/event/Trigger;->getTransitions$adapty_ui_release()Ljava/util/List;

    move-result-object v0

    .line 7
    move-object v2, v0

    check-cast v2, Ljava/util/Collection;

    if-eqz v2, :cond_3

    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_1

    goto :goto_0

    .line 8
    :cond_1
    invoke-interface {p1}, Lcom/adapty/ui/internal/ui/event/DispatchedEvent;->getTransitionId()Ljava/lang/String;

    move-result-object v2

    if-nez v2, :cond_2

    return v1

    .line 9
    :cond_2
    invoke-interface {v0, v2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    return v1

    .line 10
    :cond_3
    :goto_0
    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/event/Trigger;->getFilter$adapty_ui_release()Lcom/adapty/ui/internal/ui/event/TriggerFilter;

    move-result-object p0

    const/4 v0, 0x1

    if-eqz p0, :cond_6

    .line 11
    invoke-interface {p1}, Lcom/adapty/ui/internal/ui/event/DispatchedEvent;->getScreenInstanceId()Ljava/lang/String;

    move-result-object v2

    invoke-interface {p1}, Lcom/adapty/ui/internal/ui/event/DispatchedEvent;->getEventKey()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, v2, p1}, Lcom/adapty/ui/internal/ui/event/EventDispatcher;->fireCount(Ljava/lang/String;Ljava/lang/String;)I

    move-result p1

    .line 12
    sget-object p2, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$WhenMappings;->$EnumSwitchMapping$0:[I

    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    move-result p0

    aget p0, p2, p0

    if-eq p0, v0, :cond_5

    const/4 p2, 0x2

    if-eq p0, p2, :cond_4

    goto :goto_1

    :cond_4
    if-gt p1, v0, :cond_6

    return v1

    :cond_5
    if-le p1, v0, :cond_6

    return v1

    :cond_6
    :goto_1
    return v0
.end method

.method private static final matchesScope(Lcom/adapty/ui/internal/ui/event/DispatchedEvent;Ljava/lang/String;J)Z
    .locals 3

    instance-of v0, p0, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Lifecycle;

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-eqz v0, :cond_1

    check-cast p0, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Lifecycle;

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Lifecycle;->getScreenInstanceId()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Lifecycle;->getEpoch()J

    move-result-wide p0

    cmp-long p0, p0, p2

    if-nez p0, :cond_0

    return v2

    :cond_0
    return v1

    :cond_1
    instance-of v0, p0, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Custom;

    if-eqz v0, :cond_5

    invoke-interface {p0}, Lcom/adapty/ui/internal/ui/event/DispatchedEvent;->getScreenInstanceId()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_4

    invoke-interface {p0}, Lcom/adapty/ui/internal/ui/event/DispatchedEvent;->getScreenInstanceId()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_3

    check-cast p0, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Custom;

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Custom;->getEpoch()Ljava/lang/Long;

    move-result-object p0

    if-nez p0, :cond_2

    goto :goto_0

    :cond_2
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    move-result-wide p0

    cmp-long p0, p0, p2

    if-nez p0, :cond_3

    goto :goto_1

    :cond_3
    :goto_0
    return v1

    :cond_4
    :goto_1
    return v2

    :cond_5
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p0
.end method

.method public static final rememberActiveAnimations(Lcom/adapty/ui/internal/ui/element/BaseProps;Lkotlin/jvm/functions/Function1;LXB;I)Ld02;
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/ui/element/BaseProps;",
            "Lkotlin/jvm/functions/Function1;",
            "LXB;",
            "I)",
            "Ld02;"
        }
    .end annotation

    const-string v0, "baseProps"

    move-object/from16 v1, p0

    invoke-static {v1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "dispatch"

    move-object/from16 v9, p1

    invoke-static {v9, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    move-object/from16 v4, p2

    check-cast v4, LfC;

    const v0, 0x4859e1fb

    invoke-virtual {v4, v0}, LfC;->Z(I)V

    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/element/BaseProps;->getEventHandlers$adapty_ui_release()Ljava/util/List;

    move-result-object v8

    invoke-virtual {v4}, LfC;->L()Ljava/lang/Object;

    move-result-object v0

    sget-object v1, LWB;->a:LZ81;

    if-ne v0, v1, :cond_0

    const/4 v0, 0x0

    invoke-static {v0}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object v0

    invoke-virtual {v4, v0}, LfC;->j0(Ljava/lang/Object;)V

    :cond_0
    move-object v7, v0

    check-cast v7, LV31;

    move-object v0, v8

    check-cast v0, Ljava/util/Collection;

    const/4 v12, 0x0

    if-eqz v0, :cond_1

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_2

    :cond_1
    move-object v15, v4

    goto :goto_0

    :cond_2
    invoke-static {}, Lcom/adapty/ui/internal/ui/event/EventDispatcherKt;->getLocalEventDispatcher()Ldv1;

    move-result-object v0

    invoke-virtual {v4, v0}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/adapty/ui/internal/ui/event/EventDispatcher;

    invoke-static {}, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->getLocalScreenInstance()Ldv1;

    move-result-object v1

    invoke-virtual {v4, v1}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v1

    move-object v10, v1

    check-cast v10, Lcom/adapty/ui/internal/ui/NavigationEntry;

    invoke-virtual {v10}, Lcom/adapty/ui/internal/ui/NavigationEntry;->getScreenInstanceId()Ljava/lang/String;

    move-result-object v11

    invoke-virtual {v10}, Lcom/adapty/ui/internal/ui/NavigationEntry;->getEpoch()J

    move-result-wide v13

    new-array v1, v12, [Ljava/lang/Object;

    sget-object v2, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$processedSequences$1;->INSTANCE:Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$processedSequences$1;

    sget-object v3, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$processedSequences$2;->INSTANCE:Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$processedSequences$2;

    invoke-static {v2, v3}, Lth0;->H(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)LPH1;

    move-result-object v2

    sget-object v3, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$processedSequences$3;->INSTANCE:Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$processedSequences$3;

    const/16 v5, 0xc48

    const/4 v6, 0x4

    invoke-static/range {v1 .. v6}, LC90;->X([Ljava/lang/Object;LKL1;Lte0;LXB;II)Ljava/lang/Object;

    move-result-object v1

    move-object v15, v4

    move-object v6, v1

    check-cast v6, Ljava/util/Set;

    invoke-static {v13, v14}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    filled-new-array {v8, v0, v11, v1}, [Ljava/lang/Object;

    move-result-object v1

    move-object v2, v1

    new-instance v1, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1;

    move-object v3, v11

    const/4 v11, 0x0

    move-object v4, v2

    move-object v2, v0

    move-object v0, v4

    move-wide v4, v13

    invoke-direct/range {v1 .. v11}, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$1;-><init>(Lcom/adapty/ui/internal/ui/event/EventDispatcher;Ljava/lang/String;JLjava/util/Set;LV31;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lcom/adapty/ui/internal/ui/NavigationEntry;LyF;)V

    invoke-static {v0, v1, v15}, LGz0;->j([Ljava/lang/Object;Lkotlin/jvm/functions/Function2;LXB;)V

    invoke-virtual {v15, v12}, LfC;->p(Z)V

    return-object v7

    :goto_0
    invoke-virtual {v15, v12}, LfC;->p(Z)V

    return-object v7
.end method

.method private static final totalAnimationDurationMillis(Lcom/adapty/ui/internal/ui/event/EventHandler;)Ljava/lang/Long;
    .locals 13

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/event/EventHandler;->getAnimations$adapty_ui_release()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    const-wide/16 v1, 0x0

    if-eqz v0, :cond_0

    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p0

    return-object p0

    :cond_0
    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/event/EventHandler;->getAnimations$adapty_ui_release()Ljava/util/List;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    instance-of v3, v0, Ljava/util/Collection;

    if-eqz v3, :cond_1

    move-object v3, v0

    check-cast v3, Ljava/util/Collection;

    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_1

    goto :goto_0

    :cond_1
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/adapty/ui/internal/ui/attributes/Animation;

    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getRepeatMode()Lcom/adapty/ui/internal/ui/attributes/Animation$RepeatMode;

    move-result-object v4

    if-eqz v4, :cond_2

    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getRepeatMaxCount()I

    move-result v3

    const v4, 0x7fffffff

    if-ne v3, v4, :cond_2

    const/4 p0, 0x0

    return-object p0

    :cond_3
    :goto_0
    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/event/EventHandler;->getAnimations$adapty_ui_release()Ljava/util/List;

    move-result-object p0

    check-cast p0, Ljava/lang/Iterable;

    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_e

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/adapty/ui/internal/ui/attributes/Animation;

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getStartDelayMillis()I

    move-result v3

    int-to-long v3, v3

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getDurationMillis()I

    move-result v5

    int-to-long v5, v5

    add-long/2addr v3, v5

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getRepeatMode()Lcom/adapty/ui/internal/ui/attributes/Animation$RepeatMode;

    move-result-object v5

    const/4 v6, -0x1

    if-nez v5, :cond_4

    move v5, v6

    goto :goto_1

    :cond_4
    sget-object v7, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$WhenMappings;->$EnumSwitchMapping$1:[I

    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    move-result v5

    aget v5, v7, v5

    :goto_1
    const/4 v7, 0x1

    const/4 v8, 0x2

    if-eq v5, v6, :cond_7

    if-eq v5, v7, :cond_6

    if-ne v5, v8, :cond_5

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getDurationMillis()I

    move-result v5

    int-to-long v9, v5

    int-to-long v11, v8

    mul-long/2addr v9, v11

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getPingPongDelayMillis()I

    move-result v5

    int-to-long v11, v5

    add-long/2addr v9, v11

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getRepeatMaxCount()I

    move-result v0

    :goto_2
    int-to-long v11, v0

    mul-long/2addr v9, v11

    goto :goto_3

    :cond_5
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p0

    :cond_6
    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getDurationMillis()I

    move-result v5

    int-to-long v9, v5

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getRepeatDelayMillis()I

    move-result v5

    int-to-long v11, v5

    add-long/2addr v9, v11

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getRepeatMaxCount()I

    move-result v0

    goto :goto_2

    :cond_7
    move-wide v9, v1

    :goto_3
    add-long/2addr v3, v9

    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    :cond_8
    :goto_4
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_d

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/adapty/ui/internal/ui/attributes/Animation;

    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getStartDelayMillis()I

    move-result v4

    int-to-long v4, v4

    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getDurationMillis()I

    move-result v9

    int-to-long v9, v9

    add-long/2addr v4, v9

    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getRepeatMode()Lcom/adapty/ui/internal/ui/attributes/Animation$RepeatMode;

    move-result-object v9

    if-nez v9, :cond_9

    move v9, v6

    goto :goto_5

    :cond_9
    sget-object v10, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$WhenMappings;->$EnumSwitchMapping$1:[I

    invoke-virtual {v9}, Ljava/lang/Enum;->ordinal()I

    move-result v9

    aget v9, v10, v9

    :goto_5
    if-eq v9, v6, :cond_c

    if-eq v9, v7, :cond_b

    if-ne v9, v8, :cond_a

    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getDurationMillis()I

    move-result v9

    int-to-long v9, v9

    int-to-long v11, v8

    mul-long/2addr v9, v11

    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getPingPongDelayMillis()I

    move-result v11

    int-to-long v11, v11

    add-long/2addr v9, v11

    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getRepeatMaxCount()I

    move-result v3

    :goto_6
    int-to-long v11, v3

    mul-long/2addr v9, v11

    goto :goto_7

    :cond_a
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p0

    :cond_b
    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getDurationMillis()I

    move-result v9

    int-to-long v9, v9

    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getRepeatDelayMillis()I

    move-result v11

    int-to-long v11, v11

    add-long/2addr v9, v11

    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getRepeatMaxCount()I

    move-result v3

    goto :goto_6

    :cond_c
    move-wide v9, v1

    :goto_7
    add-long/2addr v4, v9

    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v3

    invoke-interface {v0, v3}, Ljava/lang/Comparable;->compareTo(Ljava/lang/Object;)I

    move-result v4

    if-gez v4, :cond_8

    move-object v0, v3

    goto :goto_4

    :cond_d
    return-object v0

    :cond_e
    new-instance p0, Ljava/util/NoSuchElementException;

    invoke-direct {p0}, Ljava/util/NoSuchElementException;-><init>()V

    throw p0
.end method
