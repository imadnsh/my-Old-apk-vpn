.class public final LKp1;
.super Ld20;
.source "SourceFile"


# static fields
.field public static final g:Luq1;


# instance fields
.field public a:Landroid/view/MotionEvent;

.field public b:Ljava/lang/String;

.field public c:S

.field public d:Ljava/util/List;

.field public e:LJp1;

.field public final f:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Luq1;

    const/4 v1, 0x6

    invoke-direct {v0, v1}, Luq1;-><init>(I)V

    sput-object v0, LKp1;->g:Luq1;

    return-void
.end method

.method public constructor <init>()V
    .locals 3

    invoke-direct {p0}, Ld20;-><init>()V

    const/4 v0, -0x1

    iput-short v0, p0, LKp1;->c:S

    sget-object v0, LOM0;->c:LOM0;

    new-instance v1, LfG;

    const/16 v2, 0x16

    invoke-direct {v1, p0, v2}, LfG;-><init>(Ljava/lang/Object;I)V

    invoke-static {v0, v1}, Ls81;->V(LOM0;Lte0;)Lkotlin/Lazy;

    move-result-object v0

    iput-object v0, p0, LKp1;->f:Ljava/lang/Object;

    return-void
.end method

.method public static final c(Ljava/lang/String;ILJp1;Landroid/view/MotionEvent;)LKp1;
    .locals 4

    sget-object v0, LKp1;->g:Luq1;

    invoke-virtual {v0}, Luq1;->b()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LKp1;

    if-nez v0, :cond_0

    new-instance v0, LKp1;

    invoke-direct {v0}, LKp1;-><init>()V

    :cond_0
    invoke-static {p3}, LR81;->m(Ljava/lang/Object;)V

    iget v1, p2, LJp1;->d:I

    invoke-virtual {p3}, Landroid/view/MotionEvent;->getEventTime()J

    move-result-wide v2

    invoke-virtual {v0, v1, p1, v2, v3}, Ld20;->init(IIJ)V

    iput-object p0, v0, LKp1;->b:Ljava/lang/String;

    invoke-static {p3}, Landroid/view/MotionEvent;->obtain(Landroid/view/MotionEvent;)Landroid/view/MotionEvent;

    move-result-object p0

    iput-object p0, v0, LKp1;->a:Landroid/view/MotionEvent;

    const/4 p0, 0x0

    iput-short p0, v0, LKp1;->c:S

    iput-object p2, v0, LKp1;->e:LJp1;

    return-object v0
.end method


# virtual methods
.method public final a()Ljava/util/List;
    .locals 5

    iget-object v0, p0, LKp1;->a:Landroid/view/MotionEvent;

    const-string v1, "Required value was null."

    if-eqz v0, :cond_5

    invoke-virtual {v0}, Landroid/view/MotionEvent;->getActionIndex()I

    move-result v0

    iget-object v2, p0, LKp1;->b:Ljava/lang/String;

    const/4 v3, 0x0

    if-eqz v2, :cond_4

    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v4

    sparse-switch v4, :sswitch_data_0

    goto/16 :goto_1

    :sswitch_0
    const-string v1, "topPointerOut"

    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    goto/16 :goto_1

    :sswitch_1
    const-string v0, "topPointerCancel"

    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_1

    :sswitch_2
    const-string v1, "topClick"

    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    goto :goto_1

    :sswitch_3
    const-string v1, "topPointerUp"

    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    goto :goto_1

    :sswitch_4
    const-string v1, "topPointerOver"

    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    goto :goto_1

    :sswitch_5
    const-string v0, "topPointerMove"

    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_1

    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iget-object v2, p0, LKp1;->a:Landroid/view/MotionEvent;

    if-eqz v2, :cond_2

    invoke-virtual {v2}, Landroid/view/MotionEvent;->getPointerCount()I

    move-result v1

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_1

    invoke-virtual {p0, v2}, LKp1;->b(I)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v3

    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    return-object v0

    :cond_2
    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :sswitch_6
    const-string v1, "topPointerDown"

    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    goto :goto_1

    :sswitch_7
    const-string v1, "topPointerLeave"

    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    goto :goto_1

    :sswitch_8
    const-string v1, "topPointerEnter"

    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    :goto_1
    return-object v3

    :cond_3
    invoke-virtual {p0, v0}, LKp1;->b(I)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    invoke-static {v0}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    return-object v0

    :cond_4
    const-string v0, "_eventName"

    invoke-static {v0}, Lbz0;->d0(Ljava/lang/String;)V

    throw v3

    :cond_5
    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :sswitch_data_0
    .sparse-switch
        -0x6a7c0b70 -> :sswitch_8
        -0x6a1dc391 -> :sswitch_7
        -0x4dc26016 -> :sswitch_6
        -0x4dbe48e7 -> :sswitch_5
        -0x4dbd47e4 -> :sswitch_4
        -0x3f7b441d -> :sswitch_3
        -0x3b225ecd -> :sswitch_2
        0x16d6f7c2 -> :sswitch_1
        0x5012ab06 -> :sswitch_0
    .end sparse-switch
