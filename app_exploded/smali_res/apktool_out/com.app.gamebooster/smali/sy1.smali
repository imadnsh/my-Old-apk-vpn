.class public final Lsy1;
.super Ld20;
.source "SourceFile"


# instance fields
.field public final synthetic a:I

.field public final b:Lcom/facebook/react/bridge/WritableMap;


# direct methods
.method public constructor <init>(IILcom/facebook/react/bridge/WritableMap;I)V
    .locals 0

    iput p4, p0, Lsy1;->a:I

    sparse-switch p4, :sswitch_data_0

    .line 2
    iput-object p3, p0, Lsy1;->b:Lcom/facebook/react/bridge/WritableMap;

    invoke-direct {p0, p1, p2}, Ld20;-><init>(II)V

    return-void

    .line 3
    :sswitch_0
    invoke-direct {p0, p1, p2}, Ld20;-><init>(II)V

    iput-object p3, p0, Lsy1;->b:Lcom/facebook/react/bridge/WritableMap;

    .line 4
    const-string p1, "navigationType"

    const-string p2, "other"

    invoke-interface {p3, p1, p2}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 5
    const-string p1, "isTopFrame"

    const/4 p2, 0x1

    invoke-interface {p3, p1, p2}, Lcom/facebook/react/bridge/WritableMap;->putBoolean(Ljava/lang/String;Z)V

    return-void

    .line 6
    :sswitch_1
    const-string p4, "mEventData"

    invoke-static {p3, p4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    invoke-direct {p0, p1, p2}, Ld20;-><init>(II)V

    .line 8
    iput-object p3, p0, Lsy1;->b:Lcom/facebook/react/bridge/WritableMap;

    return-void

    nop

    :sswitch_data_0
    .sparse-switch
        0x2 -> :sswitch_1
        0xb -> :sswitch_0
    .end sparse-switch
.end method

.method public synthetic constructor <init>(IILcom/facebook/react/bridge/WritableMap;IZ)V
    .locals 0

    .line 1
    iput p4, p0, Lsy1;->a:I

    invoke-direct {p0, p1, p2}, Ld20;-><init>(II)V

    iput-object p3, p0, Lsy1;->b:Lcom/facebook/react/bridge/WritableMap;

    return-void
.end method


# virtual methods
.method public canCoalesce()Z
    .locals 1

    iget v0, p0, Lsy1;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0}, Ld20;->canCoalesce()Z

    move-result v0

    return v0

    :pswitch_0
    const/4 v0, 0x0

    return v0

    :pswitch_1
    const/4 v0, 0x0

    return v0

    :pswitch_2
    const/4 v0, 0x0

    return v0

    :pswitch_3
    const/4 v0, 0x0

    return v0

    :pswitch_4
    const/4 v0, 0x0

    return v0

    :pswitch_5
    const/4 v0, 0x0

    return v0

    :pswitch_6
    const/4 v0, 0x0

    return v0

    :pswitch_7
    const/4 v0, 0x0

    return v0

    :pswitch_8
    const/4 v0, 0x0

    return v0

    :pswitch_9
    const/4 v0, 0x0

    return v0

    :pswitch_a
    const/4 v0, 0x0

    return v0

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public getCoalescingKey()S
    .locals 1

    iget v0, p0, Lsy1;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0}, Ld20;->getCoalescingKey()S

    move-result v0

    return v0

    :pswitch_0
    const/4 v0, 0x0

    return v0

    :pswitch_1
    const/4 v0, 0x0

    return v0

    :pswitch_2
    const/4 v0, 0x0

    return v0

    :pswitch_3
    const/4 v0, 0x0

    return v0

    :pswitch_4
    const/4 v0, 0x0

    return v0

    :pswitch_5
    const/4 v0, 0x0

    return v0

    :pswitch_6
    const/4 v0, 0x0

    return v0

    :pswitch_7
    const/4 v0, 0x0

    return v0

    :pswitch_8
    const/4 v0, 0x0

    return v0

    :pswitch_9
    const/4 v0, 0x0

    return v0

    :pswitch_a
    const/4 v0, 0x0

    return v0

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final getEventData()Lcom/facebook/react/bridge/WritableMap;
    .locals 1

    iget v0, p0, Lsy1;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lsy1;->b:Lcom/facebook/react/bridge/WritableMap;

    return-object v0

    :pswitch_0
    iget-object v0, p0, Lsy1;->b:Lcom/facebook/react/bridge/WritableMap;

    return-object v0

    :pswitch_1
    iget-object v0, p0, Lsy1;->b:Lcom/facebook/react/bridge/WritableMap;

    return-object v0

    :pswitch_2
    iget-object v0, p0, Lsy1;->b:Lcom/facebook/react/bridge/WritableMap;

    return-object v0

    :pswitch_3
    iget-object v0, p0, Lsy1;->b:Lcom/facebook/react/bridge/WritableMap;

    return-object v0

    :pswitch_4
    iget-object v0, p0, Lsy1;->b:Lcom/facebook/react/bridge/WritableMap;

    return-object v0

    :pswitch_5
    iget-object v0, p0, Lsy1;->b:Lcom/facebook/react/bridge/WritableMap;

    return-object v0

    :pswitch_6
    iget-object v0, p0, Lsy1;->b:Lcom/facebook/react/bridge/WritableMap;

    return-object v0

    :pswitch_7
    iget-object v0, p0, Lsy1;->b:Lcom/facebook/react/bridge/WritableMap;

    return-object v0

    :pswitch_8
    iget-object v0, p0, Lsy1;->b:Lcom/facebook/react/bridge/WritableMap;

    return-object v0

    :pswitch_9
    iget-object v0, p0, Lsy1;->b:Lcom/facebook/react/bridge/WritableMap;

    return-object v0

    :pswitch_a
    iget-object v0, p0, Lsy1;->b:Lcom/facebook/react/bridge/WritableMap;

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final getEventName()Ljava/lang/String;
    .locals 1

    iget v0, p0, Lsy1;->a:I

    packed-switch v0, :pswitch_data_0

    const-string v0, "topShouldStartLoadWithRequest"

    return-object v0

    :pswitch_0
    const-string v0, "topRenderProcessGone"

    return-object v0

    :pswitch_1
    const-string v0, "topOpenWindow"

    return-object v0

    :pswitch_2
    const-string v0, "topMessage"

    return-object v0

    :pswitch_3
    const-string v0, "topLoadingStart"

    return-object v0

    :pswitch_4
    const-string v0, "topLoadingProgress"

    return-object v0

    :pswitch_5
    const-string v0, "topLoadingFinish"

    return-object v0

    :pswitch_6
    const-string v0, "topLoadingError"

    return-object v0

    :pswitch_7
    const-string v0, "topHttpError"

    return-object v0

    :pswitch_8
    const-string v0, "topCustomMenuSelection"

    return-object v0

    :pswitch_9
    const-string v0, "topLoadingSubResourceError"

    return-object v0

    :pswitch_a
    const-string v0, "topAccessibilityAction"

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
