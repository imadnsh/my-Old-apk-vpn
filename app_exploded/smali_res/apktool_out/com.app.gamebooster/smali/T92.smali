.class public abstract LT92;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final a(LS92;ILd20;)V
    .locals 1

    const-string v0, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext"

    invoke-static {p0, v0}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p0, p1}, LLV1;->z(Lcom/facebook/react/bridge/ReactContext;I)Lcom/facebook/react/uimanager/events/EventDispatcher;

    move-result-object p0

    if-eqz p0, :cond_0

    invoke-interface {p0, p2}, Lcom/facebook/react/uimanager/events/EventDispatcher;->g(Ld20;)V

    :cond_0
    return-void
.end method

.method public static final b(LS92;Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V
    .locals 1

    const-string v0, "event"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz p0, :cond_0

    iget-object p0, p0, LS92;->a:Lcom/facebook/react/bridge/ReactApplicationContext;

    if-eqz p0, :cond_0

    const-class v0, Lcom/facebook/react/modules/core/DeviceEventManagerModule$RCTDeviceEventEmitter;

    invoke-virtual {p0, v0}, Lcom/facebook/react/bridge/ReactContext;->getJSModule(Ljava/lang/Class;)Lcom/facebook/react/bridge/JavaScriptModule;

    move-result-object p0

    check-cast p0, Lcom/facebook/react/modules/core/DeviceEventManagerModule$RCTDeviceEventEmitter;

    if-eqz p0, :cond_0

    invoke-interface {p0, p1, p2}, Lcom/facebook/react/modules/core/DeviceEventManagerModule$RCTDeviceEventEmitter;->emit(Ljava/lang/String;Ljava/lang/Object;)V

    :cond_0
    return-void
.end method

.method public static final c(LS92;I)V
    .locals 2

    filled-new-array {p1}, [I

    move-result-object p1

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createArray()Lcom/facebook/react/bridge/WritableArray;

    move-result-object v0

    const-string v1, "createArray(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v1, 0x0

    aget p1, p1, v1

    invoke-interface {v0, p1}, Lcom/facebook/react/bridge/WritableArray;->pushInt(I)V

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    const-string v1, "createMap(...)"

    invoke-static {p1, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "tags"

    invoke-interface {p1, v1, v0}, Lcom/facebook/react/bridge/WritableMap;->putArray(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V

    const-string v0, "onUserDrivenAnimationEnded"

    invoke-static {p0, v0, p1}, LT92;->b(LS92;Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    return-void
.end method
