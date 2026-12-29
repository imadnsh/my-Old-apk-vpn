.class public final LN21;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/ServiceConnection;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    iput p2, p0, LN21;->a:I

    iput-object p1, p0, LN21;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onServiceConnected(Landroid/content/ComponentName;Landroid/os/IBinder;)V
    .locals 3

    iget v0, p0, LN21;->a:I

    const-string v1, "ServiceConnectionImpl.onServiceConnected(%s)"

    iget-object v2, p0, LN21;->b:Ljava/lang/Object;

    packed-switch v0, :pswitch_data_0

    check-cast v2, LxC2;

    iget-object v0, v2, LxC2;->b:Lsz0;

    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {v0, v1, p1}, Lsz0;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    new-instance p1, LtC2;

    invoke-direct {p1, p0, p2}, LtC2;-><init>(LN21;Landroid/os/IBinder;)V

    invoke-virtual {v2}, LxC2;->a()Landroid/os/Handler;

    move-result-object p2

    invoke-virtual {p2, p1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void

    :pswitch_0
    check-cast v2, LuC2;

    iget-object v0, v2, LuC2;->b:LpB0;

    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {v0, v1, p1}, LpB0;->c(Ljava/lang/String;[Ljava/lang/Object;)V

    new-instance p1, LVB2;

    invoke-direct {p1, p0, p2}, LVB2;-><init>(LN21;Landroid/os/IBinder;)V

    invoke-virtual {v2}, LuC2;->a()Landroid/os/Handler;

    move-result-object p2

    invoke-virtual {p2, p1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void

    :pswitch_1
    const/4 v0, 0x4

    const-string v1, "ServiceConnMgrImpl"

    invoke-static {v1, v0}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    const-string v0, "onServiceConnected: "

    invoke-virtual {v0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-static {v1, p1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    :cond_0
    check-cast v2, LGB2;

    new-instance p1, Lhy2;

    const/16 v0, 0xd

    invoke-direct {p1, v0, p0, p2}, Lhy2;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v2, p1}, LGB2;->c(Ljava/lang/Runnable;)V

    return-void

    :pswitch_2
    const-string v0, "name"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "service"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v2, Lwb0;

    sget p1, LO21;->b:I

    const-string p1, "androidx.room.IMultiInstanceInvalidationService"

    invoke-interface {p2, p1}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object p1

    if-eqz p1, :cond_1

    instance-of v0, p1, Lsn0;

    if-eqz v0, :cond_1

    check-cast p1, Lsn0;

    goto :goto_0

    :cond_1
    new-instance p1, Lrn0;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object p2, p1, Lrn0;->a:Landroid/os/IBinder;

    :goto_0
    iput-object p1, v2, Lwb0;->g:Ljava/lang/Object;

    iget-object p1, v2, Lwb0;->d:Ljava/lang/Object;

    check-cast p1, Ljava/util/concurrent/Executor;

    iget-object p2, v2, Lwb0;->k:Ljava/lang/Object;

    check-cast p2, LK21;

    invoke-interface {p1, p2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final onServiceDisconnected(Landroid/content/ComponentName;)V
    .locals 3

    iget v0, p0, LN21;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LN21;->b:Ljava/lang/Object;

    check-cast v0, LxC2;

    iget-object v1, v0, LxC2;->b:Lsz0;

    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object p1

    const-string v2, "ServiceConnectionImpl.onServiceDisconnected(%s)"

    invoke-virtual {v1, v2, p1}, Lsz0;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    new-instance p1, LpC2;

    const/4 v1, 0x1

    invoke-direct {p1, p0, v1}, LpC2;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v0}, LxC2;->a()Landroid/os/Handler;

    move-result-object v0

    invoke-virtual {v0, p1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void

    :pswitch_0
    iget-object v0, p0, LN21;->b:Ljava/lang/Object;

    check-cast v0, LuC2;

    iget-object v1, v0, LuC2;->b:LpB0;

    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object p1

    const-string v2, "ServiceConnectionImpl.onServiceDisconnected(%s)"

    invoke-virtual {v1, v2, p1}, LpB0;->c(Ljava/lang/String;[Ljava/lang/Object;)V

    new-instance p1, LlC2;

    const/4 v1, 0x1

    invoke-direct {p1, p0, v1}, LlC2;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v0}, LuC2;->a()Landroid/os/Handler;

    move-result-object v0

    invoke-virtual {v0, p1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void

    :pswitch_1
    const/4 v0, 0x4

    const-string v1, "ServiceConnMgrImpl"

    invoke-static {v1, v0}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    const-string v0, "onServiceDisconnected: "

    invoke-virtual {v0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-static {v1, p1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    :cond_0
    iget-object p1, p0, LN21;->b:Ljava/lang/Object;

    check-cast p1, LGB2;

    new-instance v0, LK82;

    const/16 v1, 0x10

    invoke-direct {v0, p0, v1}, LK82;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {p1, v0}, LGB2;->c(Ljava/lang/Runnable;)V

    return-void

    :pswitch_2
    const-string v0, "name"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, LN21;->b:Ljava/lang/Object;

    check-cast p1, Lwb0;

    iget-object v0, p1, Lwb0;->d:Ljava/lang/Object;

    check-cast v0, Ljava/util/concurrent/Executor;

    iget-object v1, p1, Lwb0;->l:Ljava/lang/Object;

    check-cast v1, LK21;

    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    const/4 v0, 0x0

    iput-object v0, p1, Lwb0;->g:Ljava/lang/Object;

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
