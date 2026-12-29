.class public abstract Lcom/facebook/react/uimanager/TransformHelper;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0013\n\u0000\n\u0002\u0010\u0007\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u00c6\u0002\u0018\u00002\u00020\u0001J:\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0008\u001a\u00020\u00062\u0008\u0010\t\u001a\u0004\u0018\u00010\u0002H\u0083 \u00a2\u0006\u0004\u0008\u000b\u0010\u000c\u00a8\u0006\r"
    }
    d2 = {
        "Lcom/facebook/react/uimanager/TransformHelper;",
        "",
        "Lcom/facebook/react/bridge/NativeArray;",
        "transforms",
        "",
        "result",
        "",
        "viewWidth",
        "viewHeight",
        "transformOrigin",
        "LTi2;",
        "nativeProcessTransform",
        "(Lcom/facebook/react/bridge/NativeArray;[DFFLcom/facebook/react/bridge/NativeArray;)V",
        "ReactAndroid_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final a:Lib;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lib;

    const/4 v1, 0x4

    invoke-direct {v0, v1}, Lib;-><init>(I)V

    sput-object v0, Lcom/facebook/react/uimanager/TransformHelper;->a:Lib;

    return-void
.end method

.method public static a(Lcom/facebook/react/bridge/ReadableMap;Ljava/lang/String;)D
    .locals 3

    invoke-interface {p0, p1}, Lcom/facebook/react/bridge/ReadableMap;->getType(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableType;

    move-result-object v0

    sget-object v1, Lcom/facebook/react/bridge/ReadableType;->String:Lcom/facebook/react/bridge/ReadableType;

    const/4 v2, 0x1

    if-ne v0, v1, :cond_2

    invoke-interface {p0, p1}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lbz0;->n(Ljava/lang/Object;)V

    const-string p1, "rad"

    const/4 v0, 0x0

    invoke-static {p0, p1, v0}, LE12;->k0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result p1

    const/4 v1, 0x3

    if-eqz p1, :cond_0

    invoke-static {v1, p0}, Lx12;->B0(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p0

    goto :goto_0

    :cond_0
    const-string p1, "deg"

    invoke-static {p0, p1, v0}, LE12;->k0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result p1

    if-eqz p1, :cond_1

    invoke-static {v1, p0}, Lx12;->B0(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p0

    move v2, v0

    :cond_1
    :goto_0
    invoke-static {p0}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    move-result-wide p0

    goto :goto_1

    :cond_2
    invoke-interface {p0, p1}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide p0

    :goto_1
    if-eqz v2, :cond_3

    return-wide p0

    :cond_3
    const-wide v0, 0x400921fb54442d18L    # Math.PI

    mul-double/2addr p0, v0

    const/16 v0, 0xb4

    int-to-double v0, v0

    div-double/2addr p0, v0

    return-wide p0
.end method

.method public static b(DLjava/lang/String;)D
    .locals 2

    :try_start_0
    const-string v0, "%"

    const/4 v1, 0x0

    invoke-static {p2, v0, v1}, LE12;->k0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    invoke-static {v0, p2}, Lx12;->B0(ILjava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    move-result-wide v0

    mul-double/2addr v0, p0

    const-wide/high16 p0, 0x4059000000000000L    # 100.0

    div-double/2addr v0, p0

    return-wide v0

    :cond_0
    invoke-static {p2}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    move-result-wide p0
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    return-wide p0

    :catch_0
    const-string p0, "Invalid translate value: "

    invoke-virtual {p0, p2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    const-string p1, "ReactNative"

    invoke-static {p1, p0}, Lv50;->s(Ljava/lang/String;Ljava/lang/String;)V

    const-wide/16 p0, 0x0

    return-wide p0
.end method

.method public static final c(Lcom/facebook/react/bridge/ReadableArray;[DFFLcom/facebook/react/bridge/ReadableArray;Z)V
    .locals 26

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move/from16 v2, p2

    move/from16 v3, p3

    move-object/from16 v4, p4

    const-string v5, "result"

    invoke-static {v1, v5}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v5, 0x1

    if-eqz p5, :cond_1

    sget-object v6, LZI;->f:LIA1;

    check-cast v6, LJA1;

    invoke-virtual {v6}, LJA1;->useNativeTransformHelperAndroid()Z

    move-result v6

    if-eqz v6, :cond_1

    instance-of v6, v0, Lcom/facebook/react/bridge/NativeArray;

    if-eqz v6, :cond_1

    if-nez v4, :cond_0

    move v6, v5

    goto :goto_0

    :cond_0
    instance-of v6, v4, Lcom/facebook/react/bridge/NativeArray;

    :goto_0
    if-eqz v6, :cond_1

    check-cast v0, Lcom/facebook/react/bridge/NativeArray;

    check-cast v4, Lcom/facebook/react/bridge/NativeArray;

    invoke-static {v0, v1, v2, v3, v4}, Lcom/facebook/react/uimanager/TransformHelper;->nativeProcessTransform(Lcom/facebook/react/bridge/NativeArray;[DFFLcom/facebook/react/bridge/NativeArray;)V

    return-void

    :cond_1
    sget-object v6, Lcom/facebook/react/uimanager/TransformHelper;->a:Lib;

    invoke-virtual {v6}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    move-result-object v6

    invoke-static {v6}, Lbz0;->n(Ljava/lang/Object;)V

    move-object v7, v6

    check-cast v7, [D

    invoke-static {v1}, Lpe0;->Q([D)V

    const/4 v6, 0x2

    const/4 v8, 0x0

    if-eqz v4, :cond_2

    const/4 v9, 0x0

    cmpg-float v10, v3, v9

    if-nez v10, :cond_3

    cmpg-float v9, v2, v9

    if-nez v9, :cond_3

    :cond_2
    move/from16 v20, v5

    move/from16 v19, v6

    move/from16 v21, v8

    const-wide/16 v16, 0x0

    goto/16 :goto_5

    :cond_3
    float-to-double v9, v2

    const-wide/high16 v11, 0x4000000000000000L    # 2.0

    div-double/2addr v9, v11

    move-wide/from16 v16, v11

    float-to-double v11, v3

    div-double v11, v11, v16

    const/4 v13, 0x3

    const-wide/16 v16, 0x0

    new-array v14, v13, [D

    aput-wide v9, v14, v8

    aput-wide v11, v14, v5

    aput-wide v16, v14, v6

    invoke-interface {v4}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    move-result v15

    invoke-static {v15, v13}, Ljava/lang/Math;->min(II)I

    move-result v15

    move v13, v8

    :goto_1
    if-ge v13, v15, :cond_9

    invoke-interface {v4, v13}, Lcom/facebook/react/bridge/ReadableArray;->getType(I)Lcom/facebook/react/bridge/ReadableType;

    move-result-object v19

    sget-object v20, LDd2;->a:[I

    invoke-virtual/range {v19 .. v19}, Ljava/lang/Enum;->ordinal()I

    move-result v19

    aget v8, v20, v19

    if-eq v8, v5, :cond_7

    if-eq v8, v6, :cond_5

    :cond_4
    move/from16 v19, v6

    goto :goto_4

    :cond_5
    if-eqz p5, :cond_4

    invoke-interface {v4, v13}, Lcom/facebook/react/bridge/ReadableArray;->getString(I)Ljava/lang/String;

    move-result-object v8

    invoke-static {v8}, Lbz0;->n(Ljava/lang/Object;)V

    move/from16 v19, v6

    const-string v6, "%"

    const/4 v5, 0x0

    invoke-static {v8, v6, v5}, LE12;->k0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v6

    if-eqz v6, :cond_8

    const/4 v5, 0x1

    invoke-static {v5, v8}, Lx12;->B0(ILjava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-static {v6}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    move-result-wide v5

    if-nez v13, :cond_6

    move v8, v2

    :goto_2
    move-wide/from16 v22, v5

    goto :goto_3

    :cond_6
    move v8, v3

    goto :goto_2

    :goto_3
    float-to-double v5, v8

    mul-double v5, v5, v22

    const-wide/high16 v22, 0x4059000000000000L    # 100.0

    div-double v5, v5, v22

    aput-wide v5, v14, v13

    goto :goto_4

    :cond_7
    move/from16 v19, v6

    invoke-interface {v4, v13}, Lcom/facebook/react/bridge/ReadableArray;->getDouble(I)D

    move-result-wide v5

    aput-wide v5, v14, v13

    :cond_8
    :goto_4
    add-int/lit8 v13, v13, 0x1

    move/from16 v6, v19

    const/4 v5, 0x1

    const/4 v8, 0x0

    goto :goto_1

    :cond_9
    move/from16 v19, v6

    neg-double v4, v9

    const/16 v21, 0x0

    aget-wide v8, v14, v21

    add-double/2addr v4, v8

    neg-double v8, v11

    const/16 v20, 0x1

    aget-wide v10, v14, v20

    add-double/2addr v8, v10

    aget-wide v10, v14, v19

    const/4 v6, 0x3

    new-array v6, v6, [D

    aput-wide v4, v6, v21

    aput-wide v8, v6, v20

    aput-wide v10, v6, v19

    goto :goto_6

    :goto_5
    const/4 v6, 0x0

    :goto_6
    if-eqz v6, :cond_a

    invoke-static {v7}, Lpe0;->Q([D)V

    aget-wide v8, v6, v21

    aget-wide v10, v6, v20

    aget-wide v12, v6, v19

    move/from16 v5, v21

    invoke-static/range {v7 .. v13}, Lpe0;->f([DDDD)V

    invoke-static {v1, v1, v7}, Lpe0;->H([D[D[D)V

    goto :goto_7

    :cond_a
    move/from16 v5, v21

    :goto_7
    invoke-interface {v0}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    move-result v4

    const/16 v14, 0x10

    if-ne v4, v14, :cond_d

    invoke-interface {v0, v5}, Lcom/facebook/react/bridge/ReadableArray;->getType(I)Lcom/facebook/react/bridge/ReadableType;

    move-result-object v4

    sget-object v8, Lcom/facebook/react/bridge/ReadableType;->Number:Lcom/facebook/react/bridge/ReadableType;

    if-ne v4, v8, :cond_d

    invoke-static {v7}, Lpe0;->Q([D)V

    invoke-interface {v0}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    move-result v2

    move v8, v5

    :goto_8
    if-ge v8, v2, :cond_b

    invoke-interface {v0, v8}, Lcom/facebook/react/bridge/ReadableArray;->getDouble(I)D

    move-result-wide v3

    aput-wide v3, v7, v8

    add-int/lit8 v8, v8, 0x1

    goto :goto_8

    :cond_b
    invoke-static {v1, v1, v7}, Lpe0;->H([D[D[D)V

    :cond_c
    move/from16 v18, v5

    move-object/from16 p4, v6

    goto/16 :goto_17

    :cond_d
    invoke-interface {v0}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    move-result v4

    move v15, v5

    :goto_9
    if-ge v15, v4, :cond_c

    invoke-interface {v0, v15}, Lcom/facebook/react/bridge/ReadableArray;->getMap(I)Lcom/facebook/react/bridge/ReadableMap;

    move-result-object v8

    invoke-static {v8}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-interface {v8}, Lcom/facebook/react/bridge/ReadableMap;->keySetIterator()Lcom/facebook/react/bridge/ReadableMapKeySetIterator;

    move-result-object v9

    invoke-interface {v9}, Lcom/facebook/react/bridge/ReadableMapKeySetIterator;->nextKey()Ljava/lang/String;

    move-result-object v9

    invoke-static {v7}, Lpe0;->Q([D)V

    invoke-virtual {v9}, Ljava/lang/String;->hashCode()I

    move-result v10

    const/16 v11, 0xd

    const/16 v12, 0xc

    const/4 v13, 0x4

    const/16 v18, 0xa

    const/16 v21, 0x5

    sparse-switch v10, :sswitch_data_0

    :goto_a
    move/from16 v18, v5

    move-object/from16 p4, v6

    goto/16 :goto_14

    :sswitch_0
    const-string v10, "rotateZ"

    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_e

    goto :goto_a

    :cond_e
    move/from16 v18, v5

    move-object/from16 p4, v6

    goto/16 :goto_11

    :sswitch_1
    const-string v10, "rotateY"

    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_f

    goto :goto_a

    :cond_f
    invoke-static {v8, v9}, Lcom/facebook/react/uimanager/TransformHelper;->a(Lcom/facebook/react/bridge/ReadableMap;Ljava/lang/String;)D

    move-result-wide v8

    invoke-static {v8, v9}, Ljava/lang/Math;->cos(D)D

    move-result-wide v10

    aput-wide v10, v7, v5

    invoke-static {v8, v9}, Ljava/lang/Math;->sin(D)D

    move-result-wide v10

    neg-double v10, v10

    aput-wide v10, v7, v19

    const/16 v10, 0x8

    invoke-static {v8, v9}, Ljava/lang/Math;->sin(D)D

    move-result-wide v11

    aput-wide v11, v7, v10

    invoke-static {v8, v9}, Ljava/lang/Math;->cos(D)D

    move-result-wide v8

    aput-wide v8, v7, v18

    :goto_b
    move/from16 v18, v5

    move-object/from16 p4, v6

    goto/16 :goto_16

    :sswitch_2
    const-string v10, "rotateX"

    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_10

    goto :goto_a

    :cond_10
    invoke-static {v8, v9}, Lcom/facebook/react/uimanager/TransformHelper;->a(Lcom/facebook/react/bridge/ReadableMap;Ljava/lang/String;)D

    move-result-wide v8

    invoke-static {v8, v9}, Ljava/lang/Math;->cos(D)D

    move-result-wide v10

    aput-wide v10, v7, v21

    const/4 v10, 0x6

    invoke-static {v8, v9}, Ljava/lang/Math;->sin(D)D

    move-result-wide v11

    aput-wide v11, v7, v10

    invoke-static {v8, v9}, Ljava/lang/Math;->sin(D)D

    move-result-wide v10

    neg-double v10, v10

    const/16 v12, 0x9

    aput-wide v10, v7, v12

    invoke-static {v8, v9}, Ljava/lang/Math;->cos(D)D

    move-result-wide v8

    aput-wide v8, v7, v18

    goto :goto_b

    :sswitch_3
    const-string v10, "translate"

    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_11

    goto :goto_a

    :cond_11
    invoke-interface {v8, v9}, Lcom/facebook/react/bridge/ReadableMap;->getArray(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableArray;

    move-result-object v8

    invoke-static {v8}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-interface {v8, v5}, Lcom/facebook/react/bridge/ReadableArray;->getType(I)Lcom/facebook/react/bridge/ReadableType;

    move-result-object v9

    sget-object v10, Lcom/facebook/react/bridge/ReadableType;->String:Lcom/facebook/react/bridge/ReadableType;

    if-ne v9, v10, :cond_12

    if-eqz p5, :cond_12

    invoke-interface {v8, v5}, Lcom/facebook/react/bridge/ReadableArray;->getString(I)Ljava/lang/String;

    move-result-object v9

    invoke-static {v9}, Lbz0;->n(Ljava/lang/Object;)V

    float-to-double v11, v2

    invoke-static {v11, v12, v9}, Lcom/facebook/react/uimanager/TransformHelper;->b(DLjava/lang/String;)D

    move-result-wide v11

    :goto_c
    const/4 v9, 0x1

    goto :goto_d

    :cond_12
    invoke-interface {v8, v5}, Lcom/facebook/react/bridge/ReadableArray;->getDouble(I)D

    move-result-wide v11

    goto :goto_c

    :goto_d
    invoke-interface {v8, v9}, Lcom/facebook/react/bridge/ReadableArray;->getType(I)Lcom/facebook/react/bridge/ReadableType;

    move-result-object v13

    if-ne v13, v10, :cond_13

    if-eqz p5, :cond_13

    invoke-interface {v8, v9}, Lcom/facebook/react/bridge/ReadableArray;->getString(I)Ljava/lang/String;

    move-result-object v10

    invoke-static {v10}, Lbz0;->n(Ljava/lang/Object;)V

    move/from16 v18, v5

    move-object/from16 p4, v6

    float-to-double v5, v3

    invoke-static {v5, v6, v10}, Lcom/facebook/react/uimanager/TransformHelper;->b(DLjava/lang/String;)D

    move-result-wide v5

    goto :goto_e

    :cond_13
    move/from16 v18, v5

    move-object/from16 p4, v6

    invoke-interface {v8, v9}, Lcom/facebook/react/bridge/ReadableArray;->getDouble(I)D

    move-result-wide v5

    :goto_e
    invoke-interface {v8}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    move-result v9

    move/from16 v10, v19

    if-le v9, v10, :cond_14

    invoke-interface {v8, v10}, Lcom/facebook/react/bridge/ReadableArray;->getDouble(I)D

    move-result-wide v8

    move-wide/from16 v24, v11

    move-wide v12, v8

    move-wide/from16 v8, v24

    :goto_f
    move-wide v10, v5

    goto :goto_10

    :cond_14
    move-wide v8, v11

    move-wide/from16 v12, v16

    goto :goto_f

    :goto_10
    invoke-static/range {v7 .. v13}, Lpe0;->f([DDDD)V

    goto/16 :goto_16

    :sswitch_4
    move/from16 v18, v5

    move-object/from16 p4, v6

    const-string v5, "perspective"

    invoke-virtual {v9, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_15

    goto/16 :goto_14

    :cond_15
    invoke-interface {v8, v9}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v5

    const/4 v8, -0x1

    int-to-double v8, v8

    div-double/2addr v8, v5

    const/16 v5, 0xb

    aput-wide v8, v7, v5

    goto/16 :goto_16

    :sswitch_5
    move/from16 v18, v5

    move-object/from16 p4, v6

    const-string v5, "skewY"

    invoke-virtual {v9, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_16

    goto/16 :goto_14

    :cond_16
    invoke-static {v8, v9}, Lcom/facebook/react/uimanager/TransformHelper;->a(Lcom/facebook/react/bridge/ReadableMap;Ljava/lang/String;)D

    move-result-wide v5

    invoke-static {v5, v6}, Ljava/lang/Math;->tan(D)D

    move-result-wide v5

    const/16 v20, 0x1

    aput-wide v5, v7, v20

    goto/16 :goto_16

    :sswitch_6
    move/from16 v18, v5

    move-object/from16 p4, v6

    const-string v5, "skewX"

    invoke-virtual {v9, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_17

    goto/16 :goto_14

    :cond_17
    invoke-static {v8, v9}, Lcom/facebook/react/uimanager/TransformHelper;->a(Lcom/facebook/react/bridge/ReadableMap;Ljava/lang/String;)D

    move-result-wide v5

    invoke-static {v5, v6}, Ljava/lang/Math;->tan(D)D

    move-result-wide v5

    aput-wide v5, v7, v13

    goto/16 :goto_16

    :sswitch_7
    move/from16 v18, v5

    move-object/from16 p4, v6

    const-string v5, "scale"

    invoke-virtual {v9, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_18

    goto/16 :goto_14

    :cond_18
    invoke-interface {v8, v9}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v5

    aput-wide v5, v7, v18

    aput-wide v5, v7, v21

    goto/16 :goto_16

    :sswitch_8
    move/from16 v18, v5

    move-object/from16 p4, v6

    const-string v5, "scaleY"

    invoke-virtual {v9, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_19

    goto/16 :goto_14

    :cond_19
    invoke-interface {v8, v9}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v5

    aput-wide v5, v7, v21

    goto/16 :goto_16

    :sswitch_9
    move/from16 v18, v5

    move-object/from16 p4, v6

    const-string v5, "scaleX"

    invoke-virtual {v9, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_1a

    goto/16 :goto_14

    :cond_1a
    invoke-interface {v8, v9}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v5

    aput-wide v5, v7, v18

    goto/16 :goto_16

    :sswitch_a
    move/from16 v18, v5

    move-object/from16 p4, v6

    const-string v5, "rotate"

    invoke-virtual {v9, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_1b

    goto/16 :goto_14

    :cond_1b
    :goto_11
    invoke-static {v8, v9}, Lcom/facebook/react/uimanager/TransformHelper;->a(Lcom/facebook/react/bridge/ReadableMap;Ljava/lang/String;)D

    move-result-wide v5

    invoke-static {v5, v6}, Ljava/lang/Math;->cos(D)D

    move-result-wide v8

    aput-wide v8, v7, v18

    invoke-static {v5, v6}, Ljava/lang/Math;->sin(D)D

    move-result-wide v8

    const/16 v20, 0x1

    aput-wide v8, v7, v20

    invoke-static {v5, v6}, Ljava/lang/Math;->sin(D)D

    move-result-wide v8

    neg-double v8, v8

    aput-wide v8, v7, v13

    invoke-static {v5, v6}, Ljava/lang/Math;->cos(D)D

    move-result-wide v5

    aput-wide v5, v7, v21

    goto/16 :goto_16

    :sswitch_b
    move/from16 v18, v5

    move-object/from16 p4, v6

    const-string v5, "matrix"

    invoke-virtual {v9, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_1c

    goto :goto_14

    :cond_1c
    invoke-interface {v8, v9}, Lcom/facebook/react/bridge/ReadableMap;->getArray(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableArray;

    move-result-object v5

    invoke-static {v5}, Lbz0;->n(Ljava/lang/Object;)V

    move/from16 v8, v18

    :goto_12
    if-ge v8, v14, :cond_21

    invoke-interface {v5, v8}, Lcom/facebook/react/bridge/ReadableArray;->getDouble(I)D

    move-result-wide v9

    aput-wide v9, v7, v8

    add-int/lit8 v8, v8, 0x1

    goto :goto_12

    :sswitch_c
    move/from16 v18, v5

    move-object/from16 p4, v6

    const-string v5, "translateY"

    invoke-virtual {v9, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_1d

    goto :goto_14

    :cond_1d
    invoke-interface {v8, v9}, Lcom/facebook/react/bridge/ReadableMap;->getType(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableType;

    move-result-object v5

    sget-object v6, Lcom/facebook/react/bridge/ReadableType;->String:Lcom/facebook/react/bridge/ReadableType;

    if-ne v5, v6, :cond_1e

    if-eqz p5, :cond_1e

    invoke-interface {v8, v9}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, Lbz0;->n(Ljava/lang/Object;)V

    float-to-double v8, v3

    invoke-static {v8, v9, v5}, Lcom/facebook/react/uimanager/TransformHelper;->b(DLjava/lang/String;)D

    move-result-wide v5

    goto :goto_13

    :cond_1e
    invoke-interface {v8, v9}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v5

    :goto_13
    aput-wide v16, v7, v12

    aput-wide v5, v7, v11

    goto :goto_16

    :sswitch_d
    move/from16 v18, v5

    move-object/from16 p4, v6

    const-string v5, "translateX"

    invoke-virtual {v9, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_1f

    :goto_14
    const-string v5, "Unsupported transform type: "

    invoke-virtual {v5, v9}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    const-string v6, "ReactNative"

    invoke-static {v6, v5}, Lv50;->s(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_16

    :cond_1f
    invoke-interface {v8, v9}, Lcom/facebook/react/bridge/ReadableMap;->getType(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableType;

    move-result-object v5

    sget-object v6, Lcom/facebook/react/bridge/ReadableType;->String:Lcom/facebook/react/bridge/ReadableType;

    if-ne v5, v6, :cond_20

    if-eqz p5, :cond_20

    invoke-interface {v8, v9}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, Lbz0;->n(Ljava/lang/Object;)V

    float-to-double v8, v2

    invoke-static {v8, v9, v5}, Lcom/facebook/react/uimanager/TransformHelper;->b(DLjava/lang/String;)D

    move-result-wide v5

    goto :goto_15

    :cond_20
    invoke-interface {v8, v9}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v5

    :goto_15
    aput-wide v5, v7, v12

    aput-wide v16, v7, v11

    :cond_21
    :goto_16
    invoke-static {v1, v1, v7}, Lpe0;->H([D[D[D)V

    add-int/lit8 v15, v15, 0x1

    move-object/from16 v6, p4

    move/from16 v5, v18

    const/16 v19, 0x2

    goto/16 :goto_9

    :goto_17
    if-eqz p4, :cond_22

    invoke-static {v7}, Lpe0;->Q([D)V

    aget-wide v2, p4, v18

    neg-double v8, v2

    const/16 v20, 0x1

    aget-wide v2, p4, v20

    neg-double v10, v2

    const/16 v19, 0x2

    aget-wide v2, p4, v19

    neg-double v12, v2

    invoke-static/range {v7 .. v13}, Lpe0;->f([DDDD)V

    invoke-static {v1, v1, v7}, Lpe0;->H([D[D[D)V

    :cond_22
    return-void

    :sswitch_data_0
    .sparse-switch
        -0x66a2c736 -> :sswitch_d
        -0x66a2c735 -> :sswitch_c
        -0x4072683f -> :sswitch_b
        -0x372522a5 -> :sswitch_a
        -0x3621dfb2 -> :sswitch_9
        -0x3621dfb1 -> :sswitch_8
        0x683094a -> :sswitch_7
        0x686bc8e -> :sswitch_6
        0x686bc8f -> :sswitch_5
        0xc653a3c -> :sswitch_4
        0x3ec0f14e -> :sswitch_3
        0x5280ce5d -> :sswitch_2
        0x5280ce5e -> :sswitch_1
        0x5280ce5f -> :sswitch_0
    .end sparse-switch
.end method

.method private static final native nativeProcessTransform(Lcom/facebook/react/bridge/NativeArray;[DFFLcom/facebook/react/bridge/NativeArray;)V
.end method
