.class public final synthetic LOA1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LPA1;


# direct methods
.method public synthetic constructor <init>(LPA1;I)V
    .locals 0

    iput p2, p0, LOA1;->a:I

    iput-object p1, p0, LOA1;->b:LPA1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    iget v0, p0, LOA1;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LOA1;->b:LPA1;

    iget-object v1, v0, LPA1;->c:Ljava/util/HashMap;

    monitor-enter v1

    :try_start_0
    iget-object v2, v0, LPA1;->e:Ljava/lang/ref/WeakReference;

    invoke-virtual {v2}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/facebook/react/bridge/ReactContext;

    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    if-nez v2, :cond_0

    goto :goto_1

    :cond_0
    invoke-static {v2}, LPA1;->f(Lcom/facebook/react/bridge/ReactContext;)Lcom/facebook/react/bridge/ReactContext;

    move-result-object v1

    iget-object v2, v0, LPA1;->c:Ljava/util/HashMap;

    monitor-enter v2

    :try_start_1
    invoke-virtual {v0, v1}, LPA1;->h(Lcom/facebook/react/bridge/ReactContext;)Z

    move-result v1

    if-eqz v1, :cond_1

    iget-object v1, v0, LPA1;->a:Landroid/os/Handler;

    new-instance v3, LOA1;

    const/4 v4, 0x0

    invoke-direct {v3, v0, v4}, LOA1;-><init>(LPA1;I)V

    invoke-virtual {v1, v3}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_2

    :cond_1
    :goto_0
    monitor-exit v2

    :goto_1
    return-void

    :goto_2
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0

    :catchall_1
    move-exception v0

    :try_start_2
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    throw v0

    :pswitch_0
    iget-object v0, p0, LOA1;->b:LPA1;

    invoke-static {v0}, LPA1;->a(LPA1;)V

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
