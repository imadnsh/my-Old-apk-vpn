.class public final LKd1;
.super Ld20;
.source "SourceFile"


# instance fields
.field public final synthetic a:I

.field public final b:Z


# direct methods
.method public synthetic constructor <init>(IIIZ)V
    .locals 0

    iput p3, p0, LKd1;->a:I

    invoke-direct {p0, p1, p2}, Ld20;-><init>(II)V

    iput-boolean p4, p0, LKd1;->b:Z

    return-void
.end method


# virtual methods
.method public getCoalescingKey()S
    .locals 1

    iget v0, p0, LKd1;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0}, Ld20;->getCoalescingKey()S

    move-result v0

    return v0

    :pswitch_0
    const/4 v0, 0x0

    return v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final getEventData()Lcom/facebook/react/bridge/WritableMap;
    .locals 3

    iget v0, p0, LKd1;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v1, "createMap(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "target"

    invoke-virtual {p0}, Ld20;->getViewTag()I

    move-result v2

    invoke-interface {v0, v1, v2}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    const-string v1, "value"

    iget-boolean v2, p0, LKd1;->b:Z

    invoke-interface {v0, v1, v2}, Lcom/facebook/react/bridge/WritableMap;->putBoolean(Ljava/lang/String;Z)V

    return-object v0

    :pswitch_0
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v1, "createMap(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "isCancelled"

    iget-boolean v2, p0, LKd1;->b:Z

    invoke-interface {v0, v1, v2}, Lcom/facebook/react/bridge/WritableMap;->putBoolean(Ljava/lang/String;Z)V

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final getEventName()Ljava/lang/String;
    .locals 1

    iget v0, p0, LKd1;->a:I

    packed-switch v0, :pswitch_data_0

    const-string v0, "topChange"

    return-object v0

    :pswitch_0
    const-string v0, "topAnimationFinish"

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
