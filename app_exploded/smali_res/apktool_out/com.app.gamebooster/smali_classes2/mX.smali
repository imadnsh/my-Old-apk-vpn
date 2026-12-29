.class public final LmX;
.super Ld20;
.source "SourceFile"


# instance fields
.field public final synthetic a:I

.field public final b:I


# direct methods
.method public constructor <init>(II)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LmX;->a:I

    .line 1
    invoke-direct {p0, p1}, Ld20;-><init>(I)V

    iput p2, p0, LmX;->b:I

    return-void
.end method

.method public constructor <init>(III)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LmX;->a:I

    .line 2
    invoke-direct {p0, p1, p2}, Ld20;-><init>(II)V

    .line 3
    iput p3, p0, LmX;->b:I

    return-void
.end method


# virtual methods
.method public canCoalesce()Z
    .locals 1

    iget v0, p0, LmX;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0}, Ld20;->canCoalesce()Z

    move-result v0

    return v0

    :pswitch_0
    const/4 v0, 0x0

    return v0

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method

.method public dispatch(Lcom/facebook/react/uimanager/events/RCTEventEmitter;)V
    .locals 5

    iget v0, p0, LmX;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0, p1}, Ld20;->dispatch(Lcom/facebook/react/uimanager/events/RCTEventEmitter;)V

    return-void

    :pswitch_0
    const-string v0, "rctEventEmitter"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, Ld20;->getViewTag()I

    move-result v0

    invoke-virtual {p0}, Ld20;->internal_getEventNameCompat()Ljava/lang/String;

    move-result-object v1

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v2

    const-string v3, "createMap(...)"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "position"

    iget v4, p0, LmX;->b:I

    invoke-interface {v2, v3, v4}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    invoke-interface {p1, v0, v1, v2}, Lcom/facebook/react/uimanager/events/RCTEventEmitter;->receiveEvent(ILjava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    return-void

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method

.method public getEventData()Lcom/facebook/react/bridge/WritableMap;
    .locals 3

    iget v0, p0, LmX;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0}, Ld20;->getEventData()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    return-object v0

    :pswitch_0
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v1, "createMap(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "drawerState"

    iget v2, p0, LmX;->b:I

    invoke-interface {v0, v1, v2}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final getEventName()Ljava/lang/String;
    .locals 1

    iget v0, p0, LmX;->a:I

    packed-switch v0, :pswitch_data_0

    const-string v0, "topPageSelected"

    return-object v0

    :pswitch_0
    const-string v0, "topDrawerStateChanged"

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
