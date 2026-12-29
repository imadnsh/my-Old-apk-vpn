.class public final LKi2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/facebook/react/bridge/LifecycleEventListener;


# instance fields
.field public final a:Lcom/facebook/react/bridge/ReactApplicationContext;

.field public final b:LjV0;

.field public final c:Landroid/os/Handler;

.field public final d:LeA1;

.field public e:LW4;

.field public f:Ljava/lang/Integer;


# direct methods
.method public constructor <init>(Lcom/facebook/react/bridge/ReactApplicationContext;LjV0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LKi2;->a:Lcom/facebook/react/bridge/ReactApplicationContext;

    iput-object p2, p0, LKi2;->b:LjV0;

    new-instance p1, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object p2

    invoke-direct {p1, p2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object p1, p0, LKi2;->c:Landroid/os/Handler;

    new-instance p1, LeA1;

    const/16 p2, 0x1a

    invoke-direct {p1, p0, p2}, LeA1;-><init>(Ljava/lang/Object;I)V

    iput-object p1, p0, LKi2;->d:LeA1;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 2

    iget-object v0, p0, LKi2;->a:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-static {v0}, LU51;->A(Landroid/content/Context;)I

    move-result v0

    iget-object v1, p0, LKi2;->f:Ljava/lang/Integer;

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    if-ne v1, v0, :cond_1

    return-void

    :cond_1
    :goto_0
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    iput-object v1, p0, LKi2;->f:Ljava/lang/Integer;

    iget-object v1, p0, LKi2;->b:LjV0;

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v1, v0}, LjV0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public final onHostDestroy()V
    .locals 0

    return-void
.end method

.method public final onHostPause()V
    .locals 0

    return-void
.end method

.method public final onHostResume()V
    .locals 2

    iget-object v0, p0, LKi2;->c:Landroid/os/Handler;

    iget-object v1, p0, LKi2;->d:LeA1;

    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    invoke-virtual {p0}, LKi2;->a()V

    return-void
.end method
