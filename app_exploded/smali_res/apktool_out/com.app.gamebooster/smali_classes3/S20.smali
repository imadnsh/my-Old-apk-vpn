.class public final LS20;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/util/concurrent/atomic/AtomicReference;

.field public b:LjU;


# direct methods
.method public constructor <init>()V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    sget-object v1, Lcs0;->b:Lcs0;

    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, LS20;->a:Ljava/util/concurrent/atomic/AtomicReference;

    new-instance v0, LjU;

    const/4 v1, 0x5

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, LjU;-><init>(IZ)V

    iput-object v0, p0, LS20;->b:LjU;

    return-void
.end method


# virtual methods
.method public final a(LAi;Ljava/util/concurrent/Executor;)Lcom/google/common/util/concurrent/ListenableFuture;
    .locals 7

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v5, LR20;

    sget-object v0, LQ20;->a:LQ20;

    invoke-direct {v5, v0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    iput-object p2, v5, LR20;->b:Ljava/util/concurrent/Executor;

    iput-object p0, v5, LR20;->a:LS20;

    new-instance p2, Lgz2;

    const/16 v0, 0xd

    invoke-direct {p2, v0, v5, p1}, Lgz2;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    new-instance v2, LmS1;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    iget-object p1, p0, LS20;->a:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {p1, v2}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    move-object v3, p1

    check-cast v3, Lcom/google/common/util/concurrent/ListenableFuture;

    new-instance v1, LYe2;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    new-instance p1, LXe2;

    invoke-direct {p1, v1, p2}, LXe2;-><init>(LYe2;LAi;)V

    iput-object p1, v1, LYe2;->b:LGy0;

    invoke-interface {v3, v1, v5}, Lcom/google/common/util/concurrent/ListenableFuture;->addListener(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    invoke-static {v1}, Lrf0;->e(Lcom/google/common/util/concurrent/ListenableFuture;)Lcom/google/common/util/concurrent/ListenableFuture;

    move-result-object v4

    new-instance v0, Lvg;

    const/4 v6, 0x5

    invoke-direct/range {v0 .. v6}, Lvg;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    sget-object p1, LWT;->a:LWT;

    invoke-interface {v4, v0, p1}, Lcom/google/common/util/concurrent/ListenableFuture;->addListener(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    invoke-virtual {v1, v0, p1}, LZ0;->addListener(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    return-object v4
.end method
