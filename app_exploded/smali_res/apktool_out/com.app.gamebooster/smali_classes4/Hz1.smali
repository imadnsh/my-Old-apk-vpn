.class public final synthetic LHz1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/facebook/react/runtime/ReactHostImpl;


# direct methods
.method public synthetic constructor <init>(Lcom/facebook/react/runtime/ReactHostImpl;I)V
    .locals 0

    iput p2, p0, LHz1;->a:I

    iput-object p1, p0, LHz1;->b:Lcom/facebook/react/runtime/ReactHostImpl;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 4

    iget v0, p0, LHz1;->a:I

    const/4 v1, 0x0

    iget-object v2, p0, LHz1;->b:Lcom/facebook/react/runtime/ReactHostImpl;

    packed-switch v0, :pswitch_data_0

    iget-object v0, v2, Lcom/facebook/react/runtime/ReactHostImpl;->x:Lr62;

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const-string v0, "getOrCreateStartTask()"

    const-string v3, "Schedule"

    invoke-virtual {v2, v0, v3}, Lcom/facebook/react/runtime/ReactHostImpl;->h(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v2, v1}, Lcom/facebook/react/runtime/ReactHostImpl;->o(I)Lr62;

    move-result-object v0

    new-instance v1, LPz1;

    const/4 v3, 0x4

    invoke-direct {v1, v2, v3}, LPz1;-><init>(Lcom/facebook/react/runtime/ReactHostImpl;I)V

    iget-object v3, v2, Lcom/facebook/react/runtime/ReactHostImpl;->d:Ljava/util/concurrent/Executor;

    invoke-virtual {v0, v1, v3}, Lr62;->b(LxF;Ljava/util/concurrent/Executor;)Lr62;

    move-result-object v0

    iput-object v0, v2, Lcom/facebook/react/runtime/ReactHostImpl;->x:Lr62;

    :goto_0
    return-object v0

    :pswitch_0
    sget-object v0, Lcom/facebook/react/runtime/ReactHostImpl;->A:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {v2, v1}, Lcom/facebook/react/runtime/ReactHostImpl;->o(I)Lr62;

    move-result-object v0

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
