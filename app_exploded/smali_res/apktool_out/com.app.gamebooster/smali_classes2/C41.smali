.class public final LC41;
.super LB41;
.source "SourceFile"


# instance fields
.field public final synthetic b:I

.field public final synthetic c:I

.field public final synthetic d:Ljava/lang/Object;

.field public final synthetic e:Ljava/lang/Object;


# direct methods
.method public constructor <init>(ILjava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LC41;->b:I

    iput p1, p0, LC41;->c:I

    iput-object p2, p0, LC41;->d:Ljava/lang/Object;

    iput-object p3, p0, LC41;->e:Ljava/lang/Object;

    .line 1
    invoke-direct {p0}, LB41;-><init>()V

    return-void
.end method

.method public constructor <init>(Lcom/facebook/react/animated/NativeAnimatedModule;ILcom/facebook/react/bridge/ReadableArray;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LC41;->b:I

    iput-object p1, p0, LC41;->d:Ljava/lang/Object;

    iput p2, p0, LC41;->c:I

    iput-object p3, p0, LC41;->e:Ljava/lang/Object;

    .line 2
    invoke-direct {p0}, LB41;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(LL41;)V
    .locals 8

    iget v0, p0, LC41;->b:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LC41;->e:Ljava/lang/Object;

    check-cast v0, Lcom/facebook/react/bridge/ReadableArray;

    const-string v1, "animatedNodesManager"

    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v1, p0, LC41;->d:Ljava/lang/Object;

    check-cast v1, Lcom/facebook/react/animated/NativeAnimatedModule;

    invoke-static {v1}, Lcom/facebook/react/animated/NativeAnimatedModule;->access$getReactApplicationContextIfActiveOrWarn(Lcom/facebook/react/animated/NativeAnimatedModule;)Lcom/facebook/react/bridge/ReactApplicationContext;

    const/4 v2, 0x0

    :goto_0
    iget v3, p0, LC41;->c:I

    if-ge v2, v3, :cond_8

    sget-object v3, Ly41;->a:LwN;

    add-int/lit8 v4, v2, 0x1

    invoke-interface {v0, v2}, Lcom/facebook/react/bridge/ReadableArray;->getInt(I)I

    move-result v5

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v3, Ly41;->b:[Ly41;

    if-nez v3, :cond_0

    invoke-static {}, Ly41;->values()[Ly41;

    move-result-object v3

    :cond_0
    sget-object v6, Ly41;->b:[Ly41;

    if-nez v6, :cond_1

    sput-object v3, Ly41;->b:[Ly41;

    :cond_1
    add-int/lit8 v5, v5, -0x1

    aget-object v3, v3, v5

    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    move-result v3

    const/4 v5, 0x0

    const-string v6, "Required value was null."

    packed-switch v3, :pswitch_data_1

    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :pswitch_0
    add-int/lit8 v2, v2, 0x2

    goto :goto_0

    :pswitch_1
    add-int/lit8 v3, v2, 0x2

    invoke-interface {v0, v4}, Lcom/facebook/react/bridge/ReadableArray;->getInt(I)I

    move-result v4

    invoke-static {v1, v4}, Lcom/facebook/react/animated/NativeAnimatedModule;->access$decrementInFlightAnimationsForViewTag(Lcom/facebook/react/animated/NativeAnimatedModule;I)V

    add-int/lit8 v5, v2, 0x3

    invoke-interface {v0, v3}, Lcom/facebook/react/bridge/ReadableArray;->getString(I)Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_2

    add-int/lit8 v2, v2, 0x4

    invoke-interface {v0, v5}, Lcom/facebook/react/bridge/ReadableArray;->getInt(I)I

    move-result v5

    invoke-virtual {p1, v4, v5, v3}, LL41;->l(IILjava/lang/String;)V

    goto :goto_0

    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1, v6}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :pswitch_2
    add-int/lit8 v3, v2, 0x2

    invoke-interface {v0, v4}, Lcom/facebook/react/bridge/ReadableArray;->getInt(I)I

    move-result v4

    add-int/lit8 v5, v2, 0x3

    invoke-interface {v0, v3}, Lcom/facebook/react/bridge/ReadableArray;->getString(I)Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_4

    add-int/lit8 v2, v2, 0x4

    invoke-interface {v0, v5}, Lcom/facebook/react/bridge/ReadableArray;->getMap(I)Lcom/facebook/react/bridge/ReadableMap;

    move-result-object v5

    if-eqz v5, :cond_3

    invoke-virtual {p1, v4, v3, v5}, LL41;->a(ILjava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    goto :goto_0

    :cond_3
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1, v6}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1, v6}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :pswitch_3
    add-int/lit8 v2, v2, 0x2

    invoke-interface {v0, v4}, Lcom/facebook/react/bridge/ReadableArray;->getInt(I)I

    move-result v3

    iget-object v4, p1, LL41;->b:Landroid/util/SparseArray;

    invoke-virtual {v4, v3}, Landroid/util/SparseArray;->remove(I)V

    iget-object v4, p1, LL41;->d:Landroid/util/SparseArray;

    invoke-virtual {v4, v3}, Landroid/util/SparseArray;->remove(I)V

    goto/16 :goto_0

    :pswitch_4
    add-int/lit8 v2, v2, 0x2

    invoke-interface {v0, v4}, Lcom/facebook/react/bridge/ReadableArray;->getInt(I)I

    move-result v3

    invoke-virtual {p1, v3}, LL41;->m(I)V

    goto/16 :goto_0

    :pswitch_5
    add-int/lit8 v3, v2, 0x2

    invoke-interface {v0, v4}, Lcom/facebook/react/bridge/ReadableArray;->getInt(I)I

    move-result v4

    add-int/lit8 v2, v2, 0x3

    invoke-interface {v0, v3}, Lcom/facebook/react/bridge/ReadableArray;->getInt(I)I

    move-result v3

    invoke-static {v1, v3}, Lcom/facebook/react/animated/NativeAnimatedModule;->access$decrementInFlightAnimationsForViewTag(Lcom/facebook/react/animated/NativeAnimatedModule;I)V

    invoke-virtual {p1, v4, v3}, LL41;->e(II)V

    goto/16 :goto_0

    :pswitch_6
    add-int/lit8 v3, v2, 0x2

    invoke-interface {v0, v4}, Lcom/facebook/react/bridge/ReadableArray;->getInt(I)I

    move-result v4

    add-int/lit8 v2, v2, 0x3

    invoke-interface {v0, v3}, Lcom/facebook/react/bridge/ReadableArray;->getInt(I)I

    move-result v3

    invoke-virtual {p1, v4, v3}, LL41;->b(II)V

    goto/16 :goto_0

    :pswitch_7
    add-int/lit8 v2, v2, 0x2

    invoke-interface {v0, v4}, Lcom/facebook/react/bridge/ReadableArray;->getInt(I)I

    move-result v3

    invoke-virtual {p1, v3}, LL41;->g(I)V

    goto/16 :goto_0

    :pswitch_8
    add-int/lit8 v2, v2, 0x2

    invoke-interface {v0, v4}, Lcom/facebook/react/bridge/ReadableArray;->getInt(I)I

    move-result v3

    invoke-virtual {p1, v3}, LL41;->h(I)V

    goto/16 :goto_0

    :pswitch_9
    add-int/lit8 v3, v2, 0x2

    invoke-interface {v0, v4}, Lcom/facebook/react/bridge/ReadableArray;->getInt(I)I

    move-result v4

    add-int/lit8 v2, v2, 0x3

    invoke-interface {v0, v3}, Lcom/facebook/react/bridge/ReadableArray;->getDouble(I)D

    move-result-wide v5

    invoke-virtual {p1, v4, v5, v6}, LL41;->o(ID)V

    goto/16 :goto_0

    :pswitch_a
    add-int/lit8 v3, v2, 0x2

    invoke-interface {v0, v4}, Lcom/facebook/react/bridge/ReadableArray;->getInt(I)I

    move-result v4

    add-int/lit8 v2, v2, 0x3

    invoke-interface {v0, v3}, Lcom/facebook/react/bridge/ReadableArray;->getDouble(I)D

    move-result-wide v5

    invoke-virtual {p1, v4, v5, v6}, LL41;->p(ID)V

    goto/16 :goto_0

    :pswitch_b
    add-int/lit8 v2, v2, 0x2

    invoke-interface {v0, v4}, Lcom/facebook/react/bridge/ReadableArray;->getInt(I)I

    move-result v3

    invoke-virtual {p1, v3}, LL41;->s(I)V

    goto/16 :goto_0

    :pswitch_c
    add-int/lit8 v3, v2, 0x2

    invoke-interface {v0, v4}, Lcom/facebook/react/bridge/ReadableArray;->getInt(I)I

    move-result v4

    add-int/lit8 v7, v2, 0x3

    invoke-interface {v0, v3}, Lcom/facebook/react/bridge/ReadableArray;->getInt(I)I

    move-result v3

    add-int/lit8 v2, v2, 0x4

    invoke-interface {v0, v7}, Lcom/facebook/react/bridge/ReadableArray;->getMap(I)Lcom/facebook/react/bridge/ReadableMap;

    move-result-object v7

    if-eqz v7, :cond_5

    invoke-virtual {p1, v4, v7, v5, v3}, LL41;->q(ILcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Callback;I)V

    goto/16 :goto_0

    :cond_5
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1, v6}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :pswitch_d
    add-int/lit8 v3, v2, 0x2

    invoke-interface {v0, v4}, Lcom/facebook/react/bridge/ReadableArray;->getInt(I)I

    move-result v4

    add-int/lit8 v2, v2, 0x3

    invoke-interface {v0, v3}, Lcom/facebook/react/bridge/ReadableArray;->getInt(I)I

    move-result v3

    invoke-virtual {p1, v4, v3}, LL41;->f(II)V

    goto/16 :goto_0

    :pswitch_e
    add-int/lit8 v3, v2, 0x2

    invoke-interface {v0, v4}, Lcom/facebook/react/bridge/ReadableArray;->getInt(I)I

    move-result v4

    add-int/lit8 v2, v2, 0x3

    invoke-interface {v0, v3}, Lcom/facebook/react/bridge/ReadableArray;->getInt(I)I

    move-result v3

    invoke-virtual {p1, v4, v3}, LL41;->c(II)V

    goto/16 :goto_0

    :pswitch_f
    add-int/lit8 v2, v2, 0x2

    invoke-interface {v0, v4}, Lcom/facebook/react/bridge/ReadableArray;->getInt(I)I

    move-result v3

    invoke-virtual {p1, v3}, LL41;->u(I)V

    goto/16 :goto_0

    :pswitch_10
    add-int/lit8 v2, v2, 0x2

    invoke-interface {v0, v4}, Lcom/facebook/react/bridge/ReadableArray;->getInt(I)I

    move-result v3

    new-instance v4, Lw41;

    const/4 v5, 0x1

    invoke-direct {v4, v1, v3, v5}, Lw41;-><init>(Lcom/facebook/react/animated/NativeAnimatedModule;II)V

    invoke-virtual {p1, v3, v4}, LL41;->r(ILw41;)V

    goto/16 :goto_0

    :pswitch_11
    add-int/lit8 v2, v2, 0x2

    invoke-interface {v0, v4}, Lcom/facebook/react/bridge/ReadableArray;->getInt(I)I

    move-result v3

    invoke-virtual {p1, v3, v5}, LL41;->j(ILcom/facebook/react/bridge/Callback;)V

    goto/16 :goto_0

    :pswitch_12
    add-int/lit8 v3, v2, 0x2

    invoke-interface {v0, v4}, Lcom/facebook/react/bridge/ReadableArray;->getInt(I)I

    move-result v4

    add-int/lit8 v2, v2, 0x3

    invoke-interface {v0, v3}, Lcom/facebook/react/bridge/ReadableArray;->getMap(I)Lcom/facebook/react/bridge/ReadableMap;

    move-result-object v3

    if-eqz v3, :cond_6

    invoke-virtual {p1, v4, v3}, LL41;->v(ILcom/facebook/react/bridge/ReadableMap;)V

    goto/16 :goto_0

    :cond_6
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1, v6}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :pswitch_13
    add-int/lit8 v3, v2, 0x2

    invoke-interface {v0, v4}, Lcom/facebook/react/bridge/ReadableArray;->getInt(I)I

    move-result v4

    add-int/lit8 v2, v2, 0x3

    invoke-interface {v0, v3}, Lcom/facebook/react/bridge/ReadableArray;->getMap(I)Lcom/facebook/react/bridge/ReadableMap;

    move-result-object v3

    if-eqz v3, :cond_7

    invoke-virtual {p1, v4, v3}, LL41;->d(ILcom/facebook/react/bridge/ReadableMap;)V

    goto/16 :goto_0

    :cond_7
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1, v6}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_8
    return-void

    :pswitch_14
    const-string v0, "animatedNodesManager"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LC41;->d:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    iget-object v1, p0, LC41;->e:Ljava/lang/Object;

    check-cast v1, Lcom/facebook/react/bridge/ReadableMap;

    iget v2, p0, LC41;->c:I

    invoke-virtual {p1, v2, v0, v1}, LL41;->a(ILjava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_14
    .end packed-switch

    :pswitch_data_1
    .packed-switch 0x0
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method
