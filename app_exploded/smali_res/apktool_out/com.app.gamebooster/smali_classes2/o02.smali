.class public final Lo02;
.super Lr02;
.source "SourceFile"


# instance fields
.field public c:LK1;

.field public d:I

.field public e:I


# direct methods
.method public constructor <init>(JLK1;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Lr02;-><init>(J)V

    iput-object p3, p0, Lo02;->c:LK1;

    return-void
.end method


# virtual methods
.method public final a(Lr02;)V
    .locals 2

    sget-object v0, LR81;->b:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    const-string v1, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.StateListStateRecord>"

    invoke-static {p1, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v1, p1

    check-cast v1, Lo02;

    iget-object v1, v1, Lo02;->c:LK1;

    iput-object v1, p0, Lo02;->c:LK1;

    move-object v1, p1

    check-cast v1, Lo02;

    iget v1, v1, Lo02;->d:I

    iput v1, p0, Lo02;->d:I

    check-cast p1, Lo02;

    iget p1, p1, Lo02;->e:I

    iput p1, p0, Lo02;->e:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0

    throw p1
.end method

.method public final b(J)Lr02;
    .locals 2

    new-instance v0, Lo02;

    iget-object v1, p0, Lo02;->c:LK1;

    invoke-direct {v0, p1, p2, v1}, Lo02;-><init>(JLK1;)V

    return-object v0
.end method
