.class public final synthetic LNz1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LxF;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/facebook/react/runtime/ReactHostImpl;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lcom/facebook/react/runtime/ReactHostImpl;Ljava/lang/String;Ljava/lang/Object;I)V
    .locals 0

    iput p4, p0, LNz1;->a:I

    iput-object p1, p0, LNz1;->b:Lcom/facebook/react/runtime/ReactHostImpl;

    iput-object p2, p0, LNz1;->c:Ljava/lang/String;

    iput-object p3, p0, LNz1;->d:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Lr62;)Ljava/lang/Object;
    .locals 8

    iget v0, p0, LNz1;->a:I

    const-string v1, "Execute: reactInstance is null. Dropping work."

    const-string v2, ")"

    const-string v3, "task"

    const/4 v4, 0x0

    iget-object v5, p0, LNz1;->d:Ljava/lang/Object;

    iget-object v6, p0, LNz1;->c:Ljava/lang/String;

    iget-object v7, p0, LNz1;->b:Lcom/facebook/react/runtime/ReactHostImpl;

    packed-switch v0, :pswitch_data_0

    check-cast v5, LMz1;

    sget-object v0, Lcom/facebook/react/runtime/ReactHostImpl;->A:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-static {p1, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Lr62;->d()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/facebook/react/runtime/ReactInstance;

    if-nez p1, :cond_0

    const-string p1, "callAfterGetOrCreateReactInstance("

    invoke-static {p1, v6, v2}, Lvk;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v7, p1, v1, v4}, Lcom/facebook/react/runtime/ReactHostImpl;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    goto :goto_0

    :cond_0
    invoke-virtual {v5, p1}, LMz1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :goto_0
    return-object v4

    :pswitch_0
    check-cast v5, Ljava/lang/Exception;

    sget-object v0, Lcom/facebook/react/runtime/ReactHostImpl;->A:Ljava/util/concurrent/atomic/AtomicInteger;

    const-string v0, "it"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v7, v6, v5}, Lcom/facebook/react/runtime/ReactHostImpl;->d(Ljava/lang/String;Ljava/lang/Exception;)Lr62;

    move-result-object p1

    return-object p1

    :pswitch_1
    check-cast v5, Lkotlin/jvm/functions/Function1;

    sget-object v0, Lcom/facebook/react/runtime/ReactHostImpl;->A:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-static {p1, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Lr62;->d()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/facebook/react/runtime/ReactInstance;

    if-nez p1, :cond_1

    const-string p1, "callWithExistingReactInstance("

    invoke-static {p1, v6, v2}, Lvk;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v7, p1, v1, v4}, Lcom/facebook/react/runtime/ReactHostImpl;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    const/4 p1, 0x0

    goto :goto_1

    :cond_1
    invoke-interface {v5, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    const/4 p1, 0x1

    :goto_1
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
