.class public final LCy0;
.super Lwl2;
.source "SourceFile"


# static fields
.field public static final p:Ljava/util/regex/Pattern;


# instance fields
.field public final h:[D

.field public final i:Ljava/lang/Object;

.field public final j:LAy0;

.field public final k:Ljava/lang/String;

.field public final l:Ljava/lang/String;

.field public final m:Ljava/lang/String;

.field public n:Lwl2;

.field public o:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const-string v0, "[+-]?(\\d+\\.?\\d*|\\.\\d+)([eE][+-]?\\d+)?"

    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v0

    const-string v1, "compile(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    sput-object v0, LCy0;->p:Ljava/util/regex/Pattern;

    return-void
.end method

.method public constructor <init>(Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 14

    const/4 v0, 0x0

    invoke-direct {p0, v0}, Lwl2;-><init>(Lcom/facebook/react/bridge/ReadableMap;)V

    const-string v1, "inputRange"

    invoke-interface {p1, v1}, Lcom/facebook/react/bridge/ReadableMap;->getArray(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableArray;

    move-result-object v1

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    invoke-interface {v1}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    move-result v3

    new-array v4, v3, [D

    move v5, v2

    :goto_0
    if-ge v5, v3, :cond_1

    invoke-interface {v1, v5}, Lcom/facebook/react/bridge/ReadableArray;->getDouble(I)D

    move-result-wide v6

    aput-wide v6, v4, v5

    add-int/lit8 v5, v5, 0x1

    goto :goto_0

    :cond_0
    new-array v4, v2, [D

    :cond_1
    iput-object v4, p0, LCy0;->h:[D

    const-string v1, "extrapolateLeft"

    invoke-interface {p1, v1}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, LCy0;->l:Ljava/lang/String;

    const-string v1, "extrapolateRight"

    invoke-interface {p1, v1}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, LCy0;->m:Ljava/lang/String;

    const-string v1, "outputRange"

    invoke-interface {p1, v1}, Lcom/facebook/react/bridge/ReadableMap;->getArray(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableArray;

    move-result-object v1

    const-string v3, "outputType"

    invoke-interface {p1, v3}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const-string v3, "color"

    invoke-virtual {v3, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_4

    sget-object p1, LAy0;->b:LAy0;

    iput-object p1, p0, LCy0;->j:LAy0;

    if-eqz v1, :cond_2

    invoke-interface {v1}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    move-result p1

    new-array v0, p1, [I

    :goto_1
    if-ge v2, p1, :cond_3

    invoke-interface {v1, v2}, Lcom/facebook/react/bridge/ReadableArray;->getInt(I)I

    move-result v3

    aput v3, v0, v2

    add-int/lit8 v2, v2, 0x1

    goto :goto_1

    :cond_2
    new-array v0, v2, [I

    :cond_3
    iput-object v0, p0, LCy0;->i:Ljava/lang/Object;

    return-void

    :cond_4
    if-eqz v1, :cond_5

    invoke-interface {v1, v2}, Lcom/facebook/react/bridge/ReadableArray;->getType(I)Lcom/facebook/react/bridge/ReadableType;

    move-result-object v0

    :cond_5
    sget-object p1, Lcom/facebook/react/bridge/ReadableType;->String:Lcom/facebook/react/bridge/ReadableType;

    if-ne v0, p1, :cond_c

    sget-object p1, LAy0;->c:LAy0;

    iput-object p1, p0, LCy0;->j:LAy0;

    invoke-interface {v1}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    move-result p1

    new-array v0, p1, [[D

    invoke-interface {v1, v2}, Lcom/facebook/react/bridge/ReadableArray;->getString(I)Ljava/lang/String;

    move-result-object v3

    const-string v4, ""

    if-nez v3, :cond_6

    move-object v3, v4

    :cond_6
    sget-object v5, LCy0;->p:Ljava/util/regex/Pattern;

    invoke-virtual {v5, v3}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v3

    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    :goto_2
    invoke-virtual {v3}, Ljava/util/regex/Matcher;->find()Z

    move-result v7

    const-string v8, "group(...)"

    if-eqz v7, :cond_7

    invoke-virtual {v3}, Ljava/util/regex/Matcher;->group()Ljava/lang/String;

    move-result-object v7

    invoke-static {v7, v8}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v7}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    move-result-wide v7

    invoke-static {v7, v8}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v7

    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_7
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    move-result v3

    new-array v7, v3, [D

    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    move-result v9

    move v10, v2

    :goto_3
    if-ge v10, v9, :cond_8

    invoke-virtual {v6, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/lang/Number;

    invoke-virtual {v11}, Ljava/lang/Number;->doubleValue()D

    move-result-wide v11

    aput-wide v11, v7, v10

    add-int/lit8 v10, v10, 0x1

    goto :goto_3

    :cond_8
    aput-object v7, v0, v2

    const/4 v6, 0x1

    :goto_4
    if-ge v6, p1, :cond_b

    new-array v7, v3, [D

    invoke-interface {v1, v6}, Lcom/facebook/react/bridge/ReadableArray;->getString(I)Ljava/lang/String;

    move-result-object v9

    if-nez v9, :cond_9

    move-object v9, v4

    :cond_9
    invoke-virtual {v5, v9}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v9

    move v10, v2

    :goto_5
    invoke-virtual {v9}, Ljava/util/regex/Matcher;->find()Z

    move-result v11

    if-eqz v11, :cond_a

    if-ge v10, v3, :cond_a

    add-int/lit8 v11, v10, 0x1

    invoke-virtual {v9}, Ljava/util/regex/Matcher;->group()Ljava/lang/String;

    move-result-object v12

    invoke-static {v12, v8}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v12}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    move-result-wide v12

    aput-wide v12, v7, v10

    move v10, v11

    goto :goto_5

    :cond_a
    aput-object v7, v0, v6

    add-int/lit8 v6, v6, 0x1

    goto :goto_4

    :cond_b
    iput-object v0, p0, LCy0;->i:Ljava/lang/Object;

    invoke-interface {v1, v2}, Lcom/facebook/react/bridge/ReadableArray;->getString(I)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LCy0;->k:Ljava/lang/String;

    return-void

    :cond_c
    sget-object p1, LAy0;->a:LAy0;

    iput-object p1, p0, LCy0;->j:LAy0;

    if-eqz v1, :cond_d

    invoke-interface {v1}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    move-result p1

    new-array v0, p1, [D

    :goto_6
    if-ge v2, p1, :cond_e

    invoke-interface {v1, v2}, Lcom/facebook/react/bridge/ReadableArray;->getDouble(I)D

    move-result-wide v3

    aput-wide v3, v0, v2

    add-int/lit8 v2, v2, 0x1

    goto :goto_6

    :cond_d
    new-array v0, v2, [D

    :cond_e
    iput-object v0, p0, LCy0;->i:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final a(LDc;)V
    .locals 1

    iget-object v0, p0, LCy0;->n:Lwl2;

    if-nez v0, :cond_1

    instance-of v0, p1, Lwl2;

    if-eqz v0, :cond_0

    check-cast p1, Lwl2;

    iput-object p1, p0, LCy0;->n:Lwl2;

    return-void

    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "Parent is of an invalid type"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Parent already attached"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final b(LDc;)V
    .locals 1

    iget-object v0, p0, LCy0;->n:Lwl2;

    if-ne p1, v0, :cond_0

    const/4 p1, 0x0

    iput-object p1, p0, LCy0;->n:Lwl2;

    return-void

    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "Invalid parent node provided"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final c()Ljava/lang/String;
    .locals 4

    iget v0, p0, LDc;->d:I

    invoke-super {p0}, Lwl2;->c()Ljava/lang/String;

    move-result-object v1

    const-string v2, "InterpolationAnimatedNode["

    const-string v3, "] super: "

    invoke-static {v0, v2, v3, v1}, LxM;->c(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final d()V
    .locals 22

    move-object/from16 v0, p0

    iget-object v1, v0, LCy0;->n:Lwl2;

    if-eqz v1, :cond_9

    invoke-virtual {v1}, Lwl2;->f()D

    move-result-wide v2

    iget-object v1, v0, LCy0;->j:LAy0;

    if-nez v1, :cond_0

    const/4 v1, -0x1

    goto :goto_0

    :cond_0
    sget-object v4, LBy0;->a:[I

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    aget v1, v4, v1

    :goto_0
    const-string v4, "inputRange"

    iget-object v5, v0, LCy0;->i:Ljava/lang/Object;

    iget-object v14, v0, LCy0;->h:[D

    const/4 v6, 0x1

    if-eq v1, v6, :cond_8

    const/4 v6, 0x2

    if-eq v1, v6, :cond_4

    const/4 v6, 0x3

    if-eq v1, v6, :cond_1

    goto/16 :goto_4

    :cond_1
    iget-object v1, v0, LCy0;->k:Ljava/lang/String;

    if-eqz v1, :cond_9

    const-string v6, "null cannot be cast to non-null type kotlin.Array<kotlin.DoubleArray>"

    invoke-static {v5, v6}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v15, v5

    check-cast v15, [[D

    invoke-static {v14, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v2, v3, v14}, LyV0;->j(D[D)I

    move-result v16

    new-instance v4, Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v5

    invoke-direct {v4, v5}, Ljava/lang/StringBuffer;-><init>(I)V

    sget-object v5, LCy0;->p:Ljava/util/regex/Pattern;

    invoke-virtual {v5, v1}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v1

    const/4 v5, 0x0

    :goto_1
    invoke-virtual {v1}, Ljava/util/regex/Matcher;->find()Z

    move-result v6

    if-eqz v6, :cond_3

    aget-object v6, v15, v16

    array-length v7, v6

    if-ge v5, v7, :cond_3

    aget-wide v7, v14, v16

    add-int/lit8 v9, v16, 0x1

    aget-wide v10, v14, v9

    aget-wide v12, v6, v5

    aget-object v6, v15, v9

    aget-wide v17, v6, v5

    move-object v6, v4

    move-wide/from16 v20, v7

    move v7, v5

    move-wide/from16 v4, v20

    move-wide v8, v12

    iget-object v12, v0, LCy0;->l:Ljava/lang/String;

    iget-object v13, v0, LCy0;->m:Ljava/lang/String;

    move-object/from16 v19, v15

    move-object v15, v6

    move-wide/from16 v20, v17

    move/from16 v17, v7

    move-wide v6, v10

    move-wide/from16 v10, v20

    invoke-static/range {v2 .. v13}, LyV0;->l(DDDDDLjava/lang/String;Ljava/lang/String;)D

    move-result-wide v4

    double-to-int v6, v4

    int-to-double v7, v6

    cmpg-double v7, v7, v4

    if-nez v7, :cond_2

    invoke-static {v6}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v4

    goto :goto_2

    :cond_2
    invoke-static {v4, v5}, Ljava/lang/String;->valueOf(D)Ljava/lang/String;

    move-result-object v4

    :goto_2
    invoke-virtual {v1, v15, v4}, Ljava/util/regex/Matcher;->appendReplacement(Ljava/lang/StringBuffer;Ljava/lang/String;)Ljava/util/regex/Matcher;

    add-int/lit8 v5, v17, 0x1

    move-object v4, v15

    move-object/from16 v15, v19

    goto :goto_1

    :cond_3
    move-object v15, v4

    invoke-virtual {v1, v15}, Ljava/util/regex/Matcher;->appendTail(Ljava/lang/StringBuffer;)Ljava/lang/StringBuffer;

    invoke-virtual {v15}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "toString(...)"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object v1, v0, LCy0;->o:Ljava/lang/Object;

    return-void

    :cond_4
    const-string v1, "null cannot be cast to non-null type kotlin.IntArray"

    invoke-static {v5, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v5, [I

    invoke-static {v14, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v2, v3, v14}, LyV0;->j(D[D)I

    move-result v1

    aget v4, v5, v1

    add-int/lit8 v6, v1, 0x1

    aget v5, v5, v6

    if-ne v4, v5, :cond_5

    goto :goto_3

    :cond_5
    aget-wide v7, v14, v1

    aget-wide v9, v14, v6

    cmpg-double v1, v7, v9

    if-nez v1, :cond_7

    cmpg-double v1, v2, v7

    if-gtz v1, :cond_6

    goto :goto_3

    :cond_6
    move v4, v5

    goto :goto_3

    :cond_7
    sub-double/2addr v2, v7

    sub-double/2addr v9, v7

    div-double/2addr v2, v9

    double-to-float v1, v2

    invoke-static {v1, v4, v5}, LVz;->b(FII)I

    move-result v4

    :goto_3
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    iput-object v1, v0, LCy0;->o:Ljava/lang/Object;

    return-void

    :cond_8
    const-string v1, "null cannot be cast to non-null type kotlin.DoubleArray"

    invoke-static {v5, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v5, [D

    invoke-static {v14, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v2, v3, v14}, LyV0;->j(D[D)I

    move-result v1

    aget-wide v6, v14, v1

    add-int/lit8 v4, v1, 0x1

    aget-wide v8, v14, v4

    aget-wide v10, v5, v1

    aget-wide v4, v5, v4

    iget-object v12, v0, LCy0;->l:Ljava/lang/String;

    iget-object v13, v0, LCy0;->m:Ljava/lang/String;

    move-wide/from16 v20, v10

    move-wide v10, v4

    move-wide v4, v6

    move-wide v6, v8

    move-wide/from16 v8, v20

    invoke-static/range {v2 .. v13}, LyV0;->l(DDDDDLjava/lang/String;Ljava/lang/String;)D

    move-result-wide v1

    iput-wide v1, v0, Lwl2;->e:D

    :cond_9
    :goto_4
    return-void
.end method

.method public final e()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, LCy0;->o:Ljava/lang/Object;

    return-object v0
.end method
