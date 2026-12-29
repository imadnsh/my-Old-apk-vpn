.class public final LM0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final a:LZ0;

.field public final b:Lcom/google/common/util/concurrent/ListenableFuture;


# direct methods
.method public constructor <init>(LZ0;Lcom/google/common/util/concurrent/ListenableFuture;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LM0;->a:LZ0;

    iput-object p2, p0, LM0;->b:Lcom/google/common/util/concurrent/ListenableFuture;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget-object v0, p0, LM0;->a:LZ0;

    invoke-static {v0}, LZ0;->access$300(LZ0;)Ljava/lang/Object;

    move-result-object v1

    if-eq v1, p0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v1, p0, LM0;->b:Lcom/google/common/util/concurrent/ListenableFuture;

    invoke-static {v1}, LZ0;->access$400(Lcom/google/common/util/concurrent/ListenableFuture;)Ljava/lang/Object;

    move-result-object v1

    invoke-static {}, LZ0;->access$200()LB0;

    move-result-object v2

    invoke-virtual {v2, v0, p0, v1}, LB0;->b(LZ0;Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    const/4 v1, 0x0

    invoke-static {v0, v1}, LZ0;->access$500(LZ0;Z)V

    :cond_1
    :goto_0
    return-void
.end method
