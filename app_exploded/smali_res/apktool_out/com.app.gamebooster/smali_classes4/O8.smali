.class public final LO8;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/ComponentCallbacks2;


# instance fields
.field public final synthetic a:LUH1;


# direct methods
.method public constructor <init>(LUH1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LO8;->a:LUH1;

    return-void
.end method


# virtual methods
.method public final onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 1

    iget-object p1, p0, LO8;->a:LUH1;

    monitor-enter p1

    :try_start_0
    iget-object v0, p1, LUH1;->a:Lp31;

    invoke-virtual {v0}, Lp31;->c()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p1

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p1

    throw v0
.end method

.method public final onLowMemory()V
    .locals 2

    iget-object v0, p0, LO8;->a:LUH1;

    monitor-enter v0

    :try_start_0
    iget-object v1, v0, LUH1;->a:Lp31;

    invoke-virtual {v1}, Lp31;->c()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    monitor-exit v0

    throw v1
.end method

.method public final onTrimMemory(I)V
    .locals 1

    iget-object p1, p0, LO8;->a:LUH1;

    monitor-enter p1

    :try_start_0
    iget-object v0, p1, LUH1;->a:Lp31;

    invoke-virtual {v0}, Lp31;->c()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p1

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p1

    throw v0
.end method
