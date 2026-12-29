.class public final Lro1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/app/Application$ActivityLifecycleCallbacks;
.implements Landroid/content/ComponentCallbacks2;


# instance fields
.field public final a:Lcom/unity3d/coherence/f;

.field public final b:Ljava/util/Set;

.field public c:Z


# direct methods
.method public constructor <init>(Lcom/unity3d/coherence/f;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/IdentityHashMap;

    invoke-direct {v0}, Ljava/util/IdentityHashMap;-><init>()V

    invoke-static {v0}, Ljava/util/Collections;->newSetFromMap(Ljava/util/Map;)Ljava/util/Set;

    move-result-object v0

    iput-object v0, p0, Lro1;->b:Ljava/util/Set;

    iput-object p1, p0, Lro1;->a:Lcom/unity3d/coherence/f;

    return-void
.end method


# virtual methods
.method public final a(Landroid/app/Activity;I)V
    .locals 3

    invoke-virtual {p1}, Landroid/app/Activity;->isChangingConfigurations()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    const/16 v0, 0x8

    goto :goto_0

    :cond_0
    move v0, v1

    :goto_0
    invoke-virtual {p1}, Landroid/app/Activity;->isFinishing()Z

    move-result v2

    if-eqz v2, :cond_1

    const/16 v1, 0x10

    :cond_1
    or-int/2addr v0, v1

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object p1

    iget-object v1, p0, Lro1;->a:Lcom/unity3d/coherence/f;

    invoke-virtual {v1, p2, v0, p1}, Lcom/unity3d/coherence/f;->a(IILjava/lang/String;)V

    return-void
.end method

.method public final onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V
    .locals 0

    const/16 p2, 0x10

    invoke-virtual {p0, p1, p2}, Lro1;->a(Landroid/app/Activity;I)V

    return-void
.end method

.method public final onActivityDestroyed(Landroid/app/Activity;)V
    .locals 1

    const/16 v0, 0x15

    invoke-virtual {p0, p1, v0}, Lro1;->a(Landroid/app/Activity;I)V

    return-void
.end method

.method public final onActivityPaused(Landroid/app/Activity;)V
    .locals 1

    const/16 v0, 0x13

    invoke-virtual {p0, p1, v0}, Lro1;->a(Landroid/app/Activity;I)V

    return-void
.end method

.method public final onActivityResumed(Landroid/app/Activity;)V
    .locals 1

    const/16 v0, 0x12

    invoke-virtual {p0, p1, v0}, Lro1;->a(Landroid/app/Activity;I)V

    return-void
.end method

.method public final onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V
    .locals 0

    return-void
.end method

.method public final onActivityStarted(Landroid/app/Activity;)V
    .locals 3

    const/16 v0, 0x11

    invoke-virtual {p0, p1, v0}, Lro1;->a(Landroid/app/Activity;I)V

    iget-object v0, p0, Lro1;->b:Ljava/util/Set;

    invoke-interface {v0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    iget-boolean p1, p0, Lro1;->c:Z

    if-nez p1, :cond_0

    const/4 p1, 0x1

    iput-boolean p1, p0, Lro1;->c:Z

    const/4 p1, 0x0

    const/4 v0, 0x0

    iget-object v1, p0, Lro1;->a:Lcom/unity3d/coherence/f;

    const/4 v2, 0x2

    invoke-virtual {v1, v2, p1, v0}, Lcom/unity3d/coherence/f;->a(IILjava/lang/String;)V

    :cond_0
    return-void
.end method

.method public final onActivityStopped(Landroid/app/Activity;)V
    .locals 3

    const/16 v0, 0x14

    invoke-virtual {p0, p1, v0}, Lro1;->a(Landroid/app/Activity;I)V

    iget-object v0, p0, Lro1;->b:Ljava/util/Set;

    invoke-interface {v0, p1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    invoke-interface {v0}, Ljava/util/Set;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p1}, Landroid/app/Activity;->isChangingConfigurations()Z

    move-result p1

    if-nez p1, :cond_0

    iget-boolean p1, p0, Lro1;->c:Z

    if-eqz p1, :cond_0

    const/4 p1, 0x0

    iput-boolean p1, p0, Lro1;->c:Z

    const/4 v0, 0x3

    const/4 v1, 0x0

    iget-object v2, p0, Lro1;->a:Lcom/unity3d/coherence/f;

    invoke-virtual {v2, v0, p1, v1}, Lcom/unity3d/coherence/f;->a(IILjava/lang/String;)V

    :cond_0
    return-void
.end method

.method public final onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 0

    return-void
.end method

.method public final onLowMemory()V
    .locals 4

    const/4 v0, 0x0

    const/4 v1, 0x0

    iget-object v2, p0, Lro1;->a:Lcom/unity3d/coherence/f;

    const/4 v3, 0x7

    invoke-virtual {v2, v3, v0, v1}, Lcom/unity3d/coherence/f;->a(IILjava/lang/String;)V

    return-void
.end method

.method public final onTrimMemory(I)V
    .locals 3

    const/16 v0, 0xf

    if-lt p1, v0, :cond_0

    const/16 v0, 0x14

    if-ge p1, v0, :cond_0

    goto :goto_0

    :cond_0
    const/16 v0, 0x50

    if-lt p1, v0, :cond_1

    :goto_0
    const/4 p1, 0x0

    const/4 v0, 0x0

    iget-object v1, p0, Lro1;->a:Lcom/unity3d/coherence/f;

    const/4 v2, 0x7

    invoke-virtual {v1, v2, p1, v0}, Lcom/unity3d/coherence/f;->a(IILjava/lang/String;)V

    :cond_1
    return-void
.end method
