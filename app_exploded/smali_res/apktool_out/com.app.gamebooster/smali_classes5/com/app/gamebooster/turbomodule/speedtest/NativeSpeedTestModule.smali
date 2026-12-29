.class public final Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;
.super Lcom/app/gamebooster/turbomodule/NativeSpeedTestSpec;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008\u0007\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000cB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u000f\u0010\t\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\t\u0010\u0008J\u000f\u0010\n\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\n\u0010\u0008\u00a8\u0006\r"
    }
    d2 = {
        "Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;",
        "Lcom/app/gamebooster/turbomodule/NativeSpeedTestSpec;",
        "Lcom/facebook/react/bridge/ReactApplicationContext;",
        "reactContext",
        "<init>",
        "(Lcom/facebook/react/bridge/ReactApplicationContext;)V",
        "LTi2;",
        "startSpeedTest",
        "()V",
        "interruptSpeedTest",
        "invalidate",
        "Companion",
        "F61",
        "app_productionRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x2,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final $stable:I = 0x8

.field public static final Companion:LF61;

.field public static final NAME:Ljava/lang/String; = "NativeSpeedTest"

.field private static volatile instance:Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LF61;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->Companion:LF61;

    return-void
.end method

.method public constructor <init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V
    .locals 1

    const-string v0, "reactContext"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p1}, Lcom/app/gamebooster/turbomodule/NativeSpeedTestSpec;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    sput-object p0, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->instance:Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;

    return-void
.end method

