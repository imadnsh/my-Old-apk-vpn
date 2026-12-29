.class public final LkU;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:I

.field public final b:Ljava/lang/String;

.field public final c:LiU;

.field public final d:J

.field public final e:J

.field public final f:J

.field public final g:LW81;

.field public final h:LU81;

.field public final i:LV81;

.field public final j:Landroid/content/Context;


# direct methods
.method public constructor <init>(LjU;)V
    .locals 5

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iget-object v0, p1, LjU;->d:Ljava/lang/Object;

    check-cast v0, Landroid/content/Context;

    iput-object v0, p0, LkU;->j:Landroid/content/Context;

    iget-object v1, p1, LjU;->b:Ljava/lang/Object;

    check-cast v1, LiU;

    const/4 v2, 0x1

    if-nez v1, :cond_1

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v3, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    move v3, v2

    :goto_1
    const-string v4, "Either a non-null context or a base directory path or supplier must be provided."

    if-eqz v3, :cond_6

    if-nez v1, :cond_2

    if-eqz v0, :cond_2

    new-instance v0, LiU;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, LiU;-><init>(Ljava/lang/Object;I)V

    iput-object v0, p1, LjU;->b:Ljava/lang/Object;

    :cond_2
    iput v2, p0, LkU;->a:I

    const-string v0, "image_cache"

    iput-object v0, p0, LkU;->b:Ljava/lang/String;

    iget-object v0, p1, LjU;->b:Ljava/lang/Object;

    check-cast v0, LiU;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object v0, p0, LkU;->c:LiU;

    const-wide/32 v0, 0x2800000

    iput-wide v0, p0, LkU;->d:J

    const-wide/32 v0, 0xa00000

    iput-wide v0, p0, LkU;->e:J

    const-wide/32 v0, 0x200000

    iput-wide v0, p0, LkU;->f:J

    iget-object p1, p1, LjU;->c:Ljava/lang/Object;

    check-cast p1, LW81;

    iput-object p1, p0, LkU;->g:LW81;

    const-class p1, LU81;

    monitor-enter p1

    :try_start_0
    sget-object v0, LU81;->b:LU81;

    if-nez v0, :cond_3

    new-instance v0, LU81;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LU81;-><init>(I)V

    sput-object v0, LU81;->b:LU81;

    goto :goto_2

    :catchall_0
    move-exception v0

    goto :goto_7

    :cond_3
    :goto_2
    sget-object v0, LU81;->b:LU81;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p1

    iput-object v0, p0, LkU;->h:LU81;

    const-class v0, LV81;

    monitor-enter v0

    :try_start_1
    sget-object p1, LV81;->b:LV81;

    if-nez p1, :cond_4

    new-instance p1, LV81;

    const/4 v1, 0x0

    invoke-direct {p1, v1}, LV81;-><init>(I)V

    sput-object p1, LV81;->b:LV81;

    goto :goto_3

    :catchall_1
    move-exception p1

    goto :goto_6

    :cond_4
    :goto_3
    sget-object p1, LV81;->b:LV81;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    monitor-exit v0

    iput-object p1, p0, LkU;->i:LV81;

    const-class p1, LW81;

    monitor-enter p1

    :try_start_2
    sget-object v0, LW81;->b:LW81;

    if-nez v0, :cond_5

    new-instance v0, LW81;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LW81;-><init>(I)V

    sput-object v0, LW81;->b:LW81;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    goto :goto_4

    :catchall_2
    move-exception v0

    goto :goto_5

    :cond_5
    :goto_4
    monitor-exit p1

    return-void

    :goto_5
    :try_start_3
    monitor-exit p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    throw v0

    :goto_6
    :try_start_4
    monitor-exit v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    throw p1

    :goto_7
    :try_start_5
    monitor-exit p1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    throw v0

    :cond_6
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1, v4}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
