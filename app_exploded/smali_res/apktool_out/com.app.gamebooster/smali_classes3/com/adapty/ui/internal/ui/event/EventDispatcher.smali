.class public final Lcom/adapty/ui/internal/ui/event/EventDispatcher;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/ui/internal/ui/event/EventDispatcher$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0002\u0008\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010!\n\u0002\u0008\u0005\u0008\u0000\u0018\u0000 ,2\u00020\u0001:\u0001,B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J!\u0010\u0008\u001a\u00020\u00072\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0008\u0010\tJ/\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000e\u001a\u00020\r\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J#\u0010\u0013\u001a\u0008\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J)\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00042\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0008\u0010\u000e\u001a\u0004\u0018\u00010\r\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u001f\u0010\u0019\u001a\u00020\u00182\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0019\u0010\u001aR\u001a\u0010\u001d\u001a\u0008\u0012\u0004\u0012\u00020\u001c0\u001b8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001d\u0010\u001eR\u001d\u0010 \u001a\u0008\u0012\u0004\u0012\u00020\u001c0\u001f8\u0006\u00a2\u0006\u000c\n\u0004\u0008 \u0010!\u001a\u0004\u0008\"\u0010#R,\u0010&\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040%\u0012\u0004\u0012\u00020\u00180$8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008&\u0010\'R2\u0010)\u001a \u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\r0%\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00120(0$8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008)\u0010\'R\u0016\u0010*\u001a\u00020\r8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008*\u0010+\u00a8\u0006-"
    }
    d2 = {
        "Lcom/adapty/ui/internal/ui/event/EventDispatcher;",
        "",
        "<init>",
        "()V",
        "",
        "screenInstanceId",
        "eventId",
        "LTi2;",
        "incrementFireCount",
        "(Ljava/lang/String;Ljava/lang/String;)V",
        "Lcom/adapty/ui/internal/ui/event/LifecyclePhase;",
        "phase",
        "transitionId",
        "",
        "epoch",
        "publishLifecycle",
        "(Lcom/adapty/ui/internal/ui/event/LifecyclePhase;Ljava/lang/String;Ljava/lang/String;J)V",
        "",
        "Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Lifecycle;",
        "lifecycleHistoryFor",
        "(Ljava/lang/String;J)Ljava/util/List;",
        "customId",
        "publishCustom",
        "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V",
        "",
        "fireCount",
        "(Ljava/lang/String;Ljava/lang/String;)I",
        "LS31;",
        "Lcom/adapty/ui/internal/ui/event/DispatchedEvent;",
        "_events",
        "LS31;",
        "LmT1;",
        "events",
        "LmT1;",
        "getEvents",
        "()LmT1;",
        "",
        "Lkotlin/Pair;",
        "fireCounts",
        "Ljava/util/Map;",
        "",
        "lifecycleHistoryByScope",
        "sequenceCounter",
        "J",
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
.field private static final Companion:Lcom/adapty/ui/internal/ui/event/EventDispatcher$Companion;

.field public static final EXTRA_BUFFER_CAPACITY:I = 0x10
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final REPLAY_SIZE:I = 0x10
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field


# instance fields
.field private final _events:LS31;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LS31;"
        }
    .end annotation
.end field

.field private final events:LmT1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LmT1;"
        }
    .end annotation
.end field

.field private final fireCounts:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Lkotlin/Pair<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private final lifecycleHistoryByScope:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Lkotlin/Pair<",
            "Ljava/lang/String;",
            "Ljava/lang/Long;",
            ">;",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Lifecycle;",
            ">;>;"
        }
    .end annotation
.end field

.field private volatile sequenceCounter:J


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/adapty/ui/internal/ui/event/EventDispatcher$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/adapty/ui/internal/ui/event/EventDispatcher$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/adapty/ui/internal/ui/event/EventDispatcher;->Companion:Lcom/adapty/ui/internal/ui/event/EventDispatcher$Companion;

    return-void
.end method

.method public constructor <init>()V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    const/4 v1, 0x4

    const/16 v2, 0x10

    invoke-static {v2, v2, v0, v1}, LU51;->d(IILcr;I)LpT1;

    move-result-object v0

    iput-object v0, p0, Lcom/adapty/ui/internal/ui/event/EventDispatcher;->_events:LS31;

    new-instance v1, LsD1;

    invoke-direct {v1, v0}, LsD1;-><init>(LpT1;)V

    iput-object v1, p0, Lcom/adapty/ui/internal/ui/event/EventDispatcher;->events:LmT1;

    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object v0, p0, Lcom/adapty/ui/internal/ui/event/EventDispatcher;->fireCounts:Ljava/util/Map;

    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object v0, p0, Lcom/adapty/ui/internal/ui/event/EventDispatcher;->lifecycleHistoryByScope:Ljava/util/Map;

    return-void
.end method

