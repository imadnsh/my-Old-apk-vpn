.class public final synthetic LR9;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LS9;


# direct methods
.method public synthetic constructor <init>(LS9;I)V
    .locals 0

    iput p2, p0, LR9;->a:I

    iput-object p1, p0, LR9;->b:LS9;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    iget v0, p0, LR9;->a:I

    iget-object v1, p0, LR9;->b:LS9;

    packed-switch v0, :pswitch_data_0

    sget v0, LS9;->k:I

    :catchall_0
    :goto_0
    iget-object v0, v1, LS9;->f:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v0

    if-eqz v0, :cond_0

    :try_start_0
    invoke-virtual {v1}, LS9;->a()V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    goto :goto_0

    :catchall_1
    :try_start_1
    iget-object v0, v1, LS9;->b:Lkn0;

    const-string v2, "AndroidLogAnrDetector: error in watchdog"

    check-cast v0, LU9;

    invoke-virtual {v0, v2}, LU9;->b(Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    :catch_0
    :cond_0
    return-void

    :pswitch_0
    sget v0, LS9;->k:I

    const-string v0, "this$0"

    invoke-static {v1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, v1, LS9;->g:LZd;

    iget-object v1, v0, LZd;->j:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v2, 0x1

    invoke-virtual {v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    :try_start_2
    iget-object v1, v0, LZd;->g:Ljava/util/concurrent/atomic/AtomicLong;

    iget-object v0, v0, LZd;->f:LL11;

    check-cast v0, LPs;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v2

    invoke-virtual {v1, v2, v3}, Ljava/util/concurrent/atomic/AtomicLong;->set(J)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    :catchall_2
    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
