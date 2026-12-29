.class public abstract Ld20;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final Companion:La20;

.field private static uniqueIdCounter:I


# instance fields
.field private eventAnimationDriverMatchSpecCached:Lb20;

.field private isInitialized:Z

.field private surfaceId:I

.field private timestampMs:J

.field private final uniqueID:I

.field private viewTag:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, La20;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Ld20;->Companion:La20;

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    sget v0, Ld20;->uniqueIdCounter:I

    add-int/lit8 v1, v0, 0x1

    sput v1, Ld20;->uniqueIdCounter:I

    iput v0, p0, Ld20;->uniqueID:I

    return-void
.end method

.method public constructor <init>(I)V
    .locals 2

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    sget v0, Ld20;->uniqueIdCounter:I

    add-int/lit8 v1, v0, 0x1

    sput v1, Ld20;->uniqueIdCounter:I

    iput v0, p0, Ld20;->uniqueID:I

    .line 5
    invoke-virtual {p0, p1}, Ld20;->init(I)V

    return-void
.end method

.method public constructor <init>(II)V
    .locals 2

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    sget v0, Ld20;->uniqueIdCounter:I

    add-int/lit8 v1, v0, 0x1

    sput v1, Ld20;->uniqueIdCounter:I

    iput v0, p0, Ld20;->uniqueID:I

    .line 8
    invoke-virtual {p0, p1, p2}, Ld20;->init(II)V

    return-void
.end method


# virtual methods
.method public canCoalesce()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public coalesce(Ld20;)Ld20;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ld20;",
            ")",
            "Ld20;"
        }
    .end annotation

    iget-wide v0, p0, Ld20;->timestampMs:J

    if-eqz p1, :cond_0

    iget-wide v2, p1, Ld20;->timestampMs:J

    goto :goto_0

    :cond_0
    const-wide/16 v2, 0x0

    :goto_0
    cmp-long v0, v0, v2

    if-ltz v0, :cond_1

    return-object p0

    :cond_1
    return-object p1
.end method

.method public dispatch(Lcom/facebook/react/uimanager/events/RCTEventEmitter;)V
    .locals 3
    .annotation runtime LlR;
    .end annotation

    const-string v0, "rctEventEmitter"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget v0, p0, Ld20;->viewTag:I

    invoke-virtual {p0}, Ld20;->internal_getEventNameCompat()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0}, Ld20;->getEventData()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v2

    invoke-interface {p1, v0, v1, v2}, Lcom/facebook/react/uimanager/events/RCTEventEmitter;->receiveEvent(ILjava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    return-void
.end method

.method public dispatchModern(Lcom/facebook/react/uimanager/events/RCTModernEventEmitter;)V
    .locals 9

    const-string v0, "rctEventEmitter"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget v2, p0, Ld20;->surfaceId:I

    const/4 v0, -0x1

    if-eq v2, v0, :cond_0

    iget v3, p0, Ld20;->viewTag:I

    invoke-virtual {p0}, Ld20;->internal_getEventNameCompat()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p0}, Ld20;->canCoalesce()Z

    move-result v5

    invoke-virtual {p0}, Ld20;->getCoalescingKey()S

    move-result v6

    invoke-virtual {p0}, Ld20;->getEventData()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v7

    invoke-virtual {p0}, Ld20;->getEventCategory()I

    move-result v8

    move-object v1, p1

    invoke-interface/range {v1 .. v8}, Lcom/facebook/react/uimanager/events/RCTModernEventEmitter;->receiveEvent(IILjava/lang/String;ZILcom/facebook/react/bridge/WritableMap;I)V

    return-void

    :cond_0
    move-object v1, p1

    invoke-virtual {p0, v1}, Ld20;->dispatch(Lcom/facebook/react/uimanager/events/RCTEventEmitter;)V

    return-void
.end method

.method public final dispose()V
    .locals 1

    const/4 v0, 0x0

    iput-boolean v0, p0, Ld20;->isInitialized:Z

    invoke-virtual {p0}, Ld20;->onDispose()V

    return-void
.end method

.method public experimental_isSynchronous()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public getCoalescingKey()S
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public getEventAnimationDriverMatchSpec()Lb20;
    .locals 1

    iget-object v0, p0, Ld20;->eventAnimationDriverMatchSpecCached:Lb20;

    if-nez v0, :cond_0

    new-instance v0, Lc20;

    invoke-direct {v0, p0}, Lc20;-><init>(Ld20;)V

    iput-object v0, p0, Ld20;->eventAnimationDriverMatchSpecCached:Lb20;

    :cond_0
    iget-object v0, p0, Ld20;->eventAnimationDriverMatchSpecCached:Lb20;

    return-object v0
.end method

.method public getEventCategory()I
    .locals 1

    const/4 v0, 0x2

    return v0
.end method

.method public getEventData()Lcom/facebook/react/bridge/WritableMap;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public abstract getEventName()Ljava/lang/String;
.end method

.method public final getSurfaceId()I
    .locals 1

    iget v0, p0, Ld20;->surfaceId:I

    return v0
.end method

.method public final getTimestampMs()J
    .locals 2

    iget-wide v0, p0, Ld20;->timestampMs:J

    return-wide v0
.end method

.method public final getUniqueID()I
    .locals 1

    iget v0, p0, Ld20;->uniqueID:I

    return v0
.end method

.method public final getViewTag()I
    .locals 1

    iget v0, p0, Ld20;->viewTag:I

    return v0
.end method

.method public final init(I)V
    .locals 1
    .annotation runtime LlR;
    .end annotation

    const/4 v0, -0x1

    .line 3
    invoke-virtual {p0, v0, p1}, Ld20;->init(II)V

    return-void
.end method

.method public final init(II)V
    .locals 2

    .line 1
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v0

    .line 2
    invoke-virtual {p0, p1, p2, v0, v1}, Ld20;->init(IIJ)V

    return-void
.end method

.method public final init(IIJ)V
    .locals 0

    .line 4
    iput p1, p0, Ld20;->surfaceId:I

    .line 5
    iput p2, p0, Ld20;->viewTag:I

    .line 6
    iput-wide p3, p0, Ld20;->timestampMs:J

    const/4 p1, 0x1

    .line 7
    iput-boolean p1, p0, Ld20;->isInitialized:Z

    return-void
.end method

.method public final internal_experimental_isSynchronous$ReactAndroid_release()Z
    .locals 1

    invoke-virtual {p0}, Ld20;->experimental_isSynchronous()Z

    move-result v0

    return v0
.end method

.method public final internal_getEventCategory$ReactAndroid_release()I
    .locals 1

    invoke-virtual {p0}, Ld20;->getEventCategory()I

    move-result v0

    return v0
.end method

.method public final internal_getEventData$ReactAndroid_release()Lcom/facebook/react/bridge/WritableMap;
    .locals 1

    invoke-virtual {p0}, Ld20;->getEventData()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    return-object v0
.end method

.method public final internal_getEventNameCompat()Ljava/lang/String;
    .locals 1

    invoke-virtual {p0}, Ld20;->getEventName()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final isInitialized()Z
    .locals 1

    iget-boolean v0, p0, Ld20;->isInitialized:Z

    return v0
.end method

.method public onDispose()V
    .locals 0

    return-void
.end method
