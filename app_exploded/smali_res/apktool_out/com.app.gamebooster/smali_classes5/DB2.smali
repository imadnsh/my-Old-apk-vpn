.class public final synthetic LDB2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LGB2;


# direct methods
.method public synthetic constructor <init>(LGB2;I)V
    .locals 0

    iput p2, p0, LDB2;->a:I

    iput-object p1, p0, LDB2;->b:LGB2;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget v0, p0, LDB2;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LDB2;->b:LGB2;

    iget-object v1, v0, LGB2;->k:Landroid/os/IInterface;

    if-eqz v1, :cond_0

    const/4 v1, 0x0

    iput-object v1, v0, LGB2;->k:Landroid/os/IInterface;

    const-string v1, "ServiceConnMgrImpl"

    const-string v2, "notifyOnDisconnected in reportBinderDeath()"

    invoke-static {v1, v2}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    invoke-virtual {v0}, LGB2;->b()V

    :cond_0
    return-void

    :pswitch_0
    iget-object v0, p0, LDB2;->b:LGB2;

    iget-object v1, v0, LGB2;->k:Landroid/os/IInterface;

    if-eqz v1, :cond_2

    const-string v1, "ServiceConnMgrImpl"

    const/4 v2, 0x4

    invoke-static {v1, v2}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result v1

    if-eqz v1, :cond_1

    const-string v1, "ServiceConnMgrImpl"

    const-string v2, "Unbind from service."

    invoke-static {v1, v2}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    :cond_1
    iget-object v1, v0, LGB2;->b:Landroid/content/Context;

    iget-object v2, v0, LGB2;->j:LN21;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v1, v2}, Landroid/content/Context;->unbindService(Landroid/content/ServiceConnection;)V

    const/4 v1, 0x0

    iput-boolean v1, v0, LGB2;->f:Z

    const/4 v1, 0x0

    iput-object v1, v0, LGB2;->k:Landroid/os/IInterface;

    iput-object v1, v0, LGB2;->j:LN21;

    iget-object v1, v0, LGB2;->d:Ljava/util/ArrayList;

    monitor-enter v1

    :try_start_0
    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const-string v1, "ServiceConnMgrImpl"

    const-string v2, "notifyOnDisconnected in unbind()"

    invoke-static {v1, v2}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    invoke-virtual {v0}, LGB2;->b()V

    goto :goto_0

    :catchall_0
    move-exception v0

    :try_start_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0

    :cond_2
    :goto_0
    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
