.class public final synthetic LMz1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/facebook/react/runtime/ReactHostImpl;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:LlC1;


# direct methods
.method public synthetic constructor <init>(Lcom/facebook/react/runtime/ReactHostImpl;Ljava/lang/String;LlC1;I)V
    .locals 0

    iput p4, p0, LMz1;->a:I

    iput-object p1, p0, LMz1;->b:Lcom/facebook/react/runtime/ReactHostImpl;

    iput-object p2, p0, LMz1;->c:Ljava/lang/String;

    iput-object p3, p0, LMz1;->d:LlC1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    iget v0, p0, LMz1;->a:I

    sget-object v1, LTi2;->a:LTi2;

    const-string v2, "Execute"

    const-string v3, "reactInstance"

    iget-object v4, p0, LMz1;->d:LlC1;

    iget-object v5, p0, LMz1;->c:Ljava/lang/String;

    iget-object v6, p0, LMz1;->b:Lcom/facebook/react/runtime/ReactHostImpl;

    check-cast p1, Lcom/facebook/react/runtime/ReactInstance;

    packed-switch v0, :pswitch_data_0

    sget-object v0, Lcom/facebook/react/runtime/ReactHostImpl;->A:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-static {p1, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v6, v5, v2}, Lcom/facebook/react/runtime/ReactHostImpl;->h(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {p1, v4}, Lcom/facebook/react/runtime/ReactInstance;->i(LlC1;)V

    return-object v1

    :pswitch_0
    sget-object v0, Lcom/facebook/react/runtime/ReactHostImpl;->A:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-static {p1, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v6, v5, v2}, Lcom/facebook/react/runtime/ReactHostImpl;->h(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {p1, v4}, Lcom/facebook/react/runtime/ReactInstance;->h(LlC1;)V

    return-object v1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
