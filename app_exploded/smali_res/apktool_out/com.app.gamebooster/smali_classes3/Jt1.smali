.class public final LJt1;
.super LDc;
.source "SourceFile"


# instance fields
.field public final e:LL41;

.field public f:I

.field public final g:Ljava/util/LinkedHashMap;

.field public final h:Lcom/facebook/react/bridge/JavaOnlyMap;

.field public i:Lcom/facebook/react/bridge/UIManager;


# direct methods
.method public constructor <init>(Lcom/facebook/react/bridge/ReadableMap;LL41;)V
    .locals 3

    invoke-direct {p0}, LDc;-><init>()V

    iput-object p2, p0, LJt1;->e:LL41;

    const/4 p2, -0x1

    iput p2, p0, LJt1;->f:I

    new-instance p2, Lcom/facebook/react/bridge/JavaOnlyMap;

    invoke-direct {p2}, Lcom/facebook/react/bridge/JavaOnlyMap;-><init>()V

    iput-object p2, p0, LJt1;->h:Lcom/facebook/react/bridge/JavaOnlyMap;

    const-string p2, "props"

    invoke-interface {p1, p2}, Lcom/facebook/react/bridge/ReadableMap;->getMap(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableMap;

    move-result-object p1

    if-eqz p1, :cond_0

    invoke-interface {p1}, Lcom/facebook/react/bridge/ReadableMap;->keySetIterator()Lcom/facebook/react/bridge/ReadableMapKeySetIterator;

    move-result-object p2

    goto :goto_0

    :cond_0
    const/4 p2, 0x0

    :goto_0
    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object v0, p0, LJt1;->g:Ljava/util/LinkedHashMap;

    :goto_1
    if-eqz p2, :cond_1

    invoke-interface {p2}, Lcom/facebook/react/bridge/ReadableMapKeySetIterator;->hasNextKey()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p2}, Lcom/facebook/react/bridge/ReadableMapKeySetIterator;->nextKey()Ljava/lang/String;

    move-result-object v0

    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/ReadableMap;->getInt(Ljava/lang/String;)I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    iget-object v2, p0, LJt1;->g:Ljava/util/LinkedHashMap;

    invoke-interface {v2, v0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1

    :cond_1
    return-void
.end method


# virtual methods
.method public final c()Ljava/lang/String;
    .locals 5

    iget v0, p0, LDc;->d:I

    iget v1, p0, LJt1;->f:I

    const-string v2, "] connectedViewTag: "

    const-string v3, " propNodeMapping: "

    const-string v4, "PropsAnimatedNode["

    invoke-static {v0, v4, v1, v2, v3}, LGD0;->o(ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-object v1, p0, LJt1;->g:Ljava/util/LinkedHashMap;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, " propMap: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LJt1;->h:Lcom/facebook/react/bridge/JavaOnlyMap;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final e()V
    .locals 15

    iget v0, p0, LJt1;->f:I

    const/4 v1, -0x1

    if-ne v0, v1, :cond_0

    goto/16 :goto_4

    :cond_0
    iget-object v0, p0, LJt1;->g:Ljava/util/LinkedHashMap;

    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_1
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    iget-object v2, p0, LJt1;->h:Lcom/facebook/react/bridge/JavaOnlyMap;

    if-eqz v1, :cond_14

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map$Entry;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    move-result v1

    iget-object v4, p0, LJt1;->e:LL41;

    invoke-virtual {v4, v1}, LL41;->i(I)LDc;

    move-result-object v1

    if-eqz v1, :cond_13

    instance-of v4, v1, LJ12;

    const-string v5, "Unsupported type of node used in property node "

    if-eqz v4, :cond_d

    check-cast v1, LJ12;

    const-string v3, "propsMap"

    invoke-static {v2, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v3, v1, LJ12;->f:LGV0;

    invoke-virtual {v3}, LGV0;->entrySet()Ljava/util/Set;

    move-result-object v3

    check-cast v3, LHV0;

    invoke-virtual {v3}, LHV0;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_1
    move-object v4, v3

    check-cast v4, LFV0;

    invoke-virtual {v4}, LFV0;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_1

    move-object v4, v3

    check-cast v4, LDV0;

    invoke-virtual {v4}, LDV0;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/util/Map$Entry;

    invoke-interface {v4}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    invoke-interface {v4}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    move-result v4

    iget-object v7, v1, LJ12;->e:LL41;

    invoke-virtual {v7, v4}, LL41;->i(I)LDc;

    move-result-object v4

    const-string v7, "Mapped style node does not exist"

    if-eqz v4, :cond_c

    instance-of v8, v4, LAd2;

    if-eqz v8, :cond_6

    check-cast v4, LAd2;

    iget-object v6, v4, LAd2;->f:Ljava/lang/Object;

    invoke-interface {v6}, Ljava/util/List;->size()I

    move-result v8

    new-instance v9, Ljava/util/ArrayList;

    invoke-direct {v9, v8}, Ljava/util/ArrayList;-><init>(I)V

    const/4 v10, 0x0

    :goto_2
    if-ge v10, v8, :cond_5

    invoke-interface {v6, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Lzd2;

    instance-of v12, v11, Lxd2;

    if-eqz v12, :cond_4

    move-object v12, v11

    check-cast v12, Lxd2;

    iget v12, v12, Lxd2;->b:I

    iget-object v13, v4, LAd2;->e:LL41;

    invoke-virtual {v13, v12}, LL41;->i(I)LDc;

    move-result-object v12

    if-eqz v12, :cond_3

    instance-of v13, v12, Lwl2;

    if-eqz v13, :cond_2

    check-cast v12, Lwl2;

    invoke-virtual {v12}, Lwl2;->f()D

    move-result-wide v12

    goto :goto_3

    :cond_2
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    const-string v2, "Unsupported type of node used as a transform child node "

    invoke-static {v1, v2}, LMm1;->p(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_3
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-direct {v0, v7}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_4
    const-string v12, "null cannot be cast to non-null type com.facebook.react.animated.TransformAnimatedNode.StaticTransformConfig"

    invoke-static {v11, v12}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v12, v11

    check-cast v12, Lyd2;

    iget-wide v12, v12, Lyd2;->b:D

    :goto_3
    sget-object v14, Lcom/facebook/react/bridge/JavaOnlyMap;->Companion:Lcom/facebook/react/bridge/JavaOnlyMap$Companion;

    iget-object v11, v11, Lzd2;->a:Ljava/lang/String;

    invoke-static {v12, v13}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v12

    filled-new-array {v11, v12}, [Ljava/lang/Object;

    move-result-object v11

    invoke-virtual {v14, v11}, Lcom/facebook/react/bridge/JavaOnlyMap$Companion;->of([Ljava/lang/Object;)Lcom/facebook/react/bridge/JavaOnlyMap;

    move-result-object v11

    invoke-virtual {v9, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v10, v10, 0x1

    goto :goto_2

    :cond_5
    sget-object v4, Lcom/facebook/react/bridge/JavaOnlyArray;->Companion:Lcom/facebook/react/bridge/JavaOnlyArray$Companion;

    invoke-virtual {v4, v9}, Lcom/facebook/react/bridge/JavaOnlyArray$Companion;->from(Ljava/util/List;)Lcom/facebook/react/bridge/JavaOnlyArray;

    move-result-object v4

    const-string v6, "transform"

    invoke-virtual {v2, v6, v4}, Lcom/facebook/react/bridge/JavaOnlyMap;->putArray(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V

    goto/16 :goto_1

    :cond_6
    instance-of v7, v4, Lwl2;

    if-eqz v7, :cond_9

    check-cast v4, Lwl2;

    invoke-virtual {v4}, Lwl2;->e()Ljava/lang/Object;

    move-result-object v7

    instance-of v8, v7, Ljava/lang/Integer;

    if-eqz v8, :cond_7

    check-cast v7, Ljava/lang/Number;

    invoke-virtual {v7}, Ljava/lang/Number;->intValue()I

    move-result v4

    invoke-virtual {v2, v6, v4}, Lcom/facebook/react/bridge/JavaOnlyMap;->putInt(Ljava/lang/String;I)V

    goto/16 :goto_1

    :cond_7
    instance-of v8, v7, Ljava/lang/String;

    if-eqz v8, :cond_8

    check-cast v7, Ljava/lang/String;

    invoke-virtual {v2, v6, v7}, Lcom/facebook/react/bridge/JavaOnlyMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    goto/16 :goto_1

    :cond_8
    invoke-virtual {v4}, Lwl2;->f()D

    move-result-wide v7

    invoke-virtual {v2, v6, v7, v8}, Lcom/facebook/react/bridge/JavaOnlyMap;->putDouble(Ljava/lang/String;D)V

    goto/16 :goto_1

    :cond_9
    instance-of v7, v4, LAz;

    if-eqz v7, :cond_a

    check-cast v4, LAz;

    invoke-virtual {v4}, LAz;->e()I

    move-result v4

    invoke-virtual {v2, v6, v4}, Lcom/facebook/react/bridge/JavaOnlyMap;->putInt(Ljava/lang/String;I)V

    goto/16 :goto_1

    :cond_a
    instance-of v7, v4, LOc1;

    if-eqz v7, :cond_b

    check-cast v4, LOc1;

    invoke-virtual {v4, v6, v2}, LOc1;->e(Ljava/lang/String;Lcom/facebook/react/bridge/JavaOnlyMap;)V

    goto/16 :goto_1

    :cond_b
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-static {v1, v5}, LMm1;->p(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_c
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-direct {v0, v7}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_d
    instance-of v4, v1, Lwl2;

    if-eqz v4, :cond_10

    check-cast v1, Lwl2;

    invoke-virtual {v1}, Lwl2;->e()Ljava/lang/Object;

    move-result-object v4

    instance-of v5, v4, Ljava/lang/Integer;

    if-eqz v5, :cond_e

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    move-result v1

    invoke-virtual {v2, v3, v1}, Lcom/facebook/react/bridge/JavaOnlyMap;->putInt(Ljava/lang/String;I)V

    goto/16 :goto_0

    :cond_e
    instance-of v5, v4, Ljava/lang/String;

    if-eqz v5, :cond_f

    check-cast v4, Ljava/lang/String;

    invoke-virtual {v2, v3, v4}, Lcom/facebook/react/bridge/JavaOnlyMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    goto/16 :goto_0

    :cond_f
    invoke-virtual {v1}, Lwl2;->f()D

    move-result-wide v4

    invoke-virtual {v2, v3, v4, v5}, Lcom/facebook/react/bridge/JavaOnlyMap;->putDouble(Ljava/lang/String;D)V

    goto/16 :goto_0

    :cond_10
    instance-of v4, v1, LAz;

    if-eqz v4, :cond_11

    check-cast v1, LAz;

    invoke-virtual {v1}, LAz;->e()I

    move-result v1

    invoke-virtual {v2, v3, v1}, Lcom/facebook/react/bridge/JavaOnlyMap;->putInt(Ljava/lang/String;I)V

    goto/16 :goto_0

    :cond_11
    instance-of v4, v1, LOc1;

    if-eqz v4, :cond_12

    check-cast v1, LOc1;

    invoke-virtual {v1, v3, v2}, LOc1;->e(Ljava/lang/String;Lcom/facebook/react/bridge/JavaOnlyMap;)V

    goto/16 :goto_0

    :cond_12
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-static {v1, v5}, LMm1;->p(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_13
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Mapped property node does not exist"

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_14
    iget-object v0, p0, LJt1;->i:Lcom/facebook/react/bridge/UIManager;

    if-eqz v0, :cond_15

    iget v1, p0, LJt1;->f:I

    invoke-interface {v0, v1, v2}, Lcom/facebook/react/bridge/UIManager;->synchronouslyUpdateViewOnUIThread(ILcom/facebook/react/bridge/ReadableMap;)V

    :cond_15
    :goto_4
    return-void
.end method
