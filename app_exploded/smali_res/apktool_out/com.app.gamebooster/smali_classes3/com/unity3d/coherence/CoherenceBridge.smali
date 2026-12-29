.class final Lcom/unity3d/coherence/CoherenceBridge;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method static constructor <clinit>()V
    .locals 8

    const-string v0, "unitycoherencenative"

    invoke-static {v0}, Ljava/lang/System;->loadLibrary(Ljava/lang/String;)V

    new-instance v0, LPs;

    const/16 v1, 0x10

    invoke-direct {v0, v1}, LPs;-><init>(I)V

    sput-object v0, Lcom/unity3d/coherence/g;->a:LPs;

    const-class v6, Lcom/unity3d/coherence/e;

    const-class v7, LU51;

    const-class v2, Lcom/unity3d/coherence/g;

    const-class v3, Lcom/unity3d/coherence/Coherence;

    const-class v4, Lcom/unity3d/coherence/CoherenceBridge;

    const-class v5, LT41;

    filled-new-array/range {v2 .. v7}, [Ljava/lang/Class;

    move-result-object v0

    invoke-static {v0}, Lcom/unity3d/coherence/CoherenceBridge;->protectFromReflection([Ljava/lang/Class;)V

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static native getCommonAttributes(JII)[B
.end method

.method public static native getVersions(J)[B
.end method

.method public static native init(Lcom/unity3d/coherence/Coherence;Landroid/content/Context;Ljava/lang/String;I)J
.end method

.method public static native isInitialized(J)Z
.end method

.method public static native postPlatformEvent(JIILjava/lang/String;)V
.end method

.method public static native protectFromReflection([Ljava/lang/Class;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Ljava/lang/Class<",
            "*>;)V"
        }
    .end annotation
.end method

.method public static native reflectionDenied(Ljava/lang/Class;Ljava/lang/String;)Z
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/String;",
            ")Z"
        }
    .end annotation
.end method

.method public static native setExternalUserId(JLjava/lang/String;)V
.end method

.method public static native setLogHandler(Lcom/unity3d/coherence/LogHandler;)V
.end method

.method public static native vmCreate(J[B)J
.end method

.method public static native vmDrop(JJ)V
.end method

.method public static native vmInvokeMain(JJ[B)Lcom/unity3d/coherence/VmInvokeResult;
.end method

.method public static native vmLastError(J)Ljava/lang/String;
.end method

.method public static native warmPlugins(J)V
.end method
