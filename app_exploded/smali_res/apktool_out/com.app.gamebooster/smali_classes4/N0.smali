.class public final LN0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final a:LnS1;

.field public final b:Lcom/google/common/util/concurrent/ListenableFuture;


# direct methods
.method public constructor <init>(LnS1;Lcom/google/common/util/concurrent/ListenableFuture;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LN0;->a:LnS1;

    iput-object p2, p0, LN0;->b:Lcom/google/common/util/concurrent/ListenableFuture;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget-object v0, p0, LN0;->a:LnS1;

    iget-object v0, v0, La1;->a:Ljava/lang/Object;

    if-eq v0, p0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, LN0;->b:Lcom/google/common/util/concurrent/ListenableFuture;

    invoke-static {v0}, La1;->e(Lcom/google/common/util/concurrent/ListenableFuture;)Ljava/lang/Object;

    move-result-object v0

    sget-object v1, La1;->f:LH02;

    iget-object v2, p0, LN0;->a:LnS1;

    invoke-virtual {v1, v2, p0, v0}, LH02;->l(La1;Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, LN0;->a:LnS1;

    invoke-static {v0}, La1;->b(La1;)V

    :cond_1
    :goto_0
    return-void
.end method
