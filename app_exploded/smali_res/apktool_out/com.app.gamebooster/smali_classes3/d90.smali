.class public final Ld90;
.super Lgw2;
.source "SourceFile"


# instance fields
.field public final synthetic d:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    iput p1, p0, Ld90;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final A()Ljava/lang/String;
    .locals 1

    iget v0, p0, Ld90;->d:I

    packed-switch v0, :pswitch_data_0

    const-string v0, "TapGestureHandler"

    return-object v0

    :pswitch_0
    const-string v0, "RotationGestureHandler"

    return-object v0

    :pswitch_1
    const-string v0, "PinchGestureHandler"

    return-object v0

    :pswitch_2
    const-string v0, "PanGestureHandler"

    return-object v0

    :pswitch_3
    const-string v0, "NativeViewGestureHandler"

    return-object v0

    :pswitch_4
    const-string v0, "ManualGestureHandler"

    return-object v0

    :pswitch_5
    const-string v0, "LongPressGestureHandler"

    return-object v0

    :pswitch_6
    const-string v0, "HoverGestureHandler"

    return-object v0

    :pswitch_7
    const-string v0, "FlingGestureHandler"

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final F()Ljava/lang/Class;
    .locals 1

    iget v0, p0, Ld90;->d:I

    packed-switch v0, :pswitch_data_0

    const-class v0, Ld62;

    return-object v0

    :pswitch_0
    const-class v0, LKJ1;

    return-object v0

    :pswitch_1
    const-class v0, LQn1;

    return-object v0

    :pswitch_2
    const-class v0, Lkl1;

    return-object v0

    :pswitch_3
    const-class v0, LM61;

    return-object v0

    :pswitch_4
    const-class v0, LwV0;

    return-object v0

    :pswitch_5
    const-class v0, LBT0;

    return-object v0

    :pswitch_6
    const-class v0, Lfl0;

    return-object v0

    :pswitch_7
    const-class v0, Le90;

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public U(Ljg0;Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 4

    iget v0, p0, Ld90;->d:I

    packed-switch v0, :pswitch_data_0

    :pswitch_0
    invoke-super {p0, p1, p2}, Lgw2;->U(Ljg0;Lcom/facebook/react/bridge/ReadableMap;)V

    return-void

    :pswitch_1
    check-cast p1, Ld62;

    invoke-super {p0, p1, p2}, Lgw2;->U(Ljg0;Lcom/facebook/react/bridge/ReadableMap;)V

    const-string v0, "numberOfTaps"

    invoke-interface {p2, v0}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {p2, v0}, Lcom/facebook/react/bridge/ReadableMap;->getInt(Ljava/lang/String;)I

    move-result v0

    iput v0, p1, Ld62;->Q:I

    :cond_0
    const-string v0, "maxDurationMs"

    invoke-interface {p2, v0}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {p2, v0}, Lcom/facebook/react/bridge/ReadableMap;->getInt(Ljava/lang/String;)I

    move-result v0

    int-to-long v0, v0

    iput-wide v0, p1, Ld62;->O:J

    :cond_1
    const-string v0, "maxDelayMs"

    invoke-interface {p2, v0}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {p2, v0}, Lcom/facebook/react/bridge/ReadableMap;->getInt(Ljava/lang/String;)I

    move-result v0

    int-to-long v0, v0

    iput-wide v0, p1, Ld62;->P:J

    :cond_2
    const-string v0, "maxDeltaX"

    invoke-interface {p2, v0}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-interface {p2, v0}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v0

    double-to-float v0, v0

    invoke-static {v0}, Lth0;->X(F)F

    move-result v0

    iput v0, p1, Ld62;->L:F

    :cond_3
    const-string v0, "maxDeltaY"

    invoke-interface {p2, v0}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_4

    invoke-interface {p2, v0}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v0

    double-to-float v0, v0

    invoke-static {v0}, Lth0;->X(F)F

    move-result v0

    iput v0, p1, Ld62;->M:F

    :cond_4
    const-string v0, "maxDist"

    invoke-interface {p2, v0}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_5

    invoke-interface {p2, v0}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v0

    double-to-float v0, v0

    invoke-static {v0}, Lth0;->X(F)F

    move-result v0

    iput v0, p1, Ld62;->N:F

    :cond_5
    const-string v0, "minPointers"

    invoke-interface {p2, v0}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_6

    invoke-interface {p2, v0}, Lcom/facebook/react/bridge/ReadableMap;->getInt(Ljava/lang/String;)I

    move-result p2

    iput p2, p1, Ld62;->R:I

    :cond_6
    return-void

    :pswitch_2
    check-cast p1, Lkl1;

    invoke-super {p0, p1, p2}, Lgw2;->U(Ljg0;Lcom/facebook/react/bridge/ReadableMap;)V

    const-string v0, "activeOffsetXStart"

    invoke-interface {p2, v0}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v1

    const/4 v2, 0x1

    if-eqz v1, :cond_7

    invoke-interface {p2, v0}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v0

    double-to-float v0, v0

    invoke-static {v0}, Lth0;->X(F)F

    move-result v0

    iput v0, p1, Lkl1;->P:F

    move v0, v2

    goto :goto_0

    :cond_7
    const/4 v0, 0x0

    :goto_0
    const-string v1, "activeOffsetXEnd"

    invoke-interface {p2, v1}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_8

    invoke-interface {p2, v1}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v0

    double-to-float v0, v0

    invoke-static {v0}, Lth0;->X(F)F

    move-result v0

    iput v0, p1, Lkl1;->Q:F

    move v0, v2

    :cond_8
    const-string v1, "failOffsetXStart"

    invoke-interface {p2, v1}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_9

    invoke-interface {p2, v1}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v0

    double-to-float v0, v0

    invoke-static {v0}, Lth0;->X(F)F

    move-result v0

    iput v0, p1, Lkl1;->R:F

    move v0, v2

    :cond_9
    const-string v1, "failOffsetXEnd"

    invoke-interface {p2, v1}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_a

    invoke-interface {p2, v1}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v0

    double-to-float v0, v0

    invoke-static {v0}, Lth0;->X(F)F

    move-result v0

    iput v0, p1, Lkl1;->S:F

    move v0, v2

    :cond_a
    const-string v1, "activeOffsetYStart"

    invoke-interface {p2, v1}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_b

    invoke-interface {p2, v1}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v0

    double-to-float v0, v0

    invoke-static {v0}, Lth0;->X(F)F

    move-result v0

    iput v0, p1, Lkl1;->T:F

    move v0, v2

    :cond_b
    const-string v1, "activeOffsetYEnd"

    invoke-interface {p2, v1}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_c

    invoke-interface {p2, v1}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v0

    double-to-float v0, v0

    invoke-static {v0}, Lth0;->X(F)F

    move-result v0

    iput v0, p1, Lkl1;->U:F

    move v0, v2

    :cond_c
    const-string v1, "failOffsetYStart"

    invoke-interface {p2, v1}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_d

    invoke-interface {p2, v1}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v0

    double-to-float v0, v0

    invoke-static {v0}, Lth0;->X(F)F

    move-result v0

    iput v0, p1, Lkl1;->V:F

    move v0, v2

    :cond_d
    const-string v1, "failOffsetYEnd"

    invoke-interface {p2, v1}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_e

    invoke-interface {p2, v1}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v0

    double-to-float v0, v0

    invoke-static {v0}, Lth0;->X(F)F

    move-result v0

    iput v0, p1, Lkl1;->W:F

    move v0, v2

    :cond_e
    const-string v1, "minVelocity"

    invoke-interface {p2, v1}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_f

    invoke-interface {p2, v1}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v0

    double-to-float v0, v0

    invoke-static {v0}, Lth0;->X(F)F

    move-result v0

    iput v0, p1, Lkl1;->Z:F

    move v0, v2

    :cond_f
    const-string v1, "minVelocityX"

    invoke-interface {p2, v1}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_10

    invoke-interface {p2, v1}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v0

    double-to-float v0, v0

    invoke-static {v0}, Lth0;->X(F)F

    move-result v0

    iput v0, p1, Lkl1;->X:F

    move v0, v2

    :cond_10
    const-string v1, "minVelocityY"

    invoke-interface {p2, v1}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_11

    invoke-interface {p2, v1}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v0

    double-to-float v0, v0

    invoke-static {v0}, Lth0;->X(F)F

    move-result v0

    iput v0, p1, Lkl1;->Y:F

    goto :goto_1

    :cond_11
    move v2, v0

    :goto_1
    const-string v0, "minDist"

    invoke-interface {p2, v0}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_12

    invoke-interface {p2, v0}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v0

    double-to-float v0, v0

    invoke-static {v0}, Lth0;->X(F)F

    move-result v0

    iput v0, p1, Lkl1;->O:F

    goto :goto_2

    :cond_12
    if-eqz v2, :cond_13

    const v0, 0x7f7fffff    # Float.MAX_VALUE

    iput v0, p1, Lkl1;->O:F

    :cond_13
    :goto_2
    const-string v0, "minPointers"

    invoke-interface {p2, v0}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_14

    invoke-interface {p2, v0}, Lcom/facebook/react/bridge/ReadableMap;->getInt(Ljava/lang/String;)I

    move-result v0

    iput v0, p1, Lkl1;->a0:I

    :cond_14
    const-string v0, "maxPointers"

    invoke-interface {p2, v0}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_15

    invoke-interface {p2, v0}, Lcom/facebook/react/bridge/ReadableMap;->getInt(Ljava/lang/String;)I

    move-result v0

    iput v0, p1, Lkl1;->b0:I

    :cond_15
    const-string v0, "avgTouches"

    invoke-interface {p2, v0}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_16

    invoke-interface {p2, v0}, Lcom/facebook/react/bridge/ReadableMap;->getBoolean(Ljava/lang/String;)Z

    move-result v0

    iput-boolean v0, p1, Lkl1;->j0:Z

    :cond_16
    const-string v0, "activateAfterLongPress"

    invoke-interface {p2, v0}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_17

    invoke-interface {p2, v0}, Lcom/facebook/react/bridge/ReadableMap;->getInt(Ljava/lang/String;)I

    move-result p2

    int-to-long v0, p2

    iput-wide v0, p1, Lkl1;->k0:J

    :cond_17
    return-void

    :pswitch_3
    check-cast p1, LM61;

    invoke-super {p0, p1, p2}, Lgw2;->U(Ljg0;Lcom/facebook/react/bridge/ReadableMap;)V

    const-string v0, "shouldActivateOnStart"

    invoke-interface {p2, v0}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_18

    invoke-interface {p2, v0}, Lcom/facebook/react/bridge/ReadableMap;->getBoolean(Ljava/lang/String;)Z

    move-result v0

    iput-boolean v0, p1, LM61;->L:Z

    :cond_18
    const-string v0, "disallowInterruption"

    invoke-interface {p2, v0}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_19

    invoke-interface {p2, v0}, Lcom/facebook/react/bridge/ReadableMap;->getBoolean(Ljava/lang/String;)Z

    move-result p2

    iput-boolean p2, p1, LM61;->M:Z

    :cond_19
    return-void

    :pswitch_4
    check-cast p1, LBT0;

    invoke-super {p0, p1, p2}, Lgw2;->U(Ljg0;Lcom/facebook/react/bridge/ReadableMap;)V

    const-string v0, "minDurationMs"

    invoke-interface {p2, v0}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_1a

    invoke-interface {p2, v0}, Lcom/facebook/react/bridge/ReadableMap;->getInt(Ljava/lang/String;)I

    move-result v0

    int-to-long v0, v0

    iput-wide v0, p1, LBT0;->L:J

    :cond_1a
    const-string v0, "maxDist"

    invoke-interface {p2, v0}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_1b

    invoke-interface {p2, v0}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v0

    double-to-float v0, v0

    invoke-static {v0}, Lth0;->X(F)F

    move-result v0

    iput v0, p1, LBT0;->N:F

    :cond_1b
    const-string v0, "numberOfPointers"

    invoke-interface {p2, v0}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_1c

    invoke-interface {p2, v0}, Lcom/facebook/react/bridge/ReadableMap;->getInt(Ljava/lang/String;)I

    move-result p2

    iput p2, p1, LBT0;->O:I

    :cond_1c
    return-void

    :pswitch_5
    check-cast p1, Le90;

    invoke-super {p0, p1, p2}, Lgw2;->U(Ljg0;Lcom/facebook/react/bridge/ReadableMap;)V

    const-string v0, "numberOfPointers"

    invoke-interface {p2, v0}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_1d

    invoke-interface {p2, v0}, Lcom/facebook/react/bridge/ReadableMap;->getInt(Ljava/lang/String;)I

    move-result v0

    iput v0, p1, Le90;->L:I

    :cond_1d
    const-string v0, "direction"

    invoke-interface {p2, v0}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_1e

    invoke-interface {p2, v0}, Lcom/facebook/react/bridge/ReadableMap;->getInt(Ljava/lang/String;)I

    move-result p2

    iput p2, p1, Le90;->M:I

    :cond_1e
    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_0
        :pswitch_4
        :pswitch_0
        :pswitch_3
        :pswitch_2
        :pswitch_0
        :pswitch_0
        :pswitch_1
    .end packed-switch
.end method

.method public final l(Lcom/facebook/react/bridge/ReactApplicationContext;)Ljg0;
    .locals 2

    iget v0, p0, Ld90;->d:I

    packed-switch v0, :pswitch_data_0

    new-instance p1, Ld62;

    invoke-direct {p1}, Ld62;-><init>()V

    return-object p1

    :pswitch_0
    new-instance p1, LKJ1;

    invoke-direct {p1}, LKJ1;-><init>()V

    return-object p1

    :pswitch_1
    new-instance p1, LQn1;

    invoke-direct {p1}, LQn1;-><init>()V

    return-object p1

    :pswitch_2
    new-instance v0, Lkl1;

    invoke-direct {v0, p1}, Lkl1;-><init>(Landroid/content/Context;)V

    return-object v0

    :pswitch_3
    new-instance p1, LM61;

    invoke-direct {p1}, Ljg0;-><init>()V

    sget-object v0, LM61;->O:LH61;

    iput-object v0, p1, LM61;->N:LJ61;

    const/4 v0, 0x1

    iput-boolean v0, p1, Ljg0;->y:Z

    return-object p1

    :pswitch_4
    new-instance p1, LwV0;

    invoke-direct {p1}, Ljg0;-><init>()V

    return-object p1

    :pswitch_5
    new-instance v0, LBT0;

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-direct {v0, p1}, LBT0;-><init>(Landroid/content/Context;)V

    return-object v0

    :pswitch_6
    new-instance p1, Lfl0;

    invoke-direct {p1}, Ljg0;-><init>()V

    new-instance v0, LPP;

    const/16 v1, 0x12

    invoke-direct {v0, p1, v1}, LPP;-><init>(Ljava/lang/Object;I)V

    iput-object v0, p1, Lfl0;->M:LPP;

    new-instance v0, LK12;

    invoke-direct {v0}, LK12;-><init>()V

    iput-object v0, p1, Lfl0;->N:LK12;

    return-object p1

    :pswitch_7
    new-instance p1, Le90;

    invoke-direct {p1}, Le90;-><init>()V

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final m(Ljg0;)Lkg0;
    .locals 1

    iget v0, p0, Ld90;->d:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Ld62;

    new-instance v0, Lf90;

    invoke-direct {v0, p1}, Lf90;-><init>(Ld62;)V

    return-object v0

    :pswitch_0
    check-cast p1, LKJ1;

    new-instance v0, LRn1;

    invoke-direct {v0, p1}, LRn1;-><init>(LKJ1;)V

    return-object v0

    :pswitch_1
    check-cast p1, LQn1;

    new-instance v0, LRn1;

    invoke-direct {v0, p1}, LRn1;-><init>(LQn1;)V

    return-object v0

    :pswitch_2
    check-cast p1, Lkl1;

    new-instance v0, Lll1;

    invoke-direct {v0, p1}, Lll1;-><init>(Lkl1;)V

    return-object v0

    :pswitch_3
    check-cast p1, LM61;

    new-instance v0, LP51;

    invoke-direct {v0, p1}, LP51;-><init>(LM61;)V

    return-object v0

    :pswitch_4
    check-cast p1, LwV0;

    new-instance v0, LxV0;

    invoke-direct {v0, p1}, Lkg0;-><init>(Ljg0;)V

    return-object v0

    :pswitch_5
    check-cast p1, LBT0;

    new-instance v0, LCT0;

    invoke-direct {v0, p1}, LCT0;-><init>(LBT0;)V

    return-object v0

    :pswitch_6
    check-cast p1, Lfl0;

    new-instance v0, Lgl0;

    invoke-direct {v0, p1}, Lgl0;-><init>(Lfl0;)V

    return-object v0

    :pswitch_7
    check-cast p1, Le90;

    new-instance v0, Lf90;

    invoke-direct {v0, p1}, Lf90;-><init>(Le90;)V

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
