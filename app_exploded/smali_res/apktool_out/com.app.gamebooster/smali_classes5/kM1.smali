.class public abstract LkM1;
.super LT20;
.source "SourceFile"


# instance fields
.field public b:LRG;


# virtual methods
.method public final g0(LHG;Ljava/lang/Runnable;)V
    .locals 1

    iget-object p1, p0, LkM1;->b:LRG;

    const/4 v0, 0x6

    invoke-static {p1, p2, v0}, LRG;->g(LRG;Ljava/lang/Runnable;I)V

    return-void
.end method

.method public final h0(LHG;Ljava/lang/Runnable;)V
    .locals 1

    iget-object p1, p0, LkM1;->b:LRG;

    const/4 v0, 0x2

    invoke-static {p1, p2, v0}, LRG;->g(LRG;Ljava/lang/Runnable;I)V

    return-void
.end method

.method public final k0()Ljava/util/concurrent/Executor;
    .locals 1

    iget-object v0, p0, LkM1;->b:LRG;

    return-object v0
.end method
