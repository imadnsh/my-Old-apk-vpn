.class public final LO61;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final synthetic d:I


# instance fields
.field public final a:Lei2;

.field public final b:LuS1;

.field public final c:Landroid/util/SparseBooleanArray;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    sget-object v0, LYM0;->a:[LYM0;

    return-void
.end method

.method public constructor <init>(Lei2;LuS1;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Landroid/util/SparseBooleanArray;

    invoke-direct {v0}, Landroid/util/SparseBooleanArray;-><init>()V

    iput-object v0, p0, LO61;->c:Landroid/util/SparseBooleanArray;

    iput-object p1, p0, LO61;->a:Lei2;

    iput-object p2, p0, LO61;->b:LuS1;

    return-void
.end method

.method public static f(LiC1;)Z
    .locals 8

    if-nez p0, :cond_0

    goto/16 :goto_2

    :cond_0
    const-string v0, "collapsable"

    invoke-virtual {p0, v0}, LiC1;->c(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {p0}, LiC1;->a()Z

    move-result v0

    if-nez v0, :cond_1

    goto/16 :goto_1

    :cond_1
    invoke-virtual {p0}, LiC1;->d()Lcom/facebook/react/bridge/ReadableMap;

    move-result-object v0

    invoke-interface {v0}, Lcom/facebook/react/bridge/ReadableMap;->keySetIterator()Lcom/facebook/react/bridge/ReadableMapKeySetIterator;

    move-result-object v0

    :cond_2
    :goto_0
    invoke-interface {v0}, Lcom/facebook/react/bridge/ReadableMapKeySetIterator;->hasNextKey()Z

    move-result v1

    if-eqz v1, :cond_17

    invoke-virtual {p0}, LiC1;->d()Lcom/facebook/react/bridge/ReadableMap;

    move-result-object v1

    invoke-interface {v0}, Lcom/facebook/react/bridge/ReadableMapKeySetIterator;->nextKey()Ljava/lang/String;

    move-result-object v2

    sget-object v3, LNo2;->a:[I

    const-string v3, "map"

    invoke-static {v1, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "prop"

    invoke-static {v2, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v3, LNo2;->c:Ljava/util/HashSet;

    invoke-virtual {v3, v2}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_3

    goto :goto_0

    :cond_3
    const-string v3, "pointerEvents"

    invoke-virtual {v3, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_4

    invoke-interface {v1, v2}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "auto"

    invoke-virtual {v2, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_2

    const-string v2, "box-none"

    invoke-virtual {v2, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_16

    goto :goto_0

    :cond_4
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v3

    const-wide/16 v4, 0x0

    const-string v6, "borderWidth"

    sparse-switch v3, :sswitch_data_0

    goto/16 :goto_1

    :sswitch_0
    const-string v3, "borderRadius"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_5

    goto/16 :goto_1

    :cond_5
    const-string v2, "backgroundColor"

    invoke-interface {v1, v2}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_7

    invoke-interface {v1, v2}, Lcom/facebook/react/bridge/ReadableMap;->getType(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableType;

    move-result-object v3

    sget-object v7, Lcom/facebook/react/bridge/ReadableType;->Number:Lcom/facebook/react/bridge/ReadableType;

    if-ne v3, v7, :cond_6

    invoke-interface {v1, v2}, Lcom/facebook/react/bridge/ReadableMap;->getInt(Ljava/lang/String;)I

    move-result v2

    if-eqz v2, :cond_6

    goto/16 :goto_1

    :cond_6
    sget-object v2, Lcom/facebook/react/bridge/ReadableType;->Null:Lcom/facebook/react/bridge/ReadableType;

    if-eq v3, v2, :cond_7

    goto/16 :goto_1

    :cond_7
    invoke-interface {v1, v6}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v1, v6}, Lcom/facebook/react/bridge/ReadableMap;->isNull(Ljava/lang/String;)Z

    move-result v2

    if-nez v2, :cond_2

    invoke-interface {v1, v6}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v1

    cmpg-double v1, v1, v4

    if-nez v1, :cond_16

    goto/16 :goto_0

    :sswitch_1
    const-string v3, "borderBlockEndColor"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_8

    goto/16 :goto_1

    :cond_8
    invoke-interface {v1, v3}, Lcom/facebook/react/bridge/ReadableMap;->getType(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableType;

    move-result-object v2

    sget-object v4, Lcom/facebook/react/bridge/ReadableType;->Number:Lcom/facebook/react/bridge/ReadableType;

    if-ne v2, v4, :cond_16

    invoke-interface {v1, v3}, Lcom/facebook/react/bridge/ReadableMap;->getInt(Ljava/lang/String;)I

    move-result v1

    if-nez v1, :cond_16

    goto/16 :goto_0

    :sswitch_2
    invoke-virtual {v2, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_9

    goto/16 :goto_1

    :cond_9
    invoke-interface {v1, v6}, Lcom/facebook/react/bridge/ReadableMap;->isNull(Ljava/lang/String;)Z

    move-result v2

    if-nez v2, :cond_2

    invoke-interface {v1, v6}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v1

    cmpg-double v1, v1, v4

    if-nez v1, :cond_16

    goto/16 :goto_0

    :sswitch_3
    const-string v3, "borderBlockColor"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_a

    goto/16 :goto_1

    :cond_a
    invoke-interface {v1, v3}, Lcom/facebook/react/bridge/ReadableMap;->getType(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableType;

    move-result-object v2

    sget-object v4, Lcom/facebook/react/bridge/ReadableType;->Number:Lcom/facebook/react/bridge/ReadableType;

    if-ne v2, v4, :cond_16

    invoke-interface {v1, v3}, Lcom/facebook/react/bridge/ReadableMap;->getInt(Ljava/lang/String;)I

    move-result v1

    if-nez v1, :cond_16

    goto/16 :goto_0

    :sswitch_4
    const-string v3, "overflow"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_b

    goto/16 :goto_1

    :cond_b
    invoke-interface {v1, v3}, Lcom/facebook/react/bridge/ReadableMap;->isNull(Ljava/lang/String;)Z

    move-result v2

    if-nez v2, :cond_2

    const-string v2, "visible"

    invoke-interface {v1, v3}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v2, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_16

    goto/16 :goto_0

    :sswitch_5
    const-string v3, "borderBlockStartColor"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_c

    goto/16 :goto_1

    :cond_c
    invoke-interface {v1, v3}, Lcom/facebook/react/bridge/ReadableMap;->getType(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableType;

    move-result-object v2

    sget-object v4, Lcom/facebook/react/bridge/ReadableType;->Number:Lcom/facebook/react/bridge/ReadableType;

    if-ne v2, v4, :cond_16

    invoke-interface {v1, v3}, Lcom/facebook/react/bridge/ReadableMap;->getInt(Ljava/lang/String;)I

    move-result v1

    if-nez v1, :cond_16

    goto/16 :goto_0

    :sswitch_6
    const-string v3, "borderLeftWidth"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_d

    goto/16 :goto_1

    :cond_d
    invoke-interface {v1, v3}, Lcom/facebook/react/bridge/ReadableMap;->isNull(Ljava/lang/String;)Z

    move-result v2

    if-nez v2, :cond_2

    invoke-interface {v1, v3}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v1

    cmpg-double v1, v1, v4

    if-nez v1, :cond_16

    goto/16 :goto_0

    :sswitch_7
    const-string v3, "borderLeftColor"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_e

    goto/16 :goto_1

    :cond_e
    invoke-interface {v1, v3}, Lcom/facebook/react/bridge/ReadableMap;->getType(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableType;

    move-result-object v2

    sget-object v4, Lcom/facebook/react/bridge/ReadableType;->Number:Lcom/facebook/react/bridge/ReadableType;

    if-ne v2, v4, :cond_16

    invoke-interface {v1, v3}, Lcom/facebook/react/bridge/ReadableMap;->getInt(Ljava/lang/String;)I

    move-result v1

    if-nez v1, :cond_16

    goto/16 :goto_0

    :sswitch_8
    const-string v3, "opacity"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_f

    goto/16 :goto_1

    :cond_f
    invoke-interface {v1, v3}, Lcom/facebook/react/bridge/ReadableMap;->isNull(Ljava/lang/String;)Z

    move-result v2

    if-nez v2, :cond_2

    invoke-interface {v1, v3}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v1

    const-wide/high16 v3, 0x3ff0000000000000L    # 1.0

    cmpg-double v1, v1, v3

    if-nez v1, :cond_16

    goto/16 :goto_0

    :sswitch_9
    const-string v3, "borderBottomWidth"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_10

    goto/16 :goto_1

    :cond_10
    invoke-interface {v1, v3}, Lcom/facebook/react/bridge/ReadableMap;->isNull(Ljava/lang/String;)Z

    move-result v2

    if-nez v2, :cond_2

    invoke-interface {v1, v3}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v1

    cmpg-double v1, v1, v4

    if-nez v1, :cond_16

    goto/16 :goto_0

    :sswitch_a
    const-string v3, "borderBottomColor"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_11

    goto/16 :goto_1

    :cond_11
    invoke-interface {v1, v3}, Lcom/facebook/react/bridge/ReadableMap;->getType(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableType;

    move-result-object v2

    sget-object v4, Lcom/facebook/react/bridge/ReadableType;->Number:Lcom/facebook/react/bridge/ReadableType;

    if-ne v2, v4, :cond_16

    invoke-interface {v1, v3}, Lcom/facebook/react/bridge/ReadableMap;->getInt(Ljava/lang/String;)I

    move-result v1

    if-nez v1, :cond_16

    goto/16 :goto_0

    :sswitch_b
    const-string v3, "borderTopWidth"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_12

    goto :goto_1

    :cond_12
    invoke-interface {v1, v3}, Lcom/facebook/react/bridge/ReadableMap;->isNull(Ljava/lang/String;)Z

    move-result v2

    if-nez v2, :cond_2

    invoke-interface {v1, v3}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v1

    cmpg-double v1, v1, v4

    if-nez v1, :cond_16

    goto/16 :goto_0

    :sswitch_c
    const-string v3, "borderTopColor"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_13

    goto :goto_1

    :cond_13
    invoke-interface {v1, v3}, Lcom/facebook/react/bridge/ReadableMap;->getType(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableType;

    move-result-object v2

    sget-object v4, Lcom/facebook/react/bridge/ReadableType;->Number:Lcom/facebook/react/bridge/ReadableType;

    if-ne v2, v4, :cond_16

    invoke-interface {v1, v3}, Lcom/facebook/react/bridge/ReadableMap;->getInt(Ljava/lang/String;)I

    move-result v1

    if-nez v1, :cond_16

    goto/16 :goto_0

    :sswitch_d
    const-string v3, "borderRightWidth"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_14

    goto :goto_1

    :cond_14
    invoke-interface {v1, v3}, Lcom/facebook/react/bridge/ReadableMap;->isNull(Ljava/lang/String;)Z

    move-result v2

    if-nez v2, :cond_2

    invoke-interface {v1, v3}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v1

    cmpg-double v1, v1, v4

    if-nez v1, :cond_16

    goto/16 :goto_0

    :sswitch_e
    const-string v3, "borderRightColor"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_15

    goto :goto_1

    :cond_15
    invoke-interface {v1, v3}, Lcom/facebook/react/bridge/ReadableMap;->getType(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableType;

    move-result-object v2

    sget-object v4, Lcom/facebook/react/bridge/ReadableType;->Number:Lcom/facebook/react/bridge/ReadableType;

    if-ne v2, v4, :cond_16

    invoke-interface {v1, v3}, Lcom/facebook/react/bridge/ReadableMap;->getInt(Ljava/lang/String;)I

    move-result v1

    if-nez v1, :cond_16

    goto/16 :goto_0

    :cond_16
    :goto_1
    const/4 p0, 0x0

    return p0

    :cond_17
    :goto_2
    const/4 p0, 0x1

    return p0

    nop

    :sswitch_data_0
    .sparse-switch
        -0x7696880d -> :sswitch_e
        -0x757f89aa -> :sswitch_d
        -0x57ab08a6 -> :sswitch_c
        -0x56940a43 -> :sswitch_b
        -0x4e0397d4 -> :sswitch_a
        -0x4cec9971 -> :sswitch_9
        -0x4b8807f5 -> :sswitch_8
        -0xe70d730 -> :sswitch_7
        -0xd59d8cd -> :sswitch_6
        0x124be2c2 -> :sswitch_5
        0x1f91b402 -> :sswitch_4
        0x28ce5422 -> :sswitch_3
        0x2c2c84fa -> :sswitch_2
        0x2d7a3629 -> :sswitch_1
        0x506afbde -> :sswitch_0
    .end sparse-switch
.end method


# virtual methods
.method public final a(LeC1;LeC1;I)V
    .locals 8

    check-cast p2, LfC1;

    invoke-virtual {p2}, LfC1;->n()LZ51;

    move-result-object v0

    sget-object v1, LZ51;->a:LZ51;

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-eq v0, v1, :cond_0

    move v0, v3

    goto :goto_0

    :cond_0
    move v0, v2

    :goto_0
    invoke-static {v0}, LR81;->k(Z)V

    move v0, v2

    :goto_1
    invoke-virtual {p2}, LfC1;->m()I

    move-result v1

    if-ge v0, v1, :cond_5

    invoke-virtual {p2, v0}, LfC1;->l(I)LfC1;

    move-result-object v1

    iget-object v4, v1, LfC1;->l:LfC1;

    if-nez v4, :cond_1

    move v4, v3

    goto :goto_2

    :cond_1
    move v4, v2

    :goto_2
    invoke-static {v4}, LR81;->k(Z)V

    move-object v4, p1

    check-cast v4, LfC1;

    iget-object v5, v4, LfC1;->m:Ljava/util/ArrayList;

    if-nez v5, :cond_2

    move v5, v2

    goto :goto_3

    :cond_2
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    move-result v5

    :goto_3
    invoke-virtual {v1}, LfC1;->n()LZ51;

    move-result-object v6

    sget-object v7, LZ51;->c:LZ51;

    if-ne v6, v7, :cond_3

    invoke-virtual {p0, v4, v1, p3}, LO61;->a(LeC1;LeC1;I)V

    goto :goto_4

    :cond_3
    invoke-virtual {p0, v4, v1, p3}, LO61;->b(LeC1;LeC1;I)V

    :goto_4
    iget-object v1, v4, LfC1;->m:Ljava/util/ArrayList;

    if-nez v1, :cond_4

    move v1, v2

    goto :goto_5

    :cond_4
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v1

    :goto_5
    sub-int/2addr v1, v5

    add-int/2addr p3, v1

    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    :cond_5
    return-void
.end method

.method public final b(LeC1;LeC1;I)V
    .locals 12

    move-object v0, p1

    check-cast v0, LfC1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-object v1, p2

    check-cast v1, LfC1;

    invoke-virtual {v0}, LfC1;->n()LZ51;

    move-result-object v2

    sget-object v3, LZ51;->a:LZ51;

    const/4 v4, 0x0

    const/4 v5, 0x1

    if-ne v2, v3, :cond_0

    move v2, v5

    goto :goto_0

    :cond_0
    move v2, v4

    :goto_0
    invoke-static {v2}, LR81;->k(Z)V

    invoke-virtual {v1}, LfC1;->n()LZ51;

    move-result-object v2

    sget-object v6, LZ51;->c:LZ51;

    if-eq v2, v6, :cond_1

    move v4, v5

    :cond_1
    invoke-static {v4}, LR81;->k(Z)V

    iget-object v2, v0, LfC1;->m:Ljava/util/ArrayList;

    if-nez v2, :cond_2

    new-instance v2, Ljava/util/ArrayList;

    const/4 v4, 0x4

    invoke-direct {v2, v4}, Ljava/util/ArrayList;-><init>(I)V

    iput-object v2, v0, LfC1;->m:Ljava/util/ArrayList;

    :cond_2
    iget-object v2, v0, LfC1;->m:Ljava/util/ArrayList;

    invoke-virtual {v2, p3, v1}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    iput-object v0, v1, LfC1;->l:LfC1;

    iget v8, v0, LfC1;->a:I

    new-instance v0, Lin2;

    move-object v1, p2

    check-cast v1, LfC1;

    iget v2, v1, LfC1;->a:I

    invoke-direct {v0, v2, p3}, Lin2;-><init>(II)V

    filled-new-array {v0}, [Lin2;

    move-result-object v10

    iget-object v7, p0, LO61;->a:Lei2;

    iget-object v0, v7, Lei2;->h:Ljava/util/ArrayList;

    new-instance v6, LPh2;

    const/4 v9, 0x0

    move-object v11, v9

    invoke-direct/range {v6 .. v11}, LPh2;-><init>(Lei2;I[I[Lin2;[I)V

    invoke-virtual {v0, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v1}, LfC1;->n()LZ51;

    move-result-object v0

    if-eq v0, v3, :cond_3

    add-int/2addr p3, v5

    invoke-virtual {p0, p1, p2, p3}, LO61;->a(LeC1;LeC1;I)V

    :cond_3
    return-void
.end method

.method public final c(LeC1;LeC1;I)V
    .locals 4

    move-object v0, p1

    check-cast v0, LfC1;

    invoke-virtual {v0, p3}, LfC1;->l(I)LfC1;

    move-result-object p3

    invoke-virtual {v0, p3}, LfC1;->o(LfC1;)I

    move-result p3

    invoke-virtual {v0}, LfC1;->n()LZ51;

    move-result-object v0

    sget-object v1, LZ51;->a:LZ51;

    if-eq v0, v1, :cond_4

    :goto_0
    check-cast p1, LfC1;

    invoke-virtual {p1}, LfC1;->n()LZ51;

    move-result-object v0

    sget-object v1, LZ51;->a:LZ51;

    if-eq v0, v1, :cond_2

    iget-object v0, p1, LfC1;->h:LfC1;

    if-nez v0, :cond_0

    const/4 p1, 0x0

    goto :goto_2

    :cond_0
    invoke-virtual {p1}, LfC1;->n()LZ51;

    move-result-object v1

    sget-object v2, LZ51;->b:LZ51;

    if-ne v1, v2, :cond_1

    const/4 v1, 0x1

    goto :goto_1

    :cond_1
    const/4 v1, 0x0

    :goto_1
    add-int/2addr p3, v1

    invoke-virtual {v0, p1}, LfC1;->o(LfC1;)I

    move-result p1

    add-int/2addr p3, p1

    move-object p1, v0

    goto :goto_0

    :cond_2
    new-instance v0, Ldm;

    const/16 v1, 0xc

    invoke-direct {v0, p1, p3, v1}, Ldm;-><init>(Ljava/lang/Object;II)V

    move-object p1, v0

    :goto_2
    if-nez p1, :cond_3

    return-void

    :cond_3
    iget-object p3, p1, Ldm;->c:Ljava/lang/Object;

    check-cast p3, LfC1;

    iget p1, p1, Ldm;->b:I

    move-object v3, p3

    move p3, p1

    move-object p1, v3

    :cond_4
    check-cast p2, LfC1;

    invoke-virtual {p2}, LfC1;->n()LZ51;

    move-result-object v0

    sget-object v1, LZ51;->c:LZ51;

    if-eq v0, v1, :cond_5

    invoke-virtual {p0, p1, p2, p3}, LO61;->b(LeC1;LeC1;I)V

    return-void

    :cond_5
    invoke-virtual {p0, p1, p2, p3}, LO61;->a(LeC1;LeC1;I)V

    return-void
.end method

.method public final d(LeC1;)V
    .locals 6

    move-object v0, p1

    check-cast v0, LfC1;

    iget v1, v0, LfC1;->a:I

    iget-object v2, p0, LO61;->c:Landroid/util/SparseBooleanArray;

    invoke-virtual {v2, v1}, Landroid/util/SparseBooleanArray;->get(I)Z

    move-result v3

    if-eqz v3, :cond_0

    return-void

    :cond_0
    const/4 v3, 0x1

    invoke-virtual {v2, v1, v3}, Landroid/util/SparseBooleanArray;->put(IZ)V

    iget-object v1, v0, LfC1;->h:LfC1;

    iget v2, v0, LfC1;->n:I

    iget v0, v0, LfC1;->o:I

    :goto_0
    if-eqz v1, :cond_2

    iget-object v3, v1, LfC1;->u:Lcom/facebook/yoga/YogaNodeJNIBase;

    invoke-virtual {v1}, LfC1;->n()LZ51;

    move-result-object v4

    sget-object v5, LZ51;->a:LZ51;

    if-eq v4, v5, :cond_2

    invoke-interface {v1}, LeC1;->e()Z

    move-result v4

    if-nez v4, :cond_1

    invoke-virtual {v3}, Lcom/facebook/yoga/YogaNodeJNIBase;->e()F

    move-result v4

    invoke-static {v4}, Ljava/lang/Math;->round(F)I

    move-result v4

    add-int/2addr v4, v2

    invoke-virtual {v3}, Lcom/facebook/yoga/YogaNodeJNIBase;->f()F

    move-result v2

    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    move-result v2

    add-int/2addr v2, v0

    move v0, v2

    move v2, v4

    :cond_1
    iget-object v1, v1, LfC1;->h:LfC1;

    goto :goto_0

    :cond_2
    invoke-virtual {p0, p1, v2, v0}, LO61;->e(LeC1;II)V

    return-void
.end method

.method public final e(LeC1;II)V
    .locals 10

    check-cast p1, LfC1;

    invoke-virtual {p1}, LfC1;->n()LZ51;

    move-result-object v0

    sget-object v1, LZ51;->c:LZ51;

    if-eq v0, v1, :cond_1

    iget-object v0, p1, LfC1;->l:LfC1;

    if-eqz v0, :cond_1

    iget v4, p1, LfC1;->a:I

    iget-object v1, p1, LfC1;->i:LUy1;

    if-eqz v1, :cond_0

    move-object v0, v1

    :cond_0
    iget v3, v0, LfC1;->a:I

    iget v7, p1, LfC1;->p:I

    iget v8, p1, LfC1;->q:I

    iget-object p1, p1, LfC1;->u:Lcom/facebook/yoga/YogaNodeJNIBase;

    invoke-virtual {p1}, Lcom/facebook/yoga/YogaNodeJNIBase;->a()LZv2;

    move-result-object v9

    iget-object v2, p0, LO61;->a:Lei2;

    iget-object p1, v2, Lei2;->h:Ljava/util/ArrayList;

    new-instance v1, Lbi2;

    move v5, p2

    move v6, p3

    invoke-direct/range {v1 .. v9}, Lbi2;-><init>(Lei2;IIIIIILZv2;)V

    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void

    :cond_1
    move v5, p2

    move v6, p3

    const/4 p2, 0x0

    :goto_0
    invoke-virtual {p1}, LfC1;->m()I

    move-result p3

    if-ge p2, p3, :cond_3

    invoke-virtual {p1, p2}, LfC1;->l(I)LfC1;

    move-result-object p3

    iget v0, p3, LfC1;->a:I

    iget-object v1, p0, LO61;->c:Landroid/util/SparseBooleanArray;

    invoke-virtual {v1, v0}, Landroid/util/SparseBooleanArray;->get(I)Z

    move-result v2

    if-eqz v2, :cond_2

    goto :goto_1

    :cond_2
    const/4 v2, 0x1

    invoke-virtual {v1, v0, v2}, Landroid/util/SparseBooleanArray;->put(IZ)V

    iget v0, p3, LfC1;->n:I

    iget v1, p3, LfC1;->o:I

    add-int/2addr v0, v5

    add-int/2addr v1, v6

    invoke-virtual {p0, p3, v0, v1}, LO61;->e(LeC1;II)V

    :goto_1
    add-int/lit8 p2, p2, 0x1

    goto :goto_0

    :cond_3
    return-void
.end method

.method public final g(LeC1;Z)V
    .locals 10

    check-cast p1, LfC1;

    invoke-virtual {p1}, LfC1;->n()LZ51;

    move-result-object v0

    sget-object v1, LZ51;->a:LZ51;

    const/4 v2, 0x1

    if-eq v0, v1, :cond_0

    invoke-virtual {p1}, LfC1;->m()I

    move-result v0

    sub-int/2addr v0, v2

    :goto_0
    if-ltz v0, :cond_0

    invoke-virtual {p1, v0}, LfC1;->l(I)LfC1;

    move-result-object v1

    invoke-virtual {p0, v1, p2}, LO61;->g(LeC1;Z)V

    add-int/lit8 v0, v0, -0x1

    goto :goto_0

    :cond_0
    iget-object v0, p1, LfC1;->l:LfC1;

    if-eqz v0, :cond_2

    iget-object v1, v0, LfC1;->m:Ljava/util/ArrayList;

    invoke-static {v1}, LR81;->m(Ljava/lang/Object;)V

    iget-object v1, v0, LfC1;->m:Ljava/util/ArrayList;

    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->indexOf(Ljava/lang/Object;)I

    move-result v1

    iget-object v3, v0, LfC1;->m:Ljava/util/ArrayList;

    invoke-static {v3}, LR81;->m(Ljava/lang/Object;)V

    iget-object v3, v0, LfC1;->m:Ljava/util/ArrayList;

    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LfC1;

    const/4 v8, 0x0

    iput-object v8, v3, LfC1;->l:LfC1;

    iget v6, v0, LfC1;->a:I

    filled-new-array {v1}, [I

    move-result-object v7

    if-eqz p2, :cond_1

    new-array p2, v2, [I

    const/4 v0, 0x0

    iget p1, p1, LfC1;->a:I

    aput p1, p2, v0

    move-object v9, p2

    goto :goto_1

    :cond_1
    move-object v9, v8

    :goto_1
    iget-object v5, p0, LO61;->a:Lei2;

    iget-object p1, v5, Lei2;->h:Ljava/util/ArrayList;

    new-instance v4, LPh2;

    invoke-direct/range {v4 .. v9}, LPh2;-><init>(Lei2;I[I[Lin2;[I)V

    invoke-virtual {p1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_2
    return-void
.end method

.method public final h(LeC1;LiC1;)V
    .locals 8

    move-object v0, p1

    check-cast v0, LfC1;

    iget-object v1, v0, LfC1;->h:LfC1;

    const/4 v2, 0x0

    if-nez v1, :cond_0

    invoke-virtual {v0, v2}, LfC1;->A(Z)V

    return-void

    :cond_0
    move-object v3, p1

    check-cast v3, LfC1;

    iget-object v4, v1, LfC1;->g:Ljava/util/ArrayList;

    if-nez v4, :cond_1

    const/4 v3, -0x1

    goto :goto_0

    :cond_1
    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->indexOf(Ljava/lang/Object;)I

    move-result v3

    :goto_0
    invoke-virtual {v1, v3}, LfC1;->v(I)LfC1;

    invoke-virtual {p0, p1, v2}, LO61;->g(LeC1;Z)V

    invoke-virtual {v0, v2}, LfC1;->A(Z)V

    iget-object v4, v0, LfC1;->d:LS92;

    invoke-static {v4}, LR81;->m(Ljava/lang/Object;)V

    iget v5, v0, LfC1;->a:I

    iget-object v6, v0, LfC1;->b:Ljava/lang/String;

    invoke-static {v6}, LR81;->m(Ljava/lang/Object;)V

    iget-object v7, p0, LO61;->a:Lei2;

    invoke-virtual {v7, v4, v5, v6, p2}, Lei2;->b(LS92;ILjava/lang/String;LiC1;)V

    invoke-interface {v1, p1, v3}, LeC1;->h(LeC1;I)V

    invoke-virtual {p0, v1, p1, v3}, LO61;->c(LeC1;LeC1;I)V

    move v1, v2

    :goto_1
    invoke-virtual {v0}, LfC1;->m()I

    move-result v3

    if-ge v1, v3, :cond_2

    invoke-virtual {v0, v1}, LfC1;->l(I)LfC1;

    move-result-object v3

    invoke-virtual {p0, p1, v3, v1}, LO61;->c(LeC1;LeC1;I)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :cond_2
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v3, "Transitioning LayoutOnlyView - tag: "

    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v3, v0, LfC1;->a:I

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v3, " - rootTag: "

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v3, v0, LfC1;->c:I

    const/4 v4, 0x1

    if-eqz v3, :cond_3

    move v3, v4

    goto :goto_2

    :cond_3
    move v3, v2

    :goto_2
    invoke-static {v3}, LR81;->k(Z)V

    iget v3, v0, LfC1;->c:I

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v3, " - hasProps: "

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    if-eqz p2, :cond_4

    move p2, v4

    goto :goto_3

    :cond_4
    move p2, v2

    :goto_3
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string p2, " - tagsWithLayout.size: "

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p2, p0, LO61;->c:Landroid/util/SparseBooleanArray;

    invoke-virtual {p2}, Landroid/util/SparseBooleanArray;->size()I

    move-result v3

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v3, "NativeViewHierarchyOptimizer"

    invoke-static {v3, v1}, Lv50;->k(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {p2}, Landroid/util/SparseBooleanArray;->size()I

    move-result v1

    if-nez v1, :cond_5

    goto :goto_4

    :cond_5
    move v4, v2

    :goto_4
    invoke-static {v4}, LR81;->k(Z)V

    invoke-virtual {p0, p1}, LO61;->d(LeC1;)V

    :goto_5
    invoke-virtual {v0}, LfC1;->m()I

    move-result p1

    if-ge v2, p1, :cond_6

    invoke-virtual {v0, v2}, LfC1;->l(I)LfC1;

    move-result-object p1

    invoke-virtual {p0, p1}, LO61;->d(LeC1;)V

    add-int/lit8 v2, v2, 0x1

    goto :goto_5

    :cond_6
    invoke-virtual {p2}, Landroid/util/SparseBooleanArray;->clear()V

    return-void
.end method
