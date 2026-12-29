.class public final LL41;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lg20;


# instance fields
.field public final a:Lcom/facebook/react/bridge/ReactApplicationContext;

.field public final b:Landroid/util/SparseArray;

.field public final c:Landroid/util/SparseArray;

.field public final d:Landroid/util/SparseArray;

.field public final e:Ljava/util/ArrayList;

.field public f:I

.field public final g:Ljava/util/LinkedList;

.field public h:Z

.field public i:Z

.field public j:Z


# direct methods
.method public constructor <init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LL41;->a:Lcom/facebook/react/bridge/ReactApplicationContext;

    new-instance p1, Landroid/util/SparseArray;

    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    iput-object p1, p0, LL41;->b:Landroid/util/SparseArray;

    new-instance p1, Landroid/util/SparseArray;

    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    iput-object p1, p0, LL41;->c:Landroid/util/SparseArray;

    new-instance p1, Landroid/util/SparseArray;

    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    iput-object p1, p0, LL41;->d:Landroid/util/SparseArray;

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, LL41;->e:Ljava/util/ArrayList;

    new-instance p1, Ljava/util/LinkedList;

    invoke-direct {p1}, Ljava/util/LinkedList;-><init>()V

    iput-object p1, p0, LL41;->g:Ljava/util/LinkedList;

    return-void
.end method


