.class public final LlB;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/lifecycle/DefaultLifecycleObserver;


# instance fields
.field public final synthetic a:LsM1;


# direct methods
.method public constructor <init>(LsM1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LlB;->a:LsM1;

    return-void
.end method


# virtual methods
.method public final onDestroy(LXN0;)V
    .locals 2

    const-string v0, "owner"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-super {p0, p1}, Landroidx/lifecycle/DefaultLifecycleObserver;->onDestroy(LXN0;)V

    iget-object p1, p0, LlB;->a:LsM1;

    new-instance v0, LFg;

    const/4 v1, 0x1

    invoke-direct {v0, p1, v1}, LFg;-><init>(LsM1;I)V

    monitor-enter p1

    :try_start_0
    invoke-virtual {v0}, LFg;->invoke()Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p1

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p1

    throw v0
.end method
