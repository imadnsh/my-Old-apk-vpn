.class public final LkC2;
.super LmC2;
.source "SourceFile"


# instance fields
.field public final synthetic b:I

.field public final synthetic c:Lcom/google/android/gms/tasks/TaskCompletionSource;

.field public final synthetic d:Ljava/lang/Object;

.field public final synthetic e:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LrC2;Lcom/google/android/gms/tasks/TaskCompletionSource;Ljava/lang/String;Lcom/google/android/gms/tasks/TaskCompletionSource;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LkC2;->b:I

    .line 1
    iput-object p1, p0, LkC2;->e:Ljava/lang/Object;

    iput-object p3, p0, LkC2;->d:Ljava/lang/Object;

    iput-object p4, p0, LkC2;->c:Lcom/google/android/gms/tasks/TaskCompletionSource;

    invoke-direct {p0, p2}, LmC2;-><init>(Lcom/google/android/gms/tasks/TaskCompletionSource;)V

    return-void
.end method

.method public constructor <init>(LxC2;Lcom/google/android/gms/tasks/TaskCompletionSource;Lcom/google/android/gms/tasks/TaskCompletionSource;LkC2;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LkC2;->b:I

    .line 2
    iput-object p1, p0, LkC2;->e:Ljava/lang/Object;

    iput-object p3, p0, LkC2;->c:Lcom/google/android/gms/tasks/TaskCompletionSource;

    iput-object p4, p0, LkC2;->d:Ljava/lang/Object;

    invoke-direct {p0, p2}, LmC2;-><init>(Lcom/google/android/gms/tasks/TaskCompletionSource;)V

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 7

    iget v0, p0, LkC2;->b:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LkC2;->e:Ljava/lang/Object;

    check-cast v0, LxC2;

    iget-object v0, v0, LxC2;->f:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, LkC2;->e:Ljava/lang/Object;

    check-cast v1, LxC2;

    iget-object v2, p0, LkC2;->c:Lcom/google/android/gms/tasks/TaskCompletionSource;

    iget-object v3, v1, LxC2;->e:Ljava/util/HashSet;

    invoke-virtual {v3, v2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    invoke-virtual {v2}, Lcom/google/android/gms/tasks/TaskCompletionSource;->getTask()Lcom/google/android/gms/tasks/Task;

    move-result-object v3

    new-instance v4, LPH1;

    invoke-direct {v4, v1, v2}, LPH1;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v3, v4}, Lcom/google/android/gms/tasks/Task;->addOnCompleteListener(Lcom/google/android/gms/tasks/OnCompleteListener;)Lcom/google/android/gms/tasks/Task;

    iget-object v1, p0, LkC2;->e:Ljava/lang/Object;

    check-cast v1, LxC2;

    iget-object v1, v1, LxC2;->k:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    move-result v1

    if-lez v1, :cond_0

    iget-object v1, p0, LkC2;->e:Ljava/lang/Object;

    check-cast v1, LxC2;

    iget-object v1, v1, LxC2;->b:Lsz0;

    const-string v2, "Already connected to the service."

    const/4 v3, 0x0

    new-array v3, v3, [Ljava/lang/Object;

    invoke-virtual {v1, v2, v3}, Lsz0;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_1

    :cond_0
    :goto_0
    iget-object v1, p0, LkC2;->e:Ljava/lang/Object;

    check-cast v1, LxC2;

    iget-object v2, p0, LkC2;->d:Ljava/lang/Object;

    check-cast v2, LkC2;

    invoke-static {v1, v2}, LxC2;->b(LxC2;LkC2;)V

    monitor-exit v0

    return-void

    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1

    :pswitch_0
    iget-object v0, p0, LkC2;->c:Lcom/google/android/gms/tasks/TaskCompletionSource;

    iget-object v1, p0, LkC2;->e:Ljava/lang/Object;

    check-cast v1, LrC2;

    iget-object v2, p0, LkC2;->d:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    :try_start_1
    iget-object v3, v1, LrC2;->a:LxC2;

    iget-object v3, v3, LxC2;->m:LXB2;

    iget-object v4, v1, LrC2;->b:Ljava/lang/String;

    invoke-static {v1, v2}, LrC2;->a(LrC2;Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v5

    new-instance v6, LoC2;

    invoke-direct {v6, v1, v0, v2}, LoC2;-><init>(LrC2;Lcom/google/android/gms/tasks/TaskCompletionSource;Ljava/lang/String;)V

    invoke-interface {v3, v4, v5, v6}, LXB2;->c(Ljava/lang/String;Landroid/os/Bundle;LoC2;)V
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_2

    :catch_0
    move-exception v1

    sget-object v3, LrC2;->e:Lsz0;

    filled-new-array {v2}, [Ljava/lang/Object;

    move-result-object v2

    const-string v4, "requestUpdateInfo(%s)"

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v5, "PlayCore"

    const/4 v6, 0x6

    invoke-static {v5, v6}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result v6

    if-eqz v6, :cond_1

    iget-object v3, v3, Lsz0;->a:Ljava/lang/String;

    invoke-static {v3, v4, v2}, Lsz0;->c(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v5, v2, v1}, Lio/sentry/android/core/S;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :cond_1
    new-instance v2, Ljava/lang/RuntimeException;

    invoke-direct {v2, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    invoke-virtual {v0, v2}, Lcom/google/android/gms/tasks/TaskCompletionSource;->trySetException(Ljava/lang/Exception;)Z

    :goto_2
    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