# virtual methods
.method public final a(ILjava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 8

    const-string v0, "animatedValueTag"

    invoke-interface {p3, v0}, Lcom/facebook/react/bridge/ReadableMap;->getInt(Ljava/lang/String;)I

    move-result v0

    iget-object v1, p0, LL41;->b:Landroid/util/SparseArray;

    invoke-virtual {v1, v0}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LDc;

    if-eqz v1, :cond_6

    instance-of v0, v1, Lwl2;

    if-eqz v0, :cond_5

    const-string v0, "nativeEventPath"

    invoke-interface {p3, v0}, Lcom/facebook/react/bridge/ReadableMap;->getArray(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableArray;

    move-result-object v0

    const-string v2, "Required value was null."

    if-eqz v0, :cond_4

    new-instance v3, Ljava/util/ArrayList;

    invoke-interface {v0}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    move-result v4

    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v0}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    move-result v4

    const/4 v5, 0x0

    move v6, v5

    :goto_0
    if-ge v6, v4, :cond_1

    invoke-interface {v0, v6}, Lcom/facebook/react/bridge/ReadableArray;->getString(I)Ljava/lang/String;

    move-result-object v7

    if-eqz v7, :cond_0

    invoke-virtual {v3, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v6, v6, 0x1

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    const-string v0, "on"

    invoke-static {p2, v0, v5}, LE12;->v0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v0

    if-eqz v0, :cond_2

    const/4 v0, 0x2

    invoke-virtual {p2, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p2

    const-string v0, "substring(...)"

    invoke-static {p2, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "top"

    invoke-virtual {v0, p2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    :cond_2
    new-instance v0, Lcom/facebook/react/animated/EventAnimationDriver;

    check-cast v1, Lwl2;

    invoke-direct {v0, p2, p1, v3, v1}, Lcom/facebook/react/animated/EventAnimationDriver;-><init>(Ljava/lang/String;ILjava/util/List;Lwl2;)V

    iget-object v1, p0, LL41;->e:Ljava/util/ArrayList;

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    const-string v0, "topScroll"

    invoke-static {p2, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_3

    const-string p2, "topScrollEnded"

    invoke-virtual {p0, p1, p2, p3}, LL41;->a(ILjava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    :cond_3
    return-void

    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_5
    new-instance p3, Lcom/facebook/react/bridge/JSApplicationIllegalArgumentException;

    const-class v0, Lwl2;

    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "addAnimatedEventToView: Animated node on view ["

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p1, "] connected to event handler ("

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, ") should be of type "

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p3, p1}, Lcom/facebook/react/bridge/JSApplicationIllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p3

    :cond_6
    new-instance p1, Lcom/facebook/react/bridge/JSApplicationIllegalArgumentException;

    const-string p2, "addAnimatedEventToView: Animated node with tag ["

    const-string p3, "] does not exist"

    invoke-static {v0, p2, p3}, LGD0;->h(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Lcom/facebook/react/bridge/JSApplicationIllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final b(II)V
    .locals 5

    iget-object v0, p0, LL41;->b:Landroid/util/SparseArray;

    invoke-virtual {v0, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LDc;

    if-eqz v0, :cond_3

    instance-of v1, v0, LJt1;

    if-eqz v1, :cond_2

    iget-object v1, p0, LL41;->a:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-static {v1, p2}, LLV1;->I(Lcom/facebook/react/bridge/ReactContext;I)Lcom/facebook/react/bridge/UIManager;

    move-result-object v1

    if-nez v1, :cond_0

    new-instance p1, Lcom/facebook/react/bridge/ReactNoCrashSoftException;

    const-string v0, "connectAnimatedNodeToView: Animated node could not be connected to UIManager - uiManager disappeared for tag: "

    invoke-static {p2, v0}, LMm1;->l(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Lcom/facebook/react/bridge/ReactNoCrashSoftException;-><init>(Ljava/lang/String;)V

    const-string p2, "NativeAnimatedNodesManager"

    invoke-static {p2, p1}, Lcom/facebook/react/bridge/ReactSoftExceptionLogger;->logSoftException(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void

    :cond_0
    move-object v2, v0

    check-cast v2, LJt1;

    iget v3, v2, LJt1;->f:I

    const/4 v4, -0x1

    if-ne v3, v4, :cond_1

    iput p2, v2, LJt1;->f:I

    iput-object v1, v2, LJt1;->i:Lcom/facebook/react/bridge/UIManager;

    iget-object p2, p0, LL41;->d:Landroid/util/SparseArray;

    invoke-virtual {p2, p1, v0}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    return-void

    :cond_1
    new-instance p1, Lcom/facebook/react/bridge/JSApplicationIllegalArgumentException;

    iget p2, v2, LDc;->d:I

    iget v0, v2, LJt1;->f:I

    const-string v1, "Animated node "

    const-string v2, " is already attached to a view: "

    invoke-static {p2, v1, v0, v2}, LGD0;->f(ILjava/lang/String;ILjava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Lcom/facebook/react/bridge/JSApplicationIllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    new-instance p1, Lcom/facebook/react/bridge/JSApplicationIllegalArgumentException;

    const-class v0, LJt1;

    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v0

    const-string v1, "connectAnimatedNodeToView: Animated node connected to view ["

    const-string v2, "] should be of type "

    invoke-static {p2, v1, v2, v0}, LxM;->c(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Lcom/facebook/react/bridge/JSApplicationIllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_3
    new-instance p2, Lcom/facebook/react/bridge/JSApplicationIllegalArgumentException;

    const-string v0, "connectAnimatedNodeToView: Animated node with tag ["

    const-string v1, "] does not exist"

    invoke-static {p1, v0, v1}, LGD0;->h(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Lcom/facebook/react/bridge/JSApplicationIllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2
.end method

.method public final c(II)V
    .locals 3

    iget-object v0, p0, LL41;->b:Landroid/util/SparseArray;

    invoke-virtual {v0, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LDc;

    const-string v2, "] does not exist"

    if-eqz v1, :cond_2

    invoke-virtual {v0, p2}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LDc;

    if-eqz p1, :cond_1

    iget-object v0, v1, LDc;->a:Ljava/util/ArrayList;

    if-nez v0, :cond_0

    new-instance v0, Ljava/util/ArrayList;

    const/4 v2, 0x1

    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(I)V

    iput-object v0, v1, LDc;->a:Ljava/util/ArrayList;

    :cond_0
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {p1, v1}, LDc;->a(LDc;)V

    iget-object v0, p0, LL41;->d:Landroid/util/SparseArray;

    invoke-virtual {v0, p2, p1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    return-void

    :cond_1
    new-instance p1, Lcom/facebook/react/bridge/JSApplicationIllegalArgumentException;

    const-string v0, "connectAnimatedNodes: Animated node with tag (child) ["

    invoke-static {p2, v0, v2}, LGD0;->h(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Lcom/facebook/react/bridge/JSApplicationIllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    new-instance p2, Lcom/facebook/react/bridge/JSApplicationIllegalArgumentException;

    const-string v0, "connectAnimatedNodes: Animated node with tag (parent) ["

    invoke-static {p1, v0, v2}, LGD0;->h(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Lcom/facebook/react/bridge/JSApplicationIllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2
.end method

.method public final d(ILcom/facebook/react/bridge/ReadableMap;)V
    .locals 3

    iget-object v0, p0, LL41;->b:Landroid/util/SparseArray;

    invoke-virtual {v0, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v1

    if-nez v1, :cond_1

    const-string v1, "type"

    invoke-interface {p2, v1}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v2

    sparse-switch v2, :sswitch_data_0

    goto/16 :goto_1

    :sswitch_0
    const-string v2, "diffclamp"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    new-instance v1, LGT;

    invoke-direct {v1, p2, p0}, LGT;-><init>(Lcom/facebook/react/bridge/ReadableMap;LL41;)V

    goto/16 :goto_0

    :sswitch_1
    const-string v2, "tracking"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    new-instance v1, Lkd2;

    invoke-direct {v1, p2, p0}, Lkd2;-><init>(Lcom/facebook/react/bridge/ReadableMap;LL41;)V

    goto/16 :goto_0

    :sswitch_2
    const-string v2, "modulus"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    new-instance v1, LI11;

    invoke-direct {v1, p2, p0}, LI11;-><init>(Lcom/facebook/react/bridge/ReadableMap;LL41;)V

    goto/16 :goto_0

    :sswitch_3
    const-string v2, "transform"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    new-instance v1, LAd2;

    invoke-direct {v1, p2, p0}, LAd2;-><init>(Lcom/facebook/react/bridge/ReadableMap;LL41;)V

    goto/16 :goto_0

    :sswitch_4
    const-string v2, "multiplication"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    new-instance v1, Ll6;

    const/4 v2, 0x2

    invoke-direct {v1, p2, p0, v2}, Ll6;-><init>(Lcom/facebook/react/bridge/ReadableMap;LL41;I)V

    goto/16 :goto_0

    :sswitch_5
    const-string v2, "interpolation"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    new-instance v1, LCy0;

    invoke-direct {v1, p2}, LCy0;-><init>(Lcom/facebook/react/bridge/ReadableMap;)V

    goto/16 :goto_0

    :sswitch_6
    const-string v2, "division"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    new-instance v1, Ll6;

    const/4 v2, 0x1

    invoke-direct {v1, p2, p0, v2}, Ll6;-><init>(Lcom/facebook/react/bridge/ReadableMap;LL41;I)V

    goto :goto_0

    :sswitch_7
    const-string v2, "value"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    new-instance v1, Lwl2;

    invoke-direct {v1, p2}, Lwl2;-><init>(Lcom/facebook/react/bridge/ReadableMap;)V

    goto :goto_0

    :sswitch_8
    const-string v2, "style"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    new-instance v1, LJ12;

    invoke-direct {v1, p2, p0}, LJ12;-><init>(Lcom/facebook/react/bridge/ReadableMap;LL41;)V

    goto :goto_0

    :sswitch_9
    const-string v2, "props"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    new-instance v1, LJt1;

    invoke-direct {v1, p2, p0}, LJt1;-><init>(Lcom/facebook/react/bridge/ReadableMap;LL41;)V

    goto :goto_0

    :sswitch_a
    const-string v2, "color"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    new-instance v1, LAz;

    iget-object v2, p0, LL41;->a:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-direct {v1, p2, p0, v2}, LAz;-><init>(Lcom/facebook/react/bridge/ReadableMap;LL41;Lcom/facebook/react/bridge/ReactApplicationContext;)V

    goto :goto_0

    :sswitch_b
    const-string v2, "object"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    new-instance v1, LOc1;

    invoke-direct {v1, p2, p0}, LOc1;-><init>(Lcom/facebook/react/bridge/ReadableMap;LL41;)V

    goto :goto_0

    :sswitch_c
    const-string v2, "addition"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    new-instance v1, Ll6;

    const/4 v2, 0x0

    invoke-direct {v1, p2, p0, v2}, Ll6;-><init>(Lcom/facebook/react/bridge/ReadableMap;LL41;I)V

    goto :goto_0

    :sswitch_d
    const-string v2, "subtraction"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    new-instance v1, Ll6;

    const/4 v2, 0x3

    invoke-direct {v1, p2, p0, v2}, Ll6;-><init>(Lcom/facebook/react/bridge/ReadableMap;LL41;I)V

    :goto_0
    iput p1, v1, LDc;->d:I

    invoke-virtual {v0, p1, v1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    iget-object p2, p0, LL41;->d:Landroid/util/SparseArray;

    invoke-virtual {p2, p1, v1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    return-void

    :cond_0
    :goto_1
    new-instance p1, Lcom/facebook/react/bridge/JSApplicationIllegalArgumentException;

    const-string p2, "Unsupported node type: "

    invoke-static {p2, v1}, Lvk;->m(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Lcom/facebook/react/bridge/JSApplicationIllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    new-instance p2, Lcom/facebook/react/bridge/JSApplicationIllegalArgumentException;

    const-string v0, "createAnimatedNode: Animated node ["

    const-string v1, "] already exists"

    invoke-static {p1, v0, v1}, LGD0;->h(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Lcom/facebook/react/bridge/JSApplicationIllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2

    nop

    :sswitch_data_0
    .sparse-switch
        -0x69c24b8c -> :sswitch_d
        -0x491c4504 -> :sswitch_c
        -0x3cff5cc1 -> :sswitch_b
        0x5a72f63 -> :sswitch_a
        0x65fc970 -> :sswitch_9
        0x68b1db1 -> :sswitch_8
        0x6ac9171 -> :sswitch_7
        0x15bd30ad -> :sswitch_6
        0x2156b9a4 -> :sswitch_5
        0x27ddc786 -> :sswitch_4
        0x3ebe6b6c -> :sswitch_3
        0x49292977 -> :sswitch_2
        0x4bba1eb7 -> :sswitch_1
        0x4d8657d6 -> :sswitch_0
    .end sparse-switch
.end method

.method public final e(II)V
    .locals 3

    iget-object v0, p0, LL41;->b:Landroid/util/SparseArray;

    invoke-virtual {v0, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LDc;

    if-eqz v0, :cond_3

    instance-of p1, v0, LJt1;

    if-eqz p1, :cond_2

    check-cast v0, LJt1;

    iget p1, v0, LJt1;->f:I

    const/4 v1, -0x1

    if-eq p1, p2, :cond_1

    if-ne p1, v1, :cond_0

    goto :goto_0

    :cond_0
    new-instance p1, Lcom/facebook/react/bridge/JSApplicationIllegalArgumentException;

    iget v0, v0, LJt1;->f:I

    const-string v1, "Attempting to disconnect view that has not been connected with the given animated node: "

    const-string v2, " but is connected to view "

    invoke-static {p2, v1, v0, v2}, LGD0;->f(ILjava/lang/String;ILjava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Lcom/facebook/react/bridge/JSApplicationIllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    :goto_0
    iput v1, v0, LJt1;->f:I

    return-void

    :cond_2
    new-instance p1, Lcom/facebook/react/bridge/JSApplicationIllegalArgumentException;

    const-class v0, LJt1;

    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v0

    const-string v1, "disconnectAnimatedNodeFromView: Animated node connected to view ["

    const-string v2, "] should be of type "

    invoke-static {p2, v1, v2, v0}, LxM;->c(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Lcom/facebook/react/bridge/JSApplicationIllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_3
    new-instance p2, Lcom/facebook/react/bridge/JSApplicationIllegalArgumentException;

    const-string v0, "disconnectAnimatedNodeFromView: Animated node with tag ["

    const-string v1, "] does not exist"

    invoke-static {p1, v0, v1}, LGD0;->h(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Lcom/facebook/react/bridge/JSApplicationIllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2
.end method

.method public final f(II)V
    .locals 3

    iget-object v0, p0, LL41;->b:Landroid/util/SparseArray;

    invoke-virtual {v0, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LDc;

    const-string v2, "] does not exist"

    if-eqz v1, :cond_2

    invoke-virtual {v0, p2}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LDc;

    if-eqz p1, :cond_1

    iget-object v0, v1, LDc;->a:Ljava/util/ArrayList;

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p1, v1}, LDc;->b(LDc;)V

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    :goto_0
    iget-object v0, p0, LL41;->d:Landroid/util/SparseArray;

    invoke-virtual {v0, p2, p1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    return-void

    :cond_1
    new-instance p1, Lcom/facebook/react/bridge/JSApplicationIllegalArgumentException;

    const-string v0, "disconnectAnimatedNodes: Animated node with tag (child) ["

    invoke-static {p2, v0, v2}, LGD0;->h(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Lcom/facebook/react/bridge/JSApplicationIllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    new-instance p2, Lcom/facebook/react/bridge/JSApplicationIllegalArgumentException;

    const-string v0, "disconnectAnimatedNodes: Animated node with tag (parent) ["

    invoke-static {p1, v0, v2}, LGD0;->h(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Lcom/facebook/react/bridge/JSApplicationIllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2
.end method

.method public final g(I)V
    .locals 5

    iget-object v0, p0, LL41;->b:Landroid/util/SparseArray;

    invoke-virtual {v0, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LDc;

    if-eqz v0, :cond_0

    instance-of v1, v0, Lwl2;

    if-eqz v1, :cond_0

    check-cast v0, Lwl2;

    iget-wide v1, v0, Lwl2;->f:D

    iget-wide v3, v0, Lwl2;->e:D

    add-double/2addr v1, v3

    iput-wide v1, v0, Lwl2;->f:D

    const-wide/16 v1, 0x0

    iput-wide v1, v0, Lwl2;->e:D

    return-void

    :cond_0
    new-instance v0, Lcom/facebook/react/bridge/JSApplicationIllegalArgumentException;

    const-string v1, "extractAnimatedNodeOffset: Animated node ["

    const-string v2, "] does not exist, or is not a \'value\' node"

    invoke-static {p1, v1, v2}, LGD0;->h(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Lcom/facebook/react/bridge/JSApplicationIllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final h(I)V
    .locals 5

    iget-object v0, p0, LL41;->b:Landroid/util/SparseArray;

    invoke-virtual {v0, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LDc;

    if-eqz v0, :cond_0

    instance-of v1, v0, Lwl2;

    if-eqz v1, :cond_0

    check-cast v0, Lwl2;

    iget-wide v1, v0, Lwl2;->e:D

    iget-wide v3, v0, Lwl2;->f:D

    add-double/2addr v1, v3

    iput-wide v1, v0, Lwl2;->e:D

    const-wide/16 v1, 0x0

    iput-wide v1, v0, Lwl2;->f:D

    return-void

    :cond_0
    new-instance v0, Lcom/facebook/react/bridge/JSApplicationIllegalArgumentException;

    const-string v1, "flattenAnimatedNodeOffset: Animated node ["

    const-string v2, "] does not exist, or is not a \'value\' node"

    invoke-static {p1, v1, v2}, LGD0;->h(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Lcom/facebook/react/bridge/JSApplicationIllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final i(I)LDc;
    .locals 1

    iget-object v0, p0, LL41;->b:Landroid/util/SparseArray;

    invoke-virtual {v0, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LDc;

    return-object p1
.end method

.method public final j(ILcom/facebook/react/bridge/Callback;)V
    .locals 5

    iget-object v0, p0, LL41;->b:Landroid/util/SparseArray;

    invoke-virtual {v0, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LDc;

    if-eqz v0, :cond_2

    instance-of v1, v0, Lwl2;

    if-eqz v1, :cond_2

    check-cast v0, Lwl2;

    invoke-virtual {v0}, Lwl2;->f()D

    move-result-wide v0

    if-eqz p2, :cond_0

    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object p1

    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object p1

    invoke-interface {p2, p1}, Lcom/facebook/react/bridge/Callback;->invoke([Ljava/lang/Object;)V

    return-void

    :cond_0
    iget-object p2, p0, LL41;->a:Lcom/facebook/react/bridge/ReactApplicationContext;

    if-nez p2, :cond_1

    return-void

    :cond_1
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v2

    const-string v3, "createMap(...)"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v3, Lcom/facebook/react/bridge/ReadableMapBuilder;

    invoke-direct {v3, v2}, Lcom/facebook/react/bridge/ReadableMapBuilder;-><init>(Lcom/facebook/react/bridge/WritableMap;)V

    const-string v4, "tag"

    invoke-virtual {v3, v4, p1}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;I)V

    const-string p1, "value"

    invoke-virtual {v3, p1, v0, v1}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;D)V

    const-string p1, "onNativeAnimatedModuleGetValue"

    invoke-virtual {p2, p1, v2}, Lcom/facebook/react/bridge/ReactContext;->emitDeviceEvent(Ljava/lang/String;Ljava/lang/Object;)V

    return-void

    :cond_2
    new-instance p2, Lcom/facebook/react/bridge/JSApplicationIllegalArgumentException;

    const-string v0, "getValue: Animated node with tag ["

    const-string v1, "] does not exist or is not a \'value\' node"

    invoke-static {p1, v0, v1}, LGD0;->h(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Lcom/facebook/react/bridge/JSApplicationIllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2
.end method

.method public final k(Ld20;)V
    .locals 7

    iget-object v0, p0, LL41;->e:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_0

    goto :goto_1

    :cond_0
    invoke-virtual {p1}, Ld20;->getEventAnimationDriverMatchSpec()Lb20;

    move-result-object v1

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    const/4 v2, 0x0

    :cond_1
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    iget-object v4, p0, LL41;->g:Ljava/util/LinkedList;

    if-eqz v3, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/facebook/react/animated/EventAnimationDriver;

    if-eqz v1, :cond_1

    iget v5, v3, Lcom/facebook/react/animated/EventAnimationDriver;->viewTag:I

    iget-object v6, v3, Lcom/facebook/react/animated/EventAnimationDriver;->eventName:Ljava/lang/String;

    invoke-interface {v1, v5, v6}, Lb20;->a(ILjava/lang/String;)Z

    move-result v5

    if-eqz v5, :cond_1

    iget-object v2, v3, Lcom/facebook/react/animated/EventAnimationDriver;->valueNode:Lwl2;

    invoke-virtual {p0, v2}, LL41;->t(LDc;)V

    invoke-virtual {p1, v3}, Ld20;->dispatchModern(Lcom/facebook/react/uimanager/events/RCTModernEventEmitter;)V

    iget-object v2, v3, Lcom/facebook/react/animated/EventAnimationDriver;->valueNode:Lwl2;

    invoke-virtual {v4, v2}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    const/4 v2, 0x1

    goto :goto_0

    :cond_2
    if-eqz v2, :cond_3

    invoke-virtual {p0, v4}, LL41;->w(Ljava/util/LinkedList;)V

    invoke-virtual {v4}, Ljava/util/LinkedList;->clear()V

    :cond_3
    :goto_1
    return-void
.end method

.method public final l(IILjava/lang/String;)V
    .locals 5

    const/4 v0, 0x0

    const-string v1, "on"

    invoke-static {p3, v1, v0}, LE12;->v0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x2

    invoke-virtual {p3, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p3

    const-string v0, "substring(...)"

    invoke-static {p3, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "top"

    invoke-virtual {v0, p3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p3

    :cond_0
    iget-object v0, p0, LL41;->e:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, Lcom/facebook/react/animated/EventAnimationDriver;

    iget-object v4, v3, Lcom/facebook/react/animated/EventAnimationDriver;->eventName:Ljava/lang/String;

    invoke-static {p3, v4}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_1

    iget v4, v3, Lcom/facebook/react/animated/EventAnimationDriver;->viewTag:I

    if-ne p1, v4, :cond_1

    iget-object v3, v3, Lcom/facebook/react/animated/EventAnimationDriver;->valueNode:Lwl2;

    iget v3, v3, LDc;->d:I

    if-ne p2, v3, :cond_1

    goto :goto_0

    :cond_2
    const/4 v2, 0x0

    :goto_0
    check-cast v2, Lcom/facebook/react/animated/EventAnimationDriver;

    if-eqz v2, :cond_3

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    :cond_3
    const-string v0, "topScroll"

    invoke-static {p3, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p3

    if-eqz p3, :cond_4

    const-string p3, "topScrollEnded"

    invoke-virtual {p0, p1, p2, p3}, LL41;->l(IILjava/lang/String;)V

    :cond_4
    return-void
.end method

.method public final m(I)V
    .locals 3

    iget-object v0, p0, LL41;->b:Landroid/util/SparseArray;

    invoke-virtual {v0, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LDc;

    if-nez p1, :cond_0

    goto :goto_1

    :cond_0
    instance-of v0, p1, LJt1;

    if-eqz v0, :cond_5

    check-cast p1, LJt1;

    iget-object v0, p1, LJt1;->h:Lcom/facebook/react/bridge/JavaOnlyMap;

    iget v1, p1, LJt1;->f:I

    const/4 v2, -0x1

    if-ne v1, v2, :cond_1

    goto :goto_1

    :cond_1
    invoke-static {v1}, Lbp2;->a(I)I

    move-result v1

    const/4 v2, 0x2

    if-ne v1, v2, :cond_2

    goto :goto_1

    :cond_2
    invoke-virtual {v0}, Lcom/facebook/react/bridge/JavaOnlyMap;->keySetIterator()Lcom/facebook/react/bridge/ReadableMapKeySetIterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Lcom/facebook/react/bridge/ReadableMapKeySetIterator;->hasNextKey()Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-interface {v1}, Lcom/facebook/react/bridge/ReadableMapKeySetIterator;->nextKey()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Lcom/facebook/react/bridge/JavaOnlyMap;->putNull(Ljava/lang/String;)V

    goto :goto_0

    :cond_3
    iget-object v1, p1, LJt1;->i:Lcom/facebook/react/bridge/UIManager;

    if-eqz v1, :cond_4

    iget p1, p1, LJt1;->f:I

    invoke-interface {v1, p1, v0}, Lcom/facebook/react/bridge/UIManager;->synchronouslyUpdateViewOnUIThread(ILcom/facebook/react/bridge/ReadableMap;)V

    :cond_4
    :goto_1
    return-void

    :cond_5
    new-instance p1, Lcom/facebook/react/bridge/JSApplicationIllegalArgumentException;

    const-class v0, LJt1;

    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v0

    const-string v1, "Animated node connected to view [?] should be of type "

    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Lcom/facebook/react/bridge/JSApplicationIllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final n(J)V
    .locals 11

    invoke-static {}, Lcom/facebook/react/bridge/UiThreadUtil;->assertOnUiThread()V

    iget-object v0, p0, LL41;->d:Landroid/util/SparseArray;

    invoke-virtual {v0}, Landroid/util/SparseArray;->size()I

    move-result v1

    const/4 v2, 0x0

    move v3, v2

    :goto_0
    iget-object v4, p0, LL41;->g:Ljava/util/LinkedList;

    if-ge v3, v1, :cond_0

    invoke-virtual {v0, v3}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LDc;

    invoke-static {v5}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v4, v5}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Landroid/util/SparseArray;->clear()V

    iget-object v0, p0, LL41;->c:Landroid/util/SparseArray;

    invoke-virtual {v0}, Landroid/util/SparseArray;->size()I

    move-result v1

    move v3, v2

    :goto_1
    const/4 v5, 0x1

    if-ge v2, v1, :cond_3

    invoke-virtual {v0, v2}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LWc;

    invoke-virtual {v6, p1, p2}, LWc;->b(J)V

    iget-object v7, v6, LWc;->b:Lwl2;

    if-eqz v7, :cond_1

    invoke-virtual {v4, v7}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    :cond_1
    iget-boolean v6, v6, LWc;->a:Z

    if-eqz v6, :cond_2

    move v3, v5

    :cond_2
    add-int/lit8 v2, v2, 0x1

    goto :goto_1

    :cond_3
    invoke-virtual {p0, v4}, LL41;->w(Ljava/util/LinkedList;)V

    invoke-virtual {v4}, Ljava/util/LinkedList;->clear()V

    if-eqz v3, :cond_a

    invoke-virtual {v0}, Landroid/util/SparseArray;->size()I

    move-result p1

    sub-int/2addr p1, v5

    const/4 p2, 0x0

    :goto_2
    const/4 v1, -0x1

    if-ge v1, p1, :cond_9

    invoke-virtual {v0, p1}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LWc;

    iget-boolean v2, v1, LWc;->a:Z

    if-eqz v2, :cond_8

    iget-object v2, v1, LWc;->b:Lwl2;

    if-eqz v2, :cond_7

    iget-object v3, v1, LWc;->c:Lcom/facebook/react/bridge/Callback;

    const-string v4, "offset"

    const-string v6, "value"

    const-string v7, "finished"

    const-string v8, "createMap(...)"

    if-eqz v3, :cond_4

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v3

    invoke-static {v3, v8}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v8, Lcom/facebook/react/bridge/ReadableMapBuilder;

    invoke-direct {v8, v3}, Lcom/facebook/react/bridge/ReadableMapBuilder;-><init>(Lcom/facebook/react/bridge/WritableMap;)V

    invoke-virtual {v8, v7, v5}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;Z)V

    iget-wide v9, v2, Lwl2;->e:D

    invoke-virtual {v8, v6, v9, v10}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;D)V

    iget-wide v6, v2, Lwl2;->f:D

    invoke-virtual {v8, v4, v6, v7}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;D)V

    iget-object v1, v1, LWc;->c:Lcom/facebook/react/bridge/Callback;

    if-eqz v1, :cond_6

    filled-new-array {v3}, [Ljava/lang/Object;

    move-result-object v2

    invoke-interface {v1, v2}, Lcom/facebook/react/bridge/Callback;->invoke([Ljava/lang/Object;)V

    goto :goto_3

    :cond_4
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v3

    invoke-static {v3, v8}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v8, Lcom/facebook/react/bridge/ReadableMapBuilder;

    invoke-direct {v8, v3}, Lcom/facebook/react/bridge/ReadableMapBuilder;-><init>(Lcom/facebook/react/bridge/WritableMap;)V

    const-string v9, "animationId"

    iget v1, v1, LWc;->d:I

    invoke-virtual {v8, v9, v1}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;I)V

    invoke-virtual {v8, v7, v5}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;Z)V

    iget-wide v9, v2, Lwl2;->e:D

    invoke-virtual {v8, v6, v9, v10}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;D)V

    iget-wide v1, v2, Lwl2;->f:D

    invoke-virtual {v8, v4, v1, v2}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;D)V

    if-nez p2, :cond_5

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createArray()Lcom/facebook/react/bridge/WritableArray;

    move-result-object p2

    const-string v1, "createArray(...)"

    invoke-static {p2, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    :cond_5
    invoke-interface {p2, v3}, Lcom/facebook/react/bridge/WritableArray;->pushMap(Lcom/facebook/react/bridge/ReadableMap;)V

    :cond_6
    :goto_3
    invoke-virtual {v0, p1}, Landroid/util/SparseArray;->removeAt(I)V

    goto :goto_4

    :cond_7
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "Required value was null."

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_8
    :goto_4
    add-int/lit8 p1, p1, -0x1

    goto :goto_2

    :cond_9
    if-eqz p2, :cond_a

    const-string p1, "onNativeAnimatedModuleAnimationFinished"

    iget-object v0, p0, LL41;->a:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-virtual {v0, p1, p2}, Lcom/facebook/react/bridge/ReactContext;->emitDeviceEvent(Ljava/lang/String;Ljava/lang/Object;)V

    :cond_a
    return-void
.end method

.method public final o(ID)V
    .locals 2

    iget-object v0, p0, LL41;->b:Landroid/util/SparseArray;

    invoke-virtual {v0, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LDc;

    if-eqz v0, :cond_0

    instance-of v1, v0, Lwl2;

    if-eqz v1, :cond_0

    move-object v1, v0

    check-cast v1, Lwl2;

    iput-wide p2, v1, Lwl2;->f:D

    iget-object p2, p0, LL41;->d:Landroid/util/SparseArray;

    invoke-virtual {p2, p1, v0}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    return-void

    :cond_0
    new-instance p2, Lcom/facebook/react/bridge/JSApplicationIllegalArgumentException;

    const-string p3, "setAnimatedNodeOffset: Animated node ["

    const-string v0, "] does not exist, or is not a \'value\' node"

    invoke-static {p1, p3, v0}, LGD0;->h(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Lcom/facebook/react/bridge/JSApplicationIllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2
.end method

.method public final onEventDispatch(Ld20;)V
    .locals 2

    invoke-static {}, Lcom/facebook/react/bridge/UiThreadUtil;->isOnUiThread()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0, p1}, LL41;->k(Ld20;)V

    return-void

    :cond_0
    new-instance v0, Lc01;

    const/4 v1, 0x2

    invoke-direct {v0, v1, p0, p1}, Lc01;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-static {v0}, Lcom/facebook/react/bridge/UiThreadUtil;->runOnUiThread(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public final p(ID)V
    .locals 2

    iget-object v0, p0, LL41;->b:Landroid/util/SparseArray;

    invoke-virtual {v0, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LDc;

    if-eqz v0, :cond_0

    instance-of v1, v0, Lwl2;

    if-eqz v1, :cond_0

    invoke-virtual {p0, v0}, LL41;->t(LDc;)V

    move-object v1, v0

    check-cast v1, Lwl2;

    iput-wide p2, v1, Lwl2;->e:D

    iget-object p2, p0, LL41;->d:Landroid/util/SparseArray;

    invoke-virtual {p2, p1, v0}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    return-void

    :cond_0
    new-instance p2, Lcom/facebook/react/bridge/JSApplicationIllegalArgumentException;

    const-string p3, "setAnimatedNodeValue: Animated node ["

    const-string v0, "] does not exist, or is not a \'value\' node"

    invoke-static {p1, p3, v0}, LGD0;->h(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Lcom/facebook/react/bridge/JSApplicationIllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2
.end method

.method public final q(ILcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Callback;I)V
    .locals 8

    const-string v0, "animationConfig"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LL41;->b:Landroid/util/SparseArray;

    invoke-virtual {v0, p4}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LDc;

    const-string v1, "startAnimatingNode: Animated node ["

    if-eqz v0, :cond_5

    instance-of v2, v0, Lwl2;

    if-eqz v2, :cond_4

    iget-object v1, p0, LL41;->c:Landroid/util/SparseArray;

    invoke-virtual {v1, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LWc;

    if-eqz v2, :cond_0

    invoke-virtual {v2, p2}, LWc;->a(Lcom/facebook/react/bridge/ReadableMap;)V

    return-void

    :cond_0
    const-string v2, "type"

    invoke-interface {p2, v2}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_3

    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v3

    const v4, -0x4b7d7b5a

    const/4 v5, 0x1

    const-wide/16 v6, -0x1

    if-eq v3, v4, :cond_2

    const v4, -0x3562fdf3    # -5144838.5f

    if-eq v3, v4, :cond_1

    const v4, 0x5b097ba

    if-ne v3, v4, :cond_3

    const-string v3, "decay"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_3

    new-instance p4, LiM;

    invoke-direct {p4}, Ljava/lang/Object;-><init>()V

    iput-wide v6, p4, LiM;->g:J

    iput v5, p4, LiM;->j:I

    iput v5, p4, LiM;->k:I

    invoke-virtual {p4, p2}, LiM;->a(Lcom/facebook/react/bridge/ReadableMap;)V

    goto :goto_0

    :cond_1
    const-string v3, "spring"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_3

    new-instance p4, LIY1;

    invoke-direct {p4, p2}, LIY1;-><init>(Lcom/facebook/react/bridge/ReadableMap;)V

    goto :goto_0

    :cond_2
    const-string v3, "frames"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_3

    new-instance p4, LOd0;

    invoke-direct {p4}, Ljava/lang/Object;-><init>()V

    iput-wide v6, p4, LOd0;->e:J

    const/4 v2, 0x0

    new-array v2, v2, [D

    iput-object v2, p4, LOd0;->f:[D

    iput v5, p4, LOd0;->i:I

    iput v5, p4, LOd0;->j:I

    invoke-virtual {p4, p2}, LOd0;->a(Lcom/facebook/react/bridge/ReadableMap;)V

    :goto_0
    iput p1, p4, LWc;->d:I

    iput-object p3, p4, LWc;->c:Lcom/facebook/react/bridge/Callback;

    check-cast v0, Lwl2;

    iput-object v0, p4, LWc;->b:Lwl2;

    invoke-virtual {v1, p1, p4}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    return-void

    :cond_3
    new-instance p1, Lcom/facebook/react/bridge/JSApplicationIllegalArgumentException;

    const-string p2, "startAnimatingNode: Unsupported animation type ["

    const-string p3, "]: "

    invoke-static {p4, p2, p3, v2}, LxM;->c(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Lcom/facebook/react/bridge/JSApplicationIllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_4
    new-instance p1, Lcom/facebook/react/bridge/JSApplicationIllegalArgumentException;

    const-class p2, Lwl2;

    invoke-virtual {p2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object p2

    const-string p3, "] should be of type "

    invoke-static {p4, v1, p3, p2}, LxM;->c(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Lcom/facebook/react/bridge/JSApplicationIllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_5
    new-instance p1, Lcom/facebook/react/bridge/JSApplicationIllegalArgumentException;

    const-string p2, "] does not exist"

    invoke-static {p4, v1, p2}, LGD0;->h(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Lcom/facebook/react/bridge/JSApplicationIllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final r(ILw41;)V
    .locals 2

    iget-object v0, p0, LL41;->b:Landroid/util/SparseArray;

    invoke-virtual {v0, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LDc;

    if-eqz v0, :cond_0

    instance-of v1, v0, Lwl2;

    if-eqz v1, :cond_0

    check-cast v0, Lwl2;

    iput-object p2, v0, Lwl2;->g:Lw41;

    return-void

    :cond_0
    new-instance p2, Lcom/facebook/react/bridge/JSApplicationIllegalArgumentException;

    const-string v0, "startListeningToAnimatedNodeValue: Animated node ["

    const-string v1, "] does not exist, or is not a \'value\' node"

    invoke-static {p1, v0, v1}, LGD0;->h(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Lcom/facebook/react/bridge/JSApplicationIllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2
.end method

.method public final s(I)V
    .locals 13

    iget-object v0, p0, LL41;->c:Landroid/util/SparseArray;

    invoke-virtual {v0}, Landroid/util/SparseArray;->size()I

    move-result v1

    const/4 v2, 0x0

    move v3, v2

    :goto_0
    iget-object v4, p0, LL41;->a:Lcom/facebook/react/bridge/ReactApplicationContext;

    const/4 v5, 0x0

    if-ge v3, v1, :cond_8

    invoke-virtual {v0, v3}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LWc;

    iget v7, v6, LWc;->d:I

    if-ne v7, p1, :cond_7

    iget-object p1, v6, LWc;->c:Lcom/facebook/react/bridge/Callback;

    const-string v1, "offset"

    const-string v7, "value"

    const-string v8, "finished"

    const-string v9, "createMap(...)"

    const-string v10, "Required value was null."

    if-eqz p1, :cond_3

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    invoke-static {p1, v9}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v9, Lcom/facebook/react/bridge/ReadableMapBuilder;

    invoke-direct {v9, p1}, Lcom/facebook/react/bridge/ReadableMapBuilder;-><init>(Lcom/facebook/react/bridge/WritableMap;)V

    invoke-virtual {v9, v8, v2}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;Z)V

    iget-object v2, v6, LWc;->b:Lwl2;

    if-eqz v2, :cond_2

    iget-wide v11, v2, Lwl2;->e:D

    invoke-virtual {v9, v7, v11, v12}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;D)V

    iget-object v2, v6, LWc;->b:Lwl2;

    if-eqz v2, :cond_1

    iget-wide v7, v2, Lwl2;->f:D

    invoke-virtual {v9, v1, v7, v8}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;D)V

    iget-object v1, v6, LWc;->c:Lcom/facebook/react/bridge/Callback;

    if-eqz v1, :cond_0

    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object p1

    invoke-interface {v1, p1}, Lcom/facebook/react/bridge/Callback;->invoke([Ljava/lang/Object;)V

    goto :goto_1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1, v10}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1, v10}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1, v10}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_3
    if-eqz v4, :cond_6

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    invoke-static {p1, v9}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v5, Lcom/facebook/react/bridge/ReadableMapBuilder;

    invoke-direct {v5, p1}, Lcom/facebook/react/bridge/ReadableMapBuilder;-><init>(Lcom/facebook/react/bridge/WritableMap;)V

    const-string v9, "animationId"

    iget v11, v6, LWc;->d:I

    invoke-virtual {v5, v9, v11}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;I)V

    invoke-virtual {v5, v8, v2}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;Z)V

    iget-object v2, v6, LWc;->b:Lwl2;

    if-eqz v2, :cond_5

    iget-wide v8, v2, Lwl2;->e:D

    invoke-virtual {v5, v7, v8, v9}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;D)V

    iget-object v2, v6, LWc;->b:Lwl2;

    if-eqz v2, :cond_4

    iget-wide v6, v2, Lwl2;->f:D

    invoke-virtual {v5, v1, v6, v7}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;D)V

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createArray()Lcom/facebook/react/bridge/WritableArray;

    move-result-object v5

    const-string v1, "createArray(...)"

    invoke-static {v5, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v5, p1}, Lcom/facebook/react/bridge/WritableArray;->pushMap(Lcom/facebook/react/bridge/ReadableMap;)V

    goto :goto_1

    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1, v10}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_5
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1, v10}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_6
    :goto_1
    invoke-virtual {v0, v3}, Landroid/util/SparseArray;->removeAt(I)V

    goto :goto_2

    :cond_7
    add-int/lit8 v3, v3, 0x1

    goto/16 :goto_0

    :cond_8
    :goto_2
    if-eqz v5, :cond_9

    if-eqz v4, :cond_9

    const-string p1, "onNativeAnimatedModuleAnimationFinished"

    invoke-virtual {v4, p1, v5}, Lcom/facebook/react/bridge/ReactContext;->emitDeviceEvent(Ljava/lang/String;Ljava/lang/Object;)V

    :cond_9
    return-void
.end method

.method public final t(LDc;)V
    .locals 12

    const/4 v0, 0x0

    const/4 v1, 0x0

    move v2, v1

    :goto_0
    iget-object v3, p0, LL41;->c:Landroid/util/SparseArray;

    invoke-virtual {v3}, Landroid/util/SparseArray;->size()I

    move-result v4

    iget-object v5, p0, LL41;->a:Lcom/facebook/react/bridge/ReactApplicationContext;

    if-ge v2, v4, :cond_5

    invoke-virtual {v3, v2}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LWc;

    iget-object v6, v4, LWc;->b:Lwl2;

    invoke-static {p1, v6}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_4

    iget-object v6, v4, LWc;->b:Lwl2;

    if-eqz v6, :cond_3

    iget-object v7, v4, LWc;->c:Lcom/facebook/react/bridge/Callback;

    const-string v8, "offset"

    const-string v9, "value"

    const-string v10, "finished"

    const-string v11, "createMap(...)"

    if-eqz v7, :cond_0

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v5

    invoke-static {v5, v11}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v7, Lcom/facebook/react/bridge/ReadableMapBuilder;

    invoke-direct {v7, v5}, Lcom/facebook/react/bridge/ReadableMapBuilder;-><init>(Lcom/facebook/react/bridge/WritableMap;)V

    invoke-virtual {v7, v10, v1}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;Z)V

    iget-wide v10, v6, Lwl2;->e:D

    invoke-virtual {v7, v9, v10, v11}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;D)V

    iget-wide v9, v6, Lwl2;->f:D

    invoke-virtual {v7, v8, v9, v10}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;D)V

    iget-object v4, v4, LWc;->c:Lcom/facebook/react/bridge/Callback;

    if-eqz v4, :cond_2

    filled-new-array {v5}, [Ljava/lang/Object;

    move-result-object v5

    invoke-interface {v4, v5}, Lcom/facebook/react/bridge/Callback;->invoke([Ljava/lang/Object;)V

    goto :goto_1

    :cond_0
    if-eqz v5, :cond_2

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v5

    invoke-static {v5, v11}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v7, Lcom/facebook/react/bridge/ReadableMapBuilder;

    invoke-direct {v7, v5}, Lcom/facebook/react/bridge/ReadableMapBuilder;-><init>(Lcom/facebook/react/bridge/WritableMap;)V

    const-string v11, "animationId"

    iget v4, v4, LWc;->d:I

    invoke-virtual {v7, v11, v4}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;I)V

    invoke-virtual {v7, v10, v1}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;Z)V

    iget-wide v10, v6, Lwl2;->e:D

    invoke-virtual {v7, v9, v10, v11}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;D)V

    iget-wide v9, v6, Lwl2;->f:D

    invoke-virtual {v7, v8, v9, v10}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;D)V

    if-nez v0, :cond_1

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createArray()Lcom/facebook/react/bridge/WritableArray;

    move-result-object v0

    const-string v4, "createArray(...)"

    invoke-static {v0, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    :cond_1
    invoke-interface {v0, v5}, Lcom/facebook/react/bridge/WritableArray;->pushMap(Lcom/facebook/react/bridge/ReadableMap;)V

    :cond_2
    :goto_1
    invoke-virtual {v3, v2}, Landroid/util/SparseArray;->removeAt(I)V

    add-int/lit8 v2, v2, -0x1

    goto :goto_2

    :cond_3
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Required value was null."

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_4
    :goto_2
    add-int/lit8 v2, v2, 0x1

    goto/16 :goto_0

    :cond_5
    if-eqz v0, :cond_6

    if-eqz v5, :cond_6

    const-string p1, "onNativeAnimatedModuleAnimationFinished"

    invoke-virtual {v5, p1, v0}, Lcom/facebook/react/bridge/ReactContext;->emitDeviceEvent(Ljava/lang/String;Ljava/lang/Object;)V

    :cond_6
    return-void
.end method

.method public final u(I)V
    .locals 3

    iget-object v0, p0, LL41;->b:Landroid/util/SparseArray;

    invoke-virtual {v0, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LDc;

    if-eqz v0, :cond_0

    instance-of v1, v0, Lwl2;

    if-eqz v1, :cond_0

    check-cast v0, Lwl2;

    const/4 p1, 0x0

    iput-object p1, v0, Lwl2;->g:Lw41;

    return-void

    :cond_0
    new-instance v0, Lcom/facebook/react/bridge/JSApplicationIllegalArgumentException;

    const-string v1, "startListeningToAnimatedNodeValue: Animated node ["

    const-string v2, "] does not exist, or is not a \'value\' node"

    invoke-static {p1, v1, v2}, LGD0;->h(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Lcom/facebook/react/bridge/JSApplicationIllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final v(ILcom/facebook/react/bridge/ReadableMap;)V
    .locals 2

    iget-object v0, p0, LL41;->b:Landroid/util/SparseArray;

    invoke-virtual {v0, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LDc;

    if-eqz v0, :cond_1

    instance-of v1, v0, LAz;

    if-eqz v1, :cond_0

    invoke-virtual {p0, v0}, LL41;->t(LDc;)V

    move-object v1, v0

    check-cast v1, LAz;

    invoke-virtual {v1, p2}, LAz;->f(Lcom/facebook/react/bridge/ReadableMap;)V

    iget-object p2, p0, LL41;->d:Landroid/util/SparseArray;

    invoke-virtual {p2, p1, v0}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    :cond_0
    return-void

    :cond_1
    new-instance p2, Lcom/facebook/react/bridge/JSApplicationIllegalArgumentException;

    const-string v0, "updateAnimatedNode: Animated node ["

    const-string v1, "] does not exist"

    invoke-static {p1, v0, v1}, LGD0;->h(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Lcom/facebook/react/bridge/JSApplicationIllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2
.end method

.method public final w(Ljava/util/LinkedList;)V
    .locals 18

    move-object/from16 v1, p0

    iget v0, v1, LL41;->f:I

    add-int/lit8 v2, v0, 0x1

    iput v2, v1, LL41;->f:I

    if-nez v2, :cond_0

    add-int/lit8 v0, v0, 0x2

    iput v0, v1, LL41;->f:I

    :cond_0
    new-instance v2, Ljava/util/ArrayDeque;

    invoke-direct {v2}, Ljava/util/ArrayDeque;-><init>()V

    invoke-interface/range {p1 .. p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    const/4 v4, 0x0

    :cond_1
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LDc;

    iget v6, v5, LDc;->c:I

    iget v7, v1, LL41;->f:I

    if-eq v6, v7, :cond_1

    iput v7, v5, LDc;->c:I

    add-int/lit8 v4, v4, 0x1

    invoke-virtual {v2, v5}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_2
    invoke-virtual {v2}, Ljava/util/ArrayDeque;->isEmpty()Z

    move-result v0

    const/4 v5, 0x1

    if-nez v0, :cond_4

    invoke-virtual {v2}, Ljava/util/ArrayDeque;->poll()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LDc;

    if-eqz v0, :cond_2

    iget-object v0, v0, LDc;->a:Ljava/util/ArrayList;

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_3
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LDc;

    iget v7, v6, LDc;->b:I

    add-int/2addr v7, v5

    iput v7, v6, LDc;->b:I

    iget v7, v6, LDc;->c:I

    iget v8, v1, LL41;->f:I

    if-eq v7, v8, :cond_3

    iput v8, v6, LDc;->c:I

    add-int/lit8 v4, v4, 0x1

    invoke-virtual {v2, v6}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_4
    iget v0, v1, LL41;->f:I

    add-int/lit8 v6, v0, 0x1

    iput v6, v1, LL41;->f:I

    if-nez v6, :cond_5

    add-int/lit8 v0, v0, 0x2

    iput v0, v1, LL41;->f:I

    :cond_5
    invoke-interface/range {p1 .. p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    const/4 v6, 0x0

    :cond_6
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_7

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LDc;

    iget v8, v7, LDc;->b:I

    if-nez v8, :cond_6

    iget v8, v7, LDc;->c:I

    iget v9, v1, LL41;->f:I

    if-eq v8, v9, :cond_6

    iput v9, v7, LDc;->c:I

    add-int/lit8 v6, v6, 0x1

    invoke-virtual {v2, v7}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_7
    const/4 v7, 0x0

    :cond_8
    invoke-virtual {v2}, Ljava/util/ArrayDeque;->isEmpty()Z

    move-result v0

    const-string v8, "NativeAnimatedNodesManager"

    if-nez v0, :cond_e

    invoke-virtual {v2}, Ljava/util/ArrayDeque;->poll()Ljava/lang/Object;

    move-result-object v0

    move-object v9, v0

    check-cast v9, LDc;

    if-eqz v9, :cond_9

    :try_start_0
    invoke-virtual {v9}, LDc;->d()V

    goto :goto_3

    :catch_0
    move-exception v0

    goto :goto_4

    :cond_9
    :goto_3
    instance-of v0, v9, LJt1;

    if-eqz v0, :cond_a

    move-object v0, v9

    check-cast v0, LJt1;

    invoke-virtual {v0}, LJt1;->e()V
    :try_end_0
    .catch Lcom/facebook/react/bridge/JSApplicationCausedNativeException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_5

    :goto_4
    const-string v10, "Native animation workaround, frame lost as result of race condition"

    invoke-static {v8, v10, v0}, Lv50;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_a
    :goto_5
    instance-of v0, v9, Lwl2;

    if-eqz v0, :cond_b

    move-object v0, v9

    check-cast v0, Lwl2;

    iget-object v8, v0, Lwl2;->g:Lw41;

    if-eqz v8, :cond_b

    invoke-virtual {v0}, Lwl2;->f()D

    move-result-wide v10

    iget-wide v12, v0, Lwl2;->f:D

    sub-double v14, v10, v12

    iget v0, v8, Lw41;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, v8, Lw41;->b:Lcom/facebook/react/animated/NativeAnimatedModule;

    iget v8, v8, Lw41;->c:I

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v10

    const-string v11, "createMap(...)"

    invoke-static {v10, v11}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v11, Lcom/facebook/react/bridge/ReadableMapBuilder;

    invoke-direct {v11, v10}, Lcom/facebook/react/bridge/ReadableMapBuilder;-><init>(Lcom/facebook/react/bridge/WritableMap;)V

    const-string v3, "tag"

    invoke-virtual {v11, v3, v8}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;I)V

    const-string v3, "value"

    invoke-virtual {v11, v3, v14, v15}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;D)V

    const-string v3, "offset"

    invoke-virtual {v11, v3, v12, v13}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;D)V

    invoke-static {v0}, Lcom/facebook/react/animated/NativeAnimatedModule;->access$getReactApplicationContextIfActiveOrWarn(Lcom/facebook/react/animated/NativeAnimatedModule;)Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object v0

    if-eqz v0, :cond_b

    const-string v3, "onAnimatedValueUpdate"

    invoke-virtual {v0, v3, v10}, Lcom/facebook/react/bridge/ReactContext;->emitDeviceEvent(Ljava/lang/String;Ljava/lang/Object;)V

    goto :goto_6

    :pswitch_0
    move-wide/from16 v16, v12

    iget-object v12, v8, Lw41;->b:Lcom/facebook/react/animated/NativeAnimatedModule;

    iget v13, v8, Lw41;->c:I

    invoke-static/range {v12 .. v17}, Lcom/facebook/react/animated/NativeAnimatedModule;->b(Lcom/facebook/react/animated/NativeAnimatedModule;IDD)V

    :cond_b
    :goto_6
    if-eqz v9, :cond_8

    iget-object v0, v9, LDc;->a:Ljava/util/ArrayList;

    if-eqz v0, :cond_8

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_c
    :goto_7
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_8

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LDc;

    iget v8, v3, LDc;->b:I

    add-int/lit8 v8, v8, -0x1

    iput v8, v3, LDc;->b:I

    iget v9, v3, LDc;->c:I

    iget v10, v1, LL41;->f:I

    if-eq v9, v10, :cond_d

    if-nez v8, :cond_d

    iput v10, v3, LDc;->c:I

    add-int/lit8 v6, v6, 0x1

    invoke-virtual {v2, v3}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    goto :goto_7

    :cond_d
    if-ne v9, v10, :cond_c

    add-int/lit8 v7, v7, 0x1

    goto :goto_7

    :cond_e
    if-eq v4, v6, :cond_17

    iget-boolean v0, v1, LL41;->j:Z

    if-eqz v0, :cond_f

    goto/16 :goto_d

    :cond_f
    iput-boolean v5, v1, LL41;->j:Z

    const-string v0, "Detected animation cycle or disconnected graph. "

    invoke-static {v8, v0}, Lv50;->h(Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface/range {p1 .. p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_8
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_13

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LDc;

    iget-object v9, v2, LDc;->a:Ljava/util/ArrayList;

    if-eqz v9, :cond_10

    const/4 v13, 0x0

    const/16 v14, 0x3e

    const-string v10, " "

    const/4 v11, 0x0

    const/4 v12, 0x0

    invoke-static/range {v9 .. v14}, Ltz;->X0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)Ljava/lang/String;

    move-result-object v3

    goto :goto_9

    :cond_10
    const/4 v3, 0x0

    :goto_9
    invoke-virtual {v2}, LDc;->c()Ljava/lang/String;

    move-result-object v2

    if-eqz v3, :cond_12

    invoke-static {v3}, Lx12;->K0(Ljava/lang/CharSequence;)Z

    move-result v5

    if-eqz v5, :cond_11

    goto :goto_a

    :cond_11
    const-string v5, " children: "

    invoke-virtual {v5, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    goto :goto_b

    :cond_12
    :goto_a
    const-string v3, ""

    :goto_b
    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v8, v2}, Lv50;->h(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_8

    :cond_13
    if-lez v7, :cond_14

    const-string v0, "cycles ("

    const-string v2, ")"

    invoke-static {v7, v0, v2}, LGD0;->h(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    goto :goto_c

    :cond_14
    const-string v0, "disconnected regions"

    :goto_c
    new-instance v2, Ljava/lang/IllegalStateException;

    const-string v3, ", there are "

    const-string v5, " but toposort visited only "

    const-string v9, "Looks like animated nodes graph has "

    invoke-static {v9, v0, v3, v4, v5}, Lvk;->q(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v2, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    iget-boolean v0, v1, LL41;->h:Z

    if-eqz v0, :cond_15

    if-nez v7, :cond_15

    new-instance v0, Lcom/facebook/react/bridge/ReactNoCrashSoftException;

    invoke-direct {v0, v2}, Lcom/facebook/react/bridge/ReactNoCrashSoftException;-><init>(Ljava/lang/Throwable;)V

    invoke-static {v8, v0}, Lcom/facebook/react/bridge/ReactSoftExceptionLogger;->logSoftException(Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_d

    :cond_15
    if-eqz v0, :cond_16

    new-instance v0, Lcom/facebook/react/bridge/ReactNoCrashSoftException;

    invoke-direct {v0, v2}, Lcom/facebook/react/bridge/ReactNoCrashSoftException;-><init>(Ljava/lang/Throwable;)V

    invoke-static {v8, v0}, Lcom/facebook/react/bridge/ReactSoftExceptionLogger;->logSoftException(Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_d

    :cond_16
    throw v2

    :cond_17
    const/4 v2, 0x0

    iput-boolean v2, v1, LL41;->j:Z

    :goto_d
    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
