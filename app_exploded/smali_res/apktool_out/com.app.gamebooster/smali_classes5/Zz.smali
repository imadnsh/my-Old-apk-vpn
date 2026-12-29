.class public final synthetic LZz;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;

.field public final synthetic e:Ljava/lang/Object;

.field public final synthetic f:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(IILjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    iput p2, p0, LZz;->a:I

    iput-object p3, p0, LZz;->c:Ljava/lang/Object;

    iput-object p4, p0, LZz;->d:Ljava/lang/Object;

    iput p1, p0, LZz;->b:I

    iput-object p5, p0, LZz;->e:Ljava/lang/Object;

    iput-object p6, p0, LZz;->f:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    iget v0, p0, LZz;->a:I

    sget-object v1, LTi2;->a:LTi2;

    const/4 v2, 0x0

    iget-object v3, p0, LZz;->f:Ljava/lang/Object;

    iget-object v4, p0, LZz;->e:Ljava/lang/Object;

    iget v5, p0, LZz;->b:I

    iget-object v6, p0, LZz;->d:Ljava/lang/Object;

    iget-object v7, p0, LZz;->c:Ljava/lang/Object;

    packed-switch v0, :pswitch_data_0

    check-cast v7, Lcom/facebook/react/runtime/ReactHostImpl;

    check-cast v6, Ljava/lang/String;

    check-cast v4, Ljava/lang/String;

    check-cast v3, Lcom/facebook/react/bridge/Callback;

    check-cast p1, Lcom/facebook/react/runtime/ReactInstance;

    sget-object v0, Lcom/facebook/react/runtime/ReactHostImpl;->A:Ljava/util/concurrent/atomic/AtomicInteger;

    const-string v0, "reactInstance"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "Execute"

    invoke-virtual {v7, v6, v0}, Lcom/facebook/react/runtime/ReactHostImpl;->h(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {p1, v5, v4}, Lcom/facebook/react/runtime/ReactInstance;->g(ILjava/lang/String;)V

    new-array p1, v2, [Ljava/lang/Object;

    invoke-interface {v3, p1}, Lcom/facebook/react/bridge/Callback;->invoke([Ljava/lang/Object;)V

    return-object v1

    :pswitch_0
    check-cast v7, [Leo1;

    check-cast v6, LaA;

    check-cast v4, LpX0;

    check-cast v3, [I

    check-cast p1, Ldo1;

    array-length v0, v7

    move v8, v2

    :goto_0
    if-ge v2, v0, :cond_3

    aget-object v9, v7, v2

    add-int/lit8 v10, v8, 0x1

    invoke-static {v9}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v9}, Leo1;->t()Ljava/lang/Object;

    move-result-object v11

    instance-of v12, v11, LeK1;

    const/4 v13, 0x0

    if-eqz v12, :cond_0

    check-cast v11, LeK1;

    goto :goto_1

    :cond_0
    move-object v11, v13

    :goto_1
    invoke-interface {v4}, LTy0;->getLayoutDirection()LbJ0;

    move-result-object v12

    if-eqz v11, :cond_1

    iget-object v13, v11, LeK1;->c:LHP;

    :cond_1
    if-eqz v13, :cond_2

    iget v11, v9, Leo1;->a:I

    invoke-virtual {v13, v5, v11, v12}, LHP;->h(IILbJ0;)I

    move-result v11

    goto :goto_2

    :cond_2
    iget-object v11, v6, LaA;->b:Ll7;

    iget v13, v9, Leo1;->a:I

    invoke-interface {v11, v13, v5, v12}, Ll7;->a(IILbJ0;)I

    move-result v11

    :goto_2
    aget v8, v3, v8

    invoke-static {p1, v9, v11, v8}, Ldo1;->m(Ldo1;Leo1;II)V

    add-int/lit8 v2, v2, 0x1

    move v8, v10

    goto :goto_0

    :cond_3
    return-object v1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
