.class public final LW1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final a:LZ1;

.field public final b:Lcom/google/common/util/concurrent/ListenableFuture;


# direct methods
.method public constructor <init>(LZ1;Lcom/google/common/util/concurrent/ListenableFuture;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LW1;->a:LZ1;

    iput-object p2, p0, LW1;->b:Lcom/google/common/util/concurrent/ListenableFuture;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget-object v0, p0, LW1;->a:LZ1;

    iget-object v0, v0, LZ1;->value:Ljava/lang/Object;

    if-eq v0, p0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, LW1;->b:Lcom/google/common/util/concurrent/ListenableFuture;

    invoke-static {v0}, LZ1;->getFutureValue(Lcom/google/common/util/concurrent/ListenableFuture;)Ljava/lang/Object;

    move-result-object v0

    sget-object v1, LZ1;->ATOMIC_HELPER:LQ1;

    iget-object v2, p0, LW1;->a:LZ1;

    invoke-virtual {v1, v2, p0, v0}, LQ1;->b(LZ1;Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, LW1;->a:LZ1;

    invoke-static {v0}, LZ1;->complete(LZ1;)V

    :cond_1
    :goto_0
    return-void
.end method
