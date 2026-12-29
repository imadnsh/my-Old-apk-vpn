.class public final LrU1;
.super Ljava/lang/Thread;
.source "SourceFile"


# instance fields
.field public final synthetic a:Landroid/os/ConditionVariable;

.field public final synthetic b:LsU1;


# direct methods
.method public constructor <init>(LsU1;Landroid/os/ConditionVariable;)V
    .locals 0

    iput-object p1, p0, LrU1;->b:LsU1;

    iput-object p2, p0, LrU1;->a:Landroid/os/ConditionVariable;

    const-string p1, "ExoPlayer:SimpleCacheInit"

    invoke-direct {p0, p1}, Ljava/lang/Thread;-><init>(Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget-object v0, p0, LrU1;->b:LsU1;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, LrU1;->a:Landroid/os/ConditionVariable;

    invoke-virtual {v1}, Landroid/os/ConditionVariable;->open()V

    iget-object v1, p0, LrU1;->b:LsU1;

    invoke-static {v1}, LsU1;->a(LsU1;)V

    iget-object v1, p0, LrU1;->b:LsU1;

    iget-object v1, v1, LsU1;->b:LSM0;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method
