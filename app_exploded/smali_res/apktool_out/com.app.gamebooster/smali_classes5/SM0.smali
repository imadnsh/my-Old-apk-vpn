.class public final LSM0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/util/TreeSet;

.field public b:J


# direct methods
.method public constructor <init>()V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/TreeSet;

    new-instance v1, Lza;

    const/16 v2, 0x12

    invoke-direct {v1, v2}, Lza;-><init>(I)V

    invoke-direct {v0, v1}, Ljava/util/TreeSet;-><init>(Ljava/util/Comparator;)V

    iput-object v0, p0, LSM0;->a:Ljava/util/TreeSet;

    return-void
.end method


# virtual methods
.method public final a(LDs;J)V
    .locals 4

    :goto_0
    iget-wide v0, p0, LSM0;->b:J

    add-long/2addr v0, p2

    const-wide/32 v2, 0x3200000

    cmp-long v0, v0, v2

    if-lez v0, :cond_0

    iget-object v0, p0, LSM0;->a:Ljava/util/TreeSet;

    invoke-virtual {v0}, Ljava/util/TreeSet;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, LSM0;->a:Ljava/util/TreeSet;

    invoke-virtual {v0}, Ljava/util/TreeSet;->first()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LQs;

    move-object v1, p1

    check-cast v1, LsU1;

    monitor-enter v1

    const/4 v2, 0x1

    :try_start_0
    invoke-static {v2}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    invoke-virtual {v1, v0}, LsU1;->k(LQs;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v1

    goto :goto_0

    :catchall_0
    move-exception p1

    :try_start_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1

    :cond_0
    return-void
.end method

.method public final b(LsU1;LuU1;)V
    .locals 4

    iget-object v0, p0, LSM0;->a:Ljava/util/TreeSet;

    invoke-virtual {v0, p2}, Ljava/util/TreeSet;->add(Ljava/lang/Object;)Z

    iget-wide v0, p0, LSM0;->b:J

    iget-wide v2, p2, LQs;->c:J

    add-long/2addr v0, v2

    iput-wide v0, p0, LSM0;->b:J

    const-wide/16 v0, 0x0

    invoke-virtual {p0, p1, v0, v1}, LSM0;->a(LDs;J)V

    return-void
.end method