.method public static final synthetic access$emitOnSpeedTestDownloadFinished(Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 0

    invoke-virtual {p0, p1}, Lcom/app/gamebooster/turbomodule/NativeSpeedTestSpec;->emitOnSpeedTestDownloadFinished(Lcom/facebook/react/bridge/ReadableMap;)V

    return-void
.end method

.method public static final synthetic access$emitOnSpeedTestDownloadProgress(Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 0

    invoke-virtual {p0, p1}, Lcom/app/gamebooster/turbomodule/NativeSpeedTestSpec;->emitOnSpeedTestDownloadProgress(Lcom/facebook/react/bridge/ReadableMap;)V

    return-void
.end method

.method public static final synthetic access$emitOnSpeedTestDownloadStarted(Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;)V
    .locals 0

    invoke-virtual {p0}, Lcom/app/gamebooster/turbomodule/NativeSpeedTestSpec;->emitOnSpeedTestDownloadStarted()V

    return-void
.end method

.method public static final synthetic access$emitOnSpeedTestError(Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 0

    invoke-virtual {p0, p1}, Lcom/app/gamebooster/turbomodule/NativeSpeedTestSpec;->emitOnSpeedTestError(Lcom/facebook/react/bridge/ReadableMap;)V

    return-void
.end method

.method public static final synthetic access$emitOnSpeedTestFetchServerFailed(Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;)V
    .locals 0

    invoke-virtual {p0}, Lcom/app/gamebooster/turbomodule/NativeSpeedTestSpec;->emitOnSpeedTestFetchServerFailed()V

    return-void
.end method

.method public static final synthetic access$emitOnSpeedTestFinished(Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 0

    invoke-virtual {p0, p1}, Lcom/app/gamebooster/turbomodule/NativeSpeedTestSpec;->emitOnSpeedTestFinished(Lcom/facebook/react/bridge/ReadableMap;)V

    return-void
.end method

.method public static final synthetic access$emitOnSpeedTestPingFinished(Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 0

    invoke-virtual {p0, p1}, Lcom/app/gamebooster/turbomodule/NativeSpeedTestSpec;->emitOnSpeedTestPingFinished(Lcom/facebook/react/bridge/ReadableMap;)V

    return-void
.end method

.method public static final synthetic access$emitOnSpeedTestPingStarted(Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;)V
    .locals 0

    invoke-virtual {p0}, Lcom/app/gamebooster/turbomodule/NativeSpeedTestSpec;->emitOnSpeedTestPingStarted()V

    return-void
.end method

.method public static final synthetic access$emitOnSpeedTestUploadFinished(Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 0

    invoke-virtual {p0, p1}, Lcom/app/gamebooster/turbomodule/NativeSpeedTestSpec;->emitOnSpeedTestUploadFinished(Lcom/facebook/react/bridge/ReadableMap;)V

    return-void
.end method

.method public static final synthetic access$emitOnSpeedTestUploadProgress(Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 0

    invoke-virtual {p0, p1}, Lcom/app/gamebooster/turbomodule/NativeSpeedTestSpec;->emitOnSpeedTestUploadProgress(Lcom/facebook/react/bridge/ReadableMap;)V

    return-void
.end method

.method public static final synthetic access$emitOnSpeedTestUploadStarted(Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;)V
    .locals 0

    invoke-virtual {p0}, Lcom/app/gamebooster/turbomodule/NativeSpeedTestSpec;->emitOnSpeedTestUploadStarted()V

    return-void
.end method

.method public static final synthetic access$emitOnSpeedTestWarning(Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 0

    invoke-virtual {p0, p1}, Lcom/app/gamebooster/turbomodule/NativeSpeedTestSpec;->emitOnSpeedTestWarning(Lcom/facebook/react/bridge/ReadableMap;)V

    return-void
.end method

.method public static final synthetic access$getInstance$cp()Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;
    .locals 1

    sget-object v0, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->instance:Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;

    return-object v0
.end method

.method public static final synthetic access$getMEventEmitterCallback$p$s-1419986930(Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;)Lcom/facebook/react/bridge/CxxCallbackImpl;
    .locals 0

    iget-object p0, p0, Lcom/facebook/react/bridge/BaseJavaModule;->mEventEmitterCallback:Lcom/facebook/react/bridge/CxxCallbackImpl;

    return-object p0
.end method

.method public static final emitDownloadFinished(D)V
    .locals 3

    sget-object v0, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->Companion:LF61;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->access$getInstance$cp()Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;

    move-result-object v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {v1}, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->access$getMEventEmitterCallback$p$s-1419986930(Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;)Lcom/facebook/react/bridge/CxxCallbackImpl;

    move-result-object v2

    if-eqz v2, :cond_1

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v2, "createMap(...)"

    invoke-static {v0, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "speedMbs"

    invoke-interface {v0, v2, p0, p1}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    invoke-static {v1, v0}, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->access$emitOnSpeedTestDownloadFinished(Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;Lcom/facebook/react/bridge/ReadableMap;)V

    :cond_1
    :goto_0
    return-void
.end method

.method public static final emitDownloadProgress(IDD)V
    .locals 3

    sget-object v0, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->Companion:LF61;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->access$getInstance$cp()Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;

    move-result-object v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {v1}, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->access$getMEventEmitterCallback$p$s-1419986930(Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;)Lcom/facebook/react/bridge/CxxCallbackImpl;

    move-result-object v2

    if-eqz v2, :cond_1

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v2, "createMap(...)"

    invoke-static {v0, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "progress"

    invoke-interface {v0, v2, p0}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    const-string p0, "speedMbs"

    invoke-interface {v0, p0, p1, p2}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    const-string p0, "transferredMb"

    invoke-interface {v0, p0, p3, p4}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    invoke-static {v1, v0}, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->access$emitOnSpeedTestDownloadProgress(Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;Lcom/facebook/react/bridge/ReadableMap;)V

    :cond_1
    :goto_0
    return-void
.end method

.method public static final emitDownloadStarted()V
    .locals 2

    sget-object v0, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->Companion:LF61;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->access$getInstance$cp()Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {v0}, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->access$getMEventEmitterCallback$p$s-1419986930(Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;)Lcom/facebook/react/bridge/CxxCallbackImpl;

    move-result-object v1

    if-eqz v1, :cond_1

    invoke-static {v0}, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->access$emitOnSpeedTestDownloadStarted(Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;)V

    :cond_1
    :goto_0
    return-void
.end method

.method public static final emitError(Ljava/lang/String;)V
    .locals 3

    sget-object v0, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->Companion:LF61;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v0, "errorMessage"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->access$getInstance$cp()Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;

    move-result-object v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {v1}, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->access$getMEventEmitterCallback$p$s-1419986930(Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;)Lcom/facebook/react/bridge/CxxCallbackImpl;

    move-result-object v2

    if-eqz v2, :cond_1

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v2

    invoke-interface {v2, v0, p0}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-static {v1, v2}, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->access$emitOnSpeedTestError(Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;Lcom/facebook/react/bridge/ReadableMap;)V

    :cond_1
    :goto_0
    return-void
.end method

.method public static final emitFetchServerFailed()V
    .locals 2

    sget-object v0, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->Companion:LF61;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->access$getInstance$cp()Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {v0}, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->access$getMEventEmitterCallback$p$s-1419986930(Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;)Lcom/facebook/react/bridge/CxxCallbackImpl;

    move-result-object v1

    if-eqz v1, :cond_1

    invoke-static {v0}, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->access$emitOnSpeedTestFetchServerFailed(Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;)V

    :cond_1
    :goto_0
    return-void
.end method

.method public static final emitFinished(Lcom/speedchecker/android/sdk/Public/SpeedTestResult;)V
    .locals 1

    sget-object v0, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->Companion:LF61;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p0}, LF61;->a(Lcom/speedchecker/android/sdk/Public/SpeedTestResult;)V

    return-void
.end method

.method public static final emitPingFinished(I)V
    .locals 3

    sget-object v0, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->Companion:LF61;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->access$getInstance$cp()Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {v0}, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->access$getMEventEmitterCallback$p$s-1419986930(Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;)Lcom/facebook/react/bridge/CxxCallbackImpl;

    move-result-object v1

    if-eqz v1, :cond_1

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v1

    const-string v2, "ping"

    invoke-interface {v1, v2, p0}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    invoke-static {v0, v1}, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->access$emitOnSpeedTestPingFinished(Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;Lcom/facebook/react/bridge/ReadableMap;)V

    :cond_1
    :goto_0
    return-void
.end method

.method public static final emitPingStarted()V
    .locals 2

    sget-object v0, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->Companion:LF61;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->access$getInstance$cp()Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {v0}, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->access$getMEventEmitterCallback$p$s-1419986930(Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;)Lcom/facebook/react/bridge/CxxCallbackImpl;

    move-result-object v1

    if-eqz v1, :cond_1

    invoke-static {v0}, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->access$emitOnSpeedTestPingStarted(Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;)V

    :cond_1
    :goto_0
    return-void
.end method

.method public static final emitUploadFinished(D)V
    .locals 3

    sget-object v0, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->Companion:LF61;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->access$getInstance$cp()Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;

    move-result-object v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {v1}, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->access$getMEventEmitterCallback$p$s-1419986930(Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;)Lcom/facebook/react/bridge/CxxCallbackImpl;

    move-result-object v2

    if-eqz v2, :cond_1

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v2, "createMap(...)"

    invoke-static {v0, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "speedMbs"

    invoke-interface {v0, v2, p0, p1}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    invoke-static {v1, v0}, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->access$emitOnSpeedTestUploadFinished(Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;Lcom/facebook/react/bridge/ReadableMap;)V

    :cond_1
    :goto_0
    return-void
.end method

.method public static final emitUploadProgress(IDD)V
    .locals 3

    sget-object v0, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->Companion:LF61;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->access$getInstance$cp()Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;

    move-result-object v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {v1}, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->access$getMEventEmitterCallback$p$s-1419986930(Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;)Lcom/facebook/react/bridge/CxxCallbackImpl;

    move-result-object v2

    if-eqz v2, :cond_1

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v2, "createMap(...)"

    invoke-static {v0, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "progress"

    invoke-interface {v0, v2, p0}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    const-string p0, "speedMbs"

    invoke-interface {v0, p0, p1, p2}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    const-string p0, "transferredMb"

    invoke-interface {v0, p0, p3, p4}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    invoke-static {v1, v0}, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->access$emitOnSpeedTestUploadProgress(Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;Lcom/facebook/react/bridge/ReadableMap;)V

    :cond_1
    :goto_0
    return-void
.end method

.method public static final emitUploadStarted()V
    .locals 2

    sget-object v0, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->Companion:LF61;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->access$getInstance$cp()Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {v0}, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->access$getMEventEmitterCallback$p$s-1419986930(Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;)Lcom/facebook/react/bridge/CxxCallbackImpl;

    move-result-object v1

    if-eqz v1, :cond_1

    invoke-static {v0}, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->access$emitOnSpeedTestUploadStarted(Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;)V

    :cond_1
    :goto_0
    return-void
.end method

.method public static final emitWarning(Ljava/lang/String;)V
    .locals 3

    sget-object v0, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->Companion:LF61;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v0, "warningMessage"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->access$getInstance$cp()Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;

    move-result-object v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {v1}, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->access$getMEventEmitterCallback$p$s-1419986930(Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;)Lcom/facebook/react/bridge/CxxCallbackImpl;

    move-result-object v2

    if-eqz v2, :cond_1

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v2

    invoke-interface {v2, v0, p0}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-static {v1, v2}, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->access$emitOnSpeedTestWarning(Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;Lcom/facebook/react/bridge/ReadableMap;)V

    :cond_1
    :goto_0
    return-void
.end method


# virtual methods
.method public interruptSpeedTest()V
    .locals 0

    invoke-static {}, Lcom/speedchecker/android/sdk/SpeedcheckerSDK$SpeedTest;->interruptTest()V

    return-void
.end method

.method public invalidate()V
    .locals 1

    sget-object v0, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->instance:Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;

    if-ne v0, p0, :cond_0

    const/4 v0, 0x0

    sput-object v0, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->instance:Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;

    :cond_0
    invoke-super {p0}, Lcom/facebook/react/bridge/BaseJavaModule;->invalidate()V

    return-void
.end method

.method public startSpeedTest()V
    .locals 1

    invoke-virtual {p0}, Lcom/facebook/react/bridge/BaseJavaModule;->getReactApplicationContext()Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object v0

    invoke-virtual {v0}, Lcom/facebook/react/bridge/ReactContext;->getCurrentActivity()Landroid/app/Activity;

    move-result-object v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/SpeedcheckerSDK$SpeedTest;->startTest(Landroid/content/Context;)V

    return-void
.end method