.end method

.method public final b(I)Lcom/facebook/react/bridge/WritableMap;
    .locals 24

    move-object/from16 v0, p0

    move/from16 v1, p1

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v2

    const-string v3, "createMap(...)"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v3, v0, LKp1;->a:Landroid/view/MotionEvent;

    const-string v4, "Required value was null."

    if-eqz v3, :cond_25

    invoke-virtual {v3, v1}, Landroid/view/MotionEvent;->getPointerId(I)I

    move-result v5

    const-string v6, "pointerId"

    int-to-double v7, v5

    invoke-interface {v2, v6, v7, v8}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    invoke-virtual {v3, v1}, Landroid/view/MotionEvent;->getToolType(I)I

    move-result v6

    const-string v7, "mouse"

    const/4 v8, 0x3

    const-string v9, "touch"

    const/4 v10, 0x2

    const/4 v11, 0x1

    if-eq v6, v11, :cond_2

    if-eq v6, v10, :cond_1

    if-eq v6, v8, :cond_0

    const-string v6, ""

    goto :goto_0

    :cond_0
    move-object v6, v7

    goto :goto_0

    :cond_1
    const-string v6, "pen"

    goto :goto_0

    :cond_2
    move-object v6, v9

    :goto_0
    const-string v12, "pointerType"

    invoke-interface {v2, v12, v6}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v12, v0, LKp1;->b:Ljava/lang/String;

    const-string v14, "_eventName"

    if-eqz v12, :cond_24

    const-string v15, "topClick"

    invoke-static {v12, v15}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v12

    const-string v16, "eventState"

    const/4 v8, 0x0

    if-nez v12, :cond_6

    iget-object v12, v0, LKp1;->e:LJp1;

    if-eqz v12, :cond_5

    iget-object v12, v12, LJp1;->i:Ljava/util/HashSet;

    const/16 v17, 0x0

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    invoke-virtual {v12, v13}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v12

    if-nez v12, :cond_4

    iget-object v12, v0, LKp1;->e:LJp1;

    if-eqz v12, :cond_3

    iget v12, v12, LJp1;->a:I

    if-ne v5, v12, :cond_7

    goto :goto_1

    :cond_3
    invoke-static/range {v16 .. v16}, Lbz0;->d0(Ljava/lang/String;)V

    throw v17

    :cond_4
    :goto_1
    move v12, v11

    goto :goto_2

    :cond_5
    const/16 v17, 0x0

    invoke-static/range {v16 .. v16}, Lbz0;->d0(Ljava/lang/String;)V

    throw v17

    :cond_6
    const/16 v17, 0x0

    :cond_7
    move v12, v8

    :goto_2
    const-string v13, "isPrimary"

    invoke-interface {v2, v13, v12}, Lcom/facebook/react/bridge/WritableMap;->putBoolean(Ljava/lang/String;Z)V

    iget-object v12, v0, LKp1;->e:LJp1;

    if-eqz v12, :cond_23

    iget-object v12, v12, LJp1;->g:Ljava/util/HashMap;

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    invoke-virtual {v12, v13}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v12

    if-eqz v12, :cond_22

    check-cast v12, [F

    aget v13, v12, v8

    invoke-static {v13}, Lth0;->W(F)F

    move-result v13

    move/from16 v18, v11

    float-to-double v10, v13

    aget v12, v12, v18

    invoke-static {v12}, Lth0;->W(F)F

    move-result v12

    float-to-double v12, v12

    move/from16 v19, v8

    const-string v8, "clientX"

    invoke-interface {v2, v8, v10, v11}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    const-string v8, "clientY"

    invoke-interface {v2, v8, v12, v13}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    iget-object v8, v0, LKp1;->e:LJp1;

    if-eqz v8, :cond_21

    iget-object v8, v8, LJp1;->h:Ljava/util/HashMap;

    move/from16 v20, v5

    invoke-static/range {v20 .. v20}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-virtual {v8, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    if-eqz v5, :cond_20

    check-cast v5, [F

    aget v8, v5, v19

    invoke-static {v8}, Lth0;->W(F)F

    move-result v8

    move-object/from16 v21, v4

    move-object/from16 v22, v5

    float-to-double v4, v8

    aget v8, v22, v18

    invoke-static {v8}, Lth0;->W(F)F

    move-result v8

    move-object/from16 v22, v9

    float-to-double v8, v8

    move-object/from16 v23, v14

    const-string v14, "screenX"

    invoke-interface {v2, v14, v4, v5}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    const-string v4, "screenY"

    invoke-interface {v2, v4, v8, v9}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    const-string v4, "x"

    invoke-interface {v2, v4, v10, v11}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    const-string/jumbo v4, "y"

    invoke-interface {v2, v4, v12, v13}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    const-string v4, "pageX"

    invoke-interface {v2, v4, v10, v11}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    const-string v4, "pageY"

    invoke-interface {v2, v4, v12, v13}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    iget-object v4, v0, LKp1;->e:LJp1;

    if-eqz v4, :cond_1f

    iget-object v4, v4, LJp1;->e:Ljava/util/HashMap;

    invoke-static/range {v20 .. v20}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    if-eqz v4, :cond_1e

    check-cast v4, [F

    aget v5, v4, v19

    invoke-static {v5}, Lth0;->W(F)F

    move-result v5

    float-to-double v8, v5

    const-string v5, "offsetX"

    invoke-interface {v2, v5, v8, v9}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    aget v4, v4, v18

    invoke-static {v4}, Lth0;->W(F)F

    move-result v4

    float-to-double v4, v4

    const-string v8, "offsetY"

    invoke-interface {v2, v8, v4, v5}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    const-string v4, "target"

    invoke-virtual {v0}, Ld20;->getViewTag()I

    move-result v5

    invoke-interface {v2, v4, v5}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    invoke-virtual {v0}, Ld20;->getTimestampMs()J

    move-result-wide v4

    long-to-double v4, v4

    const-string v8, "timestamp"

    invoke-interface {v2, v8, v4, v5}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    const-string v4, "detail"

    move/from16 v5, v19

    invoke-interface {v2, v4, v5}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    const-string v4, "tiltX"

    const-wide/16 v8, 0x0

    invoke-interface {v2, v4, v8, v9}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    const-string v4, "tiltY"

    invoke-interface {v2, v4, v8, v9}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    const-string v4, "twist"

    invoke-interface {v2, v4, v5}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    invoke-virtual {v6, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v4

    const-string v7, "height"

    const-string v10, "width"

    if-nez v4, :cond_a

    iget-object v4, v0, LKp1;->b:Ljava/lang/String;

    if-eqz v4, :cond_9

    invoke-static {v4, v15}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_8

    goto :goto_3

    :cond_8
    invoke-virtual {v3, v1}, Landroid/view/MotionEvent;->getTouchMajor(I)F

    move-result v1

    invoke-static {v1}, Lth0;->W(F)F

    move-result v1

    float-to-double v11, v1

    invoke-interface {v2, v10, v11, v12}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    invoke-interface {v2, v7, v11, v12}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    goto :goto_4

    :cond_9
    invoke-static/range {v23 .. v23}, Lbz0;->d0(Ljava/lang/String;)V

    throw v17

    :cond_a
    :goto_3
    const-wide/high16 v11, 0x3ff0000000000000L    # 1.0

    invoke-interface {v2, v10, v11, v12}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    invoke-interface {v2, v7, v11, v12}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    :goto_4
    invoke-virtual {v3}, Landroid/view/MotionEvent;->getButtonState()I

    move-result v1

    iget-object v4, v0, LKp1;->e:LJp1;

    if-eqz v4, :cond_1d

    iget v4, v4, LJp1;->c:I

    move-object/from16 v7, v22

    invoke-virtual {v7, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_b

    move v10, v5

    :goto_5
    move/from16 v11, v18

    goto :goto_6

    :cond_b
    xor-int/2addr v4, v1

    const/4 v10, -0x1

    if-nez v4, :cond_c

    goto :goto_5

    :cond_c
    move/from16 v11, v18

    if-eq v4, v11, :cond_10

    const/4 v12, 0x2

    if-eq v4, v12, :cond_d

    const/4 v12, 0x4

    if-eq v4, v12, :cond_f

    const/16 v13, 0x8

    if-eq v4, v13, :cond_e

    const/16 v13, 0x10

    if-eq v4, v13, :cond_d

    goto :goto_6

    :cond_d
    move v10, v12

    goto :goto_6

    :cond_e
    const/4 v10, 0x3

    goto :goto_6

    :cond_f
    move v10, v11

    goto :goto_6

    :cond_10
    move v10, v5

    :goto_6
    const-string v4, "button"

    invoke-interface {v2, v4, v10}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    iget-object v4, v0, LKp1;->b:Ljava/lang/String;

    if-eqz v4, :cond_1c

    invoke-static {v4}, Lfk0;->U(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_11

    move v1, v5

    goto :goto_7

    :cond_11
    invoke-virtual {v7, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_12

    move v1, v11

    :cond_12
    :goto_7
    const-string v4, "buttons"

    invoke-interface {v2, v4, v1}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    iget-object v1, v0, LKp1;->b:Ljava/lang/String;

    if-eqz v1, :cond_1b

    invoke-static {v1, v15}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_14

    :cond_13
    :goto_8
    move-wide v6, v8

    goto :goto_9

    :cond_14
    invoke-interface {v2, v4}, Lcom/facebook/react/bridge/ReadableMap;->getInt(Ljava/lang/String;)I

    move-result v1

    iget-object v4, v0, LKp1;->b:Ljava/lang/String;

    if-eqz v4, :cond_1a

    invoke-static {v4}, Lfk0;->U(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_15

    goto :goto_8

    :cond_15
    if-eqz v1, :cond_13

    const-wide/high16 v6, 0x3fe0000000000000L    # 0.5

    :goto_9
    const-string v1, "pressure"

    invoke-interface {v2, v1, v6, v7}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    const-string v1, "tangentialPressure"

    invoke-interface {v2, v1, v8, v9}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    invoke-virtual {v3}, Landroid/view/MotionEvent;->getMetaState()I

    move-result v1

    and-int/lit16 v3, v1, 0x1000

    if-eqz v3, :cond_16

    move v3, v11

    goto :goto_a

    :cond_16
    move v3, v5

    :goto_a
    const-string v4, "ctrlKey"

    invoke-interface {v2, v4, v3}, Lcom/facebook/react/bridge/WritableMap;->putBoolean(Ljava/lang/String;Z)V

    and-int/lit8 v3, v1, 0x1

    if-eqz v3, :cond_17

    move v3, v11

    goto :goto_b

    :cond_17
    move v3, v5

    :goto_b
    const-string v4, "shiftKey"

    invoke-interface {v2, v4, v3}, Lcom/facebook/react/bridge/WritableMap;->putBoolean(Ljava/lang/String;Z)V

    and-int/lit8 v3, v1, 0x2

    if-eqz v3, :cond_18

    move v3, v11

    goto :goto_c

    :cond_18
    move v3, v5

    :goto_c
    const-string v4, "altKey"

    invoke-interface {v2, v4, v3}, Lcom/facebook/react/bridge/WritableMap;->putBoolean(Ljava/lang/String;Z)V

    const/high16 v3, 0x10000

    and-int/2addr v1, v3

    if-eqz v1, :cond_19

    goto :goto_d

    :cond_19
    move v11, v5

    :goto_d
    const-string v1, "metaKey"

    invoke-interface {v2, v1, v11}, Lcom/facebook/react/bridge/WritableMap;->putBoolean(Ljava/lang/String;Z)V

    return-object v2

    :cond_1a
    invoke-static/range {v23 .. v23}, Lbz0;->d0(Ljava/lang/String;)V

    throw v17

    :cond_1b
    invoke-static/range {v23 .. v23}, Lbz0;->d0(Ljava/lang/String;)V

    throw v17

    :cond_1c
    invoke-static/range {v23 .. v23}, Lbz0;->d0(Ljava/lang/String;)V

    throw v17

    :cond_1d
    invoke-static/range {v16 .. v16}, Lbz0;->d0(Ljava/lang/String;)V

    throw v17

    :cond_1e
    new-instance v1, Ljava/lang/IllegalStateException;

    move-object/from16 v2, v21

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_1f
    invoke-static/range {v16 .. v16}, Lbz0;->d0(Ljava/lang/String;)V

    throw v17

    :cond_20
    move-object v2, v4

    new-instance v1, Ljava/lang/IllegalStateException;

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_21
    invoke-static/range {v16 .. v16}, Lbz0;->d0(Ljava/lang/String;)V

    throw v17

    :cond_22
    move-object v2, v4

    new-instance v1, Ljava/lang/IllegalStateException;

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_23
    invoke-static/range {v16 .. v16}, Lbz0;->d0(Ljava/lang/String;)V

    throw v17

    :cond_24
    move-object/from16 v23, v14

    const/16 v17, 0x0

    invoke-static/range {v23 .. v23}, Lbz0;->d0(Ljava/lang/String;)V

    throw v17

    :cond_25
    move-object v2, v4

    new-instance v1, Ljava/lang/IllegalStateException;

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1
.end method

.method public final dispatch(Lcom/facebook/react/uimanager/events/RCTEventEmitter;)V
    .locals 5

    const-string v0, "rctEventEmitter"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LKp1;->a:Landroid/view/MotionEvent;

    if-nez v0, :cond_0

    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Cannot dispatch a Pointer that has no MotionEvent; the PointerEvent has been recycled"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    const-string v0, "Kp1"

    invoke-static {v0, p1}, Lcom/facebook/react/bridge/ReactSoftExceptionLogger;->logSoftException(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void

    :cond_0
    iget-object v0, p0, LKp1;->d:Ljava/util/List;

    if-nez v0, :cond_1

    invoke-virtual {p0}, LKp1;->a()Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, LKp1;->d:Ljava/util/List;

    :cond_1
    iget-object v0, p0, LKp1;->d:Ljava/util/List;

    if-nez v0, :cond_2

    goto :goto_2

    :cond_2
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v1

    const/4 v2, 0x1

    if-le v1, v2, :cond_3

    goto :goto_0

    :cond_3
    const/4 v2, 0x0

    :goto_0
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_6

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/facebook/react/bridge/WritableMap;

    if-eqz v2, :cond_4

    invoke-interface {v1}, Lcom/facebook/react/bridge/WritableMap;->copy()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v1

    :cond_4
    invoke-virtual {p0}, Ld20;->getViewTag()I

    move-result v3

    iget-object v4, p0, LKp1;->b:Ljava/lang/String;

    if-eqz v4, :cond_5

    invoke-interface {p1, v3, v4, v1}, Lcom/facebook/react/uimanager/events/RCTEventEmitter;->receiveEvent(ILjava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    goto :goto_1

    :cond_5
    const-string p1, "_eventName"

    invoke-static {p1}, Lbz0;->d0(Ljava/lang/String;)V

    const/4 p1, 0x0

    throw p1

    :cond_6
    :goto_2
    return-void
.end method

.method public final dispatchModern(Lcom/facebook/react/uimanager/events/RCTModernEventEmitter;)V
    .locals 13

    const-string v0, "rctEventEmitter"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LKp1;->a:Landroid/view/MotionEvent;

    if-nez v0, :cond_0

    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Cannot dispatch a Pointer that has no MotionEvent; the PointerEvent has been recycled"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    const-string v0, "Kp1"

    invoke-static {v0, p1}, Lcom/facebook/react/bridge/ReactSoftExceptionLogger;->logSoftException(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void

    :cond_0
    iget-object v0, p0, LKp1;->d:Ljava/util/List;

    if-nez v0, :cond_1

    invoke-virtual {p0}, LKp1;->a()Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, LKp1;->d:Ljava/util/List;

    :cond_1
    iget-object v0, p0, LKp1;->d:Ljava/util/List;

    if-nez v0, :cond_2

    goto/16 :goto_6

    :cond_2
    if-eqz v0, :cond_b

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v1

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-le v1, v3, :cond_3

    move v1, v3

    goto :goto_0

    :cond_3
    move v1, v2

    :goto_0
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_a

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/facebook/react/bridge/WritableMap;

    if-eqz v1, :cond_4

    invoke-interface {v4}, Lcom/facebook/react/bridge/WritableMap;->copy()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v4

    :cond_4
    move-object v11, v4

    invoke-virtual {p0}, Ld20;->getSurfaceId()I

    move-result v6

    invoke-virtual {p0}, Ld20;->getViewTag()I

    move-result v7

    iget-object v8, p0, LKp1;->b:Ljava/lang/String;

    const/4 v4, 0x0

    const-string v5, "_eventName"

    if-eqz v8, :cond_9

    iget-short v10, p0, LKp1;->c:S

    const/4 v9, -0x1

    if-eq v10, v9, :cond_5

    move v9, v3

    goto :goto_2

    :cond_5
    move v9, v2

    :goto_2
    if-eqz v8, :cond_8

    invoke-virtual {v8}, Ljava/lang/String;->hashCode()I

    move-result v4

    sparse-switch v4, :sswitch_data_0

    goto :goto_4

    :sswitch_0
    const-string v4, "topPointerOut"

    invoke-virtual {v8, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_7

    goto :goto_4

    :sswitch_1
    const-string v4, "topPointerCancel"

    invoke-virtual {v8, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_6

    goto :goto_4

    :sswitch_2
    const-string v4, "topPointerUp"

    invoke-virtual {v8, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_6

    goto :goto_4

    :sswitch_3
    const-string v4, "topPointerOver"

    invoke-virtual {v8, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_7

    goto :goto_4

    :sswitch_4
    const-string v4, "topPointerMove"

    invoke-virtual {v8, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_7

    goto :goto_4

    :sswitch_5
    const-string v4, "topPointerDown"

    invoke-virtual {v8, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_6

    goto :goto_4

    :cond_6
    const/4 v4, 0x3

    :goto_3
    move-object v5, p1

    move v12, v4

    goto :goto_5

    :sswitch_6
    const-string v4, "topPointerLeave"

    invoke-virtual {v8, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_7

    goto :goto_4

    :sswitch_7
    const-string v4, "topPointerEnter"

    invoke-virtual {v8, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_7

    :goto_4
    const/4 v4, 0x2

    goto :goto_3

    :cond_7
    const/4 v4, 0x4

    goto :goto_3

    :goto_5
    invoke-interface/range {v5 .. v12}, Lcom/facebook/react/uimanager/events/RCTModernEventEmitter;->receiveEvent(IILjava/lang/String;ZILcom/facebook/react/bridge/WritableMap;I)V

    move-object p1, v5

    goto/16 :goto_1

    :cond_8
    invoke-static {v5}, Lbz0;->d0(Ljava/lang/String;)V

    throw v4

    :cond_9
    invoke-static {v5}, Lbz0;->d0(Ljava/lang/String;)V

    throw v4

    :cond_a
    :goto_6
    return-void

    :cond_b
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Required value was null."

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    nop

    :sswitch_data_0
    .sparse-switch
        -0x6a7c0b70 -> :sswitch_7
        -0x6a1dc391 -> :sswitch_6
        -0x4dc26016 -> :sswitch_5
        -0x4dbe48e7 -> :sswitch_4
        -0x4dbd47e4 -> :sswitch_3
        -0x3f7b441d -> :sswitch_2
        0x16d6f7c2 -> :sswitch_1
        0x5012ab06 -> :sswitch_0
    .end sparse-switch
.end method

.method public final getCoalescingKey()S
    .locals 1

    iget-short v0, p0, LKp1;->c:S

    return v0
.end method

.method public final getEventAnimationDriverMatchSpec()Lb20;
    .locals 1

    iget-object v0, p0, LKp1;->f:Ljava/lang/Object;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lb20;

    return-object v0
.end method

.method public final getEventName()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LKp1;->b:Ljava/lang/String;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    const-string v0, "_eventName"

    invoke-static {v0}, Lbz0;->d0(Ljava/lang/String;)V

    const/4 v0, 0x0

    throw v0
.end method

.method public final onDispose()V
    .locals 2

    const/4 v0, 0x0

    iput-object v0, p0, LKp1;->d:Ljava/util/List;

    iget-object v1, p0, LKp1;->a:Landroid/view/MotionEvent;

    iput-object v0, p0, LKp1;->a:Landroid/view/MotionEvent;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Landroid/view/MotionEvent;->recycle()V

    :cond_0
    :try_start_0
    sget-object v0, LKp1;->g:Luq1;

    invoke-virtual {v0, p0}, Luq1;->a(Ljava/lang/Object;)Z
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception v0

    const-string v1, "Kp1"

    invoke-static {v1, v0}, Lcom/facebook/react/bridge/ReactSoftExceptionLogger;->logSoftException(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method
