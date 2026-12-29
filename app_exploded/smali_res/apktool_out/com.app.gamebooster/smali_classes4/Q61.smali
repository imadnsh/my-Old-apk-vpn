.class public final LQ61;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static a(Ljava/lang/String;Lhy1;)V
    .locals 5

    const-string v0, "status"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, Lcom/app/gamebooster/turbomodule/vpn/NativeVpnModule;->access$getInstance$cp()Lcom/app/gamebooster/turbomodule/vpn/NativeVpnModule;

    move-result-object v1

    if-nez v1, :cond_0

    new-instance p1, Ljava/lang/StringBuilder;

    const-string v0, "emitAnalysisOutcome: instance is null, event dropped (status="

    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p0, ")"

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    const-string p1, "NativeVpnModule"

    invoke-static {p1, p0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    return-void

    :cond_0
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v2

    invoke-interface {v2, v0, p0}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string p0, "rateLimit"

    if-nez p1, :cond_1

    invoke-interface {v2, p0}, Lcom/facebook/react/bridge/WritableMap;->putNull(Ljava/lang/String;)V

    goto :goto_0

    :cond_1
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v3, "limited"

    iget-boolean v4, p1, Lhy1;->a:Z

    invoke-interface {v0, v3, v4}, Lcom/facebook/react/bridge/WritableMap;->putBoolean(Ljava/lang/String;Z)V

    const-string v3, "method"

    iget p1, p1, Lhy1;->b:I

    invoke-interface {v0, v3, p1}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    invoke-interface {v2, p0, v0}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    :goto_0
    invoke-static {v1, v2}, Lcom/app/gamebooster/turbomodule/vpn/NativeVpnModule;->access$emitOnVpnAnalysisOutcome(Lcom/app/gamebooster/turbomodule/vpn/NativeVpnModule;Lcom/facebook/react/bridge/ReadableMap;)V

    return-void
.end method

.method public static b(Lgq2;)V
    .locals 4

    const-string v0, "snapshot"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget v0, p0, Lgq2;->a:I

    invoke-static {}, Lcom/app/gamebooster/turbomodule/vpn/NativeVpnModule;->access$getInstance$cp()Lcom/app/gamebooster/turbomodule/vpn/NativeVpnModule;

    move-result-object v1

    if-nez v1, :cond_0

    new-instance p0, Ljava/lang/StringBuilder;

    const-string v1, "emitAnalysisProgress: instance is null, event dropped (progress="

    invoke-direct {p0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, ")"

    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    const-string v0, "NativeVpnModule"

    invoke-static {v0, p0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    return-void

    :cond_0
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v2

    const-string v3, "progress"

    invoke-interface {v2, v3, v0}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    const-string v0, "total_bridges"

    iget v3, p0, Lgq2;->b:I

    invoke-interface {v2, v0, v3}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    const-string v0, "pinged_bridges"

    iget v3, p0, Lgq2;->c:I

    invoke-interface {v2, v0, v3}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    const-string v0, "is_finished"

    iget-boolean p0, p0, Lgq2;->d:Z

    invoke-interface {v2, v0, p0}, Lcom/facebook/react/bridge/WritableMap;->putBoolean(Ljava/lang/String;Z)V

    invoke-static {v1, v2}, Lcom/app/gamebooster/turbomodule/vpn/NativeVpnModule;->access$emitOnVpnAnalysisProgress(Lcom/app/gamebooster/turbomodule/vpn/NativeVpnModule;Lcom/facebook/react/bridge/ReadableMap;)V

    return-void
.end method

.method public static c(LPq2;)V
    .locals 3

    const-string v0, "status"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p0, p0, LPq2;->a:Ljava/lang/String;

    invoke-static {}, Lcom/app/gamebooster/turbomodule/vpn/NativeVpnModule;->access$getInstance$cp()Lcom/app/gamebooster/turbomodule/vpn/NativeVpnModule;

    move-result-object v1

    if-nez v1, :cond_0

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "emitVpnPrepareStatus: instance is null, event dropped (status="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p0, ")"

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    const-string v0, "NativeVpnModule"

    invoke-static {v0, p0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    return-void

    :cond_0
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v2

    invoke-interface {v2, v0, p0}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-static {v1, v2}, Lcom/app/gamebooster/turbomodule/vpn/NativeVpnModule;->access$emitOnVpnPrepare(Lcom/app/gamebooster/turbomodule/vpn/NativeVpnModule;Lcom/facebook/react/bridge/ReadableMap;)V

    return-void
.end method

.method public static d(LPq2;)V
    .locals 3

    const-string v0, "status"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p0, p0, LPq2;->a:Ljava/lang/String;

    invoke-static {}, Lcom/app/gamebooster/turbomodule/vpn/NativeVpnModule;->access$getInstance$cp()Lcom/app/gamebooster/turbomodule/vpn/NativeVpnModule;

    move-result-object v1

    if-nez v1, :cond_0

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "emitVpnStatus: instance is null, event dropped (status="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p0, ")"

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    const-string v0, "NativeVpnModule"

    invoke-static {v0, p0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    return-void

    :cond_0
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v2

    invoke-interface {v2, v0, p0}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-static {v1, v2}, Lcom/app/gamebooster/turbomodule/vpn/NativeVpnModule;->access$emitOnVpnStatus(Lcom/app/gamebooster/turbomodule/vpn/NativeVpnModule;Lcom/facebook/react/bridge/ReadableMap;)V

    return-void
.end method
