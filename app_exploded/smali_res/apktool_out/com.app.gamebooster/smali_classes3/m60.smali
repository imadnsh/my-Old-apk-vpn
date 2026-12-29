.class public final Lm60;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic i:Lj60;


# direct methods
.method public constructor <init>(Lj60;)V
    .locals 0

    iput-object p1, p0, Lm60;->i:Lj60;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    iget-object v0, p0, Lm60;->i:Lj60;

    monitor-enter v0

    :try_start_0
    iget-object v1, v0, Lj60;->d:LzZ1;

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    invoke-virtual {v1, v2}, LnB0;->c(Ljava/util/concurrent/CancellationException;)V

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_1

    :cond_0
    :goto_0
    iput-object v2, v0, Lj60;->d:LzZ1;

    iput-object v2, v0, Lj60;->e:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :goto_1
    monitor-exit v0

    throw v1
.end method
