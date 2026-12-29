.class public final LQj0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LjA1;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LRj0;

.field public final synthetic c:LMj0;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(LRj0;LMj0;Ljava/lang/Object;I)V
    .locals 0

    iput p4, p0, LQj0;->a:I

    iput-object p1, p0, LQj0;->b:LRj0;

    iput-object p2, p0, LQj0;->c:LMj0;

    iput-object p3, p0, LQj0;->d:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Lcom/facebook/react/bridge/ReactApplicationContext;)V
    .locals 2

    iget v0, p0, LQj0;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LQj0;->b:LRj0;

    iget-object v1, p0, LQj0;->c:LMj0;

    invoke-virtual {v0, p1, v1}, LRj0;->d(Lcom/facebook/react/bridge/ReactContext;LMj0;)V

    iget-object p1, p0, LQj0;->d:Ljava/lang/Object;

    check-cast p1, LnA1;

    iget-object p1, p1, LnA1;->r:Ljava/util/List;

    invoke-interface {p1, p0}, Ljava/util/Collection;->remove(Ljava/lang/Object;)Z

    return-void

    :pswitch_0
    iget-object v0, p0, LQj0;->b:LRj0;

    iget-object v1, p0, LQj0;->c:LMj0;

    invoke-virtual {v0, p1, v1}, LRj0;->d(Lcom/facebook/react/bridge/ReactContext;LMj0;)V

    iget-object p1, p0, LQj0;->d:Ljava/lang/Object;

    check-cast p1, Lcom/facebook/react/runtime/ReactHostImpl;

    invoke-virtual {p1, p0}, Lcom/facebook/react/runtime/ReactHostImpl;->k(LjA1;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
