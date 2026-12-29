.class public final LJi;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# static fields
.field public static g:Landroid/os/Handler;


# instance fields
.field public final a:LPU0;

.field public volatile b:I

.field public final c:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public final d:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public e:Z

.field public final synthetic f:LKi;


# direct methods
.method public constructor <init>(LKi;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LJi;->f:LKi;

    const/4 p1, 0x1

    iput p1, p0, LJi;->b:I

    new-instance p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>()V

    iput-object p1, p0, LJi;->c:Ljava/util/concurrent/atomic/AtomicBoolean;

    new-instance p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>()V

    iput-object p1, p0, LJi;->d:Ljava/util/concurrent/atomic/AtomicBoolean;

    new-instance p1, LuU;

    const/4 v0, 0x1

    invoke-direct {p1, p0, v0}, LuU;-><init>(Ljava/lang/Object;I)V

    new-instance v0, LPU0;

    invoke-direct {v0, p0, p1}, LPU0;-><init>(LJi;LuU;)V

    iput-object v0, p0, LJi;->a:LPU0;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)V
    .locals 3

    const-class v0, LJi;

    monitor-enter v0

    :try_start_0
    sget-object v1, LJi;->g:Landroid/os/Handler;

    if-nez v1, :cond_0

    new-instance v1, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v2

    invoke-direct {v1, v2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    sput-object v1, LJi;->g:Landroid/os/Handler;

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    :goto_0
    sget-object v1, LJi;->g:Landroid/os/Handler;

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    new-instance v0, Lp80;

    const/4 v2, 0x3

    invoke-direct {v0, v2, p0, p1}, Lp80;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void

    :goto_1
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public final run()V
    .locals 1

    const/4 v0, 0x0

    iput-boolean v0, p0, LJi;->e:Z

    iget-object v0, p0, LJi;->f:LKi;

    invoke-virtual {v0}, LKi;->executePendingTask()V

    return-void
.end method
