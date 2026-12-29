.class public final LGQ;
.super Ljava/util/TimerTask;
.source "SourceFile"


# instance fields
.field public final synthetic a:LV9;

.field public final synthetic b:LHQ;

.field public final synthetic c:Ljava/util/Timer;


# direct methods
.method public constructor <init>(LV9;LHQ;Ljava/util/Timer;)V
    .locals 0

    iput-object p1, p0, LGQ;->a:LV9;

    iput-object p2, p0, LGQ;->b:LHQ;

    iput-object p3, p0, LGQ;->c:Ljava/util/Timer;

    invoke-direct {p0}, Ljava/util/TimerTask;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    iget-object v0, p0, LGQ;->c:Ljava/util/Timer;

    iget-object v1, p0, LGQ;->b:LHQ;

    const/4 v2, 0x0

    :try_start_0
    iget-object v3, p0, LGQ;->a:LV9;

    invoke-virtual {v3}, LV9;->invoke()Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object v3, v1, LHQ;->a:Ljava/util/concurrent/atomic/AtomicReference;

    :cond_0
    invoke-virtual {v3, v0, v2}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    goto :goto_0

    :cond_1
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v1

    if-eq v1, v0, :cond_0

    :goto_0
    return-void

    :catchall_0
    move-exception v3

    iget-object v1, v1, LHQ;->a:Ljava/util/concurrent/atomic/AtomicReference;

    :goto_1
    invoke-virtual {v1, v0, v2}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_2

    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v4

    if-ne v4, v0, :cond_2

    goto :goto_1

    :cond_2
    throw v3
.end method
