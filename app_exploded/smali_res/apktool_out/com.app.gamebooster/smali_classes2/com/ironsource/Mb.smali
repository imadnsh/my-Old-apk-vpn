.class public Lcom/ironsource/Mb;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final g:Ljava/lang/String; = "Mb"


# instance fields
.field private final a:Lcom/ironsource/lifecycle/b;

.field private final b:Ljava/lang/Runnable;

.field private final c:Lcom/ironsource/Ag;

.field private final d:Ljava/lang/Object;

.field private e:Ljava/util/Timer;

.field private final f:Lcom/ironsource/Ca;


# direct methods
.method public constructor <init>(Ljava/lang/Runnable;Lcom/ironsource/lifecycle/b;Lcom/ironsource/Ag;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lcom/ironsource/Mb;->d:Ljava/lang/Object;

    new-instance v0, Lcom/ironsource/Mb$a;

    invoke-direct {v0, p0}, Lcom/ironsource/Mb$a;-><init>(Lcom/ironsource/Mb;)V

    iput-object v0, p0, Lcom/ironsource/Mb;->f:Lcom/ironsource/Ca;

    iput-object p1, p0, Lcom/ironsource/Mb;->b:Ljava/lang/Runnable;

    iput-object p2, p0, Lcom/ironsource/Mb;->a:Lcom/ironsource/lifecycle/b;

    iput-object p3, p0, Lcom/ironsource/Mb;->c:Lcom/ironsource/Ag;

    return-void
.end method

.method public static bridge synthetic a(Lcom/ironsource/Mb;)Lcom/ironsource/lifecycle/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ironsource/Mb;->a:Lcom/ironsource/lifecycle/b;

    return-object p0
.end method

.method public static bridge synthetic b(Lcom/ironsource/Mb;)Ljava/lang/Runnable;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ironsource/Mb;->b:Ljava/lang/Runnable;

    return-object p0
.end method

.method private b(J)V
    .locals 3

    .line 5
    iget-object v0, p0, Lcom/ironsource/Mb;->d:Ljava/lang/Object;

    monitor-enter v0

    .line 6
    :try_start_0
    invoke-direct {p0}, Lcom/ironsource/Mb;->c()V

    .line 7
    new-instance v1, Ljava/util/Timer;

    invoke-direct {v1}, Ljava/util/Timer;-><init>()V

    iput-object v1, p0, Lcom/ironsource/Mb;->e:Ljava/util/Timer;

    .line 8
    new-instance v2, Lcom/ironsource/Mb$b;

    invoke-direct {v2, p0}, Lcom/ironsource/Mb$b;-><init>(Lcom/ironsource/Mb;)V

    invoke-virtual {v1, v2, p1, p2}, Ljava/util/Timer;->schedule(Ljava/util/TimerTask;J)V

    .line 9
    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public static bridge synthetic c(Lcom/ironsource/Mb;)Lcom/ironsource/Ag;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ironsource/Mb;->c:Lcom/ironsource/Ag;

    return-object p0
.end method

.method private c()V
    .locals 2

    .line 2
    iget-object v0, p0, Lcom/ironsource/Mb;->d:Ljava/lang/Object;

    monitor-enter v0

    .line 3
    :try_start_0
    iget-object v1, p0, Lcom/ironsource/Mb;->e:Ljava/util/Timer;

    if-eqz v1, :cond_0

    .line 4
    invoke-virtual {v1}, Ljava/util/Timer;->cancel()V

    const/4 v1, 0x0

    .line 5
    iput-object v1, p0, Lcom/ironsource/Mb;->e:Ljava/util/Timer;

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_1

    .line 6
    :cond_0
    :goto_0
    monitor-exit v0

    return-void

    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public static bridge synthetic d(Lcom/ironsource/Mb;)Lcom/ironsource/Ca;
    .locals 0

    iget-object p0, p0, Lcom/ironsource/Mb;->f:Lcom/ironsource/Ca;

    return-object p0
.end method

.method public static bridge synthetic e(Lcom/ironsource/Mb;J)V
    .locals 0

    invoke-direct {p0, p1, p2}, Lcom/ironsource/Mb;->b(J)V

    return-void
.end method

.method public static bridge synthetic f(Lcom/ironsource/Mb;)V
    .locals 0

    invoke-direct {p0}, Lcom/ironsource/Mb;->c()V

    return-void
.end method


# virtual methods
.method public a()V
    .locals 2

    const-wide/16 v0, 0x0

    .line 2
    invoke-virtual {p0, v0, v1}, Lcom/ironsource/Mb;->a(J)V

    return-void
.end method

.method public a(J)V
    .locals 2

    const-wide/16 v0, 0x0

    cmp-long v0, p1, v0

    if-gez v0, :cond_0

    .line 3
    sget-object p1, Lcom/ironsource/Mb;->g:Ljava/lang/String;

    const-string p2, "cannot start timer with delay < 0"

    invoke-static {p1, p2}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    return-void

    .line 4
    :cond_0
    iget-object v0, p0, Lcom/ironsource/Mb;->a:Lcom/ironsource/lifecycle/b;

    iget-object v1, p0, Lcom/ironsource/Mb;->f:Lcom/ironsource/Ca;

    invoke-virtual {v0, v1}, Lcom/ironsource/lifecycle/b;->a(Lcom/ironsource/Ca;)V

    .line 5
    iget-object v0, p0, Lcom/ironsource/Mb;->c:Lcom/ironsource/Ag;

    invoke-virtual {v0, p1, p2}, Lcom/ironsource/Ag;->a(J)V

    .line 6
    iget-object v0, p0, Lcom/ironsource/Mb;->a:Lcom/ironsource/lifecycle/b;

    invoke-virtual {v0}, Lcom/ironsource/lifecycle/b;->e()Z

    move-result v0

    if-eqz v0, :cond_1

    .line 7
    iget-object p1, p0, Lcom/ironsource/Mb;->c:Lcom/ironsource/Ag;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    invoke-virtual {p1, v0, v1}, Lcom/ironsource/Ag;->c(J)V

    return-void

    .line 8
    :cond_1
    invoke-direct {p0, p1, p2}, Lcom/ironsource/Mb;->b(J)V

    return-void
.end method

.method public b()V
    .locals 2

    .line 2
    invoke-direct {p0}, Lcom/ironsource/Mb;->c()V

    .line 3
    iget-object v0, p0, Lcom/ironsource/Mb;->a:Lcom/ironsource/lifecycle/b;

    iget-object v1, p0, Lcom/ironsource/Mb;->f:Lcom/ironsource/Ca;

    invoke-virtual {v0, v1}, Lcom/ironsource/lifecycle/b;->b(Lcom/ironsource/Ca;)V

    .line 4
    iget-object v0, p0, Lcom/ironsource/Mb;->c:Lcom/ironsource/Ag;

    invoke-virtual {v0}, Lcom/ironsource/Ag;->b()V

    return-void
.end method
