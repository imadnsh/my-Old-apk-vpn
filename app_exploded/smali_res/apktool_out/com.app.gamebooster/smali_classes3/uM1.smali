.class public final LuM1;
.super Lno2;
.source "SourceFile"


# instance fields
.field public a:LsM1;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lno2;-><init>()V

    return-void
.end method


# virtual methods
.method public final onCleared()V
    .locals 4

    invoke-super {p0}, Lno2;->onCleared()V

    iget-object v0, p0, LuM1;->a:LsM1;

    if-eqz v0, :cond_0

    iget-boolean v1, v0, LsM1;->i:Z

    if-nez v1, :cond_0

    iget-object v1, v0, LsM1;->d:LjU;

    iget-object v1, v1, LjU;->d:Ljava/lang/Object;

    check-cast v1, LZ81;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Closing scope "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v3, p0, LuM1;->a:LsM1;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, LZ81;->u(Ljava/lang/String;)V

    new-instance v1, LFg;

    const/4 v2, 0x1

    invoke-direct {v1, v0, v2}, LFg;-><init>(LsM1;I)V

    monitor-enter v0

    :try_start_0
    invoke-virtual {v1}, LFg;->invoke()Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    goto :goto_0

    :catchall_0
    move-exception v1

    monitor-exit v0

    throw v1

    :cond_0
    :goto_0
    const/4 v0, 0x0

    iput-object v0, p0, LuM1;->a:LsM1;

    return-void
.end method
