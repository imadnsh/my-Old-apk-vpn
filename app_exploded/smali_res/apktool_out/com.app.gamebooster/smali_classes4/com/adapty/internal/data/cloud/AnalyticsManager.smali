.class public final Lcom/adapty/internal/data/cloud/AnalyticsManager;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/adapty/internal/data/cloud/AnalyticsTracker;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J>\u0010\u000f\u001a\u00020\u000c2\u0006\u0010\u0008\u001a\u00020\u00072\"\u0010\u000e\u001a\u001e\u0008\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u000c0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\r0\tH\u0016\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J^\u0010\u0017\u001a\u00020\u000c2\u0006\u0010\u0012\u001a\u00020\u00112\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\r\u0018\u00010\u00132\"\u0010\u000e\u001a\u001e\u0008\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u000c0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\r0\t2\u0008\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u0017\u0010\u0018R\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0002\u0010\u0019R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0004\u0010\u001a\u0082\u0002\u0004\n\u0002\u0008\u0019\u00a8\u0006\u001b"
    }
    d2 = {
        "Lcom/adapty/internal/data/cloud/AnalyticsManager;",
        "Lcom/adapty/internal/data/cloud/AnalyticsTracker;",
        "eventRecorder",
        "Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher;",
        "eventQueueDispatcher",
        "<init>",
        "(Lcom/adapty/internal/data/cloud/AnalyticsTracker;Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher;)V",
        "Lcom/adapty/internal/data/models/AnalyticsEvent$CustomData;",
        "customData",
        "Lkotlin/Function2;",
        "Lcom/adapty/internal/data/models/AnalyticsEvent;",
        "LyF;",
        "LTi2;",
        "",
        "onEventRegistered",
        "trackSystemEvent",
        "(Lcom/adapty/internal/data/models/AnalyticsEvent$CustomData;Lkotlin/jvm/functions/Function2;)V",
        "",
        "eventName",
        "",
        "subMap",
        "Lcom/adapty/utils/ErrorCallback;",
        "completion",
        "trackEvent",
        "(Ljava/lang/String;Ljava/util/Map;Lkotlin/jvm/functions/Function2;Lcom/adapty/utils/ErrorCallback;)V",
        "Lcom/adapty/internal/data/cloud/AnalyticsTracker;",
        "Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher;",
        "adapty_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final eventQueueDispatcher:Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher;

.field private final eventRecorder:Lcom/adapty/internal/data/cloud/AnalyticsTracker;


# direct methods
.method public constructor <init>(Lcom/adapty/internal/data/cloud/AnalyticsTracker;Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher;)V
    .locals 1

    const-string v0, "eventRecorder"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "eventQueueDispatcher"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/internal/data/cloud/AnalyticsManager;->eventRecorder:Lcom/adapty/internal/data/cloud/AnalyticsTracker;

    iput-object p2, p0, Lcom/adapty/internal/data/cloud/AnalyticsManager;->eventQueueDispatcher:Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher;

    return-void
.end method

.method public static final synthetic access$getEventQueueDispatcher$p(Lcom/adapty/internal/data/cloud/AnalyticsManager;)Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher;
    .locals 0

    iget-object p0, p0, Lcom/adapty/internal/data/cloud/AnalyticsManager;->eventQueueDispatcher:Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher;

    return-object p0
.end method


# virtual methods
.method public trackEvent(Ljava/lang/String;Ljava/util/Map;Lkotlin/jvm/functions/Function2;Lcom/adapty/utils/ErrorCallback;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/jvm/functions/Function2;",
            "Lcom/adapty/utils/ErrorCallback;",
            ")V"
        }
    .end annotation

    const-string v0, "eventName"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "onEventRegistered"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p3, p0, Lcom/adapty/internal/data/cloud/AnalyticsManager;->eventRecorder:Lcom/adapty/internal/data/cloud/AnalyticsTracker;

    new-instance v0, Lcom/adapty/internal/data/cloud/AnalyticsManager$trackEvent$1;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lcom/adapty/internal/data/cloud/AnalyticsManager$trackEvent$1;-><init>(Lcom/adapty/internal/data/cloud/AnalyticsManager;LyF;)V

    invoke-interface {p3, p1, p2, v0, p4}, Lcom/adapty/internal/data/cloud/AnalyticsTracker;->trackEvent(Ljava/lang/String;Ljava/util/Map;Lkotlin/jvm/functions/Function2;Lcom/adapty/utils/ErrorCallback;)V

    return-void
.end method

.method public trackSystemEvent(Lcom/adapty/internal/data/models/AnalyticsEvent$CustomData;Lkotlin/jvm/functions/Function2;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/internal/data/models/AnalyticsEvent$CustomData;",
            "Lkotlin/jvm/functions/Function2;",
            ")V"
        }
    .end annotation

    const-string v0, "customData"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "onEventRegistered"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p2, p0, Lcom/adapty/internal/data/cloud/AnalyticsManager;->eventRecorder:Lcom/adapty/internal/data/cloud/AnalyticsTracker;

    new-instance v0, Lcom/adapty/internal/data/cloud/AnalyticsManager$trackSystemEvent$1;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lcom/adapty/internal/data/cloud/AnalyticsManager$trackSystemEvent$1;-><init>(Lcom/adapty/internal/data/cloud/AnalyticsManager;LyF;)V

    invoke-interface {p2, p1, v0}, Lcom/adapty/internal/data/cloud/AnalyticsTracker;->trackSystemEvent(Lcom/adapty/internal/data/models/AnalyticsEvent$CustomData;Lkotlin/jvm/functions/Function2;)V

    return-void
.end method
