.class public final Lcom/adapty/ui/internal/store/AnalyticsEffectHandler;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/adapty/ui/internal/store/EffectHandler;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/ui/internal/store/AnalyticsEffectHandler$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0000\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u001f\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00080\u0007*\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0017\u0010\u000c\u001a\u00020\u00082\u0006\u0010\u000b\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\u000c\u0010\rJ+\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010H\u0016\u00a2\u0006\u0004\u0008\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010\u0016\u00a8\u0006\u0018"
    }
    d2 = {
        "Lcom/adapty/ui/internal/store/AnalyticsEffectHandler;",
        "Lcom/adapty/ui/internal/store/EffectHandler;",
        "",
        "flowKey",
        "<init>",
        "(Ljava/lang/String;)V",
        "Lcom/adapty/ui/internal/store/Effect$LogFlowEvent;",
        "",
        "",
        "toEventProperties",
        "(Lcom/adapty/ui/internal/store/Effect$LogFlowEvent;)Ljava/util/Map;",
        "value",
        "normalizeJsonValue",
        "(Ljava/lang/Object;)Ljava/lang/Object;",
        "Lcom/adapty/ui/internal/store/Effect;",
        "effect",
        "Lkotlin/Function1;",
        "Lcom/adapty/ui/internal/store/Message;",
        "LTi2;",
        "dispatch",
        "handle",
        "(Lcom/adapty/ui/internal/store/Effect;Lkotlin/jvm/functions/Function1;)V",
        "Ljava/lang/String;",
        "Companion",
        "adapty-ui_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field private static final Companion:Lcom/adapty/ui/internal/store/AnalyticsEffectHandler$Companion;

.field private static final jsInternalKeys:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field


# instance fields
.field private final flowKey:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, Lcom/adapty/ui/internal/store/AnalyticsEffectHandler$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/adapty/ui/internal/store/AnalyticsEffectHandler$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/adapty/ui/internal/store/AnalyticsEffectHandler;->Companion:Lcom/adapty/ui/internal/store/AnalyticsEffectHandler$Companion;

    const-string v0, "isBackendEvent"

    const-string v1, "isCustomerEvent"

    const-string v2, "name"

    const-string v3, "instanceId"

    filled-new-array {v2, v3, v0, v1}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lli;->R0([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v0

    sput-object v0, Lcom/adapty/ui/internal/store/AnalyticsEffectHandler;->jsInternalKeys:Ljava/util/Set;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 1

    const-string v0, "flowKey"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/ui/internal/store/AnalyticsEffectHandler;->flowKey:Ljava/lang/String;

    return-void
.end method

.method public static final synthetic access$getFlowKey$p(Lcom/adapty/ui/internal/store/AnalyticsEffectHandler;)Ljava/lang/String;
    .locals 0

    iget-object p0, p0, Lcom/adapty/ui/internal/store/AnalyticsEffectHandler;->flowKey:Ljava/lang/String;

    return-object p0
.end method

.method public static final synthetic access$getJsInternalKeys$cp()Ljava/util/Set;
    .locals 1

    sget-object v0, Lcom/adapty/ui/internal/store/AnalyticsEffectHandler;->jsInternalKeys:Ljava/util/Set;

    return-object v0
.end method

.method private final normalizeJsonValue(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    instance-of v0, p1, Ljava/lang/Double;

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    move-object v0, p1

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->doubleValue()D

    move-result-wide v2

    double-to-long v2, v2

    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Number;->longValue()J

    move-result-wide v3

    long-to-double v3, v3

    invoke-virtual {v0}, Ljava/lang/Number;->doubleValue()D

    move-result-wide v5

    cmpg-double v0, v3, v5

    if-nez v0, :cond_0

    move-object v1, v2

    :cond_0
    if-nez v1, :cond_1

    goto/16 :goto_4

    :cond_1
    return-object v1

    :cond_2
    instance-of v0, p1, Ljava/util/Map;

    if-eqz v0, :cond_5

    check-cast p1, Ljava/util/Map;

    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-interface {p1}, Ljava/util/Map;->size()I

    move-result v2

    invoke-static {v2}, LgW0;->e0(I)I

    move-result v2

    invoke-direct {v0, v2}, Ljava/util/LinkedHashMap;-><init>(I)V

    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object p1

    check-cast p1, Ljava/lang/Iterable;

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_4

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/Map$Entry;

    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v3

    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v2

    if-eqz v2, :cond_3

    invoke-direct {p0, v2}, Lcom/adapty/ui/internal/store/AnalyticsEffectHandler;->normalizeJsonValue(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    goto :goto_1

    :cond_3
    move-object v2, v1

    :goto_1
    invoke-interface {v0, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_4
    return-object v0

    :cond_5
    instance-of v0, p1, Ljava/util/List;

    if-eqz v0, :cond_8

    check-cast p1, Ljava/lang/Iterable;

    new-instance v0, Ljava/util/ArrayList;

    const/16 v2, 0xa

    invoke-static {p1, v2}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v2

    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_7

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    if-eqz v2, :cond_6

    invoke-direct {p0, v2}, Lcom/adapty/ui/internal/store/AnalyticsEffectHandler;->normalizeJsonValue(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    goto :goto_3

    :cond_6
    move-object v2, v1

    :goto_3
    invoke-interface {v0, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_7
    return-object v0

    :cond_8
    :goto_4
    return-object p1
.end method

.method private final toEventProperties(Lcom/adapty/ui/internal/store/Effect$LogFlowEvent;)Ljava/util/Map;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/store/Effect$LogFlowEvent;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    invoke-virtual {p1}, Lcom/adapty/ui/internal/store/Effect$LogFlowEvent;->getParams()Ljava/util/Map;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/Map$Entry;

    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v2

    sget-object v4, Lcom/adapty/ui/internal/store/AnalyticsEffectHandler;->jsInternalKeys:Ljava/util/Set;

    invoke-interface {v4, v3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_0

    if-eqz v2, :cond_0

    invoke-direct {p0, v2}, Lcom/adapty/ui/internal/store/AnalyticsEffectHandler;->normalizeJsonValue(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    invoke-interface {v0, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_1
    const-string v1, "event_type"

    invoke-virtual {p1}, Lcom/adapty/ui/internal/store/Effect$LogFlowEvent;->getName()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {p1}, Lcom/adapty/ui/internal/store/Effect$LogFlowEvent;->getParams()Ljava/util/Map;

    move-result-object p1

    const-string v1, "instanceId"

    invoke-interface {p1, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    instance-of v1, p1, Ljava/lang/String;

    if-eqz v1, :cond_2

    check-cast p1, Ljava/lang/String;

    goto :goto_1

    :cond_2
    const/4 p1, 0x0

    :goto_1
    if-eqz p1, :cond_3

    const-string v1, "screen_id"

    invoke-interface {v0, v1, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_3
    return-object v0
.end method


# virtual methods
.method public handle(Lcom/adapty/ui/internal/store/Effect;Lkotlin/jvm/functions/Function1;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/store/Effect;",
            "Lkotlin/jvm/functions/Function1;",
            ")V"
        }
    .end annotation

    const-string v0, "effect"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "dispatch"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of p2, p1, Lcom/adapty/ui/internal/store/Effect$LogShowFlow;

    if-eqz p2, :cond_0

    sget-object p2, Lcom/adapty/utils/AdaptyLogLevel;->VERBOSE:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance v0, Lcom/adapty/ui/internal/store/AnalyticsEffectHandler$handle$1;

    invoke-direct {v0, p0}, Lcom/adapty/ui/internal/store/AnalyticsEffectHandler$handle$1;-><init>(Lcom/adapty/ui/internal/store/AnalyticsEffectHandler;)V

    invoke-static {p2, v0}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    check-cast p1, Lcom/adapty/ui/internal/store/Effect$LogShowFlow;

    invoke-virtual {p1}, Lcom/adapty/ui/internal/store/Effect$LogShowFlow;->getFlow()Lcom/adapty/models/AdaptyFlow;

    move-result-object p1

    new-instance p2, Lcom/adapty/ui/internal/store/AnalyticsEffectHandler$handle$2;

    invoke-direct {p2, p0}, Lcom/adapty/ui/internal/store/AnalyticsEffectHandler$handle$2;-><init>(Lcom/adapty/ui/internal/store/AnalyticsEffectHandler;)V

    invoke-static {p1, p2}, Lcom/adapty/Adapty;->logShowFlow(Lcom/adapty/models/AdaptyFlow;Lcom/adapty/utils/ErrorCallback;)V

    return-void

    :cond_0
    instance-of p2, p1, Lcom/adapty/ui/internal/store/Effect$LogFlowEvent;

    if-eqz p2, :cond_1

    sget-object p2, Lcom/adapty/utils/AdaptyLogLevel;->VERBOSE:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance v0, Lcom/adapty/ui/internal/store/AnalyticsEffectHandler$handle$3;

    invoke-direct {v0, p0, p1}, Lcom/adapty/ui/internal/store/AnalyticsEffectHandler$handle$3;-><init>(Lcom/adapty/ui/internal/store/AnalyticsEffectHandler;Lcom/adapty/ui/internal/store/Effect;)V

    invoke-static {p2, v0}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    move-object p2, p1

    check-cast p2, Lcom/adapty/ui/internal/store/Effect$LogFlowEvent;

    invoke-virtual {p2}, Lcom/adapty/ui/internal/store/Effect$LogFlowEvent;->getFlow()Lcom/adapty/models/AdaptyFlow;

    move-result-object v0

    invoke-virtual {p2}, Lcom/adapty/ui/internal/store/Effect$LogFlowEvent;->getViewConfigurationId()Ljava/lang/String;

    move-result-object v1

    invoke-direct {p0, p2}, Lcom/adapty/ui/internal/store/AnalyticsEffectHandler;->toEventProperties(Lcom/adapty/ui/internal/store/Effect$LogFlowEvent;)Ljava/util/Map;

    move-result-object p2

    new-instance v2, Lcom/adapty/ui/internal/store/AnalyticsEffectHandler$handle$4;

    invoke-direct {v2, p0, p1}, Lcom/adapty/ui/internal/store/AnalyticsEffectHandler$handle$4;-><init>(Lcom/adapty/ui/internal/store/AnalyticsEffectHandler;Lcom/adapty/ui/internal/store/Effect;)V

    invoke-static {v0, v1, p2, v2}, Lcom/adapty/Adapty;->logFlowEvent(Lcom/adapty/models/AdaptyFlow;Ljava/lang/String;Ljava/util/Map;Lcom/adapty/utils/ErrorCallback;)V

    :cond_1
    return-void
.end method
