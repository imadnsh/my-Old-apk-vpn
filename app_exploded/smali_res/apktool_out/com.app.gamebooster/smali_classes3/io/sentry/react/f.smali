.class public final synthetic Lio/sentry/react/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/sentry/util/e;
.implements Lio/sentry/android/core/E0;


# instance fields
.field public final synthetic a:Lio/sentry/react/g;


# direct methods
.method public synthetic constructor <init>(Lio/sentry/react/g;)V
    .locals 0

    iput-object p1, p0, Lio/sentry/react/f;->a:Lio/sentry/react/g;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()V
    .locals 4

    iget-object v0, p0, Lio/sentry/react/f;->a:Lio/sentry/react/g;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :try_start_0
    iget-object v0, v0, Lio/sentry/react/g;->a:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-virtual {v0}, Lcom/facebook/react/bridge/ReactContext;->hasActiveReactInstance()Z

    move-result v1

    if-eqz v1, :cond_0

    const-class v1, Lcom/facebook/react/modules/core/DeviceEventManagerModule$RCTDeviceEventEmitter;

    invoke-virtual {v0, v1}, Lcom/facebook/react/bridge/ReactContext;->getJSModule(Ljava/lang/Class;)Lcom/facebook/react/bridge/JavaScriptModule;

    move-result-object v0

    check-cast v0, Lcom/facebook/react/modules/core/DeviceEventManagerModule$RCTDeviceEventEmitter;

    const-string v1, "rn_sentry_on_shake"

    const/4 v2, 0x0

    invoke-interface {v0, v1, v2}, Lcom/facebook/react/modules/core/DeviceEventManagerModule$RCTDeviceEventEmitter;->emit(Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception v0

    goto :goto_0

    :cond_0
    return-void

    :goto_0
    sget-object v1, Lio/sentry/react/g;->r:Lio/sentry/react/b;

    sget-object v2, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string v3, "Failed to emit shake event."

    invoke-virtual {v1, v2, v3, v0}, Lio/sentry/react/b;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method public e()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lio/sentry/react/f;->a:Lio/sentry/react/g;

    iget-object v0, v0, Lio/sentry/react/g;->l:Lio/sentry/m2;

    return-object v0
.end method
