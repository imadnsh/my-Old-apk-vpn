.class public final LFc2;
.super Ld20;
.source "SourceFile"


# static fields
.field public static final f:Luq1;


# instance fields
.field public a:Landroid/view/MotionEvent;

.field public b:LGc2;

.field public c:S

.field public d:F

.field public e:F


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Luq1;

    const/4 v1, 0x3

    invoke-direct {v0, v1}, Luq1;-><init>(I)V

    sput-object v0, LFc2;->f:Luq1;

    return-void
.end method


# virtual methods
.method public final canCoalesce()Z
    .locals 4

    iget-object v0, p0, LFc2;->b:LGc2;

    invoke-static {v0}, LR81;->m(Ljava/lang/Object;)V

    sget-object v1, LEc2;->a:[I

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    aget v0, v1, v0

    const/4 v1, 0x1

    if-eq v0, v1, :cond_1

    const/4 v2, 0x2

    if-eq v0, v2, :cond_1

    const/4 v2, 0x3

    if-eq v0, v2, :cond_1

    const/4 v2, 0x4

    if-ne v0, v2, :cond_0

    return v1

    :cond_0
    new-instance v0, Ljava/lang/RuntimeException;

    iget-object v1, p0, LFc2;->b:LGc2;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Unknown touch event type: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    const/4 v0, 0x0

    return v0
.end method

.method public final dispatch(Lcom/facebook/react/uimanager/events/RCTEventEmitter;)V
    .locals 1

    const-string v0, "rctEventEmitter"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LFc2;->a:Landroid/view/MotionEvent;

    if-nez v0, :cond_0

    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Cannot dispatch a TouchEvent that has no MotionEvent; the TouchEvent has been recycled"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    const-string v0, "Fc2"

    invoke-static {v0, p1}, Lcom/facebook/react/bridge/ReactSoftExceptionLogger;->logSoftException(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void

    :cond_0
    invoke-static {p1, p0}, Lsh0;->W(Lcom/facebook/react/uimanager/events/RCTEventEmitter;LFc2;)V

    return-void
.end method

.method public final dispatchModern(Lcom/facebook/react/uimanager/events/RCTModernEventEmitter;)V
    .locals 13

    const-string v0, "rctEventEmitter"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LFc2;->a:Landroid/view/MotionEvent;

    if-nez v0, :cond_0

    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Cannot dispatch a TouchEvent that has no MotionEvent; the TouchEvent has been recycled"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    const-string v1, "Fc2"

    invoke-static {v1, v0}, Lcom/facebook/react/bridge/ReactSoftExceptionLogger;->logSoftException(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void

    :cond_0
    invoke-virtual {p0}, Ld20;->getViewTag()I

    move-result v0

    invoke-virtual {p0}, Ld20;->getSurfaceId()I

    move-result v2

    const/4 v3, -0x1

    const/4 v4, 0x2

    const/4 v9, 0x1

    if-ne v2, v3, :cond_1

    move v2, v9

    goto :goto_0

    :cond_1
    move v2, v4

    :goto_0
    if-ne v2, v9, :cond_3

    rem-int/lit8 v3, v0, 0xa

    if-ne v3, v9, :cond_2

    goto :goto_1

    :cond_2
    rem-int/2addr v0, v4

    if-nez v0, :cond_3

    move v2, v4

    :cond_3
    :goto_1
    if-eq v2, v9, :cond_e

    if-eq v2, v4, :cond_4

    return-void

    :cond_4
    invoke-virtual {p0}, LFc2;->getEventName()Ljava/lang/String;

    move-result-object v0

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "TouchesHelper.sentTouchEventModern("

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ")"

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lje0;->i(Ljava/lang/String;)V

    :try_start_0
    iget-object v0, p0, LFc2;->b:LGc2;

    invoke-static {v0}, LR81;->m(Ljava/lang/Object;)V

    iget-object v2, p0, LFc2;->a:Landroid/view/MotionEvent;

    invoke-static {v2}, LR81;->m(Ljava/lang/Object;)V

    invoke-static {p0}, Lsh0;->z(LFc2;)[Lcom/facebook/react/bridge/WritableMap;

    move-result-object v3

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    const/4 v5, 0x0

    const/4 v10, 0x0

    if-eqz v0, :cond_a

    if-eq v0, v9, :cond_9

    if-eq v0, v4, :cond_6

    const/4 v2, 0x3

    if-ne v0, v2, :cond_5

    new-array v0, v5, [Lcom/facebook/react/bridge/WritableMap;

    move-object v11, v0

    move-object v0, v3

    goto :goto_6

    :catchall_0
    move-exception v0

    goto/16 :goto_9

    :cond_5
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v0

    :cond_6
    array-length v0, v3

    new-array v0, v0, [Lcom/facebook/react/bridge/WritableMap;

    :goto_2
    array-length v2, v3

    if-ge v5, v2, :cond_8

    aget-object v2, v3, v5

    if-eqz v2, :cond_7

    invoke-interface {v2}, Lcom/facebook/react/bridge/WritableMap;->copy()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v2

    goto :goto_3

    :cond_7
    move-object v2, v10

    :goto_3
    aput-object v2, v0, v5

    add-int/lit8 v5, v5, 0x1

    goto :goto_2

    :cond_8
    :goto_4
    move-object v11, v3

    goto :goto_6

    :cond_9
    invoke-virtual {v2}, Landroid/view/MotionEvent;->getActionIndex()I

    move-result v0

    aget-object v2, v3, v0

    aput-object v10, v3, v0

    new-array v0, v9, [Lcom/facebook/react/bridge/WritableMap;

    aput-object v2, v0, v5

    goto :goto_4

    :cond_a
    invoke-virtual {v2}, Landroid/view/MotionEvent;->getActionIndex()I

    move-result v0

    aget-object v0, v3, v0

    if-eqz v0, :cond_b

    invoke-interface {v0}, Lcom/facebook/react/bridge/WritableMap;->copy()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    goto :goto_5

    :cond_b
    move-object v0, v10

    :goto_5
    new-array v2, v9, [Lcom/facebook/react/bridge/WritableMap;

    aput-object v0, v2, v5

    move-object v0, v2

    goto :goto_4

    :goto_6
    invoke-static {v0}, LpY0;->y([Ljava/lang/Object;)Li1;

    move-result-object v12

    :goto_7
    invoke-virtual {v12}, Li1;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_d

    invoke-virtual {v12}, Li1;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/facebook/react/bridge/WritableMap;

    if-eqz v2, :cond_c

    invoke-interface {v2}, Lcom/facebook/react/bridge/WritableMap;->copy()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v2

    invoke-static {v9, v0}, Lsh0;->I(Z[Lcom/facebook/react/bridge/WritableMap;)Lcom/facebook/react/bridge/WritableArray;

    move-result-object v3

    invoke-static {v9, v11}, Lsh0;->I(Z[Lcom/facebook/react/bridge/WritableMap;)Lcom/facebook/react/bridge/WritableArray;

    move-result-object v4

    const-string v5, "changedTouches"

    invoke-interface {v2, v5, v3}, Lcom/facebook/react/bridge/WritableMap;->putArray(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V

    const-string v3, "touches"

    invoke-interface {v2, v3, v4}, Lcom/facebook/react/bridge/WritableMap;->putArray(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V

    move-object v7, v2

    goto :goto_8

    :cond_c
    move-object v7, v10

    :goto_8
    invoke-virtual {p0}, Ld20;->getSurfaceId()I

    move-result v2

    invoke-virtual {p0}, Ld20;->getViewTag()I

    move-result v3

    invoke-virtual {p0}, LFc2;->getEventName()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p0}, LFc2;->canCoalesce()Z

    move-result v5

    invoke-virtual {p0}, LFc2;->getEventCategory()I

    move-result v8

    const/4 v6, 0x0

    move-object v1, p1

    invoke-interface/range {v1 .. v8}, Lcom/facebook/react/uimanager/events/RCTModernEventEmitter;->receiveEvent(IILjava/lang/String;ZILcom/facebook/react/bridge/WritableMap;I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_7

    :cond_d
    invoke-static {}, Landroid/os/Trace;->endSection()V

    return-void

    :goto_9
    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw v0

    :cond_e
    invoke-static {p1, p0}, Lsh0;->W(Lcom/facebook/react/uimanager/events/RCTEventEmitter;LFc2;)V

    return-void
.end method

.method public final getCoalescingKey()S
    .locals 1

    iget-short v0, p0, LFc2;->c:S

    return v0
.end method

.method public final getEventCategory()I
    .locals 3

    iget-object v0, p0, LFc2;->b:LGc2;

    const/4 v1, 0x2

    if-nez v0, :cond_0

    return v1

    :cond_0
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    if-eqz v0, :cond_4

    const/4 v2, 0x1

    if-eq v0, v2, :cond_3

    if-eq v0, v1, :cond_2

    const/4 v1, 0x3

    if-ne v0, v1, :cond_1

    goto :goto_0

    :cond_1
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v0

    :cond_2
    const/4 v0, 0x4

    return v0

    :cond_3
    :goto_0
    return v2

    :cond_4
    const/4 v0, 0x0

    return v0
.end method

.method public final getEventName()Ljava/lang/String;
    .locals 2

    sget-object v0, LGc2;->b:Lwg1;

    iget-object v1, p0, LFc2;->b:LGc2;

    invoke-static {v1}, LR81;->m(Ljava/lang/Object;)V

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v0, v1, LGc2;->a:Ljava/lang/String;

    return-object v0
.end method

.method public final onDispose()V
    .locals 2

    iget-object v0, p0, LFc2;->a:Landroid/view/MotionEvent;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/view/MotionEvent;->recycle()V

    :cond_0
    const/4 v0, 0x0

    iput-object v0, p0, LFc2;->a:Landroid/view/MotionEvent;

    :try_start_0
    sget-object v0, LFc2;->f:Luq1;

    invoke-virtual {v0, p0}, Luq1;->a(Ljava/lang/Object;)Z
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception v0

    const-string v1, "Fc2"

    invoke-static {v1, v0}, Lcom/facebook/react/bridge/ReactSoftExceptionLogger;->logSoftException(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method
