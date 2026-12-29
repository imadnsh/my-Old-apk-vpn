.class public abstract Lcom/unity3d/coherence/g;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static volatile a:LPs;


# direct methods
.method public static a(Ljava/lang/Class;Ljava/lang/String;)Z
    .locals 3

    const/4 v0, 0x1

    if-nez p0, :cond_0

    return v0

    :cond_0
    sget-object v1, Lcom/unity3d/coherence/g;->a:LPs;

    if-nez v1, :cond_1

    :try_start_0
    const-class v1, Lcom/unity3d/coherence/CoherenceBridge;

    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v1

    const-class v2, Lcom/unity3d/coherence/g;

    invoke-virtual {v2}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v2

    invoke-static {v1, v0, v2}, Ljava/lang/Class;->forName(Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    sget-object v1, Lcom/unity3d/coherence/g;->a:LPs;

    goto :goto_0

    :catchall_0
    const/4 v1, 0x0

    :cond_1
    :goto_0
    if-nez v1, :cond_2

    return v0

    :cond_2
    :try_start_1
    invoke-static {p0, p1}, Lcom/unity3d/coherence/CoherenceBridge;->reflectionDenied(Ljava/lang/Class;Ljava/lang/String;)Z

    move-result p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    return p0

    :catchall_1
    return v0
.end method
