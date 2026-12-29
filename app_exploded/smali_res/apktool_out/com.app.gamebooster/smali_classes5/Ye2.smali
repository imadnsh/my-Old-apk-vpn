.class public final LYe2;
.super LCa0;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/RunnableFuture;


# instance fields
.field public volatile b:LGy0;


# direct methods
.method public constructor <init>(Ljava/util/concurrent/Callable;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, LXe2;

    invoke-direct {v0, p0, p1}, LXe2;-><init>(LYe2;Ljava/util/concurrent/Callable;)V

    iput-object v0, p0, LYe2;->b:LGy0;

    return-void
.end method


# virtual methods
.method public final afterDone()V
    .locals 1

    invoke-super {p0}, LZ0;->afterDone()V

    invoke-virtual {p0}, LZ0;->wasInterrupted()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, LYe2;->b:LGy0;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, LGy0;->c()V

    :cond_0
    const/4 v0, 0x0

    iput-object v0, p0, LYe2;->b:LGy0;

    return-void
.end method

.method public final pendingToString()Ljava/lang/String;
    .locals 3

    iget-object v0, p0, LYe2;->b:LGy0;

    if-eqz v0, :cond_0

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "task=["

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, "]"

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :cond_0
    invoke-super {p0}, LZ0;->pendingToString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final run()V
    .locals 1

    iget-object v0, p0, LYe2;->b:LGy0;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, LGy0;->run()V

    :cond_0
    const/4 v0, 0x0

    iput-object v0, p0, LYe2;->b:LGy0;

    return-void
.end method
