.class public final LXj0;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final synthetic a()Lcom/facebook/jni/HybridData;
    .locals 3

    sget-object v0, Lcom/facebook/hermes/reactexecutor/HermesExecutor;->a:LXj0;

    const/4 v1, 0x1

    const-string v2, ""

    invoke-direct {v0, v1, v2}, LXj0;->initHybridDefaultConfig(ZLjava/lang/String;)Lcom/facebook/jni/HybridData;

    move-result-object v0

    return-object v0
.end method

.method private final initHybrid(ZLjava/lang/String;J)Lcom/facebook/jni/HybridData;
    .locals 0
    .annotation build Lcom/facebook/jni/annotations/DoNotStrip;
    .end annotation

    invoke-static {p3, p4, p2, p1}, Lcom/facebook/hermes/reactexecutor/HermesExecutor;->a(JLjava/lang/String;Z)Lcom/facebook/jni/HybridData;

    move-result-object p1

    return-object p1
.end method

.method private final initHybridDefaultConfig(ZLjava/lang/String;)Lcom/facebook/jni/HybridData;
    .locals 0
    .annotation build Lcom/facebook/jni/annotations/DoNotStrip;
    .end annotation

    invoke-static {p2, p1}, Lcom/facebook/hermes/reactexecutor/HermesExecutor;->b(Ljava/lang/String;Z)Lcom/facebook/jni/HybridData;

    move-result-object p1

    return-object p1
.end method
