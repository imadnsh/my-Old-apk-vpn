.class public final LHw1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lne1;


# instance fields
.field public final a:Lcom/facebook/react/bridge/ReactApplicationContext;

.field public final b:Lty2;


# direct methods
.method public constructor <init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LHw1;->a:Lcom/facebook/react/bridge/ReactApplicationContext;

    new-instance p1, Lty2;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LHw1;->b:Lty2;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V
    .locals 2

    iget-object v0, p0, LHw1;->a:Lcom/facebook/react/bridge/ReactApplicationContext;

    const-class v1, Lcom/facebook/react/modules/core/DeviceEventManagerModule$RCTDeviceEventEmitter;

    invoke-virtual {v0, v1}, Lcom/facebook/react/bridge/ReactContext;->getJSModule(Ljava/lang/Class;)Lcom/facebook/react/bridge/JavaScriptModule;

    move-result-object v0

    const-string v1, "getJSModule(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Lcom/facebook/react/modules/core/DeviceEventManagerModule$RCTDeviceEventEmitter;

    invoke-interface {v0, p1, p2}, Lcom/facebook/react/modules/core/DeviceEventManagerModule$RCTDeviceEventEmitter;->emit(Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method public final b(Ld20;)V
    .locals 3

    iget-object v0, p0, LHw1;->b:Lty2;

    iget-object v1, v0, Lty2;->a:Ljava/lang/Object;

    check-cast v1, Lcom/swmansion/reanimated/ReanimatedModule;

    if-nez v1, :cond_0

    const-class v1, Lcom/swmansion/reanimated/ReanimatedModule;

    iget-object v2, p0, LHw1;->a:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-virtual {v2, v1}, Lcom/facebook/react/bridge/ReactContext;->getNativeModule(Ljava/lang/Class;)Lcom/facebook/react/bridge/NativeModule;

    move-result-object v1

    check-cast v1, Lcom/swmansion/reanimated/ReanimatedModule;

    iput-object v1, v0, Lty2;->a:Ljava/lang/Object;

    :cond_0
    iget-object v0, v0, Lty2;->a:Ljava/lang/Object;

    check-cast v0, Lcom/swmansion/reanimated/ReanimatedModule;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Lcom/swmansion/reanimated/ReanimatedModule;->getNodesManager()Lcom/swmansion/reanimated/NodesManager;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {v0, p1}, Lcom/swmansion/reanimated/NodesManager;->onEventDispatch(Ld20;)V

    :cond_1
    return-void
.end method
