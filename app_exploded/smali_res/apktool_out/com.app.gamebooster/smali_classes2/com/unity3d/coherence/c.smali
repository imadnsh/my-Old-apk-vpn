.class public final Lcom/unity3d/coherence/c;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static volatile d:Lcom/unity3d/coherence/c;


# instance fields
.field public final a:Lcom/unity3d/coherence/d;

.field public final b:LT41;

.field public final c:J


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 4

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-string v0, "com.unity3d.coherence.prefs"

    const/4 v1, 0x0

    invoke-virtual {p1, v0, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v0

    new-instance v1, Lcom/unity3d/coherence/Coherence;

    invoke-direct {v1, p1, v0}, Lcom/unity3d/coherence/Coherence;-><init>(Landroid/content/Context;Landroid/content/SharedPreferences;)V

    const-string v0, "0.3.0"

    const/4 v2, 0x2

    invoke-static {v1, p1, v0, v2}, Lcom/unity3d/coherence/CoherenceBridge;->init(Lcom/unity3d/coherence/Coherence;Landroid/content/Context;Ljava/lang/String;I)J

    move-result-wide v0

    const-wide/16 v2, 0x0

    cmp-long v2, v0, v2

    if-eqz v2, :cond_1

    iput-wide v0, p0, Lcom/unity3d/coherence/c;->c:J

    new-instance v2, Lcom/unity3d/coherence/d;

    invoke-direct {v2, p0}, Lcom/unity3d/coherence/d;-><init>(Lcom/unity3d/coherence/c;)V

    iput-object v2, p0, Lcom/unity3d/coherence/c;->a:Lcom/unity3d/coherence/d;

    new-instance v2, LT41;

    const/4 v3, 0x0

    invoke-direct {v2, p0, v3}, LT41;-><init>(Ljava/lang/Object;I)V

    iput-object v2, p0, Lcom/unity3d/coherence/c;->b:LT41;

    :try_start_0
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    check-cast p1, Landroid/app/Application;

    new-instance v2, LTj;

    invoke-direct {v2, v0, v1, p1}, LTj;-><init>(JLandroid/app/Application;)V

    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object p1

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v3

    if-ne p1, v3, :cond_0

    invoke-virtual {v2}, LTj;->run()V

    goto :goto_0

    :cond_0
    new-instance p1, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v3

    invoke-direct {p1, v3}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    invoke-virtual {p1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :goto_0
    :try_start_1
    new-instance p1, Ljava/lang/Thread;

    new-instance v2, Lcom/unity3d/coherence/b;

    invoke-direct {v2, v0, v1}, Lcom/unity3d/coherence/b;-><init>(J)V

    const-string v0, "udl-warm"

    invoke-direct {p1, v2, v0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    const/4 v0, 0x1

    invoke-virtual {p1, v0}, Ljava/lang/Thread;->setDaemon(Z)V

    invoke-virtual {p1}, Ljava/lang/Thread;->start()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :catchall_0
    return-void

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "native initialization returned null (source=2)"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