.method private final incrementFireCount(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    if-nez p1, :cond_0

    const-string p1, ""

    :cond_0
    new-instance v0, Lkotlin/Pair;

    invoke-direct {v0, p1, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/adapty/ui/internal/ui/event/EventDispatcher;->fireCounts:Ljava/util/Map;

    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/Integer;

    if-eqz p2, :cond_1

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p2

    goto :goto_0

    :cond_1
    const/4 p2, 0x0

    :goto_0
    add-int/lit8 p2, p2, 0x1

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    invoke-interface {p1, v0, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final declared-synchronized fireCount(Ljava/lang/String;Ljava/lang/String;)I
    .locals 2

    monitor-enter p0

    :try_start_0
    const-string v0, "eventId"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/event/EventDispatcher;->fireCounts:Ljava/util/Map;

    if-nez p1, :cond_0

    const-string p1, ""

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_0
    :goto_0
    new-instance v1, Lkotlin/Pair;

    invoke-direct {v1, p1, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Integer;

    if-eqz p1, :cond_1

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :cond_1
    const/4 p1, 0x0

    :goto_1
    monitor-exit p0

    return p1

    :goto_2
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public final getEvents()LmT1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LmT1;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/event/EventDispatcher;->events:LmT1;

    return-object v0
.end method

.method public final declared-synchronized lifecycleHistoryFor(Ljava/lang/String;J)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "J)",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Lifecycle;",
            ">;"
        }
    .end annotation

    monitor-enter p0

    :try_start_0
    const-string v0, "screenInstanceId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/event/EventDispatcher;->lifecycleHistoryByScope:Ljava/util/Map;

    invoke-static {p2, p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p2

    new-instance p3, Lkotlin/Pair;

    invoke-direct {p3, p1, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-interface {v0, p3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/List;

    if-eqz p1, :cond_0

    check-cast p1, Ljava/lang/Iterable;

    invoke-static {p1}, Ltz;->u1(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object p1

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    const/4 p1, 0x0

    :goto_0
    if-nez p1, :cond_1

    sget-object p1, Ls00;->a:Ls00;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_1
    monitor-exit p0

    return-object p1

    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public final declared-synchronized publishCustom(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V
    .locals 7

    monitor-enter p0

    :try_start_0
    const-string v0, "customId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p2, p1}, Lcom/adapty/ui/internal/ui/event/EventDispatcher;->incrementFireCount(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/event/EventDispatcher;->_events:LS31;

    new-instance v1, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Custom;

    iget-wide v4, p0, Lcom/adapty/ui/internal/ui/event/EventDispatcher;->sequenceCounter:J

    const-wide/16 v2, 0x1

    add-long/2addr v2, v4

    iput-wide v2, p0, Lcom/adapty/ui/internal/ui/event/EventDispatcher;->sequenceCounter:J

    move-object v2, p1

    move-object v3, p2

    move-object v6, p3

    invoke-direct/range {v1 .. v6}, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Custom;-><init>(Ljava/lang/String;Ljava/lang/String;JLjava/lang/Long;)V

    invoke-interface {v0, v1}, LS31;->b(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    move-object p1, v0

    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public final declared-synchronized publishLifecycle(Lcom/adapty/ui/internal/ui/event/LifecyclePhase;Ljava/lang/String;Ljava/lang/String;J)V
    .locals 9

    monitor-enter p0

    :try_start_0
    const-string v0, "phase"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "screenInstanceId"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Lcom/adapty/ui/internal/ui/event/LifecyclePhase;->getKey()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, p2, v0}, Lcom/adapty/ui/internal/ui/event/EventDispatcher;->incrementFireCount(Ljava/lang/String;Ljava/lang/String;)V

    iget-wide v5, p0, Lcom/adapty/ui/internal/ui/event/EventDispatcher;->sequenceCounter:J

    const-wide/16 v0, 0x1

    add-long/2addr v0, v5

    iput-wide v0, p0, Lcom/adapty/ui/internal/ui/event/EventDispatcher;->sequenceCounter:J

    new-instance v1, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Lifecycle;

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move-wide v7, p4

    invoke-direct/range {v1 .. v8}, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Lifecycle;-><init>(Lcom/adapty/ui/internal/ui/event/LifecyclePhase;Ljava/lang/String;Ljava/lang/String;JJ)V

    iget-object p1, p0, Lcom/adapty/ui/internal/ui/event/EventDispatcher;->_events:LS31;

    invoke-interface {p1, v1}, LS31;->b(Ljava/lang/Object;)Z

    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    new-instance p2, Lkotlin/Pair;

    invoke-direct {p2, v3, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-object p1, Lcom/adapty/ui/internal/ui/event/LifecyclePhase;->DID_DISAPPEAR:Lcom/adapty/ui/internal/ui/event/LifecyclePhase;

    if-ne v2, p1, :cond_0

    iget-object p1, p0, Lcom/adapty/ui/internal/ui/event/EventDispatcher;->lifecycleHistoryByScope:Ljava/util/Map;

    invoke-interface {p1, p2}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :catchall_0
    move-exception v0

    move-object p1, v0

    goto :goto_1

    :cond_0
    iget-object p1, p0, Lcom/adapty/ui/internal/ui/event/EventDispatcher;->lifecycleHistoryByScope:Ljava/util/Map;

    invoke-interface {p1, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p3

    if-nez p3, :cond_1

    new-instance p3, Ljava/util/ArrayList;

    invoke-direct {p3}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p1, p2, p3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1
    check-cast p3, Ljava/util/List;

    invoke-interface {p3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_0
    monitor-exit p0

    return-void

    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method
